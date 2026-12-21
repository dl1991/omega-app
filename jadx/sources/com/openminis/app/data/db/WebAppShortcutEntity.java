package com.openminis.app.data.db;

import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebAppShortcutEntity.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006*"}, d2 = {"Lcom/openminis/app/data/db/WebAppShortcutEntity;", "", "id", "", "htmlPath", "pathScope", "scopeContext", ChatSearchUnits.TITLE, "iconRef", "iconCachePath", "createdAt", "", "sourceSessionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "getId", "()Ljava/lang/String;", "getHtmlPath", "getPathScope", "getScopeContext", "getTitle", "getIconRef", "getIconCachePath", "getCreatedAt", "()J", "getSourceSessionId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class WebAppShortcutEntity {
    public static final int $stable = 0;
    private final long createdAt;
    private final String htmlPath;
    private final String iconCachePath;
    private final String iconRef;
    private final String id;
    private final String pathScope;
    private final String scopeContext;
    private final String sourceSessionId;
    private final String title;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHtmlPath() {
        return this.htmlPath;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPathScope() {
        return this.pathScope;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getScopeContext() {
        return this.scopeContext;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIconRef() {
        return this.iconRef;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getIconCachePath() {
        return this.iconCachePath;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSourceSessionId() {
        return this.sourceSessionId;
    }

    public final WebAppShortcutEntity copy(String id, String htmlPath, String pathScope, String scopeContext, String title, String iconRef, String iconCachePath, long createdAt, String sourceSessionId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(htmlPath, "htmlPath");
        Intrinsics.checkNotNullParameter(pathScope, "pathScope");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(iconRef, "iconRef");
        return new WebAppShortcutEntity(id, htmlPath, pathScope, scopeContext, title, iconRef, iconCachePath, createdAt, sourceSessionId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebAppShortcutEntity)) {
            return false;
        }
        WebAppShortcutEntity webAppShortcutEntity = (WebAppShortcutEntity) other;
        return Intrinsics.areEqual(this.id, webAppShortcutEntity.id) && Intrinsics.areEqual(this.htmlPath, webAppShortcutEntity.htmlPath) && Intrinsics.areEqual(this.pathScope, webAppShortcutEntity.pathScope) && Intrinsics.areEqual(this.scopeContext, webAppShortcutEntity.scopeContext) && Intrinsics.areEqual(this.title, webAppShortcutEntity.title) && Intrinsics.areEqual(this.iconRef, webAppShortcutEntity.iconRef) && Intrinsics.areEqual(this.iconCachePath, webAppShortcutEntity.iconCachePath) && this.createdAt == webAppShortcutEntity.createdAt && Intrinsics.areEqual(this.sourceSessionId, webAppShortcutEntity.sourceSessionId);
    }

    public int hashCode() {
        return (((((((((((((((this.id.hashCode() * 31) + this.htmlPath.hashCode()) * 31) + this.pathScope.hashCode()) * 31) + (this.scopeContext == null ? 0 : this.scopeContext.hashCode())) * 31) + this.title.hashCode()) * 31) + this.iconRef.hashCode()) * 31) + (this.iconCachePath == null ? 0 : this.iconCachePath.hashCode())) * 31) + Long.hashCode(this.createdAt)) * 31) + (this.sourceSessionId != null ? this.sourceSessionId.hashCode() : 0);
    }

    public String toString() {
        return "WebAppShortcutEntity(id=" + this.id + ", htmlPath=" + this.htmlPath + ", pathScope=" + this.pathScope + ", scopeContext=" + this.scopeContext + ", title=" + this.title + ", iconRef=" + this.iconRef + ", iconCachePath=" + this.iconCachePath + ", createdAt=" + this.createdAt + ", sourceSessionId=" + this.sourceSessionId + ")";
    }

    public WebAppShortcutEntity(String id, String htmlPath, String pathScope, String scopeContext, String title, String iconRef, String iconCachePath, long createdAt, String sourceSessionId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(htmlPath, "htmlPath");
        Intrinsics.checkNotNullParameter(pathScope, "pathScope");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(iconRef, "iconRef");
        this.id = id;
        this.htmlPath = htmlPath;
        this.pathScope = pathScope;
        this.scopeContext = scopeContext;
        this.title = title;
        this.iconRef = iconRef;
        this.iconCachePath = iconCachePath;
        this.createdAt = createdAt;
        this.sourceSessionId = sourceSessionId;
    }

    public final String getId() {
        return this.id;
    }

    public final String getHtmlPath() {
        return this.htmlPath;
    }

    public final String getPathScope() {
        return this.pathScope;
    }

    public final String getScopeContext() {
        return this.scopeContext;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getIconRef() {
        return this.iconRef;
    }

    public final String getIconCachePath() {
        return this.iconCachePath;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final String getSourceSessionId() {
        return this.sourceSessionId;
    }
}
