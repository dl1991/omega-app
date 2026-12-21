package com.openminis.app.ui.chat;

import android.content.Context;
import android.widget.Toast;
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
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.text.selection.SelectionContainerKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ClipboardManager;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import com.openminis.app.ui.components.MinisButtonKt;
import java.text.NumberFormat;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: ThinkingFullDialog.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007²\u0006\u0012\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u008a\u0084\u0002²\u0006\n\u0010\u000b\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010\u000f\u001a\u00020\u0010X\u008a\u008e\u0002"}, d2 = {"ThinkingFullDialog", "", "content", "", "onDismiss", "Lkotlin/Function0;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "chunks", "", "Lcom/openminis/app/ui/chat/ThinkingChunking$Chunk;", "revealed", "", "pacing", "Lcom/openminis/app/ui/chat/ThinkingChunking$Pacing;", "batchStartedAt", ""}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ThinkingFullDialogKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThinkingFullDialog$lambda$16(String str, Function0 function0, int i, Composer composer, int i2) {
        ThinkingFullDialog(str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ThinkingFullDialog(final String content, final Function0<Unit> onDismiss, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer $composer2 = $composer.startRestartGroup(-590093595);
        ComposerKt.sourceInformation($composer2, "C(ThinkingFullDialog)66@3026L7,67@3076L7,69@3219L93,69@3160L152,72@3333L42,73@3394L63,75@3560L40,76@3628L76,76@3605L99,79@3740L187,79@3709L218,84@3945L260,93@4312L4568,93@4211L4669:ThinkingFullDialog.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(content) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(onDismiss) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-590093595, $dirty2, -1, "com.openminis.app.ui.chat.ThinkingFullDialog (ThinkingFullDialog.kt:65)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context context = (Context) objConsume;
            ProvidableCompositionLocal<ClipboardManager> localClipboardManager = CompositionLocalsKt.getLocalClipboardManager();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(localClipboardManager);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final ClipboardManager clipboard = (ClipboardManager) objConsume2;
            final long thinkingBlue = OmegaTokens.INSTANCE.m9409getAccent0d7_KjU();
            $composer2.startReplaceGroup(196074582);
            ComposerKt.sourceInformation($composer2, "CC(remember):ThinkingFullDialog.kt#9igjgp");
            boolean invalid$iv = ($dirty2 & 14) == 4;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = (Function2) new ThinkingFullDialogKt$ThinkingFullDialog$chunks$2$1(content, null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            final State chunks$delegate = SnapshotStateKt.produceState((Object) null, content, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) it$iv, $composer2, (($dirty2 << 3) & 112) | 6);
            $composer2.startReplaceGroup(196078179);
            ComposerKt.sourceInformation($composer2, "CC(remember):ThinkingFullDialog.kt#9igjgp");
            boolean invalid$iv2 = ($dirty2 & 14) == 4;
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MutableIntState revealed$delegate = (MutableIntState) it$iv2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(196080152);
            ComposerKt.sourceInformation($composer2, "CC(remember):ThinkingFullDialog.kt#9igjgp");
            boolean invalid$iv3 = ($dirty2 & 14) == 4;
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new ThinkingChunking.Pacing(0, false, 3, null), null, 2, null);
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            final MutableState pacing$delegate = (MutableState) it$iv3;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(196085441);
            ComposerKt.sourceInformation($composer2, "CC(remember):ThinkingFullDialog.kt#9igjgp");
            boolean invalid$iv4 = ($dirty2 & 14) == 4;
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0L, null, 2, null);
                $composer2.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            final MutableState batchStartedAt$delegate = (MutableState) it$iv4;
            $composer2.endReplaceGroup();
            List<ThinkingChunking.Chunk> listThinkingFullDialog$lambda$1 = ThinkingFullDialog$lambda$1(chunks$delegate);
            $composer2.startReplaceGroup(196087653);
            ComposerKt.sourceInformation($composer2, "CC(remember):ThinkingFullDialog.kt#9igjgp");
            boolean invalid$iv5 = $composer2.changed(chunks$delegate) | $composer2.changed(revealed$delegate);
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv5 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = (Function2) new ThinkingFullDialogKt$ThinkingFullDialog$1$1(chunks$delegate, revealed$delegate, null);
                $composer2.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(listThinkingFullDialog$lambda$1, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv5, $composer2, 0);
            Long lValueOf = Long.valueOf(ThinkingFullDialog$lambda$9(batchStartedAt$delegate));
            $composer2.startReplaceGroup(196091348);
            ComposerKt.sourceInformation($composer2, "CC(remember):ThinkingFullDialog.kt#9igjgp");
            boolean invalid$iv6 = $composer2.changed(batchStartedAt$delegate) | $composer2.changed(pacing$delegate);
            Object it$iv6 = $composer2.rememberedValue();
            if (invalid$iv6 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = (Function2) new ThinkingFullDialogKt$ThinkingFullDialog$2$1(batchStartedAt$delegate, pacing$delegate, null);
                $composer2.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(lValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv6, $composer2, 0);
            $composer2.startReplaceGroup(196097981);
            ComposerKt.sourceInformation($composer2, "CC(remember):ThinkingFullDialog.kt#9igjgp");
            boolean invalid$iv7 = $composer2.changed(chunks$delegate) | $composer2.changed(revealed$delegate) | $composer2.changed(batchStartedAt$delegate) | $composer2.changed(pacing$delegate);
            Object it$iv7 = $composer2.rememberedValue();
            if (invalid$iv7 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.chat.ThinkingFullDialogKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ThinkingFullDialogKt.ThinkingFullDialog$lambda$15$lambda$14(chunks$delegate, revealed$delegate, batchStartedAt$delegate, pacing$delegate);
                    }
                };
                $composer2.updateRememberedValue(value$iv7);
                it$iv7 = value$iv7;
            }
            final Function0 reveal = (Function0) it$iv7;
            $composer2.endReplaceGroup();
            AndroidDialog_androidKt.Dialog(onDismiss, new DialogProperties(false, false, false, 3, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-1109717380, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ThinkingFullDialogKt.ThinkingFullDialog.3

                /* JADX INFO: renamed from: com.openminis.app.ui.chat.ThinkingFullDialogKt$ThinkingFullDialog$3$1, reason: invalid class name */
                /* JADX INFO: compiled from: ThinkingFullDialog.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                    final /* synthetic */ State<List<ThinkingChunking.Chunk>> $chunks$delegate;
                    final /* synthetic */ ClipboardManager $clipboard;
                    final /* synthetic */ String $content;
                    final /* synthetic */ Context $context;
                    final /* synthetic */ Function0<Unit> $onDismiss;
                    final /* synthetic */ MutableState<ThinkingChunking.Pacing> $pacing$delegate;
                    final /* synthetic */ Function0<Unit> $reveal;
                    final /* synthetic */ MutableIntState $revealed$delegate;
                    final /* synthetic */ long $thinkingBlue;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass1(ClipboardManager clipboardManager, String str, Context context, Function0<Unit> function0, long j, State<? extends List<ThinkingChunking.Chunk>> state, MutableIntState mutableIntState, MutableState<ThinkingChunking.Pacing> mutableState, Function0<Unit> function1) {
                        this.$clipboard = clipboardManager;
                        this.$content = str;
                        this.$context = context;
                        this.$onDismiss = function0;
                        this.$thinkingBlue = j;
                        this.$chunks$delegate = state;
                        this.$revealed$delegate = mutableIntState;
                        this.$pacing$delegate = mutableState;
                        this.$reveal = function1;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Code duplicated, block: B:28:0x020d  */
                    /* JADX WARN: Code duplicated, block: B:31:0x0219  */
                    /* JADX WARN: Code duplicated, block: B:32:0x021f  */
                    /* JADX WARN: Code duplicated, block: B:35:0x0252  */
                    /* JADX WARN: Code duplicated, block: B:38:0x0265  */
                    /* JADX WARN: Code duplicated, block: B:39:0x0268  */
                    /* JADX WARN: Code duplicated, block: B:43:0x033a  */
                    /* JADX WARN: Code duplicated, block: B:46:0x0346  */
                    /* JADX WARN: Code duplicated, block: B:47:0x034c  */
                    /* JADX WARN: Code duplicated, block: B:50:0x037f  */
                    /* JADX WARN: Code duplicated, block: B:53:0x0392  */
                    /* JADX WARN: Code duplicated, block: B:54:0x0395  */
                    /* JADX WARN: Code duplicated, block: B:58:0x04d9  */
                    /* JADX WARN: Code duplicated, block: B:62:0x04e3  */
                    /* JADX WARN: Code duplicated, block: B:65:0x0562  */
                    /* JADX WARN: Code duplicated, block: B:67:0x05cf  */
                    /* JADX WARN: Code duplicated, block: B:70:0x05db  */
                    /* JADX WARN: Code duplicated, block: B:71:0x05df  */
                    /* JADX WARN: Code duplicated, block: B:74:0x060d  */
                    /* JADX WARN: Code duplicated, block: B:78:0x0623 A[ADDED_TO_REGION] */
                    /* JADX WARN: Code duplicated, block: B:81:0x06b7  */
                    /* JADX WARN: Code duplicated, block: B:84:0x0721  */
                    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
                    public final void invoke(Composer $composer, int $changed) {
                        Function0<ComposeUiNode> function0;
                        MutableState<ThinkingChunking.Pacing> mutableState;
                        ColumnScope $this$invoke_u24lambda_u245;
                        int compositeKeyHash$iv$iv;
                        CompositionLocalMap localMap$iv$iv;
                        Function0<ComposeUiNode> constructor;
                        Function0<ComposeUiNode> function1;
                        Composer $this$Layout_u24lambda_u240$iv$iv;
                        CompositionLocalMap localMap$iv$iv2;
                        int compositeKeyHash$iv$iv2;
                        CompositionLocalMap localMap$iv$iv3;
                        Function0<ComposeUiNode> constructor2;
                        Function0<ComposeUiNode> function2;
                        Composer $this$Layout_u24lambda_u240$iv$iv2;
                        CompositionLocalMap localMap$iv$iv4;
                        MutableState<ThinkingChunking.Pacing> mutableState2;
                        boolean invalid$iv;
                        Object it$iv;
                        List list;
                        Composer $composer2;
                        int compositeKeyHash$iv$iv3;
                        Function0<ComposeUiNode> constructor3;
                        Composer $this$Layout_u24lambda_u240$iv$iv3;
                        ComposerKt.sourceInformation($composer, "C95@4379L4485:ThinkingFullDialog.kt#6dln9g");
                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-436137961, $changed, -1, "com.openminis.app.ui.chat.ThinkingFullDialog.<anonymous>.<anonymous> (ThinkingFullDialog.kt:95)");
                        }
                        Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                        final ClipboardManager clipboardManager = this.$clipboard;
                        final String str = this.$content;
                        final Context context = this.$context;
                        Function0<Unit> function3 = this.$onDismiss;
                        long j = this.$thinkingBlue;
                        State<List<ThinkingChunking.Chunk>> state = this.$chunks$delegate;
                        MutableIntState mutableIntState = this.$revealed$delegate;
                        MutableState<ThinkingChunking.Pacing> mutableState3 = this.$pacing$delegate;
                        Function0<Unit> function4 = this.$reveal;
                        ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                        int $changed$iv$iv = (6 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv5 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                        Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            function0 = constructor4;
                            $composer.createNode(function0);
                        } else {
                            function0 = constructor4;
                            $composer.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                            mutableState = mutableState3;
                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                            int i = ($changed$iv$iv$iv >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            int i2 = ((6 >> 6) & 112) | 6;
                            $this$invoke_u24lambda_u245 = ColumnScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer, -901835150, "C96@4439L1903,131@6359L19:ThinkingFullDialog.kt#6dln9g");
                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                            Modifier modifier$iv$iv = PaddingKt.m838paddingqDBjuR0(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(4), Dp.m7946constructorimpl(8));
                            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, centerVertically, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                            int $changed$iv$iv2 = (384 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                            localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
                            constructor = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer.startReusableNode();
                            if ($composer.getInserting()) {
                                function1 = constructor;
                                $composer.createNode(function1);
                            } else {
                                function1 = constructor;
                                $composer.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                                localMap$iv$iv2 = localMap$iv$iv;
                                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                }
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                int i4 = ((384 >> 6) & 112) | 6;
                                RowScope $this$invoke_u24lambda_u245_u24lambda_u243 = RowScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart($composer, 130078360, "C100@4670L790,116@5507L558,116@5481L689,127@6191L133:ThinkingFullDialog.kt#6dln9g");
                                Modifier modifier$iv2 = RowScope.weight$default($this$invoke_u24lambda_u245_u24lambda_u243, Modifier.INSTANCE, 1.0f, false, 2, null);
                                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                int $changed$iv$iv3 = (0 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                                localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer.startReusableNode();
                                if ($composer.getInserting()) {
                                    function2 = constructor2;
                                    $composer.createNode(function2);
                                } else {
                                    function2 = constructor2;
                                    $composer.useNode();
                                }
                                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer);
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                                    localMap$iv$iv4 = localMap$iv$iv3;
                                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                    }
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                    int i6 = ((0 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer, 1300538544, "C102@4776L44,101@4735L270,108@5071L202,113@5371L11,107@5030L408:ThinkingFullDialog.kt#6dln9g");
                                    mutableState2 = mutableState;
                                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.thinking_full_title, $composer, 0), (Modifier) null, j, TextUnitKt.getSp(15), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 0, 131026);
                                    String strStringResource = StringResources_androidKt.stringResource(R.string.thinking_full_char_count, new Object[]{NumberFormat.getIntegerInstance().format(Integer.valueOf(str.length()))}, $composer, 0);
                                    long sp = TextUnitKt.getSp(11);
                                    long onSurface = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface();
                                    TextKt.m3225Text4IGK_g(strStringResource, (Modifier) null, Color.m5201copywmQWz5c(onSurface, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurface) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurface) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurface) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurface) : 0.0f), sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131058);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    $composer.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    $composer.startReplaceGroup(-1104156893);
                                    ComposerKt.sourceInformation($composer, "CC(remember):ThinkingFullDialog.kt#9igjgp");
                                    invalid$iv = $composer.changedInstance(clipboardManager) | $composer.changed(str) | $composer.changedInstance(context);
                                    it$iv = $composer.rememberedValue();
                                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ThinkingFullDialogKt$ThinkingFullDialog$3$1$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return ThinkingFullDialogKt.AnonymousClass3.AnonymousClass1.invoke$lambda$5$lambda$3$lambda$2$lambda$1(clipboardManager, str, context);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv);
                                        it$iv = value$iv;
                                    }
                                    $composer.endReplaceGroup();
                                    MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$ThinkingFullDialogKt.INSTANCE.m10638getLambda1$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
                                    MinisButtonKt.MinisTextButton(function3, null, false, null, null, null, null, null, null, ComposableSingletons$ThinkingFullDialogKt.INSTANCE.m10639getLambda2$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    $composer.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    DividerKt.m2604HorizontalDivider9IZ8Weo(null, 0.0f, 0L, $composer, 0, 7);
                                    list = ThinkingFullDialogKt.ThinkingFullDialog$lambda$1(state);
                                    if (list == null) {
                                        $composer2 = $composer;
                                        $composer2.startReplaceGroup(-899972795);
                                        ComposerKt.sourceInformation($composer2, "134@6469L191");
                                        Modifier modifier$iv3 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                                        Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                                        ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                        MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                                        int $changed$iv$iv4 = (54 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                        CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                                        Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                        int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                        if (!($composer2.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        $composer2.startReusableNode();
                                        if ($composer2.getInserting()) {
                                            $composer2.createNode(constructor3);
                                        } else {
                                            $composer2.useNode();
                                        }
                                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer2);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash4);
                                        }
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                        int i8 = ((54 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer2, 131904384, "C135@6560L78:ThinkingFullDialog.kt#6dln9g");
                                        ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(24)), 0L, Dp.m7946constructorimpl(2), 0L, 0, $composer2, 390, 26);
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        $composer2.endNode();
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        $composer2.endReplaceGroup();
                                    } else {
                                        $composer2 = $composer;
                                        $composer2.startReplaceGroup(-899677706);
                                        ComposerKt.sourceInformation($composer2, "138@6718L23,139@6828L2004,139@6762L2070");
                                        LazyListState state2 = LazyListStateKt.rememberLazyListState(0, 0, $composer2, 0, 3);
                                        SelectionContainerKt.SelectionContainer(ColumnScope.weight$default($this$invoke_u24lambda_u245, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), ComposableLambdaKt.rememberComposableLambda(-307734150, true, new ThinkingFullDialogKt$ThinkingFullDialog$3$1$1$3(state2, mutableIntState, list, str, mutableState2, function4), $composer2, 54), $composer2, 48, 0);
                                        $composer2.endReplaceGroup();
                                    }
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    $composer.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                                localMap$iv$iv4 = localMap$iv$iv3;
                                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                                int i9 = ($changed$iv$iv$iv3 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                                int i10 = ((0 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer, 1300538544, "C102@4776L44,101@4735L270,108@5071L202,113@5371L11,107@5030L408:ThinkingFullDialog.kt#6dln9g");
                                mutableState2 = mutableState;
                                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.thinking_full_title, $composer, 0), (Modifier) null, j, TextUnitKt.getSp(15), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 0, 131026);
                                String strStringResource2 = StringResources_androidKt.stringResource(R.string.thinking_full_char_count, new Object[]{NumberFormat.getIntegerInstance().format(Integer.valueOf(str.length()))}, $composer, 0);
                                long sp2 = TextUnitKt.getSp(11);
                                long onSurface2 = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface();
                                TextKt.m3225Text4IGK_g(strStringResource2, (Modifier) null, Color.m5201copywmQWz5c(onSurface2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurface2) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurface2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurface2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurface2) : 0.0f), sp2, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131058);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.startReplaceGroup(-1104156893);
                                ComposerKt.sourceInformation($composer, "CC(remember):ThinkingFullDialog.kt#9igjgp");
                                invalid$iv = $composer.changedInstance(clipboardManager) | $composer.changed(str) | $composer.changedInstance(context);
                                it$iv = $composer.rememberedValue();
                                if (invalid$iv) {
                                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.ThinkingFullDialogKt$ThinkingFullDialog$3$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return ThinkingFullDialogKt.AnonymousClass3.AnonymousClass1.invoke$lambda$5$lambda$3$lambda$2$lambda$1(clipboardManager, str, context);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv2);
                                    it$iv = value$iv2;
                                } else {
                                    Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.ThinkingFullDialogKt$ThinkingFullDialog$3$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return ThinkingFullDialogKt.AnonymousClass3.AnonymousClass1.invoke$lambda$5$lambda$3$lambda$2$lambda$1(clipboardManager, str, context);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv3);
                                    it$iv = value$iv3;
                                }
                                $composer.endReplaceGroup();
                                MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$ThinkingFullDialogKt.INSTANCE.m10638getLambda1$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
                                MinisButtonKt.MinisTextButton(function3, null, false, null, null, null, null, null, null, ComposableSingletons$ThinkingFullDialogKt.INSTANCE.m10639getLambda2$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                DividerKt.m2604HorizontalDivider9IZ8Weo(null, 0.0f, 0L, $composer, 0, 7);
                                list = ThinkingFullDialogKt.ThinkingFullDialog$lambda$1(state);
                                if (list == null) {
                                    $composer2 = $composer;
                                    $composer2.startReplaceGroup(-899972795);
                                    ComposerKt.sourceInformation($composer2, "134@6469L191");
                                    Modifier modifier$iv4 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                                    Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
                                    ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                    MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                                    int $changed$iv$iv5 = (54 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                    CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
                                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!($composer2.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer2.startReusableNode();
                                    if ($composer2.getInserting()) {
                                        $composer2.createNode(constructor3);
                                    } else {
                                        $composer2.useNode();
                                    }
                                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer2);
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                                    }
                                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash5);
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i11 = ($changed$iv$iv$iv5 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                                    int i12 = ((54 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 131904384, "C135@6560L78:ThinkingFullDialog.kt#6dln9g");
                                    ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(24)), 0L, Dp.m7946constructorimpl(2), 0L, 0, $composer2, 390, 26);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    $composer2.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    $composer2.endReplaceGroup();
                                } else {
                                    $composer2 = $composer;
                                    $composer2.startReplaceGroup(-899677706);
                                    ComposerKt.sourceInformation($composer2, "138@6718L23,139@6828L2004,139@6762L2070");
                                    LazyListState state3 = LazyListStateKt.rememberLazyListState(0, 0, $composer2, 0, 3);
                                    SelectionContainerKt.SelectionContainer(ColumnScope.weight$default($this$invoke_u24lambda_u245, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), ComposableLambdaKt.rememberComposableLambda(-307734150, true, new ThinkingFullDialogKt$ThinkingFullDialog$3$1$1$3(state3, mutableIntState, list, str, mutableState2, function4), $composer2, 54), $composer2, 48, 0);
                                    $composer2.endReplaceGroup();
                                }
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                            localMap$iv$iv2 = localMap$iv$iv;
                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                            int i13 = ($changed$iv$iv$iv2 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            int i14 = ((384 >> 6) & 112) | 6;
                            RowScope $this$invoke_u24lambda_u245_u24lambda_u244 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer, 130078360, "C100@4670L790,116@5507L558,116@5481L689,127@6191L133:ThinkingFullDialog.kt#6dln9g");
                            Modifier modifier$iv5 = RowScope.weight$default($this$invoke_u24lambda_u245_u24lambda_u244, Modifier.INSTANCE, 1.0f, false, 2, null);
                            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                            Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                            int $changed$iv$iv6 = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                            localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer, modifier$iv5);
                            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer.startReusableNode();
                            if ($composer.getInserting()) {
                                function2 = constructor2;
                                $composer.createNode(function2);
                            } else {
                                function2 = constructor2;
                                $composer.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                                localMap$iv$iv4 = localMap$iv$iv3;
                                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                }
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                                int i15 = ($changed$iv$iv$iv6 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                                int i16 = ((0 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer, 1300538544, "C102@4776L44,101@4735L270,108@5071L202,113@5371L11,107@5030L408:ThinkingFullDialog.kt#6dln9g");
                                mutableState2 = mutableState;
                                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.thinking_full_title, $composer, 0), (Modifier) null, j, TextUnitKt.getSp(15), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 0, 131026);
                                String strStringResource3 = StringResources_androidKt.stringResource(R.string.thinking_full_char_count, new Object[]{NumberFormat.getIntegerInstance().format(Integer.valueOf(str.length()))}, $composer, 0);
                                long sp3 = TextUnitKt.getSp(11);
                                long onSurface3 = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface();
                                TextKt.m3225Text4IGK_g(strStringResource3, (Modifier) null, Color.m5201copywmQWz5c(onSurface3, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurface3) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurface3) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurface3) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurface3) : 0.0f), sp3, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131058);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.startReplaceGroup(-1104156893);
                                ComposerKt.sourceInformation($composer, "CC(remember):ThinkingFullDialog.kt#9igjgp");
                                invalid$iv = $composer.changedInstance(clipboardManager) | $composer.changed(str) | $composer.changedInstance(context);
                                it$iv = $composer.rememberedValue();
                                if (invalid$iv) {
                                    Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.ThinkingFullDialogKt$ThinkingFullDialog$3$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return ThinkingFullDialogKt.AnonymousClass3.AnonymousClass1.invoke$lambda$5$lambda$3$lambda$2$lambda$1(clipboardManager, str, context);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv4);
                                    it$iv = value$iv4;
                                } else {
                                    Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.chat.ThinkingFullDialogKt$ThinkingFullDialog$3$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return ThinkingFullDialogKt.AnonymousClass3.AnonymousClass1.invoke$lambda$5$lambda$3$lambda$2$lambda$1(clipboardManager, str, context);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv5);
                                    it$iv = value$iv5;
                                }
                                $composer.endReplaceGroup();
                                MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$ThinkingFullDialogKt.INSTANCE.m10638getLambda1$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
                                MinisButtonKt.MinisTextButton(function3, null, false, null, null, null, null, null, null, ComposableSingletons$ThinkingFullDialogKt.INSTANCE.m10639getLambda2$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                DividerKt.m2604HorizontalDivider9IZ8Weo(null, 0.0f, 0L, $composer, 0, 7);
                                list = ThinkingFullDialogKt.ThinkingFullDialog$lambda$1(state);
                                if (list == null) {
                                    $composer2 = $composer;
                                    $composer2.startReplaceGroup(-899972795);
                                    ComposerKt.sourceInformation($composer2, "134@6469L191");
                                    Modifier modifier$iv6 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                                    Alignment contentAlignment$iv3 = Alignment.INSTANCE.getCenter();
                                    ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                    MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                                    int $changed$iv$iv7 = (54 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                    CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
                                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!($composer2.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer2.startReusableNode();
                                    if ($composer2.getInserting()) {
                                        $composer2.createNode(constructor3);
                                    } else {
                                        $composer2.useNode();
                                    }
                                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer2);
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                                    }
                                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash7);
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i17 = ($changed$iv$iv$iv7 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                    BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                                    int i18 = ((54 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 131904384, "C135@6560L78:ThinkingFullDialog.kt#6dln9g");
                                    ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(24)), 0L, Dp.m7946constructorimpl(2), 0L, 0, $composer2, 390, 26);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    $composer2.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    $composer2.endReplaceGroup();
                                } else {
                                    $composer2 = $composer;
                                    $composer2.startReplaceGroup(-899677706);
                                    ComposerKt.sourceInformation($composer2, "138@6718L23,139@6828L2004,139@6762L2070");
                                    LazyListState state4 = LazyListStateKt.rememberLazyListState(0, 0, $composer2, 0, 3);
                                    SelectionContainerKt.SelectionContainer(ColumnScope.weight$default($this$invoke_u24lambda_u245, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), ComposableLambdaKt.rememberComposableLambda(-307734150, true, new ThinkingFullDialogKt$ThinkingFullDialog$3$1$1$3(state4, mutableIntState, list, str, mutableState2, function4), $composer2, 54), $composer2, 48, 0);
                                    $composer2.endReplaceGroup();
                                }
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                            localMap$iv$iv4 = localMap$iv$iv3;
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash6);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                            int i19 = ($changed$iv$iv$iv6 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                            int i110 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, 1300538544, "C102@4776L44,101@4735L270,108@5071L202,113@5371L11,107@5030L408:ThinkingFullDialog.kt#6dln9g");
                            mutableState2 = mutableState;
                            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.thinking_full_title, $composer, 0), (Modifier) null, j, TextUnitKt.getSp(15), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 0, 131026);
                            String strStringResource4 = StringResources_androidKt.stringResource(R.string.thinking_full_char_count, new Object[]{NumberFormat.getIntegerInstance().format(Integer.valueOf(str.length()))}, $composer, 0);
                            long sp4 = TextUnitKt.getSp(11);
                            long onSurface4 = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface();
                            TextKt.m3225Text4IGK_g(strStringResource4, (Modifier) null, Color.m5201copywmQWz5c(onSurface4, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurface4) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurface4) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurface4) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurface4) : 0.0f), sp4, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131058);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.startReplaceGroup(-1104156893);
                            ComposerKt.sourceInformation($composer, "CC(remember):ThinkingFullDialog.kt#9igjgp");
                            invalid$iv = $composer.changedInstance(clipboardManager) | $composer.changed(str) | $composer.changedInstance(context);
                            it$iv = $composer.rememberedValue();
                            if (invalid$iv) {
                                Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.chat.ThinkingFullDialogKt$ThinkingFullDialog$3$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return ThinkingFullDialogKt.AnonymousClass3.AnonymousClass1.invoke$lambda$5$lambda$3$lambda$2$lambda$1(clipboardManager, str, context);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv6);
                                it$iv = value$iv6;
                            } else {
                                Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.chat.ThinkingFullDialogKt$ThinkingFullDialog$3$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return ThinkingFullDialogKt.AnonymousClass3.AnonymousClass1.invoke$lambda$5$lambda$3$lambda$2$lambda$1(clipboardManager, str, context);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv7);
                                it$iv = value$iv7;
                            }
                            $composer.endReplaceGroup();
                            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$ThinkingFullDialogKt.INSTANCE.m10638getLambda1$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
                            MinisButtonKt.MinisTextButton(function3, null, false, null, null, null, null, null, null, ComposableSingletons$ThinkingFullDialogKt.INSTANCE.m10639getLambda2$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            DividerKt.m2604HorizontalDivider9IZ8Weo(null, 0.0f, 0L, $composer, 0, 7);
                            list = ThinkingFullDialogKt.ThinkingFullDialog$lambda$1(state);
                            if (list == null) {
                                $composer2 = $composer;
                                $composer2.startReplaceGroup(-899972795);
                                ComposerKt.sourceInformation($composer2, "134@6469L191");
                                Modifier modifier$iv7 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                                Alignment contentAlignment$iv4 = Alignment.INSTANCE.getCenter();
                                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                MeasurePolicy measurePolicy$iv8 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
                                int $changed$iv$iv8 = (54 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                CompositionLocalMap localMap$iv$iv9 = $composer2.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
                                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer2.startReusableNode();
                                if ($composer2.getInserting()) {
                                    $composer2.createNode(constructor3);
                                } else {
                                    $composer2.useNode();
                                }
                                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer2);
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                                }
                                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash8);
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                                int i111 = ($changed$iv$iv$iv8 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                                int i112 = ((54 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer2, 131904384, "C135@6560L78:ThinkingFullDialog.kt#6dln9g");
                                ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(24)), 0L, Dp.m7946constructorimpl(2), 0L, 0, $composer2, 390, 26);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                $composer2.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                $composer2.endReplaceGroup();
                            } else {
                                $composer2 = $composer;
                                $composer2.startReplaceGroup(-899677706);
                                ComposerKt.sourceInformation($composer2, "138@6718L23,139@6828L2004,139@6762L2070");
                                LazyListState state5 = LazyListStateKt.rememberLazyListState(0, 0, $composer2, 0, 3);
                                SelectionContainerKt.SelectionContainer(ColumnScope.weight$default($this$invoke_u24lambda_u245, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), ComposableLambdaKt.rememberComposableLambda(-307734150, true, new ThinkingFullDialogKt$ThinkingFullDialog$3$1$1$3(state5, mutableIntState, list, str, mutableState2, function4), $composer2, 54), $composer2, 48, 0);
                                $composer2.endReplaceGroup();
                            }
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        mutableState = mutableState3;
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                        int i20 = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        int i21 = ((6 >> 6) & 112) | 6;
                        $this$invoke_u24lambda_u245 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer, -901835150, "C96@4439L1903,131@6359L19:ThinkingFullDialog.kt#6dln9g");
                        Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                        Modifier modifier$iv$iv2 = PaddingKt.m838paddingqDBjuR0(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(4), Dp.m7946constructorimpl(8));
                        ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv9 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, centerVertically2, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv9 = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv2);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            function1 = constructor;
                            $composer.createNode(function1);
                        } else {
                            function1 = constructor;
                            $composer.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                            localMap$iv$iv2 = localMap$iv$iv;
                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
                            int i113 = ($changed$iv$iv$iv9 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            int i114 = ((384 >> 6) & 112) | 6;
                            RowScope $this$invoke_u24lambda_u245_u24lambda_u245 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer, 130078360, "C100@4670L790,116@5507L558,116@5481L689,127@6191L133:ThinkingFullDialog.kt#6dln9g");
                            Modifier modifier$iv8 = RowScope.weight$default($this$invoke_u24lambda_u245_u24lambda_u245, Modifier.INSTANCE, 1.0f, false, 2, null);
                            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
                            Alignment.Horizontal horizontalAlignment$iv4 = Alignment.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv10 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                            int $changed$iv$iv10 = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                            localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer, modifier$iv8);
                            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer.startReusableNode();
                            if ($composer.getInserting()) {
                                function2 = constructor2;
                                $composer.createNode(function2);
                            } else {
                                function2 = constructor2;
                                $composer.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                                localMap$iv$iv4 = localMap$iv$iv3;
                                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                }
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv10, ComposeUiNode.INSTANCE.getSetModifier());
                                int i115 = ($changed$iv$iv$iv10 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                                int i116 = ((0 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer, 1300538544, "C102@4776L44,101@4735L270,108@5071L202,113@5371L11,107@5030L408:ThinkingFullDialog.kt#6dln9g");
                                mutableState2 = mutableState;
                                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.thinking_full_title, $composer, 0), (Modifier) null, j, TextUnitKt.getSp(15), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 0, 131026);
                                String strStringResource5 = StringResources_androidKt.stringResource(R.string.thinking_full_char_count, new Object[]{NumberFormat.getIntegerInstance().format(Integer.valueOf(str.length()))}, $composer, 0);
                                long sp5 = TextUnitKt.getSp(11);
                                long onSurface5 = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface();
                                TextKt.m3225Text4IGK_g(strStringResource5, (Modifier) null, Color.m5201copywmQWz5c(onSurface5, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurface5) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurface5) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurface5) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurface5) : 0.0f), sp5, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131058);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.startReplaceGroup(-1104156893);
                                ComposerKt.sourceInformation($composer, "CC(remember):ThinkingFullDialog.kt#9igjgp");
                                invalid$iv = $composer.changedInstance(clipboardManager) | $composer.changed(str) | $composer.changedInstance(context);
                                it$iv = $composer.rememberedValue();
                                if (invalid$iv) {
                                    Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.chat.ThinkingFullDialogKt$ThinkingFullDialog$3$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return ThinkingFullDialogKt.AnonymousClass3.AnonymousClass1.invoke$lambda$5$lambda$3$lambda$2$lambda$1(clipboardManager, str, context);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv8);
                                    it$iv = value$iv8;
                                } else {
                                    Object value$iv9 = new Function0() { // from class: com.openminis.app.ui.chat.ThinkingFullDialogKt$ThinkingFullDialog$3$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return ThinkingFullDialogKt.AnonymousClass3.AnonymousClass1.invoke$lambda$5$lambda$3$lambda$2$lambda$1(clipboardManager, str, context);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv9);
                                    it$iv = value$iv9;
                                }
                                $composer.endReplaceGroup();
                                MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$ThinkingFullDialogKt.INSTANCE.m10638getLambda1$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
                                MinisButtonKt.MinisTextButton(function3, null, false, null, null, null, null, null, null, ComposableSingletons$ThinkingFullDialogKt.INSTANCE.m10639getLambda2$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                DividerKt.m2604HorizontalDivider9IZ8Weo(null, 0.0f, 0L, $composer, 0, 7);
                                list = ThinkingFullDialogKt.ThinkingFullDialog$lambda$1(state);
                                if (list == null) {
                                    $composer2 = $composer;
                                    $composer2.startReplaceGroup(-899972795);
                                    ComposerKt.sourceInformation($composer2, "134@6469L191");
                                    Modifier modifier$iv9 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                                    Alignment contentAlignment$iv5 = Alignment.INSTANCE.getCenter();
                                    ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                    MeasurePolicy measurePolicy$iv11 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, false);
                                    int $changed$iv$iv11 = (54 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                    CompositionLocalMap localMap$iv$iv10 = $composer2.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer2, modifier$iv9);
                                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!($composer2.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer2.startReusableNode();
                                    if ($composer2.getInserting()) {
                                        $composer2.createNode(constructor3);
                                    } else {
                                        $composer2.useNode();
                                    }
                                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer2);
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                                    }
                                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash11);
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i117 = ($changed$iv$iv$iv11 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                    BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                                    int i118 = ((54 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 131904384, "C135@6560L78:ThinkingFullDialog.kt#6dln9g");
                                    ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(24)), 0L, Dp.m7946constructorimpl(2), 0L, 0, $composer2, 390, 26);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    $composer2.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    $composer2.endReplaceGroup();
                                } else {
                                    $composer2 = $composer;
                                    $composer2.startReplaceGroup(-899677706);
                                    ComposerKt.sourceInformation($composer2, "138@6718L23,139@6828L2004,139@6762L2070");
                                    LazyListState state6 = LazyListStateKt.rememberLazyListState(0, 0, $composer2, 0, 3);
                                    SelectionContainerKt.SelectionContainer(ColumnScope.weight$default($this$invoke_u24lambda_u245, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), ComposableLambdaKt.rememberComposableLambda(-307734150, true, new ThinkingFullDialogKt$ThinkingFullDialog$3$1$1$3(state6, mutableIntState, list, str, mutableState2, function4), $composer2, 54), $composer2, 48, 0);
                                    $composer2.endReplaceGroup();
                                }
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                            localMap$iv$iv4 = localMap$iv$iv3;
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash10);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv10, ComposeUiNode.INSTANCE.getSetModifier());
                            int i119 = ($changed$iv$iv$iv10 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                            int i1110 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, 1300538544, "C102@4776L44,101@4735L270,108@5071L202,113@5371L11,107@5030L408:ThinkingFullDialog.kt#6dln9g");
                            mutableState2 = mutableState;
                            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.thinking_full_title, $composer, 0), (Modifier) null, j, TextUnitKt.getSp(15), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 0, 131026);
                            String strStringResource6 = StringResources_androidKt.stringResource(R.string.thinking_full_char_count, new Object[]{NumberFormat.getIntegerInstance().format(Integer.valueOf(str.length()))}, $composer, 0);
                            long sp6 = TextUnitKt.getSp(11);
                            long onSurface6 = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface();
                            TextKt.m3225Text4IGK_g(strStringResource6, (Modifier) null, Color.m5201copywmQWz5c(onSurface6, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurface6) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurface6) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurface6) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurface6) : 0.0f), sp6, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131058);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.startReplaceGroup(-1104156893);
                            ComposerKt.sourceInformation($composer, "CC(remember):ThinkingFullDialog.kt#9igjgp");
                            invalid$iv = $composer.changedInstance(clipboardManager) | $composer.changed(str) | $composer.changedInstance(context);
                            it$iv = $composer.rememberedValue();
                            if (invalid$iv) {
                                Object value$iv10 = new Function0() { // from class: com.openminis.app.ui.chat.ThinkingFullDialogKt$ThinkingFullDialog$3$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return ThinkingFullDialogKt.AnonymousClass3.AnonymousClass1.invoke$lambda$5$lambda$3$lambda$2$lambda$1(clipboardManager, str, context);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv10);
                                it$iv = value$iv10;
                            } else {
                                Object value$iv11 = new Function0() { // from class: com.openminis.app.ui.chat.ThinkingFullDialogKt$ThinkingFullDialog$3$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return ThinkingFullDialogKt.AnonymousClass3.AnonymousClass1.invoke$lambda$5$lambda$3$lambda$2$lambda$1(clipboardManager, str, context);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv11);
                                it$iv = value$iv11;
                            }
                            $composer.endReplaceGroup();
                            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$ThinkingFullDialogKt.INSTANCE.m10638getLambda1$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
                            MinisButtonKt.MinisTextButton(function3, null, false, null, null, null, null, null, null, ComposableSingletons$ThinkingFullDialogKt.INSTANCE.m10639getLambda2$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            DividerKt.m2604HorizontalDivider9IZ8Weo(null, 0.0f, 0L, $composer, 0, 7);
                            list = ThinkingFullDialogKt.ThinkingFullDialog$lambda$1(state);
                            if (list == null) {
                                $composer2 = $composer;
                                $composer2.startReplaceGroup(-899972795);
                                ComposerKt.sourceInformation($composer2, "134@6469L191");
                                Modifier modifier$iv10 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                                Alignment contentAlignment$iv6 = Alignment.INSTANCE.getCenter();
                                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                MeasurePolicy measurePolicy$iv12 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv6, false);
                                int $changed$iv$iv12 = (54 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                CompositionLocalMap localMap$iv$iv11 = $composer2.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer2, modifier$iv10);
                                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv12 = (($changed$iv$iv12 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer2.startReusableNode();
                                if ($composer2.getInserting()) {
                                    $composer2.createNode(constructor3);
                                } else {
                                    $composer2.useNode();
                                }
                                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer2);
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash12 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                                }
                                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash12);
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv12, ComposeUiNode.INSTANCE.getSetModifier());
                                int i1111 = ($changed$iv$iv$iv12 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                                int i1112 = ((54 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer2, 131904384, "C135@6560L78:ThinkingFullDialog.kt#6dln9g");
                                ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(24)), 0L, Dp.m7946constructorimpl(2), 0L, 0, $composer2, 390, 26);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                $composer2.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                $composer2.endReplaceGroup();
                            } else {
                                $composer2 = $composer;
                                $composer2.startReplaceGroup(-899677706);
                                ComposerKt.sourceInformation($composer2, "138@6718L23,139@6828L2004,139@6762L2070");
                                LazyListState state7 = LazyListStateKt.rememberLazyListState(0, 0, $composer2, 0, 3);
                                SelectionContainerKt.SelectionContainer(ColumnScope.weight$default($this$invoke_u24lambda_u245, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), ComposableLambdaKt.rememberComposableLambda(-307734150, true, new ThinkingFullDialogKt$ThinkingFullDialog$3$1$1$3(state7, mutableIntState, list, str, mutableState2, function4), $composer2, 54), $composer2, 48, 0);
                                $composer2.endReplaceGroup();
                            }
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        localMap$iv$iv2 = localMap$iv$iv;
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash9);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
                        int i1113 = ($changed$iv$iv$iv9 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i1114 = ((384 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u245_u24lambda_u246 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer, 130078360, "C100@4670L790,116@5507L558,116@5481L689,127@6191L133:ThinkingFullDialog.kt#6dln9g");
                        Modifier modifier$iv11 = RowScope.weight$default($this$invoke_u24lambda_u245_u24lambda_u246, Modifier.INSTANCE, 1.0f, false, 2, null);
                        ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv5 = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv13 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv5, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv13 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer, modifier$iv11);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv13 = (($changed$iv$iv13 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            function2 = constructor2;
                            $composer.createNode(function2);
                        } else {
                            function2 = constructor2;
                            $composer.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash13 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                            localMap$iv$iv4 = localMap$iv$iv3;
                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv13, ComposeUiNode.INSTANCE.getSetModifier());
                            int i1115 = ($changed$iv$iv$iv13 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
                            int i1116 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, 1300538544, "C102@4776L44,101@4735L270,108@5071L202,113@5371L11,107@5030L408:ThinkingFullDialog.kt#6dln9g");
                            mutableState2 = mutableState;
                            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.thinking_full_title, $composer, 0), (Modifier) null, j, TextUnitKt.getSp(15), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 0, 131026);
                            String strStringResource7 = StringResources_androidKt.stringResource(R.string.thinking_full_char_count, new Object[]{NumberFormat.getIntegerInstance().format(Integer.valueOf(str.length()))}, $composer, 0);
                            long sp7 = TextUnitKt.getSp(11);
                            long onSurface7 = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface();
                            TextKt.m3225Text4IGK_g(strStringResource7, (Modifier) null, Color.m5201copywmQWz5c(onSurface7, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurface7) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurface7) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurface7) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurface7) : 0.0f), sp7, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131058);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.startReplaceGroup(-1104156893);
                            ComposerKt.sourceInformation($composer, "CC(remember):ThinkingFullDialog.kt#9igjgp");
                            invalid$iv = $composer.changedInstance(clipboardManager) | $composer.changed(str) | $composer.changedInstance(context);
                            it$iv = $composer.rememberedValue();
                            if (invalid$iv) {
                                Object value$iv12 = new Function0() { // from class: com.openminis.app.ui.chat.ThinkingFullDialogKt$ThinkingFullDialog$3$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return ThinkingFullDialogKt.AnonymousClass3.AnonymousClass1.invoke$lambda$5$lambda$3$lambda$2$lambda$1(clipboardManager, str, context);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv12);
                                it$iv = value$iv12;
                            } else {
                                Object value$iv13 = new Function0() { // from class: com.openminis.app.ui.chat.ThinkingFullDialogKt$ThinkingFullDialog$3$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return ThinkingFullDialogKt.AnonymousClass3.AnonymousClass1.invoke$lambda$5$lambda$3$lambda$2$lambda$1(clipboardManager, str, context);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv13);
                                it$iv = value$iv13;
                            }
                            $composer.endReplaceGroup();
                            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$ThinkingFullDialogKt.INSTANCE.m10638getLambda1$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
                            MinisButtonKt.MinisTextButton(function3, null, false, null, null, null, null, null, null, ComposableSingletons$ThinkingFullDialogKt.INSTANCE.m10639getLambda2$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            DividerKt.m2604HorizontalDivider9IZ8Weo(null, 0.0f, 0L, $composer, 0, 7);
                            list = ThinkingFullDialogKt.ThinkingFullDialog$lambda$1(state);
                            if (list == null) {
                                $composer2 = $composer;
                                $composer2.startReplaceGroup(-899972795);
                                ComposerKt.sourceInformation($composer2, "134@6469L191");
                                Modifier modifier$iv12 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                                Alignment contentAlignment$iv7 = Alignment.INSTANCE.getCenter();
                                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                MeasurePolicy measurePolicy$iv14 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv7, false);
                                int $changed$iv$iv14 = (54 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                CompositionLocalMap localMap$iv$iv12 = $composer2.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer2, modifier$iv12);
                                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv14 = (($changed$iv$iv14 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer2.startReusableNode();
                                if ($composer2.getInserting()) {
                                    $composer2.createNode(constructor3);
                                } else {
                                    $composer2.useNode();
                                }
                                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer2);
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash14 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                                }
                                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash14);
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv14, ComposeUiNode.INSTANCE.getSetModifier());
                                int i1117 = ($changed$iv$iv$iv14 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                                int i1118 = ((54 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer2, 131904384, "C135@6560L78:ThinkingFullDialog.kt#6dln9g");
                                ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(24)), 0L, Dp.m7946constructorimpl(2), 0L, 0, $composer2, 390, 26);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                $composer2.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                $composer2.endReplaceGroup();
                            } else {
                                $composer2 = $composer;
                                $composer2.startReplaceGroup(-899677706);
                                ComposerKt.sourceInformation($composer2, "138@6718L23,139@6828L2004,139@6762L2070");
                                LazyListState state8 = LazyListStateKt.rememberLazyListState(0, 0, $composer2, 0, 3);
                                SelectionContainerKt.SelectionContainer(ColumnScope.weight$default($this$invoke_u24lambda_u245, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), ComposableLambdaKt.rememberComposableLambda(-307734150, true, new ThinkingFullDialogKt$ThinkingFullDialog$3$1$1$3(state8, mutableIntState, list, str, mutableState2, function4), $composer2, 54), $composer2, 48, 0);
                                $composer2.endReplaceGroup();
                            }
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        localMap$iv$iv4 = localMap$iv$iv3;
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash13);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv13, ComposeUiNode.INSTANCE.getSetModifier());
                        int i1119 = ($changed$iv$iv$iv13 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance8 = ColumnScopeInstance.INSTANCE;
                        int i11110 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, 1300538544, "C102@4776L44,101@4735L270,108@5071L202,113@5371L11,107@5030L408:ThinkingFullDialog.kt#6dln9g");
                        mutableState2 = mutableState;
                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.thinking_full_title, $composer, 0), (Modifier) null, j, TextUnitKt.getSp(15), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 0, 131026);
                        String strStringResource8 = StringResources_androidKt.stringResource(R.string.thinking_full_char_count, new Object[]{NumberFormat.getIntegerInstance().format(Integer.valueOf(str.length()))}, $composer, 0);
                        long sp8 = TextUnitKt.getSp(11);
                        long onSurface8 = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface();
                        TextKt.m3225Text4IGK_g(strStringResource8, (Modifier) null, Color.m5201copywmQWz5c(onSurface8, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurface8) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurface8) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurface8) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurface8) : 0.0f), sp8, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131058);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.startReplaceGroup(-1104156893);
                        ComposerKt.sourceInformation($composer, "CC(remember):ThinkingFullDialog.kt#9igjgp");
                        invalid$iv = $composer.changedInstance(clipboardManager) | $composer.changed(str) | $composer.changedInstance(context);
                        it$iv = $composer.rememberedValue();
                        if (invalid$iv) {
                            Object value$iv14 = new Function0() { // from class: com.openminis.app.ui.chat.ThinkingFullDialogKt$ThinkingFullDialog$3$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ThinkingFullDialogKt.AnonymousClass3.AnonymousClass1.invoke$lambda$5$lambda$3$lambda$2$lambda$1(clipboardManager, str, context);
                                }
                            };
                            $composer.updateRememberedValue(value$iv14);
                            it$iv = value$iv14;
                        } else {
                            Object value$iv15 = new Function0() { // from class: com.openminis.app.ui.chat.ThinkingFullDialogKt$ThinkingFullDialog$3$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ThinkingFullDialogKt.AnonymousClass3.AnonymousClass1.invoke$lambda$5$lambda$3$lambda$2$lambda$1(clipboardManager, str, context);
                                }
                            };
                            $composer.updateRememberedValue(value$iv15);
                            it$iv = value$iv15;
                        }
                        $composer.endReplaceGroup();
                        MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$ThinkingFullDialogKt.INSTANCE.m10638getLambda1$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
                        MinisButtonKt.MinisTextButton(function3, null, false, null, null, null, null, null, null, ComposableSingletons$ThinkingFullDialogKt.INSTANCE.m10639getLambda2$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        DividerKt.m2604HorizontalDivider9IZ8Weo(null, 0.0f, 0L, $composer, 0, 7);
                        list = ThinkingFullDialogKt.ThinkingFullDialog$lambda$1(state);
                        if (list == null) {
                            $composer2 = $composer;
                            $composer2.startReplaceGroup(-899972795);
                            ComposerKt.sourceInformation($composer2, "134@6469L191");
                            Modifier modifier$iv13 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                            Alignment contentAlignment$iv8 = Alignment.INSTANCE.getCenter();
                            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv15 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv8, false);
                            int $changed$iv$iv15 = (54 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                            CompositionLocalMap localMap$iv$iv13 = $composer2.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer2, modifier$iv13);
                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv15 = (($changed$iv$iv15 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer2.startReusableNode();
                            if ($composer2.getInserting()) {
                                $composer2.createNode(constructor3);
                            } else {
                                $composer2.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer2);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash15 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                            }
                            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash15);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv15, ComposeUiNode.INSTANCE.getSetModifier());
                            int i11111 = ($changed$iv$iv$iv15 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
                            int i11112 = ((54 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, 131904384, "C135@6560L78:ThinkingFullDialog.kt#6dln9g");
                            ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(24)), 0L, Dp.m7946constructorimpl(2), 0L, 0, $composer2, 390, 26);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2 = $composer;
                            $composer2.startReplaceGroup(-899677706);
                            ComposerKt.sourceInformation($composer2, "138@6718L23,139@6828L2004,139@6762L2070");
                            LazyListState state9 = LazyListStateKt.rememberLazyListState(0, 0, $composer2, 0, 3);
                            SelectionContainerKt.SelectionContainer(ColumnScope.weight$default($this$invoke_u24lambda_u245, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), ComposableLambdaKt.rememberComposableLambda(-307734150, true, new ThinkingFullDialogKt$ThinkingFullDialog$3$1$1$3(state9, mutableIntState, list, str, mutableState2, function4), $composer2, 54), $composer2, 48, 0);
                            $composer2.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer2);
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
                    public static final Unit invoke$lambda$5$lambda$3$lambda$2$lambda$1(ClipboardManager $clipboard, String $content, Context $context) {
                        try {
                            $clipboard.setText(new AnnotatedString(ThinkingChunking.INSTANCE.copyText($content), null, 2, null));
                            Toast.makeText($context, R.string.terminal_copied_all, 0).show();
                        } catch (RuntimeException e) {
                            Toast.makeText($context, R.string.thinking_full_copy_failed, 0).show();
                        }
                        return Unit.INSTANCE;
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C94@4365L4509,94@4322L4552:ThinkingFullDialog.kt#6dln9g");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1109717380, $changed2, -1, "com.openminis.app.ui.chat.ThinkingFullDialog.<anonymous> (ThinkingFullDialog.kt:94)");
                        }
                        SurfaceKt.m3075SurfaceT9BRK9s(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, 0L, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-436137961, true, new AnonymousClass1(clipboard, content, context, onDismiss, thinkingBlue, chunks$delegate, revealed$delegate, pacing$delegate, reveal), $composer3, 54), $composer3, 12582918, 126);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, (($dirty2 >> 3) & 14) | 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ThinkingFullDialogKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ThinkingFullDialogKt.ThinkingFullDialog$lambda$16(content, onDismiss, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<ThinkingChunking.Chunk> ThinkingFullDialog$lambda$1(State<? extends List<ThinkingChunking.Chunk>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int ThinkingFullDialog$lambda$3(MutableIntState $revealed$delegate) {
        MutableIntState $this$getValue$iv = $revealed$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ThinkingChunking.Pacing ThinkingFullDialog$lambda$6(MutableState<ThinkingChunking.Pacing> mutableState) {
        MutableState<ThinkingChunking.Pacing> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final void ThinkingFullDialog$lambda$10(MutableState<Long> mutableState, long j) {
        mutableState.setValue(Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long ThinkingFullDialog$lambda$9(MutableState<Long> mutableState) {
        MutableState<Long> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThinkingFullDialog$lambda$15$lambda$14(State $chunks$delegate, MutableIntState $revealed$delegate, MutableState $batchStartedAt$delegate, MutableState $pacing$delegate) {
        List<ThinkingChunking.Chunk> listThinkingFullDialog$lambda$1 = ThinkingFullDialog$lambda$1($chunks$delegate);
        if (listThinkingFullDialog$lambda$1 == null) {
            return null;
        }
        if (ThinkingChunking.INSTANCE.hasMore(ThinkingFullDialog$lambda$3($revealed$delegate), listThinkingFullDialog$lambda$1.size())) {
            ThinkingFullDialog$lambda$10($batchStartedAt$delegate, System.currentTimeMillis());
            $revealed$delegate.setIntValue(ThinkingChunking.INSTANCE.nextCount(ThinkingFullDialog$lambda$3($revealed$delegate), listThinkingFullDialog$lambda$1.size(), ThinkingFullDialog$lambda$6($pacing$delegate)));
        }
        return Unit.INSTANCE;
    }
}
