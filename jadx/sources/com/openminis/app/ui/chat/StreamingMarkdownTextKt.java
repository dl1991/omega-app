package com.openminis.app.ui.chat;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.Log;
import android.widget.Toast;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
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
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.InlineTextContent;
import androidx.compose.foundation.text.InlineTextContentKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AudiotrackKt;
import androidx.compose.material.icons.filled.CheckKt;
import androidx.compose.material.icons.filled.ContentCopyKt;
import androidx.compose.material.icons.filled.PauseKt;
import androidx.compose.material.icons.filled.PlayArrowKt;
import androidx.compose.material.icons.filled.PlayCircleFilledKt;
import androidx.compose.material.icons.filled.VideocamKt;
import androidx.compose.material.icons.outlined.BrokenImageKt;
import androidx.compose.material3.CheckboxDefaults;
import androidx.compose.material3.CheckboxKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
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
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScopeKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.RenderEffect;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.layer.GraphicsLayerKt;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ClipboardManager;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TextToolbar;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.Placeholder;
import androidx.compose.ui.text.PlaceholderVerticalAlign;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextMeasurer;
import androidx.compose.ui.text.TextMeasurerHelperKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.unit.TextUnitType;
import androidx.core.content.FileProvider;
import coil.compose.AsyncImagePainter;
import coil.compose.EqualityDelegate;
import coil.compose.SingletonSubcomposeAsyncImageKt;
import coil.compose.SubcomposeAsyncImageKt;
import coil.compose.SubcomposeAsyncImageScope;
import coil.request.ImageRequest;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import com.openminis.app.agent.userask.UserAskNotificationPlan;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.sandbox.PRootKernel;
import com.openminis.app.ui.DisplayBitmapLimits;
import com.openminis.app.ui.chat.search.ChatSearchHighlightsKt;
import com.openminis.app.ui.chat.search.ChatSearchMarkdown;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.markdown.InlineHtmlTags;
import com.openminis.app.ui.media.InlineMediaPlayerKt;
import com.openminis.app.ui.theme.ChatColorsKt;
import com.openminis.app.ui.theme.ChatPalette;
import java.io.File;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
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
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.coroutines.sync.SemaphoreKt;

/* JADX INFO: compiled from: StreamingMarkdownText.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000 \u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a \u0010\b\u001a\u00020\t2\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\u0002\b\fH\u0003¢\u0006\u0002\u0010\r\u001a\r\u0010\u000e\u001a\u00020\u000fH\u0003¢\u0006\u0002\u0010\u0010\u001a\r\u0010\u0011\u001a\u00020\u0012H\u0003¢\u0006\u0002\u0010\u0013\u001a7\u00102\u001a\u0002032\u0006\u00104\u001a\u00020)2\u0006\u00105\u001a\u00020)2\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u00172\u0006\u00109\u001a\u00020\u0017H\u0002¢\u0006\u0004\b:\u0010;\u001a\u008b\u0001\u0010<\u001a\u00020\t2\u0006\u0010=\u001a\u00020>2\b\b\u0002\u0010?\u001a\u00020@2\b\b\u0002\u00104\u001a\u00020)2\b\b\u0002\u00105\u001a\u00020)2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010B2\b\b\u0002\u0010C\u001a\u00020\u000f2\b\b\u0002\u0010D\u001a\u00020E2\b\b\u0002\u0010F\u001a\u00020G2\u0014\b\u0002\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020J0I2\b\b\u0002\u0010K\u001a\u00020L2\n\b\u0002\u0010M\u001a\u0004\u0018\u00010NH\u0003¢\u0006\u0004\bO\u0010P\u001a\u0010\u0010Q\u001a\u00020R2\u0006\u0010\n\u001a\u00020\u001bH\u0002\u001a3\u0010S\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u001b2\u0006\u0010T\u001a\u00020L2\b\b\u0002\u0010?\u001a\u00020@2\n\b\u0002\u0010U\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0002\u0010V\u001a'\u0010W\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u001b2\u0006\u0010T\u001a\u00020L2\b\b\u0002\u0010?\u001a\u00020@H\u0003¢\u0006\u0002\u0010X\u001a)\u0010Y\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u001b2\b\b\u0002\u0010?\u001a\u00020@2\b\b\u0002\u0010Z\u001a\u00020[H\u0007¢\u0006\u0002\u0010\\\u001a\u0014\u0010]\u001a\b\u0012\u0004\u0012\u00020\u001b0^2\u0006\u0010\n\u001a\u00020\u001b\u001a\u0010\u0010_\u001a\u00020L2\u0006\u0010`\u001a\u00020\u001bH\u0002\u001a$\u0010a\u001a\b\u0012\u0004\u0012\u00020\u001b0^2\f\u0010b\u001a\b\u0012\u0004\u0012\u00020\u001b0^2\b\b\u0002\u0010c\u001a\u00020E\u001a3\u0010d\u001a\u00020\t2\u0006\u0010e\u001a\u00020\u001b2\u0006\u0010T\u001a\u00020L2\b\b\u0002\u0010?\u001a\u00020@2\n\b\u0002\u0010U\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0002\u0010V\u001a'\u0010f\u001a\u00020\t2\u0006\u0010e\u001a\u00020\u001b2\u0006\u0010T\u001a\u00020L2\b\b\u0002\u0010?\u001a\u00020@H\u0003¢\u0006\u0002\u0010X\u001a/\u0010k\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0^\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0l\u0012\u0006\u0012\u0004\u0018\u00010m0 H\u0001¢\u0006\u0002\u0010n\u001a\u001e\u0010o\u001a\u00020\u001b2\u0006\u0010p\u001a\u00020\u001b2\f\u0010q\u001a\b\u0012\u0004\u0012\u00020\u001b0^H\u0000\u001a\u0016\u0010r\u001a\b\u0012\u0004\u0012\u00020s0^2\u0006\u0010\n\u001a\u00020\u001bH\u0002\u001a*\u0010v\u001a\u00020\t2\b\u0010w\u001a\u0004\u0018\u00010\u001b2\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\u0002\b\fH\u0003¢\u0006\u0002\u0010x\u001a\u0010\u0010z\u001a\u00020>2\u0006\u0010=\u001a\u00020\u001bH\u0001\u001a\u0016\u0010{\u001a\b\u0012\u0004\u0012\u00020|0^2\u0006\u0010e\u001a\u00020\u001bH\u0000\u001a#\u0010\u0080\u0001\u001a\u00020s2\u0007\u0010\u0081\u0001\u001a\u00020\u001b2\u0007\u0010\u0082\u0001\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020\u001bH\u0002\u001a\u0012\u0010\u0090\u0001\u001a\u00020L2\u0007\u0010\u0091\u0001\u001a\u00020\u001bH\u0002\u001a\u0017\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020s0^2\u0006\u0010=\u001a\u00020\u001bH\u0002\u001a\u0012\u0010\u0093\u0001\u001a\u00020L2\u0007\u0010\u0094\u0001\u001a\u00020\u001bH\u0002\u001a\u0017\u0010\u0095\u0001\u001a\b\u0012\u0004\u0012\u00020s0^2\u0006\u0010=\u001a\u00020\u001bH\u0002\u001a\u000f\u0010\u0096\u0001\u001a\u00030\u0097\u0001*\u00030\u0097\u0001H\u0002\u001a\u0017\u0010\u0098\u0001\u001a\b\u0012\u0004\u0012\u00020s0^2\u0006\u0010=\u001a\u00020\u001bH\u0002\u001a\u000f\u0010\u0096\u0001\u001a\u00030\u0099\u0001*\u00030\u0099\u0001H\u0002\u001a)\u0010\u009a\u0001\u001a\u0004\u0018\u00010E2\r\u0010\u009b\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0^2\u0007\u0010\u009c\u0001\u001a\u00020EH\u0002¢\u0006\u0003\u0010\u009d\u0001\u001a\u001a\u0010 \u0001\u001a\u00020E2\u0006\u0010\n\u001a\u00020\u001b2\u0007\u0010¡\u0001\u001a\u00020EH\u0002\u001a\u0017\u0010¢\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0^2\u0006\u0010\n\u001a\u00020\u001bH\u0000\u001a\u0017\u0010£\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0^2\u0006\u0010\n\u001a\u00020\u001bH\u0000\u001a\u001e\u0010¤\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0^2\r\u0010¥\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0^H\u0000\u001a\u001a\u0010¦\u0001\u001a\u00020E2\u0006\u0010\n\u001a\u00020\u001b2\u0007\u0010§\u0001\u001a\u00020EH\u0000\u001a\u001a\u0010¨\u0001\u001a\u00020L2\u0006\u0010\n\u001a\u00020\u001b2\u0007\u0010¡\u0001\u001a\u00020EH\u0000\u001a\u0012\u0010©\u0001\u001a\u00020L2\u0007\u0010ª\u0001\u001a\u00020\u001bH\u0002\u001a(\u0010«\u0001\u001a\b\u0012\u0004\u0012\u00020s0^2\u0006\u0010\n\u001a\u00020\u001b2\b\u0010¬\u0001\u001a\u00030\u00ad\u0001H\u0082@¢\u0006\u0003\u0010®\u0001\u001a\u001e\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020s0^2\u0006\u0010\n\u001a\u00020\u001bH\u0082@¢\u0006\u0003\u0010°\u0001\u001a\u0019\u0010±\u0001\u001a\t\u0012\u0005\u0012\u00030²\u00010^2\u0007\u0010³\u0001\u001a\u00020\u001bH\u0000\u001a\u0019\u0010´\u0001\u001a\u00030µ\u00012\r\u0010\u009b\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0^H\u0000\u001a\u0018\u0010¶\u0001\u001a\u00020\t2\u0007\u0010·\u0001\u001a\u00020sH\u0003¢\u0006\u0003\u0010¸\u0001\u001a5\u0010¹\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020J0I2\u0006\u00104\u001a\u00020)2\r\u0010º\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0^H\u0003¢\u0006\u0006\b»\u0001\u0010¼\u0001\u001a#\u0010½\u0001\u001a\u00020\t2\u0007\u0010\u0094\u0001\u001a\u00020\u001b2\u0006\u00104\u001a\u00020)H\u0003¢\u0006\u0006\b¾\u0001\u0010¿\u0001\u001a*\u0010À\u0001\u001a\u00020\t2\b\u0010Á\u0001\u001a\u00030\u0097\u00012\u0007\u0010Â\u0001\u001a\u00020\u00122\u0006\u0010?\u001a\u00020@H\u0003¢\u0006\u0003\u0010Ã\u0001\u001aC\u0010À\u0001\u001a\u00020\t2\u0006\u0010=\u001a\u00020\u001b2\r\u0010Ä\u0001\u001a\b\u0012\u0004\u0012\u00020s0^2\u0007\u0010Â\u0001\u001a\u00020\u00122\u0006\u0010?\u001a\u00020@2\u0007\u0010Å\u0001\u001a\u00020\u000fH\u0003¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001\u001a\u0018\u0010È\u0001\u001a\u00020\t2\u0007\u0010\u0094\u0001\u001a\u00020\u001bH\u0003¢\u0006\u0003\u0010É\u0001\u001a\u001a\u0010Ê\u0001\u001a\u00020\t2\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u001bH\u0003¢\u0006\u0003\u0010É\u0001\u001a+\u0010Ë\u0001\u001a\u0005\u0018\u00010Ì\u00012\b\u0010Í\u0001\u001a\u00030Î\u00012\u0006\u0010$\u001a\u00020\u001b2\u000b\b\u0002\u0010Ï\u0001\u001a\u0004\u0018\u00010\u001bH\u0000\u001a\u0011\u0010Ð\u0001\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020\u001bH\u0002\u001a&\u0010Ñ\u0001\u001a\u00020\t2\b\u0010Í\u0001\u001a\u00030Î\u00012\b\u0010Ò\u0001\u001a\u00030Ì\u00012\u0007\u0010Ó\u0001\u001a\u00020\u001bH\u0002\u001a\u0012\u0010Ô\u0001\u001a\u00020\u001b2\u0007\u0010Õ\u0001\u001a\u00020EH\u0002\u001a\u0019\u0010Ö\u0001\u001a\u00020\t2\b\u0010·\u0001\u001a\u00030×\u0001H\u0003¢\u0006\u0003\u0010Ø\u0001\u001a\u0019\u0010Ù\u0001\u001a\u00020\t2\b\u0010·\u0001\u001a\u00030Ú\u0001H\u0003¢\u0006\u0003\u0010Û\u0001\u001a\u0019\u0010Þ\u0001\u001a\u00020\t2\b\u0010·\u0001\u001a\u00030ß\u0001H\u0003¢\u0006\u0003\u0010à\u0001\u001a\u0019\u0010á\u0001\u001a\u00020\t2\b\u0010·\u0001\u001a\u00030ß\u0001H\u0003¢\u0006\u0003\u0010à\u0001\u001a\u0011\u0010ä\u0001\u001a\u00020E2\u0006\u0010=\u001a\u00020\u001bH\u0001\u001a\u001a\u0010å\u0001\u001a\u00020>2\u0006\u0010=\u001a\u00020\u001b2\u0007\u0010Â\u0001\u001a\u00020\u0012H\u0002\u001a2\u0010æ\u0001\u001a\u00020E*\u00030ç\u00012\u0006\u0010=\u001a\u00020\u001b2\u0007\u0010è\u0001\u001a\u00020E2\u0007\u0010Â\u0001\u001a\u00020\u00122\b\u0010é\u0001\u001a\u00030ê\u0001H\u0002\u001a\u001f\u0010ë\u0001\u001a\u00020E*\u00030ç\u00012\u0006\u0010=\u001a\u00020\u001b2\u0007\u0010è\u0001\u001a\u00020EH\u0002\u001a\u0014\u0010ì\u0001\u001a\u00030í\u00012\b\u0010î\u0001\u001a\u00030ï\u0001H\u0002\u001a\u001f\u0010ð\u0001\u001a\u00020\t*\u00030ç\u00012\u0006\u0010=\u001a\u00020\u001b2\u0007\u0010Â\u0001\u001a\u00020\u0012H\u0002\u001a\u001a\u0010ñ\u0001\u001a\u00020E2\u0006\u0010=\u001a\u00020\u001b2\u0007\u0010\u009c\u0001\u001a\u00020EH\u0002\u001a\u0012\u0010ó\u0001\u001a\u00020\u001b2\u0007\u0010\u0094\u0001\u001a\u00020\u001bH\u0000\u001a0\u0010ô\u0001\u001a\u000f\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020)0õ\u00012\u0007\u0010\u0094\u0001\u001a\u00020\u001b2\u0006\u00104\u001a\u00020)H\u0000¢\u0006\u0006\bö\u0001\u0010÷\u0001\u001a\u0017\u0010ø\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0^2\u0006\u0010=\u001a\u00020\u001bH\u0000\u001a\u001a\u0010ù\u0001\u001a\u00020E2\u0006\u0010=\u001a\u00020\u001b2\u0007\u0010\u009c\u0001\u001a\u00020EH\u0002\u001a\u0012\u0010ú\u0001\u001a\u00020L2\u0007\u0010\u0094\u0001\u001a\u00020\u001bH\u0002\u001a\u0011\u0010û\u0001\u001a\u00020L2\u0006\u0010\n\u001a\u00020\u001bH\u0002\u001a\u001a\u0010ü\u0001\u001a\t\u0012\u0005\u0012\u00030ý\u00010^2\b\u0010þ\u0001\u001a\u00030ÿ\u0001H\u0000\u001a1\u0010\u0080\u0002\u001a\u0005\u0018\u00010\u0081\u00022\b\u0010þ\u0001\u001a\u00030ÿ\u00012\u0007\u0010ª\u0001\u001a\u00020E2\u0007\u0010\u0082\u0002\u001a\u00020E2\u0007\u0010¡\u0001\u001a\u00020EH\u0002\u001a6\u0010\u0083\u0002\u001a\u001d\u0012\u0019\u0012\u0017\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u001b0\u0084\u0002\u0012\u0005\u0012\u00030ý\u00010õ\u00010^2\u0006\u0010=\u001a\u00020>2\b\u0010þ\u0001\u001a\u00030ÿ\u0001H\u0000\"\u0019\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u001c\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0004\"\u0010\u0010\u0014\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015\"\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0004\"%\u0010\u0019\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\t\u0018\u00010\u001a0\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0004\"%\u0010\u001d\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\t\u0018\u00010\u001a0\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0004\"I\u0010\u001f\u001a:\u00126\u00124\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\t\u0018\u00010 0\u0001¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0004\"\u0019\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0001¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0004\"\u0010\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015\"\u0010\u0010*\u001a\u00020)X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015\"\u0014\u0010+\u001a\u00020)8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\u0010\"\u0014\u0010-\u001a\u00020)8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u0010\"\u0010\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0004\n\u0002\u00101\"\u000e\u0010g\u001a\u00020EX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010h\u001a\u00020EX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010i\u001a\u00020EX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010j\u001a\u00020EX\u0082T¢\u0006\u0002\n\u0000\"\u001c\u0010t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bu\u0010\u0004\"\u000e\u0010y\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010}\u001a\b\u0012\u0004\u0012\u00020\u001b0~X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\u001b0~X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0083\u0001\u001a\u00030\u0084\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0085\u0001\u001a\u00030\u0084\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0086\u0001\u001a\u00030\u0084\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0087\u0001\u001a\u00030\u0084\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0088\u0001\u001a\u00030\u0084\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0089\u0001\u001a\u00030\u0084\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u008a\u0001\u001a\u00030\u0084\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u008b\u0001\u001a\u00030\u0084\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u008c\u0001\u001a\u00030\u0084\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u008d\u0001\u001a\u00030\u0084\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u008e\u0001\u001a\u00030\u0084\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u008f\u0001\u001a\u00030\u0084\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u009e\u0001\u001a\u00030\u009f\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"*\u0010Ü\u0001\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\t\u0018\u00010\u001a0\u0001X\u0080\u0004¢\u0006\t\n\u0000\u001a\u0005\bÝ\u0001\u0010\u0004\"\u000f\u0010â\u0001\u001a\u00020\u0017X\u0082T¢\u0006\u0002\n\u0000\"\u000f\u0010ã\u0001\u001a\u00020EX\u0082T¢\u0006\u0002\n\u0000\"\u000f\u0010ò\u0001\u001a\u00020\u001bX\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0085\u0002²\u0006\u000b\u0010\u0086\u0002\u001a\u00020EX\u008a\u008e\u0002²\u0006\f\u0010\u0087\u0002\u001a\u00030\u0088\u0002X\u008a\u0084\u0002²\u0006\u000b\u0010\u0089\u0002\u001a\u00020\u001bX\u008a\u0084\u0002²\u0006\u0011\u0010\u008a\u0002\u001a\b\u0012\u0004\u0012\u00020s0^X\u008a\u008e\u0002²\u0006\u0011\u0010\u008a\u0002\u001a\b\u0012\u0004\u0012\u00020s0^X\u008a\u008e\u0002²\u0006\u0013\u0010\u008b\u0002\u001a\n\u0012\u0004\u0012\u00020s\u0018\u00010^X\u008a\u008e\u0002²\u0006\u000b\u0010\u0089\u0002\u001a\u00020\u001bX\u008a\u0084\u0002²\u0006\u0011\u0010\u008a\u0002\u001a\b\u0012\u0004\u0012\u00020s0^X\u008a\u008e\u0002²\u0006\u000b\u0010\u008c\u0002\u001a\u00020LX\u008a\u008e\u0002²\u0006\u000e\u0010þ\u0001\u001a\u0005\u0018\u00010\u008d\u0002X\u008a\u0084\u0002²\u0006\u0014\u0010\u008e\u0002\u001a\u000b\u0012\u0005\u0012\u00030\u008d\u0002\u0018\u00010^X\u008a\u0084\u0002²\u0006\u000b\u0010\u008f\u0002\u001a\u00020LX\u008a\u008e\u0002²\u0006\u000e\u0010\u0090\u0002\u001a\u0005\u0018\u00010\u0091\u0002X\u008a\u0084\u0002²\u0006\u000b\u0010\u0092\u0002\u001a\u00020LX\u008a\u008e\u0002²\u0006\u000b\u0010\u0093\u0002\u001a\u00020EX\u008a\u008e\u0002"}, d2 = {"LocalShardId", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lcom/openminis/app/ui/chat/TextShardId;", "getLocalShardId", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalShardSubIndexAllocator", "Lcom/openminis/app/ui/chat/ShardSubIndexAllocator;", "getLocalShardSubIndexAllocator", "ShardSubIndexScope", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "currentSelectionHighlightColor", "Landroidx/compose/ui/graphics/Color;", "(Landroidx/compose/runtime/Composer;I)J", "currentMdColors", "Lcom/openminis/app/ui/chat/MdColors;", "(Landroidx/compose/runtime/Composer;I)Lcom/openminis/app/ui/chat/MdColors;", "MdCodeLangColor", "J", "LocalMarkdownFontScale", "", "getLocalMarkdownFontScale", "LocalMarkdownUrlClickHandler", "Lkotlin/Function1;", "", "getLocalMarkdownUrlClickHandler", "LocalMarkdownBlankTapHandler", "getLocalMarkdownBlankTapHandler", "LocalMarkdownImageTapHandler", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "messageId", "url", "getLocalMarkdownImageTapHandler", "LocalMarkdownSessionId", "getLocalMarkdownSessionId", "BaseFontSizeDefault", "Landroidx/compose/ui/unit/TextUnit;", "BaseLineHeightDefault", "BaseFontSize", "getBaseFontSize", "BaseLineHeight", "getBaseLineHeight", "InlineCodeCornerRadius", "Landroidx/compose/ui/unit/Dp;", "F", "inlineCodeBand", "Lcom/openminis/app/ui/chat/InlineCodeBand;", "fontSize", "lineHeight", "density", "Landroidx/compose/ui/unit/Density;", "topInsetPx", "bottomInsetPx", "inlineCodeBand-RmwP4sA", "(JJLandroidx/compose/ui/unit/Density;FF)Lcom/openminis/app/ui/chat/InlineCodeBand;", "MdText", "text", "Landroidx/compose/ui/text/AnnotatedString;", "modifier", "Landroidx/compose/ui/Modifier;", "fontWeight", "Landroidx/compose/ui/text/font/FontWeight;", "color", "maxLines", "", "overflow", "Landroidx/compose/ui/text/style/TextOverflow;", "inlineContent", "", "Landroidx/compose/foundation/text/InlineTextContent;", "isAtomicSelectionUnit", "", "textAlign", "Landroidx/compose/ui/text/style/TextAlign;", "MdText-Pe0auvc", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/Modifier;JJLandroidx/compose/ui/text/font/FontWeight;JIILjava/util/Map;ZLandroidx/compose/ui/text/style/TextAlign;Landroidx/compose/runtime/Composer;III)V", "streamingThrottleFor", "", "StreamingMarkdownText", "isStreaming", "shardId", "(Ljava/lang/String;ZLandroidx/compose/ui/Modifier;Lcom/openminis/app/ui/chat/TextShardId;Landroidx/compose/runtime/Composer;II)V", "StreamingMarkdownTextBody", "(Ljava/lang/String;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "MarkdownDocument", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;II)V", "splitMarkdownIntoBlockTexts", "", "isFenceFragment", "fragment", "coalesceMarkdownFragments", "fragments", "maxChars", "MarkdownBlock", "rawText", "MarkdownBlockBody", "LIVE_FRAGMENT_DEGRADE_CHARS", "LIVE_FRAGMENT_TAIL_CHARS", "COLD_PARSE_OFFMAIN_THRESHOLD_CHARS", "COLD_PARSE_PREVIEW_CHARS", "rememberMarkdownPrewarmer", "Lkotlin/coroutines/Continuation;", "", "(Landroidx/compose/runtime/Composer;I)Lkotlin/jvm/functions/Function2;", "fencedCodeContent", "fenceLine", "contentLines", "parseMarkdownBlocksBlocking", "Lcom/openminis/app/ui/chat/MdBlock;", "LocalChatSearchPath", "getLocalChatSearchPath", "WithSearchPath", "path", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "chatSearchColors", "parseInlineForTest", "chatSearchMarkdownPieces", "Lcom/openminis/app/ui/chat/ChatSearchPiece;", "nativeVideoExts", "", "nativeAudioExts", "mediaBlockFrom", "raw", "alt", "inlineMediaRegex", "Lkotlin/text/Regex;", "thematicBreakRegex", "standaloneImageLineRegex", "imageMatchRegex", "tableSeparatorRegex", "taskListItemRegex", "taskListPrefixRegex", "bulletListItemRegex", "bulletListPrefixRegex", "numberedListItemRegex", "numberedListStartRegex", "numberedListPrefixRegex", "isBlockquoteLine", "trimmed", "splitParagraphOnInlineMedia", "looksLikeWideMath", "latex", "splitParagraphOnWideMath", "withWideMathSplit", "Lcom/openminis/app/ui/chat/ListItem;", "splitListItemBody", "Lcom/openminis/app/ui/chat/TaskItem;", "findDisplayMathClose", "lines", "from", "(Ljava/util/List;I)Ljava/lang/Integer;", "markdownParseGate", "Lkotlinx/coroutines/sync/Semaphore;", "prefixFingerprint", "end", "debugParseBlockRaws", "debugParseBlockShapes", "debugParseIncrementalRaws", "chunks", "stableParsePrefixEnd", "searchFrom", "isSealedBoundary", "isListContinuationLine", "line", "parseMarkdownIncremental", "state", "Lcom/openminis/app/ui/chat/IncrementalParseState;", "(Ljava/lang/String;Lcom/openminis/app/ui/chat/IncrementalParseState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseMarkdownBlocks", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseTableAlignments", "Lcom/openminis/app/ui/chat/MdTableAlign;", "separator", "parseTable", "Lcom/openminis/app/ui/chat/ParsedTable;", "RenderBlock", "block", "(Lcom/openminis/app/ui/chat/MdBlock;Landroidx/compose/runtime/Composer;I)V", "rememberKatexInlineContent", "latexList", "rememberKatexInlineContent-_-uKBug", "(JLjava/util/List;Landroidx/compose/runtime/Composer;I)Ljava/util/Map;", "RenderInlineMath", "RenderInlineMath-r9BaKPg", "(Ljava/lang/String;JLandroidx/compose/runtime/Composer;I)V", "RenderListItemBody", "item", "colors", "(Lcom/openminis/app/ui/chat/ListItem;Lcom/openminis/app/ui/chat/MdColors;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "children", "textColor", "RenderListItemBody-qFjXxE8", "(Ljava/lang/String;Ljava/util/List;Lcom/openminis/app/ui/chat/MdColors;Landroidx/compose/ui/Modifier;JLandroidx/compose/runtime/Composer;I)V", "RenderMathDisplay", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "BrokenImagePlaceholder", "resolveMdMediaFile", "Ljava/io/File;", "context", "Landroid/content/Context;", "sessionId", "filenameFromMdUrl", "openMdMediaExternally", "file", "mime", "formatMdMediaMs", "ms", "RenderMdVideo", "Lcom/openminis/app/ui/chat/MdBlock$Video;", "(Lcom/openminis/app/ui/chat/MdBlock$Video;Landroidx/compose/runtime/Composer;I)V", "RenderMdAudio", "Lcom/openminis/app/ui/chat/MdBlock$Audio;", "(Lcom/openminis/app/ui/chat/MdBlock$Audio;Landroidx/compose/runtime/Composer;I)V", "LocalTableNaturalWidthSink", "getLocalTableNaturalWidthSink", "RenderSearchableTable", "Lcom/openminis/app/ui/chat/MdBlock$Table;", "(Lcom/openminis/app/ui/chat/MdBlock$Table;Landroidx/compose/runtime/Composer;I)V", "RenderTable", "TABLE_CELL_PAD_H_DP", "INCR_TAIL_MARGIN", "safeInlineSplitOffset", "parseInline", "appendInlineHtml", "Landroidx/compose/ui/text/AnnotatedString$Builder;", "i", "pairs", "Lcom/openminis/app/ui/markdown/InlineHtmlTags$LazyPairs;", "appendEntity", "inlineHtmlSpan", "Landroidx/compose/ui/text/SpanStyle;", "kind", "Lcom/openminis/app/ui/markdown/InlineHtmlTags$Kind;", "appendRecursive", "findInlineCodeClose", "KATEX_INLINE_TAG_PREFIX", "katexInlineTagFor", "estimateInlineMathSize", "Lkotlin/Pair;", "estimateInlineMathSize-mpE4wyQ", "(Ljava/lang/String;J)Lkotlin/Pair;", "collectInlineMathLatex", "findInlineMathClose", "looksLikeMath", "isTablePipeArtifact", "lineInkBoxes", "Landroidx/compose/ui/geometry/Rect;", "result", "Landroidx/compose/ui/text/TextLayoutResult;", "visibleRange", "Lkotlin/ranges/IntRange;", "start", "tapTargetSpans", "Landroidx/compose/ui/text/AnnotatedString$Range;", "app_githubDebug", "layoutGen", "textToolbar", "Landroidx/compose/ui/platform/TextToolbar;", "displayContent", "blocks", "parsed", "copied", "Lcom/openminis/app/ui/chat/KatexRenderResult;", "rows", "showPlayer", "thumbnail", "Landroid/graphics/Bitmap;", "isPlaying", "positionMs"}, k = 2, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class StreamingMarkdownTextKt {
    private static final int COLD_PARSE_OFFMAIN_THRESHOLD_CHARS = 2000;
    private static final int COLD_PARSE_PREVIEW_CHARS = 4000;
    private static final int INCR_TAIL_MARGIN = 256;
    public static final String KATEX_INLINE_TAG_PREFIX = "katex_inline:";
    private static final int LIVE_FRAGMENT_DEGRADE_CHARS = 8000;
    private static final int LIVE_FRAGMENT_TAIL_CHARS = 3000;
    private static final float TABLE_CELL_PAD_H_DP = 8.0f;
    private static final ProvidableCompositionLocal<TextShardId> LocalShardId = CompositionLocalKt.compositionLocalOf$default((SnapshotMutationPolicy) null, new Function0() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda36
        public final Object invoke() {
            return StreamingMarkdownTextKt.LocalShardId$lambda$0();
        }
    }, 1, (Object) null);
    private static final ProvidableCompositionLocal<ShardSubIndexAllocator> LocalShardSubIndexAllocator = CompositionLocalKt.compositionLocalOf$default((SnapshotMutationPolicy) null, new Function0() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda37
        public final Object invoke() {
            return StreamingMarkdownTextKt.LocalShardSubIndexAllocator$lambda$1();
        }
    }, 1, (Object) null);
    private static final long MdCodeLangColor = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
    private static final ProvidableCompositionLocal<Float> LocalMarkdownFontScale = CompositionLocalKt.compositionLocalOf$default((SnapshotMutationPolicy) null, new Function0() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda38
        public final Object invoke() {
            return Float.valueOf(StreamingMarkdownTextKt.LocalMarkdownFontScale$lambda$4());
        }
    }, 1, (Object) null);
    private static final ProvidableCompositionLocal<Function1<String, Unit>> LocalMarkdownUrlClickHandler = CompositionLocalKt.compositionLocalOf$default((SnapshotMutationPolicy) null, new Function0() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda39
        public final Object invoke() {
            return StreamingMarkdownTextKt.LocalMarkdownUrlClickHandler$lambda$5();
        }
    }, 1, (Object) null);
    private static final ProvidableCompositionLocal<Function1<String, Unit>> LocalMarkdownBlankTapHandler = CompositionLocalKt.compositionLocalOf$default((SnapshotMutationPolicy) null, new Function0() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda40
        public final Object invoke() {
            return StreamingMarkdownTextKt.LocalMarkdownBlankTapHandler$lambda$6();
        }
    }, 1, (Object) null);
    private static final ProvidableCompositionLocal<Function2<String, String, Unit>> LocalMarkdownImageTapHandler = CompositionLocalKt.compositionLocalOf$default((SnapshotMutationPolicy) null, new Function0() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda41
        public final Object invoke() {
            return StreamingMarkdownTextKt.LocalMarkdownImageTapHandler$lambda$7();
        }
    }, 1, (Object) null);
    private static final ProvidableCompositionLocal<String> LocalMarkdownSessionId = CompositionLocalKt.compositionLocalOf$default((SnapshotMutationPolicy) null, new Function0() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda42
        public final Object invoke() {
            return StreamingMarkdownTextKt.LocalMarkdownSessionId$lambda$8();
        }
    }, 1, (Object) null);
    private static final long BaseFontSizeDefault = TextUnitKt.getSp(16);
    private static final long BaseLineHeightDefault = TextUnitKt.getSp(24);
    private static final float InlineCodeCornerRadius = Dp.constructor-impl(6);
    private static final ProvidableCompositionLocal<String> LocalChatSearchPath = CompositionLocalKt.compositionLocalOf$default((SnapshotMutationPolicy) null, new Function0() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda43
        public final Object invoke() {
            return StreamingMarkdownTextKt.LocalChatSearchPath$lambda$105();
        }
    }, 1, (Object) null);
    private static final MdColors chatSearchColors = new MdColors(Color.Companion.getUnspecified-0d7_KjU(), Color.Companion.getUnspecified-0d7_KjU(), Color.Companion.getUnspecified-0d7_KjU(), Color.Companion.getUnspecified-0d7_KjU(), Color.Companion.getUnspecified-0d7_KjU(), Color.Companion.getUnspecified-0d7_KjU(), Color.Companion.getUnspecified-0d7_KjU(), Color.Companion.getUnspecified-0d7_KjU(), Color.Companion.getUnspecified-0d7_KjU(), Color.Companion.getUnspecified-0d7_KjU(), null);
    private static final Set<String> nativeVideoExts = SetsKt.setOf(new String[]{"mp4", "mov", "m4v", "avi", "mkv", "webm"});
    private static final Set<String> nativeAudioExts = SetsKt.setOf(new String[]{"mp3", "m4a", "wav", "aac", "ogg", "flac"});
    private static final Regex inlineMediaRegex = new Regex("!\\[([^\\]\\n]*)]\\(([^)\\s]+)\\)");
    private static final Regex thematicBreakRegex = new Regex("^[-*_]{3,}\\s*$");
    private static final Regex standaloneImageLineRegex = new Regex("^!\\[.*]\\(.*\\)\\s*$");
    private static final Regex imageMatchRegex = new Regex("^!\\[(.*)\\]\\((.*)\\)");
    private static final Regex tableSeparatorRegex = new Regex("^\\|?[\\s\\-:|]+\\|?$");
    private static final Regex taskListItemRegex = new Regex("^[-*+]\\s+\\[[ xX]\\]\\s+.*");
    private static final Regex taskListPrefixRegex = new Regex("^[-*+]\\s+\\[[ xX]\\]\\s+");
    private static final Regex bulletListItemRegex = new Regex("^[-*+]\\s+.*");
    private static final Regex bulletListPrefixRegex = new Regex("^[-*+]\\s+");
    private static final Regex numberedListItemRegex = new Regex("^\\d+[.)\\s]+.*");
    private static final Regex numberedListStartRegex = new Regex("^(\\d+)");
    private static final Regex numberedListPrefixRegex = new Regex("^\\d+[.)\\s]+");
    private static final Semaphore markdownParseGate = SemaphoreKt.Semaphore$default(1, 0, 2, (Object) null);
    private static final ProvidableCompositionLocal<Function1<Float, Unit>> LocalTableNaturalWidthSink = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda45
        public final Object invoke() {
            return StreamingMarkdownTextKt.LocalTableNaturalWidthSink$lambda$235();
        }
    });

    /* JADX INFO: compiled from: StreamingMarkdownText.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InlineHtmlTags.Kind.values().length];
            try {
                iArr[InlineHtmlTags.Kind.BOLD.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[InlineHtmlTags.Kind.ITALIC.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[InlineHtmlTags.Kind.UNDERLINE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[InlineHtmlTags.Kind.STRIKE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[InlineHtmlTags.Kind.SUB.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[InlineHtmlTags.Kind.SUP.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[InlineHtmlTags.Kind.CODE.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.StreamingMarkdownTextKt$parseMarkdownBlocks$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StreamingMarkdownText.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.StreamingMarkdownTextKt", f = "StreamingMarkdownText.kt", i = {0, 0, 0, 0, 0}, l = {2384}, m = "parseMarkdownBlocks", n = {"blocks", "lines", "rawLines", "i", "sinceLastCheck"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1"})
    static final class C01501 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C01501(Continuation<? super C01501> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StreamingMarkdownTextKt.parseMarkdownBlocks(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.StreamingMarkdownTextKt$parseMarkdownIncremental$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StreamingMarkdownText.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.StreamingMarkdownTextKt", f = "StreamingMarkdownText.kt", i = {0, 0, 0, SendReturnMode.PREF_SEND, SendReturnMode.PREF_SEND, SendReturnMode.PREF_SEND, SendReturnMode.PREF_SEND, SendReturnMode.PREF_SEND, 2, 2, 2, 2, 2, 2}, l = {5035, 2201, 2206}, m = "parseMarkdownIncremental", n = {"content", "state", "$this$withPermit$iv", "content", "state", "$this$withPermit$iv", "head", "sealedEnd", "content", "state", "$this$withPermit$iv", "sealedTail", "head", "sealedEnd"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1"})
    static final class C01521 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C01521(Continuation<? super C01521> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StreamingMarkdownTextKt.parseMarkdownIncremental(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrokenImagePlaceholder$lambda$186(String str, int i, Composer composer, int i2) {
        BrokenImagePlaceholder(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarkdownBlock$lambda$73(String str, boolean z, Modifier modifier, TextShardId textShardId, int i, int i2, Composer composer, int i3) {
        MarkdownBlock(str, z, modifier, textShardId, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarkdownBlock$lambda$74(String str, boolean z, Modifier modifier, TextShardId textShardId, int i, int i2, Composer composer, int i3) {
        MarkdownBlock(str, z, modifier, textShardId, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarkdownBlockBody$lambda$102(String str, boolean z, Modifier modifier, int i, int i2, Composer composer, int i3) {
        MarkdownBlockBody(str, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarkdownBlockBody$lambda$80(String str, boolean z, Modifier modifier, int i, int i2, Composer composer, int i3) {
        MarkdownBlockBody(str, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarkdownBlockBody$lambda$88(String str, boolean z, Modifier modifier, int i, int i2, Composer composer, int i3) {
        MarkdownBlockBody(str, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarkdownBlockBody$lambda$91(String str, boolean z, Modifier modifier, int i, int i2, Composer composer, int i3) {
        MarkdownBlockBody(str, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarkdownDocument$lambda$70(String str, Modifier modifier, PaddingValues paddingValues, int i, int i2, Composer composer, int i3) {
        MarkdownDocument(str, modifier, paddingValues, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MdText_Pe0auvc$lambda$51(AnnotatedString annotatedString, Modifier modifier, long j, long j2, FontWeight fontWeight, long j3, int i, int i2, Map map, boolean z, TextAlign textAlign, int i3, int i4, int i5, Composer composer, int i6) throws NoWhenBranchMatchedException {
        m726MdTextPe0auvc(annotatedString, modifier, j, j2, fontWeight, j3, i, i2, map, z, textAlign, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit RenderBlock$lambda$172(MdBlock mdBlock, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        RenderBlock(mdBlock, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RenderInlineMath_r9BaKPg$lambda$176(String str, long j, int i, Composer composer, int i2) {
        m727RenderInlineMathr9BaKPg(str, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit RenderListItemBody$lambda$177(ListItem listItem, MdColors mdColors, Modifier modifier, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        RenderListItemBody(listItem, mdColors, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit RenderListItemBody_qFjXxE8$lambda$178(String str, List list, MdColors mdColors, Modifier modifier, long j, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        m728RenderListItemBodyqFjXxE8(str, list, mdColors, modifier, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit RenderListItemBody_qFjXxE8$lambda$181(String str, List list, MdColors mdColors, Modifier modifier, long j, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        m728RenderListItemBodyqFjXxE8(str, list, mdColors, modifier, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RenderMathDisplay$lambda$182(String str, int i, Composer composer, int i2) {
        RenderMathDisplay(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit RenderMdAudio$lambda$234(MdBlock.Audio audio, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        RenderMdAudio(audio, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit RenderMdVideo$lambda$207(MdBlock.Video video, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        RenderMdVideo(video, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RenderSearchableTable$lambda$237(MdBlock.Table table, int i, Composer composer, int i2) {
        RenderSearchableTable(table, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RenderTable$lambda$239(MdBlock.Table table, int i, Composer composer, int i2) {
        RenderTable(table, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RenderTable$lambda$247(MdBlock.Table table, int i, Composer composer, int i2) {
        RenderTable(table, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShardSubIndexScope$lambda$3(Function2 function2, int i, Composer composer, int i2) {
        ShardSubIndexScope(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StreamingMarkdownText$lambda$52(String str, boolean z, Modifier modifier, TextShardId textShardId, int i, int i2, Composer composer, int i3) {
        StreamingMarkdownText(str, z, modifier, textShardId, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StreamingMarkdownText$lambda$53(String str, boolean z, Modifier modifier, TextShardId textShardId, int i, int i2, Composer composer, int i3) {
        StreamingMarkdownText(str, z, modifier, textShardId, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StreamingMarkdownTextBody$lambda$61(String str, boolean z, Modifier modifier, int i, int i2, Composer composer, int i3) {
        StreamingMarkdownTextBody(str, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WithSearchPath$lambda$106(String str, Function2 function2, int i, Composer composer, int i2) {
        WithSearchPath(str, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextShardId LocalShardId$lambda$0() {
        return null;
    }

    public static final ProvidableCompositionLocal<TextShardId> getLocalShardId() {
        return LocalShardId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ShardSubIndexAllocator LocalShardSubIndexAllocator$lambda$1() {
        return null;
    }

    public static final ProvidableCompositionLocal<ShardSubIndexAllocator> getLocalShardSubIndexAllocator() {
        return LocalShardSubIndexAllocator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ShardSubIndexScope(final Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(598581759);
        ComposerKt.sourceInformation($composer2, "C(ShardSubIndexScope)172@8326L37,173@8393L114:StreamingMarkdownText.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 4 : 2;
        }
        if (($dirty & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(598581759, $dirty, -1, "com.openminis.app.ui.chat.ShardSubIndexScope (StreamingMarkdownText.kt:171)");
            }
            $composer2.startReplaceGroup(-922484613);
            ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new ShardSubIndexAllocator();
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            ShardSubIndexAllocator allocator = (ShardSubIndexAllocator) it$iv;
            $composer2.endReplaceGroup();
            CompositionLocalKt.CompositionLocalProvider(LocalShardSubIndexAllocator.provides(allocator), function2, $composer2, ProvidedValue.$stable | (($dirty << 3) & 112));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda57
                public final Object invoke(Object obj, Object obj2) {
                    return StreamingMarkdownTextKt.ShardSubIndexScope$lambda$3(function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final long currentSelectionHighlightColor(Composer $composer, int $changed) {
        ComposerKt.sourceInformationMarkerStart($composer, 2012316377, "C(currentSelectionHighlightColor)185@8902L11:StreamingMarkdownText.kt#6dln9g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2012316377, $changed, -1, "com.openminis.app.ui.chat.currentSelectionHighlightColor (StreamingMarkdownText.kt:182)");
        }
        long accent = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU();
        long j = Color.copy-wmQWz5c$default(accent, 0.28f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return j;
    }

    private static final MdColors currentMdColors(Composer $composer, int $changed) {
        ComposerKt.sourceInformationMarkerStart($composer, 932947905, "C(currentMdColors)206@9491L7:StreamingMarkdownText.kt#6dln9g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(932947905, $changed, -1, "com.openminis.app.ui.chat.currentMdColors (StreamingMarkdownText.kt:205)");
        }
        CompositionLocal this_$iv = ChatColorsKt.getLocalChatPalette();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(this_$iv);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ChatPalette c = (ChatPalette) objConsume;
        MdColors mdColors = new MdColors(c.getPrimaryText-0d7_KjU(), c.getCodeBlockText-0d7_KjU(), c.getCodeBlockBg-0d7_KjU(), c.getInlineCodeText-0d7_KjU(), c.getInlineCodeBg-0d7_KjU(), c.getLink-0d7_KjU(), c.getSecondaryText-0d7_KjU(), c.getSeparator-0d7_KjU(), c.getTableBorder-0d7_KjU(), c.getSecondaryBg-0d7_KjU(), null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return mdColors;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float LocalMarkdownFontScale$lambda$4() {
        return 1.0f;
    }

    public static final ProvidableCompositionLocal<Float> getLocalMarkdownFontScale() {
        return LocalMarkdownFontScale;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function1 LocalMarkdownUrlClickHandler$lambda$5() {
        return null;
    }

    public static final ProvidableCompositionLocal<Function1<String, Unit>> getLocalMarkdownUrlClickHandler() {
        return LocalMarkdownUrlClickHandler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function1 LocalMarkdownBlankTapHandler$lambda$6() {
        return null;
    }

    public static final ProvidableCompositionLocal<Function1<String, Unit>> getLocalMarkdownBlankTapHandler() {
        return LocalMarkdownBlankTapHandler;
    }

    public static final ProvidableCompositionLocal<Function2<String, String, Unit>> getLocalMarkdownImageTapHandler() {
        return LocalMarkdownImageTapHandler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function2 LocalMarkdownImageTapHandler$lambda$7() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String LocalMarkdownSessionId$lambda$8() {
        return null;
    }

    public static final ProvidableCompositionLocal<String> getLocalMarkdownSessionId() {
        return LocalMarkdownSessionId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long getBaseFontSize(Composer $composer, int $changed) {
        $composer.startReplaceGroup(287764372);
        ComposerKt.sourceInformation($composer, "C(<get-BaseFontSize>)*276@12559L7:StreamingMarkdownText.kt#6dln9g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(287764372, $changed, -1, "com.openminis.app.ui.chat.<get-BaseFontSize> (StreamingMarkdownText.kt:276)");
        }
        long arg0$iv = BaseFontSizeDefault;
        CompositionLocal this_$iv = LocalMarkdownFontScale;
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(this_$iv);
        ComposerKt.sourceInformationMarkerEnd($composer);
        float other$iv = ((Number) objConsume).floatValue();
        TextUnitKt.checkArithmetic--R2X_6o(arg0$iv);
        long arg0$iv2 = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv), TextUnit.getValue-impl(arg0$iv) * other$iv);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return arg0$iv2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long getBaseLineHeight(Composer $composer, int $changed) {
        $composer.startReplaceGroup(-1181050966);
        ComposerKt.sourceInformation($composer, "C(<get-BaseLineHeight>)*279@12676L7:StreamingMarkdownText.kt#6dln9g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1181050966, $changed, -1, "com.openminis.app.ui.chat.<get-BaseLineHeight> (StreamingMarkdownText.kt:279)");
        }
        long arg0$iv = BaseLineHeightDefault;
        CompositionLocal this_$iv = LocalMarkdownFontScale;
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(this_$iv);
        ComposerKt.sourceInformationMarkerEnd($composer);
        float other$iv = ((Number) objConsume).floatValue();
        TextUnitKt.checkArithmetic--R2X_6o(arg0$iv);
        long arg0$iv2 = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv), TextUnit.getValue-impl(arg0$iv) * other$iv);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return arg0$iv2;
    }

    /* JADX INFO: renamed from: inlineCodeBand-RmwP4sA, reason: not valid java name */
    private static final InlineCodeBand m734inlineCodeBandRmwP4sA(long fontSize, long lineHeight, Density density, float topInsetPx, float bottomInsetPx) {
        float lineHeightPx;
        float fontSizePx = density.toPx--R2X_6o(TextUnit.isSp-impl(fontSize) ? fontSize : BaseFontSizeDefault);
        Paint $this$inlineCodeBand_RmwP4sA_u24lambda_u2410 = new Paint();
        $this$inlineCodeBand_RmwP4sA_u24lambda_u2410.setTypeface(Typeface.DEFAULT);
        $this$inlineCodeBand_RmwP4sA_u24lambda_u2410.setTextSize(fontSizePx);
        Paint.FontMetrics metrics = $this$inlineCodeBand_RmwP4sA_u24lambda_u2410.getFontMetrics();
        float ascent = -metrics.ascent;
        float descent = metrics.descent;
        if (TextUnit.isSp-impl(lineHeight)) {
            lineHeightPx = density.toPx--R2X_6o(lineHeight);
        } else {
            lineHeightPx = TextUnit.isEm-impl(lineHeight) ? TextUnit.getValue-impl(lineHeight) * fontSizePx : ascent + descent;
        }
        float halfLeading = RangesKt.coerceAtLeast(((lineHeightPx - ascent) - descent) / 2.0f, 0.0f);
        return new InlineCodeBand((ascent + halfLeading) - topInsetPx, (descent + halfLeading) - bottomInsetPx);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:317:0x07b7  */
    /* JADX WARN: Code duplicated, block: B:366:0x09eb  */
    /* JADX INFO: renamed from: MdText-Pe0auvc, reason: not valid java name */
    public static final void m726MdTextPe0auvc(final AnnotatedString text, Modifier modifier, long fontSize, long lineHeight, FontWeight fontWeight, long color, int maxLines, int overflow, Map<String, InlineTextContent> map, boolean isAtomicSelectionUnit, TextAlign textAlign, Composer $composer, final int $changed, final int $changed1, final int i) throws NoWhenBranchMatchedException {
        long color2;
        long fontSize2;
        long lineHeight2;
        TextAlign textAlign2;
        Map<String, InlineTextContent> map2;
        int overflow2;
        boolean isAtomicSelectionUnit2;
        FontWeight fontWeight2;
        int maxLines2;
        long color3;
        long fontSize3;
        long lineHeight3;
        int $dirty;
        Modifier modifier2;
        Object value$iv;
        long lineHeight4;
        long fontSize4;
        AnnotatedString annotatedString;
        boolean z;
        int i2;
        Modifier modifier3;
        String messageId;
        LayoutCoordinates[] layoutCoordinatesHolder;
        MutableState<TextSelection> mutableState;
        boolean z2;
        SelectionController selectionController;
        Modifier modifier4;
        Modifier modifierPointerInput;
        Composer $composer2;
        Modifier modifier5;
        String fadeKey;
        List<String> listEmptyList;
        Composer $composer3 = $composer.startRestartGroup(251179710);
        ComposerKt.sourceInformation($composer3, "C(MdText)P(9,7,1:c#ui.unit.TextUnit,5:c#ui.unit.TextUnit,2,0:c#ui.graphics.Color,6,8:c#ui.text.style.TextOverflow!,10:c#ui.text.style.TextAlign)355@16089L7,353@16016L158,370@17110L71,374@17422L58,386@18266L74,387@18376L7,395@18978L7,396@19005L48,397@19072L176,403@19309L7,404@19340L421,415@19766L36,416@19837L32,*418@19992L7,423@20413L7,428@20718L148,431@20890L17,432@20976L7,433@21033L7,434@21079L7,435@21118L7,436@21153L80,437@21268L88,443@21692L7,454@22353L24,504@25322L10,524@26350L7,530@26791L7,531@26838L7,554@28210L7,553@28134L90,667@34776L7,689@35547L35,690@35607L631,705@36263L4459,675@35053L363,637@33154L7575:StreamingMarkdownText.kt#6dln9g");
        int $dirty2 = $changed;
        int $dirty1 = $changed1;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer3.changed(text) ? 4 : 2;
        }
        int i3 = i & 2;
        if (i3 != 0) {
            $dirty2 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty2 |= $composer3.changed(modifier) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty2 |= ((i & 4) == 0 && $composer3.changed(fontSize)) ? INCR_TAIL_MARGIN : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty2 |= ((i & 8) == 0 && $composer3.changed(lineHeight)) ? 2048 : 1024;
        }
        int i4 = i & 16;
        if (i4 != 0) {
            $dirty2 |= 24576;
        } else if (($changed & 24576) == 0) {
            $dirty2 |= $composer3.changed(fontWeight) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            if ((i & 32) == 0) {
                color2 = color;
                int i5 = $composer3.changed(color2) ? 131072 : 65536;
                $dirty2 |= i5;
            } else {
                color2 = color;
            }
            $dirty2 |= i5;
        } else {
            color2 = color;
        }
        int i6 = i & 64;
        if (i6 != 0) {
            $dirty2 |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty2 |= $composer3.changed(maxLines) ? 1048576 : 524288;
        }
        int i7 = i & 128;
        if (i7 != 0) {
            $dirty2 |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty2 |= $composer3.changed(overflow) ? 8388608 : 4194304;
        }
        int i8 = i & INCR_TAIL_MARGIN;
        if (i8 != 0) {
            $dirty2 |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty2 |= $composer3.changedInstance(map) ? 67108864 : 33554432;
        }
        int i9 = i & 512;
        if (i9 != 0) {
            $dirty2 |= 805306368;
        } else if (($changed & 805306368) == 0) {
            $dirty2 |= $composer3.changed(isAtomicSelectionUnit) ? 536870912 : 268435456;
        }
        int i10 = i & 1024;
        if (i10 != 0) {
            $dirty1 |= 6;
        } else if (($changed1 & 6) == 0) {
            $dirty1 |= $composer3.changed(textAlign) ? 4 : 2;
        }
        if (($dirty2 & 306783379) == 306783378 && ($dirty1 & 3) == 2 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier5 = modifier;
            fontSize4 = fontSize;
            lineHeight4 = lineHeight;
            fontWeight2 = fontWeight;
            maxLines2 = maxLines;
            overflow2 = overflow;
            map2 = map;
            isAtomicSelectionUnit2 = isAtomicSelectionUnit;
            textAlign2 = textAlign;
            color3 = color2;
            $composer2 = $composer3;
        } else {
            $composer3.startDefaults();
            ComposerKt.sourceInformation($composer3, "337@15234L12,338@15275L14,340@15346L17");
            if (($changed & 1) == 0 || $composer3.getDefaultsInvalid()) {
                Modifier modifier6 = i3 != 0 ? (Modifier) Modifier.Companion : modifier;
                if ((i & 4) != 0) {
                    fontSize2 = getBaseFontSize($composer3, 0);
                    $dirty2 &= -897;
                } else {
                    fontSize2 = fontSize;
                }
                if ((i & 8) != 0) {
                    lineHeight2 = getBaseLineHeight($composer3, 0);
                    $dirty2 &= -7169;
                } else {
                    lineHeight2 = lineHeight;
                }
                FontWeight fontWeight3 = i4 != 0 ? null : fontWeight;
                if ((i & 32) != 0) {
                    color2 = currentMdColors($composer3, 0).m565getText0d7_KjU();
                    $dirty2 &= -458753;
                }
                int maxLines3 = i6 != 0 ? Integer.MAX_VALUE : maxLines;
                int overflow3 = i7 != 0 ? TextOverflow.Companion.getClip-gIe3tQ8() : overflow;
                Map<String, InlineTextContent> mapEmptyMap = i8 != 0 ? MapsKt.emptyMap() : map;
                boolean isAtomicSelectionUnit3 = i9 != 0 ? false : isAtomicSelectionUnit;
                if (i10 != 0) {
                    map2 = mapEmptyMap;
                    overflow2 = overflow3;
                    isAtomicSelectionUnit2 = isAtomicSelectionUnit3;
                    fontWeight2 = fontWeight3;
                    maxLines2 = maxLines3;
                    textAlign2 = null;
                    color3 = color2;
                    fontSize3 = fontSize2;
                    lineHeight3 = lineHeight2;
                    $dirty = $dirty2;
                    modifier2 = modifier6;
                } else {
                    textAlign2 = textAlign;
                    map2 = mapEmptyMap;
                    overflow2 = overflow3;
                    isAtomicSelectionUnit2 = isAtomicSelectionUnit3;
                    fontWeight2 = fontWeight3;
                    maxLines2 = maxLines3;
                    color3 = color2;
                    fontSize3 = fontSize2;
                    lineHeight3 = lineHeight2;
                    $dirty = $dirty2;
                    modifier2 = modifier6;
                }
            } else {
                $composer3.skipToGroupEnd();
                if ((i & 4) != 0) {
                    $dirty2 &= -897;
                }
                if ((i & 8) != 0) {
                    $dirty2 &= -7169;
                }
                if ((i & 32) != 0) {
                    fontSize3 = fontSize;
                    lineHeight3 = lineHeight;
                    fontWeight2 = fontWeight;
                    maxLines2 = maxLines;
                    overflow2 = overflow;
                    map2 = map;
                    isAtomicSelectionUnit2 = isAtomicSelectionUnit;
                    textAlign2 = textAlign;
                    color3 = color2;
                    modifier2 = modifier;
                    $dirty = (-458753) & $dirty2;
                } else {
                    fontSize3 = fontSize;
                    lineHeight3 = lineHeight;
                    fontWeight2 = fontWeight;
                    maxLines2 = maxLines;
                    overflow2 = overflow;
                    map2 = map;
                    isAtomicSelectionUnit2 = isAtomicSelectionUnit;
                    textAlign2 = textAlign;
                    color3 = color2;
                    modifier2 = modifier;
                    $dirty = $dirty2;
                }
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(251179710, $dirty, $dirty1, "com.openminis.app.ui.chat.MdText (StreamingMarkdownText.kt:350)");
            }
            CompositionLocal this_$iv = LocalChatSearchPath;
            String str = "CC(<get-current>):CompositionLocal.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            String it = (String) objConsume;
            AnnotatedString searchShown = ChatSearchHighlightsKt.rememberChatSearchHighlighted(text, it != null ? ChatSearchUnits.INSTANCE.markdown(it) : null, $composer3, $dirty & 14);
            $composer3.startReplaceGroup(-1109953219);
            ComposerKt.sourceInformation($composer3, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv2 = new TextLayoutResult[1];
                $composer3.updateRememberedValue(value$iv2);
                it$iv = value$iv2;
            }
            final TextLayoutResult[] layoutResultHolder = (TextLayoutResult[]) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1109943248);
            ComposerKt.sourceInformation($composer3, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer3.updateRememberedValue(value$iv3);
                it$iv2 = value$iv3;
            }
            MutableIntState layoutGen$delegate = (MutableIntState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1109916224);
            ComposerKt.sourceInformation($composer3, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            Object value$iv4 = $composer3.rememberedValue();
            int $dirty3 = $dirty1;
            if (value$iv4 == Composer.Companion.getEmpty()) {
                value$iv4 = new LayoutCoordinates[1];
                $composer3.updateRememberedValue(value$iv4);
            }
            final LayoutCoordinates[] layoutCoordinatesHolder2 = (LayoutCoordinates[]) value$iv4;
            $composer3.endReplaceGroup();
            CompositionLocal this_$iv2 = LocalShardId;
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(this_$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            TextShardId baseShardId = (TextShardId) objConsume2;
            CompositionLocal this_$iv3 = LocalShardSubIndexAllocator;
            Modifier modifier7 = modifier2;
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = $composer3.consume(this_$iv3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ShardSubIndexAllocator allocator = (ShardSubIndexAllocator) objConsume3;
            $composer3.startReplaceGroup(-1109892602);
            ComposerKt.sourceInformation($composer3, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(baseShardId);
            Object it$iv3 = $composer3.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv5 = Integer.valueOf(allocator != null ? allocator.next() : 0);
                $composer3.updateRememberedValue(value$iv5);
                it$iv3 = value$iv5;
            }
            int subIndex = ((Number) it$iv3).intValue();
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1109890330);
            ComposerKt.sourceInformation($composer3, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changed(baseShardId) | $composer3.changed(subIndex);
            Object it$iv4 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv4 == Composer.Companion.getEmpty()) {
                if (baseShardId != null) {
                    value$iv = allocator == null ? baseShardId : TextShardId.copy$default(baseShardId, null, baseShardId.getShardId() + "#" + subIndex, 1, null);
                } else {
                    value$iv = null;
                }
                $composer3.updateRememberedValue(value$iv);
                it$iv4 = value$iv;
            } else {
                baseShardId = baseShardId;
                subIndex = subIndex;
            }
            final TextShardId shardId = (TextShardId) it$iv4;
            $composer3.endReplaceGroup();
            CompositionLocal this_$iv4 = MinisTextKitSelectionKt.getLocalMinisSelectionController();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume4 = $composer3.consume(this_$iv4);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SelectionController selectionController2 = (SelectionController) objConsume4;
            int iMdText_Pe0auvc$lambda$15 = MdText_Pe0auvc$lambda$15(layoutGen$delegate);
            $composer3.startReplaceGroup(-1109881509);
            ComposerKt.sourceInformation($composer3, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            boolean invalid$iv3 = $composer3.changed(iMdText_Pe0auvc$lambda$15) | $composer3.changed(shardId) | (($dirty & 14) == 4) | ((1879048192 & $dirty) == 536870912);
            Object it$iv5 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv5 == Composer.Companion.getEmpty()) {
                TextLayoutResult result = layoutResultHolder[0];
                Object value$iv6 = (shardId == null || result == null) ? null : MinisTextKitSelectionKt.buildTextShard(shardId, text.getText(), result, new Function0() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda15
                    public final Object invoke() {
                        return StreamingMarkdownTextKt.MdText_Pe0auvc$lambda$22$lambda$21(layoutCoordinatesHolder2);
                    }
                }, (48 & 16) != 0 ? null : null, (48 & 32) != 0 ? null : null, (48 & 64) != 0 ? false : isAtomicSelectionUnit2);
                $composer3.updateRememberedValue(value$iv6);
                it$iv5 = value$iv6;
            }
            TextShard currentShard = (TextShard) it$iv5;
            $composer3.endReplaceGroup();
            MinisTextKitSelectionKt.RegisterSelectionShard(currentShard, $composer3, TextLayoutResult.$stable);
            MutableIntState layoutGen$delegate2 = layoutGen$delegate;
            long selectionHighlightColor = currentSelectionHighlightColor($composer3, 0);
            MutableState<TextSelection> selection = selectionController2 != null ? selectionController2.getSelection() : null;
            CompositionLocal this_$iv5 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume5 = $composer3.consume(this_$iv5);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Density $this$MdText_Pe0auvc_u24lambda_u2423 = (Density) objConsume5;
            float cornerPx = $this$MdText_Pe0auvc_u24lambda_u2423.toPx-0680j_4(InlineCodeCornerRadius);
            CompositionLocal this_$iv6 = CompositionLocalsKt.getLocalDensity();
            float cornerPx2 = cornerPx;
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume6 = $composer3.consume(this_$iv6);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Density density = (Density) objConsume6;
            long selectionHighlightColor2 = selectionHighlightColor;
            float inlineCodeTopInsetPx = density.toPx-0680j_4(Dp.constructor-impl((float) 4.5d));
            float inlineCodeBottomInsetPx = density.toPx-0680j_4(Dp.constructor-impl((float) 1.5d));
            $composer3.startReplaceGroup(-1109837686);
            ComposerKt.sourceInformation($composer3, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            boolean invalid$iv4 = (((($dirty & 896) ^ 384) > INCR_TAIL_MARGIN && $composer3.changed(fontSize3)) || ($dirty & 384) == INCR_TAIL_MARGIN) | (((($dirty & 7168) ^ 3072) > 2048 && $composer3.changed(lineHeight3)) || ($dirty & 3072) == 2048) | $composer3.changed(density);
            Object it$iv6 = $composer3.rememberedValue();
            if (invalid$iv4 || it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv7 = m734inlineCodeBandRmwP4sA(fontSize3, lineHeight3, density, inlineCodeTopInsetPx, inlineCodeBottomInsetPx);
                $composer3.updateRememberedValue(value$iv7);
                it$iv6 = value$iv7;
            }
            $composer3.endReplaceGroup();
            InlineCodeBand inlineCodeBand = (InlineCodeBand) it$iv6;
            long inlineCodeBg = currentMdColors($composer3, 0).m560getInlineCodeBg0d7_KjU();
            CompositionLocal this_$iv7 = LocalMarkdownUrlClickHandler;
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume7 = $composer3.consume(this_$iv7);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Function1 urlClickHandler = (Function1) objConsume7;
            CompositionLocal this_$iv8 = CompositionLocalsKt.getLocalClipboardManager();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume8 = $composer3.consume(this_$iv8);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ClipboardManager clipboardManager = (ClipboardManager) objConsume8;
            CompositionLocal this_$iv9 = CompositionLocalsKt.getLocalHapticFeedback();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume9 = $composer3.consume(this_$iv9);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            HapticFeedback haptics = (HapticFeedback) objConsume9;
            CompositionLocal this_$iv10 = AndroidCompositionLocals_androidKt.getLocalContext();
            lineHeight4 = lineHeight3;
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume10 = $composer3.consume(this_$iv10);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context context = (Context) objConsume10;
            $composer3.startReplaceGroup(-1109823834);
            ComposerKt.sourceInformation($composer3, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            boolean invalid$iv5 = ($dirty & 14) == 4;
            fontSize4 = fontSize3;
            Object it$iv7 = $composer3.rememberedValue();
            if (invalid$iv5 || it$iv7 == Composer.Companion.getEmpty()) {
                annotatedString = text;
                Object value$iv8 = Boolean.valueOf(!annotatedString.getStringAnnotations("url", 0, text.length()).isEmpty());
                $composer3.updateRememberedValue(value$iv8);
                it$iv7 = value$iv8;
            } else {
                annotatedString = text;
            }
            boolean hasUrlAnnotation = ((Boolean) it$iv7).booleanValue();
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1109820146);
            ComposerKt.sourceInformation($composer3, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            boolean invalid$iv6 = ($dirty & 14) == 4;
            Object it$iv8 = $composer3.rememberedValue();
            if (invalid$iv6 || it$iv8 == Composer.Companion.getEmpty()) {
                int $i$f$cache = text.length();
                z = true;
                Object value$iv9 = Boolean.valueOf(!annotatedString.getStringAnnotations("inline_code", 0, $i$f$cache).isEmpty());
                $composer3.updateRememberedValue(value$iv9);
                it$iv8 = value$iv9;
            } else {
                z = true;
            }
            boolean hasInlineCodeAnnotation = ((Boolean) it$iv8).booleanValue();
            $composer3.endReplaceGroup();
            CompositionLocal this_$iv11 = StreamingFadeKt.getLocalAppendOnlyFade();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume11 = $composer3.consume(this_$iv11);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            boolean fadeEnabled = ((Boolean) objConsume11).booleanValue();
            $composer3.startReplaceGroup(-1109785490);
            ComposerKt.sourceInformation($composer3, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            Object it$iv9 = $composer3.rememberedValue();
            if (it$iv9 == Composer.Companion.getEmpty()) {
                Object value$iv10 = Boolean.valueOf(fadeEnabled);
                $composer3.updateRememberedValue(value$iv10);
                it$iv9 = value$iv10;
            }
            boolean fadeFromBirth = ((Boolean) it$iv9).booleanValue();
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1109783863);
            ComposerKt.sourceInformation($composer3, "455@22420L24");
            FadeController fadeControllerRememberFadeController = fadeEnabled ? StreamingFadeKt.rememberFadeController($composer3, 0) : null;
            $composer3.endReplaceGroup();
            final FadeController fadeController = fadeControllerRememberFadeController;
            $composer3.startReplaceGroup(-1109780032);
            ComposerKt.sourceInformation($composer3, "492@24512L31");
            if (fadeController != null) {
                if (baseShardId != null) {
                    TextShardId it2 = baseShardId;
                    fadeKey = it2.getMessageId() + "/" + it2.getShardId();
                } else {
                    fadeKey = null;
                }
                if (fadeController.getHasSeenText()) {
                    fadeController.ingest(text.getText());
                } else {
                    if (fadeKey != null) {
                        listEmptyList = FadeShownText.INSTANCE.get(fadeKey);
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                    } else {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    FadeBirth plan = StreamingFadeKt.fadeBirthPlan(fadeFromBirth, listEmptyList, text.getText());
                    if (Intrinsics.areEqual(plan, FadeBirth.SeedAll.INSTANCE)) {
                        fadeController.seed(text.getText());
                    } else if (plan instanceof FadeBirth.SeedPrefix) {
                        fadeController.seed(((FadeBirth.SeedPrefix) plan).getShown());
                        fadeController.ingest(text.getText());
                    } else {
                        if (!Intrinsics.areEqual(plan, FadeBirth.FadeAll.INSTANCE)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        fadeController.ingest(text.getText());
                    }
                    if (Intrinsics.areEqual(plan, FadeBirth.FadeAll.INSTANCE) && text.getText().length() > 80) {
                        AppLogger this_$iv12 = AppLogger.INSTANCE;
                        if (this_$iv12.getTraceEnabled() && !this_$iv12.isDebugMuted("StreamFade")) {
                            this_$iv12.debug("StreamFade", "[T-android-stream-fade-reentry] fade-from-zero key=" + fadeKey + " len=" + text.getText().length());
                        }
                    }
                }
                if (fadeKey != null) {
                    FadeShownText.INSTANCE.put(fadeKey, text.getText());
                }
                i2 = 0;
                StreamingFadeKt.FadeFrameDriver(fadeController, $composer3, 0);
            } else {
                haptics = haptics;
                context = context;
                fadeFromBirth = fadeFromBirth;
                i2 = 0;
            }
            $composer3.endReplaceGroup();
            final long fadeMaskColor = ChatColorsKt.getChatColors($composer3, i2).getBackground-0d7_KjU();
            $composer3.startReplaceGroup(-1109688231);
            ComposerKt.sourceInformation($composer3, "508@25476L553");
            if (fadeController != null) {
                Modifier modifier8 = GraphicsLayerModifierKt.graphicsLayer-_6ThJ44$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, (Shape) null, false, (RenderEffect) null, 0L, 0L, 0, 0, (ColorFilter) null, 524287, (Object) null);
                $composer3.startReplaceGroup(-1109685025);
                ComposerKt.sourceInformation($composer3, "CC(remember):StreamingMarkdownText.kt#9igjgp");
                boolean invalid$iv7 = $composer3.changedInstance(layoutResultHolder) | $composer3.changedInstance(fadeController) | $composer3.changed(fadeMaskColor);
                Object it$iv10 = $composer3.rememberedValue();
                if (invalid$iv7 || it$iv10 == Composer.Companion.getEmpty()) {
                    Object value$iv11 = new Function1() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda16
                        public final Object invoke(Object obj) {
                            return StreamingMarkdownTextKt.MdText_Pe0auvc$lambda$35$lambda$34(layoutResultHolder, fadeController, fadeMaskColor, (ContentDrawScope) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv11);
                    it$iv10 = value$iv11;
                }
                $composer3.endReplaceGroup();
                modifier3 = GraphicsLayerModifierKt.graphicsLayer-_6ThJ44$default(DrawModifierKt.drawWithContent(modifier8, (Function1) it$iv10), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, (Shape) null, false, (RenderEffect) null, 0L, 0L, 0, 0, (ColorFilter) null, 524287, (Object) null);
            } else {
                modifier3 = Modifier.Companion;
            }
            $composer3.endReplaceGroup();
            Modifier fadeMaskModifier = modifier3;
            CompositionLocal this_$iv13 = LocalMarkdownBlankTapHandler;
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume12 = $composer3.consume(this_$iv13);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Function1 blankTapHandler = (Function1) objConsume12;
            CompositionLocal this_$iv14 = UsageTapBandKt.getLocalUsageTapBandRegistry();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume13 = $composer3.consume(this_$iv14);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final UsageTapBandRegistry bandRegistry = (UsageTapBandRegistry) objConsume13;
            CompositionLocal this_$iv15 = UsageTapBandKt.getLocalUsageTapBandRow();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume14 = $composer3.consume(this_$iv15);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final UsageTapBandRow bandRow = (UsageTapBandRow) objConsume14;
            $composer3.startReplaceGroup(-1109640505);
            ComposerKt.sourceInformation($composer3, "533@26945L7");
            if (bandRegistry == null) {
                CompositionLocal this_$iv16 = LocalShardId;
                ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume15 = $composer3.consume(this_$iv16);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                TextShardId textShardId = (TextShardId) objConsume15;
                if (textShardId != null) {
                    messageId = textShardId.getMessageId();
                } else {
                    messageId = null;
                }
            } else if (bandRow != null) {
                messageId = bandRow.getMessageId();
            } else {
                messageId = null;
            }
            $composer3.endReplaceGroup();
            String blankTapMessageId = messageId;
            boolean wantsBlankTap = (blankTapHandler == null || blankTapMessageId == null) ? false : z;
            $composer3.startReplaceGroup(-1109630348);
            ComposerKt.sourceInformation($composer3, "538@27338L321,538@27288L371");
            if (bandRegistry != null && bandRow != null && bandRow.isLastRow()) {
                String messageId2 = bandRow.getMessageId();
                $composer3.startReplaceGroup(-1109625673);
                ComposerKt.sourceInformation($composer3, "CC(remember):StreamingMarkdownText.kt#9igjgp");
                boolean invalid$iv8 = $composer3.changedInstance(layoutCoordinatesHolder2) | $composer3.changedInstance(layoutResultHolder) | $composer3.changedInstance(bandRegistry) | $composer3.changed(bandRow);
                Object value$iv12 = $composer3.rememberedValue();
                if (invalid$iv8 || value$iv12 == Composer.Companion.getEmpty()) {
                    value$iv12 = new Function1() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda17
                        public final Object invoke(Object obj) {
                            return StreamingMarkdownTextKt.MdText_Pe0auvc$lambda$40$lambda$39(bandRegistry, bandRow, layoutCoordinatesHolder2, layoutResultHolder, (DisposableEffectScope) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv12);
                }
                $composer3.endReplaceGroup();
                EffectsKt.DisposableEffect(bandRegistry, messageId2, (Function1) value$iv12, $composer3, 0);
            }
            $composer3.endReplaceGroup();
            CompositionLocal this_$iv17 = CompositionLocalsKt.getLocalTextToolbar();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume16 = $composer3.consume(this_$iv17);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            State textToolbar$delegate = SnapshotStateKt.rememberUpdatedState(objConsume16, $composer3, 0);
            $composer3.startReplaceGroup(-1109592004);
            ComposerKt.sourceInformation($composer3, "557@28375L4754");
            if (hasUrlAnnotation || hasInlineCodeAnnotation || wantsBlankTap) {
                Modifier modifier9 = Modifier.Companion;
                Object[] objArr = {annotatedString, Boolean.valueOf(wantsBlankTap), bandRow};
                $composer3.startReplaceGroup(-1109588056);
                ComposerKt.sourceInformation($composer3, "CC(remember):StreamingMarkdownText.kt#9igjgp");
                boolean zChangedInstance = $composer3.changedInstance(selectionController2) | $composer3.changed(textToolbar$delegate) | $composer3.changedInstance(layoutResultHolder) | (($dirty & 14) == 4 ? z : false) | $composer3.changedInstance(bandRegistry) | $composer3.changed(bandRow) | $composer3.changedInstance(layoutCoordinatesHolder2) | $composer3.changed(wantsBlankTap) | $composer3.changed(blankTapMessageId) | $composer3.changed(blankTapHandler) | $composer3.changed(urlClickHandler) | $composer3.changedInstance(clipboardManager);
                HapticFeedback haptics2 = haptics;
                Context context2 = context;
                boolean invalid$iv9 = zChangedInstance | $composer3.changedInstance(haptics2) | $composer3.changedInstance(context2);
                Object value$iv13 = $composer3.rememberedValue();
                if (invalid$iv9 || value$iv13 == Composer.Companion.getEmpty()) {
                    layoutCoordinatesHolder = layoutCoordinatesHolder2;
                    mutableState = selection;
                    z2 = false;
                    selectionController = selectionController2;
                    modifier4 = modifier7;
                    value$iv13 = new StreamingMarkdownTextKt$MdText$tapModifier$1$1(selectionController2, textToolbar$delegate, layoutResultHolder, text, bandRegistry, bandRow, layoutCoordinatesHolder, wantsBlankTap, blankTapMessageId, blankTapHandler, urlClickHandler, clipboardManager, haptics2, context2);
                    $composer3.updateRememberedValue(value$iv13);
                } else {
                    modifier4 = modifier7;
                    layoutCoordinatesHolder = layoutCoordinatesHolder2;
                    selectionController = selectionController2;
                    mutableState = selection;
                    z2 = false;
                }
                $composer3.endReplaceGroup();
                modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifier9, objArr, (PointerInputEventHandler) value$iv13);
            } else {
                modifierPointerInput = (Modifier) Modifier.Companion;
                inlineCodeBand = inlineCodeBand;
                inlineCodeBg = inlineCodeBg;
                layoutGen$delegate2 = layoutGen$delegate2;
                modifier4 = modifier7;
                layoutCoordinatesHolder = layoutCoordinatesHolder2;
                layoutResultHolder = layoutResultHolder;
                str = "CC(<get-current>):CompositionLocal.kt#9igjgp";
                $dirty = $dirty;
                $composer3 = $composer3;
                z2 = false;
                fadeMaskModifier = fadeMaskModifier;
                selectionController = selectionController2;
                z = z;
                $dirty3 = $dirty3;
                mutableState = selection;
                cornerPx2 = cornerPx2;
                selectionHighlightColor2 = selectionHighlightColor2;
                lineHeight4 = lineHeight4;
                fontSize4 = fontSize4;
            }
            $composer3.endReplaceGroup();
            Modifier tapModifier = modifierPointerInput;
            CompositionLocal this_$iv18 = TextKt.getLocalTextStyle();
            $composer2 = $composer3;
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, str);
            Object objConsume17 = $composer2.consume(this_$iv18);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            TextStyle textStyleMerge = ((TextStyle) objConsume17).merge(new TextStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, new LineHeightStyle(LineHeightStyle.Alignment.Companion.getCenter-PIaL0Z0(), LineHeightStyle.Trim.Companion.getBoth-EVpEnUU(), (DefaultConstructorMarker) null), 0, 0, (TextMotion) null, 15728639, (DefaultConstructorMarker) null));
            Modifier modifier10 = modifier4;
            Modifier modifierThen = modifier10.then(fadeMaskModifier).then(tapModifier);
            $composer2.startReplaceGroup(-1109363271);
            ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            final LayoutCoordinates[] layoutCoordinatesHolder3 = layoutCoordinatesHolder;
            boolean invalid$iv10 = $composer2.changedInstance(layoutCoordinatesHolder3);
            Object it$iv11 = $composer2.rememberedValue();
            if (invalid$iv10 || it$iv11 == Composer.Companion.getEmpty()) {
                Object value$iv14 = new Function1() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda18
                    public final Object invoke(Object obj) {
                        return StreamingMarkdownTextKt.MdText_Pe0auvc$lambda$44$lambda$43(layoutCoordinatesHolder3, (LayoutCoordinates) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv14);
                it$iv11 = value$iv14;
            }
            $composer2.endReplaceGroup();
            Modifier modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifierThen, (Function1) it$iv11);
            $composer2.startReplaceGroup(-1109360755);
            ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            final TextLayoutResult[] layoutResultHolder2 = layoutResultHolder;
            final MutableState<TextSelection> mutableState2 = mutableState;
            final SelectionController selectionController3 = selectionController;
            final long selectionHighlightColor3 = selectionHighlightColor2;
            boolean invalid$iv11 = $composer2.changedInstance(layoutResultHolder2) | $composer2.changed(shardId) | $composer2.changed(mutableState2) | $composer2.changedInstance(selectionController3) | $composer2.changed(selectionHighlightColor3);
            Object it$iv12 = $composer2.rememberedValue();
            if (invalid$iv11 || it$iv12 == Composer.Companion.getEmpty()) {
                Object value$iv15 = new Function1() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda19
                    public final Object invoke(Object obj) {
                        return StreamingMarkdownTextKt.MdText_Pe0auvc$lambda$46$lambda$45(layoutResultHolder2, shardId, mutableState2, selectionController3, selectionHighlightColor3, (DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv15);
                it$iv12 = value$iv15;
            }
            $composer2.endReplaceGroup();
            Modifier modifierDrawBehind = DrawModifierKt.drawBehind(modifierOnGloballyPositioned, (Function1) it$iv12);
            $composer2.startReplaceGroup(-1109335935);
            ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            boolean zChangedInstance2 = $composer2.changedInstance(layoutResultHolder2);
            if (($dirty & 14) != 4) {
                z = z2;
            }
            final InlineCodeBand inlineCodeBand2 = inlineCodeBand;
            final long inlineCodeBg2 = inlineCodeBg;
            final float cornerPx3 = cornerPx2;
            boolean invalid$iv12 = zChangedInstance2 | z | $composer2.changed(inlineCodeBand2) | $composer2.changed(inlineCodeBg2) | $composer2.changed(cornerPx3);
            Object it$iv13 = $composer2.rememberedValue();
            if (invalid$iv12 || it$iv13 == Composer.Companion.getEmpty()) {
                Object value$iv16 = new Function1() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda20
                    public final Object invoke(Object obj) {
                        return StreamingMarkdownTextKt.MdText_Pe0auvc$lambda$48$lambda$47(layoutResultHolder2, text, inlineCodeBand2, inlineCodeBg2, cornerPx3, (DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv16);
                it$iv13 = value$iv16;
            }
            $composer2.endReplaceGroup();
            Modifier modifierDrawBehind2 = DrawModifierKt.drawBehind(modifierDrawBehind, (Function1) it$iv13);
            $composer2.startReplaceGroup(-1109378751);
            ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            boolean invalid$iv13 = $composer2.changedInstance(layoutResultHolder2);
            Object it$iv14 = $composer2.rememberedValue();
            if (invalid$iv13 || it$iv14 == Composer.Companion.getEmpty()) {
                final MutableIntState layoutGen$delegate3 = layoutGen$delegate2;
                Object value$iv17 = new Function1() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda21
                    public final Object invoke(Object obj) {
                        return StreamingMarkdownTextKt.MdText_Pe0auvc$lambda$50$lambda$49(layoutResultHolder2, layoutGen$delegate3, (TextLayoutResult) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv17);
                it$iv14 = value$iv17;
            }
            $composer2.endReplaceGroup();
            TextKt.Text-IbK3jfQ(searchShown, modifierDrawBehind2, color3, fontSize4, (FontStyle) null, fontWeight2, (FontFamily) null, 0L, (TextDecoration) null, textAlign2, lineHeight4, overflow2, false, maxLines2, 0, map2, (Function1) it$iv14, textStyleMerge, $composer2, (($dirty >> 9) & 896) | (($dirty << 3) & 7168) | (458752 & ($dirty << 3)) | (($dirty3 << 27) & 1879048192), (($dirty >> 9) & 14) | (($dirty >> 18) & 112) | (($dirty >> 9) & 7168) | (458752 & ($dirty >> 9)), 20944);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier5 = modifier10;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier11 = modifier5;
            final long j = fontSize4;
            final long j2 = lineHeight4;
            final FontWeight fontWeight4 = fontWeight2;
            final long j3 = color3;
            final int i11 = maxLines2;
            final int i12 = overflow2;
            final Map<String, InlineTextContent> map3 = map2;
            final boolean z3 = isAtomicSelectionUnit2;
            final TextAlign textAlign3 = textAlign2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda23
                public final Object invoke(Object obj, Object obj2) {
                    return StreamingMarkdownTextKt.MdText_Pe0auvc$lambda$51(text, modifier11, j, j2, fontWeight4, j3, i11, i12, map3, z3, textAlign3, $changed, $changed1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final int MdText_Pe0auvc$lambda$15(MutableIntState $layoutGen$delegate) {
        IntState $this$getValue$iv = (IntState) $layoutGen$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LayoutCoordinates MdText_Pe0auvc$lambda$22$lambda$21(LayoutCoordinates[] $layoutCoordinatesHolder) {
        return $layoutCoordinatesHolder[0];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MdText_Pe0auvc$lambda$35$lambda$34(TextLayoutResult[] $layoutResultHolder, FadeController $fadeController, final long $fadeMaskColor, final ContentDrawScope $this$drawWithContent) {
        Intrinsics.checkNotNullParameter($this$drawWithContent, "$this$drawWithContent");
        $this$drawWithContent.drawContent();
        final TextLayoutResult result = $layoutResultHolder[0];
        if (result == null) {
            return Unit.INSTANCE;
        }
        final int maxOffset = result.getLayoutInput().getText().length();
        $fadeController.forEachActive(new Function3() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda27
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return StreamingMarkdownTextKt.MdText_Pe0auvc$lambda$35$lambda$34$lambda$33(maxOffset, $this$drawWithContent, result, $fadeMaskColor, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), ((Float) obj3).floatValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MdText_Pe0auvc$lambda$35$lambda$34$lambda$33(int $maxOffset, ContentDrawScope $this_drawWithContent, TextLayoutResult $result, long $fadeMaskColor, int start, int end, float alpha) {
        int e;
        if (alpha < 1.0f && (e = RangesKt.coerceAtMost(end, $maxOffset)) > start) {
            DrawScope.drawPath-LG529CI$default((DrawScope) $this_drawWithContent, $result.getPathForRange(start, e), Color.copy-wmQWz5c$default($fadeMaskColor, 1.0f - alpha, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult MdText_Pe0auvc$lambda$40$lambda$39(final UsageTapBandRegistry $bandRegistry, final UsageTapBandRow $bandRow, final LayoutCoordinates[] $layoutCoordinatesHolder, final TextLayoutResult[] $layoutResultHolder, DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        final UsageTapBandRegistry.TextNode node = new UsageTapBandRegistry.TextNode(new Function0() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda47
            public final Object invoke() {
                return StreamingMarkdownTextKt.MdText_Pe0auvc$lambda$40$lambda$39$lambda$36($layoutCoordinatesHolder);
            }
        }, new Function0() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda48
            public final Object invoke() {
                return StreamingMarkdownTextKt.MdText_Pe0auvc$lambda$40$lambda$39$lambda$37($layoutResultHolder);
            }
        });
        $bandRegistry.addText($bandRow.getMessageId(), node);
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$MdText_Pe0auvc$lambda$40$lambda$39$$inlined$onDispose$1
            public void dispose() {
                $bandRegistry.removeText($bandRow.getMessageId(), node);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LayoutCoordinates MdText_Pe0auvc$lambda$40$lambda$39$lambda$36(LayoutCoordinates[] $layoutCoordinatesHolder) {
        return $layoutCoordinatesHolder[0];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextLayoutResult MdText_Pe0auvc$lambda$40$lambda$39$lambda$37(TextLayoutResult[] $layoutResultHolder) {
        return $layoutResultHolder[0];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextToolbar MdText_Pe0auvc$lambda$41(State<? extends TextToolbar> state) {
        Object thisObj$iv = state.getValue();
        return (TextToolbar) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MdText_Pe0auvc$lambda$50$lambda$49(TextLayoutResult[] $layoutResultHolder, MutableIntState $layoutGen$delegate, TextLayoutResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        TextLayoutResult prev = $layoutResultHolder[0];
        $layoutResultHolder[0] = result;
        if (prev == null || prev.getLayoutInput().getText() != result.getLayoutInput().getText() || !IntSize.equals-impl0(prev.getSize-YbymL2g(), result.getSize-YbymL2g()) || prev.getLineCount() != result.getLineCount()) {
            $layoutGen$delegate.setIntValue(MdText_Pe0auvc$lambda$15($layoutGen$delegate) + 1);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MdText_Pe0auvc$lambda$44$lambda$43(LayoutCoordinates[] $layoutCoordinatesHolder, LayoutCoordinates it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $layoutCoordinatesHolder[0] = it;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MdText_Pe0auvc$lambda$46$lambda$45(TextLayoutResult[] $layoutResultHolder, TextShardId $shardId, MutableState $selectionState, SelectionController $selectionController, long $selectionHighlightColor, DrawScope $this$drawBehind) {
        Intrinsics.checkNotNullParameter($this$drawBehind, "$this$drawBehind");
        TextLayoutResult result0 = $layoutResultHolder[0];
        TextSelection sel = $selectionState != null ? (TextSelection) $selectionState.getValue() : null;
        if (result0 != null && $shardId != null && sel != null) {
            MinisTextKitSelectionKt.m610drawSelectionForShardkKL39v8($this$drawBehind, $shardId, result0, sel, $selectionController, $selectionHighlightColor);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MdText_Pe0auvc$lambda$48$lambda$47(TextLayoutResult[] textLayoutResultArr, AnnotatedString annotatedString, InlineCodeBand inlineCodeBand, long j, float f, DrawScope drawScope) {
        Intrinsics.checkNotNullParameter(drawScope, "$this$drawBehind");
        boolean z = false;
        TextLayoutResult textLayoutResult = textLayoutResultArr[0];
        if (textLayoutResult == null) {
            return Unit.INSTANCE;
        }
        TextLayoutResult textLayoutResult2 = textLayoutResult;
        int length = textLayoutResult2.getLayoutInput().getText().getText().length();
        int lineCount = textLayoutResult2.getLineCount();
        if (length == 0 || lineCount == 0) {
            return Unit.INSTANCE;
        }
        for (AnnotatedString.Range range : annotatedString.getStringAnnotations("inline_code", 0, annotatedString.length())) {
            int iCoerceIn = RangesKt.coerceIn(range.getStart(), z ? 1 : 0, length);
            int iCoerceIn2 = RangesKt.coerceIn(range.getEnd(), z ? 1 : 0, length);
            if (iCoerceIn2 > iCoerceIn) {
                int iCoerceIn3 = RangesKt.coerceIn(textLayoutResult2.getLineForOffset(iCoerceIn), z ? 1 : 0, lineCount - 1);
                int iCoerceIn4 = RangesKt.coerceIn(textLayoutResult2.getLineForOffset(iCoerceIn2 - 1), z ? 1 : 0, lineCount - 1);
                if (iCoerceIn4 < iCoerceIn3) {
                    Log.d("StreamingMd", "skip inline_code: endLine<startLine annStart=" + range.getStart() + " annEnd=" + range.getEnd() + " clamped=[" + iCoerceIn + "," + iCoerceIn2 + ") lineCount=" + lineCount + " maxOffset=" + length);
                } else {
                    if (iCoerceIn3 <= iCoerceIn4) {
                        int i = iCoerceIn3;
                        while (true) {
                            int lineStart = i == iCoerceIn3 ? iCoerceIn : textLayoutResult2.getLineStart(i);
                            int lineEnd$default = i == iCoerceIn4 ? iCoerceIn2 : TextLayoutResult.getLineEnd$default(textLayoutResult2, i, z, 2, (Object) null);
                            if (lineEnd$default > lineStart) {
                                float left = Float.POSITIVE_INFINITY;
                                float right = Float.NEGATIVE_INFINITY;
                                for (int i2 = lineStart; i2 < lineEnd$default; i2++) {
                                    Rect boundingBox = textLayoutResult2.getBoundingBox(i2);
                                    if (boundingBox.getRight() - boundingBox.getLeft() > 0.0f) {
                                        if (boundingBox.getLeft() < left) {
                                            left = boundingBox.getLeft();
                                        }
                                        if (boundingBox.getRight() > right) {
                                            right = boundingBox.getRight();
                                        }
                                    }
                                }
                                if ((Math.abs(left) <= Float.MAX_VALUE ? true : z) && right > left) {
                                    float lineBaseline = textLayoutResult2.getLineBaseline(i);
                                    float aboveBaseline = lineBaseline - inlineCodeBand.getAboveBaseline();
                                    DrawScope.drawRoundRect-u-Aw5IA$default(drawScope, j, Offset.constructor-impl((((long) Float.floatToRawIntBits(left)) << 32) | (((long) Float.floatToRawIntBits(aboveBaseline)) & 4294967295L)), Size.constructor-impl((((long) Float.floatToRawIntBits(right - left)) << 32) | (((long) Float.floatToRawIntBits((lineBaseline + inlineCodeBand.getBelowBaseline()) - aboveBaseline)) & 4294967295L)), CornerRadius.constructor-impl((((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L)), (DrawStyle) null, 0.0f, (ColorFilter) null, 0, 240, (Object) null);
                                }
                            }
                            int i3 = iCoerceIn4;
                            int i4 = i;
                            if (i4 == i3) {
                                break;
                            }
                            i = i4 + 1;
                            iCoerceIn4 = i3;
                            iCoerceIn2 = iCoerceIn2;
                            iCoerceIn3 = iCoerceIn3;
                            iCoerceIn = iCoerceIn;
                            lineCount = lineCount;
                            length = length;
                            textLayoutResult2 = textLayoutResult2;
                            z = false;
                        }
                        lineCount = lineCount;
                        length = length;
                        textLayoutResult2 = textLayoutResult2;
                    }
                    z = false;
                }
            } else {
                z = false;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long streamingThrottleFor(String content) {
        if (content.length() < 500) {
            return 200L;
        }
        if (content.length() < 2000) {
            return 300L;
        }
        if (content.length() < 32000) {
            return 500L;
        }
        if (content.length() < 64000) {
            return 1000L;
        }
        return content.length() < 128000 ? 1500L : 2000L;
    }

    public static final void StreamingMarkdownText(final String content, final boolean isStreaming, Modifier modifier, TextShardId shardId, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        TextShardId textShardId;
        final Modifier modifier3;
        TextShardId shardId2;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer $composer2 = $composer.startRestartGroup(-482702250);
        ComposerKt.sourceInformation($composer2, "C(StreamingMarkdownText)841@43693L57:StreamingMarkdownText.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(content) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(isStreaming) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? INCR_TAIL_MARGIN : 128;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty |= 3072;
            textShardId = shardId;
        } else if (($changed & 3072) == 0) {
            textShardId = shardId;
            $dirty |= $composer2.changed(textShardId) ? 2048 : 1024;
        } else {
            textShardId = shardId;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
            shardId2 = textShardId;
        } else {
            modifier3 = i2 != 0 ? (Modifier) Modifier.Companion : modifier2;
            shardId2 = i3 != 0 ? null : textShardId;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-482702250, $dirty2, -1, "com.openminis.app.ui.chat.StreamingMarkdownText (StreamingMarkdownText.kt:834)");
            }
            $composer2.startReplaceGroup(-1499687486);
            ComposerKt.sourceInformation($composer2, "836@43586L81,836@43530L137");
            if (shardId2 != null) {
                CompositionLocalKt.CompositionLocalProvider(LocalShardId.provides(shardId2), ComposableLambdaKt.rememberComposableLambda(-1304685157, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt.StreamingMarkdownText.1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer3, int $changed2) {
                        ComposerKt.sourceInformation($composer3, "C837@43600L57:StreamingMarkdownText.kt#6dln9g");
                        if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1304685157, $changed2, -1, "com.openminis.app.ui.chat.StreamingMarkdownText.<anonymous> (StreamingMarkdownText.kt:837)");
                            }
                            StreamingMarkdownTextKt.StreamingMarkdownTextBody(content, isStreaming, modifier3, $composer3, 0, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer3.skipToGroupEnd();
                    }
                }, $composer2, 54), $composer2, ProvidedValue.$stable | 48);
                $composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Modifier modifier4 = modifier3;
                    final TextShardId textShardId2 = shardId2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda58
                        public final Object invoke(Object obj, Object obj2) {
                            return StreamingMarkdownTextKt.StreamingMarkdownText$lambda$52(content, isStreaming, modifier4, textShardId2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer2.endReplaceGroup();
            StreamingMarkdownTextBody(content, isStreaming, modifier3, $composer2, ($dirty2 & 14) | ($dirty2 & 112) | ($dirty2 & 896), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            final Modifier modifier5 = modifier3;
            final TextShardId textShardId3 = shardId2;
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda59
                public final Object invoke(Object obj, Object obj2) {
                    return StreamingMarkdownTextKt.StreamingMarkdownText$lambda$53(content, isStreaming, modifier5, textShardId3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void StreamingMarkdownTextBody(final String content, final boolean isStreaming, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        final Modifier modifier3;
        Composer $composer2 = $composer.startRestartGroup(-167264332);
        ComposerKt.sourceInformation($composer2, "C(StreamingMarkdownTextBody)855@44348L292,855@44289L351,868@44737L17,869@44773L55,872@44989L36,873@45061L428,873@45030L459,885@45514L1515,885@45495L1534:StreamingMarkdownText.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(content) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(isStreaming) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? INCR_TAIL_MARGIN : 128;
        } else {
            modifier2 = modifier;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            modifier3 = i2 != 0 ? (Modifier) Modifier.Companion : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-167264332, $dirty2, -1, "com.openminis.app.ui.chat.StreamingMarkdownTextBody (StreamingMarkdownText.kt:849)");
            }
            Boolean boolValueOf = Boolean.valueOf(isStreaming);
            $composer2.startReplaceGroup(2143490706);
            ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            boolean invalid$iv = (($dirty2 & 112) == 32) | (($dirty2 & 14) == 4);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (Function2) new StreamingMarkdownTextKt$StreamingMarkdownTextBody$displayContent$2$1(isStreaming, content, null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            State displayContent$delegate = SnapshotStateKt.produceState(content, content, boolValueOf, (Function2) it$iv, $composer2, ($dirty2 & 14) | (($dirty2 << 3) & 112) | (($dirty2 << 3) & 896));
            MdColors mdColors = currentMdColors($composer2, 0);
            $composer2.startReplaceGroup(2143504069);
            ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MutableState blocks$delegate = (MutableState) it$iv2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(2143510962);
            ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new IncrementalParseState();
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            IncrementalParseState parseState = (IncrementalParseState) it$iv3;
            $composer2.endReplaceGroup();
            String strStreamingMarkdownTextBody$lambda$55 = StreamingMarkdownTextBody$lambda$55(displayContent$delegate);
            $composer2.startReplaceGroup(2143513658);
            ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changed(displayContent$delegate) | $composer2.changedInstance(parseState) | $composer2.changed(mdColors);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = (Function2) new StreamingMarkdownTextKt$StreamingMarkdownTextBody$1$1(parseState, displayContent$delegate, mdColors, blocks$delegate, null);
                $composer2.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(strStreamingMarkdownTextBody$lambda$55, (Function2) it$iv4, $composer2, 0);
            ShardSubIndexScope(ComposableLambdaKt.rememberComposableLambda(-634708925, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt.StreamingMarkdownTextBody.2
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    Function0 factory$iv$iv$iv;
                    ComposerKt.sourceInformation($composer3, "C886@45524L1499:StreamingMarkdownText.kt#6dln9g");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-634708925, $changed2, -1, "com.openminis.app.ui.chat.StreamingMarkdownTextBody.<anonymous> (StreamingMarkdownText.kt:886)");
                        }
                        Modifier modifier$iv = modifier3;
                        boolean z = isStreaming;
                        MutableState<List<MdBlock>> mutableState = blocks$delegate;
                        int $changed$iv = 0;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                        Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            factory$iv$iv$iv = factory$iv$iv$iv2;
                            $composer3.createNode(factory$iv$iv$iv);
                        } else {
                            factory$iv$iv$iv = factory$iv$iv$iv2;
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
                        int i3 = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                        int i4 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1256856558, "C:StreamingMarkdownText.kt#6dln9g");
                        int lastIdx = StreamingMarkdownTextKt.StreamingMarkdownTextBody$lambda$57(mutableState).size() - 1;
                        if (z) {
                            $composer3.startReplaceGroup(1256909412);
                            ComposerKt.sourceInformation($composer3, "*905@46835L22,903@46716L141");
                            Iterable $this$forEachIndexed$iv = StreamingMarkdownTextKt.StreamingMarkdownTextBody$lambda$57(mutableState);
                            int $i$f$forEachIndexed = 0;
                            int idx = 0;
                            for (Object item$iv : $this$forEachIndexed$iv) {
                                int index$iv = idx + 1;
                                if (idx < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                final MdBlock block = (MdBlock) item$iv;
                                Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                                int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                                int $i$f$forEachIndexed3 = idx;
                                CompositionLocalKt.CompositionLocalProvider(StreamingFadeKt.getLocalAppendOnlyFade().provides(Boolean.valueOf($i$f$forEachIndexed3 == lastIdx)), ComposableLambdaKt.rememberComposableLambda(1775579745, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$StreamingMarkdownTextBody$2$1$1$1
                                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) throws NoWhenBranchMatchedException {
                                        invoke((Composer) p1, ((Number) p2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                                    public final void invoke(Composer $composer4, int $changed3) throws NoWhenBranchMatchedException {
                                        ComposerKt.sourceInformation($composer4, "C905@46837L18:StreamingMarkdownText.kt#6dln9g");
                                        if (($changed3 & 3) == 2 && $composer4.getSkipping()) {
                                            $composer4.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1775579745, $changed3, -1, "com.openminis.app.ui.chat.StreamingMarkdownTextBody.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StreamingMarkdownText.kt:905)");
                                        }
                                        StreamingMarkdownTextKt.RenderBlock(block, $composer4, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, $composer3, 54), $composer3, ProvidedValue.$stable | 48);
                                idx = index$iv;
                                $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                                $i$f$forEachIndexed = $i$f$forEachIndexed2;
                                lastIdx = lastIdx;
                                $changed$iv = $changed$iv;
                            }
                            $composer3.endReplaceGroup();
                        } else {
                            $composer3.startReplaceGroup(1257182336);
                            ComposerKt.sourceInformation($composer3, "*908@46975L22,908@46951L46");
                            Iterable $this$forEachIndexed$iv3 = StreamingMarkdownTextKt.StreamingMarkdownTextBody$lambda$57(mutableState);
                            int $i$f$forEachIndexed4 = 0;
                            int index$iv2 = 0;
                            for (Iterator it = $this$forEachIndexed$iv3.iterator(); it.hasNext(); it = it) {
                                Object item$iv2 = it.next();
                                int index$iv3 = index$iv2 + 1;
                                if (index$iv2 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                Iterable $this$forEachIndexed$iv4 = $this$forEachIndexed$iv3;
                                final MdBlock block2 = (MdBlock) item$iv2;
                                StreamingMarkdownTextKt.WithSearchPath("b" + index$iv2, ComposableLambdaKt.rememberComposableLambda(-1038644647, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$StreamingMarkdownTextBody$2$1$2$1
                                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) throws NoWhenBranchMatchedException {
                                        invoke((Composer) p1, ((Number) p2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                                    public final void invoke(Composer $composer4, int $changed3) throws NoWhenBranchMatchedException {
                                        ComposerKt.sourceInformation($composer4, "C908@46977L18:StreamingMarkdownText.kt#6dln9g");
                                        if (($changed3 & 3) == 2 && $composer4.getSkipping()) {
                                            $composer4.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1038644647, $changed3, -1, "com.openminis.app.ui.chat.StreamingMarkdownTextBody.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StreamingMarkdownText.kt:908)");
                                        }
                                        StreamingMarkdownTextKt.RenderBlock(block2, $composer4, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, $composer3, 54), $composer3, 48);
                                index$iv2 = index$iv3;
                                $this$forEachIndexed$iv3 = $this$forEachIndexed$iv4;
                                $i$f$forEachIndexed4 = $i$f$forEachIndexed4;
                            }
                            $composer3.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer3);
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
            }, $composer2, 54), $composer2, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier4 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda62
                public final Object invoke(Object obj, Object obj2) {
                    return StreamingMarkdownTextKt.StreamingMarkdownTextBody$lambda$61(content, isStreaming, modifier4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String StreamingMarkdownTextBody$lambda$55(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<MdBlock> StreamingMarkdownTextBody$lambda$57(MutableState<List<MdBlock>> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (List) $this$getValue$iv.getValue();
    }

    public static final void MarkdownDocument(final String content, Modifier modifier, PaddingValues contentPadding, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        PaddingValues contentPadding2;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer $composer2 = $composer.startRestartGroup(-607097109);
        ComposerKt.sourceInformation($composer2, "C(MarkdownDocument)P(!1,2)950@48838L17,951@48874L64,952@48967L578,952@48943L602,968@49671L474,965@49583L562:StreamingMarkdownText.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(content) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            contentPadding2 = contentPadding;
        } else if (($changed & 384) == 0) {
            contentPadding2 = contentPadding;
            $dirty |= $composer2.changed(contentPadding2) ? INCR_TAIL_MARGIN : 128;
        } else {
            contentPadding2 = contentPadding;
        }
        if (($dirty & 147) == 146 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            Modifier modifier3 = i2 != 0 ? (Modifier) Modifier.Companion : modifier2;
            PaddingValues contentPadding3 = i3 != 0 ? PaddingKt.PaddingValues-0680j_4(Dp.constructor-impl(0)) : contentPadding2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-607097109, $dirty, -1, "com.openminis.app.ui.chat.MarkdownDocument (StreamingMarkdownText.kt:946)");
            }
            MdColors mdColors = currentMdColors($composer2, 0);
            $composer2.startReplaceGroup(-939544708);
            ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            boolean invalid$iv = ($dirty & 14) == 4;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final MutableState blocks$delegate = (MutableState) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-939541218);
            ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            boolean invalid$iv2 = (($dirty & 14) == 4) | $composer2.changed(mdColors) | $composer2.changed(blocks$delegate);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (Function2) new StreamingMarkdownTextKt$MarkdownDocument$1$1(content, mdColors, blocks$delegate, null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(content, (Function2) it$iv2, $composer2, $dirty & 14);
            $composer2.startReplaceGroup(-939518794);
            ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changed(blocks$delegate);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda7
                    public final Object invoke(Object obj) {
                        return StreamingMarkdownTextKt.MarkdownDocument$lambda$69$lambda$68(blocks$delegate, (LazyListScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer2.endReplaceGroup();
            LazyDslKt.LazyColumn(modifier3, (LazyListState) null, contentPadding3, false, (Arrangement.Vertical) null, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) it$iv3, $composer2, (($dirty >> 3) & 14) | ($dirty & 896), 506);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
            contentPadding2 = contentPadding3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier4 = modifier2;
            final PaddingValues paddingValues = contentPadding2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda8
                public final Object invoke(Object obj, Object obj2) {
                    return StreamingMarkdownTextKt.MarkdownDocument$lambda$70(content, modifier4, paddingValues, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final List<MdBlock> MarkdownDocument$lambda$63(MutableState<List<MdBlock>> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (List) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarkdownDocument$lambda$69$lambda$68(MutableState $blocks$delegate, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        final List<MdBlock> listMarkdownDocument$lambda$63 = MarkdownDocument$lambda$63($blocks$delegate);
        final Function2 key$iv = new Function2() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda60
            public final Object invoke(Object obj, Object obj2) {
                return StreamingMarkdownTextKt.MarkdownDocument$lambda$69$lambda$68$lambda$66(((Integer) obj).intValue(), (MdBlock) obj2);
            }
        };
        $this$LazyColumn.items(listMarkdownDocument$lambda$63.size(), new Function1<Integer, Object>() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$MarkdownDocument$lambda$69$lambda$68$$inlined$itemsIndexed$default$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return key$iv.invoke(Integer.valueOf(index), listMarkdownDocument$lambda$63.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$MarkdownDocument$lambda$69$lambda$68$$inlined$itemsIndexed$default$2
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                listMarkdownDocument$lambda$63.get(index);
                return null;
            }
        }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$MarkdownDocument$lambda$69$lambda$68$$inlined$itemsIndexed$default$3
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) throws NoWhenBranchMatchedException {
                invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
                ComposerKt.sourceInformation($composer, "CN(it)214@10668L26:LazyDsl.kt#428nma");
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
                    ComposerKt.traceEventStart(2039820996, $dirty, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                }
                MdBlock block = (MdBlock) listMarkdownDocument$lambda$63.get(it);
                $composer.startReplaceGroup(-159490312);
                ComposerKt.sourceInformation($composer, "C*975@50111L18:StreamingMarkdownText.kt#6dln9g");
                StreamingMarkdownTextKt.RenderBlock(block, $composer, ((($dirty & 14) | ($dirty & 112)) >> 6) & 14);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object MarkdownDocument$lambda$69$lambda$68$lambda$66(int idx, MdBlock b) {
        Intrinsics.checkNotNullParameter(b, "b");
        return idx + ":" + b.getRaw();
    }

    public static final List<String> splitMarkdownIntoBlockTexts(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (content.length() == 0) {
            return CollectionsKt.emptyList();
        }
        List out = new ArrayList();
        StringBuilder cur = new StringBuilder();
        boolean inFence = false;
        List<String> lines = StringsKt.lines(content);
        for (String line : lines) {
            String trimmed = StringsKt.trimStart(line).toString();
            boolean isFence = StringsKt.startsWith$default(trimmed, "```", false, 2, (Object) null);
            if (isFence) {
                if (inFence) {
                    cur.append(line).append('\n');
                    inFence = false;
                    splitMarkdownIntoBlockTexts$flush(cur, out);
                } else {
                    splitMarkdownIntoBlockTexts$flush(cur, out);
                    cur.append(line).append('\n');
                    inFence = true;
                }
            } else if (inFence) {
                cur.append(line).append('\n');
            } else if (!StringsKt.isBlank(line)) {
                cur.append(line).append('\n');
            } else {
                splitMarkdownIntoBlockTexts$flush(cur, out);
            }
        }
        splitMarkdownIntoBlockTexts$flush(cur, out);
        return out;
    }

    private static final void splitMarkdownIntoBlockTexts$flush(StringBuilder cur, List<String> list) {
        if (cur.length() > 0) {
            String string = cur.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            list.add(StringsKt.trimEnd(string, new char[]{'\n'}));
            StringsKt.clear(cur);
        }
    }

    private static final boolean isFenceFragment(String fragment) {
        Object element$iv;
        String it;
        Sequence $this$firstOrNull$iv = StringsKt.lineSequence(fragment);
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (String) element$iv;
        } while (StringsKt.isBlank(it));
        String firstLine = (String) element$iv;
        if (firstLine == null) {
            return false;
        }
        return StringsKt.startsWith$default(StringsKt.trimStart(firstLine).toString(), "```", false, 2, (Object) null);
    }

    public static /* synthetic */ List coalesceMarkdownFragments$default(List list, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 2000;
        }
        return coalesceMarkdownFragments(list, i);
    }

    public static final List<String> coalesceMarkdownFragments(List<String> list, int maxChars) {
        Intrinsics.checkNotNullParameter(list, "fragments");
        if (list.size() <= 1) {
            return list;
        }
        ArrayList out = new ArrayList(list.size());
        StringBuilder acc = new StringBuilder();
        for (String frag : list) {
            if (isFenceFragment(frag)) {
                coalesceMarkdownFragments$flush$72(acc, out);
                out.add(frag);
            } else {
                if ((acc.length() > 0) && acc.length() + 2 + frag.length() > maxChars) {
                    coalesceMarkdownFragments$flush$72(acc, out);
                }
                if (acc.length() > 0) {
                    acc.append("\n\n");
                }
                acc.append(frag);
            }
        }
        coalesceMarkdownFragments$flush$72(acc, out);
        return out;
    }

    private static final void coalesceMarkdownFragments$flush$72(StringBuilder acc, ArrayList<String> arrayList) {
        if (acc.length() > 0) {
            arrayList.add(acc.toString());
            acc.setLength(0);
        }
    }

    public static final void MarkdownBlock(final String rawText, final boolean isStreaming, Modifier modifier, TextShardId shardId, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        TextShardId textShardId;
        final Modifier modifier3;
        TextShardId shardId2;
        Intrinsics.checkNotNullParameter(rawText, "rawText");
        Composer $composer2 = $composer.startRestartGroup(1810889142);
        ComposerKt.sourceInformation($composer2, "C(MarkdownBlock)P(2)1159@57465L49:StreamingMarkdownText.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(rawText) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(isStreaming) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? INCR_TAIL_MARGIN : 128;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty |= 3072;
            textShardId = shardId;
        } else if (($changed & 3072) == 0) {
            textShardId = shardId;
            $dirty |= $composer2.changed(textShardId) ? 2048 : 1024;
        } else {
            textShardId = shardId;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
            shardId2 = textShardId;
        } else {
            modifier3 = i2 != 0 ? (Modifier) Modifier.Companion : modifier2;
            shardId2 = i3 != 0 ? null : textShardId;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1810889142, $dirty2, -1, "com.openminis.app.ui.chat.MarkdownBlock (StreamingMarkdownText.kt:1147)");
            }
            $composer2.startReplaceGroup(-1197778175);
            ComposerKt.sourceInformation($composer2, "1149@57103L336,1149@57047L392");
            if (shardId2 != null) {
                CompositionLocalKt.CompositionLocalProvider(LocalShardId.provides(shardId2), ComposableLambdaKt.rememberComposableLambda(1694341115, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt.MarkdownBlock.1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer3, int $changed2) {
                        ComposerKt.sourceInformation($composer3, "C1153@57348L81,1153@57329L100:StreamingMarkdownText.kt#6dln9g");
                        if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1694341115, $changed2, -1, "com.openminis.app.ui.chat.MarkdownBlock.<anonymous> (StreamingMarkdownText.kt:1153)");
                            }
                            final String str = rawText;
                            final boolean z = isStreaming;
                            final Modifier modifier4 = modifier3;
                            StreamingMarkdownTextKt.ShardSubIndexScope(ComposableLambdaKt.rememberComposableLambda(63053066, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt.MarkdownBlock.1.1
                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                    invoke((Composer) p1, ((Number) p2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer4, int $changed3) {
                                    ComposerKt.sourceInformation($composer4, "C1154@57366L49:StreamingMarkdownText.kt#6dln9g");
                                    if (($changed3 & 3) != 2 || !$composer4.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(63053066, $changed3, -1, "com.openminis.app.ui.chat.MarkdownBlock.<anonymous>.<anonymous> (StreamingMarkdownText.kt:1154)");
                                        }
                                        StreamingMarkdownTextKt.MarkdownBlockBody(str, z, modifier4, $composer4, 0, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer4.skipToGroupEnd();
                                }
                            }, $composer3, 54), $composer3, 6);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer3.skipToGroupEnd();
                    }
                }, $composer2, 54), $composer2, ProvidedValue.$stable | 48);
                $composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Modifier modifier4 = modifier3;
                    final TextShardId textShardId2 = shardId2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda49
                        public final Object invoke(Object obj, Object obj2) {
                            return StreamingMarkdownTextKt.MarkdownBlock$lambda$73(rawText, isStreaming, modifier4, textShardId2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer2.endReplaceGroup();
            MarkdownBlockBody(rawText, isStreaming, modifier3, $composer2, ($dirty2 & 14) | ($dirty2 & 112) | ($dirty2 & 896), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            final Modifier modifier5 = modifier3;
            final TextShardId textShardId3 = shardId2;
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda50
                public final Object invoke(Object obj, Object obj2) {
                    return StreamingMarkdownTextKt.MarkdownBlock$lambda$74(rawText, isStreaming, modifier5, textShardId3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MarkdownBlockBody(final String str, final boolean z, Modifier modifier, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        Modifier modifier3;
        Object obj;
        Function0 function0;
        Function0 function1;
        Function0 function2;
        String str2;
        String str3;
        Function0 function3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1070559980);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(MarkdownBlockBody)P(2)1184@58728L56,1319@66342L74,1319@66296L120,1326@66717L17,1327@66753L55,1329@66901L36,1334@67238L35,1335@67309L3542,1335@67278L3573,1403@71712L1175:StreamingMarkdownText.kt#6dln9g");
        int i3 = i;
        if ((i2 & 1) != 0) {
            i3 |= 6;
        } else if ((i & 6) == 0) {
            i3 |= composerStartRestartGroup.changed(str) ? 4 : 2;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
            modifier2 = modifier;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= composerStartRestartGroup.changed(modifier2) ? INCR_TAIL_MARGIN : 128;
        } else {
            modifier2 = modifier;
        }
        int i5 = i3;
        if ((i5 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            modifier3 = i4 != 0 ? (Modifier) Modifier.Companion : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1070559980, i5, -1, "com.openminis.app.ui.chat.MarkdownBlockBody (StreamingMarkdownText.kt:1167)");
            }
            composerStartRestartGroup.startReplaceGroup(778826182);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Pair[] pairArr = {null};
                composerStartRestartGroup.updateRememberedValue(pairArr);
                objRememberedValue = pairArr;
            }
            Pair[] pairArr2 = (Pair[]) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(778863599);
            ComposerKt.sourceInformation(composerStartRestartGroup, "1201@59799L312,1226@61417L17,1227@61457L58,1228@61548L624,1228@61524L648,1266@63631L619");
            if (!z) {
                composerStartRestartGroup.startReplaceGroup(778860710);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):StreamingMarkdownText.kt#9igjgp");
                boolean z2 = (i5 & 14) == 4;
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (z2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                    Object objCachedBlocks = MarkdownParseCaches.INSTANCE.cachedBlocks(str);
                    if (objCachedBlocks == null) {
                        Pair pair = pairArr2[0];
                        if (pair != null) {
                            if (!Intrinsics.areEqual(pair.getFirst(), str)) {
                                pair = null;
                            }
                            if (pair != null) {
                                objCachedBlocks = (List) pair.getSecond();
                            }
                        }
                        objCachedBlocks = null;
                    }
                    composerStartRestartGroup.updateRememberedValue(objCachedBlocks);
                    objRememberedValue2 = objCachedBlocks;
                }
                List list = (List) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(778904927);
                ComposerKt.sourceInformation(composerStartRestartGroup, "1221@61218L146");
                if (list != null) {
                    int i6 = (i5 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, ((i6 >> 3) & 14) | ((i6 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier3);
                    Function0 constructor = ComposeUiNode.Companion.getConstructor();
                    int i7 = ((((i6 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        function3 = constructor;
                        composerStartRestartGroup.createNode(function3);
                    } else {
                        function3 = constructor;
                        composerStartRestartGroup.useNode();
                    }
                    Composer composer2 = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer2, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer2, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (composer2.getInserting() || !Intrinsics.areEqual(composer2.rememberedValue(), Integer.valueOf(iHashCode))) {
                        composer2.updateRememberedValue(Integer.valueOf(iHashCode));
                        composer2.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
                    }
                    Updater.set-impl(composer2, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                    int i8 = (i7 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                    int i9 = ((i6 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1468231808, "C:StreamingMarkdownText.kt#6dln9g");
                    composerStartRestartGroup.startReplaceGroup(-1338110788);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*1222@61326L22,1222@61302L46");
                    List list2 = list;
                    int i10 = 0;
                    int i11 = 0;
                    for (Object obj2 : list2) {
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        List list3 = list2;
                        final MdBlock mdBlock = (MdBlock) obj2;
                        WithSearchPath("b" + i11, ComposableLambdaKt.rememberComposableLambda(-1834387688, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$MarkdownBlockBody$1$1$1
                            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) throws NoWhenBranchMatchedException {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                            public final void invoke(Composer $composer, int $changed) throws NoWhenBranchMatchedException {
                                ComposerKt.sourceInformation($composer, "C1222@61328L18:StreamingMarkdownText.kt#6dln9g");
                                if (($changed & 3) == 2 && $composer.getSkipping()) {
                                    $composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1834387688, $changed, -1, "com.openminis.app.ui.chat.MarkdownBlockBody.<anonymous>.<anonymous>.<anonymous> (StreamingMarkdownText.kt:1222)");
                                }
                                StreamingMarkdownTextKt.RenderBlock(mdBlock, $composer, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, 48);
                        i11 = i12;
                        list2 = list3;
                        i8 = i8;
                        i7 = i7;
                        i10 = i10;
                        list = list;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final Modifier modifier4 = modifier3;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda63
                            public final Object invoke(Object obj3, Object obj4) {
                                return StreamingMarkdownTextKt.MarkdownBlockBody$lambda$80(str, z, modifier4, i, i2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                composerStartRestartGroup.endReplaceGroup();
                MdColors mdColorsCurrentMdColors = currentMdColors(composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(778913512);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):StreamingMarkdownText.kt#9igjgp");
                boolean z3 = (i5 & 14) == 4;
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (z3 || objRememberedValue3 == Composer.Companion.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                    objRememberedValue3 = mutableStateMutableStateOf$default;
                }
                MutableState mutableState = (MutableState) objRememberedValue3;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(778916990);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):StreamingMarkdownText.kt#9igjgp");
                boolean zChanged = ((i5 & 14) == 4) | composerStartRestartGroup.changed(mdColorsCurrentMdColors) | composerStartRestartGroup.changed(mutableState);
                Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue4 == Composer.Companion.getEmpty()) {
                    StreamingMarkdownTextKt$MarkdownBlockBody$3$1 streamingMarkdownTextKt$MarkdownBlockBody$3$1 = new StreamingMarkdownTextKt$MarkdownBlockBody$3$1(str, mdColorsCurrentMdColors, mutableState, null);
                    composerStartRestartGroup.updateRememberedValue(streamingMarkdownTextKt$MarkdownBlockBody$3$1);
                    objRememberedValue4 = streamingMarkdownTextKt$MarkdownBlockBody$3$1;
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(str, (Function2) objRememberedValue4, composerStartRestartGroup, i5 & 14);
                List<MdBlock> listMarkdownBlockBody$lambda$82 = MarkdownBlockBody$lambda$82(mutableState);
                if (listMarkdownBlockBody$lambda$82 == null) {
                    Pair pair2 = pairArr2[0];
                    if (pair2 != null) {
                        Pair pair3 = pair2;
                        if (!StringsKt.startsWith$default(str, (String) pair2.getFirst(), false, 2, (Object) null)) {
                            pair3 = null;
                        }
                        if (pair3 != null) {
                            listMarkdownBlockBody$lambda$82 = (List) pair3.getSecond();
                        }
                    }
                    listMarkdownBlockBody$lambda$82 = null;
                }
                List<MdBlock> list4 = listMarkdownBlockBody$lambda$82;
                if (MarkdownBlockBody$lambda$82(mutableState) == null) {
                    int length = str.length();
                    if (list4 != null) {
                        Pair pair4 = pairArr2[0];
                        str2 = "carry(prefix=" + ((pair4 == null || (str3 = (String) pair4.getFirst()) == null) ? null : Integer.valueOf(str3.length())) + ")";
                    } else {
                        str2 = "preview";
                    }
                    Log.i("FreezeEdge", "chars=" + length + " paint=" + str2);
                }
                int i13 = (i5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, ((i13 >> 3) & 14) | ((i13 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier3);
                Function0 constructor2 = ComposeUiNode.Companion.getConstructor();
                int i14 = ((((i13 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    function2 = constructor2;
                    composerStartRestartGroup.createNode(function2);
                } else {
                    function2 = constructor2;
                    composerStartRestartGroup.useNode();
                }
                Composer composer3 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer3, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer3.getInserting() || !Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(iHashCode2))) {
                    composer3.updateRememberedValue(Integer.valueOf(iHashCode2));
                    composer3.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash2);
                }
                Updater.set-impl(composer3, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                int i15 = (i14 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                int i16 = ((i13 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1470636447, "C:StreamingMarkdownText.kt#6dln9g");
                if (list4 == null) {
                    composerStartRestartGroup.startReplaceGroup(1470651822);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "1272@63970L12,1273@64017L14,1274@64061L17,1270@63866L236");
                    TextKt.Text--4IGK_g(StringsKt.take(str, 4000), (Modifier) null, currentMdColors(composerStartRestartGroup, 0).m565getText0d7_KjU(), getBaseFontSize(composerStartRestartGroup, 0), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, getBaseLineHeight(composerStartRestartGroup, 0), 0, false, 0, 0, (Function1) null, (TextStyle) null, composerStartRestartGroup, 0, 0, 130034);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(1471067935);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*1277@64202L22,1277@64178L46");
                    List<MdBlock> list5 = list4;
                    int i17 = 0;
                    int i18 = 0;
                    for (Object obj3 : list5) {
                        int i19 = i18 + 1;
                        if (i18 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        List<MdBlock> list6 = list5;
                        final MdBlock mdBlock2 = (MdBlock) obj3;
                        WithSearchPath("b" + i18, ComposableLambdaKt.rememberComposableLambda(2003340463, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$MarkdownBlockBody$4$1$1
                            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) throws NoWhenBranchMatchedException {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                            public final void invoke(Composer $composer, int $changed) throws NoWhenBranchMatchedException {
                                ComposerKt.sourceInformation($composer, "C1277@64204L18:StreamingMarkdownText.kt#6dln9g");
                                if (($changed & 3) == 2 && $composer.getSkipping()) {
                                    $composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(2003340463, $changed, -1, "com.openminis.app.ui.chat.MarkdownBlockBody.<anonymous>.<anonymous>.<anonymous> (StreamingMarkdownText.kt:1277)");
                                }
                                StreamingMarkdownTextKt.RenderBlock(mdBlock2, $composer, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, 48);
                        i18 = i19;
                        list5 = list6;
                        i15 = i15;
                        i14 = i14;
                        i17 = i17;
                        list4 = list4;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    final Modifier modifier5 = modifier3;
                    scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj4, Object obj5) {
                            return StreamingMarkdownTextKt.MarkdownBlockBody$lambda$88(str, z, modifier5, i, i2, (Composer) obj4, ((Integer) obj5).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(779019440);
            ComposerKt.sourceInformation(composerStartRestartGroup, "1291@64977L230,1291@64956L251,1297@65216L278");
            if (str.length() > 8000) {
                Unit unit = Unit.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(779026324);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):StreamingMarkdownText.kt#9igjgp");
                boolean z4 = (i5 & 14) == 4;
                Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (z4 || objRememberedValue5 == Composer.Companion.getEmpty()) {
                    StreamingMarkdownTextKt$MarkdownBlockBody$6$1 streamingMarkdownTextKt$MarkdownBlockBody$6$1 = new StreamingMarkdownTextKt$MarkdownBlockBody$6$1(str, null);
                    composerStartRestartGroup.updateRememberedValue(streamingMarkdownTextKt$MarkdownBlockBody$6$1);
                    objRememberedValue5 = streamingMarkdownTextKt$MarkdownBlockBody$6$1;
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(unit, (Function2) objRememberedValue5, composerStartRestartGroup, 6);
                int i20 = (i5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, ((i20 >> 3) & 14) | ((i20 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier3);
                Function0 constructor3 = ComposeUiNode.Companion.getConstructor();
                int i21 = ((((i20 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    function1 = constructor3;
                    composerStartRestartGroup.createNode(function1);
                } else {
                    function1 = constructor3;
                    composerStartRestartGroup.useNode();
                }
                Composer composer4 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer4, measurePolicyColumnMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer4, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer4.getInserting() || !Intrinsics.areEqual(composer4.rememberedValue(), Integer.valueOf(iHashCode3))) {
                    composer4.updateRememberedValue(Integer.valueOf(iHashCode3));
                    composer4.apply(Integer.valueOf(iHashCode3), setCompositeKeyHash3);
                }
                Updater.set-impl(composer4, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                int i22 = (i21 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                int i23 = ((i20 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1472198196, "C1300@65364L12,1301@65407L14,1302@65447L17,1298@65258L226:StreamingMarkdownText.kt#6dln9g");
                TextKt.Text--4IGK_g(ToolTextTail.ELLIPSIS + StringsKt.takeLast(str, LIVE_FRAGMENT_TAIL_CHARS), (Modifier) null, currentMdColors(composerStartRestartGroup, 0).m565getText0d7_KjU(), getBaseFontSize(composerStartRestartGroup, 0), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, getBaseLineHeight(composerStartRestartGroup, 0), 0, false, 0, 0, (Function1) null, (TextStyle) null, composerStartRestartGroup, 0, 0, 130034);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup3 = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup3 != null) {
                    final Modifier modifier6 = modifier3;
                    scopeUpdateScopeEndRestartGroup3.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj4, Object obj5) {
                            return StreamingMarkdownTextKt.MarkdownBlockBody$lambda$91(str, z, modifier6, i, i2, (Composer) obj4, ((Integer) obj5).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(779069848);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            boolean z5 = (i5 & 14) == 4;
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (z5 || objRememberedValue6 == Composer.Companion.getEmpty()) {
                StreamingMarkdownTextKt$MarkdownBlockBody$displayContent$2$1 streamingMarkdownTextKt$MarkdownBlockBody$displayContent$2$1 = new StreamingMarkdownTextKt$MarkdownBlockBody$displayContent$2$1(str, null);
                composerStartRestartGroup.updateRememberedValue(streamingMarkdownTextKt$MarkdownBlockBody$displayContent$2$1);
                objRememberedValue6 = streamingMarkdownTextKt$MarkdownBlockBody$displayContent$2$1;
            }
            composerStartRestartGroup.endReplaceGroup();
            State stateProduceState = SnapshotStateKt.produceState(str, str, (Function2) objRememberedValue6, composerStartRestartGroup, (i5 & 14) | ((i5 << 3) & 112));
            MdColors mdColorsCurrentMdColors2 = currentMdColors(composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(779082981);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.Companion.getEmpty()) {
                objRememberedValue7 = SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(779087698);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.Companion.getEmpty()) {
                IncrementalParseState incrementalParseState = new IncrementalParseState();
                composerStartRestartGroup.updateRememberedValue(incrementalParseState);
                objRememberedValue8 = incrementalParseState;
            }
            IncrementalParseState incrementalParseState2 = (IncrementalParseState) objRememberedValue8;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(779098481);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            String str4 = "b";
            if (objRememberedValue9 == Composer.Companion.getEmpty()) {
                String[] strArr = {null};
                composerStartRestartGroup.updateRememberedValue(strArr);
                obj = strArr;
            } else {
                obj = objRememberedValue9;
            }
            String[] strArr2 = (String[]) obj;
            composerStartRestartGroup.endReplaceGroup();
            String strMarkdownBlockBody$lambda$93 = MarkdownBlockBody$lambda$93(stateProduceState);
            composerStartRestartGroup.startReplaceGroup(779104260);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            boolean zChanged2 = composerStartRestartGroup.changed(stateProduceState) | composerStartRestartGroup.changedInstance(incrementalParseState2) | composerStartRestartGroup.changed(mdColorsCurrentMdColors2) | composerStartRestartGroup.changedInstance(strArr2) | composerStartRestartGroup.changedInstance(pairArr2);
            Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue10 == Composer.Companion.getEmpty()) {
                StreamingMarkdownTextKt$MarkdownBlockBody$9$1 streamingMarkdownTextKt$MarkdownBlockBody$9$1 = new StreamingMarkdownTextKt$MarkdownBlockBody$9$1(pairArr2, incrementalParseState2, stateProduceState, mdColorsCurrentMdColors2, strArr2, mutableState2, null);
                composerStartRestartGroup.updateRememberedValue(streamingMarkdownTextKt$MarkdownBlockBody$9$1);
                objRememberedValue10 = streamingMarkdownTextKt$MarkdownBlockBody$9$1;
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(strMarkdownBlockBody$lambda$93, (Function2) objRememberedValue10, composerStartRestartGroup, 0);
            int i24 = (i5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, ((i24 >> 3) & 14) | ((i24 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier3);
            Function0 constructor4 = ComposeUiNode.Companion.getConstructor();
            int i25 = ((((i24 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                function0 = constructor4;
                composerStartRestartGroup.createNode(function0);
            } else {
                function0 = constructor4;
                composerStartRestartGroup.useNode();
            }
            Composer composer5 = Updater.constructor-impl(composerStartRestartGroup);
            Updater.set-impl(composer5, measurePolicyColumnMeasurePolicy4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer5, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer5.getInserting() || !Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(iHashCode4))) {
                composer5.updateRememberedValue(Integer.valueOf(iHashCode4));
                composer5.apply(Integer.valueOf(iHashCode4), setCompositeKeyHash4);
            }
            Updater.set-impl(composer5, modifierMaterializeModifier4, ComposeUiNode.Companion.getSetModifier());
            int i26 = (i25 >> 6) & 14;
            int i27 = 0;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
            int i28 = ((i24 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1479382260, "C:StreamingMarkdownText.kt#6dln9g");
            int size = MarkdownBlockBody$lambda$95(mutableState2).size() - 1;
            composerStartRestartGroup.startReplaceGroup(-1337749918);
            ComposerKt.sourceInformation(composerStartRestartGroup, "*1421@72849L22,1417@72648L223");
            List<MdBlock> listMarkdownBlockBody$lambda$95 = MarkdownBlockBody$lambda$95(mutableState2);
            int i29 = 0;
            for (Object obj4 : listMarkdownBlockBody$lambda$95) {
                int i30 = i29 + 1;
                if (i29 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                List<MdBlock> list7 = listMarkdownBlockBody$lambda$95;
                final MdBlock mdBlock3 = (MdBlock) obj4;
                int i31 = i26;
                int i32 = i29;
                boolean z6 = i32 == size;
                int i33 = i27;
                String str5 = str4;
                CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{StreamingFadeKt.getLocalAppendOnlyFade().provides(Boolean.valueOf(z6)), StreamingFadeKt.getLocalLiveIncremental().provides(Boolean.valueOf(z6)), LocalChatSearchPath.provides(str5 + i32)}, ComposableLambdaKt.rememberComposableLambda(802268013, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$MarkdownBlockBody$10$1$1
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) throws NoWhenBranchMatchedException {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final void invoke(Composer $composer, int $changed) throws NoWhenBranchMatchedException {
                        ComposerKt.sourceInformation($composer, "C1421@72851L18:StreamingMarkdownText.kt#6dln9g");
                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(802268013, $changed, -1, "com.openminis.app.ui.chat.MarkdownBlockBody.<anonymous>.<anonymous>.<anonymous> (StreamingMarkdownText.kt:1421)");
                        }
                        StreamingMarkdownTextKt.RenderBlock(mdBlock3, $composer, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                str4 = str5;
                i29 = i30;
                listMarkdownBlockBody$lambda$95 = list7;
                i26 = i31;
                size = size;
                modifierMaterializeModifier4 = modifierMaterializeModifier4;
                mutableState2 = mutableState2;
                i27 = i33;
            }
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup4 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup4 != null) {
            final Modifier modifier7 = modifier3;
            scopeUpdateScopeEndRestartGroup4.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj5, Object obj6) {
                    return StreamingMarkdownTextKt.MarkdownBlockBody$lambda$102(str, z, modifier7, i, i2, (Composer) obj5, ((Integer) obj6).intValue());
                }
            });
        }
    }

    private static final List<MdBlock> MarkdownBlockBody$lambda$82(MutableState<List<MdBlock>> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (List) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String MarkdownBlockBody$lambda$93(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    private static final List<MdBlock> MarkdownBlockBody$lambda$95(MutableState<List<MdBlock>> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (List) $this$getValue$iv.getValue();
    }

    public static final Function2<List<String>, Continuation<? super Unit>, Object> rememberMarkdownPrewarmer(Composer $composer, int $changed) {
        $composer.startReplaceGroup(723276464);
        ComposerKt.sourceInformation($composer, "C(rememberMarkdownPrewarmer)1469@75016L17,1470@75045L433:StreamingMarkdownText.kt#6dln9g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(723276464, $changed, -1, "com.openminis.app.ui.chat.rememberMarkdownPrewarmer (StreamingMarkdownText.kt:1468)");
        }
        MdColors mdColors = currentMdColors($composer, 0);
        $composer.startReplaceGroup(538212920);
        ComposerKt.sourceInformation($composer, "CC(remember):StreamingMarkdownText.kt#9igjgp");
        boolean invalid$iv = $composer.changed(mdColors);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Function2 fn = new StreamingMarkdownTextKt$rememberMarkdownPrewarmer$1$fn$1(mdColors, null);
            $composer.updateRememberedValue(fn);
            it$iv = fn;
        }
        Function2<List<String>, Continuation<? super Unit>, Object> function2 = (Function2) it$iv;
        $composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return function2;
    }

    public static final String fencedCodeContent(String fenceLine, List<String> list) {
        Intrinsics.checkNotNullParameter(fenceLine, "fenceLine");
        Intrinsics.checkNotNullParameter(list, "contentLines");
        final int indent = fenceLine.length() - StringsKt.trimStart(fenceLine, new char[]{' '}).length();
        return indent == 0 ? CollectionsKt.joinToString$default(list, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) : CollectionsKt.joinToString$default(list, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda28
            public final Object invoke(Object obj) {
                return StreamingMarkdownTextKt.fencedCodeContent$lambda$104(indent, (String) obj);
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence fencedCodeContent$lambda$104(int $indent, String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        int n = 0;
        while (n < $indent && n < line.length() && line.charAt(n) == ' ') {
            n++;
        }
        String strSubstring = line.substring(n);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.StreamingMarkdownTextKt$parseMarkdownBlocksBlocking$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StreamingMarkdownText.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/openminis/app/ui/chat/MdBlock;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.StreamingMarkdownTextKt$parseMarkdownBlocksBlocking$1", f = "StreamingMarkdownText.kt", i = {}, l = {1523}, m = "invokeSuspend", n = {}, s = {})
    static final class C01511 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends MdBlock>>, Object> {
        final /* synthetic */ String $content;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01511(String str, Continuation<? super C01511> continuation) {
            super(2, continuation);
            this.$content = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C01511(this.$content, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends MdBlock>> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object markdownBlocks = StreamingMarkdownTextKt.parseMarkdownBlocks(this.$content, (Continuation) this);
                    return markdownBlocks == coroutine_suspended ? coroutine_suspended : markdownBlocks;
                case SendReturnMode.PREF_SEND /* 1 */:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<MdBlock> parseMarkdownBlocksBlocking(String content) {
        return (List) BuildersKt.runBlocking$default((CoroutineContext) null, new C01511(content, null), 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String LocalChatSearchPath$lambda$105() {
        return null;
    }

    public static final ProvidableCompositionLocal<String> getLocalChatSearchPath() {
        return LocalChatSearchPath;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WithSearchPath(final String path, final Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-948880131);
        ComposerKt.sourceInformation($composer2, "C(WithSearchPath)P(1)1536@77714L78:StreamingMarkdownText.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(path) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 32 : 16;
        }
        if (($dirty & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-948880131, $dirty, -1, "com.openminis.app.ui.chat.WithSearchPath (StreamingMarkdownText.kt:1536)");
            }
            CompositionLocalKt.CompositionLocalProvider(LocalChatSearchPath.provides(path), function2, $composer2, ProvidedValue.$stable | ($dirty & 112));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda46
                public final Object invoke(Object obj, Object obj2) {
                    return StreamingMarkdownTextKt.WithSearchPath$lambda$106(path, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final AnnotatedString parseInlineForTest(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return parseInline(text, chatSearchColors);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final List<ChatSearchPiece> chatSearchMarkdownPieces(String rawText) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(rawText, "rawText");
        List<MdBlock> listCachedBlocks = MarkdownParseCaches.INSTANCE.cachedBlocks(rawText);
        if (listCachedBlocks == null) {
            listCachedBlocks = parseMarkdownBlocksBlocking(rawText);
        }
        ArrayList out = new ArrayList();
        chatSearchMarkdownPieces$walk(out, listCachedBlocks, "");
        return out;
    }

    private static final String chatSearchMarkdownPieces$inline(String raw) {
        return ChatSearchMarkdown.INSTANCE.searchable(parseInline(raw, chatSearchColors));
    }

    private static final String chatSearchMarkdownPieces$table(MdBlock.Table t) {
        List $this$chatSearchMarkdownPieces_u24table_u24lambda_u24107 = CollectionsKt.createListBuilder();
        if (!t.getHeaders().isEmpty()) {
            $this$chatSearchMarkdownPieces_u24table_u24lambda_u24107.add(t.getHeaders());
        }
        $this$chatSearchMarkdownPieces_u24table_u24lambda_u24107.addAll(t.getRows());
        return CollectionsKt.joinToString$default(CollectionsKt.build($this$chatSearchMarkdownPieces_u24table_u24lambda_u24107), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda24
            public final Object invoke(Object obj) {
                return StreamingMarkdownTextKt.chatSearchMarkdownPieces$table$lambda$109((List) obj);
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence chatSearchMarkdownPieces$table$lambda$109(List row) {
        Intrinsics.checkNotNullParameter(row, "row");
        return CollectionsKt.joinToString$default(row, "\t", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda44
            public final Object invoke(Object obj) {
                return StreamingMarkdownTextKt.chatSearchMarkdownPieces$table$lambda$109$lambda$108((String) obj);
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence chatSearchMarkdownPieces$table$lambda$109$lambda$108(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return chatSearchMarkdownPieces$inline(it);
    }

    static /* synthetic */ void chatSearchMarkdownPieces$add$default(ArrayList arrayList, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        chatSearchMarkdownPieces$add(arrayList, str, str2, z);
    }

    private static final void chatSearchMarkdownPieces$add(ArrayList<ChatSearchPiece> arrayList, String path, String text, boolean whole) {
        if (text.length() > 0) {
            arrayList.add(new ChatSearchPiece(path, text, whole));
        }
    }

    private static final void chatSearchMarkdownPieces$item(ArrayList<ChatSearchPiece> arrayList, String path, String text, List<? extends MdBlock> list) {
        if (list.isEmpty()) {
            chatSearchMarkdownPieces$add$default(arrayList, path, chatSearchMarkdownPieces$inline(text), false, 8, null);
            return;
        }
        List<? extends MdBlock> $this$forEachIndexed$iv = list;
        int k = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv = k + 1;
            if (k < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            MdBlock child = (MdBlock) item$iv;
            if (!(child instanceof MdBlock.MathDisplay)) {
                if (child instanceof MdBlock.Table) {
                    chatSearchMarkdownPieces$add(arrayList, path + "/" + k, chatSearchMarkdownPieces$table((MdBlock.Table) child), true);
                } else {
                    chatSearchMarkdownPieces$add$default(arrayList, path + "/" + k, chatSearchMarkdownPieces$inline(child.getRaw()), false, 8, null);
                }
            }
            k = index$iv;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void chatSearchMarkdownPieces$walk(ArrayList<ChatSearchPiece> arrayList, List<? extends MdBlock> $this$forEachIndexed$iv, String prefix) throws NoWhenBranchMatchedException {
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv2 = index$iv + 1;
            if (index$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            MdBlock block = (MdBlock) item$iv;
            int i = index$iv;
            String p = prefix + "b" + i;
            if (block instanceof MdBlock.Paragraph) {
                chatSearchMarkdownPieces$add$default(arrayList, p, chatSearchMarkdownPieces$inline(block.getRaw()), false, 8, null);
            } else if (block instanceof MdBlock.Heading) {
                chatSearchMarkdownPieces$add$default(arrayList, p, chatSearchMarkdownPieces$inline(((MdBlock.Heading) block).getText()), false, 8, null);
            } else if (block instanceof MdBlock.CodeBlock) {
                chatSearchMarkdownPieces$add(arrayList, p, ((MdBlock.CodeBlock) block).getCode(), true);
            } else if (block instanceof MdBlock.BlockQuote) {
                chatSearchMarkdownPieces$walk(arrayList, ((MdBlock.BlockQuote) block).getInnerBlocks(), p + "/q/");
            } else {
                String str = "/";
                if (!(block instanceof MdBlock.UnorderedList)) {
                    if (!(block instanceof MdBlock.OrderedList)) {
                        if (!(block instanceof MdBlock.TaskList)) {
                            if (block instanceof MdBlock.Table) {
                                chatSearchMarkdownPieces$add(arrayList, p, chatSearchMarkdownPieces$table((MdBlock.Table) block), true);
                            } else if (!(block instanceof MdBlock.HorizontalRule) && !(block instanceof MdBlock.Image) && !(block instanceof MdBlock.Video) && !(block instanceof MdBlock.Audio) && !(block instanceof MdBlock.MathDisplay)) {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            Iterable $this$forEachIndexed$iv2 = ((MdBlock.TaskList) block).getItems();
                            int $i$f$forEachIndexed = 0;
                            int j = 0;
                            for (Object item$iv2 : $this$forEachIndexed$iv2) {
                                int index$iv3 = j + 1;
                                if (j < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                TaskItem it = (TaskItem) item$iv2;
                                chatSearchMarkdownPieces$item(arrayList, p + str + j, it.getText(), it.getChildren());
                                j = index$iv3;
                                $this$forEachIndexed$iv2 = $this$forEachIndexed$iv2;
                                $i$f$forEachIndexed = $i$f$forEachIndexed;
                                str = str;
                            }
                        }
                    } else {
                        Iterable $this$forEachIndexed$iv3 = ((MdBlock.OrderedList) block).getItems();
                        int $i$f$forEachIndexed2 = 0;
                        int index$iv4 = 0;
                        for (Object item$iv3 : $this$forEachIndexed$iv3) {
                            int index$iv5 = index$iv4 + 1;
                            if (index$iv4 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            ListItem it2 = (ListItem) item$iv3;
                            chatSearchMarkdownPieces$item(arrayList, p + "/" + index$iv4, it2.getText(), it2.getChildren());
                            index$iv4 = index$iv5;
                            $this$forEachIndexed$iv3 = $this$forEachIndexed$iv3;
                            $i$f$forEachIndexed2 = $i$f$forEachIndexed2;
                        }
                    }
                } else {
                    Iterable $this$forEachIndexed$iv4 = ((MdBlock.UnorderedList) block).getItems();
                    int $i$f$forEachIndexed3 = 0;
                    int index$iv6 = 0;
                    for (Object item$iv4 : $this$forEachIndexed$iv4) {
                        int index$iv7 = index$iv6 + 1;
                        if (index$iv6 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        ListItem it3 = (ListItem) item$iv4;
                        chatSearchMarkdownPieces$item(arrayList, p + "/" + index$iv6, it3.getText(), it3.getChildren());
                        index$iv6 = index$iv7;
                        $this$forEachIndexed$iv4 = $this$forEachIndexed$iv4;
                        $i$f$forEachIndexed3 = $i$f$forEachIndexed3;
                    }
                }
            }
            index$iv = index$iv2;
        }
    }

    private static final MdBlock mediaBlockFrom(String raw, String alt, String url) {
        Object obj;
        String lastSeg = StringsKt.substringAfterLast$default(url, '/', (String) null, 2, (Object) null);
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(URLDecoder.decode(lastSeg, "UTF-8"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = lastSeg;
        }
        String decoded = (String) obj;
        Intrinsics.checkNotNull(decoded);
        String ext = StringsKt.substringAfterLast(decoded, '.', "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(ext, "toLowerCase(...)");
        if (nativeVideoExts.contains(ext)) {
            return new MdBlock.Video(raw, alt, url);
        }
        return nativeAudioExts.contains(ext) ? new MdBlock.Audio(raw, alt, url) : new MdBlock.Image(raw, alt, url);
    }

    private static final boolean isBlockquoteLine(String trimmed) {
        if (!StringsKt.startsWith$default(trimmed, ">", false, 2, (Object) null)) {
            return false;
        }
        if (trimmed.length() == 1) {
            return true;
        }
        char next = trimmed.charAt(1);
        return next == ' ' || next == '\t';
    }

    private static final List<MdBlock> splitParagraphOnInlineMedia(String text) {
        Object obj;
        Object obj2;
        boolean hasMediaExt = false;
        int i = 2;
        String str = null;
        List<MatchResult> matches = SequencesKt.toList(Regex.findAll$default(inlineMediaRegex, text, 0, 2, (Object) null));
        if (matches.isEmpty()) {
            return CollectionsKt.listOf(new MdBlock.Paragraph(text));
        }
        List $this$any$iv = matches;
        char c = '.';
        char c2 = '/';
        if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    String lastSeg = StringsKt.substringAfterLast$default((String) ((MatchResult) element$iv).getGroupValues().get(2), '/', str, 2, str);
                    try {
                        Result.Companion companion = Result.Companion;
                        obj = Result.constructor-impl(URLDecoder.decode(lastSeg, "UTF-8"));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    if (Result.isFailure-impl(obj)) {
                        obj = lastSeg;
                    }
                    String decoded = (String) obj;
                    Intrinsics.checkNotNull(decoded);
                    String ext = StringsKt.substringAfterLast(decoded, c, "").toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(ext, "toLowerCase(...)");
                    if (nativeVideoExts.contains(ext) || nativeAudioExts.contains(ext)) {
                        hasMediaExt = true;
                        break;
                    }
                    str = null;
                    c = '.';
                } else {
                    hasMediaExt = false;
                    break;
                }
            }
        }
        if (!hasMediaExt) {
            return CollectionsKt.listOf(new MdBlock.Paragraph(text));
        }
        List result = new ArrayList();
        int cursor = 0;
        for (MatchResult m : matches) {
            String url = (String) m.getGroupValues().get(i);
            matches = matches;
            String lastSeg2 = StringsKt.substringAfterLast$default(url, c2, (String) null, i, (Object) null);
            try {
                Result.Companion companion3 = Result.Companion;
                obj2 = Result.constructor-impl(URLDecoder.decode(lastSeg2, "UTF-8"));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = lastSeg2;
            }
            String decoded2 = (String) obj2;
            Intrinsics.checkNotNull(decoded2);
            String ext2 = StringsKt.substringAfterLast(decoded2, '.', "").toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(ext2, "toLowerCase(...)");
            boolean isMedia = nativeVideoExts.contains(ext2) || nativeAudioExts.contains(ext2);
            if (isMedia) {
                String strSubstring = text.substring(cursor, m.getRange().getFirst());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String preceding = StringsKt.trim(strSubstring, new char[]{'\n', ' ', '\t'});
                if (!StringsKt.isBlank(preceding)) {
                    result.add(new MdBlock.Paragraph(preceding));
                }
                String alt = (String) m.getGroupValues().get(1);
                result.add(mediaBlockFrom(m.getValue(), alt, url));
                cursor = m.getRange().getLast() + 1;
                i = 2;
                c2 = '/';
            } else {
                i = 2;
                c2 = '/';
            }
        }
        String strSubstring2 = text.substring(cursor);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        String tail = StringsKt.trim(strSubstring2, new char[]{'\n', ' ', '\t'});
        if (!StringsKt.isBlank(tail)) {
            result.add(new MdBlock.Paragraph(tail));
        }
        return result;
    }

    private static final boolean looksLikeWideMath(String latex) {
        return latex.length() > 30 || StringsKt.contains$default(latex, "\\begin{", false, 2, (Object) null) || StringsKt.contains$default(latex, "\\\\", false, 2, (Object) null) || StringsKt.contains$default(latex, "\\frac", false, 2, (Object) null) || StringsKt.contains$default(latex, "\\sum", false, 2, (Object) null) || StringsKt.contains$default(latex, "\\int", false, 2, (Object) null) || StringsKt.contains$default(latex, "\\prod", false, 2, (Object) null) || StringsKt.contains$default(latex, "\\sqrt", false, 2, (Object) null) || StringsKt.contains$default(latex, "\\mathbf{", false, 2, (Object) null) || StringsKt.contains$default(latex, "\\mathbb{", false, 2, (Object) null) || StringsKt.contains$default(latex, "\\mathcal{", false, 2, (Object) null) || StringsKt.contains$default(latex, "\\overline", false, 2, (Object) null) || StringsKt.contains$default(latex, "\\underline", false, 2, (Object) null) || StringsKt.contains$default(latex, "\\binom", false, 2, (Object) null);
    }

    private static final List<MdBlock> splitParagraphOnWideMath(String text) {
        int end;
        int end2;
        if (!StringsKt.contains$default(text, '\\', false, 2, (Object) null) && !StringsKt.contains$default(text, '$', false, 2, (Object) null)) {
            return CollectionsKt.listOf(new MdBlock.Paragraph(text));
        }
        List<Span> spans = new ArrayList();
        int i = 0;
        while (i < text.length()) {
            char c = text.charAt(i);
            if (c != '\\' || i + 1 >= text.length() || text.charAt(i + 1) == '(' || text.charAt(i + 1) == '[') {
                if (c == '\\' && i + 1 < text.length() && text.charAt(i + 1) == '(' && (end2 = StringsKt.indexOf$default(text, "\\)", i + 2, false, 4, (Object) null)) != -1) {
                    String latex = text.substring(i + 2, end2);
                    Intrinsics.checkNotNullExpressionValue(latex, "substring(...)");
                    if (looksLikeMath(latex) && looksLikeWideMath(latex)) {
                        spans.add(new Span(i, end2 + 2, latex));
                    }
                    i = end2 + 2;
                } else if (c != '$' || i + 1 >= text.length() || text.charAt(i + 1) == '$' || text.charAt(i + 1) == ' ' || (end = findInlineMathClose(text, i + 1)) == -1) {
                    i++;
                } else {
                    String latex2 = text.substring(i + 1, end);
                    Intrinsics.checkNotNullExpressionValue(latex2, "substring(...)");
                    if (looksLikeMath(latex2) && looksLikeWideMath(latex2)) {
                        spans.add(new Span(i, end + 1, latex2));
                    }
                    i = end + 1;
                }
            } else {
                i += 2;
            }
        }
        if (spans.isEmpty()) {
            return CollectionsKt.listOf(new MdBlock.Paragraph(text));
        }
        List result = new ArrayList();
        int cursor = 0;
        for (Span s : spans) {
            String strSubstring = text.substring(cursor, s.getStart());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String before = StringsKt.trim(strSubstring, new char[]{'\n', ' ', '\t'});
            if (!StringsKt.isBlank(before)) {
                result.add(new MdBlock.Paragraph(before));
            }
            String strSubstring2 = text.substring(s.getStart(), s.getEnd());
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            result.add(new MdBlock.MathDisplay(strSubstring2, s.getLatex()));
            cursor = s.getEnd();
        }
        String strSubstring3 = text.substring(cursor);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        String tail = StringsKt.trim(strSubstring3, new char[]{'\n', ' ', '\t'});
        if (!StringsKt.isBlank(tail)) {
            result.add(new MdBlock.Paragraph(tail));
        }
        return result;
    }

    /* JADX INFO: compiled from: StreamingMarkdownText.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J,\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"com/openminis/app/ui/chat/StreamingMarkdownTextKt$splitParagraphOnWideMath$Span", "", "start", "", "end", "latex", "", "<init>", "(IILjava/lang/String;)V", "getStart", "()I", "getEnd", "getLatex", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "(IILjava/lang/String;)Lcom/openminis/app/ui/chat/StreamingMarkdownTextKt$splitParagraphOnWideMath$Span;", "equals", "", UserAskNotificationPlan.ACTION_OTHER, "hashCode", "toString", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public static final /* data */ class Span {
        private final int end;
        private final String latex;
        private final int start;

        public static /* synthetic */ Span copy$default(Span span, int i, int i2, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = span.start;
            }
            if ((i3 & 2) != 0) {
                i2 = span.end;
            }
            if ((i3 & 4) != 0) {
                str = span.latex;
            }
            return span.copy(i, i2, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getStart() {
            return this.start;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getEnd() {
            return this.end;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getLatex() {
            return this.latex;
        }

        public final Span copy(int start, int end, String latex) {
            Intrinsics.checkNotNullParameter(latex, "latex");
            return new Span(start, end, latex);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Span)) {
                return false;
            }
            Span span = (Span) other;
            return this.start == span.start && this.end == span.end && Intrinsics.areEqual(this.latex, span.latex);
        }

        public int hashCode() {
            return (((Integer.hashCode(this.start) * 31) + Integer.hashCode(this.end)) * 31) + this.latex.hashCode();
        }

        public String toString() {
            return "Span(start=" + this.start + ", end=" + this.end + ", latex=" + this.latex + ")";
        }

        public Span(int start, int end, String latex) {
            Intrinsics.checkNotNullParameter(latex, "latex");
            this.start = start;
            this.end = end;
            this.latex = latex;
        }

        public final int getEnd() {
            return this.end;
        }

        public final String getLatex() {
            return this.latex;
        }

        public final int getStart() {
            return this.start;
        }
    }

    private static final ListItem withWideMathSplit(ListItem $this$withWideMathSplit) {
        List<MdBlock> listSplitListItemBody = splitListItemBody($this$withWideMathSplit.getText());
        List<MdBlock> $this$any$iv = listSplitListItemBody;
        boolean z = false;
        if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                MdBlock it = (MdBlock) element$iv;
                if ((it instanceof MdBlock.MathDisplay) || (it instanceof MdBlock.Table)) {
                    z = true;
                    break;
                }
            }
        }
        return z ? ListItem.copy$default($this$withWideMathSplit, null, listSplitListItemBody, 1, null) : $this$withWideMathSplit;
    }

    private static final List<MdBlock> splitListItemBody(String text) {
        if (!StringsKt.contains$default(text, '|', false, 2, (Object) null)) {
            return splitParagraphOnWideMath(text);
        }
        List lines = StringsKt.lines(text);
        List out = new ArrayList();
        List prose = new ArrayList();
        int i = 0;
        while (i < lines.size()) {
            String line = (String) lines.get(i);
            if (StringsKt.contains$default(line, '|', false, 2, (Object) null) && i + 1 < lines.size()) {
                if (tableSeparatorRegex.matches(StringsKt.trim((String) lines.get(i + 1)).toString())) {
                    splitListItemBody$flushProse(prose, out);
                    List tableLines = new ArrayList();
                    while (i < lines.size()) {
                        if (!StringsKt.contains$default((CharSequence) lines.get(i), '|', false, 2, (Object) null)) {
                            if (!tableSeparatorRegex.matches(StringsKt.trim((String) lines.get(i)).toString())) {
                                break;
                            }
                        }
                        tableLines.add(lines.get(i));
                        i++;
                    }
                    ParsedTable parsed = parseTable(tableLines);
                    out.add(new MdBlock.Table(CollectionsKt.joinToString$default(tableLines, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), parsed.getHeaders(), parsed.getRows(), parsed.getAlignments()));
                }
            }
            prose.add(line);
            i++;
        }
        splitListItemBody$flushProse(prose, out);
        return out;
    }

    private static final void splitListItemBody$flushProse(List<String> list, List<MdBlock> list2) {
        String joined = CollectionsKt.joinToString$default(list, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        if (!StringsKt.isBlank(joined)) {
            list2.addAll(splitParagraphOnWideMath(joined));
        }
        list.clear();
    }

    private static final TaskItem withWideMathSplit(TaskItem $this$withWideMathSplit) {
        List<MdBlock> listSplitParagraphOnWideMath = splitParagraphOnWideMath($this$withWideMathSplit.getText());
        List<MdBlock> $this$any$iv = listSplitParagraphOnWideMath;
        boolean z = false;
        if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                MdBlock it = (MdBlock) element$iv;
                if (it instanceof MdBlock.MathDisplay) {
                    z = true;
                    break;
                }
            }
        }
        return z ? TaskItem.copy$default($this$withWideMathSplit, false, null, listSplitParagraphOnWideMath, 3, null) : $this$withWideMathSplit;
    }

    private static final Integer findDisplayMathClose(List<String> list, int from) {
        int j = from;
        StringBuilder body = new StringBuilder();
        while (j < list.size()) {
            String l = list.get(j);
            String t = StringsKt.trimStart(l).toString();
            boolean z = false;
            if (StringsKt.startsWith$default(t, "```", false, 2, (Object) null) || StringsKt.startsWith$default(t, "~~~", false, 2, (Object) null) || StringsKt.isBlank(t)) {
                return null;
            }
            int close = StringsKt.indexOf$default(l, "$$", 0, false, 6, (Object) null);
            if (close >= 0) {
                String strSubstring = l.substring(0, close);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                body.append(strSubstring);
                CharSequence text = body.toString();
                Intrinsics.checkNotNullExpressionValue(text, "toString(...)");
                if (!Intrinsics.areEqual(t, "$$") && !StringsKt.isBlank(text)) {
                    CharSequence $this$any$iv = text;
                    for (int i = 0; i < $this$any$iv.length(); i++) {
                        char element$iv = $this$any$iv.charAt(i);
                        char it = (element$iv == '\\' || element$iv == '^' || element$iv == '_' || element$iv == '{' || element$iv == '}') ? (char) 1 : (char) 0;
                        if (it != 0) {
                            z = true;
                            break;
                        }
                    }
                    if (z) {
                        return Integer.valueOf(j);
                    }
                    return null;
                }
                return Integer.valueOf(j);
            }
            body.append(l).append('\n');
            j++;
        }
        return null;
    }

    private static final int prefixFingerprint(String content, int end) {
        if (end <= 0) {
            return 0;
        }
        int from = RangesKt.coerceAtLeast(end - 512, 0);
        int h = end;
        for (int i = from; i < end; i++) {
            h = (h * 31) + content.charAt(i);
        }
        return h;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.StreamingMarkdownTextKt$debugParseBlockRaws$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StreamingMarkdownText.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.StreamingMarkdownTextKt$debugParseBlockRaws$1", f = "StreamingMarkdownText.kt", i = {}, l = {2046}, m = "invokeSuspend", n = {}, s = {})
    static final class C01471 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object> {
        final /* synthetic */ String $content;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01471(String str, Continuation<? super C01471> continuation) {
            super(2, continuation);
            this.$content = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C01471(this.$content, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<String>> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object markdownBlocks = StreamingMarkdownTextKt.parseMarkdownBlocks(this.$content, (Continuation) this);
                    if (markdownBlocks == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = markdownBlocks;
                    break;
                    break;
                case SendReturnMode.PREF_SEND /* 1 */:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Iterable $this$map$iv = (Iterable) $result;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                MdBlock it = (MdBlock) item$iv$iv;
                destination$iv$iv.add(it.getRaw());
            }
            return (List) destination$iv$iv;
        }
    }

    public static final List<String> debugParseBlockRaws(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        return (List) BuildersKt.runBlocking$default((CoroutineContext) null, new C01471(content, null), 1, (Object) null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.StreamingMarkdownTextKt$debugParseBlockShapes$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StreamingMarkdownText.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.StreamingMarkdownTextKt$debugParseBlockShapes$1", f = "StreamingMarkdownText.kt", i = {}, l = {2054}, m = "invokeSuspend", n = {}, s = {})
    static final class C01481 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object> {
        final /* synthetic */ String $content;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01481(String str, Continuation<? super C01481> continuation) {
            super(2, continuation);
            this.$content = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C01481(this.$content, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<String>> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object $result;
            List children;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    Object markdownBlocks = StreamingMarkdownTextKt.parseMarkdownBlocks(this.$content, (Continuation) this);
                    if (markdownBlocks == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = markdownBlocks;
                    break;
                    break;
                case SendReturnMode.PREF_SEND /* 1 */:
                    $result = obj;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Iterable $this$map$iv = (Iterable) $result;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                MdBlock b = (MdBlock) item$iv$iv;
                if (!(b instanceof MdBlock.UnorderedList)) {
                    if (!(b instanceof MdBlock.OrderedList)) {
                        children = CollectionsKt.emptyList();
                    } else {
                        Iterable $this$flatMapTo$iv$iv = ((MdBlock.OrderedList) b).getItems();
                        Collection destination$iv$iv2 = new ArrayList();
                        for (Object element$iv$iv : $this$flatMapTo$iv$iv) {
                            ListItem it = (ListItem) element$iv$iv;
                            Iterable list$iv$iv = it.getChildren();
                            CollectionsKt.addAll(destination$iv$iv2, list$iv$iv);
                        }
                        children = (List) destination$iv$iv2;
                    }
                } else {
                    Iterable $this$flatMapTo$iv$iv2 = ((MdBlock.UnorderedList) b).getItems();
                    Collection destination$iv$iv3 = new ArrayList();
                    for (Object element$iv$iv2 : $this$flatMapTo$iv$iv2) {
                        ListItem it2 = (ListItem) element$iv$iv2;
                        Iterable list$iv$iv2 = it2.getChildren();
                        CollectionsKt.addAll(destination$iv$iv3, list$iv$iv2);
                    }
                    children = (List) destination$iv$iv3;
                }
                String simpleName = Reflection.getOrCreateKotlinClass(b.getClass()).getSimpleName();
                if (simpleName == null) {
                    simpleName = "";
                }
                String name = simpleName;
                if (!children.isEmpty()) {
                    name = name + "[" + CollectionsKt.joinToString$default(children, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$debugParseBlockShapes$1$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj2) {
                            return StreamingMarkdownTextKt.C01481.invokeSuspend$lambda$3$lambda$2((MdBlock) obj2);
                        }
                    }, 30, (Object) null) + "]";
                }
                destination$iv$iv.add(name);
            }
            return (List) destination$iv$iv;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence invokeSuspend$lambda$3$lambda$2(MdBlock it) {
            String simpleName = Reflection.getOrCreateKotlinClass(it.getClass()).getSimpleName();
            if (simpleName == null) {
                simpleName = "";
            }
            return simpleName;
        }
    }

    public static final List<String> debugParseBlockShapes(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        return (List) BuildersKt.runBlocking$default((CoroutineContext) null, new C01481(content, null), 1, (Object) null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.StreamingMarkdownTextKt$debugParseIncrementalRaws$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StreamingMarkdownText.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.StreamingMarkdownTextKt$debugParseIncrementalRaws$1", f = "StreamingMarkdownText.kt", i = {0}, l = {2070}, m = "invokeSuspend", n = {"state"}, s = {"L$0"})
    static final class C01491 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object> {
        final /* synthetic */ List<String> $chunks;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01491(List<String> list, Continuation<? super C01491> continuation) {
            super(2, continuation);
            this.$chunks = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C01491(this.$chunks, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<String>> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x003f  */
        /* JADX WARN: Code duplicated, block: B:12:0x0056 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:13:0x0057  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0057 -> B:14:0x005d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                switch(r1) {
                    case 0: goto L22;
                    case 1: goto L11;
                    default: goto L9;
                }
            L9:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L11:
                java.lang.Object r1 = r9.L$1
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r2 = r9.L$0
                com.openminis.app.ui.chat.IncrementalParseState r2 = (com.openminis.app.ui.chat.IncrementalParseState) r2
                kotlin.ResultKt.throwOnFailure(r10)
                r4 = r9
                r3 = r2
                r2 = r1
                r1 = r0
                r0 = r10
                goto L5d
            L22:
                kotlin.ResultKt.throwOnFailure(r10)
                com.openminis.app.ui.chat.IncrementalParseState r1 = new com.openminis.app.ui.chat.IncrementalParseState
                r1.<init>()
                java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
                java.util.List<java.lang.String> r3 = r9.$chunks
                java.util.Iterator r3 = r3.iterator()
                r4 = r9
                r8 = r2
                r2 = r1
                r1 = r3
                r3 = r8
            L39:
                boolean r5 = r1.hasNext()
                if (r5 == 0) goto L66
                java.lang.Object r5 = r1.next()
                r3 = r5
                java.lang.String r3 = (java.lang.String) r3
                r5 = r4
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                r4.L$0 = r2
                r4.L$1 = r1
                r6 = 1
                r4.label = r6
                java.lang.Object r3 = com.openminis.app.ui.chat.StreamingMarkdownTextKt.access$parseMarkdownIncremental(r3, r2, r5)
                if (r3 != r0) goto L57
                return r0
            L57:
                r8 = r0
                r0 = r10
                r10 = r3
                r3 = r2
                r2 = r1
                r1 = r8
            L5d:
                java.util.List r10 = (java.util.List) r10
                r8 = r3
                r3 = r10
                r10 = r0
                r0 = r1
                r1 = r2
                r2 = r8
                goto L39
            L66:
                r0 = r3
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                r1 = 0
                java.util.ArrayList r2 = new java.util.ArrayList
                r3 = 10
                int r3 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r0, r3)
                r2.<init>(r3)
                java.util.Collection r2 = (java.util.Collection) r2
                r3 = 0
                java.util.Iterator r5 = r0.iterator()
            L7c:
                boolean r0 = r5.hasNext()
                if (r0 == 0) goto L92
                java.lang.Object r0 = r5.next()
                r6 = r0
                com.openminis.app.ui.chat.MdBlock r6 = (com.openminis.app.ui.chat.MdBlock) r6
                r7 = 0
                java.lang.String r6 = r6.getRaw()
                r2.add(r6)
                goto L7c
            L92:
                r0 = r2
                java.util.List r0 = (java.util.List) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.StreamingMarkdownTextKt.C01491.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final List<String> debugParseIncrementalRaws(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "chunks");
        return (List) BuildersKt.runBlocking$default((CoroutineContext) null, new C01491(list, null), 1, (Object) null);
    }

    public static final int stableParsePrefixEnd(String content, int searchFrom) {
        Intrinsics.checkNotNullParameter(content, "content");
        int idx = StringsKt.lastIndexOf$default(content, "\n\n", 0, false, 6, (Object) null);
        while (idx >= searchFrom) {
            int candidate = idx + 2;
            if (!isSealedBoundary(content, candidate)) {
                if (idx == 0) {
                    break;
                }
                idx = StringsKt.lastIndexOf$default(content, "\n\n", idx - 1, false, 4, (Object) null);
            } else {
                return candidate;
            }
        }
        return searchFrom;
    }

    public static final boolean isSealedBoundary(String content, int end) {
        int nl;
        int lineEnd;
        int p;
        int p2;
        Intrinsics.checkNotNullParameter(content, "content");
        int fences = 0;
        int maths = 0;
        boolean bracketMathOpen = false;
        int lastNonBlankStart = -1;
        int lastNonBlankEnd = -1;
        int lineStart = 0;
        while (lineStart < end) {
            int lineEnd2 = StringsKt.indexOf$default(content, '\n', lineStart, false, 4, (Object) null);
            if (lineEnd2 < 0 || lineEnd2 > end) {
                lineEnd2 = end;
            }
            int lineEnd3 = lineEnd2;
            int p3 = lineStart;
            while (p3 < lineEnd3 && (content.charAt(p3) == ' ' || content.charAt(p3) == '\t')) {
                p3++;
            }
            if (bracketMathOpen) {
                int p4 = p3;
                lineEnd = lineEnd3;
                int it = StringsKt.indexOf$default(content, "\\]", lineStart, false, 4, (Object) null);
                if (((lineStart > it || it >= lineEnd) ? 0 : 1) == 0) {
                    p = p4;
                } else {
                    bracketMathOpen = false;
                    p = p4;
                }
            } else {
                int p5 = p3;
                lineEnd = lineEnd3;
                if (!StringsKt.startsWith$default(content, "\\[", p5, false, 4, (Object) null)) {
                    p = p5;
                } else {
                    p = p5;
                    int it2 = StringsKt.indexOf$default(content, "\\]", p + 2, false, 4, (Object) null);
                    bracketMathOpen = !(it2 >= 0 && it2 < lineEnd);
                }
            }
            int p6 = p;
            if (StringsKt.startsWith$default(content, "```", p, false, 4, (Object) null)) {
                fences++;
                p2 = p6;
            } else if (!StringsKt.startsWith$default(content, "$$", p6, false, 4, (Object) null)) {
                p2 = p6;
            } else {
                p2 = p6;
                int it3 = StringsKt.indexOf$default(content, "$$", p2 + 2, false, 4, (Object) null);
                maths += ((it3 < 0 || it3 >= lineEnd) ? 0 : 1) ^ 1;
            }
            if (p2 < lineEnd) {
                String strSubstring = content.substring(p2, lineEnd);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                if (!StringsKt.isBlank(strSubstring)) {
                    int lastNonBlankStart2 = lineStart;
                    lastNonBlankStart = lastNonBlankStart2;
                    lastNonBlankEnd = lineEnd;
                }
            }
            lineStart = lineEnd + 1;
        }
        if (fences % 2 != 0 || maths % 2 != 0 || bracketMathOpen) {
            return false;
        }
        if (lastNonBlankStart < 0) {
            return true;
        }
        String prev = content.substring(lastNonBlankStart, lastNonBlankEnd);
        Intrinsics.checkNotNullExpressionValue(prev, "substring(...)");
        if (!isListContinuationLine(prev)) {
            return true;
        }
        int q = end;
        while (q < content.length() && (nl = StringsKt.indexOf$default(content, '\n', q, false, 4, (Object) null)) >= 0) {
            String line = content.substring(q, nl);
            Intrinsics.checkNotNullExpressionValue(line, "substring(...)");
            if (!StringsKt.isBlank(line)) {
                return !isListContinuationLine(line);
            }
            q = nl + 1;
        }
        return false;
    }

    private static final boolean isListContinuationLine(String line) {
        if (line.length() == 0) {
            return false;
        }
        if (line.charAt(0) == ' ' || line.charAt(0) == '\t') {
            return true;
        }
        if (bulletListItemRegex.matches(line)) {
            return true;
        }
        if (numberedListItemRegex.matches(line)) {
            return true;
        }
        return taskListItemRegex.matches(line);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:32:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c1 A[Catch: all -> 0x016c, TryCatch #1 {all -> 0x016c, blocks: (B:28:0x009c, B:34:0x00ae, B:40:0x00c1, B:41:0x00ce, B:43:0x00d8, B:49:0x00fe), top: B:73:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00d8 A[Catch: all -> 0x016c, TRY_LEAVE, TryCatch #1 {all -> 0x016c, blocks: (B:28:0x009c, B:34:0x00ae, B:40:0x00c1, B:41:0x00ce, B:43:0x00d8, B:49:0x00fe), top: B:73:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00f2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fe A[Catch: all -> 0x016c, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x016c, blocks: (B:28:0x009c, B:34:0x00ae, B:40:0x00c1, B:41:0x00ce, B:43:0x00d8, B:49:0x00fe), top: B:73:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:54:0x010d A[Catch: all -> 0x006a, TRY_LEAVE, TryCatch #0 {all -> 0x006a, blocks: (B:63:0x013e, B:64:0x0158, B:18:0x0061, B:52:0x0107, B:54:0x010d, B:60:0x0137), top: B:71:0x0061 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0129 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x012a  */
    /* JADX WARN: Code duplicated, block: B:60:0x0137 A[Catch: all -> 0x006a, TRY_ENTER, TryCatch #0 {all -> 0x006a, blocks: (B:63:0x013e, B:64:0x0158, B:18:0x0061, B:52:0x0107, B:54:0x010d, B:60:0x0137), top: B:71:0x0061 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x013e A[Catch: all -> 0x006a, TryCatch #0 {all -> 0x006a, blocks: (B:63:0x013e, B:64:0x0158, B:18:0x0061, B:52:0x0107, B:54:0x010d, B:60:0x0137), top: B:71:0x0061 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2, types: [kotlinx.coroutines.sync.Semaphore] */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v17, types: [kotlinx.coroutines.sync.Semaphore] */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20, types: [kotlinx.coroutines.sync.Semaphore] */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v5 */
    public static final Object parseMarkdownIncremental(String str, IncrementalParseState incrementalParseState, Continuation<? super List<? extends MdBlock>> continuation) throws Throwable {
        C01521 c01521;
        String str2;
        IncrementalParseState incrementalParseState2;
        Semaphore semaphore;
        int prefixLength;
        boolean z;
        int prefixLength2;
        int iStableParsePrefixEnd;
        List listEmptyList;
        ?? r6;
        int i;
        Object markdownBlocks;
        ?? r5;
        int i2;
        List listEmptyList2;
        Object markdownBlocks2;
        int i3;
        int i4;
        IncrementalParseState incrementalParseState3;
        String str3;
        ?? r7;
        if (continuation instanceof C01521) {
            c01521 = (C01521) continuation;
            if ((c01521.label & Integer.MIN_VALUE) != 0) {
                c01521.label -= Integer.MIN_VALUE;
            } else {
                c01521 = new C01521(continuation);
            }
        } else {
            c01521 = new C01521(continuation);
        }
        Object obj = c01521.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r8 = 1;
        boolean z2 = true;
        try {
            switch (c01521.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Semaphore semaphore2 = markdownParseGate;
                    c01521.L$0 = str;
                    c01521.L$1 = incrementalParseState;
                    c01521.L$2 = semaphore2;
                    c01521.label = 1;
                    if (semaphore2.acquire(c01521) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str2 = str;
                    incrementalParseState2 = incrementalParseState;
                    semaphore = semaphore2;
                    try {
                        int length = str2.length();
                        prefixLength = incrementalParseState2.getPrefixLength();
                        if (1 <= prefixLength || prefixLength > length) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z || prefixFingerprint(str2, incrementalParseState2.getPrefixLength()) != incrementalParseState2.getPrefixHash()) {
                            z2 = false;
                        }
                        if (!z2) {
                            incrementalParseState2.setPrefixLength(0);
                            incrementalParseState2.setPrefixBlocks(CollectionsKt.emptyList());
                            incrementalParseState2.setPrefixHash(0);
                        }
                        prefixLength2 = incrementalParseState2.getPrefixLength();
                        iStableParsePrefixEnd = stableParsePrefixEnd(str2, prefixLength2);
                        if (iStableParsePrefixEnd > prefixLength2) {
                            String strSubstring = str2.substring(prefixLength2, iStableParsePrefixEnd);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            c01521.L$0 = str2;
                            c01521.L$1 = incrementalParseState2;
                            c01521.L$2 = semaphore;
                            c01521.I$0 = prefixLength2;
                            c01521.I$1 = iStableParsePrefixEnd;
                            c01521.label = 2;
                            markdownBlocks = parseMarkdownBlocks(strSubstring, c01521);
                            if (markdownBlocks == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            r5 = semaphore;
                            i = iStableParsePrefixEnd;
                            i2 = prefixLength2;
                            listEmptyList = (List) markdownBlocks;
                            int i5 = i2;
                            r6 = r5;
                            prefixLength2 = i5;
                        } else {
                            listEmptyList = CollectionsKt.emptyList();
                            r6 = semaphore;
                            i = iStableParsePrefixEnd;
                        }
                        if (i < str2.length()) {
                            String strSubstring2 = str2.substring(i);
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                            c01521.L$0 = str2;
                            c01521.L$1 = incrementalParseState2;
                            c01521.L$2 = r6;
                            c01521.L$3 = listEmptyList;
                            c01521.I$0 = prefixLength2;
                            c01521.I$1 = i;
                            c01521.label = 3;
                            markdownBlocks2 = parseMarkdownBlocks(strSubstring2, c01521);
                            if (markdownBlocks2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            i3 = i;
                            i4 = prefixLength2;
                            r8 = r6;
                            incrementalParseState3 = incrementalParseState2;
                            str3 = str2;
                            listEmptyList2 = (List) markdownBlocks2;
                            str2 = str3;
                            incrementalParseState2 = incrementalParseState3;
                            r7 = r8;
                            prefixLength2 = i4;
                            i = i3;
                        } else {
                            listEmptyList2 = CollectionsKt.emptyList();
                            r7 = r6;
                        }
                        List list = listEmptyList2;
                        if (i > prefixLength2) {
                            incrementalParseState2.setPrefixBlocks(CollectionsKt.plus(incrementalParseState2.getPrefixBlocks(), listEmptyList));
                            incrementalParseState2.setPrefixLength(i);
                            incrementalParseState2.setPrefixHash(prefixFingerprint(str2, i));
                        }
                        List listPlus = CollectionsKt.plus(incrementalParseState2.getPrefixBlocks(), list);
                        r7.release();
                        return listPlus;
                    } catch (Throwable th) {
                        r8 = semaphore;
                        th = th;
                        r8.release();
                        throw th;
                    }
                case SendReturnMode.PREF_SEND /* 1 */:
                    semaphore = (Semaphore) c01521.L$2;
                    IncrementalParseState incrementalParseState4 = (IncrementalParseState) c01521.L$1;
                    String str4 = (String) c01521.L$0;
                    ResultKt.throwOnFailure(obj);
                    incrementalParseState2 = incrementalParseState4;
                    str2 = str4;
                    int length2 = str2.length();
                    prefixLength = incrementalParseState2.getPrefixLength();
                    if (1 <= prefixLength) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (z) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        incrementalParseState2.setPrefixLength(0);
                        incrementalParseState2.setPrefixBlocks(CollectionsKt.emptyList());
                        incrementalParseState2.setPrefixHash(0);
                    }
                    prefixLength2 = incrementalParseState2.getPrefixLength();
                    iStableParsePrefixEnd = stableParsePrefixEnd(str2, prefixLength2);
                    if (iStableParsePrefixEnd > prefixLength2) {
                        String strSubstring3 = str2.substring(prefixLength2, iStableParsePrefixEnd);
                        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                        c01521.L$0 = str2;
                        c01521.L$1 = incrementalParseState2;
                        c01521.L$2 = semaphore;
                        c01521.I$0 = prefixLength2;
                        c01521.I$1 = iStableParsePrefixEnd;
                        c01521.label = 2;
                        markdownBlocks = parseMarkdownBlocks(strSubstring3, c01521);
                        if (markdownBlocks == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        r5 = semaphore;
                        i = iStableParsePrefixEnd;
                        i2 = prefixLength2;
                        listEmptyList = (List) markdownBlocks;
                        int i6 = i2;
                        r6 = r5;
                        prefixLength2 = i6;
                    } else {
                        listEmptyList = CollectionsKt.emptyList();
                        r6 = semaphore;
                        i = iStableParsePrefixEnd;
                    }
                    if (i < str2.length()) {
                        String strSubstring4 = str2.substring(i);
                        Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                        c01521.L$0 = str2;
                        c01521.L$1 = incrementalParseState2;
                        c01521.L$2 = r6;
                        c01521.L$3 = listEmptyList;
                        c01521.I$0 = prefixLength2;
                        c01521.I$1 = i;
                        c01521.label = 3;
                        markdownBlocks2 = parseMarkdownBlocks(strSubstring4, c01521);
                        if (markdownBlocks2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        i3 = i;
                        i4 = prefixLength2;
                        r8 = r6;
                        incrementalParseState3 = incrementalParseState2;
                        str3 = str2;
                        listEmptyList2 = (List) markdownBlocks2;
                        str2 = str3;
                        incrementalParseState2 = incrementalParseState3;
                        r7 = r8;
                        prefixLength2 = i4;
                        i = i3;
                    } else {
                        listEmptyList2 = CollectionsKt.emptyList();
                        r7 = r6;
                    }
                    List list2 = listEmptyList2;
                    if (i > prefixLength2) {
                        incrementalParseState2.setPrefixBlocks(CollectionsKt.plus(incrementalParseState2.getPrefixBlocks(), listEmptyList));
                        incrementalParseState2.setPrefixLength(i);
                        incrementalParseState2.setPrefixHash(prefixFingerprint(str2, i));
                    }
                    List listPlus2 = CollectionsKt.plus(incrementalParseState2.getPrefixBlocks(), list2);
                    r7.release();
                    return listPlus2;
                case 2:
                    i = c01521.I$1;
                    int i7 = c01521.I$0;
                    r7 = (Semaphore) c01521.L$2;
                    incrementalParseState2 = (IncrementalParseState) c01521.L$1;
                    str2 = (String) c01521.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        markdownBlocks = obj;
                        i2 = i7;
                        r5 = r7;
                        listEmptyList = (List) markdownBlocks;
                        int i8 = i2;
                        r6 = r5;
                        prefixLength2 = i8;
                        if (i < str2.length()) {
                            String strSubstring5 = str2.substring(i);
                            Intrinsics.checkNotNullExpressionValue(strSubstring5, "substring(...)");
                            c01521.L$0 = str2;
                            c01521.L$1 = incrementalParseState2;
                            c01521.L$2 = r6;
                            c01521.L$3 = listEmptyList;
                            c01521.I$0 = prefixLength2;
                            c01521.I$1 = i;
                            c01521.label = 3;
                            markdownBlocks2 = parseMarkdownBlocks(strSubstring5, c01521);
                            if (markdownBlocks2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            i3 = i;
                            i4 = prefixLength2;
                            r8 = r6;
                            incrementalParseState3 = incrementalParseState2;
                            str3 = str2;
                            listEmptyList2 = (List) markdownBlocks2;
                            str2 = str3;
                            incrementalParseState2 = incrementalParseState3;
                            r7 = r8;
                            prefixLength2 = i4;
                            i = i3;
                        } else {
                            listEmptyList2 = CollectionsKt.emptyList();
                            r7 = r6;
                        }
                        List list3 = listEmptyList2;
                        if (i > prefixLength2) {
                            incrementalParseState2.setPrefixBlocks(CollectionsKt.plus(incrementalParseState2.getPrefixBlocks(), listEmptyList));
                            incrementalParseState2.setPrefixLength(i);
                            incrementalParseState2.setPrefixHash(prefixFingerprint(str2, i));
                        }
                        List listPlus3 = CollectionsKt.plus(incrementalParseState2.getPrefixBlocks(), list3);
                        r7.release();
                        return listPlus3;
                    } catch (Throwable th2) {
                        th = th2;
                        r8 = r7;
                        r8.release();
                        throw th;
                    }
                case 3:
                    i3 = c01521.I$1;
                    i4 = c01521.I$0;
                    List list4 = (List) c01521.L$3;
                    Semaphore semaphore3 = (Semaphore) c01521.L$2;
                    incrementalParseState3 = (IncrementalParseState) c01521.L$1;
                    str3 = (String) c01521.L$0;
                    ResultKt.throwOnFailure(obj);
                    listEmptyList = list4;
                    markdownBlocks2 = obj;
                    r8 = semaphore3;
                    listEmptyList2 = (List) markdownBlocks2;
                    str2 = str3;
                    incrementalParseState2 = incrementalParseState3;
                    r7 = r8;
                    prefixLength2 = i4;
                    i = i3;
                    List list5 = listEmptyList2;
                    if (i > prefixLength2) {
                        incrementalParseState2.setPrefixBlocks(CollectionsKt.plus(incrementalParseState2.getPrefixBlocks(), listEmptyList));
                        incrementalParseState2.setPrefixLength(i);
                        incrementalParseState2.setPrefixHash(prefixFingerprint(str2, i));
                    }
                    List listPlus4 = CollectionsKt.plus(incrementalParseState2.getPrefixBlocks(), list5);
                    r7.release();
                    return listPlus4;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:340:0x0378 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code duplicated, block: B:91:0x0358  */
    /* JADX WARN: Code duplicated, block: B:93:0x0366  */
    /* JADX WARN: Code duplicated, block: B:94:0x0368  */
    /* JADX WARN: Code duplicated, block: B:97:0x036c A[LOOP:1: B:90:0x0356->B:97:0x036c, LOOP_END] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:147:0x05af -> B:148:0x05b2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object parseMarkdownBlocks(java.lang.String r33, kotlin.coroutines.Continuation<? super java.util.List<? extends com.openminis.app.ui.chat.MdBlock>> r34) {
        /*
            Method dump skipped, instruction units count: 2660
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.StreamingMarkdownTextKt.parseMarkdownBlocks(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final List<MdTableAlign> parseTableAlignments(String separator) {
        MdTableAlign mdTableAlign;
        Intrinsics.checkNotNullParameter(separator, "separator");
        Iterable $this$map$iv = StringsKt.split$default(StringsKt.removeSuffix(StringsKt.removePrefix(StringsKt.trim(separator).toString(), "|"), "|"), new String[]{"|"}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String raw = (String) item$iv$iv;
            String cell = StringsKt.trim(raw).toString();
            boolean left = StringsKt.startsWith$default(cell, ':', false, 2, (Object) null);
            boolean right = StringsKt.endsWith$default(cell, ':', false, 2, (Object) null) && cell.length() > 1;
            if (left && right) {
                mdTableAlign = MdTableAlign.CENTER;
            } else {
                mdTableAlign = right ? MdTableAlign.END : MdTableAlign.START;
            }
            destination$iv$iv.add(mdTableAlign);
        }
        return (List) destination$iv$iv;
    }

    public static final ParsedTable parseTable(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "lines");
        List headers = new ArrayList();
        List rows = new ArrayList();
        List<MdTableAlign> listEmptyList = CollectionsKt.emptyList();
        for (String line : list) {
            String trimmed = StringsKt.trim(line).toString();
            if (tableSeparatorRegex.matches(trimmed)) {
                if (listEmptyList.isEmpty() && !headers.isEmpty() && rows.isEmpty()) {
                    listEmptyList = parseTableAlignments(trimmed);
                }
            } else {
                String core = StringsKt.removeSuffix(StringsKt.removePrefix(trimmed, "|"), "|");
                Iterable $this$map$iv = StringsKt.split$default(core, new String[]{"|"}, false, 0, 6, (Object) null);
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    String it = (String) item$iv$iv;
                    destination$iv$iv.add(StringsKt.trim(it).toString());
                }
                ArrayList arrayList = (List) destination$iv$iv;
                if (headers.isEmpty()) {
                    headers.addAll(arrayList);
                } else {
                    rows.add(arrayList);
                }
            }
        }
        return new ParsedTable(headers, rows, listEmptyList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void RenderBlock(final MdBlock block, Composer $composer, final int $changed) throws NoWhenBranchMatchedException {
        Function0 function0;
        Modifier imageBaseModifier;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        String it;
        Function0 factory$iv$iv$iv3;
        Function0 factory$iv$iv$iv4;
        Function0 factory$iv$iv$iv5;
        Function0 factory$iv$iv$iv6;
        String it2;
        Function0 factory$iv$iv$iv7;
        int k;
        String quotePath;
        Function0 factory$iv$iv$iv8;
        Function0 factory$iv$iv$iv9;
        String str;
        Function0 factory$iv$iv$iv10;
        Pair pair;
        Composer $composer2 = $composer.startRestartGroup(-2016997475);
        ComposerKt.sourceInformation($composer2, "C(RenderBlock)2558@126106L17,2563@126490L7:StreamingMarkdownText.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(block) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2016997475, $dirty2, -1, "com.openminis.app.ui.chat.RenderBlock (StreamingMarkdownText.kt:2557)");
            }
            MdColors colors = currentMdColors($composer2, 0);
            CompositionLocal this_$iv = StreamingFadeKt.getLocalLiveIncremental();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            boolean liveIncremental = ((Boolean) objConsume).booleanValue();
            if (block instanceof MdBlock.Paragraph) {
                $composer2.startReplaceGroup(-1780601770);
                ComposerKt.sourceInformation($composer2, "2569@126774L12,2570@126817L14,2579@127428L12,2578@127380L239,2566@126563L1071");
                m726MdTextPe0auvc(liveIncremental ? MarkdownParseCaches.INSTANCE.inlineIncremental(block.getRaw(), colors) : MarkdownParseCaches.INSTANCE.inline(block.getRaw(), colors), PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(4), 7, (Object) null), getBaseFontSize($composer2, 0), getBaseLineHeight($composer2, 0), null, colors.m565getText0d7_KjU(), 0, 0, m735rememberKatexInlineContent_uKBug(getBaseFontSize($composer2, 0), liveIncremental ? MarkdownParseCaches.INSTANCE.mathLatexIncremental(block.getRaw()) : MarkdownParseCaches.INSTANCE.mathLatex(block.getRaw()), $composer2, 0), false, null, $composer2, 48, 0, 1744);
                $composer2.endReplaceGroup();
            } else {
                final MdColors colors2 = colors;
                if (block instanceof MdBlock.Heading) {
                    $composer2.startReplaceGroup(-1779487103);
                    ComposerKt.sourceInformation($composer2, "2603@128564L75,2595@128144L510");
                    switch (((MdBlock.Heading) block).getLevel()) {
                        case SendReturnMode.PREF_SEND /* 1 */:
                            $composer2.startReplaceGroup(-1304327283);
                            ComposerKt.sourceInformation($composer2, "*2588@127754L12");
                            long arg0$iv = getBaseFontSize($composer2, 0);
                            TextUnitKt.checkArithmetic--R2X_6o(arg0$iv);
                            pair = TuplesKt.to(TextUnit.box-impl(TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv), TextUnit.getValue-impl(arg0$iv) * 1.5f)), FontWeight.Companion.getBold());
                            $composer2.endReplaceGroup();
                            break;
                        case 2:
                            $composer2.startReplaceGroup(-1304325299);
                            ComposerKt.sourceInformation($composer2, "*2589@127816L12");
                            long arg0$iv2 = getBaseFontSize($composer2, 0);
                            TextUnitKt.checkArithmetic--R2X_6o(arg0$iv2);
                            pair = TuplesKt.to(TextUnit.box-impl(TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv2), TextUnit.getValue-impl(arg0$iv2) * 1.3f)), FontWeight.Companion.getBold());
                            $composer2.endReplaceGroup();
                            break;
                        case 3:
                            $composer2.startReplaceGroup(-1304323310);
                            ComposerKt.sourceInformation($composer2, "*2590@127878L12");
                            long arg0$iv3 = getBaseFontSize($composer2, 0);
                            TextUnitKt.checkArithmetic--R2X_6o(arg0$iv3);
                            pair = TuplesKt.to(TextUnit.box-impl(TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv3), TextUnit.getValue-impl(arg0$iv3) * 1.15f)), FontWeight.Companion.getSemiBold());
                            $composer2.endReplaceGroup();
                            break;
                        case 4:
                            $composer2.startReplaceGroup(-1304321176);
                            ComposerKt.sourceInformation($composer2, "2591@127944L12");
                            pair = TuplesKt.to(TextUnit.box-impl(getBaseFontSize($composer2, 0)), FontWeight.Companion.getSemiBold());
                            $composer2.endReplaceGroup();
                            break;
                        case 5:
                            $composer2.startReplaceGroup(-1304319341);
                            ComposerKt.sourceInformation($composer2, "*2592@128002L12");
                            long arg0$iv4 = getBaseFontSize($composer2, 0);
                            TextUnitKt.checkArithmetic--R2X_6o(arg0$iv4);
                            pair = TuplesKt.to(TextUnit.box-impl(TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv4), TextUnit.getValue-impl(arg0$iv4) * 0.875f)), FontWeight.Companion.getSemiBold());
                            $composer2.endReplaceGroup();
                            break;
                        default:
                            $composer2.startReplaceGroup(-1304317070);
                            ComposerKt.sourceInformation($composer2, "*2593@128073L12");
                            long arg0$iv5 = getBaseFontSize($composer2, 0);
                            TextUnitKt.checkArithmetic--R2X_6o(arg0$iv5);
                            pair = TuplesKt.to(TextUnit.box-impl(TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv5), TextUnit.getValue-impl(arg0$iv5) * 0.85f)), FontWeight.Companion.getSemiBold());
                            $composer2.endReplaceGroup();
                            break;
                    }
                    long size = ((TextUnit) pair.component1()).unbox-impl();
                    FontWeight weight = (FontWeight) pair.component2();
                    AnnotatedString annotatedStringInline = MarkdownParseCaches.INSTANCE.inline(((MdBlock.Heading) block).getText(), colors2);
                    TextUnitKt.checkArithmetic--R2X_6o(size);
                    m726MdTextPe0auvc(annotatedStringInline, PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(8), 0.0f, Dp.constructor-impl(4), 5, (Object) null), size, TextUnitKt.pack(TextUnit.getRawType-impl(size), TextUnit.getValue-impl(size) * 1.3f), weight, colors2.m565getText0d7_KjU(), 0, 0, m735rememberKatexInlineContent_uKBug(size, MarkdownParseCaches.INSTANCE.mathLatex(((MdBlock.Heading) block).getText()), $composer2, 0), false, null, $composer2, 48, 0, 1728);
                    $composer2.endReplaceGroup();
                } else {
                    String str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                    String str3 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                    if (block instanceof MdBlock.CodeBlock) {
                        $composer2.startReplaceGroup(-1778373614);
                        ComposerKt.sourceInformation($composer2, "2611@128952L7,2610@128890L155,2613@129103L7,2614@129137L34,2621@129367L3524");
                        CompositionLocal this_$iv2 = LocalChatSearchPath;
                        ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume2 = $composer2.consume(this_$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        String it3 = (String) objConsume2;
                        boolean codeSearchCurrent = ChatSearchHighlightsKt.chatSearchFieldIsCurrent(it3 != null ? ChatSearchUnits.INSTANCE.markdown(it3) : null, $composer2, 0);
                        CompositionLocal this_$iv3 = CompositionLocalsKt.getLocalClipboardManager();
                        ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume3 = $composer2.consume(this_$iv3);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        final ClipboardManager clipboardManager = (ClipboardManager) objConsume3;
                        $composer2.startReplaceGroup(-1304283001);
                        ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
                        Object it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        final MutableState copied$delegate = (MutableState) it$iv;
                        $composer2.endReplaceGroup();
                        $composer2.startReplaceGroup(-1304281361);
                        ComposerKt.sourceInformation($composer2, "2616@129235L105,2616@129214L126");
                        if (RenderBlock$lambda$135(copied$delegate)) {
                            Unit unit = Unit.INSTANCE;
                            $composer2.startReplaceGroup(-1304279794);
                            ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
                            Object it$iv2 = $composer2.rememberedValue();
                            if (it$iv2 == Composer.Companion.getEmpty()) {
                                Object value$iv2 = (Function2) new StreamingMarkdownTextKt$RenderBlock$1$1(copied$delegate, null);
                                $composer2.updateRememberedValue(value$iv2);
                                it$iv2 = value$iv2;
                            }
                            $composer2.endReplaceGroup();
                            EffectsKt.LaunchedEffect(unit, (Function2) it$iv2, $composer2, 6);
                        }
                        $composer2.endReplaceGroup();
                        Modifier modifier$iv = BackgroundKt.background-bw27NRU$default(ClipKt.clip(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(8), 7, (Object) null).then(codeSearchCurrent ? BorderKt.border-xT4_qwU(Modifier.Companion, Dp.constructor-impl(2), ChatSearchHighlightsKt.getChatSearchCurrentBackground(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8))) : Modifier.Companion), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8))), colors2.m557getCodeBg0d7_KjU(), (Shape) null, 2, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                        Function0 factory$iv$iv$iv11 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            factory$iv$iv$iv8 = factory$iv$iv$iv11;
                            $composer2.createNode(factory$iv$iv$iv8);
                        } else {
                            factory$iv$iv$iv8 = factory$iv$iv$iv11;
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
                        ComposerKt.sourceInformationMarkerStart($composer2, -1918371846, "C2634@129960L1359,2670@131930L21,2671@131982L21,2672@132020L857:StreamingMarkdownText.kt#6dln9g");
                        Modifier modifier$iv2 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(12), Dp.constructor-impl(6), Dp.constructor-impl(8), 0.0f, 8, (Object) null);
                        Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv2 = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                        Function0 factory$iv$iv$iv12 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            factory$iv$iv$iv9 = factory$iv$iv$iv12;
                            $composer2.createNode(factory$iv$iv$iv9);
                        } else {
                            factory$iv$iv$iv9 = factory$iv$iv$iv12;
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
                        int i4 = ((384 >> 6) & 112) | 6;
                        RowScope $this$RenderBlock_u24lambda_u24144_u24lambda_u24141 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1772461171, "C2640@130226L240,2656@131090L188,2646@130487L814:StreamingMarkdownText.kt#6dln9g");
                        String language = ((MdBlock.CodeBlock) block).getLanguage();
                        if (language.length() == 0) {
                            language = "code";
                        }
                        TextKt.Text--4IGK_g(language, RowScope.weight$default($this$RenderBlock_u24lambda_u24144_u24lambda_u24141, Modifier.Companion, 1.0f, false, 2, (Object) null), MdCodeLangColor, TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3456, 0, 131056);
                        ImageVector check = RenderBlock$lambda$135(copied$delegate) ? CheckKt.getCheck(Icons.INSTANCE.getDefault()) : ContentCopyKt.getContentCopy(Icons.INSTANCE.getDefault());
                        if (RenderBlock$lambda$135(copied$delegate)) {
                            $composer2.startReplaceGroup(-1772068836);
                            ComposerKt.sourceInformation($composer2, "2649@130682L43");
                            String strStringResource = StringResources_androidKt.stringResource(R.string.image_copied_toast, $composer2, 0);
                            $composer2.endReplaceGroup();
                            str = strStringResource;
                        } else {
                            $composer2.startReplaceGroup(-1771964769);
                            ComposerKt.sourceInformation($composer2, "2651@130787L40");
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.copy_code_block, $composer2, 0);
                            $composer2.endReplaceGroup();
                            str = strStringResource2;
                        }
                        long j = RenderBlock$lambda$135(copied$delegate) ? OmegaTokens.INSTANCE.getOk-0d7_KjU() : Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        Modifier modifier = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16));
                        $composer2.startReplaceGroup(912681919);
                        ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
                        boolean invalid$iv = $composer2.changedInstance(clipboardManager) | (($dirty2 & 14) == 4);
                        Object it$iv3 = $composer2.rememberedValue();
                        if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                            Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda29
                                public final Object invoke() {
                                    return StreamingMarkdownTextKt.RenderBlock$lambda$144$lambda$141$lambda$140$lambda$139(clipboardManager, block, copied$delegate);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv3);
                            it$iv3 = value$iv3;
                        }
                        $composer2.endReplaceGroup();
                        IconKt.Icon-ww6aTOc(check, str, ClickableKt.clickable-oSLSa3U$default(modifier, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv3, 15, (Object) null), j, $composer2, 0, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ScrollState vScroll = ScrollKt.rememberScrollState(0, $composer2, 0, 1);
                        ScrollState hScroll = ScrollKt.rememberScrollState(0, $composer2, 0, 1);
                        Modifier modifier$iv3 = PaddingKt.padding-qDBjuR0$default(ScrollKt.verticalScroll$default(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(ToolTextTail.MAX_LINE_CHARS), 1, (Object) null), vScroll, false, (FlingBehavior) null, false, 14, (Object) null), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(8), 7, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                        MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                        int $changed$iv$iv3 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                        Function0 factory$iv$iv$iv13 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(factory$iv$iv$iv13);
                        } else {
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
                        int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope = BoxScopeInstance.INSTANCE;
                        int i6 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1770428408, "C2679@132291L568:StreamingMarkdownText.kt#6dln9g");
                        Modifier modifier$iv4 = PaddingKt.padding-VpY3zN4(ScrollKt.horizontalScroll$default(Modifier.Companion, hScroll, false, (FlingBehavior) null, false, 14, (Object) null), Dp.constructor-impl(12), Dp.constructor-impl(4));
                        ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Alignment contentAlignment$iv2 = Alignment.Companion.getTopStart();
                        MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                        int $changed$iv$iv4 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
                        Function0 factory$iv$iv$iv14 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            factory$iv$iv$iv10 = factory$iv$iv$iv14;
                            $composer2.createNode(factory$iv$iv$iv10);
                        } else {
                            factory$iv$iv$iv10 = factory$iv$iv$iv14;
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv4);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                        int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                        int i8 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -58182686, "C*2686@132610L12,2689@132789L14,2684@132518L319:StreamingMarkdownText.kt#6dln9g");
                        String code = ((MdBlock.CodeBlock) block).getCode();
                        long arg0$iv6 = getBaseFontSize($composer2, 0);
                        TextUnitKt.checkArithmetic--R2X_6o(arg0$iv6);
                        long jPack = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv6), TextUnit.getValue-impl(arg0$iv6) * 0.85f);
                        FontFamily monospace = FontFamily.Companion.getMonospace();
                        long jM558getCodeText0d7_KjU = colors2.m558getCodeText0d7_KjU();
                        long arg0$iv7 = getBaseLineHeight($composer2, 0);
                        TextUnitKt.checkArithmetic--R2X_6o(arg0$iv7);
                        TextKt.Text--4IGK_g(code, (Modifier) null, jM558getCodeText0d7_KjU, jPack, (FontStyle) null, (FontWeight) null, monospace, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv7), TextUnit.getValue-impl(arg0$iv7) * 0.9f), 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 129970);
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
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endReplaceGroup();
                    } else if (block instanceof MdBlock.BlockQuote) {
                        $composer2.startReplaceGroup(-1774264998);
                        ComposerKt.sourceInformation($composer2, "2707@133496L247,2703@133340L709");
                        final long barColor = OmegaTokens.INSTANCE.getWarn-0d7_KjU();
                        Modifier modifier2 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(8), 7, (Object) null);
                        $composer2.startReplaceGroup(-1304143300);
                        ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
                        boolean invalid$iv2 = $composer2.changed(barColor);
                        Object it$iv4 = $composer2.rememberedValue();
                        if (invalid$iv2 || it$iv4 == Composer.Companion.getEmpty()) {
                            Object value$iv4 = new Function1() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda30
                                public final Object invoke(Object obj) {
                                    return StreamingMarkdownTextKt.RenderBlock$lambda$146$lambda$145(barColor, (DrawScope) obj);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv4);
                            it$iv4 = value$iv4;
                        }
                        $composer2.endReplaceGroup();
                        Modifier modifier$iv5 = PaddingKt.padding-qDBjuR0$default(DrawModifierKt.drawBehind(modifier2, (Function1) it$iv4), Dp.constructor-impl(15), 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        int $changed$iv = 0;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv5 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
                        Function0 factory$iv$iv$iv15 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            factory$iv$iv$iv7 = factory$iv$iv$iv15;
                            $composer2.createNode(factory$iv$iv$iv7);
                        } else {
                            factory$iv$iv$iv7 = factory$iv$iv$iv15;
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                            $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                            $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv5);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                        int $changed$iv2 = ($changed$iv$iv$iv5 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                        int i9 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1914625527, "C2716@133857L7:StreamingMarkdownText.kt#6dln9g");
                        CompositionLocal this_$iv4 = LocalChatSearchPath;
                        ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume4 = $composer2.consume(this_$iv4);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        String quotePath2 = (String) objConsume4;
                        $composer2.startReplaceGroup(-200307028);
                        ComposerKt.sourceInformation($composer2, "*2718@133995L22,2718@133948L69");
                        Iterable $this$forEachIndexed$iv = ((MdBlock.BlockQuote) block).getInnerBlocks();
                        int k2 = 0;
                        for (Object item$iv : $this$forEachIndexed$iv) {
                            int index$iv = k2 + 1;
                            if (k2 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                            final MdBlock inner = (MdBlock) item$iv;
                            if (quotePath2 != null) {
                                String it4 = quotePath2;
                                k = k2;
                                quotePath = it4 + "/q/b" + k;
                            } else {
                                k = k2;
                                quotePath = null;
                            }
                            WithSearchPath(quotePath, ComposableLambdaKt.rememberComposableLambda(25418072, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$RenderBlock$4$1$2
                                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) throws NoWhenBranchMatchedException {
                                    invoke((Composer) p1, ((Number) p2).intValue());
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                                public final void invoke(Composer $composer3, int $changed2) throws NoWhenBranchMatchedException {
                                    ComposerKt.sourceInformation($composer3, "C2718@133997L18:StreamingMarkdownText.kt#6dln9g");
                                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                                        $composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(25418072, $changed2, -1, "com.openminis.app.ui.chat.RenderBlock.<anonymous>.<anonymous>.<anonymous> (StreamingMarkdownText.kt:2718)");
                                    }
                                    StreamingMarkdownTextKt.RenderBlock(inner, $composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, $composer2, 54), $composer2, 48);
                            k2 = index$iv;
                            $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                            $changed$iv2 = $changed$iv2;
                            quotePath2 = quotePath2;
                            $changed$iv = $changed$iv;
                            $changed$iv$iv$iv5 = $changed$iv$iv$iv5;
                        }
                        $composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endReplaceGroup();
                    } else if (block instanceof MdBlock.UnorderedList) {
                        $composer2.startReplaceGroup(-1773131266);
                        ComposerKt.sourceInformation($composer2, "2724@134111L519");
                        Modifier modifier$iv6 = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(8), 7, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                        int $changed$iv$iv6 = (6 << 3) & 112;
                        Modifier modifier$iv$iv = modifier$iv6;
                        int $i$f$Layout = 0;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
                        Function0 factory$iv$iv$iv16 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            factory$iv$iv$iv5 = factory$iv$iv$iv16;
                            $composer2.createNode(factory$iv$iv$iv5);
                        } else {
                            factory$iv$iv$iv5 = factory$iv$iv$iv16;
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                            $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                            $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), block$iv$iv$iv6);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                        int i10 = ($changed$iv$iv$iv6 >> 6) & 14;
                        int i11 = 0;
                        ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                        int $changed2 = ((6 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1914262517, "C2725@134215L7:StreamingMarkdownText.kt#6dln9g");
                        CompositionLocal this_$iv5 = LocalChatSearchPath;
                        ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume5 = $composer2.consume(this_$iv5);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        String listPath = (String) objConsume5;
                        $composer2.startReplaceGroup(-200295535);
                        ComposerKt.sourceInformation($composer2, "*2727@134299L299");
                        Iterable $this$forEachIndexed$iv3 = ((MdBlock.UnorderedList) block).getItems();
                        int $i$f$forEachIndexed = 0;
                        int index$iv2 = 0;
                        for (Object item$iv2 : $this$forEachIndexed$iv3) {
                            int index$iv3 = index$iv2 + 1;
                            if (index$iv2 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            Iterable $this$forEachIndexed$iv4 = $this$forEachIndexed$iv3;
                            final ListItem item = (ListItem) item$iv2;
                            int j2 = index$iv2;
                            Modifier materialized$iv$iv7 = materialized$iv$iv6;
                            int $changed$iv$iv$iv7 = $changed$iv$iv$iv6;
                            Modifier modifier$iv7 = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(8), 0.0f, 0.0f, Dp.constructor-impl(2), 6, (Object) null);
                            int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                            int i12 = i11;
                            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
                            int $changed3 = $changed2;
                            MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                            int $changed$iv$iv7 = (6 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                            CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
                            Modifier modifier$iv$iv2 = modifier$iv$iv;
                            Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
                            Function0 factory$iv$iv$iv17 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv8 = (($changed$iv$iv7 << 6) & 896) | 6;
                            int $i$f$Layout2 = $i$f$Layout;
                            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer2.startReusableNode();
                            if ($composer2.getInserting()) {
                                factory$iv$iv$iv6 = factory$iv$iv$iv17;
                                $composer2.createNode(factory$iv$iv$iv6);
                            } else {
                                factory$iv$iv$iv6 = factory$iv$iv$iv17;
                                $composer2.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer2);
                            int compositeKeyHash$iv$iv8 = compositeKeyHash$iv$iv6;
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv7.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv7.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv7))) {
                                $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
                                $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), block$iv$iv$iv7);
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                            int i13 = ($changed$iv$iv$iv8 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            int i14 = ((6 >> 6) & 112) | 6;
                            final RowScope $this$RenderBlock_u24lambda_u24153_u24lambda_u24152_u24lambda_u24151 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer2, -56332668, "C*2728@134410L12,2728@134387L64,2729@134519L57,2729@134476L100:StreamingMarkdownText.kt#6dln9g");
                            long arg0$iv8 = getBaseFontSize($composer2, 0);
                            TextUnitKt.checkArithmetic--R2X_6o(arg0$iv8);
                            TextKt.Text--4IGK_g("•  ", (Modifier) null, colors2.m565getText0d7_KjU(), TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv8), TextUnit.getValue-impl(arg0$iv8) * 1.3f), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 6, 0, 131058);
                            if (listPath != null) {
                                String it5 = listPath;
                                it2 = it5 + "/" + j2;
                            } else {
                                it2 = null;
                            }
                            final MdColors colors3 = colors2;
                            WithSearchPath(it2, ComposableLambdaKt.rememberComposableLambda(-385727970, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$RenderBlock$5$1$1$2
                                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) throws NoWhenBranchMatchedException {
                                    invoke((Composer) p1, ((Number) p2).intValue());
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                                public final void invoke(Composer $composer3, int $changed4) throws NoWhenBranchMatchedException {
                                    ComposerKt.sourceInformation($composer3, "C2729@134521L53:StreamingMarkdownText.kt#6dln9g");
                                    if (($changed4 & 3) == 2 && $composer3.getSkipping()) {
                                        $composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-385727970, $changed4, -1, "com.openminis.app.ui.chat.RenderBlock.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StreamingMarkdownText.kt:2729)");
                                    }
                                    StreamingMarkdownTextKt.RenderListItemBody(item, colors3, RowScope.weight$default($this$RenderBlock_u24lambda_u24153_u24lambda_u24152_u24lambda_u24151, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, $composer2, 54), $composer2, 48);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            listPath = listPath;
                            index$iv2 = index$iv3;
                            $this$forEachIndexed$iv3 = $this$forEachIndexed$iv4;
                            materialized$iv$iv6 = materialized$iv$iv7;
                            $i$f$forEachIndexed = $i$f$forEachIndexed2;
                            i11 = i12;
                            $changed2 = $changed3;
                            $changed$iv$iv$iv6 = $changed$iv$iv$iv7;
                            $i$f$Layout = $i$f$Layout2;
                            compositeKeyHash$iv$iv6 = compositeKeyHash$iv$iv8;
                            colors2 = colors3;
                            modifier$iv$iv = modifier$iv$iv2;
                        }
                        $composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endReplaceGroup();
                    } else if (block instanceof MdBlock.OrderedList) {
                        $composer2.startReplaceGroup(-1772552279);
                        ComposerKt.sourceInformation($composer2, "2736@134690L668");
                        Modifier modifier$iv8 = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(8), 7, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv8 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                        int $changed$iv$iv8 = (6 << 3) & 112;
                        int $i$f$Layout3 = 0;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer2, modifier$iv8);
                        Function0 factory$iv$iv$iv18 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv9 = (($changed$iv$iv8 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            factory$iv$iv$iv3 = factory$iv$iv$iv18;
                            $composer2.createNode(factory$iv$iv$iv3);
                        } else {
                            factory$iv$iv$iv3 = factory$iv$iv$iv18;
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv8 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv8.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv8.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv9))) {
                            $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv9));
                            $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv9), block$iv$iv$iv8);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                        int $changed$iv3 = ($changed$iv$iv$iv9 >> 6) & 14;
                        int i15 = 0;
                        ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
                        int $changed4 = ((6 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1913683530, "C:StreamingMarkdownText.kt#6dln9g");
                        $composer2.startReplaceGroup(-200278687);
                        ComposerKt.sourceInformation($composer2, "*2738@134823L503");
                        Iterable $this$forEachIndexed$iv5 = ((MdBlock.OrderedList) block).getItems();
                        int $i$f$forEachIndexed3 = 0;
                        int index$iv4 = 0;
                        for (Object item$iv3 : $this$forEachIndexed$iv5) {
                            int index$iv5 = index$iv4 + 1;
                            if (index$iv4 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            Iterable $this$forEachIndexed$iv6 = $this$forEachIndexed$iv5;
                            final ListItem item2 = (ListItem) item$iv3;
                            int $i$f$forEachIndexed4 = $i$f$forEachIndexed3;
                            int $changed$iv4 = $changed$iv3;
                            Modifier modifier$iv9 = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(8), 0.0f, 0.0f, Dp.constructor-impl(2), 6, (Object) null);
                            Modifier materialized$iv$iv10 = materialized$iv$iv9;
                            int $changed$iv$iv$iv10 = $changed$iv$iv$iv9;
                            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
                            Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getTop();
                            int i16 = i15;
                            MeasurePolicy measurePolicy$iv9 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                            int $changed$iv$iv9 = (6 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                            CompositionLocalMap localMap$iv$iv9 = $composer2.getCurrentCompositionLocalMap();
                            int $changed5 = $changed4;
                            Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer2, modifier$iv9);
                            Function0 factory$iv$iv$iv19 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv11 = (($changed$iv$iv9 << 6) & 896) | 6;
                            int $i$f$Layout4 = $i$f$Layout3;
                            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str2);
                            if (!($composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer2.startReusableNode();
                            if ($composer2.getInserting()) {
                                factory$iv$iv$iv4 = factory$iv$iv$iv19;
                                $composer2.createNode(factory$iv$iv$iv4);
                            } else {
                                factory$iv$iv$iv4 = factory$iv$iv$iv19;
                                $composer2.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv9 = Updater.constructor-impl($composer2);
                            String str4 = str2;
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv9 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv9.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv9.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv10))) {
                                $this$Layout_u24lambda_u240$iv$iv9.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv10));
                                $this$Layout_u24lambda_u240$iv$iv9.apply(Integer.valueOf(compositeKeyHash$iv$iv10), block$iv$iv$iv9);
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
                            int i17 = ($changed$iv$iv$iv11 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            int i18 = ((6 >> 6) & 112) | 6;
                            final RowScope $this$RenderBlock_u24lambda_u24157_u24lambda_u24156_u24lambda_u24155 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer2, -55806536, "C2741@135016L12,2739@134911L193,2744@135164L7,2744@135195L109,2744@135129L175:StreamingMarkdownText.kt#6dln9g");
                            int index = index$iv4;
                            TextKt.Text--4IGK_g((((MdBlock.OrderedList) block).getStartNum() + index) + ".  ", (Modifier) null, colors2.m565getText0d7_KjU(), getBaseFontSize($composer2, 0), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131058);
                            CompositionLocal this_$iv6 = LocalChatSearchPath;
                            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object objConsume6 = $composer2.consume(this_$iv6);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            String it6 = (String) objConsume6;
                            WithSearchPath(it6 != null ? it6 + "/" + index : null, ComposableLambdaKt.rememberComposableLambda(289964639, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$RenderBlock$6$1$1$2
                                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) throws NoWhenBranchMatchedException {
                                    invoke((Composer) p1, ((Number) p2).intValue());
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                                public final void invoke(Composer $composer3, int $changed6) throws NoWhenBranchMatchedException {
                                    ComposerKt.sourceInformation($composer3, "C2745@135225L53:StreamingMarkdownText.kt#6dln9g");
                                    if (($changed6 & 3) != 2 || !$composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(289964639, $changed6, -1, "com.openminis.app.ui.chat.RenderBlock.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StreamingMarkdownText.kt:2745)");
                                        }
                                        StreamingMarkdownTextKt.RenderListItemBody(item2, colors2, RowScope.weight$default($this$RenderBlock_u24lambda_u24157_u24lambda_u24156_u24lambda_u24155, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer3, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer3.skipToGroupEnd();
                                }
                            }, $composer2, 54), $composer2, 48);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            index$iv4 = index$iv5;
                            $this$forEachIndexed$iv5 = $this$forEachIndexed$iv6;
                            $i$f$forEachIndexed3 = $i$f$forEachIndexed4;
                            materialized$iv$iv9 = materialized$iv$iv10;
                            $changed$iv$iv$iv9 = $changed$iv$iv$iv10;
                            $changed4 = $changed5;
                            i15 = i16;
                            $changed$iv3 = $changed$iv4;
                            $i$f$Layout3 = $i$f$Layout4;
                            str2 = str4;
                        }
                        $composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endReplaceGroup();
                    } else if (block instanceof MdBlock.TaskList) {
                        $composer2.startReplaceGroup(-1771803257);
                        ComposerKt.sourceInformation($composer2, "2753@135415L1630");
                        Modifier modifier$iv10 = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(8), 7, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv5 = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv10 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv5, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                        int $changed$iv$iv10 = (6 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv10 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer2, modifier$iv10);
                        Function0 factory$iv$iv$iv20 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv12 = (($changed$iv$iv10 << 6) & 896) | 6;
                        String str5 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str5);
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            factory$iv$iv$iv = factory$iv$iv$iv20;
                            $composer2.createNode(factory$iv$iv$iv);
                        } else {
                            factory$iv$iv$iv = factory$iv$iv$iv20;
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv10 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv10 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv10.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv10.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv11))) {
                            $this$Layout_u24lambda_u240$iv$iv10.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv11));
                            $this$Layout_u24lambda_u240$iv$iv10.apply(Integer.valueOf(compositeKeyHash$iv$iv11), block$iv$iv$iv10);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv12, ComposeUiNode.Companion.getSetModifier());
                        int i19 = ($changed$iv$iv$iv12 >> 6) & 14;
                        int i20 = 0;
                        ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope5 = ColumnScopeInstance.INSTANCE;
                        int $changed6 = ((6 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1912934508, "C2754@135519L7:StreamingMarkdownText.kt#6dln9g");
                        CompositionLocal this_$iv7 = LocalChatSearchPath;
                        ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume7 = $composer2.consume(this_$iv7);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        String taskPath = (String) objConsume7;
                        $composer2.startReplaceGroup(-200252696);
                        ComposerKt.sourceInformation($composer2, "*2756@135603L1410");
                        Iterable $this$forEachIndexed$iv7 = ((MdBlock.TaskList) block).getItems();
                        int $i$f$forEachIndexed5 = 0;
                        int index$iv6 = 0;
                        for (Object item$iv4 : $this$forEachIndexed$iv7) {
                            int index$iv7 = index$iv6 + 1;
                            if (index$iv6 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            Iterable $this$forEachIndexed$iv8 = $this$forEachIndexed$iv7;
                            final TaskItem item3 = (TaskItem) item$iv4;
                            int j3 = index$iv6;
                            Modifier materialized$iv$iv13 = materialized$iv$iv12;
                            int $changed$iv$iv$iv13 = $changed$iv$iv$iv12;
                            Modifier modifier$iv11 = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(4), 0.0f, 0.0f, Dp.constructor-impl(2), 6, (Object) null);
                            Alignment.Vertical verticalAlignment$iv4 = item3.getChildren().isEmpty() ? Alignment.Companion.getCenterVertically() : Alignment.Companion.getTop();
                            int $i$f$forEachIndexed6 = $i$f$forEachIndexed5;
                            int i21 = i20;
                            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv11 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                            int $changed$iv$iv11 = (6 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str3);
                            int compositeKeyHash$iv$iv12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                            String str6 = str3;
                            CompositionLocalMap localMap$iv$iv11 = $composer2.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11);
                            Function0 factory$iv$iv$iv21 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv14 = (($changed$iv$iv11 << 6) & 896) | 6;
                            int $changed7 = $changed6;
                            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str5);
                            if (!($composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer2.startReusableNode();
                            if ($composer2.getInserting()) {
                                factory$iv$iv$iv2 = factory$iv$iv$iv21;
                                $composer2.createNode(factory$iv$iv$iv2);
                            } else {
                                factory$iv$iv$iv2 = factory$iv$iv$iv21;
                                $composer2.useNode();
                            }
                            String str7 = str5;
                            Composer $this$Layout_u24lambda_u240$iv$iv11 = Updater.constructor-impl($composer2);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv11 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv11.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv11.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv12))) {
                                $this$Layout_u24lambda_u240$iv$iv11.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv12));
                                $this$Layout_u24lambda_u240$iv$iv11.apply(Integer.valueOf(compositeKeyHash$iv$iv12), block$iv$iv$iv11);
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, materialized$iv$iv14, ComposeUiNode.Companion.getSetModifier());
                            int i22 = ($changed$iv$iv$iv14 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            int i23 = ((6 >> 6) & 112) | 6;
                            final RowScope $this$RenderBlock_u24lambda_u24161_u24lambda_u24160_u24lambda_u24159 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer2, -54630830, "C2767@136309L97,2763@136080L353,2771@136458L28,2772@136554L437,2772@136511L480:StreamingMarkdownText.kt#6dln9g");
                            CheckboxKt.Checkbox(item3.getChecked(), (Function1) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), false, CheckboxDefaults.INSTANCE.colors-5tl4gsc(colors2.m562getLink0d7_KjU(), 0L, 0L, 0L, 0L, 0L, $composer2, CheckboxDefaults.$stable << 18, 62), (MutableInteractionSource) null, $composer2, 432, 40);
                            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer2, 6);
                            if (taskPath != null) {
                                String it7 = taskPath;
                                it = it7 + "/" + j3;
                            } else {
                                it = null;
                            }
                            WithSearchPath(it, ComposableLambdaKt.rememberComposableLambda(1995582791, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$RenderBlock$7$1$1$2
                                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) throws NoWhenBranchMatchedException {
                                    invoke((Composer) p1, ((Number) p2).intValue());
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                                public final void invoke(Composer $composer3, int $changed8) throws NoWhenBranchMatchedException {
                                    ComposerKt.sourceInformation($composer3, "C2773@136584L381:StreamingMarkdownText.kt#6dln9g");
                                    if (($changed8 & 3) != 2 || !$composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1995582791, $changed8, -1, "com.openminis.app.ui.chat.RenderBlock.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StreamingMarkdownText.kt:2773)");
                                        }
                                        StreamingMarkdownTextKt.m728RenderListItemBodyqFjXxE8(item3.getText(), item3.getChildren(), colors2, RowScope.weight$default($this$RenderBlock_u24lambda_u24161_u24lambda_u24160_u24lambda_u24159, Modifier.Companion, 1.0f, false, 2, (Object) null), item3.getChecked() ? Color.copy-wmQWz5c$default(colors2.m565getText0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null) : colors2.m565getText0d7_KjU(), $composer3, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer3.skipToGroupEnd();
                                }
                            }, $composer2, 54), $composer2, 48);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            index$iv6 = index$iv7;
                            $this$forEachIndexed$iv7 = $this$forEachIndexed$iv8;
                            taskPath = taskPath;
                            materialized$iv$iv12 = materialized$iv$iv13;
                            $i$f$forEachIndexed5 = $i$f$forEachIndexed6;
                            i20 = i21;
                            $changed$iv$iv$iv12 = $changed$iv$iv$iv13;
                            str3 = str6;
                            $changed6 = $changed7;
                            str5 = str7;
                        }
                        $composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endReplaceGroup();
                    } else if (block instanceof MdBlock.HorizontalRule) {
                        $composer2.startReplaceGroup(-1770170177);
                        ComposerKt.sourceInformation($composer2, "2787@137108L134");
                        DividerKt.HorizontalDivider-9IZ8Weo(PaddingKt.padding-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 1, (Object) null), 0.0f, colors2.m559getDivider0d7_KjU(), $composer2, 6, 2);
                        $composer2.endReplaceGroup();
                    } else if (block instanceof MdBlock.Image) {
                        $composer2.startReplaceGroup(-1769814452);
                        ComposerKt.sourceInformation($composer2, "2802@137947L7,2803@138016L7,2804@138072L7,2811@138435L7,2812@138494L7,2821@139134L84,2866@142067L360,2878@142663L226,2873@142440L449");
                        Log.d("MdStream", "render Image url=" + ((MdBlock.Image) block).getUrl());
                        CompositionLocal this_$iv8 = LocalMarkdownImageTapHandler;
                        ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume8 = $composer2.consume(this_$iv8);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        final Function2 imageTapHandler = (Function2) objConsume8;
                        CompositionLocal this_$iv9 = LocalMarkdownUrlClickHandler;
                        ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume9 = $composer2.consume(this_$iv9);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        final Function1 urlTapHandler = (Function1) objConsume9;
                        CompositionLocal this_$iv10 = LocalShardId;
                        ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume10 = $composer2.consume(this_$iv10);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        TextShardId textShardId = (TextShardId) objConsume10;
                        final String ambientMessageId = textShardId != null ? textShardId.getMessageId() : null;
                        if (imageTapHandler != null && ambientMessageId != null) {
                            $composer2.startReplaceGroup(-1769048566);
                            ComposerKt.sourceInformation($composer2, "2807@138228L51");
                            $composer2.startReplaceGroup(-1303992072);
                            ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
                            boolean invalid$iv3 = $composer2.changed(imageTapHandler) | $composer2.changed(ambientMessageId) | (($dirty2 & 14) == 4);
                            Object it$iv5 = $composer2.rememberedValue();
                            if (invalid$iv3 || it$iv5 == Composer.Companion.getEmpty()) {
                                Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda31
                                    public final Object invoke() {
                                        return StreamingMarkdownTextKt.RenderBlock$lambda$163$lambda$162(imageTapHandler, ambientMessageId, block);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv5);
                                it$iv5 = value$iv5;
                            }
                            function0 = (Function0) it$iv5;
                            $composer2.endReplaceGroup();
                            $composer2.endReplaceGroup();
                        } else if (urlTapHandler != null) {
                            $composer2.startReplaceGroup(-1768956930);
                            ComposerKt.sourceInformation($composer2, "2808@138321L31");
                            $composer2.startReplaceGroup(-1303989116);
                            ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
                            boolean invalid$iv4 = $composer2.changed(urlTapHandler) | (($dirty2 & 14) == 4);
                            Object it$iv6 = $composer2.rememberedValue();
                            if (invalid$iv4 || it$iv6 == Composer.Companion.getEmpty()) {
                                Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda32
                                    public final Object invoke() {
                                        return StreamingMarkdownTextKt.RenderBlock$lambda$165$lambda$164(urlTapHandler, block);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv6);
                                it$iv6 = value$iv6;
                            }
                            function0 = (Function0) it$iv6;
                            $composer2.endReplaceGroup();
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(-1768902216);
                            $composer2.endReplaceGroup();
                            function0 = null;
                        }
                        final Function0 onTap = function0;
                        CompositionLocal this_$iv11 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume11 = $composer2.consume(this_$iv11);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        Context context = (Context) objConsume11;
                        CompositionLocal this_$iv12 = LocalMarkdownSessionId;
                        ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume12 = $composer2.consume(this_$iv12);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        String sessionId = (String) objConsume12;
                        String url = ((MdBlock.Image) block).getUrl();
                        $composer2.startReplaceGroup(-1303963047);
                        ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
                        boolean invalid$iv5 = $composer2.changed(url) | $composer2.changed(sessionId);
                        Object it$iv7 = $composer2.rememberedValue();
                        if (invalid$iv5 || it$iv7 == Composer.Companion.getEmpty()) {
                            Object value$iv7 = resolveMdMediaFile(context, ((MdBlock.Image) block).getUrl(), sessionId);
                            $composer2.updateRememberedValue(value$iv7);
                            it$iv7 = value$iv7;
                        }
                        File file = (File) it$iv7;
                        $composer2.endReplaceGroup();
                        Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8));
                        $composer2.startReplaceGroup(-1303927773);
                        ComposerKt.sourceInformation($composer2, "*2836@140018L10,2837@140074L10,2840@140180L10");
                        Modifier m = BorderKt.border-xT4_qwU(ClipKt.clip(ShadowKt.shadow-s4CzXII(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(8), 7, (Object) null), Dp.constructor-impl(2), shape, false, ChatColorsKt.getChatColors($composer2, 0).getInputShadow-0d7_KjU(), ChatColorsKt.getChatColors($composer2, 0).getInputShadow-0d7_KjU()), shape), Dp.constructor-impl(1), ChatColorsKt.getChatColors($composer2, 0).getThumbnailBorder-0d7_KjU(), shape);
                        $composer2.startReplaceGroup(-1303927434);
                        ComposerKt.sourceInformation($composer2, "2841@140279L11");
                        if (onTap != null) {
                            $composer2.startReplaceGroup(-200102993);
                            ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
                            boolean invalid$iv6 = $composer2.changed(onTap);
                            Object it$iv8 = $composer2.rememberedValue();
                            if (invalid$iv6 || it$iv8 == Composer.Companion.getEmpty()) {
                                Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda34
                                    public final Object invoke() {
                                        return StreamingMarkdownTextKt.RenderBlock$lambda$169$lambda$168$lambda$167(onTap);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv8);
                                it$iv8 = value$iv8;
                            }
                            $composer2.endReplaceGroup();
                            imageBaseModifier = ClickableKt.clickable-oSLSa3U$default(m, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv8, 15, (Object) null);
                        } else {
                            imageBaseModifier = m;
                        }
                        $composer2.endReplaceGroup();
                        $composer2.endReplaceGroup();
                        String url2 = ((MdBlock.Image) block).getUrl();
                        $composer2.startReplaceGroup(-1303868915);
                        ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
                        boolean invalid$iv7 = $composer2.changed(url2) | $composer2.changed(file) | $composer2.changed(sessionId);
                        Object it$iv9 = $composer2.rememberedValue();
                        if (invalid$iv7 || it$iv9 == Composer.Companion.getEmpty()) {
                            DisplayBitmapLimits displayBitmapLimits = DisplayBitmapLimits.INSTANCE;
                            ImageRequest.Builder $this$RenderBlock_u24lambda_u24171_u24lambda_u24170 = new ImageRequest.Builder(context).data(file == null ? ((MdBlock.Image) block).getUrl() : file);
                            if (file == null && sessionId != null) {
                                ImageRequest.Builder.setParameter$default($this$RenderBlock_u24lambda_u24171_u24lambda_u24170, "minis.sessionId", sessionId, (String) null, 4, (Object) null);
                            }
                            Object value$iv9 = displayBitmapLimits.limitDisplaySize($this$RenderBlock_u24lambda_u24171_u24lambda_u24170).build();
                            $composer2.updateRememberedValue(value$iv9);
                            it$iv9 = value$iv9;
                        } else {
                            context = context;
                        }
                        ImageRequest imageRequest = (ImageRequest) it$iv9;
                        $composer2.endReplaceGroup();
                        SingletonSubcomposeAsyncImageKt.SubcomposeAsyncImage-OsCPg7o(imageRequest, ((MdBlock.Image) block).getAlt(), imageBaseModifier, (Function1) null, (Function1) null, (Alignment) null, ContentScale.Companion.getFillWidth(), 0.0f, (ColorFilter) null, 0, false, (EqualityDelegate) null, ComposableLambdaKt.rememberComposableLambda(-652905343, true, new Function3<SubcomposeAsyncImageScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt.RenderBlock.8
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                invoke((SubcomposeAsyncImageScope) p1, (Composer) p2, ((Number) p3).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(SubcomposeAsyncImageScope $this$SubcomposeAsyncImage, Composer $composer3, int $changed8) {
                                Intrinsics.checkNotNullParameter($this$SubcomposeAsyncImage, "$this$SubcomposeAsyncImage");
                                ComposerKt.sourceInformation($composer3, "C:StreamingMarkdownText.kt#6dln9g");
                                int $dirty3 = $changed8;
                                if (($changed8 & 6) == 0) {
                                    $dirty3 |= $composer3.changed($this$SubcomposeAsyncImage) ? 4 : 2;
                                }
                                int $dirty4 = $dirty3;
                                if (($dirty4 & 19) != 18 || !$composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-652905343, $dirty4, -1, "com.openminis.app.ui.chat.RenderBlock.<anonymous> (StreamingMarkdownText.kt:2879)");
                                    }
                                    if ($this$SubcomposeAsyncImage.getPainter().getState() instanceof AsyncImagePainter.State.Error) {
                                        $composer3.startReplaceGroup(-200023573);
                                        ComposerKt.sourceInformation($composer3, "2880@142760L39");
                                        StreamingMarkdownTextKt.BrokenImagePlaceholder(((MdBlock.Image) block).getAlt(), $composer3, 0);
                                        $composer3.endReplaceGroup();
                                    } else {
                                        $composer3.startReplaceGroup(-200021407);
                                        ComposerKt.sourceInformation($composer3, "2881@142828L29");
                                        SubcomposeAsyncImageKt.SubcomposeAsyncImageContent($this$SubcomposeAsyncImage, (Modifier) null, (Painter) null, (String) null, (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, false, $composer3, $dirty4 & 14, 255);
                                        $composer3.endReplaceGroup();
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer3.skipToGroupEnd();
                            }
                        }, $composer2, 54), $composer2, 1572864, 384, 4024);
                        $composer2.endReplaceGroup();
                    } else if (block instanceof MdBlock.Video) {
                        $composer2.startReplaceGroup(-1764383035);
                        ComposerKt.sourceInformation($composer2, "2888@143019L20");
                        Log.d("MdStream", "render Video url=" + ((MdBlock.Video) block).getUrl());
                        RenderMdVideo((MdBlock.Video) block, $composer2, 0);
                        $composer2.endReplaceGroup();
                    } else if (block instanceof MdBlock.Audio) {
                        $composer2.startReplaceGroup(-1764234235);
                        ComposerKt.sourceInformation($composer2, "2893@143169L20");
                        Log.d("MdStream", "render Audio url=" + ((MdBlock.Audio) block).getUrl());
                        RenderMdAudio((MdBlock.Audio) block, $composer2, 0);
                        $composer2.endReplaceGroup();
                    } else if (block instanceof MdBlock.Table) {
                        $composer2.startReplaceGroup(-1764087543);
                        ComposerKt.sourceInformation($composer2, "2897@143243L28");
                        RenderSearchableTable((MdBlock.Table) block, $composer2, 0);
                        $composer2.endReplaceGroup();
                    } else {
                        if (!(block instanceof MdBlock.MathDisplay)) {
                            $composer2.startReplaceGroup(-1304350480);
                            $composer2.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                        }
                        $composer2.startReplaceGroup(-1764000185);
                        ComposerKt.sourceInformation($composer2, "2901@143331L30");
                        RenderMathDisplay(((MdBlock.MathDisplay) block).getLatex(), $composer2, 0);
                        $composer2.endReplaceGroup();
                    }
                }
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda35
                public final Object invoke(Object obj, Object obj2) {
                    return StreamingMarkdownTextKt.RenderBlock$lambda$172(block, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean RenderBlock$lambda$135(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RenderBlock$lambda$136(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RenderBlock$lambda$144$lambda$141$lambda$140$lambda$139(ClipboardManager $clipboardManager, MdBlock $block, MutableState $copied$delegate) {
        $clipboardManager.setText(new AnnotatedString(((MdBlock.CodeBlock) $block).getCode(), (List) null, 2, (DefaultConstructorMarker) null));
        RenderBlock$lambda$136($copied$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RenderBlock$lambda$146$lambda$145(long $barColor, DrawScope $this$drawBehind) {
        Intrinsics.checkNotNullParameter($this$drawBehind, "$this$drawBehind");
        long j = Offset.Companion.getZero-F1C5BW0();
        float width$iv = $this$drawBehind.toPx-0680j_4(Dp.constructor-impl(3));
        long arg0$iv = $this$drawBehind.getSize-NH-jbRc();
        int bits$iv$iv$iv = (int) (arg0$iv & 4294967295L);
        float height$iv = Float.intBitsToFloat(bits$iv$iv$iv);
        long v1$iv$iv = Float.floatToRawIntBits(width$iv);
        long v2$iv$iv = Float.floatToRawIntBits(height$iv);
        DrawScope.drawRect-n-J9OG0$default($this$drawBehind, $barColor, j, Size.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L)), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, SessionEnteringDots.ENTER_DELAY_MS, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RenderBlock$lambda$163$lambda$162(Function2 $imageTapHandler, String $ambientMessageId, MdBlock $block) {
        $imageTapHandler.invoke($ambientMessageId, ((MdBlock.Image) $block).getUrl());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RenderBlock$lambda$165$lambda$164(Function1 $urlTapHandler, MdBlock $block) {
        $urlTapHandler.invoke(((MdBlock.Image) $block).getUrl());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RenderBlock$lambda$169$lambda$168$lambda$167(Function0 $onTap) {
        $onTap.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: rememberKatexInlineContent-_-uKBug, reason: not valid java name */
    public static final Map<String, InlineTextContent> m735rememberKatexInlineContent_uKBug(long fontSize, List<String> list, Composer $composer, int $changed) {
        final long j = fontSize;
        $composer.startReplaceGroup(2071176693);
        ComposerKt.sourceInformation($composer, "C(rememberKatexInlineContent)P(0:c#ui.unit.TextUnit)2937@144944L1565:StreamingMarkdownText.kt#6dln9g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2071176693, $changed, -1, "com.openminis.app.ui.chat.rememberKatexInlineContent (StreamingMarkdownText.kt:2935)");
        }
        if (list.isEmpty()) {
            Map<String, InlineTextContent> mapEmptyMap = MapsKt.emptyMap();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return mapEmptyMap;
        }
        $composer.startReplaceGroup(1690364235);
        ComposerKt.sourceInformation($composer, "CC(remember):StreamingMarkdownText.kt#9igjgp");
        boolean invalid$iv = (((($changed & 14) ^ 6) > 4 && $composer.changed(j)) || ($changed & 6) == 4) | $composer.changed(list);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            HashMap map = new HashMap(list.size());
            for (final String latex : CollectionsKt.toSet(list)) {
                Pair<TextUnit, TextUnit> pairM733estimateInlineMathSizempE4wyQ = m733estimateInlineMathSizempE4wyQ(latex, j);
                long w = ((TextUnit) pairM733estimateInlineMathSizempE4wyQ.component1()).unbox-impl();
                long h = ((TextUnit) pairM733estimateInlineMathSizempE4wyQ.component2()).unbox-impl();
                map.put(katexInlineTagFor(latex), new InlineTextContent(new Placeholder(w, h, PlaceholderVerticalAlign.Companion.getTextCenter-J6kI3mc(), (DefaultConstructorMarker) null), ComposableLambdaKt.composableLambdaInstance(1675718521, true, new Function3<String, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$rememberKatexInlineContent$1$1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((String) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(String str, Composer $composer2, int $changed2) {
                        Intrinsics.checkNotNullParameter(str, "$unused$var$");
                        ComposerKt.sourceInformation($composer2, "C2959@146415L52:StreamingMarkdownText.kt#6dln9g");
                        if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1675718521, $changed2, -1, "com.openminis.app.ui.chat.rememberKatexInlineContent.<anonymous>.<anonymous> (StreamingMarkdownText.kt:2959)");
                            }
                            StreamingMarkdownTextKt.m727RenderInlineMathr9BaKPg(latex, j, $composer2, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer2.skipToGroupEnd();
                    }
                })));
                j = fontSize;
                invalid$iv = invalid$iv;
            }
            $composer.updateRememberedValue(map);
            it$iv = map;
        }
        HashMap map2 = (HashMap) it$iv;
        $composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return map2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: RenderInlineMath-r9BaKPg, reason: not valid java name */
    public static final void m727RenderInlineMathr9BaKPg(final String latex, final long fontSize, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(87951211);
        ComposerKt.sourceInformation($composer3, "C(RenderInlineMath)P(1,0:c#ui.unit.TextUnit)2968@146622L7,2969@146647L10,2988@147975L7,2990@148090L17,2996@148295L218,2991@148151L362:StreamingMarkdownText.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(latex) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(fontSize) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(87951211, $dirty2, -1, "com.openminis.app.ui.chat.RenderInlineMath (StreamingMarkdownText.kt:2967)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context context = (Context) objConsume;
            boolean isDark = ChatColorsKt.getChatColors($composer3, 0).isDark();
            CompositionLocal this_$iv2 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(this_$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            float fontScale = ((Density) objConsume2).getFontScale();
            int fontSizeCssPx = RangesKt.coerceAtLeast((int) (TextUnit.getValue-impl(fontSize) * fontScale), 12);
            MdColors palette = currentMdColors($composer3, 0);
            Boolean boolValueOf = Boolean.valueOf(isDark);
            Integer numValueOf = Integer.valueOf(fontSizeCssPx);
            $composer3.startReplaceGroup(-717468477);
            ComposerKt.sourceInformation($composer3, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            boolean invalid$iv = (($dirty2 & 14) == 4) | $composer3.changedInstance(context) | $composer3.changed(isDark) | $composer3.changed(fontSizeCssPx);
            Object value$iv = $composer3.rememberedValue();
            if (invalid$iv || value$iv == Composer.Companion.getEmpty()) {
                value$iv = new StreamingMarkdownTextKt$RenderInlineMath$result$2$1(context, latex, isDark, fontSizeCssPx, null);
                $composer3.updateRememberedValue(value$iv);
            }
            $composer3.endReplaceGroup();
            State result$delegate = SnapshotStateKt.produceState((Object) null, latex, boolValueOf, numValueOf, (Function2) value$iv, $composer3, (($dirty2 << 3) & 112) | 6);
            final KatexRenderResult rendered = RenderInlineMath_r9BaKPg$lambda$175(result$delegate);
            if (rendered != null) {
                $composer3.startReplaceGroup(-766355225);
                ComposerKt.sourceInformation($composer3, "3011@148921L7,3031@150209L577,3028@150078L708");
                CompositionLocal this_$iv3 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume3 = $composer3.consume(this_$iv3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                float density = ((Density) objConsume3).getDensity();
                float $this$dp$iv = rendered.getBitmap().getWidth() / density;
                final float $this$dp$iv2 = Dp.constructor-impl($this$dp$iv);
                float $this$dp$iv3 = rendered.getBitmap().getHeight() / density;
                final float $this$dp$iv4 = Dp.constructor-impl($this$dp$iv3);
                BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, (int) r4, (Object) null), Alignment.Companion.getCenterStart(), false, ComposableLambdaKt.rememberComposableLambda(1154697372, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$RenderInlineMath$1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((BoxWithConstraintsScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer4, int $changed2) {
                        float arg0$iv;
                        float arg0$iv2;
                        Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
                        ComposerKt.sourceInformation($composer4, "C3037@150482L294:StreamingMarkdownText.kt#6dln9g");
                        int $dirty3 = $changed2;
                        if (($changed2 & 6) == 0) {
                            $dirty3 |= $composer4.changed($this$BoxWithConstraints) ? 4 : 2;
                        }
                        int $dirty4 = $dirty3;
                        if (($dirty4 & 19) != 18 || !$composer4.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1154697372, $dirty4, -1, "com.openminis.app.ui.chat.RenderInlineMath.<anonymous> (StreamingMarkdownText.kt:3032)");
                            }
                            if (Dp.compareTo-0680j_4($this$dp$iv2, $this$BoxWithConstraints.getMaxWidth-D9Ej5fM()) <= 0) {
                                arg0$iv = 1.0f;
                            } else {
                                float arg0$iv3 = $this$BoxWithConstraints.getMaxWidth-D9Ej5fM();
                                float other$iv = $this$dp$iv2;
                                arg0$iv = arg0$iv3 / other$iv;
                            }
                            if (Dp.compareTo-0680j_4($this$dp$iv4, $this$BoxWithConstraints.getMaxHeight-D9Ej5fM()) <= 0) {
                                arg0$iv2 = 1.0f;
                            } else {
                                float arg0$iv4 = $this$BoxWithConstraints.getMaxHeight-D9Ej5fM();
                                float other$iv2 = $this$dp$iv4;
                                arg0$iv2 = arg0$iv4 / other$iv2;
                            }
                            float fit = Math.min(1.0f, Math.min(arg0$iv, arg0$iv2));
                            ImageBitmap imageBitmapAsImageBitmap = AndroidImageBitmap_androidKt.asImageBitmap(rendered.getBitmap());
                            String str = "math: " + latex;
                            Modifier modifier = Modifier.Companion;
                            float arg0$iv5 = $this$dp$iv2;
                            float arg0$iv6 = Dp.constructor-impl(arg0$iv5 * fit);
                            float arg0$iv7 = $this$dp$iv4;
                            ImageKt.Image-5h-nEew(imageBitmapAsImageBitmap, str, SizeKt.size-VpY3zN4(modifier, arg0$iv6, Dp.constructor-impl(arg0$iv7 * fit)), (Alignment) null, ContentScale.Companion.getFit(), 0.0f, (ColorFilter) null, 0, $composer4, 24576, 232);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer4.skipToGroupEnd();
                    }
                }, $composer3, 54), $composer3, 3126, 4);
                $composer3.endReplaceGroup();
                $composer2 = $composer3;
            } else {
                $composer3.startReplaceGroup(-764200570);
                ComposerKt.sourceInformation($composer3, "3047@150937L162");
                TextUnitKt.checkArithmetic--R2X_6o(fontSize);
                $composer2 = $composer3;
                TextKt.Text--4IGK_g(latex, (Modifier) null, palette.m565getText0d7_KjU(), TextUnitKt.pack(TextUnit.getRawType-impl(fontSize), TextUnit.getValue-impl(fontSize) * 0.9f), (FontStyle) null, (FontWeight) null, FontFamily.Companion.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, $dirty2 & 14, 0, 130994);
                $composer2.endReplaceGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda55
                public final Object invoke(Object obj, Object obj2) {
                    return StreamingMarkdownTextKt.RenderInlineMath_r9BaKPg$lambda$176(latex, fontSize, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final KatexRenderResult RenderInlineMath_r9BaKPg$lambda$175(State<KatexRenderResult> state) {
        Object thisObj$iv = state.getValue();
        return (KatexRenderResult) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void RenderListItemBody(final ListItem item, final MdColors colors, final Modifier modifier, Composer $composer, final int $changed) throws NoWhenBranchMatchedException {
        Composer $composer2 = $composer.startRestartGroup(1921998914);
        ComposerKt.sourceInformation($composer2, "C(RenderListItemBody)P(1)3063@151418L75:StreamingMarkdownText.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(item) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(colors) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(modifier) ? INCR_TAIL_MARGIN : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1921998914, $dirty2, -1, "com.openminis.app.ui.chat.RenderListItemBody (StreamingMarkdownText.kt:3063)");
            }
            m728RenderListItemBodyqFjXxE8(item.getText(), item.getChildren(), colors, modifier, colors.m565getText0d7_KjU(), $composer2, (($dirty2 << 3) & 896) | (($dirty2 << 3) & 7168));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda61
                public final Object invoke(Object obj, Object obj2) {
                    return StreamingMarkdownTextKt.RenderListItemBody$lambda$177(item, colors, modifier, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: renamed from: RenderListItemBody-qFjXxE8, reason: not valid java name */
    public static final void m728RenderListItemBodyqFjXxE8(final String text, final List<? extends MdBlock> list, final MdColors colors, final Modifier modifier, final long textColor, Composer $composer, final int $changed) throws NoWhenBranchMatchedException {
        Composer $composer2;
        Function0 factory$iv$iv$iv;
        int k;
        String itemPath;
        Composer $composer3 = $composer.startRestartGroup(706164261);
        ComposerKt.sourceInformation($composer3, "C(RenderListItemBody)P(3!,4:c#ui.graphics.Color)3084@152113L7,3085@152125L723:StreamingMarkdownText.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(text) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(list) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(colors) ? INCR_TAIL_MARGIN : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changed(modifier) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer3.changed(textColor) ? 16384 : 8192;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) != 9362 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(706164261, $dirty2, -1, "com.openminis.app.ui.chat.RenderListItemBody (StreamingMarkdownText.kt:3072)");
            }
            $composer3.startReplaceGroup(1159101497);
            ComposerKt.sourceInformation($composer3, "3076@151817L12,3077@151856L14,3080@151991L12,3080@151964L77,3074@151725L327");
            if (list.isEmpty()) {
                m726MdTextPe0auvc(MarkdownParseCaches.INSTANCE.inline(text, colors), modifier, getBaseFontSize($composer3, 0), getBaseLineHeight($composer3, 0), null, textColor, 0, 0, m735rememberKatexInlineContent_uKBug(getBaseFontSize($composer3, 0), MarkdownParseCaches.INSTANCE.mathLatex(text), $composer3, 0), false, null, $composer3, (($dirty2 >> 6) & 112) | (458752 & ($dirty2 << 3)), 0, 1744);
                $composer3.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda25
                        public final Object invoke(Object obj, Object obj2) {
                            return StreamingMarkdownTextKt.RenderListItemBody_qFjXxE8$lambda$178(text, list, colors, modifier, textColor, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer2 = $composer3;
            $composer2.endReplaceGroup();
            CompositionLocal this_$iv = LocalChatSearchPath;
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            String itemPath2 = (String) objConsume;
            int $changed$iv = ($dirty2 >> 9) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, (($changed$iv >> 3) & 14) | (($changed$iv >> 3) & 112));
            int $changed$iv$iv = ($changed$iv << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier);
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
            int i2 = 0;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i3 = (($changed$iv >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -2005175742, "C:StreamingMarkdownText.kt#6dln9g");
            $composer2.startReplaceGroup(1597884897);
            ComposerKt.sourceInformation($composer2, "*3087@152261L571,3087@152218L614");
            Iterator it = list.iterator();
            int i4 = 0;
            while (it.hasNext()) {
                int k2 = i4;
                int $changed$iv$iv$iv2 = $changed$iv$iv$iv;
                int i5 = i4 + 1;
                final MdBlock child = (MdBlock) it.next();
                if (itemPath2 != null) {
                    String it2 = itemPath2;
                    k = k2;
                    itemPath = it2 + "/" + k;
                } else {
                    k = k2;
                    itemPath = null;
                }
                WithSearchPath(itemPath, ComposableLambdaKt.rememberComposableLambda(606081212, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$RenderListItemBody$3$2
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) throws NoWhenBranchMatchedException {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final void invoke(Composer $composer4, int $changed2) throws NoWhenBranchMatchedException {
                        ComposerKt.sourceInformation($composer4, "C:StreamingMarkdownText.kt#6dln9g");
                        if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-579621064, $changed2, -1, "com.openminis.app.ui.chat.RenderListItemBody.<anonymous>.<anonymous> (StreamingMarkdownText.kt:3088)");
                            }
                            MdBlock mdBlock = child;
                            if (mdBlock instanceof MdBlock.MathDisplay) {
                                $composer4.startReplaceGroup(2102634359);
                                ComposerKt.sourceInformation($composer4, "3089@152332L30");
                                StreamingMarkdownTextKt.RenderMathDisplay(((MdBlock.MathDisplay) child).getLatex(), $composer4, 0);
                                $composer4.endReplaceGroup();
                            } else if (mdBlock instanceof MdBlock.Table) {
                                $composer4.startReplaceGroup(2102636501);
                                ComposerKt.sourceInformation($composer4, "3090@152399L28");
                                StreamingMarkdownTextKt.RenderSearchableTable((MdBlock.Table) child, $composer4, 0);
                                $composer4.endReplaceGroup();
                            } else {
                                $composer4.startReplaceGroup(2102638521);
                                ComposerKt.sourceInformation($composer4, "3093@152565L12,3094@152612L14,3096@152730L12,3096@152703L82,3091@152452L352");
                                StreamingMarkdownTextKt.m726MdTextPe0auvc(MarkdownParseCaches.INSTANCE.inline(child.getRaw(), colors), null, StreamingMarkdownTextKt.getBaseFontSize($composer4, 0), StreamingMarkdownTextKt.getBaseLineHeight($composer4, 0), null, textColor, 0, 0, StreamingMarkdownTextKt.m735rememberKatexInlineContent_uKBug(StreamingMarkdownTextKt.getBaseFontSize($composer4, 0), MarkdownParseCaches.INSTANCE.mathLatex(child.getRaw()), $composer4, 0), false, null, $composer4, 0, 0, 1746);
                                $composer4.endReplaceGroup();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer4.skipToGroupEnd();
                    }
                }, $composer2, 54), $composer2, 48);
                i4 = i5;
                $changed$iv$iv$iv = $changed$iv$iv$iv2;
                itemPath2 = itemPath2;
                it = it;
                i2 = i2;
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
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda26
                public final Object invoke(Object obj, Object obj2) {
                    return StreamingMarkdownTextKt.RenderListItemBody_qFjXxE8$lambda$181(text, list, colors, modifier, textColor, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RenderMathDisplay(final String latex, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(2029775825);
        ComposerKt.sourceInformation($composer2, "C(RenderMathDisplay)3117@153524L7,3118@153549L10,3124@154008L7,3125@154051L12,3126@154134L17,3133@154377L3565,3128@154192L3750:StreamingMarkdownText.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(latex) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2029775825, $dirty2, -1, "com.openminis.app.ui.chat.RenderMathDisplay (StreamingMarkdownText.kt:3116)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context context = (Context) objConsume;
            final boolean isDark = ChatColorsKt.getChatColors($composer2, 0).isDark();
            CompositionLocal this_$iv2 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(this_$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            float displayFontScale = ((Density) objConsume2).getFontScale();
            final int fontSizeCssPx = RangesKt.coerceAtLeast((int) (TextUnit.getValue-impl(getBaseFontSize($composer2, 0)) * displayFontScale), 12);
            final MdColors palette = currentMdColors($composer2, 0);
            BoxWithConstraintsKt.BoxWithConstraints(PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(4), Dp.constructor-impl(6)), Alignment.Companion.getCenter(), false, ComposableLambdaKt.rememberComposableLambda(122855463, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt.RenderMathDisplay.1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((BoxWithConstraintsScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer3, int $changed2) {
                    Function0 factory$iv$iv$iv;
                    float f;
                    Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
                    ComposerKt.sourceInformation($composer3, "C3134@154443L7,3148@155314L1154,3145@155177L1291:StreamingMarkdownText.kt#6dln9g");
                    int $dirty3 = $changed2;
                    if (($changed2 & 6) == 0) {
                        $dirty3 |= $composer3.changed($this$BoxWithConstraints) ? 4 : 2;
                    }
                    int $dirty4 = $dirty3;
                    if (($dirty4 & 19) != 18 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(122855463, $dirty4, -1, "com.openminis.app.ui.chat.RenderMathDisplay.<anonymous> (StreamingMarkdownText.kt:3134)");
                        }
                        CompositionLocal this_$iv3 = CompositionLocalsKt.getLocalDensity();
                        ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume3 = $composer3.consume(this_$iv3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        float density = ((Density) objConsume3).getDensity();
                        float lineMaxWidth = $this$BoxWithConstraints.getMaxWidth-D9Ej5fM();
                        int maxWidthPx = (int) (lineMaxWidth * density);
                        Object[] objArr = {latex, Boolean.valueOf(isDark), Integer.valueOf(fontSizeCssPx), Integer.valueOf(maxWidthPx)};
                        $composer3.startReplaceGroup(-2145829165);
                        ComposerKt.sourceInformation($composer3, "CC(remember):StreamingMarkdownText.kt#9igjgp");
                        boolean invalid$iv = $composer3.changedInstance(context) | $composer3.changed(isDark) | $composer3.changed(fontSizeCssPx) | $composer3.changed(latex) | $composer3.changed(maxWidthPx);
                        String str = latex;
                        Context context2 = context;
                        boolean z = isDark;
                        int i = fontSizeCssPx;
                        Object value$iv = $composer3.rememberedValue();
                        if (invalid$iv || value$iv == Composer.Companion.getEmpty()) {
                            value$iv = new StreamingMarkdownTextKt$RenderMathDisplay$1$rows$2$1(str, maxWidthPx, context2, z, i, null);
                            $composer3.updateRememberedValue(value$iv);
                        }
                        $composer3.endReplaceGroup();
                        State rows$delegate = SnapshotStateKt.produceState((Object) null, objArr, (Function2) value$iv, $composer3, 6);
                        List<KatexRenderResult> listInvoke$lambda$1 = invoke$lambda$1(rows$delegate);
                        List<KatexRenderResult> list = listInvoke$lambda$1;
                        if (!(list == null || list.isEmpty())) {
                            $composer3.startReplaceGroup(-2094985208);
                            ComposerKt.sourceInformation($composer3, "3177@156551L1009");
                            Alignment.Horizontal centerHorizontally = Alignment.Companion.getCenterHorizontally();
                            Arrangement arrangement = Arrangement.INSTANCE;
                            float $this$dp$iv = fontSizeCssPx * 0.25f;
                            Arrangement.Vertical vertical = arrangement.spacedBy-0680j_4(Dp.constructor-impl($this$dp$iv));
                            String str2 = latex;
                            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Modifier modifier$iv = Modifier.Companion;
                            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(vertical, centerHorizontally, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                            int $changed$iv$iv = (384 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer3.startReusableNode();
                            if ($composer3.getInserting()) {
                                factory$iv$iv$iv = factory$iv$iv$iv2;
                                $composer3.createNode(factory$iv$iv$iv);
                            } else {
                                factory$iv$iv$iv = factory$iv$iv$iv2;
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
                            float naturalHeightDp = 0.0f;
                            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                            int i3 = ((384 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, 1481938590, "C:StreamingMarkdownText.kt#6dln9g");
                            $composer3.startReplaceGroup(-1614763515);
                            ComposerKt.sourceInformation($composer3, "*3187@157168L360");
                            Iterator it = listInvoke$lambda$1.iterator();
                            int i4 = 0;
                            while (it.hasNext()) {
                                int rowIdx = i4;
                                i4++;
                                KatexRenderResult row = (KatexRenderResult) it.next();
                                Iterator it2 = it;
                                float $this$dp$iv2 = row.getBitmap().getWidth() / density;
                                float $this$dp$iv3 = Dp.constructor-impl($this$dp$iv2);
                                float f2 = naturalHeightDp;
                                float $this$dp$iv4 = row.getBitmap().getHeight() / density;
                                float $this$dp$iv5 = Dp.constructor-impl($this$dp$iv4);
                                if (Dp.compareTo-0680j_4($this$dp$iv3, lineMaxWidth) <= 0) {
                                    f = 1.0f;
                                } else {
                                    f = lineMaxWidth / $this$dp$iv3;
                                }
                                float scale = f;
                                ImageBitmap imageBitmapAsImageBitmap = AndroidImageBitmap_androidKt.asImageBitmap(row.getBitmap());
                                String str3 = rowIdx == 0 ? "math: " + str2 : null;
                                Modifier modifier = Modifier.Companion;
                                float f3 = Dp.constructor-impl($this$dp$iv3 * scale);
                                float naturalWidthDp = Dp.constructor-impl($this$dp$iv5 * scale);
                                ImageKt.Image-5h-nEew(imageBitmapAsImageBitmap, str3, SizeKt.size-VpY3zN4(modifier, f3, naturalWidthDp), (Alignment) null, ContentScale.Companion.getFit(), 0.0f, (ColorFilter) null, 0, $composer3, 24576, 232);
                                it = it2;
                                naturalHeightDp = f2;
                                materialized$iv$iv = materialized$iv$iv;
                            }
                            $composer3.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endReplaceGroup();
                        } else {
                            $composer3.startReplaceGroup(-2093975383);
                            ComposerKt.sourceInformation($composer3, "*3199@157725L12,3197@157662L264");
                            long arg0$iv = StreamingMarkdownTextKt.getBaseFontSize($composer3, 0);
                            TextUnitKt.checkArithmetic--R2X_6o(arg0$iv);
                            TextKt.Text--4IGK_g(latex, (Modifier) null, palette.m565getText0d7_KjU(), TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv), TextUnit.getValue-impl(arg0$iv) * 0.95f), (FontStyle) null, (FontWeight) null, FontFamily.Companion.getMonospace(), 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 0, 0, 130482);
                            $composer3.endReplaceGroup();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }

                private static final List<KatexRenderResult> invoke$lambda$1(State<? extends List<KatexRenderResult>> state) {
                    Object thisObj$iv = state.getValue();
                    return (List) thisObj$iv;
                }
            }, $composer2, 54), $composer2, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return StreamingMarkdownTextKt.RenderMathDisplay$lambda$182(latex, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:57:0x02f9  */
    public static final void BrokenImagePlaceholder(final String alt, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        String str;
        Composer $composer2 = $composer.startRestartGroup(-756992554);
        ComposerKt.sourceInformation($composer2, "C(BrokenImagePlaceholder)3221@158642L7,3222@158654L954:StreamingMarkdownText.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(alt) ? 4 : 2;
        }
        if (($dirty & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-756992554, $dirty, -1, "com.openminis.app.ui.chat.BrokenImagePlaceholder (StreamingMarkdownText.kt:3220)");
            }
            CompositionLocal this_$iv = ChatColorsKt.getLocalChatPalette();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ChatPalette palette = (ChatPalette) objConsume;
            Modifier modifier$iv = BackgroundKt.background-bw27NRU$default(AspectRatioKt.aspectRatio$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 1.3333334f, false, 2, (Object) null), palette.getToolBg-0d7_KjU(), (Shape) null, 2, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv3;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv3;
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
            ComposerKt.sourceInformationMarkerStart($composer2, -620821706, "C3229@158851L751:StreamingMarkdownText.kt#6dln9g");
            Alignment.Horizontal centerHorizontally = Alignment.Companion.getCenterHorizontally();
            Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4));
            Modifier modifier$iv$iv = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12));
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(vertical, centerHorizontally, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            int $changed$iv$iv2 = (438 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv4;
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv4;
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
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i4 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 256451119, "C3234@159057L215,3240@159285L307:StreamingMarkdownText.kt#6dln9g");
            IconKt.Icon-ww6aTOc(BrokenImageKt.getBrokenImage(Icons.Outlined.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28)), palette.getSecondaryText-0d7_KjU(), $composer2, 432, 0);
            if (alt == null) {
                str = "Image not available";
            } else {
                String str2 = !StringsKt.isBlank(alt) ? alt : null;
                if (str2 == null) {
                    str = "Image not available";
                } else {
                    str = str2;
                }
            }
            TextKt.Text--4IGK_g(str, (Modifier) null, palette.getSecondaryText-0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, (TextStyle) null, $composer2, 3072, 3120, 120306);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda52
                public final Object invoke(Object obj, Object obj2) {
                    return StreamingMarkdownTextKt.BrokenImagePlaceholder$lambda$186(alt, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static /* synthetic */ File resolveMdMediaFile$default(Context context, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        return resolveMdMediaFile(context, str, str2);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x009d  */
    public static final File resolveMdMediaFile(Context context, String url, String sessionId) {
        File file;
        boolean z;
        File[] fileArrListFiles;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        if (StringsKt.isBlank(url)) {
            return null;
        }
        String stripped = StringsKt.substringBefore$default(url, '?', (String) null, 2, (Object) null);
        if (StringsKt.startsWith$default(stripped, "minis://", false, 2, (Object) null)) {
            String linuxPath = "/var/minis/" + URLDecoder.decode(StringsKt.removePrefix(stripped, "minis://"), "UTF-8");
            file = sessionId != null ? PRootKernel.INSTANCE.resolveSessionHostPath(sessionId, linuxPath, context) : PRootKernel.INSTANCE.resolveHostPath(linuxPath);
        } else if (StringsKt.startsWith$default(stripped, "file://", false, 2, (Object) null)) {
            String path = Uri.parse(stripped).getPath();
            if (path == null) {
                return null;
            }
            file = new File(path);
        } else {
            file = StringsKt.startsWith$default(stripped, "/", false, 2, (Object) null) ? new File(stripped) : null;
        }
        File primary = file;
        if (primary == null) {
            z = false;
        } else {
            if (primary.exists() && primary.isFile()) {
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            Log.d("MdStream", "resolveMdMediaFile url=" + url + " sid=" + sessionId + " -> primary=" + primary.getAbsolutePath());
            return primary;
        }
        if (!StringsKt.startsWith$default(stripped, "minis://", false, 2, (Object) null)) {
            Log.d("MdStream", "resolveMdMediaFile primary miss url=" + url + " (non-minis scheme, no fallback)");
            return null;
        }
        String decoded = URLDecoder.decode(StringsKt.removePrefix(stripped, "minis://"), "UTF-8");
        Intrinsics.checkNotNull(decoded);
        String basename = StringsKt.substringAfterLast$default(decoded, '/', (String) null, 2, (Object) null);
        String subdir = StringsKt.substringBefore(decoded, '/', "");
        if (!(subdir.length() > 0)) {
            subdir = null;
        }
        if (subdir == null) {
            subdir = "attachments";
        }
        File root = new File(context.getFilesDir(), "minis-sessions");
        if (root.isDirectory() && (fileArrListFiles = root.listFiles()) != null) {
            int length = fileArrListFiles.length;
            int i = 0;
            while (i < length) {
                String stripped2 = stripped;
                File candidate = new File(fileArrListFiles[i], subdir + "/" + basename);
                if (candidate.exists() && candidate.isFile()) {
                    Log.d("MdStream", "resolveMdMediaFile url=" + url + " -> fallback=" + candidate.getAbsolutePath());
                    return candidate;
                }
                i++;
                stripped = stripped2;
            }
        }
        File globalCandidate = new File(context.getFilesDir(), "minis-global/" + subdir + "/" + basename);
        if (globalCandidate.exists() && globalCandidate.isFile()) {
            Log.d("MdStream", "resolveMdMediaFile url=" + url + " -> global=" + globalCandidate.getAbsolutePath());
            return globalCandidate;
        }
        Log.w("MdStream", "resolveMdMediaFile url=" + url + " -> NOT FOUND (primary=" + (primary != null ? primary.getAbsolutePath() : null) + ")");
        return null;
    }

    private static final String filenameFromMdUrl(String url) {
        String stripped = StringsKt.substringBefore$default(url, '?', (String) null, 2, (Object) null);
        String last = StringsKt.substringAfterLast$default(stripped, '/', (String) null, 2, (Object) null);
        try {
            String strDecode = URLDecoder.decode(last, "UTF-8");
            Intrinsics.checkNotNull(strDecode);
            return strDecode;
        } catch (Throwable th) {
            return last;
        }
    }

    private static final void openMdMediaExternally(Context context, File file, String mime) {
        Uri uri;
        Log.d("MdStream", "openMdMediaExternally file=" + file.getAbsolutePath() + " mime=" + mime);
        String authority = context.getPackageName() + ".fileprovider";
        try {
            uri = FileProvider.getUriForFile(context, authority, file);
        } catch (Throwable t) {
            Log.w("MdStream", "FileProvider failed: " + t.getMessage());
            uri = Uri.fromFile(file);
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(uri, mime);
        intent.addFlags(1);
        intent.addFlags(268435456);
        Intent chooser = Intent.createChooser(intent, file.getName());
        chooser.addFlags(268435456);
        try {
            context.startActivity(chooser);
        } catch (Throwable t2) {
            Log.w("MdStream", "startActivity failed: " + t2.getMessage());
        }
    }

    private static final String formatMdMediaMs(int ms) {
        if (ms <= 0) {
            return "0:00";
        }
        int totalSec = ms / 1000;
        String str = String.format("%d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(totalSec / 60), Integer.valueOf(totalSec % 60)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void RenderMdVideo(final MdBlock.Video block, Composer $composer, final int $changed) throws NoWhenBranchMatchedException {
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Composer $composer2 = $composer.startRestartGroup(1606060865);
        ComposerKt.sourceInformation($composer2, "C(RenderMdVideo)3363@165103L7,3364@165128L17,3365@165189L7,3366@165212L84,3367@165316L52,3368@165391L34,3370@165518L733,3370@165448L803,3402@166758L147,3395@166448L1963:StreamingMarkdownText.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(block) ? 4 : 2;
        }
        if (($dirty & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1606060865, $dirty, -1, "com.openminis.app.ui.chat.RenderMdVideo (StreamingMarkdownText.kt:3362)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            MdColors colors = currentMdColors($composer2, 0);
            CompositionLocal this_$iv2 = LocalMarkdownSessionId;
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(this_$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            String sessionId = (String) objConsume2;
            String url = block.getUrl();
            $composer2.startReplaceGroup(1034413808);
            ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(url) | $composer2.changed(sessionId);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = resolveMdMediaFile(context, block.getUrl(), sessionId);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final File file = (File) it$iv;
            $composer2.endReplaceGroup();
            String url2 = block.getUrl();
            $composer2.startReplaceGroup(1034417104);
            ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changed(url2);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = filenameFromMdUrl(block.getUrl());
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            String filename = (String) it$iv2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1034419486);
            ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            final MutableState showPlayer$delegate = (MutableState) it$iv3;
            $composer2.endReplaceGroup();
            String absolutePath = file != null ? file.getAbsolutePath() : null;
            $composer2.startReplaceGroup(1034424249);
            ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changedInstance(file);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = (Function2) new StreamingMarkdownTextKt$RenderMdVideo$thumbnail$2$1(file, null);
                $composer2.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            $composer2.endReplaceGroup();
            State thumbnail$delegate = SnapshotStateKt.produceState((Object) null, absolutePath, (Function2) it$iv4, $composer2, 6);
            $composer2.startReplaceGroup(1034447349);
            ComposerKt.sourceInformation($composer2, "3391@166403L22,3389@166326L110");
            if (RenderMdVideo$lambda$195(showPlayer$delegate) && file != null) {
                $composer2.startReplaceGroup(1034451858);
                ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
                Object it$iv5 = $composer2.rememberedValue();
                if (it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda11
                        public final Object invoke() {
                            return StreamingMarkdownTextKt.RenderMdVideo$lambda$200$lambda$199(showPlayer$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv5);
                    it$iv5 = value$iv5;
                }
                $composer2.endReplaceGroup();
                InlineMediaPlayerKt.MinisFullscreenVideoPlayer(file, (Function0) it$iv5, $composer2, 48);
            }
            $composer2.endReplaceGroup();
            Modifier modifier = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(8), 7, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8))), colors.m560getInlineCodeBg0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl((float) 0.5d), colors.m563getTableBorder0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8)));
            boolean z = file != null;
            $composer2.startReplaceGroup(1034463343);
            ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            boolean invalid$iv4 = $composer2.changedInstance(file);
            Object it$iv6 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda22
                    public final Object invoke() {
                        return StreamingMarkdownTextKt.RenderMdVideo$lambda$202$lambda$201(file, showPlayer$delegate);
                    }
                };
                $composer2.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = ClickableKt.clickable-oSLSa3U$default(modifier, z, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv6, 14, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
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
            ComposerKt.sourceInformationMarkerStart($composer2, -1696526754, "C3407@166923L798,3429@167730L675:StreamingMarkdownText.kt#6dln9g");
            Modifier modifier$iv2 = SizeKt.heightIn-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(180), Dp.constructor-impl(SessionEnteringDots.EXIT_MS));
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv2 = (54 << 3) & 112;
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
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i4 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -697607110, "C3422@167476L235:StreamingMarkdownText.kt#6dln9g");
            Bitmap thumb = RenderMdVideo$lambda$198(thumbnail$delegate);
            $composer2.startReplaceGroup(254592015);
            ComposerKt.sourceInformation($composer2, "3415@167191L258");
            if (thumb != null) {
                ImageBitmap imageBitmapAsImageBitmap = AndroidImageBitmap_androidKt.asImageBitmap(thumb);
                String alt = block.getAlt();
                if (alt.length() == 0) {
                    alt = filename;
                }
                ImageKt.Image-5h-nEew(imageBitmapAsImageBitmap, alt, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), (Alignment) null, ContentScale.Companion.getFit(), 0.0f, (ColorFilter) null, 0, $composer2, 24960, 232);
            }
            $composer2.endReplaceGroup();
            IconKt.Icon-ww6aTOc(PlayCircleFilledKt.getPlayCircleFilled(Icons.Filled.INSTANCE), "Play video", SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(56)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.9f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer2, 3504, 0);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Modifier modifier$iv3 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(10), Dp.constructor-impl(6));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv3 = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
            Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
            int $i$f$Row = $changed$iv$iv3 << 6;
            int $changed$iv$iv$iv3 = ($i$f$Row & 896) | 6;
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
            int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i6 = ((390 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -696792120, "C3435@167946L206,3441@168165L39,3442@168217L178:StreamingMarkdownText.kt#6dln9g");
            IconKt.Icon-ww6aTOc(VideocamKt.getVideocam(Icons.Filled.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), colors.m556getBlockquote0d7_KjU(), $composer2, 432, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer2, 6);
            m726MdTextPe0auvc(new AnnotatedString(filename, (List) null, 2, (DefaultConstructorMarker) null), null, TextUnitKt.getSp(12), 0L, null, colors.m556getBlockquote0d7_KjU(), 1, 0, null, false, null, $composer2, 1573248, 0, 1946);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda33
                public final Object invoke(Object obj, Object obj2) {
                    return StreamingMarkdownTextKt.RenderMdVideo$lambda$207(block, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean RenderMdVideo$lambda$195(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private static final void RenderMdVideo$lambda$196(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final Bitmap RenderMdVideo$lambda$198(State<Bitmap> state) {
        Object thisObj$iv = state.getValue();
        return (Bitmap) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RenderMdVideo$lambda$200$lambda$199(MutableState $showPlayer$delegate) {
        RenderMdVideo$lambda$196($showPlayer$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RenderMdVideo$lambda$202$lambda$201(File $file, MutableState $showPlayer$delegate) {
        Log.d("MdStream", "open fullscreen video for " + ($file != null ? $file.getAbsolutePath() : null));
        RenderMdVideo$lambda$196($showPlayer$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void RenderMdAudio(final MdBlock.Audio block, Composer $composer, final int $changed) throws NoWhenBranchMatchedException {
        Object obj;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Composer $composer2 = $composer.startRestartGroup(-1868682357);
        ComposerKt.sourceInformation($composer2, "C(RenderMdAudio)3454@168508L7,3455@168533L17,3456@168594L7,3457@168617L84,3458@168721L52,3460@168792L299,3468@169121L79,3468@169096L104,3471@169222L34,3472@169279L30,3475@169384L233,3475@169358L259,3482@169647L269,3482@169622L294,3499@170258L376,3492@169949L2331:StreamingMarkdownText.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(block) ? 4 : 2;
        }
        if (($dirty & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1868682357, $dirty, -1, "com.openminis.app.ui.chat.RenderMdAudio (StreamingMarkdownText.kt:3453)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context context = (Context) objConsume;
            MdColors colors = currentMdColors($composer2, 0);
            CompositionLocal this_$iv2 = LocalMarkdownSessionId;
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(this_$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            String sessionId = (String) objConsume2;
            String url = block.getUrl();
            $composer2.startReplaceGroup(-79516373);
            ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(url) | $composer2.changed(sessionId);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = resolveMdMediaFile(context, block.getUrl(), sessionId);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final File file = (File) it$iv;
            $composer2.endReplaceGroup();
            String url2 = block.getUrl();
            $composer2.startReplaceGroup(-79513077);
            ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changed(url2);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = filenameFromMdUrl(block.getUrl());
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            String str = (String) it$iv2;
            $composer2.endReplaceGroup();
            String absolutePath = file != null ? file.getAbsolutePath() : null;
            $composer2.startReplaceGroup(-79510558);
            ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changed(absolutePath);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                if (file == null) {
                    obj = null;
                } else {
                    try {
                        MediaPlayer $this$RenderMdAudio_u24lambda_u24211_u24lambda_u24210 = new MediaPlayer();
                        obj = $this$RenderMdAudio_u24lambda_u24211_u24lambda_u24210;
                        $this$RenderMdAudio_u24lambda_u24211_u24lambda_u24210.setDataSource(file.getAbsolutePath());
                        $this$RenderMdAudio_u24lambda_u24211_u24lambda_u24210.prepare();
                    } catch (Throwable t) {
                        Log.w("MdStream", "audio prepare failed: " + t.getMessage());
                        obj = null;
                    }
                }
                Object value$iv3 = obj;
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            final MediaPlayer player = (MediaPlayer) it$iv3;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-79500250);
            ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            boolean invalid$iv4 = $composer2.changedInstance(player);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = new Function1() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda9
                    public final Object invoke(Object obj2) {
                        return StreamingMarkdownTextKt.RenderMdAudio$lambda$214$lambda$213(player, (DisposableEffectScope) obj2);
                    }
                };
                $composer2.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            $composer2.endReplaceGroup();
            EffectsKt.DisposableEffect(player, (Function1) it$iv4, $composer2, 0);
            $composer2.startReplaceGroup(-79497063);
            ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            Object it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            final MutableState isPlaying$delegate = (MutableState) it$iv5;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-79495243);
            ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            Object it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv6 = SnapshotStateKt.mutableStateOf$default(0, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            final MutableState positionMs$delegate = (MutableState) it$iv6;
            $composer2.endReplaceGroup();
            int durationMs = player != null ? player.getDuration() : 0;
            Boolean boolValueOf = Boolean.valueOf(RenderMdAudio$lambda$216(isPlaying$delegate));
            $composer2.startReplaceGroup(-79491680);
            ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            boolean invalid$iv5 = $composer2.changedInstance(player);
            Object it$iv7 = $composer2.rememberedValue();
            if (invalid$iv5 || it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv7 = (Function2) new StreamingMarkdownTextKt$RenderMdAudio$2$1(player, isPlaying$delegate, positionMs$delegate, null);
                $composer2.updateRememberedValue(value$iv7);
                it$iv7 = value$iv7;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf, (Function2) it$iv7, $composer2, 0);
            $composer2.startReplaceGroup(-79483228);
            ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            boolean invalid$iv6 = $composer2.changedInstance(player);
            Object it$iv8 = $composer2.rememberedValue();
            if (invalid$iv6 || it$iv8 == Composer.Companion.getEmpty()) {
                Object value$iv8 = new Function1() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda10
                    public final Object invoke(Object obj2) {
                        return StreamingMarkdownTextKt.RenderMdAudio$lambda$225$lambda$224(player, isPlaying$delegate, positionMs$delegate, (DisposableEffectScope) obj2);
                    }
                };
                $composer2.updateRememberedValue(value$iv8);
                it$iv8 = value$iv8;
            }
            $composer2.endReplaceGroup();
            EffectsKt.DisposableEffect(player, (Function1) it$iv8, $composer2, 0);
            long tint = colors.m562getLink0d7_KjU();
            Modifier modifier = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(8), 7, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10))), colors.m560getInlineCodeBg0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl((float) 0.5d), colors.m563getTableBorder0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10)));
            boolean z = file != null;
            $composer2.startReplaceGroup(-79463569);
            ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            boolean invalid$iv7 = $composer2.changedInstance(player) | $composer2.changedInstance(file) | $composer2.changedInstance(context);
            Object it$iv9 = $composer2.rememberedValue();
            if (invalid$iv7 || it$iv9 == Composer.Companion.getEmpty()) {
                Object value$iv9 = new Function0() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda12
                    public final Object invoke() {
                        return StreamingMarkdownTextKt.RenderMdAudio$lambda$228$lambda$227(player, file, context, isPlaying$delegate);
                    }
                };
                $composer2.updateRememberedValue(value$iv9);
                it$iv9 = value$iv9;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(modifier, z, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv9, 14, (Object) null), Dp.constructor-impl(10), Dp.constructor-impl(10));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv3;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv3;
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
            int i2 = ((384 >> 6) & 112) | 6;
            RowScope $this$RenderMdAudio_u24lambda_u24233 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -2122794966, "C3510@170767L188,3516@170964L1058,3545@172031L243:StreamingMarkdownText.kt#6dln9g");
            IconKt.Icon-ww6aTOc(AudiotrackKt.getAudiotrack(Icons.Filled.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), colors.m556getBlockquote0d7_KjU(), $composer2, 432, 0);
            Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4$default(RowScope.weight$default($this$RenderMdAudio_u24lambda_u24233, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(10), 0.0f, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            int $i$f$Column = ((0 >> 3) & 14) | ((0 >> 3) & 112);
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, $i$f$Column);
            int $changed$iv$iv2 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv4;
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv4;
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
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i4 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1255899360, "C3521@171102L194,3529@171450L29,3528@171398L328:StreamingMarkdownText.kt#6dln9g");
            String alt = block.getAlt();
            if (alt.length() == 0) {
                alt = str;
            }
            m726MdTextPe0auvc(new AnnotatedString(alt, (List) null, 2, (DefaultConstructorMarker) null), null, TextUnitKt.getSp(13), 0L, null, colors.m565getText0d7_KjU(), 1, 0, null, false, null, $composer2, 1573248, 0, 1946);
            final float progress = durationMs > 0 ? RenderMdAudio$lambda$219(positionMs$delegate) / durationMs : 0.0f;
            $composer2.startReplaceGroup(594712466);
            ComposerKt.sourceInformation($composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            boolean invalid$iv8 = $composer2.changed(progress);
            Object it$iv10 = $composer2.rememberedValue();
            if (invalid$iv8 || it$iv10 == Composer.Companion.getEmpty()) {
                Object value$iv10 = new Function0() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda13
                    public final Object invoke() {
                        return Float.valueOf(StreamingMarkdownTextKt.RenderMdAudio$lambda$233$lambda$232$lambda$231$lambda$230(progress));
                    }
                };
                $composer2.updateRememberedValue(value$iv10);
                it$iv10 = value$iv10;
            }
            $composer2.endReplaceGroup();
            ProgressIndicatorKt.LinearProgressIndicator-GJbTh5U((Function0) it$iv10, SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(4), 0.0f, 0.0f, 13, (Object) null), Dp.constructor-impl(3)), tint, Color.copy-wmQWz5c$default(tint, 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0, 0.0f, (Function1) null, $composer2, 48, 112);
            $composer2.startReplaceGroup(594721958);
            ComposerKt.sourceInformation($composer2, "3538@171777L221");
            if (durationMs > 0) {
                m726MdTextPe0auvc(new AnnotatedString(formatMdMediaMs(RenderMdAudio$lambda$219(positionMs$delegate)) + " / " + formatMdMediaMs(durationMs), (List) null, 2, (DefaultConstructorMarker) null), null, TextUnitKt.getSp(11), 0L, null, colors.m556getBlockquote0d7_KjU(), 0, 0, null, false, null, $composer2, 384, 0, 2010);
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            IconKt.Icon-ww6aTOc(RenderMdAudio$lambda$216(isPlaying$delegate) ? PauseKt.getPause(Icons.Filled.INSTANCE) : PlayArrowKt.getPlayArrow(Icons.Filled.INSTANCE), RenderMdAudio$lambda$216(isPlaying$delegate) ? "Pause" : "Play", SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28)), tint, $composer2, 384, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda14
                public final Object invoke(Object obj2, Object obj3) {
                    return StreamingMarkdownTextKt.RenderMdAudio$lambda$234(block, $changed, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult RenderMdAudio$lambda$214$lambda$213(final MediaPlayer $player, DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$RenderMdAudio$lambda$214$lambda$213$$inlined$onDispose$1
            public void dispose() {
                try {
                    if ($player != null) {
                        $player.release();
                    }
                } catch (Throwable th) {
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean RenderMdAudio$lambda$216(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RenderMdAudio$lambda$217(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final int RenderMdAudio$lambda$219(MutableState<Integer> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Number) $this$getValue$iv.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RenderMdAudio$lambda$220(MutableState<Integer> mutableState, int i) {
        Object value$iv = Integer.valueOf(i);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult RenderMdAudio$lambda$225$lambda$224(final MediaPlayer $player, final MutableState $isPlaying$delegate, final MutableState $positionMs$delegate, DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        if ($player != null) {
            $player.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda51
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer) {
                    StreamingMarkdownTextKt.RenderMdAudio$lambda$225$lambda$224$lambda$222($player, $isPlaying$delegate, $positionMs$delegate, mediaPlayer);
                }
            });
        }
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$RenderMdAudio$lambda$225$lambda$224$$inlined$onDispose$1
            public void dispose() {
                try {
                    if ($player != null) {
                        $player.setOnCompletionListener(null);
                    }
                } catch (Throwable th) {
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RenderMdAudio$lambda$225$lambda$224$lambda$222(MediaPlayer $player, MutableState $isPlaying$delegate, MutableState $positionMs$delegate, MediaPlayer it) {
        RenderMdAudio$lambda$217($isPlaying$delegate, false);
        RenderMdAudio$lambda$220($positionMs$delegate, 0);
        try {
            $player.seekTo(0);
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RenderMdAudio$lambda$228$lambda$227(MediaPlayer $player, File $file, Context $context, MutableState $isPlaying$delegate) {
        if ($player == null) {
            if ($file != null) {
                openMdMediaExternally($context, $file, "audio/*");
            }
        } else if (RenderMdAudio$lambda$216($isPlaying$delegate)) {
            try {
                $player.pause();
            } catch (Throwable th) {
            }
            RenderMdAudio$lambda$217($isPlaying$delegate, false);
        } else {
            try {
                $player.start();
                RenderMdAudio$lambda$217($isPlaying$delegate, true);
            } catch (Throwable th2) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float RenderMdAudio$lambda$233$lambda$232$lambda$231$lambda$230(float $progress) {
        return RangesKt.coerceIn($progress, 0.0f, 1.0f);
    }

    public static final ProvidableCompositionLocal<Function1<Float, Unit>> getLocalTableNaturalWidthSink() {
        return LocalTableNaturalWidthSink;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function1 LocalTableNaturalWidthSink$lambda$235() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RenderSearchableTable(final MdBlock.Table block, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(285087878);
        ComposerKt.sourceInformation($composer2, "C(RenderSearchableTable)3605@174908L7,3606@174973L122,3609@175121L252,3609@175100L273:StreamingMarkdownText.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(block) ? 4 : 2;
        }
        if (($dirty & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(285087878, $dirty, -1, "com.openminis.app.ui.chat.RenderSearchableTable (StreamingMarkdownText.kt:3601)");
            }
            CompositionLocal this_$iv = LocalChatSearchPath;
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            String searchPath = (String) objConsume;
            String it = searchPath != null ? ChatSearchUnits.INSTANCE.markdown(searchPath) : null;
            final boolean searchCurrent = ChatSearchHighlightsKt.chatSearchFieldIsCurrent(it, $composer2, 0);
            WithSearchPath(null, ComposableLambdaKt.rememberComposableLambda(-1768157883, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt.RenderSearchableTable.1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    Modifier modifier$iv;
                    Function0 factory$iv$iv$iv;
                    ComposerKt.sourceInformation($composer3, "C3610@175131L236:StreamingMarkdownText.kt#6dln9g");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1768157883, $changed2, -1, "com.openminis.app.ui.chat.RenderSearchableTable.<anonymous> (StreamingMarkdownText.kt:3610)");
                        }
                        if (searchCurrent) {
                            modifier$iv = BorderKt.border-xT4_qwU(Modifier.Companion, Dp.constructor-impl(2), ChatSearchHighlightsKt.getChatSearchCurrentBackground(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(6)));
                        } else {
                            modifier$iv = Modifier.Companion;
                        }
                        MdBlock.Table table = block;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                        MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                        int $changed$iv$iv = (0 << 3) & 112;
                        Modifier modifier$iv$iv = modifier$iv;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
                        Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            factory$iv$iv$iv = factory$iv$iv$iv2;
                            $composer3.createNode(factory$iv$iv$iv);
                        } else {
                            factory$iv$iv$iv = factory$iv$iv$iv2;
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
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope = BoxScopeInstance.INSTANCE;
                        int i2 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 418668719, "C3614@175347L18:StreamingMarkdownText.kt#6dln9g");
                        StreamingMarkdownTextKt.RenderTable(table, $composer3, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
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
            }, $composer2, 54), $composer2, 54);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda53
                public final Object invoke(Object obj, Object obj2) {
                    return StreamingMarkdownTextKt.RenderSearchableTable$lambda$237(block, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void RenderTable(final MdBlock.Table block, Composer $composer, final int $changed) {
        Integer numValueOf;
        int i;
        ScrollState tableHScroll;
        int i2;
        final MdBlock.Table table;
        final int i3;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-1292178076);
        ComposerKt.sourceInformation($composer3, "C(RenderTable)3620@175454L17,3621@175526L7,3638@176389L7,3639@176418L24,3640@176501L23,3641@176552L52,3642@176637L58,3643@176732L63,3645@176857L7,3646@176904L7,3720@181124L15694,3716@181005L15813:StreamingMarkdownText.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(block) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
            i3 = $changed;
            table = block;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1292178076, $dirty2, -1, "com.openminis.app.ui.chat.RenderTable (StreamingMarkdownText.kt:3619)");
            }
            MdColors colors = currentMdColors($composer3, 0);
            CompositionLocal this_$iv = LocalTableNaturalWidthSink;
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Function1 naturalWidthSink = (Function1) objConsume;
            int size = block.getHeaders().size();
            Iterator<T> it = block.getRows().iterator();
            if (it.hasNext()) {
                List it2 = (List) it.next();
                numValueOf = Integer.valueOf(it2.size());
                while (it.hasNext()) {
                    List it3 = (List) it.next();
                    Integer numValueOf2 = Integer.valueOf(it3.size());
                    if (numValueOf.compareTo(numValueOf2) < 0) {
                        numValueOf = numValueOf2;
                    }
                }
            } else {
                numValueOf = null;
            }
            Integer num = numValueOf;
            int colCount = Math.max(size, num != null ? num.intValue() : 0);
            if (colCount == 0) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda4
                        public final Object invoke(Object obj, Object obj2) {
                            return StreamingMarkdownTextKt.RenderTable$lambda$239(block, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            List $this$RenderTable_u24lambda_u24240 = CollectionsKt.createListBuilder();
            if (!block.getHeaders().isEmpty()) {
                $this$RenderTable_u24lambda_u24240.add(block.getHeaders());
            }
            $this$RenderTable_u24lambda_u24240.addAll(block.getRows());
            List allRows = CollectionsKt.build($this$RenderTable_u24lambda_u24240);
            CompositionLocal this_$iv2 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(this_$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) objConsume2;
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer3.rememberedValue();
            if (it$iv$iv == Composer.Companion.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                $composer3.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            final CoroutineScope tableScope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final GraphicsLayer tableGraphicsLayer = GraphicsLayerScopeKt.rememberGraphicsLayer($composer3, 0);
            final String tableCopiedToast = StringResources_androidKt.stringResource(R.string.markdown_table_copied_toast, $composer3, 0);
            final String tableImageCopiedToast = StringResources_androidKt.stringResource(R.string.markdown_table_image_copied_toast, $composer3, 0);
            final String tableImageCopyFailedToast = StringResources_androidKt.stringResource(R.string.markdown_table_image_copy_failed_toast, $composer3, 0);
            CompositionLocal this_$iv3 = MinisTextKitSelectionKt.getLocalMinisSelectionController();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = $composer3.consume(this_$iv3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final SelectionController selectionController = (SelectionController) objConsume3;
            CompositionLocal this_$iv4 = LocalShardId;
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume4 = $composer3.consume(this_$iv4);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            TextShardId shardIdForTable = (TextShardId) objConsume4;
            final String messageId = shardIdForTable != null ? shardIdForTable.getMessageId() : null;
            if (shardIdForTable != null) {
                $composer3.startReplaceGroup(-1961107999);
                ComposerKt.sourceInformation($composer3, "3656@177462L64");
                String hScrollKey = shardIdForTable.getMessageId() + "/" + shardIdForTable.getShardId() + "/tbl:" + CollectionsKt.joinToString$default(block.getHeaders(), "|", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                $composer3.startReplaceGroup(1460763718);
                ComposerKt.sourceInformation($composer3, "CC(remember):StreamingMarkdownText.kt#9igjgp");
                boolean invalid$iv = $composer3.changed(hScrollKey);
                Object it$iv = $composer3.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = TableHScrollStates.INSTANCE.stateFor(hScrollKey);
                    $composer3.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                tableHScroll = (ScrollState) it$iv;
                $composer3.endReplaceGroup();
                $composer3.endReplaceGroup();
                i = 1;
            } else {
                $composer3.startReplaceGroup(-1960890441);
                ComposerKt.sourceInformation($composer3, "3658@177548L21");
                i = 1;
                ScrollState scrollStateRememberScrollState = ScrollKt.rememberScrollState(0, $composer3, 0, 1);
                $composer3.endReplaceGroup();
                tableHScroll = scrollStateRememberScrollState;
            }
            $composer3.startReplaceGroup(1460770645);
            ComposerKt.sourceInformation($composer3, "3662@177808L2981,3662@177748L3041");
            if (selectionController == null || messageId == null) {
                tableGraphicsLayer = tableGraphicsLayer;
                tableHScroll = tableHScroll;
                i2 = i;
            } else {
                String raw = block.getRaw();
                $composer3.startReplaceGroup(1460777707);
                ComposerKt.sourceInformation($composer3, "CC(remember):StreamingMarkdownText.kt#9igjgp");
                boolean invalid$iv2 = $composer3.changedInstance(block) | $composer3.changedInstance(context) | $composer3.changed(tableCopiedToast) | $composer3.changedInstance(tableScope) | $composer3.changedInstance(tableGraphicsLayer) | $composer3.changed(tableImageCopiedToast) | $composer3.changed(tableImageCopyFailedToast) | $composer3.changedInstance(selectionController) | $composer3.changed(messageId);
                Object value$iv2 = $composer3.rememberedValue();
                if (invalid$iv2 || value$iv2 == Composer.Companion.getEmpty()) {
                    i2 = 1;
                    value$iv2 = new Function1() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda5
                        public final Object invoke(Object obj) {
                            return StreamingMarkdownTextKt.RenderTable$lambda$246$lambda$245(selectionController, messageId, block, context, tableCopiedToast, tableScope, tableGraphicsLayer, tableImageCopyFailedToast, tableImageCopiedToast, (DisposableEffectScope) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv2);
                } else {
                    i2 = 1;
                }
                $composer3.endReplaceGroup();
                EffectsKt.DisposableEffect(selectionController, messageId, raw, (Function1) value$iv2, $composer3, 0);
            }
            $composer3.endReplaceGroup();
            Modifier modifier = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, i2, (Object) null), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(8), 7, (Object) null);
            Function3 function3RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1023095346, i2, new AnonymousClass3(colors, tableGraphicsLayer, tableHScroll, allRows, colCount, block, naturalWidthSink), $composer3, 54);
            table = block;
            i3 = $changed;
            $composer2 = $composer3;
            BoxWithConstraintsKt.BoxWithConstraints(modifier, (Alignment) null, false, function3RememberComposableLambda, $composer3, 3078, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda6
                public final Object invoke(Object obj, Object obj2) {
                    return StreamingMarkdownTextKt.RenderTable$lambda$247(table, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult RenderTable$lambda$246$lambda$245(final SelectionController $selectionController, final String $messageId, final MdBlock.Table $block, final Context $context, final String $tableCopiedToast, final CoroutineScope $tableScope, final GraphicsLayer $tableGraphicsLayer, final String $tableImageCopyFailedToast, final String $tableImageCopiedToast, DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        SelectionController.TableActions actions = new SelectionController.TableActions(new Function0() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda54
            public final Object invoke() {
                return StreamingMarkdownTextKt.RenderTable$lambda$246$lambda$245$lambda$242($block, $context, $tableCopiedToast);
            }
        }, new Function0() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$$ExternalSyntheticLambda56
            public final Object invoke() {
                return StreamingMarkdownTextKt.RenderTable$lambda$246$lambda$245$lambda$243($tableScope, $tableGraphicsLayer, $context, $tableImageCopyFailedToast, $tableImageCopiedToast);
            }
        });
        $selectionController.rememberTableActions($messageId, actions);
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$RenderTable$lambda$246$lambda$245$$inlined$onDispose$1
            public void dispose() {
                $selectionController.forgetTableActions($messageId);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RenderTable$lambda$246$lambda$245$lambda$242(MdBlock.Table $block, Context $context, String $tableCopiedToast) {
        String md = $block.getRaw();
        if (md.length() > 0) {
            Object systemService = $context.getSystemService("clipboard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            android.content.ClipboardManager cm = (android.content.ClipboardManager) systemService;
            cm.setPrimaryClip(ClipData.newPlainText("table", md));
            Toast.makeText($context, $tableCopiedToast, 0).show();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RenderTable$lambda$246$lambda$245$lambda$243(CoroutineScope $tableScope, GraphicsLayer $tableGraphicsLayer, Context $context, String $tableImageCopyFailedToast, String $tableImageCopiedToast) {
        BuildersKt.launch$default($tableScope, (CoroutineContext) null, (CoroutineStart) null, new StreamingMarkdownTextKt$RenderTable$2$1$actions$2$1($tableGraphicsLayer, $context, $tableImageCopyFailedToast, $tableImageCopiedToast, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.StreamingMarkdownTextKt$RenderTable$3, reason: invalid class name */
    /* JADX INFO: compiled from: StreamingMarkdownText.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    static final class AnonymousClass3 implements Function3<BoxWithConstraintsScope, Composer, Integer, Unit> {
        final /* synthetic */ List<List<String>> $allRows;
        final /* synthetic */ MdBlock.Table $block;
        final /* synthetic */ int $colCount;
        final /* synthetic */ MdColors $colors;
        final /* synthetic */ Function1<Float, Unit> $naturalWidthSink;
        final /* synthetic */ GraphicsLayer $tableGraphicsLayer;
        final /* synthetic */ ScrollState $tableHScroll;

        /* JADX INFO: renamed from: com.openminis.app.ui.chat.StreamingMarkdownTextKt$RenderTable$3$WhenMappings */
        /* JADX INFO: compiled from: StreamingMarkdownText.kt */
        @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[MdTableAlign.values().length];
                try {
                    iArr[MdTableAlign.CENTER.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[MdTableAlign.END.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                try {
                    iArr[MdTableAlign.START.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(MdColors mdColors, GraphicsLayer graphicsLayer, ScrollState scrollState, List<? extends List<String>> list, int i, MdBlock.Table table, Function1<? super Float, Unit> function1) {
            this.$colors = mdColors;
            this.$tableGraphicsLayer = graphicsLayer;
            this.$tableHScroll = scrollState;
            this.$allRows = list;
            this.$colCount = i;
            this.$block = table;
            this.$naturalWidthSink = function1;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) throws NoWhenBranchMatchedException {
            invoke((BoxWithConstraintsScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:224:0x0290 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:225:0x0287 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:57:0x026d  */
        /* JADX WARN: Code duplicated, block: B:58:0x0272  */
        /* JADX WARN: Code duplicated, block: B:66:0x02a0  */
        /* JADX WARN: Code duplicated, block: B:69:0x02a7  */
        /* JADX WARN: Code duplicated, block: B:70:0x02b0  */
        /* JADX WARN: Code duplicated, block: B:93:0x03aa  */
        /* JADX WARN: Code duplicated, block: B:94:0x03af  */
        /* JADX WARN: Code duplicated, block: B:98:0x03c2 A[LOOP:4: B:96:0x03bc->B:98:0x03c2, LOOP_END] */
        public final void invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer, int i) throws NoWhenBranchMatchedException {
            String str;
            String str2;
            int i2;
            float f;
            boolean z;
            Object obj;
            String strLongestUnbreakableRun;
            boolean z2;
            FontWeight semiBold;
            Object obj2;
            Iterator<List<String>> it;
            boolean z3;
            String str3;
            Iterator<String> it2;
            Object obj3;
            String str4;
            Alignment topCenter;
            int i3;
            Composer composer2 = composer;
            Intrinsics.checkNotNullParameter(boxWithConstraintsScope, "$this$BoxWithConstraints");
            ComposerKt.sourceInformation(composer2, "C*3721@181203L7,3737@182266L154,3725@181486L15326:StreamingMarkdownText.kt#6dln9g");
            int i4 = (i & 6) == 0 ? i | (composer2.changed(boxWithConstraintsScope) ? 4 : 2) : i;
            if ((i4 & 19) == 18 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1023095346, i4, -1, "com.openminis.app.ui.chat.RenderTable.<anonymous> (StreamingMarkdownText.kt:3721)");
            }
            CompositionLocal localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composer2.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(composer);
            int i5 = (int) ((Density) objConsume).toPx-0680j_4(boxWithConstraintsScope.getMaxWidth-D9Ej5fM());
            float f2 = 6;
            float f3 = 1;
            Modifier modifier = BorderKt.border-xT4_qwU(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(f2))), Dp.constructor-impl(f3), this.$colors.m563getTableBorder0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(f2)));
            composer2.startReplaceGroup(-1304863201);
            String str5 = "CC(remember):StreamingMarkdownText.kt#9igjgp";
            ComposerKt.sourceInformation(composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            boolean zChangedInstance = composer2.changedInstance(this.$tableGraphicsLayer);
            final GraphicsLayer graphicsLayer = this.$tableGraphicsLayer;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$RenderTable$3$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj4) {
                        return StreamingMarkdownTextKt.AnonymousClass3.invoke$lambda$3$lambda$2(graphicsLayer, (ContentDrawScope) obj4);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            Modifier modifierHorizontalScroll$default = ScrollKt.horizontalScroll$default(DrawModifierKt.drawWithContent(modifier, (Function1) objRememberedValue), this.$tableHScroll, false, (FlingBehavior) null, false, 14, (Object) null);
            MdColors mdColors = this.$colors;
            List<List<String>> list = this.$allRows;
            int i6 = this.$colCount;
            MdBlock.Table table = this.$block;
            Function1<Float, Unit> function1 = this.$naturalWidthSink;
            ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierHorizontalScroll$default);
            String str6 = "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo";
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            String str7 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer2.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composer3 = Updater.constructor-impl(composer);
            Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer3, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer3.getInserting() || !Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(iHashCode))) {
                composer3.updateRememberedValue(Integer.valueOf(iHashCode));
                composer3.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
            }
            Updater.set-impl(composer3, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 218089879, "C*3744@182599L7,3751@183069L12,3756@183458L7,3757@183518L22,3758@183569L956,3780@184873L561,3797@185845L55,3867@190434L6368,3798@185936L10866:StreamingMarkdownText.kt#6dln9g");
            long jM563getTableBorder0d7_KjU = mdColors.m563getTableBorder0d7_KjU();
            CompositionLocal localDensity2 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composer2.consume(localDensity2);
            ComposerKt.sourceInformationMarkerEnd(composer);
            float f4 = ((Density) objConsume2).toPx-0680j_4(Dp.constructor-impl(f3));
            int size = list.size();
            long j = jM563getTableBorder0d7_KjU;
            long baseFontSize = StreamingMarkdownTextKt.getBaseFontSize(composer2, 0);
            CompositionLocal localDensity3 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = composer2.consume(localDensity3);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Density density = (Density) objConsume3;
            TextMeasurer textMeasurerRememberTextMeasurer = TextMeasurerHelperKt.rememberTextMeasurer(0, composer2, 0, 1);
            composer2.startReplaceGroup(-1378416992);
            ComposerKt.sourceInformation(composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            boolean zChanged = composer2.changed(list) | composer2.changed(i6) | composer2.changed(baseFontSize) | composer2.changed(density);
            Object objRememberedValue2 = composer.rememberedValue();
            String str8 = "C72@3469L9:Box.kt#2w3rfo";
            String str9 = "";
            if (zChanged || objRememberedValue2 == Composer.Companion.getEmpty()) {
                float[] fArr = new float[i6];
                int i7 = 0;
                while (i7 < i6) {
                    Iterator<T> it3 = list.iterator();
                    String str10 = str7;
                    float fMax = 0.0f;
                    int i8 = 0;
                    while (it3.hasNext()) {
                        i8++;
                        f4 = f4;
                        List list2 = (List) it3.next();
                        str9 = str9;
                        MarkdownParseCaches markdownParseCaches = MarkdownParseCaches.INSTANCE;
                        if (i7 >= 0) {
                            i5 = i5;
                            z = i7 < list2.size();
                            if (z) {
                                obj = list2.get(i7);
                            } else {
                                obj = str9;
                            }
                            strLongestUnbreakableRun = TableColumnPlanner.INSTANCE.longestUnbreakableRun(markdownParseCaches.inline((String) obj, mdColors).getText());
                            if (strLongestUnbreakableRun != null) {
                                if (i8 == 0 || table.getHeaders().isEmpty()) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                if (z2) {
                                    semiBold = FontWeight.Companion.getSemiBold();
                                } else {
                                    semiBold = null;
                                }
                                fMax = Math.max(fMax, density.toDp-u2uoSUM((int) (TextMeasurer.measure-wNUYSr0$default(textMeasurerRememberTextMeasurer, strLongestUnbreakableRun, new TextStyle(0L, baseFontSize, semiBold, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (DefaultConstructorMarker) null), 0, false, 1, 0L, (LayoutDirection) null, (Density) null, (FontFamily.Resolver) null, false, 996, (Object) null).getSize-YbymL2g() >> 32)) + 16.0f + 4.0f);
                                textMeasurerRememberTextMeasurer = textMeasurerRememberTextMeasurer;
                            }
                        } else {
                            i5 = i5;
                        }
                        if (z) {
                            obj = list2.get(i7);
                        } else {
                            obj = str9;
                        }
                        strLongestUnbreakableRun = TableColumnPlanner.INSTANCE.longestUnbreakableRun(markdownParseCaches.inline((String) obj, mdColors).getText());
                        if (strLongestUnbreakableRun != null) {
                            if (i8 == 0) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                semiBold = FontWeight.Companion.getSemiBold();
                            } else {
                                semiBold = null;
                            }
                            fMax = Math.max(fMax, density.toDp-u2uoSUM((int) (TextMeasurer.measure-wNUYSr0$default(textMeasurerRememberTextMeasurer, strLongestUnbreakableRun, new TextStyle(0L, baseFontSize, semiBold, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (DefaultConstructorMarker) null), 0, false, 1, 0L, (LayoutDirection) null, (Density) null, (FontFamily.Resolver) null, false, 996, (Object) null).getSize-YbymL2g() >> 32)) + 16.0f + 4.0f);
                            textMeasurerRememberTextMeasurer = textMeasurerRememberTextMeasurer;
                        }
                    }
                    fArr[i7] = fMax;
                    i7++;
                    str7 = str10;
                    i5 = i5;
                }
                str = str9;
                str2 = str7;
                i2 = i5;
                f = f4;
                composer2.updateRememberedValue(fArr);
                obj2 = fArr;
            } else {
                str = "";
                str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                i2 = i5;
                f = f4;
                obj2 = objRememberedValue2;
            }
            float[] fArr2 = (float[]) obj2;
            composer.endReplaceGroup();
            composer2.startReplaceGroup(-1378375659);
            ComposerKt.sourceInformation(composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            boolean zChanged2 = composer2.changed(list) | composer2.changed(i6) | composer2.changed(baseFontSize) | composer2.changed(density);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue3 == Composer.Companion.getEmpty()) {
                obj3 = objRememberedValue3;
                float[] fArr3 = new float[i6];
                int i9 = 0;
                while (i9 < i6) {
                    float fMax2 = 0.0f;
                    for (Iterator<List<String>> it4 = list.iterator(); it4.hasNext(); it4 = it) {
                        List<String> next = it4.next();
                        MarkdownParseCaches markdownParseCaches2 = MarkdownParseCaches.INSTANCE;
                        if (i9 >= 0) {
                            it = it4;
                            z3 = i9 < next.size();
                            if (z3) {
                                str3 = next.get(i9);
                            } else {
                                str3 = str;
                            }
                            it2 = markdownParseCaches2.mathLatex(str3).iterator();
                            while (it2.hasNext()) {
                                fMax2 = Math.max(fMax2, density.toDp-GaN1DYA(((TextUnit) StreamingMarkdownTextKt.m733estimateInlineMathSizempE4wyQ(it2.next(), baseFontSize).getFirst()).unbox-impl()) + 16.0f);
                            }
                        } else {
                            it = it4;
                        }
                        if (z3) {
                            str3 = next.get(i9);
                        } else {
                            str3 = str;
                        }
                        it2 = markdownParseCaches2.mathLatex(str3).iterator();
                        while (it2.hasNext()) {
                            fMax2 = Math.max(fMax2, density.toDp-GaN1DYA(((TextUnit) StreamingMarkdownTextKt.m733estimateInlineMathSizempE4wyQ(it2.next(), baseFontSize).getFirst()).unbox-impl()) + 16.0f);
                        }
                    }
                    fArr3[i9] = fMax2;
                    i9++;
                }
                composer2.updateRememberedValue(fArr3);
                obj3 = fArr3;
            }
            obj3 = objRememberedValue3;
            float[] fArr4 = (float[]) obj3;
            composer.endReplaceGroup();
            List<String> headers = table.getHeaders();
            composer2.startReplaceGroup(-1378345061);
            ComposerKt.sourceInformation(composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            boolean zChanged3 = composer2.changed(headers) | composer2.changed(i6);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChanged3 || objRememberedValue4 == Composer.Companion.getEmpty()) {
                objRememberedValue4 = new TableWidthFloor();
                composer2.updateRememberedValue(objRememberedValue4);
            }
            TableWidthFloor tableWidthFloor = (TableWidthFloor) objRememberedValue4;
            composer.endReplaceGroup();
            composer2.startReplaceGroup(-1378191900);
            ComposerKt.sourceInformation(composer2, "CC(remember):StreamingMarkdownText.kt#9igjgp");
            int i10 = i2;
            boolean zChangedInstance2 = composer2.changedInstance(list) | composer2.changed(i10) | composer2.changed(i6) | composer2.changed(function1) | composer2.changedInstance(fArr2) | composer2.changedInstance(fArr4) | composer2.changedInstance(tableWidthFloor);
            StreamingMarkdownTextKt$RenderTable$3$2$2$1 streamingMarkdownTextKt$RenderTable$3$2$2$1RememberedValue = composer.rememberedValue();
            if (zChangedInstance2 || streamingMarkdownTextKt$RenderTable$3$2$2$1RememberedValue == Composer.Companion.getEmpty()) {
                str4 = str2;
                streamingMarkdownTextKt$RenderTable$3$2$2$1RememberedValue = new StreamingMarkdownTextKt$RenderTable$3$2$2$1(list, i10, i6, function1, tableWidthFloor, fArr2, fArr4);
                composer2.updateRememberedValue(streamingMarkdownTextKt$RenderTable$3$2$2$1RememberedValue);
            } else {
                str4 = str2;
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) streamingMarkdownTextKt$RenderTable$3$2$2$1RememberedValue;
            composer.endReplaceGroup();
            String str11 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str11);
            Modifier modifier2 = Modifier.Companion;
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifier2);
            Function0 constructor2 = ComposeUiNode.Companion.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str4);
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer2.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer composer4 = Updater.constructor-impl(composer);
            Updater.set-impl(composer4, measurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer4, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer4.getInserting() || !Intrinsics.areEqual(composer4.rememberedValue(), Integer.valueOf(iHashCode2))) {
                composer4.updateRememberedValue(Integer.valueOf(iHashCode2));
                composer4.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash2);
            }
            Updater.set-impl(composer4, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1632453464, "C:StreamingMarkdownText.kt#6dln9g");
            composer2.startReplaceGroup(2130869771);
            String str12 = str;
            ComposerKt.sourceInformation(composer2, str12);
            Iterator<T> it5 = list.iterator();
            int i11 = 0;
            while (it5.hasNext()) {
                int i12 = i11 + 1;
                List list3 = (List) it5.next();
                boolean z4 = i11 == 0 && !table.getHeaders().isEmpty();
                boolean z5 = true;
                boolean z6 = i11 == size + (-1);
                composer2.startReplaceGroup(2130876387);
                ComposerKt.sourceInformation(composer2, "*3809@186632L1320,3806@186426L3942");
                int i13 = 0;
                while (i13 < i6) {
                    boolean z7 = i13 == i6 + (-1) ? z5 : false;
                    List<MdTableAlign> alignments = table.getAlignments();
                    MdTableAlign mdTableAlign = (i13 < 0 || i13 >= alignments.size()) ? false : z5 ? alignments.get(i13) : MdTableAlign.START;
                    Modifier.Companion companion = Modifier.Companion;
                    Modifier modifier3 = Modifier.Companion;
                    Modifier modifierThen = companion.then(z4 ? BackgroundKt.background-bw27NRU$default(modifier3, mdColors.m564getTableHeaderBg0d7_KjU(), (Shape) null, 2, (Object) null) : modifier3);
                    composer2.startReplaceGroup(2130887403);
                    ComposerKt.sourceInformation(composer2, str5);
                    final boolean z8 = z6;
                    final long j2 = j;
                    final float f5 = f;
                    String str13 = str12;
                    boolean zChanged4 = composer2.changed(z7) | composer2.changed(j2) | composer2.changed(f5) | composer2.changed(z8);
                    int i14 = i6;
                    Object objRememberedValue5 = composer.rememberedValue();
                    if (zChanged4 || objRememberedValue5 == Composer.Companion.getEmpty()) {
                        final boolean z9 = z7;
                        objRememberedValue5 = new Function1() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$RenderTable$3$$ExternalSyntheticLambda2
                            public final Object invoke(Object obj4) {
                                return StreamingMarkdownTextKt.AnonymousClass3.invoke$lambda$19$lambda$17$lambda$14$lambda$13(z9, j2, f5, z8, (DrawScope) obj4);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue5);
                    }
                    composer.endReplaceGroup();
                    Modifier modifier4 = PaddingKt.padding-VpY3zN4(DrawModifierKt.drawBehind(modifierThen, (Function1) objRememberedValue5), Dp.constructor-impl(8.0f), Dp.constructor-impl(8));
                    switch (WhenMappings.$EnumSwitchMapping$0[mdTableAlign.ordinal()]) {
                        case SendReturnMode.PREF_SEND /* 1 */:
                            topCenter = Alignment.Companion.getTopCenter();
                            break;
                        case 2:
                            topCenter = Alignment.Companion.getTopEnd();
                            break;
                        case 3:
                            topCenter = Alignment.Companion.getTopStart();
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, str6);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(topCenter, false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str11);
                    int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifier4);
                    String str14 = str11;
                    Function0 constructor3 = ComposeUiNode.Companion.getConstructor();
                    String str15 = str5;
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str4);
                    if (!(composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer.startReusableNode();
                    if (composer.getInserting()) {
                        composer2.createNode(constructor3);
                    } else {
                        composer.useNode();
                    }
                    Composer composer5 = Updater.constructor-impl(composer);
                    Updater.set-impl(composer5, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer5, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (composer5.getInserting() || !Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(iHashCode3))) {
                        composer5.updateRememberedValue(Integer.valueOf(iHashCode3));
                        composer5.apply(Integer.valueOf(iHashCode3), setCompositeKeyHash3);
                    }
                    Updater.set-impl(composer5, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                    String str16 = str8;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, str16);
                    BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1576093522, "C3848@189304L81,3843@188963L1379:StreamingMarkdownText.kt#6dln9g");
                    String str17 = (String) (i13 >= 0 && i13 < list3.size() ? list3.get(i13) : str13);
                    AnnotatedString annotatedStringInline = MarkdownParseCaches.INSTANCE.inline(str17, mdColors);
                    FontWeight semiBold2 = z4 ? FontWeight.Companion.getSemiBold() : null;
                    long jM565getText0d7_KjU = mdColors.m565getText0d7_KjU();
                    long j3 = baseFontSize;
                    Map mapM735rememberKatexInlineContent_uKBug = StreamingMarkdownTextKt.m735rememberKatexInlineContent_uKBug(j3, MarkdownParseCaches.INSTANCE.mathLatex(str17), composer2, 0);
                    switch (WhenMappings.$EnumSwitchMapping$0[mdTableAlign.ordinal()]) {
                        case SendReturnMode.PREF_SEND /* 1 */:
                            i3 = TextAlign.Companion.getCenter-e0LSkKk();
                            break;
                        case 2:
                            i3 = TextAlign.Companion.getEnd-e0LSkKk();
                            break;
                        case 3:
                            i3 = TextAlign.Companion.getStart-e0LSkKk();
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    composer2 = composer;
                    StreamingMarkdownTextKt.m726MdTextPe0auvc(annotatedStringInline, null, j3, 0L, semiBold2, jM565getText0d7_KjU, 0, 0, mapM735rememberKatexInlineContent_uKBug, true, TextAlign.box-impl(i3), composer2, 805306368, 0, 202);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    i13++;
                    f = f5;
                    j = j2;
                    mdColors = mdColors;
                    str8 = str16;
                    z6 = z8;
                    list3 = list3;
                    i6 = i14;
                    str11 = str14;
                    baseFontSize = j3;
                    str6 = str6;
                    z5 = true;
                    str12 = str13;
                    str5 = str15;
                }
                composer.endReplaceGroup();
                composer2 = composer;
                i11 = i12;
                baseFontSize = baseFontSize;
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(GraphicsLayer $tableGraphicsLayer, final ContentDrawScope $this$drawWithContent) {
            Intrinsics.checkNotNullParameter($this$drawWithContent, "$this$drawWithContent");
            DrawScope.record-JVtK1S4$default((DrawScope) $this$drawWithContent, $tableGraphicsLayer, 0L, new Function1() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$RenderTable$3$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return StreamingMarkdownTextKt.AnonymousClass3.invoke$lambda$3$lambda$2$lambda$1($this$drawWithContent, (DrawScope) obj);
                }
            }, 1, (Object) null);
            GraphicsLayerKt.drawLayer((DrawScope) $this$drawWithContent, $tableGraphicsLayer);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2$lambda$1(ContentDrawScope $this_drawWithContent, DrawScope $this$record) {
            Intrinsics.checkNotNullParameter($this$record, "$this$record");
            $this_drawWithContent.drawContent();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$19$lambda$17$lambda$14$lambda$13(boolean $isLastCol, long $lineColor, float $lineStrokePx, boolean $isLastRow, DrawScope $this$drawBehind) {
            Intrinsics.checkNotNullParameter($this$drawBehind, "$this$drawBehind");
            if (!$isLastCol) {
                long arg0$iv = $this$drawBehind.getSize-NH-jbRc();
                int bits$iv$iv$iv = (int) (arg0$iv >> 32);
                float f = 2;
                float x$iv = Float.intBitsToFloat(bits$iv$iv$iv) - ($lineStrokePx / f);
                long v1$iv$iv = Float.floatToRawIntBits(x$iv);
                long v2$iv$iv = Float.floatToRawIntBits(0.0f);
                long j = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
                long arg0$iv2 = $this$drawBehind.getSize-NH-jbRc();
                int bits$iv$iv$iv2 = (int) (arg0$iv2 >> 32);
                float x$iv2 = Float.intBitsToFloat(bits$iv$iv$iv2) - ($lineStrokePx / f);
                long arg0$iv3 = $this$drawBehind.getSize-NH-jbRc();
                int bits$iv$iv$iv3 = (int) (arg0$iv3 & 4294967295L);
                float y$iv = Float.intBitsToFloat(bits$iv$iv$iv3);
                long v1$iv$iv2 = Float.floatToRawIntBits(x$iv2);
                long v2$iv$iv2 = Float.floatToRawIntBits(y$iv);
                DrawScope.drawLine-NGM6Ib0$default($this$drawBehind, $lineColor, j, Offset.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)), $lineStrokePx, 0, (PathEffect) null, 0.0f, (ColorFilter) null, 0, 496, (Object) null);
            }
            if (!$isLastRow) {
                long arg0$iv4 = $this$drawBehind.getSize-NH-jbRc();
                int bits$iv$iv$iv4 = (int) (arg0$iv4 & 4294967295L);
                float f2 = (float) 2;
                float y$iv2 = Float.intBitsToFloat(bits$iv$iv$iv4) - ($lineStrokePx / f2);
                long v1$iv$iv3 = Float.floatToRawIntBits(0.0f);
                long v2$iv$iv3 = Float.floatToRawIntBits(y$iv2);
                long j2 = Offset.constructor-impl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L));
                long arg0$iv5 = $this$drawBehind.getSize-NH-jbRc();
                int bits$iv$iv$iv5 = (int) (arg0$iv5 >> 32);
                float x$iv3 = Float.intBitsToFloat(bits$iv$iv$iv5);
                long arg0$iv6 = $this$drawBehind.getSize-NH-jbRc();
                int bits$iv$iv$iv6 = (int) (arg0$iv6 & 4294967295L);
                float y$iv3 = Float.intBitsToFloat(bits$iv$iv$iv6) - ($lineStrokePx / f2);
                long v1$iv$iv4 = Float.floatToRawIntBits(x$iv3);
                long v2$iv$iv4 = Float.floatToRawIntBits(y$iv3);
                DrawScope.drawLine-NGM6Ib0$default($this$drawBehind, $lineColor, j2, Offset.constructor-impl((v1$iv$iv4 << 32) | (v2$iv$iv4 & 4294967295L)), $lineStrokePx, 0, (PathEffect) null, 0.0f, (ColorFilter) null, 0, 496, (Object) null);
            }
            return Unit.INSTANCE;
        }
    }

    public static final int safeInlineSplitOffset(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        int limit = text.length() - 256;
        if (limit > 0) {
            boolean boldUnder = false;
            boolean strike = false;
            boolean inLabel = false;
            boolean inUrl = false;
            int lastSafeNewlineEnd = 0;
            int i = 0;
            boolean boldStar = false;
            while (i < limit) {
                char c = text.charAt(i);
                if (c == '\\' && i + 1 < text.length()) {
                    i += 2;
                } else if (c == '`') {
                    int close = findInlineCodeClose(text, i + 1);
                    i = close != -1 ? close + 1 : i + 1;
                } else {
                    if (StringsKt.startsWith$default(text, "~~", i, false, 4, (Object) null)) {
                        strike = strike ? false : true;
                        i += 2;
                    } else if (StringsKt.startsWith$default(text, "**", i, false, 4, (Object) null)) {
                        boldStar = boldStar ? false : true;
                        i += 2;
                    } else if (StringsKt.startsWith$default(text, "__", i, false, 4, (Object) null)) {
                        boldUnder = boldUnder ? false : true;
                        i += 2;
                    } else if (inLabel && StringsKt.startsWith$default(text, "](", i, false, 4, (Object) null)) {
                        inLabel = false;
                        inUrl = true;
                        i += 2;
                    } else if (c == '[') {
                        inLabel = true;
                        i++;
                    } else if (c == ']' && inLabel) {
                        inLabel = false;
                        i++;
                    } else if (c == ')' && inUrl) {
                        inUrl = false;
                        i++;
                    } else if (c == '\n') {
                        if (!boldStar && !boldUnder && !strike && !inLabel && !inUrl) {
                            lastSafeNewlineEnd = i + 1;
                        }
                        i++;
                    } else {
                        i++;
                    }
                }
            }
            return lastSafeNewlineEnd;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AnnotatedString parseInline(String text, MdColors colors) throws Throwable {
        char c;
        Object obj;
        int i;
        boolean z;
        char c2;
        InlineHtmlTags.LazyPairs it;
        String str = "\u2006";
        int $i$f$buildAnnotatedString = 0;
        int i2 = 0;
        boolean z2 = true;
        AnnotatedString.Builder $this$parseInline_u24lambda_u24260 = new AnnotatedString.Builder(0, 1, (DefaultConstructorMarker) null);
        int i3 = 0;
        InlineHtmlTags.LazyPairs lazyPairs = null;
        int i4 = 0;
        while (i4 < text.length()) {
            int i5 = i4;
            if (StringsKt.startsWith$default(text, "\\(", i4, false, 4, (Object) null)) {
                int end = StringsKt.indexOf$default(text, "\\)", i5 + 2, false, 4, (Object) null);
                if (end != -1) {
                    String strSubstring = text.substring(i5 + 2, end);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    String strKatexInlineTagFor = katexInlineTagFor(strSubstring);
                    String strSubstring2 = text.substring(i5 + 2, end);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    InlineTextContentKt.appendInlineContent($this$parseInline_u24lambda_u24260, strKatexInlineTagFor, strSubstring2);
                    int i6 = end + 2;
                    Unit unit = Unit.INSTANCE;
                    str = str;
                    i4 = i6;
                    $i$f$buildAnnotatedString = $i$f$buildAnnotatedString;
                    $this$parseInline_u24lambda_u24260 = $this$parseInline_u24lambda_u24260;
                    z = z2;
                    i3 = i3;
                    obj = null;
                    i = i2;
                } else {
                    $this$parseInline_u24lambda_u24260.append(text.charAt(i5));
                    i4 = i5 + 1;
                    Integer.valueOf(i5);
                    str = str;
                    $i$f$buildAnnotatedString = $i$f$buildAnnotatedString;
                    $this$parseInline_u24lambda_u24260 = $this$parseInline_u24lambda_u24260;
                    z = z2;
                    i3 = i3;
                    obj = null;
                    i = i2;
                }
            } else if (text.charAt(i5) == '\\' && i5 + 1 < text.length()) {
                $this$parseInline_u24lambda_u24260.append(text.charAt(i5 + 1));
                i4 = i5 + 2;
                Unit unit2 = Unit.INSTANCE;
                str = str;
                $i$f$buildAnnotatedString = $i$f$buildAnnotatedString;
                $this$parseInline_u24lambda_u24260 = $this$parseInline_u24lambda_u24260;
                z = z2;
                i3 = i3;
                obj = null;
                i = i2;
            } else if (StringsKt.startsWith$default(text, "![", i5, false, 4, (Object) null)) {
                int cb = StringsKt.indexOf$default(text, ']', i5 + 2, false, 4, (Object) null);
                if (cb != -1 && cb + 1 < text.length() && text.charAt(cb + 1) == '(') {
                    int cp = StringsKt.indexOf$default(text, ')', cb + 2, false, 4, (Object) null);
                    if (cp != -1) {
                        String strSubstring3 = text.substring(i5 + 2, cb);
                        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                        String str2 = strSubstring3;
                        if (str2.length() == 0) {
                            str2 = "image";
                        }
                        String alt = str2;
                        SpanStyle style$iv = new SpanStyle(colors.m562getLink0d7_KjU(), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65534, (DefaultConstructorMarker) null);
                        int index$iv = $this$parseInline_u24lambda_u24260.pushStyle(style$iv);
                        try {
                            try {
                                $this$parseInline_u24lambda_u24260.append("[" + alt + "]");
                                Unit unit3 = Unit.INSTANCE;
                                $this$parseInline_u24lambda_u24260.pop(index$iv);
                                int i7 = cp + 1;
                                Unit unit4 = Unit.INSTANCE;
                                str = str;
                                i4 = i7;
                                $i$f$buildAnnotatedString = $i$f$buildAnnotatedString;
                                $this$parseInline_u24lambda_u24260 = $this$parseInline_u24lambda_u24260;
                                i3 = i3;
                                obj = null;
                                i = 0;
                                z = true;
                            } catch (Throwable th) {
                                th = th;
                                $this$parseInline_u24lambda_u24260.pop(index$iv);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } else {
                        $this$parseInline_u24lambda_u24260.append(text.charAt(i5));
                        i4 = i5 + 1;
                        Integer.valueOf(i5);
                        str = str;
                        $i$f$buildAnnotatedString = $i$f$buildAnnotatedString;
                        $this$parseInline_u24lambda_u24260 = $this$parseInline_u24lambda_u24260;
                        i3 = i3;
                        obj = null;
                        i = 0;
                        z = true;
                    }
                } else {
                    $this$parseInline_u24lambda_u24260.append(text.charAt(i5));
                    i4 = i5 + 1;
                    Integer.valueOf(i5);
                    str = str;
                    $i$f$buildAnnotatedString = $i$f$buildAnnotatedString;
                    $this$parseInline_u24lambda_u24260 = $this$parseInline_u24lambda_u24260;
                    i3 = i3;
                    obj = null;
                    i = 0;
                    z = true;
                }
            } else if (StringsKt.startsWith$default(text, "***", i5, false, 4, (Object) null)) {
                int end2 = StringsKt.indexOf$default(text, "***", i5 + 3, false, 4, (Object) null);
                if (end2 != -1) {
                    SpanStyle style$iv2 = new SpanStyle(0L, 0L, FontWeight.Companion.getBold(), FontStyle.box-impl(FontStyle.Companion.getItalic-_-LCdwA()), (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65523, (DefaultConstructorMarker) null);
                    int index$iv2 = $this$parseInline_u24lambda_u24260.pushStyle(style$iv2);
                    try {
                        String strSubstring4 = text.substring(i5 + 3, end2);
                        Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                        appendRecursive($this$parseInline_u24lambda_u24260, strSubstring4, colors);
                        Unit unit5 = Unit.INSTANCE;
                        $this$parseInline_u24lambda_u24260.pop(index$iv2);
                        int i8 = end2 + 3;
                        Unit unit6 = Unit.INSTANCE;
                        str = str;
                        i4 = i8;
                        $i$f$buildAnnotatedString = $i$f$buildAnnotatedString;
                        $this$parseInline_u24lambda_u24260 = $this$parseInline_u24lambda_u24260;
                        i3 = i3;
                        obj = null;
                        i = 0;
                        z = true;
                    } catch (Throwable th3) {
                        $this$parseInline_u24lambda_u24260.pop(index$iv2);
                        throw th3;
                    }
                } else {
                    $this$parseInline_u24lambda_u24260.append(text.charAt(i5));
                    i4 = i5 + 1;
                    Integer.valueOf(i5);
                    str = str;
                    $i$f$buildAnnotatedString = $i$f$buildAnnotatedString;
                    $this$parseInline_u24lambda_u24260 = $this$parseInline_u24lambda_u24260;
                    i3 = i3;
                    obj = null;
                    i = 0;
                    z = true;
                }
            } else if (StringsKt.startsWith$default(text, "**", i5, false, 4, (Object) null)) {
                int end3 = StringsKt.indexOf$default(text, "**", i5 + 2, false, 4, (Object) null);
                if (end3 != -1) {
                    SpanStyle style$iv3 = new SpanStyle(0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65531, (DefaultConstructorMarker) null);
                    int index$iv3 = $this$parseInline_u24lambda_u24260.pushStyle(style$iv3);
                    try {
                        String strSubstring5 = text.substring(i5 + 2, end3);
                        Intrinsics.checkNotNullExpressionValue(strSubstring5, "substring(...)");
                        appendRecursive($this$parseInline_u24lambda_u24260, strSubstring5, colors);
                        Unit unit7 = Unit.INSTANCE;
                        $this$parseInline_u24lambda_u24260.pop(index$iv3);
                        int i9 = end3 + 2;
                        Unit unit8 = Unit.INSTANCE;
                        str = str;
                        i4 = i9;
                        $i$f$buildAnnotatedString = $i$f$buildAnnotatedString;
                        $this$parseInline_u24lambda_u24260 = $this$parseInline_u24lambda_u24260;
                        i3 = i3;
                        obj = null;
                        i = 0;
                        z = true;
                    } catch (Throwable th4) {
                        $this$parseInline_u24lambda_u24260.pop(index$iv3);
                        throw th4;
                    }
                } else {
                    $this$parseInline_u24lambda_u24260.append(text.charAt(i5));
                    i4 = i5 + 1;
                    Integer.valueOf(i5);
                    str = str;
                    $i$f$buildAnnotatedString = $i$f$buildAnnotatedString;
                    $this$parseInline_u24lambda_u24260 = $this$parseInline_u24lambda_u24260;
                    i3 = i3;
                    obj = null;
                    i = 0;
                    z = true;
                }
            } else if (StringsKt.startsWith$default(text, "__", i5, false, 4, (Object) null)) {
                int end4 = StringsKt.indexOf$default(text, "__", i5 + 2, false, 4, (Object) null);
                if (end4 != -1) {
                    SpanStyle style$iv4 = new SpanStyle(0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65531, (DefaultConstructorMarker) null);
                    int index$iv4 = $this$parseInline_u24lambda_u24260.pushStyle(style$iv4);
                    try {
                        String strSubstring6 = text.substring(i5 + 2, end4);
                        Intrinsics.checkNotNullExpressionValue(strSubstring6, "substring(...)");
                        appendRecursive($this$parseInline_u24lambda_u24260, strSubstring6, colors);
                        Unit unit9 = Unit.INSTANCE;
                        $this$parseInline_u24lambda_u24260.pop(index$iv4);
                        int i10 = end4 + 2;
                        Unit unit10 = Unit.INSTANCE;
                        str = str;
                        i4 = i10;
                        $i$f$buildAnnotatedString = $i$f$buildAnnotatedString;
                        $this$parseInline_u24lambda_u24260 = $this$parseInline_u24lambda_u24260;
                        i3 = i3;
                        obj = null;
                        i = 0;
                        z = true;
                    } catch (Throwable th5) {
                        $this$parseInline_u24lambda_u24260.pop(index$iv4);
                        throw th5;
                    }
                } else {
                    $this$parseInline_u24lambda_u24260.append(text.charAt(i5));
                    i4 = i5 + 1;
                    Integer.valueOf(i5);
                    str = str;
                    $i$f$buildAnnotatedString = $i$f$buildAnnotatedString;
                    $this$parseInline_u24lambda_u24260 = $this$parseInline_u24lambda_u24260;
                    i3 = i3;
                    obj = null;
                    i = 0;
                    z = true;
                }
            } else if (StringsKt.startsWith$default(text, "~~", i5, false, 4, (Object) null)) {
                int end5 = StringsKt.indexOf$default(text, "~~", i5 + 2, false, 4, (Object) null);
                if (end5 != -1) {
                    SpanStyle style$iv5 = new SpanStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, TextDecoration.Companion.getLineThrough(), (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 61439, (DefaultConstructorMarker) null);
                    int index$iv5 = $this$parseInline_u24lambda_u24260.pushStyle(style$iv5);
                    try {
                        String strSubstring7 = text.substring(i5 + 2, end5);
                        Intrinsics.checkNotNullExpressionValue(strSubstring7, "substring(...)");
                        appendRecursive($this$parseInline_u24lambda_u24260, strSubstring7, colors);
                        Unit unit11 = Unit.INSTANCE;
                        $this$parseInline_u24lambda_u24260.pop(index$iv5);
                        int i11 = end5 + 2;
                        Unit unit12 = Unit.INSTANCE;
                        str = str;
                        i4 = i11;
                        $i$f$buildAnnotatedString = $i$f$buildAnnotatedString;
                        $this$parseInline_u24lambda_u24260 = $this$parseInline_u24lambda_u24260;
                        i3 = i3;
                        obj = null;
                        i = 0;
                        z = true;
                    } catch (Throwable th6) {
                        $this$parseInline_u24lambda_u24260.pop(index$iv5);
                        throw th6;
                    }
                } else {
                    $this$parseInline_u24lambda_u24260.append(text.charAt(i5));
                    i4 = i5 + 1;
                    Integer.valueOf(i5);
                    str = str;
                    $i$f$buildAnnotatedString = $i$f$buildAnnotatedString;
                    $this$parseInline_u24lambda_u24260 = $this$parseInline_u24lambda_u24260;
                    i3 = i3;
                    obj = null;
                    i = 0;
                    z = true;
                }
            } else if (StringsKt.startsWith$default(text, "```", i5, false, 4, (Object) null)) {
                $this$parseInline_u24lambda_u24260.append("```");
                i4 = i5 + 3;
                Unit unit13 = Unit.INSTANCE;
                str = str;
                $i$f$buildAnnotatedString = $i$f$buildAnnotatedString;
                $this$parseInline_u24lambda_u24260 = $this$parseInline_u24lambda_u24260;
                i3 = i3;
                obj = null;
                i = 0;
                z = true;
            } else if (text.charAt(i5) == '$' && i5 + 1 < text.length() && text.charAt(i5 + 1) != '$' && text.charAt(i5 + 1) != ' ') {
                int end6 = findInlineMathClose(text, i5 + 1);
                if (end6 != -1) {
                    String latex = text.substring(i5 + 1, end6);
                    Intrinsics.checkNotNullExpressionValue(latex, "substring(...)");
                    if (looksLikeMath(latex) && !isTablePipeArtifact(latex)) {
                        InlineTextContentKt.appendInlineContent($this$parseInline_u24lambda_u24260, katexInlineTagFor(latex), latex);
                        int i12 = end6 + 1;
                        Unit unit14 = Unit.INSTANCE;
                        str = str;
                        i4 = i12;
                        $i$f$buildAnnotatedString = $i$f$buildAnnotatedString;
                        $this$parseInline_u24lambda_u24260 = $this$parseInline_u24lambda_u24260;
                        i3 = i3;
                        obj = null;
                        i = 0;
                        z = true;
                    } else {
                        $this$parseInline_u24lambda_u24260.append(text.charAt(i5));
                        i4 = i5 + 1;
                        Integer.valueOf(i5);
                        str = str;
                        $i$f$buildAnnotatedString = $i$f$buildAnnotatedString;
                        $this$parseInline_u24lambda_u24260 = $this$parseInline_u24lambda_u24260;
                        i3 = i3;
                        obj = null;
                        i = 0;
                        z = true;
                    }
                } else {
                    $this$parseInline_u24lambda_u24260.append(text.charAt(i5));
                    i4 = i5 + 1;
                    Integer.valueOf(i5);
                    str = str;
                    $i$f$buildAnnotatedString = $i$f$buildAnnotatedString;
                    $this$parseInline_u24lambda_u24260 = $this$parseInline_u24lambda_u24260;
                    i3 = i3;
                    obj = null;
                    i = 0;
                    z = true;
                }
            } else if (text.charAt(i5) == '`') {
                int end7 = findInlineCodeClose(text, i5 + 1);
                if (end7 != -1) {
                    SpanStyle codeStyle = new SpanStyle(colors.m561getInlineCodeText0d7_KjU(), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.Companion.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65502, (DefaultConstructorMarker) null);
                    int index$iv6 = $this$parseInline_u24lambda_u24260.pushStyle(codeStyle);
                    try {
                        $this$parseInline_u24lambda_u24260.append(str);
                        Unit unit15 = Unit.INSTANCE;
                        $this$parseInline_u24lambda_u24260.pop(index$iv6);
                        int annStart = $this$parseInline_u24lambda_u24260.getLength();
                        int index$iv7 = $this$parseInline_u24lambda_u24260.pushStyle(codeStyle);
                        int $i$f$withStyle = i5 + 1;
                        try {
                            String strSubstring8 = text.substring($i$f$withStyle, end7);
                            Intrinsics.checkNotNullExpressionValue(strSubstring8, "substring(...)");
                            $this$parseInline_u24lambda_u24260.append(strSubstring8);
                            Unit unit16 = Unit.INSTANCE;
                            $this$parseInline_u24lambda_u24260.pop(index$iv7);
                            int annEnd = $this$parseInline_u24lambda_u24260.getLength();
                            int index$iv8 = $this$parseInline_u24lambda_u24260.pushStyle(codeStyle);
                            try {
                                $this$parseInline_u24lambda_u24260.append(str);
                                Unit unit17 = Unit.INSTANCE;
                                $this$parseInline_u24lambda_u24260.pop(index$iv8);
                                $this$parseInline_u24lambda_u24260.addStringAnnotation("inline_code", "", annStart, annEnd);
                                int i13 = end7 + 1;
                                Unit unit18 = Unit.INSTANCE;
                                str = str;
                                i4 = i13;
                                $i$f$buildAnnotatedString = $i$f$buildAnnotatedString;
                                $this$parseInline_u24lambda_u24260 = $this$parseInline_u24lambda_u24260;
                                i3 = i3;
                                obj = null;
                                i = 0;
                                z = true;
                            } catch (Throwable th7) {
                                $this$parseInline_u24lambda_u24260.pop(index$iv8);
                                throw th7;
                            }
                        } catch (Throwable th8) {
                            $this$parseInline_u24lambda_u24260.pop(index$iv7);
                            throw th8;
                        }
                    } catch (Throwable th9) {
                        $this$parseInline_u24lambda_u24260.pop(index$iv6);
                        throw th9;
                    }
                } else {
                    $this$parseInline_u24lambda_u24260.append(text.charAt(i5));
                    i4 = i5 + 1;
                    Integer.valueOf(i5);
                    str = str;
                    $i$f$buildAnnotatedString = $i$f$buildAnnotatedString;
                    $this$parseInline_u24lambda_u24260 = $this$parseInline_u24lambda_u24260;
                    i3 = i3;
                    obj = null;
                    i = 0;
                    z = true;
                }
            } else {
                if (text.charAt(i5) == '[') {
                    z = true;
                    if (StringsKt.startsWith$default(text, "![", i5 - RangesKt.coerceAtLeast(1, 0), false, 4, (Object) null)) {
                        c = '&';
                        c2 = '<';
                        obj = null;
                        i = 0;
                    } else {
                        int cb2 = StringsKt.indexOf$default(text, ']', i5 + 1, false, 4, (Object) null);
                        if (cb2 == -1 || cb2 + 1 >= text.length() || text.charAt(cb2 + 1) != '(') {
                            str = str;
                            $i$f$buildAnnotatedString = $i$f$buildAnnotatedString;
                            $this$parseInline_u24lambda_u24260 = $this$parseInline_u24lambda_u24260;
                            i3 = i3;
                            obj = null;
                            i = 0;
                            $this$parseInline_u24lambda_u24260.append(text.charAt(i5));
                            i4 = i5 + 1;
                            Integer.valueOf(i5);
                        } else {
                            int cp2 = StringsKt.indexOf$default(text, ')', cb2 + 2, false, 4, (Object) null);
                            if (cp2 != -1) {
                                String strSubstring9 = text.substring(cb2 + 2, cp2);
                                Intrinsics.checkNotNullExpressionValue(strSubstring9, "substring(...)");
                                String url = StringsKt.trim(strSubstring9).toString();
                                int linkStart = $this$parseInline_u24lambda_u24260.getLength();
                                String label = text.substring(i5 + 1, cb2);
                                Intrinsics.checkNotNullExpressionValue(label, "substring(...)");
                                SpanStyle style$iv6 = new SpanStyle(colors.m562getLink0d7_KjU(), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, TextDecoration.Companion.getUnderline(), (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 61438, (DefaultConstructorMarker) null);
                                int index$iv9 = $this$parseInline_u24lambda_u24260.pushStyle(style$iv6);
                                str = str;
                                try {
                                    $i$f$buildAnnotatedString = $i$f$buildAnnotatedString;
                                    $this$parseInline_u24lambda_u24260 = $this$parseInline_u24lambda_u24260;
                                    i3 = i3;
                                    obj = null;
                                    i = 0;
                                    try {
                                        if (StringsKt.contains$default(label, '<', false, 2, (Object) null) || StringsKt.contains$default(label, '&', false, 2, (Object) null)) {
                                            appendRecursive($this$parseInline_u24lambda_u24260, label, colors);
                                        } else {
                                            $this$parseInline_u24lambda_u24260.append(label);
                                        }
                                        Unit unit19 = Unit.INSTANCE;
                                        $this$parseInline_u24lambda_u24260.pop(index$iv9);
                                        $this$parseInline_u24lambda_u24260.addStringAnnotation("url", url, linkStart, $this$parseInline_u24lambda_u24260.getLength());
                                        int i14 = cp2 + 1;
                                        Unit unit20 = Unit.INSTANCE;
                                        i4 = i14;
                                    } catch (Throwable th10) {
                                        th = th10;
                                        $this$parseInline_u24lambda_u24260.pop(index$iv9);
                                        throw th;
                                    }
                                } catch (Throwable th11) {
                                    th = th11;
                                }
                            } else {
                                str = str;
                                $i$f$buildAnnotatedString = $i$f$buildAnnotatedString;
                                $this$parseInline_u24lambda_u24260 = $this$parseInline_u24lambda_u24260;
                                i3 = i3;
                                obj = null;
                                i = 0;
                                $this$parseInline_u24lambda_u24260.append(text.charAt(i5));
                                i4 = i5 + 1;
                                Integer.valueOf(i5);
                            }
                        }
                    }
                } else {
                    c = '&';
                    obj = null;
                    i = 0;
                    z = true;
                    c2 = '<';
                }
                if ((text.charAt(i5) == '*' || text.charAt(i5) == '_') && i5 + 1 < text.length() && text.charAt(i5 + 1) != text.charAt(i5) && text.charAt(i5 + 1) != ' ') {
                    char delim = text.charAt(i5);
                    int end8 = StringsKt.indexOf$default(text, delim, i5 + 1, false, 4, (Object) null);
                    if (end8 != -1 && end8 > i5 + 1) {
                        SpanStyle style$iv7 = new SpanStyle(0L, 0L, (FontWeight) null, FontStyle.box-impl(FontStyle.Companion.getItalic-_-LCdwA()), (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65527, (DefaultConstructorMarker) null);
                        int index$iv10 = $this$parseInline_u24lambda_u24260.pushStyle(style$iv7);
                        try {
                            String strSubstring10 = text.substring(i5 + 1, end8);
                            Intrinsics.checkNotNullExpressionValue(strSubstring10, "substring(...)");
                            appendRecursive($this$parseInline_u24lambda_u24260, strSubstring10, colors);
                            Unit unit21 = Unit.INSTANCE;
                            $this$parseInline_u24lambda_u24260.pop(index$iv10);
                            int i15 = end8 + 1;
                            Unit unit22 = Unit.INSTANCE;
                            i4 = i15;
                        } catch (Throwable th12) {
                            $this$parseInline_u24lambda_u24260.pop(index$iv10);
                            throw th12;
                        }
                    } else {
                        $this$parseInline_u24lambda_u24260.append(text.charAt(i5));
                        i4 = i5 + 1;
                        Integer.valueOf(i5);
                    }
                } else if (text.charAt(i5) == c && InlineHtmlTags.INSTANCE.entityAt(text, i5) != null) {
                    i4 = i5 + appendEntity($this$parseInline_u24lambda_u24260, text, i5);
                    Unit unit23 = Unit.INSTANCE;
                } else if (text.charAt(i5) == c2 && InlineHtmlTags.INSTANCE.mayStartTag(text, i5)) {
                    if (lazyPairs == null) {
                        it = new InlineHtmlTags.LazyPairs(text);
                        lazyPairs = it;
                        Unit unit24 = Unit.INSTANCE;
                    } else {
                        it = lazyPairs;
                    }
                    int next = appendInlineHtml($this$parseInline_u24lambda_u24260, text, i5, colors, it);
                    if (next == -1) {
                        $this$parseInline_u24lambda_u24260.append(c2);
                        i4 = i5 + 1;
                        Integer.valueOf(i5);
                    } else {
                        Unit unit25 = Unit.INSTANCE;
                        i4 = next;
                    }
                } else if (text.charAt(i5) == '\n') {
                    $this$parseInline_u24lambda_u24260.append('\n');
                    i4 = i5 + 1;
                    Integer.valueOf(i5);
                } else {
                    $this$parseInline_u24lambda_u24260.append(text.charAt(i5));
                    i4 = i5 + 1;
                    Integer.valueOf(i5);
                }
            }
            i2 = i;
            i3 = i3;
            $this$parseInline_u24lambda_u24260 = $this$parseInline_u24lambda_u24260;
            str = str;
            z2 = z;
            $i$f$buildAnnotatedString = $i$f$buildAnnotatedString;
        }
        return $this$parseInline_u24lambda_u24260.toAnnotatedString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final int appendInlineHtml(AnnotatedString.Builder $this$appendInlineHtml, String text, int i, MdColors colors, InlineHtmlTags.LazyPairs pairs) throws Throwable {
        InlineHtmlTags tags = InlineHtmlTags.INSTANCE;
        int br = tags.brLength(text, i);
        if (br > 0) {
            $this$appendInlineHtml.append('\n');
            return tags.afterBr(text, i, br);
        }
        InlineHtmlTags.Open open = tags.openAt(text, i);
        if (open == null) {
            return -1;
        }
        int start = open.getLength() + i;
        int close = pairs.closeOf(i);
        if (close == -1) {
            return -1;
        }
        String content = text.substring(start, close);
        Intrinsics.checkNotNullExpressionValue(content, "substring(...)");
        if (open.getKind() == InlineHtmlTags.Kind.CODE) {
            SpanStyle codeStyle = new SpanStyle(colors.m561getInlineCodeText0d7_KjU(), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.Companion.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65502, (DefaultConstructorMarker) null);
            int index$iv = $this$appendInlineHtml.pushStyle(codeStyle);
            try {
                $this$appendInlineHtml.append("\u2006");
                Unit unit = Unit.INSTANCE;
                $this$appendInlineHtml.pop(index$iv);
                int annStart = $this$appendInlineHtml.getLength();
                int index$iv2 = $this$appendInlineHtml.pushStyle(codeStyle);
                try {
                    $this$appendInlineHtml.append(content);
                    Unit unit2 = Unit.INSTANCE;
                    $this$appendInlineHtml.pop(index$iv2);
                    int annEnd = $this$appendInlineHtml.getLength();
                    int index$iv3 = $this$appendInlineHtml.pushStyle(codeStyle);
                    try {
                        $this$appendInlineHtml.append("\u2006");
                        Unit unit3 = Unit.INSTANCE;
                        $this$appendInlineHtml.pop(index$iv3);
                        $this$appendInlineHtml.addStringAnnotation("inline_code", "", annStart, annEnd);
                    } catch (Throwable th) {
                        $this$appendInlineHtml.pop(index$iv3);
                        throw th;
                    }
                } catch (Throwable th2) {
                    $this$appendInlineHtml.pop(index$iv2);
                    throw th2;
                }
            } catch (Throwable th3) {
                $this$appendInlineHtml.pop(index$iv);
                throw th3;
            }
        } else {
            AnnotatedString inner = parseInline(content, colors);
            SpanStyle style$iv = inlineHtmlSpan(open.getKind());
            int index$iv4 = $this$appendInlineHtml.pushStyle(style$iv);
            try {
                $this$appendInlineHtml.append(inner);
                Unit unit4 = Unit.INSTANCE;
            } finally {
                $this$appendInlineHtml.pop(index$iv4);
            }
        }
        return tags.closeEnd(text, close, open);
    }

    private static final int appendEntity(AnnotatedString.Builder $this$appendEntity, String text, int i) {
        Pair entity = InlineHtmlTags.INSTANCE.entityAt(text, i);
        if (entity == null) {
            return 0;
        }
        $this$appendEntity.append((String) entity.getFirst());
        return ((Number) entity.getSecond()).intValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final SpanStyle inlineHtmlSpan(InlineHtmlTags.Kind kind) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
            case SendReturnMode.PREF_SEND /* 1 */:
                return new SpanStyle(0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65531, (DefaultConstructorMarker) null);
            case 2:
                return new SpanStyle(0L, 0L, (FontWeight) null, FontStyle.box-impl(FontStyle.Companion.getItalic-_-LCdwA()), (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65527, (DefaultConstructorMarker) null);
            case 3:
                return new SpanStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, TextDecoration.Companion.getUnderline(), (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 61439, (DefaultConstructorMarker) null);
            case 4:
                return new SpanStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, TextDecoration.Companion.getLineThrough(), (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 61439, (DefaultConstructorMarker) null);
            case 5:
                return new SpanStyle(0L, TextUnitKt.TextUnit-anM5pPY(0.75f, TextUnitType.Companion.getEm-UIouoOA()), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, BaselineShift.box-impl(BaselineShift.Companion.getSubscript-y9eOQZs()), (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65277, (DefaultConstructorMarker) null);
            case 6:
                return new SpanStyle(0L, TextUnitKt.TextUnit-anM5pPY(0.75f, TextUnitType.Companion.getEm-UIouoOA()), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, BaselineShift.box-impl(BaselineShift.Companion.getSuperscript-y9eOQZs()), (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65277, (DefaultConstructorMarker) null);
            case 7:
                return new SpanStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.Companion.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65503, (DefaultConstructorMarker) null);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private static final void appendRecursive(AnnotatedString.Builder $this$appendRecursive, String text, MdColors colors) throws Throwable {
        InlineHtmlTags.LazyPairs lazyPairs;
        String str = "\u2006";
        InlineHtmlTags.LazyPairs lazyPairs2 = null;
        int i = 0;
        while (i < text.length()) {
            if (StringsKt.startsWith$default(text, "\\(", i, false, 4, (Object) null)) {
                int end = StringsKt.indexOf$default(text, "\\)", i + 2, false, 4, (Object) null);
                if (end == -1) {
                    $this$appendRecursive.append(text.charAt(i));
                    i++;
                } else {
                    String strSubstring = text.substring(i + 2, end);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    String strKatexInlineTagFor = katexInlineTagFor(strSubstring);
                    String strSubstring2 = text.substring(i + 2, end);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    InlineTextContentKt.appendInlineContent($this$appendRecursive, strKatexInlineTagFor, strSubstring2);
                    i = end + 2;
                }
            } else if (text.charAt(i) == 36 && i + 1 < text.length() && text.charAt(i + 1) != '$' && text.charAt(i + 1) != ' ') {
                int end2 = findInlineMathClose(text, i + 1);
                if (end2 == -1) {
                    $this$appendRecursive.append(text.charAt(i));
                    i++;
                } else {
                    String latex = text.substring(i + 1, end2);
                    Intrinsics.checkNotNullExpressionValue(latex, "substring(...)");
                    if (!looksLikeMath(latex) || isTablePipeArtifact(latex)) {
                        $this$appendRecursive.append(text.charAt(i));
                        i++;
                    } else {
                        InlineTextContentKt.appendInlineContent($this$appendRecursive, katexInlineTagFor(latex), latex);
                        i = end2 + 1;
                    }
                }
            } else if (text.charAt(i) == 92 && i + 1 < text.length()) {
                $this$appendRecursive.append(text.charAt(i + 1));
                i += 2;
            } else if (StringsKt.startsWith$default(text, "```", i, false, 4, (Object) null)) {
                $this$appendRecursive.append("```");
                i += 3;
            } else if (text.charAt(i) == '`') {
                int end3 = findInlineCodeClose(text, i + 1);
                if (end3 == -1) {
                    $this$appendRecursive.append(text.charAt(i));
                    i++;
                } else {
                    SpanStyle codeStyle = new SpanStyle(colors.m561getInlineCodeText0d7_KjU(), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.Companion.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65502, (DefaultConstructorMarker) null);
                    int index$iv = $this$appendRecursive.pushStyle(codeStyle);
                    try {
                        $this$appendRecursive.append(str);
                        Unit unit = Unit.INSTANCE;
                        $this$appendRecursive.pop(index$iv);
                        int annStart = $this$appendRecursive.getLength();
                        int index$iv2 = $this$appendRecursive.pushStyle(codeStyle);
                        try {
                            String strSubstring3 = text.substring(i + 1, end3);
                            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                            $this$appendRecursive.append(strSubstring3);
                            Unit unit2 = Unit.INSTANCE;
                            $this$appendRecursive.pop(index$iv2);
                            int annEnd = $this$appendRecursive.getLength();
                            int index$iv3 = $this$appendRecursive.pushStyle(codeStyle);
                            try {
                                $this$appendRecursive.append(str);
                                Unit unit3 = Unit.INSTANCE;
                                $this$appendRecursive.pop(index$iv3);
                                $this$appendRecursive.addStringAnnotation("inline_code", "", annStart, annEnd);
                                i = end3 + 1;
                            } catch (Throwable th) {
                                $this$appendRecursive.pop(index$iv3);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            $this$appendRecursive.pop(index$iv2);
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        $this$appendRecursive.pop(index$iv);
                        throw th3;
                    }
                }
            } else if (StringsKt.startsWith$default(text, "~~", i, false, 4, (Object) null)) {
                int end4 = StringsKt.indexOf$default(text, "~~", i + 2, false, 4, (Object) null);
                if (end4 == -1) {
                    $this$appendRecursive.append(text.charAt(i));
                    i++;
                } else {
                    SpanStyle style$iv = new SpanStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, TextDecoration.Companion.getLineThrough(), (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 61439, (DefaultConstructorMarker) null);
                    int index$iv4 = $this$appendRecursive.pushStyle(style$iv);
                    try {
                        String strSubstring4 = text.substring(i + 2, end4);
                        Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                        $this$appendRecursive.append(strSubstring4);
                        Unit unit4 = Unit.INSTANCE;
                        $this$appendRecursive.pop(index$iv4);
                        i = end4 + 2;
                    } catch (Throwable th4) {
                        $this$appendRecursive.pop(index$iv4);
                        throw th4;
                    }
                }
            } else if (text.charAt(i) == 91) {
                int cb = StringsKt.indexOf$default(text, ']', i + 1, false, 4, (Object) null);
                if (cb == -1 || cb + 1 >= text.length() || text.charAt(cb + 1) != '(') {
                    $this$appendRecursive.append(text.charAt(i));
                    i++;
                    str = str;
                } else {
                    int cp = StringsKt.indexOf$default(text, ')', cb + 2, false, 4, (Object) null);
                    if (cp != -1) {
                        String strSubstring5 = text.substring(cb + 2, cp);
                        Intrinsics.checkNotNullExpressionValue(strSubstring5, "substring(...)");
                        String url = StringsKt.trim(strSubstring5).toString();
                        int linkStart = $this$appendRecursive.getLength();
                        String label = text.substring(i + 1, cb);
                        Intrinsics.checkNotNullExpressionValue(label, "substring(...)");
                        SpanStyle style$iv2 = new SpanStyle(colors.m562getLink0d7_KjU(), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, TextDecoration.Companion.getUnderline(), (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 61438, (DefaultConstructorMarker) null);
                        int index$iv5 = $this$appendRecursive.pushStyle(style$iv2);
                        try {
                            String str2 = str;
                            try {
                                if (StringsKt.contains$default(label, '<', false, 2, (Object) null) || StringsKt.contains$default(label, '&', false, 2, (Object) null)) {
                                    appendRecursive($this$appendRecursive, label, colors);
                                } else {
                                    $this$appendRecursive.append(label);
                                }
                                Unit unit5 = Unit.INSTANCE;
                                $this$appendRecursive.pop(index$iv5);
                                $this$appendRecursive.addStringAnnotation("url", url, linkStart, $this$appendRecursive.getLength());
                                i = cp + 1;
                                str = str2;
                            } catch (Throwable th5) {
                                th = th5;
                                $this$appendRecursive.pop(index$iv5);
                                throw th;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                        }
                    } else {
                        $this$appendRecursive.append(text.charAt(i));
                        i++;
                        str = str;
                    }
                }
            } else {
                String str3 = str;
                if (text.charAt(i) == '&' && InlineHtmlTags.INSTANCE.entityAt(text, i) != null) {
                    i += appendEntity($this$appendRecursive, text, i);
                    str = str3;
                } else if (text.charAt(i) != '<' || !InlineHtmlTags.INSTANCE.mayStartTag(text, i)) {
                    $this$appendRecursive.append(text.charAt(i));
                    i++;
                    str = str3;
                } else {
                    if (lazyPairs2 == null) {
                        InlineHtmlTags.LazyPairs lazyPairs3 = new InlineHtmlTags.LazyPairs(text);
                        lazyPairs = lazyPairs3;
                        Unit unit6 = Unit.INSTANCE;
                        lazyPairs2 = lazyPairs3;
                    } else {
                        lazyPairs = lazyPairs2;
                    }
                    int next = appendInlineHtml($this$appendRecursive, text, i, colors, lazyPairs2);
                    if (next == -1) {
                        $this$appendRecursive.append('<');
                        i++;
                        lazyPairs2 = lazyPairs;
                        str = str3;
                    } else {
                        i = next;
                        lazyPairs2 = lazyPairs;
                        str = str3;
                    }
                }
            }
        }
    }

    private static final int findInlineCodeClose(String text, int from) {
        for (int k = from; k < text.length(); k++) {
            char c = text.charAt(k);
            if (c == '`') {
                return k;
            }
            if (c == '\n') {
                return -1;
            }
        }
        return -1;
    }

    public static final String katexInlineTagFor(String latex) {
        Intrinsics.checkNotNullParameter(latex, "latex");
        return KATEX_INLINE_TAG_PREFIX + latex;
    }

    /* JADX INFO: renamed from: estimateInlineMathSize-mpE4wyQ, reason: not valid java name */
    public static final Pair<TextUnit, TextUnit> m733estimateInlineMathSizempE4wyQ(String latex, long fontSize) {
        Intrinsics.checkNotNullParameter(latex, "latex");
        int c = 0;
        int i = 0;
        while (i < latex.length()) {
            char ch = latex.charAt(i);
            if (ch == '\\' && i + 1 < latex.length()) {
                do {
                    i++;
                    if (i < latex.length()) {
                    }
                    c++;
                } while (Character.isLetter(latex.charAt(i)));
                c++;
            } else {
                switch (ch) {
                    case ' ':
                    case '{':
                    case '}':
                        i++;
                        break;
                    default:
                        c++;
                        i++;
                        break;
                }
            }
        }
        float widthEm = RangesKt.coerceIn(RangesKt.coerceAtLeast(c, 1) * 0.95f, 1.5f, 22.0f);
        float heightEm = 1.7f;
        if (StringsKt.contains$default(latex, "\\frac", false, 2, (Object) null) || StringsKt.contains$default(latex, "\\binom", false, 2, (Object) null) || StringsKt.contains$default(latex, "\\sum", false, 2, (Object) null) || StringsKt.contains$default(latex, "\\int", false, 2, (Object) null) || StringsKt.contains$default(latex, "\\prod", false, 2, (Object) null) || StringsKt.contains$default(latex, "\\sqrt[", false, 2, (Object) null)) {
            heightEm = 3.2f;
        }
        if (StringsKt.contains$default(latex, "\\begin{", false, 2, (Object) null) || StringsKt.contains$default(latex, "\\\\", false, 2, (Object) null)) {
            heightEm = 4.5f;
        }
        TextUnitKt.checkArithmetic--R2X_6o(fontSize);
        TextUnit textUnit = TextUnit.box-impl(TextUnitKt.pack(TextUnit.getRawType-impl(fontSize), TextUnit.getValue-impl(fontSize) * widthEm));
        TextUnitKt.checkArithmetic--R2X_6o(fontSize);
        return TuplesKt.to(textUnit, TextUnit.box-impl(TextUnitKt.pack(TextUnit.getRawType-impl(fontSize), TextUnit.getValue-impl(fontSize) * heightEm)));
    }

    public static final List<String> collectInlineMathLatex(String text) {
        int end;
        int end2;
        Intrinsics.checkNotNullParameter(text, "text");
        List out = new ArrayList();
        int i = 0;
        while (i < text.length()) {
            char c = text.charAt(i);
            if (c != '\\' || i + 1 >= text.length() || text.charAt(i + 1) == '(' || text.charAt(i + 1) == '[') {
                if (c == '\\' && i + 1 < text.length() && text.charAt(i + 1) == '(' && (end2 = StringsKt.indexOf$default(text, "\\)", i + 2, false, 4, (Object) null)) != -1) {
                    String strSubstring = text.substring(i + 2, end2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    out.add(strSubstring);
                    i = end2 + 2;
                } else {
                    if (c == '$' && i + 1 < text.length() && text.charAt(i + 1) != '$' && text.charAt(i + 1) != ' ' && (end = findInlineMathClose(text, i + 1)) != -1) {
                        String latex = text.substring(i + 1, end);
                        Intrinsics.checkNotNullExpressionValue(latex, "substring(...)");
                        if (looksLikeMath(latex) && !isTablePipeArtifact(latex)) {
                            out.add(latex);
                            i = end + 1;
                        }
                    }
                    i++;
                }
            } else {
                i += 2;
            }
        }
        return out;
    }

    private static final int findInlineMathClose(String text, int from) {
        char c;
        int k = from;
        while (k < text.length() && (c = text.charAt(k)) != '\n') {
            if (c == '\\' && k + 1 < text.length()) {
                k += 2;
            } else {
                if (c == '$') {
                    if (k + 1 >= text.length() || text.charAt(k + 1) != '$') {
                        return k;
                    }
                    return -1;
                }
                k++;
            }
        }
        return -1;
    }

    private static final boolean looksLikeMath(String latex) {
        boolean z;
        boolean z2;
        if (StringsKt.isBlank(latex)) {
            return false;
        }
        if (StringsKt.contains$default(latex, '\\', false, 2, (Object) null) || StringsKt.contains$default(latex, '{', false, 2, (Object) null) || StringsKt.contains$default(latex, '}', false, 2, (Object) null) || StringsKt.contains$default(latex, '^', false, 2, (Object) null) || StringsKt.contains$default(latex, '_', false, 2, (Object) null)) {
            return true;
        }
        String $this$any$iv = latex;
        int i = 0;
        while (true) {
            if (i < $this$any$iv.length()) {
                char element$iv = $this$any$iv.charAt(i);
                if (StringsKt.contains$default("=+-*/<>≤≥≠∑∫∏√∞αβγθπφλμωΔΩ", element$iv, false, 2, (Object) null)) {
                    z = true;
                    break;
                }
                i++;
            } else {
                z = false;
                break;
            }
        }
        if (z) {
            return true;
        }
        if (Character.isDigit(latex.charAt(0)) || CharsKt.isWhitespace(StringsKt.first(latex)) || CharsKt.isWhitespace(StringsKt.last(latex))) {
            return false;
        }
        if (latex.length() <= 30) {
            String $this$all$iv = latex;
            int i2 = 0;
            while (true) {
                if (i2 < $this$all$iv.length()) {
                    char element$iv2 = $this$all$iv.charAt(i2);
                    if (!Character.isLetterOrDigit(element$iv2)) {
                        z2 = false;
                        break;
                    }
                    i2++;
                } else {
                    z2 = true;
                    break;
                }
            }
            if (z2) {
                return true;
            }
        }
        return latex.length() > 2;
    }

    private static final boolean isTablePipeArtifact(String content) {
        int bareCount = 0;
        int idx = 0;
        int length = content.length();
        while (true) {
            boolean nextIsSpace = false;
            if (idx < length) {
                if (content.charAt(idx) == '|' && (idx <= 0 || content.charAt(idx - 1) != '\\')) {
                    bareCount++;
                    boolean prevIsSpace = idx > 0 && CharsKt.isWhitespace(content.charAt(idx + (-1)));
                    if (idx + 1 < content.length() && CharsKt.isWhitespace(content.charAt(idx + 1))) {
                        nextIsSpace = true;
                    }
                    if (prevIsSpace || nextIsSpace) {
                        return true;
                    }
                }
                idx++;
            } else {
                int idx2 = bareCount % 2;
                return idx2 == 1;
            }
        }
    }

    public static final List<Rect> lineInkBoxes(TextLayoutResult result) {
        Rect a;
        TextLayoutResult textLayoutResult = result;
        Intrinsics.checkNotNullParameter(textLayoutResult, "result");
        boolean z = false;
        Iterable $this$map$iv = RangesKt.until(0, result.getLineCount());
        int $i$f$map = 0;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        IntIterator it = $this$map$iv.iterator();
        while (it.hasNext()) {
            int item$iv$iv = it.nextInt();
            IntRange ink = visibleRange(textLayoutResult, item$iv$iv, textLayoutResult.getLineStart(item$iv$iv), TextLayoutResult.getLineEnd$default(textLayoutResult, item$iv$iv, z, 2, (Object) null));
            float top = textLayoutResult.getLineTop(item$iv$iv);
            float bottom = textLayoutResult.getLineBottom(item$iv$iv);
            if (ink == null) {
                a = new Rect(0.0f, top, 0.0f, bottom);
            } else {
                Rect a2 = textLayoutResult.getBoundingBox(ink.getFirst());
                Rect b = textLayoutResult.getBoundingBox(ink.getLast());
                a = new Rect(Math.min(a2.getLeft(), b.getLeft()), top, Math.max(a2.getRight(), b.getRight()), bottom);
            }
            destination$iv$iv.add(a);
            textLayoutResult = result;
            $this$map$iv = $this$map$iv;
            $i$f$map = $i$f$map;
            z = false;
        }
        return (List) destination$iv$iv;
    }

    private static final IntRange visibleRange(TextLayoutResult result, int line, int start, int end) {
        String chars = result.getLayoutInput().getText().getText();
        int s = RangesKt.coerceAtLeast(start, result.getLineStart(line));
        int e = Math.min(end, Math.min(result.getLineEnd(line, true), chars.length()));
        while (s < e && CharsKt.isWhitespace(chars.charAt(s))) {
            s++;
        }
        if (e > s) {
            return RangesKt.until(s, e);
        }
        return null;
    }

    public static final List<Pair<AnnotatedString.Range<String>, Rect>> tapTargetSpans(AnnotatedString text, TextLayoutResult result) {
        Object obj;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(result, "result");
        int laidOut = result.getLayoutInput().getText().length();
        if (laidOut == 0) {
            return CollectionsKt.emptyList();
        }
        ArrayList out = new ArrayList();
        int i = 0;
        for (String tag : CollectionsKt.listOf(new String[]{"url", "inline_code"})) {
            for (AnnotatedString.Range ann : text.getStringAnnotations(tag, i, text.length())) {
                int start = RangesKt.coerceIn(ann.getStart(), i, laidOut);
                int end = RangesKt.coerceIn(ann.getEnd(), i, laidOut);
                if (end <= start) {
                    i = 0;
                } else {
                    int firstLine = result.getLineForOffset(start);
                    int lastLine = result.getLineForOffset(RangesKt.coerceAtLeast(end - 1, start));
                    if (firstLine <= lastLine) {
                        int line = firstLine;
                        while (true) {
                            IntRange ink = visibleRange(result, line, start, end);
                            if (ink != null) {
                                try {
                                    Result.Companion companion = Result.Companion;
                                    obj = Result.constructor-impl(result.getPathForRange(ink.getFirst(), ink.getLast() + 1).getBounds());
                                } catch (Throwable th) {
                                    Result.Companion companion2 = Result.Companion;
                                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                                }
                                if (Result.isFailure-impl(obj)) {
                                    obj = null;
                                }
                                Rect b = (Rect) obj;
                                if (b != null && b.getRight() - b.getLeft() > 0.0f && b.getBottom() - b.getTop() > 0.0f) {
                                    out.add(TuplesKt.to(ann, b));
                                }
                            }
                            if (line == lastLine) {
                                break;
                            }
                            line++;
                        }
                        i = 0;
                    } else {
                        i = 0;
                    }
                }
            }
            i = 0;
        }
        return out;
    }
}
