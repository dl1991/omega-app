package com.openminis.app.ui.settings;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.selection.SelectionContainerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.CodeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.BitmapPainter;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.core.graphics.drawable.DrawableKt;
import androidx.profileinstaller.ProfileVerifier;
import com.google.android.gms.common.internal.ImagesContract;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.AppBuildInfo;
import com.openminis.app.BuildConfig;
import com.openminis.app.R;
import com.openminis.app.ui.components.InAppBrowserLauncherKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AboutScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u001b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a\r\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0006\u001a\u0018\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0000¨\u0006\f"}, d2 = {"AboutScreen", "", "onBack", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ExternalLinkIcon", "(Landroidx/compose/runtime/Composer;I)V", "openUrl", "context", "Landroid/content/Context;", ImagesContract.URL, "", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AboutScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AboutScreen$lambda$0(Function0 function0, int i, Composer composer, int i2) {
        AboutScreen(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExternalLinkIcon$lambda$1(int i, Composer composer, int i2) {
        ExternalLinkIcon(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void AboutScreen(final Function0<Unit> onBack, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer $composer2 = $composer.startRestartGroup(-1685207735);
        ComposerKt.sourceInformation($composer2, "C(AboutScreen)40@1731L7,43@1823L36,43@1878L3996,43@1798L4076:AboutScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(onBack) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1685207735, $dirty2, -1, "com.openminis.app.ui.settings.AboutScreen (AboutScreen.kt:39)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context context = (Context) objConsume;
            final long tileBlue = OmegaTokens.INSTANCE.m9409getAccent0d7_KjU();
            SettingsComponentsKt.SettingsScaffold(StringResources_androidKt.stringResource(R.string.about_title, $composer2, 0), onBack, null, null, false, null, false, null, ComposableLambdaKt.rememberComposableLambda(-1824923221, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.AboutScreenKt.AboutScreen.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) throws PackageManager.NameNotFoundException {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope SettingsScaffold, Composer $composer3, int $changed2) throws PackageManager.NameNotFoundException {
                    Function0<ComposeUiNode> function0;
                    Object value$iv;
                    Function0<ComposeUiNode> function1;
                    Intrinsics.checkNotNullParameter(SettingsScaffold, "$this$SettingsScaffold");
                    ComposerKt.sourceInformation($composer3, "C44@1888L2864,110@4787L36,110@4825L767,110@4762L830,129@5808L20,131@5838L30:AboutScreen.kt#jsbuih");
                    if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1824923221, $changed2, -1, "com.openminis.app.ui.settings.AboutScreen.<anonymous> (AboutScreen.kt:44)");
                        }
                        Modifier modifier$iv$iv = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(24));
                        Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
                        Context context2 = context;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, centerHorizontally, $composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                        int $changed$iv$iv = (438 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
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
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                        int i = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        int i2 = ((438 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 873971371, "C51@2192L401,61@2765L11,64@2913L11,57@2606L737,78@3378L33,79@3451L10,77@3356L177,83@3568L187,88@3795L10,89@3856L11,82@3546L353,93@4037L53,94@4122L286,94@4103L305,102@4443L44,103@4527L10,104@4588L11,101@4421L321:AboutScreen.kt#jsbuih");
                        $composer3.startReplaceGroup(-803092959);
                        ComposerKt.sourceInformation($composer3, "CC(remember):AboutScreen.kt#9igjgp");
                        boolean invalid$iv = $composer3.changed(context2);
                        Object it$iv = $composer3.rememberedValue();
                        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                            Drawable drawable = context2.getPackageManager().getApplicationIcon(context2.getPackageName());
                            Intrinsics.checkNotNullExpressionValue(drawable, "getApplicationIcon(...)");
                            value$iv = new BitmapPainter(AndroidImageBitmap_androidKt.asImageBitmap(DrawableKt.toBitmap$default(drawable, 192, 192, null, 4, null)), 0L, 0L, 6, null);
                            $composer3.updateRememberedValue(value$iv);
                        } else {
                            value$iv = it$iv;
                        }
                        BitmapPainter iconPainter = (BitmapPainter) value$iv;
                        $composer3.endReplaceGroup();
                        Modifier modifier$iv = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(80)), RoundedCornerShapeKt.getCircleShape()), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceContainerLow(), null, 2, null), Dp.m7946constructorimpl((float) 0.5d), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant(), RoundedCornerShapeKt.getCircleShape());
                        Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                        int $changed$iv$iv2 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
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
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                        int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        int i4 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -29366519, "C69@3094L235:AboutScreen.kt#jsbuih");
                        ImageKt.Image(iconPainter, (String) null, ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(80)), RoundedCornerShapeKt.getCircleShape()), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, $composer3, 48, 120);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.app_name, $composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getTitleLarge(), $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65502);
                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.about_version_format, new Object[]{BuildConfig.VERSION_NAME, "11"}, $composer3, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, 0, 0, 65530);
                        $composer3.startReplaceGroup(-803034267);
                        ComposerKt.sourceInformation($composer3, "CC(remember):AboutScreen.kt#9igjgp");
                        boolean invalid$iv2 = $composer3.changed(context2);
                        Object it$iv2 = $composer3.rememberedValue();
                        if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv2 = AppBuildInfo.INSTANCE.buildDate(context2);
                            $composer3.updateRememberedValue(value$iv2);
                            it$iv2 = value$iv2;
                        }
                        final String buildDate = (String) it$iv2;
                        $composer3.endReplaceGroup();
                        SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(998450610, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.AboutScreenKt$AboutScreen$1$1$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed3) {
                                ComposerKt.sourceInformation($composer4, "C96@4166L54,97@4264L10,98@4328L11,95@4140L254:AboutScreen.kt#jsbuih");
                                if (($changed3 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(998450610, $changed3, -1, "com.openminis.app.ui.settings.AboutScreen.<anonymous>.<anonymous>.<anonymous> (AboutScreen.kt:95)");
                                    }
                                    String strStringResource = StringResources_androidKt.stringResource(R.string.about_built_format, new Object[]{buildDate}, $composer4, 0);
                                    TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodySmall();
                                    long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant();
                                    TextKt.m3225Text4IGK_g(strStringResource, (Modifier) null, Color.m5201copywmQWz5c(onSurfaceVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant) : 0.7f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall, $composer4, 0, 0, 65530);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, 54), $composer3, 48, 1);
                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.about_minis_tagline, $composer3, 0), PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(24), 0.0f, 2, null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7795boximpl(TextAlign.INSTANCE.m7802getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, 48, 0, 65016);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.about_links, $composer3, 0), null, null, ComposableLambdaKt.rememberComposableLambda(-347636025, true, new AnonymousClass2(tileBlue, context), $composer3, 54), $composer3, 3072, 6);
                        CheckUpdateSectionKt.CheckUpdateSection($composer3, 0);
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(24)), $composer3, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.AboutScreenKt$AboutScreen$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: AboutScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ Context $context;
                    final /* synthetic */ long $tileBlue;

                    AnonymousClass2(long j, Context context) {
                        this.$tileBlue = j;
                        this.$context = context;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C114@4958L48,120@5409L70,111@4839L743:AboutScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-347636025, $changed, -1, "com.openminis.app.ui.settings.AboutScreen.<anonymous>.<anonymous> (AboutScreen.kt:111)");
                            }
                            ImageVector code = CodeKt.getCode(Icons.Outlined.INSTANCE);
                            String strStringResource = StringResources_androidKt.stringResource(R.string.about_github_repository, $composer, 0);
                            long j = this.$tileBlue;
                            $composer.startReplaceGroup(-802990346);
                            ComposerKt.sourceInformation($composer, "CC(remember):AboutScreen.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(this.$context);
                            final Context context = this.$context;
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.AboutScreenKt$AboutScreen$1$2$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return AboutScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$1$lambda$0(context);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.m12361SettingsRowGQfvpZY(strStringResource, null, code, j, (Function0) it$iv, false, false, 0L, ComposableSingletons$AboutScreenKt.INSTANCE.m11852getLambda1$app_githubDebug(), 0.0f, null, $composer, 102236160, 0, 1698);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(Context $context) {
                        InAppBrowserLauncherKt.openExternalUrl($context, "https://github.com/OpenMinis/OpenMinis");
                        return Unit.INSTANCE;
                    }
                }
            }, $composer2, 54), $composer2, (($dirty2 << 3) & 112) | 100663296, 252);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.AboutScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AboutScreenKt.AboutScreen$lambda$0(onBack, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ExternalLinkIcon(Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-1679381656);
        ComposerKt.sourceInformation($composer3, "C(ExternalLinkIcon)139@5976L10,140@6029L11,137@5927L137:AboutScreen.kt#jsbuih");
        if ($changed != 0 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1679381656, $changed, -1, "com.openminis.app.ui.settings.ExternalLinkIcon (AboutScreen.kt:136)");
            }
            TextStyle bodyMedium = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium();
            $composer2 = $composer3;
            TextKt.m3225Text4IGK_g("↗", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodyMedium, $composer2, 6, 0, 65530);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.AboutScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AboutScreenKt.ExternalLinkIcon$lambda$1($changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void openUrl(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        InAppBrowserLauncherKt.openExternalUrl(context, url);
    }
}
