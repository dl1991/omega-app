package com.openminis.app.ui.sandbox;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.widget.Toast;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.InsertDriveFileKt;
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRightKt;
import androidx.compose.material.icons.filled.CodeKt;
import androidx.compose.material.icons.filled.DeleteKt;
import androidx.compose.material.icons.filled.DescriptionKt;
import androidx.compose.material.icons.filled.FolderKt;
import androidx.compose.material.icons.filled.FolderZipKt;
import androidx.compose.material.icons.filled.ImageKt;
import androidx.compose.material.icons.filled.LinkKt;
import androidx.compose.material.icons.filled.MoreVertKt;
import androidx.compose.material.icons.filled.MovieKt;
import androidx.compose.material.icons.filled.MusicNoteKt;
import androidx.compose.material.icons.filled.PictureAsPdfKt;
import androidx.compose.material.icons.filled.ShareKt;
import androidx.compose.material.icons.filled.TerminalKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.MenuItemColors;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TopAppBarColors;
import androidx.compose.material3.TopAppBarScrollBehavior;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.DialogProperties;
import androidx.compose.ui.window.PopupProperties;
import com.mibot.cap.phone.a11y.WheelDriver;
import com.omegabot.ui.OmegaTokensKt;
import com.openminis.app.R;
import com.openminis.app.ui.components.MinisMenuKt;
import com.openminis.app.webapp.AddToHomeSheetKt;
import com.openminis.app.webapp.WebAppPathResolver;
import com.openminis.app.webapp.WebAppSource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.CoroutineContext;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FileBrowserScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes25.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\t\u001a/\u0010\n\u001a\u00020\u00012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010\u0010\u001a\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0000\u001a;\u0010\u0015\u001a\u00020\u00012\u0018\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\r0\u00170\f2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010\u0010\u001a7\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\rH\u0003¢\u0006\u0002\u0010\u001e\u001aO\u0010%\u001a\u00020\u00012\u0006\u0010&\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010\r2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010+\u001a\u001d\u0010,\u001a\u00020\u00012\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u001bH\u0003¢\u0006\u0002\u00100\u001a+\u00101\u001a\u00020\u00012\u0006\u00102\u001a\u0002032\u0006\u0010\u001d\u001a\u00020\r2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u00104\u001a]\u00105\u001a\u00020\u00012\u0006\u00106\u001a\u00020\u001b2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010&\u001a\u00020\b2\u0006\u00108\u001a\u00020\r2\u0006\u00109\u001a\u00020\u001b2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010:\u001a\f\u00102\u001a\u000203*\u00020.H\u0002\u001a\u0011\u0010>\u001a\u00020<*\u00020.H\u0003¢\u0006\u0002\u0010?\u001ak\u0010@\u001a\u00020\u00012\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\u001b2\u0006\u0010D\u001a\u00020\u001b2\u0006\u0010E\u001a\u00020\u001b2\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010J\"\u000e\u0010\u0011\u001a\u00020\u000fX\u0080T¢\u0006\u0002\n\u0000\"\u0010\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0004\n\u0002\u0010!\"\u0010\u0010\"\u001a\u00020 X\u0082\u0004¢\u0006\u0004\n\u0002\u0010!\"\u0010\u0010#\u001a\u00020 X\u0082\u0004¢\u0006\u0004\n\u0002\u0010!\"\u0010\u0010$\u001a\u00020 X\u0082\u0004¢\u0006\u0004\n\u0002\u0010!\"\u0010\u0010;\u001a\u00020<X\u0082\u0004¢\u0006\u0004\n\u0002\u0010=¨\u0006K²\u0006\n\u0010L\u001a\u00020MX\u008a\u0084\u0002²\u0006\f\u0010N\u001a\u0004\u0018\u00010\bX\u008a\u008e\u0002²\u0006\f\u0010O\u001a\u0004\u0018\u00010*X\u008a\u008e\u0002²\u0006\n\u00106\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u0010P\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u00106\u001a\u00020\u001bX\u008a\u008e\u0002"}, d2 = {"FileBrowserScreen", "", "viewModel", "Lcom/openminis/app/ui/sandbox/FileBrowserViewModel;", "onBack", "Lkotlin/Function0;", "onPreviewFile", "Lkotlin/Function1;", "Lcom/openminis/app/ui/sandbox/FileItem;", "(Lcom/openminis/app/ui/sandbox/FileBrowserViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "BreadcrumbBar", "pathComponents", "", "", "onNavigate", "", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "BREADCRUMB_FULL_MAX", "breadcrumbSlots", "Lcom/openminis/app/ui/sandbox/BreadcrumbSlot;", "count", "CollapsedBreadcrumbCapsule", "hidden", "Lkotlin/Pair;", "BreadcrumbCapsule", "label", "isCurrent", "", "onClick", "contentDescription", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "ROW_PADDING_H", "Landroidx/compose/ui/unit/Dp;", "F", "ROW_TILE", "ROW_TILE_GAP", "ROW_TEXT_START", "FileItemRow", "item", "currentLinuxPath", "onDelete", "onAddToHome", "Lcom/openminis/app/webapp/WebAppSource$HostFile;", "(Lcom/openminis/app/ui/sandbox/FileItem;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "FileIconTile", "kind", "Lcom/openminis/app/ui/sandbox/FileIconKind;", "isSymlink", "(Lcom/openminis/app/ui/sandbox/FileIconKind;ZLandroidx/compose/runtime/Composer;I)V", "RowActionButton", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "FileRowMenu", "expanded", "onDismiss", "absolutePath", "isHtml", "(ZLkotlin/jvm/functions/Function0;Lcom/openminis/app/ui/sandbox/FileItem;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "SYMLINK_BADGE", "Landroidx/compose/ui/graphics/Color;", "J", "tint", "(Lcom/openminis/app/ui/sandbox/FileIconKind;Landroidx/compose/runtime/Composer;I)J", "MoreMenu", "sortKey", "Lcom/openminis/app/ui/sandbox/FileSortKey;", "ascending", "foldersFirst", "showHidden", "onSelectKey", "onToggleDirection", "onToggleFoldersFirst", "onToggleShowHidden", "(Lcom/openminis/app/ui/sandbox/FileSortKey;ZZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "state", "Lcom/openminis/app/ui/sandbox/FileBrowserUiState;", "deleteTarget", "webAppSheetSource", "menuExpanded"}, k = 2, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
public final class FileBrowserScreenKt {
    public static final int BREADCRUMB_FULL_MAX = 4;
    private static final float ROW_TEXT_START;
    private static final long SYMLINK_BADGE;
    private static final float ROW_PADDING_H = Dp.constructor-impl(16);
    private static final float ROW_TILE = Dp.constructor-impl(36);
    private static final float ROW_TILE_GAP = Dp.constructor-impl(12);

    /* JADX INFO: compiled from: FileBrowserScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FileIconKind.values().length];
            try {
                iArr[FileIconKind.FOLDER.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[FileIconKind.CODE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[FileIconKind.SHELL.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[FileIconKind.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[FileIconKind.AUDIO.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[FileIconKind.VIDEO.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[FileIconKind.TEXT.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr[FileIconKind.PDF.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr[FileIconKind.ARCHIVE.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr[FileIconKind.OTHER.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit BreadcrumbBar$lambda$26(List list, Function1 function1, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        BreadcrumbBar(list, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BreadcrumbCapsule$lambda$42(String str, boolean z, Function0 function0, String str2, int i, int i2, Composer composer, int i3) {
        BreadcrumbCapsule(str, z, function0, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CollapsedBreadcrumbCapsule$lambda$36(List list, Function1 function1, int i, Composer composer, int i2) {
        CollapsedBreadcrumbCapsule(list, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FileBrowserScreen$lambda$19(FileBrowserViewModel fileBrowserViewModel, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        FileBrowserScreen(fileBrowserViewModel, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit FileIconTile$lambda$66(FileIconKind fileIconKind, boolean z, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        FileIconTile(fileIconKind, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit FileItemRow$lambda$62(FileItem fileItem, String str, Function0 function0, Function0 function1, Function1 function2, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        FileItemRow(fileItem, str, function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FileRowMenu$lambda$72(boolean z, Function0 function0, FileItem fileItem, String str, boolean z2, Function0 function1, Function1 function2, int i, Composer composer, int i2) {
        FileRowMenu(z, function0, fileItem, str, z2, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MoreMenu$lambda$81(FileSortKey fileSortKey, boolean z, boolean z2, boolean z3, Function1 function1, Function0 function0, Function0 function2, Function0 function3, int i, Composer composer, int i2) {
        MoreMenu(fileSortKey, z, z2, z3, function1, function0, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RowActionButton$lambda$71(ImageVector imageVector, String str, Function0 function0, int i, Composer composer, int i2) {
        RowActionButton(imageVector, str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void FileBrowserScreen(final FileBrowserViewModel viewModel, final Function0<Unit> function0, final Function1<? super FileItem, Unit> function1, Composer $composer, final int $changed) {
        Composer $composer2;
        String str;
        final MutableState webAppSheetSource$delegate;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Intrinsics.checkNotNullParameter(function1, "onPreviewFile");
        Composer $composer3 = $composer.startRestartGroup(1642204886);
        ComposerKt.sourceInformation($composer3, "C(FileBrowserScreen)P(2)97@4638L16,98@4679L44,101@4901L82,111@5576L69,115@5651L48,118@5732L1315,143@7055L2989,117@5705L4339,*254@11496L28,257@11668L163,256@11625L13,253@11452L390:FileBrowserScreen.kt#ov3rmr");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(viewModel) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1642204886, $dirty2, -1, "com.openminis.app.ui.sandbox.FileBrowserScreen (FileBrowserScreen.kt:96)");
            }
            final State state$delegate = SnapshotStateKt.collectAsState(viewModel.getUiState(), (CoroutineContext) null, $composer3, 0, 1);
            $composer3.startReplaceGroup(757844921);
            ComposerKt.sourceInformation($composer3, "CC(remember):FileBrowserScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final MutableState deleteTarget$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(757852063);
            ComposerKt.sourceInformation($composer3, "CC(remember):FileBrowserScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState webAppSheetSource$delegate2 = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(757873650);
            ComposerKt.sourceInformation($composer3, "CC(remember):FileBrowserScreen.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(state$delegate) | $composer3.changedInstance(viewModel) | (($dirty2 & 112) == 32);
            Object it$iv3 = $composer3.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda3
                    public final Object invoke() {
                        return FileBrowserScreenKt.FileBrowserScreen$lambda$8$lambda$7(viewModel, function0, state$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            final Function0 handleBack = (Function0) it$iv3;
            $composer3.endReplaceGroup();
            BackHandlerKt.BackHandler(true, handleBack, $composer3, 6, 0);
            $composer2 = $composer3;
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(1934725266, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt.FileBrowserScreen.1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C121@5886L221,126@6135L887,119@5762L1275:FileBrowserScreen.kt#ov3rmr");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1934725266, $changed2, -1, "com.openminis.app.ui.sandbox.FileBrowserScreen.<anonymous> (FileBrowserScreen.kt:119)");
                        }
                        Function2<Composer, Integer, Unit> function2M63getLambda1$app_githubDebug = ComposableSingletons$FileBrowserScreenKt.INSTANCE.m63getLambda1$app_githubDebug();
                        final Function0<Unit> function2 = handleBack;
                        OmegaTokensKt.OmegaAppBar-GHTll3U(function2M63getLambda1$app_githubDebug, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(1294512460, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt.FileBrowserScreen.1.1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer5, int $changed3) {
                                ComposerKt.sourceInformation($composer5, "C122@5908L181:FileBrowserScreen.kt#ov3rmr");
                                if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1294512460, $changed3, -1, "com.openminis.app.ui.sandbox.FileBrowserScreen.<anonymous>.<anonymous> (FileBrowserScreen.kt:122)");
                                    }
                                    IconButtonKt.IconButton(function2, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$FileBrowserScreenKt.INSTANCE.m69getLambda2$app_githubDebug(), $composer5, 196608, 30);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer5.skipToGroupEnd();
                            }
                        }, $composer4, 54), ComposableLambdaKt.rememberComposableLambda(1483589557, true, new AnonymousClass2(viewModel, state$delegate), $composer4, 54), 0.0f, (WindowInsets) null, (TopAppBarColors) null, (TopAppBarScrollBehavior) null, $composer4, 3462, 242);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.sandbox.FileBrowserScreenKt$FileBrowserScreen$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: FileBrowserScreen.kt */
                @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
                static final class AnonymousClass2 implements Function3<RowScope, Composer, Integer, Unit> {
                    final /* synthetic */ State<FileBrowserUiState> $state$delegate;
                    final /* synthetic */ FileBrowserViewModel $viewModel;

                    AnonymousClass2(FileBrowserViewModel fileBrowserViewModel, State<FileBrowserUiState> state) {
                        this.$viewModel = fileBrowserViewModel;
                        this.$state$delegate = state;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((RowScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope $this$OmegaAppBar, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter($this$OmegaAppBar, "$this$OmegaAppBar");
                        ComposerKt.sourceInformation($composer, "C135@6650L31,136@6727L55,137@6831L57,138@6935L46,130@6382L622:FileBrowserScreen.kt#ov3rmr");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1483589557, $changed, -1, "com.openminis.app.ui.sandbox.FileBrowserScreen.<anonymous>.<anonymous> (FileBrowserScreen.kt:130)");
                            }
                            FileSortKey sortKey = FileBrowserScreenKt.FileBrowserScreen$lambda$0(this.$state$delegate).getSortKey();
                            boolean sortAscending = FileBrowserScreenKt.FileBrowserScreen$lambda$0(this.$state$delegate).getSortAscending();
                            boolean foldersFirst = FileBrowserScreenKt.FileBrowserScreen$lambda$0(this.$state$delegate).getFoldersFirst();
                            boolean showHidden = FileBrowserScreenKt.FileBrowserScreen$lambda$0(this.$state$delegate).getShowHidden();
                            $composer.startReplaceGroup(1835485322);
                            ComposerKt.sourceInformation($composer, "CC(remember):FileBrowserScreen.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(this.$viewModel);
                            final FileBrowserViewModel fileBrowserViewModel = this.$viewModel;
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = new Function1() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$FileBrowserScreen$1$2$$ExternalSyntheticLambda0
                                    public final Object invoke(Object obj) {
                                        return FileBrowserScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$1$lambda$0(fileBrowserViewModel, (FileSortKey) obj);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            Function1 function1 = (Function1) it$iv;
                            $composer.endReplaceGroup();
                            $composer.startReplaceGroup(1835487810);
                            ComposerKt.sourceInformation($composer, "CC(remember):FileBrowserScreen.kt#9igjgp");
                            boolean invalid$iv2 = $composer.changedInstance(this.$viewModel) | $composer.changed(this.$state$delegate);
                            final FileBrowserViewModel fileBrowserViewModel2 = this.$viewModel;
                            final State<FileBrowserUiState> state = this.$state$delegate;
                            Object it$iv2 = $composer.rememberedValue();
                            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$FileBrowserScreen$1$2$$ExternalSyntheticLambda1
                                    public final Object invoke() {
                                        return FileBrowserScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$3$lambda$2(fileBrowserViewModel2, state);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv2);
                                it$iv2 = value$iv2;
                            }
                            Function0 function0 = (Function0) it$iv2;
                            $composer.endReplaceGroup();
                            $composer.startReplaceGroup(1835491140);
                            ComposerKt.sourceInformation($composer, "CC(remember):FileBrowserScreen.kt#9igjgp");
                            boolean invalid$iv3 = $composer.changedInstance(this.$viewModel) | $composer.changed(this.$state$delegate);
                            final FileBrowserViewModel fileBrowserViewModel3 = this.$viewModel;
                            final State<FileBrowserUiState> state2 = this.$state$delegate;
                            Object it$iv3 = $composer.rememberedValue();
                            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$FileBrowserScreen$1$2$$ExternalSyntheticLambda2
                                    public final Object invoke() {
                                        return FileBrowserScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$5$lambda$4(fileBrowserViewModel3, state2);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv3);
                                it$iv3 = value$iv3;
                            }
                            Function0 function2 = (Function0) it$iv3;
                            $composer.endReplaceGroup();
                            $composer.startReplaceGroup(1835494457);
                            ComposerKt.sourceInformation($composer, "CC(remember):FileBrowserScreen.kt#9igjgp");
                            boolean invalid$iv4 = $composer.changedInstance(this.$viewModel) | $composer.changed(this.$state$delegate);
                            final FileBrowserViewModel fileBrowserViewModel4 = this.$viewModel;
                            final State<FileBrowserUiState> state3 = this.$state$delegate;
                            Object it$iv4 = $composer.rememberedValue();
                            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$FileBrowserScreen$1$2$$ExternalSyntheticLambda3
                                    public final Object invoke() {
                                        return FileBrowserScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$7$lambda$6(fileBrowserViewModel4, state3);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv4);
                                it$iv4 = value$iv4;
                            }
                            $composer.endReplaceGroup();
                            FileBrowserScreenKt.MoreMenu(sortKey, sortAscending, foldersFirst, showHidden, function1, function0, function2, (Function0) it$iv4, $composer, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public static final Unit invoke$lambda$1$lambda$0(FileBrowserViewModel $viewModel, FileSortKey it) throws NoWhenBranchMatchedException {
                        Intrinsics.checkNotNullParameter(it, "it");
                        FileBrowserViewModel.setSort$default($viewModel, it, false, false, 6, null);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public static final Unit invoke$lambda$3$lambda$2(FileBrowserViewModel $viewModel, State $state$delegate) throws NoWhenBranchMatchedException {
                        FileBrowserViewModel.setSort$default($viewModel, null, !FileBrowserScreenKt.FileBrowserScreen$lambda$0($state$delegate).getSortAscending(), false, 5, null);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public static final Unit invoke$lambda$5$lambda$4(FileBrowserViewModel $viewModel, State $state$delegate) throws NoWhenBranchMatchedException {
                        FileBrowserViewModel.setSort$default($viewModel, null, false, !FileBrowserScreenKt.FileBrowserScreen$lambda$0($state$delegate).getFoldersFirst(), 3, null);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$7$lambda$6(FileBrowserViewModel $viewModel, State $state$delegate) {
                        $viewModel.setShowHidden(!FileBrowserScreenKt.FileBrowserScreen$lambda$0($state$delegate).getShowHidden());
                        return Unit.INSTANCE;
                    }
                }
            }, $composer3, 54), (Function2) null, (Function2) null, (Function2) null, 0, 0L, 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(797515175, true, new AnonymousClass2(viewModel, state$delegate, function1, deleteTarget$delegate, webAppSheetSource$delegate2), $composer3, 54), $composer2, 805306416, 509);
            final FileItem item = FileBrowserScreen$lambda$2(deleteTarget$delegate);
            $composer2.startReplaceGroup(758018845);
            ComposerKt.sourceInformation($composer2, "*220@10157L23,223@10384L284,231@10698L160,221@10202L70,219@10113L756");
            if (item == null) {
                str = "CC(remember):FileBrowserScreen.kt#9igjgp";
            } else {
                $composer2.startReplaceGroup(-714072349);
                ComposerKt.sourceInformation($composer2, "CC(remember):FileBrowserScreen.kt#9igjgp");
                Object it$iv4 = $composer2.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda4
                        public final Object invoke() {
                            return FileBrowserScreenKt.FileBrowserScreen$lambda$11$lambda$10$lambda$9(deleteTarget$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv4);
                    it$iv4 = value$iv4;
                }
                $composer2.endReplaceGroup();
                str = "CC(remember):FileBrowserScreen.kt#9igjgp";
                AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0) it$iv4, ComposableLambdaKt.rememberComposableLambda(129620654, true, new FileBrowserScreenKt$FileBrowserScreen$3$2(viewModel, item, deleteTarget$delegate), $composer2, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(343237740, true, new FileBrowserScreenKt$FileBrowserScreen$3$3(deleteTarget$delegate), $composer2, 54), (Function2) null, ComposableLambdaKt.rememberComposableLambda(556854826, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$FileBrowserScreen$3$4
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) {
                        ComposerKt.sourceInformation($composer4, "C221@10209L60,221@10204L66:FileBrowserScreen.kt#ov3rmr");
                        if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                            $composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(556854826, $changed2, -1, "com.openminis.app.ui.sandbox.FileBrowserScreen.<anonymous>.<anonymous> (FileBrowserScreen.kt:221)");
                        }
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.filebrowser_delete_title, new Object[]{item.getName()}, $composer4, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer2, 54), ComposableSingletons$FileBrowserScreenKt.INSTANCE.m72getLambda5$app_githubDebug(), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1772598, 0, 16276);
                Unit unit = Unit.INSTANCE;
            }
            $composer2.endReplaceGroup();
            WebAppSource webAppSourceFileBrowserScreen$lambda$5 = FileBrowserScreen$lambda$5(webAppSheetSource$delegate2);
            $composer2.startReplaceGroup(758050698);
            ComposerKt.sourceInformation($composer2, "*245@11218L28,243@11152L105");
            if (webAppSourceFileBrowserScreen$lambda$5 == null) {
                webAppSheetSource$delegate = webAppSheetSource$delegate2;
            } else {
                WebAppSource webAppSource = webAppSourceFileBrowserScreen$lambda$5;
                $composer2.startReplaceGroup(-714038392);
                ComposerKt.sourceInformation($composer2, str);
                Object it$iv5 = $composer2.rememberedValue();
                if (it$iv5 == Composer.Companion.getEmpty()) {
                    webAppSheetSource$delegate = webAppSheetSource$delegate2;
                    Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda5
                        public final Object invoke() {
                            return FileBrowserScreenKt.FileBrowserScreen$lambda$14$lambda$13$lambda$12(webAppSheetSource$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv5);
                    it$iv5 = value$iv5;
                } else {
                    webAppSheetSource$delegate = webAppSheetSource$delegate2;
                }
                $composer2.endReplaceGroup();
                AddToHomeSheetKt.AddToHomeSheet(webAppSource, (Function0) it$iv5, $composer2, 48);
                Unit unit2 = Unit.INSTANCE;
            }
            $composer2.endReplaceGroup();
            String errorMessage = FileBrowserScreen$lambda$0(state$delegate).getErrorMessage();
            $composer2.startReplaceGroup(758056567);
            ComposerKt.sourceInformation($composer2, "*251@11355L67");
            if (errorMessage == null) {
                String it = FileBrowserScreen$lambda$0(state$delegate).getRefusedMountPointName();
                errorMessage = it == null ? null : StringResources_androidKt.stringResource(R.string.filebrowser_delete_mount_point_refused, new Object[]{it}, $composer2, 0);
            }
            $composer2.endReplaceGroup();
            if (errorMessage != null) {
                final String msg = errorMessage;
                $composer2.startReplaceGroup(-714029496);
                ComposerKt.sourceInformation($composer2, str);
                boolean invalid$iv2 = $composer2.changedInstance(viewModel);
                Object it$iv6 = $composer2.rememberedValue();
                if (invalid$iv2 || it$iv6 == Composer.Companion.getEmpty()) {
                    Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda6
                        public final Object invoke() {
                            return FileBrowserScreenKt.FileBrowserScreen$lambda$18$lambda$17$lambda$16(viewModel);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv6);
                    it$iv6 = value$iv6;
                }
                $composer2.endReplaceGroup();
                AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0) it$iv6, ComposableLambdaKt.rememberComposableLambda(1321587668, true, new FileBrowserScreenKt$FileBrowserScreen$6$2(viewModel), $composer2, 54), (Modifier) null, (Function2) null, (Function2) null, ComposableSingletons$FileBrowserScreenKt.INSTANCE.m74getLambda7$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(-291853265, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$FileBrowserScreen$6$3
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) {
                        ComposerKt.sourceInformation($composer4, "C256@11627L9:FileBrowserScreen.kt#ov3rmr");
                        if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                            $composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-291853265, $changed2, -1, "com.openminis.app.ui.sandbox.FileBrowserScreen.<anonymous>.<anonymous> (FileBrowserScreen.kt:256)");
                        }
                        TextKt.Text--4IGK_g(msg, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer2, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1769520, 0, 16284);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda7
                public final Object invoke(Object obj, Object obj2) {
                    return FileBrowserScreenKt.FileBrowserScreen$lambda$19(viewModel, function0, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FileBrowserUiState FileBrowserScreen$lambda$0(State<FileBrowserUiState> state) {
        Object thisObj$iv = state.getValue();
        return (FileBrowserUiState) thisObj$iv;
    }

    private static final FileItem FileBrowserScreen$lambda$2(MutableState<FileItem> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (FileItem) $this$getValue$iv.getValue();
    }

    private static final WebAppSource.HostFile FileBrowserScreen$lambda$5(MutableState<WebAppSource.HostFile> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (WebAppSource.HostFile) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FileBrowserScreen$lambda$8$lambda$7(FileBrowserViewModel $viewModel, Function0 $onBack, State $state$delegate) {
        if (!FileBrowserScreen$lambda$0($state$delegate).getCanGoBack() || !$viewModel.goBack()) {
            $onBack.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.sandbox.FileBrowserScreenKt$FileBrowserScreen$2, reason: invalid class name */
    /* JADX INFO: compiled from: FileBrowserScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    static final class AnonymousClass2 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<FileItem> $deleteTarget$delegate;
        final /* synthetic */ Function1<FileItem, Unit> $onPreviewFile;
        final /* synthetic */ State<FileBrowserUiState> $state$delegate;
        final /* synthetic */ FileBrowserViewModel $viewModel;
        final /* synthetic */ MutableState<WebAppSource.HostFile> $webAppSheetSource$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(FileBrowserViewModel fileBrowserViewModel, State<FileBrowserUiState> state, Function1<? super FileItem, Unit> function1, MutableState<FileItem> mutableState, MutableState<WebAppSource.HostFile> mutableState2) {
            this.$viewModel = fileBrowserViewModel;
            this.$state$delegate = state;
            this.$onPreviewFile = function1;
            this.$deleteTarget$delegate = mutableState;
            this.$webAppSheetSource$delegate = mutableState2;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) throws NoWhenBranchMatchedException {
            invoke((PaddingValues) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void invoke(PaddingValues padding, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
            Function0 factory$iv$iv$iv;
            Function0 factory$iv$iv$iv2;
            Function0 factory$iv$iv$iv3;
            Function0 factory$iv$iv$iv4;
            Intrinsics.checkNotNullParameter(padding, "padding");
            ComposerKt.sourceInformation($composer, "C144@7076L2962:FileBrowserScreen.kt#ov3rmr");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(padding) ? 4 : 2;
            }
            if (($dirty & 19) != 18 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(797515175, $dirty, -1, "com.openminis.app.ui.sandbox.FileBrowserScreen.<anonymous> (FileBrowserScreen.kt:144)");
                }
                Modifier modifier$iv = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), padding);
                final FileBrowserViewModel fileBrowserViewModel = this.$viewModel;
                final State<FileBrowserUiState> state = this.$state$delegate;
                final Function1<FileItem, Unit> function1 = this.$onPreviewFile;
                final MutableState<FileItem> mutableState = this.$deleteTarget$delegate;
                final MutableState<WebAppSource.HostFile> mutableState2 = this.$webAppSheetSource$delegate;
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv = factory$iv$iv$iv5;
                    $composer.createNode(factory$iv$iv$iv);
                } else {
                    factory$iv$iv$iv = factory$iv$iv$iv5;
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
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i2 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 1066137040, "C152@7335L53,150@7236L167,155@7417L19:FileBrowserScreen.kt#ov3rmr");
                List<String> pathComponents = FileBrowserScreenKt.FileBrowserScreen$lambda$0(state).getPathComponents();
                $composer.startReplaceGroup(1835507264);
                ComposerKt.sourceInformation($composer, "CC(remember):FileBrowserScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(fileBrowserViewModel);
                Object value$iv = $composer.rememberedValue();
                if (invalid$iv || value$iv == Composer.Companion.getEmpty()) {
                    value$iv = new Function1() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$FileBrowserScreen$2$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return FileBrowserScreenKt.AnonymousClass2.invoke$lambda$12$lambda$1$lambda$0(fileBrowserViewModel, ((Integer) obj).intValue());
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                }
                $composer.endReplaceGroup();
                FileBrowserScreenKt.BreadcrumbBar(pathComponents, (Function1) value$iv, $composer, 0);
                DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, 0L, $composer, 0, 7);
                if (!FileBrowserScreenKt.FileBrowserScreen$lambda$0(state).isLoading()) {
                    if (FileBrowserScreenKt.FileBrowserScreen$lambda$0(state).isEmpty()) {
                        $composer.startReplaceGroup(1066651422);
                        ComposerKt.sourceInformation($composer, "169@7834L913");
                        Modifier modifier$iv2 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                        int $changed$iv$iv2 = (54 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                        Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                        int $i$f$Box = $changed$iv$iv2 << 6;
                        int $changed$iv$iv$iv2 = ($i$f$Box & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            factory$iv$iv$iv2 = factory$iv$iv$iv6;
                            $composer.createNode(factory$iv$iv$iv2);
                        } else {
                            factory$iv$iv$iv2 = factory$iv$iv$iv6;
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
                        ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope = BoxScopeInstance.INSTANCE;
                        int i4 = ((54 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -1993605973, "C173@8007L718:FileBrowserScreen.kt#ov3rmr");
                        Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getCenterHorizontally();
                        ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier modifier$iv$iv = Modifier.Companion;
                        Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                        int $changed$iv$iv$iv3 = ((384 >> 3) & 14) | ((384 >> 3) & 112);
                        MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer, $changed$iv$iv$iv3);
                        int $changed$iv$iv3 = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
                        Function0 factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv4 = (($changed$iv$iv3 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            factory$iv$iv$iv3 = factory$iv$iv$iv7;
                            $composer.createNode(factory$iv$iv$iv3);
                        } else {
                            factory$iv$iv$iv3 = factory$iv$iv$iv7;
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
                        int i5 = ($changed$iv$iv$iv4 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                        int i6 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, 2132219007, "C178@8332L11,174@8096L295,181@8458L49,182@8563L11,183@8647L10,180@8420L279:FileBrowserScreen.kt#ov3rmr");
                        IconKt.Icon-ww6aTOc(FolderKt.getFolder(Icons.Filled.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), $composer, 432, 0);
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.filebrowser_empty_folder, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 0, 0, 65530);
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
                        $composer.endReplaceGroup();
                    } else {
                        $composer.startReplaceGroup(1067630960);
                        ComposerKt.sourceInformation($composer, "193@8979L1017,190@8813L1183");
                        Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        PaddingValues paddingValues = PaddingKt.PaddingValues-YgX7TsA$default(0.0f, Dp.constructor-impl(4), 1, (Object) null);
                        $composer.startReplaceGroup(1835560836);
                        ComposerKt.sourceInformation($composer, "CC(remember):FileBrowserScreen.kt#9igjgp");
                        boolean invalid$iv2 = $composer.changed(state) | $composer.changedInstance(fileBrowserViewModel) | $composer.changed(function1);
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$FileBrowserScreen$2$$ExternalSyntheticLambda1
                                public final Object invoke(Object obj) {
                                    return FileBrowserScreenKt.AnonymousClass2.invoke$lambda$12$lambda$11$lambda$10(state, fileBrowserViewModel, function1, mutableState, mutableState2, (LazyListScope) obj);
                                }
                            };
                            $composer.updateRememberedValue(value$iv2);
                            it$iv = value$iv2;
                        }
                        $composer.endReplaceGroup();
                        LazyDslKt.LazyColumn(modifierFillMaxSize$default, (LazyListState) null, paddingValues, false, (Arrangement.Vertical) null, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) it$iv, $composer, 390, 506);
                        $composer.endReplaceGroup();
                    }
                } else {
                    $composer.startReplaceGroup(1066335377);
                    ComposerKt.sourceInformation($composer, "160@7537L222");
                    Modifier modifier$iv3 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                    int $changed$iv$iv4 = (54 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                    Function0 factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv5 = (($changed$iv$iv4 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        factory$iv$iv$iv4 = factory$iv$iv$iv8;
                        $composer.createNode(factory$iv$iv$iv4);
                    } else {
                        factory$iv$iv$iv4 = factory$iv$iv$iv8;
                        $composer.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv4);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                    int i7 = ($changed$iv$iv$iv5 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                    int i8 = ((54 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -1993922018, "C164@7710L27:FileBrowserScreen.kt#ov3rmr");
                    ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w((Modifier) null, 0L, 0.0f, 0L, 0, $composer, 0, 31);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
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
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$12$lambda$1$lambda$0(FileBrowserViewModel $viewModel, int index) {
            $viewModel.navigateToPathComponent(index);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$12$lambda$11$lambda$10(final State $state$delegate, final FileBrowserViewModel $viewModel, final Function1 $onPreviewFile, final MutableState $deleteTarget$delegate, final MutableState $webAppSheetSource$delegate, LazyListScope $this$LazyColumn) {
            Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
            final List<FileItem> items = FileBrowserScreenKt.FileBrowserScreen$lambda$0($state$delegate).getItems();
            final Function1 key$iv = new Function1() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$FileBrowserScreen$2$$ExternalSyntheticLambda2
                public final Object invoke(Object obj) {
                    return FileBrowserScreenKt.AnonymousClass2.invoke$lambda$12$lambda$11$lambda$10$lambda$5((FileItem) obj);
                }
            };
            final Function1 contentType$iv = new Function1() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$FileBrowserScreen$2$invoke$lambda$12$lambda$11$lambda$10$$inlined$items$default$1
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return m135invoke((FileItem) p1);
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final Void m135invoke(FileItem fileItem) {
                    return null;
                }
            };
            $this$LazyColumn.items(items.size(), new Function1<Integer, Object>() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$FileBrowserScreen$2$invoke$lambda$12$lambda$11$lambda$10$$inlined$items$default$2
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return invoke(((Number) p1).intValue());
                }

                public final Object invoke(int index) {
                    return key$iv.invoke(items.get(index));
                }
            }, new Function1<Integer, Object>() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$FileBrowserScreen$2$invoke$lambda$12$lambda$11$lambda$10$$inlined$items$default$3
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return invoke(((Number) p1).intValue());
                }

                public final Object invoke(int index) {
                    return contentType$iv.invoke(items.get(index));
                }
            }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$FileBrowserScreen$2$invoke$lambda$12$lambda$11$lambda$10$$inlined$items$default$4
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) throws NoWhenBranchMatchedException {
                    invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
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
                    final FileItem item = (FileItem) items.get(it);
                    $composer.startReplaceGroup(-370749051);
                    ComposerKt.sourceInformation($composer, "C*198@9269L305,205@9619L23,206@9690L40,195@9094L667,209@9878L70:FileBrowserScreen.kt#ov3rmr");
                    String currentLinuxPath = FileBrowserScreenKt.FileBrowserScreen$lambda$0($state$delegate).getCurrentLinuxPath();
                    $composer.startReplaceGroup(957876729);
                    ComposerKt.sourceInformation($composer, "CC(remember):FileBrowserScreen.kt#9igjgp");
                    boolean invalid$iv = (((($changed2 & 112) ^ 48) > 32 && $composer.changed(item)) || ($changed2 & 48) == 32) | $composer.changedInstance($viewModel) | $composer.changed($onPreviewFile);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        final FileBrowserViewModel fileBrowserViewModel = $viewModel;
                        final Function1 function1 = $onPreviewFile;
                        Object value$iv = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$FileBrowserScreen$2$1$4$1$2$1$1
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m133invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m133invoke() {
                                if (item.isDirectory()) {
                                    fileBrowserViewModel.navigateTo(item);
                                } else {
                                    function1.invoke(item);
                                }
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    Function0 function0 = (Function0) it$iv;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(957887647);
                    ComposerKt.sourceInformation($composer, "CC(remember):FileBrowserScreen.kt#9igjgp");
                    boolean invalid$iv2 = ((($changed2 & 112) ^ 48) > 32 && $composer.changed(item)) || ($changed2 & 48) == 32;
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                        final MutableState mutableState = $deleteTarget$delegate;
                        Object value$iv2 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$FileBrowserScreen$2$1$4$1$2$2$1
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m134invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m134invoke() {
                                mutableState.setValue(item);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    Function0 function2 = (Function0) it$iv2;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(957889936);
                    ComposerKt.sourceInformation($composer, "CC(remember):FileBrowserScreen.kt#9igjgp");
                    Object it$iv3 = $composer.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        final MutableState mutableState2 = $webAppSheetSource$delegate;
                        Object value$iv3 = (Function1) new Function1<WebAppSource.HostFile, Unit>() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$FileBrowserScreen$2$1$4$1$2$3$1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                invoke((WebAppSource.HostFile) p1);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WebAppSource.HostFile source) {
                                Intrinsics.checkNotNullParameter(source, "source");
                                mutableState2.setValue(source);
                            }
                        };
                        $composer.updateRememberedValue(value$iv3);
                        it$iv3 = value$iv3;
                    }
                    $composer.endReplaceGroup();
                    FileBrowserScreenKt.FileItemRow(item, currentLinuxPath, function0, function2, (Function1) it$iv3, $composer, (($changed2 >> 3) & 14) | 24576);
                    DividerKt.HorizontalDivider-9IZ8Weo(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, FileBrowserScreenKt.ROW_TEXT_START, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, 0L, $composer, 6, 6);
                    $composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object invoke$lambda$12$lambda$11$lambda$10$lambda$5(FileItem it) {
            Intrinsics.checkNotNullParameter(it, "it");
            String absolutePath = it.getFile().getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            return absolutePath;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FileBrowserScreen$lambda$11$lambda$10$lambda$9(MutableState $deleteTarget$delegate) {
        $deleteTarget$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FileBrowserScreen$lambda$14$lambda$13$lambda$12(MutableState $webAppSheetSource$delegate) {
        $webAppSheetSource$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FileBrowserScreen$lambda$18$lambda$17$lambda$16(FileBrowserViewModel $viewModel) {
        $viewModel.dismissError();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void BreadcrumbBar(final List<String> list, final Function1<? super Integer, Unit> function1, Composer $composer, final int $changed) throws NoWhenBranchMatchedException {
        Function0 factory$iv$iv$iv;
        String str;
        Composer $composer2 = $composer.startRestartGroup(-1163083880);
        ComposerKt.sourceInformation($composer2, "C(BreadcrumbBar)P(1)277@12296L21,278@12353L224,278@12322L255,284@12582L1254:FileBrowserScreen.kt#ov3rmr");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1163083880, $dirty, -1, "com.openminis.app.ui.sandbox.BreadcrumbBar (FileBrowserScreen.kt:276)");
            }
            ScrollState scrollState = ScrollKt.rememberScrollState(0, $composer2, 0, 1);
            $composer2.startReplaceGroup(734966693);
            ComposerKt.sourceInformation($composer2, "CC(remember):FileBrowserScreen.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(scrollState);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (Function2) new FileBrowserScreenKt$BreadcrumbBar$1$1(scrollState, null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(list, (Function2) it$iv, $composer2, $dirty & 14);
            String str2 = "CC(remember):FileBrowserScreen.kt#9igjgp";
            Modifier modifier$iv$iv = PaddingKt.padding-VpY3zN4$default(ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), scrollState, false, (FlingBehavior) null, false, 14, (Object) null), Dp.constructor-impl(12), 0.0f, 2, (Object) null);
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(2));
            int $changed$iv = 432;
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontal, centerVertically, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv2;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv2;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int $changed2 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1829807445, "C:FileBrowserScreen.kt#ov3rmr");
            List<BreadcrumbSlot> listBreadcrumbSlots = breadcrumbSlots(list.size());
            $composer2.startReplaceGroup(-495161329);
            ComposerKt.sourceInformation($composer2, "");
            List<BreadcrumbSlot> $this$forEachIndexed$iv = listBreadcrumbSlots;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index$iv2 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                final BreadcrumbSlot slot = (BreadcrumbSlot) item$iv;
                int slotIndex = index$iv;
                int $changed$iv2 = $changed$iv;
                if (slot instanceof BreadcrumbSlot.Component) {
                    $composer2.startReplaceGroup(-1450236159);
                    ComposerKt.sourceInformation($composer2, "298@13209L26,295@13032L222");
                    String str3 = list.get(((BreadcrumbSlot.Component) slot).getIndex());
                    boolean z = ((BreadcrumbSlot.Component) slot).getIndex() == CollectionsKt.getLastIndex(list);
                    $composer2.startReplaceGroup(-1450230691);
                    ComposerKt.sourceInformation($composer2, str2);
                    boolean invalid$iv2 = (($dirty & 112) == 32) | $composer2.changedInstance(slot);
                    Object it$iv2 = $composer2.rememberedValue();
                    if (!invalid$iv2) {
                        str = str2;
                        if (it$iv2 == Composer.Companion.getEmpty()) {
                        }
                        $composer2.endReplaceGroup();
                        BreadcrumbCapsule(str3, z, (Function0) it$iv2, null, $composer2, 0, 8);
                        $composer2.endReplaceGroup();
                    } else {
                        str = str2;
                    }
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda1
                        public final Object invoke() {
                            return FileBrowserScreenKt.BreadcrumbBar$lambda$25$lambda$24$lambda$22$lambda$21(function1, slot);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                    $composer2.endReplaceGroup();
                    BreadcrumbCapsule(str3, z, (Function0) it$iv2, null, $composer2, 0, 8);
                    $composer2.endReplaceGroup();
                } else {
                    str = str2;
                    if (!(slot instanceof BreadcrumbSlot.Collapsed)) {
                        $composer2.startReplaceGroup(-1450237822);
                        $composer2.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    $composer2.startReplaceGroup(-1450227575);
                    ComposerKt.sourceInformation($composer2, "300@13302L166");
                    Iterable $this$map$iv = ((BreadcrumbSlot.Collapsed) slot).getIndices();
                    int $i$f$map = 0;
                    Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    Iterable $this$mapTo$iv$iv = $this$map$iv;
                    IntIterator it = $this$mapTo$iv$iv.iterator();
                    while (it.hasNext()) {
                        int item$iv$iv = it.nextInt();
                        destination$iv$iv.add(TuplesKt.to(Integer.valueOf(item$iv$iv), list.get(item$iv$iv)));
                        $this$mapTo$iv$iv = $this$mapTo$iv$iv;
                        $this$map$iv = $this$map$iv;
                        $i$f$map = $i$f$map;
                    }
                    CollapsedBreadcrumbCapsule((List) destination$iv$iv, function1, $composer2, $dirty & 112);
                    $composer2.endReplaceGroup();
                }
                $composer2.startReplaceGroup(-495143607);
                ComposerKt.sourceInformation($composer2, "310@13759L11,306@13546L260");
                if (slotIndex < CollectionsKt.getLastIndex(listBreadcrumbSlots)) {
                    IconKt.Icon-ww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), $composer2, 432, 0);
                }
                $composer2.endReplaceGroup();
                index$iv = index$iv2;
                $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                listBreadcrumbSlots = listBreadcrumbSlots;
                $changed$iv = $changed$iv2;
                $changed2 = $changed2;
                str2 = str;
            }
            $composer2.endReplaceGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return FileBrowserScreenKt.BreadcrumbBar$lambda$26(list, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BreadcrumbBar$lambda$25$lambda$24$lambda$22$lambda$21(Function1 $onNavigate, BreadcrumbSlot $slot) {
        $onNavigate.invoke(Integer.valueOf(((BreadcrumbSlot.Component) $slot).getIndex()));
        return Unit.INSTANCE;
    }

    public static final List<BreadcrumbSlot> breadcrumbSlots(int count) {
        if (count > 4) {
            return CollectionsKt.listOf(new BreadcrumbSlot[]{new BreadcrumbSlot.Component(0), new BreadcrumbSlot.Collapsed(RangesKt.until(1, count - 2)), new BreadcrumbSlot.Component(count - 2), new BreadcrumbSlot.Component(count - 1)});
        }
        ArrayList arrayList = new ArrayList(count);
        for (int i = 0; i < count; i++) {
            int it = i;
            arrayList.add(new BreadcrumbSlot.Component(it));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x01af  */
    /* JADX WARN: Code duplicated, block: B:47:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:50:0x0209  */
    /* JADX WARN: Code duplicated, block: B:54:0x026b  */
    private static final void CollapsedBreadcrumbCapsule(final List<Pair<Integer, String>> list, final Function1<? super Integer, Unit> function1, Composer $composer, final int $changed) {
        CompositionLocalMap localMap$iv$iv;
        Object value$iv;
        Object it$iv;
        Composer $composer2 = $composer.startRestartGroup(-781698407);
        ComposerKt.sourceInformation($composer2, "C(CollapsedBreadcrumbCapsule)355@15264L34,356@15314L48,357@15367L716:FileBrowserScreen.kt#ov3rmr");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-781698407, $dirty, -1, "com.openminis.app.ui.sandbox.CollapsedBreadcrumbCapsule (FileBrowserScreen.kt:354)");
            }
            $composer2.startReplaceGroup(471547648);
            ComposerKt.sourceInformation($composer2, "CC(remember):FileBrowserScreen.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MutableState expanded$delegate = (MutableState) it$iv2;
            $composer2.endReplaceGroup();
            String more = StringResources_androidKt.stringResource(R.string.filebrowser_more_action, $composer2, 0);
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier modifier$iv = Modifier.Companion;
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                localMap$iv$iv = localMap$iv$iv2;
            } else {
                localMap$iv$iv = localMap$iv$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i2 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1839107730, "C361@15480L19,358@15381L168,364@15611L20,364@15633L444,364@15558L519:FileBrowserScreen.kt#ov3rmr");
                $composer2.startReplaceGroup(910507760);
                ComposerKt.sourceInformation($composer2, "CC(remember):FileBrowserScreen.kt#9igjgp");
                value$iv = $composer2.rememberedValue();
                if (value$iv == Composer.Companion.getEmpty()) {
                    value$iv = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda15
                        public final Object invoke() {
                            return FileBrowserScreenKt.CollapsedBreadcrumbCapsule$lambda$35$lambda$32$lambda$31(expanded$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                }
                $composer2.endReplaceGroup();
                BreadcrumbCapsule("···", false, (Function0) value$iv, more, $composer2, 438, 0);
                boolean zCollapsedBreadcrumbCapsule$lambda$29 = CollapsedBreadcrumbCapsule$lambda$29(expanded$delegate);
                $composer2.startReplaceGroup(910511953);
                ComposerKt.sourceInformation($composer2, "CC(remember):FileBrowserScreen.kt#9igjgp");
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda16
                        public final Object invoke() {
                            return FileBrowserScreenKt.CollapsedBreadcrumbCapsule$lambda$35$lambda$34$lambda$33(expanded$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv3);
                    it$iv = value$iv3;
                }
                $composer2.endReplaceGroup();
                AndroidMenu_androidKt.DropdownMenu-IlH_yew(zCollapsedBreadcrumbCapsule$lambda$29, (Function0) it$iv, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-729355644, true, new FileBrowserScreenKt$CollapsedBreadcrumbCapsule$1$3(list, function1, expanded$delegate), $composer2, 54), $composer2, 48, 48, 2044);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            int i4 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1839107730, "C361@15480L19,358@15381L168,364@15611L20,364@15633L444,364@15558L519:FileBrowserScreen.kt#ov3rmr");
            $composer2.startReplaceGroup(910507760);
            ComposerKt.sourceInformation($composer2, "CC(remember):FileBrowserScreen.kt#9igjgp");
            value$iv = $composer2.rememberedValue();
            if (value$iv == Composer.Companion.getEmpty()) {
                value$iv = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda15
                    public final Object invoke() {
                        return FileBrowserScreenKt.CollapsedBreadcrumbCapsule$lambda$35$lambda$32$lambda$31(expanded$delegate);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
            }
            $composer2.endReplaceGroup();
            BreadcrumbCapsule("···", false, (Function0) value$iv, more, $composer2, 438, 0);
            boolean zCollapsedBreadcrumbCapsule$lambda$210 = CollapsedBreadcrumbCapsule$lambda$29(expanded$delegate);
            $composer2.startReplaceGroup(910511953);
            ComposerKt.sourceInformation($composer2, "CC(remember):FileBrowserScreen.kt#9igjgp");
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda16
                    public final Object invoke() {
                        return FileBrowserScreenKt.CollapsedBreadcrumbCapsule$lambda$35$lambda$34$lambda$33(expanded$delegate);
                    }
                };
                $composer2.updateRememberedValue(value$iv4);
                it$iv = value$iv4;
            }
            $composer2.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenu-IlH_yew(zCollapsedBreadcrumbCapsule$lambda$210, (Function0) it$iv, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-729355644, true, new FileBrowserScreenKt$CollapsedBreadcrumbCapsule$1$3(list, function1, expanded$delegate), $composer2, 54), $composer2, 48, 48, 2044);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda17
                public final Object invoke(Object obj, Object obj2) {
                    return FileBrowserScreenKt.CollapsedBreadcrumbCapsule$lambda$36(list, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean CollapsedBreadcrumbCapsule$lambda$29(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CollapsedBreadcrumbCapsule$lambda$30(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CollapsedBreadcrumbCapsule$lambda$35$lambda$32$lambda$31(MutableState $expanded$delegate) {
        CollapsedBreadcrumbCapsule$lambda$30($expanded$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CollapsedBreadcrumbCapsule$lambda$35$lambda$34$lambda$33(MutableState $expanded$delegate) {
        CollapsedBreadcrumbCapsule$lambda$30($expanded$delegate, false);
        return Unit.INSTANCE;
    }

    private static final void BreadcrumbCapsule(final String label, final boolean isCurrent, final Function0<Unit> function0, String contentDescription, Composer $composer, final int $changed, final int i) {
        String contentDescription2;
        int i2;
        Modifier modifierSemantics$default;
        Function0 factory$iv$iv$iv;
        long j;
        int i3;
        Modifier modifierSemantics$default2;
        long j2;
        Composer $composer2 = $composer.startRestartGroup(1423174911);
        ComposerKt.sourceInformation($composer2, "C(BreadcrumbCapsule)P(2,1,3)389@16417L1521:FileBrowserScreen.kt#ov3rmr");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(label) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(isCurrent) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        int i4 = i & 8;
        if (i4 != 0) {
            $dirty |= 3072;
            contentDescription2 = contentDescription;
        } else if (($changed & 3072) == 0) {
            contentDescription2 = contentDescription;
            $dirty |= $composer2.changed(contentDescription2) ? 2048 : 1024;
        } else {
            contentDescription2 = contentDescription;
        }
        if (($dirty & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            final String contentDescription3 = i4 != 0 ? null : contentDescription2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1423174911, $dirty, -1, "com.openminis.app.ui.sandbox.BreadcrumbCapsule (FileBrowserScreen.kt:387)");
            }
            Shape shapeRoundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape(50);
            Modifier modifierClip = ClipKt.clip(SizeKt.widthIn-VpY3zN4$default(SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(48), 0.0f, 2, (Object) null), Dp.constructor-impl(48), 0.0f, 2, (Object) null), shapeRoundedCornerShape);
            $composer2.startReplaceGroup(1641644573);
            ComposerKt.sourceInformation($composer2, "395@16613L13");
            if (isCurrent) {
                Modifier modifier = Modifier.Companion;
                $composer2.startReplaceGroup(1641645548);
                ComposerKt.sourceInformation($composer2, "CC(remember):FileBrowserScreen.kt#9igjgp");
                Object it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return FileBrowserScreenKt.BreadcrumbCapsule$lambda$38$lambda$37((SemanticsPropertyReceiver) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer2.endReplaceGroup();
                modifierSemantics$default = SemanticsModifierKt.semantics$default(modifier, false, (Function1) it$iv, 1, (Object) null);
                i2 = 0;
            } else {
                i2 = 0;
                modifierSemantics$default = ClickableKt.clickable-oSLSa3U$default(Modifier.Companion, false, (String) null, Role.box-impl(Role.Companion.getButton-o7Vup1c()), (MutableInteractionSource) null, function0, 11, (Object) null);
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = modifierClip.then(modifierSemantics$default);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, i2));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv2;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv2;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i5 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i6 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1085052856, "C404@16921L10,400@16783L1149:FileBrowserScreen.kt#ov3rmr");
            int i7 = TextOverflow.Companion.getEllipsis-gIe3tQ8();
            TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelLarge();
            FontWeight.Companion companion = FontWeight.Companion;
            FontWeight semiBold = isCurrent ? companion.getSemiBold() : companion.getNormal();
            if (isCurrent) {
                $composer2.startReplaceGroup(-1084808298);
                ComposerKt.sourceInformation($composer2, "407@17095L11");
                long j3 = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSecondaryContainer-0d7_KjU();
                $composer2.endReplaceGroup();
                j = j3;
            } else {
                $composer2.startReplaceGroup(-1084725373);
                ComposerKt.sourceInformation($composer2, "409@17179L11");
                long j4 = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU();
                $composer2.endReplaceGroup();
                j = j4;
            }
            Modifier.Companion companion2 = Modifier.Companion;
            $composer2.startReplaceGroup(103560879);
            ComposerKt.sourceInformation($composer2, "414@17366L48");
            if (contentDescription3 != null) {
                Modifier modifier2 = Modifier.Companion;
                $composer2.startReplaceGroup(103563182);
                ComposerKt.sourceInformation($composer2, "CC(remember):FileBrowserScreen.kt#9igjgp");
                boolean invalid$iv = ($dirty & 7168) == 2048;
                Object it$iv2 = $composer2.rememberedValue();
                if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda11
                        public final Object invoke(Object obj) {
                            return FileBrowserScreenKt.BreadcrumbCapsule$lambda$41$lambda$40$lambda$39(contentDescription3, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer2.endReplaceGroup();
                i3 = 1;
                modifierSemantics$default2 = SemanticsModifierKt.semantics$default(modifier2, false, (Function1) it$iv2, 1, (Object) null);
            } else {
                i3 = 1;
                modifierSemantics$default2 = Modifier.Companion;
            }
            $composer2.endReplaceGroup();
            Modifier modifier3 = SizeKt.widthIn-VpY3zN4$default(companion2.then(modifierSemantics$default2), 0.0f, Dp.constructor-impl(180), i3, (Object) null);
            if (isCurrent) {
                $composer2.startReplaceGroup(-1084254328);
                ComposerKt.sourceInformation($composer2, "422@17661L11");
                j2 = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSecondaryContainer-0d7_KjU();
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1084157050);
                ComposerKt.sourceInformation($composer2, "424@17759L11");
                j2 = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceContainerHigh-0d7_KjU();
                $composer2.endReplaceGroup();
            }
            TextKt.Text--4IGK_g(label, PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU(modifier3, j2, shapeRoundedCornerShape), Dp.constructor-impl(12), Dp.constructor-impl(6)), j, 0L, (FontStyle) null, semiBold, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, i7, false, 1, 0, (Function1) null, labelLarge, $composer2, $dirty & 14, 3120, 55256);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            contentDescription2 = contentDescription3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final String str = contentDescription2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda18
                public final Object invoke(Object obj, Object obj2) {
                    return FileBrowserScreenKt.BreadcrumbCapsule$lambda$42(label, isCurrent, function0, str, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BreadcrumbCapsule$lambda$38$lambda$37(SemanticsPropertyReceiver $this$semantics) {
        Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
        SemanticsPropertiesKt.heading($this$semantics);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BreadcrumbCapsule$lambda$41$lambda$40$lambda$39(String $contentDescription, SemanticsPropertyReceiver $this$semantics) {
        Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription($this$semantics, $contentDescription);
        return Unit.INSTANCE;
    }

    static {
        float arg0$iv = ROW_PADDING_H;
        float other$iv = ROW_TILE;
        float arg0$iv2 = Dp.constructor-impl(arg0$iv + other$iv);
        float other$iv2 = ROW_TILE_GAP;
        ROW_TEXT_START = Dp.constructor-impl(arg0$iv2 + other$iv2);
        SYMLINK_BADGE = ColorKt.Color(4294940672L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:100:0x038e  */
    /* JADX WARN: Code duplicated, block: B:103:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:106:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:107:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:111:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:114:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:115:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:118:0x0515  */
    /* JADX WARN: Code duplicated, block: B:122:0x052b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:126:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:128:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:129:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:132:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:133:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:135:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:136:0x060a  */
    /* JADX WARN: Code duplicated, block: B:139:0x0619  */
    /* JADX WARN: Code duplicated, block: B:140:0x061b  */
    /* JADX WARN: Code duplicated, block: B:142:0x061e  */
    /* JADX WARN: Code duplicated, block: B:146:0x06a2  */
    /* JADX WARN: Code duplicated, block: B:147:0x0718  */
    /* JADX WARN: Code duplicated, block: B:149:0x077f  */
    /* JADX WARN: Code duplicated, block: B:152:0x078b  */
    /* JADX WARN: Code duplicated, block: B:153:0x078f  */
    /* JADX WARN: Code duplicated, block: B:156:0x07bd  */
    /* JADX WARN: Code duplicated, block: B:159:0x07d0  */
    /* JADX WARN: Code duplicated, block: B:160:0x07d3  */
    /* JADX WARN: Code duplicated, block: B:164:0x0843  */
    /* JADX WARN: Code duplicated, block: B:167:0x084e  */
    /* JADX WARN: Code duplicated, block: B:168:0x0851  */
    /* JADX WARN: Code duplicated, block: B:172:0x0887  */
    /* JADX WARN: Code duplicated, block: B:176:0x0893  */
    /* JADX WARN: Code duplicated, block: B:181:0x0930  */
    /* JADX WARN: Code duplicated, block: B:184:0x093d  */
    /* JADX WARN: Code duplicated, block: B:188:0x0949  */
    /* JADX WARN: Code duplicated, block: B:192:0x098f  */
    /* JADX WARN: Code duplicated, block: B:194:0x09a9  */
    /* JADX WARN: Code duplicated, block: B:198:0x09b3  */
    /* JADX WARN: Code duplicated, block: B:200:0x09f6  */
    /* JADX WARN: Code duplicated, block: B:203:0x0a1f  */
    /* JADX WARN: Code duplicated, block: B:70:0x0162  */
    /* JADX WARN: Code duplicated, block: B:96:0x037c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0388  */
    public static final void FileItemRow(final FileItem item, final String currentLinuxPath, final Function0<Unit> function0, final Function0<Unit> function1, final Function1<? super WebAppSource.HostFile, Unit> function2, Composer $composer, final int $changed) throws NoWhenBranchMatchedException {
        String absolutePath;
        Function0 factory$iv$iv$iv;
        MeasurePolicy measurePolicy$iv;
        boolean invalid$iv;
        Object it$iv;
        boolean isHtml;
        int compositeKeyHash$iv$iv;
        CompositionLocalMap localMap$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        CompositionLocalMap localMap$iv$iv2;
        int compositeKeyHash$iv$iv2;
        Function0 factory$iv$iv$iv4;
        Function0 factory$iv$iv$iv5;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        String mtime;
        List $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u2449;
        List $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u24410;
        boolean z;
        MeasurePolicy measurePolicy$iv2;
        int compositeKeyHash$iv$iv3;
        CompositionLocalMap localMap$iv$iv3;
        Function0 factory$iv$iv$iv6;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        MeasurePolicy measurePolicy$iv3;
        CompositionLocalMap localMap$iv$iv4;
        boolean invalid$iv2;
        Object value$iv;
        Composer $composer$iv;
        boolean invalid$iv3;
        Object it$iv2;
        String str;
        Composer $composer2;
        String str2;
        Composer $composer3;
        boolean invalid$iv4;
        Object it$iv3;
        boolean invalid$iv5;
        Object it$iv4;
        boolean z2;
        Composer $composer4 = $composer.startRestartGroup(-1748153297);
        ComposerKt.sourceInformation($composer4, "C(FileItemRow)P(1!1,3,4)456@19035L58,457@19125L7,465@19494L3455:FileBrowserScreen.kt#ov3rmr");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer4.changed(item) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer4.changed(currentLinuxPath) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer4.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer4.changedInstance(function1) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer4.changedInstance(function2) ? 16384 : 8192;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) == 9362 && $composer4.getSkipping()) {
            $composer4.skipToGroupEnd();
            $composer3 = $composer4;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1748153297, $dirty2, -1, "com.openminis.app.ui.sandbox.FileItemRow (FileBrowserScreen.kt:447)");
            }
            String ext = FilesKt.getExtension(item.getFile()).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(ext, "toLowerCase(...)");
            boolean isHtml2 = !item.isDirectory() && (Intrinsics.areEqual(ext, "html") || Intrinsics.areEqual(ext, "htm"));
            String absolutePath2 = item.getFile().getAbsolutePath();
            $composer4.startReplaceGroup(-2030504870);
            ComposerKt.sourceInformation($composer4, "CC(remember):FileBrowserScreen.kt#9igjgp");
            boolean invalid$iv6 = $composer4.changed(absolutePath2);
            Object it$iv5 = $composer4.rememberedValue();
            if (invalid$iv6 || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(value$iv2);
                it$iv5 = value$iv2;
            }
            final MutableState menuExpanded$delegate = (MutableState) it$iv5;
            $composer4.endReplaceGroup();
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer4.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            final Context context = (Context) objConsume;
            if (currentLinuxPath != null) {
                String str3 = StringsKt.trimEnd(currentLinuxPath, new char[]{'/'}) + "/" + item.getName();
                if (str3 == null) {
                    absolutePath = item.getFile().getAbsolutePath();
                } else {
                    absolutePath = str3;
                }
            } else {
                absolutePath = item.getFile().getAbsolutePath();
            }
            ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier modifier$iv = Modifier.Companion;
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifier$iv);
            Function0 factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv7;
                $composer4.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv7;
                $composer4.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer4);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                measurePolicy$iv = measurePolicy$iv4;
            } else {
                measurePolicy$iv = measurePolicy$iv4;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i2 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -1065326699, "C473@19814L23,466@19504L3039:FileBrowserScreen.kt#ov3rmr");
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                $composer4.startReplaceGroup(-588548202);
                ComposerKt.sourceInformation($composer4, "CC(remember):FileBrowserScreen.kt#9igjgp");
                invalid$iv = $composer4.changed(menuExpanded$delegate);
                it$iv = $composer4.rememberedValue();
                if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda20
                        public final Object invoke() {
                            return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$48$lambda$47(menuExpanded$delegate);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv3);
                    it$iv = value$iv3;
                }
                $composer4.endReplaceGroup();
                isHtml = isHtml2;
                Modifier modifier$iv2 = PaddingKt.padding-qDBjuR0(ClickableKt.combinedClickable-hoGz1lA$default(modifierFillMaxWidth$default, false, (String) null, (Role) null, (String) null, (Function0) it$iv, (Function0) null, false, (MutableInteractionSource) null, function0, 239, (Object) null), ROW_PADDING_H, Dp.constructor-impl(10), Dp.constructor-impl(8), Dp.constructor-impl(10));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv2 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                localMap$iv$iv = $composer4.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer4, modifier$iv2);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer4.startReusableNode();
                if ($composer4.getInserting()) {
                    factory$iv$iv$iv3 = factory$iv$iv$iv2;
                    $composer4.createNode(factory$iv$iv$iv3);
                } else {
                    factory$iv$iv$iv3 = factory$iv$iv$iv2;
                    $composer4.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer4);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    localMap$iv$iv2 = localMap$iv$iv;
                } else {
                    localMap$iv$iv2 = localMap$iv$iv;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                    int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i4 = ((384 >> 6) & 112) | 6;
                    RowScope $this$FileItemRow_u24lambda_u2461_u24lambda_u2458 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1228998137, "C478@20011L87,480@20108L47,483@20249L864:FileBrowserScreen.kt#ov3rmr");
                    FileIconTile(FileIconKind.INSTANCE.of(ext, item.isDirectory()), item.isSymlink(), $composer4, 0);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, ROW_TILE_GAP), $composer4, 6);
                    Modifier modifier$iv3 = RowScope.weight$default($this$FileItemRow_u24lambda_u2461_u24lambda_u2458, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer4, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv3 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                    CompositionLocalMap localMap$iv$iv6 = $composer4.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer4, modifier$iv3);
                    factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        factory$iv$iv$iv5 = factory$iv$iv$iv4;
                        $composer4.createNode(factory$iv$iv$iv5);
                    } else {
                        factory$iv$iv$iv5 = factory$iv$iv$iv4;
                        $composer4.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer4);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv3);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                    int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                    int i6 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1883331493, "C486@20380L10,484@20302L241:FileBrowserScreen.kt#ov3rmr");
                    TextKt.Text--4IGK_g(item.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodyLarge(), $composer4, 196608, 3120, 55262);
                    mtime = item.getFormattedDate();
                    $composer4.startReplaceGroup(1446235157);
                    ComposerKt.sourceInformation($composer4, "499@20944L10,500@21008L11,497@20842L247");
                    if (item.isDirectory()) {
                        if (mtime.length() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u2449 = CollectionsKt.createListBuilder();
                            if (item.isDirectory()) {
                                $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u24410 = $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u2449;
                            } else {
                                $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u24410 = $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u2449;
                                $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u24410.add(item.getFormattedSize());
                            }
                            if (mtime.length() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u24410.add(mtime);
                            }
                            List parts = CollectionsKt.build($this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u2449);
                            TextKt.Text--4IGK_g(CollectionsKt.joinToString$default(parts, " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodySmall(), $composer4, 0, 3072, 57338);
                        }
                    } else {
                        $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u2449 = CollectionsKt.createListBuilder();
                        if (item.isDirectory()) {
                            $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u24410 = $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u2449;
                            $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u24410.add(item.getFormattedSize());
                        } else {
                            $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u24410 = $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u2449;
                        }
                        if (mtime.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u24410.add(mtime);
                        }
                        List parts2 = CollectionsKt.build($this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u2449);
                        TextKt.Text--4IGK_g(CollectionsKt.joinToString$default(parts2, " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodySmall(), $composer4, 0, 3072, 57338);
                    }
                    $composer4.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    if (item.isDirectory()) {
                        $composer4.startReplaceGroup(-1227939612);
                        ComposerKt.sourceInformation($composer4, "512@21457L11,508@21240L279");
                        IconKt.Icon-ww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.size-3ABfNKs(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, Dp.constructor-impl(8), 0.0f, 11, (Object) null), Dp.constructor-impl(22)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer4, 432, 0);
                        $composer4.endReplaceGroup();
                        $composer3 = $composer4;
                        str2 = "CC(remember):FileBrowserScreen.kt#9igjgp";
                        $composer2 = $composer4;
                    } else {
                        $composer4.startReplaceGroup(-1227533574);
                        ComposerKt.sourceInformation($composer4, "517@21681L623,535@22414L42,536@22484L28,533@22317L210");
                        ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Modifier modifier$iv4 = Modifier.Companion;
                        Alignment contentAlignment$iv2 = Alignment.Companion.getTopStart();
                        measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                        int $changed$iv$iv4 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                        localMap$iv$iv3 = $composer4.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer4, modifier$iv4);
                        factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer4.startReusableNode();
                        if ($composer4.getInserting()) {
                            $composer4.createNode(factory$iv$iv$iv6);
                        } else {
                            $composer4.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer4);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                            measurePolicy$iv3 = measurePolicy$iv2;
                            localMap$iv$iv4 = localMap$iv$iv3;
                        } else {
                            measurePolicy$iv3 = measurePolicy$iv2;
                            localMap$iv$iv4 = localMap$iv$iv3;
                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                            int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                            int i8 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer4, 1884714651, "C520@21811L48,521@21891L23,518@21703L230,525@22040L24,523@21950L340:FileBrowserScreen.kt#ov3rmr");
                            ImageVector moreVert = MoreVertKt.getMoreVert(Icons.Filled.INSTANCE);
                            String strStringResource = StringResources_androidKt.stringResource(R.string.filebrowser_more_action, $composer4, 0);
                            $composer4.startReplaceGroup(1446276020);
                            ComposerKt.sourceInformation($composer4, "CC(remember):FileBrowserScreen.kt#9igjgp");
                            invalid$iv2 = $composer4.changed(menuExpanded$delegate);
                            value$iv = $composer4.rememberedValue();
                            if (invalid$iv2) {
                                $composer$iv = $composer4;
                            } else {
                                $composer$iv = $composer4;
                                if (value$iv == Composer.Companion.getEmpty()) {
                                }
                                $composer4.endReplaceGroup();
                                RowActionButton(moreVert, strStringResource, (Function0) value$iv, $composer4, 0);
                                boolean zFileItemRow$lambda$44 = FileItemRow$lambda$44(menuExpanded$delegate);
                                $composer4.startReplaceGroup(1446280789);
                                ComposerKt.sourceInformation($composer4, "CC(remember):FileBrowserScreen.kt#9igjgp");
                                invalid$iv3 = $composer4.changed(menuExpanded$delegate);
                                it$iv2 = $composer4.rememberedValue();
                                if (invalid$iv3) {
                                    str = "CC(remember):FileBrowserScreen.kt#9igjgp";
                                } else {
                                    str = "CC(remember):FileBrowserScreen.kt#9igjgp";
                                    if (it$iv2 == Composer.Companion.getEmpty()) {
                                    }
                                    $composer4.endReplaceGroup();
                                    Intrinsics.checkNotNull(absolutePath);
                                    FileRowMenu(zFileItemRow$lambda$44, (Function0) it$iv2, item, absolutePath, isHtml, function1, function2, $composer4, (($dirty2 << 6) & 3670016) | (($dirty2 << 6) & 896) | (($dirty2 << 6) & 458752));
                                    ComposerKt.sourceInformationMarkerEnd($composer4);
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                                    $composer4.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer4);
                                    ComposerKt.sourceInformationMarkerEnd($composer4);
                                    ComposerKt.sourceInformationMarkerEnd($composer4);
                                    ImageVector share = ShareKt.getShare(Icons.Filled.INSTANCE);
                                    $composer2 = $composer4;
                                    String strStringResource2 = StringResources_androidKt.stringResource(R.string.filepreview_share, $composer2, 0);
                                    $composer2.startReplaceGroup(1345904858);
                                    str2 = str;
                                    ComposerKt.sourceInformation($composer2, str2);
                                    $composer3 = $composer4;
                                    invalid$iv4 = $composer3.changedInstance(context) | (($dirty2 & 14) == 4);
                                    it$iv3 = $composer2.rememberedValue();
                                    if (invalid$iv4 || it$iv3 == Composer.Companion.getEmpty()) {
                                        Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                            public final Object invoke() {
                                                return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                            }
                                        };
                                        $composer2.updateRememberedValue(value$iv4);
                                        it$iv3 = value$iv4;
                                    }
                                    $composer2.endReplaceGroup();
                                    RowActionButton(share, strStringResource2, (Function0) it$iv3, $composer2, 0);
                                    $composer2.endReplaceGroup();
                                }
                                Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda22
                                    public final Object invoke() {
                                        return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$55$lambda$54$lambda$53(menuExpanded$delegate);
                                    }
                                };
                                $composer4.updateRememberedValue(value$iv5);
                                it$iv2 = value$iv5;
                                $composer4.endReplaceGroup();
                                Intrinsics.checkNotNull(absolutePath);
                                FileRowMenu(zFileItemRow$lambda$44, (Function0) it$iv2, item, absolutePath, isHtml, function1, function2, $composer4, (($dirty2 << 6) & 3670016) | (($dirty2 << 6) & 896) | (($dirty2 << 6) & 458752));
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                                $composer4.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ImageVector share2 = ShareKt.getShare(Icons.Filled.INSTANCE);
                                $composer2 = $composer4;
                                String strStringResource3 = StringResources_androidKt.stringResource(R.string.filepreview_share, $composer2, 0);
                                $composer2.startReplaceGroup(1345904858);
                                str2 = str;
                                ComposerKt.sourceInformation($composer2, str2);
                                $composer3 = $composer4;
                                invalid$iv4 = $composer3.changedInstance(context) | (($dirty2 & 14) == 4);
                                it$iv3 = $composer2.rememberedValue();
                                if (invalid$iv4) {
                                    Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                        public final Object invoke() {
                                            return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                        }
                                    };
                                    $composer2.updateRememberedValue(value$iv6);
                                    it$iv3 = value$iv6;
                                } else {
                                    Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                        public final Object invoke() {
                                            return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                        }
                                    };
                                    $composer2.updateRememberedValue(value$iv7);
                                    it$iv3 = value$iv7;
                                }
                                $composer2.endReplaceGroup();
                                RowActionButton(share2, strStringResource3, (Function0) it$iv3, $composer2, 0);
                                $composer2.endReplaceGroup();
                            }
                            value$iv = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda21
                                public final Object invoke() {
                                    return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$55$lambda$52$lambda$51(menuExpanded$delegate);
                                }
                            };
                            $composer4.updateRememberedValue(value$iv);
                            $composer4.endReplaceGroup();
                            RowActionButton(moreVert, strStringResource, (Function0) value$iv, $composer4, 0);
                            boolean zFileItemRow$lambda$45 = FileItemRow$lambda$44(menuExpanded$delegate);
                            $composer4.startReplaceGroup(1446280789);
                            ComposerKt.sourceInformation($composer4, "CC(remember):FileBrowserScreen.kt#9igjgp");
                            invalid$iv3 = $composer4.changed(menuExpanded$delegate);
                            it$iv2 = $composer4.rememberedValue();
                            if (invalid$iv3) {
                                str = "CC(remember):FileBrowserScreen.kt#9igjgp";
                                if (it$iv2 == Composer.Companion.getEmpty()) {
                                }
                                $composer4.endReplaceGroup();
                                Intrinsics.checkNotNull(absolutePath);
                                FileRowMenu(zFileItemRow$lambda$45, (Function0) it$iv2, item, absolutePath, isHtml, function1, function2, $composer4, (($dirty2 << 6) & 3670016) | (($dirty2 << 6) & 896) | (($dirty2 << 6) & 458752));
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                                $composer4.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ImageVector share3 = ShareKt.getShare(Icons.Filled.INSTANCE);
                                $composer2 = $composer4;
                                String strStringResource4 = StringResources_androidKt.stringResource(R.string.filepreview_share, $composer2, 0);
                                $composer2.startReplaceGroup(1345904858);
                                str2 = str;
                                ComposerKt.sourceInformation($composer2, str2);
                                $composer3 = $composer4;
                                invalid$iv4 = $composer3.changedInstance(context) | (($dirty2 & 14) == 4);
                                it$iv3 = $composer2.rememberedValue();
                                if (invalid$iv4) {
                                    Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                        public final Object invoke() {
                                            return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                        }
                                    };
                                    $composer2.updateRememberedValue(value$iv8);
                                    it$iv3 = value$iv8;
                                } else {
                                    Object value$iv9 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                        public final Object invoke() {
                                            return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                        }
                                    };
                                    $composer2.updateRememberedValue(value$iv9);
                                    it$iv3 = value$iv9;
                                }
                                $composer2.endReplaceGroup();
                                RowActionButton(share3, strStringResource4, (Function0) it$iv3, $composer2, 0);
                                $composer2.endReplaceGroup();
                            } else {
                                str = "CC(remember):FileBrowserScreen.kt#9igjgp";
                            }
                            Object value$iv10 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda22
                                public final Object invoke() {
                                    return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$55$lambda$54$lambda$53(menuExpanded$delegate);
                                }
                            };
                            $composer4.updateRememberedValue(value$iv10);
                            it$iv2 = value$iv10;
                            $composer4.endReplaceGroup();
                            Intrinsics.checkNotNull(absolutePath);
                            FileRowMenu(zFileItemRow$lambda$45, (Function0) it$iv2, item, absolutePath, isHtml, function1, function2, $composer4, (($dirty2 << 6) & 3670016) | (($dirty2 << 6) & 896) | (($dirty2 << 6) & 458752));
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            $composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ImageVector share4 = ShareKt.getShare(Icons.Filled.INSTANCE);
                            $composer2 = $composer4;
                            String strStringResource5 = StringResources_androidKt.stringResource(R.string.filepreview_share, $composer2, 0);
                            $composer2.startReplaceGroup(1345904858);
                            str2 = str;
                            ComposerKt.sourceInformation($composer2, str2);
                            $composer3 = $composer4;
                            invalid$iv4 = $composer3.changedInstance(context) | (($dirty2 & 14) == 4);
                            it$iv3 = $composer2.rememberedValue();
                            if (invalid$iv4) {
                                Object value$iv11 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                    public final Object invoke() {
                                        return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv11);
                                it$iv3 = value$iv11;
                            } else {
                                Object value$iv12 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                    public final Object invoke() {
                                        return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv12);
                                it$iv3 = value$iv12;
                            }
                            $composer2.endReplaceGroup();
                            RowActionButton(share4, strStringResource5, (Function0) it$iv3, $composer2, 0);
                            $composer2.endReplaceGroup();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv4);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                        int i9 = ($changed$iv$iv$iv4 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                        int i10 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, 1884714651, "C520@21811L48,521@21891L23,518@21703L230,525@22040L24,523@21950L340:FileBrowserScreen.kt#ov3rmr");
                        ImageVector moreVert2 = MoreVertKt.getMoreVert(Icons.Filled.INSTANCE);
                        String strStringResource6 = StringResources_androidKt.stringResource(R.string.filebrowser_more_action, $composer4, 0);
                        $composer4.startReplaceGroup(1446276020);
                        ComposerKt.sourceInformation($composer4, "CC(remember):FileBrowserScreen.kt#9igjgp");
                        invalid$iv2 = $composer4.changed(menuExpanded$delegate);
                        value$iv = $composer4.rememberedValue();
                        if (invalid$iv2) {
                            $composer$iv = $composer4;
                            if (value$iv == Composer.Companion.getEmpty()) {
                            }
                            $composer4.endReplaceGroup();
                            RowActionButton(moreVert2, strStringResource6, (Function0) value$iv, $composer4, 0);
                            boolean zFileItemRow$lambda$46 = FileItemRow$lambda$44(menuExpanded$delegate);
                            $composer4.startReplaceGroup(1446280789);
                            ComposerKt.sourceInformation($composer4, "CC(remember):FileBrowserScreen.kt#9igjgp");
                            invalid$iv3 = $composer4.changed(menuExpanded$delegate);
                            it$iv2 = $composer4.rememberedValue();
                            if (invalid$iv3) {
                                str = "CC(remember):FileBrowserScreen.kt#9igjgp";
                                if (it$iv2 == Composer.Companion.getEmpty()) {
                                }
                                $composer4.endReplaceGroup();
                                Intrinsics.checkNotNull(absolutePath);
                                FileRowMenu(zFileItemRow$lambda$46, (Function0) it$iv2, item, absolutePath, isHtml, function1, function2, $composer4, (($dirty2 << 6) & 3670016) | (($dirty2 << 6) & 896) | (($dirty2 << 6) & 458752));
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                                $composer4.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ImageVector share5 = ShareKt.getShare(Icons.Filled.INSTANCE);
                                $composer2 = $composer4;
                                String strStringResource7 = StringResources_androidKt.stringResource(R.string.filepreview_share, $composer2, 0);
                                $composer2.startReplaceGroup(1345904858);
                                str2 = str;
                                ComposerKt.sourceInformation($composer2, str2);
                                $composer3 = $composer4;
                                invalid$iv4 = $composer3.changedInstance(context) | (($dirty2 & 14) == 4);
                                it$iv3 = $composer2.rememberedValue();
                                if (invalid$iv4) {
                                    Object value$iv13 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                        public final Object invoke() {
                                            return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                        }
                                    };
                                    $composer2.updateRememberedValue(value$iv13);
                                    it$iv3 = value$iv13;
                                } else {
                                    Object value$iv14 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                        public final Object invoke() {
                                            return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                        }
                                    };
                                    $composer2.updateRememberedValue(value$iv14);
                                    it$iv3 = value$iv14;
                                }
                                $composer2.endReplaceGroup();
                                RowActionButton(share5, strStringResource7, (Function0) it$iv3, $composer2, 0);
                                $composer2.endReplaceGroup();
                            } else {
                                str = "CC(remember):FileBrowserScreen.kt#9igjgp";
                            }
                            Object value$iv15 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda22
                                public final Object invoke() {
                                    return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$55$lambda$54$lambda$53(menuExpanded$delegate);
                                }
                            };
                            $composer4.updateRememberedValue(value$iv15);
                            it$iv2 = value$iv15;
                            $composer4.endReplaceGroup();
                            Intrinsics.checkNotNull(absolutePath);
                            FileRowMenu(zFileItemRow$lambda$46, (Function0) it$iv2, item, absolutePath, isHtml, function1, function2, $composer4, (($dirty2 << 6) & 3670016) | (($dirty2 << 6) & 896) | (($dirty2 << 6) & 458752));
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            $composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ImageVector share6 = ShareKt.getShare(Icons.Filled.INSTANCE);
                            $composer2 = $composer4;
                            String strStringResource8 = StringResources_androidKt.stringResource(R.string.filepreview_share, $composer2, 0);
                            $composer2.startReplaceGroup(1345904858);
                            str2 = str;
                            ComposerKt.sourceInformation($composer2, str2);
                            $composer3 = $composer4;
                            invalid$iv4 = $composer3.changedInstance(context) | (($dirty2 & 14) == 4);
                            it$iv3 = $composer2.rememberedValue();
                            if (invalid$iv4) {
                                Object value$iv16 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                    public final Object invoke() {
                                        return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv16);
                                it$iv3 = value$iv16;
                            } else {
                                Object value$iv17 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                    public final Object invoke() {
                                        return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv17);
                                it$iv3 = value$iv17;
                            }
                            $composer2.endReplaceGroup();
                            RowActionButton(share6, strStringResource8, (Function0) it$iv3, $composer2, 0);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer$iv = $composer4;
                        }
                        value$iv = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda21
                            public final Object invoke() {
                                return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$55$lambda$52$lambda$51(menuExpanded$delegate);
                            }
                        };
                        $composer4.updateRememberedValue(value$iv);
                        $composer4.endReplaceGroup();
                        RowActionButton(moreVert2, strStringResource6, (Function0) value$iv, $composer4, 0);
                        boolean zFileItemRow$lambda$47 = FileItemRow$lambda$44(menuExpanded$delegate);
                        $composer4.startReplaceGroup(1446280789);
                        ComposerKt.sourceInformation($composer4, "CC(remember):FileBrowserScreen.kt#9igjgp");
                        invalid$iv3 = $composer4.changed(menuExpanded$delegate);
                        it$iv2 = $composer4.rememberedValue();
                        if (invalid$iv3) {
                            str = "CC(remember):FileBrowserScreen.kt#9igjgp";
                            if (it$iv2 == Composer.Companion.getEmpty()) {
                            }
                            $composer4.endReplaceGroup();
                            Intrinsics.checkNotNull(absolutePath);
                            FileRowMenu(zFileItemRow$lambda$47, (Function0) it$iv2, item, absolutePath, isHtml, function1, function2, $composer4, (($dirty2 << 6) & 3670016) | (($dirty2 << 6) & 896) | (($dirty2 << 6) & 458752));
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            $composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ImageVector share7 = ShareKt.getShare(Icons.Filled.INSTANCE);
                            $composer2 = $composer4;
                            String strStringResource9 = StringResources_androidKt.stringResource(R.string.filepreview_share, $composer2, 0);
                            $composer2.startReplaceGroup(1345904858);
                            str2 = str;
                            ComposerKt.sourceInformation($composer2, str2);
                            $composer3 = $composer4;
                            invalid$iv4 = $composer3.changedInstance(context) | (($dirty2 & 14) == 4);
                            it$iv3 = $composer2.rememberedValue();
                            if (invalid$iv4) {
                                Object value$iv18 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                    public final Object invoke() {
                                        return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv18);
                                it$iv3 = value$iv18;
                            } else {
                                Object value$iv19 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                    public final Object invoke() {
                                        return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv19);
                                it$iv3 = value$iv19;
                            }
                            $composer2.endReplaceGroup();
                            RowActionButton(share7, strStringResource9, (Function0) it$iv3, $composer2, 0);
                            $composer2.endReplaceGroup();
                        } else {
                            str = "CC(remember):FileBrowserScreen.kt#9igjgp";
                        }
                        Object value$iv110 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda22
                            public final Object invoke() {
                                return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$55$lambda$54$lambda$53(menuExpanded$delegate);
                            }
                        };
                        $composer4.updateRememberedValue(value$iv110);
                        it$iv2 = value$iv110;
                        $composer4.endReplaceGroup();
                        Intrinsics.checkNotNull(absolutePath);
                        FileRowMenu(zFileItemRow$lambda$47, (Function0) it$iv2, item, absolutePath, isHtml, function1, function2, $composer4, (($dirty2 << 6) & 3670016) | (($dirty2 << 6) & 896) | (($dirty2 << 6) & 458752));
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ImageVector share8 = ShareKt.getShare(Icons.Filled.INSTANCE);
                        $composer2 = $composer4;
                        String strStringResource10 = StringResources_androidKt.stringResource(R.string.filepreview_share, $composer2, 0);
                        $composer2.startReplaceGroup(1345904858);
                        str2 = str;
                        ComposerKt.sourceInformation($composer2, str2);
                        $composer3 = $composer4;
                        invalid$iv4 = $composer3.changedInstance(context) | (($dirty2 & 14) == 4);
                        it$iv3 = $composer2.rememberedValue();
                        if (invalid$iv4) {
                            Object value$iv111 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                public final Object invoke() {
                                    return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv111);
                            it$iv3 = value$iv111;
                        } else {
                            Object value$iv112 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                public final Object invoke() {
                                    return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv112);
                            it$iv3 = value$iv112;
                        }
                        $composer2.endReplaceGroup();
                        RowActionButton(share8, strStringResource10, (Function0) it$iv3, $composer2, 0);
                        $composer2.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.startReplaceGroup(-588460342);
                    ComposerKt.sourceInformation($composer4, "544@22736L24,542@22662L275");
                    if (item.isDirectory()) {
                        boolean zFileItemRow$lambda$48 = FileItemRow$lambda$44(menuExpanded$delegate);
                        $composer4.startReplaceGroup(-588454697);
                        ComposerKt.sourceInformation($composer4, str2);
                        invalid$iv5 = $composer4.changed(menuExpanded$delegate);
                        it$iv4 = $composer4.rememberedValue();
                        if (invalid$iv5 || it$iv4 == Composer.Companion.getEmpty()) {
                            Object value$iv20 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda24
                                public final Object invoke() {
                                    return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$60$lambda$59(menuExpanded$delegate);
                                }
                            };
                            $composer4.updateRememberedValue(value$iv20);
                            it$iv4 = value$iv20;
                        }
                        $composer4.endReplaceGroup();
                        Intrinsics.checkNotNull(absolutePath);
                        FileRowMenu(zFileItemRow$lambda$48, (Function0) it$iv4, item, absolutePath, false, function1, function2, $composer4, (($dirty2 << 6) & 896) | 24576 | (($dirty2 << 6) & 458752) | (($dirty2 << 6) & 3670016));
                    }
                    $composer4.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i11 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i12 = ((384 >> 6) & 112) | 6;
                RowScope $this$FileItemRow_u24lambda_u2461_u24lambda_u2459 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer4, -1228998137, "C478@20011L87,480@20108L47,483@20249L864:FileBrowserScreen.kt#ov3rmr");
                FileIconTile(FileIconKind.INSTANCE.of(ext, item.isDirectory()), item.isSymlink(), $composer4, 0);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, ROW_TILE_GAP), $composer4, 6);
                Modifier modifier$iv5 = RowScope.weight$default($this$FileItemRow_u24lambda_u2461_u24lambda_u2459, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer4, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv5 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                CompositionLocalMap localMap$iv$iv7 = $composer4.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer4, modifier$iv5);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer4.startReusableNode();
                if ($composer4.getInserting()) {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer4.createNode(factory$iv$iv$iv5);
                } else {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer4.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer4);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv5);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                int i13 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                int i14 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, 1883331493, "C486@20380L10,484@20302L241:FileBrowserScreen.kt#ov3rmr");
                TextKt.Text--4IGK_g(item.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodyLarge(), $composer4, 196608, 3120, 55262);
                mtime = item.getFormattedDate();
                $composer4.startReplaceGroup(1446235157);
                ComposerKt.sourceInformation($composer4, "499@20944L10,500@21008L11,497@20842L247");
                if (item.isDirectory()) {
                    $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u2449 = CollectionsKt.createListBuilder();
                    if (item.isDirectory()) {
                        $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u24410 = $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u2449;
                        $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u24410.add(item.getFormattedSize());
                    } else {
                        $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u24410 = $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u2449;
                    }
                    if (mtime.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u24410.add(mtime);
                    }
                    List parts3 = CollectionsKt.build($this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u2449);
                    TextKt.Text--4IGK_g(CollectionsKt.joinToString$default(parts3, " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodySmall(), $composer4, 0, 3072, 57338);
                } else {
                    if (mtime.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u2449 = CollectionsKt.createListBuilder();
                        if (item.isDirectory()) {
                            $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u24410 = $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u2449;
                            $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u24410.add(item.getFormattedSize());
                        } else {
                            $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u24410 = $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u2449;
                        }
                        if (mtime.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u24410.add(mtime);
                        }
                        List parts4 = CollectionsKt.build($this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u2449);
                        TextKt.Text--4IGK_g(CollectionsKt.joinToString$default(parts4, " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodySmall(), $composer4, 0, 3072, 57338);
                    }
                }
                $composer4.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                if (item.isDirectory()) {
                    $composer4.startReplaceGroup(-1227939612);
                    ComposerKt.sourceInformation($composer4, "512@21457L11,508@21240L279");
                    IconKt.Icon-ww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.size-3ABfNKs(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, Dp.constructor-impl(8), 0.0f, 11, (Object) null), Dp.constructor-impl(22)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer4, 432, 0);
                    $composer4.endReplaceGroup();
                    $composer3 = $composer4;
                    str2 = "CC(remember):FileBrowserScreen.kt#9igjgp";
                    $composer2 = $composer4;
                } else {
                    $composer4.startReplaceGroup(-1227533574);
                    ComposerKt.sourceInformation($composer4, "517@21681L623,535@22414L42,536@22484L28,533@22317L210");
                    ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Modifier modifier$iv6 = Modifier.Companion;
                    Alignment contentAlignment$iv3 = Alignment.Companion.getTopStart();
                    measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                    int $changed$iv$iv6 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                    localMap$iv$iv3 = $composer4.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer4, modifier$iv6);
                    factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        $composer4.createNode(factory$iv$iv$iv6);
                    } else {
                        $composer4.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer4);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        measurePolicy$iv3 = measurePolicy$iv2;
                        localMap$iv$iv4 = localMap$iv$iv3;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                        int i15 = ($changed$iv$iv$iv6 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
                        int i16 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, 1884714651, "C520@21811L48,521@21891L23,518@21703L230,525@22040L24,523@21950L340:FileBrowserScreen.kt#ov3rmr");
                        ImageVector moreVert3 = MoreVertKt.getMoreVert(Icons.Filled.INSTANCE);
                        String strStringResource11 = StringResources_androidKt.stringResource(R.string.filebrowser_more_action, $composer4, 0);
                        $composer4.startReplaceGroup(1446276020);
                        ComposerKt.sourceInformation($composer4, "CC(remember):FileBrowserScreen.kt#9igjgp");
                        invalid$iv2 = $composer4.changed(menuExpanded$delegate);
                        value$iv = $composer4.rememberedValue();
                        if (invalid$iv2) {
                            $composer$iv = $composer4;
                            if (value$iv == Composer.Companion.getEmpty()) {
                            }
                            $composer4.endReplaceGroup();
                            RowActionButton(moreVert3, strStringResource11, (Function0) value$iv, $composer4, 0);
                            boolean zFileItemRow$lambda$49 = FileItemRow$lambda$44(menuExpanded$delegate);
                            $composer4.startReplaceGroup(1446280789);
                            ComposerKt.sourceInformation($composer4, "CC(remember):FileBrowserScreen.kt#9igjgp");
                            invalid$iv3 = $composer4.changed(menuExpanded$delegate);
                            it$iv2 = $composer4.rememberedValue();
                            if (invalid$iv3) {
                                str = "CC(remember):FileBrowserScreen.kt#9igjgp";
                                if (it$iv2 == Composer.Companion.getEmpty()) {
                                }
                                $composer4.endReplaceGroup();
                                Intrinsics.checkNotNull(absolutePath);
                                FileRowMenu(zFileItemRow$lambda$49, (Function0) it$iv2, item, absolutePath, isHtml, function1, function2, $composer4, (($dirty2 << 6) & 3670016) | (($dirty2 << 6) & 896) | (($dirty2 << 6) & 458752));
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                                $composer4.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ImageVector share9 = ShareKt.getShare(Icons.Filled.INSTANCE);
                                $composer2 = $composer4;
                                String strStringResource12 = StringResources_androidKt.stringResource(R.string.filepreview_share, $composer2, 0);
                                $composer2.startReplaceGroup(1345904858);
                                str2 = str;
                                ComposerKt.sourceInformation($composer2, str2);
                                $composer3 = $composer4;
                                invalid$iv4 = $composer3.changedInstance(context) | (($dirty2 & 14) == 4);
                                it$iv3 = $composer2.rememberedValue();
                                if (invalid$iv4) {
                                    Object value$iv113 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                        public final Object invoke() {
                                            return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                        }
                                    };
                                    $composer2.updateRememberedValue(value$iv113);
                                    it$iv3 = value$iv113;
                                } else {
                                    Object value$iv114 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                        public final Object invoke() {
                                            return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                        }
                                    };
                                    $composer2.updateRememberedValue(value$iv114);
                                    it$iv3 = value$iv114;
                                }
                                $composer2.endReplaceGroup();
                                RowActionButton(share9, strStringResource12, (Function0) it$iv3, $composer2, 0);
                                $composer2.endReplaceGroup();
                            } else {
                                str = "CC(remember):FileBrowserScreen.kt#9igjgp";
                            }
                            Object value$iv115 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda22
                                public final Object invoke() {
                                    return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$55$lambda$54$lambda$53(menuExpanded$delegate);
                                }
                            };
                            $composer4.updateRememberedValue(value$iv115);
                            it$iv2 = value$iv115;
                            $composer4.endReplaceGroup();
                            Intrinsics.checkNotNull(absolutePath);
                            FileRowMenu(zFileItemRow$lambda$49, (Function0) it$iv2, item, absolutePath, isHtml, function1, function2, $composer4, (($dirty2 << 6) & 3670016) | (($dirty2 << 6) & 896) | (($dirty2 << 6) & 458752));
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            $composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ImageVector share10 = ShareKt.getShare(Icons.Filled.INSTANCE);
                            $composer2 = $composer4;
                            String strStringResource13 = StringResources_androidKt.stringResource(R.string.filepreview_share, $composer2, 0);
                            $composer2.startReplaceGroup(1345904858);
                            str2 = str;
                            ComposerKt.sourceInformation($composer2, str2);
                            $composer3 = $composer4;
                            invalid$iv4 = $composer3.changedInstance(context) | (($dirty2 & 14) == 4);
                            it$iv3 = $composer2.rememberedValue();
                            if (invalid$iv4) {
                                Object value$iv116 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                    public final Object invoke() {
                                        return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv116);
                                it$iv3 = value$iv116;
                            } else {
                                Object value$iv117 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                    public final Object invoke() {
                                        return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv117);
                                it$iv3 = value$iv117;
                            }
                            $composer2.endReplaceGroup();
                            RowActionButton(share10, strStringResource13, (Function0) it$iv3, $composer2, 0);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer$iv = $composer4;
                        }
                        value$iv = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda21
                            public final Object invoke() {
                                return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$55$lambda$52$lambda$51(menuExpanded$delegate);
                            }
                        };
                        $composer4.updateRememberedValue(value$iv);
                        $composer4.endReplaceGroup();
                        RowActionButton(moreVert3, strStringResource11, (Function0) value$iv, $composer4, 0);
                        boolean zFileItemRow$lambda$410 = FileItemRow$lambda$44(menuExpanded$delegate);
                        $composer4.startReplaceGroup(1446280789);
                        ComposerKt.sourceInformation($composer4, "CC(remember):FileBrowserScreen.kt#9igjgp");
                        invalid$iv3 = $composer4.changed(menuExpanded$delegate);
                        it$iv2 = $composer4.rememberedValue();
                        if (invalid$iv3) {
                            str = "CC(remember):FileBrowserScreen.kt#9igjgp";
                            if (it$iv2 == Composer.Companion.getEmpty()) {
                            }
                            $composer4.endReplaceGroup();
                            Intrinsics.checkNotNull(absolutePath);
                            FileRowMenu(zFileItemRow$lambda$410, (Function0) it$iv2, item, absolutePath, isHtml, function1, function2, $composer4, (($dirty2 << 6) & 3670016) | (($dirty2 << 6) & 896) | (($dirty2 << 6) & 458752));
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            $composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ImageVector share11 = ShareKt.getShare(Icons.Filled.INSTANCE);
                            $composer2 = $composer4;
                            String strStringResource14 = StringResources_androidKt.stringResource(R.string.filepreview_share, $composer2, 0);
                            $composer2.startReplaceGroup(1345904858);
                            str2 = str;
                            ComposerKt.sourceInformation($composer2, str2);
                            $composer3 = $composer4;
                            invalid$iv4 = $composer3.changedInstance(context) | (($dirty2 & 14) == 4);
                            it$iv3 = $composer2.rememberedValue();
                            if (invalid$iv4) {
                                Object value$iv118 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                    public final Object invoke() {
                                        return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv118);
                                it$iv3 = value$iv118;
                            } else {
                                Object value$iv119 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                    public final Object invoke() {
                                        return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv119);
                                it$iv3 = value$iv119;
                            }
                            $composer2.endReplaceGroup();
                            RowActionButton(share11, strStringResource14, (Function0) it$iv3, $composer2, 0);
                            $composer2.endReplaceGroup();
                        } else {
                            str = "CC(remember):FileBrowserScreen.kt#9igjgp";
                        }
                        Object value$iv1110 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda22
                            public final Object invoke() {
                                return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$55$lambda$54$lambda$53(menuExpanded$delegate);
                            }
                        };
                        $composer4.updateRememberedValue(value$iv1110);
                        it$iv2 = value$iv1110;
                        $composer4.endReplaceGroup();
                        Intrinsics.checkNotNull(absolutePath);
                        FileRowMenu(zFileItemRow$lambda$410, (Function0) it$iv2, item, absolutePath, isHtml, function1, function2, $composer4, (($dirty2 << 6) & 3670016) | (($dirty2 << 6) & 896) | (($dirty2 << 6) & 458752));
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ImageVector share12 = ShareKt.getShare(Icons.Filled.INSTANCE);
                        $composer2 = $composer4;
                        String strStringResource15 = StringResources_androidKt.stringResource(R.string.filepreview_share, $composer2, 0);
                        $composer2.startReplaceGroup(1345904858);
                        str2 = str;
                        ComposerKt.sourceInformation($composer2, str2);
                        $composer3 = $composer4;
                        invalid$iv4 = $composer3.changedInstance(context) | (($dirty2 & 14) == 4);
                        it$iv3 = $composer2.rememberedValue();
                        if (invalid$iv4) {
                            Object value$iv1111 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                public final Object invoke() {
                                    return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv1111);
                            it$iv3 = value$iv1111;
                        } else {
                            Object value$iv1112 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                public final Object invoke() {
                                    return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv1112);
                            it$iv3 = value$iv1112;
                        }
                        $composer2.endReplaceGroup();
                        RowActionButton(share12, strStringResource15, (Function0) it$iv3, $composer2, 0);
                        $composer2.endReplaceGroup();
                    } else {
                        measurePolicy$iv3 = measurePolicy$iv2;
                        localMap$iv$iv4 = localMap$iv$iv3;
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv6);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                    int i17 = ($changed$iv$iv$iv6 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope5 = BoxScopeInstance.INSTANCE;
                    int i18 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1884714651, "C520@21811L48,521@21891L23,518@21703L230,525@22040L24,523@21950L340:FileBrowserScreen.kt#ov3rmr");
                    ImageVector moreVert4 = MoreVertKt.getMoreVert(Icons.Filled.INSTANCE);
                    String strStringResource16 = StringResources_androidKt.stringResource(R.string.filebrowser_more_action, $composer4, 0);
                    $composer4.startReplaceGroup(1446276020);
                    ComposerKt.sourceInformation($composer4, "CC(remember):FileBrowserScreen.kt#9igjgp");
                    invalid$iv2 = $composer4.changed(menuExpanded$delegate);
                    value$iv = $composer4.rememberedValue();
                    if (invalid$iv2) {
                        $composer$iv = $composer4;
                        if (value$iv == Composer.Companion.getEmpty()) {
                        }
                        $composer4.endReplaceGroup();
                        RowActionButton(moreVert4, strStringResource16, (Function0) value$iv, $composer4, 0);
                        boolean zFileItemRow$lambda$411 = FileItemRow$lambda$44(menuExpanded$delegate);
                        $composer4.startReplaceGroup(1446280789);
                        ComposerKt.sourceInformation($composer4, "CC(remember):FileBrowserScreen.kt#9igjgp");
                        invalid$iv3 = $composer4.changed(menuExpanded$delegate);
                        it$iv2 = $composer4.rememberedValue();
                        if (invalid$iv3) {
                            str = "CC(remember):FileBrowserScreen.kt#9igjgp";
                            if (it$iv2 == Composer.Companion.getEmpty()) {
                            }
                            $composer4.endReplaceGroup();
                            Intrinsics.checkNotNull(absolutePath);
                            FileRowMenu(zFileItemRow$lambda$411, (Function0) it$iv2, item, absolutePath, isHtml, function1, function2, $composer4, (($dirty2 << 6) & 3670016) | (($dirty2 << 6) & 896) | (($dirty2 << 6) & 458752));
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            $composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ImageVector share13 = ShareKt.getShare(Icons.Filled.INSTANCE);
                            $composer2 = $composer4;
                            String strStringResource17 = StringResources_androidKt.stringResource(R.string.filepreview_share, $composer2, 0);
                            $composer2.startReplaceGroup(1345904858);
                            str2 = str;
                            ComposerKt.sourceInformation($composer2, str2);
                            $composer3 = $composer4;
                            invalid$iv4 = $composer3.changedInstance(context) | (($dirty2 & 14) == 4);
                            it$iv3 = $composer2.rememberedValue();
                            if (invalid$iv4) {
                                Object value$iv1113 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                    public final Object invoke() {
                                        return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv1113);
                                it$iv3 = value$iv1113;
                            } else {
                                Object value$iv1114 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                    public final Object invoke() {
                                        return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv1114);
                                it$iv3 = value$iv1114;
                            }
                            $composer2.endReplaceGroup();
                            RowActionButton(share13, strStringResource17, (Function0) it$iv3, $composer2, 0);
                            $composer2.endReplaceGroup();
                        } else {
                            str = "CC(remember):FileBrowserScreen.kt#9igjgp";
                        }
                        Object value$iv1115 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda22
                            public final Object invoke() {
                                return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$55$lambda$54$lambda$53(menuExpanded$delegate);
                            }
                        };
                        $composer4.updateRememberedValue(value$iv1115);
                        it$iv2 = value$iv1115;
                        $composer4.endReplaceGroup();
                        Intrinsics.checkNotNull(absolutePath);
                        FileRowMenu(zFileItemRow$lambda$411, (Function0) it$iv2, item, absolutePath, isHtml, function1, function2, $composer4, (($dirty2 << 6) & 3670016) | (($dirty2 << 6) & 896) | (($dirty2 << 6) & 458752));
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ImageVector share14 = ShareKt.getShare(Icons.Filled.INSTANCE);
                        $composer2 = $composer4;
                        String strStringResource18 = StringResources_androidKt.stringResource(R.string.filepreview_share, $composer2, 0);
                        $composer2.startReplaceGroup(1345904858);
                        str2 = str;
                        ComposerKt.sourceInformation($composer2, str2);
                        $composer3 = $composer4;
                        invalid$iv4 = $composer3.changedInstance(context) | (($dirty2 & 14) == 4);
                        it$iv3 = $composer2.rememberedValue();
                        if (invalid$iv4) {
                            Object value$iv1116 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                public final Object invoke() {
                                    return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv1116);
                            it$iv3 = value$iv1116;
                        } else {
                            Object value$iv1117 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                public final Object invoke() {
                                    return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv1117);
                            it$iv3 = value$iv1117;
                        }
                        $composer2.endReplaceGroup();
                        RowActionButton(share14, strStringResource18, (Function0) it$iv3, $composer2, 0);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer$iv = $composer4;
                    }
                    value$iv = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda21
                        public final Object invoke() {
                            return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$55$lambda$52$lambda$51(menuExpanded$delegate);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv);
                    $composer4.endReplaceGroup();
                    RowActionButton(moreVert4, strStringResource16, (Function0) value$iv, $composer4, 0);
                    boolean zFileItemRow$lambda$412 = FileItemRow$lambda$44(menuExpanded$delegate);
                    $composer4.startReplaceGroup(1446280789);
                    ComposerKt.sourceInformation($composer4, "CC(remember):FileBrowserScreen.kt#9igjgp");
                    invalid$iv3 = $composer4.changed(menuExpanded$delegate);
                    it$iv2 = $composer4.rememberedValue();
                    if (invalid$iv3) {
                        str = "CC(remember):FileBrowserScreen.kt#9igjgp";
                        if (it$iv2 == Composer.Companion.getEmpty()) {
                        }
                        $composer4.endReplaceGroup();
                        Intrinsics.checkNotNull(absolutePath);
                        FileRowMenu(zFileItemRow$lambda$412, (Function0) it$iv2, item, absolutePath, isHtml, function1, function2, $composer4, (($dirty2 << 6) & 3670016) | (($dirty2 << 6) & 896) | (($dirty2 << 6) & 458752));
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ImageVector share15 = ShareKt.getShare(Icons.Filled.INSTANCE);
                        $composer2 = $composer4;
                        String strStringResource19 = StringResources_androidKt.stringResource(R.string.filepreview_share, $composer2, 0);
                        $composer2.startReplaceGroup(1345904858);
                        str2 = str;
                        ComposerKt.sourceInformation($composer2, str2);
                        $composer3 = $composer4;
                        invalid$iv4 = $composer3.changedInstance(context) | (($dirty2 & 14) == 4);
                        it$iv3 = $composer2.rememberedValue();
                        if (invalid$iv4) {
                            Object value$iv1118 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                public final Object invoke() {
                                    return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv1118);
                            it$iv3 = value$iv1118;
                        } else {
                            Object value$iv1119 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                public final Object invoke() {
                                    return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv1119);
                            it$iv3 = value$iv1119;
                        }
                        $composer2.endReplaceGroup();
                        RowActionButton(share15, strStringResource19, (Function0) it$iv3, $composer2, 0);
                        $composer2.endReplaceGroup();
                    } else {
                        str = "CC(remember):FileBrowserScreen.kt#9igjgp";
                    }
                    Object value$iv11110 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda22
                        public final Object invoke() {
                            return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$55$lambda$54$lambda$53(menuExpanded$delegate);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv11110);
                    it$iv2 = value$iv11110;
                    $composer4.endReplaceGroup();
                    Intrinsics.checkNotNull(absolutePath);
                    FileRowMenu(zFileItemRow$lambda$412, (Function0) it$iv2, item, absolutePath, isHtml, function1, function2, $composer4, (($dirty2 << 6) & 3670016) | (($dirty2 << 6) & 896) | (($dirty2 << 6) & 458752));
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ImageVector share16 = ShareKt.getShare(Icons.Filled.INSTANCE);
                    $composer2 = $composer4;
                    String strStringResource110 = StringResources_androidKt.stringResource(R.string.filepreview_share, $composer2, 0);
                    $composer2.startReplaceGroup(1345904858);
                    str2 = str;
                    ComposerKt.sourceInformation($composer2, str2);
                    $composer3 = $composer4;
                    invalid$iv4 = $composer3.changedInstance(context) | (($dirty2 & 14) == 4);
                    it$iv3 = $composer2.rememberedValue();
                    if (invalid$iv4) {
                        Object value$iv11111 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                            public final Object invoke() {
                                return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv11111);
                        it$iv3 = value$iv11111;
                    } else {
                        Object value$iv11112 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                            public final Object invoke() {
                                return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv11112);
                        it$iv3 = value$iv11112;
                    }
                    $composer2.endReplaceGroup();
                    RowActionButton(share16, strStringResource110, (Function0) it$iv3, $composer2, 0);
                    $composer2.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.startReplaceGroup(-588460342);
                ComposerKt.sourceInformation($composer4, "544@22736L24,542@22662L275");
                if (item.isDirectory()) {
                    boolean zFileItemRow$lambda$413 = FileItemRow$lambda$44(menuExpanded$delegate);
                    $composer4.startReplaceGroup(-588454697);
                    ComposerKt.sourceInformation($composer4, str2);
                    invalid$iv5 = $composer4.changed(menuExpanded$delegate);
                    it$iv4 = $composer4.rememberedValue();
                    if (invalid$iv5) {
                        Object value$iv21 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda24
                            public final Object invoke() {
                                return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$60$lambda$59(menuExpanded$delegate);
                            }
                        };
                        $composer4.updateRememberedValue(value$iv21);
                        it$iv4 = value$iv21;
                    } else {
                        Object value$iv22 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda24
                            public final Object invoke() {
                                return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$60$lambda$59(menuExpanded$delegate);
                            }
                        };
                        $composer4.updateRememberedValue(value$iv22);
                        it$iv4 = value$iv22;
                    }
                    $composer4.endReplaceGroup();
                    Intrinsics.checkNotNull(absolutePath);
                    FileRowMenu(zFileItemRow$lambda$413, (Function0) it$iv4, item, absolutePath, false, function1, function2, $composer4, (($dirty2 << 6) & 896) | 24576 | (($dirty2 << 6) & 458752) | (($dirty2 << 6) & 3670016));
                }
                $composer4.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i19 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope6 = BoxScopeInstance.INSTANCE;
            int i20 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -1065326699, "C473@19814L23,466@19504L3039:FileBrowserScreen.kt#ov3rmr");
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            $composer4.startReplaceGroup(-588548202);
            ComposerKt.sourceInformation($composer4, "CC(remember):FileBrowserScreen.kt#9igjgp");
            invalid$iv = $composer4.changed(menuExpanded$delegate);
            it$iv = $composer4.rememberedValue();
            if (!invalid$iv) {
            }
            Object value$iv23 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda20
                public final Object invoke() {
                    return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$48$lambda$47(menuExpanded$delegate);
                }
            };
            $composer4.updateRememberedValue(value$iv23);
            it$iv = value$iv23;
            $composer4.endReplaceGroup();
            isHtml = isHtml2;
            Modifier modifier$iv7 = PaddingKt.padding-qDBjuR0(ClickableKt.combinedClickable-hoGz1lA$default(modifierFillMaxWidth$default2, false, (String) null, (Role) null, (String) null, (Function0) it$iv, (Function0) null, false, (MutableInteractionSource) null, function0, 239, (Object) null), ROW_PADDING_H, Dp.constructor-impl(10), Dp.constructor-impl(8), Dp.constructor-impl(10));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv7 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
            localMap$iv$iv = $composer4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer4, modifier$iv7);
            factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                factory$iv$iv$iv3 = factory$iv$iv$iv2;
                $composer4.createNode(factory$iv$iv$iv3);
            } else {
                factory$iv$iv$iv3 = factory$iv$iv$iv2;
                $composer4.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer4);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                localMap$iv$iv2 = localMap$iv$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                int i110 = ($changed$iv$iv$iv7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i111 = ((384 >> 6) & 112) | 6;
                RowScope $this$FileItemRow_u24lambda_u2461_u24lambda_u24510 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer4, -1228998137, "C478@20011L87,480@20108L47,483@20249L864:FileBrowserScreen.kt#ov3rmr");
                FileIconTile(FileIconKind.INSTANCE.of(ext, item.isDirectory()), item.isSymlink(), $composer4, 0);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, ROW_TILE_GAP), $composer4, 6);
                Modifier modifier$iv8 = RowScope.weight$default($this$FileItemRow_u24lambda_u2461_u24lambda_u24510, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv9 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer4, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv8 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                CompositionLocalMap localMap$iv$iv8 = $composer4.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer4, modifier$iv8);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer4.startReusableNode();
                if ($composer4.getInserting()) {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer4.createNode(factory$iv$iv$iv5);
                } else {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer4.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer4);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv8 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv8);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                int i112 = ($changed$iv$iv$iv8 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                int i113 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, 1883331493, "C486@20380L10,484@20302L241:FileBrowserScreen.kt#ov3rmr");
                TextKt.Text--4IGK_g(item.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodyLarge(), $composer4, 196608, 3120, 55262);
                mtime = item.getFormattedDate();
                $composer4.startReplaceGroup(1446235157);
                ComposerKt.sourceInformation($composer4, "499@20944L10,500@21008L11,497@20842L247");
                if (item.isDirectory()) {
                    $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u2449 = CollectionsKt.createListBuilder();
                    if (item.isDirectory()) {
                        $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u24410 = $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u2449;
                        $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u24410.add(item.getFormattedSize());
                    } else {
                        $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u24410 = $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u2449;
                    }
                    if (mtime.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u24410.add(mtime);
                    }
                    List parts5 = CollectionsKt.build($this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u2449);
                    TextKt.Text--4IGK_g(CollectionsKt.joinToString$default(parts5, " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodySmall(), $composer4, 0, 3072, 57338);
                } else {
                    if (mtime.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u2449 = CollectionsKt.createListBuilder();
                        if (item.isDirectory()) {
                            $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u24410 = $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u2449;
                            $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u24410.add(item.getFormattedSize());
                        } else {
                            $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u24410 = $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u2449;
                        }
                        if (mtime.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u24410.add(mtime);
                        }
                        List parts6 = CollectionsKt.build($this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u2449);
                        TextKt.Text--4IGK_g(CollectionsKt.joinToString$default(parts6, " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodySmall(), $composer4, 0, 3072, 57338);
                    }
                }
                $composer4.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                if (item.isDirectory()) {
                    $composer4.startReplaceGroup(-1227939612);
                    ComposerKt.sourceInformation($composer4, "512@21457L11,508@21240L279");
                    IconKt.Icon-ww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.size-3ABfNKs(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, Dp.constructor-impl(8), 0.0f, 11, (Object) null), Dp.constructor-impl(22)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer4, 432, 0);
                    $composer4.endReplaceGroup();
                    $composer3 = $composer4;
                    str2 = "CC(remember):FileBrowserScreen.kt#9igjgp";
                    $composer2 = $composer4;
                } else {
                    $composer4.startReplaceGroup(-1227533574);
                    ComposerKt.sourceInformation($composer4, "517@21681L623,535@22414L42,536@22484L28,533@22317L210");
                    ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Modifier modifier$iv9 = Modifier.Companion;
                    Alignment contentAlignment$iv4 = Alignment.Companion.getTopStart();
                    measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
                    int $changed$iv$iv9 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                    localMap$iv$iv3 = $composer4.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer4, modifier$iv9);
                    factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        $composer4.createNode(factory$iv$iv$iv6);
                    } else {
                        $composer4.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer4);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv9 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        measurePolicy$iv3 = measurePolicy$iv2;
                        localMap$iv$iv4 = localMap$iv$iv3;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                        int i114 = ($changed$iv$iv$iv9 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope7 = BoxScopeInstance.INSTANCE;
                        int i115 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, 1884714651, "C520@21811L48,521@21891L23,518@21703L230,525@22040L24,523@21950L340:FileBrowserScreen.kt#ov3rmr");
                        ImageVector moreVert5 = MoreVertKt.getMoreVert(Icons.Filled.INSTANCE);
                        String strStringResource111 = StringResources_androidKt.stringResource(R.string.filebrowser_more_action, $composer4, 0);
                        $composer4.startReplaceGroup(1446276020);
                        ComposerKt.sourceInformation($composer4, "CC(remember):FileBrowserScreen.kt#9igjgp");
                        invalid$iv2 = $composer4.changed(menuExpanded$delegate);
                        value$iv = $composer4.rememberedValue();
                        if (invalid$iv2) {
                            $composer$iv = $composer4;
                            if (value$iv == Composer.Companion.getEmpty()) {
                            }
                            $composer4.endReplaceGroup();
                            RowActionButton(moreVert5, strStringResource111, (Function0) value$iv, $composer4, 0);
                            boolean zFileItemRow$lambda$414 = FileItemRow$lambda$44(menuExpanded$delegate);
                            $composer4.startReplaceGroup(1446280789);
                            ComposerKt.sourceInformation($composer4, "CC(remember):FileBrowserScreen.kt#9igjgp");
                            invalid$iv3 = $composer4.changed(menuExpanded$delegate);
                            it$iv2 = $composer4.rememberedValue();
                            if (invalid$iv3) {
                                str = "CC(remember):FileBrowserScreen.kt#9igjgp";
                                if (it$iv2 == Composer.Companion.getEmpty()) {
                                }
                                $composer4.endReplaceGroup();
                                Intrinsics.checkNotNull(absolutePath);
                                FileRowMenu(zFileItemRow$lambda$414, (Function0) it$iv2, item, absolutePath, isHtml, function1, function2, $composer4, (($dirty2 << 6) & 3670016) | (($dirty2 << 6) & 896) | (($dirty2 << 6) & 458752));
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                                $composer4.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ImageVector share17 = ShareKt.getShare(Icons.Filled.INSTANCE);
                                $composer2 = $composer4;
                                String strStringResource112 = StringResources_androidKt.stringResource(R.string.filepreview_share, $composer2, 0);
                                $composer2.startReplaceGroup(1345904858);
                                str2 = str;
                                ComposerKt.sourceInformation($composer2, str2);
                                $composer3 = $composer4;
                                invalid$iv4 = $composer3.changedInstance(context) | (($dirty2 & 14) == 4);
                                it$iv3 = $composer2.rememberedValue();
                                if (invalid$iv4) {
                                    Object value$iv11113 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                        public final Object invoke() {
                                            return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                        }
                                    };
                                    $composer2.updateRememberedValue(value$iv11113);
                                    it$iv3 = value$iv11113;
                                } else {
                                    Object value$iv11114 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                        public final Object invoke() {
                                            return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                        }
                                    };
                                    $composer2.updateRememberedValue(value$iv11114);
                                    it$iv3 = value$iv11114;
                                }
                                $composer2.endReplaceGroup();
                                RowActionButton(share17, strStringResource112, (Function0) it$iv3, $composer2, 0);
                                $composer2.endReplaceGroup();
                            } else {
                                str = "CC(remember):FileBrowserScreen.kt#9igjgp";
                            }
                            Object value$iv11115 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda22
                                public final Object invoke() {
                                    return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$55$lambda$54$lambda$53(menuExpanded$delegate);
                                }
                            };
                            $composer4.updateRememberedValue(value$iv11115);
                            it$iv2 = value$iv11115;
                            $composer4.endReplaceGroup();
                            Intrinsics.checkNotNull(absolutePath);
                            FileRowMenu(zFileItemRow$lambda$414, (Function0) it$iv2, item, absolutePath, isHtml, function1, function2, $composer4, (($dirty2 << 6) & 3670016) | (($dirty2 << 6) & 896) | (($dirty2 << 6) & 458752));
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            $composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ImageVector share18 = ShareKt.getShare(Icons.Filled.INSTANCE);
                            $composer2 = $composer4;
                            String strStringResource113 = StringResources_androidKt.stringResource(R.string.filepreview_share, $composer2, 0);
                            $composer2.startReplaceGroup(1345904858);
                            str2 = str;
                            ComposerKt.sourceInformation($composer2, str2);
                            $composer3 = $composer4;
                            invalid$iv4 = $composer3.changedInstance(context) | (($dirty2 & 14) == 4);
                            it$iv3 = $composer2.rememberedValue();
                            if (invalid$iv4) {
                                Object value$iv11116 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                    public final Object invoke() {
                                        return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv11116);
                                it$iv3 = value$iv11116;
                            } else {
                                Object value$iv11117 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                    public final Object invoke() {
                                        return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv11117);
                                it$iv3 = value$iv11117;
                            }
                            $composer2.endReplaceGroup();
                            RowActionButton(share18, strStringResource113, (Function0) it$iv3, $composer2, 0);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer$iv = $composer4;
                        }
                        value$iv = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda21
                            public final Object invoke() {
                                return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$55$lambda$52$lambda$51(menuExpanded$delegate);
                            }
                        };
                        $composer4.updateRememberedValue(value$iv);
                        $composer4.endReplaceGroup();
                        RowActionButton(moreVert5, strStringResource111, (Function0) value$iv, $composer4, 0);
                        boolean zFileItemRow$lambda$415 = FileItemRow$lambda$44(menuExpanded$delegate);
                        $composer4.startReplaceGroup(1446280789);
                        ComposerKt.sourceInformation($composer4, "CC(remember):FileBrowserScreen.kt#9igjgp");
                        invalid$iv3 = $composer4.changed(menuExpanded$delegate);
                        it$iv2 = $composer4.rememberedValue();
                        if (invalid$iv3) {
                            str = "CC(remember):FileBrowserScreen.kt#9igjgp";
                            if (it$iv2 == Composer.Companion.getEmpty()) {
                            }
                            $composer4.endReplaceGroup();
                            Intrinsics.checkNotNull(absolutePath);
                            FileRowMenu(zFileItemRow$lambda$415, (Function0) it$iv2, item, absolutePath, isHtml, function1, function2, $composer4, (($dirty2 << 6) & 3670016) | (($dirty2 << 6) & 896) | (($dirty2 << 6) & 458752));
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            $composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ImageVector share19 = ShareKt.getShare(Icons.Filled.INSTANCE);
                            $composer2 = $composer4;
                            String strStringResource114 = StringResources_androidKt.stringResource(R.string.filepreview_share, $composer2, 0);
                            $composer2.startReplaceGroup(1345904858);
                            str2 = str;
                            ComposerKt.sourceInformation($composer2, str2);
                            $composer3 = $composer4;
                            invalid$iv4 = $composer3.changedInstance(context) | (($dirty2 & 14) == 4);
                            it$iv3 = $composer2.rememberedValue();
                            if (invalid$iv4) {
                                Object value$iv11118 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                    public final Object invoke() {
                                        return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv11118);
                                it$iv3 = value$iv11118;
                            } else {
                                Object value$iv11119 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                    public final Object invoke() {
                                        return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv11119);
                                it$iv3 = value$iv11119;
                            }
                            $composer2.endReplaceGroup();
                            RowActionButton(share19, strStringResource114, (Function0) it$iv3, $composer2, 0);
                            $composer2.endReplaceGroup();
                        } else {
                            str = "CC(remember):FileBrowserScreen.kt#9igjgp";
                        }
                        Object value$iv111110 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda22
                            public final Object invoke() {
                                return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$55$lambda$54$lambda$53(menuExpanded$delegate);
                            }
                        };
                        $composer4.updateRememberedValue(value$iv111110);
                        it$iv2 = value$iv111110;
                        $composer4.endReplaceGroup();
                        Intrinsics.checkNotNull(absolutePath);
                        FileRowMenu(zFileItemRow$lambda$415, (Function0) it$iv2, item, absolutePath, isHtml, function1, function2, $composer4, (($dirty2 << 6) & 3670016) | (($dirty2 << 6) & 896) | (($dirty2 << 6) & 458752));
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ImageVector share110 = ShareKt.getShare(Icons.Filled.INSTANCE);
                        $composer2 = $composer4;
                        String strStringResource115 = StringResources_androidKt.stringResource(R.string.filepreview_share, $composer2, 0);
                        $composer2.startReplaceGroup(1345904858);
                        str2 = str;
                        ComposerKt.sourceInformation($composer2, str2);
                        $composer3 = $composer4;
                        invalid$iv4 = $composer3.changedInstance(context) | (($dirty2 & 14) == 4);
                        it$iv3 = $composer2.rememberedValue();
                        if (invalid$iv4) {
                            Object value$iv111111 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                public final Object invoke() {
                                    return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv111111);
                            it$iv3 = value$iv111111;
                        } else {
                            Object value$iv111112 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                public final Object invoke() {
                                    return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv111112);
                            it$iv3 = value$iv111112;
                        }
                        $composer2.endReplaceGroup();
                        RowActionButton(share110, strStringResource115, (Function0) it$iv3, $composer2, 0);
                        $composer2.endReplaceGroup();
                    } else {
                        measurePolicy$iv3 = measurePolicy$iv2;
                        localMap$iv$iv4 = localMap$iv$iv3;
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv9);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                    int i116 = ($changed$iv$iv$iv9 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope8 = BoxScopeInstance.INSTANCE;
                    int i117 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1884714651, "C520@21811L48,521@21891L23,518@21703L230,525@22040L24,523@21950L340:FileBrowserScreen.kt#ov3rmr");
                    ImageVector moreVert6 = MoreVertKt.getMoreVert(Icons.Filled.INSTANCE);
                    String strStringResource116 = StringResources_androidKt.stringResource(R.string.filebrowser_more_action, $composer4, 0);
                    $composer4.startReplaceGroup(1446276020);
                    ComposerKt.sourceInformation($composer4, "CC(remember):FileBrowserScreen.kt#9igjgp");
                    invalid$iv2 = $composer4.changed(menuExpanded$delegate);
                    value$iv = $composer4.rememberedValue();
                    if (invalid$iv2) {
                        $composer$iv = $composer4;
                        if (value$iv == Composer.Companion.getEmpty()) {
                        }
                        $composer4.endReplaceGroup();
                        RowActionButton(moreVert6, strStringResource116, (Function0) value$iv, $composer4, 0);
                        boolean zFileItemRow$lambda$416 = FileItemRow$lambda$44(menuExpanded$delegate);
                        $composer4.startReplaceGroup(1446280789);
                        ComposerKt.sourceInformation($composer4, "CC(remember):FileBrowserScreen.kt#9igjgp");
                        invalid$iv3 = $composer4.changed(menuExpanded$delegate);
                        it$iv2 = $composer4.rememberedValue();
                        if (invalid$iv3) {
                            str = "CC(remember):FileBrowserScreen.kt#9igjgp";
                            if (it$iv2 == Composer.Companion.getEmpty()) {
                            }
                            $composer4.endReplaceGroup();
                            Intrinsics.checkNotNull(absolutePath);
                            FileRowMenu(zFileItemRow$lambda$416, (Function0) it$iv2, item, absolutePath, isHtml, function1, function2, $composer4, (($dirty2 << 6) & 3670016) | (($dirty2 << 6) & 896) | (($dirty2 << 6) & 458752));
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            $composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ImageVector share111 = ShareKt.getShare(Icons.Filled.INSTANCE);
                            $composer2 = $composer4;
                            String strStringResource117 = StringResources_androidKt.stringResource(R.string.filepreview_share, $composer2, 0);
                            $composer2.startReplaceGroup(1345904858);
                            str2 = str;
                            ComposerKt.sourceInformation($composer2, str2);
                            $composer3 = $composer4;
                            invalid$iv4 = $composer3.changedInstance(context) | (($dirty2 & 14) == 4);
                            it$iv3 = $composer2.rememberedValue();
                            if (invalid$iv4) {
                                Object value$iv111113 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                    public final Object invoke() {
                                        return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv111113);
                                it$iv3 = value$iv111113;
                            } else {
                                Object value$iv111114 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                    public final Object invoke() {
                                        return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv111114);
                                it$iv3 = value$iv111114;
                            }
                            $composer2.endReplaceGroup();
                            RowActionButton(share111, strStringResource117, (Function0) it$iv3, $composer2, 0);
                            $composer2.endReplaceGroup();
                        } else {
                            str = "CC(remember):FileBrowserScreen.kt#9igjgp";
                        }
                        Object value$iv111115 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda22
                            public final Object invoke() {
                                return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$55$lambda$54$lambda$53(menuExpanded$delegate);
                            }
                        };
                        $composer4.updateRememberedValue(value$iv111115);
                        it$iv2 = value$iv111115;
                        $composer4.endReplaceGroup();
                        Intrinsics.checkNotNull(absolutePath);
                        FileRowMenu(zFileItemRow$lambda$416, (Function0) it$iv2, item, absolutePath, isHtml, function1, function2, $composer4, (($dirty2 << 6) & 3670016) | (($dirty2 << 6) & 896) | (($dirty2 << 6) & 458752));
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ImageVector share112 = ShareKt.getShare(Icons.Filled.INSTANCE);
                        $composer2 = $composer4;
                        String strStringResource118 = StringResources_androidKt.stringResource(R.string.filepreview_share, $composer2, 0);
                        $composer2.startReplaceGroup(1345904858);
                        str2 = str;
                        ComposerKt.sourceInformation($composer2, str2);
                        $composer3 = $composer4;
                        invalid$iv4 = $composer3.changedInstance(context) | (($dirty2 & 14) == 4);
                        it$iv3 = $composer2.rememberedValue();
                        if (invalid$iv4) {
                            Object value$iv111116 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                public final Object invoke() {
                                    return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv111116);
                            it$iv3 = value$iv111116;
                        } else {
                            Object value$iv111117 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                public final Object invoke() {
                                    return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv111117);
                            it$iv3 = value$iv111117;
                        }
                        $composer2.endReplaceGroup();
                        RowActionButton(share112, strStringResource118, (Function0) it$iv3, $composer2, 0);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer$iv = $composer4;
                    }
                    value$iv = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda21
                        public final Object invoke() {
                            return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$55$lambda$52$lambda$51(menuExpanded$delegate);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv);
                    $composer4.endReplaceGroup();
                    RowActionButton(moreVert6, strStringResource116, (Function0) value$iv, $composer4, 0);
                    boolean zFileItemRow$lambda$417 = FileItemRow$lambda$44(menuExpanded$delegate);
                    $composer4.startReplaceGroup(1446280789);
                    ComposerKt.sourceInformation($composer4, "CC(remember):FileBrowserScreen.kt#9igjgp");
                    invalid$iv3 = $composer4.changed(menuExpanded$delegate);
                    it$iv2 = $composer4.rememberedValue();
                    if (invalid$iv3) {
                        str = "CC(remember):FileBrowserScreen.kt#9igjgp";
                        if (it$iv2 == Composer.Companion.getEmpty()) {
                        }
                        $composer4.endReplaceGroup();
                        Intrinsics.checkNotNull(absolutePath);
                        FileRowMenu(zFileItemRow$lambda$417, (Function0) it$iv2, item, absolutePath, isHtml, function1, function2, $composer4, (($dirty2 << 6) & 3670016) | (($dirty2 << 6) & 896) | (($dirty2 << 6) & 458752));
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ImageVector share113 = ShareKt.getShare(Icons.Filled.INSTANCE);
                        $composer2 = $composer4;
                        String strStringResource119 = StringResources_androidKt.stringResource(R.string.filepreview_share, $composer2, 0);
                        $composer2.startReplaceGroup(1345904858);
                        str2 = str;
                        ComposerKt.sourceInformation($composer2, str2);
                        $composer3 = $composer4;
                        invalid$iv4 = $composer3.changedInstance(context) | (($dirty2 & 14) == 4);
                        it$iv3 = $composer2.rememberedValue();
                        if (invalid$iv4) {
                            Object value$iv111118 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                public final Object invoke() {
                                    return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv111118);
                            it$iv3 = value$iv111118;
                        } else {
                            Object value$iv111119 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                public final Object invoke() {
                                    return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv111119);
                            it$iv3 = value$iv111119;
                        }
                        $composer2.endReplaceGroup();
                        RowActionButton(share113, strStringResource119, (Function0) it$iv3, $composer2, 0);
                        $composer2.endReplaceGroup();
                    } else {
                        str = "CC(remember):FileBrowserScreen.kt#9igjgp";
                    }
                    Object value$iv1111110 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda22
                        public final Object invoke() {
                            return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$55$lambda$54$lambda$53(menuExpanded$delegate);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv1111110);
                    it$iv2 = value$iv1111110;
                    $composer4.endReplaceGroup();
                    Intrinsics.checkNotNull(absolutePath);
                    FileRowMenu(zFileItemRow$lambda$417, (Function0) it$iv2, item, absolutePath, isHtml, function1, function2, $composer4, (($dirty2 << 6) & 3670016) | (($dirty2 << 6) & 896) | (($dirty2 << 6) & 458752));
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ImageVector share114 = ShareKt.getShare(Icons.Filled.INSTANCE);
                    $composer2 = $composer4;
                    String strStringResource1110 = StringResources_androidKt.stringResource(R.string.filepreview_share, $composer2, 0);
                    $composer2.startReplaceGroup(1345904858);
                    str2 = str;
                    ComposerKt.sourceInformation($composer2, str2);
                    $composer3 = $composer4;
                    invalid$iv4 = $composer3.changedInstance(context) | (($dirty2 & 14) == 4);
                    it$iv3 = $composer2.rememberedValue();
                    if (invalid$iv4) {
                        Object value$iv1111111 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                            public final Object invoke() {
                                return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv1111111);
                        it$iv3 = value$iv1111111;
                    } else {
                        Object value$iv1111112 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                            public final Object invoke() {
                                return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv1111112);
                        it$iv3 = value$iv1111112;
                    }
                    $composer2.endReplaceGroup();
                    RowActionButton(share114, strStringResource1110, (Function0) it$iv3, $composer2, 0);
                    $composer2.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.startReplaceGroup(-588460342);
                ComposerKt.sourceInformation($composer4, "544@22736L24,542@22662L275");
                if (item.isDirectory()) {
                    boolean zFileItemRow$lambda$418 = FileItemRow$lambda$44(menuExpanded$delegate);
                    $composer4.startReplaceGroup(-588454697);
                    ComposerKt.sourceInformation($composer4, str2);
                    invalid$iv5 = $composer4.changed(menuExpanded$delegate);
                    it$iv4 = $composer4.rememberedValue();
                    if (invalid$iv5) {
                        Object value$iv24 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda24
                            public final Object invoke() {
                                return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$60$lambda$59(menuExpanded$delegate);
                            }
                        };
                        $composer4.updateRememberedValue(value$iv24);
                        it$iv4 = value$iv24;
                    } else {
                        Object value$iv25 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda24
                            public final Object invoke() {
                                return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$60$lambda$59(menuExpanded$delegate);
                            }
                        };
                        $composer4.updateRememberedValue(value$iv25);
                        it$iv4 = value$iv25;
                    }
                    $composer4.endReplaceGroup();
                    Intrinsics.checkNotNull(absolutePath);
                    FileRowMenu(zFileItemRow$lambda$418, (Function0) it$iv4, item, absolutePath, false, function1, function2, $composer4, (($dirty2 << 6) & 896) | 24576 | (($dirty2 << 6) & 458752) | (($dirty2 << 6) & 3670016));
                }
                $composer4.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                localMap$iv$iv2 = localMap$iv$iv;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv7);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
            int i118 = ($changed$iv$iv$iv7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i119 = ((384 >> 6) & 112) | 6;
            RowScope $this$FileItemRow_u24lambda_u2461_u24lambda_u24511 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer4, -1228998137, "C478@20011L87,480@20108L47,483@20249L864:FileBrowserScreen.kt#ov3rmr");
            FileIconTile(FileIconKind.INSTANCE.of(ext, item.isDirectory()), item.isSymlink(), $composer4, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, ROW_TILE_GAP), $composer4, 6);
            Modifier modifier$iv10 = RowScope.weight$default($this$FileItemRow_u24lambda_u2461_u24lambda_u24511, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv10 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer4, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv10 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
            CompositionLocalMap localMap$iv$iv9 = $composer4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer4, modifier$iv10);
            factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                factory$iv$iv$iv5 = factory$iv$iv$iv4;
                $composer4.createNode(factory$iv$iv$iv5);
            } else {
                factory$iv$iv$iv5 = factory$iv$iv$iv4;
                $composer4.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer4);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv10 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv10);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
            int i1110 = ($changed$iv$iv$iv10 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
            int i1111 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, 1883331493, "C486@20380L10,484@20302L241:FileBrowserScreen.kt#ov3rmr");
            TextKt.Text--4IGK_g(item.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodyLarge(), $composer4, 196608, 3120, 55262);
            mtime = item.getFormattedDate();
            $composer4.startReplaceGroup(1446235157);
            ComposerKt.sourceInformation($composer4, "499@20944L10,500@21008L11,497@20842L247");
            if (item.isDirectory()) {
                $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u2449 = CollectionsKt.createListBuilder();
                if (item.isDirectory()) {
                    $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u24410 = $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u2449;
                    $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u24410.add(item.getFormattedSize());
                } else {
                    $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u24410 = $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u2449;
                }
                if (mtime.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u24410.add(mtime);
                }
                List parts7 = CollectionsKt.build($this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u2449);
                TextKt.Text--4IGK_g(CollectionsKt.joinToString$default(parts7, " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodySmall(), $composer4, 0, 3072, 57338);
            } else {
                if (mtime.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u2449 = CollectionsKt.createListBuilder();
                    if (item.isDirectory()) {
                        $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u24410 = $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u2449;
                        $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u24410.add(item.getFormattedSize());
                    } else {
                        $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u24410 = $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u2449;
                    }
                    if (mtime.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        $this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u24410.add(mtime);
                    }
                    List parts8 = CollectionsKt.build($this$FileItemRow_u24lambda_u2461_u24lambda_u2458_u24lambda_u2450_u24lambda_u2449);
                    TextKt.Text--4IGK_g(CollectionsKt.joinToString$default(parts8, " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodySmall(), $composer4, 0, 3072, 57338);
                }
            }
            $composer4.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            if (item.isDirectory()) {
                $composer4.startReplaceGroup(-1227939612);
                ComposerKt.sourceInformation($composer4, "512@21457L11,508@21240L279");
                IconKt.Icon-ww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.size-3ABfNKs(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, Dp.constructor-impl(8), 0.0f, 11, (Object) null), Dp.constructor-impl(22)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer4, 432, 0);
                $composer4.endReplaceGroup();
                $composer3 = $composer4;
                str2 = "CC(remember):FileBrowserScreen.kt#9igjgp";
                $composer2 = $composer4;
            } else {
                $composer4.startReplaceGroup(-1227533574);
                ComposerKt.sourceInformation($composer4, "517@21681L623,535@22414L42,536@22484L28,533@22317L210");
                ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Modifier modifier$iv11 = Modifier.Companion;
                Alignment contentAlignment$iv5 = Alignment.Companion.getTopStart();
                measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, false);
                int $changed$iv$iv11 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                localMap$iv$iv3 = $composer4.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer4, modifier$iv11);
                factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer4.startReusableNode();
                if ($composer4.getInserting()) {
                    $composer4.createNode(factory$iv$iv$iv6);
                } else {
                    $composer4.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer4);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv11 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    measurePolicy$iv3 = measurePolicy$iv2;
                    localMap$iv$iv4 = localMap$iv$iv3;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
                    int i1112 = ($changed$iv$iv$iv11 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope9 = BoxScopeInstance.INSTANCE;
                    int i1113 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1884714651, "C520@21811L48,521@21891L23,518@21703L230,525@22040L24,523@21950L340:FileBrowserScreen.kt#ov3rmr");
                    ImageVector moreVert7 = MoreVertKt.getMoreVert(Icons.Filled.INSTANCE);
                    String strStringResource1111 = StringResources_androidKt.stringResource(R.string.filebrowser_more_action, $composer4, 0);
                    $composer4.startReplaceGroup(1446276020);
                    ComposerKt.sourceInformation($composer4, "CC(remember):FileBrowserScreen.kt#9igjgp");
                    invalid$iv2 = $composer4.changed(menuExpanded$delegate);
                    value$iv = $composer4.rememberedValue();
                    if (invalid$iv2) {
                        $composer$iv = $composer4;
                        if (value$iv == Composer.Companion.getEmpty()) {
                        }
                        $composer4.endReplaceGroup();
                        RowActionButton(moreVert7, strStringResource1111, (Function0) value$iv, $composer4, 0);
                        boolean zFileItemRow$lambda$419 = FileItemRow$lambda$44(menuExpanded$delegate);
                        $composer4.startReplaceGroup(1446280789);
                        ComposerKt.sourceInformation($composer4, "CC(remember):FileBrowserScreen.kt#9igjgp");
                        invalid$iv3 = $composer4.changed(menuExpanded$delegate);
                        it$iv2 = $composer4.rememberedValue();
                        if (invalid$iv3) {
                            str = "CC(remember):FileBrowserScreen.kt#9igjgp";
                            if (it$iv2 == Composer.Companion.getEmpty()) {
                            }
                            $composer4.endReplaceGroup();
                            Intrinsics.checkNotNull(absolutePath);
                            FileRowMenu(zFileItemRow$lambda$419, (Function0) it$iv2, item, absolutePath, isHtml, function1, function2, $composer4, (($dirty2 << 6) & 3670016) | (($dirty2 << 6) & 896) | (($dirty2 << 6) & 458752));
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            $composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ImageVector share115 = ShareKt.getShare(Icons.Filled.INSTANCE);
                            $composer2 = $composer4;
                            String strStringResource1112 = StringResources_androidKt.stringResource(R.string.filepreview_share, $composer2, 0);
                            $composer2.startReplaceGroup(1345904858);
                            str2 = str;
                            ComposerKt.sourceInformation($composer2, str2);
                            $composer3 = $composer4;
                            invalid$iv4 = $composer3.changedInstance(context) | (($dirty2 & 14) == 4);
                            it$iv3 = $composer2.rememberedValue();
                            if (invalid$iv4) {
                                Object value$iv1111113 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                    public final Object invoke() {
                                        return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv1111113);
                                it$iv3 = value$iv1111113;
                            } else {
                                Object value$iv1111114 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                    public final Object invoke() {
                                        return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv1111114);
                                it$iv3 = value$iv1111114;
                            }
                            $composer2.endReplaceGroup();
                            RowActionButton(share115, strStringResource1112, (Function0) it$iv3, $composer2, 0);
                            $composer2.endReplaceGroup();
                        } else {
                            str = "CC(remember):FileBrowserScreen.kt#9igjgp";
                        }
                        Object value$iv1111115 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda22
                            public final Object invoke() {
                                return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$55$lambda$54$lambda$53(menuExpanded$delegate);
                            }
                        };
                        $composer4.updateRememberedValue(value$iv1111115);
                        it$iv2 = value$iv1111115;
                        $composer4.endReplaceGroup();
                        Intrinsics.checkNotNull(absolutePath);
                        FileRowMenu(zFileItemRow$lambda$419, (Function0) it$iv2, item, absolutePath, isHtml, function1, function2, $composer4, (($dirty2 << 6) & 3670016) | (($dirty2 << 6) & 896) | (($dirty2 << 6) & 458752));
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ImageVector share116 = ShareKt.getShare(Icons.Filled.INSTANCE);
                        $composer2 = $composer4;
                        String strStringResource1113 = StringResources_androidKt.stringResource(R.string.filepreview_share, $composer2, 0);
                        $composer2.startReplaceGroup(1345904858);
                        str2 = str;
                        ComposerKt.sourceInformation($composer2, str2);
                        $composer3 = $composer4;
                        invalid$iv4 = $composer3.changedInstance(context) | (($dirty2 & 14) == 4);
                        it$iv3 = $composer2.rememberedValue();
                        if (invalid$iv4) {
                            Object value$iv1111116 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                public final Object invoke() {
                                    return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv1111116);
                            it$iv3 = value$iv1111116;
                        } else {
                            Object value$iv1111117 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                public final Object invoke() {
                                    return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv1111117);
                            it$iv3 = value$iv1111117;
                        }
                        $composer2.endReplaceGroup();
                        RowActionButton(share116, strStringResource1113, (Function0) it$iv3, $composer2, 0);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer$iv = $composer4;
                    }
                    value$iv = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda21
                        public final Object invoke() {
                            return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$55$lambda$52$lambda$51(menuExpanded$delegate);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv);
                    $composer4.endReplaceGroup();
                    RowActionButton(moreVert7, strStringResource1111, (Function0) value$iv, $composer4, 0);
                    boolean zFileItemRow$lambda$4110 = FileItemRow$lambda$44(menuExpanded$delegate);
                    $composer4.startReplaceGroup(1446280789);
                    ComposerKt.sourceInformation($composer4, "CC(remember):FileBrowserScreen.kt#9igjgp");
                    invalid$iv3 = $composer4.changed(menuExpanded$delegate);
                    it$iv2 = $composer4.rememberedValue();
                    if (invalid$iv3) {
                        str = "CC(remember):FileBrowserScreen.kt#9igjgp";
                        if (it$iv2 == Composer.Companion.getEmpty()) {
                        }
                        $composer4.endReplaceGroup();
                        Intrinsics.checkNotNull(absolutePath);
                        FileRowMenu(zFileItemRow$lambda$4110, (Function0) it$iv2, item, absolutePath, isHtml, function1, function2, $composer4, (($dirty2 << 6) & 3670016) | (($dirty2 << 6) & 896) | (($dirty2 << 6) & 458752));
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ImageVector share117 = ShareKt.getShare(Icons.Filled.INSTANCE);
                        $composer2 = $composer4;
                        String strStringResource1114 = StringResources_androidKt.stringResource(R.string.filepreview_share, $composer2, 0);
                        $composer2.startReplaceGroup(1345904858);
                        str2 = str;
                        ComposerKt.sourceInformation($composer2, str2);
                        $composer3 = $composer4;
                        invalid$iv4 = $composer3.changedInstance(context) | (($dirty2 & 14) == 4);
                        it$iv3 = $composer2.rememberedValue();
                        if (invalid$iv4) {
                            Object value$iv1111118 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                public final Object invoke() {
                                    return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv1111118);
                            it$iv3 = value$iv1111118;
                        } else {
                            Object value$iv1111119 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                public final Object invoke() {
                                    return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv1111119);
                            it$iv3 = value$iv1111119;
                        }
                        $composer2.endReplaceGroup();
                        RowActionButton(share117, strStringResource1114, (Function0) it$iv3, $composer2, 0);
                        $composer2.endReplaceGroup();
                    } else {
                        str = "CC(remember):FileBrowserScreen.kt#9igjgp";
                    }
                    Object value$iv11111110 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda22
                        public final Object invoke() {
                            return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$55$lambda$54$lambda$53(menuExpanded$delegate);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv11111110);
                    it$iv2 = value$iv11111110;
                    $composer4.endReplaceGroup();
                    Intrinsics.checkNotNull(absolutePath);
                    FileRowMenu(zFileItemRow$lambda$4110, (Function0) it$iv2, item, absolutePath, isHtml, function1, function2, $composer4, (($dirty2 << 6) & 3670016) | (($dirty2 << 6) & 896) | (($dirty2 << 6) & 458752));
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ImageVector share118 = ShareKt.getShare(Icons.Filled.INSTANCE);
                    $composer2 = $composer4;
                    String strStringResource1115 = StringResources_androidKt.stringResource(R.string.filepreview_share, $composer2, 0);
                    $composer2.startReplaceGroup(1345904858);
                    str2 = str;
                    ComposerKt.sourceInformation($composer2, str2);
                    $composer3 = $composer4;
                    invalid$iv4 = $composer3.changedInstance(context) | (($dirty2 & 14) == 4);
                    it$iv3 = $composer2.rememberedValue();
                    if (invalid$iv4) {
                        Object value$iv11111111 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                            public final Object invoke() {
                                return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv11111111);
                        it$iv3 = value$iv11111111;
                    } else {
                        Object value$iv11111112 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                            public final Object invoke() {
                                return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv11111112);
                        it$iv3 = value$iv11111112;
                    }
                    $composer2.endReplaceGroup();
                    RowActionButton(share118, strStringResource1115, (Function0) it$iv3, $composer2, 0);
                    $composer2.endReplaceGroup();
                } else {
                    measurePolicy$iv3 = measurePolicy$iv2;
                    localMap$iv$iv4 = localMap$iv$iv3;
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv11);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
                int i1114 = ($changed$iv$iv$iv11 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope10 = BoxScopeInstance.INSTANCE;
                int i1115 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, 1884714651, "C520@21811L48,521@21891L23,518@21703L230,525@22040L24,523@21950L340:FileBrowserScreen.kt#ov3rmr");
                ImageVector moreVert8 = MoreVertKt.getMoreVert(Icons.Filled.INSTANCE);
                String strStringResource1116 = StringResources_androidKt.stringResource(R.string.filebrowser_more_action, $composer4, 0);
                $composer4.startReplaceGroup(1446276020);
                ComposerKt.sourceInformation($composer4, "CC(remember):FileBrowserScreen.kt#9igjgp");
                invalid$iv2 = $composer4.changed(menuExpanded$delegate);
                value$iv = $composer4.rememberedValue();
                if (invalid$iv2) {
                    $composer$iv = $composer4;
                    if (value$iv == Composer.Companion.getEmpty()) {
                    }
                    $composer4.endReplaceGroup();
                    RowActionButton(moreVert8, strStringResource1116, (Function0) value$iv, $composer4, 0);
                    boolean zFileItemRow$lambda$4111 = FileItemRow$lambda$44(menuExpanded$delegate);
                    $composer4.startReplaceGroup(1446280789);
                    ComposerKt.sourceInformation($composer4, "CC(remember):FileBrowserScreen.kt#9igjgp");
                    invalid$iv3 = $composer4.changed(menuExpanded$delegate);
                    it$iv2 = $composer4.rememberedValue();
                    if (invalid$iv3) {
                        str = "CC(remember):FileBrowserScreen.kt#9igjgp";
                        if (it$iv2 == Composer.Companion.getEmpty()) {
                        }
                        $composer4.endReplaceGroup();
                        Intrinsics.checkNotNull(absolutePath);
                        FileRowMenu(zFileItemRow$lambda$4111, (Function0) it$iv2, item, absolutePath, isHtml, function1, function2, $composer4, (($dirty2 << 6) & 3670016) | (($dirty2 << 6) & 896) | (($dirty2 << 6) & 458752));
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ImageVector share119 = ShareKt.getShare(Icons.Filled.INSTANCE);
                        $composer2 = $composer4;
                        String strStringResource1117 = StringResources_androidKt.stringResource(R.string.filepreview_share, $composer2, 0);
                        $composer2.startReplaceGroup(1345904858);
                        str2 = str;
                        ComposerKt.sourceInformation($composer2, str2);
                        $composer3 = $composer4;
                        invalid$iv4 = $composer3.changedInstance(context) | (($dirty2 & 14) == 4);
                        it$iv3 = $composer2.rememberedValue();
                        if (invalid$iv4) {
                            Object value$iv11111113 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                public final Object invoke() {
                                    return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv11111113);
                            it$iv3 = value$iv11111113;
                        } else {
                            Object value$iv11111114 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                                public final Object invoke() {
                                    return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv11111114);
                            it$iv3 = value$iv11111114;
                        }
                        $composer2.endReplaceGroup();
                        RowActionButton(share119, strStringResource1117, (Function0) it$iv3, $composer2, 0);
                        $composer2.endReplaceGroup();
                    } else {
                        str = "CC(remember):FileBrowserScreen.kt#9igjgp";
                    }
                    Object value$iv11111115 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda22
                        public final Object invoke() {
                            return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$55$lambda$54$lambda$53(menuExpanded$delegate);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv11111115);
                    it$iv2 = value$iv11111115;
                    $composer4.endReplaceGroup();
                    Intrinsics.checkNotNull(absolutePath);
                    FileRowMenu(zFileItemRow$lambda$4111, (Function0) it$iv2, item, absolutePath, isHtml, function1, function2, $composer4, (($dirty2 << 6) & 3670016) | (($dirty2 << 6) & 896) | (($dirty2 << 6) & 458752));
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ImageVector share1110 = ShareKt.getShare(Icons.Filled.INSTANCE);
                    $composer2 = $composer4;
                    String strStringResource1118 = StringResources_androidKt.stringResource(R.string.filepreview_share, $composer2, 0);
                    $composer2.startReplaceGroup(1345904858);
                    str2 = str;
                    ComposerKt.sourceInformation($composer2, str2);
                    $composer3 = $composer4;
                    invalid$iv4 = $composer3.changedInstance(context) | (($dirty2 & 14) == 4);
                    it$iv3 = $composer2.rememberedValue();
                    if (invalid$iv4) {
                        Object value$iv11111116 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                            public final Object invoke() {
                                return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv11111116);
                        it$iv3 = value$iv11111116;
                    } else {
                        Object value$iv11111117 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                            public final Object invoke() {
                                return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv11111117);
                        it$iv3 = value$iv11111117;
                    }
                    $composer2.endReplaceGroup();
                    RowActionButton(share1110, strStringResource1118, (Function0) it$iv3, $composer2, 0);
                    $composer2.endReplaceGroup();
                } else {
                    $composer$iv = $composer4;
                }
                value$iv = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda21
                    public final Object invoke() {
                        return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$55$lambda$52$lambda$51(menuExpanded$delegate);
                    }
                };
                $composer4.updateRememberedValue(value$iv);
                $composer4.endReplaceGroup();
                RowActionButton(moreVert8, strStringResource1116, (Function0) value$iv, $composer4, 0);
                boolean zFileItemRow$lambda$4112 = FileItemRow$lambda$44(menuExpanded$delegate);
                $composer4.startReplaceGroup(1446280789);
                ComposerKt.sourceInformation($composer4, "CC(remember):FileBrowserScreen.kt#9igjgp");
                invalid$iv3 = $composer4.changed(menuExpanded$delegate);
                it$iv2 = $composer4.rememberedValue();
                if (invalid$iv3) {
                    str = "CC(remember):FileBrowserScreen.kt#9igjgp";
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                    }
                    $composer4.endReplaceGroup();
                    Intrinsics.checkNotNull(absolutePath);
                    FileRowMenu(zFileItemRow$lambda$4112, (Function0) it$iv2, item, absolutePath, isHtml, function1, function2, $composer4, (($dirty2 << 6) & 3670016) | (($dirty2 << 6) & 896) | (($dirty2 << 6) & 458752));
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ImageVector share1111 = ShareKt.getShare(Icons.Filled.INSTANCE);
                    $composer2 = $composer4;
                    String strStringResource1119 = StringResources_androidKt.stringResource(R.string.filepreview_share, $composer2, 0);
                    $composer2.startReplaceGroup(1345904858);
                    str2 = str;
                    ComposerKt.sourceInformation($composer2, str2);
                    $composer3 = $composer4;
                    invalid$iv4 = $composer3.changedInstance(context) | (($dirty2 & 14) == 4);
                    it$iv3 = $composer2.rememberedValue();
                    if (invalid$iv4) {
                        Object value$iv11111118 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                            public final Object invoke() {
                                return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv11111118);
                        it$iv3 = value$iv11111118;
                    } else {
                        Object value$iv11111119 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                            public final Object invoke() {
                                return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv11111119);
                        it$iv3 = value$iv11111119;
                    }
                    $composer2.endReplaceGroup();
                    RowActionButton(share1111, strStringResource1119, (Function0) it$iv3, $composer2, 0);
                    $composer2.endReplaceGroup();
                } else {
                    str = "CC(remember):FileBrowserScreen.kt#9igjgp";
                }
                Object value$iv111111110 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda22
                    public final Object invoke() {
                        return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$55$lambda$54$lambda$53(menuExpanded$delegate);
                    }
                };
                $composer4.updateRememberedValue(value$iv111111110);
                it$iv2 = value$iv111111110;
                $composer4.endReplaceGroup();
                Intrinsics.checkNotNull(absolutePath);
                FileRowMenu(zFileItemRow$lambda$4112, (Function0) it$iv2, item, absolutePath, isHtml, function1, function2, $composer4, (($dirty2 << 6) & 3670016) | (($dirty2 << 6) & 896) | (($dirty2 << 6) & 458752));
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ImageVector share1112 = ShareKt.getShare(Icons.Filled.INSTANCE);
                $composer2 = $composer4;
                String strStringResource11110 = StringResources_androidKt.stringResource(R.string.filepreview_share, $composer2, 0);
                $composer2.startReplaceGroup(1345904858);
                str2 = str;
                ComposerKt.sourceInformation($composer2, str2);
                $composer3 = $composer4;
                invalid$iv4 = $composer3.changedInstance(context) | (($dirty2 & 14) == 4);
                it$iv3 = $composer2.rememberedValue();
                if (invalid$iv4) {
                    Object value$iv111111111 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                        public final Object invoke() {
                            return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv111111111);
                    it$iv3 = value$iv111111111;
                } else {
                    Object value$iv111111112 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda23
                        public final Object invoke() {
                            return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(context, item);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv111111112);
                    it$iv3 = value$iv111111112;
                }
                $composer2.endReplaceGroup();
                RowActionButton(share1112, strStringResource11110, (Function0) it$iv3, $composer2, 0);
                $composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer4.startReplaceGroup(-588460342);
            ComposerKt.sourceInformation($composer4, "544@22736L24,542@22662L275");
            if (item.isDirectory()) {
                boolean zFileItemRow$lambda$4113 = FileItemRow$lambda$44(menuExpanded$delegate);
                $composer4.startReplaceGroup(-588454697);
                ComposerKt.sourceInformation($composer4, str2);
                invalid$iv5 = $composer4.changed(menuExpanded$delegate);
                it$iv4 = $composer4.rememberedValue();
                if (invalid$iv5) {
                    Object value$iv26 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda24
                        public final Object invoke() {
                            return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$60$lambda$59(menuExpanded$delegate);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv26);
                    it$iv4 = value$iv26;
                } else {
                    Object value$iv27 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda24
                        public final Object invoke() {
                            return FileBrowserScreenKt.FileItemRow$lambda$61$lambda$60$lambda$59(menuExpanded$delegate);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv27);
                    it$iv4 = value$iv27;
                }
                $composer4.endReplaceGroup();
                Intrinsics.checkNotNull(absolutePath);
                FileRowMenu(zFileItemRow$lambda$4113, (Function0) it$iv4, item, absolutePath, false, function1, function2, $composer4, (($dirty2 << 6) & 896) | 24576 | (($dirty2 << 6) & 458752) | (($dirty2 << 6) & 3670016));
            }
            $composer4.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda25
                public final Object invoke(Object obj, Object obj2) {
                    return FileBrowserScreenKt.FileItemRow$lambda$62(item, currentLinuxPath, function0, function1, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean FileItemRow$lambda$44(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private static final void FileItemRow$lambda$45(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FileItemRow$lambda$61$lambda$48$lambda$47(MutableState $menuExpanded$delegate) {
        FileItemRow$lambda$45($menuExpanded$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FileItemRow$lambda$61$lambda$58$lambda$55$lambda$52$lambda$51(MutableState $menuExpanded$delegate) {
        FileItemRow$lambda$45($menuExpanded$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FileItemRow$lambda$61$lambda$58$lambda$55$lambda$54$lambda$53(MutableState $menuExpanded$delegate) {
        FileItemRow$lambda$45($menuExpanded$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FileItemRow$lambda$61$lambda$58$lambda$57$lambda$56(Context $context, FileItem $item) {
        FilePreviewScreenKt.shareFile($context, $item);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FileItemRow$lambda$61$lambda$60$lambda$59(MutableState $menuExpanded$delegate) {
        FileItemRow$lambda$45($menuExpanded$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:42:0x022d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0239  */
    /* JADX WARN: Code duplicated, block: B:46:0x023f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0272  */
    /* JADX WARN: Code duplicated, block: B:52:0x0285  */
    /* JADX WARN: Code duplicated, block: B:53:0x0288  */
    /* JADX WARN: Code duplicated, block: B:57:0x033e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0401  */
    /* JADX WARN: Code duplicated, block: B:62:0x040d  */
    /* JADX WARN: Code duplicated, block: B:63:0x0413  */
    /* JADX WARN: Code duplicated, block: B:66:0x0444  */
    /* JADX WARN: Code duplicated, block: B:70:0x045a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:73:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:76:0x050d  */
    private static final void FileIconTile(final FileIconKind kind, final boolean isSymlink, Composer $composer, final int $changed) throws NoWhenBranchMatchedException {
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        String str;
        BoxScope $this$FileIconTile_u24lambda_u2465;
        String str2;
        int compositeKeyHash$iv$iv;
        CompositionLocalMap localMap$iv$iv;
        Function0 factory$iv$iv$iv3;
        Function0 factory$iv$iv$iv4;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        CompositionLocalMap localMap$iv$iv2;
        boolean propagateMinConstraints$iv;
        int compositeKeyHash$iv$iv2;
        Function0 factory$iv$iv$iv5;
        Function0 factory$iv$iv$iv6;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        Composer $composer2 = $composer.startRestartGroup(-1940434813);
        ComposerKt.sourceInformation($composer2, "C(FileIconTile)P(1)562@23272L6,563@23283L994:FileBrowserScreen.kt#ov3rmr");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(kind) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(isSymlink) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1940434813, $dirty, -1, "com.openminis.app.ui.sandbox.FileIconTile (FileBrowserScreen.kt:561)");
            }
            long tint = tint(kind, $composer2, $dirty & 14);
            Modifier modifier$iv = SizeKt.size-3ABfNKs(Modifier.Companion, ROW_TILE);
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv7;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv7;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv;
                str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv;
                str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i2 = ((6 >> 6) & 112) | 6;
                $this$FileIconTile_u24lambda_u2465 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, -243435988, "C564@23333L348:FileBrowserScreen.kt#ov3rmr");
                str2 = str;
                Modifier modifier$iv2 = BackgroundKt.background-bw27NRU$default(ClipKt.clip($this$FileIconTile_u24lambda_u2465.matchParentSize(Modifier.Companion), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8))), Color.copy-wmQWz5c$default(tint, 0.15f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
                Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                int $changed$iv$iv2 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str2);
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    factory$iv$iv$iv4 = factory$iv$iv$iv3;
                    $composer2.createNode(factory$iv$iv$iv4);
                } else {
                    factory$iv$iv$iv4 = factory$iv$iv$iv3;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    localMap$iv$iv2 = localMap$iv$iv;
                    propagateMinConstraints$iv = false;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                    int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope = BoxScopeInstance.INSTANCE;
                    int i4 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -2134730275, "C571@23581L90:FileBrowserScreen.kt#ov3rmr");
                    IconKt.Icon-ww6aTOc(icon(kind), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), tint, $composer2, 432, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.startReplaceGroup(961989618);
                    ComposerKt.sourceInformation($composer2, "581@24025L11,574@23719L542");
                    if (isSymlink) {
                        Modifier modifier$iv$iv = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4($this$FileIconTile_u24lambda_u2465.align(Modifier.Companion, Alignment.Companion.getBottomEnd()), Dp.constructor-impl(3), Dp.constructor-impl(3)), Dp.constructor-impl(14)), RoundedCornerShapeKt.getCircleShape()), SYMLINK_BADGE, (Shape) null, 2, (Object) null), Dp.constructor-impl((float) 1.5d), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurface-0d7_KjU(), RoundedCornerShapeKt.getCircleShape());
                        Alignment contentAlignment$iv3 = Alignment.Companion.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                        int $changed$iv$iv3 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str2);
                        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
                        factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            factory$iv$iv$iv6 = factory$iv$iv$iv5;
                            $composer2.createNode(factory$iv$iv$iv6);
                        } else {
                            factory$iv$iv$iv6 = factory$iv$iv$iv5;
                            $composer2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv3);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                        int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                        int i6 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -2134170415, "C584@24145L102:FileBrowserScreen.kt#ov3rmr");
                        IconKt.Icon-ww6aTOc(LinkKt.getLink(Icons.Filled.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(9)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3504, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                    }
                    $composer2.endReplaceGroup();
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
                    localMap$iv$iv2 = localMap$iv$iv;
                    propagateMinConstraints$iv = false;
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i7 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                int i8 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -2134730275, "C571@23581L90:FileBrowserScreen.kt#ov3rmr");
                IconKt.Icon-ww6aTOc(icon(kind), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), tint, $composer2, 432, 0);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.startReplaceGroup(961989618);
                ComposerKt.sourceInformation($composer2, "581@24025L11,574@23719L542");
                if (isSymlink) {
                    Modifier modifier$iv$iv2 = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4($this$FileIconTile_u24lambda_u2465.align(Modifier.Companion, Alignment.Companion.getBottomEnd()), Dp.constructor-impl(3), Dp.constructor-impl(3)), Dp.constructor-impl(14)), RoundedCornerShapeKt.getCircleShape()), SYMLINK_BADGE, (Shape) null, 2, (Object) null), Dp.constructor-impl((float) 1.5d), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurface-0d7_KjU(), RoundedCornerShapeKt.getCircleShape());
                    Alignment contentAlignment$iv4 = Alignment.Companion.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
                    int $changed$iv$iv4 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str2);
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv2);
                    factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        factory$iv$iv$iv6 = factory$iv$iv$iv5;
                        $composer2.createNode(factory$iv$iv$iv6);
                    } else {
                        factory$iv$iv$iv6 = factory$iv$iv$iv5;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv4);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                    int i9 = ($changed$iv$iv$iv4 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
                    int i10 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -2134170415, "C584@24145L102:FileBrowserScreen.kt#ov3rmr");
                    IconKt.Icon-ww6aTOc(LinkKt.getLink(Icons.Filled.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(9)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3504, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i11 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i12 = ((6 >> 6) & 112) | 6;
            $this$FileIconTile_u24lambda_u2465 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -243435988, "C564@23333L348:FileBrowserScreen.kt#ov3rmr");
            str2 = str;
            Modifier modifier$iv3 = BackgroundKt.background-bw27NRU$default(ClipKt.clip($this$FileIconTile_u24lambda_u2465.matchParentSize(Modifier.Companion), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8))), Color.copy-wmQWz5c$default(tint, 0.15f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            Alignment contentAlignment$iv5 = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, false);
            int $changed$iv$iv5 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str2);
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
            factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv4 = factory$iv$iv$iv3;
                $composer2.createNode(factory$iv$iv$iv4);
            } else {
                factory$iv$iv$iv4 = factory$iv$iv$iv3;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                localMap$iv$iv2 = localMap$iv$iv;
                propagateMinConstraints$iv = false;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                int i13 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope5 = BoxScopeInstance.INSTANCE;
                int i14 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -2134730275, "C571@23581L90:FileBrowserScreen.kt#ov3rmr");
                IconKt.Icon-ww6aTOc(icon(kind), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), tint, $composer2, 432, 0);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.startReplaceGroup(961989618);
                ComposerKt.sourceInformation($composer2, "581@24025L11,574@23719L542");
                if (isSymlink) {
                    Modifier modifier$iv$iv3 = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4($this$FileIconTile_u24lambda_u2465.align(Modifier.Companion, Alignment.Companion.getBottomEnd()), Dp.constructor-impl(3), Dp.constructor-impl(3)), Dp.constructor-impl(14)), RoundedCornerShapeKt.getCircleShape()), SYMLINK_BADGE, (Shape) null, 2, (Object) null), Dp.constructor-impl((float) 1.5d), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurface-0d7_KjU(), RoundedCornerShapeKt.getCircleShape());
                    Alignment contentAlignment$iv6 = Alignment.Companion.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv6, false);
                    int $changed$iv$iv6 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str2);
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv3);
                    factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        factory$iv$iv$iv6 = factory$iv$iv$iv5;
                        $composer2.createNode(factory$iv$iv$iv6);
                    } else {
                        factory$iv$iv$iv6 = factory$iv$iv$iv5;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv6);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                    int i15 = ($changed$iv$iv$iv6 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope6 = BoxScopeInstance.INSTANCE;
                    int i16 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -2134170415, "C584@24145L102:FileBrowserScreen.kt#ov3rmr");
                    IconKt.Icon-ww6aTOc(LinkKt.getLink(Icons.Filled.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(9)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3504, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                }
                $composer2.endReplaceGroup();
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
                localMap$iv$iv2 = localMap$iv$iv;
                propagateMinConstraints$iv = false;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv5);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
            int i17 = ($changed$iv$iv$iv5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope7 = BoxScopeInstance.INSTANCE;
            int i18 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -2134730275, "C571@23581L90:FileBrowserScreen.kt#ov3rmr");
            IconKt.Icon-ww6aTOc(icon(kind), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), tint, $composer2, 432, 0);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.startReplaceGroup(961989618);
            ComposerKt.sourceInformation($composer2, "581@24025L11,574@23719L542");
            if (isSymlink) {
                Modifier modifier$iv$iv4 = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4($this$FileIconTile_u24lambda_u2465.align(Modifier.Companion, Alignment.Companion.getBottomEnd()), Dp.constructor-impl(3), Dp.constructor-impl(3)), Dp.constructor-impl(14)), RoundedCornerShapeKt.getCircleShape()), SYMLINK_BADGE, (Shape) null, 2, (Object) null), Dp.constructor-impl((float) 1.5d), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurface-0d7_KjU(), RoundedCornerShapeKt.getCircleShape());
                Alignment contentAlignment$iv7 = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv7, false);
                int $changed$iv$iv7 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str2);
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv4);
                factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    factory$iv$iv$iv6 = factory$iv$iv$iv5;
                    $composer2.createNode(factory$iv$iv$iv6);
                } else {
                    factory$iv$iv$iv6 = factory$iv$iv$iv5;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv7);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                int i19 = ($changed$iv$iv$iv7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope8 = BoxScopeInstance.INSTANCE;
                int i110 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -2134170415, "C584@24145L102:FileBrowserScreen.kt#ov3rmr");
                IconKt.Icon-ww6aTOc(LinkKt.getLink(Icons.Filled.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(9)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3504, 0);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
            }
            $composer2.endReplaceGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda10
                public final Object invoke(Object obj, Object obj2) {
                    return FileBrowserScreenKt.FileIconTile$lambda$66(kind, isSymlink, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void RowActionButton(final ImageVector icon, final String contentDescription, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1991812390);
        ComposerKt.sourceInformation($composer2, "C(RowActionButton)P(1)598@24639L48,593@24465L686:FileBrowserScreen.kt#ov3rmr");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(icon) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(contentDescription) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1991812390, $dirty2, -1, "com.openminis.app.ui.sandbox.RowActionButton (FileBrowserScreen.kt:592)");
            }
            Modifier modifier = ClickableKt.clickable-oSLSa3U$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(44)), RoundedCornerShapeKt.getCircleShape()), false, (String) null, Role.box-impl(Role.Companion.getButton-o7Vup1c()), (MutableInteractionSource) null, function0, 11, (Object) null);
            $composer2.startReplaceGroup(-1188027417);
            ComposerKt.sourceInformation($composer2, "CC(remember):FileBrowserScreen.kt#9igjgp");
            boolean invalid$iv = ($dirty2 & 112) == 32;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda8
                    public final Object invoke(Object obj) {
                        return FileBrowserScreenKt.RowActionButton$lambda$68$lambda$67(contentDescription, (SemanticsPropertyReceiver) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = SemanticsModifierKt.semantics$default(modifier, false, (Function1) it$iv, 1, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1348867710, "C605@24893L11,601@24750L395:FileBrowserScreen.kt#ov3rmr");
            Modifier modifier$iv2 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32)), RoundedCornerShapeKt.getCircleShape()), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceVariant-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv2 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            int i4 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1915942453, "C608@25106L11,608@25014L121:FileBrowserScreen.kt#ov3rmr");
            IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), $composer2, ($dirty2 & 14) | 432, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda9
                public final Object invoke(Object obj, Object obj2) {
                    return FileBrowserScreenKt.RowActionButton$lambda$71(icon, contentDescription, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RowActionButton$lambda$68$lambda$67(String $contentDescription, SemanticsPropertyReceiver $this$semantics) {
        Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription($this$semantics, $contentDescription);
        return Unit.INSTANCE;
    }

    private static final void FileRowMenu(final boolean expanded, final Function0<Unit> function0, final FileItem item, final String absolutePath, final boolean isHtml, final Function0<Unit> function1, final Function1<? super WebAppSource.HostFile, Unit> function2, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1694586503);
        ComposerKt.sourceInformation($composer2, "C(FileRowMenu)P(1,6,3!2,5)628@25676L7,629@25781L2536,629@25720L2597:FileBrowserScreen.kt#ov3rmr");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(expanded) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(item) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(absolutePath) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changed(isHtml) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 131072 : 65536;
        }
        if ((1572864 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 1048576 : 524288;
        }
        if ((599187 & $dirty) != 599186 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1694586503, $dirty, -1, "com.openminis.app.ui.sandbox.FileRowMenu (FileBrowserScreen.kt:627)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            MinisMenuKt.MinisMenu--PrWQFw(expanded, function0, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, 0L, 0.0f, 0.0f, (BorderStroke) null, 0.0f, false, ComposableLambdaKt.rememberComposableLambda(-1171104449, true, new C01241(function0, context, absolutePath, isHtml, item, function2, function1), $composer2, 54), $composer2, ($dirty & 14) | ($dirty & 112), 3072, 8188);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda19
                public final Object invoke(Object obj, Object obj2) {
                    return FileBrowserScreenKt.FileRowMenu$lambda$72(expanded, function0, item, absolutePath, isHtml, function1, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.sandbox.FileBrowserScreenKt$FileRowMenu$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FileBrowserScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    static final class C01241 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ String $absolutePath;
        final /* synthetic */ Context $context;
        final /* synthetic */ boolean $isHtml;
        final /* synthetic */ FileItem $item;
        final /* synthetic */ Function1<WebAppSource.HostFile, Unit> $onAddToHome;
        final /* synthetic */ Function0<Unit> $onDelete;
        final /* synthetic */ Function0<Unit> $onDismiss;

        C01241(Function0<Unit> function0, Context context, String str, boolean z, FileItem fileItem, Function1<? super WebAppSource.HostFile, Unit> function1, Function0<Unit> function2) {
            this.$onDismiss = function0;
            this.$context = context;
            this.$absolutePath = str;
            this.$isHtml = z;
            this.$item = fileItem;
            this.$onAddToHome = function1;
            this.$onDelete = function2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope $this$MinisMenu, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$MinisMenu, "$this$MinisMenu");
            ComposerKt.sourceInformation($composer, "C633@26001L668,630@25791L889,673@27945L11,675@28016L57,677@28204L82,676@28105L71,674@27975L326:FileBrowserScreen.kt#ov3rmr");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1171104449, $changed, -1, "com.openminis.app.ui.sandbox.FileRowMenu.<anonymous> (FileBrowserScreen.kt:630)");
                }
                Function2<Composer, Integer, Unit> function2M76getLambda9$app_githubDebug = ComposableSingletons$FileBrowserScreenKt.INSTANCE.m76getLambda9$app_githubDebug();
                $composer.startReplaceGroup(322393229);
                ComposerKt.sourceInformation($composer, "CC(remember):FileBrowserScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changed(this.$onDismiss) | $composer.changedInstance(this.$context) | $composer.changed(this.$absolutePath);
                final Function0<Unit> function0 = this.$onDismiss;
                final Context context = this.$context;
                final String str = this.$absolutePath;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$FileRowMenu$1$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return FileBrowserScreenKt.C01241.invoke$lambda$1$lambda$0(function0, context, str);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                AndroidMenu_androidKt.DropdownMenuItem(function2M76getLambda9$app_githubDebug, (Function0) it$iv, (Modifier) null, ComposableSingletons$FileBrowserScreenKt.INSTANCE.m64getLambda10$app_githubDebug(), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
                $composer.startReplaceGroup(322421991);
                ComposerKt.sourceInformation($composer, "654@27140L707,651@26925L937");
                $composer.endReplaceGroup();
                if (!this.$item.isDirectory()) {
                    final long danger = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError-0d7_KjU();
                    Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-2086086943, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt.FileRowMenu.1.3
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                            invoke((Composer) p1, ((Number) p2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer2, int $changed2) {
                            ComposerKt.sourceInformation($composer2, "C675@28023L31,675@28018L53:FileBrowserScreen.kt#ov3rmr");
                            if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                                $composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-2086086943, $changed2, -1, "com.openminis.app.ui.sandbox.FileRowMenu.<anonymous>.<anonymous> (FileBrowserScreen.kt:675)");
                            }
                            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.delete, $composer2, 0), (Modifier) null, danger, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131066);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer, 54);
                    $composer.startReplaceGroup(322463139);
                    ComposerKt.sourceInformation($composer, "CC(remember):FileBrowserScreen.kt#9igjgp");
                    boolean invalid$iv2 = $composer.changed(this.$onDismiss) | $composer.changed(this.$onDelete);
                    final Function0<Unit> function1 = this.$onDismiss;
                    final Function0<Unit> function2 = this.$onDelete;
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$FileRowMenu$1$$ExternalSyntheticLambda1
                            public final Object invoke() {
                                return FileBrowserScreenKt.C01241.invoke$lambda$5$lambda$4(function1, function2);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer.endReplaceGroup();
                    AndroidMenu_androidKt.DropdownMenuItem(function2RememberComposableLambda, (Function0) it$iv2, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-1578332188, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt.FileRowMenu.1.5
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                            invoke((Composer) p1, ((Number) p2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer2, int $changed2) {
                            ComposerKt.sourceInformation($composer2, "C676@28107L67:FileBrowserScreen.kt#ov3rmr");
                            if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                                $composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1578332188, $changed2, -1, "com.openminis.app.ui.sandbox.FileRowMenu.<anonymous>.<anonymous> (FileBrowserScreen.kt:676)");
                            }
                            IconKt.Icon-ww6aTOc(DeleteKt.getDelete(Icons.Filled.INSTANCE), (String) null, (Modifier) null, danger, $composer2, 48, 4);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer, 54), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function0 $onDismiss, Context $context, String $absolutePath) {
            $onDismiss.invoke();
            Object systemService = $context.getSystemService("clipboard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ClipboardManager clip = (ClipboardManager) systemService;
            clip.setPrimaryClip(ClipData.newPlainText("path", $absolutePath));
            Toast.makeText($context, $context.getString(R.string.filebrowser_copy_abs_path_toast), 0).show();
            return Unit.INSTANCE;
        }

        private static final Unit invoke$lambda$3$lambda$2(Function0 $onDismiss, FileItem $item, Function1 $onAddToHome) {
            $onDismiss.invoke();
            Triple triple = WebAppPathResolver.INSTANCE.inferScope($item.getFile());
            if (triple != null) {
                String scope = (String) triple.component1();
                String ctx = (String) triple.component2();
                String linuxPath = (String) triple.component3();
                $onAddToHome.invoke(new WebAppSource.HostFile($item.getFile(), $item.getName(), scope, ctx, linuxPath));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(Function0 $onDismiss, Function0 $onDelete) {
            $onDismiss.invoke();
            $onDelete.invoke();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final ImageVector icon(FileIconKind $this$icon) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$0[$this$icon.ordinal()]) {
            case 1:
                return FolderKt.getFolder(Icons.Filled.INSTANCE);
            case 2:
                return CodeKt.getCode(Icons.Filled.INSTANCE);
            case WheelDriver.MIN_DRAG_ROWS /* 3 */:
                return TerminalKt.getTerminal(Icons.Filled.INSTANCE);
            case 4:
                return ImageKt.getImage(Icons.Filled.INSTANCE);
            case 5:
                return MusicNoteKt.getMusicNote(Icons.Filled.INSTANCE);
            case 6:
                return MovieKt.getMovie(Icons.Filled.INSTANCE);
            case 7:
                return DescriptionKt.getDescription(Icons.Filled.INSTANCE);
            case 8:
                return PictureAsPdfKt.getPictureAsPdf(Icons.Filled.INSTANCE);
            case 9:
                return FolderZipKt.getFolderZip(Icons.Filled.INSTANCE);
            case 10:
                return InsertDriveFileKt.getInsertDriveFile(Icons.AutoMirrored.Filled.INSTANCE);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final long tint(FileIconKind $this$tint, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        long jColor;
        $composer.startReplaceGroup(1174457188);
        ComposerKt.sourceInformation($composer, "C(tint)733@30481L11:FileBrowserScreen.kt#ov3rmr");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1174457188, $changed, -1, "com.openminis.app.ui.sandbox.tint (FileBrowserScreen.kt:732)");
        }
        if ($this$tint == FileIconKind.FOLDER) {
            jColor = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU();
        } else if ($this$tint == FileIconKind.CODE) {
            jColor = ColorKt.Color(4288423856L);
        } else if ($this$tint == FileIconKind.SHELL) {
            jColor = ColorKt.Color(4283215696L);
        } else if ($this$tint == FileIconKind.IMAGE) {
            jColor = ColorKt.Color(4294940672L);
        } else if ($this$tint == FileIconKind.AUDIO) {
            jColor = ColorKt.Color(4293467747L);
        } else if ($this$tint == FileIconKind.VIDEO) {
            jColor = ColorKt.Color(4294198070L);
        } else if ($this$tint == FileIconKind.TEXT || $this$tint == FileIconKind.PDF) {
            jColor = ColorKt.Color(4280391411L);
        } else if ($this$tint == FileIconKind.ARCHIVE) {
            jColor = ColorKt.Color(4286141768L);
        } else {
            if ($this$tint != FileIconKind.OTHER) {
                throw new NoWhenBranchMatchedException();
            }
            jColor = ColorKt.Color(4285887861L);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return jColor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MoreMenu(final FileSortKey sortKey, final boolean ascending, final boolean foldersFirst, final boolean showHidden, final Function1<? super FileSortKey, Unit> function1, final Function0<Unit> function0, final Function0<Unit> function2, final Function0<Unit> function3, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Composer $composer2 = $composer.startRestartGroup(1245867019);
        ComposerKt.sourceInformation($composer2, "C(MoreMenu)P(7!2,6)755@31183L34,756@31222L3185:FileBrowserScreen.kt#ov3rmr");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(sortKey) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(ascending) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(foldersFirst) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(showHidden) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 131072 : 65536;
        }
        if ((1572864 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 1048576 : 524288;
        }
        if ((12582912 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 8388608 : 4194304;
        }
        if ((4793491 & $dirty) == 4793490 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            $dirty = $dirty;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1245867019, $dirty, -1, "com.openminis.app.ui.sandbox.MoreMenu (FileBrowserScreen.kt:754)");
            }
            $composer2.startReplaceGroup(-1169973087);
            ComposerKt.sourceInformation($composer2, "CC(remember):FileBrowserScreen.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final MutableState expanded$delegate = (MutableState) it$iv;
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier modifier$iv = Modifier.Companion;
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv2;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv2;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 2054873192, "C757@31257L19,757@31236L164,760@31491L20,760@31513L2888,760@31441L2960:FileBrowserScreen.kt#ov3rmr");
            $composer2.startReplaceGroup(-903547567);
            ComposerKt.sourceInformation($composer2, "CC(remember):FileBrowserScreen.kt#9igjgp");
            Object value$iv2 = $composer2.rememberedValue();
            if (value$iv2 == Composer.Companion.getEmpty()) {
                value$iv2 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda12
                    public final Object invoke() {
                        return FileBrowserScreenKt.MoreMenu$lambda$80$lambda$77$lambda$76(expanded$delegate);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
            }
            $composer2.endReplaceGroup();
            IconButtonKt.IconButton((Function0) value$iv2, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$FileBrowserScreenKt.INSTANCE.m67getLambda13$app_githubDebug(), $composer2, 196614, 30);
            boolean zMoreMenu$lambda$74 = MoreMenu$lambda$74(expanded$delegate);
            $composer2.startReplaceGroup(-903540078);
            ComposerKt.sourceInformation($composer2, "CC(remember):FileBrowserScreen.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda13
                    public final Object invoke() {
                        return FileBrowserScreenKt.MoreMenu$lambda$80$lambda$79$lambda$78(expanded$delegate);
                    }
                };
                $composer2.updateRememberedValue(value$iv3);
                it$iv2 = value$iv3;
            }
            $composer2.endReplaceGroup();
            MinisMenuKt.MinisMenu--PrWQFw(zMoreMenu$lambda$74, (Function0) it$iv2, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, 0L, 0.0f, 0.0f, (BorderStroke) null, 0.0f, false, ComposableLambdaKt.rememberComposableLambda(470152511, true, new FileBrowserScreenKt$MoreMenu$1$3(function1, function0, function2, function3, expanded$delegate, sortKey, ascending, foldersFirst, showHidden), $composer2, 54), $composer2, 48, 3072, 8188);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$$ExternalSyntheticLambda14
                public final Object invoke(Object obj, Object obj2) {
                    return FileBrowserScreenKt.MoreMenu$lambda$81(sortKey, ascending, foldersFirst, showHidden, function1, function0, function2, function3, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean MoreMenu$lambda$74(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MoreMenu$lambda$75(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MoreMenu$lambda$80$lambda$77$lambda$76(MutableState $expanded$delegate) {
        MoreMenu$lambda$75($expanded$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MoreMenu$lambda$80$lambda$79$lambda$78(MutableState $expanded$delegate) {
        MoreMenu$lambda$75($expanded$delegate, false);
        return Unit.INSTANCE;
    }
}
