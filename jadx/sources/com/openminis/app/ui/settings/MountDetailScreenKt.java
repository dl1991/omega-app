package com.openminis.app.ui.settings;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.FolderKt;
import androidx.compose.material.icons.outlined.FolderSharedKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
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
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.omegabot.ui.OmegaRadius;
import com.omegabot.ui.OmegaTokens;
import com.omegabot.ui.OmegaTokensKt;
import com.openminis.app.R;
import com.openminis.app.data.MountedFoldersStore;
import com.openminis.app.ui.components.MinisButtonKt;
import com.openminis.app.ui.components.SectionTextFieldKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: MountDetailScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\u001a9\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\t\u001a\u0015\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\fH\u0003¢\u0006\u0002\u0010\r\u001a?\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019²\u0006\u0010\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u001bX\u008a\u0084\u0002²\u0006\n\u0010\u001c\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010\u001e\u001a\u00020\u0015X\u008a\u008e\u0002"}, d2 = {"MountDetailScreen", "", "store", "Lcom/openminis/app/data/MountedFoldersStore;", "mountId", "", "onBack", "Lkotlin/Function0;", "onBrowseFiles", "(Lcom/openminis/app/data/MountedFoldersStore;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "HeaderCard", "entry", "Lcom/openminis/app/data/MountedFoldersStore$Entry;", "(Lcom/openminis/app/data/MountedFoldersStore$Entry;Landroidx/compose/runtime/Composer;I)V", "ActionRow", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "tint", "Landroidx/compose/ui/graphics/Color;", "label", "destructive", "", "onClick", "ActionRow-8V94_ZQ", "(Landroidx/compose/ui/graphics/vector/ImageVector;JLjava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug", "entries", "", "nameText", "allowWrite", "showUnmountConfirm"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MountDetailScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionRow_8V94_ZQ$lambda$17(ImageVector imageVector, long j, String str, boolean z, Function0 function0, int i, int i2, Composer composer, int i3) {
        m12275ActionRow8V94_ZQ(imageVector, j, str, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HeaderCard$lambda$16(MountedFoldersStore.Entry entry, int i, Composer composer, int i2) {
        HeaderCard(entry, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MountDetailScreen$lambda$15(MountedFoldersStore mountedFoldersStore, String str, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        MountDetailScreen(mountedFoldersStore, str, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MountDetailScreen$lambda$3(MountedFoldersStore mountedFoldersStore, String str, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        MountDetailScreen(mountedFoldersStore, str, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MountDetailScreen(final MountedFoldersStore store, final String mountId, final Function0<Unit> onBack, final Function0<Unit> onBrowseFiles, Composer $composer, final int $changed) {
        Object element$iv;
        boolean z;
        Composer $composer2;
        MountedFoldersStore.Entry it;
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(mountId, "mountId");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onBrowseFiles, "onBrowseFiles");
        Composer $composer3 = $composer.startRestartGroup(621698630);
        ComposerKt.sourceInformation($composer3, "C(MountDetailScreen)P(3)72@3045L24,73@3103L16,82@3363L49,83@3435L59,84@3525L34,94@3903L961,118@4872L3656,93@3876L4652,212@8612L30,215@8825L467,229@9322L167,211@8568L932:MountDetailScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(store) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(mountId) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(onBack) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(onBrowseFiles) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(621698630, $dirty2, -1, "com.openminis.app.ui.settings.MountDetailScreen (MountDetailScreen.kt:71)");
            }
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
            State entries$delegate = SnapshotStateKt.collectAsState(store.getEntries(), null, $composer3, 0, 1);
            Iterable $this$firstOrNull$iv = MountDetailScreen$lambda$0(entries$delegate);
            Iterator it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                } else {
                    element$iv = it2.next();
                    it = (MountedFoldersStore.Entry) element$iv;
                }
            } while (!Intrinsics.areEqual(it.getId(), mountId));
            final MountedFoldersStore.Entry entry = (MountedFoldersStore.Entry) element$iv;
            $composer3.startReplaceGroup(-1203317778);
            ComposerKt.sourceInformation($composer3, "78@3308L12,78@3287L33");
            if (entry == null) {
                Unit unit = Unit.INSTANCE;
                $composer3.startReplaceGroup(-1203313893);
                ComposerKt.sourceInformation($composer3, "CC(remember):MountDetailScreen.kt#9igjgp");
                boolean invalid$iv = ($dirty2 & 896) == 256;
                Object it$iv = $composer3.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = (Function2) new MountDetailScreenKt$MountDetailScreen$1$1(onBack, null);
                    $composer3.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv, $composer3, 6);
                $composer3.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.MountDetailScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MountDetailScreenKt.MountDetailScreen$lambda$3(store, mountId, onBack, onBrowseFiles, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer3.endReplaceGroup();
            String id = entry.getId();
            $composer3.startReplaceGroup(-1203312096);
            ComposerKt.sourceInformation($composer3, "CC(remember):MountDetailScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changed(id);
            Object it$iv2 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(entry.getName(), null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState nameText$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            String id2 = entry.getId();
            $composer3.startReplaceGroup(-1203309782);
            ComposerKt.sourceInformation($composer3, "CC(remember):MountDetailScreen.kt#9igjgp");
            boolean invalid$iv3 = $composer3.changed(id2);
            Object it$iv3 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(entry.getUserAllowWrite()), null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            final MutableState allowWrite$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1203306927);
            ComposerKt.sourceInformation($composer3, "CC(remember):MountDetailScreen.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                z = false;
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            } else {
                z = false;
            }
            final MutableState showUnmountConfirm$delegate = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            final String nameTrimmed = StringsKt.trim((CharSequence) MountDetailScreen$lambda$5(nameText$delegate)).toString();
            final boolean nameChanged = !Intrinsics.areEqual(nameTrimmed, entry.getName());
            boolean nameValid = MountedFoldersScreenKt.isValidMountName(MountDetailScreen$lambda$5(nameText$delegate));
            final boolean allowWriteChanged = MountDetailScreen$lambda$8(allowWrite$delegate) != entry.getUserAllowWrite() ? true : z;
            boolean hasChanges = (nameChanged || allowWriteChanged) ? true : z;
            final boolean canSave = (!hasChanges || (nameChanged && !nameValid)) ? z : true;
            $composer2 = $composer3;
            ScaffoldKt.m2940ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(699969802, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.MountDetailScreenKt.MountDetailScreen.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C97@4058L185,102@4271L568,95@3933L921:MountDetailScreen.kt#jsbuih");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(699969802, $changed2, -1, "com.openminis.app.ui.settings.MountDetailScreen.<anonymous> (MountDetailScreen.kt:95)");
                        }
                        Function2<Composer, Integer, Unit> function2M12004getLambda1$app_githubDebug = ComposableSingletons$MountDetailScreenKt.INSTANCE.m12004getLambda1$app_githubDebug();
                        final Function0<Unit> function0 = onBack;
                        OmegaTokensKt.m9420OmegaAppBarGHTll3U(function2M12004getLambda1$app_githubDebug, null, ComposableLambdaKt.rememberComposableLambda(2134387472, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.MountDetailScreenKt.MountDetailScreen.3.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer5, int $changed3) {
                                ComposerKt.sourceInformation($composer5, "C98@4080L145:MountDetailScreen.kt#jsbuih");
                                if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(2134387472, $changed3, -1, "com.openminis.app.ui.settings.MountDetailScreen.<anonymous>.<anonymous> (MountDetailScreen.kt:98)");
                                    }
                                    IconButtonKt.IconButton(function0, null, false, null, null, ComposableSingletons$MountDetailScreenKt.INSTANCE.m12005getLambda2$app_githubDebug(), $composer5, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer5.skipToGroupEnd();
                            }
                        }, $composer4, 54), ComposableLambdaKt.rememberComposableLambda(562674823, true, new AnonymousClass2(scope, nameChanged, store, entry, nameTrimmed, allowWriteChanged, allowWrite$delegate, onBack, canSave), $composer4, 54), 0.0f, null, null, null, $composer4, 3462, 242);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.MountDetailScreenKt$MountDetailScreen$3$2, reason: invalid class name */
                /* JADX INFO: compiled from: MountDetailScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass2 implements Function3<RowScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<Boolean> $allowWrite$delegate;
                    final /* synthetic */ boolean $allowWriteChanged;
                    final /* synthetic */ boolean $canSave;
                    final /* synthetic */ MountedFoldersStore.Entry $entry;
                    final /* synthetic */ boolean $nameChanged;
                    final /* synthetic */ String $nameTrimmed;
                    final /* synthetic */ Function0<Unit> $onBack;
                    final /* synthetic */ CoroutineScope $scope;
                    final /* synthetic */ MountedFoldersStore $store;

                    AnonymousClass2(CoroutineScope coroutineScope, boolean z, MountedFoldersStore mountedFoldersStore, MountedFoldersStore.Entry entry, String str, boolean z2, MutableState<Boolean> mutableState, Function0<Unit> function0, boolean z3) {
                        this.$scope = coroutineScope;
                        this.$nameChanged = z;
                        this.$store = mountedFoldersStore;
                        this.$entry = entry;
                        this.$nameTrimmed = str;
                        this.$allowWriteChanged = z2;
                        this.$allowWrite$delegate = mutableState;
                        this.$onBack = function0;
                        this.$canSave = z3;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                        invoke(rowScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope OmegaAppBar, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(OmegaAppBar, "$this$OmegaAppBar");
                        ComposerKt.sourceInformation($composer, "C105@4387L327,103@4293L528:MountDetailScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(562674823, $changed, -1, "com.openminis.app.ui.settings.MountDetailScreen.<anonymous>.<anonymous> (MountDetailScreen.kt:103)");
                            }
                            $composer.startReplaceGroup(1686105012);
                            ComposerKt.sourceInformation($composer, "CC(remember):MountDetailScreen.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(this.$scope) | $composer.changed(this.$nameChanged) | $composer.changedInstance(this.$store) | $composer.changedInstance(this.$entry) | $composer.changed(this.$nameTrimmed) | $composer.changed(this.$allowWriteChanged) | $composer.changed(this.$allowWrite$delegate) | $composer.changed(this.$onBack);
                            final CoroutineScope coroutineScope = this.$scope;
                            final boolean z = this.$nameChanged;
                            final MountedFoldersStore mountedFoldersStore = this.$store;
                            final MountedFoldersStore.Entry entry = this.$entry;
                            final String str = this.$nameTrimmed;
                            final boolean z2 = this.$allowWriteChanged;
                            final Function0<Unit> function0 = this.$onBack;
                            final MutableState<Boolean> mutableState = this.$allowWrite$delegate;
                            Object value$iv = $composer.rememberedValue();
                            if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                                value$iv = new Function0() { // from class: com.openminis.app.ui.settings.MountDetailScreenKt$MountDetailScreen$3$2$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return MountDetailScreenKt.AnonymousClass3.AnonymousClass2.invoke$lambda$1$lambda$0(coroutineScope, z, mountedFoldersStore, entry, str, z2, function0, mutableState);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                            }
                            $composer.endReplaceGroup();
                            MinisButtonKt.MinisTextButton((Function0) value$iv, null, this.$canSave, null, null, null, null, null, null, ComposableSingletons$MountDetailScreenKt.INSTANCE.m12006getLambda3$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 506);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(CoroutineScope $scope, boolean $nameChanged, MountedFoldersStore $store, MountedFoldersStore.Entry $entry, String $nameTrimmed, boolean $allowWriteChanged, Function0 $onBack, MutableState $allowWrite$delegate) {
                        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new MountDetailScreenKt$MountDetailScreen$3$2$1$1$1($nameChanged, $store, $entry, $nameTrimmed, $allowWriteChanged, $onBack, $allowWrite$delegate, null), 3, null);
                        return Unit.INSTANCE;
                    }
                }
            }, $composer3, 54), null, null, null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(483471957, true, new AnonymousClass4(entry, nameChanged, nameValid, nameText$delegate, onBrowseFiles, allowWrite$delegate, showUnmountConfirm$delegate), $composer2, 54), $composer2, 805306416, 509);
            if (MountDetailScreen$lambda$11(showUnmountConfirm$delegate)) {
                $composer2.startReplaceGroup(-1203144147);
                ComposerKt.sourceInformation($composer2, "CC(remember):MountDetailScreen.kt#9igjgp");
                Object it$iv5 = $composer2.rememberedValue();
                if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.settings.MountDetailScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MountDetailScreenKt.MountDetailScreen$lambda$14$lambda$13(showUnmountConfirm$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv5);
                    it$iv5 = value$iv5;
                }
                $composer2.endReplaceGroup();
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv5, ComposableLambdaKt.rememberComposableLambda(1665385680, true, new AnonymousClass6(scope, store, entry, onBack, showUnmountConfirm$delegate), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(-59222642, true, new AnonymousClass7(showUnmountConfirm$delegate), $composer2, 54), null, ComposableSingletons$MountDetailScreenKt.INSTANCE.m12009getLambda6$app_githubDebug(), ComposableSingletons$MountDetailScreenKt.INSTANCE.m12010getLambda7$app_githubDebug(), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16276);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.MountDetailScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MountDetailScreenKt.MountDetailScreen$lambda$15(store, mountId, onBack, onBrowseFiles, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final List<MountedFoldersStore.Entry> MountDetailScreen$lambda$0(State<? extends List<MountedFoldersStore.Entry>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String MountDetailScreen$lambda$5(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MountDetailScreen$lambda$6(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean MountDetailScreen$lambda$8(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MountDetailScreen$lambda$9(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean MountDetailScreen$lambda$11(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MountDetailScreen$lambda$12(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.MountDetailScreenKt$MountDetailScreen$4, reason: invalid class name */
    /* JADX INFO: compiled from: MountDetailScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $allowWrite$delegate;
        final /* synthetic */ MountedFoldersStore.Entry $entry;
        final /* synthetic */ boolean $nameChanged;
        final /* synthetic */ MutableState<String> $nameText$delegate;
        final /* synthetic */ boolean $nameValid;
        final /* synthetic */ Function0<Unit> $onBrowseFiles;
        final /* synthetic */ MutableState<Boolean> $showUnmountConfirm$delegate;

        AnonymousClass4(MountedFoldersStore.Entry entry, boolean z, boolean z2, MutableState<String> mutableState, Function0<Unit> function0, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3) {
            this.$entry = entry;
            this.$nameChanged = z;
            this.$nameValid = z2;
            this.$nameText$delegate = mutableState;
            this.$onBrowseFiles = function0;
            this.$allowWrite$delegate = mutableState2;
            this.$showUnmountConfirm$delegate = mutableState3;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(PaddingValues paddingValues, Composer composer, Integer num) {
            invoke(paddingValues, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(PaddingValues padding, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Intrinsics.checkNotNullParameter(padding, "padding");
            ComposerKt.sourceInformation($composer, "C123@5030L21,119@4893L3629:MountDetailScreen.kt#jsbuih");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(padding) ? 4 : 2;
            }
            if (($dirty & 19) != 18 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(483471957, $dirty, -1, "com.openminis.app.ui.settings.MountDetailScreen.<anonymous> (MountDetailScreen.kt:119)");
                }
                Modifier modifier$iv = PaddingKt.m837paddingVpY3zN4$default(ScrollKt.verticalScroll$default(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null), Dp.m7946constructorimpl(16), 0.0f, 2, null);
                MountedFoldersStore.Entry entry = this.$entry;
                boolean z = this.$nameChanged;
                boolean z2 = this.$nameValid;
                final MutableState<String> mutableState = this.$nameText$delegate;
                Function0<Unit> function1 = this.$onBrowseFiles;
                MutableState<Boolean> mutableState2 = this.$allowWrite$delegate;
                final MutableState<Boolean> mutableState3 = this.$showUnmountConfirm$delegate;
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
                ComposerKt.sourceInformationMarkerStart($composer, 730472857, "C126@5123L30,127@5166L25,129@5205L30,131@5277L45,132@5362L10,133@5424L11,130@5248L219,135@5480L29,138@5606L17,136@5522L204,158@6407L30,160@6497L11,163@6675L1142,159@6450L1367,189@7831L30,193@8014L50,190@7874L246,197@8134L30,200@8271L11,201@8314L46,203@8424L29,198@8177L291,206@8482L30:MountDetailScreen.kt#jsbuih");
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer, 6);
                MountDetailScreenKt.HeaderCard(entry, $composer, 0);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), $composer, 6);
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.mount_add_name_label, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), $composer, 0, 0, 65530);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer, 6);
                String strMountDetailScreen$lambda$5 = MountDetailScreenKt.MountDetailScreen$lambda$5(mutableState);
                boolean z3 = z && !z2;
                $composer.startReplaceGroup(1686143710);
                ComposerKt.sourceInformation($composer, "CC(remember):MountDetailScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changed(mutableState);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.MountDetailScreenKt$MountDetailScreen$4$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MountDetailScreenKt.AnonymousClass4.invoke$lambda$4$lambda$1$lambda$0(mutableState, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                SectionTextFieldKt.m11154SectionTextFieldizyzRew(strMountDetailScreen$lambda$5, (Function1) it$iv, null, null, z3, true, false, false, 0, null, null, null, null, null, null, null, 0.0f, $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131020);
                if (z && !z2) {
                    $composer.startReplaceGroup(731019107);
                    ComposerKt.sourceInformation($composer, "143@5788L29,145@5867L50,146@5961L10,147@6026L11,144@5834L228");
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer, 6);
                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.mount_detail_name_invalid, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 0, 0, 65530);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(731328766);
                    ComposerKt.sourceInformation($composer, "150@6100L29,152@6179L44,153@6267L10,154@6332L11,151@6146L233");
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer, 6);
                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.mount_add_name_hint, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 0, 0, 65530);
                    $composer.endReplaceGroup();
                }
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), $composer, 6);
                SurfaceKt.m3075SurfaceT9BRK9s(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM()), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurfaceContainerLow(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1118473636, true, new MountDetailScreenKt$MountDetailScreen$4$1$2(mutableState2, entry), $composer, 54), $composer, 12582918, 120);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), $composer, 6);
                MountDetailScreenKt.m12275ActionRow8V94_ZQ(FolderKt.getFolder(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.m9409getAccent0d7_KjU(), StringResources_androidKt.stringResource(R.string.mount_detail_browse_files, $composer, 0), false, function1, $composer, 0, 8);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer, 6);
                ImageVector folder = FolderKt.getFolder(Icons.Outlined.INSTANCE);
                long error = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError();
                String strStringResource = StringResources_androidKt.stringResource(R.string.mount_unmount_confirm, $composer, 0);
                $composer.startReplaceGroup(1686233898);
                ComposerKt.sourceInformation($composer, "CC(remember):MountDetailScreen.kt#9igjgp");
                Object it$iv2 = $composer.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.MountDetailScreenKt$MountDetailScreen$4$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MountDetailScreenKt.AnonymousClass4.invoke$lambda$4$lambda$3$lambda$2(mutableState3);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer.endReplaceGroup();
                MountDetailScreenKt.m12275ActionRow8V94_ZQ(folder, error, strStringResource, true, (Function0) it$iv2, $composer, 27648, 0);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(32)), $composer, 6);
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
        public static final Unit invoke$lambda$4$lambda$1$lambda$0(MutableState $nameText$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            MountDetailScreenKt.MountDetailScreen$lambda$6($nameText$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3$lambda$2(MutableState $showUnmountConfirm$delegate) {
            MountDetailScreenKt.MountDetailScreen$lambda$12($showUnmountConfirm$delegate, true);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MountDetailScreen$lambda$14$lambda$13(MutableState $showUnmountConfirm$delegate) {
        MountDetailScreen$lambda$12($showUnmountConfirm$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.MountDetailScreenKt$MountDetailScreen$6, reason: invalid class name */
    /* JADX INFO: compiled from: MountDetailScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass6 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MountedFoldersStore.Entry $entry;
        final /* synthetic */ Function0<Unit> $onBack;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ MutableState<Boolean> $showUnmountConfirm$delegate;
        final /* synthetic */ MountedFoldersStore $store;

        AnonymousClass6(CoroutineScope coroutineScope, MountedFoldersStore mountedFoldersStore, MountedFoldersStore.Entry entry, Function0<Unit> function0, MutableState<Boolean> mutableState) {
            this.$scope = coroutineScope;
            this.$store = mountedFoldersStore;
            this.$entry = entry;
            this.$onBack = function0;
            this.$showUnmountConfirm$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C216@8869L203,216@8843L435:MountDetailScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1665385680, $changed, -1, "com.openminis.app.ui.settings.MountDetailScreen.<anonymous> (MountDetailScreen.kt:216)");
            }
            $composer.startReplaceGroup(1789132409);
            ComposerKt.sourceInformation($composer, "CC(remember):MountDetailScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$scope) | $composer.changedInstance(this.$store) | $composer.changedInstance(this.$entry) | $composer.changed(this.$onBack);
            final CoroutineScope coroutineScope = this.$scope;
            final MutableState<Boolean> mutableState = this.$showUnmountConfirm$delegate;
            final MountedFoldersStore mountedFoldersStore = this.$store;
            final MountedFoldersStore.Entry entry = this.$entry;
            final Function0<Unit> function0 = this.$onBack;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.MountDetailScreenKt$MountDetailScreen$6$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MountDetailScreenKt.AnonymousClass6.invoke$lambda$1$lambda$0(coroutineScope, mutableState, mountedFoldersStore, entry, function0);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$MountDetailScreenKt.INSTANCE.m12007getLambda4$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(CoroutineScope $scope, MutableState $showUnmountConfirm$delegate, MountedFoldersStore $store, MountedFoldersStore.Entry $entry, Function0 $onBack) {
            MountDetailScreenKt.MountDetailScreen$lambda$12($showUnmountConfirm$delegate, false);
            BuildersKt__Builders_commonKt.launch$default($scope, null, null, new MountDetailScreenKt$MountDetailScreen$6$1$1$1($store, $entry, $onBack, null), 3, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.MountDetailScreenKt$MountDetailScreen$7, reason: invalid class name */
    /* JADX INFO: compiled from: MountDetailScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass7 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $showUnmountConfirm$delegate;

        AnonymousClass7(MutableState<Boolean> mutableState) {
            this.$showUnmountConfirm$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $showUnmountConfirm$delegate) {
            MountDetailScreenKt.MountDetailScreen$lambda$12($showUnmountConfirm$delegate, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C230@9366L30,230@9340L135:MountDetailScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-59222642, $changed, -1, "com.openminis.app.ui.settings.MountDetailScreen.<anonymous> (MountDetailScreen.kt:230)");
            }
            $composer.startReplaceGroup(1789148140);
            ComposerKt.sourceInformation($composer, "CC(remember):MountDetailScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$showUnmountConfirm$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.MountDetailScreenKt$MountDetailScreen$7$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MountDetailScreenKt.AnonymousClass7.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$MountDetailScreenKt.INSTANCE.m12008getLambda5$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HeaderCard(final MountedFoldersStore.Entry entry, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-21767534);
        ComposerKt.sourceInformation($composer3, "C(HeaderCard)241@9624L11,244@9778L1894,240@9585L2087:MountDetailScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(entry) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-21767534, $dirty2, -1, "com.openminis.app.ui.settings.HeaderCard (MountDetailScreen.kt:239)");
            }
            long surfaceContainerLow = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceContainerLow();
            $composer2 = $composer3;
            SurfaceKt.m3075SurfaceT9BRK9s(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM()), surfaceContainerLow, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1824888531, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.MountDetailScreenKt.HeaderCard.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    Function0<ComposeUiNode> function0;
                    Function0<ComposeUiNode> function1;
                    Function0<ComposeUiNode> function2;
                    ComposerKt.sourceInformation($composer4, "C245@9788L1878:MountDetailScreen.kt#jsbuih");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1824888531, $changed2, -1, "com.openminis.app.ui.settings.HeaderCard.<anonymous> (MountDetailScreen.kt:245)");
                        }
                        Modifier modifier$iv = PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16));
                        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                        MountedFoldersStore.Entry entry2 = entry;
                        ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer4, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                        int $changed$iv$iv = (390 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                        CompositionLocalMap localMap$iv$iv = $composer4.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifier$iv);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer4.startReusableNode();
                        if ($composer4.getInserting()) {
                            function0 = constructor;
                            $composer4.createNode(function0);
                        } else {
                            function0 = constructor;
                            $composer4.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer4);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                        int i = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i2 = ((390 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u243 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer4, -709370607, "C249@9912L518,263@10443L29,264@10485L1171:MountDetailScreen.kt#jsbuih");
                        Modifier modifier$iv2 = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(36)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8))), OmegaTokens.INSTANCE.m9419getWarn0d7_KjU(), null, 2, null);
                        Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                        int $changed$iv$iv2 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                        CompositionLocalMap localMap$iv$iv2 = $composer4.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer4, modifier$iv2);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer4.startReusableNode();
                        if ($composer4.getInserting()) {
                            function1 = constructor2;
                            $composer4.createNode(function1);
                        } else {
                            function1 = constructor2;
                            $composer4.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer4);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                        int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        int i4 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, 1494874976, "C256@10190L226:MountDetailScreen.kt#jsbuih");
                        IconKt.m2682Iconww6aTOc(FolderSharedKt.getFolderShared(Icons.Outlined.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), Color.INSTANCE.m5240getWhite0d7_KjU(), $composer4, 3504, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer4, 6);
                        Modifier modifier$iv3 = RowScope.weight$default($this$invoke_u24lambda_u243, Modifier.INSTANCE, 1.0f, false, 2, null);
                        ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer4, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv3 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                        CompositionLocalMap localMap$iv$iv3 = $composer4.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer4, modifier$iv3);
                        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer4.startReusableNode();
                        if ($composer4.getInserting()) {
                            function2 = constructor3;
                            $composer4.createNode(function2);
                        } else {
                            function2 = constructor3;
                            $composer4.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer4);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                        int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        int i6 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, 1495251254, "C267@10629L10,265@10542L182,270@10741L29,273@10897L10,275@11016L11,271@10787L364,282@11317L29,285@11451L10,286@11516L11,283@11363L279:MountDetailScreen.kt#jsbuih");
                        TextKt.m3225Text4IGK_g(entry2.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getTitleMedium(), $composer4, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65502);
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(2)), $composer4, 6);
                        TextKt.m3225Text4IGK_g("/var/minis/mounts/" + entry2.getName(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodySmall(), $composer4, 0, 3120, 55226);
                        $composer4.startReplaceGroup(1849369440);
                        ComposerKt.sourceInformation($composer4, "*280@11235L47");
                        String sourceDisplayName = entry2.getSourceDisplayName();
                        if (sourceDisplayName.length() == 0) {
                            sourceDisplayName = StringResources_androidKt.stringResource(R.string.mount_path_unavailable, $composer4, 0);
                        }
                        String source = sourceDisplayName;
                        $composer4.endReplaceGroup();
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(2)), $composer4, 6);
                        TextKt.m3225Text4IGK_g("← " + source, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOutline(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, 0, 3120, 55290);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer3, 54), $composer3, 12582918, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.MountDetailScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MountDetailScreenKt.HeaderCard$lambda$16(entry, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ActionRow-8V94_ZQ, reason: not valid java name */
    public static final void m12275ActionRow8V94_ZQ(final ImageVector icon, final long tint, final String label, boolean destructive, final Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        boolean z;
        boolean destructive2;
        Composer $composer2 = $composer.startRestartGroup(-811494203);
        ComposerKt.sourceInformation($composer2, "C(ActionRow)P(1,4:c#ui.graphics.Color,2)304@11912L11,309@12121L517,303@11873L765:MountDetailScreen.kt#jsbuih");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(icon) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(tint) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(label) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
            z = destructive;
        } else if (($changed & 3072) == 0) {
            z = destructive;
            $dirty |= $composer2.changed(z) ? 2048 : 1024;
        } else {
            z = destructive;
        }
        if ((i & 16) != 0) {
            $dirty |= CpioConstants.C_ISBLK;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        if (($dirty & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            destructive2 = z;
        } else {
            boolean destructive3 = i2 != 0 ? false : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-811494203, $dirty, -1, "com.openminis.app.ui.settings.ActionRow (MountDetailScreen.kt:302)");
            }
            final boolean z2 = destructive3;
            SurfaceKt.m3075SurfaceT9BRK9s(ClickableKt.m300clickableoSLSa3U(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM()), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceContainerLow(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(387330528, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.MountDetailScreenKt$ActionRow$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    Composer $composer4;
                    long onSurface;
                    ComposerKt.sourceInformation($composer3, "C310@12131L501:MountDetailScreen.kt#jsbuih");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(387330528, $changed2, -1, "com.openminis.app.ui.settings.ActionRow.<anonymous> (MountDetailScreen.kt:310)");
                        }
                        Modifier modifier$iv$iv = PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16));
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(12));
                        ImageVector imageVector = icon;
                        long j = tint;
                        String str = label;
                        boolean z3 = z2;
                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, centerVertically, $composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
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
                            $composer3.createNode(constructor);
                        } else {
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
                        int i3 = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        int i4 = ((438 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1475697081, "C315@12333L64,316@12410L212:MountDetailScreen.kt#jsbuih");
                        IconKt.m2682Iconww6aTOc(imageVector, (String) null, (Modifier) null, j, $composer3, 48, 4);
                        if (z3) {
                            $composer4 = $composer3;
                            $composer4.startReplaceGroup(-324692320);
                            ComposerKt.sourceInformation($composer4, "318@12501L11");
                            onSurface = MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getError();
                        } else {
                            $composer4 = $composer3;
                            $composer4.startReplaceGroup(-324691132);
                            ComposerKt.sourceInformation($composer4, "318@12538L11");
                            onSurface = MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurface();
                        }
                        $composer4.endReplaceGroup();
                        TextKt.m3225Text4IGK_g(str, (Modifier) null, onSurface, 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131034);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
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
            }, $composer2, 54), $composer2, 12582912, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            destructive2 = destructive3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z3 = destructive2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.MountDetailScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MountDetailScreenKt.ActionRow_8V94_ZQ$lambda$17(icon, tint, label, z3, function0, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
