package com.openminis.app.browser;

import com.google.android.gms.common.internal.ImagesContract;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: BrowserActionInput.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b@\b\u0087\b\u0018\u0000 _2\u00020\u0001:\u0001_B«\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0019\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0017\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0017\u0012\u001e\b\u0002\u0010\u001f\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010 \u0018\u00010\u0019¢\u0006\u0004\b!\u0010\"J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010F\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010*J\u0010\u0010G\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010*J\u000b\u0010H\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0010\u0010I\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010*J\u000b\u0010J\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010M\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010*J\u0010\u0010N\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010*J\u0010\u0010O\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010*J\u0010\u0010P\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010*J\t\u0010Q\u001a\u00020\u0017HÆ\u0003J\u0011\u0010R\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0019HÆ\u0003J\t\u0010S\u001a\u00020\u0017HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010U\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010*J\u0010\u0010V\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010*J\t\u0010W\u001a\u00020\u0017HÆ\u0003J\u001f\u0010X\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010 \u0018\u00010\u0019HÆ\u0003J´\u0002\u0010Y\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00172\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u001e\u001a\u00020\u00172\u001e\b\u0002\u0010\u001f\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010 \u0018\u00010\u0019HÆ\u0001¢\u0006\u0002\u0010ZJ\u0013\u0010[\u001a\u00020\u00172\b\u0010\\\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010]\u001a\u00020\tHÖ\u0001J\t\u0010^\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010&R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010+\u001a\u0004\b)\u0010*R\u0015\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010+\u001a\u0004\b,\u0010*R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0015\u0010\r\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010+\u001a\u0004\b/\u0010*R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u0010&R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u0010&R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010+\u001a\u0004\b4\u0010*R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010+\u001a\u0004\b5\u0010*R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010+\u001a\u0004\b6\u0010*R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010+\u001a\u0004\b7\u0010*R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0019\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0011\u0010\u001a\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b<\u00109R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b=\u0010&R\u0015\u0010\u001c\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010+\u001a\u0004\b>\u0010*R\u0015\u0010\u001d\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010+\u001a\u0004\b?\u0010*R\u0011\u0010\u001e\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b@\u00109R'\u0010\u001f\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010 \u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\bA\u0010;¨\u0006`"}, d2 = {"Lcom/openminis/app/browser/BrowserActionInput;", "", "action", "Lcom/openminis/app/browser/BrowserAction;", ImagesContract.URL, "", "selector", "text", "coordinateX", "", "coordinateY", "direction", "Lcom/openminis/app/browser/ScrollDirection;", "amount", "script", "userAgent", "Lcom/openminis/app/browser/UserAgentProfile;", "userAgentRaw", "maxDepth", "tabId", "viewportWidth", "viewportHeight", "reset", "", "keywords", "", "fuzzy", "itemSelector", "scrollCount", "timeoutMs", "fullPage", "cookies", "", "<init>", "(Lcom/openminis/app/browser/BrowserAction;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/openminis/app/browser/ScrollDirection;Ljava/lang/Integer;Ljava/lang/String;Lcom/openminis/app/browser/UserAgentProfile;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;ZLjava/util/List;ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ZLjava/util/List;)V", "getAction", "()Lcom/openminis/app/browser/BrowserAction;", "getUrl", "()Ljava/lang/String;", "getSelector", "getText", "getCoordinateX", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCoordinateY", "getDirection", "()Lcom/openminis/app/browser/ScrollDirection;", "getAmount", "getScript", "getUserAgent", "()Lcom/openminis/app/browser/UserAgentProfile;", "getUserAgentRaw", "getMaxDepth", "getTabId", "getViewportWidth", "getViewportHeight", "getReset", "()Z", "getKeywords", "()Ljava/util/List;", "getFuzzy", "getItemSelector", "getScrollCount", "getTimeoutMs", "getFullPage", "getCookies", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "copy", "(Lcom/openminis/app/browser/BrowserAction;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/openminis/app/browser/ScrollDirection;Ljava/lang/Integer;Ljava/lang/String;Lcom/openminis/app/browser/UserAgentProfile;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;ZLjava/util/List;ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ZLjava/util/List;)Lcom/openminis/app/browser/BrowserActionInput;", "equals", "other", "hashCode", "toString", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BrowserActionInput {
    private final BrowserAction action;
    private final Integer amount;
    private final List<Map<String, Object>> cookies;
    private final Integer coordinateX;
    private final Integer coordinateY;
    private final ScrollDirection direction;
    private final boolean fullPage;
    private final boolean fuzzy;
    private final String itemSelector;
    private final List<String> keywords;
    private final Integer maxDepth;
    private final boolean reset;
    private final String script;
    private final Integer scrollCount;
    private final String selector;
    private final Integer tabId;
    private final String text;
    private final Integer timeoutMs;
    private final String url;
    private final UserAgentProfile userAgent;
    private final String userAgentRaw;
    private final Integer viewportHeight;
    private final Integer viewportWidth;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BrowserAction getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final UserAgentProfile getUserAgent() {
        return this.userAgent;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getUserAgentRaw() {
        return this.userAgentRaw;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Integer getMaxDepth() {
        return this.maxDepth;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Integer getTabId() {
        return this.tabId;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Integer getViewportWidth() {
        return this.viewportWidth;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Integer getViewportHeight() {
        return this.viewportHeight;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getReset() {
        return this.reset;
    }

    public final List<String> component17() {
        return this.keywords;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getFuzzy() {
        return this.fuzzy;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getItemSelector() {
        return this.itemSelector;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Integer getScrollCount() {
        return this.scrollCount;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Integer getTimeoutMs() {
        return this.timeoutMs;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final boolean getFullPage() {
        return this.fullPage;
    }

    public final List<Map<String, Object>> component23() {
        return this.cookies;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSelector() {
        return this.selector;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getCoordinateX() {
        return this.coordinateX;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getCoordinateY() {
        return this.coordinateY;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ScrollDirection getDirection() {
        return this.direction;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getScript() {
        return this.script;
    }

    public final BrowserActionInput copy(BrowserAction action, String url, String selector, String text, Integer coordinateX, Integer coordinateY, ScrollDirection direction, Integer amount, String script, UserAgentProfile userAgent, String userAgentRaw, Integer maxDepth, Integer tabId, Integer viewportWidth, Integer viewportHeight, boolean reset, List<String> keywords, boolean fuzzy, String itemSelector, Integer scrollCount, Integer timeoutMs, boolean fullPage, List<? extends Map<String, ? extends Object>> cookies) {
        Intrinsics.checkNotNullParameter(action, "action");
        return new BrowserActionInput(action, url, selector, text, coordinateX, coordinateY, direction, amount, script, userAgent, userAgentRaw, maxDepth, tabId, viewportWidth, viewportHeight, reset, keywords, fuzzy, itemSelector, scrollCount, timeoutMs, fullPage, cookies);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BrowserActionInput)) {
            return false;
        }
        BrowserActionInput browserActionInput = (BrowserActionInput) other;
        return this.action == browserActionInput.action && Intrinsics.areEqual(this.url, browserActionInput.url) && Intrinsics.areEqual(this.selector, browserActionInput.selector) && Intrinsics.areEqual(this.text, browserActionInput.text) && Intrinsics.areEqual(this.coordinateX, browserActionInput.coordinateX) && Intrinsics.areEqual(this.coordinateY, browserActionInput.coordinateY) && this.direction == browserActionInput.direction && Intrinsics.areEqual(this.amount, browserActionInput.amount) && Intrinsics.areEqual(this.script, browserActionInput.script) && this.userAgent == browserActionInput.userAgent && Intrinsics.areEqual(this.userAgentRaw, browserActionInput.userAgentRaw) && Intrinsics.areEqual(this.maxDepth, browserActionInput.maxDepth) && Intrinsics.areEqual(this.tabId, browserActionInput.tabId) && Intrinsics.areEqual(this.viewportWidth, browserActionInput.viewportWidth) && Intrinsics.areEqual(this.viewportHeight, browserActionInput.viewportHeight) && this.reset == browserActionInput.reset && Intrinsics.areEqual(this.keywords, browserActionInput.keywords) && this.fuzzy == browserActionInput.fuzzy && Intrinsics.areEqual(this.itemSelector, browserActionInput.itemSelector) && Intrinsics.areEqual(this.scrollCount, browserActionInput.scrollCount) && Intrinsics.areEqual(this.timeoutMs, browserActionInput.timeoutMs) && this.fullPage == browserActionInput.fullPage && Intrinsics.areEqual(this.cookies, browserActionInput.cookies);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((this.action.hashCode() * 31) + (this.url == null ? 0 : this.url.hashCode())) * 31) + (this.selector == null ? 0 : this.selector.hashCode())) * 31) + (this.text == null ? 0 : this.text.hashCode())) * 31) + (this.coordinateX == null ? 0 : this.coordinateX.hashCode())) * 31) + (this.coordinateY == null ? 0 : this.coordinateY.hashCode())) * 31) + (this.direction == null ? 0 : this.direction.hashCode())) * 31) + (this.amount == null ? 0 : this.amount.hashCode())) * 31) + (this.script == null ? 0 : this.script.hashCode())) * 31) + (this.userAgent == null ? 0 : this.userAgent.hashCode())) * 31) + (this.userAgentRaw == null ? 0 : this.userAgentRaw.hashCode())) * 31) + (this.maxDepth == null ? 0 : this.maxDepth.hashCode())) * 31) + (this.tabId == null ? 0 : this.tabId.hashCode())) * 31) + (this.viewportWidth == null ? 0 : this.viewportWidth.hashCode())) * 31) + (this.viewportHeight == null ? 0 : this.viewportHeight.hashCode())) * 31) + Boolean.hashCode(this.reset)) * 31) + (this.keywords == null ? 0 : this.keywords.hashCode())) * 31) + Boolean.hashCode(this.fuzzy)) * 31) + (this.itemSelector == null ? 0 : this.itemSelector.hashCode())) * 31) + (this.scrollCount == null ? 0 : this.scrollCount.hashCode())) * 31) + (this.timeoutMs == null ? 0 : this.timeoutMs.hashCode())) * 31) + Boolean.hashCode(this.fullPage)) * 31) + (this.cookies != null ? this.cookies.hashCode() : 0);
    }

    public String toString() {
        return "BrowserActionInput(action=" + this.action + ", url=" + this.url + ", selector=" + this.selector + ", text=" + this.text + ", coordinateX=" + this.coordinateX + ", coordinateY=" + this.coordinateY + ", direction=" + this.direction + ", amount=" + this.amount + ", script=" + this.script + ", userAgent=" + this.userAgent + ", userAgentRaw=" + this.userAgentRaw + ", maxDepth=" + this.maxDepth + ", tabId=" + this.tabId + ", viewportWidth=" + this.viewportWidth + ", viewportHeight=" + this.viewportHeight + ", reset=" + this.reset + ", keywords=" + this.keywords + ", fuzzy=" + this.fuzzy + ", itemSelector=" + this.itemSelector + ", scrollCount=" + this.scrollCount + ", timeoutMs=" + this.timeoutMs + ", fullPage=" + this.fullPage + ", cookies=" + this.cookies + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BrowserActionInput(BrowserAction action, String url, String selector, String text, Integer coordinateX, Integer coordinateY, ScrollDirection direction, Integer amount, String script, UserAgentProfile userAgent, String userAgentRaw, Integer maxDepth, Integer tabId, Integer viewportWidth, Integer viewportHeight, boolean reset, List<String> list, boolean fuzzy, String itemSelector, Integer scrollCount, Integer timeoutMs, boolean fullPage, List<? extends Map<String, ? extends Object>> list2) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.action = action;
        this.url = url;
        this.selector = selector;
        this.text = text;
        this.coordinateX = coordinateX;
        this.coordinateY = coordinateY;
        this.direction = direction;
        this.amount = amount;
        this.script = script;
        this.userAgent = userAgent;
        this.userAgentRaw = userAgentRaw;
        this.maxDepth = maxDepth;
        this.tabId = tabId;
        this.viewportWidth = viewportWidth;
        this.viewportHeight = viewportHeight;
        this.reset = reset;
        this.keywords = list;
        this.fuzzy = fuzzy;
        this.itemSelector = itemSelector;
        this.scrollCount = scrollCount;
        this.timeoutMs = timeoutMs;
        this.fullPage = fullPage;
        this.cookies = list2;
    }

    public /* synthetic */ BrowserActionInput(BrowserAction browserAction, String str, String str2, String str3, Integer num, Integer num2, ScrollDirection scrollDirection, Integer num3, String str4, UserAgentProfile userAgentProfile, String str5, Integer num4, Integer num5, Integer num6, Integer num7, boolean z, List list, boolean z2, String str6, Integer num8, Integer num9, boolean z3, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(browserAction, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : num, (i & 32) != 0 ? null : num2, (i & 64) != 0 ? null : scrollDirection, (i & 128) != 0 ? null : num3, (i & 256) != 0 ? null : str4, (i & 512) != 0 ? null : userAgentProfile, (i & 1024) != 0 ? null : str5, (i & 2048) != 0 ? null : num4, (i & 4096) != 0 ? null : num5, (i & 8192) != 0 ? null : num6, (i & 16384) != 0 ? null : num7, (i & 32768) != 0 ? false : z, (i & 65536) != 0 ? null : list, (i & 131072) != 0 ? false : z2, (i & 262144) != 0 ? null : str6, (i & 524288) != 0 ? null : num8, (i & 1048576) != 0 ? null : num9, (i & 2097152) == 0 ? z3 : false, (i & 4194304) == 0 ? list2 : null);
    }

    public final BrowserAction getAction() {
        return this.action;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getSelector() {
        return this.selector;
    }

    public final String getText() {
        return this.text;
    }

    public final Integer getCoordinateX() {
        return this.coordinateX;
    }

    public final Integer getCoordinateY() {
        return this.coordinateY;
    }

    public final ScrollDirection getDirection() {
        return this.direction;
    }

    public final Integer getAmount() {
        return this.amount;
    }

    public final String getScript() {
        return this.script;
    }

    public final UserAgentProfile getUserAgent() {
        return this.userAgent;
    }

    public final String getUserAgentRaw() {
        return this.userAgentRaw;
    }

    public final Integer getMaxDepth() {
        return this.maxDepth;
    }

    public final Integer getTabId() {
        return this.tabId;
    }

    public final Integer getViewportWidth() {
        return this.viewportWidth;
    }

    public final Integer getViewportHeight() {
        return this.viewportHeight;
    }

    public final boolean getReset() {
        return this.reset;
    }

    public final List<String> getKeywords() {
        return this.keywords;
    }

    public final boolean getFuzzy() {
        return this.fuzzy;
    }

    public final String getItemSelector() {
        return this.itemSelector;
    }

    public final Integer getScrollCount() {
        return this.scrollCount;
    }

    public final Integer getTimeoutMs() {
        return this.timeoutMs;
    }

    public final boolean getFullPage() {
        return this.fullPage;
    }

    public final List<Map<String, Object>> getCookies() {
        return this.cookies;
    }

    /* JADX INFO: compiled from: BrowserActionInput.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J&\u0010\b\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\fH\u0002¨\u0006\r"}, d2 = {"Lcom/openminis/app/browser/BrowserActionInput$Companion;", "", "<init>", "()V", "parse", "Lcom/openminis/app/browser/BrowserActionInput;", "json", "", "parseCookies", "", "", "obj", "Lorg/json/JSONObject;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final BrowserActionInput parse(String json) {
            List list;
            Intrinsics.checkNotNullParameter(json, "json");
            try {
                JSONObject obj = new JSONObject(json);
                String actionStr = obj.optString("action", "");
                BrowserAction.Companion companion = BrowserAction.INSTANCE;
                Intrinsics.checkNotNull(actionStr);
                BrowserAction action = companion.fromString(actionStr);
                if (action == null) {
                    return null;
                }
                String strOptString = obj.optString(ImagesContract.URL);
                boolean z = true;
                if (strOptString.length() == 0) {
                    strOptString = null;
                }
                String str = strOptString;
                String strOptString2 = obj.optString("selector");
                if (strOptString2.length() == 0) {
                    strOptString2 = null;
                }
                String str2 = strOptString2;
                String strOptString3 = obj.optString("text");
                if (strOptString3.length() == 0) {
                    strOptString3 = null;
                }
                String str3 = strOptString3;
                Integer numValueOf = obj.has("coordinate_x") ? Integer.valueOf(obj.optInt("coordinate_x")) : null;
                Integer numValueOf2 = obj.has("coordinate_y") ? Integer.valueOf(obj.optInt("coordinate_y")) : null;
                String strOptString4 = obj.optString("direction");
                if (strOptString4.length() == 0) {
                    strOptString4 = null;
                }
                String it = strOptString4;
                ScrollDirection scrollDirectionFromString = it != null ? ScrollDirection.INSTANCE.fromString(it) : null;
                Integer numValueOf3 = obj.has("amount") ? Integer.valueOf(obj.optInt("amount")) : null;
                String strOptString5 = obj.optString("script");
                if (strOptString5.length() == 0) {
                    strOptString5 = null;
                }
                String str4 = strOptString5;
                UserAgentProfile.Companion companion2 = UserAgentProfile.INSTANCE;
                String strOptString6 = obj.optString("user_agent");
                if (strOptString6.length() == 0) {
                    strOptString6 = null;
                }
                UserAgentProfile userAgentProfile = companion2.parse(strOptString6);
                String strOptString7 = obj.optString("user_agent");
                if (strOptString7.length() == 0) {
                    strOptString7 = null;
                }
                String str5 = strOptString7;
                Integer numValueOf4 = obj.has("max_depth") ? Integer.valueOf(obj.optInt("max_depth")) : null;
                Integer numValueOf5 = obj.has("tab_id") ? Integer.valueOf(obj.optInt("tab_id")) : null;
                Integer numValueOf6 = obj.has("viewport_width") ? Integer.valueOf(obj.optInt("viewport_width")) : null;
                Integer numValueOf7 = obj.has("viewport_height") ? Integer.valueOf(obj.optInt("viewport_height")) : null;
                boolean zOptBoolean = obj.optBoolean("reset", false);
                JSONArray arr = obj.optJSONArray("keywords");
                if (arr != null) {
                    Iterable $this$mapNotNull$iv = RangesKt.until(0, arr.length());
                    Collection destination$iv$iv = new ArrayList();
                    Iterator<Integer> it2 = $this$mapNotNull$iv.iterator();
                    while (it2.hasNext()) {
                        int element$iv$iv$iv = ((IntIterator) it2).nextInt();
                        String p0 = arr.optString(element$iv$iv$iv);
                        if (StringsKt.isBlank(p0)) {
                            p0 = null;
                        }
                        if (p0 != null) {
                            destination$iv$iv.add(p0);
                        }
                    }
                    List it3 = (List) destination$iv$iv;
                    if (it3.isEmpty()) {
                        it3 = null;
                    }
                    list = it3;
                } else {
                    list = null;
                }
                boolean zOptBoolean2 = obj.optBoolean("fuzzy", false);
                String strOptString8 = obj.optString("item_selector");
                if (strOptString8.length() != 0) {
                    z = false;
                }
                if (z) {
                    strOptString8 = null;
                }
                try {
                    return new BrowserActionInput(action, str, str2, str3, numValueOf, numValueOf2, scrollDirectionFromString, numValueOf3, str4, userAgentProfile, str5, numValueOf4, numValueOf5, numValueOf6, numValueOf7, zOptBoolean, list, zOptBoolean2, strOptString8, obj.has("scroll_count") ? Integer.valueOf(obj.optInt("scroll_count")) : null, obj.has("timeout") ? Integer.valueOf(obj.optInt("timeout")) : null, obj.optBoolean("full_page", false), parseCookies(obj));
                } catch (Exception e) {
                }
            } catch (Exception e2) {
            }
            return null;
        }

        private final List<Map<String, Object>> parseCookies(JSONObject obj) {
            Iterable $this$mapNotNull$iv;
            LinkedHashMap linkedHashMap;
            Object objM13175constructorimpl;
            JSONArray jSONArrayOptJSONArray = obj.optJSONArray("cookies");
            if (jSONArrayOptJSONArray == null) {
                String it = obj.optString("cookies");
                Intrinsics.checkNotNull(it);
                if (StringsKt.isBlank(it)) {
                    it = null;
                }
                if (it != null) {
                    String it2 = it;
                    Companion companion = BrowserActionInput.INSTANCE;
                    try {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(new JSONArray(it2));
                    } catch (Throwable th) {
                        Result.Companion companion3 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = null;
                    }
                    jSONArrayOptJSONArray = (JSONArray) objM13175constructorimpl;
                } else {
                    jSONArrayOptJSONArray = null;
                }
            }
            JSONArray arr = jSONArrayOptJSONArray;
            if (arr == null) {
                return null;
            }
            Iterable $this$mapNotNull$iv2 = RangesKt.until(0, arr.length());
            Collection destination$iv$iv = new ArrayList();
            Iterator<Integer> it3 = $this$mapNotNull$iv2.iterator();
            while (it3.hasNext()) {
                int element$iv$iv$iv = ((IntIterator) it3).nextInt();
                JSONObject co = arr.optJSONObject(element$iv$iv$iv);
                if (co != null) {
                    Iterator<String> itKeys = co.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    Sequence $this$associateWith$iv = SequencesKt.asSequence(itKeys);
                    int $i$f$associateWith = 0;
                    LinkedHashMap result$iv = new LinkedHashMap();
                    for (Object element$iv$iv : $this$associateWith$iv) {
                        Sequence $this$associateWith$iv2 = $this$associateWith$iv;
                        Iterable $this$mapNotNull$iv3 = $this$mapNotNull$iv2;
                        String k = (String) element$iv$iv;
                        result$iv.put(element$iv$iv, co.get(k));
                        $this$associateWith$iv = $this$associateWith$iv2;
                        $this$mapNotNull$iv2 = $this$mapNotNull$iv3;
                        $i$f$associateWith = $i$f$associateWith;
                    }
                    $this$mapNotNull$iv = $this$mapNotNull$iv2;
                    linkedHashMap = result$iv;
                } else {
                    $this$mapNotNull$iv = $this$mapNotNull$iv2;
                    linkedHashMap = null;
                }
                if (linkedHashMap != null) {
                    destination$iv$iv.add(linkedHashMap);
                }
                arr = arr;
                $this$mapNotNull$iv2 = $this$mapNotNull$iv;
            }
            List it4 = (List) destination$iv$iv;
            if (it4.isEmpty()) {
                return null;
            }
            return it4;
        }
    }
}
