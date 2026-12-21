package com.openminis.app.ui.chat.share;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.pdf.PdfDocument;
import android.view.KeyEvent;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ViewRootForTest;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfigurationKt;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsOwner;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.unit.Dp;
import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import com.openminis.app.ui.chat.AssistantBlock;
import com.openminis.app.ui.chat.ChatMessage;
import com.openminis.app.ui.chat.StreamingMarkdownTextKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.theme.ChatColorsKt;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ChatExportRenderer.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 @2\u00020\u0001:\u0003>?@B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012(\u0010\u0004\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJh\u0010\r\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00060\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00062\u0006\u0010\u0013\u001a\u00020\u00072\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0015\u001a\u00020\u00162\u0018\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\u0005H\u0086@¢\u0006\u0002\u0010\u0019J\u001e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0018H\u0082@¢\u0006\u0002\u0010\u001fJP\u0010 \u001a\u00020\u000e2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00062\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010$\u001a\u00020%2\u0018\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\u0005H\u0082@¢\u0006\u0004\b&\u0010'Jf\u0010(\u001a\u0010\u0012\u0004\u0012\u00020#\u0012\u0006\u0012\u0004\u0018\u00010\u000e0)2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00062\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010$\u001a\u00020%2\u0006\u0010*\u001a\u00020#2\u0018\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\u0005H\u0082@¢\u0006\u0004\b+\u0010,JX\u0010-\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0\u00060.2\u0012\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00060\u00062\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00120.2\u0006\u00101\u001a\u00020#2\u0006\u00102\u001a\u000203H\u0082@¢\u0006\u0002\u00104JX\u00105\u001a\u00020\u000e2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00062\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010$\u001a\u00020%2\u0006\u00106\u001a\u00020%2\u0018\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\u0005H\u0082@¢\u0006\u0004\b7\u00108J(\u00109\u001a\b\u0012\u0004\u0012\u00020#0\u00062\u0006\u0010:\u001a\u00020\u001b2\b\u0010;\u001a\u0004\u0018\u00010<2\u0006\u0010=\u001a\u00020#H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R2\u0010\u0004\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f¨\u0006A"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatExportRenderer;", "", "stage", "Lcom/openminis/app/ui/chat/share/ChatExportStage;", "prewarmMarkdown", "Lkotlin/Function2;", "", "", "Lkotlin/coroutines/Continuation;", "", "<init>", "(Lcom/openminis/app/ui/chat/share/ChatExportStage;Lkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "render", "Lcom/openminis/app/ui/chat/share/ChatExportRenderer$Result;", "groups", "Lcom/openminis/app/ui/chat/share/ChatShareCell;", "messages", "Lcom/openminis/app/ui/chat/ChatMessage;", ChatSearchUnits.TITLE, "subtitle", "options", "Lcom/openminis/app/ui/chat/share/ChatExportOptions;", NotificationCompat.CATEGORY_PROGRESS, "", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lcom/openminis/app/ui/chat/share/ChatExportOptions;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "layOut", "Lcom/openminis/app/ui/chat/share/ChatExportStage$Laid;", "part", "Lcom/openminis/app/ui/chat/share/ChatExportRenderer$Part;", "widthPx", "(Lcom/openminis/app/ui/chat/share/ChatExportRenderer$Part;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "renderImage", "parts", "canvasDp", "", "pageColor", "Landroidx/compose/ui/graphics/Color;", "renderImage-Bx497Mc", "(Ljava/util/List;FLjava/lang/String;JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "drawImage", "Lkotlin/Pair;", "scale", "drawImage-ww6aTOc", "(Ljava/util/List;FLjava/lang/String;JFLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tableChunks", "", "Lcom/openminis/app/ui/chat/share/ChatShareTableChunk;", "byId", "base", "dark", "", "(Ljava/util/List;Ljava/util/Map;FZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "renderPdf", "footerColor", "renderPdf-ZkgLGzA", "(Ljava/util/List;FLjava/lang/String;JJLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "collectBreaks", "laid", "sink", "Lcom/openminis/app/ui/chat/share/ChatExportBreakSink;", "density", "Result", "Part", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatExportRenderer {
    private static final long BASE_SETTLE_MS = 150;
    private static final float HEADER_GAP = 8.0f;
    public static final float MARGIN = 8.0f;
    private static final long MEDIA_SETTLE_MS = 700;
    private static final float PDF_FOOTER = 22.0f;
    private static final int STRIP_PX = 1024;
    public static final float UNIT_GAP = 18.0f;
    private final Function2<List<String>, Continuation<? super Unit>, Object> prewarmMarkdown;
    private final ChatExportStage stage;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ChatExportRenderer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ChatExportOptions.Format.values().length];
            try {
                iArr[ChatExportOptions.Format.IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ChatExportOptions.Format.PDF.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.share.ChatExportRenderer$layOut$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatExportRenderer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.share.ChatExportRenderer", f = "ChatExportRenderer.kt", i = {0, 0, 0}, l = {425, 426}, m = "layOut", n = {"this", "part", "widthPx"}, s = {"L$0", "L$1", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatExportRenderer.this.layOut(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.share.ChatExportRenderer$render$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatExportRenderer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.share.ChatExportRenderer", f = "ChatExportRenderer.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 2, 2}, l = {358, 413, 414}, m = "render", n = {"this", "messages", ChatSearchUnits.TITLE, "subtitle", "options", NotificationCompat.CATEGORY_PROGRESS, "byId", AppsAfterTask.KEY_KEPT, "chunks", "started", "pageColor", "base", "options", "started", "options", "started"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "J$0", "J$1", "F$0", "L$0", "J$0", "L$0", "J$0"})
    static final class C18701 extends ContinuationImpl {
        float F$0;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C18701(Continuation<? super C18701> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatExportRenderer.this.render(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.share.ChatExportRenderer$tableChunks$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatExportRenderer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.share.ChatExportRenderer", f = "ChatExportRenderer.kt", i = {0, 0, 0, 0, 0}, l = {616}, m = "tableChunks", n = {"this", "splits", "naturals", "base", "contentWidth"}, s = {"L$0", "L$1", "L$2", "F$0", "F$1"})
    static final class C18711 extends ContinuationImpl {
        float F$0;
        float F$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C18711(Continuation<? super C18711> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatExportRenderer.this.tableChunks(null, null, 0.0f, false, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChatExportRenderer(ChatExportStage stage, Function2<? super List<String>, ? super Continuation<? super Unit>, ? extends Object> prewarmMarkdown) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(prewarmMarkdown, "prewarmMarkdown");
        this.stage = stage;
        this.prewarmMarkdown = prewarmMarkdown;
    }

    /* JADX INFO: compiled from: ChatExportRenderer.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatExportRenderer$Result;", "", "file", "Ljava/io/File;", "width", "", "height", "scale", "", "pageCount", "units", "<init>", "(Ljava/io/File;IIFII)V", "getFile", "()Ljava/io/File;", "getWidth", "()I", "getHeight", "getScale", "()F", "getPageCount", "getUnits", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Result {
        public static final int $stable = 8;
        private final File file;
        private final int height;
        private final int pageCount;
        private final float scale;
        private final int units;
        private final int width;

        public Result(File file, int width, int height, float scale, int pageCount, int units) {
            Intrinsics.checkNotNullParameter(file, "file");
            this.file = file;
            this.width = width;
            this.height = height;
            this.scale = scale;
            this.pageCount = pageCount;
            this.units = units;
        }

        public final File getFile() {
            return this.file;
        }

        public final int getWidth() {
            return this.width;
        }

        public final int getHeight() {
            return this.height;
        }

        public final float getScale() {
            return this.scale;
        }

        public final int getPageCount() {
            return this.pageCount;
        }

        public final int getUnits() {
            return this.units;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ChatExportRenderer.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001BD\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u0011\u0010\u000b\u001a\r\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001e\u0010\u000b\u001a\r\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000e¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatExportRenderer$Part;", "", "markdown", "", "", "minSettleMs", "", "sink", "Lcom/openminis/app/ui/chat/share/ChatExportBreakSink;", "gapBefore", "", "content", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "<init>", "(Ljava/util/List;JLcom/openminis/app/ui/chat/share/ChatExportBreakSink;FLkotlin/jvm/functions/Function2;)V", "getMarkdown", "()Ljava/util/List;", "getMinSettleMs", "()J", "getSink", "()Lcom/openminis/app/ui/chat/share/ChatExportBreakSink;", "getGapBefore", "()F", "getContent", "()Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function2;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class Part {
        private final Function2<Composer, Integer, Unit> content;
        private final float gapBefore;
        private final List<String> markdown;
        private final long minSettleMs;
        private final ChatExportBreakSink sink;

        /* JADX WARN: Multi-variable type inference failed */
        public Part(List<String> markdown, long minSettleMs, ChatExportBreakSink sink, float gapBefore, Function2<? super Composer, ? super Integer, Unit> content) {
            Intrinsics.checkNotNullParameter(markdown, "markdown");
            Intrinsics.checkNotNullParameter(content, "content");
            this.markdown = markdown;
            this.minSettleMs = minSettleMs;
            this.sink = sink;
            this.gapBefore = gapBefore;
            this.content = content;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Part(List list, long j, ChatExportBreakSink chatExportBreakSink, float f, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            float f2;
            if ((i & 8) == 0) {
                f2 = f;
            } else {
                f2 = 0.0f;
            }
            this(list, j, chatExportBreakSink, f2, function2);
        }

        public final List<String> getMarkdown() {
            return this.markdown;
        }

        public final long getMinSettleMs() {
            return this.minSettleMs;
        }

        public final ChatExportBreakSink getSink() {
            return this.sink;
        }

        public final float getGapBefore() {
            return this.gapBefore;
        }

        public final Function2<Composer, Integer, Unit> getContent() {
            return this.content;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x050f  */
    /* JADX WARN: Code duplicated, block: B:103:0x0517  */
    /* JADX WARN: Code duplicated, block: B:107:0x053a  */
    /* JADX WARN: Code duplicated, block: B:109:0x0550  */
    /* JADX WARN: Code duplicated, block: B:110:0x0552  */
    /* JADX WARN: Code duplicated, block: B:112:0x0555  */
    /* JADX WARN: Code duplicated, block: B:117:0x057a  */
    /* JADX WARN: Code duplicated, block: B:119:0x0596  */
    /* JADX WARN: Code duplicated, block: B:122:0x05b7 A[LOOP:11: B:120:0x05b1->B:122:0x05b7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:124:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:129:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:131:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:138:0x062d  */
    /* JADX WARN: Code duplicated, block: B:141:0x0637  */
    /* JADX WARN: Code duplicated, block: B:143:0x0652 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:150:0x0667  */
    /* JADX WARN: Code duplicated, block: B:155:0x066f  */
    /* JADX WARN: Code duplicated, block: B:160:0x0683  */
    /* JADX WARN: Code duplicated, block: B:163:0x068d  */
    /* JADX WARN: Code duplicated, block: B:165:0x06a8  */
    /* JADX WARN: Code duplicated, block: B:173:0x06d2  */
    /* JADX WARN: Code duplicated, block: B:176:0x06d7 A[LOOP:12: B:161:0x0687->B:176:0x06d7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:180:0x06e2  */
    /* JADX WARN: Code duplicated, block: B:181:0x06e4  */
    /* JADX WARN: Code duplicated, block: B:184:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:186:0x0712  */
    /* JADX WARN: Code duplicated, block: B:187:0x0720  */
    /* JADX WARN: Code duplicated, block: B:189:0x0723  */
    /* JADX WARN: Code duplicated, block: B:190:0x0725  */
    /* JADX WARN: Code duplicated, block: B:196:0x0742  */
    /* JADX WARN: Code duplicated, block: B:199:0x0749  */
    /* JADX WARN: Code duplicated, block: B:200:0x074d  */
    /* JADX WARN: Code duplicated, block: B:202:0x0751  */
    /* JADX WARN: Code duplicated, block: B:203:0x0753  */
    /* JADX WARN: Code duplicated, block: B:205:0x0756  */
    /* JADX WARN: Code duplicated, block: B:206:0x0758  */
    /* JADX WARN: Code duplicated, block: B:210:0x0763  */
    /* JADX WARN: Code duplicated, block: B:211:0x0768  */
    /* JADX WARN: Code duplicated, block: B:216:0x07ff A[LOOP:14: B:214:0x07f9->B:216:0x07ff, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:219:0x0893  */
    /* JADX WARN: Code duplicated, block: B:221:0x0899  */
    /* JADX WARN: Code duplicated, block: B:223:0x08da A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:224:0x08db  */
    /* JADX WARN: Code duplicated, block: B:226:0x08df  */
    /* JADX WARN: Code duplicated, block: B:228:0x0916 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:229:0x0917  */
    /* JADX WARN: Code duplicated, block: B:244:0x0462 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:247:0x04b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:0x0558 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x05fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:260:0x06dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x06d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:262:0x066c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:263:0x066a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:? A[LOOP:13: B:139:0x0631->B:266:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x028e A[LOOP:0: B:57:0x0286->B:59:0x028e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:66:0x031d  */
    /* JADX WARN: Code duplicated, block: B:68:0x032c  */
    /* JADX WARN: Code duplicated, block: B:69:0x032f  */
    /* JADX WARN: Code duplicated, block: B:75:0x03c9 A[LOOP:3: B:73:0x03c3->B:75:0x03c9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:79:0x0429 A[LOOP:4: B:77:0x0423->B:79:0x0429, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:83:0x0457  */
    /* JADX WARN: Code duplicated, block: B:85:0x045f  */
    /* JADX WARN: Code duplicated, block: B:90:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:92:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:97:0x04d1 A[LOOP:7: B:95:0x04cb->B:97:0x04d1, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v19, types: [T, java.util.Map] */
    public final Object render(List<? extends List<ChatShareCell>> list, List<ChatMessage> list2, String str, List<String> list3, ChatExportOptions chatExportOptions, Function2<? super Integer, ? super Integer, Unit> function2, Continuation<? super Result> continuation) throws Throwable {
        C18701 c18701;
        ChatExportRenderer chatExportRenderer;
        List<String> list4;
        String str2;
        ChatExportOptions chatExportOptions2;
        long jM12725getBackground0d7_KjU;
        String str3;
        Ref.ObjectRef objectRef;
        List<ChatMessage> list5;
        Function2<? super Integer, ? super Integer, Unit> function3;
        long j;
        Ref.ObjectRef objectRef2;
        LinkedHashMap linkedHashMap;
        String str4;
        ChatExportOptions chatExportOptions3;
        Ref.ObjectRef objectRef3;
        long j2;
        float f;
        List<String> list6;
        List<? extends List<ChatShareCell>> list7;
        LinkedHashMap linkedHashMap2;
        Object objTableChunks;
        ChatExportRenderer chatExportRenderer2;
        List<ChatMessage> list8;
        long j3;
        Ref.ObjectRef objectRef4;
        Function2<? super Integer, ? super Integer, Unit> function4;
        float f2;
        T tEmptyMap;
        ArrayList arrayList;
        Iterator it;
        final float fCanvasWidth;
        float f3;
        int i;
        LinkedHashMap linkedHashMap3;
        int i2;
        List<? extends List<ChatShareCell>> list9;
        final float f4;
        ChatExportRenderer chatExportRenderer3;
        Object obj;
        Ref.ObjectRef objectRef5;
        int i3;
        ArrayList arrayList2;
        int i4;
        Iterator<T> it2;
        ArrayList arrayList3;
        ChatShareContent chatShareContent;
        ArrayList arrayList4;
        Iterator<T> it3;
        ArrayList arrayList5;
        HashMap map;
        int i5;
        int i6;
        HashMap map2;
        ChatShareContent chatShareContent2;
        int i7;
        ArrayList arrayList6;
        HashSet hashSet;
        Iterator it4;
        final HashSet hashSet2;
        List listListOf;
        ArrayList arrayList7;
        int i8;
        C18701 c18702;
        ChatExportOptions chatExportOptions4;
        long j4;
        List<Part> listPlus;
        Iterator<T> it5;
        int size;
        String str5;
        long j5;
        Object objM10980renderImageBx497Mc;
        ChatExportOptions chatExportOptions5;
        Object objM10981renderPdfZkgLGzA;
        final List list10;
        int i9;
        ArrayList arrayList8;
        int i10;
        ArrayList arrayList9;
        int i11;
        ArrayList arrayList10;
        List list11;
        Iterator it6;
        boolean z;
        ChatShareCell chatShareCell;
        boolean z2;
        boolean z3;
        boolean z4;
        final ChatShareSpacing.Edge edge;
        boolean z5;
        List list12;
        String messageId;
        boolean zContains;
        boolean z6;
        boolean z7;
        float fGapBetween;
        long j6;
        ChatShareCell chatShareCell2;
        Integer num;
        boolean zHeaderAbove;
        ArrayList arrayList11;
        int i12;
        Iterator it7;
        int i13;
        String str6;
        int i14;
        Iterator it8;
        boolean z8;
        List list13;
        C18701 c18703;
        ChatExportOptions chatExportOptions6;
        ChatMessage chatMessage;
        ArrayList arrayListEmptyList;
        AssistantBlock assistantBlockBlock;
        ArrayList arrayList12;
        Iterator it9;
        boolean z9;
        ArrayList arrayList13;
        ChatShareTableChunk chatShareTableChunk;
        Result result;
        if (continuation instanceof C18701) {
            c18701 = (C18701) continuation;
            if ((c18701.label & Integer.MIN_VALUE) != 0) {
                c18701.label -= Integer.MIN_VALUE;
            } else {
                c18701 = new C18701(continuation);
            }
        } else {
            c18701 = new C18701(continuation);
        }
        Object obj2 = c18701.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c18701.label) {
            case 0:
                ResultKt.throwOnFailure(obj2);
                chatExportRenderer = this;
                list4 = list3;
                str2 = str;
                chatExportOptions2 = chatExportOptions;
                long jCurrentTimeMillis = System.currentTimeMillis();
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                for (ChatMessage chatMessage2 : list2) {
                    linkedHashMap4.putIfAbsent(chatMessage2.getId(), chatMessage2);
                    obj2 = obj2;
                }
                jM12725getBackground0d7_KjU = (chatExportOptions2.getDark() ? ChatColorsKt.getDarkChatPalette() : ChatColorsKt.getLightChatPalette()).m12725getBackground0d7_KjU();
                str3 = "ChatExport";
                float fRowWidthDp = INSTANCE.rowWidthDp(chatExportOptions2.getWideLayout(), chatExportRenderer.stage.getContext());
                List<? extends List<ChatShareCell>> list14 = list;
                ArrayList arrayList14 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list14, 10));
                int i15 = 0;
                Iterator it10 = list14.iterator();
                while (it10.hasNext()) {
                    List list15 = (List) it10.next();
                    ArrayList arrayList15 = new ArrayList();
                    for (Object obj3 : list15) {
                        int i16 = i15;
                        Iterator it11 = it10;
                        if (linkedHashMap4.get(((ChatShareCell) obj3).getMessageId()) != null) {
                            arrayList15.add(obj3);
                        }
                        i15 = i16;
                        it10 = it11;
                    }
                    arrayList14.add(arrayList15);
                }
                ArrayList arrayList16 = new ArrayList();
                for (Object obj4 : arrayList14) {
                    if (!((List) obj4).isEmpty()) {
                        arrayList16.add(obj4);
                    }
                }
                ArrayList arrayList17 = arrayList16;
                if (arrayList17.isEmpty()) {
                    throw ChatExportError.NothingToExport.INSTANCE;
                }
                objectRef = new Ref.ObjectRef();
                if (chatExportOptions2.getAdaptiveTables()) {
                    boolean dark = chatExportOptions2.getDark();
                    c18701.L$0 = chatExportRenderer;
                    c18701.L$1 = list2;
                    c18701.L$2 = str2;
                    c18701.L$3 = list4;
                    c18701.L$4 = chatExportOptions2;
                    c18701.L$5 = function2;
                    c18701.L$6 = linkedHashMap4;
                    c18701.L$7 = arrayList17;
                    c18701.L$8 = objectRef;
                    c18701.L$9 = objectRef;
                    c18701.J$0 = jCurrentTimeMillis;
                    c18701.J$1 = jM12725getBackground0d7_KjU;
                    linkedHashMap2 = linkedHashMap4;
                    c18701.F$0 = fRowWidthDp;
                    c18701.label = 1;
                    objTableChunks = chatExportRenderer.tableChunks(arrayList17, linkedHashMap4, fRowWidthDp, dark, c18701);
                    if (objTableChunks == coroutine_suspended) {
                        coroutine_suspended = coroutine_suspended;
                        return coroutine_suspended;
                    }
                    coroutine_suspended = coroutine_suspended;
                    chatExportRenderer2 = chatExportRenderer;
                    list8 = list2;
                    j3 = jCurrentTimeMillis;
                    objectRef4 = objectRef;
                    list7 = arrayList17;
                    function4 = function2;
                    f2 = fRowWidthDp;
                    j = jM12725getBackground0d7_KjU;
                    linkedHashMap = linkedHashMap2;
                    str4 = str2;
                    chatExportOptions3 = chatExportOptions2;
                    objectRef3 = objectRef4;
                    f = f2;
                    objectRef2 = objectRef;
                    j2 = j3;
                    list5 = list8;
                    chatExportRenderer = chatExportRenderer2;
                    list6 = list4;
                    function3 = function4;
                    tEmptyMap = (Map) objTableChunks;
                } else {
                    coroutine_suspended = coroutine_suspended;
                    list5 = list2;
                    function3 = function2;
                    j = jM12725getBackground0d7_KjU;
                    objectRef2 = objectRef;
                    linkedHashMap = linkedHashMap4;
                    str4 = str2;
                    chatExportOptions3 = chatExportOptions2;
                    objectRef3 = objectRef2;
                    j2 = jCurrentTimeMillis;
                    f = fRowWidthDp;
                    list6 = list4;
                    list7 = arrayList17;
                    tEmptyMap = MapsKt.emptyMap();
                }
                objectRef2.element = tEmptyMap;
                ChatShareGeometry chatShareGeometry = ChatShareGeometry.INSTANCE;
                List listFlatten = CollectionsKt.flatten(((Map) objectRef3.element).values());
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listFlatten, 10));
                it = listFlatten.iterator();
                while (it.hasNext()) {
                    arrayList.add(Boxing.boxFloat(((ChatShareTableChunk) it.next()).getWidthDp() + 32.0f));
                }
                fCanvasWidth = chatShareGeometry.canvasWidth(f, arrayList);
                f3 = fCanvasWidth - 32.0f;
                Map map3 = (Map) objectRef3.element;
                i = 0;
                linkedHashMap3 = new LinkedHashMap(MapsKt.mapCapacity(map3.size()));
                i2 = 0;
                for (Object obj5 : map3.entrySet()) {
                    int i17 = i;
                    Object key = ((Map.Entry) obj5).getKey();
                    List<ChatShareTableChunk> list16 = (List) ((Map.Entry) obj5).getValue();
                    int i18 = i2;
                    List<? extends List<ChatShareCell>> list17 = list7;
                    float f5 = f;
                    arrayList13 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list16, 10));
                    for (ChatShareTableChunk chatShareTableChunk2 : list16) {
                        if (chatShareTableChunk2.isTable()) {
                            chatShareTableChunk = chatShareTableChunk2;
                        } else {
                            chatShareTableChunk = new ChatShareTableChunk(chatShareTableChunk2.getText(), f3, false, 4, null);
                        }
                        arrayList13.add(chatShareTableChunk);
                    }
                    linkedHashMap3.put(key, arrayList13);
                    i = i17;
                    i2 = i18;
                    list7 = list17;
                    f = f5;
                }
                list9 = list7;
                f4 = f;
                objectRef3.element = linkedHashMap3;
                final ChatExportOptions chatExportOptions7 = chatExportOptions3;
                final String str7 = str4;
                final List<String> list18 = list6;
                chatExportRenderer3 = chatExportRenderer;
                obj = coroutine_suspended;
                objectRef5 = objectRef3;
                final long j7 = j;
                Part part = new Part(CollectionsKt.emptyList(), 150L, null, 0.0f, ComposableLambdaKt.composableLambdaInstance(1996748988, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.share.ChatExportRenderer$render$header$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num2) {
                        invoke(composer, num2.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer, int $changed) {
                        ComposerKt.sourceInformation($composer, "C372@16869L60,372@16837L92:ChatExportRenderer.kt#nvadn7");
                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1996748988, $changed, -1, "com.openminis.app.ui.chat.share.ChatExportRenderer.render.<anonymous> (ChatExportRenderer.kt:372)");
                        }
                        boolean dark2 = chatExportOptions7.getDark();
                        final String str8 = str7;
                        final List<String> list19 = list18;
                        final float f6 = fCanvasWidth;
                        final long j8 = j7;
                        ChatExportRendererKt.ChatExportSurface(dark2, ComposableLambdaKt.rememberComposableLambda(1321896839, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.share.ChatExportRenderer$render$header$1.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num2) {
                                invoke(composer, num2.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer2, int $changed2) {
                                ComposerKt.sourceInformation($composer2, "C372@16871L56:ChatExportRenderer.kt#nvadn7");
                                if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                                    $composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1321896839, $changed2, -1, "com.openminis.app.ui.chat.share.ChatExportRenderer.render.<anonymous>.<anonymous> (ChatExportRenderer.kt:372)");
                                }
                                ChatExportHeaderKt.m10974ChatExportHeaderViewBx497Mc(str8, list19, f6, j8, $composer2, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer, 54), $composer, 48);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), 8, null);
                List<? extends List<ChatShareCell>> list19 = list9;
                i3 = 0;
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list19, 10));
                i4 = 0;
                it2 = list19.iterator();
                while (it2.hasNext()) {
                    List list20 = (List) it2.next();
                    arrayList2.add(ChatShareContent.INSTANCE.spacingEdge((ChatShareCell) list20.get(0), (ChatMessage) MapsKt.getValue(linkedHashMap, ((ChatShareCell) list20.get(0)).getMessageId())));
                    i3 = i3;
                    i4 = i4;
                }
                arrayList3 = arrayList2;
                List<ChatMessage> list21 = list5;
                chatShareContent = ChatShareContent.INSTANCE;
                arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list21, 10));
                it3 = list21.iterator();
                while (it3.hasNext()) {
                    arrayList4.add(chatShareContent.speaker((ChatMessage) it3.next()));
                }
                arrayList5 = arrayList4;
                map = new HashMap();
                i5 = 0;
                i6 = 0;
                for (Object obj6 : list5) {
                    int i19 = i6 + 1;
                    if (i6 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    map.putIfAbsent(((ChatMessage) obj6).getId(), Boxing.boxInt(i6));
                    i5 = i5;
                    i6 = i19;
                }
                map2 = map;
                Collection collectionValues = linkedHashMap.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                chatShareContent2 = ChatShareContent.INSTANCE;
                i7 = 0;
                arrayList6 = new ArrayList();
                for (Object obj7 : collectionValues) {
                    int i20 = i7;
                    if (chatShareContent2.hasUsageRow((ChatMessage) obj7)) {
                        arrayList6.add(obj7);
                    }
                    i7 = i20;
                }
                hashSet = new HashSet();
                it4 = arrayList6.iterator();
                while (it4.hasNext()) {
                    hashSet.add(((ChatMessage) it4.next()).getId());
                }
                hashSet2 = hashSet;
                listListOf = CollectionsKt.listOf(part);
                List<? extends List<ChatShareCell>> list22 = list9;
                arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list22, 10));
                i8 = 0;
                for (Object obj8 : list22) {
                    int i21 = i8 + 1;
                    if (i8 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    list10 = (List) obj8;
                    i9 = i8;
                    arrayList8 = new ArrayList();
                    for (Object obj9 : list10) {
                        ArrayList arrayList18 = arrayList7;
                        List list23 = listListOf;
                        if (((ChatShareCell) obj9).getKind() == ChatShareCell.Kind.TEXT) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (z9) {
                            arrayList8.add(obj9);
                        }
                        arrayList7 = arrayList18;
                        listListOf = list23;
                    }
                    ArrayList arrayList19 = arrayList7;
                    List list24 = listListOf;
                    ArrayList<ChatShareCell> arrayList20 = arrayList8;
                    i10 = 0;
                    arrayList9 = new ArrayList();
                    i11 = 0;
                    for (ChatShareCell chatShareCell3 : arrayList20) {
                        int i22 = i10;
                        int i23 = i11;
                        list13 = (List) ((Map) objectRef5.element).get(chatShareCell3.getId());
                        if (list13 != null) {
                            List list25 = list13;
                            c18703 = c18701;
                            chatExportOptions6 = chatExportOptions3;
                            arrayList12 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list25, 10));
                            it9 = list25.iterator();
                            while (it9.hasNext()) {
                                arrayList12.add(((ChatShareTableChunk) it9.next()).getText());
                            }
                            arrayListEmptyList = arrayList12;
                        } else {
                            c18703 = c18701;
                            chatExportOptions6 = chatExportOptions3;
                            chatMessage = (ChatMessage) linkedHashMap.get(chatShareCell3.getMessageId());
                            if (chatMessage != null || (assistantBlockBlock = ChatShareContent.INSTANCE.block(chatShareCell3, chatMessage)) == null) {
                                arrayListEmptyList = null;
                            } else {
                                arrayListEmptyList = ChatShareContent.INSTANCE.textFragments(assistantBlockBlock);
                            }
                            if (arrayListEmptyList == null) {
                                arrayListEmptyList = CollectionsKt.emptyList();
                            }
                        }
                        CollectionsKt.addAll(arrayList9, arrayListEmptyList);
                        i10 = i22;
                        chatExportOptions3 = chatExportOptions6;
                        i11 = i23;
                        c18701 = c18703;
                    }
                    C18701 c18704 = c18701;
                    final ChatExportOptions chatExportOptions8 = chatExportOptions3;
                    arrayList10 = arrayList9;
                    list11 = list10;
                    if ((list11 instanceof Collection) || !list11.isEmpty()) {
                        it6 = list11.iterator();
                        while (true) {
                            if (it6.hasNext()) {
                                chatShareCell = (ChatShareCell) it6.next();
                                ChatMessage chatMessage3 = (ChatMessage) linkedHashMap.get(chatShareCell.getMessageId());
                                if (chatShareCell.getKind() == ChatShareCell.Kind.USER || chatMessage3 == null) {
                                    z2 = false;
                                } else if (!chatMessage3.getImageUris().isEmpty()) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    z = true;
                                }
                            } else {
                                z = false;
                            }
                        }
                    } else {
                        z = false;
                    }
                    if (z) {
                        z3 = true;
                    } else {
                        arrayList11 = arrayList10;
                        i12 = 0;
                        if ((arrayList11 instanceof Collection) || !arrayList11.isEmpty()) {
                            it7 = arrayList11.iterator();
                            while (true) {
                                if (it7.hasNext()) {
                                    str6 = (String) it7.next();
                                    i14 = i12;
                                    it8 = it7;
                                    if (!StringsKt.contains$default((CharSequence) str6, '$', false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str6, (CharSequence) "\\(", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str6, (CharSequence) "\\[", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str6, (CharSequence) "![", false, 2, (Object) null)) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    if (z8) {
                                        i13 = 1;
                                    } else {
                                        i12 = i14;
                                        it7 = it8;
                                    }
                                } else {
                                    i13 = 0;
                                }
                            }
                        } else {
                            i13 = 0;
                        }
                        if (i13 != 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    }
                    z4 = z3;
                    final ChatExportBreakSink chatExportBreakSink = new ChatExportBreakSink();
                    edge = (ChatShareSpacing.Edge) CollectionsKt.getOrNull(arrayList3, i9 - 1);
                    if (arrayList3.get(i9) != ChatShareSpacing.Edge.REPLY) {
                        z5 = false;
                    } else {
                        num = (Integer) map2.get(((ChatShareCell) list10.get(0)).getUnitId());
                        if (num != null) {
                            zHeaderAbove = ChatShareSpacing.INSTANCE.headerAbove(arrayList5, num.intValue());
                        } else {
                            zHeaderAbove = true;
                        }
                        if (zHeaderAbove) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                    }
                    HashSet hashSet3 = hashSet2;
                    list12 = (List) CollectionsKt.getOrNull(list9, i9 - 1);
                    if (list12 != null || (chatShareCell2 = (ChatShareCell) CollectionsKt.last(list12)) == null) {
                        messageId = null;
                    } else {
                        messageId = chatShareCell2.getMessageId();
                    }
                    zContains = CollectionsKt.contains(hashSet3, messageId);
                    if (edge == null) {
                        fGapBetween = 0.0f;
                    } else {
                        ChatShareSpacing chatShareSpacing = ChatShareSpacing.INSTANCE;
                        if (zContains) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z5) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        fGapBetween = chatShareSpacing.gapBetween(z6, z7);
                    }
                    if (z4) {
                        j6 = 700;
                    } else {
                        j6 = 150;
                    }
                    final LinkedHashMap linkedHashMap5 = linkedHashMap;
                    final Ref.ObjectRef objectRef6 = objectRef5;
                    ArrayList arrayList21 = arrayList3;
                    final long j8 = j;
                    arrayList19.add(new Part(arrayList10, j6, chatExportBreakSink, fGapBetween, ComposableLambdaKt.composableLambdaInstance(365909907, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.share.ChatExportRenderer$render$parts$1$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num2) {
                            invoke(composer, num2.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer, int $changed) {
                            ComposerKt.sourceInformation($composer, "C396@18747L287,396@18715L319:ChatExportRenderer.kt#nvadn7");
                            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(365909907, $changed, -1, "com.openminis.app.ui.chat.share.ChatExportRenderer.render.<anonymous>.<anonymous> (ChatExportRenderer.kt:396)");
                                }
                                boolean dark2 = chatExportOptions8.getDark();
                                final List<ChatShareCell> list26 = list10;
                                final LinkedHashMap<String, ChatMessage> linkedHashMap6 = linkedHashMap5;
                                final Ref.ObjectRef<Map<String, List<ChatShareTableChunk>>> objectRef7 = objectRef6;
                                final float f6 = f4;
                                final float f7 = fCanvasWidth;
                                final long j9 = j8;
                                final ChatExportBreakSink chatExportBreakSink2 = chatExportBreakSink;
                                final ChatShareSpacing.Edge edge2 = edge;
                                final HashSet<String> hashSet4 = hashSet2;
                                ChatExportRendererKt.ChatExportSurface(dark2, ComposableLambdaKt.rememberComposableLambda(-714169112, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.share.ChatExportRenderer$render$parts$1$1.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num2) {
                                        invoke(composer, num2.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer $composer2, int $changed2) {
                                        ComposerKt.sourceInformation($composer2, "C397@18769L247:ChatExportRenderer.kt#nvadn7");
                                        if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-714169112, $changed2, -1, "com.openminis.app.ui.chat.share.ChatExportRenderer.render.<anonymous>.<anonymous>.<anonymous> (ChatExportRenderer.kt:397)");
                                            }
                                            ChatExportRendererKt.m10985ChatExportGroupViewCcamzx0(list26, linkedHashMap6, objectRef7.element, f6, f7, j9, chatExportBreakSink2, ChatShareSpacing.INSTANCE.followsUserRow(edge2), hashSet4, $composer2, 0, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        $composer2.skipToGroupEnd();
                                    }
                                }, $composer, 54), $composer, 48);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer.skipToGroupEnd();
                        }
                    })));
                    chatExportOptions3 = chatExportOptions8;
                    listListOf = list24;
                    arrayList7 = arrayList19;
                    i8 = i21;
                    objectRef5 = objectRef5;
                    map2 = map2;
                    arrayList3 = arrayList21;
                    c18701 = c18704;
                    arrayList5 = arrayList5;
                    j2 = j2;
                    linkedHashMap = linkedHashMap;
                }
                c18702 = c18701;
                chatExportOptions4 = chatExportOptions3;
                j4 = j2;
                Ref.ObjectRef objectRef7 = objectRef5;
                listPlus = CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList7);
                AppLogger appLogger = AppLogger.INSTANCE;
                ChatExportOptions.Format format = chatExportOptions4.getFormat();
                int size2 = list9.size();
                it5 = list9.iterator();
                size = 0;
                while (it5.hasNext()) {
                    size += ((List) it5.next()).size();
                }
                str5 = str3;
                appLogger.info(str5, "[ChatExport] start format=" + format + " groups=" + size2 + " cells=" + size + " canvas=" + MathKt.roundToInt(fCanvasWidth) + " wide=" + chatExportOptions4.getWideLayout() + " dark=" + chatExportOptions4.getDark() + " adaptiveTables=" + chatExportOptions4.getAdaptiveTables() + " splitBlocks=" + ((Map) objectRef7.element).size());
                switch (WhenMappings.$EnumSwitchMapping$0[chatExportOptions4.getFormat().ordinal()]) {
                    case 1:
                        j5 = j4;
                        c18702.L$0 = chatExportOptions4;
                        c18702.L$1 = null;
                        c18702.L$2 = null;
                        c18702.L$3 = null;
                        c18702.L$4 = null;
                        c18702.L$5 = null;
                        c18702.L$6 = null;
                        c18702.L$7 = null;
                        c18702.L$8 = null;
                        c18702.L$9 = null;
                        c18702.J$0 = j5;
                        c18702.label = 2;
                        objM10980renderImageBx497Mc = chatExportRenderer3.m10980renderImageBx497Mc(listPlus, fCanvasWidth, str4, j, function3, c18702);
                        if (objM10980renderImageBx497Mc == obj) {
                            return obj;
                        }
                        chatExportOptions5 = chatExportOptions4;
                        result = (Result) objM10980renderImageBx497Mc;
                        Result result2 = result;
                        AppLogger.INSTANCE.info(str5, "[ChatExport] done format=" + chatExportOptions5.getFormat() + " size=" + result2.getWidth() + "x" + result2.getHeight() + " pages=" + result2.getPageCount() + " bytes=" + result2.getFile().length() + " ms=" + (System.currentTimeMillis() - j5));
                        return result2;
                    case 2:
                        long jM10982footerColorvNxB06k = INSTANCE.m10982footerColorvNxB06k(chatExportOptions4.getDark());
                        c18702.L$0 = chatExportOptions4;
                        c18702.L$1 = null;
                        c18702.L$2 = null;
                        c18702.L$3 = null;
                        c18702.L$4 = null;
                        c18702.L$5 = null;
                        c18702.L$6 = null;
                        c18702.L$7 = null;
                        c18702.L$8 = null;
                        c18702.L$9 = null;
                        c18702.J$0 = j4;
                        c18702.label = 3;
                        j5 = j4;
                        objM10981renderPdfZkgLGzA = chatExportRenderer3.m10981renderPdfZkgLGzA(listPlus, fCanvasWidth, str4, j, jM10982footerColorvNxB06k, function3, c18702);
                        if (objM10981renderPdfZkgLGzA == obj) {
                            return obj;
                        }
                        chatExportOptions5 = chatExportOptions4;
                        result = (Result) objM10981renderPdfZkgLGzA;
                        Result result3 = result;
                        AppLogger.INSTANCE.info(str5, "[ChatExport] done format=" + chatExportOptions5.getFormat() + " size=" + result3.getWidth() + "x" + result3.getHeight() + " pages=" + result3.getPageCount() + " bytes=" + result3.getFile().length() + " ms=" + (System.currentTimeMillis() - j5));
                        return result3;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            case 1:
                float f6 = c18701.F$0;
                long j9 = c18701.J$1;
                long j10 = c18701.J$0;
                Ref.ObjectRef objectRef8 = (Ref.ObjectRef) c18701.L$9;
                Ref.ObjectRef objectRef9 = (Ref.ObjectRef) c18701.L$8;
                List<? extends List<ChatShareCell>> list26 = (List) c18701.L$7;
                LinkedHashMap linkedHashMap6 = (LinkedHashMap) c18701.L$6;
                Function2<? super Integer, ? super Integer, Unit> function5 = (Function2) c18701.L$5;
                ChatExportOptions chatExportOptions9 = (ChatExportOptions) c18701.L$4;
                List<String> list27 = (List) c18701.L$3;
                String str8 = (String) c18701.L$2;
                List<ChatMessage> list28 = (List) c18701.L$1;
                ChatExportRenderer chatExportRenderer4 = (ChatExportRenderer) c18701.L$0;
                ResultKt.throwOnFailure(obj2);
                chatExportRenderer2 = chatExportRenderer4;
                linkedHashMap2 = linkedHashMap6;
                j3 = j10;
                objectRef4 = objectRef9;
                str3 = "ChatExport";
                list4 = list27;
                list8 = list28;
                list7 = list26;
                function4 = function5;
                f2 = f6;
                objTableChunks = obj2;
                objectRef = objectRef8;
                jM12725getBackground0d7_KjU = j9;
                chatExportOptions2 = chatExportOptions9;
                str2 = str8;
                j = jM12725getBackground0d7_KjU;
                linkedHashMap = linkedHashMap2;
                str4 = str2;
                chatExportOptions3 = chatExportOptions2;
                objectRef3 = objectRef4;
                f = f2;
                objectRef2 = objectRef;
                j2 = j3;
                list5 = list8;
                chatExportRenderer = chatExportRenderer2;
                list6 = list4;
                function3 = function4;
                tEmptyMap = (Map) objTableChunks;
                objectRef2.element = tEmptyMap;
                ChatShareGeometry chatShareGeometry2 = ChatShareGeometry.INSTANCE;
                List listFlatten2 = CollectionsKt.flatten(((Map) objectRef3.element).values());
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listFlatten2, 10));
                it = listFlatten2.iterator();
                while (it.hasNext()) {
                    arrayList.add(Boxing.boxFloat(((ChatShareTableChunk) it.next()).getWidthDp() + 32.0f));
                }
                fCanvasWidth = chatShareGeometry2.canvasWidth(f, arrayList);
                f3 = fCanvasWidth - 32.0f;
                Map map4 = (Map) objectRef3.element;
                i = 0;
                linkedHashMap3 = new LinkedHashMap(MapsKt.mapCapacity(map4.size()));
                i2 = 0;
                while (r27.hasNext()) {
                    int i110 = i;
                    Object key2 = ((Map.Entry) obj5).getKey();
                    List<ChatShareTableChunk> list110 = (List) ((Map.Entry) obj5).getValue();
                    int i111 = i2;
                    List<? extends List<ChatShareCell>> list111 = list7;
                    float f7 = f;
                    arrayList13 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list110, 10));
                    while (r10.hasNext()) {
                        if (chatShareTableChunk2.isTable()) {
                            chatShareTableChunk = chatShareTableChunk2;
                        } else {
                            chatShareTableChunk = new ChatShareTableChunk(chatShareTableChunk2.getText(), f3, false, 4, null);
                        }
                        arrayList13.add(chatShareTableChunk);
                    }
                    linkedHashMap3.put(key2, arrayList13);
                    i = i110;
                    i2 = i111;
                    list7 = list111;
                    f = f7;
                }
                list9 = list7;
                f4 = f;
                objectRef3.element = linkedHashMap3;
                final ChatExportOptions chatExportOptions10 = chatExportOptions3;
                final String str9 = str4;
                final List<String> list112 = list6;
                chatExportRenderer3 = chatExportRenderer;
                obj = coroutine_suspended;
                objectRef5 = objectRef3;
                final long j11 = j;
                Part part2 = new Part(CollectionsKt.emptyList(), 150L, null, 0.0f, ComposableLambdaKt.composableLambdaInstance(1996748988, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.share.ChatExportRenderer$render$header$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num2) {
                        invoke(composer, num2.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer, int $changed) {
                        ComposerKt.sourceInformation($composer, "C372@16869L60,372@16837L92:ChatExportRenderer.kt#nvadn7");
                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1996748988, $changed, -1, "com.openminis.app.ui.chat.share.ChatExportRenderer.render.<anonymous> (ChatExportRenderer.kt:372)");
                        }
                        boolean dark2 = chatExportOptions10.getDark();
                        final String str10 = str9;
                        final List<String> list113 = list112;
                        final float f8 = fCanvasWidth;
                        final long j12 = j11;
                        ChatExportRendererKt.ChatExportSurface(dark2, ComposableLambdaKt.rememberComposableLambda(1321896839, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.share.ChatExportRenderer$render$header$1.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num2) {
                                invoke(composer, num2.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer2, int $changed2) {
                                ComposerKt.sourceInformation($composer2, "C372@16871L56:ChatExportRenderer.kt#nvadn7");
                                if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                                    $composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1321896839, $changed2, -1, "com.openminis.app.ui.chat.share.ChatExportRenderer.render.<anonymous>.<anonymous> (ChatExportRenderer.kt:372)");
                                }
                                ChatExportHeaderKt.m10974ChatExportHeaderViewBx497Mc(str10, list113, f8, j12, $composer2, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer, 54), $composer, 48);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), 8, null);
                List<? extends List<ChatShareCell>> list113 = list9;
                i3 = 0;
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list113, 10));
                i4 = 0;
                it2 = list113.iterator();
                while (it2.hasNext()) {
                    List list29 = (List) it2.next();
                    arrayList2.add(ChatShareContent.INSTANCE.spacingEdge((ChatShareCell) list29.get(0), (ChatMessage) MapsKt.getValue(linkedHashMap, ((ChatShareCell) list29.get(0)).getMessageId())));
                    i3 = i3;
                    i4 = i4;
                }
                arrayList3 = arrayList2;
                List<ChatMessage> list210 = list5;
                chatShareContent = ChatShareContent.INSTANCE;
                arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list210, 10));
                it3 = list210.iterator();
                while (it3.hasNext()) {
                    arrayList4.add(chatShareContent.speaker((ChatMessage) it3.next()));
                }
                arrayList5 = arrayList4;
                map = new HashMap();
                i5 = 0;
                i6 = 0;
                while (r20.hasNext()) {
                    int i112 = i6 + 1;
                    if (i6 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    map.putIfAbsent(((ChatMessage) obj6).getId(), Boxing.boxInt(i6));
                    i5 = i5;
                    i6 = i112;
                }
                map2 = map;
                Collection collectionValues2 = linkedHashMap.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
                chatShareContent2 = ChatShareContent.INSTANCE;
                i7 = 0;
                arrayList6 = new ArrayList();
                while (r20.hasNext()) {
                    int i24 = i7;
                    if (chatShareContent2.hasUsageRow((ChatMessage) obj7)) {
                        arrayList6.add(obj7);
                    }
                    i7 = i24;
                }
                hashSet = new HashSet();
                it4 = arrayList6.iterator();
                while (it4.hasNext()) {
                    hashSet.add(((ChatMessage) it4.next()).getId());
                }
                hashSet2 = hashSet;
                listListOf = CollectionsKt.listOf(part2);
                List<? extends List<ChatShareCell>> list211 = list9;
                arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list211, 10));
                i8 = 0;
                while (r30.hasNext()) {
                    int i25 = i8 + 1;
                    if (i8 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    list10 = (List) obj8;
                    i9 = i8;
                    arrayList8 = new ArrayList();
                    while (r35.hasNext()) {
                        ArrayList arrayList110 = arrayList7;
                        List list212 = listListOf;
                        if (((ChatShareCell) obj9).getKind() == ChatShareCell.Kind.TEXT) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (z9) {
                            arrayList8.add(obj9);
                        }
                        arrayList7 = arrayList110;
                        listListOf = list212;
                    }
                    ArrayList arrayList111 = arrayList7;
                    List list213 = listListOf;
                    ArrayList<ChatShareCell> arrayList22 = arrayList8;
                    i10 = 0;
                    arrayList9 = new ArrayList();
                    i11 = 0;
                    while (r33.hasNext()) {
                        int i26 = i10;
                        int i27 = i11;
                        list13 = (List) ((Map) objectRef5.element).get(chatShareCell3.getId());
                        if (list13 != null) {
                            List list214 = list13;
                            c18703 = c18701;
                            chatExportOptions6 = chatExportOptions3;
                            arrayList12 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list214, 10));
                            it9 = list214.iterator();
                            while (it9.hasNext()) {
                                arrayList12.add(((ChatShareTableChunk) it9.next()).getText());
                            }
                            arrayListEmptyList = arrayList12;
                        } else {
                            c18703 = c18701;
                            chatExportOptions6 = chatExportOptions3;
                            chatMessage = (ChatMessage) linkedHashMap.get(chatShareCell3.getMessageId());
                            if (chatMessage != null) {
                                arrayListEmptyList = null;
                            } else {
                                arrayListEmptyList = null;
                            }
                            if (arrayListEmptyList == null) {
                                arrayListEmptyList = CollectionsKt.emptyList();
                            }
                        }
                        CollectionsKt.addAll(arrayList9, arrayListEmptyList);
                        i10 = i26;
                        chatExportOptions3 = chatExportOptions6;
                        i11 = i27;
                        c18701 = c18703;
                    }
                    C18701 c18705 = c18701;
                    final ChatExportOptions chatExportOptions11 = chatExportOptions3;
                    arrayList10 = arrayList9;
                    list11 = list10;
                    if (list11 instanceof Collection) {
                        it6 = list11.iterator();
                        while (true) {
                            if (it6.hasNext()) {
                                chatShareCell = (ChatShareCell) it6.next();
                                ChatMessage chatMessage4 = (ChatMessage) linkedHashMap.get(chatShareCell.getMessageId());
                                if (chatShareCell.getKind() == ChatShareCell.Kind.USER) {
                                    z2 = false;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    z = true;
                                }
                            } else {
                                z = false;
                            }
                        }
                    } else {
                        it6 = list11.iterator();
                        while (true) {
                            if (it6.hasNext()) {
                                chatShareCell = (ChatShareCell) it6.next();
                                ChatMessage chatMessage5 = (ChatMessage) linkedHashMap.get(chatShareCell.getMessageId());
                                if (chatShareCell.getKind() == ChatShareCell.Kind.USER) {
                                    z2 = false;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    z = true;
                                }
                            } else {
                                z = false;
                            }
                        }
                    }
                    if (z) {
                        arrayList11 = arrayList10;
                        i12 = 0;
                        if (arrayList11 instanceof Collection) {
                            it7 = arrayList11.iterator();
                            while (true) {
                                if (it7.hasNext()) {
                                    str6 = (String) it7.next();
                                    i14 = i12;
                                    it8 = it7;
                                    if (StringsKt.contains$default((CharSequence) str6, '$', false, 2, (Object) null)) {
                                        z8 = true;
                                    } else {
                                        z8 = true;
                                    }
                                    if (z8) {
                                        i13 = 1;
                                    } else {
                                        i12 = i14;
                                        it7 = it8;
                                    }
                                } else {
                                    i13 = 0;
                                }
                            }
                        } else {
                            it7 = arrayList11.iterator();
                            while (true) {
                                if (it7.hasNext()) {
                                    str6 = (String) it7.next();
                                    i14 = i12;
                                    it8 = it7;
                                    if (StringsKt.contains$default((CharSequence) str6, '$', false, 2, (Object) null)) {
                                        z8 = true;
                                    } else {
                                        z8 = true;
                                    }
                                    if (z8) {
                                        i13 = 1;
                                    } else {
                                        i12 = i14;
                                        it7 = it8;
                                    }
                                } else {
                                    i13 = 0;
                                }
                            }
                        }
                        if (i13 != 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    } else {
                        z3 = true;
                    }
                    z4 = z3;
                    final ChatExportBreakSink chatExportBreakSink2 = new ChatExportBreakSink();
                    edge = (ChatShareSpacing.Edge) CollectionsKt.getOrNull(arrayList3, i9 - 1);
                    if (arrayList3.get(i9) != ChatShareSpacing.Edge.REPLY) {
                        z5 = false;
                    } else {
                        num = (Integer) map2.get(((ChatShareCell) list10.get(0)).getUnitId());
                        if (num != null) {
                            zHeaderAbove = ChatShareSpacing.INSTANCE.headerAbove(arrayList5, num.intValue());
                        } else {
                            zHeaderAbove = true;
                        }
                        if (zHeaderAbove) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                    }
                    HashSet hashSet4 = hashSet2;
                    list12 = (List) CollectionsKt.getOrNull(list9, i9 - 1);
                    if (list12 != null) {
                        messageId = null;
                    } else {
                        messageId = null;
                    }
                    zContains = CollectionsKt.contains(hashSet4, messageId);
                    if (edge == null) {
                        fGapBetween = 0.0f;
                    } else {
                        ChatShareSpacing chatShareSpacing2 = ChatShareSpacing.INSTANCE;
                        if (zContains) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z5) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        fGapBetween = chatShareSpacing2.gapBetween(z6, z7);
                    }
                    if (z4) {
                        j6 = 700;
                    } else {
                        j6 = 150;
                    }
                    final LinkedHashMap<String, ChatMessage> linkedHashMap7 = linkedHashMap;
                    final Ref.ObjectRef<Map<String, List<ChatShareTableChunk>>> objectRef10 = objectRef5;
                    ArrayList arrayList23 = arrayList3;
                    final long j12 = j;
                    arrayList111.add(new Part(arrayList10, j6, chatExportBreakSink2, fGapBetween, ComposableLambdaKt.composableLambdaInstance(365909907, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.share.ChatExportRenderer$render$parts$1$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num2) {
                            invoke(composer, num2.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer, int $changed) {
                            ComposerKt.sourceInformation($composer, "C396@18747L287,396@18715L319:ChatExportRenderer.kt#nvadn7");
                            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(365909907, $changed, -1, "com.openminis.app.ui.chat.share.ChatExportRenderer.render.<anonymous>.<anonymous> (ChatExportRenderer.kt:396)");
                                }
                                boolean dark2 = chatExportOptions11.getDark();
                                final List<ChatShareCell> list215 = list10;
                                final LinkedHashMap<String, ChatMessage> linkedHashMap8 = linkedHashMap7;
                                final Ref.ObjectRef<Map<String, List<ChatShareTableChunk>>> objectRef11 = objectRef10;
                                final float f8 = f4;
                                final float f9 = fCanvasWidth;
                                final long j13 = j12;
                                final ChatExportBreakSink chatExportBreakSink3 = chatExportBreakSink2;
                                final ChatShareSpacing.Edge edge2 = edge;
                                final HashSet<String> hashSet5 = hashSet2;
                                ChatExportRendererKt.ChatExportSurface(dark2, ComposableLambdaKt.rememberComposableLambda(-714169112, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.share.ChatExportRenderer$render$parts$1$1.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num2) {
                                        invoke(composer, num2.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer $composer2, int $changed2) {
                                        ComposerKt.sourceInformation($composer2, "C397@18769L247:ChatExportRenderer.kt#nvadn7");
                                        if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-714169112, $changed2, -1, "com.openminis.app.ui.chat.share.ChatExportRenderer.render.<anonymous>.<anonymous>.<anonymous> (ChatExportRenderer.kt:397)");
                                            }
                                            ChatExportRendererKt.m10985ChatExportGroupViewCcamzx0(list215, linkedHashMap8, objectRef11.element, f8, f9, j13, chatExportBreakSink3, ChatShareSpacing.INSTANCE.followsUserRow(edge2), hashSet5, $composer2, 0, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        $composer2.skipToGroupEnd();
                                    }
                                }, $composer, 54), $composer, 48);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer.skipToGroupEnd();
                        }
                    })));
                    chatExportOptions3 = chatExportOptions11;
                    listListOf = list213;
                    arrayList7 = arrayList111;
                    i8 = i25;
                    objectRef5 = objectRef5;
                    map2 = map2;
                    arrayList3 = arrayList23;
                    c18701 = c18705;
                    arrayList5 = arrayList5;
                    j2 = j2;
                    linkedHashMap = linkedHashMap;
                }
                c18702 = c18701;
                chatExportOptions4 = chatExportOptions3;
                j4 = j2;
                Ref.ObjectRef objectRef11 = objectRef5;
                listPlus = CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList7);
                AppLogger appLogger2 = AppLogger.INSTANCE;
                ChatExportOptions.Format format2 = chatExportOptions4.getFormat();
                int size3 = list9.size();
                it5 = list9.iterator();
                size = 0;
                while (it5.hasNext()) {
                    size += ((List) it5.next()).size();
                }
                str5 = str3;
                appLogger2.info(str5, "[ChatExport] start format=" + format2 + " groups=" + size3 + " cells=" + size + " canvas=" + MathKt.roundToInt(fCanvasWidth) + " wide=" + chatExportOptions4.getWideLayout() + " dark=" + chatExportOptions4.getDark() + " adaptiveTables=" + chatExportOptions4.getAdaptiveTables() + " splitBlocks=" + ((Map) objectRef11.element).size());
                switch (WhenMappings.$EnumSwitchMapping$0[chatExportOptions4.getFormat().ordinal()]) {
                    case 1:
                        j5 = j4;
                        c18702.L$0 = chatExportOptions4;
                        c18702.L$1 = null;
                        c18702.L$2 = null;
                        c18702.L$3 = null;
                        c18702.L$4 = null;
                        c18702.L$5 = null;
                        c18702.L$6 = null;
                        c18702.L$7 = null;
                        c18702.L$8 = null;
                        c18702.L$9 = null;
                        c18702.J$0 = j5;
                        c18702.label = 2;
                        objM10980renderImageBx497Mc = chatExportRenderer3.m10980renderImageBx497Mc(listPlus, fCanvasWidth, str4, j, function3, c18702);
                        if (objM10980renderImageBx497Mc == obj) {
                            return obj;
                        }
                        chatExportOptions5 = chatExportOptions4;
                        result = (Result) objM10980renderImageBx497Mc;
                        Result result4 = result;
                        AppLogger.INSTANCE.info(str5, "[ChatExport] done format=" + chatExportOptions5.getFormat() + " size=" + result4.getWidth() + "x" + result4.getHeight() + " pages=" + result4.getPageCount() + " bytes=" + result4.getFile().length() + " ms=" + (System.currentTimeMillis() - j5));
                        return result4;
                    case 2:
                        long jM10982footerColorvNxB06k2 = INSTANCE.m10982footerColorvNxB06k(chatExportOptions4.getDark());
                        c18702.L$0 = chatExportOptions4;
                        c18702.L$1 = null;
                        c18702.L$2 = null;
                        c18702.L$3 = null;
                        c18702.L$4 = null;
                        c18702.L$5 = null;
                        c18702.L$6 = null;
                        c18702.L$7 = null;
                        c18702.L$8 = null;
                        c18702.L$9 = null;
                        c18702.J$0 = j4;
                        c18702.label = 3;
                        j5 = j4;
                        objM10981renderPdfZkgLGzA = chatExportRenderer3.m10981renderPdfZkgLGzA(listPlus, fCanvasWidth, str4, j, jM10982footerColorvNxB06k2, function3, c18702);
                        if (objM10981renderPdfZkgLGzA == obj) {
                            return obj;
                        }
                        chatExportOptions5 = chatExportOptions4;
                        result = (Result) objM10981renderPdfZkgLGzA;
                        Result result5 = result;
                        AppLogger.INSTANCE.info(str5, "[ChatExport] done format=" + chatExportOptions5.getFormat() + " size=" + result5.getWidth() + "x" + result5.getHeight() + " pages=" + result5.getPageCount() + " bytes=" + result5.getFile().length() + " ms=" + (System.currentTimeMillis() - j5));
                        return result5;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            case 2:
                long j13 = c18701.J$0;
                chatExportOptions5 = (ChatExportOptions) c18701.L$0;
                ResultKt.throwOnFailure(obj2);
                j5 = j13;
                objM10980renderImageBx497Mc = obj2;
                str5 = "ChatExport";
                result = (Result) objM10980renderImageBx497Mc;
                Result result6 = result;
                AppLogger.INSTANCE.info(str5, "[ChatExport] done format=" + chatExportOptions5.getFormat() + " size=" + result6.getWidth() + "x" + result6.getHeight() + " pages=" + result6.getPageCount() + " bytes=" + result6.getFile().length() + " ms=" + (System.currentTimeMillis() - j5));
                return result6;
            case 3:
                long j14 = c18701.J$0;
                chatExportOptions5 = (ChatExportOptions) c18701.L$0;
                ResultKt.throwOnFailure(obj2);
                j5 = j14;
                objM10981renderPdfZkgLGzA = obj2;
                str5 = "ChatExport";
                result = (Result) objM10981renderPdfZkgLGzA;
                Result result7 = result;
                AppLogger.INSTANCE.info(str5, "[ChatExport] done format=" + chatExportOptions5.getFormat() + " size=" + result7.getWidth() + "x" + result7.getHeight() + " pages=" + result7.getPageCount() + " bytes=" + result7.getFile().length() + " ms=" + (System.currentTimeMillis() - j5));
                return result7;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.share.ChatExportRenderer$layOut$2, reason: invalid class name */
    /* JADX INFO: compiled from: ChatExportRenderer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.share.ChatExportRenderer$layOut$2", f = "ChatExportRenderer.kt", i = {}, l = {425}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Part $part;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Part part, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$part = part;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatExportRenderer.this.new AnonymousClass2(this.$part, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Function2 function2 = ChatExportRenderer.this.prewarmMarkdown;
                    List<String> markdown = this.$part.getMarkdown();
                    this.label = 1;
                    if (function2.invoke(markdown, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x008f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object layOut(Part part, int widthPx, Continuation<? super ChatExportStage.Laid> continuation) {
        AnonymousClass1 anonymousClass1;
        ChatExportRenderer chatExportRenderer;
        ChatExportRenderer chatExportRenderer2;
        Part part2;
        int widthPx2;
        Object objLayOut;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                chatExportRenderer = this;
                if (part.getMarkdown().isEmpty()) {
                    chatExportRenderer2 = chatExportRenderer;
                } else {
                    CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
                    AnonymousClass2 anonymousClass2 = chatExportRenderer.new AnonymousClass2(part, null);
                    anonymousClass1.L$0 = chatExportRenderer;
                    anonymousClass1.L$1 = part;
                    anonymousClass1.I$0 = widthPx;
                    anonymousClass1.label = 1;
                    if (BuildersKt.withContext(coroutineDispatcher, anonymousClass2, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    part2 = part;
                    widthPx2 = widthPx;
                    chatExportRenderer2 = chatExportRenderer;
                    Part part3 = part2;
                    widthPx = widthPx2;
                    part = part3;
                }
                ChatExportStage chatExportStage = chatExportRenderer2.stage;
                long minSettleMs = part.getMinSettleMs();
                Function2<Composer, Integer, Unit> content = part.getContent();
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 2;
                objLayOut = chatExportStage.layOut(widthPx, minSettleMs, content, anonymousClass1);
                if (objLayOut == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objLayOut;
            case 1:
                widthPx2 = anonymousClass1.I$0;
                part2 = (Part) anonymousClass1.L$1;
                chatExportRenderer = (ChatExportRenderer) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                chatExportRenderer2 = chatExportRenderer;
                Part part4 = part2;
                widthPx = widthPx2;
                part = part4;
                ChatExportStage chatExportStage2 = chatExportRenderer2.stage;
                long minSettleMs2 = part.getMinSettleMs();
                Function2<Composer, Integer, Unit> content2 = part.getContent();
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 2;
                objLayOut = chatExportStage2.layOut(widthPx, minSettleMs2, content2, anonymousClass1);
                if (objLayOut == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objLayOut;
            case 2:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x009b  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:23:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:25:0x010b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0116 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x0117  */
    /* JADX WARN: Code duplicated, block: B:31:0x011a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX INFO: renamed from: renderImage-Bx497Mc, reason: not valid java name */
    public final Object m10980renderImageBx497Mc(List<Part> list, float f, String title, long pageColor, Function2<? super Integer, ? super Integer, Unit> function2, Continuation<? super Result> continuation) throws ChatExportError.ImageTooLarge {
        ChatExportRenderer$renderImage$1 chatExportRenderer$renderImage$1;
        ChatExportRenderer chatExportRenderer;
        float canvasDp;
        List<Part> list2;
        String title2;
        long pageColor2;
        Function2<? super Integer, ? super Integer, Unit> function3;
        Object objM10979drawImageww6aTOc;
        Pair first;
        float heightDp;
        Float scale;
        Object objM10979drawImageww6aTOc2;
        Result result;
        if (continuation instanceof ChatExportRenderer$renderImage$1) {
            chatExportRenderer$renderImage$1 = (ChatExportRenderer$renderImage$1) continuation;
            if ((chatExportRenderer$renderImage$1.label & Integer.MIN_VALUE) != 0) {
                chatExportRenderer$renderImage$1.label -= Integer.MIN_VALUE;
            } else {
                chatExportRenderer$renderImage$1 = new ChatExportRenderer$renderImage$1(this, continuation);
            }
        } else {
            chatExportRenderer$renderImage$1 = new ChatExportRenderer$renderImage$1(this, continuation);
        }
        Object $result = chatExportRenderer$renderImage$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (chatExportRenderer$renderImage$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                chatExportRenderer = this;
                canvasDp = f;
                chatExportRenderer$renderImage$1.L$0 = chatExportRenderer;
                chatExportRenderer$renderImage$1.L$1 = list;
                chatExportRenderer$renderImage$1.L$2 = title;
                chatExportRenderer$renderImage$1.L$3 = function2;
                chatExportRenderer$renderImage$1.F$0 = canvasDp;
                chatExportRenderer$renderImage$1.J$0 = pageColor;
                chatExportRenderer$renderImage$1.label = 1;
                list2 = list;
                title2 = title;
                pageColor2 = pageColor;
                function3 = function2;
                objM10979drawImageww6aTOc = chatExportRenderer.m10979drawImageww6aTOc(list, canvasDp, title, pageColor, 3.0f, function2, chatExportRenderer$renderImage$1);
                if (objM10979drawImageww6aTOc == coroutine_suspended) {
                    return coroutine_suspended;
                }
                first = (Pair) objM10979drawImageww6aTOc;
                if (first.getSecond() != null) {
                    Object second = first.getSecond();
                    Intrinsics.checkNotNull(second);
                    return second;
                }
                heightDp = ((Number) first.getFirst()).floatValue();
                scale = ChatShareImageBudget.scale$default(ChatShareImageBudget.INSTANCE, canvasDp + 16.0f, heightDp, 0.0f, 4, null);
                if (scale != null) {
                    AppLogger.INSTANCE.info("ChatExport", "[ChatExport] image past the budget at 3x, drawing again at " + scale + "x");
                    float fFloatValue = scale.floatValue();
                    chatExportRenderer$renderImage$1.L$0 = null;
                    chatExportRenderer$renderImage$1.L$1 = null;
                    chatExportRenderer$renderImage$1.L$2 = null;
                    chatExportRenderer$renderImage$1.L$3 = null;
                    chatExportRenderer$renderImage$1.label = 2;
                    objM10979drawImageww6aTOc2 = chatExportRenderer.m10979drawImageww6aTOc(list2, canvasDp, title2, pageColor2, fFloatValue, function3, chatExportRenderer$renderImage$1);
                    if (objM10979drawImageww6aTOc2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    result = (Result) ((Pair) objM10979drawImageww6aTOc2).getSecond();
                    if (result != null) {
                        return result;
                    }
                    throw ChatExportError.ImageTooLarge.INSTANCE;
                }
                AppLogger.INSTANCE.warning("ChatExport", "[ChatExport] image too large " + MathKt.roundToInt(16.0f + canvasDp) + "x" + MathKt.roundToInt(heightDp) + "dp");
                throw ChatExportError.ImageTooLarge.INSTANCE;
            case 1:
                long pageColor3 = chatExportRenderer$renderImage$1.J$0;
                float canvasDp2 = chatExportRenderer$renderImage$1.F$0;
                Function2<? super Integer, ? super Integer, Unit> function4 = (Function2) chatExportRenderer$renderImage$1.L$3;
                String title3 = (String) chatExportRenderer$renderImage$1.L$2;
                List<Part> list3 = (List) chatExportRenderer$renderImage$1.L$1;
                ChatExportRenderer chatExportRenderer2 = (ChatExportRenderer) chatExportRenderer$renderImage$1.L$0;
                ResultKt.throwOnFailure($result);
                pageColor2 = pageColor3;
                canvasDp = canvasDp2;
                function3 = function4;
                title2 = title3;
                list2 = list3;
                chatExportRenderer = chatExportRenderer2;
                objM10979drawImageww6aTOc = $result;
                first = (Pair) objM10979drawImageww6aTOc;
                if (first.getSecond() != null) {
                    Object second2 = first.getSecond();
                    Intrinsics.checkNotNull(second2);
                    return second2;
                }
                heightDp = ((Number) first.getFirst()).floatValue();
                scale = ChatShareImageBudget.scale$default(ChatShareImageBudget.INSTANCE, canvasDp + 16.0f, heightDp, 0.0f, 4, null);
                if (scale != null) {
                    AppLogger.INSTANCE.info("ChatExport", "[ChatExport] image past the budget at 3x, drawing again at " + scale + "x");
                    float fFloatValue2 = scale.floatValue();
                    chatExportRenderer$renderImage$1.L$0 = null;
                    chatExportRenderer$renderImage$1.L$1 = null;
                    chatExportRenderer$renderImage$1.L$2 = null;
                    chatExportRenderer$renderImage$1.L$3 = null;
                    chatExportRenderer$renderImage$1.label = 2;
                    objM10979drawImageww6aTOc2 = chatExportRenderer.m10979drawImageww6aTOc(list2, canvasDp, title2, pageColor2, fFloatValue2, function3, chatExportRenderer$renderImage$1);
                    if (objM10979drawImageww6aTOc2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    result = (Result) ((Pair) objM10979drawImageww6aTOc2).getSecond();
                    if (result != null) {
                        return result;
                    }
                    throw ChatExportError.ImageTooLarge.INSTANCE;
                }
                AppLogger.INSTANCE.warning("ChatExport", "[ChatExport] image too large " + MathKt.roundToInt(16.0f + canvasDp) + "x" + MathKt.roundToInt(heightDp) + "dp");
                throw ChatExportError.ImageTooLarge.INSTANCE;
            case 2:
                ResultKt.throwOnFailure($result);
                objM10979drawImageww6aTOc2 = $result;
                result = (Result) ((Pair) objM10979drawImageww6aTOc2).getSecond();
                if (result != null) {
                    return result;
                }
                throw ChatExportError.ImageTooLarge.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: drawImage-ww6aTOc, reason: not valid java name */
    public final Object m10979drawImageww6aTOc(List<Part> list, float canvasDp, String title, long pageColor, float scale, Function2<? super Integer, ? super Integer, Unit> function2, Continuation<? super Pair<Float, Result>> continuation) {
        return CoroutineScopeKt.coroutineScope(new ChatExportRenderer$drawImage$2(this, canvasDp, scale, pageColor, title, list, function2, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object tableChunks(List<? extends List<ChatShareCell>> list, Map<String, ChatMessage> map, float f, boolean dark, Continuation<? super Map<String, ? extends List<ChatShareTableChunk>>> continuation) {
        C18711 c18711;
        float base;
        final float contentWidth;
        Object objLayOut;
        ChatExportRenderer chatExportRenderer;
        LinkedHashMap splits;
        float[] naturals;
        int $i$f$any;
        ChatShareTableChunk chatShareTableChunk;
        if (continuation instanceof C18711) {
            c18711 = (C18711) continuation;
            if ((c18711.label & Integer.MIN_VALUE) != 0) {
                c18711.label -= Integer.MIN_VALUE;
            } else {
                c18711 = new C18711(continuation);
            }
        } else {
            c18711 = new C18711(continuation);
        }
        Object $result = c18711.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c18711.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                base = f;
                contentWidth = base - 32.0f;
                LinkedHashMap splits2 = new LinkedHashMap();
                for (ChatShareCell cell : CollectionsKt.flatten(list)) {
                    if (cell.getKind() == ChatShareCell.Kind.TEXT) {
                        ChatMessage it = map.get(cell.getMessageId());
                        if (it != null) {
                            AssistantBlock assistantBlockBlock = ChatShareContent.INSTANCE.block(cell, it);
                            String text = assistantBlockBlock != null ? assistantBlockBlock.getContent() : null;
                            if (text != null) {
                                List<ChatShareMarkdownChunker.Chunk> listSplit = ChatShareMarkdownChunker.INSTANCE.split(text);
                                List<ChatShareMarkdownChunker.Chunk> $this$any$iv = listSplit;
                                if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
                                    $i$f$any = 0;
                                } else {
                                    Iterator it2 = $this$any$iv.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            Object element$iv = it2.next();
                                            ChatShareMarkdownChunker.Chunk it3 = (ChatShareMarkdownChunker.Chunk) element$iv;
                                            if (it3.isTable()) {
                                                $i$f$any = 1;
                                            }
                                        } else {
                                            $i$f$any = 0;
                                        }
                                    }
                                }
                                if ($i$f$any != 0) {
                                    splits2.put(cell.getId(), listSplit);
                                }
                            }
                        }
                    }
                }
                if (splits2.isEmpty()) {
                    return MapsKt.emptyMap();
                }
                Collection collectionValues = splits2.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                Iterable $this$filterTo$iv$iv = CollectionsKt.flatten(collectionValues);
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filterTo$iv$iv) {
                    ChatShareMarkdownChunker.Chunk it4 = (ChatShareMarkdownChunker.Chunk) element$iv$iv;
                    if (it4.isTable()) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                Iterable $this$map$iv = (List) destination$iv$iv;
                Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    ChatShareMarkdownChunker.Chunk it5 = (ChatShareMarkdownChunker.Chunk) item$iv$iv;
                    destination$iv$iv2.add(it5.getText());
                }
                final List tables = (List) destination$iv$iv2;
                final float[] naturals2 = new float[tables.size()];
                final boolean z = dark;
                Part probe = new Part(tables, 150L, null, 0.0f, ComposableLambdaKt.composableLambdaInstance(1013100463, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.share.ChatExportRenderer$tableChunks$probe$1

                    /* JADX INFO: renamed from: com.openminis.app.ui.chat.share.ChatExportRenderer$tableChunks$probe$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: ChatExportRenderer.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                        final /* synthetic */ float $contentWidth;
                        final /* synthetic */ float[] $naturals;
                        final /* synthetic */ List<String> $tables;

                        AnonymousClass1(float f, List<String> list, float[] fArr) {
                            this.$contentWidth = f;
                            this.$tables = list;
                            this.$naturals = fArr;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer, int $changed) {
                            Function0<ComposeUiNode> function0;
                            ComposerKt.sourceInformation($composer, "C604@28428L472:ChatExportRenderer.kt#nvadn7");
                            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-28726726, $changed, -1, "com.openminis.app.ui.chat.share.ChatExportRenderer.tableChunks.<anonymous>.<anonymous> (ChatExportRenderer.kt:604)");
                                }
                                Modifier.Companion companion = Modifier.INSTANCE;
                                float $this$dp$iv = this.$contentWidth;
                                Modifier modifier$iv = SizeKt.m892width3ABfNKs(companion, Dp.m7946constructorimpl($this$dp$iv));
                                Iterable iterable = this.$tables;
                                final float[] fArr = this.$naturals;
                                int $changed$iv = 0;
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
                                int i2 = 0;
                                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                int i3 = ((0 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer, -361463949, "C:ChatExportRenderer.kt#nvadn7");
                                $composer.startReplaceGroup(-565849239);
                                ComposerKt.sourceInformation($composer, "*607@28676L24,608@28728L132,606@28560L300");
                                Iterable $this$forEachIndexed$iv = iterable;
                                int $i$f$forEachIndexed = 0;
                                final int index$iv = 0;
                                for (Object item$iv : $this$forEachIndexed$iv) {
                                    int index$iv2 = index$iv + 1;
                                    if (index$iv < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                                    final String text = (String) item$iv;
                                    int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                                    ProvidableCompositionLocal<Function1<Float, Unit>> localTableNaturalWidthSink = StreamingMarkdownTextKt.getLocalTableNaturalWidthSink();
                                    int $changed$iv2 = $changed$iv;
                                    $composer.startReplaceGroup(-2040392566);
                                    ComposerKt.sourceInformation($composer, "CC(remember):ChatExportRenderer.kt#9igjgp");
                                    boolean invalid$iv = $composer.changedInstance(fArr) | $composer.changed(index$iv);
                                    int i4 = i2;
                                    Object it$iv = $composer.rememberedValue();
                                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv = 
                                        /*  JADX ERROR: Method code generation error
                                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x01bc: CONSTRUCTOR (r6v7 'value$iv' java.lang.Object) = (r5v1 'fArr' float[] A[DONT_INLINE]), (r4v5 'index$iv' int A[D('i' int), DONT_INLINE]) A[DECLARE_VAR, MD:(float[], int):void (m)] call: com.openminis.app.ui.chat.share.ChatExportRenderer$tableChunks$probe$1$1$$ExternalSyntheticLambda0.<init>(float[], int):void type: CONSTRUCTOR in method: com.openminis.app.ui.chat.share.ChatExportRenderer$tableChunks$probe$1.1.invoke(androidx.compose.runtime.Composer, int):void, file: classes31.dex
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:207)
                                            	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.openminis.app.ui.chat.share.ChatExportRenderer$tableChunks$probe$1$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                            	... 35 more
                                            */
                                        /*
                                            Method dump skipped, instruction units count: 549
                                            To view this dump add '--comments-level debug' option
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.share.ChatExportRenderer$tableChunks$probe$1.AnonymousClass1.invoke(androidx.compose.runtime.Composer, int):void");
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$3$lambda$2$lambda$1$lambda$0(float[] $naturals, int $i, float w) {
                                        $naturals[$i] = w;
                                        return Unit.INSTANCE;
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer, int $changed) {
                                    ComposerKt.sourceInformation($composer, "C603@28410L504,603@28386L528:ChatExportRenderer.kt#nvadn7");
                                    if (($changed & 3) != 2 || !$composer.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1013100463, $changed, -1, "com.openminis.app.ui.chat.share.ChatExportRenderer.tableChunks.<anonymous> (ChatExportRenderer.kt:603)");
                                        }
                                        ChatExportRendererKt.ChatExportSurface(z, ComposableLambdaKt.rememberComposableLambda(-28726726, true, new AnonymousClass1(contentWidth, tables, naturals2), $composer, 54), $composer, 48);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer.skipToGroupEnd();
                                }
                            }), 8, null);
                            int iRoundToInt = MathKt.roundToInt(this.stage.getDensity() * contentWidth);
                            c18711.L$0 = this;
                            c18711.L$1 = splits2;
                            c18711.L$2 = naturals2;
                            c18711.F$0 = base;
                            c18711.F$1 = contentWidth;
                            c18711.label = 1;
                            objLayOut = layOut(probe, iRoundToInt, c18711);
                            if (objLayOut == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            chatExportRenderer = this;
                            splits = splits2;
                            naturals = naturals2;
                            break;
                            break;
                        case 1:
                            float contentWidth2 = c18711.F$1;
                            float base2 = c18711.F$0;
                            float[] naturals3 = (float[]) c18711.L$2;
                            splits = (LinkedHashMap) c18711.L$1;
                            ChatExportRenderer chatExportRenderer2 = (ChatExportRenderer) c18711.L$0;
                            ResultKt.throwOnFailure($result);
                            objLayOut = $result;
                            contentWidth = contentWidth2;
                            base = base2;
                            chatExportRenderer = chatExportRenderer2;
                            naturals = naturals3;
                            break;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ChatExportStage.Laid laid = (ChatExportStage.Laid) objLayOut;
                    chatExportRenderer.stage.discard(laid);
                    int t = 0;
                    LinkedHashMap $this$mapValues$iv = splits;
                    Map destination$iv$iv3 = new LinkedHashMap(MapsKt.mapCapacity($this$mapValues$iv.size()));
                    Iterable $this$associateByTo$iv$iv$iv = $this$mapValues$iv.entrySet();
                    for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
                        Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
                        Object key = it$iv$iv.getKey();
                        Iterable split = (List) ((Map.Entry) element$iv$iv$iv).getValue();
                        Iterable $this$map$iv2 = split;
                        char c = '\n';
                        Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                        for (Object item$iv$iv2 : $this$map$iv2) {
                            ChatShareMarkdownChunker.Chunk chunk = (ChatShareMarkdownChunker.Chunk) item$iv$iv2;
                            if (chunk.isTable()) {
                                int t2 = t + 1;
                                float natural = naturals[t];
                                chatShareTableChunk = new ChatShareTableChunk(chunk.getText(), natural > 0.0f ? ChatShareGeometry.INSTANCE.tableWidth(natural, contentWidth, base) : contentWidth, true);
                                t = t2;
                            } else {
                                chatShareTableChunk = new ChatShareTableChunk(chunk.getText(), contentWidth, false, 4, null);
                            }
                            Collection destination$iv$iv5 = destination$iv$iv4;
                            destination$iv$iv5.add(chatShareTableChunk);
                            key = key;
                            destination$iv$iv4 = destination$iv$iv5;
                            c18711 = c18711;
                            c = c;
                        }
                        destination$iv$iv3.put(key, (List) destination$iv$iv4);
                        c18711 = c18711;
                    }
                    return destination$iv$iv3;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX WARN: Code duplicated, block: B:170:0x0332 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:172:0x0421 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:34:0x025b A[Catch: all -> 0x0643, TryCatch #13 {all -> 0x0643, blocks: (B:32:0x0255, B:34:0x025b, B:36:0x0265, B:37:0x0268, B:112:0x059d), top: B:186:0x0255 }] */
                /* JADX WARN: Code duplicated, block: B:36:0x0265 A[Catch: all -> 0x0643, TryCatch #13 {all -> 0x0643, blocks: (B:32:0x0255, B:34:0x025b, B:36:0x0265, B:37:0x0268, B:112:0x059d), top: B:186:0x0255 }] */
                /* JADX WARN: Code duplicated, block: B:40:0x02cc A[RETURN] */
                /* JADX WARN: Code duplicated, block: B:41:0x02cd  */
                /* JADX WARN: Code duplicated, block: B:48:0x0311  */
                /* JADX WARN: Code duplicated, block: B:49:0x0314 A[Catch: all -> 0x053f, TryCatch #11 {all -> 0x053f, blocks: (B:46:0x0304, B:50:0x0318, B:51:0x032c, B:49:0x0314), top: B:182:0x0304 }] */
                /* JADX WARN: Code duplicated, block: B:77:0x0442 A[Catch: all -> 0x052b, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x052b, blocks: (B:71:0x0417, B:77:0x0442), top: B:166:0x0417 }] */
                /* JADX WARN: Code duplicated, block: B:7:0x0018  */
                /* JADX WARN: Code duplicated, block: B:88:0x04a7 A[RETURN] */
                /* JADX WARN: Code duplicated, block: B:89:0x04a8  */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:89:0x04a8 -> B:90:0x04cf). Please report as a decompilation issue!!! */
                /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                    jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                    	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                    	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                    	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                    */
                /* JADX INFO: renamed from: renderPdf-ZkgLGzA, reason: not valid java name */
                public final java.lang.Object m10981renderPdfZkgLGzA(java.util.List<com.openminis.app.ui.chat.share.ChatExportRenderer.Part> r40, float r41, java.lang.String r42, long r43, long r45, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Integer, kotlin.Unit> r47, kotlin.coroutines.Continuation<? super com.openminis.app.ui.chat.share.ChatExportRenderer.Result> r48) throws java.lang.Throwable {
                    /*
                        Method dump skipped, instruction units count: 1730
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.share.ChatExportRenderer.m10981renderPdfZkgLGzA(java.util.List, float, java.lang.String, long, long, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
                }

                private static final void renderPdf_ZkgLGzA$closePage(Ref.ObjectRef<PdfDocument.Page> objectRef, String $title, Ref.IntRef openIndex, int pageHeight, float m, Paint footerPaint, PdfDocument doc) {
                    PdfDocument.Page page = objectRef.element;
                    if (page == null) {
                        return;
                    }
                    String label = $title + ScheduledTaskDetailModel.CARD_SEPARATOR + (openIndex.element + 1);
                    float top = (pageHeight - m) - 12.0f;
                    page.getCanvas().drawText(label, m, top - footerPaint.getFontMetrics().ascent, footerPaint);
                    doc.finishPage(page);
                    objectRef.element = null;
                }

                /* JADX WARN: Type inference failed for: r0v9, types: [T, android.graphics.pdf.PdfDocument$Page] */
                private static final Canvas renderPdf_ZkgLGzA$ensurePage(Ref.IntRef openIndex, PdfDocument doc, int pageWidth, int pageHeight, long $pageColor, Ref.ObjectRef<PdfDocument.Page> objectRef, String $title, float m, Paint footerPaint, int index) {
                    while (openIndex.element < index) {
                        renderPdf_ZkgLGzA$closePage(objectRef, $title, openIndex, pageHeight, m, footerPaint, doc);
                        openIndex.element++;
                        ?? StartPage = doc.startPage(new PdfDocument.PageInfo.Builder(pageWidth, pageHeight, openIndex.element + 1).create());
                        StartPage.getCanvas().drawColor(ColorKt.m5257toArgb8_81llA($pageColor));
                        objectRef.element = StartPage;
                    }
                    PdfDocument.Page page = objectRef.element;
                    Intrinsics.checkNotNull(page);
                    Canvas canvas = page.getCanvas();
                    Intrinsics.checkNotNullExpressionValue(canvas, "getCanvas(...)");
                    return canvas;
                }

                private final List<Float> collectBreaks(ChatExportStage.Laid laid, ChatExportBreakSink sink, float density) {
                    SemanticsOwner semanticsOwner;
                    SemanticsNode root;
                    Object objM13175constructorimpl;
                    HashMap<Integer, Pair<Float, Float>> solidSpans;
                    Iterable iterableValues;
                    HashMap<Integer, Float> itemBottoms;
                    Iterable iterableValues2;
                    ArrayList out = new ArrayList();
                    if (sink != null && (itemBottoms = sink.getItemBottoms()) != null && (iterableValues2 = itemBottoms.values()) != null) {
                        Iterable $this$forEach$iv = iterableValues2;
                        for (Object element$iv : $this$forEach$iv) {
                            out.add(Float.valueOf(((Float) element$iv).floatValue() / density));
                        }
                    }
                    KeyEvent.Callback childAt = laid.getView().getChildAt(0);
                    List<Pair<Float, Float>> listEmptyList = null;
                    ViewRootForTest viewRootForTest = childAt instanceof ViewRootForTest ? (ViewRootForTest) childAt : null;
                    if (viewRootForTest == null || (semanticsOwner = viewRootForTest.getSemanticsOwner()) == null || (root = semanticsOwner.getUnmergedRootSemanticsNode()) == null) {
                        return out;
                    }
                    try {
                        kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
                        ChatExportRenderer chatExportRenderer = this;
                        collectBreaks$walk(this, out, density, root);
                        objM13175constructorimpl = kotlin.Result.m13175constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
                        objM13175constructorimpl = kotlin.Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable it = kotlin.Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                    if (it != null) {
                        AppLogger.INSTANCE.warning("ChatExport", "[ChatExport] break scan failed: " + it.getMessage());
                    }
                    if (sink != null && (solidSpans = sink.getSolidSpans()) != null && (iterableValues = solidSpans.values()) != null) {
                        Iterable $this$map$iv = iterableValues;
                        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                        for (Object item$iv$iv : $this$map$iv) {
                            Pair pair = (Pair) item$iv$iv;
                            float top = ((Number) pair.component1()).floatValue();
                            float bottom = ((Number) pair.component2()).floatValue();
                            destination$iv$iv.add(TuplesKt.to(Float.valueOf(top / density), Float.valueOf(bottom / density)));
                        }
                        listEmptyList = (List) destination$iv$iv;
                    }
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    return ChatSharePagination.INSTANCE.withoutCutsThrough(out, listEmptyList);
                }

                private static final void collectBreaks$walk(ChatExportRenderer this$0, ArrayList<Float> arrayList, float $density, SemanticsNode node) {
                    Object objM13175constructorimpl;
                    AccessibilityAction accessibilityAction = (AccessibilityAction) SemanticsConfigurationKt.getOrNull(node.getConfig(), SemanticsActions.INSTANCE.getGetTextLayoutResult());
                    Function1 action = accessibilityAction != null ? (Function1) accessibilityAction.getAction() : null;
                    if (action != null) {
                        ArrayList results = new ArrayList();
                        try {
                            kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
                            objM13175constructorimpl = kotlin.Result.m13175constructorimpl(Boolean.valueOf(((Boolean) action.invoke(results)).booleanValue()));
                        } catch (Throwable th) {
                            kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
                            objM13175constructorimpl = kotlin.Result.m13175constructorimpl(ResultKt.createFailure(th));
                        }
                        if (kotlin.Result.m13181isFailureimpl(objM13175constructorimpl)) {
                            objM13175constructorimpl = false;
                        }
                        if (((Boolean) objM13175constructorimpl).booleanValue()) {
                            long arg0$iv = node.m7138getPositionInRootF1C5BW0();
                            int bits$iv$iv$iv = (int) (4294967295L & arg0$iv);
                            float top = Float.intBitsToFloat(bits$iv$iv$iv);
                            TextLayoutResult r = (TextLayoutResult) CollectionsKt.firstOrNull((List) results);
                            if (r != null) {
                                int lineCount = r.getLineCount();
                                for (int i = 0; i < lineCount; i++) {
                                    arrayList.add(Float.valueOf((r.getLineBottom(i) + top) / $density));
                                }
                            }
                        }
                    }
                    Iterable $this$forEach$iv = node.getChildren();
                    for (Object element$iv : $this$forEach$iv) {
                        SemanticsNode p0 = (SemanticsNode) element$iv;
                        collectBreaks$walk(this$0, arrayList, $density, p0);
                    }
                }

                /* JADX INFO: compiled from: ChatExportRenderer.kt */
                @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u0017J\u001e\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatExportRenderer$Companion;", "", "<init>", "()V", "MARGIN", "", "UNIT_GAP", "HEADER_GAP", "STRIP_PX", "", "PDF_FOOTER", "BASE_SETTLE_MS", "", "MEDIA_SETTLE_MS", "footerColor", "Landroidx/compose/ui/graphics/Color;", "dark", "", "footerColor-vNxB06k", "(Z)J", "rowWidthDp", "wide", "context", "Landroid/content/Context;", "exportRoot", "Ljava/io/File;", "clearExports", "", "exportFile", ChatSearchUnits.TITLE, "", "ext", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
                public static final class Companion {
                    public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    private Companion() {
                    }

                    /* JADX INFO: renamed from: footerColor-vNxB06k, reason: not valid java name */
                    public final long m10982footerColorvNxB06k(boolean dark) {
                        return ColorKt.Color(dark ? 2582375413L : 2570861635L);
                    }

                    public final float rowWidthDp(boolean wide, Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (wide) {
                            return 1024.0f;
                        }
                        return RangesKt.coerceIn(context.getResources().getConfiguration().screenWidthDp, 360.0f, 460.0f);
                    }

                    private final File exportRoot(Context context) {
                        return new File(context.getCacheDir(), "share/ChatExport");
                    }

                    public final void clearExports(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        FilesKt.deleteRecursively(exportRoot(context));
                    }

                    public final File exportFile(Context context, String title, String ext) throws ChatExportError.WriteFailed {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(title, "title");
                        Intrinsics.checkNotNullParameter(ext, "ext");
                        File dir = new File(exportRoot(context), UUID.randomUUID().toString());
                        if (!dir.mkdirs() && !dir.isDirectory()) {
                            throw ChatExportError.WriteFailed.INSTANCE;
                        }
                        String $this$map$iv = title;
                        Collection destination$iv$iv = new ArrayList($this$map$iv.length());
                        for (int i = 0; i < $this$map$iv.length(); i++) {
                            char item$iv$iv = $this$map$iv.charAt(i);
                            char it = item$iv$iv;
                            if (StringsKt.contains$default((CharSequence) "/\\:?%*|\"<>\n\r", it, false, 2, (Object) null)) {
                                it = ' ';
                            }
                            destination$iv$iv.add(Character.valueOf(it));
                        }
                        String clean = ChatExportRendererKt.takeGraphemes(StringsKt.trim((CharSequence) CollectionsKt.joinToString$default((List) destination$iv$iv, "", null, null, 0, null, null, 62, null)).toString(), 60);
                        String stamp = new SimpleDateFormat("yyyy-MM-dd HHmmss", Locale.US).format(new Date());
                        String str = clean;
                        if (str.length() == 0) {
                            str = "Chat";
                        }
                        return new File(dir, ((Object) str) + StringUtils.SPACE + stamp + "." + ext);
                    }
                }
            }
