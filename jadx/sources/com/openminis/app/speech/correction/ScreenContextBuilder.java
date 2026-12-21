package com.openminis.app.speech.correction;

import android.util.Log;
import com.openminis.app.ui.chat.ToolTextTail;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import org.apache.commons.compress.java.util.jar.Pack200;

/* JADX INFO: compiled from: ScreenContextBuilder.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0006\u0019\u001a\u001b\u001c\u001d\u001eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0006\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\n0\u00072\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0005J\"\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011J\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/speech/correction/ScreenContextBuilder;", "", "<init>", "()V", "TAG", "", "selectWindow", "Lkotlin/Pair;", "", "Lcom/openminis/app/speech/correction/ScreenContextBuilder$Picked;", "", "snapshot", "Lcom/openminis/app/speech/correction/ScreenContextBuilder$Snapshot;", "excludeMessageId", "pack", "picks", "budget", "", "capLatestReply", "text", "build", "Lcom/openminis/app/speech/correction/ScreenContext;", Pack200.Packer.LATEST, "Lcom/openminis/app/speech/correction/ScreenContextBuilder$LatestReply;", "MIN_PARTIAL", "Kind", "Segment", "VisibleItem", "Snapshot", "LatestReply", "Picked", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScreenContextBuilder {
    public static final int $stable = 0;
    public static final ScreenContextBuilder INSTANCE = new ScreenContextBuilder();
    public static final int MIN_PARTIAL = 40;
    private static final String TAG = "CorrectionContext";

    private ScreenContextBuilder() {
    }

    /* JADX INFO: compiled from: ScreenContextBuilder.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/speech/correction/ScreenContextBuilder$Kind;", "", "label", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "USER", "ASSISTANT", "TOOL", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Kind {
        USER("用户"),
        ASSISTANT("AI"),
        TOOL("工具");

        private final String label;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        Kind(String label) {
            this.label = label;
        }

        public static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }

        public final String getLabel() {
            return this.label;
        }
    }

    /* JADX INFO: compiled from: ScreenContextBuilder.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/speech/correction/ScreenContextBuilder$Segment;", "", "key", "", "messageId", "kind", "Lcom/openminis/app/speech/correction/ScreenContextBuilder$Kind;", "text", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/speech/correction/ScreenContextBuilder$Kind;Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "getMessageId", "getKind", "()Lcom/openminis/app/speech/correction/ScreenContextBuilder$Kind;", "getText", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Segment {
        public static final int $stable = 0;
        private final String key;
        private final Kind kind;
        private final String messageId;
        private final String text;

        public static /* synthetic */ Segment copy$default(Segment segment, String str, String str2, Kind kind, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = segment.key;
            }
            if ((i & 2) != 0) {
                str2 = segment.messageId;
            }
            if ((i & 4) != 0) {
                kind = segment.kind;
            }
            if ((i & 8) != 0) {
                str3 = segment.text;
            }
            return segment.copy(str, str2, kind, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessageId() {
            return this.messageId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Kind getKind() {
            return this.kind;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final Segment copy(String key, String messageId, Kind kind, String text) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(text, "text");
            return new Segment(key, messageId, kind, text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Segment)) {
                return false;
            }
            Segment segment = (Segment) other;
            return Intrinsics.areEqual(this.key, segment.key) && Intrinsics.areEqual(this.messageId, segment.messageId) && this.kind == segment.kind && Intrinsics.areEqual(this.text, segment.text);
        }

        public int hashCode() {
            return (((((this.key.hashCode() * 31) + this.messageId.hashCode()) * 31) + (this.kind == null ? 0 : this.kind.hashCode())) * 31) + this.text.hashCode();
        }

        public String toString() {
            return "Segment(key=" + this.key + ", messageId=" + this.messageId + ", kind=" + this.kind + ", text=" + this.text + ")";
        }

        public Segment(String key, String messageId, Kind kind, String text) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(text, "text");
            this.key = key;
            this.messageId = messageId;
            this.kind = kind;
            this.text = text;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getMessageId() {
            return this.messageId;
        }

        public final Kind getKind() {
            return this.kind;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX INFO: compiled from: ScreenContextBuilder.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/speech/correction/ScreenContextBuilder$VisibleItem;", "", "key", "", "offset", "", "size", "<init>", "(Ljava/lang/String;II)V", "getKey", "()Ljava/lang/String;", "getOffset", "()I", "getSize", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class VisibleItem {
        public static final int $stable = 0;
        private final String key;
        private final int offset;
        private final int size;

        public static /* synthetic */ VisibleItem copy$default(VisibleItem visibleItem, String str, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = visibleItem.key;
            }
            if ((i3 & 2) != 0) {
                i = visibleItem.offset;
            }
            if ((i3 & 4) != 0) {
                i2 = visibleItem.size;
            }
            return visibleItem.copy(str, i, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getOffset() {
            return this.offset;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getSize() {
            return this.size;
        }

        public final VisibleItem copy(String key, int offset, int size) {
            Intrinsics.checkNotNullParameter(key, "key");
            return new VisibleItem(key, offset, size);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VisibleItem)) {
                return false;
            }
            VisibleItem visibleItem = (VisibleItem) other;
            return Intrinsics.areEqual(this.key, visibleItem.key) && this.offset == visibleItem.offset && this.size == visibleItem.size;
        }

        public int hashCode() {
            return (((this.key.hashCode() * 31) + Integer.hashCode(this.offset)) * 31) + Integer.hashCode(this.size);
        }

        public String toString() {
            return "VisibleItem(key=" + this.key + ", offset=" + this.offset + ", size=" + this.size + ")";
        }

        public VisibleItem(String key, int offset, int size) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.key = key;
            this.offset = offset;
            this.size = size;
        }

        public final String getKey() {
            return this.key;
        }

        public final int getOffset() {
            return this.offset;
        }

        public final int getSize() {
            return this.size;
        }
    }

    /* JADX INFO: compiled from: ScreenContextBuilder.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\u000bHÆ\u0003JG\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\bHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/openminis/app/speech/correction/ScreenContextBuilder$Snapshot;", "", "segments", "", "Lcom/openminis/app/speech/correction/ScreenContextBuilder$Segment;", "visible", "Lcom/openminis/app/speech/correction/ScreenContextBuilder$VisibleItem;", "viewportStart", "", "viewportEnd", "olderAtLargerOffsets", "", "<init>", "(Ljava/util/List;Ljava/util/List;IIZ)V", "getSegments", "()Ljava/util/List;", "getVisible", "getViewportStart", "()I", "getViewportEnd", "getOlderAtLargerOffsets", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Snapshot {
        public static final int $stable = 8;
        private final boolean olderAtLargerOffsets;
        private final List<Segment> segments;
        private final int viewportEnd;
        private final int viewportStart;
        private final List<VisibleItem> visible;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Snapshot copy$default(Snapshot snapshot, List list, List list2, int i, int i2, boolean z, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                list = snapshot.segments;
            }
            if ((i3 & 2) != 0) {
                list2 = snapshot.visible;
            }
            List list3 = list2;
            if ((i3 & 4) != 0) {
                i = snapshot.viewportStart;
            }
            int i4 = i;
            if ((i3 & 8) != 0) {
                i2 = snapshot.viewportEnd;
            }
            int i5 = i2;
            if ((i3 & 16) != 0) {
                z = snapshot.olderAtLargerOffsets;
            }
            return snapshot.copy(list, list3, i4, i5, z);
        }

        public final List<Segment> component1() {
            return this.segments;
        }

        public final List<VisibleItem> component2() {
            return this.visible;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getViewportStart() {
            return this.viewportStart;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getViewportEnd() {
            return this.viewportEnd;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getOlderAtLargerOffsets() {
            return this.olderAtLargerOffsets;
        }

        public final Snapshot copy(List<Segment> segments, List<VisibleItem> visible, int viewportStart, int viewportEnd, boolean olderAtLargerOffsets) {
            Intrinsics.checkNotNullParameter(segments, "segments");
            Intrinsics.checkNotNullParameter(visible, "visible");
            return new Snapshot(segments, visible, viewportStart, viewportEnd, olderAtLargerOffsets);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Snapshot)) {
                return false;
            }
            Snapshot snapshot = (Snapshot) other;
            return Intrinsics.areEqual(this.segments, snapshot.segments) && Intrinsics.areEqual(this.visible, snapshot.visible) && this.viewportStart == snapshot.viewportStart && this.viewportEnd == snapshot.viewportEnd && this.olderAtLargerOffsets == snapshot.olderAtLargerOffsets;
        }

        public int hashCode() {
            return (((((((this.segments.hashCode() * 31) + this.visible.hashCode()) * 31) + Integer.hashCode(this.viewportStart)) * 31) + Integer.hashCode(this.viewportEnd)) * 31) + Boolean.hashCode(this.olderAtLargerOffsets);
        }

        public String toString() {
            return "Snapshot(segments=" + this.segments + ", visible=" + this.visible + ", viewportStart=" + this.viewportStart + ", viewportEnd=" + this.viewportEnd + ", olderAtLargerOffsets=" + this.olderAtLargerOffsets + ")";
        }

        public Snapshot(List<Segment> segments, List<VisibleItem> visible, int viewportStart, int viewportEnd, boolean olderAtLargerOffsets) {
            Intrinsics.checkNotNullParameter(segments, "segments");
            Intrinsics.checkNotNullParameter(visible, "visible");
            this.segments = segments;
            this.visible = visible;
            this.viewportStart = viewportStart;
            this.viewportEnd = viewportEnd;
            this.olderAtLargerOffsets = olderAtLargerOffsets;
        }

        public final List<Segment> getSegments() {
            return this.segments;
        }

        public final List<VisibleItem> getVisible() {
            return this.visible;
        }

        public final int getViewportStart() {
            return this.viewportStart;
        }

        public final int getViewportEnd() {
            return this.viewportEnd;
        }

        public final boolean getOlderAtLargerOffsets() {
            return this.olderAtLargerOffsets;
        }
    }

    /* JADX INFO: compiled from: ScreenContextBuilder.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/speech/correction/ScreenContextBuilder$LatestReply;", "", "messageId", "", "text", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getMessageId", "()Ljava/lang/String;", "getText", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class LatestReply {
        public static final int $stable = 0;
        private final String messageId;
        private final String text;

        public static /* synthetic */ LatestReply copy$default(LatestReply latestReply, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = latestReply.messageId;
            }
            if ((i & 2) != 0) {
                str2 = latestReply.text;
            }
            return latestReply.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessageId() {
            return this.messageId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final LatestReply copy(String messageId, String text) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(text, "text");
            return new LatestReply(messageId, text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LatestReply)) {
                return false;
            }
            LatestReply latestReply = (LatestReply) other;
            return Intrinsics.areEqual(this.messageId, latestReply.messageId) && Intrinsics.areEqual(this.text, latestReply.text);
        }

        public int hashCode() {
            return (this.messageId.hashCode() * 31) + this.text.hashCode();
        }

        public String toString() {
            return "LatestReply(messageId=" + this.messageId + ", text=" + this.text + ")";
        }

        public LatestReply(String messageId, String text) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(text, "text");
            this.messageId = messageId;
            this.text = text;
        }

        public final String getMessageId() {
            return this.messageId;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX INFO: compiled from: ScreenContextBuilder.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/speech/correction/ScreenContextBuilder$Picked;", "", "index", "", "kind", "Lcom/openminis/app/speech/correction/ScreenContextBuilder$Kind;", "text", "", "distance", "<init>", "(ILcom/openminis/app/speech/correction/ScreenContextBuilder$Kind;Ljava/lang/String;I)V", "getIndex", "()I", "getKind", "()Lcom/openminis/app/speech/correction/ScreenContextBuilder$Kind;", "getText", "()Ljava/lang/String;", "getDistance", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Picked {
        public static final int $stable = 0;
        private final int distance;
        private final int index;
        private final Kind kind;
        private final String text;

        public static /* synthetic */ Picked copy$default(Picked picked, int i, Kind kind, String str, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = picked.index;
            }
            if ((i3 & 2) != 0) {
                kind = picked.kind;
            }
            if ((i3 & 4) != 0) {
                str = picked.text;
            }
            if ((i3 & 8) != 0) {
                i2 = picked.distance;
            }
            return picked.copy(i, kind, str, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Kind getKind() {
            return this.kind;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getDistance() {
            return this.distance;
        }

        public final Picked copy(int index, Kind kind, String text, int distance) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(text, "text");
            return new Picked(index, kind, text, distance);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Picked)) {
                return false;
            }
            Picked picked = (Picked) other;
            return this.index == picked.index && this.kind == picked.kind && Intrinsics.areEqual(this.text, picked.text) && this.distance == picked.distance;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.index) * 31) + this.kind.hashCode()) * 31) + this.text.hashCode()) * 31) + Integer.hashCode(this.distance);
        }

        public String toString() {
            return "Picked(index=" + this.index + ", kind=" + this.kind + ", text=" + this.text + ", distance=" + this.distance + ")";
        }

        public Picked(int index, Kind kind, String text, int distance) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(text, "text");
            this.index = index;
            this.kind = kind;
            this.text = text;
            this.distance = distance;
        }

        public final int getDistance() {
            return this.distance;
        }

        public final int getIndex() {
            return this.index;
        }

        public final Kind getKind() {
            return this.kind;
        }

        public final String getText() {
            return this.text;
        }
    }

    public final Pair<List<Picked>, Boolean> selectWindow(Snapshot snapshot, String excludeMessageId) {
        double d;
        double d2;
        VisibleItem hiItem;
        List<Segment> list;
        Kind kind;
        Pair pair;
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        List<Segment> segments = snapshot.getSegments();
        int height = snapshot.getViewportEnd() - snapshot.getViewportStart();
        if (segments.isEmpty() || height <= 0) {
            return TuplesKt.to(CollectionsKt.emptyList(), false);
        }
        HashMap indexByKey = new HashMap(segments.size() * 2);
        List<Segment> $this$forEachIndexed$iv = segments;
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv2 = index$iv + 1;
            if (index$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            indexByKey.put(((Segment) item$iv).getKey(), Integer.valueOf(index$iv));
            index$iv = index$iv2;
        }
        Iterable $this$mapNotNull$iv = snapshot.getVisible();
        int $i$f$mapNotNull = 0;
        Collection destination$iv$iv = new ArrayList();
        Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
        for (Object element$iv$iv$iv : $this$mapNotNullTo$iv$iv) {
            Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
            VisibleItem v = (VisibleItem) element$iv$iv$iv;
            int $i$f$mapNotNull2 = $i$f$mapNotNull;
            Integer num = (Integer) indexByKey.get(v.getKey());
            if (num != null) {
                int it = num.intValue();
                pair = TuplesKt.to(Integer.valueOf(it), v);
            } else {
                pair = null;
            }
            if (pair != null) {
                destination$iv$iv.add(pair);
            }
            $this$mapNotNull$iv = $this$mapNotNull$iv2;
            $i$f$mapNotNull = $i$f$mapNotNull2;
            $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv;
        }
        Iterable $this$sortedBy$iv = (List) destination$iv$iv;
        List<Pair> visible = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.openminis.app.speech.correction.ScreenContextBuilder$selectWindow$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Pair it2 = (Pair) t;
                Integer num2 = (Integer) it2.getFirst();
                Pair it3 = (Pair) t2;
                return ComparisonsKt.compareValues(num2, (Integer) it3.getFirst());
            }
        });
        if (visible.isEmpty()) {
            return TuplesKt.to(CollectionsKt.emptyList(), false);
        }
        double center = ((double) (snapshot.getViewportStart() + snapshot.getViewportEnd())) / 2.0d;
        double reach = ((double) height) * 1.0d;
        boolean olderAtLarger = visible.size() >= 2 ? ((VisibleItem) ((Pair) CollectionsKt.first(visible)).getSecond()).getOffset() > ((VisibleItem) ((Pair) CollectionsKt.last(visible)).getSecond()).getOffset() : snapshot.getOlderAtLargerOffsets();
        int size = segments.size();
        double[] distance = new double[size];
        for (int i = 0; i < size; i++) {
            distance[i] = Double.NaN;
        }
        for (Pair pair2 : visible) {
            int i2 = ((Number) pair2.component1()).intValue();
            distance[i2] = selectWindow$signedCenterOf(olderAtLarger, center, (VisibleItem) pair2.component2());
        }
        List $this$filter$iv = visible;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Pair it2 = (Pair) element$iv$iv;
            Iterable $this$filter$iv2 = $this$filter$iv;
            if (!StringsKt.isBlank(segments.get(((Number) it2.getFirst()).intValue()).getText())) {
                destination$iv$iv2.add(element$iv$iv);
            }
            $this$filter$iv = $this$filter$iv2;
        }
        List<Pair> textVisible = (List) destination$iv$iv2;
        int length = 0;
        for (Pair it3 : textVisible) {
            length += segments.get(((Number) it3.getFirst()).intValue()).getText().length();
        }
        int chars = length;
        int size2 = 0;
        for (Pair it4 : textVisible) {
            size2 += ((VisibleItem) it4.getSecond()).getSize();
        }
        int px = size2;
        if (chars <= 0 || px <= 0) {
            d = height;
            d2 = 400.0d;
        } else {
            d = px;
            d2 = chars;
        }
        double pxPerChar = d / d2;
        double minRowPx = ((double) height) / 20.0d;
        Pair pair3 = (Pair) CollectionsKt.first(visible);
        int loIdx = ((Number) pair3.component1()).intValue();
        VisibleItem loItem = (VisibleItem) pair3.component2();
        Pair pair4 = (Pair) CollectionsKt.last(visible);
        int hiIdx = ((Number) pair4.component1()).intValue();
        VisibleItem hiItem2 = (VisibleItem) pair4.component2();
        double edge = selectWindow$signedCenterOf(olderAtLarger, center, loItem) - (((double) loItem.getSize()) / 2.0d);
        int i3 = loIdx - 1;
        while (true) {
            if (-1 >= i3) {
                hiItem = hiItem2;
                break;
            }
            if (Double.isNaN(distance[i3])) {
                hiItem = hiItem2;
                double h = selectWindow$estimate(segments, minRowPx, pxPerChar, i3);
                distance[i3] = edge - (h / 2.0d);
                double edge2 = edge - h;
                edge = edge2;
                if ((-edge2) > reach) {
                    break;
                }
            } else {
                hiItem = hiItem2;
            }
            i3--;
            chars = chars;
            hiItem2 = hiItem;
            height = height;
            loItem = loItem;
        }
        double edge3 = selectWindow$signedCenterOf(olderAtLarger, center, hiItem) + (((double) hiItem.getSize()) / 2.0d);
        int i4 = hiIdx + 1;
        int size3 = segments.size();
        while (i4 < size3) {
            if (Double.isNaN(distance[i4])) {
                double h2 = selectWindow$estimate(segments, minRowPx, pxPerChar, i4);
                distance[i4] = (h2 / 2.0d) + edge3;
                edge3 += h2;
                if (edge3 > reach) {
                    break;
                }
            }
            i4++;
            px = px;
            size3 = size3;
            center = center;
            olderAtLarger = olderAtLarger;
        }
        boolean excludedInWindow = false;
        List picks = new ArrayList();
        int i5 = 0;
        int size4 = segments.size();
        while (i5 < size4) {
            double d3 = distance[i5];
            if (Double.isNaN(d3)) {
                list = segments;
            } else if (Math.abs(d3) > reach) {
                list = segments;
            } else {
                Segment s = segments.get(i5);
                Kind kind2 = s.getKind();
                if (kind2 == null) {
                    list = segments;
                } else if (StringsKt.isBlank(s.getText())) {
                    list = segments;
                } else {
                    if (excludeMessageId != 0) {
                        list = segments;
                        if (Intrinsics.areEqual(s.getMessageId(), excludeMessageId)) {
                            kind = kind2;
                            if (kind == Kind.ASSISTANT) {
                                excludedInWindow = true;
                            }
                        } else {
                            kind = kind2;
                        }
                    } else {
                        list = segments;
                        kind = kind2;
                    }
                    picks.add(new Picked(i5, kind, StringsKt.trim((CharSequence) s.getText()).toString(), MathKt.roundToInt(d3)));
                }
            }
            i5++;
            segments = list;
            edge3 = edge3;
        }
        List $this$sortedBy$iv2 = picks;
        return TuplesKt.to(CollectionsKt.sortedWith($this$sortedBy$iv2, new Comparator() { // from class: com.openminis.app.speech.correction.ScreenContextBuilder$selectWindow$$inlined$sortedBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                ScreenContextBuilder.Picked it5 = (ScreenContextBuilder.Picked) t;
                Integer numValueOf = Integer.valueOf(Math.abs(it5.getDistance()));
                ScreenContextBuilder.Picked it6 = (ScreenContextBuilder.Picked) t2;
                return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(Math.abs(it6.getDistance())));
            }
        }), Boolean.valueOf(excludedInWindow));
    }

    private static final double selectWindow$signedCenterOf(boolean olderAtLarger, double center, VisibleItem v) {
        double mid = ((double) v.getOffset()) + (((double) v.getSize()) / 2.0d);
        return olderAtLarger ? center - mid : mid - center;
    }

    private static final double selectWindow$estimate(List<Segment> list, double minRowPx, double pxPerChar, int i) {
        String t = list.get(i).getText();
        return StringsKt.isBlank(t) ? minRowPx : Math.max(minRowPx, ((double) t.length()) * pxPerChar);
    }

    public final List<String> pack(List<Picked> picks, int budget) {
        String str;
        Intrinsics.checkNotNullParameter(picks, "picks");
        ArrayList arrayList = new ArrayList();
        int length = budget;
        for (Picked picked : picks) {
            int i = !arrayList.isEmpty() ? 1 : 0;
            String str2 = "【" + picked.getKind().getLabel() + "】";
            String str3 = str2 + picked.getText();
            int i2 = length - i;
            if (str3.length() <= i2) {
                str = str3;
            } else if ((i2 - str2.length()) - 1 >= 40) {
                int length2 = (i2 - str2.length()) - 1;
                str = picked.getDistance() < 0 ? str2 + ToolTextTail.ELLIPSIS + StringsKt.takeLast(picked.getText(), length2) : str2 + StringsKt.take(picked.getText(), length2) + ToolTextTail.ELLIPSIS;
            } else {
                continue;
            }
            String str4 = str;
            arrayList.add(TuplesKt.to(Integer.valueOf(picked.getIndex()), str4));
            length -= str4.length() + i;
            if (length < 40) {
                break;
            }
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.openminis.app.speech.correction.ScreenContextBuilder$pack$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Pair it = (Pair) t;
                Integer num = (Integer) it.getFirst();
                Pair it2 = (Pair) t2;
                return ComparisonsKt.compareValues(num, (Integer) it2.getFirst());
            }
        });
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        Iterator it = listSortedWith.iterator();
        while (it.hasNext()) {
            arrayList2.add((String) ((Pair) it.next()).getSecond());
        }
        return arrayList2;
    }

    public final String capLatestReply(String text, int budget) {
        Intrinsics.checkNotNullParameter(text, "text");
        String t = StringsKt.trim((CharSequence) text).toString();
        if (t.length() <= budget) {
            return t;
        }
        int head = budget / 3;
        int tail = (budget - head) - 1;
        return StringsKt.take(t, head) + ToolTextTail.ELLIPSIS + StringsKt.takeLast(t, tail);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005e  */
    public final ScreenContext build(Snapshot snapshot, LatestReply latest) {
        Pair<List<Picked>, Boolean> pairSelectWindow;
        String reply;
        List<VisibleItem> visible;
        String it;
        long started = System.currentTimeMillis();
        if (snapshot != null) {
            pairSelectWindow = selectWindow(snapshot, latest != null ? latest.getMessageId() : null);
        } else {
            pairSelectWindow = TuplesKt.to(CollectionsKt.emptyList(), false);
        }
        List<Picked> listComponent1 = pairSelectWindow.component1();
        boolean latestOnScreen = pairSelectWindow.component2().booleanValue();
        List<String> listPack = pack(listComponent1, 2000);
        if (latest == null || (it = latest.getText()) == null) {
            reply = null;
        } else {
            if (StringsKt.isBlank(it)) {
                it = null;
            }
            if (it != null) {
                reply = INSTANCE.capLatestReply(it, 2000);
            } else {
                reply = null;
            }
        }
        if (listPack.isEmpty() && reply == null) {
            return null;
        }
        ScreenContext result = new ScreenContext(listPack, reply, latestOnScreen && reply != null);
        Log.i(TAG, "[Screen] visibleRows=" + ((snapshot == null || (visible = snapshot.getVisible()) == null) ? 0 : visible.size()) + " windowRows=" + listComponent1.size() + " keptLines=" + listPack.size() + " viewportChars=" + result.getViewportChars() + "/2000 latestReplyChars=" + (reply != null ? reply.length() : 0) + "/2000 latestReplyOnScreen=" + result.getLatestReplyOnScreen() + " durationMs=" + (System.currentTimeMillis() - started));
        return result;
    }
}
