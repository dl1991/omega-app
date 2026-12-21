package com.mibot.core.cap.web;

import com.mibot.core.uistate.ScreenCheck;
import com.mibot.core.uistate.ScreenFacts;
import io.opentelemetry.proto.trace.v1.SpanFlags;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: PageDigest.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes7.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001:\u0006GHIJKLB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00172\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u001aJ\u0016\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020)J\u0010\u0010*\u001a\u00020\u00182\u0006\u0010+\u001a\u00020,H\u0002J=\u0010-\u001a\u0010\u0012\u0004\u0012\u00020/\u0012\u0006\u0012\u0004\u0018\u00010\u00180.2\u0006\u00100\u001a\u00020\u00052\u0006\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u0001042\b\u00105\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u00106J\u0018\u00107\u001a\u0004\u0018\u00010\u00182\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00180\u001aH\u0002J\u000e\u00109\u001a\u00020\b2\u0006\u00101\u001a\u000202J'\u0010:\u001a\u00020;2\u0006\u0010'\u001a\u00020\u001f2\b\u00105\u001a\u0004\u0018\u00010\u00052\b\u0010<\u001a\u0004\u0018\u00010\u0018¢\u0006\u0002\u0010=J\u000e\u0010>\u001a\u00020\b2\u0006\u00101\u001a\u000202J\u001e\u0010?\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00180.2\u0006\u00101\u001a\u000202J/\u0010C\u001a\u00020D2\u0006\u0010'\u001a\u00020\u001f2\u0006\u0010E\u001a\u00020&2\b\u00103\u001a\u0004\u0018\u0001042\b\u00105\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010FR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001b\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00180\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00180\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006M"}, d2 = {"Lcom/mibot/core/cap/web/PageDigest;", "", "<init>", "()V", "THIN_CHARS", "", "CANDIDATE_MIN_LINKS", "CANDIDATE_LINK_SHARE", "", "LINK_LIST_SHARE", "REPEATED_LINK_SHARE", "MIN_REPEAT", "LANDMARK_LINK_SHARE", "DOMINANT_SHARE", "MIN_LEFT_SHARE", "PICTURE_SHARE", "PICTURE_MAX_CHARS", "MIN_PICTURE_PX", "SIGN_IN_BOX_SHARE", "COVER_GRID", "PREVIEW_ITEMS", "PREVIEW_CHARS", "LANDMARKS", "", "", "SIGN_IN_WORDS", "", "scriptOptions", "getScriptOptions", "()Ljava/lang/String;", "parse", "Lcom/mibot/core/cap/web/PageDigest$Digest;", "o", "Lkotlinx/serialization/json/JsonObject;", "foldSet", "parts", "Lcom/mibot/core/cap/web/PageDigest$Part;", "render", "Lcom/mibot/core/cap/web/PageDigest$Rendered;", "d", "unfold", "", "collapsed", "g", "Lcom/mibot/core/cap/web/PageDigest$Part$Group;", "verdict", "Lkotlin/Pair;", "Lcom/mibot/core/cap/web/ReadVerdict;", "chars", "s", "Lcom/mibot/core/cap/web/PageDigest$Signals;", "check", "Lcom/mibot/core/uistate/ScreenCheck;", "httpStatus", "(ILcom/mibot/core/cap/web/PageDigest$Signals;Lcom/mibot/core/uistate/ScreenCheck;Ljava/lang/Integer;)Lkotlin/Pair;", "signInCue", "texts", "pictureShare", "barrierFacts", "Lcom/mibot/core/cap/web/WebFacts;", "host", "(Lcom/mibot/core/cap/web/PageDigest$Digest;Ljava/lang/Integer;Ljava/lang/String;)Lcom/mibot/core/cap/web/WebFacts;", "density", "dates", "PUBLISHED_HINTS", "UPDATED_HINTS", "PLAIN_DATE_KEYS", "quality", "Lcom/mibot/core/cap/web/ReadQuality;", "r", "(Lcom/mibot/core/cap/web/PageDigest$Digest;Lcom/mibot/core/cap/web/PageDigest$Rendered;Lcom/mibot/core/uistate/ScreenCheck;Ljava/lang/Integer;)Lcom/mibot/core/cap/web/ReadQuality;", "Link", "Part", "Box", "Signals", "Digest", "Rendered", "core"}, k = 1, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
public final class PageDigest {
    public static final double CANDIDATE_LINK_SHARE = 0.5d;
    public static final int CANDIDATE_MIN_LINKS = 5;
    private static final int COVER_GRID = 64;
    public static final double DOMINANT_SHARE = 0.4d;
    public static final double LANDMARK_LINK_SHARE = 0.3d;
    public static final double LINK_LIST_SHARE = 0.7d;
    public static final double MIN_LEFT_SHARE = 0.1d;
    public static final int MIN_PICTURE_PX = 48;
    public static final int MIN_REPEAT = 5;
    public static final int PICTURE_MAX_CHARS = 800;
    public static final double PICTURE_SHARE = 0.5d;
    private static final int PREVIEW_CHARS = 120;
    private static final int PREVIEW_ITEMS = 6;
    public static final double REPEATED_LINK_SHARE = 0.5d;
    public static final double SIGN_IN_BOX_SHARE = 0.5d;
    public static final int THIN_CHARS = 200;
    public static final PageDigest INSTANCE = new PageDigest();
    private static final Set<String> LANDMARKS = SetsKt.setOf(new String[]{"navigation", "footer", "complementary"});
    private static final List<String> SIGN_IN_WORDS = CollectionsKt.listOf(new String[]{"登录", "登入", "登陆", "signin", "login", "logon", "账号", "帐号", "密码", "password"});
    private static final List<String> PUBLISHED_HINTS = CollectionsKt.listOf(new String[]{"published", "datecreated", "issued", "created", "pubdate", "publishdate", "publish_date"});
    private static final List<String> UPDATED_HINTS = CollectionsKt.listOf(new String[]{"modified", "updated", "lastmod", "revised"});
    private static final Set<String> PLAIN_DATE_KEYS = SetsKt.setOf(new String[]{"meta:date", "meta:dc.date"});

    private PageDigest() {
    }

    public final String getScriptOptions() {
        return "{\"minLinks\":5,\"linkShare\":0.5}";
    }

