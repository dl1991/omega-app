package com.openminis.app.ui.markdown;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.Log;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AudiotrackKt;
import androidx.compose.material.icons.filled.CheckBoxKt;
import androidx.compose.material.icons.filled.CheckBoxOutlineBlankKt;
import androidx.compose.material.icons.filled.PauseKt;
import androidx.compose.material.icons.filled.PlayArrowKt;
import androidx.compose.material.icons.filled.PlayCircleFilledKt;
import androidx.compose.material.icons.filled.VideocamKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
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
import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.LinkAnnotation;
import androidx.compose.ui.text.LinkInteractionListener;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutResult;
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
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.content.FileProvider;
import coil.compose.SingletonAsyncImageKt;
import coil.request.ImageRequest;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.core.cap.phone.LaunchApp;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import com.openminis.app.sandbox.PRootKernel;
import com.openminis.app.ui.MinisImageFetcher;
import com.openminis.app.ui.browser.BrowserExternalSchemeHandler;
import com.openminis.app.ui.chat.SessionEnteringDots;
import com.openminis.app.ui.chat.StreamingMarkdownTextKt;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.acra.ACRAConstants;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: MarkdownText.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a5\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a7\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\t2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0006\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a7\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0015\u0010\u001e\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u001fH\u0003¢\u0006\u0002\u0010 \u001a7\u0010!\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\"2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\t2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0003¢\u0006\u0004\b#\u0010$\u001a'\u0010%\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020&2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\tH\u0003¢\u0006\u0004\b'\u0010(\u001a'\u0010)\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020*2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\tH\u0003¢\u0006\u0004\b+\u0010,\u001a7\u0010-\u001a\u00020\u00012\u0006\u0010.\u001a\u00020/2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\t2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0003¢\u0006\u0004\b0\u00101\u001a5\u00102\u001a\u00020\u00012\u0006\u00103\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0003¢\u0006\u0004\b4\u00105\u001a1\u00106\u001a\u00020\u00012\u0006\u00103\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0003¢\u0006\u0004\b7\u00108\u001aK\u00109\u001a\u00020:2\u0006\u00103\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010;\u001a\u00020\u00072\u0006\u0010<\u001a\u00020\u00072\u0006\u0010=\u001a\u00020\u00072\n\b\u0002\u0010>\u001a\u0004\u0018\u00010?H\u0002¢\u0006\u0004\b@\u0010A\u001a\u0010\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020EH\u0002\u001a\u0012\u0010F\u001a\u0004\u0018\u00010G2\u0006\u0010H\u001a\u00020\u0003H\u0002\u001a\u0010\u0010I\u001a\u00020\u00032\u0006\u0010H\u001a\u00020\u0003H\u0002\u001a \u0010J\u001a\u00020\u00012\u0006\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020G2\u0006\u0010N\u001a\u00020\u0003H\u0002\u001a\u0015\u0010O\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020PH\u0003¢\u0006\u0002\u0010Q\u001a\u0015\u0010R\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020SH\u0003¢\u0006\u0002\u0010T\u001a\u0015\u0010U\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020VH\u0003¢\u0006\u0002\u0010W\u001a\u0010\u0010X\u001a\u00020\u00032\u0006\u0010Y\u001a\u00020ZH\u0002¨\u0006[²\u0006\f\u0010\\\u001a\u0004\u0018\u00010]X\u008a\u0084\u0002²\u0006\n\u0010^\u001a\u00020_X\u008a\u008e\u0002²\u0006\n\u0010`\u001a\u00020ZX\u008a\u008e\u0002"}, d2 = {"MarkdownText", "", "markdown", "", "modifier", "Landroidx/compose/ui/Modifier;", "color", "Landroidx/compose/ui/graphics/Color;", "style", "Landroidx/compose/ui/text/TextStyle;", "MarkdownText-cf5BqRc", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;II)V", "BlockContent", "block", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block;", "baseStyle", "mathSpans", "", "Lcom/openminis/app/ui/markdown/MarkdownParser$MathSpan;", "BlockContent-sW7UJKQ", "(Lcom/openminis/app/ui/markdown/MarkdownParser$Block;JLandroidx/compose/ui/text/TextStyle;Ljava/util/List;Landroidx/compose/runtime/Composer;II)V", "HeadingBlock", "heading", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block$Heading;", "HeadingBlock-RPmYEkk", "(Lcom/openminis/app/ui/markdown/MarkdownParser$Block$Heading;JLandroidx/compose/runtime/Composer;I)V", "ParagraphBlock", "content", "ParagraphBlock-sW7UJKQ", "(Ljava/lang/String;JLandroidx/compose/ui/text/TextStyle;Ljava/util/List;Landroidx/compose/runtime/Composer;II)V", "CodeBlockView", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block$CodeBlock;", "(Lcom/openminis/app/ui/markdown/MarkdownParser$Block$CodeBlock;Landroidx/compose/runtime/Composer;I)V", "BlockquoteView", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block$Blockquote;", "BlockquoteView-sW7UJKQ", "(Lcom/openminis/app/ui/markdown/MarkdownParser$Block$Blockquote;JLandroidx/compose/ui/text/TextStyle;Ljava/util/List;Landroidx/compose/runtime/Composer;II)V", "BulletListView", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block$BulletList;", "BulletListView-iJQMabo", "(Lcom/openminis/app/ui/markdown/MarkdownParser$Block$BulletList;JLandroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;I)V", "NumberedListView", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block$NumberedList;", "NumberedListView-iJQMabo", "(Lcom/openminis/app/ui/markdown/MarkdownParser$Block$NumberedList;JLandroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;I)V", "TableView", "table", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block$Table;", "TableView-sW7UJKQ", "(Lcom/openminis/app/ui/markdown/MarkdownParser$Block$Table;JLandroidx/compose/ui/text/TextStyle;Ljava/util/List;Landroidx/compose/runtime/Composer;II)V", "TableCellContent", "text", "TableCellContent-3IgeMak", "(Ljava/lang/String;JLandroidx/compose/ui/text/TextStyle;Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "InlineContent", "InlineContent-sW7UJKQ", "(Ljava/lang/String;JLandroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "parseInline", "Landroidx/compose/ui/text/AnnotatedString;", "inlineCodeBg", "inlineCodeColor", "linkColor", "linkListener", "Landroidx/compose/ui/text/LinkInteractionListener;", "parseInline-yDS2shk", "(Ljava/lang/String;JLandroidx/compose/ui/text/TextStyle;JJJLandroidx/compose/ui/text/LinkInteractionListener;)Landroidx/compose/ui/text/AnnotatedString;", "inlineHtmlStyle", "Landroidx/compose/ui/text/SpanStyle;", "kind", "Lcom/openminis/app/ui/markdown/InlineHtmlTags$Kind;", "resolveMediaFile", "Ljava/io/File;", ImagesContract.URL, "filenameFromUrl", "openMediaExternally", "context", "Landroid/content/Context;", "file", "mime", "MinisImageBlock", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block$Image;", "(Lcom/openminis/app/ui/markdown/MarkdownParser$Block$Image;Landroidx/compose/runtime/Composer;I)V", "MinisVideoBlock", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block$Video;", "(Lcom/openminis/app/ui/markdown/MarkdownParser$Block$Video;Landroidx/compose/runtime/Composer;I)V", "MinisAudioBlock", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block$Audio;", "(Lcom/openminis/app/ui/markdown/MarkdownParser$Block$Audio;Landroidx/compose/runtime/Composer;I)V", "formatMs", "ms", "", "app_githubDebug", "thumbnail", "Landroid/graphics/Bitmap;", "isPlaying", "", "positionMs"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MarkdownTextKt {

    /* JADX INFO: compiled from: MarkdownText.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[MarkdownParser.Alignment.values().length];
            try {
                iArr[MarkdownParser.Alignment.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[MarkdownParser.Alignment.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[MarkdownParser.Alignment.LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[InlineHtmlTags.Kind.values().length];
            try {
                iArr2[InlineHtmlTags.Kind.BOLD.ordinal()] = 1;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr2[InlineHtmlTags.Kind.ITALIC.ordinal()] = 2;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[InlineHtmlTags.Kind.UNDERLINE.ordinal()] = 3;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr2[InlineHtmlTags.Kind.STRIKE.ordinal()] = 4;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr2[InlineHtmlTags.Kind.SUB.ordinal()] = 5;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr2[InlineHtmlTags.Kind.SUP.ordinal()] = 6;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr2[InlineHtmlTags.Kind.CODE.ordinal()] = 7;
            } catch (NoSuchFieldError e10) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BlockContent_sW7UJKQ$lambda$3(MarkdownParser.Block block, long j, TextStyle textStyle, List list, int i, int i2, Composer composer, int i3) throws Throwable {
        m11271BlockContentsW7UJKQ(block, j, textStyle, list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BlockquoteView_sW7UJKQ$lambda$22(MarkdownParser.Block.Blockquote blockquote, long j, TextStyle textStyle, List list, int i, int i2, Composer composer, int i3) throws Throwable {
        m11272BlockquoteViewsW7UJKQ(blockquote, j, textStyle, list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BulletListView_iJQMabo$lambda$25(MarkdownParser.Block.BulletList bulletList, long j, TextStyle textStyle, int i, Composer composer, int i2) throws Throwable {
        m11273BulletListViewiJQMabo(bulletList, j, textStyle, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CodeBlockView$lambda$17(MarkdownParser.Block.CodeBlock codeBlock, int i, Composer composer, int i2) {
        CodeBlockView(codeBlock, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HeadingBlock_RPmYEkk$lambda$4(MarkdownParser.Block.Heading heading, long j, int i, Composer composer, int i2) throws Throwable {
        m11274HeadingBlockRPmYEkk(heading, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InlineContent_sW7UJKQ$lambda$49(String str, long j, TextStyle textStyle, Modifier modifier, int i, int i2, Composer composer, int i3) throws Throwable {
        m11275InlineContentsW7UJKQ(str, j, textStyle, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarkdownText_cf5BqRc$lambda$2(String str, Modifier modifier, long j, TextStyle textStyle, int i, int i2, Composer composer, int i3) {
        m11276MarkdownTextcf5BqRc(str, modifier, j, textStyle, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MinisAudioBlock$lambda$106(MarkdownParser.Block.Audio audio, int i, Composer composer, int i2) throws UnsupportedEncodingException {
        MinisAudioBlock(audio, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MinisImageBlock$lambda$67(MarkdownParser.Block.Image image, int i, Composer composer, int i2) {
        MinisImageBlock(image, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MinisVideoBlock$lambda$79(MarkdownParser.Block.Video video, int i, Composer composer, int i2) throws UnsupportedEncodingException {
        MinisVideoBlock(video, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NumberedListView_iJQMabo$lambda$28(MarkdownParser.Block.NumberedList numberedList, long j, TextStyle textStyle, int i, Composer composer, int i2) throws Throwable {
        m11277NumberedListViewiJQMabo(numberedList, j, textStyle, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ParagraphBlock_sW7UJKQ$lambda$10(String str, long j, TextStyle textStyle, List list, int i, int i2, Composer composer, int i3) throws Throwable {
        m11278ParagraphBlocksW7UJKQ(str, j, textStyle, list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ParagraphBlock_sW7UJKQ$lambda$5(String str, long j, TextStyle textStyle, List list, int i, int i2, Composer composer, int i3) throws Throwable {
        m11278ParagraphBlocksW7UJKQ(str, j, textStyle, list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TableCellContent_3IgeMak$lambda$38(String str, long j, TextStyle textStyle, List list, int i, Composer composer, int i2) throws Throwable {
        m11279TableCellContent3IgeMak(str, j, textStyle, list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TableCellContent_3IgeMak$lambda$43(String str, long j, TextStyle textStyle, List list, int i, Composer composer, int i2) throws Throwable {
        m11279TableCellContent3IgeMak(str, j, textStyle, list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TableView_sW7UJKQ$lambda$37(MarkdownParser.Block.Table table, long j, TextStyle textStyle, List list, int i, int i2, Composer composer, int i3) throws Throwable {
        m11280TableViewsW7UJKQ(table, j, textStyle, list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x026a A[LOOP:0: B:103:0x0264->B:105:0x026a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:108:0x02d0  */
    /* JADX INFO: renamed from: MarkdownText-cf5BqRc, reason: not valid java name */
    public static final void m11276MarkdownTextcf5BqRc(final String markdown, Modifier modifier, long color, TextStyle style, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        long j;
        TextStyle style2;
        Modifier.Companion modifier3;
        long color2;
        Function0<ComposeUiNode> function0;
        Modifier modifier$iv$iv;
        Composer $composer2;
        Modifier modifier4;
        long color3;
        TextStyle style3;
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        Composer $composer3 = $composer.startRestartGroup(1667565932);
        ComposerKt.sourceInformation($composer3, "C(MarkdownText)P(1,2,0:c#ui.graphics.Color)93@4009L61,95@4076L198:MarkdownText.kt#vlnu6r");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(markdown) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        if (($changed & 384) == 0) {
            if ((i & 4) == 0) {
                j = color;
                int i3 = $composer3.changed(j) ? 256 : 128;
                $dirty |= i3;
            } else {
                j = color;
            }
            $dirty |= i3;
        } else {
            j = color;
        }
        if (($changed & 3072) == 0) {
            if ((i & 8) == 0) {
                style2 = style;
                int i4 = $composer3.changed(style2) ? 2048 : 1024;
                $dirty |= i4;
            } else {
                style2 = style;
            }
            $dirty |= i4;
        } else {
            style2 = style;
        }
        if (($dirty & 1171) == 1170 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier4 = modifier2;
            color3 = j;
            style3 = style2;
        } else {
            $composer3.startDefaults();
            ComposerKt.sourceInformation($composer3, "90@3905L11,91@3965L10");
            if (($changed & 1) == 0 || $composer3.getDefaultsInvalid()) {
                modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
                if ((i & 4) != 0) {
                    color2 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface();
                    $dirty &= -897;
                } else {
                    color2 = j;
                }
                if ((i & 8) != 0) {
                    $dirty &= -7169;
                    style2 = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium();
                }
            } else {
                $composer3.skipToGroupEnd();
                if ((i & 4) != 0) {
                    $dirty &= -897;
                }
                if ((i & 8) != 0) {
                    $dirty &= -7169;
                }
                modifier3 = modifier2;
                color2 = j;
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1667565932, $dirty, -1, "com.openminis.app.ui.markdown.MarkdownText (MarkdownText.kt:92)");
            }
            $composer3.startReplaceGroup(-56951052);
            ComposerKt.sourceInformation($composer3, "CC(remember):MarkdownText.kt#9igjgp");
            boolean invalid$iv = ($dirty & 14) == 4;
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = MarkdownParser.INSTANCE.parseWithMath(markdown);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MarkdownParser.ParseResult parsed = (MarkdownParser.ParseResult) it$iv;
            $composer3.endReplaceGroup();
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(4));
            int $changed$iv = (($dirty >> 3) & 14) | 48;
            Modifier modifier$iv = modifier3;
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, (($changed$iv >> 3) & 14) | (($changed$iv >> 3) & 112));
            int $changed$iv$iv = ($changed$iv << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            Modifier modifier5 = modifier3;
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function0 = constructor;
                $composer3.createNode(function0);
            } else {
                function0 = constructor;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                modifier$iv$iv = modifier$iv;
            } else {
                modifier$iv$iv = modifier$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i6 = (($changed$iv >> 6) & 112) | 6;
                $composer2 = $composer3;
                ComposerKt.sourceInformationMarkerStart($composer2, 1634571717, "C:MarkdownText.kt#vlnu6r");
                $composer2.startReplaceGroup(-1886934530);
                ComposerKt.sourceInformation($composer2, "*97@4207L51");
                for (MarkdownParser.Block block : parsed.getBlocks()) {
                    Composer $composer4 = $composer2;
                    m11271BlockContentsW7UJKQ(block, color2, style2, parsed.getMathSpans(), $composer4, (($dirty >> 3) & 112) | (($dirty >> 3) & 896), 0);
                    materialized$iv$iv = materialized$iv$iv;
                    parsed = parsed;
                    localMap$iv$iv = localMap$iv$iv;
                    $composer2 = $composer4;
                    measurePolicy$iv = measurePolicy$iv;
                    horizontalAlignment$iv = horizontalAlignment$iv;
                }
                Composer $composer5 = $composer2;
                $composer5.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier4 = modifier5;
                color3 = color2;
                style3 = style2;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i8 = (($changed$iv >> 6) & 112) | 6;
            $composer2 = $composer3;
            ComposerKt.sourceInformationMarkerStart($composer2, 1634571717, "C:MarkdownText.kt#vlnu6r");
            $composer2.startReplaceGroup(-1886934530);
            ComposerKt.sourceInformation($composer2, "*97@4207L51");
            while (r2.hasNext()) {
                Composer $composer6 = $composer2;
                m11271BlockContentsW7UJKQ(block, color2, style2, parsed.getMathSpans(), $composer6, (($dirty >> 3) & 112) | (($dirty >> 3) & 896), 0);
                materialized$iv$iv = materialized$iv$iv;
                parsed = parsed;
                localMap$iv$iv = localMap$iv$iv;
                $composer2 = $composer6;
                measurePolicy$iv = measurePolicy$iv;
                horizontalAlignment$iv = horizontalAlignment$iv;
            }
            Composer $composer7 = $composer2;
            $composer7.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer7);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier5;
            color3 = color2;
            style3 = style2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier6 = modifier4;
            final long j2 = color3;
            final TextStyle textStyle = style3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.markdown.MarkdownTextKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MarkdownTextKt.MarkdownText_cf5BqRc$lambda$2(markdown, modifier6, j2, textStyle, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: BlockContent-sW7UJKQ, reason: not valid java name */
    private static final void m11271BlockContentsW7UJKQ(final MarkdownParser.Block block, final long color, final TextStyle baseStyle, List<MarkdownParser.MathSpan> list, Composer $composer, final int $changed, final int i) throws Throwable {
        List<MarkdownParser.MathSpan> list2;
        List<MarkdownParser.MathSpan> listEmptyList;
        Composer $composer2 = $composer.startRestartGroup(-670855035);
        ComposerKt.sourceInformation($composer2, "C(BlockContent)P(1,2:c#ui.graphics.Color):MarkdownText.kt#vlnu6r");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(block) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(color) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(baseStyle) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
            list2 = list;
        } else if (($changed & 3072) == 0) {
            list2 = list;
            $dirty |= $composer2.changedInstance(list2) ? 2048 : 1024;
        } else {
            list2 = list;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            listEmptyList = list2;
        } else {
            listEmptyList = i2 != 0 ? CollectionsKt.emptyList() : list2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-670855035, $dirty2, -1, "com.openminis.app.ui.markdown.BlockContent (MarkdownText.kt:108)");
            }
            Log.d("MdRender", "BlockContent: " + Reflection.getOrCreateKotlinClass(block.getClass()).getSimpleName());
            if (block instanceof MarkdownParser.Block.Heading) {
                $composer2.startReplaceGroup(-213482271);
                ComposerKt.sourceInformation($composer2, "111@4598L26");
                m11274HeadingBlockRPmYEkk((MarkdownParser.Block.Heading) block, color, $composer2, $dirty2 & 112);
                $composer2.endReplaceGroup();
            } else if (block instanceof MarkdownParser.Block.Paragraph) {
                $composer2.startReplaceGroup(-213479935);
                ComposerKt.sourceInformation($composer2, "112@4670L58");
                m11278ParagraphBlocksW7UJKQ(((MarkdownParser.Block.Paragraph) block).getContent(), color, baseStyle, listEmptyList, $composer2, ($dirty2 & 112) | ($dirty2 & 896) | ($dirty2 & 7168), 0);
                $composer2.endReplaceGroup();
            } else if (block instanceof MarkdownParser.Block.CodeBlock) {
                $composer2.startReplaceGroup(-213476645);
                ComposerKt.sourceInformation($composer2, "113@4774L20");
                CodeBlockView((MarkdownParser.Block.CodeBlock) block, $composer2, 0);
                $composer2.endReplaceGroup();
            } else if (block instanceof MarkdownParser.Block.Blockquote) {
                $composer2.startReplaceGroup(-213474471);
                ComposerKt.sourceInformation($composer2, "114@4841L50");
                m11272BlockquoteViewsW7UJKQ((MarkdownParser.Block.Blockquote) block, color, baseStyle, listEmptyList, $composer2, ($dirty2 & 112) | ($dirty2 & 896) | ($dirty2 & 7168), 0);
                $composer2.endReplaceGroup();
            } else if (block instanceof MarkdownParser.Block.BulletList) {
                $composer2.startReplaceGroup(-213471378);
                ComposerKt.sourceInformation($composer2, "115@4938L39");
                m11273BulletListViewiJQMabo((MarkdownParser.Block.BulletList) block, color, baseStyle, $composer2, ($dirty2 & 112) | ($dirty2 & 896));
                $composer2.endReplaceGroup();
            } else if (block instanceof MarkdownParser.Block.NumberedList) {
                $composer2.startReplaceGroup(-213468560);
                ComposerKt.sourceInformation($composer2, "116@5026L41");
                m11277NumberedListViewiJQMabo((MarkdownParser.Block.NumberedList) block, color, baseStyle, $composer2, ($dirty2 & 112) | ($dirty2 & 896));
                $composer2.endReplaceGroup();
            } else if (block instanceof MarkdownParser.Block.Table) {
                $composer2.startReplaceGroup(-213465900);
                ComposerKt.sourceInformation($composer2, "117@5109L45");
                m11280TableViewsW7UJKQ((MarkdownParser.Block.Table) block, color, baseStyle, listEmptyList, $composer2, ($dirty2 & 112) | ($dirty2 & 896) | ($dirty2 & 7168), 0);
                $composer2.endReplaceGroup();
            } else if (block instanceof MarkdownParser.Block.MathBlock) {
                $composer2.startReplaceGroup(-213462999);
                ComposerKt.sourceInformation($composer2, "118@5200L34");
                KaTeXViewKt.MathBlockView(((MarkdownParser.Block.MathBlock) block).getLatex(), null, $composer2, 0, 2);
                $composer2.endReplaceGroup();
            } else if (block instanceof MarkdownParser.Block.ThematicBreak) {
                $composer2.startReplaceGroup(-213460213);
                ComposerKt.sourceInformation($composer2, "119@5284L132");
                DividerKt.m2604HorizontalDivider9IZ8Weo(PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(4), 1, null), 0.0f, Color.m5201copywmQWz5c(color, (14 & 1) != 0 ? Color.m5205getAlphaimpl(color) : 0.3f, (14 & 2) != 0 ? Color.m5209getRedimpl(color) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(color) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(color) : 0.0f), $composer2, 6, 2);
                $composer2.endReplaceGroup();
            } else if (block instanceof MarkdownParser.Block.Image) {
                $composer2.startReplaceGroup(-213454755);
                ComposerKt.sourceInformation($composer2, "123@5458L22");
                MinisImageBlock((MarkdownParser.Block.Image) block, $composer2, 0);
                $composer2.endReplaceGroup();
            } else if (block instanceof MarkdownParser.Block.Video) {
                $composer2.startReplaceGroup(-213452707);
                ComposerKt.sourceInformation($composer2, "124@5522L22");
                MinisVideoBlock((MarkdownParser.Block.Video) block, $composer2, 0);
                $composer2.endReplaceGroup();
            } else {
                if (!(block instanceof MarkdownParser.Block.Audio)) {
                    $composer2.startReplaceGroup(-213483079);
                    $composer2.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                $composer2.startReplaceGroup(-213450659);
                ComposerKt.sourceInformation($composer2, "125@5586L22");
                MinisAudioBlock((MarkdownParser.Block.Audio) block, $composer2, 0);
                $composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final List<MarkdownParser.MathSpan> list3 = listEmptyList;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.markdown.MarkdownTextKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MarkdownTextKt.BlockContent_sW7UJKQ$lambda$3(block, color, baseStyle, list3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: HeadingBlock-RPmYEkk, reason: not valid java name */
    private static final void m11274HeadingBlockRPmYEkk(final MarkdownParser.Block.Heading heading, final long color, Composer $composer, final int $changed) throws Throwable {
        Pair pair;
        Composer $composer2 = $composer.startRestartGroup(-1826700941);
        ComposerKt.sourceInformation($composer2, "C(HeadingBlock)P(1,0:c#ui.graphics.Color)141@6037L148:MarkdownText.kt#vlnu6r");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(heading) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(color) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1826700941, $dirty2, -1, "com.openminis.app.ui.markdown.HeadingBlock (MarkdownText.kt:132)");
            }
            switch (heading.getLevel()) {
                case 1:
                    pair = TuplesKt.to(TextUnit.m8130boximpl(TextUnitKt.getSp(24)), FontWeight.INSTANCE.getBold());
                    break;
                case 2:
                    pair = TuplesKt.to(TextUnit.m8130boximpl(TextUnitKt.getSp(20)), FontWeight.INSTANCE.getBold());
                    break;
                case 3:
                    pair = TuplesKt.to(TextUnit.m8130boximpl(TextUnitKt.getSp(18)), FontWeight.INSTANCE.getSemiBold());
                    break;
                case 4:
                    pair = TuplesKt.to(TextUnit.m8130boximpl(TextUnitKt.getSp(16)), FontWeight.INSTANCE.getSemiBold());
                    break;
                case 5:
                    pair = TuplesKt.to(TextUnit.m8130boximpl(TextUnitKt.getSp(15)), FontWeight.INSTANCE.getMedium());
                    break;
                default:
                    pair = TuplesKt.to(TextUnit.m8130boximpl(TextUnitKt.getSp(14)), FontWeight.INSTANCE.getMedium());
                    break;
            }
            long fontSize = ((TextUnit) pair.component1()).getPackedValue();
            FontWeight fontWeight = (FontWeight) pair.component2();
            m11275InlineContentsW7UJKQ(heading.getContent(), color, new TextStyle(0L, fontSize, fontWeight, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (DefaultConstructorMarker) null), null, $composer2, $dirty2 & 112, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.markdown.MarkdownTextKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MarkdownTextKt.HeadingBlock_RPmYEkk$lambda$4(heading, color, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: ParagraphBlock-sW7UJKQ, reason: not valid java name */
    private static final void m11278ParagraphBlocksW7UJKQ(final String content, final long color, final TextStyle style, List<MarkdownParser.MathSpan> list, Composer $composer, final int $changed, final int i) throws Throwable {
        List<MarkdownParser.MathSpan> list2;
        Function0<ComposeUiNode> function0;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(866873080);
        ComposerKt.sourceInformation($composer3, "C(ParagraphBlock)P(1,0:c#ui.graphics.Color,3)174@7362L64,175@7443L56,176@7504L896:MarkdownText.kt#vlnu6r");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(content) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(color) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(style) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
            list2 = list;
        } else if (($changed & 3072) == 0) {
            list2 = list;
            $dirty |= $composer3.changedInstance(list2) ? 2048 : 1024;
        } else {
            list2 = list;
        }
        if (($dirty & 1171) == 1170 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
        } else {
            List<MarkdownParser.MathSpan> listEmptyList = i2 != 0 ? CollectionsKt.emptyList() : list2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(866873080, $dirty, -1, "com.openminis.app.ui.markdown.ParagraphBlock (MarkdownText.kt:156)");
            }
            $composer3.startReplaceGroup(1537149447);
            ComposerKt.sourceInformation($composer3, "159@6512L59");
            if (listEmptyList.isEmpty() || !StringsKt.contains$default((CharSequence) content, (char) 65532, false, 2, (Object) null)) {
                final List<MarkdownParser.MathSpan> list3 = listEmptyList;
                m11275InlineContentsW7UJKQ(content, color, style, null, $composer3, ($dirty & 14) | ($dirty & 112) | ($dirty & 896), 8);
                $composer3.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.markdown.MarkdownTextKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MarkdownTextKt.ParagraphBlock_sW7UJKQ$lambda$5(content, color, style, list3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1537178522);
            ComposerKt.sourceInformation($composer3, "CC(remember):MarkdownText.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(listEmptyList);
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Iterable $this$associateBy$iv = listEmptyList;
                int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
                Map destination$iv$iv = new LinkedHashMap(capacity$iv);
                for (Object element$iv$iv : $this$associateBy$iv) {
                    int capacity$iv2 = capacity$iv;
                    MarkdownParser.MathSpan it = (MarkdownParser.MathSpan) element$iv$iv;
                    destination$iv$iv.put(it.getPlaceholder(), element$iv$iv);
                    capacity$iv = capacity$iv2;
                    it$iv = it$iv;
                }
                $composer3.updateRememberedValue(destination$iv$iv);
                it$iv = destination$iv$iv;
            }
            Map byPlaceholder = (Map) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1537181106);
            ComposerKt.sourceInformation($composer3, "CC(remember):MarkdownText.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Regex("\\uFFFCMATH(\\d+)\\uFFFC");
                $composer3.updateRememberedValue(value$iv);
                it$iv2 = value$iv;
            }
            Regex regex = (Regex) it$iv2;
            $composer3.endReplaceGroup();
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(2));
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv = (48 << 3) & 112;
            Modifier modifier$iv$iv = modifier$iv;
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
                function0 = constructor;
                $composer3.createNode(function0);
            } else {
                function0 = constructor;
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
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i4 = ((48 >> 6) & 112) | 6;
            Alignment.Horizontal horizontalAlignment$iv2 = horizontalAlignment$iv;
            Composer $composer4 = $composer3;
            ComposerKt.sourceInformationMarkerStart($composer4, -1975160237, "C:MarkdownText.kt#vlnu6r");
            $composer4.startReplaceGroup(-1726282341);
            ComposerKt.sourceInformation($composer4, "");
            Iterator it2 = Regex.findAll$default(regex, content, 0, 2, null).iterator();
            int cursor = 0;
            while (it2.hasNext()) {
                MatchResult match = (MatchResult) it2.next();
                regex = regex;
                $composer4.startReplaceGroup(-1975108499);
                ComposerKt.sourceInformation($composer4, "187@8064L56");
                MarkdownParser.MathSpan span = (MarkdownParser.MathSpan) byPlaceholder.get(match.getValue());
                if (span == null) {
                    $composer4.endReplaceGroup();
                } else {
                    Map byPlaceholder2 = byPlaceholder;
                    $composer4.startReplaceGroup(-1726279007);
                    ComposerKt.sourceInformation($composer4, "183@7881L59");
                    if (match.getRange().getFirst() > cursor) {
                        String segment = content.substring(cursor, match.getRange().getFirst());
                        Intrinsics.checkNotNullExpressionValue(segment, "substring(...)");
                        if (StringsKt.isBlank(segment)) {
                            $composer2 = $composer4;
                        } else {
                            $composer2 = $composer4;
                            m11275InlineContentsW7UJKQ(segment, color, style, null, $composer2, ($dirty & 112) | ($dirty & 896), 8);
                        }
                    } else {
                        $composer2 = $composer4;
                    }
                    $composer2.endReplaceGroup();
                    KaTeXViewKt.KaTeXRenderView(span.getLatex(), false, null, $composer2, 48, 4);
                    cursor = match.getRange().getLast() + 1;
                    $composer2.endReplaceGroup();
                    $composer4 = $composer2;
                    byPlaceholder = byPlaceholder2;
                    it2 = it2;
                    materialized$iv$iv = materialized$iv$iv;
                    modifier$iv$iv = modifier$iv$iv;
                    localMap$iv$iv = localMap$iv$iv;
                    measurePolicy$iv = measurePolicy$iv;
                    horizontalAlignment$iv2 = horizontalAlignment$iv2;
                }
            }
            Composer $composer5 = $composer4;
            $composer5.endReplaceGroup();
            $composer5.startReplaceGroup(-1726263922);
            ComposerKt.sourceInformation($composer5, "193@8314L56");
            if (cursor < content.length()) {
                String tail = content.substring(cursor);
                Intrinsics.checkNotNullExpressionValue(tail, "substring(...)");
                if (!StringsKt.isBlank(tail)) {
                    m11275InlineContentsW7UJKQ(tail, color, style, null, $composer5, ($dirty & 112) | ($dirty & 896), 8);
                }
            }
            $composer5.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            list2 = listEmptyList;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            final List<MarkdownParser.MathSpan> list4 = list2;
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.markdown.MarkdownTextKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MarkdownTextKt.ParagraphBlock_sW7UJKQ$lambda$10(content, color, style, list4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0245  */
    /* JADX WARN: Code duplicated, block: B:38:0x0251  */
    /* JADX WARN: Code duplicated, block: B:39:0x0257  */
    /* JADX WARN: Code duplicated, block: B:50:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:51:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:53:0x0300  */
    /* JADX WARN: Code duplicated, block: B:56:0x0361  */
    /* JADX WARN: Code duplicated, block: B:57:0x0363  */
    /* JADX WARN: Code duplicated, block: B:68:0x0467  */
    /* JADX WARN: Code duplicated, block: B:71:0x0473  */
    /* JADX WARN: Code duplicated, block: B:72:0x0477  */
    /* JADX WARN: Code duplicated, block: B:83:0x05d3  */
    private static final void CodeBlockView(final MarkdownParser.Block.CodeBlock block, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        MeasurePolicy measurePolicy$iv;
        CompositionLocalMap localMap$iv$iv;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function1;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        String language;
        boolean z;
        boolean z2;
        boolean invalid$iv;
        Object it$iv;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        Composer $composer2 = $composer.startRestartGroup(-1305782632);
        ComposerKt.sourceInformation($composer2, "C(CodeBlockView)203@8535L7,205@8632L11,207@8673L1984:MarkdownText.kt#vlnu6r");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(block) ? 4 : 2;
        }
        if (($dirty & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1305782632, $dirty, -1, "com.openminis.app.ui.markdown.CodeBlockView (MarkdownText.kt:202)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context context = (Context) objConsume;
            long codeColor = ColorKt.Color(4283353520L);
            long bgColor = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceContainerHighest();
            Modifier modifier$iv = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8))), bgColor, null, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function0 = constructor3;
                $composer2.createNode(function0);
            } else {
                function0 = constructor3;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                measurePolicy$iv = measurePolicy$iv2;
                localMap$iv$iv = localMap$iv$iv2;
            } else {
                measurePolicy$iv = measurePolicy$iv2;
                localMap$iv$iv = localMap$iv$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i2 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1549387826, "C214@8883L1180,247@10251L21,243@10108L543:MarkdownText.kt#vlnu6r");
                Modifier modifier$iv2 = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(4));
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getSpaceBetween();
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                int $changed$iv$iv2 = (438 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i4 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -559245633, "C223@9263L10,224@9324L11,221@9161L206,227@9418L215,226@9380L673:MarkdownText.kt#vlnu6r");
                language = block.getLanguage();
                if (language.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    language = "code";
                }
                TextKt.m3225Text4IGK_g(language, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), $composer2, 0, 0, 65530);
                $composer2.startReplaceGroup(1921630015);
                ComposerKt.sourceInformation($composer2, "CC(remember):MarkdownText.kt#9igjgp");
                boolean zChangedInstance = $composer2.changedInstance(context);
                if (($dirty & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv = zChangedInstance | z2;
                it$iv = $composer2.rememberedValue();
                if (!invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.markdown.MarkdownTextKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MarkdownTextKt.CodeBlockView$lambda$16$lambda$14$lambda$13$lambda$12(context, block);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer2.endReplaceGroup();
                IconButtonKt.IconButton((Function0) it$iv, SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(28)), false, null, null, ComposableSingletons$MarkdownTextKt.INSTANCE.m11260getLambda1$app_githubDebug(), $composer2, 196656, 28);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                Modifier modifier$iv3 = PaddingKt.m836paddingVpY3zN4(ScrollKt.horizontalScroll$default(SizeKt.m875heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(400), 1, null), ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, null, false, 14, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(8));
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv3 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i6 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -558074205, "C250@10361L280:MarkdownText.kt#vlnu6r");
                TextKt.m3225Text4IGK_g(block.getCode(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(codeColor, TextUnitKt.getSp(13), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.INSTANCE.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(18), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646108, (DefaultConstructorMarker) null), $composer2, 0, 0, 65534);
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
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i8 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1549387826, "C214@8883L1180,247@10251L21,243@10108L543:MarkdownText.kt#vlnu6r");
            Modifier modifier$iv4 = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(4));
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            int $changed$iv$iv4 = (438 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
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
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash4);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
            int i9 = ($changed$iv$iv$iv4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            int i10 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -559245633, "C223@9263L10,224@9324L11,221@9161L206,227@9418L215,226@9380L673:MarkdownText.kt#vlnu6r");
            language = block.getLanguage();
            if (language.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                language = "code";
            }
            TextKt.m3225Text4IGK_g(language, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), $composer2, 0, 0, 65530);
            $composer2.startReplaceGroup(1921630015);
            ComposerKt.sourceInformation($composer2, "CC(remember):MarkdownText.kt#9igjgp");
            boolean zChangedInstance2 = $composer2.changedInstance(context);
            if (($dirty & 14) == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            invalid$iv = zChangedInstance2 | z2;
            it$iv = $composer2.rememberedValue();
            if (!invalid$iv) {
            }
            Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.markdown.MarkdownTextKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MarkdownTextKt.CodeBlockView$lambda$16$lambda$14$lambda$13$lambda$12(context, block);
                }
            };
            $composer2.updateRememberedValue(value$iv2);
            it$iv = value$iv2;
            $composer2.endReplaceGroup();
            IconButtonKt.IconButton((Function0) it$iv, SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(28)), false, null, null, ComposableSingletons$MarkdownTextKt.INSTANCE.m11260getLambda1$app_githubDebug(), $composer2, 196656, 28);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Modifier modifier$iv5 = PaddingKt.m836paddingVpY3zN4(ScrollKt.horizontalScroll$default(SizeKt.m875heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(400), 1, null), ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, null, false, 14, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv5 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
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
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash5);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
            int i11 = ($changed$iv$iv$iv5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i12 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -558074205, "C250@10361L280:MarkdownText.kt#vlnu6r");
            TextKt.m3225Text4IGK_g(block.getCode(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(codeColor, TextUnitKt.getSp(13), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.INSTANCE.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(18), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646108, (DefaultConstructorMarker) null), $composer2, 0, 0, 65534);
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
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.markdown.MarkdownTextKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MarkdownTextKt.CodeBlockView$lambda$17(block, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CodeBlockView$lambda$16$lambda$14$lambda$13$lambda$12(Context $context, MarkdownParser.Block.CodeBlock $block) {
        Object systemService = $context.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ClipboardManager clipboard = (ClipboardManager) systemService;
        clipboard.setPrimaryClip(ClipData.newPlainText("code", $block.getCode()));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x026b  */
    /* JADX WARN: Code duplicated, block: B:74:0x0277  */
    /* JADX WARN: Code duplicated, block: B:75:0x027d  */
    /* JADX WARN: Code duplicated, block: B:87:0x0334 A[LOOP:0: B:85:0x032e->B:87:0x0334, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:90:0x03ba  */
    /* JADX INFO: renamed from: BlockquoteView-sW7UJKQ, reason: not valid java name */
    private static final void m11272BlockquoteViewsW7UJKQ(final MarkdownParser.Block.Blockquote block, final long color, final TextStyle baseStyle, List<MarkdownParser.MathSpan> list, Composer $composer, final int $changed, final int i) throws Throwable {
        List<MarkdownParser.MathSpan> list2;
        CompositionLocalMap localMap$iv$iv;
        Composer $composer2;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        int $changed$iv$iv$iv;
        MeasurePolicy measurePolicy$iv;
        Function0<ComposeUiNode> function0;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        Composer $composer3;
        long quotedColor;
        Iterator<MarkdownParser.Block> it;
        List<MarkdownParser.MathSpan> list3;
        Composer $composer4 = $composer.startRestartGroup(-680229297);
        ComposerKt.sourceInformation($composer4, "C(BlockquoteView)P(1,2:c#ui.graphics.Color)280@11313L231,277@11228L779:MarkdownText.kt#vlnu6r");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer4.changedInstance(block) ? 4 : 2;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer4.changed(baseStyle) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
            list2 = list;
        } else if (($changed & 3072) == 0) {
            list2 = list;
            $dirty |= $composer4.changedInstance(list2) ? 2048 : 1024;
        } else {
            list2 = list;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1155) == 1154 && $composer4.getSkipping()) {
            $composer4.skipToGroupEnd();
            list3 = list2;
        } else {
            List<MarkdownParser.MathSpan> listEmptyList = i2 != 0 ? CollectionsKt.emptyList() : list2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-680229297, $dirty2, -1, "com.openminis.app.ui.markdown.BlockquoteView (MarkdownText.kt:271)");
            }
            final long barColor = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            $composer4.startReplaceGroup(419820150);
            ComposerKt.sourceInformation($composer4, "CC(remember):MarkdownText.kt#9igjgp");
            boolean invalid$iv = $composer4.changed(barColor);
            Object it$iv = $composer4.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.markdown.MarkdownTextKt$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MarkdownTextKt.BlockquoteView_sW7UJKQ$lambda$19$lambda$18(barColor, (DrawScope) obj);
                    }
                };
                $composer4.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer4.endReplaceGroup();
            Modifier modifier$iv = PaddingKt.m839paddingqDBjuR0$default(DrawModifierKt.drawBehind(modifierFillMaxWidth$default, (Function1) it$iv), Dp.m7946constructorimpl(12), 0.0f, 0.0f, 0.0f, 14, null);
            ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            boolean propagateMinConstraints$iv = false;
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            Modifier modifier$iv$iv = modifier$iv;
            ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifier$iv$iv);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                $composer4.createNode(constructor2);
            } else {
                $composer4.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer4);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                localMap$iv$iv = localMap$iv$iv2;
            } else {
                localMap$iv$iv = localMap$iv$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i4 = ((0 >> 6) & 112) | 6;
                $composer2 = $composer4;
                ComposerKt.sourceInformationMarkerStart($composer2, -2124505630, "C289@11598L403:MarkdownText.kt#vlnu6r");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(4));
                ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier modifier$iv$iv2 = Modifier.INSTANCE;
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv2 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                $changed$iv$iv$iv = (($changed$iv$iv2 << 6) & 896) | 6;
                measurePolicy$iv = measurePolicy$iv2;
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
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i6 = ((48 >> 6) & 112) | 6;
                $composer3 = $composer2;
                ComposerKt.sourceInformationMarkerStart($composer3, -1967196965, "C292@11836L11:MarkdownText.kt#vlnu6r");
                quotedColor = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                $composer3.startReplaceGroup(-1448929025);
                ComposerKt.sourceInformation($composer3, "*294@11923L54");
                it = block.getBlocks().iterator();
                while (it.hasNext()) {
                    MarkdownParser.Block inner = it.next();
                    int $changed$iv$iv$iv3 = $changed$iv$iv$iv;
                    int $changed$iv$iv$iv4 = $dirty2 & 7168;
                    Composer $composer5 = $composer3;
                    m11271BlockContentsW7UJKQ(inner, quotedColor, baseStyle, listEmptyList, $composer5, ($dirty2 & 896) | $changed$iv$iv$iv4, 0);
                    $composer2 = $composer2;
                    it = it;
                    measurePolicy$iv = measurePolicy$iv;
                    modifier$iv$iv = modifier$iv$iv;
                    $composer3 = $composer5;
                    propagateMinConstraints$iv = propagateMinConstraints$iv;
                    contentAlignment$iv = contentAlignment$iv;
                    localMap$iv$iv = localMap$iv$iv;
                    $changed$iv$iv$iv = $changed$iv$iv$iv3;
                }
                Composer $composer6 = $composer3;
                Composer $composer7 = $composer2;
                $composer6.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer6);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer7.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                list3 = listEmptyList;
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i8 = ((0 >> 6) & 112) | 6;
            $composer2 = $composer4;
            ComposerKt.sourceInformationMarkerStart($composer2, -2124505630, "C289@11598L403:MarkdownText.kt#vlnu6r");
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(4));
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv$iv3 = Modifier.INSTANCE;
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv3 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv3);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            $changed$iv$iv$iv = (($changed$iv$iv3 << 6) & 896) | 6;
            measurePolicy$iv = measurePolicy$iv2;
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
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
            int i9 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i10 = ((48 >> 6) & 112) | 6;
            $composer3 = $composer2;
            ComposerKt.sourceInformationMarkerStart($composer3, -1967196965, "C292@11836L11:MarkdownText.kt#vlnu6r");
            quotedColor = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
            $composer3.startReplaceGroup(-1448929025);
            ComposerKt.sourceInformation($composer3, "*294@11923L54");
            it = block.getBlocks().iterator();
            while (it.hasNext()) {
                MarkdownParser.Block inner2 = it.next();
                int $changed$iv$iv$iv5 = $changed$iv$iv$iv;
                int $changed$iv$iv$iv6 = $dirty2 & 7168;
                Composer $composer8 = $composer3;
                m11271BlockContentsW7UJKQ(inner2, quotedColor, baseStyle, listEmptyList, $composer8, ($dirty2 & 896) | $changed$iv$iv$iv6, 0);
                $composer2 = $composer2;
                it = it;
                measurePolicy$iv = measurePolicy$iv;
                modifier$iv$iv = modifier$iv$iv;
                $composer3 = $composer8;
                propagateMinConstraints$iv = propagateMinConstraints$iv;
                contentAlignment$iv = contentAlignment$iv;
                localMap$iv$iv = localMap$iv$iv;
                $changed$iv$iv$iv = $changed$iv$iv$iv5;
            }
            Composer $composer9 = $composer3;
            Composer $composer10 = $composer2;
            $composer9.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer9);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer10.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer10);
            ComposerKt.sourceInformationMarkerEnd($composer10);
            ComposerKt.sourceInformationMarkerEnd($composer10);
            ComposerKt.sourceInformationMarkerEnd($composer10);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            list3 = listEmptyList;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer4.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final List<MarkdownParser.MathSpan> list4 = list3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.markdown.MarkdownTextKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MarkdownTextKt.BlockquoteView_sW7UJKQ$lambda$22(block, color, baseStyle, list4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BlockquoteView_sW7UJKQ$lambda$19$lambda$18(long $barColor, DrawScope drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        long v1$iv$iv = Float.floatToRawIntBits(0.0f);
        long v2$iv$iv = Float.floatToRawIntBits(0.0f);
        long jM4951constructorimpl = Offset.m4951constructorimpl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
        float width$iv = drawBehind.mo422toPx0680j_4(Dp.m7946constructorimpl(3));
        long arg0$iv = drawBehind.mo5782getSizeNHjbRc();
        int bits$iv$iv$iv = (int) (arg0$iv & 4294967295L);
        float height$iv = Float.intBitsToFloat(bits$iv$iv$iv);
        long v1$iv$iv2 = Float.floatToRawIntBits(width$iv);
        long v2$iv$iv2 = Float.floatToRawIntBits(height$iv);
        DrawScope.m5776drawRectnJ9OG0$default(drawBehind, $barColor, jM4951constructorimpl, Size.m5019constructorimpl((v1$iv$iv2 << 32) | (4294967295L & v2$iv$iv2)), 0.0f, null, null, 0, 120, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: BulletListView-iJQMabo, reason: not valid java name */
    private static final void m11273BulletListViewiJQMabo(final MarkdownParser.Block.BulletList block, final long color, final TextStyle baseStyle, Composer $composer, final int $changed) throws Throwable {
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        Composer $composer2 = $composer.startRestartGroup(1684099597);
        ComposerKt.sourceInformation($composer2, "C(BulletListView)P(1,2:c#ui.graphics.Color)308@12169L1217:MarkdownText.kt#vlnu6r");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(block) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(color) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(baseStyle) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1684099597, $dirty2, -1, "com.openminis.app.ui.markdown.BulletListView (MarkdownText.kt:307)");
            }
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(2));
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv = (48 << 3) & 112;
            String str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Alignment.Horizontal horizontalAlignment$iv2 = horizontalAlignment$iv;
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            Modifier modifier$iv$iv = modifier$iv;
            String str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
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
            int i2 = 0;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int i3 = ((48 >> 6) & 112) | 6;
            ColumnScope $this$BulletListView_iJQMabo_u24lambda_u2424 = ColumnScopeInstance.INSTANCE;
            Composer $composer3 = $composer2;
            ComposerKt.sourceInformationMarkerStart($composer3, -1255921268, "C:MarkdownText.kt#vlnu6r");
            $composer3.startReplaceGroup(375128407);
            ComposerKt.sourceInformation($composer3, "*310@12276L1094");
            Iterator<MarkdownParser.ListItem> it = block.getItems().iterator();
            while (it.hasNext()) {
                MarkdownParser.ListItem item = it.next();
                Iterator<MarkdownParser.ListItem> it2 = it;
                int i4 = i2;
                ColumnScope $this$BulletListView_iJQMabo_u24lambda_u2425 = $this$BulletListView_iJQMabo_u24lambda_u2424;
                Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv2 = (6 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, str);
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                MeasurePolicy measurePolicy = measurePolicy$iv;
                Modifier modifier = materialized$iv$iv;
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str2);
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function1 = constructor2;
                    $composer3.createNode(function1);
                } else {
                    function1 = constructor2;
                    $composer3.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                Function0<ComposeUiNode> function2 = function0;
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                Composer $composer$iv = $composer3;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i6 = ((6 >> 6) & 112) | 6;
                RowScope $this$BulletListView_iJQMabo_u24lambda_u2424_u24lambda_u2423 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 672062183, "C330@13157L199:MarkdownText.kt#vlnu6r");
                if (item.getChecked() != null) {
                    $composer$iv.startReplaceGroup(672072536);
                    ComposerKt.sourceInformation($composer$iv, "313@12420L446");
                    IconKt.m2682Iconww6aTOc(item.getChecked().booleanValue() ? CheckBoxKt.getCheckBox(Icons.INSTANCE.getDefault()) : CheckBoxOutlineBlankKt.getCheckBoxOutlineBlank(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m892width3ABfNKs(SizeKt.m873height3ABfNKs(PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(2), Dp.m7946constructorimpl(4), 0.0f, 9, null), Dp.m7946constructorimpl(18)), Dp.m7946constructorimpl(18)), Color.m5201copywmQWz5c(color, (14 & 1) != 0 ? Color.m5205getAlphaimpl(color) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(color) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(color) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(color) : 0.0f), $composer$iv, 48, 0);
                    $composer$iv.endReplaceGroup();
                } else {
                    $composer$iv.startReplaceGroup(672589802);
                    ComposerKt.sourceInformation($composer$iv, "323@12912L210");
                    TextKt.m3225Text4IGK_g("•", PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dp.m7946constructorimpl(8), 0.0f, 11, null), color, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, baseStyle, $composer$iv, (($dirty2 << 3) & 896) | 54, ($dirty2 << 12) & 3670016, 65528);
                    $composer$iv.endReplaceGroup();
                }
                m11275InlineContentsW7UJKQ(item.getContent(), color, baseStyle, RowScope.weight$default($this$BulletListView_iJQMabo_u24lambda_u2424_u24lambda_u2423, Modifier.INSTANCE, 1.0f, false, 2, null), $composer$iv, ($dirty2 & 112) | ($dirty2 & 896), 0);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                it = it2;
                i2 = i4;
                $this$BulletListView_iJQMabo_u24lambda_u2424 = $this$BulletListView_iJQMabo_u24lambda_u2425;
                localMap$iv$iv = localMap$iv$iv;
                function0 = function2;
                str = str;
                $composer3 = $composer3;
                modifier$iv$iv = modifier$iv$iv;
                str2 = str2;
                measurePolicy$iv = measurePolicy;
                horizontalAlignment$iv2 = horizontalAlignment$iv2;
                materialized$iv$iv = modifier;
            }
            Composer $composer4 = $composer3;
            $composer4.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer4);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.markdown.MarkdownTextKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MarkdownTextKt.BulletListView_iJQMabo$lambda$25(block, color, baseStyle, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: NumberedListView-iJQMabo, reason: not valid java name */
    private static final void m11277NumberedListViewiJQMabo(final MarkdownParser.Block.NumberedList block, final long color, final TextStyle baseStyle, Composer $composer, final int $changed) throws Throwable {
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        Composer $composer2 = $composer.startRestartGroup(897178893);
        ComposerKt.sourceInformation($composer2, "C(NumberedListView)P(1,2:c#ui.graphics.Color)349@13554L650:MarkdownText.kt#vlnu6r");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(block) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(color) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(baseStyle) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(897178893, $dirty2, -1, "com.openminis.app.ui.markdown.NumberedListView (MarkdownText.kt:348)");
            }
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(2));
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv = (48 << 3) & 112;
            String str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            Modifier modifier$iv$iv = modifier$iv;
            String str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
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
            int i2 = 0;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int $changed2 = ((48 >> 6) & 112) | 6;
            Function0<ComposeUiNode> function2 = function0;
            Composer $composer3 = $composer2;
            ComposerKt.sourceInformationMarkerStart($composer3, -101970147, "C:MarkdownText.kt#vlnu6r");
            $composer3.startReplaceGroup(1797825958);
            ComposerKt.sourceInformation($composer3, "*351@13682L506");
            Iterator it = block.getItems().iterator();
            int i3 = 0;
            while (it.hasNext()) {
                int index = i3;
                int i4 = i2;
                int i5 = i3 + 1;
                MarkdownParser.ListItem item = (MarkdownParser.ListItem) it.next();
                Iterator it2 = it;
                int $changed3 = $changed2;
                Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv2 = (6 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, str);
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                String str3 = str;
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str2);
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function1 = constructor2;
                    $composer3.createNode(function1);
                } else {
                    function1 = constructor2;
                    $composer3.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                CompositionLocalMap localMap$iv$iv3 = localMap$iv$iv;
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
                Composer $composer$iv = $composer3;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i7 = ((6 >> 6) & 112) | 6;
                RowScope $this$NumberedListView_iJQMabo_u24lambda_u2427_u24lambda_u2426 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -323823539, "C352@13740L218,358@13975L199:MarkdownText.kt#vlnu6r");
                Composer $composer4 = $composer3;
                TextKt.m3225Text4IGK_g((block.getStartNumber() + index) + ".", PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dp.m7946constructorimpl(8), 0.0f, 11, null), color, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, baseStyle, $composer$iv, (($dirty2 << 3) & 896) | 48, ($dirty2 << 12) & 3670016, 65528);
                m11275InlineContentsW7UJKQ(item.getContent(), color, baseStyle, RowScope.weight$default($this$NumberedListView_iJQMabo_u24lambda_u2427_u24lambda_u2426, Modifier.INSTANCE, 1.0f, false, 2, null), $composer$iv, ($dirty2 & 112) | ($dirty2 & 896), 0);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                function2 = function2;
                materialized$iv$iv = materialized$iv$iv;
                i2 = i4;
                it = it2;
                i3 = i5;
                $changed2 = $changed3;
                localMap$iv$iv = localMap$iv$iv3;
                $composer3 = $composer4;
                str = str3;
                modifier$iv$iv = modifier$iv$iv;
                str2 = str2;
                horizontalAlignment$iv = horizontalAlignment$iv;
                measurePolicy$iv = measurePolicy$iv;
            }
            Composer $composer5 = $composer3;
            $composer5.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer5);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.markdown.MarkdownTextKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MarkdownTextKt.NumberedListView_iJQMabo$lambda$28(block, color, baseStyle, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:114:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:119:0x050e  */
    /* JADX WARN: Code duplicated, block: B:120:0x0515  */
    /* JADX WARN: Code duplicated, block: B:121:0x051c  */
    /* JADX WARN: Code duplicated, block: B:124:0x0582  */
    /* JADX WARN: Code duplicated, block: B:127:0x058e  */
    /* JADX WARN: Code duplicated, block: B:128:0x0594  */
    /* JADX WARN: Code duplicated, block: B:131:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:134:0x05da  */
    /* JADX WARN: Code duplicated, block: B:135:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:159:0x087d  */
    /* JADX WARN: Code duplicated, block: B:161:0x0893  */
    /* JADX WARN: Code duplicated, block: B:163:0x089b  */
    /* JADX WARN: Code duplicated, block: B:164:0x089e  */
    /* JADX WARN: Code duplicated, block: B:167:0x08a3  */
    /* JADX WARN: Code duplicated, block: B:168:0x08a8  */
    /* JADX WARN: Code duplicated, block: B:173:0x08eb  */
    /* JADX WARN: Code duplicated, block: B:174:0x08f2  */
    /* JADX WARN: Code duplicated, block: B:175:0x08f9  */
    /* JADX WARN: Code duplicated, block: B:178:0x0961  */
    /* JADX WARN: Code duplicated, block: B:181:0x096d  */
    /* JADX WARN: Code duplicated, block: B:182:0x0973  */
    /* JADX WARN: Code duplicated, block: B:185:0x09a6  */
    /* JADX WARN: Code duplicated, block: B:189:0x09bc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:203:0x0506 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x08e5 A[SYNTHETIC] */
    /* JADX INFO: renamed from: TableView-sW7UJKQ, reason: not valid java name */
    private static final void m11280TableViewsW7UJKQ(final MarkdownParser.Block.Table table, final long color, final TextStyle baseStyle, List<MarkdownParser.MathSpan> list, Composer $composer, final int $changed, final int i) throws Throwable {
        List<MarkdownParser.MathSpan> list2;
        Function0<ComposeUiNode> function0;
        Composer $composer2;
        Function0<ComposeUiNode> function1;
        Function0<ComposeUiNode> function2;
        List<MarkdownParser.MathSpan> list3;
        Function0<ComposeUiNode> function3;
        Alignment.Vertical verticalAlignment$iv;
        MeasurePolicy measurePolicy$iv;
        int $changed$iv;
        Composer $composer3;
        Iterator it;
        int i2;
        int colIdx;
        List<MarkdownParser.Alignment> alignments;
        Modifier materialized$iv$iv;
        boolean z;
        MarkdownParser.Alignment alignment;
        MarkdownParser.Alignment align;
        Alignment contentAlignment$iv;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function4;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        int $changed$iv$iv$iv;
        int $changed$iv$iv$iv2;
        MarkdownParser.Alignment alignment2;
        MarkdownParser.Alignment align2;
        Alignment contentAlignment$iv2;
        int compositeKeyHash$iv$iv2;
        CompositionLocalMap localMap$iv$iv;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function5;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        MeasurePolicy measurePolicy$iv2;
        CompositionLocalMap localMap$iv$iv2;
        Composer $composer4 = $composer.startRestartGroup(561000249);
        ComposerKt.sourceInformation($composer4, "C(TableView)P(3,1:c#ui.graphics.Color)383@14549L21,380@14458L2885:MarkdownText.kt#vlnu6r");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer4.changedInstance(table) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer4.changed(color) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer4.changed(baseStyle) ? 256 : 128;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty |= 3072;
            list2 = list;
        } else if (($changed & 3072) == 0) {
            list2 = list;
            $dirty |= $composer4.changedInstance(list2) ? 2048 : 1024;
        } else {
            list2 = list;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer4.getSkipping()) {
            $composer4.skipToGroupEnd();
            list3 = list2;
            $composer2 = $composer4;
        } else {
            List<MarkdownParser.MathSpan> listEmptyList = i3 != 0 ? CollectionsKt.emptyList() : list2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(561000249, $dirty2, -1, "com.openminis.app.ui.markdown.TableView (MarkdownText.kt:377)");
            }
            long borderColor = Color.m5201copywmQWz5c(color, (14 & 1) != 0 ? Color.m5205getAlphaimpl(color) : 0.2f, (14 & 2) != 0 ? Color.m5209getRedimpl(color) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(color) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(color) : 0.0f);
            Modifier modifier$iv = ClipKt.clip(BorderKt.m272borderxT4_qwU(ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, $composer4, 0, 1), false, null, false, 14, null), Dp.m7946constructorimpl((float) 0.5d), borderColor, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(4))), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(4)));
            String str = "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv3 = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
            int $changed$iv$iv = (0 << 3) & 112;
            Alignment contentAlignment$iv4 = contentAlignment$iv3;
            boolean propagateMinConstraints$iv = false;
            String str2 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer4, modifier$iv);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv << 6) & 896) | 6;
            String str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                function0 = constructor3;
                $composer4.createNode(function0);
            } else {
                function0 = constructor3;
                $composer4.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer4);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i4 = ($changed$iv$iv$iv3 >> 6) & 14;
            Modifier materialized$iv$iv3 = materialized$iv$iv2;
            String str4 = "C72@3469L9:Box.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i5 = ((0 >> 6) & 112) | 6;
            MeasurePolicy measurePolicy$iv4 = measurePolicy$iv3;
            ComposerKt.sourceInformationMarkerStart($composer4, 990134239, "C387@14700L2637:MarkdownText.kt#vlnu6r");
            ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv2 = Modifier.INSTANCE;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            CompositionLocalMap localMap$iv$iv4 = localMap$iv$iv3;
            MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer4, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv2 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer4.getCurrentCompositionLocalMap();
            $composer2 = $composer4;
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer4, modifier$iv2);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv4 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                function1 = constructor4;
                $composer4.createNode(function1);
            } else {
                function1 = constructor4;
                $composer4.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer4);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash2);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
            int i6 = ($changed$iv$iv$iv4 >> 6) & 14;
            Composer $composer$iv = $composer4;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i7 = ((0 >> 6) & 112) | 6;
            Composer $composer5 = $composer4;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1544693625, "C391@14834L11,389@14747L1239,416@16000L38:MarkdownText.kt#vlnu6r");
            Modifier modifier$iv3 = IntrinsicKt.height(BackgroundKt.m260backgroundbw27NRU$default(Modifier.INSTANCE, MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getSurfaceContainerHighest(), null, 2, null), IntrinsicSize.Min);
            ComposerKt.sourceInformationMarkerStart($composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), $composer$iv, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv3 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
            CompositionLocalMap localMap$iv$iv6 = $composer$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv3);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv.startReusableNode();
            if ($composer$iv.getInserting()) {
                function2 = constructor5;
                $composer$iv.createNode(function2);
            } else {
                function2 = constructor5;
                $composer$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer$iv);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash3);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
            int i8 = ($changed$iv$iv$iv5 >> 6) & 14;
            int i9 = 0;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int $changed2 = ((0 >> 6) & 112) | 6;
            Composer $composer6 = $composer$iv;
            Composer $composer7 = $composer$iv;
            ComposerKt.sourceInformationMarkerStart($composer7, 1521692689, "C:MarkdownText.kt#vlnu6r");
            $composer7.startReplaceGroup(1296012850);
            ComposerKt.sourceInformation($composer7, "*396@15126L828");
            Iterator it2 = table.getHeaders().iterator();
            int i10 = 0;
            while (it2.hasNext()) {
                int colIdx2 = i10;
                int i11 = i10 + 1;
                String header = (String) it2.next();
                Iterator it3 = it2;
                List<MarkdownParser.Alignment> alignments2 = table.getAlignments();
                if (colIdx2 >= 0) {
                    $changed$iv$iv$iv = $changed$iv$iv$iv5;
                    int $changed$iv$iv$iv6 = alignments2.size();
                    $changed$iv$iv$iv2 = colIdx2 < $changed$iv$iv$iv6 ? 1 : 0;
                    if ($changed$iv$iv$iv2 != 0) {
                        alignment2 = alignments2.get(colIdx2);
                    } else {
                        alignment2 = MarkdownParser.Alignment.LEFT;
                    }
                    align2 = alignment2;
                    Modifier materialized$iv$iv6 = materialized$iv$iv5;
                    int i12 = i9;
                    Modifier modifier$iv$iv = PaddingKt.m836paddingVpY3zN4(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(120)), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(6));
                    switch (WhenMappings.$EnumSwitchMapping$0[align2.ordinal()]) {
                        case 1:
                            contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
                            break;
                        case 2:
                            contentAlignment$iv2 = Alignment.INSTANCE.getCenterEnd();
                            break;
                        case 3:
                            contentAlignment$iv2 = Alignment.INSTANCE.getCenterStart();
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    ComposerKt.sourceInformationMarkerStart($composer7, 1042775818, str);
                    String str5 = str;
                    MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                    int $changed$iv$iv4 = (6 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer7, -1159599143, str2);
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer7, 0));
                    String str6 = str2;
                    localMap$iv$iv = $composer7.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer7, modifier$iv$iv);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv7 = (($changed$iv$iv4 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer7, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer7.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer7.startReusableNode();
                    if ($composer7.getInserting()) {
                        function5 = constructor2;
                        $composer7.createNode(function5);
                    } else {
                        function5 = constructor2;
                        $composer7.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer7);
                    int $changed3 = $changed2;
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        measurePolicy$iv2 = measurePolicy$iv5;
                        localMap$iv$iv2 = localMap$iv$iv;
                    } else {
                        measurePolicy$iv2 = measurePolicy$iv5;
                        localMap$iv$iv2 = localMap$iv$iv;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                        int i13 = ($changed$iv$iv$iv7 >> 6) & 14;
                        Composer $composer$iv2 = $composer7;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, str4);
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                        int i14 = ((6 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 200285097, "C406@15670L262:MarkdownText.kt#vlnu6r");
                        Composer $composer8 = $composer7;
                        m11279TableCellContent3IgeMak(header, color, baseStyle.m7406copyp1EtxEg((16777183 & 1) != 0 ? baseStyle.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? baseStyle.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? baseStyle.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? baseStyle.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? baseStyle.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? baseStyle.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? baseStyle.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? baseStyle.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? baseStyle.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? baseStyle.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? baseStyle.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? baseStyle.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? baseStyle.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? baseStyle.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? baseStyle.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? baseStyle.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? baseStyle.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? baseStyle.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? baseStyle.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? baseStyle.platformStyle : null, (16777183 & 1048576) != 0 ? baseStyle.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? baseStyle.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? baseStyle.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? baseStyle.paragraphStyle.getTextMotion() : null), listEmptyList, $composer$iv2, ($dirty2 & 112) | ($dirty2 & 7168));
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer8.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer8);
                        ComposerKt.sourceInformationMarkerEnd($composer8);
                        ComposerKt.sourceInformationMarkerEnd($composer8);
                        it2 = it3;
                        propagateMinConstraints$iv = propagateMinConstraints$iv;
                        measurePolicy$iv5 = measurePolicy$iv2;
                        $changed$iv$iv$iv5 = $changed$iv$iv$iv;
                        i10 = i11;
                        materialized$iv$iv5 = materialized$iv$iv6;
                        i9 = i12;
                        $changed2 = $changed3;
                        measurePolicy$iv4 = measurePolicy$iv4;
                        $composer5 = $composer5;
                        $composer6 = $composer6;
                        $composer7 = $composer8;
                        str2 = str6;
                        contentAlignment$iv4 = contentAlignment$iv4;
                        materialized$iv$iv3 = materialized$iv$iv3;
                        str4 = str4;
                        str = str5;
                        localMap$iv$iv4 = localMap$iv$iv4;
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash4);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                    int i15 = ($changed$iv$iv$iv7 >> 6) & 14;
                    Composer $composer$iv3 = $composer7;
                    ComposerKt.sourceInformationMarkerStart($composer$iv3, 1833054614, str4);
                    BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                    int i16 = ((6 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv3, 200285097, "C406@15670L262:MarkdownText.kt#vlnu6r");
                    Composer $composer9 = $composer7;
                    m11279TableCellContent3IgeMak(header, color, baseStyle.m7406copyp1EtxEg((16777183 & 1) != 0 ? baseStyle.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? baseStyle.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? baseStyle.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? baseStyle.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? baseStyle.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? baseStyle.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? baseStyle.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? baseStyle.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? baseStyle.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? baseStyle.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? baseStyle.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? baseStyle.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? baseStyle.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? baseStyle.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? baseStyle.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? baseStyle.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? baseStyle.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? baseStyle.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? baseStyle.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? baseStyle.platformStyle : null, (16777183 & 1048576) != 0 ? baseStyle.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? baseStyle.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? baseStyle.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? baseStyle.paragraphStyle.getTextMotion() : null), listEmptyList, $composer$iv3, ($dirty2 & 112) | ($dirty2 & 7168));
                    ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                    $composer9.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer9);
                    ComposerKt.sourceInformationMarkerEnd($composer9);
                    ComposerKt.sourceInformationMarkerEnd($composer9);
                    it2 = it3;
                    propagateMinConstraints$iv = propagateMinConstraints$iv;
                    measurePolicy$iv5 = measurePolicy$iv2;
                    $changed$iv$iv$iv5 = $changed$iv$iv$iv;
                    i10 = i11;
                    materialized$iv$iv5 = materialized$iv$iv6;
                    i9 = i12;
                    $changed2 = $changed3;
                    measurePolicy$iv4 = measurePolicy$iv4;
                    $composer5 = $composer5;
                    $composer6 = $composer6;
                    $composer7 = $composer9;
                    str2 = str6;
                    contentAlignment$iv4 = contentAlignment$iv4;
                    materialized$iv$iv3 = materialized$iv$iv3;
                    str4 = str4;
                    str = str5;
                    localMap$iv$iv4 = localMap$iv$iv4;
                } else {
                    $changed$iv$iv$iv = $changed$iv$iv$iv5;
                }
                if ($changed$iv$iv$iv2 != 0) {
                    alignment2 = alignments2.get(colIdx2);
                } else {
                    alignment2 = MarkdownParser.Alignment.LEFT;
                }
                align2 = alignment2;
                Modifier materialized$iv$iv8 = materialized$iv$iv5;
                int i17 = i9;
                Modifier modifier$iv$iv2 = PaddingKt.m836paddingVpY3zN4(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(120)), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(6));
                switch (WhenMappings.$EnumSwitchMapping$0[align2.ordinal()]) {
                    case 1:
                        contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
                        break;
                    case 2:
                        contentAlignment$iv2 = Alignment.INSTANCE.getCenterEnd();
                        break;
                    case 3:
                        contentAlignment$iv2 = Alignment.INSTANCE.getCenterStart();
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                ComposerKt.sourceInformationMarkerStart($composer7, 1042775818, str);
                String str7 = str;
                MeasurePolicy measurePolicy$iv8 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                int $changed$iv$iv5 = (6 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer7, -1159599143, str2);
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer7, 0));
                String str8 = str2;
                localMap$iv$iv = $composer7.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer7, modifier$iv$iv2);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv8 = (($changed$iv$iv5 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer7, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer7.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer7.startReusableNode();
                if ($composer7.getInserting()) {
                    function5 = constructor2;
                    $composer7.createNode(function5);
                } else {
                    function5 = constructor2;
                    $composer7.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer7);
                int $changed4 = $changed2;
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    measurePolicy$iv2 = measurePolicy$iv5;
                    localMap$iv$iv2 = localMap$iv$iv;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
                    int i18 = ($changed$iv$iv$iv8 >> 6) & 14;
                    Composer $composer$iv4 = $composer7;
                    ComposerKt.sourceInformationMarkerStart($composer$iv4, 1833054614, str4);
                    BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                    int i19 = ((6 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv4, 200285097, "C406@15670L262:MarkdownText.kt#vlnu6r");
                    Composer $composer10 = $composer7;
                    m11279TableCellContent3IgeMak(header, color, baseStyle.m7406copyp1EtxEg((16777183 & 1) != 0 ? baseStyle.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? baseStyle.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? baseStyle.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? baseStyle.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? baseStyle.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? baseStyle.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? baseStyle.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? baseStyle.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? baseStyle.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? baseStyle.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? baseStyle.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? baseStyle.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? baseStyle.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? baseStyle.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? baseStyle.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? baseStyle.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? baseStyle.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? baseStyle.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? baseStyle.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? baseStyle.platformStyle : null, (16777183 & 1048576) != 0 ? baseStyle.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? baseStyle.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? baseStyle.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? baseStyle.paragraphStyle.getTextMotion() : null), listEmptyList, $composer$iv4, ($dirty2 & 112) | ($dirty2 & 7168));
                    ComposerKt.sourceInformationMarkerEnd($composer$iv4);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv4);
                    $composer10.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer10);
                    ComposerKt.sourceInformationMarkerEnd($composer10);
                    ComposerKt.sourceInformationMarkerEnd($composer10);
                    it2 = it3;
                    propagateMinConstraints$iv = propagateMinConstraints$iv;
                    measurePolicy$iv5 = measurePolicy$iv2;
                    $changed$iv$iv$iv5 = $changed$iv$iv$iv;
                    i10 = i11;
                    materialized$iv$iv5 = materialized$iv$iv8;
                    i9 = i17;
                    $changed2 = $changed4;
                    measurePolicy$iv4 = measurePolicy$iv4;
                    $composer5 = $composer5;
                    $composer6 = $composer6;
                    $composer7 = $composer10;
                    str2 = str8;
                    contentAlignment$iv4 = contentAlignment$iv4;
                    materialized$iv$iv3 = materialized$iv$iv3;
                    str4 = str4;
                    str = str7;
                    localMap$iv$iv4 = localMap$iv$iv4;
                } else {
                    measurePolicy$iv2 = measurePolicy$iv5;
                    localMap$iv$iv2 = localMap$iv$iv;
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash5);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
                int i110 = ($changed$iv$iv$iv8 >> 6) & 14;
                Composer $composer$iv5 = $composer7;
                ComposerKt.sourceInformationMarkerStart($composer$iv5, 1833054614, str4);
                BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                int i111 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv5, 200285097, "C406@15670L262:MarkdownText.kt#vlnu6r");
                Composer $composer11 = $composer7;
                m11279TableCellContent3IgeMak(header, color, baseStyle.m7406copyp1EtxEg((16777183 & 1) != 0 ? baseStyle.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? baseStyle.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? baseStyle.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? baseStyle.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? baseStyle.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? baseStyle.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? baseStyle.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? baseStyle.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? baseStyle.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? baseStyle.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? baseStyle.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? baseStyle.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? baseStyle.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? baseStyle.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? baseStyle.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? baseStyle.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? baseStyle.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? baseStyle.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? baseStyle.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? baseStyle.platformStyle : null, (16777183 & 1048576) != 0 ? baseStyle.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? baseStyle.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? baseStyle.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? baseStyle.paragraphStyle.getTextMotion() : null), listEmptyList, $composer$iv5, ($dirty2 & 112) | ($dirty2 & 7168));
                ComposerKt.sourceInformationMarkerEnd($composer$iv5);
                ComposerKt.sourceInformationMarkerEnd($composer$iv5);
                $composer11.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer11);
                ComposerKt.sourceInformationMarkerEnd($composer11);
                ComposerKt.sourceInformationMarkerEnd($composer11);
                it2 = it3;
                propagateMinConstraints$iv = propagateMinConstraints$iv;
                measurePolicy$iv5 = measurePolicy$iv2;
                $changed$iv$iv$iv5 = $changed$iv$iv$iv;
                i10 = i11;
                materialized$iv$iv5 = materialized$iv$iv8;
                i9 = i17;
                $changed2 = $changed4;
                measurePolicy$iv4 = measurePolicy$iv4;
                $composer5 = $composer5;
                $composer6 = $composer6;
                $composer7 = $composer11;
                str2 = str8;
                contentAlignment$iv4 = contentAlignment$iv4;
                materialized$iv$iv3 = materialized$iv$iv3;
                str4 = str4;
                str = str7;
                localMap$iv$iv4 = localMap$iv$iv4;
            }
            String str9 = str2;
            Composer $composer12 = $composer7;
            String str10 = str;
            String str11 = str4;
            Composer $composer13 = $composer5;
            Composer $composer14 = $composer6;
            $composer12.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer12);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer14.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer14);
            ComposerKt.sourceInformationMarkerEnd($composer14);
            ComposerKt.sourceInformationMarkerEnd($composer14);
            DividerKt.m2604HorizontalDivider9IZ8Weo(null, 0.0f, borderColor, $composer14, 0, 3);
            $composer14.startReplaceGroup(-504319272);
            ComposerKt.sourceInformation($composer14, "*420@16119L1139,442@17275L38");
            Iterator<List<String>> it4 = table.getRows().iterator();
            while (it4.hasNext()) {
                List<String> next = it4.next();
                Modifier modifier$iv4 = IntrinsicKt.height(Modifier.INSTANCE, IntrinsicSize.Min);
                int $changed$iv2 = 6;
                ComposerKt.sourceInformationMarkerStart($composer14, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv9 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv2, $composer14, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv6 = (6 << 3) & 112;
                String str12 = str9;
                ComposerKt.sourceInformationMarkerStart($composer14, -1159599143, str12);
                int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer14, 0));
                CompositionLocalMap localMap$iv$iv7 = $composer14.getCurrentCompositionLocalMap();
                Iterator<List<String>> it5 = it4;
                Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer14, modifier$iv4);
                Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv9 = (($changed$iv$iv6 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer14, -553112988, str3);
                if (!($composer14.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer14.startReusableNode();
                if ($composer14.getInserting()) {
                    function3 = constructor6;
                    $composer14.createNode(function3);
                } else {
                    function3 = constructor6;
                    $composer14.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.m4522constructorimpl($composer14);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv6.getInserting()) {
                    verticalAlignment$iv = verticalAlignment$iv2;
                    measurePolicy$iv = measurePolicy$iv9;
                } else {
                    verticalAlignment$iv = verticalAlignment$iv2;
                    measurePolicy$iv = measurePolicy$iv9;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv10, ComposeUiNode.INSTANCE.getSetModifier());
                    $changed$iv = ($changed$iv$iv$iv9 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer14, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    int i20 = ((6 >> 6) & 112) | 6;
                    $composer3 = $composer14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1522924598, "C:MarkdownText.kt#vlnu6r");
                    $composer3.startReplaceGroup(1296052589);
                    ComposerKt.sourceInformation($composer3, "*423@16363L855");
                    it = next.iterator();
                    i2 = 0;
                    while (it.hasNext()) {
                        colIdx = i2;
                        int i21 = i2 + 1;
                        String cell = (String) it.next();
                        alignments = table.getAlignments();
                        Iterator it6 = it;
                        if (colIdx >= 0) {
                            materialized$iv$iv = materialized$iv$iv10;
                            z = colIdx < alignments.size();
                            if (z) {
                                alignment = alignments.get(colIdx);
                            } else {
                                alignment = MarkdownParser.Alignment.LEFT;
                            }
                            align = alignment;
                            List<String> list4 = next;
                            int $changed$iv3 = $changed$iv;
                            int $changed$iv4 = $changed$iv2;
                            Modifier modifier$iv5 = PaddingKt.m836paddingVpY3zN4(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(120)), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(6));
                            switch (WhenMappings.$EnumSwitchMapping$0[align.ordinal()]) {
                                case 1:
                                    contentAlignment$iv = Alignment.INSTANCE.getCenter();
                                    break;
                                case 2:
                                    contentAlignment$iv = Alignment.INSTANCE.getCenterEnd();
                                    break;
                                case 3:
                                    contentAlignment$iv = Alignment.INSTANCE.getCenterStart();
                                    break;
                                default:
                                    throw new NoWhenBranchMatchedException();
                            }
                            String str13 = str10;
                            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, str13);
                            MeasurePolicy measurePolicy$iv10 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                            int $changed$iv$iv7 = (6 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, str12);
                            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                            CompositionLocalMap localMap$iv$iv8 = $composer3.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
                            constructor = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv10 = (($changed$iv$iv7 << 6) & 896) | 6;
                            Composer $composer$iv6 = $composer$iv;
                            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str3);
                            if (!($composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer3.startReusableNode();
                            if ($composer3.getInserting()) {
                                function4 = constructor;
                                $composer3.createNode(function4);
                            } else {
                                function4 = constructor;
                                $composer3.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                            String str14 = str3;
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash7);
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv11, ComposeUiNode.INSTANCE.getSetModifier());
                            int i22 = ($changed$iv$iv$iv10 >> 6) & 14;
                            Composer $composer$iv7 = $composer3;
                            ComposerKt.sourceInformationMarkerStart($composer$iv7, 1833054614, str11);
                            BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                            int i23 = ((6 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv7, 201551354, "C433@16947L245:MarkdownText.kt#vlnu6r");
                            Alignment.Vertical verticalAlignment$iv3 = verticalAlignment$iv;
                            MeasurePolicy measurePolicy$iv11 = measurePolicy$iv;
                            Composer $composer15 = $composer3;
                            m11279TableCellContent3IgeMak(cell, color, baseStyle, listEmptyList, $composer$iv7, ($dirty2 & 112) | ($dirty2 & 896) | ($dirty2 & 7168));
                            ComposerKt.sourceInformationMarkerEnd($composer$iv7);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv7);
                            $composer15.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer15);
                            ComposerKt.sourceInformationMarkerEnd($composer15);
                            ComposerKt.sourceInformationMarkerEnd($composer15);
                            str12 = str12;
                            $composer3 = $composer15;
                            i2 = i21;
                            it = it6;
                            next = list4;
                            $changed$iv = $changed$iv3;
                            $changed$iv2 = $changed$iv4;
                            localMap$iv$iv7 = localMap$iv$iv7;
                            $composer$iv = $composer$iv6;
                            str3 = str14;
                            str10 = str13;
                            horizontalArrangement$iv = horizontalArrangement$iv;
                            measurePolicy$iv = measurePolicy$iv11;
                            verticalAlignment$iv = verticalAlignment$iv3;
                            materialized$iv$iv10 = materialized$iv$iv;
                        } else {
                            materialized$iv$iv = materialized$iv$iv10;
                        }
                        if (z) {
                            alignment = alignments.get(colIdx);
                        } else {
                            alignment = MarkdownParser.Alignment.LEFT;
                        }
                        align = alignment;
                        List<String> list5 = next;
                        int $changed$iv5 = $changed$iv;
                        int $changed$iv6 = $changed$iv2;
                        Modifier modifier$iv6 = PaddingKt.m836paddingVpY3zN4(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(120)), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(6));
                        switch (WhenMappings.$EnumSwitchMapping$0[align.ordinal()]) {
                            case 1:
                                contentAlignment$iv = Alignment.INSTANCE.getCenter();
                                break;
                            case 2:
                                contentAlignment$iv = Alignment.INSTANCE.getCenterEnd();
                                break;
                            case 3:
                                contentAlignment$iv = Alignment.INSTANCE.getCenterStart();
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        String str15 = str10;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, str15);
                        MeasurePolicy measurePolicy$iv12 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                        int $changed$iv$iv8 = (6 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, str12);
                        compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv9 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer3, modifier$iv6);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv11 = (($changed$iv$iv8 << 6) & 896) | 6;
                        Composer $composer$iv8 = $composer$iv;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str3);
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function4 = constructor;
                            $composer3.createNode(function4);
                        } else {
                            function4 = constructor;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                        String str16 = str3;
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash8);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv12, ComposeUiNode.INSTANCE.getSetModifier());
                        int i24 = ($changed$iv$iv$iv11 >> 6) & 14;
                        Composer $composer$iv9 = $composer3;
                        ComposerKt.sourceInformationMarkerStart($composer$iv9, 1833054614, str11);
                        BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                        int i25 = ((6 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv9, 201551354, "C433@16947L245:MarkdownText.kt#vlnu6r");
                        Alignment.Vertical verticalAlignment$iv4 = verticalAlignment$iv;
                        MeasurePolicy measurePolicy$iv13 = measurePolicy$iv;
                        Composer $composer16 = $composer3;
                        m11279TableCellContent3IgeMak(cell, color, baseStyle, listEmptyList, $composer$iv9, ($dirty2 & 112) | ($dirty2 & 896) | ($dirty2 & 7168));
                        ComposerKt.sourceInformationMarkerEnd($composer$iv9);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv9);
                        $composer16.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer16);
                        ComposerKt.sourceInformationMarkerEnd($composer16);
                        ComposerKt.sourceInformationMarkerEnd($composer16);
                        str12 = str12;
                        $composer3 = $composer16;
                        i2 = i21;
                        it = it6;
                        next = list5;
                        $changed$iv = $changed$iv5;
                        $changed$iv2 = $changed$iv6;
                        localMap$iv$iv7 = localMap$iv$iv7;
                        $composer$iv = $composer$iv8;
                        str3 = str16;
                        str10 = str15;
                        horizontalArrangement$iv = horizontalArrangement$iv;
                        measurePolicy$iv = measurePolicy$iv13;
                        verticalAlignment$iv = verticalAlignment$iv4;
                        materialized$iv$iv10 = materialized$iv$iv;
                    }
                    Composer $composer17 = $composer3;
                    $composer17.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer17);
                    ComposerKt.sourceInformationMarkerEnd($composer14);
                    $composer14.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer14);
                    ComposerKt.sourceInformationMarkerEnd($composer14);
                    ComposerKt.sourceInformationMarkerEnd($composer14);
                    DividerKt.m2604HorizontalDivider9IZ8Weo(null, 0.0f, borderColor, $composer14, 0, 3);
                    it4 = it5;
                    str9 = str12;
                }
                $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash6);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv10, ComposeUiNode.INSTANCE.getSetModifier());
                $changed$iv = ($changed$iv$iv$iv9 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer14, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                int i26 = ((6 >> 6) & 112) | 6;
                $composer3 = $composer14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1522924598, "C:MarkdownText.kt#vlnu6r");
                $composer3.startReplaceGroup(1296052589);
                ComposerKt.sourceInformation($composer3, "*423@16363L855");
                it = next.iterator();
                i2 = 0;
                while (it.hasNext()) {
                    colIdx = i2;
                    int i27 = i2 + 1;
                    String cell2 = (String) it.next();
                    alignments = table.getAlignments();
                    Iterator it7 = it;
                    if (colIdx >= 0) {
                        materialized$iv$iv = materialized$iv$iv10;
                        if (colIdx < alignments.size()) {
                        }
                        if (z) {
                            alignment = alignments.get(colIdx);
                        } else {
                            alignment = MarkdownParser.Alignment.LEFT;
                        }
                        align = alignment;
                        List<String> list6 = next;
                        int $changed$iv7 = $changed$iv;
                        int $changed$iv8 = $changed$iv2;
                        Modifier modifier$iv7 = PaddingKt.m836paddingVpY3zN4(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(120)), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(6));
                        switch (WhenMappings.$EnumSwitchMapping$0[align.ordinal()]) {
                            case 1:
                                contentAlignment$iv = Alignment.INSTANCE.getCenter();
                                break;
                            case 2:
                                contentAlignment$iv = Alignment.INSTANCE.getCenterEnd();
                                break;
                            case 3:
                                contentAlignment$iv = Alignment.INSTANCE.getCenterStart();
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        String str17 = str10;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, str17);
                        MeasurePolicy measurePolicy$iv14 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                        int $changed$iv$iv9 = (6 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, str12);
                        compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv10 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer3, modifier$iv7);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv12 = (($changed$iv$iv9 << 6) & 896) | 6;
                        Composer $composer$iv10 = $composer$iv;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str3);
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function4 = constructor;
                            $composer3.createNode(function4);
                        } else {
                            function4 = constructor;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                        String str18 = str3;
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash9);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv13, ComposeUiNode.INSTANCE.getSetModifier());
                        int i28 = ($changed$iv$iv$iv12 >> 6) & 14;
                        Composer $composer$iv11 = $composer3;
                        ComposerKt.sourceInformationMarkerStart($composer$iv11, 1833054614, str11);
                        BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
                        int i29 = ((6 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv11, 201551354, "C433@16947L245:MarkdownText.kt#vlnu6r");
                        Alignment.Vertical verticalAlignment$iv5 = verticalAlignment$iv;
                        MeasurePolicy measurePolicy$iv15 = measurePolicy$iv;
                        Composer $composer18 = $composer3;
                        m11279TableCellContent3IgeMak(cell2, color, baseStyle, listEmptyList, $composer$iv11, ($dirty2 & 112) | ($dirty2 & 896) | ($dirty2 & 7168));
                        ComposerKt.sourceInformationMarkerEnd($composer$iv11);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv11);
                        $composer18.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer18);
                        ComposerKt.sourceInformationMarkerEnd($composer18);
                        ComposerKt.sourceInformationMarkerEnd($composer18);
                        str12 = str12;
                        $composer3 = $composer18;
                        i2 = i27;
                        it = it7;
                        next = list6;
                        $changed$iv = $changed$iv7;
                        $changed$iv2 = $changed$iv8;
                        localMap$iv$iv7 = localMap$iv$iv7;
                        $composer$iv = $composer$iv10;
                        str3 = str18;
                        str10 = str17;
                        horizontalArrangement$iv = horizontalArrangement$iv;
                        measurePolicy$iv = measurePolicy$iv15;
                        verticalAlignment$iv = verticalAlignment$iv5;
                        materialized$iv$iv10 = materialized$iv$iv;
                    } else {
                        materialized$iv$iv = materialized$iv$iv10;
                    }
                    if (z) {
                        alignment = alignments.get(colIdx);
                    } else {
                        alignment = MarkdownParser.Alignment.LEFT;
                    }
                    align = alignment;
                    List<String> list7 = next;
                    int $changed$iv9 = $changed$iv;
                    int $changed$iv10 = $changed$iv2;
                    Modifier modifier$iv8 = PaddingKt.m836paddingVpY3zN4(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(120)), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(6));
                    switch (WhenMappings.$EnumSwitchMapping$0[align.ordinal()]) {
                        case 1:
                            contentAlignment$iv = Alignment.INSTANCE.getCenter();
                            break;
                        case 2:
                            contentAlignment$iv = Alignment.INSTANCE.getCenterEnd();
                            break;
                        case 3:
                            contentAlignment$iv = Alignment.INSTANCE.getCenterStart();
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    String str19 = str10;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, str19);
                    MeasurePolicy measurePolicy$iv16 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                    int $changed$iv$iv10 = (6 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, str12);
                    compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv11 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer3, modifier$iv8);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv13 = (($changed$iv$iv10 << 6) & 896) | 6;
                    Composer $composer$iv12 = $composer$iv;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str3);
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function4 = constructor;
                        $composer3.createNode(function4);
                    } else {
                        function4 = constructor;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                    String str110 = str3;
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash10);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv14, ComposeUiNode.INSTANCE.getSetModifier());
                    int i210 = ($changed$iv$iv$iv13 >> 6) & 14;
                    Composer $composer$iv13 = $composer3;
                    ComposerKt.sourceInformationMarkerStart($composer$iv13, 1833054614, str11);
                    BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.INSTANCE;
                    int i211 = ((6 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv13, 201551354, "C433@16947L245:MarkdownText.kt#vlnu6r");
                    Alignment.Vertical verticalAlignment$iv6 = verticalAlignment$iv;
                    MeasurePolicy measurePolicy$iv17 = measurePolicy$iv;
                    Composer $composer19 = $composer3;
                    m11279TableCellContent3IgeMak(cell2, color, baseStyle, listEmptyList, $composer$iv13, ($dirty2 & 112) | ($dirty2 & 896) | ($dirty2 & 7168));
                    ComposerKt.sourceInformationMarkerEnd($composer$iv13);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv13);
                    $composer19.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer19);
                    ComposerKt.sourceInformationMarkerEnd($composer19);
                    ComposerKt.sourceInformationMarkerEnd($composer19);
                    str12 = str12;
                    $composer3 = $composer19;
                    i2 = i27;
                    it = it7;
                    next = list7;
                    $changed$iv = $changed$iv9;
                    $changed$iv2 = $changed$iv10;
                    localMap$iv$iv7 = localMap$iv$iv7;
                    $composer$iv = $composer$iv12;
                    str3 = str110;
                    str10 = str19;
                    horizontalArrangement$iv = horizontalArrangement$iv;
                    measurePolicy$iv = measurePolicy$iv17;
                    verticalAlignment$iv = verticalAlignment$iv6;
                    materialized$iv$iv10 = materialized$iv$iv;
                }
                Composer $composer110 = $composer3;
                $composer110.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer110);
                ComposerKt.sourceInformationMarkerEnd($composer14);
                $composer14.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer14);
                ComposerKt.sourceInformationMarkerEnd($composer14);
                ComposerKt.sourceInformationMarkerEnd($composer14);
                DividerKt.m2604HorizontalDivider9IZ8Weo(null, 0.0f, borderColor, $composer14, 0, 3);
                it4 = it5;
                str9 = str12;
            }
            $composer14.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer14);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer13.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer13);
            ComposerKt.sourceInformationMarkerEnd($composer13);
            ComposerKt.sourceInformationMarkerEnd($composer13);
            ComposerKt.sourceInformationMarkerEnd($composer13);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            list3 = listEmptyList;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final List<MarkdownParser.MathSpan> list8 = list3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.markdown.MarkdownTextKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MarkdownTextKt.TableView_sW7UJKQ$lambda$37(table, color, baseStyle, list8, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x02bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x02b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0297  */
    /* JADX WARN: Code duplicated, block: B:84:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:86:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:87:0x030b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0317  */
    /* JADX WARN: Code duplicated, block: B:92:0x0375  */
    /* JADX WARN: Code duplicated, block: B:94:0x0385  */
    /* JADX WARN: Code duplicated, block: B:97:0x03b9  */
    /* JADX INFO: renamed from: TableCellContent-3IgeMak, reason: not valid java name */
    private static final void m11279TableCellContent3IgeMak(final String text, final long color, final TextStyle style, final List<MarkdownParser.MathSpan> list, Composer $composer, final int $changed) throws Throwable {
        CompositionLocalMap localMap$iv$iv;
        Composer $composer2;
        Iterator it;
        int cursor;
        Composer $composer3;
        String tail;
        MatchResult match;
        MarkdownParser.MathSpan span;
        Composer $composer4;
        String segment;
        Composer $composer5 = $composer.startRestartGroup(-733200958);
        ComposerKt.sourceInformation($composer5, "C(TableCellContent)P(3,0:c#ui.graphics.Color,2)469@18142L64,470@18223L56,471@18284L805:MarkdownText.kt#vlnu6r");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer5.changed(text) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer5.changed(color) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer5.changed(style) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer5.changedInstance(list) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer5.getSkipping()) {
            $composer5.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-733200958, $dirty2, -1, "com.openminis.app.ui.markdown.TableCellContent (MarkdownText.kt:464)");
            }
            $composer5.startReplaceGroup(2084738667);
            ComposerKt.sourceInformation($composer5, "466@18040L56");
            if (list.isEmpty() || !StringsKt.contains$default((CharSequence) text, (char) 65532, false, 2, (Object) null)) {
                m11275InlineContentsW7UJKQ(text, color, style, null, $composer5, ($dirty2 & 14) | ($dirty2 & 112) | ($dirty2 & 896), 8);
                $composer5.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer5.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.markdown.MarkdownTextKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MarkdownTextKt.TableCellContent_3IgeMak$lambda$38(text, color, style, list, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer5.endReplaceGroup();
            $composer5.startReplaceGroup(2084743716);
            ComposerKt.sourceInformation($composer5, "CC(remember):MarkdownText.kt#9igjgp");
            boolean invalid$iv = $composer5.changed(list);
            Object it$iv = $composer5.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                List<MarkdownParser.MathSpan> $this$associateBy$iv = list;
                int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
                Map destination$iv$iv = new LinkedHashMap(capacity$iv);
                for (Object element$iv$iv : $this$associateBy$iv) {
                    int capacity$iv2 = capacity$iv;
                    MarkdownParser.MathSpan it2 = (MarkdownParser.MathSpan) element$iv$iv;
                    destination$iv$iv.put(it2.getPlaceholder(), element$iv$iv);
                    capacity$iv = capacity$iv2;
                    it$iv = it$iv;
                }
                $composer5.updateRememberedValue(destination$iv$iv);
                it$iv = destination$iv$iv;
            }
            Map byPlaceholder = (Map) it$iv;
            $composer5.endReplaceGroup();
            $composer5.startReplaceGroup(2084746300);
            ComposerKt.sourceInformation($composer5, "CC(remember):MarkdownText.kt#9igjgp");
            Object it$iv2 = $composer5.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Regex("\\uFFFCMATH(\\d+)\\uFFFC");
                $composer5.updateRememberedValue(value$iv);
                it$iv2 = value$iv;
            }
            Regex regex = (Regex) it$iv2;
            $composer5.endReplaceGroup();
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(2));
            ComposerKt.sourceInformationMarkerStart($composer5, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer5, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv = (48 << 3) & 112;
            Modifier modifier$iv$iv = modifier$iv;
            ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer5.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer5, modifier$iv$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer5.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer5.startReusableNode();
            if ($composer5.getInserting()) {
                $composer5.createNode(constructor);
            } else {
                $composer5.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer5);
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
                ComposerKt.sourceInformationMarkerStart($composer5, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i2 = ((48 >> 6) & 112) | 6;
                $composer2 = $composer5;
                ComposerKt.sourceInformationMarkerStart($composer2, 2083154180, "C:MarkdownText.kt#vlnu6r");
                $composer2.startReplaceGroup(1314125008);
                ComposerKt.sourceInformation($composer2, "");
                it = Regex.findAll$default(regex, text, 0, 2, null).iterator();
                cursor = 0;
                while (it.hasNext()) {
                    match = (MatchResult) it.next();
                    regex = regex;
                    $composer2.startReplaceGroup(2083203221);
                    ComposerKt.sourceInformation($composer2, "481@18759L56");
                    span = (MarkdownParser.MathSpan) byPlaceholder.get(match.getValue());
                    if (span == null) {
                        $composer2.endReplaceGroup();
                    } else {
                        Map byPlaceholder2 = byPlaceholder;
                        $composer2.startReplaceGroup(1314128328);
                        ComposerKt.sourceInformation($composer2, "478@18655L59");
                        if (match.getRange().getFirst() > cursor) {
                            segment = text.substring(cursor, match.getRange().getFirst());
                            Intrinsics.checkNotNullExpressionValue(segment, "substring(...)");
                            if (StringsKt.isBlank(segment)) {
                                $composer4 = $composer2;
                            } else {
                                $composer4 = $composer2;
                                m11275InlineContentsW7UJKQ(segment, color, style, null, $composer4, ($dirty2 & 112) | ($dirty2 & 896), 8);
                            }
                        } else {
                            $composer4 = $composer2;
                        }
                        $composer4.endReplaceGroup();
                        KaTeXViewKt.KaTeXRenderView(span.getLatex(), false, null, $composer4, 48, 4);
                        cursor = match.getRange().getLast() + 1;
                        $composer4.endReplaceGroup();
                        $composer2 = $composer4;
                        measurePolicy$iv = measurePolicy$iv;
                        byPlaceholder = byPlaceholder2;
                        modifier$iv$iv = modifier$iv$iv;
                        horizontalAlignment$iv = horizontalAlignment$iv;
                        localMap$iv$iv = localMap$iv$iv;
                        it = it;
                    }
                }
                $composer3 = $composer2;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(1314140786);
                ComposerKt.sourceInformation($composer3, "487@19003L56");
                if (cursor < text.length()) {
                    tail = text.substring(cursor);
                    Intrinsics.checkNotNullExpressionValue(tail, "substring(...)");
                    if (!StringsKt.isBlank(tail)) {
                        m11275InlineContentsW7UJKQ(tail, color, style, null, $composer3, ($dirty2 & 112) | ($dirty2 & 896), 8);
                    }
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                $composer5.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer5, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i4 = ((48 >> 6) & 112) | 6;
            $composer2 = $composer5;
            ComposerKt.sourceInformationMarkerStart($composer2, 2083154180, "C:MarkdownText.kt#vlnu6r");
            $composer2.startReplaceGroup(1314125008);
            ComposerKt.sourceInformation($composer2, "");
            it = Regex.findAll$default(regex, text, 0, 2, null).iterator();
            cursor = 0;
            while (it.hasNext()) {
                match = (MatchResult) it.next();
                regex = regex;
                $composer2.startReplaceGroup(2083203221);
                ComposerKt.sourceInformation($composer2, "481@18759L56");
                span = (MarkdownParser.MathSpan) byPlaceholder.get(match.getValue());
                if (span == null) {
                    $composer2.endReplaceGroup();
                } else {
                    Map byPlaceholder3 = byPlaceholder;
                    $composer2.startReplaceGroup(1314128328);
                    ComposerKt.sourceInformation($composer2, "478@18655L59");
                    if (match.getRange().getFirst() > cursor) {
                        segment = text.substring(cursor, match.getRange().getFirst());
                        Intrinsics.checkNotNullExpressionValue(segment, "substring(...)");
                        if (StringsKt.isBlank(segment)) {
                            $composer4 = $composer2;
                            m11275InlineContentsW7UJKQ(segment, color, style, null, $composer4, ($dirty2 & 112) | ($dirty2 & 896), 8);
                        } else {
                            $composer4 = $composer2;
                        }
                    } else {
                        $composer4 = $composer2;
                    }
                    $composer4.endReplaceGroup();
                    KaTeXViewKt.KaTeXRenderView(span.getLatex(), false, null, $composer4, 48, 4);
                    cursor = match.getRange().getLast() + 1;
                    $composer4.endReplaceGroup();
                    $composer2 = $composer4;
                    measurePolicy$iv = measurePolicy$iv;
                    byPlaceholder = byPlaceholder3;
                    modifier$iv$iv = modifier$iv$iv;
                    horizontalAlignment$iv = horizontalAlignment$iv;
                    localMap$iv$iv = localMap$iv$iv;
                    it = it;
                }
            }
            $composer3 = $composer2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1314140786);
            ComposerKt.sourceInformation($composer3, "487@19003L56");
            if (cursor < text.length()) {
                tail = text.substring(cursor);
                Intrinsics.checkNotNullExpressionValue(tail, "substring(...)");
                if (!StringsKt.isBlank(tail)) {
                    m11275InlineContentsW7UJKQ(tail, color, style, null, $composer3, ($dirty2 & 112) | ($dirty2 & 896), 8);
                }
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            $composer5.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer5.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.markdown.MarkdownTextKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MarkdownTextKt.TableCellContent_3IgeMak$lambda$43(text, color, style, list, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: InlineContent-sW7UJKQ, reason: not valid java name */
    private static final void m11275InlineContentsW7UJKQ(final String text, final long color, final TextStyle style, Modifier modifier, Composer $composer, final int $changed, final int i) throws Throwable {
        Modifier modifier2;
        Object value$iv;
        Composer $composer2 = $composer.startRestartGroup(1103912310);
        ComposerKt.sourceInformation($composer2, "C(InlineContent)P(3,0:c#ui.graphics.Color,2)502@19291L11,503@19367L11,504@19421L11,511@19801L162,524@20359L7,525@20390L892,547@21304L145,551@21455L109:MarkdownText.kt#vlnu6r");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(text) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(color) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(style) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
            modifier2 = modifier;
        } else if (($changed & 3072) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 2048 : 1024;
        } else {
            modifier2 = modifier;
        }
        if (($dirty & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            Modifier.Companion modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1103912310, $dirty, -1, "com.openminis.app.ui.markdown.InlineContent (MarkdownText.kt:501)");
            }
            long inlineCodeBg = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceContainerHighest();
            long inlineCodeColor = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary();
            long linkColor = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary();
            $composer2.startReplaceGroup(149625063);
            ComposerKt.sourceInformation($composer2, "CC(remember):MarkdownText.kt#9igjgp");
            boolean invalid$iv = ($dirty & 14) == 4;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                if (StringsKt.contains$default((CharSequence) text, (char) 65532, false, 2, (Object) null)) {
                    value$iv = new Regex("\\uFFFCMATH\\d+\\uFFFC").replace(text, "");
                } else {
                    value$iv = text;
                }
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            String cleaned = (String) it$iv;
            $composer2.endReplaceGroup();
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context context = (Context) objConsume;
            $composer2.startReplaceGroup(149644641);
            ComposerKt.sourceInformation($composer2, "CC(remember):MarkdownText.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changed(context);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new LinkInteractionListener() { // from class: com.openminis.app.ui.markdown.MarkdownTextKt$$ExternalSyntheticLambda15
                    @Override // androidx.compose.ui.text.LinkInteractionListener
                    public final void onClick(LinkAnnotation linkAnnotation) {
                        MarkdownTextKt.InlineContent_sW7UJKQ$lambda$47$lambda$46(context, linkAnnotation);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            LinkInteractionListener linkListener = (LinkInteractionListener) it$iv2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(149673142);
            ComposerKt.sourceInformation($composer2, "CC(remember):MarkdownText.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changed(cleaned) | (($dirty & 112) == 32) | $composer2.changed(linkListener);
            Object value$iv3 = $composer2.rememberedValue();
            if (invalid$iv3 || value$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = m11281parseInlineyDS2shk(cleaned, color, style, inlineCodeBg, inlineCodeColor, linkColor, linkListener);
                $composer2.updateRememberedValue(value$iv3);
            }
            AnnotatedString annotated = (AnnotatedString) value$iv3;
            $composer2.endReplaceGroup();
            TextKt.m3226TextIbK3jfQ(annotated, modifier3, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, style.m7406copyp1EtxEg((16777183 & 1) != 0 ? style.spanStyle.m7321getColor0d7_KjU() : color, (16777183 & 2) != 0 ? style.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? style.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? style.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? style.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? style.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? style.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? style.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? style.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? style.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? style.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? style.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? style.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? style.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? style.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? style.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? style.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? style.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? style.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? style.platformStyle : null, (16777183 & 1048576) != 0 ? style.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? style.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? style.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? style.paragraphStyle.getTextMotion() : null), $composer2, ($dirty >> 6) & 112, 0, 131068);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier4 = modifier2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.markdown.MarkdownTextKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MarkdownTextKt.InlineContent_sW7UJKQ$lambda$49(text, color, style, modifier4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void InlineContent_sW7UJKQ$lambda$47$lambda$46(Context $context, LinkAnnotation link) {
        String url;
        Intrinsics.checkNotNullParameter(link, "link");
        LinkAnnotation.Url url2 = link instanceof LinkAnnotation.Url ? (LinkAnnotation.Url) link : null;
        if (url2 == null || (url = url2.getUrl()) == null) {
            return;
        }
        boolean handled = BrowserExternalSchemeHandler.INSTANCE.handle($context, url, BrowserExternalSchemeHandler.Origin.USER_INITIATED);
        if (handled) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            $context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)).addFlags(268435456));
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: renamed from: parseInline-yDS2shk$default, reason: not valid java name */
    static /* synthetic */ AnnotatedString m11282parseInlineyDS2shk$default(String str, long j, TextStyle textStyle, long j2, long j3, long j4, LinkInteractionListener linkInteractionListener, int i, Object obj) {
        LinkInteractionListener linkInteractionListener2;
        if ((i & 64) == 0) {
            linkInteractionListener2 = linkInteractionListener;
        } else {
            linkInteractionListener2 = null;
        }
        return m11281parseInlineyDS2shk(str, j, textStyle, j2, j3, j4, linkInteractionListener2);
    }

    /* JADX WARN: Code duplicated, block: B:189:0x02e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:0x028c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x026f  */
    /* JADX INFO: renamed from: parseInline-yDS2shk, reason: not valid java name */
    private static final AnnotatedString m11281parseInlineyDS2shk(String text, long color, TextStyle baseStyle, long inlineCodeBg, long inlineCodeColor, long linkColor, LinkInteractionListener linkListener) throws Throwable {
        InlineHtmlTags.LazyPairs lazyPairs;
        int close;
        Pair<String, Integer> pairEntityAt;
        int end;
        int end2;
        int index$iv;
        int end3;
        int end4;
        int $i$f$buildAnnotatedString = 0;
        AnnotatedString.Builder $this$parseInline_yDS2shk_u24lambda_u2460 = new AnnotatedString.Builder(0, 1, null);
        int end5 = 0;
        int i = 0;
        int len = text.length();
        InlineHtmlTags.LazyPairs lazyPairs2 = null;
        while (i < len) {
            if (text.charAt(i) == '\\' && i + 1 < len) {
                $this$parseInline_yDS2shk_u24lambda_u2460.append(text.charAt(i + 1));
                i += 2;
            } else if (text.charAt(i) != '`' || (end4 = StringsKt.indexOf$default((CharSequence) text, '`', i + 1, false, 4, (Object) null)) <= i) {
                int $i$f$buildAnnotatedString2 = text.charAt(i);
                if ($i$f$buildAnnotatedString2 == 91) {
                    int closeBracket = StringsKt.indexOf$default((CharSequence) text, AbstractJsonLexerKt.END_LIST, i + 1, false, 4, (Object) null);
                    if (closeBracket > i && closeBracket + 1 < len && text.charAt(closeBracket + 1) == '(') {
                        int closeParen = StringsKt.indexOf$default((CharSequence) text, ')', closeBracket + 2, false, 4, (Object) null);
                        if (closeParen > closeBracket) {
                            String linkText = text.substring(i + 1, closeBracket);
                            Intrinsics.checkNotNullExpressionValue(linkText, "substring(...)");
                            String url = text.substring(closeBracket + 2, closeParen);
                            Intrinsics.checkNotNullExpressionValue(url, "substring(...)");
                            LinkAnnotation link$iv = new LinkAnnotation.Url(url, null, linkListener, 2, null);
                            int index$iv2 = $this$parseInline_yDS2shk_u24lambda_u2460.pushLink(link$iv);
                            try {
                                SpanStyle style$iv = new SpanStyle(linkColor, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, TextDecoration.INSTANCE.getUnderline(), (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 61438, (DefaultConstructorMarker) null);
                                int i2 = end5;
                                try {
                                    int index$iv3 = $this$parseInline_yDS2shk_u24lambda_u2460.pushStyle(style$iv);
                                    try {
                                        $this$parseInline_yDS2shk_u24lambda_u2460.append(linkText);
                                        Unit unit = Unit.INSTANCE;
                                        $this$parseInline_yDS2shk_u24lambda_u2460.pop(index$iv3);
                                        Unit unit2 = Unit.INSTANCE;
                                        $this$parseInline_yDS2shk_u24lambda_u2460.pop(index$iv2);
                                        i = closeParen + 1;
                                        $i$f$buildAnnotatedString = $i$f$buildAnnotatedString;
                                        end5 = i2;
                                    } catch (Throwable th) {
                                        $this$parseInline_yDS2shk_u24lambda_u2460.pop(index$iv3);
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    $this$parseInline_yDS2shk_u24lambda_u2460.pop(index$iv2);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                    }
                }
                if (i + 2 < len) {
                    String strSubstring = text.substring(i, i + 3);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    if (Intrinsics.areEqual(strSubstring, "***") && (end3 = StringsKt.indexOf$default((CharSequence) text, "***", i + 3, false, 4, (Object) null)) > i) {
                        SpanStyle style$iv2 = new SpanStyle(0L, 0L, FontWeight.INSTANCE.getBold(), FontStyle.m7490boximpl(FontStyle.INSTANCE.m7499getItalic_LCdwA()), (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65523, (DefaultConstructorMarker) null);
                        int index$iv4 = $this$parseInline_yDS2shk_u24lambda_u2460.pushStyle(style$iv2);
                        try {
                            String strSubstring2 = text.substring(i + 3, end3);
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                            $this$parseInline_yDS2shk_u24lambda_u2460.append(strSubstring2);
                            Unit unit3 = Unit.INSTANCE;
                            $this$parseInline_yDS2shk_u24lambda_u2460.pop(index$iv4);
                            i = end3 + 3;
                            $i$f$buildAnnotatedString = $i$f$buildAnnotatedString;
                            end5 = end5;
                        } catch (Throwable th4) {
                            $this$parseInline_yDS2shk_u24lambda_u2460.pop(index$iv4);
                            throw th4;
                        }
                    }
                }
                int end6 = i + 1;
                if (end6 < len) {
                    String strSubstring3 = text.substring(i, i + 2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                    if (Intrinsics.areEqual(strSubstring3, "**")) {
                        String marker = text.substring(i, i + 2);
                        Intrinsics.checkNotNullExpressionValue(marker, "substring(...)");
                        end2 = StringsKt.indexOf$default((CharSequence) text, marker, i + 2, false, 4, (Object) null);
                        if (end2 > i) {
                            SpanStyle style$iv3 = new SpanStyle(0L, 0L, FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65531, (DefaultConstructorMarker) null);
                            index$iv = $this$parseInline_yDS2shk_u24lambda_u2460.pushStyle(style$iv3);
                            String strSubstring4 = text.substring(i + 2, end2);
                            Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                            $this$parseInline_yDS2shk_u24lambda_u2460.append(strSubstring4);
                            Unit unit4 = Unit.INSTANCE;
                            $this$parseInline_yDS2shk_u24lambda_u2460.pop(index$iv);
                            i = end2 + 2;
                            $i$f$buildAnnotatedString = $i$f$buildAnnotatedString;
                            end5 = end5;
                        }
                    } else {
                        String strSubstring5 = text.substring(i, i + 2);
                        Intrinsics.checkNotNullExpressionValue(strSubstring5, "substring(...)");
                        if (Intrinsics.areEqual(strSubstring5, DshToolRegistry.SEP)) {
                            String marker2 = text.substring(i, i + 2);
                            Intrinsics.checkNotNullExpressionValue(marker2, "substring(...)");
                            end2 = StringsKt.indexOf$default((CharSequence) text, marker2, i + 2, false, 4, (Object) null);
                            if (end2 > i) {
                                SpanStyle style$iv4 = new SpanStyle(0L, 0L, FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65531, (DefaultConstructorMarker) null);
                                index$iv = $this$parseInline_yDS2shk_u24lambda_u2460.pushStyle(style$iv4);
                                try {
                                    String strSubstring6 = text.substring(i + 2, end2);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring6, "substring(...)");
                                    $this$parseInline_yDS2shk_u24lambda_u2460.append(strSubstring6);
                                    Unit unit5 = Unit.INSTANCE;
                                    $this$parseInline_yDS2shk_u24lambda_u2460.pop(index$iv);
                                    i = end2 + 2;
                                    $i$f$buildAnnotatedString = $i$f$buildAnnotatedString;
                                    end5 = end5;
                                } catch (Throwable th5) {
                                    $this$parseInline_yDS2shk_u24lambda_u2460.pop(index$iv);
                                    throw th5;
                                }
                            }
                        }
                    }
                }
                int end7 = i + 1;
                if (end7 < len) {
                    String strSubstring7 = text.substring(i, i + 2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring7, "substring(...)");
                    if (Intrinsics.areEqual(strSubstring7, "~~") && (end = StringsKt.indexOf$default((CharSequence) text, "~~", i + 2, false, 4, (Object) null)) > i) {
                        SpanStyle style$iv5 = new SpanStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, TextDecoration.INSTANCE.getLineThrough(), (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 61439, (DefaultConstructorMarker) null);
                        int index$iv5 = $this$parseInline_yDS2shk_u24lambda_u2460.pushStyle(style$iv5);
                        try {
                            String strSubstring8 = text.substring(i + 2, end);
                            Intrinsics.checkNotNullExpressionValue(strSubstring8, "substring(...)");
                            $this$parseInline_yDS2shk_u24lambda_u2460.append(strSubstring8);
                            Unit unit6 = Unit.INSTANCE;
                            $this$parseInline_yDS2shk_u24lambda_u2460.pop(index$iv5);
                            i = end + 2;
                            $i$f$buildAnnotatedString = $i$f$buildAnnotatedString;
                            end5 = end5;
                        } catch (Throwable th6) {
                            $this$parseInline_yDS2shk_u24lambda_u2460.pop(index$iv5);
                            throw th6;
                        }
                    }
                }
                int end8 = text.charAt(i);
                if ((end8 == 42 || text.charAt(i) == '_') && (i + 1 >= len || text.charAt(i + 1) != text.charAt(i))) {
                    char delim = text.charAt(i);
                    int end9 = StringsKt.indexOf$default((CharSequence) text, delim, i + 1, false, 4, (Object) null);
                    if (end9 > i && end9 > i + 1) {
                        SpanStyle style$iv6 = new SpanStyle(0L, 0L, (FontWeight) null, FontStyle.m7490boximpl(FontStyle.INSTANCE.m7499getItalic_LCdwA()), (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65527, (DefaultConstructorMarker) null);
                        int index$iv6 = $this$parseInline_yDS2shk_u24lambda_u2460.pushStyle(style$iv6);
                        try {
                            String strSubstring9 = text.substring(i + 1, end9);
                            Intrinsics.checkNotNullExpressionValue(strSubstring9, "substring(...)");
                            $this$parseInline_yDS2shk_u24lambda_u2460.append(strSubstring9);
                            Unit unit7 = Unit.INSTANCE;
                            $this$parseInline_yDS2shk_u24lambda_u2460.pop(index$iv6);
                            i = end9 + 1;
                            $i$f$buildAnnotatedString = $i$f$buildAnnotatedString;
                            end5 = end5;
                        } catch (Throwable th7) {
                            $this$parseInline_yDS2shk_u24lambda_u2460.pop(index$iv6);
                            throw th7;
                        }
                    }
                }
                char delim2 = text.charAt(i);
                if (delim2 != '&' || (pairEntityAt = InlineHtmlTags.INSTANCE.entityAt(text, i)) == null) {
                    if (text.charAt(i) == '<' && InlineHtmlTags.INSTANCE.mayStartTag(text, i)) {
                        int br = InlineHtmlTags.INSTANCE.brLength(text, i);
                        if (br > 0) {
                            $this$parseInline_yDS2shk_u24lambda_u2460.append('\n');
                            i = InlineHtmlTags.INSTANCE.afterBr(text, i, br);
                            $i$f$buildAnnotatedString = $i$f$buildAnnotatedString;
                            end5 = end5;
                        } else {
                            InlineHtmlTags.Open open = InlineHtmlTags.INSTANCE.openAt(text, i);
                            if (open != null) {
                                if (lazyPairs2 == null) {
                                    InlineHtmlTags.LazyPairs it = new InlineHtmlTags.LazyPairs(text);
                                    lazyPairs = it;
                                    lazyPairs2 = it;
                                } else {
                                    lazyPairs = lazyPairs2;
                                }
                                close = lazyPairs2.closeOf(i);
                            } else {
                                lazyPairs = lazyPairs2;
                                close = -1;
                            }
                            if (open == null || close == -1) {
                                lazyPairs2 = lazyPairs;
                            } else {
                                String content = text.substring(open.getLength() + i, close);
                                Intrinsics.checkNotNullExpressionValue(content, "substring(...)");
                                if (open.getKind() == InlineHtmlTags.Kind.CODE) {
                                    SpanStyle style$iv7 = new SpanStyle(inlineCodeColor, TextUnitKt.getSp(((double) TextUnit.m8140getValueimpl(baseStyle.m7411getFontSizeXSAIIZE())) * 0.85d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.INSTANCE.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, inlineCodeBg, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 63452, (DefaultConstructorMarker) null);
                                    int index$iv7 = $this$parseInline_yDS2shk_u24lambda_u2460.pushStyle(style$iv7);
                                    try {
                                        $this$parseInline_yDS2shk_u24lambda_u2460.append(content);
                                        Unit unit8 = Unit.INSTANCE;
                                        $this$parseInline_yDS2shk_u24lambda_u2460.pop(index$iv7);
                                    } catch (Throwable th8) {
                                        $this$parseInline_yDS2shk_u24lambda_u2460.pop(index$iv7);
                                        throw th8;
                                    }
                                } else {
                                    SpanStyle style$iv8 = inlineHtmlStyle(open.getKind());
                                    int index$iv8 = $this$parseInline_yDS2shk_u24lambda_u2460.pushStyle(style$iv8);
                                    try {
                                        $this$parseInline_yDS2shk_u24lambda_u2460.append(m11281parseInlineyDS2shk(content, color, baseStyle, inlineCodeBg, inlineCodeColor, linkColor, linkListener));
                                        Unit unit9 = Unit.INSTANCE;
                                        $this$parseInline_yDS2shk_u24lambda_u2460.pop(index$iv8);
                                    } catch (Throwable th9) {
                                        $this$parseInline_yDS2shk_u24lambda_u2460.pop(index$iv8);
                                        throw th9;
                                    }
                                }
                                i = InlineHtmlTags.INSTANCE.closeEnd(text, close, open);
                                lazyPairs2 = lazyPairs;
                                $i$f$buildAnnotatedString = $i$f$buildAnnotatedString;
                                end5 = end5;
                            }
                        }
                    }
                    $this$parseInline_yDS2shk_u24lambda_u2460.append(text.charAt(i));
                    i++;
                    $i$f$buildAnnotatedString = $i$f$buildAnnotatedString;
                    end5 = end5;
                } else {
                    $this$parseInline_yDS2shk_u24lambda_u2460.append(pairEntityAt.getFirst());
                    i += pairEntityAt.getSecond().intValue();
                    $i$f$buildAnnotatedString = $i$f$buildAnnotatedString;
                    end5 = end5;
                }
            } else {
                SpanStyle style$iv9 = new SpanStyle(inlineCodeColor, TextUnitKt.getSp(((double) TextUnit.m8140getValueimpl(baseStyle.m7411getFontSizeXSAIIZE())) * 0.85d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.INSTANCE.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, inlineCodeBg, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 63452, (DefaultConstructorMarker) null);
                int index$iv9 = $this$parseInline_yDS2shk_u24lambda_u2460.pushStyle(style$iv9);
                int $i$f$buildAnnotatedString3 = $i$f$buildAnnotatedString;
                int $i$f$buildAnnotatedString4 = i + 1;
                try {
                    String strSubstring10 = text.substring($i$f$buildAnnotatedString4, end4);
                    Intrinsics.checkNotNullExpressionValue(strSubstring10, "substring(...)");
                    $this$parseInline_yDS2shk_u24lambda_u2460.append(strSubstring10);
                    Unit unit10 = Unit.INSTANCE;
                    $this$parseInline_yDS2shk_u24lambda_u2460.pop(index$iv9);
                    i = end4 + 1;
                    $i$f$buildAnnotatedString = $i$f$buildAnnotatedString3;
                } catch (Throwable th10) {
                    $this$parseInline_yDS2shk_u24lambda_u2460.pop(index$iv9);
                    throw th10;
                }
            }
        }
        return $this$parseInline_yDS2shk_u24lambda_u2460.toAnnotatedString();
    }

    private static final SpanStyle inlineHtmlStyle(InlineHtmlTags.Kind kind) {
        switch (WhenMappings.$EnumSwitchMapping$1[kind.ordinal()]) {
            case 1:
                return new SpanStyle(0L, 0L, FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65531, (DefaultConstructorMarker) null);
            case 2:
                return new SpanStyle(0L, 0L, (FontWeight) null, FontStyle.m7490boximpl(FontStyle.INSTANCE.m7499getItalic_LCdwA()), (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65527, (DefaultConstructorMarker) null);
            case 3:
                return new SpanStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, TextDecoration.INSTANCE.getUnderline(), (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 61439, (DefaultConstructorMarker) null);
            case 4:
                return new SpanStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, TextDecoration.INSTANCE.getLineThrough(), (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 61439, (DefaultConstructorMarker) null);
            case 5:
                return new SpanStyle(0L, TextUnitKt.getEm(0.75d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, BaselineShift.m7674boximpl(BaselineShift.INSTANCE.m7685getSubscripty9eOQZs()), (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65277, (DefaultConstructorMarker) null);
            case 6:
                return new SpanStyle(0L, TextUnitKt.getEm(0.75d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, BaselineShift.m7674boximpl(BaselineShift.INSTANCE.m7686getSuperscripty9eOQZs()), (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65277, (DefaultConstructorMarker) null);
            case 7:
                return new SpanStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.INSTANCE.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65503, (DefaultConstructorMarker) null);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private static final File resolveMediaFile(String url) throws UnsupportedEncodingException {
        File hostFile;
        if (StringsKt.isBlank(url)) {
            return null;
        }
        String stripped = StringsKt.substringBefore$default(url, '?', (String) null, 2, (Object) null);
        boolean z = false;
        if (StringsKt.startsWith$default(stripped, "minis://", false, 2, (Object) null)) {
            String decoded = URLDecoder.decode(StringsKt.removePrefix(stripped, (CharSequence) "minis://"), ACRAConstants.UTF8);
            hostFile = PRootKernel.INSTANCE.resolveHostPath("/var/minis/" + decoded);
        } else if (StringsKt.startsWith$default(stripped, "file://", false, 2, (Object) null)) {
            String path = Uri.parse(stripped).getPath();
            if (path == null) {
                return null;
            }
            hostFile = new File(path);
        } else {
            hostFile = StringsKt.startsWith$default(stripped, "/", false, 2, (Object) null) ? new File(stripped) : null;
        }
        if (hostFile != null) {
            File it = hostFile;
            if (it.exists() && it.isFile()) {
                z = true;
            }
        }
        boolean ok = z;
        Log.d("MdMedia", "resolveMediaFile url=" + url + " -> host=" + (hostFile != null ? hostFile.getAbsolutePath() : null) + " exists=" + ok);
        if (hostFile == null || !ok) {
            return null;
        }
        return hostFile;
    }

    private static final String filenameFromUrl(String url) {
        String stripped = StringsKt.substringBefore$default(url, '?', (String) null, 2, (Object) null);
        String last = StringsKt.substringAfterLast$default(stripped, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
        try {
            String strDecode = URLDecoder.decode(last, ACRAConstants.UTF8);
            Intrinsics.checkNotNull(strDecode);
            return strDecode;
        } catch (Throwable th) {
            return last;
        }
    }

    private static final void openMediaExternally(Context context, File file, String mime) {
        Uri uri;
        Log.d("MdMedia", "openMediaExternally file=" + file.getAbsolutePath() + " mime=" + mime);
        String authority = context.getPackageName() + ".fileprovider";
        try {
            uri = FileProvider.getUriForFile(context, authority, file);
        } catch (Throwable th) {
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
        } catch (Throwable th2) {
        }
    }

    private static final void MinisImageBlock(final MarkdownParser.Block.Image block, Composer $composer, final int $changed) {
        Object model;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(543957564);
        ComposerKt.sourceInformation($composer3, "C(MinisImageBlock)807@31314L11,808@31377L11,812@31704L7,813@31772L7,814@31821L313,821@32139L437:MarkdownText.kt#vlnu6r");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(block) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(543957564, $dirty2, -1, "com.openminis.app.ui.markdown.MinisImageBlock (MarkdownText.kt:806)");
            }
            long surfaceBg = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceVariant();
            long outline = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutline();
            long borderColor = Color.m5201copywmQWz5c(outline, (14 & 1) != 0 ? Color.m5205getAlphaimpl(outline) : 0.3f, (14 & 2) != 0 ? Color.m5209getRedimpl(outline) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(outline) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(outline) : 0.0f);
            ProvidableCompositionLocal<String> localMarkdownSessionId = StreamingMarkdownTextKt.getLocalMarkdownSessionId();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localMarkdownSessionId);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            String sessionId = (String) objConsume;
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context context = (Context) objConsume2;
            String url = block.getUrl();
            $composer3.startReplaceGroup(1684344748);
            ComposerKt.sourceInformation($composer3, "CC(remember):MarkdownText.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(url) | $composer3.changed(sessionId);
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                model = (sessionId == null || !StringsKt.startsWith$default(block.getUrl(), "minis://", false, 2, (Object) null)) ? block.getUrl() : ImageRequest.Builder.setParameter$default(new ImageRequest.Builder(context).data(block.getUrl()), MinisImageFetcher.SESSION_PARAM, sessionId, null, 4, null).build();
                $composer3.updateRememberedValue(model);
            } else {
                model = it$iv;
            }
            $composer3.endReplaceGroup();
            String alt = block.getAlt();
            if (alt.length() == 0) {
                alt = filenameFromUrl(block.getUrl());
            }
            $composer2 = $composer3;
            SingletonAsyncImageKt.m8454AsyncImagegl8XCv8(model, alt, PaddingKt.m837paddingVpY3zN4$default(BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m875heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(360), 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8))), surfaceBg, null, 2, null), Dp.m7946constructorimpl((float) 0.5d), borderColor, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8))), 0.0f, Dp.m7946constructorimpl(4), 1, null), null, null, null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, false, null, $composer3, 1572864, 0, 4024);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.markdown.MarkdownTextKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MarkdownTextKt.MinisImageBlock$lambda$67(block, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void MinisVideoBlock(final MarkdownParser.Block.Video block, Composer $composer, final int $changed) throws UnsupportedEncodingException {
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        Composer $composer2 = $composer.startRestartGroup(2030431804);
        ComposerKt.sourceInformation($composer2, "C(MinisVideoBlock)840@32842L7,841@32865L51,842@32936L50,843@33021L11,844@33084L11,845@33160L11,848@33363L845,848@33293L915,877@34485L89,870@34214L1900:MarkdownText.kt#vlnu6r");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(block) ? 4 : 2;
        }
        if (($dirty & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2030431804, $dirty, -1, "com.openminis.app.ui.markdown.MinisVideoBlock (MarkdownText.kt:838)");
            }
            Log.d("MdMedia", "MinisVideoBlock url=" + block.getUrl() + " alt=" + block.getAlt());
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context context = (Context) objConsume;
            String url = block.getUrl();
            $composer2.startReplaceGroup(938959366);
            ComposerKt.sourceInformation($composer2, "CC(remember):MarkdownText.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(url);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = resolveMediaFile(block.getUrl());
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final File file = (File) it$iv;
            $composer2.endReplaceGroup();
            String url2 = block.getUrl();
            $composer2.startReplaceGroup(938961637);
            ComposerKt.sourceInformation($composer2, "CC(remember):MarkdownText.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changed(url2);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = filenameFromUrl(block.getUrl());
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            String filename = (String) it$iv2;
            $composer2.endReplaceGroup();
            long surfaceBg = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceVariant();
            long outline = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutline();
            long borderColor = Color.m5201copywmQWz5c(outline, (14 & 1) != 0 ? Color.m5205getAlphaimpl(outline) : 0.3f, (14 & 2) != 0 ? Color.m5209getRedimpl(outline) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(outline) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(outline) : 0.0f);
            long captionColor = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant();
            String absolutePath = file != null ? file.getAbsolutePath() : null;
            $composer2.startReplaceGroup(938976096);
            ComposerKt.sourceInformation($composer2, "CC(remember):MarkdownText.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changedInstance(file);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = (Function2) new MarkdownTextKt$MinisVideoBlock$thumbnail$2$1(file, null);
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer2.endReplaceGroup();
            State thumbnail$delegate = SnapshotStateKt.produceState((Object) null, absolutePath, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) it$iv3, $composer2, 6);
            Modifier modifierM272borderxT4_qwU = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(4), 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8))), surfaceBg, null, 2, null), Dp.m7946constructorimpl((float) 0.5d), borderColor, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8)));
            $composer2.startReplaceGroup(939011244);
            ComposerKt.sourceInformation($composer2, "CC(remember):MarkdownText.kt#9igjgp");
            boolean invalid$iv4 = $composer2.changedInstance(file) | $composer2.changedInstance(context);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.markdown.MarkdownTextKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MarkdownTextKt.MinisVideoBlock$lambda$74$lambda$73(file, context);
                    }
                };
                $composer2.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = ClickableKt.m300clickableoSLSa3U(modifierM272borderxT4_qwU, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv4);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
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
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 46798501, "C881@34592L813,903@35414L694:MarkdownText.kt#vlnu6r");
            Modifier modifier$iv2 = SizeKt.m874heightInVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(LaunchApp.MAX_WAIT_S), Dp.m7946constructorimpl(SessionEnteringDots.EXIT_MS));
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv2 = (54 << 3) & 112;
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
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i4 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -5669708, "C896@35145L250:MarkdownText.kt#vlnu6r");
            Bitmap thumb = MinisVideoBlock$lambda$71(thumbnail$delegate);
            $composer2.startReplaceGroup(969649222);
            ComposerKt.sourceInformation($composer2, "889@34860L258");
            if (thumb != null) {
                ImageBitmap imageBitmapAsImageBitmap = AndroidImageBitmap_androidKt.asImageBitmap(thumb);
                String alt = block.getAlt();
                if (alt.length() == 0) {
                    alt = filename;
                }
                ImageKt.m326Image5hnEew(imageBitmapAsImageBitmap, alt, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, $composer2, 24960, 232);
            }
            $composer2.endReplaceGroup();
            ImageVector playCircleFilled = PlayCircleFilledKt.getPlayCircleFilled(Icons.Filled.INSTANCE);
            long jM5240getWhite0d7_KjU = Color.INSTANCE.m5240getWhite0d7_KjU();
            IconKt.m2682Iconww6aTOc(playCircleFilled, "Play video", SizeKt.m873height3ABfNKs(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(56)), Dp.m7946constructorimpl(56)), Color.m5201copywmQWz5c(jM5240getWhite0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5240getWhite0d7_KjU) : 0.9f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5240getWhite0d7_KjU) : 0.0f), $composer2, 3504, 0);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Modifier modifier$iv3 = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(6));
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv3 = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function1 = constructor3;
                $composer2.createNode(function1);
            } else {
                function1 = constructor3;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i6 = ((390 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -4839714, "C909@35630L216,917@35936L10,915@35859L239:MarkdownText.kt#vlnu6r");
            IconKt.m2682Iconww6aTOc(VideocamKt.getVideocam(Icons.Filled.INSTANCE), (String) null, SizeKt.m873height3ABfNKs(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), Dp.m7946constructorimpl(14)), captionColor, $composer2, 432, 0);
            TextKt.m3225Text4IGK_g(filename, PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 0.0f, 0.0f, 14, null), captionColor, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 48, 3072, 57336);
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
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.markdown.MarkdownTextKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MarkdownTextKt.MinisVideoBlock$lambda$79(block, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Bitmap MinisVideoBlock$lambda$71(State<Bitmap> state) {
        Object thisObj$iv = state.getValue();
        return (Bitmap) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MinisVideoBlock$lambda$74$lambda$73(File $file, Context $context) {
        if ($file != null) {
            openMediaExternally($context, $file, "video/*");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private static final void MinisAudioBlock(final MarkdownParser.Block.Audio block, Composer $composer, final int $changed) throws UnsupportedEncodingException {
        MediaPlayer $this$MinisAudioBlock_u24lambda_u2483_u24lambda_u2482;
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        int durationMs;
        final float progress;
        Composer $composer2 = $composer.startRestartGroup(1917445980);
        ComposerKt.sourceInformation($composer2, "C(MinisAudioBlock)930@36263L51,931@36334L50,934@36480L198,939@36708L79,939@36683L104,943@36810L34,944@36867L30,948@37034L233,948@37008L259,955@37297L336,955@37272L361,965@37664L11,966@37715L11,967@37775L11,968@37838L11,969@37908L7,978@38212L374,971@37921L2429:MarkdownText.kt#vlnu6r");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(block) ? 4 : 2;
        }
        if (($dirty & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1917445980, $dirty, -1, "com.openminis.app.ui.markdown.MinisAudioBlock (MarkdownText.kt:929)");
            }
            String url = block.getUrl();
            $composer2.startReplaceGroup(-500132085);
            ComposerKt.sourceInformation($composer2, "CC(remember):MarkdownText.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(url);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = resolveMediaFile(block.getUrl());
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final File file = (File) it$iv;
            $composer2.endReplaceGroup();
            String url2 = block.getUrl();
            $composer2.startReplaceGroup(-500129814);
            ComposerKt.sourceInformation($composer2, "CC(remember):MarkdownText.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changed(url2);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = filenameFromUrl(block.getUrl());
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            String str = (String) it$iv2;
            $composer2.endReplaceGroup();
            String absolutePath = file != null ? file.getAbsolutePath() : null;
            $composer2.startReplaceGroup(-500124994);
            ComposerKt.sourceInformation($composer2, "CC(remember):MarkdownText.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changed(absolutePath);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                if (file == null) {
                    $this$MinisAudioBlock_u24lambda_u2483_u24lambda_u2482 = null;
                } else {
                    try {
                        $this$MinisAudioBlock_u24lambda_u2483_u24lambda_u2482 = new MediaPlayer();
                        $this$MinisAudioBlock_u24lambda_u2483_u24lambda_u2482.setDataSource(file.getAbsolutePath());
                        $this$MinisAudioBlock_u24lambda_u2483_u24lambda_u2482.prepare();
                    } catch (Throwable th) {
                        $this$MinisAudioBlock_u24lambda_u2483_u24lambda_u2482 = null;
                    }
                }
                $composer2.updateRememberedValue($this$MinisAudioBlock_u24lambda_u2483_u24lambda_u2482);
                it$iv3 = $this$MinisAudioBlock_u24lambda_u2483_u24lambda_u2482;
            }
            final MediaPlayer player = (MediaPlayer) it$iv3;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-500117817);
            ComposerKt.sourceInformation($composer2, "CC(remember):MarkdownText.kt#9igjgp");
            boolean invalid$iv4 = $composer2.changedInstance(player);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.markdown.MarkdownTextKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MarkdownTextKt.MinisAudioBlock$lambda$86$lambda$85(player, (DisposableEffectScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv3);
                it$iv4 = value$iv3;
            }
            $composer2.endReplaceGroup();
            EffectsKt.DisposableEffect(player, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) it$iv4, $composer2, 0);
            $composer2.startReplaceGroup(-500114598);
            ComposerKt.sourceInformation($composer2, "CC(remember):MarkdownText.kt#9igjgp");
            Object it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv5 = mutableStateMutableStateOf$default;
            }
            final MutableState isPlaying$delegate = (MutableState) it$iv5;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-500112778);
            ComposerKt.sourceInformation($composer2, "CC(remember):MarkdownText.kt#9igjgp");
            Object it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                $composer2.updateRememberedValue(mutableStateMutableStateOf$default2);
                it$iv6 = mutableStateMutableStateOf$default2;
            }
            final MutableState positionMs$delegate = (MutableState) it$iv6;
            $composer2.endReplaceGroup();
            int durationMs2 = player != null ? player.getDuration() : 0;
            Boolean boolValueOf = Boolean.valueOf(MinisAudioBlock$lambda$88(isPlaying$delegate));
            $composer2.startReplaceGroup(-500107231);
            ComposerKt.sourceInformation($composer2, "CC(remember):MarkdownText.kt#9igjgp");
            boolean invalid$iv5 = $composer2.changedInstance(player);
            Object it$iv7 = $composer2.rememberedValue();
            if (invalid$iv5 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = (Function2) new MarkdownTextKt$MinisAudioBlock$2$1(player, isPlaying$delegate, positionMs$delegate, null);
                $composer2.updateRememberedValue(value$iv4);
                it$iv7 = value$iv4;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv7, $composer2, 0);
            $composer2.startReplaceGroup(-500098712);
            ComposerKt.sourceInformation($composer2, "CC(remember):MarkdownText.kt#9igjgp");
            boolean invalid$iv6 = $composer2.changedInstance(player);
            Object it$iv8 = $composer2.rememberedValue();
            if (invalid$iv6 || it$iv8 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = new Function1() { // from class: com.openminis.app.ui.markdown.MarkdownTextKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MarkdownTextKt.MinisAudioBlock$lambda$97$lambda$96(player, isPlaying$delegate, positionMs$delegate, (DisposableEffectScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv5);
                it$iv8 = value$iv5;
            }
            $composer2.endReplaceGroup();
            EffectsKt.DisposableEffect(player, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) it$iv8, $composer2, 0);
            long tint = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary();
            long subtle = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant();
            long cardBg = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceVariant();
            long outline = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutline();
            long borderColor = Color.m5201copywmQWz5c(outline, (14 & 1) != 0 ? Color.m5205getAlphaimpl(outline) : 0.3f, (14 & 2) != 0 ? Color.m5209getRedimpl(outline) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(outline) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(outline) : 0.0f);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context context = (Context) objConsume;
            int durationMs3 = durationMs2;
            Modifier modifierM272borderxT4_qwU = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(4), 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), cardBg, null, 2, null), Dp.m7946constructorimpl((float) 0.5d), borderColor, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)));
            boolean z = file != null;
            $composer2.startReplaceGroup(-500069394);
            ComposerKt.sourceInformation($composer2, "CC(remember):MarkdownText.kt#9igjgp");
            boolean invalid$iv7 = $composer2.changedInstance(player) | $composer2.changedInstance(file) | $composer2.changedInstance(context);
            Object it$iv9 = $composer2.rememberedValue();
            if (invalid$iv7 || it$iv9 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.markdown.MarkdownTextKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MarkdownTextKt.MinisAudioBlock$lambda$100$lambda$99(player, file, context, isPlaying$delegate);
                    }
                };
                $composer2.updateRememberedValue(value$iv6);
                it$iv9 = value$iv6;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierM272borderxT4_qwU, (15 & 1) != 0 ? true : z, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv9), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(10));
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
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
            int i2 = ((384 >> 6) & 112) | 6;
            RowScope $this$MinisAudioBlock_u24lambda_u24105 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 356270571, "C990@38743L192,996@38944L1133,1026@40086L258:MarkdownText.kt#vlnu6r");
            IconKt.m2682Iconww6aTOc(AudiotrackKt.getAudiotrack(Icons.Filled.INSTANCE), (String) null, SizeKt.m873height3ABfNKs(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), Dp.m7946constructorimpl(18)), subtle, $composer2, 432, 0);
            Modifier modifier$iv2 = PaddingKt.m837paddingVpY3zN4$default(RowScope.weight$default($this$MinisAudioBlock_u24lambda_u24105, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m7946constructorimpl(10), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            int $i$f$Column = ((0 >> 3) & 14) | ((0 >> 3) & 112);
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, $i$f$Column);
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
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i4 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -895745708, "C1003@39181L10,1004@39241L11,1001@39082L225,1009@39461L29,1008@39409L328:MarkdownText.kt#vlnu6r");
            String alt = block.getAlt();
            if (alt.length() == 0) {
                alt = str;
            }
            TextKt.m3225Text4IGK_g(alt, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 3072, 57338);
            if (durationMs3 > 0) {
                durationMs = durationMs3;
                progress = MinisAudioBlock$lambda$91(positionMs$delegate) / durationMs;
            } else {
                durationMs = durationMs3;
                progress = 0.0f;
            }
            $composer2.startReplaceGroup(2049326131);
            ComposerKt.sourceInformation($composer2, "CC(remember):MarkdownText.kt#9igjgp");
            boolean invalid$iv8 = $composer2.changed(progress);
            Object it$iv10 = $composer2.rememberedValue();
            if (invalid$iv8 || it$iv10 == Composer.INSTANCE.getEmpty()) {
                Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.markdown.MarkdownTextKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(MarkdownTextKt.MinisAudioBlock$lambda$105$lambda$104$lambda$103$lambda$102(progress));
                    }
                };
                $composer2.updateRememberedValue(value$iv7);
                it$iv10 = value$iv7;
            }
            $composer2.endReplaceGroup();
            ProgressIndicatorKt.m2903LinearProgressIndicatorGJbTh5U((Function0) it$iv10, SizeKt.m873height3ABfNKs(PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(4), 0.0f, 0.0f, 13, null), Dp.m7946constructorimpl(3)), tint, Color.m5201copywmQWz5c(tint, (14 & 1) != 0 ? Color.m5205getAlphaimpl(tint) : 0.2f, (14 & 2) != 0 ? Color.m5209getRedimpl(tint) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(tint) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(tint) : 0.0f), 0, 0.0f, null, $composer2, 48, 112);
            $composer2.startReplaceGroup(2049335667);
            ComposerKt.sourceInformation($composer2, "1020@39916L10,1018@39788L265");
            if (durationMs > 0) {
                TextKt.m3225Text4IGK_g(formatMs(MinisAudioBlock$lambda$91(positionMs$delegate)) + " / " + formatMs(durationMs), PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(2), 0.0f, 0.0f, 13, null), subtle, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), $composer2, 48, 0, 65528);
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            IconKt.m2682Iconww6aTOc(MinisAudioBlock$lambda$88(isPlaying$delegate) ? PauseKt.getPause(Icons.Filled.INSTANCE) : PlayArrowKt.getPlayArrow(Icons.Filled.INSTANCE), MinisAudioBlock$lambda$88(isPlaying$delegate) ? "Pause" : "Play", SizeKt.m873height3ABfNKs(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(28)), Dp.m7946constructorimpl(28)), tint, $composer2, 384, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.markdown.MarkdownTextKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MarkdownTextKt.MinisAudioBlock$lambda$106(block, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult MinisAudioBlock$lambda$86$lambda$85(final MediaPlayer $player, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.markdown.MarkdownTextKt$MinisAudioBlock$lambda$86$lambda$85$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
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
    public static final boolean MinisAudioBlock$lambda$88(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MinisAudioBlock$lambda$89(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final int MinisAudioBlock$lambda$91(MutableState<Integer> mutableState) {
        MutableState<Integer> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MinisAudioBlock$lambda$92(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult MinisAudioBlock$lambda$97$lambda$96(final MediaPlayer $player, final MutableState $isPlaying$delegate, final MutableState $positionMs$delegate, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        MediaPlayer.OnCompletionListener listener = new MediaPlayer.OnCompletionListener() { // from class: com.openminis.app.ui.markdown.MarkdownTextKt$$ExternalSyntheticLambda1
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer) {
                MarkdownTextKt.MinisAudioBlock$lambda$97$lambda$96$lambda$94($player, $isPlaying$delegate, $positionMs$delegate, mediaPlayer);
            }
        };
        if ($player != null) {
            $player.setOnCompletionListener(listener);
        }
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.markdown.MarkdownTextKt$MinisAudioBlock$lambda$97$lambda$96$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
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
    public static final void MinisAudioBlock$lambda$97$lambda$96$lambda$94(MediaPlayer $player, MutableState $isPlaying$delegate, MutableState $positionMs$delegate, MediaPlayer it) {
        MinisAudioBlock$lambda$89($isPlaying$delegate, false);
        MinisAudioBlock$lambda$92($positionMs$delegate, 0);
        if ($player != null) {
            try {
                $player.seekTo(0);
            } catch (Throwable th) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MinisAudioBlock$lambda$100$lambda$99(MediaPlayer $player, File $file, Context $context, MutableState $isPlaying$delegate) {
        if ($player == null) {
            if ($file != null) {
                openMediaExternally($context, $file, "audio/*");
            }
        } else if (MinisAudioBlock$lambda$88($isPlaying$delegate)) {
            try {
                $player.pause();
            } catch (Throwable th) {
            }
            MinisAudioBlock$lambda$89($isPlaying$delegate, false);
        } else {
            try {
                $player.start();
                MinisAudioBlock$lambda$89($isPlaying$delegate, true);
            } catch (Throwable th2) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float MinisAudioBlock$lambda$105$lambda$104$lambda$103$lambda$102(float $progress) {
        return RangesKt.coerceIn($progress, 0.0f, 1.0f);
    }

    private static final String formatMs(int ms) {
        if (ms <= 0) {
            return "0:00";
        }
        int totalSec = ms / 1000;
        int m = totalSec / 60;
        int s = totalSec % 60;
        String str = String.format("%d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(m), Integer.valueOf(s)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
