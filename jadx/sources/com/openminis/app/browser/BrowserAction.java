package com.openminis.app.browser;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: BrowserAction.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\"B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u001e\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b \u0010!j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001d¨\u0006#"}, d2 = {"Lcom/openminis/app/browser/BrowserAction;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "NAVIGATE", "SCREENSHOT", "CLICK", "TYPE", "GET_TEXT", "SCROLL", "GET_PAGE_INFO", "EXECUTE_JS", "FIND_ELEMENTS", "HOVER", "GET_READABLE", "SET_USER_AGENT", "SET_VIEWPORT", "GET_BACKBONE", "FETCH", "NEW_TAB", "CLOSE_TAB", "LIST_TABS", "GET_COOKIES", "SET_COOKIES", "SCROLL_AND_COLLECT", "WAIT_FOR_DOM_STABLE", "opensNewPage", "", "getOpensNewPage", "()Z", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum BrowserAction {
    NAVIGATE("navigate"),
    SCREENSHOT("screenshot"),
    CLICK("click"),
    TYPE(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY),
    GET_TEXT("get_text"),
    SCROLL("scroll"),
    GET_PAGE_INFO("get_page_info"),
    EXECUTE_JS("execute_js"),
    FIND_ELEMENTS("find_elements"),
    HOVER("hover"),
    GET_READABLE("get_readable"),
    SET_USER_AGENT("set_user_agent"),
    SET_VIEWPORT("set_viewport"),
    GET_BACKBONE("get_backbone"),
    FETCH("fetch"),
    NEW_TAB("new_tab"),
    CLOSE_TAB("close_tab"),
    LIST_TABS("list_tabs"),
    GET_COOKIES("get_cookies"),
    SET_COOKIES("set_cookies"),
    SCROLL_AND_COLLECT("scroll_and_collect"),
    WAIT_FOR_DOM_STABLE("wait_for_dom_stable");

    private static final List<String> allValues;
    private static final Map<String, BrowserAction> map;
    private static final Set<BrowserAction> opensNewPageActions;
    private static final Set<BrowserAction> visualChangeActions;
    private final String value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    BrowserAction(String value) {
        this.value = value;
    }

    public final String getValue() {
        return this.value;
    }

    static {
        Iterable $this$associateBy$iv = getEntries();
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        for (BrowserAction browserAction : $this$associateBy$iv) {
            BrowserAction it = browserAction;
            destination$iv$iv.put(it.value, browserAction);
        }
        map = destination$iv$iv;
        visualChangeActions = SetsKt.setOf((Object[]) new BrowserAction[]{NAVIGATE, CLICK, SCROLL, HOVER, TYPE});
        opensNewPageActions = SetsKt.setOf(NAVIGATE);
        Iterable $this$map$iv = getEntries();
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            BrowserAction it2 = (BrowserAction) item$iv$iv;
            destination$iv$iv2.add(it2.value);
        }
        allValues = (List) destination$iv$iv2;
    }

    public final boolean getOpensNewPage() {
        return opensNewPageActions.contains(this);
    }

    /* JADX INFO: compiled from: BrowserAction.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u0006R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/browser/BrowserAction$Companion;", "", "<init>", "()V", "map", "", "", "Lcom/openminis/app/browser/BrowserAction;", "fromString", "s", "visualChangeActions", "", "getVisualChangeActions", "()Ljava/util/Set;", "opensNewPageActions", "getOpensNewPageActions", "allValues", "", "getAllValues", "()Ljava/util/List;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final BrowserAction fromString(String s) {
            Intrinsics.checkNotNullParameter(s, "s");
            return (BrowserAction) BrowserAction.map.get(s);
        }

        public final Set<BrowserAction> getVisualChangeActions() {
            return BrowserAction.visualChangeActions;
        }

        public final Set<BrowserAction> getOpensNewPageActions() {
            return BrowserAction.opensNewPageActions;
        }

        public final List<String> getAllValues() {
            return BrowserAction.allValues;
        }
    }

    public static EnumEntries<BrowserAction> getEntries() {
        return $ENTRIES;
    }
}