    /* JADX INFO: compiled from: PageDigest.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/mibot/core/cap/web/PageDigest$Link;", "", "text", "", "url", "group", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getText", "()Ljava/lang/String;", "getUrl", "getGroup", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "core"}, k = 1, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
    public static final /* data */ class Link {
        private final int group;
        private final String text;
        private final String url;

        public static /* synthetic */ Link copy$default(Link link, String str, String str2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = link.text;
            }
            if ((i2 & 2) != 0) {
                str2 = link.url;
            }
            if ((i2 & 4) != 0) {
                i = link.group;
            }
            return link.copy(str, str2, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getGroup() {
            return this.group;
        }

        public final Link copy(String text, String url, int group) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(url, "url");
            return new Link(text, url, group);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Link)) {
                return false;
            }
            Link link = (Link) other;
            return Intrinsics.areEqual(this.text, link.text) && Intrinsics.areEqual(this.url, link.url) && this.group == link.group;
        }

        public int hashCode() {
            return (((this.text.hashCode() * 31) + this.url.hashCode()) * 31) + Integer.hashCode(this.group);
        }

        public String toString() {
            return "Link(text=" + this.text + ", url=" + this.url + ", group=" + this.group + ")";
        }

        public Link(String text, String url, int group) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(url, "url");
            this.text = text;
            this.url = url;
            this.group = group;
        }

        public final int getGroup() {
            return this.group;
        }

        public final String getText() {
            return this.text;
        }

        public final String getUrl() {
            return this.url;
        }
    }

    /* JADX INFO: compiled from: PageDigest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/mibot/core/cap/web/PageDigest$Part;", "", "Line", "Group", "Lcom/mibot/core/cap/web/PageDigest$Part$Group;", "Lcom/mibot/core/cap/web/PageDigest$Part$Line;", "core"}, k = 1, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
    public interface Part {

        /* JADX INFO: compiled from: PageDigest.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/cap/web/PageDigest$Part$Line;", "Lcom/mibot/core/cap/web/PageDigest$Part;", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "core"}, k = 1, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
        public static final /* data */ class Line implements Part {
            private final String text;

            public static /* synthetic */ Line copy$default(Line line, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = line.text;
                }
                return line.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getText() {
                return this.text;
            }

            public final Line copy(String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                return new Line(text);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Line) && Intrinsics.areEqual(this.text, ((Line) other).text);
            }

            public int hashCode() {
                return this.text.hashCode();
            }

            public String toString() {
                return "Line(text=" + this.text + ")";
            }

            public Line(String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                this.text = text;
            }

            public final String getText() {
                return this.text;
            }
        }

        /* JADX INFO: compiled from: PageDigest.kt */
        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003JU\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\bHÆ\u0001J\u0013\u0010(\u001a\u00020\u00192\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020\bHÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0018\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006-"}, d2 = {"Lcom/mibot/core/cap/web/PageDigest$Part$Group;", "Lcom/mibot/core/cap/web/PageDigest$Part;", "kind", "", "label", "lines", "", "chars", "", "linkChars", "repeat", "links", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;IIII)V", "getKind", "()Ljava/lang/String;", "getLabel", "getLines", "()Ljava/util/List;", "getChars", "()I", "getLinkChars", "getRepeat", "getLinks", "landmark", "", "getLandmark", "()Z", "linkShare", "", "getLinkShare", "()D", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "toString", "core"}, k = 1, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
        public static final /* data */ class Group implements Part {
            private final int chars;
            private final String kind;
            private final String label;
            private final List<String> lines;
            private final int linkChars;
            private final int links;
            private final int repeat;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Group copy$default(Group group, String str, String str2, List list, int i, int i2, int i3, int i4, int i5, Object obj) {
                if ((i5 & 1) != 0) {
                    str = group.kind;
                }
                if ((i5 & 2) != 0) {
                    str2 = group.label;
                }
                String str3 = str2;
                if ((i5 & 4) != 0) {
                    list = group.lines;
                }
                List list2 = list;
                if ((i5 & 8) != 0) {
                    i = group.chars;
                }
                int i6 = i;
                if ((i5 & 16) != 0) {
                    i2 = group.linkChars;
                }
                int i7 = i2;
                if ((i5 & 32) != 0) {
                    i3 = group.repeat;
                }
                int i8 = i3;
                if ((i5 & PageDigest.COVER_GRID) != 0) {
                    i4 = group.links;
                }
                return group.copy(str, str3, list2, i6, i7, i8, i4);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getKind() {
                return this.kind;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getLabel() {
                return this.label;
            }

            public final List<String> component3() {
                return this.lines;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final int getChars() {
                return this.chars;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final int getLinkChars() {
                return this.linkChars;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final int getRepeat() {
                return this.repeat;
            }

            /* JADX INFO: renamed from: component7, reason: from getter */
            public final int getLinks() {
                return this.links;
            }

            public final Group copy(String kind, String label, List<String> lines, int chars, int linkChars, int repeat, int links) {
                Intrinsics.checkNotNullParameter(kind, "kind");
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(lines, "lines");
                return new Group(kind, label, lines, chars, linkChars, repeat, links);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Group)) {
                    return false;
                }
                Group group = (Group) other;
                return Intrinsics.areEqual(this.kind, group.kind) && Intrinsics.areEqual(this.label, group.label) && Intrinsics.areEqual(this.lines, group.lines) && this.chars == group.chars && this.linkChars == group.linkChars && this.repeat == group.repeat && this.links == group.links;
            }

            public int hashCode() {
                return (((((((((((this.kind.hashCode() * 31) + this.label.hashCode()) * 31) + this.lines.hashCode()) * 31) + Integer.hashCode(this.chars)) * 31) + Integer.hashCode(this.linkChars)) * 31) + Integer.hashCode(this.repeat)) * 31) + Integer.hashCode(this.links);
            }

            public String toString() {
                return "Group(kind=" + this.kind + ", label=" + this.label + ", lines=" + this.lines + ", chars=" + this.chars + ", linkChars=" + this.linkChars + ", repeat=" + this.repeat + ", links=" + this.links + ")";
            }

            public Group(String kind, String label, List<String> list, int chars, int linkChars, int repeat, int links) {
                Intrinsics.checkNotNullParameter(kind, "kind");
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(list, "lines");
                this.kind = kind;
                this.label = label;
                this.lines = list;
                this.chars = chars;
                this.linkChars = linkChars;
                this.repeat = repeat;
                this.links = links;
            }

            public final String getKind() {
                return this.kind;
            }

            public final String getLabel() {
                return this.label;
            }

            public final List<String> getLines() {
                return this.lines;
            }

            public final int getChars() {
                return this.chars;
            }

            public final int getLinkChars() {
                return this.linkChars;
            }

            public final int getLinks() {
                return this.links;
            }

            public final int getRepeat() {
                return this.repeat;
            }

            public final boolean getLandmark() {
                return PageDigest.LANDMARKS.contains(this.kind);
            }

            public final double getLinkShare() {
                if (this.chars > 0) {
                    return ((double) this.linkChars) / ((double) this.chars);
                }
                return 0.0d;
            }
        }
    }

    /* JADX INFO: compiled from: PageDigest.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/mibot/core/cap/web/PageDigest$Box;", "", "x", "", "y", "w", "h", "<init>", "(IIII)V", "getX", "()I", "getY", "getW", "getH", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "core"}, k = 1, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
    public static final /* data */ class Box {
        private final int h;
        private final int w;
        private final int x;
        private final int y;

        public static /* synthetic */ Box copy$default(Box box, int i, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i = box.x;
            }
            if ((i5 & 2) != 0) {
                i2 = box.y;
            }
            if ((i5 & 4) != 0) {
                i3 = box.w;
            }
            if ((i5 & 8) != 0) {
                i4 = box.h;
            }
            return box.copy(i, i2, i3, i4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getX() {
            return this.x;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getY() {
            return this.y;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getW() {
            return this.w;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getH() {
            return this.h;
        }

        public final Box copy(int x, int y, int w, int h) {
            return new Box(x, y, w, h);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Box)) {
                return false;
            }
            Box box = (Box) other;
            return this.x == box.x && this.y == box.y && this.w == box.w && this.h == box.h;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.x) * 31) + Integer.hashCode(this.y)) * 31) + Integer.hashCode(this.w)) * 31) + Integer.hashCode(this.h);
        }

        public String toString() {
            return "Box(x=" + this.x + ", y=" + this.y + ", w=" + this.w + ", h=" + this.h + ")";
        }

        public Box(int x, int y, int w, int h) {
            this.x = x;
            this.y = y;
            this.w = w;
            this.h = h;
        }

        public final int getH() {
            return this.h;
        }

        public final int getW() {
            return this.w;
        }

        public final int getX() {
            return this.x;
        }

        public final int getY() {
            return this.y;
        }
    }

    /* JADX INFO: compiled from: PageDigest.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u009f\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0007\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\u001a\b\u0002\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00120\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\r0\u0007HÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u001b\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00120\u0007HÆ\u0003J¡\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00072\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\u001a\b\u0002\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00120\u0007HÆ\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\u0003HÖ\u0001J\t\u00103\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R#\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00120\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001a¨\u00064"}, d2 = {"Lcom/mibot/core/cap/web/PageDigest$Signals;", "", "passwordFields", "", "signInBoxShare", "", "signInText", "", "", "prominent", "regionW", "regionH", "pictures", "Lcom/mibot/core/cap/web/PageDigest$Box;", "frames", "textChars", "linkChars", "dates", "Lkotlin/Pair;", "<init>", "(IDLjava/util/List;Ljava/util/List;IILjava/util/List;Ljava/util/List;IILjava/util/List;)V", "getPasswordFields", "()I", "getSignInBoxShare", "()D", "getSignInText", "()Ljava/util/List;", "getProminent", "getRegionW", "getRegionH", "getPictures", "getFrames", "getTextChars", "getLinkChars", "getDates", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "toString", "core"}, k = 1, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
    public static final /* data */ class Signals {
        private final List<Pair<String, String>> dates;
        private final List<String> frames;
        private final int linkChars;
        private final int passwordFields;
        private final List<Box> pictures;
        private final List<String> prominent;
        private final int regionH;
        private final int regionW;
        private final double signInBoxShare;
        private final List<String> signInText;
        private final int textChars;

        public Signals() {
            this(0, 0.0d, null, null, 0, 0, null, null, 0, 0, null, 2047, null);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getPasswordFields() {
            return this.passwordFields;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final int getLinkChars() {
            return this.linkChars;
        }

        public final List<Pair<String, String>> component11() {
            return this.dates;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final double getSignInBoxShare() {
            return this.signInBoxShare;
        }

        public final List<String> component3() {
            return this.signInText;
        }

        public final List<String> component4() {
            return this.prominent;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getRegionW() {
            return this.regionW;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getRegionH() {
            return this.regionH;
        }

        public final List<Box> component7() {
            return this.pictures;
        }

        public final List<String> component8() {
            return this.frames;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final int getTextChars() {
            return this.textChars;
        }

        public final Signals copy(int passwordFields, double signInBoxShare, List<String> signInText, List<String> prominent, int regionW, int regionH, List<Box> pictures, List<String> frames, int textChars, int linkChars, List<Pair<String, String>> dates) {
            Intrinsics.checkNotNullParameter(signInText, "signInText");
            Intrinsics.checkNotNullParameter(prominent, "prominent");
            Intrinsics.checkNotNullParameter(pictures, "pictures");
            Intrinsics.checkNotNullParameter(frames, "frames");
            Intrinsics.checkNotNullParameter(dates, "dates");
            return new Signals(passwordFields, signInBoxShare, signInText, prominent, regionW, regionH, pictures, frames, textChars, linkChars, dates);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Signals)) {
                return false;
            }
            Signals signals = (Signals) other;
            return this.passwordFields == signals.passwordFields && Double.compare(this.signInBoxShare, signals.signInBoxShare) == 0 && Intrinsics.areEqual(this.signInText, signals.signInText) && Intrinsics.areEqual(this.prominent, signals.prominent) && this.regionW == signals.regionW && this.regionH == signals.regionH && Intrinsics.areEqual(this.pictures, signals.pictures) && Intrinsics.areEqual(this.frames, signals.frames) && this.textChars == signals.textChars && this.linkChars == signals.linkChars && Intrinsics.areEqual(this.dates, signals.dates);
        }

        public int hashCode() {
            return (((((((((((((((((((Integer.hashCode(this.passwordFields) * 31) + Double.hashCode(this.signInBoxShare)) * 31) + this.signInText.hashCode()) * 31) + this.prominent.hashCode()) * 31) + Integer.hashCode(this.regionW)) * 31) + Integer.hashCode(this.regionH)) * 31) + this.pictures.hashCode()) * 31) + this.frames.hashCode()) * 31) + Integer.hashCode(this.textChars)) * 31) + Integer.hashCode(this.linkChars)) * 31) + this.dates.hashCode();
        }

        public String toString() {
            return "Signals(passwordFields=" + this.passwordFields + ", signInBoxShare=" + this.signInBoxShare + ", signInText=" + this.signInText + ", prominent=" + this.prominent + ", regionW=" + this.regionW + ", regionH=" + this.regionH + ", pictures=" + this.pictures + ", frames=" + this.frames + ", textChars=" + this.textChars + ", linkChars=" + this.linkChars + ", dates=" + this.dates + ")";
        }

        public Signals(int passwordFields, double signInBoxShare, List<String> list, List<String> list2, int regionW, int regionH, List<Box> list3, List<String> list4, int textChars, int linkChars, List<Pair<String, String>> list5) {
            Intrinsics.checkNotNullParameter(list, "signInText");
            Intrinsics.checkNotNullParameter(list2, "prominent");
            Intrinsics.checkNotNullParameter(list3, "pictures");
            Intrinsics.checkNotNullParameter(list4, "frames");
            Intrinsics.checkNotNullParameter(list5, "dates");
            this.passwordFields = passwordFields;
            this.signInBoxShare = signInBoxShare;
            this.signInText = list;
            this.prominent = list2;
            this.regionW = regionW;
            this.regionH = regionH;
            this.pictures = list3;
            this.frames = list4;
            this.textChars = textChars;
            this.linkChars = linkChars;
            this.dates = list5;
        }

        public /* synthetic */ Signals(int i, double d, List list, List list2, int i2, int i3, List list3, List list4, int i4, int i5, List list5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
            this((i6 & 1) != 0 ? 0 : i, (i6 & 2) != 0 ? 0.0d : d, (i6 & 4) != 0 ? CollectionsKt.emptyList() : list, (i6 & 8) != 0 ? CollectionsKt.emptyList() : list2, (i6 & 16) != 0 ? 0 : i2, (i6 & 32) != 0 ? 0 : i3, (i6 & PageDigest.COVER_GRID) != 0 ? CollectionsKt.emptyList() : list3, (i6 & 128) != 0 ? CollectionsKt.emptyList() : list4, (i6 & SpanFlags.SPAN_FLAGS_CONTEXT_HAS_IS_REMOTE_MASK_VALUE) != 0 ? 0 : i4, (i6 & SpanFlags.SPAN_FLAGS_CONTEXT_IS_REMOTE_MASK_VALUE) == 0 ? i5 : 0, (i6 & 1024) != 0 ? CollectionsKt.emptyList() : list5);
        }

        public final int getPasswordFields() {
            return this.passwordFields;
        }

        public final double getSignInBoxShare() {
            return this.signInBoxShare;
        }

        public final List<String> getSignInText() {
            return this.signInText;
        }

        public final List<String> getProminent() {
            return this.prominent;
        }

        public final int getRegionW() {
            return this.regionW;
        }

        public final int getRegionH() {
            return this.regionH;
        }

        public final List<Box> getPictures() {
            return this.pictures;
        }

        public final List<String> getFrames() {
            return this.frames;
        }

        public final int getTextChars() {
            return this.textChars;
        }

        public final int getLinkChars() {
            return this.linkChars;
        }

        public final List<Pair<String, String>> getDates() {
            return this.dates;
        }
    }

    /* JADX INFO: compiled from: PageDigest.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00060\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0006\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f0\u0006\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00060\u0006HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\u0006HÆ\u0003J\u001b\u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f0\u0006HÆ\u0003J\t\u0010!\u001a\u00020\u000eHÆ\u0003Jy\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00060\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\u001a\b\u0002\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f0\u00062\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00060\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R#\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006)"}, d2 = {"Lcom/mibot/core/cap/web/PageDigest$Digest;", "", "url", "", "title", "dialogs", "", "parts", "Lcom/mibot/core/cap/web/PageDigest$Part;", "links", "Lcom/mibot/core/cap/web/PageDigest$Link;", "images", "Lkotlin/Pair;", "signals", "Lcom/mibot/core/cap/web/PageDigest$Signals;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/mibot/core/cap/web/PageDigest$Signals;)V", "getUrl", "()Ljava/lang/String;", "getTitle", "getDialogs", "()Ljava/util/List;", "getParts", "getLinks", "getImages", "getSignals", "()Lcom/mibot/core/cap/web/PageDigest$Signals;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "core"}, k = 1, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
    public static final /* data */ class Digest {
        private final List<List<String>> dialogs;
        private final List<Pair<String, String>> images;
        private final List<Link> links;
        private final List<Part> parts;
        private final Signals signals;
        private final String title;
        private final String url;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Digest copy$default(Digest digest, String str, String str2, List list, List list2, List list3, List list4, Signals signals, int i, Object obj) {
            if ((i & 1) != 0) {
                str = digest.url;
            }
            if ((i & 2) != 0) {
                str2 = digest.title;
            }
            String str3 = str2;
            if ((i & 4) != 0) {
                list = digest.dialogs;
            }
            List list5 = list;
            if ((i & 8) != 0) {
                list2 = digest.parts;
            }
            List list6 = list2;
            if ((i & 16) != 0) {
                list3 = digest.links;
            }
            List list7 = list3;
            if ((i & 32) != 0) {
                list4 = digest.images;
            }
            List list8 = list4;
            if ((i & PageDigest.COVER_GRID) != 0) {
                signals = digest.signals;
            }
            return digest.copy(str, str3, list5, list6, list7, list8, signals);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public final List<List<String>> component3() {
            return this.dialogs;
        }

        public final List<Part> component4() {
            return this.parts;
        }

        public final List<Link> component5() {
            return this.links;
        }

        public final List<Pair<String, String>> component6() {
            return this.images;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Signals getSignals() {
            return this.signals;
        }

        public final Digest copy(String url, String title, List<? extends List<String>> dialogs, List<? extends Part> parts, List<Link> links, List<Pair<String, String>> images, Signals signals) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(dialogs, "dialogs");
            Intrinsics.checkNotNullParameter(parts, "parts");
            Intrinsics.checkNotNullParameter(links, "links");
            Intrinsics.checkNotNullParameter(images, "images");
            Intrinsics.checkNotNullParameter(signals, "signals");
            return new Digest(url, title, dialogs, parts, links, images, signals);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Digest)) {
                return false;
            }
            Digest digest = (Digest) other;
            return Intrinsics.areEqual(this.url, digest.url) && Intrinsics.areEqual(this.title, digest.title) && Intrinsics.areEqual(this.dialogs, digest.dialogs) && Intrinsics.areEqual(this.parts, digest.parts) && Intrinsics.areEqual(this.links, digest.links) && Intrinsics.areEqual(this.images, digest.images) && Intrinsics.areEqual(this.signals, digest.signals);
        }

        public int hashCode() {
            return (((((((((((this.url.hashCode() * 31) + this.title.hashCode()) * 31) + this.dialogs.hashCode()) * 31) + this.parts.hashCode()) * 31) + this.links.hashCode()) * 31) + this.images.hashCode()) * 31) + this.signals.hashCode();
        }

        public String toString() {
            return "Digest(url=" + this.url + ", title=" + this.title + ", dialogs=" + this.dialogs + ", parts=" + this.parts + ", links=" + this.links + ", images=" + this.images + ", signals=" + this.signals + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Digest(String url, String title, List<? extends List<String>> list, List<? extends Part> list2, List<Link> list3, List<Pair<String, String>> list4, Signals signals) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(list, "dialogs");
            Intrinsics.checkNotNullParameter(list2, "parts");
            Intrinsics.checkNotNullParameter(list3, "links");
            Intrinsics.checkNotNullParameter(list4, "images");
            Intrinsics.checkNotNullParameter(signals, "signals");
            this.url = url;
            this.title = title;
            this.dialogs = list;
            this.parts = list2;
            this.links = list3;
            this.images = list4;
            this.signals = signals;
        }

        public final String getUrl() {
            return this.url;
        }

        public final String getTitle() {
            return this.title;
        }

        public final List<List<String>> getDialogs() {
            return this.dialogs;
        }

        public final List<Part> getParts() {
            return this.parts;
        }

        public final List<Link> getLinks() {
            return this.links;
        }

        public final List<Pair<String, String>> getImages() {
            return this.images;
        }

        public final Signals getSignals() {
            return this.signals;
        }
    }

    /* JADX INFO: compiled from: PageDigest.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u001b\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u001a\b\u0002\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\bHÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR#\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/mibot/core/cap/web/PageDigest$Rendered;", "", "text", "", "links", "", "Lkotlin/Pair;", "folded", "", "<init>", "(Ljava/lang/String;Ljava/util/List;I)V", "getText", "()Ljava/lang/String;", "getLinks", "()Ljava/util/List;", "getFolded", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "core"}, k = 1, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
    public static final /* data */ class Rendered {
        private final int folded;
        private final List<Pair<String, String>> links;
        private final String text;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Rendered copy$default(Rendered rendered, String str, List list, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = rendered.text;
            }
            if ((i2 & 2) != 0) {
                list = rendered.links;
            }
            if ((i2 & 4) != 0) {
                i = rendered.folded;
            }
            return rendered.copy(str, list, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final List<Pair<String, String>> component2() {
            return this.links;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getFolded() {
            return this.folded;
        }

        public final Rendered copy(String text, List<Pair<String, String>> links, int folded) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(links, "links");
            return new Rendered(text, links, folded);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rendered)) {
                return false;
            }
            Rendered rendered = (Rendered) other;
            return Intrinsics.areEqual(this.text, rendered.text) && Intrinsics.areEqual(this.links, rendered.links) && this.folded == rendered.folded;
        }

        public int hashCode() {
            return (((this.text.hashCode() * 31) + this.links.hashCode()) * 31) + Integer.hashCode(this.folded);
        }

        public String toString() {
            return "Rendered(text=" + this.text + ", links=" + this.links + ", folded=" + this.folded + ")";
        }

        public Rendered(String text, List<Pair<String, String>> list, int folded) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(list, "links");
            this.text = text;
            this.links = list;
            this.folded = folded;
        }

        public final int getFolded() {
            return this.folded;
        }

        public final List<Pair<String, String>> getLinks() {
            return this.links;
        }

        public final String getText() {
            return this.text;
        }
    }

    private static final String parse$str(JsonElement e) {
        String content = null;
        JsonPrimitive jsonPrimitive = e instanceof JsonPrimitive ? (JsonPrimitive) e : null;
        if (jsonPrimitive != null) {
            JsonPrimitive it = jsonPrimitive;
            if (!it.isString()) {
                jsonPrimitive = null;
            }
            if (jsonPrimitive != null) {
                content = jsonPrimitive.getContent();
            }
        }
        return content == null ? "" : content;
    }

    private static final double parse$num(JsonElement e) {
        Double doubleOrNull;
        JsonPrimitive jsonPrimitive = e instanceof JsonPrimitive ? (JsonPrimitive) e : null;
        if (jsonPrimitive == null || (doubleOrNull = JsonElementKt.getDoubleOrNull(jsonPrimitive)) == null) {
            return 0.0d;
        }
        return doubleOrNull.doubleValue();
    }

    private static final int parse$int(JsonElement e) {
        Double doubleOrNull;
        JsonPrimitive jsonPrimitive = e instanceof JsonPrimitive ? (JsonPrimitive) e : null;
        if (jsonPrimitive == null || (doubleOrNull = JsonElementKt.getDoubleOrNull(jsonPrimitive)) == null) {
            return 0;
        }
        return (int) doubleOrNull.doubleValue();
    }

    private static final List<String> parse$strings(JsonElement e) {
        Iterable iterableEmptyList = (List) (e instanceof JsonArray ? (JsonArray) e : null);
        if (iterableEmptyList == null) {
            iterableEmptyList = CollectionsKt.emptyList();
        }
        Iterable $this$map$iv = iterableEmptyList;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            JsonElement p0 = (JsonElement) item$iv$iv;
            destination$iv$iv.add(parse$str(p0));
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (it.length() > 0) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv2;
    }

    /* JADX WARN: Code duplicated, block: B:187:0x046e  */
    /* JADX WARN: Code duplicated, block: B:265:0x0473 A[SYNTHETIC] */
    public final Digest parse(JsonObject o) {
        int $i$f$mapNotNull;
        Iterable $this$mapNotNullTo$iv$iv;
        Box box;
        List it;
        List a;
        int $i$f$mapNotNull2;
        Pair pair;
        Pair pair2;
        Link link;
        Integer intOrNull;
        Part.Group group;
        Intrinsics.checkNotNullParameter(o, "o");
        Object obj = o.get("parts");
        Iterable iterableEmptyList = (List) (obj instanceof JsonArray ? (JsonArray) obj : null);
        if (iterableEmptyList == null) {
            iterableEmptyList = CollectionsKt.emptyList();
        }
        Iterable $this$mapNotNull$iv = iterableEmptyList;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            JsonObject jsonObject = (JsonElement) element$iv$iv$iv;
            if (jsonObject instanceof JsonPrimitive) {
                String p0 = parse$str(jsonObject);
                if (!(p0.length() > 0)) {
                    p0 = null;
                }
                group = p0 != null ? new Part.Line(p0) : null;
            } else {
                group = jsonObject instanceof JsonObject ? new Part.Group(parse$str((JsonElement) jsonObject.get("g")), parse$str((JsonElement) jsonObject.get("label")), parse$strings((JsonElement) jsonObject.get("lines")), parse$int((JsonElement) jsonObject.get("chars")), parse$int((JsonElement) jsonObject.get("linkChars")), parse$int((JsonElement) jsonObject.get("repeat")), parse$int((JsonElement) jsonObject.get("links"))) : null;
            }
            if (group != null) {
                destination$iv$iv.add(group);
            }
            $this$mapNotNull$iv = $this$mapNotNull$iv;
        }
        List parts = (List) destination$iv$iv;
        Object obj2 = o.get("links");
        Iterable iterableEmptyList2 = (List) (obj2 instanceof JsonArray ? (JsonArray) obj2 : null);
        if (iterableEmptyList2 == null) {
            iterableEmptyList2 = CollectionsKt.emptyList();
        }
        Iterable $this$mapNotNull$iv2 = iterableEmptyList2;
        int $i$f$mapNotNull3 = 0;
        Collection destination$iv$iv2 = new ArrayList();
        Iterable $this$mapNotNullTo$iv$iv2 = $this$mapNotNull$iv2;
        int $i$f$mapNotNullTo = 0;
        for (Object element$iv$iv$iv2 : $this$mapNotNullTo$iv$iv2) {
            JsonObject jsonObject2 = (JsonElement) element$iv$iv$iv2;
            JsonObject m = jsonObject2 instanceof JsonObject ? jsonObject2 : null;
            if (m == null) {
                link = null;
            } else {
                String url = parse$str((JsonElement) m.get("url"));
                if (!(url.length() > 0)) {
                    url = null;
                }
                if (url == null) {
                    link = null;
                } else {
                    String str = parse$str((JsonElement) m.get("text"));
                    Object obj3 = m.get("p");
                    JsonPrimitive jsonPrimitive = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                    link = new Link(str, url, (jsonPrimitive == null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive)) == null) ? -1 : intOrNull.intValue());
                }
            }
            if (link != null) {
                destination$iv$iv2.add(link);
            }
            $this$mapNotNull$iv2 = $this$mapNotNull$iv2;
            $i$f$mapNotNull3 = $i$f$mapNotNull3;
            $this$mapNotNullTo$iv$iv2 = $this$mapNotNullTo$iv$iv2;
            $i$f$mapNotNullTo = $i$f$mapNotNullTo;
        }
        List links = (List) destination$iv$iv2;
        Object obj4 = o.get("images");
        Iterable iterableEmptyList3 = (List) (obj4 instanceof JsonArray ? (JsonArray) obj4 : null);
        if (iterableEmptyList3 == null) {
            iterableEmptyList3 = CollectionsKt.emptyList();
        }
        Iterable $this$mapNotNull$iv3 = iterableEmptyList3;
        int $i$f$mapNotNull4 = 0;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv$iv3 : $this$mapNotNull$iv3) {
            JsonObject jsonObject3 = (JsonElement) element$iv$iv$iv3;
            Iterable $this$mapNotNull$iv4 = $this$mapNotNull$iv3;
            JsonObject m2 = jsonObject3 instanceof JsonObject ? jsonObject3 : null;
            if (m2 == null) {
                pair2 = null;
            } else {
                String it2 = parse$str((JsonElement) m2.get("url"));
                if (!(it2.length() > 0)) {
                    it2 = null;
                }
                pair2 = it2 == null ? null : TuplesKt.to(parse$str((JsonElement) m2.get("alt")), it2);
            }
            if (pair2 != null) {
                destination$iv$iv3.add(pair2);
            }
            $this$mapNotNull$iv3 = $this$mapNotNull$iv4;
            $i$f$mapNotNull4 = $i$f$mapNotNull4;
        }
        List images = (List) destination$iv$iv3;
        Object obj5 = o.get("signals");
        JsonObject s = obj5 instanceof JsonObject ? (JsonObject) obj5 : null;
        JsonElement jsonElement = s != null ? (JsonElement) s.get("dates") : null;
        Iterable iterableEmptyList4 = (List) (jsonElement instanceof JsonArray ? (JsonArray) jsonElement : null);
        if (iterableEmptyList4 == null) {
            iterableEmptyList4 = CollectionsKt.emptyList();
        }
        Iterable $this$mapNotNull$iv5 = iterableEmptyList4;
        int $i$f$mapNotNull5 = 0;
        Collection destination$iv$iv4 = new ArrayList();
        Iterable $this$mapNotNullTo$iv$iv3 = $this$mapNotNull$iv5;
        for (Object element$iv$iv$iv4 : $this$mapNotNullTo$iv$iv3) {
            JsonObject jsonObject4 = (JsonElement) element$iv$iv$iv4;
            Iterable $this$mapNotNull$iv6 = $this$mapNotNull$iv5;
            JsonObject m3 = jsonObject4 instanceof JsonObject ? jsonObject4 : null;
            if (m3 == null) {
                $i$f$mapNotNull2 = $i$f$mapNotNull5;
                pair = null;
            } else {
                $i$f$mapNotNull2 = $i$f$mapNotNull5;
                String v = StringsKt.trim(parse$str((JsonElement) m3.get("v"))).toString();
                if (!(v.length() > 0)) {
                    v = null;
                }
                pair = v == null ? null : TuplesKt.to(parse$str((JsonElement) m3.get("k")), v);
            }
            if (pair != null) {
                destination$iv$iv4.add(pair);
            }
            $this$mapNotNull$iv5 = $this$mapNotNull$iv6;
            $i$f$mapNotNull5 = $i$f$mapNotNull2;
            $this$mapNotNullTo$iv$iv3 = $this$mapNotNullTo$iv$iv3;
        }
        List dates = (List) destination$iv$iv4;
        JsonElement jsonElement2 = s != null ? (JsonElement) s.get("region") : null;
        Iterable iterableEmptyList5 = (List) (jsonElement2 instanceof JsonArray ? (JsonArray) jsonElement2 : null);
        if (iterableEmptyList5 == null) {
            iterableEmptyList5 = CollectionsKt.emptyList();
        }
        Iterable $this$map$iv = iterableEmptyList5;
        Collection destination$iv$iv5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            JsonElement p1 = (JsonElement) item$iv$iv;
            destination$iv$iv5.add(Integer.valueOf(parse$int(p1)));
        }
        List region = (List) destination$iv$iv5;
        JsonElement jsonElement3 = s != null ? (JsonElement) s.get("pictures") : null;
        Iterable iterableEmptyList6 = (List) (jsonElement3 instanceof JsonArray ? (JsonArray) jsonElement3 : null);
        if (iterableEmptyList6 == null) {
            iterableEmptyList6 = CollectionsKt.emptyList();
        }
        Iterable $this$mapNotNull$iv7 = iterableEmptyList6;
        int $i$f$mapNotNull6 = 0;
        Collection destination$iv$iv6 = new ArrayList();
        Iterable $this$mapNotNullTo$iv$iv4 = $this$mapNotNull$iv7;
        int $i$f$mapNotNullTo2 = 0;
        Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv4;
        for (Object element$iv$iv$iv5 : $this$forEach$iv$iv$iv) {
            JsonArray jsonArray = (JsonElement) element$iv$iv$iv5;
            Iterable $this$mapNotNull$iv8 = $this$mapNotNull$iv7;
            JsonArray jsonArray2 = jsonArray instanceof JsonArray ? jsonArray : null;
            if (jsonArray2 != null) {
                Iterable $this$map$iv2 = (Iterable) jsonArray2;
                $i$f$mapNotNull = $i$f$mapNotNull6;
                $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv4;
                Collection destination$iv$iv7 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                for (Object item$iv$iv2 : $this$map$iv2) {
                    JsonElement p2 = (JsonElement) item$iv$iv2;
                    destination$iv$iv7.add(Integer.valueOf(parse$int(p2)));
                    $this$map$iv2 = $this$map$iv2;
                }
                it = (List) destination$iv$iv7;
                if (!(it.size() == 4)) {
                    a = null;
                }
                if (a == null) {
                    a = it;
                } else {
                    $i$f$mapNotNullTo2 = $i$f$mapNotNullTo2;
                    $this$forEach$iv$iv$iv = $this$forEach$iv$iv$iv;
                    box = new Box(((Number) a.get(0)).intValue(), ((Number) a.get(1)).intValue(), ((Number) a.get(2)).intValue(), ((Number) a.get(3)).intValue());
                }
                if (box != null) {
                    a = it;
                    destination$iv$iv6.add(box);
                } else {
                    a = it;
                }
                $this$mapNotNull$iv7 = $this$mapNotNull$iv8;
                $i$f$mapNotNullTo2 = $i$f$mapNotNullTo2;
                $i$f$mapNotNull6 = $i$f$mapNotNull;
                $this$mapNotNullTo$iv$iv4 = $this$mapNotNullTo$iv$iv;
                $this$forEach$iv$iv$iv = $this$forEach$iv$iv$iv;
            } else {
                $i$f$mapNotNull = $i$f$mapNotNull6;
                $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv4;
            }
            box = null;
            if (box != null) {
                a = it;
                destination$iv$iv6.add(box);
            } else {
                a = it;
            }
            $this$mapNotNull$iv7 = $this$mapNotNull$iv8;
            $i$f$mapNotNullTo2 = $i$f$mapNotNullTo2;
            $i$f$mapNotNull6 = $i$f$mapNotNull;
            $this$mapNotNullTo$iv$iv4 = $this$mapNotNullTo$iv$iv;
            $this$forEach$iv$iv$iv = $this$forEach$iv$iv$iv;
        }
        List pictures = (List) destination$iv$iv6;
        String str2 = parse$str((JsonElement) o.get("url"));
        String str3 = parse$str((JsonElement) o.get("title"));
        Object obj6 = o.get("dialogs");
        Iterable iterableEmptyList7 = (List) (obj6 instanceof JsonArray ? (JsonArray) obj6 : null);
        if (iterableEmptyList7 == null) {
            iterableEmptyList7 = CollectionsKt.emptyList();
        }
        Iterable $this$map$iv3 = iterableEmptyList7;
        Collection destination$iv$iv8 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
        for (Object item$iv$iv3 : $this$map$iv3) {
            JsonElement p3 = (JsonElement) item$iv$iv3;
            destination$iv$iv8.add(parse$strings(p3));
        }
        Iterable $this$filter$iv = (List) destination$iv$iv8;
        Collection destination$iv$iv9 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (!((List) element$iv$iv).isEmpty()) {
                destination$iv$iv9.add(element$iv$iv);
            }
        }
        return new Digest(str2, str3, (List) destination$iv$iv9, parts, links, images, new Signals(parse$int(s != null ? (JsonElement) s.get("password") : null), parse$num(s != null ? (JsonElement) s.get("signInShare") : null), parse$strings(s != null ? (JsonElement) s.get("signInText") : null), parse$strings(s != null ? (JsonElement) s.get("prominent") : null), ((Number) (region.size() > 0 ? region.get(0) : 0)).intValue(), ((Number) (1 < region.size() ? region.get(1) : 0)).intValue(), pictures, parse$strings(s != null ? (JsonElement) s.get("frames") : null), parse$int(s != null ? (JsonElement) s.get("textChars") : null), parse$int(s != null ? (JsonElement) s.get("linkChars") : null), dates));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Set<Integer> foldSet(List<? extends Part> parts) throws NoWhenBranchMatchedException {
        Iterable $this$filter$iv;
        int $i$f$filter;
        Iterable $this$filterTo$iv$iv;
        int $i$f$filterTo;
        boolean wanted;
        Intrinsics.checkNotNullParameter(parts, "parts");
        List<? extends Part> $this$filterIsInstance$iv = parts;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterIsInstance$iv) {
            if (element$iv$iv instanceof Part.Group) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List groups = (List) destination$iv$iv;
        if (groups.isEmpty()) {
            return SetsKt.emptySet();
        }
        int iFoldSet$size = 0;
        for (Part it : parts) {
            iFoldSet$size += foldSet$size(it);
        }
        int total = iFoldSet$size;
        List<? extends Part> $this$filterIsInstance$iv2 = parts;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filterIsInstance$iv2) {
            if (element$iv$iv2 instanceof Part.Line) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        int iFoldSet$size2 = 0;
        for (Part.Line it2 : (List) destination$iv$iv2) {
            iFoldSet$size2 += foldSet$size(it2);
        }
        int free = iFoldSet$size2;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv3 : groups) {
            Part.Group it3 = (Part.Group) element$iv$iv3;
            if (!it3.getLandmark()) {
                destination$iv$iv3.add(element$iv$iv3);
            }
        }
        int iFoldSet$size3 = 0;
        for (Part.Group it4 : (List) destination$iv$iv3) {
            iFoldSet$size3 += foldSet$size(it4);
        }
        int outsideLandmarks = iFoldSet$size3 + free;
        Iterable $this$maxBy$iv = CollectionsKt.getIndices(groups);
        IntIterator it5 = $this$maxBy$iv.iterator();
        if (!it5.hasNext()) {
            throw new NoSuchElementException();
        }
        int maxElem$iv = it5.nextInt();
        if (it5.hasNext()) {
            int maxValue$iv = foldSet$size((Part) groups.get(maxElem$iv));
            do {
                int e$iv = it5.nextInt();
                int it6 = foldSet$size((Part) groups.get(e$iv));
                if (maxValue$iv < it6) {
                    maxElem$iv = e$iv;
                    maxValue$iv = it6;
                }
            } while (it5.hasNext());
        }
        int largest = maxElem$iv;
        Iterable $this$filter$iv2 = CollectionsKt.getIndices(groups);
        int $i$f$filter2 = 0;
        Collection destination$iv$iv4 = new ArrayList();
        Iterable $this$filterTo$iv$iv2 = $this$filter$iv2;
        int $i$f$filterTo2 = 0;
        for (Object element$iv$iv4 : $this$filterTo$iv$iv2) {
            int i = ((Number) element$iv$iv4).intValue();
            Part.Group g = (Part.Group) groups.get(i);
            boolean z = true;
            if (g.getLandmark()) {
                $this$filter$iv = $this$filter$iv2;
                $i$f$filter = $i$f$filter2;
                $this$filterTo$iv$iv = $this$filterTo$iv$iv2;
                $i$f$filterTo = $i$f$filterTo2;
                wanted = g.getLinkShare() >= 0.3d;
            } else {
                if (g.getLinkShare() >= 0.7d || (g.getRepeat() >= 5 && g.getLinkShare() >= 0.5d)) {
                    $this$filter$iv = $this$filter$iv2;
                    $i$f$filter = $i$f$filter2;
                    $this$filterTo$iv$iv = $this$filterTo$iv$iv2;
                    $i$f$filterTo = $i$f$filterTo2;
                    if (foldSet$size(g) < ((double) outsideLandmarks) * 0.4d) {
                        wanted = true;
                    }
                } else {
                    $this$filter$iv = $this$filter$iv2;
                    $i$f$filter = $i$f$filter2;
                    $this$filterTo$iv$iv = $this$filterTo$iv$iv2;
                    $i$f$filterTo = $i$f$filterTo2;
                }
                wanted = false;
            }
            if (!wanted || (i == largest && !g.getLandmark() && foldSet$size(g) > free)) {
                z = false;
            }
            if (z) {
                destination$iv$iv4.add(element$iv$iv4);
            }
            $this$filterTo$iv$iv2 = $this$filterTo$iv$iv;
            $this$filter$iv2 = $this$filter$iv;
            $i$f$filter2 = $i$f$filter;
            $i$f$filterTo2 = $i$f$filterTo;
        }
        Set<Integer> mutableSet = CollectionsKt.toMutableSet((List) destination$iv$iv4);
        while (!mutableSet.isEmpty()) {
            Iterator<T> it7 = mutableSet.iterator();
            int iFoldSet$size4 = 0;
            while (it7.hasNext()) {
                int it8 = ((Number) it7.next()).intValue();
                iFoldSet$size4 += foldSet$size((Part) groups.get(it8));
            }
            if (total - iFoldSet$size4 >= ((double) total) * 0.1d) {
                break;
            }
            Set<Integer> $this$maxBy$iv2 = mutableSet;
            Iterator iterator$iv = $this$maxBy$iv2.iterator();
            if (!iterator$iv.hasNext()) {
                throw new NoSuchElementException();
            }
            Object maxElem$iv2 = iterator$iv.next();
            if (iterator$iv.hasNext()) {
                int it9 = ((Number) maxElem$iv2).intValue();
                Comparable maxValue$iv2 = Integer.valueOf(foldSet$size((Part) groups.get(it9)));
                do {
                    Object e$iv2 = iterator$iv.next();
                    int it10 = ((Number) e$iv2).intValue();
                    Integer numValueOf = Integer.valueOf(foldSet$size((Part) groups.get(it10)));
                    if (maxValue$iv2.compareTo(numValueOf) < 0) {
                        maxElem$iv2 = e$iv2;
                        maxValue$iv2 = numValueOf;
                    }
                } while (iterator$iv.hasNext());
            }
            mutableSet.remove(maxElem$iv2);
        }
        return mutableSet;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final int foldSet$size(Part $this$foldSet_u24size) throws NoWhenBranchMatchedException {
        if ($this$foldSet_u24size instanceof Part.Line) {
            return ((Part.Line) $this$foldSet_u24size).getText().length() + 1;
        }
        if (!($this$foldSet_u24size instanceof Part.Group)) {
            throw new NoWhenBranchMatchedException();
        }
        int length = 0;
        for (String it : ((Part.Group) $this$foldSet_u24size).getLines()) {
            length += it.length() + 1;
        }
        return length;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Rendered render(Digest d, boolean unfold) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(d, "d");
        Set<Integer> setEmptySet = unfold ? SetsKt.emptySet() : foldSet(d.getParts());
        ArrayList lines = new ArrayList();
        for (List<String> list : d.getDialogs()) {
            lines.add("<<dialog>>");
            CollectionsKt.addAll(lines, list);
            lines.add("<<end of dialog>>");
        }
        int groupIndex = -1;
        for (Part p : d.getParts()) {
            if (p instanceof Part.Line) {
                lines.add(((Part.Line) p).getText());
            } else {
                if (!(p instanceof Part.Group)) {
                    throw new NoWhenBranchMatchedException();
                }
                groupIndex++;
                if (setEmptySet.contains(Integer.valueOf(groupIndex))) {
                    lines.add(collapsed((Part.Group) p));
                } else {
                    CollectionsKt.addAll(lines, ((Part.Group) p).getLines());
                }
            }
        }
        Iterable $this$filter$iv = d.getLinks();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Link it = (Link) element$iv$iv;
            if (it.getGroup() < 0 || !setEmptySet.contains(Integer.valueOf(it.getGroup()))) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$distinctBy$iv = (List) destination$iv$iv;
        HashSet set$iv = new HashSet();
        ArrayList list$iv = new ArrayList();
        for (Object e$iv : $this$distinctBy$iv) {
            if (set$iv.add(((Link) e$iv).getUrl())) {
                list$iv.add(e$iv);
            }
        }
        ArrayList $this$distinctBy$iv2 = list$iv;
        ArrayList $this$map$iv = $this$distinctBy$iv2;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Link it2 = (Link) item$iv$iv;
            destination$iv$iv2.add(TuplesKt.to(it2.getText(), it2.getUrl()));
        }
        List links = (List) destination$iv$iv2;
        return new Rendered(CollectionsKt.joinToString$default(lines, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), links, setEmptySet.size());
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003a  */
    private final String collapsed(Part.Group g) {
        String it;
        StringBuilder sbAppend;
        String str;
        String kind = g.getKind();
        String it2 = g.getLabel();
        if (StringsKt.isBlank(it2)) {
            it2 = null;
        }
        if (it2 != null) {
            it = " \"" + StringsKt.take(it2, 60) + "\"";
            if (it == null) {
                it = "";
            }
        } else {
            it = "";
        }
        String name = kind + it;
        String it3 = CollectionsKt.joinToString$default(CollectionsKt.take(g.getLines(), 6), " | ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        if (it3.length() > PREVIEW_CHARS) {
            it3 = StringsKt.take(it3, PREVIEW_CHARS) + "…";
        }
        if (g.getLinks() > 0) {
            sbAppend = new StringBuilder().append(g.getLinks());
            str = " links";
        } else {
            sbAppend = new StringBuilder().append(g.getLines().size());
            str = " lines";
        }
        String count = sbAppend.append(str).toString();
        return "<<collapsed " + name + " · " + count + " · " + it3 + ">>";
    }

    public final Pair<ReadVerdict, String> verdict(int chars, Signals s, ScreenCheck check, Integer httpStatus) throws IOException {
        Intrinsics.checkNotNullParameter(s, "s");
        String reason = check != null ? check.getTakeoverReason() : null;
        if (Intrinsics.areEqual(reason, "captcha") || Intrinsics.areEqual(reason, "access_blocked")) {
            ReadVerdict readVerdict = ReadVerdict.REFUSED;
            String cause = check.getCause();
            if (cause == null) {
                cause = reason;
            }
            return TuplesKt.to(readVerdict, cause);
        }
        if (Intrinsics.areEqual(reason, "unsupported_browser")) {
            return TuplesKt.to(ReadVerdict.REFUSED, "the site refuses this browser");
        }
        if (httpStatus != null && httpStatus.intValue() >= 400 && chars < 800) {
            return TuplesKt.to(ReadVerdict.REFUSED, "HTTP " + httpStatus);
        }
        if (s.getPasswordFields() > 0) {
            String cue = signInCue(s.getSignInText());
            if (cue != null && (s.getSignInBoxShare() >= 0.5d || chars < 800)) {
                return TuplesKt.to(ReadVerdict.NEEDS_SIGN_IN, "password field and \"" + cue + "\"");
            }
        } else {
            if (Intrinsics.areEqual(reason, "login") && chars < 800) {
                ReadVerdict readVerdict2 = ReadVerdict.NEEDS_SIGN_IN;
                String cause2 = check.getCause();
                return TuplesKt.to(readVerdict2, cause2 != null ? cause2 : "login");
            }
        }
        double cover = pictureShare(s);
        if (cover < 0.5d || chars >= 800) {
            return chars < 200 ? TuplesKt.to(ReadVerdict.THIN, chars + " characters of text") : TuplesKt.to(ReadVerdict.OK, (Object) null);
        }
        return TuplesKt.to(ReadVerdict.IMAGE_TEXT, "pictures cover " + ((int) (((double) 100) * cover)) + "% of the page top");
    }

    private final String signInCue(List<String> texts) throws IOException {
        Object obj;
        Object element$iv;
        String it;
        CharSequence $this$filterNot$iv = CollectionsKt.joinToString$default(texts, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue($this$filterNot$iv, "toLowerCase(...)");
        CharSequence $this$filterNotTo$iv$iv = $this$filterNot$iv;
        Appendable destination$iv$iv = new StringBuilder();
        for (int i = 0; i < $this$filterNotTo$iv$iv.length(); i++) {
            char element$iv$iv = $this$filterNotTo$iv$iv.charAt(i);
            if (!CharsKt.isWhitespace(element$iv$iv)) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        String $this$filterNot$iv2 = ((StringBuilder) destination$iv$iv).toString();
        Iterable $this$firstOrNull$iv = SIGN_IN_WORDS;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            obj = null;
            if (it2.hasNext()) {
                element$iv = it2.next();
                it = (String) element$iv;
            }
            return (String) obj;
        } while (!StringsKt.contains$default($this$filterNot$iv2, it, false, 2, (Object) null));
        obj = element$iv;
        return (String) obj;
    }

    public final double pictureShare(Signals s) {
        int w;
        int w2;
        Intrinsics.checkNotNullParameter(s, "s");
        int w3 = s.getRegionW();
        int h = s.getRegionH();
        if (w3 <= 0 || h <= 0) {
            return 0.0d;
        }
        Iterable $this$filter$iv = s.getPictures();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Box it = (Box) element$iv$iv;
            if (it.getW() >= 48 && it.getH() >= 48) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List boxes = (List) destination$iv$iv;
        if (boxes.isEmpty()) {
            return 0.0d;
        }
        int rows = Math.max(1, (int) ((((long) h) * 64) / ((long) w3)));
        int covered = 0;
        for (int r = 0; r < rows; r++) {
            int c = 0;
            while (c < COVER_GRID) {
                double x = ((((double) c) + 0.5d) * ((double) w3)) / ((double) COVER_GRID);
                double y = ((((double) r) + 0.5d) * ((double) h)) / ((double) rows);
                List $this$any$iv = boxes;
                if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                    Iterator it2 = $this$any$iv.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            Object element$iv = it2.next();
                            Box it3 = (Box) element$iv;
                            w = w3;
                            if (x >= ((double) it3.getX()) && x < ((double) (it3.getX() + it3.getW())) && y >= ((double) it3.getY()) && y < ((double) (it3.getY() + it3.getH()))) {
                                w2 = 1;
                                break;
                            }
                            w3 = w;
                        } else {
                            w = w3;
                            w2 = 0;
                            break;
                        }
                    }
                } else {
                    w = w3;
                    w2 = 0;
                }
                if (w2 != 0) {
                    covered++;
                }
                c++;
                w3 = w;
            }
        }
        return ((double) covered) / ((double) (rows * COVER_GRID));
    }

    public final WebFacts barrierFacts(Digest d, Integer httpStatus, String host) {
        Intrinsics.checkNotNullParameter(d, "d");
        return new WebFacts(new ScreenFacts(host, true, 1, false, CollectionsKt.emptyList(), CollectionsKt.plus(d.getSignals().getProminent(), CollectionsKt.flatten(d.getDialogs())), false, false, (String) null, 384, (DefaultConstructorMarker) null), httpStatus, d.getSignals().getFrames(), host);
    }

    public final double density(Signals s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getTextChars() <= 0) {
            return 0.0d;
        }
        double share = 1.0d - (((double) RangesKt.coerceAtMost(s.getLinkChars(), s.getTextChars())) / ((double) s.getTextChars()));
        return Math.round(((double) 100) * share) / 100.0d;
    }

    private static final int dates$rank(String src) {
        if (StringsKt.startsWith$default(src, "ld:", false, 2, (Object) null)) {
            return 0;
        }
        if (StringsKt.startsWith$default(src, "meta:", false, 2, (Object) null)) {
            return 1;
        }
        return StringsKt.startsWith$default(src, "itemprop:", false, 2, (Object) null) ? 2 : 3;
    }

    private static final String dates$pick(Signals $s, Function1<? super String, Boolean> function1) {
        Iterable $this$filter$iv = CollectionsKt.withIndex($s.getDates());
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            IndexedValue it = (IndexedValue) element$iv$iv;
            String lowerCase = ((String) ((Pair) it.getValue()).getFirst()).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (((Boolean) function1.invoke(lowerCase)).booleanValue()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        for (IndexedValue it2 : CollectionsKt.sortedWith((List) destination$iv$iv, ComparisonsKt.compareBy(new Function1[]{new Function1() { // from class: com.mibot.core.cap.web.PageDigest$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return PageDigest.dates$pick$lambda$39((IndexedValue) obj);
            }
        }, new Function1() { // from class: com.mibot.core.cap.web.PageDigest$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return PageDigest.dates$pick$lambda$40((IndexedValue) obj);
            }
        }}))) {
            String str = DeclaredTime.INSTANCE.read((String) ((Pair) it2.getValue()).getSecond());
            if (str != null) {
                return str;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable dates$pick$lambda$39(IndexedValue it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(dates$rank((String) ((Pair) it.getValue()).getFirst()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable dates$pick$lambda$40(IndexedValue it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getIndex());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean dates$lambda$43(String k) {
        boolean z;
        Intrinsics.checkNotNullParameter(k, "k");
        Iterable $this$any$iv = PUBLISHED_HINTS;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    String it2 = (String) element$iv;
                    if (StringsKt.contains$default(k, it2, false, 2, (Object) null)) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        } else {
            z = false;
        }
        return z || Intrinsics.areEqual(k, "time") || Intrinsics.areEqual(k, "time:pubdate") || PLAIN_DATE_KEYS.contains(k);
    }

    public final Pair<String, String> dates(Signals s) {
        Intrinsics.checkNotNullParameter(s, "s");
        String published = dates$pick(s, new Function1() { // from class: com.mibot.core.cap.web.PageDigest$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return Boolean.valueOf(PageDigest.dates$lambda$43((String) obj));
            }
        });
        String updated = dates$pick(s, new Function1() { // from class: com.mibot.core.cap.web.PageDigest$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return Boolean.valueOf(PageDigest.dates$lambda$45((String) obj));
            }
        });
        return TuplesKt.to(published, updated);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean dates$lambda$45(String k) {
        Intrinsics.checkNotNullParameter(k, "k");
        Iterable $this$any$iv = UPDATED_HINTS;
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            String it = (String) element$iv;
            if (StringsKt.contains$default(k, it, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    public final ReadQuality quality(Digest d, Rendered r, ScreenCheck check, Integer httpStatus) throws IOException {
        Intrinsics.checkNotNullParameter(d, "d");
        Intrinsics.checkNotNullParameter(r, "r");
        Pair<ReadVerdict, String> pairVerdict = verdict(r.getText().length(), d.getSignals(), check, httpStatus);
        ReadVerdict v = (ReadVerdict) pairVerdict.component1();
        String cause = (String) pairVerdict.component2();
        Pair<String, String> pairDates = dates(d.getSignals());
        String pub = (String) pairDates.component1();
        String upd = (String) pairDates.component2();
        return new ReadQuality(r.getText().length(), density(d.getSignals()), v, cause, pub, upd, d.getDialogs().size(), r.getFolded());
    }
}
