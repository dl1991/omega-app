package com.openminis.app.ui.settings.backup;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRightKt;
import androidx.compose.material.icons.outlined.AddKt;
import androidx.compose.material.icons.outlined.CheckCircleKt;
import androidx.compose.material.icons.outlined.CloudDownloadKt;
import androidx.compose.material.icons.outlined.CloudKt;
import androidx.compose.material.icons.outlined.CloudUploadKt;
import androidx.compose.material.icons.outlined.DescriptionKt;
import androidx.compose.material.icons.outlined.DnsKt;
import androidx.compose.material.icons.outlined.ErrorOutlineKt;
import androidx.compose.material.icons.outlined.ExtensionKt;
import androidx.compose.material.icons.outlined.FolderKt;
import androidx.compose.material.icons.outlined.FolderZipKt;
import androidx.compose.material.icons.outlined.ForumKt;
import androidx.compose.material.icons.outlined.HistoryKt;
import androidx.compose.material.icons.outlined.LayersKt;
import androidx.compose.material.icons.outlined.LinkKt;
import androidx.compose.material.icons.outlined.LockKt;
import androidx.compose.material.icons.outlined.PhoneAndroidKt;
import androidx.compose.material.icons.outlined.PsychologyKt;
import androidx.compose.material.icons.outlined.RecordVoiceOverKt;
import androidx.compose.material.icons.outlined.StopKt;
import androidx.compose.material.icons.outlined.StorageKt;
import androidx.compose.material.icons.outlined.SwapVertKt;
import androidx.compose.material.icons.outlined.SyncKt;
import androidx.compose.material.icons.outlined.TerminalKt;
import androidx.compose.material.icons.outlined.UnfoldMoreKt;
import androidx.compose.material.icons.outlined.WarningKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.MenuItemColors;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SegmentedButtonColors;
import androidx.compose.material3.SegmentedButtonDefaults;
import androidx.compose.material3.SegmentedButtonKt;
import androidx.compose.material3.SingleChoiceSegmentedButtonRowScope;
import androidx.compose.material3.SwitchColors;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.KeyboardCapitalization;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PasswordVisualTransformation;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpOffset;
import androidx.compose.ui.window.DialogProperties;
import androidx.compose.ui.window.PopupProperties;
import androidx.core.content.FileProvider;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import com.openminis.app.backup.BackupCategory;
import com.openminis.app.backup.BackupHistory;
import com.openminis.app.backup.BackupImporter;
import com.openminis.app.backup.BackupManifest;
import com.openminis.app.backup.BackupRunController;
import com.openminis.app.backup.remote.RcloneChunkedUpload;
import com.openminis.app.backup.remote.RcloneRemoteStore;
import com.openminis.app.data.DeviceIdentity;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.ui.components.MinisButtonKt;
import com.openminis.app.ui.components.MinisMenuKt;
import com.openminis.app.ui.components.SafePickerLaunchKt;
import com.openminis.app.ui.settings.SettingsComponentsKt;
import com.openminis.app.ui.theme.ChatColorsKt;
import java.io.File;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BackupAndRestoreScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes27.dex */
@Metadata(d1 = {"\u0000â\u0001\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\"\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aG\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\fH\u0003¢\u0006\u0002\u0010\r\u001aq\u0010\u000e\u001a\u00020\u00012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00132\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u0016H\u0007¢\u0006\u0002\u0010\u0017\u001as\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u001b2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00132\u0006\u0010\u001c\u001a\u00020\u00062\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00132\u0006\u0010\u001e\u001a\u00020\u00062\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0013H\u0003¢\u0006\u0002\u0010 \u001a\u0015\u0010!\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020\bH\u0003¢\u0006\u0002\u0010#\u001a/\u0010$\u001a\u00020\u00012\f\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0013H\u0003¢\u0006\u0002\u0010)\u001a+\u0010*\u001a\u00020\u00012\u0006\u0010+\u001a\u00020'2\u0006\u0010,\u001a\u00020\b2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00010\fH\u0003¢\u0006\u0002\u0010.\u001a\u0015\u0010/\u001a\u00020\u00062\u0006\u0010+\u001a\u00020'H\u0003¢\u0006\u0002\u00100\u001a\u0010\u00101\u001a\u00020\u00062\u0006\u00102\u001a\u000203H\u0000\u001a1\u00104\u001a\u00020\u00012\u0006\u00105\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\b2\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u0013H\u0003¢\u0006\u0002\u00107\u001aW\u00108\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u001b2\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00132\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010\u001c\u001a\u00020\u00062\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0013H\u0003¢\u0006\u0002\u00109\u001a#\u0010:\u001a\u00020\u00012\u0006\u0010;\u001a\u00020<2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00010\fH\u0003¢\u0006\u0002\u0010>\u001aK\u0010?\u001a\u00020\u00012\f\u0010@\u001a\b\u0012\u0004\u0012\u00020A0&2\u0006\u0010\"\u001a\u00020\b2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\u0018\u0010C\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010DH\u0003¢\u0006\u0002\u0010E\u001a?\u0010F\u001a\u00020\u00012\u0006\u0010G\u001a\u00020A2\u0006\u0010\"\u001a\u00020\b2\u0012\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00132\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00010\fH\u0003¢\u0006\u0002\u0010H\u001a%\u0010I\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010J\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\bH\u0003¢\u0006\u0002\u0010K\u001a\u001d\u0010L\u001a\u00020\u00012\u0006\u0010M\u001a\u00020N2\u0006\u0010,\u001a\u00020\bH\u0003¢\u0006\u0002\u0010O\u001a1\u0010P\u001a\u00020\u00012\u0006\u0010Q\u001a\u00020\b2\f\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00010\fH\u0003¢\u0006\u0002\u0010T\u001a%\u0010U\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010V2\b\u0010W\u001a\u0004\u0018\u00010XH\u0003¢\u0006\u0002\u0010Y\u001a\u0018\u0010Z\u001a\u00020\u00012\u0006\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020^H\u0002\u001a\u0015\u0010_\u001a\u00020\u00062\u0006\u0010`\u001a\u00020aH\u0003¢\u0006\u0002\u0010b\u001ah\u0010c\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010d\u001a\u00020e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\b2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010,\u001a\u00020\b2\n\b\u0002\u0010f\u001a\u0004\u0018\u00010\u00062\u0015\b\u0002\u0010g\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\bhH\u0001¢\u0006\u0004\bi\u0010j\u001a+\u0010k\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010G\u001a\u00020A2\f\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00010\fH\u0003¢\u0006\u0002\u0010m\u001a\u001d\u0010n\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010J\u001a\u00020\u0006H\u0003¢\u0006\u0002\u0010o\u001ac\u0010p\u001a\u00020\u00012\u0006\u0010q\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010d\u001a\u00020e2\u0006\u0010r\u001a\u00020\b2\u0012\u0010s\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00132\n\b\u0002\u0010f\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\"\u001a\u00020\b2\b\b\u0002\u0010,\u001a\u00020\bH\u0003¢\u0006\u0004\bt\u0010u\u001a\u0015\u0010v\u001a\u00020\u00062\u0006\u0010w\u001a\u00020\u0006H\u0001¢\u0006\u0002\u0010x\u001a\u0010\u0010y\u001a\u00020\u00162\u0006\u0010z\u001a\u00020{H\u0000\u001a\u0010\u0010|\u001a\u00020\u00042\u0006\u0010z\u001a\u00020{H\u0002\u001a\u0015\u0010}\u001a\u00020e2\u0006\u0010z\u001a\u00020{H\u0002¢\u0006\u0002\u0010~\u001a \u0010\u007f\u001a\u00020\u00062\u0006\u0010z\u001a\u00020{2\b\u0010\u0080\u0001\u001a\u00030\u0081\u0001H\u0003¢\u0006\u0003\u0010\u0082\u0001\u001a\u0012\u0010\u0083\u0001\u001a\u00020\u00062\u0007\u0010\u0084\u0001\u001a\u000203H\u0000\u001aB\u0010\u0087\u0001\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u001b2\u0007\u0010\u0088\u0001\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\b2\t\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u00062\r\u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020\u00010\fH\u0003¢\u0006\u0003\u0010\u008b\u0001\u001a,\u0010\u008c\u0001\u001a\u00020\u00012\u0007\u0010\u008d\u0001\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00042\u0007\u0010\u008e\u0001\u001a\u00020eH\u0003¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u000f\u0010\u0091\u0001\u001a\u00020eH\u0003¢\u0006\u0003\u0010\u0092\u0001\"\u000e\u0010\u0018\u001a\u00020\u0016X\u0082T¢\u0006\u0002\n\u0000\"\u000f\u0010\u0085\u0001\u001a\u00020\u0016X\u0080T¢\u0006\u0002\n\u0000\"\u000f\u0010\u0086\u0001\u001a\u00020\u0016X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0093\u0001²\u0006\u000b\u0010\u0094\u0001\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\u000b\u0010\u0095\u0001\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\u000b\u0010\u0096\u0001\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\u000b\u0010\u0097\u0001\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\u0012\u0010\u0098\u0001\u001a\t\u0012\u0004\u0012\u00020{0\u0099\u0001X\u008a\u0084\u0002²\u0006\u000b\u0010\u009a\u0001\u001a\u00020\bX\u008a\u0084\u0002²\u0006\u000b\u0010\u009b\u0001\u001a\u00020\u0016X\u008a\u0084\u0002²\u0006\u000b\u0010\u0088\u0001\u001a\u00020\bX\u008a\u0084\u0002²\u0006\r\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u0006X\u008a\u0084\u0002²\u0006\r\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u0006X\u008a\u0084\u0002²\u0006\u0010\u0010@\u001a\b\u0012\u0004\u0012\u00020A0&X\u008a\u0084\u0002²\u0006\u0011\u0010\u009e\u0001\u001a\b\u0012\u0004\u0012\u00020'0&X\u008a\u0084\u0002²\u0006\r\u0010\u009f\u0001\u001a\u0004\u0018\u00010aX\u008a\u0084\u0002²\u0006\u000e\u0010 \u0001\u001a\u0005\u0018\u00010¡\u0001X\u008a\u0084\u0002²\u0006\r\u0010¢\u0001\u001a\u0004\u0018\u00010XX\u008a\u0084\u0002²\u0006\u000b\u0010£\u0001\u001a\u00020\bX\u008a\u008e\u0002²\u0006\u000b\u0010¤\u0001\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\u000b\u0010¥\u0001\u001a\u00020\bX\u008a\u008e\u0002²\u0006\u000b\u0010¥\u0001\u001a\u00020\bX\u008a\u008e\u0002²\u0006\u000b\u0010\u0088\u0001\u001a\u00020\bX\u008a\u0084\u0002²\u0006\r\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u0006X\u008a\u0084\u0002²\u0006\u000e\u0010¦\u0001\u001a\u0005\u0018\u00010§\u0001X\u008a\u0084\u0002²\u0006\u0012\u0010¨\u0001\u001a\t\u0012\u0004\u0012\u00020{0\u0099\u0001X\u008a\u0084\u0002²\u0006\f\u0010;\u001a\u0004\u0018\u00010<X\u008a\u0084\u0002²\u0006\r\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u0006X\u008a\u0084\u0002²\u0006\r\u0010©\u0001\u001a\u0004\u0018\u00010AX\u008a\u008e\u0002²\u0006\u0010\u0010@\u001a\b\u0012\u0004\u0012\u00020A0&X\u008a\u0084\u0002²\u0006\u000b\u0010ª\u0001\u001a\u00020\bX\u008a\u008e\u0002²\u0006\u0012\u0010«\u0001\u001a\t\u0012\u0005\u0012\u00030¬\u00010&X\u008a\u0084\u0002²\u0006\u000b\u0010\u0088\u0001\u001a\u00020\bX\u008a\u0084\u0002²\u0006\r\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u0006X\u008a\u0084\u0002²\u0006\u000e\u0010\u00ad\u0001\u001a\u0005\u0018\u00010®\u0001X\u008a\u0084\u0002²\u0006\r\u0010¯\u0001\u001a\u0004\u0018\u000103X\u008a\u0084\u0002²\u0006\u000b\u0010°\u0001\u001a\u00020\bX\u008a\u008e\u0002"}, d2 = {"PrimaryActionContent", "", "Landroidx/compose/foundation/layout/RowScope;", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "", "busy", "", "fraction", "", "onStopClick", "Lkotlin/Function0;", "(Landroidx/compose/foundation/layout/RowScope;Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZLjava/lang/Float;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "BackupAndRestoreScreen", "onBack", "onManageDestinations", "onChooseRestoreServer", "onOpenHistoryRecord", "Lkotlin/Function1;", "onBrowseDestination", "initialTab", "", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILandroidx/compose/runtime/Composer;II)V", "HISTORY_COLLAPSED_COUNT", "BackupTab", "vm", "Lcom/openminis/app/ui/settings/backup/BackupViewModel;", "passphrase", "onPassphraseChange", "confirm", "onConfirmChange", "(Lcom/openminis/app/ui/settings/backup/BackupViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "DeviceNameSection", "enabled", "(ZLandroidx/compose/runtime/Composer;I)V", "BackupHistorySection", "records", "", "Lcom/openminis/app/backup/BackupHistory$Record;", "onOpen", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "BackupHistoryRow", "record", "showDivider", "onClick", "(Lcom/openminis/app/backup/BackupHistory$Record;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "backupHistorySubtitle", "(Lcom/openminis/app/backup/BackupHistory$Record;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "formatTimestamp", "millis", "", "MaxFileSizeRow", "current", "onSelect", "(IZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "RestoreTab", "(Lcom/openminis/app/ui/settings/backup/BackupViewModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "RestoreReport", "report", "Lcom/openminis/app/backup/BackupImporter$Report;", "onDone", "(Lcom/openminis/app/backup/BackupImporter$Report;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "DestinationsSection", "destinations", "Lcom/openminis/app/backup/remote/RcloneRemoteStore$Remote;", "onManage", "onToggle", "Lkotlin/Function2;", "(Ljava/util/List;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "DestinationRow", "remote", "(Lcom/openminis/app/backup/remote/RcloneRemoteStore$Remote;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "DetailValueRow", "value", "(Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/runtime/Composer;I)V", "ResultDestinationRow", "outcome", "Lcom/openminis/app/backup/BackupHistory$DestinationOutcome;", "(Lcom/openminis/app/backup/BackupHistory$DestinationOutcome;ZLandroidx/compose/runtime/Composer;I)V", "LocalExportActions", "saving", "onSave", "onShare", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "saveStateLine", "Lkotlin/Pair;", "state", "Lcom/openminis/app/backup/BackupRunController$SaveState;", "(Lcom/openminis/app/backup/BackupRunController$SaveState;Landroidx/compose/runtime/Composer;I)Lkotlin/Pair;", "shareBackupPackage", "context", "Landroid/content/Context;", "file", "Ljava/io/File;", "backupResultFooter", "r", "Lcom/openminis/app/backup/BackupRunController$RunResult;", "(Lcom/openminis/app/backup/BackupRunController$RunResult;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "RestoreSourceRow", "iconColor", "Landroidx/compose/ui/graphics/Color;", "subtitle", "trailing", "Landroidx/compose/runtime/Composable;", "RestoreSourceRow-Y2L_72g", "(Landroidx/compose/ui/graphics/vector/ImageVector;JLjava/lang/String;ZLkotlin/jvm/functions/Function0;ZLjava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "ServerPackagePicker", "onDismiss", "(Lcom/openminis/app/ui/settings/backup/BackupViewModel;Lcom/openminis/app/backup/remote/RcloneRemoteStore$Remote;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "InfoLine", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "CategorySwitchRow", "title", "checked", "onCheckedChange", "CategorySwitchRow-lVb_Clg", "(Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;JZLkotlin/jvm/functions/Function1;Ljava/lang/String;ZZLandroidx/compose/runtime/Composer;II)V", "categoryLabel", "key", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "categoryNameRes", "cat", "Lcom/openminis/app/backup/BackupCategory;", "categoryIcon", "categoryTint", "(Lcom/openminis/app/backup/BackupCategory;)J", "categoryCountLabel", "stat", "Lcom/openminis/app/backup/BackupManifest$CategoryStat;", "(Lcom/openminis/app/backup/BackupCategory;Lcom/openminis/app/backup/BackupManifest$CategoryStat;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "humanBytes", "bytes", "MAX_FILE_NO_FILES", "MAX_FILE_UNLIMITED", "RestoreProgressSection", "running", "statusText", "onStart", "(Lcom/openminis/app/ui/settings/backup/BackupViewModel;ZZLjava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ReportLine", "text", "tint", "ReportLine-XO-JAsU", "(Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;JLandroidx/compose/runtime/Composer;I)V", "reportNoticeColor", "(Landroidx/compose/runtime/Composer;I)J", "app_githubDebug", "tab", "backupPassphrase", "backupConfirm", "restorePassphrase", "selected", "", "encrypt", "maxFileSizeMB", "status", "error", "historyRecords", "lastResult", "exportReady", "Lcom/openminis/app/backup/BackupRunController$ExportResult;", "saveState", "revealPassphrase", "draft", "expanded", "pending", "Lcom/openminis/app/ui/settings/backup/BackupViewModel$PendingRestore;", "restoreSelected", "browsing", "revealRestorePassphrase", "serverPackages", "Lcom/openminis/app/backup/remote/RcloneChunkedUpload$RemotePackage;", "progress", "Lcom/openminis/app/backup/BackupImporter$Progress;", "etaSeconds", "confirmStop"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BackupAndRestoreScreenKt {
    private static final int HISTORY_COLLAPSED_COUNT = 10;
    public static final int MAX_FILE_NO_FILES = -1;
    public static final int MAX_FILE_UNLIMITED = 0;

    /* JADX INFO: compiled from: BackupAndRestoreScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[BackupHistory.Status.values().length];
            try {
                iArr[BackupHistory.Status.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[BackupHistory.Status.SUCCEEDED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[BackupHistory.Status.COMPLETED_WITH_ISSUES.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[BackupHistory.Status.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[RestoreIssueKind.values().length];
            try {
                iArr2[RestoreIssueKind.FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[RestoreIssueKind.MISSING_FROM_PACKAGE.ordinal()] = 2;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr2[RestoreIssueKind.UNREADABLE.ordinal()] = 3;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr2[RestoreIssueKind.SIZE_SKIPPED.ordinal()] = 4;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr2[RestoreIssueKind.NOT_DOWNLOADED.ordinal()] = 5;
            } catch (NoSuchFieldError e9) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[RestoreCredentialsNotice.values().length];
            try {
                iArr3[RestoreCredentialsNotice.RESTORED.ordinal()] = 1;
            } catch (NoSuchFieldError e10) {
            }
            try {
                iArr3[RestoreCredentialsNotice.KEPT.ordinal()] = 2;
            } catch (NoSuchFieldError e11) {
            }
            try {
                iArr3[RestoreCredentialsNotice.NONE_IN_PACKAGE.ordinal()] = 3;
            } catch (NoSuchFieldError e12) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[BackupCategory.values().length];
            try {
                iArr4[BackupCategory.CHATS.ordinal()] = 1;
            } catch (NoSuchFieldError e13) {
            }
            try {
                iArr4[BackupCategory.SHARED_FILES.ordinal()] = 2;
            } catch (NoSuchFieldError e14) {
            }
            try {
                iArr4[BackupCategory.SKILLS.ordinal()] = 3;
            } catch (NoSuchFieldError e15) {
            }
            try {
                iArr4[BackupCategory.MEMORY.ordinal()] = 4;
            } catch (NoSuchFieldError e16) {
            }
            try {
                iArr4[BackupCategory.PROVIDERS.ordinal()] = 5;
            } catch (NoSuchFieldError e17) {
            }
            try {
                iArr4[BackupCategory.MCP_SERVERS.ordinal()] = 6;
            } catch (NoSuchFieldError e18) {
            }
            try {
                iArr4[BackupCategory.ENVIRONMENT_VARIABLES.ordinal()] = 7;
            } catch (NoSuchFieldError e19) {
            }
            try {
                iArr4[BackupCategory.VOICE_CORRECTIONS.ordinal()] = 8;
            } catch (NoSuchFieldError e20) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupAndRestoreScreen$lambda$29(Function0 function0, Function0 function1, Function0 function2, Function1 function3, Function1 function4, int i, int i2, int i3, Composer composer, int i4) {
        BackupAndRestoreScreen(function0, function1, function2, function3, function4, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit BackupHistoryRow$lambda$82(BackupHistory.Record record, boolean z, Function0 function0, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        BackupHistoryRow(record, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupHistorySection$lambda$73(List list, Function1 function1, int i, Composer composer, int i2) {
        BackupHistorySection(list, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupHistorySection$lambda$77(List list, Function1 function1, int i, Composer composer, int i2) {
        BackupHistorySection(list, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit BackupTab$lambda$67(BackupViewModel backupViewModel, Function0 function0, Function1 function1, String str, Function1 function2, String str2, Function1 function3, int i, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        BackupTab(backupViewModel, function0, function1, str, function2, str2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CategorySwitchRow_lVb_Clg$lambda$179(String str, ImageVector imageVector, long j, boolean z, Function1 function1, String str2, boolean z2, boolean z3, int i, int i2, Composer composer, int i3) {
        m32CategorySwitchRowlVb_Clg(str, imageVector, j, z, function1, str2, z2, z3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DestinationRow$lambda$145(RcloneRemoteStore.Remote remote, boolean z, Function1 function1, Function0 function0, int i, Composer composer, int i2) {
        DestinationRow(remote, z, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DestinationsSection$lambda$140(List list, boolean z, Function0 function0, Function2 function2, int i, Composer composer, int i2) {
        DestinationsSection(list, z, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailValueRow$lambda$148(String str, String str2, boolean z, int i, Composer composer, int i2) {
        DetailValueRow(str, str2, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeviceNameSection$lambda$72(boolean z, int i, Composer composer, int i2) {
        DeviceNameSection(z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoLine$lambda$172(String str, String str2, int i, Composer composer, int i2) {
        InfoLine(str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LocalExportActions$lambda$155(boolean z, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        LocalExportActions(z, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MaxFileSizeRow$lambda$96(int i, boolean z, Function1 function1, int i2, Composer composer, int i3) {
        MaxFileSizeRow(i, z, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PrimaryActionContent$lambda$7(RowScope rowScope, ImageVector imageVector, String str, boolean z, Float f, Function0 function0, int i, int i2, Composer composer, int i3) {
        PrimaryActionContent(rowScope, imageVector, str, z, f, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReportLine_XO_JAsU$lambda$193(String str, ImageVector imageVector, long j, int i, Composer composer, int i2) {
        m33ReportLineXOJAsU(str, imageVector, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit RestoreProgressSection$lambda$191(BackupViewModel backupViewModel, boolean z, boolean z2, String str, Function0 function0, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        RestoreProgressSection(backupViewModel, z, z2, str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit RestoreReport$lambda$139(BackupImporter.Report report, Function0 function0, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        RestoreReport(report, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RestoreSourceRow_Y2L_72g$lambda$166(ImageVector imageVector, long j, String str, boolean z, Function0 function0, boolean z2, String str2, Function2 function2, int i, int i2, Composer composer, int i3) {
        m34RestoreSourceRowY2L_72g(imageVector, j, str, z, function0, z2, str2, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit RestoreTab$lambda$116(BackupViewModel backupViewModel, Function1 function1, Function0 function0, String str, Function1 function2, int i, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        RestoreTab(backupViewModel, function1, function0, str, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit RestoreTab$lambda$121(BackupViewModel backupViewModel, Function1 function1, Function0 function0, String str, Function1 function2, int i, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        RestoreTab(backupViewModel, function1, function0, str, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit RestoreTab$lambda$129(BackupViewModel backupViewModel, Function1 function1, Function0 function0, String str, Function1 function2, int i, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        RestoreTab(backupViewModel, function1, function0, str, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ResultDestinationRow$lambda$153(BackupHistory.DestinationOutcome destinationOutcome, boolean z, int i, Composer composer, int i2) {
        ResultDestinationRow(destinationOutcome, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ServerPackagePicker$lambda$170(BackupViewModel backupViewModel, RcloneRemoteStore.Remote remote, Function0 function0, int i, Composer composer, int i2) {
        ServerPackagePicker(backupViewModel, remote, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PrimaryActionContent(final RowScope $this$PrimaryActionContent, final ImageVector icon, final String label, final boolean busy, Float fraction, Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        final Float fraction2;
        Function0<Unit> function1;
        Function0<Unit> function2;
        Composer $composer2;
        Composer $composer3;
        Function0 factory$iv$iv$iv;
        Composer $composer4 = $composer.startRestartGroup(-1525068628);
        ComposerKt.sourceInformation($composer4, "C(PrimaryActionContent)P(2,3)204@9795L28,205@9828L11:BackupAndRestoreScreen.kt#dyv0on");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer4.changed(icon) ? 32 : 16;
        }
        if ((i & 2) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer4.changed(label) ? 256 : 128;
        }
        if ((i & 4) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer4.changed(busy) ? 2048 : 1024;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 24576;
            fraction2 = fraction;
        } else if (($changed & 24576) == 0) {
            fraction2 = fraction;
            $dirty |= $composer4.changed(fraction2) ? 16384 : 8192;
        } else {
            fraction2 = fraction;
        }
        int i3 = i & 16;
        if (i3 != 0) {
            $dirty |= 196608;
            function1 = function0;
        } else if ((196608 & $changed) == 0) {
            function1 = function0;
            $dirty |= $composer4.changedInstance(function1) ? 131072 : 65536;
        } else {
            function1 = function0;
        }
        if ((74897 & $dirty) != 74896 || !$composer4.getSkipping()) {
            if (i2 != 0) {
                fraction2 = null;
            }
            if (i3 == 0) {
                function2 = function1;
            } else {
                function2 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1525068628, $dirty, -1, "com.openminis.app.ui.settings.backup.PrimaryActionContent (BackupAndRestoreScreen.kt:143)");
            }
            if (busy) {
                $composer4.startReplaceGroup(-1183944358);
                ComposerKt.sourceInformation($composer4, "159@7899L44");
                final String stopActionLabel = StringResources_androidKt.stringResource(R.string.restore_stop_action, $composer4, 0);
                if (function2 != null) {
                    $composer4.startReplaceGroup(-1183021178);
                    ComposerKt.sourceInformation($composer4, "174@8730L127,169@8532L897");
                    Modifier modifier = ClickableKt.clickable-oSLSa3U$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(36)), RoundedCornerShapeKt.getCircleShape()), false, (String) null, (Role) null, (MutableInteractionSource) null, function2, 15, (Object) null);
                    $composer4.startReplaceGroup(1624428773);
                    ComposerKt.sourceInformation($composer4, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                    boolean invalid$iv = $composer4.changed(stopActionLabel);
                    Object it$iv = $composer4.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda44
                            public final Object invoke(Object obj) {
                                return BackupAndRestoreScreenKt.PrimaryActionContent$lambda$1$lambda$0(stopActionLabel, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        $composer4.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer4.endReplaceGroup();
                    Modifier modifier$iv$iv = SemanticsModifierKt.semantics$default(modifier, false, (Function1) it$iv, 1, (Object) null);
                    Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                    int $changed$iv$iv = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                    CompositionLocalMap localMap$iv$iv = $composer4.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifier$iv$iv);
                    Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        factory$iv$iv$iv = factory$iv$iv$iv2;
                        $composer4.createNode(factory$iv$iv$iv);
                    } else {
                        factory$iv$iv$iv = factory$iv$iv$iv2;
                        $composer4.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer4);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                    int i4 = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope = BoxScopeInstance.INSTANCE;
                    int i5 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -458155641, "C184@9163L7,181@9002L18,180@8944L245,190@9388L7,186@9206L209:BackupAndRestoreScreen.kt#dyv0on");
                    Modifier modifier2 = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24));
                    float f = Dp.constructor-impl((float) 2.5d);
                    CompositionLocal this_$iv = ContentColorKt.getLocalContentColor();
                    ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume = $composer4.consume(this_$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    long j = ((Color) objConsume).unbox-impl();
                    $composer4.startReplaceGroup(-1815893129);
                    ComposerKt.sourceInformation($composer4, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                    boolean invalid$iv2 = ($dirty & 57344) == 16384;
                    Object it$iv2 = $composer4.rememberedValue();
                    if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda46
                            public final Object invoke() {
                                return Float.valueOf(BackupAndRestoreScreenKt.PrimaryActionContent$lambda$4$lambda$3$lambda$2(fraction2));
                            }
                        };
                        $composer4.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer4.endReplaceGroup();
                    ProgressIndicatorKt.CircularProgressIndicator-IyT6zlY((Function0) it$iv2, modifier2, j, f, 0L, 0, 0.0f, $composer4, 3120, 112);
                    Modifier modifierClip = ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float) 1.5d)));
                    CompositionLocal this_$iv2 = ContentColorKt.getLocalContentColor();
                    ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume2 = $composer4.consume(this_$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(modifierClip, ((Color) objConsume2).unbox-impl(), (Shape) null, 2, (Object) null), $composer4, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endReplaceGroup();
                } else {
                    $composer4.startReplaceGroup(-1181602587);
                    ComposerKt.sourceInformation($composer4, "198@9660L7,195@9513L18,194@9459L223");
                    Modifier modifier3 = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18));
                    float f2 = Dp.constructor-impl(2);
                    CompositionLocal this_$iv3 = ContentColorKt.getLocalContentColor();
                    ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume3 = $composer4.consume(this_$iv3);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    long j2 = ((Color) objConsume3).unbox-impl();
                    $composer4.startReplaceGroup(1624453720);
                    ComposerKt.sourceInformation($composer4, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                    boolean invalid$iv3 = ($dirty & 57344) == 16384;
                    Object it$iv3 = $composer4.rememberedValue();
                    if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda47
                            public final Object invoke() {
                                return Float.valueOf(BackupAndRestoreScreenKt.PrimaryActionContent$lambda$6$lambda$5(fraction2));
                            }
                        };
                        $composer4.updateRememberedValue(value$iv3);
                        it$iv3 = value$iv3;
                    }
                    $composer4.endReplaceGroup();
                    ProgressIndicatorKt.CircularProgressIndicator-IyT6zlY((Function0) it$iv3, modifier3, j2, f2, 0L, 0, 0.0f, $composer4, 3120, 112);
                    $composer4.endReplaceGroup();
                }
                $composer4.endReplaceGroup();
                $composer2 = $composer4;
            } else {
                $composer4.startReplaceGroup(-1181350650);
                ComposerKt.sourceInformation($composer4, "202@9714L70");
                $composer2 = $composer4;
                IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), 0L, $composer4, (($dirty >> 3) & 14) | 432, 8);
                $composer2.endReplaceGroup();
            }
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer2, 6);
            $composer3 = $composer2;
            TextKt.Text--4IGK_g(label, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, ($dirty >> 6) & 14, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function1 = function2;
        } else {
            $composer4.skipToGroupEnd();
            fraction2 = fraction2;
            $composer3 = $composer4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Float f3 = fraction2;
            final Function0<Unit> function3 = function1;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda48
                public final Object invoke(Object obj, Object obj2) {
                    return BackupAndRestoreScreenKt.PrimaryActionContent$lambda$7($this$PrimaryActionContent, icon, label, busy, f3, function3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PrimaryActionContent$lambda$1$lambda$0(String $stopActionLabel, SemanticsPropertyReceiver $this$semantics) {
        Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
        SemanticsPropertiesKt.setRole-kuIjeqM($this$semantics, Role.Companion.getButton-o7Vup1c());
        SemanticsPropertiesKt.setContentDescription($this$semantics, $stopActionLabel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float PrimaryActionContent$lambda$4$lambda$3$lambda$2(Float $fraction) {
        if ($fraction != null) {
            return $fraction.floatValue();
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float PrimaryActionContent$lambda$6$lambda$5(Float $fraction) {
        if ($fraction != null) {
            return $fraction.floatValue();
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupAndRestoreScreen$lambda$13$lambda$12(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupAndRestoreScreen$lambda$15$lambda$14(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static final void BackupAndRestoreScreen(final Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Function1<? super String, Unit> function3, Function1<? super String, Unit> function4, int initialTab, Composer $composer, final int $changed, final int i) {
        Function0<Unit> function5;
        Function0<Unit> function6;
        Function1<? super String, Unit> function7;
        Function1<? super String, Unit> function8;
        int initialTab2;
        Function0<Unit> function9;
        Function0<Unit> function10;
        Function1<? super String, Unit> function11;
        Function1<? super String, Unit> function12;
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer2 = $composer.startRestartGroup(-2091137108);
        ComposerKt.sourceInformation($composer2, "C(BackupAndRestoreScreen)P(1,4,3,5,2)216@10146L2,222@10563L2,223@10611L2,224@10659L2,229@10881L11,236@11386L30,236@11369L47,239@11563L31,240@11620L31,241@11681L31,243@11743L37,243@11799L1948,243@11718L2029:BackupAndRestoreScreen.kt#dyv0on");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            function5 = function1;
        } else if (($changed & 48) == 0) {
            function5 = function1;
            $dirty |= $composer2.changedInstance(function5) ? 32 : 16;
        } else {
            function5 = function1;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            function6 = function2;
        } else if (($changed & 384) == 0) {
            function6 = function2;
            $dirty |= $composer2.changedInstance(function6) ? 256 : 128;
        } else {
            function6 = function2;
        }
        int i4 = i & 8;
        if (i4 != 0) {
            $dirty |= 3072;
            function7 = function3;
        } else if (($changed & 3072) == 0) {
            function7 = function3;
            $dirty |= $composer2.changedInstance(function7) ? 2048 : 1024;
        } else {
            function7 = function3;
        }
        int i5 = i & 16;
        if (i5 != 0) {
            $dirty |= 24576;
            function8 = function4;
        } else if (($changed & 24576) == 0) {
            function8 = function4;
            $dirty |= $composer2.changedInstance(function8) ? 16384 : 8192;
        } else {
            function8 = function4;
        }
        int i6 = i & 32;
        if (i6 != 0) {
            $dirty |= 196608;
            initialTab2 = initialTab;
        } else if (($changed & 196608) == 0) {
            initialTab2 = initialTab;
            $dirty |= $composer2.changed(initialTab2) ? 131072 : 65536;
        } else {
            initialTab2 = initialTab;
        }
        if (($dirty & 74899) == 74898 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            function9 = function5;
            function10 = function6;
            function11 = function7;
        } else {
            if (i2 != 0) {
                $composer2.startReplaceGroup(-432138612);
                ComposerKt.sourceInformation($composer2, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                Object it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda19
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer2.endReplaceGroup();
                function9 = (Function0) it$iv;
            } else {
                function9 = function1;
            }
            if (i3 != 0) {
                $composer2.startReplaceGroup(-432125268);
                ComposerKt.sourceInformation($composer2, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                Object it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda20
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer2.endReplaceGroup();
                function10 = (Function0) it$iv2;
            } else {
                function10 = function6;
            }
            if (i4 != 0) {
                $composer2.startReplaceGroup(-432123732);
                ComposerKt.sourceInformation($composer2, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                Object it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda21
                        public final Object invoke(Object obj) {
                            return BackupAndRestoreScreenKt.BackupAndRestoreScreen$lambda$13$lambda$12((String) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv3);
                    it$iv3 = value$iv3;
                }
                $composer2.endReplaceGroup();
                function11 = (Function1) it$iv3;
            } else {
                function11 = function7;
            }
            if (i5 != 0) {
                $composer2.startReplaceGroup(-432122196);
                ComposerKt.sourceInformation($composer2, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                Object it$iv4 = $composer2.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = new Function1() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda23
                        public final Object invoke(Object obj) {
                            return BackupAndRestoreScreenKt.BackupAndRestoreScreen$lambda$15$lambda$14((String) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv4);
                    it$iv4 = value$iv4;
                }
                $composer2.endReplaceGroup();
                function12 = (Function1) it$iv4;
            } else {
                function12 = function8;
            }
            final int initialTab3 = i6 != 0 ? 0 : initialTab2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2091137108, $dirty, -1, "com.openminis.app.ui.settings.backup.BackupAndRestoreScreen (BackupAndRestoreScreen.kt:228)");
            }
            ComposerKt.sourceInformationMarkerStart($composer2, 1729797275, "CC(viewModel)P(3,2,1)56@2573L7,67@2980L63:ViewModel.kt#3tja67");
            HasDefaultViewModelProviderFactory current = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, 6);
            if (current == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
            }
            CreationExtras extras$iv = current instanceof HasDefaultViewModelProviderFactory ? current.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            int $dirty2 = $dirty;
            BackupViewModel backupViewModelViewModel = ViewModelKt.viewModel(Reflection.getOrCreateKotlinClass(BackupViewModel.class), current, (String) null, (ViewModelProvider.Factory) null, extras$iv, $composer2, ((0 << 3) & 112) | ((0 << 3) & 896) | ((0 << 3) & 7168) | ((0 << 3) & 57344), 0);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            BackupViewModel vm = backupViewModelViewModel;
            Object[] objArr = new Object[0];
            $composer2.startReplaceGroup(-432098904);
            ComposerKt.sourceInformation($composer2, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
            boolean invalid$iv = ($dirty2 & 458752) == 131072;
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda24
                    public final Object invoke() {
                        return BackupAndRestoreScreenKt.BackupAndRestoreScreen$lambda$17$lambda$16(initialTab3);
                    }
                };
                $composer2.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            $composer2.endReplaceGroup();
            MutableState tab$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) it$iv5, $composer2, 0);
            $composer2.startReplaceGroup(-432093239);
            ComposerKt.sourceInformation($composer2, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
            Object it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv6 = mutableStateMutableStateOf$default;
            }
            MutableState backupPassphrase$delegate = (MutableState) it$iv6;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-432091415);
            ComposerKt.sourceInformation($composer2, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
            Object it$iv7 = $composer2.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv6 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv6);
                it$iv7 = value$iv6;
            }
            MutableState backupConfirm$delegate = (MutableState) it$iv7;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-432089463);
            ComposerKt.sourceInformation($composer2, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
            Object it$iv8 = $composer2.rememberedValue();
            if (it$iv8 == Composer.Companion.getEmpty()) {
                Object value$iv7 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv7);
                it$iv8 = value$iv7;
            }
            MutableState restorePassphrase$delegate = (MutableState) it$iv8;
            $composer2.endReplaceGroup();
            int initialTab4 = initialTab3;
            SettingsComponentsKt.SettingsScaffold(StringResources_androidKt.stringResource(R.string.backup_title, $composer2, 0), function0, (Function2) null, (Function2) null, false, (Function2) null, false, (Function2) null, ComposableLambdaKt.rememberComposableLambda(1202620810, true, new AnonymousClass5(vm, function9, function11, function12, function10, tab$delegate, backupPassphrase$delegate, backupConfirm$delegate, restorePassphrase$delegate), $composer2, 54), $composer2, (($dirty2 << 3) & 112) | 100663296, 252);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            initialTab2 = initialTab4;
            function8 = function12;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function0<Unit> function13 = function9;
            final Function0<Unit> function14 = function10;
            final Function1<? super String, Unit> function15 = function11;
            final Function1<? super String, Unit> function16 = function8;
            final int i7 = initialTab2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda25
                public final Object invoke(Object obj, Object obj2) {
                    return BackupAndRestoreScreenKt.BackupAndRestoreScreen$lambda$29(function0, function13, function14, function15, function16, i7, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState BackupAndRestoreScreen$lambda$17$lambda$16(int $initialTab) {
        return SnapshotStateKt.mutableStateOf$default(Integer.valueOf($initialTab), (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int BackupAndRestoreScreen$lambda$18(MutableState<Integer> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Number) $this$getValue$iv.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BackupAndRestoreScreen$lambda$19(MutableState<Integer> mutableState, int i) {
        Object value$iv = Integer.valueOf(i);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String BackupAndRestoreScreen$lambda$21(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BackupAndRestoreScreen$lambda$22(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String BackupAndRestoreScreen$lambda$24(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BackupAndRestoreScreen$lambda$25(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String BackupAndRestoreScreen$lambda$27(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BackupAndRestoreScreen$lambda$28(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$BackupAndRestoreScreen$5, reason: invalid class name */
    /* JADX INFO: compiled from: BackupAndRestoreScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass5 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $backupConfirm$delegate;
        final /* synthetic */ MutableState<String> $backupPassphrase$delegate;
        final /* synthetic */ Function1<String, Unit> $onBrowseDestination;
        final /* synthetic */ Function0<Unit> $onChooseRestoreServer;
        final /* synthetic */ Function0<Unit> $onManageDestinations;
        final /* synthetic */ Function1<String, Unit> $onOpenHistoryRecord;
        final /* synthetic */ MutableState<String> $restorePassphrase$delegate;
        final /* synthetic */ MutableState<Integer> $tab$delegate;
        final /* synthetic */ BackupViewModel $vm;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass5(BackupViewModel backupViewModel, Function0<Unit> function0, Function1<? super String, Unit> function1, Function1<? super String, Unit> function2, Function0<Unit> function3, MutableState<Integer> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4) {
            this.$vm = backupViewModel;
            this.$onManageDestinations = function0;
            this.$onOpenHistoryRecord = function1;
            this.$onBrowseDestination = function2;
            this.$onChooseRestoreServer = function3;
            this.$tab$delegate = mutableState;
            this.$backupPassphrase$delegate = mutableState2;
            this.$backupConfirm$delegate = mutableState3;
            this.$restorePassphrase$delegate = mutableState4;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) throws NoWhenBranchMatchedException {
            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void invoke(ColumnScope $this$SettingsScaffold, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter($this$SettingsScaffold, "$this$SettingsScaffold");
            ComposerKt.sourceInformation($composer, "C248@11979L518,244@11809L688:BackupAndRestoreScreen.kt#dyv0on");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1202620810, $changed, -1, "com.openminis.app.ui.settings.backup.BackupAndRestoreScreen.<anonymous> (BackupAndRestoreScreen.kt:244)");
                }
                SegmentedButtonKt.SingleChoiceSegmentedButtonRow-uFdPcIQ(PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(12)), 0.0f, ComposableLambdaKt.rememberComposableLambda(1717833631, true, new AnonymousClass1(this.$tab$delegate), $composer, 54), $composer, 390, 2);
                if (BackupAndRestoreScreenKt.BackupAndRestoreScreen$lambda$18(this.$tab$delegate) == 0) {
                    $composer.startReplaceGroup(-716140744);
                    ComposerKt.sourceInformation($composer, "275@13320L25,277@13422L22,272@13162L297");
                    BackupViewModel backupViewModel = this.$vm;
                    Function0<Unit> function0 = this.$onManageDestinations;
                    Function1<String, Unit> function1 = this.$onOpenHistoryRecord;
                    String strBackupAndRestoreScreen$lambda$21 = BackupAndRestoreScreenKt.BackupAndRestoreScreen$lambda$21(this.$backupPassphrase$delegate);
                    $composer.startReplaceGroup(392545890);
                    ComposerKt.sourceInformation($composer, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                    final MutableState<String> mutableState = this.$backupPassphrase$delegate;
                    Object it$iv = $composer.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$BackupAndRestoreScreen$5$$ExternalSyntheticLambda0
                            public final Object invoke(Object obj) {
                                return BackupAndRestoreScreenKt.AnonymousClass5.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    Function1 function2 = (Function1) it$iv;
                    $composer.endReplaceGroup();
                    String strBackupAndRestoreScreen$lambda$24 = BackupAndRestoreScreenKt.BackupAndRestoreScreen$lambda$24(this.$backupConfirm$delegate);
                    $composer.startReplaceGroup(392549151);
                    ComposerKt.sourceInformation($composer, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                    final MutableState<String> mutableState2 = this.$backupConfirm$delegate;
                    Object it$iv2 = $composer.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$BackupAndRestoreScreen$5$$ExternalSyntheticLambda1
                            public final Object invoke(Object obj) {
                                return BackupAndRestoreScreenKt.AnonymousClass5.invoke$lambda$3$lambda$2(mutableState2, (String) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer.endReplaceGroup();
                    BackupAndRestoreScreenKt.BackupTab(backupViewModel, function0, function1, strBackupAndRestoreScreen$lambda$21, function2, strBackupAndRestoreScreen$lambda$24, (Function1) it$iv2, $composer, 1597440, 0);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-715818065);
                    ComposerKt.sourceInformation($composer, "284@13690L26,280@13489L242");
                    BackupViewModel backupViewModel2 = this.$vm;
                    Function1<String, Unit> function3 = this.$onBrowseDestination;
                    Function0<Unit> function4 = this.$onChooseRestoreServer;
                    String strBackupAndRestoreScreen$lambda$27 = BackupAndRestoreScreenKt.BackupAndRestoreScreen$lambda$27(this.$restorePassphrase$delegate);
                    $composer.startReplaceGroup(392557731);
                    ComposerKt.sourceInformation($composer, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                    final MutableState<String> mutableState3 = this.$restorePassphrase$delegate;
                    Object it$iv3 = $composer.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$BackupAndRestoreScreen$5$$ExternalSyntheticLambda2
                            public final Object invoke(Object obj) {
                                return BackupAndRestoreScreenKt.AnonymousClass5.invoke$lambda$5$lambda$4(mutableState3, (String) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv3);
                        it$iv3 = value$iv3;
                    }
                    $composer.endReplaceGroup();
                    BackupAndRestoreScreenKt.RestoreTab(backupViewModel2, function3, function4, strBackupAndRestoreScreen$lambda$27, (Function1) it$iv3, $composer, 24576, 0);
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

        /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$BackupAndRestoreScreen$5$1, reason: invalid class name */
        /* JADX INFO: compiled from: BackupAndRestoreScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass1 implements Function3<SingleChoiceSegmentedButtonRowScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<Integer> $tab$delegate;

            AnonymousClass1(MutableState<Integer> mutableState) {
                this.$tab$delegate = mutableState;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                invoke((SingleChoiceSegmentedButtonRowScope) p1, (Composer) p2, ((Number) p3).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(SingleChoiceSegmentedButtonRowScope $this$SingleChoiceSegmentedButtonRow, Composer $composer, int $changed) {
                Intrinsics.checkNotNullParameter($this$SingleChoiceSegmentedButtonRow, "$this$SingleChoiceSegmentedButtonRow");
                ComposerKt.sourceInformation($composer, "C251@12073L11,252@12134L31,249@11993L240,256@12326L11,257@12387L31,254@12246L241:BackupAndRestoreScreen.kt#dyv0on");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$SingleChoiceSegmentedButtonRow) ? 4 : 2;
                }
                int $dirty2 = $dirty;
                if (($dirty2 & 19) != 18 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1717833631, $dirty2, -1, "com.openminis.app.ui.settings.backup.BackupAndRestoreScreen.<anonymous>.<anonymous> (BackupAndRestoreScreen.kt:249)");
                    }
                    boolean z = BackupAndRestoreScreenKt.BackupAndRestoreScreen$lambda$18(this.$tab$delegate) == 0;
                    $composer.startReplaceGroup(-1158953229);
                    ComposerKt.sourceInformation($composer, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                    boolean invalid$iv = $composer.changed(this.$tab$delegate);
                    final MutableState<Integer> mutableState = this.$tab$delegate;
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$BackupAndRestoreScreen$5$1$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return BackupAndRestoreScreenKt.AnonymousClass5.AnonymousClass1.invoke$lambda$1$lambda$0(mutableState);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    SegmentedButtonKt.SegmentedButton($this$SingleChoiceSegmentedButtonRow, z, (Function0) it$iv, SegmentedButtonDefaults.INSTANCE.itemShape(0, 2, (CornerBasedShape) null, $composer, 3126, 4), (Modifier) null, false, (SegmentedButtonColors) null, (BorderStroke) null, (MutableInteractionSource) null, (Function2) null, ComposableSingletons$BackupAndRestoreScreenKt.INSTANCE.m73getLambda1$app_githubDebug(), $composer, $dirty2 & 14, 6, 504);
                    boolean z2 = BackupAndRestoreScreenKt.BackupAndRestoreScreen$lambda$18(this.$tab$delegate) == 1;
                    $composer.startReplaceGroup(-1158945133);
                    ComposerKt.sourceInformation($composer, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                    boolean invalid$iv2 = $composer.changed(this.$tab$delegate);
                    final MutableState<Integer> mutableState2 = this.$tab$delegate;
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$BackupAndRestoreScreen$5$1$$ExternalSyntheticLambda1
                            public final Object invoke() {
                                return BackupAndRestoreScreenKt.AnonymousClass5.AnonymousClass1.invoke$lambda$3$lambda$2(mutableState2);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer.endReplaceGroup();
                    SegmentedButtonKt.SegmentedButton($this$SingleChoiceSegmentedButtonRow, z2, (Function0) it$iv2, SegmentedButtonDefaults.INSTANCE.itemShape(1, 2, (CornerBasedShape) null, $composer, 3126, 4), (Modifier) null, false, (SegmentedButtonColors) null, (BorderStroke) null, (MutableInteractionSource) null, (Function2) null, ComposableSingletons$BackupAndRestoreScreenKt.INSTANCE.m82getLambda2$app_githubDebug(), $composer, $dirty2 & 14, 6, 504);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(MutableState $tab$delegate) {
                BackupAndRestoreScreenKt.BackupAndRestoreScreen$lambda$19($tab$delegate, 0);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$3$lambda$2(MutableState $tab$delegate) {
                BackupAndRestoreScreenKt.BackupAndRestoreScreen$lambda$19($tab$delegate, 1);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $backupPassphrase$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            BackupAndRestoreScreenKt.BackupAndRestoreScreen$lambda$22($backupPassphrase$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(MutableState $backupConfirm$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            BackupAndRestoreScreenKt.BackupAndRestoreScreen$lambda$25($backupConfirm$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(MutableState $restorePassphrase$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            BackupAndRestoreScreenKt.BackupAndRestoreScreen$lambda$28($restorePassphrase$delegate, it);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupTab$lambda$33$lambda$32(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:133:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:231:0x07ea  */
    /* JADX WARN: Code duplicated, block: B:236:0x0800  */
    /* JADX WARN: Code duplicated, block: B:239:0x080a  */
    /* JADX WARN: Code duplicated, block: B:244:0x081f  */
    /* JADX WARN: Code duplicated, block: B:245:0x0835  */
    /* JADX WARN: Code duplicated, block: B:299:0x081a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:300:0x081c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:301:? A[LOOP:0: B:237:0x0804->B:301:?, LOOP_END, SYNTHETIC] */
    public static final void BackupTab(final BackupViewModel vm, Function0<Unit> function0, Function1<? super String, Unit> function1, final String passphrase, final Function1<? super String, Unit> function2, final String confirm, final Function1<? super String, Unit> function3, Composer $composer, final int $changed, final int i) throws NoWhenBranchMatchedException {
        Function0<Unit> function4;
        Function1<? super String, Unit> function5;
        Function0<Unit> function6;
        BackupAndRestoreScreenKt$BackupTab$3$1 value$iv;
        boolean z;
        boolean z2;
        int i2;
        String strStringResource;
        String str;
        Function0 factory$iv$iv$iv;
        ButtonColors buttonColors;
        Object value$iv2;
        int i3;
        final String str2;
        long j;
        Function1<? super String, Unit> function7;
        Iterable $this$none$iv;
        Iterator it;
        boolean z3;
        Object element$iv;
        String hint;
        Composer $composer2 = $composer.startRestartGroup(-2079226964);
        ComposerKt.sourceInformation($composer2, "C(BackupTab)P(6,2,3,5,4)298@14056L2,299@14104L2,305@14298L7,306@14338L16,307@14385L16,308@14444L16,312@14684L16,313@14733L16,314@14780L16,315@14837L16,316@14898L16,317@14951L16,318@15006L16,319@15057L16,327@15541L37,325@15403L175,332@15840L680,332@15819L701,346@16593L7,347@16638L372,347@16605L405,362@17189L37,377@17896L47,379@17983L800,376@17862L921,404@18847L50,420@19742L4144,403@18813L5073,513@24379L25,509@24233L178,517@24437L4166,667@31828L99:BackupAndRestoreScreen.kt#dyv0on");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(vm) ? 4 : 2;
        }
        int i4 = i & 2;
        if (i4 != 0) {
            $dirty |= 48;
            function4 = function0;
        } else if (($changed & 48) == 0) {
            function4 = function0;
            $dirty |= $composer2.changedInstance(function4) ? 32 : 16;
        } else {
            function4 = function0;
        }
        int i5 = i & 4;
        if (i5 != 0) {
            $dirty |= 384;
            function5 = function1;
        } else if (($changed & 384) == 0) {
            function5 = function1;
            $dirty |= $composer2.changedInstance(function5) ? 256 : 128;
        } else {
            function5 = function1;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(passphrase) ? 2048 : 1024;
        }
        if ((i & 16) != 0) {
            $dirty |= 24576;
        } else if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 16384 : 8192;
        }
        if ((i & 32) != 0) {
            $dirty |= 196608;
        } else if (($changed & 196608) == 0) {
            $dirty |= $composer2.changed(confirm) ? 131072 : 65536;
        }
        if ((i & 64) != 0) {
            $dirty |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 1048576 : 524288;
        }
        int $dirty2 = $dirty;
        if ((599187 & $dirty2) == 599186 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            function6 = function4;
            function7 = function5;
        } else {
            if (i4 != 0) {
                $composer2.startReplaceGroup(2068880624);
                ComposerKt.sourceInformation($composer2, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                Object it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda34
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv3);
                    it$iv = value$iv3;
                }
                $composer2.endReplaceGroup();
                function6 = (Function0) it$iv;
            } else {
                function6 = function4;
            }
            if (i5 != 0) {
                $composer2.startReplaceGroup(2068882160);
                ComposerKt.sourceInformation($composer2, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                Object it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = new Function1() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda35
                        public final Object invoke(Object obj) {
                            return BackupAndRestoreScreenKt.BackupTab$lambda$33$lambda$32((String) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv4);
                    it$iv2 = value$iv4;
                }
                $composer2.endReplaceGroup();
                function5 = (Function1) it$iv2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2079226964, $dirty2, -1, "com.openminis.app.ui.settings.backup.BackupTab (BackupAndRestoreScreen.kt:304)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context context = (Context) objConsume;
            State selected$delegate = SnapshotStateKt.collectAsState(vm.getSelected(), (CoroutineContext) null, $composer2, 0, 1);
            final State encrypt$delegate = SnapshotStateKt.collectAsState(vm.getEncrypt(), (CoroutineContext) null, $composer2, 0, 1);
            final State maxFileSizeMB$delegate = SnapshotStateKt.collectAsState(vm.getMaxFileSizeMB(), (CoroutineContext) null, $composer2, 0, 1);
            Function1<? super String, Unit> function8 = function5;
            final State running$delegate = SnapshotStateKt.collectAsState(vm.getExportRunning(), (CoroutineContext) null, $composer2, 0, 1);
            SnapshotStateKt.collectAsState(vm.getStatusText(), (CoroutineContext) null, $composer2, 0, 1);
            State error$delegate = SnapshotStateKt.collectAsState(vm.getErrorText(), (CoroutineContext) null, $composer2, 0, 1);
            State destinations$delegate = SnapshotStateKt.collectAsState(vm.getDestinations(), (CoroutineContext) null, $composer2, 0, 1);
            State historyRecords$delegate = SnapshotStateKt.collectAsState(vm.getHistoryRecords(), (CoroutineContext) null, $composer2, 0, 1);
            State lastResult$delegate = SnapshotStateKt.collectAsState(vm.getLastResult(), (CoroutineContext) null, $composer2, 0, 1);
            State exportReady$delegate = SnapshotStateKt.collectAsState(vm.getExportReady(), (CoroutineContext) null, $composer2, 0, 1);
            State saveState$delegate = SnapshotStateKt.collectAsState(vm.getSaveState(), (CoroutineContext) null, $composer2, 0, 1);
            ActivityResultContract createDocument = new ActivityResultContracts.CreateDocument("application/x-minisbak");
            $composer2.startReplaceGroup(2068928179);
            ComposerKt.sourceInformation($composer2, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(vm);
            Object value$iv5 = $composer2.rememberedValue();
            if (invalid$iv || value$iv5 == Composer.Companion.getEmpty()) {
                value$iv5 = new Function1() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda36
                    public final Object invoke(Object obj) {
                        return BackupAndRestoreScreenKt.BackupTab$lambda$46$lambda$45(vm, (Uri) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv5);
            }
            $composer2.endReplaceGroup();
            final ManagedActivityResultLauncher saveLauncher = ActivityResultRegistryKt.rememberLauncherForActivityResult(createDocument, (Function1) value$iv5, $composer2, 0);
            Unit unit = Unit.INSTANCE;
            $composer2.startReplaceGroup(2068938390);
            ComposerKt.sourceInformation($composer2, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changedInstance(vm);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                value$iv = new BackupAndRestoreScreenKt$BackupTab$3$1(vm, null);
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv3;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2) value$iv, $composer2, 6);
            CompositionLocal this_$iv2 = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(this_$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final LifecycleOwner lifecycleOwner = (LifecycleOwner) objConsume2;
            $composer2.startReplaceGroup(2068963618);
            ComposerKt.sourceInformation($composer2, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changedInstance(vm) | $composer2.changedInstance(lifecycleOwner);
            Object value$iv6 = $composer2.rememberedValue();
            if (invalid$iv3 || value$iv6 == Composer.Companion.getEmpty()) {
                value$iv6 = new Function1() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda37
                    public final Object invoke(Object obj) {
                        return BackupAndRestoreScreenKt.BackupTab$lambda$51$lambda$50(lifecycleOwner, vm, (DisposableEffectScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv6);
            }
            $composer2.endReplaceGroup();
            EffectsKt.DisposableEffect(lifecycleOwner, (Function1) value$iv6, $composer2, 0);
            if (BackupTab$lambda$35(encrypt$delegate)) {
                if ((passphrase.length() > 0) && Intrinsics.areEqual(passphrase, confirm)) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = true;
            }
            boolean passphraseValid = z;
            Iterable $this$any$iv = BackupTab$lambda$34(selected$delegate);
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it2 = $this$any$iv.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z2 = false;
                        break;
                    }
                    Object element$iv2 = it2.next();
                    if (((BackupCategory) element$iv2).getCarriesFileTree()) {
                        z2 = true;
                        break;
                    }
                }
            } else {
                z2 = false;
            }
            boolean hasFileTree = z2;
            DeviceNameSection(!BackupTab$lambda$37(running$delegate), $composer2, 0);
            if (!hasFileTree) {
                $composer2.startReplaceGroup(2068990812);
                ComposerKt.sourceInformation($composer2, "369@17498L46");
                strStringResource = StringResources_androidKt.stringResource(R.string.backup_include_footer, $composer2, 0);
                $composer2.endReplaceGroup();
                i2 = 0;
            } else if (BackupTab$lambda$36(maxFileSizeMB$delegate) == -1) {
                $composer2.startReplaceGroup(2068994178);
                ComposerKt.sourceInformation($composer2, "371@17603L52");
                strStringResource = StringResources_androidKt.stringResource(R.string.backup_file_footer_no_files, $composer2, 0);
                $composer2.endReplaceGroup();
                i2 = 0;
            } else if (BackupTab$lambda$36(maxFileSizeMB$delegate) != 0) {
                $composer2.startReplaceGroup(2068997776);
                ComposerKt.sourceInformation($composer2, "373@17715L66");
                i2 = 0;
                strStringResource = StringResources_androidKt.stringResource(R.string.backup_file_footer_limited, new Object[]{Integer.valueOf(BackupTab$lambda$36(maxFileSizeMB$delegate))}, $composer2, 0);
                $composer2.endReplaceGroup();
            } else {
                i2 = 0;
                $composer2.startReplaceGroup(2069000419);
                ComposerKt.sourceInformation($composer2, "374@17798L53");
                strStringResource = StringResources_androidKt.stringResource(R.string.backup_file_footer_unlimited, $composer2, 0);
                $composer2.endReplaceGroup();
            }
            int i6 = i2;
            String includeFooter = strStringResource;
            SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.backup_section_include, $composer2, i6), includeFooter, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-1517813816, true, new C00655(hasFileTree, vm, selected$delegate, running$delegate, maxFileSizeMB$delegate), $composer2, 54), $composer2, 3072, 4);
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.backup_section_encryption, $composer2, 0);
            if (BackupTab$lambda$35(encrypt$delegate)) {
                $composer2.startReplaceGroup(-284373877);
                ComposerKt.sourceInformation($composer2, "406@18943L49");
                String strStringResource3 = StringResources_androidKt.stringResource(R.string.backup_encrypt_footer_on, $composer2, 0);
                $composer2.endReplaceGroup();
                str = strStringResource3;
            } else if (BackupTab$lambda$34(selected$delegate).contains(BackupCategory.PROVIDERS) || BackupTab$lambda$34(selected$delegate).contains(BackupCategory.ENVIRONMENT_VARIABLES) || BackupTab$lambda$34(selected$delegate).contains(BackupCategory.MCP_SERVERS)) {
                $composer2.startReplaceGroup(-283733820);
                ComposerKt.sourceInformation($composer2, "416@19588L56");
                String strStringResource4 = StringResources_androidKt.stringResource(R.string.backup_encrypt_footer_off_creds, $composer2, 0);
                $composer2.endReplaceGroup();
                str = strStringResource4;
            } else {
                $composer2.startReplaceGroup(-283648694);
                ComposerKt.sourceInformation($composer2, "418@19674L50");
                String strStringResource5 = StringResources_androidKt.stringResource(R.string.backup_encrypt_footer_off, $composer2, 0);
                $composer2.endReplaceGroup();
                str = strStringResource5;
            }
            SettingsComponentsKt.SettingsSection(strStringResource2, str, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-1267063759, true, new AnonymousClass6(vm, encrypt$delegate, running$delegate, passphrase, function2, confirm, function3), $composer2, 54), $composer2, 3072, 4);
            List<RcloneRemoteStore.Remote> listBackupTab$lambda$40 = BackupTab$lambda$40(destinations$delegate);
            boolean z4 = !BackupTab$lambda$37(running$delegate);
            $composer2.startReplaceGroup(2069210983);
            ComposerKt.sourceInformation($composer2, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
            boolean invalid$iv4 = $composer2.changedInstance(vm);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv7 = (KFunction) new BackupAndRestoreScreenKt$BackupTab$7$1(vm);
                $composer2.updateRememberedValue(value$iv7);
                it$iv4 = value$iv7;
            }
            $composer2.endReplaceGroup();
            DestinationsSection(listBackupTab$lambda$40, z4, function6, (KFunction) it$iv4, $composer2, ($dirty2 << 3) & 896);
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16));
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $i$f$Column = $changed$iv$iv << 6;
            int $changed$iv$iv$iv = ($i$f$Column & 896) | 6;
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
            int i7 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i8 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1313600692, "C530@25230L127,553@26478L664,529@25195L1947:BackupAndRestoreScreen.kt#dyv0on");
            boolean z5 = BackupTab$lambda$37(running$delegate) || (!BackupTab$lambda$34(selected$delegate).isEmpty() && passphraseValid);
            if (BackupTab$lambda$37(running$delegate)) {
                $composer2.startReplaceGroup(-1312821632);
                ComposerKt.sourceInformation($composer2, "546@26204L11,547@26272L11,545@26139L171");
                ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                MaterialTheme materialTheme = MaterialTheme.INSTANCE;
                int $changed$iv = MaterialTheme.$stable;
                ButtonColors buttonColors2 = buttonDefaults.buttonColors-ro_MJ88(materialTheme.getColorScheme($composer2, $changed$iv).getError-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnError-0d7_KjU(), 0L, 0L, $composer2, ButtonDefaults.$stable << 12, 12);
                $composer2.endReplaceGroup();
                buttonColors = buttonColors2;
            } else {
                $composer2.startReplaceGroup(-1312577507);
                ComposerKt.sourceInformation($composer2, "550@26390L14");
                ButtonColors buttonColors3 = ButtonDefaults.INSTANCE.buttonColors($composer2, ButtonDefaults.$stable);
                $composer2.endReplaceGroup();
                buttonColors = buttonColors3;
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            $composer2.startReplaceGroup(-1150755028);
            ComposerKt.sourceInformation($composer2, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
            boolean invalid$iv5 = $composer2.changed(running$delegate) | $composer2.changedInstance(vm) | (($dirty2 & 7168) == 2048) | $composer2.changed(encrypt$delegate);
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
                i3 = 54;
                str2 = passphrase;
                value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda38
                    public final Object invoke() {
                        return BackupAndRestoreScreenKt.BackupTab$lambda$60$lambda$56$lambda$55(vm, str2, running$delegate, encrypt$delegate);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv5;
                i3 = 54;
                str2 = passphrase;
            }
            $composer2.endReplaceGroup();
            MinisButtonKt.MinisButton((Function0) value$iv2, modifierFillMaxWidth$default, z5, (Shape) null, buttonColors, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(701678628, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$BackupTab$8$2
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((RowScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope $this$MinisButton, Composer $composer3, int $changed2) {
                    Intrinsics.checkNotNullParameter($this$MinisButton, "$this$MinisButton");
                    ComposerKt.sourceInformation($composer3, "C559@26818L115,557@26683L449:BackupAndRestoreScreen.kt#dyv0on");
                    int $dirty3 = $changed2;
                    if (($changed2 & 6) == 0) {
                        $dirty3 |= $composer3.changed($this$MinisButton) ? 4 : 2;
                    }
                    if (($dirty3 & 19) != 18 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(701678628, $dirty3, -1, "com.openminis.app.ui.settings.backup.BackupTab.<anonymous>.<anonymous> (BackupAndRestoreScreen.kt:557)");
                        }
                        BackupAndRestoreScreenKt.PrimaryActionContent($this$MinisButton, BackupAndRestoreScreenKt.BackupTab$lambda$37(running$delegate) ? StopKt.getStop(Icons.Outlined.INSTANCE) : CloudUploadKt.getCloudUpload(Icons.Outlined.INSTANCE), StringResources_androidKt.stringResource(BackupAndRestoreScreenKt.BackupTab$lambda$37(running$delegate) ? R.string.backup_stop : R.string.backup_start, $composer3, 0), false, null, null, $composer3, ($dirty3 & 14) | 3072, 24);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, i3), $composer2, 805306416, 488);
            String it3 = BackupTab$lambda$39(error$delegate);
            $composer2.startReplaceGroup(-1150693186);
            ComposerKt.sourceInformation($composer2, "*571@27241L11,572@27298L10,569@27177L213");
            if (it3 != null) {
                TextKt.Text--4IGK_g(it3, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getError-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 48, 0, 65528);
                Unit unit2 = Unit.INSTANCE;
                Unit unit3 = Unit.INSTANCE;
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1150677202);
            ComposerKt.sourceInformation($composer2, "*593@28336L10,594@28400L11,591@28264L309");
            if (!BackupTab$lambda$37(running$delegate)) {
                if (BackupTab$lambda$34(selected$delegate).isEmpty()) {
                    $composer2.startReplaceGroup(-1150668709);
                    ComposerKt.sourceInformation($composer2, "585@27930L46");
                    hint = StringResources_androidKt.stringResource(R.string.backup_needs_category, $composer2, 0);
                    $composer2.endReplaceGroup();
                } else if (BackupTab$lambda$35(encrypt$delegate)) {
                    if (str2.length() == 0) {
                        $composer2.startReplaceGroup(-1150665571);
                        ComposerKt.sourceInformation($composer2, "586@28028L48");
                        hint = StringResources_androidKt.stringResource(R.string.backup_needs_passphrase, $composer2, 0);
                        $composer2.endReplaceGroup();
                    } else {
                        $this$none$iv = BackupTab$lambda$40(destinations$delegate);
                        if (!($this$none$iv instanceof Collection)) {
                            it = $this$none$iv.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z3 = true;
                                    break;
                                }
                                element$iv = it.next();
                                if (((RcloneRemoteStore.Remote) element$iv).getEnabled()) {
                                    z3 = false;
                                    break;
                                }
                            }
                        } else {
                            it = $this$none$iv.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z3 = true;
                                    break;
                                }
                                element$iv = it.next();
                                if (((RcloneRemoteStore.Remote) element$iv).getEnabled()) {
                                    z3 = false;
                                    break;
                                }
                            }
                        }
                        if (z3) {
                            $composer2.startReplaceGroup(-1150662336);
                            ComposerKt.sourceInformation($composer2, "587@28129L51");
                            hint = StringResources_androidKt.stringResource(R.string.backup_no_destination_hint, $composer2, 0);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(-1310720112);
                            $composer2.endReplaceGroup();
                            hint = null;
                        }
                    }
                } else {
                    $this$none$iv = BackupTab$lambda$40(destinations$delegate);
                    if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                        it = $this$none$iv.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z3 = true;
                                break;
                            }
                            element$iv = it.next();
                            if (((RcloneRemoteStore.Remote) element$iv).getEnabled()) {
                                z3 = false;
                                break;
                            }
                        }
                    } else {
                        z3 = true;
                    }
                    if (z3) {
                        $composer2.startReplaceGroup(-1150662336);
                        ComposerKt.sourceInformation($composer2, "587@28129L51");
                        hint = StringResources_androidKt.stringResource(R.string.backup_no_destination_hint, $composer2, 0);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-1310720112);
                        $composer2.endReplaceGroup();
                        hint = null;
                    }
                }
                if (hint != null) {
                    TextKt.Text--4IGK_g(hint, PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 48, 0, 65016);
                    Unit unit4 = Unit.INSTANCE;
                    Unit unit5 = Unit.INSTANCE;
                }
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final BackupRunController.RunResult r = BackupTab$lambda$42(lastResult$delegate);
            $composer2.startReplaceGroup(2069354532);
            ComposerKt.sourceInformation($composer2, "");
            if (r != null) {
                $composer2.startReplaceGroup(2069355115);
                ComposerKt.sourceInformation($composer2, "609@28860L37,610@28924L21,611@28961L1418,608@28818L1561,649@31107L62,650@31201L36,647@30953L303,652@31273L24,*655@31426L10,653@31344L409");
                if (!BackupTab$lambda$37(running$delegate)) {
                    SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.backup_ready, $composer2, 0), backupResultFooter(r, $composer2, 0), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-676468342, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$BackupTab$9$1
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope $this$SettingsSection, Composer $composer3, int $changed2) {
                            Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                            ComposerKt.sourceInformation($composer3, "C613@29023L44,612@28979L246,*633@30199L148:BackupAndRestoreScreen.kt#dyv0on");
                            if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-676468342, $changed2, -1, "com.openminis.app.ui.settings.backup.BackupTab.<anonymous>.<anonymous> (BackupAndRestoreScreen.kt:612)");
                                }
                                BackupAndRestoreScreenKt.DetailValueRow(StringResources_androidKt.stringResource(R.string.backup_history_size, $composer3, 0), BackupAndRestoreScreenKt.humanBytes(r.getTotalBytes()), r.getSkippedFiles() > 0 || !r.getDestinations().isEmpty(), $composer3, 0);
                                $composer3.startReplaceGroup(1848581508);
                                ComposerKt.sourceInformation($composer3, "622@29535L227,626@29796L66,618@29288L664");
                                if (r.getSkippedFiles() > 0) {
                                    BackupAndRestoreScreenKt.DetailValueRow(StringResources_androidKt.stringResource(BackupAndRestoreScreenKt.BackupTab$lambda$36(maxFileSizeMB$delegate) == -1 ? R.string.backup_result_files_not_included : R.string.backup_result_excluded_too_large, $composer3, 0), StringResources_androidKt.stringResource(R.string.backup_history_file_count, new Object[]{Integer.valueOf(r.getSkippedFiles())}, $composer3, 0), !r.getDestinations().isEmpty(), $composer3, 0);
                                }
                                $composer3.endReplaceGroup();
                                Iterable $this$forEachIndexed$iv = r.getDestinations();
                                BackupRunController.RunResult runResult = r;
                                int i9 = 0;
                                for (Object item$iv : $this$forEachIndexed$iv) {
                                    int index$iv = i9 + 1;
                                    if (i9 < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    BackupHistory.DestinationOutcome d = (BackupHistory.DestinationOutcome) item$iv;
                                    BackupAndRestoreScreenKt.ResultDestinationRow(d, i9 < CollectionsKt.getLastIndex(runResult.getDestinations()), $composer3, 0);
                                    i9 = index$iv;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer3.skipToGroupEnd();
                        }
                    }, $composer2, 54), $composer2, 3072, 4);
                    BackupRunController.ExportResult exportResultBackupTab$lambda$43 = BackupTab$lambda$43(exportReady$delegate);
                    final File pkg = exportResultBackupTab$lambda$43 != null ? exportResultBackupTab$lambda$43.getPackageFile() : null;
                    if (r.getLocalOnly() && pkg != null && pkg.exists()) {
                        boolean z6 = BackupTab$lambda$44(saveState$delegate) instanceof BackupRunController.SaveState.Saving;
                        $composer2.startReplaceGroup(-1150567029);
                        ComposerKt.sourceInformation($composer2, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                        boolean invalid$iv6 = $composer2.changedInstance(saveLauncher) | $composer2.changedInstance(pkg) | $composer2.changedInstance(context);
                        Object it$iv6 = $composer2.rememberedValue();
                        if (invalid$iv6 || it$iv6 == Composer.Companion.getEmpty()) {
                            Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda39
                                public final Object invoke() {
                                    return BackupAndRestoreScreenKt.BackupTab$lambda$66$lambda$62$lambda$61(saveLauncher, pkg, context);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv8);
                            it$iv6 = value$iv8;
                        }
                        Function0 function9 = (Function0) it$iv6;
                        $composer2.endReplaceGroup();
                        $composer2.startReplaceGroup(-1150564047);
                        ComposerKt.sourceInformation($composer2, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                        boolean invalid$iv7 = $composer2.changedInstance(context) | $composer2.changedInstance(pkg);
                        Object it$iv7 = $composer2.rememberedValue();
                        if (invalid$iv7 || it$iv7 == Composer.Companion.getEmpty()) {
                            Object value$iv9 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda40
                                public final Object invoke() {
                                    return BackupAndRestoreScreenKt.BackupTab$lambda$66$lambda$64$lambda$63(context, pkg);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv9);
                            it$iv7 = value$iv9;
                        }
                        $composer2.endReplaceGroup();
                        LocalExportActions(z6, function9, (Function0) it$iv7, $composer2, 0);
                        Pair<String, Boolean> pairSaveStateLine = saveStateLine(BackupTab$lambda$44(saveState$delegate), $composer2, 0);
                        if (pairSaveStateLine != null) {
                            String text = (String) pairSaveStateLine.component1();
                            boolean isError = ((Boolean) pairSaveStateLine.component2()).booleanValue();
                            TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall();
                            if (isError) {
                                $composer2.startReplaceGroup(1848653649);
                                ComposerKt.sourceInformation($composer2, "656@31507L11");
                                long j2 = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getError-0d7_KjU();
                                $composer2.endReplaceGroup();
                                j = j2;
                            } else {
                                $composer2.startReplaceGroup(1848655612);
                                ComposerKt.sourceInformation($composer2, "657@31568L11");
                                long j3 = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
                                $composer2.endReplaceGroup();
                                j = j3;
                            }
                            TextKt.Text--4IGK_g(text, PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null), j, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, bodySmall, $composer2, 48, 0, 65016);
                            Unit unit6 = Unit.INSTANCE;
                            Unit unit7 = Unit.INSTANCE;
                        }
                    }
                }
                $composer2.endReplaceGroup();
                Unit unit8 = Unit.INSTANCE;
                Unit unit9 = Unit.INSTANCE;
            }
            $composer2.endReplaceGroup();
            BackupHistorySection(BackupTab$lambda$41(historyRecords$delegate), function8, $composer2, ($dirty2 >> 3) & 112);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function7 = function8;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function0<Unit> function10 = function6;
            final Function1<? super String, Unit> function11 = function7;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda41
                public final Object invoke(Object obj, Object obj2) {
                    return BackupAndRestoreScreenKt.BackupTab$lambda$67(vm, function10, function11, passphrase, function2, confirm, function3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<BackupCategory> BackupTab$lambda$34(State<? extends Set<? extends BackupCategory>> state) {
        Object thisObj$iv = state.getValue();
        return (Set) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean BackupTab$lambda$35(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int BackupTab$lambda$36(State<Integer> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean BackupTab$lambda$37(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    private static final String BackupTab$lambda$38(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    private static final String BackupTab$lambda$39(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    private static final List<RcloneRemoteStore.Remote> BackupTab$lambda$40(State<? extends List<RcloneRemoteStore.Remote>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    private static final List<BackupHistory.Record> BackupTab$lambda$41(State<? extends List<BackupHistory.Record>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    private static final BackupRunController.RunResult BackupTab$lambda$42(State<BackupRunController.RunResult> state) {
        Object thisObj$iv = state.getValue();
        return (BackupRunController.RunResult) thisObj$iv;
    }

    private static final BackupRunController.ExportResult BackupTab$lambda$43(State<BackupRunController.ExportResult> state) {
        Object thisObj$iv = state.getValue();
        return (BackupRunController.ExportResult) thisObj$iv;
    }

    private static final BackupRunController.SaveState BackupTab$lambda$44(State<? extends BackupRunController.SaveState> state) {
        Object thisObj$iv = state.getValue();
        return (BackupRunController.SaveState) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupTab$lambda$46$lambda$45(BackupViewModel $vm, Uri uri) {
        if (uri != null) {
            $vm.saveExportTo(uri);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult BackupTab$lambda$51$lambda$50(final LifecycleOwner $lifecycleOwner, final BackupViewModel $vm, DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        final LifecycleObserver lifecycleObserver = new LifecycleEventObserver() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda31
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                BackupAndRestoreScreenKt.BackupTab$lambda$51$lambda$50$lambda$48($vm, lifecycleOwner, event);
            }
        };
        $lifecycleOwner.getLifecycle().addObserver(lifecycleObserver);
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$BackupTab$lambda$51$lambda$50$$inlined$onDispose$1
            public void dispose() {
                $lifecycleOwner.getLifecycle().removeObserver(lifecycleObserver);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BackupTab$lambda$51$lambda$50$lambda$48(BackupViewModel $vm, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_RESUME) {
            $vm.refreshDestinations();
            $vm.refreshHistory();
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$BackupTab$5, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BackupAndRestoreScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C00655 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ boolean $hasFileTree;
        final /* synthetic */ State<Integer> $maxFileSizeMB$delegate;
        final /* synthetic */ State<Boolean> $running$delegate;
        final /* synthetic */ State<Set<BackupCategory>> $selected$delegate;
        final /* synthetic */ BackupViewModel $vm;

        /* JADX WARN: Multi-variable type inference failed */
        C00655(boolean z, BackupViewModel backupViewModel, State<? extends Set<? extends BackupCategory>> state, State<Boolean> state2, State<Integer> state3) {
            this.$hasFileTree = z;
            this.$vm = backupViewModel;
            this.$selected$delegate = state;
            this.$running$delegate = state2;
            this.$maxFileSizeMB$delegate = state3;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) throws NoWhenBranchMatchedException {
            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
            ComposerKt.sourceInformation($composer, "C397@18725L27,394@18605L162:BackupAndRestoreScreen.kt#dyv0on");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1517813816, $changed, -1, "com.openminis.app.ui.settings.backup.BackupTab.<anonymous> (BackupAndRestoreScreen.kt:380)");
                }
                List cats = BackupCategory.Companion.getBackupable();
                $composer.startReplaceGroup(-1150984697);
                ComposerKt.sourceInformation($composer, "*383@18125L36,387@18329L30,382@18082L393");
                List $this$forEachIndexed$iv = cats;
                final BackupViewModel backupViewModel = this.$vm;
                boolean z = this.$hasFileTree;
                State<Set<BackupCategory>> state = this.$selected$delegate;
                State<Boolean> state2 = this.$running$delegate;
                int index$iv = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    int index$iv2 = index$iv + 1;
                    if (index$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final BackupCategory cat = (BackupCategory) item$iv;
                    int i = index$iv;
                    String strStringResource = StringResources_androidKt.stringResource(BackupAndRestoreScreenKt.categoryNameRes(cat), $composer, 0);
                    ImageVector imageVectorCategoryIcon = BackupAndRestoreScreenKt.categoryIcon(cat);
                    long jCategoryTint = BackupAndRestoreScreenKt.categoryTint(cat);
                    boolean zContains = BackupAndRestoreScreenKt.BackupTab$lambda$34(state).contains(cat);
                    $composer.startReplaceGroup(1848231594);
                    ComposerKt.sourceInformation($composer, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                    boolean invalid$iv = $composer.changedInstance(backupViewModel) | $composer.changed(cat);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$BackupTab$5$$ExternalSyntheticLambda0
                            public final Object invoke(Object obj) {
                                return BackupAndRestoreScreenKt.C00655.invoke$lambda$2$lambda$1$lambda$0(backupViewModel, cat, ((Boolean) obj).booleanValue());
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    Function1 function1 = (Function1) it$iv;
                    $composer.endReplaceGroup();
                    BackupAndRestoreScreenKt.m32CategorySwitchRowlVb_Clg(strStringResource, imageVectorCategoryIcon, jCategoryTint, zContains, function1, null, !BackupAndRestoreScreenKt.BackupTab$lambda$37(state2), i < CollectionsKt.getLastIndex(cats) || z, $composer, 0, 32);
                    index$iv = index$iv2;
                    state2 = state2;
                    state = state;
                    backupViewModel = backupViewModel;
                    z = z;
                }
                $composer.endReplaceGroup();
                if (this.$hasFileTree) {
                    int iBackupTab$lambda$36 = BackupAndRestoreScreenKt.BackupTab$lambda$36(this.$maxFileSizeMB$delegate);
                    boolean z2 = !BackupAndRestoreScreenKt.BackupTab$lambda$37(this.$running$delegate);
                    $composer.startReplaceGroup(-1150963288);
                    ComposerKt.sourceInformation($composer, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                    boolean invalid$iv2 = $composer.changedInstance(this.$vm);
                    final BackupViewModel backupViewModel2 = this.$vm;
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$BackupTab$5$$ExternalSyntheticLambda1
                            public final Object invoke(Object obj) {
                                return BackupAndRestoreScreenKt.C00655.invoke$lambda$4$lambda$3(backupViewModel2, ((Integer) obj).intValue());
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer.endReplaceGroup();
                    BackupAndRestoreScreenKt.MaxFileSizeRow(iBackupTab$lambda$36, z2, (Function1) it$iv2, $composer, 0);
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
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(BackupViewModel $vm, BackupCategory $cat, boolean it) {
            $vm.toggleCategory($cat, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3(BackupViewModel $vm, int it) {
            $vm.setMaxFileSizeMB(it);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$BackupTab$6, reason: invalid class name */
    /* JADX INFO: compiled from: BackupAndRestoreScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass6 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ String $confirm;
        final /* synthetic */ State<Boolean> $encrypt$delegate;
        final /* synthetic */ Function1<String, Unit> $onConfirmChange;
        final /* synthetic */ Function1<String, Unit> $onPassphraseChange;
        final /* synthetic */ String $passphrase;
        final /* synthetic */ State<Boolean> $running$delegate;
        final /* synthetic */ BackupViewModel $vm;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass6(BackupViewModel backupViewModel, State<Boolean> state, State<Boolean> state2, String str, Function1<? super String, Unit> function1, String str2, Function1<? super String, Unit> function2) {
            this.$vm = backupViewModel;
            this.$encrypt$delegate = state;
            this.$running$delegate = state2;
            this.$passphrase = str;
            this.$onPassphraseChange = function1;
            this.$confirm = str2;
            this.$onConfirmChange = function2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
            Function0 factory$iv$iv$iv;
            Object obj;
            int i;
            VisualTransformation passwordVisualTransformation;
            VisualTransformation passwordVisualTransformation2;
            Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
            ComposerKt.sourceInformation($composer, "C422@19791L46,426@19996L21,421@19752L343,434@20392L34,435@20439L3431:BackupAndRestoreScreen.kt#dyv0on");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1267063759, $changed, -1, "com.openminis.app.ui.settings.backup.BackupTab.<anonymous> (BackupAndRestoreScreen.kt:421)");
                }
                String strStringResource = StringResources_androidKt.stringResource(R.string.backup_encrypt_backup, $composer, 0);
                ImageVector lock = LockKt.getLock(Icons.Outlined.INSTANCE);
                long j = OmegaTokens.INSTANCE.getOk-0d7_KjU();
                boolean zBackupTab$lambda$35 = BackupAndRestoreScreenKt.BackupTab$lambda$35(this.$encrypt$delegate);
                $composer.startReplaceGroup(-1150922622);
                ComposerKt.sourceInformation($composer, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(this.$vm);
                final BackupViewModel backupViewModel = this.$vm;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$BackupTab$6$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj2) {
                            return BackupAndRestoreScreenKt.AnonymousClass6.invoke$lambda$1$lambda$0(backupViewModel, ((Boolean) obj2).booleanValue());
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                BackupAndRestoreScreenKt.m32CategorySwitchRowlVb_Clg(strStringResource, lock, j, zBackupTab$lambda$35, (Function1) it$iv, null, !BackupAndRestoreScreenKt.BackupTab$lambda$37(this.$running$delegate), BackupAndRestoreScreenKt.BackupTab$lambda$35(this.$encrypt$delegate), $composer, 0, 32);
                if (BackupAndRestoreScreenKt.BackupTab$lambda$35(this.$encrypt$delegate)) {
                    $composer.startReplaceGroup(-1150909937);
                    ComposerKt.sourceInformation($composer, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                    Object it$iv2 = $composer.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv2 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    MutableState revealPassphrase$delegate = (MutableState) it$iv2;
                    $composer.endReplaceGroup();
                    Modifier modifier$iv$iv = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16));
                    String str = this.$passphrase;
                    Function1<String, Unit> function1 = this.$onPassphraseChange;
                    String str2 = this.$confirm;
                    Function1<String, Unit> function2 = this.$onConfirmChange;
                    State<Boolean> state = this.$running$delegate;
                    ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                    int $changed$iv$iv = (6 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
                    Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        factory$iv$iv$iv = factory$iv$iv$iv2;
                        $composer.createNode(factory$iv$iv$iv);
                    } else {
                        factory$iv$iv$iv = factory$iv$iv$iv2;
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
                    int i2 = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                    int i3 = ((6 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, 1462850736, "C458@21845L718,436@20489L2149,475@22655L29,476@22701L745:BackupAndRestoreScreen.kt#dyv0on");
                    boolean z = !BackupAndRestoreScreenKt.BackupTab$lambda$37(state);
                    KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, KeyboardType.Companion.getPassword-PjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                    if (invoke$lambda$3(revealPassphrase$delegate)) {
                        passwordVisualTransformation = VisualTransformation.Companion.getNone();
                        obj = null;
                        i = 1;
                    } else {
                        obj = null;
                        i = 1;
                        passwordVisualTransformation = new PasswordVisualTransformation((char) 0, 1, (DefaultConstructorMarker) null);
                    }
                    OutlinedTextFieldKt.OutlinedTextField(str, function1, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, i, obj), z, false, (TextStyle) null, ComposableSingletons$BackupAndRestoreScreenKt.INSTANCE.m83getLambda3$app_githubDebug(), (Function2) null, (Function2) null, ComposableLambdaKt.rememberComposableLambda(196235577, true, new BackupAndRestoreScreenKt$BackupTab$6$2$1(revealPassphrase$delegate, state), $composer, 54), (Function2) null, (Function2) null, (Function2) null, false, passwordVisualTransformation, keyboardOptions, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 806879616, 12779520, 0, 8207792);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer, 6);
                    boolean z2 = !BackupAndRestoreScreenKt.BackupTab$lambda$37(state);
                    KeyboardOptions keyboardOptions2 = new KeyboardOptions(0, (Boolean) null, KeyboardType.Companion.getPassword-PjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                    if (invoke$lambda$3(revealPassphrase$delegate)) {
                        passwordVisualTransformation2 = VisualTransformation.Companion.getNone();
                    } else {
                        passwordVisualTransformation2 = new PasswordVisualTransformation((char) 0, 1, (DefaultConstructorMarker) null);
                    }
                    String str3 = str2;
                    OutlinedTextFieldKt.OutlinedTextField(str2, function2, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), z2, false, (TextStyle) null, ComposableSingletons$BackupAndRestoreScreenKt.INSTANCE.m84getLambda4$app_githubDebug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (str3.length() > 0) && !Intrinsics.areEqual(str2, str), passwordVisualTransformation2, keyboardOptions2, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1573248, 12779520, 0, 8200112);
                    $composer.startReplaceGroup(1848396245);
                    ComposerKt.sourceInformation($composer, "493@23566L51,494@23665L11,495@23730L10,492@23536L302");
                    if ((str3.length() > 0) && !Intrinsics.areEqual(str2, str)) {
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.backup_passphrase_mismatch, $composer, 0), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(4), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 48, 0, 65528);
                    }
                    $composer.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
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
        public static final Unit invoke$lambda$1$lambda$0(BackupViewModel $vm, boolean it) {
            $vm.setEncrypt(it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invoke$lambda$3(MutableState<Boolean> mutableState) {
            State $this$getValue$iv = (State) mutableState;
            return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$4(MutableState<Boolean> mutableState, boolean z) {
            Object value$iv = Boolean.valueOf(z);
            mutableState.setValue(value$iv);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupTab$lambda$60$lambda$56$lambda$55(BackupViewModel $vm, String $passphrase, State $running$delegate, State $encrypt$delegate) {
        if (BackupTab$lambda$37($running$delegate)) {
            $vm.stopExport();
        } else {
            $vm.startExport(BackupTab$lambda$35($encrypt$delegate) ? $passphrase : null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupTab$lambda$66$lambda$62$lambda$61(ManagedActivityResultLauncher $saveLauncher, File $pkg, Context $context) {
        SafePickerLaunchKt.safeLaunchPicker$default((ActivityResultLauncher) $saveLauncher, $pkg.getName(), $context, "Backup", 0, 8, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupTab$lambda$66$lambda$64$lambda$63(Context $context, File $pkg) {
        shareBackupPackage($context, $pkg);
        return Unit.INSTANCE;
    }

    private static final void DeviceNameSection(final boolean enabled, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-39318834);
        ComposerKt.sourceInformation($composer2, "C(DeviceNameSection)685@32567L7,686@32595L50,687@32663L73,689@32775L43,690@32837L61,691@32906L2457,688@32741L2622:BackupAndRestoreScreen.kt#dyv0on");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(enabled) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-39318834, $dirty2, -1, "com.openminis.app.ui.settings.backup.DeviceNameSection (BackupAndRestoreScreen.kt:684)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            $composer2.startReplaceGroup(1755407985);
            ComposerKt.sourceInformation($composer2, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = DeviceIdentity.INSTANCE.automaticName(context);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            String automatic = (String) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1755410184);
            ComposerKt.sourceInformation($composer2, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                String strCustomName = DeviceIdentity.INSTANCE.customName(context);
                if (strCustomName == null) {
                    strCustomName = "";
                }
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(strCustomName, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState draft$delegate = (MutableState) it$iv2;
            $composer2.endReplaceGroup();
            SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.backup_device_name, $composer2, 0), StringResources_androidKt.stringResource(R.string.backup_device_name_footer, new Object[]{automatic}, $composer2, 0), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(906884074, true, new C00661(context, enabled, draft$delegate, automatic), $composer2, 54), $composer2, 3072, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda32
                public final Object invoke(Object obj, Object obj2) {
                    return BackupAndRestoreScreenKt.DeviceNameSection$lambda$72(enabled, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DeviceNameSection$lambda$70(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeviceNameSection$lambda$71(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$DeviceNameSection$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BackupAndRestoreScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C00661 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ String $automatic;
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<String> $draft$delegate;
        final /* synthetic */ boolean $enabled;

        C00661(Context context, boolean z, MutableState<String> mutableState, String str) {
            this.$context = context;
            this.$enabled = z;
            this.$draft$delegate = mutableState;
            this.$automatic = str;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
            Function0 factory$iv$iv$iv;
            Function0 factory$iv$iv$iv2;
            Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
            ComposerKt.sourceInformation($composer, "C692@32916L2441:BackupAndRestoreScreen.kt#dyv0on");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(906884074, $changed, -1, "com.openminis.app.ui.settings.backup.DeviceNameSection.<anonymous> (BackupAndRestoreScreen.kt:692)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(56), 0.0f, 2, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(12));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            final Context context = this.$context;
            boolean z = this.$enabled;
            final MutableState<String> mutableState = this.$draft$delegate;
            final String str = this.$automatic;
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv3;
                $composer.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv3;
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
            RowScope $this$invoke_u24lambda_u243 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -1780964313, "C699@33172L439,710@33624L29,711@33696L10,720@34137L11,721@34245L11,714@33841L159,728@34642L690,712@33762L1585:BackupAndRestoreScreen.kt#dyv0on");
            Modifier modifier$iv2 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30)), OmegaTokens.INSTANCE.getAccent-0d7_KjU(), RoundedCornerShapeKt.getCircleShape());
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv2 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv4;
                $composer.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv4;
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
            int i4 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1877087067, "C703@33371L226:BackupAndRestoreScreen.kt#dyv0on");
            IconKt.Icon-ww6aTOc(PhoneAndroidKt.getPhoneAndroid(Icons.Outlined.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17)), Color.Companion.getWhite-0d7_KjU(), $composer, 3504, 0);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer, 6);
            final TextStyle textStyle = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyLarge();
            String strDeviceNameSection$lambda$70 = BackupAndRestoreScreenKt.DeviceNameSection$lambda$70(mutableState);
            TextStyle textStyle2 = TextStyle.copy-p1EtxEg$default(textStyle, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (Object) null);
            Brush solidColor = new SolidColor(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU(), (DefaultConstructorMarker) null);
            KeyboardOptions keyboardOptions = new KeyboardOptions(KeyboardCapitalization.Companion.getWords-IUNYP9k(), false, 0, ImeAction.Companion.getDone-eUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 116, (DefaultConstructorMarker) null);
            Modifier modifierWeight$default = RowScope.weight$default($this$invoke_u24lambda_u243, Modifier.Companion, 1.0f, false, 2, (Object) null);
            $composer.startReplaceGroup(1882231580);
            ComposerKt.sourceInformation($composer, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(context);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$DeviceNameSection$1$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return BackupAndRestoreScreenKt.C00661.invoke$lambda$3$lambda$2$lambda$1(context, mutableState, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            BasicTextFieldKt.BasicTextField(strDeviceNameSection$lambda$70, (Function1) it$iv, modifierWeight$default, z, false, textStyle2, keyboardOptions, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, solidColor, ComposableLambdaKt.rememberComposableLambda(2017412427, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$DeviceNameSection$1$1$3
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((Function2<? super Composer, ? super Integer, Unit>) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Code duplicated, block: B:35:0x015b  */
                /* JADX WARN: Code duplicated, block: B:36:0x015d  */
                /* JADX WARN: Code duplicated, block: B:38:0x0160  */
                /* JADX WARN: Code duplicated, block: B:39:0x01b3  */
                /* JADX WARN: Code duplicated, block: B:42:0x01ea  */
                /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
                public final void invoke(Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer2, int $changed2) {
                    Function0 factory$iv$iv$iv5;
                    boolean z2;
                    Composer $composer3;
                    Intrinsics.checkNotNullParameter(function2, "inner");
                    ComposerKt.sourceInformation($composer2, "C729@34673L641:BackupAndRestoreScreen.kt#dyv0on");
                    int $dirty = $changed2;
                    if (($changed2 & 6) == 0) {
                        $dirty |= $composer2.changedInstance(function2) ? 4 : 2;
                    }
                    if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(2017412427, $dirty, -1, "com.openminis.app.ui.settings.backup.DeviceNameSection.<anonymous>.<anonymous>.<anonymous> (BackupAndRestoreScreen.kt:729)");
                        }
                        String str2 = str;
                        TextStyle textStyle3 = textStyle;
                        MutableState<String> mutableState2 = mutableState;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Modifier modifier$iv3 = Modifier.Companion;
                        Alignment contentAlignment$iv2 = Alignment.Companion.getTopStart();
                        MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                        int $changed$iv$iv3 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                        Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(factory$iv$iv$iv6);
                        } else {
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                            factory$iv$iv$iv5 = factory$iv$iv$iv6;
                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                            int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                            int i6 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1311002666, "C741@35285L7:BackupAndRestoreScreen.kt#dyv0on");
                            $composer2.startReplaceGroup(1758824877);
                            ComposerKt.sourceInformation($composer2, "736@35063L11,733@34909L325");
                            if (BackupAndRestoreScreenKt.DeviceNameSection$lambda$70(mutableState2).length() == 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                $composer3 = $composer2;
                                TextKt.Text--4IGK_g(str2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, textStyle3, $composer3, 6, 3120, 55290);
                            } else {
                                $composer3 = $composer2;
                            }
                            $composer3.endReplaceGroup();
                            function2.invoke($composer3, Integer.valueOf($dirty & 14));
                            ComposerKt.sourceInformationMarkerEnd($composer3);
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
                        factory$iv$iv$iv5 = factory$iv$iv$iv6;
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                        int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                        int i8 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1311002666, "C741@35285L7:BackupAndRestoreScreen.kt#dyv0on");
                        $composer2.startReplaceGroup(1758824877);
                        ComposerKt.sourceInformation($composer2, "736@35063L11,733@34909L325");
                        if (BackupAndRestoreScreenKt.DeviceNameSection$lambda$70(mutableState2).length() == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            $composer3 = $composer2;
                            TextKt.Text--4IGK_g(str2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, textStyle3, $composer3, 6, 3120, 55290);
                        } else {
                            $composer3 = $composer2;
                        }
                        $composer3.endReplaceGroup();
                        function2.invoke($composer3, Integer.valueOf($dirty & 14));
                        ComposerKt.sourceInformationMarkerEnd($composer3);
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
            }, $composer, 54), $composer, 102236160, 196608, 16016);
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
        public static final Unit invoke$lambda$3$lambda$2$lambda$1(Context $context, MutableState $draft$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            BackupAndRestoreScreenKt.DeviceNameSection$lambda$71($draft$delegate, StringsKt.take(it, 48));
            DeviceIdentity.INSTANCE.setCustomName($context, BackupAndRestoreScreenKt.DeviceNameSection$lambda$70($draft$delegate));
            return Unit.INSTANCE;
        }
    }

    private static final void BackupHistorySection(final List<BackupHistory.Record> list, final Function1<? super String, Unit> function1, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1279367214);
        ComposerKt.sourceInformation($composer2, "C(BackupHistorySection)P(1)770@36353L34,773@36507L39,774@36565L46,775@36619L745,772@36473L891:BackupAndRestoreScreen.kt#dyv0on");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1279367214, $dirty2, -1, "com.openminis.app.ui.settings.backup.BackupHistorySection (BackupAndRestoreScreen.kt:762)");
            }
            if (list.isEmpty()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda11
                        public final Object invoke(Object obj, Object obj2) {
                            return BackupAndRestoreScreenKt.BackupHistorySection$lambda$73(list, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer2.startReplaceGroup(929226874);
            ComposerKt.sourceInformation($composer2, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState expanded$delegate = (MutableState) it$iv;
            $composer2.endReplaceGroup();
            SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.backup_history, $composer2, 0), StringResources_androidKt.stringResource(R.string.backup_history_footer, $composer2, 0), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-510091794, true, new AnonymousClass2(BackupHistorySection$lambda$75(expanded$delegate) ? list : CollectionsKt.take(list, HISTORY_COLLAPSED_COUNT), list, function1, expanded$delegate), $composer2, 54), $composer2, 3072, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda22
                public final Object invoke(Object obj, Object obj2) {
                    return BackupAndRestoreScreenKt.BackupHistorySection$lambda$77(list, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean BackupHistorySection$lambda$75(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BackupHistorySection$lambda$76(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$BackupHistorySection$2, reason: invalid class name */
    /* JADX INFO: compiled from: BackupAndRestoreScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $expanded$delegate;
        final /* synthetic */ Function1<String, Unit> $onOpen;
        final /* synthetic */ List<BackupHistory.Record> $records;
        final /* synthetic */ List<BackupHistory.Record> $shown;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(List<BackupHistory.Record> list, List<BackupHistory.Record> list2, Function1<? super String, Unit> function1, MutableState<Boolean> mutableState) {
            this.$shown = list;
            this.$records = list2;
            this.$onOpen = function1;
            this.$expanded$delegate = mutableState;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) throws NoWhenBranchMatchedException {
            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:30:0x00ab  */
        /* JADX WARN: Code duplicated, block: B:34:0x00b7 A[ADDED_TO_REGION] */
        public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
            List<BackupHistory.Record> list;
            boolean z;
            boolean invalid$iv;
            Object value$iv;
            Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
            ComposerKt.sourceInformation($composer, "C787@37096L121,792@37277L19,784@36945L403:BackupAndRestoreScreen.kt#dyv0on");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-510091794, $changed, -1, "com.openminis.app.ui.settings.backup.BackupHistorySection.<anonymous> (BackupAndRestoreScreen.kt:776)");
                }
                $composer.startReplaceGroup(-1186614646);
                ComposerKt.sourceInformation($composer, "*780@36837L16,777@36672L196");
                Iterable $this$forEachIndexed$iv = this.$shown;
                List<BackupHistory.Record> list2 = this.$shown;
                List<BackupHistory.Record> list3 = this.$records;
                final Function1<String, Unit> function1 = this.$onOpen;
                MutableState<Boolean> mutableState = this.$expanded$delegate;
                int i = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    int index$iv = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final BackupHistory.Record r = (BackupHistory.Record) item$iv;
                    Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                    if (i >= CollectionsKt.getLastIndex(list2)) {
                        if (BackupAndRestoreScreenKt.BackupHistorySection$lambda$75(mutableState)) {
                            list = list3;
                        } else {
                            list = list3;
                            if (list3.size() > list2.size()) {
                            }
                            $composer.startReplaceGroup(-1743752602);
                            ComposerKt.sourceInformation($composer, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                            invalid$iv = $composer.changed(function1) | $composer.changedInstance(r);
                            List<BackupHistory.Record> list4 = list2;
                            value$iv = $composer.rememberedValue();
                            if (!invalid$iv || value$iv == Composer.Companion.getEmpty()) {
                                value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$BackupHistorySection$2$$ExternalSyntheticLambda0
                                    public final Object invoke() {
                                        return BackupAndRestoreScreenKt.AnonymousClass2.invoke$lambda$2$lambda$1$lambda$0(function1, r);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                            }
                            $composer.endReplaceGroup();
                            BackupAndRestoreScreenKt.BackupHistoryRow(r, z, (Function0) value$iv, $composer, 0);
                            i = index$iv;
                            $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                            list3 = list;
                            list2 = list4;
                        }
                        z = false;
                        $composer.startReplaceGroup(-1743752602);
                        ComposerKt.sourceInformation($composer, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                        invalid$iv = $composer.changed(function1) | $composer.changedInstance(r);
                        List<BackupHistory.Record> list5 = list2;
                        value$iv = $composer.rememberedValue();
                        if (!invalid$iv) {
                        }
                        value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$BackupHistorySection$2$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return BackupAndRestoreScreenKt.AnonymousClass2.invoke$lambda$2$lambda$1$lambda$0(function1, r);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        $composer.endReplaceGroup();
                        BackupAndRestoreScreenKt.BackupHistoryRow(r, z, (Function0) value$iv, $composer, 0);
                        i = index$iv;
                        $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                        list3 = list;
                        list2 = list5;
                    } else {
                        list = list3;
                    }
                    z = true;
                    $composer.startReplaceGroup(-1743752602);
                    ComposerKt.sourceInformation($composer, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                    invalid$iv = $composer.changed(function1) | $composer.changedInstance(r);
                    List<BackupHistory.Record> list6 = list2;
                    value$iv = $composer.rememberedValue();
                    if (!invalid$iv) {
                    }
                    value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$BackupHistorySection$2$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return BackupAndRestoreScreenKt.AnonymousClass2.invoke$lambda$2$lambda$1$lambda$0(function1, r);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    $composer.endReplaceGroup();
                    BackupAndRestoreScreenKt.BackupHistoryRow(r, z, (Function0) value$iv, $composer, 0);
                    i = index$iv;
                    $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                    list3 = list;
                    list2 = list6;
                }
                $composer.endReplaceGroup();
                if (!BackupAndRestoreScreenKt.BackupHistorySection$lambda$75(this.$expanded$delegate) && this.$records.size() > this.$shown.size()) {
                    ImageVector history = HistoryKt.getHistory(Icons.Outlined.INSTANCE);
                    long j = OmegaTokens.INSTANCE.getInk2-0d7_KjU();
                    String strStringResource = StringResources_androidKt.stringResource(R.string.backup_history_show_all, new Object[]{Integer.valueOf(this.$records.size())}, $composer, 0);
                    $composer.startReplaceGroup(-1186594326);
                    ComposerKt.sourceInformation($composer, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                    final MutableState<Boolean> mutableState2 = this.$expanded$delegate;
                    Object it$iv = $composer.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$BackupHistorySection$2$$ExternalSyntheticLambda1
                            public final Object invoke() {
                                return BackupAndRestoreScreenKt.AnonymousClass2.invoke$lambda$4$lambda$3(mutableState2);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv = value$iv2;
                    }
                    $composer.endReplaceGroup();
                    BackupAndRestoreScreenKt.m34RestoreSourceRowY2L_72g(history, j, strStringResource, true, (Function0) it$iv, false, null, null, $composer, 224256, 192);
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
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 $onOpen, BackupHistory.Record $r) {
            $onOpen.invoke($r.getId());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3(MutableState $expanded$delegate) {
            BackupAndRestoreScreenKt.BackupHistorySection$lambda$76($expanded$delegate, true);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:102:0x0745  */
    /* JADX WARN: Code duplicated, block: B:105:0x07a9  */
    /* JADX WARN: Code duplicated, block: B:57:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:60:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:61:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:72:0x0405  */
    /* JADX WARN: Code duplicated, block: B:75:0x0411  */
    /* JADX WARN: Code duplicated, block: B:76:0x0417  */
    /* JADX WARN: Code duplicated, block: B:87:0x0586  */
    /* JADX WARN: Code duplicated, block: B:90:0x0592  */
    /* JADX WARN: Code duplicated, block: B:91:0x0598  */
    public static final void BackupHistoryRow(final BackupHistory.Record record, final boolean showDivider, final Function0<Unit> function0, Composer $composer, final int $changed) throws NoWhenBranchMatchedException {
        Pair pair;
        MeasurePolicy measurePolicy$iv;
        int compositeKeyHash$iv$iv;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        Composer $composer2;
        int compositeKeyHash$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Function0 factory$iv$iv$iv4;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        int compositeKeyHash$iv$iv3;
        Function0 factory$iv$iv$iv5;
        Function0 factory$iv$iv$iv6;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        Composer $composer3 = $composer.startRestartGroup(-1919969735);
        ComposerKt.sourceInformation($composer3, "C(BackupHistoryRow)P(1,2)811@37969L1937:BackupAndRestoreScreen.kt#dyv0on");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(record) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(showDivider) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1919969735, $dirty2, -1, "com.openminis.app.ui.settings.backup.BackupHistoryRow (BackupAndRestoreScreen.kt:804)");
            }
            switch (WhenMappings.$EnumSwitchMapping$0[record.getStatus().ordinal()]) {
                case 1:
                    pair = TuplesKt.to(SyncKt.getSync(Icons.Outlined.INSTANCE), Color.box-impl(OmegaTokens.INSTANCE.getInk2-0d7_KjU()));
                    break;
                case 2:
                    pair = TuplesKt.to(CheckCircleKt.getCheckCircle(Icons.Outlined.INSTANCE), Color.box-impl(OmegaTokens.INSTANCE.getOk-0d7_KjU()));
                    break;
                case 3:
                    pair = TuplesKt.to(WarningKt.getWarning(Icons.Outlined.INSTANCE), Color.box-impl(OmegaTokens.INSTANCE.getWarn-0d7_KjU()));
                    break;
                case BackupViewModel.OPEN_STAGE_COUNT /* 4 */:
                    pair = TuplesKt.to(ErrorOutlineKt.getErrorOutline(Icons.Outlined.INSTANCE), Color.box-impl(OmegaTokens.INSTANCE.getBad-0d7_KjU()));
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            ImageVector icon = (ImageVector) pair.component1();
            long tint = ((Color) pair.component2()).unbox-impl();
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv7);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                measurePolicy$iv = measurePolicy$iv2;
            } else {
                measurePolicy$iv = measurePolicy$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i2 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1483728669, "C812@37986L1693:BackupAndRestoreScreen.kt#dyv0on");
                Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(56), 0.0f, 2, (Object) null), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(HISTORY_COLLAPSED_COUNT));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv2 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv2 = factory$iv$iv$iv;
                    $composer3.createNode(factory$iv$iv$iv2);
                } else {
                    factory$iv$iv$iv2 = factory$iv$iv$iv;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
                $composer2 = $composer3;
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i4 = ((384 >> 6) & 112) | 6;
                RowScope $this$BackupHistoryRow_u24lambda_u2481_u24lambda_u2480 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1418098867, "C820@38288L273,826@38574L29,827@38616L605,844@39388L28,848@39577L11,845@39429L240:BackupAndRestoreScreen.kt#dyv0on");
                Modifier modifier$iv3 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30)), tint, RoundedCornerShapeKt.getCircleShape());
                Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv3 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv4 = factory$iv$iv$iv3;
                    $composer3.createNode(factory$iv$iv$iv4);
                } else {
                    factory$iv$iv$iv4 = factory$iv$iv$iv3;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv3);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i6 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1520639585, "C824@38457L90:BackupAndRestoreScreen.kt#dyv0on");
                IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17)), Color.Companion.getWhite-0d7_KjU(), $composer3, 3504, 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
                Modifier modifier$iv4 = RowScope.weight$default($this$BackupHistoryRow_u24lambda_u2481_u24lambda_u2480, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv4 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
                factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv6 = factory$iv$iv$iv5;
                    $composer3.createNode(factory$iv$iv$iv6);
                } else {
                    factory$iv$iv$iv6 = factory$iv$iv$iv5;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv4);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                int i8 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1520422120, "C830@38765L10,828@38662L230,835@38935L29,836@39008L10,837@39072L11,834@38909L298:BackupAndRestoreScreen.kt#dyv0on");
                TextKt.Text--4IGK_g(formatTimestamp(record.getStartedAt()), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, 0, 3120, 55294);
                TextKt.Text--4IGK_g(backupHistorySubtitle(record, $composer3, $dirty2 & 14), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 3120, 55290);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer3, 6);
                IconKt.Icon-ww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), $composer3, 432, 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-1060463680);
                ComposerKt.sourceInformation($composer3, "855@39848L11,853@39719L171");
                if (showDivider) {
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(56), 0.0f, 0.0f, 0.0f, 14, (Object) null), Dp.constructor-impl((float) 0.5d)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), (Shape) null, 2, (Object) null), $composer3, 0);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i9 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
            int i10 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1483728669, "C812@37986L1693:BackupAndRestoreScreen.kt#dyv0on");
            Modifier modifier$iv5 = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(56), 0.0f, 2, (Object) null), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(HISTORY_COLLAPSED_COUNT));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv5 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv;
                $composer3.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
            $composer2 = $composer3;
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv5);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
            int i11 = ($changed$iv$iv$iv5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i12 = ((384 >> 6) & 112) | 6;
            RowScope $this$BackupHistoryRow_u24lambda_u2481_u24lambda_u2481 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1418098867, "C820@38288L273,826@38574L29,827@38616L605,844@39388L28,848@39577L11,845@39429L240:BackupAndRestoreScreen.kt#dyv0on");
            Modifier modifier$iv6 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30)), tint, RoundedCornerShapeKt.getCircleShape());
            Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv6 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer3, modifier$iv6);
            factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv4 = factory$iv$iv$iv3;
                $composer3.createNode(factory$iv$iv$iv4);
            } else {
                factory$iv$iv$iv4 = factory$iv$iv$iv3;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv6);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
            int i13 = ($changed$iv$iv$iv6 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            int i14 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1520639585, "C824@38457L90:BackupAndRestoreScreen.kt#dyv0on");
            IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17)), Color.Companion.getWhite-0d7_KjU(), $composer3, 3504, 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
            Modifier modifier$iv7 = RowScope.weight$default($this$BackupHistoryRow_u24lambda_u2481_u24lambda_u2481, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv8 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv7 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer3, modifier$iv7);
            factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv6 = factory$iv$iv$iv5;
                $composer3.createNode(factory$iv$iv$iv6);
            } else {
                factory$iv$iv$iv6 = factory$iv$iv$iv5;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv7);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
            int i15 = ($changed$iv$iv$iv7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
            int i16 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1520422120, "C830@38765L10,828@38662L230,835@38935L29,836@39008L10,837@39072L11,834@38909L298:BackupAndRestoreScreen.kt#dyv0on");
            TextKt.Text--4IGK_g(formatTimestamp(record.getStartedAt()), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, 0, 3120, 55294);
            TextKt.Text--4IGK_g(backupHistorySubtitle(record, $composer3, $dirty2 & 14), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 3120, 55290);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer3, 6);
            IconKt.Icon-ww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), $composer3, 432, 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(-1060463680);
            ComposerKt.sourceInformation($composer3, "855@39848L11,853@39719L171");
            if (showDivider) {
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(56), 0.0f, 0.0f, 0.0f, 14, (Object) null), Dp.constructor-impl((float) 0.5d)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), (Shape) null, 2, (Object) null), $composer3, 0);
            }
            $composer3.endReplaceGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda27
                public final Object invoke(Object obj, Object obj2) {
                    return BackupAndRestoreScreenKt.BackupHistoryRow$lambda$82(record, showDivider, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String backupHistorySubtitle(BackupHistory.Record record, Composer $composer, int $changed) {
        int count$iv;
        String errorMessage;
        $composer.startReplaceGroup(-284156908);
        ComposerKt.sourceInformation($composer, "C(backupHistorySubtitle)884@41047L60:BackupAndRestoreScreen.kt#dyv0on");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-284156908, $changed, -1, "com.openminis.app.ui.settings.backup.backupHistorySubtitle (BackupAndRestoreScreen.kt:863)");
        }
        $composer.startReplaceGroup(-708411634);
        ComposerKt.sourceInformation($composer, "868@40343L47");
        if (record.getStatus() == BackupHistory.Status.RUNNING) {
            BackupHistory.LogEntry logEntry = (BackupHistory.LogEntry) CollectionsKt.lastOrNull(record.getLog());
            String message = logEntry != null ? logEntry.getMessage() : null;
            if (message == null) {
                message = StringResources_androidKt.stringResource(R.string.backup_history_running, $composer, 0);
            }
            $composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return message;
        }
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(-708405786);
        ComposerKt.sourceInformation($composer, "");
        if (record.getStatus() == BackupHistory.Status.FAILED) {
            String errorMessage2 = record.getErrorMessage();
            if (Intrinsics.areEqual(errorMessage2, "interrupted")) {
                $composer.startReplaceGroup(-708401064);
                ComposerKt.sourceInformation($composer, "873@40561L51");
                errorMessage = StringResources_androidKt.stringResource(R.string.backup_history_interrupted, $composer, 0);
                $composer.endReplaceGroup();
            } else if (Intrinsics.areEqual(errorMessage2, BackupViewModel.STOPPED_MARKER)) {
                $composer.startReplaceGroup(-708397420);
                ComposerKt.sourceInformation($composer, "875@40675L47");
                errorMessage = StringResources_androidKt.stringResource(R.string.backup_history_stopped, $composer, 0);
                $composer.endReplaceGroup();
            } else if (errorMessage2 == null) {
                $composer.startReplaceGroup(-708395240);
                ComposerKt.sourceInformation($composer, "876@40743L51");
                errorMessage = StringResources_androidKt.stringResource(R.string.backup_history_interrupted, $composer, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-708392751);
                $composer.endReplaceGroup();
                errorMessage = record.getErrorMessage();
            }
            $composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return errorMessage;
        }
        $composer.endReplaceGroup();
        Iterable $this$count$iv = record.getDestinations();
        if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
            count$iv = 0;
        } else {
            count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                BackupHistory.DestinationOutcome it = (BackupHistory.DestinationOutcome) element$iv;
                if (it.getSucceeded() && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int ok = count$iv;
        int total = record.getDestinations().size();
        String size = humanBytes(record.getTotalBytes());
        String str = total == 0 ? size : size + " · " + StringResources_androidKt.stringResource(R.string.backup_history_delivered, new Object[]{Integer.valueOf(ok), Integer.valueOf(total)}, $composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return str;
    }

    public static final String formatTimestamp(long millis) {
        String str = DateFormat.getDateTimeInstance(2, 3).format(new Date(millis));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MaxFileSizeRow(int current, final boolean enabled, final Function1<? super Integer, Unit> function1, Composer $composer, final int $changed) {
        String label;
        Function0 factory$iv$iv$iv;
        Modifier modifier;
        Function0 factory$iv$iv$iv2;
        Composer $composer2;
        Function0 factory$iv$iv$iv3;
        Function0 factory$iv$iv$iv4;
        Function0 factory$iv$iv$iv5;
        final int i;
        Composer $composer3 = $composer.startRestartGroup(-74099891);
        ComposerKt.sourceInformation($composer3, "C(MaxFileSizeRow)901@41605L34,910@42067L49,911@42131L46,912@42192L46,913@42253L46,914@42315L47,915@42378L47,916@42442L48,917@42507L48,918@42587L50,920@42649L3152:BackupAndRestoreScreen.kt#dyv0on");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(current) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(enabled) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 256 : 128;
        }
        if (($dirty & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            i = current;
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-74099891, $dirty, -1, "com.openminis.app.ui.settings.backup.MaxFileSizeRow (BackupAndRestoreScreen.kt:900)");
            }
            $composer3.startReplaceGroup(-1730214368);
            ComposerKt.sourceInformation($composer3, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final MutableState expanded$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            switch (current) {
                case MAX_FILE_NO_FILES /* -1 */:
                    $composer3.startReplaceGroup(-1730211249);
                    ComposerKt.sourceInformation($composer3, "903@41702L49");
                    String strStringResource = StringResources_androidKt.stringResource(R.string.backup_max_file_no_files, $composer3, 0);
                    $composer3.endReplaceGroup();
                    label = strStringResource;
                    break;
                case 0:
                    $composer3.startReplaceGroup(-1730208688);
                    ComposerKt.sourceInformation($composer3, "904@41782L50");
                    String strStringResource2 = StringResources_androidKt.stringResource(R.string.backup_max_file_unlimited, $composer3, 0);
                    $composer3.endReplaceGroup();
                    label = strStringResource2;
                    break;
                default:
                    $composer3.startReplaceGroup(-1730206542);
                    ComposerKt.sourceInformation($composer3, "905@41849L52");
                    String strStringResource3 = StringResources_androidKt.stringResource(R.string.backup_max_file_mb, new Object[]{Integer.valueOf(current)}, $composer3, 0);
                    $composer3.endReplaceGroup();
                    label = strStringResource3;
                    break;
            }
            List options = CollectionsKt.listOf(new Pair[]{TuplesKt.to(-1, StringResources_androidKt.stringResource(R.string.backup_max_file_no_files, $composer3, 0)), TuplesKt.to(1, StringResources_androidKt.stringResource(R.string.backup_max_file_mb, new Object[]{1}, $composer3, 0)), TuplesKt.to(2, StringResources_androidKt.stringResource(R.string.backup_max_file_mb, new Object[]{2}, $composer3, 0)), TuplesKt.to(5, StringResources_androidKt.stringResource(R.string.backup_max_file_mb, new Object[]{5}, $composer3, 0)), TuplesKt.to(Integer.valueOf(HISTORY_COLLAPSED_COUNT), StringResources_androidKt.stringResource(R.string.backup_max_file_mb, new Object[]{Integer.valueOf(HISTORY_COLLAPSED_COUNT)}, $composer3, 0)), TuplesKt.to(50, StringResources_androidKt.stringResource(R.string.backup_max_file_mb, new Object[]{50}, $composer3, 0)), TuplesKt.to(100, StringResources_androidKt.stringResource(R.string.backup_max_file_mb, new Object[]{100}, $composer3, 0)), TuplesKt.to(500, StringResources_androidKt.stringResource(R.string.backup_max_file_mb, new Object[]{500}, $composer3, 0)), TuplesKt.to(0, StringResources_androidKt.stringResource(R.string.backup_max_file_unlimited, $composer3, 0))});
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv$iv = Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
            Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv6;
                $composer3.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv6;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i2 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i3 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1740868250, "C924@42851L2944:BackupAndRestoreScreen.kt#dyv0on");
            Modifier modifier2 = SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(56), 0.0f, 2, (Object) null);
            $composer3.startReplaceGroup(1467864894);
            ComposerKt.sourceInformation($composer3, "928@43013L19");
            Modifier modifier3 = Modifier.Companion;
            if (enabled) {
                Modifier modifier4 = modifier3;
                $composer3.startReplaceGroup(1467865872);
                ComposerKt.sourceInformation($composer3, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                Object it$iv2 = $composer3.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda10
                        public final Object invoke() {
                            return BackupAndRestoreScreenKt.MaxFileSizeRow$lambda$95$lambda$88$lambda$87(expanded$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer3.endReplaceGroup();
                modifier = ClickableKt.clickable-oSLSa3U$default(modifier4, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv2, 15, (Object) null);
            } else {
                modifier = modifier3;
            }
            $composer3.endReplaceGroup();
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(modifier2.then(modifier), Dp.constructor-impl(14), Dp.constructor-impl(12));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv2 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv7;
                $composer3.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv7;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
            $composer2 = $composer3;
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i5 = ((384 >> 6) & 112) | 6;
            RowScope $this$MaxFileSizeRow_u24lambda_u2495_u24lambda_u2494 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 917091498, "C932@43196L380,941@43589L29,943@43653L45,944@43738L10,942@43631L190,950@44068L1717:BackupAndRestoreScreen.kt#dyv0on");
            Modifier modifier$iv2 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30)), OmegaTokens.INSTANCE.getInk2-0d7_KjU(), RoundedCornerShapeKt.getCircleShape());
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv3 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
            Function0 factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv3 = factory$iv$iv$iv8;
                $composer3.createNode(factory$iv$iv$iv3);
            } else {
                factory$iv$iv$iv3 = factory$iv$iv$iv8;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            int i6 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i7 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -319311137, "C936@43393L169:BackupAndRestoreScreen.kt#dyv0on");
            IconKt.Icon-ww6aTOc(FolderZipKt.getFolderZip(Icons.Outlined.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17)), Color.Companion.getWhite-0d7_KjU(), $composer3, 3504, 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer3, 6);
            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.backup_max_file_size, $composer3, 0), RowScope.weight$default($this$MaxFileSizeRow_u24lambda_u2495_u24lambda_u2494, Modifier.Companion, 1.0f, false, 2, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, 0, 0, 65532);
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier modifier$iv3 = Modifier.Companion;
            Alignment contentAlignment$iv2 = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv4 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
            Function0 factory$iv$iv$iv9 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv4 = factory$iv$iv$iv9;
                $composer3.createNode(factory$iv$iv$iv4);
            } else {
                factory$iv$iv$iv4 = factory$iv$iv$iv9;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv4);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
            int i8 = ($changed$iv$iv$iv4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            int i9 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -318288385, "C955@44386L626,971@45120L20,974@45248L523,969@45029L742:BackupAndRestoreScreen.kt#dyv0on");
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv$iv2 = Modifier.Companion;
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv5 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv2);
            Function0 factory$iv$iv$iv10 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv5 = factory$iv$iv$iv10;
                $composer3.createNode(factory$iv$iv$iv5);
            } else {
                factory$iv$iv$iv5 = factory$iv$iv$iv10;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv5);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
            int i10 = ($changed$iv$iv$iv5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i11 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 679109651, "C958@44543L10,959@44612L11,956@44460L203,961@44684L28,965@44886L11,962@44733L261:BackupAndRestoreScreen.kt#dyv0on");
            TextKt.Text--4IGK_g(label, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, 0, 0, 65530);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer3, 6);
            IconKt.Icon-ww6aTOc(UnfoldMoreKt.getUnfoldMore(Icons.Outlined.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), $composer3, 432, 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            boolean zMaxFileSizeRow$lambda$85 = MaxFileSizeRow$lambda$85(expanded$delegate);
            float x$iv = Dp.constructor-impl(0);
            float y$iv = Dp.constructor-impl(4);
            long v1$iv$iv = Float.floatToRawIntBits(x$iv);
            long v2$iv$iv = Float.floatToRawIntBits(y$iv);
            long j = DpOffset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
            $composer3.startReplaceGroup(-702981905);
            ComposerKt.sourceInformation($composer3, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda12
                    public final Object invoke() {
                        return BackupAndRestoreScreenKt.MaxFileSizeRow$lambda$95$lambda$94$lambda$93$lambda$92$lambda$91(expanded$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer3.endReplaceGroup();
            i = current;
            MinisMenuKt.MinisMenu--PrWQFw(zMaxFileSizeRow$lambda$85, (Function0) it$iv3, (Modifier) null, j, (ScrollState) null, (PopupProperties) null, (Shape) null, 0L, 0.0f, 0.0f, (BorderStroke) null, 0.0f, true, ComposableLambdaKt.rememberComposableLambda(-170102806, true, new BackupAndRestoreScreenKt$MaxFileSizeRow$1$2$2$3(options, i, function1, expanded$delegate), $composer3, 54), $composer3, 3120, 3456, 4084);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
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
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda13
                public final Object invoke(Object obj, Object obj2) {
                    return BackupAndRestoreScreenKt.MaxFileSizeRow$lambda$96(i, enabled, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean MaxFileSizeRow$lambda$85(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MaxFileSizeRow$lambda$86(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MaxFileSizeRow$lambda$95$lambda$88$lambda$87(MutableState $expanded$delegate) {
        MaxFileSizeRow$lambda$86($expanded$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MaxFileSizeRow$lambda$95$lambda$94$lambda$93$lambda$92$lambda$91(MutableState $expanded$delegate) {
        MaxFileSizeRow$lambda$86($expanded$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RestoreTab$lambda$98$lambda$97(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:170:0x061a  */
    /* JADX WARN: Code duplicated, block: B:173:0x063e  */
    /* JADX WARN: Code duplicated, block: B:174:0x0640  */
    /* JADX WARN: Code duplicated, block: B:185:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:186:0x06df  */
    /* JADX WARN: Code duplicated, block: B:193:0x06f9  */
    /* JADX WARN: Code duplicated, block: B:197:0x073f  */
    /* JADX WARN: Code duplicated, block: B:200:0x07c3  */
    public static final void RestoreTab(final BackupViewModel vm, Function1<? super String, Unit> function1, Function0<Unit> function0, final String passphrase, final Function1<? super String, Unit> function2, Composer $composer, final int $changed, final int i) throws NoWhenBranchMatchedException {
        Function1<? super String, Unit> function3;
        Function0<Unit> function4;
        Function1<? super String, Unit> function5;
        Function0<Unit> function6;
        Function0 factory$iv$iv$iv;
        MeasurePolicy measurePolicy$iv;
        boolean z;
        boolean z2;
        boolean invalid$iv;
        Object it$iv;
        boolean z3;
        boolean invalid$iv2;
        Object it$iv2;
        String it;
        final MutableState browsing$delegate;
        Composer $composer2 = $composer.startRestartGroup(1422463618);
        ComposerKt.sourceInformation($composer2, "C(RestoreTab)P(4!2,3)995@45988L2,996@46032L2,1000@46138L16,1001@46187L16,1002@46234L16,1003@46297L16,1004@46342L16,1005@46389L16,1008@46504L104,1011@46649L16,1012@46691L28,1012@46670L49,1014@46781L7,1017@46901L47,1015@46812L136,1128@52417L46,1128@52465L1184,1128@52392L1257,1155@53759L47,1156@53825L52,1157@53885L888,1154@53725L1048,1220@56825L1824:BackupAndRestoreScreen.kt#dyv0on");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(vm) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            function3 = function1;
        } else if (($changed & 48) == 0) {
            function3 = function1;
            $dirty |= $composer2.changedInstance(function3) ? 32 : 16;
        } else {
            function3 = function1;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            function4 = function0;
        } else if (($changed & 384) == 0) {
            function4 = function0;
            $dirty |= $composer2.changedInstance(function4) ? 256 : 128;
        } else {
            function4 = function0;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(passphrase) ? 2048 : 1024;
        }
        if ((i & 16) != 0) {
            $dirty |= 24576;
        } else if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 16384 : 8192;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            function5 = function3;
            function6 = function4;
        } else {
            if (i2 != 0) {
                $composer2.startReplaceGroup(1317167630);
                ComposerKt.sourceInformation($composer2, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                Object it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda49
                        public final Object invoke(Object obj) {
                            return BackupAndRestoreScreenKt.RestoreTab$lambda$98$lambda$97((String) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv3 = value$iv;
                }
                $composer2.endReplaceGroup();
                function5 = (Function1) it$iv3;
            } else {
                function5 = function3;
            }
            if (i3 != 0) {
                $composer2.startReplaceGroup(1317169038);
                ComposerKt.sourceInformation($composer2, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                Object it$iv4 = $composer2.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda50
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv2);
                    it$iv4 = value$iv2;
                }
                $composer2.endReplaceGroup();
                function6 = (Function0) it$iv4;
            } else {
                function6 = function4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1422463618, $dirty2, -1, "com.openminis.app.ui.settings.backup.RestoreTab (BackupAndRestoreScreen.kt:999)");
            }
            State running$delegate = SnapshotStateKt.collectAsState(vm.isRunning(), (CoroutineContext) null, $composer2, 0, 1);
            State status$delegate = SnapshotStateKt.collectAsState(vm.getStatusText(), (CoroutineContext) null, $composer2, 0, 1);
            State pending$delegate = SnapshotStateKt.collectAsState(vm.getPending(), (CoroutineContext) null, $composer2, 0, 1);
            State restoreSelected$delegate = SnapshotStateKt.collectAsState(vm.getRestoreSelected(), (CoroutineContext) null, $composer2, 0, 1);
            State report$delegate = SnapshotStateKt.collectAsState(vm.getReport(), (CoroutineContext) null, $composer2, 0, 1);
            State error$delegate = SnapshotStateKt.collectAsState(vm.getErrorText(), (CoroutineContext) null, $composer2, 0, 1);
            $composer2.startReplaceGroup(1317184244);
            ComposerKt.sourceInformation($composer2, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
            Object it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv3);
                it$iv5 = value$iv3;
            }
            MutableState browsing$delegate2 = (MutableState) it$iv5;
            $composer2.endReplaceGroup();
            State destinations$delegate = SnapshotStateKt.collectAsState(vm.getDestinations(), (CoroutineContext) null, $composer2, 0, 1);
            Unit unit = Unit.INSTANCE;
            $composer2.startReplaceGroup(1317190152);
            ComposerKt.sourceInformation($composer2, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changedInstance(vm);
            Object it$iv6 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv4 = (Function2) new BackupAndRestoreScreenKt$RestoreTab$3$1(vm, null);
                $composer2.updateRememberedValue(value$iv4);
                it$iv6 = value$iv4;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2) it$iv6, $composer2, 6);
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            ActivityResultContract openDocument = new ActivityResultContracts.OpenDocument();
            $composer2.startReplaceGroup(1317196891);
            ComposerKt.sourceInformation($composer2, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
            boolean invalid$iv4 = $composer2.changedInstance(vm);
            Object it$iv7 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv5 = new Function1() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj) {
                        return BackupAndRestoreScreenKt.RestoreTab$lambda$113$lambda$112(vm, (Uri) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv5);
                it$iv7 = value$iv5;
            }
            $composer2.endReplaceGroup();
            ManagedActivityResultLauncher pickLauncher = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocument, (Function1) it$iv7, $composer2, 0);
            $composer2.startReplaceGroup(1317200535);
            ComposerKt.sourceInformation($composer2, "1021@47076L22,1021@47043L56");
            if (RestoreTab$lambda$105(report$delegate) != null) {
                BackupImporter.Report reportRestoreTab$lambda$105 = RestoreTab$lambda$105(report$delegate);
                Intrinsics.checkNotNull(reportRestoreTab$lambda$105);
                $composer2.startReplaceGroup(1317202466);
                ComposerKt.sourceInformation($composer2, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                boolean invalid$iv5 = $composer2.changedInstance(vm);
                Object it$iv8 = $composer2.rememberedValue();
                if (invalid$iv5 || it$iv8 == Composer.Companion.getEmpty()) {
                    Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return BackupAndRestoreScreenKt.RestoreTab$lambda$115$lambda$114(vm);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv6);
                    it$iv8 = value$iv6;
                }
                $composer2.endReplaceGroup();
                RestoreReport(reportRestoreTab$lambda$105, (Function0) it$iv8, $composer2, 0);
                $composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Function1<? super String, Unit> function7 = function5;
                    final Function0<Unit> function8 = function6;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda3
                        public final Object invoke(Object obj, Object obj2) {
                            return BackupAndRestoreScreenKt.RestoreTab$lambda$116(vm, function7, function8, passphrase, function2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1317209267);
            ComposerKt.sourceInformation($composer2, "1066@49307L53,1067@49383L50,1068@49445L2547,1065@49269L2723,*1120@52258L45,1117@52156L162");
            if (RestoreTab$lambda$103(pending$delegate) == null) {
                Iterable $this$filterNot$iv = RestoreTab$lambda$110(destinations$delegate);
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filterNot$iv) {
                    Iterable $this$filterNot$iv2 = $this$filterNot$iv;
                    if (!RcloneRemoteStore.Companion.isLocalFolder(((RcloneRemoteStore.Remote) element$iv$iv).getBackend())) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                    $this$filterNot$iv = $this$filterNot$iv2;
                }
                List serverDestinations = (List) destination$iv$iv;
                $composer2.startReplaceGroup(1317241703);
                ComposerKt.sourceInformation($composer2, "1044@48365L52,1045@48444L59,1046@48519L730,1043@48323L926");
                if (!serverDestinations.isEmpty()) {
                    SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.backup_restore_destinations, $composer2, 0), StringResources_androidKt.stringResource(R.string.backup_restore_destinations_footer, $composer2, 0), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(1349261265, true, new C00716(serverDestinations, function5, running$delegate), $composer2, 54), $composer2, 3072, 4);
                }
                $composer2.endReplaceGroup();
                SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.backup_restore_other_sources, $composer2, 0), StringResources_androidKt.stringResource(R.string.backup_choose_file_footer, $composer2, 0), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(1481706380, true, new AnonymousClass7(pickLauncher, context, function6, running$delegate, status$delegate, error$delegate), $composer2, 54), $composer2, 3072, 4);
                RcloneRemoteStore.Remote r = RestoreTab$lambda$108(browsing$delegate2);
                if (r == null) {
                    browsing$delegate = browsing$delegate2;
                } else {
                    $composer2.startReplaceGroup(681230840);
                    ComposerKt.sourceInformation($composer2, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                    boolean invalid$iv6 = $composer2.changedInstance(vm);
                    Object it$iv9 = $composer2.rememberedValue();
                    if (invalid$iv6 || it$iv9 == Composer.Companion.getEmpty()) {
                        browsing$delegate = browsing$delegate2;
                        Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda4
                            public final Object invoke() {
                                return BackupAndRestoreScreenKt.RestoreTab$lambda$120$lambda$119$lambda$118(vm, browsing$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv7);
                        it$iv9 = value$iv7;
                    } else {
                        browsing$delegate = browsing$delegate2;
                    }
                    $composer2.endReplaceGroup();
                    ServerPackagePicker(vm, r, (Function0) it$iv9, $composer2, $dirty2 & 14);
                    Unit unit2 = Unit.INSTANCE;
                    Unit unit3 = Unit.INSTANCE;
                }
                $composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    final Function1<? super String, Unit> function9 = function5;
                    final Function0<Unit> function10 = function6;
                    scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda5
                        public final Object invoke(Object obj, Object obj2) {
                            return BackupAndRestoreScreenKt.RestoreTab$lambda$121(vm, function9, function10, passphrase, function2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer2.endReplaceGroup();
            final BackupViewModel.PendingRestore p = RestoreTab$lambda$103(pending$delegate);
            Intrinsics.checkNotNull(p);
            SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.backup_section_backup, $composer2, 0), (String) null, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-158120290, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt.RestoreTab.10
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Code duplicated, block: B:39:0x018f  */
                /* JADX WARN: Code duplicated, block: B:40:0x0192  */
                public final void invoke(ColumnScope $this$SettingsSection, Composer $composer3, int $changed2) {
                    Function0 factory$iv$iv$iv2;
                    String it2;
                    int i4;
                    String strStringResource;
                    int i5;
                    String strStringResource2;
                    String str;
                    boolean z4;
                    Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                    ComposerKt.sourceInformation($composer3, "C1129@52475L1168:BackupAndRestoreScreen.kt#dyv0on");
                    if (($changed2 & 17) == 16 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-158120290, $changed2, -1, "com.openminis.app.ui.settings.backup.RestoreTab.<anonymous> (BackupAndRestoreScreen.kt:1129)");
                    }
                    Modifier modifier$iv = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16));
                    BackupViewModel.PendingRestore pendingRestore = p;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                    int $changed$iv$iv = (6 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                    Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv2 = factory$iv$iv$iv3;
                        $composer3.createNode(factory$iv$iv$iv2);
                    } else {
                        factory$iv$iv$iv2 = factory$iv$iv$iv3;
                        $composer3.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                    int i6 = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                    int i7 = ((6 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1207255596, "C1138@53041L44,1137@53015L180,1142@53234L41,1141@53208L181,1146@53428L46,1145@53402L231:BackupAndRestoreScreen.kt#dyv0on");
                    String it3 = pendingRestore.getManifest().getSnapshotAt();
                    if (it3 == null) {
                        it2 = null;
                    } else {
                        if (it3.length() > 0) {
                            str = it3;
                            z4 = Intrinsics.areEqual(it3, pendingRestore.getManifest().getCreatedAt()) ? false : true;
                            if (z4) {
                                it2 = str;
                            } else {
                                it2 = null;
                            }
                        } else {
                            str = it3;
                        }
                        if (z4) {
                            it2 = str;
                        } else {
                            it2 = null;
                        }
                    }
                    $composer3.startReplaceGroup(-1900715987);
                    ComposerKt.sourceInformation($composer3, "*1136@52950L45,1136@52941L59");
                    if (it2 != null) {
                        i4 = 0;
                        BackupAndRestoreScreenKt.InfoLine(StringResources_androidKt.stringResource(R.string.backup_info_snapshot, $composer3, 0), it2, $composer3, 0);
                    } else {
                        i4 = 0;
                    }
                    $composer3.endReplaceGroup();
                    String strStringResource3 = StringResources_androidKt.stringResource(R.string.backup_info_created, $composer3, i4);
                    $composer3.startReplaceGroup(-1900709950);
                    ComposerKt.sourceInformation($composer3, "*1139@53134L44");
                    String createdAt = pendingRestore.getManifest().getCreatedAt();
                    if (createdAt.length() == 0) {
                        i5 = 0;
                        strStringResource = StringResources_androidKt.stringResource(R.string.backup_info_unknown, $composer3, 0);
                    } else {
                        strStringResource = createdAt;
                        i5 = 0;
                    }
                    $composer3.endReplaceGroup();
                    BackupAndRestoreScreenKt.InfoLine(strStringResource3, strStringResource, $composer3, i5);
                    BackupAndRestoreScreenKt.InfoLine(StringResources_androidKt.stringResource(R.string.backup_info_from, $composer3, i5), pendingRestore.getManifest().getDeviceName() + " · " + pendingRestore.getManifest().getApp().getPlatform() + " " + pendingRestore.getManifest().getApp().getVersion(), $composer3, 0);
                    String strStringResource4 = StringResources_androidKt.stringResource(R.string.backup_info_encrypted, $composer3, 0);
                    if (pendingRestore.getManifest().getEncryption() != null) {
                        $composer3.startReplaceGroup(-1900697075);
                        ComposerKt.sourceInformation($composer3, "1147@53527L35");
                        strStringResource2 = StringResources_androidKt.stringResource(R.string.backup_yes, $composer3, 0);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(-1900695252);
                        ComposerKt.sourceInformation($composer3, "1148@53584L34");
                        strStringResource2 = StringResources_androidKt.stringResource(R.string.backup_no, $composer3, 0);
                        $composer3.endReplaceGroup();
                    }
                    BackupAndRestoreScreenKt.InfoLine(strStringResource4, strStringResource2, $composer3, 0);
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
            }, $composer2, 54), $composer2, 3072, 6);
            SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.backup_section_restore, $composer2, 0), StringResources_androidKt.stringResource(R.string.backup_restore_merge_footer, $composer2, 0), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-87728889, true, new AnonymousClass11(p, vm, restoreSelected$delegate, running$delegate), $composer2, 54), $composer2, 3072, 4);
            $composer2.startReplaceGroup(1317452189);
            ComposerKt.sourceInformation($composer2, "1180@54901L57,1181@54970L1843,1179@54863L1950");
            if (p.getManifest().getEncryption() != null) {
                SettingsComponentsKt.SettingsSection((String) null, StringResources_androidKt.stringResource(R.string.backup_restore_passphrase_footer, $composer2, 0), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(820116907, true, new AnonymousClass12(passphrase, function2, running$delegate), $composer2, 54), $composer2, 3072, 5);
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16));
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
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
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                measurePolicy$iv = measurePolicy$iv2;
            } else {
                measurePolicy$iv = measurePolicy$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i4 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i5 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -351277199, "C1233@57742L7,1239@57953L154,1234@57758L360,1245@58170L46,1244@58127L259:BackupAndRestoreScreen.kt#dyv0on");
                CompositionLocal this_$iv2 = CompositionLocalsKt.getLocalFocusManager();
                ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume2 = $composer2.consume(this_$iv2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                final FocusManager restoreFocus = (FocusManager) objConsume2;
                boolean zRestoreTab$lambda$101 = RestoreTab$lambda$101(running$delegate);
                if (!RestoreTab$lambda$101(running$delegate) || RestoreTab$lambda$104(restoreSelected$delegate).isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                String strRestoreTab$lambda$102 = RestoreTab$lambda$102(status$delegate);
                $composer2.startReplaceGroup(681413189);
                ComposerKt.sourceInformation($composer2, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                boolean zChangedInstance = $composer2.changedInstance(restoreFocus) | $composer2.changedInstance(vm);
                if (($dirty2 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv = z2 | zChangedInstance | $composer2.changedInstance(p);
                it$iv = $composer2.rememberedValue();
                if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda6
                        public final Object invoke() {
                            return BackupAndRestoreScreenKt.RestoreTab$lambda$128$lambda$124$lambda$123(restoreFocus, vm, passphrase, p);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv8);
                    it$iv = value$iv8;
                }
                $composer2.endReplaceGroup();
                RestoreProgressSection(vm, zRestoreTab$lambda$101, z, strRestoreTab$lambda$102, (Function0) it$iv, $composer2, $dirty2 & 14);
                boolean z4 = !RestoreTab$lambda$101(running$delegate);
                Modifier modifier = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null);
                $composer2.startReplaceGroup(681420025);
                ComposerKt.sourceInformation($composer2, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                boolean zChangedInstance2 = $composer2.changedInstance(vm);
                if ((57344 & $dirty2) == 16384) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                invalid$iv2 = zChangedInstance2 | z3;
                it$iv2 = $composer2.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv9 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda7
                        public final Object invoke() {
                            return BackupAndRestoreScreenKt.RestoreTab$lambda$128$lambda$126$lambda$125(vm, function2);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv9);
                    it$iv2 = value$iv9;
                }
                $composer2.endReplaceGroup();
                MinisButtonKt.MinisOutlinedButton((Function0) it$iv2, modifier, z4, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$BackupAndRestoreScreenKt.INSTANCE.m87getLambda7$app_githubDebug(), $composer2, 805306416, 504);
                it = RestoreTab$lambda$106(error$delegate);
                $composer2.startReplaceGroup(681427644);
                ComposerKt.sourceInformation($composer2, "*1252@58484L11,1253@58541L10,1250@58420L213");
                if (it != null) {
                    TextKt.Text--4IGK_g(it, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getError-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 48, 0, 65528);
                    Unit unit4 = Unit.INSTANCE;
                    Unit unit5 = Unit.INSTANCE;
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
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i6 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            int i7 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -351277199, "C1233@57742L7,1239@57953L154,1234@57758L360,1245@58170L46,1244@58127L259:BackupAndRestoreScreen.kt#dyv0on");
            CompositionLocal this_$iv3 = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = $composer2.consume(this_$iv3);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final FocusManager restoreFocus2 = (FocusManager) objConsume3;
            boolean zRestoreTab$lambda$102 = RestoreTab$lambda$101(running$delegate);
            if (RestoreTab$lambda$101(running$delegate)) {
                z = false;
            } else {
                z = false;
            }
            String strRestoreTab$lambda$103 = RestoreTab$lambda$102(status$delegate);
            $composer2.startReplaceGroup(681413189);
            ComposerKt.sourceInformation($composer2, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
            boolean zChangedInstance3 = $composer2.changedInstance(restoreFocus2) | $composer2.changedInstance(vm);
            if (($dirty2 & 7168) == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            invalid$iv = z2 | zChangedInstance3 | $composer2.changedInstance(p);
            it$iv = $composer2.rememberedValue();
            if (!invalid$iv) {
            }
            Object value$iv10 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda6
                public final Object invoke() {
                    return BackupAndRestoreScreenKt.RestoreTab$lambda$128$lambda$124$lambda$123(restoreFocus2, vm, passphrase, p);
                }
            };
            $composer2.updateRememberedValue(value$iv10);
            it$iv = value$iv10;
            $composer2.endReplaceGroup();
            RestoreProgressSection(vm, zRestoreTab$lambda$102, z, strRestoreTab$lambda$103, (Function0) it$iv, $composer2, $dirty2 & 14);
            boolean z5 = !RestoreTab$lambda$101(running$delegate);
            Modifier modifier2 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null);
            $composer2.startReplaceGroup(681420025);
            ComposerKt.sourceInformation($composer2, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
            boolean zChangedInstance4 = $composer2.changedInstance(vm);
            if ((57344 & $dirty2) == 16384) {
                z3 = true;
            } else {
                z3 = false;
            }
            invalid$iv2 = zChangedInstance4 | z3;
            it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2) {
                Object value$iv11 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda7
                    public final Object invoke() {
                        return BackupAndRestoreScreenKt.RestoreTab$lambda$128$lambda$126$lambda$125(vm, function2);
                    }
                };
                $composer2.updateRememberedValue(value$iv11);
                it$iv2 = value$iv11;
            } else {
                Object value$iv12 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda7
                    public final Object invoke() {
                        return BackupAndRestoreScreenKt.RestoreTab$lambda$128$lambda$126$lambda$125(vm, function2);
                    }
                };
                $composer2.updateRememberedValue(value$iv12);
                it$iv2 = value$iv12;
            }
            $composer2.endReplaceGroup();
            MinisButtonKt.MinisOutlinedButton((Function0) it$iv2, modifier2, z5, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$BackupAndRestoreScreenKt.INSTANCE.m87getLambda7$app_githubDebug(), $composer2, 805306416, 504);
            it = RestoreTab$lambda$106(error$delegate);
            $composer2.startReplaceGroup(681427644);
            ComposerKt.sourceInformation($composer2, "*1252@58484L11,1253@58541L10,1250@58420L213");
            if (it != null) {
                TextKt.Text--4IGK_g(it, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getError-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 48, 0, 65528);
                Unit unit6 = Unit.INSTANCE;
                Unit unit7 = Unit.INSTANCE;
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
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup3 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup3 != null) {
            final Function1<? super String, Unit> function11 = function5;
            final Function0<Unit> function12 = function6;
            scopeUpdateScopeEndRestartGroup3.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda8
                public final Object invoke(Object obj, Object obj2) {
                    return BackupAndRestoreScreenKt.RestoreTab$lambda$129(vm, function11, function12, passphrase, function2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean RestoreTab$lambda$101(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String RestoreTab$lambda$102(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    private static final BackupViewModel.PendingRestore RestoreTab$lambda$103(State<BackupViewModel.PendingRestore> state) {
        Object thisObj$iv = state.getValue();
        return (BackupViewModel.PendingRestore) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<BackupCategory> RestoreTab$lambda$104(State<? extends Set<? extends BackupCategory>> state) {
        Object thisObj$iv = state.getValue();
        return (Set) thisObj$iv;
    }

    private static final BackupImporter.Report RestoreTab$lambda$105(State<BackupImporter.Report> state) {
        Object thisObj$iv = state.getValue();
        return (BackupImporter.Report) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String RestoreTab$lambda$106(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    private static final RcloneRemoteStore.Remote RestoreTab$lambda$108(MutableState<RcloneRemoteStore.Remote> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (RcloneRemoteStore.Remote) $this$getValue$iv.getValue();
    }

    private static final List<RcloneRemoteStore.Remote> RestoreTab$lambda$110(State<? extends List<RcloneRemoteStore.Remote>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RestoreTab$lambda$113$lambda$112(BackupViewModel $vm, Uri uri) {
        if (uri != null) {
            $vm.loadPackage(uri);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RestoreTab$lambda$115$lambda$114(BackupViewModel $vm) {
        $vm.dismissReport();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$RestoreTab$6, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BackupAndRestoreScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C00716 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ Function1<String, Unit> $onBrowseDestination;
        final /* synthetic */ State<Boolean> $running$delegate;
        final /* synthetic */ List<RcloneRemoteStore.Remote> $serverDestinations;

        /* JADX WARN: Multi-variable type inference failed */
        C00716(List<RcloneRemoteStore.Remote> list, Function1<? super String, Unit> function1, State<Boolean> state) {
            this.$serverDestinations = list;
            this.$onBrowseDestination = function1;
            this.$running$delegate = state;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
            ComposerKt.sourceInformation($composer, "C*1052@48820L191,1058@49091L31,1048@48601L616:BackupAndRestoreScreen.kt#dyv0on");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1349261265, $changed, -1, "com.openminis.app.ui.settings.backup.RestoreTab.<anonymous> (BackupAndRestoreScreen.kt:1047)");
                }
                Iterable $this$forEachIndexed$iv = this.$serverDestinations;
                List<RcloneRemoteStore.Remote> list = this.$serverDestinations;
                final Function1<String, Unit> function1 = this.$onBrowseDestination;
                State<Boolean> state = this.$running$delegate;
                int index$iv = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    int index$iv2 = index$iv + 1;
                    if (index$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final RcloneRemoteStore.Remote r = (RcloneRemoteStore.Remote) item$iv;
                    int i = index$iv;
                    ImageVector cloud = CloudKt.getCloud(Icons.Outlined.INSTANCE);
                    long j = OmegaTokens.INSTANCE.getAccent2-0d7_KjU();
                    String name = r.getName();
                    int i2 = R.string.backup_dest_row_subtitle;
                    String upperCase = r.getBackend().toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    String strStringResource = StringResources_androidKt.stringResource(i2, new Object[]{upperCase, r.getPath()}, $composer, 0);
                    boolean z = !BackupAndRestoreScreenKt.RestoreTab$lambda$101(state);
                    boolean z2 = i < CollectionsKt.getLastIndex(list);
                    $composer.startReplaceGroup(-1900839031);
                    ComposerKt.sourceInformation($composer, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                    boolean invalid$iv = $composer.changed(function1) | $composer.changedInstance(r);
                    Object value$iv = $composer.rememberedValue();
                    if (invalid$iv || value$iv == Composer.Companion.getEmpty()) {
                        value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$RestoreTab$6$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return BackupAndRestoreScreenKt.C00716.invoke$lambda$2$lambda$1$lambda$0(function1, r);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    }
                    $composer.endReplaceGroup();
                    BackupAndRestoreScreenKt.m34RestoreSourceRowY2L_72g(cloud, j, name, z, (Function0) value$iv, z2, strStringResource, null, $composer, 0, 128);
                    state = state;
                    index$iv = index$iv2;
                    list = list;
                    function1 = function1;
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
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 $onBrowseDestination, RcloneRemoteStore.Remote $r) {
            $onBrowseDestination.invoke($r.getName());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$RestoreTab$7, reason: invalid class name */
    /* JADX INFO: compiled from: BackupAndRestoreScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass7 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ State<String> $error$delegate;
        final /* synthetic */ Function0<Unit> $onChooseRestoreServer;
        final /* synthetic */ ManagedActivityResultLauncher<String[], Uri> $pickLauncher;
        final /* synthetic */ State<Boolean> $running$delegate;
        final /* synthetic */ State<String> $status$delegate;

        AnonymousClass7(ManagedActivityResultLauncher<String[], Uri> managedActivityResultLauncher, Context context, Function0<Unit> function0, State<Boolean> state, State<String> state2, State<String> state3) {
            this.$pickLauncher = managedActivityResultLauncher;
            this.$context = context;
            this.$onChooseRestoreServer = function0;
            this.$running$delegate = state;
            this.$status$delegate = state2;
            this.$error$delegate = state3;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
            String strStringResource;
            Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
            ComposerKt.sourceInformation($composer, "C1081@50288L68,1075@49940L467,1087@50572L45,1084@50420L1278,*1108@51812L11,1109@51873L10,1106@51740L228:BackupAndRestoreScreen.kt#dyv0on");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1481706380, $changed, -1, "com.openminis.app.ui.settings.backup.RestoreTab.<anonymous> (BackupAndRestoreScreen.kt:1075)");
                }
                ImageVector description = DescriptionKt.getDescription(Icons.Outlined.INSTANCE);
                long j = OmegaTokens.INSTANCE.getAccent-0d7_KjU();
                if (BackupAndRestoreScreenKt.RestoreTab$lambda$101(this.$running$delegate)) {
                    $composer.startReplaceGroup(-358811130);
                    ComposerKt.sourceInformation($composer, "1078@50120L39");
                    strStringResource = BackupAndRestoreScreenKt.RestoreTab$lambda$102(this.$status$delegate);
                    if (strStringResource == null) {
                        strStringResource = StringResources_androidKt.stringResource(R.string.backup_reading, $composer, 0);
                    }
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(681164374);
                    ComposerKt.sourceInformation($composer, "1079@50181L43");
                    strStringResource = StringResources_androidKt.stringResource(R.string.backup_choose_file, $composer, 0);
                    $composer.endReplaceGroup();
                }
                boolean z = !BackupAndRestoreScreenKt.RestoreTab$lambda$101(this.$running$delegate);
                $composer.startReplaceGroup(681167823);
                ComposerKt.sourceInformation($composer, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(this.$pickLauncher) | $composer.changedInstance(this.$context);
                final ManagedActivityResultLauncher<String[], Uri> managedActivityResultLauncher = this.$pickLauncher;
                final Context context = this.$context;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$RestoreTab$7$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return BackupAndRestoreScreenKt.AnonymousClass7.invoke$lambda$1$lambda$0(managedActivityResultLauncher, context);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                BackupAndRestoreScreenKt.m34RestoreSourceRowY2L_72g(description, j, strStringResource, z, (Function0) it$iv, true, null, null, $composer, 196608, 192);
                BackupAndRestoreScreenKt.m34RestoreSourceRowY2L_72g(CloudKt.getCloud(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.getAccent2-0d7_KjU(), StringResources_androidKt.stringResource(R.string.backup_choose_server, $composer, 0), !BackupAndRestoreScreenKt.RestoreTab$lambda$101(this.$running$delegate), this.$onChooseRestoreServer, false, null, null, $composer, 196608, 192);
                String it = BackupAndRestoreScreenKt.RestoreTab$lambda$106(this.$error$delegate);
                if (it != null) {
                    TextKt.Text--4IGK_g(it, PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 48, 0, 65528);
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
        public static final Unit invoke$lambda$1$lambda$0(ManagedActivityResultLauncher $pickLauncher, Context $context) {
            SafePickerLaunchKt.safeLaunchPicker$default((ActivityResultLauncher) $pickLauncher, new String[]{"*/*"}, $context, "Backup", 0, 8, (Object) null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RestoreTab$lambda$120$lambda$119$lambda$118(BackupViewModel $vm, MutableState $browsing$delegate) {
        $browsing$delegate.setValue(null);
        $vm.clearServerPackages();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$RestoreTab$11, reason: invalid class name */
    /* JADX INFO: compiled from: BackupAndRestoreScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass11 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ BackupViewModel.PendingRestore $p;
        final /* synthetic */ State<Set<BackupCategory>> $restoreSelected$delegate;
        final /* synthetic */ State<Boolean> $running$delegate;
        final /* synthetic */ BackupViewModel $vm;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass11(BackupViewModel.PendingRestore pendingRestore, BackupViewModel backupViewModel, State<? extends Set<? extends BackupCategory>> state, State<Boolean> state2) {
            this.$p = pendingRestore;
            this.$vm = backupViewModel;
            this.$restoreSelected$delegate = state;
            this.$running$delegate = state2;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) throws NoWhenBranchMatchedException {
            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
            ComposerKt.sourceInformation($composer, "C*1165@54338L36,1170@54619L37,1164@54295L462:BackupAndRestoreScreen.kt#dyv0on");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-87728889, $changed, -1, "com.openminis.app.ui.settings.backup.RestoreTab.<anonymous> (BackupAndRestoreScreen.kt:1161)");
            }
            Iterable $this$filter$iv = BackupCategory.getEntries();
            BackupViewModel.PendingRestore pendingRestore = this.$p;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                BackupCategory it = (BackupCategory) element$iv$iv;
                if (pendingRestore.getAvailableCategories().contains(it)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            List cats = (List) destination$iv$iv;
            List $this$forEachIndexed$iv = cats;
            BackupViewModel.PendingRestore pendingRestore2 = this.$p;
            final BackupViewModel backupViewModel = this.$vm;
            State<Set<BackupCategory>> state = this.$restoreSelected$delegate;
            State<Boolean> state2 = this.$running$delegate;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index$iv2 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final BackupCategory cat = (BackupCategory) item$iv;
                int i = index$iv;
                BackupManifest.CategoryStat stat = (BackupManifest.CategoryStat) pendingRestore2.getManifest().getCategories().get(cat.getKey());
                String strStringResource = StringResources_androidKt.stringResource(BackupAndRestoreScreenKt.categoryNameRes(cat), $composer, 0);
                $composer.startReplaceGroup(681299662);
                ComposerKt.sourceInformation($composer, "*1166@54415L27");
                String strCategoryCountLabel = stat == null ? null : BackupAndRestoreScreenKt.categoryCountLabel(cat, stat, $composer, 0);
                $composer.endReplaceGroup();
                ImageVector imageVectorCategoryIcon = BackupAndRestoreScreenKt.categoryIcon(cat);
                long jCategoryTint = BackupAndRestoreScreenKt.categoryTint(cat);
                boolean zContains = BackupAndRestoreScreenKt.RestoreTab$lambda$104(state).contains(cat);
                boolean z = !BackupAndRestoreScreenKt.RestoreTab$lambda$101(state2);
                boolean z2 = i < CollectionsKt.getLastIndex(cats);
                $composer.startReplaceGroup(-1900662129);
                ComposerKt.sourceInformation($composer, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(backupViewModel) | $composer.changed(cat);
                Object value$iv = $composer.rememberedValue();
                if (invalid$iv || value$iv == Composer.Companion.getEmpty()) {
                    value$iv = new Function1() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$RestoreTab$11$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return BackupAndRestoreScreenKt.AnonymousClass11.invoke$lambda$4$lambda$3$lambda$2(backupViewModel, cat, ((Boolean) obj).booleanValue());
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                }
                $composer.endReplaceGroup();
                BackupAndRestoreScreenKt.m32CategorySwitchRowlVb_Clg(strStringResource, imageVectorCategoryIcon, jCategoryTint, zContains, (Function1) value$iv, strCategoryCountLabel, z, z2, $composer, 0, 0);
                index$iv = index$iv2;
                state2 = state2;
                state = state;
                pendingRestore2 = pendingRestore2;
                backupViewModel = backupViewModel;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3$lambda$2(BackupViewModel $vm, BackupCategory $cat, boolean it) {
            $vm.toggleRestoreCategory($cat, it);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$RestoreTab$12, reason: invalid class name */
    /* JADX INFO: compiled from: BackupAndRestoreScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass12 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ Function1<String, Unit> $onPassphraseChange;
        final /* synthetic */ String $passphrase;
        final /* synthetic */ State<Boolean> $running$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass12(String str, Function1<? super String, Unit> function1, State<Boolean> state) {
            this.$passphrase = str;
            this.$onPassphraseChange = function1;
            this.$running$delegate = state;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
            ComposerKt.sourceInformation($composer, "C1182@54984L1819:BackupAndRestoreScreen.kt#dyv0on");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(820116907, $changed, -1, "com.openminis.app.ui.settings.backup.RestoreTab.<anonymous> (BackupAndRestoreScreen.kt:1182)");
            }
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16));
            String str = this.$passphrase;
            Function1<String, Unit> function1 = this.$onPassphraseChange;
            State<Boolean> state = this.$running$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv);
            } else {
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
            int i2 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1209689623, "C1186@55282L34,1199@55968L746,1187@55333L1456:BackupAndRestoreScreen.kt#dyv0on");
            $composer.startReplaceGroup(-1900640916);
            ComposerKt.sourceInformation($composer, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
            Object value$iv = $composer.rememberedValue();
            if (value$iv == Composer.Companion.getEmpty()) {
                value$iv = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer.updateRememberedValue(value$iv);
            }
            MutableState revealRestorePassphrase$delegate = (MutableState) value$iv;
            $composer.endReplaceGroup();
            OutlinedTextFieldKt.OutlinedTextField(str, function1, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), !BackupAndRestoreScreenKt.RestoreTab$lambda$101(state), false, (TextStyle) null, ComposableSingletons$BackupAndRestoreScreenKt.INSTANCE.m86getLambda6$app_githubDebug(), (Function2) null, (Function2) null, ComposableLambdaKt.rememberComposableLambda(810679832, true, new BackupAndRestoreScreenKt$RestoreTab$12$1$1(revealRestorePassphrase$delegate, state), $composer, 54), (Function2) null, (Function2) null, (Function2) null, false, invoke$lambda$3$lambda$1(revealRestorePassphrase$delegate) ? VisualTransformation.Companion.getNone() : new PasswordVisualTransformation((char) 0, 1, (DefaultConstructorMarker) null), new KeyboardOptions(0, (Boolean) null, KeyboardType.Companion.getPassword-PjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 806879616, 12779520, 0, 8207792);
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
        public static final boolean invoke$lambda$3$lambda$1(MutableState<Boolean> mutableState) {
            State $this$getValue$iv = (State) mutableState;
            return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$3$lambda$2(MutableState<Boolean> mutableState, boolean z) {
            Object value$iv = Boolean.valueOf(z);
            mutableState.setValue(value$iv);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RestoreTab$lambda$128$lambda$124$lambda$123(FocusManager $restoreFocus, BackupViewModel $vm, String $passphrase, BackupViewModel.PendingRestore $p) {
        $restoreFocus.clearFocus(true);
        $vm.startRestore($p.getManifest().getEncryption() != null ? $passphrase : null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RestoreTab$lambda$128$lambda$126$lambda$125(BackupViewModel $vm, Function1 $onPassphraseChange) {
        $vm.cancelRestore();
        $onPassphraseChange.invoke("");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:101:0x0387  */
    /* JADX WARN: Code duplicated, block: B:102:0x039e  */
    /* JADX WARN: Code duplicated, block: B:103:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:107:0x0463  */
    /* JADX WARN: Code duplicated, block: B:110:0x046f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0473  */
    /* JADX WARN: Code duplicated, block: B:122:0x0573  */
    /* JADX WARN: Code duplicated, block: B:92:0x0353  */
    /* JADX WARN: Code duplicated, block: B:93:0x035b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0378  */
    private static final void RestoreReport(final BackupImporter.Report report, final Function0<Unit> function0, Composer $composer, final int $changed) throws NoWhenBranchMatchedException {
        RestoreCredentialsNotice restoreCredentialsNotice;
        Object element$iv;
        BackupImporter.CategoryReport prov;
        RestoreCredentialsNotice restoreCredentialsNotice2;
        RestoreCredentialsNotice credentials;
        int compositeKeyHash$iv$iv;
        Function0 factory$iv$iv$iv;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        Composer $composer2;
        String msg;
        BackupImporter.CategoryReport it;
        String strStringResource;
        Composer $composer3 = $composer.startRestartGroup(-1901260016);
        ComposerKt.sourceInformation($composer3, "C(RestoreReport)P(1)1265@58809L48,1265@58859L545,1265@58784L620,1349@63063L180:BackupAndRestoreScreen.kt#dyv0on");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(report) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1901260016, $dirty2, -1, "com.openminis.app.ui.settings.backup.RestoreReport (BackupAndRestoreScreen.kt:1264)");
            }
            SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.backup_restore_complete, $composer3, 0), (String) null, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-1772586124, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt.RestoreReport.1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope $this$SettingsSection, Composer $composer4, int $changed2) {
                    Function0 factory$iv$iv$iv2;
                    Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                    ComposerKt.sourceInformation($composer4, "C1266@58869L529:BackupAndRestoreScreen.kt#dyv0on");
                    if (($changed2 & 17) != 16 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1772586124, $changed2, -1, "com.openminis.app.ui.settings.backup.RestoreReport.<anonymous> (BackupAndRestoreScreen.kt:1266)");
                        }
                        Modifier modifier$iv = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16));
                        BackupImporter.Report report2 = report;
                        ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer4, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                        int $changed$iv$iv = (6 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                        CompositionLocalMap localMap$iv$iv = $composer4.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifier$iv);
                        Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer4.startReusableNode();
                        if ($composer4.getInserting()) {
                            factory$iv$iv$iv2 = factory$iv$iv$iv3;
                            $composer4.createNode(factory$iv$iv$iv2);
                        } else {
                            factory$iv$iv$iv2 = factory$iv$iv$iv3;
                            $composer4.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer4);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                        int i = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                        int i2 = ((6 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, 1521259567, "C1267@58924L47,1267@58915L90,1268@59027L46,1268@59018L88,1269@59128L49,1269@59119L91:BackupAndRestoreScreen.kt#dyv0on");
                        BackupAndRestoreScreenKt.InfoLine(StringResources_androidKt.stringResource(R.string.backup_report_restored, $composer4, 0), String.valueOf(report2.getTotalImported()), $composer4, 0);
                        BackupAndRestoreScreenKt.InfoLine(StringResources_androidKt.stringResource(R.string.backup_report_updated, $composer4, 0), String.valueOf(report2.getTotalUpdated()), $composer4, 0);
                        BackupAndRestoreScreenKt.InfoLine(StringResources_androidKt.stringResource(R.string.backup_report_up_to_date, $composer4, 0), String.valueOf(report2.getTotalSkipped()), $composer4, 0);
                        $composer4.startReplaceGroup(-1197843552);
                        ComposerKt.sourceInformation($composer4, "1271@59284L52,1271@59275L99");
                        if (report2.getTotalMissingBlobs() > 0) {
                            BackupAndRestoreScreenKt.InfoLine(StringResources_androidKt.stringResource(R.string.backup_report_missing_files, $composer4, 0), String.valueOf(report2.getTotalMissingBlobs()), $composer4, 0);
                        }
                        $composer4.endReplaceGroup();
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
            }, $composer3, 54), $composer3, 3072, 6);
            Iterable iterableRestoreIssues = RestoreReportIssuesKt.restoreIssues(report);
            $composer3.startReplaceGroup(601500696);
            ComposerKt.sourceInformation($composer3, "");
            Iterable $this$map$iv = iterableRestoreIssues;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, HISTORY_COLLAPSED_COUNT));
            int $i$f$mapTo = 0;
            Iterator it2 = $this$map$iv.iterator();
            while (true) {
                int $i$f$mapTo2 = $i$f$mapTo;
                if (it2.hasNext()) {
                    Object item$iv$iv = it2.next();
                    RestoreIssue issue = (RestoreIssue) item$iv$iv;
                    BackupCategory it3 = BackupCategory.Companion.fromKey(issue.getCategoryKey());
                    $composer3.startReplaceGroup(601502728);
                    ComposerKt.sourceInformation($composer3, "*1292@60376L35");
                    String name = it3 == null ? null : StringResources_androidKt.stringResource(categoryNameRes(it3), $composer3, 0);
                    $composer3.endReplaceGroup();
                    if (name == null) {
                        name = issue.getCategoryKey();
                    }
                    RestoreIssueSeverity severity = issue.getSeverity();
                    switch (WhenMappings.$EnumSwitchMapping$1[issue.getKind().ordinal()]) {
                        case 1:
                            $composer3.startReplaceGroup(-976156825);
                            ComposerKt.sourceInformation($composer3, "1295@60536L75");
                            int i = R.string.backup_report_failed;
                            String detail = issue.getDetail();
                            if (detail == null) {
                                detail = "";
                            }
                            strStringResource = StringResources_androidKt.stringResource(i, new Object[]{name, detail}, $composer3, 0);
                            $composer3.endReplaceGroup();
                            break;
                        case 2:
                            $composer3.startReplaceGroup(-976152182);
                            ComposerKt.sourceInformation($composer3, "1297@60681L78");
                            strStringResource = StringResources_androidKt.stringResource(R.string.backup_report_missing_from_package, new Object[]{name, Integer.valueOf(issue.getCount())}, $composer3, 0);
                            $composer3.endReplaceGroup();
                            break;
                        case 3:
                            $composer3.startReplaceGroup(-976147776);
                            ComposerKt.sourceInformation($composer3, "1299@60819L68");
                            strStringResource = StringResources_androidKt.stringResource(R.string.backup_report_unreadable, new Object[]{name, Integer.valueOf(issue.getCount())}, $composer3, 0);
                            $composer3.endReplaceGroup();
                            break;
                        case BackupViewModel.OPEN_STAGE_COUNT /* 4 */:
                            $composer3.startReplaceGroup(-976143614);
                            ComposerKt.sourceInformation($composer3, "1301@60949L70");
                            strStringResource = StringResources_androidKt.stringResource(R.string.backup_report_size_skipped, new Object[]{name, Integer.valueOf(issue.getCount())}, $composer3, 0);
                            $composer3.endReplaceGroup();
                            break;
                        case 5:
                            $composer3.startReplaceGroup(-976139324);
                            ComposerKt.sourceInformation($composer3, "1303@61083L72");
                            strStringResource = StringResources_androidKt.stringResource(R.string.backup_report_not_downloaded, new Object[]{name, Integer.valueOf(issue.getCount())}, $composer3, 0);
                            $composer3.endReplaceGroup();
                            break;
                        default:
                            $composer3.startReplaceGroup(-976158596);
                            $composer3.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                    }
                    destination$iv$iv.add(TuplesKt.to(severity, strStringResource));
                    $i$f$mapTo = $i$f$mapTo2;
                } else {
                    Iterable lines = (List) destination$iv$iv;
                    $composer3.endReplaceGroup();
                    Collection destination$iv$iv2 = new ArrayList();
                    for (Object element$iv$iv : lines) {
                        Pair it4 = (Pair) element$iv$iv;
                        if (it4.getFirst() == RestoreIssueSeverity.ERROR) {
                            destination$iv$iv2.add(element$iv$iv);
                        }
                    }
                    Iterable $this$map$iv2 = (List) destination$iv$iv2;
                    Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, HISTORY_COLLAPSED_COUNT));
                    for (Object item$iv$iv2 : $this$map$iv2) {
                        Pair it5 = (Pair) item$iv$iv2;
                        destination$iv$iv3.add((String) it5.getSecond());
                    }
                    final List errors = (List) destination$iv$iv3;
                    Iterable $this$filter$iv = lines;
                    Collection destination$iv$iv4 = new ArrayList();
                    for (Object element$iv$iv2 : $this$filter$iv) {
                        Pair it6 = (Pair) element$iv$iv2;
                        Iterable $this$filter$iv2 = $this$filter$iv;
                        if (it6.getFirst() == RestoreIssueSeverity.NOTICE) {
                            destination$iv$iv4.add(element$iv$iv2);
                        }
                        $this$filter$iv = $this$filter$iv2;
                    }
                    Iterable $this$map$iv3 = (List) destination$iv$iv4;
                    Collection destination$iv$iv5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, HISTORY_COLLAPSED_COUNT));
                    for (Object item$iv$iv3 : $this$map$iv3) {
                        Pair it7 = (Pair) item$iv$iv3;
                        destination$iv$iv5.add((String) it7.getSecond());
                    }
                    final List notices = CollectionsKt.plus((List) destination$iv$iv5, report.getWarnings());
                    $composer3.startReplaceGroup(601540393);
                    ComposerKt.sourceInformation($composer3, "1312@61598L45,1312@61645L219,1312@61573L291");
                    if (errors.isEmpty()) {
                        restoreCredentialsNotice = null;
                    } else {
                        restoreCredentialsNotice = null;
                        SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.backup_report_issues, $composer3, 0), (String) null, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(171118351, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt.RestoreReport.2
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope $this$SettingsSection, Composer $composer4, int $changed2) {
                                Function0 factory$iv$iv$iv2;
                                Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                                ComposerKt.sourceInformation($composer4, "C1313@61659L195:BackupAndRestoreScreen.kt#dyv0on");
                                if (($changed2 & 17) != 16 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(171118351, $changed2, -1, "com.openminis.app.ui.settings.backup.RestoreReport.<anonymous> (BackupAndRestoreScreen.kt:1313)");
                                    }
                                    Modifier modifier$iv = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16));
                                    Iterable iterable = errors;
                                    ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                                    Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                                    MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer4, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                                    int $changed$iv$iv = (6 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                                    CompositionLocalMap localMap$iv$iv = $composer4.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifier$iv);
                                    Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!($composer4.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer4.startReusableNode();
                                    if ($composer4.getInserting()) {
                                        factory$iv$iv$iv2 = factory$iv$iv$iv3;
                                        $composer4.createNode(factory$iv$iv$iv2);
                                    } else {
                                        factory$iv$iv$iv2 = factory$iv$iv$iv3;
                                        $composer4.useNode();
                                    }
                                    Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer4);
                                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                    Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv);
                                    }
                                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                                    int i2 = ($changed$iv$iv$iv >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                    ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                                    int i3 = ((6 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer4, 1524020613, "C:BackupAndRestoreScreen.kt#dyv0on");
                                    $composer4.startReplaceGroup(-1197763817);
                                    ComposerKt.sourceInformation($composer4, "*1315@61804L11,1315@61746L76");
                                    Iterable $this$forEach$iv = iterable;
                                    int $i$f$forEach = 0;
                                    for (Object element$iv2 : $this$forEach$iv) {
                                        String it8 = (String) element$iv2;
                                        ImageVector errorOutline = ErrorOutlineKt.getErrorOutline(Icons.Outlined.INSTANCE);
                                        Iterable $this$forEach$iv2 = $this$forEach$iv;
                                        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
                                        int $i$f$forEach2 = $i$f$forEach;
                                        int $i$f$forEach3 = MaterialTheme.$stable;
                                        BackupAndRestoreScreenKt.m33ReportLineXOJAsU(it8, errorOutline, materialTheme.getColorScheme($composer4, $i$f$forEach3).getError-0d7_KjU(), $composer4, 0);
                                        $this$forEach$iv = $this$forEach$iv2;
                                        $i$f$forEach = $i$f$forEach2;
                                    }
                                    $composer4.endReplaceGroup();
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
                        }, $composer3, 54), $composer3, 3072, 6);
                    }
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(601551260);
                    ComposerKt.sourceInformation($composer3, "1322@61949L46,1323@62018L53,1324@62083L201,1321@61911L373");
                    if (!notices.isEmpty()) {
                        SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.backup_report_notices, $composer3, 0), StringResources_androidKt.stringResource(R.string.backup_report_notices_footer, $composer3, 0), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(1062283462, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt.RestoreReport.3
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope $this$SettingsSection, Composer $composer4, int $changed2) {
                                Function0 factory$iv$iv$iv2;
                                Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                                ComposerKt.sourceInformation($composer4, "C1325@62097L177:BackupAndRestoreScreen.kt#dyv0on");
                                if (($changed2 & 17) != 16 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1062283462, $changed2, -1, "com.openminis.app.ui.settings.backup.RestoreReport.<anonymous> (BackupAndRestoreScreen.kt:1325)");
                                    }
                                    Modifier modifier$iv = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16));
                                    Iterable iterable = notices;
                                    ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                                    Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                                    MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer4, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                                    int $changed$iv$iv = (6 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                                    CompositionLocalMap localMap$iv$iv = $composer4.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifier$iv);
                                    Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!($composer4.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer4.startReusableNode();
                                    if ($composer4.getInserting()) {
                                        factory$iv$iv$iv2 = factory$iv$iv$iv3;
                                        $composer4.createNode(factory$iv$iv$iv2);
                                    } else {
                                        factory$iv$iv$iv2 = factory$iv$iv$iv3;
                                        $composer4.useNode();
                                    }
                                    Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer4);
                                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                    Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv);
                                    }
                                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                                    int i2 = ($changed$iv$iv$iv >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                    ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                                    int i3 = ((6 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer4, 1524454551, "C1326@62159L19:BackupAndRestoreScreen.kt#dyv0on");
                                    long amber = BackupAndRestoreScreenKt.reportNoticeColor($composer4, 0);
                                    $composer4.startReplaceGroup(-1197748300);
                                    ComposerKt.sourceInformation($composer4, "*1327@62213L45");
                                    Iterable $this$forEach$iv = iterable;
                                    for (Object element$iv2 : $this$forEach$iv) {
                                        String it8 = (String) element$iv2;
                                        BackupAndRestoreScreenKt.m33ReportLineXOJAsU(it8, WarningKt.getWarning(Icons.Outlined.INSTANCE), amber, $composer4, 0);
                                    }
                                    $composer4.endReplaceGroup();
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
                        }, $composer3, 54), $composer3, 3072, 4);
                    }
                    $composer3.endReplaceGroup();
                    Iterable $this$firstOrNull$iv = report.getCategories();
                    Iterator it8 = $this$firstOrNull$iv.iterator();
                    do {
                        if (it8.hasNext()) {
                            element$iv = it8.next();
                            it = (BackupImporter.CategoryReport) element$iv;
                        } else {
                            element$iv = restoreCredentialsNotice;
                        }
                        prov = (BackupImporter.CategoryReport) element$iv;
                        if (prov != null) {
                            restoreCredentialsNotice2 = RestoreReportIssuesKt.restoreCredentialsNotice(prov);
                        } else {
                            restoreCredentialsNotice2 = restoreCredentialsNotice;
                        }
                        credentials = restoreCredentialsNotice2;
                        $composer3.startReplaceGroup(601572828);
                        ComposerKt.sourceInformation($composer3, "1346@63019L32");
                        if (prov != null && credentials != null) {
                            switch (WhenMappings.$EnumSwitchMapping$2[credentials.ordinal()]) {
                                case 1:
                                    $composer3.startReplaceGroup(601577101);
                                    ComposerKt.sourceInformation($composer3, "1340@62693L80");
                                    String strStringResource2 = StringResources_androidKt.stringResource(R.string.backup_restore_creds_restored, new Object[]{Integer.valueOf(prov.getCredentialsRestored())}, $composer3, 0);
                                    $composer3.endReplaceGroup();
                                    msg = strStringResource2;
                                    break;
                                case 2:
                                    $composer3.startReplaceGroup(601581615);
                                    ComposerKt.sourceInformation($composer3, "1342@62835L50");
                                    String strStringResource3 = StringResources_androidKt.stringResource(R.string.backup_restore_creds_kept, $composer3, 0);
                                    $composer3.endReplaceGroup();
                                    msg = strStringResource3;
                                    break;
                                case 3:
                                    $composer3.startReplaceGroup(601585543);
                                    ComposerKt.sourceInformation($composer3, "1344@62958L42");
                                    String strStringResource4 = StringResources_androidKt.stringResource(R.string.backup_creds_none, $composer3, 0);
                                    $composer3.endReplaceGroup();
                                    msg = strStringResource4;
                                    break;
                                default:
                                    $composer3.startReplaceGroup(601574672);
                                    $composer3.endReplaceGroup();
                                    throw new NoWhenBranchMatchedException();
                            }
                            SettingsComponentsKt.SettingsSection((String) null, msg, (Modifier) null, ComposableSingletons$BackupAndRestoreScreenKt.INSTANCE.m88getLambda8$app_githubDebug(), $composer3, 3072, 5);
                        }
                        $composer3.endReplaceGroup();
                        Modifier modifier$iv = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16));
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                        int $changed$iv$iv = (6 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                        factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            $composer3.createNode(factory$iv$iv$iv);
                        } else {
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                        int i2 = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                        int i3 = ((6 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -193540285, "C1350@63105L132:BackupAndRestoreScreen.kt#dyv0on");
                        $composer2 = $composer3;
                        MinisButtonKt.MinisButton(function0, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$BackupAndRestoreScreenKt.INSTANCE.m89getLambda9$app_githubDebug(), $composer3, (($dirty2 >> 3) & 14) | 805306416, 508);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } while (!Intrinsics.areEqual(it.getCategory(), BackupCategory.PROVIDERS.getKey()));
                    prov = (BackupImporter.CategoryReport) element$iv;
                    if (prov != null) {
                        restoreCredentialsNotice2 = RestoreReportIssuesKt.restoreCredentialsNotice(prov);
                    } else {
                        restoreCredentialsNotice2 = restoreCredentialsNotice;
                    }
                    credentials = restoreCredentialsNotice2;
                    $composer3.startReplaceGroup(601572828);
                    ComposerKt.sourceInformation($composer3, "1346@63019L32");
                    if (prov != null) {
                        switch (WhenMappings.$EnumSwitchMapping$2[credentials.ordinal()]) {
                            case 1:
                                $composer3.startReplaceGroup(601577101);
                                ComposerKt.sourceInformation($composer3, "1340@62693L80");
                                String strStringResource5 = StringResources_androidKt.stringResource(R.string.backup_restore_creds_restored, new Object[]{Integer.valueOf(prov.getCredentialsRestored())}, $composer3, 0);
                                $composer3.endReplaceGroup();
                                msg = strStringResource5;
                                break;
                            case 2:
                                $composer3.startReplaceGroup(601581615);
                                ComposerKt.sourceInformation($composer3, "1342@62835L50");
                                String strStringResource6 = StringResources_androidKt.stringResource(R.string.backup_restore_creds_kept, $composer3, 0);
                                $composer3.endReplaceGroup();
                                msg = strStringResource6;
                                break;
                            case 3:
                                $composer3.startReplaceGroup(601585543);
                                ComposerKt.sourceInformation($composer3, "1344@62958L42");
                                String strStringResource7 = StringResources_androidKt.stringResource(R.string.backup_creds_none, $composer3, 0);
                                $composer3.endReplaceGroup();
                                msg = strStringResource7;
                                break;
                            default:
                                $composer3.startReplaceGroup(601574672);
                                $composer3.endReplaceGroup();
                                throw new NoWhenBranchMatchedException();
                        }
                        SettingsComponentsKt.SettingsSection((String) null, msg, (Modifier) null, ComposableSingletons$BackupAndRestoreScreenKt.INSTANCE.m88getLambda8$app_githubDebug(), $composer3, 3072, 5);
                    }
                    $composer3.endReplaceGroup();
                    Modifier modifier$iv2 = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                    int $changed$iv$iv2 = (6 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                    factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        $composer3.createNode(factory$iv$iv$iv);
                    } else {
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                    int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                    int i5 = ((6 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -193540285, "C1350@63105L132:BackupAndRestoreScreen.kt#dyv0on");
                    $composer2 = $composer3;
                    MinisButtonKt.MinisButton(function0, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$BackupAndRestoreScreenKt.INSTANCE.m89getLambda9$app_githubDebug(), $composer3, (($dirty2 >> 3) & 14) | 805306416, 508);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda33
                public final Object invoke(Object obj, Object obj2) {
                    return BackupAndRestoreScreenKt.RestoreReport$lambda$139(report, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void DestinationsSection(final List<RcloneRemoteStore.Remote> list, final boolean enabled, final Function0<Unit> function0, final Function2<? super String, ? super Boolean, Unit> function2, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1906334682);
        ComposerKt.sourceInformation($composer2, "C(DestinationsSection)1376@64064L52,1377@64135L161,1381@64304L760,1375@64030L1034:BackupAndRestoreScreen.kt#dyv0on");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(enabled) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) != 1170 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1906334682, $dirty2, -1, "com.openminis.app.ui.settings.backup.DestinationsSection (BackupAndRestoreScreen.kt:1374)");
            }
            SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.backup_section_destinations, $composer2, 0), StringResources_androidKt.stringResource(list.isEmpty() ? R.string.backup_destinations_empty_footer : R.string.backup_destinations_footer, $composer2, 0), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-1196580546, true, new AnonymousClass1(list, enabled, function0, function2), $composer2, 54), $composer2, 3072, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda43
                public final Object invoke(Object obj, Object obj2) {
                    return BackupAndRestoreScreenKt.DestinationsSection$lambda$140(list, enabled, function0, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$DestinationsSection$1, reason: invalid class name */
    /* JADX INFO: compiled from: BackupAndRestoreScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ List<RcloneRemoteStore.Remote> $destinations;
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ Function0<Unit> $onManage;
        final /* synthetic */ Function2<String, Boolean, Unit> $onToggle;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(List<RcloneRemoteStore.Remote> list, boolean z, Function0<Unit> function0, Function2<? super String, ? super Boolean, Unit> function2) {
            this.$destinations = list;
            this.$enabled = z;
            this.$onManage = function0;
            this.$onToggle = function2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
            ComposerKt.sourceInformation($composer, "C1396@64900L51,1393@64767L291:BackupAndRestoreScreen.kt#dyv0on");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1196580546, $changed, -1, "com.openminis.app.ui.settings.backup.DestinationsSection.<anonymous> (BackupAndRestoreScreen.kt:1382)");
                }
                $composer.startReplaceGroup(-1057554231);
                ComposerKt.sourceInformation($composer, "*1386@64470L35,1383@64359L197");
                Iterable $this$forEach$iv = this.$destinations;
                boolean z = this.$enabled;
                final Function2<String, Boolean, Unit> function2 = this.$onToggle;
                Function0<Unit> function0 = this.$onManage;
                for (Object element$iv : $this$forEach$iv) {
                    final RcloneRemoteStore.Remote remote = (RcloneRemoteStore.Remote) element$iv;
                    $composer.startReplaceGroup(1310960860);
                    ComposerKt.sourceInformation($composer, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                    boolean invalid$iv = $composer.changed(function2) | $composer.changedInstance(remote);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$DestinationsSection$1$$ExternalSyntheticLambda0
                            public final Object invoke(Object obj) {
                                return BackupAndRestoreScreenKt.AnonymousClass1.invoke$lambda$2$lambda$1$lambda$0(function2, remote, ((Boolean) obj).booleanValue());
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    BackupAndRestoreScreenKt.DestinationRow(remote, z, (Function1) it$iv, function0, $composer, 0);
                }
                $composer.endReplaceGroup();
                BackupAndRestoreScreenKt.m34RestoreSourceRowY2L_72g(AddKt.getAdd(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.getOk-0d7_KjU(), StringResources_androidKt.stringResource(R.string.backup_manage_destinations, $composer, 0), this.$enabled, this.$onManage, false, null, null, $composer, 196608, 192);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function2 $onToggle, RcloneRemoteStore.Remote $remote, boolean on) {
            $onToggle.invoke($remote.getName(), Boolean.valueOf(on));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x0446  */
    /* JADX WARN: Code duplicated, block: B:101:0x044c  */
    /* JADX WARN: Code duplicated, block: B:104:0x047f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0495 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:112:0x05af  */
    /* JADX WARN: Code duplicated, block: B:115:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:116:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:119:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:123:0x0608 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:128:0x06b1  */
    /* JADX WARN: Code duplicated, block: B:131:0x07f2  */
    /* JADX WARN: Code duplicated, block: B:78:0x0243  */
    /* JADX WARN: Code duplicated, block: B:79:0x0271  */
    /* JADX WARN: Code duplicated, block: B:82:0x0306  */
    /* JADX WARN: Code duplicated, block: B:85:0x0312  */
    /* JADX WARN: Code duplicated, block: B:86:0x0318  */
    /* JADX WARN: Code duplicated, block: B:89:0x0349  */
    /* JADX WARN: Code duplicated, block: B:92:0x035c  */
    /* JADX WARN: Code duplicated, block: B:93:0x035f  */
    /* JADX WARN: Code duplicated, block: B:97:0x043a  */
    public static final void DestinationRow(final RcloneRemoteStore.Remote remote, final boolean enabled, final Function1<? super Boolean, Unit> function1, final Function0<Unit> function0, Composer $composer, final int $changed) {
        ImageVector icon;
        Alignment.Horizontal horizontalAlignment$iv;
        Modifier modifier;
        MeasurePolicy measurePolicy$iv;
        int compositeKeyHash$iv$iv;
        CompositionLocalMap localMap$iv$iv;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        MeasurePolicy measurePolicy$iv2;
        CompositionLocalMap localMap$iv$iv2;
        int compositeKeyHash$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Function0 factory$iv$iv$iv4;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        int compositeKeyHash$iv$iv3;
        Function0 factory$iv$iv$iv5;
        Function0 factory$iv$iv$iv6;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        String upperCase;
        Composer $composer2 = $composer.startRestartGroup(-1426825253);
        ComposerKt.sourceInformation($composer2, "C(DestinationRow)P(3!1,2)1436@66470L2017:BackupAndRestoreScreen.kt#dyv0on");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(remote) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(enabled) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) != 1170 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1426825253, $dirty2, -1, "com.openminis.app.ui.settings.backup.DestinationRow (BackupAndRestoreScreen.kt:1420)");
            }
            boolean isLocal = RcloneRemoteStore.Companion.isLocalFolder(remote.getBackend());
            if (isLocal) {
                icon = FolderKt.getFolder(Icons.Outlined.INSTANCE);
            } else if (Intrinsics.areEqual(remote.getBackend(), "smb")) {
                icon = DnsKt.getDns(Icons.Outlined.INSTANCE);
            } else if (Intrinsics.areEqual(remote.getBackend(), "webdav")) {
                icon = CloudKt.getCloud(Icons.Outlined.INSTANCE);
            } else if (Intrinsics.areEqual(remote.getBackend(), "sftp")) {
                icon = TerminalKt.getTerminal(Icons.Outlined.INSTANCE);
            } else if (Intrinsics.areEqual(remote.getBackend(), "s3")) {
                icon = StorageKt.getStorage(Icons.Outlined.INSTANCE);
            } else {
                icon = Intrinsics.areEqual(remote.getBackend(), "ftp") ? SwapVertKt.getSwapVert(Icons.Outlined.INSTANCE) : CloudKt.getCloud(Icons.Outlined.INSTANCE);
            }
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv2, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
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
                $composer2.createNode(factory$iv$iv$iv7);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                horizontalAlignment$iv = horizontalAlignment$iv2;
            } else {
                horizontalAlignment$iv = horizontalAlignment$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i2 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1928234615, "C1437@66487L1826,1479@68443L11,1477@68322L159:BackupAndRestoreScreen.kt#dyv0on");
                Modifier modifier2 = SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(56), 0.0f, 2, (Object) null);
                if (enabled) {
                    modifier = ClickableKt.clickable-oSLSa3U$default(Modifier.Companion, false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null);
                } else {
                    modifier = Modifier.Companion;
                }
                Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(modifier2.then(modifier), Dp.constructor-impl(14), Dp.constructor-impl(12));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart((Composer) r18, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, (Composer) r18, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv2 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart((Composer) r18, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer) r18, 0));
                localMap$iv$iv = r18.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer) r18, modifier$iv2);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart((Composer) r18, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(r18.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                r18.startReusableNode();
                if (r18.getInserting()) {
                    factory$iv$iv$iv2 = factory$iv$iv$iv;
                    $composer2.createNode(factory$iv$iv$iv2);
                } else {
                    factory$iv$iv$iv2 = factory$iv$iv$iv;
                    r18.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer) r18);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    measurePolicy$iv2 = measurePolicy$iv;
                    localMap$iv$iv2 = localMap$iv$iv;
                } else {
                    measurePolicy$iv2 = measurePolicy$iv;
                    localMap$iv$iv2 = localMap$iv$iv;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                    int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart((Composer) r18, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i4 = ((384 >> 6) & 112) | 6;
                    RowScope $this$DestinationRow_u24lambda_u24144_u24lambda_u24143 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart((Composer) r18, 1124763517, "C1447@66968L303,1453@67284L29,1454@67326L836,1474@68175L28,1475@68216L87:BackupAndRestoreScreen.kt#dyv0on");
                    Modifier modifier$iv3 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30)), OmegaTokens.INSTANCE.getAccent-0d7_KjU(), RoundedCornerShapeKt.getCircleShape());
                    Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                    ComposerKt.sourceInformationMarkerStart((Composer) r18, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                    int $changed$iv$iv3 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart((Composer) r18, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer) r18, 0));
                    CompositionLocalMap localMap$iv$iv4 = r18.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer) r18, modifier$iv3);
                    factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart((Composer) r18, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(r18.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    r18.startReusableNode();
                    if (r18.getInserting()) {
                        factory$iv$iv$iv4 = factory$iv$iv$iv3;
                        r18.createNode(factory$iv$iv$iv4);
                    } else {
                        factory$iv$iv$iv4 = factory$iv$iv$iv3;
                        r18.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer) r18);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv3);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                    int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart((Composer) r18, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope = BoxScopeInstance.INSTANCE;
                    int i6 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart((Composer) r18, -22003653, "C1451@67167L90:BackupAndRestoreScreen.kt#dyv0on");
                    IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17)), Color.Companion.getWhite-0d7_KjU(), (Composer) r18, 3504, 0);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                    r18.endNode();
                    ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), (Composer) r18, 6);
                    Modifier modifier$iv4 = RowScope.weight$default($this$DestinationRow_u24lambda_u24144_u24lambda_u24143, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart((Composer) r18, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                    MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, Alignment.Companion.getStart(), (Composer) r18, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv4 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart((Composer) r18, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer) r18, 0));
                    CompositionLocalMap localMap$iv$iv5 = r18.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier((Composer) r18, modifier$iv4);
                    factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                    int $i$f$Column = $changed$iv$iv4 << 6;
                    int $changed$iv$iv$iv4 = ($i$f$Column & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart((Composer) r18, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(r18.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    r18.startReusableNode();
                    if (r18.getInserting()) {
                        factory$iv$iv$iv6 = factory$iv$iv$iv5;
                        r18.createNode(factory$iv$iv$iv6);
                    } else {
                        factory$iv$iv$iv6 = factory$iv$iv$iv5;
                        r18.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl((Composer) r18);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv4);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                    int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart((Composer) r18, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                    int i8 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart((Composer) r18, -21779027, "C1457@67453L10,1455@67372L208,1462@67623L282,1468@67949L10,1469@68013L11,1461@67597L551:BackupAndRestoreScreen.kt#dyv0on");
                    TextKt.Text--4IGK_g(remote.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography((Composer) r18, MaterialTheme.$stable).getBodyLarge(), (Composer) r18, 0, 3120, 55294);
                    int i9 = R.string.backup_dest_row_subtitle;
                    r18.startReplaceGroup(-693428663);
                    ComposerKt.sourceInformation((Composer) r18, "1464@67735L54");
                    if (isLocal) {
                        upperCase = StringResources_androidKt.stringResource(R.string.backup_dest_kind_local_folder, (Composer) r18, 0);
                    } else {
                        upperCase = remote.getBackend().toUpperCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    }
                    r18.endReplaceGroup();
                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(i9, new Object[]{upperCase, remote.getPath()}, (Composer) r18, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme((Composer) r18, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography((Composer) r18, MaterialTheme.$stable).getBodySmall(), (Composer) r18, 0, 3120, 55290);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                    r18.endNode();
                    ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), (Composer) r18, 6);
                    SettingsComponentsKt.SettingsSwitch(remote.getEnabled(), function1, (Modifier) null, enabled, (SwitchColors) null, (Composer) r18, (($dirty2 >> 3) & 112) | (($dirty2 << 6) & 7168), 20);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                    r18.endNode();
                    ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(56), 0.0f, 0.0f, 0.0f, 14, (Object) null), Dp.constructor-impl((float) 0.5d)), MaterialTheme.INSTANCE.getColorScheme((Composer) r18, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), (Shape) null, 2, (Object) null), (Composer) r18, 0);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r18);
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
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i10 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart((Composer) r18, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i11 = ((384 >> 6) & 112) | 6;
                RowScope $this$DestinationRow_u24lambda_u24144_u24lambda_u24144 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart((Composer) r18, 1124763517, "C1447@66968L303,1453@67284L29,1454@67326L836,1474@68175L28,1475@68216L87:BackupAndRestoreScreen.kt#dyv0on");
                Modifier modifier$iv5 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30)), OmegaTokens.INSTANCE.getAccent-0d7_KjU(), RoundedCornerShapeKt.getCircleShape());
                Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart((Composer) r18, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                int $changed$iv$iv5 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart((Composer) r18, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer) r18, 0));
                CompositionLocalMap localMap$iv$iv6 = r18.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier((Composer) r18, modifier$iv5);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart((Composer) r18, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(r18.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                r18.startReusableNode();
                if (r18.getInserting()) {
                    factory$iv$iv$iv4 = factory$iv$iv$iv3;
                    r18.createNode(factory$iv$iv$iv4);
                } else {
                    factory$iv$iv$iv4 = factory$iv$iv$iv3;
                    r18.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer) r18);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv5);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                int i12 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart((Composer) r18, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                int i13 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart((Composer) r18, -22003653, "C1451@67167L90:BackupAndRestoreScreen.kt#dyv0on");
                IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17)), Color.Companion.getWhite-0d7_KjU(), (Composer) r18, 3504, 0);
                ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                r18.endNode();
                ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), (Composer) r18, 6);
                Modifier modifier$iv6 = RowScope.weight$default($this$DestinationRow_u24lambda_u24144_u24lambda_u24144, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart((Composer) r18, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, Alignment.Companion.getStart(), (Composer) r18, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv6 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart((Composer) r18, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer) r18, 0));
                CompositionLocalMap localMap$iv$iv7 = r18.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier((Composer) r18, modifier$iv6);
                factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $i$f$Column2 = $changed$iv$iv6 << 6;
                int $changed$iv$iv$iv6 = ($i$f$Column2 & 896) | 6;
                ComposerKt.sourceInformationMarkerStart((Composer) r18, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(r18.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                r18.startReusableNode();
                if (r18.getInserting()) {
                    factory$iv$iv$iv6 = factory$iv$iv$iv5;
                    r18.createNode(factory$iv$iv$iv6);
                } else {
                    factory$iv$iv$iv6 = factory$iv$iv$iv5;
                    r18.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl((Composer) r18);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv6);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                int i14 = ($changed$iv$iv$iv6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart((Composer) r18, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                int i15 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart((Composer) r18, -21779027, "C1457@67453L10,1455@67372L208,1462@67623L282,1468@67949L10,1469@68013L11,1461@67597L551:BackupAndRestoreScreen.kt#dyv0on");
                TextKt.Text--4IGK_g(remote.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography((Composer) r18, MaterialTheme.$stable).getBodyLarge(), (Composer) r18, 0, 3120, 55294);
                int i16 = R.string.backup_dest_row_subtitle;
                r18.startReplaceGroup(-693428663);
                ComposerKt.sourceInformation((Composer) r18, "1464@67735L54");
                if (isLocal) {
                    upperCase = StringResources_androidKt.stringResource(R.string.backup_dest_kind_local_folder, (Composer) r18, 0);
                } else {
                    upperCase = remote.getBackend().toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                }
                r18.endReplaceGroup();
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(i16, new Object[]{upperCase, remote.getPath()}, (Composer) r18, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme((Composer) r18, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography((Composer) r18, MaterialTheme.$stable).getBodySmall(), (Composer) r18, 0, 3120, 55290);
                ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                r18.endNode();
                ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), (Composer) r18, 6);
                SettingsComponentsKt.SettingsSwitch(remote.getEnabled(), function1, (Modifier) null, enabled, (SwitchColors) null, (Composer) r18, (($dirty2 >> 3) & 112) | (($dirty2 << 6) & 7168), 20);
                ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                r18.endNode();
                ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(56), 0.0f, 0.0f, 0.0f, 14, (Object) null), Dp.constructor-impl((float) 0.5d)), MaterialTheme.INSTANCE.getColorScheme((Composer) r18, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), (Shape) null, 2, (Object) null), (Composer) r18, 0);
                ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i17 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
            int i18 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1928234615, "C1437@66487L1826,1479@68443L11,1477@68322L159:BackupAndRestoreScreen.kt#dyv0on");
            Modifier modifier3 = SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(56), 0.0f, 2, (Object) null);
            if (enabled) {
                modifier = ClickableKt.clickable-oSLSa3U$default(Modifier.Companion, false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null);
            } else {
                modifier = Modifier.Companion;
            }
            Modifier modifier$iv7 = PaddingKt.padding-VpY3zN4(modifier3.then(modifier), Dp.constructor-impl(14), Dp.constructor-impl(12));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart((Composer) r18, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, (Composer) r18, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv7 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart((Composer) r18, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer) r18, 0));
            localMap$iv$iv = r18.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier((Composer) r18, modifier$iv7);
            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart((Composer) r18, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(r18.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            r18.startReusableNode();
            if (r18.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv;
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv;
                r18.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer) r18);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                measurePolicy$iv2 = measurePolicy$iv;
                localMap$iv$iv2 = localMap$iv$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                int i19 = ($changed$iv$iv$iv7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart((Composer) r18, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i110 = ((384 >> 6) & 112) | 6;
                RowScope $this$DestinationRow_u24lambda_u24144_u24lambda_u24145 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart((Composer) r18, 1124763517, "C1447@66968L303,1453@67284L29,1454@67326L836,1474@68175L28,1475@68216L87:BackupAndRestoreScreen.kt#dyv0on");
                Modifier modifier$iv8 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30)), OmegaTokens.INSTANCE.getAccent-0d7_KjU(), RoundedCornerShapeKt.getCircleShape());
                Alignment contentAlignment$iv3 = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart((Composer) r18, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv8 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                int $changed$iv$iv8 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart((Composer) r18, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer) r18, 0));
                CompositionLocalMap localMap$iv$iv8 = r18.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier((Composer) r18, modifier$iv8);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart((Composer) r18, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(r18.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                r18.startReusableNode();
                if (r18.getInserting()) {
                    factory$iv$iv$iv4 = factory$iv$iv$iv3;
                    r18.createNode(factory$iv$iv$iv4);
                } else {
                    factory$iv$iv$iv4 = factory$iv$iv$iv3;
                    r18.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer) r18);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv8 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv8);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                int i111 = ($changed$iv$iv$iv8 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart((Composer) r18, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                int i112 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart((Composer) r18, -22003653, "C1451@67167L90:BackupAndRestoreScreen.kt#dyv0on");
                IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17)), Color.Companion.getWhite-0d7_KjU(), (Composer) r18, 3504, 0);
                ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                r18.endNode();
                ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), (Composer) r18, 6);
                Modifier modifier$iv9 = RowScope.weight$default($this$DestinationRow_u24lambda_u24144_u24lambda_u24145, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart((Composer) r18, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv9 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, Alignment.Companion.getStart(), (Composer) r18, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv9 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart((Composer) r18, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer) r18, 0));
                CompositionLocalMap localMap$iv$iv9 = r18.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier((Composer) r18, modifier$iv9);
                factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $i$f$Column3 = $changed$iv$iv9 << 6;
                int $changed$iv$iv$iv9 = ($i$f$Column3 & 896) | 6;
                ComposerKt.sourceInformationMarkerStart((Composer) r18, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(r18.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                r18.startReusableNode();
                if (r18.getInserting()) {
                    factory$iv$iv$iv6 = factory$iv$iv$iv5;
                    r18.createNode(factory$iv$iv$iv6);
                } else {
                    factory$iv$iv$iv6 = factory$iv$iv$iv5;
                    r18.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl((Composer) r18);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv9 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv9);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                int i113 = ($changed$iv$iv$iv9 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart((Composer) r18, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope5 = ColumnScopeInstance.INSTANCE;
                int i114 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart((Composer) r18, -21779027, "C1457@67453L10,1455@67372L208,1462@67623L282,1468@67949L10,1469@68013L11,1461@67597L551:BackupAndRestoreScreen.kt#dyv0on");
                TextKt.Text--4IGK_g(remote.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography((Composer) r18, MaterialTheme.$stable).getBodyLarge(), (Composer) r18, 0, 3120, 55294);
                int i115 = R.string.backup_dest_row_subtitle;
                r18.startReplaceGroup(-693428663);
                ComposerKt.sourceInformation((Composer) r18, "1464@67735L54");
                if (isLocal) {
                    upperCase = StringResources_androidKt.stringResource(R.string.backup_dest_kind_local_folder, (Composer) r18, 0);
                } else {
                    upperCase = remote.getBackend().toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                }
                r18.endReplaceGroup();
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(i115, new Object[]{upperCase, remote.getPath()}, (Composer) r18, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme((Composer) r18, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography((Composer) r18, MaterialTheme.$stable).getBodySmall(), (Composer) r18, 0, 3120, 55290);
                ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                r18.endNode();
                ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), (Composer) r18, 6);
                SettingsComponentsKt.SettingsSwitch(remote.getEnabled(), function1, (Modifier) null, enabled, (SwitchColors) null, (Composer) r18, (($dirty2 >> 3) & 112) | (($dirty2 << 6) & 7168), 20);
                ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                r18.endNode();
                ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(56), 0.0f, 0.0f, 0.0f, 14, (Object) null), Dp.constructor-impl((float) 0.5d)), MaterialTheme.INSTANCE.getColorScheme((Composer) r18, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), (Shape) null, 2, (Object) null), (Composer) r18, 0);
                ComposerKt.sourceInformationMarkerEnd((Composer) r18);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                measurePolicy$iv2 = measurePolicy$iv;
                localMap$iv$iv2 = localMap$iv$iv;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv7);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
            int i116 = ($changed$iv$iv$iv7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart((Composer) r18, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i117 = ((384 >> 6) & 112) | 6;
            RowScope $this$DestinationRow_u24lambda_u24144_u24lambda_u24146 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart((Composer) r18, 1124763517, "C1447@66968L303,1453@67284L29,1454@67326L836,1474@68175L28,1475@68216L87:BackupAndRestoreScreen.kt#dyv0on");
            Modifier modifier$iv10 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30)), OmegaTokens.INSTANCE.getAccent-0d7_KjU(), RoundedCornerShapeKt.getCircleShape());
            Alignment contentAlignment$iv4 = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart((Composer) r18, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv10 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
            int $changed$iv$iv10 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart((Composer) r18, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer) r18, 0));
            CompositionLocalMap localMap$iv$iv10 = r18.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier((Composer) r18, modifier$iv10);
            factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart((Composer) r18, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(r18.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            r18.startReusableNode();
            if (r18.getInserting()) {
                factory$iv$iv$iv4 = factory$iv$iv$iv3;
                r18.createNode(factory$iv$iv$iv4);
            } else {
                factory$iv$iv$iv4 = factory$iv$iv$iv3;
                r18.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer) r18);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv10 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv10);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
            int i118 = ($changed$iv$iv$iv10 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart((Composer) r18, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
            int i119 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart((Composer) r18, -22003653, "C1451@67167L90:BackupAndRestoreScreen.kt#dyv0on");
            IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17)), Color.Companion.getWhite-0d7_KjU(), (Composer) r18, 3504, 0);
            ComposerKt.sourceInformationMarkerEnd((Composer) r18);
            ComposerKt.sourceInformationMarkerEnd((Composer) r18);
            r18.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer) r18);
            ComposerKt.sourceInformationMarkerEnd((Composer) r18);
            ComposerKt.sourceInformationMarkerEnd((Composer) r18);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), (Composer) r18, 6);
            Modifier modifier$iv11 = RowScope.weight$default($this$DestinationRow_u24lambda_u24144_u24lambda_u24146, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart((Composer) r18, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv11 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, Alignment.Companion.getStart(), (Composer) r18, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv11 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart((Composer) r18, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer) r18, 0));
            CompositionLocalMap localMap$iv$iv11 = r18.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier((Composer) r18, modifier$iv11);
            factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            int $i$f$Column4 = $changed$iv$iv11 << 6;
            int $changed$iv$iv$iv11 = ($i$f$Column4 & 896) | 6;
            ComposerKt.sourceInformationMarkerStart((Composer) r18, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(r18.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            r18.startReusableNode();
            if (r18.getInserting()) {
                factory$iv$iv$iv6 = factory$iv$iv$iv5;
                r18.createNode(factory$iv$iv$iv6);
            } else {
                factory$iv$iv$iv6 = factory$iv$iv$iv5;
                r18.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl((Composer) r18);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv11 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv11);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
            int i1110 = ($changed$iv$iv$iv11 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart((Composer) r18, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope6 = ColumnScopeInstance.INSTANCE;
            int i1111 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart((Composer) r18, -21779027, "C1457@67453L10,1455@67372L208,1462@67623L282,1468@67949L10,1469@68013L11,1461@67597L551:BackupAndRestoreScreen.kt#dyv0on");
            TextKt.Text--4IGK_g(remote.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography((Composer) r18, MaterialTheme.$stable).getBodyLarge(), (Composer) r18, 0, 3120, 55294);
            int i1112 = R.string.backup_dest_row_subtitle;
            r18.startReplaceGroup(-693428663);
            ComposerKt.sourceInformation((Composer) r18, "1464@67735L54");
            if (isLocal) {
                upperCase = StringResources_androidKt.stringResource(R.string.backup_dest_kind_local_folder, (Composer) r18, 0);
            } else {
                upperCase = remote.getBackend().toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            }
            r18.endReplaceGroup();
            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(i1112, new Object[]{upperCase, remote.getPath()}, (Composer) r18, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme((Composer) r18, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography((Composer) r18, MaterialTheme.$stable).getBodySmall(), (Composer) r18, 0, 3120, 55290);
            ComposerKt.sourceInformationMarkerEnd((Composer) r18);
            ComposerKt.sourceInformationMarkerEnd((Composer) r18);
            r18.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer) r18);
            ComposerKt.sourceInformationMarkerEnd((Composer) r18);
            ComposerKt.sourceInformationMarkerEnd((Composer) r18);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), (Composer) r18, 6);
            SettingsComponentsKt.SettingsSwitch(remote.getEnabled(), function1, (Modifier) null, enabled, (SwitchColors) null, (Composer) r18, (($dirty2 >> 3) & 112) | (($dirty2 << 6) & 7168), 20);
            ComposerKt.sourceInformationMarkerEnd((Composer) r18);
            ComposerKt.sourceInformationMarkerEnd((Composer) r18);
            r18.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer) r18);
            ComposerKt.sourceInformationMarkerEnd((Composer) r18);
            ComposerKt.sourceInformationMarkerEnd((Composer) r18);
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(56), 0.0f, 0.0f, 0.0f, 14, (Object) null), Dp.constructor-impl((float) 0.5d)), MaterialTheme.INSTANCE.getColorScheme((Composer) r18, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), (Shape) null, 2, (Object) null), (Composer) r18, 0);
            ComposerKt.sourceInformationMarkerEnd((Composer) r18);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda26
                public final Object invoke(Object obj, Object obj2) {
                    return BackupAndRestoreScreenKt.DestinationRow$lambda$145(remote, enabled, function1, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:49:0x0214  */
    /* JADX WARN: Code duplicated, block: B:52:0x0220  */
    /* JADX WARN: Code duplicated, block: B:53:0x0224  */
    /* JADX WARN: Code duplicated, block: B:56:0x0252  */
    /* JADX WARN: Code duplicated, block: B:59:0x0265  */
    /* JADX WARN: Code duplicated, block: B:60:0x0268  */
    /* JADX WARN: Code duplicated, block: B:64:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:67:0x0400  */
    public static final void DetailValueRow(final String label, final String value, boolean showDivider, Composer $composer, final int $changed) {
        CompositionLocalMap localMap$iv$iv;
        Modifier modifier$iv$iv;
        Modifier modifier$iv;
        int compositeKeyHash$iv$iv;
        CompositionLocalMap localMap$iv$iv2;
        Function0 factory$iv$iv$iv;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        CompositionLocalMap localMap$iv$iv3;
        Modifier modifier$iv$iv2;
        Composer $composer2;
        final boolean z;
        Composer $composer3 = $composer.startRestartGroup(148029980);
        ComposerKt.sourceInformation($composer3, "C(DetailValueRow)P(!1,2)1487@68652L755:BackupAndRestoreScreen.kt#dyv0on");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(value) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(showDivider) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(148029980, $dirty2, -1, "com.openminis.app.ui.settings.backup.DetailValueRow (BackupAndRestoreScreen.kt:1486)");
            }
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv2 = Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv2);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                localMap$iv$iv = localMap$iv$iv4;
                modifier$iv$iv = modifier$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i2 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -672614647, "C1488@68669L511:BackupAndRestoreScreen.kt#dyv0on");
                modifier$iv = PaddingKt.padding-VpY3zN4(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(56), 0.0f, 2, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(12));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv2 = (390 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    $composer3.createNode(factory$iv$iv$iv);
                } else {
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    localMap$iv$iv3 = localMap$iv$iv2;
                    modifier$iv$iv2 = modifier$iv;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                    int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i4 = ((390 >> 6) & 112) | 6;
                    RowScope $this$DetailValueRow_u24lambda_u24147_u24lambda_u24146 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, -464132273, "C1493@68925L10,1493@68891L55,1494@68959L27,1497@69066L10,1498@69127L11,1495@68999L171:BackupAndRestoreScreen.kt#dyv0on");
                    $composer2 = $composer3;
                    TextKt.Text--4IGK_g(label, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, $dirty2 & 14, 0, 65534);
                    SpacerKt.Spacer(RowScope.weight$default($this$DetailValueRow_u24lambda_u24147_u24lambda_u24146, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer3, 0);
                    TextKt.Text--4IGK_g(value, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, ($dirty2 >> 3) & 14, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(809602866);
                    ComposerKt.sourceInformation($composer3, "1504@69349L11,1502@69220L171");
                    z = showDivider;
                    if (z) {
                        BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(14), 0.0f, 0.0f, 0.0f, 14, (Object) null), Dp.constructor-impl((float) 0.5d)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), (Shape) null, 2, (Object) null), $composer3, 0);
                    }
                    $composer3.endReplaceGroup();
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
                    localMap$iv$iv3 = localMap$iv$iv2;
                    modifier$iv$iv2 = modifier$iv;
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i6 = ((390 >> 6) & 112) | 6;
                RowScope $this$DetailValueRow_u24lambda_u24147_u24lambda_u24147 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -464132273, "C1493@68925L10,1493@68891L55,1494@68959L27,1497@69066L10,1498@69127L11,1495@68999L171:BackupAndRestoreScreen.kt#dyv0on");
                $composer2 = $composer3;
                TextKt.Text--4IGK_g(label, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, $dirty2 & 14, 0, 65534);
                SpacerKt.Spacer(RowScope.weight$default($this$DetailValueRow_u24lambda_u24147_u24lambda_u24147, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer3, 0);
                TextKt.Text--4IGK_g(value, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, ($dirty2 >> 3) & 14, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(809602866);
                ComposerKt.sourceInformation($composer3, "1504@69349L11,1502@69220L171");
                z = showDivider;
                if (z) {
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(14), 0.0f, 0.0f, 0.0f, 14, (Object) null), Dp.constructor-impl((float) 0.5d)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), (Shape) null, 2, (Object) null), $composer3, 0);
                }
                $composer3.endReplaceGroup();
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
                localMap$iv$iv = localMap$iv$iv4;
                modifier$iv$iv = modifier$iv2;
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i7 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            int i8 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -672614647, "C1488@68669L511:BackupAndRestoreScreen.kt#dyv0on");
            modifier$iv = PaddingKt.padding-VpY3zN4(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(56), 0.0f, 2, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(12));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv3 = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv);
            } else {
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                localMap$iv$iv3 = localMap$iv$iv2;
                modifier$iv$iv2 = modifier$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                int i9 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i10 = ((390 >> 6) & 112) | 6;
                RowScope $this$DetailValueRow_u24lambda_u24147_u24lambda_u24148 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -464132273, "C1493@68925L10,1493@68891L55,1494@68959L27,1497@69066L10,1498@69127L11,1495@68999L171:BackupAndRestoreScreen.kt#dyv0on");
                $composer2 = $composer3;
                TextKt.Text--4IGK_g(label, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, $dirty2 & 14, 0, 65534);
                SpacerKt.Spacer(RowScope.weight$default($this$DetailValueRow_u24lambda_u24147_u24lambda_u24148, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer3, 0);
                TextKt.Text--4IGK_g(value, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, ($dirty2 >> 3) & 14, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(809602866);
                ComposerKt.sourceInformation($composer3, "1504@69349L11,1502@69220L171");
                z = showDivider;
                if (z) {
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(14), 0.0f, 0.0f, 0.0f, 14, (Object) null), Dp.constructor-impl((float) 0.5d)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), (Shape) null, 2, (Object) null), $composer3, 0);
                }
                $composer3.endReplaceGroup();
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
                localMap$iv$iv3 = localMap$iv$iv2;
                modifier$iv$iv2 = modifier$iv;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            int i11 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i12 = ((390 >> 6) & 112) | 6;
            RowScope $this$DetailValueRow_u24lambda_u24147_u24lambda_u24149 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -464132273, "C1493@68925L10,1493@68891L55,1494@68959L27,1497@69066L10,1498@69127L11,1495@68999L171:BackupAndRestoreScreen.kt#dyv0on");
            $composer2 = $composer3;
            TextKt.Text--4IGK_g(label, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, $dirty2 & 14, 0, 65534);
            SpacerKt.Spacer(RowScope.weight$default($this$DetailValueRow_u24lambda_u24147_u24lambda_u24149, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer3, 0);
            TextKt.Text--4IGK_g(value, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, ($dirty2 >> 3) & 14, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(809602866);
            ComposerKt.sourceInformation($composer3, "1504@69349L11,1502@69220L171");
            z = showDivider;
            if (z) {
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(14), 0.0f, 0.0f, 0.0f, 14, (Object) null), Dp.constructor-impl((float) 0.5d)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), (Shape) null, 2, (Object) null), $composer3, 0);
            }
            $composer3.endReplaceGroup();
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
            z = showDivider;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda18
                public final Object invoke(Object obj, Object obj2) {
                    return BackupAndRestoreScreenKt.DetailValueRow$lambda$148(label, value, z, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ResultDestinationRow(final BackupHistory.DestinationOutcome outcome, final boolean showDivider, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Composer $composer2 = $composer.startRestartGroup(-220499277);
        ComposerKt.sourceInformation($composer2, "C(ResultDestinationRow)1516@69598L1252:BackupAndRestoreScreen.kt#dyv0on");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(outcome) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(showDivider) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-220499277, $dirty, -1, "com.openminis.app.ui.settings.backup.ResultDestinationRow (BackupAndRestoreScreen.kt:1515)");
            }
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $i$f$Column = $changed$iv$iv << 6;
            int $changed$iv$iv$iv = ($i$f$Column & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv4;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv4;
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
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1153612151, "C1517@69615L1008:BackupAndRestoreScreen.kt#dyv0on");
            Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(56), 0.0f, 2, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(12));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv2 = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv5;
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv5;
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
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i4 = ((390 >> 6) & 112) | 6;
            RowScope $this$ResultDestinationRow_u24lambda_u24152_u24lambda_u24151 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -1444436657, "C1522@69837L322,1528@70172L29,1529@70214L399:BackupAndRestoreScreen.kt#dyv0on");
            IconKt.Icon-ww6aTOc(outcome.getSucceeded() ? CheckCircleKt.getCheckCircle(Icons.Outlined.INSTANCE) : WarningKt.getWarning(Icons.Outlined.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), outcome.getSucceeded() ? OmegaTokens.INSTANCE.getOk-0d7_KjU() : OmegaTokens.INSTANCE.getWarn-0d7_KjU(), $composer2, 432, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(HISTORY_COLLAPSED_COUNT)), $composer2, 6);
            Modifier modifier$iv3 = RowScope.weight$default($this$ResultDestinationRow_u24lambda_u24152_u24lambda_u24151, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            int $changed$iv$iv$iv3 = ((0 >> 3) & 14) | ((0 >> 3) & 112);
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, $changed$iv$iv$iv3);
            int $changed$iv$iv3 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
            Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv4 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv3 = factory$iv$iv$iv6;
                $composer2.createNode(factory$iv$iv$iv3);
            } else {
                factory$iv$iv$iv3 = factory$iv$iv$iv6;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            int i5 = ($changed$iv$iv$iv4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            int i6 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1647118181, "C1530@70301L10,1530@70260L63:BackupAndRestoreScreen.kt#dyv0on");
            TextKt.Text--4IGK_g(outcome.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, 0, 0, 65534);
            String it = outcome.getDetail();
            $composer2.startReplaceGroup(1715703806);
            ComposerKt.sourceInformation($composer2, "*1534@70462L10,1535@70530L11,1532@70382L199");
            if (it != null) {
                TextKt.Text--4IGK_g(it, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 0, 65530);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            $composer2.endReplaceGroup();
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
            $composer2.startReplaceGroup(1348291553);
            ComposerKt.sourceInformation($composer2, "1543@70792L11,1541@70663L171");
            if (showDivider) {
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(44), 0.0f, 0.0f, 0.0f, 14, (Object) null), Dp.constructor-impl((float) 0.5d)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), (Shape) null, 2, (Object) null), $composer2, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda15
                public final Object invoke(Object obj, Object obj2) {
                    return BackupAndRestoreScreenKt.ResultDestinationRow$lambda$153(outcome, showDivider, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void LocalExportActions(final boolean saving, final Function0<Unit> function0, final Function0<Unit> function1, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-1089460224);
        ComposerKt.sourceInformation($composer3, "C(LocalExportActions)P(2)1559@71143L836:BackupAndRestoreScreen.kt#dyv0on");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(saving) ? 4 : 2;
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
                ComposerKt.traceEventStart(-1089460224, $dirty2, -1, "com.openminis.app.ui.settings.backup.LocalExportActions (BackupAndRestoreScreen.kt:1558)");
            }
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
            Modifier modifier$iv$iv = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontal, verticalAlignment$iv, $composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i2 = ((54 >> 6) & 112) | 6;
            RowScope $this$LocalExportActions_u24lambda_u24154 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -38595308, "C1563@71288L355,1572@71652L321:BackupAndRestoreScreen.kt#dyv0on");
            $composer2 = $composer3;
            MinisButtonKt.MinisOutlinedButton(function0, RowScope.weight$default($this$LocalExportActions_u24lambda_u24154, Modifier.Companion, 1.0f, false, 2, (Object) null), !saving, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$BackupAndRestoreScreenKt.INSTANCE.m74getLambda10$app_githubDebug(), $composer3, (($dirty2 >> 3) & 14) | 805306368, 504);
            MinisButtonKt.MinisOutlinedButton(function1, RowScope.weight$default($this$LocalExportActions_u24lambda_u24154, Modifier.Companion, 1.0f, false, 2, (Object) null), false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$BackupAndRestoreScreenKt.INSTANCE.m75getLambda11$app_githubDebug(), $composer3, (($dirty2 >> 6) & 14) | 805306368, 508);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda14
                public final Object invoke(Object obj, Object obj2) {
                    return BackupAndRestoreScreenKt.LocalExportActions$lambda$155(saving, function0, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Pair<String, Boolean> saveStateLine(BackupRunController.SaveState state, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Pair<String, Boolean> pair;
        $composer.startReplaceGroup(632500500);
        ComposerKt.sourceInformation($composer, "C(saveStateLine):BackupAndRestoreScreen.kt#dyv0on");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(632500500, $changed, -1, "com.openminis.app.ui.settings.backup.saveStateLine (BackupAndRestoreScreen.kt:1587)");
        }
        if (state == null) {
            $composer.startReplaceGroup(1742417914);
            $composer.endReplaceGroup();
            pair = null;
        } else if (state instanceof BackupRunController.SaveState.Saving) {
            $composer.startReplaceGroup(1718777803);
            ComposerKt.sourceInformation($composer, "1590@72300L63");
            pair = TuplesKt.to(StringResources_androidKt.stringResource(R.string.backup_saving_to_device, new Object[]{Integer.valueOf(((BackupRunController.SaveState.Saving) state).getPercent())}, $composer, 0), false);
            $composer.endReplaceGroup();
        } else if (state instanceof BackupRunController.SaveState.Saved) {
            $composer.startReplaceGroup(1718782663);
            ComposerKt.sourceInformation($composer, "1592@72452L59");
            pair = TuplesKt.to(StringResources_androidKt.stringResource(R.string.backup_saved_to_device, new Object[]{((BackupRunController.SaveState.Saved) state).getName()}, $composer, 0), false);
            $composer.endReplaceGroup();
        } else {
            if (!(state instanceof BackupRunController.SaveState.Failed)) {
                $composer.startReplaceGroup(1718774628);
                $composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
            }
            $composer.startReplaceGroup(1718787429);
            ComposerKt.sourceInformation($composer, "1594@72601L58");
            pair = TuplesKt.to(StringResources_androidKt.stringResource(R.string.backup_save_failed, new Object[]{((BackupRunController.SaveState.Failed) state).getMessage()}, $composer, 0), true);
            $composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return pair;
    }

    private static final void shareBackupPackage(Context context, File file) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Uri uri = FileProvider.getUriForFile(context, context.getPackageName() + ".fileprovider", file);
            Intent send = new Intent("android.intent.action.SEND");
            send.setType("application/octet-stream");
            send.putExtra("android.intent.extra.STREAM", uri);
            send.putExtra("android.intent.extra.TITLE", file.getName());
            send.addFlags(1);
            Intent chooser = Intent.createChooser(send, file.getName());
            if (!(context instanceof Activity)) {
                chooser.addFlags(268435456);
            }
            context.startActivity(chooser);
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable it = Result.exceptionOrNull-impl(obj);
        if (it != null) {
            AppLogger.INSTANCE.error("BackupScreen", "[Backup] share failed: " + it.getMessage());
            Toast.makeText(context, context.getString(R.string.backup_share_failed), 0).show();
        }
    }

    private static final String backupResultFooter(BackupRunController.RunResult r, Composer $composer, int $changed) {
        int count$iv;
        $composer.startReplaceGroup(273461161);
        ComposerKt.sourceInformation($composer, "C(backupResultFooter)1646@75285L73:BackupAndRestoreScreen.kt#dyv0on");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(273461161, $changed, -1, "com.openminis.app.ui.settings.backup.backupResultFooter (BackupAndRestoreScreen.kt:1631)");
        }
        $composer.startReplaceGroup(-505028418);
        ComposerKt.sourceInformation($composer, "1636@74753L52");
        if (r.getDestinations().isEmpty()) {
            String it = r.getSavedAs();
            $composer.startReplaceGroup(-505026694);
            ComposerKt.sourceInformation($composer, "*1635@74684L51");
            String it2 = it == null ? null : StringResources_androidKt.stringResource(R.string.backup_saved_to_device, new Object[]{it}, $composer, 0);
            $composer.endReplaceGroup();
            if (it2 == null) {
                it2 = StringResources_androidKt.stringResource(R.string.backup_result_local_pending, $composer, 0);
            }
            $composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return it2;
        }
        $composer.endReplaceGroup();
        Iterable $this$count$iv = r.getDestinations();
        if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
            count$iv = 0;
        } else {
            count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                if (((BackupHistory.DestinationOutcome) element$iv).getSucceeded() && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int ok = count$iv;
        $composer.startReplaceGroup(-505015525);
        ComposerKt.sourceInformation($composer, "1642@75066L77");
        if (r.getLocalCopyRemoved()) {
            String strStringResource = StringResources_androidKt.stringResource(R.string.backup_result_delivered_cleaned, new Object[]{Integer.valueOf(r.getDestinations().size())}, $composer, 0);
            $composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return strStringResource;
        }
        $composer.endReplaceGroup();
        String strStringResource2 = StringResources_androidKt.stringResource(R.string.backup_result_delivered, new Object[]{Integer.valueOf(ok), Integer.valueOf(r.getDestinations().size())}, $composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return strStringResource2;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:104:0x01be  */
    /* JADX WARN: Code duplicated, block: B:105:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:108:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:111:0x0208  */
    /* JADX WARN: Code duplicated, block: B:112:0x020b  */
    /* JADX WARN: Code duplicated, block: B:116:0x0277  */
    /* JADX WARN: Code duplicated, block: B:117:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:120:0x0367  */
    /* JADX WARN: Code duplicated, block: B:123:0x0373  */
    /* JADX WARN: Code duplicated, block: B:124:0x0377  */
    /* JADX WARN: Code duplicated, block: B:127:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:130:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:131:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:135:0x048d  */
    /* JADX WARN: Code duplicated, block: B:138:0x0499  */
    /* JADX WARN: Code duplicated, block: B:139:0x049d  */
    /* JADX WARN: Code duplicated, block: B:142:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:145:0x04df  */
    /* JADX WARN: Code duplicated, block: B:146:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:150:0x062d  */
    /* JADX WARN: Code duplicated, block: B:153:0x0639  */
    /* JADX WARN: Code duplicated, block: B:154:0x063f  */
    /* JADX WARN: Code duplicated, block: B:157:0x0670  */
    /* JADX WARN: Code duplicated, block: B:161:0x0686 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:166:0x072c  */
    /* JADX WARN: Code duplicated, block: B:170:0x07a7  */
    /* JADX WARN: Code duplicated, block: B:173:0x07dd  */
    /* JADX WARN: Code duplicated, block: B:176:0x0858  */
    /* JADX WARN: Code duplicated, block: B:180:0x0862  */
    /* JADX WARN: Code duplicated, block: B:182:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:90:0x0116 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0118  */
    /* JADX WARN: Code duplicated, block: B:92:0x011c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0120  */
    /* JADX WARN: Code duplicated, block: B:95:0x0123  */
    /* JADX WARN: Code duplicated, block: B:98:0x012b  */
    /* JADX INFO: renamed from: RestoreSourceRow-Y2L_72g, reason: not valid java name */
    public static final void m34RestoreSourceRowY2L_72g(final ImageVector icon, final long iconColor, final String label, final boolean enabled, final Function0<Unit> function0, final boolean showDivider, String subtitle, Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed, final int i) {
        int i2;
        int i3;
        String str;
        int i4;
        int i5;
        int i6;
        String subtitle2;
        Function2<? super Composer, ? super Integer, Unit> function3;
        MeasurePolicy measurePolicy$iv;
        int compositeKeyHash$iv$iv;
        Function0 factory$iv$iv$iv;
        int i7;
        Function0 factory$iv$iv$iv2;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        MeasurePolicy measurePolicy$iv2;
        String str2;
        int i8;
        Modifier modifier;
        MeasurePolicy measurePolicy$iv3;
        int compositeKeyHash$iv$iv2;
        CompositionLocalMap localMap$iv$iv;
        Function0 factory$iv$iv$iv3;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        CompositionLocalMap localMap$iv$iv2;
        MeasurePolicy measurePolicy$iv4;
        MeasurePolicy measurePolicy$iv5;
        int compositeKeyHash$iv$iv3;
        Function0 factory$iv$iv$iv4;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        MeasurePolicy measurePolicy$iv6;
        boolean propagateMinConstraints$iv;
        int compositeKeyHash$iv$iv4;
        Function0 factory$iv$iv$iv5;
        Function0 factory$iv$iv$iv6;
        Composer $this$Layout_u24lambda_u240$iv$iv4;
        Function2<? super Composer, ? super Integer, Unit> function4;
        Function2<? super Composer, ? super Integer, Unit> function5;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Composer $composer2 = $composer.startRestartGroup(-1177485027);
        ComposerKt.sourceInformation($composer2, "C(RestoreSourceRow)P(1,2:c#ui.graphics.Color,3)1664@75933L1764:BackupAndRestoreScreen.kt#dyv0on");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(icon) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(iconColor) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(label) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(enabled) ? 2048 : 1024;
        }
        if ((i & 16) != 0) {
            $dirty |= 24576;
        } else if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        if ((i & 32) == 0) {
            if ((196608 & $changed) == 0) {
                i2 = $composer2.changed(showDivider) ? 131072 : 65536;
            }
            i3 = i & 64;
            if (i3 != 0) {
                $dirty |= 1572864;
                str = subtitle;
            } else if ((1572864 & $changed) == 0) {
                str = subtitle;
                if ($composer2.changed(str)) {
                    i4 = 1048576;
                } else {
                    i4 = 524288;
                }
                $dirty |= i4;
            } else {
                str = subtitle;
            }
            i5 = i & 128;
            if (i5 != 0) {
                $dirty |= 12582912;
            } else if (($changed & 12582912) != 0) {
                if ($composer2.changedInstance(function2)) {
                    i6 = 8388608;
                } else {
                    i6 = 4194304;
                }
                $dirty |= i6;
            }
            if (($dirty & 4793491) == 4793490 || !$composer2.getSkipping()) {
                if (i3 != 0) {
                    subtitle2 = null;
                } else {
                    subtitle2 = str;
                }
                if (i5 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1177485027, $dirty, -1, "com.openminis.app.ui.settings.backup.RestoreSourceRow (BackupAndRestoreScreen.kt:1663)");
                }
                ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier modifier$iv = Modifier.Companion;
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                i7 = $dirty;
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    factory$iv$iv$iv2 = factory$iv$iv$iv;
                    $composer2.createNode(factory$iv$iv$iv2);
                } else {
                    factory$iv$iv$iv2 = factory$iv$iv$iv;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    measurePolicy$iv2 = measurePolicy$iv;
                    str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                } else {
                    measurePolicy$iv2 = measurePolicy$iv;
                    str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                    int i9 = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                    int i10 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1792611135, "C1665@75950L1477:BackupAndRestoreScreen.kt#dyv0on");
                    Modifier modifier2 = SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(56), 0.0f, 2, (Object) null);
                    if (enabled) {
                        i8 = -1159599143;
                        modifier = ClickableKt.clickable-oSLSa3U$default(Modifier.Companion, false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null);
                    } else {
                        i8 = -1159599143;
                        modifier = Modifier.Companion;
                    }
                    Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(modifier2.then(modifier), Dp.constructor-impl(14), Dp.constructor-impl(12));
                    Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                    measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv2 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, i8, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                    factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                    String str3 = str2;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str3);
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv3);
                    } else {
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        localMap$iv$iv2 = localMap$iv$iv;
                        measurePolicy$iv4 = measurePolicy$iv3;
                    } else {
                        localMap$iv$iv2 = localMap$iv$iv;
                        measurePolicy$iv4 = measurePolicy$iv3;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                        int i11 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i12 = ((384 >> 6) & 112) | 6;
                        RowScope $this$RestoreSourceRow_Y2L_72g_u24lambda_u24165_u24lambda_u24164 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1777708108, "C1673@76294L278,1679@76585L29,1680@76627L759:BackupAndRestoreScreen.kt#dyv0on");
                        Modifier modifier$iv3 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30)), iconColor, RoundedCornerShapeKt.getCircleShape());
                        Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                        int $changed$iv$iv3 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                        factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str3);
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(factory$iv$iv$iv4);
                        } else {
                            $composer2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                            measurePolicy$iv6 = measurePolicy$iv5;
                            propagateMinConstraints$iv = false;
                        } else {
                            measurePolicy$iv6 = measurePolicy$iv5;
                            propagateMinConstraints$iv = false;
                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                            int i13 = ($changed$iv$iv$iv3 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScope boxScope = BoxScopeInstance.INSTANCE;
                            int i14 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1118855850, "C1677@76468L90:BackupAndRestoreScreen.kt#dyv0on");
                            IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17)), Color.Companion.getWhite-0d7_KjU(), $composer2, (i7 & 14) | 3504, 0);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer2, 6);
                            Modifier modifier$iv4 = RowScope.weight$default($this$RestoreSourceRow_Y2L_72g_u24lambda_u24165_u24lambda_u24164, Modifier.Companion, 1.0f, false, 2, (Object) null);
                            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                            MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                            int $changed$iv$iv4 = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                            CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
                            factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str3);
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
                            $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv4);
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                            int i15 = ($changed$iv$iv$iv4 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                            int i16 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1118633611, "C1683@76748L10,1684@76812L11,1681@76673L177:BackupAndRestoreScreen.kt#dyv0on");
                            TextKt.Text--4IGK_g(label, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, (i7 >> 6) & 14, 0, 65530);
                            $composer2.startReplaceGroup(1349399340);
                            ComposerKt.sourceInformation($composer2, "*1691@77133L10,1692@77201L11,1689@77053L301");
                            if (subtitle2 != null) {
                                String it = subtitle2;
                                TextKt.Text--4IGK_g(it, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 3120, 55290);
                                Unit unit = Unit.INSTANCE;
                                Unit unit2 = Unit.INSTANCE;
                            }
                            $composer2.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.startReplaceGroup(334474652);
                            ComposerKt.sourceInformation($composer2, "1698@77409L8");
                            function4 = function3;
                            if (function4 != null) {
                                function4.invoke($composer2, Integer.valueOf((i7 >> 21) & 14));
                                Unit unit3 = Unit.INSTANCE;
                            }
                            $composer2.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.startReplaceGroup(-334874764);
                            ComposerKt.sourceInformation($composer2, "1703@77620L11,1701@77467L214");
                            if (showDivider) {
                                BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, Dp.constructor-impl(14), 0.0f, HISTORY_COLLAPSED_COUNT, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer2, 0);
                            }
                            $composer2.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            r24.endNode();
                            ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                            ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                            ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            function5 = function4;
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                        int i17 = ($changed$iv$iv$iv3 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                        int i18 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1118855850, "C1677@76468L90:BackupAndRestoreScreen.kt#dyv0on");
                        IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17)), Color.Companion.getWhite-0d7_KjU(), $composer2, (i7 & 14) | 3504, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer2, 6);
                        Modifier modifier$iv5 = RowScope.weight$default($this$RestoreSourceRow_Y2L_72g_u24lambda_u24165_u24lambda_u24164, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv8 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv5 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
                        factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str3);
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
                        $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv5);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                        int i19 = ($changed$iv$iv$iv5 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                        int i110 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1118633611, "C1683@76748L10,1684@76812L11,1681@76673L177:BackupAndRestoreScreen.kt#dyv0on");
                        TextKt.Text--4IGK_g(label, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, (i7 >> 6) & 14, 0, 65530);
                        $composer2.startReplaceGroup(1349399340);
                        ComposerKt.sourceInformation($composer2, "*1691@77133L10,1692@77201L11,1689@77053L301");
                        if (subtitle2 != null) {
                            String it2 = subtitle2;
                            TextKt.Text--4IGK_g(it2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 3120, 55290);
                            Unit unit4 = Unit.INSTANCE;
                            Unit unit5 = Unit.INSTANCE;
                        }
                        $composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.startReplaceGroup(334474652);
                        ComposerKt.sourceInformation($composer2, "1698@77409L8");
                        function4 = function3;
                        if (function4 != null) {
                            function4.invoke($composer2, Integer.valueOf((i7 >> 21) & 14));
                            Unit unit6 = Unit.INSTANCE;
                        }
                        $composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.startReplaceGroup(-334874764);
                        ComposerKt.sourceInformation($composer2, "1703@77620L11,1701@77467L214");
                        if (showDivider) {
                            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, Dp.constructor-impl(14), 0.0f, HISTORY_COLLAPSED_COUNT, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer2, 0);
                        }
                        $composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        r24.endNode();
                        ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                        ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                        ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function5 = function4;
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                    int i111 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i112 = ((384 >> 6) & 112) | 6;
                    RowScope $this$RestoreSourceRow_Y2L_72g_u24lambda_u24165_u24lambda_u24165 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1777708108, "C1673@76294L278,1679@76585L29,1680@76627L759:BackupAndRestoreScreen.kt#dyv0on");
                    Modifier modifier$iv6 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30)), iconColor, RoundedCornerShapeKt.getCircleShape());
                    Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                    int $changed$iv$iv6 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
                    factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str3);
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv4);
                    } else {
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        measurePolicy$iv6 = measurePolicy$iv5;
                        propagateMinConstraints$iv = false;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                        int i113 = ($changed$iv$iv$iv6 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                        int i114 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1118855850, "C1677@76468L90:BackupAndRestoreScreen.kt#dyv0on");
                        IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17)), Color.Companion.getWhite-0d7_KjU(), $composer2, (i7 & 14) | 3504, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer2, 6);
                        Modifier modifier$iv7 = RowScope.weight$default($this$RestoreSourceRow_Y2L_72g_u24lambda_u24165_u24lambda_u24165, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv9 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv7 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
                        factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str3);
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
                        $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv7);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                        int i115 = ($changed$iv$iv$iv7 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
                        int i116 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1118633611, "C1683@76748L10,1684@76812L11,1681@76673L177:BackupAndRestoreScreen.kt#dyv0on");
                        TextKt.Text--4IGK_g(label, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, (i7 >> 6) & 14, 0, 65530);
                        $composer2.startReplaceGroup(1349399340);
                        ComposerKt.sourceInformation($composer2, "*1691@77133L10,1692@77201L11,1689@77053L301");
                        if (subtitle2 != null) {
                            String it3 = subtitle2;
                            TextKt.Text--4IGK_g(it3, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 3120, 55290);
                            Unit unit7 = Unit.INSTANCE;
                            Unit unit8 = Unit.INSTANCE;
                        }
                        $composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.startReplaceGroup(334474652);
                        ComposerKt.sourceInformation($composer2, "1698@77409L8");
                        function4 = function3;
                        if (function4 != null) {
                            function4.invoke($composer2, Integer.valueOf((i7 >> 21) & 14));
                            Unit unit9 = Unit.INSTANCE;
                        }
                        $composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.startReplaceGroup(-334874764);
                        ComposerKt.sourceInformation($composer2, "1703@77620L11,1701@77467L214");
                        if (showDivider) {
                            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, Dp.constructor-impl(14), 0.0f, HISTORY_COLLAPSED_COUNT, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer2, 0);
                        }
                        $composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        r24.endNode();
                        ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                        ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                        ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function5 = function4;
                    } else {
                        measurePolicy$iv6 = measurePolicy$iv5;
                        propagateMinConstraints$iv = false;
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv6);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                    int i117 = ($changed$iv$iv$iv6 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
                    int i118 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1118855850, "C1677@76468L90:BackupAndRestoreScreen.kt#dyv0on");
                    IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17)), Color.Companion.getWhite-0d7_KjU(), $composer2, (i7 & 14) | 3504, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer2, 6);
                    Modifier modifier$iv8 = RowScope.weight$default($this$RestoreSourceRow_Y2L_72g_u24lambda_u24165_u24lambda_u24165, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv5 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv10 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv5, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv8 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv9 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv8);
                    factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str3);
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
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv8 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv8);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                    int i119 = ($changed$iv$iv$iv8 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope5 = ColumnScopeInstance.INSTANCE;
                    int i1110 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1118633611, "C1683@76748L10,1684@76812L11,1681@76673L177:BackupAndRestoreScreen.kt#dyv0on");
                    TextKt.Text--4IGK_g(label, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, (i7 >> 6) & 14, 0, 65530);
                    $composer2.startReplaceGroup(1349399340);
                    ComposerKt.sourceInformation($composer2, "*1691@77133L10,1692@77201L11,1689@77053L301");
                    if (subtitle2 != null) {
                        String it4 = subtitle2;
                        TextKt.Text--4IGK_g(it4, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 3120, 55290);
                        Unit unit10 = Unit.INSTANCE;
                        Unit unit11 = Unit.INSTANCE;
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.startReplaceGroup(334474652);
                    ComposerKt.sourceInformation($composer2, "1698@77409L8");
                    function4 = function3;
                    if (function4 != null) {
                        function4.invoke($composer2, Integer.valueOf((i7 >> 21) & 14));
                        Unit unit12 = Unit.INSTANCE;
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.startReplaceGroup(-334874764);
                    ComposerKt.sourceInformation($composer2, "1703@77620L11,1701@77467L214");
                    if (showDivider) {
                        BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, Dp.constructor-impl(14), 0.0f, HISTORY_COLLAPSED_COUNT, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer2, 0);
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    r24.endNode();
                    ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function5 = function4;
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i20 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope6 = ColumnScopeInstance.INSTANCE;
                int i120 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1792611135, "C1665@75950L1477:BackupAndRestoreScreen.kt#dyv0on");
                Modifier modifier3 = SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(56), 0.0f, 2, (Object) null);
                if (enabled) {
                    i8 = -1159599143;
                    modifier = ClickableKt.clickable-oSLSa3U$default(Modifier.Companion, false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null);
                } else {
                    i8 = -1159599143;
                    modifier = Modifier.Companion;
                }
                Modifier modifier$iv9 = PaddingKt.padding-VpY3zN4(modifier3.then(modifier), Dp.constructor-impl(14), Dp.constructor-impl(12));
                Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv9 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, i8, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer2, modifier$iv9);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
                String str4 = str2;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str4);
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv3);
                } else {
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv9 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    localMap$iv$iv2 = localMap$iv$iv;
                    measurePolicy$iv4 = measurePolicy$iv3;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                    int i1111 = ($changed$iv$iv$iv9 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i1112 = ((384 >> 6) & 112) | 6;
                    RowScope $this$RestoreSourceRow_Y2L_72g_u24lambda_u24165_u24lambda_u24166 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1777708108, "C1673@76294L278,1679@76585L29,1680@76627L759:BackupAndRestoreScreen.kt#dyv0on");
                    Modifier modifier$iv10 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30)), iconColor, RoundedCornerShapeKt.getCircleShape());
                    Alignment contentAlignment$iv3 = Alignment.Companion.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                    int $changed$iv$iv10 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv10 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer2, modifier$iv10);
                    factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str4);
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv4);
                    } else {
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv10 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        measurePolicy$iv6 = measurePolicy$iv5;
                        propagateMinConstraints$iv = false;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
                        int i1113 = ($changed$iv$iv$iv10 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope5 = BoxScopeInstance.INSTANCE;
                        int i1114 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1118855850, "C1677@76468L90:BackupAndRestoreScreen.kt#dyv0on");
                        IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17)), Color.Companion.getWhite-0d7_KjU(), $composer2, (i7 & 14) | 3504, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer2, 6);
                        Modifier modifier$iv11 = RowScope.weight$default($this$RestoreSourceRow_Y2L_72g_u24lambda_u24165_u24lambda_u24166, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv6 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv6 = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv11 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv6, horizontalAlignment$iv6, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv11 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv11 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11);
                        factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str4);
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
                        $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv11 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv11);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
                        int i1115 = ($changed$iv$iv$iv11 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope7 = ColumnScopeInstance.INSTANCE;
                        int i1116 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1118633611, "C1683@76748L10,1684@76812L11,1681@76673L177:BackupAndRestoreScreen.kt#dyv0on");
                        TextKt.Text--4IGK_g(label, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, (i7 >> 6) & 14, 0, 65530);
                        $composer2.startReplaceGroup(1349399340);
                        ComposerKt.sourceInformation($composer2, "*1691@77133L10,1692@77201L11,1689@77053L301");
                        if (subtitle2 != null) {
                            String it5 = subtitle2;
                            TextKt.Text--4IGK_g(it5, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 3120, 55290);
                            Unit unit13 = Unit.INSTANCE;
                            Unit unit14 = Unit.INSTANCE;
                        }
                        $composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.startReplaceGroup(334474652);
                        ComposerKt.sourceInformation($composer2, "1698@77409L8");
                        function4 = function3;
                        if (function4 != null) {
                            function4.invoke($composer2, Integer.valueOf((i7 >> 21) & 14));
                            Unit unit15 = Unit.INSTANCE;
                        }
                        $composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.startReplaceGroup(-334874764);
                        ComposerKt.sourceInformation($composer2, "1703@77620L11,1701@77467L214");
                        if (showDivider) {
                            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, Dp.constructor-impl(14), 0.0f, HISTORY_COLLAPSED_COUNT, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer2, 0);
                        }
                        $composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        r24.endNode();
                        ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                        ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                        ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function5 = function4;
                    } else {
                        measurePolicy$iv6 = measurePolicy$iv5;
                        propagateMinConstraints$iv = false;
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv10);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
                    int i1117 = ($changed$iv$iv$iv10 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope6 = BoxScopeInstance.INSTANCE;
                    int i1118 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1118855850, "C1677@76468L90:BackupAndRestoreScreen.kt#dyv0on");
                    IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17)), Color.Companion.getWhite-0d7_KjU(), $composer2, (i7 & 14) | 3504, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer2, 6);
                    Modifier modifier$iv12 = RowScope.weight$default($this$RestoreSourceRow_Y2L_72g_u24lambda_u24165_u24lambda_u24166, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv7 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv7 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv12 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv7, horizontalAlignment$iv7, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv12 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv12 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer2, modifier$iv12);
                    factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv12 = (($changed$iv$iv12 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str4);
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
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv12, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv12 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv12);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv12, ComposeUiNode.Companion.getSetModifier());
                    int i1119 = ($changed$iv$iv$iv12 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope8 = ColumnScopeInstance.INSTANCE;
                    int i11110 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1118633611, "C1683@76748L10,1684@76812L11,1681@76673L177:BackupAndRestoreScreen.kt#dyv0on");
                    TextKt.Text--4IGK_g(label, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, (i7 >> 6) & 14, 0, 65530);
                    $composer2.startReplaceGroup(1349399340);
                    ComposerKt.sourceInformation($composer2, "*1691@77133L10,1692@77201L11,1689@77053L301");
                    if (subtitle2 != null) {
                        String it6 = subtitle2;
                        TextKt.Text--4IGK_g(it6, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 3120, 55290);
                        Unit unit16 = Unit.INSTANCE;
                        Unit unit17 = Unit.INSTANCE;
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.startReplaceGroup(334474652);
                    ComposerKt.sourceInformation($composer2, "1698@77409L8");
                    function4 = function3;
                    if (function4 != null) {
                        function4.invoke($composer2, Integer.valueOf((i7 >> 21) & 14));
                        Unit unit18 = Unit.INSTANCE;
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.startReplaceGroup(-334874764);
                    ComposerKt.sourceInformation($composer2, "1703@77620L11,1701@77467L214");
                    if (showDivider) {
                        BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, Dp.constructor-impl(14), 0.0f, HISTORY_COLLAPSED_COUNT, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer2, 0);
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    r24.endNode();
                    ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function5 = function4;
                } else {
                    localMap$iv$iv2 = localMap$iv$iv;
                    measurePolicy$iv4 = measurePolicy$iv3;
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv9);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                int i11111 = ($changed$iv$iv$iv9 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i11112 = ((384 >> 6) & 112) | 6;
                RowScope $this$RestoreSourceRow_Y2L_72g_u24lambda_u24165_u24lambda_u24167 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 1777708108, "C1673@76294L278,1679@76585L29,1680@76627L759:BackupAndRestoreScreen.kt#dyv0on");
                Modifier modifier$iv13 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30)), iconColor, RoundedCornerShapeKt.getCircleShape());
                Alignment contentAlignment$iv4 = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
                int $changed$iv$iv13 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv13 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer2, modifier$iv13);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv13 = (($changed$iv$iv13 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str4);
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv4);
                } else {
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv13, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv13 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    measurePolicy$iv6 = measurePolicy$iv5;
                    propagateMinConstraints$iv = false;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv13, ComposeUiNode.Companion.getSetModifier());
                    int i11113 = ($changed$iv$iv$iv13 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope7 = BoxScopeInstance.INSTANCE;
                    int i11114 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1118855850, "C1677@76468L90:BackupAndRestoreScreen.kt#dyv0on");
                    IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17)), Color.Companion.getWhite-0d7_KjU(), $composer2, (i7 & 14) | 3504, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer2, 6);
                    Modifier modifier$iv14 = RowScope.weight$default($this$RestoreSourceRow_Y2L_72g_u24lambda_u24165_u24lambda_u24167, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv8 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv8 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv13 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv8, horizontalAlignment$iv8, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv14 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv14 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer2, modifier$iv14);
                    factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv14 = (($changed$iv$iv14 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str4);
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
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv13, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv14, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv14 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv14);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv14, ComposeUiNode.Companion.getSetModifier());
                    int i11115 = ($changed$iv$iv$iv14 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope9 = ColumnScopeInstance.INSTANCE;
                    int i11116 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1118633611, "C1683@76748L10,1684@76812L11,1681@76673L177:BackupAndRestoreScreen.kt#dyv0on");
                    TextKt.Text--4IGK_g(label, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, (i7 >> 6) & 14, 0, 65530);
                    $composer2.startReplaceGroup(1349399340);
                    ComposerKt.sourceInformation($composer2, "*1691@77133L10,1692@77201L11,1689@77053L301");
                    if (subtitle2 != null) {
                        String it7 = subtitle2;
                        TextKt.Text--4IGK_g(it7, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 3120, 55290);
                        Unit unit19 = Unit.INSTANCE;
                        Unit unit110 = Unit.INSTANCE;
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.startReplaceGroup(334474652);
                    ComposerKt.sourceInformation($composer2, "1698@77409L8");
                    function4 = function3;
                    if (function4 != null) {
                        function4.invoke($composer2, Integer.valueOf((i7 >> 21) & 14));
                        Unit unit111 = Unit.INSTANCE;
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.startReplaceGroup(-334874764);
                    ComposerKt.sourceInformation($composer2, "1703@77620L11,1701@77467L214");
                    if (showDivider) {
                        BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, Dp.constructor-impl(14), 0.0f, HISTORY_COLLAPSED_COUNT, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer2, 0);
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    r24.endNode();
                    ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function5 = function4;
                } else {
                    measurePolicy$iv6 = measurePolicy$iv5;
                    propagateMinConstraints$iv = false;
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv13);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv13, ComposeUiNode.Companion.getSetModifier());
                int i11117 = ($changed$iv$iv$iv13 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope8 = BoxScopeInstance.INSTANCE;
                int i11118 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1118855850, "C1677@76468L90:BackupAndRestoreScreen.kt#dyv0on");
                IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17)), Color.Companion.getWhite-0d7_KjU(), $composer2, (i7 & 14) | 3504, 0);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer2, 6);
                Modifier modifier$iv15 = RowScope.weight$default($this$RestoreSourceRow_Y2L_72g_u24lambda_u24165_u24lambda_u24167, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv9 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv9 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv14 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv9, horizontalAlignment$iv9, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv15 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv15 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer2, modifier$iv15);
                factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv15 = (($changed$iv$iv15 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str4);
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
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv14, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv15, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv15 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv15);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv15, ComposeUiNode.Companion.getSetModifier());
                int i11119 = ($changed$iv$iv$iv15 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope10 = ColumnScopeInstance.INSTANCE;
                int i111110 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1118633611, "C1683@76748L10,1684@76812L11,1681@76673L177:BackupAndRestoreScreen.kt#dyv0on");
                TextKt.Text--4IGK_g(label, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, (i7 >> 6) & 14, 0, 65530);
                $composer2.startReplaceGroup(1349399340);
                ComposerKt.sourceInformation($composer2, "*1691@77133L10,1692@77201L11,1689@77053L301");
                if (subtitle2 != null) {
                    String it8 = subtitle2;
                    TextKt.Text--4IGK_g(it8, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 3120, 55290);
                    Unit unit112 = Unit.INSTANCE;
                    Unit unit113 = Unit.INSTANCE;
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.startReplaceGroup(334474652);
                ComposerKt.sourceInformation($composer2, "1698@77409L8");
                function4 = function3;
                if (function4 != null) {
                    function4.invoke($composer2, Integer.valueOf((i7 >> 21) & 14));
                    Unit unit114 = Unit.INSTANCE;
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.startReplaceGroup(-334874764);
                ComposerKt.sourceInformation($composer2, "1703@77620L11,1701@77467L214");
                if (showDivider) {
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, Dp.constructor-impl(14), 0.0f, HISTORY_COLLAPSED_COUNT, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer2, 0);
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                r24.endNode();
                ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function5 = function4;
            } else {
                $composer2.skipToGroupEnd();
                function5 = function2;
                subtitle2 = str;
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final String str5 = subtitle2;
                final Function2<? super Composer, ? super Integer, Unit> function6 = function5;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj, Object obj2) {
                        return BackupAndRestoreScreenKt.RestoreSourceRow_Y2L_72g$lambda$166(icon, iconColor, label, enabled, function0, showDivider, str5, function6, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i2 = 196608;
        $dirty |= i2;
        i3 = i & 64;
        if (i3 != 0) {
            $dirty |= 1572864;
            str = subtitle;
        } else if ((1572864 & $changed) == 0) {
            str = subtitle;
            if ($composer2.changed(str)) {
                i4 = 1048576;
            } else {
                i4 = 524288;
            }
            $dirty |= i4;
        } else {
            str = subtitle;
        }
        i5 = i & 128;
        if (i5 != 0) {
            $dirty |= 12582912;
        } else if (($changed & 12582912) != 0) {
            if ($composer2.changedInstance(function2)) {
                i6 = 8388608;
            } else {
                i6 = 4194304;
            }
            $dirty |= i6;
        }
        if (($dirty & 4793491) == 4793490) {
            if (i3 != 0) {
                subtitle2 = null;
            } else {
                subtitle2 = str;
            }
            if (i5 != 0) {
                function3 = null;
            } else {
                function3 = function2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1177485027, $dirty, -1, "com.openminis.app.ui.settings.backup.RestoreSourceRow (BackupAndRestoreScreen.kt:1663)");
            }
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv16 = Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv10 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv10 = Alignment.Companion.getStart();
            measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv10, horizontalAlignment$iv10, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv16 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv16 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv16 = ComposedModifierKt.materializeModifier($composer2, modifier$iv16);
            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            i7 = $dirty;
            int $changed$iv$iv$iv16 = (($changed$iv$iv16 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv;
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv16, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv16 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                measurePolicy$iv2 = measurePolicy$iv;
                str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv16, ComposeUiNode.Companion.getSetModifier());
                int i21 = ($changed$iv$iv$iv16 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope11 = ColumnScopeInstance.INSTANCE;
                int i121 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1792611135, "C1665@75950L1477:BackupAndRestoreScreen.kt#dyv0on");
                Modifier modifier4 = SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(56), 0.0f, 2, (Object) null);
                if (enabled) {
                    i8 = -1159599143;
                    modifier = ClickableKt.clickable-oSLSa3U$default(Modifier.Companion, false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null);
                } else {
                    i8 = -1159599143;
                    modifier = Modifier.Companion;
                }
                Modifier modifier$iv17 = PaddingKt.padding-VpY3zN4(modifier4.then(modifier), Dp.constructor-impl(14), Dp.constructor-impl(12));
                Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
                measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv17 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, i8, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv17 = ComposedModifierKt.materializeModifier($composer2, modifier$iv17);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv17 = (($changed$iv$iv17 << 6) & 896) | 6;
                String str6 = str2;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str6);
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv3);
                } else {
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv17 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    localMap$iv$iv2 = localMap$iv$iv;
                    measurePolicy$iv4 = measurePolicy$iv3;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv17, ComposeUiNode.Companion.getSetModifier());
                    int i111111 = ($changed$iv$iv$iv17 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i111112 = ((384 >> 6) & 112) | 6;
                    RowScope $this$RestoreSourceRow_Y2L_72g_u24lambda_u24165_u24lambda_u24168 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1777708108, "C1673@76294L278,1679@76585L29,1680@76627L759:BackupAndRestoreScreen.kt#dyv0on");
                    Modifier modifier$iv18 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30)), iconColor, RoundedCornerShapeKt.getCircleShape());
                    Alignment contentAlignment$iv5 = Alignment.Companion.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, false);
                    int $changed$iv$iv18 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv17 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv18 = ComposedModifierKt.materializeModifier($composer2, modifier$iv18);
                    factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv18 = (($changed$iv$iv18 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str6);
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv4);
                    } else {
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv17, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv18 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        measurePolicy$iv6 = measurePolicy$iv5;
                        propagateMinConstraints$iv = false;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv18, ComposeUiNode.Companion.getSetModifier());
                        int i111113 = ($changed$iv$iv$iv18 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope9 = BoxScopeInstance.INSTANCE;
                        int i111114 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1118855850, "C1677@76468L90:BackupAndRestoreScreen.kt#dyv0on");
                        IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17)), Color.Companion.getWhite-0d7_KjU(), $composer2, (i7 & 14) | 3504, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer2, 6);
                        Modifier modifier$iv19 = RowScope.weight$default($this$RestoreSourceRow_Y2L_72g_u24lambda_u24165_u24lambda_u24168, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv11 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv11 = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv15 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv11, horizontalAlignment$iv11, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv19 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv18 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv19 = ComposedModifierKt.materializeModifier($composer2, modifier$iv19);
                        factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv19 = (($changed$iv$iv19 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str6);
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
                        $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv15, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv18, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv19 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv19);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv19, ComposeUiNode.Companion.getSetModifier());
                        int i111115 = ($changed$iv$iv$iv19 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope12 = ColumnScopeInstance.INSTANCE;
                        int i111116 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1118633611, "C1683@76748L10,1684@76812L11,1681@76673L177:BackupAndRestoreScreen.kt#dyv0on");
                        TextKt.Text--4IGK_g(label, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, (i7 >> 6) & 14, 0, 65530);
                        $composer2.startReplaceGroup(1349399340);
                        ComposerKt.sourceInformation($composer2, "*1691@77133L10,1692@77201L11,1689@77053L301");
                        if (subtitle2 != null) {
                            String it9 = subtitle2;
                            TextKt.Text--4IGK_g(it9, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 3120, 55290);
                            Unit unit115 = Unit.INSTANCE;
                            Unit unit116 = Unit.INSTANCE;
                        }
                        $composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.startReplaceGroup(334474652);
                        ComposerKt.sourceInformation($composer2, "1698@77409L8");
                        function4 = function3;
                        if (function4 != null) {
                            function4.invoke($composer2, Integer.valueOf((i7 >> 21) & 14));
                            Unit unit117 = Unit.INSTANCE;
                        }
                        $composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.startReplaceGroup(-334874764);
                        ComposerKt.sourceInformation($composer2, "1703@77620L11,1701@77467L214");
                        if (showDivider) {
                            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, Dp.constructor-impl(14), 0.0f, HISTORY_COLLAPSED_COUNT, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer2, 0);
                        }
                        $composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        r24.endNode();
                        ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                        ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                        ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function5 = function4;
                    } else {
                        measurePolicy$iv6 = measurePolicy$iv5;
                        propagateMinConstraints$iv = false;
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv18);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv18, ComposeUiNode.Companion.getSetModifier());
                    int i111117 = ($changed$iv$iv$iv18 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope10 = BoxScopeInstance.INSTANCE;
                    int i111118 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1118855850, "C1677@76468L90:BackupAndRestoreScreen.kt#dyv0on");
                    IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17)), Color.Companion.getWhite-0d7_KjU(), $composer2, (i7 & 14) | 3504, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer2, 6);
                    Modifier modifier$iv110 = RowScope.weight$default($this$RestoreSourceRow_Y2L_72g_u24lambda_u24165_u24lambda_u24168, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv12 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv12 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv16 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv12, horizontalAlignment$iv12, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv110 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv19 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv110 = ComposedModifierKt.materializeModifier($composer2, modifier$iv110);
                    factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv110 = (($changed$iv$iv110 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str6);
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
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv16, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv19, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv110 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv110);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv110, ComposeUiNode.Companion.getSetModifier());
                    int i111119 = ($changed$iv$iv$iv110 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope13 = ColumnScopeInstance.INSTANCE;
                    int i1111110 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1118633611, "C1683@76748L10,1684@76812L11,1681@76673L177:BackupAndRestoreScreen.kt#dyv0on");
                    TextKt.Text--4IGK_g(label, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, (i7 >> 6) & 14, 0, 65530);
                    $composer2.startReplaceGroup(1349399340);
                    ComposerKt.sourceInformation($composer2, "*1691@77133L10,1692@77201L11,1689@77053L301");
                    if (subtitle2 != null) {
                        String it10 = subtitle2;
                        TextKt.Text--4IGK_g(it10, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 3120, 55290);
                        Unit unit118 = Unit.INSTANCE;
                        Unit unit119 = Unit.INSTANCE;
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.startReplaceGroup(334474652);
                    ComposerKt.sourceInformation($composer2, "1698@77409L8");
                    function4 = function3;
                    if (function4 != null) {
                        function4.invoke($composer2, Integer.valueOf((i7 >> 21) & 14));
                        Unit unit1110 = Unit.INSTANCE;
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.startReplaceGroup(-334874764);
                    ComposerKt.sourceInformation($composer2, "1703@77620L11,1701@77467L214");
                    if (showDivider) {
                        BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, Dp.constructor-impl(14), 0.0f, HISTORY_COLLAPSED_COUNT, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer2, 0);
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    r24.endNode();
                    ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function5 = function4;
                } else {
                    localMap$iv$iv2 = localMap$iv$iv;
                    measurePolicy$iv4 = measurePolicy$iv3;
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv17);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv17, ComposeUiNode.Companion.getSetModifier());
                int i1111111 = ($changed$iv$iv$iv17 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i1111112 = ((384 >> 6) & 112) | 6;
                RowScope $this$RestoreSourceRow_Y2L_72g_u24lambda_u24165_u24lambda_u24169 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 1777708108, "C1673@76294L278,1679@76585L29,1680@76627L759:BackupAndRestoreScreen.kt#dyv0on");
                Modifier modifier$iv111 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30)), iconColor, RoundedCornerShapeKt.getCircleShape());
                Alignment contentAlignment$iv6 = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv6, false);
                int $changed$iv$iv111 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv110 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv111 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv111 = (($changed$iv$iv111 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str6);
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv4);
                } else {
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv111 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    measurePolicy$iv6 = measurePolicy$iv5;
                    propagateMinConstraints$iv = false;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv111, ComposeUiNode.Companion.getSetModifier());
                    int i1111113 = ($changed$iv$iv$iv111 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope11 = BoxScopeInstance.INSTANCE;
                    int i1111114 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1118855850, "C1677@76468L90:BackupAndRestoreScreen.kt#dyv0on");
                    IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17)), Color.Companion.getWhite-0d7_KjU(), $composer2, (i7 & 14) | 3504, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer2, 6);
                    Modifier modifier$iv112 = RowScope.weight$default($this$RestoreSourceRow_Y2L_72g_u24lambda_u24165_u24lambda_u24169, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv13 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv13 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv17 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv13, horizontalAlignment$iv13, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv112 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv111 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv112 = ComposedModifierKt.materializeModifier($composer2, modifier$iv112);
                    factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv112 = (($changed$iv$iv112 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str6);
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
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv17, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv112 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv112);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv112, ComposeUiNode.Companion.getSetModifier());
                    int i1111115 = ($changed$iv$iv$iv112 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope14 = ColumnScopeInstance.INSTANCE;
                    int i1111116 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1118633611, "C1683@76748L10,1684@76812L11,1681@76673L177:BackupAndRestoreScreen.kt#dyv0on");
                    TextKt.Text--4IGK_g(label, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, (i7 >> 6) & 14, 0, 65530);
                    $composer2.startReplaceGroup(1349399340);
                    ComposerKt.sourceInformation($composer2, "*1691@77133L10,1692@77201L11,1689@77053L301");
                    if (subtitle2 != null) {
                        String it11 = subtitle2;
                        TextKt.Text--4IGK_g(it11, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 3120, 55290);
                        Unit unit1111 = Unit.INSTANCE;
                        Unit unit1112 = Unit.INSTANCE;
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.startReplaceGroup(334474652);
                    ComposerKt.sourceInformation($composer2, "1698@77409L8");
                    function4 = function3;
                    if (function4 != null) {
                        function4.invoke($composer2, Integer.valueOf((i7 >> 21) & 14));
                        Unit unit1113 = Unit.INSTANCE;
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.startReplaceGroup(-334874764);
                    ComposerKt.sourceInformation($composer2, "1703@77620L11,1701@77467L214");
                    if (showDivider) {
                        BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, Dp.constructor-impl(14), 0.0f, HISTORY_COLLAPSED_COUNT, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer2, 0);
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    r24.endNode();
                    ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function5 = function4;
                } else {
                    measurePolicy$iv6 = measurePolicy$iv5;
                    propagateMinConstraints$iv = false;
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv111);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv111, ComposeUiNode.Companion.getSetModifier());
                int i1111117 = ($changed$iv$iv$iv111 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope12 = BoxScopeInstance.INSTANCE;
                int i1111118 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1118855850, "C1677@76468L90:BackupAndRestoreScreen.kt#dyv0on");
                IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17)), Color.Companion.getWhite-0d7_KjU(), $composer2, (i7 & 14) | 3504, 0);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer2, 6);
                Modifier modifier$iv113 = RowScope.weight$default($this$RestoreSourceRow_Y2L_72g_u24lambda_u24165_u24lambda_u24169, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv14 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv14 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv18 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv14, horizontalAlignment$iv14, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv113 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv112 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv113 = ComposedModifierKt.materializeModifier($composer2, modifier$iv113);
                factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv113 = (($changed$iv$iv113 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str6);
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
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv18, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv113 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv113);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv113, ComposeUiNode.Companion.getSetModifier());
                int i1111119 = ($changed$iv$iv$iv113 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope15 = ColumnScopeInstance.INSTANCE;
                int i11111110 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1118633611, "C1683@76748L10,1684@76812L11,1681@76673L177:BackupAndRestoreScreen.kt#dyv0on");
                TextKt.Text--4IGK_g(label, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, (i7 >> 6) & 14, 0, 65530);
                $composer2.startReplaceGroup(1349399340);
                ComposerKt.sourceInformation($composer2, "*1691@77133L10,1692@77201L11,1689@77053L301");
                if (subtitle2 != null) {
                    String it12 = subtitle2;
                    TextKt.Text--4IGK_g(it12, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 3120, 55290);
                    Unit unit1114 = Unit.INSTANCE;
                    Unit unit1115 = Unit.INSTANCE;
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.startReplaceGroup(334474652);
                ComposerKt.sourceInformation($composer2, "1698@77409L8");
                function4 = function3;
                if (function4 != null) {
                    function4.invoke($composer2, Integer.valueOf((i7 >> 21) & 14));
                    Unit unit1116 = Unit.INSTANCE;
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.startReplaceGroup(-334874764);
                ComposerKt.sourceInformation($composer2, "1703@77620L11,1701@77467L214");
                if (showDivider) {
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, Dp.constructor-impl(14), 0.0f, HISTORY_COLLAPSED_COUNT, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer2, 0);
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                r24.endNode();
                ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function5 = function4;
            } else {
                measurePolicy$iv2 = measurePolicy$iv;
                str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv16);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv16, ComposeUiNode.Companion.getSetModifier());
            int i22 = ($changed$iv$iv$iv16 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope16 = ColumnScopeInstance.INSTANCE;
            int i122 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1792611135, "C1665@75950L1477:BackupAndRestoreScreen.kt#dyv0on");
            Modifier modifier5 = SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(56), 0.0f, 2, (Object) null);
            if (enabled) {
                i8 = -1159599143;
                modifier = ClickableKt.clickable-oSLSa3U$default(Modifier.Companion, false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null);
            } else {
                i8 = -1159599143;
                modifier = Modifier.Companion;
            }
            Modifier modifier$iv114 = PaddingKt.padding-VpY3zN4(modifier5.then(modifier), Dp.constructor-impl(14), Dp.constructor-impl(12));
            Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.getStart();
            measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv114 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, i8, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv114 = ComposedModifierKt.materializeModifier($composer2, modifier$iv114);
            factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv114 = (($changed$iv$iv114 << 6) & 896) | 6;
            String str7 = str2;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str7);
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv3);
            } else {
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv114 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                localMap$iv$iv2 = localMap$iv$iv;
                measurePolicy$iv4 = measurePolicy$iv3;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv114, ComposeUiNode.Companion.getSetModifier());
                int i11111111 = ($changed$iv$iv$iv114 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i11111112 = ((384 >> 6) & 112) | 6;
                RowScope $this$RestoreSourceRow_Y2L_72g_u24lambda_u24165_u24lambda_u241610 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 1777708108, "C1673@76294L278,1679@76585L29,1680@76627L759:BackupAndRestoreScreen.kt#dyv0on");
                Modifier modifier$iv115 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30)), iconColor, RoundedCornerShapeKt.getCircleShape());
                Alignment contentAlignment$iv7 = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv7, false);
                int $changed$iv$iv115 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv113 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv115 = ComposedModifierKt.materializeModifier($composer2, modifier$iv115);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv115 = (($changed$iv$iv115 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str7);
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv4);
                } else {
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv115 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    measurePolicy$iv6 = measurePolicy$iv5;
                    propagateMinConstraints$iv = false;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv115, ComposeUiNode.Companion.getSetModifier());
                    int i11111113 = ($changed$iv$iv$iv115 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope13 = BoxScopeInstance.INSTANCE;
                    int i11111114 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1118855850, "C1677@76468L90:BackupAndRestoreScreen.kt#dyv0on");
                    IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17)), Color.Companion.getWhite-0d7_KjU(), $composer2, (i7 & 14) | 3504, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer2, 6);
                    Modifier modifier$iv116 = RowScope.weight$default($this$RestoreSourceRow_Y2L_72g_u24lambda_u24165_u24lambda_u241610, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv15 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv15 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv19 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv15, horizontalAlignment$iv15, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv116 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv114 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv116 = ComposedModifierKt.materializeModifier($composer2, modifier$iv116);
                    factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv116 = (($changed$iv$iv116 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str7);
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
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv19, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv116 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv116);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv116, ComposeUiNode.Companion.getSetModifier());
                    int i11111115 = ($changed$iv$iv$iv116 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope17 = ColumnScopeInstance.INSTANCE;
                    int i11111116 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1118633611, "C1683@76748L10,1684@76812L11,1681@76673L177:BackupAndRestoreScreen.kt#dyv0on");
                    TextKt.Text--4IGK_g(label, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, (i7 >> 6) & 14, 0, 65530);
                    $composer2.startReplaceGroup(1349399340);
                    ComposerKt.sourceInformation($composer2, "*1691@77133L10,1692@77201L11,1689@77053L301");
                    if (subtitle2 != null) {
                        String it13 = subtitle2;
                        TextKt.Text--4IGK_g(it13, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 3120, 55290);
                        Unit unit1117 = Unit.INSTANCE;
                        Unit unit1118 = Unit.INSTANCE;
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.startReplaceGroup(334474652);
                    ComposerKt.sourceInformation($composer2, "1698@77409L8");
                    function4 = function3;
                    if (function4 != null) {
                        function4.invoke($composer2, Integer.valueOf((i7 >> 21) & 14));
                        Unit unit1119 = Unit.INSTANCE;
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.startReplaceGroup(-334874764);
                    ComposerKt.sourceInformation($composer2, "1703@77620L11,1701@77467L214");
                    if (showDivider) {
                        BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, Dp.constructor-impl(14), 0.0f, HISTORY_COLLAPSED_COUNT, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer2, 0);
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    r24.endNode();
                    ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function5 = function4;
                } else {
                    measurePolicy$iv6 = measurePolicy$iv5;
                    propagateMinConstraints$iv = false;
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv115);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv115, ComposeUiNode.Companion.getSetModifier());
                int i11111117 = ($changed$iv$iv$iv115 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope14 = BoxScopeInstance.INSTANCE;
                int i11111118 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1118855850, "C1677@76468L90:BackupAndRestoreScreen.kt#dyv0on");
                IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17)), Color.Companion.getWhite-0d7_KjU(), $composer2, (i7 & 14) | 3504, 0);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer2, 6);
                Modifier modifier$iv117 = RowScope.weight$default($this$RestoreSourceRow_Y2L_72g_u24lambda_u24165_u24lambda_u241610, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv16 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv16 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv110 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv16, horizontalAlignment$iv16, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv117 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv115 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv117 = ComposedModifierKt.materializeModifier($composer2, modifier$iv117);
                factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv117 = (($changed$iv$iv117 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str7);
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
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv110, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv117 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv117);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv117, ComposeUiNode.Companion.getSetModifier());
                int i11111119 = ($changed$iv$iv$iv117 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope18 = ColumnScopeInstance.INSTANCE;
                int i111111110 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1118633611, "C1683@76748L10,1684@76812L11,1681@76673L177:BackupAndRestoreScreen.kt#dyv0on");
                TextKt.Text--4IGK_g(label, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, (i7 >> 6) & 14, 0, 65530);
                $composer2.startReplaceGroup(1349399340);
                ComposerKt.sourceInformation($composer2, "*1691@77133L10,1692@77201L11,1689@77053L301");
                if (subtitle2 != null) {
                    String it14 = subtitle2;
                    TextKt.Text--4IGK_g(it14, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 3120, 55290);
                    Unit unit11110 = Unit.INSTANCE;
                    Unit unit11111 = Unit.INSTANCE;
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.startReplaceGroup(334474652);
                ComposerKt.sourceInformation($composer2, "1698@77409L8");
                function4 = function3;
                if (function4 != null) {
                    function4.invoke($composer2, Integer.valueOf((i7 >> 21) & 14));
                    Unit unit11112 = Unit.INSTANCE;
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.startReplaceGroup(-334874764);
                ComposerKt.sourceInformation($composer2, "1703@77620L11,1701@77467L214");
                if (showDivider) {
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, Dp.constructor-impl(14), 0.0f, HISTORY_COLLAPSED_COUNT, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer2, 0);
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                r24.endNode();
                ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function5 = function4;
            } else {
                localMap$iv$iv2 = localMap$iv$iv;
                measurePolicy$iv4 = measurePolicy$iv3;
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv114);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv114, ComposeUiNode.Companion.getSetModifier());
            int i111111111 = ($changed$iv$iv$iv114 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i111111112 = ((384 >> 6) & 112) | 6;
            RowScope $this$RestoreSourceRow_Y2L_72g_u24lambda_u24165_u24lambda_u241611 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 1777708108, "C1673@76294L278,1679@76585L29,1680@76627L759:BackupAndRestoreScreen.kt#dyv0on");
            Modifier modifier$iv118 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30)), iconColor, RoundedCornerShapeKt.getCircleShape());
            Alignment contentAlignment$iv8 = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv8, false);
            int $changed$iv$iv118 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv116 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv118 = ComposedModifierKt.materializeModifier($composer2, modifier$iv118);
            factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv118 = (($changed$iv$iv118 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str7);
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv4);
            } else {
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv116, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv118 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                measurePolicy$iv6 = measurePolicy$iv5;
                propagateMinConstraints$iv = false;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv118, ComposeUiNode.Companion.getSetModifier());
                int i111111113 = ($changed$iv$iv$iv118 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope15 = BoxScopeInstance.INSTANCE;
                int i111111114 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1118855850, "C1677@76468L90:BackupAndRestoreScreen.kt#dyv0on");
                IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17)), Color.Companion.getWhite-0d7_KjU(), $composer2, (i7 & 14) | 3504, 0);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer2, 6);
                Modifier modifier$iv119 = RowScope.weight$default($this$RestoreSourceRow_Y2L_72g_u24lambda_u24165_u24lambda_u241611, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv17 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv17 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv111 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv17, horizontalAlignment$iv17, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv119 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv117 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv119 = ComposedModifierKt.materializeModifier($composer2, modifier$iv119);
                factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv119 = (($changed$iv$iv119 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str7);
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
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv111, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv117, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv119 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv119);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv119, ComposeUiNode.Companion.getSetModifier());
                int i111111115 = ($changed$iv$iv$iv119 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope19 = ColumnScopeInstance.INSTANCE;
                int i111111116 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1118633611, "C1683@76748L10,1684@76812L11,1681@76673L177:BackupAndRestoreScreen.kt#dyv0on");
                TextKt.Text--4IGK_g(label, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, (i7 >> 6) & 14, 0, 65530);
                $composer2.startReplaceGroup(1349399340);
                ComposerKt.sourceInformation($composer2, "*1691@77133L10,1692@77201L11,1689@77053L301");
                if (subtitle2 != null) {
                    String it15 = subtitle2;
                    TextKt.Text--4IGK_g(it15, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 3120, 55290);
                    Unit unit11113 = Unit.INSTANCE;
                    Unit unit11114 = Unit.INSTANCE;
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.startReplaceGroup(334474652);
                ComposerKt.sourceInformation($composer2, "1698@77409L8");
                function4 = function3;
                if (function4 != null) {
                    function4.invoke($composer2, Integer.valueOf((i7 >> 21) & 14));
                    Unit unit11115 = Unit.INSTANCE;
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.startReplaceGroup(-334874764);
                ComposerKt.sourceInformation($composer2, "1703@77620L11,1701@77467L214");
                if (showDivider) {
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, Dp.constructor-impl(14), 0.0f, HISTORY_COLLAPSED_COUNT, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer2, 0);
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                r24.endNode();
                ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function5 = function4;
            } else {
                measurePolicy$iv6 = measurePolicy$iv5;
                propagateMinConstraints$iv = false;
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv118);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv118, ComposeUiNode.Companion.getSetModifier());
            int i111111117 = ($changed$iv$iv$iv118 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope16 = BoxScopeInstance.INSTANCE;
            int i111111118 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1118855850, "C1677@76468L90:BackupAndRestoreScreen.kt#dyv0on");
            IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17)), Color.Companion.getWhite-0d7_KjU(), $composer2, (i7 & 14) | 3504, 0);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer2, 6);
            Modifier modifier$iv1110 = RowScope.weight$default($this$RestoreSourceRow_Y2L_72g_u24lambda_u24165_u24lambda_u241611, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv18 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv18 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv112 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv18, horizontalAlignment$iv18, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv1110 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv118 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv1110 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1110);
            factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv1110 = (($changed$iv$iv1110 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str7);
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
            $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv112, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv118, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv1110 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv1110);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv1110, ComposeUiNode.Companion.getSetModifier());
            int i111111119 = ($changed$iv$iv$iv1110 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope110 = ColumnScopeInstance.INSTANCE;
            int i1111111110 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1118633611, "C1683@76748L10,1684@76812L11,1681@76673L177:BackupAndRestoreScreen.kt#dyv0on");
            TextKt.Text--4IGK_g(label, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, (i7 >> 6) & 14, 0, 65530);
            $composer2.startReplaceGroup(1349399340);
            ComposerKt.sourceInformation($composer2, "*1691@77133L10,1692@77201L11,1689@77053L301");
            if (subtitle2 != null) {
                String it16 = subtitle2;
                TextKt.Text--4IGK_g(it16, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 3120, 55290);
                Unit unit11116 = Unit.INSTANCE;
                Unit unit11117 = Unit.INSTANCE;
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.startReplaceGroup(334474652);
            ComposerKt.sourceInformation($composer2, "1698@77409L8");
            function4 = function3;
            if (function4 != null) {
                function4.invoke($composer2, Integer.valueOf((i7 >> 21) & 14));
                Unit unit11118 = Unit.INSTANCE;
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.startReplaceGroup(-334874764);
            ComposerKt.sourceInformation($composer2, "1703@77620L11,1701@77467L214");
            if (showDivider) {
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, Dp.constructor-impl(14), 0.0f, HISTORY_COLLAPSED_COUNT, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer2, 0);
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            r24.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer) r24);
            ComposerKt.sourceInformationMarkerEnd((Composer) r24);
            ComposerKt.sourceInformationMarkerEnd((Composer) r24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function5 = function4;
        } else {
            if (i3 != 0) {
                subtitle2 = null;
            } else {
                subtitle2 = str;
            }
            if (i5 != 0) {
                function3 = null;
            } else {
                function3 = function2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1177485027, $dirty, -1, "com.openminis.app.ui.settings.backup.RestoreSourceRow (BackupAndRestoreScreen.kt:1663)");
            }
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv120 = Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv19 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv19 = Alignment.Companion.getStart();
            measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv19, horizontalAlignment$iv19, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv120 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv119 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv120 = ComposedModifierKt.materializeModifier($composer2, modifier$iv120);
            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            i7 = $dirty;
            int $changed$iv$iv$iv120 = (($changed$iv$iv120 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv;
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv119, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv120 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                measurePolicy$iv2 = measurePolicy$iv;
                str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv120, ComposeUiNode.Companion.getSetModifier());
                int i23 = ($changed$iv$iv$iv120 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope111 = ColumnScopeInstance.INSTANCE;
                int i123 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1792611135, "C1665@75950L1477:BackupAndRestoreScreen.kt#dyv0on");
                Modifier modifier6 = SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(56), 0.0f, 2, (Object) null);
                if (enabled) {
                    i8 = -1159599143;
                    modifier = ClickableKt.clickable-oSLSa3U$default(Modifier.Companion, false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null);
                } else {
                    i8 = -1159599143;
                    modifier = Modifier.Companion;
                }
                Modifier modifier$iv1111 = PaddingKt.padding-VpY3zN4(modifier6.then(modifier), Dp.constructor-impl(14), Dp.constructor-impl(12));
                Alignment.Vertical verticalAlignment$iv5 = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.getStart();
                measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, verticalAlignment$iv5, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv1111 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, i8, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1111 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1111);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv1111 = (($changed$iv$iv1111 << 6) & 896) | 6;
                String str8 = str2;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str8);
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv3);
                } else {
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv1111 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    localMap$iv$iv2 = localMap$iv$iv;
                    measurePolicy$iv4 = measurePolicy$iv3;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv1111, ComposeUiNode.Companion.getSetModifier());
                    int i1111111111 = ($changed$iv$iv$iv1111 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i1111111112 = ((384 >> 6) & 112) | 6;
                    RowScope $this$RestoreSourceRow_Y2L_72g_u24lambda_u24165_u24lambda_u241612 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1777708108, "C1673@76294L278,1679@76585L29,1680@76627L759:BackupAndRestoreScreen.kt#dyv0on");
                    Modifier modifier$iv1112 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30)), iconColor, RoundedCornerShapeKt.getCircleShape());
                    Alignment contentAlignment$iv9 = Alignment.Companion.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv9, false);
                    int $changed$iv$iv1112 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv1110 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1112 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1112);
                    factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv1112 = (($changed$iv$iv1112 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str8);
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv4);
                    } else {
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv1110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv1112 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        measurePolicy$iv6 = measurePolicy$iv5;
                        propagateMinConstraints$iv = false;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv1112, ComposeUiNode.Companion.getSetModifier());
                        int i1111111113 = ($changed$iv$iv$iv1112 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope17 = BoxScopeInstance.INSTANCE;
                        int i1111111114 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1118855850, "C1677@76468L90:BackupAndRestoreScreen.kt#dyv0on");
                        IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17)), Color.Companion.getWhite-0d7_KjU(), $composer2, (i7 & 14) | 3504, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer2, 6);
                        Modifier modifier$iv1113 = RowScope.weight$default($this$RestoreSourceRow_Y2L_72g_u24lambda_u24165_u24lambda_u241612, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv110 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv110 = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv113 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv110, horizontalAlignment$iv110, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv1113 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv1111 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv1113 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1113);
                        factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv1113 = (($changed$iv$iv1113 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str8);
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
                        $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv113, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv1111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv1113 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv1113);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv1113, ComposeUiNode.Companion.getSetModifier());
                        int i1111111115 = ($changed$iv$iv$iv1113 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope112 = ColumnScopeInstance.INSTANCE;
                        int i1111111116 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1118633611, "C1683@76748L10,1684@76812L11,1681@76673L177:BackupAndRestoreScreen.kt#dyv0on");
                        TextKt.Text--4IGK_g(label, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, (i7 >> 6) & 14, 0, 65530);
                        $composer2.startReplaceGroup(1349399340);
                        ComposerKt.sourceInformation($composer2, "*1691@77133L10,1692@77201L11,1689@77053L301");
                        if (subtitle2 != null) {
                            String it17 = subtitle2;
                            TextKt.Text--4IGK_g(it17, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 3120, 55290);
                            Unit unit11119 = Unit.INSTANCE;
                            Unit unit111110 = Unit.INSTANCE;
                        }
                        $composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.startReplaceGroup(334474652);
                        ComposerKt.sourceInformation($composer2, "1698@77409L8");
                        function4 = function3;
                        if (function4 != null) {
                            function4.invoke($composer2, Integer.valueOf((i7 >> 21) & 14));
                            Unit unit111111 = Unit.INSTANCE;
                        }
                        $composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.startReplaceGroup(-334874764);
                        ComposerKt.sourceInformation($composer2, "1703@77620L11,1701@77467L214");
                        if (showDivider) {
                            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, Dp.constructor-impl(14), 0.0f, HISTORY_COLLAPSED_COUNT, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer2, 0);
                        }
                        $composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        r24.endNode();
                        ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                        ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                        ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function5 = function4;
                    } else {
                        measurePolicy$iv6 = measurePolicy$iv5;
                        propagateMinConstraints$iv = false;
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv1112);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv1112, ComposeUiNode.Companion.getSetModifier());
                    int i1111111117 = ($changed$iv$iv$iv1112 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope18 = BoxScopeInstance.INSTANCE;
                    int i1111111118 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1118855850, "C1677@76468L90:BackupAndRestoreScreen.kt#dyv0on");
                    IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17)), Color.Companion.getWhite-0d7_KjU(), $composer2, (i7 & 14) | 3504, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer2, 6);
                    Modifier modifier$iv1114 = RowScope.weight$default($this$RestoreSourceRow_Y2L_72g_u24lambda_u24165_u24lambda_u241612, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv111 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv111 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv114 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv111, horizontalAlignment$iv111, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv1114 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv1112 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1114 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1114);
                    factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv1114 = (($changed$iv$iv1114 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str8);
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
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv114, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv1112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv1114 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv1114);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv1114, ComposeUiNode.Companion.getSetModifier());
                    int i1111111119 = ($changed$iv$iv$iv1114 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope113 = ColumnScopeInstance.INSTANCE;
                    int i11111111110 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1118633611, "C1683@76748L10,1684@76812L11,1681@76673L177:BackupAndRestoreScreen.kt#dyv0on");
                    TextKt.Text--4IGK_g(label, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, (i7 >> 6) & 14, 0, 65530);
                    $composer2.startReplaceGroup(1349399340);
                    ComposerKt.sourceInformation($composer2, "*1691@77133L10,1692@77201L11,1689@77053L301");
                    if (subtitle2 != null) {
                        String it18 = subtitle2;
                        TextKt.Text--4IGK_g(it18, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 3120, 55290);
                        Unit unit111112 = Unit.INSTANCE;
                        Unit unit111113 = Unit.INSTANCE;
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.startReplaceGroup(334474652);
                    ComposerKt.sourceInformation($composer2, "1698@77409L8");
                    function4 = function3;
                    if (function4 != null) {
                        function4.invoke($composer2, Integer.valueOf((i7 >> 21) & 14));
                        Unit unit111114 = Unit.INSTANCE;
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.startReplaceGroup(-334874764);
                    ComposerKt.sourceInformation($composer2, "1703@77620L11,1701@77467L214");
                    if (showDivider) {
                        BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, Dp.constructor-impl(14), 0.0f, HISTORY_COLLAPSED_COUNT, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer2, 0);
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    r24.endNode();
                    ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function5 = function4;
                } else {
                    localMap$iv$iv2 = localMap$iv$iv;
                    measurePolicy$iv4 = measurePolicy$iv3;
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv1111);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv1111, ComposeUiNode.Companion.getSetModifier());
                int i11111111111 = ($changed$iv$iv$iv1111 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i11111111112 = ((384 >> 6) & 112) | 6;
                RowScope $this$RestoreSourceRow_Y2L_72g_u24lambda_u24165_u24lambda_u241613 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 1777708108, "C1673@76294L278,1679@76585L29,1680@76627L759:BackupAndRestoreScreen.kt#dyv0on");
                Modifier modifier$iv1115 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30)), iconColor, RoundedCornerShapeKt.getCircleShape());
                Alignment contentAlignment$iv10 = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv10, false);
                int $changed$iv$iv1115 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv1113 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1115 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1115);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv1115 = (($changed$iv$iv1115 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str8);
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv4);
                } else {
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv1113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv1115 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    measurePolicy$iv6 = measurePolicy$iv5;
                    propagateMinConstraints$iv = false;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv1115, ComposeUiNode.Companion.getSetModifier());
                    int i11111111113 = ($changed$iv$iv$iv1115 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope19 = BoxScopeInstance.INSTANCE;
                    int i11111111114 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1118855850, "C1677@76468L90:BackupAndRestoreScreen.kt#dyv0on");
                    IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17)), Color.Companion.getWhite-0d7_KjU(), $composer2, (i7 & 14) | 3504, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer2, 6);
                    Modifier modifier$iv1116 = RowScope.weight$default($this$RestoreSourceRow_Y2L_72g_u24lambda_u24165_u24lambda_u241613, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv112 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv112 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv115 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv112, horizontalAlignment$iv112, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv1116 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv1114 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1116 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1116);
                    factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv1116 = (($changed$iv$iv1116 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str8);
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
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv115, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv1114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv1116 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv1116);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv1116, ComposeUiNode.Companion.getSetModifier());
                    int i11111111115 = ($changed$iv$iv$iv1116 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope114 = ColumnScopeInstance.INSTANCE;
                    int i11111111116 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1118633611, "C1683@76748L10,1684@76812L11,1681@76673L177:BackupAndRestoreScreen.kt#dyv0on");
                    TextKt.Text--4IGK_g(label, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, (i7 >> 6) & 14, 0, 65530);
                    $composer2.startReplaceGroup(1349399340);
                    ComposerKt.sourceInformation($composer2, "*1691@77133L10,1692@77201L11,1689@77053L301");
                    if (subtitle2 != null) {
                        String it19 = subtitle2;
                        TextKt.Text--4IGK_g(it19, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 3120, 55290);
                        Unit unit111115 = Unit.INSTANCE;
                        Unit unit111116 = Unit.INSTANCE;
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.startReplaceGroup(334474652);
                    ComposerKt.sourceInformation($composer2, "1698@77409L8");
                    function4 = function3;
                    if (function4 != null) {
                        function4.invoke($composer2, Integer.valueOf((i7 >> 21) & 14));
                        Unit unit111117 = Unit.INSTANCE;
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.startReplaceGroup(-334874764);
                    ComposerKt.sourceInformation($composer2, "1703@77620L11,1701@77467L214");
                    if (showDivider) {
                        BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, Dp.constructor-impl(14), 0.0f, HISTORY_COLLAPSED_COUNT, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer2, 0);
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    r24.endNode();
                    ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function5 = function4;
                } else {
                    measurePolicy$iv6 = measurePolicy$iv5;
                    propagateMinConstraints$iv = false;
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv1115);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv1115, ComposeUiNode.Companion.getSetModifier());
                int i11111111117 = ($changed$iv$iv$iv1115 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope110 = BoxScopeInstance.INSTANCE;
                int i11111111118 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1118855850, "C1677@76468L90:BackupAndRestoreScreen.kt#dyv0on");
                IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17)), Color.Companion.getWhite-0d7_KjU(), $composer2, (i7 & 14) | 3504, 0);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer2, 6);
                Modifier modifier$iv1117 = RowScope.weight$default($this$RestoreSourceRow_Y2L_72g_u24lambda_u24165_u24lambda_u241613, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv113 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv113 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv116 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv113, horizontalAlignment$iv113, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv1117 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv1115 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1117 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1117);
                factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv1117 = (($changed$iv$iv1117 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str8);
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
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv116, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv1115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv1117 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv1117);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv1117, ComposeUiNode.Companion.getSetModifier());
                int i11111111119 = ($changed$iv$iv$iv1117 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope115 = ColumnScopeInstance.INSTANCE;
                int i111111111110 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1118633611, "C1683@76748L10,1684@76812L11,1681@76673L177:BackupAndRestoreScreen.kt#dyv0on");
                TextKt.Text--4IGK_g(label, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, (i7 >> 6) & 14, 0, 65530);
                $composer2.startReplaceGroup(1349399340);
                ComposerKt.sourceInformation($composer2, "*1691@77133L10,1692@77201L11,1689@77053L301");
                if (subtitle2 != null) {
                    String it110 = subtitle2;
                    TextKt.Text--4IGK_g(it110, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 3120, 55290);
                    Unit unit111118 = Unit.INSTANCE;
                    Unit unit111119 = Unit.INSTANCE;
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.startReplaceGroup(334474652);
                ComposerKt.sourceInformation($composer2, "1698@77409L8");
                function4 = function3;
                if (function4 != null) {
                    function4.invoke($composer2, Integer.valueOf((i7 >> 21) & 14));
                    Unit unit1111110 = Unit.INSTANCE;
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.startReplaceGroup(-334874764);
                ComposerKt.sourceInformation($composer2, "1703@77620L11,1701@77467L214");
                if (showDivider) {
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, Dp.constructor-impl(14), 0.0f, HISTORY_COLLAPSED_COUNT, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer2, 0);
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                r24.endNode();
                ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function5 = function4;
            } else {
                measurePolicy$iv2 = measurePolicy$iv;
                str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv120);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv120, ComposeUiNode.Companion.getSetModifier());
            int i24 = ($changed$iv$iv$iv120 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope116 = ColumnScopeInstance.INSTANCE;
            int i124 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1792611135, "C1665@75950L1477:BackupAndRestoreScreen.kt#dyv0on");
            Modifier modifier7 = SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(56), 0.0f, 2, (Object) null);
            if (enabled) {
                i8 = -1159599143;
                modifier = ClickableKt.clickable-oSLSa3U$default(Modifier.Companion, false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null);
            } else {
                i8 = -1159599143;
                modifier = Modifier.Companion;
            }
            Modifier modifier$iv1118 = PaddingKt.padding-VpY3zN4(modifier7.then(modifier), Dp.constructor-impl(14), Dp.constructor-impl(12));
            Alignment.Vertical verticalAlignment$iv6 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv6 = Arrangement.INSTANCE.getStart();
            measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, verticalAlignment$iv6, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv1118 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, i8, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv1118 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1118);
            factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv1118 = (($changed$iv$iv1118 << 6) & 896) | 6;
            String str9 = str2;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str9);
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv3);
            } else {
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv1118 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                localMap$iv$iv2 = localMap$iv$iv;
                measurePolicy$iv4 = measurePolicy$iv3;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv1118, ComposeUiNode.Companion.getSetModifier());
                int i111111111111 = ($changed$iv$iv$iv1118 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i111111111112 = ((384 >> 6) & 112) | 6;
                RowScope $this$RestoreSourceRow_Y2L_72g_u24lambda_u24165_u24lambda_u241614 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 1777708108, "C1673@76294L278,1679@76585L29,1680@76627L759:BackupAndRestoreScreen.kt#dyv0on");
                Modifier modifier$iv1119 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30)), iconColor, RoundedCornerShapeKt.getCircleShape());
                Alignment contentAlignment$iv11 = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv11, false);
                int $changed$iv$iv1119 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv1116 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1119 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1119);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv1119 = (($changed$iv$iv1119 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str9);
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv4);
                } else {
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv1116, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv1119 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    measurePolicy$iv6 = measurePolicy$iv5;
                    propagateMinConstraints$iv = false;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv1119, ComposeUiNode.Companion.getSetModifier());
                    int i111111111113 = ($changed$iv$iv$iv1119 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope111 = BoxScopeInstance.INSTANCE;
                    int i111111111114 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1118855850, "C1677@76468L90:BackupAndRestoreScreen.kt#dyv0on");
                    IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17)), Color.Companion.getWhite-0d7_KjU(), $composer2, (i7 & 14) | 3504, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer2, 6);
                    Modifier modifier$iv11110 = RowScope.weight$default($this$RestoreSourceRow_Y2L_72g_u24lambda_u24165_u24lambda_u241614, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv114 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv114 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv117 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv114, horizontalAlignment$iv114, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv11110 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv1117 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11110 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11110);
                    factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv11110 = (($changed$iv$iv11110 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str9);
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
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv117, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv1117, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv11110 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv11110);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv11110, ComposeUiNode.Companion.getSetModifier());
                    int i111111111115 = ($changed$iv$iv$iv11110 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope117 = ColumnScopeInstance.INSTANCE;
                    int i111111111116 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1118633611, "C1683@76748L10,1684@76812L11,1681@76673L177:BackupAndRestoreScreen.kt#dyv0on");
                    TextKt.Text--4IGK_g(label, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, (i7 >> 6) & 14, 0, 65530);
                    $composer2.startReplaceGroup(1349399340);
                    ComposerKt.sourceInformation($composer2, "*1691@77133L10,1692@77201L11,1689@77053L301");
                    if (subtitle2 != null) {
                        String it111 = subtitle2;
                        TextKt.Text--4IGK_g(it111, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 3120, 55290);
                        Unit unit1111111 = Unit.INSTANCE;
                        Unit unit1111112 = Unit.INSTANCE;
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.startReplaceGroup(334474652);
                    ComposerKt.sourceInformation($composer2, "1698@77409L8");
                    function4 = function3;
                    if (function4 != null) {
                        function4.invoke($composer2, Integer.valueOf((i7 >> 21) & 14));
                        Unit unit1111113 = Unit.INSTANCE;
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.startReplaceGroup(-334874764);
                    ComposerKt.sourceInformation($composer2, "1703@77620L11,1701@77467L214");
                    if (showDivider) {
                        BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, Dp.constructor-impl(14), 0.0f, HISTORY_COLLAPSED_COUNT, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer2, 0);
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    r24.endNode();
                    ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function5 = function4;
                } else {
                    measurePolicy$iv6 = measurePolicy$iv5;
                    propagateMinConstraints$iv = false;
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv1119);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv1119, ComposeUiNode.Companion.getSetModifier());
                int i111111111117 = ($changed$iv$iv$iv1119 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope112 = BoxScopeInstance.INSTANCE;
                int i111111111118 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1118855850, "C1677@76468L90:BackupAndRestoreScreen.kt#dyv0on");
                IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17)), Color.Companion.getWhite-0d7_KjU(), $composer2, (i7 & 14) | 3504, 0);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer2, 6);
                Modifier modifier$iv11111 = RowScope.weight$default($this$RestoreSourceRow_Y2L_72g_u24lambda_u24165_u24lambda_u241614, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv115 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv115 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv118 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv115, horizontalAlignment$iv115, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv11111 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv1118 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11111 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11111);
                factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv11111 = (($changed$iv$iv11111 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str9);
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
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv118, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv1118, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv11111 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv11111);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv11111, ComposeUiNode.Companion.getSetModifier());
                int i111111111119 = ($changed$iv$iv$iv11111 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope118 = ColumnScopeInstance.INSTANCE;
                int i1111111111110 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1118633611, "C1683@76748L10,1684@76812L11,1681@76673L177:BackupAndRestoreScreen.kt#dyv0on");
                TextKt.Text--4IGK_g(label, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, (i7 >> 6) & 14, 0, 65530);
                $composer2.startReplaceGroup(1349399340);
                ComposerKt.sourceInformation($composer2, "*1691@77133L10,1692@77201L11,1689@77053L301");
                if (subtitle2 != null) {
                    String it112 = subtitle2;
                    TextKt.Text--4IGK_g(it112, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 3120, 55290);
                    Unit unit1111114 = Unit.INSTANCE;
                    Unit unit1111115 = Unit.INSTANCE;
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.startReplaceGroup(334474652);
                ComposerKt.sourceInformation($composer2, "1698@77409L8");
                function4 = function3;
                if (function4 != null) {
                    function4.invoke($composer2, Integer.valueOf((i7 >> 21) & 14));
                    Unit unit1111116 = Unit.INSTANCE;
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.startReplaceGroup(-334874764);
                ComposerKt.sourceInformation($composer2, "1703@77620L11,1701@77467L214");
                if (showDivider) {
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, Dp.constructor-impl(14), 0.0f, HISTORY_COLLAPSED_COUNT, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer2, 0);
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                r24.endNode();
                ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function5 = function4;
            } else {
                localMap$iv$iv2 = localMap$iv$iv;
                measurePolicy$iv4 = measurePolicy$iv3;
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv1118);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv1118, ComposeUiNode.Companion.getSetModifier());
            int i1111111111111 = ($changed$iv$iv$iv1118 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i1111111111112 = ((384 >> 6) & 112) | 6;
            RowScope $this$RestoreSourceRow_Y2L_72g_u24lambda_u24165_u24lambda_u241615 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 1777708108, "C1673@76294L278,1679@76585L29,1680@76627L759:BackupAndRestoreScreen.kt#dyv0on");
            Modifier modifier$iv11112 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30)), iconColor, RoundedCornerShapeKt.getCircleShape());
            Alignment contentAlignment$iv12 = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv12, false);
            int $changed$iv$iv11112 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv1119 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv11112 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11112);
            factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv11112 = (($changed$iv$iv11112 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str9);
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv4);
            } else {
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv1119, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv11112 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                measurePolicy$iv6 = measurePolicy$iv5;
                propagateMinConstraints$iv = false;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11112, ComposeUiNode.Companion.getSetModifier());
                int i1111111111113 = ($changed$iv$iv$iv11112 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope113 = BoxScopeInstance.INSTANCE;
                int i1111111111114 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1118855850, "C1677@76468L90:BackupAndRestoreScreen.kt#dyv0on");
                IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17)), Color.Companion.getWhite-0d7_KjU(), $composer2, (i7 & 14) | 3504, 0);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer2, 6);
                Modifier modifier$iv11113 = RowScope.weight$default($this$RestoreSourceRow_Y2L_72g_u24lambda_u24165_u24lambda_u241615, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv116 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv116 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv119 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv116, horizontalAlignment$iv116, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv11113 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv11110 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11113 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11113);
                factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv11113 = (($changed$iv$iv11113 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str9);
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
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv119, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv11110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv11113 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv11113);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv11113, ComposeUiNode.Companion.getSetModifier());
                int i1111111111115 = ($changed$iv$iv$iv11113 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope119 = ColumnScopeInstance.INSTANCE;
                int i1111111111116 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1118633611, "C1683@76748L10,1684@76812L11,1681@76673L177:BackupAndRestoreScreen.kt#dyv0on");
                TextKt.Text--4IGK_g(label, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, (i7 >> 6) & 14, 0, 65530);
                $composer2.startReplaceGroup(1349399340);
                ComposerKt.sourceInformation($composer2, "*1691@77133L10,1692@77201L11,1689@77053L301");
                if (subtitle2 != null) {
                    String it113 = subtitle2;
                    TextKt.Text--4IGK_g(it113, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 3120, 55290);
                    Unit unit1111117 = Unit.INSTANCE;
                    Unit unit1111118 = Unit.INSTANCE;
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.startReplaceGroup(334474652);
                ComposerKt.sourceInformation($composer2, "1698@77409L8");
                function4 = function3;
                if (function4 != null) {
                    function4.invoke($composer2, Integer.valueOf((i7 >> 21) & 14));
                    Unit unit1111119 = Unit.INSTANCE;
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.startReplaceGroup(-334874764);
                ComposerKt.sourceInformation($composer2, "1703@77620L11,1701@77467L214");
                if (showDivider) {
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, Dp.constructor-impl(14), 0.0f, HISTORY_COLLAPSED_COUNT, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer2, 0);
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                r24.endNode();
                ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                ComposerKt.sourceInformationMarkerEnd((Composer) r24);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function5 = function4;
            } else {
                measurePolicy$iv6 = measurePolicy$iv5;
                propagateMinConstraints$iv = false;
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv11112);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11112, ComposeUiNode.Companion.getSetModifier());
            int i1111111111117 = ($changed$iv$iv$iv11112 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope114 = BoxScopeInstance.INSTANCE;
            int i1111111111118 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1118855850, "C1677@76468L90:BackupAndRestoreScreen.kt#dyv0on");
            IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17)), Color.Companion.getWhite-0d7_KjU(), $composer2, (i7 & 14) | 3504, 0);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer2, 6);
            Modifier modifier$iv11114 = RowScope.weight$default($this$RestoreSourceRow_Y2L_72g_u24lambda_u24165_u24lambda_u241615, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv117 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv117 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv1110 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv117, horizontalAlignment$iv117, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv11114 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv11111 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv11114 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11114);
            factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv11114 = (($changed$iv$iv11114 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str9);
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
            $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv1110, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv11111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv11114 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv11114);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv11114, ComposeUiNode.Companion.getSetModifier());
            int i1111111111119 = ($changed$iv$iv$iv11114 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope1110 = ColumnScopeInstance.INSTANCE;
            int i11111111111110 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1118633611, "C1683@76748L10,1684@76812L11,1681@76673L177:BackupAndRestoreScreen.kt#dyv0on");
            TextKt.Text--4IGK_g(label, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, (i7 >> 6) & 14, 0, 65530);
            $composer2.startReplaceGroup(1349399340);
            ComposerKt.sourceInformation($composer2, "*1691@77133L10,1692@77201L11,1689@77053L301");
            if (subtitle2 != null) {
                String it114 = subtitle2;
                TextKt.Text--4IGK_g(it114, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 3120, 55290);
                Unit unit11111110 = Unit.INSTANCE;
                Unit unit11111111 = Unit.INSTANCE;
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.startReplaceGroup(334474652);
            ComposerKt.sourceInformation($composer2, "1698@77409L8");
            function4 = function3;
            if (function4 != null) {
                function4.invoke($composer2, Integer.valueOf((i7 >> 21) & 14));
                Unit unit11111112 = Unit.INSTANCE;
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.startReplaceGroup(-334874764);
            ComposerKt.sourceInformation($composer2, "1703@77620L11,1701@77467L214");
            if (showDivider) {
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, Dp.constructor-impl(14), 0.0f, HISTORY_COLLAPSED_COUNT, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer2, 0);
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            r24.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer) r24);
            ComposerKt.sourceInformationMarkerEnd((Composer) r24);
            ComposerKt.sourceInformationMarkerEnd((Composer) r24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function5 = function4;
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final String str10 = subtitle2;
            final Function2 function7 = function5;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return BackupAndRestoreScreenKt.RestoreSourceRow_Y2L_72g$lambda$166(icon, iconColor, label, enabled, function0, showDivider, str10, function7, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void ServerPackagePicker(final BackupViewModel vm, final RcloneRemoteStore.Remote remote, final Function0<Unit> function0, Composer $composer, int $changed) {
        Composer $composer2;
        final int i;
        final Function0<Unit> function1;
        Composer $composer3 = $composer.startRestartGroup(622497827);
        ComposerKt.sourceInformation($composer3, "C(ServerPackagePicker)P(2,1)1724@78355L16,1725@78404L16,1726@78453L16,1755@79632L114,1730@78542L21,1731@78580L998,1728@78475L1278:BackupAndRestoreScreen.kt#dyv0on");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(vm) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(remote) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(622497827, $dirty2, -1, "com.openminis.app.ui.settings.backup.ServerPackagePicker (BackupAndRestoreScreen.kt:1723)");
            }
            State serverPackages$delegate = SnapshotStateKt.collectAsState(vm.getServerPackages(), (CoroutineContext) null, $composer3, 0, 1);
            State running$delegate = SnapshotStateKt.collectAsState(vm.isRunning(), (CoroutineContext) null, $composer3, 0, 1);
            State status$delegate = SnapshotStateKt.collectAsState(vm.getStatusText(), (CoroutineContext) null, $composer3, 0, 1);
            $composer2 = $composer3;
            i = $changed;
            function1 = function0;
            AndroidAlertDialog_androidKt.AlertDialog-Oix01E0(function0, ComposableSingletons$BackupAndRestoreScreenKt.INSTANCE.m76getLambda12$app_githubDebug(), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-1297117543, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt.ServerPackagePicker.1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C1756@79646L90:BackupAndRestoreScreen.kt#dyv0on");
                    if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1297117543, $changed2, -1, "com.openminis.app.ui.settings.backup.ServerPackagePicker.<anonymous> (BackupAndRestoreScreen.kt:1756)");
                    }
                    MinisButtonKt.MinisTextButton(function0, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$BackupAndRestoreScreenKt.INSTANCE.m77getLambda13$app_githubDebug(), $composer4, 805306368, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), (Function2) null, ComposableLambdaKt.rememberComposableLambda(597216343, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt.ServerPackagePicker.2
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C1730@78544L17:BackupAndRestoreScreen.kt#dyv0on");
                    if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(597216343, $changed2, -1, "com.openminis.app.ui.settings.backup.ServerPackagePicker.<anonymous> (BackupAndRestoreScreen.kt:1730)");
                    }
                    TextKt.Text--4IGK_g(remote.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), ComposableLambdaKt.rememberComposableLambda(1544383286, true, new C00743(running$delegate, status$delegate, serverPackages$delegate, vm, remote, function0), $composer3, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, (($dirty2 >> 6) & 14) | 1772592, 0, 16276);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            function1 = function0;
            $composer2 = $composer3;
            i = $changed;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda45
                public final Object invoke(Object obj, Object obj2) {
                    return BackupAndRestoreScreenKt.ServerPackagePicker$lambda$170(vm, remote, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<RcloneChunkedUpload.RemotePackage> ServerPackagePicker$lambda$167(State<? extends List<RcloneChunkedUpload.RemotePackage>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ServerPackagePicker$lambda$168(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ServerPackagePicker$lambda$169(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$ServerPackagePicker$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BackupAndRestoreScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C00743 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ RcloneRemoteStore.Remote $remote;
        final /* synthetic */ State<Boolean> $running$delegate;
        final /* synthetic */ State<List<RcloneChunkedUpload.RemotePackage>> $serverPackages$delegate;
        final /* synthetic */ State<String> $status$delegate;
        final /* synthetic */ BackupViewModel $vm;

        /* JADX WARN: Multi-variable type inference failed */
        C00743(State<Boolean> state, State<String> state2, State<? extends List<RcloneChunkedUpload.RemotePackage>> state3, BackupViewModel backupViewModel, RcloneRemoteStore.Remote remote, Function0<Unit> function0) {
            this.$running$delegate = state;
            this.$status$delegate = state2;
            this.$serverPackages$delegate = state3;
            this.$vm = backupViewModel;
            this.$remote = remote;
            this.$onDismiss = function0;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0 factory$iv$iv$iv;
            ComposerKt.sourceInformation($composer, "C:BackupAndRestoreScreen.kt#dyv0on");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1544383286, $changed, -1, "com.openminis.app.ui.settings.backup.ServerPackagePicker.<anonymous> (BackupAndRestoreScreen.kt:1732)");
                }
                if (BackupAndRestoreScreenKt.ServerPackagePicker$lambda$168(this.$running$delegate)) {
                    $composer.startReplaceGroup(-42340638);
                    ComposerKt.sourceInformation($composer, "1733@78628L55");
                    String strServerPackagePicker$lambda$169 = BackupAndRestoreScreenKt.ServerPackagePicker$lambda$169(this.$status$delegate);
                    $composer.startReplaceGroup(-42340484);
                    ComposerKt.sourceInformation($composer, "1733@78643L39");
                    if (strServerPackagePicker$lambda$169 == null) {
                        strServerPackagePicker$lambda$169 = StringResources_androidKt.stringResource(R.string.backup_reading, $composer, 0);
                    }
                    $composer.endReplaceGroup();
                    TextKt.Text--4IGK_g(strServerPackagePicker$lambda$169, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
                    $composer.endReplaceGroup();
                } else if (BackupAndRestoreScreenKt.ServerPackagePicker$lambda$167(this.$serverPackages$delegate).isEmpty()) {
                    $composer.startReplaceGroup(-42336797);
                    ComposerKt.sourceInformation($composer, "1735@78753L50,1735@78748L56");
                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.backup_server_no_packages, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-42333536);
                    ComposerKt.sourceInformation($composer, "1736@78860L21,1736@78829L725");
                    Modifier modifier$iv = ScrollKt.verticalScroll$default(Modifier.Companion, ScrollKt.rememberScrollState(0, $composer, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
                    State<List<RcloneChunkedUpload.RemotePackage>> state = this.$serverPackages$delegate;
                    final BackupViewModel backupViewModel = this.$vm;
                    final RcloneRemoteStore.Remote remote = this.$remote;
                    final Function0<Unit> function0 = this.$onDismiss;
                    ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                    Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        factory$iv$iv$iv = factory$iv$iv$iv2;
                        $composer.createNode(factory$iv$iv$iv);
                    } else {
                        factory$iv$iv$iv = factory$iv$iv$iv2;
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
                    int $changed$iv = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                    int i = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, 1550270115, "C:BackupAndRestoreScreen.kt#dyv0on");
                    $composer.startReplaceGroup(-1335464143);
                    ComposerKt.sourceInformation($composer, "*1739@79015L378,1748@79433L54,1738@78962L552");
                    Iterable $this$forEach$iv = BackupAndRestoreScreenKt.ServerPackagePicker$lambda$167(state);
                    int $i$f$forEach = 0;
                    Iterator it = $this$forEach$iv.iterator();
                    while (it.hasNext()) {
                        Object element$iv = it.next();
                        Iterable $this$forEach$iv2 = $this$forEach$iv;
                        final RcloneChunkedUpload.RemotePackage pkg = (RcloneChunkedUpload.RemotePackage) element$iv;
                        int $i$f$forEach2 = $i$f$forEach;
                        int $changed$iv2 = $changed$iv;
                        Modifier materialized$iv$iv2 = materialized$iv$iv;
                        Iterator it2 = it;
                        Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-980127642, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$ServerPackagePicker$3$1$1$1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer2, int $changed2) {
                                ComposerKt.sourceInformation($composer2, "C1741@79091L237,1740@79049L314:BackupAndRestoreScreen.kt#dyv0on");
                                if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-980127642, $changed2, -1, "com.openminis.app.ui.settings.backup.ServerPackagePicker.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BackupAndRestoreScreen.kt:1740)");
                                    }
                                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.backup_pkg_row, new Object[]{pkg.getDisplayName(), BackupAndRestoreScreenKt.humanBytes(pkg.getSize())}, $composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer2.skipToGroupEnd();
                            }
                        }, $composer, 54);
                        $composer.startReplaceGroup(1100333055);
                        ComposerKt.sourceInformation($composer, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                        boolean invalid$iv = $composer.changedInstance(backupViewModel) | $composer.changed(pkg) | $composer.changedInstance(remote) | $composer.changed(function0);
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$ServerPackagePicker$3$$ExternalSyntheticLambda0
                                public final Object invoke() {
                                    return BackupAndRestoreScreenKt.C00743.invoke$lambda$3$lambda$2$lambda$1$lambda$0(backupViewModel, pkg, remote, function0);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        $composer.endReplaceGroup();
                        AndroidMenu_androidKt.DropdownMenuItem(function2RememberComposableLambda, (Function0) it$iv, (Modifier) null, (Function2) null, (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 6, 508);
                        $this$forEach$iv = $this$forEach$iv2;
                        $i$f$forEach = $i$f$forEach2;
                        $changed$iv = $changed$iv2;
                        materialized$iv$iv = materialized$iv$iv2;
                        it = it2;
                    }
                    $composer.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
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
        public static final Unit invoke$lambda$3$lambda$2$lambda$1$lambda$0(BackupViewModel $vm, RcloneChunkedUpload.RemotePackage $pkg, RcloneRemoteStore.Remote $remote, Function0 $onDismiss) {
            $vm.downloadServerPackage($pkg, $remote);
            $onDismiss.invoke();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void InfoLine(final String label, final String value, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(1674866640);
        ComposerKt.sourceInformation($composer3, "C(InfoLine)1765@79904L288:BackupAndRestoreScreen.kt#dyv0on");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(value) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1674866640, $dirty2, -1, "com.openminis.app.ui.settings.backup.InfoLine (BackupAndRestoreScreen.kt:1764)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(4), 1, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i2 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1395150348, "C1769@80075L11,1769@80041L63,1770@80113L73:BackupAndRestoreScreen.kt#dyv0on");
            $composer2 = $composer3;
            TextKt.Text--4IGK_g(label, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, $dirty2 & 14, 0, 131066);
            TextKt.Text--4IGK_g(value, (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, (($dirty2 >> 3) & 14) | 196608, 0, 131038);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda42
                public final Object invoke(Object obj, Object obj2) {
                    return BackupAndRestoreScreenKt.InfoLine$lambda$172(label, value, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:122:0x0283  */
    /* JADX WARN: Code duplicated, block: B:124:0x029a  */
    /* JADX WARN: Code duplicated, block: B:125:0x029c  */
    /* JADX WARN: Code duplicated, block: B:128:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:129:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:139:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:142:0x0375  */
    /* JADX WARN: Code duplicated, block: B:145:0x0381  */
    /* JADX WARN: Code duplicated, block: B:146:0x0385  */
    /* JADX WARN: Code duplicated, block: B:149:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:152:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:153:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:157:0x049a  */
    /* JADX WARN: Code duplicated, block: B:160:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:161:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:164:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:168:0x04f3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:172:0x062d  */
    /* JADX WARN: Code duplicated, block: B:175:0x0639  */
    /* JADX WARN: Code duplicated, block: B:176:0x063f  */
    /* JADX WARN: Code duplicated, block: B:179:0x0670  */
    /* JADX WARN: Code duplicated, block: B:183:0x0686 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:187:0x0724  */
    /* JADX WARN: Code duplicated, block: B:190:0x0809  */
    /* JADX WARN: Code duplicated, block: B:193:0x0880  */
    /* JADX INFO: renamed from: CategorySwitchRow-lVb_Clg, reason: not valid java name */
    public static final void m32CategorySwitchRowlVb_Clg(final String title, final ImageVector icon, final long iconColor, final boolean checked, final Function1<? super Boolean, Unit> function1, String subtitle, boolean enabled, boolean showDivider, Composer $composer, final int $changed, final int i) {
        boolean z;
        String subtitle2;
        boolean enabled2;
        boolean showDivider2;
        Function0 factory$iv$iv$iv;
        CompositionLocalMap localMap$iv$iv;
        MeasurePolicy measurePolicy$iv;
        Modifier modifier;
        Modifier modifier2;
        MeasurePolicy measurePolicy$iv2;
        int compositeKeyHash$iv$iv;
        CompositionLocalMap localMap$iv$iv2;
        Function0 factory$iv$iv$iv2;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        MeasurePolicy measurePolicy$iv3;
        CompositionLocalMap localMap$iv$iv3;
        int compositeKeyHash$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Function0 factory$iv$iv$iv4;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        int compositeKeyHash$iv$iv3;
        Function0 factory$iv$iv$iv5;
        Function0 factory$iv$iv$iv6;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        boolean z2;
        boolean z3;
        boolean invalid$iv;
        Object it$iv;
        Composer $composer2 = $composer.startRestartGroup(-694148224);
        ComposerKt.sourceInformation($composer2, "C(CategorySwitchRow)P(7,2,3:c#ui.graphics.Color!1,4,6)1794@80947L2105:BackupAndRestoreScreen.kt#dyv0on");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(title) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(icon) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(iconColor) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(checked) ? 2048 : 1024;
        }
        if ((i & 16) != 0) {
            $dirty |= 24576;
        } else if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 16384 : 8192;
        }
        int i2 = i & 32;
        if (i2 != 0) {
            $dirty |= 196608;
        } else if ((196608 & $changed) == 0) {
            $dirty |= $composer2.changed(subtitle) ? 131072 : 65536;
        }
        int i3 = i & 64;
        if (i3 != 0) {
            $dirty |= 1572864;
            z = enabled;
        } else if ((1572864 & $changed) == 0) {
            z = enabled;
            $dirty |= $composer2.changed(z) ? 1048576 : 524288;
        } else {
            z = enabled;
        }
        int i4 = i & 128;
        if (i4 != 0) {
            $dirty |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty |= $composer2.changed(showDivider) ? 8388608 : 4194304;
        }
        if (($dirty & 4793491) == 4793490 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            subtitle2 = subtitle;
            showDivider2 = showDivider;
            enabled2 = z;
        } else {
            subtitle2 = i2 != 0 ? null : subtitle;
            enabled2 = i3 != 0 ? true : z;
            showDivider2 = i4 != 0 ? true : showDivider;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-694148224, $dirty, -1, "com.openminis.app.ui.settings.backup.CategorySwitchRow (BackupAndRestoreScreen.kt:1793)");
            }
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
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
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                localMap$iv$iv = localMap$iv$iv4;
                measurePolicy$iv = measurePolicy$iv4;
            } else {
                localMap$iv$iv = localMap$iv$iv4;
                measurePolicy$iv = measurePolicy$iv4;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i5 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i6 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 689275519, "C1795@80964L1755:BackupAndRestoreScreen.kt#dyv0on");
                Modifier modifier3 = SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(56), 0.0f, 2, (Object) null);
                $composer2.startReplaceGroup(2100447501);
                ComposerKt.sourceInformation($composer2, "1800@81147L29");
                modifier = Modifier.Companion;
                if (enabled2) {
                    Modifier modifier4 = modifier;
                    $composer2.startReplaceGroup(2100448479);
                    ComposerKt.sourceInformation($composer2, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                    if ((57344 & $dirty) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (($dirty & 7168) == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    invalid$iv = z2 | z3;
                    it$iv = $composer2.rememberedValue();
                    if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda16
                            public final Object invoke() {
                                return BackupAndRestoreScreenKt.CategorySwitchRow_lVb_Clg$lambda$178$lambda$174$lambda$173(function1, checked);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer2.endReplaceGroup();
                    modifier2 = ClickableKt.clickable-oSLSa3U$default(modifier4, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv, 15, (Object) null);
                } else {
                    modifier2 = modifier;
                }
                $composer2.endReplaceGroup();
                Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(modifier3.then(modifier2), Dp.constructor-impl(14), Dp.constructor-impl(12));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv2 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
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
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    measurePolicy$iv3 = measurePolicy$iv2;
                    localMap$iv$iv3 = localMap$iv$iv2;
                } else {
                    measurePolicy$iv3 = measurePolicy$iv2;
                    localMap$iv$iv3 = localMap$iv$iv2;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                    int i7 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i8 = ((384 >> 6) & 112) | 6;
                    RowScope $this$CategorySwitchRow_lVb_Clg_u24lambda_u24178_u24lambda_u24177 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer2, 929874331, "C1805@81358L391,1816@81762L29,1817@81804L764,1837@82581L28,1838@82622L87:BackupAndRestoreScreen.kt#dyv0on");
                    Modifier modifier$iv3 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30)), iconColor, RoundedCornerShapeKt.getCircleShape());
                    Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                    int $changed$iv$iv3 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                    factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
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
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv3);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                    int i9 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope = BoxScopeInstance.INSTANCE;
                    int i10 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -646369224, "C1809@81532L203:BackupAndRestoreScreen.kt#dyv0on");
                    IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17)), Color.Companion.getWhite-0d7_KjU(), $composer2, (($dirty >> 3) & 14) | 3504, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer2, 6);
                    Modifier modifier$iv4 = RowScope.weight$default($this$CategorySwitchRow_lVb_Clg_u24lambda_u24178_u24lambda_u24177, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(1));
                    ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    int $changed$iv$iv4 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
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
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv4);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                    int i11 = ($changed$iv$iv$iv4 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                    int i12 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -645934449, "C1823@82040L10,1821@81958L209:BackupAndRestoreScreen.kt#dyv0on");
                    TextKt.Text--4IGK_g(title, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, $dirty & 14, 3120, 55294);
                    $composer2.startReplaceGroup(-852113582);
                    ComposerKt.sourceInformation($composer2, "1830@82321L10,1831@82389L11,1828@82228L308");
                    if (subtitle2 != null) {
                        TextKt.Text--4IGK_g(subtitle2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 3, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, ($dirty >> 15) & 14, 3120, 55290);
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer2, 6);
                    SettingsComponentsKt.SettingsSwitch(checked, function1, (Modifier) null, enabled2, (SwitchColors) null, $composer2, (($dirty >> 9) & 14) | (($dirty >> 9) & 112) | (($dirty >> 9) & 7168), 20);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.startReplaceGroup(2100499360);
                    ComposerKt.sourceInformation($composer2, "1846@82975L11,1841@82759L277");
                    if (showDivider2) {
                        BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, Dp.constructor-impl(14), 0.0f, HISTORY_COLLAPSED_COUNT, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer2, 0);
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
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i13 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i14 = ((384 >> 6) & 112) | 6;
                RowScope $this$CategorySwitchRow_lVb_Clg_u24lambda_u24178_u24lambda_u24178 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 929874331, "C1805@81358L391,1816@81762L29,1817@81804L764,1837@82581L28,1838@82622L87:BackupAndRestoreScreen.kt#dyv0on");
                Modifier modifier$iv5 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30)), iconColor, RoundedCornerShapeKt.getCircleShape());
                Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                int $changed$iv$iv5 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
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
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv5);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                int i15 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                int i16 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -646369224, "C1809@81532L203:BackupAndRestoreScreen.kt#dyv0on");
                IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17)), Color.Companion.getWhite-0d7_KjU(), $composer2, (($dirty >> 3) & 14) | 3504, 0);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer2, 6);
                Modifier modifier$iv6 = RowScope.weight$default($this$CategorySwitchRow_lVb_Clg_u24lambda_u24178_u24lambda_u24178, Modifier.Companion, 1.0f, false, 2, (Object) null);
                Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(1));
                ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv8 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv6 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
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
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv6);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                int i17 = ($changed$iv$iv$iv6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                int i18 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -645934449, "C1823@82040L10,1821@81958L209:BackupAndRestoreScreen.kt#dyv0on");
                TextKt.Text--4IGK_g(title, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, $dirty & 14, 3120, 55294);
                $composer2.startReplaceGroup(-852113582);
                ComposerKt.sourceInformation($composer2, "1830@82321L10,1831@82389L11,1828@82228L308");
                if (subtitle2 != null) {
                    TextKt.Text--4IGK_g(subtitle2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 3, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, ($dirty >> 15) & 14, 3120, 55290);
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer2, 6);
                SettingsComponentsKt.SettingsSwitch(checked, function1, (Modifier) null, enabled2, (SwitchColors) null, $composer2, (($dirty >> 9) & 14) | (($dirty >> 9) & 112) | (($dirty >> 9) & 7168), 20);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.startReplaceGroup(2100499360);
                ComposerKt.sourceInformation($composer2, "1846@82975L11,1841@82759L277");
                if (showDivider2) {
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, Dp.constructor-impl(14), 0.0f, HISTORY_COLLAPSED_COUNT, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer2, 0);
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
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i19 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
            int i20 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 689275519, "C1795@80964L1755:BackupAndRestoreScreen.kt#dyv0on");
            Modifier modifier5 = SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(56), 0.0f, 2, (Object) null);
            $composer2.startReplaceGroup(2100447501);
            ComposerKt.sourceInformation($composer2, "1800@81147L29");
            modifier = Modifier.Companion;
            if (enabled2) {
                Modifier modifier6 = modifier;
                $composer2.startReplaceGroup(2100448479);
                ComposerKt.sourceInformation($composer2, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                if ((57344 & $dirty) == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (($dirty & 7168) == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                invalid$iv = z2 | z3;
                it$iv = $composer2.rememberedValue();
                if (!invalid$iv) {
                }
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda16
                    public final Object invoke() {
                        return BackupAndRestoreScreenKt.CategorySwitchRow_lVb_Clg$lambda$178$lambda$174$lambda$173(function1, checked);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
                it$iv = value$iv2;
                $composer2.endReplaceGroup();
                modifier2 = ClickableKt.clickable-oSLSa3U$default(modifier6, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv, 15, (Object) null);
            } else {
                modifier2 = modifier;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv7 = PaddingKt.padding-VpY3zN4(modifier5.then(modifier2), Dp.constructor-impl(14), Dp.constructor-impl(12));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv7 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
            factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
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
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                measurePolicy$iv3 = measurePolicy$iv2;
                localMap$iv$iv3 = localMap$iv$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                int i110 = ($changed$iv$iv$iv7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i111 = ((384 >> 6) & 112) | 6;
                RowScope $this$CategorySwitchRow_lVb_Clg_u24lambda_u24178_u24lambda_u24179 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 929874331, "C1805@81358L391,1816@81762L29,1817@81804L764,1837@82581L28,1838@82622L87:BackupAndRestoreScreen.kt#dyv0on");
                Modifier modifier$iv8 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30)), iconColor, RoundedCornerShapeKt.getCircleShape());
                Alignment contentAlignment$iv3 = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv9 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                int $changed$iv$iv8 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv9 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv8);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv8 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv8);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                int i112 = ($changed$iv$iv$iv8 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                int i113 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -646369224, "C1809@81532L203:BackupAndRestoreScreen.kt#dyv0on");
                IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17)), Color.Companion.getWhite-0d7_KjU(), $composer2, (($dirty >> 3) & 14) | 3504, 0);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer2, 6);
                Modifier modifier$iv9 = RowScope.weight$default($this$CategorySwitchRow_lVb_Clg_u24lambda_u24178_u24lambda_u24179, Modifier.Companion, 1.0f, false, 2, (Object) null);
                Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(1));
                ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv10 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv9 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv10 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer2, modifier$iv9);
                factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv9 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv9);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                int i114 = ($changed$iv$iv$iv9 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope5 = ColumnScopeInstance.INSTANCE;
                int i115 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -645934449, "C1823@82040L10,1821@81958L209:BackupAndRestoreScreen.kt#dyv0on");
                TextKt.Text--4IGK_g(title, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, $dirty & 14, 3120, 55294);
                $composer2.startReplaceGroup(-852113582);
                ComposerKt.sourceInformation($composer2, "1830@82321L10,1831@82389L11,1828@82228L308");
                if (subtitle2 != null) {
                    TextKt.Text--4IGK_g(subtitle2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 3, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, ($dirty >> 15) & 14, 3120, 55290);
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer2, 6);
                SettingsComponentsKt.SettingsSwitch(checked, function1, (Modifier) null, enabled2, (SwitchColors) null, $composer2, (($dirty >> 9) & 14) | (($dirty >> 9) & 112) | (($dirty >> 9) & 7168), 20);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.startReplaceGroup(2100499360);
                ComposerKt.sourceInformation($composer2, "1846@82975L11,1841@82759L277");
                if (showDivider2) {
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, Dp.constructor-impl(14), 0.0f, HISTORY_COLLAPSED_COUNT, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer2, 0);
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
                measurePolicy$iv3 = measurePolicy$iv2;
                localMap$iv$iv3 = localMap$iv$iv2;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv7);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
            int i116 = ($changed$iv$iv$iv7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i117 = ((384 >> 6) & 112) | 6;
            RowScope $this$CategorySwitchRow_lVb_Clg_u24lambda_u24178_u24lambda_u241710 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 929874331, "C1805@81358L391,1816@81762L29,1817@81804L764,1837@82581L28,1838@82622L87:BackupAndRestoreScreen.kt#dyv0on");
            Modifier modifier$iv10 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30)), iconColor, RoundedCornerShapeKt.getCircleShape());
            Alignment contentAlignment$iv4 = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv11 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
            int $changed$iv$iv10 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv11 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer2, modifier$iv10);
            factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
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
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv10 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv10);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
            int i118 = ($changed$iv$iv$iv10 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
            int i119 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -646369224, "C1809@81532L203:BackupAndRestoreScreen.kt#dyv0on");
            IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17)), Color.Companion.getWhite-0d7_KjU(), $composer2, (($dirty >> 3) & 14) | 3504, 0);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer2, 6);
            Modifier modifier$iv11 = RowScope.weight$default($this$CategorySwitchRow_lVb_Clg_u24lambda_u24178_u24lambda_u241710, Modifier.Companion, 1.0f, false, 2, (Object) null);
            Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(1));
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv5 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv12 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv5, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv11 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv12 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11);
            factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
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
            $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv12, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv11 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv11);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
            int i1110 = ($changed$iv$iv$iv11 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope6 = ColumnScopeInstance.INSTANCE;
            int i1111 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -645934449, "C1823@82040L10,1821@81958L209:BackupAndRestoreScreen.kt#dyv0on");
            TextKt.Text--4IGK_g(title, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, $dirty & 14, 3120, 55294);
            $composer2.startReplaceGroup(-852113582);
            ComposerKt.sourceInformation($composer2, "1830@82321L10,1831@82389L11,1828@82228L308");
            if (subtitle2 != null) {
                TextKt.Text--4IGK_g(subtitle2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 3, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, ($dirty >> 15) & 14, 3120, 55290);
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer2, 6);
            SettingsComponentsKt.SettingsSwitch(checked, function1, (Modifier) null, enabled2, (SwitchColors) null, $composer2, (($dirty >> 9) & 14) | (($dirty >> 9) & 112) | (($dirty >> 9) & 7168), 20);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.startReplaceGroup(2100499360);
            ComposerKt.sourceInformation($composer2, "1846@82975L11,1841@82759L277");
            if (showDivider2) {
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, Dp.constructor-impl(14), 0.0f, HISTORY_COLLAPSED_COUNT, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer2, 0);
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
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final String str = subtitle2;
            final boolean z4 = enabled2;
            final boolean z5 = showDivider2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda17
                public final Object invoke(Object obj, Object obj2) {
                    return BackupAndRestoreScreenKt.CategorySwitchRow_lVb_Clg$lambda$179(title, icon, iconColor, checked, function1, str, z4, z5, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CategorySwitchRow_lVb_Clg$lambda$178$lambda$174$lambda$173(Function1 $onCheckedChange, boolean $checked) {
        $onCheckedChange.invoke(Boolean.valueOf(!$checked));
        return Unit.INSTANCE;
    }

    public static final String categoryLabel(String key, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(key, "key");
        $composer.startReplaceGroup(-729947328);
        ComposerKt.sourceInformation($composer, "C(categoryLabel)*1860@83399L35:BackupAndRestoreScreen.kt#dyv0on");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-729947328, $changed, -1, "com.openminis.app.ui.settings.backup.categoryLabel (BackupAndRestoreScreen.kt:1860)");
        }
        BackupCategory it = BackupCategory.Companion.fromKey(key);
        String strStringResource = it == null ? null : StringResources_androidKt.stringResource(categoryNameRes(it), $composer, 0);
        if (strStringResource == null) {
            strStringResource = key;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return strStringResource;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final int categoryNameRes(BackupCategory cat) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(cat, "cat");
        switch (WhenMappings.$EnumSwitchMapping$3[cat.ordinal()]) {
            case 1:
                return R.string.backup_category_chats;
            case 2:
                return R.string.backup_category_shared_files;
            case 3:
                return R.string.backup_category_skills;
            case BackupViewModel.OPEN_STAGE_COUNT /* 4 */:
                return R.string.backup_category_memory;
            case 5:
                return R.string.backup_category_providers;
            case 6:
                return R.string.backup_category_mcp;
            case 7:
                return R.string.backup_category_env_vars;
            case 8:
                return R.string.backup_category_voice;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final ImageVector categoryIcon(BackupCategory cat) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$3[cat.ordinal()]) {
            case 1:
                return ForumKt.getForum(Icons.Outlined.INSTANCE);
            case 2:
                return DescriptionKt.getDescription(Icons.Outlined.INSTANCE);
            case 3:
                return ExtensionKt.getExtension(Icons.Outlined.INSTANCE);
            case BackupViewModel.OPEN_STAGE_COUNT /* 4 */:
                return PsychologyKt.getPsychology(Icons.Outlined.INSTANCE);
            case 5:
                return LinkKt.getLink(Icons.Outlined.INSTANCE);
            case 6:
                return LayersKt.getLayers(Icons.Outlined.INSTANCE);
            case 7:
                return TerminalKt.getTerminal(Icons.Outlined.INSTANCE);
            case 8:
                return RecordVoiceOverKt.getRecordVoiceOver(Icons.Outlined.INSTANCE);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final long categoryTint(BackupCategory cat) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$3[cat.ordinal()]) {
            case 1:
                return OmegaTokens.INSTANCE.getAccent-0d7_KjU();
            case 2:
                return OmegaTokens.INSTANCE.getAccent2-0d7_KjU();
            case 3:
                return OmegaTokens.INSTANCE.getWarn-0d7_KjU();
            case BackupViewModel.OPEN_STAGE_COUNT /* 4 */:
                return ColorKt.Color(4294913365L);
            case 5:
                return OmegaTokens.INSTANCE.getAccent2-0d7_KjU();
            case 6:
                return OmegaTokens.INSTANCE.getAccent2-0d7_KjU();
            case 7:
                return ColorKt.Color(4288840798L);
            case 8:
                return OmegaTokens.INSTANCE.getAccent2-0d7_KjU();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:42:0x0121  */
    /* JADX WARN: Code duplicated, block: B:44:0x0125  */
    /* JADX WARN: Code duplicated, block: B:45:0x014e  */
    public static final String categoryCountLabel(BackupCategory cat, BackupManifest.CategoryStat stat, Composer $composer, int $changed) {
        String strStringResource;
        $composer.startReplaceGroup(1739725354);
        ComposerKt.sourceInformation($composer, "C(categoryCountLabel):BackupAndRestoreScreen.kt#dyv0on");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1739725354, $changed, -1, "com.openminis.app.ui.settings.backup.categoryCountLabel (BackupAndRestoreScreen.kt:1918)");
        }
        if (cat == BackupCategory.CHATS && stat.getMessages() != null) {
            $composer.startReplaceGroup(-1513351565);
            ComposerKt.sourceInformation($composer, "1920@86591L139");
            int i = R.string.backup_count_chats;
            Integer messages = stat.getMessages();
            Integer numValueOf = Integer.valueOf(messages != null ? messages.intValue() : 0);
            Integer files = stat.getFiles();
            strStringResource = StringResources_androidKt.stringResource(i, new Object[]{numValueOf, Integer.valueOf(files != null ? files.intValue() : 0), humanBytes(stat.getBytes())}, $composer, 0);
            $composer.endReplaceGroup();
        } else if (cat == BackupCategory.SKILLS && stat.getFiles() != null) {
            $composer.startReplaceGroup(-1513344946);
            ComposerKt.sourceInformation($composer, "1926@86798L134");
            int i2 = R.string.backup_count_skills;
            Integer numValueOf2 = Integer.valueOf(stat.getEntries());
            Integer files2 = stat.getFiles();
            strStringResource = StringResources_androidKt.stringResource(i2, new Object[]{numValueOf2, Integer.valueOf(files2 != null ? files2.intValue() : 0), humanBytes(stat.getBytes())}, $composer, 0);
            $composer.endReplaceGroup();
        } else if (cat == BackupCategory.MCP_SERVERS) {
            $composer.startReplaceGroup(-1513339077);
            ComposerKt.sourceInformation($composer, "1932@86983L83");
            strStringResource = StringResources_androidKt.stringResource(R.string.backup_count_servers, new Object[]{Integer.valueOf(stat.getEntries()), humanBytes(stat.getBytes())}, $composer, 0);
            $composer.endReplaceGroup();
        } else if (cat == BackupCategory.PROVIDERS) {
            Integer thinkingRules = stat.getThinkingRules();
            if ((thinkingRules != null ? thinkingRules.intValue() : 0) > 0) {
                $composer.startReplaceGroup(-1513333729);
                ComposerKt.sourceInformation($composer, "1935@87148L151");
                int i3 = R.string.backup_count_providers_rules;
                Integer numValueOf3 = Integer.valueOf(stat.getEntries());
                Integer thinkingRules2 = stat.getThinkingRules();
                strStringResource = StringResources_androidKt.stringResource(i3, new Object[]{numValueOf3, Integer.valueOf(thinkingRules2 != null ? thinkingRules2.intValue() : 0), humanBytes(stat.getBytes())}, $composer, 0);
                $composer.endReplaceGroup();
            } else if (cat == BackupCategory.PROVIDERS) {
                $composer.startReplaceGroup(-1513327395);
                ComposerKt.sourceInformation($composer, "1941@87348L85");
                strStringResource = StringResources_androidKt.stringResource(R.string.backup_count_providers, new Object[]{Integer.valueOf(stat.getEntries()), humanBytes(stat.getBytes())}, $composer, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1513324231);
                ComposerKt.sourceInformation($composer, "1943@87447L81");
                strStringResource = StringResources_androidKt.stringResource(R.string.backup_count_items, new Object[]{Integer.valueOf(stat.getEntries()), humanBytes(stat.getBytes())}, $composer, 0);
                $composer.endReplaceGroup();
            }
        } else if (cat == BackupCategory.PROVIDERS) {
            $composer.startReplaceGroup(-1513327395);
            ComposerKt.sourceInformation($composer, "1941@87348L85");
            strStringResource = StringResources_androidKt.stringResource(R.string.backup_count_providers, new Object[]{Integer.valueOf(stat.getEntries()), humanBytes(stat.getBytes())}, $composer, 0);
            $composer.endReplaceGroup();
        } else {
            $composer.startReplaceGroup(-1513324231);
            ComposerKt.sourceInformation($composer, "1943@87447L81");
            strStringResource = StringResources_androidKt.stringResource(R.string.backup_count_items, new Object[]{Integer.valueOf(stat.getEntries()), humanBytes(stat.getBytes())}, $composer, 0);
            $composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return strStringResource;
    }

    public static final String humanBytes(long bytes) {
        if (bytes >= 1000000000) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%.1f GB", Arrays.copyOf(new Object[]{Double.valueOf(bytes / 1.0E9d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        if (bytes >= 1000000) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str2 = String.format("%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(bytes / 1000000.0d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }
        if (bytes < 1000) {
            return bytes + " B";
        }
        StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
        String str3 = String.format("%.0f KB", Arrays.copyOf(new Object[]{Double.valueOf(bytes / 1000.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        return str3;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:62:0x00fb  */
    private static final void RestoreProgressSection(final BackupViewModel vm, final boolean running, final boolean enabled, final String statusText, final Function0<Unit> function0, Composer $composer, final int $changed) throws NoWhenBranchMatchedException {
        Integer total;
        String name;
        String strStringResource;
        Composer $composer2 = $composer.startRestartGroup(-162610907);
        ComposerKt.sourceInformation($composer2, "C(RestoreProgressSection)P(4,2!1,3)1974@88594L16,1975@88654L16,1976@88711L25,1976@88694L42,2015@90230L253,2008@89904L579,2053@91754L23,2056@91958L433,2068@92421L168,2052@91710L890:BackupAndRestoreScreen.kt#dyv0on");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(vm) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(running) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(enabled) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(statusText) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-162610907, $dirty2, -1, "com.openminis.app.ui.settings.backup.RestoreProgressSection (BackupAndRestoreScreen.kt:1973)");
            }
            State progress$delegate = SnapshotStateKt.collectAsState(vm.getRestoreProgress(), (CoroutineContext) null, $composer2, 0, 1);
            State etaSeconds$delegate = SnapshotStateKt.collectAsState(vm.getRestoreEtaSeconds(), (CoroutineContext) null, $composer2, 0, 1);
            Object[] objArr = new Object[0];
            $composer2.startReplaceGroup(424857512);
            ComposerKt.sourceInformation($composer2, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda28
                    public final Object invoke() {
                        return BackupAndRestoreScreenKt.RestoreProgressSection$lambda$184$lambda$183();
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            final MutableState confirmStop$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) it$iv, $composer2, 48);
            BackupImporter.Progress p = RestoreProgressSection$lambda$181(progress$delegate);
            if (p == null || (total = p.getTotal()) == null) {
                total = null;
            } else {
                int it = total.intValue();
                int it2 = it > 0 ? 1 : 0;
                if (it2 == 0) {
                    total = null;
                }
            }
            Integer total2 = total;
            Float fraction = (p == null || total2 == null) ? null : Float.valueOf(RangesKt.coerceIn(p.getDone() / total2.intValue(), 0.0f, 1.0f));
            if (!running) {
                $composer2.startReplaceGroup(424866262);
                ComposerKt.sourceInformation($composer2, "1987@88984L39");
                name = StringResources_androidKt.stringResource(R.string.backup_restore, $composer2, 0);
                $composer2.endReplaceGroup();
            } else if (p == null) {
                $composer2.startReplaceGroup(424868216);
                ComposerKt.sourceInformation($composer2, "1988@89045L41");
                name = StringResources_androidKt.stringResource(R.string.backup_restoring, $composer2, 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(286093534);
                ComposerKt.sourceInformation($composer2, "1990@89128L28");
                String name2 = categoryLabel(p.getCategoryKey(), $composer2, 0);
                if (total2 != null && p.getDone() > 0) {
                    $composer2.startReplaceGroup(424881254);
                    ComposerKt.sourceInformation($composer2, "1995@89446L247");
                    String strStringResource2 = StringResources_androidKt.stringResource(R.string.backup_restoring_percent, new Object[]{name2, Integer.valueOf(RangesKt.coerceIn((int) ((((long) p.getDone()) * ((long) 100)) / ((long) total2.intValue())), 0, 100)), Integer.valueOf(p.getDone()), total2}, $composer2, 0);
                    $composer2.endReplaceGroup();
                    name = strStringResource2;
                } else if (p.getDone() > 0) {
                    $composer2.startReplaceGroup(424889966);
                    ComposerKt.sourceInformation($composer2, "2002@89724L63");
                    String strStringResource3 = StringResources_androidKt.stringResource(R.string.backup_restoring_running, new Object[]{name2, Integer.valueOf(p.getDone())}, $composer2, 0);
                    $composer2.endReplaceGroup();
                    name = strStringResource3;
                } else {
                    $composer2.startReplaceGroup(424892775);
                    ComposerKt.sourceInformation($composer2, "2003@89812L56");
                    String strStringResource4 = StringResources_androidKt.stringResource(R.string.backup_restoring_category, new Object[]{name2}, $composer2, 0);
                    $composer2.endReplaceGroup();
                    name = strStringResource4;
                }
                $composer2.endReplaceGroup();
            }
            String label = name;
            MinisButtonKt.MinisButton(function0, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), enabled, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(538293459, true, new C00671(label, running, fraction, confirmStop$delegate), $composer2, 54), $composer2, (($dirty2 >> 12) & 14) | 805306416 | ($dirty2 & 896), 504);
            $composer2.startReplaceGroup(424915571);
            ComposerKt.sourceInformation($composer2, "2043@91440L10,2044@91500L11,2041@91374L287");
            if (running) {
                RestoreEta.EtaBucket bucket = RestoreEta.INSTANCE.bucket(RestoreProgressSection$lambda$182(etaSeconds$delegate));
                $composer2.startReplaceGroup(424924204);
                ComposerKt.sourceInformation($composer2, "");
                if (bucket == null) {
                    strStringResource = null;
                } else if (bucket instanceof RestoreEta.EtaBucket.AlmostDone) {
                    $composer2.startReplaceGroup(-2055105346);
                    ComposerKt.sourceInformation($composer2, "2032@90899L48");
                    strStringResource = StringResources_androidKt.stringResource(R.string.restore_eta_almost_done, $composer2, 0);
                    $composer2.endReplaceGroup();
                } else if (bucket instanceof RestoreEta.EtaBucket.Seconds) {
                    $composer2.startReplaceGroup(-2055101494);
                    ComposerKt.sourceInformation($composer2, "2034@91019L60");
                    strStringResource = StringResources_androidKt.stringResource(R.string.restore_eta_seconds, new Object[]{Long.valueOf(((RestoreEta.EtaBucket.Seconds) bucket).getSeconds())}, $composer2, 0);
                    $composer2.endReplaceGroup();
                } else {
                    if (!(bucket instanceof RestoreEta.EtaBucket.MinutesSeconds)) {
                        $composer2.startReplaceGroup(-2055107835);
                        $composer2.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    $composer2.startReplaceGroup(-2055097030);
                    ComposerKt.sourceInformation($composer2, "2036@91158L76");
                    strStringResource = StringResources_androidKt.stringResource(R.string.restore_eta_minutes, new Object[]{Long.valueOf(((RestoreEta.EtaBucket.MinutesSeconds) bucket).getMinutes()), Long.valueOf(((RestoreEta.EtaBucket.MinutesSeconds) bucket).getSeconds())}, $composer2, 0);
                    $composer2.endReplaceGroup();
                }
                $composer2.endReplaceGroup();
                String eta = strStringResource;
                String line = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{statusText, eta}), " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                if (line.length() > 0) {
                    TextKt.Text--4IGK_g(line, PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 48, 0, 65016);
                }
            }
            $composer2.endReplaceGroup();
            if (RestoreProgressSection$lambda$185(confirmStop$delegate)) {
                $composer2.startReplaceGroup(424954886);
                ComposerKt.sourceInformation($composer2, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                boolean invalid$iv = $composer2.changed(confirmStop$delegate);
                Object it$iv2 = $composer2.rememberedValue();
                if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda29
                        public final Object invoke() {
                            return BackupAndRestoreScreenKt.RestoreProgressSection$lambda$190$lambda$189(confirmStop$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer2.endReplaceGroup();
                AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0) it$iv2, ComposableLambdaKt.rememberComposableLambda(-1298060709, true, new AnonymousClass3(confirmStop$delegate, vm), $composer2, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-140528419, true, new AnonymousClass4(confirmStop$delegate), $composer2, 54), (Function2) null, ComposableSingletons$BackupAndRestoreScreenKt.INSTANCE.m80getLambda16$app_githubDebug(), ComposableSingletons$BackupAndRestoreScreenKt.INSTANCE.m81getLambda17$app_githubDebug(), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1772592, 0, 16276);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda30
                public final Object invoke(Object obj, Object obj2) {
                    return BackupAndRestoreScreenKt.RestoreProgressSection$lambda$191(vm, running, enabled, statusText, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final BackupImporter.Progress RestoreProgressSection$lambda$181(State<BackupImporter.Progress> state) {
        Object thisObj$iv = state.getValue();
        return (BackupImporter.Progress) thisObj$iv;
    }

    private static final Long RestoreProgressSection$lambda$182(State<Long> state) {
        Object thisObj$iv = state.getValue();
        return (Long) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState RestoreProgressSection$lambda$184$lambda$183() {
        return SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    private static final boolean RestoreProgressSection$lambda$185(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RestoreProgressSection$lambda$186(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$RestoreProgressSection$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BackupAndRestoreScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C00671 implements Function3<RowScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmStop$delegate;
        final /* synthetic */ Float $fraction;
        final /* synthetic */ String $label;
        final /* synthetic */ boolean $running;

        C00671(String str, boolean z, Float f, MutableState<Boolean> mutableState) {
            this.$label = str;
            this.$running = z;
            this.$fraction = f;
            this.$confirmStop$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((RowScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope $this$MinisButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$MinisButton, "$this$MinisButton");
            ComposerKt.sourceInformation($composer, "C*2021@90425L22,2016@90240L237:BackupAndRestoreScreen.kt#dyv0on");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed($this$MinisButton) ? 4 : 2;
            }
            int $dirty2 = $dirty;
            if (($dirty2 & 19) == 18 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(538293459, $dirty2, -1, "com.openminis.app.ui.settings.backup.RestoreProgressSection.<anonymous> (BackupAndRestoreScreen.kt:2016)");
            }
            ImageVector cloudDownload = CloudDownloadKt.getCloudDownload(Icons.Outlined.INSTANCE);
            String str = this.$label;
            boolean z = this.$running;
            Float f = this.$fraction;
            $composer.startReplaceGroup(-2055120540);
            ComposerKt.sourceInformation($composer, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$confirmStop$delegate);
            final MutableState<Boolean> mutableState = this.$confirmStop$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$RestoreProgressSection$1$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return BackupAndRestoreScreenKt.C00671.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            Function0 function0 = (Function0) it$iv;
            $composer.endReplaceGroup();
            BackupAndRestoreScreenKt.PrimaryActionContent($this$MinisButton, cloudDownload, str, z, f, this.$running ? function0 : null, $composer, $dirty2 & 14, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $confirmStop$delegate) {
            BackupAndRestoreScreenKt.RestoreProgressSection$lambda$186($confirmStop$delegate, true);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RestoreProgressSection$lambda$190$lambda$189(MutableState $confirmStop$delegate) {
        RestoreProgressSection$lambda$186($confirmStop$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$RestoreProgressSection$3, reason: invalid class name */
    /* JADX INFO: compiled from: BackupAndRestoreScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmStop$delegate;
        final /* synthetic */ BackupViewModel $vm;

        AnonymousClass3(MutableState<Boolean> mutableState, BackupViewModel backupViewModel) {
            this.$confirmStop$delegate = mutableState;
            this.$vm = backupViewModel;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C2057@91997L103,2057@91976L401:BackupAndRestoreScreen.kt#dyv0on");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1298060709, $changed, -1, "com.openminis.app.ui.settings.backup.RestoreProgressSection.<anonymous> (BackupAndRestoreScreen.kt:2057)");
            }
            $composer.startReplaceGroup(-2055070155);
            ComposerKt.sourceInformation($composer, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$confirmStop$delegate) | $composer.changedInstance(this.$vm);
            final BackupViewModel backupViewModel = this.$vm;
            final MutableState<Boolean> mutableState = this.$confirmStop$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$RestoreProgressSection$3$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return BackupAndRestoreScreenKt.AnonymousClass3.invoke$lambda$1$lambda$0(backupViewModel, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$BackupAndRestoreScreenKt.INSTANCE.m78getLambda14$app_githubDebug(), $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(BackupViewModel $vm, MutableState $confirmStop$delegate) {
            BackupAndRestoreScreenKt.RestoreProgressSection$lambda$186($confirmStop$delegate, false);
            $vm.stopRunningRestore();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$RestoreProgressSection$4, reason: invalid class name */
    /* JADX INFO: compiled from: BackupAndRestoreScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmStop$delegate;

        AnonymousClass4(MutableState<Boolean> mutableState) {
            this.$confirmStop$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $confirmStop$delegate) {
            BackupAndRestoreScreenKt.RestoreProgressSection$lambda$186($confirmStop$delegate, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C2069@92460L23,2069@92439L136:BackupAndRestoreScreen.kt#dyv0on");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-140528419, $changed, -1, "com.openminis.app.ui.settings.backup.RestoreProgressSection.<anonymous> (BackupAndRestoreScreen.kt:2069)");
            }
            $composer.startReplaceGroup(-2055055419);
            ComposerKt.sourceInformation($composer, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$confirmStop$delegate);
            final MutableState<Boolean> mutableState = this.$confirmStop$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$RestoreProgressSection$4$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return BackupAndRestoreScreenKt.AnonymousClass4.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$BackupAndRestoreScreenKt.INSTANCE.m79getLambda15$app_githubDebug(), $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ReportLine-XO-JAsU, reason: not valid java name */
    public static final void m33ReportLineXOJAsU(final String text, final ImageVector icon, final long tint, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1311714808);
        ComposerKt.sourceInformation($composer2, "C(ReportLine)P(1!,2:c#ui.graphics.Color)2088@93081L523:BackupAndRestoreScreen.kt#dyv0on");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(text) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(icon) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(tint) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1311714808, $dirty2, -1, "com.openminis.app.ui.settings.backup.ReportLine (BackupAndRestoreScreen.kt:2087)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(3), 1, (Object) null);
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv = (390 << 3) & 112;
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
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i2 = ((390 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 716200712, "C2092@93199L285,2100@93493L28,2101@93563L10,2101@93530L68:BackupAndRestoreScreen.kt#dyv0on");
            IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(1), 0.0f, 0.0f, 13, (Object) null), Dp.constructor-impl(16)), tint, $composer2, (($dirty2 >> 3) & 14) | 432 | (($dirty2 << 3) & 7168), 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer2, 6);
            TextKt.Text--4IGK_g(text, (Modifier) null, tint, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, ($dirty2 & 14) | ($dirty2 & 896), 0, 65530);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$$ExternalSyntheticLambda9
                public final Object invoke(Object obj, Object obj2) {
                    return BackupAndRestoreScreenKt.ReportLine_XO_JAsU$lambda$193(text, icon, tint, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long reportNoticeColor(Composer $composer, int $changed) {
        long jColor;
        $composer.startReplaceGroup(63140176);
        ComposerKt.sourceInformation($composer, "C(reportNoticeColor)2118@94210L10:BackupAndRestoreScreen.kt#dyv0on");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(63140176, $changed, -1, "com.openminis.app.ui.settings.backup.reportNoticeColor (BackupAndRestoreScreen.kt:2118)");
        }
        if (ChatColorsKt.getChatColors($composer, 0).isDark()) {
            jColor = ColorKt.Color(4294948685L);
        } else {
            jColor = ColorKt.Color(4290007817L);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return jColor;
    }
}
