package com.openminis.app.ui.chat;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.text.TextLayoutResult;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.uistate.UiStates;
import com.openminis.app.mibot.module.ModuleCapability;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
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
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.CharUtils;

/* JADX INFO: compiled from: MinisTextKitSelection.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010 \n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0006\u0084\u0001\u0085\u0001\u0086\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eJ\b\u0010\u0013\u001a\u0004\u0018\u00010\u000eJ\u0016\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0015J\u000e\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000eJ\b\u0010\u0019\u001a\u0004\u0018\u00010\u0015J\u000e\u0010,\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\u001fJ\u0015\u0010.\u001a\u00020\u00102\u0006\u0010/\u001a\u00020)H\u0000¢\u0006\u0002\b0J\u000e\u00101\u001a\u00020\u00102\u0006\u00102\u001a\u00020\u001eJ\r\u00103\u001a\u000204H\u0000¢\u0006\u0002\b5J(\u00106\u001a\u0004\u0018\u00010\u000e2\u0006\u00102\u001a\u00020\u001e2\u0014\b\u0002\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u000e08H\u0002J\u0017\u00109\u001a\u0004\u0018\u00010:2\u0006\u00102\u001a\u00020\u001eH\u0002¢\u0006\u0002\u0010;J!\u0010<\u001a\u0004\u0018\u0001042\u0006\u0010=\u001a\u00020\u001e2\u0006\u0010>\u001a\u00020\u001eH\u0000¢\u0006\u0004\b?\u0010@J\u0019\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f08H\u0000¢\u0006\u0002\bBJ\u0017\u0010C\u001a\u0004\u0018\u00010D2\u0006\u0010E\u001a\u00020F¢\u0006\u0004\bG\u0010HJ\u0017\u0010I\u001a\u0004\u0018\u00010D2\u0006\u0010E\u001a\u00020F¢\u0006\u0004\bJ\u0010HJ%\u0010K\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020F\u0018\u00010L2\u0006\u0010E\u001a\u00020FH\u0002¢\u0006\u0004\bM\u0010NJ\u000e\u0010O\u001a\u00020\u00102\u0006\u0010P\u001a\u00020DJ\u000e\u0010Q\u001a\u00020\u00102\u0006\u0010P\u001a\u00020DJ$\u0010R\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u0002040L2\u0006\u0010/\u001a\u00020\u000e2\u0006\u0010S\u001a\u000204H\u0002J\u000e\u0010T\u001a\u00020\u00102\u0006\u0010P\u001a\u00020DJ\u000e\u0010U\u001a\u00020\u00102\u0006\u0010P\u001a\u00020DJ\u000e\u0010V\u001a\u00020\u00102\u0006\u0010P\u001a\u00020DJ\u0006\u0010W\u001a\u00020\u0010J\u0015\u0010Z\u001a\u00020\u00102\u0006\u0010E\u001a\u00020F¢\u0006\u0004\b[\u0010\\J\u0006\u0010]\u001a\u00020\u0010J\u000e\u0010^\u001a\u00020\n2\u0006\u0010P\u001a\u00020DJ\b\u0010_\u001a\u0004\u0018\u00010\u000eJ\u0015\u0010`\u001a\u0004\u0018\u00010F2\u0006\u0010a\u001a\u00020b¢\u0006\u0002\bcJ\u001f\u0010d\u001a\u0004\u0018\u00010b2\u0006\u0010e\u001a\u00020F2\u0006\u0010f\u001a\u00020:¢\u0006\u0004\bg\u0010hJ\u001f\u0010i\u001a\u00020:2\u0006\u0010=\u001a\u00020F2\u0006\u0010>\u001a\u00020FH\u0002¢\u0006\u0004\bj\u0010kJ\b\u0010l\u001a\u0004\u0018\u00010mJ\r\u0010n\u001a\u0004\u0018\u00010:¢\u0006\u0002\u0010oJ\u0010\u0010p\u001a\u0004\u0018\u00010m2\u0006\u0010a\u001a\u00020bJ\b\u0010q\u001a\u0004\u0018\u00010mJ\b\u0010r\u001a\u0004\u0018\u00010mJ\u001c\u0010s\u001a\u0010\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020D\u0018\u00010L2\u0006\u0010t\u001a\u00020\u0006J\u001c\u0010u\u001a\u00020\u000e2\u0014\b\u0002\u0010v\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u000e08J,\u0010w\u001a\u00020\u000e2\u0006\u0010x\u001a\u00020D2\u0006\u0010y\u001a\u00020D2\u0012\u0010v\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u000e08H\u0002J6\u0010z\u001a\u0004\u0018\u00010\u000e2\u0006\u0010x\u001a\u00020D2\u0006\u0010y\u001a\u00020D2\u0006\u0010{\u001a\u00020\u000e2\u0012\u0010v\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u000e08H\u0002J\u0010\u0010|\u001a\u00020\n2\u0006\u0010}\u001a\u00020\u000eH\u0002J\u0019\u0010~\u001a\u00020\u000e2\u0006\u0010\u007f\u001a\u00020\u000e2\u0007\u0010\u0080\u0001\u001a\u00020\nH\u0002J\u0011\u0010\u0081\u0001\u001a\u00020\u000e2\u0006\u0010t\u001a\u00020\u0006H\u0002J$\u0010\u0082\u0001\u001a\t\u0012\u0004\u0012\u00020\u001e0\u0083\u00012\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u000e08H\u0002R\u0019\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00150\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\bR\u001a\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\rX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u00010\"\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R*\u0010'\u001a\u001e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020)0(j\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020)`*X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010+\u001a\u001e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020)0(j\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020)`*X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010X\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010F0\u0005¢\u0006\b\n\u0000\u001a\u0004\bY\u0010\b¨\u0006\u0087\u0001"}, d2 = {"Lcom/openminis/app/ui/chat/SelectionController;", "", "<init>", "()V", "selection", "Landroidx/compose/runtime/MutableState;", "Lcom/openminis/app/ui/chat/TextSelection;", "getSelection", "()Landroidx/compose/runtime/MutableState;", "selectionFromMouse", "", "getSelectionFromMouse", "messageMarkdownCache", "Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "", "rememberMessageMarkdown", "", "messageId", "markdown", "selectionMessageMarkdown", "tableActionsByMessage", "Lcom/openminis/app/ui/chat/SelectionController$TableActions;", "rememberTableActions", "actions", "forgetTableActions", "selectionTableActions", "dragIntent", "Lcom/openminis/app/ui/chat/SelectionController$DragIntent;", "getDragIntent", "shards", "Lcom/openminis/app/ui/chat/TextShardId;", "Lcom/openminis/app/ui/chat/TextShard;", "documentOrder", "Lkotlin/Function1;", "Lcom/openminis/app/ui/chat/DocOrder;", "getDocumentOrder", "()Lkotlin/jvm/functions/Function1;", "setDocumentOrder", "(Lkotlin/jvm/functions/Function1;)V", "liveTexts", "Ljava/util/HashMap;", "Lcom/openminis/app/ui/chat/ShardText;", "Lkotlin/collections/HashMap;", "retired", ModuleCapability.REGISTER, "shard", "registerText", "text", "registerText$app_githubDebug", "unregister", "id", "retiredCount", "", "retiredCount$app_githubDebug", "textOf", "registry", "", "yOf", "", "(Lcom/openminis/app/ui/chat/TextShardId;)Ljava/lang/Float;", "compareShards", "a", "b", "compareShards$app_githubDebug", "(Lcom/openminis/app/ui/chat/TextShardId;Lcom/openminis/app/ui/chat/TextShardId;)Ljava/lang/Integer;", "currentShards", "currentShards$app_githubDebug", "hitTest", "Lcom/openminis/app/ui/chat/TextPosition;", "windowPoint", "Landroidx/compose/ui/geometry/Offset;", "hitTest-k-4lQ0M", "(J)Lcom/openminis/app/ui/chat/TextPosition;", "hitTestStrict", "hitTestStrict-k-4lQ0M", "locateShard", "Lkotlin/Pair;", "locateShard-k-4lQ0M", "(J)Lkotlin/Pair;", "beginSelection", "pos", "beginSelectionWord", "wordBoundsAt", "offset", "extendSelectionTo", "replaceStart", "replaceEnd", "clearSelection", "contextMenuRequest", "getContextMenuRequest", "requestContextMenu", "requestContextMenu-k-4lQ0M", "(J)V", "dismissContextMenu", "selectionContains", "singleMessageId", "handleAnchor", "handle", "Lcom/openminis/app/ui/chat/SelectionController$Handle;", "handleAnchor-x-9fifI", "grabHandleAt", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "hitSlopPx", "grabHandleAt-3MmeM6k", "(JF)Lcom/openminis/app/ui/chat/SelectionController$Handle;", "distance", "distance-0a9Yr6o", "(JJ)F", "selectionWindowRect", "Landroidx/compose/ui/geometry/Rect;", "handlesCenterX", "()Ljava/lang/Float;", "draggedHandleLineRect", "visibleSelectionEndLineRect", "visibleSelectionWindowRect", "orderedEndpoints", "sel", "selectedPlainText", "documentRegistry", "crossShardSelectedText", "first", "last", "spliceNonShardSpan", "walk", "sliceCrossesNonShardBlock", "slice", "anchorFor", UiStates.SELECTED, "fromStart", "collapsedFallback", "knownShardsInOrder", "", "Handle", "TableActions", "DragIntent", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SelectionController {
    public static final int $stable = 8;
    private Function1<? super TextShardId, DocOrder> documentOrder;
    private final MutableState<TextSelection> selection = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    private final MutableState<Boolean> selectionFromMouse = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    private final SnapshotStateMap<String, String> messageMarkdownCache = SnapshotStateKt.mutableStateMapOf();
    private final SnapshotStateMap<String, TableActions> tableActionsByMessage = SnapshotStateKt.mutableStateMapOf();
    private final MutableState<DragIntent> dragIntent = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    private final SnapshotStateMap<TextShardId, TextShard> shards = SnapshotStateKt.mutableStateMapOf();
    private final HashMap<TextShardId, ShardText> liveTexts = new HashMap<>();
    private final HashMap<TextShardId, ShardText> retired = new HashMap<>();
    private final MutableState<Offset> contextMenuRequest = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* JADX INFO: compiled from: MinisTextKitSelection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Handle.values().length];
            try {
                iArr[Handle.Start.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Handle.End.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: compiled from: MinisTextKitSelection.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/ui/chat/SelectionController$Handle;", "", "<init>", "(Ljava/lang/String;I)V", "Start", "End", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Handle {
        Start,
        End;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Handle> getEntries() {
            return $ENTRIES;
        }
    }

    public final MutableState<TextSelection> getSelection() {
        return this.selection;
    }

    public final MutableState<Boolean> getSelectionFromMouse() {
        return this.selectionFromMouse;
    }

    public final void rememberMessageMarkdown(String messageId, String markdown) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        if ((markdown.length() == 0) || Intrinsics.areEqual(this.messageMarkdownCache.get(messageId), markdown)) {
            return;
        }
        this.messageMarkdownCache.put(messageId, markdown);
    }

    public final String selectionMessageMarkdown() {
        String msgId = singleMessageId();
        if (msgId == null) {
            return null;
        }
        return this.messageMarkdownCache.get(msgId);
    }

    /* JADX INFO: compiled from: MinisTextKitSelection.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/ui/chat/SelectionController$TableActions;", "", "copyTableMarkdown", "Lkotlin/Function0;", "", "copyTableImage", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getCopyTableMarkdown", "()Lkotlin/jvm/functions/Function0;", "getCopyTableImage", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class TableActions {
        public static final int $stable = 0;
        private final Function0<Unit> copyTableImage;
        private final Function0<Unit> copyTableMarkdown;

        public TableActions(Function0<Unit> copyTableMarkdown, Function0<Unit> copyTableImage) {
            Intrinsics.checkNotNullParameter(copyTableMarkdown, "copyTableMarkdown");
            Intrinsics.checkNotNullParameter(copyTableImage, "copyTableImage");
            this.copyTableMarkdown = copyTableMarkdown;
            this.copyTableImage = copyTableImage;
        }

        public final Function0<Unit> getCopyTableMarkdown() {
            return this.copyTableMarkdown;
        }

        public final Function0<Unit> getCopyTableImage() {
            return this.copyTableImage;
        }
    }

    public final void rememberTableActions(String messageId, TableActions actions) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(actions, "actions");
        this.tableActionsByMessage.put(messageId, actions);
    }

    public final void forgetTableActions(String messageId) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        this.tableActionsByMessage.remove(messageId);
    }

    public final TableActions selectionTableActions() {
        String msgId = singleMessageId();
        if (msgId == null) {
            return null;
        }
        return this.tableActionsByMessage.get(msgId);
    }

    public final MutableState<DragIntent> getDragIntent() {
        return this.dragIntent;
    }

    /* JADX INFO: compiled from: MinisTextKitSelection.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\tJ\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J$\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/ui/chat/SelectionController$DragIntent;", "", "point", "Landroidx/compose/ui/geometry/Offset;", "handle", "Lcom/openminis/app/ui/chat/SelectionController$Handle;", "<init>", "(JLcom/openminis/app/ui/chat/SelectionController$Handle;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getPoint-F1C5BW0", "()J", "J", "getHandle", "()Lcom/openminis/app/ui/chat/SelectionController$Handle;", "component1", "component1-F1C5BW0", "component2", "copy", "copy-3MmeM6k", "(JLcom/openminis/app/ui/chat/SelectionController$Handle;)Lcom/openminis/app/ui/chat/SelectionController$DragIntent;", "equals", "", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DragIntent {
        public static final int $stable = 0;
        private final Handle handle;
        private final long point;

        public /* synthetic */ DragIntent(long j, Handle handle, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, handle);
        }

        /* JADX INFO: renamed from: copy-3MmeM6k$default, reason: not valid java name */
        public static /* synthetic */ DragIntent m10813copy3MmeM6k$default(DragIntent dragIntent, long j, Handle handle, int i, Object obj) {
            if ((i & 1) != 0) {
                j = dragIntent.point;
            }
            if ((i & 2) != 0) {
                handle = dragIntent.handle;
            }
            return dragIntent.m10815copy3MmeM6k(j, handle);
        }

        /* JADX INFO: renamed from: component1-F1C5BW0, reason: not valid java name and from getter */
        public final long getPoint() {
            return this.point;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Handle getHandle() {
            return this.handle;
        }

        /* JADX INFO: renamed from: copy-3MmeM6k, reason: not valid java name */
        public final DragIntent m10815copy3MmeM6k(long point, Handle handle) {
            Intrinsics.checkNotNullParameter(handle, "handle");
            return new DragIntent(point, handle, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DragIntent)) {
                return false;
            }
            DragIntent dragIntent = (DragIntent) other;
            return Offset.m4956equalsimpl0(this.point, dragIntent.point) && this.handle == dragIntent.handle;
        }

        public int hashCode() {
            return (Offset.m4961hashCodeimpl(this.point) * 31) + this.handle.hashCode();
        }

        public String toString() {
            return "DragIntent(point=" + Offset.m4967toStringimpl(this.point) + ", handle=" + this.handle + ")";
        }

        private DragIntent(long point, Handle handle) {
            Intrinsics.checkNotNullParameter(handle, "handle");
            this.point = point;
            this.handle = handle;
        }

        public final Handle getHandle() {
            return this.handle;
        }

        /* JADX INFO: renamed from: getPoint-F1C5BW0, reason: not valid java name */
        public final long m10816getPointF1C5BW0() {
            return this.point;
        }
    }

    public final Function1<TextShardId, DocOrder> getDocumentOrder() {
        return this.documentOrder;
    }

    public final void setDocumentOrder(Function1<? super TextShardId, DocOrder> function1) {
        this.documentOrder = function1;
    }

    public final void register(final TextShard shard) {
        Intrinsics.checkNotNullParameter(shard, "shard");
        this.shards.put(shard.getId(), shard);
        registerText$app_githubDebug(new ShardText(shard.getId(), shard.getPlainText(), shard.getRawMarkdown(), new Function0() { // from class: com.openminis.app.ui.chat.SelectionController$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SelectionController.register$lambda$1(this.f$0, shard);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Float register$lambda$1(SelectionController this$0, TextShard $shard) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            long arg0$iv = $shard.getPositionInWindow().invoke().m4969unboximpl();
            int bits$iv$iv$iv = (int) (4294967295L & arg0$iv);
            objM13175constructorimpl = Result.m13175constructorimpl(Float.valueOf(Float.intBitsToFloat(bits$iv$iv$iv)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        return (Float) objM13175constructorimpl;
    }

    public final void registerText$app_githubDebug(ShardText text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.liveTexts.put(text.getId(), text);
        this.retired.remove(text.getId());
    }

    public final void unregister(TextShardId id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.shards.remove(id);
        ShardText live = this.liveTexts.remove(id);
        if (live != null && this.selection.getValue() != null) {
            final Float lastY = live.getY().invoke();
            this.retired.put(id, new ShardText(live.getId(), live.getPlainText(), live.getRawMarkdown(), new Function0() { // from class: com.openminis.app.ui.chat.SelectionController$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SelectionController.unregister$lambda$2(lastY);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Float unregister$lambda$2(Float $lastY) {
        return $lastY;
    }

    public final int retiredCount$app_githubDebug() {
        return this.retired.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ String textOf$default(SelectionController selectionController, TextShardId textShardId, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = MapsKt.emptyMap();
        }
        return selectionController.textOf(textShardId, map);
    }

    private final String textOf(TextShardId id, Map<TextShardId, String> registry) {
        String plainText;
        ShardText shardText = this.liveTexts.get(id);
        if (shardText != null && (plainText = shardText.getPlainText()) != null) {
            return plainText;
        }
        ShardText shardText2 = this.retired.get(id);
        return shardText2 != null ? shardText2.getPlainText() : registry.get(id);
    }

    private final Float yOf(TextShardId id) {
        Function0<Float> y;
        Function0<Float> y2;
        Float fInvoke;
        ShardText shardText = this.liveTexts.get(id);
        if (shardText != null && (y2 = shardText.getY()) != null && (fInvoke = y2.invoke()) != null) {
            return fInvoke;
        }
        ShardText shardText2 = this.retired.get(id);
        if (shardText2 == null || (y = shardText2.getY()) == null) {
            return null;
        }
        return y.invoke();
    }

    public final Integer compareShards$app_githubDebug(TextShardId a, TextShardId b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        if (Intrinsics.areEqual(a, b)) {
            return 0;
        }
        Function1<? super TextShardId, DocOrder> function1 = this.documentOrder;
        if (function1 != null) {
            DocOrder oa = function1.invoke(a);
            DocOrder ob = function1.invoke(b);
            if (oa != null && ob != null) {
                return Integer.valueOf(oa.compareTo(ob));
            }
        }
        Integer numSameBlockOrder = MinisTextKitSelectionKt.sameBlockOrder(a, b);
        if (numSameBlockOrder != null) {
            int it = numSameBlockOrder.intValue();
            return Integer.valueOf(it);
        }
        Float fYOf = yOf(a);
        if (fYOf == null) {
            return null;
        }
        float ya = fYOf.floatValue();
        Float fYOf2 = yOf(b);
        if (fYOf2 == null) {
            return null;
        }
        float yb = fYOf2.floatValue();
        return Integer.valueOf(Float.compare(ya, yb));
    }

    public final Map<TextShardId, TextShard> currentShards$app_githubDebug() {
        return this.shards;
    }

    /* JADX INFO: renamed from: hitTest-k-4lQ0M, reason: not valid java name */
    public final TextPosition m10810hitTestk4lQ0M(long windowPoint) {
        Pair<TextShard, Offset> pairM10807locateShardk4lQ0M = m10807locateShardk4lQ0M(windowPoint);
        if (pairM10807locateShardk4lQ0M == null) {
            return null;
        }
        TextShard shard = pairM10807locateShardk4lQ0M.component1();
        long localPoint = pairM10807locateShardk4lQ0M.component2().m4969unboximpl();
        int offset = RangesKt.coerceIn(shard.getTextLayoutResult().m7350getOffsetForPositionk4lQ0M(localPoint), 0, shard.getPlainText().length());
        return new TextPosition(shard.getId(), offset);
    }

    /* JADX INFO: renamed from: hitTestStrict-k-4lQ0M, reason: not valid java name */
    public final TextPosition m10811hitTestStrictk4lQ0M(long windowPoint) {
        Iterator<TextShard> it = this.shards.values().iterator();
        while (it.hasNext()) {
            TextShard shard = it.next();
            long origin = shard.getPositionInWindow().invoke().m4969unboximpl();
            if (!Offset.m4956equalsimpl0(origin, Offset.INSTANCE.m4975getZeroF1C5BW0())) {
                long size = shard.getSizePx().invoke().m8121unboximpl();
                float x$iv = (int) (size >> 32);
                float y$iv = (int) (size & 4294967295L);
                long v1$iv$iv = Float.floatToRawIntBits(x$iv);
                Iterator<TextShard> it2 = it;
                long v2$iv$iv = Float.floatToRawIntBits(y$iv);
                long d = Offset.m4951constructorimpl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
                int bits$iv$iv$iv = (int) (d >> 32);
                float width$iv = Float.intBitsToFloat(bits$iv$iv$iv);
                int bits$iv$iv$iv2 = (int) (d & 4294967295L);
                float height$iv = Float.intBitsToFloat(bits$iv$iv$iv2);
                long v1$iv$iv2 = Float.floatToRawIntBits(width$iv);
                long v2$iv$iv2 = Float.floatToRawIntBits(height$iv);
                Rect rect = RectKt.m4999Recttz77jQw(origin, Size.m5019constructorimpl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)));
                if (rect.m4985containsk4lQ0M(windowPoint)) {
                    long local = Offset.m4963minusMKHz9U(windowPoint, origin);
                    int offset = RangesKt.coerceIn(shard.getTextLayoutResult().m7350getOffsetForPositionk4lQ0M(local), 0, shard.getPlainText().length());
                    return new TextPosition(shard.getId(), offset);
                }
                it = it2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: locateShard-k-4lQ0M, reason: not valid java name */
    private final Pair<TextShard, Offset> m10807locateShardk4lQ0M(long windowPoint) {
        windowPoint = windowPoint;
        Pair<TextShard, Offset> pair = null;
        Iterator<TextShard> it = this.shards.values().iterator();
        while (it.hasNext()) {
            TextShard shard = it.next();
            long origin = shard.getPositionInWindow().invoke().m4969unboximpl();
            long size = shard.getSizePx().invoke().m8121unboximpl();
            float x$iv = (int) (size >> 32);
            it = it;
            float y$iv = (int) (size & 4294967295L);
            long v1$iv$iv = Float.floatToRawIntBits(x$iv);
            long v2$iv$iv = Float.floatToRawIntBits(y$iv);
            long d = Offset.m4951constructorimpl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
            int bits$iv$iv$iv = (int) (d >> 32);
            float width$iv = Float.intBitsToFloat(bits$iv$iv$iv);
            int bits$iv$iv$iv2 = (int) (d & 4294967295L);
            float height$iv = Float.intBitsToFloat(bits$iv$iv$iv2);
            long v1$iv$iv2 = Float.floatToRawIntBits(width$iv);
            long v2$iv$iv2 = Float.floatToRawIntBits(height$iv);
            Rect rect = RectKt.m4999Recttz77jQw(origin, Size.m5019constructorimpl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)));
            if (rect.m4985containsk4lQ0M(windowPoint)) {
                return TuplesKt.to(shard, Offset.m4948boximpl(Offset.m4963minusMKHz9U(windowPoint, origin)));
            }
            if (pair == null) {
                int bits$iv$iv$iv3 = (int) (windowPoint >> 32);
                float clampedX = RangesKt.coerceIn(Float.intBitsToFloat(bits$iv$iv$iv3), rect.getLeft(), RangesKt.coerceAtLeast(rect.getRight(), rect.getLeft()));
                int bits$iv$iv$iv4 = (int) (windowPoint & 4294967295L);
                float clampedY = RangesKt.coerceIn(Float.intBitsToFloat(bits$iv$iv$iv4), rect.getTop(), RangesKt.coerceAtLeast(rect.getBottom(), rect.getTop()));
                int bits$iv$iv$iv5 = (int) (origin >> 32);
                float x$iv2 = clampedX - Float.intBitsToFloat(bits$iv$iv$iv5);
                int bits$iv$iv$iv6 = (int) (origin & 4294967295L);
                float y$iv2 = clampedY - Float.intBitsToFloat(bits$iv$iv$iv6);
                long v1$iv$iv3 = Float.floatToRawIntBits(x$iv2);
                long v2$iv$iv3 = Float.floatToRawIntBits(y$iv2);
                pair = TuplesKt.to(shard, Offset.m4948boximpl(Offset.m4951constructorimpl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L))));
            } else {
                TextShard curBest = pair.component1();
                long curOrigin = curBest.getPositionInWindow().invoke().m4969unboximpl();
                long curSize = curBest.getSizePx().invoke().m8121unboximpl();
                int bits$iv$iv$iv7 = (int) (curOrigin & 4294967295L);
                int $i$f$unpackInt2 = (int) (curSize & 4294967295L);
                float curCenterY = Float.intBitsToFloat(bits$iv$iv$iv7) + ($i$f$unpackInt2 / 2.0f);
                int bits$iv$iv$iv8 = (int) (origin & 4294967295L);
                float newCenterY = Float.intBitsToFloat(bits$iv$iv$iv8) + (((int) (size & 4294967295L)) / 2.0f);
                int bits$iv$iv$iv9 = (int) (windowPoint & 4294967295L);
                int bits$iv$iv$iv10 = (int) (windowPoint & 4294967295L);
                if (Math.abs(newCenterY - Float.intBitsToFloat(bits$iv$iv$iv9)) < Math.abs(curCenterY - Float.intBitsToFloat(bits$iv$iv$iv10))) {
                    int bits$iv$iv$iv11 = (int) (windowPoint >> 32);
                    float clampedX2 = RangesKt.coerceIn(Float.intBitsToFloat(bits$iv$iv$iv11), rect.getLeft(), RangesKt.coerceAtLeast(rect.getRight(), rect.getLeft()));
                    int bits$iv$iv$iv12 = (int) (windowPoint & 4294967295L);
                    float clampedY2 = RangesKt.coerceIn(Float.intBitsToFloat(bits$iv$iv$iv12), rect.getTop(), RangesKt.coerceAtLeast(rect.getBottom(), rect.getTop()));
                    int bits$iv$iv$iv13 = (int) (origin >> 32);
                    float x$iv3 = clampedX2 - Float.intBitsToFloat(bits$iv$iv$iv13);
                    int bits$iv$iv$iv14 = (int) (origin & 4294967295L);
                    float y$iv3 = clampedY2 - Float.intBitsToFloat(bits$iv$iv$iv14);
                    long v1$iv$iv4 = Float.floatToRawIntBits(x$iv3);
                    long v2$iv$iv4 = Float.floatToRawIntBits(y$iv3);
                    pair = TuplesKt.to(shard, Offset.m4948boximpl(Offset.m4951constructorimpl((v1$iv$iv4 << 32) | (v2$iv$iv4 & 4294967295L))));
                }
            }
        }
        return pair;
    }

    public final void beginSelection(TextPosition pos) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        this.retired.clear();
        this.selection.setValue(new TextSelection(pos, pos));
    }

    public final void beginSelectionWord(TextPosition pos) {
        int i;
        Intrinsics.checkNotNullParameter(pos, "pos");
        this.retired.clear();
        TextShard shard = currentShards$app_githubDebug().get(pos.getShard());
        if (shard == null) {
            beginSelection(pos);
            return;
        }
        String text = shard.getPlainText();
        if (text.length() == 0) {
            beginSelection(pos);
            return;
        }
        if (shard.getIsAtomicUnit()) {
            String $this$indexOfFirst$iv = text;
            int index$iv = 0;
            int length = $this$indexOfFirst$iv.length();
            while (true) {
                i = -1;
                if (index$iv < length) {
                    char it = $this$indexOfFirst$iv.charAt(index$iv);
                    if (!CharsKt.isWhitespace(it)) {
                        break;
                    } else {
                        index$iv++;
                    }
                } else {
                    index$iv = -1;
                    break;
                }
            }
            int start = index$iv;
            if (start < 0) {
                beginSelection(pos);
                return;
            }
            String $this$indexOfLast$iv = text;
            int length2 = $this$indexOfLast$iv.length() - 1;
            if (length2 >= 0) {
                do {
                    int index$iv2 = length2;
                    length2--;
                    char it2 = $this$indexOfLast$iv.charAt(index$iv2);
                    if (!CharsKt.isWhitespace(it2)) {
                        i = index$iv2;
                        break;
                    }
                } while (length2 >= 0);
            }
            int end = i + 1;
            this.selection.setValue(new TextSelection(new TextPosition(pos.getShard(), start), new TextPosition(pos.getShard(), end)));
            return;
        }
        Pair<Integer, Integer> pairWordBoundsAt = wordBoundsAt(text, pos.getCharOffset());
        int lo = pairWordBoundsAt.component1().intValue();
        int hi = pairWordBoundsAt.component2().intValue();
        if (hi <= lo) {
            beginSelection(pos);
        } else {
            this.selection.setValue(new TextSelection(new TextPosition(pos.getShard(), lo), new TextPosition(pos.getShard(), hi)));
        }
    }

    private final Pair<Integer, Integer> wordBoundsAt(String text, int offset) {
        if (text.length() == 0) {
            return TuplesKt.to(0, 0);
        }
        int len = text.length();
        int clamped = RangesKt.coerceIn(offset, 0, len);
        Set sentenceStops = SetsKt.setOf((Object[]) new Character[]{(char) 12290, (char) 65311, (char) 65281, (char) 65307, (char) 65306, (char) 65292, (char) 12289, '.', '?', '!', ';', Character.valueOf(AbstractJsonLexerKt.COLON), Character.valueOf(AbstractJsonLexerKt.COMMA), '\n', Character.valueOf(CharUtils.CR)});
        int lo = RangesKt.coerceAtLeast(RangesKt.coerceAtMost(clamped, len - 1), 0);
        while (lo > 0 && !sentenceStops.contains(Character.valueOf(text.charAt(lo - 1)))) {
            lo--;
        }
        while (lo < len && CharsKt.isWhitespace(text.charAt(lo))) {
            lo++;
        }
        int hi = RangesKt.coerceIn(clamped, 0, len);
        while (hi < len && !sentenceStops.contains(Character.valueOf(text.charAt(hi)))) {
            hi++;
        }
        if (hi < len) {
            hi++;
        }
        while (hi > lo && CharsKt.isWhitespace(text.charAt(hi - 1))) {
            hi--;
        }
        if (hi > lo) {
            return TuplesKt.to(Integer.valueOf(lo), Integer.valueOf(hi));
        }
        int s = RangesKt.coerceIn(clamped, 0, RangesKt.coerceAtLeast(len - 1, 0));
        return TuplesKt.to(Integer.valueOf(s), Integer.valueOf(RangesKt.coerceAtMost(s + 1, len)));
    }

    public final void extendSelectionTo(TextPosition pos) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        TextSelection cur = this.selection.getValue();
        if (cur == null) {
            return;
        }
        this.selection.setValue(TextSelection.copy$default(cur, null, pos, 1, null));
    }

    public final void replaceStart(TextPosition pos) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        TextSelection cur = this.selection.getValue();
        if (cur == null || Intrinsics.areEqual(cur.getStart(), pos)) {
            return;
        }
        this.selection.setValue(TextSelection.copy$default(cur, pos, null, 2, null));
    }

    public final void replaceEnd(TextPosition pos) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        TextSelection cur = this.selection.getValue();
        if (cur == null || Intrinsics.areEqual(cur.getEnd(), pos)) {
            return;
        }
        this.selection.setValue(TextSelection.copy$default(cur, null, pos, 1, null));
    }

    public final void clearSelection() {
        this.selection.setValue(null);
        this.retired.clear();
        this.messageMarkdownCache.clear();
        this.contextMenuRequest.setValue(null);
    }

    public final MutableState<Offset> getContextMenuRequest() {
        return this.contextMenuRequest;
    }

    /* JADX INFO: renamed from: requestContextMenu-k-4lQ0M, reason: not valid java name */
    public final void m10812requestContextMenuk4lQ0M(long windowPoint) {
        this.contextMenuRequest.setValue(Offset.m4948boximpl(windowPoint));
    }

    public final void dismissContextMenu() {
        this.contextMenuRequest.setValue(null);
    }

    public final boolean selectionContains(TextPosition pos) {
        Pair<TextPosition, TextPosition> pairOrderedEndpoints;
        Intrinsics.checkNotNullParameter(pos, "pos");
        TextSelection sel = this.selection.getValue();
        if (sel == null || (pairOrderedEndpoints = orderedEndpoints(sel)) == null) {
            return false;
        }
        TextPosition first = pairOrderedEndpoints.component1();
        TextPosition last = pairOrderedEndpoints.component2();
        if (Intrinsics.areEqual(first.getShard(), last.getShard())) {
            return Intrinsics.areEqual(pos.getShard(), first.getShard()) && pos.getCharOffset() >= first.getCharOffset() && pos.getCharOffset() <= last.getCharOffset();
        }
        TextShardId shard = pos.getShard();
        if (Intrinsics.areEqual(shard, first.getShard())) {
            return pos.getCharOffset() >= first.getCharOffset();
        }
        if (Intrinsics.areEqual(shard, last.getShard())) {
            return pos.getCharOffset() <= last.getCharOffset();
        }
        return MinisTextKitSelectionKt.isShardBetween(this, first.getShard(), last.getShard(), pos.getShard());
    }

    public final String singleMessageId() {
        TextSelection sel = this.selection.getValue();
        if (sel == null) {
            return null;
        }
        String a = sel.getStart().getShard().getMessageId();
        String b = sel.getEnd().getShard().getMessageId();
        if (Intrinsics.areEqual(a, b)) {
            return a;
        }
        return null;
    }

    /* JADX INFO: renamed from: handleAnchor-x-9fifI, reason: not valid java name */
    public final Offset m10809handleAnchorx9fifI(Handle handle) {
        Pair<TextPosition, TextPosition> pairOrderedEndpoints;
        TextPosition textPosition;
        Object objM13175constructorimpl;
        Pair pair;
        Rect boundingBox;
        Intrinsics.checkNotNullParameter(handle, "handle");
        TextSelection sel = this.selection.getValue();
        if (sel == null || (pairOrderedEndpoints = orderedEndpoints(sel)) == null) {
            return null;
        }
        TextPosition first = pairOrderedEndpoints.component1();
        TextPosition last = pairOrderedEndpoints.component2();
        switch (WhenMappings.$EnumSwitchMapping$0[handle.ordinal()]) {
            case 1:
                textPosition = first;
                break;
            case 2:
                textPosition = last;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        TextPosition endpoint = textPosition;
        TextShard shard = this.shards.get(endpoint.getShard());
        if (shard == null) {
            return null;
        }
        long origin = shard.getPositionInWindow().invoke().m4969unboximpl();
        if (Offset.m4956equalsimpl0(origin, Offset.INSTANCE.m4975getZeroF1C5BW0())) {
            return null;
        }
        TextLayoutResult tlr = shard.getTextLayoutResult();
        int laidOutLen = tlr.getLayoutInput().getText().length();
        int clampedOffset = RangesKt.coerceIn(endpoint.getCharOffset(), 0, laidOutLen);
        if (laidOutLen <= 0) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            SelectionController selectionController = this;
            switch (WhenMappings.$EnumSwitchMapping$0[handle.ordinal()]) {
                case 1:
                    int charForStart = RangesKt.coerceAtLeast(RangesKt.coerceAtMost(clampedOffset, laidOutLen - 1), 0);
                    boundingBox = tlr.getBoundingBox(charForStart);
                    break;
                case 2:
                    int charForEnd = RangesKt.coerceIn(clampedOffset - 1, 0, laidOutLen - 1);
                    boundingBox = tlr.getBoundingBox(charForEnd);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            objM13175constructorimpl = Result.m13175constructorimpl(boundingBox);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        Rect box = (Rect) objM13175constructorimpl;
        if (box == null) {
            return null;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[handle.ordinal()]) {
            case 1:
                pair = TuplesKt.to(Float.valueOf(box.getLeft()), Float.valueOf(box.getBottom()));
                break;
            case 2:
                pair = TuplesKt.to(Float.valueOf(box.getRight()), Float.valueOf(box.getBottom()));
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        float lx = ((Number) pair.component1()).floatValue();
        float by = ((Number) pair.component2()).floatValue();
        int bits$iv$iv$iv = (int) (origin >> 32);
        float x$iv = Float.intBitsToFloat(bits$iv$iv$iv) + lx;
        int bits$iv$iv$iv2 = (int) (origin & 4294967295L);
        float y$iv = Float.intBitsToFloat(bits$iv$iv$iv2) + by;
        int $i$f$Offset = Float.floatToRawIntBits(x$iv);
        long v1$iv$iv = $i$f$Offset;
        long v2$iv$iv = Float.floatToRawIntBits(y$iv);
        long result = Offset.m4951constructorimpl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
        return Offset.m4948boximpl(result);
    }

    /* JADX INFO: renamed from: grabHandleAt-3MmeM6k, reason: not valid java name */
    public final Handle m10808grabHandleAt3MmeM6k(long p, float hitSlopPx) {
        Handle handle;
        Float fValueOf;
        Offset start = m10809handleAnchorx9fifI(Handle.Start);
        Offset end = m10809handleAnchorx9fifI(Handle.End);
        float ds = grabHandleAt_3MmeM6k$within(hitSlopPx, p, start);
        float de = grabHandleAt_3MmeM6k$within(hitSlopPx, p, end);
        if (ds <= de) {
            handle = Handle.Start;
            fValueOf = Float.valueOf(ds);
        } else {
            handle = Handle.End;
            fValueOf = Float.valueOf(de);
        }
        Pair nearest = TuplesKt.to(handle, fValueOf);
        if (((Number) nearest.getSecond()).floatValue() <= 1.5f * hitSlopPx) {
            return (Handle) nearest.getFirst();
        }
        return null;
    }

    private static final float grabHandleAt_3MmeM6k$within(float $hitSlopPx, long $p, Offset anchor) {
        if (anchor == null) {
            return Float.MAX_VALUE;
        }
        long arg0$iv = anchor.m4969unboximpl();
        int bits$iv$iv$iv = (int) (arg0$iv >> 32);
        float cx = Float.intBitsToFloat(bits$iv$iv$iv);
        long arg0$iv2 = anchor.m4969unboximpl();
        int bits$iv$iv$iv2 = (int) (arg0$iv2 & 4294967295L);
        float cy = Float.intBitsToFloat(bits$iv$iv$iv2) + ($hitSlopPx / 2.0f);
        int bits$iv$iv$iv3 = (int) ($p >> 32);
        float dx = Float.intBitsToFloat(bits$iv$iv$iv3) - cx;
        int bits$iv$iv$iv4 = (int) ($p & 4294967295L);
        float dy = Float.intBitsToFloat(bits$iv$iv$iv4) - cy;
        return (float) Math.sqrt((dx * dx) + (dy * dy));
    }

    /* JADX INFO: renamed from: distance-0a9Yr6o, reason: not valid java name */
    private final float m10806distance0a9Yr6o(long a, long b) {
        int bits$iv$iv$iv = (int) (a >> 32);
        int bits$iv$iv$iv2 = (int) (b >> 32);
        float dx = Float.intBitsToFloat(bits$iv$iv$iv) - Float.intBitsToFloat(bits$iv$iv$iv2);
        int bits$iv$iv$iv3 = (int) (a & 4294967295L);
        int bits$iv$iv$iv4 = (int) (4294967295L & b);
        float dy = Float.intBitsToFloat(bits$iv$iv$iv3) - Float.intBitsToFloat(bits$iv$iv$iv4);
        return (float) Math.sqrt((dx * dx) + (dy * dy));
    }

    public final Rect selectionWindowRect() {
        Pair<TextPosition, TextPosition> pairOrderedEndpoints;
        TextShard lastShard;
        TextSelection sel = this.selection.getValue();
        if (sel == null || (pairOrderedEndpoints = orderedEndpoints(sel)) == null) {
            return null;
        }
        TextPosition first = pairOrderedEndpoints.component1();
        TextPosition last = pairOrderedEndpoints.component2();
        TextShard firstShard = this.shards.get(first.getShard());
        if (firstShard == null || (lastShard = this.shards.get(last.getShard())) == null) {
            return null;
        }
        Rect firstBox = firstShard.getTextLayoutResult().getBoundingBox(RangesKt.coerceAtLeast(RangesKt.coerceIn(first.getCharOffset(), 0, firstShard.getTextLayoutResult().getLayoutInput().getText().length() - 1), 0));
        Rect lastBox = lastShard.getTextLayoutResult().getBoundingBox(RangesKt.coerceAtLeast(RangesKt.coerceIn(last.getCharOffset(), 0, lastShard.getTextLayoutResult().getLayoutInput().getText().length() - 1), 0));
        long jM4969unboximpl = firstShard.getPositionInWindow().invoke().m4969unboximpl();
        float x$iv = firstBox.getLeft();
        float y$iv = firstBox.getTop();
        long v1$iv$iv = Float.floatToRawIntBits(x$iv);
        long v2$iv$iv = Float.floatToRawIntBits(y$iv);
        long topLeft = Offset.m4964plusMKHz9U(jM4969unboximpl, Offset.m4951constructorimpl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L)));
        long jM4969unboximpl2 = lastShard.getPositionInWindow().invoke().m4969unboximpl();
        float x$iv2 = lastBox.getRight();
        float y$iv2 = lastBox.getBottom();
        long v1$iv$iv2 = Float.floatToRawIntBits(x$iv2);
        long v2$iv$iv2 = Float.floatToRawIntBits(y$iv2);
        long bottomRight = Offset.m4964plusMKHz9U(jM4969unboximpl2, Offset.m4951constructorimpl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)));
        return RectKt.m4997Rect0a9Yr6o(topLeft, bottomRight);
    }

    public final Float handlesCenterX() {
        Offset s = m10809handleAnchorx9fifI(Handle.Start);
        Offset e = m10809handleAnchorx9fifI(Handle.End);
        if (s != null && e != null) {
            long arg0$iv = s.m4969unboximpl();
            int bits$iv$iv$iv = (int) (arg0$iv >> 32);
            float fIntBitsToFloat = Float.intBitsToFloat(bits$iv$iv$iv);
            long arg0$iv2 = e.m4969unboximpl();
            int bits$iv$iv$iv2 = (int) (arg0$iv2 >> 32);
            return Float.valueOf((fIntBitsToFloat + Float.intBitsToFloat(bits$iv$iv$iv2)) / 2.0f);
        }
        if (s != null) {
            long arg0$iv3 = s.m4969unboximpl();
            int bits$iv$iv$iv3 = (int) (arg0$iv3 >> 32);
            return Float.valueOf(Float.intBitsToFloat(bits$iv$iv$iv3));
        }
        if (e == null) {
            return null;
        }
        long arg0$iv4 = e.m4969unboximpl();
        int bits$iv$iv$iv4 = (int) (arg0$iv4 >> 32);
        return Float.valueOf(Float.intBitsToFloat(bits$iv$iv$iv4));
    }

    public final Rect draggedHandleLineRect(Handle handle) {
        Pair<TextPosition, TextPosition> pairOrderedEndpoints;
        TextPosition first;
        int iCoerceAtLeast;
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(handle, "handle");
        TextSelection sel = this.selection.getValue();
        if (sel == null || (pairOrderedEndpoints = orderedEndpoints(sel)) == null) {
            return null;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[handle.ordinal()]) {
            case 1:
                first = pairOrderedEndpoints.getFirst();
                break;
            case 2:
                first = pairOrderedEndpoints.getSecond();
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        TextPosition endpoint = first;
        TextShard shard = this.shards.get(endpoint.getShard());
        if (shard == null) {
            return null;
        }
        long origin = shard.getPositionInWindow().invoke().m4969unboximpl();
        if (Offset.m4956equalsimpl0(origin, Offset.INSTANCE.m4975getZeroF1C5BW0())) {
            return null;
        }
        TextLayoutResult tlr = shard.getTextLayoutResult();
        int len = tlr.getLayoutInput().getText().length();
        if (len <= 0) {
            return null;
        }
        int clamped = RangesKt.coerceIn(endpoint.getCharOffset(), 0, len);
        switch (WhenMappings.$EnumSwitchMapping$0[handle.ordinal()]) {
            case 1:
                iCoerceAtLeast = RangesKt.coerceAtLeast(RangesKt.coerceAtMost(clamped, len - 1), 0);
                break;
            case 2:
                iCoerceAtLeast = RangesKt.coerceIn(clamped - 1, 0, len - 1);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        int charIdx = iCoerceAtLeast;
        try {
            Result.Companion companion = Result.INSTANCE;
            SelectionController selectionController = this;
            objM13175constructorimpl = Result.m13175constructorimpl(tlr.getBoundingBox(charIdx));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        Rect box = (Rect) objM13175constructorimpl;
        if (box == null) {
            return null;
        }
        int bits$iv$iv$iv = (int) (origin >> 32);
        int bits$iv$iv$iv2 = (int) (origin & 4294967295L);
        int bits$iv$iv$iv3 = (int) (origin >> 32);
        int bits$iv$iv$iv4 = (int) (origin & 4294967295L);
        return new Rect(Float.intBitsToFloat(bits$iv$iv$iv) + box.getLeft(), Float.intBitsToFloat(bits$iv$iv$iv2) + box.getTop(), Float.intBitsToFloat(bits$iv$iv$iv3) + box.getRight(), Float.intBitsToFloat(bits$iv$iv$iv4) + box.getBottom());
    }

    public final Rect visibleSelectionEndLineRect() {
        Pair<TextPosition, TextPosition> pairOrderedEndpoints;
        int lineCount;
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        TextPosition first;
        TextPosition last;
        TextShard lastShard;
        Object objM13175constructorimpl3;
        TextSelection sel = this.selection.getValue();
        if (sel == null || (pairOrderedEndpoints = orderedEndpoints(sel)) == null) {
            return null;
        }
        TextPosition first2 = pairOrderedEndpoints.component1();
        TextPosition last2 = pairOrderedEndpoints.component2();
        TextShard lastShard2 = this.shards.get(last2.getShard());
        if (lastShard2 != null && !Offset.m4956equalsimpl0(lastShard2.getPositionInWindow().invoke().m4969unboximpl(), Offset.INSTANCE.m4975getZeroF1C5BW0())) {
            TextLayoutResult tlr = lastShard2.getTextLayoutResult();
            int len = tlr.getLayoutInput().getText().length();
            if (len > 0) {
                int charIdx = RangesKt.coerceIn(last2.getCharOffset() - 1, 0, len - 1);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    SelectionController selectionController = this;
                    objM13175constructorimpl3 = Result.m13175constructorimpl(tlr.getBoundingBox(charIdx));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl3 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m13181isFailureimpl(objM13175constructorimpl3)) {
                    objM13175constructorimpl3 = null;
                }
                Rect box = (Rect) objM13175constructorimpl3;
                if (box != null) {
                    long origin = lastShard2.getPositionInWindow().invoke().m4969unboximpl();
                    int bits$iv$iv$iv = (int) (origin >> 32);
                    int bits$iv$iv$iv2 = (int) (origin & 4294967295L);
                    int bits$iv$iv$iv3 = (int) (origin >> 32);
                    int bits$iv$iv$iv4 = (int) (origin & 4294967295L);
                    return new Rect(Float.intBitsToFloat(bits$iv$iv$iv) + box.getLeft(), Float.intBitsToFloat(bits$iv$iv$iv2) + box.getTop(), Float.intBitsToFloat(bits$iv$iv$iv3) + box.getRight(), Float.intBitsToFloat(bits$iv$iv$iv4) + box.getBottom());
                }
            }
        }
        float bestBottom = Float.NEGATIVE_INFINITY;
        TextShard bestShard = null;
        for (Map.Entry<TextShardId, TextShard> entry : this.shards.entrySet()) {
            TextShardId id = entry.getKey();
            TextShard shard = entry.getValue();
            long origin2 = shard.getPositionInWindow().invoke().m4969unboximpl();
            if (Offset.m4956equalsimpl0(origin2, Offset.INSTANCE.m4975getZeroF1C5BW0())) {
                first = first2;
                last = last2;
                lastShard = lastShard2;
            } else {
                boolean isFirst = Intrinsics.areEqual(id, first2.getShard());
                boolean isLast = Intrinsics.areEqual(id, last2.getShard());
                boolean isBetween = (isFirst || isLast || !MinisTextKitSelectionKt.isShardBetween(this, first2.getShard(), last2.getShard(), id)) ? false : true;
                if (isFirst || isLast || isBetween) {
                    first = first2;
                    last = last2;
                    int bits$iv$iv$iv5 = (int) (origin2 & 4294967295L);
                    float fIntBitsToFloat = Float.intBitsToFloat(bits$iv$iv$iv5);
                    long arg0$iv = shard.getSizePx().invoke().m8121unboximpl();
                    lastShard = lastShard2;
                    float bottom = fIntBitsToFloat + ((int) (arg0$iv & 4294967295L));
                    if (bottom > bestBottom) {
                        bestBottom = bottom;
                        bestShard = shard;
                        first2 = first;
                        last2 = last;
                        lastShard2 = lastShard;
                    }
                } else {
                    first = first2;
                    last = last2;
                    lastShard = lastShard2;
                }
            }
            first2 = first;
            last2 = last;
            lastShard2 = lastShard;
        }
        if (bestShard == null) {
            return null;
        }
        TextShard tail = bestShard;
        TextLayoutResult tlr2 = tail.getTextLayoutResult();
        if (tlr2.getLayoutInput().getText().length() <= 0 || (lineCount = tlr2.getLineCount()) <= 0) {
            return null;
        }
        int lastLine = lineCount - 1;
        try {
            Result.Companion companion3 = Result.INSTANCE;
            SelectionController selectionController2 = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Float.valueOf(tlr2.getLineTop(lastLine)));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        Float f = (Float) objM13175constructorimpl;
        if (f == null) {
            return null;
        }
        float lineTop = f.floatValue();
        try {
            Result.Companion companion5 = Result.INSTANCE;
            SelectionController selectionController3 = this;
            objM13175constructorimpl2 = Result.m13175constructorimpl(Float.valueOf(tlr2.getLineBottom(lastLine)));
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.INSTANCE;
            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th3));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
            objM13175constructorimpl2 = null;
        }
        Float f2 = (Float) objM13175constructorimpl2;
        if (f2 == null) {
            return null;
        }
        float lineBottom = f2.floatValue();
        long origin3 = tail.getPositionInWindow().invoke().m4969unboximpl();
        int bits$iv$iv$iv6 = (int) (origin3 >> 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat(bits$iv$iv$iv6);
        int bits$iv$iv$iv7 = (int) (origin3 & 4294967295L);
        float fIntBitsToFloat3 = Float.intBitsToFloat(bits$iv$iv$iv7) + lineTop;
        int bits$iv$iv$iv8 = (int) (origin3 >> 32);
        float fIntBitsToFloat4 = Float.intBitsToFloat(bits$iv$iv$iv8);
        long arg0$iv2 = tail.getSizePx().invoke().m8121unboximpl();
        int bits$iv$iv$iv9 = (int) (origin3 & 4294967295L);
        return new Rect(fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4 + ((int) (arg0$iv2 >> 32)), Float.intBitsToFloat(bits$iv$iv$iv9) + lineBottom);
    }

    public final Rect visibleSelectionWindowRect() {
        TextSelection sel;
        Pair<TextPosition, TextPosition> pairOrderedEndpoints;
        Pair<TextPosition, TextPosition> pair;
        TextPosition first;
        TextPosition last;
        int i;
        int iCoerceIn;
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        this = this;
        TextSelection sel2 = this.selection.getValue();
        if (sel2 == null || (pairOrderedEndpoints = this.orderedEndpoints((sel = sel2))) == null) {
            return null;
        }
        Pair<TextPosition, TextPosition> pair2 = pairOrderedEndpoints;
        TextPosition first2 = pair2.component1();
        TextPosition last2 = pair2.component2();
        Iterator<Map.Entry<TextShardId, TextShard>> it = this.shards.entrySet().iterator();
        float maxB = Float.NEGATIVE_INFINITY;
        float maxB2 = Float.NEGATIVE_INFINITY;
        float maxR = Float.POSITIVE_INFINITY;
        float minT = Float.POSITIVE_INFINITY;
        while (it.hasNext()) {
            Map.Entry<TextShardId, TextShard> next = it.next();
            TextShardId id = next.getKey();
            TextShard shard = next.getValue();
            boolean isFirstHere = Intrinsics.areEqual(id, first2.getShard());
            boolean isLastHere = Intrinsics.areEqual(id, last2.getShard());
            boolean isBetween = (isFirstHere || isLastHere || !MinisTextKitSelectionKt.isShardBetween(this, first2.getShard(), last2.getShard(), id)) ? false : true;
            if (isFirstHere || isLastHere || isBetween) {
                TextLayoutResult tlr = shard.getTextLayoutResult();
                int laidOutLen = tlr.getLayoutInput().getText().length();
                if (laidOutLen > 0) {
                    if (isFirstHere) {
                        i = 0;
                        iCoerceIn = RangesKt.coerceIn(first2.getCharOffset(), 0, laidOutLen);
                    } else {
                        i = 0;
                        iCoerceIn = 0;
                    }
                    int from = iCoerceIn;
                    int to = isLastHere ? RangesKt.coerceIn(last2.getCharOffset(), i, laidOutLen) : laidOutLen;
                    pair = pair2;
                    first = first2;
                    int lo = Math.min(from, to);
                    last = last2;
                    int hi = Math.max(from, to);
                    if (hi > lo) {
                        long origin = shard.getPositionInWindow().invoke().m4969unboximpl();
                        if (!Offset.m4956equalsimpl0(origin, Offset.INSTANCE.m4975getZeroF1C5BW0())) {
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                SelectionController selectionController = this;
                                try {
                                    objM13175constructorimpl = Result.m13175constructorimpl(tlr.getBoundingBox(RangesKt.coerceAtLeast(RangesKt.coerceAtMost(lo, laidOutLen - 1), 0)));
                                } catch (Throwable th) {
                                    th = th;
                                    Result.Companion companion2 = Result.INSTANCE;
                                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                objM13175constructorimpl = null;
                            }
                            Rect startBox = (Rect) objM13175constructorimpl;
                            if (startBox != null) {
                                try {
                                    Result.Companion companion3 = Result.INSTANCE;
                                    SelectionController selectionController2 = this;
                                    objM13175constructorimpl2 = Result.m13175constructorimpl(tlr.getBoundingBox(RangesKt.coerceIn(hi - 1, 0, laidOutLen - 1)));
                                } catch (Throwable th3) {
                                    Result.Companion companion4 = Result.INSTANCE;
                                    objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th3));
                                }
                                if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                                    objM13175constructorimpl2 = null;
                                }
                                Rect endBox = (Rect) objM13175constructorimpl2;
                                if (endBox != null) {
                                    int bits$iv$iv$iv = (int) (origin >> 32);
                                    float left = Float.intBitsToFloat(bits$iv$iv$iv) + Math.min(startBox.getLeft(), endBox.getLeft());
                                    int bits$iv$iv$iv2 = (int) (origin & 4294967295L);
                                    float top = Float.intBitsToFloat(bits$iv$iv$iv2) + Math.min(startBox.getTop(), endBox.getTop());
                                    Iterator<Map.Entry<TextShardId, TextShard>> it2 = it;
                                    float maxB3 = maxB;
                                    int bits$iv$iv$iv3 = (int) (origin >> 32);
                                    float right = Float.intBitsToFloat(bits$iv$iv$iv3) + Math.max(startBox.getRight(), endBox.getRight());
                                    int bits$iv$iv$iv4 = (int) (origin & 4294967295L);
                                    float bottom = Float.intBitsToFloat(bits$iv$iv$iv4) + Math.max(startBox.getBottom(), endBox.getBottom());
                                    if (left < minT) {
                                        minT = left;
                                    }
                                    if (top < maxR) {
                                        maxR = top;
                                    }
                                    if (right > maxB2) {
                                        maxB2 = right;
                                    }
                                    if (bottom > maxB3) {
                                        maxB = bottom;
                                        it = it2;
                                        sel = sel;
                                        pair2 = pair;
                                        first2 = first;
                                        last2 = last;
                                    } else {
                                        it = it2;
                                        sel = sel;
                                        pair2 = pair;
                                        first2 = first;
                                        last2 = last;
                                        maxB = maxB3;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    sel = sel;
                    pair = pair2;
                    first = first2;
                    last = last2;
                }
            } else {
                sel = sel;
                pair = pair2;
                first = first2;
                last = last2;
            }
            it = it;
            sel = sel;
            pair2 = pair;
            first2 = first;
            last2 = last;
            maxB = maxB;
        }
        float maxB4 = maxB;
        if (Math.abs(minT) <= Float.MAX_VALUE) {
            if ((Math.abs(maxB2) <= Float.MAX_VALUE) && maxB2 > minT) {
                if (maxB4 <= maxR) {
                    return null;
                }
                return new Rect(minT, maxR, maxB2, maxB4);
            }
        }
        return null;
    }

    public final Pair<TextPosition, TextPosition> orderedEndpoints(TextSelection sel) {
        Intrinsics.checkNotNullParameter(sel, "sel");
        TextPosition a = sel.getStart();
        TextPosition b = sel.getEnd();
        if (Intrinsics.areEqual(a.getShard(), b.getShard())) {
            return a.getCharOffset() <= b.getCharOffset() ? TuplesKt.to(a, b) : TuplesKt.to(b, a);
        }
        Integer numCompareShards$app_githubDebug = compareShards$app_githubDebug(a.getShard(), b.getShard());
        if (numCompareShards$app_githubDebug == null) {
            return null;
        }
        int c = numCompareShards$app_githubDebug.intValue();
        return c <= 0 ? TuplesKt.to(a, b) : TuplesKt.to(b, a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String selectedPlainText$default(SelectionController selectionController, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            map = MapsKt.emptyMap();
        }
        return selectionController.selectedPlainText(map);
    }

    public final String selectedPlainText(Map<TextShardId, String> documentRegistry) {
        Intrinsics.checkNotNullParameter(documentRegistry, "documentRegistry");
        TextSelection sel = this.selection.getValue();
        if (sel == null) {
            return "";
        }
        Pair<TextPosition, TextPosition> pairOrderedEndpoints = orderedEndpoints(sel);
        if (pairOrderedEndpoints == null) {
            SelectionController $this$selectedPlainText_u24lambda_u2417 = this;
            String walked = $this$selectedPlainText_u24lambda_u2417.crossShardSelectedText(sel.getStart(), sel.getEnd(), documentRegistry);
            String strCollapsedFallback = walked;
            if (strCollapsedFallback.length() == 0) {
                strCollapsedFallback = $this$selectedPlainText_u24lambda_u2417.collapsedFallback(sel);
            }
            return strCollapsedFallback;
        }
        TextPosition first = pairOrderedEndpoints.component1();
        TextPosition last = pairOrderedEndpoints.component2();
        if (Intrinsics.areEqual(first.getShard(), last.getShard())) {
            String txt = textOf(first.getShard(), documentRegistry);
            if (txt == null) {
                return "";
            }
            int a = RangesKt.coerceIn(first.getCharOffset(), 0, txt.length());
            int b = RangesKt.coerceIn(last.getCharOffset(), 0, txt.length());
            String strSubstring = txt.substring(Math.min(a, b), Math.max(a, b));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return crossShardSelectedText(first, last, documentRegistry);
    }

    private final String crossShardSelectedText(TextPosition first, TextPosition last, Map<TextShardId, String> documentRegistry) {
        String it;
        StringBuilder sb = new StringBuilder();
        boolean started = false;
        for (TextShardId id : knownShardsInOrder(documentRegistry)) {
            String txt = textOf(id, documentRegistry);
            if (txt != null) {
                if (Intrinsics.areEqual(id, first.getShard())) {
                    String strSubstring = txt.substring(RangesKt.coerceIn(first.getCharOffset(), 0, txt.length()), txt.length());
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    sb.append(strSubstring);
                    started = true;
                } else {
                    if (Intrinsics.areEqual(id, last.getShard())) {
                        if (started) {
                            sb.append('\n');
                        }
                        String strSubstring2 = txt.substring(0, RangesKt.coerceIn(last.getCharOffset(), 0, txt.length()));
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        sb.append(strSubstring2);
                        break;
                    }
                    if (started) {
                        sb.append('\n').append(txt);
                    }
                }
            }
        }
        String walk = sb.toString();
        Intrinsics.checkNotNullExpressionValue(walk, "toString(...)");
        if (Intrinsics.areEqual(first.getShard().getMessageId(), last.getShard().getMessageId()) && (it = spliceNonShardSpan(first, last, walk, documentRegistry)) != null) {
            return it;
        }
        return walk;
    }

    private final String spliceNonShardSpan(TextPosition first, TextPosition last, String walk, Map<TextShardId, String> documentRegistry) {
        String firstText;
        String lastText;
        int startIdx;
        int tailIdx;
        int endIdx;
        String md = this.messageMarkdownCache.get(first.getShard().getMessageId());
        if (md != null) {
            if (!(md.length() > 0)) {
                md = null;
            }
            if (md == null || (firstText = textOf(first.getShard(), documentRegistry)) == null || (lastText = textOf(last.getShard(), documentRegistry)) == null) {
                return null;
            }
            String headSel = firstText.substring(RangesKt.coerceIn(first.getCharOffset(), 0, firstText.length()));
            Intrinsics.checkNotNullExpressionValue(headSel, "substring(...)");
            String tailSel = lastText.substring(0, RangesKt.coerceIn(last.getCharOffset(), 0, lastText.length()));
            Intrinsics.checkNotNullExpressionValue(tailSel, "substring(...)");
            String headAnchor = anchorFor(headSel, true);
            String tailAnchor = anchorFor(tailSel, false);
            if (!(headAnchor.length() == 0)) {
                if ((tailAnchor.length() == 0) || (startIdx = StringsKt.indexOf$default((CharSequence) md, headAnchor, 0, false, 6, (Object) null)) < 0 || (tailIdx = StringsKt.indexOf$default((CharSequence) md, tailAnchor, startIdx + headAnchor.length(), false, 4, (Object) null)) < 0 || (endIdx = tailAnchor.length() + tailIdx) <= startIdx) {
                    return null;
                }
                String slice = md.substring(startIdx, endIdx);
                Intrinsics.checkNotNullExpressionValue(slice, "substring(...)");
                if (sliceCrossesNonShardBlock(slice)) {
                    return slice;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    private final boolean sliceCrossesNonShardBlock(String slice) {
        if (StringsKt.contains$default((CharSequence) slice, (CharSequence) "```", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) slice, (CharSequence) "~~~", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) slice, (CharSequence) "$$", false, 2, (Object) null)) {
            return true;
        }
        Regex tableDelimiter = new Regex("(?m)^\\s*\\|?\\s*:?-{3,}.*\\|");
        return tableDelimiter.containsMatchIn(slice);
    }

    private final String anchorFor(String selected, boolean fromStart) {
        String trimmed = StringsKt.trim((CharSequence) selected).toString();
        if (trimmed.length() == 0) {
            return "";
        }
        if (trimmed.length() <= 24) {
            return trimmed;
        }
        if (fromStart) {
            String strSubstring = trimmed.substring(0, 24);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        String strSubstring2 = trimmed.substring(trimmed.length() - 24);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring2;
    }

    private final String collapsedFallback(TextSelection sel) {
        String txt = textOf$default(this, sel.getStart().getShard(), null, 2, null);
        if (txt == null) {
            return "";
        }
        int a = RangesKt.coerceIn(sel.getStart().getCharOffset(), 0, txt.length());
        int b = RangesKt.coerceIn(sel.getEnd().getCharOffset(), 0, txt.length());
        String strSubstring = txt.substring(Math.min(a, b), Math.max(a, b));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    private final List<TextShardId> knownShardsInOrder(Map<TextShardId, String> registry) {
        final Function1<? super TextShardId, DocOrder> function1 = this.documentOrder;
        Set<TextShardId> setKeySet = this.liveTexts.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        Set<TextShardId> setKeySet2 = this.retired.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
        return CollectionsKt.sortedWith(SetsKt.plus(SetsKt.plus((Set) setKeySet, (Iterable) setKeySet2), (Iterable) registry.keySet()), ComparisonsKt.compareBy(new Function1() { // from class: com.openminis.app.ui.chat.SelectionController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SelectionController.knownShardsInOrder$lambda$20(function1, (TextShardId) obj);
            }
        }, new Function1() { // from class: com.openminis.app.ui.chat.SelectionController$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SelectionController.knownShardsInOrder$lambda$21(this.f$0, (TextShardId) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable knownShardsInOrder$lambda$20(Function1 $order, TextShardId it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return $order != null ? (DocOrder) $order.invoke(it) : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable knownShardsInOrder$lambda$21(SelectionController this$0, TextShardId it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return this$0.yOf(it);
    }
}
