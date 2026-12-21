package com.openminis.app.ui.chat.search;

import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import com.google.android.gms.actions.SearchIntents;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.ui.chat.FlatChatItem;
import com.openminis.app.ui.navigation.Routes;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: compiled from: ChatSearchController.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 w2\u00020\u0001:\u0002vwB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010M\u001a\u0004\u0018\u00010N2\u0006\u0010O\u001a\u00020\u0012J\u0012\u0010\\\u001a\u00020]2\n\b\u0002\u0010^\u001a\u0004\u0018\u00010\u0012J\u0006\u0010_\u001a\u00020]J\u000e\u0010`\u001a\u00020]2\u0006\u0010a\u001a\u00020\u0012J\u0006\u0010b\u001a\u00020]J\u0006\u0010c\u001a\u00020]J\u0010\u0010d\u001a\u00020]2\u0006\u0010e\u001a\u00020\u000bH\u0002J\u0014\u0010f\u001a\u00020]2\f\u0010g\u001a\b\u0012\u0004\u0012\u00020N0@J\u0016\u0010h\u001a\u00020\u00192\f\u0010P\u001a\b\u0012\u0004\u0012\u00020N0@H\u0002J\b\u0010i\u001a\u00020]H\u0002J\u0018\u0010j\u001a\u00020]2\u0006\u0010k\u001a\u00020l2\u0006\u0010m\u001a\u00020\u000bH\u0002J\u0010\u0010n\u001a\u00020]2\u0006\u0010m\u001a\u00020\u000bH\u0002J \u0010o\u001a\u00020]2\u0006\u0010p\u001a\u00020q2\u0006\u0010r\u001a\u00020\u00122\u0006\u0010m\u001a\u00020\u000bH\u0002J\b\u0010s\u001a\u00020]H\u0002J\u0010\u0010t\u001a\u00020]2\u0006\u0010u\u001a\u00020-H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u00128F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R+\u0010\u001a\u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\u00198F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR+\u0010!\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b#\u0010\u0011\u001a\u0004\b!\u0010\r\"\u0004\b\"\u0010\u000fR/\u0010$\u001a\u0004\u0018\u00010\u00192\b\u0010\n\u001a\u0004\u0018\u00010\u00198F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b)\u0010\u0011\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R+\u0010*\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010\u0011\u001a\u0004\b*\u0010\r\"\u0004\b+\u0010\u000fR/\u0010.\u001a\u0004\u0018\u00010-2\b\u0010\n\u001a\u0004\u0018\u00010-8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b3\u0010\u0011\u001a\u0004\b/\u00100\"\u0004\b1\u00102R+\u00104\u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\u00198F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b7\u0010 \u001a\u0004\b5\u0010\u001c\"\u0004\b6\u0010\u001eR+\u00109\u001a\u0002082\u0006\u0010\n\u001a\u0002088F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b>\u0010\u0011\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0014\u0010?\u001a\b\u0012\u0004\u0012\u00020A0@X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010B\u001a\b\u0012\u0004\u0012\u00020A0CX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010D\u001a\b\u0012\u0004\u0012\u00020A0E¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0013\u0010H\u001a\u0004\u0018\u00010A8F¢\u0006\u0006\u001a\u0004\bI\u0010JR\u0011\u0010K\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\bL\u0010\u0015R\u0014\u0010P\u001a\b\u0012\u0004\u0012\u00020N0@X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010Q\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0004\n\u0002\u0010RR\u001a\u0010S\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020U0TX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010V\u001a\u0004\u0018\u00010WX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010X\u001a\u0004\u0018\u00010WX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Y\u001a\u0004\u0018\u00010WX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Z\u001a\u0004\u0018\u00010WX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006x"}, d2 = {"Lcom/openminis/app/ui/chat/search/ChatSearchController;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "source", "Lcom/openminis/app/ui/chat/search/ChatSearchUnits$TextSource;", Routes.BACKGROUND, "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/openminis/app/ui/chat/search/ChatSearchUnits$TextSource;Lkotlinx/coroutines/CoroutineDispatcher;)V", "<set-?>", "", "isActive", "()Z", "setActive", "(Z)V", "isActive$delegate", "Landroidx/compose/runtime/MutableState;", "", SearchIntents.EXTRA_QUERY, "getQuery", "()Ljava/lang/String;", "setQuery", "(Ljava/lang/String;)V", "query$delegate", "", "matchCount", "getMatchCount", "()I", "setMatchCount", "(I)V", "matchCount$delegate", "Landroidx/compose/runtime/MutableIntState;", "isTruncated", "setTruncated", "isTruncated$delegate", "currentIndex", "getCurrentIndex", "()Ljava/lang/Integer;", "setCurrentIndex", "(Ljava/lang/Integer;)V", "currentIndex$delegate", "isSearching", "setSearching", "isSearching$delegate", "Lcom/openminis/app/ui/chat/search/ChatSearchController$Notice;", "notice", "getNotice", "()Lcom/openminis/app/ui/chat/search/ChatSearchController$Notice;", "setNotice", "(Lcom/openminis/app/ui/chat/search/ChatSearchController$Notice;)V", "notice$delegate", "focusRequest", "getFocusRequest", "setFocusRequest", "focusRequest$delegate", "Lcom/openminis/app/ui/chat/search/ChatSearchHighlight;", "highlight", "getHighlight", "()Lcom/openminis/app/ui/chat/search/ChatSearchHighlight;", "setHighlight", "(Lcom/openminis/app/ui/chat/search/ChatSearchHighlight;)V", "highlight$delegate", "matches", "", "Lcom/openminis/app/ui/chat/search/ChatSearchMatch;", "_navigations", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "navigations", "Lkotlinx/coroutines/flow/SharedFlow;", "getNavigations", "()Lkotlinx/coroutines/flow/SharedFlow;", "currentMatch", "getCurrentMatch", "()Lcom/openminis/app/ui/chat/search/ChatSearchMatch;", "counterText", "getCounterText", "rowFor", "Lcom/openminis/app/ui/chat/FlatChatItem;", "key", "rows", "searchedSignature", "Ljava/lang/Integer;", "pieceCache", "", "Lcom/openminis/app/ui/chat/search/ChatSearchUnits$PieceCacheEntry;", "pending", "Lkotlinx/coroutines/Job;", "searchJob", "refreshJob", "noticeJob", "generation", "activate", "", "prefill", "deactivate", "updateQuery", "value", HelperHandoff.KEY_NEXT, "previous", "step", "forward", "onRows", "newRows", "signature", "cancelAll", "schedule", "delayMs", "", "landOnNewest", "runSearch", "apply", "result", "Lcom/openminis/app/ui/chat/search/ChatSearchResult;", "q", "navigateToCurrent", "showNotice", "n", "Notice", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatSearchController {
    public static final int $stable = 0;
    public static final long NOTICE_MS = 1600;
    public static final long STREAMING_THROTTLE_MS = 300;
    private static final String TAG = "ChatSearch";
    public static final long TYPING_DEBOUNCE_MS = 250;
    private final MutableSharedFlow<ChatSearchMatch> _navigations;
    private final CoroutineDispatcher background;

    /* JADX INFO: renamed from: currentIndex$delegate, reason: from kotlin metadata */
    private final MutableState currentIndex;

    /* JADX INFO: renamed from: focusRequest$delegate, reason: from kotlin metadata */
    private final MutableIntState focusRequest;
    private int generation;

    /* JADX INFO: renamed from: highlight$delegate, reason: from kotlin metadata */
    private final MutableState highlight;

    /* JADX INFO: renamed from: isActive$delegate, reason: from kotlin metadata */
    private final MutableState isActive;

    /* JADX INFO: renamed from: isSearching$delegate, reason: from kotlin metadata */
    private final MutableState isSearching;

    /* JADX INFO: renamed from: isTruncated$delegate, reason: from kotlin metadata */
    private final MutableState isTruncated;

    /* JADX INFO: renamed from: matchCount$delegate, reason: from kotlin metadata */
    private final MutableIntState matchCount;
    private List<ChatSearchMatch> matches;
    private final SharedFlow<ChatSearchMatch> navigations;

    /* JADX INFO: renamed from: notice$delegate, reason: from kotlin metadata */
    private final MutableState notice;
    private Job noticeJob;
    private Job pending;
    private Map<String, ChatSearchUnits.PieceCacheEntry> pieceCache;

    /* JADX INFO: renamed from: query$delegate, reason: from kotlin metadata */
    private final MutableState query;
    private Job refreshJob;
    private List<? extends FlatChatItem> rows;
    private final CoroutineScope scope;
    private Job searchJob;
    private Integer searchedSignature;
    private final ChatSearchUnits.TextSource source;

    public ChatSearchController(CoroutineScope scope, ChatSearchUnits.TextSource source, CoroutineDispatcher background) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(background, "background");
        this.scope = scope;
        this.source = source;
        this.background = background;
        this.isActive = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.query = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
        this.matchCount = SnapshotIntStateKt.mutableIntStateOf(0);
        this.isTruncated = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.currentIndex = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.isSearching = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.notice = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.focusRequest = SnapshotIntStateKt.mutableIntStateOf(0);
        this.highlight = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(ChatSearchHighlight.INSTANCE.getNONE(), null, 2, null);
        this.matches = CollectionsKt.emptyList();
        this._navigations = SharedFlowKt.MutableSharedFlow$default(0, 4, null, 5, null);
        this.navigations = this._navigations;
        this.rows = CollectionsKt.emptyList();
        this.pieceCache = MapsKt.emptyMap();
    }

    public /* synthetic */ ChatSearchController(CoroutineScope coroutineScope, ChatSearchUnits.TextSource textSource, CoroutineDispatcher coroutineDispatcher, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, textSource, (i & 4) != 0 ? Dispatchers.getDefault() : coroutineDispatcher);
    }

    /* JADX INFO: compiled from: ChatSearchController.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/ui/chat/search/ChatSearchController$Notice;", "", "<init>", "(Ljava/lang/String;I)V", "WRAPPED_TO_FIRST", "WRAPPED_TO_LAST", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Notice {
        WRAPPED_TO_FIRST,
        WRAPPED_TO_LAST;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Notice> getEntries() {
            return $ENTRIES;
        }
    }

    private final void setActive(boolean z) {
        MutableState $this$setValue$iv = this.isActive;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final boolean isActive() {
        State $this$getValue$iv = this.isActive;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private final void setQuery(String str) {
        MutableState $this$setValue$iv = this.query;
        $this$setValue$iv.setValue(str);
    }

    public final String getQuery() {
        State $this$getValue$iv = this.query;
        return (String) $this$getValue$iv.getValue();
    }

    private final void setMatchCount(int i) {
        MutableIntState $this$setValue$iv = this.matchCount;
        $this$setValue$iv.setIntValue(i);
    }

    public final int getMatchCount() {
        IntState $this$getValue$iv = this.matchCount;
        return $this$getValue$iv.getIntValue();
    }

    private final void setTruncated(boolean z) {
        MutableState $this$setValue$iv = this.isTruncated;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final boolean isTruncated() {
        State $this$getValue$iv = this.isTruncated;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private final void setCurrentIndex(Integer num) {
        MutableState $this$setValue$iv = this.currentIndex;
        $this$setValue$iv.setValue(num);
    }

    public final Integer getCurrentIndex() {
        State $this$getValue$iv = this.currentIndex;
        return (Integer) $this$getValue$iv.getValue();
    }

    private final void setSearching(boolean z) {
        MutableState $this$setValue$iv = this.isSearching;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final boolean isSearching() {
        State $this$getValue$iv = this.isSearching;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setNotice(Notice notice) {
        MutableState $this$setValue$iv = this.notice;
        $this$setValue$iv.setValue(notice);
    }

    public final Notice getNotice() {
        State $this$getValue$iv = this.notice;
        return (Notice) $this$getValue$iv.getValue();
    }

    private final void setFocusRequest(int i) {
        MutableIntState $this$setValue$iv = this.focusRequest;
        $this$setValue$iv.setIntValue(i);
    }

    public final int getFocusRequest() {
        IntState $this$getValue$iv = this.focusRequest;
        return $this$getValue$iv.getIntValue();
    }

    private final void setHighlight(ChatSearchHighlight chatSearchHighlight) {
        MutableState $this$setValue$iv = this.highlight;
        $this$setValue$iv.setValue(chatSearchHighlight);
    }

    public final ChatSearchHighlight getHighlight() {
        State $this$getValue$iv = this.highlight;
        return (ChatSearchHighlight) $this$getValue$iv.getValue();
    }

    public final SharedFlow<ChatSearchMatch> getNavigations() {
        return this.navigations;
    }

    public final ChatSearchMatch getCurrentMatch() {
        Integer currentIndex = getCurrentIndex();
        if (currentIndex == null) {
            return null;
        }
        int it = currentIndex.intValue();
        return (ChatSearchMatch) CollectionsKt.getOrNull(this.matches, it);
    }

    public final String getCounterText() {
        return ChatSearchNavigation.INSTANCE.counterText(getCurrentIndex(), getMatchCount(), isTruncated());
    }

    public final FlatChatItem rowFor(String key) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(key, "key");
        Iterable $this$firstOrNull$iv = this.rows;
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            FlatChatItem it2 = (FlatChatItem) element$iv;
            if (Intrinsics.areEqual(it2.getKey(), key)) {
                return (FlatChatItem) element$iv;
            }
        }
        element$iv = null;
        return (FlatChatItem) element$iv;
    }

    public static /* synthetic */ void activate$default(ChatSearchController chatSearchController, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        chatSearchController.activate(str);
    }

    public final void activate(String prefill) {
        String it = prefill != null ? ChatSearchMatcher.INSTANCE.normalizedQuery(prefill) : null;
        if (it == null) {
            it = "";
        }
        if (!isActive()) {
            setActive(true);
            AppLogger.INSTANCE.info(TAG, "[ChatSearch] open prefill=" + it.length() + " chars");
        }
        setFocusRequest(getFocusRequest() + 1);
        if ((it.length() > 0) && !Intrinsics.areEqual(it, getQuery())) {
            setQuery(it);
            schedule(0L, true);
        }
    }

    public final void deactivate() {
        if (isActive()) {
            AppLogger.INSTANCE.info(TAG, "[ChatSearch] close query=" + getQuery().length() + " chars results=" + this.matches.size());
            setActive(false);
            cancelAll();
            setQuery("");
            apply(ChatSearchResult.INSTANCE.getEMPTY(), "", false);
            setNotice(null);
        }
    }

    public final void updateQuery(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(value, getQuery())) {
            return;
        }
        setQuery(value);
        if (isActive()) {
            schedule(250L, true);
        }
    }

    public final void next() {
        step(true);
    }

    public final void previous() {
        step(false);
    }

    private final void step(boolean forward) {
        ChatSearchNavigation.Step moved = ChatSearchNavigation.INSTANCE.step(getCurrentIndex(), this.matches.size(), forward);
        if (moved == null) {
            return;
        }
        setCurrentIndex(Integer.valueOf(moved.getIndex()));
        setHighlight(ChatSearchHighlight.copy$default(getHighlight(), null, null, getCurrentMatch(), 3, null));
        if (moved.getWrapped()) {
            showNotice(forward ? Notice.WRAPPED_TO_FIRST : Notice.WRAPPED_TO_LAST);
        }
        navigateToCurrent();
    }

    public final void onRows(List<? extends FlatChatItem> newRows) {
        Intrinsics.checkNotNullParameter(newRows, "newRows");
        this.rows = newRows;
        if (isActive()) {
            if (ChatSearchMatcher.INSTANCE.normalizedQuery(getQuery()).length() == 0) {
                return;
            }
            Job job = this.refreshJob;
            if (job != null && job.isActive()) {
                return;
            }
            this.refreshJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.search.ChatSearchController$onRows$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatSearchController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.search.ChatSearchController$onRows$1", f = "ChatSearchController.kt", i = {}, l = {186, 193}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatSearchController.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0033  */
        /* JADX WARN: Code duplicated, block: B:16:0x003c  */
        /* JADX WARN: Code duplicated, block: B:18:0x003f  */
        /* JADX WARN: Code duplicated, block: B:20:0x004b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:23:0x0055  */
        /* JADX WARN: Code duplicated, block: B:25:0x005e  */
        /* JADX WARN: Code duplicated, block: B:28:0x0065  */
        /* JADX WARN: Code duplicated, block: B:30:0x0068  */
        /* JADX WARN: Code duplicated, block: B:36:0x0086  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Job it;
            Job job;
            Integer num;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (DelayKt.delay(300L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    it = ChatSearchController.this.searchJob;
                    if (it != null) {
                        if (!it.isActive()) {
                            it = null;
                        }
                        if (it != null) {
                            this.label = 2;
                            if (it.join(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                    if (ChatSearchController.this.isActive()) {
                        job = ChatSearchController.this.pending;
                        if (!(job == null && job.isActive()) && !ChatSearchController.this.isSearching()) {
                            int iSignature = ChatSearchController.this.signature(ChatSearchController.this.rows);
                            num = ChatSearchController.this.searchedSignature;
                            if (num != null && iSignature == num.intValue()) {
                                return Unit.INSTANCE;
                            }
                            ChatSearchController.this.runSearch(false);
                            return Unit.INSTANCE;
                        }
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    it = ChatSearchController.this.searchJob;
                    if (it != null) {
                        if (!it.isActive()) {
                            it = null;
                        }
                        if (it != null) {
                            this.label = 2;
                            if (it.join(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                    if (ChatSearchController.this.isActive()) {
                        job = ChatSearchController.this.pending;
                        if (!(job == null && job.isActive())) {
                            int iSignature2 = ChatSearchController.this.signature(ChatSearchController.this.rows);
                            num = ChatSearchController.this.searchedSignature;
                            if (num != null) {
                                return Unit.INSTANCE;
                            }
                            ChatSearchController.this.runSearch(false);
                            return Unit.INSTANCE;
                        }
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    if (ChatSearchController.this.isActive()) {
                        job = ChatSearchController.this.pending;
                        if (!(job == null && job.isActive())) {
                            int iSignature3 = ChatSearchController.this.signature(ChatSearchController.this.rows);
                            num = ChatSearchController.this.searchedSignature;
                            if (num != null) {
                                return Unit.INSTANCE;
                            }
                            ChatSearchController.this.runSearch(false);
                            return Unit.INSTANCE;
                        }
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int signature(List<? extends FlatChatItem> rows) {
        int length;
        int h = rows.size();
        for (FlatChatItem r : rows) {
            int h2 = ((h * 31) + r.getKey().hashCode()) * 31;
            if (r instanceof FlatChatItem.AssistantMarkdownBlock) {
                length = ((FlatChatItem.AssistantMarkdownBlock) r).getRawText().length();
            } else if (r instanceof FlatChatItem.AssistantText) {
                length = ((FlatChatItem.AssistantText) r).getBlock().getContent().length();
            } else if (r instanceof FlatChatItem.AssistantLegacyContent) {
                length = ((FlatChatItem.AssistantLegacyContent) r).getContent().length();
            } else if (r instanceof FlatChatItem.UserBubble) {
                length = ((FlatChatItem.UserBubble) r).getMessage().getContent().length() + ((FlatChatItem.UserBubble) r).getMessage().getAttachmentNames().size();
            } else if (r instanceof FlatChatItem.AssistantToolUse) {
                length = ((FlatChatItem.AssistantToolUse) r).getBlock().getToolTitle().length() + ((FlatChatItem.AssistantToolUse) r).getBlock().getContent().length();
            } else if (r instanceof FlatChatItem.AssistantInfo) {
                length = ((FlatChatItem.AssistantInfo) r).getBlock().getContent().length();
            } else {
                length = r instanceof FlatChatItem.AssistantError ? ((FlatChatItem.AssistantError) r).getError().length() : 0;
            }
            h = h2 + length;
        }
        return h;
    }

    private final void cancelAll() {
        Job job = this.pending;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.pending = null;
        Job job2 = this.searchJob;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.searchJob = null;
        Job job3 = this.refreshJob;
        if (job3 != null) {
            Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
        }
        this.refreshJob = null;
        this.generation++;
        setSearching(false);
    }

    private final void schedule(long delayMs, boolean landOnNewest) {
        Job job = this.pending;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        if (landOnNewest) {
            Job job2 = this.searchJob;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            this.generation++;
            setSearching(ChatSearchMatcher.INSTANCE.normalizedQuery(getQuery()).length() > 0);
        }
        this.pending = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C18681(delayMs, this, landOnNewest, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.search.ChatSearchController$schedule$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatSearchController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.search.ChatSearchController$schedule$1", f = "ChatSearchController.kt", i = {}, l = {249}, m = "invokeSuspend", n = {}, s = {})
    static final class C18681 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $delayMs;
        final /* synthetic */ boolean $landOnNewest;
        int label;
        final /* synthetic */ ChatSearchController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C18681(long j, ChatSearchController chatSearchController, boolean z, Continuation<? super C18681> continuation) {
            super(2, continuation);
            this.$delayMs = j;
            this.this$0 = chatSearchController;
            this.$landOnNewest = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C18681(this.$delayMs, this.this$0, this.$landOnNewest, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C18681) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (this.$delayMs > 0) {
                        this.label = 1;
                        if (DelayKt.delay(this.$delayMs, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this.this$0.runSearch(this.$landOnNewest);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void runSearch(boolean landOnNewest) {
        this.pending = null;
        String q = ChatSearchMatcher.INSTANCE.normalizedQuery(getQuery());
        if (isActive()) {
            if (!(q.length() == 0)) {
                Job job = this.searchJob;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                this.generation++;
                int gen = this.generation;
                List<? extends FlatChatItem> list = this.rows;
                int sig = signature(list);
                Map<String, ChatSearchUnits.PieceCacheEntry> map = this.pieceCache;
                long started = System.nanoTime();
                this.searchJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C18671(gen, sig, started, landOnNewest, q, list, map, null), 3, null);
                return;
            }
        }
        Job job2 = this.searchJob;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        setSearching(false);
        apply(ChatSearchResult.INSTANCE.getEMPTY(), q, landOnNewest);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.search.ChatSearchController$runSearch$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatSearchController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.search.ChatSearchController$runSearch$1", f = "ChatSearchController.kt", i = {}, l = {270}, m = "invokeSuspend", n = {}, s = {})
    static final class C18671 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Map<String, ChatSearchUnits.PieceCacheEntry> $cache;
        final /* synthetic */ int $gen;
        final /* synthetic */ boolean $landOnNewest;
        final /* synthetic */ String $q;
        final /* synthetic */ int $sig;
        final /* synthetic */ List<FlatChatItem> $snapshot;
        final /* synthetic */ long $started;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C18671(int i, int i2, long j, boolean z, String str, List<? extends FlatChatItem> list, Map<String, ChatSearchUnits.PieceCacheEntry> map, Continuation<? super C18671> continuation) {
            super(2, continuation);
            this.$gen = i;
            this.$sig = i2;
            this.$started = j;
            this.$landOnNewest = z;
            this.$q = str;
            this.$snapshot = list;
            this.$cache = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatSearchController.this.new C18671(this.$gen, this.$sig, this.$started, this.$landOnNewest, this.$q, this.$snapshot, this.$cache, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C18671) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objWithContext = BuildersKt.withContext(ChatSearchController.this.background, new ChatSearchController$runSearch$1$outcome$1(this.$snapshot, ChatSearchController.this, this.$cache, this.$q, null), this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objWithContext;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Triple outcome = (Triple) $result;
            if (outcome != null) {
                if (this.$gen == ChatSearchController.this.generation && ChatSearchController.this.isActive()) {
                    ChatSearchController.this.pieceCache = (Map) outcome.getSecond();
                    ChatSearchController.this.searchedSignature = Boxing.boxInt(this.$sig);
                    ChatSearchController.this.searchJob = null;
                    AppLogger.INSTANCE.info(ChatSearchController.TAG, "[ChatSearch] searched units=" + outcome.getFirst() + " matches=" + ((ChatSearchResult) outcome.getThird()).getMatches().size() + (((ChatSearchResult) outcome.getThird()).getTruncated() ? "+" : "") + " ms=" + ((System.nanoTime() - this.$started) / ((long) DurationKt.NANOS_IN_MILLIS)) + " landOnNewest=" + this.$landOnNewest);
                    ChatSearchController.this.apply((ChatSearchResult) outcome.getThird(), this.$q, this.$landOnNewest);
                    return Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void apply(ChatSearchResult result, String q, boolean landOnNewest) {
        ChatSearchMatch old = getCurrentMatch();
        Integer oldIndex = getCurrentIndex();
        this.matches = result.getMatches();
        setMatchCount(result.getMatches().size());
        setTruncated(result.getTruncated());
        setSearching(false);
        setCurrentIndex(landOnNewest ? ChatSearchNavigation.INSTANCE.initialIndex(this.matches.size()) : ChatSearchNavigation.INSTANCE.relocate(old, oldIndex, this.matches));
        setHighlight(result.getMatches().isEmpty() ? ChatSearchHighlight.INSTANCE.getNONE() : new ChatSearchHighlight(q, result.getCountByUnit(), getCurrentMatch()));
        if (landOnNewest) {
            navigateToCurrent();
        }
    }

    private final void navigateToCurrent() {
        ChatSearchMatch it = getCurrentMatch();
        if (it != null) {
            this._navigations.tryEmit(it);
        }
    }

    private final void showNotice(Notice n) {
        setNotice(n);
        Job job = this.noticeJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.noticeJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C18691(null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.search.ChatSearchController$showNotice$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatSearchController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.search.ChatSearchController$showNotice$1", f = "ChatSearchController.kt", i = {}, l = {314}, m = "invokeSuspend", n = {}, s = {})
    static final class C18691 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C18691(Continuation<? super C18691> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatSearchController.this.new C18691(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C18691) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (DelayKt.delay(1600L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ChatSearchController.this.setNotice(null);
            return Unit.INSTANCE;
        }
    }
}
