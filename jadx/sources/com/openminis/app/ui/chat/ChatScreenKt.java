package com.openminis.app.ui.chat;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.net.Uri;
import android.widget.Toast;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.BackHandlerKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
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
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListLayoutInfo;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CheckKt;
import androidx.compose.material.icons.filled.LightbulbKt;
import androidx.compose.material.icons.filled.MenuKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.ModalBottomSheetProperties;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.SnackbarData;
import androidx.compose.material3.SnackbarHostKt;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.material3.SnackbarKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.material3.TopAppBarScrollBehavior;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.unit.Velocity;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import com.omegabot.ui.OmegaChatHooks;
import com.omegabot.ui.OmegaChatModelInfo;
import com.omegabot.ui.OmegaPolish107Kt;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.data.FileMentionIndex;
import com.openminis.app.data.SpeedTier;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.data.repository.MCPRepository;
import com.openminis.app.data.repository.MemoryRepository;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.data.repository.SkillRepository;
import com.openminis.app.diagnostics.HangDetector;
import com.openminis.app.diagnostics.JankDiag;
import com.openminis.app.diagnostics.PerfLongCtx;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.offload.OffloadPermissionManager;
import com.openminis.app.service.SessionActivityTracker;
import com.openminis.app.service.SessionUnreadStore;
import com.openminis.app.share.ShareCoordinator;
import com.openminis.app.speech.correction.VoiceCorrection;
import com.openminis.app.terminal.MinisOpenUrlBroker;
import com.openminis.app.ui.browser.BrowserExternalSchemeHandler;
import com.openminis.app.ui.browser.BrowserSheetKt;
import com.openminis.app.ui.chat.search.ChatSearchController;
import com.openminis.app.ui.chat.search.ResourceChatSearchTextSource;
import com.openminis.app.ui.chat.share.ChatShareContentKt;
import com.openminis.app.ui.chat.share.ChatShareRequest;
import com.openminis.app.ui.chat.voice.VoiceModePrefs;
import com.openminis.app.ui.chat.voice.VoiceSendGate;
import com.openminis.app.ui.components.HardwareKeyboardKt;
import com.openminis.app.ui.components.ImageGalleryItem;
import com.openminis.app.ui.components.ImageGalleryViewerKt;
import com.openminis.app.ui.components.MenuItemIconKt;
import com.openminis.app.ui.components.MinisAlertDialogKt;
import com.openminis.app.ui.components.ReopenOnResumeKt;
import com.openminis.app.ui.components.SpeedTierIcons;
import com.openminis.app.ui.components.UrlPreviewSheetKt;
import com.openminis.app.ui.media.InlineMediaPlayerKt;
import com.openminis.app.ui.preview.WebPreviewBottomSheetKt;
import com.openminis.app.ui.preview.WebPreviewFullscreenScreenKt;
import com.openminis.app.ui.preview.WebViewHolder;
import com.openminis.app.ui.sandbox.FileItem;
import com.openminis.app.ui.settings.AppearanceScreenKt;
import com.openminis.app.ui.theme.ChatColorsKt;
import com.openminis.app.ui.theme.ThemeKt;
import com.openminis.app.webapp.AddToHomeSheetKt;
import com.openminis.app.webapp.WebAppSource;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\u0086\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u001a7\u0010\u0019\u001a\u00020\u00152\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u00152\b\b\u0002\u0010\u001e\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u001f\u0010 \u001a/\u0010#\u001a\u00020$*\u00020$2\u0006\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020\u00152\b\b\u0002\u0010(\u001a\u00020\u0001H\u0002¢\u0006\u0004\b)\u0010*\u001a\u009b\u0003\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\n\b\u0002\u00103\u001a\u0004\u0018\u0001042\n\b\u0002\u00105\u001a\u0004\u0018\u0001062\n\b\u0002\u00107\u001a\u0004\u0018\u0001082\f\u00109\u001a\b\u0012\u0004\u0012\u00020,0:2\b\b\u0002\u0010;\u001a\u00020<2\u0010\b\u0002\u0010=\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010:2\u0010\b\u0002\u0010>\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010:2\b\b\u0002\u0010?\u001a\u00020<2\u000e\b\u0002\u0010@\u001a\b\u0012\u0004\u0012\u00020,0:2\u000e\b\u0002\u0010A\u001a\b\u0012\u0004\u0012\u00020,0:2#\b\u0002\u0010B\u001a\u001d\u0012\u0013\u0012\u00110.¢\u0006\f\bD\u0012\b\bE\u0012\u0004\b\b(F\u0012\u0004\u0012\u00020,0C2#\b\u0002\u0010G\u001a\u001d\u0012\u0013\u0012\u00110.¢\u0006\f\bD\u0012\b\bE\u0012\u0004\b\b(H\u0012\u0004\u0012\u00020,0C2#\b\u0002\u0010I\u001a\u001d\u0012\u0013\u0012\u00110.¢\u0006\f\bD\u0012\b\bE\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020,0C2\u000e\b\u0002\u0010J\u001a\b\u0012\u0004\u0012\u00020,0:2\u0014\b\u0002\u0010K\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020,0C2\u0014\b\u0002\u0010L\u001a\u000e\u0012\u0004\u0012\u00020M\u0012\u0004\u0012\u00020,0C2\u000e\b\u0002\u0010N\u001a\b\u0012\u0004\u0012\u00020,0:2#\b\u0002\u0010O\u001a\u001d\u0012\u0013\u0012\u00110.¢\u0006\f\bD\u0012\b\bE\u0012\u0004\b\b(P\u0012\u0004\u0012\u00020,0C2\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010RH\u0007¢\u0006\u0002\u0010S\u001a#\u0010T\u001a\u00020,2\u0006\u0010U\u001a\u00020V2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020,0:H\u0003¢\u0006\u0002\u0010X\u001aE\u0010Y\u001a\u00020,2\u0006\u0010Z\u001a\u00020V2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020V0\\2\u0012\u0010]\u001a\u000e\u0012\u0004\u0012\u00020V\u0012\u0004\u0012\u00020,0C2\f\u0010^\u001a\b\u0012\u0004\u0012\u00020,0:H\u0003¢\u0006\u0002\u0010_\u001a\u0015\u0010`\u001a\u00020.2\u0006\u0010a\u001a\u00020bH\u0003¢\u0006\u0002\u0010c\u001a\u0015\u0010d\u001a\u00020,2\u0006\u0010a\u001a\u00020bH\u0003¢\u0006\u0002\u0010e\u001a!\u0010f\u001a\u00020,2\u0006\u0010a\u001a\u00020b2\b\b\u0002\u0010g\u001a\u00020\u001bH\u0003¢\u0006\u0004\bh\u0010i\u001a\u0018\u0010j\u001a\u00020<2\u0006\u0010k\u001a\u00020.2\u0006\u0010l\u001a\u00020\u0010H\u0000\"\u0016\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0002\u0010\u0003\"\u0016\u0010\u0005\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0006\u0010\u0003\"\u0016\u0010\u0007\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\b\u0010\u0003\"\u0016\u0010\t\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\n\u0010\u0003\"\u0016\u0010\u000b\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\f\u0010\u0003\"\u0016\u0010\r\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u000e\u0010\u0003\"\u000e\u0010\u000f\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0013\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0016\"\u0010\u0010\u0017\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0016\"\u0010\u0010\u0018\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0016\"\u000e\u0010!\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\"\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000¨\u0006m²\u0006\u0010\u0010n\u001a\b\u0012\u0004\u0012\u00020o0\\X\u008a\u0084\u0002²\u0006\u0010\u0010p\u001a\b\u0012\u0004\u0012\u00020.0qX\u008a\u0084\u0002²\u0006\n\u0010r\u001a\u00020<X\u008a\u0084\u0002²\u0006\n\u0010s\u001a\u00020<X\u008a\u0084\u0002²\u0006\n\u0010t\u001a\u00020<X\u008a\u0084\u0002²\u0006\f\u0010u\u001a\u0004\u0018\u00010vX\u008a\u0084\u0002²\u0006\f\u0010w\u001a\u0004\u0018\u00010xX\u008a\u0084\u0002²\u0006\f\u0010y\u001a\u0004\u0018\u00010zX\u008a\u0084\u0002²\u0006\f\u0010{\u001a\u0004\u0018\u00010.X\u008a\u0084\u0002²\u0006\n\u0010|\u001a\u00020.X\u008a\u0084\u0002²\u0006\n\u0010}\u001a\u00020.X\u008a\u0084\u0002²\u0006\f\u0010~\u001a\u0004\u0018\u00010.X\u008a\u0084\u0002²\u0006\u0011\u0010\u007f\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010\\X\u008a\u0084\u0002²\u0006\u0012\u0010\u0081\u0001\u001a\t\u0012\u0005\u0012\u00030\u0082\u00010\\X\u008a\u0084\u0002²\u0006\u0012\u0010\u0083\u0001\u001a\t\u0012\u0005\u0012\u00030\u0084\u00010\\X\u008a\u0084\u0002²\u0006\r\u0010\u0085\u0001\u001a\u0004\u0018\u00010.X\u008a\u0084\u0002²\u0006\u000b\u0010\u0086\u0001\u001a\u00020<X\u008a\u0084\u0002²\u0006\u000b\u0010\u0087\u0001\u001a\u00020<X\u008a\u0084\u0002²\u0006\u0012\u0010\u0088\u0001\u001a\t\u0012\u0005\u0012\u00030\u0089\u00010\\X\u008a\u0084\u0002²\u0006\u000b\u0010\u008a\u0001\u001a\u00020.X\u008a\u0084\u0002²\u0006\u000b\u0010\u008b\u0001\u001a\u00020.X\u008a\u0084\u0002²\u0006\n\u0010k\u001a\u00020.X\u008a\u0084\u0002²\u0006\u000b\u0010\u008c\u0001\u001a\u00020\u0010X\u008a\u0084\u0002²\u0006\f\u0010\u008d\u0001\u001a\u00030\u008e\u0001X\u008a\u008e\u0002²\u0006\u000b\u0010\u008f\u0001\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\u000b\u0010\u0090\u0001\u001a\u00020<X\u008a\u008e\u0002²\u0006\u000b\u0010\u0091\u0001\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\u000b\u0010\u0092\u0001\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\f\u0010\u0093\u0001\u001a\u00030\u0094\u0001X\u008a\u008e\u0002²\u0006\u000b\u0010\u0095\u0001\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\u000b\u0010\u0096\u0001\u001a\u00020<X\u008a\u008e\u0002²\u0006\f\u0010\u0097\u0001\u001a\u00030\u0094\u0001X\u008a\u008e\u0002²\u0006\f\u0010\u0098\u0001\u001a\u00030\u0099\u0001X\u008a\u008e\u0002²\u0006\u000b\u0010\u009a\u0001\u001a\u00020<X\u008a\u008e\u0002²\u0006\u000b\u0010\u009b\u0001\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\u000b\u0010\u009c\u0001\u001a\u00020<X\u008a\u008e\u0002²\u0006\u000b\u0010\u009d\u0001\u001a\u00020<X\u008a\u008e\u0002²\u0006\u000b\u0010\u009e\u0001\u001a\u00020<X\u008a\u008e\u0002²\u0006\u000b\u0010\u009f\u0001\u001a\u00020<X\u008a\u008e\u0002²\u0006\u000b\u0010 \u0001\u001a\u00020<X\u008a\u008e\u0002²\u0006\u000b\u0010¡\u0001\u001a\u00020<X\u008a\u008e\u0002²\u0006\u000b\u0010¢\u0001\u001a\u00020<X\u008a\u008e\u0002²\u0006\u000b\u0010£\u0001\u001a\u00020<X\u008a\u008e\u0002²\u0006\u000b\u0010¤\u0001\u001a\u00020<X\u008a\u008e\u0002²\u0006\r\u0010¥\u0001\u001a\u0004\u0018\u00010.X\u008a\u008e\u0002²\u0006\r\u0010¦\u0001\u001a\u0004\u0018\u00010.X\u008a\u008e\u0002²\u0006\u000b\u0010§\u0001\u001a\u00020<X\u008a\u008e\u0002²\u0006\u000e\u0010¨\u0001\u001a\u0005\u0018\u00010©\u0001X\u008a\u008e\u0002²\u0006\u000b\u0010ª\u0001\u001a\u00020<X\u008a\u008e\u0002²\u0006\u000b\u0010«\u0001\u001a\u00020<X\u008a\u0084\u0002²\u0006\u000e\u0010¬\u0001\u001a\u0005\u0018\u00010\u00ad\u0001X\u008a\u008e\u0002²\u0006\r\u0010®\u0001\u001a\u0004\u0018\u00010.X\u008a\u008e\u0002²\u0006\u000b\u0010¯\u0001\u001a\u00020<X\u008a\u008e\u0002²\u0006\r\u0010°\u0001\u001a\u0004\u0018\u00010.X\u008a\u008e\u0002²\u0006\u000b\u0010±\u0001\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\u000b\u0010²\u0001\u001a\u00020<X\u008a\u008e\u0002²\u0006\u000b\u0010³\u0001\u001a\u00020<X\u008a\u008e\u0002²\u0006\u000b\u0010´\u0001\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\u000b\u0010µ\u0001\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\u000b\u0010¶\u0001\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\u000b\u0010·\u0001\u001a\u00020<X\u008a\u008e\u0002²\u0006\u000b\u0010¸\u0001\u001a\u00020<X\u008a\u008e\u0002²\u0006\u000e\u0010¹\u0001\u001a\u0005\u0018\u00010º\u0001X\u008a\u008e\u0002²\u0006\u0014\u0010»\u0001\u001a\u000b\u0012\u0005\u0012\u00030¼\u0001\u0018\u00010\\X\u008a\u008e\u0002²\u0006\u0012\u0010½\u0001\u001a\t\u0012\u0005\u0012\u00030¼\u00010\\X\u008a\u0084\u0002²\u0006\r\u0010¾\u0001\u001a\u0004\u0018\u00010.X\u008a\u008e\u0002²\u0006\u000e\u0010¿\u0001\u001a\u0005\u0018\u00010À\u0001X\u008a\u008e\u0002²\u0006\u000b\u0010Á\u0001\u001a\u00020.X\u008a\u008e\u0002²\u0006\u000b\u0010Â\u0001\u001a\u00020<X\u008a\u008e\u0002²\u0006!\u0010Ã\u0001\u001a\u0018\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030Å\u00010\\\u0012\u0004\u0012\u00020\u0010\u0018\u00010Ä\u0001X\u008a\u008e\u0002²\u0006\u000e\u0010Æ\u0001\u001a\u0005\u0018\u00010Ç\u0001X\u008a\u008e\u0002²\u0006\u000e\u0010È\u0001\u001a\u0005\u0018\u00010\u0080\u0001X\u008a\u008e\u0002²\u0006\u000e\u0010É\u0001\u001a\u0005\u0018\u00010\u00ad\u0001X\u008a\u0084\u0002²\u0006\u000b\u0010Ê\u0001\u001a\u00020<X\u008a\u0084\u0002²\u0006\u000b\u0010Ë\u0001\u001a\u00020\u0010X\u008a\u0084\u0002²\u0006\f\u0010Ì\u0001\u001a\u00030Í\u0001X\u008a\u0084\u0002²\u0006\u000b\u0010Î\u0001\u001a\u00020VX\u008a\u0084\u0002²\u0006\u000b\u0010Ï\u0001\u001a\u00020bX\u008a\u0084\u0002²\u0006\u000b\u0010Ð\u0001\u001a\u00020<X\u008a\u0084\u0002²\u0006\u000b\u0010Ñ\u0001\u001a\u00020<X\u008a\u0084\u0002²\u0006\u000b\u0010Ò\u0001\u001a\u00020<X\u008a\u0084\u0002²\u0006\u000b\u0010Ó\u0001\u001a\u00020<X\u008a\u0084\u0002²\u0006\u000b\u0010Ô\u0001\u001a\u00020<X\u008a\u0084\u0002²\u0006\u000b\u0010Õ\u0001\u001a\u00020bX\u008a\u0084\u0002²\u0006\u000b\u0010Ö\u0001\u001a\u00020<X\u008a\u0084\u0002²\u0006\u000b\u0010×\u0001\u001a\u00020bX\u008a\u0084\u0002²\u0006\u000b\u0010Ø\u0001\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\u000b\u0010Ù\u0001\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\u000e\u0010Ú\u0001\u001a\u0005\u0018\u00010Û\u0001X\u008a\u008e\u0002²\u0006\u000b\u0010Ü\u0001\u001a\u00020<X\u008a\u0084\u0002²\u0006\f\u0010Ý\u0001\u001a\u00030\u0094\u0001X\u008a\u0084\u0002²\u0006\u0019\u0010Þ\u0001\u001a\u0010\u0012\u0004\u0012\u00020.\u0012\u0005\u0012\u00030à\u00010ß\u0001X\u008a\u0084\u0002²\u0006\u0012\u0010á\u0001\u001a\t\u0012\u0005\u0012\u00030â\u00010\\X\u008a\u008e\u0002²\u0006\u000b\u0010ã\u0001\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\u000b\u0010ä\u0001\u001a\u00020<X\u008a\u008e\u0002²\u0006\r\u0010å\u0001\u001a\u0004\u0018\u00010.X\u008a\u008e\u0002²\u0006\u000b\u0010æ\u0001\u001a\u00020<X\u008a\u0084\u0002²\u0006\u000b\u0010ç\u0001\u001a\u00020<X\u008a\u0084\u0002²\u0006\u000e\u0010è\u0001\u001a\u0005\u0018\u00010é\u0001X\u008a\u008e\u0002²\u0006\u000b\u0010ê\u0001\u001a\u00020\u0010X\u008a\u0084\u0002²\u0006\u0012\u0010ë\u0001\u001a\t\u0012\u0005\u0012\u00030Û\u00010\\X\u008a\u008e\u0002²\u0006\r\u0010ì\u0001\u001a\u0004\u0018\u00010.X\u008a\u0084\u0002²\u0006\u000b\u0010í\u0001\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\u000b\u0010î\u0001\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\u000b\u0010ï\u0001\u001a\u00020<X\u008a\u0084\u0002²\u0006\u000b\u0010ð\u0001\u001a\u00020VX\u008a\u0084\u0002²\u0006\u000b\u0010ñ\u0001\u001a\u00020<X\u008a\u0084\u0002²\u0006\u000b\u0010ò\u0001\u001a\u00020<X\u008a\u0084\u0002²\u0006\u0012\u0010ó\u0001\u001a\t\u0012\u0005\u0012\u00030ô\u00010\\X\u008a\u0084\u0002²\u0006\u000b\u0010õ\u0001\u001a\u00020<X\u008a\u0084\u0002²\u0006\u000b\u0010ö\u0001\u001a\u00020\u0010X\u008a\u0084\u0002²\u0006\u000b\u0010÷\u0001\u001a\u00020<X\u008a\u0084\u0002²\u0006\u000b\u0010ø\u0001\u001a\u00020<X\u008a\u008e\u0002²\u0006\f\u0010ù\u0001\u001a\u00030ú\u0001X\u008a\u0084\u0002²\u0006\u0012\u0010û\u0001\u001a\t\u0012\u0005\u0012\u00030\u0094\u00010\\X\u008a\u0084\u0002²\u0006\u000b\u0010ü\u0001\u001a\u00020.X\u008a\u0084\u0002²\u0006\u000b\u0010ý\u0001\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\u000b\u0010þ\u0001\u001a\u00020<X\u008a\u008e\u0002²\u0006\u000b\u0010ÿ\u0001\u001a\u00020<X\u008a\u0084\u0002²\u0006\f\u0010\u0080\u0002\u001a\u00030Í\u0001X\u008a\u0084\u0002²\u0006\u000b\u0010\u0081\u0002\u001a\u00020VX\u008a\u0084\u0002²\u0006\u000b\u0010\u0082\u0002\u001a\u00020VX\u008a\u0084\u0002²\u0006\r\u0010\u0083\u0002\u001a\u0004\u0018\u00010.X\u008a\u0084\u0002²\u0006\u000b\u0010\u0084\u0002\u001a\u00020<X\u008a\u0084\u0002²\u0006\f\u0010\u0085\u0002\u001a\u00030ú\u0001X\u008a\u0084\u0002²\u0006\f\u0010\u0086\u0002\u001a\u00030\u0087\u0002X\u008a\u0084\u0002²\u0006\u000b\u0010\u0088\u0002\u001a\u00020<X\u008a\u008e\u0002²\u0006\u000b\u0010\u0089\u0002\u001a\u00020<X\u008a\u0084\u0002²\u0006\u000b\u0010\u008a\u0002\u001a\u00020<X\u008a\u0084\u0002²\u0006\u000b\u0010\u008b\u0002\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\u0011\u0010\u008c\u0002\u001a\b\u0012\u0004\u0012\u00020.0qX\u008a\u0084\u0002²\u0006\u000e\u0010\u008d\u0002\u001a\u0005\u0018\u00010\u008e\u0002X\u008a\u008e\u0002²\u0006\r\u0010\u008f\u0002\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\u000b\u0010\u0090\u0002\u001a\u00020<X\u008a\u008e\u0002²\u0006\r\u0010\u0091\u0002\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\u000b\u0010\u0092\u0002\u001a\u00020<X\u008a\u0084\u0002²\u0006\u000b\u0010\u0093\u0002\u001a\u00020VX\u008a\u0084\u0002²\u0006\f\u0010\u0094\u0002\u001a\u00030\u0095\u0002X\u008a\u0084\u0002²\u0006\r\u0010\u0096\u0002\u001a\u0004\u0018\u00010.X\u008a\u0084\u0002²\u0006\u000e\u0010\u0097\u0002\u001a\u0005\u0018\u00010\u0098\u0002X\u008a\u008e\u0002"}, d2 = {"ToolCheckColor", "Landroidx/compose/ui/graphics/Color;", "getToolCheckColor", "()J", "J", "ToolErrorColor", "getToolErrorColor", "ToolCancelColor", "getToolCancelColor", "ToolMemoryAccent", "getToolMemoryAccent", "SparkleColor1", "getSparkleColor1", "SparkleColor2", "getSparkleColor2", "ATTACHMENT_PICK_LIMIT", "", "SEND_FOLLOW_GRACE_MS", "", "STREAM_END_ARM_GRACE_MS", "SLASH_PICKER_FIXED_HEIGHT", "Landroidx/compose/ui/unit/Dp;", "F", "SLASH_PICKER_MAX_HEIGHT", "CHAT_MAX_CONTENT_WIDTH", "slashPickerHeight", "titleSp", "Landroidx/compose/ui/unit/TextUnit;", "subtitleSp", "verticalPadding", "iconSize", "slashPickerHeight-RXtoU_s", "(JJFFLandroidx/compose/runtime/Composer;II)F", "MAX_FAB_UP_SEEK_PROBES", "SLASH_PICKER_VISIBLE_ROWS", "verticalScrollbar", "Landroidx/compose/ui/Modifier;", "listState", "Landroidx/compose/foundation/lazy/LazyListState;", "width", "color", "verticalScrollbar-EnRY0Kc", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;FJ)Landroidx/compose/ui/Modifier;", "ChatScreen", "", "sessionId", "", "chatRepository", "Lcom/openminis/app/data/repository/ChatRepository;", "providerRepository", "Lcom/openminis/app/data/repository/ProviderRepository;", "memoryRepository", "Lcom/openminis/app/data/repository/MemoryRepository;", "skillRepository", "Lcom/openminis/app/data/repository/SkillRepository;", "mcpRepository", "Lcom/openminis/app/data/repository/MCPRepository;", "onBack", "Lkotlin/Function0;", "isTwoPane", "", "onOpenDrawer", "onToggleSidebar", "sidebarCollapsed", "onNewChat", "onOpenTerminal", "onOpenTerminalWithCommand", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "command", "onOpenAgentTranscript", "childSessionId", "onMoveToSession", "onBrowseChatFiles", "onBrowseChatFolder", "onPreviewAttachment", "Lcom/openminis/app/ui/sandbox/FileItem;", "onModelGroupsClick", "onEditProviderClick", "instanceId", "omegaHooks", "Lcom/omegabot/ui/OmegaChatHooks;", "(Ljava/lang/String;Lcom/openminis/app/data/repository/ChatRepository;Lcom/openminis/app/data/repository/ProviderRepository;Lcom/openminis/app/data/repository/MemoryRepository;Lcom/openminis/app/data/repository/SkillRepository;Lcom/openminis/app/data/repository/MCPRepository;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lcom/omegabot/ui/OmegaChatHooks;Landroidx/compose/runtime/Composer;IIII)V", "ThinkingLevelBadge", "level", "Lcom/openminis/app/data/model/ThinkingLevel;", "onClick", "(Lcom/openminis/app/data/model/ThinkingLevel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ThinkingLevelSheet", "currentLevel", "availableLevels", "", "onSelect", "onDismiss", "(Lcom/openminis/app/data/model/ThinkingLevel;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "speedTierLabel", "tier", "Lcom/openminis/app/data/SpeedTier;", "(Lcom/openminis/app/data/SpeedTier;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "SpeedTierMenuGlyph", "(Lcom/openminis/app/data/SpeedTier;Landroidx/compose/runtime/Composer;I)V", "SpeedTierNavBadge", "textSize", "SpeedTierNavBadge-KmRG4DE", "(Lcom/openminis/app/data/SpeedTier;JLandroidx/compose/runtime/Composer;II)V", "hasMovableShareContent", "inputText", "attachmentCount", "app_githubDebug", "messages", "Lcom/openminis/app/ui/chat/ChatMessage;", "revealedUsageIds", "", "hasOlderMessages", "isStreaming", "canResume", "contextUsage", "Lcom/openminis/app/ui/chat/ContextUsage;", "contextUsageHint", "Lcom/openminis/app/ui/chat/ContextUsageHint;", "compactProgress", "Lcom/openminis/app/ui/chat/ChatViewModel$CompactProgress;", "error", "modelName", "sessionTitle", "sessionCategory", "attachments", "Lcom/openminis/app/ui/chat/InputAttachment;", "pastedTexts", "Lcom/openminis/app/ui/chat/PastedText;", "availableGroups", "Lcom/openminis/app/data/model/ModelGroup;", "selectedGroupId", "showBrowserSheet", "showMemorySheet", "memoryToolRecords", "Lcom/openminis/app/ui/chat/MemoryToolRecord;", "selectedGroupName", "providerName", "shareBufferVersion", "inputFieldValue", "Landroidx/compose/ui/text/input/TextFieldValue;", "lastSendTimeMs", "voiceUsedSinceClear", "lastUserAppendMs", "lastStreamEndMs", "followLastDistPx", "", "followLastGrowMs", "inputFocused", "sendSwipeProgress", "sendSwipeLocation", "Landroidx/compose/ui/geometry/Offset;", "showModelPicker", "modelPickerInteractionGeneration", "showThinkingLevelSheet", "showAttachMenu", "showChatMenu", "showSpeedMenu", "showSkillsSheet", "showMcpsSheet", "showTokenUsageSheet", "showMoveSheet", "showClearChatDialog", "deleteFromHereTargetId", "compactAboveTargetId", "showNewChatStopDialog", "shareRequest", "Lcom/openminis/app/ui/chat/share/ChatShareRequest;", "showEnhancedCacheDialog", "clearChatRequested", "pendingCameraUri", "Landroid/net/Uri;", "pendingCameraFilePath", "userScrolledAway", "lastJumpedUserId", "lastInterruptMs", "isUserDragging", "childScrollGestureOpen", "lastChildScrollMs", "messageFontLevel", "chatInputLevel", "toolPreviewEnabled", "showChatTitlePill", "editingSession", "Lcom/openminis/app/data/db/ChatSessionEntity;", "retrySheetSnapshot", "Lcom/openminis/app/ui/chat/RetryRecord;", "liveRetries", "previewUrl", "htmlPreviewHolder", "Lcom/openminis/app/ui/preview/WebViewHolder;", "htmlPreviewFallbackTitle", "htmlPreviewFullscreen", "previewImageGallery", "Lkotlin/Pair;", "Lcom/openminis/app/ui/components/ImageGalleryItem;", "previewVideoFile", "Ljava/io/File;", "webAppSheetTarget", "pendingMinisOpenUrl", "minisOpenTerminalVisible", "fallbackTrigger", "topBarSoul", "Lcom/openminis/app/agent/SoulMetadata;", "thinkingLevelBadgeState", "navSpeedTier", "menuMemoryEnabled", "showEnhancedCache", "enhancedCacheOn", "showFastMode", "showUltrafast", "shownSpeedTier", "autoCompactOn", "currentTier", "chatPaneWidthPx", "toolBarHeightPx", "callbackDetailBlock", "Lcom/openminis/app/ui/chat/AssistantBlock;", "sessionLoadedForDots", "listEntryAlpha", "streamingById", "", "Lcom/openminis/app/ui/chat/StreamingDelta;", "flatItems", "Lcom/openminis/app/ui/chat/FlatChatItem;", "lastColdPrewarmMs", "coldOpenSummaryEmitted", "lastTrailingPinKey", "slashMenuOpen", "mentionMenuOpenForSpy", "listRootCoords", "Landroidx/compose/ui/layout/LayoutCoordinates;", "retryAttempt", "lastToolBlocks", "selectedToolDetailId", "fabBaseline", "composerWidthPx", "showSlashMenu", "thinkingLevelState", "memoryOnState", "showMentionMenu", "mentionEntries", "Lcom/openminis/app/data/FileMentionIndex$Entry;", "isMentionScanning", "mentionSelectedIndex", "shareInjected", "webAppMenuExpanded", "recSttState", "Lcom/openminis/app/speech/RecognitionState;", "levels", "partial", "placeholderIndex", "composerHasFocusedBefore", "sendOnEnter", "soulName", "thinkingMenuState", "thinkingChipState", "editingId", "sttAvailable", "sttState", "sttLocale", "Ljava/util/Locale;", "showLangSheet", "ttsEnabled", "ttsMuted", "spokenUpTo", "processingSessions", "stopChoice", "Lcom/openminis/app/ui/chat/StopSummary;", "stopChoiceTurn", "confirmStop", "confirmStopTurn", "showCompactBeforeSend", "currentThinkingLevel", "config", "Lcom/openminis/app/data/model/ProviderConfig;", "activeEntryId", "pendingNonTextSelection", "Lcom/openminis/app/ui/chat/PendingNonTextSelection;"}, k = 2, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class ChatScreenKt {
    private static final int ATTACHMENT_PICK_LIMIT = 50;
    private static final int MAX_FAB_UP_SEEK_PROBES = 12;
    private static final long SEND_FOLLOW_GRACE_MS = 2000;
    private static final int SLASH_PICKER_VISIBLE_ROWS = 4;
    private static final long STREAM_END_ARM_GRACE_MS = 1500;
    private static final long ToolCheckColor = OmegaTokens.INSTANCE.getOk-0d7_KjU();
    private static final long ToolErrorColor = OmegaTokens.INSTANCE.getBad-0d7_KjU();
    private static final long ToolCancelColor = OmegaTokens.INSTANCE.getWarn-0d7_KjU();
    private static final long ToolMemoryAccent = ColorKt.Color(4294913365L);
    private static final long SparkleColor1 = ColorKt.Color(4291406069L);
    private static final long SparkleColor2 = ColorKt.Color(4288519587L);
    private static final float SLASH_PICKER_FIXED_HEIGHT = Dp.constructor-impl(176);
    private static final float SLASH_PICKER_MAX_HEIGHT = Dp.constructor-impl(SessionEnteringDots.EXIT_MS);
    private static final float CHAT_MAX_CONTENT_WIDTH = Dp.constructor-impl(900);

    /* JADX INFO: compiled from: ChatScreen.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SpeedTier.values().length];
            try {
                iArr2[SpeedTier.STANDARD.ordinal()] = 1;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr2[SpeedTier.FAST.ordinal()] = 2;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr2[SpeedTier.ULTRAFAST.ordinal()] = 3;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$332(String str, ChatRepository chatRepository, ProviderRepository providerRepository, MemoryRepository memoryRepository, SkillRepository skillRepository, MCPRepository mCPRepository, Function0 function0, boolean z, Function0 function1, Function0 function2, boolean z2, Function0 function3, Function0 function4, Function1 function5, Function1 function6, Function1 function7, Function0 function8, Function1 function9, Function1 function10, Function0 function11, Function1 function12, OmegaChatHooks omegaChatHooks, int i, int i2, int i3, int i4, Composer composer, int i5) {
        ChatScreen(str, chatRepository, providerRepository, memoryRepository, skillRepository, mCPRepository, function0, z, function1, function2, z2, function3, function4, function5, function6, function7, function8, function9, function10, function11, function12, omegaChatHooks, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpeedTierMenuGlyph$lambda$338(SpeedTier speedTier, int i, Composer composer, int i2) {
        SpeedTierMenuGlyph(speedTier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpeedTierNavBadge_KmRG4DE$lambda$339(SpeedTier speedTier, long j, int i, int i2, Composer composer, int i3) {
        m167SpeedTierNavBadgeKmRG4DE(speedTier, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpeedTierNavBadge_KmRG4DE$lambda$344(SpeedTier speedTier, long j, int i, int i2, Composer composer, int i3) {
        m167SpeedTierNavBadgeKmRG4DE(speedTier, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThinkingLevelBadge$lambda$334(ThinkingLevel thinkingLevel, Function0 function0, int i, Composer composer, int i2) {
        ThinkingLevelBadge(thinkingLevel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThinkingLevelSheet$lambda$337(ThinkingLevel thinkingLevel, List list, Function1 function1, Function0 function0, int i, Composer composer, int i2) {
        ThinkingLevelSheet(thinkingLevel, list, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ List access$ChatScreen$lambda$28(State $messages$delegate) {
        return ChatScreen$lambda$28($messages$delegate);
    }

    public static final long getToolCheckColor() {
        return ToolCheckColor;
    }

    public static final long getToolErrorColor() {
        return ToolErrorColor;
    }

    public static final long getToolCancelColor() {
        return ToolCancelColor;
    }

    public static final long getToolMemoryAccent() {
        return ToolMemoryAccent;
    }

    public static final long getSparkleColor1() {
        return SparkleColor1;
    }

    public static final long getSparkleColor2() {
        return SparkleColor2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: slashPickerHeight-RXtoU_s, reason: not valid java name */
    public static final float m170slashPickerHeightRXtoU_s(long titleSp, long subtitleSp, float verticalPadding, float iconSize, Composer $composer, int $changed, int i) {
        $composer.startReplaceGroup(654332760);
        ComposerKt.sourceInformation($composer, "C(slashPickerHeight)P(2:c#ui.unit.TextUnit,1:c#ui.unit.TextUnit,3:c#ui.unit.Dp,0:c#ui.unit.Dp)423@21454L7,426@21562L7:ChatScreen.kt#6dln9g");
        long titleSp2 = (i & 1) != 0 ? TextUnitKt.getSp(14) : titleSp;
        long subtitleSp2 = (i & 2) != 0 ? TextUnitKt.getSp(11) : subtitleSp;
        float verticalPadding2 = (i & 4) != 0 ? Dp.constructor-impl(7) : verticalPadding;
        float iconSize2 = (i & 8) != 0 ? Dp.constructor-impl(18) : iconSize;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(654332760, $changed, -1, "com.openminis.app.ui.chat.slashPickerHeight (ChatScreen.kt:422)");
        }
        CompositionLocal this_$iv = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(this_$iv);
        ComposerKt.sourceInformationMarkerEnd($composer);
        float fontScale = ((Density) objConsume).getFontScale();
        if (fontScale <= 1.0f) {
            float f = SLASH_PICKER_FIXED_HEIGHT;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return f;
        }
        CompositionLocal this_$iv2 = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume2 = $composer.consume(this_$iv2);
        ComposerKt.sourceInformationMarkerEnd($composer);
        Density density = (Density) objConsume2;
        float arg0$iv = density.toDp-GaN1DYA(titleSp2);
        float other$iv = density.toDp-GaN1DYA(subtitleSp2);
        float arg0$iv2 = ComparisonsKt.maxOf(Dp.box-impl(Dp.constructor-impl(Dp.constructor-impl(arg0$iv + other$iv) * 1.2f)), Dp.box-impl(iconSize2)).unbox-impl();
        float other$iv2 = Dp.constructor-impl(2 * verticalPadding2);
        float arg0$iv3 = Dp.constructor-impl(4 * Dp.constructor-impl(arg0$iv2 + other$iv2));
        float rowHeight = 8;
        float other$iv3 = Dp.constructor-impl(rowHeight);
        float f2 = RangesKt.coerceIn(Dp.box-impl(Dp.constructor-impl(arg0$iv3 + other$iv3)), Dp.box-impl(SLASH_PICKER_FIXED_HEIGHT), Dp.box-impl(SLASH_PICKER_MAX_HEIGHT)).unbox-impl();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return f2;
    }

    /* JADX INFO: renamed from: verticalScrollbar-EnRY0Kc$default, reason: not valid java name */
    static /* synthetic */ Modifier m172verticalScrollbarEnRY0Kc$default(Modifier modifier, LazyListState lazyListState, float f, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            f = Dp.constructor-impl(3);
        }
        if ((i & 4) != 0) {
            j = ColorKt.Color(1435011208);
        }
        return m171verticalScrollbarEnRY0Kc(modifier, lazyListState, f, j);
    }

    /* JADX INFO: renamed from: verticalScrollbar-EnRY0Kc, reason: not valid java name */
    private static final Modifier m171verticalScrollbarEnRY0Kc(Modifier $this$verticalScrollbar_u2dEnRY0Kc, final LazyListState listState, final float width, final long color) {
        return $this$verticalScrollbar_u2dEnRY0Kc.then(DrawModifierKt.drawWithContent(Modifier.Companion, new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda49
            public final Object invoke(Object obj) {
                return ChatScreenKt.verticalScrollbar_EnRY0Kc$lambda$2(listState, width, color, (ContentDrawScope) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit verticalScrollbar_EnRY0Kc$lambda$2(LazyListState $listState, float $width, long $color, ContentDrawScope $this$drawWithContent) {
        Intrinsics.checkNotNullParameter($this$drawWithContent, "$this$drawWithContent");
        $this$drawWithContent.drawContent();
        LazyListLayoutInfo layoutInfo = $listState.getLayoutInfo();
        int totalItems = layoutInfo.getTotalItemsCount();
        List<LazyListItemInfo> visibleItems = layoutInfo.getVisibleItemsInfo();
        if (totalItems == 0 || visibleItems.isEmpty()) {
            return Unit.INSTANCE;
        }
        if (visibleItems.size() >= totalItems && ((LazyListItemInfo) CollectionsKt.first(visibleItems)).getIndex() == 0 && ((LazyListItemInfo) CollectionsKt.last(visibleItems)).getIndex() == totalItems - 1 && ((LazyListItemInfo) CollectionsKt.first(visibleItems)).getOffset() >= 0) {
            return Unit.INSTANCE;
        }
        int firstIndex = ((LazyListItemInfo) CollectionsKt.first(visibleItems)).getIndex();
        float firstOffsetPx = ((LazyListItemInfo) CollectionsKt.first(visibleItems)).getOffset();
        int size = 0;
        for (LazyListItemInfo it : visibleItems) {
            size += it.getSize();
        }
        float avgItemSize = size / visibleItems.size();
        float totalContentPx = totalItems * avgItemSize;
        long arg0$iv = $this$drawWithContent.getSize-NH-jbRc();
        int bits$iv$iv$iv = (int) (arg0$iv & 4294967295L);
        float viewportHeight = Float.intBitsToFloat(bits$iv$iv$iv);
        if (totalContentPx <= viewportHeight || avgItemSize <= 0.0f) {
            return Unit.INSTANCE;
        }
        float scrollOffsetPx = (firstIndex * avgItemSize) - firstOffsetPx;
        float thumbHeight = RangesKt.coerceAtLeast((viewportHeight / totalContentPx) * viewportHeight, 24.0f);
        float maxScroll = RangesKt.coerceAtLeast(totalContentPx - viewportHeight, 1.0f);
        float maxTop = RangesKt.coerceAtLeast(viewportHeight - thumbHeight, 0.0f);
        float thumbTop = RangesKt.coerceIn((scrollOffsetPx / maxScroll) * maxTop, 0.0f, maxTop);
        float widthPx = $this$drawWithContent.toPx-0680j_4($width);
        long arg0$iv2 = $this$drawWithContent.getSize-NH-jbRc();
        int bits$iv$iv$iv2 = (int) (arg0$iv2 >> 32);
        float x$iv = (Float.intBitsToFloat(bits$iv$iv$iv2) - widthPx) - 1.0f;
        long v1$iv$iv = Float.floatToRawIntBits(x$iv);
        long v2$iv$iv = Float.floatToRawIntBits(thumbTop);
        long j = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
        long v1$iv$iv2 = Float.floatToRawIntBits(widthPx);
        long v2$iv$iv2 = Float.floatToRawIntBits(thumbHeight);
        long j2 = Size.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L));
        float f = 2;
        float x$iv2 = widthPx / f;
        float y$iv = widthPx / f;
        long v1$iv$iv3 = Float.floatToRawIntBits(x$iv2);
        long v2$iv$iv3 = Float.floatToRawIntBits(y$iv);
        DrawScope.drawRoundRect-u-Aw5IA$default((DrawScope) $this$drawWithContent, $color, j, j2, CornerRadius.constructor-impl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L)), (DrawStyle) null, 0.0f, (ColorFilter) null, 0, 240, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$8$lambda$7(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$10$lambda$9(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$12$lambda$11(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$16$lambda$15(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$18$lambda$17(FileItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$22$lambda$21(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:1001:0x2690  */
    /* JADX WARN: Code duplicated, block: B:1002:0x26b1  */
    /* JADX WARN: Code duplicated, block: B:1005:0x26dd  */
    /* JADX WARN: Code duplicated, block: B:1006:0x26fe  */
    /* JADX WARN: Code duplicated, block: B:1009:0x272a  */
    /* JADX WARN: Code duplicated, block: B:1010:0x273e  */
    /* JADX WARN: Code duplicated, block: B:1021:0x27a6  */
    /* JADX WARN: Code duplicated, block: B:1022:0x27a8  */
    /* JADX WARN: Code duplicated, block: B:1049:0x2892  */
    /* JADX WARN: Code duplicated, block: B:1050:0x2894  */
    /* JADX WARN: Code duplicated, block: B:1069:0x294c  */
    /* JADX WARN: Code duplicated, block: B:1070:0x294e  */
    /* JADX WARN: Code duplicated, block: B:1081:0x2996  */
    /* JADX WARN: Code duplicated, block: B:1082:0x2999  */
    /* JADX WARN: Code duplicated, block: B:1084:0x29b9  */
    /* JADX WARN: Code duplicated, block: B:1096:0x2a37  */
    /* JADX WARN: Code duplicated, block: B:1097:0x2a4b  */
    /* JADX WARN: Code duplicated, block: B:1100:0x2a74  */
    /* JADX WARN: Code duplicated, block: B:1101:0x2a88  */
    /* JADX WARN: Code duplicated, block: B:1104:0x2ab2  */
    /* JADX WARN: Code duplicated, block: B:1105:0x2ac9  */
    /* JADX WARN: Code duplicated, block: B:1108:0x2af6  */
    /* JADX WARN: Code duplicated, block: B:1109:0x2b11  */
    /* JADX WARN: Code duplicated, block: B:1120:0x2b70  */
    /* JADX WARN: Code duplicated, block: B:1121:0x2b72  */
    /* JADX WARN: Code duplicated, block: B:1132:0x2be5  */
    /* JADX WARN: Code duplicated, block: B:1133:0x2bf9  */
    /* JADX WARN: Code duplicated, block: B:1136:0x2c22  */
    /* JADX WARN: Code duplicated, block: B:1137:0x2c36  */
    /* JADX WARN: Code duplicated, block: B:1140:0x2c5f  */
    /* JADX WARN: Code duplicated, block: B:1141:0x2c73  */
    /* JADX WARN: Code duplicated, block: B:1160:0x2d6e  */
    /* JADX WARN: Code duplicated, block: B:1161:0x2d70  */
    /* JADX WARN: Code duplicated, block: B:1164:0x2d7c  */
    /* JADX WARN: Code duplicated, block: B:1168:0x2d89  */
    /* JADX WARN: Code duplicated, block: B:1172:0x2e1f  */
    /* JADX WARN: Code duplicated, block: B:1176:0x2e2c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:1180:0x2e66  */
    /* JADX WARN: Code duplicated, block: B:1184:0x2e73 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:1188:0x3053  */
    /* JADX WARN: Code duplicated, block: B:685:0x1825  */
    /* JADX WARN: Code duplicated, block: B:686:0x183e  */
    /* JADX WARN: Code duplicated, block: B:753:0x1acb  */
    /* JADX WARN: Code duplicated, block: B:754:0x1ae6  */
    /* JADX WARN: Code duplicated, block: B:765:0x1b50  */
    /* JADX WARN: Code duplicated, block: B:766:0x1b5f  */
    /* JADX WARN: Code duplicated, block: B:769:0x1b7c  */
    /* JADX WARN: Code duplicated, block: B:770:0x1b7e  */
    /* JADX WARN: Code duplicated, block: B:789:0x1c1e  */
    /* JADX WARN: Code duplicated, block: B:790:0x1c20  */
    /* JADX WARN: Code duplicated, block: B:857:0x1f08  */
    /* JADX WARN: Code duplicated, block: B:858:0x1f21  */
    /* JADX WARN: Code duplicated, block: B:861:0x1f4b  */
    /* JADX WARN: Code duplicated, block: B:862:0x1f67  */
    /* JADX WARN: Code duplicated, block: B:865:0x1f93  */
    /* JADX WARN: Code duplicated, block: B:866:0x1fa2  */
    /* JADX WARN: Code duplicated, block: B:877:0x2034  */
    /* JADX WARN: Code duplicated, block: B:878:0x204f  */
    /* JADX WARN: Code duplicated, block: B:881:0x207a  */
    /* JADX WARN: Code duplicated, block: B:882:0x2094  */
    /* JADX WARN: Code duplicated, block: B:989:0x25c5  */
    /* JADX WARN: Code duplicated, block: B:993:0x25f8  */
    /* JADX WARN: Code duplicated, block: B:994:0x2618  */
    /* JADX WARN: Code duplicated, block: B:997:0x2643  */
    /* JADX WARN: Code duplicated, block: B:998:0x2664  */
    public static final void ChatScreen(final String sessionId, final ChatRepository chatRepository, final ProviderRepository providerRepository, MemoryRepository memoryRepository, SkillRepository skillRepository, MCPRepository mcpRepository, final Function0<Unit> function0, boolean isTwoPane, Function0<Unit> function1, Function0<Unit> function2, boolean sidebarCollapsed, Function0<Unit> function3, Function0<Unit> function4, Function1<? super String, Unit> function5, Function1<? super String, Unit> function6, Function1<? super String, Unit> function7, Function0<Unit> function8, Function1<? super String, Unit> function9, Function1<? super FileItem, Unit> function10, Function0<Unit> function11, Function1<? super String, Unit> function12, OmegaChatHooks omegaHooks, Composer $composer, final int $changed, final int $changed1, final int $changed2, final int i) {
        Function1<? super FileItem, Unit> function13;
        Function1<? super String, Unit> function14;
        MemoryRepository memoryRepository2;
        SkillRepository skillRepository2;
        MCPRepository mcpRepository2;
        boolean isTwoPane2;
        Function0<Unit> function15;
        Function0<Unit> function16;
        boolean sidebarCollapsed2;
        Function0<Unit> function17;
        Function0<Unit> function18;
        Function1<? super String, Unit> function19;
        Function1<? super String, Unit> function20;
        Function1<? super String, Unit> function21;
        Function0<Unit> function22;
        Function1<? super String, Unit> function23;
        Function1<? super FileItem, Unit> function24;
        Function0<Unit> function25;
        Function1<? super String, Unit> function26;
        int i2;
        Object value$iv;
        MutableState pendingCameraFilePath$delegate;
        boolean invalid$iv;
        Object it$iv;
        boolean invalid$iv2;
        Object it$iv2;
        Object it$iv3;
        boolean invalid$iv3;
        Object it$iv4;
        boolean invalid$iv4;
        Object it$iv5;
        boolean invalid$iv5;
        Object it$iv6;
        boolean invalid$iv6;
        Object it$iv7;
        boolean invalid$iv7;
        Object it$iv8;
        boolean invalid$iv8;
        Object it$iv9;
        boolean invalid$iv9;
        Object it$iv10;
        boolean invalid$iv10;
        Object it$iv11;
        Object value$iv2;
        final MutableState userScrolledAway$delegate;
        boolean invalid$iv11;
        Object it$iv12;
        Object value$iv3;
        boolean invalid$iv12;
        Object it$iv13;
        boolean invalid$iv13;
        ChatScreenKt$ChatScreen$25$1 value$iv4;
        boolean invalid$iv14;
        Object it$iv14;
        boolean invalid$iv15;
        Object it$iv15;
        boolean invalid$iv16;
        Object it$iv16;
        boolean invalid$iv17;
        Object it$iv17;
        boolean invalid$iv18;
        Object it$iv18;
        boolean invalid$iv19;
        Object it$iv19;
        boolean invalid$iv20;
        Object it$iv20;
        boolean invalid$iv21;
        Object it$iv21;
        Object value$iv5;
        Object it$iv22;
        final MutableState isUserDragging$delegate;
        Object value$iv6;
        boolean invalid$iv22;
        Object it$iv23;
        Object value$iv7;
        Object it$iv24;
        boolean invalid$iv23;
        Object it$iv25;
        boolean invalid$iv24;
        Object it$iv26;
        boolean invalid$iv25;
        Object it$iv27;
        boolean invalid$iv26;
        Object it$iv28;
        boolean invalid$iv27;
        Object it$iv29;
        boolean invalid$iv28;
        Object it$iv30;
        boolean invalid$iv29;
        Object it$iv31;
        boolean invalid$iv30;
        Object it$iv32;
        boolean invalid$iv31;
        Object it$iv33;
        boolean invalid$iv32;
        Object it$iv34;
        boolean invalid$iv33;
        Object it$iv35;
        FocusRequester inputFocusRequester;
        String tagScroll;
        boolean invalid$iv34;
        SnackbarHostState snackbarHostState;
        ChatScreenKt$ChatScreen$39$1 value$iv8;
        boolean invalid$iv35;
        ChatScreenKt$ChatScreen$40$1 value$iv9;
        Object it$iv36;
        final SharedPreferences appearancePrefs;
        Object value$iv10;
        Object it$iv37;
        Object it$iv38;
        Object it$iv39;
        Object it$iv40;
        boolean invalid$iv36;
        Object it$iv41;
        boolean invalid$iv37;
        Object it$iv42;
        boolean invalid$iv38;
        Object it$iv43;
        boolean invalid$iv39;
        Object it$iv44;
        boolean invalid$iv40;
        Object it$iv45;
        boolean invalid$iv41;
        Object it$iv46;
        boolean invalid$iv42;
        Object it$iv47;
        final MutableState retrySheetSnapshot$delegate;
        List<RetryRecord> listChatScreen$lambda$284;
        List<RetryRecord> listChatScreen$lambda$290$lambda$286;
        boolean invalid$iv43;
        Object it$iv48;
        Object it$iv49;
        Object it$iv50;
        Object value$iv11;
        Object value$iv12;
        boolean invalid$iv44;
        Object it$iv51;
        boolean z;
        boolean invalid$iv45;
        Object it$iv52;
        Object value$iv13;
        Object it$iv53;
        Object it$iv54;
        boolean invalid$iv46;
        Object it$iv55;
        State pendingMinisOpenUrl$delegate;
        boolean invalid$iv47;
        ChatScreenKt$ChatScreen$47$1 value$iv14;
        boolean z2;
        boolean invalid$iv48;
        Object it$iv56;
        State pendingMinisOpenUrl$delegate2;
        boolean invalid$iv49;
        Object it$iv57;
        boolean invalid$iv50;
        Object it$iv58;
        OmegaChatHooks omegaHooks2;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(chatRepository, "chatRepository");
        Intrinsics.checkNotNullParameter(providerRepository, "providerRepository");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer3 = $composer.startRestartGroup(282163363);
        ComposerKt.sourceInformation($composer3, "C(ChatScreen)P(19!1,18,3,21,2,5!1,13,17,20,11,14,15,12,10,6,7,16,9,8)554@27651L2,555@27688L2,559@27987L2,562@28206L2,567@28560L2,568@28600L2,570@28731L2,572@28895L2,576@29125L2,579@29348L2,584@29608L7,585@29677L7,586@29726L7,592@30151L463,606@30849L7,607@30911L754,607@30861L804,631@32226L16,635@32581L16,636@32653L16,637@32715L16,639@32841L68,639@32813L96,641@33030L155,641@33002L183,645@33227L16,649@33502L16,650@33574L16,652@33716L16,653@33766L16,654@33824L16,655@33888L16,656@33958L16,657@34020L16,660@34185L16,661@34255L16,662@34325L16,663@34397L16,664@34467L16,665@34541L16,666@34615L16,667@34679L16,668@34724L32,674@35104L1809,716@37462L24,717@37510L51,721@37788L48,725@38089L16,732@38512L16,733@38593L3765,733@38558L3800,807@42950L7,808@43034L2998,808@43006L3026,860@46387L117,860@46361L143,868@46782L1303,868@46756L1329,895@48373L90,902@48785L31,907@49161L34,911@49465L474,926@50422L31,930@50702L31,936@51158L31,937@51218L31,938@51305L1086,938@51279L1112,958@52422L55,961@52646L34,967@52989L31,970@53193L40,*971@53279L7,975@53537L7,976@53608L7,977@53706L7,979@53740L24,981@53793L34,984@54077L38,984@54054L61,1011@55678L33,1012@55745L85,1015@55867L72,1015@55835L104,1021@56169L34,1022@56230L34,1023@56289L34,1025@56421L34,1026@56483L34,1028@56612L34,1029@56678L34,1034@57006L34,1035@57072L34,1040@57419L42,1044@57702L42,1048@57996L34,1050@58127L84,1051@58235L33,1054@58446L142,1058@58703L34,1064@59054L16,1065@59110L141,1065@59075L176,1082@59868L1301,1078@59702L1467,1126@62303L30,1126@62286L47,1127@62384L33,1127@62367L50,1130@62552L1339,1128@62443L1448,1161@63927L1491,1191@65558L54,1189@65454L158,1200@66013L662,1200@65987L688,1225@67260L894,1223@67152L1002,1252@68654L56,1255@68860L301,1253@68747L414,1273@69941L899,1287@70914L329,1342@73874L7,1351@74470L3630,1408@78414L1039,1453@81114L53,1454@81198L322,1454@81172L348,1475@82441L191,1494@83524L34,1497@83750L62,1498@83844L20,1508@84478L53,1514@84870L27,1514@84840L57,1545@86732L68,1547@86882L18390,1861@105532L496,1861@105506L522,1894@107862L29,1903@108316L130,1910@108508L1537,1947@110437L658,1967@111503L145,1972@111706L117,1986@112549L31,1997@113305L34,1998@113373L38,1999@113442L1423,1999@113416L1449,2035@115506L34,2036@115570L31,2037@115629L1517,2088@118402L428,2088@118367L463,2107@119426L3,2107@119453L7,2108@119494L84,2108@119466L112,2117@120076L338,2117@120039L375,2127@120580L939,2127@120550L969,2177@123667L11000,2177@123623L11044,2361@135283L2046,2361@135250L2079,2403@137932L2645,2403@137906L2671,2454@140873L3276,2454@140847L3302,2579@148881L1718,2579@148855L1744,2630@151909L739,2630@151883L765,2649@152763L120,2649@152741L142,2661@153257L264,2661@153236L285,2678@153986L70,2679@154085L102,2680@154214L105,2681@154350L109,2684@154628L112,2689@155053L79,2690@155171L758,2690@155137L792,2705@156157L250,2712@156456L475,2712@156412L519,2721@156961L84,2721@156936L109,2728@157374L222,2734@157670L27,2734@157627L70,2738@157943L64,2746@158438L42,2751@158803L90,2754@158930L31,2755@158995L34,2757@159100L1000,2781@160495L879,2781@160469L905,2805@161692L113,2815@162375L48,2818@162572L51,2819@162650L3261,2881@166453L16,2883@166577L16,2884@166660L451,2884@166598L513,2905@167955L2764,2964@171346L121,2970@171717L46,2975@172033L373562,2955@170725L374870:ChatScreen.kt#6dln9g");
        int $dirty = $changed;
        int $dirty1 = $changed1;
        int $dirty2 = $changed2;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(sessionId) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer3.changed(chatRepository) : $composer3.changedInstance(chatRepository) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(providerRepository) ? 256 : 128;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(memoryRepository) ? 2048 : 1024;
        }
        int i4 = i & 16;
        if (i4 != 0) {
            $dirty |= 24576;
        } else if (($changed & 24576) == 0) {
            $dirty |= $composer3.changedInstance(skillRepository) ? 16384 : 8192;
        }
        int i5 = i & 32;
        if (i5 != 0) {
            $dirty |= 196608;
        } else if (($changed & 196608) == 0) {
            $dirty |= $composer3.changedInstance(mcpRepository) ? 131072 : 65536;
        }
        if ((i & 64) != 0) {
            $dirty |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 1048576 : 524288;
        }
        int i6 = i & 128;
        if (i6 != 0) {
            $dirty |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty |= $composer3.changed(isTwoPane) ? 8388608 : 4194304;
        }
        int i7 = i & 256;
        if (i7 != 0) {
            $dirty |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 67108864 : 33554432;
        }
        int i8 = i & 512;
        if (i8 != 0) {
            $dirty |= 805306368;
        } else if (($changed & 805306368) == 0) {
            $dirty |= $composer3.changedInstance(function2) ? 536870912 : 268435456;
        }
        int i9 = i & 1024;
        if (i9 != 0) {
            $dirty1 |= 6;
        } else if (($changed1 & 6) == 0) {
            $dirty1 |= $composer3.changed(sidebarCollapsed) ? 4 : 2;
        }
        int i10 = i & 2048;
        if (i10 != 0) {
            $dirty1 |= 48;
        } else if (($changed1 & 48) == 0) {
            $dirty1 |= $composer3.changedInstance(function3) ? 32 : 16;
        }
        int i11 = i & 4096;
        if (i11 != 0) {
            $dirty1 |= 384;
        } else if (($changed1 & 384) == 0) {
            $dirty1 |= $composer3.changedInstance(function4) ? 256 : 128;
        }
        int i12 = i & 8192;
        if (i12 != 0) {
            $dirty1 |= 3072;
        } else if (($changed1 & 3072) == 0) {
            $dirty1 |= $composer3.changedInstance(function5) ? 2048 : 1024;
        }
        int i13 = i & 16384;
        if (i13 != 0) {
            $dirty1 |= 24576;
        } else if (($changed1 & 24576) == 0) {
            $dirty1 |= $composer3.changedInstance(function6) ? 16384 : 8192;
        }
        int i14 = i & 32768;
        if (i14 != 0) {
            $dirty1 |= 196608;
        } else if (($changed1 & 196608) == 0) {
            $dirty1 |= $composer3.changedInstance(function7) ? 131072 : 65536;
        }
        int i15 = i & 65536;
        if (i15 != 0) {
            $dirty1 |= 1572864;
        } else if (($changed1 & 1572864) == 0) {
            $dirty1 |= $composer3.changedInstance(function8) ? 1048576 : 524288;
        }
        int i16 = i & 131072;
        if (i16 != 0) {
            $dirty1 |= 12582912;
        } else if (($changed1 & 12582912) == 0) {
            $dirty1 |= $composer3.changedInstance(function9) ? 8388608 : 4194304;
        }
        int i17 = i & 262144;
        if (i17 != 0) {
            $dirty1 |= 100663296;
            function13 = function10;
        } else if (($changed1 & 100663296) == 0) {
            function13 = function10;
            $dirty1 |= $composer3.changedInstance(function13) ? 67108864 : 33554432;
        } else {
            function13 = function10;
        }
        int i18 = i & 524288;
        if (i18 != 0) {
            $dirty1 |= 805306368;
        } else if (($changed1 & 805306368) == 0) {
            $dirty1 |= $composer3.changedInstance(function11) ? 536870912 : 268435456;
        }
        int i19 = i & 1048576;
        if (i19 != 0) {
            $dirty2 |= 6;
            function14 = function12;
        } else if (($changed2 & 6) == 0) {
            function14 = function12;
            $dirty2 |= $composer3.changedInstance(function14) ? 4 : 2;
        } else {
            function14 = function12;
        }
        int i20 = i & 2097152;
        if (i20 != 0) {
            $dirty2 |= 48;
        } else if (($changed2 & 48) == 0) {
            $dirty2 |= $composer3.changed(omegaHooks) ? 32 : 16;
        }
        int $dirty3 = $dirty2;
        if ((306783379 & $dirty) == 306783378 && (306783379 & $dirty1) == 306783378 && ($dirty3 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            memoryRepository2 = memoryRepository;
            skillRepository2 = skillRepository;
            mcpRepository2 = mcpRepository;
            isTwoPane2 = isTwoPane;
            function15 = function1;
            function16 = function2;
            sidebarCollapsed2 = sidebarCollapsed;
            function17 = function3;
            function18 = function4;
            function19 = function5;
            function20 = function6;
            function21 = function7;
            function22 = function8;
            function23 = function9;
            function25 = function11;
            omegaHooks2 = omegaHooks;
            function26 = function14;
            function24 = function13;
            $composer2 = $composer3;
        } else {
            memoryRepository2 = i3 != 0 ? null : memoryRepository;
            skillRepository2 = i4 != 0 ? null : skillRepository;
            mcpRepository2 = i5 != 0 ? null : mcpRepository;
            isTwoPane2 = i6 != 0 ? false : isTwoPane;
            function15 = i7 != 0 ? null : function1;
            function16 = i8 != 0 ? null : function2;
            sidebarCollapsed2 = i9 != 0 ? false : sidebarCollapsed;
            if (i10 != 0) {
                $composer3.startReplaceGroup(260701208);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                Object it$iv59 = $composer3.rememberedValue();
                if (it$iv59 == Composer.Companion.getEmpty()) {
                    Object value$iv15 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda54
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer3.updateRememberedValue(value$iv15);
                    it$iv59 = value$iv15;
                }
                $composer3.endReplaceGroup();
                function17 = (Function0) it$iv59;
            } else {
                function17 = function3;
            }
            if (i11 != 0) {
                $composer3.startReplaceGroup(260702392);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                Object it$iv60 = $composer3.rememberedValue();
                if (it$iv60 == Composer.Companion.getEmpty()) {
                    Object value$iv16 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda12
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer3.updateRememberedValue(value$iv16);
                    it$iv60 = value$iv16;
                }
                $composer3.endReplaceGroup();
                function18 = (Function0) it$iv60;
            } else {
                function18 = function4;
            }
            if (i12 != 0) {
                $composer3.startReplaceGroup(260711960);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                Object it$iv61 = $composer3.rememberedValue();
                if (it$iv61 == Composer.Companion.getEmpty()) {
                    Object value$iv17 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda24
                        public final Object invoke(Object obj) {
                            return ChatScreenKt.ChatScreen$lambda$8$lambda$7((String) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv17);
                    it$iv61 = value$iv17;
                }
                $composer3.endReplaceGroup();
                function19 = (Function1) it$iv61;
            } else {
                function19 = function5;
            }
            if (i13 != 0) {
                $composer3.startReplaceGroup(260718968);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                Object it$iv62 = $composer3.rememberedValue();
                if (it$iv62 == Composer.Companion.getEmpty()) {
                    Object value$iv18 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda36
                        public final Object invoke(Object obj) {
                            return ChatScreenKt.ChatScreen$lambda$10$lambda$9((String) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv18);
                    it$iv62 = value$iv18;
                }
                $composer3.endReplaceGroup();
                function20 = (Function1) it$iv62;
            } else {
                function20 = function6;
            }
            if (i14 != 0) {
                $composer3.startReplaceGroup(260730296);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                Object it$iv63 = $composer3.rememberedValue();
                if (it$iv63 == Composer.Companion.getEmpty()) {
                    Object value$iv19 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda41
                        public final Object invoke(Object obj) {
                            return ChatScreenKt.ChatScreen$lambda$12$lambda$11((String) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv19);
                    it$iv63 = value$iv19;
                }
                $composer3.endReplaceGroup();
                function21 = (Function1) it$iv63;
            } else {
                function21 = function7;
            }
            if (i15 != 0) {
                $composer3.startReplaceGroup(260731576);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                Object it$iv64 = $composer3.rememberedValue();
                if (it$iv64 == Composer.Companion.getEmpty()) {
                    Object value$iv20 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda42
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer3.updateRememberedValue(value$iv20);
                    it$iv64 = value$iv20;
                }
                $composer3.endReplaceGroup();
                function22 = (Function0) it$iv64;
            } else {
                function22 = function8;
            }
            if (i16 != 0) {
                $composer3.startReplaceGroup(260735768);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                Object it$iv65 = $composer3.rememberedValue();
                if (it$iv65 == Composer.Companion.getEmpty()) {
                    Object value$iv21 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda43
                        public final Object invoke(Object obj) {
                            return ChatScreenKt.ChatScreen$lambda$16$lambda$15((String) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv21);
                    it$iv65 = value$iv21;
                }
                $composer3.endReplaceGroup();
                function23 = (Function1) it$iv65;
            } else {
                function23 = function9;
            }
            if (i17 != 0) {
                $composer3.startReplaceGroup(260741016);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                Object it$iv66 = $composer3.rememberedValue();
                if (it$iv66 == Composer.Companion.getEmpty()) {
                    Object value$iv22 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda45
                        public final Object invoke(Object obj) {
                            return ChatScreenKt.ChatScreen$lambda$18$lambda$17((FileItem) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv22);
                    it$iv66 = value$iv22;
                }
                $composer3.endReplaceGroup();
                function24 = (Function1) it$iv66;
            } else {
                function24 = function13;
            }
            if (i18 != 0) {
                $composer3.startReplaceGroup(260748376);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                Object it$iv67 = $composer3.rememberedValue();
                if (it$iv67 == Composer.Companion.getEmpty()) {
                    Object value$iv23 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda46
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer3.updateRememberedValue(value$iv23);
                    it$iv67 = value$iv23;
                }
                $composer3.endReplaceGroup();
                function25 = (Function0) it$iv67;
            } else {
                function25 = function11;
            }
            if (i19 != 0) {
                $composer3.startReplaceGroup(260755512);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                Object it$iv68 = $composer3.rememberedValue();
                if (it$iv68 == Composer.Companion.getEmpty()) {
                    Object value$iv24 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda47
                        public final Object invoke(Object obj) {
                            return ChatScreenKt.ChatScreen$lambda$22$lambda$21((String) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv24);
                    it$iv68 = value$iv24;
                }
                $composer3.endReplaceGroup();
                function26 = (Function1) it$iv68;
            } else {
                function26 = function14;
            }
            final OmegaChatHooks omegaHooks3 = i20 != 0 ? null : omegaHooks;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(282163363, $dirty, $dirty1, "com.openminis.app.ui.chat.ChatScreen (ChatScreen.kt:583)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) objConsume;
            CompositionLocal this_$iv2 = CompositionLocalsKt.getLocalSoftwareKeyboardController();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(this_$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final SoftwareKeyboardController keyboardController = (SoftwareKeyboardController) objConsume2;
            CompositionLocal this_$iv3 = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = $composer3.consume(this_$iv3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final FocusManager focusManager = (FocusManager) objConsume3;
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactoryOwnerFor$default = ChatViewModelStore.ownerFor$default(ChatViewModelStore.INSTANCE, sessionId, null, 2, null);
            ChatViewModel.Companion companion = ChatViewModel.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            ViewModelProvider.Factory factory$iv = companion.factory(sessionId, chatRepository, providerRepository, applicationContext, memoryRepository2, skillRepository2, mcpRepository2);
            ComposerKt.sourceInformationMarkerStart($composer3, 1729797275, "CC(viewModel)P(3,2,1)56@2573L7,67@2980L63:ViewModel.kt#3tja67");
            CreationExtras extras$iv = hasDefaultViewModelProviderFactoryOwnerFor$default instanceof HasDefaultViewModelProviderFactory ? hasDefaultViewModelProviderFactoryOwnerFor$default.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            ViewModel viewModel = ViewModelKt.viewModel(Reflection.getOrCreateKotlinClass(ChatViewModel.class), hasDefaultViewModelProviderFactoryOwnerFor$default, (String) null, factory$iv, extras$iv, $composer3, ((0 << 3) & 7168) | ((0 << 3) & 112) | ((0 << 3) & 896) | ((0 << 3) & 57344), 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final ChatViewModel viewModel2 = (ChatViewModel) viewModel;
            CompositionLocal this_$iv4 = AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume4 = $composer3.consume(this_$iv4);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final LifecycleOwner unreadLifecycleOwner = (LifecycleOwner) objConsume4;
            $composer3.startReplaceGroup(260806280);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv51 = $composer3.changedInstance(viewModel2) | $composer3.changedInstance(unreadLifecycleOwner);
            Object it$iv69 = $composer3.rememberedValue();
            if (invalid$iv51 || it$iv69 == Composer.Companion.getEmpty()) {
                Object value$iv25 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj) {
                        return ChatScreenKt.ChatScreen$lambda$27$lambda$26(unreadLifecycleOwner, viewModel2, (DisposableEffectScope) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv25);
                it$iv69 = value$iv25;
            }
            $composer3.endReplaceGroup();
            EffectsKt.DisposableEffect(viewModel2, unreadLifecycleOwner, (Function1) it$iv69, $composer3, 0);
            final State messages$delegate = SnapshotStateKt.collectAsState(viewModel2.getUiMessages(), (CoroutineContext) null, $composer3, 0, 1);
            $composer3.startReplaceGroup(260848397);
            ComposerKt.sourceInformation($composer3, "632@32307L59,632@32296L70");
            if (omegaHooks3 != null) {
                $composer3.startReplaceGroup(260850257);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                boolean invalid$iv52 = (($dirty3 & 112) == 32) | $composer3.changedInstance(viewModel2);
                Object it$iv70 = $composer3.rememberedValue();
                if (invalid$iv52 || it$iv70 == Composer.Companion.getEmpty()) {
                    Object value$iv26 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return ChatScreenKt.ChatScreen$lambda$30$lambda$29(omegaHooks3, viewModel2);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv26);
                    it$iv70 = value$iv26;
                }
                $composer3.endReplaceGroup();
                i2 = 0;
                EffectsKt.SideEffect((Function0) it$iv70, $composer3, 0);
            } else {
                i2 = 0;
            }
            $composer3.endReplaceGroup();
            State revealedUsageIds$delegate = SnapshotStateKt.collectAsState(viewModel2.getRevealedUsageIds(), (CoroutineContext) null, $composer3, i2, 1);
            State hasOlderMessages$delegate = SnapshotStateKt.collectAsState(viewModel2.getHasOlderMessages(), (CoroutineContext) null, $composer3, i2, 1);
            State isStreaming$delegate = SnapshotStateKt.collectAsState(viewModel2.isStreaming(), (CoroutineContext) null, $composer3, i2, 1);
            Boolean boolValueOf = Boolean.valueOf(ChatScreen$lambda$33(isStreaming$delegate));
            $composer3.startReplaceGroup(260867354);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv53 = $composer3.changed(isStreaming$delegate);
            Object it$iv71 = $composer3.rememberedValue();
            if (invalid$iv53 || it$iv71 == Composer.Companion.getEmpty()) {
                Object value$iv27 = (Function2) new ChatScreenKt$ChatScreen$13$1(isStreaming$delegate, null);
                $composer3.updateRememberedValue(value$iv27);
                it$iv71 = value$iv27;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf, (Function2) it$iv71, $composer3, 0);
            $composer3.startReplaceGroup(260873489);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            Object it$iv72 = $composer3.rememberedValue();
            if (it$iv72 == Composer.Companion.getEmpty()) {
                Object value$iv28 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda3
                    public final Object invoke(Object obj) {
                        return ChatScreenKt.ChatScreen$lambda$37$lambda$36((DisposableEffectScope) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv28);
                it$iv72 = value$iv28;
            }
            $composer3.endReplaceGroup();
            EffectsKt.DisposableEffect(sessionId, (Function1) it$iv72, $composer3, ($dirty & 14) | 48);
            State canResume$delegate = SnapshotStateKt.collectAsState(viewModel2.getCanResume(), (CoroutineContext) null, $composer3, 0, 1);
            State contextUsage$delegate = SnapshotStateKt.collectAsState(viewModel2.getContextUsage$app_githubDebug(), (CoroutineContext) null, $composer3, 0, 1);
            State contextUsageHint$delegate = SnapshotStateKt.collectAsState(viewModel2.getContextUsageHint$app_githubDebug(), (CoroutineContext) null, $composer3, 0, 1);
            State compactProgress$delegate = SnapshotStateKt.collectAsState(viewModel2.getCompactProgress(), (CoroutineContext) null, $composer3, 0, 1);
            State error$delegate = SnapshotStateKt.collectAsState(viewModel2.getError(), (CoroutineContext) null, $composer3, 0, 1);
            OmegaChatHooks omegaHooks4 = omegaHooks3;
            State modelName$delegate = SnapshotStateKt.collectAsState(viewModel2.getModelName(), (CoroutineContext) null, $composer3, 0, 1);
            State sessionTitle$delegate = SnapshotStateKt.collectAsState(viewModel2.getSessionTitle(), (CoroutineContext) null, $composer3, 0, 1);
            SnapshotStateKt.collectAsState(viewModel2.getSessionCategory(), (CoroutineContext) null, $composer3, 0, 1);
            State attachments$delegate = SnapshotStateKt.collectAsState(viewModel2.getAttachments(), (CoroutineContext) null, $composer3, 0, 1);
            State pastedTexts$delegate = SnapshotStateKt.collectAsState(viewModel2.getPastedTexts(), (CoroutineContext) null, $composer3, 0, 1);
            State availableGroups$delegate = SnapshotStateKt.collectAsState(viewModel2.getAvailableGroups(), (CoroutineContext) null, $composer3, 0, 1);
            State selectedGroupId$delegate = SnapshotStateKt.collectAsState(viewModel2.getSelectedGroupId(), (CoroutineContext) null, $composer3, 0, 1);
            State showBrowserSheet$delegate = SnapshotStateKt.collectAsState(viewModel2.getShowBrowserSheet(), (CoroutineContext) null, $composer3, 0, 1);
            State showMemorySheet$delegate = SnapshotStateKt.collectAsState(viewModel2.getShowMemorySheet(), (CoroutineContext) null, $composer3, 0, 1);
            State memoryToolRecords$delegate = SnapshotStateKt.collectAsState(viewModel2.getMemoryToolRecords(), (CoroutineContext) null, $composer3, 0, 1);
            State selectedGroupName$delegate = SnapshotStateKt.collectAsState(viewModel2.getSelectedGroupName(), (CoroutineContext) null, $composer3, 0, 1);
            State providerName$delegate = SnapshotStateKt.collectAsState(viewModel2.getProviderName(), (CoroutineContext) null, $composer3, 0, 1);
            $composer3.startReplaceGroup(260927574);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            Object it$iv73 = $composer3.rememberedValue();
            if (it$iv73 == Composer.Companion.getEmpty()) {
                Object value$iv29 = new SnackbarHostState();
                $composer3.updateRememberedValue(value$iv29);
                it$iv73 = value$iv29;
            }
            SnackbarHostState snackbarHostState2 = (SnackbarHostState) it$iv73;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(260941511);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv54 = $composer3.changedInstance(context);
            Object it$iv74 = $composer3.rememberedValue();
            if (invalid$iv54 || it$iv74 == Composer.Companion.getEmpty()) {
                Object value$iv30 = (Function1) new ChatScreenKt$ChatScreen$ensureMicPermissionFlow$1$1(context, null);
                $composer3.updateRememberedValue(value$iv30);
                it$iv74 = value$iv30;
            }
            Function1 ensureMicPermissionFlow = (Function1) it$iv74;
            $composer3.endReplaceGroup();
            final LazyListState listState = viewModel2.getListState();
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer3.rememberedValue();
            if (it$iv$iv == Composer.Companion.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                $composer3.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            CoroutineScope toggleAnchorScope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(261016745);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv55 = $composer3.changed(listState);
            Object it$iv75 = $composer3.rememberedValue();
            if (invalid$iv55 || it$iv75 == Composer.Companion.getEmpty()) {
                Object value$iv31 = new ChatToggleAnchor(listState);
                $composer3.updateRememberedValue(value$iv31);
                it$iv75 = value$iv31;
            }
            ChatToggleAnchor toggleAnchor = (ChatToggleAnchor) it$iv75;
            $composer3.endReplaceGroup();
            toggleAnchor.setScope(toggleAnchorScope);
            $composer3.startReplaceGroup(261025638);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv56 = ($dirty & 14) == 4;
            Object it$iv76 = $composer3.rememberedValue();
            if (invalid$iv56 || it$iv76 == Composer.Companion.getEmpty()) {
                Object value$iv32 = new VoiceScreenItemsHolder();
                $composer3.updateRememberedValue(value$iv32);
                it$iv76 = value$iv32;
            }
            VoiceScreenItemsHolder voiceScreenItems = (VoiceScreenItemsHolder) it$iv76;
            $composer3.endReplaceGroup();
            State inputText$delegate = SnapshotStateKt.collectAsState(viewModel2.getInputText(), (CoroutineContext) null, $composer3, 0, 1);
            State shareBufferVersion$delegate = SnapshotStateKt.collectAsState(ShareCoordinator.INSTANCE.getBufferVersion(), (CoroutineContext) null, $composer3, 0, 1);
            Integer numValueOf = Integer.valueOf(ChatScreen$lambda$60(shareBufferVersion$delegate));
            $composer3.startReplaceGroup(261055115);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv57 = $composer3.changed(shareBufferVersion$delegate) | $composer3.changedInstance(context) | (($dirty & 14) == 4) | $composer3.changed(inputText$delegate) | $composer3.changedInstance(viewModel2);
            Object it$iv77 = $composer3.rememberedValue();
            if (invalid$iv57 || it$iv77 == Composer.Companion.getEmpty()) {
                Object value$iv33 = (Function2) new ChatScreenKt$ChatScreen$15$1(context, sessionId, viewModel2, shareBufferVersion$delegate, inputText$delegate, null);
                $composer3.updateRememberedValue(value$iv33);
                it$iv77 = value$iv33;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(numValueOf, (Function2) it$iv77, $composer3, 0);
            CompositionLocal this_$iv5 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume5 = $composer3.consume(this_$iv5);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context tHangDiagAppContext = ((Context) objConsume5).getApplicationContext();
            $composer3.startReplaceGroup(261196460);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv58 = (($dirty & 14) == 4) | $composer3.changedInstance(viewModel2) | $composer3.changedInstance(tHangDiagAppContext) | $composer3.changedInstance(context);
            Object it$iv78 = $composer3.rememberedValue();
            if (invalid$iv58 || it$iv78 == Composer.Companion.getEmpty()) {
                Object value$iv34 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda4
                    public final Object invoke(Object obj) {
                        return ChatScreenKt.ChatScreen$lambda$64$lambda$63(sessionId, viewModel2, tHangDiagAppContext, context, (DisposableEffectScope) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv34);
                it$iv78 = value$iv34;
            }
            $composer3.endReplaceGroup();
            EffectsKt.DisposableEffect(sessionId, (Function1) it$iv78, $composer3, $dirty & 14);
            $composer3.startReplaceGroup(261300875);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            ChatScreenKt$ChatScreen$17$1 value$iv35 = $composer3.rememberedValue();
            if (value$iv35 == Composer.Companion.getEmpty()) {
                value$iv35 = new ChatScreenKt$ChatScreen$17$1(null);
                $composer3.updateRememberedValue(value$iv35);
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(sessionId, (Function2) value$iv35, $composer3, $dirty & 14);
            $composer3.startReplaceGroup(261314701);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv59 = (($dirty & 14) == 4) | $composer3.changedInstance(viewModel2) | $composer3.changed(inputText$delegate);
            Object it$iv79 = $composer3.rememberedValue();
            if (invalid$iv59 || it$iv79 == Composer.Companion.getEmpty()) {
                Object value$iv36 = (Function2) new ChatScreenKt$ChatScreen$18$1(sessionId, viewModel2, inputText$delegate, null);
                $composer3.updateRememberedValue(value$iv36);
                it$iv79 = value$iv36;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(sessionId, (Function2) it$iv79, $composer3, $dirty & 14);
            $composer3.startReplaceGroup(261364400);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            Object value$iv37 = $composer3.rememberedValue();
            if (value$iv37 == Composer.Companion.getEmpty()) {
                value$iv37 = SnapshotStateKt.mutableStateOf$default(new TextFieldValue("", 0L, (TextRange) null, 6, (DefaultConstructorMarker) null), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv37);
            }
            MutableState inputFieldValue$delegate = (MutableState) value$iv37;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(261377525);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            Object value$iv38 = $composer3.rememberedValue();
            if (value$iv38 == Composer.Companion.getEmpty()) {
                value$iv38 = SnapshotStateKt.mutableStateOf$default(0L, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv38);
            }
            final MutableState lastSendTimeMs$delegate = (MutableState) value$iv38;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(261389560);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            Object it$iv80 = $composer3.rememberedValue();
            if (it$iv80 == Composer.Companion.getEmpty()) {
                Object value$iv39 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv39);
                it$iv80 = value$iv39;
            }
            final MutableState voiceUsedSinceClear$delegate = (MutableState) it$iv80;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(261399728);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv60 = $composer3.changedInstance(context);
            Object it$iv81 = $composer3.rememberedValue();
            if (invalid$iv60 || it$iv81 == Composer.Companion.getEmpty()) {
                Object value$iv40 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda5
                    public final Object invoke() {
                        return ChatScreenKt.ChatScreen$lambda$77$lambda$76(context, voiceUsedSinceClear$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv40);
                it$iv81 = value$iv40;
            }
            final Function0 noteSendForInputModePref = (Function0) it$iv81;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(261429909);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            Object value$iv41 = $composer3.rememberedValue();
            if (value$iv41 == Composer.Companion.getEmpty()) {
                value$iv41 = SnapshotStateKt.mutableStateOf$default(0L, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv41);
            }
            MutableState lastUserAppendMs$delegate = (MutableState) value$iv41;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(261438869);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            Object it$iv82 = $composer3.rememberedValue();
            if (it$iv82 == Composer.Companion.getEmpty()) {
                Object value$iv42 = SnapshotStateKt.mutableStateOf$default(0L, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv42);
                it$iv82 = value$iv42;
            }
            MutableState lastStreamEndMs$delegate = (MutableState) it$iv82;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(261453461);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            Object it$iv83 = $composer3.rememberedValue();
            if (it$iv83 == Composer.Companion.getEmpty()) {
                Object value$iv43 = SnapshotStateKt.mutableStateOf$default(Float.valueOf(0.0f), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv43);
                it$iv83 = value$iv43;
            }
            MutableState followLastDistPx$delegate = (MutableState) it$iv83;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(261455381);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            Object it$iv84 = $composer3.rememberedValue();
            if (it$iv84 == Composer.Companion.getEmpty()) {
                Object value$iv44 = SnapshotStateKt.mutableStateOf$default(0L, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv44);
                it$iv84 = value$iv44;
            }
            MutableState followLastGrowMs$delegate = (MutableState) it$iv84;
            $composer3.endReplaceGroup();
            String strChatScreen$lambda$59 = ChatScreen$lambda$59(inputText$delegate);
            $composer3.startReplaceGroup(261459220);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv61 = $composer3.changed(inputText$delegate) | $composer3.changedInstance(viewModel2);
            Object it$iv85 = $composer3.rememberedValue();
            if (invalid$iv61 || it$iv85 == Composer.Companion.getEmpty()) {
                Object value$iv45 = (Function2) new ChatScreenKt$ChatScreen$19$1(viewModel2, inputFieldValue$delegate, inputText$delegate, null);
                $composer3.updateRememberedValue(value$iv45);
                it$iv85 = value$iv45;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(strChatScreen$lambda$59, (Function2) it$iv85, $composer3, 0);
            $composer3.startReplaceGroup(261493933);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            Object it$iv86 = $composer3.rememberedValue();
            if (it$iv86 == Composer.Companion.getEmpty()) {
                Object value$iv46 = new FocusRequester();
                $composer3.updateRememberedValue(value$iv46);
                it$iv86 = value$iv46;
            }
            FocusRequester inputFocusRequester2 = (FocusRequester) it$iv86;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(261501080);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            Object it$iv87 = $composer3.rememberedValue();
            if (it$iv87 == Composer.Companion.getEmpty()) {
                Object value$iv47 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv47);
                it$iv87 = value$iv47;
            }
            MutableState inputFocused$delegate = (MutableState) it$iv87;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(261512053);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            Object it$iv88 = $composer3.rememberedValue();
            if (it$iv88 == Composer.Companion.getEmpty()) {
                Object value$iv48 = SnapshotStateKt.mutableStateOf$default(Float.valueOf(0.0f), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv48);
                it$iv88 = value$iv48;
            }
            MutableState sendSwipeProgress$delegate = (MutableState) it$iv88;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(261518590);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            Object it$iv89 = $composer3.rememberedValue();
            if (it$iv89 == Composer.Companion.getEmpty()) {
                Object value$iv49 = SnapshotStateKt.mutableStateOf$default(Offset.box-impl(Offset.Companion.getZero-F1C5BW0()), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv49);
                it$iv89 = value$iv49;
            }
            MutableState sendSwipeLocation$delegate = (MutableState) it$iv89;
            $composer3.endReplaceGroup();
            CompositionLocal this_$iv6 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume6 = $composer3.consume(this_$iv6);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Density $this$ChatScreen_u24lambda_u24101 = (Density) objConsume6;
            float swipeThresholdPx = $this$ChatScreen_u24lambda_u24101.toPx-0680j_4(Dp.constructor-impl(SessionEnteringDots.ENTER_DELAY_MS));
            CompositionLocal this_$iv7 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume7 = $composer3.consume(this_$iv7);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Density $this$ChatScreen_u24lambda_u24102 = (Density) objConsume7;
            float swipeHapticOffsetPx = $this$ChatScreen_u24lambda_u24102.toPx-0680j_4(Dp.constructor-impl(60));
            CompositionLocal this_$iv8 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume8 = $composer3.consume(this_$iv8);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Density $this$ChatScreen_u24lambda_u24103 = (Density) objConsume8;
            float swipeArrowHalfPx = $this$ChatScreen_u24lambda_u24103.toPx-0680j_4(Dp.constructor-impl(17));
            CompositionLocal this_$iv9 = CompositionLocalsKt.getLocalHapticFeedback();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume9 = $composer3.consume(this_$iv9);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            HapticFeedback swipeHaptics = (HapticFeedback) objConsume9;
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object value$iv$iv2 = $composer3.rememberedValue();
            if (value$iv$iv2 == Composer.Companion.getEmpty()) {
                value$iv$iv2 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                $composer3.updateRememberedValue(value$iv$iv2);
            }
            final CoroutineScope coroutineScope = (CoroutineScope) value$iv$iv2;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(261537784);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            Object value$iv50 = $composer3.rememberedValue();
            if (value$iv50 == Composer.Companion.getEmpty()) {
                value$iv50 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv50);
            }
            final MutableState showModelPicker$delegate = (MutableState) value$iv50;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(261546876);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            Object value$iv51 = $composer3.rememberedValue();
            if (value$iv51 == Composer.Companion.getEmpty()) {
                value$iv51 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda6
                    public final Object invoke() {
                        return ChatScreenKt.ChatScreen$lambda$108$lambda$107(showModelPicker$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv51);
            }
            $composer3.endReplaceGroup();
            Function0 reopenModelPickerOnResume = ReopenOnResumeKt.rememberReopenOnResume((Function0) value$iv51, $composer3, 6);
            $composer3.startReplaceGroup(261598103);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            Object it$iv90 = $composer3.rememberedValue();
            if (it$iv90 == Composer.Companion.getEmpty()) {
                Object value$iv52 = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer3.updateRememberedValue(value$iv52);
                it$iv90 = value$iv52;
            }
            MutableIntState modelPickerInteractionGeneration$delegate = (MutableIntState) it$iv90;
            $composer3.endReplaceGroup();
            int iChatScreen$lambda$110 = ChatScreen$lambda$110(modelPickerInteractionGeneration$delegate);
            $composer3.startReplaceGroup(261600299);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv62 = $composer3.changed(iChatScreen$lambda$110);
            Object it$iv91 = $composer3.rememberedValue();
            if (invalid$iv62 || it$iv91 == Composer.Companion.getEmpty()) {
                Object value$iv53 = InteractionSourceKt.MutableInteractionSource();
                $composer3.updateRememberedValue(value$iv53);
                it$iv91 = value$iv53;
            }
            MutableInteractionSource modelPickerInteraction = (MutableInteractionSource) it$iv91;
            $composer3.endReplaceGroup();
            Boolean boolValueOf2 = Boolean.valueOf(ChatScreen$lambda$105(showModelPicker$delegate));
            $composer3.startReplaceGroup(261604190);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            ChatScreenKt$ChatScreen$20$1 value$iv54 = $composer3.rememberedValue();
            if (value$iv54 == Composer.Companion.getEmpty()) {
                value$iv54 = new ChatScreenKt$ChatScreen$20$1(showModelPicker$delegate, modelPickerInteractionGeneration$delegate, null);
                $composer3.updateRememberedValue(value$iv54);
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf2, (Function2) value$iv54, $composer3, 0);
            $composer3.startReplaceGroup(261613816);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            Object it$iv92 = $composer3.rememberedValue();
            if (it$iv92 == Composer.Companion.getEmpty()) {
                Object value$iv55 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv55);
                it$iv92 = value$iv55;
            }
            MutableState showThinkingLevelSheet$delegate = (MutableState) it$iv92;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(261615768);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            Object it$iv93 = $composer3.rememberedValue();
            if (it$iv93 == Composer.Companion.getEmpty()) {
                Object value$iv56 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv56);
                it$iv93 = value$iv56;
            }
            MutableState showAttachMenu$delegate = (MutableState) it$iv93;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(261617656);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            Object it$iv94 = $composer3.rememberedValue();
            if (it$iv94 == Composer.Companion.getEmpty()) {
                Object value$iv57 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv57);
                it$iv94 = value$iv57;
            }
            MutableState showChatMenu$delegate = (MutableState) it$iv94;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(261621880);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            Object it$iv95 = $composer3.rememberedValue();
            if (it$iv95 == Composer.Companion.getEmpty()) {
                Object value$iv58 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv58);
                it$iv95 = value$iv58;
            }
            MutableState showSpeedMenu$delegate = (MutableState) it$iv95;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(261623864);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            Object it$iv96 = $composer3.rememberedValue();
            if (it$iv96 == Composer.Companion.getEmpty()) {
                Object value$iv59 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv59);
                it$iv96 = value$iv59;
            }
            MutableState showSkillsSheet$delegate = (MutableState) it$iv96;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(261627992);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            Object it$iv97 = $composer3.rememberedValue();
            if (it$iv97 == Composer.Companion.getEmpty()) {
                Object value$iv60 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv60);
                it$iv97 = value$iv60;
            }
            MutableState showMcpsSheet$delegate = (MutableState) it$iv97;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(261630104);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            Object it$iv98 = $composer3.rememberedValue();
            if (it$iv98 == Composer.Companion.getEmpty()) {
                Object value$iv61 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv61);
                it$iv98 = value$iv61;
            }
            MutableState showTokenUsageSheet$delegate = (MutableState) it$iv98;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(261640600);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            Object it$iv99 = $composer3.rememberedValue();
            if (it$iv99 == Composer.Companion.getEmpty()) {
                Object value$iv62 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv62);
                it$iv99 = value$iv62;
            }
            MutableState showMoveSheet$delegate = (MutableState) it$iv99;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(261642712);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            Object it$iv100 = $composer3.rememberedValue();
            if (it$iv100 == Composer.Companion.getEmpty()) {
                Object value$iv63 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv63);
                it$iv100 = value$iv63;
            }
            MutableState showClearChatDialog$delegate = (MutableState) it$iv100;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(261653824);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            Object it$iv101 = $composer3.rememberedValue();
            if (it$iv101 == Composer.Companion.getEmpty()) {
                Object value$iv64 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv64);
                it$iv101 = value$iv64;
            }
            MutableState deleteFromHereTargetId$delegate = (MutableState) it$iv101;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(261662880);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            Object it$iv102 = $composer3.rememberedValue();
            if (it$iv102 == Composer.Companion.getEmpty()) {
                Object value$iv65 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv65);
                it$iv102 = value$iv65;
            }
            MutableState compactAboveTargetId$delegate = (MutableState) it$iv102;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(261672280);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            Object it$iv103 = $composer3.rememberedValue();
            if (it$iv103 == Composer.Companion.getEmpty()) {
                Object value$iv66 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv66);
                it$iv103 = value$iv66;
            }
            MutableState showNewChatStopDialog$delegate = (MutableState) it$iv103;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(261676522);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            Object it$iv104 = $composer3.rememberedValue();
            if (it$iv104 == Composer.Companion.getEmpty()) {
                Object value$iv67 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv67);
                it$iv104 = value$iv67;
            }
            final MutableState shareRequest$delegate = (MutableState) it$iv104;
            $composer3.endReplaceGroup();
            final String newChatTitle = StringResources_androidKt.stringResource(R.string.new_chat, $composer3, 0);
            $composer3.startReplaceGroup(261686788);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv63 = $composer3.changedInstance(viewModel2) | $composer3.changed(newChatTitle) | $composer3.changedInstance(context);
            Object it$iv105 = $composer3.rememberedValue();
            if (invalid$iv63 || it$iv105 == Composer.Companion.getEmpty()) {
                Object value$iv68 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda7
                    public final Object invoke(Object obj) {
                        return ChatScreenKt.ChatScreen$lambda$154$lambda$153(viewModel2, newChatTitle, context, shareRequest$delegate, (String) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv68);
                it$iv105 = value$iv68;
            }
            Function1 openSharePicker = (Function1) it$iv105;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(261694904);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            Object value$iv69 = $composer3.rememberedValue();
            if (value$iv69 == Composer.Companion.getEmpty()) {
                value$iv69 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv69);
            }
            MutableState showEnhancedCacheDialog$delegate = (MutableState) value$iv69;
            $composer3.endReplaceGroup();
            State clearChatRequested$delegate = SnapshotStateKt.collectAsState(viewModel2.getClearChatConfirmRequested(), (CoroutineContext) null, $composer3, 0, 1);
            Boolean boolValueOf3 = Boolean.valueOf(ChatScreen$lambda$158(clearChatRequested$delegate));
            $composer3.startReplaceGroup(261708035);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv64 = $composer3.changed(clearChatRequested$delegate) | $composer3.changedInstance(viewModel2);
            Object it$iv106 = $composer3.rememberedValue();
            if (invalid$iv64 || it$iv106 == Composer.Companion.getEmpty()) {
                Object value$iv70 = (Function2) new ChatScreenKt$ChatScreen$21$1(viewModel2, clearChatRequested$delegate, showClearChatDialog$delegate, null);
                $composer3.updateRememberedValue(value$iv70);
                it$iv106 = value$iv70;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf3, (Function2) it$iv106, $composer3, 0);
            ActivityResultContract pickMultipleVisualMedia = new ActivityResultContracts.PickMultipleVisualMedia(ATTACHMENT_PICK_LIMIT);
            $composer3.startReplaceGroup(261733451);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv65 = $composer3.changedInstance(context) | $composer3.changedInstance(viewModel2);
            Object it$iv107 = $composer3.rememberedValue();
            if (invalid$iv65 || it$iv107 == Composer.Companion.getEmpty()) {
                Object value$iv71 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda8
                    public final Object invoke(Object obj) {
                        return ChatScreenKt.ChatScreen$lambda$161$lambda$160(context, viewModel2, (List) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv71);
                it$iv107 = value$iv71;
            }
            $composer3.endReplaceGroup();
            ManagedActivityResultLauncher mediaPickerLauncher = ActivityResultRegistryKt.rememberLauncherForActivityResult(pickMultipleVisualMedia, (Function1) it$iv107, $composer3, 0);
            Object[] objArr = new Object[0];
            $composer3.startReplaceGroup(261810100);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            Object it$iv108 = $composer3.rememberedValue();
            if (it$iv108 == Composer.Companion.getEmpty()) {
                Object value$iv72 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda9
                    public final Object invoke() {
                        return ChatScreenKt.ChatScreen$lambda$163$lambda$162();
                    }
                };
                $composer3.updateRememberedValue(value$iv72);
                it$iv108 = value$iv72;
            }
            $composer3.endReplaceGroup();
            final MutableState pendingCameraUri$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) it$iv108, $composer3, 48);
            Object[] objArr2 = new Object[0];
            $composer3.startReplaceGroup(261812695);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            Object it$iv109 = $composer3.rememberedValue();
            if (it$iv109 == Composer.Companion.getEmpty()) {
                Object value$iv73 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda10
                    public final Object invoke() {
                        return ChatScreenKt.ChatScreen$lambda$167$lambda$166();
                    }
                };
                $composer3.updateRememberedValue(value$iv73);
                it$iv109 = value$iv73;
            }
            $composer3.endReplaceGroup();
            final MutableState pendingCameraFilePath$delegate2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) it$iv109, $composer3, 48);
            ActivityResultContract startActivityForResult = new ActivityResultContracts.StartActivityForResult();
            $composer3.startReplaceGroup(261819377);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv66 = $composer3.changed(pendingCameraUri$delegate) | $composer3.changed(pendingCameraFilePath$delegate2) | $composer3.changedInstance(context) | $composer3.changedInstance(viewModel2);
            Object it$iv110 = $composer3.rememberedValue();
            if (invalid$iv66 || it$iv110 == Composer.Companion.getEmpty()) {
                value$iv = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda13
                    public final Object invoke(Object obj) {
                        return ChatScreenKt.ChatScreen$lambda$172$lambda$171(context, viewModel2, pendingCameraUri$delegate, pendingCameraFilePath$delegate2, (ActivityResult) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv110;
            }
            $composer3.endReplaceGroup();
            final ManagedActivityResultLauncher cameraLauncher = ActivityResultRegistryKt.rememberLauncherForActivityResult(startActivityForResult, (Function1) value$iv, $composer3, 0);
            $composer3.startReplaceGroup(261863529);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv67 = $composer3.changedInstance(context) | $composer3.changed(pendingCameraUri$delegate) | $composer3.changed(pendingCameraFilePath$delegate2) | $composer3.changedInstance(cameraLauncher);
            Object it$iv111 = $composer3.rememberedValue();
            if (invalid$iv67 || it$iv111 == Composer.Companion.getEmpty()) {
                Object value$iv74 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda14
                    public final Object invoke() {
                        return ChatScreenKt.ChatScreen$lambda$177$lambda$176(context, pendingCameraUri$delegate, pendingCameraFilePath$delegate2, cameraLauncher);
                    }
                };
                $composer3.updateRememberedValue(value$iv74);
                it$iv111 = value$iv74;
            }
            final Function0 launchCamera = (Function0) it$iv111;
            $composer3.endReplaceGroup();
            ActivityResultContract requestPermission = new ActivityResultContracts.RequestPermission();
            $composer3.startReplaceGroup(261914284);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv68 = $composer3.changed(launchCamera);
            Object value$iv75 = $composer3.rememberedValue();
            if (invalid$iv68) {
                pendingCameraFilePath$delegate = pendingCameraFilePath$delegate2;
            } else {
                pendingCameraFilePath$delegate = pendingCameraFilePath$delegate2;
                if (value$iv75 == Composer.Companion.getEmpty()) {
                }
                $composer3.endReplaceGroup();
                ManagedActivityResultLauncher cameraPermissionLauncher = ActivityResultRegistryKt.rememberLauncherForActivityResult(requestPermission, (Function1) value$iv75, $composer3, 0);
                $composer3.startReplaceGroup(261929452);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv = $composer3.changedInstance(context) | $composer3.changed(launchCamera) | $composer3.changedInstance(cameraPermissionLauncher);
                it$iv = $composer3.rememberedValue();
                if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv76 = (Function2) new ChatScreenKt$ChatScreen$22$1(context, launchCamera, cameraPermissionLauncher, null);
                    $composer3.updateRememberedValue(value$iv76);
                    it$iv = value$iv76;
                }
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(sessionId, (Function2) it$iv, $composer3, $dirty & 14);
                ActivityResultContract openMultipleDocuments = new ActivityResultContracts.OpenMultipleDocuments();
                $composer3.startReplaceGroup(261969588);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv2 = $composer3.changedInstance(context) | $composer3.changedInstance(viewModel2);
                it$iv2 = $composer3.rememberedValue();
                if (!invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv77 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda16
                        public final Object invoke(Object obj) {
                            return ChatScreenKt.ChatScreen$lambda$182$lambda$181(context, viewModel2, (List) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv77);
                    it$iv2 = value$iv77;
                }
                $composer3.endReplaceGroup();
                ManagedActivityResultLauncher filePickerLauncher = ActivityResultRegistryKt.rememberLauncherForActivityResult(openMultipleDocuments, (Function1) it$iv2, $composer3, 0);
                $composer3.startReplaceGroup(262013358);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                it$iv3 = $composer3.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv78 = SnapshotStateKt.mutableStateOf$default(new String[0], (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer3.updateRememberedValue(value$iv78);
                    it$iv3 = value$iv78;
                }
                final MutableState currentPermissionsRef = (MutableState) it$iv3;
                $composer3.endReplaceGroup();
                ActivityResultContract requestMultiplePermissions = new ActivityResultContracts.RequestMultiplePermissions();
                $composer3.startReplaceGroup(262020195);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv3 = $composer3.changedInstance(context);
                it$iv4 = $composer3.rememberedValue();
                if (!invalid$iv3 || it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv79 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda17
                        public final Object invoke(Object obj) {
                            return ChatScreenKt.ChatScreen$lambda$186$lambda$185(currentPermissionsRef, context, (Map) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv79);
                    it$iv4 = value$iv79;
                }
                $composer3.endReplaceGroup();
                ActivityResultRegistryKt.rememberLauncherForActivityResult(requestMultiplePermissions, (Function1) it$iv4, $composer3, 0);
                final String tagScroll2 = "ChatScrollFollow";
                $composer3.startReplaceGroup(262055385);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv4 = $composer3.changed(listState);
                it$iv5 = $composer3.rememberedValue();
                if (!invalid$iv4 || it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv80 = (Function4) new ChatScreenKt$ChatScreen$tracedScrollToItem$1$1(listState, null);
                    $composer3.updateRememberedValue(value$iv80);
                    it$iv5 = value$iv80;
                }
                final Function4 tracedScrollToItem = (Function4) it$iv5;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(262085951);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv5 = $composer3.changed(listState);
                it$iv6 = $composer3.rememberedValue();
                if (!invalid$iv5 || it$iv6 == Composer.Companion.getEmpty()) {
                    Object value$iv81 = (Function3) new ChatScreenKt$ChatScreen$tracedScrollBy$1$1(listState, null);
                    $composer3.updateRememberedValue(value$iv81);
                    it$iv6 = value$iv81;
                }
                Function3 tracedScrollBy = (Function3) it$iv6;
                $composer3.endReplaceGroup();
                CompositionLocal this_$iv10 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume10 = $composer3.consume(this_$iv10);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                Density $this$ChatScreen_u24lambda_u24189 = (Density) objConsume10;
                final float nearBottomThresholdPx = $this$ChatScreen_u24lambda_u24189.toPx-0680j_4(Dp.constructor-impl(32));
                $composer3.startReplaceGroup(262203044);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv6 = $composer3.changed(listState) | $composer3.changed(nearBottomThresholdPx);
                it$iv7 = $composer3.rememberedValue();
                if (!invalid$iv6 || it$iv7 == Composer.Companion.getEmpty()) {
                    Object value$iv82 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda18
                        public final Object invoke() {
                            return Boolean.valueOf(ChatScreenKt.ChatScreen$lambda$193$lambda$192(listState, nearBottomThresholdPx, tagScroll2));
                        }
                    });
                    $composer3.updateRememberedValue(value$iv82);
                    it$iv7 = value$iv82;
                }
                final State isNearBottom = (State) it$iv7;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(262326661);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv7 = $composer3.changed(listState);
                it$iv8 = $composer3.rememberedValue();
                if (!invalid$iv7 || it$iv8 == Composer.Companion.getEmpty()) {
                    Object value$iv83 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda19
                        public final Object invoke() {
                            return Boolean.valueOf(ChatScreenKt.ChatScreen$lambda$196$lambda$195(listState, tagScroll2));
                        }
                    });
                    $composer3.updateRememberedValue(value$iv83);
                    it$iv8 = value$iv83;
                }
                State contentOverflows = (State) it$iv8;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(262412075);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv8 = $composer3.changed(listState);
                it$iv9 = $composer3.rememberedValue();
                if (!invalid$iv8 || it$iv9 == Composer.Companion.getEmpty()) {
                    Object value$iv84 = SnapshotStateKt.mutableStateMapOf();
                    $composer3.updateRememberedValue(value$iv84);
                    it$iv9 = value$iv84;
                }
                final SnapshotStateMap itemSizeByIndex = (SnapshotStateMap) it$iv9;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(262415032);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv9 = $composer3.changed(listState) | $composer3.changed(itemSizeByIndex);
                it$iv10 = $composer3.rememberedValue();
                if (!invalid$iv9 || it$iv10 == Composer.Companion.getEmpty()) {
                    Object value$iv85 = (Function2) new ChatScreenKt$ChatScreen$23$1(listState, itemSizeByIndex, null);
                    $composer3.updateRememberedValue(value$iv85);
                    it$iv10 = value$iv85;
                }
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(listState, (Function2) it$iv10, $composer3, 0);
                $composer3.startReplaceGroup(262454677);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv10 = $composer3.changed(listState) | $composer3.changed(itemSizeByIndex);
                it$iv11 = $composer3.rememberedValue();
                if (!invalid$iv10 || it$iv11 == Composer.Companion.getEmpty()) {
                    Object value$iv86 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda20
                        public final Object invoke() {
                            return Integer.valueOf(ChatScreenKt.ChatScreen$lambda$200$lambda$199(itemSizeByIndex));
                        }
                    });
                    $composer3.updateRememberedValue(value$iv86);
                    it$iv11 = value$iv86;
                }
                State avgItemSize = (State) it$iv11;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(262489176);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                value$iv2 = $composer3.rememberedValue();
                if (value$iv2 == Composer.Companion.getEmpty()) {
                    value$iv2 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer3.updateRememberedValue(value$iv2);
                }
                userScrolledAway$delegate = (MutableState) value$iv2;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(262496436);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv11 = $composer3.changed(listState);
                it$iv12 = $composer3.rememberedValue();
                if (!invalid$iv11 || it$iv12 == Composer.Companion.getEmpty()) {
                    Object value$iv87 = new ReadingAnchor(listState, toggleAnchor);
                    $composer3.updateRememberedValue(value$iv87);
                    it$iv12 = value$iv87;
                }
                ReadingAnchor readingAnchor = (ReadingAnchor) it$iv12;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(262499402);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                value$iv3 = $composer3.rememberedValue();
                if (value$iv3 == Composer.Companion.getEmpty()) {
                    value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda21
                        public final Object invoke() {
                            return Boolean.valueOf(ChatScreenKt.ChatScreen$lambda$202(userScrolledAway$delegate));
                        }
                    };
                    $composer3.updateRememberedValue(value$iv3);
                }
                $composer3.endReplaceGroup();
                readingAnchor.setReaderAway((Function0) value$iv3);
                readingAnchor.setScope(toggleAnchorScope);
                $composer3.startReplaceGroup(262519723);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                if (($dirty & 14) == 4) {
                    invalid$iv12 = true;
                } else {
                    invalid$iv12 = false;
                }
                it$iv13 = $composer3.rememberedValue();
                if (!invalid$iv12 || it$iv13 == Composer.Companion.getEmpty()) {
                    Object value$iv88 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer3.updateRememberedValue(value$iv88);
                    it$iv13 = value$iv88;
                }
                MutableState lastJumpedUserId$delegate = (MutableState) it$iv13;
                $composer3.endReplaceGroup();
                Integer numValueOf2 = Integer.valueOf(ChatScreen$lambda$28(messages$delegate).size());
                $composer3.startReplaceGroup(262532241);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv13 = $composer3.changed(lastJumpedUserId$delegate);
                Object it$iv112 = $composer3.rememberedValue();
                if (!invalid$iv13 || it$iv112 == Composer.Companion.getEmpty()) {
                    value$iv4 = new ChatScreenKt$ChatScreen$25$1(lastJumpedUserId$delegate, null);
                    $composer3.updateRememberedValue(value$iv4);
                } else {
                    value$iv4 = it$iv112;
                }
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(numValueOf2, (Function2) value$iv4, $composer3, 0);
                $composer3.startReplaceGroup(262591866);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                if (($dirty & 14) == 4) {
                    invalid$iv14 = true;
                } else {
                    invalid$iv14 = false;
                }
                it$iv14 = $composer3.rememberedValue();
                if (!invalid$iv14 || it$iv14 == Composer.Companion.getEmpty()) {
                    Object value$iv89 = SnapshotStateKt.mutableStateOf$default(MapsKt.emptyMap(), (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer3.updateRememberedValue(value$iv89);
                    it$iv14 = value$iv89;
                }
                MutableState flatRowIndexByKey = (MutableState) it$iv14;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(262614988);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv15 = $composer3.changed(listState) | $composer3.changed(messages$delegate) | $composer3.changedInstance(tracedScrollToItem) | $composer3.changed(lastJumpedUserId$delegate) | $composer3.changed(flatRowIndexByKey);
                it$iv15 = $composer3.rememberedValue();
                if (!invalid$iv15 || it$iv15 == Composer.Companion.getEmpty()) {
                    Object value$iv90 = (Function1) new ChatScreenKt$ChatScreen$scrollToPreviousUserTurn$1$1(listState, tracedScrollToItem, flatRowIndexByKey, messages$delegate, lastJumpedUserId$delegate, null);
                    $composer3.updateRememberedValue(value$iv90);
                    it$iv15 = value$iv90;
                }
                Function1 scrollToPreviousUserTurn = (Function1) it$iv15;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(263193894);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv16 = $composer3.changed(isNearBottom) | $composer3.changed(messages$delegate) | $composer3.changed(contentOverflows) | $composer3.changed(lastJumpedUserId$delegate) | $composer3.changed(listState);
                it$iv16 = $composer3.rememberedValue();
                if (!invalid$iv16 || it$iv16 == Composer.Companion.getEmpty()) {
                    Object value$iv91 = (Function2) new ChatScreenKt$ChatScreen$26$1(isNearBottom, contentOverflows, listState, messages$delegate, userScrolledAway$delegate, lastJumpedUserId$delegate, null);
                    $composer3.updateRememberedValue(value$iv91);
                    it$iv16 = value$iv91;
                }
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(listState, (Function2) it$iv16, $composer3, 0);
                final boolean hasHardwareKeyboard = HardwareKeyboardKt.rememberHasHardwareKeyboard($composer3, 0);
                $composer3.startReplaceGroup(263282616);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv17 = $composer3.changed(hasHardwareKeyboard) | $composer3.changed(keyboardController) | $composer3.changedInstance(focusManager);
                it$iv17 = $composer3.rememberedValue();
                if (!invalid$iv17 || it$iv17 == Composer.Companion.getEmpty()) {
                    Object value$iv92 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda23
                        public final Object invoke() {
                            return ChatScreenKt.ChatScreen$lambda$215$lambda$214(hasHardwareKeyboard, keyboardController, focusManager);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv92);
                    it$iv17 = value$iv92;
                }
                final Function0 releaseComposerAfterSend = (Function0) it$iv17;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(263290167);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv18 = $composer3.changedInstance(viewModel2) | $composer3.changed(releaseComposerAfterSend) | $composer3.changed(noteSendForInputModePref) | $composer3.changedInstance(coroutineScope) | $composer3.changedInstance(tracedScrollToItem);
                it$iv18 = $composer3.rememberedValue();
                if (!invalid$iv18 || it$iv18 == Composer.Companion.getEmpty()) {
                    Object value$iv93 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda25
                        public final Object invoke(Object obj) {
                            return ChatScreenKt.ChatScreen$lambda$217$lambda$216(viewModel2, releaseComposerAfterSend, noteSendForInputModePref, coroutineScope, lastSendTimeMs$delegate, userScrolledAway$delegate, tracedScrollToItem, (String) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv93);
                    it$iv18 = value$iv93;
                }
                final Function1 performSendOrEnqueueNow = (Function1) it$iv18;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(263351016);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv19 = $composer3.changedInstance(viewModel2) | $composer3.changed(performSendOrEnqueueNow);
                it$iv19 = $composer3.rememberedValue();
                if (!invalid$iv19 || it$iv19 == Composer.Companion.getEmpty()) {
                    Object value$iv94 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda26
                        public final Object invoke() {
                            return ChatScreenKt.ChatScreen$lambda$219$lambda$218(viewModel2, performSendOrEnqueueNow);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv94);
                    it$iv19 = value$iv94;
                }
                final Function0 submitAfterVoice = (Function0) it$iv19;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(263384615);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv20 = $composer3.changedInstance(coroutineScope) | $composer3.changedInstance(context) | $composer3.changed(submitAfterVoice);
                it$iv20 = $composer3.rememberedValue();
                if (!invalid$iv20 || it$iv20 == Composer.Companion.getEmpty()) {
                    Object value$iv95 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda27
                        public final Object invoke() {
                            return Boolean.valueOf(ChatScreenKt.ChatScreen$lambda$222$lambda$221(coroutineScope, context, submitAfterVoice));
                        }
                    };
                    $composer3.updateRememberedValue(value$iv95);
                    it$iv20 = value$iv95;
                }
                final Function0 deferSendUntilVoiceFinished = (Function0) it$iv20;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(263391083);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv21 = $composer3.changed(deferSendUntilVoiceFinished) | $composer3.changed(performSendOrEnqueueNow);
                it$iv21 = $composer3.rememberedValue();
                if (!invalid$iv21 || it$iv21 == Composer.Companion.getEmpty()) {
                    Object value$iv96 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda28
                        public final Object invoke(Object obj) {
                            return ChatScreenKt.ChatScreen$lambda$224$lambda$223(deferSendUntilVoiceFinished, performSendOrEnqueueNow, (String) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv96);
                    it$iv21 = value$iv96;
                }
                Function1 performSendOrEnqueue = (Function1) it$iv21;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(263417973);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                value$iv5 = $composer3.rememberedValue();
                if (value$iv5 == Composer.Companion.getEmpty()) {
                    value$iv5 = SnapshotStateKt.mutableStateOf$default(0L, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer3.updateRememberedValue(value$iv5);
                }
                final MutableState lastInterruptMs$delegate = (MutableState) value$iv5;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(263442168);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                it$iv22 = $composer3.rememberedValue();
                if (it$iv22 == Composer.Companion.getEmpty()) {
                    Object value$iv97 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer3.updateRememberedValue(value$iv97);
                    it$iv22 = value$iv97;
                }
                isUserDragging$delegate = (MutableState) it$iv22;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(263444348);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                value$iv6 = $composer3.rememberedValue();
                if (value$iv6 == Composer.Companion.getEmpty()) {
                    value$iv6 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda29
                        public final Object invoke() {
                            return Boolean.valueOf(ChatScreenKt.ChatScreen$lambda$232$lambda$231(userScrolledAway$delegate, isUserDragging$delegate));
                        }
                    };
                    $composer3.updateRememberedValue(value$iv6);
                }
                $composer3.endReplaceGroup();
                readingAnchor.setKeepOnResize((Function0) value$iv6);
                $composer3.startReplaceGroup(263447941);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv22 = $composer3.changed(listState) | $composer3.changed(lastJumpedUserId$delegate) | $composer3.changed(isNearBottom);
                it$iv23 = $composer3.rememberedValue();
                if (!invalid$iv22 || it$iv23 == Composer.Companion.getEmpty()) {
                    Object value$iv98 = (Function2) new ChatScreenKt$ChatScreen$28$1(listState, isNearBottom, isUserDragging$delegate, lastJumpedUserId$delegate, lastInterruptMs$delegate, userScrolledAway$delegate, null);
                    $composer3.updateRememberedValue(value$iv98);
                    it$iv23 = value$iv98;
                }
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(listState, (Function2) it$iv23, $composer3, 0);
                $composer3.startReplaceGroup(263512600);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                value$iv7 = $composer3.rememberedValue();
                if (value$iv7 == Composer.Companion.getEmpty()) {
                    value$iv7 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer3.updateRememberedValue(value$iv7);
                }
                final MutableState childScrollGestureOpen$delegate = (MutableState) value$iv7;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(263514645);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                it$iv24 = $composer3.rememberedValue();
                if (it$iv24 == Composer.Companion.getEmpty()) {
                    Object value$iv99 = SnapshotStateKt.mutableStateOf$default(0L, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer3.updateRememberedValue(value$iv99);
                    it$iv24 = value$iv99;
                }
                final MutableState lastChildScrollMs$delegate = (MutableState) it$iv24;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(263518019);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv23 = $composer3.changed(listState);
                it$iv25 = $composer3.rememberedValue();
                if (!invalid$iv23 || it$iv25 == Composer.Companion.getEmpty()) {
                    Object value$iv100 = new NestedScrollConnection() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$childScrollWatch$1$1
                        /* JADX INFO: renamed from: onPreScroll-OzD1aCk, reason: not valid java name */
                        public long m282onPreScrollOzD1aCk(long available, int source) {
                            int bits$iv$iv$iv = (int) (4294967295L & available);
                            if (ChatNestedScrollFollow.INSTANCE.isChildUserScroll(NestedScrollSource.equals-impl0(source, NestedScrollSource.Companion.getUserInput-WNlRxjI()), Float.intBitsToFloat(bits$iv$iv$iv), ChatScreenKt.ChatScreen$lambda$229(isUserDragging$delegate))) {
                                ChatScreenKt.ChatScreen$lambda$236(childScrollGestureOpen$delegate, true);
                                ChatScreenKt.ChatScreen$lambda$239(lastChildScrollMs$delegate, System.currentTimeMillis());
                            }
                            return Offset.Companion.getZero-F1C5BW0();
                        }

                        /* JADX INFO: renamed from: onPostFling-RZ2iAVY, reason: not valid java name */
                        public Object m281onPostFlingRZ2iAVY(long consumed, long available, Continuation<? super Velocity> continuation) {
                            if (ChatScreenKt.ChatScreen$lambda$235(childScrollGestureOpen$delegate)) {
                                ChatScreenKt.ChatScreen$lambda$236(childScrollGestureOpen$delegate, false);
                                ChatScreenKt.ChatScreen$lambda$227(lastInterruptMs$delegate, System.currentTimeMillis());
                                boolean away = ChatNestedScrollFollow.INSTANCE.scrolledAwayAfterGesture(((Boolean) isNearBottom.getValue()).booleanValue());
                                if (away != ChatScreenKt.ChatScreen$lambda$202(userScrolledAway$delegate)) {
                                    ChatScreenKt.ChatScreen$lambda$203(userScrolledAway$delegate, away);
                                }
                                AppLogger.INSTANCE.debug("ScrollFollow", "child scroll gesture ended scrolledAway=" + away);
                            }
                            return Velocity.box-impl(Velocity.Companion.getZero-9UxMQ8M());
                        }
                    };
                    $composer3.updateRememberedValue(value$iv100);
                    it$iv25 = value$iv100;
                }
                ChatScreenKt$ChatScreen$childScrollWatch$1$1 childScrollWatch = (ChatScreenKt$ChatScreen$childScrollWatch$1$1) it$iv25;
                $composer3.endReplaceGroup();
                Object value = isNearBottom.getValue();
                $composer3.startReplaceGroup(263605666);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv24 = $composer3.changed(isNearBottom);
                it$iv26 = $composer3.rememberedValue();
                if (!invalid$iv24 || it$iv26 == Composer.Companion.getEmpty()) {
                    Object value$iv101 = (Function2) new ChatScreenKt$ChatScreen$29$1(isNearBottom, userScrolledAway$delegate, lastInterruptMs$delegate, null);
                    $composer3.updateRememberedValue(value$iv101);
                    it$iv26 = value$iv101;
                }
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(value, (Function2) it$iv26, $composer3, 0);
                WindowInsets ime = WindowInsets_androidKt.getIme(WindowInsets.Companion, $composer3, 6);
                CompositionLocal this_$iv11 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume11 = $composer3.consume(this_$iv11);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                int imeBottomPx = ime.getBottom((Density) objConsume11);
                Integer numValueOf3 = Integer.valueOf(imeBottomPx);
                $composer3.startReplaceGroup(263640266);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv25 = $composer3.changed(isNearBottom);
                it$iv27 = $composer3.rememberedValue();
                if (!invalid$iv25 || it$iv27 == Composer.Companion.getEmpty()) {
                    Object value$iv102 = (Function2) new ChatScreenKt$ChatScreen$30$1(isNearBottom, userScrolledAway$delegate, null);
                    $composer3.updateRememberedValue(value$iv102);
                    it$iv27 = value$iv102;
                }
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(numValueOf3, (Function2) it$iv27, $composer3, 0);
                $composer3.startReplaceGroup(263659144);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv26 = $composer3.changedInstance(viewModel2) | $composer3.changedInstance(tracedScrollToItem);
                it$iv28 = $composer3.rememberedValue();
                if (!invalid$iv26 || it$iv28 == Composer.Companion.getEmpty()) {
                    Object value$iv103 = (Function2) new ChatScreenKt$ChatScreen$31$1(viewModel2, tracedScrollToItem, userScrolledAway$delegate, null);
                    $composer3.updateRememberedValue(value$iv103);
                    it$iv28 = value$iv103;
                }
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(listState, viewModel2, (Function2) it$iv28, $composer3, 0);
                Integer numValueOf4 = Integer.valueOf(ChatScreen$lambda$28(messages$delegate).size());
                $composer3.startReplaceGroup(263675873);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv27 = $composer3.changed(messages$delegate) | $composer3.changedInstance(tracedScrollToItem);
                it$iv29 = $composer3.rememberedValue();
                if (!invalid$iv27 || it$iv29 == Composer.Companion.getEmpty()) {
                    Object value$iv104 = (Function2) new ChatScreenKt$ChatScreen$32$1(tracedScrollToItem, messages$delegate, lastUserAppendMs$delegate, userScrolledAway$delegate, null);
                    $composer3.updateRememberedValue(value$iv104);
                    it$iv29 = value$iv104;
                }
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(numValueOf4, (Function2) it$iv29, $composer3, 0);
                Boolean boolValueOf4 = Boolean.valueOf(ChatScreen$lambda$202(userScrolledAway$delegate));
                $composer3.startReplaceGroup(263784718);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv28 = $composer3.changed(messages$delegate) | $composer3.changedInstance(viewModel2) | $composer3.changed(listState) | $composer3.changed(avgItemSize) | $composer3.changedInstance(tracedScrollToItem);
                it$iv30 = $composer3.rememberedValue();
                if (!invalid$iv28 || it$iv30 == Composer.Companion.getEmpty()) {
                    Object value$iv105 = (Function2) new ChatScreenKt$ChatScreen$33$1(viewModel2, messages$delegate, listState, avgItemSize, tracedScrollToItem, userScrolledAway$delegate, lastInterruptMs$delegate, followLastDistPx$delegate, followLastGrowMs$delegate, null);
                    $composer3.updateRememberedValue(value$iv105);
                    it$iv30 = value$iv105;
                }
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(listState, boolValueOf4, (Function2) it$iv30, $composer3, 0);
                boolean streamingNowFlag = ChatScreen$lambda$33(isStreaming$delegate);
                Boolean boolValueOf5 = Boolean.valueOf(streamingNowFlag);
                $composer3.startReplaceGroup(264147476);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv29 = $composer3.changed(streamingNowFlag) | $composer3.changed(listState) | $composer3.changedInstance(tracedScrollToItem);
                it$iv31 = $composer3.rememberedValue();
                if (!invalid$iv29 || it$iv31 == Composer.Companion.getEmpty()) {
                    Object value$iv106 = (Function2) new ChatScreenKt$ChatScreen$34$1(streamingNowFlag, listState, tracedScrollToItem, lastStreamEndMs$delegate, userScrolledAway$delegate, lastInterruptMs$delegate, null);
                    $composer3.updateRememberedValue(value$iv106);
                    it$iv31 = value$iv106;
                }
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(boolValueOf5, (Function2) it$iv31, $composer3, 0);
                $composer3.startReplaceGroup(264232843);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv30 = $composer3.changed(listState) | $composer3.changedInstance(toggleAnchor) | $composer3.changed(isNearBottom) | $composer3.changedInstance(tracedScrollToItem) | $composer3.changedInstance(tracedScrollBy);
                it$iv32 = $composer3.rememberedValue();
                if (!invalid$iv30 || it$iv32 == Composer.Companion.getEmpty()) {
                    Object value$iv107 = (Function2) new ChatScreenKt$ChatScreen$35$1(listState, toggleAnchor, isNearBottom, tracedScrollToItem, tracedScrollBy, childScrollGestureOpen$delegate, lastChildScrollMs$delegate, userScrolledAway$delegate, null);
                    $composer3.updateRememberedValue(value$iv107);
                    it$iv32 = value$iv107;
                }
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(listState, (Function2) it$iv32, $composer3, 0);
                $composer3.startReplaceGroup(264327586);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv31 = $composer3.changed(listState) | $composer3.changed(isNearBottom) | $composer3.changedInstance(viewModel2) | $composer3.changedInstance(tracedScrollToItem);
                it$iv33 = $composer3.rememberedValue();
                if (!invalid$iv31 || it$iv33 == Composer.Companion.getEmpty()) {
                    Object value$iv108 = (Function2) new ChatScreenKt$ChatScreen$36$1(listState, isNearBottom, viewModel2, tracedScrollToItem, userScrolledAway$delegate, lastInterruptMs$delegate, null);
                    $composer3.updateRememberedValue(value$iv108);
                    it$iv33 = value$iv108;
                }
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(listState, (Function2) it$iv33, $composer3, 0);
                $composer3.startReplaceGroup(264582284);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv32 = $composer3.changed(isNearBottom) | $composer3.changed(listState) | $composer3.changedInstance(viewModel2);
                it$iv34 = $composer3.rememberedValue();
                if (!invalid$iv32 || it$iv34 == Composer.Companion.getEmpty()) {
                    Object value$iv109 = (Function2) new ChatScreenKt$ChatScreen$37$1(isNearBottom, listState, viewModel2, lastStreamEndMs$delegate, userScrolledAway$delegate, null);
                    $composer3.updateRememberedValue(value$iv109);
                    it$iv34 = value$iv109;
                }
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(listState, (Function2) it$iv34, $composer3, 0);
                $composer3.startReplaceGroup(264678201);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv33 = $composer3.changed(hasHardwareKeyboard);
                it$iv35 = $composer3.rememberedValue();
                if (!invalid$iv33 || it$iv35 == Composer.Companion.getEmpty()) {
                    inputFocusRequester = inputFocusRequester2;
                    tagScroll = "ChatScrollFollow";
                    Object value$iv110 = (Function2) new ChatScreenKt$ChatScreen$38$1(hasHardwareKeyboard, inputFocusRequester, tagScroll, null);
                    $composer3.updateRememberedValue(value$iv110);
                    it$iv35 = value$iv110;
                } else {
                    inputFocusRequester = inputFocusRequester2;
                    tagScroll = "ChatScrollFollow";
                }
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(sessionId, (Function2) it$iv35, $composer3, $dirty & 14);
                String strChatScreen$lambda$42 = ChatScreen$lambda$42(error$delegate);
                $composer3.startReplaceGroup(264704910);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv34 = $composer3.changed(error$delegate) | $composer3.changedInstance(viewModel2);
                Object it$iv113 = $composer3.rememberedValue();
                if (!invalid$iv34 || it$iv113 == Composer.Companion.getEmpty()) {
                    snackbarHostState = snackbarHostState2;
                    value$iv8 = new ChatScreenKt$ChatScreen$39$1(error$delegate, snackbarHostState, viewModel2, null);
                    $composer3.updateRememberedValue(value$iv8);
                } else {
                    value$iv8 = it$iv113;
                    snackbarHostState = snackbarHostState2;
                }
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(strChatScreen$lambda$42, (Function2) value$iv8, $composer3, 0);
                Unit unit = Unit.INSTANCE;
                $composer3.startReplaceGroup(264720862);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv35 = $composer3.changedInstance(viewModel2) | $composer3.changedInstance(context);
                value$iv9 = $composer3.rememberedValue();
                if (!invalid$iv35 || value$iv9 == Composer.Companion.getEmpty()) {
                    value$iv9 = new ChatScreenKt$ChatScreen$40$1(viewModel2, snackbarHostState, context, null);
                    $composer3.updateRememberedValue(value$iv9);
                }
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(unit, (Function2) value$iv9, $composer3, 6);
                $composer3.startReplaceGroup(264743996);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                it$iv36 = $composer3.rememberedValue();
                if (it$iv36 == Composer.Companion.getEmpty()) {
                    Object value$iv111 = AppearanceScreenKt.getAppearancePrefs(context);
                    $composer3.updateRememberedValue(value$iv111);
                    it$iv36 = value$iv111;
                }
                appearancePrefs = (SharedPreferences) it$iv36;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(264747196);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                value$iv10 = $composer3.rememberedValue();
                if (value$iv10 == Composer.Companion.getEmpty()) {
                    value$iv10 = SnapshotStateKt.mutableStateOf$default(Integer.valueOf(appearancePrefs.getInt("font_message", 0)), (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer3.updateRememberedValue(value$iv10);
                }
                final MutableState messageFontLevel$delegate = (MutableState) value$iv10;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(264751327);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                it$iv37 = $composer3.rememberedValue();
                if (it$iv37 == Composer.Companion.getEmpty()) {
                    Object value$iv112 = SnapshotStateKt.mutableStateOf$default(Integer.valueOf(appearancePrefs.getInt("font_chat_input", 0)), (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer3.updateRememberedValue(value$iv112);
                    it$iv37 = value$iv112;
                }
                final MutableState chatInputLevel$delegate = (MutableState) it$iv37;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(264755683);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                it$iv38 = $composer3.rememberedValue();
                if (it$iv38 == Composer.Companion.getEmpty()) {
                    Object value$iv113 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(appearancePrefs.getBoolean("tool_preview", true)), (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer3.updateRememberedValue(value$iv113);
                    it$iv38 = value$iv113;
                }
                final MutableState toolPreviewEnabled$delegate = (MutableState) it$iv38;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(264764582);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                it$iv39 = $composer3.rememberedValue();
                if (it$iv39 == Composer.Companion.getEmpty()) {
                    Object value$iv114 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(appearancePrefs.getBoolean("appearance.show_chat_title", true)), (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer3.updateRememberedValue(value$iv114);
                    it$iv39 = value$iv114;
                }
                final MutableState showChatTitlePill$delegate = (MutableState) it$iv39;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(264778149);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                it$iv40 = $composer3.rememberedValue();
                if (it$iv40 == Composer.Companion.getEmpty()) {
                    Object value$iv115 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer3.updateRememberedValue(value$iv115);
                    it$iv40 = value$iv115;
                }
                MutableState editingSession$delegate = (MutableState) it$iv40;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(264782604);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv36 = $composer3.changedInstance(appearancePrefs);
                it$iv41 = $composer3.rememberedValue();
                if (!invalid$iv36 || it$iv41 == Composer.Companion.getEmpty()) {
                    Object value$iv116 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda30
                        public final Object invoke(Object obj) {
                            return ChatScreenKt.ChatScreen$lambda$272$lambda$271(appearancePrefs, messageFontLevel$delegate, chatInputLevel$delegate, toolPreviewEnabled$delegate, showChatTitlePill$delegate, (DisposableEffectScope) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv116);
                    it$iv41 = value$iv116;
                }
                $composer3.endReplaceGroup();
                EffectsKt.DisposableEffect(appearancePrefs, (Function1) it$iv41, $composer3, 0);
                $composer3.startReplaceGroup(264813648);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                if (($dirty & 14) == 4) {
                    invalid$iv37 = true;
                } else {
                    invalid$iv37 = false;
                }
                it$iv42 = $composer3.rememberedValue();
                if (!invalid$iv37 || it$iv42 == Composer.Companion.getEmpty()) {
                    ToolFoldController $this$ChatScreen_u24lambda_u24274_u24lambda_u24273 = new ToolFoldController();
                    $this$ChatScreen_u24lambda_u24274_u24lambda_u24273.setEnabled(appearancePrefs.getBoolean("fold_consecutive_tools", true));
                    $composer3.updateRememberedValue($this$ChatScreen_u24lambda_u24274_u24lambda_u24273);
                    it$iv42 = $this$ChatScreen_u24lambda_u24274_u24lambda_u24273;
                }
                final ToolFoldController toolFold = (ToolFoldController) it$iv42;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(264823441);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv38 = $composer3.changedInstance(toolFold) | $composer3.changedInstance(appearancePrefs);
                it$iv43 = $composer3.rememberedValue();
                if (!invalid$iv38 || it$iv43 == Composer.Companion.getEmpty()) {
                    Object value$iv117 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda31
                        public final Object invoke(Object obj) {
                            return ChatScreenKt.ChatScreen$lambda$278$lambda$277(appearancePrefs, toolFold, (DisposableEffectScope) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv117);
                    it$iv43 = value$iv117;
                }
                $composer3.endReplaceGroup();
                EffectsKt.DisposableEffect(appearancePrefs, toolFold, (Function1) it$iv43, $composer3, 0);
                $composer3.startReplaceGroup(264839210);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv39 = $composer3.changedInstance(toolFold);
                it$iv44 = $composer3.rememberedValue();
                if (!invalid$iv39 || it$iv44 == Composer.Companion.getEmpty()) {
                    Object value$iv118 = (Function2) new ChatScreenKt$ChatScreen$43$1(userScrolledAway$delegate, toolFold, null);
                    $composer3.updateRememberedValue(value$iv118);
                    it$iv44 = value$iv118;
                }
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(toolFold, (Function2) it$iv44, $composer3, 0);
                $composer3.startReplaceGroup(264852564);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                if (($dirty & 14) == 4) {
                    invalid$iv40 = true;
                } else {
                    invalid$iv40 = false;
                }
                it$iv45 = $composer3.rememberedValue();
                if (!invalid$iv40 || it$iv45 == Composer.Companion.getEmpty()) {
                    Resources resources = context.getResources();
                    Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                    Object value$iv119 = new ChatSearchController(coroutineScope, new ResourceChatSearchTextSource(resources), (CoroutineDispatcher) null, 4, (DefaultConstructorMarker) null);
                    $composer3.updateRememberedValue(value$iv119);
                    it$iv45 = value$iv119;
                }
                final ChatSearchController chatSearch = (ChatSearchController) it$iv45;
                $composer3.endReplaceGroup();
                boolean zIsActive = chatSearch.isActive();
                $composer3.startReplaceGroup(264861841);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv41 = $composer3.changed(chatSearch);
                it$iv46 = $composer3.rememberedValue();
                if (!invalid$iv41 || it$iv46 == Composer.Companion.getEmpty()) {
                    Object value$iv120 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda32
                        public final Object invoke() {
                            return ChatScreenKt.ChatScreen$lambda$282$lambda$281(chatSearch);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv120);
                    it$iv46 = value$iv120;
                }
                $composer3.endReplaceGroup();
                BackHandlerKt.BackHandler(zIsActive, (Function0) it$iv46, $composer3, 0, 0);
                $composer3.startReplaceGroup(264870614);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                if (($dirty & 14) == 4) {
                    invalid$iv42 = true;
                } else {
                    invalid$iv42 = false;
                }
                it$iv47 = $composer3.rememberedValue();
                if (!invalid$iv42 || it$iv47 == Composer.Companion.getEmpty()) {
                    Object value$iv121 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer3.updateRememberedValue(value$iv121);
                    it$iv47 = value$iv121;
                }
                retrySheetSnapshot$delegate = (MutableState) it$iv47;
                $composer3.endReplaceGroup();
                listChatScreen$lambda$284 = ChatScreen$lambda$284(retrySheetSnapshot$delegate);
                $composer3.startReplaceGroup(264873593);
                ComposerKt.sourceInformation($composer3, "*2740@158096L16,2741@158191L29,2741@158121L100");
                if (listChatScreen$lambda$284 == null) {
                    State liveRetries$delegate = SnapshotStateKt.collectAsState(viewModel2.getRetryLog(), (CoroutineContext) null, $composer3, 0, 1);
                    listChatScreen$lambda$290$lambda$286 = ChatScreen$lambda$290$lambda$286(liveRetries$delegate);
                    if (listChatScreen$lambda$290$lambda$286.isEmpty()) {
                        listChatScreen$lambda$290$lambda$286 = listChatScreen$lambda$284;
                    }
                    List<RetryRecord> list = listChatScreen$lambda$290$lambda$286;
                    $composer3.startReplaceGroup(-1594287438);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                    invalid$iv43 = $composer3.changed(retrySheetSnapshot$delegate);
                    it$iv48 = $composer3.rememberedValue();
                    if (!invalid$iv43 || it$iv48 == Composer.Companion.getEmpty()) {
                        Object value$iv122 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda34
                            public final Object invoke() {
                                return ChatScreenKt.ChatScreen$lambda$290$lambda$289$lambda$288(retrySheetSnapshot$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv122);
                        it$iv48 = value$iv122;
                    }
                    $composer3.endReplaceGroup();
                    RetryBadgeKt.RetryLogSheet(list, (Function0) it$iv48, $composer3, 0);
                    Unit unit2 = Unit.INSTANCE;
                    Unit unit3 = Unit.INSTANCE;
                }
                $composer3.endReplaceGroup();
                float markdownFontScale = AppearanceScreenKt.fontScaleForLevel(ChatScreen$lambda$255(messageFontLevel$delegate));
                float chatInputFontScale = AppearanceScreenKt.fontScaleForLevel(ChatScreen$lambda$258(chatInputLevel$delegate));
                $composer3.startReplaceGroup(264886432);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                it$iv49 = $composer3.rememberedValue();
                if (it$iv49 == Composer.Companion.getEmpty()) {
                    Object value$iv123 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer3.updateRememberedValue(value$iv123);
                    it$iv49 = value$iv123;
                }
                final MutableState previewUrl$delegate = (MutableState) it$iv49;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(264898160);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                it$iv50 = $composer3.rememberedValue();
                if (it$iv50 == Composer.Companion.getEmpty()) {
                    Object value$iv124 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer3.updateRememberedValue(value$iv124);
                    it$iv50 = value$iv124;
                }
                final MutableState htmlPreviewHolder$delegate = (MutableState) it$iv50;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(264902165);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                value$iv11 = $composer3.rememberedValue();
                if (value$iv11 == Composer.Companion.getEmpty()) {
                    value$iv11 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer3.updateRememberedValue(value$iv11);
                }
                final MutableState htmlPreviewFallbackTitle$delegate = (MutableState) value$iv11;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(264904248);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                value$iv12 = $composer3.rememberedValue();
                if (value$iv12 == Composer.Companion.getEmpty()) {
                    value$iv12 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer3.updateRememberedValue(value$iv12);
                }
                final MutableState htmlPreviewFullscreen$delegate = (MutableState) value$iv12;
                $composer3.endReplaceGroup();
                final Context appCtx = context.getApplicationContext();
                $composer3.startReplaceGroup(264908574);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv44 = $composer3.changed(appCtx);
                it$iv51 = $composer3.rememberedValue();
                if (!invalid$iv44 || it$iv51 == Composer.Companion.getEmpty()) {
                    Object value$iv125 = new Function2() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda35
                        public final Object invoke(Object obj, Object obj2) {
                            return ChatScreenKt.ChatScreen$lambda$304$lambda$303(appCtx, htmlPreviewHolder$delegate, htmlPreviewFallbackTitle$delegate, htmlPreviewFullscreen$delegate, (File) obj, (String) obj2);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv125);
                    it$iv51 = value$iv125;
                }
                final Function2 openHtmlPreview = (Function2) it$iv51;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(264953093);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                if (($dirty & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                invalid$iv45 = z | $composer3.changedInstance(appCtx);
                it$iv52 = $composer3.rememberedValue();
                if (!invalid$iv45 || it$iv52 == Composer.Companion.getEmpty()) {
                    Object value$iv126 = (Function2) new ChatScreenKt$ChatScreen$46$1(sessionId, appCtx, htmlPreviewHolder$delegate, htmlPreviewFallbackTitle$delegate, htmlPreviewFullscreen$delegate, null);
                    $composer3.updateRememberedValue(value$iv126);
                    it$iv52 = value$iv126;
                }
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(sessionId, (Function2) it$iv52, $composer3, $dirty & 14);
                $composer3.startReplaceGroup(264990631);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                value$iv13 = $composer3.rememberedValue();
                if (value$iv13 == Composer.Companion.getEmpty()) {
                    value$iv13 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer3.updateRememberedValue(value$iv13);
                }
                final MutableState previewImageGallery$delegate = (MutableState) value$iv13;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(265012422);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                it$iv53 = $composer3.rememberedValue();
                if (it$iv53 == Composer.Companion.getEmpty()) {
                    Object value$iv127 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer3.updateRememberedValue(value$iv127);
                    it$iv53 = value$iv127;
                }
                final MutableState previewVideoFile$delegate = (MutableState) it$iv53;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(265018729);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                it$iv54 = $composer3.rememberedValue();
                if (it$iv54 == Composer.Companion.getEmpty()) {
                    Object value$iv128 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer3.updateRememberedValue(value$iv128);
                    it$iv54 = value$iv128;
                }
                MutableState webAppSheetTarget$delegate = (MutableState) it$iv54;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(265024435);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv46 = $composer3.changed(viewModel2);
                it$iv55 = $composer3.rememberedValue();
                if (!invalid$iv46 || it$iv55 == Composer.Companion.getEmpty()) {
                    final Function1<? super FileItem, Unit> function27 = function24;
                    final Function1<? super String, Unit> function28 = function23;
                    Object value$iv129 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda37
                        public final Object invoke(Object obj) {
                            return ChatScreenKt.ChatScreen$lambda$316$lambda$315(viewModel2, context, openHtmlPreview, function27, function28, previewImageGallery$delegate, previewVideoFile$delegate, previewUrl$delegate, (String) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv129);
                    it$iv55 = value$iv129;
                }
                final Function1 urlClickHandler = (Function1) it$iv55;
                $composer3.endReplaceGroup();
                pendingMinisOpenUrl$delegate = SnapshotStateKt.collectAsState(MinisOpenUrlBroker.INSTANCE.getPendingUrl(), (CoroutineContext) null, $composer3, 0, 1);
                State minisOpenTerminalVisible$delegate = SnapshotStateKt.collectAsState(MinisOpenUrlBroker.INSTANCE.getTerminalVisible(), (CoroutineContext) null, $composer3, 0, 1);
                Uri uriChatScreen$lambda$317 = ChatScreen$lambda$317(pendingMinisOpenUrl$delegate);
                Boolean boolValueOf6 = Boolean.valueOf(ChatScreen$lambda$318(minisOpenTerminalVisible$delegate));
                $composer3.startReplaceGroup(265149945);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv47 = $composer3.changed(pendingMinisOpenUrl$delegate) | $composer3.changed(minisOpenTerminalVisible$delegate) | $composer3.changed(urlClickHandler);
                Object it$iv114 = $composer3.rememberedValue();
                if (!invalid$iv47 || it$iv114 == Composer.Companion.getEmpty()) {
                    value$iv14 = new ChatScreenKt$ChatScreen$47$1(urlClickHandler, pendingMinisOpenUrl$delegate, minisOpenTerminalVisible$delegate, null);
                    $composer3.updateRememberedValue(value$iv14);
                } else {
                    value$iv14 = it$iv114;
                }
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(uriChatScreen$lambda$317, boolValueOf6, (Function2) value$iv14, $composer3, 0);
                List<ChatMessage> listChatScreen$lambda$28 = ChatScreen$lambda$28(messages$delegate);
                $composer3.startReplaceGroup(265193698);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                boolean zChanged = $composer3.changed(listChatScreen$lambda$28);
                if (($dirty & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv48 = zChanged | z2;
                it$iv56 = $composer3.rememberedValue();
                if (invalid$iv48) {
                    pendingMinisOpenUrl$delegate2 = pendingMinisOpenUrl$delegate;
                } else {
                    pendingMinisOpenUrl$delegate2 = pendingMinisOpenUrl$delegate;
                    if (it$iv56 == Composer.Companion.getEmpty()) {
                    }
                    Function2 markdownImageTapHandler = (Function2) it$iv56;
                    $composer3.endReplaceGroup();
                    ProvidedValue[] providedValueArr = new ProvidedValue[8];
                    providedValueArr[0] = ChatMiscViewsKt.getLocalBrowserTabPool().provides(viewModel2.getBrowserTabPool());
                    providedValueArr[1] = StreamingMarkdownTextKt.getLocalMarkdownFontScale().provides(Float.valueOf(markdownFontScale));
                    providedValueArr[2] = ChatMiscViewsKt.getLocalToolPreviewEnabled().provides(Boolean.valueOf(ChatScreen$lambda$261(toolPreviewEnabled$delegate)));
                    providedValueArr[3] = StreamingMarkdownTextKt.getLocalMarkdownUrlClickHandler().provides(urlClickHandler);
                    providedValueArr[4] = StreamingMarkdownTextKt.getLocalMarkdownImageTapHandler().provides(markdownImageTapHandler);
                    ProvidableCompositionLocal<Function1<String, Unit>> localMarkdownBlankTapHandler = StreamingMarkdownTextKt.getLocalMarkdownBlankTapHandler();
                    $composer3.startReplaceGroup(265299567);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                    invalid$iv49 = $composer3.changed(viewModel2);
                    it$iv57 = $composer3.rememberedValue();
                    if (!invalid$iv49 || it$iv57 == Composer.Companion.getEmpty()) {
                        Object value$iv130 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda39
                            public final Object invoke(Object obj) {
                                return ChatScreenKt.ChatScreen$lambda$330$lambda$329(viewModel2, (String) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv130);
                        it$iv57 = value$iv130;
                    }
                    $composer3.endReplaceGroup();
                    providedValueArr[5] = localMarkdownBlankTapHandler.provides((Function1) it$iv57);
                    ProvidableCompositionLocal<UsageTapBandRegistry> localUsageTapBandRegistry = UsageTapBandKt.getLocalUsageTapBandRegistry();
                    $composer3.startReplaceGroup(265311364);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                    invalid$iv50 = $composer3.changed(viewModel2);
                    it$iv58 = $composer3.rememberedValue();
                    if (!invalid$iv50 || it$iv58 == Composer.Companion.getEmpty()) {
                        Object value$iv131 = new UsageTapBandRegistry();
                        $composer3.updateRememberedValue(value$iv131);
                        it$iv58 = value$iv131;
                    }
                    $composer3.endReplaceGroup();
                    providedValueArr[6] = localUsageTapBandRegistry.provides((UsageTapBandRegistry) it$iv58);
                    providedValueArr[7] = StreamingMarkdownTextKt.getLocalMarkdownSessionId().provides(sessionId);
                    omegaHooks2 = omegaHooks4;
                    AnonymousClass50 anonymousClass50 = new AnonymousClass50(viewModel2, memoryRepository2, skillRepository2, sessionId, mcpRepository2, providerRepository, availableGroups$delegate, reopenModelPickerOnResume, function25, function26, omegaHooks4, selectedGroupName$delegate, modelName$delegate, showModelPicker$delegate, coroutineScope, modelPickerInteraction, showChatTitlePill$delegate, sessionTitle$delegate, editingSession$delegate, selectedGroupId$delegate, providerName$delegate, showThinkingLevelSheet$delegate, isTwoPane2, function15, function0, function16, sidebarCollapsed2, showChatMenu$delegate, isStreaming$delegate, function17, openSharePicker, chatSearch, function18, function22, showNewChatStopDialog$delegate, messages$delegate, showClearChatDialog$delegate, showSkillsSheet$delegate, showMcpsSheet$delegate, showTokenUsageSheet$delegate, showEnhancedCacheDialog$delegate, showSpeedMenu$delegate, snackbarHostState, context, keyboardController, focusManager, chatRepository, inputText$delegate, function21, isUserDragging$delegate, isNearBottom, tracedScrollToItem, voiceScreenItems, toolFold, toggleAnchor, listState, flatRowIndexByKey, contentOverflows, function19, function20, scrollToPreviousUserTurn, toolPreviewEnabled$delegate, userScrolledAway$delegate, lastUserAppendMs$delegate, lastInterruptMs$delegate, inputFocusRequester, childScrollWatch, readingAnchor, compactProgress$delegate, canResume$delegate, error$delegate, function24, retrySheetSnapshot$delegate, revealedUsageIds$delegate, hasOlderMessages$delegate, deleteFromHereTargetId$delegate, compactAboveTargetId$delegate, lastJumpedUserId$delegate, swipeThresholdPx, swipeHaptics, performSendOrEnqueue, 0.8f, swipeHapticOffsetPx, swipeArrowHalfPx, inputFieldValue$delegate, attachments$delegate, sendSwipeProgress$delegate, sendSwipeLocation$delegate, inputFocused$delegate, contextUsage$delegate, pastedTexts$delegate, showMoveSheet$delegate, previewImageGallery$delegate, webAppSheetTarget$delegate, ensureMicPermissionFlow, contextUsageHint$delegate, chatInputFontScale, deferSendUntilVoiceFinished, releaseComposerAfterSend, noteSendForInputModePref, lastSendTimeMs$delegate, showAttachMenu$delegate, launchCamera, cameraPermissionLauncher, mediaPickerLauncher, filePickerLauncher, voiceUsedSinceClear$delegate, shareRequest$delegate, showBrowserSheet$delegate, showMemorySheet$delegate, memoryToolRecords$delegate, previewUrl$delegate, htmlPreviewHolder$delegate, htmlPreviewFallbackTitle$delegate, htmlPreviewFullscreen$delegate, previewVideoFile$delegate);
                    $composer2 = $composer3;
                    CompositionLocalKt.CompositionLocalProvider(providedValueArr, ComposableLambdaKt.rememberComposableLambda(1642597731, true, anonymousClass50, $composer2, 54), $composer2, ProvidedValue.$stable | 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                Object value$iv132 = new Function2() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda38
                    public final Object invoke(Object obj, Object obj2) {
                        return ChatScreenKt.ChatScreen$lambda$328$lambda$327(urlClickHandler, messages$delegate, context, sessionId, previewImageGallery$delegate, (String) obj, (String) obj2);
                    }
                };
                $composer3.updateRememberedValue(value$iv132);
                it$iv56 = value$iv132;
                Function2 markdownImageTapHandler2 = (Function2) it$iv56;
                $composer3.endReplaceGroup();
                ProvidedValue[] providedValueArr2 = new ProvidedValue[8];
                providedValueArr2[0] = ChatMiscViewsKt.getLocalBrowserTabPool().provides(viewModel2.getBrowserTabPool());
                providedValueArr2[1] = StreamingMarkdownTextKt.getLocalMarkdownFontScale().provides(Float.valueOf(markdownFontScale));
                providedValueArr2[2] = ChatMiscViewsKt.getLocalToolPreviewEnabled().provides(Boolean.valueOf(ChatScreen$lambda$261(toolPreviewEnabled$delegate)));
                providedValueArr2[3] = StreamingMarkdownTextKt.getLocalMarkdownUrlClickHandler().provides(urlClickHandler);
                providedValueArr2[4] = StreamingMarkdownTextKt.getLocalMarkdownImageTapHandler().provides(markdownImageTapHandler2);
                ProvidableCompositionLocal<Function1<String, Unit>> localMarkdownBlankTapHandler2 = StreamingMarkdownTextKt.getLocalMarkdownBlankTapHandler();
                $composer3.startReplaceGroup(265299567);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv49 = $composer3.changed(viewModel2);
                it$iv57 = $composer3.rememberedValue();
                if (!invalid$iv49) {
                }
                Object value$iv133 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda39
                    public final Object invoke(Object obj) {
                        return ChatScreenKt.ChatScreen$lambda$330$lambda$329(viewModel2, (String) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv133);
                it$iv57 = value$iv133;
                $composer3.endReplaceGroup();
                providedValueArr2[5] = localMarkdownBlankTapHandler2.provides((Function1) it$iv57);
                ProvidableCompositionLocal<UsageTapBandRegistry> localUsageTapBandRegistry2 = UsageTapBandKt.getLocalUsageTapBandRegistry();
                $composer3.startReplaceGroup(265311364);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv50 = $composer3.changed(viewModel2);
                it$iv58 = $composer3.rememberedValue();
                if (!invalid$iv50) {
                }
                Object value$iv134 = new UsageTapBandRegistry();
                $composer3.updateRememberedValue(value$iv134);
                it$iv58 = value$iv134;
                $composer3.endReplaceGroup();
                providedValueArr2[6] = localUsageTapBandRegistry2.provides((UsageTapBandRegistry) it$iv58);
                providedValueArr2[7] = StreamingMarkdownTextKt.getLocalMarkdownSessionId().provides(sessionId);
                omegaHooks2 = omegaHooks4;
                AnonymousClass50 anonymousClass51 = new AnonymousClass50(viewModel2, memoryRepository2, skillRepository2, sessionId, mcpRepository2, providerRepository, availableGroups$delegate, reopenModelPickerOnResume, function25, function26, omegaHooks4, selectedGroupName$delegate, modelName$delegate, showModelPicker$delegate, coroutineScope, modelPickerInteraction, showChatTitlePill$delegate, sessionTitle$delegate, editingSession$delegate, selectedGroupId$delegate, providerName$delegate, showThinkingLevelSheet$delegate, isTwoPane2, function15, function0, function16, sidebarCollapsed2, showChatMenu$delegate, isStreaming$delegate, function17, openSharePicker, chatSearch, function18, function22, showNewChatStopDialog$delegate, messages$delegate, showClearChatDialog$delegate, showSkillsSheet$delegate, showMcpsSheet$delegate, showTokenUsageSheet$delegate, showEnhancedCacheDialog$delegate, showSpeedMenu$delegate, snackbarHostState, context, keyboardController, focusManager, chatRepository, inputText$delegate, function21, isUserDragging$delegate, isNearBottom, tracedScrollToItem, voiceScreenItems, toolFold, toggleAnchor, listState, flatRowIndexByKey, contentOverflows, function19, function20, scrollToPreviousUserTurn, toolPreviewEnabled$delegate, userScrolledAway$delegate, lastUserAppendMs$delegate, lastInterruptMs$delegate, inputFocusRequester, childScrollWatch, readingAnchor, compactProgress$delegate, canResume$delegate, error$delegate, function24, retrySheetSnapshot$delegate, revealedUsageIds$delegate, hasOlderMessages$delegate, deleteFromHereTargetId$delegate, compactAboveTargetId$delegate, lastJumpedUserId$delegate, swipeThresholdPx, swipeHaptics, performSendOrEnqueue, 0.8f, swipeHapticOffsetPx, swipeArrowHalfPx, inputFieldValue$delegate, attachments$delegate, sendSwipeProgress$delegate, sendSwipeLocation$delegate, inputFocused$delegate, contextUsage$delegate, pastedTexts$delegate, showMoveSheet$delegate, previewImageGallery$delegate, webAppSheetTarget$delegate, ensureMicPermissionFlow, contextUsageHint$delegate, chatInputFontScale, deferSendUntilVoiceFinished, releaseComposerAfterSend, noteSendForInputModePref, lastSendTimeMs$delegate, showAttachMenu$delegate, launchCamera, cameraPermissionLauncher, mediaPickerLauncher, filePickerLauncher, voiceUsedSinceClear$delegate, shareRequest$delegate, showBrowserSheet$delegate, showMemorySheet$delegate, memoryToolRecords$delegate, previewUrl$delegate, htmlPreviewHolder$delegate, htmlPreviewFallbackTitle$delegate, htmlPreviewFullscreen$delegate, previewVideoFile$delegate);
                $composer2 = $composer3;
                CompositionLocalKt.CompositionLocalProvider(providedValueArr2, ComposableLambdaKt.rememberComposableLambda(1642597731, true, anonymousClass51, $composer2, 54), $composer2, ProvidedValue.$stable | 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            value$iv75 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda15
                public final Object invoke(Object obj) {
                    return ChatScreenKt.ChatScreen$lambda$179$lambda$178(launchCamera, ((Boolean) obj).booleanValue());
                }
            };
            $composer3.updateRememberedValue(value$iv75);
            $composer3.endReplaceGroup();
            ManagedActivityResultLauncher cameraPermissionLauncher2 = ActivityResultRegistryKt.rememberLauncherForActivityResult(requestPermission, (Function1) value$iv75, $composer3, 0);
            $composer3.startReplaceGroup(261929452);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv = $composer3.changedInstance(context) | $composer3.changed(launchCamera) | $composer3.changedInstance(cameraPermissionLauncher2);
            it$iv = $composer3.rememberedValue();
            if (!invalid$iv) {
            }
            Object value$iv710 = (Function2) new ChatScreenKt$ChatScreen$22$1(context, launchCamera, cameraPermissionLauncher2, null);
            $composer3.updateRememberedValue(value$iv710);
            it$iv = value$iv710;
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(sessionId, (Function2) it$iv, $composer3, $dirty & 14);
            ActivityResultContract openMultipleDocuments2 = new ActivityResultContracts.OpenMultipleDocuments();
            $composer3.startReplaceGroup(261969588);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv2 = $composer3.changedInstance(context) | $composer3.changedInstance(viewModel2);
            it$iv2 = $composer3.rememberedValue();
            if (!invalid$iv2) {
            }
            Object value$iv711 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda16
                public final Object invoke(Object obj) {
                    return ChatScreenKt.ChatScreen$lambda$182$lambda$181(context, viewModel2, (List) obj);
                }
            };
            $composer3.updateRememberedValue(value$iv711);
            it$iv2 = value$iv711;
            $composer3.endReplaceGroup();
            ManagedActivityResultLauncher filePickerLauncher2 = ActivityResultRegistryKt.rememberLauncherForActivityResult(openMultipleDocuments2, (Function1) it$iv2, $composer3, 0);
            $composer3.startReplaceGroup(262013358);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv712 = SnapshotStateKt.mutableStateOf$default(new String[0], (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv712);
                it$iv3 = value$iv712;
            }
            final MutableState currentPermissionsRef2 = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            ActivityResultContract requestMultiplePermissions2 = new ActivityResultContracts.RequestMultiplePermissions();
            $composer3.startReplaceGroup(262020195);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv3 = $composer3.changedInstance(context);
            it$iv4 = $composer3.rememberedValue();
            if (!invalid$iv3) {
            }
            Object value$iv713 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda17
                public final Object invoke(Object obj) {
                    return ChatScreenKt.ChatScreen$lambda$186$lambda$185(currentPermissionsRef2, context, (Map) obj);
                }
            };
            $composer3.updateRememberedValue(value$iv713);
            it$iv4 = value$iv713;
            $composer3.endReplaceGroup();
            ActivityResultRegistryKt.rememberLauncherForActivityResult(requestMultiplePermissions2, (Function1) it$iv4, $composer3, 0);
            final String tagScroll3 = "ChatScrollFollow";
            $composer3.startReplaceGroup(262055385);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv4 = $composer3.changed(listState);
            it$iv5 = $composer3.rememberedValue();
            if (!invalid$iv4) {
            }
            Object value$iv810 = (Function4) new ChatScreenKt$ChatScreen$tracedScrollToItem$1$1(listState, null);
            $composer3.updateRememberedValue(value$iv810);
            it$iv5 = value$iv810;
            final Function4 tracedScrollToItem2 = (Function4) it$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(262085951);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv5 = $composer3.changed(listState);
            it$iv6 = $composer3.rememberedValue();
            if (!invalid$iv5) {
            }
            Object value$iv811 = (Function3) new ChatScreenKt$ChatScreen$tracedScrollBy$1$1(listState, null);
            $composer3.updateRememberedValue(value$iv811);
            it$iv6 = value$iv811;
            Function3 tracedScrollBy2 = (Function3) it$iv6;
            $composer3.endReplaceGroup();
            CompositionLocal this_$iv12 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume12 = $composer3.consume(this_$iv12);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Density $this$ChatScreen_u24lambda_u241810 = (Density) objConsume12;
            final float nearBottomThresholdPx2 = $this$ChatScreen_u24lambda_u241810.toPx-0680j_4(Dp.constructor-impl(32));
            $composer3.startReplaceGroup(262203044);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv6 = $composer3.changed(listState) | $composer3.changed(nearBottomThresholdPx2);
            it$iv7 = $composer3.rememberedValue();
            if (!invalid$iv6) {
            }
            Object value$iv812 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda18
                public final Object invoke() {
                    return Boolean.valueOf(ChatScreenKt.ChatScreen$lambda$193$lambda$192(listState, nearBottomThresholdPx2, tagScroll3));
                }
            });
            $composer3.updateRememberedValue(value$iv812);
            it$iv7 = value$iv812;
            final State<Boolean> isNearBottom2 = (State) it$iv7;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(262326661);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv7 = $composer3.changed(listState);
            it$iv8 = $composer3.rememberedValue();
            if (!invalid$iv7) {
            }
            Object value$iv813 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda19
                public final Object invoke() {
                    return Boolean.valueOf(ChatScreenKt.ChatScreen$lambda$196$lambda$195(listState, tagScroll3));
                }
            });
            $composer3.updateRememberedValue(value$iv813);
            it$iv8 = value$iv813;
            State contentOverflows2 = (State) it$iv8;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(262412075);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv8 = $composer3.changed(listState);
            it$iv9 = $composer3.rememberedValue();
            if (!invalid$iv8) {
            }
            Object value$iv814 = SnapshotStateKt.mutableStateMapOf();
            $composer3.updateRememberedValue(value$iv814);
            it$iv9 = value$iv814;
            final SnapshotStateMap itemSizeByIndex2 = (SnapshotStateMap) it$iv9;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(262415032);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv9 = $composer3.changed(listState) | $composer3.changed(itemSizeByIndex2);
            it$iv10 = $composer3.rememberedValue();
            if (!invalid$iv9) {
            }
            Object value$iv815 = (Function2) new ChatScreenKt$ChatScreen$23$1(listState, itemSizeByIndex2, null);
            $composer3.updateRememberedValue(value$iv815);
            it$iv10 = value$iv815;
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(listState, (Function2) it$iv10, $composer3, 0);
            $composer3.startReplaceGroup(262454677);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv10 = $composer3.changed(listState) | $composer3.changed(itemSizeByIndex2);
            it$iv11 = $composer3.rememberedValue();
            if (!invalid$iv10) {
            }
            Object value$iv816 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda20
                public final Object invoke() {
                    return Integer.valueOf(ChatScreenKt.ChatScreen$lambda$200$lambda$199(itemSizeByIndex2));
                }
            });
            $composer3.updateRememberedValue(value$iv816);
            it$iv11 = value$iv816;
            State avgItemSize2 = (State) it$iv11;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(262489176);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            value$iv2 = $composer3.rememberedValue();
            if (value$iv2 == Composer.Companion.getEmpty()) {
                value$iv2 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv2);
            }
            userScrolledAway$delegate = (MutableState) value$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(262496436);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv11 = $composer3.changed(listState);
            it$iv12 = $composer3.rememberedValue();
            if (!invalid$iv11) {
            }
            Object value$iv817 = new ReadingAnchor(listState, toggleAnchor);
            $composer3.updateRememberedValue(value$iv817);
            it$iv12 = value$iv817;
            ReadingAnchor readingAnchor2 = (ReadingAnchor) it$iv12;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(262499402);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            value$iv3 = $composer3.rememberedValue();
            if (value$iv3 == Composer.Companion.getEmpty()) {
                value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda21
                    public final Object invoke() {
                        return Boolean.valueOf(ChatScreenKt.ChatScreen$lambda$202(userScrolledAway$delegate));
                    }
                };
                $composer3.updateRememberedValue(value$iv3);
            }
            $composer3.endReplaceGroup();
            readingAnchor2.setReaderAway((Function0) value$iv3);
            readingAnchor2.setScope(toggleAnchorScope);
            $composer3.startReplaceGroup(262519723);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            if (($dirty & 14) == 4) {
                invalid$iv12 = true;
            } else {
                invalid$iv12 = false;
            }
            it$iv13 = $composer3.rememberedValue();
            if (!invalid$iv12) {
            }
            Object value$iv818 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
            $composer3.updateRememberedValue(value$iv818);
            it$iv13 = value$iv818;
            MutableState lastJumpedUserId$delegate2 = (MutableState) it$iv13;
            $composer3.endReplaceGroup();
            Integer numValueOf5 = Integer.valueOf(ChatScreen$lambda$28(messages$delegate).size());
            $composer3.startReplaceGroup(262532241);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv13 = $composer3.changed(lastJumpedUserId$delegate2);
            Object it$iv115 = $composer3.rememberedValue();
            if (invalid$iv13) {
            }
            value$iv4 = new ChatScreenKt$ChatScreen$25$1(lastJumpedUserId$delegate2, null);
            $composer3.updateRememberedValue(value$iv4);
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(numValueOf5, (Function2) value$iv4, $composer3, 0);
            $composer3.startReplaceGroup(262591866);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            if (($dirty & 14) == 4) {
                invalid$iv14 = true;
            } else {
                invalid$iv14 = false;
            }
            it$iv14 = $composer3.rememberedValue();
            if (!invalid$iv14) {
            }
            Object value$iv819 = SnapshotStateKt.mutableStateOf$default(MapsKt.emptyMap(), (SnapshotMutationPolicy) null, 2, (Object) null);
            $composer3.updateRememberedValue(value$iv819);
            it$iv14 = value$iv819;
            MutableState flatRowIndexByKey2 = (MutableState) it$iv14;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(262614988);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv15 = $composer3.changed(listState) | $composer3.changed(messages$delegate) | $composer3.changedInstance(tracedScrollToItem2) | $composer3.changed(lastJumpedUserId$delegate2) | $composer3.changed(flatRowIndexByKey2);
            it$iv15 = $composer3.rememberedValue();
            if (!invalid$iv15) {
            }
            Object value$iv910 = (Function1) new ChatScreenKt$ChatScreen$scrollToPreviousUserTurn$1$1(listState, tracedScrollToItem2, flatRowIndexByKey2, messages$delegate, lastJumpedUserId$delegate2, null);
            $composer3.updateRememberedValue(value$iv910);
            it$iv15 = value$iv910;
            Function1 scrollToPreviousUserTurn2 = (Function1) it$iv15;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(263193894);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv16 = $composer3.changed(isNearBottom2) | $composer3.changed(messages$delegate) | $composer3.changed(contentOverflows2) | $composer3.changed(lastJumpedUserId$delegate2) | $composer3.changed(listState);
            it$iv16 = $composer3.rememberedValue();
            if (!invalid$iv16) {
            }
            Object value$iv911 = (Function2) new ChatScreenKt$ChatScreen$26$1(isNearBottom2, contentOverflows2, listState, messages$delegate, userScrolledAway$delegate, lastJumpedUserId$delegate2, null);
            $composer3.updateRememberedValue(value$iv911);
            it$iv16 = value$iv911;
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(listState, (Function2) it$iv16, $composer3, 0);
            final boolean hasHardwareKeyboard2 = HardwareKeyboardKt.rememberHasHardwareKeyboard($composer3, 0);
            $composer3.startReplaceGroup(263282616);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv17 = $composer3.changed(hasHardwareKeyboard2) | $composer3.changed(keyboardController) | $composer3.changedInstance(focusManager);
            it$iv17 = $composer3.rememberedValue();
            if (!invalid$iv17) {
            }
            Object value$iv912 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda23
                public final Object invoke() {
                    return ChatScreenKt.ChatScreen$lambda$215$lambda$214(hasHardwareKeyboard2, keyboardController, focusManager);
                }
            };
            $composer3.updateRememberedValue(value$iv912);
            it$iv17 = value$iv912;
            final Function0 releaseComposerAfterSend2 = (Function0) it$iv17;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(263290167);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv18 = $composer3.changedInstance(viewModel2) | $composer3.changed(releaseComposerAfterSend2) | $composer3.changed(noteSendForInputModePref) | $composer3.changedInstance(coroutineScope) | $composer3.changedInstance(tracedScrollToItem2);
            it$iv18 = $composer3.rememberedValue();
            if (!invalid$iv18) {
            }
            Object value$iv913 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda25
                public final Object invoke(Object obj) {
                    return ChatScreenKt.ChatScreen$lambda$217$lambda$216(viewModel2, releaseComposerAfterSend2, noteSendForInputModePref, coroutineScope, lastSendTimeMs$delegate, userScrolledAway$delegate, tracedScrollToItem2, (String) obj);
                }
            };
            $composer3.updateRememberedValue(value$iv913);
            it$iv18 = value$iv913;
            final Function1 performSendOrEnqueueNow2 = (Function1) it$iv18;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(263351016);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv19 = $composer3.changedInstance(viewModel2) | $composer3.changed(performSendOrEnqueueNow2);
            it$iv19 = $composer3.rememberedValue();
            if (!invalid$iv19) {
            }
            Object value$iv914 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda26
                public final Object invoke() {
                    return ChatScreenKt.ChatScreen$lambda$219$lambda$218(viewModel2, performSendOrEnqueueNow2);
                }
            };
            $composer3.updateRememberedValue(value$iv914);
            it$iv19 = value$iv914;
            final Function0 submitAfterVoice2 = (Function0) it$iv19;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(263384615);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv20 = $composer3.changedInstance(coroutineScope) | $composer3.changedInstance(context) | $composer3.changed(submitAfterVoice2);
            it$iv20 = $composer3.rememberedValue();
            if (!invalid$iv20) {
            }
            Object value$iv915 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda27
                public final Object invoke() {
                    return Boolean.valueOf(ChatScreenKt.ChatScreen$lambda$222$lambda$221(coroutineScope, context, submitAfterVoice2));
                }
            };
            $composer3.updateRememberedValue(value$iv915);
            it$iv20 = value$iv915;
            final Function0 deferSendUntilVoiceFinished2 = (Function0) it$iv20;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(263391083);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv21 = $composer3.changed(deferSendUntilVoiceFinished2) | $composer3.changed(performSendOrEnqueueNow2);
            it$iv21 = $composer3.rememberedValue();
            if (!invalid$iv21) {
            }
            Object value$iv916 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda28
                public final Object invoke(Object obj) {
                    return ChatScreenKt.ChatScreen$lambda$224$lambda$223(deferSendUntilVoiceFinished2, performSendOrEnqueueNow2, (String) obj);
                }
            };
            $composer3.updateRememberedValue(value$iv916);
            it$iv21 = value$iv916;
            Function1 performSendOrEnqueue2 = (Function1) it$iv21;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(263417973);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            value$iv5 = $composer3.rememberedValue();
            if (value$iv5 == Composer.Companion.getEmpty()) {
                value$iv5 = SnapshotStateKt.mutableStateOf$default(0L, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv5);
            }
            final MutableState<Long> lastInterruptMs$delegate2 = (MutableState) value$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(263442168);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            it$iv22 = $composer3.rememberedValue();
            if (it$iv22 == Composer.Companion.getEmpty()) {
                Object value$iv917 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv917);
                it$iv22 = value$iv917;
            }
            isUserDragging$delegate = (MutableState) it$iv22;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(263444348);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            value$iv6 = $composer3.rememberedValue();
            if (value$iv6 == Composer.Companion.getEmpty()) {
                value$iv6 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda29
                    public final Object invoke() {
                        return Boolean.valueOf(ChatScreenKt.ChatScreen$lambda$232$lambda$231(userScrolledAway$delegate, isUserDragging$delegate));
                    }
                };
                $composer3.updateRememberedValue(value$iv6);
            }
            $composer3.endReplaceGroup();
            readingAnchor2.setKeepOnResize((Function0) value$iv6);
            $composer3.startReplaceGroup(263447941);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv22 = $composer3.changed(listState) | $composer3.changed(lastJumpedUserId$delegate2) | $composer3.changed(isNearBottom2);
            it$iv23 = $composer3.rememberedValue();
            if (!invalid$iv22) {
            }
            Object value$iv918 = (Function2) new ChatScreenKt$ChatScreen$28$1(listState, isNearBottom2, isUserDragging$delegate, lastJumpedUserId$delegate2, lastInterruptMs$delegate2, userScrolledAway$delegate, null);
            $composer3.updateRememberedValue(value$iv918);
            it$iv23 = value$iv918;
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(listState, (Function2) it$iv23, $composer3, 0);
            $composer3.startReplaceGroup(263512600);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            value$iv7 = $composer3.rememberedValue();
            if (value$iv7 == Composer.Companion.getEmpty()) {
                value$iv7 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv7);
            }
            final MutableState<Boolean> childScrollGestureOpen$delegate2 = (MutableState) value$iv7;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(263514645);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            it$iv24 = $composer3.rememberedValue();
            if (it$iv24 == Composer.Companion.getEmpty()) {
                Object value$iv919 = SnapshotStateKt.mutableStateOf$default(0L, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv919);
                it$iv24 = value$iv919;
            }
            final MutableState<Long> lastChildScrollMs$delegate2 = (MutableState) it$iv24;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(263518019);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv23 = $composer3.changed(listState);
            it$iv25 = $composer3.rememberedValue();
            if (!invalid$iv23) {
            }
            Object value$iv1010 = new NestedScrollConnection() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$childScrollWatch$1$1
                /* JADX INFO: renamed from: onPreScroll-OzD1aCk, reason: not valid java name */
                public long m282onPreScrollOzD1aCk(long available, int source) {
                    int bits$iv$iv$iv = (int) (4294967295L & available);
                    if (ChatNestedScrollFollow.INSTANCE.isChildUserScroll(NestedScrollSource.equals-impl0(source, NestedScrollSource.Companion.getUserInput-WNlRxjI()), Float.intBitsToFloat(bits$iv$iv$iv), ChatScreenKt.ChatScreen$lambda$229(isUserDragging$delegate))) {
                        ChatScreenKt.ChatScreen$lambda$236(childScrollGestureOpen$delegate2, true);
                        ChatScreenKt.ChatScreen$lambda$239(lastChildScrollMs$delegate2, System.currentTimeMillis());
                    }
                    return Offset.Companion.getZero-F1C5BW0();
                }

                /* JADX INFO: renamed from: onPostFling-RZ2iAVY, reason: not valid java name */
                public Object m281onPostFlingRZ2iAVY(long consumed, long available, Continuation<? super Velocity> continuation) {
                    if (ChatScreenKt.ChatScreen$lambda$235(childScrollGestureOpen$delegate2)) {
                        ChatScreenKt.ChatScreen$lambda$236(childScrollGestureOpen$delegate2, false);
                        ChatScreenKt.ChatScreen$lambda$227(lastInterruptMs$delegate2, System.currentTimeMillis());
                        boolean away = ChatNestedScrollFollow.INSTANCE.scrolledAwayAfterGesture(((Boolean) isNearBottom2.getValue()).booleanValue());
                        if (away != ChatScreenKt.ChatScreen$lambda$202(userScrolledAway$delegate)) {
                            ChatScreenKt.ChatScreen$lambda$203(userScrolledAway$delegate, away);
                        }
                        AppLogger.INSTANCE.debug("ScrollFollow", "child scroll gesture ended scrolledAway=" + away);
                    }
                    return Velocity.box-impl(Velocity.Companion.getZero-9UxMQ8M());
                }
            };
            $composer3.updateRememberedValue(value$iv1010);
            it$iv25 = value$iv1010;
            ChatScreenKt$ChatScreen$childScrollWatch$1$1 childScrollWatch2 = (ChatScreenKt$ChatScreen$childScrollWatch$1$1) it$iv25;
            $composer3.endReplaceGroup();
            Object value2 = isNearBottom2.getValue();
            $composer3.startReplaceGroup(263605666);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv24 = $composer3.changed(isNearBottom2);
            it$iv26 = $composer3.rememberedValue();
            if (!invalid$iv24) {
            }
            Object value$iv1011 = (Function2) new ChatScreenKt$ChatScreen$29$1(isNearBottom2, userScrolledAway$delegate, lastInterruptMs$delegate2, null);
            $composer3.updateRememberedValue(value$iv1011);
            it$iv26 = value$iv1011;
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(value2, (Function2) it$iv26, $composer3, 0);
            WindowInsets ime2 = WindowInsets_androidKt.getIme(WindowInsets.Companion, $composer3, 6);
            CompositionLocal this_$iv13 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume13 = $composer3.consume(this_$iv13);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            int imeBottomPx2 = ime2.getBottom((Density) objConsume13);
            Integer numValueOf6 = Integer.valueOf(imeBottomPx2);
            $composer3.startReplaceGroup(263640266);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv25 = $composer3.changed(isNearBottom2);
            it$iv27 = $composer3.rememberedValue();
            if (!invalid$iv25) {
            }
            Object value$iv1012 = (Function2) new ChatScreenKt$ChatScreen$30$1(isNearBottom2, userScrolledAway$delegate, null);
            $composer3.updateRememberedValue(value$iv1012);
            it$iv27 = value$iv1012;
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(numValueOf6, (Function2) it$iv27, $composer3, 0);
            $composer3.startReplaceGroup(263659144);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv26 = $composer3.changedInstance(viewModel2) | $composer3.changedInstance(tracedScrollToItem2);
            it$iv28 = $composer3.rememberedValue();
            if (!invalid$iv26) {
            }
            Object value$iv1013 = (Function2) new ChatScreenKt$ChatScreen$31$1(viewModel2, tracedScrollToItem2, userScrolledAway$delegate, null);
            $composer3.updateRememberedValue(value$iv1013);
            it$iv28 = value$iv1013;
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(listState, viewModel2, (Function2) it$iv28, $composer3, 0);
            Integer numValueOf7 = Integer.valueOf(ChatScreen$lambda$28(messages$delegate).size());
            $composer3.startReplaceGroup(263675873);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv27 = $composer3.changed(messages$delegate) | $composer3.changedInstance(tracedScrollToItem2);
            it$iv29 = $composer3.rememberedValue();
            if (!invalid$iv27) {
            }
            Object value$iv1014 = (Function2) new ChatScreenKt$ChatScreen$32$1(tracedScrollToItem2, messages$delegate, lastUserAppendMs$delegate, userScrolledAway$delegate, null);
            $composer3.updateRememberedValue(value$iv1014);
            it$iv29 = value$iv1014;
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(numValueOf7, (Function2) it$iv29, $composer3, 0);
            Boolean boolValueOf7 = Boolean.valueOf(ChatScreen$lambda$202(userScrolledAway$delegate));
            $composer3.startReplaceGroup(263784718);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv28 = $composer3.changed(messages$delegate) | $composer3.changedInstance(viewModel2) | $composer3.changed(listState) | $composer3.changed(avgItemSize2) | $composer3.changedInstance(tracedScrollToItem2);
            it$iv30 = $composer3.rememberedValue();
            if (!invalid$iv28) {
            }
            Object value$iv1015 = (Function2) new ChatScreenKt$ChatScreen$33$1(viewModel2, messages$delegate, listState, avgItemSize2, tracedScrollToItem2, userScrolledAway$delegate, lastInterruptMs$delegate2, followLastDistPx$delegate, followLastGrowMs$delegate, null);
            $composer3.updateRememberedValue(value$iv1015);
            it$iv30 = value$iv1015;
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(listState, boolValueOf7, (Function2) it$iv30, $composer3, 0);
            boolean streamingNowFlag2 = ChatScreen$lambda$33(isStreaming$delegate);
            Boolean boolValueOf8 = Boolean.valueOf(streamingNowFlag2);
            $composer3.startReplaceGroup(264147476);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv29 = $composer3.changed(streamingNowFlag2) | $composer3.changed(listState) | $composer3.changedInstance(tracedScrollToItem2);
            it$iv31 = $composer3.rememberedValue();
            if (!invalid$iv29) {
            }
            Object value$iv1016 = (Function2) new ChatScreenKt$ChatScreen$34$1(streamingNowFlag2, listState, tracedScrollToItem2, lastStreamEndMs$delegate, userScrolledAway$delegate, lastInterruptMs$delegate2, null);
            $composer3.updateRememberedValue(value$iv1016);
            it$iv31 = value$iv1016;
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf8, (Function2) it$iv31, $composer3, 0);
            $composer3.startReplaceGroup(264232843);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv30 = $composer3.changed(listState) | $composer3.changedInstance(toggleAnchor) | $composer3.changed(isNearBottom2) | $composer3.changedInstance(tracedScrollToItem2) | $composer3.changedInstance(tracedScrollBy2);
            it$iv32 = $composer3.rememberedValue();
            if (!invalid$iv30) {
            }
            Object value$iv1017 = (Function2) new ChatScreenKt$ChatScreen$35$1(listState, toggleAnchor, isNearBottom2, tracedScrollToItem2, tracedScrollBy2, childScrollGestureOpen$delegate2, lastChildScrollMs$delegate2, userScrolledAway$delegate, null);
            $composer3.updateRememberedValue(value$iv1017);
            it$iv32 = value$iv1017;
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(listState, (Function2) it$iv32, $composer3, 0);
            $composer3.startReplaceGroup(264327586);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv31 = $composer3.changed(listState) | $composer3.changed(isNearBottom2) | $composer3.changedInstance(viewModel2) | $composer3.changedInstance(tracedScrollToItem2);
            it$iv33 = $composer3.rememberedValue();
            if (!invalid$iv31) {
            }
            Object value$iv1018 = (Function2) new ChatScreenKt$ChatScreen$36$1(listState, isNearBottom2, viewModel2, tracedScrollToItem2, userScrolledAway$delegate, lastInterruptMs$delegate2, null);
            $composer3.updateRememberedValue(value$iv1018);
            it$iv33 = value$iv1018;
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(listState, (Function2) it$iv33, $composer3, 0);
            $composer3.startReplaceGroup(264582284);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv32 = $composer3.changed(isNearBottom2) | $composer3.changed(listState) | $composer3.changedInstance(viewModel2);
            it$iv34 = $composer3.rememberedValue();
            if (!invalid$iv32) {
            }
            Object value$iv1019 = (Function2) new ChatScreenKt$ChatScreen$37$1(isNearBottom2, listState, viewModel2, lastStreamEndMs$delegate, userScrolledAway$delegate, null);
            $composer3.updateRememberedValue(value$iv1019);
            it$iv34 = value$iv1019;
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(listState, (Function2) it$iv34, $composer3, 0);
            $composer3.startReplaceGroup(264678201);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv33 = $composer3.changed(hasHardwareKeyboard2);
            it$iv35 = $composer3.rememberedValue();
            if (invalid$iv33) {
            }
            inputFocusRequester = inputFocusRequester2;
            tagScroll = "ChatScrollFollow";
            Object value$iv1110 = (Function2) new ChatScreenKt$ChatScreen$38$1(hasHardwareKeyboard2, inputFocusRequester, tagScroll, null);
            $composer3.updateRememberedValue(value$iv1110);
            it$iv35 = value$iv1110;
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(sessionId, (Function2) it$iv35, $composer3, $dirty & 14);
            String strChatScreen$lambda$43 = ChatScreen$lambda$42(error$delegate);
            $composer3.startReplaceGroup(264704910);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv34 = $composer3.changed(error$delegate) | $composer3.changedInstance(viewModel2);
            Object it$iv116 = $composer3.rememberedValue();
            if (invalid$iv34) {
            }
            snackbarHostState = snackbarHostState2;
            value$iv8 = new ChatScreenKt$ChatScreen$39$1(error$delegate, snackbarHostState, viewModel2, null);
            $composer3.updateRememberedValue(value$iv8);
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(strChatScreen$lambda$43, (Function2) value$iv8, $composer3, 0);
            Unit unit4 = Unit.INSTANCE;
            $composer3.startReplaceGroup(264720862);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv35 = $composer3.changedInstance(viewModel2) | $composer3.changedInstance(context);
            value$iv9 = $composer3.rememberedValue();
            if (!invalid$iv35) {
            }
            value$iv9 = new ChatScreenKt$ChatScreen$40$1(viewModel2, snackbarHostState, context, null);
            $composer3.updateRememberedValue(value$iv9);
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit4, (Function2) value$iv9, $composer3, 6);
            $composer3.startReplaceGroup(264743996);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            it$iv36 = $composer3.rememberedValue();
            if (it$iv36 == Composer.Companion.getEmpty()) {
                Object value$iv1111 = AppearanceScreenKt.getAppearancePrefs(context);
                $composer3.updateRememberedValue(value$iv1111);
                it$iv36 = value$iv1111;
            }
            appearancePrefs = (SharedPreferences) it$iv36;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(264747196);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            value$iv10 = $composer3.rememberedValue();
            if (value$iv10 == Composer.Companion.getEmpty()) {
                value$iv10 = SnapshotStateKt.mutableStateOf$default(Integer.valueOf(appearancePrefs.getInt("font_message", 0)), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv10);
            }
            final MutableState messageFontLevel$delegate2 = (MutableState) value$iv10;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(264751327);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            it$iv37 = $composer3.rememberedValue();
            if (it$iv37 == Composer.Companion.getEmpty()) {
                Object value$iv1112 = SnapshotStateKt.mutableStateOf$default(Integer.valueOf(appearancePrefs.getInt("font_chat_input", 0)), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv1112);
                it$iv37 = value$iv1112;
            }
            final MutableState chatInputLevel$delegate2 = (MutableState) it$iv37;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(264755683);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            it$iv38 = $composer3.rememberedValue();
            if (it$iv38 == Composer.Companion.getEmpty()) {
                Object value$iv1113 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(appearancePrefs.getBoolean("tool_preview", true)), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv1113);
                it$iv38 = value$iv1113;
            }
            final MutableState toolPreviewEnabled$delegate2 = (MutableState) it$iv38;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(264764582);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            it$iv39 = $composer3.rememberedValue();
            if (it$iv39 == Composer.Companion.getEmpty()) {
                Object value$iv1114 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(appearancePrefs.getBoolean("appearance.show_chat_title", true)), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv1114);
                it$iv39 = value$iv1114;
            }
            final MutableState showChatTitlePill$delegate2 = (MutableState) it$iv39;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(264778149);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            it$iv40 = $composer3.rememberedValue();
            if (it$iv40 == Composer.Companion.getEmpty()) {
                Object value$iv1115 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv1115);
                it$iv40 = value$iv1115;
            }
            MutableState editingSession$delegate2 = (MutableState) it$iv40;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(264782604);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv36 = $composer3.changedInstance(appearancePrefs);
            it$iv41 = $composer3.rememberedValue();
            if (!invalid$iv36) {
            }
            Object value$iv1116 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda30
                public final Object invoke(Object obj) {
                    return ChatScreenKt.ChatScreen$lambda$272$lambda$271(appearancePrefs, messageFontLevel$delegate2, chatInputLevel$delegate2, toolPreviewEnabled$delegate2, showChatTitlePill$delegate2, (DisposableEffectScope) obj);
                }
            };
            $composer3.updateRememberedValue(value$iv1116);
            it$iv41 = value$iv1116;
            $composer3.endReplaceGroup();
            EffectsKt.DisposableEffect(appearancePrefs, (Function1) it$iv41, $composer3, 0);
            $composer3.startReplaceGroup(264813648);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            if (($dirty & 14) == 4) {
                invalid$iv37 = true;
            } else {
                invalid$iv37 = false;
            }
            it$iv42 = $composer3.rememberedValue();
            if (!invalid$iv37) {
            }
            ToolFoldController $this$ChatScreen_u24lambda_u24274_u24lambda_u24274 = new ToolFoldController();
            $this$ChatScreen_u24lambda_u24274_u24lambda_u24274.setEnabled(appearancePrefs.getBoolean("fold_consecutive_tools", true));
            $composer3.updateRememberedValue($this$ChatScreen_u24lambda_u24274_u24lambda_u24274);
            it$iv42 = $this$ChatScreen_u24lambda_u24274_u24lambda_u24274;
            final ToolFoldController toolFold2 = (ToolFoldController) it$iv42;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(264823441);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv38 = $composer3.changedInstance(toolFold2) | $composer3.changedInstance(appearancePrefs);
            it$iv43 = $composer3.rememberedValue();
            if (!invalid$iv38) {
            }
            Object value$iv1117 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda31
                public final Object invoke(Object obj) {
                    return ChatScreenKt.ChatScreen$lambda$278$lambda$277(appearancePrefs, toolFold2, (DisposableEffectScope) obj);
                }
            };
            $composer3.updateRememberedValue(value$iv1117);
            it$iv43 = value$iv1117;
            $composer3.endReplaceGroup();
            EffectsKt.DisposableEffect(appearancePrefs, toolFold2, (Function1) it$iv43, $composer3, 0);
            $composer3.startReplaceGroup(264839210);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv39 = $composer3.changedInstance(toolFold2);
            it$iv44 = $composer3.rememberedValue();
            if (!invalid$iv39) {
            }
            Object value$iv1118 = (Function2) new ChatScreenKt$ChatScreen$43$1(userScrolledAway$delegate, toolFold2, null);
            $composer3.updateRememberedValue(value$iv1118);
            it$iv44 = value$iv1118;
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(toolFold2, (Function2) it$iv44, $composer3, 0);
            $composer3.startReplaceGroup(264852564);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            if (($dirty & 14) == 4) {
                invalid$iv40 = true;
            } else {
                invalid$iv40 = false;
            }
            it$iv45 = $composer3.rememberedValue();
            if (!invalid$iv40) {
            }
            Resources resources2 = context.getResources();
            Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
            Object value$iv1119 = new ChatSearchController(coroutineScope, new ResourceChatSearchTextSource(resources2), (CoroutineDispatcher) null, 4, (DefaultConstructorMarker) null);
            $composer3.updateRememberedValue(value$iv1119);
            it$iv45 = value$iv1119;
            final ChatSearchController chatSearch2 = (ChatSearchController) it$iv45;
            $composer3.endReplaceGroup();
            boolean zIsActive2 = chatSearch2.isActive();
            $composer3.startReplaceGroup(264861841);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv41 = $composer3.changed(chatSearch2);
            it$iv46 = $composer3.rememberedValue();
            if (!invalid$iv41) {
            }
            Object value$iv1210 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda32
                public final Object invoke() {
                    return ChatScreenKt.ChatScreen$lambda$282$lambda$281(chatSearch2);
                }
            };
            $composer3.updateRememberedValue(value$iv1210);
            it$iv46 = value$iv1210;
            $composer3.endReplaceGroup();
            BackHandlerKt.BackHandler(zIsActive2, (Function0) it$iv46, $composer3, 0, 0);
            $composer3.startReplaceGroup(264870614);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            if (($dirty & 14) == 4) {
                invalid$iv42 = true;
            } else {
                invalid$iv42 = false;
            }
            it$iv47 = $composer3.rememberedValue();
            if (!invalid$iv42) {
            }
            Object value$iv1211 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
            $composer3.updateRememberedValue(value$iv1211);
            it$iv47 = value$iv1211;
            retrySheetSnapshot$delegate = (MutableState) it$iv47;
            $composer3.endReplaceGroup();
            listChatScreen$lambda$284 = ChatScreen$lambda$284(retrySheetSnapshot$delegate);
            $composer3.startReplaceGroup(264873593);
            ComposerKt.sourceInformation($composer3, "*2740@158096L16,2741@158191L29,2741@158121L100");
            if (listChatScreen$lambda$284 == null) {
                State liveRetries$delegate2 = SnapshotStateKt.collectAsState(viewModel2.getRetryLog(), (CoroutineContext) null, $composer3, 0, 1);
                listChatScreen$lambda$290$lambda$286 = ChatScreen$lambda$290$lambda$286(liveRetries$delegate2);
                if (listChatScreen$lambda$290$lambda$286.isEmpty()) {
                    listChatScreen$lambda$290$lambda$286 = listChatScreen$lambda$284;
                }
                List<RetryRecord> list2 = listChatScreen$lambda$290$lambda$286;
                $composer3.startReplaceGroup(-1594287438);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv43 = $composer3.changed(retrySheetSnapshot$delegate);
                it$iv48 = $composer3.rememberedValue();
                if (!invalid$iv43) {
                }
                Object value$iv1212 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda34
                    public final Object invoke() {
                        return ChatScreenKt.ChatScreen$lambda$290$lambda$289$lambda$288(retrySheetSnapshot$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv1212);
                it$iv48 = value$iv1212;
                $composer3.endReplaceGroup();
                RetryBadgeKt.RetryLogSheet(list2, (Function0) it$iv48, $composer3, 0);
                Unit unit5 = Unit.INSTANCE;
                Unit unit6 = Unit.INSTANCE;
            }
            $composer3.endReplaceGroup();
            float markdownFontScale2 = AppearanceScreenKt.fontScaleForLevel(ChatScreen$lambda$255(messageFontLevel$delegate2));
            float chatInputFontScale2 = AppearanceScreenKt.fontScaleForLevel(ChatScreen$lambda$258(chatInputLevel$delegate2));
            $composer3.startReplaceGroup(264886432);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            it$iv49 = $composer3.rememberedValue();
            if (it$iv49 == Composer.Companion.getEmpty()) {
                Object value$iv1213 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv1213);
                it$iv49 = value$iv1213;
            }
            final MutableState previewUrl$delegate2 = (MutableState) it$iv49;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(264898160);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            it$iv50 = $composer3.rememberedValue();
            if (it$iv50 == Composer.Companion.getEmpty()) {
                Object value$iv1214 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv1214);
                it$iv50 = value$iv1214;
            }
            final MutableState htmlPreviewHolder$delegate2 = (MutableState) it$iv50;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(264902165);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            value$iv11 = $composer3.rememberedValue();
            if (value$iv11 == Composer.Companion.getEmpty()) {
                value$iv11 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv11);
            }
            final MutableState htmlPreviewFallbackTitle$delegate2 = (MutableState) value$iv11;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(264904248);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            value$iv12 = $composer3.rememberedValue();
            if (value$iv12 == Composer.Companion.getEmpty()) {
                value$iv12 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv12);
            }
            final MutableState htmlPreviewFullscreen$delegate2 = (MutableState) value$iv12;
            $composer3.endReplaceGroup();
            final Context appCtx2 = context.getApplicationContext();
            $composer3.startReplaceGroup(264908574);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv44 = $composer3.changed(appCtx2);
            it$iv51 = $composer3.rememberedValue();
            if (!invalid$iv44) {
            }
            Object value$iv1215 = new Function2() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda35
                public final Object invoke(Object obj, Object obj2) {
                    return ChatScreenKt.ChatScreen$lambda$304$lambda$303(appCtx2, htmlPreviewHolder$delegate2, htmlPreviewFallbackTitle$delegate2, htmlPreviewFullscreen$delegate2, (File) obj, (String) obj2);
                }
            };
            $composer3.updateRememberedValue(value$iv1215);
            it$iv51 = value$iv1215;
            final Function2 openHtmlPreview2 = (Function2) it$iv51;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(264953093);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            if (($dirty & 14) == 4) {
                z = true;
            } else {
                z = false;
            }
            invalid$iv45 = z | $composer3.changedInstance(appCtx2);
            it$iv52 = $composer3.rememberedValue();
            if (!invalid$iv45) {
            }
            Object value$iv1216 = (Function2) new ChatScreenKt$ChatScreen$46$1(sessionId, appCtx2, htmlPreviewHolder$delegate2, htmlPreviewFallbackTitle$delegate2, htmlPreviewFullscreen$delegate2, null);
            $composer3.updateRememberedValue(value$iv1216);
            it$iv52 = value$iv1216;
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(sessionId, (Function2) it$iv52, $composer3, $dirty & 14);
            $composer3.startReplaceGroup(264990631);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            value$iv13 = $composer3.rememberedValue();
            if (value$iv13 == Composer.Companion.getEmpty()) {
                value$iv13 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv13);
            }
            final MutableState previewImageGallery$delegate2 = (MutableState) value$iv13;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(265012422);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            it$iv53 = $composer3.rememberedValue();
            if (it$iv53 == Composer.Companion.getEmpty()) {
                Object value$iv1217 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv1217);
                it$iv53 = value$iv1217;
            }
            final MutableState previewVideoFile$delegate2 = (MutableState) it$iv53;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(265018729);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            it$iv54 = $composer3.rememberedValue();
            if (it$iv54 == Composer.Companion.getEmpty()) {
                Object value$iv1218 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv1218);
                it$iv54 = value$iv1218;
            }
            MutableState webAppSheetTarget$delegate2 = (MutableState) it$iv54;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(265024435);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv46 = $composer3.changed(viewModel2);
            it$iv55 = $composer3.rememberedValue();
            if (!invalid$iv46) {
            }
            final Function1 function29 = function24;
            final Function1 function210 = function23;
            Object value$iv1219 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda37
                public final Object invoke(Object obj) {
                    return ChatScreenKt.ChatScreen$lambda$316$lambda$315(viewModel2, context, openHtmlPreview2, function29, function210, previewImageGallery$delegate2, previewVideoFile$delegate2, previewUrl$delegate2, (String) obj);
                }
            };
            $composer3.updateRememberedValue(value$iv1219);
            it$iv55 = value$iv1219;
            final Function1 urlClickHandler2 = (Function1) it$iv55;
            $composer3.endReplaceGroup();
            pendingMinisOpenUrl$delegate = SnapshotStateKt.collectAsState(MinisOpenUrlBroker.INSTANCE.getPendingUrl(), (CoroutineContext) null, $composer3, 0, 1);
            State minisOpenTerminalVisible$delegate2 = SnapshotStateKt.collectAsState(MinisOpenUrlBroker.INSTANCE.getTerminalVisible(), (CoroutineContext) null, $composer3, 0, 1);
            Uri uriChatScreen$lambda$318 = ChatScreen$lambda$317(pendingMinisOpenUrl$delegate);
            Boolean boolValueOf9 = Boolean.valueOf(ChatScreen$lambda$318(minisOpenTerminalVisible$delegate2));
            $composer3.startReplaceGroup(265149945);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv47 = $composer3.changed(pendingMinisOpenUrl$delegate) | $composer3.changed(minisOpenTerminalVisible$delegate2) | $composer3.changed(urlClickHandler2);
            Object it$iv117 = $composer3.rememberedValue();
            if (invalid$iv47) {
            }
            value$iv14 = new ChatScreenKt$ChatScreen$47$1(urlClickHandler2, pendingMinisOpenUrl$delegate, minisOpenTerminalVisible$delegate2, null);
            $composer3.updateRememberedValue(value$iv14);
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(uriChatScreen$lambda$318, boolValueOf9, (Function2) value$iv14, $composer3, 0);
            List<ChatMessage> listChatScreen$lambda$29 = ChatScreen$lambda$28(messages$delegate);
            $composer3.startReplaceGroup(265193698);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            boolean zChanged2 = $composer3.changed(listChatScreen$lambda$29);
            if (($dirty & 14) == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            invalid$iv48 = zChanged2 | z2;
            it$iv56 = $composer3.rememberedValue();
            if (invalid$iv48) {
                pendingMinisOpenUrl$delegate2 = pendingMinisOpenUrl$delegate;
                if (it$iv56 == Composer.Companion.getEmpty()) {
                }
                Function2 markdownImageTapHandler3 = (Function2) it$iv56;
                $composer3.endReplaceGroup();
                ProvidedValue[] providedValueArr3 = new ProvidedValue[8];
                providedValueArr3[0] = ChatMiscViewsKt.getLocalBrowserTabPool().provides(viewModel2.getBrowserTabPool());
                providedValueArr3[1] = StreamingMarkdownTextKt.getLocalMarkdownFontScale().provides(Float.valueOf(markdownFontScale2));
                providedValueArr3[2] = ChatMiscViewsKt.getLocalToolPreviewEnabled().provides(Boolean.valueOf(ChatScreen$lambda$261(toolPreviewEnabled$delegate2)));
                providedValueArr3[3] = StreamingMarkdownTextKt.getLocalMarkdownUrlClickHandler().provides(urlClickHandler2);
                providedValueArr3[4] = StreamingMarkdownTextKt.getLocalMarkdownImageTapHandler().provides(markdownImageTapHandler3);
                ProvidableCompositionLocal<Function1<String, Unit>> localMarkdownBlankTapHandler3 = StreamingMarkdownTextKt.getLocalMarkdownBlankTapHandler();
                $composer3.startReplaceGroup(265299567);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv49 = $composer3.changed(viewModel2);
                it$iv57 = $composer3.rememberedValue();
                if (!invalid$iv49) {
                }
                Object value$iv135 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda39
                    public final Object invoke(Object obj) {
                        return ChatScreenKt.ChatScreen$lambda$330$lambda$329(viewModel2, (String) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv135);
                it$iv57 = value$iv135;
                $composer3.endReplaceGroup();
                providedValueArr3[5] = localMarkdownBlankTapHandler3.provides((Function1) it$iv57);
                ProvidableCompositionLocal<UsageTapBandRegistry> localUsageTapBandRegistry3 = UsageTapBandKt.getLocalUsageTapBandRegistry();
                $composer3.startReplaceGroup(265311364);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv50 = $composer3.changed(viewModel2);
                it$iv58 = $composer3.rememberedValue();
                if (!invalid$iv50) {
                }
                Object value$iv136 = new UsageTapBandRegistry();
                $composer3.updateRememberedValue(value$iv136);
                it$iv58 = value$iv136;
                $composer3.endReplaceGroup();
                providedValueArr3[6] = localUsageTapBandRegistry3.provides((UsageTapBandRegistry) it$iv58);
                providedValueArr3[7] = StreamingMarkdownTextKt.getLocalMarkdownSessionId().provides(sessionId);
                omegaHooks2 = omegaHooks4;
                AnonymousClass50 anonymousClass52 = new AnonymousClass50(viewModel2, memoryRepository2, skillRepository2, sessionId, mcpRepository2, providerRepository, availableGroups$delegate, reopenModelPickerOnResume, function25, function26, omegaHooks4, selectedGroupName$delegate, modelName$delegate, showModelPicker$delegate, coroutineScope, modelPickerInteraction, showChatTitlePill$delegate2, sessionTitle$delegate, editingSession$delegate2, selectedGroupId$delegate, providerName$delegate, showThinkingLevelSheet$delegate, isTwoPane2, function15, function0, function16, sidebarCollapsed2, showChatMenu$delegate, isStreaming$delegate, function17, openSharePicker, chatSearch2, function18, function22, showNewChatStopDialog$delegate, messages$delegate, showClearChatDialog$delegate, showSkillsSheet$delegate, showMcpsSheet$delegate, showTokenUsageSheet$delegate, showEnhancedCacheDialog$delegate, showSpeedMenu$delegate, snackbarHostState, context, keyboardController, focusManager, chatRepository, inputText$delegate, function21, isUserDragging$delegate, isNearBottom2, tracedScrollToItem2, voiceScreenItems, toolFold2, toggleAnchor, listState, flatRowIndexByKey2, contentOverflows2, function19, function20, scrollToPreviousUserTurn2, toolPreviewEnabled$delegate2, userScrolledAway$delegate, lastUserAppendMs$delegate, lastInterruptMs$delegate2, inputFocusRequester, childScrollWatch2, readingAnchor2, compactProgress$delegate, canResume$delegate, error$delegate, function24, retrySheetSnapshot$delegate, revealedUsageIds$delegate, hasOlderMessages$delegate, deleteFromHereTargetId$delegate, compactAboveTargetId$delegate, lastJumpedUserId$delegate2, swipeThresholdPx, swipeHaptics, performSendOrEnqueue2, 0.8f, swipeHapticOffsetPx, swipeArrowHalfPx, inputFieldValue$delegate, attachments$delegate, sendSwipeProgress$delegate, sendSwipeLocation$delegate, inputFocused$delegate, contextUsage$delegate, pastedTexts$delegate, showMoveSheet$delegate, previewImageGallery$delegate2, webAppSheetTarget$delegate2, ensureMicPermissionFlow, contextUsageHint$delegate, chatInputFontScale2, deferSendUntilVoiceFinished2, releaseComposerAfterSend2, noteSendForInputModePref, lastSendTimeMs$delegate, showAttachMenu$delegate, launchCamera, cameraPermissionLauncher2, mediaPickerLauncher, filePickerLauncher2, voiceUsedSinceClear$delegate, shareRequest$delegate, showBrowserSheet$delegate, showMemorySheet$delegate, memoryToolRecords$delegate, previewUrl$delegate2, htmlPreviewHolder$delegate2, htmlPreviewFallbackTitle$delegate2, htmlPreviewFullscreen$delegate2, previewVideoFile$delegate2);
                $composer2 = $composer3;
                CompositionLocalKt.CompositionLocalProvider(providedValueArr3, ComposableLambdaKt.rememberComposableLambda(1642597731, true, anonymousClass52, $composer2, 54), $composer2, ProvidedValue.$stable | 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                pendingMinisOpenUrl$delegate2 = pendingMinisOpenUrl$delegate;
            }
            Object value$iv137 = new Function2() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda38
                public final Object invoke(Object obj, Object obj2) {
                    return ChatScreenKt.ChatScreen$lambda$328$lambda$327(urlClickHandler2, messages$delegate, context, sessionId, previewImageGallery$delegate2, (String) obj, (String) obj2);
                }
            };
            $composer3.updateRememberedValue(value$iv137);
            it$iv56 = value$iv137;
            Function2 markdownImageTapHandler4 = (Function2) it$iv56;
            $composer3.endReplaceGroup();
            ProvidedValue[] providedValueArr4 = new ProvidedValue[8];
            providedValueArr4[0] = ChatMiscViewsKt.getLocalBrowserTabPool().provides(viewModel2.getBrowserTabPool());
            providedValueArr4[1] = StreamingMarkdownTextKt.getLocalMarkdownFontScale().provides(Float.valueOf(markdownFontScale2));
            providedValueArr4[2] = ChatMiscViewsKt.getLocalToolPreviewEnabled().provides(Boolean.valueOf(ChatScreen$lambda$261(toolPreviewEnabled$delegate2)));
            providedValueArr4[3] = StreamingMarkdownTextKt.getLocalMarkdownUrlClickHandler().provides(urlClickHandler2);
            providedValueArr4[4] = StreamingMarkdownTextKt.getLocalMarkdownImageTapHandler().provides(markdownImageTapHandler4);
            ProvidableCompositionLocal<Function1<String, Unit>> localMarkdownBlankTapHandler4 = StreamingMarkdownTextKt.getLocalMarkdownBlankTapHandler();
            $composer3.startReplaceGroup(265299567);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv49 = $composer3.changed(viewModel2);
            it$iv57 = $composer3.rememberedValue();
            if (!invalid$iv49) {
            }
            Object value$iv138 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda39
                public final Object invoke(Object obj) {
                    return ChatScreenKt.ChatScreen$lambda$330$lambda$329(viewModel2, (String) obj);
                }
            };
            $composer3.updateRememberedValue(value$iv138);
            it$iv57 = value$iv138;
            $composer3.endReplaceGroup();
            providedValueArr4[5] = localMarkdownBlankTapHandler4.provides((Function1) it$iv57);
            ProvidableCompositionLocal<UsageTapBandRegistry> localUsageTapBandRegistry4 = UsageTapBandKt.getLocalUsageTapBandRegistry();
            $composer3.startReplaceGroup(265311364);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv50 = $composer3.changed(viewModel2);
            it$iv58 = $composer3.rememberedValue();
            if (!invalid$iv50) {
            }
            Object value$iv139 = new UsageTapBandRegistry();
            $composer3.updateRememberedValue(value$iv139);
            it$iv58 = value$iv139;
            $composer3.endReplaceGroup();
            providedValueArr4[6] = localUsageTapBandRegistry4.provides((UsageTapBandRegistry) it$iv58);
            providedValueArr4[7] = StreamingMarkdownTextKt.getLocalMarkdownSessionId().provides(sessionId);
            omegaHooks2 = omegaHooks4;
            AnonymousClass50 anonymousClass53 = new AnonymousClass50(viewModel2, memoryRepository2, skillRepository2, sessionId, mcpRepository2, providerRepository, availableGroups$delegate, reopenModelPickerOnResume, function25, function26, omegaHooks4, selectedGroupName$delegate, modelName$delegate, showModelPicker$delegate, coroutineScope, modelPickerInteraction, showChatTitlePill$delegate2, sessionTitle$delegate, editingSession$delegate2, selectedGroupId$delegate, providerName$delegate, showThinkingLevelSheet$delegate, isTwoPane2, function15, function0, function16, sidebarCollapsed2, showChatMenu$delegate, isStreaming$delegate, function17, openSharePicker, chatSearch2, function18, function22, showNewChatStopDialog$delegate, messages$delegate, showClearChatDialog$delegate, showSkillsSheet$delegate, showMcpsSheet$delegate, showTokenUsageSheet$delegate, showEnhancedCacheDialog$delegate, showSpeedMenu$delegate, snackbarHostState, context, keyboardController, focusManager, chatRepository, inputText$delegate, function21, isUserDragging$delegate, isNearBottom2, tracedScrollToItem2, voiceScreenItems, toolFold2, toggleAnchor, listState, flatRowIndexByKey2, contentOverflows2, function19, function20, scrollToPreviousUserTurn2, toolPreviewEnabled$delegate2, userScrolledAway$delegate, lastUserAppendMs$delegate, lastInterruptMs$delegate2, inputFocusRequester, childScrollWatch2, readingAnchor2, compactProgress$delegate, canResume$delegate, error$delegate, function24, retrySheetSnapshot$delegate, revealedUsageIds$delegate, hasOlderMessages$delegate, deleteFromHereTargetId$delegate, compactAboveTargetId$delegate, lastJumpedUserId$delegate2, swipeThresholdPx, swipeHaptics, performSendOrEnqueue2, 0.8f, swipeHapticOffsetPx, swipeArrowHalfPx, inputFieldValue$delegate, attachments$delegate, sendSwipeProgress$delegate, sendSwipeLocation$delegate, inputFocused$delegate, contextUsage$delegate, pastedTexts$delegate, showMoveSheet$delegate, previewImageGallery$delegate2, webAppSheetTarget$delegate2, ensureMicPermissionFlow, contextUsageHint$delegate, chatInputFontScale2, deferSendUntilVoiceFinished2, releaseComposerAfterSend2, noteSendForInputModePref, lastSendTimeMs$delegate, showAttachMenu$delegate, launchCamera, cameraPermissionLauncher2, mediaPickerLauncher, filePickerLauncher2, voiceUsedSinceClear$delegate, shareRequest$delegate, showBrowserSheet$delegate, showMemorySheet$delegate, memoryToolRecords$delegate, previewUrl$delegate2, htmlPreviewHolder$delegate2, htmlPreviewFallbackTitle$delegate2, htmlPreviewFullscreen$delegate2, previewVideoFile$delegate2);
            $composer2 = $composer3;
            CompositionLocalKt.CompositionLocalProvider(providedValueArr4, ComposableLambdaKt.rememberComposableLambda(1642597731, true, anonymousClass53, $composer2, 54), $composer2, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final MemoryRepository memoryRepository3 = memoryRepository2;
            final SkillRepository skillRepository3 = skillRepository2;
            final MCPRepository mCPRepository = mcpRepository2;
            final boolean z3 = isTwoPane2;
            final Function0<Unit> function30 = function15;
            final Function0<Unit> function31 = function16;
            final boolean z4 = sidebarCollapsed2;
            final Function0<Unit> function32 = function17;
            final Function0<Unit> function33 = function18;
            final Function1<? super String, Unit> function34 = function19;
            final Function1<? super String, Unit> function35 = function20;
            final Function1<? super String, Unit> function36 = function21;
            final Function0<Unit> function37 = function22;
            final Function1<? super String, Unit> function38 = function23;
            final Function1<? super FileItem, Unit> function39 = function24;
            final Function0<Unit> function40 = function25;
            final Function1<? super String, Unit> function41 = function26;
            final OmegaChatHooks omegaChatHooks = omegaHooks2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda40
                public final Object invoke(Object obj, Object obj2) {
                    return ChatScreenKt.ChatScreen$lambda$332(sessionId, chatRepository, providerRepository, memoryRepository3, skillRepository3, mCPRepository, function0, z3, function30, function31, z4, function32, function33, function34, function35, function36, function37, function38, function39, function40, function41, omegaChatHooks, $changed, $changed1, $changed2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult ChatScreen$lambda$27$lambda$26(final LifecycleOwner $unreadLifecycleOwner, final ChatViewModel $viewModel, DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        final Object token = new Object();
        final LifecycleObserver lifecycleObserver = new LifecycleEventObserver() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda22
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                ChatScreenKt.ChatScreen$lambda$27$lambda$26$lambda$24(token, $viewModel, lifecycleOwner, event);
            }
        };
        $unreadLifecycleOwner.getLifecycle().addObserver(lifecycleObserver);
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$lambda$27$lambda$26$$inlined$onDispose$1
            public void dispose() {
                $unreadLifecycleOwner.getLifecycle().removeObserver(lifecycleObserver);
                SessionUnreadStore.INSTANCE.stopViewing(token);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$27$lambda$26$lambda$24(Object $token, final ChatViewModel $viewModel, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        switch (WhenMappings.$EnumSwitchMapping$0[event.ordinal()]) {
            case SendReturnMode.PREF_SEND /* 1 */:
                SessionUnreadStore.INSTANCE.startViewing($token, new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda11
                    public final Object invoke() {
                        return $viewModel.getCurrentSessionId();
                    }
                });
                break;
            case 2:
                SessionUnreadStore.INSTANCE.stopViewing($token);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<ChatMessage> ChatScreen$lambda$28(State<? extends List<ChatMessage>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$30$lambda$29(OmegaChatHooks $omegaHooks, ChatViewModel $viewModel) {
        $omegaHooks.getOnCurrentSession().invoke($viewModel.getCurrentSessionId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<String> ChatScreen$lambda$31(State<? extends Set<String>> state) {
        Object thisObj$iv = state.getValue();
        return (Set) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$32(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$33(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult ChatScreen$lambda$37$lambda$36(DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        JankDiag.INSTANCE.enterScreen("chat");
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$lambda$37$lambda$36$$inlined$onDispose$1
            public void dispose() {
                JankDiag.INSTANCE.leaveScreen("chat");
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$38(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContextUsage ChatScreen$lambda$39(State<ContextUsage> state) {
        Object thisObj$iv = state.getValue();
        return (ContextUsage) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContextUsageHint ChatScreen$lambda$40(State<ContextUsageHint> state) {
        Object thisObj$iv = state.getValue();
        return (ContextUsageHint) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ChatViewModel.CompactProgress ChatScreen$lambda$41(State<ChatViewModel.CompactProgress> state) {
        Object thisObj$iv = state.getValue();
        return (ChatViewModel.CompactProgress) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ChatScreen$lambda$42(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ChatScreen$lambda$43(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ChatScreen$lambda$44(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    private static final String ChatScreen$lambda$45(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<InputAttachment> ChatScreen$lambda$46(State<? extends List<InputAttachment>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<PastedText> ChatScreen$lambda$47(State<? extends List<PastedText>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<ModelGroup> ChatScreen$lambda$48(State<? extends List<ModelGroup>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ChatScreen$lambda$49(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$50(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$51(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<MemoryToolRecord> ChatScreen$lambda$52(State<? extends List<MemoryToolRecord>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ChatScreen$lambda$53(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ChatScreen$lambda$54(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ChatScreen$lambda$59(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int ChatScreen$lambda$60(State<Integer> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult ChatScreen$lambda$64$lambda$63(final String $sessionId, final ChatViewModel $viewModel, Context $tHangDiagAppContext, final Context $context, DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        ChatViewModelStore.INSTANCE.setActiveSession($sessionId);
        ChatViewModelStore.INSTANCE.unparkDraft($sessionId);
        ChatViewModel.healStaleInFlightTools$app_githubDebug$default($viewModel, "screen-open", null, 2, null);
        HangDetector hangDetector = HangDetector.INSTANCE;
        Intrinsics.checkNotNull($tHangDiagAppContext);
        System.out.println((Object) ("[T-HANG-DIAG] ChatScreen MOUNT session=" + $sessionId + " hangCount=" + hangDetector.currentHangCount($tHangDiagAppContext)));
        PerfLongCtx.step$default(PerfLongCtx.INSTANCE, $sessionId, "chatScreen.mount", (String) null, 4, (Object) null);
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$lambda$64$lambda$63$$inlined$onDispose$1
            public void dispose() {
                System.out.println((Object) ("[T-HANG-DIAG] ChatScreen UNMOUNT session=" + $sessionId));
                ChatViewModelStore.INSTANCE.clearActiveSession($sessionId);
                ChatViewModelStore.INSTANCE.parkDraftIfUnsent($sessionId, $viewModel.getHasUnsentDraft());
                Activity activity = $context instanceof Activity ? (Activity) $context : null;
                boolean z = false;
                if (activity != null && activity.isChangingConfigurations()) {
                    z = true;
                }
                if (z) {
                    return;
                }
                $viewModel.cleanupIfEmptyOnExit();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextFieldValue ChatScreen$lambda$68(MutableState<TextFieldValue> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (TextFieldValue) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long ChatScreen$lambda$71(MutableState<Long> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Number) $this$getValue$iv.getValue()).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$72(MutableState<Long> mutableState, long j) {
        Object value$iv = Long.valueOf(j);
        mutableState.setValue(value$iv);
    }

    private static final boolean ChatScreen$lambda$74(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$75(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$77$lambda$76(Context $context, MutableState $voiceUsedSinceClear$delegate) {
        ComposerInputModePrefs.INSTANCE.save($context, ChatScreen$lambda$74($voiceUsedSinceClear$delegate));
        ChatScreen$lambda$75($voiceUsedSinceClear$delegate, false);
        VoiceCorrection.INSTANCE.mineVocabularyIfNeeded($context);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long ChatScreen$lambda$79(MutableState<Long> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Number) $this$getValue$iv.getValue()).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$80(MutableState<Long> mutableState, long j) {
        Object value$iv = Long.valueOf(j);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long ChatScreen$lambda$82(MutableState<Long> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Number) $this$getValue$iv.getValue()).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$83(MutableState<Long> mutableState, long j) {
        Object value$iv = Long.valueOf(j);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float ChatScreen$lambda$85(MutableState<Float> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Number) $this$getValue$iv.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$86(MutableState<Float> mutableState, float f) {
        Object value$iv = Float.valueOf(f);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long ChatScreen$lambda$88(MutableState<Long> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Number) $this$getValue$iv.getValue()).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$89(MutableState<Long> mutableState, long j) {
        Object value$iv = Long.valueOf(j);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$93(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$94(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float ChatScreen$lambda$96(MutableState<Float> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Number) $this$getValue$iv.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$97(MutableState<Float> mutableState, float f) {
        Object value$iv = Float.valueOf(f);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$100(MutableState<Offset> mutableState, long j) {
        Object value$iv = Offset.box-impl(j);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long ChatScreen$lambda$99(MutableState<Offset> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Offset) $this$getValue$iv.getValue()).unbox-impl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$105(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$106(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$108$lambda$107(MutableState $showModelPicker$delegate) {
        ChatScreen$lambda$106($showModelPicker$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int ChatScreen$lambda$110(MutableIntState $modelPickerInteractionGeneration$delegate) {
        IntState $this$getValue$iv = (IntState) $modelPickerInteractionGeneration$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$115(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$116(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$118(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$119(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$121(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$122(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$124(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$125(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$127(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$128(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$130(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$131(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$133(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$134(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$136(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$137(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$139(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$140(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ChatScreen$lambda$142(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$143(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ChatScreen$lambda$145(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$146(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$148(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$149(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ChatShareRequest ChatScreen$lambda$151(MutableState<ChatShareRequest> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (ChatShareRequest) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$152(MutableState<ChatShareRequest> mutableState, ChatShareRequest chatShareRequest) {
        mutableState.setValue(chatShareRequest);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$154$lambda$153(ChatViewModel $viewModel, String $newChatTitle, Context $context, MutableState $shareRequest$delegate, String messageId) {
        $shareRequest$delegate.setValue(ChatShareContentKt.buildChatShareRequest($viewModel, messageId, $newChatTitle, $context));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$156(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$157(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$158(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$161$lambda$160(Context $context, ChatViewModel $viewModel, List uris) {
        Intrinsics.checkNotNullParameter(uris, "uris");
        if (uris.isEmpty()) {
            return Unit.INSTANCE;
        }
        List<Uri> limited = CollectionsKt.take(uris, ATTACHMENT_PICK_LIMIT);
        for (Uri uri : limited) {
            String type = $context.getContentResolver().getType(uri);
            if (type == null) {
                type = "image/jpeg";
            }
            String mimeType = type;
            boolean isVideo = StringsKt.startsWith$default(mimeType, "video/", false, 2, (Object) null);
            String defaultName = isVideo ? "video.mp4" : "image.jpg";
            String fileName = ChatScreenHelpersKt.getFileName($context, uri);
            String fileName2 = fileName == null ? defaultName : fileName;
            ChatViewModelUiStateExtKt.addAttachment($viewModel, new InputAttachment(null, fileName2, uri, mimeType, isVideo ? InputAttachment.Kind.DOCUMENT : InputAttachment.Kind.IMAGE, 1, null));
        }
        if (uris.size() > ATTACHMENT_PICK_LIMIT) {
            Toast.makeText($context, "Only the first 50 items were attached.", 0).show();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ChatScreen$lambda$163$lambda$162() {
        return SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    private static final Uri ChatScreen$lambda$164(MutableState<Uri> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (Uri) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ChatScreen$lambda$167$lambda$166() {
        return SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    private static final String ChatScreen$lambda$168(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$172$lambda$171(Context $context, ChatViewModel $viewModel, MutableState $pendingCameraUri$delegate, MutableState $pendingCameraFilePath$delegate, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        boolean ok = false;
        SessionActivityTracker.INSTANCE.setCameraSuppressActive(false);
        Uri uri = ChatScreen$lambda$164($pendingCameraUri$delegate);
        String it = ChatScreen$lambda$168($pendingCameraFilePath$delegate);
        File file = it != null ? new File(it) : null;
        $pendingCameraUri$delegate.setValue(null);
        $pendingCameraFilePath$delegate.setValue(null);
        if (uri == null || file == null) {
            return Unit.INSTANCE;
        }
        if (file.exists() && file.length() > 0) {
            ok = true;
        }
        if (ok) {
            String fileName = ChatScreenHelpersKt.getFileName($context, uri);
            if (fileName == null) {
                fileName = file.getName();
            }
            String fileName2 = fileName;
            Intrinsics.checkNotNull(fileName2);
            ChatViewModelUiStateExtKt.addAttachment($viewModel, new InputAttachment(null, fileName2, uri, "image/jpeg", InputAttachment.Kind.IMAGE, 1, null));
        } else {
            AppLogger.INSTANCE.warning("Camera", "capture failed: rc=" + result.getResultCode() + ", file=" + file.getName() + " len=" + file.length());
            file.delete();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$177$lambda$176(Context $context, MutableState $pendingCameraUri$delegate, MutableState $pendingCameraFilePath$delegate, ManagedActivityResultLauncher $cameraLauncher) throws IOException {
        Object obj;
        Pair<Uri, File> pairCreateCameraOutputUri = ChatScreenHelpersKt.createCameraOutputUri($context);
        Uri uri = (Uri) pairCreateCameraOutputUri.component1();
        File file = (File) pairCreateCameraOutputUri.component2();
        $pendingCameraUri$delegate.setValue(uri);
        $pendingCameraFilePath$delegate.setValue(file.getAbsolutePath());
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("output", uri);
        intent.addFlags(2);
        intent.addFlags(1);
        SessionActivityTracker.INSTANCE.setCameraSuppressActive(true);
        try {
            Result.Companion companion = Result.Companion;
            $cameraLauncher.launch(intent);
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable it = Result.exceptionOrNull-impl(obj);
        if (it != null) {
            AppLogger.INSTANCE.warning("Camera", "launch failed: " + it.getMessage());
            SessionActivityTracker.INSTANCE.setCameraSuppressActive(false);
            $pendingCameraUri$delegate.setValue(null);
            $pendingCameraFilePath$delegate.setValue(null);
            file.delete();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$179$lambda$178(Function0 $launchCamera, boolean granted) {
        if (granted) {
            $launchCamera.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$182$lambda$181(Context $context, ChatViewModel $viewModel, List uris) {
        Intrinsics.checkNotNullParameter(uris, "uris");
        if (uris.isEmpty()) {
            return Unit.INSTANCE;
        }
        List<Uri> limited = CollectionsKt.take(uris, ATTACHMENT_PICK_LIMIT);
        for (Uri uri : limited) {
            String fileName = ChatScreenHelpersKt.getFileName($context, uri);
            if (fileName == null) {
                fileName = "file";
            }
            String fileName2 = fileName;
            String type = $context.getContentResolver().getType(uri);
            if (type == null) {
                type = "application/octet-stream";
            }
            String mimeType = type;
            InputAttachment.Kind kind = StringsKt.startsWith$default(mimeType, "image/", false, 2, (Object) null) ? InputAttachment.Kind.IMAGE : InputAttachment.Kind.DOCUMENT;
            ChatViewModelUiStateExtKt.addAttachment($viewModel, new InputAttachment(null, fileName2, uri, mimeType, kind, 1, null));
        }
        if (uris.size() > ATTACHMENT_PICK_LIMIT) {
            Toast.makeText($context, "Only the first 50 files were attached.", 0).show();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x0033  */
    public static final Unit ChatScreen$lambda$186$lambda$185(MutableState $currentPermissionsRef, Context $context, Map map) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(map, "<unused var>");
        String[] perms = (String[]) $currentPermissionsRef.getValue();
        if (!(perms.length == 0)) {
            int length = perms.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    if (ContextCompat.checkSelfPermission($context, perms[i]) == 0) {
                        z2 = true;
                        break;
                    }
                    i++;
                } else {
                    z2 = false;
                    break;
                }
            }
            z = z2;
        }
        boolean grantedNow = z;
        OffloadPermissionManager.INSTANCE.respondToAndroidPermission(grantedNow);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$193$lambda$192(LazyListState $listState, float $nearBottomThresholdPx, String $tagScroll) {
        Object element$iv;
        LazyListItemInfo it;
        LazyListLayoutInfo info = $listState.getLayoutInfo();
        Iterable $this$firstOrNull$iv = info.getVisibleItemsInfo();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (LazyListItemInfo) element$iv;
        } while (!(it.getIndex() == 0));
        LazyListItemInfo bottomItem = (LazyListItemInfo) element$iv;
        int viewportEnd = info.getViewportEndOffset();
        int itemBottom = bottomItem != null ? bottomItem.getOffset() + bottomItem.getSize() : Integer.MIN_VALUE;
        int i = viewportEnd - itemBottom;
        int firstIdx = $listState.getFirstVisibleItemIndex();
        int firstOff = $listState.getFirstVisibleItemScrollOffset();
        return firstIdx == 0 && firstOff <= ((int) $nearBottomThresholdPx);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$196$lambda$195(LazyListState $listState, String $tagScroll) {
        LazyListLayoutInfo info = $listState.getLayoutInfo();
        int viewportSize = info.getViewportEndOffset() - info.getViewportStartOffset();
        boolean canScroll = $listState.getCanScrollForward() || $listState.getCanScrollBackward();
        boolean moreItemsThanVisible = info.getTotalItemsCount() > info.getVisibleItemsInfo().size();
        int size = 0;
        for (LazyListItemInfo it : info.getVisibleItemsInfo()) {
            size += it.getSize();
        }
        int visibleSum = size;
        boolean sumExceedsViewport = visibleSum > viewportSize;
        return canScroll || moreItemsThanVisible || sumExceedsViewport;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int ChatScreen$lambda$200$lambda$199(SnapshotStateMap $itemSizeByIndex) {
        Collection sizes = $itemSizeByIndex.values();
        if (sizes.isEmpty()) {
            return 0;
        }
        return CollectionsKt.sumOfInt(sizes) / sizes.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$202(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$203(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ChatScreen$lambda$208(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$215$lambda$214(boolean $hasHardwareKeyboard, SoftwareKeyboardController $keyboardController, FocusManager $focusManager) {
        if (!$hasHardwareKeyboard) {
            if ($keyboardController != null) {
                $keyboardController.hide();
            }
            FocusManager.clearFocus$default($focusManager, false, 1, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$217$lambda$216(ChatViewModel $viewModel, Function0 $releaseComposerAfterSend, Function0 $noteSendForInputModePref, CoroutineScope $coroutineScope, MutableState $lastSendTimeMs$delegate, MutableState $userScrolledAway$delegate, Function4 $tracedScrollToItem, String rawText) {
        Intrinsics.checkNotNullParameter(rawText, "rawText");
        if ($viewModel.tryExecuteInputAsSlashCommand(rawText)) {
            $viewModel.setInputText("");
            $releaseComposerAfterSend.invoke();
            return Unit.INSTANCE;
        }
        ChatScreen$lambda$72($lastSendTimeMs$delegate, System.currentTimeMillis());
        ChatViewModelSlashExtKt.endSlashSessionForSend($viewModel);
        $viewModel.setInputText("");
        $releaseComposerAfterSend.invoke();
        $viewModel.sendMessage(rawText);
        $noteSendForInputModePref.invoke();
        ChatScreen$lambda$203($userScrolledAway$delegate, false);
        BuildersKt.launch$default($coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new ChatScreenKt$ChatScreen$performSendOrEnqueueNow$1$1$1($tracedScrollToItem, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$219$lambda$218(ChatViewModel $viewModel, Function1 $performSendOrEnqueueNow) {
        String transcript = VoiceSendGate.INSTANCE.getTranscript();
        if (VoiceModePrefs.INSTANCE.isVoiceActive()) {
            if ((transcript.length() > 0) && !Intrinsics.areEqual($viewModel.getInputText().getValue(), transcript)) {
                $viewModel.setInputText(transcript);
                ChatViewModelSlashExtKt.updateSlashMenuState($viewModel, transcript);
            }
        }
        String text = (String) $viewModel.getInputText().getValue();
        if (!StringsKt.isBlank(text) || !((Collection) $viewModel.getAttachments().getValue()).isEmpty()) {
            $performSendOrEnqueueNow.invoke(text);
        } else {
            AppLogger.INSTANCE.info("VoiceSend", "[voice-send] nothing to send after recognition finished");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$222$lambda$221(CoroutineScope $coroutineScope, Context $context, final Function0 $submitAfterVoice) {
        return VoiceSendGate.INSTANCE.deferSendIfOwed($coroutineScope, $context, new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda48
            public final Object invoke() {
                return ChatScreenKt.ChatScreen$lambda$222$lambda$221$lambda$220($submitAfterVoice);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$222$lambda$221$lambda$220(Function0 $submitAfterVoice) {
        $submitAfterVoice.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$224$lambda$223(Function0 $deferSendUntilVoiceFinished, Function1 $performSendOrEnqueueNow, String rawText) {
        Intrinsics.checkNotNullParameter(rawText, "rawText");
        if (((Boolean) $deferSendUntilVoiceFinished.invoke()).booleanValue()) {
            return Unit.INSTANCE;
        }
        $performSendOrEnqueueNow.invoke(rawText);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long ChatScreen$lambda$226(MutableState<Long> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Number) $this$getValue$iv.getValue()).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$227(MutableState<Long> mutableState, long j) {
        Object value$iv = Long.valueOf(j);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$229(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$230(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$232$lambda$231(MutableState $userScrolledAway$delegate, MutableState $isUserDragging$delegate) {
        return ChatScreen$lambda$202($userScrolledAway$delegate) || ChatScreen$lambda$229($isUserDragging$delegate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$235(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$236(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long ChatScreen$lambda$238(MutableState<Long> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Number) $this$getValue$iv.getValue()).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$239(MutableState<Long> mutableState, long j) {
        Object value$iv = Long.valueOf(j);
        mutableState.setValue(value$iv);
    }

    private static final int ChatScreen$lambda$255(MutableState<Integer> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Number) $this$getValue$iv.getValue()).intValue();
    }

    private static final void ChatScreen$lambda$256(MutableState<Integer> mutableState, int i) {
        Object value$iv = Integer.valueOf(i);
        mutableState.setValue(value$iv);
    }

    private static final int ChatScreen$lambda$258(MutableState<Integer> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Number) $this$getValue$iv.getValue()).intValue();
    }

    private static final void ChatScreen$lambda$259(MutableState<Integer> mutableState, int i) {
        Object value$iv = Integer.valueOf(i);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$261(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private static final void ChatScreen$lambda$262(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$264(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private static final void ChatScreen$lambda$265(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ChatSessionEntity ChatScreen$lambda$267(MutableState<ChatSessionEntity> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (ChatSessionEntity) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$268(MutableState<ChatSessionEntity> mutableState, ChatSessionEntity chatSessionEntity) {
        mutableState.setValue(chatSessionEntity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult ChatScreen$lambda$272$lambda$271(final SharedPreferences $appearancePrefs, final MutableState $messageFontLevel$delegate, final MutableState $chatInputLevel$delegate, final MutableState $toolPreviewEnabled$delegate, final MutableState $showChatTitlePill$delegate, DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        final SharedPreferences.OnSharedPreferenceChangeListener listener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda53
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                ChatScreenKt.ChatScreen$lambda$272$lambda$271$lambda$269($messageFontLevel$delegate, $chatInputLevel$delegate, $toolPreviewEnabled$delegate, $showChatTitlePill$delegate, sharedPreferences, str);
            }
        };
        $appearancePrefs.registerOnSharedPreferenceChangeListener(listener);
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$lambda$272$lambda$271$$inlined$onDispose$1
            public void dispose() {
                $appearancePrefs.unregisterOnSharedPreferenceChangeListener(listener);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void ChatScreen$lambda$272$lambda$271$lambda$269(MutableState $messageFontLevel$delegate, MutableState $chatInputLevel$delegate, MutableState $toolPreviewEnabled$delegate, MutableState $showChatTitlePill$delegate, SharedPreferences sp, String key) {
        if (key != null) {
            switch (key.hashCode()) {
                case -1946356713:
                    if (key.equals("font_message")) {
                        ChatScreen$lambda$256($messageFontLevel$delegate, sp.getInt(key, 0));
                        break;
                    }
                    break;
                case -1489945069:
                    if (key.equals("font_chat_input")) {
                        ChatScreen$lambda$259($chatInputLevel$delegate, sp.getInt(key, 0));
                        break;
                    }
                    break;
                case -34087903:
                    if (key.equals("tool_preview")) {
                        ChatScreen$lambda$262($toolPreviewEnabled$delegate, sp.getBoolean(key, true));
                        break;
                    }
                    break;
                case 925250473:
                    if (key.equals("appearance.show_chat_title")) {
                        ChatScreen$lambda$265($showChatTitlePill$delegate, sp.getBoolean(key, true));
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult ChatScreen$lambda$278$lambda$277(final SharedPreferences $appearancePrefs, final ToolFoldController $toolFold, DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        final SharedPreferences.OnSharedPreferenceChangeListener listener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda50
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                ChatScreenKt.ChatScreen$lambda$278$lambda$277$lambda$275($toolFold, sharedPreferences, str);
            }
        };
        $appearancePrefs.registerOnSharedPreferenceChangeListener(listener);
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$lambda$278$lambda$277$$inlined$onDispose$1
            public void dispose() {
                $appearancePrefs.unregisterOnSharedPreferenceChangeListener(listener);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void ChatScreen$lambda$278$lambda$277$lambda$275(ToolFoldController $toolFold, SharedPreferences sp, String key) {
        if (key != null) {
            switch (key.hashCode()) {
                case 771873864:
                    if (key.equals("fold_consecutive_tools")) {
                        $toolFold.setEnabled(sp.getBoolean(key, true));
                    }
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$282$lambda$281(ChatSearchController $chatSearch) {
        $chatSearch.deactivate();
        return Unit.INSTANCE;
    }

    private static final List<RetryRecord> ChatScreen$lambda$284(MutableState<List<RetryRecord>> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (List) $this$getValue$iv.getValue();
    }

    private static final List<RetryRecord> ChatScreen$lambda$290$lambda$286(State<? extends List<RetryRecord>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$290$lambda$289$lambda$288(MutableState $retrySheetSnapshot$delegate) {
        $retrySheetSnapshot$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ChatScreen$lambda$292(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$293(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebViewHolder ChatScreen$lambda$295(MutableState<WebViewHolder> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (WebViewHolder) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$296(MutableState<WebViewHolder> mutableState, WebViewHolder webViewHolder) {
        mutableState.setValue(webViewHolder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ChatScreen$lambda$298(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$299(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$301(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$302(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$304$lambda$303(Context $appCtx, MutableState $htmlPreviewHolder$delegate, MutableState $htmlPreviewFallbackTitle$delegate, MutableState $htmlPreviewFullscreen$delegate, File file, String title) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(title, "title");
        String url = "file://" + file.getAbsolutePath();
        WebViewHolder existing = ChatScreen$lambda$295($htmlPreviewHolder$delegate);
        if (existing == null || !Intrinsics.areEqual(existing.getCurrentUrl(), url) || existing.isDead()) {
            if (existing != null) {
                existing.destroy();
            }
            Intrinsics.checkNotNull($appCtx);
            $htmlPreviewHolder$delegate.setValue(new WebViewHolder($appCtx, url));
        }
        $htmlPreviewFallbackTitle$delegate.setValue(title);
        ChatScreen$lambda$302($htmlPreviewFullscreen$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair<List<ImageGalleryItem>, Integer> ChatScreen$lambda$307(MutableState<Pair<List<ImageGalleryItem>, Integer>> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (Pair) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$308(MutableState<Pair<List<ImageGalleryItem>, Integer>> mutableState, Pair<? extends List<ImageGalleryItem>, Integer> pair) {
        mutableState.setValue(pair);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File ChatScreen$lambda$310(MutableState<File> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (File) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$311(MutableState<File> mutableState, File file) {
        mutableState.setValue(file);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InputAttachment ChatScreen$lambda$313(MutableState<InputAttachment> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (InputAttachment) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$314(MutableState<InputAttachment> mutableState, InputAttachment inputAttachment) {
        mutableState.setValue(inputAttachment);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit ChatScreen$lambda$316$lambda$315(ChatViewModel $viewModel, Context $context, Function2 $openHtmlPreview, Function1 $onPreviewAttachment, Function1 $onBrowseChatFolder, MutableState $previewImageGallery$delegate, MutableState $previewVideoFile$delegate, MutableState $previewUrl$delegate, String url) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(url, "url");
        ChatLinkAction action = ChatLinkResolver.INSTANCE.resolve(url, $viewModel.getCurrentSessionId(), $context);
        if (action instanceof ChatLinkAction.DeepLink) {
            ChatLinkResolver.INSTANCE.dispatchDeepLink($context, url);
        } else if (action instanceof ChatLinkAction.SandboxFile) {
            if (!((ChatLinkAction.SandboxFile) action).getItem().isImageFile()) {
                if (!((ChatLinkAction.SandboxFile) action).getItem().isVideoFile()) {
                    if (((ChatLinkAction.SandboxFile) action).getItem().isHtmlFile()) {
                        $openHtmlPreview.invoke(((ChatLinkAction.SandboxFile) action).getItem().getFile(), ((ChatLinkAction.SandboxFile) action).getItem().getName());
                    } else {
                        $onPreviewAttachment.invoke(((ChatLinkAction.SandboxFile) action).getItem());
                    }
                } else {
                    $previewVideoFile$delegate.setValue(((ChatLinkAction.SandboxFile) action).getItem().getFile());
                }
            } else {
                $previewImageGallery$delegate.setValue(TuplesKt.to(CollectionsKt.listOf(new ImageGalleryItem(((ChatLinkAction.SandboxFile) action).getItem().getFile(), ((ChatLinkAction.SandboxFile) action).getItem().getName())), 0));
            }
        } else if (action instanceof ChatLinkAction.SandboxFolder) {
            $onBrowseChatFolder.invoke(((ChatLinkAction.SandboxFolder) action).getLinuxPath());
        } else if (action instanceof ChatLinkAction.ExternalApp) {
            BrowserExternalSchemeHandler.INSTANCE.handle($context, ((ChatLinkAction.ExternalApp) action).getUrl(), BrowserExternalSchemeHandler.Origin.USER_INITIATED);
        } else {
            if (!(action instanceof ChatLinkAction.Web)) {
                throw new NoWhenBranchMatchedException();
            }
            $previewUrl$delegate.setValue(((ChatLinkAction.Web) action).getUrl());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Uri ChatScreen$lambda$317(State<? extends Uri> state) {
        Object thisObj$iv = state.getValue();
        return (Uri) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$318(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$328$lambda$327(Function1 $urlClickHandler, State $messages$delegate, Context $context, String $sessionId, MutableState $previewImageGallery$delegate, String tappedMessageId, String tappedUrl) {
        int i;
        int iIntValue;
        Intrinsics.checkNotNullParameter(tappedMessageId, "tappedMessageId");
        Intrinsics.checkNotNullParameter(tappedUrl, "tappedUrl");
        Regex imageRegex = new Regex("!\\[([^\\]]*)\\]\\(([^)\\s]+)\\)");
        List refs = new ArrayList();
        Iterator<ChatMessage> it = ChatScreen$lambda$28($messages$delegate).iterator();
        while (true) {
            String str = null;
            int i2 = 0;
            int i3 = 1;
            if (!it.hasNext()) {
                break;
            }
            ChatMessage msg = it.next();
            if (Intrinsics.areEqual(msg.getRole(), "assistant")) {
                String content = msg.getContent();
                if (!(content.length() == 0)) {
                    for (MatchResult m : Regex.findAll$default(imageRegex, content, 0, 2, (Object) null)) {
                        String alt = (String) CollectionsKt.getOrNull(m.getGroupValues(), i3);
                        if (alt == null) {
                            alt = "";
                        }
                        String src = (String) CollectionsKt.getOrNull(m.getGroupValues(), 2);
                        if (src == null) {
                            src = "";
                        }
                        if ((src.length() == 0 ? i3 : i2) == 0) {
                            String pathPart = StringsKt.substringBefore$default(StringsKt.substringBefore$default(src, '?', str, 2, str), '#', str, 2, str);
                            String ext = StringsKt.substringAfterLast(pathPart, '.', "").toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(ext, "toLowerCase(...)");
                            if (SetsKt.setOf(new String[]{"mp4", "mov", "avi", "mkv", "webm", "mp3", "wav", "aac", "flac", "ogg", "m4a"}).contains(ext)) {
                                i3 = 1;
                                i2 = 0;
                            } else {
                                String str2 = alt;
                                if (str2.length() == 0) {
                                    String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(pathPart, '/', str, 2, str);
                                    if (strSubstringAfterLast$default.length() == 0) {
                                        strSubstringAfterLast$default = src;
                                    }
                                    str2 = strSubstringAfterLast$default;
                                }
                                String title = str2;
                                refs.add(new Ref(msg.getId(), src, title));
                                i3 = 1;
                                i2 = 0;
                                imageRegex = imageRegex;
                                str = null;
                            }
                        } else {
                            str = null;
                        }
                    }
                }
            }
        }
        if (refs.isEmpty()) {
            $urlClickHandler.invoke(tappedUrl);
            return Unit.INSTANCE;
        }
        int index$iv = 0;
        Iterator it2 = refs.iterator();
        while (true) {
            i = -1;
            if (!it2.hasNext()) {
                index$iv = -1;
                break;
            }
            Object item$iv = it2.next();
            Ref it3 = (Ref) item$iv;
            if (Intrinsics.areEqual(it3.getMessageId(), tappedMessageId) && Intrinsics.areEqual(it3.getSource(), tappedUrl)) {
                break;
            }
            index$iv++;
        }
        Integer numValueOf = Integer.valueOf(index$iv);
        int it4 = numValueOf.intValue();
        int it5 = it4 >= 0 ? 1 : 0;
        if (it5 == 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            int index$iv2 = 0;
            for (Object item$iv2 : refs) {
                Ref it6 = (Ref) item$iv2;
                if (Intrinsics.areEqual(it6.getSource(), tappedUrl)) {
                    i = index$iv2;
                    break;
                }
                index$iv2++;
            }
            Integer numValueOf2 = Integer.valueOf(i);
            int it7 = numValueOf2.intValue();
            Integer num = it7 >= 0 ? numValueOf2 : null;
            iIntValue = num != null ? num.intValue() : 0;
        }
        int startIndex = iIntValue;
        List $this$map$iv = refs;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Ref ref = (Ref) item$iv$iv;
            File resolved = StreamingMarkdownTextKt.resolveMdMediaFile($context, ref.getSource(), $sessionId);
            destination$iv$iv.add(new ImageGalleryItem(resolved == null ? ref.getSource() : resolved, ref.getTitle()));
        }
        List items = (List) destination$iv$iv;
        $previewImageGallery$delegate.setValue(TuplesKt.to(items, Integer.valueOf(startIndex)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$330$lambda$329(ChatViewModel $viewModel, String msgId) {
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        $viewModel.toggleUsageCapsule(StringsKt.substringBefore$default(msgId, '#', (String) null, 2, (Object) null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50, reason: invalid class name */
    /* JADX INFO: compiled from: ChatScreen.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    static final class AnonymousClass50 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ State<List<InputAttachment>> $attachments$delegate;
        final /* synthetic */ State<List<ModelGroup>> $availableGroups$delegate;
        final /* synthetic */ ManagedActivityResultLauncher<String, Boolean> $cameraPermissionLauncher;
        final /* synthetic */ State<Boolean> $canResume$delegate;
        final /* synthetic */ float $chatInputFontScale;
        final /* synthetic */ ChatRepository $chatRepository;
        final /* synthetic */ ChatSearchController $chatSearch;
        final /* synthetic */ ChatScreenKt$ChatScreen$childScrollWatch$1$1 $childScrollWatch;
        final /* synthetic */ MutableState<String> $compactAboveTargetId$delegate;
        final /* synthetic */ State<ChatViewModel.CompactProgress> $compactProgress$delegate;
        final /* synthetic */ State<Boolean> $contentOverflows;
        final /* synthetic */ Context $context;
        final /* synthetic */ State<ContextUsage> $contextUsage$delegate;
        final /* synthetic */ State<ContextUsageHint> $contextUsageHint$delegate;
        final /* synthetic */ CoroutineScope $coroutineScope;
        final /* synthetic */ Function0<Boolean> $deferSendUntilVoiceFinished;
        final /* synthetic */ MutableState<String> $deleteFromHereTargetId$delegate;
        final /* synthetic */ MutableState<ChatSessionEntity> $editingSession$delegate;
        final /* synthetic */ Function1<Continuation<? super Boolean>, Object> $ensureMicPermissionFlow;
        final /* synthetic */ State<String> $error$delegate;
        final /* synthetic */ ManagedActivityResultLauncher<String[], List<Uri>> $filePickerLauncher;
        final /* synthetic */ MutableState<Map<String, Integer>> $flatRowIndexByKey;
        final /* synthetic */ FocusManager $focusManager;
        final /* synthetic */ State<Boolean> $hasOlderMessages$delegate;
        final /* synthetic */ MutableState<String> $htmlPreviewFallbackTitle$delegate;
        final /* synthetic */ MutableState<Boolean> $htmlPreviewFullscreen$delegate;
        final /* synthetic */ MutableState<WebViewHolder> $htmlPreviewHolder$delegate;
        final /* synthetic */ MutableState<TextFieldValue> $inputFieldValue$delegate;
        final /* synthetic */ FocusRequester $inputFocusRequester;
        final /* synthetic */ MutableState<Boolean> $inputFocused$delegate;
        final /* synthetic */ State<String> $inputText$delegate;
        final /* synthetic */ State<Boolean> $isNearBottom;
        final /* synthetic */ State<Boolean> $isStreaming$delegate;
        final /* synthetic */ boolean $isTwoPane;
        final /* synthetic */ MutableState<Boolean> $isUserDragging$delegate;
        final /* synthetic */ SoftwareKeyboardController $keyboardController;
        final /* synthetic */ MutableState<Long> $lastInterruptMs$delegate;
        final /* synthetic */ MutableState<String> $lastJumpedUserId$delegate;
        final /* synthetic */ MutableState<Long> $lastSendTimeMs$delegate;
        final /* synthetic */ MutableState<Long> $lastUserAppendMs$delegate;
        final /* synthetic */ Function0<Unit> $launchCamera;
        final /* synthetic */ LazyListState $listState;
        final /* synthetic */ MCPRepository $mcpRepository;
        final /* synthetic */ ManagedActivityResultLauncher<PickVisualMediaRequest, List<Uri>> $mediaPickerLauncher;
        final /* synthetic */ MemoryRepository $memoryRepository;
        final /* synthetic */ State<List<MemoryToolRecord>> $memoryToolRecords$delegate;
        final /* synthetic */ State<List<ChatMessage>> $messages$delegate;
        final /* synthetic */ State<String> $modelName$delegate;
        final /* synthetic */ MutableInteractionSource $modelPickerInteraction;
        final /* synthetic */ Function0<Unit> $noteSendForInputModePref;
        final /* synthetic */ OmegaChatHooks $omegaHooks;
        final /* synthetic */ Function0<Unit> $onBack;
        final /* synthetic */ Function0<Unit> $onBrowseChatFiles;
        final /* synthetic */ Function1<String, Unit> $onEditProviderClick;
        final /* synthetic */ Function0<Unit> $onModelGroupsClick;
        final /* synthetic */ Function1<String, Unit> $onMoveToSession;
        final /* synthetic */ Function0<Unit> $onNewChat;
        final /* synthetic */ Function1<String, Unit> $onOpenAgentTranscript;
        final /* synthetic */ Function0<Unit> $onOpenDrawer;
        final /* synthetic */ Function0<Unit> $onOpenTerminal;
        final /* synthetic */ Function1<String, Unit> $onOpenTerminalWithCommand;
        final /* synthetic */ Function1<FileItem, Unit> $onPreviewAttachment;
        final /* synthetic */ Function0<Unit> $onToggleSidebar;
        final /* synthetic */ Function1<String, Unit> $openSharePicker;
        final /* synthetic */ State<List<PastedText>> $pastedTexts$delegate;
        final /* synthetic */ Function1<String, Unit> $performSendOrEnqueue;
        final /* synthetic */ MutableState<Pair<List<ImageGalleryItem>, Integer>> $previewImageGallery$delegate;
        final /* synthetic */ MutableState<String> $previewUrl$delegate;
        final /* synthetic */ MutableState<File> $previewVideoFile$delegate;
        final /* synthetic */ State<String> $providerName$delegate;
        final /* synthetic */ ProviderRepository $providerRepository;
        final /* synthetic */ ReadingAnchor $readingAnchor;
        final /* synthetic */ Function0<Unit> $releaseComposerAfterSend;
        final /* synthetic */ Function0<Unit> $reopenModelPickerOnResume;
        final /* synthetic */ MutableState<List<RetryRecord>> $retrySheetSnapshot$delegate;
        final /* synthetic */ State<Set<String>> $revealedUsageIds$delegate;
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> $scrollToPreviousUserTurn;
        final /* synthetic */ State<String> $selectedGroupId$delegate;
        final /* synthetic */ State<String> $selectedGroupName$delegate;
        final /* synthetic */ MutableState<Offset> $sendSwipeLocation$delegate;
        final /* synthetic */ MutableState<Float> $sendSwipeProgress$delegate;
        final /* synthetic */ String $sessionId;
        final /* synthetic */ State<String> $sessionTitle$delegate;
        final /* synthetic */ MutableState<ChatShareRequest> $shareRequest$delegate;
        final /* synthetic */ MutableState<Boolean> $showAttachMenu$delegate;
        final /* synthetic */ State<Boolean> $showBrowserSheet$delegate;
        final /* synthetic */ MutableState<Boolean> $showChatMenu$delegate;
        final /* synthetic */ MutableState<Boolean> $showChatTitlePill$delegate;
        final /* synthetic */ MutableState<Boolean> $showClearChatDialog$delegate;
        final /* synthetic */ MutableState<Boolean> $showEnhancedCacheDialog$delegate;
        final /* synthetic */ MutableState<Boolean> $showMcpsSheet$delegate;
        final /* synthetic */ State<Boolean> $showMemorySheet$delegate;
        final /* synthetic */ MutableState<Boolean> $showModelPicker$delegate;
        final /* synthetic */ MutableState<Boolean> $showMoveSheet$delegate;
        final /* synthetic */ MutableState<Boolean> $showNewChatStopDialog$delegate;
        final /* synthetic */ MutableState<Boolean> $showSkillsSheet$delegate;
        final /* synthetic */ MutableState<Boolean> $showSpeedMenu$delegate;
        final /* synthetic */ MutableState<Boolean> $showThinkingLevelSheet$delegate;
        final /* synthetic */ MutableState<Boolean> $showTokenUsageSheet$delegate;
        final /* synthetic */ boolean $sidebarCollapsed;
        final /* synthetic */ SkillRepository $skillRepository;
        final /* synthetic */ SnackbarHostState $snackbarHostState;
        final /* synthetic */ float $swipeArmFraction;
        final /* synthetic */ float $swipeArrowHalfPx;
        final /* synthetic */ float $swipeHapticOffsetPx;
        final /* synthetic */ HapticFeedback $swipeHaptics;
        final /* synthetic */ float $swipeThresholdPx;
        final /* synthetic */ ChatToggleAnchor $toggleAnchor;
        final /* synthetic */ ToolFoldController $toolFold;
        final /* synthetic */ MutableState<Boolean> $toolPreviewEnabled$delegate;
        final /* synthetic */ Function4<String, Integer, Integer, Continuation<? super Unit>, Object> $tracedScrollToItem;
        final /* synthetic */ MutableState<Boolean> $userScrolledAway$delegate;
        final /* synthetic */ ChatViewModel $viewModel;
        final /* synthetic */ VoiceScreenItemsHolder $voiceScreenItems;
        final /* synthetic */ MutableState<Boolean> $voiceUsedSinceClear$delegate;
        final /* synthetic */ MutableState<InputAttachment> $webAppSheetTarget$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass50(ChatViewModel chatViewModel, MemoryRepository memoryRepository, SkillRepository skillRepository, String str, MCPRepository mCPRepository, ProviderRepository providerRepository, State<? extends List<ModelGroup>> state, Function0<Unit> function0, Function0<Unit> function1, Function1<? super String, Unit> function2, OmegaChatHooks omegaChatHooks, State<String> state2, State<String> state3, MutableState<Boolean> mutableState, CoroutineScope coroutineScope, MutableInteractionSource mutableInteractionSource, MutableState<Boolean> mutableState2, State<String> state4, MutableState<ChatSessionEntity> mutableState3, State<String> state5, State<String> state6, MutableState<Boolean> mutableState4, boolean z, Function0<Unit> function3, Function0<Unit> function4, Function0<Unit> function5, boolean z2, MutableState<Boolean> mutableState5, State<Boolean> state7, Function0<Unit> function6, Function1<? super String, Unit> function7, ChatSearchController chatSearchController, Function0<Unit> function8, Function0<Unit> function9, MutableState<Boolean> mutableState6, State<? extends List<ChatMessage>> state8, MutableState<Boolean> mutableState7, MutableState<Boolean> mutableState8, MutableState<Boolean> mutableState9, MutableState<Boolean> mutableState10, MutableState<Boolean> mutableState11, MutableState<Boolean> mutableState12, SnackbarHostState snackbarHostState, Context context, SoftwareKeyboardController softwareKeyboardController, FocusManager focusManager, ChatRepository chatRepository, State<String> state9, Function1<? super String, Unit> function10, MutableState<Boolean> mutableState13, State<Boolean> state10, Function4<? super String, ? super Integer, ? super Integer, ? super Continuation<? super Unit>, ? extends Object> function11, VoiceScreenItemsHolder voiceScreenItemsHolder, ToolFoldController toolFoldController, ChatToggleAnchor chatToggleAnchor, LazyListState lazyListState, MutableState<Map<String, Integer>> mutableState14, State<Boolean> state11, Function1<? super String, Unit> function12, Function1<? super String, Unit> function13, Function1<? super Continuation<? super Unit>, ? extends Object> function14, MutableState<Boolean> mutableState15, MutableState<Boolean> mutableState16, MutableState<Long> mutableState17, MutableState<Long> mutableState18, FocusRequester focusRequester, ChatScreenKt$ChatScreen$childScrollWatch$1$1 chatScreenKt$ChatScreen$childScrollWatch$1$1, ReadingAnchor readingAnchor, State<ChatViewModel.CompactProgress> state12, State<Boolean> state13, State<String> state14, Function1<? super FileItem, Unit> function15, MutableState<List<RetryRecord>> mutableState19, State<? extends Set<String>> state15, State<Boolean> state16, MutableState<String> mutableState20, MutableState<String> mutableState21, MutableState<String> mutableState22, float f, HapticFeedback hapticFeedback, Function1<? super String, Unit> function16, float f2, float f3, float f4, MutableState<TextFieldValue> mutableState23, State<? extends List<InputAttachment>> state17, MutableState<Float> mutableState24, MutableState<Offset> mutableState25, MutableState<Boolean> mutableState26, State<ContextUsage> state18, State<? extends List<PastedText>> state19, MutableState<Boolean> mutableState27, MutableState<Pair<List<ImageGalleryItem>, Integer>> mutableState28, MutableState<InputAttachment> mutableState29, Function1<? super Continuation<? super Boolean>, ? extends Object> function17, State<ContextUsageHint> state20, float f5, Function0<Boolean> function18, Function0<Unit> function19, Function0<Unit> function20, MutableState<Long> mutableState30, MutableState<Boolean> mutableState31, Function0<Unit> function21, ManagedActivityResultLauncher<String, Boolean> managedActivityResultLauncher, ManagedActivityResultLauncher<PickVisualMediaRequest, List<Uri>> managedActivityResultLauncher2, ManagedActivityResultLauncher<String[], List<Uri>> managedActivityResultLauncher3, MutableState<Boolean> mutableState32, MutableState<ChatShareRequest> mutableState33, State<Boolean> state21, State<Boolean> state22, State<? extends List<MemoryToolRecord>> state23, MutableState<String> mutableState34, MutableState<WebViewHolder> mutableState35, MutableState<String> mutableState36, MutableState<Boolean> mutableState37, MutableState<File> mutableState38) {
            this.$viewModel = chatViewModel;
            this.$memoryRepository = memoryRepository;
            this.$skillRepository = skillRepository;
            this.$sessionId = str;
            this.$mcpRepository = mCPRepository;
            this.$providerRepository = providerRepository;
            this.$availableGroups$delegate = state;
            this.$reopenModelPickerOnResume = function0;
            this.$onModelGroupsClick = function1;
            this.$onEditProviderClick = function2;
            this.$omegaHooks = omegaChatHooks;
            this.$selectedGroupName$delegate = state2;
            this.$modelName$delegate = state3;
            this.$showModelPicker$delegate = mutableState;
            this.$coroutineScope = coroutineScope;
            this.$modelPickerInteraction = mutableInteractionSource;
            this.$showChatTitlePill$delegate = mutableState2;
            this.$sessionTitle$delegate = state4;
            this.$editingSession$delegate = mutableState3;
            this.$selectedGroupId$delegate = state5;
            this.$providerName$delegate = state6;
            this.$showThinkingLevelSheet$delegate = mutableState4;
            this.$isTwoPane = z;
            this.$onOpenDrawer = function3;
            this.$onBack = function4;
            this.$onToggleSidebar = function5;
            this.$sidebarCollapsed = z2;
            this.$showChatMenu$delegate = mutableState5;
            this.$isStreaming$delegate = state7;
            this.$onNewChat = function6;
            this.$openSharePicker = function7;
            this.$chatSearch = chatSearchController;
            this.$onOpenTerminal = function8;
            this.$onBrowseChatFiles = function9;
            this.$showNewChatStopDialog$delegate = mutableState6;
            this.$messages$delegate = state8;
            this.$showClearChatDialog$delegate = mutableState7;
            this.$showSkillsSheet$delegate = mutableState8;
            this.$showMcpsSheet$delegate = mutableState9;
            this.$showTokenUsageSheet$delegate = mutableState10;
            this.$showEnhancedCacheDialog$delegate = mutableState11;
            this.$showSpeedMenu$delegate = mutableState12;
            this.$snackbarHostState = snackbarHostState;
            this.$context = context;
            this.$keyboardController = softwareKeyboardController;
            this.$focusManager = focusManager;
            this.$chatRepository = chatRepository;
            this.$inputText$delegate = state9;
            this.$onMoveToSession = function10;
            this.$isUserDragging$delegate = mutableState13;
            this.$isNearBottom = state10;
            this.$tracedScrollToItem = function11;
            this.$voiceScreenItems = voiceScreenItemsHolder;
            this.$toolFold = toolFoldController;
            this.$toggleAnchor = chatToggleAnchor;
            this.$listState = lazyListState;
            this.$flatRowIndexByKey = mutableState14;
            this.$contentOverflows = state11;
            this.$onOpenTerminalWithCommand = function12;
            this.$onOpenAgentTranscript = function13;
            this.$scrollToPreviousUserTurn = function14;
            this.$toolPreviewEnabled$delegate = mutableState15;
            this.$userScrolledAway$delegate = mutableState16;
            this.$lastUserAppendMs$delegate = mutableState17;
            this.$lastInterruptMs$delegate = mutableState18;
            this.$inputFocusRequester = focusRequester;
            this.$childScrollWatch = chatScreenKt$ChatScreen$childScrollWatch$1$1;
            this.$readingAnchor = readingAnchor;
            this.$compactProgress$delegate = state12;
            this.$canResume$delegate = state13;
            this.$error$delegate = state14;
            this.$onPreviewAttachment = function15;
            this.$retrySheetSnapshot$delegate = mutableState19;
            this.$revealedUsageIds$delegate = state15;
            this.$hasOlderMessages$delegate = state16;
            this.$deleteFromHereTargetId$delegate = mutableState20;
            this.$compactAboveTargetId$delegate = mutableState21;
            this.$lastJumpedUserId$delegate = mutableState22;
            this.$swipeThresholdPx = f;
            this.$swipeHaptics = hapticFeedback;
            this.$performSendOrEnqueue = function16;
            this.$swipeArmFraction = f2;
            this.$swipeHapticOffsetPx = f3;
            this.$swipeArrowHalfPx = f4;
            this.$inputFieldValue$delegate = mutableState23;
            this.$attachments$delegate = state17;
            this.$sendSwipeProgress$delegate = mutableState24;
            this.$sendSwipeLocation$delegate = mutableState25;
            this.$inputFocused$delegate = mutableState26;
            this.$contextUsage$delegate = state18;
            this.$pastedTexts$delegate = state19;
            this.$showMoveSheet$delegate = mutableState27;
            this.$previewImageGallery$delegate = mutableState28;
            this.$webAppSheetTarget$delegate = mutableState29;
            this.$ensureMicPermissionFlow = function17;
            this.$contextUsageHint$delegate = state20;
            this.$chatInputFontScale = f5;
            this.$deferSendUntilVoiceFinished = function18;
            this.$releaseComposerAfterSend = function19;
            this.$noteSendForInputModePref = function20;
            this.$lastSendTimeMs$delegate = mutableState30;
            this.$showAttachMenu$delegate = mutableState31;
            this.$launchCamera = function21;
            this.$cameraPermissionLauncher = managedActivityResultLauncher;
            this.$mediaPickerLauncher = managedActivityResultLauncher2;
            this.$filePickerLauncher = managedActivityResultLauncher3;
            this.$voiceUsedSinceClear$delegate = mutableState32;
            this.$shareRequest$delegate = mutableState33;
            this.$showBrowserSheet$delegate = state21;
            this.$showMemorySheet$delegate = state22;
            this.$memoryToolRecords$delegate = state23;
            this.$previewUrl$delegate = mutableState34;
            this.$htmlPreviewHolder$delegate = mutableState35;
            this.$htmlPreviewFallbackTitle$delegate = mutableState36;
            this.$htmlPreviewFullscreen$delegate = mutableState37;
            this.$previewVideoFile$delegate = mutableState38;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            int i;
            int i2;
            String str;
            String str2;
            Object obj;
            final MutableState pendingNonTextSelection$delegate;
            ComposerKt.sourceInformation($composer, "C2977@172175L7,2985@172670L53720,3803@226415L154,3804@226603L307461,2978@172187L361877,*8659@545544L28,8652@545260L323:ChatScreen.kt#6dln9g");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1642597731, $changed, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous> (ChatScreen.kt:2977)");
                }
                CompositionLocal this_$iv = ThemeKt.getLocalMibotActive();
                ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = $composer.consume(this_$iv);
                ComposerKt.sourceInformationMarkerEnd($composer);
                boolean mibotChatOn = ((Boolean) objConsume).booleanValue();
                $composer.startReplaceGroup(-1593838385);
                ComposerKt.sourceInformation($composer, "2979@172291L10");
                long j = mibotChatOn ? Color.Companion.getTransparent-0d7_KjU() : ChatColorsKt.getChatColors($composer, 0).getBackground-0d7_KjU();
                $composer.endReplaceGroup();
                WindowInsets windowInsetsWindowInsets$default = WindowInsetsKt.WindowInsets$default(0, 0, 0, 0, 14, (Object) null);
                Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(554452775, true, new AnonymousClass1(this.$omegaHooks, this.$viewModel, this.$selectedGroupName$delegate, this.$modelName$delegate, this.$showModelPicker$delegate, mibotChatOn, this.$coroutineScope, this.$modelPickerInteraction, this.$showChatTitlePill$delegate, this.$sessionTitle$delegate, this.$editingSession$delegate, this.$providerRepository, this.$selectedGroupId$delegate, this.$availableGroups$delegate, this.$providerName$delegate, this.$showThinkingLevelSheet$delegate, this.$isTwoPane, this.$onOpenDrawer, this.$onBack, this.$onToggleSidebar, this.$sidebarCollapsed, this.$showChatMenu$delegate, this.$isStreaming$delegate, this.$onNewChat, this.$openSharePicker, this.$chatSearch, this.$onOpenTerminal, this.$onBrowseChatFiles, this.$skillRepository, this.$mcpRepository, this.$memoryRepository, this.$showNewChatStopDialog$delegate, this.$messages$delegate, this.$showClearChatDialog$delegate, this.$showSkillsSheet$delegate, this.$showMcpsSheet$delegate, this.$showTokenUsageSheet$delegate, this.$showEnhancedCacheDialog$delegate, this.$showSpeedMenu$delegate), $composer, 54);
                final SnackbarHostState snackbarHostState = this.$snackbarHostState;
                final OmegaChatHooks omegaChatHooks = this.$omegaHooks;
                ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, function2RememberComposableLambda, (Function2) null, ComposableLambdaKt.rememberComposableLambda(-1919263319, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt.ChatScreen.50.2
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C3803@226449L118,3803@226417L150:ChatScreen.kt#6dln9g");
                        if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                            $composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1919263319, $changed2, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous> (ChatScreen.kt:3803)");
                        }
                        SnackbarHostState snackbarHostState2 = snackbarHostState;
                        final OmegaChatHooks omegaChatHooks2 = omegaChatHooks;
                        SnackbarHostKt.SnackbarHost(snackbarHostState2, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-1455560650, true, new Function3<SnackbarData, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt.ChatScreen.50.2.1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                invoke((SnackbarData) p1, (Composer) p2, ((Number) p3).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(SnackbarData data, Composer $composer3, int $changed3) {
                                Intrinsics.checkNotNullParameter(data, "data");
                                ComposerKt.sourceInformation($composer3, "C:ChatScreen.kt#6dln9g");
                                int $dirty = $changed3;
                                if (($changed3 & 6) == 0) {
                                    $dirty |= $composer3.changed(data) ? 4 : 2;
                                }
                                int $dirty2 = $dirty;
                                if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
                                    $composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1455560650, $dirty2, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:3803)");
                                }
                                if (omegaChatHooks2 != null) {
                                    $composer3.startReplaceGroup(401171366);
                                    ComposerKt.sourceInformation($composer3, "3803@226499L19");
                                    OmegaPolish107Kt.OmegaSnackbar(data, $composer3, $dirty2 & 14);
                                    $composer3.endReplaceGroup();
                                } else {
                                    $composer3.startReplaceGroup(401173025);
                                    ComposerKt.sourceInformation($composer3, "3803@226551L14");
                                    SnackbarKt.Snackbar-sDKtq54(data, (Modifier) null, false, (Shape) null, 0L, 0L, 0L, 0L, 0L, $composer3, $dirty2 & 14, 510);
                                    $composer3.endReplaceGroup();
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer2, 54), $composer2, 390, 2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer, 54), (Function2) null, 0, j, 0L, windowInsetsWindowInsets$default, ComposableLambdaKt.rememberComposableLambda(600225714, true, new AnonymousClass3(mibotChatOn, this.$context, this.$keyboardController, this.$focusManager, this.$omegaHooks, this.$sessionId, this.$chatRepository, this.$inputText$delegate, this.$viewModel, this.$onMoveToSession, this.$openSharePicker, this.$onNewChat, this.$isUserDragging$delegate, this.$isNearBottom, this.$tracedScrollToItem, this.$voiceScreenItems, this.$messages$delegate, this.$toolFold, this.$chatSearch, this.$toggleAnchor, this.$listState, this.$flatRowIndexByKey, this.$contentOverflows, this.$onEditProviderClick, this.$onOpenTerminalWithCommand, this.$onOpenAgentTranscript, this.$coroutineScope, this.$scrollToPreviousUserTurn, this.$toolPreviewEnabled$delegate, this.$userScrolledAway$delegate, this.$lastUserAppendMs$delegate, this.$lastInterruptMs$delegate, this.$isStreaming$delegate, this.$inputFocusRequester, this.$childScrollWatch, this.$readingAnchor, this.$compactProgress$delegate, this.$canResume$delegate, this.$error$delegate, this.$onPreviewAttachment, this.$retrySheetSnapshot$delegate, this.$revealedUsageIds$delegate, this.$hasOlderMessages$delegate, this.$deleteFromHereTargetId$delegate, this.$compactAboveTargetId$delegate, this.$lastJumpedUserId$delegate, this.$editingSession$delegate, this.$swipeThresholdPx, this.$swipeHaptics, this.$performSendOrEnqueue, this.$swipeArmFraction, this.$swipeHapticOffsetPx, this.$swipeArrowHalfPx, this.$inputFieldValue$delegate, this.$attachments$delegate, this.$sendSwipeProgress$delegate, this.$sendSwipeLocation$delegate, this.$inputFocused$delegate, this.$contextUsage$delegate, this.$pastedTexts$delegate, this.$showMoveSheet$delegate, this.$previewImageGallery$delegate, this.$webAppSheetTarget$delegate, this.$providerRepository, this.$ensureMicPermissionFlow, this.$contextUsageHint$delegate, this.$chatInputFontScale, this.$deferSendUntilVoiceFinished, this.$releaseComposerAfterSend, this.$noteSendForInputModePref, this.$lastSendTimeMs$delegate, this.$showAttachMenu$delegate, this.$launchCamera, this.$cameraPermissionLauncher, this.$mediaPickerLauncher, this.$filePickerLauncher, this.$showThinkingLevelSheet$delegate, this.$voiceUsedSinceClear$delegate, this.$showClearChatDialog$delegate, this.$shareRequest$delegate, this.$showNewChatStopDialog$delegate, this.$showEnhancedCacheDialog$delegate), $composer, 54), $composer, 805309488, 181);
                $composer.startReplaceGroup(-1582258273);
                ComposerKt.sourceInformation($composer, "8394@534216L35,8392@534130L132");
                if (!ChatScreenKt.ChatScreen$lambda$50(this.$showBrowserSheet$delegate)) {
                    i = 0;
                } else {
                    BrowserTabPool browserTabPool = this.$viewModel.getBrowserTabPool();
                    $composer.startReplaceGroup(-1582254632);
                    ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                    boolean invalid$iv = $composer.changedInstance(this.$viewModel);
                    final ChatViewModel chatViewModel = this.$viewModel;
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return ChatScreenKt.AnonymousClass50.invoke$lambda$1$lambda$0(chatViewModel);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    i = 0;
                    BrowserSheetKt.BrowserSheet(browserTabPool, (Function0) it$iv, $composer, 0);
                }
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(-1582251372);
                ComposerKt.sourceInformation($composer, "8402@534425L31,8400@534349L118");
                if (ChatScreenKt.ChatScreen$lambda$133(this.$showTokenUsageSheet$delegate)) {
                    ChatViewModel chatViewModel2 = this.$viewModel;
                    $composer.startReplaceGroup(-1582247948);
                    ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                    final MutableState<Boolean> mutableState = this.$showTokenUsageSheet$delegate;
                    Object it$iv2 = $composer.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$$ExternalSyntheticLambda2
                            public final Object invoke() {
                                return ChatScreenKt.AnonymousClass50.invoke$lambda$3$lambda$2(mutableState);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer.endReplaceGroup();
                    TokenUsageSheetKt.TokenUsageSheet(chatViewModel2, (Function0) it$iv2, $composer, 48);
                }
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(-1582244954);
                ComposerKt.sourceInformation($composer, "8411@534703L34,8412@534768L50,8413@534847L75,8408@534565L368");
                if (ChatScreenKt.ChatScreen$lambda$51(this.$showMemorySheet$delegate) && this.$memoryRepository != null) {
                    MemoryRepository memoryRepository = this.$memoryRepository;
                    List listChatScreen$lambda$52 = ChatScreenKt.ChatScreen$lambda$52(this.$memoryToolRecords$delegate);
                    $composer.startReplaceGroup(-1582239049);
                    ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                    boolean invalid$iv2 = $composer.changedInstance(this.$viewModel);
                    final ChatViewModel chatViewModel3 = this.$viewModel;
                    Object it$iv3 = $composer.rememberedValue();
                    if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$$ExternalSyntheticLambda7
                            public final Object invoke() {
                                return ChatScreenKt.AnonymousClass50.invoke$lambda$5$lambda$4(chatViewModel3);
                            }
                        };
                        $composer.updateRememberedValue(value$iv3);
                        it$iv3 = value$iv3;
                    }
                    Function0 function0 = (Function0) it$iv3;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(-1582236953);
                    ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                    boolean invalid$iv3 = $composer.changedInstance(this.$viewModel);
                    final ChatViewModel chatViewModel4 = this.$viewModel;
                    Object it$iv4 = $composer.rememberedValue();
                    if (invalid$iv3 || it$iv4 == Composer.Companion.getEmpty()) {
                        Object value$iv4 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$$ExternalSyntheticLambda8
                            public final Object invoke(Object obj2) {
                                return ChatScreenKt.AnonymousClass50.invoke$lambda$7$lambda$6(chatViewModel4, (MemoryToolRecord) obj2);
                            }
                        };
                        $composer.updateRememberedValue(value$iv4);
                        it$iv4 = value$iv4;
                    }
                    Function1 function1 = (Function1) it$iv4;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(-1582234400);
                    ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                    boolean invalid$iv4 = $composer.changedInstance(this.$viewModel);
                    final ChatViewModel chatViewModel5 = this.$viewModel;
                    Object it$iv5 = $composer.rememberedValue();
                    if (invalid$iv4 || it$iv5 == Composer.Companion.getEmpty()) {
                        Object value$iv5 = new Function2() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$$ExternalSyntheticLambda9
                            public final Object invoke(Object obj2, Object obj3) {
                                return ChatScreenKt.AnonymousClass50.invoke$lambda$9$lambda$8(chatViewModel5, (MemoryToolRecord) obj2, (String) obj3);
                            }
                        };
                        $composer.updateRememberedValue(value$iv5);
                        it$iv5 = value$iv5;
                    }
                    $composer.endReplaceGroup();
                    SessionMemorySheetKt.SessionMemorySheet(memoryRepository, listChatScreen$lambda$52, function0, function1, (Function2) it$iv5, $composer, 0);
                }
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(-1582229991);
                ComposerKt.sourceInformation($composer, "8422@535164L27,8419@535038L164");
                if (ChatScreenKt.ChatScreen$lambda$127(this.$showSkillsSheet$delegate) && this.$skillRepository != null) {
                    String str3 = this.$sessionId;
                    SkillRepository skillRepository = this.$skillRepository;
                    $composer.startReplaceGroup(-1582224304);
                    ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                    final MutableState<Boolean> mutableState2 = this.$showSkillsSheet$delegate;
                    Object it$iv6 = $composer.rememberedValue();
                    if (it$iv6 == Composer.Companion.getEmpty()) {
                        Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$$ExternalSyntheticLambda10
                            public final Object invoke() {
                                return ChatScreenKt.AnonymousClass50.invoke$lambda$11$lambda$10(mutableState2);
                            }
                        };
                        $composer.updateRememberedValue(value$iv6);
                        it$iv6 = value$iv6;
                    }
                    $composer.endReplaceGroup();
                    SessionSkillsSheetKt.SessionSkillsSheet(str3, skillRepository, (Function0) it$iv6, $composer, 384);
                }
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(-1582220659);
                ComposerKt.sourceInformation($composer, "8431@535446L25,8428@535326L156");
                if (ChatScreenKt.ChatScreen$lambda$130(this.$showMcpsSheet$delegate) && this.$mcpRepository != null) {
                    String str4 = this.$sessionId;
                    MCPRepository mCPRepository = this.$mcpRepository;
                    $composer.startReplaceGroup(-1582215282);
                    ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                    final MutableState<Boolean> mutableState3 = this.$showMcpsSheet$delegate;
                    Object it$iv7 = $composer.rememberedValue();
                    if (it$iv7 == Composer.Companion.getEmpty()) {
                        Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$$ExternalSyntheticLambda12
                            public final Object invoke() {
                                return ChatScreenKt.AnonymousClass50.invoke$lambda$13$lambda$12(mutableState3);
                            }
                        };
                        $composer.updateRememberedValue(value$iv7);
                        it$iv7 = value$iv7;
                    }
                    $composer.endReplaceGroup();
                    SessionMcpsSheetKt.SessionMcpsSheet(str4, mCPRepository, (Function0) it$iv7, $composer, 384);
                }
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(-1582205941);
                ComposerKt.sourceInformation($composer, "8439@535814L16,8443@535996L121,8447@536143L34,8440@535839L349");
                if (ChatScreenKt.ChatScreen$lambda$115(this.$showThinkingLevelSheet$delegate)) {
                    State currentThinkingLevel$delegate = SnapshotStateKt.collectAsState(this.$viewModel.getThinkingLevel(), (CoroutineContext) null, $composer, i, 1);
                    ThinkingLevel thinkingLevelInvoke$lambda$14 = invoke$lambda$14(currentThinkingLevel$delegate);
                    List<ThinkingLevel> availableThinkingLevels = this.$viewModel.getAvailableThinkingLevels();
                    $composer.startReplaceGroup(-1582197586);
                    ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                    boolean invalid$iv5 = $composer.changedInstance(this.$viewModel);
                    final ChatViewModel chatViewModel6 = this.$viewModel;
                    final MutableState<Boolean> mutableState4 = this.$showThinkingLevelSheet$delegate;
                    Object it$iv8 = $composer.rememberedValue();
                    if (invalid$iv5 || it$iv8 == Composer.Companion.getEmpty()) {
                        Object value$iv8 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$$ExternalSyntheticLambda13
                            public final Object invoke(Object obj2) {
                                return ChatScreenKt.AnonymousClass50.invoke$lambda$16$lambda$15(chatViewModel6, mutableState4, (ThinkingLevel) obj2);
                            }
                        };
                        $composer.updateRememberedValue(value$iv8);
                        it$iv8 = value$iv8;
                    }
                    Function1 function2 = (Function1) it$iv8;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(-1582192969);
                    ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                    final MutableState<Boolean> mutableState5 = this.$showThinkingLevelSheet$delegate;
                    Object it$iv9 = $composer.rememberedValue();
                    if (it$iv9 == Composer.Companion.getEmpty()) {
                        Object value$iv9 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$$ExternalSyntheticLambda14
                            public final Object invoke() {
                                return ChatScreenKt.AnonymousClass50.invoke$lambda$18$lambda$17(mutableState5);
                            }
                        };
                        $composer.updateRememberedValue(value$iv9);
                        it$iv9 = value$iv9;
                    }
                    $composer.endReplaceGroup();
                    ChatScreenKt.ThinkingLevelSheet(thinkingLevelInvoke$lambda$14, availableThinkingLevels, function2, (Function0) it$iv9, $composer, 3072);
                }
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(-1582184485);
                ComposerKt.sourceInformation($composer, "8453@536304L16,8454@536374L16,8461@536781L79,8464@536893L52,8465@536978L52,8466@537063L52,8486@537945L700,8501@538680L658,8516@539368L587,8530@539981L27,8534@540264L136,8539@540431L161,8479@537623L2980,*8549@540780L60,8550@540865L230,8556@541127L65,8557@541224L67,8548@540720L34,8558@541321L519,8547@540667L1188");
                if (ChatScreenKt.ChatScreen$lambda$105(this.$showModelPicker$delegate)) {
                    final State config$delegate = SnapshotStateKt.collectAsState(this.$providerRepository.getConfig(), (CoroutineContext) null, $composer, i, 1);
                    State activeEntryId$delegate = SnapshotStateKt.collectAsState(this.$viewModel.getActiveEntryId(), (CoroutineContext) null, $composer, i, 1);
                    $composer.startReplaceGroup(-1582172508);
                    ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                    Object it$iv10 = $composer.rememberedValue();
                    if (it$iv10 == Composer.Companion.getEmpty()) {
                        obj = null;
                        Object value$iv10 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer.updateRememberedValue(value$iv10);
                        it$iv10 = value$iv10;
                    } else {
                        obj = null;
                    }
                    final MutableState pendingNonTextSelection$delegate2 = (MutableState) it$iv10;
                    $composer.endReplaceGroup();
                    final String resolveImageLabel = StringResources_androidKt.stringResource(R.string.model_picker_modality_image, $composer, i);
                    final String resolveAudioLabel = StringResources_androidKt.stringResource(R.string.model_picker_modality_audio, $composer, i);
                    final String resolveVideoLabel = StringResources_androidKt.stringResource(R.string.model_picker_modality_video, $composer, i);
                    List listChatScreen$lambda$48 = ChatScreenKt.ChatScreen$lambda$48(this.$availableGroups$delegate);
                    String strChatScreen$lambda$49 = ChatScreenKt.ChatScreen$lambda$49(this.$selectedGroupId$delegate);
                    String strInvoke$lambda$20 = invoke$lambda$20(activeEntryId$delegate);
                    String defaultPrimaryGroupId = invoke$lambda$19(config$delegate).getDefaultPrimaryGroupId();
                    ProviderConfig providerConfigInvoke$lambda$19 = invoke$lambda$19(config$delegate);
                    ProviderRepository providerRepository = this.$providerRepository;
                    $composer.startReplaceGroup(-1582134639);
                    ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                    boolean invalid$iv6 = $composer.changed(this.$availableGroups$delegate) | $composer.changedInstance(this.$viewModel);
                    final ChatViewModel chatViewModel7 = this.$viewModel;
                    final State<List<ModelGroup>> state = this.$availableGroups$delegate;
                    final MutableState<Boolean> mutableState6 = this.$showModelPicker$delegate;
                    Object value$iv11 = $composer.rememberedValue();
                    if (invalid$iv6 || value$iv11 == Composer.Companion.getEmpty()) {
                        value$iv11 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$$ExternalSyntheticLambda15
                            public final Object invoke(Object obj2) {
                                return ChatScreenKt.AnonymousClass50.invoke$lambda$29$lambda$28(chatViewModel7, state, config$delegate, resolveImageLabel, resolveAudioLabel, resolveVideoLabel, pendingNonTextSelection$delegate2, mutableState6, (String) obj2);
                            }
                        };
                        $composer.updateRememberedValue(value$iv11);
                    }
                    Function1 function3 = (Function1) value$iv11;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(-1582111161);
                    ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                    boolean invalid$iv7 = $composer.changed(config$delegate) | $composer.changedInstance(this.$viewModel);
                    final ChatViewModel chatViewModel8 = this.$viewModel;
                    final MutableState<Boolean> mutableState7 = this.$showModelPicker$delegate;
                    Object value$iv12 = $composer.rememberedValue();
                    if (invalid$iv7 || value$iv12 == Composer.Companion.getEmpty()) {
                        value$iv12 = new Function2() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$$ExternalSyntheticLambda11
                            public final Object invoke(Object obj2, Object obj3) {
                                return ChatScreenKt.AnonymousClass50.invoke$lambda$32$lambda$31(chatViewModel8, config$delegate, resolveImageLabel, resolveAudioLabel, resolveVideoLabel, pendingNonTextSelection$delegate2, mutableState7, (String) obj2, (String) obj3);
                            }
                        };
                        $composer.updateRememberedValue(value$iv12);
                    }
                    Function2 function4 = (Function2) value$iv12;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(-1582089216);
                    ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                    boolean invalid$iv8 = $composer.changed(config$delegate) | $composer.changedInstance(this.$viewModel);
                    final ChatViewModel chatViewModel9 = this.$viewModel;
                    final MutableState<Boolean> mutableState8 = this.$showModelPicker$delegate;
                    Object value$iv13 = $composer.rememberedValue();
                    if (invalid$iv8 || value$iv13 == Composer.Companion.getEmpty()) {
                        value$iv13 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$$ExternalSyntheticLambda16
                            public final Object invoke(Object obj2) {
                                return ChatScreenKt.AnonymousClass50.invoke$lambda$35$lambda$34(chatViewModel9, config$delegate, resolveImageLabel, resolveAudioLabel, resolveVideoLabel, pendingNonTextSelection$delegate2, mutableState8, (String) obj2);
                            }
                        };
                        $composer.updateRememberedValue(value$iv13);
                    }
                    Function1 function5 = (Function1) value$iv13;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(-1582070160);
                    ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                    final MutableState<Boolean> mutableState9 = this.$showModelPicker$delegate;
                    Object it$iv11 = $composer.rememberedValue();
                    if (it$iv11 == Composer.Companion.getEmpty()) {
                        Object value$iv14 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$$ExternalSyntheticLambda17
                            public final Object invoke() {
                                return ChatScreenKt.AnonymousClass50.invoke$lambda$37$lambda$36(mutableState9);
                            }
                        };
                        $composer.updateRememberedValue(value$iv14);
                        it$iv11 = value$iv14;
                    }
                    Function0 function6 = (Function0) it$iv11;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(-1582060995);
                    ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                    boolean invalid$iv9 = $composer.changed(this.$reopenModelPickerOnResume) | $composer.changed(this.$onModelGroupsClick);
                    final Function0<Unit> function7 = this.$reopenModelPickerOnResume;
                    final Function0<Unit> function8 = this.$onModelGroupsClick;
                    final MutableState<Boolean> mutableState10 = this.$showModelPicker$delegate;
                    Object it$iv12 = $composer.rememberedValue();
                    if (invalid$iv9 || it$iv12 == Composer.Companion.getEmpty()) {
                        Object value$iv15 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$$ExternalSyntheticLambda18
                            public final Object invoke() {
                                return ChatScreenKt.AnonymousClass50.invoke$lambda$39$lambda$38(function7, function8, mutableState10);
                            }
                        };
                        $composer.updateRememberedValue(value$iv15);
                        it$iv12 = value$iv15;
                    }
                    Function0 function9 = (Function0) it$iv12;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(-1582055626);
                    ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                    boolean invalid$iv10 = $composer.changed(this.$reopenModelPickerOnResume) | $composer.changed(this.$onEditProviderClick);
                    final Function0<Unit> function10 = this.$reopenModelPickerOnResume;
                    final Function1<String, Unit> function11 = this.$onEditProviderClick;
                    final MutableState<Boolean> mutableState11 = this.$showModelPicker$delegate;
                    Object it$iv13 = $composer.rememberedValue();
                    if (invalid$iv10 || it$iv13 == Composer.Companion.getEmpty()) {
                        Object value$iv16 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$$ExternalSyntheticLambda19
                            public final Object invoke(Object obj2) {
                                return ChatScreenKt.AnonymousClass50.invoke$lambda$41$lambda$40(function10, function11, mutableState11, (String) obj2);
                            }
                        };
                        $composer.updateRememberedValue(value$iv16);
                        it$iv13 = value$iv16;
                    }
                    $composer.endReplaceGroup();
                    ChatModelPickerSheetKt.ModelPickerSheet(listChatScreen$lambda$48, strChatScreen$lambda$49, strInvoke$lambda$20, defaultPrimaryGroupId, providerConfigInvoke$lambda$19, providerRepository, function3, function4, function5, function6, function9, (Function1) it$iv13, $composer, 805306368, 0, 0);
                    final PendingNonTextSelection pending = invoke$lambda$22(pendingNonTextSelection$delegate2);
                    if (pending == null) {
                        str = "CC(remember):ChatScreen.kt#9igjgp";
                        i2 = 0;
                    } else {
                        final ChatViewModel chatViewModel10 = this.$viewModel;
                        final MutableState<Boolean> mutableState12 = this.$showModelPicker$delegate;
                        String strStringResource = StringResources_androidKt.stringResource(R.string.model_picker_non_text_warning_title, $composer, 0);
                        String strStringResource2 = StringResources_androidKt.stringResource(R.string.model_picker_non_text_warning_body, new Object[]{pending.getModelDisplayName(), pending.getModalityLabel(), pending.getModalityLabel()}, $composer, 0);
                        String strStringResource3 = StringResources_androidKt.stringResource(R.string.model_picker_non_text_warning_use_anyway, $composer, 0);
                        String strStringResource4 = StringResources_androidKt.stringResource(R.string.model_picker_non_text_warning_choose_other, $composer, 0);
                        $composer.startReplaceGroup(-1688814250);
                        ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                        Object it$iv14 = $composer.rememberedValue();
                        if (it$iv14 == Composer.Companion.getEmpty()) {
                            pendingNonTextSelection$delegate = pendingNonTextSelection$delegate2;
                            Object value$iv17 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$$ExternalSyntheticLambda20
                                public final Object invoke() {
                                    return ChatScreenKt.AnonymousClass50.invoke$lambda$46$lambda$43$lambda$42(pendingNonTextSelection$delegate);
                                }
                            };
                            $composer.updateRememberedValue(value$iv17);
                            it$iv14 = value$iv17;
                        } else {
                            pendingNonTextSelection$delegate = pendingNonTextSelection$delegate2;
                        }
                        Function0 function12 = (Function0) it$iv14;
                        $composer.endReplaceGroup();
                        $composer.startReplaceGroup(-1688794533);
                        ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                        boolean invalid$iv11 = $composer.changed(pending) | $composer.changedInstance(chatViewModel10);
                        Object it$iv15 = $composer.rememberedValue();
                        if (invalid$iv11 || it$iv15 == Composer.Companion.getEmpty()) {
                            Object value$iv18 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$$ExternalSyntheticLambda21
                                public final Object invoke() {
                                    return ChatScreenKt.AnonymousClass50.invoke$lambda$46$lambda$45$lambda$44(pending, chatViewModel10, pendingNonTextSelection$delegate, mutableState12);
                                }
                            };
                            $composer.updateRememberedValue(value$iv18);
                            it$iv15 = value$iv18;
                        }
                        $composer.endReplaceGroup();
                        str = "CC(remember):ChatScreen.kt#9igjgp";
                        i2 = 0;
                        MinisAlertDialogKt.MinisAlertDialog-dbPd8LY(function12, strStringResource, strStringResource3, (Function0) it$iv15, strStringResource2, strStringResource4, false, (Function0) null, (String) null, (Function0) null, (Color) null, $composer, 6, 0, 1984);
                        Unit unit = Unit.INSTANCE;
                        Unit unit2 = Unit.INSTANCE;
                    }
                } else {
                    i2 = i;
                    str = "CC(remember):ChatScreen.kt#9igjgp";
                }
                $composer.endReplaceGroup();
                String url = ChatScreenKt.ChatScreen$lambda$292(this.$previewUrl$delegate);
                $composer.startReplaceGroup(-1582002064);
                ComposerKt.sourceInformation($composer, "*8579@542222L21,8577@542158L96");
                if (url == null) {
                    str2 = str;
                } else {
                    final MutableState<String> mutableState13 = this.$previewUrl$delegate;
                    $composer.startReplaceGroup(-1688766199);
                    str2 = str;
                    ComposerKt.sourceInformation($composer, str2);
                    Object it$iv16 = $composer.rememberedValue();
                    if (it$iv16 == Composer.Companion.getEmpty()) {
                        Object value$iv19 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$$ExternalSyntheticLambda22
                            public final Object invoke() {
                                return ChatScreenKt.AnonymousClass50.invoke$lambda$49$lambda$48$lambda$47(mutableState13);
                            }
                        };
                        $composer.updateRememberedValue(value$iv19);
                        it$iv16 = value$iv19;
                    }
                    $composer.endReplaceGroup();
                    UrlPreviewSheetKt.UrlPreviewSheet(url, (Function0) it$iv16, $composer, 48);
                    Unit unit3 = Unit.INSTANCE;
                    Unit unit4 = Unit.INSTANCE;
                }
                $composer.endReplaceGroup();
                final WebViewHolder holder = ChatScreenKt.ChatScreen$lambda$295(this.$htmlPreviewHolder$delegate);
                $composer.startReplaceGroup(-1581988419);
                ComposerKt.sourceInformation($composer, "*8587@542548L161");
                if (holder != null) {
                    String str5 = this.$sessionId;
                    final MutableState<WebViewHolder> mutableState14 = this.$htmlPreviewHolder$delegate;
                    final MutableState<String> mutableState15 = this.$htmlPreviewFallbackTitle$delegate;
                    final MutableState<Boolean> mutableState16 = this.$htmlPreviewFullscreen$delegate;
                    $composer.startReplaceGroup(-1688755627);
                    ComposerKt.sourceInformation($composer, str2);
                    boolean invalid$iv12 = $composer.changedInstance(holder);
                    Object it$iv17 = $composer.rememberedValue();
                    if (invalid$iv12 || it$iv17 == Composer.Companion.getEmpty()) {
                        Object value$iv20 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$$ExternalSyntheticLambda23
                            public final Object invoke() {
                                return ChatScreenKt.AnonymousClass50.invoke$lambda$56$lambda$51$lambda$50(holder, mutableState14, mutableState15, mutableState16);
                            }
                        };
                        $composer.updateRememberedValue(value$iv20);
                        it$iv17 = value$iv20;
                    }
                    Function0 onFullDismiss = (Function0) it$iv17;
                    $composer.endReplaceGroup();
                    if (ChatScreenKt.ChatScreen$lambda$301(mutableState16)) {
                        $composer.startReplaceGroup(-811614949);
                        ComposerKt.sourceInformation($composer, "8597@542943L105,8594@542788L318");
                        String strChatScreen$lambda$298 = ChatScreenKt.ChatScreen$lambda$298(mutableState15);
                        $composer.startReplaceGroup(-1688743043);
                        ComposerKt.sourceInformation($composer, str2);
                        boolean invalid$iv13 = $composer.changedInstance(holder);
                        Object it$iv18 = $composer.rememberedValue();
                        if (invalid$iv13 || it$iv18 == Composer.Companion.getEmpty()) {
                            Object value$iv21 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$$ExternalSyntheticLambda1
                                public final Object invoke() {
                                    return ChatScreenKt.AnonymousClass50.invoke$lambda$56$lambda$53$lambda$52(holder, mutableState16);
                                }
                            };
                            $composer.updateRememberedValue(value$iv21);
                            it$iv18 = value$iv21;
                        }
                        $composer.endReplaceGroup();
                        WebPreviewFullscreenScreenKt.WebPreviewFullscreenScreen(holder, onFullDismiss, (Function0) it$iv18, strChatScreen$lambda$298, $composer, 0, 0);
                        $composer.endReplaceGroup();
                    } else {
                        $composer.startReplaceGroup(-811239818);
                        ComposerKt.sourceInformation($composer, "8608@543358L104,8604@543165L355");
                        String strChatScreen$lambda$299 = ChatScreenKt.ChatScreen$lambda$298(mutableState15);
                        $composer.startReplaceGroup(-1688729764);
                        ComposerKt.sourceInformation($composer, str2);
                        boolean invalid$iv14 = $composer.changedInstance(holder);
                        Object it$iv19 = $composer.rememberedValue();
                        if (invalid$iv14 || it$iv19 == Composer.Companion.getEmpty()) {
                            Object value$iv22 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$$ExternalSyntheticLambda3
                                public final Object invoke() {
                                    return ChatScreenKt.AnonymousClass50.invoke$lambda$56$lambda$55$lambda$54(holder, mutableState16);
                                }
                            };
                            $composer.updateRememberedValue(value$iv22);
                            it$iv19 = value$iv22;
                        }
                        $composer.endReplaceGroup();
                        WebPreviewBottomSheetKt.WebPreviewBottomSheet(holder, onFullDismiss, (Function0) it$iv19, strChatScreen$lambda$299, str5, $composer, 0, 0);
                        $composer.endReplaceGroup();
                    }
                    Unit unit5 = Unit.INSTANCE;
                    Unit unit6 = Unit.INSTANCE;
                }
                $composer.endReplaceGroup();
                Pair pairChatScreen$lambda$307 = ChatScreenKt.ChatScreen$lambda$307(this.$previewImageGallery$delegate);
                $composer.startReplaceGroup(-1581931215);
                ComposerKt.sourceInformation($composer, "*8633@544490L30,8630@544384L147");
                if (pairChatScreen$lambda$307 != null) {
                    final MutableState<Pair<List<ImageGalleryItem>, Integer>> mutableState17 = this.$previewImageGallery$delegate;
                    List items = (List) pairChatScreen$lambda$307.component1();
                    int startIdx = ((Number) pairChatScreen$lambda$307.component2()).intValue();
                    $composer.startReplaceGroup(-1688693614);
                    ComposerKt.sourceInformation($composer, str2);
                    Object it$iv20 = $composer.rememberedValue();
                    if (it$iv20 == Composer.Companion.getEmpty()) {
                        Object value$iv23 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$$ExternalSyntheticLambda4
                            public final Object invoke() {
                                return ChatScreenKt.AnonymousClass50.invoke$lambda$59$lambda$58$lambda$57(mutableState17);
                            }
                        };
                        $composer.updateRememberedValue(value$iv23);
                        it$iv20 = value$iv23;
                    }
                    $composer.endReplaceGroup();
                    ImageGalleryViewerKt.ImageGalleryViewer(items, startIdx, (Function0) it$iv20, $composer, 384, 0);
                    Unit unit7 = Unit.INSTANCE;
                    Unit unit8 = Unit.INSTANCE;
                }
                $composer.endReplaceGroup();
                File file = ChatScreenKt.ChatScreen$lambda$310(this.$previewVideoFile$delegate);
                $composer.startReplaceGroup(-1581915041);
                ComposerKt.sourceInformation($composer, "*8644@544950L27,8642@544873L115");
                if (file != null) {
                    final MutableState<File> mutableState18 = this.$previewVideoFile$delegate;
                    $composer.startReplaceGroup(-1688678897);
                    ComposerKt.sourceInformation($composer, str2);
                    Object it$iv21 = $composer.rememberedValue();
                    if (it$iv21 == Composer.Companion.getEmpty()) {
                        Object value$iv24 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$$ExternalSyntheticLambda5
                            public final Object invoke() {
                                return ChatScreenKt.AnonymousClass50.invoke$lambda$62$lambda$61$lambda$60(mutableState18);
                            }
                        };
                        $composer.updateRememberedValue(value$iv24);
                        it$iv21 = value$iv24;
                    }
                    $composer.endReplaceGroup();
                    InlineMediaPlayerKt.MinisFullscreenVideoPlayer(file, (Function0) it$iv21, $composer, 48);
                    Unit unit9 = Unit.INSTANCE;
                    Unit unit10 = Unit.INSTANCE;
                }
                $composer.endReplaceGroup();
                InputAttachment target = ChatScreenKt.ChatScreen$lambda$313(this.$webAppSheetTarget$delegate);
                if (target != null) {
                    String str6 = this.$sessionId;
                    final MutableState<InputAttachment> mutableState19 = this.$webAppSheetTarget$delegate;
                    WebAppSource chatAttachment = new WebAppSource.ChatAttachment(target.getUri(), target.getFileName(), str6, (String) null);
                    $composer.startReplaceGroup(-1688659888);
                    ComposerKt.sourceInformation($composer, str2);
                    Object it$iv22 = $composer.rememberedValue();
                    if (it$iv22 == Composer.Companion.getEmpty()) {
                        Object value$iv25 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$$ExternalSyntheticLambda6
                            public final Object invoke() {
                                return ChatScreenKt.AnonymousClass50.invoke$lambda$65$lambda$64$lambda$63(mutableState19);
                            }
                        };
                        $composer.updateRememberedValue(value$iv25);
                        it$iv22 = value$iv25;
                    }
                    $composer.endReplaceGroup();
                    AddToHomeSheetKt.AddToHomeSheet(chatAttachment, (Function0) it$iv22, $composer, 48);
                    Unit unit11 = Unit.INSTANCE;
                    Unit unit12 = Unit.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1, reason: invalid class name */
        /* JADX INFO: compiled from: ChatScreen.kt */
        @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
        static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ State<List<ModelGroup>> $availableGroups$delegate;
            final /* synthetic */ ChatSearchController $chatSearch;
            final /* synthetic */ CoroutineScope $coroutineScope;
            final /* synthetic */ MutableState<ChatSessionEntity> $editingSession$delegate;
            final /* synthetic */ State<Boolean> $isStreaming$delegate;
            final /* synthetic */ boolean $isTwoPane;
            final /* synthetic */ MCPRepository $mcpRepository;
            final /* synthetic */ MemoryRepository $memoryRepository;
            final /* synthetic */ State<List<ChatMessage>> $messages$delegate;
            final /* synthetic */ boolean $mibotChatOn;
            final /* synthetic */ State<String> $modelName$delegate;
            final /* synthetic */ MutableInteractionSource $modelPickerInteraction;
            final /* synthetic */ OmegaChatHooks $omegaHooks;
            final /* synthetic */ Function0<Unit> $onBack;
            final /* synthetic */ Function0<Unit> $onBrowseChatFiles;
            final /* synthetic */ Function0<Unit> $onNewChat;
            final /* synthetic */ Function0<Unit> $onOpenDrawer;
            final /* synthetic */ Function0<Unit> $onOpenTerminal;
            final /* synthetic */ Function0<Unit> $onToggleSidebar;
            final /* synthetic */ Function1<String, Unit> $openSharePicker;
            final /* synthetic */ State<String> $providerName$delegate;
            final /* synthetic */ ProviderRepository $providerRepository;
            final /* synthetic */ State<String> $selectedGroupId$delegate;
            final /* synthetic */ State<String> $selectedGroupName$delegate;
            final /* synthetic */ State<String> $sessionTitle$delegate;
            final /* synthetic */ MutableState<Boolean> $showChatMenu$delegate;
            final /* synthetic */ MutableState<Boolean> $showChatTitlePill$delegate;
            final /* synthetic */ MutableState<Boolean> $showClearChatDialog$delegate;
            final /* synthetic */ MutableState<Boolean> $showEnhancedCacheDialog$delegate;
            final /* synthetic */ MutableState<Boolean> $showMcpsSheet$delegate;
            final /* synthetic */ MutableState<Boolean> $showModelPicker$delegate;
            final /* synthetic */ MutableState<Boolean> $showNewChatStopDialog$delegate;
            final /* synthetic */ MutableState<Boolean> $showSkillsSheet$delegate;
            final /* synthetic */ MutableState<Boolean> $showSpeedMenu$delegate;
            final /* synthetic */ MutableState<Boolean> $showThinkingLevelSheet$delegate;
            final /* synthetic */ MutableState<Boolean> $showTokenUsageSheet$delegate;
            final /* synthetic */ boolean $sidebarCollapsed;
            final /* synthetic */ SkillRepository $skillRepository;
            final /* synthetic */ ChatViewModel $viewModel;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass1(OmegaChatHooks omegaChatHooks, ChatViewModel chatViewModel, State<String> state, State<String> state2, MutableState<Boolean> mutableState, boolean z, CoroutineScope coroutineScope, MutableInteractionSource mutableInteractionSource, MutableState<Boolean> mutableState2, State<String> state3, MutableState<ChatSessionEntity> mutableState3, ProviderRepository providerRepository, State<String> state4, State<? extends List<ModelGroup>> state5, State<String> state6, MutableState<Boolean> mutableState4, boolean z2, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, boolean z3, MutableState<Boolean> mutableState5, State<Boolean> state7, Function0<Unit> function3, Function1<? super String, Unit> function4, ChatSearchController chatSearchController, Function0<Unit> function5, Function0<Unit> function6, SkillRepository skillRepository, MCPRepository mCPRepository, MemoryRepository memoryRepository, MutableState<Boolean> mutableState6, State<? extends List<ChatMessage>> state8, MutableState<Boolean> mutableState7, MutableState<Boolean> mutableState8, MutableState<Boolean> mutableState9, MutableState<Boolean> mutableState10, MutableState<Boolean> mutableState11, MutableState<Boolean> mutableState12) {
                this.$omegaHooks = omegaChatHooks;
                this.$viewModel = chatViewModel;
                this.$selectedGroupName$delegate = state;
                this.$modelName$delegate = state2;
                this.$showModelPicker$delegate = mutableState;
                this.$mibotChatOn = z;
                this.$coroutineScope = coroutineScope;
                this.$modelPickerInteraction = mutableInteractionSource;
                this.$showChatTitlePill$delegate = mutableState2;
                this.$sessionTitle$delegate = state3;
                this.$editingSession$delegate = mutableState3;
                this.$providerRepository = providerRepository;
                this.$selectedGroupId$delegate = state4;
                this.$availableGroups$delegate = state5;
                this.$providerName$delegate = state6;
                this.$showThinkingLevelSheet$delegate = mutableState4;
                this.$isTwoPane = z2;
                this.$onOpenDrawer = function0;
                this.$onBack = function1;
                this.$onToggleSidebar = function2;
                this.$sidebarCollapsed = z3;
                this.$showChatMenu$delegate = mutableState5;
                this.$isStreaming$delegate = state7;
                this.$onNewChat = function3;
                this.$openSharePicker = function4;
                this.$chatSearch = chatSearchController;
                this.$onOpenTerminal = function5;
                this.$onBrowseChatFiles = function6;
                this.$skillRepository = skillRepository;
                this.$mcpRepository = mCPRepository;
                this.$memoryRepository = memoryRepository;
                this.$showNewChatStopDialog$delegate = mutableState6;
                this.$messages$delegate = state8;
                this.$showClearChatDialog$delegate = mutableState7;
                this.$showSkillsSheet$delegate = mutableState8;
                this.$showMcpsSheet$delegate = mutableState9;
                this.$showTokenUsageSheet$delegate = mutableState10;
                this.$showEnhancedCacheDialog$delegate = mutableState11;
                this.$showSpeedMenu$delegate = mutableState12;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                invoke((Composer) p1, ((Number) p2).intValue());
                return Unit.INSTANCE;
            }

            /* JADX WARN: Code duplicated, block: B:45:0x01a8  */
            public final void invoke(Composer $composer, int $changed) {
                Function0 factory$iv$iv$iv;
                Function0 factory$iv$iv$iv2;
                boolean z;
                ComposerKt.sourceInformation($composer, "C:ChatScreen.kt#6dln9g");
                if (($changed & 3) != 2 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(554452775, $changed, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous> (ChatScreen.kt:2985)");
                    }
                    if (this.$omegaHooks != null) {
                        $composer.startReplaceGroup(-1178699961);
                        ComposerKt.sourceInformation($composer, "2986@172710L463");
                        OmegaChatHooks omegaChatHooks = this.$omegaHooks;
                        final ChatViewModel chatViewModel = this.$viewModel;
                        State<String> state = this.$selectedGroupName$delegate;
                        State<String> state2 = this.$modelName$delegate;
                        final MutableState<Boolean> mutableState = this.$showModelPicker$delegate;
                        ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier modifier$iv$iv = Modifier.Companion;
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
                        Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            factory$iv$iv$iv2 = factory$iv$iv$iv3;
                            $composer.createNode(factory$iv$iv$iv2);
                        } else {
                            factory$iv$iv$iv2 = factory$iv$iv$iv3;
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
                        ComposerKt.sourceInformationMarkerStart($composer, -501910872, "C2991@173006L26,2987@172746L328,2994@173128L30,2994@173091L68:ChatScreen.kt#6dln9g");
                        Function3 topBar = omegaChatHooks.getTopBar();
                        String strChatScreen$lambda$53 = ChatScreenKt.ChatScreen$lambda$53(state);
                        if (strChatScreen$lambda$53.length() == 0) {
                            strChatScreen$lambda$53 = ChatScreenKt.ChatScreen$lambda$43(state2);
                        }
                        String str = strChatScreen$lambda$53;
                        if (ChatScreenKt.ChatScreen$lambda$43(state2).length() == 0) {
                            if (ChatScreenKt.ChatScreen$lambda$53(state).length() == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                        $composer.startReplaceGroup(399459597);
                        ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                        Object value$iv = $composer.rememberedValue();
                        if (value$iv == Composer.Companion.getEmpty()) {
                            value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$$ExternalSyntheticLambda0
                                public final Object invoke() {
                                    return ChatScreenKt.AnonymousClass50.AnonymousClass1.invoke$lambda$5$lambda$2$lambda$1(mutableState);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                        }
                        $composer.endReplaceGroup();
                        topBar.invoke(new OmegaChatModelInfo(str, z, (Function0) value$iv), $composer, 0);
                        $composer.startReplaceGroup(399463505);
                        ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                        boolean invalid$iv = $composer.changedInstance(chatViewModel);
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$$ExternalSyntheticLambda1
                                public final Object invoke() {
                                    return chatViewModel.getCurrentSessionId();
                                }
                            };
                            $composer.updateRememberedValue(value$iv2);
                            it$iv = value$iv2;
                        }
                        $composer.endReplaceGroup();
                        ScheduledTaskPillKt.ScheduledTaskPill((Function0) it$iv, $composer, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endReplaceGroup();
                    } else {
                        $composer.startReplaceGroup(-1700522077);
                        ComposerKt.sourceInformation($composer, "2996@173189L53199");
                        boolean z2 = this.$mibotChatOn;
                        final ChatViewModel chatViewModel2 = this.$viewModel;
                        CoroutineScope coroutineScope = this.$coroutineScope;
                        MutableInteractionSource mutableInteractionSource = this.$modelPickerInteraction;
                        MutableState<Boolean> mutableState2 = this.$showChatTitlePill$delegate;
                        State<String> state3 = this.$sessionTitle$delegate;
                        MutableState<ChatSessionEntity> mutableState3 = this.$editingSession$delegate;
                        MutableState<Boolean> mutableState4 = this.$showModelPicker$delegate;
                        ProviderRepository providerRepository = this.$providerRepository;
                        State<String> state4 = this.$modelName$delegate;
                        State<String> state5 = this.$selectedGroupName$delegate;
                        State<String> state6 = this.$selectedGroupId$delegate;
                        State<List<ModelGroup>> state7 = this.$availableGroups$delegate;
                        State<String> state8 = this.$providerName$delegate;
                        MutableState<Boolean> mutableState5 = this.$showThinkingLevelSheet$delegate;
                        final boolean z3 = this.$isTwoPane;
                        final Function0<Unit> function0 = this.$onOpenDrawer;
                        final Function0<Unit> function1 = this.$onBack;
                        final Function0<Unit> function2 = this.$onToggleSidebar;
                        final boolean z4 = this.$sidebarCollapsed;
                        MutableState<Boolean> mutableState6 = this.$showChatMenu$delegate;
                        State<Boolean> state9 = this.$isStreaming$delegate;
                        Function0<Unit> function3 = this.$onNewChat;
                        Function1<String, Unit> function4 = this.$openSharePicker;
                        ChatSearchController chatSearchController = this.$chatSearch;
                        Function0<Unit> function5 = this.$onOpenTerminal;
                        Function0<Unit> function6 = this.$onBrowseChatFiles;
                        SkillRepository skillRepository = this.$skillRepository;
                        MCPRepository mCPRepository = this.$mcpRepository;
                        MemoryRepository memoryRepository = this.$memoryRepository;
                        MutableState<Boolean> mutableState7 = this.$showNewChatStopDialog$delegate;
                        State<List<ChatMessage>> state10 = this.$messages$delegate;
                        MutableState<Boolean> mutableState8 = this.$showClearChatDialog$delegate;
                        MutableState<Boolean> mutableState9 = this.$showSkillsSheet$delegate;
                        MutableState<Boolean> mutableState10 = this.$showMcpsSheet$delegate;
                        MutableState<Boolean> mutableState11 = this.$showTokenUsageSheet$delegate;
                        MutableState<Boolean> mutableState12 = this.$showEnhancedCacheDialog$delegate;
                        MutableState<Boolean> mutableState13 = this.$showSpeedMenu$delegate;
                        ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier modifier$iv = Modifier.Companion;
                        Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv2 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                        Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            factory$iv$iv$iv = factory$iv$iv$iv4;
                            $composer.createNode(factory$iv$iv$iv);
                        } else {
                            factory$iv$iv$iv = factory$iv$iv$iv4;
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
                        ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                        int i4 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -499804608, "C3777@224549L10,3778@224631L340,2998@173245L24343,3342@197623L5225,3424@202876L21627,2997@173210L52775,3801@226347L30,3801@226310L68:ChatScreen.kt#6dln9g");
                        WindowInsets statusBars = WindowInsets_androidKt.getStatusBars(WindowInsets.Companion, $composer, 6);
                        TopAppBarDefaults topAppBarDefaults = TopAppBarDefaults.INSTANCE;
                        $composer.startReplaceGroup(401113409);
                        ComposerKt.sourceInformation($composer, "3779@224754L10");
                        long j = z2 ? Color.Companion.getTransparent-0d7_KjU() : Color.copy-wmQWz5c$default(ChatColorsKt.getChatColors($composer, 0).getBackground-0d7_KjU(), 0.92f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        $composer.endReplaceGroup();
                        $composer.startReplaceGroup(401118433);
                        ComposerKt.sourceInformation($composer, "3780@224911L10");
                        long j2 = z2 ? Color.Companion.getTransparent-0d7_KjU() : Color.copy-wmQWz5c$default(ChatColorsKt.getChatColors($composer, 0).getBackground-0d7_KjU(), 0.92f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        $composer.endReplaceGroup();
                        AppBarKt.TopAppBar-GHTll3U(ComposableLambdaKt.rememberComposableLambda(2016643581, true, new ChatScreenKt$ChatScreen$50$1$2$1(chatViewModel2, coroutineScope, mutableInteractionSource, mutableState2, state3, mutableState3, mutableState4, providerRepository, state4, state5, state6, state7, state8, mutableState5), $composer, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-2100030149, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$2
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer2, int $changed2) {
                                ComposerKt.sourceInformation($composer2, "C:ChatScreen.kt#6dln9g");
                                if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-2100030149, $changed2, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:3344)");
                                    }
                                    if (!z3 && function0 != null) {
                                        $composer2.startReplaceGroup(-1614372120);
                                        ComposerKt.sourceInformation($composer2, "3345@197776L184");
                                        IconButtonKt.IconButton(function0, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$ChatScreenKt.INSTANCE.m365getLambda1$app_githubDebug(), $composer2, 196608, 30);
                                        $composer2.endReplaceGroup();
                                    } else if (!z3) {
                                        $composer2.startReplaceGroup(-1614121113);
                                        ComposerKt.sourceInformation($composer2, "3349@198030L153");
                                        IconButtonKt.IconButton(function1, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$ChatScreenKt.INSTANCE.m376getLambda2$app_githubDebug(), $composer2, 196608, 30);
                                        $composer2.endReplaceGroup();
                                    } else if (function2 != null) {
                                        $composer2.startReplaceGroup(-1613750942);
                                        ComposerKt.sourceInformation($composer2, "3409@202219L589,3406@202057L751");
                                        Function0<Unit> function7 = function2;
                                        Modifier modifier = OffsetKt.offset-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(-2), 1, (Object) null);
                                        final boolean z5 = z4;
                                        IconButtonKt.IconButton(function7, modifier, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(426865723, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$2.1
                                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                                invoke((Composer) p1, ((Number) p2).intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(Composer $composer3, int $changed3) {
                                                int i5;
                                                ComposerKt.sourceInformation($composer3, "C3412@202359L327,3410@202249L533:ChatScreen.kt#6dln9g");
                                                if (($changed3 & 3) != 2 || !$composer3.getSkipping()) {
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(426865723, $changed3, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:3410)");
                                                    }
                                                    ImageVector menu = MenuKt.getMenu(Icons.Filled.INSTANCE);
                                                    if (z5) {
                                                        i5 = R.string.chat_show_sidebar;
                                                    } else {
                                                        i5 = R.string.chat_hide_sidebar;
                                                    }
                                                    IconKt.Icon-ww6aTOc(menu, StringResources_androidKt.stringResource(i5, $composer3, 0), SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28)), 0L, $composer3, 384, 8);
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                        return;
                                                    }
                                                    return;
                                                }
                                                $composer3.skipToGroupEnd();
                                            }
                                        }, $composer2, 54), $composer2, 196656, 28);
                                        $composer2.endReplaceGroup();
                                    } else {
                                        $composer2.startReplaceGroup(-1609339952);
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
                        }, $composer, 54), ComposableLambdaKt.rememberComposableLambda(750628914, true, new ChatScreenKt$ChatScreen$50$1$2$3(mutableState6, chatViewModel2, state9, function3, function4, chatSearchController, function5, function6, skillRepository, mCPRepository, memoryRepository, mutableState7, state10, mutableState8, mutableState9, mutableState10, mutableState11, mutableState12, mutableState13), $composer, 54), Dp.constructor-impl(68), statusBars, topAppBarDefaults.topAppBarColors-zjMxDiM(j, j2, 0L, 0L, 0L, $composer, TopAppBarDefaults.$stable << 15, 28), (TopAppBarScrollBehavior) null, $composer, 28038, 130);
                        $composer.startReplaceGroup(401166513);
                        ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                        boolean invalid$iv2 = $composer.changedInstance(chatViewModel2);
                        Object it$iv2 = $composer.rememberedValue();
                        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                            Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$$ExternalSyntheticLambda2
                                public final Object invoke() {
                                    return chatViewModel2.getCurrentSessionId();
                                }
                            };
                            $composer.updateRememberedValue(value$iv3);
                            it$iv2 = value$iv3;
                        }
                        $composer.endReplaceGroup();
                        ScheduledTaskPillKt.ScheduledTaskPill((Function0) it$iv2, $composer, 0);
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
            public static final Unit invoke$lambda$5$lambda$2$lambda$1(MutableState $showModelPicker$delegate) {
                ChatScreenKt.ChatScreen$lambda$106($showModelPicker$delegate, true);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3, reason: invalid class name */
        /* JADX INFO: compiled from: ChatScreen.kt */
        @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
        static final class AnonymousClass3 implements Function3<PaddingValues, Composer, Integer, Unit> {
            final /* synthetic */ State<List<InputAttachment>> $attachments$delegate;
            final /* synthetic */ ManagedActivityResultLauncher<String, Boolean> $cameraPermissionLauncher;
            final /* synthetic */ State<Boolean> $canResume$delegate;
            final /* synthetic */ float $chatInputFontScale;
            final /* synthetic */ ChatRepository $chatRepository;
            final /* synthetic */ ChatSearchController $chatSearch;
            final /* synthetic */ ChatScreenKt$ChatScreen$childScrollWatch$1$1 $childScrollWatch;
            final /* synthetic */ MutableState<String> $compactAboveTargetId$delegate;
            final /* synthetic */ State<ChatViewModel.CompactProgress> $compactProgress$delegate;
            final /* synthetic */ State<Boolean> $contentOverflows;
            final /* synthetic */ Context $context;
            final /* synthetic */ State<ContextUsage> $contextUsage$delegate;
            final /* synthetic */ State<ContextUsageHint> $contextUsageHint$delegate;
            final /* synthetic */ CoroutineScope $coroutineScope;
            final /* synthetic */ Function0<Boolean> $deferSendUntilVoiceFinished;
            final /* synthetic */ MutableState<String> $deleteFromHereTargetId$delegate;
            final /* synthetic */ MutableState<ChatSessionEntity> $editingSession$delegate;
            final /* synthetic */ Function1<Continuation<? super Boolean>, Object> $ensureMicPermissionFlow;
            final /* synthetic */ State<String> $error$delegate;
            final /* synthetic */ ManagedActivityResultLauncher<String[], List<Uri>> $filePickerLauncher;
            final /* synthetic */ MutableState<Map<String, Integer>> $flatRowIndexByKey;
            final /* synthetic */ FocusManager $focusManager;
            final /* synthetic */ State<Boolean> $hasOlderMessages$delegate;
            final /* synthetic */ MutableState<TextFieldValue> $inputFieldValue$delegate;
            final /* synthetic */ FocusRequester $inputFocusRequester;
            final /* synthetic */ MutableState<Boolean> $inputFocused$delegate;
            final /* synthetic */ State<String> $inputText$delegate;
            final /* synthetic */ State<Boolean> $isNearBottom;
            final /* synthetic */ State<Boolean> $isStreaming$delegate;
            final /* synthetic */ MutableState<Boolean> $isUserDragging$delegate;
            final /* synthetic */ SoftwareKeyboardController $keyboardController;
            final /* synthetic */ MutableState<Long> $lastInterruptMs$delegate;
            final /* synthetic */ MutableState<String> $lastJumpedUserId$delegate;
            final /* synthetic */ MutableState<Long> $lastSendTimeMs$delegate;
            final /* synthetic */ MutableState<Long> $lastUserAppendMs$delegate;
            final /* synthetic */ Function0<Unit> $launchCamera;
            final /* synthetic */ LazyListState $listState;
            final /* synthetic */ ManagedActivityResultLauncher<PickVisualMediaRequest, List<Uri>> $mediaPickerLauncher;
            final /* synthetic */ State<List<ChatMessage>> $messages$delegate;
            final /* synthetic */ boolean $mibotChatOn;
            final /* synthetic */ Function0<Unit> $noteSendForInputModePref;
            final /* synthetic */ OmegaChatHooks $omegaHooks;
            final /* synthetic */ Function1<String, Unit> $onEditProviderClick;
            final /* synthetic */ Function1<String, Unit> $onMoveToSession;
            final /* synthetic */ Function0<Unit> $onNewChat;
            final /* synthetic */ Function1<String, Unit> $onOpenAgentTranscript;
            final /* synthetic */ Function1<String, Unit> $onOpenTerminalWithCommand;
            final /* synthetic */ Function1<FileItem, Unit> $onPreviewAttachment;
            final /* synthetic */ Function1<String, Unit> $openSharePicker;
            final /* synthetic */ State<List<PastedText>> $pastedTexts$delegate;
            final /* synthetic */ Function1<String, Unit> $performSendOrEnqueue;
            final /* synthetic */ MutableState<Pair<List<ImageGalleryItem>, Integer>> $previewImageGallery$delegate;
            final /* synthetic */ ProviderRepository $providerRepository;
            final /* synthetic */ ReadingAnchor $readingAnchor;
            final /* synthetic */ Function0<Unit> $releaseComposerAfterSend;
            final /* synthetic */ MutableState<List<RetryRecord>> $retrySheetSnapshot$delegate;
            final /* synthetic */ State<Set<String>> $revealedUsageIds$delegate;
            final /* synthetic */ Function1<Continuation<? super Unit>, Object> $scrollToPreviousUserTurn;
            final /* synthetic */ MutableState<Offset> $sendSwipeLocation$delegate;
            final /* synthetic */ MutableState<Float> $sendSwipeProgress$delegate;
            final /* synthetic */ String $sessionId;
            final /* synthetic */ MutableState<ChatShareRequest> $shareRequest$delegate;
            final /* synthetic */ MutableState<Boolean> $showAttachMenu$delegate;
            final /* synthetic */ MutableState<Boolean> $showClearChatDialog$delegate;
            final /* synthetic */ MutableState<Boolean> $showEnhancedCacheDialog$delegate;
            final /* synthetic */ MutableState<Boolean> $showMoveSheet$delegate;
            final /* synthetic */ MutableState<Boolean> $showNewChatStopDialog$delegate;
            final /* synthetic */ MutableState<Boolean> $showThinkingLevelSheet$delegate;
            final /* synthetic */ float $swipeArmFraction;
            final /* synthetic */ float $swipeArrowHalfPx;
            final /* synthetic */ float $swipeHapticOffsetPx;
            final /* synthetic */ HapticFeedback $swipeHaptics;
            final /* synthetic */ float $swipeThresholdPx;
            final /* synthetic */ ChatToggleAnchor $toggleAnchor;
            final /* synthetic */ ToolFoldController $toolFold;
            final /* synthetic */ MutableState<Boolean> $toolPreviewEnabled$delegate;
            final /* synthetic */ Function4<String, Integer, Integer, Continuation<? super Unit>, Object> $tracedScrollToItem;
            final /* synthetic */ MutableState<Boolean> $userScrolledAway$delegate;
            final /* synthetic */ ChatViewModel $viewModel;
            final /* synthetic */ VoiceScreenItemsHolder $voiceScreenItems;
            final /* synthetic */ MutableState<Boolean> $voiceUsedSinceClear$delegate;
            final /* synthetic */ MutableState<InputAttachment> $webAppSheetTarget$delegate;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass3(boolean z, Context context, SoftwareKeyboardController softwareKeyboardController, FocusManager focusManager, OmegaChatHooks omegaChatHooks, String str, ChatRepository chatRepository, State<String> state, ChatViewModel chatViewModel, Function1<? super String, Unit> function1, Function1<? super String, Unit> function2, Function0<Unit> function0, MutableState<Boolean> mutableState, State<Boolean> state2, Function4<? super String, ? super Integer, ? super Integer, ? super Continuation<? super Unit>, ? extends Object> function4, VoiceScreenItemsHolder voiceScreenItemsHolder, State<? extends List<ChatMessage>> state3, ToolFoldController toolFoldController, ChatSearchController chatSearchController, ChatToggleAnchor chatToggleAnchor, LazyListState lazyListState, MutableState<Map<String, Integer>> mutableState2, State<Boolean> state4, Function1<? super String, Unit> function3, Function1<? super String, Unit> function5, Function1<? super String, Unit> function6, CoroutineScope coroutineScope, Function1<? super Continuation<? super Unit>, ? extends Object> function7, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, MutableState<Long> mutableState5, MutableState<Long> mutableState6, State<Boolean> state5, FocusRequester focusRequester, ChatScreenKt$ChatScreen$childScrollWatch$1$1 chatScreenKt$ChatScreen$childScrollWatch$1$1, ReadingAnchor readingAnchor, State<ChatViewModel.CompactProgress> state6, State<Boolean> state7, State<String> state8, Function1<? super FileItem, Unit> function8, MutableState<List<RetryRecord>> mutableState7, State<? extends Set<String>> state9, State<Boolean> state10, MutableState<String> mutableState8, MutableState<String> mutableState9, MutableState<String> mutableState10, MutableState<ChatSessionEntity> mutableState11, float f, HapticFeedback hapticFeedback, Function1<? super String, Unit> function9, float f2, float f3, float f4, MutableState<TextFieldValue> mutableState12, State<? extends List<InputAttachment>> state11, MutableState<Float> mutableState13, MutableState<Offset> mutableState14, MutableState<Boolean> mutableState15, State<ContextUsage> state12, State<? extends List<PastedText>> state13, MutableState<Boolean> mutableState16, MutableState<Pair<List<ImageGalleryItem>, Integer>> mutableState17, MutableState<InputAttachment> mutableState18, ProviderRepository providerRepository, Function1<? super Continuation<? super Boolean>, ? extends Object> function10, State<ContextUsageHint> state14, float f5, Function0<Boolean> function11, Function0<Unit> function12, Function0<Unit> function13, MutableState<Long> mutableState19, MutableState<Boolean> mutableState20, Function0<Unit> function14, ManagedActivityResultLauncher<String, Boolean> managedActivityResultLauncher, ManagedActivityResultLauncher<PickVisualMediaRequest, List<Uri>> managedActivityResultLauncher2, ManagedActivityResultLauncher<String[], List<Uri>> managedActivityResultLauncher3, MutableState<Boolean> mutableState21, MutableState<Boolean> mutableState22, MutableState<Boolean> mutableState23, MutableState<ChatShareRequest> mutableState24, MutableState<Boolean> mutableState25, MutableState<Boolean> mutableState26) {
                this.$mibotChatOn = z;
                this.$context = context;
                this.$keyboardController = softwareKeyboardController;
                this.$focusManager = focusManager;
                this.$omegaHooks = omegaChatHooks;
                this.$sessionId = str;
                this.$chatRepository = chatRepository;
                this.$inputText$delegate = state;
                this.$viewModel = chatViewModel;
                this.$onMoveToSession = function1;
                this.$openSharePicker = function2;
                this.$onNewChat = function0;
                this.$isUserDragging$delegate = mutableState;
                this.$isNearBottom = state2;
                this.$tracedScrollToItem = function4;
                this.$voiceScreenItems = voiceScreenItemsHolder;
                this.$messages$delegate = state3;
                this.$toolFold = toolFoldController;
                this.$chatSearch = chatSearchController;
                this.$toggleAnchor = chatToggleAnchor;
                this.$listState = lazyListState;
                this.$flatRowIndexByKey = mutableState2;
                this.$contentOverflows = state4;
                this.$onEditProviderClick = function3;
                this.$onOpenTerminalWithCommand = function5;
                this.$onOpenAgentTranscript = function6;
                this.$coroutineScope = coroutineScope;
                this.$scrollToPreviousUserTurn = function7;
                this.$toolPreviewEnabled$delegate = mutableState3;
                this.$userScrolledAway$delegate = mutableState4;
                this.$lastUserAppendMs$delegate = mutableState5;
                this.$lastInterruptMs$delegate = mutableState6;
                this.$isStreaming$delegate = state5;
                this.$inputFocusRequester = focusRequester;
                this.$childScrollWatch = chatScreenKt$ChatScreen$childScrollWatch$1$1;
                this.$readingAnchor = readingAnchor;
                this.$compactProgress$delegate = state6;
                this.$canResume$delegate = state7;
                this.$error$delegate = state8;
                this.$onPreviewAttachment = function8;
                this.$retrySheetSnapshot$delegate = mutableState7;
                this.$revealedUsageIds$delegate = state9;
                this.$hasOlderMessages$delegate = state10;
                this.$deleteFromHereTargetId$delegate = mutableState8;
                this.$compactAboveTargetId$delegate = mutableState9;
                this.$lastJumpedUserId$delegate = mutableState10;
                this.$editingSession$delegate = mutableState11;
                this.$swipeThresholdPx = f;
                this.$swipeHaptics = hapticFeedback;
                this.$performSendOrEnqueue = function9;
                this.$swipeArmFraction = f2;
                this.$swipeHapticOffsetPx = f3;
                this.$swipeArrowHalfPx = f4;
                this.$inputFieldValue$delegate = mutableState12;
                this.$attachments$delegate = state11;
                this.$sendSwipeProgress$delegate = mutableState13;
                this.$sendSwipeLocation$delegate = mutableState14;
                this.$inputFocused$delegate = mutableState15;
                this.$contextUsage$delegate = state12;
                this.$pastedTexts$delegate = state13;
                this.$showMoveSheet$delegate = mutableState16;
                this.$previewImageGallery$delegate = mutableState17;
                this.$webAppSheetTarget$delegate = mutableState18;
                this.$providerRepository = providerRepository;
                this.$ensureMicPermissionFlow = function10;
                this.$contextUsageHint$delegate = state14;
                this.$chatInputFontScale = f5;
                this.$deferSendUntilVoiceFinished = function11;
                this.$releaseComposerAfterSend = function12;
                this.$noteSendForInputModePref = function13;
                this.$lastSendTimeMs$delegate = mutableState19;
                this.$showAttachMenu$delegate = mutableState20;
                this.$launchCamera = function14;
                this.$cameraPermissionLauncher = managedActivityResultLauncher;
                this.$mediaPickerLauncher = managedActivityResultLauncher2;
                this.$filePickerLauncher = managedActivityResultLauncher3;
                this.$showThinkingLevelSheet$delegate = mutableState21;
                this.$voiceUsedSinceClear$delegate = mutableState22;
                this.$showClearChatDialog$delegate = mutableState23;
                this.$shareRequest$delegate = mutableState24;
                this.$showNewChatStopDialog$delegate = mutableState25;
                this.$showEnhancedCacheDialog$delegate = mutableState26;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) throws Throwable {
                invoke((PaddingValues) p1, (Composer) p2, ((Number) p3).intValue());
                return Unit.INSTANCE;
            }

            private static final int invoke$lambda$1(MutableState<Integer> mutableState) {
                State $this$getValue$iv = (State) mutableState;
                return ((Number) $this$getValue$iv.getValue()).intValue();
            }

            private static final void invoke$lambda$2(MutableState<Integer> mutableState, int i) {
                Object value$iv = Integer.valueOf(i);
                mutableState.setValue(value$iv);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r1v57 ??
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            public final void invoke(androidx.compose.foundation.layout.PaddingValues r252, androidx.compose.runtime.Composer r253, int r254) throws java.lang.Throwable {
                /*
                    Method dump skipped, instruction units count: 12971
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke(androidx.compose.foundation.layout.PaddingValues, androidx.compose.runtime.Composer, int):void");
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$4$lambda$3(MutableState $chatPaneWidthPx$delegate, LayoutCoordinates it) {
                Intrinsics.checkNotNullParameter(it, "it");
                long arg0$iv = it.getSize-YbymL2g();
                invoke$lambda$2($chatPaneWidthPx$delegate, (int) (arg0$iv >> 32));
                return Unit.INSTANCE;
            }

            private static final int invoke$lambda$219$lambda$218$lambda$108$lambda$7(MutableState<Integer> mutableState) {
                State $this$getValue$iv = (State) mutableState;
                return ((Number) $this$getValue$iv.getValue()).intValue();
            }

            private static final void invoke$lambda$219$lambda$218$lambda$108$lambda$8(MutableState<Integer> mutableState, int i) {
                Object value$iv = Integer.valueOf(i);
                mutableState.setValue(value$iv);
            }

            private static final AssistantBlock invoke$lambda$219$lambda$218$lambda$108$lambda$10(MutableState<AssistantBlock> mutableState) {
                State $this$getValue$iv = (State) mutableState;
                return (AssistantBlock) $this$getValue$iv.getValue();
            }

            private static final boolean invoke$lambda$219$lambda$218$lambda$108$lambda$13(State<Boolean> state) {
                Object thisObj$iv = state.getValue();
                return ((Boolean) thisObj$iv).booleanValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final float invoke$lambda$219$lambda$218$lambda$108$lambda$14(State<Float> state) {
                Object thisObj$iv = state.getValue();
                return ((Number) thisObj$iv).floatValue();
            }

            private static final Map<String, StreamingDelta> invoke$lambda$219$lambda$218$lambda$108$lambda$15(State<? extends Map<String, StreamingDelta>> state) {
                Object thisObj$iv = state.getValue();
                return (Map) thisObj$iv;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final List<FlatChatItem> invoke$lambda$219$lambda$218$lambda$108$lambda$22(MutableState<List<FlatChatItem>> mutableState) {
                State $this$getValue$iv = (State) mutableState;
                return (List) $this$getValue$iv.getValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$108$lambda$26$lambda$25(VoiceScreenItemsHolder $voiceScreenItems, MutableState $flatItems$delegate) {
                $voiceScreenItems.setItems(invoke$lambda$219$lambda$218$lambda$108$lambda$22($flatItems$delegate));
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final long invoke$lambda$219$lambda$218$lambda$108$lambda$29(MutableState<Long> mutableState) {
                State $this$getValue$iv = (State) mutableState;
                return ((Number) $this$getValue$iv.getValue()).longValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void invoke$lambda$219$lambda$218$lambda$108$lambda$30(MutableState<Long> mutableState, long j) {
                Object value$iv = Long.valueOf(j);
                mutableState.setValue(value$iv);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean invoke$lambda$219$lambda$218$lambda$108$lambda$32(MutableState<Boolean> mutableState) {
                State $this$getValue$iv = (State) mutableState;
                return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void invoke$lambda$219$lambda$218$lambda$108$lambda$33(MutableState<Boolean> mutableState, boolean z) {
                Object value$iv = Boolean.valueOf(z);
                mutableState.setValue(value$iv);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final String invoke$lambda$219$lambda$218$lambda$108$lambda$38(MutableState<String> mutableState) {
                State $this$getValue$iv = (State) mutableState;
                return (String) $this$getValue$iv.getValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final String invoke$lambda$219$lambda$218$lambda$108$originalMessageId(String id) {
                return StringsKt.substringBefore$default(id, '#', (String) null, 2, (Object) null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public static final boolean invoke$lambda$219$lambda$218$lambda$108$isCompacted(FlatChatItem $this$invoke_u24lambda_u24219_u24lambda_u24218_u24lambda_u24108_u24isCompacted, Map<String, Boolean> map) throws NoWhenBranchMatchedException {
                if ($this$invoke_u24lambda_u24219_u24lambda_u24218_u24lambda_u24108_u24isCompacted instanceof FlatChatItem.UserBubble) {
                    return Intrinsics.areEqual(map.get(invoke$lambda$219$lambda$218$lambda$108$originalMessageId(((FlatChatItem.UserBubble) $this$invoke_u24lambda_u24219_u24lambda_u24218_u24lambda_u24108_u24isCompacted).getMessage().getId())), true);
                }
                if ($this$invoke_u24lambda_u24219_u24lambda_u24218_u24lambda_u24108_u24isCompacted instanceof FlatChatItem.AgentCallbackCard) {
                    return Intrinsics.areEqual(map.get(invoke$lambda$219$lambda$218$lambda$108$originalMessageId(((FlatChatItem.AgentCallbackCard) $this$invoke_u24lambda_u24219_u24lambda_u24218_u24lambda_u24108_u24isCompacted).getMessage().getId())), true);
                }
                if ($this$invoke_u24lambda_u24219_u24lambda_u24218_u24lambda_u24108_u24isCompacted instanceof FlatChatItem.ScheduledTaskCardItem) {
                    return Intrinsics.areEqual(map.get(invoke$lambda$219$lambda$218$lambda$108$originalMessageId(((FlatChatItem.ScheduledTaskCardItem) $this$invoke_u24lambda_u24219_u24lambda_u24218_u24lambda_u24108_u24isCompacted).getMessage().getId())), true);
                }
                if ($this$invoke_u24lambda_u24219_u24lambda_u24218_u24lambda_u24108_u24isCompacted instanceof FlatChatItem.AssistantHeader) {
                    return Intrinsics.areEqual(map.get(invoke$lambda$219$lambda$218$lambda$108$originalMessageId(((FlatChatItem.AssistantHeader) $this$invoke_u24lambda_u24219_u24lambda_u24218_u24lambda_u24108_u24isCompacted).getMessageId())), true);
                }
                if ($this$invoke_u24lambda_u24219_u24lambda_u24218_u24lambda_u24108_u24isCompacted instanceof FlatChatItem.AssistantText) {
                    return Intrinsics.areEqual(map.get(invoke$lambda$219$lambda$218$lambda$108$originalMessageId(((FlatChatItem.AssistantText) $this$invoke_u24lambda_u24219_u24lambda_u24218_u24lambda_u24108_u24isCompacted).getMessageId())), true);
                }
                if ($this$invoke_u24lambda_u24219_u24lambda_u24218_u24lambda_u24108_u24isCompacted instanceof FlatChatItem.AssistantMarkdownBlock) {
                    return Intrinsics.areEqual(map.get(invoke$lambda$219$lambda$218$lambda$108$originalMessageId(((FlatChatItem.AssistantMarkdownBlock) $this$invoke_u24lambda_u24219_u24lambda_u24218_u24lambda_u24108_u24isCompacted).getMessageId())), true);
                }
                if ($this$invoke_u24lambda_u24219_u24lambda_u24218_u24lambda_u24108_u24isCompacted instanceof FlatChatItem.AssistantThinking) {
                    return Intrinsics.areEqual(map.get(invoke$lambda$219$lambda$218$lambda$108$originalMessageId(((FlatChatItem.AssistantThinking) $this$invoke_u24lambda_u24219_u24lambda_u24218_u24lambda_u24108_u24isCompacted).getMessageId())), true);
                }
                if ($this$invoke_u24lambda_u24219_u24lambda_u24218_u24lambda_u24108_u24isCompacted instanceof FlatChatItem.AssistantToolUse) {
                    return Intrinsics.areEqual(map.get(invoke$lambda$219$lambda$218$lambda$108$originalMessageId(((FlatChatItem.AssistantToolUse) $this$invoke_u24lambda_u24219_u24lambda_u24218_u24lambda_u24108_u24isCompacted).getMessageId())), true);
                }
                if ($this$invoke_u24lambda_u24219_u24lambda_u24218_u24lambda_u24108_u24isCompacted instanceof FlatChatItem.AssistantToolGroup) {
                    return Intrinsics.areEqual(map.get(invoke$lambda$219$lambda$218$lambda$108$originalMessageId(((FlatChatItem.AssistantToolGroup) $this$invoke_u24lambda_u24219_u24lambda_u24218_u24lambda_u24108_u24isCompacted).getMessageId())), true);
                }
                if (!($this$invoke_u24lambda_u24219_u24lambda_u24218_u24lambda_u24108_u24isCompacted instanceof FlatChatItem.AssistantInfo) && !($this$invoke_u24lambda_u24219_u24lambda_u24218_u24lambda_u24108_u24isCompacted instanceof FlatChatItem.AssistantTyping)) {
                    if ($this$invoke_u24lambda_u24219_u24lambda_u24218_u24lambda_u24108_u24isCompacted instanceof FlatChatItem.AssistantError) {
                        return Intrinsics.areEqual(map.get(invoke$lambda$219$lambda$218$lambda$108$originalMessageId(((FlatChatItem.AssistantError) $this$invoke_u24lambda_u24219_u24lambda_u24218_u24lambda_u24108_u24isCompacted).getMessageId())), true);
                    }
                    if ($this$invoke_u24lambda_u24219_u24lambda_u24218_u24lambda_u24108_u24isCompacted instanceof FlatChatItem.AssistantUsage) {
                        return Intrinsics.areEqual(map.get(invoke$lambda$219$lambda$218$lambda$108$originalMessageId(((FlatChatItem.AssistantUsage) $this$invoke_u24lambda_u24219_u24lambda_u24218_u24lambda_u24108_u24isCompacted).getMessageId())), true);
                    }
                    if ($this$invoke_u24lambda_u24219_u24lambda_u24218_u24lambda_u24108_u24isCompacted instanceof FlatChatItem.AssistantLegacyContent) {
                        return Intrinsics.areEqual(map.get(invoke$lambda$219$lambda$218$lambda$108$originalMessageId(((FlatChatItem.AssistantLegacyContent) $this$invoke_u24lambda_u24219_u24lambda_u24218_u24lambda_u24108_u24isCompacted).getMessageId())), true);
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return false;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final DisposableEffectResult invoke$lambda$219$lambda$218$lambda$108$lambda$50$lambda$49(final SelectionController $selectionController, final MutableState $flatRowIndexByKey, DisposableEffectScope $this$DisposableEffect) {
                Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
                $selectionController.setDocumentOrder(SelectionDocumentOrderKt.chatDocumentOrder(new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$lambda$50$lambda$49$lambda$47($flatRowIndexByKey);
                    }
                }));
                return new DisposableEffectResult() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$invoke$lambda$219$lambda$218$lambda$108$lambda$50$lambda$49$$inlined$onDispose$1
                    public void dispose() {
                        $selectionController.setDocumentOrder(null);
                    }
                };
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Map invoke$lambda$219$lambda$218$lambda$108$lambda$50$lambda$49$lambda$47(MutableState $flatRowIndexByKey) {
                return (Map) $flatRowIndexByKey.getValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final DisposableEffectResult invoke$lambda$219$lambda$218$lambda$108$lambda$54$lambda$53(final LazyReadAloudPlayer $selectionReader, DisposableEffectScope $this$DisposableEffect) {
                Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
                return new DisposableEffectResult() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$invoke$lambda$219$lambda$218$lambda$108$lambda$54$lambda$53$$inlined$onDispose$1
                    public void dispose() {
                        $selectionReader.shutdown();
                    }
                };
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$108$lambda$62$lambda$56(ChatViewModel $viewModel, FocusRequester $inputFocusRequester, SoftwareKeyboardController $keyboardController, String snippet) {
                Intrinsics.checkNotNullParameter(snippet, "snippet");
                $viewModel.appendToInputText(snippet);
                try {
                    FocusRequester.requestFocus-3ESFkO8$default($inputFocusRequester, 0, 1, (Object) null);
                } catch (IllegalStateException e) {
                }
                if ($keyboardController != null) {
                    $keyboardController.show();
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$108$lambda$62$lambda$57(LazyReadAloudPlayer $selectionReader, String snippet) {
                Intrinsics.checkNotNullParameter(snippet, "snippet");
                $selectionReader.speak(snippet);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$108$lambda$62$lambda$58(LazyReadAloudPlayer $selectionReader, String fullText) {
                Intrinsics.checkNotNullParameter(fullText, "fullText");
                $selectionReader.speak(fullText);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean invoke$lambda$219$lambda$218$lambda$108$lambda$62$lambda$59(ChatViewModel $viewModel) {
                return ((Boolean) $viewModel.isStreaming().getValue()).booleanValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$108$lambda$62$lambda$60(Function1 $openSharePicker, String messageId) {
                $openSharePicker.invoke(messageId);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$108$lambda$62$lambda$61(ChatSearchController $chatSearch, String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                $chatSearch.activate(text);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$108$lambda$64$lambda$63(MinisMarkdownTextToolbar $markdownToolbar, FocusManager $focusManager, Function0 block) {
                Intrinsics.checkNotNullParameter(block, "block");
                $markdownToolbar.hide();
                FocusManager.clearFocus$default($focusManager, false, 1, (Object) null);
                block.invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean invoke$lambda$219$lambda$218$lambda$108$lambda$65(State<Boolean> state) {
                Object thisObj$iv = state.getValue();
                return ((Boolean) thisObj$iv).booleanValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean invoke$lambda$219$lambda$218$lambda$108$lambda$66(State<Boolean> state) {
                Object thisObj$iv = state.getValue();
                return ((Boolean) thisObj$iv).booleanValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$108$lambda$68$lambda$67(ChatViewModel $viewModel, State $slashMenuOpen$delegate, State $inputText$delegate, State $mentionMenuOpenForSpy$delegate) {
                if (invoke$lambda$219$lambda$218$lambda$108$lambda$65($slashMenuOpen$delegate)) {
                    $viewModel.setInputText(ChatViewModelSlashExtKt.dismissSlashMenu($viewModel, ChatScreenKt.ChatScreen$lambda$59($inputText$delegate)));
                }
                if (invoke$lambda$219$lambda$218$lambda$108$lambda$66($mentionMenuOpenForSpy$delegate)) {
                    ChatViewModelMentionExtKt.dismissMentionMenu($viewModel);
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final List<AssistantBlock> invoke$lambda$219$lambda$218$lambda$108$lambda$70(MutableState<List<AssistantBlock>> mutableState) {
                State $this$getValue$iv = (State) mutableState;
                return (List) $this$getValue$iv.getValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$108$lambda$74$lambda$73(MutableState $toolBarHeightPx$delegate, LayoutCoordinates it) {
                Intrinsics.checkNotNullParameter(it, "it");
                long arg0$iv = it.getSize-YbymL2g();
                invoke$lambda$219$lambda$218$lambda$108$lambda$8($toolBarHeightPx$delegate, (int) (4294967295L & arg0$iv));
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$108$lambda$80$lambda$79$lambda$76$lambda$75(ChatViewModel $viewModel, String blockId) throws Throwable {
                Intrinsics.checkNotNullParameter(blockId, "blockId");
                $viewModel.stopTool(blockId);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$108$lambda$80$lambda$79$lambda$78$lambda$77(ChatViewModel $viewModel, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                ChatViewModelUiStateExtKt.openToolDetail($viewModel, it);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$108$lambda$82$lambda$81(MutableState $toolBarHeightPx$delegate) {
                invoke$lambda$219$lambda$218$lambda$108$lambda$8($toolBarHeightPx$delegate, 0);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final String invoke$lambda$219$lambda$218$lambda$108$lambda$83(State<String> state) {
                Object thisObj$iv = state.getValue();
                return (String) thisObj$iv;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$108$lambda$89$lambda$88(ChatViewModel $viewModel) {
                ChatViewModelUiStateExtKt.closeToolDetail($viewModel);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$108$lambda$91$lambda$90(ChatViewModel $viewModel, String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                ChatViewModelUiStateExtKt.closeToolDetail($viewModel);
                ChatViewModelUiStateExtKt.openBrowserSheetForUrl($viewModel, url);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$108$lambda$93$lambda$92(ChatViewModel $viewModel, Function1 $onOpenAgentTranscript, String childId) {
                Intrinsics.checkNotNullParameter(childId, "childId");
                ChatViewModelUiStateExtKt.closeToolDetail($viewModel);
                $onOpenAgentTranscript.invoke(childId);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$108$lambda$98$lambda$95$lambda$94(MutableState $callbackDetailBlock$delegate) {
                $callbackDetailBlock$delegate.setValue(null);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$108$lambda$98$lambda$97$lambda$96(Function1 $onOpenAgentTranscript, MutableState $callbackDetailBlock$delegate, String childId) {
                Intrinsics.checkNotNullParameter(childId, "childId");
                $callbackDetailBlock$delegate.setValue(null);
                $onOpenAgentTranscript.invoke(childId);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$108$lambda$101$lambda$100(CoroutineScope $coroutineScope, MutableState $userScrolledAway$delegate, Function1 $scrollToPreviousUserTurn) {
                ChatScreenKt.ChatScreen$lambda$203($userScrolledAway$delegate, true);
                BuildersKt.launch$default($coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new ChatScreenKt$ChatScreen$50$3$2$1$2$22$1$1($scrollToPreviousUserTurn, null), 3, (Object) null);
                return Unit.INSTANCE;
            }

            private static final int invoke$lambda$219$lambda$218$lambda$108$lambda$103(MutableState<Integer> mutableState) {
                State $this$getValue$iv = (State) mutableState;
                return ((Number) $this$getValue$iv.getValue()).intValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void invoke$lambda$219$lambda$218$lambda$108$lambda$104(MutableState<Integer> mutableState, int i) {
                Object value$iv = Integer.valueOf(i);
                mutableState.setValue(value$iv);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$108$lambda$107$lambda$106(ChatViewModel $viewModel, String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                $viewModel.setInputText(text);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$113$lambda$110$lambda$109(MutableState $editingSession$delegate) {
                ChatScreenKt.ChatScreen$lambda$268($editingSession$delegate, null);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$113$lambda$112$lambda$111(ChatViewModel $viewModel, MutableState $editingSession$delegate, String newTitle, String newCategory) {
                Intrinsics.checkNotNullParameter(newTitle, "newTitle");
                $viewModel.updateTitleAndCategory(newTitle, newCategory);
                ChatScreenKt.ChatScreen$lambda$268($editingSession$delegate, null);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final int invoke$lambda$219$lambda$218$lambda$115(MutableState<Integer> mutableState) {
                State $this$getValue$iv = (State) mutableState;
                return ((Number) $this$getValue$iv.getValue()).intValue();
            }

            private static final void invoke$lambda$219$lambda$218$lambda$116(MutableState<Integer> mutableState, int i) {
                Object value$iv = Integer.valueOf(i);
                mutableState.setValue(value$iv);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$118$lambda$117(MutableState $composerWidthPx$delegate, LayoutCoordinates it) {
                Intrinsics.checkNotNullParameter(it, "it");
                long arg0$iv = it.getSize-YbymL2g();
                invoke$lambda$219$lambda$218$lambda$116($composerWidthPx$delegate, (int) (arg0$iv >> 32));
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean invoke$lambda$219$lambda$218$lambda$169$lambda$119(State<Boolean> state) {
                Object thisObj$iv = state.getValue();
                return ((Boolean) thisObj$iv).booleanValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final ThinkingLevel invoke$lambda$219$lambda$218$lambda$169$lambda$121(State<? extends ThinkingLevel> state) {
                Object thisObj$iv = state.getValue();
                return (ThinkingLevel) thisObj$iv;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean invoke$lambda$219$lambda$218$lambda$169$lambda$122(State<Boolean> state) {
                Object thisObj$iv = state.getValue();
                return ((Boolean) thisObj$iv).booleanValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$169$lambda$125$lambda$124(ChatViewModel $viewModel, State $inputText$delegate) {
                $viewModel.setInputText(ChatViewModelSlashExtKt.dismissSlashMenu($viewModel, ChatScreenKt.ChatScreen$lambda$59($inputText$delegate)));
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean invoke$lambda$219$lambda$218$lambda$169$lambda$126(State<Boolean> state) {
                Object thisObj$iv = state.getValue();
                return ((Boolean) thisObj$iv).booleanValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final List<FileMentionIndex.Entry> invoke$lambda$219$lambda$218$lambda$169$lambda$127(State<? extends List<FileMentionIndex.Entry>> state) {
                Object thisObj$iv = state.getValue();
                return (List) thisObj$iv;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean invoke$lambda$219$lambda$218$lambda$169$lambda$128(State<Boolean> state) {
                Object thisObj$iv = state.getValue();
                return ((Boolean) thisObj$iv).booleanValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final int invoke$lambda$219$lambda$218$lambda$169$lambda$129(State<Integer> state) {
                Object thisObj$iv = state.getValue();
                return ((Number) thisObj$iv).intValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$169$lambda$132$lambda$131(ChatViewModel $viewModel) {
                ChatViewModelMentionExtKt.dismissMentionMenu($viewModel);
                return Unit.INSTANCE;
            }

            private static final boolean invoke$lambda$219$lambda$218$lambda$169$lambda$135(State<Boolean> state) {
                Object thisObj$iv = state.getValue();
                return ((Boolean) thisObj$iv).booleanValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$169$lambda$168$lambda$138$lambda$137(SemanticsPropertyReceiver $this$clearAndSetSemantics) {
                Intrinsics.checkNotNullParameter($this$clearAndSetSemantics, "$this$clearAndSetSemantics");
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$169$lambda$168$lambda$141$lambda$140(OmegaChatHooks $omegaHooks, Paint $shadowPaint, DrawScope $this$drawBehind) {
                Intrinsics.checkNotNullParameter($this$drawBehind, "$this$drawBehind");
                float radiusPx = $this$drawBehind.toPx-0680j_4($omegaHooks != null ? Dp.constructor-impl(26) : Dp.constructor-impl(20));
                Canvas canvas = AndroidCanvas_androidKt.getNativeCanvas($this$drawBehind.getDrawContext().getCanvas());
                if ($omegaHooks != null) {
                    $shadowPaint.clearShadowLayer();
                    long arg0$iv = $this$drawBehind.getSize-NH-jbRc();
                    int bits$iv$iv$iv = (int) (arg0$iv >> 32);
                    float fIntBitsToFloat = Float.intBitsToFloat(bits$iv$iv$iv);
                    long arg0$iv2 = $this$drawBehind.getSize-NH-jbRc();
                    int bits$iv$iv$iv2 = (int) (4294967295L & arg0$iv2);
                    canvas.drawRoundRect(0.0f, 0.0f, fIntBitsToFloat, Float.intBitsToFloat(bits$iv$iv$iv2), radiusPx, radiusPx, $shadowPaint);
                    return Unit.INSTANCE;
                }
                $shadowPaint.setShadowLayer($this$drawBehind.toPx-0680j_4(Dp.constructor-impl(6)), 0.0f, 0.0f, android.graphics.Color.argb(22, 0, 0, 0));
                long arg0$iv3 = $this$drawBehind.getSize-NH-jbRc();
                int bits$iv$iv$iv3 = (int) (arg0$iv3 >> 32);
                float fIntBitsToFloat2 = Float.intBitsToFloat(bits$iv$iv$iv3);
                long arg0$iv4 = $this$drawBehind.getSize-NH-jbRc();
                int bits$iv$iv$iv4 = (int) (arg0$iv4 & 4294967295L);
                canvas.drawRoundRect(0.0f, 0.0f, fIntBitsToFloat2, Float.intBitsToFloat(bits$iv$iv$iv4), radiusPx, radiusPx, $shadowPaint);
                $shadowPaint.setShadowLayer($this$drawBehind.toPx-0680j_4(Dp.constructor-impl(10)), 0.0f, $this$drawBehind.toPx-0680j_4(Dp.constructor-impl(3)), android.graphics.Color.argb(24, 0, 0, 0));
                long arg0$iv5 = $this$drawBehind.getSize-NH-jbRc();
                int bits$iv$iv$iv5 = (int) (arg0$iv5 >> 32);
                float fIntBitsToFloat3 = Float.intBitsToFloat(bits$iv$iv$iv5);
                long arg0$iv6 = $this$drawBehind.getSize-NH-jbRc();
                int bits$iv$iv$iv6 = (int) (arg0$iv6 & 4294967295L);
                canvas.drawRoundRect(0.0f, 0.0f, fIntBitsToFloat3, Float.intBitsToFloat(bits$iv$iv$iv6), radiusPx, radiusPx, $shadowPaint);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$169$lambda$168$lambda$165$lambda$151$lambda$150(State $pastedTexts$delegate, final ChatViewModel $viewModel, final MutableState $inputFieldValue$delegate, LazyListScope $this$LazyRow) {
                Intrinsics.checkNotNullParameter($this$LazyRow, "$this$LazyRow");
                final List items$iv = ChatScreenKt.ChatScreen$lambda$47($pastedTexts$delegate);
                final Function1 key$iv = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$$ExternalSyntheticLambda51
                    public final Object invoke(Object obj) {
                        return ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$169$lambda$168$lambda$165$lambda$151$lambda$150$lambda$147((PastedText) obj);
                    }
                };
                final Function1 contentType$iv = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$invoke$lambda$219$lambda$218$lambda$169$lambda$168$lambda$165$lambda$151$lambda$150$$inlined$items$default$1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        return m279invoke((PastedText) p1);
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final Void m279invoke(PastedText pastedText) {
                        return null;
                    }
                };
                $this$LazyRow.items(items$iv.size(), new Function1<Integer, Object>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$invoke$lambda$219$lambda$218$lambda$169$lambda$168$lambda$165$lambda$151$lambda$150$$inlined$items$default$2
                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        return invoke(((Number) p1).intValue());
                    }

                    public final Object invoke(int index) {
                        return key$iv.invoke(items$iv.get(index));
                    }
                }, new Function1<Integer, Object>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$invoke$lambda$219$lambda$218$lambda$169$lambda$168$lambda$165$lambda$151$lambda$150$$inlined$items$default$3
                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        return invoke(((Number) p1).intValue());
                    }

                    public final Object invoke(int index) {
                        return contentType$iv.invoke(items$iv.get(index));
                    }
                }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$invoke$lambda$219$lambda$218$lambda$169$lambda$168$lambda$165$lambda$151$lambda$150$$inlined$items$default$4
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                        invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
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
                        if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(802480018, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                            }
                            int $changed2 = $dirty & 14;
                            final PastedText pasted = (PastedText) items$iv.get(it);
                            $composer.startReplaceGroup(-394308622);
                            ComposerKt.sourceInformation($composer, "C*6605@414400L1774,6603@414284L1925:ChatScreen.kt#6dln9g");
                            $composer.startReplaceGroup(-2090926054);
                            ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance($viewModel) | (((($changed2 & 112) ^ 48) > 32 && $composer.changed(pasted)) || ($changed2 & 48) == 32);
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                final ChatViewModel chatViewModel = $viewModel;
                                final MutableState mutableState = $inputFieldValue$delegate;
                                Object value$iv = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$4$1$2$1$1
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m257invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m257invoke() {
                                        String marker = pasted.getPlaceholder();
                                        String cur = ChatScreenKt.ChatScreen$lambda$68(mutableState).getText();
                                        int at = StringsKt.indexOf$default(cur, marker, 0, false, 6, (Object) null);
                                        if (at >= 0) {
                                            String strSubstring = cur.substring(0, at);
                                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                            String strSubstring2 = cur.substring(marker.length() + at);
                                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                                            String stripped = strSubstring + strSubstring2;
                                            mutableState.setValue(new TextFieldValue(stripped, TextRangeKt.TextRange(at), (TextRange) null, 4, (DefaultConstructorMarker) null));
                                            chatViewModel.setInputText(stripped);
                                        }
                                        chatViewModel.removePastedText(pasted.getId());
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            PastedTextBufferKt.PastedTextChip(pasted, (Function0) it$iv, $composer, ($changed2 >> 3) & 14);
                            $composer.endReplaceGroup();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }
                }));
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Object invoke$lambda$219$lambda$218$lambda$169$lambda$168$lambda$165$lambda$151$lambda$150$lambda$147(PastedText it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Integer.valueOf(it.getId());
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$169$lambda$168$lambda$165$lambda$164$lambda$163(final State $attachments$delegate, final ChatViewModel $viewModel, final Function1 $onPreviewAttachment, final Context $context, final MutableState $previewImageGallery$delegate, final MutableState $webAppSheetTarget$delegate, LazyListScope $this$LazyRow) {
                Intrinsics.checkNotNullParameter($this$LazyRow, "$this$LazyRow");
                final List items$iv = ChatScreenKt.ChatScreen$lambda$46($attachments$delegate);
                final Function1 key$iv = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$$ExternalSyntheticLambda50
                    public final Object invoke(Object obj) {
                        return ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$169$lambda$168$lambda$165$lambda$164$lambda$163$lambda$152((InputAttachment) obj);
                    }
                };
                final Function1 contentType$iv = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$invoke$lambda$219$lambda$218$lambda$169$lambda$168$lambda$165$lambda$164$lambda$163$$inlined$items$default$1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        return m280invoke((InputAttachment) p1);
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final Void m280invoke(InputAttachment inputAttachment) {
                        return null;
                    }
                };
                $this$LazyRow.items(items$iv.size(), new Function1<Integer, Object>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$invoke$lambda$219$lambda$218$lambda$169$lambda$168$lambda$165$lambda$164$lambda$163$$inlined$items$default$2
                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        return invoke(((Number) p1).intValue());
                    }

                    public final Object invoke(int index) {
                        return key$iv.invoke(items$iv.get(index));
                    }
                }, new Function1<Integer, Object>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$invoke$lambda$219$lambda$218$lambda$169$lambda$168$lambda$165$lambda$164$lambda$163$$inlined$items$default$3
                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        return invoke(((Number) p1).intValue());
                    }

                    public final Object invoke(int index) {
                        return contentType$iv.invoke(items$iv.get(index));
                    }
                }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$invoke$lambda$219$lambda$218$lambda$169$lambda$168$lambda$165$lambda$164$lambda$163$$inlined$items$default$4
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                        invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                        Function0 factory$iv$iv$iv;
                        ComposerKt.sourceInformation($composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= $composer.changed($this$items) ? 4 : 2;
                        }
                        if (($changed & 48) == 0) {
                            $dirty |= $composer.changed(it) ? 32 : 16;
                        }
                        boolean isHtmlAttachment = true;
                        if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(802480018, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                            }
                            int $changed2 = $dirty & 14;
                            final InputAttachment attachment = (InputAttachment) items$iv.get(it);
                            $composer.startReplaceGroup(-390853951);
                            ComposerKt.sourceInformation($composer, "C*6658@417845L49,6659@417927L8260:ChatScreen.kt#6dln9g");
                            String it2 = StringsKt.substringAfterLast(attachment.getFileName(), '.', "").toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(it2, "toLowerCase(...)");
                            if (!Intrinsics.areEqual(it2, "html") && !Intrinsics.areEqual(it2, "htm")) {
                                isHtmlAttachment = false;
                            }
                            String id = attachment.getId();
                            $composer.startReplaceGroup(-2090817539);
                            ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                            boolean invalid$iv = $composer.changed(id);
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            Modifier modifier$iv = Modifier.Companion;
                            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
                            int i = ($changed$iv$iv$iv >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScope boxScope = BoxScopeInstance.INSTANCE;
                            int i2 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, 198255132, "C6662@418089L45,6670@418704L5849,6660@417965L6623:ChatScreen.kt#6dln9g");
                            $composer.startReplaceGroup(283499265);
                            ComposerKt.sourceInformation($composer, "6668@418579L29");
                            $composer.endReplaceGroup();
                            $composer.startReplaceGroup(283485816);
                            ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                            boolean invalid$iv2 = $composer.changedInstance($viewModel) | $composer.changedInstance(attachment);
                            Object it$iv2 = $composer.rememberedValue();
                            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                                final ChatViewModel chatViewModel = $viewModel;
                                Object value$iv2 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$5$1$2$1$2$1
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m259invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m259invoke() {
                                        ChatViewModelUiStateExtKt.removeAttachment(chatViewModel, attachment.getId());
                                    }
                                };
                                $composer.updateRememberedValue(value$iv2);
                                it$iv2 = value$iv2;
                            }
                            Function0 function0 = (Function0) it$iv2;
                            $composer.endReplaceGroup();
                            $composer.startReplaceGroup(283511300);
                            ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                            boolean invalid$iv3 = $composer.changedInstance(attachment) | $composer.changed($attachments$delegate) | $composer.changed($onPreviewAttachment) | $composer.changedInstance($context);
                            Object value$iv3 = $composer.rememberedValue();
                            if (invalid$iv3 || value$iv3 == Composer.Companion.getEmpty()) {
                                final Function1 function1 = $onPreviewAttachment;
                                final Context context = $context;
                                final State state = $attachments$delegate;
                                final MutableState mutableState = $previewImageGallery$delegate;
                                value$iv3 = new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$5$1$2$1$3$1
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m260invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m260invoke() {
                                        String it3;
                                        if (attachment.isImage()) {
                                            Iterable $this$filter$iv = ChatScreenKt.ChatScreen$lambda$46(state);
                                            Collection destination$iv$iv = new ArrayList();
                                            for (Object element$iv$iv : $this$filter$iv) {
                                                if (((InputAttachment) element$iv$iv).isImage()) {
                                                    destination$iv$iv.add(element$iv$iv);
                                                }
                                            }
                                            List $this$indexOfFirst$iv = (List) destination$iv$iv;
                                            InputAttachment inputAttachment = attachment;
                                            int index$iv = 0;
                                            Iterator it4 = $this$indexOfFirst$iv.iterator();
                                            while (true) {
                                                if (it4.hasNext()) {
                                                    Object item$iv = it4.next();
                                                    if (Intrinsics.areEqual(((InputAttachment) item$iv).getId(), inputAttachment.getId())) {
                                                        break;
                                                    } else {
                                                        index$iv++;
                                                    }
                                                } else {
                                                    index$iv = -1;
                                                    break;
                                                }
                                            }
                                            int startIdx = RangesKt.coerceAtLeast(index$iv, 0);
                                            MutableState<Pair<List<ImageGalleryItem>, Integer>> mutableState2 = mutableState;
                                            List $this$map$iv = $this$indexOfFirst$iv;
                                            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                                            for (Object item$iv$iv : $this$map$iv) {
                                                InputAttachment ic = (InputAttachment) item$iv$iv;
                                                destination$iv$iv2.add(new ImageGalleryItem(ic.getUri(), ic.getFileName()));
                                            }
                                            ChatScreenKt.ChatScreen$lambda$308(mutableState2, TuplesKt.to((List) destination$iv$iv2, Integer.valueOf(startIdx)));
                                            return;
                                        }
                                        Uri uri = attachment.getUri();
                                        File file = null;
                                        if (Intrinsics.areEqual(uri.getScheme(), "file") && (it3 = uri.getPath()) != null) {
                                            file = new File(it3);
                                        }
                                        File asFile = file;
                                        if (asFile != null && asFile.exists()) {
                                            function1.invoke(new FileItem(asFile, attachment.getFileName(), false, false, asFile.length(), asFile.lastModified()));
                                            return;
                                        }
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(uri, attachment.getMimeType());
                                        intent.addFlags(1);
                                        try {
                                            context.startActivity(intent);
                                        } catch (ActivityNotFoundException e) {
                                            Toast.makeText(context, "No app available to open this attachment.", 0).show();
                                        }
                                    }
                                };
                                $composer.updateRememberedValue(value$iv3);
                            }
                            r10.endReplaceGroup();
                            ChatComposerWidgetsKt.AttachmentChip(attachment, function0, (Function0) value$iv3, null, r10, ($changed2 >> 3) & 14, 0);
                            $composer.startReplaceGroup(283706092);
                            ComposerKt.sourceInformation($composer, "6759@425178L30,6760@425248L871,6757@425037L1082");
                            $composer.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            r15.endNode();
                            ComposerKt.sourceInformationMarkerEnd((Composer) r15);
                            ComposerKt.sourceInformationMarkerEnd((Composer) r15);
                            ComposerKt.sourceInformationMarkerEnd((Composer) r15);
                            $composer.endReplaceGroup();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }
                }));
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Object invoke$lambda$219$lambda$218$lambda$169$lambda$168$lambda$165$lambda$164$lambda$163$lambda$152(InputAttachment it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.getId();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean invoke$lambda$219$lambda$218$lambda$169$lambda$168$lambda$165$lambda$164$lambda$163$lambda$162$lambda$155(MutableState<Boolean> mutableState) {
                State $this$getValue$iv = (State) mutableState;
                return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void invoke$lambda$219$lambda$218$lambda$169$lambda$168$lambda$165$lambda$164$lambda$163$lambda$162$lambda$156(MutableState<Boolean> mutableState, boolean z) {
                Object value$iv = Boolean.valueOf(z);
                mutableState.setValue(value$iv);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$169$lambda$168$lambda$167$lambda$166(MutableState $showAttachMenu$delegate) {
                ChatScreenKt.ChatScreen$lambda$119($showAttachMenu$delegate, true);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$171$lambda$170(MutableState $showMoveSheet$delegate) {
                ChatScreenKt.ChatScreen$lambda$137($showMoveSheet$delegate, false);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$173$lambda$172(ChatViewModel $viewModel, Function1 $onMoveToSession, State $inputText$delegate, MutableState $showMoveSheet$delegate, String targetId) {
                Intrinsics.checkNotNullParameter(targetId, "targetId");
                ChatViewModelStore.INSTANCE.stashPendingTransfer(new ChatViewModelStore.PendingTransfer(ChatScreenKt.ChatScreen$lambda$59($inputText$delegate), (List) $viewModel.getAttachments().getValue(), targetId, 0L, 8, null));
                $viewModel.setInputText("");
                ChatViewModelUiStateExtKt.clearAttachments($viewModel);
                $viewModel.clearShareInjectedFlag();
                ChatScreenKt.ChatScreen$lambda$137($showMoveSheet$delegate, false);
                $onMoveToSession.invoke(targetId);
                return Unit.INSTANCE;
            }

            private static final boolean invoke$lambda$219$lambda$218$lambda$174(State<Boolean> state) {
                Object thisObj$iv = state.getValue();
                return ((Boolean) thisObj$iv).booleanValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$176$lambda$175(ChatViewModel $viewModel) {
                $viewModel.cancelCompactBeforeSend();
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$178$lambda$177(ChatViewModel $viewModel) {
                ChatViewModel.compactAndSendPending$default($viewModel, false, 1, null);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$180$lambda$179(ChatViewModel $viewModel) {
                $viewModel.sendPendingWithoutCompacting();
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$182$lambda$181(ChatViewModel $viewModel) {
                $viewModel.compactAndSendPending(true);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$184$lambda$183(MutableState $showClearChatDialog$delegate) {
                ChatScreenKt.ChatScreen$lambda$140($showClearChatDialog$delegate, false);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$186$lambda$185(ChatViewModel $viewModel, MutableState $showClearChatDialog$delegate) throws Throwable {
                $viewModel.clearChat();
                $viewModel.setInputText("");
                ChatScreenKt.ChatScreen$lambda$140($showClearChatDialog$delegate, false);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$193$lambda$190$lambda$189(MutableState $deleteFromHereTargetId$delegate) {
                ChatScreenKt.ChatScreen$lambda$143($deleteFromHereTargetId$delegate, null);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$193$lambda$192$lambda$191(ChatViewModel $viewModel, String $targetId, MutableState $deleteFromHereTargetId$delegate) {
                $viewModel.deleteFromMessage($targetId);
                ChatScreenKt.ChatScreen$lambda$143($deleteFromHereTargetId$delegate, null);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$198$lambda$195$lambda$194(MutableState $compactAboveTargetId$delegate) {
                ChatScreenKt.ChatScreen$lambda$146($compactAboveTargetId$delegate, null);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$198$lambda$197$lambda$196(ChatViewModel $viewModel, String $targetId, MutableState $compactAboveTargetId$delegate) {
                ChatViewModel.compactBefore$default($viewModel, $targetId, false, 2, null);
                ChatScreenKt.ChatScreen$lambda$146($compactAboveTargetId$delegate, null);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$201$lambda$200$lambda$199(MutableState $shareRequest$delegate) {
                ChatScreenKt.ChatScreen$lambda$152($shareRequest$delegate, null);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$205$lambda$204(MutableState $showNewChatStopDialog$delegate) {
                ChatScreenKt.ChatScreen$lambda$149($showNewChatStopDialog$delegate, false);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$207$lambda$206(ChatViewModel $viewModel, Function0 $onNewChat, MutableState $showNewChatStopDialog$delegate) throws Throwable {
                ChatScreenKt.ChatScreen$lambda$149($showNewChatStopDialog$delegate, false);
                $viewModel.stopCurrentToolOnly();
                $onNewChat.invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$209$lambda$208(ChatViewModel $viewModel, Function0 $onNewChat, MutableState $showNewChatStopDialog$delegate) throws Throwable {
                ChatScreenKt.ChatScreen$lambda$149($showNewChatStopDialog$delegate, false);
                $viewModel.stopByUser();
                $onNewChat.invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$211$lambda$210(MutableState $showNewChatStopDialog$delegate) {
                ChatScreenKt.ChatScreen$lambda$149($showNewChatStopDialog$delegate, false);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$213$lambda$212(ChatViewModel $viewModel, Function0 $onNewChat, MutableState $showNewChatStopDialog$delegate) throws Throwable {
                ChatScreenKt.ChatScreen$lambda$149($showNewChatStopDialog$delegate, false);
                ChatViewModel.cancelStream$default($viewModel, false, 1, null);
                $onNewChat.invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$215$lambda$214(MutableState $showEnhancedCacheDialog$delegate) {
                ChatScreenKt.ChatScreen$lambda$157($showEnhancedCacheDialog$delegate, false);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$219$lambda$218$lambda$217$lambda$216(ChatViewModel $viewModel, MutableState $showEnhancedCacheDialog$delegate) {
                $viewModel.confirmAndEnableEnhancedCache();
                ChatScreenKt.ChatScreen$lambda$157($showEnhancedCacheDialog$delegate, false);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(ChatViewModel $viewModel) {
            ChatViewModelUiStateExtKt.dismissBrowserSheet($viewModel);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(MutableState $showTokenUsageSheet$delegate) {
            ChatScreenKt.ChatScreen$lambda$134($showTokenUsageSheet$delegate, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(ChatViewModel $viewModel) {
            ChatViewModelUiStateExtKt.dismissMemorySheet($viewModel);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final MemoryRepository.EntryMutationResult invoke$lambda$7$lambda$6(ChatViewModel $viewModel, MemoryToolRecord record) {
            Intrinsics.checkNotNullParameter(record, "record");
            return $viewModel.revokeMemoryRecord(record);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final MemoryRepository.EntryMutationResult invoke$lambda$9$lambda$8(ChatViewModel $viewModel, MemoryToolRecord record, String newContent) {
            Intrinsics.checkNotNullParameter(record, "record");
            Intrinsics.checkNotNullParameter(newContent, "newContent");
            return $viewModel.replaceMemoryRecord(record, newContent);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$11$lambda$10(MutableState $showSkillsSheet$delegate) {
            ChatScreenKt.ChatScreen$lambda$128($showSkillsSheet$delegate, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$13$lambda$12(MutableState $showMcpsSheet$delegate) {
            ChatScreenKt.ChatScreen$lambda$131($showMcpsSheet$delegate, false);
            return Unit.INSTANCE;
        }

        private static final ThinkingLevel invoke$lambda$14(State<? extends ThinkingLevel> state) {
            Object thisObj$iv = state.getValue();
            return (ThinkingLevel) thisObj$iv;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$16$lambda$15(ChatViewModel $viewModel, MutableState $showThinkingLevelSheet$delegate, ThinkingLevel level) {
            Intrinsics.checkNotNullParameter(level, "level");
            $viewModel.setThinkingLevel(level);
            ChatScreenKt.ChatScreen$lambda$116($showThinkingLevelSheet$delegate, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$17(MutableState $showThinkingLevelSheet$delegate) {
            ChatScreenKt.ChatScreen$lambda$116($showThinkingLevelSheet$delegate, false);
            return Unit.INSTANCE;
        }

        private static final ProviderConfig invoke$lambda$19(State<ProviderConfig> state) {
            Object thisObj$iv = state.getValue();
            return (ProviderConfig) thisObj$iv;
        }

        private static final String invoke$lambda$20(State<String> state) {
            Object thisObj$iv = state.getValue();
            return (String) thisObj$iv;
        }

        private static final PendingNonTextSelection invoke$lambda$22(MutableState<PendingNonTextSelection> mutableState) {
            State $this$getValue$iv = (State) mutableState;
            return (PendingNonTextSelection) $this$getValue$iv.getValue();
        }

        private static final String invoke$nonTextLabelFor(String resolveImageLabel, String resolveAudioLabel, String resolveVideoLabel, LLMModel model) {
            List listEmptyList;
            Iterable outputModalities = model.getOutputModalities();
            if (outputModalities != null) {
                Iterable $this$map$iv = outputModalities;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    String it = (String) item$iv$iv;
                    String lowerCase = it.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    destination$iv$iv.add(lowerCase);
                }
                listEmptyList = (List) destination$iv$iv;
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            List mods = listEmptyList;
            if (mods.contains("image")) {
                return resolveImageLabel;
            }
            if (mods.contains("audio")) {
                return resolveAudioLabel;
            }
            if (mods.contains("video")) {
                return resolveVideoLabel;
            }
            return null;
        }

        private static final ModelEntry invoke$entryById(State<ProviderConfig> state, String entryId) {
            Object element$iv;
            Iterable $this$firstOrNull$iv = invoke$lambda$19(state).getModelEntries();
            Iterator it = $this$firstOrNull$iv.iterator();
            while (it.hasNext()) {
                element$iv = it.next();
                ModelEntry it2 = (ModelEntry) element$iv;
                if (Intrinsics.areEqual(it2.getId(), entryId)) {
                    return (ModelEntry) element$iv;
                }
            }
            element$iv = null;
            return (ModelEntry) element$iv;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:27:0x006b  */
        /* JADX WARN: Code duplicated, block: B:30:0x0073  */
        /* JADX WARN: Code duplicated, block: B:31:0x008d  */
        public static final Unit invoke$lambda$29$lambda$28(ChatViewModel $viewModel, State $availableGroups$delegate, State $config$delegate, String $resolveImageLabel, String $resolveAudioLabel, String $resolveVideoLabel, MutableState $pendingNonTextSelection$delegate, MutableState $showModelPicker$delegate, String groupId) {
            String strInvoke$nonTextLabelFor;
            Object element$iv;
            ModelEntry modelEntryInvoke$entryById;
            ModelEntry firstEntry;
            String label;
            LLMModel p0;
            List memberEntryIds;
            ModelGroup it;
            Intrinsics.checkNotNullParameter(groupId, "groupId");
            Iterable $this$firstOrNull$iv = ChatScreenKt.ChatScreen$lambda$48($availableGroups$delegate);
            Iterator it2 = $this$firstOrNull$iv.iterator();
            do {
                strInvoke$nonTextLabelFor = null;
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it2.next();
                it = (ModelGroup) element$iv;
            } while (!Intrinsics.areEqual(it.getId(), groupId));
            ModelGroup group = (ModelGroup) element$iv;
            if (group != null && (memberEntryIds = group.getMemberEntryIds()) != null) {
                Iterator it3 = memberEntryIds.iterator();
                do {
                    if (it3.hasNext()) {
                        modelEntryInvoke$entryById = invoke$entryById($config$delegate, (String) it3.next());
                    }
                } while (modelEntryInvoke$entryById == null);
                firstEntry = modelEntryInvoke$entryById;
                if (firstEntry == null && (p0 = firstEntry.getModel()) != null) {
                    strInvoke$nonTextLabelFor = invoke$nonTextLabelFor($resolveImageLabel, $resolveAudioLabel, $resolveVideoLabel, p0);
                }
                label = strInvoke$nonTextLabelFor;
                if (label != null) {
                    $viewModel.selectGroup(groupId);
                    ChatScreenKt.ChatScreen$lambda$106($showModelPicker$delegate, false);
                } else {
                    $pendingNonTextSelection$delegate.setValue(new PendingNonTextSelection.Group(groupId, firstEntry.getModel().getDisplayName(), label));
                }
                return Unit.INSTANCE;
            }
            modelEntryInvoke$entryById = null;
            firstEntry = modelEntryInvoke$entryById;
            if (firstEntry == null) {
            }
            label = strInvoke$nonTextLabelFor;
            if (label != null) {
                $viewModel.selectGroup(groupId);
                ChatScreenKt.ChatScreen$lambda$106($showModelPicker$delegate, false);
            } else {
                $pendingNonTextSelection$delegate.setValue(new PendingNonTextSelection.Group(groupId, firstEntry.getModel().getDisplayName(), label));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public static final Unit invoke$lambda$32$lambda$31(ChatViewModel $viewModel, State $config$delegate, String $resolveImageLabel, String $resolveAudioLabel, String $resolveVideoLabel, MutableState $pendingNonTextSelection$delegate, MutableState $showModelPicker$delegate, String groupId, String entryId) throws NoWhenBranchMatchedException {
            LLMModel p0;
            Intrinsics.checkNotNullParameter(groupId, "groupId");
            Intrinsics.checkNotNullParameter(entryId, "entryId");
            ModelEntry entry = invoke$entryById($config$delegate, entryId);
            String label = (entry == null || (p0 = entry.getModel()) == null) ? null : invoke$nonTextLabelFor($resolveImageLabel, $resolveAudioLabel, $resolveVideoLabel, p0);
            if (entry == null || label == null) {
                $viewModel.selectGroupEntry(groupId, entryId);
                ChatScreenKt.ChatScreen$lambda$106($showModelPicker$delegate, false);
            } else {
                $pendingNonTextSelection$delegate.setValue(new PendingNonTextSelection.GroupEntry(groupId, entryId, entry.getModel().getDisplayName(), label));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$35$lambda$34(ChatViewModel $viewModel, State $config$delegate, String $resolveImageLabel, String $resolveAudioLabel, String $resolveVideoLabel, MutableState $pendingNonTextSelection$delegate, MutableState $showModelPicker$delegate, String entryId) {
            LLMModel p0;
            Intrinsics.checkNotNullParameter(entryId, "entryId");
            ModelEntry entry = invoke$entryById($config$delegate, entryId);
            String label = (entry == null || (p0 = entry.getModel()) == null) ? null : invoke$nonTextLabelFor($resolveImageLabel, $resolveAudioLabel, $resolveVideoLabel, p0);
            if (entry == null || label == null) {
                $viewModel.selectEntry(entryId);
                ChatScreenKt.ChatScreen$lambda$106($showModelPicker$delegate, false);
            } else {
                $pendingNonTextSelection$delegate.setValue(new PendingNonTextSelection.Entry(entryId, entry.getModel().getDisplayName(), label));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$37$lambda$36(MutableState $showModelPicker$delegate) {
            ChatScreenKt.ChatScreen$lambda$106($showModelPicker$delegate, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$39$lambda$38(Function0 $reopenModelPickerOnResume, Function0 $onModelGroupsClick, MutableState $showModelPicker$delegate) {
            ChatScreenKt.ChatScreen$lambda$106($showModelPicker$delegate, false);
            $reopenModelPickerOnResume.invoke();
            $onModelGroupsClick.invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$41$lambda$40(Function0 $reopenModelPickerOnResume, Function1 $onEditProviderClick, MutableState $showModelPicker$delegate, String instanceId) {
            Intrinsics.checkNotNullParameter(instanceId, "instanceId");
            ChatScreenKt.ChatScreen$lambda$106($showModelPicker$delegate, false);
            $reopenModelPickerOnResume.invoke();
            $onEditProviderClick.invoke(instanceId);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$46$lambda$43$lambda$42(MutableState $pendingNonTextSelection$delegate) {
            $pendingNonTextSelection$delegate.setValue(null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public static final Unit invoke$lambda$46$lambda$45$lambda$44(PendingNonTextSelection $pending, ChatViewModel $viewModel, MutableState $pendingNonTextSelection$delegate, MutableState $showModelPicker$delegate) throws NoWhenBranchMatchedException {
            if ($pending instanceof PendingNonTextSelection.Group) {
                $viewModel.selectGroup(((PendingNonTextSelection.Group) $pending).getGroupId());
            } else if ($pending instanceof PendingNonTextSelection.GroupEntry) {
                $viewModel.selectGroupEntry(((PendingNonTextSelection.GroupEntry) $pending).getGroupId(), ((PendingNonTextSelection.GroupEntry) $pending).getEntryId());
            } else if ($pending instanceof PendingNonTextSelection.Entry) {
                $viewModel.selectEntry(((PendingNonTextSelection.Entry) $pending).getEntryId());
            } else {
                throw new NoWhenBranchMatchedException();
            }
            $pendingNonTextSelection$delegate.setValue(null);
            ChatScreenKt.ChatScreen$lambda$106($showModelPicker$delegate, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$49$lambda$48$lambda$47(MutableState $previewUrl$delegate) {
            ChatScreenKt.ChatScreen$lambda$293($previewUrl$delegate, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$56$lambda$51$lambda$50(WebViewHolder $holder, MutableState $htmlPreviewHolder$delegate, MutableState $htmlPreviewFallbackTitle$delegate, MutableState $htmlPreviewFullscreen$delegate) {
            $holder.destroy();
            ChatScreenKt.ChatScreen$lambda$296($htmlPreviewHolder$delegate, null);
            ChatScreenKt.ChatScreen$lambda$299($htmlPreviewFallbackTitle$delegate, "");
            ChatScreenKt.ChatScreen$lambda$302($htmlPreviewFullscreen$delegate, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$56$lambda$53$lambda$52(WebViewHolder $holder, MutableState $htmlPreviewFullscreen$delegate) {
            $holder.detach();
            ChatScreenKt.ChatScreen$lambda$302($htmlPreviewFullscreen$delegate, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$56$lambda$55$lambda$54(WebViewHolder $holder, MutableState $htmlPreviewFullscreen$delegate) {
            $holder.detach();
            ChatScreenKt.ChatScreen$lambda$302($htmlPreviewFullscreen$delegate, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$59$lambda$58$lambda$57(MutableState $previewImageGallery$delegate) {
            ChatScreenKt.ChatScreen$lambda$308($previewImageGallery$delegate, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$62$lambda$61$lambda$60(MutableState $previewVideoFile$delegate) {
            ChatScreenKt.ChatScreen$lambda$311($previewVideoFile$delegate, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$65$lambda$64$lambda$63(MutableState $webAppSheetTarget$delegate) {
            ChatScreenKt.ChatScreen$lambda$314($webAppSheetTarget$delegate, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ThinkingLevelBadge(final ThinkingLevel level, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1726910067);
        ComposerKt.sourceInformation($composer2, "C(ThinkingLevelBadge)8732@549123L7,8734@549245L11,8741@549590L11,8735@549278L1156:ChatScreen.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(level) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1726910067, $dirty2, -1, "com.openminis.app.ui.chat.ThinkingLevelBadge (ChatScreen.kt:8731)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            long badgeColor = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(2));
            Modifier modifier$iv$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape(ATTACHMENT_PICK_LIMIT)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), Dp.constructor-impl(5), Dp.constructor-impl(1));
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontal, centerVertically, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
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
            int i2 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1701666631, "C8746@549824L368,8754@550201L227:ChatScreen.kt#6dln9g");
            IconKt.Icon-ww6aTOc(LightbulbKt.getLightbulb(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(9)), level.isEnabled() ? badgeColor : Color.copy-wmQWz5c$default(badgeColor, 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer2, 432, 0);
            TextKt.Text--4IGK_g(ThinkingLevelLocalizedKt.localizedName(level, context), (Modifier) null, badgeColor, TextUnitKt.getSp(9), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(11), 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 199680, 3078, 121810);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda33
                public final Object invoke(Object obj, Object obj2) {
                    return ChatScreenKt.ThinkingLevelBadge$lambda$334(level, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ThinkingLevelSheet(final ThinkingLevel currentLevel, final List<? extends ThinkingLevel> list, final Function1<? super ThinkingLevel, Unit> function1, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-986670378);
        ComposerKt.sourceInformation($composer2, "C(ThinkingLevelSheet)P(1!1,3)8782@551292L190,8786@551534L2354,8786@551487L2401:ChatScreen.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(currentLevel) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(list) ? 32 : 16;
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
                ComposerKt.traceEventStart(-986670378, $dirty2, -1, "com.openminis.app.ui.chat.ThinkingLevelSheet (ChatScreen.kt:8778)");
            }
            $composer2.startReplaceGroup(613050459);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(list);
            int $i$f$cache = 0;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                List listListOf = CollectionsKt.listOf(ThinkingLevel.OFF);
                List<? extends ThinkingLevel> $this$filter$iv = list;
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    boolean invalid$iv2 = invalid$iv;
                    int $i$f$cache2 = $i$f$cache;
                    ThinkingLevel it = (ThinkingLevel) element$iv$iv;
                    if (it != ThinkingLevel.OFF) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                    invalid$iv = invalid$iv2;
                    $i$f$cache = $i$f$cache2;
                }
                Object value$iv = CollectionsKt.plus(listListOf, (List) destination$iv$iv);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            List rows = (List) it$iv;
            $composer2.endReplaceGroup();
            ModalBottomSheetKt.ModalBottomSheet-dYc4hso(function0, (Modifier) null, (SheetState) null, 0.0f, (Shape) null, 0L, 0L, 0.0f, 0L, (Function2) null, (Function2) null, (ModalBottomSheetProperties) null, ComposableLambdaKt.rememberComposableLambda(-2029537037, true, new AnonymousClass1(rows, currentLevel, function1), $composer2, 54), $composer2, ($dirty2 >> 9) & 14, 384, 4094);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return ChatScreenKt.ThinkingLevelSheet$lambda$337(currentLevel, list, function1, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatScreenKt$ThinkingLevelSheet$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatScreen.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ ThinkingLevel $currentLevel;
        final /* synthetic */ Function1<ThinkingLevel, Unit> $onSelect;
        final /* synthetic */ List<ThinkingLevel> $rows;

        AnonymousClass1(List<? extends ThinkingLevel> list, ThinkingLevel thinkingLevel, Function1<? super ThinkingLevel, Unit> function1) {
            this.$rows = list;
            this.$currentLevel = thinkingLevel;
            this.$onSelect = function1;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) throws NoWhenBranchMatchedException {
            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void invoke(ColumnScope $this$ModalBottomSheet, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
            Function0 factory$iv$iv$iv;
            boolean isSelected;
            Function0 factory$iv$iv$iv2;
            Intrinsics.checkNotNullParameter($this$ModalBottomSheet, "$this$ModalBottomSheet");
            ComposerKt.sourceInformation($composer, "C8787@551544L2338:ChatScreen.kt#6dln9g");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2029537037, $changed, -1, "com.openminis.app.ui.chat.ThinkingLevelSheet.<anonymous> (ChatScreen.kt:8787)");
            }
            Modifier modifier$iv = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(ChatScreenKt.MAX_FAB_UP_SEEK_PROBES), 7, (Object) null);
            Iterable iterable = this.$rows;
            ThinkingLevel thinkingLevel = this.$currentLevel;
            final Function1<ThinkingLevel, Unit> function1 = this.$onSelect;
            int $changed$iv = 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
            String str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier modifier$iv$iv = modifier$iv;
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            String str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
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
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i2 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1818083391, "C8789@551654L51,8792@551815L10,8788@551625L309,8795@551973L10,8795@551947L68,8796@552055L7:ChatScreen.kt#6dln9g");
            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.thinking_level_sheet_title, $composer, 0), PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(20), Dp.constructor-impl(8)), ChatColorsKt.getChatColors($composer, 0).getPrimaryText-0d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 199728, 0, 131024);
            DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, Dp.constructor-impl((float) 0.5d), ChatColorsKt.getChatColors($composer, 0).getToolBorder-0d7_KjU(), $composer, 48, 1);
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer);
            Context context = (Context) objConsume;
            $composer.startReplaceGroup(1465386907);
            ComposerKt.sourceInformation($composer, "*8809@552640L19,8805@552452L1406");
            Iterable $this$forEach$iv = iterable;
            int $i$f$forEach = 0;
            Iterator it = $this$forEach$iv.iterator();
            while (it.hasNext()) {
                Object element$iv = it.next();
                Iterable $this$forEach$iv2 = $this$forEach$iv;
                final ThinkingLevel level = (ThinkingLevel) element$iv;
                int $i$f$forEach2 = $i$f$forEach;
                if (level == ThinkingLevel.OFF) {
                    isSelected = !thinkingLevel.isEnabled();
                } else {
                    isSelected = thinkingLevel == level;
                }
                Iterator it2 = it;
                Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                Modifier modifier$iv$iv2 = modifier$iv$iv;
                ThinkingLevel thinkingLevel2 = thinkingLevel;
                int $changed$iv2 = $changed$iv;
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                $composer.startReplaceGroup(1415673901);
                ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changed(function1) | $composer.changed(level);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ThinkingLevelSheet$1$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return ChatScreenKt.AnonymousClass1.invoke$lambda$4$lambda$3$lambda$1$lambda$0(function1, level);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                Function1<ThinkingLevel, Unit> function2 = function1;
                Modifier modifier$iv$iv3 = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(modifierFillMaxWidth$default, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv, 15, (Object) null), Dp.constructor-impl(20), Dp.constructor-impl(14));
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, centerVertically, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv2 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, str);
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                String str3 = str;
                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv3);
                Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, str2);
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
                String str4 = str2;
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
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i4 = ((384 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u244_u24lambda_u243_u24lambda_u242 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -234520354, "C8815@552923L10,8812@552772L393,8820@553186L40,8824@553388L10,8821@553247L242:ChatScreen.kt#6dln9g");
                IconKt.Icon-ww6aTOc(LightbulbKt.getLightbulb(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), Color.copy-wmQWz5c$default(ChatColorsKt.getChatColors($composer, 0).getThinking-0d7_KjU(), level == ThinkingLevel.OFF ? 0.4f : 1.0f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer, 432, 0);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(ChatScreenKt.MAX_FAB_UP_SEEK_PROBES)), $composer, 6);
                TextKt.Text--4IGK_g(ThinkingLevelLocalizedKt.localizedName(level, context), RowScope.weight$default($this$invoke_u24lambda_u244_u24lambda_u243_u24lambda_u242, Modifier.Companion, 1.0f, false, 2, (Object) null), ChatColorsKt.getChatColors($composer, 0).getPrimaryText-0d7_KjU(), TextUnitKt.getSp(15), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3072, 0, 131056);
                $composer.startReplaceGroup(1932120355);
                ComposerKt.sourceInformation($composer, "8831@553711L10,8828@553552L266");
                if (isSelected) {
                    IconKt.Icon-ww6aTOc(CheckKt.getCheck(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), ChatColorsKt.getChatColors($composer, 0).getThinking-0d7_KjU(), $composer, 432, 0);
                }
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                thinkingLevel = thinkingLevel2;
                $changed$iv = $changed$iv2;
                function1 = function2;
                $this$forEach$iv = $this$forEach$iv2;
                $i$f$forEach = $i$f$forEach2;
                it = it2;
                modifier$iv$iv = modifier$iv$iv2;
                str = str3;
                str2 = str4;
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
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3$lambda$1$lambda$0(Function1 $onSelect, ThinkingLevel $level) {
            $onSelect.invoke($level);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final String speedTierLabel(SpeedTier tier, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        int i;
        $composer.startReplaceGroup(745469477);
        ComposerKt.sourceInformation($composer, "C(speedTierLabel)8845@554030L282:ChatScreen.kt#6dln9g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(745469477, $changed, -1, "com.openminis.app.ui.chat.speedTierLabel (ChatScreen.kt:8845)");
        }
        switch (WhenMappings.$EnumSwitchMapping$1[tier.ordinal()]) {
            case SendReturnMode.PREF_SEND /* 1 */:
                i = R.string.chat_speed_standard;
                break;
            case 2:
                i = R.string.chat_speed_fast;
                break;
            case 3:
                i = R.string.chat_speed_ultrafast;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        String strStringResource = StringResources_androidKt.stringResource(i, $composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return strStringResource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SpeedTierMenuGlyph(final SpeedTier tier, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-524232949);
        ComposerKt.sourceInformation($composer2, "C(SpeedTierMenuGlyph)8860@554637L74:ChatScreen.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(tier) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-524232949, $dirty2, -1, "com.openminis.app.ui.chat.SpeedTierMenuGlyph (ChatScreen.kt:8859)");
            }
            MenuItemIconKt.MenuItemIcon-iJQMabo(SpeedTierIcons.INSTANCE.forTier(tier), 0L, $composer2, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda44
                public final Object invoke(Object obj, Object obj2) {
                    return ChatScreenKt.SpeedTierMenuGlyph$lambda$338(tier, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: SpeedTierNavBadge-KmRG4DE, reason: not valid java name */
    public static final void m167SpeedTierNavBadgeKmRG4DE(final SpeedTier tier, long textSize, Composer $composer, final int $changed, final int i) {
        long j;
        long textSize2;
        Composer $composer2 = $composer.startRestartGroup(1456592697);
        ComposerKt.sourceInformation($composer2, "C(SpeedTierNavBadge)P(1,0:c#ui.unit.TextUnit)8878@555689L7,8879@555713L451,8890@556274L20,8888@556169L222:ChatScreen.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(tier) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            j = textSize;
        } else if (($changed & 48) == 0) {
            j = textSize;
            $dirty |= $composer2.changed(j) ? 32 : 16;
        } else {
            j = textSize;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            long textSize3 = i2 != 0 ? TextUnitKt.getSp(11) : j;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1456592697, $dirty2, -1, "com.openminis.app.ui.chat.SpeedTierNavBadge (ChatScreen.kt:8871)");
            }
            if (tier == SpeedTier.STANDARD) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final long j2 = textSize3;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda51
                        public final Object invoke(Object obj, Object obj2) {
                            return ChatScreenKt.SpeedTierNavBadge_KmRG4DE$lambda$339(tier, j2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            CompositionLocal this_$iv = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Density density = (Density) objConsume;
            $composer2.startReplaceGroup(-1598319942);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(density) | (($dirty2 & 112) == 32);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Paint $this$SpeedTierNavBadge_KmRG4DE_u24lambda_u24343_u24lambda_u24341 = new Paint(1);
                $this$SpeedTierNavBadge_KmRG4DE_u24lambda_u24343_u24lambda_u24341.setTextSize(Float.valueOf(density.toPx--R2X_6o(textSize3)).floatValue());
                Rect bounds = new Rect();
                $this$SpeedTierNavBadge_KmRG4DE_u24lambda_u24343_u24lambda_u24341.getTextBounds("H", 0, 1, bounds);
                float ink = (float) Math.ceil(bounds.height());
                Object value$iv = Dp.box-impl(density.toDp-u2uoSUM(SpeedTierIcons.INSTANCE.boltBoxForInk(ink)));
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            float boxDp = ((Dp) it$iv).unbox-impl();
            $composer2.endReplaceGroup();
            long textSize4 = textSize3;
            IconKt.Icon-ww6aTOc(SpeedTierIcons.INSTANCE.forTier(tier), speedTierLabel(tier, $composer2, $dirty2 & 14), SizeKt.size-3ABfNKs(Modifier.Companion, boxDp), OmegaTokens.INSTANCE.getWarn-0d7_KjU(), $composer2, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            textSize2 = textSize4;
        } else {
            $composer2.skipToGroupEnd();
            textSize2 = j;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            final long j3 = textSize2;
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatScreenKt$$ExternalSyntheticLambda52
                public final Object invoke(Object obj, Object obj2) {
                    return ChatScreenKt.SpeedTierNavBadge_KmRG4DE$lambda$344(tier, j3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final boolean hasMovableShareContent(String inputText, int attachmentCount) {
        Intrinsics.checkNotNullParameter(inputText, "inputText");
        return !StringsKt.isBlank(inputText) || attachmentCount > 0;
    }
}
