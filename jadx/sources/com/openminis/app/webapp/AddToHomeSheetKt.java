package com.openminis.app.webapp;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.net.Uri;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.PickVisualMediaRequestKt;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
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
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.PhotoLibraryKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.TextFieldColors;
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
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.mibot.core.uistate.UiStates;
import com.openminis.app.R;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.components.MinisButtonKt;
import com.openminis.app.ui.components.SafePickerLaunchKt;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: AddToHomeSheet.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000d\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a>\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0011\u0010\r\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u000eH\u0003¢\u0006\u0002\u0010\u000f\u001a\u0012\u0010\u0012\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002\u001a\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002\u001a \u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\fH\u0002\u001a \u0010\u001f\u001a\u00020\u00012\u0006\u0010 \u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\"\u001a\u00020#H\u0002\"\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$²\u0006\f\u0010%\u001a\u0004\u0018\u00010\u0014X\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020\tX\u008a\u008e\u0002²\u0006\f\u0010'\u001a\u0004\u0018\u00010\fX\u008a\u008e\u0002²\u0006\f\u0010(\u001a\u0004\u0018\u00010\fX\u008a\u008e\u0002²\u0006\n\u0010)\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010*\u001a\u00020\u001dX\u008a\u008e\u0002"}, d2 = {"AddToHomeSheet", "", "source", "Lcom/openminis/app/webapp/WebAppSource;", "onDismiss", "Lkotlin/Function0;", "(Lcom/openminis/app/webapp/WebAppSource;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "IconOption", UiStates.SELECTED, "", "onClick", "contentDescription", "", "content", "Landroidx/compose/runtime/Composable;", "(ZLkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "TITLE_RE", "Lkotlin/text/Regex;", "parseHtmlTitle", "file", "Ljava/io/File;", "loadBitmapFromUri", "Landroid/graphics/Bitmap;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "renderIconBitmap", "choice", "Lcom/openminis/app/webapp/IconChoice;", ChatSearchUnits.TITLE, "drawTitleGlyph", "canvas", "Landroid/graphics/Canvas;", "size", "", "app_githubDebug", "copiedFile", "copyFailed", "parsedTitle", "webpageIconPath", "titleText", "selectedIcon"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AddToHomeSheetKt {
    private static final Regex TITLE_RE = new Regex("<title[^>]*>(.*?)</title>", (Set<? extends RegexOption>) SetsKt.setOf((Object[]) new RegexOption[]{RegexOption.IGNORE_CASE, RegexOption.DOT_MATCHES_ALL}));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddToHomeSheet$lambda$24(WebAppSource webAppSource, Function0 function0, int i, Composer composer, int i2) {
        AddToHomeSheet(webAppSource, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconOption$lambda$26(boolean z, Function0 function0, String str, Function2 function2, int i, Composer composer, int i2) {
        IconOption(z, function0, str, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void AddToHomeSheet(WebAppSource source, Function0<Unit> onDismiss, Composer $composer, int $changed) {
        String fileName;
        MutableState webpageIconPath$delegate;
        MutableState parsedTitle$delegate;
        MutableState webpageIconPath$delegate2;
        Composer $composer2;
        final int i;
        final Function0<Unit> function0;
        final WebAppSource webAppSource;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer $composer3 = $composer.startRestartGroup(-1703815711);
        ComposerKt.sourceInformation($composer3, "C(AddToHomeSheet)P(1)121@5057L7,122@5086L59,123@5162L24,129@5500L41,139@5911L40,140@5974L34,141@6032L42,142@6102L42,144@6185L1624,144@6150L1659,180@7832L31,181@7906L187,181@7868L225,188@8119L76,191@8291L158,191@8259L190,199@8580L102,197@8477L205,208@8783L10673,205@8688L10768:AddToHomeSheet.kt#1l2y65");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(source) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onDismiss) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
            i = $changed;
            function0 = onDismiss;
            webAppSource = source;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1703815711, $dirty2, -1, "com.openminis.app.webapp.AddToHomeSheet (AddToHomeSheet.kt:120)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context context = (Context) objConsume;
            SheetState sheetState = ModalBottomSheetKt.rememberModalBottomSheetState(true, null, $composer3, 6, 2);
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer3.rememberedValue();
            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                $composer3.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            CoroutineScope scope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(954773496);
            ComposerKt.sourceInformation($composer3, "CC(remember):AddToHomeSheet.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = UUID.randomUUID().toString();
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            String shortcutId = (String) it$iv;
            $composer3.endReplaceGroup();
            Intrinsics.checkNotNull(shortcutId);
            if (source instanceof WebAppSource.ChatAttachment) {
                fileName = ((WebAppSource.ChatAttachment) source).getFileName();
            } else {
                if (!(source instanceof WebAppSource.HostFile)) {
                    throw new NoWhenBranchMatchedException();
                }
                fileName = ((WebAppSource.HostFile) source).getFileName();
            }
            String fileName2 = fileName;
            $composer3.startReplaceGroup(954786647);
            ComposerKt.sourceInformation($composer3, "CC(remember):AddToHomeSheet.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv2 = mutableStateMutableStateOf$default;
            }
            MutableState copiedFile$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(954788657);
            ComposerKt.sourceInformation($composer3, "CC(remember):AddToHomeSheet.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv3 = value$iv2;
            }
            MutableState copyFailed$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(954790521);
            ComposerKt.sourceInformation($composer3, "CC(remember):AddToHomeSheet.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default2);
                it$iv4 = mutableStateMutableStateOf$default2;
            }
            MutableState parsedTitle$delegate2 = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(954792761);
            ComposerKt.sourceInformation($composer3, "CC(remember):AddToHomeSheet.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv5 = value$iv3;
            }
            MutableState webpageIconPath$delegate3 = (MutableState) it$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(954796999);
            ComposerKt.sourceInformation($composer3, "CC(remember):AddToHomeSheet.kt#9igjgp");
            boolean invalid$iv = (($dirty2 & 14) == 4) | $composer3.changedInstance(context) | $composer3.changed(shortcutId);
            Object value$iv4 = $composer3.rememberedValue();
            if (invalid$iv || value$iv4 == Composer.INSTANCE.getEmpty()) {
                webpageIconPath$delegate = webpageIconPath$delegate3;
                value$iv4 = new AddToHomeSheetKt$AddToHomeSheet$1$1(source, context, shortcutId, copiedFile$delegate, parsedTitle$delegate2, webpageIconPath$delegate, copyFailed$delegate, null);
                $composer3.updateRememberedValue(value$iv4);
            } else {
                webpageIconPath$delegate = webpageIconPath$delegate3;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(source, r7, (Function2) value$iv4, $composer3, $dirty2 & 14);
            $composer3.startReplaceGroup(954848110);
            ComposerKt.sourceInformation($composer3, r8);
            Object it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv5);
                it$iv6 = value$iv5;
            }
            MutableState titleText$delegate = (MutableState) it$iv6;
            $composer3.endReplaceGroup();
            String strAddToHomeSheet$lambda$8 = AddToHomeSheet$lambda$8(parsedTitle$delegate2);
            $composer3.startReplaceGroup(954850634);
            ComposerKt.sourceInformation($composer3, r8);
            boolean invalid$iv2 = $composer3.changed(fileName2);
            Object it$iv7 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                parsedTitle$delegate = parsedTitle$delegate2;
                Object value$iv6 = (Function2) new AddToHomeSheetKt$AddToHomeSheet$2$1(fileName2, titleText$delegate, parsedTitle$delegate, null);
                $composer3.updateRememberedValue(value$iv6);
                it$iv7 = value$iv6;
            } else {
                parsedTitle$delegate = parsedTitle$delegate2;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(strAddToHomeSheet$lambda$8, fileName2, (Function2) it$iv7, $composer3, 0);
            $composer3.startReplaceGroup(954857339);
            ComposerKt.sourceInformation($composer3, r8);
            Object it$iv8 = $composer3.rememberedValue();
            if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                Object value$iv7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new IconChoice.Preset(IconPreset.Globe), null, 2, null);
                $composer3.updateRememberedValue(value$iv7);
                it$iv8 = value$iv7;
            }
            final MutableState selectedIcon$delegate = (MutableState) it$iv8;
            $composer3.endReplaceGroup();
            String strAddToHomeSheet$lambda$11 = AddToHomeSheet$lambda$11(webpageIconPath$delegate);
            $composer3.startReplaceGroup(954862925);
            ComposerKt.sourceInformation($composer3, r8);
            Object it$iv9 = $composer3.rememberedValue();
            if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                webpageIconPath$delegate2 = webpageIconPath$delegate;
                Object value$iv8 = (Function2) new AddToHomeSheetKt$AddToHomeSheet$3$1(webpageIconPath$delegate2, selectedIcon$delegate, null);
                $composer3.updateRememberedValue(value$iv8);
                it$iv9 = value$iv8;
            } else {
                webpageIconPath$delegate2 = webpageIconPath$delegate;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(strAddToHomeSheet$lambda$11, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv9, $composer3, 0);
            ActivityResultContracts.PickVisualMedia pickVisualMedia = new ActivityResultContracts.PickVisualMedia();
            $composer3.startReplaceGroup(954872117);
            ComposerKt.sourceInformation($composer3, "CC(remember):AddToHomeSheet.kt#9igjgp");
            Object it$iv10 = $composer3.rememberedValue();
            if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                Object value$iv9 = new Function1() { // from class: com.openminis.app.webapp.AddToHomeSheetKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AddToHomeSheetKt.AddToHomeSheet$lambda$23$lambda$22(selectedIcon$delegate, (Uri) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv9);
                it$iv10 = value$iv9;
            }
            $composer3.endReplaceGroup();
            ManagedActivityResultLauncher galleryLauncher = ActivityResultRegistryKt.rememberLauncherForActivityResult(pickVisualMedia, (Function1) it$iv10, $composer3, 48);
            $composer2 = $composer3;
            i = $changed;
            function0 = onDismiss;
            webAppSource = source;
            ModalBottomSheetKt.m2774ModalBottomSheetdYc4hso(onDismiss, null, sheetState, 0.0f, null, 0L, 0L, 0.0f, 0L, null, null, null, ComposableLambdaKt.rememberComposableLambda(-301275612, true, new AnonymousClass4(titleText$delegate, source, webpageIconPath$delegate2, selectedIcon$delegate, galleryLauncher, context, copyFailed$delegate, onDismiss, fileName2, scope, shortcutId, copiedFile$delegate), $composer2, 54), $composer2, ($dirty2 >> 3) & 14, 384, 4090);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.webapp.AddToHomeSheetKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AddToHomeSheetKt.AddToHomeSheet$lambda$24(webAppSource, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File AddToHomeSheet$lambda$2(MutableState<File> mutableState) {
        MutableState<File> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AddToHomeSheet$lambda$5(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AddToHomeSheet$lambda$6(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AddToHomeSheet$lambda$8(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AddToHomeSheet$lambda$11(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AddToHomeSheet$lambda$15(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AddToHomeSheet$lambda$16(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IconChoice AddToHomeSheet$lambda$19(MutableState<IconChoice> mutableState) {
        MutableState<IconChoice> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddToHomeSheet$lambda$23$lambda$22(MutableState $selectedIcon$delegate, Uri uri) {
        if (uri != null) {
            $selectedIcon$delegate.setValue(new IconChoice.Gallery(uri));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.webapp.AddToHomeSheetKt$AddToHomeSheet$4, reason: invalid class name */
    /* JADX INFO: compiled from: AddToHomeSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<File> $copiedFile$delegate;
        final /* synthetic */ MutableState<Boolean> $copyFailed$delegate;
        final /* synthetic */ String $fileName;
        final /* synthetic */ ManagedActivityResultLauncher<PickVisualMediaRequest, Uri> $galleryLauncher;
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ MutableState<IconChoice> $selectedIcon$delegate;
        final /* synthetic */ String $shortcutId;
        final /* synthetic */ WebAppSource $source;
        final /* synthetic */ MutableState<String> $titleText$delegate;
        final /* synthetic */ MutableState<String> $webpageIconPath$delegate;

        AnonymousClass4(MutableState<String> mutableState, WebAppSource webAppSource, MutableState<String> mutableState2, MutableState<IconChoice> mutableState3, ManagedActivityResultLauncher<PickVisualMediaRequest, Uri> managedActivityResultLauncher, Context context, MutableState<Boolean> mutableState4, Function0<Unit> function0, String str, CoroutineScope coroutineScope, String str2, MutableState<File> mutableState5) {
            this.$titleText$delegate = mutableState;
            this.$source = webAppSource;
            this.$webpageIconPath$delegate = mutableState2;
            this.$selectedIcon$delegate = mutableState3;
            this.$galleryLauncher = managedActivityResultLauncher;
            this.$context = context;
            this.$copyFailed$delegate = mutableState4;
            this.$onDismiss = function0;
            this.$fileName = str;
            this.$scope = coroutineScope;
            this.$shortcutId = str2;
            this.$copiedFile$delegate = mutableState5;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:126:0x09e1  */
        /* JADX WARN: Code duplicated, block: B:129:0x0aa2  */
        /* JADX WARN: Code duplicated, block: B:132:0x0aae  */
        /* JADX WARN: Code duplicated, block: B:133:0x0ab2  */
        /* JADX WARN: Code duplicated, block: B:147:0x0b8b  */
        /* JADX WARN: Code duplicated, block: B:158:0x0ca8  */
        /* JADX WARN: Code duplicated, block: B:163:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:71:0x056f  */
        public final void invoke(ColumnScope ModalBottomSheet, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            Function0<ComposeUiNode> function2;
            String sourceLabel;
            Function0<ComposeUiNode> function3;
            Function0<ComposeUiNode> function4;
            MutableState<IconChoice> mutableState;
            Object value$iv;
            int compositeKeyHash$iv$iv;
            Function0<ComposeUiNode> constructor;
            Composer $this$Layout_u24lambda_u240$iv$iv;
            boolean z;
            boolean invalid$iv;
            Object it$iv;
            Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
            ComposerKt.sourceInformation($composer, "C209@8793L10657:AddToHomeSheet.kt#1l2y65");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-301275612, $changed, -1, "com.openminis.app.webapp.AddToHomeSheet.<anonymous> (AddToHomeSheet.kt:209)");
            }
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(20), Dp.m7946constructorimpl(8));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(16));
            final MutableState<String> mutableState2 = this.$titleText$delegate;
            final WebAppSource webAppSource = this.$source;
            final MutableState<String> mutableState3 = this.$webpageIconPath$delegate;
            final MutableState<IconChoice> mutableState4 = this.$selectedIcon$delegate;
            final ManagedActivityResultLauncher<PickVisualMediaRequest, Uri> managedActivityResultLauncher = this.$galleryLauncher;
            final Context context = this.$context;
            MutableState<Boolean> mutableState5 = this.$copyFailed$delegate;
            final Function0<Unit> function5 = this.$onDismiss;
            final String str = this.$fileName;
            final CoroutineScope coroutineScope = this.$scope;
            final String str2 = this.$shortcutId;
            final MutableState<File> mutableState6 = this.$copiedFile$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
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
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -393528227, "C216@9044L43,217@9127L10,215@9015L198,222@9255L498,238@9994L753,256@10791L4090,347@15204L4182,423@19400L40:AddToHomeSheet.kt#1l2y65");
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.webapp_add_to_home, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleLarge(), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65502);
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv$iv = Modifier.INSTANCE;
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv2 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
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
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash2);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i4 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1338285438, "C224@9363L49,225@9456L10,223@9330L166,229@9607L18,227@9513L226:AddToHomeSheet.kt#1l2y65");
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.webapp_sheet_title_label, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelLarge(), $composer, 0, 0, 65534);
            String strAddToHomeSheet$lambda$15 = AddToHomeSheetKt.AddToHomeSheet$lambda$15(mutableState2);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            $composer.startReplaceGroup(-926652354);
            ComposerKt.sourceInformation($composer, "CC(remember):AddToHomeSheet.kt#9igjgp");
            Object value$iv2 = $composer.rememberedValue();
            if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = new Function1() { // from class: com.openminis.app.webapp.AddToHomeSheetKt$AddToHomeSheet$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AddToHomeSheetKt.AnonymousClass4.invoke$lambda$18$lambda$2$lambda$1$lambda$0(mutableState2, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
            }
            $composer.endReplaceGroup();
            OutlinedTextFieldKt.OutlinedTextField(strAddToHomeSheet$lambda$15, (Function1<? super String, Unit>) value$iv2, modifierFillMaxWidth$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 432, 12582912, 0, 8257528);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv$iv2 = Modifier.INSTANCE;
            Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv3 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv2);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function2 = constructor4;
                $composer.createNode(function2);
            } else {
                function2 = constructor4;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash3);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
            int i6 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1339026431, "C240@10102L51,241@10197L10,239@10069L168,250@10621L10,251@10686L11,248@10533L200:AddToHomeSheet.kt#1l2y65");
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.webapp_sheet_session_label, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelLarge(), $composer, 0, 0, 65534);
            if (webAppSource instanceof WebAppSource.ChatAttachment) {
                WebAppSource.ChatAttachment chatAttachment = (WebAppSource.ChatAttachment) webAppSource;
                String it = chatAttachment.getSessionTitle();
                if (it == null) {
                    sourceLabel = chatAttachment.getSessionId();
                } else {
                    if (StringsKt.isBlank(it)) {
                        it = null;
                    }
                    if (it == null) {
                        sourceLabel = chatAttachment.getSessionId();
                    } else {
                        sourceLabel = it;
                    }
                }
            } else {
                if (!(webAppSource instanceof WebAppSource.HostFile)) {
                    throw new NoWhenBranchMatchedException();
                }
                sourceLabel = ((WebAppSource.HostFile) webAppSource).getLinuxPath();
            }
            TextKt.m3225Text4IGK_g(sourceLabel, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 0, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv2 = Modifier.INSTANCE;
            Alignment.Horizontal horizontalAlignment$iv4 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv4 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function3 = constructor5;
                $composer.createNode(function3);
            } else {
                function3 = constructor5;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash4);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
            int i8 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1339920502, "C258@10899L48,259@10991L10,257@10866L165,262@11109L1845,262@11049L1905,300@13013L1854:AddToHomeSheet.kt#1l2y65");
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.webapp_sheet_icon_label, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelLarge(), $composer, 0, 0, 65534);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
            $composer.startReplaceGroup(-926602463);
            ComposerKt.sourceInformation($composer, "CC(remember):AddToHomeSheet.kt#9igjgp");
            Object value$iv3 = $composer.rememberedValue();
            if (value$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = new Function1() { // from class: com.openminis.app.webapp.AddToHomeSheetKt$AddToHomeSheet$4$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AddToHomeSheetKt.AnonymousClass4.invoke$lambda$18$lambda$13$lambda$9$lambda$8(mutableState3, mutableState4, (LazyListScope) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
            }
            $composer.endReplaceGroup();
            LazyDslKt.LazyRow(null, null, null, false, horizontalOrVerticalM694spacedBy0680j_4, null, null, false, null, (Function1) value$iv3, $composer, 805330944, 495);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_5 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv3 = Modifier.INSTANCE;
            MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_5, centerVertically, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv5 = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
            Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function4 = constructor6;
                $composer.createNode(function4);
            } else {
                function4 = constructor6;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.m4522constructorimpl($composer);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash5);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
            int i9 = ($changed$iv$iv$iv5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i10 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1767829435, "C307@13395L312,314@13754L47,315@13825L827,305@13278L1374,332@14710L47,333@14805L10,331@14673L176:AddToHomeSheet.kt#1l2y65");
            IconChoice iconChoiceAddToHomeSheet$lambda$19 = AddToHomeSheetKt.AddToHomeSheet$lambda$19(mutableState4);
            IconChoice.Gallery gallery = iconChoiceAddToHomeSheet$lambda$19 instanceof IconChoice.Gallery ? (IconChoice.Gallery) iconChoiceAddToHomeSheet$lambda$19 : null;
            final Uri galleryUri = gallery != null ? gallery.getUri() : null;
            boolean z2 = AddToHomeSheetKt.AddToHomeSheet$lambda$19(mutableState4) instanceof IconChoice.Gallery;
            $composer.startReplaceGroup(-2135231773);
            ComposerKt.sourceInformation($composer, "CC(remember):AddToHomeSheet.kt#9igjgp");
            boolean invalid$iv2 = $composer.changedInstance(managedActivityResultLauncher) | $composer.changedInstance(context);
            Object it$iv2 = $composer.rememberedValue();
            if (!invalid$iv2) {
                mutableState = mutableState4;
                if (it$iv2 != Composer.INSTANCE.getEmpty()) {
                    value$iv = it$iv2;
                }
                $composer.endReplaceGroup();
                AddToHomeSheetKt.IconOption(z2, (Function0) value$iv, StringResources_androidKt.stringResource(R.string.webapp_sheet_icon_pick, $composer, 0), ComposableLambdaKt.rememberComposableLambda(-644836150, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.webapp.AddToHomeSheetKt$AddToHomeSheet$4$1$3$2$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C:AddToHomeSheet.kt#1l2y65");
                        if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-644836150, $changed2, -1, "com.openminis.app.webapp.AddToHomeSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AddToHomeSheet.kt:316)");
                            }
                            if (galleryUri != null) {
                                $composer2.startReplaceGroup(66476766);
                                ComposerKt.sourceInformation($composer2, "317@13915L63");
                                $composer2.startReplaceGroup(279239785);
                                ComposerKt.sourceInformation($composer2, "CC(remember):AddToHomeSheet.kt#9igjgp");
                                boolean invalid$iv3 = $composer2.changed(galleryUri);
                                Context context2 = context;
                                Uri uri = galleryUri;
                                Object it$iv3 = $composer2.rememberedValue();
                                if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv4 = AddToHomeSheetKt.loadBitmapFromUri(context2, uri);
                                    $composer2.updateRememberedValue(value$iv4);
                                    it$iv3 = value$iv4;
                                }
                                Bitmap bmp = (Bitmap) it$iv3;
                                $composer2.endReplaceGroup();
                                if (bmp != null) {
                                    $composer2.startReplaceGroup(66615150);
                                    ComposerKt.sourceInformation($composer2, "319@14086L238");
                                    ImageKt.m326Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap(bmp), null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(36)), null, null, 0.0f, null, 0, $composer2, 432, 248);
                                    $composer2.endReplaceGroup();
                                } else {
                                    $composer2.startReplaceGroup(66942045);
                                    ComposerKt.sourceInformation($composer2, "325@14394L59");
                                    IconKt.m2682Iconww6aTOc(PhotoLibraryKt.getPhotoLibrary(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer2, 48, 12);
                                    $composer2.endReplaceGroup();
                                }
                                $composer2.endReplaceGroup();
                            } else {
                                $composer2.startReplaceGroup(67095557);
                                ComposerKt.sourceInformation($composer2, "328@14545L59");
                                IconKt.m2682Iconww6aTOc(PhotoLibraryKt.getPhotoLibrary(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer2, 48, 12);
                                $composer2.endReplaceGroup();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer2.skipToGroupEnd();
                    }
                }, $composer, 54), $composer, 3072);
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.webapp_sheet_icon_pick, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 0, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.startReplaceGroup(1095862200);
                ComposerKt.sourceInformation($composer, "340@14962L42,341@15048L11,342@15109L10,339@14929L219");
                if (AddToHomeSheetKt.AddToHomeSheet$lambda$5(mutableState5)) {
                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.webapp_pin_failed, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65530);
                }
                $composer.endReplaceGroup();
                Modifier modifier$iv4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(12));
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                int $changed$iv$iv6 = (54 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv6 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer, modifier$iv4);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash6);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                int i11 = ($changed$iv$iv$iv6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i12 = ((54 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u2418_u24lambda_u2417 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, 1344380813, "C351@15362L217,360@15767L3498,357@15596L3776:AddToHomeSheet.kt#1l2y65");
                MinisButtonKt.MinisOutlinedButton(function5, RowScope.weight$default($this$invoke_u24lambda_u2418_u24lambda_u2417, Modifier.INSTANCE, 1.0f, false, 2, null), false, null, null, null, null, null, null, ComposableSingletons$AddToHomeSheetKt.INSTANCE.m12781getLambda1$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, TarConstants.XSTAR_MAGIC_OFFSET);
                if (AddToHomeSheetKt.AddToHomeSheet$lambda$2(mutableState6) != null || StringsKt.isBlank(AddToHomeSheetKt.AddToHomeSheet$lambda$15(mutableState2))) {
                    z = false;
                } else {
                    z = true;
                }
                Modifier modifierWeight$default = RowScope.weight$default($this$invoke_u24lambda_u2418_u24lambda_u2417, Modifier.INSTANCE, 1.0f, false, 2, null);
                $composer.startReplaceGroup(-926451754);
                ComposerKt.sourceInformation($composer, "CC(remember):AddToHomeSheet.kt#9igjgp");
                invalid$iv = $composer.changed(str) | $composer.changedInstance(coroutineScope) | $composer.changedInstance(context) | $composer.changed(webAppSource) | $composer.changed(str2) | $composer.changed(function5);
                it$iv = $composer.rememberedValue();
                if (!invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    final MutableState<IconChoice> mutableState7 = mutableState;
                    Object value$iv4 = new Function0() { // from class: com.openminis.app.webapp.AddToHomeSheetKt$AddToHomeSheet$4$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AddToHomeSheetKt.AnonymousClass4.invoke$lambda$18$lambda$17$lambda$16$lambda$15(coroutineScope, mutableState6, mutableState2, str, context, webAppSource, str2, function5, mutableState7);
                        }
                    };
                    $composer.updateRememberedValue(value$iv4);
                    it$iv = value$iv4;
                }
                $composer.endReplaceGroup();
                MinisButtonKt.MinisButton((Function0) it$iv, modifierWeight$default, z, null, null, null, null, null, null, ComposableSingletons$AddToHomeSheetKt.INSTANCE.m12782getLambda2$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, TarConstants.SPARSELEN_GNU_SPARSE);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer, 6);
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
            mutableState = mutableState4;
            value$iv = new Function0() { // from class: com.openminis.app.webapp.AddToHomeSheetKt$AddToHomeSheet$4$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AddToHomeSheetKt.AnonymousClass4.invoke$lambda$18$lambda$13$lambda$12$lambda$11$lambda$10(managedActivityResultLauncher, context);
                }
            };
            $composer.updateRememberedValue(value$iv);
            $composer.endReplaceGroup();
            AddToHomeSheetKt.IconOption(z2, (Function0) value$iv, StringResources_androidKt.stringResource(R.string.webapp_sheet_icon_pick, $composer, 0), ComposableLambdaKt.rememberComposableLambda(-644836150, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.webapp.AddToHomeSheetKt$AddToHomeSheet$4$1$3$2$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer2, int $changed2) {
                    ComposerKt.sourceInformation($composer2, "C:AddToHomeSheet.kt#1l2y65");
                    if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-644836150, $changed2, -1, "com.openminis.app.webapp.AddToHomeSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AddToHomeSheet.kt:316)");
                        }
                        if (galleryUri != null) {
                            $composer2.startReplaceGroup(66476766);
                            ComposerKt.sourceInformation($composer2, "317@13915L63");
                            $composer2.startReplaceGroup(279239785);
                            ComposerKt.sourceInformation($composer2, "CC(remember):AddToHomeSheet.kt#9igjgp");
                            boolean invalid$iv3 = $composer2.changed(galleryUri);
                            Context context2 = context;
                            Uri uri = galleryUri;
                            Object it$iv3 = $composer2.rememberedValue();
                            if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv5 = AddToHomeSheetKt.loadBitmapFromUri(context2, uri);
                                $composer2.updateRememberedValue(value$iv5);
                                it$iv3 = value$iv5;
                            }
                            Bitmap bmp = (Bitmap) it$iv3;
                            $composer2.endReplaceGroup();
                            if (bmp != null) {
                                $composer2.startReplaceGroup(66615150);
                                ComposerKt.sourceInformation($composer2, "319@14086L238");
                                ImageKt.m326Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap(bmp), null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(36)), null, null, 0.0f, null, 0, $composer2, 432, 248);
                                $composer2.endReplaceGroup();
                            } else {
                                $composer2.startReplaceGroup(66942045);
                                ComposerKt.sourceInformation($composer2, "325@14394L59");
                                IconKt.m2682Iconww6aTOc(PhotoLibraryKt.getPhotoLibrary(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer2, 48, 12);
                                $composer2.endReplaceGroup();
                            }
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(67095557);
                            ComposerKt.sourceInformation($composer2, "328@14545L59");
                            IconKt.m2682Iconww6aTOc(PhotoLibraryKt.getPhotoLibrary(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer2, 48, 12);
                            $composer2.endReplaceGroup();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer2.skipToGroupEnd();
                }
            }, $composer, 54), $composer, 3072);
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.webapp_sheet_icon_pick, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 0, 0, 65534);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.startReplaceGroup(1095862200);
            ComposerKt.sourceInformation($composer, "340@14962L42,341@15048L11,342@15109L10,339@14929L219");
            if (AddToHomeSheetKt.AddToHomeSheet$lambda$5(mutableState5)) {
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.webapp_pin_failed, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65530);
            }
            $composer.endReplaceGroup();
            Modifier modifier$iv5 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(12));
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv7 = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv7 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer, modifier$iv5);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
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
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash7);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
            int i13 = ($changed$iv$iv$iv7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i14 = ((54 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u2418_u24lambda_u2418 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, 1344380813, "C351@15362L217,360@15767L3498,357@15596L3776:AddToHomeSheet.kt#1l2y65");
            MinisButtonKt.MinisOutlinedButton(function5, RowScope.weight$default($this$invoke_u24lambda_u2418_u24lambda_u2418, Modifier.INSTANCE, 1.0f, false, 2, null), false, null, null, null, null, null, null, ComposableSingletons$AddToHomeSheetKt.INSTANCE.m12781getLambda1$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, TarConstants.XSTAR_MAGIC_OFFSET);
            if (AddToHomeSheetKt.AddToHomeSheet$lambda$2(mutableState6) != null) {
                z = false;
            } else {
                z = false;
            }
            Modifier modifierWeight$default2 = RowScope.weight$default($this$invoke_u24lambda_u2418_u24lambda_u2418, Modifier.INSTANCE, 1.0f, false, 2, null);
            $composer.startReplaceGroup(-926451754);
            ComposerKt.sourceInformation($composer, "CC(remember):AddToHomeSheet.kt#9igjgp");
            invalid$iv = $composer.changed(str) | $composer.changedInstance(coroutineScope) | $composer.changedInstance(context) | $composer.changed(webAppSource) | $composer.changed(str2) | $composer.changed(function5);
            it$iv = $composer.rememberedValue();
            if (!invalid$iv) {
            }
            final MutableState mutableState8 = mutableState;
            Object value$iv5 = new Function0() { // from class: com.openminis.app.webapp.AddToHomeSheetKt$AddToHomeSheet$4$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AddToHomeSheetKt.AnonymousClass4.invoke$lambda$18$lambda$17$lambda$16$lambda$15(coroutineScope, mutableState6, mutableState2, str, context, webAppSource, str2, function5, mutableState8);
                }
            };
            $composer.updateRememberedValue(value$iv5);
            it$iv = value$iv5;
            $composer.endReplaceGroup();
            MinisButtonKt.MinisButton((Function0) it$iv, modifierWeight$default2, z, null, null, null, null, null, null, ComposableSingletons$AddToHomeSheetKt.INSTANCE.m12782getLambda2$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, TarConstants.SPARSELEN_GNU_SPARSE);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer, 6);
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
        public static final Unit invoke$lambda$18$lambda$2$lambda$1$lambda$0(MutableState $titleText$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            AddToHomeSheetKt.AddToHomeSheet$lambda$16($titleText$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$13$lambda$9$lambda$8(MutableState $webpageIconPath$delegate, final MutableState $selectedIcon$delegate, LazyListScope LazyRow) {
            Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
            String path = AddToHomeSheetKt.AddToHomeSheet$lambda$11($webpageIconPath$delegate);
            if (path != null) {
                LazyListScope.item$default(LazyRow, null, null, ComposableLambdaKt.composableLambdaInstance(139792357, true, new AddToHomeSheetKt$AddToHomeSheet$4$1$3$1$1$1$1(path, $selectedIcon$delegate)), 3, null);
            }
            final List items$iv = ArraysKt.toList(IconPreset.values());
            final Function1 contentType$iv = new Function1() { // from class: com.openminis.app.webapp.AddToHomeSheetKt$AddToHomeSheet$4$invoke$lambda$18$lambda$13$lambda$9$lambda$8$$inlined$items$default$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return invoke((IconPreset) p1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Void invoke(IconPreset iconPreset) {
                    return null;
                }
            };
            LazyRow.items(items$iv.size(), null, new Function1<Integer, Object>() { // from class: com.openminis.app.webapp.AddToHomeSheetKt$AddToHomeSheet$4$invoke$lambda$18$lambda$13$lambda$9$lambda$8$$inlined$items$default$3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int index) {
                    return contentType$iv.invoke(items$iv.get(index));
                }
            }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.webapp.AddToHomeSheetKt$AddToHomeSheet$4$invoke$lambda$18$lambda$13$lambda$9$lambda$8$$inlined$items$default$4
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
                    int $changed2 = $dirty & 14;
                    final IconPreset preset = (IconPreset) items$iv.get(it);
                    $composer.startReplaceGroup(-843459048);
                    ComposerKt.sourceInformation($composer, "C*291@12673L44,293@12807L107,289@12528L386:AddToHomeSheet.kt#1l2y65");
                    IconChoice iconChoiceAddToHomeSheet$lambda$19 = AddToHomeSheetKt.AddToHomeSheet$lambda$19($selectedIcon$delegate);
                    IconChoice.Preset preset2 = iconChoiceAddToHomeSheet$lambda$19 instanceof IconChoice.Preset ? (IconChoice.Preset) iconChoiceAddToHomeSheet$lambda$19 : null;
                    boolean z = (preset2 != null ? preset2.getPreset() : null) == preset;
                    $composer.startReplaceGroup(-581393387);
                    ComposerKt.sourceInformation($composer, "CC(remember):AddToHomeSheet.kt#9igjgp");
                    boolean invalid$iv = ((($changed2 & 112) ^ 48) > 32 && $composer.changed(preset)) || ($changed2 & 48) == 32;
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        final MutableState mutableState = $selectedIcon$delegate;
                        Object value$iv = (Function0) new Function0<Unit>() { // from class: com.openminis.app.webapp.AddToHomeSheetKt$AddToHomeSheet$4$1$3$1$1$2$1$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                mutableState.setValue(new IconChoice.Preset(preset));
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    AddToHomeSheetKt.IconOption(z, (Function0) it$iv, preset.name(), ComposableLambdaKt.rememberComposableLambda(994547097, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.webapp.AddToHomeSheetKt$AddToHomeSheet$4$1$3$1$1$2$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer2, int $changed3) {
                            ComposerKt.sourceInformation($composer2, "C294@12837L51:AddToHomeSheet.kt#1l2y65");
                            if (($changed3 & 3) == 2 && $composer2.getSkipping()) {
                                $composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(994547097, $changed3, -1, "com.openminis.app.webapp.AddToHomeSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AddToHomeSheet.kt:294)");
                            }
                            IconKt.m2682Iconww6aTOc(preset.getImageVector(), (String) null, (Modifier) null, 0L, $composer2, 48, 12);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer, 54), $composer, 3072);
                    $composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$13$lambda$12$lambda$11$lambda$10(ManagedActivityResultLauncher $galleryLauncher, Context $context) {
            SafePickerLaunchKt.safeLaunchPicker$default($galleryLauncher, PickVisualMediaRequestKt.PickVisualMediaRequest$default(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE, 0, false, null, 14, null), $context, "AddToHome", 0, 8, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$17$lambda$16$lambda$15(CoroutineScope $scope, MutableState $copiedFile$delegate, MutableState $titleText$delegate, String $fileName, Context $context, WebAppSource $source, String $shortcutId, Function0 $onDismiss, MutableState $selectedIcon$delegate) {
            File target = AddToHomeSheetKt.AddToHomeSheet$lambda$2($copiedFile$delegate);
            if (target == null) {
                return Unit.INSTANCE;
            }
            String string = StringsKt.trim((CharSequence) AddToHomeSheetKt.AddToHomeSheet$lambda$15($titleText$delegate)).toString();
            if (StringsKt.isBlank(string)) {
                string = StringsKt.removeSuffix(StringsKt.removeSuffix($fileName, (CharSequence) ".html"), (CharSequence) ".htm");
            }
            String finalTitle = string;
            BuildersKt__Builders_commonKt.launch$default($scope, null, null, new AddToHomeSheetKt$AddToHomeSheet$4$1$4$1$1$1($context, $source, $shortcutId, target, finalTitle, $onDismiss, $selectedIcon$delegate, null), 3, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void IconOption(final boolean selected, final Function0<Unit> function0, final String contentDescription, final Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed) {
        long borderColor;
        Function0<ComposeUiNode> function1;
        Composer $composer2 = $composer.startRestartGroup(1297151255);
        ComposerKt.sourceInformation($composer2, "C(IconOption)P(3,2,1)445@20032L11,437@19759L440:AddToHomeSheet.kt#1l2y65");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(selected) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1043) != 1042 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1297151255, $dirty2, -1, "com.openminis.app.webapp.IconOption (AddToHomeSheet.kt:434)");
            }
            if (selected) {
                $composer2.startReplaceGroup(-568020640);
                ComposerKt.sourceInformation($composer2, "435@19667L11");
                borderColor = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary();
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-568018681);
                ComposerKt.sourceInformation($composer2, "436@19728L11");
                borderColor = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant();
                $composer2.endReplaceGroup();
            }
            Modifier modifier$iv = ClickableKt.m300clickableoSLSa3U(BackgroundKt.m259backgroundbw27NRU(BorderKt.m272borderxT4_qwU(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(48)), selected ? Dp.m7946constructorimpl(2) : Dp.m7946constructorimpl(1), borderColor, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurface(), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0);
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
            ComposerKt.sourceInformationMarkerStart($composer2, 1905515298, "C449@20184L9:AddToHomeSheet.kt#1l2y65");
            function2.invoke($composer2, Integer.valueOf(($dirty2 >> 9) & 14));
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.webapp.AddToHomeSheetKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AddToHomeSheetKt.IconOption$lambda$26(selected, function0, contentDescription, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String parseHtmlTitle(File file) {
        Object objM13175constructorimpl;
        MatchResult m;
        String str;
        String it;
        try {
            Result.Companion companion = Result.INSTANCE;
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                FileInputStream input = fileInputStream;
                byte[] buf = new byte[65536];
                int n = input.read(buf);
                String str2 = n <= 0 ? "" : new String(buf, 0, n, Charsets.UTF_8);
                CloseableKt.closeFinally(fileInputStream, null);
                objM13175constructorimpl = Result.m13175constructorimpl(str2);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileInputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        String head = (String) objM13175constructorimpl;
        if (head == null || (m = Regex.find$default(TITLE_RE, head, 0, 2, null)) == null || (str = (String) CollectionsKt.getOrNull(m.getGroupValues(), 1)) == null || (it = StringsKt.trim((CharSequence) str).toString()) == null || StringsKt.isBlank(it)) {
            return null;
        }
        return it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bitmap loadBitmapFromUri(Context context, Uri uri) {
        Object objM13175constructorimpl;
        Bitmap bitmapDecodeStream;
        try {
            Result.Companion companion = Result.INSTANCE;
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                bitmapDecodeStream = null;
            } else {
                InputStream inputStream = inputStreamOpenInputStream;
                try {
                    InputStream it = inputStream;
                    bitmapDecodeStream = BitmapFactory.decodeStream(it);
                    CloseableKt.closeFinally(inputStream, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(inputStream, th);
                        throw th2;
                    }
                }
            }
            objM13175constructorimpl = Result.m13175constructorimpl(bitmapDecodeStream);
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
        }
        return (Bitmap) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bitmap renderIconBitmap(Context context, IconChoice choice, String title) {
        Object objM13175constructorimpl;
        Bitmap bmp = Bitmap.createBitmap(192, 192, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bmp, "createBitmap(...)");
        Canvas canvas = new Canvas(bmp);
        Paint bg = new Paint();
        bg.setAntiAlias(true);
        bg.setColor(Color.parseColor("#FF3B82F6"));
        canvas.drawRect(new RectF(0.0f, 0.0f, 192, 192), bg);
        if (choice instanceof IconChoice.Webpage) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(BitmapFactory.decodeFile(((IconChoice.Webpage) choice).getPath()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            Bitmap src = (Bitmap) objM13175constructorimpl;
            if (src != null) {
                Bitmap scaled = Bitmap.createScaledBitmap(src, 192, 192, true);
                Intrinsics.checkNotNullExpressionValue(scaled, "createScaledBitmap(...)");
                canvas.drawBitmap(scaled, 0.0f, 0.0f, (Paint) null);
                return bmp;
            }
            drawTitleGlyph(canvas, title, 192);
        } else if (choice instanceof IconChoice.Gallery) {
            Bitmap src2 = loadBitmapFromUri(context, ((IconChoice.Gallery) choice).getUri());
            if (src2 != null) {
                Bitmap scaled2 = Bitmap.createScaledBitmap(src2, 192, 192, true);
                Intrinsics.checkNotNullExpressionValue(scaled2, "createScaledBitmap(...)");
                canvas.drawBitmap(scaled2, 0.0f, 0.0f, (Paint) null);
                return bmp;
            }
            drawTitleGlyph(canvas, title, 192);
        } else {
            if (!(choice instanceof IconChoice.Preset)) {
                throw new NoWhenBranchMatchedException();
            }
            drawTitleGlyph(canvas, title, 192);
        }
        return bmp;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0026  */
    private static final void drawTitleGlyph(Canvas canvas, String title, int size) {
        String glyph;
        String string;
        Character chFirstOrNull = StringsKt.firstOrNull(StringsKt.trim((CharSequence) title).toString());
        if (chFirstOrNull == null || (string = chFirstOrNull.toString()) == null) {
            glyph = "M";
        } else {
            glyph = string.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(glyph, "toUpperCase(...)");
            if (glyph == null) {
                glyph = "M";
            }
        }
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setTextSize(size * 0.5f);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        float baseline = (size / 2.0f) - ((paint.descent() + paint.ascent()) / 2.0f);
        canvas.drawText(glyph, size / 2.0f, baseline, paint);
    }
}
