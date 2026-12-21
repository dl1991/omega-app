package com.openminis.app.mibot.plugins;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.ScrollKt;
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
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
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
import coil.compose.EqualityDelegate;
import coil.compose.SingletonAsyncImageKt;
import com.mibot.cap.phone.setup.RootControl;
import com.omegabot.core.OmegaControl;
import com.openminis.app.backup.BackupCrypto;
import com.openminis.app.backup.BackupFormat;
import com.openminis.app.mibot.design.ChipKind;
import com.openminis.app.mibot.design.LineIcons;
import com.openminis.app.mibot.design.MibotControlsKt;
import com.openminis.app.mibot.design.MibotIcon;
import com.openminis.app.mibot.design.MibotIconsKt;
import com.openminis.app.mibot.design.MibotTokens;
import com.openminis.app.mibot.design.MibotType;
import com.openminis.app.mibot.design.MibotUiKt;
import com.openminis.app.provider.openai.OpenAIProvider;
import com.openminis.app.ui.DisplayBitmapLimits;
import com.openminis.app.ui.glass.FrostKt;
import com.openminis.app.ui.glass.FrostLevel;
import com.openminis.app.ui.glass.GlassTabBarKt;
import com.openminis.app.ui.markdown.MarkdownTextKt;
import com.openminis.app.ui.theme.ThemeKt;
import dev.chrisbanes.haze.HazeState;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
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
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: PluginScreens.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes23.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\u0010\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0000\u001a\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\b\u001a/\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00120\u0016H\u0007¢\u0006\u0002\u0010\u0017\u001a\u0019\u0010\u0018\u001a\u00020\u00122\b\b\u0002\u0010\u0019\u001a\u00020\fH\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a%\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010 \u001a\u0015\u0010!\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\"\u001aA\u0010#\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00012\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00120\u00142\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0014H\u0003¢\u0006\u0002\u0010'\u001a7\u0010(\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u00012\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00120\u00162\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014H\u0003¢\u0006\u0002\u0010,\u001a[\u0010-\u001a\u00020\u00122\u0006\u0010.\u001a\u00020/2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u00120\u00162\u0006\u00101\u001a\u0002022\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00120\u00142\u0006\u00104\u001a\u00020\u00012\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00120\u0016H\u0003¢\u0006\u0002\u00106\u001aI\u00107\u001a\u00020\u0012\"\u0004\b\u0000\u001082\u0018\u00109\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u0002H80;0:2\u0006\u0010<\u001a\u0002H82\u0012\u0010=\u001a\u000e\u0012\u0004\u0012\u0002H8\u0012\u0004\u0012\u00020\u00120\u0016H\u0003¢\u0006\u0002\u0010>\u001a+\u0010?\u001a\u00020\u00122\u0006\u0010@\u001a\u00020\u00012\u0006\u0010A\u001a\u0002022\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014H\u0003¢\u0006\u0002\u0010C\u001a-\u0010D\u001a\u00020\u00122\u0006\u0010@\u001a\u00020\u00012\u0006\u0010E\u001a\u00020\u00032\u000e\u0010B\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0014H\u0003¢\u0006\u0002\u0010F\u001a+\u0010G\u001a\u00020\u00122\b\u0010H\u001a\u0004\u0018\u00010\u00012\u0006\u0010I\u001a\u00020\u00012\b\b\u0002\u0010J\u001a\u00020\fH\u0001¢\u0006\u0004\bK\u0010L\u001a\u008b\u0001\u0010M\u001a\u00020\u00122\u0006\u0010N\u001a\u00020O2\b\u0010P\u001a\u0004\u0018\u00010Q2\b\u0010R\u001a\u0004\u0018\u00010\u00012\b\u0010S\u001a\u0004\u0018\u00010T2\u0006\u0010U\u001a\u0002022\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00120\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00142\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00120\u00142\u000e\u0010X\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00142\n\b\u0002\u0010Y\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010Z\u001a\u000202H\u0003¢\u0006\u0002\u0010[\u001a\u001f\u0010\\\u001a\u00020\u00122\u0006\u0010]\u001a\u00020\u00012\b\u0010S\u001a\u0004\u0018\u00010TH\u0003¢\u0006\u0002\u0010^\u001a#\u0010_\u001a\u00020\u00122\u0006\u0010`\u001a\u00020\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014H\u0007¢\u0006\u0002\u0010a\u001a'\u0010b\u001a\u00020\u00122\u0006\u0010N\u001a\u00020O2\b\u0010P\u001a\u0004\u0018\u00010Q2\u0006\u0010c\u001a\u00020dH\u0003¢\u0006\u0002\u0010e\u001a\u001d\u0010f\u001a\u00020\u00122\u0006\u0010P\u001a\u00020Q2\u0006\u0010g\u001a\u000202H\u0003¢\u0006\u0002\u0010h\u001a1\u0010i\u001a\u00020\u00122\u0006\u0010<\u001a\u00020j2\u0006\u0010k\u001a\u00020\u00012\u0012\u0010=\u001a\u000e\u0012\u0004\u0012\u00020j\u0012\u0004\u0012\u00020\u00120\u0016H\u0003¢\u0006\u0002\u0010l\"\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\r\"\u0010\u0010\u000e\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\r\"\u0010\u0010\u000f\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\r\"\u0010\u0010\u0010\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\r¨\u0006m²\u0006\n\u0010c\u001a\u00020\u0003X\u008a\u0084\u0002²\u0006\n\u0010n\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010o\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020/X\u008a\u008e\u0002²\u0006\n\u0010p\u001a\u000202X\u008a\u008e\u0002²\u0006\n\u00104\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010q\u001a\u000202X\u008a\u008e\u0002²\u0006\n\u0010r\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010s\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010t\u001a\u000202X\u008a\u008e\u0002²\u0006\f\u0010u\u001a\u0004\u0018\u00010\u0001X\u008a\u008e\u0002²\u0006\n\u0010v\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\u0016\u0010w\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020Q0xX\u008a\u0084\u0002²\u0006\u0016\u0010y\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020z0xX\u008a\u0084\u0002²\u0006\u0016\u0010{\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020T0xX\u008a\u0084\u0002²\u0006\f\u0010|\u001a\u0004\u0018\u00010\u0001X\u008a\u0084\u0002²\u0006\u0010\u0010}\u001a\b\u0012\u0004\u0012\u00020\u00010~X\u008a\u0084\u0002²\u0006\f\u0010\u007f\u001a\u0004\u0018\u00010OX\u008a\u008e\u0002²\u0006\r\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0001X\u008a\u008e\u0002²\u0006\u0016\u0010w\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020Q0xX\u008a\u0084\u0002²\u0006\f\u0010R\u001a\u0004\u0018\u00010\u0001X\u008a\u008e\u0002²\u0006\r\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0001X\u008a\u008e\u0002²\u0006\r\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0001X\u008a\u008e\u0002²\u0006\u000b\u0010\u0083\u0001\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010U\u001a\u000202X\u008a\u008e\u0002²\u0006\u000b\u0010\u0084\u0001\u001a\u000202X\u008a\u008e\u0002²\u0006\u0011\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020\u00010:X\u008a\u008e\u0002²\u0006\u0016\u0010y\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020z0xX\u008a\u0084\u0002²\u0006\u0018\u0010\u0086\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0012\u0005\u0012\u00030\u0087\u00010xX\u008a\u0084\u0002²\u0006\u001d\u0010\u0088\u0001\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010:0xX\u008a\u0084\u0002²\u0006\u000b\u0010\u0084\u0001\u001a\u000202X\u008a\u008e\u0002²\u0006\r\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0001X\u008a\u008e\u0002²\u0006\u0012\u0010\u008a\u0001\u001a\t\u0012\u0005\u0012\u00030\u008b\u00010:X\u008a\u008e\u0002²\u0006\u0012\u0010\u008c\u0001\u001a\t\u0012\u0005\u0012\u00030\u008d\u00010:X\u008a\u008e\u0002"}, d2 = {"starText", "", "n", "", "cleanReadme", "md", "rememberZh", "text", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "Tnum", "Landroidx/compose/ui/text/TextStyle;", "IconSize", "Landroidx/compose/ui/unit/Dp;", "F", "RowPadH", "TextInset", "ActionWidth", "PluginMarketScreen", "", "onBack", "Lkotlin/Function0;", "onOpen", "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Hairline", RootControl.KEY_START, "Hairline-kHDZbjc", "(FLandroidx/compose/runtime/Composer;II)V", "SectionHeader", "title", "count", "sub", "(Ljava/lang/String;ILjava/lang/String;Landroidx/compose/runtime/Composer;I)V", "EmptyLine", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "NoticeRow", "actionLabel", "onAction", "onDismiss", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "SearchField", "value", "onChange", "onSubmit", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "FilterBar", "sort", "Lcom/openminis/app/mibot/plugins/MarketSort;", "onSort", "oneClick", "", "onOneClick", "tab", "onTab", "(Lcom/openminis/app/mibot/plugins/MarketSort;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Segmented", "T", "options", "", "Lkotlin/Pair;", "selected", "onSelect", "(Ljava/util/List;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "CategoryChip", "label", "on", "onClick", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ActionButton", "kind", "(Ljava/lang/String;ILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "PluginAvatar", "url", "name", "size", "PluginAvatar-6a0pyJM", "(Ljava/lang/String;Ljava/lang/String;FLandroidx/compose/runtime/Composer;II)V", "MarketRow", "p", "Lcom/openminis/app/mibot/plugins/MarketPlugin;", "inst", "Lcom/openminis/app/mibot/plugins/InstalledPlugin;", "busy", "dl", "Lcom/openminis/app/mibot/plugins/PluginInstaller$Dl;", "showOriginal", "onToggleOriginal", "onInstall", "onConvert", "fitTag", "mobile", "(Lcom/openminis/app/mibot/plugins/MarketPlugin;Lcom/openminis/app/mibot/plugins/InstalledPlugin;Ljava/lang/String;Lcom/openminis/app/mibot/plugins/PluginInstaller$Dl;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;ZLandroidx/compose/runtime/Composer;III)V", "DownloadLine", "stage", "(Ljava/lang/String;Lcom/openminis/app/mibot/plugins/PluginInstaller$Dl;Landroidx/compose/runtime/Composer;I)V", "PluginDetailScreen", "fullName", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "DshHostSection", "v", "Lcom/openminis/app/mibot/plugins/PluginCompat$Verdict;", "(Lcom/openminis/app/mibot/plugins/MarketPlugin;Lcom/openminis/app/mibot/plugins/InstalledPlugin;Lcom/openminis/app/mibot/plugins/PluginCompat$Verdict;Landroidx/compose/runtime/Composer;I)V", "DshToolsPolicyBlock", "running", "(Lcom/openminis/app/mibot/plugins/InstalledPlugin;ZLandroidx/compose/runtime/Composer;I)V", "PolicySwitch", "Lcom/openminis/app/mibot/plugins/DshToolPolicy$Setting;", "toolLabel", "(Lcom/openminis/app/mibot/plugins/DshToolPolicy$Setting;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "query", "submitted", "oneClickOnly", "noticeDismissed", "page", "total", "loading", "error", "reload", "installed", "", "manifests", "Lcom/openminis/app/mibot/plugins/ManifestFacts;", "downloads", "trError", "mobileCatalog", "", "plugin", "loadErr", "readme", "readmeZh", "readmeState", "showLog", "extraReasons", "lives", "Lcom/openminis/app/mibot/plugins/DshHostManager$Live;", "logsMap", "cmdOut", "tools", "Lcom/openminis/app/mibot/plugins/DshToolSpec;", RootControl.KEY_COMMANDS, "Lcom/openminis/app/mibot/plugins/DshCommandSpec;"}, k = OmegaControl.AUTONOMY_FULL, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
public final class PluginScreensKt {
    private static final float ActionWidth;
    private static final float TextInset;
    private static final TextStyle Tnum = new TextStyle(0, 0, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, "tnum", 0, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777151, (DefaultConstructorMarker) null);
    private static final float IconSize = Dp.constructor-impl(40);
    private static final float RowPadH = Dp.constructor-impl(16);

    /* JADX INFO: compiled from: PluginScreens.kt */
    @Metadata(k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[PluginCompat.Fit.values().length];
            try {
                iArr[PluginCompat.Fit.PENDING.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[PluginCompat.Fit.UNSUPPORTED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[PluginCompat.Fit.PARTIAL.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ConvState.values().length];
            try {
                iArr2[ConvState.OK.ordinal()] = 1;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr2[ConvState.PARTIAL.ordinal()] = 2;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[ConvState.FAIL.ordinal()] = 3;
            } catch (NoSuchFieldError e6) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[DshToolRisk.values().length];
            try {
                iArr3[DshToolRisk.READ.ordinal()] = 1;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr3[DshToolRisk.WRITE.ordinal()] = 2;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr3[DshToolRisk.EXTERNAL.ordinal()] = 3;
            } catch (NoSuchFieldError e9) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionButton$lambda$127(String str, int i, Function0 function0, int i2, Composer composer, int i3) {
        ActionButton(str, i, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CategoryChip$lambda$121(String str, boolean z, Function0 function0, int i, Composer composer, int i2) {
        CategoryChip(str, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DownloadLine$lambda$146(String str, PluginInstaller.Dl dl, int i, Composer composer, int i2) {
        DownloadLine(str, dl, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DshHostSection$lambda$186(MarketPlugin marketPlugin, InstalledPlugin installedPlugin, PluginCompat.Verdict verdict, int i, Composer composer, int i2) {
        DshHostSection(marketPlugin, installedPlugin, verdict, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit DshToolsPolicyBlock$lambda$203(InstalledPlugin installedPlugin, boolean z, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        DshToolsPolicyBlock(installedPlugin, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit DshToolsPolicyBlock$lambda$210(InstalledPlugin installedPlugin, boolean z, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        DshToolsPolicyBlock(installedPlugin, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmptyLine$lambda$85(String str, int i, Composer composer, int i2) {
        EmptyLine(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterBar$lambda$111(MarketSort marketSort, Function1 function1, boolean z, Function0 function0, String str, Function1 function2, int i, Composer composer, int i2) {
        FilterBar(marketSort, function1, z, function0, str, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Hairline_kHDZbjc$lambda$81(float f, int i, int i2, Composer composer, int i3) {
        m124HairlinekHDZbjc(f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MarketRow$lambda$143(MarketPlugin marketPlugin, InstalledPlugin installedPlugin, String str, PluginInstaller.Dl dl, boolean z, Function0 function0, Function0 function1, Function0 function2, Function0 function3, String str2, boolean z2, int i, int i2, int i3, Composer composer, int i4) throws NoWhenBranchMatchedException {
        MarketRow(marketPlugin, installedPlugin, str, dl, z, function0, function1, function2, function3, str2, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NoticeRow$lambda$92(String str, String str2, Function0 function0, Function0 function1, int i, int i2, Composer composer, int i3) {
        NoticeRow(str, str2, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PluginAvatar_6a0pyJM$lambda$129(String str, String str2, float f, int i, int i2, Composer composer, int i3) {
        m125PluginAvatar6a0pyJM(str, str2, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PluginDetailScreen$lambda$177(String str, Function0 function0, int i, Composer composer, int i2) {
        PluginDetailScreen(str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PluginMarketScreen$lambda$80(Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        PluginMarketScreen(function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PolicySwitch$lambda$218(DshToolPolicy.Setting setting, String str, Function1 function1, int i, Composer composer, int i2) {
        PolicySwitch(setting, str, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchField$lambda$100(String str, Function1 function1, Function0 function0, int i, Composer composer, int i2) {
        SearchField(str, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SectionHeader$lambda$84(String str, int i, String str2, int i2, Composer composer, int i3) {
        SectionHeader(str, i, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Segmented$lambda$119(List list, Object obj, Function1 function1, int i, Composer composer, int i2) {
        Segmented(list, obj, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String starText(int n) {
        if (n >= 10000) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%.1fw", Arrays.copyOf(new Object[]{Float.valueOf(n / 10000.0f)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return StringsKt.replace$default(str, ".0w", "w", false, 4, (Object) null);
        }
        if (n < 1000) {
            return String.valueOf(n);
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str2 = String.format("%.1fk", Arrays.copyOf(new Object[]{Float.valueOf(n / 1000.0f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return StringsKt.replace$default(str2, ".0k", "k", false, 4, (Object) null);
    }

    public static final String cleanReadme(String md) {
        Intrinsics.checkNotNullParameter(md, "md");
        return StringsKt.trim(new Regex("\\n{3,}").replace(new Regex("(?i)</?(p|div|img|br|picture|source|a|span|sup|sub|center|details|summary|table|tr|td|th|tbody|thead|h[1-6]|b|strong|em|i|video|kbd)\\b[^>]*>").replace(new Regex("!\\[[^\\]]*]\\([^)]*\\)").replace(new Regex("\\[!\\[[^\\]]*]\\([^)]*\\)]\\([^)]*\\)").replace(new Regex("(?s)<!--.*?-->").replace(md, ""), ""), ""), ""), "\n\n")).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String rememberZh(String text, Composer $composer, int $changed) {
        $composer.startReplaceGroup(-597766042);
        ComposerKt.sourceInformation($composer, "C(rememberZh)128@5838L7,129@5884L16,130@5912L52:PluginScreens.kt#hwx2u1");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-597766042, $changed, -1, "com.openminis.app.mibot.plugins.rememberZh (PluginScreens.kt:127)");
        }
        CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(this_$iv);
        ComposerKt.sourceInformationMarkerEnd($composer);
        Context ctx = (Context) objConsume;
        State v$delegate = SnapshotStateKt.collectAsState(PluginTranslator.INSTANCE.getVersion(), (CoroutineContext) null, $composer, 0, 1);
        int iRememberZh$lambda$0 = rememberZh$lambda$0(v$delegate);
        $composer.startReplaceGroup(-829462986);
        ComposerKt.sourceInformation($composer, "CC(remember):PluginScreens.kt#9igjgp");
        boolean invalid$iv = $composer.changed(iRememberZh$lambda$0) | (((($changed & 14) ^ 6) > 4 && $composer.changed(text)) || ($changed & 6) == 4);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = PluginTranslator.INSTANCE.zh(ctx, text);
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        String str = (String) it$iv;
        $composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return str;
    }

    private static final int rememberZh$lambda$0(State<Integer> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).intValue();
    }

    static {
        float arg0$iv = RowPadH;
        float other$iv = IconSize;
        float arg0$iv2 = Dp.constructor-impl(arg0$iv + other$iv);
        float other$iv2 = Dp.constructor-impl(12);
        TextInset = Dp.constructor-impl(arg0$iv2 + other$iv2);
        ActionWidth = Dp.constructor-impl(64);
    }

    /* JADX WARN: Code duplicated, block: B:140:0x065c  */
    /* JADX WARN: Code duplicated, block: B:170:0x078c  */
    /* JADX WARN: Code duplicated, block: B:199:0x0a0e  */
    /* JADX WARN: Code duplicated, block: B:210:0x0b0a  */
    /* JADX WARN: Code duplicated, block: B:218:0x065f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x078f A[SYNTHETIC] */
    public static final void PluginMarketScreen(final Function0<Unit> function0, final Function1<? super String, Unit> function1, Composer $composer, final int $changed) {
        SnapshotStateList items;
        CompositionLocalMap localMap$iv$iv;
        MeasurePolicy measurePolicy$iv;
        boolean invalid$iv;
        Object value$iv;
        int $i$f$filter;
        boolean z;
        Iterable $this$filter$iv;
        Context ctx;
        boolean z2;
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Intrinsics.checkNotNullParameter(function1, "onOpen");
        Composer $composer2 = $composer.startRestartGroup(-1092801981);
        ComposerKt.sourceInformation($composer2, "C(PluginMarketScreen)147@6660L7,148@6684L24,149@6743L22,149@6726L39,150@6804L22,150@6787L39,151@6860L36,151@6843L53,152@6938L25,152@6921L42,153@6996L70,153@6979L87,154@7111L25,154@7094L42,155@7190L23,156@7230L47,157@7294L33,158@7345L33,159@7398L34,160@7450L42,161@7511L33,162@7566L34,162@7601L16,163@7661L16,164@7725L16,165@7788L16,166@7828L49,167@7893L48,168@7965L26,185@8880L357,185@8854L383,193@9282L352,193@9242L392,203@9739L71,203@9712L98,204@9836L48,204@9815L69,205@9935L16,*241@11876L7,242@11942L14,242@11957L17,259@12947L3171:PluginScreens.kt#hwx2u1");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            $composer2 = $composer2;
            $changed = $changed;
            function1 = function1;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1092801981, $dirty2, -1, "com.openminis.app.mibot.plugins.PluginMarketScreen (PluginScreens.kt:146)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context ctx2 = (Context) objConsume;
            ComposerKt.sourceInformationMarkerStart($composer2, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer2, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer2.rememberedValue();
            if (it$iv$iv == Composer.Companion.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer2);
                $composer2.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            final CoroutineScope scope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Object[] objArr = new Object[0];
            $composer2.startReplaceGroup(-250012904);
            String str = "CC(remember):PluginScreens.kt#9igjgp";
            ComposerKt.sourceInformation($composer2, "CC(remember):PluginScreens.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda45
                    public final Object invoke() {
                        return PluginScreensKt.PluginMarketScreen$lambda$3$lambda$2();
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
                it$iv = value$iv2;
            }
            $composer2.endReplaceGroup();
            final MutableState query$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) it$iv, $composer2, 48);
            Object[] objArr2 = new Object[0];
            $composer2.startReplaceGroup(-250010952);
            ComposerKt.sourceInformation($composer2, "CC(remember):PluginScreens.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda46
                    public final Object invoke() {
                        return PluginScreensKt.PluginMarketScreen$lambda$7$lambda$6();
                    }
                };
                $composer2.updateRememberedValue(value$iv3);
                it$iv2 = value$iv3;
            }
            $composer2.endReplaceGroup();
            final MutableState submitted$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) it$iv2, $composer2, 48);
            Object[] objArr3 = new Object[0];
            $composer2.startReplaceGroup(-250009146);
            ComposerKt.sourceInformation($composer2, "CC(remember):PluginScreens.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv4 = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return PluginScreensKt.PluginMarketScreen$lambda$11$lambda$10();
                    }
                };
                $composer2.updateRememberedValue(value$iv4);
                it$iv3 = value$iv4;
            }
            $composer2.endReplaceGroup();
            MutableState sort$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr3, (Function0) it$iv3, $composer2, 48);
            Object[] objArr4 = new Object[0];
            $composer2.startReplaceGroup(-250006661);
            ComposerKt.sourceInformation($composer2, "CC(remember):PluginScreens.kt#9igjgp");
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv5 = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return PluginScreensKt.PluginMarketScreen$lambda$15$lambda$14();
                    }
                };
                $composer2.updateRememberedValue(value$iv5);
                it$iv4 = value$iv5;
            }
            $composer2.endReplaceGroup();
            MutableState oneClickOnly$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr4, (Function0) it$iv4, $composer2, 48);
            Object[] objArr5 = new Object[0];
            $composer2.startReplaceGroup(-250004760);
            ComposerKt.sourceInformation($composer2, "CC(remember):PluginScreens.kt#9igjgp");
            Object it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv6 = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda3
                    public final Object invoke() {
                        return PluginScreensKt.PluginMarketScreen$lambda$19$lambda$18();
                    }
                };
                $composer2.updateRememberedValue(value$iv6);
                it$iv5 = value$iv6;
            }
            $composer2.endReplaceGroup();
            final MutableState tab$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr5, (Function0) it$iv5, $composer2, 48);
            Object[] objArr6 = new Object[0];
            $composer2.startReplaceGroup(-250001125);
            ComposerKt.sourceInformation($composer2, "CC(remember):PluginScreens.kt#9igjgp");
            Object it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv7 = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda4
                    public final Object invoke() {
                        return PluginScreensKt.PluginMarketScreen$lambda$23$lambda$22();
                    }
                };
                $composer2.updateRememberedValue(value$iv7);
                it$iv6 = value$iv7;
            }
            $composer2.endReplaceGroup();
            final MutableState noticeDismissed$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr6, (Function0) it$iv6, $composer2, 48);
            LazyListState listState = LazyListStateKt.rememberLazyListState(0, 0, $composer2, 0, 3);
            $composer2.startReplaceGroup(-249997295);
            ComposerKt.sourceInformation($composer2, "CC(remember):PluginScreens.kt#9igjgp");
            Object it$iv7 = $composer2.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv8 = SnapshotStateKt.mutableStateListOf();
                $composer2.updateRememberedValue(value$iv8);
                it$iv7 = value$iv8;
            }
            SnapshotStateList items2 = (SnapshotStateList) it$iv7;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-249995261);
            ComposerKt.sourceInformation($composer2, "CC(remember):PluginScreens.kt#9igjgp");
            Object it$iv8 = $composer2.rememberedValue();
            if (it$iv8 == Composer.Companion.getEmpty()) {
                Object value$iv9 = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer2.updateRememberedValue(value$iv9);
                it$iv8 = value$iv9;
            }
            final MutableIntState page$delegate = (MutableIntState) it$iv8;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-249993629);
            ComposerKt.sourceInformation($composer2, "CC(remember):PluginScreens.kt#9igjgp");
            Object it$iv9 = $composer2.rememberedValue();
            if (it$iv9 == Composer.Companion.getEmpty()) {
                Object value$iv10 = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer2.updateRememberedValue(value$iv10);
                it$iv9 = value$iv10;
            }
            final MutableIntState total$delegate = (MutableIntState) it$iv9;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-249991932);
            ComposerKt.sourceInformation($composer2, "CC(remember):PluginScreens.kt#9igjgp");
            Object value$iv11 = $composer2.rememberedValue();
            if (value$iv11 == Composer.Companion.getEmpty()) {
                value$iv11 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv11);
            }
            final MutableState loading$delegate = (MutableState) value$iv11;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-249990260);
            ComposerKt.sourceInformation($composer2, "CC(remember):PluginScreens.kt#9igjgp");
            Object it$iv10 = $composer2.rememberedValue();
            if (it$iv10 == Composer.Companion.getEmpty()) {
                Object value$iv12 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv12);
                it$iv10 = value$iv12;
            }
            final MutableState error$delegate = (MutableState) it$iv10;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-249988317);
            ComposerKt.sourceInformation($composer2, "CC(remember):PluginScreens.kt#9igjgp");
            Object it$iv11 = $composer2.rememberedValue();
            if (it$iv11 == Composer.Companion.getEmpty()) {
                Object value$iv13 = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer2.updateRememberedValue(value$iv13);
                it$iv11 = value$iv13;
            }
            final MutableIntState reload$delegate = (MutableIntState) it$iv11;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-249986556);
            ComposerKt.sourceInformation($composer2, "CC(remember):PluginScreens.kt#9igjgp");
            Object it$iv12 = $composer2.rememberedValue();
            if (it$iv12 == Composer.Companion.getEmpty()) {
                Object value$iv14 = PluginStore.INSTANCE.flow(ctx2);
                $composer2.updateRememberedValue(value$iv14);
                it$iv12 = value$iv14;
            }
            $composer2.endReplaceGroup();
            final State installed$delegate = SnapshotStateKt.collectAsState((StateFlow) it$iv12, (CoroutineContext) null, $composer2, 0, 1);
            State manifests$delegate = SnapshotStateKt.collectAsState(PluginManifests.INSTANCE.getFacts(), (CoroutineContext) null, $composer2, 0, 1);
            final State downloads$delegate = SnapshotStateKt.collectAsState(PluginInstaller.INSTANCE.getDownloads(), (CoroutineContext) null, $composer2, 0, 1);
            final State trError$delegate = SnapshotStateKt.collectAsState(PluginTranslator.INSTANCE.getLastError(), (CoroutineContext) null, $composer2, 0, 1);
            $composer2.startReplaceGroup(-249978157);
            ComposerKt.sourceInformation($composer2, "CC(remember):PluginScreens.kt#9igjgp");
            Object it$iv13 = $composer2.rememberedValue();
            if (it$iv13 == Composer.Companion.getEmpty()) {
                Object value$iv15 = SnapshotStateKt.mutableStateMapOf();
                $composer2.updateRememberedValue(value$iv15);
                it$iv13 = value$iv15;
            }
            final SnapshotStateMap showOriginal = (SnapshotStateMap) it$iv13;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-249976078);
            ComposerKt.sourceInformation($composer2, "CC(remember):PluginScreens.kt#9igjgp");
            Object it$iv14 = $composer2.rememberedValue();
            if (it$iv14 == Composer.Companion.getEmpty()) {
                Object value$iv16 = SnapshotStateKt.mutableStateMapOf();
                $composer2.updateRememberedValue(value$iv16);
                it$iv14 = value$iv16;
            }
            final SnapshotStateMap busy = (SnapshotStateMap) it$iv14;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-249973796);
            ComposerKt.sourceInformation($composer2, "CC(remember):PluginScreens.kt#9igjgp");
            Object it$iv15 = $composer2.rememberedValue();
            if (it$iv15 == Composer.Companion.getEmpty()) {
                Object value$iv17 = {0};
                $composer2.updateRememberedValue(value$iv17);
                it$iv15 = value$iv17;
            }
            int[] desktopIndex = (int[]) it$iv15;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-249944185);
            ComposerKt.sourceInformation($composer2, "CC(remember):PluginScreens.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changed(listState) | $composer2.changed(sort$delegate) | $composer2.changed(submitted$delegate) | $composer2.changedInstance(ctx2);
            Object it$iv16 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv16 == Composer.Companion.getEmpty()) {
                Object value$iv18 = (Function2) new PluginScreensKt$PluginMarketScreen$1$1(listState, items2, loading$delegate, error$delegate, total$delegate, page$delegate, sort$delegate, submitted$delegate, ctx2, null);
                $composer2.updateRememberedValue(value$iv18);
                it$iv16 = value$iv18;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(listState, (Function2) it$iv16, $composer2, 0);
            MarketSort marketSortPluginMarketScreen$lambda$12 = PluginMarketScreen$lambda$12(sort$delegate);
            String strPluginMarketScreen$lambda$8 = PluginMarketScreen$lambda$8(submitted$delegate);
            Integer numValueOf = Integer.valueOf(PluginMarketScreen$lambda$40(reload$delegate));
            $composer2.startReplaceGroup(-249931326);
            ComposerKt.sourceInformation($composer2, "CC(remember):PluginScreens.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changed(sort$delegate) | $composer2.changed(submitted$delegate) | $composer2.changedInstance(ctx2) | $composer2.changed(listState) | $composer2.changedInstance(desktopIndex);
            Object it$iv17 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv17 == Composer.Companion.getEmpty()) {
                Object value$iv19 = (Function2) new PluginScreensKt$PluginMarketScreen$2$1(loading$delegate, error$delegate, sort$delegate, submitted$delegate, items2, ctx2, total$delegate, page$delegate, listState, desktopIndex, null);
                $composer2.updateRememberedValue(value$iv19);
                it$iv17 = value$iv19;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(marketSortPluginMarketScreen$lambda$12, strPluginMarketScreen$lambda$8, numValueOf, (Function2) it$iv17, $composer2, 0);
            Integer numValueOf2 = Integer.valueOf(items2.size());
            $composer2.startReplaceGroup(-249916983);
            ComposerKt.sourceInformation($composer2, "CC(remember):PluginScreens.kt#9igjgp");
            boolean invalid$iv4 = $composer2.changedInstance(ctx2);
            Object it$iv18 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv18 == Composer.Companion.getEmpty()) {
                items = items2;
                Object value$iv20 = (Function2) new PluginScreensKt$PluginMarketScreen$3$1(items, ctx2, null);
                $composer2.updateRememberedValue(value$iv20);
                it$iv18 = value$iv20;
            } else {
                items = items2;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(numValueOf2, (Function2) it$iv18, $composer2, 0);
            Unit unit = Unit.INSTANCE;
            $composer2.startReplaceGroup(-249913902);
            ComposerKt.sourceInformation($composer2, "CC(remember):PluginScreens.kt#9igjgp");
            boolean invalid$iv5 = $composer2.changedInstance(ctx2);
            Object it$iv19 = $composer2.rememberedValue();
            if (invalid$iv5 || it$iv19 == Composer.Companion.getEmpty()) {
                Object value$iv21 = (Function2) new PluginScreensKt$PluginMarketScreen$4$1(ctx2, null);
                $composer2.updateRememberedValue(value$iv21);
                it$iv19 = value$iv21;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2) it$iv19, $composer2, 6);
            final State mobileCatalog$delegate = SnapshotStateKt.collectAsState(DshMobileCatalog.INSTANCE.getEntries(), (CoroutineContext) null, $composer2, 0, 1);
            Iterable $this$filter$iv2 = (Iterable) items;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv2) {
                MarketPlugin p = (MarketPlugin) element$iv$iv;
                if (!PluginMarketScreen$lambda$16(oneClickOnly$delegate) || p.getOneClick()) {
                    $this$filter$iv = $this$filter$iv2;
                    ctx = ctx2;
                    z2 = Intrinsics.areEqual(PluginMarketScreen$lambda$20(tab$delegate), PluginCategories.ALL) || Intrinsics.areEqual(PluginCategories.INSTANCE.of(p), PluginMarketScreen$lambda$20(tab$delegate));
                    if (z2) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                    $this$filter$iv2 = $this$filter$iv;
                    ctx2 = ctx;
                } else {
                    $this$filter$iv = $this$filter$iv2;
                    ctx = ctx2;
                }
                if (z2) {
                    destination$iv$iv.add(element$iv$iv);
                }
                $this$filter$iv2 = $this$filter$iv;
                ctx2 = ctx;
            }
            final Context ctx3 = ctx2;
            final List filtered = (List) destination$iv$iv;
            List<MarketPlugin> $this$associate$iv = filtered;
            int $i$f$associate = 0;
            int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
            final Map destination$iv$iv2 = new LinkedHashMap(capacity$iv);
            for (MarketPlugin it : $this$associate$iv) {
                Iterable $this$associate$iv2 = $this$associate$iv;
                Pair pair = TuplesKt.to(it.getFullName(), PluginCompat.INSTANCE.verdict(it, PluginMarketScreen$lambda$43(installed$delegate).get(it.getFullName()), PluginMarketScreen$lambda$44(manifests$delegate).get(it.getFullName())).getKind());
                destination$iv$iv2.put(pair.getFirst(), pair.getSecond());
                $this$associate$iv = $this$associate$iv2;
                $i$f$associate = $i$f$associate;
                sort$delegate = sort$delegate;
                str = str;
                oneClickOnly$delegate = oneClickOnly$delegate;
                capacity$iv = capacity$iv;
            }
            final MutableState sort$delegate2 = sort$delegate;
            String str2 = str;
            final MutableState oneClickOnly$delegate2 = oneClickOnly$delegate;
            List $this$filter$iv3 = filtered;
            Collection destination$iv$iv3 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv3) {
                MarketPlugin it2 = (MarketPlugin) element$iv$iv2;
                Iterable $this$filter$iv4 = $this$filter$iv3;
                if (destination$iv$iv2.get(it2.getFullName()) == PluginCompat.Fit.PHONE || destination$iv$iv2.get(it2.getFullName()) == PluginCompat.Fit.PARTIAL) {
                    destination$iv$iv3.add(element$iv$iv2);
                }
                $this$filter$iv3 = $this$filter$iv4;
            }
            final List phone = (List) destination$iv$iv3;
            List $this$filter$iv5 = filtered;
            int $i$f$filter2 = 0;
            Collection destination$iv$iv4 = new ArrayList();
            for (Object element$iv$iv3 : $this$filter$iv5) {
                MarketPlugin it3 = (MarketPlugin) element$iv$iv3;
                Iterable $this$filter$iv6 = $this$filter$iv5;
                PluginCompat.Fit p0 = (PluginCompat.Fit) destination$iv$iv2.get(it3.getFullName());
                if (p0 != null) {
                    $i$f$filter = $i$f$filter2;
                    z = PluginCompat.INSTANCE.notPhone(p0);
                    if (z) {
                        destination$iv$iv4.add(element$iv$iv3);
                    }
                    $this$filter$iv5 = $this$filter$iv6;
                    $i$f$filter2 = $i$f$filter;
                } else {
                    $i$f$filter = $i$f$filter2;
                }
                if (z) {
                    destination$iv$iv4.add(element$iv$iv3);
                }
                $this$filter$iv5 = $this$filter$iv6;
                $i$f$filter2 = $i$f$filter;
            }
            final List desktop = (List) destination$iv$iv4;
            List $this$filter$iv7 = filtered;
            int $i$f$filter3 = 0;
            Collection destination$iv$iv5 = new ArrayList();
            for (Object element$iv$iv4 : $this$filter$iv7) {
                MarketPlugin it4 = (MarketPlugin) element$iv$iv4;
                Iterable $this$filter$iv8 = $this$filter$iv7;
                int $i$f$filter4 = $i$f$filter3;
                if (destination$iv$iv2.get(it4.getFullName()) == PluginCompat.Fit.UNVERIFIED) {
                    destination$iv$iv5.add(element$iv$iv4);
                }
                $this$filter$iv7 = $this$filter$iv8;
                $i$f$filter3 = $i$f$filter4;
            }
            final List unverified = (List) destination$iv$iv5;
            desktopIndex[0] = Math.max(phone.size(), 1) + 4;
            CompositionLocal this_$iv2 = GlassTabBarKt.getLocalGlassBottomInset();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(this_$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            float arg0$iv = ((Dp) objConsume2).unbox-impl();
            float other$iv = WindowInsetsKt.asPaddingValues(WindowInsets_androidKt.getNavigationBars(WindowInsets.Companion, $composer2, 6), $composer2, 0).calculateBottomPadding-D9Ej5fM();
            float arg0$iv2 = Dp.constructor-impl(arg0$iv + other$iv);
            Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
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
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                localMap$iv$iv = localMap$iv$iv2;
                measurePolicy$iv = measurePolicy$iv2;
            } else {
                localMap$iv$iv = localMap$iv$iv2;
                measurePolicy$iv = measurePolicy$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i2 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1000994866, "C260@12988L44,261@13152L2960,261@13041L3071:PluginScreens.kt#hwx2u1");
                final SnapshotStateList items3 = items;
                MibotUiKt.MibotTopBar("插件市场", function0, (Function3) null, $composer2, (($dirty2 << 3) & 112) | 6, 4);
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                float other$iv2 = Dp.constructor-impl(24);
                PaddingValues paddingValues = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, 0.0f, 0.0f, Dp.constructor-impl(arg0$iv2 + other$iv2), 7, (Object) null);
                $composer2.startReplaceGroup(-2110495055);
                ComposerKt.sourceInformation($composer2, str2);
                invalid$iv = $composer2.changed(query$delegate) | $composer2.changed(submitted$delegate) | $composer2.changed(sort$delegate2) | $composer2.changed(oneClickOnly$delegate2) | $composer2.changed(tab$delegate) | $composer2.changed(trError$delegate) | $composer2.changed(noticeDismissed$delegate) | $composer2.changedInstance(filtered) | $composer2.changedInstance(phone) | $composer2.changed(installed$delegate) | $composer2.changed(downloads$delegate) | (($dirty2 & 112) == 32) | $composer2.changedInstance(scope) | $composer2.changedInstance(ctx3) | $composer2.changedInstance(destination$iv$iv2) | $composer2.changed(mobileCatalog$delegate) | $composer2.changedInstance(desktop) | $composer2.changedInstance(unverified);
                Object it$iv20 = $composer2.rememberedValue();
                if (!invalid$iv || it$iv20 == Composer.Companion.getEmpty()) {
                    value$iv = new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda5
                        public final Object invoke(Object obj) {
                            return PluginScreensKt.PluginMarketScreen$lambda$79$lambda$78$lambda$77(filtered, phone, desktop, unverified, items3, query$delegate, submitted$delegate, sort$delegate2, oneClickOnly$delegate2, tab$delegate, noticeDismissed$delegate, total$delegate, loading$delegate, trError$delegate, error$delegate, reload$delegate, busy, showOriginal, function1, scope, ctx3, destination$iv$iv2, installed$delegate, downloads$delegate, mobileCatalog$delegate, page$delegate, (LazyListScope) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv20;
                }
                $composer2.endReplaceGroup();
                LazyDslKt.LazyColumn(modifierFillMaxSize$default, listState, paddingValues, false, (Arrangement.Vertical) null, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) value$iv, $composer2, 6, 504);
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
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            int i4 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1000994866, "C260@12988L44,261@13152L2960,261@13041L3071:PluginScreens.kt#hwx2u1");
            final SnapshotStateList items4 = items;
            MibotUiKt.MibotTopBar("插件市场", function0, (Function3) null, $composer2, (($dirty2 << 3) & 112) | 6, 4);
            Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            float other$iv3 = Dp.constructor-impl(24);
            PaddingValues paddingValues2 = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, 0.0f, 0.0f, Dp.constructor-impl(arg0$iv2 + other$iv3), 7, (Object) null);
            $composer2.startReplaceGroup(-2110495055);
            ComposerKt.sourceInformation($composer2, str2);
            invalid$iv = $composer2.changed(query$delegate) | $composer2.changed(submitted$delegate) | $composer2.changed(sort$delegate2) | $composer2.changed(oneClickOnly$delegate2) | $composer2.changed(tab$delegate) | $composer2.changed(trError$delegate) | $composer2.changed(noticeDismissed$delegate) | $composer2.changedInstance(filtered) | $composer2.changedInstance(phone) | $composer2.changed(installed$delegate) | $composer2.changed(downloads$delegate) | (($dirty2 & 112) == 32) | $composer2.changedInstance(scope) | $composer2.changedInstance(ctx3) | $composer2.changedInstance(destination$iv$iv2) | $composer2.changed(mobileCatalog$delegate) | $composer2.changedInstance(desktop) | $composer2.changedInstance(unverified);
            Object it$iv21 = $composer2.rememberedValue();
            if (invalid$iv) {
            }
            value$iv = new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj) {
                    return PluginScreensKt.PluginMarketScreen$lambda$79$lambda$78$lambda$77(filtered, phone, desktop, unverified, items4, query$delegate, submitted$delegate, sort$delegate2, oneClickOnly$delegate2, tab$delegate, noticeDismissed$delegate, total$delegate, loading$delegate, trError$delegate, error$delegate, reload$delegate, busy, showOriginal, function1, scope, ctx3, destination$iv$iv2, installed$delegate, downloads$delegate, mobileCatalog$delegate, page$delegate, (LazyListScope) obj);
                }
            };
            $composer2.updateRememberedValue(value$iv);
            $composer2.endReplaceGroup();
            LazyDslKt.LazyColumn(modifierFillMaxSize$default2, listState, paddingValues2, false, (Arrangement.Vertical) null, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) value$iv, $composer2, 6, 504);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda6
                public final Object invoke(Object obj, Object obj2) {
                    return PluginScreensKt.PluginMarketScreen$lambda$80(function0, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState PluginMarketScreen$lambda$3$lambda$2() {
        return SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PluginMarketScreen$lambda$4(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState PluginMarketScreen$lambda$7$lambda$6() {
        return SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    private static final String PluginMarketScreen$lambda$8(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState PluginMarketScreen$lambda$11$lambda$10() {
        return SnapshotStateKt.mutableStateOf$default(MarketSort.STARS, (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MarketSort PluginMarketScreen$lambda$12(MutableState<MarketSort> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (MarketSort) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState PluginMarketScreen$lambda$15$lambda$14() {
        return SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PluginMarketScreen$lambda$16(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PluginMarketScreen$lambda$17(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState PluginMarketScreen$lambda$19$lambda$18() {
        String pendingTab = PluginMarketNav.INSTANCE.getPendingTab();
        if (pendingTab == null) {
            pendingTab = PluginCategories.ALL;
        }
        return SnapshotStateKt.mutableStateOf$default(pendingTab, (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PluginMarketScreen$lambda$20(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState PluginMarketScreen$lambda$23$lambda$22() {
        return SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PluginMarketScreen$lambda$24(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PluginMarketScreen$lambda$25(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int PluginMarketScreen$lambda$28(MutableIntState $page$delegate) {
        IntState $this$getValue$iv = (IntState) $page$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int PluginMarketScreen$lambda$31(MutableIntState $total$delegate) {
        IntState $this$getValue$iv = (IntState) $total$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PluginMarketScreen$lambda$34(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private static final void PluginMarketScreen$lambda$35(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PluginMarketScreen$lambda$37(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int PluginMarketScreen$lambda$40(MutableIntState $reload$delegate) {
        IntState $this$getValue$iv = (IntState) $reload$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, InstalledPlugin> PluginMarketScreen$lambda$43(State<? extends Map<String, InstalledPlugin>> state) {
        Object thisObj$iv = state.getValue();
        return (Map) thisObj$iv;
    }

    private static final Map<String, ManifestFacts> PluginMarketScreen$lambda$44(State<? extends Map<String, ManifestFacts>> state) {
        Object thisObj$iv = state.getValue();
        return (Map) thisObj$iv;
    }

    private static final Map<String, PluginInstaller.Dl> PluginMarketScreen$lambda$45(State<? extends Map<String, PluginInstaller.Dl>> state) {
        Object thisObj$iv = state.getValue();
        return (Map) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PluginMarketScreen$lambda$46(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:39:0x0110 A[LOOP:0: B:37:0x010a->B:39:0x0110, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0149  */
    /* JADX WARN: Code duplicated, block: B:45:0x015f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0179 A[LOOP:2: B:48:0x0173->B:50:0x0179, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x01cc A[LOOP:3: B:52:0x01c6->B:54:0x01cc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x01f7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:60:0x0200  */
    /* JADX WARN: Code duplicated, block: B:63:0x0209  */
    /* JADX WARN: Code duplicated, block: B:65:0x0210  */
    /* JADX WARN: Code duplicated, block: B:76:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object PluginMarketScreen$load(MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<MarketSort> mutableState3, MutableState<String> mutableState4, SnapshotStateList<MarketPlugin> snapshotStateList, Context ctx, MutableIntState mutableIntState, MutableIntState page$delegate, int i, Continuation<? super Unit> continuation) {
        PluginScreensKt$PluginMarketScreen$load$1 pluginScreensKt$PluginMarketScreen$load$1;
        MutableState<Boolean> mutableState5;
        MutableIntState total$delegate;
        SnapshotStateList<MarketPlugin> snapshotStateList2;
        int next;
        MutableState<String> mutableState6;
        MutableIntState page$delegate2;
        Context ctx2;
        Object objList$default;
        Object obj;
        Collection destination$iv$iv;
        HashSet seen;
        int $i$f$filter;
        Collection destination$iv$iv2;
        int $i$f$forEach;
        PluginTranslator pluginTranslator;
        Collection destination$iv$iv3;
        Object obj2;
        MutableState<String> mutableState7;
        MutableState<Boolean> mutableState8;
        Throwable it;
        String message;
        if (continuation instanceof PluginScreensKt$PluginMarketScreen$load$1) {
            pluginScreensKt$PluginMarketScreen$load$1 = (PluginScreensKt$PluginMarketScreen$load$1) continuation;
            if ((pluginScreensKt$PluginMarketScreen$load$1.label & Integer.MIN_VALUE) != 0) {
                pluginScreensKt$PluginMarketScreen$load$1.label -= Integer.MIN_VALUE;
            } else {
                pluginScreensKt$PluginMarketScreen$load$1 = new PluginScreensKt$PluginMarketScreen$load$1(continuation);
            }
        } else {
            pluginScreensKt$PluginMarketScreen$load$1 = new PluginScreensKt$PluginMarketScreen$load$1(continuation);
        }
        PluginScreensKt$PluginMarketScreen$load$1 pluginScreensKt$PluginMarketScreen$load$2 = pluginScreensKt$PluginMarketScreen$load$1;
        Object $result = pluginScreensKt$PluginMarketScreen$load$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (pluginScreensKt$PluginMarketScreen$load$2.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                mutableState5 = mutableState;
                total$delegate = mutableIntState;
                snapshotStateList2 = snapshotStateList;
                next = i;
                mutableState6 = mutableState2;
                PluginMarketScreen$lambda$35(mutableState5, true);
                mutableState6.setValue(null);
                try {
                    Result.Companion companion = Result.Companion;
                    SkillHubApi skillHubApi = SkillHubApi.INSTANCE;
                    MarketSort marketSortPluginMarketScreen$lambda$12 = PluginMarketScreen$lambda$12(mutableState3);
                    String strPluginMarketScreen$lambda$8 = PluginMarketScreen$lambda$8(mutableState4);
                    if (StringsKt.isBlank(strPluginMarketScreen$lambda$8)) {
                        strPluginMarketScreen$lambda$8 = null;
                    }
                    pluginScreensKt$PluginMarketScreen$load$2.L$0 = mutableState5;
                    pluginScreensKt$PluginMarketScreen$load$2.L$1 = mutableState6;
                    pluginScreensKt$PluginMarketScreen$load$2.L$2 = snapshotStateList2;
                    pluginScreensKt$PluginMarketScreen$load$2.L$3 = ctx;
                    pluginScreensKt$PluginMarketScreen$load$2.L$4 = total$delegate;
                    pluginScreensKt$PluginMarketScreen$load$2.L$5 = page$delegate;
                    pluginScreensKt$PluginMarketScreen$load$2.I$0 = next;
                    pluginScreensKt$PluginMarketScreen$load$2.label = 1;
                    objList$default = SkillHubApi.list$default(skillHubApi, next, marketSortPluginMarketScreen$lambda$12, strPluginMarketScreen$lambda$8, 0, pluginScreensKt$PluginMarketScreen$load$2, 8, null);
                    if (objList$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    page$delegate2 = page$delegate;
                    ctx2 = ctx;
                    obj = Result.constructor-impl((SkillHubApi.Page) objList$default);
                    if (Result.isSuccess-impl(obj)) {
                        SkillHubApi.Page pg = (SkillHubApi.Page) obj;
                        if (next == 1) {
                            snapshotStateList2.clear();
                        }
                        Iterable $this$map$iv = (Iterable) snapshotStateList2;
                        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                        for (Object item$iv$iv : $this$map$iv) {
                            destination$iv$iv.add(((MarketPlugin) item$iv$iv).getFullName());
                        }
                        seen = CollectionsKt.toHashSet((List) destination$iv$iv);
                        Iterable $this$filterTo$iv$iv = pg.getItems();
                        $i$f$filter = 0;
                        destination$iv$iv2 = new ArrayList();
                        for (Object element$iv$iv : $this$filterTo$iv$iv) {
                            int $i$f$filter2 = $i$f$filter;
                            if (seen.add(((MarketPlugin) element$iv$iv).getFullName())) {
                                destination$iv$iv2.add(element$iv$iv);
                            }
                            $i$f$filter = $i$f$filter2;
                        }
                        Iterable $this$forEach$iv = (List) destination$iv$iv2;
                        $i$f$forEach = 0;
                        for (Object element$iv : $this$forEach$iv) {
                            MarketPlugin it2 = (MarketPlugin) element$iv;
                            Object element$iv2 = snapshotStateList2;
                            ((Collection) element$iv2).add(it2);
                            MarketCache.INSTANCE.getByName().put(it2.getFullName(), it2);
                            $i$f$forEach = $i$f$forEach;
                        }
                        total$delegate.setIntValue(pg.getTotal());
                        page$delegate2.setIntValue(next);
                        pluginTranslator = PluginTranslator.INSTANCE;
                        Iterable $this$map$iv2 = pg.getItems();
                        destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                        for (Object item$iv$iv2 : $this$map$iv2) {
                            destination$iv$iv3.add(((MarketPlugin) item$iv$iv2).getDescription());
                        }
                        pluginScreensKt$PluginMarketScreen$load$2.L$0 = mutableState5;
                        pluginScreensKt$PluginMarketScreen$load$2.L$1 = mutableState6;
                        pluginScreensKt$PluginMarketScreen$load$2.L$2 = obj;
                        pluginScreensKt$PluginMarketScreen$load$2.L$3 = null;
                        pluginScreensKt$PluginMarketScreen$load$2.L$4 = null;
                        pluginScreensKt$PluginMarketScreen$load$2.L$5 = null;
                        pluginScreensKt$PluginMarketScreen$load$2.label = 2;
                        if (pluginTranslator.translateDescriptions(ctx2, (List) destination$iv$iv3, pluginScreensKt$PluginMarketScreen$load$2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj2 = obj;
                        mutableState7 = mutableState6;
                        mutableState8 = mutableState5;
                        obj = obj2;
                        mutableState6 = mutableState7;
                        mutableState5 = mutableState8;
                    }
                    it = Result.exceptionOrNull-impl(obj);
                    if (it != null) {
                        message = it.getMessage();
                        if (message == null) {
                            message = "网络错误";
                        }
                        mutableState6.setValue("加载失败：" + message);
                    }
                    PluginMarketScreen$lambda$35(mutableState5, false);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    th = th;
                    page$delegate2 = page$delegate;
                    ctx2 = ctx;
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                break;
            case OmegaControl.AUTONOMY_SEMI /* 1 */:
                next = pluginScreensKt$PluginMarketScreen$load$2.I$0;
                page$delegate2 = (MutableIntState) pluginScreensKt$PluginMarketScreen$load$2.L$5;
                total$delegate = (MutableIntState) pluginScreensKt$PluginMarketScreen$load$2.L$4;
                ctx2 = (Context) pluginScreensKt$PluginMarketScreen$load$2.L$3;
                snapshotStateList2 = (SnapshotStateList) pluginScreensKt$PluginMarketScreen$load$2.L$2;
                mutableState6 = (MutableState) pluginScreensKt$PluginMarketScreen$load$2.L$1;
                mutableState5 = (MutableState) pluginScreensKt$PluginMarketScreen$load$2.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    objList$default = $result;
                    obj = Result.constructor-impl((SkillHubApi.Page) objList$default);
                    break;
                } catch (Throwable th2) {
                    th = th2;
                    Result.Companion companion3 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Result.isSuccess-impl(obj)) {
                    SkillHubApi.Page pg2 = (SkillHubApi.Page) obj;
                    if (next == 1) {
                        snapshotStateList2.clear();
                    }
                    Iterable $this$map$iv3 = (Iterable) snapshotStateList2;
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
                    while (r19.hasNext()) {
                        destination$iv$iv.add(((MarketPlugin) item$iv$iv).getFullName());
                    }
                    seen = CollectionsKt.toHashSet((List) destination$iv$iv);
                    Iterable $this$filterTo$iv$iv2 = pg2.getItems();
                    $i$f$filter = 0;
                    destination$iv$iv2 = new ArrayList();
                    while (r19.hasNext()) {
                        int $i$f$filter3 = $i$f$filter;
                        if (seen.add(((MarketPlugin) element$iv$iv).getFullName())) {
                            destination$iv$iv2.add(element$iv$iv);
                        }
                        $i$f$filter = $i$f$filter3;
                    }
                    Iterable $this$forEach$iv2 = (List) destination$iv$iv2;
                    $i$f$forEach = 0;
                    while (r5.hasNext()) {
                        MarketPlugin it3 = (MarketPlugin) element$iv;
                        Object element$iv3 = snapshotStateList2;
                        ((Collection) element$iv3).add(it3);
                        MarketCache.INSTANCE.getByName().put(it3.getFullName(), it3);
                        $i$f$forEach = $i$f$forEach;
                    }
                    total$delegate.setIntValue(pg2.getTotal());
                    page$delegate2.setIntValue(next);
                    pluginTranslator = PluginTranslator.INSTANCE;
                    Iterable $this$map$iv4 = pg2.getItems();
                    destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10));
                    while (r8.hasNext()) {
                        destination$iv$iv3.add(((MarketPlugin) item$iv$iv2).getDescription());
                    }
                    pluginScreensKt$PluginMarketScreen$load$2.L$0 = mutableState5;
                    pluginScreensKt$PluginMarketScreen$load$2.L$1 = mutableState6;
                    pluginScreensKt$PluginMarketScreen$load$2.L$2 = obj;
                    pluginScreensKt$PluginMarketScreen$load$2.L$3 = null;
                    pluginScreensKt$PluginMarketScreen$load$2.L$4 = null;
                    pluginScreensKt$PluginMarketScreen$load$2.L$5 = null;
                    pluginScreensKt$PluginMarketScreen$load$2.label = 2;
                    if (pluginTranslator.translateDescriptions(ctx2, (List) destination$iv$iv3, pluginScreensKt$PluginMarketScreen$load$2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj2 = obj;
                    mutableState7 = mutableState6;
                    mutableState8 = mutableState5;
                    obj = obj2;
                    mutableState6 = mutableState7;
                    mutableState5 = mutableState8;
                }
                it = Result.exceptionOrNull-impl(obj);
                if (it != null) {
                    message = it.getMessage();
                    if (message == null) {
                        message = "网络错误";
                    }
                    mutableState6.setValue("加载失败：" + message);
                }
                PluginMarketScreen$lambda$35(mutableState5, false);
                return Unit.INSTANCE;
            case OmegaControl.AUTONOMY_FULL /* 2 */:
                obj2 = pluginScreensKt$PluginMarketScreen$load$2.L$2;
                mutableState7 = (MutableState) pluginScreensKt$PluginMarketScreen$load$2.L$1;
                mutableState8 = (MutableState) pluginScreensKt$PluginMarketScreen$load$2.L$0;
                ResultKt.throwOnFailure($result);
                obj = obj2;
                mutableState6 = mutableState7;
                mutableState5 = mutableState8;
                it = Result.exceptionOrNull-impl(obj);
                if (it != null) {
                    message = it.getMessage();
                    if (message == null) {
                        message = "网络错误";
                    }
                    mutableState6.setValue("加载失败：" + message);
                }
                PluginMarketScreen$lambda$35(mutableState5, false);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private static final Set<String> PluginMarketScreen$lambda$62(State<? extends Set<String>> state) {
        Object thisObj$iv = state.getValue();
        return (Set) thisObj$iv;
    }

    private static final void PluginMarketScreen$install(SnapshotStateMap<String, String> snapshotStateMap, CoroutineScope scope, Context ctx, MarketPlugin p) {
        if (snapshotStateMap.containsKey(p.getFullName())) {
            return;
        }
        ((Map) snapshotStateMap).put(p.getFullName(), "准备中");
        BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new PluginScreensKt$PluginMarketScreen$install$1(ctx, p, snapshotStateMap, null), 3, (Object) null);
    }

    private static final void PluginMarketScreen$convert(SnapshotStateMap<String, String> snapshotStateMap, CoroutineScope scope, Context ctx, State<? extends Map<String, InstalledPlugin>> state, MarketPlugin p) {
        if (snapshotStateMap.containsKey(p.getFullName())) {
            return;
        }
        ((Map) snapshotStateMap).put(p.getFullName(), "准备中");
        BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new PluginScreensKt$PluginMarketScreen$convert$1(p, ctx, snapshotStateMap, state, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void PluginMarketScreen$Rows(final SnapshotStateMap<String, String> snapshotStateMap, final SnapshotStateMap<String, Boolean> snapshotStateMap2, final Function1<? super String, Unit> function1, final CoroutineScope scope, final Context ctx, Map<String, ? extends PluginCompat.Fit> map, final State<? extends Map<String, InstalledPlugin>> state, State<? extends Map<String, PluginInstaller.Dl>> state2, State<? extends Set<String>> state3, List<MarketPlugin> list, boolean convertible, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Function0 function0;
        String str;
        Composer composer = $composer;
        composer.startReplaceGroup(-330526842);
        ComposerKt.sourceInformation(composer, "C(Rows)P(1)*249@12293L63,250@12383L22,250@12419L14,247@12130L731:PluginScreens.kt#hwx2u1");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-330526842, $changed, -1, "com.openminis.app.mibot.plugins.PluginMarketScreen.Rows (PluginScreens.kt:245)");
        }
        List<MarketPlugin> $this$forEachIndexed$iv = list;
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv2 = index$iv + 1;
            if (index$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final MarketPlugin p = (MarketPlugin) item$iv;
            int i = index$iv;
            InstalledPlugin installedPlugin = PluginMarketScreen$lambda$43(state).get(p.getFullName());
            String str2 = (String) snapshotStateMap.get(p.getFullName());
            PluginInstaller.Dl dl = PluginMarketScreen$lambda$45(state2).get(p.getFullName());
            boolean zAreEqual = Intrinsics.areEqual(snapshotStateMap2.get(p.getFullName()), true);
            composer.startReplaceGroup(-504260125);
            ComposerKt.sourceInformation(composer, "CC(remember):PluginScreens.kt#9igjgp");
            boolean invalid$iv = composer.changedInstance(p);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda36
                    public final Object invoke() {
                        return PluginScreensKt.PluginMarketScreen$Rows$lambda$76$lambda$69$lambda$68(snapshotStateMap2, p);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            Function0 function2 = (Function0) it$iv;
            $composer.endReplaceGroup();
            composer.startReplaceGroup(-504257286);
            ComposerKt.sourceInformation(composer, "CC(remember):PluginScreens.kt#9igjgp");
            boolean invalid$iv2 = composer.changed(function1) | composer.changedInstance(p);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda37
                    public final Object invoke() {
                        return PluginScreensKt.PluginMarketScreen$Rows$lambda$76$lambda$71$lambda$70(function1, p);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            Function0 function3 = (Function0) it$iv2;
            $composer.endReplaceGroup();
            composer.startReplaceGroup(-504256142);
            ComposerKt.sourceInformation(composer, "CC(remember):PluginScreens.kt#9igjgp");
            boolean invalid$iv3 = composer.changedInstance(scope) | composer.changedInstance(ctx) | composer.changedInstance(p);
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda38
                    public final Object invoke() {
                        return PluginScreensKt.PluginMarketScreen$Rows$lambda$76$lambda$73$lambda$72(p, snapshotStateMap, scope, ctx);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            Function0 function4 = (Function0) it$iv3;
            $composer.endReplaceGroup();
            composer.startReplaceGroup(-1313403662);
            ComposerKt.sourceInformation(composer, "251@12579L14");
            if (!convertible || map.get(p.getFullName()) == PluginCompat.Fit.UNSUPPORTED || map.get(p.getFullName()) == PluginCompat.Fit.PENDING) {
                i = i;
                function0 = null;
            } else {
                composer.startReplaceGroup(-504251022);
                ComposerKt.sourceInformation(composer, "CC(remember):PluginScreens.kt#9igjgp");
                boolean invalid$iv4 = composer.changedInstance(scope) | composer.changed(state) | composer.changedInstance(ctx) | composer.changedInstance(p);
                Object value$iv4 = $composer.rememberedValue();
                if (invalid$iv4 || value$iv4 == Composer.Companion.getEmpty()) {
                    value$iv4 = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda39
                        public final Object invoke() {
                            return PluginScreensKt.PluginMarketScreen$Rows$lambda$76$lambda$75$lambda$74(p, snapshotStateMap, scope, ctx, state);
                        }
                    };
                    $composer.updateRememberedValue(value$iv4);
                }
                function0 = (Function0) value$iv4;
                $composer.endReplaceGroup();
            }
            $composer.endReplaceGroup();
            PluginCompat.Fit fit = map.get(p.getFullName());
            switch (fit == null ? -1 : WhenMappings.$EnumSwitchMapping$0[fit.ordinal()]) {
                case OmegaControl.AUTONOMY_SEMI /* 1 */:
                    str = "待支持";
                    break;
                case OmegaControl.AUTONOMY_FULL /* 2 */:
                    str = "不支持";
                    break;
                case 3:
                    str = "部分可用";
                    break;
                default:
                    str = null;
                    break;
            }
            Set<String> setPluginMarketScreen$lambda$62 = PluginMarketScreen$lambda$62(state3);
            String lowerCase = p.getFullName().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Composer composer2 = composer;
            MarketRow(p, installedPlugin, str2, dl, zAreEqual, function2, function3, function4, function0, str, setPluginMarketScreen$lambda$62.contains(lowerCase), $composer, 0, 0, 0);
            composer2.startReplaceGroup(-1313390600);
            ComposerKt.sourceInformation(composer2, "255@12898L27");
            if (i < CollectionsKt.getLastIndex(list)) {
                m124HairlinekHDZbjc(TextInset, composer2, 6, 0);
            }
            $composer.endReplaceGroup();
            composer = composer2;
            index$iv = index$iv2;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PluginMarketScreen$Rows$lambda$76$lambda$69$lambda$68(SnapshotStateMap $showOriginal, MarketPlugin $p) {
        ((Map) $showOriginal).put($p.getFullName(), Boolean.valueOf(!Intrinsics.areEqual($showOriginal.get($p.getFullName()), true)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PluginMarketScreen$Rows$lambda$76$lambda$71$lambda$70(Function1 $onOpen, MarketPlugin $p) {
        $onOpen.invoke($p.getFullName());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PluginMarketScreen$Rows$lambda$76$lambda$73$lambda$72(MarketPlugin $p, SnapshotStateMap $busy, CoroutineScope $scope, Context $ctx) {
        PluginMarketScreen$install($busy, $scope, $ctx, $p);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PluginMarketScreen$Rows$lambda$76$lambda$75$lambda$74(MarketPlugin $p, SnapshotStateMap $busy, CoroutineScope $scope, Context $ctx, State $installed$delegate) {
        PluginMarketScreen$convert($busy, $scope, $ctx, $installed$delegate, $p);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PluginMarketScreen$lambda$79$lambda$78$lambda$77(List $filtered, final List $phone, final List $desktop, final List $unverified, SnapshotStateList $items, MutableState $query$delegate, MutableState $submitted$delegate, MutableState $sort$delegate, MutableState $oneClickOnly$delegate, MutableState $tab$delegate, MutableState $noticeDismissed$delegate, MutableIntState $total$delegate, MutableState $loading$delegate, State $trError$delegate, MutableState $error$delegate, MutableIntState $reload$delegate, final SnapshotStateMap $busy, final SnapshotStateMap $showOriginal, final Function1 $onOpen, final CoroutineScope $scope, final Context $ctx, final Map $fit, final State $installed$delegate, final State $downloads$delegate, final State $mobileCatalog$delegate, MutableIntState $page$delegate, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default($this$LazyColumn, "search", (Object) null, ComposableLambdaKt.composableLambdaInstance(792632462, true, new PluginScreensKt$PluginMarketScreen$5$1$1$1($query$delegate, $submitted$delegate)), 2, (Object) null);
        LazyListScope.stickyHeader$default($this$LazyColumn, "filters", (Object) null, ComposableLambdaKt.composableLambdaInstance(546329754, true, new PluginScreensKt$PluginMarketScreen$5$1$1$2($sort$delegate, $oneClickOnly$delegate, $tab$delegate)), 2, (Object) null);
        LazyListScope.item$default($this$LazyColumn, "status", (Object) null, ComposableLambdaKt.composableLambdaInstance(-1577641275, true, new PluginScreensKt$PluginMarketScreen$5$1$1$3($noticeDismissed$delegate, $items, $total$delegate, $loading$delegate, $trError$delegate, $error$delegate, $reload$delegate)), 2, (Object) null);
        if (!$filtered.isEmpty()) {
            LazyListScope.item$default($this$LazyColumn, "h-phone", (Object) null, ComposableLambdaKt.composableLambdaInstance(-460080919, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginMarketScreen$5$1$1$4
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                    Intrinsics.checkNotNullParameter($this$item, "$this$item");
                    ComposerKt.sourceInformation($composer, "C280@14438L82:PluginScreens.kt#hwx2u1");
                    if (($changed & 17) == 16 && $composer.getSkipping()) {
                        $composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-460080919, $changed, -1, "com.openminis.app.mibot.plugins.PluginMarketScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PluginScreens.kt:280)");
                    }
                    PluginScreensKt.SectionHeader("手机能用 / 部分可用", $phone.size(), "在 Omega 沙箱或原生适配中可用；部分可用 = 工具可用、桌面界面不显示", $composer, 390);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), 2, (Object) null);
            if ($phone.isEmpty()) {
                LazyListScope.item$default($this$LazyColumn, "e-phone", (Object) null, ComposableSingletons$PluginScreensKt.INSTANCE.m97getLambda1$app_githubDebug(), 2, (Object) null);
            } else {
                LazyListScope.item$default($this$LazyColumn, "r-phone", (Object) null, ComposableLambdaKt.composableLambdaInstance(-145803635, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginMarketScreen$5$1$1$5
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) throws NoWhenBranchMatchedException {
                        invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
                        Function0 factory$iv$iv$iv;
                        Intrinsics.checkNotNullParameter($this$item, "$this$item");
                        ComposerKt.sourceInformation($composer, "C282@14661L43:PluginScreens.kt#hwx2u1");
                        if (($changed & 17) == 16 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-145803635, $changed, -1, "com.openminis.app.mibot.plugins.PluginMarketScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PluginScreens.kt:282)");
                        }
                        List<MarketPlugin> list = $phone;
                        SnapshotStateMap<String, String> snapshotStateMap = $busy;
                        SnapshotStateMap<String, Boolean> snapshotStateMap2 = $showOriginal;
                        Function1<String, Unit> function1 = $onOpen;
                        CoroutineScope coroutineScope = $scope;
                        Context context = $ctx;
                        Map<String, PluginCompat.Fit> map = $fit;
                        State<Map<String, InstalledPlugin>> state = $installed$delegate;
                        State<Map<String, PluginInstaller.Dl>> state2 = $downloads$delegate;
                        State<Set<String>> state3 = $mobileCatalog$delegate;
                        ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier modifier$iv = Modifier.Companion;
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                        int $i$f$Column = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, $i$f$Column);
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
                        ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                        int i2 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, 1978313638, "C282@14670L32:PluginScreens.kt#hwx2u1");
                        PluginScreensKt.PluginMarketScreen$Rows(snapshotStateMap, snapshotStateMap2, function1, coroutineScope, context, map, state, state2, state3, list, false, $composer, 48);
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
                }), 2, (Object) null);
            }
            LazyListScope.item$default($this$LazyColumn, "h-desktop", (Object) null, ComposableLambdaKt.composableLambdaInstance(-563536288, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginMarketScreen$5$1$1$6
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                    Intrinsics.checkNotNullParameter($this$item, "$this$item");
                    ComposerKt.sourceInformation($composer, "C283@14749L63:PluginScreens.kt#hwx2u1");
                    if (($changed & 17) == 16 && $composer.getSkipping()) {
                        $composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-563536288, $changed, -1, "com.openminis.app.mibot.plugins.PluginMarketScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PluginScreens.kt:283)");
                    }
                    PluginScreensKt.SectionHeader("待支持 / 需电脑", $desktop.size(), "DSH 宿主尚缺服务、桌面专用或不支持", $composer, 390);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), 2, (Object) null);
            if ($desktop.isEmpty()) {
                LazyListScope.item$default($this$LazyColumn, "e-desktop", (Object) null, ComposableSingletons$PluginScreensKt.INSTANCE.m98getLambda2$app_githubDebug(), 2, (Object) null);
            } else {
                LazyListScope.item$default($this$LazyColumn, "r-desktop", (Object) null, ComposableLambdaKt.composableLambdaInstance(809222916, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginMarketScreen$5$1$1$7
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) throws NoWhenBranchMatchedException {
                        invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
                        Function0 factory$iv$iv$iv;
                        Intrinsics.checkNotNullParameter($this$item, "$this$item");
                        ComposerKt.sourceInformation($composer, "C285@14944L44:PluginScreens.kt#hwx2u1");
                        if (($changed & 17) == 16 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(809222916, $changed, -1, "com.openminis.app.mibot.plugins.PluginMarketScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PluginScreens.kt:285)");
                        }
                        List<MarketPlugin> list = $desktop;
                        SnapshotStateMap<String, String> snapshotStateMap = $busy;
                        SnapshotStateMap<String, Boolean> snapshotStateMap2 = $showOriginal;
                        Function1<String, Unit> function1 = $onOpen;
                        CoroutineScope coroutineScope = $scope;
                        Context context = $ctx;
                        Map<String, PluginCompat.Fit> map = $fit;
                        State<Map<String, InstalledPlugin>> state = $installed$delegate;
                        State<Map<String, PluginInstaller.Dl>> state2 = $downloads$delegate;
                        State<Set<String>> state3 = $mobileCatalog$delegate;
                        ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier modifier$iv = Modifier.Companion;
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                        int $i$f$Column = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, $i$f$Column);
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
                        ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                        int i2 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, 1978594405, "C285@14953L33:PluginScreens.kt#hwx2u1");
                        PluginScreensKt.PluginMarketScreen$Rows(snapshotStateMap, snapshotStateMap2, function1, coroutineScope, context, map, state, state2, state3, list, true, $composer, 48);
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
                }), 2, (Object) null);
            }
            if (!$unverified.isEmpty()) {
                LazyListScope.item$default($this$LazyColumn, "h-unv", (Object) null, ComposableLambdaKt.composableLambdaInstance(-1866157572, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginMarketScreen$5$1$1$8
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter($this$item, "$this$item");
                        ComposerKt.sourceInformation($composer, "C287@15080L77:PluginScreens.kt#hwx2u1");
                        if (($changed & 17) == 16 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1866157572, $changed, -1, "com.openminis.app.mibot.plugins.PluginMarketScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PluginScreens.kt:287)");
                        }
                        PluginScreensKt.SectionHeader("未核实", $unverified.size(), "还没读到 package.json / requirements.txt", $composer, 390);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), 2, (Object) null);
                LazyListScope.item$default($this$LazyColumn, "r-unv", (Object) null, ComposableLambdaKt.composableLambdaInstance(59940083, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginMarketScreen$5$1$1$9
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) throws NoWhenBranchMatchedException {
                        invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
                        Function0 factory$iv$iv$iv;
                        Intrinsics.checkNotNullParameter($this$item, "$this$item");
                        ComposerKt.sourceInformation($composer, "C288@15202L47:PluginScreens.kt#hwx2u1");
                        if (($changed & 17) == 16 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(59940083, $changed, -1, "com.openminis.app.mibot.plugins.PluginMarketScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PluginScreens.kt:288)");
                        }
                        List<MarketPlugin> list = $unverified;
                        SnapshotStateMap<String, String> snapshotStateMap = $busy;
                        SnapshotStateMap<String, Boolean> snapshotStateMap2 = $showOriginal;
                        Function1<String, Unit> function1 = $onOpen;
                        CoroutineScope coroutineScope = $scope;
                        Context context = $ctx;
                        Map<String, PluginCompat.Fit> map = $fit;
                        State<Map<String, InstalledPlugin>> state = $installed$delegate;
                        State<Map<String, PluginInstaller.Dl>> state2 = $downloads$delegate;
                        State<Set<String>> state3 = $mobileCatalog$delegate;
                        ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier modifier$iv = Modifier.Companion;
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                        int $i$f$Column = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, $i$f$Column);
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
                        ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                        int i2 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, 1978850434, "C288@15211L36:PluginScreens.kt#hwx2u1");
                        PluginScreensKt.PluginMarketScreen$Rows(snapshotStateMap, snapshotStateMap2, function1, coroutineScope, context, map, state, state2, state3, list, true, $composer, 48);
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
                }), 2, (Object) null);
            }
        } else if (!((Collection) $items).isEmpty()) {
            LazyListScope.item$default($this$LazyColumn, "e-filter", (Object) null, ComposableSingletons$PluginScreensKt.INSTANCE.m99getLambda3$app_githubDebug(), 2, (Object) null);
        }
        LazyListScope.item$default($this$LazyColumn, "more", (Object) null, ComposableLambdaKt.composableLambdaInstance(-311570490, true, new PluginScreensKt$PluginMarketScreen$5$1$1$10($items, $total$delegate, $scope, $sort$delegate, $submitted$delegate, $ctx, $loading$delegate, $page$delegate, $error$delegate)), 2, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: Hairline-kHDZbjc, reason: not valid java name */
    private static final void m124HairlinekHDZbjc(float start, Composer $composer, final int $changed, final int i) {
        final float start2;
        Composer $composer2 = $composer.startRestartGroup(-1134698471);
        ComposerKt.sourceInformation($composer2, "C(Hairline)P(0:c#ui.unit.Dp)308@16207L23,308@16292L10,308@16179L125:PluginScreens.kt#hwx2u1");
        int $dirty = $changed;
        int i2 = i & 1;
        if (i2 != 0) {
            $dirty |= 6;
            start2 = start;
        } else if (($changed & 6) == 0) {
            start2 = start;
            $dirty |= $composer2.changed(start2) ? 4 : 2;
        } else {
            start2 = start;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            float start3 = i2 != 0 ? Dp.constructor-impl(0) : start2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1134698471, $dirty2, -1, "com.openminis.app.mibot.plugins.Hairline (PluginScreens.kt:307)");
            }
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(FrostKt.frosted-vM50KUM(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), (Shape) null, (FrostLevel) null, false, 0.0f, (HazeState) null, 0L, $composer2, 3078, 59), start3, 0.0f, 0.0f, 0.0f, 14, (Object) null), Dp.constructor-impl((float) 0.5d)), MibotTokens.INSTANCE.hairline-WaAFU9c($composer2, 6), (Shape) null, 2, (Object) null), $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            start2 = start3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda7
                public final Object invoke(Object obj, Object obj2) {
                    return PluginScreensKt.Hairline_kHDZbjc$lambda$81(start2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:63:0x0457  */
    public static final void SectionHeader(final String title, final int count, final String sub, Composer $composer, final int $changed) {
        MeasurePolicy measurePolicy$iv;
        Function0 factory$iv$iv$iv;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(1748434820);
        ComposerKt.sourceInformation($composer3, "C(SectionHeader)P(2)313@16392L907:PluginScreens.kt#hwx2u1");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(title) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(count) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(sub) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1748434820, $dirty2, -1, "com.openminis.app.mibot.plugins.SectionHeader (PluginScreens.kt:312)");
            }
            Modifier modifier$iv = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(14), 0.0f, 0.0f, 13, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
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
                $composer3.createNode(factory$iv$iv$iv2);
            } else {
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
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i2 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -2129318989, "C314@16455L751,322@17281L10,322@17215L78:PluginScreens.kt#hwx2u1");
            Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RowPadH, Dp.constructor-impl(4));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getBottom();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv2 = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv3);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                measurePolicy$iv = measurePolicy$iv3;
                factory$iv$iv$iv = factory$iv$iv$iv3;
            } else {
                measurePolicy$iv = measurePolicy$iv3;
                factory$iv$iv$iv = factory$iv$iv$iv3;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i4 = ((390 >> 6) & 112) | 6;
                RowScope $this$SectionHeader_u24lambda_u2483_u24lambda_u2482 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -1532752555, "C315@16676L11,315@16583L118,316@16714L28,317@16867L11,317@16755L141,318@16909L29,319@17045L11,319@16951L245:PluginScreens.kt#hwx2u1");
                $composer2 = $composer3;
                TextKt.Text--4IGK_g(title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnBackground-0d7_KjU(), MibotType.INSTANCE.getSection-XSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, ($dirty2 & 14) | 199680, 0, 131026);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer3, 6);
                TextKt.Text--4IGK_g(String.valueOf(count), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getSection-XSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, Tnum, $composer3, 199680, 1572864, 65490);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer3, 6);
                TextKt.Text--4IGK_g(sub, RowScope.weight$default($this$SectionHeader_u24lambda_u2483_u24lambda_u2482, Modifier.Companion, 1.0f, false, 2, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getCaption-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getEnd-e0LSkKk()), 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer3, (($dirty2 >> 6) & 14) | 3072, 3120, 120304);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl((float) 0.5d)), MibotTokens.INSTANCE.hairline-WaAFU9c($composer3, 6), (Shape) null, 2, (Object) null), $composer3, 0);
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
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i6 = ((390 >> 6) & 112) | 6;
            RowScope $this$SectionHeader_u24lambda_u2483_u24lambda_u2483 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -1532752555, "C315@16676L11,315@16583L118,316@16714L28,317@16867L11,317@16755L141,318@16909L29,319@17045L11,319@16951L245:PluginScreens.kt#hwx2u1");
            $composer2 = $composer3;
            TextKt.Text--4IGK_g(title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnBackground-0d7_KjU(), MibotType.INSTANCE.getSection-XSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, ($dirty2 & 14) | 199680, 0, 131026);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer3, 6);
            TextKt.Text--4IGK_g(String.valueOf(count), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getSection-XSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, Tnum, $composer3, 199680, 1572864, 65490);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer3, 6);
            TextKt.Text--4IGK_g(sub, RowScope.weight$default($this$SectionHeader_u24lambda_u2483_u24lambda_u2483, Modifier.Companion, 1.0f, false, 2, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getCaption-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getEnd-e0LSkKk()), 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer3, (($dirty2 >> 6) & 14) | 3072, 3120, 120304);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl((float) 0.5d)), MibotTokens.INSTANCE.hairline-WaAFU9c($composer3, 6), (Shape) null, 2, (Object) null), $composer3, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda24
                public final Object invoke(Object obj, Object obj2) {
                    return PluginScreensKt.SectionHeader$lambda$84(title, count, sub, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EmptyLine(final String text, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-1455727837);
        ComposerKt.sourceInformation($composer3, "C(EmptyLine)328@17403L23,329@17538L11,328@17357L210:PluginScreens.kt#hwx2u1");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(text) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1455727837, $dirty2, -1, "com.openminis.app.mibot.plugins.EmptyLine (PluginScreens.kt:327)");
            }
            $composer2 = $composer3;
            TextKt.Text--4IGK_g(text, PaddingKt.padding-VpY3zN4(FrostKt.frosted-vM50KUM(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), (Shape) null, (FrostLevel) null, false, 0.0f, (HazeState) null, 0L, $composer3, 3078, 59), RowPadH, Dp.constructor-impl(12)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getSecondary-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, ($dirty2 & 14) | 3072, 0, 131056);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda11
                public final Object invoke(Object obj, Object obj2) {
                    return PluginScreensKt.EmptyLine$lambda$85(text, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NoticeRow(final String text, String actionLabel, Function0<Unit> function0, final Function0<Unit> function1, Composer $composer, final int $changed, final int i) {
        String str;
        Function0<Unit> function2;
        String actionLabel2;
        Function0<Unit> function3;
        char c;
        Function0 factory$iv$iv$iv;
        Composer $composer2 = $composer.startRestartGroup(-204580359);
        ComposerKt.sourceInformation($composer2, "C(NoticeRow)P(3)333@17671L2,336@17858L6,334@17707L1178:PluginScreens.kt#hwx2u1");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(text) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            str = actionLabel;
        } else if (($changed & 48) == 0) {
            str = actionLabel;
            $dirty |= $composer2.changed(str) ? 32 : 16;
        } else {
            str = actionLabel;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            function2 = function0;
        } else if (($changed & 384) == 0) {
            function2 = function0;
            $dirty |= $composer2.changedInstance(function2) ? 256 : 128;
        } else {
            function2 = function0;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            actionLabel2 = str;
            function3 = function2;
        } else {
            actionLabel2 = i2 != 0 ? null : str;
            if (i3 != 0) {
                $composer2.startReplaceGroup(1936406557);
                ComposerKt.sourceInformation($composer2, "CC(remember):PluginScreens.kt#9igjgp");
                Object it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda22
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer2.endReplaceGroup();
                function3 = (Function0) it$iv;
            } else {
                function3 = function2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-204580359, $dirty2, -1, "com.openminis.app.mibot.plugins.NoticeRow (PluginScreens.kt:333)");
            }
            Modifier modifier$iv = PaddingKt.padding-qDBjuR0(BackgroundKt.background-bw27NRU$default(ClipKt.clip(PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RowPadH, Dp.constructor-impl(2)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(6))), MibotTokens.INSTANCE.tile-WaAFU9c($composer2, 6), (Shape) null, 2, (Object) null), Dp.constructor-impl(10), Dp.constructor-impl(5), Dp.constructor-impl(4), Dp.constructor-impl(5));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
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
                $composer2.createNode(factory$iv$iv$iv2);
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
            int i4 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i5 = ((384 >> 6) & 112) | 6;
            RowScope $this$NoticeRow_u24lambda_u2491 = RowScopeInstance.INSTANCE;
            Composer $composer3 = $composer2;
            ComposerKt.sourceInformationMarkerStart($composer3, -734518597, "C339@18058L11,339@18001L86,340@18096L28,341@18228L11,341@18133L184:PluginScreens.kt#hwx2u1");
            MibotIconsKt.Glyph-1WOgKVk(LineIcons.INSTANCE.getInfo(), (Modifier) null, Dp.constructor-impl(14), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), false, (String) null, $composer3, 384, 50);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer3, 6);
            TextKt.Text--4IGK_g(text, RowScope.weight$default($this$NoticeRow_u24lambda_u2491, Modifier.Companion, 1.0f, false, 2, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getCaption-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, (TextStyle) null, $composer3, ($dirty2 & 14) | 3072, 3120, 120816);
            $composer3.startReplaceGroup(391957639);
            ComposerKt.sourceInformation($composer3, "343@18448L8,343@18351L244");
            if (actionLabel2 != null) {
                c = 6;
                TextKt.Text--4IGK_g(actionLabel2, PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(4))), false, (String) null, (Role) null, (MutableInteractionSource) null, function3, 15, (Object) null), Dp.constructor-impl(6), Dp.constructor-impl(2)), MibotTokens.INSTANCE.accent-WaAFU9c($composer3, 6), MibotType.INSTANCE.getCaption-XSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, (($dirty2 >> 3) & 14) | 199680, 0, 131024);
            } else {
                c = 6;
            }
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(391966541);
            ComposerKt.sourceInformation($composer3, "346@18739L31,345@18627L252");
            if (function1 != null) {
                Modifier modifier = PaddingKt.padding-3ABfNKs(ClickableKt.clickable-oSLSa3U$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(4))), false, (String) null, (Role) null, (MutableInteractionSource) null, function1, 15, (Object) null), Dp.constructor-impl(4));
                $composer3.startReplaceGroup(391970617);
                ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
                Object it$iv2 = $composer3.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    $composer3 = $composer3;
                    Object value$iv2 = new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda33
                        public final Object invoke(Object obj) {
                            return PluginScreensKt.NoticeRow$lambda$91$lambda$89$lambda$88((SemanticsPropertyReceiver) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer3 = $composer3;
                $composer3.endReplaceGroup();
                Modifier modifier$iv2 = SemanticsModifierKt.semantics$default(modifier, false, (Function1) it$iv2, 1, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv2 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv = factory$iv$iv$iv3;
                    $composer3.createNode(factory$iv$iv$iv);
                } else {
                    factory$iv$iv$iv = factory$iv$iv$iv3;
                    $composer3.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i7 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1026230583, "C347@18840L11,347@18786L83:PluginScreens.kt#hwx2u1");
                MibotIconsKt.Glyph-1WOgKVk(LineIcons.INSTANCE.getX(), (Modifier) null, Dp.constructor-impl(14), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), false, (String) null, $composer3, 384, 50);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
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
            final String str2 = actionLabel2;
            final Function0<Unit> function4 = function3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda41
                public final Object invoke(Object obj, Object obj2) {
                    return PluginScreensKt.NoticeRow$lambda$92(text, str2, function4, function1, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NoticeRow$lambda$91$lambda$89$lambda$88(SemanticsPropertyReceiver $this$semantics) {
        Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription($this$semantics, "关闭提示");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:103:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:104:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:114:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:117:0x06ef  */
    /* JADX WARN: Code duplicated, block: B:63:0x0341  */
    /* JADX WARN: Code duplicated, block: B:64:0x0343  */
    /* JADX WARN: Code duplicated, block: B:66:0x0346  */
    /* JADX WARN: Code duplicated, block: B:69:0x0421  */
    /* JADX WARN: Code duplicated, block: B:70:0x0423  */
    /* JADX WARN: Code duplicated, block: B:77:0x043b  */
    /* JADX WARN: Code duplicated, block: B:80:0x0508  */
    /* JADX WARN: Code duplicated, block: B:81:0x050b  */
    /* JADX WARN: Code duplicated, block: B:83:0x050e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0536  */
    /* JADX WARN: Code duplicated, block: B:86:0x0539  */
    /* JADX WARN: Code duplicated, block: B:90:0x0541  */
    /* JADX WARN: Code duplicated, block: B:97:0x055c  */
    public static final void SearchField(String value, Function1<? super String, Unit> function1, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Composer $composer2;
        boolean z;
        boolean invalid$iv;
        Object it$iv;
        int $dirty;
        Composer $composer3;
        boolean z2;
        final String str;
        boolean z3;
        final Function1<? super String, Unit> function2;
        final Function0<Unit> function3;
        boolean z4;
        boolean invalid$iv2;
        Object it$iv2;
        int compositeKeyHash$iv$iv;
        Function0 factory$iv$iv$iv3;
        Function0 factory$iv$iv$iv4;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        Composer $composer4 = $composer.startRestartGroup(890118075);
        ComposerKt.sourceInformation($composer4, "C(SearchField)P(2)360@19187L14,355@19037L1400:PluginScreens.kt#hwx2u1");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer4.changed(value) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty2 |= $composer4.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty2 |= $composer4.changedInstance(function0) ? 256 : 128;
        }
        if (($dirty2 & 147) == 146 && $composer4.getSkipping()) {
            $composer4.skipToGroupEnd();
            function3 = function0;
            $composer3 = $composer4;
            function2 = function1;
            str = value;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(890118075, $dirty2, -1, "com.openminis.app.mibot.plugins.SearchField (PluginScreens.kt:353)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(FrostKt.frosted-vM50KUM(SizeKt.height-3ABfNKs(PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RowPadH, Dp.constructor-impl(4)), Dp.constructor-impl(40)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8)), (FrostLevel) null, false, 0.0f, (HazeState) null, 0L, $composer4, 6, 62), Dp.constructor-impl(12), 0.0f, 2, (Object) null);
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
            CompositionLocalMap localMap$iv$iv = $composer4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifier$iv);
            Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv5;
                $composer4.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv5;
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
            ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i2 = ((384 >> 6) & 112) | 6;
            RowScope $this$SearchField_u24lambda_u2499 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer4, 215215870, "C364@19385L11,364@19316L98,365@19423L28,366@19460L691:PluginScreens.kt#hwx2u1");
            MibotIconsKt.Glyph-1WOgKVk(LineIcons.INSTANCE.getSearch(), (Modifier) null, MibotIcon.INSTANCE.getSmall-D9Ej5fM(), MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), false, (String) null, $composer4, 384, 50);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer4, 6);
            Modifier modifier$iv2 = RowScope.weight$default($this$SearchField_u24lambda_u2499, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv2 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer4, modifier$iv2);
            Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv6;
                $composer4.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv6;
                $composer4.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer4);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                $composer2 = $composer4;
            } else {
                $composer2 = $composer4;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i4 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, 1478588344, "C370@19802L11,371@19906L8,373@20059L14,368@19650L491:PluginScreens.kt#hwx2u1");
                $composer4.startReplaceGroup(1017527219);
                ComposerKt.sourceInformation($composer4, "367@19589L11,367@19520L117");
                if (value.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    TextKt.Text--4IGK_g("搜索插件（名称、功能）", (Modifier) null, Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), MibotType.INSTANCE.getBody-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 3078, 0, 131058);
                }
                $composer4.endReplaceGroup();
                TextStyle textStyle = new TextStyle(MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurface-0d7_KjU(), MibotType.INSTANCE.getBody-XSAIIZE(), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null);
                Brush solidColor = new SolidColor(MibotTokens.INSTANCE.accent-WaAFU9c($composer4, 6), (DefaultConstructorMarker) null);
                KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, 0, ImeAction.Companion.getSearch-eUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 119, (DefaultConstructorMarker) null);
                $composer4.startReplaceGroup(1017545015);
                ComposerKt.sourceInformation($composer4, "CC(remember):PluginScreens.kt#9igjgp");
                if (($dirty2 & 896) == 256) {
                    invalid$iv = true;
                } else {
                    invalid$iv = false;
                }
                it$iv = $composer4.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda25
                        public final Object invoke(Object obj) {
                            return PluginScreensKt.SearchField$lambda$99$lambda$95$lambda$94$lambda$93(function0, (KeyboardActionScope) obj);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer4.endReplaceGroup();
                $dirty = $dirty2;
                $composer3 = $composer2;
                z2 = true;
                BasicTextFieldKt.BasicTextField(value, function1, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, false, textStyle, keyboardOptions, new KeyboardActions((Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) it$iv, (Function1) null, 47, (DefaultConstructorMarker) null), true, 0, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, solidColor, (Function3) null, $composer4, ($dirty2 & 14) | 102236544 | ($dirty2 & 112), 0, 48664);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.startReplaceGroup(1808083929);
                ComposerKt.sourceInformation($composer4, "378@20252L28,378@20198L223");
                str = value;
                if (str.length() > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    Modifier modifierClip = ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(4)));
                    $composer4.startReplaceGroup(1808086630);
                    ComposerKt.sourceInformation($composer4, "CC(remember):PluginScreens.kt#9igjgp");
                    if (($dirty & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (($dirty & 896) != 256) {
                        z2 = false;
                    }
                    invalid$iv2 = z4 | z2;
                    it$iv2 = $composer4.rememberedValue();
                    if (!invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                        function2 = function1;
                        function3 = function0;
                        Object value$iv2 = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda26
                            public final Object invoke() {
                                return PluginScreensKt.SearchField$lambda$99$lambda$97$lambda$96(function2, function3);
                            }
                        };
                        $composer4.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    } else {
                        function2 = function1;
                        function3 = function0;
                    }
                    $composer4.endReplaceGroup();
                    Modifier modifier$iv3 = PaddingKt.padding-3ABfNKs(ClickableKt.clickable-oSLSa3U$default(modifierClip, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv2, 15, (Object) null), Dp.constructor-impl(2));
                    ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Alignment contentAlignment$iv2 = Alignment.Companion.getTopStart();
                    MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                    int $changed$iv$iv3 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                    CompositionLocalMap localMap$iv$iv3 = $composer4.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer4, modifier$iv3);
                    factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        factory$iv$iv$iv4 = factory$iv$iv$iv3;
                        $composer4.createNode(factory$iv$iv$iv4);
                    } else {
                        factory$iv$iv$iv4 = factory$iv$iv$iv3;
                        $composer4.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer4);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv3);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                    int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                    int i6 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1479379805, "C379@20378L11,379@20314L93:PluginScreens.kt#hwx2u1");
                    MibotIconsKt.Glyph-1WOgKVk(LineIcons.INSTANCE.getX(), (Modifier) null, MibotIcon.INSTANCE.getSmall-D9Ej5fM(), MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), false, (String) null, $composer4, 384, 50);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                } else {
                    function2 = function1;
                    function3 = function0;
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
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i7 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
            int i8 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, 1478588344, "C370@19802L11,371@19906L8,373@20059L14,368@19650L491:PluginScreens.kt#hwx2u1");
            $composer4.startReplaceGroup(1017527219);
            ComposerKt.sourceInformation($composer4, "367@19589L11,367@19520L117");
            if (value.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                TextKt.Text--4IGK_g("搜索插件（名称、功能）", (Modifier) null, Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), MibotType.INSTANCE.getBody-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 3078, 0, 131058);
            }
            $composer4.endReplaceGroup();
            TextStyle textStyle2 = new TextStyle(MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurface-0d7_KjU(), MibotType.INSTANCE.getBody-XSAIIZE(), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null);
            Brush solidColor2 = new SolidColor(MibotTokens.INSTANCE.accent-WaAFU9c($composer4, 6), (DefaultConstructorMarker) null);
            KeyboardOptions keyboardOptions2 = new KeyboardOptions(0, (Boolean) null, 0, ImeAction.Companion.getSearch-eUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 119, (DefaultConstructorMarker) null);
            $composer4.startReplaceGroup(1017545015);
            ComposerKt.sourceInformation($composer4, "CC(remember):PluginScreens.kt#9igjgp");
            if (($dirty2 & 896) == 256) {
                invalid$iv = true;
            } else {
                invalid$iv = false;
            }
            it$iv = $composer4.rememberedValue();
            if (invalid$iv) {
                Object value$iv3 = new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda25
                    public final Object invoke(Object obj) {
                        return PluginScreensKt.SearchField$lambda$99$lambda$95$lambda$94$lambda$93(function0, (KeyboardActionScope) obj);
                    }
                };
                $composer4.updateRememberedValue(value$iv3);
                it$iv = value$iv3;
            } else {
                Object value$iv4 = new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda25
                    public final Object invoke(Object obj) {
                        return PluginScreensKt.SearchField$lambda$99$lambda$95$lambda$94$lambda$93(function0, (KeyboardActionScope) obj);
                    }
                };
                $composer4.updateRememberedValue(value$iv4);
                it$iv = value$iv4;
            }
            $composer4.endReplaceGroup();
            $dirty = $dirty2;
            $composer3 = $composer2;
            z2 = true;
            BasicTextFieldKt.BasicTextField(value, function1, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, false, textStyle2, keyboardOptions2, new KeyboardActions((Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) it$iv, (Function1) null, 47, (DefaultConstructorMarker) null), true, 0, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, solidColor2, (Function3) null, $composer4, ($dirty2 & 14) | 102236544 | ($dirty2 & 112), 0, 48664);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer4.startReplaceGroup(1808083929);
            ComposerKt.sourceInformation($composer4, "378@20252L28,378@20198L223");
            str = value;
            if (str.length() > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                Modifier modifierClip2 = ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(4)));
                $composer4.startReplaceGroup(1808086630);
                ComposerKt.sourceInformation($composer4, "CC(remember):PluginScreens.kt#9igjgp");
                if (($dirty & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (($dirty & 896) != 256) {
                    z2 = false;
                }
                invalid$iv2 = z4 | z2;
                it$iv2 = $composer4.rememberedValue();
                if (invalid$iv2) {
                    function2 = function1;
                    function3 = function0;
                    Object value$iv5 = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda26
                        public final Object invoke() {
                            return PluginScreensKt.SearchField$lambda$99$lambda$97$lambda$96(function2, function3);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv5);
                    it$iv2 = value$iv5;
                } else {
                    function2 = function1;
                    function3 = function0;
                    Object value$iv6 = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda26
                        public final Object invoke() {
                            return PluginScreensKt.SearchField$lambda$99$lambda$97$lambda$96(function2, function3);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv6);
                    it$iv2 = value$iv6;
                }
                $composer4.endReplaceGroup();
                Modifier modifier$iv4 = PaddingKt.padding-3ABfNKs(ClickableKt.clickable-oSLSa3U$default(modifierClip2, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv2, 15, (Object) null), Dp.constructor-impl(2));
                ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv3 = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                int $changed$iv$iv4 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer4.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer4, modifier$iv4);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer4.startReusableNode();
                if ($composer4.getInserting()) {
                    factory$iv$iv$iv4 = factory$iv$iv$iv3;
                    $composer4.createNode(factory$iv$iv$iv4);
                } else {
                    factory$iv$iv$iv4 = factory$iv$iv$iv3;
                    $composer4.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer4);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv4);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                int i9 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
                int i10 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, 1479379805, "C379@20378L11,379@20314L93:PluginScreens.kt#hwx2u1");
                MibotIconsKt.Glyph-1WOgKVk(LineIcons.INSTANCE.getX(), (Modifier) null, MibotIcon.INSTANCE.getSmall-D9Ej5fM(), MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), false, (String) null, $composer4, 384, 50);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
            } else {
                function2 = function1;
                function3 = function0;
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda27
                public final Object invoke(Object obj, Object obj2) {
                    return PluginScreensKt.SearchField$lambda$100(str, function2, function3, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchField$lambda$99$lambda$95$lambda$94$lambda$93(Function0 $onSubmit, KeyboardActionScope $this$KeyboardActions) {
        Intrinsics.checkNotNullParameter($this$KeyboardActions, "$this$KeyboardActions");
        $onSubmit.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchField$lambda$99$lambda$97$lambda$96(Function1 $onChange, Function0 $onSubmit) {
        $onChange.invoke("");
        $onSubmit.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FilterBar(final MarketSort sort, final Function1<? super MarketSort, Unit> function1, final boolean oneClick, final Function0<Unit> function0, final String tab, final Function1<? super String, Unit> function2, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        int $dirty;
        long j;
        Function0 factory$iv$iv$iv4;
        Composer $composer2;
        Object value$iv;
        Composer $composer3 = $composer.startRestartGroup(2103458121);
        ComposerKt.sourceInformation($composer3, "C(FilterBar)P(4,1,3!1,5)391@20686L7,391@20625L1855:PluginScreens.kt#hwx2u1");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer3.changed(sort) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty2 |= $composer3.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty2 |= $composer3.changed(oneClick) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty2 |= $composer3.changedInstance(function0) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty2 |= $composer3.changed(tab) ? OpenAIProvider.CHAT_COMPLETIONS_DEFAULT_MAX_TOKENS : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty2 |= $composer3.changedInstance(function2) ? 131072 : DshToolPolicy.OUTPUT_CAP;
        }
        int $dirty3 = $dirty2;
        if ((74899 & $dirty3) == 74898 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $dirty = $dirty3;
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2103458121, $dirty3, -1, "com.openminis.app.mibot.plugins.FilterBar (PluginScreens.kt:390)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            CompositionLocal this_$iv = ThemeKt.getLocalMibotDark();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Modifier modifier$iv = BackgroundKt.background-bw27NRU$default(modifierFillMaxWidth$default, Color.copy-wmQWz5c$default(ColorKt.Color(((Boolean) objConsume).booleanValue() ? 4279835939L : 4294704380L), 0.97f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv5;
                $composer3.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv5;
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
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1271241350, "C392@20788L1278,412@22133L21,411@22075L312,417@22462L10,417@22396L78:PluginScreens.kt#hwx2u1");
            Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RowPadH, Dp.constructor-impl(6));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv2 = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
            Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            Composer $composer4 = $composer3;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv6;
                $composer3.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv6;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i4 = ((390 >> 6) & 112) | 6;
            RowScope $this$FilterBar_u24lambda_u24110_u24lambda_u24105 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -797381817, "C393@20926L84,394@21023L27,397@21231L33,395@21063L993:PluginScreens.kt#hwx2u1");
            Segmented(CollectionsKt.listOf(new Pair[]{TuplesKt.to("星标", MarketSort.STARS), TuplesKt.to("最新", MarketSort.NEWEST)}), sort, function1, $composer3, (($dirty3 << 3) & 112) | 6 | (($dirty3 << 3) & 896));
            SpacerKt.Spacer(RowScope.weight$default($this$FilterBar_u24lambda_u24110_u24lambda_u24105, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer3, 0);
            Modifier modifier = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(6))), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), Dp.constructor-impl(6), Dp.constructor-impl(4));
            $composer3.startReplaceGroup(-1965375981);
            ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda17
                    public final Object invoke(Object obj) {
                        return PluginScreensKt.FilterBar$lambda$110$lambda$105$lambda$102$lambda$101((SemanticsPropertyReceiver) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv2);
                it$iv = value$iv2;
            }
            $composer3.endReplaceGroup();
            Modifier modifier$iv3 = SemanticsModifierKt.semantics$default(modifier, false, (Function1) it$iv, 1, (Object) null);
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            int $i$f$Row = ((384 >> 3) & 14) | ((384 >> 3) & 112);
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, $i$f$Row);
            int $changed$iv$iv3 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
            Function0 factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv3 = factory$iv$iv$iv7;
                $composer3.createNode(factory$iv$iv$iv3);
            } else {
                factory$iv$iv$iv3 = factory$iv$iv$iv7;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
            $dirty = $dirty3;
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i6 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -320440534, "C401@21415L475,407@21907L28,408@22020L11,408@21952L90:PluginScreens.kt#hwx2u1");
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(3));
            Modifier modifierClip = ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), shape);
            $composer3.startReplaceGroup(543856618);
            ComposerKt.sourceInformation($composer3, "403@21535L8");
            long j2 = oneClick ? MibotTokens.INSTANCE.accent-WaAFU9c($composer3, 6) : Color.Companion.getTransparent-0d7_KjU();
            $composer3.endReplaceGroup();
            Modifier modifier2 = BackgroundKt.background-bw27NRU$default(modifierClip, j2, (Shape) null, 2, (Object) null);
            float f = Dp.constructor-impl(1);
            if (oneClick) {
                $composer3.startReplaceGroup(543860505);
                ComposerKt.sourceInformation($composer3, "404@21632L8");
                j = MibotTokens.INSTANCE.accent-WaAFU9c($composer3, 6);
            } else {
                $composer3.startReplaceGroup(543862339);
                ComposerKt.sourceInformation($composer3, "404@21660L11");
                j = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            $composer3.endReplaceGroup();
            Modifier modifier$iv4 = BorderKt.border-xT4_qwU(modifier2, f, j, shape);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv4 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
            Function0 factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv4 = factory$iv$iv$iv8;
                $composer3.createNode(factory$iv$iv$iv4);
            } else {
                factory$iv$iv$iv4 = factory$iv$iv$iv8;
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
            int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i8 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1056925291, "C:PluginScreens.kt#hwx2u1");
            $composer3.startReplaceGroup(-1835209682);
            ComposerKt.sourceInformation($composer3, "406@21866L11,406@21808L80");
            if (oneClick) {
                MibotIconsKt.Glyph-1WOgKVk(LineIcons.INSTANCE.getCheck(), (Modifier) null, Dp.constructor-impl(11), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnPrimary-0d7_KjU(), false, (String) null, $composer3, 384, 50);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer3, 6);
            TextKt.Text--4IGK_g("仅可一键装", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), MibotType.INSTANCE.getSecondary-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3078, 0, 131058);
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
            Modifier modifier$iv5 = PaddingKt.padding-qDBjuR0$default(ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), ScrollKt.rememberScrollState(0, $composer3, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null), RowPadH, 0.0f, RowPadH, Dp.constructor-impl(8), 2, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv5 = (48 << 3) & 112;
            Modifier modifier$iv$iv = modifier$iv5;
            int $i$f$Layout = 0;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
            Function0 factory$iv$iv$iv9 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv9);
            } else {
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
            int i9 = ($changed$iv$iv$iv5 >> 6) & 14;
            int i10 = 0;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            int $changed2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -796051452, "C:PluginScreens.kt#hwx2u1");
            $composer3.startReplaceGroup(-1965341047);
            ComposerKt.sourceInformation($composer3, "*415@22363L12,415@22337L38");
            Iterable $this$forEach$iv = PluginCategories.INSTANCE.getTabs();
            int $i$f$forEach = 0;
            for (Object element$iv : $this$forEach$iv) {
                Iterable $this$forEach$iv2 = $this$forEach$iv;
                final String c = (String) element$iv;
                int $i$f$forEach2 = $i$f$forEach;
                Modifier modifier$iv$iv2 = modifier$iv$iv;
                boolean zAreEqual = Intrinsics.areEqual(c, tab);
                int i11 = i10;
                $composer3.startReplaceGroup(543883901);
                ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
                int $changed3 = $changed2;
                Composer $composer5 = $composer4;
                boolean invalid$iv = (($dirty & 458752) == 131072) | $composer5.changed(c);
                Object it$iv2 = $composer3.rememberedValue();
                if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                    value$iv = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda18
                        public final Object invoke() {
                            return PluginScreensKt.FilterBar$lambda$110$lambda$109$lambda$108$lambda$107$lambda$106(function2, c);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv2;
                }
                $composer3.endReplaceGroup();
                CategoryChip(c, zAreEqual, (Function0) value$iv, $composer3, 0);
                $composer4 = $composer5;
                $this$forEach$iv = $this$forEach$iv2;
                modifier$iv$iv = modifier$iv$iv2;
                $i$f$forEach = $i$f$forEach2;
                i10 = i11;
                $changed2 = $changed3;
                $i$f$Layout = $i$f$Layout;
            }
            $composer2 = $composer4;
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl((float) 0.5d)), MibotTokens.INSTANCE.hairline-WaAFU9c($composer3, 6), (Shape) null, 2, (Object) null), $composer3, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda19
                public final Object invoke(Object obj, Object obj2) {
                    return PluginScreensKt.FilterBar$lambda$111(sort, function1, oneClick, function0, tab, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterBar$lambda$110$lambda$105$lambda$102$lambda$101(SemanticsPropertyReceiver $this$semantics) {
        Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription($this$semantics, "只看可一键装");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterBar$lambda$110$lambda$109$lambda$108$lambda$107$lambda$106(Function1 $onTab, String $c) {
        $onTab.invoke($c);
        return Unit.INSTANCE;
    }

    private static final <T> void Segmented(final List<? extends Pair<String, ? extends T>> list, final T t, final Function1<? super T, Unit> function1, Composer $composer, final int $changed) {
        Composer $composer2;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        long j;
        T t2 = t;
        Composer $composer3 = $composer.startRestartGroup(529958802);
        ComposerKt.sourceInformation($composer3, "C(Segmented)P(1,2)424@22664L14,424@22702L6,424@22637L928:PluginScreens.kt#hwx2u1");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer3.changed(t2) : $composer3.changedInstance(t2) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(529958802, $dirty2, -1, "com.openminis.app.mibot.plugins.Segmented (PluginScreens.kt:422)");
            }
            int $dirty3 = $dirty2;
            $composer2 = $composer3;
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(BackgroundKt.background-bw27NRU$default(FrostKt.frosted-vM50KUM(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8)), (FrostLevel) null, false, 0.0f, (HazeState) null, 0L, $composer3, 6, 62), MibotTokens.INSTANCE.tile-WaAFU9c($composer2, 6), (Shape) null, 2, (Object) null), Dp.constructor-impl(2));
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            int $i$f$Layout = 0;
            String str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $i$f$Row = $changed$iv$iv << 6;
            int $changed$iv$iv$iv = ($i$f$Row & 896) | 6;
            String str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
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
            int $changed$iv = ($changed$iv$iv$iv >> 6) & 14;
            int i = 0;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int $changed2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 2036068161, "C:PluginScreens.kt#hwx2u1");
            $composer2.startReplaceGroup(65679866);
            ComposerKt.sourceInformation($composer2, "*431@23141L15,432@23188L36,427@22814L735");
            List<? extends Pair<String, ? extends T>> $this$forEach$iv = list;
            int $i$f$forEach = 0;
            for (Object element$iv : $this$forEach$iv) {
                Pair pair = (Pair) element$iv;
                Iterable $this$forEach$iv2 = $this$forEach$iv;
                final String label = (String) pair.component1();
                int $i$f$forEach2 = $i$f$forEach;
                final Object v = pair.component2();
                boolean on = Intrinsics.areEqual(v, t2);
                int $changed$iv2 = $changed$iv;
                int i2 = i;
                int $changed3 = $changed2;
                int $i$f$Layout2 = $i$f$Layout;
                Modifier modifierClip = ClipKt.clip(SizeKt.width-3ABfNKs(SizeKt.fillMaxHeight$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(60)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(6)));
                $composer2.startReplaceGroup(65685275);
                ComposerKt.sourceInformation($composer2, "429@22956L6");
                long j2 = on ? MibotTokens.INSTANCE.card-WaAFU9c($composer2, 6) : Color.Companion.getTransparent-0d7_KjU();
                $composer2.endReplaceGroup();
                Modifier modifier = BackgroundKt.background-bw27NRU$default(modifierClip, j2, (Shape) null, 2, (Object) null);
                $composer2.startReplaceGroup(65687785);
                ComposerKt.sourceInformation($composer2, "430@23057L10");
                Modifier modifier2 = on ? BorderKt.border-xT4_qwU(Modifier.Companion, Dp.constructor-impl((float) 0.5d), MibotTokens.INSTANCE.hairline-WaAFU9c($composer2, 6), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(6))) : Modifier.Companion;
                $composer2.endReplaceGroup();
                Modifier modifierThen = modifier.then(modifier2);
                $composer2.startReplaceGroup(1351816088);
                ComposerKt.sourceInformation($composer2, "CC(remember):PluginScreens.kt#9igjgp");
                int $dirty4 = $dirty3;
                boolean invalid$iv = (($dirty4 & 896) == 256) | $composer2.changedInstance(v);
                Object it$iv = $composer2.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda42
                        public final Object invoke() {
                            return PluginScreensKt.Segmented$lambda$118$lambda$117$lambda$113$lambda$112(function1, v);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer2.endReplaceGroup();
                Modifier modifier3 = ClickableKt.clickable-oSLSa3U$default(modifierThen, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv, 15, (Object) null);
                $composer2.startReplaceGroup(1351817613);
                ComposerKt.sourceInformation($composer2, "CC(remember):PluginScreens.kt#9igjgp");
                boolean invalid$iv2 = $composer2.changed(label);
                Object it$iv2 = $composer2.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda43
                        public final Object invoke(Object obj) {
                            return PluginScreensKt.Segmented$lambda$118$lambda$117$lambda$115$lambda$114(label, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer2.endReplaceGroup();
                Modifier modifier$iv2 = SemanticsModifierKt.semantics$default(modifier3, false, (Function1) it$iv2, 1, (Object) null);
                Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv2 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str);
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                String str3 = str;
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str2);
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
                String str4 = str2;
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
                int i4 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 2017881819, "C435@23311L224:PluginScreens.kt#hwx2u1");
                long j3 = MibotType.INSTANCE.getSecondary-XSAIIZE();
                MibotType mibotType = MibotType.INSTANCE;
                FontWeight semi = on ? mibotType.getSemi() : mibotType.getRegular();
                if (on) {
                    $composer2.startReplaceGroup(-1874564591);
                    ComposerKt.sourceInformation($composer2, "436@23465L11");
                    j = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface-0d7_KjU();
                } else {
                    $composer2.startReplaceGroup(-1874563272);
                    ComposerKt.sourceInformation($composer2, "436@23506L11");
                    j = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
                }
                $composer2.endReplaceGroup();
                TextKt.Text--4IGK_g(label, (Modifier) null, j, j3, (FontStyle) null, semi, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3072, 0, 131026);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                t2 = t;
                str = str3;
                $dirty3 = $dirty4;
                $i$f$forEach = $i$f$forEach2;
                $this$forEach$iv = $this$forEach$iv2;
                $changed$iv = $changed$iv2;
                i = i2;
                $changed2 = $changed3;
                $i$f$Layout = $i$f$Layout2;
                localMap$iv$iv = localMap$iv$iv;
                str2 = str4;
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
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda44
                public final Object invoke(Object obj, Object obj2) {
                    return PluginScreensKt.Segmented$lambda$119(list, t, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Segmented$lambda$118$lambda$117$lambda$113$lambda$112(Function1 $onSelect, Object $v) {
        $onSelect.invoke($v);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Segmented$lambda$118$lambda$117$lambda$115$lambda$114(String $label, SemanticsPropertyReceiver $this$semantics) {
        Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription($this$semantics, "排序：" + $label);
        return Unit.INSTANCE;
    }

    private static final void CategoryChip(final String label, final boolean on, final Function0<Unit> function0, Composer $composer, final int $changed) {
        long j;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-930054944);
        ComposerKt.sourceInformation($composer3, "C(CategoryChip)447@23751L76,445@23702L586:PluginScreens.kt#hwx2u1");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(on) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-930054944, $dirty2, -1, "com.openminis.app.mibot.plugins.CategoryChip (PluginScreens.kt:443)");
            }
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(6));
            Modifier modifier = SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28));
            Shape shape2 = shape;
            $composer3.startReplaceGroup(-1056401082);
            ComposerKt.sourceInformation($composer3, "447@23793L10");
            long j2 = on ? MibotTokens.INSTANCE.selected-WaAFU9c($composer3, 6) : Color.Companion.getTransparent-0d7_KjU();
            $composer3.endReplaceGroup();
            Modifier modifier2 = FrostKt.frosted-vM50KUM(modifier, shape2, (FrostLevel) null, false, 0.0f, (HazeState) null, j2, $composer3, 6, 30);
            $composer3.startReplaceGroup(-1056398705);
            ComposerKt.sourceInformation($composer3, "448@23890L8");
            Modifier modifier3 = Modifier.Companion;
            if (on) {
                modifier3 = BorderKt.border-xT4_qwU(modifier3, Dp.constructor-impl((float) 0.5d), Color.copy-wmQWz5c$default(MibotTokens.INSTANCE.accent-WaAFU9c($composer3, 6), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null), shape);
            }
            $composer3.endReplaceGroup();
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(ClickableKt.clickable-oSLSa3U$default(modifier2.then(modifier3), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), Dp.constructor-impl(10), 0.0f, 2, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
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
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -195583997, "C452@24074L208:PluginScreens.kt#hwx2u1");
            long j3 = MibotType.INSTANCE.getSecondary-XSAIIZE();
            MibotType mibotType = MibotType.INSTANCE;
            FontWeight semi = on ? mibotType.getSemi() : mibotType.getRegular();
            if (on) {
                $composer3.startReplaceGroup(1379168568);
                ComposerKt.sourceInformation($composer3, "453@24218L8");
                j = MibotTokens.INSTANCE.accent-WaAFU9c($composer3, 6);
            } else {
                $composer3.startReplaceGroup(1379169849);
                ComposerKt.sourceInformation($composer3, "453@24246L11");
                j = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU();
            }
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            TextKt.Text--4IGK_g(label, (Modifier) null, j, j3, (FontStyle) null, semi, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer3, ($dirty2 & 14) | 3072, 3072, 122834);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return PluginScreensKt.CategoryChip$lambda$121(label, on, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:94:0x030b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0328  */
    /* JADX WARN: Code duplicated, block: B:96:0x0345  */
    /* JADX WARN: Code duplicated, block: B:97:0x0362  */
    private static final void ActionButton(final String label, final int kind, final Function0<Unit> function0, Composer $composer, final int $changed) {
        long j;
        long j2;
        Modifier modifier;
        Modifier modifier2;
        Alignment contentAlignment$iv;
        long j3;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-1373784553);
        ComposerKt.sourceInformation($composer3, "C(ActionButton)P(1)468@25113L30,463@24603L967:PluginScreens.kt#hwx2u1");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(kind) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1373784553, $dirty2, -1, "com.openminis.app.mibot.plugins.ActionButton (PluginScreens.kt:459)");
            }
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(6));
            boolean enabled = (function0 == null || kind == 2) ? false : true;
            Modifier modifierClip = ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(Modifier.Companion, ActionWidth), Dp.constructor-impl(28)), shape);
            switch (kind) {
                case OmegaControl.AUTONOMY_SEMI /* 1 */:
                    $composer3.startReplaceGroup(1113938743);
                    ComposerKt.sourceInformation($composer3, "465@24725L8");
                    j = MibotTokens.INSTANCE.accent-WaAFU9c($composer3, 6);
                    $composer3.endReplaceGroup();
                    break;
                case OmegaControl.AUTONOMY_FULL /* 2 */:
                    $composer3.startReplaceGroup(1113940386);
                    ComposerKt.sourceInformation($composer3, "465@24754L11");
                    j = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0.05f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    $composer3.endReplaceGroup();
                    break;
                default:
                    $composer3.startReplaceGroup(1113941498);
                    $composer3.endReplaceGroup();
                    j = Color.Companion.getTransparent-0d7_KjU();
                    break;
            }
            Modifier modifier3 = BackgroundKt.background-bw27NRU$default(modifierClip, j, (Shape) null, 2, (Object) null);
            $composer3.startReplaceGroup(1113942700);
            ComposerKt.sourceInformation($composer3, "");
            switch (kind) {
                case 0:
                case 3:
                    Modifier modifier4 = Modifier.Companion;
                    float f = Dp.constructor-impl((float) 0.75d);
                    if (kind == 0) {
                        $composer3.startReplaceGroup(1113945409);
                        ComposerKt.sourceInformation($composer3, "466@24924L8");
                        j2 = Color.copy-wmQWz5c$default(MibotTokens.INSTANCE.accent-WaAFU9c($composer3, 6), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    } else {
                        $composer3.startReplaceGroup(1113946553);
                        ComposerKt.sourceInformation($composer3, "466@24969L10");
                        j2 = MibotTokens.INSTANCE.hairline-WaAFU9c($composer3, 6);
                    }
                    $composer3.endReplaceGroup();
                    modifier = BorderKt.border-xT4_qwU(modifier4, f, j2, shape);
                    break;
                default:
                    modifier = (Modifier) Modifier.Companion;
                    break;
            }
            $composer3.endReplaceGroup();
            Modifier modifierThen = modifier3.then(modifier);
            $composer3.startReplaceGroup(1113948274);
            ComposerKt.sourceInformation($composer3, "467@25053L21");
            if (enabled) {
                Modifier modifier5 = Modifier.Companion;
                $composer3.startReplaceGroup(1113949252);
                ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
                boolean invalid$iv = ($dirty2 & 896) == 256;
                Object it$iv = $composer3.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda32
                        public final Object invoke() {
                            return PluginScreensKt.ActionButton$lambda$123$lambda$122(function0);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer3.endReplaceGroup();
                modifier2 = ClickableKt.clickable-oSLSa3U$default(modifier5, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv, 15, (Object) null);
            } else {
                modifier2 = Modifier.Companion;
            }
            $composer3.endReplaceGroup();
            Modifier modifierThen2 = modifierThen.then(modifier2);
            $composer3.startReplaceGroup(1113951181);
            ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
            boolean invalid$iv2 = ($dirty2 & 14) == 4;
            Object it$iv2 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda34
                    public final Object invoke(Object obj) {
                        return PluginScreensKt.ActionButton$lambda$125$lambda$124(label, (SemanticsPropertyReceiver) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer3.endReplaceGroup();
            Modifier modifier$iv = SemanticsModifierKt.semantics$default(modifierThen2, false, (Function1) it$iv2, 1, (Object) null);
            Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv = (48 << 3) & 112;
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
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                contentAlignment$iv = contentAlignment$iv2;
            } else {
                contentAlignment$iv = contentAlignment$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i2 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -90437041, "C471@25206L358:PluginScreens.kt#hwx2u1");
                long j4 = MibotType.INSTANCE.getSecondary-XSAIIZE();
                FontWeight semi = MibotType.INSTANCE.getSemi();
                switch (kind) {
                    case 0:
                        $composer3.startReplaceGroup(-2910922);
                        ComposerKt.sourceInformation($composer3, "474@25417L8");
                        long j5 = MibotTokens.INSTANCE.accent-WaAFU9c($composer3, 6);
                        $composer3.endReplaceGroup();
                        j3 = j5;
                        break;
                    case OmegaControl.AUTONOMY_SEMI /* 1 */:
                        $composer3.startReplaceGroup(-2912297);
                        ComposerKt.sourceInformation($composer3, "473@25362L11");
                        long j6 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnPrimary-0d7_KjU();
                        $composer3.endReplaceGroup();
                        j3 = j6;
                        break;
                    case OmegaControl.AUTONOMY_FULL /* 2 */:
                        $composer3.startReplaceGroup(-2909122);
                        ComposerKt.sourceInformation($composer3, "475@25461L11");
                        long j7 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
                        $composer3.endReplaceGroup();
                        j3 = j7;
                        break;
                    default:
                        $composer3.startReplaceGroup(-2906985);
                        ComposerKt.sourceInformation($composer3, "476@25528L11");
                        long j8 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU();
                        $composer3.endReplaceGroup();
                        j3 = j8;
                        break;
                }
                $composer2 = $composer3;
                TextKt.Text--4IGK_g(label, (Modifier) null, j3, j4, (FontStyle) null, semi, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer3, ($dirty2 & 14) | 199680, 3072, 122834);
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
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            int i4 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -90437041, "C471@25206L358:PluginScreens.kt#hwx2u1");
            long j9 = MibotType.INSTANCE.getSecondary-XSAIIZE();
            FontWeight semi2 = MibotType.INSTANCE.getSemi();
            switch (kind) {
                case 0:
                    $composer3.startReplaceGroup(-2910922);
                    ComposerKt.sourceInformation($composer3, "474@25417L8");
                    long j10 = MibotTokens.INSTANCE.accent-WaAFU9c($composer3, 6);
                    $composer3.endReplaceGroup();
                    j3 = j10;
                    break;
                case OmegaControl.AUTONOMY_SEMI /* 1 */:
                    $composer3.startReplaceGroup(-2912297);
                    ComposerKt.sourceInformation($composer3, "473@25362L11");
                    long j11 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnPrimary-0d7_KjU();
                    $composer3.endReplaceGroup();
                    j3 = j11;
                    break;
                case OmegaControl.AUTONOMY_FULL /* 2 */:
                    $composer3.startReplaceGroup(-2909122);
                    ComposerKt.sourceInformation($composer3, "475@25461L11");
                    long j12 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
                    $composer3.endReplaceGroup();
                    j3 = j12;
                    break;
                default:
                    $composer3.startReplaceGroup(-2906985);
                    ComposerKt.sourceInformation($composer3, "476@25528L11");
                    long j13 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU();
                    $composer3.endReplaceGroup();
                    j3 = j13;
                    break;
            }
            $composer2 = $composer3;
            TextKt.Text--4IGK_g(label, (Modifier) null, j3, j9, (FontStyle) null, semi2, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer3, ($dirty2 & 14) | 199680, 3072, 122834);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda35
                public final Object invoke(Object obj, Object obj2) {
                    return PluginScreensKt.ActionButton$lambda$127(label, kind, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionButton$lambda$123$lambda$122(Function0 $onClick) {
        if ($onClick != null) {
            $onClick.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionButton$lambda$125$lambda$124(String $label, SemanticsPropertyReceiver $this$semantics) {
        Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription($this$semantics, $label);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: PluginAvatar-6a0pyJM, reason: not valid java name */
    public static final void m125PluginAvatar6a0pyJM(final String url, final String name, float size, Composer $composer, final int $changed, final int i) {
        float f;
        float size2;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(name, "name");
        Composer $composer3 = $composer.startRestartGroup(2062032911);
        ComposerKt.sourceInformation($composer3, "C(PluginAvatar)P(2!,1:c#ui.unit.Dp)485@25812L6,485@25847L10,484@25744L569:PluginScreens.kt#hwx2u1");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(url) ? 4 : 2;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            f = size;
        } else if (($changed & 384) == 0) {
            f = size;
            $dirty |= $composer3.changed(f) ? 256 : 128;
        } else {
            f = size;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 131) == 130 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            size2 = f;
            $composer3 = $composer3;
        } else {
            size2 = i2 != 0 ? IconSize : f;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2062032911, $dirty2, -1, "com.openminis.app.mibot.plugins.PluginAvatar (PluginScreens.kt:482)");
            }
            int $this$dp$iv = Dp.compareTo-0680j_4(size2, Dp.constructor-impl(44));
            float other$iv = $this$dp$iv <= 0 ? Dp.constructor-impl(8) : Dp.constructor-impl(size2 * 0.2f);
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(other$iv);
            Modifier modifier$iv = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, size2), shape), MibotTokens.INSTANCE.tile-WaAFU9c($composer3, 6), (Shape) null, 2, (Object) null), Dp.constructor-impl((float) 0.5d), MibotTokens.INSTANCE.hairline-WaAFU9c($composer3, 6), shape);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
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
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i4 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -361725312, "C489@26067L11,489@26002L114:PluginScreens.kt#hwx2u1");
            MibotIconsKt.Glyph-1WOgKVk(LineIcons.INSTANCE.getPuzzle(), (Modifier) null, Dp.constructor-impl(size2 * 0.5f), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), false, (String) null, $composer3, 0, 50);
            $composer3.startReplaceGroup(1650903240);
            ComposerKt.sourceInformation($composer3, "491@26169L128");
            if (url != null) {
                $composer2 = $composer3;
                SingletonAsyncImageKt.AsyncImage-gl8XCv8(url, (String) null, ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, size2), shape), (Function1) null, (Function1) null, (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, 0, false, (EqualityDelegate) null, $composer2, ($dirty2 & 14) | 1572912, 0, 4024);
            } else {
                $composer2 = $composer3;
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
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
            final float f2 = size2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda31
                public final Object invoke(Object obj, Object obj2) {
                    return PluginScreensKt.PluginAvatar_6a0pyJM$lambda$129(url, name, f2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:101:0x0122  */
    /* JADX WARN: Code duplicated, block: B:102:0x0125  */
    /* JADX WARN: Code duplicated, block: B:104:0x012a  */
    /* JADX WARN: Code duplicated, block: B:107:0x0130  */
    /* JADX WARN: Code duplicated, block: B:108:0x0135  */
    /* JADX WARN: Code duplicated, block: B:110:0x0139  */
    /* JADX WARN: Code duplicated, block: B:112:0x0141  */
    /* JADX WARN: Code duplicated, block: B:113:0x0144  */
    /* JADX WARN: Code duplicated, block: B:115:0x0149  */
    /* JADX WARN: Code duplicated, block: B:118:0x0155  */
    /* JADX WARN: Code duplicated, block: B:124:0x0170 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x0172  */
    /* JADX WARN: Code duplicated, block: B:126:0x0174  */
    /* JADX WARN: Code duplicated, block: B:128:0x0178  */
    /* JADX WARN: Code duplicated, block: B:129:0x017a  */
    /* JADX WARN: Code duplicated, block: B:132:0x0182  */
    /* JADX WARN: Code duplicated, block: B:135:0x0195 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:138:0x019b  */
    /* JADX WARN: Code duplicated, block: B:141:0x020a  */
    /* JADX WARN: Code duplicated, block: B:145:0x0216 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:149:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:152:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:153:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:156:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:160:0x0300 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:164:0x0403  */
    /* JADX WARN: Code duplicated, block: B:167:0x040f  */
    /* JADX WARN: Code duplicated, block: B:168:0x0415  */
    /* JADX WARN: Code duplicated, block: B:171:0x0448  */
    /* JADX WARN: Code duplicated, block: B:175:0x045e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:179:0x059d  */
    /* JADX WARN: Code duplicated, block: B:182:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:183:0x05af  */
    /* JADX WARN: Code duplicated, block: B:186:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:190:0x05f8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:194:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:197:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:198:0x06e3  */
    /* JADX WARN: Code duplicated, block: B:201:0x0714  */
    /* JADX WARN: Code duplicated, block: B:205:0x072a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:209:0x0786  */
    /* JADX WARN: Code duplicated, block: B:212:0x07f5  */
    /* JADX WARN: Code duplicated, block: B:214:0x07fc  */
    /* JADX WARN: Code duplicated, block: B:216:0x0807  */
    /* JADX WARN: Code duplicated, block: B:218:0x080e  */
    /* JADX WARN: Code duplicated, block: B:228:0x0840  */
    /* JADX WARN: Code duplicated, block: B:231:0x0861  */
    /* JADX WARN: Code duplicated, block: B:234:0x0890  */
    /* JADX WARN: Code duplicated, block: B:238:0x096c  */
    /* JADX WARN: Code duplicated, block: B:240:0x0982  */
    /* JADX WARN: Code duplicated, block: B:241:0x0985  */
    /* JADX WARN: Code duplicated, block: B:243:0x0995  */
    /* JADX WARN: Code duplicated, block: B:245:0x0999 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:246:0x099b  */
    /* JADX WARN: Code duplicated, block: B:247:0x09a0  */
    /* JADX WARN: Code duplicated, block: B:249:0x09a3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:253:0x09d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:254:0x09d5  */
    /* JADX WARN: Code duplicated, block: B:255:0x09f4  */
    /* JADX WARN: Code duplicated, block: B:257:0x0a09  */
    /* JADX WARN: Code duplicated, block: B:258:0x0a24  */
    /* JADX WARN: Code duplicated, block: B:261:0x0a5f  */
    /* JADX WARN: Code duplicated, block: B:262:0x0a70  */
    /* JADX WARN: Code duplicated, block: B:265:0x0aab  */
    /* JADX WARN: Code duplicated, block: B:268:0x0ab4  */
    /* JADX WARN: Code duplicated, block: B:269:0x0ae5  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:88:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:90:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:92:0x0105  */
    /* JADX WARN: Code duplicated, block: B:93:0x0108  */
    /* JADX WARN: Code duplicated, block: B:96:0x0111  */
    /* JADX WARN: Code duplicated, block: B:97:0x0116  */
    /* JADX WARN: Code duplicated, block: B:99:0x011a  */
    private static final void MarketRow(final MarketPlugin p, final InstalledPlugin inst, final String busy, final PluginInstaller.Dl dl, final boolean showOriginal, final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, final Function0<Unit> function3, String fitTag, boolean mobile, Composer $composer, final int $changed, final int $changed1, final int i) throws NoWhenBranchMatchedException {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        String fitTag2;
        boolean mobile2;
        String description;
        int $dirty1;
        boolean invalid$iv;
        Object it$iv;
        int compositeKeyHash$iv$iv;
        Function0 factory$iv$iv$iv;
        int $dirty;
        Function0 factory$iv$iv$iv2;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        int compositeKeyHash$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Composer $composer2;
        Function0 factory$iv$iv$iv4;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        int compositeKeyHash$iv$iv3;
        Function0 factory$iv$iv$iv5;
        Function0 factory$iv$iv$iv6;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        int compositeKeyHash$iv$iv4;
        Function0 factory$iv$iv$iv7;
        Function0 factory$iv$iv$iv8;
        Composer $this$Layout_u24lambda_u240$iv$iv4;
        String str;
        List $this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135;
        String license;
        Object it$iv2;
        String fitTag3;
        Conversion conversion;
        String str2;
        Conversion c;
        String str3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer $composer3 = $composer.startRestartGroup(-1461779717);
        ComposerKt.sourceInformation($composer3, "C(MarketRow)P(9,3!2,10,8,7,6,5)511@26706L25,516@26868L23,519@27057L39,513@26805L2623:PluginScreens.kt#hwx2u1");
        int $dirty2 = $changed;
        int $dirty3 = $changed1;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer3.changedInstance(p) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty2 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty2 |= $composer3.changedInstance(inst) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty2 |= 384;
        } else if (($changed & 384) == 0) {
            $dirty2 |= $composer3.changed(busy) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty2 |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty2 |= $composer3.changed(dl) ? 2048 : 1024;
        }
        if ((i & 16) != 0) {
            $dirty2 |= 24576;
        } else if (($changed & 24576) == 0) {
            $dirty2 |= $composer3.changed(showOriginal) ? OpenAIProvider.CHAT_COMPLETIONS_DEFAULT_MAX_TOKENS : 8192;
        }
        if ((i & 32) != 0) {
            $dirty2 |= 196608;
        } else if ((196608 & $changed) == 0) {
            $dirty2 |= $composer3.changedInstance(function0) ? 131072 : DshToolPolicy.OUTPUT_CAP;
        }
        if ((i & 64) != 0) {
            $dirty2 |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty2 |= $composer3.changedInstance(function1) ? 1048576 : 524288;
        }
        if ((i & 128) == 0) {
            if ((12582912 & $changed) == 0) {
                i2 = $composer3.changedInstance(function2) ? 8388608 : BackupCrypto.SEGMENT_SIZE;
            }
            if ((i & 256) != 0) {
                if ((100663296 & $changed) == 0) {
                    if ($composer3.changedInstance(function3)) {
                        i3 = BackupFormat.MAX_SHARD_BYTES;
                    } else {
                        i3 = 33554432;
                    }
                }
                i4 = i & DisplayBitmapLimits.MAX_THUMBNAIL_EDGE_PX;
                if (i4 != 0) {
                    $dirty2 |= 805306368;
                } else if (($changed & 805306368) != 0) {
                    if ($composer3.changed(fitTag)) {
                        i5 = 536870912;
                    } else {
                        i5 = 268435456;
                    }
                    $dirty2 |= i5;
                }
                i6 = i & 1024;
                if (i6 != 0) {
                    $dirty3 |= 6;
                } else if (($changed1 & 6) != 0) {
                    if ($composer3.changed(mobile)) {
                        i7 = 4;
                    } else {
                        i7 = 2;
                    }
                    $dirty3 |= i7;
                }
                if (($dirty2 & 306783379) != 306783378 && ($dirty3 & 3) == 2 && $composer3.getSkipping()) {
                    $composer3.skipToGroupEnd();
                    fitTag3 = fitTag;
                    mobile2 = mobile;
                    $dirty = $dirty2;
                    $dirty1 = $dirty3;
                    $composer2 = $composer3;
                } else {
                    if (i4 != 0) {
                        fitTag2 = null;
                    } else {
                        fitTag2 = fitTag;
                    }
                    if (i6 != 0) {
                        mobile2 = false;
                    } else {
                        mobile2 = mobile;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1461779717, $dirty2, $dirty3, "com.openminis.app.mibot.plugins.MarketRow (PluginScreens.kt:510)");
                    }
                    String zh = rememberZh(p.getDescription(), $composer3, 0);
                    if (!showOriginal || zh == null) {
                        description = p.getDescription();
                    } else {
                        description = zh;
                    }
                    String desc = description;
                    $dirty1 = $dirty3;
                    Modifier modifier = PaddingKt.padding-VpY3zN4(ClickableKt.combinedClickable-hoGz1lA$default(FrostKt.frosted-vM50KUM(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), (Shape) null, (FrostLevel) null, false, 0.0f, (HazeState) null, 0L, $composer3, 3078, 59), false, (String) null, (Role) null, (String) null, function0, (Function0) null, false, (MutableInteractionSource) null, function1, 239, (Object) null), RowPadH, Dp.constructor-impl(10));
                    $composer3.startReplaceGroup(-1390047586);
                    ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
                    invalid$iv = $composer3.changedInstance(p);
                    it$iv = $composer3.rememberedValue();
                    if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda28
                            public final Object invoke(Object obj) {
                                return PluginScreensKt.MarketRow$lambda$131$lambda$130(p, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer3.endReplaceGroup();
                    Modifier modifier$iv = SemanticsModifierKt.semantics$default(modifier, false, (Function1) it$iv, 1, (Object) null);
                    Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                    factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                    $dirty = $dirty2;
                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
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
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                    int i8 = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i9 = ((384 >> 6) & 112) | 6;
                    RowScope $this$MarketRow_u24lambda_u24142 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1301197164, "C522@27157L33,523@27199L29,524@27237L2185:PluginScreens.kt#hwx2u1");
                    m125PluginAvatar6a0pyJM(p.getAvatarUrl(), p.getName(), 0.0f, $composer3, 0, 4);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
                    Modifier modifier$iv2 = RowScope.weight$default($this$MarketRow_u24lambda_u24142, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                    int $changed$iv$iv$iv2 = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                    MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, $changed$iv$iv$iv2);
                    int $changed$iv$iv2 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                    factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv2 << 6) & 896) | 6;
                    $composer2 = $composer3;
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
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                    int i10 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                    int i11 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -184089031, "C525@27370L11,525@27279L213,527@27505L1854:PluginScreens.kt#hwx2u1");
                    TextKt.Text--4IGK_g(p.getName(), SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), MibotType.INSTANCE.getBody-XSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer3, 199728, 3120, 120784);
                    Modifier modifier$iv3 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(2), 0.0f, 0.0f, 13, (Object) null);
                    Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                    int $changed$iv$iv3 = (390 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                    factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv4 = (($changed$iv$iv3 << 6) & 896) | 6;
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
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                    int i12 = ($changed$iv$iv$iv4 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i13 = ((390 >> 6) & 112) | 6;
                    RowScope $this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1683202962, "C528@27620L1157,544@28794L29:PluginScreens.kt#hwx2u1");
                    Modifier modifier$iv4 = RowScope.weight$default($this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv4 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
                    factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv5 = (($changed$iv$iv4 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv8 = factory$iv$iv$iv7;
                        $composer3.createNode(factory$iv$iv$iv8);
                    } else {
                        factory$iv$iv$iv8 = factory$iv$iv$iv7;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv4);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                    int i14 = ($changed$iv$iv$iv5 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                    int i15 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -202263505, "C530@27817L11,529@27670L291,539@28491L12,540@28595L11,538@28351L408:PluginScreens.kt#hwx2u1");
                    str = desc;
                    if (StringsKt.isBlank(str)) {
                        str = "（无描述）";
                    }
                    TextKt.Text--4IGK_g(str, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(34), 0.0f, 2, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getSecondary-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.getSecondaryLine-XSAIIZE(), TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, (TextStyle) null, $composer3, 3120, 3126, 119792);
                    $this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135 = CollectionsKt.createListBuilder();
                    if (showOriginal) {
                        $this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135.add("原文");
                    }
                    if (fitTag2 != null) {
                        String it = fitTag2;
                        Boolean.valueOf($this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135.add(it));
                    }
                    if (mobile2) {
                        $this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135.add("移动目录");
                    }
                    if (inst == null && (c = inst.getConversion()) != null) {
                        switch (WhenMappings.$EnumSwitchMapping$1[c.getState().ordinal()]) {
                            case OmegaControl.AUTONOMY_SEMI /* 1 */:
                                str3 = "已转换";
                                break;
                            case OmegaControl.AUTONOMY_FULL /* 2 */:
                                str3 = "部分可用";
                                break;
                            case 3:
                                str3 = "无法转换";
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        $this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135.add(str3);
                        Unit unit = Unit.INSTANCE;
                        Unit unit2 = Unit.INSTANCE;
                    }
                    List tags = CollectionsKt.build($this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135);
                    String strStarText = starText(p.getStars());
                    String strOf = PluginCategories.INSTANCE.of(p);
                    license = p.getLicense();
                    if (StringsKt.isBlank(license)) {
                        license = "未声明";
                    }
                    List list = tags;
                    $composer3.startReplaceGroup(1378973887);
                    ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
                    it$iv2 = $composer3.rememberedValue();
                    fitTag3 = fitTag2;
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv2 = new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda29
                            public final Object invoke(Object obj) {
                                return PluginScreensKt.MarketRow$lambda$142$lambda$141$lambda$140$lambda$139$lambda$138$lambda$137((String) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer3.endReplaceGroup();
                    TextKt.Text--4IGK_g("★ " + strStarText + " · " + strOf + " · " + ((Object) license) + CollectionsKt.joinToString$default(list, str, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) it$iv2, 30, (Object) null), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(3), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getCaption-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, Tnum, $composer3, 3120, 1575984, 55280);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer3, 6);
                    if (busy != null) {
                        $composer3.startReplaceGroup(-638401034);
                        ComposerKt.sourceInformation($composer3, "546@28883L66");
                        if (StringsKt.startsWith$default(busy, "转换", false, 2, (Object) null)) {
                            str2 = "转换中";
                        } else {
                            str2 = "处理中";
                        }
                        ActionButton(str2, 2, null, $composer3, 432);
                        $composer3.endReplaceGroup();
                    } else if (function3 != null) {
                        if (inst != null) {
                            conversion = inst.getConversion();
                        } else {
                            conversion = null;
                        }
                        if (conversion != null && (inst == null || p.getPushedAt() <= inst.getPushedAt() + ((long) 60000))) {
                            $composer3.startReplaceGroup(-638394860);
                            ComposerKt.sourceInformation($composer3, "547@29077L32");
                            ActionButton("转换", 3, function3, $composer3, (($dirty >> 18) & 896) | 54);
                            $composer3.endReplaceGroup();
                        } else if (inst == null) {
                            $composer3.startReplaceGroup(-638392652);
                            ComposerKt.sourceInformation($composer3, "548@29146L32");
                            ActionButton("安装", 0, function2, $composer3, (($dirty >> 15) & 896) | 54);
                            $composer3.endReplaceGroup();
                        } else if (p.getPushedAt() > inst.getPushedAt() + ((long) 60000)) {
                            $composer3.startReplaceGroup(-638389708);
                            ComposerKt.sourceInformation($composer3, "549@29238L32");
                            ActionButton("更新", 1, function2, $composer3, (($dirty >> 15) & 896) | 54);
                            $composer3.endReplaceGroup();
                        } else {
                            $composer3.startReplaceGroup(-638387760);
                            ComposerKt.sourceInformation($composer3, "550@29299L28");
                            ActionButton("已安装", 2, null, $composer3, 438);
                            $composer3.endReplaceGroup();
                        }
                    } else if (inst == null) {
                        $composer3.startReplaceGroup(-638392652);
                        ComposerKt.sourceInformation($composer3, "548@29146L32");
                        ActionButton("安装", 0, function2, $composer3, (($dirty >> 15) & 896) | 54);
                        $composer3.endReplaceGroup();
                    } else if (p.getPushedAt() > inst.getPushedAt() + ((long) 60000)) {
                        $composer3.startReplaceGroup(-638389708);
                        ComposerKt.sourceInformation($composer3, "549@29238L32");
                        ActionButton("更新", 1, function2, $composer3, (($dirty >> 15) & 896) | 54);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(-638387760);
                        ComposerKt.sourceInformation($composer3, "550@29299L28");
                        ActionButton("已安装", 2, null, $composer3, 438);
                        $composer3.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(2072336509);
                    ComposerKt.sourceInformation($composer3, "553@29390L22");
                    if (busy != null) {
                        DownloadLine(busy, dl, $composer3, (($dirty >> 6) & 14) | (($dirty >> 6) & 112));
                    }
                    $composer3.endReplaceGroup();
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
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final String str4 = fitTag3;
                    final boolean z = mobile2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda30
                        public final Object invoke(Object obj, Object obj2) {
                            return PluginScreensKt.MarketRow$lambda$143(p, inst, busy, dl, showOriginal, function0, function1, function2, function3, str4, z, $changed, $changed1, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 = 100663296;
            $dirty2 |= i3;
            i4 = i & DisplayBitmapLimits.MAX_THUMBNAIL_EDGE_PX;
            if (i4 != 0) {
                $dirty2 |= 805306368;
            } else if (($changed & 805306368) != 0) {
                if ($composer3.changed(fitTag)) {
                    i5 = 536870912;
                } else {
                    i5 = 268435456;
                }
                $dirty2 |= i5;
            }
            i6 = i & 1024;
            if (i6 != 0) {
                $dirty3 |= 6;
            } else if (($changed1 & 6) != 0) {
                if ($composer3.changed(mobile)) {
                    i7 = 4;
                } else {
                    i7 = 2;
                }
                $dirty3 |= i7;
            }
            if (($dirty2 & 306783379) != 306783378) {
                if (i4 != 0) {
                    fitTag2 = null;
                } else {
                    fitTag2 = fitTag;
                }
                if (i6 != 0) {
                    mobile2 = false;
                } else {
                    mobile2 = mobile;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1461779717, $dirty2, $dirty3, "com.openminis.app.mibot.plugins.MarketRow (PluginScreens.kt:510)");
                }
                String zh2 = rememberZh(p.getDescription(), $composer3, 0);
                if (showOriginal) {
                    description = p.getDescription();
                } else {
                    description = p.getDescription();
                }
                String desc2 = description;
                $dirty1 = $dirty3;
                Modifier modifier2 = PaddingKt.padding-VpY3zN4(ClickableKt.combinedClickable-hoGz1lA$default(FrostKt.frosted-vM50KUM(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), (Shape) null, (FrostLevel) null, false, 0.0f, (HazeState) null, 0L, $composer3, 3078, 59), false, (String) null, (Role) null, (String) null, function0, (Function0) null, false, (MutableInteractionSource) null, function1, 239, (Object) null), RowPadH, Dp.constructor-impl(10));
                $composer3.startReplaceGroup(-1390047586);
                ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
                invalid$iv = $composer3.changedInstance(p);
                it$iv = $composer3.rememberedValue();
                if (!invalid$iv) {
                }
                Object value$iv3 = new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda28
                    public final Object invoke(Object obj) {
                        return PluginScreensKt.MarketRow$lambda$131$lambda$130(p, (SemanticsPropertyReceiver) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv3);
                it$iv = value$iv3;
                $composer3.endReplaceGroup();
                Modifier modifier$iv5 = SemanticsModifierKt.semantics$default(modifier2, false, (Function1) it$iv, 1, (Object) null);
                Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getTop();
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv5 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                $dirty = $dirty2;
                int $changed$iv$iv$iv6 = (($changed$iv$iv5 << 6) & 896) | 6;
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
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv5);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                int i16 = ($changed$iv$iv$iv6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i17 = ((384 >> 6) & 112) | 6;
                RowScope $this$MarketRow_u24lambda_u24143 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -1301197164, "C522@27157L33,523@27199L29,524@27237L2185:PluginScreens.kt#hwx2u1");
                m125PluginAvatar6a0pyJM(p.getAvatarUrl(), p.getName(), 0.0f, $composer3, 0, 4);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
                Modifier modifier$iv6 = RowScope.weight$default($this$MarketRow_u24lambda_u24143, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
                int $changed$iv$iv$iv7 = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer3, $changed$iv$iv$iv7);
                int $changed$iv$iv6 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer3, modifier$iv6);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv8 = (($changed$iv$iv6 << 6) & 896) | 6;
                $composer2 = $composer3;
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
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv6);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                int i18 = ($changed$iv$iv$iv8 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                int i19 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -184089031, "C525@27370L11,525@27279L213,527@27505L1854:PluginScreens.kt#hwx2u1");
                TextKt.Text--4IGK_g(p.getName(), SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), MibotType.INSTANCE.getBody-XSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer3, 199728, 3120, 120784);
                Modifier modifier$iv7 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(2), 0.0f, 0.0f, 13, (Object) null);
                Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv7 = (390 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer3, modifier$iv7);
                factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv9 = (($changed$iv$iv7 << 6) & 896) | 6;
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
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv7);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                int i110 = ($changed$iv$iv$iv9 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i111 = ((390 >> 6) & 112) | 6;
                RowScope $this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24141 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1683202962, "C528@27620L1157,544@28794L29:PluginScreens.kt#hwx2u1");
                Modifier modifier$iv8 = RowScope.weight$default($this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24141, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv8 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv8 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv8 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer3, modifier$iv8);
                factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv10 = (($changed$iv$iv8 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv8 = factory$iv$iv$iv7;
                    $composer3.createNode(factory$iv$iv$iv8);
                } else {
                    factory$iv$iv$iv8 = factory$iv$iv$iv7;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv8 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv8);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                int i112 = ($changed$iv$iv$iv10 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
                int i113 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -202263505, "C530@27817L11,529@27670L291,539@28491L12,540@28595L11,538@28351L408:PluginScreens.kt#hwx2u1");
                str = desc2;
                if (StringsKt.isBlank(str)) {
                    str = "（无描述）";
                }
                TextKt.Text--4IGK_g(str, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(34), 0.0f, 2, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getSecondary-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.getSecondaryLine-XSAIIZE(), TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, (TextStyle) null, $composer3, 3120, 3126, 119792);
                $this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135 = CollectionsKt.createListBuilder();
                if (showOriginal) {
                    $this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135.add("原文");
                }
                if (fitTag2 != null) {
                    String it2 = fitTag2;
                    Boolean.valueOf($this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135.add(it2));
                }
                if (mobile2) {
                    $this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135.add("移动目录");
                }
                if (inst == null) {
                }
                List tags2 = CollectionsKt.build($this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135);
                String strStarText2 = starText(p.getStars());
                String strOf2 = PluginCategories.INSTANCE.of(p);
                license = p.getLicense();
                if (StringsKt.isBlank(license)) {
                    license = "未声明";
                }
                List list2 = tags2;
                $composer3.startReplaceGroup(1378973887);
                ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
                it$iv2 = $composer3.rememberedValue();
                fitTag3 = fitTag2;
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda29
                        public final Object invoke(Object obj) {
                            return PluginScreensKt.MarketRow$lambda$142$lambda$141$lambda$140$lambda$139$lambda$138$lambda$137((String) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv4);
                    it$iv2 = value$iv4;
                }
                $composer3.endReplaceGroup();
                TextKt.Text--4IGK_g("★ " + strStarText2 + " · " + strOf2 + " · " + ((Object) license) + CollectionsKt.joinToString$default(list2, str, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) it$iv2, 30, (Object) null), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(3), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getCaption-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, Tnum, $composer3, 3120, 1575984, 55280);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer3, 6);
                if (busy != null) {
                    $composer3.startReplaceGroup(-638401034);
                    ComposerKt.sourceInformation($composer3, "546@28883L66");
                    if (StringsKt.startsWith$default(busy, "转换", false, 2, (Object) null)) {
                        str2 = "转换中";
                    } else {
                        str2 = "处理中";
                    }
                    ActionButton(str2, 2, null, $composer3, 432);
                    $composer3.endReplaceGroup();
                } else if (function3 != null) {
                    if (inst != null) {
                        conversion = inst.getConversion();
                    } else {
                        conversion = null;
                    }
                    if (conversion != null) {
                        if (inst == null) {
                            $composer3.startReplaceGroup(-638392652);
                            ComposerKt.sourceInformation($composer3, "548@29146L32");
                            ActionButton("安装", 0, function2, $composer3, (($dirty >> 15) & 896) | 54);
                            $composer3.endReplaceGroup();
                        } else if (p.getPushedAt() > inst.getPushedAt() + ((long) 60000)) {
                            $composer3.startReplaceGroup(-638389708);
                            ComposerKt.sourceInformation($composer3, "549@29238L32");
                            ActionButton("更新", 1, function2, $composer3, (($dirty >> 15) & 896) | 54);
                            $composer3.endReplaceGroup();
                        } else {
                            $composer3.startReplaceGroup(-638387760);
                            ComposerKt.sourceInformation($composer3, "550@29299L28");
                            ActionButton("已安装", 2, null, $composer3, 438);
                            $composer3.endReplaceGroup();
                        }
                    } else if (inst == null) {
                        $composer3.startReplaceGroup(-638392652);
                        ComposerKt.sourceInformation($composer3, "548@29146L32");
                        ActionButton("安装", 0, function2, $composer3, (($dirty >> 15) & 896) | 54);
                        $composer3.endReplaceGroup();
                    } else if (p.getPushedAt() > inst.getPushedAt() + ((long) 60000)) {
                        $composer3.startReplaceGroup(-638389708);
                        ComposerKt.sourceInformation($composer3, "549@29238L32");
                        ActionButton("更新", 1, function2, $composer3, (($dirty >> 15) & 896) | 54);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(-638387760);
                        ComposerKt.sourceInformation($composer3, "550@29299L28");
                        ActionButton("已安装", 2, null, $composer3, 438);
                        $composer3.endReplaceGroup();
                    }
                } else if (inst == null) {
                    $composer3.startReplaceGroup(-638392652);
                    ComposerKt.sourceInformation($composer3, "548@29146L32");
                    ActionButton("安装", 0, function2, $composer3, (($dirty >> 15) & 896) | 54);
                    $composer3.endReplaceGroup();
                } else if (p.getPushedAt() > inst.getPushedAt() + ((long) 60000)) {
                    $composer3.startReplaceGroup(-638389708);
                    ComposerKt.sourceInformation($composer3, "549@29238L32");
                    ActionButton("更新", 1, function2, $composer3, (($dirty >> 15) & 896) | 54);
                    $composer3.endReplaceGroup();
                } else {
                    $composer3.startReplaceGroup(-638387760);
                    ComposerKt.sourceInformation($composer3, "550@29299L28");
                    ActionButton("已安装", 2, null, $composer3, 438);
                    $composer3.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(2072336509);
                ComposerKt.sourceInformation($composer3, "553@29390L22");
                if (busy != null) {
                    DownloadLine(busy, dl, $composer3, (($dirty >> 6) & 14) | (($dirty >> 6) & 112));
                }
                $composer3.endReplaceGroup();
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
                if (i4 != 0) {
                    fitTag2 = null;
                } else {
                    fitTag2 = fitTag;
                }
                if (i6 != 0) {
                    mobile2 = false;
                } else {
                    mobile2 = mobile;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1461779717, $dirty2, $dirty3, "com.openminis.app.mibot.plugins.MarketRow (PluginScreens.kt:510)");
                }
                String zh3 = rememberZh(p.getDescription(), $composer3, 0);
                if (showOriginal) {
                    description = p.getDescription();
                } else {
                    description = p.getDescription();
                }
                String desc3 = description;
                $dirty1 = $dirty3;
                Modifier modifier3 = PaddingKt.padding-VpY3zN4(ClickableKt.combinedClickable-hoGz1lA$default(FrostKt.frosted-vM50KUM(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), (Shape) null, (FrostLevel) null, false, 0.0f, (HazeState) null, 0L, $composer3, 3078, 59), false, (String) null, (Role) null, (String) null, function0, (Function0) null, false, (MutableInteractionSource) null, function1, 239, (Object) null), RowPadH, Dp.constructor-impl(10));
                $composer3.startReplaceGroup(-1390047586);
                ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
                invalid$iv = $composer3.changedInstance(p);
                it$iv = $composer3.rememberedValue();
                if (!invalid$iv) {
                }
                Object value$iv5 = new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda28
                    public final Object invoke(Object obj) {
                        return PluginScreensKt.MarketRow$lambda$131$lambda$130(p, (SemanticsPropertyReceiver) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv5);
                it$iv = value$iv5;
                $composer3.endReplaceGroup();
                Modifier modifier$iv9 = SemanticsModifierKt.semantics$default(modifier3, false, (Function1) it$iv, 1, (Object) null);
                Alignment.Vertical verticalAlignment$iv5 = Alignment.Companion.getTop();
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv9 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, verticalAlignment$iv5, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv9 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv9 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer3, modifier$iv9);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                $dirty = $dirty2;
                int $changed$iv$iv$iv11 = (($changed$iv$iv9 << 6) & 896) | 6;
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
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv9 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv9);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                int i114 = ($changed$iv$iv$iv11 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i115 = ((384 >> 6) & 112) | 6;
                RowScope $this$MarketRow_u24lambda_u24144 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -1301197164, "C522@27157L33,523@27199L29,524@27237L2185:PluginScreens.kt#hwx2u1");
                m125PluginAvatar6a0pyJM(p.getAvatarUrl(), p.getName(), 0.0f, $composer3, 0, 4);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
                Modifier modifier$iv10 = RowScope.weight$default($this$MarketRow_u24lambda_u24144, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv5 = Alignment.Companion.getStart();
                int $changed$iv$iv$iv12 = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                MeasurePolicy measurePolicy$iv10 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv5, $composer3, $changed$iv$iv$iv12);
                int $changed$iv$iv10 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv10 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer3, modifier$iv10);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv13 = (($changed$iv$iv10 << 6) & 896) | 6;
                $composer2 = $composer3;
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
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv10 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv10);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
                int i116 = ($changed$iv$iv$iv13 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope5 = ColumnScopeInstance.INSTANCE;
                int i117 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -184089031, "C525@27370L11,525@27279L213,527@27505L1854:PluginScreens.kt#hwx2u1");
                TextKt.Text--4IGK_g(p.getName(), SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), MibotType.INSTANCE.getBody-XSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer3, 199728, 3120, 120784);
                Modifier modifier$iv11 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(2), 0.0f, 0.0f, 13, (Object) null);
                Alignment.Vertical verticalAlignment$iv6 = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv6 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv11 = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, verticalAlignment$iv6, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv11 = (390 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv11 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer3, modifier$iv11);
                factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv14 = (($changed$iv$iv11 << 6) & 896) | 6;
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
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv11 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv11);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
                int i118 = ($changed$iv$iv$iv14 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i119 = ((390 >> 6) & 112) | 6;
                RowScope $this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24142 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1683202962, "C528@27620L1157,544@28794L29:PluginScreens.kt#hwx2u1");
                Modifier modifier$iv12 = RowScope.weight$default($this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24142, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv6 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv6 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv12 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv6, horizontalAlignment$iv6, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv12 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv12 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer3, modifier$iv12);
                factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv15 = (($changed$iv$iv12 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv8 = factory$iv$iv$iv7;
                    $composer3.createNode(factory$iv$iv$iv8);
                } else {
                    factory$iv$iv$iv8 = factory$iv$iv$iv7;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv12, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv12 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv12);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv12, ComposeUiNode.Companion.getSetModifier());
                int i1110 = ($changed$iv$iv$iv15 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope6 = ColumnScopeInstance.INSTANCE;
                int i1111 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -202263505, "C530@27817L11,529@27670L291,539@28491L12,540@28595L11,538@28351L408:PluginScreens.kt#hwx2u1");
                str = desc3;
                if (StringsKt.isBlank(str)) {
                    str = "（无描述）";
                }
                TextKt.Text--4IGK_g(str, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(34), 0.0f, 2, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getSecondary-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.getSecondaryLine-XSAIIZE(), TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, (TextStyle) null, $composer3, 3120, 3126, 119792);
                $this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135 = CollectionsKt.createListBuilder();
                if (showOriginal) {
                    $this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135.add("原文");
                }
                if (fitTag2 != null) {
                    String it3 = fitTag2;
                    Boolean.valueOf($this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135.add(it3));
                }
                if (mobile2) {
                    $this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135.add("移动目录");
                }
                if (inst == null) {
                }
                List tags3 = CollectionsKt.build($this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135);
                String strStarText3 = starText(p.getStars());
                String strOf3 = PluginCategories.INSTANCE.of(p);
                license = p.getLicense();
                if (StringsKt.isBlank(license)) {
                    license = "未声明";
                }
                List list3 = tags3;
                $composer3.startReplaceGroup(1378973887);
                ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
                it$iv2 = $composer3.rememberedValue();
                fitTag3 = fitTag2;
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv6 = new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda29
                        public final Object invoke(Object obj) {
                            return PluginScreensKt.MarketRow$lambda$142$lambda$141$lambda$140$lambda$139$lambda$138$lambda$137((String) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv6);
                    it$iv2 = value$iv6;
                }
                $composer3.endReplaceGroup();
                TextKt.Text--4IGK_g("★ " + strStarText3 + " · " + strOf3 + " · " + ((Object) license) + CollectionsKt.joinToString$default(list3, str, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) it$iv2, 30, (Object) null), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(3), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getCaption-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, Tnum, $composer3, 3120, 1575984, 55280);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer3, 6);
                if (busy != null) {
                    $composer3.startReplaceGroup(-638401034);
                    ComposerKt.sourceInformation($composer3, "546@28883L66");
                    if (StringsKt.startsWith$default(busy, "转换", false, 2, (Object) null)) {
                        str2 = "转换中";
                    } else {
                        str2 = "处理中";
                    }
                    ActionButton(str2, 2, null, $composer3, 432);
                    $composer3.endReplaceGroup();
                } else if (function3 != null) {
                    if (inst != null) {
                        conversion = inst.getConversion();
                    } else {
                        conversion = null;
                    }
                    if (conversion != null) {
                        if (inst == null) {
                            $composer3.startReplaceGroup(-638392652);
                            ComposerKt.sourceInformation($composer3, "548@29146L32");
                            ActionButton("安装", 0, function2, $composer3, (($dirty >> 15) & 896) | 54);
                            $composer3.endReplaceGroup();
                        } else if (p.getPushedAt() > inst.getPushedAt() + ((long) 60000)) {
                            $composer3.startReplaceGroup(-638389708);
                            ComposerKt.sourceInformation($composer3, "549@29238L32");
                            ActionButton("更新", 1, function2, $composer3, (($dirty >> 15) & 896) | 54);
                            $composer3.endReplaceGroup();
                        } else {
                            $composer3.startReplaceGroup(-638387760);
                            ComposerKt.sourceInformation($composer3, "550@29299L28");
                            ActionButton("已安装", 2, null, $composer3, 438);
                            $composer3.endReplaceGroup();
                        }
                    } else if (inst == null) {
                        $composer3.startReplaceGroup(-638392652);
                        ComposerKt.sourceInformation($composer3, "548@29146L32");
                        ActionButton("安装", 0, function2, $composer3, (($dirty >> 15) & 896) | 54);
                        $composer3.endReplaceGroup();
                    } else if (p.getPushedAt() > inst.getPushedAt() + ((long) 60000)) {
                        $composer3.startReplaceGroup(-638389708);
                        ComposerKt.sourceInformation($composer3, "549@29238L32");
                        ActionButton("更新", 1, function2, $composer3, (($dirty >> 15) & 896) | 54);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(-638387760);
                        ComposerKt.sourceInformation($composer3, "550@29299L28");
                        ActionButton("已安装", 2, null, $composer3, 438);
                        $composer3.endReplaceGroup();
                    }
                } else if (inst == null) {
                    $composer3.startReplaceGroup(-638392652);
                    ComposerKt.sourceInformation($composer3, "548@29146L32");
                    ActionButton("安装", 0, function2, $composer3, (($dirty >> 15) & 896) | 54);
                    $composer3.endReplaceGroup();
                } else if (p.getPushedAt() > inst.getPushedAt() + ((long) 60000)) {
                    $composer3.startReplaceGroup(-638389708);
                    ComposerKt.sourceInformation($composer3, "549@29238L32");
                    ActionButton("更新", 1, function2, $composer3, (($dirty >> 15) & 896) | 54);
                    $composer3.endReplaceGroup();
                } else {
                    $composer3.startReplaceGroup(-638387760);
                    ComposerKt.sourceInformation($composer3, "550@29299L28");
                    ActionButton("已安装", 2, null, $composer3, 438);
                    $composer3.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(2072336509);
                ComposerKt.sourceInformation($composer3, "553@29390L22");
                if (busy != null) {
                    DownloadLine(busy, dl, $composer3, (($dirty >> 6) & 14) | (($dirty >> 6) & 112));
                }
                $composer3.endReplaceGroup();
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
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final String str5 = fitTag3;
                final boolean z2 = mobile2;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda30
                    public final Object invoke(Object obj, Object obj2) {
                        return PluginScreensKt.MarketRow$lambda$143(p, inst, busy, dl, showOriginal, function0, function1, function2, function3, str5, z2, $changed, $changed1, i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i2 = 12582912;
        $dirty2 |= i2;
        if ((i & 256) != 0) {
            if ((100663296 & $changed) == 0) {
                if ($composer3.changedInstance(function3)) {
                    i3 = BackupFormat.MAX_SHARD_BYTES;
                } else {
                    i3 = 33554432;
                }
            }
            i4 = i & DisplayBitmapLimits.MAX_THUMBNAIL_EDGE_PX;
            if (i4 != 0) {
                $dirty2 |= 805306368;
            } else if (($changed & 805306368) != 0) {
                if ($composer3.changed(fitTag)) {
                    i5 = 536870912;
                } else {
                    i5 = 268435456;
                }
                $dirty2 |= i5;
            }
            i6 = i & 1024;
            if (i6 != 0) {
                $dirty3 |= 6;
            } else if (($changed1 & 6) != 0) {
                if ($composer3.changed(mobile)) {
                    i7 = 4;
                } else {
                    i7 = 2;
                }
                $dirty3 |= i7;
            }
            if (($dirty2 & 306783379) != 306783378) {
                if (i4 != 0) {
                    fitTag2 = null;
                } else {
                    fitTag2 = fitTag;
                }
                if (i6 != 0) {
                    mobile2 = false;
                } else {
                    mobile2 = mobile;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1461779717, $dirty2, $dirty3, "com.openminis.app.mibot.plugins.MarketRow (PluginScreens.kt:510)");
                }
                String zh4 = rememberZh(p.getDescription(), $composer3, 0);
                if (showOriginal) {
                    description = p.getDescription();
                } else {
                    description = p.getDescription();
                }
                String desc4 = description;
                $dirty1 = $dirty3;
                Modifier modifier4 = PaddingKt.padding-VpY3zN4(ClickableKt.combinedClickable-hoGz1lA$default(FrostKt.frosted-vM50KUM(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), (Shape) null, (FrostLevel) null, false, 0.0f, (HazeState) null, 0L, $composer3, 3078, 59), false, (String) null, (Role) null, (String) null, function0, (Function0) null, false, (MutableInteractionSource) null, function1, 239, (Object) null), RowPadH, Dp.constructor-impl(10));
                $composer3.startReplaceGroup(-1390047586);
                ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
                invalid$iv = $composer3.changedInstance(p);
                it$iv = $composer3.rememberedValue();
                if (!invalid$iv) {
                }
                Object value$iv7 = new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda28
                    public final Object invoke(Object obj) {
                        return PluginScreensKt.MarketRow$lambda$131$lambda$130(p, (SemanticsPropertyReceiver) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv7);
                it$iv = value$iv7;
                $composer3.endReplaceGroup();
                Modifier modifier$iv13 = SemanticsModifierKt.semantics$default(modifier4, false, (Function1) it$iv, 1, (Object) null);
                Alignment.Vertical verticalAlignment$iv7 = Alignment.Companion.getTop();
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv7 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv13 = RowKt.rowMeasurePolicy(horizontalArrangement$iv7, verticalAlignment$iv7, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv13 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv13 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer3, modifier$iv13);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                $dirty = $dirty2;
                int $changed$iv$iv$iv16 = (($changed$iv$iv13 << 6) & 896) | 6;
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
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv13, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv13, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv13 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv13);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv13, ComposeUiNode.Companion.getSetModifier());
                int i1112 = ($changed$iv$iv$iv16 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i1113 = ((384 >> 6) & 112) | 6;
                RowScope $this$MarketRow_u24lambda_u24145 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -1301197164, "C522@27157L33,523@27199L29,524@27237L2185:PluginScreens.kt#hwx2u1");
                m125PluginAvatar6a0pyJM(p.getAvatarUrl(), p.getName(), 0.0f, $composer3, 0, 4);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
                Modifier modifier$iv14 = RowScope.weight$default($this$MarketRow_u24lambda_u24145, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv7 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv7 = Alignment.Companion.getStart();
                int $changed$iv$iv$iv17 = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                MeasurePolicy measurePolicy$iv14 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv7, horizontalAlignment$iv7, $composer3, $changed$iv$iv$iv17);
                int $changed$iv$iv14 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv14 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer3, modifier$iv14);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv18 = (($changed$iv$iv14 << 6) & 896) | 6;
                $composer2 = $composer3;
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
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv14, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv14, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv14 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv14);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv14, ComposeUiNode.Companion.getSetModifier());
                int i1114 = ($changed$iv$iv$iv18 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope7 = ColumnScopeInstance.INSTANCE;
                int i1115 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -184089031, "C525@27370L11,525@27279L213,527@27505L1854:PluginScreens.kt#hwx2u1");
                TextKt.Text--4IGK_g(p.getName(), SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), MibotType.INSTANCE.getBody-XSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer3, 199728, 3120, 120784);
                Modifier modifier$iv15 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(2), 0.0f, 0.0f, 13, (Object) null);
                Alignment.Vertical verticalAlignment$iv8 = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv8 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv15 = RowKt.rowMeasurePolicy(horizontalArrangement$iv8, verticalAlignment$iv8, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv15 = (390 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv15 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer3, modifier$iv15);
                factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv19 = (($changed$iv$iv15 << 6) & 896) | 6;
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
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv15, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv15, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv15 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv15);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv15, ComposeUiNode.Companion.getSetModifier());
                int i1116 = ($changed$iv$iv$iv19 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i1117 = ((390 >> 6) & 112) | 6;
                RowScope $this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24143 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1683202962, "C528@27620L1157,544@28794L29:PluginScreens.kt#hwx2u1");
                Modifier modifier$iv16 = RowScope.weight$default($this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24143, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv8 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv8 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv16 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv8, horizontalAlignment$iv8, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv16 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv16 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv16 = ComposedModifierKt.materializeModifier($composer3, modifier$iv16);
                factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv110 = (($changed$iv$iv16 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv8 = factory$iv$iv$iv7;
                    $composer3.createNode(factory$iv$iv$iv8);
                } else {
                    factory$iv$iv$iv8 = factory$iv$iv$iv7;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv16, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv16, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv16 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv16);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv16, ComposeUiNode.Companion.getSetModifier());
                int i1118 = ($changed$iv$iv$iv110 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope8 = ColumnScopeInstance.INSTANCE;
                int i1119 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -202263505, "C530@27817L11,529@27670L291,539@28491L12,540@28595L11,538@28351L408:PluginScreens.kt#hwx2u1");
                str = desc4;
                if (StringsKt.isBlank(str)) {
                    str = "（无描述）";
                }
                TextKt.Text--4IGK_g(str, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(34), 0.0f, 2, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getSecondary-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.getSecondaryLine-XSAIIZE(), TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, (TextStyle) null, $composer3, 3120, 3126, 119792);
                $this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135 = CollectionsKt.createListBuilder();
                if (showOriginal) {
                    $this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135.add("原文");
                }
                if (fitTag2 != null) {
                    String it4 = fitTag2;
                    Boolean.valueOf($this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135.add(it4));
                }
                if (mobile2) {
                    $this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135.add("移动目录");
                }
                if (inst == null) {
                }
                List tags4 = CollectionsKt.build($this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135);
                String strStarText4 = starText(p.getStars());
                String strOf4 = PluginCategories.INSTANCE.of(p);
                license = p.getLicense();
                if (StringsKt.isBlank(license)) {
                    license = "未声明";
                }
                List list4 = tags4;
                $composer3.startReplaceGroup(1378973887);
                ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
                it$iv2 = $composer3.rememberedValue();
                fitTag3 = fitTag2;
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv8 = new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda29
                        public final Object invoke(Object obj) {
                            return PluginScreensKt.MarketRow$lambda$142$lambda$141$lambda$140$lambda$139$lambda$138$lambda$137((String) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv8);
                    it$iv2 = value$iv8;
                }
                $composer3.endReplaceGroup();
                TextKt.Text--4IGK_g("★ " + strStarText4 + " · " + strOf4 + " · " + ((Object) license) + CollectionsKt.joinToString$default(list4, str, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) it$iv2, 30, (Object) null), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(3), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getCaption-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, Tnum, $composer3, 3120, 1575984, 55280);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer3, 6);
                if (busy != null) {
                    $composer3.startReplaceGroup(-638401034);
                    ComposerKt.sourceInformation($composer3, "546@28883L66");
                    if (StringsKt.startsWith$default(busy, "转换", false, 2, (Object) null)) {
                        str2 = "转换中";
                    } else {
                        str2 = "处理中";
                    }
                    ActionButton(str2, 2, null, $composer3, 432);
                    $composer3.endReplaceGroup();
                } else if (function3 != null) {
                    if (inst != null) {
                        conversion = inst.getConversion();
                    } else {
                        conversion = null;
                    }
                    if (conversion != null) {
                        if (inst == null) {
                            $composer3.startReplaceGroup(-638392652);
                            ComposerKt.sourceInformation($composer3, "548@29146L32");
                            ActionButton("安装", 0, function2, $composer3, (($dirty >> 15) & 896) | 54);
                            $composer3.endReplaceGroup();
                        } else if (p.getPushedAt() > inst.getPushedAt() + ((long) 60000)) {
                            $composer3.startReplaceGroup(-638389708);
                            ComposerKt.sourceInformation($composer3, "549@29238L32");
                            ActionButton("更新", 1, function2, $composer3, (($dirty >> 15) & 896) | 54);
                            $composer3.endReplaceGroup();
                        } else {
                            $composer3.startReplaceGroup(-638387760);
                            ComposerKt.sourceInformation($composer3, "550@29299L28");
                            ActionButton("已安装", 2, null, $composer3, 438);
                            $composer3.endReplaceGroup();
                        }
                    } else if (inst == null) {
                        $composer3.startReplaceGroup(-638392652);
                        ComposerKt.sourceInformation($composer3, "548@29146L32");
                        ActionButton("安装", 0, function2, $composer3, (($dirty >> 15) & 896) | 54);
                        $composer3.endReplaceGroup();
                    } else if (p.getPushedAt() > inst.getPushedAt() + ((long) 60000)) {
                        $composer3.startReplaceGroup(-638389708);
                        ComposerKt.sourceInformation($composer3, "549@29238L32");
                        ActionButton("更新", 1, function2, $composer3, (($dirty >> 15) & 896) | 54);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(-638387760);
                        ComposerKt.sourceInformation($composer3, "550@29299L28");
                        ActionButton("已安装", 2, null, $composer3, 438);
                        $composer3.endReplaceGroup();
                    }
                } else if (inst == null) {
                    $composer3.startReplaceGroup(-638392652);
                    ComposerKt.sourceInformation($composer3, "548@29146L32");
                    ActionButton("安装", 0, function2, $composer3, (($dirty >> 15) & 896) | 54);
                    $composer3.endReplaceGroup();
                } else if (p.getPushedAt() > inst.getPushedAt() + ((long) 60000)) {
                    $composer3.startReplaceGroup(-638389708);
                    ComposerKt.sourceInformation($composer3, "549@29238L32");
                    ActionButton("更新", 1, function2, $composer3, (($dirty >> 15) & 896) | 54);
                    $composer3.endReplaceGroup();
                } else {
                    $composer3.startReplaceGroup(-638387760);
                    ComposerKt.sourceInformation($composer3, "550@29299L28");
                    ActionButton("已安装", 2, null, $composer3, 438);
                    $composer3.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(2072336509);
                ComposerKt.sourceInformation($composer3, "553@29390L22");
                if (busy != null) {
                    DownloadLine(busy, dl, $composer3, (($dirty >> 6) & 14) | (($dirty >> 6) & 112));
                }
                $composer3.endReplaceGroup();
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
                if (i4 != 0) {
                    fitTag2 = null;
                } else {
                    fitTag2 = fitTag;
                }
                if (i6 != 0) {
                    mobile2 = false;
                } else {
                    mobile2 = mobile;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1461779717, $dirty2, $dirty3, "com.openminis.app.mibot.plugins.MarketRow (PluginScreens.kt:510)");
                }
                String zh5 = rememberZh(p.getDescription(), $composer3, 0);
                if (showOriginal) {
                    description = p.getDescription();
                } else {
                    description = p.getDescription();
                }
                String desc5 = description;
                $dirty1 = $dirty3;
                Modifier modifier5 = PaddingKt.padding-VpY3zN4(ClickableKt.combinedClickable-hoGz1lA$default(FrostKt.frosted-vM50KUM(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), (Shape) null, (FrostLevel) null, false, 0.0f, (HazeState) null, 0L, $composer3, 3078, 59), false, (String) null, (Role) null, (String) null, function0, (Function0) null, false, (MutableInteractionSource) null, function1, 239, (Object) null), RowPadH, Dp.constructor-impl(10));
                $composer3.startReplaceGroup(-1390047586);
                ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
                invalid$iv = $composer3.changedInstance(p);
                it$iv = $composer3.rememberedValue();
                if (!invalid$iv) {
                }
                Object value$iv9 = new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda28
                    public final Object invoke(Object obj) {
                        return PluginScreensKt.MarketRow$lambda$131$lambda$130(p, (SemanticsPropertyReceiver) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv9);
                it$iv = value$iv9;
                $composer3.endReplaceGroup();
                Modifier modifier$iv17 = SemanticsModifierKt.semantics$default(modifier5, false, (Function1) it$iv, 1, (Object) null);
                Alignment.Vertical verticalAlignment$iv9 = Alignment.Companion.getTop();
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv9 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv17 = RowKt.rowMeasurePolicy(horizontalArrangement$iv9, verticalAlignment$iv9, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv17 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv17 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv17 = ComposedModifierKt.materializeModifier($composer3, modifier$iv17);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                $dirty = $dirty2;
                int $changed$iv$iv$iv111 = (($changed$iv$iv17 << 6) & 896) | 6;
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
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv17, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv17, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv17 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv17);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv17, ComposeUiNode.Companion.getSetModifier());
                int i11110 = ($changed$iv$iv$iv111 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i11111 = ((384 >> 6) & 112) | 6;
                RowScope $this$MarketRow_u24lambda_u24146 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -1301197164, "C522@27157L33,523@27199L29,524@27237L2185:PluginScreens.kt#hwx2u1");
                m125PluginAvatar6a0pyJM(p.getAvatarUrl(), p.getName(), 0.0f, $composer3, 0, 4);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
                Modifier modifier$iv18 = RowScope.weight$default($this$MarketRow_u24lambda_u24146, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv9 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv9 = Alignment.Companion.getStart();
                int $changed$iv$iv$iv112 = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                MeasurePolicy measurePolicy$iv18 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv9, horizontalAlignment$iv9, $composer3, $changed$iv$iv$iv112);
                int $changed$iv$iv18 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv18 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv18 = ComposedModifierKt.materializeModifier($composer3, modifier$iv18);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv113 = (($changed$iv$iv18 << 6) & 896) | 6;
                $composer2 = $composer3;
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
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv18, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv18, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv18 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv18);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv18, ComposeUiNode.Companion.getSetModifier());
                int i11112 = ($changed$iv$iv$iv113 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope9 = ColumnScopeInstance.INSTANCE;
                int i11113 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -184089031, "C525@27370L11,525@27279L213,527@27505L1854:PluginScreens.kt#hwx2u1");
                TextKt.Text--4IGK_g(p.getName(), SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), MibotType.INSTANCE.getBody-XSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer3, 199728, 3120, 120784);
                Modifier modifier$iv19 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(2), 0.0f, 0.0f, 13, (Object) null);
                Alignment.Vertical verticalAlignment$iv10 = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv10 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv19 = RowKt.rowMeasurePolicy(horizontalArrangement$iv10, verticalAlignment$iv10, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv19 = (390 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv19 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv19 = ComposedModifierKt.materializeModifier($composer3, modifier$iv19);
                factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv114 = (($changed$iv$iv19 << 6) & 896) | 6;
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
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv19, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv19, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv19 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv19);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv19, ComposeUiNode.Companion.getSetModifier());
                int i11114 = ($changed$iv$iv$iv114 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i11115 = ((390 >> 6) & 112) | 6;
                RowScope $this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24144 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1683202962, "C528@27620L1157,544@28794L29:PluginScreens.kt#hwx2u1");
                Modifier modifier$iv110 = RowScope.weight$default($this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24144, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv10 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv10 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv110 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv10, horizontalAlignment$iv10, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv110 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv110 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv110 = ComposedModifierKt.materializeModifier($composer3, modifier$iv110);
                factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv115 = (($changed$iv$iv110 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv8 = factory$iv$iv$iv7;
                    $composer3.createNode(factory$iv$iv$iv8);
                } else {
                    factory$iv$iv$iv8 = factory$iv$iv$iv7;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv110, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv110 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv110);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv110, ComposeUiNode.Companion.getSetModifier());
                int i11116 = ($changed$iv$iv$iv115 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope10 = ColumnScopeInstance.INSTANCE;
                int i11117 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -202263505, "C530@27817L11,529@27670L291,539@28491L12,540@28595L11,538@28351L408:PluginScreens.kt#hwx2u1");
                str = desc5;
                if (StringsKt.isBlank(str)) {
                    str = "（无描述）";
                }
                TextKt.Text--4IGK_g(str, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(34), 0.0f, 2, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getSecondary-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.getSecondaryLine-XSAIIZE(), TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, (TextStyle) null, $composer3, 3120, 3126, 119792);
                $this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135 = CollectionsKt.createListBuilder();
                if (showOriginal) {
                    $this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135.add("原文");
                }
                if (fitTag2 != null) {
                    String it5 = fitTag2;
                    Boolean.valueOf($this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135.add(it5));
                }
                if (mobile2) {
                    $this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135.add("移动目录");
                }
                if (inst == null) {
                }
                List tags5 = CollectionsKt.build($this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135);
                String strStarText5 = starText(p.getStars());
                String strOf5 = PluginCategories.INSTANCE.of(p);
                license = p.getLicense();
                if (StringsKt.isBlank(license)) {
                    license = "未声明";
                }
                List list5 = tags5;
                $composer3.startReplaceGroup(1378973887);
                ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
                it$iv2 = $composer3.rememberedValue();
                fitTag3 = fitTag2;
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv10 = new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda29
                        public final Object invoke(Object obj) {
                            return PluginScreensKt.MarketRow$lambda$142$lambda$141$lambda$140$lambda$139$lambda$138$lambda$137((String) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv10);
                    it$iv2 = value$iv10;
                }
                $composer3.endReplaceGroup();
                TextKt.Text--4IGK_g("★ " + strStarText5 + " · " + strOf5 + " · " + ((Object) license) + CollectionsKt.joinToString$default(list5, str, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) it$iv2, 30, (Object) null), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(3), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getCaption-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, Tnum, $composer3, 3120, 1575984, 55280);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer3, 6);
                if (busy != null) {
                    $composer3.startReplaceGroup(-638401034);
                    ComposerKt.sourceInformation($composer3, "546@28883L66");
                    if (StringsKt.startsWith$default(busy, "转换", false, 2, (Object) null)) {
                        str2 = "转换中";
                    } else {
                        str2 = "处理中";
                    }
                    ActionButton(str2, 2, null, $composer3, 432);
                    $composer3.endReplaceGroup();
                } else if (function3 != null) {
                    if (inst != null) {
                        conversion = inst.getConversion();
                    } else {
                        conversion = null;
                    }
                    if (conversion != null) {
                        if (inst == null) {
                            $composer3.startReplaceGroup(-638392652);
                            ComposerKt.sourceInformation($composer3, "548@29146L32");
                            ActionButton("安装", 0, function2, $composer3, (($dirty >> 15) & 896) | 54);
                            $composer3.endReplaceGroup();
                        } else if (p.getPushedAt() > inst.getPushedAt() + ((long) 60000)) {
                            $composer3.startReplaceGroup(-638389708);
                            ComposerKt.sourceInformation($composer3, "549@29238L32");
                            ActionButton("更新", 1, function2, $composer3, (($dirty >> 15) & 896) | 54);
                            $composer3.endReplaceGroup();
                        } else {
                            $composer3.startReplaceGroup(-638387760);
                            ComposerKt.sourceInformation($composer3, "550@29299L28");
                            ActionButton("已安装", 2, null, $composer3, 438);
                            $composer3.endReplaceGroup();
                        }
                    } else if (inst == null) {
                        $composer3.startReplaceGroup(-638392652);
                        ComposerKt.sourceInformation($composer3, "548@29146L32");
                        ActionButton("安装", 0, function2, $composer3, (($dirty >> 15) & 896) | 54);
                        $composer3.endReplaceGroup();
                    } else if (p.getPushedAt() > inst.getPushedAt() + ((long) 60000)) {
                        $composer3.startReplaceGroup(-638389708);
                        ComposerKt.sourceInformation($composer3, "549@29238L32");
                        ActionButton("更新", 1, function2, $composer3, (($dirty >> 15) & 896) | 54);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(-638387760);
                        ComposerKt.sourceInformation($composer3, "550@29299L28");
                        ActionButton("已安装", 2, null, $composer3, 438);
                        $composer3.endReplaceGroup();
                    }
                } else if (inst == null) {
                    $composer3.startReplaceGroup(-638392652);
                    ComposerKt.sourceInformation($composer3, "548@29146L32");
                    ActionButton("安装", 0, function2, $composer3, (($dirty >> 15) & 896) | 54);
                    $composer3.endReplaceGroup();
                } else if (p.getPushedAt() > inst.getPushedAt() + ((long) 60000)) {
                    $composer3.startReplaceGroup(-638389708);
                    ComposerKt.sourceInformation($composer3, "549@29238L32");
                    ActionButton("更新", 1, function2, $composer3, (($dirty >> 15) & 896) | 54);
                    $composer3.endReplaceGroup();
                } else {
                    $composer3.startReplaceGroup(-638387760);
                    ComposerKt.sourceInformation($composer3, "550@29299L28");
                    ActionButton("已安装", 2, null, $composer3, 438);
                    $composer3.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(2072336509);
                ComposerKt.sourceInformation($composer3, "553@29390L22");
                if (busy != null) {
                    DownloadLine(busy, dl, $composer3, (($dirty >> 6) & 14) | (($dirty >> 6) & 112));
                }
                $composer3.endReplaceGroup();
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
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final String str6 = fitTag3;
                final boolean z3 = mobile2;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda30
                    public final Object invoke(Object obj, Object obj2) {
                        return PluginScreensKt.MarketRow$lambda$143(p, inst, busy, dl, showOriginal, function0, function1, function2, function3, str6, z3, $changed, $changed1, i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 = 100663296;
        $dirty2 |= i3;
        i4 = i & DisplayBitmapLimits.MAX_THUMBNAIL_EDGE_PX;
        if (i4 != 0) {
            $dirty2 |= 805306368;
        } else if (($changed & 805306368) != 0) {
            if ($composer3.changed(fitTag)) {
                i5 = 536870912;
            } else {
                i5 = 268435456;
            }
            $dirty2 |= i5;
        }
        i6 = i & 1024;
        if (i6 != 0) {
            $dirty3 |= 6;
        } else if (($changed1 & 6) != 0) {
            if ($composer3.changed(mobile)) {
                i7 = 4;
            } else {
                i7 = 2;
            }
            $dirty3 |= i7;
        }
        if (($dirty2 & 306783379) != 306783378) {
            if (i4 != 0) {
                fitTag2 = null;
            } else {
                fitTag2 = fitTag;
            }
            if (i6 != 0) {
                mobile2 = false;
            } else {
                mobile2 = mobile;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1461779717, $dirty2, $dirty3, "com.openminis.app.mibot.plugins.MarketRow (PluginScreens.kt:510)");
            }
            String zh6 = rememberZh(p.getDescription(), $composer3, 0);
            if (showOriginal) {
                description = p.getDescription();
            } else {
                description = p.getDescription();
            }
            String desc6 = description;
            $dirty1 = $dirty3;
            Modifier modifier6 = PaddingKt.padding-VpY3zN4(ClickableKt.combinedClickable-hoGz1lA$default(FrostKt.frosted-vM50KUM(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), (Shape) null, (FrostLevel) null, false, 0.0f, (HazeState) null, 0L, $composer3, 3078, 59), false, (String) null, (Role) null, (String) null, function0, (Function0) null, false, (MutableInteractionSource) null, function1, 239, (Object) null), RowPadH, Dp.constructor-impl(10));
            $composer3.startReplaceGroup(-1390047586);
            ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
            invalid$iv = $composer3.changedInstance(p);
            it$iv = $composer3.rememberedValue();
            if (!invalid$iv) {
            }
            Object value$iv11 = new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda28
                public final Object invoke(Object obj) {
                    return PluginScreensKt.MarketRow$lambda$131$lambda$130(p, (SemanticsPropertyReceiver) obj);
                }
            };
            $composer3.updateRememberedValue(value$iv11);
            it$iv = value$iv11;
            $composer3.endReplaceGroup();
            Modifier modifier$iv111 = SemanticsModifierKt.semantics$default(modifier6, false, (Function1) it$iv, 1, (Object) null);
            Alignment.Vertical verticalAlignment$iv11 = Alignment.Companion.getTop();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv11 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv111 = RowKt.rowMeasurePolicy(horizontalArrangement$iv11, verticalAlignment$iv11, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv111 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv111 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv111 = ComposedModifierKt.materializeModifier($composer3, modifier$iv111);
            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            $dirty = $dirty2;
            int $changed$iv$iv$iv116 = (($changed$iv$iv111 << 6) & 896) | 6;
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
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv111, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv111 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv111);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv111, ComposeUiNode.Companion.getSetModifier());
            int i11118 = ($changed$iv$iv$iv116 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i11119 = ((384 >> 6) & 112) | 6;
            RowScope $this$MarketRow_u24lambda_u24147 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -1301197164, "C522@27157L33,523@27199L29,524@27237L2185:PluginScreens.kt#hwx2u1");
            m125PluginAvatar6a0pyJM(p.getAvatarUrl(), p.getName(), 0.0f, $composer3, 0, 4);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
            Modifier modifier$iv112 = RowScope.weight$default($this$MarketRow_u24lambda_u24147, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv11 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv11 = Alignment.Companion.getStart();
            int $changed$iv$iv$iv117 = ((0 >> 3) & 14) | ((0 >> 3) & 112);
            MeasurePolicy measurePolicy$iv112 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv11, horizontalAlignment$iv11, $composer3, $changed$iv$iv$iv117);
            int $changed$iv$iv112 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv112 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv112 = ComposedModifierKt.materializeModifier($composer3, modifier$iv112);
            factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv118 = (($changed$iv$iv112 << 6) & 896) | 6;
            $composer2 = $composer3;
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
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv112, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv112 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv112);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv112, ComposeUiNode.Companion.getSetModifier());
            int i111110 = ($changed$iv$iv$iv118 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope11 = ColumnScopeInstance.INSTANCE;
            int i111111 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -184089031, "C525@27370L11,525@27279L213,527@27505L1854:PluginScreens.kt#hwx2u1");
            TextKt.Text--4IGK_g(p.getName(), SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), MibotType.INSTANCE.getBody-XSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer3, 199728, 3120, 120784);
            Modifier modifier$iv113 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(2), 0.0f, 0.0f, 13, (Object) null);
            Alignment.Vertical verticalAlignment$iv12 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv12 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv113 = RowKt.rowMeasurePolicy(horizontalArrangement$iv12, verticalAlignment$iv12, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv113 = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv113 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv113 = ComposedModifierKt.materializeModifier($composer3, modifier$iv113);
            factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv119 = (($changed$iv$iv113 << 6) & 896) | 6;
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
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv113, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv113 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv113);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv113, ComposeUiNode.Companion.getSetModifier());
            int i111112 = ($changed$iv$iv$iv119 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i111113 = ((390 >> 6) & 112) | 6;
            RowScope $this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24145 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1683202962, "C528@27620L1157,544@28794L29:PluginScreens.kt#hwx2u1");
            Modifier modifier$iv114 = RowScope.weight$default($this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24145, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv12 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv12 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv114 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv12, horizontalAlignment$iv12, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv114 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv114 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv114 = ComposedModifierKt.materializeModifier($composer3, modifier$iv114);
            factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv1110 = (($changed$iv$iv114 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv8 = factory$iv$iv$iv7;
                $composer3.createNode(factory$iv$iv$iv8);
            } else {
                factory$iv$iv$iv8 = factory$iv$iv$iv7;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv114, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv114 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv114);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv114, ComposeUiNode.Companion.getSetModifier());
            int i111114 = ($changed$iv$iv$iv1110 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope12 = ColumnScopeInstance.INSTANCE;
            int i111115 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -202263505, "C530@27817L11,529@27670L291,539@28491L12,540@28595L11,538@28351L408:PluginScreens.kt#hwx2u1");
            str = desc6;
            if (StringsKt.isBlank(str)) {
                str = "（无描述）";
            }
            TextKt.Text--4IGK_g(str, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(34), 0.0f, 2, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getSecondary-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.getSecondaryLine-XSAIIZE(), TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, (TextStyle) null, $composer3, 3120, 3126, 119792);
            $this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135 = CollectionsKt.createListBuilder();
            if (showOriginal) {
                $this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135.add("原文");
            }
            if (fitTag2 != null) {
                String it6 = fitTag2;
                Boolean.valueOf($this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135.add(it6));
            }
            if (mobile2) {
                $this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135.add("移动目录");
            }
            if (inst == null) {
            }
            List tags6 = CollectionsKt.build($this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135);
            String strStarText6 = starText(p.getStars());
            String strOf6 = PluginCategories.INSTANCE.of(p);
            license = p.getLicense();
            if (StringsKt.isBlank(license)) {
                license = "未声明";
            }
            List list6 = tags6;
            $composer3.startReplaceGroup(1378973887);
            ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
            it$iv2 = $composer3.rememberedValue();
            fitTag3 = fitTag2;
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv12 = new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda29
                    public final Object invoke(Object obj) {
                        return PluginScreensKt.MarketRow$lambda$142$lambda$141$lambda$140$lambda$139$lambda$138$lambda$137((String) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv12);
                it$iv2 = value$iv12;
            }
            $composer3.endReplaceGroup();
            TextKt.Text--4IGK_g("★ " + strStarText6 + " · " + strOf6 + " · " + ((Object) license) + CollectionsKt.joinToString$default(list6, str, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) it$iv2, 30, (Object) null), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(3), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getCaption-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, Tnum, $composer3, 3120, 1575984, 55280);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer3, 6);
            if (busy != null) {
                $composer3.startReplaceGroup(-638401034);
                ComposerKt.sourceInformation($composer3, "546@28883L66");
                if (StringsKt.startsWith$default(busy, "转换", false, 2, (Object) null)) {
                    str2 = "转换中";
                } else {
                    str2 = "处理中";
                }
                ActionButton(str2, 2, null, $composer3, 432);
                $composer3.endReplaceGroup();
            } else if (function3 != null) {
                if (inst != null) {
                    conversion = inst.getConversion();
                } else {
                    conversion = null;
                }
                if (conversion != null) {
                    if (inst == null) {
                        $composer3.startReplaceGroup(-638392652);
                        ComposerKt.sourceInformation($composer3, "548@29146L32");
                        ActionButton("安装", 0, function2, $composer3, (($dirty >> 15) & 896) | 54);
                        $composer3.endReplaceGroup();
                    } else if (p.getPushedAt() > inst.getPushedAt() + ((long) 60000)) {
                        $composer3.startReplaceGroup(-638389708);
                        ComposerKt.sourceInformation($composer3, "549@29238L32");
                        ActionButton("更新", 1, function2, $composer3, (($dirty >> 15) & 896) | 54);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(-638387760);
                        ComposerKt.sourceInformation($composer3, "550@29299L28");
                        ActionButton("已安装", 2, null, $composer3, 438);
                        $composer3.endReplaceGroup();
                    }
                } else if (inst == null) {
                    $composer3.startReplaceGroup(-638392652);
                    ComposerKt.sourceInformation($composer3, "548@29146L32");
                    ActionButton("安装", 0, function2, $composer3, (($dirty >> 15) & 896) | 54);
                    $composer3.endReplaceGroup();
                } else if (p.getPushedAt() > inst.getPushedAt() + ((long) 60000)) {
                    $composer3.startReplaceGroup(-638389708);
                    ComposerKt.sourceInformation($composer3, "549@29238L32");
                    ActionButton("更新", 1, function2, $composer3, (($dirty >> 15) & 896) | 54);
                    $composer3.endReplaceGroup();
                } else {
                    $composer3.startReplaceGroup(-638387760);
                    ComposerKt.sourceInformation($composer3, "550@29299L28");
                    ActionButton("已安装", 2, null, $composer3, 438);
                    $composer3.endReplaceGroup();
                }
            } else if (inst == null) {
                $composer3.startReplaceGroup(-638392652);
                ComposerKt.sourceInformation($composer3, "548@29146L32");
                ActionButton("安装", 0, function2, $composer3, (($dirty >> 15) & 896) | 54);
                $composer3.endReplaceGroup();
            } else if (p.getPushedAt() > inst.getPushedAt() + ((long) 60000)) {
                $composer3.startReplaceGroup(-638389708);
                ComposerKt.sourceInformation($composer3, "549@29238L32");
                ActionButton("更新", 1, function2, $composer3, (($dirty >> 15) & 896) | 54);
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(-638387760);
                ComposerKt.sourceInformation($composer3, "550@29299L28");
                ActionButton("已安装", 2, null, $composer3, 438);
                $composer3.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(2072336509);
            ComposerKt.sourceInformation($composer3, "553@29390L22");
            if (busy != null) {
                DownloadLine(busy, dl, $composer3, (($dirty >> 6) & 14) | (($dirty >> 6) & 112));
            }
            $composer3.endReplaceGroup();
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
            if (i4 != 0) {
                fitTag2 = null;
            } else {
                fitTag2 = fitTag;
            }
            if (i6 != 0) {
                mobile2 = false;
            } else {
                mobile2 = mobile;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1461779717, $dirty2, $dirty3, "com.openminis.app.mibot.plugins.MarketRow (PluginScreens.kt:510)");
            }
            String zh7 = rememberZh(p.getDescription(), $composer3, 0);
            if (showOriginal) {
                description = p.getDescription();
            } else {
                description = p.getDescription();
            }
            String desc7 = description;
            $dirty1 = $dirty3;
            Modifier modifier7 = PaddingKt.padding-VpY3zN4(ClickableKt.combinedClickable-hoGz1lA$default(FrostKt.frosted-vM50KUM(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), (Shape) null, (FrostLevel) null, false, 0.0f, (HazeState) null, 0L, $composer3, 3078, 59), false, (String) null, (Role) null, (String) null, function0, (Function0) null, false, (MutableInteractionSource) null, function1, 239, (Object) null), RowPadH, Dp.constructor-impl(10));
            $composer3.startReplaceGroup(-1390047586);
            ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
            invalid$iv = $composer3.changedInstance(p);
            it$iv = $composer3.rememberedValue();
            if (!invalid$iv) {
            }
            Object value$iv13 = new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda28
                public final Object invoke(Object obj) {
                    return PluginScreensKt.MarketRow$lambda$131$lambda$130(p, (SemanticsPropertyReceiver) obj);
                }
            };
            $composer3.updateRememberedValue(value$iv13);
            it$iv = value$iv13;
            $composer3.endReplaceGroup();
            Modifier modifier$iv115 = SemanticsModifierKt.semantics$default(modifier7, false, (Function1) it$iv, 1, (Object) null);
            Alignment.Vertical verticalAlignment$iv13 = Alignment.Companion.getTop();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv13 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv115 = RowKt.rowMeasurePolicy(horizontalArrangement$iv13, verticalAlignment$iv13, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv115 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv115 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv115 = ComposedModifierKt.materializeModifier($composer3, modifier$iv115);
            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            $dirty = $dirty2;
            int $changed$iv$iv$iv1111 = (($changed$iv$iv115 << 6) & 896) | 6;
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
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv115, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv115 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv115);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv115, ComposeUiNode.Companion.getSetModifier());
            int i111116 = ($changed$iv$iv$iv1111 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i111117 = ((384 >> 6) & 112) | 6;
            RowScope $this$MarketRow_u24lambda_u24148 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -1301197164, "C522@27157L33,523@27199L29,524@27237L2185:PluginScreens.kt#hwx2u1");
            m125PluginAvatar6a0pyJM(p.getAvatarUrl(), p.getName(), 0.0f, $composer3, 0, 4);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
            Modifier modifier$iv116 = RowScope.weight$default($this$MarketRow_u24lambda_u24148, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv13 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv13 = Alignment.Companion.getStart();
            int $changed$iv$iv$iv1112 = ((0 >> 3) & 14) | ((0 >> 3) & 112);
            MeasurePolicy measurePolicy$iv116 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv13, horizontalAlignment$iv13, $composer3, $changed$iv$iv$iv1112);
            int $changed$iv$iv116 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv116 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv116 = ComposedModifierKt.materializeModifier($composer3, modifier$iv116);
            factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv1113 = (($changed$iv$iv116 << 6) & 896) | 6;
            $composer2 = $composer3;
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
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv116, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv116, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv116 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv116);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv116, ComposeUiNode.Companion.getSetModifier());
            int i111118 = ($changed$iv$iv$iv1113 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope13 = ColumnScopeInstance.INSTANCE;
            int i111119 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -184089031, "C525@27370L11,525@27279L213,527@27505L1854:PluginScreens.kt#hwx2u1");
            TextKt.Text--4IGK_g(p.getName(), SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), MibotType.INSTANCE.getBody-XSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer3, 199728, 3120, 120784);
            Modifier modifier$iv117 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(2), 0.0f, 0.0f, 13, (Object) null);
            Alignment.Vertical verticalAlignment$iv14 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv14 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv117 = RowKt.rowMeasurePolicy(horizontalArrangement$iv14, verticalAlignment$iv14, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv117 = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv117 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv117 = ComposedModifierKt.materializeModifier($composer3, modifier$iv117);
            factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv1114 = (($changed$iv$iv117 << 6) & 896) | 6;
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
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv117, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv117, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv117 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv117);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv117, ComposeUiNode.Companion.getSetModifier());
            int i1111110 = ($changed$iv$iv$iv1114 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i1111111 = ((390 >> 6) & 112) | 6;
            RowScope $this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24146 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1683202962, "C528@27620L1157,544@28794L29:PluginScreens.kt#hwx2u1");
            Modifier modifier$iv118 = RowScope.weight$default($this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24146, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv14 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv14 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv118 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv14, horizontalAlignment$iv14, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv118 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv118 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv118 = ComposedModifierKt.materializeModifier($composer3, modifier$iv118);
            factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv1115 = (($changed$iv$iv118 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv8 = factory$iv$iv$iv7;
                $composer3.createNode(factory$iv$iv$iv8);
            } else {
                factory$iv$iv$iv8 = factory$iv$iv$iv7;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv118, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv118, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv118 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv118);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv118, ComposeUiNode.Companion.getSetModifier());
            int i1111112 = ($changed$iv$iv$iv1115 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope14 = ColumnScopeInstance.INSTANCE;
            int i1111113 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -202263505, "C530@27817L11,529@27670L291,539@28491L12,540@28595L11,538@28351L408:PluginScreens.kt#hwx2u1");
            str = desc7;
            if (StringsKt.isBlank(str)) {
                str = "（无描述）";
            }
            TextKt.Text--4IGK_g(str, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(34), 0.0f, 2, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getSecondary-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.getSecondaryLine-XSAIIZE(), TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, (TextStyle) null, $composer3, 3120, 3126, 119792);
            $this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135 = CollectionsKt.createListBuilder();
            if (showOriginal) {
                $this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135.add("原文");
            }
            if (fitTag2 != null) {
                String it7 = fitTag2;
                Boolean.valueOf($this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135.add(it7));
            }
            if (mobile2) {
                $this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135.add("移动目录");
            }
            if (inst == null) {
            }
            List tags7 = CollectionsKt.build($this$MarketRow_u24lambda_u24142_u24lambda_u24141_u24lambda_u24140_u24lambda_u24139_u24lambda_u24135);
            String strStarText7 = starText(p.getStars());
            String strOf7 = PluginCategories.INSTANCE.of(p);
            license = p.getLicense();
            if (StringsKt.isBlank(license)) {
                license = "未声明";
            }
            List list7 = tags7;
            $composer3.startReplaceGroup(1378973887);
            ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
            it$iv2 = $composer3.rememberedValue();
            fitTag3 = fitTag2;
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv14 = new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda29
                    public final Object invoke(Object obj) {
                        return PluginScreensKt.MarketRow$lambda$142$lambda$141$lambda$140$lambda$139$lambda$138$lambda$137((String) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv14);
                it$iv2 = value$iv14;
            }
            $composer3.endReplaceGroup();
            TextKt.Text--4IGK_g("★ " + strStarText7 + " · " + strOf7 + " · " + ((Object) license) + CollectionsKt.joinToString$default(list7, str, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) it$iv2, 30, (Object) null), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(3), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getCaption-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, Tnum, $composer3, 3120, 1575984, 55280);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer3, 6);
            if (busy != null) {
                $composer3.startReplaceGroup(-638401034);
                ComposerKt.sourceInformation($composer3, "546@28883L66");
                if (StringsKt.startsWith$default(busy, "转换", false, 2, (Object) null)) {
                    str2 = "转换中";
                } else {
                    str2 = "处理中";
                }
                ActionButton(str2, 2, null, $composer3, 432);
                $composer3.endReplaceGroup();
            } else if (function3 != null) {
                if (inst != null) {
                    conversion = inst.getConversion();
                } else {
                    conversion = null;
                }
                if (conversion != null) {
                    if (inst == null) {
                        $composer3.startReplaceGroup(-638392652);
                        ComposerKt.sourceInformation($composer3, "548@29146L32");
                        ActionButton("安装", 0, function2, $composer3, (($dirty >> 15) & 896) | 54);
                        $composer3.endReplaceGroup();
                    } else if (p.getPushedAt() > inst.getPushedAt() + ((long) 60000)) {
                        $composer3.startReplaceGroup(-638389708);
                        ComposerKt.sourceInformation($composer3, "549@29238L32");
                        ActionButton("更新", 1, function2, $composer3, (($dirty >> 15) & 896) | 54);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(-638387760);
                        ComposerKt.sourceInformation($composer3, "550@29299L28");
                        ActionButton("已安装", 2, null, $composer3, 438);
                        $composer3.endReplaceGroup();
                    }
                } else if (inst == null) {
                    $composer3.startReplaceGroup(-638392652);
                    ComposerKt.sourceInformation($composer3, "548@29146L32");
                    ActionButton("安装", 0, function2, $composer3, (($dirty >> 15) & 896) | 54);
                    $composer3.endReplaceGroup();
                } else if (p.getPushedAt() > inst.getPushedAt() + ((long) 60000)) {
                    $composer3.startReplaceGroup(-638389708);
                    ComposerKt.sourceInformation($composer3, "549@29238L32");
                    ActionButton("更新", 1, function2, $composer3, (($dirty >> 15) & 896) | 54);
                    $composer3.endReplaceGroup();
                } else {
                    $composer3.startReplaceGroup(-638387760);
                    ComposerKt.sourceInformation($composer3, "550@29299L28");
                    ActionButton("已安装", 2, null, $composer3, 438);
                    $composer3.endReplaceGroup();
                }
            } else if (inst == null) {
                $composer3.startReplaceGroup(-638392652);
                ComposerKt.sourceInformation($composer3, "548@29146L32");
                ActionButton("安装", 0, function2, $composer3, (($dirty >> 15) & 896) | 54);
                $composer3.endReplaceGroup();
            } else if (p.getPushedAt() > inst.getPushedAt() + ((long) 60000)) {
                $composer3.startReplaceGroup(-638389708);
                ComposerKt.sourceInformation($composer3, "549@29238L32");
                ActionButton("更新", 1, function2, $composer3, (($dirty >> 15) & 896) | 54);
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(-638387760);
                ComposerKt.sourceInformation($composer3, "550@29299L28");
                ActionButton("已安装", 2, null, $composer3, 438);
                $composer3.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(2072336509);
            ComposerKt.sourceInformation($composer3, "553@29390L22");
            if (busy != null) {
                DownloadLine(busy, dl, $composer3, (($dirty >> 6) & 14) | (($dirty >> 6) & 112));
            }
            $composer3.endReplaceGroup();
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
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final String str7 = fitTag3;
            final boolean z4 = mobile2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda30
                public final Object invoke(Object obj, Object obj2) {
                    return PluginScreensKt.MarketRow$lambda$143(p, inst, busy, dl, showOriginal, function0, function1, function2, function3, str7, z4, $changed, $changed1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarketRow$lambda$131$lambda$130(MarketPlugin $p, SemanticsPropertyReceiver $this$semantics) {
        Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription($this$semantics, "插件 " + $p.getName());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence MarketRow$lambda$142$lambda$141$lambda$140$lambda$139$lambda$138$lambda$137(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return " · " + it;
    }

    private static final void DownloadLine(final String stage, final PluginInstaller.Dl dl, Composer $composer, final int $changed) {
        String label;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Composer $composer2 = $composer.startRestartGroup(1724315556);
        ComposerKt.sourceInformation($composer2, "C(DownloadLine)P(1)569@29997L720:PluginScreens.kt#hwx2u1");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(stage) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(dl) ? 32 : 16;
        }
        if (($dirty & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1724315556, $dirty, -1, "com.openminis.app.mibot.plugins.DownloadLine (PluginScreens.kt:560)");
            }
            boolean downloading = StringsKt.startsWith$default(stage, "下载中", false, 2, (Object) null);
            Float frac = (!downloading || dl == null) ? null : dl.getFraction();
            if (downloading && frac != null) {
                label = "下载中 " + ((int) (frac.floatValue() * 100)) + "%";
            } else if (!downloading || dl == null || dl.getBytes() <= 0) {
                label = downloading ? "下载中" : StringsKt.take(StringsKt.substringBefore$default(stage, (char) 65288, (String) null, 2, (Object) null), 12);
            } else {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("%.1f MB", Arrays.copyOf(new Object[]{Float.valueOf(dl.getBytes() / 1048576.0f)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                label = "下载中 " + str;
            }
            Modifier modifier$iv = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(6), 0.0f, 0.0f, 13, (Object) null);
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv = (390 << 3) & 112;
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
            int i2 = ((390 >> 6) & 112) | 6;
            RowScope $this$DownloadLine_u24lambda_u24145 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 782948898, "C570@30195L10,570@30104L440,576@30553L28,577@30668L11,577@30590L121:PluginScreens.kt#hwx2u1");
            Modifier modifier$iv2 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(RowScope.weight$default($this$DownloadLine_u24lambda_u24145, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(2)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(1))), MibotTokens.INSTANCE.hairline-WaAFU9c($composer2, 6), (Shape) null, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i4 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1500708726, "C:PluginScreens.kt#hwx2u1");
            if (frac != null) {
                $composer2.startReplaceGroup(-48409614);
                ComposerKt.sourceInformation($composer2, "571@30311L8,571@30240L81");
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, frac.floatValue()), 0.0f, 1, (Object) null), MibotTokens.INSTANCE.accent-WaAFU9c($composer2, 6), (Shape) null, 2, (Object) null), $composer2, 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-48405495);
                ComposerKt.sourceInformation($composer2, "573@30479L8,572@30366L168");
                ProgressIndicatorKt.LinearProgressIndicator-rIrjwxo(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, 1, (Object) null), MibotTokens.INSTANCE.accent-WaAFU9c($composer2, 6), Color.Companion.getTransparent-0d7_KjU(), 0, 0.0f, $composer2, 390, 24);
                $composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer2, 6);
            TextKt.Text--4IGK_g(label, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getCaption-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, Tnum, $composer2, 3072, 1575936, 57330);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda8
                public final Object invoke(Object obj, Object obj2) {
                    return PluginScreensKt.DownloadLine$lambda$146(stage, dl, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void PluginDetailScreen(String fullName, Function0<Unit> function0, Composer $composer, int $changed) {
        String strSubstringAfter$default;
        final String str;
        final Function0<Unit> function1;
        final int i;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer3 = $composer.startRestartGroup(-566278974);
        ComposerKt.sourceInformation($composer3, "C(PluginDetailScreen)585@30901L7,586@30925L24,587@30968L57,588@31045L42,589@31109L34,589@31144L16,591@31212L42,592@31273L42,593@31336L42,594@31402L35,595@31462L34,596@31516L34,597@31575L54,599@31660L2898,599@31635L2923,651@34649L14437,651@34564L14522:PluginScreens.kt#hwx2u1");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(fullName) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
            function1 = function0;
            i = $changed;
            str = fullName;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-566278974, $dirty2, -1, "com.openminis.app.mibot.plugins.PluginDetailScreen (PluginScreens.kt:584)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context ctx = (Context) objConsume;
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer3.rememberedValue();
            if (it$iv$iv == Composer.Companion.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                $composer3.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            CoroutineScope scope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(668700272);
            ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default(MarketCache.INSTANCE.getByName().get(fullName), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv = mutableStateMutableStateOf$default;
            }
            MutableState plugin$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(668702721);
            ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv);
                it$iv2 = value$iv;
            }
            MutableState loadErr$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(668704761);
            ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv2 = PluginStore.INSTANCE.flow(ctx);
                $composer3.updateRememberedValue(value$iv2);
                it$iv3 = value$iv2;
            }
            $composer3.endReplaceGroup();
            State installed$delegate = SnapshotStateKt.collectAsState((StateFlow) it$iv3, (CoroutineContext) null, $composer3, 0, 1);
            InstalledPlugin inst = PluginDetailScreen$lambda$154(installed$delegate).get(fullName);
            $composer3.startReplaceGroup(668708065);
            ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv4 = value$iv3;
            }
            MutableState busy$delegate = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(668710017);
            ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv4 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv5 = value$iv4;
            }
            MutableState readme$delegate = (MutableState) it$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(668712033);
            ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
            Object it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv5 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv5);
                it$iv6 = value$iv5;
            }
            MutableState readmeZh$delegate = (MutableState) it$iv6;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(668714138);
            ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
            Object it$iv7 = $composer3.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv6 = SnapshotStateKt.mutableStateOf$default("加载中…", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv6);
                it$iv7 = value$iv6;
            }
            MutableState readmeState$delegate = (MutableState) it$iv7;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(668716057);
            ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
            Object it$iv8 = $composer3.rememberedValue();
            if (it$iv8 == Composer.Companion.getEmpty()) {
                Object value$iv7 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv7);
                it$iv8 = value$iv7;
            }
            MutableState showOriginal$delegate = (MutableState) it$iv8;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(668717785);
            ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
            Object it$iv9 = $composer3.rememberedValue();
            if (it$iv9 == Composer.Companion.getEmpty()) {
                Object value$iv8 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv8);
                it$iv9 = value$iv8;
            }
            MutableState showLog$delegate = (MutableState) it$iv9;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(668719693);
            ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
            Object it$iv10 = $composer3.rememberedValue();
            if (it$iv10 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default2);
                it$iv10 = mutableStateMutableStateOf$default2;
            }
            MutableState extraReasons$delegate = (MutableState) it$iv10;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(668725257);
            ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
            boolean invalid$iv = (($dirty2 & 14) == 4) | $composer3.changedInstance(ctx);
            Object value$iv9 = $composer3.rememberedValue();
            if (invalid$iv || value$iv9 == Composer.Companion.getEmpty()) {
                value$iv9 = new PluginScreensKt$PluginDetailScreen$1$1(fullName, ctx, plugin$delegate, loadErr$delegate, extraReasons$delegate, readme$delegate, readmeState$delegate, readmeZh$delegate, null);
                $composer3.updateRememberedValue(value$iv9);
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(fullName, (Function2) value$iv9, $composer3, $dirty2 & 14);
            MarketPlugin marketPluginPluginDetailScreen$lambda$148 = PluginDetailScreen$lambda$148(plugin$delegate);
            if (marketPluginPluginDetailScreen$lambda$148 == null || (strSubstringAfter$default = marketPluginPluginDetailScreen$lambda$148.getName()) == null) {
                strSubstringAfter$default = StringsKt.substringAfter$default(fullName, '/', (String) null, 2, (Object) null);
            }
            int i2 = ($dirty2 & 112) | 196608;
            str = fullName;
            function1 = function0;
            i = $changed;
            $composer2 = $composer3;
            MibotUiKt.MibotScaffold-WH-ejsw(strSubstringAfter$default, function0, (Function3) null, false, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1852955199, true, new AnonymousClass2(inst, ctx, plugin$delegate, loadErr$delegate, extraReasons$delegate, scope, showOriginal$delegate, busy$delegate, showLog$delegate, fullName, readme$delegate, readmeZh$delegate, readmeState$delegate), $composer3, 54), $composer3, i2, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda16
                public final Object invoke(Object obj, Object obj2) {
                    return PluginScreensKt.PluginDetailScreen$lambda$177(str, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MarketPlugin PluginDetailScreen$lambda$148(MutableState<MarketPlugin> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (MarketPlugin) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PluginDetailScreen$lambda$151(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    private static final Map<String, InstalledPlugin> PluginDetailScreen$lambda$154(State<? extends Map<String, InstalledPlugin>> state) {
        Object thisObj$iv = state.getValue();
        return (Map) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PluginDetailScreen$lambda$156(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PluginDetailScreen$lambda$157(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PluginDetailScreen$lambda$159(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PluginDetailScreen$lambda$162(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PluginDetailScreen$lambda$165(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PluginDetailScreen$lambda$168(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PluginDetailScreen$lambda$169(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PluginDetailScreen$lambda$171(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PluginDetailScreen$lambda$172(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<String> PluginDetailScreen$lambda$174(MutableState<List<String>> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (List) $this$getValue$iv.getValue();
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.PluginScreensKt$PluginDetailScreen$2, reason: invalid class name */
    /* JADX INFO: compiled from: PluginScreens.kt */
    @Metadata(k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $busy$delegate;
        final /* synthetic */ Context $ctx;
        final /* synthetic */ MutableState<List<String>> $extraReasons$delegate;
        final /* synthetic */ String $fullName;
        final /* synthetic */ InstalledPlugin $inst;
        final /* synthetic */ MutableState<String> $loadErr$delegate;
        final /* synthetic */ MutableState<MarketPlugin> $plugin$delegate;
        final /* synthetic */ MutableState<String> $readme$delegate;
        final /* synthetic */ MutableState<String> $readmeState$delegate;
        final /* synthetic */ MutableState<String> $readmeZh$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ MutableState<Boolean> $showLog$delegate;
        final /* synthetic */ MutableState<Boolean> $showOriginal$delegate;

        AnonymousClass2(InstalledPlugin installedPlugin, Context context, MutableState<MarketPlugin> mutableState, MutableState<String> mutableState2, MutableState<List<String>> mutableState3, CoroutineScope coroutineScope, MutableState<Boolean> mutableState4, MutableState<String> mutableState5, MutableState<Boolean> mutableState6, String str, MutableState<String> mutableState7, MutableState<String> mutableState8, MutableState<String> mutableState9) {
            this.$inst = installedPlugin;
            this.$ctx = context;
            this.$plugin$delegate = mutableState;
            this.$loadErr$delegate = mutableState2;
            this.$extraReasons$delegate = mutableState3;
            this.$scope = coroutineScope;
            this.$showOriginal$delegate = mutableState4;
            this.$busy$delegate = mutableState5;
            this.$showLog$delegate = mutableState6;
            this.$fullName = str;
            this.$readme$delegate = mutableState7;
            this.$readmeZh$delegate = mutableState8;
            this.$readmeState$delegate = mutableState9;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:105:0x034a  */
        /* JADX WARN: Code duplicated, block: B:109:0x0350  */
        public final void invoke(ColumnScope columnScope, Composer composer, int i) {
            boolean z;
            final MarketPlugin marketPlugin;
            boolean z2;
            String str;
            String str2;
            boolean z3;
            String str3;
            Intrinsics.checkNotNullParameter(columnScope, "$this$MibotScaffold");
            ComposerKt.sourceInformation(composer, "C657@34808L25,658@34881L16,664@35203L4516,664@35161L4558,768@42360L187,835@46838L34,836@46954L1097,836@46881L1170,850@48181L32,850@48061L153,851@48265L479,851@48223L521,860@48754L24,861@48797L283,861@48787L293:PluginScreens.kt#hwx2u1");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1852955199, i, -1, "com.openminis.app.mibot.plugins.PluginDetailScreen.<anonymous> (PluginScreens.kt:652)");
            }
            MarketPlugin marketPluginPluginDetailScreen$lambda$148 = PluginScreensKt.PluginDetailScreen$lambda$148(this.$plugin$delegate);
            composer.startReplaceGroup(1237223006);
            ComposerKt.sourceInformation(composer, "654@34711L32");
            if (marketPluginPluginDetailScreen$lambda$148 == null) {
                String strPluginDetailScreen$lambda$151 = PluginScreensKt.PluginDetailScreen$lambda$151(this.$loadErr$delegate);
                if (strPluginDetailScreen$lambda$151 == null) {
                    strPluginDetailScreen$lambda$151 = "加载中…";
                }
                MibotUiKt.MibotFootnote(strPluginDetailScreen$lambda$151, composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return;
            }
            composer.endReplaceGroup();
            String strRememberZh = PluginScreensKt.rememberZh(marketPluginPluginDetailScreen$lambda$148.getDescription(), composer, 0);
            State stateCollectAsState = SnapshotStateKt.collectAsState(PluginManifests.INSTANCE.getFacts(), (CoroutineContext) null, composer, 0, 1);
            PluginCompat.Verdict verdict = PluginCompat.INSTANCE.verdict(marketPluginPluginDetailScreen$lambda$148, this.$inst, invoke$lambda$0(stateCollectAsState).get(marketPluginPluginDetailScreen$lambda$148.getFullName()));
            boolean z4 = verdict.getKind() == PluginCompat.Fit.PHONE && PluginScreensKt.PluginDetailScreen$lambda$174(this.$extraReasons$delegate).isEmpty();
            final List listEmptyList = z4 ? CollectionsKt.emptyList() : CollectionsKt.distinct(CollectionsKt.plus(verdict.getReasons(), PluginScreensKt.PluginDetailScreen$lambda$174(this.$extraReasons$delegate)));
            MibotUiKt.MibotCard((Modifier) null, (Function0) null, PaddingKt.PaddingValues-0680j_4(Dp.constructor-impl(16)), ComposableLambdaKt.rememberComposableLambda(-1093648706, true, new AnonymousClass1(strRememberZh, marketPluginPluginDetailScreen$lambda$148, z4, this.$inst, verdict, this.$scope, this.$ctx, this.$showOriginal$delegate, this.$extraReasons$delegate, this.$busy$delegate, stateCollectAsState, this.$showLog$delegate), composer, 54), composer, 3456, 3);
            composer.startReplaceGroup(1237385113);
            ComposerKt.sourceInformation(composer, "733@39797L356,740@40239L187,740@40166L260");
            if (!listEmptyList.isEmpty()) {
                InstalledPlugin installedPlugin = this.$inst;
                if ((installedPlugin != null ? installedPlugin.getConversion() : null) == null) {
                    if (verdict.getKind() == PluginCompat.Fit.UNSUPPORTED) {
                        str3 = "不支持的原因";
                    } else if (verdict.getKind() == PluginCompat.Fit.PENDING) {
                        str3 = "待支持";
                    } else if (verdict.getKind() == PluginCompat.Fit.PARTIAL) {
                        str3 = "部分可用";
                    } else {
                        str3 = (verdict.getKind() == PluginCompat.Fit.UNVERIFIED && PluginScreensKt.PluginDetailScreen$lambda$174(this.$extraReasons$delegate).isEmpty()) ? "为什么未核实" : "为什么不算手机能用";
                    }
                    MibotUiKt.MibotSectionHeader(str3, (String) null, (Function0) null, composer, 0, 6);
                    MibotUiKt.MibotCard((Modifier) null, (Function0) null, PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(16), Dp.constructor-impl(10)), ComposableLambdaKt.rememberComposableLambda(-1984915952, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt.PluginDetailScreen.2.2
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope $this$MibotCard, Composer $composer, int $changed) {
                            Composer composer2 = $composer;
                            Intrinsics.checkNotNullParameter($this$MibotCard, "$this$MibotCard");
                            ComposerKt.sourceInformation(composer2, "C*741@40381L11,741@40275L135:PluginScreens.kt#hwx2u1");
                            if (($changed & 17) == 16 && $composer.getSkipping()) {
                                $composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1984915952, $changed, -1, "com.openminis.app.mibot.plugins.PluginDetailScreen.<anonymous>.<anonymous> (PluginScreens.kt:741)");
                            }
                            Iterable $this$forEach$iv = listEmptyList;
                            for (Object element$iv : $this$forEach$iv) {
                                String it = (String) element$iv;
                                TextKt.Text--4IGK_g("· " + it, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getSecondary-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.getSecondaryLine-XSAIIZE(), 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3072, 6, 130034);
                                composer2 = $composer;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54), composer, 3456, 3);
                }
            }
            composer.endReplaceGroup();
            InstalledPlugin installedPlugin2 = this.$inst;
            Conversion conversion = installedPlugin2 != null ? installedPlugin2.getConversion() : null;
            composer.startReplaceGroup(1237409792);
            ComposerKt.sourceInformation(composer, "*746@40487L30,747@40572L1652,747@40530L1694,765@42237L83");
            if (conversion != null) {
                MutableState<Boolean> mutableState = this.$showLog$delegate;
                MibotUiKt.MibotSectionHeader("转换结果（实验）", (String) null, (Function0) null, composer, 6, 6);
                MibotUiKt.MibotCard((Modifier) null, (Function0) null, PaddingKt.PaddingValues-0680j_4(Dp.constructor-impl(16)), ComposableLambdaKt.rememberComposableLambda(270699499, true, new PluginScreensKt$PluginDetailScreen$2$3$1(conversion, mutableState), composer, 54), composer, 3456, 3);
                MibotUiKt.MibotFootnote("转换为实验功能：兼容层把桌面窗口改为插件面板、把桌面自动化请求排入虚拟屏/无障碍桥队列（执行端尚未接入），并把系统路径重定向到沙箱。", composer, 6);
                Unit unit = Unit.INSTANCE;
            }
            composer.endReplaceGroup();
            InstalledPlugin installedPlugin3 = this.$inst;
            Long lValueOf = installedPlugin3 != null ? Long.valueOf(installedPlugin3.getInstalledAt()) : null;
            InstalledPlugin installedPlugin4 = this.$inst;
            PluginStatus status = installedPlugin4 != null ? installedPlugin4.getStatus() : null;
            composer.startReplaceGroup(1237468785);
            ComposerKt.sourceInformation(composer, "CC(remember):PluginScreens.kt#9igjgp");
            boolean zChanged = composer.changed(status) | composer.changed(lValueOf);
            InstalledPlugin installedPlugin5 = this.$inst;
            String str4 = this.$fullName;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                PluginAdapters.Report reportPreview = (installedPlugin5 == null || !PluginAdapters.INSTANCE.hasAdapter(str4)) ? PluginAdapters.INSTANCE.preview(str4) : PluginAdapters.INSTANCE.audit(installedPlugin5);
                composer.updateRememberedValue(reportPreview);
                objRememberedValue = reportPreview;
            }
            final PluginAdapters.Report report = (PluginAdapters.Report) objRememberedValue;
            composer.endReplaceGroup();
            composer.startReplaceGroup(1237476060);
            ComposerKt.sourceInformation(composer, "772@42597L39,773@42722L960,773@42649L1033,786@43695L41");
            if (report != null) {
                MibotUiKt.MibotSectionHeader("Omega 原生适配 · 源码审核", (String) null, (Function0) null, composer, 6, 6);
                MibotUiKt.MibotCard((Modifier) null, (Function0) null, PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(16), Dp.constructor-impl(12)), ComposableLambdaKt.rememberComposableLambda(-1735637551, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt.PluginDetailScreen.2.4
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Code duplicated, block: B:44:0x0201  */
                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                    public final void invoke(ColumnScope $this$MibotCard, Composer $composer, int $changed) {
                        Function0 factory$iv$iv$iv;
                        ChipKind chipKind;
                        Function0 factory$iv$iv$iv2;
                        Intrinsics.checkNotNullParameter($this$MibotCard, "$this$MibotCard");
                        ComposerKt.sourceInformation($composer, "C774@42857L11,774@42740L139,*776@42954L696:PluginScreens.kt#hwx2u1");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1735637551, $changed, -1, "com.openminis.app.mibot.plugins.PluginDetailScreen.<anonymous>.<anonymous> (PluginScreens.kt:774)");
                            }
                            TextKt.Text--4IGK_g(report.getNote(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), MibotType.INSTANCE.getSecondary-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.getSecondaryLine-XSAIIZE(), 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3072, 6, 130034);
                            Iterable $this$forEach$iv = report.getFindings();
                            int $i$f$forEach = 0;
                            Iterator it = $this$forEach$iv.iterator();
                            while (it.hasNext()) {
                                Object element$iv = it.next();
                                PluginAdapters.Finding f = (PluginAdapters.Finding) element$iv;
                                Modifier modifier$iv = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null);
                                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                                int $changed$iv$iv = (390 << 3) & 112;
                                Iterable $this$forEach$iv2 = $this$forEach$iv;
                                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                                int $i$f$forEach2 = $i$f$forEach;
                                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                                Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                                Iterator it2 = it;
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
                                int i2 = ($changed$iv$iv$iv >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                int i3 = ((390 >> 6) & 112) | 6;
                                RowScope $this$invoke_u24lambda_u242_u24lambda_u241 = RowScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart($composer, -1856092883, "C777@43049L136,778@43210L28,779@43263L365:PluginScreens.kt#hwx2u1");
                                String verdict2 = f.getVerdict();
                                String verdict3 = f.getVerdict();
                                switch (verdict3.hashCode()) {
                                    case 816715:
                                        if (!verdict3.equals("拒绝")) {
                                            chipKind = ChipKind.NEUTRAL;
                                        } else {
                                            chipKind = ChipKind.ERR;
                                        }
                                        break;
                                    case 20377929:
                                        if (!verdict3.equals("不运行")) {
                                            chipKind = ChipKind.NEUTRAL;
                                        } else {
                                            chipKind = ChipKind.WARN;
                                        }
                                        break;
                                    case 23810123:
                                        if (!verdict3.equals("已启用")) {
                                            chipKind = ChipKind.NEUTRAL;
                                        } else {
                                            chipKind = ChipKind.OK;
                                        }
                                        break;
                                    default:
                                        chipKind = ChipKind.NEUTRAL;
                                        break;
                                }
                                MibotUiKt.StatusChip(verdict2, chipKind, $composer, 0);
                                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer, 6);
                                Modifier modifier$iv2 = RowScope.weight$default($this$invoke_u24lambda_u242_u24lambda_u241, Modifier.Companion, 1.0f, false, 2, (Object) null);
                                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                                int $changed$iv = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, $changed$iv);
                                int $changed$iv$iv2 = (0 << 3) & 112;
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
                                int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                                int i5 = ((0 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer, 1293508984, "C780@43417L11,780@43321L118,781@43573L11,781@43468L134:PluginScreens.kt#hwx2u1");
                                TextKt.Text--4IGK_g(f.getPart(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), MibotType.INSTANCE.getSecondary-XSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 199680, 0, 131026);
                                TextKt.Text--4IGK_g(f.getReason(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getCaption-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.getSecondaryLine-XSAIIZE(), 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3072, 6, 130034);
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
                                $this$forEach$iv = $this$forEach$iv2;
                                $i$f$forEach = $i$f$forEach2;
                                it = it2;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }
                }, composer, 54), composer, 3456, 3);
                MibotUiKt.MibotFootnote(PluginAdapters.ATTRIBUTION, composer, 6);
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(1237513449);
            ComposerKt.sourceInformation(composer, "790@43899L26");
            composer.startReplaceGroup(1237513521);
            ComposerKt.sourceInformation(composer, "789@43819L63");
            ManifestFacts manifestFacts = invoke$lambda$0(stateCollectAsState).get(marketPluginPluginDetailScreen$lambda$148.getFullName());
            if (manifestFacts != null && manifestFacts.getDshHost()) {
                z = true;
            } else {
                if (this.$inst != null) {
                    long installedAt = this.$inst.getInstalledAt();
                    composer.startReplaceGroup(1237515349);
                    ComposerKt.sourceInformation(composer, "CC(remember):PluginScreens.kt#9igjgp");
                    boolean zChanged2 = composer.changed(installedAt);
                    InstalledPlugin installedPlugin6 = this.$inst;
                    Object objRememberedValue2 = composer.rememberedValue();
                    if (zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                        Boolean boolValueOf = Boolean.valueOf(DshHostManager.INSTANCE.isDshPlugin(installedPlugin6));
                        composer.updateRememberedValue(boolValueOf);
                        objRememberedValue2 = boolValueOf;
                    }
                    boolean zBooleanValue = ((Boolean) objRememberedValue2).booleanValue();
                    composer.endReplaceGroup();
                    if (zBooleanValue) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                } else {
                    z3 = false;
                }
                if (z3) {
                    z = true;
                } else {
                    z = false;
                }
            }
            composer.endReplaceGroup();
            if (z) {
                marketPlugin = marketPluginPluginDetailScreen$lambda$148;
                z2 = false;
                PluginScreensKt.DshHostSection(marketPlugin, this.$inst, verdict, composer, 0);
            } else {
                marketPlugin = marketPluginPluginDetailScreen$lambda$148;
                z2 = false;
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(1237522201);
            ComposerKt.sourceInformation(composer, "795@44039L26,796@44088L2501,796@44078L2511,831@46602L216");
            if (this.$inst != null) {
                boolean z5 = this.$inst.getStatus() == PluginStatus.RUNNING ? true : z2;
                MibotUiKt.MibotSectionHeader("插件设置", (String) null, (Function0) null, composer, 6, 6);
                boolean z6 = z2;
                MibotUiKt.MibotCard((Modifier) null, (Function0) null, (PaddingValues) null, ComposableLambdaKt.rememberComposableLambda(-1237080749, true, new AnonymousClass6(this.$inst, z5, this.$fullName, this.$ctx, this.$scope), composer, 54), composer, 3072, 7);
                if (PluginStore.INSTANCE.sandboxDir(this.$ctx, this.$inst.getId()) != null) {
                    str2 = "，沙箱内 /root/.mibot/plugins/" + this.$inst.getId();
                } else {
                    str2 = "（沙箱未初始化，尚未同步）";
                }
                MibotUiKt.MibotFootnote("安装位置：应用插件目录" + str2 + " · " + (this.$inst.getSizeBytes() / ((long) 1024)) + " KB · " + StringsKt.take(this.$inst.getRef(), 10), composer, z6 ? 1 : 0);
            }
            composer.endReplaceGroup();
            MibotUiKt.MibotSectionHeader("申请的权限（据说明推测）", (String) null, (Function0) null, composer, 6, 6);
            PaddingValues paddingValues = PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(16), Dp.constructor-impl(10));
            final MutableState<String> mutableState2 = this.$readme$delegate;
            MibotUiKt.MibotCard((Modifier) null, (Function0) null, paddingValues, ComposableLambdaKt.rememberComposableLambda(941925685, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt.PluginDetailScreen.2.7
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope $this$MibotCard, Composer $composer, int $changed) {
                    boolean z7;
                    boolean z8;
                    int i2;
                    boolean z9;
                    boolean z10;
                    Intrinsics.checkNotNullParameter($this$MibotCard, "$this$MibotCard");
                    ComposerKt.sourceInformation($composer, "C*847@48010L11,847@47904L135:PluginScreens.kt#hwx2u1");
                    if (($changed & 17) != 16 || !$composer.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(941925685, $changed, -1, "com.openminis.app.mibot.plugins.PluginDetailScreen.<anonymous>.<anonymous> (PluginScreens.kt:837)");
                        }
                        String strPluginDetailScreen$lambda$159 = PluginScreensKt.PluginDetailScreen$lambda$159(mutableState2);
                        if (strPluginDetailScreen$lambda$159 == null) {
                            strPluginDetailScreen$lambda$159 = "";
                        }
                        String hay = (strPluginDetailScreen$lambda$159 + " " + marketPlugin.getDescription()).toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(hay, "toLowerCase(...)");
                        List $this$invoke_u24lambda_u246 = CollectionsKt.createListBuilder();
                        int i3 = 0;
                        boolean z11 = false;
                        Iterable $this$any$iv = CollectionsKt.listOf(new String[]{"http", "api", "search", "联网", "fetch", "model", "模型"});
                        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                            Iterator it = $this$any$iv.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    Object element$iv = it.next();
                                    String it2 = (String) element$iv;
                                    if (StringsKt.contains$default(hay, it2, false, 2, (Object) null)) {
                                        z7 = true;
                                        break;
                                    }
                                } else {
                                    z7 = false;
                                    break;
                                }
                            }
                        } else {
                            z7 = false;
                        }
                        if (z7) {
                            $this$invoke_u24lambda_u246.add("网络：访问外部服务 / 模型接口");
                        }
                        Iterable $this$any$iv2 = CollectionsKt.listOf(new String[]{"file", "文件", "fs.", "目录", "workspace"});
                        if (!($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
                            Iterator it3 = $this$any$iv2.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    Object element$iv2 = it3.next();
                                    String it4 = (String) element$iv2;
                                    if (StringsKt.contains$default(hay, it4, false, 2, (Object) null)) {
                                        z8 = true;
                                        break;
                                    }
                                } else {
                                    z8 = false;
                                    break;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        if (z8) {
                            $this$invoke_u24lambda_u246.add("文件：读写插件或工作区文件");
                        }
                        Iterable $this$any$iv3 = CollectionsKt.listOf(new String[]{"notify", "通知", "@ 你", "提醒"});
                        if (($this$any$iv3 instanceof Collection) && ((Collection) $this$any$iv3).isEmpty()) {
                            i2 = 0;
                        } else {
                            Iterator it5 = $this$any$iv3.iterator();
                            while (true) {
                                if (!it5.hasNext()) {
                                    i2 = 0;
                                    break;
                                }
                                Object element$iv3 = it5.next();
                                String it6 = (String) element$iv3;
                                int i4 = i3;
                                Iterable $this$any$iv4 = $this$any$iv3;
                                if (StringsKt.contains$default(hay, it6, false, 2, (Object) null)) {
                                    i2 = 1;
                                    break;
                                } else {
                                    i3 = i4;
                                    $this$any$iv3 = $this$any$iv4;
                                }
                            }
                        }
                        if (i2 != 0) {
                            $this$invoke_u24lambda_u246.add("通知");
                        }
                        Iterable $this$any$iv5 = CollectionsKt.listOf(new String[]{"overlay", "悬浮", "widget", "右下角"});
                        if (!($this$any$iv5 instanceof Collection) || !((Collection) $this$any$iv5).isEmpty()) {
                            Iterator it7 = $this$any$iv5.iterator();
                            while (true) {
                                if (it7.hasNext()) {
                                    Object element$iv4 = it7.next();
                                    String it8 = (String) element$iv4;
                                    if (StringsKt.contains$default(hay, it8, false, 2, (Object) null)) {
                                        z9 = true;
                                        break;
                                    }
                                } else {
                                    z9 = false;
                                    break;
                                }
                            }
                        } else {
                            z9 = false;
                        }
                        if (z9) {
                            $this$invoke_u24lambda_u246.add("悬浮窗");
                        }
                        Iterable $this$any$iv6 = CollectionsKt.listOf(new String[]{"automation", "自动操作", "robot", "click", "抖音", "刷", "screen"});
                        if (!($this$any$iv6 instanceof Collection) || !((Collection) $this$any$iv6).isEmpty()) {
                            Iterator it9 = $this$any$iv6.iterator();
                            while (true) {
                                if (it9.hasNext()) {
                                    Object element$iv5 = it9.next();
                                    String it10 = (String) element$iv5;
                                    if (StringsKt.contains$default(hay, it10, false, 2, (Object) null)) {
                                        z10 = true;
                                        break;
                                    }
                                } else {
                                    z10 = false;
                                    break;
                                }
                            }
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            $this$invoke_u24lambda_u246.add("无障碍 / 虚拟屏操控");
                        }
                        Iterable $this$any$iv7 = CollectionsKt.listOf(new String[]{"key", "token", "账号", "login", "登录", "余额", "balance"});
                        if (!($this$any$iv7 instanceof Collection) || !((Collection) $this$any$iv7).isEmpty()) {
                            for (Object element$iv6 : $this$any$iv7) {
                                String it11 = (String) element$iv6;
                                if (StringsKt.contains$default(hay, it11, false, 2, (Object) null)) {
                                    z11 = true;
                                    break;
                                }
                            }
                        }
                        if (z11) {
                            $this$invoke_u24lambda_u246.add("账号读取：API Key / 登录状态");
                        }
                        List perms = CollectionsKt.build($this$invoke_u24lambda_u246);
                        $composer.startReplaceGroup(-349976272);
                        ComposerKt.sourceInformation($composer, "846@47846L11,846@47773L102");
                        if (perms.isEmpty()) {
                            TextKt.Text--4IGK_g("未发现明显的权限需求", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getSecondary-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3078, 0, 131058);
                        }
                        $composer.endReplaceGroup();
                        List $this$forEach$iv = perms;
                        for (Object element$iv7 : $this$forEach$iv) {
                            String it12 = (String) element$iv7;
                            TextKt.Text--4IGK_g("· " + it12, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getSecondary-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.getSecondaryLine-XSAIIZE(), 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3072, 6, 130034);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer.skipToGroupEnd();
                }
            }, composer, 54), composer, 3456, 3);
            if (PluginScreensKt.PluginDetailScreen$lambda$162(this.$readmeZh$delegate) != null) {
                str = PluginScreensKt.PluginDetailScreen$lambda$168(this.$showOriginal$delegate) ? "看中文" : "看原文";
            } else {
                str = null;
            }
            composer.startReplaceGroup(1237654902);
            ComposerKt.sourceInformation(composer, "CC(remember):PluginScreens.kt#9igjgp");
            final MutableState<Boolean> mutableState3 = this.$showOriginal$delegate;
            Object objRememberedValue3 = composer.rememberedValue();
            if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginDetailScreen$2$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return PluginScreensKt.AnonymousClass2.invoke$lambda$5$lambda$4(mutableState3);
                    }
                };
                composer.updateRememberedValue(function0);
                objRememberedValue3 = function0;
            }
            composer.endReplaceGroup();
            MibotUiKt.MibotSectionHeader("说明", str, (Function0) objRememberedValue3, composer, 390, 0);
            PaddingValues paddingValues2 = PaddingKt.PaddingValues-0680j_4(Dp.constructor-impl(16));
            final MutableState<String> mutableState4 = this.$readmeState$delegate;
            final MutableState<Boolean> mutableState5 = this.$showOriginal$delegate;
            final MutableState<String> mutableState6 = this.$readme$delegate;
            final MutableState<String> mutableState7 = this.$readmeZh$delegate;
            MibotUiKt.MibotCard((Modifier) null, (Function0) null, paddingValues2, ComposableLambdaKt.rememberComposableLambda(1191204086, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt.PluginDetailScreen.2.9
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope $this$MibotCard, Composer $composer, int $changed) {
                    String strPluginDetailScreen$lambda$162;
                    Intrinsics.checkNotNullParameter($this$MibotCard, "$this$MibotCard");
                    ComposerKt.sourceInformation($composer, "C855@48594L45,856@48698L11,856@48656L64:PluginScreens.kt#hwx2u1");
                    if (($changed & 17) != 16 || !$composer.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1191204086, $changed, -1, "com.openminis.app.mibot.plugins.PluginDetailScreen.<anonymous>.<anonymous> (PluginScreens.kt:852)");
                        }
                        $composer.startReplaceGroup(-349959356);
                        ComposerKt.sourceInformation($composer, "852@48381L11,852@48309L145");
                        boolean z7 = true;
                        if (PluginScreensKt.PluginDetailScreen$lambda$165(mutableState4).length() > 0) {
                            TextKt.Text--4IGK_g(PluginScreensKt.PluginDetailScreen$lambda$165(mutableState4), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(8), 7, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getSecondary-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3120, 0, 131056);
                        }
                        $composer.endReplaceGroup();
                        if (PluginScreensKt.PluginDetailScreen$lambda$168(mutableState5) || (strPluginDetailScreen$lambda$162 = PluginScreensKt.PluginDetailScreen$lambda$162(mutableState7)) == null) {
                            strPluginDetailScreen$lambda$162 = PluginScreensKt.PluginDetailScreen$lambda$159(mutableState6);
                        }
                        String md = strPluginDetailScreen$lambda$162;
                        String str5 = md;
                        if (str5 != null && !StringsKt.isBlank(str5)) {
                            z7 = false;
                        }
                        if (!z7) {
                            $composer.startReplaceGroup(-349949406);
                            ComposerKt.sourceInformation($composer, "CC(remember):PluginScreens.kt#9igjgp");
                            boolean invalid$iv = $composer.changed(md);
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = PluginScreensKt.cleanReadme(StringsKt.take(md, 14000));
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            String clean = (String) it$iv;
                            $composer.endReplaceGroup();
                            MarkdownTextKt.MarkdownText-cf5BqRc(clean, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), (TextStyle) null, $composer, 0, 10);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer.skipToGroupEnd();
                }
            }, composer, 54), composer, 3456, 3);
            MibotUiKt.MibotSectionHeader("仓库", (String) null, (Function0) null, composer, 6, 6);
            MibotUiKt.MibotCard((Modifier) null, (Function0) null, (PaddingValues) null, ComposableLambdaKt.rememberComposableLambda(1440482487, true, new AnonymousClass10(marketPlugin, this.$ctx), composer, 54), composer, 3072, 7);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Map<String, ManifestFacts> invoke$lambda$0(State<? extends Map<String, ManifestFacts>> state) {
            Object thisObj$iv = state.getValue();
            return (Map) thisObj$iv;
        }

        /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.PluginScreensKt$PluginDetailScreen$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: PluginScreens.kt */
        @Metadata(k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
        static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<String> $busy$delegate;
            final /* synthetic */ Context $ctx;
            final /* synthetic */ MutableState<List<String>> $extraReasons$delegate;
            final /* synthetic */ InstalledPlugin $inst;
            final /* synthetic */ State<Map<String, ManifestFacts>> $manifests$delegate;
            final /* synthetic */ MarketPlugin $p;
            final /* synthetic */ boolean $phone;
            final /* synthetic */ CoroutineScope $scope;
            final /* synthetic */ MutableState<Boolean> $showLog$delegate;
            final /* synthetic */ MutableState<Boolean> $showOriginal$delegate;
            final /* synthetic */ PluginCompat.Verdict $v;
            final /* synthetic */ String $zhDesc;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass1(String str, MarketPlugin marketPlugin, boolean z, InstalledPlugin installedPlugin, PluginCompat.Verdict verdict, CoroutineScope coroutineScope, Context context, MutableState<Boolean> mutableState, MutableState<List<String>> mutableState2, MutableState<String> mutableState3, State<? extends Map<String, ManifestFacts>> state, MutableState<Boolean> mutableState4) {
                this.$zhDesc = str;
                this.$p = marketPlugin;
                this.$phone = z;
                this.$inst = installedPlugin;
                this.$v = verdict;
                this.$scope = coroutineScope;
                this.$ctx = context;
                this.$showOriginal$delegate = mutableState;
                this.$extraReasons$delegate = mutableState2;
                this.$busy$delegate = mutableState3;
                this.$manifests$delegate = state;
                this.$showLog$delegate = mutableState4;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                return Unit.INSTANCE;
            }

            /* JADX WARN: Code duplicated, block: B:193:0x0b01  */
            /* JADX WARN: Code duplicated, block: B:218:0x0bbc  */
            public final void invoke(ColumnScope $this$MibotCard, Composer $composer, int $changed) {
                Function0 factory$iv$iv$iv;
                Function0 factory$iv$iv$iv2;
                Function0 factory$iv$iv$iv3;
                Conversion conversion;
                Function0 factory$iv$iv$iv4;
                PluginScreensKt$PluginDetailScreen$2$1$3$action$1$1 value$iv;
                String str;
                Conversion conversion2;
                Intrinsics.checkNotNullParameter($this$MibotCard, "$this$MibotCard");
                ComposerKt.sourceInformation($composer, "C665@35217L517,673@35747L30,675@35956L11,674@35790L188,676@35991L30,677@36064L21,677@36034L1206,693@37253L30,694@37296L1209,712@38701L30,716@38999L677,713@38748L947:PluginScreens.kt#hwx2u1");
                if (($changed & 17) == 16 && $composer.getSkipping()) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1093648706, $changed, -1, "com.openminis.app.mibot.plugins.PluginDetailScreen.<anonymous>.<anonymous> (PluginScreens.kt:665)");
                }
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                MarketPlugin marketPlugin = this.$p;
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv = Modifier.Companion;
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv = (384 << 3) & 112;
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
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i2 = ((384 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u241 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -1940796962, "C666@35287L40,667@35344L29,668@35390L330:PluginScreens.kt#hwx2u1");
                PluginScreensKt.m125PluginAvatar6a0pyJM(marketPlugin.getAvatarUrl(), marketPlugin.getName(), Dp.constructor-impl(56), $composer, 384, 0);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer, 6);
                Modifier modifier$iv$iv = RowScope.weight$default($this$invoke_u24lambda_u241, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv2 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
                Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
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
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i4 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1863650838, "C669@35532L11,669@35440L114,670@35673L11,670@35575L127:PluginScreens.kt#hwx2u1");
                TextKt.Text--4IGK_g(marketPlugin.getName(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), MibotType.INSTANCE.getTitle-XSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 199680, 0, 131026);
                TextKt.Text--4IGK_g(marketPlugin.getOwner() + " · ★ " + PluginScreensKt.starText(marketPlugin.getStars()), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getSecondary-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3072, 0, 131058);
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
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer, 6);
                TextKt.Text--4IGK_g((PluginScreensKt.PluginDetailScreen$lambda$168(this.$showOriginal$delegate) || this.$zhDesc == null) ? this.$p.getDescription() : this.$zhDesc, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), MibotType.INSTANCE.getBody-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.getBodyLine-XSAIIZE(), 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3072, 6, 130034);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer, 6);
                Modifier modifier$iv$iv2 = ScrollKt.horizontalScroll$default(Modifier.Companion, ScrollKt.rememberScrollState(0, $composer, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
                MarketPlugin marketPlugin2 = this.$p;
                InstalledPlugin installedPlugin = this.$inst;
                boolean z = this.$phone;
                PluginCompat.Verdict verdict = this.$v;
                MutableState<List<String>> mutableState = this.$extraReasons$delegate;
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv3 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv2);
                Function0 factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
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
                int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope = RowScopeInstance.INSTANCE;
                int i6 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1939913245, "C678@36158L48,679@36223L52,680@36292L64:PluginScreens.kt#hwx2u1");
                MibotUiKt.StatusChip("许可证 " + marketPlugin2.getLicense(), ChipKind.NEUTRAL, $composer, 48);
                MibotUiKt.StatusChip(PluginCategories.INSTANCE.of(marketPlugin2), ChipKind.NEUTRAL, $composer, 48);
                MibotUiKt.StatusChip(marketPlugin2.getOneClick() ? "可一键装" : "仓库项目", ChipKind.NEUTRAL, $composer, 48);
                if (((installedPlugin == null || (conversion2 = installedPlugin.getConversion()) == null) ? null : conversion2.getState()) == ConvState.OK) {
                    $composer.startReplaceGroup(-1448043079);
                    ComposerKt.sourceInformation($composer, "682@36443L37");
                    MibotUiKt.StatusChip("已转换 · 手机能用", ChipKind.OK, $composer, 54);
                    $composer.endReplaceGroup();
                } else {
                    if (((installedPlugin == null || (conversion = installedPlugin.getConversion()) == null) ? null : conversion.getState()) == ConvState.PARTIAL) {
                        $composer.startReplaceGroup(-1448039685);
                        ComposerKt.sourceInformation($composer, "683@36549L39");
                        MibotUiKt.StatusChip("已转换 · 部分可用", ChipKind.WARN, $composer, 54);
                        $composer.endReplaceGroup();
                    } else if (z) {
                        $composer.startReplaceGroup(-1448037485);
                        ComposerKt.sourceInformation($composer, "684@36618L31");
                        MibotUiKt.StatusChip("手机能用", ChipKind.OK, $composer, 54);
                        $composer.endReplaceGroup();
                    } else if (verdict.getKind() == PluginCompat.Fit.PARTIAL) {
                        $composer.startReplaceGroup(-1448034603);
                        ComposerKt.sourceInformation($composer, "685@36708L33");
                        MibotUiKt.StatusChip("部分可用", ChipKind.WARN, $composer, 54);
                        $composer.endReplaceGroup();
                    } else if (verdict.getKind() == PluginCompat.Fit.UNVERIFIED && PluginScreensKt.PluginDetailScreen$lambda$174(mutableState).isEmpty()) {
                        $composer.startReplaceGroup(-1448030729);
                        ComposerKt.sourceInformation($composer, "686@36829L35");
                        MibotUiKt.StatusChip("未核实", ChipKind.NEUTRAL, $composer, 54);
                        $composer.endReplaceGroup();
                    } else if (verdict.getKind() == PluginCompat.Fit.UNSUPPORTED) {
                        $composer.startReplaceGroup(-1448027597);
                        ComposerKt.sourceInformation($composer, "687@36927L31");
                        MibotUiKt.StatusChip("不支持", ChipKind.ERR, $composer, 54);
                        $composer.endReplaceGroup();
                    } else if (verdict.getKind() == PluginCompat.Fit.PENDING) {
                        $composer.startReplaceGroup(-1448024716);
                        ComposerKt.sourceInformation($composer, "688@37017L32");
                        MibotUiKt.StatusChip("待支持", ChipKind.WARN, $composer, 54);
                        $composer.endReplaceGroup();
                    } else {
                        $composer.startReplaceGroup(-1448022764);
                        ComposerKt.sourceInformation($composer, "689@37078L32");
                        MibotUiKt.StatusChip("需电脑", ChipKind.WARN, $composer, 54);
                        $composer.endReplaceGroup();
                    }
                }
                $composer.startReplaceGroup(-1448020571);
                ComposerKt.sourceInformation($composer, "691@37188L38");
                if (DshMobileCatalog.INSTANCE.contains(marketPlugin2.getFullName())) {
                    MibotUiKt.StatusChip("移动目录收录", ChipKind.NEUTRAL, $composer, 54);
                }
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer, 6);
                Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                final Context context = this.$ctx;
                final MarketPlugin marketPlugin3 = this.$p;
                InstalledPlugin installedPlugin2 = this.$inst;
                final CoroutineScope coroutineScope = this.$scope;
                final MutableState<String> mutableState2 = this.$busy$delegate;
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv2 = Modifier.Companion;
                Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv4 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                Function0 factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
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
                int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int $changed2 = ((48 >> 6) & 112) | 6;
                final RowScope $this$invoke_u24lambda_u2415 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -1938708337, "C695@37406L249,706@38327L163,706@38251L240:PluginScreens.kt#hwx2u1");
                $composer.startReplaceGroup(-1448012051);
                ComposerKt.sourceInformation($composer, "CC(remember):PluginScreens.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(context) | $composer.changedInstance(marketPlugin3);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    value$iv = new PluginScreensKt$PluginDetailScreen$2$1$3$action$1$1(context, marketPlugin3, mutableState2, null);
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                final Function1 action = (Function1) value$iv;
                $composer.endReplaceGroup();
                if (PluginScreensKt.PluginDetailScreen$lambda$156(mutableState2) != null) {
                    $composer.startReplaceGroup(-1938399144);
                    ComposerKt.sourceInformation($composer, "701@37749L2,701@37715L86");
                    String strPluginDetailScreen$lambda$156 = PluginScreensKt.PluginDetailScreen$lambda$156(mutableState2);
                    if (strPluginDetailScreen$lambda$156 == null) {
                        strPluginDetailScreen$lambda$156 = "";
                    }
                    Modifier modifierWeight$default = RowScope.weight$default($this$invoke_u24lambda_u2415, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    $composer.startReplaceGroup(-1448001322);
                    ComposerKt.sourceInformation($composer, "CC(remember):PluginScreens.kt#9igjgp");
                    Object it$iv2 = $composer.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv2 = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginDetailScreen$2$1$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer.endReplaceGroup();
                    MibotUiKt.MibotButton(strPluginDetailScreen$lambda$156, (Function0) it$iv2, modifierWeight$default, false, false, false, $composer, 3120, 48);
                    $composer.endReplaceGroup();
                } else if (installedPlugin2 == null) {
                    $composer.startReplaceGroup(-1938276570);
                    ComposerKt.sourceInformation($composer, "702@37898L43,702@37838L104");
                    Modifier modifierWeight$default2 = RowScope.weight$default($this$invoke_u24lambda_u2415, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    $composer.startReplaceGroup(-1447996513);
                    ComposerKt.sourceInformation($composer, "CC(remember):PluginScreens.kt#9igjgp");
                    boolean invalid$iv2 = $composer.changedInstance(coroutineScope) | $composer.changedInstance(action);
                    Object it$iv3 = $composer.rememberedValue();
                    if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv3 = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginDetailScreen$2$1$$ExternalSyntheticLambda1
                            public final Object invoke() {
                                return PluginScreensKt.AnonymousClass2.AnonymousClass1.invoke$lambda$15$lambda$7$lambda$6(coroutineScope, mutableState2, action);
                            }
                        };
                        $composer.updateRememberedValue(value$iv3);
                        it$iv3 = value$iv3;
                    }
                    $composer.endReplaceGroup();
                    MibotUiKt.MibotButton("安装", (Function0) it$iv3, modifierWeight$default2, false, false, false, $composer, 6, 56);
                    $composer.endReplaceGroup();
                } else if (marketPlugin3.getPushedAt() > installedPlugin2.getPushedAt() + ((long) 60000)) {
                    $composer.startReplaceGroup(-1938113882);
                    ComposerKt.sourceInformation($composer, "703@38062L43,703@38002L104");
                    Modifier modifierWeight$default3 = RowScope.weight$default($this$invoke_u24lambda_u2415, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    $composer.startReplaceGroup(-1447991265);
                    ComposerKt.sourceInformation($composer, "CC(remember):PluginScreens.kt#9igjgp");
                    boolean invalid$iv3 = $composer.changedInstance(coroutineScope) | $composer.changedInstance(action);
                    Object it$iv4 = $composer.rememberedValue();
                    if (invalid$iv3 || it$iv4 == Composer.Companion.getEmpty()) {
                        Object value$iv4 = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginDetailScreen$2$1$$ExternalSyntheticLambda2
                            public final Object invoke() {
                                return PluginScreensKt.AnonymousClass2.AnonymousClass1.invoke$lambda$15$lambda$9$lambda$8(coroutineScope, mutableState2, action);
                            }
                        };
                        $composer.updateRememberedValue(value$iv4);
                        it$iv4 = value$iv4;
                    }
                    $composer.endReplaceGroup();
                    MibotUiKt.MibotButton("更新", (Function0) it$iv4, modifierWeight$default3, false, false, false, $composer, 6, 56);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-1937982659);
                    ComposerKt.sourceInformation($composer, "704@38164L2,704@38135L81");
                    Modifier modifierWeight$default4 = RowScope.weight$default($this$invoke_u24lambda_u2415, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    $composer.startReplaceGroup(-1447988042);
                    ComposerKt.sourceInformation($composer, "CC(remember):PluginScreens.kt#9igjgp");
                    Object it$iv5 = $composer.rememberedValue();
                    if (it$iv5 == Composer.Companion.getEmpty()) {
                        Object value$iv5 = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginDetailScreen$2$1$$ExternalSyntheticLambda3
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        $composer.updateRememberedValue(value$iv5);
                        it$iv5 = value$iv5;
                    }
                    $composer.endReplaceGroup();
                    MibotUiKt.MibotButton("已安装", (Function0) it$iv5, modifierWeight$default4, false, false, false, $composer, 3126, 48);
                    $composer.endReplaceGroup();
                }
                Modifier modifierWeight$default5 = RowScope.weight$default($this$invoke_u24lambda_u2415, Modifier.Companion, 1.0f, false, 2, (Object) null);
                $composer.startReplaceGroup(-1447982665);
                ComposerKt.sourceInformation($composer, "CC(remember):PluginScreens.kt#9igjgp");
                boolean invalid$iv4 = $composer.changedInstance(context) | (((($changed2 & 14) ^ 6) > 4 && $composer.changed($this$invoke_u24lambda_u2415)) || ($changed2 & 6) == 4) | $composer.changedInstance(marketPlugin3);
                Object it$iv6 = $composer.rememberedValue();
                if (invalid$iv4 || it$iv6 == Composer.Companion.getEmpty()) {
                    Object value$iv6 = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginDetailScreen$2$1$$ExternalSyntheticLambda4
                        public final Object invoke() {
                            return PluginScreensKt.AnonymousClass2.AnonymousClass1.invoke$lambda$15$lambda$14$lambda$13($this$invoke_u24lambda_u2415, context, marketPlugin3);
                        }
                    };
                    $composer.updateRememberedValue(value$iv6);
                    it$iv6 = value$iv6;
                }
                $composer.endReplaceGroup();
                MibotUiKt.MibotButton("打开仓库", (Function0) it$iv6, modifierWeight$default5, false, true, false, $composer, 24582, 40);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ManifestFacts manifestFacts = (ManifestFacts) AnonymousClass2.invoke$lambda$0(this.$manifests$delegate).get(this.$p.getFullName());
                boolean dshPlugin = manifestFacts != null && manifestFacts.getDshHost();
                if (this.$phone) {
                    InstalledPlugin installedPlugin3 = this.$inst;
                    if ((installedPlugin3 != null ? installedPlugin3.getConversion() : null) != null) {
                        if (dshPlugin) {
                        }
                    }
                } else if (dshPlugin && this.$v.getKind() != PluginCompat.Fit.UNSUPPORTED) {
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer, 6);
                    if (PluginScreensKt.PluginDetailScreen$lambda$156(this.$busy$delegate) != null) {
                        str = "处理中…";
                    } else {
                        InstalledPlugin installedPlugin4 = this.$inst;
                        str = (installedPlugin4 != null ? installedPlugin4.getConversion() : null) != null ? "重新尝试转换（实验）" : "尝试转换为手机版（实验）";
                    }
                    boolean z2 = PluginScreensKt.PluginDetailScreen$lambda$156(this.$busy$delegate) == null;
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    $composer.startReplaceGroup(-350255814);
                    ComposerKt.sourceInformation($composer, "CC(remember):PluginScreens.kt#9igjgp");
                    boolean invalid$iv5 = $composer.changedInstance(this.$scope) | $composer.changedInstance(this.$ctx) | $composer.changedInstance(this.$p);
                    final CoroutineScope coroutineScope2 = this.$scope;
                    final MutableState<String> mutableState3 = this.$busy$delegate;
                    final Context context2 = this.$ctx;
                    final MarketPlugin marketPlugin4 = this.$p;
                    final MutableState<Boolean> mutableState4 = this.$showLog$delegate;
                    Object it$iv7 = $composer.rememberedValue();
                    if (invalid$iv5 || it$iv7 == Composer.Companion.getEmpty()) {
                        Object value$iv7 = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginDetailScreen$2$1$$ExternalSyntheticLambda5
                            public final Object invoke() {
                                return PluginScreensKt.AnonymousClass2.AnonymousClass1.invoke$lambda$17$lambda$16(coroutineScope2, mutableState3, context2, marketPlugin4, mutableState4);
                            }
                        };
                        $composer.updateRememberedValue(value$iv7);
                        it$iv7 = value$iv7;
                    }
                    $composer.endReplaceGroup();
                    MibotUiKt.MibotButton(str, (Function0) it$iv7, modifierFillMaxWidth$default, z2, true, false, $composer, 24960, 32);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$15$lambda$7$lambda$6(CoroutineScope $scope, MutableState $busy$delegate, Function1 $action) {
                PluginScreensKt.PluginDetailScreen$lambda$157($busy$delegate, "准备中");
                BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new PluginScreensKt$PluginDetailScreen$2$1$3$2$1$1($action, null), 3, (Object) null);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$15$lambda$9$lambda$8(CoroutineScope $scope, MutableState $busy$delegate, Function1 $action) {
                PluginScreensKt.PluginDetailScreen$lambda$157($busy$delegate, "准备中");
                BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new PluginScreensKt$PluginDetailScreen$2$1$3$3$1$1($action, null), 3, (Object) null);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$15$lambda$14$lambda$13(RowScope $this_Row, Context $ctx, MarketPlugin $p) {
                try {
                    Result.Companion companion = Result.Companion;
                    $ctx.startActivity(new Intent("android.intent.action.VIEW", Uri.parse($p.getRepoUrl())).addFlags(268435456));
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$17$lambda$16(CoroutineScope $scope, MutableState $busy$delegate, Context $ctx, MarketPlugin $p, MutableState $showLog$delegate) {
                PluginScreensKt.PluginDetailScreen$lambda$157($busy$delegate, "准备中");
                BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new PluginScreensKt$PluginDetailScreen$2$1$4$1$1($ctx, $p, $busy$delegate, $showLog$delegate, null), 3, (Object) null);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.PluginScreensKt$PluginDetailScreen$2$6, reason: invalid class name */
        /* JADX INFO: compiled from: PluginScreens.kt */
        @Metadata(k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
        static final class AnonymousClass6 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ Context $ctx;
            final /* synthetic */ String $fullName;
            final /* synthetic */ InstalledPlugin $inst;
            final /* synthetic */ boolean $running;
            final /* synthetic */ CoroutineScope $scope;

            AnonymousClass6(InstalledPlugin installedPlugin, boolean z, String str, Context context, CoroutineScope coroutineScope) {
                this.$inst = installedPlugin;
                this.$running = z;
                this.$fullName = str;
                this.$ctx = context;
                this.$scope = coroutineScope;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope $this$MibotCard, Composer $composer, int $changed) {
                Function0 factory$iv$iv$iv;
                Intrinsics.checkNotNullParameter($this$MibotCard, "$this$MibotCard");
                ComposerKt.sourceInformation($composer, "C801@44306L404,797@44106L623,808@44746L1068,819@45831L14,820@45962L11,820@45862L221,*824@46291L265,823@46170L387:PluginScreens.kt#hwx2u1");
                if (($changed & 17) == 16 && $composer.getSkipping()) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1237080749, $changed, -1, "com.openminis.app.mibot.plugins.PluginDetailScreen.<anonymous>.<anonymous> (PluginScreens.kt:797)");
                }
                String note = this.$inst.getNote();
                if (note == null) {
                    note = PluginRunner.IDLE_NOTE;
                }
                final InstalledPlugin installedPlugin = this.$inst;
                final boolean z = this.$running;
                MibotUiKt.MibotRow-8r3B23s("状态", note, (ImageVector) null, 0L, (Function0) null, true, ComposableLambdaKt.rememberComposableLambda(925284945, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt.PluginDetailScreen.2.6.1

                    /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.PluginScreensKt$PluginDetailScreen$2$6$1$WhenMappings */
                    /* JADX INFO: compiled from: PluginScreens.kt */
                    @Metadata(k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
                    public /* synthetic */ class WhenMappings {
                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                        static {
                            int[] iArr = new int[PluginStatus.values().length];
                            try {
                                iArr[PluginStatus.RUNNING.ordinal()] = 1;
                            } catch (NoSuchFieldError e) {
                            }
                            try {
                                iArr[PluginStatus.PREPARING.ordinal()] = 2;
                            } catch (NoSuchFieldError e2) {
                            }
                            try {
                                iArr[PluginStatus.STOPPED.ordinal()] = 3;
                            } catch (NoSuchFieldError e3) {
                            }
                            try {
                                iArr[PluginStatus.IDLE.ordinal()] = 4;
                            } catch (NoSuchFieldError e4) {
                            }
                            $EnumSwitchMapping$0 = iArr;
                        }
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) throws NoWhenBranchMatchedException {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final void invoke(Composer $composer2, int $changed2) throws NoWhenBranchMatchedException {
                        String str;
                        ChipKind chipKind;
                        ComposerKt.sourceInformation($composer2, "C802@44332L356:PluginScreens.kt#hwx2u1");
                        if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(925284945, $changed2, -1, "com.openminis.app.mibot.plugins.PluginDetailScreen.<anonymous>.<anonymous>.<anonymous> (PluginScreens.kt:802)");
                            }
                            if (installedPlugin.getStatus() == PluginStatus.PREPARING) {
                                str = "◌ ";
                            } else {
                                str = z ? "● " : "○ ";
                            }
                            String str2 = str + installedPlugin.getStatus().getZh();
                            switch (WhenMappings.$EnumSwitchMapping$0[installedPlugin.getStatus().ordinal()]) {
                                case OmegaControl.AUTONOMY_SEMI /* 1 */:
                                    chipKind = ChipKind.OK;
                                    break;
                                case OmegaControl.AUTONOMY_FULL /* 2 */:
                                    chipKind = ChipKind.WARN;
                                    break;
                                case 3:
                                case 4:
                                    chipKind = ChipKind.NEUTRAL;
                                    break;
                                default:
                                    throw new NoWhenBranchMatchedException();
                            }
                            MibotUiKt.StatusChip(str2, chipKind, $composer2, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer2.skipToGroupEnd();
                    }
                }, $composer, 54), false, $composer, 14352390, 28);
                Modifier modifier$iv$iv = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(10));
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                boolean z2 = this.$running;
                final String str = this.$fullName;
                final Context context = this.$ctx;
                InstalledPlugin installedPlugin2 = this.$inst;
                final CoroutineScope coroutineScope = this.$scope;
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                int $changed$iv$iv = (54 << 3) & 112;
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
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i2 = ((54 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u248 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -1931250357, "C815@45659L136,815@45585L211:PluginScreens.kt#hwx2u1");
                if (z2 && !PluginAdapters.INSTANCE.hasAdapter(str)) {
                    $composer.startReplaceGroup(-1447769992);
                    $composer.endReplaceGroup();
                } else if (z2) {
                    $composer.startReplaceGroup(-1931100225);
                    ComposerKt.sourceInformation($composer, "811@45146L36,811@45072L111");
                    Modifier modifierWeight$default = RowScope.weight$default($this$invoke_u24lambda_u248, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    $composer.startReplaceGroup(-1447764584);
                    ComposerKt.sourceInformation($composer, "CC(remember):PluginScreens.kt#9igjgp");
                    boolean invalid$iv = $composer.changedInstance(context) | $composer.changed(str);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginDetailScreen$2$6$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return PluginScreensKt.AnonymousClass2.AnonymousClass6.invoke$lambda$8$lambda$1$lambda$0(context, str);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    MibotUiKt.MibotButton("停止", (Function0) it$iv, modifierWeight$default, false, true, false, $composer, 24582, 40);
                    $composer.endReplaceGroup();
                } else if (installedPlugin2.getStatus() == PluginStatus.PREPARING) {
                    $composer.startReplaceGroup(-1930925106);
                    ComposerKt.sourceInformation($composer, "812@45342L2,812@45249L96");
                    Modifier modifierWeight$default2 = RowScope.weight$default($this$invoke_u24lambda_u248, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    $composer.startReplaceGroup(-1447758346);
                    ComposerKt.sourceInformation($composer, "CC(remember):PluginScreens.kt#9igjgp");
                    Object it$iv2 = $composer.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv2 = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginDetailScreen$2$6$$ExternalSyntheticLambda1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer.endReplaceGroup();
                    MibotUiKt.MibotButton("启用中…", (Function0) it$iv2, modifierWeight$default2, false, true, false, $composer, 27702, 32);
                    $composer.endReplaceGroup();
                } else if (PluginAdapters.INSTANCE.hasAdapter(str)) {
                    $composer.startReplaceGroup(-1930765239);
                    ComposerKt.sourceInformation($composer, "813@45487L54,813@45409L133");
                    Modifier modifierWeight$default3 = RowScope.weight$default($this$invoke_u24lambda_u248, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    $composer.startReplaceGroup(-1447753654);
                    ComposerKt.sourceInformation($composer, "CC(remember):PluginScreens.kt#9igjgp");
                    boolean invalid$iv2 = $composer.changedInstance(coroutineScope) | $composer.changedInstance(context) | $composer.changed(str);
                    Object it$iv3 = $composer.rememberedValue();
                    if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv3 = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginDetailScreen$2$6$$ExternalSyntheticLambda2
                            public final Object invoke() {
                                return PluginScreensKt.AnonymousClass2.AnonymousClass6.invoke$lambda$8$lambda$5$lambda$4(coroutineScope, context, str);
                            }
                        };
                        $composer.updateRememberedValue(value$iv3);
                        it$iv3 = value$iv3;
                    }
                    $composer.endReplaceGroup();
                    MibotUiKt.MibotButton("启用原生适配", (Function0) it$iv3, modifierWeight$default3, false, true, false, $composer, 24582, 40);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-1930615602);
                    $composer.endReplaceGroup();
                }
                Modifier modifierWeight$default4 = RowScope.weight$default($this$invoke_u24lambda_u248, Modifier.Companion, 1.0f, false, 2, (Object) null);
                $composer.startReplaceGroup(-1447748068);
                ComposerKt.sourceInformation($composer, "CC(remember):PluginScreens.kt#9igjgp");
                boolean invalid$iv3 = $composer.changedInstance(coroutineScope) | $composer.changedInstance(context) | $composer.changed(str);
                Object it$iv4 = $composer.rememberedValue();
                if (invalid$iv3 || it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginDetailScreen$2$6$$ExternalSyntheticLambda3
                        public final Object invoke() {
                            return PluginScreensKt.AnonymousClass2.AnonymousClass6.invoke$lambda$8$lambda$7$lambda$6(coroutineScope, context, str);
                        }
                    };
                    $composer.updateRememberedValue(value$iv4);
                    it$iv4 = value$iv4;
                }
                $composer.endReplaceGroup();
                MibotUiKt.MibotButton("卸载", (Function0) it$iv4, modifierWeight$default4, false, true, false, $composer, 24582, 40);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                MibotControlsKt.MibotDivider-kHDZbjc(0.0f, $composer, 0, 1);
                TextKt.Text--4IGK_g("权限（默认全部关闭）", PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(16), Dp.constructor-impl(10), 0.0f, Dp.constructor-impl(2), 4, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getSection-XSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 199734, 0, 131024);
                Iterable $this$forEachIndexed$iv = PluginPerms.INSTANCE.getAll();
                InstalledPlugin installedPlugin3 = this.$inst;
                Context context2 = this.$ctx;
                String str2 = this.$fullName;
                int index$iv = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    int index$iv2 = index$iv + 1;
                    if (index$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Pair pair = (Pair) item$iv;
                    int i3 = index$iv;
                    String k = (String) pair.component1();
                    String label = (String) pair.component2();
                    MibotUiKt.MibotRow-8r3B23s(label, (String) null, (ImageVector) null, 0L, (Function0) null, i3 < CollectionsKt.getLastIndex(PluginPerms.INSTANCE.getAll()), ComposableLambdaKt.rememberComposableLambda(819672948, true, new PluginScreensKt$PluginDetailScreen$2$6$3$1(installedPlugin3, k, context2, str2), $composer, 54), false, $composer, 14155776, 30);
                    index$iv = index$iv2;
                    str2 = str2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$8$lambda$1$lambda$0(Context $ctx, String $fullName) {
                PluginRunner.INSTANCE.stop($ctx, $fullName);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$8$lambda$5$lambda$4(CoroutineScope $scope, Context $ctx, String $fullName) {
                BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new PluginScreensKt$PluginDetailScreen$2$6$2$3$1$1($ctx, $fullName, null), 3, (Object) null);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$8$lambda$7$lambda$6(CoroutineScope $scope, Context $ctx, String $fullName) {
                BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new PluginScreensKt$PluginDetailScreen$2$6$2$4$1$1($ctx, $fullName, null), 3, (Object) null);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(MutableState $showOriginal$delegate) {
            PluginScreensKt.PluginDetailScreen$lambda$169($showOriginal$delegate, !PluginScreensKt.PluginDetailScreen$lambda$168($showOriginal$delegate));
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.PluginScreensKt$PluginDetailScreen$2$10, reason: invalid class name */
        /* JADX INFO: compiled from: PluginScreens.kt */
        @Metadata(k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
        static final class AnonymousClass10 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ Context $ctx;
            final /* synthetic */ MarketPlugin $p;

            AnonymousClass10(MarketPlugin marketPlugin, Context context) {
                this.$p = marketPlugin;
                this.$ctx = context;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(final ColumnScope $this$MibotCard, Composer $composer, int $changed) {
                Intrinsics.checkNotNullParameter($this$MibotCard, "$this$MibotCard");
                ComposerKt.sourceInformation($composer, "C862@48914L155,862@48811L259:PluginScreens.kt#hwx2u1");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$MibotCard) ? 4 : 2;
                }
                int $dirty2 = $dirty;
                if (($dirty2 & 19) == 18 && $composer.getSkipping()) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1440482487, $dirty2, -1, "com.openminis.app.mibot.plugins.PluginDetailScreen.<anonymous>.<anonymous> (PluginScreens.kt:862)");
                }
                String strRemovePrefix = StringsKt.removePrefix(this.$p.getRepoUrl(), "https://");
                String str = "GitHub · 许可证 " + this.$p.getLicense();
                $composer.startReplaceGroup(-349939056);
                ComposerKt.sourceInformation($composer, "CC(remember):PluginScreens.kt#9igjgp");
                boolean invalid$iv = (($dirty2 & 14) == 4) | $composer.changedInstance(this.$ctx) | $composer.changedInstance(this.$p);
                final Context context = this.$ctx;
                final MarketPlugin marketPlugin = this.$p;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginDetailScreen$2$10$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return PluginScreensKt.AnonymousClass2.AnonymousClass10.invoke$lambda$2$lambda$1($this$MibotCard, context, marketPlugin);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                MibotUiKt.MibotRow-8r3B23s(strRemovePrefix, str, (ImageVector) null, 0L, (Function0) it$iv, false, (Function2) null, false, $composer, 0, 236);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1(ColumnScope $this_MibotCard, Context $ctx, MarketPlugin $p) {
                try {
                    Result.Companion companion = Result.Companion;
                    $ctx.startActivity(new Intent("android.intent.action.VIEW", Uri.parse($p.getRepoUrl())).addFlags(268435456));
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:97:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:99:0x0208  */
    public static final void DshHostSection(final MarketPlugin p, final InstalledPlugin inst, final PluginCompat.Verdict v, Composer $composer, final int $changed) {
        Pair pair;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-1260389962);
        ComposerKt.sourceInformation($composer3, "C(DshHostSection)P(1)874@49420L7,875@49444L24,876@49506L16,877@49562L16,880@49654L34,881@49707L42,891@50367L32,892@50446L5095,892@50404L5137,961@55546L227:PluginScreens.kt#hwx2u1");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(p) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(inst) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(v) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1260389962, $dirty2, -1, "com.openminis.app.mibot.plugins.DshHostSection (PluginScreens.kt:873)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context ctx = (Context) objConsume;
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer3.rememberedValue();
            if (it$iv$iv == Composer.Companion.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                $composer3.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            CoroutineScope scope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            State lives$delegate = SnapshotStateKt.collectAsState(DshHostManager.INSTANCE.getLive(), (CoroutineContext) null, $composer3, 0, 1);
            State logsMap$delegate = SnapshotStateKt.collectAsState(DshHostManager.INSTANCE.getLogs(), (CoroutineContext) null, $composer3, 0, 1);
            DshHostManager.Live live = DshHostSection$lambda$178(lives$delegate).get(p.getFullName());
            HostResult h = inst != null ? inst.getHost() : null;
            $composer3.startReplaceGroup(1528279629);
            ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState showLog$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1528281333);
            ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState cmdOut$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            boolean blocked = v.getKind() == PluginCompat.Fit.UNSUPPORTED;
            if (blocked) {
                pair = TuplesKt.to("不支持", ChipKind.ERR);
            } else {
                if ((live != null ? live.getPhase() : null) == DshHostManager.Phase.PREPARING) {
                    pair = TuplesKt.to("准备中", ChipKind.WARN);
                } else {
                    if ((live != null ? live.getPhase() : null) == DshHostManager.Phase.RUNNING) {
                        pair = TuplesKt.to("运行中", ChipKind.OK);
                    } else {
                        if (live == null) {
                            if (Intrinsics.areEqual(h != null ? h.getState() : null, "SKILLS")) {
                                pair = TuplesKt.to("运行中", ChipKind.OK);
                            }
                        }
                        if ((live != null ? live.getPhase() : null) == DshHostManager.Phase.PENDING) {
                            pair = TuplesKt.to("待支持", ChipKind.WARN);
                        } else {
                            if (live == null) {
                                if (Intrinsics.areEqual(h != null ? h.getState() : null, "PENDING")) {
                                    pair = TuplesKt.to("待支持", ChipKind.WARN);
                                }
                            }
                            if ((live != null ? live.getPhase() : null) == DshHostManager.Phase.FAILED) {
                                pair = TuplesKt.to("失败", ChipKind.ERR);
                            } else {
                                if (live == null) {
                                    if (Intrinsics.areEqual(h != null ? h.getState() : null, "FAILED")) {
                                        pair = TuplesKt.to("失败", ChipKind.ERR);
                                    }
                                }
                                pair = TuplesKt.to("未启动", ChipKind.NEUTRAL);
                            }
                        }
                    }
                }
            }
            String label = (String) pair.component1();
            ChipKind kind = (ChipKind) pair.component2();
            MibotUiKt.MibotSectionHeader("DSH 宿主（实验）", (String) null, (Function0) null, $composer3, 6, 6);
            $composer2 = $composer3;
            MibotUiKt.MibotCard((Modifier) null, (Function0) null, PaddingKt.PaddingValues-0680j_4(Dp.constructor-impl(16)), ComposableLambdaKt.rememberComposableLambda(1582360793, true, new AnonymousClass1(h, blocked, inst, label, scope, p, ctx, live, kind, v, cmdOut$delegate, logsMap$delegate, showLog$delegate), $composer2, 54), $composer2, 3456, 3);
            MibotUiKt.MibotFootnote("实验：Omega 用沙箱里的 Node 22 + 真实 Cordis 内核加载 DSH 插件，每个插件一个进程。提供 logger / locale / config / commands / tools；插件工具会交给 AI 使用，权限按下方「工具」逐个设置；插件需要的其他宿主服务会列为「待支持」。技能插件会导入为 Omega 技能，停止时停用、卸载时删除。安装依赖时不执行 npm 脚本。", $composer2, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda40
                public final Object invoke(Object obj, Object obj2) {
                    return PluginScreensKt.DshHostSection$lambda$186(p, inst, v, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Map<String, DshHostManager.Live> DshHostSection$lambda$178(State<? extends Map<String, DshHostManager.Live>> state) {
        Object thisObj$iv = state.getValue();
        return (Map) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, List<String>> DshHostSection$lambda$179(State<? extends Map<String, ? extends List<String>>> state) {
        Object thisObj$iv = state.getValue();
        return (Map) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DshHostSection$lambda$181(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DshHostSection$lambda$182(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DshHostSection$lambda$184(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.PluginScreensKt$DshHostSection$1, reason: invalid class name */
    /* JADX INFO: compiled from: PluginScreens.kt */
    @Metadata(k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ boolean $blocked;
        final /* synthetic */ MutableState<String> $cmdOut$delegate;
        final /* synthetic */ Context $ctx;
        final /* synthetic */ HostResult $h;
        final /* synthetic */ InstalledPlugin $inst;
        final /* synthetic */ ChipKind $kind;
        final /* synthetic */ String $label;
        final /* synthetic */ DshHostManager.Live $live;
        final /* synthetic */ State<Map<String, List<String>>> $logsMap$delegate;
        final /* synthetic */ MarketPlugin $p;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ MutableState<Boolean> $showLog$delegate;
        final /* synthetic */ PluginCompat.Verdict $v;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(HostResult hostResult, boolean z, InstalledPlugin installedPlugin, String str, CoroutineScope coroutineScope, MarketPlugin marketPlugin, Context context, DshHostManager.Live live, ChipKind chipKind, PluginCompat.Verdict verdict, MutableState<String> mutableState, State<? extends Map<String, ? extends List<String>>> state, MutableState<Boolean> mutableState2) {
            this.$h = hostResult;
            this.$blocked = z;
            this.$inst = installedPlugin;
            this.$label = str;
            this.$scope = coroutineScope;
            this.$p = marketPlugin;
            this.$ctx = context;
            this.$live = live;
            this.$kind = chipKind;
            this.$v = verdict;
            this.$cmdOut$delegate = mutableState;
            this.$logsMap$delegate = state;
            this.$showLog$delegate = mutableState2;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) throws NoWhenBranchMatchedException {
            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:122:0x0442  */
        /* JADX WARN: Code duplicated, block: B:210:0x0811  */
        /* JADX WARN: Code duplicated, block: B:243:0x0a64  */
        /* JADX WARN: Code duplicated, block: B:63:0x0227  */
        /* JADX WARN: Code duplicated, block: B:65:0x022d  */
        /* JADX WARN: Code duplicated, block: B:66:0x0233  */
        /* JADX WARN: Code duplicated, block: B:68:0x023b  */
        /* JADX WARN: Code duplicated, block: B:78:0x026d  */
        /* JADX WARN: Code duplicated, block: B:80:0x0285  */
        /* JADX WARN: Code duplicated, block: B:82:0x028d  */
        /* JADX WARN: Code duplicated, block: B:91:0x02ad  */
        /* JADX WARN: Code duplicated, block: B:93:0x02b2 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:94:0x02b4  */
        /* JADX WARN: Code duplicated, block: B:95:0x02b9  */
        public final void invoke(ColumnScope $this$MibotCard, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
            Function0 factory$iv$iv$iv;
            String str;
            String strTake;
            String error;
            List listLines;
            String str2;
            String strJoinToString$default;
            List<String> missing;
            List<String> skills;
            List<String> skills2;
            List<String> skills3;
            String progress;
            Object obj;
            Object obj2;
            String str3;
            String str4;
            List list;
            List it;
            boolean z;
            String str5;
            final MutableState<String> mutableState;
            String str6;
            Function0 factory$iv$iv$iv2;
            boolean z2;
            Function0 factory$iv$iv$iv3;
            String str7;
            Object value$iv;
            String str8;
            List<String> degraded;
            Intrinsics.checkNotNullParameter($this$MibotCard, "$this$MibotCard");
            ComposerKt.sourceInformation($composer, "C893@50456L1063,946@54538L593,957@55441L11,954@55157L368:PluginScreens.kt#hwx2u1");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1582360793, $changed, -1, "com.openminis.app.mibot.plugins.DshHostSection.<anonymous> (PluginScreens.kt:893)");
            }
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            String str9 = this.$label;
            ChipKind chipKind = this.$kind;
            boolean z3 = this.$blocked;
            PluginCompat.Verdict verdict = this.$v;
            DshHostManager.Live live = this.$live;
            HostResult hostResult = this.$h;
            InstalledPlugin installedPlugin = this.$inst;
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv = Modifier.Companion;
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            int $i$f$Row = ((384 >> 3) & 14) | ((384 >> 3) & 112);
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, $i$f$Row);
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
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
            int i2 = ((384 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u241 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -81915521, "C894@50522L23,895@50558L28,907@51425L11,896@50599L910:PluginScreens.kt#hwx2u1");
            MibotUiKt.StatusChip(str9, chipKind, $composer, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer, 6);
            if (z3) {
                String str10 = (String) CollectionsKt.firstOrNull(verdict.getReasons());
                if (str10 == null) {
                    str10 = "在 Omega 中不支持";
                }
                str = str10;
            } else if ((live != null ? live.getPhase() : null) == DshHostManager.Phase.PREPARING) {
                if (live == null || (progress = live.getProgress()) == null) {
                    progress = "准备中…";
                }
                str = progress;
            } else if (Intrinsics.areEqual(str9, "运行中")) {
                if ((hostResult == null || (skills3 = hostResult.getSkills()) == null || !(skills3.isEmpty() ^ true)) ? false : true) {
                    str = "已导入 " + ((hostResult == null || (skills2 = hostResult.getSkills()) == null) ? null : Integer.valueOf(skills2.size())) + " 个技能：" + ((hostResult == null || (skills = hostResult.getSkills()) == null) ? null : CollectionsKt.joinToString$default(skills, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
                } else if (Intrinsics.areEqual(str9, "运行中")) {
                    str = "插件已在 Node 宿主中加载（Cordis ACTIVE）";
                } else if (Intrinsics.areEqual(str9, "待支持")) {
                    if (hostResult != null) {
                        strJoinToString$default = "宿主服务";
                    } else {
                        strJoinToString$default = "宿主服务";
                    }
                    str = "待支持：" + strJoinToString$default;
                } else if (Intrinsics.areEqual(str9, "失败")) {
                    if (hostResult != null) {
                        strTake = "加载失败";
                    } else {
                        strTake = "加载失败";
                    }
                    str = strTake;
                } else if (installedPlugin == null) {
                    str = "试装后可启动";
                } else {
                    str = "未启动 · 点「启动」在沙箱 Node 22 中加载";
                }
            } else if (Intrinsics.areEqual(str9, "运行中")) {
                str = "插件已在 Node 宿主中加载（Cordis ACTIVE）";
            } else if (Intrinsics.areEqual(str9, "待支持")) {
                if (hostResult != null || (missing = hostResult.getMissing()) == null) {
                    strJoinToString$default = "宿主服务";
                } else {
                    List<String> list2 = missing;
                    if (list2.isEmpty()) {
                        list2 = null;
                    }
                    List<String> list3 = list2;
                    if (list3 == null || (strJoinToString$default = CollectionsKt.joinToString$default(list3, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)) == null) {
                        strJoinToString$default = "宿主服务";
                    }
                }
                str = "待支持：" + strJoinToString$default;
            } else if (Intrinsics.areEqual(str9, "失败")) {
                if (hostResult != null || (error = hostResult.getError()) == null || (listLines = StringsKt.lines(error)) == null || (str2 = (String) CollectionsKt.firstOrNull(listLines)) == null || (strTake = StringsKt.take(str2, 160)) == null) {
                    strTake = "加载失败";
                }
                str = strTake;
            } else if (installedPlugin == null) {
                str = "试装后可启动";
            } else {
                str = "未启动 · 点「启动」在沙箱 Node 22 中加载";
            }
            TextKt.Text--4IGK_g(str, RowScope.weight$default($this$invoke_u24lambda_u241, Modifier.Companion, 1.0f, false, 2, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), MibotType.INSTANCE.getSecondary-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.getSecondaryLine-XSAIIZE(), 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3072, 6, 130032);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.startReplaceGroup(-953084211);
            ComposerKt.sourceInformation($composer, "912@51685L11,911@51571L184");
            if (this.$h == null || this.$h.getRequested().isEmpty()) {
                obj = "运行中";
            } else {
                obj = "运行中";
                TextKt.Text--4IGK_g("申请的宿主服务：" + CollectionsKt.joinToString$default(this.$h.getRequested(), ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(6), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getCaption-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3120, 0, 131056);
            }
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-953076561);
            ComposerKt.sourceInformation($composer, "914@52019L11,913@51785L304");
            HostResult hostResult2 = this.$h;
            if ((hostResult2 != null ? hostResult2.getNode() : null) != null) {
                HostResult hostResult3 = this.$h;
                String node = hostResult3 != null ? hostResult3.getNode() : null;
                HostResult hostResult4 = this.$h;
                if (hostResult4 == null || (degraded = hostResult4.getDegraded()) == null) {
                    str8 = "";
                } else {
                    if (degraded.isEmpty()) {
                        degraded = null;
                    }
                    if (degraded != null) {
                        str8 = " · 空实现：" + CollectionsKt.joinToString$default(degraded, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
                        if (str8 == null) {
                            str8 = "";
                        }
                    } else {
                        str8 = "";
                    }
                }
                TextKt.Text--4IGK_g("Node " + node + " · 已提供：logger, locale, config, commands, tools, webServer" + str8, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(2), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getCaption-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3120, 0, 131056);
            }
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-953065491);
            ComposerKt.sourceInformation($composer, "916@52142L653");
            if (this.$blocked || this.$inst == null) {
                obj2 = obj;
                str3 = r26;
                str4 = r35;
            } else {
                Modifier modifier$iv2 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(10), 0.0f, 0.0f, 13, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                DshHostManager.Live live2 = this.$live;
                String str11 = this.$label;
                final Context context = this.$ctx;
                final MarketPlugin marketPlugin = this.$p;
                HostResult hostResult5 = this.$h;
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, (String) r19);
                Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                int $changed$iv$iv2 = (54 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, (String) r28);
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                str4 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, str4);
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv3 = factory$iv$iv$iv5;
                    $composer.createNode(factory$iv$iv$iv3);
                } else {
                    factory$iv$iv$iv3 = factory$iv$iv$iv5;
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
                str3 = "C101@5233L9:Row.kt#2w3rfo";
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, str3);
                int i4 = ((54 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u248 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -80202988, "C921@52715L65,920@52535L246:PluginScreens.kt#hwx2u1");
                boolean preparing = (live2 != null ? live2.getPhase() : null) == DshHostManager.Phase.PREPARING;
                obj2 = obj;
                final boolean active = Intrinsics.areEqual(str11, obj2);
                $composer.startReplaceGroup(274510990);
                ComposerKt.sourceInformation($composer, "919@52471L46,919@52397L121");
                if (active) {
                    Modifier modifierWeight$default = RowScope.weight$default($this$invoke_u24lambda_u248, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    $composer.startReplaceGroup(274513655);
                    ComposerKt.sourceInformation($composer, "CC(remember):PluginScreens.kt#9igjgp");
                    boolean invalid$iv = $composer.changedInstance(context) | $composer.changedInstance(marketPlugin);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        value$iv = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$DshHostSection$1$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return PluginScreensKt.AnonymousClass1.invoke$lambda$8$lambda$5$lambda$4(context, marketPlugin);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = it$iv;
                    }
                    $composer.endReplaceGroup();
                    MibotUiKt.MibotButton("停止", (Function0) value$iv, modifierWeight$default, false, true, false, $composer, 24582, 40);
                }
                $composer.endReplaceGroup();
                if (preparing) {
                    str7 = "启动中…";
                } else if (active) {
                    str7 = "重新启动";
                } else {
                    str7 = hostResult5 != null ? "重新加载" : "启动";
                }
                String str12 = str7;
                boolean z4 = !preparing;
                Modifier modifierWeight$default2 = RowScope.weight$default($this$invoke_u24lambda_u248, Modifier.Companion, 1.0f, false, 2, (Object) null);
                $composer.startReplaceGroup(274521482);
                ComposerKt.sourceInformation($composer, "CC(remember):PluginScreens.kt#9igjgp");
                boolean invalid$iv2 = $composer.changedInstance(context) | $composer.changedInstance(marketPlugin) | $composer.changed(active);
                Object value$iv2 = $composer.rememberedValue();
                if (invalid$iv2 || value$iv2 == Composer.Companion.getEmpty()) {
                    value$iv2 = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$DshHostSection$1$$ExternalSyntheticLambda1
                        public final Object invoke() {
                            return PluginScreensKt.AnonymousClass1.invoke$lambda$8$lambda$7$lambda$6(context, marketPlugin, active);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                }
                $composer.endReplaceGroup();
                MibotUiKt.MibotButton(str12, (Function0) value$iv2, modifierWeight$default2, z4, false, false, $composer, 0, 48);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
            }
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-953039466);
            ComposerKt.sourceInformation($composer, "926@53068L393,926@52966L496");
            if (this.$inst == null || !Intrinsics.areEqual(this.$label, obj2)) {
                list = null;
            } else {
                Modifier modifier = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null);
                $composer.startReplaceGroup(-953034765);
                ComposerKt.sourceInformation($composer, "CC(remember):PluginScreens.kt#9igjgp");
                boolean invalid$iv3 = $composer.changedInstance(this.$scope) | $composer.changedInstance(this.$p) | $composer.changedInstance(this.$ctx);
                final CoroutineScope coroutineScope = this.$scope;
                final MarketPlugin marketPlugin2 = this.$p;
                final Context context2 = this.$ctx;
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv3 || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$DshHostSection$1$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return PluginScreensKt.AnonymousClass1.invoke$lambda$10$lambda$9(coroutineScope, marketPlugin2, context2);
                        }
                    };
                    $composer.updateRememberedValue(value$iv3);
                    it$iv2 = value$iv3;
                }
                $composer.endReplaceGroup();
                list = null;
                MibotUiKt.MibotButton("打开插件面板", (Function0) it$iv2, modifier, false, true, false, $composer, 24966, 40);
            }
            $composer.endReplaceGroup();
            DshHostManager.Live live3 = this.$live;
            if (live3 == null || (it = live3.getCommands()) == null) {
                it = list;
            } else if (!(!it.isEmpty() && Intrinsics.areEqual(this.$label, obj2))) {
                it = list;
            }
            $composer.startReplaceGroup(-953019244);
            ComposerKt.sourceInformation($composer, "*935@53663L11,935@53569L158");
            if (it == null) {
                str5 = "CC(remember):PluginScreens.kt#9igjgp";
                z = true;
            } else {
                CoroutineScope coroutineScope2 = this.$scope;
                MarketPlugin marketPlugin3 = this.$p;
                CoroutineScope coroutineScope3 = coroutineScope2;
                MutableState<String> mutableState2 = this.$cmdOut$delegate;
                z = true;
                String str13 = "CC(remember):PluginScreens.kt#9igjgp";
                TextKt.Text--4IGK_g("命令", PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(10), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), MibotType.INSTANCE.getSecondary-XSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 199734, 0, 131024);
                Composer composer = $composer;
                composer.startReplaceGroup(-953013163);
                ComposerKt.sourceInformation(composer, "*937@53846L8,937@53906L155,937@53776L286");
                List $this$forEach$iv = it;
                for (Object element$iv : $this$forEach$iv) {
                    final String c = (String) element$iv;
                    String str14 = "/" + c + "  ▸ 运行";
                    long j = MibotType.INSTANCE.getSecondary-XSAIIZE();
                    long j2 = MibotTokens.INSTANCE.accent-WaAFU9c(composer, 6);
                    Modifier modifier2 = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(4), 0.0f, 0.0f, 13, (Object) null);
                    composer.startReplaceGroup(483467075);
                    String str15 = str13;
                    ComposerKt.sourceInformation(composer, str15);
                    final CoroutineScope coroutineScope4 = coroutineScope3;
                    final MarketPlugin marketPlugin4 = marketPlugin3;
                    boolean invalid$iv4 = composer.changedInstance(coroutineScope4) | composer.changedInstance(marketPlugin4) | composer.changed(c);
                    Object it$iv3 = $composer.rememberedValue();
                    if (invalid$iv4 || it$iv3 == Composer.Companion.getEmpty()) {
                        mutableState = mutableState2;
                        Object value$iv4 = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$DshHostSection$1$$ExternalSyntheticLambda3
                            public final Object invoke() {
                                return PluginScreensKt.AnonymousClass1.invoke$lambda$16$lambda$14$lambda$13$lambda$12(coroutineScope4, marketPlugin4, c, mutableState);
                            }
                        };
                        $composer.updateRememberedValue(value$iv4);
                        it$iv3 = value$iv4;
                    } else {
                        mutableState = mutableState2;
                    }
                    $composer.endReplaceGroup();
                    TextKt.Text--4IGK_g(str14, ClickableKt.clickable-oSLSa3U$default(modifier2, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv3, 15, (Object) null), j2, j, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3072, 0, 131056);
                    composer = $composer;
                    mutableState2 = mutableState;
                    marketPlugin3 = marketPlugin4;
                    coroutineScope3 = coroutineScope4;
                    str13 = str15;
                }
                str5 = str13;
                $composer.endReplaceGroup();
                String it2 = PluginScreensKt.DshHostSection$lambda$184(mutableState2);
                $composer.startReplaceGroup(-953002080);
                ComposerKt.sourceInformation($composer, "*941@54175L11,941@54103L142");
                if (it2 != null) {
                    TextKt.Text--4IGK_g(StringsKt.take(it2, 1200), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(4), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getCaption-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3120, 0, 131056);
                    Unit unit = Unit.INSTANCE;
                    Unit unit2 = Unit.INSTANCE;
                }
                $composer.endReplaceGroup();
            }
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-952996717);
            ComposerKt.sourceInformation($composer, "943@54296L75");
            if (this.$inst != null && !this.$blocked) {
                InstalledPlugin installedPlugin2 = this.$inst;
                if (Intrinsics.areEqual(this.$label, obj2)) {
                    HostResult hostResult6 = this.$h;
                    if (Intrinsics.areEqual(hostResult6 != null ? hostResult6.getState() : list, "SKILLS")) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                } else {
                    z2 = false;
                }
                PluginScreensKt.DshToolsPolicyBlock(installedPlugin2, z2, $composer, 0);
            }
            $composer.endReplaceGroup();
            if (this.$inst != null) {
                List lines = (List) PluginScreensKt.DshHostSection$lambda$179(this.$logsMap$delegate).get(this.$p.getFullName());
                $composer.startReplaceGroup(-952991665);
                ComposerKt.sourceInformation($composer, "945@54447L78");
                if (lines == null) {
                    long installedAt = this.$inst.getInstalledAt();
                    HostResult hostResult7 = this.$h;
                    Object objValueOf = hostResult7 != null ? Long.valueOf(hostResult7.getAt()) : list;
                    $composer.startReplaceGroup(-952990952);
                    str6 = str5;
                    ComposerKt.sourceInformation($composer, str6);
                    boolean invalid$iv5 = $composer.changed(objValueOf) | $composer.changed(installedAt);
                    Context context3 = this.$ctx;
                    MarketPlugin marketPlugin5 = this.$p;
                    Object it$iv4 = $composer.rememberedValue();
                    if (invalid$iv5 || it$iv4 == Composer.Companion.getEmpty()) {
                        Object value$iv5 = DshHostManager.INSTANCE.logLines(context3, marketPlugin5.getFullName());
                        $composer.updateRememberedValue(value$iv5);
                        it$iv4 = value$iv5;
                    }
                    lines = (List) it$iv4;
                    $composer.endReplaceGroup();
                } else {
                    str6 = str5;
                }
                $composer.endReplaceGroup();
                Modifier modifier$iv3 = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(10), 0.0f, 0.0f, 13, (Object) null);
                Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
                final Context context4 = this.$ctx;
                final MarketPlugin marketPlugin6 = this.$p;
                final MutableState<Boolean> mutableState3 = this.$showLog$delegate;
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv3 = (390 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                int $i$f$Row2 = $changed$iv$iv3 << 6;
                int $changed$iv$iv$iv3 = ($i$f$Row2 & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, str4);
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
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, str3);
                RowScope rowScope = RowScopeInstance.INSTANCE;
                int i6 = ((390 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -77847236, "C947@54744L8,948@54804L22,947@54639L188:PluginScreens.kt#hwx2u1");
                String str16 = PluginScreensKt.DshHostSection$lambda$181(mutableState3) ? "收起日志" : "查看日志（" + lines.size() + "）";
                long j3 = MibotType.INSTANCE.getSecondary-XSAIIZE();
                long j4 = MibotTokens.INSTANCE.accent-WaAFU9c($composer, 6);
                Modifier modifier3 = Modifier.Companion;
                $composer.startReplaceGroup(274588287);
                ComposerKt.sourceInformation($composer, str6);
                Object value$iv6 = $composer.rememberedValue();
                if (value$iv6 == Composer.Companion.getEmpty()) {
                    value$iv6 = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$DshHostSection$1$$ExternalSyntheticLambda4
                        public final Object invoke() {
                            return PluginScreensKt.AnonymousClass1.invoke$lambda$22$lambda$19$lambda$18(mutableState3);
                        }
                    };
                    $composer.updateRememberedValue(value$iv6);
                }
                $composer.endReplaceGroup();
                TextKt.Text--4IGK_g(str16, ClickableKt.clickable-oSLSa3U$default(modifier3, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) value$iv6, 15, (Object) null), j4, j3, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3072, 0, 131056);
                $composer.startReplaceGroup(274589818);
                ComposerKt.sourceInformation($composer, "950@54901L29,951@55014L8,951@55054L44,951@54951L148");
                if (PluginScreensKt.DshHostSection$lambda$181(mutableState3) && !lines.isEmpty()) {
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), $composer, 6);
                    long j5 = MibotType.INSTANCE.getSecondary-XSAIIZE();
                    long j6 = MibotTokens.INSTANCE.accent-WaAFU9c($composer, 6);
                    Modifier modifier4 = Modifier.Companion;
                    $composer.startReplaceGroup(274596309);
                    ComposerKt.sourceInformation($composer, str6);
                    boolean invalid$iv6 = $composer.changedInstance(context4) | $composer.changedInstance(marketPlugin6);
                    Object it$iv5 = $composer.rememberedValue();
                    if (invalid$iv6 || it$iv5 == Composer.Companion.getEmpty()) {
                        Object value$iv7 = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$DshHostSection$1$$ExternalSyntheticLambda5
                            public final Object invoke() {
                                return PluginScreensKt.AnonymousClass1.invoke$lambda$22$lambda$21$lambda$20(context4, marketPlugin6);
                            }
                        };
                        $composer.updateRememberedValue(value$iv7);
                        it$iv5 = value$iv7;
                    }
                    $composer.endReplaceGroup();
                    TextKt.Text--4IGK_g("清空", ClickableKt.clickable-oSLSa3U$default(modifier4, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv5, 15, (Object) null), j6, j5, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3078, 0, 131056);
                }
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (PluginScreensKt.DshHostSection$lambda$181(this.$showLog$delegate)) {
                    TextKt.Text--4IGK_g(lines.isEmpty() ? "（暂无日志）" : CollectionsKt.joinToString$default(CollectionsKt.takeLast(lines, 200), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(6), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getCaption-XSAIIZE(), (FontStyle) null, (FontWeight) null, FontFamily.Companion.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.getSecondaryLine-XSAIIZE(), 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3120, 6, 129968);
                }
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$5$lambda$4(Context $ctx, MarketPlugin $p) {
            DshHostManager.INSTANCE.launchStop($ctx, $p.getFullName());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$7$lambda$6(Context $ctx, MarketPlugin $p, boolean $active) {
            DshHostManager.INSTANCE.launchStart($ctx, $p.getFullName(), $active);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$9(CoroutineScope $scope, MarketPlugin $p, Context $ctx) {
            BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new PluginScreensKt$DshHostSection$1$5$1$1($p, $ctx, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$16$lambda$14$lambda$13$lambda$12(CoroutineScope $scope, MarketPlugin $p, String $c, MutableState $cmdOut$delegate) {
            BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new PluginScreensKt$DshHostSection$1$7$1$1$1$1($p, $c, $cmdOut$delegate, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$22$lambda$19$lambda$18(MutableState $showLog$delegate) {
            PluginScreensKt.DshHostSection$lambda$182($showLog$delegate, !PluginScreensKt.DshHostSection$lambda$181($showLog$delegate));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$22$lambda$21$lambda$20(Context $ctx, MarketPlugin $p) {
            DshHostManager.INSTANCE.clearLog($ctx, $p.getFullName());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void DshToolsPolicyBlock(final InstalledPlugin inst, final boolean running, Composer $composer, final int $changed) throws NoWhenBranchMatchedException {
        List listEmptyList;
        Function0 factory$iv$iv$iv;
        Composer $composer2;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Pair pair;
        final InstalledPlugin installedPlugin = inst;
        Composer $composer3 = $composer.startRestartGroup(-771124483);
        ComposerKt.sourceInformation($composer3, "C(DshToolsPolicyBlock)972@56140L7,973@56165L82,974@56268L85,976@56497L208,976@56458L247,985@56975L538,1025@59617L11,1024@59511L176:PluginScreens.kt#hwx2u1");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(installedPlugin) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(running) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-771124483, $dirty2, -1, "com.openminis.app.mibot.plugins.DshToolsPolicyBlock (PluginScreens.kt:971)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context ctx = (Context) objConsume;
            String fullName = inst.getFullName();
            $composer3.startReplaceGroup(-945344316);
            String str = "CC(remember):PluginScreens.kt#9igjgp";
            ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(fullName);
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default(DshToolRegistry.INSTANCE.toolsOf(inst.getFullName()), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState tools$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            String fullName2 = inst.getFullName();
            $composer3.startReplaceGroup(-945341017);
            ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changed(fullName2);
            Object it$iv2 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(DshToolRegistry.INSTANCE.commandsOf(inst.getFullName()), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState commands$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            String fullName3 = inst.getFullName();
            Boolean boolValueOf = Boolean.valueOf(running);
            $composer3.startReplaceGroup(-945333566);
            ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
            boolean invalid$iv3 = $composer3.changed(tools$delegate) | $composer3.changedInstance(installedPlugin) | $composer3.changed(commands$delegate);
            Object it$iv3 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = (Function2) new PluginScreensKt$DshToolsPolicyBlock$1$1(installedPlugin, tools$delegate, commands$delegate, null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(fullName3, boolValueOf, (Function2) it$iv3, $composer3, $dirty2 & 112);
            Iterable $this$sortedBy$iv = DshToolsPolicyBlock$lambda$188(tools$delegate);
            Iterable $this$map$iv = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$DshToolsPolicyBlock$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    DshToolSpec it = (DshToolSpec) t;
                    DshToolSpec it2 = (DshToolSpec) t2;
                    return ComparisonsKt.compareValues(it.getName(), it2.getName());
                }
            });
            int $i$f$map = 0;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            Iterable $this$mapTo$iv$iv = $this$map$iv;
            int $i$f$mapTo = 0;
            for (Iterator it = $this$mapTo$iv$iv.iterator(); it.hasNext(); it = it) {
                Object item$iv$iv = it.next();
                DshToolSpec it2 = (DshToolSpec) item$iv$iv;
                destination$iv$iv.add(new Row3(it2.getName(), it2.getName(), it2.getDescription(), it2.getRisk()));
                $this$map$iv = $this$map$iv;
                $i$f$map = $i$f$map;
                $this$mapTo$iv$iv = $this$mapTo$iv$iv;
                $i$f$mapTo = $i$f$mapTo;
            }
            ArrayList arrayList = (List) destination$iv$iv;
            $composer3.startReplaceGroup(-945323444);
            ComposerKt.sourceInformation($composer3, "984@56914L17");
            if (DshToolsPolicyBlock$lambda$191(commands$delegate).isEmpty()) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                List<DshCommandSpec> listDshToolsPolicyBlock$lambda$191 = DshToolsPolicyBlock$lambda$191(commands$delegate);
                $composer3.startReplaceGroup(-945320413);
                ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
                Object it$iv4 = $composer3.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda9
                        public final Object invoke(Object obj) {
                            return PluginScreensKt.DshToolsPolicyBlock$lambda$197$lambda$196((DshCommandSpec) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv4);
                    it$iv4 = value$iv4;
                }
                $composer3.endReplaceGroup();
                listEmptyList = CollectionsKt.listOf(new Row3(DshToolPolicy.COMMAND_KEY, "命令", CollectionsKt.joinToString$default(listDshToolsPolicyBlock$lambda$191, str, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) it$iv4, 30, (Object) null), DshToolRisk.WRITE));
            }
            $composer3.endReplaceGroup();
            List rows = CollectionsKt.plus(arrayList, listEmptyList);
            Modifier modifier$iv = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(12), 0.0f, 0.0f, 13, (Object) null);
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            String str2 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv = (390 << 3) & 112;
            String str3 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv4;
                $composer3.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv4;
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
            String str4 = "C101@5233L9:Row.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i2 = ((390 >> 6) & 112) | 6;
            RowScope $this$DshToolsPolicyBlock_u24lambda_u24202 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -1518878902, "C986@57185L11,986@57083L168:PluginScreens.kt#hwx2u1");
            TextKt.Text--4IGK_g("工具（AI 可调用）", RowScope.weight$default($this$DshToolsPolicyBlock_u24lambda_u24202, Modifier.Companion, 1.0f, false, 2, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), MibotType.INSTANCE.getSecondary-XSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 199686, 0, 131024);
            $composer3.startReplaceGroup(-1434463928);
            ComposerKt.sourceInformation($composer3, "988@57359L8,989@57411L49,989@57471L35,988@57294L213");
            if (!inst.getToolPolicy().isEmpty()) {
                long j = MibotType.INSTANCE.getSecondary-XSAIIZE();
                long j2 = MibotTokens.INSTANCE.accent-WaAFU9c($composer3, 6);
                Modifier modifier = Modifier.Companion;
                $composer3.startReplaceGroup(-1434459294);
                ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
                boolean invalid$iv4 = $composer3.changedInstance(ctx) | $composer3.changedInstance(installedPlugin);
                Object it$iv5 = $composer3.rememberedValue();
                if (invalid$iv4 || it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv5 = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda10
                        public final Object invoke() {
                            return PluginScreensKt.DshToolsPolicyBlock$lambda$202$lambda$199$lambda$198(ctx, installedPlugin);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv5);
                    it$iv5 = value$iv5;
                }
                $composer3.endReplaceGroup();
                Modifier modifier2 = ClickableKt.clickable-oSLSa3U$default(modifier, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv5, 15, (Object) null);
                $composer3.startReplaceGroup(-1434457388);
                ComposerKt.sourceInformation($composer3, "CC(remember):PluginScreens.kt#9igjgp");
                Object it$iv6 = $composer3.rememberedValue();
                if (it$iv6 == Composer.Companion.getEmpty()) {
                    Object value$iv6 = new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda12
                        public final Object invoke(Object obj) {
                            return PluginScreensKt.DshToolsPolicyBlock$lambda$202$lambda$201$lambda$200((SemanticsPropertyReceiver) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv6);
                    it$iv6 = value$iv6;
                }
                $composer3.endReplaceGroup();
                TextKt.Text--4IGK_g("恢复默认", SemanticsModifierKt.semantics$default(modifier2, false, (Function1) it$iv6, 1, (Object) null), j2, j, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3078, 0, 131056);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(-945300852);
            ComposerKt.sourceInformation($composer3, "993@57677L11,992@57548L199");
            if (rows.isEmpty()) {
                TextKt.Text--4IGK_g(running ? "这个插件没有注册工具。" : "启动插件后显示它注册的工具；已设置的权限会保留。", PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(4), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getCaption-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3120, 0, 131056);
                $composer3.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda13
                        public final Object invoke(Object obj, Object obj2) {
                            return PluginScreensKt.DshToolsPolicyBlock$lambda$203(installedPlugin, running, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-945291054);
            ComposerKt.sourceInformation($composer3, "*998@57879L1621");
            List $this$forEach$iv = rows;
            int $i$f$forEach = 0;
            Iterator it3 = $this$forEach$iv.iterator();
            while (it3.hasNext()) {
                Object element$iv = it3.next();
                final Row3 r = (Row3) element$iv;
                Iterable $this$forEach$iv2 = $this$forEach$iv;
                int $i$f$forEach2 = $i$f$forEach;
                Iterator it4 = it3;
                DshToolPolicy.Setting setting = DshToolPolicy.INSTANCE.settingOf(inst.getToolPolicy(), r.getKey(), r.getRisk());
                Modifier modifier$iv2 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(10), 0.0f, 0.0f, 13, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv2 = (6 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, str3);
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv2 = factory$iv$iv$iv5;
                    $composer3.createNode(factory$iv$iv$iv2);
                } else {
                    factory$iv$iv$iv2 = factory$iv$iv$iv5;
                    $composer3.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i4 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 753718891, "C999@57946L869:PluginScreens.kt#hwx2u1");
                Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, str2);
                Modifier modifier$iv3 = Modifier.Companion;
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                String str5 = str2;
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv3 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, str3);
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                String str6 = str3;
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv3 = factory$iv$iv$iv6;
                    $composer3.createNode(factory$iv$iv$iv3);
                } else {
                    factory$iv$iv$iv3 = factory$iv$iv$iv6;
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
                int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, str4);
                int i6 = ((384 >> 6) & 112) | 6;
                RowScope $this$DshToolsPolicyBlock_u24lambda_u24209_u24lambda_u24208_u24lambda_u24206 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 833879971, "C1005@58269L18,1006@58304L28,1007@58446L11,1007@58349L219,1009@58585L28,1010@58685L116,1010@58630L171:PluginScreens.kt#hwx2u1");
                switch (WhenMappings.$EnumSwitchMapping$2[r.getRisk().ordinal()]) {
                    case OmegaControl.AUTONOMY_SEMI /* 1 */:
                        pair = TuplesKt.to("只读", ChipKind.OK);
                        break;
                    case OmegaControl.AUTONOMY_FULL /* 2 */:
                        pair = TuplesKt.to("可写", ChipKind.WARN);
                        break;
                    case 3:
                        pair = TuplesKt.to("外部", ChipKind.ERR);
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                String rl = (String) pair.component1();
                ChipKind rk = (ChipKind) pair.component2();
                String str7 = str4;
                MibotUiKt.StatusChip(rl, rk, $composer3, 0);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                TextKt.Text--4IGK_g(r.getTitle(), RowScope.weight$default($this$DshToolsPolicyBlock_u24lambda_u24209_u24lambda_u24208_u24lambda_u24206, Modifier.Companion, 1.0f, false, 2, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), MibotType.INSTANCE.getSecondary-XSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer3, 199680, 3120, 120784);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                DshToolPolicy.Setting settingSwitchOf = DshToolPolicy.INSTANCE.switchOf(setting);
                String title = r.getTitle();
                $composer3.startReplaceGroup(-1912742557);
                ComposerKt.sourceInformation($composer3, str);
                final Context ctx2 = ctx;
                boolean invalid$iv5 = $composer3.changedInstance(ctx2) | $composer3.changedInstance(inst) | $composer3.changed(r);
                String str8 = str;
                Object value$iv7 = $composer3.rememberedValue();
                if (invalid$iv5 || value$iv7 == Composer.Companion.getEmpty()) {
                    value$iv7 = new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda14
                        public final Object invoke(Object obj) {
                            return PluginScreensKt.DshToolsPolicyBlock$lambda$209$lambda$208$lambda$206$lambda$205$lambda$204(ctx2, inst, r, (DshToolPolicy.Setting) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv7);
                }
                $composer3.endReplaceGroup();
                PolicySwitch(settingSwitchOf, title, (Function1) value$iv7, $composer3, 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-529848902);
                ComposerKt.sourceInformation($composer3, "1014@58928L11,1014@58853L209");
                if (!StringsKt.isBlank(r.getDesc())) {
                    TextKt.Text--4IGK_g(StringsKt.take(r.getDesc(), 160), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(2), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getCaption-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, (TextStyle) null, $composer3, 3120, 3120, 120816);
                }
                $composer3.endReplaceGroup();
                String note = setting == DshToolPolicy.Setting.ALWAYS ? "已在弹窗中选择「始终允许」" : (r.getRisk() == DshToolRisk.EXTERNAL && setting == DshToolPolicy.Setting.ALLOW) ? "外部操作仍会每次询问；在弹窗中选「始终允许」后不再询问" : null;
                $composer3.startReplaceGroup(-529832261);
                ComposerKt.sourceInformation($composer3, "*1021@59418L11,1021@59357L131");
                if (note != null) {
                    TextKt.Text--4IGK_g(note, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(2), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getCaption-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3120, 0, 131056);
                    Unit unit = Unit.INSTANCE;
                    Unit unit2 = Unit.INSTANCE;
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ctx = ctx2;
                installedPlugin = inst;
                $this$forEach$iv = $this$forEach$iv2;
                $i$f$forEach = $i$f$forEach2;
                it3 = it4;
                str2 = str5;
                str3 = str6;
                str = str8;
                str4 = str7;
            }
            $composer3.endReplaceGroup();
            installedPlugin = installedPlugin;
            $composer2 = $composer3;
            TextKt.Text--4IGK_g("默认：只读工具直接运行；可写和外部工具每次询问。拒绝后本轮对话内不再询问。", PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getCaption-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3126, 0, 131056);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda15
                public final Object invoke(Object obj, Object obj2) {
                    return PluginScreensKt.DshToolsPolicyBlock$lambda$210(installedPlugin, running, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final List<DshToolSpec> DshToolsPolicyBlock$lambda$188(MutableState<List<DshToolSpec>> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (List) $this$getValue$iv.getValue();
    }

    private static final List<DshCommandSpec> DshToolsPolicyBlock$lambda$191(MutableState<List<DshCommandSpec>> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (List) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence DshToolsPolicyBlock$lambda$197$lambda$196(DshCommandSpec it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "/" + it.getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DshToolsPolicyBlock$lambda$202$lambda$199$lambda$198(Context $ctx, InstalledPlugin $inst) {
        DshAgentTools.INSTANCE.resetPolicy($ctx, $inst.getFullName());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DshToolsPolicyBlock$lambda$202$lambda$201$lambda$200(SemanticsPropertyReceiver $this$semantics) {
        Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription($this$semantics, "工具权限恢复默认");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DshToolsPolicyBlock$lambda$209$lambda$208$lambda$206$lambda$205$lambda$204(Context $ctx, InstalledPlugin $inst, Row3 $r, DshToolPolicy.Setting picked) {
        Intrinsics.checkNotNullParameter(picked, "picked");
        DshAgentTools.INSTANCE.setPolicy($ctx, $inst.getFullName(), $r.getKey(), $r.getRisk(), picked);
        return Unit.INSTANCE;
    }

    private static final void PolicySwitch(final DshToolPolicy.Setting selected, final String toolLabel, final Function1<? super DshToolPolicy.Setting, Unit> function1, Composer $composer, final int $changed) {
        Composer $composer2;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        long j;
        DshToolPolicy.Setting setting = selected;
        Composer $composer3 = $composer.startRestartGroup(1324624827);
        ComposerKt.sourceInformation($composer3, "C(PolicySwitch)P(1,2)1035@60153L14,1035@60191L6,1035@60126L1152:PluginScreens.kt#hwx2u1");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(setting) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(toolLabel) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1324624827, $dirty2, -1, "com.openminis.app.mibot.plugins.PolicySwitch (PluginScreens.kt:1032)");
            }
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8));
            Iterable options = CollectionsKt.listOf(new Pair[]{TuplesKt.to("询问", DshToolPolicy.Setting.ASK), TuplesKt.to("允许", DshToolPolicy.Setting.ALLOW), TuplesKt.to("禁止", DshToolPolicy.Setting.DENY)});
            Shape shape2 = shape;
            int $dirty3 = $dirty2;
            $composer2 = $composer3;
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(BackgroundKt.background-bw27NRU$default(FrostKt.frosted-vM50KUM(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28)), shape2, (FrostLevel) null, false, 0.0f, (HazeState) null, 0L, $composer3, 6, 62), MibotTokens.INSTANCE.tile-WaAFU9c($composer2, 6), (Shape) null, 2, (Object) null), Dp.constructor-impl(2));
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            int $i$f$Layout = 0;
            String str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $i$f$Row = $changed$iv$iv << 6;
            int $changed$iv$iv$iv = ($i$f$Row & 896) | 6;
            String str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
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
            int $changed$iv = ($changed$iv$iv$iv >> 6) & 14;
            Composer $composer$iv = $composer2;
            int i = 0;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int $changed2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1480582879, "C:PluginScreens.kt#hwx2u1");
            $composer$iv.startReplaceGroup(-2030448996);
            ComposerKt.sourceInformation($composer$iv, "*1042@60630L24,1043@60686L69,1038@60303L959");
            Iterable $this$forEach$iv = options;
            int $i$f$forEach = 0;
            for (Object element$iv : $this$forEach$iv) {
                Pair pair = (Pair) element$iv;
                Iterable $this$forEach$iv2 = $this$forEach$iv;
                final String label = (String) pair.component1();
                int $i$f$forEach2 = $i$f$forEach;
                final DshToolPolicy.Setting v = (DshToolPolicy.Setting) pair.component2();
                final boolean on = v == setting;
                int $changed$iv2 = $changed$iv;
                int i2 = i;
                int $changed3 = $changed2;
                int $i$f$Layout2 = $i$f$Layout;
                Modifier modifierClip = ClipKt.clip(SizeKt.width-3ABfNKs(SizeKt.fillMaxHeight$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(44)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(6)));
                $composer$iv.startReplaceGroup(-2030443811);
                ComposerKt.sourceInformation($composer$iv, "1040@60445L6");
                long j2 = on ? MibotTokens.INSTANCE.card-WaAFU9c($composer$iv, 6) : Color.Companion.getTransparent-0d7_KjU();
                $composer$iv.endReplaceGroup();
                Modifier modifier = BackgroundKt.background-bw27NRU$default(modifierClip, j2, (Shape) null, 2, (Object) null);
                $composer$iv.startReplaceGroup(-2030441301);
                ComposerKt.sourceInformation($composer$iv, "1041@60546L10");
                Modifier modifier2 = on ? BorderKt.border-xT4_qwU(Modifier.Companion, Dp.constructor-impl((float) 0.5d), MibotTokens.INSTANCE.hairline-WaAFU9c($composer$iv, 6), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(6))) : Modifier.Companion;
                $composer$iv.endReplaceGroup();
                Modifier modifierThen = modifier.then(modifier2);
                $composer$iv.startReplaceGroup(-1744745373);
                ComposerKt.sourceInformation($composer$iv, "CC(remember):PluginScreens.kt#9igjgp");
                int $dirty4 = $dirty3;
                boolean invalid$iv = $composer2.changed(on) | (($dirty4 & 896) == 256) | $composer2.changed(v);
                Object it$iv = $composer$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda20
                        public final Object invoke() {
                            return PluginScreensKt.PolicySwitch$lambda$217$lambda$216$lambda$212$lambda$211(on, function1, v);
                        }
                    };
                    $composer$iv.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer$iv.endReplaceGroup();
                Modifier modifier3 = ClickableKt.clickable-oSLSa3U$default(modifierThen, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv, 15, (Object) null);
                $composer$iv.startReplaceGroup(-1744743536);
                ComposerKt.sourceInformation($composer$iv, "CC(remember):PluginScreens.kt#9igjgp");
                boolean invalid$iv2 = (($dirty4 & 112) == 32) | $composer2.changed(label) | $composer2.changed(on);
                Object it$iv2 = $composer$iv.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda21
                        public final Object invoke(Object obj) {
                            return PluginScreensKt.PolicySwitch$lambda$217$lambda$216$lambda$214$lambda$213(toolLabel, label, on, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    $composer$iv.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer$iv.endReplaceGroup();
                Modifier modifier$iv2 = SemanticsModifierKt.semantics$default(modifier3, false, (Function1) it$iv2, 1, (Object) null);
                Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv2 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, str);
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer$iv.getCurrentCompositionLocalMap();
                String str3 = str;
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv2);
                Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                String str4 = str2;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, str4);
                if (!($composer$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv.startReusableNode();
                if ($composer$iv.getInserting()) {
                    factory$iv$iv$iv2 = factory$iv$iv$iv4;
                    $composer$iv.createNode(factory$iv$iv$iv2);
                } else {
                    factory$iv$iv$iv2 = factory$iv$iv$iv4;
                    $composer$iv.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer$iv);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i4 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -408384989, "C1046@60842L406:PluginScreens.kt#hwx2u1");
                long j3 = MibotType.INSTANCE.getCaption-XSAIIZE();
                MibotType mibotType = MibotType.INSTANCE;
                FontWeight semi = on ? mibotType.getSemi() : mibotType.getRegular();
                if (!on) {
                    $composer$iv.startReplaceGroup(1510853210);
                    ComposerKt.sourceInformation($composer$iv, "1048@61038L11");
                    j = MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
                    $composer$iv.endReplaceGroup();
                } else if (v == DshToolPolicy.Setting.DENY) {
                    $composer$iv.startReplaceGroup(1510856463);
                    ComposerKt.sourceInformation($composer$iv, "1049@61140L11");
                    j = MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getError-0d7_KjU();
                    $composer$iv.endReplaceGroup();
                } else {
                    $composer$iv.startReplaceGroup(1510858515);
                    ComposerKt.sourceInformation($composer$iv, "1050@61204L11");
                    j = MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getOnSurface-0d7_KjU();
                    $composer$iv.endReplaceGroup();
                }
                TextKt.Text--4IGK_g(label, (Modifier) null, j, j3, (FontStyle) null, semi, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer$iv, 3072, 3072, 122834);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer$iv.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                setting = selected;
                i = i2;
                $i$f$forEach = $i$f$forEach2;
                $this$forEach$iv = $this$forEach$iv2;
                localMap$iv$iv = localMap$iv$iv;
                $changed$iv = $changed$iv2;
                $changed2 = $changed3;
                $i$f$Layout = $i$f$Layout2;
                $composer$iv = $composer$iv;
                str = str3;
                str2 = str4;
                $dirty3 = $dirty4;
            }
            $composer$iv.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$$ExternalSyntheticLambda23
                public final Object invoke(Object obj, Object obj2) {
                    return PluginScreensKt.PolicySwitch$lambda$218(selected, toolLabel, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PolicySwitch$lambda$217$lambda$216$lambda$212$lambda$211(boolean $on, Function1 $onSelect, DshToolPolicy.Setting $v) {
        if (!$on) {
            $onSelect.invoke($v);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PolicySwitch$lambda$217$lambda$216$lambda$214$lambda$213(String $toolLabel, String $label, boolean $on, SemanticsPropertyReceiver $this$semantics) {
        Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription($this$semantics, $toolLabel + "：" + $label + ($on ? "（当前）" : ""));
        return Unit.INSTANCE;
    }
}
