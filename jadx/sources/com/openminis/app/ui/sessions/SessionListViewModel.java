package com.openminis.app.ui.sessions;

import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import androidx.autofill.HintConstants;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.google.common.net.HttpHeaders;
import com.mibot.core.uistate.PageDialog;
import com.openminis.app.R;
import com.openminis.app.crash.CrashFrequencyDetector;
import com.openminis.app.data.db.ChatDao;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.db.FolderEntity;
import com.openminis.app.data.db.MessageEntity;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.data.repository.SessionSearch;
import com.openminis.app.data.session.SessionDeleter;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.ui.chat.ChatViewModelStore;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.navigation.Routes;
import com.openminis.app.usage.StoredUsageJson;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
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
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlin.time.DurationKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: SessionListViewModel.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u0089\u00012\u00020\u0001:\u0006\u0089\u0001\u008a\u0001\u008b\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0014J\u000e\u0010+\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0014J\u0016\u0010,\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00142\u0006\u0010-\u001a\u00020$J\u0016\u00107\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00142\u0006\u0010-\u001a\u00020$J\u0016\u00108\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00142\u0006\u00109\u001a\u00020$J\u0010\u0010:\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0014H\u0002J\u000e\u0010P\u001a\u00020)2\u0006\u0010Q\u001a\u00020\u0014J\u000e\u0010R\u001a\u00020)2\u0006\u0010Q\u001a\u00020\u0014J\u0006\u0010S\u001a\u00020)J\u0006\u0010T\u001a\u00020)J\u0006\u0010U\u001a\u00020)J\u000e\u0010V\u001a\u00020)2\u0006\u0010Q\u001a\u00020\u0014J\u0012\u0010W\u001a\u00020\u000f2\b\u0010X\u001a\u0004\u0018\u00010\rH\u0002J\u000e\u0010Y\u001a\u00020)2\u0006\u0010Z\u001a\u00020\u0014J\u0006\u0010[\u001a\u00020)J\u0006\u0010\\\u001a\u00020)J\u0006\u0010]\u001a\u00020)J\u0006\u0010^\u001a\u00020)J\u001c\u0010_\u001a\u00020A2\f\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00140\fH\u0082@¢\u0006\u0002\u0010aJ\u000e\u0010b\u001a\u00020)2\u0006\u0010c\u001a\u00020dJ\u000e\u0010e\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0014J\u000e\u0010f\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0014J\u000e\u0010g\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0014J \u0010h\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00142\u0006\u0010i\u001a\u00020\u00142\b\u0010j\u001a\u0004\u0018\u00010\u0014J\u000e\u0010k\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0014J\u000e\u0010q\u001a\u00020)2\u0006\u0010Q\u001a\u00020\u0014J \u0010r\u001a\u00020)2\u0006\u0010Q\u001a\u00020\u00142\u0006\u0010s\u001a\u00020\u00142\b\u0010t\u001a\u0004\u0018\u00010\u0014J\u000e\u0010u\u001a\u00020)2\u0006\u0010Q\u001a\u00020\u0014J\u001e\u0010v\u001a\u00020\u000f2\u0006\u0010Q\u001a\u00020\u00142\u0006\u0010w\u001a\u00020\u0014H\u0082@¢\u0006\u0002\u0010xJ\u000f\u0010\u0082\u0001\u001a\u00020)2\u0006\u0010Q\u001a\u00020\u0014J\u000f\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140\fH\u0002J\"\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u00142\u000b\b\u0002\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0014J\u0018\u0010\u0086\u0001\u001a\u00020)2\r\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002J\u0007\u0010\u0088\u0001\u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0012R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u001d\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R#\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u001c0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u001d\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140!0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016R#\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020$0\u001c0\u000b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0016R\u001d\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140!0\u000b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0016R\u001d\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u0011¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0012R\u001d\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002010\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u0016R\u0019\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u000b¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u0016R#\u00105\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020$0\u001c0\u000b¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u0016R\u0019\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010<0\u000b¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\u0016R\u0017\u0010>\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b?\u0010\u0016R\u0019\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010A0\u000b¢\u0006\b\n\u0000\u001a\u0004\bB\u0010\u0016R\u0017\u0010C\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000b¢\u0006\b\n\u0000\u001a\u0004\bD\u0010\u0016R\u0017\u0010E\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000b¢\u0006\b\n\u0000\u001a\u0004\bE\u0010\u0016R\u001d\u0010F\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140!0\u000b¢\u0006\b\n\u0000\u001a\u0004\bG\u0010\u0016R\u001d\u0010H\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140!0\u000b¢\u0006\b\n\u0000\u001a\u0004\bI\u0010\u0016R\u0017\u0010J\u001a\b\u0012\u0004\u0012\u00020)0K¢\u0006\b\n\u0000\u001a\u0004\bL\u0010MR\u0014\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00140!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010l\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020m0\u001c0\u0011¢\u0006\b\n\u0000\u001a\u0004\bn\u0010\u0012R#\u0010o\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020$0\u001c0\u0011¢\u0006\b\n\u0000\u001a\u0004\bp\u0010\u0012R\u001b\u0010y\u001a\u00020z8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b}\u0010~\u001a\u0004\b{\u0010|R \u0010\u007f\u001a\u0014\u0012\u0004\u0012\u00020\u00140\u0080\u0001j\t\u0012\u0004\u0012\u00020\u0014`\u0081\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u008c\u0001"}, d2 = {"Lcom/openminis/app/ui/sessions/SessionListViewModel;", "Landroidx/lifecycle/ViewModel;", "chatRepository", "Lcom/openminis/app/data/repository/ChatRepository;", "providerRepository", "Lcom/openminis/app/data/repository/ProviderRepository;", "context", "Landroid/content/Context;", "<init>", "(Lcom/openminis/app/data/repository/ChatRepository;Lcom/openminis/app/data/repository/ProviderRepository;Landroid/content/Context;)V", "_allSessions", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/openminis/app/data/db/ChatSessionEntity;", "_isInitialLoadComplete", "", "isInitialLoadComplete", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "searchQuery", "", "getSearchQuery", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "isSearchActive", "searchResults", "getSearchResults", "isSearching", "searchSnippets", "", "getSearchSnippets", "searchResultsReady", "getSearchResultsReady", "searchMatchedFolderIds", "", "getSearchMatchedFolderIds", "searchFolderPages", "", "getSearchFolderPages", "searchCollapsedFolderIds", "getSearchCollapsedFolderIds", "toggleSearchFolderCollapsed", "", "folderId", "reopenSearchFolder", "showMoreInSearchFolder", "pagesShown", "displayedSessions", "getDisplayedSessions", "folders", "Lcom/openminis/app/data/db/FolderEntity;", "getFolders", "expandedFolderId", "getExpandedFolderId", "folderPages", "getFolderPages", "showMoreInFolder", "keepFolderPages", "pages", "expandOnly", "groupPickerRequest", "Lcom/openminis/app/ui/sessions/SessionListViewModel$GroupPickerRequest;", "getGroupPickerRequest", "groupSuggesting", "getGroupSuggesting", "groupSuggestion", "Lcom/openminis/app/ui/sessions/SessionListViewModel$GroupSuggestion;", "getGroupSuggestion", "groupSuggestFailed", "getGroupSuggestFailed", "isSelecting", "selectedIds", "getSelectedIds", "regeneratingIds", "getRegeneratingIds", "newTopSessionEvent", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "getNewTopSessionEvent", "()Lkotlinx/coroutines/flow/MutableSharedFlow;", "knownSessionIds", "newTopBaselineSeeded", "toggleSelect", "id", "enterSelection", "toggleSelectAll", "clearSelection", "deleteSelected", "deleteSession", "isFiled", "session", "requestGroupPicker", "sessionId", "requestGroupPickerForSelection", "dismissGroupPicker", "suggestGroup", "clearGroupSuggestion", "runGroupSuggestion", "sessionIds", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applyGroupChoice", "choice", "Lcom/openminis/app/ui/sessions/GroupChoice;", "toggleFolderCollapsed", "deleteFolderWithSessions", "toggleFolderPin", "renameFolder", HintConstants.AUTOFILL_HINT_NAME, "description", "dissolveFolder", "folderLastActivity", "", "getFolderLastActivity", "folderMemberCounts", "getFolderMemberCounts", "togglePin", "updateTitleAndCategory", ChatSearchUnits.TITLE, "category", "regenerateTitle", "generateTitleFromStore", HttpHeaders.ReferrerPolicyValues.ORIGIN, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "titleRegenerator", "Lcom/openminis/app/ui/sessions/SessionTitleRegenerator;", "getTitleRegenerator", "()Lcom/openminis/app/ui/sessions/SessionTitleRegenerator;", "titleRegenerator$delegate", "Lkotlin/Lazy;", "reservedDuplicateTitles", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "duplicateSession", "allCopySuffixWords", "createNewSession", "groupId", "detectNewTopSession", Routes.SESSION_LIST, "hasProviders", "Companion", "GroupPickerRequest", "GroupSuggestion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SessionListViewModel extends ViewModel {
    private static final String GROUP_SUGGEST_SYSTEM_PROMPT = "You organize chat sessions into folders. Respond with a single valid JSON object only.";
    private static final String TAG = "SessionListVM";
    private final MutableStateFlow<List<ChatSessionEntity>> _allSessions;
    private final MutableStateFlow<Boolean> _isInitialLoadComplete;
    private final ChatRepository chatRepository;
    private final Context context;
    private final StateFlow<List<ChatSessionEntity>> displayedSessions;
    private final MutableStateFlow<String> expandedFolderId;
    private final StateFlow<Map<String, Long>> folderLastActivity;
    private final StateFlow<Map<String, Integer>> folderMemberCounts;
    private final MutableStateFlow<Map<String, Integer>> folderPages;
    private final MutableStateFlow<List<FolderEntity>> folders;
    private final MutableStateFlow<GroupPickerRequest> groupPickerRequest;
    private final MutableStateFlow<Boolean> groupSuggestFailed;
    private final MutableStateFlow<Boolean> groupSuggesting;
    private final MutableStateFlow<GroupSuggestion> groupSuggestion;
    private final StateFlow<Boolean> isInitialLoadComplete;
    private final MutableStateFlow<Boolean> isSearchActive;
    private final MutableStateFlow<Boolean> isSearching;
    private final MutableStateFlow<Boolean> isSelecting;
    private Set<String> knownSessionIds;
    private boolean newTopBaselineSeeded;
    private final MutableSharedFlow<Unit> newTopSessionEvent;
    private final ProviderRepository providerRepository;
    private final MutableStateFlow<Set<String>> regeneratingIds;
    private final HashSet<String> reservedDuplicateTitles;
    private final MutableStateFlow<Set<String>> searchCollapsedFolderIds;
    private final MutableStateFlow<Map<String, Integer>> searchFolderPages;
    private final MutableStateFlow<Set<String>> searchMatchedFolderIds;
    private final MutableStateFlow<String> searchQuery;
    private final MutableStateFlow<List<ChatSessionEntity>> searchResults;
    private final MutableStateFlow<Boolean> searchResultsReady;
    private final MutableStateFlow<Map<String, String>> searchSnippets;
    private final MutableStateFlow<Set<String>> selectedIds;

    /* JADX INFO: renamed from: titleRegenerator$delegate, reason: from kotlin metadata */
    private final Lazy titleRegenerator;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.ui.sessions.SessionListViewModel$runGroupSuggestion$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SessionListViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListViewModel", f = "SessionListViewModel.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6}, l = {644, 660, 665, 666, 674, 713, 730}, m = "runGroupSuggestion", n = {"this", "sessionIds", "sorted", "titleEligible", "subEntry", "this", "sessionIds", "sorted", "candidates", "this", "sessionIds", "sorted", "candidates", "folders", "seenNames", "folderLines", "f", "this", "sessionIds", "sorted", "candidates", "folders", "seenNames", "folderLines", "f", "destination$iv$iv", "this", "sessionIds", "candidates", "folders", "folderLines", "destination$iv$iv", "this", "folders", PageDialog.PROMPT, "lastError", "entry", "instance", "this", "folders", PageDialog.PROMPT, "lastError", "entry"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "L$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$5"})
    static final class C19341 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$10;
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

        C19341(Continuation<? super C19341> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SessionListViewModel.this.runGroupSuggestion(null, this);
        }
    }

    public SessionListViewModel(ChatRepository chatRepository, ProviderRepository providerRepository, Context context) {
        Intrinsics.checkNotNullParameter(chatRepository, "chatRepository");
        Intrinsics.checkNotNullParameter(providerRepository, "providerRepository");
        Intrinsics.checkNotNullParameter(context, "context");
        this.chatRepository = chatRepository;
        this.providerRepository = providerRepository;
        this.context = context;
        this._allSessions = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._isInitialLoadComplete = StateFlowKt.MutableStateFlow(false);
        this.isInitialLoadComplete = FlowKt.asStateFlow(this._isInitialLoadComplete);
        this.searchQuery = StateFlowKt.MutableStateFlow("");
        this.isSearchActive = StateFlowKt.MutableStateFlow(false);
        this.searchResults = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.isSearching = StateFlowKt.MutableStateFlow(false);
        this.searchSnippets = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
        this.searchResultsReady = StateFlowKt.MutableStateFlow(false);
        this.searchMatchedFolderIds = StateFlowKt.MutableStateFlow(SetsKt.emptySet());
        this.searchFolderPages = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
        this.searchCollapsedFolderIds = StateFlowKt.MutableStateFlow(SetsKt.emptySet());
        this.displayedSessions = FlowKt.stateIn(FlowKt.combine(this._allSessions, this.searchResults, this.searchQuery, this.isSearchActive, new SessionListViewModel$displayedSessions$1(null)), ViewModelKt.getViewModelScope(this), SharingStarted.INSTANCE.getEagerly(), CollectionsKt.emptyList());
        this.folders = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.expandedFolderId = StateFlowKt.MutableStateFlow(null);
        this.folderPages = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
        this.context.getSharedPreferences("session_list_ui", 0).edit().remove("collapsedFolderIds").remove("lastExpandedFolderId").apply();
        this.groupPickerRequest = StateFlowKt.MutableStateFlow(null);
        this.groupSuggesting = StateFlowKt.MutableStateFlow(false);
        this.groupSuggestion = StateFlowKt.MutableStateFlow(null);
        this.groupSuggestFailed = StateFlowKt.MutableStateFlow(false);
        this.isSelecting = StateFlowKt.MutableStateFlow(false);
        this.selectedIds = StateFlowKt.MutableStateFlow(SetsKt.emptySet());
        this.regeneratingIds = StateFlowKt.MutableStateFlow(SetsKt.emptySet());
        this.newTopSessionEvent = SharedFlowKt.MutableSharedFlow(0, 1, BufferOverflow.DROP_OLDEST);
        this.knownSessionIds = SetsKt.emptySet();
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass2(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass3(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass4(null), 3, null);
        final Flow $this$map$iv = this._allSessions;
        this.folderLastActivity = FlowKt.stateIn(new Flow<Map<String, ? extends Long>>() { // from class: com.openminis.app.ui.sessions.SessionListViewModel$special$$inlined$map$1

            /* JADX INFO: renamed from: com.openminis.app.ui.sessions.SessionListViewModel$special$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.openminis.app.ui.sessions.SessionListViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListViewModel$special$$inlined$map$1$2", f = "SessionListViewModel.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0018  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object value, Continuation $completion) {
                    AnonymousClass1 anonymousClass1;
                    if ($completion instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) $completion;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1($completion);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1($completion);
                    }
                    Object $result = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (anonymousClass1.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            FlowCollector flowCollector = this.$this_unsafeFlow;
                            List<ChatSessionEntity> sessions = (List) value;
                            Map $this$folderLastActivity_u24lambda_u2424_u24lambda_u2423 = MapsKt.createMapBuilder();
                            for (ChatSessionEntity s : sessions) {
                                String fid = s.getFolderId();
                                if (fid != null) {
                                    long updatedAt = s.getUpdatedAt();
                                    Long l = (Long) $this$folderLastActivity_u24lambda_u2424_u24lambda_u2423.get(fid);
                                    if (updatedAt > (l != null ? l.longValue() : Long.MIN_VALUE)) {
                                        $this$folderLastActivity_u24lambda_u2424_u24lambda_u2423.put(fid, Boxing.boxLong(s.getUpdatedAt()));
                                    }
                                }
                            }
                            Map mapBuild = MapsKt.build($this$folderLastActivity_u24lambda_u2424_u24lambda_u2423);
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(mapBuild, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            break;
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

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Map<String, ? extends Long>> flowCollector, Continuation $completion) {
                Object objCollect = $this$map$iv.collect(new AnonymousClass2(flowCollector), $completion);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, ViewModelKt.getViewModelScope(this), SharingStarted.INSTANCE.getEagerly(), MapsKt.emptyMap());
        this.folderMemberCounts = FlowKt.stateIn(FlowKt.combine(this._allSessions, this.folders, new SessionListViewModel$folderMemberCounts$1(null)), ViewModelKt.getViewModelScope(this), SharingStarted.INSTANCE.getEagerly(), MapsKt.emptyMap());
        this.titleRegenerator = LazyKt.lazy(new Function0() { // from class: com.openminis.app.ui.sessions.SessionListViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SessionListViewModel.titleRegenerator_delegate$lambda$25(this.f$0);
            }
        });
        this.reservedDuplicateTitles = new HashSet<>();
    }

    /* JADX INFO: compiled from: SessionListViewModel.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0000¢\u0006\u0002\b\rJ\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/ui/sessions/SessionListViewModel$Companion;", "", "<init>", "()V", "TAG", "", "GROUP_SUGGEST_SYSTEM_PROMPT", "parseGroupSuggestion", "Lcom/openminis/app/ui/sessions/SessionListViewModel$GroupSuggestion;", "text", "folders", "", "Lcom/openminis/app/data/db/FolderEntity;", "parseGroupSuggestion$app_githubDebug", "factory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "chatRepository", "Lcom/openminis/app/data/repository/ChatRepository;", "providerRepository", "Lcom/openminis/app/data/repository/ProviderRepository;", "appContext", "Landroid/content/Context;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final GroupSuggestion parseGroupSuggestion$app_githubDebug(String text, List<FolderEntity> folders) {
            boolean z;
            Object maxElem$iv;
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(folders, "folders");
            int start = StringsKt.indexOf$default((CharSequence) text, AbstractJsonLexerKt.BEGIN_OBJ, 0, false, 6, (Object) null);
            int end = StringsKt.lastIndexOf$default((CharSequence) text, AbstractJsonLexerKt.END_OBJ, 0, false, 6, (Object) null);
            if (start < 0 || end <= start) {
                return null;
            }
            try {
                String strSubstring = text.substring(start, end + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                JSONObject json = new JSONObject(strSubstring);
                String strOptString = json.optString("decision");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String decision = strOptString.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(decision, "toLowerCase(...)");
                String folderName = json.optString("folder");
                Intrinsics.checkNotNull(folderName);
                if (StringsKt.isBlank(folderName)) {
                    folderName = null;
                }
                if (!Intrinsics.areEqual(decision, "merge") || folderName == null) {
                    z = true;
                } else {
                    List<FolderEntity> $this$filter$iv = folders;
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filter$iv) {
                        if (StringsKt.equals(StringsKt.trim((CharSequence) ((FolderEntity) element$iv$iv).getName()).toString(), StringsKt.trim((CharSequence) folderName).toString(), true)) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    z = true;
                    Iterable $this$maxByOrNull$iv = (List) destination$iv$iv;
                    Iterator iterator$iv = $this$maxByOrNull$iv.iterator();
                    if (iterator$iv.hasNext()) {
                        maxElem$iv = iterator$iv.next();
                        if (iterator$iv.hasNext()) {
                            long maxValue$iv = ((FolderEntity) maxElem$iv).getUpdatedAt();
                            do {
                                Object e$iv = iterator$iv.next();
                                long v$iv = ((FolderEntity) e$iv).getUpdatedAt();
                                if (maxValue$iv < v$iv) {
                                    maxElem$iv = e$iv;
                                    maxValue$iv = v$iv;
                                }
                            } while (iterator$iv.hasNext());
                        }
                    } else {
                        maxElem$iv = null;
                    }
                    FolderEntity match = (FolderEntity) maxElem$iv;
                    if (match != null) {
                        return new GroupSuggestion.Merge(match.getId(), match.getName());
                    }
                }
                String it = json.optString(HintConstants.AUTOFILL_HINT_NAME);
                Intrinsics.checkNotNull(it);
                if (StringsKt.isBlank(it)) {
                    it = null;
                }
                if (it == null) {
                    it = folderName;
                }
                String newName = it != null ? StringsKt.trim((CharSequence) it).toString() : null;
                String str = newName;
                if ((str == null || str.length() == 0) ? z : false) {
                    return null;
                }
                String strOptString2 = json.optString("description");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                String it2 = StringsKt.trim((CharSequence) strOptString2).toString();
                if (it2.length() <= 0) {
                    z = false;
                }
                String str2 = z ? it2 : null;
                String desc = str2 != null ? StringsKt.take(str2, 100) : null;
                return new GroupSuggestion.Create(newName, desc);
            } catch (Exception e) {
                return null;
            }
        }

        public final ViewModelProvider.Factory factory(final ChatRepository chatRepository, final ProviderRepository providerRepository, final Context appContext) {
            Intrinsics.checkNotNullParameter(chatRepository, "chatRepository");
            Intrinsics.checkNotNullParameter(providerRepository, "providerRepository");
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            return new ViewModelProvider.Factory() { // from class: com.openminis.app.ui.sessions.SessionListViewModel$Companion$factory$1
                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public <T extends ViewModel> T create(Class<T> modelClass) {
                    Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                    return new SessionListViewModel(chatRepository, providerRepository, appContext);
                }
            };
        }
    }

    public final StateFlow<Boolean> isInitialLoadComplete() {
        return this.isInitialLoadComplete;
    }

    public final MutableStateFlow<String> getSearchQuery() {
        return this.searchQuery;
    }

    public final MutableStateFlow<Boolean> isSearchActive() {
        return this.isSearchActive;
    }

    public final MutableStateFlow<List<ChatSessionEntity>> getSearchResults() {
        return this.searchResults;
    }

    public final MutableStateFlow<Boolean> isSearching() {
        return this.isSearching;
    }

    public final MutableStateFlow<Map<String, String>> getSearchSnippets() {
        return this.searchSnippets;
    }

    public final MutableStateFlow<Boolean> getSearchResultsReady() {
        return this.searchResultsReady;
    }

    public final MutableStateFlow<Set<String>> getSearchMatchedFolderIds() {
        return this.searchMatchedFolderIds;
    }

    public final MutableStateFlow<Map<String, Integer>> getSearchFolderPages() {
        return this.searchFolderPages;
    }

    public final MutableStateFlow<Set<String>> getSearchCollapsedFolderIds() {
        return this.searchCollapsedFolderIds;
    }

    public final void toggleSearchFolderCollapsed(String folderId) {
        Set<String> value;
        Set<String> set;
        Intrinsics.checkNotNullParameter(folderId, "folderId");
        MutableStateFlow<Set<String>> mutableStateFlow = this.searchCollapsedFolderIds;
        do {
            value = mutableStateFlow.getValue();
            set = value;
        } while (!mutableStateFlow.compareAndSet(value, set.contains(folderId) ? SetsKt.minus(set, folderId) : SetsKt.plus(set, folderId)));
    }

    public final void reopenSearchFolder(String folderId) {
        Set<String> value;
        Intrinsics.checkNotNullParameter(folderId, "folderId");
        MutableStateFlow<Set<String>> mutableStateFlow = this.searchCollapsedFolderIds;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, SetsKt.minus(value, folderId)));
    }

    public final void showMoreInSearchFolder(String folderId, int pagesShown) {
        Map<String, Integer> value;
        Intrinsics.checkNotNullParameter(folderId, "folderId");
        MutableStateFlow<Map<String, Integer>> mutableStateFlow = this.searchFolderPages;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, FolderPages.INSTANCE.afterSearchShowMore(value, folderId, pagesShown)));
    }

    public final StateFlow<List<ChatSessionEntity>> getDisplayedSessions() {
        return this.displayedSessions;
    }

    public final MutableStateFlow<List<FolderEntity>> getFolders() {
        return this.folders;
    }

    public final MutableStateFlow<String> getExpandedFolderId() {
        return this.expandedFolderId;
    }

    public final MutableStateFlow<Map<String, Integer>> getFolderPages() {
        return this.folderPages;
    }

    public final void showMoreInFolder(String folderId, int pagesShown) {
        Map<String, Integer> value;
        Intrinsics.checkNotNullParameter(folderId, "folderId");
        MutableStateFlow<Map<String, Integer>> mutableStateFlow = this.folderPages;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, FolderPages.INSTANCE.afterShowMore(value, this.expandedFolderId.getValue(), folderId, pagesShown)));
    }

    public final void keepFolderPages(String folderId, int pages) {
        Map<String, Integer> value;
        Intrinsics.checkNotNullParameter(folderId, "folderId");
        MutableStateFlow<Map<String, Integer>> mutableStateFlow = this.folderPages;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, FolderPages.INSTANCE.afterReveal(value, this.expandedFolderId.getValue(), folderId, pages)));
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.sessions.SessionListViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: SessionListViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListViewModel$1", f = "SessionListViewModel.kt", i = {}, l = {261}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SessionListViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    MutableStateFlow<String> expandedFolderId = SessionListViewModel.this.getExpandedFolderId();
                    final SessionListViewModel sessionListViewModel = SessionListViewModel.this;
                    this.label = 1;
                    if (expandedFolderId.collect(new FlowCollector() { // from class: com.openminis.app.ui.sessions.SessionListViewModel.1.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit((String) value, (Continuation<? super Unit>) $completion);
                        }

                        public final Object emit(String open, Continuation<? super Unit> continuation) {
                            Map<String, Integer> value;
                            MutableStateFlow<Map<String, Integer>> folderPages = sessionListViewModel.getFolderPages();
                            do {
                                value = folderPages.getValue();
                            } while (!folderPages.compareAndSet(value, FolderPages.INSTANCE.afterOpenChanged(value, open)));
                            return Unit.INSTANCE;
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void expandOnly(String folderId) {
        this.expandedFolderId.setValue(folderId);
    }

    public final MutableStateFlow<GroupPickerRequest> getGroupPickerRequest() {
        return this.groupPickerRequest;
    }

    /* JADX INFO: compiled from: SessionListViewModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/ui/sessions/SessionListViewModel$GroupPickerRequest;", "", "sessionIds", "", "", "anyFiled", "", "fromMultiSelect", "<init>", "(Ljava/util/List;ZZ)V", "getSessionIds", "()Ljava/util/List;", "getAnyFiled", "()Z", "getFromMultiSelect", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class GroupPickerRequest {
        public static final int $stable = 8;
        private final boolean anyFiled;
        private final boolean fromMultiSelect;
        private final List<String> sessionIds;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ GroupPickerRequest copy$default(GroupPickerRequest groupPickerRequest, List list, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = groupPickerRequest.sessionIds;
            }
            if ((i & 2) != 0) {
                z = groupPickerRequest.anyFiled;
            }
            if ((i & 4) != 0) {
                z2 = groupPickerRequest.fromMultiSelect;
            }
            return groupPickerRequest.copy(list, z, z2);
        }

        public final List<String> component1() {
            return this.sessionIds;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getAnyFiled() {
            return this.anyFiled;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getFromMultiSelect() {
            return this.fromMultiSelect;
        }

        public final GroupPickerRequest copy(List<String> sessionIds, boolean anyFiled, boolean fromMultiSelect) {
            Intrinsics.checkNotNullParameter(sessionIds, "sessionIds");
            return new GroupPickerRequest(sessionIds, anyFiled, fromMultiSelect);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GroupPickerRequest)) {
                return false;
            }
            GroupPickerRequest groupPickerRequest = (GroupPickerRequest) other;
            return Intrinsics.areEqual(this.sessionIds, groupPickerRequest.sessionIds) && this.anyFiled == groupPickerRequest.anyFiled && this.fromMultiSelect == groupPickerRequest.fromMultiSelect;
        }

        public int hashCode() {
            return (((this.sessionIds.hashCode() * 31) + Boolean.hashCode(this.anyFiled)) * 31) + Boolean.hashCode(this.fromMultiSelect);
        }

        public String toString() {
            return "GroupPickerRequest(sessionIds=" + this.sessionIds + ", anyFiled=" + this.anyFiled + ", fromMultiSelect=" + this.fromMultiSelect + ")";
        }

        public GroupPickerRequest(List<String> sessionIds, boolean anyFiled, boolean fromMultiSelect) {
            Intrinsics.checkNotNullParameter(sessionIds, "sessionIds");
            this.sessionIds = sessionIds;
            this.anyFiled = anyFiled;
            this.fromMultiSelect = fromMultiSelect;
        }

        public final List<String> getSessionIds() {
            return this.sessionIds;
        }

        public final boolean getAnyFiled() {
            return this.anyFiled;
        }

        public final boolean getFromMultiSelect() {
            return this.fromMultiSelect;
        }
    }

    /* JADX INFO: compiled from: SessionListViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/ui/sessions/SessionListViewModel$GroupSuggestion;", "", "Merge", "Create", "Lcom/openminis/app/ui/sessions/SessionListViewModel$GroupSuggestion$Create;", "Lcom/openminis/app/ui/sessions/SessionListViewModel$GroupSuggestion$Merge;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface GroupSuggestion {

        /* JADX INFO: compiled from: SessionListViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/ui/sessions/SessionListViewModel$GroupSuggestion$Merge;", "Lcom/openminis/app/ui/sessions/SessionListViewModel$GroupSuggestion;", "folderId", "", "folderName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFolderId", "()Ljava/lang/String;", "getFolderName", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Merge implements GroupSuggestion {
            public static final int $stable = 0;
            private final String folderId;
            private final String folderName;

            public static /* synthetic */ Merge copy$default(Merge merge, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = merge.folderId;
                }
                if ((i & 2) != 0) {
                    str2 = merge.folderName;
                }
                return merge.copy(str, str2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getFolderId() {
                return this.folderId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getFolderName() {
                return this.folderName;
            }

            public final Merge copy(String folderId, String folderName) {
                Intrinsics.checkNotNullParameter(folderId, "folderId");
                Intrinsics.checkNotNullParameter(folderName, "folderName");
                return new Merge(folderId, folderName);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Merge)) {
                    return false;
                }
                Merge merge = (Merge) other;
                return Intrinsics.areEqual(this.folderId, merge.folderId) && Intrinsics.areEqual(this.folderName, merge.folderName);
            }

            public int hashCode() {
                return (this.folderId.hashCode() * 31) + this.folderName.hashCode();
            }

            public String toString() {
                return "Merge(folderId=" + this.folderId + ", folderName=" + this.folderName + ")";
            }

            public Merge(String folderId, String folderName) {
                Intrinsics.checkNotNullParameter(folderId, "folderId");
                Intrinsics.checkNotNullParameter(folderName, "folderName");
                this.folderId = folderId;
                this.folderName = folderName;
            }

            public final String getFolderId() {
                return this.folderId;
            }

            public final String getFolderName() {
                return this.folderName;
            }
        }

        /* JADX INFO: compiled from: SessionListViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/ui/sessions/SessionListViewModel$GroupSuggestion$Create;", "Lcom/openminis/app/ui/sessions/SessionListViewModel$GroupSuggestion;", HintConstants.AUTOFILL_HINT_NAME, "", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getDescription", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Create implements GroupSuggestion {
            public static final int $stable = 0;
            private final String description;
            private final String name;

            public static /* synthetic */ Create copy$default(Create create, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = create.name;
                }
                if ((i & 2) != 0) {
                    str2 = create.description;
                }
                return create.copy(str, str2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getName() {
                return this.name;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getDescription() {
                return this.description;
            }

            public final Create copy(String name, String description) {
                Intrinsics.checkNotNullParameter(name, "name");
                return new Create(name, description);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Create)) {
                    return false;
                }
                Create create = (Create) other;
                return Intrinsics.areEqual(this.name, create.name) && Intrinsics.areEqual(this.description, create.description);
            }

            public int hashCode() {
                return (this.name.hashCode() * 31) + (this.description == null ? 0 : this.description.hashCode());
            }

            public String toString() {
                return "Create(name=" + this.name + ", description=" + this.description + ")";
            }

            public Create(String name, String description) {
                Intrinsics.checkNotNullParameter(name, "name");
                this.name = name;
                this.description = description;
            }

            public final String getDescription() {
                return this.description;
            }

            public final String getName() {
                return this.name;
            }
        }
    }

    public final MutableStateFlow<Boolean> getGroupSuggesting() {
        return this.groupSuggesting;
    }

    public final MutableStateFlow<GroupSuggestion> getGroupSuggestion() {
        return this.groupSuggestion;
    }

    public final MutableStateFlow<Boolean> getGroupSuggestFailed() {
        return this.groupSuggestFailed;
    }

    public final MutableStateFlow<Boolean> isSelecting() {
        return this.isSelecting;
    }

    public final MutableStateFlow<Set<String>> getSelectedIds() {
        return this.selectedIds;
    }

    public final MutableStateFlow<Set<String>> getRegeneratingIds() {
        return this.regeneratingIds;
    }

    public final MutableSharedFlow<Unit> getNewTopSessionEvent() {
        return this.newTopSessionEvent;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.sessions.SessionListViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: SessionListViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListViewModel$2", f = "SessionListViewModel.kt", i = {0, 0}, l = {375, 378}, m = "invokeSuspend", n = {"$this$launch", "unsub"}, s = {"L$0", "L$1"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = SessionListViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x00a1 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Function0<Unit> function0;
            Flow<List<ChatSessionEntity>> flowObserveSessions;
            final SessionListViewModel sessionListViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    CoroutineScope $this$launch = (CoroutineScope) this.L$0;
                    if (CrashFrequencyDetector.isSafeMode()) {
                        Log.w("SessionListVM", "SessionListVM init: safe-mode active, deferring observeSessions");
                        SessionListViewModel.this._isInitialLoadComplete.setValue(Boxing.boxBoolean(true));
                        final CompletableDeferred started = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                        Function0<Unit> function0RegisterSafeModeClearedListener = CrashFrequencyDetector.registerSafeModeClearedListener(new Function0() { // from class: com.openminis.app.ui.sessions.SessionListViewModel$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SessionListViewModel.AnonymousClass2.invokeSuspend$lambda$0(started);
                            }
                        });
                        this.L$0 = $this$launch;
                        this.L$1 = function0RegisterSafeModeClearedListener;
                        this.label = 1;
                        if (started.await(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        function0 = function0RegisterSafeModeClearedListener;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            function0.invoke();
                            Result.m13175constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            Result.m13175constructorimpl(ResultKt.createFailure(th));
                        }
                        break;
                    }
                    flowObserveSessions = SessionListViewModel.this.chatRepository.observeSessions();
                    sessionListViewModel = SessionListViewModel.this;
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 2;
                    if (flowObserveSessions.collect(new FlowCollector() { // from class: com.openminis.app.ui.sessions.SessionListViewModel.2.2
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit((List<ChatSessionEntity>) value, (Continuation<? super Unit>) $completion);
                        }

                        public final Object emit(List<ChatSessionEntity> list, Continuation<? super Unit> continuation) {
                            List<ChatSessionEntity> $this$filter$iv = list;
                            Collection destination$iv$iv = new ArrayList();
                            for (Object element$iv$iv : $this$filter$iv) {
                                ChatSessionEntity it = (ChatSessionEntity) element$iv$iv;
                                if (!it.isChild()) {
                                    destination$iv$iv.add(element$iv$iv);
                                }
                            }
                            ArrayList arrayList = (List) destination$iv$iv;
                            sessionListViewModel._allSessions.setValue(arrayList);
                            if (!((Boolean) sessionListViewModel._isInitialLoadComplete.getValue()).booleanValue()) {
                                sessionListViewModel._isInitialLoadComplete.setValue(Boxing.boxBoolean(true));
                            }
                            sessionListViewModel.detectNewTopSession(arrayList);
                            return Unit.INSTANCE;
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    function0 = (Function0) this.L$1;
                    ResultKt.throwOnFailure($result);
                    Result.Companion companion3 = Result.INSTANCE;
                    function0.invoke();
                    Result.m13175constructorimpl(Unit.INSTANCE);
                    flowObserveSessions = SessionListViewModel.this.chatRepository.observeSessions();
                    sessionListViewModel = SessionListViewModel.this;
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 2;
                    if (flowObserveSessions.collect(new FlowCollector() { // from class: com.openminis.app.ui.sessions.SessionListViewModel.2.2
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit((List<ChatSessionEntity>) value, (Continuation<? super Unit>) $completion);
                        }

                        public final Object emit(List<ChatSessionEntity> list, Continuation<? super Unit> continuation) {
                            List<ChatSessionEntity> $this$filter$iv = list;
                            Collection destination$iv$iv = new ArrayList();
                            for (Object element$iv$iv : $this$filter$iv) {
                                ChatSessionEntity it = (ChatSessionEntity) element$iv$iv;
                                if (!it.isChild()) {
                                    destination$iv$iv.add(element$iv$iv);
                                }
                            }
                            ArrayList arrayList = (List) destination$iv$iv;
                            sessionListViewModel._allSessions.setValue(arrayList);
                            if (!((Boolean) sessionListViewModel._isInitialLoadComplete.getValue()).booleanValue()) {
                                sessionListViewModel._isInitialLoadComplete.setValue(Boxing.boxBoolean(true));
                            }
                            sessionListViewModel.detectNewTopSession(arrayList);
                            return Unit.INSTANCE;
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(CompletableDeferred $started) {
            if (!$started.isCompleted()) {
                $started.complete(Unit.INSTANCE);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.sessions.SessionListViewModel$3, reason: invalid class name */
    /* JADX INFO: compiled from: SessionListViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListViewModel$3", f = "SessionListViewModel.kt", i = {}, l = {393}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SessionListViewModel.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Flow<List<FolderEntity>> flowObserveFolders = SessionListViewModel.this.chatRepository.observeFolders();
                    final SessionListViewModel sessionListViewModel = SessionListViewModel.this;
                    this.label = 1;
                    if (flowObserveFolders.collect(new FlowCollector() { // from class: com.openminis.app.ui.sessions.SessionListViewModel.3.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit((List<FolderEntity>) value, (Continuation<? super Unit>) $completion);
                        }

                        public final Object emit(List<FolderEntity> list, Continuation<? super Unit> continuation) {
                            sessionListViewModel.getFolders().setValue(list);
                            return Unit.INSTANCE;
                        }
                    }, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.openminis.app.ui.sessions.SessionListViewModel$4, reason: invalid class name */
    /* JADX INFO: compiled from: SessionListViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListViewModel$4", f = "SessionListViewModel.kt", i = {}, l = {413}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SessionListViewModel.this.new AnonymousClass4(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.sessions.SessionListViewModel$4$1, reason: invalid class name */
        /* JADX INFO: compiled from: SessionListViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "", "q", "active"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListViewModel$4$1", f = "SessionListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function3<String, Boolean, Continuation<? super Pair<? extends String, ? extends Boolean>>, Object> {
            /* synthetic */ Object L$0;
            /* synthetic */ boolean Z$0;
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(String str, Boolean bool, Continuation<? super Pair<? extends String, ? extends Boolean>> continuation) {
                return invoke(str, bool.booleanValue(), (Continuation<? super Pair<String, Boolean>>) continuation);
            }

            public final Object invoke(String str, boolean z, Continuation<? super Pair<String, Boolean>> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0 = str;
                anonymousClass1.Z$0 = z;
                return anonymousClass1.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        String str = (String) this.L$0;
                        boolean active = this.Z$0;
                        return TuplesKt.to(str, Boxing.boxBoolean(active));
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (FlowKt.collectLatest(FlowKt.debounce(FlowKt.onEach(FlowKt.distinctUntilChanged(FlowKt.combine(SessionListViewModel.this.getSearchQuery(), SessionListViewModel.this.isSearchActive(), new AnonymousClass1(null))), new AnonymousClass2(SessionListViewModel.this, null)), 300L), new AnonymousClass3(SessionListViewModel.this, null), this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.openminis.app.ui.sessions.SessionListViewModel$4$2, reason: invalid class name */
        /* JADX INFO: compiled from: SessionListViewModel.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n"}, d2 = {"<anonymous>", "", "<destruct>", "Lkotlin/Pair;", "", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListViewModel$4$2", f = "SessionListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<Pair<? extends String, ? extends Boolean>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ SessionListViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(SessionListViewModel sessionListViewModel, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = sessionListViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Pair<? extends String, ? extends Boolean> pair, Continuation<? super Unit> continuation) {
                return invoke2((Pair<String, Boolean>) pair, continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(Pair<String, Boolean> pair, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        Pair pair = (Pair) this.L$0;
                        String q = (String) pair.component1();
                        boolean active = ((Boolean) pair.component2()).booleanValue();
                        MutableStateFlow<Boolean> mutableStateFlowIsSearching = this.this$0.isSearching();
                        boolean z = false;
                        if (active) {
                            if (!StringsKt.isBlank(q)) {
                                z = true;
                            }
                        }
                        mutableStateFlowIsSearching.setValue(Boxing.boxBoolean(z));
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.sessions.SessionListViewModel$4$3, reason: invalid class name */
        /* JADX INFO: compiled from: SessionListViewModel.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n"}, d2 = {"<anonymous>", "", "<destruct>", "Lkotlin/Pair;", "", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListViewModel$4$3", f = "SessionListViewModel.kt", i = {0, 0}, l = {426}, m = "invokeSuspend", n = {"q", "started"}, s = {"L$0", "J$0"})
        static final class AnonymousClass3 extends SuspendLambda implements Function2<Pair<? extends String, ? extends Boolean>, Continuation<? super Unit>, Object> {
            long J$0;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ SessionListViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(SessionListViewModel sessionListViewModel, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = sessionListViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, continuation);
                anonymousClass3.L$0 = obj;
                return anonymousClass3;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Pair<? extends String, ? extends Boolean> pair, Continuation<? super Unit> continuation) {
                return invoke2((Pair<String, Boolean>) pair, continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(Pair<String, Boolean> pair, Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:18:0x00ec A[LOOP:0: B:16:0x00e6->B:18:0x00ec, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:22:0x0132  */
            /* JADX WARN: Code duplicated, block: B:24:0x0140  */
            /* JADX WARN: Code duplicated, block: B:25:0x014f  */
            /* JADX WARN: Code duplicated, block: B:27:0x0152  */
            /* JADX WARN: Code duplicated, block: B:36:0x0156 A[SYNTHETIC] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String q;
                long started;
                Object $result;
                Collection destination$iv$iv;
                Collection destination$iv$iv2;
                ChatRepository.SessionSearchResult h;
                String it;
                Pair pair;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        Pair pair2 = (Pair) this.L$0;
                        q = (String) pair2.component1();
                        boolean active = ((Boolean) pair2.component2()).booleanValue();
                        if (!active || StringsKt.isBlank(q)) {
                            this.this$0.getSearchResults().setValue(CollectionsKt.emptyList());
                            this.this$0.getSearchSnippets().setValue(MapsKt.emptyMap());
                            this.this$0.getSearchMatchedFolderIds().setValue(SetsKt.emptySet());
                            this.this$0.getSearchFolderPages().setValue(MapsKt.emptyMap());
                            this.this$0.getSearchCollapsedFolderIds().setValue(SetsKt.emptySet());
                            this.this$0.getSearchResultsReady().setValue(Boxing.boxBoolean(false));
                        } else {
                            started = System.nanoTime();
                            this.L$0 = q;
                            this.J$0 = started;
                            this.label = 1;
                            Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new SessionListViewModel$4$3$hits$1(this.this$0, q, null), this);
                            if (objWithContext == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $result = objWithContext;
                            List hits = (List) $result;
                            AppLogger.INSTANCE.info("SessionList", "[Search] terms=" + SessionSearch.INSTANCE.searchTerms(q).size() + " results=" + hits.size() + " ms=" + ((System.nanoTime() - started) / ((long) DurationKt.NANOS_IN_MILLIS)));
                            Set<String> setMatchedFolderIds = SearchFolders.INSTANCE.matchedFolderIds(this.this$0.getFolders().getValue(), q);
                            MutableStateFlow<List<ChatSessionEntity>> searchResults = this.this$0.getSearchResults();
                            SearchFolders searchFolders = SearchFolders.INSTANCE;
                            List $this$map$iv = hits;
                            destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                            for (Object item$iv$iv : $this$map$iv) {
                                destination$iv$iv.add(((ChatRepository.SessionSearchResult) item$iv$iv).getSession());
                            }
                            searchResults.setValue(searchFolders.withFolderMembers((List) destination$iv$iv, (List) this.this$0._allSessions.getValue(), setMatchedFolderIds));
                            MutableStateFlow<Map<String, String>> searchSnippets = this.this$0.getSearchSnippets();
                            List $this$forEach$iv$iv$iv = hits;
                            destination$iv$iv2 = new ArrayList();
                            for (Object element$iv$iv : $this$forEach$iv$iv$iv) {
                                h = (ChatRepository.SessionSearchResult) element$iv$iv;
                                it = h.getSnippet();
                                if (it != null) {
                                    pair = TuplesKt.to(h.getSession().getId(), it);
                                } else {
                                    pair = null;
                                }
                                if (pair != null) {
                                    destination$iv$iv2.add(pair);
                                }
                            }
                            searchSnippets.setValue(MapsKt.toMap((List) destination$iv$iv2));
                            this.this$0.getSearchMatchedFolderIds().setValue(setMatchedFolderIds);
                            this.this$0.getSearchFolderPages().setValue(MapsKt.emptyMap());
                            this.this$0.getSearchCollapsedFolderIds().setValue(SetsKt.emptySet());
                            this.this$0.getSearchResultsReady().setValue(Boxing.boxBoolean(true));
                        }
                        this.this$0.isSearching().setValue(Boxing.boxBoolean(false));
                        return Unit.INSTANCE;
                    case 1:
                        $result = obj;
                        long started2 = this.J$0;
                        String q2 = (String) this.L$0;
                        ResultKt.throwOnFailure($result);
                        started = started2;
                        q = q2;
                        List hits2 = (List) $result;
                        AppLogger.INSTANCE.info("SessionList", "[Search] terms=" + SessionSearch.INSTANCE.searchTerms(q).size() + " results=" + hits2.size() + " ms=" + ((System.nanoTime() - started) / ((long) DurationKt.NANOS_IN_MILLIS)));
                        Set<String> setMatchedFolderIds2 = SearchFolders.INSTANCE.matchedFolderIds(this.this$0.getFolders().getValue(), q);
                        MutableStateFlow<List<ChatSessionEntity>> searchResults2 = this.this$0.getSearchResults();
                        SearchFolders searchFolders2 = SearchFolders.INSTANCE;
                        List $this$map$iv2 = hits2;
                        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                        while (r13.hasNext()) {
                            destination$iv$iv.add(((ChatRepository.SessionSearchResult) item$iv$iv).getSession());
                        }
                        searchResults2.setValue(searchFolders2.withFolderMembers((List) destination$iv$iv, (List) this.this$0._allSessions.getValue(), setMatchedFolderIds2));
                        MutableStateFlow<Map<String, String>> searchSnippets2 = this.this$0.getSearchSnippets();
                        List $this$forEach$iv$iv$iv2 = hits2;
                        destination$iv$iv2 = new ArrayList();
                        while (r12.hasNext()) {
                            h = (ChatRepository.SessionSearchResult) element$iv$iv;
                            it = h.getSnippet();
                            if (it != null) {
                                pair = TuplesKt.to(h.getSession().getId(), it);
                            } else {
                                pair = null;
                            }
                            if (pair != null) {
                                destination$iv$iv2.add(pair);
                            }
                        }
                        searchSnippets2.setValue(MapsKt.toMap((List) destination$iv$iv2));
                        this.this$0.getSearchMatchedFolderIds().setValue(setMatchedFolderIds2);
                        this.this$0.getSearchFolderPages().setValue(MapsKt.emptyMap());
                        this.this$0.getSearchCollapsedFolderIds().setValue(SetsKt.emptySet());
                        this.this$0.getSearchResultsReady().setValue(Boxing.boxBoolean(true));
                        this.this$0.isSearching().setValue(Boxing.boxBoolean(false));
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    public final void toggleSelect(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        MutableStateFlow<Set<String>> mutableStateFlow = this.selectedIds;
        Set<String> mutableSet = CollectionsKt.toMutableSet(this.selectedIds.getValue());
        if (mutableSet.contains(id)) {
            mutableSet.remove(id);
        } else {
            mutableSet.add(id);
        }
        mutableStateFlow.setValue(mutableSet);
    }

    public final void enterSelection(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.selectedIds.setValue(SetsKt.plus(this.selectedIds.getValue(), id));
        this.isSelecting.setValue(true);
    }

    public final void toggleSelectAll() {
        Iterable $this$map$iv = this.displayedSessions.getValue();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ChatSessionEntity it = (ChatSessionEntity) item$iv$iv;
            destination$iv$iv.add(it.getId());
        }
        Set<String> set = CollectionsKt.toSet((List) destination$iv$iv);
        this.selectedIds.setValue(SessionListViewModelKt.allShownSelected(this.selectedIds.getValue(), set) ? SetsKt.emptySet() : set);
    }

    public final void clearSelection() {
        this.selectedIds.setValue(SetsKt.emptySet());
        this.isSelecting.setValue(false);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.sessions.SessionListViewModel$deleteSelected$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SessionListViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListViewModel$deleteSelected$1", f = "SessionListViewModel.kt", i = {}, l = {509}, m = "invokeSuspend", n = {}, s = {})
    static final class C19281 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<String> $ids;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ SessionListViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19281(List<String> list, SessionListViewModel sessionListViewModel, Continuation<? super C19281> continuation) {
            super(2, continuation);
            this.$ids = list;
            this.this$0 = sessionListViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C19281(this.$ids, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19281) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x003a  */
        /* JADX WARN: Code duplicated, block: B:12:0x005d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:13:0x005e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x005e -> B:14:0x0062). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r13.label
                switch(r1) {
                    case 0: goto L22;
                    case 1: goto L11;
                    default: goto L9;
                }
            L9:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r0)
                throw r14
            L11:
                r1 = 0
                r2 = 0
                java.lang.Object r3 = r13.L$1
                java.util.Iterator r3 = (java.util.Iterator) r3
                java.lang.Object r4 = r13.L$0
                com.openminis.app.ui.sessions.SessionListViewModel r4 = (com.openminis.app.ui.sessions.SessionListViewModel) r4
                kotlin.ResultKt.throwOnFailure(r14)
                r5 = r4
                r4 = r3
                r3 = r13
                goto L62
            L22:
                kotlin.ResultKt.throwOnFailure(r14)
                java.util.List<java.lang.String> r1 = r13.$ids
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                com.openminis.app.ui.sessions.SessionListViewModel r2 = r13.this$0
                r3 = 0
                java.util.Iterator r4 = r1.iterator()
                r1 = r3
                r3 = r4
                r4 = r2
                r2 = r13
            L34:
                boolean r5 = r3.hasNext()
                if (r5 == 0) goto L67
                java.lang.Object r5 = r3.next()
                r11 = r5
                java.lang.String r11 = (java.lang.String) r11
                r12 = 0
                com.openminis.app.data.session.SessionDeleter r5 = com.openminis.app.data.session.SessionDeleter.INSTANCE
                android.content.Context r6 = com.openminis.app.ui.sessions.SessionListViewModel.access$getContext$p(r4)
                com.openminis.app.data.repository.ChatRepository r7 = com.openminis.app.ui.sessions.SessionListViewModel.access$getChatRepository$p(r4)
                r2.L$0 = r4
                r2.L$1 = r3
                r8 = 1
                r2.label = r8
                java.lang.String r9 = "list-multi"
                r8 = r11
                r10 = r2
                java.lang.Object r5 = r5.deleteTree(r6, r7, r8, r9, r10)
                if (r5 != r0) goto L5e
                return r0
            L5e:
                r5 = r4
                r4 = r3
                r3 = r2
                r2 = r12
            L62:
                r2 = r3
                r3 = r4
                r4 = r5
                goto L34
            L67:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.sessions.SessionListViewModel.C19281.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void deleteSelected() {
        List ids = CollectionsKt.toList(this.selectedIds.getValue());
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C19281(ids, this, null), 3, null);
        clearSelection();
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.sessions.SessionListViewModel$deleteSession$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SessionListViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListViewModel$deleteSession$1", f = "SessionListViewModel.kt", i = {}, l = {516}, m = "invokeSuspend", n = {}, s = {})
    static final class C19291 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19291(String str, Continuation<? super C19291> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SessionListViewModel.this.new C19291(this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19291) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (SessionDeleter.INSTANCE.deleteTree(SessionListViewModel.this.context, SessionListViewModel.this.chatRepository, this.$id, "list-single", this) == coroutine_suspended) {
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

    public final void deleteSession(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C19291(id, null), 3, null);
    }

    private final boolean isFiled(ChatSessionEntity session) {
        String fid;
        if (session == null || (fid = session.getFolderId()) == null) {
            return false;
        }
        Iterable $this$any$iv = this.folders.getValue();
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            FolderEntity it = (FolderEntity) element$iv;
            if (Intrinsics.areEqual(it.getId(), fid)) {
                return true;
            }
        }
        return false;
    }

    public final void requestGroupPicker(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Iterable $this$firstOrNull$iv = this._allSessions.getValue();
        for (Object element$iv : $this$firstOrNull$iv) {
            ChatSessionEntity it = (ChatSessionEntity) element$iv;
            if (Intrinsics.areEqual(it.getId(), sessionId)) {
                boolean filed = isFiled((ChatSessionEntity) element$iv);
                this.groupPickerRequest.setValue(new GroupPickerRequest(CollectionsKt.listOf(sessionId), filed, false));
            }
        }
        element$iv = null;
        boolean filed2 = isFiled((ChatSessionEntity) element$iv);
        this.groupPickerRequest.setValue(new GroupPickerRequest(CollectionsKt.listOf(sessionId), filed2, false));
    }

    public final void requestGroupPickerForSelection() {
        List ids = CollectionsKt.toList(this.selectedIds.getValue());
        if (ids.isEmpty()) {
            return;
        }
        Iterable $this$any$iv = this._allSessions.getValue();
        boolean z = false;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                ChatSessionEntity it = (ChatSessionEntity) element$iv;
                if (ids.contains(it.getId()) && isFiled(it)) {
                    z = true;
                    break;
                }
            }
        }
        boolean anyFiled = z;
        this.groupPickerRequest.setValue(new GroupPickerRequest(ids, anyFiled, true));
    }

    public final void dismissGroupPicker() {
        GroupPickerRequest value = this.groupPickerRequest.getValue();
        boolean z = false;
        if (value != null && value.getFromMultiSelect()) {
            z = true;
        }
        boolean wasMultiSelect = z;
        this.groupPickerRequest.setValue(null);
        this.groupSuggestion.setValue(null);
        this.groupSuggestFailed.setValue(false);
        this.groupSuggesting.setValue(false);
        if (wasMultiSelect) {
            clearSelection();
        }
    }

    public final void suggestGroup() {
        GroupPickerRequest request = this.groupPickerRequest.getValue();
        if (request == null || this.groupSuggesting.getValue().booleanValue()) {
            return;
        }
        List<String> sessionIds = request.getSessionIds();
        if (sessionIds.isEmpty()) {
            AppLogger.INSTANCE.error("SessionListVM", "[GroupSuggest] FAILED reason=no-sessions-selected");
            this.groupSuggestFailed.setValue(true);
            return;
        }
        this.groupSuggesting.setValue(true);
        this.groupSuggestFailed.setValue(false);
        this.groupSuggestion.setValue(null);
        AppLogger.INSTANCE.info("SessionListVM", "[GroupSuggest] START sessions=" + sessionIds.size());
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C19351(sessionIds, null), 2, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.sessions.SessionListViewModel$suggestGroup$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SessionListViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListViewModel$suggestGroup$1", f = "SessionListViewModel.kt", i = {}, l = {599, 600, 608, 606, 608, 608}, m = "invokeSuspend", n = {}, s = {})
    static final class C19351 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<String> $sessionIds;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19351(List<String> list, Continuation<? super C19351> continuation) {
            super(2, continuation);
            this.$sessionIds = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SessionListViewModel.this.new C19351(this.$sessionIds, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19351) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0067 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:25:0x0068  */
        /* JADX WARN: Code duplicated, block: B:28:0x0084 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:39:0x00e4 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws Throwable {
            GroupSuggestion result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                try {
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            this.label = 1;
                            Object objRunGroupSuggestion = SessionListViewModel.this.runGroupSuggestion(this.$sessionIds, this);
                            if (objRunGroupSuggestion == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $result = objRunGroupSuggestion;
                            try {
                                result = (GroupSuggestion) $result;
                                this.label = 2;
                                if (BuildersKt.withContext(Dispatchers.getMain(), new C02761(SessionListViewModel.this, result, null), this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                this.label = 3;
                                if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass3(SessionListViewModel.this, null), this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return Unit.INSTANCE;
                            } catch (Exception e) {
                                e = e;
                                AppLogger.INSTANCE.error("SessionListVM", "[GroupSuggest] FAILED reason=exception error=" + e.getMessage());
                                this.label = 4;
                                if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(SessionListViewModel.this, null), this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                this.label = 5;
                                if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass3(SessionListViewModel.this, null), this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } catch (Throwable th) {
                                th = th;
                                this.L$0 = th;
                                this.label = 6;
                                if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass3(SessionListViewModel.this, null), this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                throw th;
                            }
                            break;
                        case 1:
                            ResultKt.throwOnFailure($result);
                            result = (GroupSuggestion) $result;
                            this.label = 2;
                            if (BuildersKt.withContext(Dispatchers.getMain(), new C02761(SessionListViewModel.this, result, null), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            this.label = 3;
                            if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass3(SessionListViewModel.this, null), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        case 2:
                            ResultKt.throwOnFailure($result);
                            this.label = 3;
                            if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass3(SessionListViewModel.this, null), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        case 3:
                        case 5:
                            ResultKt.throwOnFailure($result);
                            return Unit.INSTANCE;
                        case 4:
                            ResultKt.throwOnFailure($result);
                            this.label = 5;
                            if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass3(SessionListViewModel.this, null), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        case 6:
                            Throwable th2 = (Throwable) this.L$0;
                            ResultKt.throwOnFailure($result);
                            throw th2;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.sessions.SessionListViewModel$suggestGroup$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: SessionListViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListViewModel$suggestGroup$1$1", f = "SessionListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C02761 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ GroupSuggestion $result;
            int label;
            final /* synthetic */ SessionListViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C02761(SessionListViewModel sessionListViewModel, GroupSuggestion groupSuggestion, Continuation<? super C02761> continuation) {
                super(2, continuation);
                this.this$0 = sessionListViewModel;
                this.$result = groupSuggestion;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02761(this.this$0, this.$result, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C02761) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        this.this$0.getGroupSuggestion().setValue(this.$result);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.sessions.SessionListViewModel$suggestGroup$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: SessionListViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListViewModel$suggestGroup$1$2", f = "SessionListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ SessionListViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(SessionListViewModel sessionListViewModel, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = sessionListViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        this.this$0.getGroupSuggestFailed().setValue(Boxing.boxBoolean(true));
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.sessions.SessionListViewModel$suggestGroup$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: SessionListViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListViewModel$suggestGroup$1$3", f = "SessionListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ SessionListViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(SessionListViewModel sessionListViewModel, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = sessionListViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        this.this$0.getGroupSuggesting().setValue(Boxing.boxBoolean(false));
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    public final void clearGroupSuggestion() {
        this.groupSuggestion.setValue(null);
        this.groupSuggestFailed.setValue(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:282:0x03b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x032a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:89:0x038e  */
    /* JADX WARN: Code duplicated, block: B:92:0x03a9 A[LOOP:3: B:87:0x0388->B:92:0x03a9, LOOP_END] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:134:0x052a -> B:135:0x053f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:163:0x0689 -> B:164:0x0698). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:205:0x0883 -> B:259:0x0886). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:234:0x0971 -> B:186:0x07b7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x036b -> B:81:0x0371). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object runGroupSuggestion(java.util.List<java.lang.String> r47, kotlin.coroutines.Continuation<? super com.openminis.app.ui.sessions.SessionListViewModel.GroupSuggestion> r48) {
        /*
            Method dump skipped, instruction units count: 2694
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.sessions.SessionListViewModel.runGroupSuggestion(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.sessions.SessionListViewModel$applyGroupChoice$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SessionListViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListViewModel$applyGroupChoice$1", f = "SessionListViewModel.kt", i = {2}, l = {764, 775, 780, 787}, m = "invokeSuspend", n = {"folder"}, s = {"L$0"})
    static final class C19261 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ GroupChoice $choice;
        final /* synthetic */ GroupPickerRequest $request;
        Object L$0;
        int label;
        final /* synthetic */ SessionListViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19261(GroupChoice groupChoice, SessionListViewModel sessionListViewModel, GroupPickerRequest groupPickerRequest, Continuation<? super C19261> continuation) {
            super(2, continuation);
            this.$choice = groupChoice;
            this.this$0 = sessionListViewModel;
            this.$request = groupPickerRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C19261(this.$choice, this.this$0, this.$request, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19261) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:37:0x00e4 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:38:0x00e5  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            FolderEntity folder;
            FolderEntity folder2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    GroupChoice groupChoice = this.$choice;
                    if (groupChoice instanceof GroupChoice.Existing) {
                        this.label = 1;
                        if (this.this$0.chatRepository.setFolderForSessions(((GroupChoice.Existing) this.$choice).getFolderId(), this.$request.getSessionIds(), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (groupChoice instanceof GroupChoice.Create) {
                            GroupSuggestion value = this.this$0.getGroupSuggestion().getValue();
                            GroupSuggestion.Create suggested = value instanceof GroupSuggestion.Create ? (GroupSuggestion.Create) value : null;
                            boolean fromAi = suggested != null && StringsKt.equals(StringsKt.trim((CharSequence) suggested.getName()).toString(), StringsKt.trim((CharSequence) ((GroupChoice.Create) this.$choice).getName()).toString(), true);
                            ChatRepository chatRepository = this.this$0.chatRepository;
                            String name = ((GroupChoice.Create) this.$choice).getName();
                            String description = ((GroupChoice.Create) this.$choice).getDescription();
                            String str = fromAi ? FolderEntity.ORIGIN_AI : FolderEntity.ORIGIN_MANUAL;
                            this.label = 2;
                            Object objCreateFolder = chatRepository.createFolder(name, description, str, this);
                            if (objCreateFolder == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $result = objCreateFolder;
                            folder = (FolderEntity) $result;
                            this.L$0 = folder;
                            this.label = 3;
                            if (this.this$0.chatRepository.setFolderForSessions(folder.getId(), this.$request.getSessionIds(), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            folder2 = folder;
                            this.this$0.expandOnly(folder2.getId());
                        } else {
                            if (!Intrinsics.areEqual(groupChoice, GroupChoice.RemoveFromGroup.INSTANCE)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            this.label = 4;
                            if (this.this$0.chatRepository.setFolderForSessions(null, this.$request.getSessionIds(), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                    AppLogger.INSTANCE.info("SessionListVM", "[Group] applied " + Reflection.getOrCreateKotlinClass(this.$choice.getClass()).getSimpleName() + " to " + this.$request.getSessionIds().size() + " session(s)");
                    this.this$0.dismissGroupPicker();
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    AppLogger.INSTANCE.info("SessionListVM", "[Group] applied " + Reflection.getOrCreateKotlinClass(this.$choice.getClass()).getSimpleName() + " to " + this.$request.getSessionIds().size() + " session(s)");
                    this.this$0.dismissGroupPicker();
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    folder = (FolderEntity) $result;
                    this.L$0 = folder;
                    this.label = 3;
                    if (this.this$0.chatRepository.setFolderForSessions(folder.getId(), this.$request.getSessionIds(), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    folder2 = folder;
                    this.this$0.expandOnly(folder2.getId());
                    AppLogger.INSTANCE.info("SessionListVM", "[Group] applied " + Reflection.getOrCreateKotlinClass(this.$choice.getClass()).getSimpleName() + " to " + this.$request.getSessionIds().size() + " session(s)");
                    this.this$0.dismissGroupPicker();
                    return Unit.INSTANCE;
                case 3:
                    folder2 = (FolderEntity) this.L$0;
                    ResultKt.throwOnFailure($result);
                    this.this$0.expandOnly(folder2.getId());
                    AppLogger.INSTANCE.info("SessionListVM", "[Group] applied " + Reflection.getOrCreateKotlinClass(this.$choice.getClass()).getSimpleName() + " to " + this.$request.getSessionIds().size() + " session(s)");
                    this.this$0.dismissGroupPicker();
                    return Unit.INSTANCE;
                case 4:
                    ResultKt.throwOnFailure($result);
                    AppLogger.INSTANCE.info("SessionListVM", "[Group] applied " + Reflection.getOrCreateKotlinClass(this.$choice.getClass()).getSimpleName() + " to " + this.$request.getSessionIds().size() + " session(s)");
                    this.this$0.dismissGroupPicker();
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void applyGroupChoice(GroupChoice choice) {
        Intrinsics.checkNotNullParameter(choice, "choice");
        GroupPickerRequest request = this.groupPickerRequest.getValue();
        if (request == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C19261(choice, this, request, null), 3, null);
    }

    public final void toggleFolderCollapsed(String folderId) {
        Intrinsics.checkNotNullParameter(folderId, "folderId");
        this.expandedFolderId.setValue(Intrinsics.areEqual(this.expandedFolderId.getValue(), folderId) ? null : folderId);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.sessions.SessionListViewModel$deleteFolderWithSessions$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SessionListViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListViewModel$deleteFolderWithSessions$1", f = "SessionListViewModel.kt", i = {1, 2}, l = {816, 818, 820}, m = "invokeSuspend", n = {"memberIds", "memberIds"}, s = {"L$0", "L$0"})
    static final class C19271 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $folderId;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19271(String str, Continuation<? super C19271> continuation) {
            super(2, continuation);
            this.$folderId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SessionListViewModel.this.new C19271(this.$folderId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19271) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x005e  */
        /* JADX WARN: Code duplicated, block: B:22:0x009f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:25:0x0085 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:28:? A[LOOP:0: B:14:0x0058->B:28:?, LOOP_END, SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Iterator it;
            List memberIds;
            Object $result2;
            String id;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objSessionIdsInFolder = SessionListViewModel.this.chatRepository.sessionIdsInFolder(this.$folderId, this);
                    if (objSessionIdsInFolder == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objSessionIdsInFolder;
                    List memberIds2 = (List) $result;
                    it = memberIds2.iterator();
                    memberIds = memberIds2;
                    $result2 = coroutine_suspended;
                    while (it.hasNext()) {
                        id = (String) it.next();
                        this.L$0 = memberIds;
                        this.L$1 = it;
                        this.label = 2;
                        if (SessionDeleter.INSTANCE.deleteTree(SessionListViewModel.this.context, SessionListViewModel.this.chatRepository, id, "folder-delete", this) == $result2) {
                            return $result2;
                        }
                    }
                    this.L$0 = memberIds;
                    this.L$1 = null;
                    this.label = 3;
                    if (SessionListViewModel.this.chatRepository.dissolveFolder(this.$folderId, this) == $result2) {
                        return $result2;
                    }
                    SessionListViewModel.this.getExpandedFolderId().compareAndSet(this.$folderId, null);
                    AppLogger.INSTANCE.info("SessionListVM", "[Group] deleted folder " + StringsKt.take(this.$folderId, 8) + " with " + memberIds.size() + " session(s)");
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    List memberIds3 = (List) $result;
                    it = memberIds3.iterator();
                    memberIds = memberIds3;
                    $result2 = coroutine_suspended;
                    while (it.hasNext()) {
                        id = (String) it.next();
                        this.L$0 = memberIds;
                        this.L$1 = it;
                        this.label = 2;
                        if (SessionDeleter.INSTANCE.deleteTree(SessionListViewModel.this.context, SessionListViewModel.this.chatRepository, id, "folder-delete", this) == $result2) {
                            return $result2;
                        }
                    }
                    this.L$0 = memberIds;
                    this.L$1 = null;
                    this.label = 3;
                    if (SessionListViewModel.this.chatRepository.dissolveFolder(this.$folderId, this) == $result2) {
                        return $result2;
                    }
                    SessionListViewModel.this.getExpandedFolderId().compareAndSet(this.$folderId, null);
                    AppLogger.INSTANCE.info("SessionListVM", "[Group] deleted folder " + StringsKt.take(this.$folderId, 8) + " with " + memberIds.size() + " session(s)");
                    return Unit.INSTANCE;
                case 2:
                    Iterator it2 = (Iterator) this.L$1;
                    List memberIds4 = (List) this.L$0;
                    ResultKt.throwOnFailure($result);
                    $result2 = coroutine_suspended;
                    memberIds = memberIds4;
                    it = it2;
                    while (it.hasNext()) {
                        id = (String) it.next();
                        this.L$0 = memberIds;
                        this.L$1 = it;
                        this.label = 2;
                        if (SessionDeleter.INSTANCE.deleteTree(SessionListViewModel.this.context, SessionListViewModel.this.chatRepository, id, "folder-delete", this) == $result2) {
                            return $result2;
                        }
                    }
                    this.L$0 = memberIds;
                    this.L$1 = null;
                    this.label = 3;
                    if (SessionListViewModel.this.chatRepository.dissolveFolder(this.$folderId, this) == $result2) {
                        return $result2;
                    }
                    SessionListViewModel.this.getExpandedFolderId().compareAndSet(this.$folderId, null);
                    AppLogger.INSTANCE.info("SessionListVM", "[Group] deleted folder " + StringsKt.take(this.$folderId, 8) + " with " + memberIds.size() + " session(s)");
                    return Unit.INSTANCE;
                case 3:
                    memberIds = (List) this.L$0;
                    ResultKt.throwOnFailure($result);
                    this = this;
                    SessionListViewModel.this.getExpandedFolderId().compareAndSet(this.$folderId, null);
                    AppLogger.INSTANCE.info("SessionListVM", "[Group] deleted folder " + StringsKt.take(this.$folderId, 8) + " with " + memberIds.size() + " session(s)");
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void deleteFolderWithSessions(String folderId) {
        Intrinsics.checkNotNullParameter(folderId, "folderId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C19271(folderId, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.sessions.SessionListViewModel$toggleFolderPin$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SessionListViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListViewModel$toggleFolderPin$1", f = "SessionListViewModel.kt", i = {}, l = {832}, m = "invokeSuspend", n = {}, s = {})
    static final class C19361 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $folderId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19361(String str, Continuation<? super C19361> continuation) {
            super(2, continuation);
            this.$folderId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SessionListViewModel.this.new C19361(this.$folderId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19361) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (SessionListViewModel.this.chatRepository.toggleFolderPin(this.$folderId, this) == coroutine_suspended) {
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

    public final void toggleFolderPin(String folderId) {
        Intrinsics.checkNotNullParameter(folderId, "folderId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C19361(folderId, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.sessions.SessionListViewModel$renameFolder$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SessionListViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListViewModel$renameFolder$1", f = "SessionListViewModel.kt", i = {}, l = {836}, m = "invokeSuspend", n = {}, s = {})
    static final class C19331 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $description;
        final /* synthetic */ String $folderId;
        final /* synthetic */ String $name;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19331(String str, String str2, String str3, Continuation<? super C19331> continuation) {
            super(2, continuation);
            this.$folderId = str;
            this.$name = str2;
            this.$description = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SessionListViewModel.this.new C19331(this.$folderId, this.$name, this.$description, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19331) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (SessionListViewModel.this.chatRepository.renameFolder(this.$folderId, this.$name, this.$description, this) == coroutine_suspended) {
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

    public final void renameFolder(String folderId, String name, String description) {
        Intrinsics.checkNotNullParameter(folderId, "folderId");
        Intrinsics.checkNotNullParameter(name, "name");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C19331(folderId, name, description, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.sessions.SessionListViewModel$dissolveFolder$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SessionListViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListViewModel$dissolveFolder$1", f = "SessionListViewModel.kt", i = {}, l = {846}, m = "invokeSuspend", n = {}, s = {})
    static final class C19301 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $folderId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19301(String str, Continuation<? super C19301> continuation) {
            super(2, continuation);
            this.$folderId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SessionListViewModel.this.new C19301(this.$folderId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19301) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objDissolveFolder = SessionListViewModel.this.chatRepository.dissolveFolder(this.$folderId, this);
                    if (objDissolveFolder == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objDissolveFolder;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            List freed = (List) $result;
            SessionListViewModel.this.getExpandedFolderId().compareAndSet(this.$folderId, null);
            AppLogger.INSTANCE.info("SessionListVM", "[Group] dissolved " + StringsKt.take(this.$folderId, 8) + ", freed " + freed.size() + " session(s)");
            return Unit.INSTANCE;
        }
    }

    public final void dissolveFolder(String folderId) {
        Intrinsics.checkNotNullParameter(folderId, "folderId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C19301(folderId, null), 3, null);
    }

    public final StateFlow<Map<String, Long>> getFolderLastActivity() {
        return this.folderLastActivity;
    }

    public final StateFlow<Map<String, Integer>> getFolderMemberCounts() {
        return this.folderMemberCounts;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.sessions.SessionListViewModel$togglePin$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SessionListViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListViewModel$togglePin$1", f = "SessionListViewModel.kt", i = {}, l = {877, 879}, m = "invokeSuspend", n = {}, s = {})
    static final class C19371 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19371(String str, Continuation<? super C19371> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SessionListViewModel.this.new C19371(this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19371) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0039  */
        /* JADX WARN: Code duplicated, block: B:16:0x003c  */
        /* JADX WARN: Code duplicated, block: B:18:0x0042  */
        /* JADX WARN: Code duplicated, block: B:19:0x0045  */
        /* JADX WARN: Code duplicated, block: B:22:0x006a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:23:0x006b  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            ChatSessionEntity session;
            Long newPinnedAt;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object session2 = SessionListViewModel.this.chatRepository.getSession(this.$id, this);
                    if (session2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = session2;
                    session = (ChatSessionEntity) $result;
                    if (session == null) {
                        return Unit.INSTANCE;
                    }
                    if (session.getPinnedAt() != null) {
                        newPinnedAt = null;
                    } else {
                        newPinnedAt = Boxing.boxLong(System.currentTimeMillis());
                    }
                    this.label = 2;
                    if (ChatDao.DefaultImpls.updatePinnedAt$default(SessionListViewModel.this.chatRepository.getDao(), this.$id, newPinnedAt, 0L, this, 4, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    session = (ChatSessionEntity) $result;
                    if (session == null) {
                        return Unit.INSTANCE;
                    }
                    if (session.getPinnedAt() != null) {
                        newPinnedAt = null;
                    } else {
                        newPinnedAt = Boxing.boxLong(System.currentTimeMillis());
                    }
                    this.label = 2;
                    if (ChatDao.DefaultImpls.updatePinnedAt$default(SessionListViewModel.this.chatRepository.getDao(), this.$id, newPinnedAt, 0L, this, 4, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void togglePin(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C19371(id, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.sessions.SessionListViewModel$updateTitleAndCategory$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SessionListViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListViewModel$updateTitleAndCategory$1", f = "SessionListViewModel.kt", i = {}, l = {885}, m = "invokeSuspend", n = {}, s = {})
    static final class C19381 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $category;
        final /* synthetic */ String $id;
        final /* synthetic */ String $title;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19381(String str, String str2, String str3, Continuation<? super C19381> continuation) {
            super(2, continuation);
            this.$id = str;
            this.$title = str2;
            this.$category = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SessionListViewModel.this.new C19381(this.$id, this.$title, this.$category, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19381) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (SessionListViewModel.this.chatRepository.updateSessionTitleAndCategory(this.$id, this.$title, this.$category, this) == coroutine_suspended) {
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

    public final void updateTitleAndCategory(String id, String title, String category) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C19381(id, title, category, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.sessions.SessionListViewModel$regenerateTitle$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SessionListViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListViewModel$regenerateTitle$1", f = "SessionListViewModel.kt", i = {}, l = {891, 895, 897, 897}, m = "invokeSuspend", n = {}, s = {})
    static final class C19321 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19321(String str, Continuation<? super C19321> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SessionListViewModel.this.new C19321(this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19321) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.sessions.SessionListViewModel$regenerateTitle$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: SessionListViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListViewModel$regenerateTitle$1$1", f = "SessionListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C02751 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $id;
            int label;
            final /* synthetic */ SessionListViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C02751(SessionListViewModel sessionListViewModel, String str, Continuation<? super C02751> continuation) {
                super(2, continuation);
                this.this$0 = sessionListViewModel;
                this.$id = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02751(this.this$0, this.$id, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C02751) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        this.this$0.getRegeneratingIds().setValue(SetsKt.plus(this.this$0.getRegeneratingIds().getValue(), this.$id));
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:19:0x005e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:20:0x005f  */
        /* JADX WARN: Code duplicated, block: B:24:0x0084 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:25:0x0085  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws Throwable {
            Object objGenerateTitleFromStore;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.label = 1;
                        if (BuildersKt.withContext(Dispatchers.getMain(), new C02751(SessionListViewModel.this, this.$id, null), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        this.label = 2;
                        objGenerateTitleFromStore = SessionListViewModel.this.generateTitleFromStore(this.$id, FolderEntity.ORIGIN_MANUAL, this);
                        if (objGenerateTitleFromStore == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = objGenerateTitleFromStore;
                        try {
                            ((Boolean) $result).booleanValue();
                            this.label = 3;
                            if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(SessionListViewModel.this, this.$id, null), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        } catch (Throwable th) {
                            th = th;
                            this.L$0 = th;
                            this.label = 4;
                            if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(SessionListViewModel.this, this.$id, null), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            throw th;
                        }
                    case 1:
                        ResultKt.throwOnFailure($result);
                        this.label = 2;
                        objGenerateTitleFromStore = SessionListViewModel.this.generateTitleFromStore(this.$id, FolderEntity.ORIGIN_MANUAL, this);
                        if (objGenerateTitleFromStore == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = objGenerateTitleFromStore;
                        ((Boolean) $result).booleanValue();
                        this.label = 3;
                        if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(SessionListViewModel.this, this.$id, null), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    case 2:
                        ResultKt.throwOnFailure($result);
                        ((Boolean) $result).booleanValue();
                        this.label = 3;
                        if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(SessionListViewModel.this, this.$id, null), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    case 3:
                        ResultKt.throwOnFailure($result);
                        return Unit.INSTANCE;
                    case 4:
                        Throwable th2 = (Throwable) this.L$0;
                        ResultKt.throwOnFailure($result);
                        throw th2;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.sessions.SessionListViewModel$regenerateTitle$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: SessionListViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListViewModel$regenerateTitle$1$2", f = "SessionListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $id;
            int label;
            final /* synthetic */ SessionListViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(SessionListViewModel sessionListViewModel, String str, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = sessionListViewModel;
                this.$id = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, this.$id, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        this.this$0.getRegeneratingIds().setValue(SetsKt.minus(this.this$0.getRegeneratingIds().getValue(), this.$id));
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    public final void regenerateTitle(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C19321(id, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object generateTitleFromStore(String id, String origin, Continuation<? super Boolean> continuation) {
        return getTitleRegenerator().regenerate(id, origin, continuation);
    }

    private final SessionTitleRegenerator getTitleRegenerator() {
        return (SessionTitleRegenerator) this.titleRegenerator.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SessionTitleRegenerator titleRegenerator_delegate$lambda$25(SessionListViewModel this$0) {
        return new SessionTitleRegenerator(this$0.chatRepository, this$0.providerRepository, this$0.context);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.sessions.SessionListViewModel$duplicateSession$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SessionListViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListViewModel$duplicateSession$1", f = "SessionListViewModel.kt", i = {1, 2, 2, 3, 3, 4}, l = {925, 929, 938, 940, 946}, m = "invokeSuspend", n = {"session", "session", ChatSearchUnits.TITLE, ChatSearchUnits.TITLE, "messages", "newSession"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$0"})
    static final class C19311 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19311(String str, Continuation<? super C19311> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SessionListViewModel.this.new C19311(this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19311) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0082  */
        /* JADX WARN: Code duplicated, block: B:27:0x0085  */
        /* JADX WARN: Code duplicated, block: B:29:0x009d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:30:0x009e  */
        /* JADX WARN: Code duplicated, block: B:34:0x00ba  */
        /* JADX WARN: Code duplicated, block: B:41:0x0137 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:42:0x0138  */
        /* JADX WARN: Code duplicated, block: B:46:0x015e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:47:0x015f  */
        /* JADX WARN: Code duplicated, block: B:52:0x017c  */
        /* JADX WARN: Code duplicated, block: B:79:0x01b7 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:81:? A[LOOP:0: B:50:0x0176->B:81:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:83:0x00c9 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:85:0x00b4 A[SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws Exception {
            Object $result2;
            Object $result3;
            ChatSessionEntity session;
            Object objFirst;
            ChatSessionEntity session2;
            Object $result4;
            Collection destination$iv$iv;
            String title;
            String title2;
            Object objLoadMessages;
            String title3;
            Object $result5;
            String title4;
            List messages;
            Object objCreateSession;
            List messages2;
            Object $result6;
            String title5;
            Throwable th;
            ChatSessionEntity newSession;
            Iterator it;
            ChatRepository chatRepository;
            String id;
            String role;
            String partsJson;
            String strMarkCopied;
            String reasoningContent;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object session3 = SessionListViewModel.this.chatRepository.getSession(this.$id, this);
                    if (session3 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result2 = $result;
                    $result3 = session3;
                    session = (ChatSessionEntity) $result3;
                    if (session == null) {
                        return Unit.INSTANCE;
                    }
                    this.L$0 = session;
                    this.label = 2;
                    objFirst = FlowKt.first(SessionListViewModel.this.chatRepository.observeSessions(), this);
                    if (objFirst == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    session2 = session;
                    $result4 = objFirst;
                    Iterable $this$forEach$iv$iv$iv = (Iterable) $result4;
                    destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$forEach$iv$iv$iv) {
                        ChatSessionEntity it2 = (ChatSessionEntity) element$iv$iv;
                        title4 = it2.getTitle();
                        if (title4 != null) {
                            destination$iv$iv.add(title4);
                        }
                    }
                    List existingTitles = (List) destination$iv$iv;
                    SessionDuplicateTitle sessionDuplicateTitle = SessionDuplicateTitle.INSTANCE;
                    String title6 = session2.getTitle();
                    List listPlus = CollectionsKt.plus((Collection) existingTitles, (Iterable) SessionListViewModel.this.reservedDuplicateTitles);
                    String string = SessionListViewModel.this.context.getString(R.string.session_duplicate_suffix);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    List<String> listAllCopySuffixWords = SessionListViewModel.this.allCopySuffixWords();
                    String string2 = SessionListViewModel.this.context.getString(R.string.chat_title_pill_session_default);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    title = sessionDuplicateTitle.make(title6, listPlus, string, listAllCopySuffixWords, string2);
                    SessionListViewModel.this.reservedDuplicateTitles.add(title);
                    try {
                        this.L$0 = session2;
                        this.L$1 = title;
                        this.label = 3;
                        objLoadMessages = SessionListViewModel.this.chatRepository.loadMessages(this.$id, this);
                        if (objLoadMessages == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        title3 = title;
                        $result5 = objLoadMessages;
                        try {
                            messages = (List) $result5;
                            try {
                                this.L$0 = title3;
                                this.L$1 = messages;
                                this.label = 4;
                                objCreateSession = SessionListViewModel.this.chatRepository.createSession(session2.getModelId(), (26 & 2) != 0 ? null : title3, (26 & 4) != 0, (26 & 8) != 0 ? null : null, (26 & 16) != 0 ? null : null, this);
                                if (objCreateSession == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                messages2 = messages;
                                $result6 = objCreateSession;
                                ChatSessionEntity newSession2 = (ChatSessionEntity) $result6;
                                SessionListViewModel.this.reservedDuplicateTitles.remove(title3);
                                Iterator it3 = messages2.iterator();
                                newSession = newSession2;
                                it = it3;
                                while (it.hasNext()) {
                                    MessageEntity msg = (MessageEntity) it.next();
                                    chatRepository = SessionListViewModel.this.chatRepository;
                                    id = newSession.getId();
                                    role = msg.getRole();
                                    partsJson = msg.getPartsJson();
                                    strMarkCopied = StoredUsageJson.INSTANCE.markCopied(msg.getTokenUsage());
                                    reasoningContent = msg.getReasoningContent();
                                    this.L$0 = newSession;
                                    this.L$1 = it;
                                    this.label = 5;
                                    if (chatRepository.appendMessage(id, role, partsJson, (56 & 8) != 0 ? null : strMarkCopied, (56 & 16) != 0 ? null : reasoningContent, (56 & 32) != 0 ? null : null, (Continuation) this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                                return Unit.INSTANCE;
                            } catch (Throwable th2) {
                                th = th2;
                                title5 = title3;
                                SessionListViewModel.this.reservedDuplicateTitles.remove(title5);
                                throw th;
                            }
                        } catch (Exception e) {
                            e = e;
                            title2 = title3;
                            SessionListViewModel.this.reservedDuplicateTitles.remove(title2);
                            throw e;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        title2 = title;
                        SessionListViewModel.this.reservedDuplicateTitles.remove(title2);
                        throw e;
                    }
                case 1:
                    $result3 = $result;
                    ResultKt.throwOnFailure($result3);
                    $result2 = $result3;
                    session = (ChatSessionEntity) $result3;
                    if (session == null) {
                        return Unit.INSTANCE;
                    }
                    this.L$0 = session;
                    this.label = 2;
                    objFirst = FlowKt.first(SessionListViewModel.this.chatRepository.observeSessions(), this);
                    if (objFirst == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    session2 = session;
                    $result4 = objFirst;
                    Iterable $this$forEach$iv$iv$iv2 = (Iterable) $result4;
                    destination$iv$iv = new ArrayList();
                    while (r9.hasNext()) {
                        ChatSessionEntity it4 = (ChatSessionEntity) element$iv$iv;
                        title4 = it4.getTitle();
                        if (title4 != null) {
                            destination$iv$iv.add(title4);
                        }
                    }
                    List existingTitles2 = (List) destination$iv$iv;
                    SessionDuplicateTitle sessionDuplicateTitle2 = SessionDuplicateTitle.INSTANCE;
                    String title7 = session2.getTitle();
                    List listPlus2 = CollectionsKt.plus((Collection) existingTitles2, (Iterable) SessionListViewModel.this.reservedDuplicateTitles);
                    String string3 = SessionListViewModel.this.context.getString(R.string.session_duplicate_suffix);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    List<String> listAllCopySuffixWords2 = SessionListViewModel.this.allCopySuffixWords();
                    String string4 = SessionListViewModel.this.context.getString(R.string.chat_title_pill_session_default);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    title = sessionDuplicateTitle2.make(title7, listPlus2, string3, listAllCopySuffixWords2, string4);
                    SessionListViewModel.this.reservedDuplicateTitles.add(title);
                    this.L$0 = session2;
                    this.L$1 = title;
                    this.label = 3;
                    objLoadMessages = SessionListViewModel.this.chatRepository.loadMessages(this.$id, this);
                    if (objLoadMessages == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    title3 = title;
                    $result5 = objLoadMessages;
                    messages = (List) $result5;
                    this.L$0 = title3;
                    this.L$1 = messages;
                    this.label = 4;
                    objCreateSession = SessionListViewModel.this.chatRepository.createSession(session2.getModelId(), (26 & 2) != 0 ? null : title3, (26 & 4) != 0, (26 & 8) != 0 ? null : null, (26 & 16) != 0 ? null : null, this);
                    if (objCreateSession == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    messages2 = messages;
                    $result6 = objCreateSession;
                    ChatSessionEntity newSession3 = (ChatSessionEntity) $result6;
                    SessionListViewModel.this.reservedDuplicateTitles.remove(title3);
                    Iterator it5 = messages2.iterator();
                    newSession = newSession3;
                    it = it5;
                    while (it.hasNext()) {
                        MessageEntity msg2 = (MessageEntity) it.next();
                        chatRepository = SessionListViewModel.this.chatRepository;
                        id = newSession.getId();
                        role = msg2.getRole();
                        partsJson = msg2.getPartsJson();
                        strMarkCopied = StoredUsageJson.INSTANCE.markCopied(msg2.getTokenUsage());
                        reasoningContent = msg2.getReasoningContent();
                        this.L$0 = newSession;
                        this.L$1 = it;
                        this.label = 5;
                        if (chatRepository.appendMessage(id, role, partsJson, (56 & 8) != 0 ? null : strMarkCopied, (56 & 16) != 0 ? null : reasoningContent, (56 & 32) != 0 ? null : null, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                case 2:
                    $result4 = $result;
                    ChatSessionEntity session4 = (ChatSessionEntity) this.L$0;
                    ResultKt.throwOnFailure($result4);
                    session2 = session4;
                    $result2 = $result4;
                    Iterable $this$forEach$iv$iv$iv3 = (Iterable) $result4;
                    destination$iv$iv = new ArrayList();
                    while (r9.hasNext()) {
                        ChatSessionEntity it6 = (ChatSessionEntity) element$iv$iv;
                        title4 = it6.getTitle();
                        if (title4 != null) {
                            destination$iv$iv.add(title4);
                        }
                    }
                    List existingTitles3 = (List) destination$iv$iv;
                    SessionDuplicateTitle sessionDuplicateTitle3 = SessionDuplicateTitle.INSTANCE;
                    String title8 = session2.getTitle();
                    List listPlus3 = CollectionsKt.plus((Collection) existingTitles3, (Iterable) SessionListViewModel.this.reservedDuplicateTitles);
                    String string5 = SessionListViewModel.this.context.getString(R.string.session_duplicate_suffix);
                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                    List<String> listAllCopySuffixWords3 = SessionListViewModel.this.allCopySuffixWords();
                    String string6 = SessionListViewModel.this.context.getString(R.string.chat_title_pill_session_default);
                    Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                    title = sessionDuplicateTitle3.make(title8, listPlus3, string5, listAllCopySuffixWords3, string6);
                    SessionListViewModel.this.reservedDuplicateTitles.add(title);
                    this.L$0 = session2;
                    this.L$1 = title;
                    this.label = 3;
                    objLoadMessages = SessionListViewModel.this.chatRepository.loadMessages(this.$id, this);
                    if (objLoadMessages == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    title3 = title;
                    $result5 = objLoadMessages;
                    messages = (List) $result5;
                    this.L$0 = title3;
                    this.L$1 = messages;
                    this.label = 4;
                    objCreateSession = SessionListViewModel.this.chatRepository.createSession(session2.getModelId(), (26 & 2) != 0 ? null : title3, (26 & 4) != 0, (26 & 8) != 0 ? null : null, (26 & 16) != 0 ? null : null, this);
                    if (objCreateSession == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    messages2 = messages;
                    $result6 = objCreateSession;
                    ChatSessionEntity newSession4 = (ChatSessionEntity) $result6;
                    SessionListViewModel.this.reservedDuplicateTitles.remove(title3);
                    Iterator it7 = messages2.iterator();
                    newSession = newSession4;
                    it = it7;
                    while (it.hasNext()) {
                        MessageEntity msg3 = (MessageEntity) it.next();
                        chatRepository = SessionListViewModel.this.chatRepository;
                        id = newSession.getId();
                        role = msg3.getRole();
                        partsJson = msg3.getPartsJson();
                        strMarkCopied = StoredUsageJson.INSTANCE.markCopied(msg3.getTokenUsage());
                        reasoningContent = msg3.getReasoningContent();
                        this.L$0 = newSession;
                        this.L$1 = it;
                        this.label = 5;
                        if (chatRepository.appendMessage(id, role, partsJson, (56 & 8) != 0 ? null : strMarkCopied, (56 & 16) != 0 ? null : reasoningContent, (56 & 32) != 0 ? null : null, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                case 3:
                    $result5 = $result;
                    title2 = (String) this.L$1;
                    session2 = (ChatSessionEntity) this.L$0;
                    try {
                        ResultKt.throwOnFailure($result5);
                        title3 = title2;
                        $result2 = $result5;
                        messages = (List) $result5;
                        this.L$0 = title3;
                        this.L$1 = messages;
                        this.label = 4;
                        objCreateSession = SessionListViewModel.this.chatRepository.createSession(session2.getModelId(), (26 & 2) != 0 ? null : title3, (26 & 4) != 0, (26 & 8) != 0 ? null : null, (26 & 16) != 0 ? null : null, this);
                        if (objCreateSession == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        messages2 = messages;
                        $result6 = objCreateSession;
                        ChatSessionEntity newSession5 = (ChatSessionEntity) $result6;
                        SessionListViewModel.this.reservedDuplicateTitles.remove(title3);
                        Iterator it8 = messages2.iterator();
                        newSession = newSession5;
                        it = it8;
                        while (it.hasNext()) {
                            MessageEntity msg4 = (MessageEntity) it.next();
                            chatRepository = SessionListViewModel.this.chatRepository;
                            id = newSession.getId();
                            role = msg4.getRole();
                            partsJson = msg4.getPartsJson();
                            strMarkCopied = StoredUsageJson.INSTANCE.markCopied(msg4.getTokenUsage());
                            reasoningContent = msg4.getReasoningContent();
                            this.L$0 = newSession;
                            this.L$1 = it;
                            this.label = 5;
                            if (chatRepository.appendMessage(id, role, partsJson, (56 & 8) != 0 ? null : strMarkCopied, (56 & 16) != 0 ? null : reasoningContent, (56 & 32) != 0 ? null : null, (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        return Unit.INSTANCE;
                    } catch (Exception e3) {
                        e = e3;
                        SessionListViewModel.this.reservedDuplicateTitles.remove(title2);
                        throw e;
                    }
                case 4:
                    $result6 = $result;
                    List messages3 = (List) this.L$1;
                    title5 = (String) this.L$0;
                    try {
                        ResultKt.throwOnFailure($result6);
                        title3 = title5;
                        messages2 = messages3;
                        $result2 = $result6;
                        ChatSessionEntity newSession6 = (ChatSessionEntity) $result6;
                        SessionListViewModel.this.reservedDuplicateTitles.remove(title3);
                        Iterator it9 = messages2.iterator();
                        newSession = newSession6;
                        it = it9;
                        while (it.hasNext()) {
                            MessageEntity msg5 = (MessageEntity) it.next();
                            chatRepository = SessionListViewModel.this.chatRepository;
                            id = newSession.getId();
                            role = msg5.getRole();
                            partsJson = msg5.getPartsJson();
                            strMarkCopied = StoredUsageJson.INSTANCE.markCopied(msg5.getTokenUsage());
                            reasoningContent = msg5.getReasoningContent();
                            this.L$0 = newSession;
                            this.L$1 = it;
                            this.label = 5;
                            if (chatRepository.appendMessage(id, role, partsJson, (56 & 8) != 0 ? null : strMarkCopied, (56 & 16) != 0 ? null : reasoningContent, (56 & 32) != 0 ? null : null, (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th3) {
                        th = th3;
                        SessionListViewModel.this.reservedDuplicateTitles.remove(title5);
                        throw th;
                    }
                case 5:
                    it = (Iterator) this.L$1;
                    newSession = (ChatSessionEntity) this.L$0;
                    ResultKt.throwOnFailure($result);
                    while (it.hasNext()) {
                        MessageEntity msg6 = (MessageEntity) it.next();
                        chatRepository = SessionListViewModel.this.chatRepository;
                        id = newSession.getId();
                        role = msg6.getRole();
                        partsJson = msg6.getPartsJson();
                        strMarkCopied = StoredUsageJson.INSTANCE.markCopied(msg6.getTokenUsage());
                        reasoningContent = msg6.getReasoningContent();
                        this.L$0 = newSession;
                        this.L$1 = it;
                        this.label = 5;
                        if (chatRepository.appendMessage(id, role, partsJson, (56 & 8) != 0 ? null : strMarkCopied, (56 & 16) != 0 ? null : reasoningContent, (56 & 32) != 0 ? null : null, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void duplicateSession(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C19311(id, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<String> allCopySuffixWords() {
        Iterable $this$map$iv = CollectionsKt.listOf((Object[]) new Locale[]{Locale.ENGLISH, Locale.SIMPLIFIED_CHINESE, Locale.TRADITIONAL_CHINESE});
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Locale loc = (Locale) item$iv$iv;
            Configuration cfg = new Configuration(this.context.getResources().getConfiguration());
            cfg.setLocale(loc);
            destination$iv$iv.add(this.context.createConfigurationContext(cfg).getString(R.string.session_duplicate_suffix));
        }
        return (List) destination$iv$iv;
    }

    public static /* synthetic */ String createNewSession$default(SessionListViewModel sessionListViewModel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return sessionListViewModel.createNewSession(str, str2);
    }

    public final String createNewSession(String groupId, String folderId) {
        if (this.providerRepository.allVisibleEntries().isEmpty()) {
            return null;
        }
        return ChatViewModelStore.INSTANCE.newChatDraftId(groupId, folderId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void detectNewTopSession(List<ChatSessionEntity> sessions) {
        ChatSessionEntity chatSessionEntity = (ChatSessionEntity) CollectionsKt.firstOrNull((List) sessions);
        String topId = chatSessionEntity != null ? chatSessionEntity.getId() : null;
        if (!this.newTopBaselineSeeded) {
            List<ChatSessionEntity> $this$mapTo$iv = sessions;
            Collection destination$iv = new HashSet();
            for (Object item$iv : $this$mapTo$iv) {
                ChatSessionEntity it = (ChatSessionEntity) item$iv;
                destination$iv.add(it.getId());
            }
            this.knownSessionIds = (Set) destination$iv;
            this.newTopBaselineSeeded = true;
            return;
        }
        boolean isNewTop = (topId == null || this.knownSessionIds.contains(topId)) ? false : true;
        Set<String> set = this.knownSessionIds;
        List<ChatSessionEntity> $this$map$iv = sessions;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ChatSessionEntity it2 = (ChatSessionEntity) item$iv$iv;
            destination$iv$iv.add(it2.getId());
        }
        this.knownSessionIds = SetsKt.plus((Set) set, destination$iv$iv);
        if (isNewTop) {
            this.newTopSessionEvent.tryEmit(Unit.INSTANCE);
        }
    }

    public final boolean hasProviders() {
        return !this.providerRepository.getInstances().isEmpty();
    }
}
