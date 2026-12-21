package com.openminis.app.ui.settings;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.widget.Toast;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.autofill.HintConstants;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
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
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.FolderKt;
import androidx.compose.material.icons.outlined.FolderSharedKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.SwipeToDismissBoxKt;
import androidx.compose.material3.SwipeToDismissBoxState;
import androidx.compose.material3.SwipeToDismissBoxValue;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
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
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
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
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.profileinstaller.ProfileVerifier;
import com.mibot.core.tool.LinkPolicy;
import com.omegabot.ui.OmegaRadius;
import com.omegabot.ui.OmegaTokens;
import com.omegabot.ui.OmegaTokensKt;
import com.openminis.app.R;
import com.openminis.app.data.MountedFoldersStore;
import com.openminis.app.data.SafMountHelper;
import com.openminis.app.data.repository.WebAppShortcutRepository;
import com.openminis.app.i18n.LocaleAwareCaseKt;
import com.openminis.app.ui.components.DialogTextFieldKt;
import com.openminis.app.ui.components.MinisButtonKt;
import com.openminis.app.ui.components.SafePickerLaunchKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.codec.language.Soundex;
import org.apache.commons.io.IOUtils;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: MountedFoldersScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000Z\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0005\u001aF\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\f\u001a\n\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002\u001a\r\u0010\u000f\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0010\u001a\u001b\u0010\u0011\u001a\u00020\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u0013\u001a\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002\u001a\r\u0010\u0018\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0010\u001a\u001d\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0015H\u0003¢\u0006\u0002\u0010\u001d\u001a#\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020 2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010!\u001a\u0015\u0010\"\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020 H\u0003¢\u0006\u0002\u0010#\u001ac\u0010$\u001a\u00020\u00012\u0006\u0010%\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\b2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010\u000526\u0010(\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(*\u0012\u0004\u0012\u00020\u00010)H\u0003¢\u0006\u0002\u0010+\u001a\u0010\u0010,\u001a\u00020\u00152\u0006\u0010-\u001a\u00020\bH\u0000\u001a\u0010\u0010.\u001a\u00020\b2\u0006\u0010/\u001a\u00020\u000eH\u0000\u001a\u0010\u00100\u001a\u00020\b2\u0006\u0010-\u001a\u00020\bH\u0002¨\u00061²\u0006\u0010\u00102\u001a\b\u0012\u0004\u0012\u00020 03X\u008a\u0084\u0002²\u0006\f\u00104\u001a\u0004\u0018\u00010\u000eX\u008a\u008e\u0002²\u0006\n\u00105\u001a\u00020\bX\u008a\u008e\u0002²\u0006\f\u00106\u001a\u0004\u0018\u00010\bX\u008a\u008e\u0002²\u0006\n\u00107\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u00108\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010\n\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u0010*\u001a\u00020\u0015X\u008a\u008e\u0002"}, d2 = {"MountedFoldersScreen", "", "store", "Lcom/openminis/app/data/MountedFoldersStore;", "onBack", "Lkotlin/Function0;", "onMountClick", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "mountId", "(Lcom/openminis/app/data/MountedFoldersStore;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "initialPickerUri", "Landroid/net/Uri;", "InfoBanner", "(Landroidx/compose/runtime/Composer;I)V", "AllFilesAccessBanner", "onClick", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "checkAllFilesAccess", "", "context", "Landroid/content/Context;", "EmptyState", "ListHeader", "count", "", "atCapacity", "(IZLandroidx/compose/runtime/Composer;I)V", "MountRow", "entry", "Lcom/openminis/app/data/MountedFoldersStore$Entry;", "(Lcom/openminis/app/data/MountedFoldersStore$Entry;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "AccessBadge", "(Lcom/openminis/app/data/MountedFoldersStore$Entry;Landroidx/compose/runtime/Composer;I)V", "AddMountSheet", "sourceUri", "initialName", "onDismiss", "onConfirm", "Lkotlin/Function2;", "allowWrite", "(Landroid/net/Uri;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "isValidMountName", "raw", "defaultMountName", "uri", "sanitize", "app_githubDebug", "entries", "", "pendingPickedUri", "pendingDefaultName", "addError", "showPickerIntro", "hasAllFilesAccess"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MountedFoldersScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessBadge$lambda$47(MountedFoldersStore.Entry entry, int i, Composer composer, int i2) {
        AccessBadge(entry, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddMountSheet$lambda$54(Uri uri, String str, Function0 function0, Function2 function2, int i, Composer composer, int i2) {
        AddMountSheet(uri, str, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AllFilesAccessBanner$lambda$37(Function0 function0, int i, Composer composer, int i2) {
        AllFilesAccessBanner(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmptyState$lambda$39(int i, Composer composer, int i2) {
        EmptyState(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoBanner$lambda$36(int i, Composer composer, int i2) {
        InfoBanner(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ListHeader$lambda$41(int i, boolean z, int i2, Composer composer, int i3) {
        ListHeader(i, z, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MountRow$lambda$46(MountedFoldersStore.Entry entry, Function0 function0, int i, Composer composer, int i2) {
        MountRow(entry, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MountedFoldersScreen$lambda$34(MountedFoldersStore mountedFoldersStore, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        MountedFoldersScreen(mountedFoldersStore, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0448  */
    /* JADX WARN: Code duplicated, block: B:102:0x044c  */
    /* JADX WARN: Code duplicated, block: B:104:0x0467  */
    /* JADX WARN: Code duplicated, block: B:105:0x0475  */
    /* JADX WARN: Code duplicated, block: B:109:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:111:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:112:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:114:0x0552  */
    /* JADX WARN: Code duplicated, block: B:117:0x055c  */
    /* JADX WARN: Code duplicated, block: B:78:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:82:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:86:0x037f  */
    /* JADX WARN: Code duplicated, block: B:88:0x039d  */
    /* JADX WARN: Code duplicated, block: B:89:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:92:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:96:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:98:0x042b  */
    public static final void MountedFoldersScreen(final MountedFoldersStore store, final Function0<Unit> onBack, final Function1<? super String, Unit> onMountClick, Composer $composer, final int $changed) {
        LifecycleOwner lifecycleOwner;
        boolean invalid$iv;
        Object it$iv;
        String str;
        ManagedActivityResultLauncher pickerLauncher;
        String str2;
        final Context context;
        Composer $composer2;
        final Uri pickedUri;
        final String msg;
        Object it$iv2;
        final MutableState addError$delegate;
        Object it$iv3;
        final MutableState showPickerIntro$delegate;
        Object it$iv4;
        final MutableState pendingPickedUri$delegate;
        boolean invalid$iv2;
        Object value$iv;
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onMountClick, "onMountClick");
        Composer $composer3 = $composer.startRestartGroup(-732599772);
        ComposerKt.sourceInformation($composer3, "C(MountedFoldersScreen)P(2)93@4151L7,94@4175L24,95@4233L16,98@4349L39,99@4419L31,100@4471L42,105@4754L34,110@5031L57,111@5134L7,112@5179L337,112@5146L370,131@6215L184,129@6112L287,140@6519L826,138@6426L919,161@7378L1958,199@9344L5101,160@7351L7094,346@16224L27,349@16444L1009,369@17483L164,345@16180L1478:MountedFoldersScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(store) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onBack) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(onMountClick) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-732599772, $dirty2, -1, "com.openminis.app.ui.settings.MountedFoldersScreen (MountedFoldersScreen.kt:92)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context2 = (Context) objConsume;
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
            final boolean isAtCapacity = MountedFoldersScreen$lambda$0(entries$delegate).size() >= 10;
            $composer3.startReplaceGroup(-1110014553);
            ComposerKt.sourceInformation($composer3, "CC(remember):MountedFoldersScreen.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv5 = mutableStateMutableStateOf$default;
            }
            final MutableState pendingPickedUri$delegate2 = (MutableState) it$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1110012321);
            ComposerKt.sourceInformation($composer3, "CC(remember):MountedFoldersScreen.kt#9igjgp");
            Object it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv6 = value$iv2;
            }
            final MutableState pendingDefaultName$delegate = (MutableState) it$iv6;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1110010646);
            ComposerKt.sourceInformation($composer3, "CC(remember):MountedFoldersScreen.kt#9igjgp");
            Object it$iv7 = $composer3.rememberedValue();
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default2);
                it$iv7 = mutableStateMutableStateOf$default2;
            }
            final MutableState addError$delegate2 = (MutableState) it$iv7;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1110001598);
            ComposerKt.sourceInformation($composer3, "CC(remember):MountedFoldersScreen.kt#9igjgp");
            Object it$iv8 = $composer3.rememberedValue();
            if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv8 = value$iv3;
            }
            final MutableState showPickerIntro$delegate2 = (MutableState) it$iv8;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1109992711);
            ComposerKt.sourceInformation($composer3, "CC(remember):MountedFoldersScreen.kt#9igjgp");
            Object it$iv9 = $composer3.rememberedValue();
            if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(checkAllFilesAccess(context2)), null, 2, null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv9 = value$iv4;
            }
            final MutableState hasAllFilesAccess$delegate = (MutableState) it$iv9;
            $composer3.endReplaceGroup();
            ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(localLifecycleOwner);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final LifecycleOwner lifecycleOwner2 = (LifecycleOwner) objConsume2;
            $composer3.startReplaceGroup(-1109987695);
            ComposerKt.sourceInformation($composer3, "CC(remember):MountedFoldersScreen.kt#9igjgp");
            boolean invalid$iv3 = $composer3.changedInstance(context2) | $composer3.changedInstance(lifecycleOwner2);
            Object it$iv10 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv10 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = new Function1() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MountedFoldersScreenKt.MountedFoldersScreen$lambda$19$lambda$18(lifecycleOwner2, context2, hasAllFilesAccess$delegate, (DisposableEffectScope) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv5);
                it$iv10 = value$iv5;
            }
            $composer3.endReplaceGroup();
            EffectsKt.DisposableEffect(lifecycleOwner2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) it$iv10, $composer3, 0);
            ActivityResultContracts.RequestMultiplePermissions requestMultiplePermissions = new ActivityResultContracts.RequestMultiplePermissions();
            $composer3.startReplaceGroup(-1109954696);
            ComposerKt.sourceInformation($composer3, "CC(remember):MountedFoldersScreen.kt#9igjgp");
            boolean invalid$iv4 = $composer3.changedInstance(context2) | $composer3.changedInstance(scope) | $composer3.changedInstance(store);
            Object it$iv11 = $composer3.rememberedValue();
            if (invalid$iv4) {
                lifecycleOwner = lifecycleOwner2;
            } else {
                lifecycleOwner = lifecycleOwner2;
                if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                }
                $composer3.endReplaceGroup();
                final ManagedActivityResultLauncher legacyStorageLauncher = ActivityResultRegistryKt.rememberLauncherForActivityResult(requestMultiplePermissions, (Function1) it$iv11, $composer3, 0);
                ActivityResultContracts.OpenDocumentTree openDocumentTree = new ActivityResultContracts.OpenDocumentTree();
                $composer3.startReplaceGroup(-1109944326);
                ComposerKt.sourceInformation($composer3, "CC(remember):MountedFoldersScreen.kt#9igjgp");
                invalid$iv = $composer3.changedInstance(context2);
                it$iv = $composer3.rememberedValue();
                if (invalid$iv) {
                    str = "CC(remember):MountedFoldersScreen.kt#9igjgp";
                } else {
                    str = "CC(remember):MountedFoldersScreen.kt#9igjgp";
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                    }
                    $composer3.endReplaceGroup();
                    pickerLauncher = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocumentTree, (Function1) it$iv, $composer3, 0);
                    str2 = str;
                    context = context2;
                    $composer2 = $composer3;
                    ScaffoldKt.m2940ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(-1284264224, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt.MountedFoldersScreen.2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer4, int $changed2) {
                            ComposerKt.sourceInformation($composer4, "C164@7546L185,169@7759L1552,162@7408L1918:MountedFoldersScreen.kt#jsbuih");
                            if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1284264224, $changed2, -1, "com.openminis.app.ui.settings.MountedFoldersScreen.<anonymous> (MountedFoldersScreen.kt:162)");
                                }
                                Function2<Composer, Integer, Unit> function2M12011getLambda1$app_githubDebug = ComposableSingletons$MountedFoldersScreenKt.INSTANCE.m12011getLambda1$app_githubDebug();
                                final Function0<Unit> function0 = onBack;
                                OmegaTokensKt.m9420OmegaAppBarGHTll3U(function2M12011getLambda1$app_githubDebug, null, ComposableLambdaKt.rememberComposableLambda(-960898022, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt.MountedFoldersScreen.2.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                        invoke(composer, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer $composer5, int $changed3) {
                                        ComposerKt.sourceInformation($composer5, "C165@7568L145:MountedFoldersScreen.kt#jsbuih");
                                        if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-960898022, $changed3, -1, "com.openminis.app.ui.settings.MountedFoldersScreen.<anonymous>.<anonymous> (MountedFoldersScreen.kt:165)");
                                            }
                                            IconButtonKt.IconButton(function0, null, false, null, null, ComposableSingletons$MountedFoldersScreenKt.INSTANCE.m12017getLambda2$app_githubDebug(), $composer5, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        $composer5.skipToGroupEnd();
                                    }
                                }, $composer4, 54), ComposableLambdaKt.rememberComposableLambda(96780227, true, new C03082(context2, legacyStorageLauncher, isAtCapacity, showPickerIntro$delegate2), $composer4, 54), 0.0f, null, null, null, $composer4, 3462, 242);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer4.skipToGroupEnd();
                        }

                        /* JADX INFO: renamed from: com.openminis.app.ui.settings.MountedFoldersScreenKt$MountedFoldersScreen$2$2, reason: invalid class name and collision with other inner class name */
                        /* JADX INFO: compiled from: MountedFoldersScreen.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class C03082 implements Function3<RowScope, Composer, Integer, Unit> {
                            final /* synthetic */ Context $context;
                            final /* synthetic */ boolean $isAtCapacity;
                            final /* synthetic */ ManagedActivityResultLauncher<String[], Map<String, Boolean>> $legacyStorageLauncher;
                            final /* synthetic */ MutableState<Boolean> $showPickerIntro$delegate;

                            C03082(Context context, ManagedActivityResultLauncher<String[], Map<String, Boolean>> managedActivityResultLauncher, boolean z, MutableState<Boolean> mutableState) {
                                this.$context = context;
                                this.$legacyStorageLauncher = managedActivityResultLauncher;
                                this.$isAtCapacity = z;
                                this.$showPickerIntro$delegate = mutableState;
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                invoke(rowScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope OmegaAppBar, Composer $composer, int $changed) {
                                Intrinsics.checkNotNullParameter(OmegaAppBar, "$this$OmegaAppBar");
                                ComposerKt.sourceInformation($composer, "C171@7827L1296,170@7781L1512:MountedFoldersScreen.kt#jsbuih");
                                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(96780227, $changed, -1, "com.openminis.app.ui.settings.MountedFoldersScreen.<anonymous>.<anonymous> (MountedFoldersScreen.kt:170)");
                                    }
                                    $composer.startReplaceGroup(1241062094);
                                    ComposerKt.sourceInformation($composer, "CC(remember):MountedFoldersScreen.kt#9igjgp");
                                    boolean invalid$iv = $composer.changedInstance(this.$context) | $composer.changedInstance(this.$legacyStorageLauncher);
                                    final Context context = this.$context;
                                    final ManagedActivityResultLauncher<String[], Map<String, Boolean>> managedActivityResultLauncher = this.$legacyStorageLauncher;
                                    final MutableState<Boolean> mutableState = this.$showPickerIntro$delegate;
                                    Object it$iv = $composer.rememberedValue();
                                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$MountedFoldersScreen$2$2$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return MountedFoldersScreenKt.AnonymousClass2.C03082.invoke$lambda$1$lambda$0(context, managedActivityResultLauncher, mutableState);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv);
                                        it$iv = value$iv;
                                    }
                                    $composer.endReplaceGroup();
                                    IconButtonKt.IconButton((Function0) it$iv, null, !this.$isAtCapacity, null, null, ComposableSingletons$MountedFoldersScreenKt.INSTANCE.m12018getLambda3$app_githubDebug(), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 26);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer.skipToGroupEnd();
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(Context $context, ManagedActivityResultLauncher $legacyStorageLauncher, MutableState $showPickerIntro$delegate) {
                                if (Build.VERSION.SDK_INT != 29 || $context.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                                    MountedFoldersScreenKt.MountedFoldersScreen$lambda$12($showPickerIntro$delegate, true);
                                } else {
                                    $legacyStorageLauncher.launch(new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"});
                                }
                                return Unit.INSTANCE;
                            }
                        }
                    }, $composer3, 54), null, null, null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(1341151285, true, new AnonymousClass3(context2, legacyStorageLauncher, isAtCapacity, entries$delegate, scope, store, onMountClick, hasAllFilesAccess$delegate), $composer3, 54), $composer2, 805306416, 509);
                    pickedUri = MountedFoldersScreen$lambda$2(pendingPickedUri$delegate2);
                    $composer2.startReplaceGroup(-1109689579);
                    ComposerKt.sourceInformation($composer2, "308@14641L27,309@14694L342,305@14521L526");
                    if (pickedUri != null) {
                        String strMountedFoldersScreen$lambda$5 = MountedFoldersScreen$lambda$5(pendingDefaultName$delegate);
                        $composer2.startReplaceGroup(-1109685221);
                        ComposerKt.sourceInformation($composer2, str2);
                        it$iv4 = $composer2.rememberedValue();
                        if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                            pendingPickedUri$delegate = pendingPickedUri$delegate2;
                            Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return MountedFoldersScreenKt.MountedFoldersScreen$lambda$26$lambda$25(pendingPickedUri$delegate);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv6);
                            it$iv4 = value$iv6;
                        } else {
                            pendingPickedUri$delegate = pendingPickedUri$delegate2;
                        }
                        Function0 function0 = (Function0) it$iv4;
                        $composer2.endReplaceGroup();
                        $composer2.startReplaceGroup(-1109683210);
                        ComposerKt.sourceInformation($composer2, str2);
                        invalid$iv2 = $composer2.changedInstance(scope) | $composer2.changedInstance(store) | $composer2.changedInstance(pickedUri) | $composer2.changedInstance(context);
                        value$iv = $composer2.rememberedValue();
                        if (!invalid$iv2 || value$iv == Composer.INSTANCE.getEmpty()) {
                            context = context;
                            final MutableState mutableState = pendingPickedUri$delegate;
                            value$iv = new Function2() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return MountedFoldersScreenKt.MountedFoldersScreen$lambda$28$lambda$27(scope, store, pickedUri, context, addError$delegate2, mutableState, (String) obj, ((Boolean) obj2).booleanValue());
                                }
                            };
                            $composer2.updateRememberedValue(value$iv);
                        } else {
                            context = context;
                        }
                        $composer2.endReplaceGroup();
                        AddMountSheet(pickedUri, strMountedFoldersScreen$lambda$5, function0, (Function2) value$iv, $composer2, 384);
                    }
                    $composer2.endReplaceGroup();
                    msg = MountedFoldersScreen$lambda$8(addError$delegate2);
                    $composer2.startReplaceGroup(-1109671227);
                    ComposerKt.sourceInformation($composer2, "*323@15134L19,324@15183L160,329@15364L13,322@15090L298");
                    if (msg == null) {
                        $composer2.startReplaceGroup(1778072498);
                        ComposerKt.sourceInformation($composer2, str2);
                        it$iv2 = $composer2.rememberedValue();
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                            addError$delegate = addError$delegate2;
                            Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return MountedFoldersScreenKt.MountedFoldersScreen$lambda$31$lambda$30$lambda$29(addError$delegate);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv7);
                            it$iv2 = value$iv7;
                        } else {
                            addError$delegate = addError$delegate2;
                        }
                        $composer2.endReplaceGroup();
                        AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv2, ComposableLambdaKt.rememberComposableLambda(1163956890, true, new MountedFoldersScreenKt$MountedFoldersScreen$6$2(addError$delegate), $composer2, 54), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1005861515, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$MountedFoldersScreen$6$3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed2) {
                                ComposerKt.sourceInformation($composer4, "C329@15366L9:MountedFoldersScreen.kt#jsbuih");
                                if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                                    $composer4.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1005861515, $changed2, -1, "com.openminis.app.ui.settings.MountedFoldersScreen.<anonymous>.<anonymous> (MountedFoldersScreen.kt:329)");
                                }
                                TextKt.m3225Text4IGK_g(msg, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 0, 0, 131070);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1572918, 0, 16316);
                        Unit unit = Unit.INSTANCE;
                        Unit unit2 = Unit.INSTANCE;
                    }
                    $composer2.endReplaceGroup();
                    if (MountedFoldersScreen$lambda$11(showPickerIntro$delegate2)) {
                        $composer2.startReplaceGroup(-1109634565);
                        ComposerKt.sourceInformation($composer2, str2);
                        it$iv3 = $composer2.rememberedValue();
                        if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                            showPickerIntro$delegate = showPickerIntro$delegate2;
                            Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return MountedFoldersScreenKt.MountedFoldersScreen$lambda$33$lambda$32(showPickerIntro$delegate);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv8);
                            it$iv3 = value$iv8;
                        } else {
                            showPickerIntro$delegate = showPickerIntro$delegate2;
                        }
                        $composer2.endReplaceGroup();
                        AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv3, ComposableLambdaKt.rememberComposableLambda(1240730202, true, new AnonymousClass8(pickerLauncher, context, showPickerIntro$delegate), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(1739287004, true, new AnonymousClass9(showPickerIntro$delegate), $composer2, 54), null, ComposableSingletons$MountedFoldersScreenKt.INSTANCE.m12024getLambda9$app_githubDebug(), ComposableSingletons$MountedFoldersScreenKt.INSTANCE.m12012getLambda10$app_githubDebug(), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16276);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                Object value$iv9 = new Function1() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MountedFoldersScreenKt.MountedFoldersScreen$lambda$24$lambda$23(context2, pendingPickedUri$delegate2, pendingDefaultName$delegate, (Uri) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv9);
                it$iv = value$iv9;
                $composer3.endReplaceGroup();
                pickerLauncher = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocumentTree, (Function1) it$iv, $composer3, 0);
                str2 = str;
                context = context2;
                $composer2 = $composer3;
                ScaffoldKt.m2940ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(-1284264224, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt.MountedFoldersScreen.2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) {
                        ComposerKt.sourceInformation($composer4, "C164@7546L185,169@7759L1552,162@7408L1918:MountedFoldersScreen.kt#jsbuih");
                        if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1284264224, $changed2, -1, "com.openminis.app.ui.settings.MountedFoldersScreen.<anonymous> (MountedFoldersScreen.kt:162)");
                            }
                            Function2<Composer, Integer, Unit> function2M12011getLambda1$app_githubDebug = ComposableSingletons$MountedFoldersScreenKt.INSTANCE.m12011getLambda1$app_githubDebug();
                            final Function0<Unit> function1 = onBack;
                            OmegaTokensKt.m9420OmegaAppBarGHTll3U(function2M12011getLambda1$app_githubDebug, null, ComposableLambdaKt.rememberComposableLambda(-960898022, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt.MountedFoldersScreen.2.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer5, int $changed3) {
                                    ComposerKt.sourceInformation($composer5, "C165@7568L145:MountedFoldersScreen.kt#jsbuih");
                                    if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-960898022, $changed3, -1, "com.openminis.app.ui.settings.MountedFoldersScreen.<anonymous>.<anonymous> (MountedFoldersScreen.kt:165)");
                                        }
                                        IconButtonKt.IconButton(function1, null, false, null, null, ComposableSingletons$MountedFoldersScreenKt.INSTANCE.m12017getLambda2$app_githubDebug(), $composer5, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer5.skipToGroupEnd();
                                }
                            }, $composer4, 54), ComposableLambdaKt.rememberComposableLambda(96780227, true, new C03082(context2, legacyStorageLauncher, isAtCapacity, showPickerIntro$delegate2), $composer4, 54), 0.0f, null, null, null, $composer4, 3462, 242);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer4.skipToGroupEnd();
                    }

                    /* JADX INFO: renamed from: com.openminis.app.ui.settings.MountedFoldersScreenKt$MountedFoldersScreen$2$2, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: MountedFoldersScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class C03082 implements Function3<RowScope, Composer, Integer, Unit> {
                        final /* synthetic */ Context $context;
                        final /* synthetic */ boolean $isAtCapacity;
                        final /* synthetic */ ManagedActivityResultLauncher<String[], Map<String, Boolean>> $legacyStorageLauncher;
                        final /* synthetic */ MutableState<Boolean> $showPickerIntro$delegate;

                        C03082(Context context, ManagedActivityResultLauncher<String[], Map<String, Boolean>> managedActivityResultLauncher, boolean z, MutableState<Boolean> mutableState) {
                            this.$context = context;
                            this.$legacyStorageLauncher = managedActivityResultLauncher;
                            this.$isAtCapacity = z;
                            this.$showPickerIntro$delegate = mutableState;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                            invoke(rowScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope OmegaAppBar, Composer $composer, int $changed) {
                            Intrinsics.checkNotNullParameter(OmegaAppBar, "$this$OmegaAppBar");
                            ComposerKt.sourceInformation($composer, "C171@7827L1296,170@7781L1512:MountedFoldersScreen.kt#jsbuih");
                            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(96780227, $changed, -1, "com.openminis.app.ui.settings.MountedFoldersScreen.<anonymous>.<anonymous> (MountedFoldersScreen.kt:170)");
                                }
                                $composer.startReplaceGroup(1241062094);
                                ComposerKt.sourceInformation($composer, "CC(remember):MountedFoldersScreen.kt#9igjgp");
                                boolean invalid$iv = $composer.changedInstance(this.$context) | $composer.changedInstance(this.$legacyStorageLauncher);
                                final Context context = this.$context;
                                final ManagedActivityResultLauncher managedActivityResultLauncher = this.$legacyStorageLauncher;
                                final MutableState mutableState = this.$showPickerIntro$delegate;
                                Object it$iv = $composer.rememberedValue();
                                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$MountedFoldersScreen$2$2$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return MountedFoldersScreenKt.AnonymousClass2.C03082.invoke$lambda$1$lambda$0(context, managedActivityResultLauncher, mutableState);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv);
                                    it$iv = value$iv;
                                }
                                $composer.endReplaceGroup();
                                IconButtonKt.IconButton((Function0) it$iv, null, !this.$isAtCapacity, null, null, ComposableSingletons$MountedFoldersScreenKt.INSTANCE.m12018getLambda3$app_githubDebug(), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 26);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer.skipToGroupEnd();
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(Context $context, ManagedActivityResultLauncher $legacyStorageLauncher, MutableState $showPickerIntro$delegate) {
                            if (Build.VERSION.SDK_INT != 29 || $context.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                                MountedFoldersScreenKt.MountedFoldersScreen$lambda$12($showPickerIntro$delegate, true);
                            } else {
                                $legacyStorageLauncher.launch(new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"});
                            }
                            return Unit.INSTANCE;
                        }
                    }
                }, $composer3, 54), null, null, null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(1341151285, true, new AnonymousClass3(context2, legacyStorageLauncher, isAtCapacity, entries$delegate, scope, store, onMountClick, hasAllFilesAccess$delegate), $composer3, 54), $composer2, 805306416, 509);
                pickedUri = MountedFoldersScreen$lambda$2(pendingPickedUri$delegate2);
                $composer2.startReplaceGroup(-1109689579);
                ComposerKt.sourceInformation($composer2, "308@14641L27,309@14694L342,305@14521L526");
                if (pickedUri != null) {
                    String strMountedFoldersScreen$lambda$6 = MountedFoldersScreen$lambda$5(pendingDefaultName$delegate);
                    $composer2.startReplaceGroup(-1109685221);
                    ComposerKt.sourceInformation($composer2, str2);
                    it$iv4 = $composer2.rememberedValue();
                    if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                        pendingPickedUri$delegate = pendingPickedUri$delegate2;
                        Object value$iv10 = new Function0() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MountedFoldersScreenKt.MountedFoldersScreen$lambda$26$lambda$25(pendingPickedUri$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv10);
                        it$iv4 = value$iv10;
                    } else {
                        pendingPickedUri$delegate = pendingPickedUri$delegate2;
                    }
                    Function0 function1 = (Function0) it$iv4;
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(-1109683210);
                    ComposerKt.sourceInformation($composer2, str2);
                    invalid$iv2 = $composer2.changedInstance(scope) | $composer2.changedInstance(store) | $composer2.changedInstance(pickedUri) | $composer2.changedInstance(context);
                    value$iv = $composer2.rememberedValue();
                    if (invalid$iv2) {
                        context = context;
                        final MutableState mutableState2 = pendingPickedUri$delegate;
                        value$iv = new Function2() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return MountedFoldersScreenKt.MountedFoldersScreen$lambda$28$lambda$27(scope, store, pickedUri, context, addError$delegate2, mutableState2, (String) obj, ((Boolean) obj2).booleanValue());
                            }
                        };
                        $composer2.updateRememberedValue(value$iv);
                    } else {
                        context = context;
                        final MutableState mutableState3 = pendingPickedUri$delegate;
                        value$iv = new Function2() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return MountedFoldersScreenKt.MountedFoldersScreen$lambda$28$lambda$27(scope, store, pickedUri, context, addError$delegate2, mutableState3, (String) obj, ((Boolean) obj2).booleanValue());
                            }
                        };
                        $composer2.updateRememberedValue(value$iv);
                    }
                    $composer2.endReplaceGroup();
                    AddMountSheet(pickedUri, strMountedFoldersScreen$lambda$6, function1, (Function2) value$iv, $composer2, 384);
                }
                $composer2.endReplaceGroup();
                msg = MountedFoldersScreen$lambda$8(addError$delegate2);
                $composer2.startReplaceGroup(-1109671227);
                ComposerKt.sourceInformation($composer2, "*323@15134L19,324@15183L160,329@15364L13,322@15090L298");
                if (msg == null) {
                    $composer2.startReplaceGroup(1778072498);
                    ComposerKt.sourceInformation($composer2, str2);
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        addError$delegate = addError$delegate2;
                        Object value$iv11 = new Function0() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MountedFoldersScreenKt.MountedFoldersScreen$lambda$31$lambda$30$lambda$29(addError$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv11);
                        it$iv2 = value$iv11;
                    } else {
                        addError$delegate = addError$delegate2;
                    }
                    $composer2.endReplaceGroup();
                    AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv2, ComposableLambdaKt.rememberComposableLambda(1163956890, true, new MountedFoldersScreenKt$MountedFoldersScreen$6$2(addError$delegate), $composer2, 54), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1005861515, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$MountedFoldersScreen$6$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer4, int $changed2) {
                            ComposerKt.sourceInformation($composer4, "C329@15366L9:MountedFoldersScreen.kt#jsbuih");
                            if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                                $composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1005861515, $changed2, -1, "com.openminis.app.ui.settings.MountedFoldersScreen.<anonymous>.<anonymous> (MountedFoldersScreen.kt:329)");
                            }
                            TextKt.m3225Text4IGK_g(msg, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1572918, 0, 16316);
                    Unit unit3 = Unit.INSTANCE;
                    Unit unit4 = Unit.INSTANCE;
                }
                $composer2.endReplaceGroup();
                if (MountedFoldersScreen$lambda$11(showPickerIntro$delegate2)) {
                    $composer2.startReplaceGroup(-1109634565);
                    ComposerKt.sourceInformation($composer2, str2);
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                        showPickerIntro$delegate = showPickerIntro$delegate2;
                        Object value$iv12 = new Function0() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MountedFoldersScreenKt.MountedFoldersScreen$lambda$33$lambda$32(showPickerIntro$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv12);
                        it$iv3 = value$iv12;
                    } else {
                        showPickerIntro$delegate = showPickerIntro$delegate2;
                    }
                    $composer2.endReplaceGroup();
                    AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv3, ComposableLambdaKt.rememberComposableLambda(1240730202, true, new AnonymousClass8(pickerLauncher, context, showPickerIntro$delegate), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(1739287004, true, new AnonymousClass9(showPickerIntro$delegate), $composer2, 54), null, ComposableSingletons$MountedFoldersScreenKt.INSTANCE.m12024getLambda9$app_githubDebug(), ComposableSingletons$MountedFoldersScreenKt.INSTANCE.m12012getLambda10$app_githubDebug(), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16276);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            Object value$iv13 = new Function1() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MountedFoldersScreenKt.MountedFoldersScreen$lambda$22$lambda$21(context2, scope, hasAllFilesAccess$delegate, store, (Map) obj);
                }
            };
            $composer3.updateRememberedValue(value$iv13);
            it$iv11 = value$iv13;
            $composer3.endReplaceGroup();
            final ManagedActivityResultLauncher<String[], Map<String, Boolean>> legacyStorageLauncher2 = ActivityResultRegistryKt.rememberLauncherForActivityResult(requestMultiplePermissions, (Function1) it$iv11, $composer3, 0);
            ActivityResultContracts.OpenDocumentTree openDocumentTree2 = new ActivityResultContracts.OpenDocumentTree();
            $composer3.startReplaceGroup(-1109944326);
            ComposerKt.sourceInformation($composer3, "CC(remember):MountedFoldersScreen.kt#9igjgp");
            invalid$iv = $composer3.changedInstance(context2);
            it$iv = $composer3.rememberedValue();
            if (invalid$iv) {
                str = "CC(remember):MountedFoldersScreen.kt#9igjgp";
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                }
                $composer3.endReplaceGroup();
                pickerLauncher = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocumentTree2, (Function1) it$iv, $composer3, 0);
                str2 = str;
                context = context2;
                $composer2 = $composer3;
                ScaffoldKt.m2940ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(-1284264224, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt.MountedFoldersScreen.2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) {
                        ComposerKt.sourceInformation($composer4, "C164@7546L185,169@7759L1552,162@7408L1918:MountedFoldersScreen.kt#jsbuih");
                        if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1284264224, $changed2, -1, "com.openminis.app.ui.settings.MountedFoldersScreen.<anonymous> (MountedFoldersScreen.kt:162)");
                            }
                            Function2<Composer, Integer, Unit> function2M12011getLambda1$app_githubDebug = ComposableSingletons$MountedFoldersScreenKt.INSTANCE.m12011getLambda1$app_githubDebug();
                            final Function0<Unit> function2 = onBack;
                            OmegaTokensKt.m9420OmegaAppBarGHTll3U(function2M12011getLambda1$app_githubDebug, null, ComposableLambdaKt.rememberComposableLambda(-960898022, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt.MountedFoldersScreen.2.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer5, int $changed3) {
                                    ComposerKt.sourceInformation($composer5, "C165@7568L145:MountedFoldersScreen.kt#jsbuih");
                                    if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-960898022, $changed3, -1, "com.openminis.app.ui.settings.MountedFoldersScreen.<anonymous>.<anonymous> (MountedFoldersScreen.kt:165)");
                                        }
                                        IconButtonKt.IconButton(function2, null, false, null, null, ComposableSingletons$MountedFoldersScreenKt.INSTANCE.m12017getLambda2$app_githubDebug(), $composer5, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer5.skipToGroupEnd();
                                }
                            }, $composer4, 54), ComposableLambdaKt.rememberComposableLambda(96780227, true, new C03082(context2, legacyStorageLauncher2, isAtCapacity, showPickerIntro$delegate2), $composer4, 54), 0.0f, null, null, null, $composer4, 3462, 242);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer4.skipToGroupEnd();
                    }

                    /* JADX INFO: renamed from: com.openminis.app.ui.settings.MountedFoldersScreenKt$MountedFoldersScreen$2$2, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: MountedFoldersScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class C03082 implements Function3<RowScope, Composer, Integer, Unit> {
                        final /* synthetic */ Context $context;
                        final /* synthetic */ boolean $isAtCapacity;
                        final /* synthetic */ ManagedActivityResultLauncher<String[], Map<String, Boolean>> $legacyStorageLauncher;
                        final /* synthetic */ MutableState<Boolean> $showPickerIntro$delegate;

                        C03082(Context context, ManagedActivityResultLauncher<String[], Map<String, Boolean>> managedActivityResultLauncher, boolean z, MutableState<Boolean> mutableState) {
                            this.$context = context;
                            this.$legacyStorageLauncher = managedActivityResultLauncher;
                            this.$isAtCapacity = z;
                            this.$showPickerIntro$delegate = mutableState;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                            invoke(rowScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope OmegaAppBar, Composer $composer, int $changed) {
                            Intrinsics.checkNotNullParameter(OmegaAppBar, "$this$OmegaAppBar");
                            ComposerKt.sourceInformation($composer, "C171@7827L1296,170@7781L1512:MountedFoldersScreen.kt#jsbuih");
                            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(96780227, $changed, -1, "com.openminis.app.ui.settings.MountedFoldersScreen.<anonymous>.<anonymous> (MountedFoldersScreen.kt:170)");
                                }
                                $composer.startReplaceGroup(1241062094);
                                ComposerKt.sourceInformation($composer, "CC(remember):MountedFoldersScreen.kt#9igjgp");
                                boolean invalid$iv = $composer.changedInstance(this.$context) | $composer.changedInstance(this.$legacyStorageLauncher);
                                final Context context = this.$context;
                                final ManagedActivityResultLauncher managedActivityResultLauncher = this.$legacyStorageLauncher;
                                final MutableState mutableState = this.$showPickerIntro$delegate;
                                Object it$iv = $composer.rememberedValue();
                                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$MountedFoldersScreen$2$2$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return MountedFoldersScreenKt.AnonymousClass2.C03082.invoke$lambda$1$lambda$0(context, managedActivityResultLauncher, mutableState);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv);
                                    it$iv = value$iv;
                                }
                                $composer.endReplaceGroup();
                                IconButtonKt.IconButton((Function0) it$iv, null, !this.$isAtCapacity, null, null, ComposableSingletons$MountedFoldersScreenKt.INSTANCE.m12018getLambda3$app_githubDebug(), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 26);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer.skipToGroupEnd();
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(Context $context, ManagedActivityResultLauncher $legacyStorageLauncher, MutableState $showPickerIntro$delegate) {
                            if (Build.VERSION.SDK_INT != 29 || $context.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                                MountedFoldersScreenKt.MountedFoldersScreen$lambda$12($showPickerIntro$delegate, true);
                            } else {
                                $legacyStorageLauncher.launch(new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"});
                            }
                            return Unit.INSTANCE;
                        }
                    }
                }, $composer3, 54), null, null, null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(1341151285, true, new AnonymousClass3(context2, legacyStorageLauncher2, isAtCapacity, entries$delegate, scope, store, onMountClick, hasAllFilesAccess$delegate), $composer3, 54), $composer2, 805306416, 509);
                pickedUri = MountedFoldersScreen$lambda$2(pendingPickedUri$delegate2);
                $composer2.startReplaceGroup(-1109689579);
                ComposerKt.sourceInformation($composer2, "308@14641L27,309@14694L342,305@14521L526");
                if (pickedUri != null) {
                    String strMountedFoldersScreen$lambda$7 = MountedFoldersScreen$lambda$5(pendingDefaultName$delegate);
                    $composer2.startReplaceGroup(-1109685221);
                    ComposerKt.sourceInformation($composer2, str2);
                    it$iv4 = $composer2.rememberedValue();
                    if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                        pendingPickedUri$delegate = pendingPickedUri$delegate2;
                        Object value$iv14 = new Function0() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MountedFoldersScreenKt.MountedFoldersScreen$lambda$26$lambda$25(pendingPickedUri$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv14);
                        it$iv4 = value$iv14;
                    } else {
                        pendingPickedUri$delegate = pendingPickedUri$delegate2;
                    }
                    Function0 function2 = (Function0) it$iv4;
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(-1109683210);
                    ComposerKt.sourceInformation($composer2, str2);
                    invalid$iv2 = $composer2.changedInstance(scope) | $composer2.changedInstance(store) | $composer2.changedInstance(pickedUri) | $composer2.changedInstance(context);
                    value$iv = $composer2.rememberedValue();
                    if (invalid$iv2) {
                        context = context;
                        final MutableState mutableState4 = pendingPickedUri$delegate;
                        value$iv = new Function2() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return MountedFoldersScreenKt.MountedFoldersScreen$lambda$28$lambda$27(scope, store, pickedUri, context, addError$delegate2, mutableState4, (String) obj, ((Boolean) obj2).booleanValue());
                            }
                        };
                        $composer2.updateRememberedValue(value$iv);
                    } else {
                        context = context;
                        final MutableState mutableState5 = pendingPickedUri$delegate;
                        value$iv = new Function2() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return MountedFoldersScreenKt.MountedFoldersScreen$lambda$28$lambda$27(scope, store, pickedUri, context, addError$delegate2, mutableState5, (String) obj, ((Boolean) obj2).booleanValue());
                            }
                        };
                        $composer2.updateRememberedValue(value$iv);
                    }
                    $composer2.endReplaceGroup();
                    AddMountSheet(pickedUri, strMountedFoldersScreen$lambda$7, function2, (Function2) value$iv, $composer2, 384);
                }
                $composer2.endReplaceGroup();
                msg = MountedFoldersScreen$lambda$8(addError$delegate2);
                $composer2.startReplaceGroup(-1109671227);
                ComposerKt.sourceInformation($composer2, "*323@15134L19,324@15183L160,329@15364L13,322@15090L298");
                if (msg == null) {
                    $composer2.startReplaceGroup(1778072498);
                    ComposerKt.sourceInformation($composer2, str2);
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        addError$delegate = addError$delegate2;
                        Object value$iv15 = new Function0() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MountedFoldersScreenKt.MountedFoldersScreen$lambda$31$lambda$30$lambda$29(addError$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv15);
                        it$iv2 = value$iv15;
                    } else {
                        addError$delegate = addError$delegate2;
                    }
                    $composer2.endReplaceGroup();
                    AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv2, ComposableLambdaKt.rememberComposableLambda(1163956890, true, new MountedFoldersScreenKt$MountedFoldersScreen$6$2(addError$delegate), $composer2, 54), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1005861515, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$MountedFoldersScreen$6$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer4, int $changed2) {
                            ComposerKt.sourceInformation($composer4, "C329@15366L9:MountedFoldersScreen.kt#jsbuih");
                            if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                                $composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1005861515, $changed2, -1, "com.openminis.app.ui.settings.MountedFoldersScreen.<anonymous>.<anonymous> (MountedFoldersScreen.kt:329)");
                            }
                            TextKt.m3225Text4IGK_g(msg, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1572918, 0, 16316);
                    Unit unit5 = Unit.INSTANCE;
                    Unit unit6 = Unit.INSTANCE;
                }
                $composer2.endReplaceGroup();
                if (MountedFoldersScreen$lambda$11(showPickerIntro$delegate2)) {
                    $composer2.startReplaceGroup(-1109634565);
                    ComposerKt.sourceInformation($composer2, str2);
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                        showPickerIntro$delegate = showPickerIntro$delegate2;
                        Object value$iv16 = new Function0() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MountedFoldersScreenKt.MountedFoldersScreen$lambda$33$lambda$32(showPickerIntro$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv16);
                        it$iv3 = value$iv16;
                    } else {
                        showPickerIntro$delegate = showPickerIntro$delegate2;
                    }
                    $composer2.endReplaceGroup();
                    AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv3, ComposableLambdaKt.rememberComposableLambda(1240730202, true, new AnonymousClass8(pickerLauncher, context, showPickerIntro$delegate), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(1739287004, true, new AnonymousClass9(showPickerIntro$delegate), $composer2, 54), null, ComposableSingletons$MountedFoldersScreenKt.INSTANCE.m12024getLambda9$app_githubDebug(), ComposableSingletons$MountedFoldersScreenKt.INSTANCE.m12012getLambda10$app_githubDebug(), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16276);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                str = "CC(remember):MountedFoldersScreen.kt#9igjgp";
            }
            Object value$iv17 = new Function1() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MountedFoldersScreenKt.MountedFoldersScreen$lambda$24$lambda$23(context2, pendingPickedUri$delegate2, pendingDefaultName$delegate, (Uri) obj);
                }
            };
            $composer3.updateRememberedValue(value$iv17);
            it$iv = value$iv17;
            $composer3.endReplaceGroup();
            pickerLauncher = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocumentTree2, (Function1) it$iv, $composer3, 0);
            str2 = str;
            context = context2;
            $composer2 = $composer3;
            ScaffoldKt.m2940ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(-1284264224, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt.MountedFoldersScreen.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C164@7546L185,169@7759L1552,162@7408L1918:MountedFoldersScreen.kt#jsbuih");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1284264224, $changed2, -1, "com.openminis.app.ui.settings.MountedFoldersScreen.<anonymous> (MountedFoldersScreen.kt:162)");
                        }
                        Function2<Composer, Integer, Unit> function2M12011getLambda1$app_githubDebug = ComposableSingletons$MountedFoldersScreenKt.INSTANCE.m12011getLambda1$app_githubDebug();
                        final Function0<Unit> function3 = onBack;
                        OmegaTokensKt.m9420OmegaAppBarGHTll3U(function2M12011getLambda1$app_githubDebug, null, ComposableLambdaKt.rememberComposableLambda(-960898022, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt.MountedFoldersScreen.2.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer5, int $changed3) {
                                ComposerKt.sourceInformation($composer5, "C165@7568L145:MountedFoldersScreen.kt#jsbuih");
                                if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-960898022, $changed3, -1, "com.openminis.app.ui.settings.MountedFoldersScreen.<anonymous>.<anonymous> (MountedFoldersScreen.kt:165)");
                                    }
                                    IconButtonKt.IconButton(function3, null, false, null, null, ComposableSingletons$MountedFoldersScreenKt.INSTANCE.m12017getLambda2$app_githubDebug(), $composer5, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer5.skipToGroupEnd();
                            }
                        }, $composer4, 54), ComposableLambdaKt.rememberComposableLambda(96780227, true, new C03082(context2, legacyStorageLauncher2, isAtCapacity, showPickerIntro$delegate2), $composer4, 54), 0.0f, null, null, null, $composer4, 3462, 242);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.MountedFoldersScreenKt$MountedFoldersScreen$2$2, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: MountedFoldersScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class C03082 implements Function3<RowScope, Composer, Integer, Unit> {
                    final /* synthetic */ Context $context;
                    final /* synthetic */ boolean $isAtCapacity;
                    final /* synthetic */ ManagedActivityResultLauncher<String[], Map<String, Boolean>> $legacyStorageLauncher;
                    final /* synthetic */ MutableState<Boolean> $showPickerIntro$delegate;

                    C03082(Context context, ManagedActivityResultLauncher<String[], Map<String, Boolean>> managedActivityResultLauncher, boolean z, MutableState<Boolean> mutableState) {
                        this.$context = context;
                        this.$legacyStorageLauncher = managedActivityResultLauncher;
                        this.$isAtCapacity = z;
                        this.$showPickerIntro$delegate = mutableState;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                        invoke(rowScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope OmegaAppBar, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(OmegaAppBar, "$this$OmegaAppBar");
                        ComposerKt.sourceInformation($composer, "C171@7827L1296,170@7781L1512:MountedFoldersScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(96780227, $changed, -1, "com.openminis.app.ui.settings.MountedFoldersScreen.<anonymous>.<anonymous> (MountedFoldersScreen.kt:170)");
                            }
                            $composer.startReplaceGroup(1241062094);
                            ComposerKt.sourceInformation($composer, "CC(remember):MountedFoldersScreen.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(this.$context) | $composer.changedInstance(this.$legacyStorageLauncher);
                            final Context context = this.$context;
                            final ManagedActivityResultLauncher managedActivityResultLauncher = this.$legacyStorageLauncher;
                            final MutableState mutableState = this.$showPickerIntro$delegate;
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$MountedFoldersScreen$2$2$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return MountedFoldersScreenKt.AnonymousClass2.C03082.invoke$lambda$1$lambda$0(context, managedActivityResultLauncher, mutableState);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            IconButtonKt.IconButton((Function0) it$iv, null, !this.$isAtCapacity, null, null, ComposableSingletons$MountedFoldersScreenKt.INSTANCE.m12018getLambda3$app_githubDebug(), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 26);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(Context $context, ManagedActivityResultLauncher $legacyStorageLauncher, MutableState $showPickerIntro$delegate) {
                        if (Build.VERSION.SDK_INT != 29 || $context.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                            MountedFoldersScreenKt.MountedFoldersScreen$lambda$12($showPickerIntro$delegate, true);
                        } else {
                            $legacyStorageLauncher.launch(new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"});
                        }
                        return Unit.INSTANCE;
                    }
                }
            }, $composer3, 54), null, null, null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(1341151285, true, new AnonymousClass3(context2, legacyStorageLauncher2, isAtCapacity, entries$delegate, scope, store, onMountClick, hasAllFilesAccess$delegate), $composer3, 54), $composer2, 805306416, 509);
            pickedUri = MountedFoldersScreen$lambda$2(pendingPickedUri$delegate2);
            $composer2.startReplaceGroup(-1109689579);
            ComposerKt.sourceInformation($composer2, "308@14641L27,309@14694L342,305@14521L526");
            if (pickedUri != null) {
                String strMountedFoldersScreen$lambda$8 = MountedFoldersScreen$lambda$5(pendingDefaultName$delegate);
                $composer2.startReplaceGroup(-1109685221);
                ComposerKt.sourceInformation($composer2, str2);
                it$iv4 = $composer2.rememberedValue();
                if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                    pendingPickedUri$delegate = pendingPickedUri$delegate2;
                    Object value$iv18 = new Function0() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MountedFoldersScreenKt.MountedFoldersScreen$lambda$26$lambda$25(pendingPickedUri$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv18);
                    it$iv4 = value$iv18;
                } else {
                    pendingPickedUri$delegate = pendingPickedUri$delegate2;
                }
                Function0 function3 = (Function0) it$iv4;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-1109683210);
                ComposerKt.sourceInformation($composer2, str2);
                invalid$iv2 = $composer2.changedInstance(scope) | $composer2.changedInstance(store) | $composer2.changedInstance(pickedUri) | $composer2.changedInstance(context);
                value$iv = $composer2.rememberedValue();
                if (invalid$iv2) {
                    context = context;
                    final MutableState mutableState6 = pendingPickedUri$delegate;
                    value$iv = new Function2() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MountedFoldersScreenKt.MountedFoldersScreen$lambda$28$lambda$27(scope, store, pickedUri, context, addError$delegate2, mutableState6, (String) obj, ((Boolean) obj2).booleanValue());
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                } else {
                    context = context;
                    final MutableState mutableState7 = pendingPickedUri$delegate;
                    value$iv = new Function2() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MountedFoldersScreenKt.MountedFoldersScreen$lambda$28$lambda$27(scope, store, pickedUri, context, addError$delegate2, mutableState7, (String) obj, ((Boolean) obj2).booleanValue());
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                }
                $composer2.endReplaceGroup();
                AddMountSheet(pickedUri, strMountedFoldersScreen$lambda$8, function3, (Function2) value$iv, $composer2, 384);
            }
            $composer2.endReplaceGroup();
            msg = MountedFoldersScreen$lambda$8(addError$delegate2);
            $composer2.startReplaceGroup(-1109671227);
            ComposerKt.sourceInformation($composer2, "*323@15134L19,324@15183L160,329@15364L13,322@15090L298");
            if (msg == null) {
                $composer2.startReplaceGroup(1778072498);
                ComposerKt.sourceInformation($composer2, str2);
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    addError$delegate = addError$delegate2;
                    Object value$iv19 = new Function0() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MountedFoldersScreenKt.MountedFoldersScreen$lambda$31$lambda$30$lambda$29(addError$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv19);
                    it$iv2 = value$iv19;
                } else {
                    addError$delegate = addError$delegate2;
                }
                $composer2.endReplaceGroup();
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv2, ComposableLambdaKt.rememberComposableLambda(1163956890, true, new MountedFoldersScreenKt$MountedFoldersScreen$6$2(addError$delegate), $composer2, 54), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1005861515, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$MountedFoldersScreen$6$3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) {
                        ComposerKt.sourceInformation($composer4, "C329@15366L9:MountedFoldersScreen.kt#jsbuih");
                        if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                            $composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1005861515, $changed2, -1, "com.openminis.app.ui.settings.MountedFoldersScreen.<anonymous>.<anonymous> (MountedFoldersScreen.kt:329)");
                        }
                        TextKt.m3225Text4IGK_g(msg, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1572918, 0, 16316);
                Unit unit7 = Unit.INSTANCE;
                Unit unit8 = Unit.INSTANCE;
            }
            $composer2.endReplaceGroup();
            if (MountedFoldersScreen$lambda$11(showPickerIntro$delegate2)) {
                $composer2.startReplaceGroup(-1109634565);
                ComposerKt.sourceInformation($composer2, str2);
                it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                    showPickerIntro$delegate = showPickerIntro$delegate2;
                    Object value$iv110 = new Function0() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MountedFoldersScreenKt.MountedFoldersScreen$lambda$33$lambda$32(showPickerIntro$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv110);
                    it$iv3 = value$iv110;
                } else {
                    showPickerIntro$delegate = showPickerIntro$delegate2;
                }
                $composer2.endReplaceGroup();
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv3, ComposableLambdaKt.rememberComposableLambda(1240730202, true, new AnonymousClass8(pickerLauncher, context, showPickerIntro$delegate), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(1739287004, true, new AnonymousClass9(showPickerIntro$delegate), $composer2, 54), null, ComposableSingletons$MountedFoldersScreenKt.INSTANCE.m12024getLambda9$app_githubDebug(), ComposableSingletons$MountedFoldersScreenKt.INSTANCE.m12012getLambda10$app_githubDebug(), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16276);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MountedFoldersScreenKt.MountedFoldersScreen$lambda$34(store, onBack, onMountClick, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<MountedFoldersStore.Entry> MountedFoldersScreen$lambda$0(State<? extends List<MountedFoldersStore.Entry>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    private static final Uri MountedFoldersScreen$lambda$2(MutableState<Uri> mutableState) {
        MutableState<Uri> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final String MountedFoldersScreen$lambda$5(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final String MountedFoldersScreen$lambda$8(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final boolean MountedFoldersScreen$lambda$11(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MountedFoldersScreen$lambda$12(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean MountedFoldersScreen$lambda$14(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void MountedFoldersScreen$lambda$15(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult MountedFoldersScreen$lambda$19$lambda$18(final LifecycleOwner $lifecycleOwner, final Context $context, final MutableState $hasAllFilesAccess$delegate, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final LifecycleEventObserver observer = new LifecycleEventObserver() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                MountedFoldersScreenKt.MountedFoldersScreen$lambda$19$lambda$18$lambda$16($context, $hasAllFilesAccess$delegate, lifecycleOwner, event);
            }
        };
        $lifecycleOwner.getLifecycle().addObserver(observer);
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$MountedFoldersScreen$lambda$19$lambda$18$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                $lifecycleOwner.getLifecycle().removeObserver(observer);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MountedFoldersScreen$lambda$19$lambda$18$lambda$16(Context $context, MutableState $hasAllFilesAccess$delegate, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_RESUME) {
            MountedFoldersScreen$lambda$15($hasAllFilesAccess$delegate, checkAllFilesAccess($context));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MountedFoldersScreen$lambda$22$lambda$21(Context $context, CoroutineScope $scope, MutableState $hasAllFilesAccess$delegate, MountedFoldersStore $store, Map grants) {
        Intrinsics.checkNotNullParameter(grants, "grants");
        Iterable $this$any$iv = grants.values();
        boolean z = false;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                boolean it = ((Boolean) element$iv).booleanValue();
                if (it) {
                    z = true;
                    break;
                }
            }
        }
        if (z) {
            MountedFoldersScreen$lambda$15($hasAllFilesAccess$delegate, checkAllFilesAccess($context));
            BuildersKt__Builders_commonKt.launch$default($scope, null, null, new MountedFoldersScreenKt$MountedFoldersScreen$legacyStorageLauncher$1$1$2($store, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MountedFoldersScreen$lambda$24$lambda$23(Context $context, MutableState $pendingPickedUri$delegate, MutableState $pendingDefaultName$delegate, Uri uri) {
        if (uri == null) {
            return Unit.INSTANCE;
        }
        if (!Intrinsics.areEqual(uri.getAuthority(), "com.android.externalstorage.documents")) {
            Toast.makeText($context, $context.getString(R.string.mount_only_on_device_supported), 1).show();
            return Unit.INSTANCE;
        }
        if (!SafMountHelper.INSTANCE.handlePickerResult($context, uri)) {
            return Unit.INSTANCE;
        }
        $pendingPickedUri$delegate.setValue(uri);
        $pendingDefaultName$delegate.setValue(defaultMountName(uri));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.MountedFoldersScreenKt$MountedFoldersScreen$3, reason: invalid class name */
    /* JADX INFO: compiled from: MountedFoldersScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ State<List<MountedFoldersStore.Entry>> $entries$delegate;
        final /* synthetic */ MutableState<Boolean> $hasAllFilesAccess$delegate;
        final /* synthetic */ boolean $isAtCapacity;
        final /* synthetic */ ManagedActivityResultLauncher<String[], Map<String, Boolean>> $legacyStorageLauncher;
        final /* synthetic */ Function1<String, Unit> $onMountClick;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ MountedFoldersStore $store;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(Context context, ManagedActivityResultLauncher<String[], Map<String, Boolean>> managedActivityResultLauncher, boolean z, State<? extends List<MountedFoldersStore.Entry>> state, CoroutineScope coroutineScope, MountedFoldersStore mountedFoldersStore, Function1<? super String, Unit> function1, MutableState<Boolean> mutableState) {
            this.$context = context;
            this.$legacyStorageLauncher = managedActivityResultLauncher;
            this.$isAtCapacity = z;
            this.$entries$delegate = state;
            this.$scope = coroutineScope;
            this.$store = mountedFoldersStore;
            this.$onMountClick = function1;
            this.$hasAllFilesAccess$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(PaddingValues paddingValues, Composer composer, Integer num) {
            invoke(paddingValues, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(PaddingValues padding, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(padding, "padding");
            ComposerKt.sourceInformation($composer, "C200@9365L5074:MountedFoldersScreen.kt#jsbuih");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(padding) ? 4 : 2;
            }
            if (($dirty & 19) == 18 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1341151285, $dirty, -1, "com.openminis.app.ui.settings.MountedFoldersScreen.<anonymous> (MountedFoldersScreen.kt:200)");
            }
            Modifier modifier$iv = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding);
            final Context context = this.$context;
            final ManagedActivityResultLauncher<String[], Map<String, Boolean>> managedActivityResultLauncher = this.$legacyStorageLauncher;
            final boolean z = this.$isAtCapacity;
            final State<List<MountedFoldersStore.Entry>> state = this.$entries$delegate;
            final CoroutineScope coroutineScope = this.$scope;
            final MountedFoldersStore mountedFoldersStore = this.$store;
            final Function1<String, Unit> function1 = this.$onMountClick;
            MutableState<Boolean> mutableState = this.$hasAllFilesAccess$delegate;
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
                $composer.createNode(constructor);
            } else {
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
            int $changed2 = ((0 >> 6) & 112) | 6;
            final ColumnScope $this$invoke_u24lambda_u2410 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -180013313, "C205@9495L12:MountedFoldersScreen.kt#jsbuih");
            MountedFoldersScreenKt.InfoBanner($composer, 0);
            $composer.startReplaceGroup(1241116867);
            ComposerKt.sourceInformation($composer, "208@9594L1773,208@9563L1805");
            if (!MountedFoldersScreenKt.MountedFoldersScreen$lambda$14(mutableState)) {
                $composer.startReplaceGroup(1241119115);
                ComposerKt.sourceInformation($composer, "CC(remember):MountedFoldersScreen.kt#9igjgp");
                boolean invalid$iv = (((($changed2 & 14) ^ 6) > 4 && $composer.changed($this$invoke_u24lambda_u2410)) || ($changed2 & 6) == 4) | $composer.changedInstance(context) | $composer.changedInstance(managedActivityResultLauncher);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$MountedFoldersScreen$3$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MountedFoldersScreenKt.AnonymousClass3.invoke$lambda$10$lambda$4$lambda$3($this$invoke_u24lambda_u2410, managedActivityResultLauncher, context);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                MountedFoldersScreenKt.AllFilesAccessBanner((Function0) it$iv, $composer, 0);
            }
            $composer.endReplaceGroup();
            if (MountedFoldersScreenKt.MountedFoldersScreen$lambda$0(state).isEmpty()) {
                $composer.startReplaceGroup(-178256296);
                ComposerKt.sourceInformation($composer, "244@11437L12");
                MountedFoldersScreenKt.EmptyState($composer, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-178116300);
                ComposerKt.sourceInformation($composer, "246@11487L59,250@11718L2697,247@11563L2852");
                MountedFoldersScreenKt.ListHeader(MountedFoldersScreenKt.MountedFoldersScreen$lambda$0(state).size(), z, $composer, 0);
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
                $composer.startReplaceGroup(1241188007);
                ComposerKt.sourceInformation($composer, "CC(remember):MountedFoldersScreen.kt#9igjgp");
                boolean invalid$iv2 = $composer.changed(state) | $composer.changedInstance(coroutineScope) | $composer.changedInstance(mountedFoldersStore) | $composer.changed(function1) | $composer.changed(z);
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$MountedFoldersScreen$3$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MountedFoldersScreenKt.AnonymousClass3.invoke$lambda$10$lambda$9$lambda$8(z, state, coroutineScope, mountedFoldersStore, function1, (LazyListScope) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer.endReplaceGroup();
                LazyDslKt.LazyColumn(modifierFillMaxSize$default, null, null, false, horizontalOrVerticalM694spacedBy0680j_4, null, null, false, null, (Function1) it$iv2, $composer, 24582, 494);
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
        public static final Unit invoke$lambda$10$lambda$4$lambda$3(ColumnScope $this_Column, ManagedActivityResultLauncher $legacyStorageLauncher, Context $context) {
            Object objM13175constructorimpl;
            if (Build.VERSION.SDK_INT >= 30) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    $context.startActivity(new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION", Uri.parse("package:" + $context.getPackageName())));
                    objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        $context.startActivity(new Intent(LinkPolicy.APP_DETAILS, Uri.parse("package:" + $context.getPackageName())));
                        Result.m13175constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th2));
                    }
                }
            } else if (Build.VERSION.SDK_INT == 29) {
                $legacyStorageLauncher.launch(new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"});
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$9$lambda$8(boolean $isAtCapacity, State $entries$delegate, final CoroutineScope $scope, final MountedFoldersStore $store, final Function1 $onMountClick, LazyListScope LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            final List items$iv = MountedFoldersScreenKt.MountedFoldersScreen$lambda$0($entries$delegate);
            final Function1 key$iv = new Function1() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$MountedFoldersScreen$3$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MountedFoldersScreenKt.AnonymousClass3.invoke$lambda$10$lambda$9$lambda$8$lambda$5((MountedFoldersStore.Entry) obj);
                }
            };
            final Function1 contentType$iv = new Function1() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$MountedFoldersScreen$3$invoke$lambda$10$lambda$9$lambda$8$$inlined$items$default$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return invoke((MountedFoldersStore.Entry) p1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Void invoke(MountedFoldersStore.Entry entry) {
                    return null;
                }
            };
            LazyColumn.items(items$iv.size(), new Function1<Integer, Object>() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$MountedFoldersScreen$3$invoke$lambda$10$lambda$9$lambda$8$$inlined$items$default$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int index) {
                    return key$iv.invoke(items$iv.get(index));
                }
            }, new Function1<Integer, Object>() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$MountedFoldersScreen$3$invoke$lambda$10$lambda$9$lambda$8$$inlined$items$default$3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int index) {
                    return contentType$iv.invoke(items$iv.get(index));
                }
            }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$MountedFoldersScreen$3$invoke$lambda$10$lambda$9$lambda$8$$inlined$items$default$4
                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                    invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                    ComposerKt.sourceInformation($composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                    int $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed($this$items) ? 4 : 2;
                    }
                    if (($changed & 48) == 0) {
                        $dirty |= $composer.changed(it) ? 32 : 16;
                    }
                    if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                        $composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(802480018, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                    }
                    int i = $dirty & 14;
                    final MountedFoldersStore.Entry entry = (MountedFoldersStore.Entry) items$iv.get(it);
                    $composer.startReplaceGroup(1594928141);
                    ComposerKt.sourceInformation($composer, "C*252@11826L32,253@11925L227,253@11883L269,278@13380L470,258@12177L1673:MountedFoldersScreen.kt#jsbuih");
                    SwipeToDismissBoxState dismissState = SwipeToDismissBoxKt.rememberSwipeToDismissBoxState(null, null, null, $composer, 0, 7);
                    SwipeToDismissBoxValue currentValue = dismissState.getCurrentValue();
                    $composer.startReplaceGroup(-779832738);
                    ComposerKt.sourceInformation($composer, "CC(remember):MountedFoldersScreen.kt#9igjgp");
                    boolean invalid$iv = $composer.changedInstance(dismissState) | $composer.changedInstance($scope) | $composer.changedInstance($store) | $composer.changedInstance(entry);
                    Object value$iv = $composer.rememberedValue();
                    if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv = new MountedFoldersScreenKt$MountedFoldersScreen$3$1$2$1$2$1$1(dismissState, $scope, $store, entry, null);
                        $composer.updateRememberedValue(value$iv);
                    }
                    $composer.endReplaceGroup();
                    EffectsKt.LaunchedEffect(currentValue, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv, $composer, 0);
                    Modifier modifierM837paddingVpY3zN4$default = PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(16), 0.0f, 2, null);
                    Function3<RowScope, Composer, Integer, Unit> function3M12019getLambda4$app_githubDebug = ComposableSingletons$MountedFoldersScreenKt.INSTANCE.m12019getLambda4$app_githubDebug();
                    final Function1 function1 = $onMountClick;
                    SwipeToDismissBoxKt.SwipeToDismissBox(dismissState, function3M12019getLambda4$app_githubDebug, modifierM837paddingVpY3zN4$default, false, false, false, ComposableLambdaKt.rememberComposableLambda(1618715364, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$MountedFoldersScreen$3$1$2$1$2$2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                            invoke(rowScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope SwipeToDismissBox, Composer $composer2, int $changed2) {
                            Intrinsics.checkNotNullParameter(SwipeToDismissBox, "$this$SwipeToDismissBox");
                            ComposerKt.sourceInformation($composer2, "C280@13473L11,283@13699L125,279@13410L414:MountedFoldersScreen.kt#jsbuih");
                            if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1618715364, $changed2, -1, "com.openminis.app.ui.settings.MountedFoldersScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MountedFoldersScreen.kt:279)");
                                }
                                long surfaceContainerLow = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceContainerLow();
                                RoundedCornerShape roundedCornerShapeM1200RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM());
                                final MountedFoldersStore.Entry entry2 = entry;
                                final Function1<String, Unit> function2 = function1;
                                SurfaceKt.m3075SurfaceT9BRK9s(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), roundedCornerShapeM1200RoundedCornerShape0680j_4, surfaceContainerLow, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-624157185, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$MountedFoldersScreen$3$1$2$1$2$2.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                        invoke(composer, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer $composer3, int $changed3) {
                                        ComposerKt.sourceInformation($composer3, "C284@13767L26,284@13733L61:MountedFoldersScreen.kt#jsbuih");
                                        if (($changed3 & 3) == 2 && $composer3.getSkipping()) {
                                            $composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-624157185, $changed3, -1, "com.openminis.app.ui.settings.MountedFoldersScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MountedFoldersScreen.kt:284)");
                                        }
                                        MountedFoldersStore.Entry entry3 = entry2;
                                        $composer3.startReplaceGroup(-1088818093);
                                        ComposerKt.sourceInformation($composer3, "CC(remember):MountedFoldersScreen.kt#9igjgp");
                                        boolean invalid$iv2 = $composer3.changed(function2) | $composer3.changedInstance(entry2);
                                        final Function1<String, Unit> function3 = function2;
                                        final MountedFoldersStore.Entry entry4 = entry2;
                                        Object it$iv = $composer3.rememberedValue();
                                        if (invalid$iv2 || it$iv == Composer.INSTANCE.getEmpty()) {
                                            Object value$iv2 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$MountedFoldersScreen$3$1$2$1$2$2$1$1$1
                                                @Override // kotlin.jvm.functions.Function0
                                                public /* bridge */ /* synthetic */ Unit invoke() {
                                                    invoke2();
                                                    return Unit.INSTANCE;
                                                }

                                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                                public final void invoke2() {
                                                    function3.invoke(entry4.getId());
                                                }
                                            };
                                            $composer3.updateRememberedValue(value$iv2);
                                            it$iv = value$iv2;
                                        }
                                        $composer3.endReplaceGroup();
                                        MountedFoldersScreenKt.MountRow(entry3, (Function0) it$iv, $composer3, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, $composer2, 54), $composer2, 12582918, 120);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer2.skipToGroupEnd();
                        }
                    }, $composer, 54), $composer, SwipeToDismissBoxState.$stable | 1576368, 48);
                    $composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
            if ($isAtCapacity) {
                LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$MountedFoldersScreenKt.INSTANCE.m12020getLambda5$app_githubDebug(), 3, null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object invoke$lambda$10$lambda$9$lambda$8$lambda$5(MountedFoldersStore.Entry it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getId();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MountedFoldersScreen$lambda$26$lambda$25(MutableState $pendingPickedUri$delegate) {
        $pendingPickedUri$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MountedFoldersScreen$lambda$28$lambda$27(CoroutineScope $scope, MountedFoldersStore $store, Uri $pickedUri, Context $context, MutableState $addError$delegate, MutableState $pendingPickedUri$delegate, String name, boolean allowWrite) {
        Intrinsics.checkNotNullParameter(name, "name");
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new MountedFoldersScreenKt$MountedFoldersScreen$5$1$1($store, $pickedUri, name, allowWrite, $context, $addError$delegate, $pendingPickedUri$delegate, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MountedFoldersScreen$lambda$31$lambda$30$lambda$29(MutableState $addError$delegate) {
        $addError$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MountedFoldersScreen$lambda$33$lambda$32(MutableState $showPickerIntro$delegate) {
        MountedFoldersScreen$lambda$12($showPickerIntro$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.MountedFoldersScreenKt$MountedFoldersScreen$8, reason: invalid class name */
    /* JADX INFO: compiled from: MountedFoldersScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass8 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ ManagedActivityResultLauncher<Uri, Uri> $pickerLauncher;
        final /* synthetic */ MutableState<Boolean> $showPickerIntro$delegate;

        AnonymousClass8(ManagedActivityResultLauncher<Uri, Uri> managedActivityResultLauncher, Context context, MutableState<Boolean> mutableState) {
            this.$pickerLauncher = managedActivityResultLauncher;
            this.$context = context;
            this.$showPickerIntro$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C350@16488L851,350@16462L977:MountedFoldersScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1240730202, $changed, -1, "com.openminis.app.ui.settings.MountedFoldersScreen.<anonymous> (MountedFoldersScreen.kt:350)");
            }
            $composer.startReplaceGroup(1778116658);
            ComposerKt.sourceInformation($composer, "CC(remember):MountedFoldersScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$pickerLauncher) | $composer.changedInstance(this.$context);
            final ManagedActivityResultLauncher<Uri, Uri> managedActivityResultLauncher = this.$pickerLauncher;
            final Context context = this.$context;
            final MutableState<Boolean> mutableState = this.$showPickerIntro$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$MountedFoldersScreen$8$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MountedFoldersScreenKt.AnonymousClass8.invoke$lambda$1$lambda$0(managedActivityResultLauncher, context, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$MountedFoldersScreenKt.INSTANCE.m12022getLambda7$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(ManagedActivityResultLauncher $pickerLauncher, Context $context, MutableState $showPickerIntro$delegate) {
            MountedFoldersScreenKt.MountedFoldersScreen$lambda$12($showPickerIntro$delegate, false);
            SafePickerLaunchKt.safeLaunchPicker($pickerLauncher, MountedFoldersScreenKt.initialPickerUri(), $context, "MountedFolders", R.string.mount_picker_unavailable);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.MountedFoldersScreenKt$MountedFoldersScreen$9, reason: invalid class name */
    /* JADX INFO: compiled from: MountedFoldersScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass9 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $showPickerIntro$delegate;

        AnonymousClass9(MutableState<Boolean> mutableState) {
            this.$showPickerIntro$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $showPickerIntro$delegate) {
            MountedFoldersScreenKt.MountedFoldersScreen$lambda$12($showPickerIntro$delegate, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C370@17527L27,370@17501L132:MountedFoldersScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1739287004, $changed, -1, "com.openminis.app.ui.settings.MountedFoldersScreen.<anonymous> (MountedFoldersScreen.kt:370)");
            }
            $composer.startReplaceGroup(1778149082);
            ComposerKt.sourceInformation($composer, "CC(remember):MountedFoldersScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$showPickerIntro$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$MountedFoldersScreen$9$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MountedFoldersScreenKt.AnonymousClass9.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$MountedFoldersScreenKt.INSTANCE.m12023getLambda8$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Uri initialPickerUri() {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(DocumentsContract.buildDocumentUri("com.android.externalstorage.documents", "primary:Documents"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        return (Uri) objM13175constructorimpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void InfoBanner(Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1558967432);
        ComposerKt.sourceInformation($composer2, "C(InfoBanner)408@19007L11,407@18968L537:MountedFoldersScreen.kt#jsbuih");
        if ($changed != 0 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1558967432, $changed, -1, "com.openminis.app.ui.settings.InfoBanner (MountedFoldersScreen.kt:406)");
            }
            SurfaceKt.m3075SurfaceT9BRK9s(ClipKt.clip(PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(12)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM())), null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceContainerLow(), 0L, 0.0f, 0.0f, null, ComposableSingletons$MountedFoldersScreenKt.INSTANCE.m12013getLambda11$app_githubDebug(), $composer2, 12582912, 122);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MountedFoldersScreenKt.InfoBanner$lambda$36($changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AllFilesAccessBanner(final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(35345372);
        ComposerKt.sourceInformation($composer3, "C(AllFilesAccessBanner)426@19620L11,425@19581L984:MountedFoldersScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(35345372, $dirty2, -1, "com.openminis.app.ui.settings.AllFilesAccessBanner (MountedFoldersScreen.kt:424)");
            }
            $composer2 = $composer3;
            SurfaceKt.m3075SurfaceT9BRK9s(ClickableKt.m300clickableoSLSa3U(ClipKt.clip(PaddingKt.m839paddingqDBjuR0$default(PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(12), 7, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM())), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0), null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getErrorContainer(), 0L, 0.0f, 0.0f, null, ComposableSingletons$MountedFoldersScreenKt.INSTANCE.m12014getLambda12$app_githubDebug(), $composer2, 12582912, 122);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MountedFoldersScreenKt.AllFilesAccessBanner$lambda$37(function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean checkAllFilesAccess(Context context) {
        if (Build.VERSION.SDK_INT >= 30) {
            return Environment.isExternalStorageManager();
        }
        return Build.VERSION.SDK_INT != 29 || context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EmptyState(Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-522688530);
        ComposerKt.sourceInformation($composer2, "C(EmptyState)477@21846L890:MountedFoldersScreen.kt#jsbuih");
        if ($changed != 0 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-522688530, $changed, -1, "com.openminis.app.ui.settings.EmptyState (MountedFoldersScreen.kt:476)");
            }
            Modifier modifier$iv$iv = PaddingKt.m835padding3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(32));
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(center, centerHorizontally, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            int $changed$iv$iv = (438 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(constructor);
            } else {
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
            int i2 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1516428863, "C487@22197L11,484@22064L217,490@22290L30,492@22354L50,493@22440L10,491@22329L144,495@22482L29,497@22545L53,498@22634L10,499@22691L11,496@22520L210:MountedFoldersScreen.kt#jsbuih");
            IconKt.m2682Iconww6aTOc(FolderSharedKt.getFolderShared(Icons.Outlined.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(48)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), $composer2, 432, 0);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer2, 6);
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.mount_folders_empty_title, $composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getTitleMedium(), $composer2, 0, 0, 65534);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer2, 6);
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.mount_folders_empty_subtitle, $composer2, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, 0, 0, 65530);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MountedFoldersScreenKt.EmptyState$lambda$39($changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ListHeader(final int count, final boolean atCapacity, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        Composer $composer2 = $composer.startRestartGroup(-711643788);
        ComposerKt.sourceInformation($composer2, "C(ListHeader)P(1)506@22814L812:MountedFoldersScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(count) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(atCapacity) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-711643788, $dirty, -1, "com.openminis.app.ui.settings.ListHeader (MountedFoldersScreen.kt:505)");
            }
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(20), Dp.m7946constructorimpl(8));
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv = (390 << 3) & 112;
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
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i2 = ((390 >> 6) & 112) | 6;
            RowScope $this$ListHeader_u24lambda_u2440 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -1963949620, "C513@23031L44,513@23076L21,514@23133L10,515@23190L11,512@23006L267,518@23282L27,521@23423L10,519@23318L302:MountedFoldersScreen.kt#jsbuih");
            TextKt.m3225Text4IGK_g(LocaleAwareCaseKt.uppercaseForDisplay(StringResources_androidKt.stringResource(R.string.mount_folders_title, $composer2, 0), $composer2, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), $composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
            SpacerKt.Spacer(RowScope.weight$default($this$ListHeader_u24lambda_u2440, Modifier.INSTANCE, 1.0f, false, 2, null), $composer2, 0);
            String str = count + " / 10";
            TextStyle labelSmall = MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall();
            $composer2.startReplaceGroup(629397649);
            ComposerKt.sourceInformation($composer2, "522@23534L11");
            long jM9419getWarn0d7_KjU = atCapacity ? OmegaTokens.INSTANCE.m9419getWarn0d7_KjU() : MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant();
            $composer2.endReplaceGroup();
            TextKt.m3225Text4IGK_g(str, (Modifier) null, jM9419getWarn0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall, $composer2, 0, 0, 65466);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MountedFoldersScreenKt.ListHeader$lambda$41(count, atCapacity, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MountRow(final MountedFoldersStore.Entry entry, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function1;
        Function0<ComposeUiNode> function2;
        Composer $composer2;
        Function0<ComposeUiNode> function3;
        Composer $composer3 = $composer.startRestartGroup(-1268356771);
        ComposerKt.sourceInformation($composer3, "C(MountRow)533@23735L1994:MountedFoldersScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(entry) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1268356771, $dirty2, -1, "com.openminis.app.ui.settings.MountRow (MountedFoldersScreen.kt:532)");
            }
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(12));
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function1 = constructor;
                $composer3.createNode(function1);
            } else {
                function1 = constructor;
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
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i2 = ((384 >> 6) & 112) | 6;
            RowScope $this$MountRow_u24lambda_u2445 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1695770755, "C540@23970L203,546@24182L29,547@24220L1503:MountedFoldersScreen.kt#jsbuih");
            IconKt.m2682Iconww6aTOc(FolderKt.getFolder(Icons.Outlined.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(28)), OmegaTokens.INSTANCE.m9409getAccent0d7_KjU(), $composer3, 432, 0);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer3, 6);
            Modifier modifier$iv2 = RowScope.weight$default($this$MountRow_u24lambda_u2445, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv2 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function2 = constructor2;
                $composer3.createNode(function2);
            } else {
                function2 = constructor2;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
            $composer2 = $composer3;
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i4 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 2057627933, "C548@24273L504,562@24892L10,564@25003L11,560@24790L336,574@25538L10,575@25599L11,572@25458L255:MountedFoldersScreen.kt#jsbuih");
            Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv$iv = Modifier.INSTANCE;
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv3 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function3 = constructor3;
                $composer3.createNode(function3);
            } else {
                function3 = constructor3;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i6 = ((384 >> 6) & 112) | 6;
            RowScope $this$MountRow_u24lambda_u2445_u24lambda_u2444_u24lambda_u2442 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 884999098, "C551@24430L10,549@24343L332,557@24692L28,558@24737L26:MountedFoldersScreen.kt#jsbuih");
            TextKt.m3225Text4IGK_g(entry.getName(), $this$MountRow_u24lambda_u2445_u24lambda_u2444_u24lambda_u2442.weight(Modifier.INSTANCE, 1.0f, false), 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 3120, 55260);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
            AccessBadge(entry, $composer3, $dirty2 & 14);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            TextKt.m3225Text4IGK_g("/var/minis/mounts/" + entry.getName(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 3120, 55226);
            $composer3.startReplaceGroup(-487779999);
            ComposerKt.sourceInformation($composer3, "*571@25396L47");
            String sourceDisplayName = entry.getSourceDisplayName();
            if (sourceDisplayName.length() == 0) {
                sourceDisplayName = StringResources_androidKt.stringResource(R.string.mount_path_unavailable, $composer3, 0);
            }
            String source = sourceDisplayName;
            $composer3.endReplaceGroup();
            TextKt.m3225Text4IGK_g("← " + source, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutline(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelSmall(), $composer3, 0, 3120, 55290);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MountedFoldersScreenKt.MountRow$lambda$46(entry, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void AccessBadge(final MountedFoldersStore.Entry entry, Composer $composer, final int $changed) {
        Pair pair;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(1425297683);
        ComposerKt.sourceInformation($composer3, "C(AccessBadge)599@26485L236,595@26355L366:MountedFoldersScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(entry) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1425297683, $dirty2, -1, "com.openminis.app.ui.settings.AccessBadge (MountedFoldersScreen.kt:589)");
            }
            if (!entry.isWritable()) {
                $composer3.startReplaceGroup(1187155273);
                ComposerKt.sourceInformation($composer3, "591@26057L45");
                pair = TuplesKt.to(StringResources_androidKt.stringResource(R.string.mount_badge_readonly, $composer3, 0), Color.m5193boximpl(OmegaTokens.INSTANCE.m9419getWarn0d7_KjU()));
                $composer3.endReplaceGroup();
            } else if (entry.getUserAllowWrite()) {
                $composer3.startReplaceGroup(1187162113);
                ComposerKt.sourceInformation($composer3, "593@26271L39");
                pair = TuplesKt.to(StringResources_androidKt.stringResource(R.string.mount_badge_rw, $composer3, 0), Color.m5193boximpl(OmegaTokens.INSTANCE.m9415getOk0d7_KjU()));
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(1187158954);
                ComposerKt.sourceInformation($composer3, "592@26172L43");
                pair = TuplesKt.to(StringResources_androidKt.stringResource(R.string.mount_badge_locked, $composer3, 0), Color.m5193boximpl(OmegaTokens.INSTANCE.m9410getAccent20d7_KjU()));
                $composer3.endReplaceGroup();
            }
            final String text = (String) pair.component1();
            long color = ((Color) pair.component2()).m5213unboximpl();
            $composer2 = $composer3;
            SurfaceKt.m3075SurfaceT9BRK9s(null, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8)), Color.m5201copywmQWz5c(color, (14 & 1) != 0 ? Color.m5205getAlphaimpl(color) : 0.12f, (14 & 2) != 0 ? Color.m5209getRedimpl(color) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(color) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(color) : 0.0f), color, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(269228590, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt.AccessBadge.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C602@26560L10,600@26495L220:MountedFoldersScreen.kt#jsbuih");
                    if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(269228590, $changed2, -1, "com.openminis.app.ui.settings.AccessBadge.<anonymous> (MountedFoldersScreen.kt:600)");
                    }
                    TextStyle labelSmall = MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall();
                    TextKt.m3225Text4IGK_g(text, PaddingKt.m836paddingVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(6), Dp.m7946constructorimpl(2)), 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall, $composer4, 196656, 0, 65500);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), $composer3, 12582912, 113);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MountedFoldersScreenKt.AccessBadge$lambda$47(entry, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void AddMountSheet(final Uri sourceUri, final String initialName, final Function0<Unit> function0, final Function2<? super String, ? super Boolean, Unit> function2, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(986449618);
        ComposerKt.sourceInformation($composer2, "C(AddMountSheet)P(3!1,2)617@26961L59,618@27037L40,619@27100L33,624@27234L3154,621@27139L3249:MountedFoldersScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(sourceUri) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(initialName) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 2048 : 1024;
        }
        if (($dirty & 1171) != 1170 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(986449618, $dirty, -1, "com.openminis.app.ui.settings.AddMountSheet (MountedFoldersScreen.kt:616)");
            }
            SheetState sheetState = ModalBottomSheetKt.rememberModalBottomSheetState(true, null, $composer2, 6, 2);
            $composer2.startReplaceGroup(-848640248);
            ComposerKt.sourceInformation($composer2, "CC(remember):MountedFoldersScreen.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(initialName, null, 2, null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState name$delegate = (MutableState) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-848638239);
            ComposerKt.sourceInformation($composer2, "CC(remember):MountedFoldersScreen.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState allowWrite$delegate = (MutableState) it$iv2;
            $composer2.endReplaceGroup();
            ModalBottomSheetKt.m2774ModalBottomSheetdYc4hso(function0, null, sheetState, 0.0f, null, 0L, 0L, 0.0f, 0L, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1277645739, true, new C19521(sourceUri, name$delegate, allowWrite$delegate, function0, function2), $composer2, 54), $composer2, ($dirty >> 6) & 14, 384, 4090);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MountedFoldersScreenKt.AddMountSheet$lambda$54(sourceUri, initialName, function0, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AddMountSheet$lambda$49(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AddMountSheet$lambda$50(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AddMountSheet$lambda$52(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AddMountSheet$lambda$53(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.MountedFoldersScreenKt$AddMountSheet$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MountedFoldersScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C19521 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $allowWrite$delegate;
        final /* synthetic */ MutableState<String> $name$delegate;
        final /* synthetic */ Function2<String, Boolean, Unit> $onConfirm;
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ Uri $sourceUri;

        /* JADX WARN: Multi-variable type inference failed */
        C19521(Uri uri, MutableState<String> mutableState, MutableState<Boolean> mutableState2, Function0<Unit> function0, Function2<? super String, ? super Boolean, Unit> function2) {
            this.$sourceUri = uri;
            this.$name$delegate = mutableState;
            this.$allowWrite$delegate = mutableState2;
            this.$onDismiss = function0;
            this.$onConfirm = function2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope ModalBottomSheet, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            final MutableState<String> mutableState;
            Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
            ComposerKt.sourceInformation($composer, "C625@27244L3138:MountedFoldersScreen.kt#jsbuih");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1277645739, $changed, -1, "com.openminis.app.ui.settings.AddMountSheet.<anonymous> (MountedFoldersScreen.kt:625)");
                }
                Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(20), Dp.m7946constructorimpl(8));
                Uri uri = this.$sourceUri;
                final MutableState<String> mutableState2 = this.$name$delegate;
                final MutableState<Boolean> mutableState3 = this.$allowWrite$delegate;
                Function0<Unit> function2 = this.$onDismiss;
                final Function2<String, Boolean, Unit> function3 = this.$onConfirm;
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv = (6 << 3) & 112;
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
                    $composer.createNode(constructor);
                } else {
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
                int i2 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 671480108, "C631@27432L47,632@27519L10,630@27403L202,635@27618L30,638@27691L46,639@27777L10,640@27839L11,637@27662L220,642@27895L29,645@28047L10,643@27937L196,649@28147L30,651@28219L45,652@28304L10,653@28366L11,650@28190L219,655@28422L29,658@28543L13,656@28464L142,661@28619L29,663@28690L44,664@28774L10,665@28835L11,662@28661L217,668@28892L30,669@28935L754,685@29703L30,686@29746L583,701@30342L30:MountedFoldersScreen.kt#jsbuih");
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.mount_add_dialog_title, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleLarge(), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65502);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer, 6);
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.mount_add_source_path, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), $composer, 0, 0, 65530);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer, 6);
                TextKt.m3225Text4IGK_g(SafMountHelper.INSTANCE.treeDisplayPath(uri), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65470);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer, 6);
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.mount_add_name_label, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), $composer, 0, 0, 65530);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer, 6);
                String strAddMountSheet$lambda$49 = MountedFoldersScreenKt.AddMountSheet$lambda$49(mutableState2);
                $composer.startReplaceGroup(-1640873813);
                ComposerKt.sourceInformation($composer, "CC(remember):MountedFoldersScreen.kt#9igjgp");
                Object value$iv = $composer.rememberedValue();
                if (value$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function1() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$AddMountSheet$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MountedFoldersScreenKt.C19521.invoke$lambda$9$lambda$1$lambda$0(mutableState2, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                }
                $composer.endReplaceGroup();
                DialogTextFieldKt.DialogTextField(strAddMountSheet$lambda$49, (Function1) value$iv, null, null, false, true, false, false, 0, null, null, null, null, null, null, $composer, 196656, 0, 32732);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer, 6);
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.mount_add_name_hint, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 0, 0, 65530);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer, 6);
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv2 = Modifier.INSTANCE;
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv2 = (384 << 3) & 112;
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
                    function0 = constructor2;
                    $composer.createNode(function0);
                } else {
                    function0 = constructor2;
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
                int i4 = ((384 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u249_u24lambda_u245 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -957371032, "C670@29005L532,681@29554L29,682@29655L19,682@29600L75:MountedFoldersScreen.kt#jsbuih");
                Modifier modifier$iv3 = RowScope.weight$default($this$invoke_u24lambda_u249_u24lambda_u245, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv3 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function1 = constructor3;
                    $composer.createNode(function1);
                } else {
                    function1 = constructor3;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int i6 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -43204382, "C672@29103L47,673@29198L10,671@29066L175,676@29299L52,677@29399L10,678@29468L11,675@29262L257:MountedFoldersScreen.kt#jsbuih");
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.mount_add_allow_writes, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyLarge(), $composer, 0, 0, 65534);
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.mount_add_allow_writes_desc, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer, 6);
                boolean zAddMountSheet$lambda$52 = MountedFoldersScreenKt.AddMountSheet$lambda$52(mutableState3);
                $composer.startReplaceGroup(-446504784);
                ComposerKt.sourceInformation($composer, "CC(remember):MountedFoldersScreen.kt#9igjgp");
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$AddMountSheet$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MountedFoldersScreenKt.C19521.invoke$lambda$9$lambda$5$lambda$4$lambda$3(mutableState3, ((Boolean) obj).booleanValue());
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                    it$iv = value$iv2;
                }
                $composer.endReplaceGroup();
                SettingsComponentsKt.SettingsSwitch(zAddMountSheet$lambda$52, (Function1) it$iv, null, false, null, $composer, 48, 28);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), $composer, 6);
                Modifier modifier$iv4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getEnd();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                int $changed$iv$iv4 = (54 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer, modifier$iv4);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    $composer.createNode(constructor4);
                } else {
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i8 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -956498785, "C690@29892L114,693@30023L28,695@30115L38,694@30068L247:MountedFoldersScreen.kt#jsbuih");
                MinisButtonKt.MinisTextButton(function2, null, false, null, null, null, null, null, null, ComposableSingletons$MountedFoldersScreenKt.INSTANCE.m12015getLambda13$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer, 6);
                $composer.startReplaceGroup(-446490045);
                ComposerKt.sourceInformation($composer, "CC(remember):MountedFoldersScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changed(function3);
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    mutableState = mutableState2;
                    Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.MountedFoldersScreenKt$AddMountSheet$1$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MountedFoldersScreenKt.C19521.invoke$lambda$9$lambda$8$lambda$7$lambda$6(function3, mutableState, mutableState3);
                        }
                    };
                    $composer.updateRememberedValue(value$iv3);
                    it$iv2 = value$iv3;
                } else {
                    mutableState = mutableState2;
                }
                $composer.endReplaceGroup();
                MinisButtonKt.MinisTextButton((Function0) it$iv2, null, MountedFoldersScreenKt.isValidMountName(MountedFoldersScreenKt.AddMountSheet$lambda$49(mutableState)), null, null, null, null, null, null, ComposableSingletons$MountedFoldersScreenKt.INSTANCE.m12016getLambda14$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 506);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), $composer, 6);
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
        public static final Unit invoke$lambda$9$lambda$1$lambda$0(MutableState $name$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            MountedFoldersScreenKt.AddMountSheet$lambda$50($name$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$5$lambda$4$lambda$3(MutableState $allowWrite$delegate, boolean it) {
            MountedFoldersScreenKt.AddMountSheet$lambda$53($allowWrite$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$8$lambda$7$lambda$6(Function2 $onConfirm, MutableState $name$delegate, MutableState $allowWrite$delegate) {
            $onConfirm.invoke(StringsKt.trim((CharSequence) MountedFoldersScreenKt.AddMountSheet$lambda$49($name$delegate)).toString(), Boolean.valueOf(MountedFoldersScreenKt.AddMountSheet$lambda$52($allowWrite$delegate)));
            return Unit.INSTANCE;
        }
    }

    public static final boolean isValidMountName(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String trimmed = StringsKt.trim((CharSequence) raw).toString();
        return ((trimmed.length() == 0) || Intrinsics.areEqual(trimmed, ".") || Intrinsics.areEqual(trimmed, "..") || StringsKt.contains$default((CharSequence) trimmed, IOUtils.DIR_SEPARATOR_UNIX, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) trimmed, ' ', false, 2, (Object) null)) ? false : true;
    }

    public static final String defaultMountName(Uri uri) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(DocumentsContract.getTreeDocumentId(uri));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        String docId = (String) objM13175constructorimpl;
        if (docId == null) {
            docId = "";
        }
        String rel = StringsKt.substringAfter(docId, AbstractJsonLexerKt.COLON, docId);
        Iterable $this$filter$iv = StringsKt.split$default((CharSequence) rel, new char[]{IOUtils.DIR_SEPARATOR_UNIX}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (it.length() > 0) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List segments = (List) destination$iv$iv;
        if (segments.isEmpty()) {
            return WebAppShortcutRepository.SCOPE_MOUNT;
        }
        int androidIdx = segments.indexOf("Android");
        if (androidIdx >= 0 && androidIdx + 2 < segments.size() && Intrinsics.areEqual(segments.get(androidIdx + 1), "data")) {
            return sanitize((String) segments.get(androidIdx + 2));
        }
        return sanitize((String) CollectionsKt.last(segments));
    }

    private static final String sanitize(String raw) {
        String cleaned = StringsKt.replace$default(StringsKt.replace$default(StringsKt.trim((CharSequence) raw).toString(), IOUtils.DIR_SEPARATOR_UNIX, Soundex.SILENT_MARKER, false, 4, (Object) null), ' ', '_', false, 4, (Object) null);
        String str = cleaned;
        if (str.length() == 0) {
            str = WebAppShortcutRepository.SCOPE_MOUNT;
        }
        return str;
    }
}
