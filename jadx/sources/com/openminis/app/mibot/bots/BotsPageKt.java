package com.openminis.app.mibot.bots;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.widget.Toast;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.ExtensionKt;
import androidx.compose.material.icons.outlined.TuneKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import com.openminis.app.MinisApp;
import com.openminis.app.data.model.SubAgentDefinition;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.mibot.design.ChipKind;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.design.MibotTokens;
import com.openminis.app.mibot.design.MibotUiKt;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import com.openminis.app.ui.glass.GlassTabBarKt;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: BotsPage.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a%\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0003¢\u0006\u0002\u0010\u000f\u001aW\u0010\u0010\u001a\u00020\n2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u00142\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\u0007¢\u0006\u0002\u0010\u0019\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a²\u0006\n\u0010\u001b\u001a\u00020\u000eX\u008a\u008e\u0002"}, d2 = {"avatarColors", "", "Landroidx/compose/ui/graphics/Color;", "avatarFile", "Ljava/io/File;", "ctx", "Landroid/content/Context;", "id", "", "BotAvatar", "", "def", "Lcom/openminis/app/data/model/SubAgentDefinition;", "index", "", "(Landroid/content/Context;Lcom/openminis/app/data/model/SubAgentDefinition;ILandroidx/compose/runtime/Composer;I)V", "BotsPage", "onOpen", "Lkotlin/Function1;", "onNew", "Lkotlin/Function0;", "onAgentSettings", "onPlugins", "showTitle", "", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;II)V", "app_githubDebug", "gen"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BotsPageKt {
    private static final List<Color> avatarColors = CollectionsKt.listOf((Object[]) new Color[]{Color.m5193boximpl(MibotTokens.INSTANCE.m9800getBrick0d7_KjU()), Color.m5193boximpl(MibotTokens.INSTANCE.m9811getSky0d7_KjU()), Color.m5193boximpl(MibotTokens.INSTANCE.m9803getGreen0d7_KjU()), Color.m5193boximpl(MibotTokens.INSTANCE.m9806getPurple0d7_KjU()), Color.m5193boximpl(MibotTokens.INSTANCE.m9799getAmber0d7_KjU()), Color.m5193boximpl(MibotTokens.INSTANCE.m9815getTeal0d7_KjU())});

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BotAvatar$lambda$5(Context context, SubAgentDefinition subAgentDefinition, int i, int i2, Composer composer, int i3) {
        BotAvatar(context, subAgentDefinition, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BotsPage$lambda$18(Function1 function1, Function0 function0, Function0 function2, Function0 function3, boolean z, int i, int i2, Composer composer, int i3) {
        BotsPage(function1, function0, function2, function3, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File avatarFile(Context ctx, String id) {
        return new File(ctx.getFilesDir(), "mibot/avatars/" + id + ".png");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BotAvatar(final Context ctx, final SubAgentDefinition def, final int index, Composer $composer, final int $changed) {
        Object objM13175constructorimpl;
        Object value$iv;
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        Composer $composer2 = $composer.startRestartGroup(711594180);
        ComposerKt.sourceInformation($composer2, "C(BotAvatar)72@3243L243:BotsPage.kt#7b8u1x");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(ctx) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(def) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(index) ? 256 : 128;
        }
        if (($dirty & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(711594180, $dirty, -1, "com.openminis.app.mibot.bots.BotAvatar (BotsPage.kt:70)");
            }
            File file = avatarFile(ctx, def.getId());
            String id = def.getId();
            long jLastModified = file.lastModified();
            $composer2.startReplaceGroup(-1041690390);
            ComposerKt.sourceInformation($composer2, "CC(remember):BotsPage.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(id) | $composer2.changed(jLastModified);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                if (file.exists()) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        String absolutePath = file.getAbsolutePath();
                        BitmapFactory.Options $this$BotAvatar_u24lambda_u242_u24lambda_u241_u24lambda_u240 = new BitmapFactory.Options();
                        try {
                            $this$BotAvatar_u24lambda_u242_u24lambda_u241_u24lambda_u240.inSampleSize = 4;
                            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(absolutePath, $this$BotAvatar_u24lambda_u242_u24lambda_u241_u24lambda_u240);
                            objM13175constructorimpl = Result.m13175constructorimpl(bitmapDecodeFile != null ? AndroidImageBitmap_androidKt.asImageBitmap(bitmapDecodeFile) : null);
                        } catch (Throwable th) {
                            th = th;
                            Result.Companion companion2 = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = null;
                    }
                    value$iv = (ImageBitmap) objM13175constructorimpl;
                } else {
                    value$iv = null;
                }
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            ImageBitmap bmp = (ImageBitmap) it$iv;
            $composer2.endReplaceGroup();
            if (bmp != null) {
                $composer2.startReplaceGroup(2067600028);
                ComposerKt.sourceInformation($composer2, "78@3518L255");
                Modifier modifier$iv = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(36)), RoundedCornerShapeKt.getCircleShape()), ColorKt.Color(4279769632L), null, 2, null);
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
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i2 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 282552120, "C82@3678L85:BotsPage.kt#7b8u1x");
                ImageKt.m326Image5hnEew(bmp, null, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, $composer2, 25008, 232);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(2067874905);
                ComposerKt.sourceInformation($composer2, "85@3795L258");
                Modifier modifierClip = ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(36)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)));
                long jM5240getWhite0d7_KjU = Color.INSTANCE.m5240getWhite0d7_KjU();
                Modifier modifier$iv2 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip, Color.m5201copywmQWz5c(jM5240getWhite0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5240getWhite0d7_KjU) : 0.08f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5240getWhite0d7_KjU) : 0.0f), null, 2, null);
                Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                int $changed$iv$iv2 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function0 = constructor2;
                    $composer2.createNode(function0);
                } else {
                    function0 = constructor2;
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
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                int i4 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 282853905, "C89@3983L60:BotsPage.kt#7b8u1x");
                SingleCharactersKt.m9715SingleCharacterGlyph6a0pyJM(SingleCharactersKt.singleCharacterAt(index), null, Dp.m7946constructorimpl(30), $composer2, 384, 2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.bots.BotsPageKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BotsPageKt.BotAvatar$lambda$5(ctx, def, index, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void BotsPage(final Function1<? super String, Unit> onOpen, final Function0<Unit> onNew, final Function0<Unit> onAgentSettings, Function0<Unit> function0, boolean showTitle, Composer $composer, final int $changed, final int i) {
        Function0<Unit> function1;
        boolean z;
        Function0<Unit> function2;
        boolean showTitle2;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(onOpen, "onOpen");
        Intrinsics.checkNotNullParameter(onNew, "onNew");
        Intrinsics.checkNotNullParameter(onAgentSettings, "onAgentSettings");
        Composer $composer3 = $composer.startRestartGroup(-712998984);
        ComposerKt.sourceInformation($composer3, "C(BotsPage)P(2,1)101@4489L2,102@4549L7,103@4572L68,104@4656L33,105@4726L7,106@4760L72,106@4738L94,107@4850L32,108@4922L7,110@5024L190,110@4950L264,118@5312L3185,118@5220L3277:BotsPage.kt#7b8u1x");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(onOpen) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onNew) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(onAgentSettings) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
            function1 = function0;
        } else if (($changed & 3072) == 0) {
            function1 = function0;
            $dirty |= $composer3.changedInstance(function1) ? 2048 : 1024;
        } else {
            function1 = function0;
        }
        int i3 = i & 16;
        if (i3 != 0) {
            $dirty |= CpioConstants.C_ISBLK;
            z = showTitle;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            z = showTitle;
            $dirty |= $composer3.changed(z) ? 16384 : 8192;
        } else {
            z = showTitle;
        }
        if (($dirty & 9363) == 9362 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            function2 = function1;
            showTitle2 = z;
            $composer2 = $composer3;
        } else {
            if (i2 != 0) {
                $composer3.startReplaceGroup(580848422);
                ComposerKt.sourceInformation($composer3, "CC(remember):BotsPage.kt#9igjgp");
                Object it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.mibot.bots.BotsPageKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer3.endReplaceGroup();
                function2 = (Function0) it$iv;
            } else {
                function2 = function1;
            }
            showTitle2 = i3 != 0 ? true : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-712998984, $dirty, -1, "com.openminis.app.mibot.bots.BotsPage (BotsPage.kt:101)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context ctx = (Context) objConsume;
            $composer3.startReplaceGroup(580851144);
            ComposerKt.sourceInformation($composer3, "CC(remember):BotsPage.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Context applicationContext = ctx.getApplicationContext();
                Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.openminis.app.MinisApp");
                Object value$iv2 = ((MinisApp) applicationContext).getProviderRepository();
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            ProviderRepository repo = (ProviderRepository) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(580853797);
            ComposerKt.sourceInformation($composer3, "CC(remember):BotsPage.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            final MutableIntState gen$delegate = (MutableIntState) it$iv3;
            $composer3.endReplaceGroup();
            ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(localLifecycleOwner);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            LifecycleOwner owner = (LifecycleOwner) objConsume2;
            $composer3.startReplaceGroup(580857164);
            ComposerKt.sourceInformation($composer3, "CC(remember):BotsPage.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(owner);
            Object it$iv4 = $composer3.rememberedValue();
            if (invalid$iv || it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = (Function2) new BotsPageKt$BotsPage$2$1(owner, gen$delegate, null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(owner, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv4, $composer3, 0);
            int iBotsPage$lambda$10 = BotsPage$lambda$10(gen$delegate);
            $composer3.startReplaceGroup(580860004);
            ComposerKt.sourceInformation($composer3, "CC(remember):BotsPage.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changed(iBotsPage$lambda$10);
            Object it$iv5 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = repo.getSubAgents();
                $composer3.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            final List roster = (List) it$iv5;
            $composer3.endReplaceGroup();
            ProvidableCompositionLocal<Dp> localGlassBottomInset = GlassTabBarKt.getLocalGlassBottomInset();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = $composer3.consume(localGlassBottomInset);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            float bottom = ((Dp) objConsume3).m7960unboximpl();
            ActivityResultContracts.OpenDocument openDocument = new ActivityResultContracts.OpenDocument();
            $composer3.startReplaceGroup(580865730);
            ComposerKt.sourceInformation($composer3, "CC(remember):BotsPage.kt#9igjgp");
            boolean invalid$iv3 = $composer3.changedInstance(ctx);
            Object it$iv6 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = new Function1() { // from class: com.openminis.app.mibot.bots.BotsPageKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BotsPageKt.BotsPage$lambda$15$lambda$14(ctx, gen$delegate, (Uri) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            $composer3.endReplaceGroup();
            final ManagedActivityResultLauncher importer = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocument, (Function1) it$iv6, $composer3, 0);
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            float other$iv = Dp.m7946constructorimpl(24);
            PaddingValues paddingValuesM832PaddingValuesa9UjIt4$default = PaddingKt.m832PaddingValuesa9UjIt4$default(0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(bottom + other$iv), 7, null);
            $composer3.startReplaceGroup(580877941);
            ComposerKt.sourceInformation($composer3, "CC(remember):BotsPage.kt#9igjgp");
            boolean invalid$iv4 = ((57344 & $dirty) == 16384) | (($dirty & 112) == 32) | $composer3.changedInstance(importer) | (($dirty & 7168) == 2048) | $composer3.changedInstance(roster) | $composer3.changedInstance(ctx) | (($dirty & 14) == 4) | (($dirty & 896) == 256);
            Object value$iv7 = $composer3.rememberedValue();
            if (invalid$iv4 || value$iv7 == Composer.INSTANCE.getEmpty()) {
                final boolean z2 = showTitle2;
                final Function0<Unit> function3 = function2;
                value$iv7 = new Function1() { // from class: com.openminis.app.mibot.bots.BotsPageKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BotsPageKt.BotsPage$lambda$17$lambda$16(z2, onNew, importer, function3, roster, ctx, onOpen, onAgentSettings, (LazyListScope) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv7);
            }
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            LazyDslKt.LazyColumn(modifierFillMaxSize$default, null, paddingValuesM832PaddingValuesa9UjIt4$default, false, null, null, null, false, null, (Function1) value$iv7, $composer2, 6, 506);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function0<Unit> function4 = function2;
            final boolean z3 = showTitle2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.bots.BotsPageKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BotsPageKt.BotsPage$lambda$18(onOpen, onNew, onAgentSettings, function4, z3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int BotsPage$lambda$10(MutableIntState $gen$delegate) {
        MutableIntState $this$getValue$iv = $gen$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BotsPage$lambda$15$lambda$14(Context $ctx, MutableIntState $gen$delegate, Uri uri) {
        if (uri != null) {
            String msg = PersonaCards.INSTANCE.m9709import($ctx, uri);
            Toast.makeText($ctx, msg, 1).show();
            $gen$delegate.setIntValue(BotsPage$lambda$10($gen$delegate) + 1);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BotsPage$lambda$17$lambda$16(boolean $showTitle, Function0 $onNew, ManagedActivityResultLauncher $importer, final Function0 $onPlugins, final List $roster, final Context $ctx, final Function1 $onOpen, final Function0 $onAgentSettings, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        if ($showTitle) {
            LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$BotsPageKt.INSTANCE.m9708getLambda1$app_githubDebug(), 3, null);
        }
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1564819763, true, new BotsPageKt$BotsPage$3$1$1($onNew, $importer)), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(735830468, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.bots.BotsPageKt$BotsPage$3$1$2
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                invoke(lazyItemScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
                Intrinsics.checkNotNullParameter(item, "$this$item");
                ComposerKt.sourceInformation($composer, "C131@6243L359,131@6203L399:BotsPage.kt#7b8u1x");
                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(735830468, $changed, -1, "com.openminis.app.mibot.bots.BotsPage.<anonymous>.<anonymous>.<anonymous> (BotsPage.kt:131)");
                    }
                    Modifier modifierM839paddingqDBjuR0$default = PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(4), 0.0f, 0.0f, 13, null);
                    final Function0<Unit> function0 = $onPlugins;
                    MibotUiKt.MibotCard(modifierM839paddingqDBjuR0$default, null, null, ComposableLambdaKt.rememberComposableLambda(1383024513, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.bots.BotsPageKt$BotsPage$3$1$2.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope MibotCard, Composer $composer2, int $changed2) {
                            Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                            ComposerKt.sourceInformation($composer2, "C133@6299L26,134@6358L117,132@6261L327:BotsPage.kt#7b8u1x");
                            if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1383024513, $changed2, -1, "com.openminis.app.mibot.bots.BotsPage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BotsPage.kt:132)");
                                }
                                MibotUiKt.m9841MibotRow8r3B23s(LangKt.t("插件市场", "Plugin market", $composer2, 54), LangKt.t("SkillHub 开源插件 · 手机能用的优先 · 试装 / 转换（实验）", "SkillHub open-source plugins · phone-ready first · try / convert (beta)", $composer2, 54), ExtensionKt.getExtension(Icons.Outlined.INSTANCE), 0L, function0, false, null, false, $composer2, 0, 232);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer2.skipToGroupEnd();
                        }
                    }, $composer, 54), $composer, 3078, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(745601029, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.bots.BotsPageKt$BotsPage$3$1$3
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                invoke(lazyItemScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
                Intrinsics.checkNotNullParameter(item, "$this$item");
                ComposerKt.sourceInformation($composer, "C141@6659L19,142@6733L46,143@6811L23,143@6792L65,144@6880L758,144@6870L768:BotsPage.kt#7b8u1x");
                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(745601029, $changed, -1, "com.openminis.app.mibot.bots.BotsPage.<anonymous>.<anonymous>.<anonymous> (BotsPage.kt:141)");
                    }
                    final String builtInLabel = LangKt.t("内置", "Built-in", $composer, 54);
                    Function2 builtInChip = ComposableLambdaKt.rememberComposableLambda(-1539201412, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.bots.BotsPageKt$BotsPage$3$1$3$builtInChip$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer2, int $changed2) {
                            ComposerKt.sourceInformation($composer2, "C142@6735L42:BotsPage.kt#7b8u1x");
                            if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                                $composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1539201412, $changed2, -1, "com.openminis.app.mibot.bots.BotsPage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BotsPage.kt:142)");
                            }
                            MibotUiKt.StatusChip(builtInLabel, ChipKind.NEUTRAL, $composer2, 48);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer, 54);
                    MibotUiKt.MibotSectionHeader(LangKt.t("我的 Bots", "My Bots", $composer, 54) + ScheduledTaskDetailModel.CARD_SEPARATOR + $roster.size(), null, null, $composer, 0, 6);
                    MibotUiKt.MibotCard(null, null, null, ComposableLambdaKt.rememberComposableLambda(1392795074, true, new AnonymousClass1($roster, $ctx, $onOpen, builtInChip), $composer, 54), $composer, 3072, 7);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }

            /* JADX INFO: renamed from: com.openminis.app.mibot.bots.BotsPageKt$BotsPage$3$1$3$1, reason: invalid class name */
            /* JADX INFO: compiled from: BotsPage.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                final /* synthetic */ Function2<Composer, Integer, Unit> $builtInChip;
                final /* synthetic */ Context $ctx;
                final /* synthetic */ Function1<String, Unit> $onOpen;
                final /* synthetic */ List<SubAgentDefinition> $roster;

                /* JADX WARN: Multi-variable type inference failed */
                AnonymousClass1(List<SubAgentDefinition> list, Context context, Function1<? super String, Unit> function1, Function2<? super Composer, ? super Integer, Unit> function2) {
                    this.$roster = list;
                    this.$ctx = context;
                    this.$onOpen = function1;
                    this.$builtInChip = function2;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope MibotCard, Composer $composer, int $changed) {
                    Function0<ComposeUiNode> function0;
                    Function0<ComposeUiNode> function1;
                    Composer composer = $composer;
                    Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                    ComposerKt.sourceInformation(composer, "C*146@6952L654:BotsPage.kt#7b8u1x");
                    if (($changed & 17) != 16 || !$composer.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1392795074, $changed, -1, "com.openminis.app.mibot.bots.BotsPage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BotsPage.kt:145)");
                        }
                        Iterable $this$forEachIndexed$iv = this.$roster;
                        Context context = this.$ctx;
                        final Function1<String, Unit> function2 = this.$onOpen;
                        Function2<Composer, Integer, Unit> function3 = this.$builtInChip;
                        int $i$f$forEachIndexed = 0;
                        int index$iv = 0;
                        Iterator it = $this$forEachIndexed$iv.iterator();
                        while (it.hasNext()) {
                            Object item$iv = it.next();
                            int index$iv2 = index$iv + 1;
                            if (index$iv < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            final SubAgentDefinition def = (SubAgentDefinition) item$iv;
                            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Modifier modifier$iv = Modifier.INSTANCE;
                            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                            Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                            int $changed$iv$iv = (384 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                            Function2<Composer, Integer, Unit> function4 = function3;
                            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier(composer, modifier$iv);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                            Iterator it2 = it;
                            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer.startReusableNode();
                            if ($composer.getInserting()) {
                                function0 = constructor;
                                composer.createNode(function0);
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
                            int i2 = ((384 >> 6) & 112) | 6;
                            RowScope $this$invoke_u24lambda_u244_u24lambda_u243 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer, -1787028581, "C147@7030L28,148@7083L22,149@7130L454:BotsPage.kt#7b8u1x");
                            SpacerKt.Spacer(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer, 6);
                            BotsPageKt.BotAvatar(context, def, index$iv, $composer, 0);
                            Modifier modifier$iv$iv = RowScope.weight$default($this$invoke_u24lambda_u244_u24lambda_u243, Modifier.INSTANCE, 1.0f, false, 2, null);
                            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                            int $changed$iv$iv2 = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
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
                            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            int i4 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, 685148465, "C153@7371L18,150@7185L373:BotsPage.kt#7b8u1x");
                            String strDisplayName = def.displayName(context);
                            String strDisplayDescription = def.displayDescription(context);
                            $composer.startReplaceGroup(-1363366161);
                            ComposerKt.sourceInformation($composer, "CC(remember):BotsPage.kt#9igjgp");
                            boolean invalid$iv = $composer.changed(function2) | $composer.changedInstance(def);
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv = 
                                /*  JADX ERROR: Method code generation error
                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x02fc: CONSTRUCTOR (r0v35 'value$iv' java.lang.Object) = 
                                      (r6v0 'function2' kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> A[DONT_INLINE])
                                      (r13v1 'def' com.openminis.app.data.model.SubAgentDefinition A[D('def' com.openminis.app.data.model.SubAgentDefinition), DONT_INLINE])
                                     A[DECLARE_VAR, MD:(kotlin.jvm.functions.Function1, com.openminis.app.data.model.SubAgentDefinition):void (m)] call: com.openminis.app.mibot.bots.BotsPageKt$BotsPage$3$1$3$1$$ExternalSyntheticLambda0.<init>(kotlin.jvm.functions.Function1, com.openminis.app.data.model.SubAgentDefinition):void type: CONSTRUCTOR in method: com.openminis.app.mibot.bots.BotsPageKt$BotsPage$3$1$3.1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void, file: classes26.dex
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:226)
                                    	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.openminis.app.mibot.bots.BotsPageKt$BotsPage$3$1$3$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                    	... 35 more
                                    */
                                /*
                                    Method dump skipped, instruction units count: 890
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.mibot.bots.BotsPageKt$BotsPage$3$1$3.AnonymousClass1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0(Function1 $onOpen, SubAgentDefinition $def) {
                                $onOpen.invoke($def.getId());
                                return Unit.INSTANCE;
                            }
                        }
                    }), 3, null);
                    LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(755371590, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.bots.BotsPageKt$BotsPage$3$1$4
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                            invoke(lazyItemScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
                            Intrinsics.checkNotNullParameter(item, "$this$item");
                            ComposerKt.sourceInformation($composer, "C163@7695L22,163@7676L42,164@7741L285,164@7731L295,171@8053L385,171@8039L400,175@8452L29:BotsPage.kt#7b8u1x");
                            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(755371590, $changed, -1, "com.openminis.app.mibot.bots.BotsPage.<anonymous>.<anonymous>.<anonymous> (BotsPage.kt:163)");
                                }
                                MibotUiKt.MibotSectionHeader(LangKt.t("子代理", "Sub-agents", $composer, 54), null, null, $composer, 0, 6);
                                final Function0<Unit> function0 = $onAgentSettings;
                                MibotUiKt.MibotCard(null, null, null, ComposableLambdaKt.rememberComposableLambda(1402565635, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.bots.BotsPageKt$BotsPage$3$1$4.1
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                        invoke(columnScope, composer, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(ColumnScope MibotCard, Composer $composer2, int $changed2) {
                                        Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                                        ComposerKt.sourceInformation($composer2, "C166@7789L32,167@7843L63,165@7759L253:BotsPage.kt#7b8u1x");
                                        if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1402565635, $changed2, -1, "com.openminis.app.mibot.bots.BotsPage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BotsPage.kt:165)");
                                            }
                                            MibotUiKt.m9841MibotRow8r3B23s(LangKt.t("委派设置", "Delegation settings", $composer2, 54), LangKt.t("允许主 AI 委派、排序与并发", "Allow delegation, order and concurrency", $composer2, 54), TuneKt.getTune(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.m9813getSteel0d7_KjU(), function0, false, null, false, $composer2, 3072, 224);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        $composer2.skipToGroupEnd();
                                    }
                                }, $composer, 54), $composer, 3072, 7);
                                MibotUiKt.MibotFootnote(LangKt.t("主 AI 可以临时开一个子代理，也可以直接调用这里保存的 Bot；临时子代理的运行过程显示在对应对话里。人设卡支持 Character Card V2/V3（JSON 或 PNG 内嵌），请只导入你有权使用的角色与头像。", "The main AI can spawn a temporary sub-agent or call a saved Bot; temporary runs show inside their chat. Persona cards: Character Card V2/V3 (JSON or PNG-embedded) — import only characters and art you have the rights to.", $composer, 54), $composer, 0);
                                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer, 6);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer.skipToGroupEnd();
                        }
                    }), 3, null);
                    return Unit.INSTANCE;
                }
            }
