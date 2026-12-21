package com.mibot.cap.phone.a11y;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.core.app.NotificationCompat;
import com.mibot.settings.AppAccessStore;
import com.mibot.ui.theme.MikaThemeKt;
import com.omegabot.ui.OmegaRadius;
import com.omegabot.ui.OmegaType;
import com.openminis.app.R;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: ScreenShareConsent.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a.\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0080@¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"requestScreenShare", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/mibot/cap/phone/a11y/ScreenAccessibility;", "store", "Lcom/mibot/settings/AppAccessStore;", "pkg", "", "label", "(Lcom/mibot/cap/phone/a11y/ScreenAccessibility;Lcom/mibot/settings/AppAccessStore;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ScreenShareConsentKt {
    /* JADX WARN: Type inference failed for: r0v3, types: [T, com.mibot.cap.phone.a11y.OverlayWindow] */
    public static final Object requestScreenShare(ScreenAccessibility service, final AppAccessStore store, final String pkg, final String label, Continuation<? super Boolean> continuation) throws Exception {
        CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellable$iv.initCancellability();
        final CancellableContinuationImpl continuation2 = cancellable$iv;
        final AutoCloseable protection = store.protectUi();
        final Ref.ObjectRef window = new Ref.ObjectRef();
        window.element = OverlayHost.open$default(service.overlays(), new OverlayPlacement(17, 0, 0, 6, null), new Function0<Unit>() { // from class: com.mibot.cap.phone.a11y.ScreenShareConsentKt$requestScreenShare$2$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws Exception {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() throws Exception {
                ScreenShareConsentKt.requestScreenShare$lambda$1$finish(continuation2, window, protection, pkg, store, 0);
            }
        }, false, ComposableLambdaKt.composableLambdaInstance(1023253617, true, new Function2<Composer, Integer, Unit>() { // from class: com.mibot.cap.phone.a11y.ScreenShareConsentKt$requestScreenShare$2$2
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer $composer, int $changed) {
                ComposerKt.sourceInformation($composer, "C31@1358L904,31@1348L914:ScreenShareConsent.kt#9gv6g4");
                if (($changed & 3) != 2 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1023253617, $changed, -1, "com.mibot.cap.phone.a11y.requestScreenShare.<anonymous>.<anonymous> (ScreenShareConsent.kt:31)");
                    }
                    final String str = label;
                    final CancellableContinuation<Boolean> cancellableContinuation = continuation2;
                    final Ref.ObjectRef<OverlayWindow> objectRef = window;
                    final AutoCloseable autoCloseable = protection;
                    final String str2 = pkg;
                    final AppAccessStore appAccessStore = store;
                    MikaThemeKt.MikaTheme(false, false, ComposableLambdaKt.rememberComposableLambda(-262958041, true, new Function2<Composer, Integer, Unit>() { // from class: com.mibot.cap.phone.a11y.ScreenShareConsentKt$requestScreenShare$2$2.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer2, int $changed2) {
                            ComposerKt.sourceInformation($composer2, "C34@1571L11,36@1668L580,32@1376L872:ScreenShareConsent.kt#9gv6g4");
                            if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-262958041, $changed2, -1, "com.mibot.cap.phone.a11y.requestScreenShare.<anonymous>.<anonymous>.<anonymous> (ScreenShareConsent.kt:32)");
                                }
                                RoundedCornerShape roundedCornerShapeM1200RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9281getSheetD9Ej5fM());
                                long surfaceContainerHigh = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceContainerHigh();
                                float fM7946constructorimpl = Dp.m7946constructorimpl(12);
                                final String str3 = str;
                                final CancellableContinuation<Boolean> cancellableContinuation2 = cancellableContinuation;
                                final Ref.ObjectRef<OverlayWindow> objectRef2 = objectRef;
                                final AutoCloseable autoCloseable2 = autoCloseable;
                                final String str4 = str2;
                                final AppAccessStore appAccessStore2 = appAccessStore;
                                SurfaceKt.m3075SurfaceT9BRK9s(null, roundedCornerShapeM1200RoundedCornerShape0680j_4, surfaceContainerHigh, 0L, 0.0f, fM7946constructorimpl, null, ComposableLambdaKt.rememberComposableLambda(-1318210558, true, new Function2<Composer, Integer, Unit>() { // from class: com.mibot.cap.phone.a11y.ScreenShareConsentKt.requestScreenShare.2.2.1.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                        invoke(composer, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX WARN: Code duplicated, block: B:28:0x0247  */
                                    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
                                    public final void invoke(Composer $composer3, int $changed3) {
                                        Function0<ComposeUiNode> function0;
                                        CompositionLocalMap localMap$iv$iv;
                                        ComposerKt.sourceInformation($composer3, "C36@1670L576:ScreenShareConsent.kt#9gv6g4");
                                        if (($changed3 & 3) == 2 && $composer3.getSkipping()) {
                                            $composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1318210558, $changed3, -1, "com.mibot.cap.phone.a11y.requestScreenShare.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ScreenShareConsent.kt:36)");
                                        }
                                        Modifier modifier$iv = PaddingKt.m835padding3ABfNKs(SizeKt.m894widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(340), 1, null), Dp.m7946constructorimpl(20));
                                        String str5 = str3;
                                        final CancellableContinuation<Boolean> cancellableContinuation3 = cancellableContinuation2;
                                        final Ref.ObjectRef<OverlayWindow> objectRef3 = objectRef2;
                                        final AutoCloseable autoCloseable3 = autoCloseable2;
                                        final String str6 = str4;
                                        final AppAccessStore appAccessStore3 = appAccessStore2;
                                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                                        Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                                        int $changed$iv$iv = (6 << 3) & 112;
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
                                        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                                            localMap$iv$iv = localMap$iv$iv2;
                                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                            }
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                            int i = ($changed$iv$iv$iv >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                            int i2 = ((6 >> 6) & 112) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer3, 1480459320, "C37@1751L53,37@1746L98,38@1870L45,38@1865L51,39@1937L82,40@2040L84,41@2145L83:ScreenShareConsent.kt#9gv6g4");
                                            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.appaccess_share_title, new Object[]{str5}, $composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer3, 0, 0, 65534);
                                            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.appaccess_share_body, $composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131070);
                                            ButtonKt.TextButton(new Function0<Unit>() { // from class: com.mibot.cap.phone.a11y.ScreenShareConsentKt$requestScreenShare$2$2$1$1$1$1
                                                @Override // kotlin.jvm.functions.Function0
                                                public /* bridge */ /* synthetic */ Unit invoke() throws Exception {
                                                    invoke2();
                                                    return Unit.INSTANCE;
                                                }

                                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                                public final void invoke2() throws Exception {
                                                    ScreenShareConsentKt.requestScreenShare$lambda$1$finish(cancellableContinuation3, objectRef3, autoCloseable3, str6, appAccessStore3, 1);
                                                }
                                            }, null, false, null, null, null, null, null, null, ComposableSingletons$ScreenShareConsentKt.INSTANCE.m8566getLambda1$app_githubDebug(), $composer3, LZMA2Options.DICT_SIZE_MAX, 510);
                                            ButtonKt.TextButton(new Function0<Unit>() { // from class: com.mibot.cap.phone.a11y.ScreenShareConsentKt$requestScreenShare$2$2$1$1$1$2
                                                @Override // kotlin.jvm.functions.Function0
                                                public /* bridge */ /* synthetic */ Unit invoke() throws Exception {
                                                    invoke2();
                                                    return Unit.INSTANCE;
                                                }

                                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                                public final void invoke2() throws Exception {
                                                    ScreenShareConsentKt.requestScreenShare$lambda$1$finish(cancellableContinuation3, objectRef3, autoCloseable3, str6, appAccessStore3, 2);
                                                }
                                            }, null, false, null, null, null, null, null, null, ComposableSingletons$ScreenShareConsentKt.INSTANCE.m8567getLambda2$app_githubDebug(), $composer3, LZMA2Options.DICT_SIZE_MAX, 510);
                                            ButtonKt.TextButton(new Function0<Unit>() { // from class: com.mibot.cap.phone.a11y.ScreenShareConsentKt$requestScreenShare$2$2$1$1$1$3
                                                @Override // kotlin.jvm.functions.Function0
                                                public /* bridge */ /* synthetic */ Unit invoke() throws Exception {
                                                    invoke2();
                                                    return Unit.INSTANCE;
                                                }

                                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                                public final void invoke2() throws Exception {
                                                    ScreenShareConsentKt.requestScreenShare$lambda$1$finish(cancellableContinuation3, objectRef3, autoCloseable3, str6, appAccessStore3, 0);
                                                }
                                            }, null, false, null, null, null, null, null, null, ComposableSingletons$ScreenShareConsentKt.INSTANCE.m8568getLambda3$app_githubDebug(), $composer3, LZMA2Options.DICT_SIZE_MAX, 510);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            $composer3.endNode();
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                        localMap$iv$iv = localMap$iv$iv2;
                                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i3 = ($changed$iv$iv$iv >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                                        int i4 = ((6 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer3, 1480459320, "C37@1751L53,37@1746L98,38@1870L45,38@1865L51,39@1937L82,40@2040L84,41@2145L83:ScreenShareConsent.kt#9gv6g4");
                                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.appaccess_share_title, new Object[]{str5}, $composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer3, 0, 0, 65534);
                                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.appaccess_share_body, $composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131070);
                                        ButtonKt.TextButton(new Function0<Unit>() { // from class: com.mibot.cap.phone.a11y.ScreenShareConsentKt$requestScreenShare$2$2$1$1$1$1
                                            @Override // kotlin.jvm.functions.Function0
                                            public /* bridge */ /* synthetic */ Unit invoke() throws Exception {
                                                invoke2();
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                            public final void invoke2() throws Exception {
                                                ScreenShareConsentKt.requestScreenShare$lambda$1$finish(cancellableContinuation3, objectRef3, autoCloseable3, str6, appAccessStore3, 1);
                                            }
                                        }, null, false, null, null, null, null, null, null, ComposableSingletons$ScreenShareConsentKt.INSTANCE.m8566getLambda1$app_githubDebug(), $composer3, LZMA2Options.DICT_SIZE_MAX, 510);
                                        ButtonKt.TextButton(new Function0<Unit>() { // from class: com.mibot.cap.phone.a11y.ScreenShareConsentKt$requestScreenShare$2$2$1$1$1$2
                                            @Override // kotlin.jvm.functions.Function0
                                            public /* bridge */ /* synthetic */ Unit invoke() throws Exception {
                                                invoke2();
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                            public final void invoke2() throws Exception {
                                                ScreenShareConsentKt.requestScreenShare$lambda$1$finish(cancellableContinuation3, objectRef3, autoCloseable3, str6, appAccessStore3, 2);
                                            }
                                        }, null, false, null, null, null, null, null, null, ComposableSingletons$ScreenShareConsentKt.INSTANCE.m8567getLambda2$app_githubDebug(), $composer3, LZMA2Options.DICT_SIZE_MAX, 510);
                                        ButtonKt.TextButton(new Function0<Unit>() { // from class: com.mibot.cap.phone.a11y.ScreenShareConsentKt$requestScreenShare$2$2$1$1$1$3
                                            @Override // kotlin.jvm.functions.Function0
                                            public /* bridge */ /* synthetic */ Unit invoke() throws Exception {
                                                invoke2();
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                            public final void invoke2() throws Exception {
                                                ScreenShareConsentKt.requestScreenShare$lambda$1$finish(cancellableContinuation3, objectRef3, autoCloseable3, str6, appAccessStore3, 0);
                                            }
                                        }, null, false, null, null, null, null, null, null, ComposableSingletons$ScreenShareConsentKt.INSTANCE.m8568getLambda3$app_githubDebug(), $composer3, LZMA2Options.DICT_SIZE_MAX, 510);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        $composer3.endNode();
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, $composer2, 54), $composer2, 12779520, 89);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer2.skipToGroupEnd();
                        }
                    }, $composer, 54), $composer, 384, 3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }
        }), 4, null);
        if (window.element == 0) {
            requestScreenShare$lambda$1$finish(continuation2, window, protection, pkg, store, 0);
        }
        continuation2.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.mibot.cap.phone.a11y.ScreenShareConsentKt$requestScreenShare$2$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) throws Exception {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable it) throws Exception {
                OverlayWindow overlayWindow = window.element;
                if (overlayWindow != null) {
                    overlayWindow.close();
                }
                protection.close();
            }
        });
        Object result = cancellable$iv.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestScreenShare$lambda$1$finish(CancellableContinuation<? super Boolean> cancellableContinuation, Ref.ObjectRef<OverlayWindow> objectRef, AutoCloseable protection, String $pkg, AppAccessStore $store, int choice) throws Exception {
        Object objM13175constructorimpl;
        if (cancellableContinuation.isActive()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(ShareChoiceKt.applyShareChoice(choice, $pkg, $store)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = false;
            }
            boolean allowed = ((Boolean) objM13175constructorimpl).booleanValue();
            OverlayWindow overlayWindow = objectRef.element;
            if (overlayWindow != null) {
                overlayWindow.close();
            }
            protection.close();
            Boolean boolValueOf = Boolean.valueOf(allowed);
            Result.Companion companion3 = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m13175constructorimpl(boolValueOf));
        }
    }
}
