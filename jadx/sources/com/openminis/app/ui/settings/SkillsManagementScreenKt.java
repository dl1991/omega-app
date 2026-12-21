package com.openminis.app.ui.settings;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.widget.Toast;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.browser.trusted.sharing.ShareTarget;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.DescriptionKt;
import androidx.compose.material.icons.outlined.LanguageKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.TabRowKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.content.FileProvider;
import androidx.profileinstaller.ProfileVerifier;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.omegabot.ui.OmegaRadius;
import com.omegabot.ui.OmegaTokens;
import com.omegabot.ui.OmegaTokensKt;
import com.openminis.app.R;
import com.openminis.app.data.repository.SkillRepository;
import com.openminis.app.i18n.LocaleAwareCaseKt;
import com.openminis.app.network.NetworkUrlRequest;
import com.openminis.app.ui.chat.PastedTextBufferKt;
import com.openminis.app.ui.components.DialogTextFieldKt;
import com.openminis.app.ui.components.DocumentEditorFieldKt;
import com.openminis.app.ui.components.MinisButtonKt;
import com.openminis.app.ui.components.MinisMenuKt;
import com.openminis.app.ui.components.SafePickerLaunchKt;
import com.openminis.app.ui.markdown.InlineHtmlTags;
import com.openminis.app.ui.markdown.MarkdownTextKt;
import com.openminis.app.ui.navigation.Routes;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: SkillsManagementScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000x\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aI\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\n\u001a#\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\r\u001a\u0012\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000f\u001a\u00020\bH\u0002\u001aG\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u001a\b\u0002\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0013H\u0007¢\u0006\u0002\u0010\u0014\u001a,\u0010\u0015\u001a\u00020\u00012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\b2\u0011\u0010\u0017\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0018H\u0003¢\u0006\u0002\u0010\u0019\u001aL\u0010\u001a\u001a\u00020\u00012\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00052\u0011\u0010\u0017\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0018H\u0003¢\u0006\u0002\u0010\u001f\u001a\r\u0010 \u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010!\u001a\u0018\u0010\"\u001a\u00020\u00012\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0002\u001a\u001f\u0010+\u001a\u00020\u00012\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020(H\u0003¢\u0006\u0004\b/\u00100\u001a\u0010\u00101\u001a\u00020\b2\u0006\u00102\u001a\u00020\bH\u0002\u001a\u0010\u00103\u001a\u00020\b2\u0006\u00104\u001a\u000205H\u0002\u001a5\u00106\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\b2\b\b\u0002\u00107\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u00108\"\u0010\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0004\n\u0002\u0010)\"\u0010\u0010*\u001a\u00020(X\u0082\u0004¢\u0006\u0004\n\u0002\u0010)¨\u00069²\u0006\u0010\u0010:\u001a\b\u0012\u0004\u0012\u00020<0;X\u008a\u0084\u0002²\u0006\n\u0010=\u001a\u00020\u001cX\u008a\u008e\u0002²\u0006\f\u0010>\u001a\u0004\u0018\u00010\bX\u008a\u008e\u0002²\u0006\n\u0010?\u001a\u00020\u001cX\u008a\u008e\u0002²\u0006\n\u0010@\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u0010A\u001a\u00020\u001cX\u008a\u008e\u0002²\u0006\n\u0010B\u001a\u00020\u001cX\u008a\u008e\u0002²\u0006\u0010\u0010C\u001a\b\u0012\u0004\u0012\u00020<0;X\u008a\u0084\u0002²\u0006\n\u0010D\u001a\u00020\u001cX\u008a\u008e\u0002²\u0006\n\u0010E\u001a\u00020\u001cX\u008a\u008e\u0002²\u0006\n\u0010F\u001a\u00020GX\u008a\u008e\u0002²\u0006\n\u0010H\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u0010I\u001a\u00020\bX\u008a\u008e\u0002²\u0006\f\u0010J\u001a\u0004\u0018\u00010\bX\u008a\u008e\u0002²\u0006\n\u0010K\u001a\u00020\u001cX\u008a\u008e\u0002²\u0006\u0010\u0010:\u001a\b\u0012\u0004\u0012\u00020<0;X\u008a\u0084\u0002²\u0006\n\u0010L\u001a\u00020\u001cX\u008a\u008e\u0002²\u0006\n\u0010M\u001a\u00020\u001cX\u008a\u008e\u0002²\u0006\n\u0010N\u001a\u00020\u001cX\u008a\u008e\u0002²\u0006\n\u0010O\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u0010P\u001a\u00020QX\u008a\u008e\u0002²\u0006\n\u0010R\u001a\u00020\u001cX\u008a\u008e\u0002²\u0006\u0010\u0010:\u001a\b\u0012\u0004\u0012\u00020<0;X\u008a\u0084\u0002²\u0006\n\u0010S\u001a\u00020\u001cX\u008a\u008e\u0002²\u0006\n\u0010T\u001a\u00020\bX\u008a\u008e\u0002"}, d2 = {"SkillsManagementScreen", "", "skillRepository", "Lcom/openminis/app/data/repository/SkillRepository;", "onBack", "Lkotlin/Function0;", "onSkillClick", "Lkotlin/Function1;", "", "onMinisSkillsClick", "(Lcom/openminis/app/data/repository/SkillRepository;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "SkillImportSheet", "onDismiss", "(Lcom/openminis/app/data/repository/SkillRepository;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "downloadSkillFromUrl", ImagesContract.URL, "SkillDetailScreen", "skillId", "onFileClick", "Lkotlin/Function2;", "(Ljava/lang/String;Lcom/openminis/app/data/repository/SkillRepository;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "DetailSection", "header", "content", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "DetailRow", "clickable", "", "onClick", "onLongClick", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "DetailDivider", "(Landroidx/compose/runtime/Composer;I)V", "shareSkillZip", "context", "Landroid/content/Context;", ArchiveStreamFactory.ZIP, "Ljava/io/File;", "SettingsIconBlue", "Landroidx/compose/ui/graphics/Color;", "J", "SettingsIconGreen", "SettingsActionIcon", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "iconColor", "SettingsActionIcon-RPmYEkk", "(Landroidx/compose/ui/graphics/vector/ImageVector;JLandroidx/compose/runtime/Composer;I)V", "stripMarkdown", "text", "relativeTime", "millis", "", "SkillFileViewerScreen", "relativePath", "(Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/data/repository/SkillRepository;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug", Routes.SKILLS, "", "Lcom/openminis/app/data/repository/SkillRepository$Skill;", "showImportSheet", "deleteSkillId", "showAddMenu", "searchQuery", "sortByModified", "sortAscending", "filteredSkills", "sortMenuExpanded", "menuExpanded", "selectedTab", "", "urlText", "pasteContent", "errorText", "isLoading", "deleted", "showDeleteDialog", "showEditNameDialog", "editName", "updateStatus", "Lcom/openminis/app/ui/settings/UpdateStatus;", "isExporting", "isEditing", "editContent"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SkillsManagementScreenKt {
    private static final long SettingsIconBlue = OmegaTokens.INSTANCE.m9409getAccent0d7_KjU();
    private static final long SettingsIconGreen = OmegaTokens.INSTANCE.m9415getOk0d7_KjU();

    /* JADX INFO: compiled from: SkillsManagementScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SkillRepository.ImportSource.values().length];
            try {
                iArr[SkillRepository.ImportSource.URL.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[SkillRepository.ImportSource.FILE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[SkillRepository.ImportSource.BUNDLED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[SkillRepository.ImportSource.SESSION.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailDivider$lambda$101(int i, Composer composer, int i2) {
        DetailDivider(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailRow$lambda$100(boolean z, Function0 function0, Function0 function1, Function2 function2, int i, int i2, Composer composer, int i3) {
        DetailRow(z, function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailSection$lambda$94(String str, Function2 function2, int i, int i2, Composer composer, int i3) {
        DetailSection(str, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsActionIcon_RPmYEkk$lambda$107(ImageVector imageVector, long j, int i, Composer composer, int i2) {
        m12398SettingsActionIconRPmYEkk(imageVector, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SkillDetailScreen$lambda$66(String str, SkillRepository skillRepository, Function0 function0, Function2 function2, int i, int i2, Composer composer, int i3) {
        SkillDetailScreen(str, skillRepository, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SkillDetailScreen$lambda$67(String str, SkillRepository skillRepository, Function0 function0, Function2 function2, int i, int i2, Composer composer, int i3) {
        SkillDetailScreen(str, skillRepository, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SkillDetailScreen$lambda$91(String str, SkillRepository skillRepository, Function0 function0, Function2 function2, int i, int i2, Composer composer, int i3) {
        SkillDetailScreen(str, skillRepository, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SkillFileViewerScreen$lambda$110(String str, String str2, SkillRepository skillRepository, Function0 function0, int i, int i2, Composer composer, int i3) {
        SkillFileViewerScreen(str, str2, skillRepository, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SkillFileViewerScreen$lambda$119(String str, String str2, SkillRepository skillRepository, Function0 function0, int i, int i2, Composer composer, int i3) {
        SkillFileViewerScreen(str, str2, skillRepository, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SkillImportSheet$lambda$57(SkillRepository skillRepository, Function0 function0, int i, Composer composer, int i2) {
        SkillImportSheet(skillRepository, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SkillsManagementScreen$lambda$38(SkillRepository skillRepository, Function0 function0, Function1 function1, Function0 function2, int i, int i2, Composer composer, int i3) {
        SkillsManagementScreen(skillRepository, function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SkillsManagementScreen$lambda$1$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static final void SkillsManagementScreen(final SkillRepository skillRepository, final Function0<Unit> onBack, Function1<? super String, Unit> function1, Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        Function1<? super String, Unit> function2;
        Function0<Unit> function3;
        Function1<? super String, Unit> function4;
        Function0<Unit> function5;
        SkillsManagementScreenKt$SkillsManagementScreen$3$1 value$iv;
        Composer $composer2;
        final MutableState showImportSheet$delegate;
        Function0<Unit> function6;
        String str;
        Function0<Unit> function7;
        Object next;
        final MutableState deleteSkillId$delegate;
        SkillRepository.Skill it;
        final MutableState showAddMenu$delegate;
        Intrinsics.checkNotNullParameter(skillRepository, "skillRepository");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer $composer3 = $composer.startRestartGroup(1337157239);
        ComposerKt.sourceInformation($composer3, "C(SkillsManagementScreen)P(3!1,2)120@5487L2,121@5528L2,123@5577L16,124@5621L34,125@5681L42,126@5747L34,127@5805L31,128@5868L7,132@6054L107,135@6188L76,136@6290L73,138@6391L486,155@7196L48,155@7175L69,160@7284L36,164@7516L3203,229@10727L5815,159@7250L9292,396@18598L24,399@18800L249,405@19079L132,397@18644L45,395@18554L668:SkillsManagementScreen.kt#jsbuih");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(skillRepository) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onBack) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            function2 = function1;
        } else if (($changed & 384) == 0) {
            function2 = function1;
            $dirty |= $composer3.changedInstance(function2) ? 256 : 128;
        } else {
            function2 = function1;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty |= 3072;
            function3 = function0;
        } else if (($changed & 3072) == 0) {
            function3 = function0;
            $dirty |= $composer3.changedInstance(function3) ? 2048 : 1024;
        } else {
            function3 = function0;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            function4 = function2;
            function7 = function3;
            $composer2 = $composer3;
        } else {
            if (i2 != 0) {
                $composer3.startReplaceGroup(502017018);
                ComposerKt.sourceInformation($composer3, "CC(remember):SkillsManagementScreen.kt#9igjgp");
                Object it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SkillsManagementScreenKt.SkillsManagementScreen$lambda$1$lambda$0((String) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv2);
                    it$iv = value$iv2;
                }
                $composer3.endReplaceGroup();
                function4 = (Function1) it$iv;
            } else {
                function4 = function2;
            }
            if (i3 != 0) {
                $composer3.startReplaceGroup(502018330);
                ComposerKt.sourceInformation($composer3, "CC(remember):SkillsManagementScreen.kt#9igjgp");
                Object it$iv2 = $composer3.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer3.updateRememberedValue(value$iv3);
                    it$iv2 = value$iv3;
                }
                $composer3.endReplaceGroup();
                function5 = (Function0) it$iv2;
            } else {
                function5 = function3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1337157239, $dirty2, -1, "com.openminis.app.ui.settings.SkillsManagementScreen (SkillsManagementScreen.kt:122)");
            }
            final State skills$delegate = SnapshotStateKt.collectAsState(skillRepository.getSkills(), null, $composer3, 0, 1);
            $composer3.startReplaceGroup(502021338);
            ComposerKt.sourceInformation($composer3, "CC(remember):SkillsManagementScreen.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv3 = value$iv4;
            }
            MutableState showImportSheet$delegate2 = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(502023266);
            ComposerKt.sourceInformation($composer3, "CC(remember):SkillsManagementScreen.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv4 = mutableStateMutableStateOf$default;
            }
            MutableState deleteSkillId$delegate2 = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(502025370);
            ComposerKt.sourceInformation($composer3, "CC(remember):SkillsManagementScreen.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            MutableState showAddMenu$delegate2 = (MutableState) it$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(502027223);
            ComposerKt.sourceInformation($composer3, "CC(remember):SkillsManagementScreen.kt#9igjgp");
            Object it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            final MutableState searchQuery$delegate = (MutableState) it$iv6;
            $composer3.endReplaceGroup();
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context context = (Context) objConsume;
            $composer3.startReplaceGroup(502035267);
            ComposerKt.sourceInformation($composer3, "CC(remember):SkillsManagementScreen.kt#9igjgp");
            Object value$iv7 = $composer3.rememberedValue();
            if (value$iv7 == Composer.INSTANCE.getEmpty()) {
                value$iv7 = context.getSharedPreferences("skills_prefs", 0);
                $composer3.updateRememberedValue(value$iv7);
            }
            SharedPreferences sortPrefs = (SharedPreferences) value$iv7;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(502039524);
            ComposerKt.sourceInformation($composer3, "CC(remember):SkillsManagementScreen.kt#9igjgp");
            Object value$iv8 = $composer3.rememberedValue();
            if (value$iv8 == Composer.INSTANCE.getEmpty()) {
                value$iv8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(sortPrefs.getBoolean("sort_by_modified", false)), null, 2, null);
                $composer3.updateRememberedValue(value$iv8);
            }
            final MutableState sortByModified$delegate = (MutableState) value$iv8;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(502042785);
            ComposerKt.sourceInformation($composer3, "CC(remember):SkillsManagementScreen.kt#9igjgp");
            Object value$iv9 = $composer3.rememberedValue();
            if (value$iv9 == Composer.INSTANCE.getEmpty()) {
                value$iv9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(sortPrefs.getBoolean("sort_ascending", true)), null, 2, null);
                $composer3.updateRememberedValue(value$iv9);
            }
            final MutableState sortAscending$delegate = (MutableState) value$iv9;
            $composer3.endReplaceGroup();
            List<SkillRepository.Skill> listSkillsManagementScreen$lambda$4 = SkillsManagementScreen$lambda$4(skills$delegate);
            $composer3.startReplaceGroup(502046430);
            ComposerKt.sourceInformation($composer3, "CC(remember):SkillsManagementScreen.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(listSkillsManagementScreen$lambda$4);
            Object it$iv7 = $composer3.rememberedValue();
            if (invalid$iv || it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv10 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SkillsManagementScreenKt.SkillsManagementScreen$lambda$28$lambda$27(searchQuery$delegate, skills$delegate, sortByModified$delegate, sortAscending$delegate);
                    }
                });
                $composer3.updateRememberedValue(value$iv10);
                it$iv7 = value$iv10;
            }
            State filteredSkills$delegate = (State) it$iv7;
            $composer3.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            $composer3.startReplaceGroup(502071752);
            ComposerKt.sourceInformation($composer3, "CC(remember):SkillsManagementScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changedInstance(skillRepository);
            Function0<Unit> function8 = function5;
            Object it$iv8 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv8 == Composer.INSTANCE.getEmpty()) {
                value$iv = new SkillsManagementScreenKt$SkillsManagementScreen$3$1(skillRepository, null);
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv8;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv, $composer3, 6);
            $composer2 = $composer3;
            SettingsComponentsKt.SettingsScaffold(StringResources_androidKt.stringResource(R.string.skill_title, $composer3, 0), onBack, ComposableLambdaKt.rememberComposableLambda(1128709679, true, new AnonymousClass4(sortPrefs, sortByModified$delegate, sortAscending$delegate, showAddMenu$delegate2), $composer3, 54), null, false, null, false, null, ComposableLambdaKt.rememberComposableLambda(1616700505, true, new C19695(skills$delegate, searchQuery$delegate, filteredSkills$delegate, function4, skillRepository, context), $composer3, 54), $composer2, ($dirty2 & 112) | 100663680, 248);
            $composer2.startReplaceGroup(502372702);
            ComposerKt.sourceInformation($composer2, "350@16624L23,351@16659L1617,349@16575L1701");
            if (SkillsManagementScreen$lambda$12(showAddMenu$delegate2)) {
                $composer2.startReplaceGroup(502373423);
                str = "CC(remember):SkillsManagementScreen.kt#9igjgp";
                ComposerKt.sourceInformation($composer2, str);
                Object it$iv9 = $composer2.rememberedValue();
                if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                    showAddMenu$delegate = showAddMenu$delegate2;
                    Object value$iv11 = new Function0() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SkillsManagementScreenKt.SkillsManagementScreen$lambda$32$lambda$31(showAddMenu$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv11);
                    it$iv9 = value$iv11;
                } else {
                    showAddMenu$delegate = showAddMenu$delegate2;
                }
                $composer2.endReplaceGroup();
                showImportSheet$delegate = showImportSheet$delegate2;
                function6 = function8;
                ModalBottomSheetKt.m2774ModalBottomSheetdYc4hso((Function0) it$iv9, null, null, 0.0f, null, 0L, 0L, 0.0f, 0L, null, null, null, ComposableLambdaKt.rememberComposableLambda(1638576767, true, new AnonymousClass7(function6, showAddMenu$delegate, showImportSheet$delegate), $composer2, 54), $composer2, 6, 384, 4094);
            } else {
                showImportSheet$delegate = showImportSheet$delegate2;
                function6 = function8;
                str = "CC(remember):SkillsManagementScreen.kt#9igjgp";
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(502426812);
            ComposerKt.sourceInformation($composer2, "389@18408L27,387@18319L127");
            if (SkillsManagementScreen$lambda$6(showImportSheet$delegate)) {
                $composer2.startReplaceGroup(502430515);
                ComposerKt.sourceInformation($composer2, str);
                Object it$iv10 = $composer2.rememberedValue();
                if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv12 = new Function0() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$$ExternalSyntheticLambda20
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SkillsManagementScreenKt.SkillsManagementScreen$lambda$34$lambda$33(showImportSheet$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv12);
                    it$iv10 = value$iv12;
                }
                $composer2.endReplaceGroup();
                SkillImportSheet(skillRepository, (Function0) it$iv10, $composer2, ($dirty2 & 14) | 48);
            }
            $composer2.endReplaceGroup();
            if (SkillsManagementScreen$lambda$9(deleteSkillId$delegate2) != null) {
                Iterator<T> it2 = SkillsManagementScreen$lambda$4(skills$delegate).iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it2.next();
                        it = (SkillRepository.Skill) next;
                    }
                } while (!Intrinsics.areEqual(it.getId(), SkillsManagementScreen$lambda$9(deleteSkillId$delegate2)));
                final SkillRepository.Skill skill = (SkillRepository.Skill) next;
                $composer2.startReplaceGroup(502436592);
                ComposerKt.sourceInformation($composer2, str);
                Object it$iv11 = $composer2.rememberedValue();
                if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                    deleteSkillId$delegate = deleteSkillId$delegate2;
                    Object value$iv13 = new Function0() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SkillsManagementScreenKt.SkillsManagementScreen$lambda$37$lambda$36(deleteSkillId$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv13);
                    it$iv11 = value$iv13;
                } else {
                    deleteSkillId$delegate = deleteSkillId$delegate2;
                }
                $composer2.endReplaceGroup();
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv11, ComposableLambdaKt.rememberComposableLambda(970762508, true, new C196710(skillRepository, deleteSkillId$delegate), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(1498156558, true, new AnonymousClass11(deleteSkillId$delegate), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(2025550608, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt.SkillsManagementScreen.12
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) {
                        String name;
                        ComposerKt.sourceInformation($composer4, "C397@18646L41:SkillsManagementScreen.kt#jsbuih");
                        if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                            $composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(2025550608, $changed2, -1, "com.openminis.app.ui.settings.SkillsManagementScreen.<anonymous> (SkillsManagementScreen.kt:397)");
                        }
                        SkillRepository.Skill skill2 = skill;
                        if (skill2 == null || (name = skill2.getName()) == null) {
                            name = KnowledgeIndex.SKILL;
                        }
                        TextKt.m3225Text4IGK_g("Delete " + name + "?", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer2, 54), ComposableSingletons$SkillsManagementScreenKt.INSTANCE.m12127getLambda9$app_githubDebug(), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16276);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function7 = function6;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function1<? super String, Unit> function9 = function4;
            final Function0<Unit> function10 = function7;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SkillsManagementScreenKt.SkillsManagementScreen$lambda$38(skillRepository, onBack, function9, function10, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<SkillRepository.Skill> SkillsManagementScreen$lambda$4(State<? extends List<SkillRepository.Skill>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    private static final boolean SkillsManagementScreen$lambda$6(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SkillsManagementScreen$lambda$7(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SkillsManagementScreen$lambda$10(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SkillsManagementScreen$lambda$9(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final boolean SkillsManagementScreen$lambda$12(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SkillsManagementScreen$lambda$13(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SkillsManagementScreen$lambda$15(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SkillsManagementScreen$lambda$16(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SkillsManagementScreen$lambda$19(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SkillsManagementScreen$lambda$20(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SkillsManagementScreen$lambda$22(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SkillsManagementScreen$lambda$23(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<SkillRepository.Skill> SkillsManagementScreen$lambda$29(State<? extends List<SkillRepository.Skill>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0084  */
    public static final List SkillsManagementScreen$lambda$28$lambda$27(MutableState $searchQuery$delegate, State $skills$delegate, MutableState $sortByModified$delegate, MutableState $sortAscending$delegate) {
        List base;
        boolean z;
        List sorted;
        String q = StringsKt.trim((CharSequence) SkillsManagementScreen$lambda$15($searchQuery$delegate)).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(q, "toLowerCase(...)");
        if (q.length() == 0) {
            base = SkillsManagementScreen$lambda$4($skills$delegate);
        } else {
            Iterable $this$filter$iv = SkillsManagementScreen$lambda$4($skills$delegate);
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                SkillRepository.Skill it = (SkillRepository.Skill) element$iv$iv;
                String lowerCase = it.getName().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) q, false, 2, (Object) null)) {
                    z = true;
                } else {
                    String lowerCase2 = it.getDescription().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) q, false, 2, (Object) null)) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            base = (List) destination$iv$iv;
        }
        if (!SkillsManagementScreen$lambda$19($sortByModified$delegate)) {
            List $this$sortedBy$iv = base;
            sorted = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillsManagementScreen$lambda$28$lambda$27$$inlined$sortedBy$2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    SkillRepository.Skill it2 = (SkillRepository.Skill) t;
                    String lowerCase3 = it2.getName().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                    SkillRepository.Skill it3 = (SkillRepository.Skill) t2;
                    String lowerCase4 = it3.getName().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                    return ComparisonsKt.compareValues(lowerCase3, lowerCase4);
                }
            });
        } else {
            List $this$sortedBy$iv2 = base;
            sorted = CollectionsKt.sortedWith($this$sortedBy$iv2, new Comparator() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillsManagementScreen$lambda$28$lambda$27$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    SkillRepository.Skill it2 = (SkillRepository.Skill) t;
                    SkillRepository.Skill it3 = (SkillRepository.Skill) t2;
                    return ComparisonsKt.compareValues(Long.valueOf(it2.getUpdatedAt()), Long.valueOf(it3.getUpdatedAt()));
                }
            });
        }
        return SkillsManagementScreen$lambda$22($sortAscending$delegate) ? sorted : CollectionsKt.reversed(sorted);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillsManagementScreen$4, reason: invalid class name */
    /* JADX INFO: compiled from: SkillsManagementScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $showAddMenu$delegate;
        final /* synthetic */ MutableState<Boolean> $sortAscending$delegate;
        final /* synthetic */ MutableState<Boolean> $sortByModified$delegate;
        final /* synthetic */ SharedPreferences $sortPrefs;

        AnonymousClass4(SharedPreferences sharedPreferences, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3) {
            this.$sortPrefs = sharedPreferences;
            this.$sortByModified$delegate = mutableState;
            this.$sortAscending$delegate = mutableState2;
            this.$showAddMenu$delegate = mutableState3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            ComposerKt.sourceInformation($composer, "C167@7680L2859,225@10573L22,225@10552L157:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1128709679, $changed, -1, "com.openminis.app.ui.settings.SkillsManagementScreen.<anonymous> (SkillsManagementScreen.kt:167)");
            }
            SharedPreferences sharedPreferences = this.$sortPrefs;
            MutableState<Boolean> mutableState = this.$sortByModified$delegate;
            MutableState<Boolean> mutableState2 = this.$sortAscending$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 772352582, "C168@7726L34,169@7798L27,169@7777L264,177@8189L28,178@8237L2288,175@8090L2435:SkillsManagementScreen.kt#jsbuih");
            $composer.startReplaceGroup(1826027896);
            ComposerKt.sourceInformation($composer, "CC(remember):SkillsManagementScreen.kt#9igjgp");
            Object value$iv = $composer.rememberedValue();
            if (value$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer.updateRememberedValue(value$iv);
            }
            final MutableState sortMenuExpanded$delegate = (MutableState) value$iv;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(1826030193);
            ComposerKt.sourceInformation($composer, "CC(remember):SkillsManagementScreen.kt#9igjgp");
            Object value$iv2 = $composer.rememberedValue();
            if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillsManagementScreen$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SkillsManagementScreenKt.AnonymousClass4.invoke$lambda$7$lambda$4$lambda$3(sortMenuExpanded$delegate);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
            }
            $composer.endReplaceGroup();
            IconButtonKt.IconButton((Function0) value$iv2, null, false, null, null, ComposableSingletons$SkillsManagementScreenKt.INSTANCE.m12100getLambda1$app_githubDebug(), $composer, 196614, 30);
            boolean zInvoke$lambda$7$lambda$1 = invoke$lambda$7$lambda$1(sortMenuExpanded$delegate);
            $composer.startReplaceGroup(1826042706);
            ComposerKt.sourceInformation($composer, "CC(remember):SkillsManagementScreen.kt#9igjgp");
            Object value$iv3 = $composer.rememberedValue();
            if (value$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillsManagementScreen$4$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SkillsManagementScreenKt.AnonymousClass4.invoke$lambda$7$lambda$6$lambda$5(sortMenuExpanded$delegate);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
            }
            $composer.endReplaceGroup();
            MinisMenuKt.m11118MinisMenuPrWQFw(zInvoke$lambda$7$lambda$1, (Function0) value$iv3, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, 0.0f, false, ComposableLambdaKt.rememberComposableLambda(496370531, true, new SkillsManagementScreenKt$SkillsManagementScreen$4$1$3(sharedPreferences, mutableState, sortMenuExpanded$delegate, mutableState2), $composer, 54), $composer, 48, 3072, 8188);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.startReplaceGroup(-942438963);
            ComposerKt.sourceInformation($composer, "CC(remember):SkillsManagementScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState3 = this.$showAddMenu$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillsManagementScreen$4$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SkillsManagementScreenKt.AnonymousClass4.invoke$lambda$9$lambda$8(mutableState3);
                    }
                };
                $composer.updateRememberedValue(value$iv4);
                it$iv = value$iv4;
            }
            $composer.endReplaceGroup();
            IconButtonKt.IconButton((Function0) it$iv, null, false, null, null, ComposableSingletons$SkillsManagementScreenKt.INSTANCE.m12122getLambda4$app_githubDebug(), $composer, 196614, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        private static final boolean invoke$lambda$7$lambda$1(MutableState<Boolean> mutableState) {
            MutableState<Boolean> $this$getValue$iv = mutableState;
            return $this$getValue$iv.getValue().booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$7$lambda$2(MutableState<Boolean> mutableState, boolean z) {
            mutableState.setValue(Boolean.valueOf(z));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$4$lambda$3(MutableState $sortMenuExpanded$delegate) {
            invoke$lambda$7$lambda$2($sortMenuExpanded$delegate, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6$lambda$5(MutableState $sortMenuExpanded$delegate) {
            invoke$lambda$7$lambda$2($sortMenuExpanded$delegate, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$8(MutableState $showAddMenu$delegate) {
            SkillsManagementScreenKt.SkillsManagementScreen$lambda$13($showAddMenu$delegate, true);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillsManagementScreen$5, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SkillsManagementScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C19695 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ State<List<SkillRepository.Skill>> $filteredSkills$delegate;
        final /* synthetic */ Function1<String, Unit> $onSkillClick;
        final /* synthetic */ MutableState<String> $searchQuery$delegate;
        final /* synthetic */ SkillRepository $skillRepository;
        final /* synthetic */ State<List<SkillRepository.Skill>> $skills$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        C19695(State<? extends List<SkillRepository.Skill>> state, MutableState<String> mutableState, State<? extends List<SkillRepository.Skill>> state2, Function1<? super String, Unit> function1, SkillRepository skillRepository, Context context) {
            this.$skills$delegate = state;
            this.$searchQuery$delegate = mutableState;
            this.$filteredSkills$delegate = state2;
            this.$onSkillClick = function1;
            this.$skillRepository = skillRepository;
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope SettingsScaffold, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(SettingsScaffold, "$this$SettingsScaffold");
            ComposerKt.sourceInformation($composer, "C246@11386L48,247@11457L45,248@11514L4982,245@11348L5148,345@16506L30:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1616700505, $changed, -1, "com.openminis.app.ui.settings.SkillsManagementScreen.<anonymous> (SkillsManagementScreen.kt:232)");
                }
                $composer.startReplaceGroup(-942428486);
                ComposerKt.sourceInformation($composer, "236@11064L50,235@11012L20,233@10926L402");
                if (!SkillsManagementScreenKt.SkillsManagementScreen$lambda$4(this.$skills$delegate).isEmpty()) {
                    String strSkillsManagementScreen$lambda$15 = SkillsManagementScreenKt.SkillsManagementScreen$lambda$15(this.$searchQuery$delegate);
                    String strStringResource = StringResources_androidKt.stringResource(R.string.skills_search_placeholder, $composer, 0);
                    Modifier modifierM839paddingqDBjuR0$default = PaddingKt.m839paddingqDBjuR0$default(PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), 0.0f, 2, null), 0.0f, Dp.m7946constructorimpl(12), 0.0f, 0.0f, 13, null);
                    $composer.startReplaceGroup(-942424917);
                    ComposerKt.sourceInformation($composer, "CC(remember):SkillsManagementScreen.kt#9igjgp");
                    final MutableState<String> mutableState = this.$searchQuery$delegate;
                    Object it$iv = $composer.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillsManagementScreen$5$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SkillsManagementScreenKt.C19695.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    DialogTextFieldKt.DialogTextField(strSkillsManagementScreen$lambda$15, (Function1) it$iv, modifierM839paddingqDBjuR0$default, strStringResource, false, true, false, false, 0, null, null, null, null, null, null, $composer, 197040, 0, 32720);
                }
                $composer.endReplaceGroup();
                SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.skill_section_installed, $composer, 0), StringResources_androidKt.stringResource(R.string.skill_section_footer, $composer, 0), null, ComposableLambdaKt.rememberComposableLambda(1889445493, true, new AnonymousClass2(this.$skills$delegate, this.$filteredSkills$delegate, this.$searchQuery$delegate, this.$onSkillClick, this.$skillRepository, this.$context), $composer, 54), $composer, 3072, 4);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(24)), $composer, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $searchQuery$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            SkillsManagementScreenKt.SkillsManagementScreen$lambda$16($searchQuery$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillsManagementScreen$5$2, reason: invalid class name */
        /* JADX INFO: compiled from: SkillsManagementScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ Context $context;
            final /* synthetic */ State<List<SkillRepository.Skill>> $filteredSkills$delegate;
            final /* synthetic */ Function1<String, Unit> $onSkillClick;
            final /* synthetic */ MutableState<String> $searchQuery$delegate;
            final /* synthetic */ SkillRepository $skillRepository;
            final /* synthetic */ State<List<SkillRepository.Skill>> $skills$delegate;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass2(State<? extends List<SkillRepository.Skill>> state, State<? extends List<SkillRepository.Skill>> state2, MutableState<String> mutableState, Function1<? super String, Unit> function1, SkillRepository skillRepository, Context context) {
                this.$skills$delegate = state;
                this.$filteredSkills$delegate = state2;
                this.$searchQuery$delegate = mutableState;
                this.$onSkillClick = function1;
                this.$skillRepository = skillRepository;
                this.$context = context;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                Object value$iv;
                Function0<ComposeUiNode> function0;
                Function0 function1;
                boolean z;
                Function0<ComposeUiNode> function2;
                Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                ComposerKt.sourceInformation($composer, "C:SkillsManagementScreen.kt#jsbuih");
                if (($changed & 17) == 16 && $composer.getSkipping()) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1889445493, $changed, -1, "com.openminis.app.ui.settings.SkillsManagementScreen.<anonymous>.<anonymous> (SkillsManagementScreen.kt:249)");
                }
                String str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                String str2 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                if (SkillsManagementScreenKt.SkillsManagementScreen$lambda$4(this.$skills$delegate).isEmpty()) {
                    $composer.startReplaceGroup(776123204);
                    ComposerKt.sourceInformation($composer, "252@11700L1156");
                    Modifier modifier$iv$iv = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(24));
                    Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                    ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, centerHorizontally, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                    int $changed$iv$iv = (438 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function2 = constructor;
                        $composer.createNode(function2);
                    } else {
                        function2 = constructor;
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
                    int i2 = ((438 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, 555840818, "C263@12253L11,259@12042L281,266@12374L42,267@12464L10,268@12533L11,265@12344L233,271@12628L43,272@12719L10,273@12787L11,270@12598L240:SkillsManagementScreen.kt#jsbuih");
                    ImageVector description = DescriptionKt.getDescription(Icons.Outlined.INSTANCE);
                    Modifier modifierM887size3ABfNKs = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(36));
                    long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant();
                    IconKt.m2682Iconww6aTOc(description, (String) null, modifierM887size3ABfNKs, Color.m5201copywmQWz5c(onSurfaceVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant) : 0.3f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant) : 0.0f), $composer, 432, 0);
                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.skill_empty_title, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleSmall(), $composer, 0, 0, 65530);
                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.skill_empty_action, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endReplaceGroup();
                } else if (SkillsManagementScreenKt.SkillsManagementScreen$lambda$29(this.$filteredSkills$delegate).isEmpty()) {
                    $composer.startReplaceGroup(777440828);
                    ComposerKt.sourceInformation($composer, "278@12957L60,279@13061L10,280@13125L11,277@12924L400");
                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.skills_search_no_match, new Object[]{SkillsManagementScreenKt.SkillsManagementScreen$lambda$15(this.$searchQuery$delegate)}, $composer, 0), PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(24)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 48, 0, 65528);
                    $composer.endReplaceGroup();
                } else {
                    Composer composer = $composer;
                    composer.startReplaceGroup(777959334);
                    ComposerKt.sourceInformation(composer, "*292@13815L44,293@13942L7,294@13970L2484");
                    Iterable $this$forEachIndexed$iv = SkillsManagementScreenKt.SkillsManagementScreen$lambda$29(this.$filteredSkills$delegate);
                    final Function1<String, Unit> function3 = this.$onSkillClick;
                    State<List<SkillRepository.Skill>> state = this.$filteredSkills$delegate;
                    SkillRepository skillRepository = this.$skillRepository;
                    Context context = this.$context;
                    int index$iv = 0;
                    for (Object item$iv : $this$forEachIndexed$iv) {
                        int index$iv2 = index$iv + 1;
                        if (index$iv < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        final SkillRepository.Skill skill = (SkillRepository.Skill) item$iv;
                        int index = index$iv;
                        Pair<ImageVector, Color> pairSourceIconAndColor = SkillRowItemKt.sourceIconAndColor(skill.getImportSource());
                        ImageVector badgeIcon = pairSourceIconAndColor.component1();
                        long badgeColor = pairSourceIconAndColor.component2().m5213unboximpl();
                        String sourceUrl = SkillSourceUrl.INSTANCE.copyable(skill);
                        String id = skill.getId();
                        composer.startReplaceGroup(156533665);
                        ComposerKt.sourceInformation(composer, "CC(remember):SkillsManagementScreen.kt#9igjgp");
                        boolean invalid$iv = composer.changed(id);
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            value$iv = it$iv;
                        }
                        final MutableState menuExpanded$delegate = (MutableState) value$iv;
                        $composer.endReplaceGroup();
                        ProvidableCompositionLocal<HapticFeedback> localHapticFeedback = CompositionLocalsKt.getLocalHapticFeedback();
                        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume = composer.consume(localHapticFeedback);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        final HapticFeedback haptic = (HapticFeedback) objConsume;
                        ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Modifier modifier$iv = Modifier.INSTANCE;
                        Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                        SkillRepository skillRepository2 = skillRepository;
                        Context context2 = context;
                        MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                        int $changed$iv$iv2 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart(composer, -1159599143, str2);
                        int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                        CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                        String str3 = str2;
                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier(composer, modifier$iv);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer, -553112988, str);
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            function0 = constructor2;
                            composer.createNode(function0);
                        } else {
                            function0 = constructor2;
                            $composer.useNode();
                        }
                        String str4 = str;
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
                        ComposerKt.sourceInformationMarkerStart($composer, -665119509, "C300@14310L26,307@14693L908,295@13996L1628:SkillsManagementScreen.kt#jsbuih");
                        String name = skill.getName();
                        String it = skill.getDescription();
                        if (!(it.length() > 0)) {
                            it = null;
                        }
                        String strStripMarkdown = it != null ? SkillsManagementScreenKt.stripMarkdown(it) : null;
                        boolean z2 = index < SkillsManagementScreenKt.SkillsManagementScreen$lambda$29(state).size() - 1;
                        $composer.startReplaceGroup(117102209);
                        ComposerKt.sourceInformation($composer, "*302@14421L209");
                        if (sourceUrl == null) {
                            function1 = null;
                        } else {
                            $composer.startReplaceGroup(753016452);
                            ComposerKt.sourceInformation($composer, "CC(remember):SkillsManagementScreen.kt#9igjgp");
                            boolean invalid$iv2 = $composer.changedInstance(haptic) | $composer.changed(menuExpanded$delegate);
                            Object it$iv2 = $composer.rememberedValue();
                            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillsManagementScreen$5$2$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SkillsManagementScreenKt.C19695.AnonymousClass2.invoke$lambda$14$lambda$13$lambda$8$lambda$7$lambda$6(haptic, menuExpanded$delegate);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv2);
                                it$iv2 = value$iv2;
                            }
                            $composer.endReplaceGroup();
                            function1 = (Function0) it$iv2;
                        }
                        $composer.endReplaceGroup();
                        $composer.startReplaceGroup(117099502);
                        ComposerKt.sourceInformation($composer, "CC(remember):SkillsManagementScreen.kt#9igjgp");
                        boolean invalid$iv3 = $composer.changed(function3) | $composer.changed(skill);
                        Object it$iv3 = $composer.rememberedValue();
                        if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillsManagementScreen$5$2$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SkillsManagementScreenKt.C19695.AnonymousClass2.invoke$lambda$14$lambda$13$lambda$10$lambda$9(function3, skill);
                                }
                            };
                            $composer.updateRememberedValue(value$iv3);
                            it$iv3 = value$iv3;
                        }
                        $composer.endReplaceGroup();
                        SettingsComponentsKt.m12361SettingsRowGQfvpZY(name, strStripMarkdown, null, 0L, (Function0) it$iv3, true, z2, 0L, ComposableLambdaKt.rememberComposableLambda(-1362556955, true, new SkillsManagementScreenKt$SkillsManagementScreen$5$2$2$1$5(badgeIcon, badgeColor, skill, skillRepository2), $composer, 54), 0.0f, function1, $composer, 100859904, 0, 652);
                        $composer.startReplaceGroup(117142983);
                        ComposerKt.sourceInformation($composer, "328@15837L24,329@15889L521,326@15726L684");
                        if (sourceUrl != null) {
                            boolean zInvoke$lambda$14$lambda$2 = invoke$lambda$14$lambda$2(menuExpanded$delegate);
                            $composer.startReplaceGroup(117148364);
                            ComposerKt.sourceInformation($composer, "CC(remember):SkillsManagementScreen.kt#9igjgp");
                            boolean invalid$iv4 = $composer.changed(menuExpanded$delegate);
                            Object it$iv4 = $composer.rememberedValue();
                            if (invalid$iv4 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillsManagementScreen$5$2$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SkillsManagementScreenKt.C19695.AnonymousClass2.invoke$lambda$14$lambda$13$lambda$12$lambda$11(menuExpanded$delegate);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv4);
                                it$iv4 = value$iv4;
                            }
                            $composer.endReplaceGroup();
                            z = true;
                            MinisMenuKt.m11118MinisMenuPrWQFw(zInvoke$lambda$14$lambda$2, (Function0) it$iv4, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, 0.0f, false, ComposableLambdaKt.rememberComposableLambda(-1190375512, true, new SkillsManagementScreenKt$SkillsManagementScreen$5$2$2$1$7(menuExpanded$delegate, context2, sourceUrl), $composer, 54), $composer, 0, 3072, 8188);
                        } else {
                            z = true;
                        }
                        $composer.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        composer = $composer;
                        context = context2;
                        index$iv = index$iv2;
                        skillRepository = skillRepository2;
                        $this$forEachIndexed$iv = $this$forEachIndexed$iv;
                        str2 = str3;
                        str = str4;
                    }
                    $composer.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            private static final boolean invoke$lambda$14$lambda$2(MutableState<Boolean> mutableState) {
                MutableState<Boolean> $this$getValue$iv = mutableState;
                return $this$getValue$iv.getValue().booleanValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void invoke$lambda$14$lambda$3(MutableState<Boolean> mutableState, boolean z) {
                mutableState.setValue(Boolean.valueOf(z));
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$14$lambda$13$lambda$10$lambda$9(Function1 $onSkillClick, SkillRepository.Skill $skill) {
                $onSkillClick.invoke($skill.getId());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$14$lambda$13$lambda$8$lambda$7$lambda$6(HapticFeedback $haptic, MutableState $menuExpanded$delegate) {
                $haptic.mo5977performHapticFeedbackCdsT49E(HapticFeedbackType.INSTANCE.m5990getLongPress5zf0vsI());
                invoke$lambda$14$lambda$3($menuExpanded$delegate, true);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$14$lambda$13$lambda$12$lambda$11(MutableState $menuExpanded$delegate) {
                invoke$lambda$14$lambda$3($menuExpanded$delegate, false);
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillsManagementScreen$7, reason: invalid class name */
    /* JADX INFO: compiled from: SkillsManagementScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass7 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ Function0<Unit> $onMinisSkillsClick;
        final /* synthetic */ MutableState<Boolean> $showAddMenu$delegate;
        final /* synthetic */ MutableState<Boolean> $showImportSheet$delegate;

        AnonymousClass7(Function0<Unit> function0, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2) {
            this.$onMinisSkillsClick = function0;
            this.$showAddMenu$delegate = mutableState;
            this.$showImportSheet$delegate = mutableState2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope ModalBottomSheet, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            Function0<ComposeUiNode> function2;
            Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
            ComposerKt.sourceInformation($composer, "C352@16673L1593:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1638576767, $changed, -1, "com.openminis.app.ui.settings.SkillsManagementScreen.<anonymous> (SkillsManagementScreen.kt:352)");
                }
                Modifier modifier$iv = PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(32), 7, null);
                final Function0<Unit> function3 = this.$onMinisSkillsClick;
                final MutableState<Boolean> mutableState = this.$showAddMenu$delegate;
                final MutableState<Boolean> mutableState2 = this.$showImportSheet$delegate;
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
                int i2 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 781280520, "C356@16863L126,353@16743L707,367@17467L66,371@17670L124,368@17550L702:SkillsManagementScreen.kt#jsbuih");
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                $composer.startReplaceGroup(1826320372);
                ComposerKt.sourceInformation($composer, "CC(remember):SkillsManagementScreen.kt#9igjgp");
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillsManagementScreen$7$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SkillsManagementScreenKt.AnonymousClass7.invoke$lambda$6$lambda$1$lambda$0(mutableState, mutableState2);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                Modifier modifier$iv2 = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierFillMaxWidth$default, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv), Dp.m7946constructorimpl(20), Dp.m7946constructorimpl(14));
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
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
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i4 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 560911240, "C363@17170L92,364@17283L29,365@17338L49,365@17411L10,365@17333L99:SkillsManagementScreen.kt#jsbuih");
                IconKt.m2682Iconww6aTOc(DescriptionKt.getDescription(Icons.Outlined.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(22)), 0L, $composer, 432, 8);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer, 6);
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.skill_import_modal_title, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyLarge(), $composer, 0, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                DividerKt.m2604HorizontalDivider9IZ8Weo(PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(20), 0.0f, 2, null), 0.0f, 0L, $composer, 6, 6);
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                $composer.startReplaceGroup(1826346194);
                ComposerKt.sourceInformation($composer, "CC(remember):SkillsManagementScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changed(function3);
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillsManagementScreen$7$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SkillsManagementScreenKt.AnonymousClass7.invoke$lambda$6$lambda$4$lambda$3(function3, mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer.endReplaceGroup();
                Modifier modifier$iv3 = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierFillMaxWidth$default2, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv2), Dp.m7946constructorimpl(20), Dp.m7946constructorimpl(14));
                Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv3 = (384 << 3) & 112;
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
                    function2 = constructor3;
                    $composer.createNode(function2);
                } else {
                    function2 = constructor3;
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
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                int i6 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 561709707, "C378@17975L89,379@18085L29,380@18140L49,380@18213L10,380@18135L99:SkillsManagementScreen.kt#jsbuih");
                IconKt.m2682Iconww6aTOc(LanguageKt.getLanguage(Icons.Outlined.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(22)), 0L, $composer, 432, 8);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer, 6);
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.skill_minis_skills_modal, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyLarge(), $composer, 0, 0, 65534);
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
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$1$lambda$0(MutableState $showAddMenu$delegate, MutableState $showImportSheet$delegate) {
            SkillsManagementScreenKt.SkillsManagementScreen$lambda$13($showAddMenu$delegate, false);
            SkillsManagementScreenKt.SkillsManagementScreen$lambda$7($showImportSheet$delegate, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$4$lambda$3(Function0 $onMinisSkillsClick, MutableState $showAddMenu$delegate) {
            SkillsManagementScreenKt.SkillsManagementScreen$lambda$13($showAddMenu$delegate, false);
            $onMinisSkillsClick.invoke();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SkillsManagementScreen$lambda$32$lambda$31(MutableState $showAddMenu$delegate) {
        SkillsManagementScreen$lambda$13($showAddMenu$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SkillsManagementScreen$lambda$34$lambda$33(MutableState $showImportSheet$delegate) {
        SkillsManagementScreen$lambda$7($showImportSheet$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SkillsManagementScreen$lambda$37$lambda$36(MutableState $deleteSkillId$delegate) {
        $deleteSkillId$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillsManagementScreen$10, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SkillsManagementScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C196710 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $deleteSkillId$delegate;
        final /* synthetic */ SkillRepository $skillRepository;

        C196710(SkillRepository skillRepository, MutableState<String> mutableState) {
            this.$skillRepository = skillRepository;
            this.$deleteSkillId$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C400@18844L130,400@18818L217:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(970762508, $changed, -1, "com.openminis.app.ui.settings.SkillsManagementScreen.<anonymous> (SkillsManagementScreen.kt:400)");
            }
            $composer.startReplaceGroup(-942174183);
            ComposerKt.sourceInformation($composer, "CC(remember):SkillsManagementScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$skillRepository);
            final MutableState<String> mutableState = this.$deleteSkillId$delegate;
            final SkillRepository skillRepository = this.$skillRepository;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillsManagementScreen$10$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SkillsManagementScreenKt.C196710.invoke$lambda$2$lambda$1(mutableState, skillRepository);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$SkillsManagementScreenKt.INSTANCE.m12125getLambda7$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(MutableState $deleteSkillId$delegate, SkillRepository $skillRepository) {
            String it = SkillsManagementScreenKt.SkillsManagementScreen$lambda$9($deleteSkillId$delegate);
            if (it != null) {
                $skillRepository.delete(it);
            }
            SkillsManagementScreenKt.SkillsManagementScreen$lambda$10($deleteSkillId$delegate, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillsManagementScreen$11, reason: invalid class name */
    /* JADX INFO: compiled from: SkillsManagementScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass11 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $deleteSkillId$delegate;

        AnonymousClass11(MutableState<String> mutableState) {
            this.$deleteSkillId$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $deleteSkillId$delegate) {
            SkillsManagementScreenKt.SkillsManagementScreen$lambda$10($deleteSkillId$delegate, null);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C406@19123L24,406@19097L100:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1498156558, $changed, -1, "com.openminis.app.ui.settings.SkillsManagementScreen.<anonymous> (SkillsManagementScreen.kt:406)");
            }
            $composer.startReplaceGroup(-942165361);
            ComposerKt.sourceInformation($composer, "CC(remember):SkillsManagementScreen.kt#9igjgp");
            final MutableState<String> mutableState = this.$deleteSkillId$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillsManagementScreen$11$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SkillsManagementScreenKt.AnonymousClass11.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$SkillsManagementScreenKt.INSTANCE.m12126getLambda8$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    private static final void SkillImportSheet(final SkillRepository skillRepository, final Function0<Unit> function0, Composer $composer, int $changed) {
        Composer $composer2;
        final int i;
        final Function0<Unit> function1;
        Composer $composer3 = $composer.startRestartGroup(1949091990);
        ComposerKt.sourceInformation($composer3, "C(SkillImportSheet)P(1)420@19485L31,421@19540L33,422@19593L31,423@19649L31,424@19702L42,425@19766L34,426@19817L24,427@19873L7,432@20021L2357,430@19924L2454,474@22456L6029,474@22384L6101:SkillsManagementScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(skillRepository) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            i = $changed;
            function1 = function0;
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1949091990, $dirty2, -1, "com.openminis.app.ui.settings.SkillImportSheet (SkillsManagementScreen.kt:419)");
            }
            SheetState sheetState = ModalBottomSheetKt.rememberModalBottomSheetState(false, null, $composer3, 0, 3);
            $composer3.startReplaceGroup(-1083812175);
            ComposerKt.sourceInformation($composer3, "CC(remember):SkillsManagementScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableIntState selectedTab$delegate = (MutableIntState) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1083810481);
            ComposerKt.sourceInformation($composer3, "CC(remember):SkillsManagementScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState urlText$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1083808689);
            ComposerKt.sourceInformation($composer3, "CC(remember):SkillsManagementScreen.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            MutableState pasteContent$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1083806982);
            ComposerKt.sourceInformation($composer3, "CC(remember):SkillsManagementScreen.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            final MutableState errorText$delegate = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1083804942);
            ComposerKt.sourceInformation($composer3, "CC(remember):SkillsManagementScreen.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            MutableState isLoading$delegate = (MutableState) it$iv5;
            $composer3.endReplaceGroup();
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
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) objConsume;
            ActivityResultContracts.GetContent getContent = new ActivityResultContracts.GetContent();
            $composer3.startReplaceGroup(-1083794459);
            ComposerKt.sourceInformation($composer3, "CC(remember):SkillsManagementScreen.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(context) | $composer3.changedInstance(skillRepository) | (($dirty2 & 112) == 32);
            Object it$iv6 = $composer3.rememberedValue();
            if (invalid$iv || it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = new Function1() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SkillsManagementScreenKt.SkillImportSheet$lambda$56$lambda$55(context, skillRepository, function0, errorText$delegate, (Uri) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            $composer3.endReplaceGroup();
            ManagedActivityResultLauncher fileLauncher = ActivityResultRegistryKt.rememberLauncherForActivityResult(getContent, (Function1) it$iv6, $composer3, 0);
            $composer2 = $composer3;
            i = $changed;
            function1 = function0;
            ModalBottomSheetKt.m2774ModalBottomSheetdYc4hso(function0, null, sheetState, 0.0f, null, 0L, 0L, 0.0f, 0L, null, null, null, ComposableLambdaKt.rememberComposableLambda(-315003367, true, new AnonymousClass1(fileLauncher, context, selectedTab$delegate, errorText$delegate, urlText$delegate, pasteContent$delegate, function0, scope, skillRepository, isLoading$delegate), $composer3, 54), $composer2, ($dirty2 >> 3) & 14, 384, 4090);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SkillsManagementScreenKt.SkillImportSheet$lambda$57(skillRepository, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int SkillImportSheet$lambda$40(MutableIntState $selectedTab$delegate) {
        MutableIntState $this$getValue$iv = $selectedTab$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SkillImportSheet$lambda$43(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SkillImportSheet$lambda$44(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SkillImportSheet$lambda$46(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SkillImportSheet$lambda$47(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SkillImportSheet$lambda$49(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SkillImportSheet$lambda$50(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SkillImportSheet$lambda$52(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SkillImportSheet$lambda$53(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SkillImportSheet$lambda$56$lambda$55(Context $context, SkillRepository $skillRepository, Function0 $onDismiss, MutableState $errorText$delegate, Uri uri) {
        if (uri == null) {
            return Unit.INSTANCE;
        }
        try {
            InputStream inputStreamOpenInputStream = $context.getContentResolver().openInputStream(uri);
            byte[] bArr = null;
            if (inputStreamOpenInputStream != null) {
                InputStream inputStream = inputStreamOpenInputStream;
                try {
                    InputStream it = inputStream;
                    byte[] bytes = ByteStreamsKt.readBytes(it);
                    CloseableKt.closeFinally(inputStream, null);
                    bArr = bytes;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(inputStream, th);
                        throw th2;
                    }
                }
            }
            byte[] bytes2 = bArr;
            if (bytes2 != null) {
                boolean z = false;
                if (bytes2.length >= 4 && bytes2[0] == 80 && bytes2[1] == 75 && (bytes2[2] == 3 || bytes2[2] == 5 || bytes2[2] == 7)) {
                    z = true;
                }
                boolean isZip = z;
                if (isZip) {
                    SkillRepository.Skill result = $skillRepository.importFromArchive(new ByteArrayInputStream(bytes2));
                    if (result != null) {
                        $onDismiss.invoke();
                    } else {
                        $errorText$delegate.setValue("Invalid skill archive — no SKILL.md found at the root or one directory deep");
                    }
                } else {
                    String content = new String(bytes2, Charsets.UTF_8);
                    SkillRepository.Skill result2 = SkillRepository.importFromContent$default($skillRepository, content, SkillRepository.ImportSource.FILE, null, 4, null);
                    if (result2 != null) {
                        $onDismiss.invoke();
                    } else {
                        $errorText$delegate.setValue("Invalid SKILL.md content");
                    }
                }
                return Unit.INSTANCE;
            }
            $errorText$delegate.setValue("Failed to read file");
            return Unit.INSTANCE;
        } catch (Exception e) {
            $errorText$delegate.setValue("Failed to read file: " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillImportSheet$1, reason: invalid class name */
    /* JADX INFO: compiled from: SkillsManagementScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<String> $errorText$delegate;
        final /* synthetic */ ManagedActivityResultLauncher<String, Uri> $fileLauncher;
        final /* synthetic */ MutableState<Boolean> $isLoading$delegate;
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ MutableState<String> $pasteContent$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ MutableIntState $selectedTab$delegate;
        final /* synthetic */ SkillRepository $skillRepository;
        final /* synthetic */ MutableState<String> $urlText$delegate;

        AnonymousClass1(ManagedActivityResultLauncher<String, Uri> managedActivityResultLauncher, Context context, MutableIntState mutableIntState, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, Function0<Unit> function0, CoroutineScope coroutineScope, SkillRepository skillRepository, MutableState<Boolean> mutableState4) {
            this.$fileLauncher = managedActivityResultLauncher;
            this.$context = context;
            this.$selectedTab$delegate = mutableIntState;
            this.$errorText$delegate = mutableState;
            this.$urlText$delegate = mutableState2;
            this.$pasteContent$delegate = mutableState3;
            this.$onDismiss = function0;
            this.$scope = coroutineScope;
            this.$skillRepository = skillRepository;
            this.$isLoading$delegate = mutableState4;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:86:0x0729  */
        /* JADX WARN: Code duplicated, block: B:87:0x072c  */
        /* JADX WARN: Code duplicated, block: B:89:0x0738  */
        /* JADX WARN: Code duplicated, block: B:90:0x073b  */
        public final void invoke(ColumnScope ModalBottomSheet, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            MeasurePolicy measurePolicy$iv;
            boolean invalid$iv;
            Object it$iv;
            final MutableState<String> mutableState;
            final MutableState<String> mutableState2;
            boolean z;
            Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
            ComposerKt.sourceInformation($composer, "C475@22466L6013:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-315003367, $changed, -1, "com.openminis.app.ui.settings.SkillImportSheet.<anonymous> (SkillsManagementScreen.kt:475)");
                }
                Modifier modifier$iv = PaddingKt.m839paddingqDBjuR0$default(PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(8)), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(32), 7, null);
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(12));
                final ManagedActivityResultLauncher<String, Uri> managedActivityResultLauncher = this.$fileLauncher;
                final Context context = this.$context;
                final MutableIntState mutableIntState = this.$selectedTab$delegate;
                final MutableState<String> mutableState3 = this.$errorText$delegate;
                final MutableState<String> mutableState4 = this.$urlText$delegate;
                final MutableState<String> mutableState5 = this.$pasteContent$delegate;
                final Function0<Unit> function2 = this.$onDismiss;
                final CoroutineScope coroutineScope = this.$scope;
                final SkillRepository skillRepository = this.$skillRepository;
                final MutableState<Boolean> mutableState6 = this.$isLoading$delegate;
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                int $changed$iv$iv = (54 << 3) & 112;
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
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
                int i2 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 761518633, "C482@22734L49,482@22807L10,482@22729L101,484@22883L696,484@22844L735:SkillsManagementScreen.kt#jsbuih");
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.skill_import_modal_title, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), $composer, 0, 0, 65534);
                TabRowKt.m3130TabRowpAZo6Ak(SkillsManagementScreenKt.SkillImportSheet$lambda$40(mutableIntState), null, 0L, 0L, null, null, ComposableLambdaKt.rememberComposableLambda(-1839022169, true, new SkillsManagementScreenKt$SkillImportSheet$1$1$1(mutableIntState, mutableState3), $composer, 54), $composer, 1572864, 62);
                switch (SkillsManagementScreenKt.SkillImportSheet$lambda$40(mutableIntState)) {
                    case 0:
                        $composer.startReplaceGroup(762261299);
                        ComposerKt.sourceInformation($composer, "499@23687L53,500@23788L10,501@23856L11,498@23657L250,503@23928L29,507@24150L53,506@24076L34,504@23978L344");
                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.skill_import_url_instruction, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65530);
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer, 6);
                        String strSkillImportSheet$lambda$43 = SkillsManagementScreenKt.SkillImportSheet$lambda$43(mutableState4);
                        String strStringResource = StringResources_androidKt.stringResource(R.string.skill_import_url_placeholder, $composer, 0);
                        boolean z2 = SkillsManagementScreenKt.SkillImportSheet$lambda$49(mutableState3) != null;
                        $composer.startReplaceGroup(994433840);
                        ComposerKt.sourceInformation($composer, "CC(remember):SkillsManagementScreen.kt#9igjgp");
                        Object it$iv2 = $composer.rememberedValue();
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillImportSheet$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SkillsManagementScreenKt.AnonymousClass1.invoke$lambda$9$lambda$1$lambda$0(mutableState4, mutableState3, (String) obj);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                            it$iv2 = value$iv;
                        }
                        $composer.endReplaceGroup();
                        DialogTextFieldKt.DialogTextField(strSkillImportSheet$lambda$43, (Function1) it$iv2, null, strStringResource, z2, true, false, false, 0, null, null, null, null, null, null, $composer, 196656, 0, 32708);
                        $composer.endReplaceGroup();
                        Unit unit = Unit.INSTANCE;
                        break;
                    case 1:
                        $composer.startReplaceGroup(762985335);
                        ComposerKt.sourceInformation($composer, "514@24414L55,515@24517L10,516@24585L11,513@24384L252,518@24657L29,524@25005L10,521@24810L39,519@24707L434");
                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.skill_import_paste_instruction, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65530);
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer, 6);
                        String strSkillImportSheet$lambda$46 = SkillsManagementScreenKt.SkillImportSheet$lambda$46(mutableState5);
                        Modifier modifierM873height3ABfNKs = SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(200));
                        TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall();
                        TextStyle textStyleM7406copyp1EtxEg = bodySmall.m7406copyp1EtxEg((16777183 & 1) != 0 ? bodySmall.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? bodySmall.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? bodySmall.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? bodySmall.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? bodySmall.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? bodySmall.spanStyle.getFontFamily() : FontFamily.INSTANCE.getMonospace(), (16777183 & 64) != 0 ? bodySmall.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? bodySmall.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? bodySmall.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? bodySmall.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? bodySmall.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? bodySmall.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? bodySmall.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? bodySmall.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? bodySmall.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? bodySmall.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? bodySmall.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? bodySmall.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? bodySmall.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? bodySmall.platformStyle : null, (16777183 & 1048576) != 0 ? bodySmall.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? bodySmall.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? bodySmall.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? bodySmall.paragraphStyle.getTextMotion() : null);
                        boolean z3 = SkillsManagementScreenKt.SkillImportSheet$lambda$49(mutableState3) != null;
                        $composer.startReplaceGroup(994457333);
                        ComposerKt.sourceInformation($composer, "CC(remember):SkillsManagementScreen.kt#9igjgp");
                        Object it$iv3 = $composer.rememberedValue();
                        if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillImportSheet$1$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SkillsManagementScreenKt.AnonymousClass1.invoke$lambda$9$lambda$3$lambda$2(mutableState5, mutableState3, (String) obj);
                                }
                            };
                            $composer.updateRememberedValue(value$iv2);
                            it$iv3 = value$iv2;
                        }
                        $composer.endReplaceGroup();
                        DialogTextFieldKt.DialogTextField(strSkillImportSheet$lambda$46, (Function1) it$iv3, modifierM873height3ABfNKs, null, z3, false, false, false, 0, null, null, null, null, textStyleM7406copyp1EtxEg, null, $composer, 197040, 0, 24520);
                        $composer.endReplaceGroup();
                        Unit unit2 = Unit.INSTANCE;
                        break;
                    case 2:
                        $composer.startReplaceGroup(763790901);
                        ComposerKt.sourceInformation($composer, "530@25233L54,531@25335L10,532@25403L11,529@25203L251,535@25526L69,534@25475L263");
                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.skill_import_file_instruction, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65530);
                        $composer.startReplaceGroup(994480275);
                        ComposerKt.sourceInformation($composer, "CC(remember):SkillsManagementScreen.kt#9igjgp");
                        boolean invalid$iv2 = $composer.changedInstance(managedActivityResultLauncher) | $composer.changedInstance(context);
                        Object it$iv4 = $composer.rememberedValue();
                        if (invalid$iv2 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillImportSheet$1$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SkillsManagementScreenKt.AnonymousClass1.invoke$lambda$9$lambda$5$lambda$4(managedActivityResultLauncher, context);
                                }
                            };
                            $composer.updateRememberedValue(value$iv3);
                            it$iv4 = value$iv3;
                        }
                        $composer.endReplaceGroup();
                        MinisButtonKt.MinisTextButton((Function0) it$iv4, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, null, null, null, null, null, null, ComposableSingletons$SkillsManagementScreenKt.INSTANCE.m12104getLambda13$app_githubDebug(), $composer, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
                        $composer.endReplaceGroup();
                        Unit unit3 = Unit.INSTANCE;
                        break;
                    default:
                        $composer.startReplaceGroup(764357364);
                        $composer.endReplaceGroup();
                        Unit unit4 = Unit.INSTANCE;
                        break;
                }
                $composer.startReplaceGroup(994488619);
                ComposerKt.sourceInformation($composer, "542@25865L11,542@25906L10,542@25825L102");
                if (SkillsManagementScreenKt.SkillImportSheet$lambda$49(mutableState3) != null) {
                    String strSkillImportSheet$lambda$49 = SkillsManagementScreenKt.SkillImportSheet$lambda$49(mutableState3);
                    Intrinsics.checkNotNull(strSkillImportSheet$lambda$49);
                    TextKt.m3225Text4IGK_g(strSkillImportSheet$lambda$49, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65530);
                }
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(994496448);
                ComposerKt.sourceInformation($composer, "546@25994L2461");
                if (SkillsManagementScreenKt.SkillImportSheet$lambda$40(mutableIntState) < 2) {
                    Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getEnd();
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                    MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                    int $changed$iv$iv2 = (54 << 3) & 112;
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
                        function1 = constructor2;
                        $composer.createNode(function1);
                    } else {
                        function1 = constructor2;
                        $composer.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        measurePolicy$iv = measurePolicy$iv3;
                    } else {
                        measurePolicy$iv = measurePolicy$iv3;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                        int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        int i4 = ((54 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -1652065198, "C547@26097L85,549@26254L1890,576@28313L124,548@26203L2234:SkillsManagementScreen.kt#jsbuih");
                        MinisButtonKt.MinisTextButton(function2, null, false, null, null, null, null, null, null, ComposableSingletons$SkillsManagementScreenKt.INSTANCE.m12105getLambda14$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
                        $composer.startReplaceGroup(-1300213841);
                        ComposerKt.sourceInformation($composer, "CC(remember):SkillsManagementScreen.kt#9igjgp");
                        invalid$iv = $composer.changedInstance(context) | $composer.changedInstance(coroutineScope) | $composer.changedInstance(skillRepository) | $composer.changed(function2);
                        it$iv = $composer.rememberedValue();
                        if (!invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                            mutableState = mutableState5;
                            mutableState2 = mutableState4;
                            Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillImportSheet$1$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SkillsManagementScreenKt.AnonymousClass1.invoke$lambda$9$lambda$8$lambda$7$lambda$6(context, coroutineScope, skillRepository, function2, mutableIntState, mutableState2, mutableState3, mutableState6, mutableState);
                                }
                            };
                            $composer.updateRememberedValue(value$iv4);
                            it$iv = value$iv4;
                        } else {
                            mutableState = mutableState5;
                            mutableState2 = mutableState4;
                        }
                        Function0 function3 = (Function0) it$iv;
                        r13.endReplaceGroup();
                        switch (SkillsManagementScreenKt.SkillImportSheet$lambda$40(mutableIntState)) {
                            case 0:
                                if (StringsKt.isBlank(SkillsManagementScreenKt.SkillImportSheet$lambda$43(mutableState2)) && !SkillsManagementScreenKt.SkillImportSheet$lambda$52(mutableState6)) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                break;
                            case 1:
                                if (StringsKt.isBlank(SkillsManagementScreenKt.SkillImportSheet$lambda$46(mutableState))) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                break;
                            default:
                                z = false;
                                break;
                        }
                        MinisButtonKt.MinisTextButton(function3, null, z, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(474015643, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillImportSheet$1$1$5$2
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                invoke(rowScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope MinisTextButton, Composer $composer2, int $changed2) {
                                int i5;
                                Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
                                ComposerKt.sourceInformation($composer2, "C576@28315L120:SkillsManagementScreen.kt#jsbuih");
                                if (($changed2 & 17) == 16 && $composer2.getSkipping()) {
                                    $composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(474015643, $changed2, -1, "com.openminis.app.ui.settings.SkillImportSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SkillsManagementScreen.kt:576)");
                                }
                                if (SkillsManagementScreenKt.SkillImportSheet$lambda$52(mutableState6)) {
                                    $composer2.startReplaceGroup(-954981603);
                                    ComposerKt.sourceInformation($composer2, "576@28335L49");
                                    i5 = R.string.skill_import_in_progress;
                                } else {
                                    $composer2.startReplaceGroup(-954979848);
                                    ComposerKt.sourceInformation($composer2, "576@28390L44");
                                    i5 = R.string.skill_import_submit;
                                }
                                String strStringResource2 = StringResources_androidKt.stringResource(i5, $composer2, 0);
                                $composer2.endReplaceGroup();
                                TextKt.m3225Text4IGK_g(strStringResource2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 0, 0, 131070);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer, 54), $composer, LZMA2Options.DICT_SIZE_MAX, 506);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    int i6 = ((54 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -1652065198, "C547@26097L85,549@26254L1890,576@28313L124,548@26203L2234:SkillsManagementScreen.kt#jsbuih");
                    MinisButtonKt.MinisTextButton(function2, null, false, null, null, null, null, null, null, ComposableSingletons$SkillsManagementScreenKt.INSTANCE.m12105getLambda14$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
                    $composer.startReplaceGroup(-1300213841);
                    ComposerKt.sourceInformation($composer, "CC(remember):SkillsManagementScreen.kt#9igjgp");
                    invalid$iv = $composer.changedInstance(context) | $composer.changedInstance(coroutineScope) | $composer.changedInstance(skillRepository) | $composer.changed(function2);
                    it$iv = $composer.rememberedValue();
                    if (!invalid$iv) {
                    }
                    mutableState = mutableState5;
                    mutableState2 = mutableState4;
                    Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillImportSheet$1$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SkillsManagementScreenKt.AnonymousClass1.invoke$lambda$9$lambda$8$lambda$7$lambda$6(context, coroutineScope, skillRepository, function2, mutableIntState, mutableState2, mutableState3, mutableState6, mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv5);
                    it$iv = value$iv5;
                    Function0 function4 = (Function0) it$iv;
                    r13.endReplaceGroup();
                    switch (SkillsManagementScreenKt.SkillImportSheet$lambda$40(mutableIntState)) {
                        case 0:
                            if (StringsKt.isBlank(SkillsManagementScreenKt.SkillImportSheet$lambda$43(mutableState2))) {
                            }
                            z = false;
                            break;
                        case 1:
                            if (StringsKt.isBlank(SkillsManagementScreenKt.SkillImportSheet$lambda$46(mutableState))) {
                                z = false;
                            } else {
                                z = true;
                            }
                            break;
                        default:
                            z = false;
                            break;
                    }
                    MinisButtonKt.MinisTextButton(function4, null, z, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(474015643, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillImportSheet$1$1$5$2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                            invoke(rowScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope MinisTextButton, Composer $composer2, int $changed2) {
                            int i7;
                            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
                            ComposerKt.sourceInformation($composer2, "C576@28315L120:SkillsManagementScreen.kt#jsbuih");
                            if (($changed2 & 17) == 16 && $composer2.getSkipping()) {
                                $composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(474015643, $changed2, -1, "com.openminis.app.ui.settings.SkillImportSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SkillsManagementScreen.kt:576)");
                            }
                            if (SkillsManagementScreenKt.SkillImportSheet$lambda$52(mutableState6)) {
                                $composer2.startReplaceGroup(-954981603);
                                ComposerKt.sourceInformation($composer2, "576@28335L49");
                                i7 = R.string.skill_import_in_progress;
                            } else {
                                $composer2.startReplaceGroup(-954979848);
                                ComposerKt.sourceInformation($composer2, "576@28390L44");
                                i7 = R.string.skill_import_submit;
                            }
                            String strStringResource2 = StringResources_androidKt.stringResource(i7, $composer2, 0);
                            $composer2.endReplaceGroup();
                            TextKt.m3225Text4IGK_g(strStringResource2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer, 54), $composer, LZMA2Options.DICT_SIZE_MAX, 506);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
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
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$1$lambda$0(MutableState $urlText$delegate, MutableState $errorText$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            SkillsManagementScreenKt.SkillImportSheet$lambda$44($urlText$delegate, it);
            SkillsManagementScreenKt.SkillImportSheet$lambda$50($errorText$delegate, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$3$lambda$2(MutableState $pasteContent$delegate, MutableState $errorText$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            SkillsManagementScreenKt.SkillImportSheet$lambda$47($pasteContent$delegate, it);
            SkillsManagementScreenKt.SkillImportSheet$lambda$50($errorText$delegate, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$5$lambda$4(ManagedActivityResultLauncher $fileLauncher, Context $context) {
            SafePickerLaunchKt.safeLaunchPicker$default($fileLauncher, "*/*", $context, "SkillsManagement", 0, 8, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$8$lambda$7$lambda$6(Context $context, CoroutineScope $scope, SkillRepository $skillRepository, Function0 $onDismiss, MutableIntState $selectedTab$delegate, MutableState $urlText$delegate, MutableState $errorText$delegate, MutableState $isLoading$delegate, MutableState $pasteContent$delegate) {
            switch (SkillsManagementScreenKt.SkillImportSheet$lambda$40($selectedTab$delegate)) {
                case 0:
                    if (StringsKt.isBlank(SkillsManagementScreenKt.SkillImportSheet$lambda$43($urlText$delegate))) {
                        SkillsManagementScreenKt.SkillImportSheet$lambda$50($errorText$delegate, $context.getString(R.string.skill_import_error_no_url));
                        return Unit.INSTANCE;
                    }
                    SkillsManagementScreenKt.SkillImportSheet$lambda$53($isLoading$delegate, true);
                    BuildersKt__Builders_commonKt.launch$default($scope, null, null, new SkillsManagementScreenKt$SkillImportSheet$1$1$5$1$1$1($skillRepository, $onDismiss, $context, $urlText$delegate, $errorText$delegate, $isLoading$delegate, null), 3, null);
                    break;
                    break;
                case 1:
                    SkillRepository.Skill result = SkillRepository.importFromContent$default($skillRepository, SkillsManagementScreenKt.SkillImportSheet$lambda$46($pasteContent$delegate), null, null, 6, null);
                    if (result == null) {
                        SkillsManagementScreenKt.SkillImportSheet$lambda$50($errorText$delegate, $context.getString(R.string.skill_import_error_format));
                    } else {
                        $onDismiss.invoke();
                    }
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    private static final String downloadSkillFromUrl(String url) throws IOException {
        String rawUrl;
        if (StringsKt.contains$default((CharSequence) url, (CharSequence) "github.com", false, 2, (Object) null) && StringsKt.contains$default((CharSequence) url, (CharSequence) "/blob/", false, 2, (Object) null)) {
            rawUrl = StringsKt.replace$default(StringsKt.replace$default(url, "github.com", "raw.githubusercontent.com", false, 4, (Object) null), "/blob/", "/", false, 4, (Object) null);
        } else if (!StringsKt.contains$default((CharSequence) url, (CharSequence) "github.com", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) url, (CharSequence) "raw.githubusercontent.com", false, 2, (Object) null)) {
            rawUrl = url;
        } else {
            String withFile = !StringsKt.endsWith$default(url, "SKILL.md", false, 2, (Object) null) ? url + "/SKILL.md" : url;
            rawUrl = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(withFile, "github.com", "raw.githubusercontent.com", false, 4, (Object) null), "/blob/", "/", false, 4, (Object) null), "/tree/", "/", false, 4, (Object) null);
        }
        NetworkUrlRequest.Response responseOpen = NetworkUrlRequest.INSTANCE.open("default", rawUrl, (24 & 4) != 0 ? ShareTarget.METHOD_GET : null, (24 & 8) != 0 ? MapsKt.emptyMap() : null, (24 & 16) != 0 ? null : null, (24 & 32) != 0 ? null : Integer.valueOf(PastedTextBufferKt.PASTE_AS_FILE_THRESHOLD), (24 & 64) != 0 ? null : Integer.valueOf(PastedTextBufferKt.PASTE_AS_FILE_THRESHOLD));
        try {
            NetworkUrlRequest.Response r = responseOpen;
            String strText = r.getCode() == 200 ? r.text() : null;
            CloseableKt.closeFinally(responseOpen, null);
            return strText;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(responseOpen, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SkillDetailScreen$lambda$60$lambda$59(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        return Unit.INSTANCE;
    }

    public static final void SkillDetailScreen(final String skillId, final SkillRepository skillRepository, final Function0<Unit> onBack, Function2<? super String, ? super String, Unit> function2, Composer $composer, final int $changed, final int i) {
        Function2<? super String, ? super String, Unit> function3;
        Function2<? super String, ? super String, Unit> function4;
        Object next;
        boolean z;
        String strStringResource;
        Composer $composer2;
        final SkillRepository.Skill skill;
        final MutableState showEditNameDialog$delegate;
        SkillRepository.Skill it;
        Intrinsics.checkNotNullParameter(skillId, "skillId");
        Intrinsics.checkNotNullParameter(skillRepository, "skillRepository");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer $composer3 = $composer.startRestartGroup(1506250498);
        ComposerKt.sourceInformation($composer3, "C(SkillDetailScreen)P(2,3)607@29685L11,609@29743L16,611@29828L34,616@30019L34,621@30358L34,622@30413L39,628@30818L60,631@31056L34,632@31107L24,633@31163L7,634@31204L193,634@31175L222,642@31525L1519,640@31427L1617,680@33521L1937,722@35466L11355,679@33494L13327,955@47958L11,954@47883L30,964@48324L470,975@48824L138,957@48096L198,953@47839L1134:SkillsManagementScreen.kt#jsbuih");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(skillId) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(skillRepository) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(onBack) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
            function3 = function2;
        } else if (($changed & 3072) == 0) {
            function3 = function2;
            $dirty |= $composer3.changedInstance(function3) ? 2048 : 1024;
        } else {
            function3 = function2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            function4 = function3;
            $composer2 = $composer3;
        } else {
            if (i2 != 0) {
                $composer3.startReplaceGroup(504696946);
                ComposerKt.sourceInformation($composer3, "CC(remember):SkillsManagementScreen.kt#9igjgp");
                Object it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function2() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SkillsManagementScreenKt.SkillDetailScreen$lambda$60$lambda$59((String) obj, (String) obj2);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer3.endReplaceGroup();
                function4 = (Function2) it$iv;
            } else {
                function4 = function3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1506250498, $dirty2, -1, "com.openminis.app.ui.settings.SkillDetailScreen (SkillsManagementScreen.kt:608)");
            }
            State skills$delegate = SnapshotStateKt.collectAsState(skillRepository.getSkills(), null, $composer3, 0, 1);
            Iterator<T> it2 = SkillDetailScreen$lambda$61(skills$delegate).iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it2.next();
                    it = (SkillRepository.Skill) next;
                }
            } while (!Intrinsics.areEqual(it.getId(), skillId));
            final SkillRepository.Skill skill2 = (SkillRepository.Skill) next;
            $composer3.startReplaceGroup(504701545);
            ComposerKt.sourceInformation($composer3, "CC(remember):SkillsManagementScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState deleted$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            if (skill2 == null && !SkillDetailScreen$lambda$64(deleted$delegate)) {
                onBack.invoke();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Function2<? super String, ? super String, Unit> function5 = function4;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SkillsManagementScreenKt.SkillDetailScreen$lambda$66(skillId, skillRepository, onBack, function5, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            if (skill2 == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    final Function2<? super String, ? super String, Unit> function6 = function4;
                    scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SkillsManagementScreenKt.SkillDetailScreen$lambda$67(skillId, skillRepository, onBack, function6, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer3.startReplaceGroup(504707657);
            ComposerKt.sourceInformation($composer3, "CC(remember):SkillsManagementScreen.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            final MutableState showDeleteDialog$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(504718505);
            ComposerKt.sourceInformation($composer3, "CC(remember):SkillsManagementScreen.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            MutableState showEditNameDialog$delegate2 = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(504720270);
            ComposerKt.sourceInformation($composer3, "CC(remember):SkillsManagementScreen.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(skill2.getName(), null, 2, null);
                $composer3.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            MutableState editName$delegate = (MutableState) it$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(504733251);
            ComposerKt.sourceInformation($composer3, "CC(remember):SkillsManagementScreen.kt#9igjgp");
            Object it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(UpdateStatus.Idle.INSTANCE, null, 2, null);
                $composer3.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            final MutableState updateStatus$delegate = (MutableState) it$iv6;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(504740841);
            ComposerKt.sourceInformation($composer3, "CC(remember):SkillsManagementScreen.kt#9igjgp");
            Object it$iv7 = $composer3.rememberedValue();
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv7);
                it$iv7 = value$iv7;
            }
            final MutableState isExporting$delegate = (MutableState) it$iv7;
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object value$iv$iv = $composer3.rememberedValue();
            if (value$iv$iv == Composer.INSTANCE.getEmpty()) {
                value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                $composer3.updateRememberedValue(value$iv$iv);
            }
            final CoroutineScope scope = (CoroutineScope) value$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) objConsume;
            UpdateStatus updateStatusSkillDetailScreen$lambda$78 = SkillDetailScreen$lambda$78(updateStatus$delegate);
            $composer3.startReplaceGroup(504745736);
            ComposerKt.sourceInformation($composer3, "CC(remember):SkillsManagementScreen.kt#9igjgp");
            SkillsManagementScreenKt$SkillDetailScreen$4$1 value$iv8 = $composer3.rememberedValue();
            if (value$iv8 == Composer.INSTANCE.getEmpty()) {
                value$iv8 = new SkillsManagementScreenKt$SkillDetailScreen$4$1(updateStatus$delegate, null);
                $composer3.updateRememberedValue(value$iv8);
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(updateStatusSkillDetailScreen$lambda$78, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv8, $composer3, 0);
            ActivityResultContracts.GetContent getContent = new ActivityResultContracts.GetContent();
            $composer3.startReplaceGroup(504757334);
            ComposerKt.sourceInformation($composer3, "CC(remember):SkillsManagementScreen.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(context) | $composer3.changedInstance(skillRepository) | $composer3.changed(skill2);
            Object it$iv8 = $composer3.rememberedValue();
            if (invalid$iv || it$iv8 == Composer.INSTANCE.getEmpty()) {
                Object value$iv9 = new Function1() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SkillsManagementScreenKt.SkillDetailScreen$lambda$86$lambda$85(context, skillRepository, skill2, updateStatus$delegate, (Uri) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv9);
                it$iv8 = value$iv9;
            }
            $composer3.endReplaceGroup();
            ManagedActivityResultLauncher fileUpdateLauncher = ActivityResultRegistryKt.rememberLauncherForActivityResult(getContent, (Function1) it$iv8, $composer3, 0);
            switch (WhenMappings.$EnumSwitchMapping$0[skill2.getImportSource().ordinal()]) {
                case 1:
                    z = false;
                    $composer3.startReplaceGroup(504807540);
                    ComposerKt.sourceInformation($composer3, "673@33140L45");
                    strStringResource = StringResources_androidKt.stringResource(R.string.skill_import_tab_url, $composer3, 0);
                    $composer3.endReplaceGroup();
                    break;
                case 2:
                    z = false;
                    $composer3.startReplaceGroup(504810456);
                    ComposerKt.sourceInformation($composer3, "674@33231L49");
                    strStringResource = StringResources_androidKt.stringResource(R.string.skill_detail_source_file, $composer3, 0);
                    $composer3.endReplaceGroup();
                    break;
                case 3:
                    z = false;
                    $composer3.startReplaceGroup(504813595);
                    ComposerKt.sourceInformation($composer3, "675@33329L52");
                    strStringResource = StringResources_androidKt.stringResource(R.string.skill_detail_source_bundled, $composer3, 0);
                    $composer3.endReplaceGroup();
                    break;
                case 4:
                    $composer3.startReplaceGroup(504816827);
                    ComposerKt.sourceInformation($composer3, "676@33430L52");
                    z = false;
                    strStringResource = StringResources_androidKt.stringResource(R.string.skill_detail_source_session, $composer3, 0);
                    $composer3.endReplaceGroup();
                    break;
                default:
                    $composer3.startReplaceGroup(504805611);
                    $composer3.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
            }
            String sourceLabel = strStringResource;
            $composer2 = $composer3;
            ScaffoldKt.m2940ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(-362310466, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt.SkillDetailScreen.5
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C682@33588L20,683@33643L217,688@33888L1545,681@33551L1897:SkillsManagementScreen.kt#jsbuih");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-362310466, $changed2, -1, "com.openminis.app.ui.settings.SkillDetailScreen.<anonymous> (SkillsManagementScreen.kt:681)");
                        }
                        final SkillRepository.Skill skill3 = skill2;
                        ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-858881034, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt.SkillDetailScreen.5.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer5, int $changed3) {
                                ComposerKt.sourceInformation($composer5, "C682@33590L16:SkillsManagementScreen.kt#jsbuih");
                                if (($changed3 & 3) == 2 && $composer5.getSkipping()) {
                                    $composer5.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-858881034, $changed3, -1, "com.openminis.app.ui.settings.SkillDetailScreen.<anonymous>.<anonymous> (SkillsManagementScreen.kt:682)");
                                }
                                TextKt.m3225Text4IGK_g(skill3.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 0, 0, 131070);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer4, 54);
                        final Function0<Unit> function0 = onBack;
                        OmegaTokensKt.m9420OmegaAppBarGHTll3U(composableLambdaRememberComposableLambda, null, ComposableLambdaKt.rememberComposableLambda(1154964344, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt.SkillDetailScreen.5.2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer5, int $changed3) {
                                ComposerKt.sourceInformation($composer5, "C684@33665L177:SkillsManagementScreen.kt#jsbuih");
                                if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1154964344, $changed3, -1, "com.openminis.app.ui.settings.SkillDetailScreen.<anonymous>.<anonymous> (SkillsManagementScreen.kt:684)");
                                    }
                                    IconButtonKt.IconButton(function0, null, false, null, null, ComposableSingletons$SkillsManagementScreenKt.INSTANCE.m12106getLambda15$app_githubDebug(), $composer5, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer5.skipToGroupEnd();
                            }
                        }, $composer4, 54), ComposableLambdaKt.rememberComposableLambda(-323487519, true, new AnonymousClass3(scope, skillRepository, skill2, context, isExporting$delegate), $composer4, 54), 0.0f, null, null, null, $composer4, 3462, 242);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillDetailScreen$5$3, reason: invalid class name */
                /* JADX INFO: compiled from: SkillsManagementScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass3 implements Function3<RowScope, Composer, Integer, Unit> {
                    final /* synthetic */ Context $context;
                    final /* synthetic */ MutableState<Boolean> $isExporting$delegate;
                    final /* synthetic */ CoroutineScope $scope;
                    final /* synthetic */ SkillRepository.Skill $skill;
                    final /* synthetic */ SkillRepository $skillRepository;

                    AnonymousClass3(CoroutineScope coroutineScope, SkillRepository skillRepository, SkillRepository.Skill skill, Context context, MutableState<Boolean> mutableState) {
                        this.$scope = coroutineScope;
                        this.$skillRepository = skillRepository;
                        this.$skill = skill;
                        this.$context = context;
                        this.$isExporting$delegate = mutableState;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                        invoke(rowScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope OmegaAppBar, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(OmegaAppBar, "$this$OmegaAppBar");
                        ComposerKt.sourceInformation($composer, "C695@34297L869,693@34203L1212:SkillsManagementScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-323487519, $changed, -1, "com.openminis.app.ui.settings.SkillDetailScreen.<anonymous>.<anonymous> (SkillsManagementScreen.kt:693)");
                            }
                            boolean z = !SkillsManagementScreenKt.SkillDetailScreen$lambda$81(this.$isExporting$delegate);
                            $composer.startReplaceGroup(415018186);
                            ComposerKt.sourceInformation($composer, "CC(remember):SkillsManagementScreen.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(this.$scope) | $composer.changedInstance(this.$skillRepository) | $composer.changed(this.$skill) | $composer.changedInstance(this.$context);
                            final CoroutineScope coroutineScope = this.$scope;
                            final MutableState<Boolean> mutableState = this.$isExporting$delegate;
                            final Context context = this.$context;
                            final SkillRepository skillRepository = this.$skillRepository;
                            final SkillRepository.Skill skill = this.$skill;
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillDetailScreen$5$3$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SkillsManagementScreenKt.AnonymousClass5.AnonymousClass3.invoke$lambda$1$lambda$0(coroutineScope, mutableState, context, skillRepository, skill);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            IconButtonKt.IconButton((Function0) it$iv, null, z, null, null, ComposableSingletons$SkillsManagementScreenKt.INSTANCE.m12107getLambda16$app_githubDebug(), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 26);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(CoroutineScope $scope, MutableState $isExporting$delegate, Context $context, SkillRepository $skillRepository, SkillRepository.Skill $skill) {
                        SkillsManagementScreenKt.SkillDetailScreen$lambda$82($isExporting$delegate, true);
                        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new SkillsManagementScreenKt$SkillDetailScreen$5$3$1$1$1($context, $skillRepository, $skill, $isExporting$delegate, null), 3, null);
                        return Unit.INSTANCE;
                    }
                }
            }, $composer3, 54), null, null, null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(1516190931, true, new AnonymousClass6(skill2, editName$delegate, showEditNameDialog$delegate2, context, sourceLabel, updateStatus$delegate, scope, skillRepository, fileUpdateLauncher, function4, showDeleteDialog$delegate), $composer2, 54), $composer2, 805306416, 509);
            $composer2.startReplaceGroup(505246232);
            ComposerKt.sourceInformation($composer2, "932@46903L28,935@47097L300,943@47427L136,933@46953L33,931@46859L715");
            if (SkillDetailScreen$lambda$69(showDeleteDialog$delegate)) {
                $composer2.startReplaceGroup(505247939);
                ComposerKt.sourceInformation($composer2, "CC(remember):SkillsManagementScreen.kt#9igjgp");
                Object it$iv9 = $composer2.rememberedValue();
                if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv10 = new Function0() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SkillsManagementScreenKt.SkillDetailScreen$lambda$88$lambda$87(showDeleteDialog$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv10);
                    it$iv9 = value$iv10;
                }
                $composer2.endReplaceGroup();
                skill = skill2;
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv9, ComposableLambdaKt.rememberComposableLambda(1857238679, true, new AnonymousClass8(skillRepository, skill2, onBack, deleted$delegate, showDeleteDialog$delegate), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(-66011751, true, new AnonymousClass9(showDeleteDialog$delegate), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(-1989262181, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt.SkillDetailScreen.10
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) {
                        ComposerKt.sourceInformation($composer4, "C933@46955L29:SkillsManagementScreen.kt#jsbuih");
                        if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                            $composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1989262181, $changed2, -1, "com.openminis.app.ui.settings.SkillDetailScreen.<anonymous> (SkillsManagementScreen.kt:933)");
                        }
                        TextKt.m3225Text4IGK_g("Delete " + skill.getName() + "?", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer2, 54), ComposableSingletons$SkillsManagementScreenKt.INSTANCE.m12114getLambda22$app_githubDebug(), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16276);
            } else {
                skill = skill2;
            }
            $composer2.endReplaceGroup();
            if (SkillDetailScreen$lambda$72(showEditNameDialog$delegate2)) {
                long surfaceContainerHigh = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceContainerHigh();
                $composer2.startReplaceGroup(505279301);
                ComposerKt.sourceInformation($composer2, "CC(remember):SkillsManagementScreen.kt#9igjgp");
                Object it$iv10 = $composer2.rememberedValue();
                if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                    showEditNameDialog$delegate = showEditNameDialog$delegate2;
                    Object value$iv11 = new Function0() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SkillsManagementScreenKt.SkillDetailScreen$lambda$90$lambda$89(showEditNameDialog$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv11);
                    it$iv10 = value$iv11;
                } else {
                    showEditNameDialog$delegate = showEditNameDialog$delegate2;
                }
                $composer2.endReplaceGroup();
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv10, ComposableLambdaKt.rememberComposableLambda(-81300618, true, new AnonymousClass12(skill, skillRepository, editName$delegate, showEditNameDialog$delegate), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(-2004551048, true, new AnonymousClass13(showEditNameDialog$delegate), $composer2, 54), null, ComposableSingletons$SkillsManagementScreenKt.INSTANCE.m12117getLambda25$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(-594459397, true, new AnonymousClass14(editName$delegate), $composer2, 54), null, surfaceContainerHigh, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16020);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup3 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup3 != null) {
            final Function2<? super String, ? super String, Unit> function7 = function4;
            scopeUpdateScopeEndRestartGroup3.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SkillsManagementScreenKt.SkillDetailScreen$lambda$91(skillId, skillRepository, onBack, function7, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final List<SkillRepository.Skill> SkillDetailScreen$lambda$61(State<? extends List<SkillRepository.Skill>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    private static final boolean SkillDetailScreen$lambda$64(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SkillDetailScreen$lambda$65(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean SkillDetailScreen$lambda$69(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SkillDetailScreen$lambda$70(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean SkillDetailScreen$lambda$72(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SkillDetailScreen$lambda$73(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SkillDetailScreen$lambda$75(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SkillDetailScreen$lambda$76(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UpdateStatus SkillDetailScreen$lambda$78(MutableState<UpdateStatus> mutableState) {
        MutableState<UpdateStatus> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SkillDetailScreen$lambda$81(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SkillDetailScreen$lambda$82(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SkillDetailScreen$lambda$86$lambda$85(Context $context, SkillRepository $skillRepository, SkillRepository.Skill $skill, MutableState $updateStatus$delegate, Uri uri) {
        UpdateStatus.Failed failed;
        if (uri == null) {
            return Unit.INSTANCE;
        }
        String string = $context.getString(R.string.skill_detail_status_reading);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        $updateStatus$delegate.setValue(new UpdateStatus.InProgress(string));
        try {
            InputStream inputStreamOpenInputStream = $context.getContentResolver().openInputStream(uri);
            String str = null;
            if (inputStreamOpenInputStream != null) {
                Reader inputStreamReader = new InputStreamReader(inputStreamOpenInputStream, Charsets.UTF_8);
                BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                try {
                    BufferedReader it = bufferedReader;
                    String text = TextStreamsKt.readText(it);
                    CloseableKt.closeFinally(bufferedReader, null);
                    str = text;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(bufferedReader, th);
                        throw th2;
                    }
                }
            }
            String content = str;
            String str2 = content;
            if (str2 == null || StringsKt.isBlank(str2)) {
                String string2 = $context.getString(R.string.skill_detail_error_empty);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                $updateStatus$delegate.setValue(new UpdateStatus.Failed(string2));
            } else {
                SkillRepository.ParsedSkill parsed = $skillRepository.parseSkillMdPublic(content);
                if (parsed == null) {
                    String string3 = $context.getString(R.string.skill_detail_error_invalid);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    $updateStatus$delegate.setValue(new UpdateStatus.Failed(string3));
                } else {
                    boolean ok = $skillRepository.update($skill.getId(), parsed.getName(), parsed.getDescription(), parsed.getBody());
                    if (ok) {
                        failed = UpdateStatus.Done.INSTANCE;
                    } else {
                        String string4 = $context.getString(R.string.skill_detail_error_update_failed);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        failed = new UpdateStatus.Failed(string4);
                    }
                    $updateStatus$delegate.setValue(failed);
                }
            }
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "unknown";
            }
            $updateStatus$delegate.setValue(new UpdateStatus.Failed("Failed to read file: " + message));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillDetailScreen$6, reason: invalid class name */
    /* JADX INFO: compiled from: SkillsManagementScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass6 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<String> $editName$delegate;
        final /* synthetic */ ManagedActivityResultLauncher<String, Uri> $fileUpdateLauncher;
        final /* synthetic */ Function2<String, String, Unit> $onFileClick;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ MutableState<Boolean> $showDeleteDialog$delegate;
        final /* synthetic */ MutableState<Boolean> $showEditNameDialog$delegate;
        final /* synthetic */ SkillRepository.Skill $skill;
        final /* synthetic */ SkillRepository $skillRepository;
        final /* synthetic */ String $sourceLabel;
        final /* synthetic */ MutableState<UpdateStatus> $updateStatus$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass6(SkillRepository.Skill skill, MutableState<String> mutableState, MutableState<Boolean> mutableState2, Context context, String str, MutableState<UpdateStatus> mutableState3, CoroutineScope coroutineScope, SkillRepository skillRepository, ManagedActivityResultLauncher<String, Uri> managedActivityResultLauncher, Function2<? super String, ? super String, Unit> function2, MutableState<Boolean> mutableState4) {
            this.$skill = skill;
            this.$editName$delegate = mutableState;
            this.$showEditNameDialog$delegate = mutableState2;
            this.$context = context;
            this.$sourceLabel = str;
            this.$updateStatus$delegate = mutableState3;
            this.$scope = coroutineScope;
            this.$skillRepository = skillRepository;
            this.$fileUpdateLauncher = managedActivityResultLauncher;
            this.$onFileClick = function2;
            this.$showDeleteDialog$delegate = mutableState4;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(PaddingValues paddingValues, Composer composer, Integer num) {
            invoke(paddingValues, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(PaddingValues padding, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            int count$iv;
            Intrinsics.checkNotNullParameter(padding, "padding");
            ComposerKt.sourceInformation($composer, "C727@35624L21,723@35487L11328:SkillsManagementScreen.kt#jsbuih");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(padding) ? 4 : 2;
            }
            if (($dirty & 19) != 18 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1516190931, $dirty, -1, "com.openminis.app.ui.settings.SkillDetailScreen.<anonymous> (SkillsManagementScreen.kt:723)");
                }
                Modifier modifier$iv$iv = ScrollKt.verticalScroll$default(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null);
                SkillRepository.Skill skill = this.$skill;
                MutableState<String> mutableState = this.$editName$delegate;
                MutableState<Boolean> mutableState2 = this.$showEditNameDialog$delegate;
                Context context = this.$context;
                String str = this.$sourceLabel;
                MutableState<UpdateStatus> mutableState3 = this.$updateStatus$delegate;
                CoroutineScope coroutineScope = this.$scope;
                SkillRepository skillRepository = this.$skillRepository;
                ManagedActivityResultLauncher<String, Uri> managedActivityResultLauncher = this.$fileUpdateLauncher;
                Function2<String, String, Unit> function2 = this.$onFileClick;
                final MutableState<Boolean> mutableState4 = this.$showDeleteDialog$delegate;
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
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
                int i2 = ((0 >> 6) & 112) | 6;
                ColumnScope $this$invoke_u24lambda_u247 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -17623261, "C730@35720L2893,730@35706L2907,787@38978L4920,787@38964L4934,867@44005L19,887@44931L160,891@45136L1111,891@45104L1143,913@46289L30,915@46371L27,920@46627L11,919@46562L101,914@46332L429,926@46775L30:SkillsManagementScreen.kt#jsbuih");
                SkillsManagementScreenKt.DetailSection(null, ComposableLambdaKt.rememberComposableLambda(1233619665, true, new SkillsManagementScreenKt$SkillDetailScreen$6$1$1(skill, $this$invoke_u24lambda_u247, mutableState, mutableState2, context, str), $composer, 54), $composer, 48, 1);
                boolean isBusy = SkillsManagementScreenKt.SkillDetailScreen$lambda$78(mutableState3) instanceof UpdateStatus.InProgress;
                SkillsManagementScreenKt.DetailSection(null, ComposableLambdaKt.rememberComposableLambda(2087777416, true, new SkillsManagementScreenKt$SkillDetailScreen$6$1$2(skill, isBusy, context, coroutineScope, skillRepository, managedActivityResultLauncher, mutableState3, $this$invoke_u24lambda_u247), $composer, 54), $composer, 48, 1);
                Sequence<String> sequenceLineSequence = StringsKt.lineSequence(skill.getBody());
                $composer.startReplaceGroup(415327992);
                ComposerKt.sourceInformation($composer, "CC(remember):SkillsManagementScreen.kt#9igjgp");
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillDetailScreen$6$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(SkillsManagementScreenKt.AnonymousClass6.invoke$lambda$7$lambda$1$lambda$0((String) obj));
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                List previewLines = SequencesKt.toList(SequencesKt.take(SequencesKt.filter(sequenceLineSequence, (Function1) it$iv), 5));
                Iterable $this$count$iv = StringsKt.lines(skill.getBody());
                if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                    count$iv = 0;
                } else {
                    count$iv = 0;
                    for (Object element$iv : $this$count$iv) {
                        String it = (String) element$iv;
                        if (!StringsKt.isBlank(it) && (count$iv = count$iv + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                boolean hasMore = count$iv > 5;
                final String preview = CollectionsKt.joinToString$default(previewLines, StringUtils.LF, null, null, 0, null, null, 62, null) + (hasMore ? "\n…" : "");
                $composer.startReplaceGroup(415335223);
                ComposerKt.sourceInformation($composer, "872@44299L370,872@44261L408");
                if (preview.length() > 0) {
                    SkillsManagementScreenKt.DetailSection("Description", ComposableLambdaKt.rememberComposableLambda(278795948, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillDetailScreen$6$1$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer2, int $changed2) {
                            ComposerKt.sourceInformation($composer2, "C873@44321L330:SkillsManagementScreen.kt#jsbuih");
                            if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(278795948, $changed2, -1, "com.openminis.app.ui.settings.SkillDetailScreen.<anonymous>.<anonymous>.<anonymous> (SkillsManagementScreen.kt:873)");
                                }
                                Modifier modifier$iv = PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14));
                                String str2 = preview;
                                ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                                int $changed$iv$iv2 = (6 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer2.startReusableNode();
                                if ($composer2.getInserting()) {
                                    $composer2.createNode(constructor2);
                                } else {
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
                                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                int i4 = ((6 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer2, 1979054033, "C876@44502L11,877@44582L10,874@44390L239:SkillsManagementScreen.kt#jsbuih");
                                MarkdownTextKt.m11276MarkdownTextcf5BqRc(str2, null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                $composer2.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer2.skipToGroupEnd();
                        }
                    }, $composer, 54), $composer, 54, 0);
                }
                $composer.endReplaceGroup();
                String id = skill.getId();
                long updatedAt = skill.getUpdatedAt();
                $composer.startReplaceGroup(415357765);
                ComposerKt.sourceInformation($composer, "CC(remember):SkillsManagementScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changed(id) | $composer.changed(updatedAt);
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    List<String> listListSkillFiles = skillRepository.listSkillFiles(skill.getId());
                    if (listListSkillFiles.isEmpty()) {
                        listListSkillFiles = CollectionsKt.listOf("SKILL.md");
                    }
                    List<String> value$iv2 = listListSkillFiles;
                    $composer.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                List skillFiles = (List) it$iv2;
                $composer.endReplaceGroup();
                SkillsManagementScreenKt.DetailSection("Files", ComposableLambdaKt.rememberComposableLambda(1250982473, true, new SkillsManagementScreenKt$SkillDetailScreen$6$1$4(skillFiles, function2, skill, $this$invoke_u24lambda_u247), $composer, 54), $composer, 54, 0);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer, 6);
                $composer.startReplaceGroup(415403712);
                ComposerKt.sourceInformation($composer, "CC(remember):SkillsManagementScreen.kt#9igjgp");
                Object it$iv3 = $composer.rememberedValue();
                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillDetailScreen$6$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SkillsManagementScreenKt.AnonymousClass6.invoke$lambda$7$lambda$6$lambda$5(mutableState4);
                        }
                    };
                    $composer.updateRememberedValue(value$iv3);
                    it$iv3 = value$iv3;
                }
                $composer.endReplaceGroup();
                MinisButtonKt.MinisButton((Function0) it$iv3, PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), 0.0f, 2, null), false, null, ButtonDefaults.INSTANCE.m2341buttonColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), 0L, 0L, 0L, $composer, ButtonDefaults.$stable << 12, 14), null, null, null, null, ComposableSingletons$SkillsManagementScreenKt.INSTANCE.m12110getLambda19$app_githubDebug(), $composer, 805306422, 492);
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
        public static final boolean invoke$lambda$7$lambda$1$lambda$0(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return !StringsKt.isBlank(it);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6$lambda$5(MutableState $showDeleteDialog$delegate) {
            SkillsManagementScreenKt.SkillDetailScreen$lambda$70($showDeleteDialog$delegate, true);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SkillDetailScreen$lambda$88$lambda$87(MutableState $showDeleteDialog$delegate) {
        SkillDetailScreen$lambda$70($showDeleteDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillDetailScreen$8, reason: invalid class name */
    /* JADX INFO: compiled from: SkillsManagementScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass8 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $deleted$delegate;
        final /* synthetic */ Function0<Unit> $onBack;
        final /* synthetic */ MutableState<Boolean> $showDeleteDialog$delegate;
        final /* synthetic */ SkillRepository.Skill $skill;
        final /* synthetic */ SkillRepository $skillRepository;

        AnonymousClass8(SkillRepository skillRepository, SkillRepository.Skill skill, Function0<Unit> function0, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2) {
            this.$skillRepository = skillRepository;
            this.$skill = skill;
            this.$onBack = function0;
            this.$deleted$delegate = mutableState;
            this.$showDeleteDialog$delegate = mutableState2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C936@47141L181,936@47115L268:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1857238679, $changed, -1, "com.openminis.app.ui.settings.SkillDetailScreen.<anonymous> (SkillsManagementScreen.kt:936)");
            }
            $composer.startReplaceGroup(1234134683);
            ComposerKt.sourceInformation($composer, "CC(remember):SkillsManagementScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$skillRepository) | $composer.changed(this.$skill) | $composer.changed(this.$onBack);
            final SkillRepository skillRepository = this.$skillRepository;
            final SkillRepository.Skill skill = this.$skill;
            final Function0<Unit> function0 = this.$onBack;
            final MutableState<Boolean> mutableState = this.$deleted$delegate;
            final MutableState<Boolean> mutableState2 = this.$showDeleteDialog$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillDetailScreen$8$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SkillsManagementScreenKt.AnonymousClass8.invoke$lambda$1$lambda$0(skillRepository, skill, function0, mutableState, mutableState2);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$SkillsManagementScreenKt.INSTANCE.m12112getLambda20$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(SkillRepository $skillRepository, SkillRepository.Skill $skill, Function0 $onBack, MutableState $deleted$delegate, MutableState $showDeleteDialog$delegate) {
            SkillsManagementScreenKt.SkillDetailScreen$lambda$65($deleted$delegate, true);
            $skillRepository.delete($skill.getId());
            SkillsManagementScreenKt.SkillDetailScreen$lambda$70($showDeleteDialog$delegate, false);
            $onBack.invoke();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillDetailScreen$9, reason: invalid class name */
    /* JADX INFO: compiled from: SkillsManagementScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass9 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $showDeleteDialog$delegate;

        AnonymousClass9(MutableState<Boolean> mutableState) {
            this.$showDeleteDialog$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $showDeleteDialog$delegate) {
            SkillsManagementScreenKt.SkillDetailScreen$lambda$70($showDeleteDialog$delegate, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C944@47471L28,944@47445L104:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-66011751, $changed, -1, "com.openminis.app.ui.settings.SkillDetailScreen.<anonymous> (SkillsManagementScreen.kt:944)");
            }
            $composer.startReplaceGroup(1234145090);
            ComposerKt.sourceInformation($composer, "CC(remember):SkillsManagementScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$showDeleteDialog$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillDetailScreen$9$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SkillsManagementScreenKt.AnonymousClass9.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$SkillsManagementScreenKt.INSTANCE.m12113getLambda21$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SkillDetailScreen$lambda$90$lambda$89(MutableState $showEditNameDialog$delegate) {
        SkillDetailScreen$lambda$73($showEditNameDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillDetailScreen$14, reason: invalid class name */
    /* JADX INFO: compiled from: SkillsManagementScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass14 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $editName$delegate;

        AnonymousClass14(MutableState<String> mutableState) {
            this.$editName$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C960@48205L17,958@48114L166:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-594459397, $changed, -1, "com.openminis.app.ui.settings.SkillDetailScreen.<anonymous> (SkillsManagementScreen.kt:958)");
                }
                String strSkillDetailScreen$lambda$75 = SkillsManagementScreenKt.SkillDetailScreen$lambda$75(this.$editName$delegate);
                $composer.startReplaceGroup(1234168567);
                ComposerKt.sourceInformation($composer, "CC(remember):SkillsManagementScreen.kt#9igjgp");
                final MutableState<String> mutableState = this.$editName$delegate;
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillDetailScreen$14$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SkillsManagementScreenKt.AnonymousClass14.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                DialogTextFieldKt.DialogTextField(strSkillDetailScreen$lambda$75, (Function1) it$iv, null, null, false, true, false, false, 0, null, null, null, null, null, null, $composer, 196656, 0, 32732);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $editName$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            SkillsManagementScreenKt.SkillDetailScreen$lambda$76($editName$delegate, it);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillDetailScreen$12, reason: invalid class name */
    /* JADX INFO: compiled from: SkillsManagementScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass12 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $editName$delegate;
        final /* synthetic */ MutableState<Boolean> $showEditNameDialog$delegate;
        final /* synthetic */ SkillRepository.Skill $skill;
        final /* synthetic */ SkillRepository $skillRepository;

        AnonymousClass12(SkillRepository.Skill skill, SkillRepository skillRepository, MutableState<String> mutableState, MutableState<Boolean> mutableState2) {
            this.$skill = skill;
            this.$skillRepository = skillRepository;
            this.$editName$delegate = mutableState;
            this.$showEditNameDialog$delegate = mutableState2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C968@48511L160,967@48464L316:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-81300618, $changed, -1, "com.openminis.app.ui.settings.SkillDetailScreen.<anonymous> (SkillsManagementScreen.kt:965)");
                }
                final String trimmed = StringsKt.trim((CharSequence) SkillsManagementScreenKt.SkillDetailScreen$lambda$75(this.$editName$delegate)).toString();
                final boolean canSave = (trimmed.length() > 0) && !Intrinsics.areEqual(trimmed, this.$skill.getName());
                $composer.startReplaceGroup(1234178502);
                ComposerKt.sourceInformation($composer, "CC(remember):SkillsManagementScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changed(canSave) | $composer.changedInstance(this.$skillRepository) | $composer.changed(this.$skill) | $composer.changed(trimmed);
                final SkillRepository skillRepository = this.$skillRepository;
                final SkillRepository.Skill skill = this.$skill;
                final MutableState<Boolean> mutableState = this.$showEditNameDialog$delegate;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillDetailScreen$12$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SkillsManagementScreenKt.AnonymousClass12.invoke$lambda$1$lambda$0(canSave, skillRepository, skill, trimmed, mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                MinisButtonKt.MinisTextButton((Function0) it$iv, null, canSave, null, null, null, null, null, null, ComposableSingletons$SkillsManagementScreenKt.INSTANCE.m12115getLambda23$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 506);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(boolean $canSave, SkillRepository $skillRepository, SkillRepository.Skill $skill, String $trimmed, MutableState $showEditNameDialog$delegate) {
            if ($canSave) {
                SkillRepository.update$default($skillRepository, $skill.getId(), $trimmed, null, null, 12, null);
            }
            SkillsManagementScreenKt.SkillDetailScreen$lambda$73($showEditNameDialog$delegate, false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillDetailScreen$13, reason: invalid class name */
    /* JADX INFO: compiled from: SkillsManagementScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass13 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $showEditNameDialog$delegate;

        AnonymousClass13(MutableState<Boolean> mutableState) {
            this.$showEditNameDialog$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $showEditNameDialog$delegate) {
            SkillsManagementScreenKt.SkillDetailScreen$lambda$73($showEditNameDialog$delegate, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C976@48868L30,976@48842L106:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2004551048, $changed, -1, "com.openminis.app.ui.settings.SkillDetailScreen.<anonymous> (SkillsManagementScreen.kt:976)");
            }
            $composer.startReplaceGroup(1234189796);
            ComposerKt.sourceInformation($composer, "CC(remember):SkillsManagementScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$showEditNameDialog$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillDetailScreen$13$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SkillsManagementScreenKt.AnonymousClass13.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$SkillsManagementScreenKt.INSTANCE.m12116getLambda24$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DetailSection(String header, final Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed, final int i) {
        final String header2;
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        Composer $composer2 = $composer.startRestartGroup(-452926030);
        ComposerKt.sourceInformation($composer2, "C(DetailSection)P(1)988@49158L862:SkillsManagementScreen.kt#jsbuih");
        int $dirty = $changed;
        int i2 = i & 1;
        if (i2 != 0) {
            $dirty |= 6;
            header2 = header;
        } else if (($changed & 6) == 0) {
            header2 = header;
            $dirty |= $composer2.changed(header2) ? 4 : 2;
        } else {
            header2 = header;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 32 : 16;
        }
        if (($dirty & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            String header3 = i2 != 0 ? null : header2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-452926030, $dirty, -1, "com.openminis.app.ui.settings.DetailSection (SkillsManagementScreen.kt:987)");
            }
            Modifier modifier$iv = PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(20), 0.0f, 0.0f, 13, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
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
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i4 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -670823688, "C1006@49937L11,1001@49701L313:SkillsManagementScreen.kt#jsbuih");
            $composer2.startReplaceGroup(948191529);
            ComposerKt.sourceInformation($composer2, "993@49317L21,994@49378L10,995@49439L11,992@49281L401");
            if (header3 != null) {
                TextKt.m3225Text4IGK_g(LocaleAwareCaseKt.uppercaseForDisplay(header3, $composer2, $dirty & 14), PaddingKt.m836paddingVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(6)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, TextUnitKt.getSp(0.5d), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), $composer2, 12779568, 0, 65368);
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv2 = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), 0.0f, 2, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM())), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceContainerLow(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv2 = (0 << 3) & 112;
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
                function1 = constructor2;
                $composer2.createNode(function1);
            } else {
                function1 = constructor2;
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
            int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i6 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -440618609, "C1008@49995L9:SkillsManagementScreen.kt#jsbuih");
            function2.invoke($composer2, Integer.valueOf(($dirty >> 3) & 14));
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
            header2 = header3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SkillsManagementScreenKt.DetailSection$lambda$94(header2, function2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DetailRow(boolean clickable, Function0<Unit> function0, Function0<Unit> function1, final Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed, final int i) {
        boolean z;
        final Function0<Unit> function3;
        Function0<Unit> function4;
        Modifier.Companion companionM300clickableoSLSa3U;
        boolean clickable2;
        Function0<ComposeUiNode> function5;
        Composer $composer2 = $composer.startRestartGroup(-48922926);
        ComposerKt.sourceInformation($composer2, "C(DetailRow)P(!1,2,3)1017@50186L2,1021@50274L718:SkillsManagementScreen.kt#jsbuih");
        int $dirty = $changed;
        int i2 = i & 1;
        if (i2 != 0) {
            $dirty |= 6;
            z = clickable;
        } else if (($changed & 6) == 0) {
            z = clickable;
            $dirty |= $composer2.changed(z) ? 4 : 2;
        } else {
            z = clickable;
        }
        int i3 = i & 2;
        if (i3 != 0) {
            $dirty |= 48;
            function3 = function0;
        } else if (($changed & 48) == 0) {
            function3 = function0;
            $dirty |= $composer2.changedInstance(function3) ? 32 : 16;
        } else {
            function3 = function0;
        }
        int i4 = i & 4;
        if (i4 != 0) {
            $dirty |= 384;
            function4 = function1;
        } else if (($changed & 384) == 0) {
            function4 = function1;
            $dirty |= $composer2.changedInstance(function4) ? 256 : 128;
        } else {
            function4 = function1;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            clickable2 = z;
        } else {
            final boolean clickable3 = i2 != 0 ? false : z;
            if (i3 != 0) {
                $composer2.startReplaceGroup(966845444);
                ComposerKt.sourceInformation($composer2, "CC(remember):SkillsManagementScreen.kt#9igjgp");
                Object it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer2.endReplaceGroup();
                function3 = (Function0) it$iv;
            }
            if (i4 != 0) {
                function4 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-48922926, $dirty2, -1, "com.openminis.app.ui.settings.DetailRow (SkillsManagementScreen.kt:1020)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            $composer2.startReplaceGroup(966851789);
            ComposerKt.sourceInformation($composer2, "1029@50601L28");
            if (function4 != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                $composer2.startReplaceGroup(966858750);
                ComposerKt.sourceInformation($composer2, "CC(remember):SkillsManagementScreen.kt#9igjgp");
                boolean invalid$iv = (($dirty2 & 14) == 4) | (($dirty2 & 112) == 32);
                Object it$iv2 = $composer2.rememberedValue();
                if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SkillsManagementScreenKt.DetailRow$lambda$98$lambda$97(clickable3, function3);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer2.endReplaceGroup();
                companionM300clickableoSLSa3U = ClickableKt.m310combinedClickablehoGz1lA(companion, (239 & 1) != 0 ? true : true, (239 & 2) != 0 ? null : null, (239 & 4) != 0 ? null : null, (239 & 8) != 0 ? null : null, (239 & 16) != 0 ? null : function4, (239 & 32) != 0 ? null : null, (239 & 64) != 0, (239 & 128) != 0 ? null : null, (Function0) it$iv2);
            } else {
                companionM300clickableoSLSa3U = clickable3 ? ClickableKt.m300clickableoSLSa3U(Modifier.INSTANCE, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function3) : Modifier.INSTANCE;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(modifierFillMaxWidth$default.then(companionM300clickableoSLSa3U), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(12));
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            clickable2 = clickable3;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $i$f$Row = $changed$iv$iv << 6;
            int $changed$iv$iv$iv = ($i$f$Row & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function5 = constructor;
                $composer2.createNode(function5);
            } else {
                function5 = constructor;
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
            int i5 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i6 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -285456551, "C1039@50977L9:SkillsManagementScreen.kt#jsbuih");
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
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z2 = clickable2;
            final Function0<Unit> function6 = function3;
            final Function0<Unit> function7 = function4;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SkillsManagementScreenKt.DetailRow$lambda$100(z2, function6, function7, function2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailRow$lambda$98$lambda$97(boolean $clickable, Function0 $onClick) {
        if ($clickable) {
            $onClick.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DetailDivider(Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1012677326);
        ComposerKt.sourceInformation($composer2, "C(DetailDivider)1050@51218L11,1045@51042L229:SkillsManagementScreen.kt#jsbuih");
        if ($changed != 0 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1012677326, $changed, -1, "com.openminis.app.ui.settings.DetailDivider (SkillsManagementScreen.kt:1044)");
            }
            Modifier modifierM873height3ABfNKs = SizeKt.m873height3ABfNKs(PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), 0.0f, Dp.m7946constructorimpl(14), 0.0f, 10, null), Dp.m7946constructorimpl((float) 0.5d));
            long outlineVariant = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant();
            BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(modifierM873height3ABfNKs, Color.m5201copywmQWz5c(outlineVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(outlineVariant) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(outlineVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(outlineVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(outlineVariant) : 0.0f), null, 2, null), $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SkillsManagementScreenKt.DetailDivider$lambda$101($changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void shareSkillZip(Context context, File zip) {
        Object objM13175constructorimpl;
        try {
            Uri uri = FileProvider.getUriForFile(context, context.getPackageName() + ".fileprovider", zip);
            Intent sendIntent = new Intent("android.intent.action.SEND");
            sendIntent.setType("application/zip");
            sendIntent.putExtra("android.intent.extra.STREAM", uri);
            sendIntent.putExtra("android.intent.extra.SUBJECT", zip.getName());
            sendIntent.addFlags(1);
            Intent chooser = Intent.createChooser(sendIntent, context.getString(R.string.skill_export_share));
            chooser.addFlags(268435456);
            try {
                Result.Companion companion = Result.INSTANCE;
                context.startActivity(chooser);
                objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
                Toast.makeText(context, context.getString(R.string.skill_export_failed), 0).show();
            }
        } catch (Throwable th2) {
            Toast.makeText(context, context.getString(R.string.skill_export_failed), 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:42:0x01cb  */
    /* JADX INFO: renamed from: SettingsActionIcon-RPmYEkk, reason: not valid java name */
    public static final void m12398SettingsActionIconRPmYEkk(final ImageVector icon, final long iconColor, Composer $composer, final int $changed) {
        CompositionLocalMap localMap$iv$iv;
        Composer $composer2 = $composer.startRestartGroup(-1609768819);
        ComposerKt.sourceInformation($composer2, "C(SettingsActionIcon)P(!,1:c#ui.graphics.Color)1114@54172L353:SkillsManagementScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(icon) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(iconColor) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1609768819, $dirty2, -1, "com.openminis.app.ui.settings.SettingsActionIcon (SkillsManagementScreen.kt:1113)");
            }
            Modifier modifier$iv = BackgroundKt.m259backgroundbw27NRU(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(30)), iconColor, RoundedCornerShapeKt.getCircleShape());
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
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
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                localMap$iv$iv = localMap$iv$iv2;
            } else {
                localMap$iv$iv = localMap$iv$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i2 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1766838536, "C1120@54356L163:SkillsManagementScreen.kt#jsbuih");
                IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), Color.INSTANCE.m5240getWhite0d7_KjU(), $composer2, ($dirty2 & 14) | 3504, 0);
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
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i4 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1766838536, "C1120@54356L163:SkillsManagementScreen.kt#jsbuih");
            IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), Color.INSTANCE.m5240getWhite0d7_KjU(), $composer2, ($dirty2 & 14) | 3504, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SkillsManagementScreenKt.SettingsActionIcon_RPmYEkk$lambda$107(icon, iconColor, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String stripMarkdown(String text) {
        return StringsKt.take(StringsKt.trim((CharSequence) new Regex("\\s+").replace(new Regex("_([^_]+)_").replace(new Regex("\\*([^*]+)\\*").replace(new Regex("__([^_]+)__").replace(new Regex("\\*\\*([^*]+)\\*\\*").replace(new Regex("^> ", RegexOption.MULTILINE).replace(new Regex("^#+ ", RegexOption.MULTILINE).replace(new Regex("!?\\[([^\\]]+)\\]\\([^)]+\\)").replace(new Regex("`([^`]+)`").replace(new Regex("```[\\s\\S]*?```").replace(InlineHtmlTags.INSTANCE.stripForPreview(text), ""), "$1"), "$1"), ""), ""), "$1"), "$1"), "$1"), "$1"), StringUtils.SPACE)).toString(), 120);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String relativeTime(long millis) {
        long now = System.currentTimeMillis();
        long diff = now - millis;
        long minutes = diff / ((long) 60000);
        long hours = diff / ((long) 3600000);
        long days = diff / ((long) 86400000);
        if (minutes < 1) {
            return "just now";
        }
        if (minutes < 60) {
            return minutes + " min ago";
        }
        if (hours < 24) {
            return hours + " hr ago";
        }
        if (days < 30) {
            return days + " days ago";
        }
        String str = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(millis));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final void SkillFileViewerScreen(final String skillId, String relativePath, final SkillRepository skillRepository, final Function0<Unit> onBack, Composer $composer, final int $changed, final int i) {
        String str;
        Object next;
        Object value$iv;
        char c;
        String relativePath2;
        Composer $composer2;
        SkillRepository.Skill it;
        Intrinsics.checkNotNullParameter(skillId, "skillId");
        Intrinsics.checkNotNullParameter(skillRepository, "skillRepository");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer $composer3 = $composer.startRestartGroup(42175260);
        ComposerKt.sourceInformation($composer3, "C(SkillFileViewerScreen)P(2,1,3)1179@56775L16,1189@57210L597,1207@57830L34,1208@57888L66,1211@57987L1422,1241@59417L1181,1210@57960L2638:SkillsManagementScreen.kt#jsbuih");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(skillId) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            str = relativePath;
        } else if (($changed & 48) == 0) {
            str = relativePath;
            $dirty |= $composer3.changed(str) ? 32 : 16;
        } else {
            str = relativePath;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(skillRepository) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(onBack) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            relativePath2 = str;
            $composer2 = $composer3;
        } else {
            String relativePath3 = i2 != 0 ? "SKILL.md" : str;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(42175260, $dirty2, -1, "com.openminis.app.ui.settings.SkillFileViewerScreen (SkillsManagementScreen.kt:1178)");
            }
            State skills$delegate = SnapshotStateKt.collectAsState(skillRepository.getSkills(), null, $composer3, 0, 1);
            Iterator<T> it2 = SkillFileViewerScreen$lambda$108(skills$delegate).iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it2.next();
                    it = (SkillRepository.Skill) next;
                }
            } while (!Intrinsics.areEqual(it.getId(), skillId));
            final SkillRepository.Skill skill = (SkillRepository.Skill) next;
            if (skill == null) {
                onBack.invoke();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final String str2 = relativePath3;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SkillsManagementScreenKt.SkillFileViewerScreen$lambda$110(skillId, str2, skillRepository, onBack, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            final boolean isSkillMd = StringsKt.equals(relativePath3, "SKILL.md", true);
            final String fileName = StringsKt.substringAfterLast$default(relativePath3, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
            long updatedAt = skill.getUpdatedAt();
            $composer3.startReplaceGroup(-910606407);
            ComposerKt.sourceInformation($composer3, "CC(remember):SkillsManagementScreen.kt#9igjgp");
            boolean invalid$iv = (($dirty2 & 14) == 4) | (($dirty2 & 112) == 32) | $composer3.changed(updatedAt);
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                if (isSkillMd) {
                    StringBuilder $this$SkillFileViewerScreen_u24lambda_u24112_u24lambda_u24111 = new StringBuilder();
                    $this$SkillFileViewerScreen_u24lambda_u24112_u24lambda_u24111.append("---").append('\n');
                    $this$SkillFileViewerScreen_u24lambda_u24112_u24lambda_u24111.append("name: " + skill.getName()).append('\n');
                    $this$SkillFileViewerScreen_u24lambda_u24112_u24lambda_u24111.append("version: " + skill.getVersion()).append('\n');
                    if (skill.getDescription().length() > 0) {
                        c = '\n';
                        $this$SkillFileViewerScreen_u24lambda_u24112_u24lambda_u24111.append("description: " + skill.getDescription()).append('\n');
                    } else {
                        c = '\n';
                    }
                    $this$SkillFileViewerScreen_u24lambda_u24112_u24lambda_u24111.append("---").append(c);
                    $this$SkillFileViewerScreen_u24lambda_u24112_u24lambda_u24111.append(c);
                    $this$SkillFileViewerScreen_u24lambda_u24112_u24lambda_u24111.append(skill.getBody());
                    value$iv = $this$SkillFileViewerScreen_u24lambda_u24112_u24lambda_u24111.toString();
                } else {
                    value$iv = skillRepository.readSkillFile(skillId, relativePath3);
                    if (value$iv == null) {
                        value$iv = "";
                    }
                }
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final String initialContent = (String) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-910587130);
            ComposerKt.sourceInformation($composer3, "CC(remember):SkillsManagementScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MutableState isEditing$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-910585242);
            ComposerKt.sourceInformation($composer3, "CC(remember):SkillsManagementScreen.kt#9igjgp");
            boolean invalid$iv2 = (($dirty2 & 14) == 4) | (($dirty2 & 112) == 32);
            Object it$iv3 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(initialContent, null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            final MutableState editContent$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            final String initialContent2 = relativePath3;
            relativePath2 = relativePath3;
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-2048639776, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt.SkillFileViewerScreen.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C1213@58054L18,1214@58107L217,1219@58352L1032,1212@58017L1382:SkillsManagementScreen.kt#jsbuih");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2048639776, $changed2, -1, "com.openminis.app.ui.settings.SkillFileViewerScreen.<anonymous> (SkillsManagementScreen.kt:1212)");
                        }
                        final String str3 = fileName;
                        ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-262458200, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt.SkillFileViewerScreen.2.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer5, int $changed3) {
                                ComposerKt.sourceInformation($composer5, "C1213@58056L14:SkillsManagementScreen.kt#jsbuih");
                                if (($changed3 & 3) == 2 && $composer5.getSkipping()) {
                                    $composer5.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-262458200, $changed3, -1, "com.openminis.app.ui.settings.SkillFileViewerScreen.<anonymous>.<anonymous> (SkillsManagementScreen.kt:1213)");
                                }
                                TextKt.m3225Text4IGK_g(str3, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 0, 0, 131070);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer4, 54);
                        final Function0<Unit> function0 = onBack;
                        OmegaTokensKt.m9420OmegaAppBarGHTll3U(composableLambdaRememberComposableLambda2, null, ComposableLambdaKt.rememberComposableLambda(2037206374, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt.SkillFileViewerScreen.2.2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer5, int $changed3) {
                                ComposerKt.sourceInformation($composer5, "C1215@58129L177:SkillsManagementScreen.kt#jsbuih");
                                if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(2037206374, $changed3, -1, "com.openminis.app.ui.settings.SkillFileViewerScreen.<anonymous>.<anonymous> (SkillsManagementScreen.kt:1215)");
                                    }
                                    IconButtonKt.IconButton(function0, null, false, null, null, ComposableSingletons$SkillsManagementScreenKt.INSTANCE.m12118getLambda26$app_githubDebug(), $composer5, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer5.skipToGroupEnd();
                            }
                        }, $composer4, 54), ComposableLambdaKt.rememberComposableLambda(-845128419, true, new AnonymousClass3(isSkillMd, skillRepository, editContent$delegate, skill, skillId, initialContent2, onBack, initialContent, isEditing$delegate), $composer4, 54), 0.0f, null, null, null, $composer4, 3462, 242);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillFileViewerScreen$2$3, reason: invalid class name */
                /* JADX INFO: compiled from: SkillsManagementScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass3 implements Function3<RowScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<String> $editContent$delegate;
                    final /* synthetic */ String $initialContent;
                    final /* synthetic */ MutableState<Boolean> $isEditing$delegate;
                    final /* synthetic */ boolean $isSkillMd;
                    final /* synthetic */ Function0<Unit> $onBack;
                    final /* synthetic */ String $relativePath;
                    final /* synthetic */ SkillRepository.Skill $skill;
                    final /* synthetic */ String $skillId;
                    final /* synthetic */ SkillRepository $skillRepository;

                    AnonymousClass3(boolean z, SkillRepository skillRepository, MutableState<String> mutableState, SkillRepository.Skill skill, String str, String str2, Function0<Unit> function0, String str3, MutableState<Boolean> mutableState2) {
                        this.$isSkillMd = z;
                        this.$skillRepository = skillRepository;
                        this.$editContent$delegate = mutableState;
                        this.$skill = skill;
                        this.$skillId = str;
                        this.$relativePath = str2;
                        this.$onBack = function0;
                        this.$initialContent = str3;
                        this.$isEditing$delegate = mutableState2;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                        invoke(rowScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope OmegaAppBar, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(OmegaAppBar, "$this$OmegaAppBar");
                        ComposerKt.sourceInformation($composer, "C:SkillsManagementScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-845128419, $changed, -1, "com.openminis.app.ui.settings.SkillFileViewerScreen.<anonymous>.<anonymous> (SkillsManagementScreen.kt:1220)");
                            }
                            if (SkillsManagementScreenKt.SkillFileViewerScreen$lambda$114(this.$isEditing$delegate)) {
                                $composer.startReplaceGroup(-1368556364);
                                ComposerKt.sourceInformation($composer, "1221@58441L590,1221@58415L668");
                                $composer.startReplaceGroup(1618422544);
                                ComposerKt.sourceInformation($composer, "CC(remember):SkillsManagementScreen.kt#9igjgp");
                                boolean invalid$iv = $composer.changed(this.$isSkillMd) | $composer.changedInstance(this.$skillRepository) | $composer.changed(this.$editContent$delegate) | $composer.changed(this.$skill) | $composer.changed(this.$skillId) | $composer.changed(this.$relativePath) | $composer.changed(this.$onBack);
                                final boolean z = this.$isSkillMd;
                                final SkillRepository skillRepository = this.$skillRepository;
                                final SkillRepository.Skill skill = this.$skill;
                                final String str = this.$skillId;
                                final String str2 = this.$relativePath;
                                final Function0<Unit> function0 = this.$onBack;
                                final MutableState<String> mutableState = this.$editContent$delegate;
                                final MutableState<Boolean> mutableState2 = this.$isEditing$delegate;
                                Object value$iv = $composer.rememberedValue();
                                if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                                    value$iv = new Function0() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillFileViewerScreen$2$3$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return SkillsManagementScreenKt.AnonymousClass2.AnonymousClass3.invoke$lambda$1$lambda$0(z, skillRepository, skill, str, str2, function0, mutableState, mutableState2);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv);
                                }
                                $composer.endReplaceGroup();
                                MinisButtonKt.MinisTextButton((Function0) value$iv, null, false, null, null, null, null, null, null, ComposableSingletons$SkillsManagementScreenKt.INSTANCE.m12119getLambda27$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
                                $composer.endReplaceGroup();
                            } else {
                                $composer.startReplaceGroup(-1367854431);
                                ComposerKt.sourceInformation($composer, "1233@59163L129,1233@59137L207");
                                $composer.startReplaceGroup(1618445187);
                                ComposerKt.sourceInformation($composer, "CC(remember):SkillsManagementScreen.kt#9igjgp");
                                boolean invalid$iv2 = $composer.changed(this.$editContent$delegate) | $composer.changed(this.$initialContent);
                                final String str3 = this.$initialContent;
                                final MutableState<String> mutableState3 = this.$editContent$delegate;
                                final MutableState<Boolean> mutableState4 = this.$isEditing$delegate;
                                Object it$iv = $composer.rememberedValue();
                                if (invalid$iv2 || it$iv == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillFileViewerScreen$2$3$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return SkillsManagementScreenKt.AnonymousClass2.AnonymousClass3.invoke$lambda$3$lambda$2(str3, mutableState3, mutableState4);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv2);
                                    it$iv = value$iv2;
                                }
                                $composer.endReplaceGroup();
                                MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$SkillsManagementScreenKt.INSTANCE.m12120getLambda28$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
                                $composer.endReplaceGroup();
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
                    public static final Unit invoke$lambda$1$lambda$0(boolean $isSkillMd, SkillRepository $skillRepository, SkillRepository.Skill $skill, String $skillId, String $relativePath, Function0 $onBack, MutableState $editContent$delegate, MutableState $isEditing$delegate) {
                        if ($isSkillMd) {
                            SkillRepository.importFromContent$default($skillRepository, SkillsManagementScreenKt.SkillFileViewerScreen$lambda$117($editContent$delegate), $skill.getImportSource(), null, 4, null);
                        } else {
                            Boolean.valueOf($skillRepository.writeSkillFile($skillId, $relativePath, SkillsManagementScreenKt.SkillFileViewerScreen$lambda$117($editContent$delegate)));
                        }
                        SkillsManagementScreenKt.SkillFileViewerScreen$lambda$115($isEditing$delegate, false);
                        $onBack.invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2(String $initialContent, MutableState $editContent$delegate, MutableState $isEditing$delegate) {
                        SkillsManagementScreenKt.SkillFileViewerScreen$lambda$118($editContent$delegate, $initialContent);
                        SkillsManagementScreenKt.SkillFileViewerScreen$lambda$115($isEditing$delegate, true);
                        return Unit.INSTANCE;
                    }
                }
            }, $composer3, 54);
            ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(350328683, true, new AnonymousClass3(editContent$delegate, initialContent, isEditing$delegate), $composer3, 54);
            $composer2 = $composer3;
            ScaffoldKt.m2940ScaffoldTvnljyQ(null, composableLambdaRememberComposableLambda, null, null, null, 0, 0L, 0L, null, composableLambdaRememberComposableLambda2, $composer2, 805306416, 509);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            final String str3 = relativePath2;
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SkillsManagementScreenKt.SkillFileViewerScreen$lambda$119(skillId, str3, skillRepository, onBack, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final List<SkillRepository.Skill> SkillFileViewerScreen$lambda$108(State<? extends List<SkillRepository.Skill>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SkillFileViewerScreen$lambda$114(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SkillFileViewerScreen$lambda$115(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SkillFileViewerScreen$lambda$117(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SkillFileViewerScreen$lambda$118(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillFileViewerScreen$3, reason: invalid class name */
    /* JADX INFO: compiled from: SkillsManagementScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $editContent$delegate;
        final /* synthetic */ String $initialContent;
        final /* synthetic */ MutableState<Boolean> $isEditing$delegate;

        AnonymousClass3(MutableState<String> mutableState, String str, MutableState<Boolean> mutableState2) {
            this.$editContent$delegate = mutableState;
            this.$initialContent = str;
            this.$isEditing$delegate = mutableState2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(PaddingValues paddingValues, Composer composer, Integer num) {
            invoke(paddingValues, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(PaddingValues padding, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(padding, "padding");
            ComposerKt.sourceInformation($composer, "C:SkillsManagementScreen.kt#jsbuih");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(padding) ? 4 : 2;
            }
            int $dirty2 = $dirty;
            if (($dirty2 & 19) != 18 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(350328683, $dirty2, -1, "com.openminis.app.ui.settings.SkillFileViewerScreen.<anonymous> (SkillsManagementScreen.kt:1242)");
                }
                if (SkillsManagementScreenKt.SkillFileViewerScreen$lambda$114(this.$isEditing$delegate)) {
                    $composer.startReplaceGroup(786759588);
                    ComposerKt.sourceInformation($composer, "1253@59971L10,1247@59716L20,1245@59626L420");
                    String strSkillFileViewerScreen$lambda$117 = SkillsManagementScreenKt.SkillFileViewerScreen$lambda$117(this.$editContent$delegate);
                    Modifier modifierM837paddingVpY3zN4$default = PaddingKt.m837paddingVpY3zN4$default(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding), Dp.m7946constructorimpl(8), 0.0f, 2, null);
                    TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall();
                    TextStyle textStyleM7406copyp1EtxEg = bodySmall.m7406copyp1EtxEg((16777183 & 1) != 0 ? bodySmall.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? bodySmall.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? bodySmall.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? bodySmall.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? bodySmall.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? bodySmall.spanStyle.getFontFamily() : FontFamily.INSTANCE.getMonospace(), (16777183 & 64) != 0 ? bodySmall.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? bodySmall.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? bodySmall.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? bodySmall.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? bodySmall.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? bodySmall.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? bodySmall.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? bodySmall.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? bodySmall.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? bodySmall.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? bodySmall.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? bodySmall.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? bodySmall.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? bodySmall.platformStyle : null, (16777183 & 1048576) != 0 ? bodySmall.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? bodySmall.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? bodySmall.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? bodySmall.paragraphStyle.getTextMotion() : null);
                    $composer.startReplaceGroup(579576503);
                    ComposerKt.sourceInformation($composer, "CC(remember):SkillsManagementScreen.kt#9igjgp");
                    boolean invalid$iv = $composer.changed(this.$editContent$delegate);
                    final MutableState<String> mutableState = this.$editContent$delegate;
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillFileViewerScreen$3$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SkillsManagementScreenKt.AnonymousClass3.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    DocumentEditorFieldKt.m11093DocumentEditorFieldeKw1uXw(strSkillFileViewerScreen$lambda$117, (Function1) it$iv, modifierM837paddingVpY3zN4$default, textStyleM7406copyp1EtxEg, null, null, true, false, 0.0f, $composer, 1572864, 432);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(787361453);
                    ComposerKt.sourceInformation($composer, "1261@60261L321,1256@60076L506");
                    Modifier modifierM837paddingVpY3zN4$default2 = PaddingKt.m837paddingVpY3zN4$default(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding), Dp.m7946constructorimpl(16), 0.0f, 2, null);
                    $composer.startReplaceGroup(579594244);
                    ComposerKt.sourceInformation($composer, "CC(remember):SkillsManagementScreen.kt#9igjgp");
                    boolean invalid$iv2 = $composer.changed(this.$initialContent);
                    final String str = this.$initialContent;
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillFileViewerScreen$3$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SkillsManagementScreenKt.AnonymousClass3.invoke$lambda$3$lambda$2(str, (LazyListScope) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer.endReplaceGroup();
                    LazyDslKt.LazyColumn(modifierM837paddingVpY3zN4$default2, null, null, false, null, null, null, false, null, (Function1) it$iv2, $composer, 0, 510);
                    $composer.endReplaceGroup();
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
        public static final Unit invoke$lambda$1$lambda$0(MutableState $editContent$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            SkillsManagementScreenKt.SkillFileViewerScreen$lambda$118($editContent$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(final String $initialContent, LazyListScope LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(208263698, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillFileViewerScreen$3$2$1$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                    invoke(lazyItemScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
                    Intrinsics.checkNotNullParameter(item, "$this$item");
                    ComposerKt.sourceInformation($composer, "C1265@60398L10,1266@60506L11,1263@60306L244:SkillsManagementScreen.kt#jsbuih");
                    if (($changed & 17) != 16 || !$composer.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(208263698, $changed, -1, "com.openminis.app.ui.settings.SkillFileViewerScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SkillsManagementScreen.kt:1263)");
                        }
                        TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall();
                        TextStyle textStyleM7406copyp1EtxEg = bodySmall.m7406copyp1EtxEg((16777183 & 1) != 0 ? bodySmall.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? bodySmall.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? bodySmall.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? bodySmall.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? bodySmall.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? bodySmall.spanStyle.getFontFamily() : FontFamily.INSTANCE.getMonospace(), (16777183 & 64) != 0 ? bodySmall.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? bodySmall.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? bodySmall.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? bodySmall.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? bodySmall.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? bodySmall.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? bodySmall.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? bodySmall.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? bodySmall.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? bodySmall.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? bodySmall.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? bodySmall.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? bodySmall.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? bodySmall.platformStyle : null, (16777183 & 1048576) != 0 ? bodySmall.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? bodySmall.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? bodySmall.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? bodySmall.paragraphStyle.getTextMotion() : null);
                        TextKt.m3225Text4IGK_g($initialContent, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM7406copyp1EtxEg, $composer, 0, 0, 65530);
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
}
