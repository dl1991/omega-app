package com.mibot.core.cap.web;

import androidx.autofill.HintConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.common.net.HttpHeaders;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.uistate.InterfacesKt;
import com.mibot.core.uistate.ScreenPortKt;
import com.mibot.core.uistate.UiElement;
import com.mibot.core.uistate.UiStates;
import com.mibot.core.verify.Verifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ElementFusion.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001:\n89:;<=>?@AB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u000bJ\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u000bH\u0002J\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u0017J(\u0010\u0018\u001a\u001a\u0012\u0004\u0012\u00020\u000b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001a0\u00192\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\"\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00142\u0006\u0010\u001d\u001a\u00020\u001cJ\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u0015J\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050\u00142\u0006\u0010\u0016\u001a\u00020\u0017J\"\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001c0\u00192\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0014H\u0002J\u000e\u0010#\u001a\u00020$2\u0006\u0010\u0016\u001a\u00020\u0017J\"\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\b\u0010\u0010\u001a\u0004\u0018\u00010\u001c2\u0006\u0010(\u001a\u00020\u0012H\u0002J\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u00142\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J,\u0010+\u001a\u00020\u00122\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001c0\u00192\u0006\u0010-\u001a\u00020\u001c2\u0006\u0010.\u001a\u00020\u001cH\u0002J$\u0010/\u001a\b\u0012\u0004\u0012\u0002000\u00142\f\u00101\u001a\b\u0012\u0004\u0012\u0002000\u00142\u0006\u0010/\u001a\u00020\u0005H\u0002J\u0010\u00102\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\u000bH\u0002J \u00104\u001a\u0002052\u0006\u0010'\u001a\u00020&2\u0006\u00106\u001a\u00020\u00052\u0006\u00107\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Lcom/mibot/core/cap/web/ElementFusion;", "", "<init>", "()V", "DEFAULT_BUDGET", "", "MAX_CANDIDATES", "MAX_LISTENER_PROBES", "NAME_CHARS", "CLICK_ROLES", "", "", "EDIT_ROLES", "KEEP_PAGE_ROLES", "NON_INTERACTIVE_ROLES", InterfacesKt.DESCRIBED_ROLE, "ax", "interactive", "", "candidates", "", "Lcom/mibot/core/cap/web/ElementFusion$Candidate;", "input", "Lcom/mibot/core/cap/web/ElementFusion$Input;", "placeholders", "", "Lkotlin/Pair;", "subtreeIds", "Lcom/mibot/core/cap/web/ElementFusion$AxNode;", "node", "clip", "Lcom/mibot/core/cap/web/ElementFusion$Box;", "c", "listenerProbes", "axByBackend", "fuse", "Lcom/mibot/core/cap/web/ElementFusion$Result;", "merge", "Lcom/mibot/core/uistate/UiElement;", "e", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "axOnly", "Lcom/mibot/core/cap/web/ElementFusion$Extra;", "isAncestor", "nodes", "outer", "inner", "budget", "Lcom/mibot/core/cap/web/ElementFusion$Item;", "all", "cut", "s", "rectOf", "Lcom/mibot/core/cap/web/ElementFusion$Rect;", "w", "h", "AxNode", "Box", "Frame", HttpHeaders.ORIGIN, "Input", "Result", "Candidate", "Item", "Extra", "Rect", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ElementFusion {
    public static final int DEFAULT_BUDGET = 400;
    public static final int MAX_CANDIDATES = 60;
    public static final int MAX_LISTENER_PROBES = 40;
    private static final int NAME_CHARS = 80;
    public static final ElementFusion INSTANCE = new ElementFusion();
    private static final Set<String> CLICK_ROLES = SetsKt.setOf((Object[]) new String[]{"link", "button", "checkbox", "radio", "combobox", "switch", "tab", "menuitem", "option", "slider", "menuitemcheckbox", "menuitemradio", "treeitem", "listbox"});
    private static final Set<String> EDIT_ROLES = SetsKt.setOf("textbox");
    private static final Set<String> KEEP_PAGE_ROLES = SetsKt.setOf((Object[]) new String[]{"file", "frame"});
    private static final Set<String> NON_INTERACTIVE_ROLES = SetsKt.setOf((Object[]) new String[]{"heading", Verifier.IMAGE});

    private ElementFusion() {
    }

    /* JADX INFO: compiled from: ElementFusion.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\b!\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0018J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\fHÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eHÆ\u0003Jr\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eHÆ\u0001¢\u0006\u0002\u0010*J\u0013\u0010+\u001a\u00020\f2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\u0007HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006/"}, d2 = {"Lcom/mibot/core/cap/web/ElementFusion$AxNode;", "", "id", "", "parent", "frameId", "order", "", "backendId", InterfacesKt.DESCRIBED_ROLE, HintConstants.AUTOFILL_HINT_NAME, "ignored", "", "states", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Set;)V", "getId", "()Ljava/lang/String;", "getParent", "getFrameId", "getOrder", "()I", "getBackendId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRole", "getName", "getIgnored", "()Z", "getStates", "()Ljava/util/Set;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Set;)Lcom/mibot/core/cap/web/ElementFusion$AxNode;", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AxNode {
        private final Integer backendId;
        private final String frameId;
        private final String id;
        private final boolean ignored;
        private final String name;
        private final int order;
        private final String parent;
        private final String role;
        private final Set<String> states;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getParent() {
            return this.parent;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFrameId() {
            return this.frameId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getOrder() {
            return this.order;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Integer getBackendId() {
            return this.backendId;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getRole() {
            return this.role;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getIgnored() {
            return this.ignored;
        }

        public final Set<String> component9() {
            return this.states;
        }

        public final AxNode copy(String id, String parent, String frameId, int order, Integer backendId, String role, String name, boolean ignored, Set<String> states) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(frameId, "frameId");
            Intrinsics.checkNotNullParameter(role, "role");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(states, "states");
            return new AxNode(id, parent, frameId, order, backendId, role, name, ignored, states);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AxNode)) {
                return false;
            }
            AxNode axNode = (AxNode) other;
            return Intrinsics.areEqual(this.id, axNode.id) && Intrinsics.areEqual(this.parent, axNode.parent) && Intrinsics.areEqual(this.frameId, axNode.frameId) && this.order == axNode.order && Intrinsics.areEqual(this.backendId, axNode.backendId) && Intrinsics.areEqual(this.role, axNode.role) && Intrinsics.areEqual(this.name, axNode.name) && this.ignored == axNode.ignored && Intrinsics.areEqual(this.states, axNode.states);
        }

        public int hashCode() {
            return (((((((((((((((this.id.hashCode() * 31) + (this.parent == null ? 0 : this.parent.hashCode())) * 31) + this.frameId.hashCode()) * 31) + Integer.hashCode(this.order)) * 31) + (this.backendId != null ? this.backendId.hashCode() : 0)) * 31) + this.role.hashCode()) * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.ignored)) * 31) + this.states.hashCode();
        }

        public String toString() {
            return "AxNode(id=" + this.id + ", parent=" + this.parent + ", frameId=" + this.frameId + ", order=" + this.order + ", backendId=" + this.backendId + ", role=" + this.role + ", name=" + this.name + ", ignored=" + this.ignored + ", states=" + this.states + ")";
        }

        public AxNode(String id, String parent, String frameId, int order, Integer backendId, String role, String name, boolean ignored, Set<String> states) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(frameId, "frameId");
            Intrinsics.checkNotNullParameter(role, "role");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(states, "states");
            this.id = id;
            this.parent = parent;
            this.frameId = frameId;
            this.order = order;
            this.backendId = backendId;
            this.role = role;
            this.name = name;
            this.ignored = ignored;
            this.states = states;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ AxNode(String str, String str2, String str3, int i, Integer num, String str4, String str5, boolean z, Set set, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            boolean z2;
            Set setEmptySet;
            if ((i2 & 128) == 0) {
                z2 = z;
            } else {
                z2 = false;
            }
            if ((i2 & 256) == 0) {
                setEmptySet = set;
            } else {
                setEmptySet = SetsKt.emptySet();
            }
            this(str, str2, str3, i, num, str4, str5, z2, setEmptySet);
        }

        public final String getId() {
            return this.id;
        }

        public final String getParent() {
            return this.parent;
        }

        public final String getFrameId() {
            return this.frameId;
        }

        public final int getOrder() {
            return this.order;
        }

        public final Integer getBackendId() {
            return this.backendId;
        }

        public final String getRole() {
            return this.role;
        }

        public final String getName() {
            return this.name;
        }

        public final boolean getIgnored() {
            return this.ignored;
        }

        public final Set<String> getStates() {
            return this.states;
        }
    }

    /* JADX INFO: compiled from: ElementFusion.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u000e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\nR\u0011\u0010\u0010\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\n¨\u0006\u001e"}, d2 = {"Lcom/mibot/core/cap/web/ElementFusion$Box;", "", "l", "", "t", "r", "b", "<init>", "(DDDD)V", "getL", "()D", "getT", "getR", "getB", "cx", "getCx", "cy", "getCy", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Box {
        private final double b;
        private final double l;
        private final double r;
        private final double t;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final double getL() {
            return this.l;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final double getT() {
            return this.t;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final double getR() {
            return this.r;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final double getB() {
            return this.b;
        }

        public final Box copy(double l, double t, double r, double b) {
            return new Box(l, t, r, b);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Box)) {
                return false;
            }
            Box box = (Box) other;
            return Double.compare(this.l, box.l) == 0 && Double.compare(this.t, box.t) == 0 && Double.compare(this.r, box.r) == 0 && Double.compare(this.b, box.b) == 0;
        }

        public int hashCode() {
            return (((((Double.hashCode(this.l) * 31) + Double.hashCode(this.t)) * 31) + Double.hashCode(this.r)) * 31) + Double.hashCode(this.b);
        }

        public String toString() {
            return "Box(l=" + this.l + ", t=" + this.t + ", r=" + this.r + ", b=" + this.b + ")";
        }

        public Box(double l, double t, double r, double b) {
            this.l = l;
            this.t = t;
            this.r = r;
            this.b = b;
        }

        public final double getB() {
            return this.b;
        }

        public final double getL() {
            return this.l;
        }

        public final double getR() {
            return this.r;
        }

        public final double getT() {
            return this.t;
        }

        public final double getCx() {
            return (this.l + this.r) / ((double) 2);
        }

        public final double getCy() {
            return (this.t + this.b) / ((double) 2);
        }
    }

    /* JADX INFO: compiled from: ElementFusion.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/mibot/core/cap/web/ElementFusion$Frame;", "", "id", "", "parent", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getParent", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Frame {
        private final String id;
        private final String parent;

        public static /* synthetic */ Frame copy$default(Frame frame, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = frame.id;
            }
            if ((i & 2) != 0) {
                str2 = frame.parent;
            }
            return frame.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getParent() {
            return this.parent;
        }

        public final Frame copy(String id, String parent) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new Frame(id, parent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Frame)) {
                return false;
            }
            Frame frame = (Frame) other;
            return Intrinsics.areEqual(this.id, frame.id) && Intrinsics.areEqual(this.parent, frame.parent);
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + (this.parent == null ? 0 : this.parent.hashCode());
        }

        public String toString() {
            return "Frame(id=" + this.id + ", parent=" + this.parent + ")";
        }

        public Frame(String id, String parent) {
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
            this.parent = parent;
        }

        public final String getId() {
            return this.id;
        }

        public final String getParent() {
            return this.parent;
        }
    }

    /* JADX INFO: compiled from: ElementFusion.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/cap/web/ElementFusion$Origin;", "", "<init>", "(Ljava/lang/String;I)V", "PAGE", "BOTH", "AX", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Origin {
        PAGE,
        BOTH,
        AX;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Origin> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ElementFusion.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0017\u0018\u00002\u00020\u0001B»\u0001\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0003\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0003\u0012\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f0\b\u0012\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\b\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0006\u0012\u0006\u0010\u0017\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f0\b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u001d\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001fR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0013¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0016\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0017\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0011\u0010\u0018\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b+\u0010)¨\u0006,"}, d2 = {"Lcom/mibot/core/cap/web/ElementFusion$Input;", "", "page", "", "Lcom/mibot/core/uistate/UiElement;", "pageIds", "", "owners", "", "", "frames", "Lcom/mibot/core/cap/web/ElementFusion$Frame;", "ax", "Lcom/mibot/core/cap/web/ElementFusion$AxNode;", "boxes", "Lcom/mibot/core/cap/web/ElementFusion$Box;", "onTop", "", "listeners", "", "scale", "", "width", "height", "budget", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Ljava/util/Set;DIII)V", "getPage", "()Ljava/util/List;", "getPageIds", "getOwners", "()Ljava/util/Map;", "getFrames", "getAx", "getBoxes", "getOnTop", "getListeners", "()Ljava/util/Set;", "getScale", "()D", "getWidth", "()I", "getHeight", "getBudget", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Input {
        private final List<AxNode> ax;
        private final Map<Integer, Box> boxes;
        private final int budget;
        private final List<Frame> frames;
        private final int height;
        private final Set<Integer> listeners;
        private final Map<Integer, Boolean> onTop;
        private final Map<Integer, String> owners;
        private final List<UiElement> page;
        private final List<Integer> pageIds;
        private final double scale;
        private final int width;

        public Input(List<UiElement> page, List<Integer> pageIds, Map<Integer, String> owners, List<Frame> frames, List<AxNode> ax, Map<Integer, Box> boxes, Map<Integer, Boolean> onTop, Set<Integer> listeners, double scale, int width, int height, int budget) {
            Intrinsics.checkNotNullParameter(page, "page");
            Intrinsics.checkNotNullParameter(pageIds, "pageIds");
            Intrinsics.checkNotNullParameter(owners, "owners");
            Intrinsics.checkNotNullParameter(frames, "frames");
            Intrinsics.checkNotNullParameter(ax, "ax");
            Intrinsics.checkNotNullParameter(boxes, "boxes");
            Intrinsics.checkNotNullParameter(onTop, "onTop");
            Intrinsics.checkNotNullParameter(listeners, "listeners");
            this.page = page;
            this.pageIds = pageIds;
            this.owners = owners;
            this.frames = frames;
            this.ax = ax;
            this.boxes = boxes;
            this.onTop = onTop;
            this.listeners = listeners;
            this.scale = scale;
            this.width = width;
            this.height = height;
            this.budget = budget;
        }

        public /* synthetic */ Input(List list, List list2, Map map, List list3, List list4, Map map2, Map map3, Set set, double d, int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, list2, (i4 & 4) != 0 ? MapsKt.emptyMap() : map, (i4 & 8) != 0 ? CollectionsKt.emptyList() : list3, (i4 & 16) != 0 ? CollectionsKt.emptyList() : list4, (i4 & 32) != 0 ? MapsKt.emptyMap() : map2, (i4 & 64) != 0 ? MapsKt.emptyMap() : map3, (i4 & 128) != 0 ? SetsKt.emptySet() : set, (i4 & 256) != 0 ? 1.0d : d, i, i2, (i4 & 2048) != 0 ? 400 : i3);
        }

        public final List<UiElement> getPage() {
            return this.page;
        }

        public final List<Integer> getPageIds() {
            return this.pageIds;
        }

        public final Map<Integer, String> getOwners() {
            return this.owners;
        }

        public final List<Frame> getFrames() {
            return this.frames;
        }

        public final List<AxNode> getAx() {
            return this.ax;
        }

        public final Map<Integer, Box> getBoxes() {
            return this.boxes;
        }

        public final Map<Integer, Boolean> getOnTop() {
            return this.onTop;
        }

        public final Set<Integer> getListeners() {
            return this.listeners;
        }

        public final double getScale() {
            return this.scale;
        }

        public final int getWidth() {
            return this.width;
        }

        public final int getHeight() {
            return this.height;
        }

        public final int getBudget() {
            return this.budget;
        }
    }

    /* JADX INFO: compiled from: ElementFusion.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001Bm\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\u0006\u0012\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\r\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/mibot/core/cap/web/ElementFusion$Result;", "", "elements", "", "Lcom/mibot/core/uistate/UiElement;", "pageRefs", "", "", "backendIds", "", "origins", "Lcom/mibot/core/cap/web/ElementFusion$Origin;", "frameOwners", "omitted", "<init>", "(Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;I)V", "getElements", "()Ljava/util/List;", "getPageRefs", "()Ljava/util/Map;", "getBackendIds", "getOrigins", "getFrameOwners", "getOmitted", "()I", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Result {
        private final Map<String, Integer> backendIds;
        private final List<UiElement> elements;
        private final Map<String, Integer> frameOwners;
        private final int omitted;
        private final Map<String, Origin> origins;
        private final Map<String, String> pageRefs;

        /* JADX WARN: Multi-variable type inference failed */
        public Result(List<UiElement> elements, Map<String, String> pageRefs, Map<String, Integer> backendIds, Map<String, ? extends Origin> origins, Map<String, Integer> frameOwners, int omitted) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            Intrinsics.checkNotNullParameter(pageRefs, "pageRefs");
            Intrinsics.checkNotNullParameter(backendIds, "backendIds");
            Intrinsics.checkNotNullParameter(origins, "origins");
            Intrinsics.checkNotNullParameter(frameOwners, "frameOwners");
            this.elements = elements;
            this.pageRefs = pageRefs;
            this.backendIds = backendIds;
            this.origins = origins;
            this.frameOwners = frameOwners;
            this.omitted = omitted;
        }

        public final List<UiElement> getElements() {
            return this.elements;
        }

        public final Map<String, String> getPageRefs() {
            return this.pageRefs;
        }

        public final Map<String, Integer> getBackendIds() {
            return this.backendIds;
        }

        public final Map<String, Origin> getOrigins() {
            return this.origins;
        }

        public final Map<String, Integer> getFrameOwners() {
            return this.frameOwners;
        }

        public final int getOmitted() {
            return this.omitted;
        }
    }

    /* JADX INFO: compiled from: ElementFusion.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/mibot/core/cap/web/ElementFusion$Candidate;", "", "node", "Lcom/mibot/core/cap/web/ElementFusion$AxNode;", "placeholder", "", "ownerId", "<init>", "(Lcom/mibot/core/cap/web/ElementFusion$AxNode;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getNode", "()Lcom/mibot/core/cap/web/ElementFusion$AxNode;", "getPlaceholder", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getOwnerId", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Candidate {
        private final AxNode node;
        private final Integer ownerId;
        private final Integer placeholder;

        public Candidate(AxNode node, Integer placeholder, Integer ownerId) {
            Intrinsics.checkNotNullParameter(node, "node");
            this.node = node;
            this.placeholder = placeholder;
            this.ownerId = ownerId;
        }

        public final AxNode getNode() {
            return this.node;
        }

        public final Integer getOwnerId() {
            return this.ownerId;
        }

        public final Integer getPlaceholder() {
            return this.placeholder;
        }
    }

    public final String role(String ax) {
        Intrinsics.checkNotNullParameter(ax, "ax");
        if (Intrinsics.areEqual(ax, "searchbox") || Intrinsics.areEqual(ax, "spinbutton")) {
            return "textbox";
        }
        if (Intrinsics.areEqual(ax, "img")) {
            return Verifier.IMAGE;
        }
        if (Intrinsics.areEqual(ax, "PopUpButton")) {
            return "combobox";
        }
        if (Intrinsics.areEqual(ax, "DisclosureTriangle") || Intrinsics.areEqual(ax, "ToggleButton")) {
            return "button";
        }
        if (Intrinsics.areEqual(ax, "Iframe") || Intrinsics.areEqual(ax, "IframePresentational")) {
            return "frame";
        }
        if (CLICK_ROLES.contains(ax) || EDIT_ROLES.contains(ax) || NON_INTERACTIVE_ROLES.contains(ax)) {
            return ax;
        }
        return null;
    }

    private final boolean interactive(String role) {
        return role != null && (CLICK_ROLES.contains(role) || EDIT_ROLES.contains(role));
    }

    public final List<Candidate> candidates(Input input) {
        Object answer$iv$iv$iv;
        Intrinsics.checkNotNullParameter(input, "input");
        Set matched = CollectionsKt.toSet(CollectionsKt.filterNotNull(input.getPageIds()));
        Iterable $this$groupBy$iv = input.getAx();
        Map destination$iv$iv = new LinkedHashMap();
        for (Object element$iv$iv : $this$groupBy$iv) {
            String frameId = ((AxNode) element$iv$iv).getFrameId();
            Object value$iv$iv$iv = destination$iv$iv.get(frameId);
            if (value$iv$iv$iv == null) {
                answer$iv$iv$iv = new ArrayList();
                destination$iv$iv.put(frameId, answer$iv$iv$iv);
            } else {
                answer$iv$iv$iv = value$iv$iv$iv;
            }
            List list$iv$iv = (List) answer$iv$iv$iv;
            list$iv$iv.add(element$iv$iv);
        }
        Map $this$mapValues$iv = destination$iv$iv;
        Map destination$iv$iv2 = new LinkedHashMap(MapsKt.mapCapacity($this$mapValues$iv.size()));
        Iterable $this$associateByTo$iv$iv$iv = $this$mapValues$iv.entrySet();
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
            Object key = it$iv$iv.getKey();
            Iterable l = (List) ((Map.Entry) element$iv$iv$iv).getValue();
            Iterable $this$associateBy$iv = l;
            int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
            LinkedHashMap linkedHashMap = new LinkedHashMap(capacity$iv);
            for (Object element$iv$iv2 : $this$associateBy$iv) {
                int capacity$iv2 = capacity$iv;
                linkedHashMap.put(((AxNode) element$iv$iv2).getId(), element$iv$iv2);
                capacity$iv = capacity$iv2;
                $this$mapValues$iv = $this$mapValues$iv;
            }
            destination$iv$iv2.put(key, linkedHashMap);
        }
        Iterable $this$filter$iv = CollectionsKt.withIndex(input.getPageIds());
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv3 : $this$filter$iv) {
            if (((IndexedValue) element$iv$iv3).getValue() != null) {
                destination$iv$iv3.add(element$iv$iv3);
            }
        }
        Iterable<IndexedValue> $this$associate$iv = (List) destination$iv$iv3;
        Map destination$iv$iv4 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16));
        for (IndexedValue it : $this$associate$iv) {
            Object value = it.getValue();
            Intrinsics.checkNotNull(value);
            Pair pair = TuplesKt.to(value, Integer.valueOf(it.getIndex()));
            destination$iv$iv4.put(pair.getFirst(), pair.getSecond());
        }
        Map<String, Pair<Integer, Integer>> mapPlaceholders = placeholders(input);
        Iterable out = (List) new ArrayList();
        for (AxNode n : input.getAx()) {
            Integer backendId = n.getBackendId();
            if (backendId != null) {
                int id = backendId.intValue();
                if (!n.getIgnored() && !matched.contains(Integer.valueOf(id)) && interactive(role(n.getRole()))) {
                    Pair<Integer, Integer> pair2 = mapPlaceholders.get(n.getFrameId());
                    if (pair2 == null) {
                        Map nodes = (Map) destination$iv$iv2.get(n.getFrameId());
                        if (nodes == null) {
                            nodes = MapsKt.emptyMap();
                        }
                        String p0 = n.getParent();
                        AxNode p = p0 != null ? (AxNode) nodes.get(p0) : null;
                        boolean covered = false;
                        while (p != null) {
                            Integer backendId2 = p.getBackendId();
                            Integer pi = backendId2 != null ? (Integer) destination$iv$iv4.get(Integer.valueOf(backendId2.intValue())) : null;
                            if (pi != null) {
                                UiElement it2 = input.getPage().get(pi.intValue());
                                if (it2.getClickable() || it2.getEditable()) {
                                    covered = true;
                                    break;
                                }
                            }
                            String p1 = p.getParent();
                            p = p1 != null ? (AxNode) nodes.get(p1) : null;
                        }
                        if (!covered) {
                        }
                    }
                    ((Collection) out).add(new Candidate(n, pair2 != null ? pair2.getFirst() : null, pair2 != null ? pair2.getSecond() : null));
                }
            }
        }
        Iterable $this$sortedBy$iv = out;
        return CollectionsKt.take(CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.mibot.core.cap.web.ElementFusion$candidates$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                ElementFusion.Candidate it3 = (ElementFusion.Candidate) t;
                ElementFusion.Candidate it4 = (ElementFusion.Candidate) t2;
                return ComparisonsKt.compareValues(Integer.valueOf(it3.getPlaceholder() != null ? 0 : 1), Integer.valueOf(it4.getPlaceholder() == null ? 1 : 0));
            }
        }), 60);
    }

    private final Map<String, Pair<Integer, Integer>> placeholders(Input input) {
        String it;
        HashMap direct = new HashMap();
        Iterable $this$forEachIndexed$iv = input.getPageIds();
        int i = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Integer id = (Integer) item$iv;
            if (id != null && Intrinsics.areEqual(input.getPage().get(i).getRole(), "frame") && (it = input.getOwners().get(id)) != null) {
                direct.put(it, TuplesKt.to(Integer.valueOf(i), id));
            }
            i = index$iv;
        }
        if (direct.isEmpty()) {
            return direct;
        }
        Iterable $this$associate$iv = input.getFrames();
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv : $this$associate$iv) {
            Frame it2 = (Frame) element$iv$iv;
            Pair pair = TuplesKt.to(it2.getId(), it2.getParent());
            destination$iv$iv.put(pair.getFirst(), pair.getSecond());
        }
        HashMap out = new HashMap();
        Iterable $this$map$iv = input.getFrames();
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv2.add(((Frame) item$iv$iv).getId());
        }
        Set setKeySet = direct.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        for (String f : CollectionsKt.plus(destination$iv$iv2, (Iterable) setKeySet)) {
            String cur = f;
            int hops = 0;
            while (cur != null) {
                int hops2 = hops + 1;
                if (hops >= 32) {
                    break;
                }
                Pair it3 = (Pair) direct.get(cur);
                if (it3 != null) {
                    out.put(f, it3);
                }
                if (out.containsKey(f)) {
                    break;
                }
                cur = (String) destination$iv$iv.get(cur);
                hops = hops2;
            }
        }
        return out;
    }

    public final Set<Integer> subtreeIds(List<AxNode> ax, AxNode node) {
        Object answer$iv$iv$iv;
        Intrinsics.checkNotNullParameter(ax, "ax");
        Intrinsics.checkNotNullParameter(node, "node");
        List<AxNode> $this$filter$iv = ax;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            AxNode it = (AxNode) element$iv$iv;
            if (Intrinsics.areEqual(it.getFrameId(), node.getFrameId())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$groupBy$iv = (List) destination$iv$iv;
        Map destination$iv$iv2 = new LinkedHashMap();
        for (Object element$iv$iv2 : $this$groupBy$iv) {
            AxNode it2 = (AxNode) element$iv$iv2;
            String parent = it2.getParent();
            Object value$iv$iv$iv = destination$iv$iv2.get(parent);
            if (value$iv$iv$iv == null) {
                answer$iv$iv$iv = new ArrayList();
                destination$iv$iv2.put(parent, answer$iv$iv$iv);
            } else {
                answer$iv$iv$iv = value$iv$iv$iv;
            }
            List list$iv$iv = (List) answer$iv$iv$iv;
            list$iv$iv.add(element$iv$iv2);
        }
        HashSet out = new HashSet();
        ArrayDeque stack = new ArrayDeque(CollectionsKt.listOf(node));
        while (!stack.isEmpty() && out.size() < 500) {
            AxNode n = (AxNode) stack.removeLast();
            Integer p0 = n.getBackendId();
            if (p0 != null) {
                out.add(p0);
            }
            List list = (List) destination$iv$iv2.get(n.getId());
            if (list != null) {
                stack.addAll(list);
            }
        }
        return out;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0057  */
    public final Box clip(Input input, Candidate c) {
        Rect r;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(c, "c");
        Double dValueOf = Double.valueOf(input.getScale());
        double it = dValueOf.doubleValue();
        if (!(it > 0.0d)) {
            dValueOf = null;
        }
        double k = dValueOf != null ? dValueOf.doubleValue() : 1.0d;
        Integer placeholder = c.getPlaceholder();
        if (placeholder != null) {
            int it2 = placeholder.intValue();
            r = INSTANCE.rectOf(input.getPage().get(it2), input.getWidth(), input.getHeight());
            if (r == null) {
                r = new Rect(0.0d, 0.0d, input.getWidth(), input.getHeight());
            }
        } else {
            r = new Rect(0.0d, 0.0d, input.getWidth(), input.getHeight());
        }
        return new Box(r.getL() / k, r.getT() / k, r.getR() / k, r.getB() / k);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00bc  */
    public final List<Integer> listenerProbes(Input input) {
        boolean z;
        String strRole;
        Intrinsics.checkNotNullParameter(input, "input");
        Map<Integer, AxNode> mapAxByBackend = axByBackend(input.getAx());
        Iterable $this$filter$iv = CollectionsKt.getIndices(input.getPage());
        Collection destination$iv$iv = new ArrayList();
        for (Integer num : $this$filter$iv) {
            int i = num.intValue();
            UiElement e = input.getPage().get(i);
            Integer num2 = (Integer) CollectionsKt.getOrNull(input.getPageIds(), i);
            if (num2 != null) {
                int id = num2.intValue();
                if (e.getClickable() || e.getEditable()) {
                    mapAxByBackend = mapAxByBackend;
                } else if (Intrinsics.areEqual(e.getRole(), "text") || Intrinsics.areEqual(e.getRole(), Verifier.IMAGE)) {
                    ElementFusion elementFusion = INSTANCE;
                    AxNode it = mapAxByBackend.get(Integer.valueOf(id));
                    if (it == null) {
                        strRole = null;
                    } else {
                        if (!Boolean.valueOf(!it.getIgnored()).booleanValue()) {
                            it = null;
                        }
                        if (it != null) {
                            strRole = INSTANCE.role(it.getRole());
                        } else {
                            strRole = null;
                        }
                    }
                    if (!elementFusion.interactive(strRole)) {
                        z = true;
                    }
                } else {
                    mapAxByBackend = mapAxByBackend;
                }
                z = false;
            } else {
                mapAxByBackend = mapAxByBackend;
                z = false;
            }
            if (z) {
                destination$iv$iv.add(num);
            }
            mapAxByBackend = mapAxByBackend;
        }
        return CollectionsKt.take((List) destination$iv$iv, 40);
    }

    private final Map<Integer, AxNode> axByBackend(List<AxNode> ax) {
        HashMap m = new HashMap();
        for (AxNode n : ax) {
            Integer backendId = n.getBackendId();
            if (backendId != null) {
                int id = backendId.intValue();
                AxNode old = (AxNode) m.get(Integer.valueOf(id));
                if (old == null || (old.getIgnored() && !n.getIgnored())) {
                    m.put(Integer.valueOf(id), n);
                }
            }
        }
        return m;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x011b  */
    public final Result fuse(Input input) {
        Iterable $this$sortedBy$iv;
        Iterable $this$groupBy$iv;
        HashMap pageOrder;
        int $i$f$groupBy;
        Object maxElem$iv;
        int iIntValue;
        Object answer$iv$iv$iv;
        AxNode axNode;
        AxNode axNode2;
        Intrinsics.checkNotNullParameter(input, "input");
        Map<Integer, AxNode> mapAxByBackend = axByBackend(input.getAx());
        Iterable $this$mapIndexed$iv = input.getPage();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
        int index$iv$iv = 0;
        for (Object item$iv$iv : $this$mapIndexed$iv) {
            int index$iv$iv2 = index$iv$iv + 1;
            if (index$iv$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            UiElement e = (UiElement) item$iv$iv;
            Integer id = (Integer) CollectionsKt.getOrNull(input.getPageIds(), index$iv$iv);
            ElementFusion elementFusion = INSTANCE;
            if (id != null) {
                int p0 = id.intValue();
                axNode = mapAxByBackend.get(Integer.valueOf(p0));
            } else {
                axNode = null;
            }
            UiElement uiElementMerge = elementFusion.merge(e, axNode, id != null && input.getListeners().contains(id));
            String ref = e.getRef();
            if (id != null) {
                int p1 = id.intValue();
                axNode2 = mapAxByBackend.get(Integer.valueOf(p1));
            } else {
                axNode2 = null;
            }
            destination$iv$iv.add(new Item(uiElementMerge, id, ref, axNode2 != null ? Origin.BOTH : Origin.PAGE, null));
            index$iv$iv = index$iv$iv2;
        }
        List merged = (List) destination$iv$iv;
        Iterable extra = axOnly(input);
        HashMap pageOrder2 = new HashMap();
        Iterable $this$forEachIndexed$iv = input.getPageIds();
        int $i$f$forEachIndexed = 0;
        int i = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Integer id2 = (Integer) item$iv;
            if (id2 != null) {
                int p2 = id2.intValue();
                AxNode it = mapAxByBackend.get(Integer.valueOf(p2));
                if (it != null) {
                    pageOrder2.put(Integer.valueOf(i), TuplesKt.to(it.getFrameId(), Integer.valueOf(it.getOrder())));
                }
            }
            i = index$iv;
            mapAxByBackend = mapAxByBackend;
            $this$forEachIndexed$iv = $this$forEachIndexed$iv;
            $i$f$forEachIndexed = $i$f$forEachIndexed;
        }
        Iterable $this$groupBy$iv2 = extra;
        int $i$f$groupBy2 = 0;
        Map destination$iv$iv2 = new LinkedHashMap();
        for (Object element$iv$iv : $this$groupBy$iv2) {
            Extra c = (Extra) element$iv$iv;
            Integer placeholder = c.getPlaceholder();
            if (placeholder != null) {
                iIntValue = placeholder.intValue();
                $this$groupBy$iv = $this$groupBy$iv2;
                pageOrder = pageOrder2;
                $i$f$groupBy = $i$f$groupBy2;
            } else {
                Iterable iterableEntrySet = pageOrder2.entrySet();
                Intrinsics.checkNotNullExpressionValue(iterableEntrySet, "<get-entries>(...)");
                Iterable $this$filter$iv = iterableEntrySet;
                Collection destination$iv$iv3 = new ArrayList();
                for (Object element$iv$iv2 : $this$filter$iv) {
                    Iterable $this$groupBy$iv3 = $this$groupBy$iv2;
                    Map.Entry it2 = (Map.Entry) element$iv$iv2;
                    HashMap pageOrder3 = pageOrder2;
                    int $i$f$groupBy3 = $i$f$groupBy2;
                    if (Intrinsics.areEqual(((Pair) it2.getValue()).getFirst(), c.getNode().getFrameId()) && ((Number) ((Pair) it2.getValue()).getSecond()).intValue() < c.getNode().getOrder()) {
                        destination$iv$iv3.add(element$iv$iv2);
                    }
                    $this$groupBy$iv2 = $this$groupBy$iv3;
                    pageOrder2 = pageOrder3;
                    $i$f$groupBy2 = $i$f$groupBy3;
                }
                $this$groupBy$iv = $this$groupBy$iv2;
                pageOrder = pageOrder2;
                $i$f$groupBy = $i$f$groupBy2;
                Iterable $this$maxByOrNull$iv = (List) destination$iv$iv3;
                Iterator iterator$iv = $this$maxByOrNull$iv.iterator();
                if (iterator$iv.hasNext()) {
                    maxElem$iv = iterator$iv.next();
                    if (iterator$iv.hasNext()) {
                        int maxValue$iv = ((Number) ((Pair) ((Map.Entry) maxElem$iv).getValue()).getSecond()).intValue();
                        while (true) {
                            Object e$iv = iterator$iv.next();
                            int iIntValue2 = ((Number) ((Pair) ((Map.Entry) e$iv).getValue()).getSecond()).intValue();
                            Iterable $this$maxByOrNull$iv2 = $this$maxByOrNull$iv;
                            if (maxValue$iv < iIntValue2) {
                                maxElem$iv = e$iv;
                                maxValue$iv = iIntValue2;
                            }
                            if (!iterator$iv.hasNext()) {
                                break;
                            }
                            $this$maxByOrNull$iv = $this$maxByOrNull$iv2;
                        }
                    }
                } else {
                    maxElem$iv = null;
                }
                Map.Entry entry = (Map.Entry) maxElem$iv;
                Integer num = entry != null ? (Integer) entry.getKey() : null;
                iIntValue = num != null ? num.intValue() : input.getPage().size() - 1;
            }
            Integer numValueOf = Integer.valueOf(iIntValue);
            Object value$iv$iv$iv = destination$iv$iv2.get(numValueOf);
            if (value$iv$iv$iv == null) {
                answer$iv$iv$iv = new ArrayList();
                destination$iv$iv2.put(numValueOf, answer$iv$iv$iv);
            } else {
                answer$iv$iv$iv = value$iv$iv$iv;
            }
            List list$iv$iv = (List) answer$iv$iv$iv;
            list$iv$iv.add(element$iv$iv);
            $this$groupBy$iv2 = $this$groupBy$iv;
            pageOrder2 = pageOrder;
            $i$f$groupBy2 = $i$f$groupBy;
        }
        Map after = destination$iv$iv2;
        ArrayList all = new ArrayList();
        if (input.getPage().isEmpty()) {
            Iterable $this$forEach$iv = extra;
            for (Object element$iv : $this$forEach$iv) {
                all.add(((Extra) element$iv).getItem());
            }
        }
        int i2 = 0;
        for (Object item$iv2 : merged) {
            int index$iv2 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Item item = (Item) item$iv2;
            all.add(item);
            Iterable $this$sortedBy$iv2 = (List) after.get(Integer.valueOf(i2));
            if ($this$sortedBy$iv2 != null && ($this$sortedBy$iv = CollectionsKt.sortedWith($this$sortedBy$iv2, new Comparator() { // from class: com.mibot.core.cap.web.ElementFusion$fuse$lambda$35$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    ElementFusion.Extra it3 = (ElementFusion.Extra) t;
                    ElementFusion.Extra it4 = (ElementFusion.Extra) t2;
                    return ComparisonsKt.compareValues(Integer.valueOf(it3.getNode().getOrder()), Integer.valueOf(it4.getNode().getOrder()));
                }
            })) != null) {
                Iterable $this$forEach$iv2 = $this$sortedBy$iv;
                for (Object element$iv2 : $this$forEach$iv2) {
                    all.add(((Extra) element$iv2).getItem());
                    after = after;
                    merged = merged;
                }
            }
            i2 = index$iv2;
            after = after;
            merged = merged;
        }
        List<Item> listBudget = budget(all, input.getBudget());
        ArrayList elements = new ArrayList(listBudget.size());
        HashMap pageRefs = new HashMap();
        HashMap ids = new HashMap();
        HashMap origins = new HashMap();
        HashMap owners = new HashMap();
        List<Item> $this$forEachIndexed$iv2 = listBudget;
        int index$iv3 = 0;
        for (Object item$iv3 : $this$forEachIndexed$iv2) {
            int index$iv4 = index$iv3 + 1;
            if (index$iv3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Item it3 = (Item) item$iv3;
            Iterable extra2 = extra;
            Iterable $this$forEachIndexed$iv3 = $this$forEachIndexed$iv2;
            String ref2 = "@e" + (index$iv3 + 1);
            UiElement element = it3.getElement();
            elements.add(element.copy((130941 & 1) != 0 ? element.ref : ref2, (130941 & 2) != 0 ? element.role : null, (130941 & 4) != 0 ? element.name : null, (130941 & 8) != 0 ? element.centerX : 0, (130941 & 16) != 0 ? element.centerY : 0, (130941 & 32) != 0 ? element.bounds : null, (130941 & 64) != 0 ? element.resourceId : null, (130941 & 128) != 0 ? element.clickable : false, (130941 & 256) != 0 ? element.editable : false, (130941 & 512) != 0 ? element.scrollable : false, (130941 & 1024) != 0 ? element.hint : false, (130941 & 2048) != 0 ? element.focused : false, (130941 & 4096) != 0 ? element.keyShortcuts : null, (130941 & 8192) != 0 ? element.secret : false, (130941 & 16384) != 0 ? element.placeholder : null, (130941 & 32768) != 0 ? element.searchField : false, (130941 & 65536) != 0 ? element.states : null));
            String r = it3.getPageRef();
            if (r != null) {
                pageRefs.put(ref2, r);
            }
            Integer backendId = it3.getBackendId();
            if (backendId != null) {
                int b = backendId.intValue();
                ids.put(ref2, Integer.valueOf(b));
            }
            Integer ownerId = it3.getOwnerId();
            if (ownerId != null) {
                int o = ownerId.intValue();
                owners.put(ref2, Integer.valueOf(o));
            }
            origins.put(ref2, it3.getOrigin());
            index$iv3 = index$iv4;
            extra = extra2;
            $this$forEachIndexed$iv2 = $this$forEachIndexed$iv3;
        }
        return new Result(elements, pageRefs, ids, origins, owners, all.size() - listBudget.size());
    }

    /* JADX INFO: compiled from: ElementFusion.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0016\u0010\u0010¨\u0006\u0017"}, d2 = {"Lcom/mibot/core/cap/web/ElementFusion$Item;", "", InterfacesKt.DESCRIBED_ELEMENT, "Lcom/mibot/core/uistate/UiElement;", "backendId", "", "pageRef", "", HttpHeaders.ReferrerPolicyValues.ORIGIN, "Lcom/mibot/core/cap/web/ElementFusion$Origin;", "ownerId", "<init>", "(Lcom/mibot/core/uistate/UiElement;Ljava/lang/Integer;Ljava/lang/String;Lcom/mibot/core/cap/web/ElementFusion$Origin;Ljava/lang/Integer;)V", "getElement", "()Lcom/mibot/core/uistate/UiElement;", "getBackendId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPageRef", "()Ljava/lang/String;", "getOrigin", "()Lcom/mibot/core/cap/web/ElementFusion$Origin;", "getOwnerId", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Item {
        private final Integer backendId;
        private final UiElement element;
        private final Origin origin;
        private final Integer ownerId;
        private final String pageRef;

        public Item(UiElement element, Integer backendId, String pageRef, Origin origin, Integer ownerId) {
            Intrinsics.checkNotNullParameter(element, "element");
            Intrinsics.checkNotNullParameter(origin, "origin");
            this.element = element;
            this.backendId = backendId;
            this.pageRef = pageRef;
            this.origin = origin;
            this.ownerId = ownerId;
        }

        public final Integer getBackendId() {
            return this.backendId;
        }

        public final UiElement getElement() {
            return this.element;
        }

        public final Origin getOrigin() {
            return this.origin;
        }

        public final Integer getOwnerId() {
            return this.ownerId;
        }

        public final String getPageRef() {
            return this.pageRef;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ElementFusion.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/cap/web/ElementFusion$Extra;", "", "node", "Lcom/mibot/core/cap/web/ElementFusion$AxNode;", "placeholder", "", "item", "Lcom/mibot/core/cap/web/ElementFusion$Item;", "<init>", "(Lcom/mibot/core/cap/web/ElementFusion$AxNode;Ljava/lang/Integer;Lcom/mibot/core/cap/web/ElementFusion$Item;)V", "getNode", "()Lcom/mibot/core/cap/web/ElementFusion$AxNode;", "getPlaceholder", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getItem", "()Lcom/mibot/core/cap/web/ElementFusion$Item;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class Extra {
        private final Item item;
        private final AxNode node;
        private final Integer placeholder;

        public Extra(AxNode node, Integer placeholder, Item item) {
            Intrinsics.checkNotNullParameter(node, "node");
            Intrinsics.checkNotNullParameter(item, "item");
            this.node = node;
            this.placeholder = placeholder;
            this.item = item;
        }

        public final Item getItem() {
            return this.item;
        }

        public final AxNode getNode() {
            return this.node;
        }

        public final Integer getPlaceholder() {
            return this.placeholder;
        }
    }

    private final UiElement merge(UiElement e, AxNode ax, boolean listener) {
        String name;
        boolean z = true;
        boolean heard = listener && !e.getClickable() && !e.getEditable() && (Intrinsics.areEqual(e.getRole(), "text") || Intrinsics.areEqual(e.getRole(), Verifier.IMAGE));
        UiElement base = heard ? e.copy((130941 & 1) != 0 ? e.ref : null, (130941 & 2) != 0 ? e.role : Intrinsics.areEqual(e.getRole(), "text") ? "button" : e.getRole(), (130941 & 4) != 0 ? e.name : null, (130941 & 8) != 0 ? e.centerX : 0, (130941 & 16) != 0 ? e.centerY : 0, (130941 & 32) != 0 ? e.bounds : null, (130941 & 64) != 0 ? e.resourceId : null, (130941 & 128) != 0 ? e.clickable : true, (130941 & 256) != 0 ? e.editable : false, (130941 & 512) != 0 ? e.scrollable : false, (130941 & 1024) != 0 ? e.hint : false, (130941 & 2048) != 0 ? e.focused : false, (130941 & 4096) != 0 ? e.keyShortcuts : null, (130941 & 8192) != 0 ? e.secret : false, (130941 & 16384) != 0 ? e.placeholder : null, (130941 & 32768) != 0 ? e.searchField : false, (130941 & 65536) != 0 ? e.states : null) : e;
        if (ax == null || ax.getIgnored()) {
            return base;
        }
        String axRole = role(ax.getRole());
        String roleOut = (KEEP_PAGE_ROLES.contains(base.getRole()) || axRole == null || Intrinsics.areEqual(axRole, "frame")) ? base.getRole() : (interactive(axRole) || Intrinsics.areEqual(base.getRole(), "text")) ? axRole : base.getRole();
        String axName = cut(ax.getName());
        boolean valued = base.getEditable() || SetsKt.setOf((Object[]) new String[]{"textbox", "combobox", "slider"}).contains(base.getRole()) || EDIT_ROLES.contains(roleOut);
        if (valued) {
            String name2 = base.getName();
            if (StringsKt.isBlank(name2)) {
                name2 = axName;
            }
            name = name2;
        } else {
            name = !StringsKt.isBlank(axName) ? axName : base.getName();
        }
        boolean disabled = ax.getStates().contains(UiStates.DISABLED);
        boolean readonly = ax.getStates().contains("readonly");
        boolean z2 = !disabled && (base.getClickable() || CLICK_ROLES.contains(roleOut));
        boolean z3 = (disabled || readonly || (!base.getEditable() && (!EDIT_ROLES.contains(roleOut) || !ax.getStates().contains("editable")))) ? false : true;
        if (!base.getFocused() && !ax.getStates().contains("focused")) {
            z = false;
        }
        Set<String> states = base.getStates();
        Iterable $this$filter$iv = ax.getStates();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            boolean heard2 = heard;
            if (UiStates.INSTANCE.getALL().contains(it)) {
                destination$iv$iv.add(element$iv$iv);
            }
            heard = heard2;
        }
        UiElement uiElement = base;
        return uiElement.copy((130941 & 1) != 0 ? uiElement.ref : null, (130941 & 2) != 0 ? uiElement.role : roleOut, (130941 & 4) != 0 ? uiElement.name : name, (130941 & 8) != 0 ? uiElement.centerX : 0, (130941 & 16) != 0 ? uiElement.centerY : 0, (130941 & 32) != 0 ? uiElement.bounds : null, (130941 & 64) != 0 ? uiElement.resourceId : null, (130941 & 128) != 0 ? uiElement.clickable : z2, (130941 & 256) != 0 ? uiElement.editable : z3, (130941 & 512) != 0 ? uiElement.scrollable : false, (130941 & 1024) != 0 ? uiElement.hint : false, (130941 & 2048) != 0 ? uiElement.focused : z, (130941 & 4096) != 0 ? uiElement.keyShortcuts : null, (130941 & 8192) != 0 ? uiElement.secret : false, (130941 & 16384) != 0 ? uiElement.placeholder : null, (130941 & 32768) != 0 ? uiElement.searchField : false, (130941 & 65536) != 0 ? uiElement.states : SetsKt.plus((Set) states, destination$iv$iv));
    }

    /* JADX WARN: Code duplicated, block: B:115:0x03fb A[PHI: r22 r23 r47
      0x03fb: PHI (r22v6 java.util.Iterator) = (r22v4 java.util.Iterator), (r22v7 java.util.Iterator) binds: [B:107:0x03d5, B:112:0x03f6] A[DONT_GENERATE, DONT_INLINE]
      0x03fb: PHI (r23v8 '$i$f$any' int) = (r23v6 '$i$f$any' int), (r23v9 '$i$f$any' int) binds: [B:107:0x03d5, B:112:0x03f6] A[DONT_GENERATE, DONT_INLINE]
      0x03fb: PHI (r47v4 'nodesByFrame' java.util.Map) = (r47v2 'nodesByFrame' java.util.Map), (r47v5 'nodesByFrame' java.util.Map) binds: [B:107:0x03d5, B:112:0x03f6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:118:0x0400 A[LOOP:6: B:95:0x036a->B:118:0x0400, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:202:0x03fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x032e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:85:0x0330 A[LOOP:7: B:62:0x029e->B:85:0x0330, LOOP_END] */
    private final List<Extra> axOnly(Input input) {
        Rect rect;
        Rect vis;
        boolean dup;
        Rect clip;
        boolean z;
        Map nodesByFrame;
        int $i$f$any;
        int $i$f$any2;
        Iterator it;
        boolean z2;
        Object answer$iv$iv$iv;
        ElementFusion elementFusion = this;
        int w = input.getWidth();
        int h = input.getHeight();
        Rect view = new Rect(0.0d, 0.0d, w, h);
        Iterable $this$map$iv = input.getPage();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            UiElement it2 = (UiElement) item$iv$iv;
            destination$iv$iv.add(INSTANCE.rectOf(it2, w, h));
        }
        List pageRects = (List) destination$iv$iv;
        ArrayList out = new ArrayList();
        Iterable keptRects = new ArrayList();
        Iterable $this$groupBy$iv = input.getAx();
        Map destination$iv$iv2 = new LinkedHashMap();
        for (Object element$iv$iv : $this$groupBy$iv) {
            AxNode it3 = (AxNode) element$iv$iv;
            String frameId = it3.getFrameId();
            Object value$iv$iv$iv = destination$iv$iv2.get(frameId);
            if (value$iv$iv$iv == null) {
                answer$iv$iv$iv = new ArrayList();
                destination$iv$iv2.put(frameId, answer$iv$iv$iv);
            } else {
                answer$iv$iv$iv = value$iv$iv$iv;
            }
            List list$iv$iv = (List) answer$iv$iv$iv;
            list$iv$iv.add(element$iv$iv);
            $this$groupBy$iv = $this$groupBy$iv;
        }
        Map $this$mapValues$iv = destination$iv$iv2;
        int $i$f$mapValues = 0;
        Map destination$iv$iv3 = new LinkedHashMap(MapsKt.mapCapacity($this$mapValues$iv.size()));
        Map $this$mapValuesTo$iv$iv = $this$mapValues$iv;
        int $i$f$mapValuesTo = 0;
        Iterable $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
            Map $this$mapValues$iv2 = $this$mapValues$iv;
            Object key = it$iv$iv.getKey();
            int $i$f$mapValues2 = $i$f$mapValues;
            Iterable $this$associateBy$iv = (List) ((Map.Entry) element$iv$iv$iv).getValue();
            Map $this$mapValuesTo$iv$iv2 = $this$mapValuesTo$iv$iv;
            int $i$f$mapValuesTo2 = $i$f$mapValuesTo;
            int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
            LinkedHashMap linkedHashMap = new LinkedHashMap(capacity$iv);
            for (Object element$iv$iv2 : $this$associateBy$iv) {
                Iterable $this$associateBy$iv2 = $this$associateBy$iv;
                AxNode it4 = (AxNode) element$iv$iv2;
                linkedHashMap.put(it4.getId(), element$iv$iv2);
                $this$associateBy$iv = $this$associateBy$iv2;
                capacity$iv = capacity$iv;
            }
            destination$iv$iv3.put(key, linkedHashMap);
            $i$f$mapValuesTo = $i$f$mapValuesTo2;
            $this$mapValues$iv = $this$mapValues$iv2;
            $i$f$mapValues = $i$f$mapValues2;
            $this$mapValuesTo$iv$iv = $this$mapValuesTo$iv$iv2;
        }
        Map nodesByFrame2 = destination$iv$iv3;
        Iterator<Candidate> it5 = candidates(input).iterator();
        while (it5.hasNext()) {
            Candidate c = it5.next();
            Integer backendId = c.getNode().getBackendId();
            if (backendId != null) {
                int id = backendId.intValue();
                Box box = input.getBoxes().get(Integer.valueOf(id));
                if (box != null) {
                    Boolean top = input.getOnTop().get(Integer.valueOf(id));
                    if (c.getPlaceholder() != null || Intrinsics.areEqual((Object) top, (Object) true)) {
                        if (c.getPlaceholder() == null || !Intrinsics.areEqual((Object) top, (Object) false)) {
                            Integer placeholder = c.getPlaceholder();
                            if (placeholder != null) {
                                int it6 = placeholder.intValue();
                                rect = (Rect) pageRects.get(it6);
                                if (rect == null) {
                                    rect = view;
                                }
                            } else {
                                rect = view;
                            }
                            Rect clip2 = rect;
                            Rect raw = new Rect(box.getL() * input.getScale(), box.getT() * input.getScale(), box.getR() * input.getScale(), box.getB() * input.getScale());
                            Rect rectIntersect = raw.intersect(clip2);
                            if (rectIntersect == null || (vis = rectIntersect.intersect(view)) == null) {
                                elementFusion = this;
                                view = view;
                                it5 = it5;
                                out = out;
                                nodesByFrame2 = nodesByFrame2;
                                pageRects = pageRects;
                                w = w;
                                h = h;
                            } else if (vis.getR() - vis.getL() < 1.0d) {
                                elementFusion = this;
                            } else if (vis.getB() - vis.getT() >= 1.0d) {
                                Rect view2 = view;
                                String roleOut = elementFusion.role(c.getNode().getRole());
                                if (roleOut == null) {
                                    view = view2;
                                } else {
                                    Iterator<Candidate> it7 = it5;
                                    String name = elementFusion.cut(c.getNode().getName());
                                    Iterable $this$any$iv = CollectionsKt.getIndices(input.getPage());
                                    if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                                        out = out;
                                        id = id;
                                        dup = false;
                                        pageRects = pageRects;
                                    } else {
                                        Iterator it8 = $this$any$iv.iterator();
                                        while (true) {
                                            if (!it8.hasNext()) {
                                                out = out;
                                                id = id;
                                                pageRects = pageRects;
                                                dup = false;
                                                break;
                                            }
                                            int element$iv = ((IntIterator) it8).nextInt();
                                            Iterable $this$any$iv2 = $this$any$iv;
                                            Iterator it9 = it8;
                                            UiElement e = input.getPage().get(element$iv);
                                            Boolean top2 = top;
                                            if (input.getPageIds().get(element$iv) == null) {
                                                clip = clip2;
                                                if (!Intrinsics.areEqual(e.getRole(), "frame")) {
                                                    Rect r = (Rect) pageRects.get(element$iv);
                                                    pageRects = pageRects;
                                                    out = out;
                                                    id = id;
                                                    z = r.contains(vis.getCx(), vis.getCy()) && (StringsKt.equals(e.getName(), name, true) || ((e.getClickable() || e.getEditable()) && r.iou(vis) > 0.5d));
                                                }
                                                if (z) {
                                                    dup = true;
                                                    break;
                                                }
                                                pageRects = pageRects;
                                                $this$any$iv = $this$any$iv2;
                                                it8 = it9;
                                                top = top2;
                                                clip2 = clip;
                                                out = out;
                                                id = id;
                                            } else {
                                                clip = clip2;
                                            }
                                            z = false;
                                            if (z) {
                                                dup = true;
                                                break;
                                            }
                                            pageRects = pageRects;
                                            $this$any$iv = $this$any$iv2;
                                            it8 = it9;
                                            top = top2;
                                            clip2 = clip;
                                            out = out;
                                            id = id;
                                        }
                                    }
                                    if (dup) {
                                        elementFusion = this;
                                        view = view2;
                                        it5 = it7;
                                        out = out;
                                        pageRects = pageRects;
                                    } else {
                                        Iterable $this$any$iv3 = keptRects;
                                        int $i$f$any3 = 0;
                                        if (($this$any$iv3 instanceof Collection) && ((Collection) $this$any$iv3).isEmpty()) {
                                            nodesByFrame = nodesByFrame2;
                                            $i$f$any = 0;
                                        } else {
                                            Iterator it10 = $this$any$iv3.iterator();
                                            while (true) {
                                                if (!it10.hasNext()) {
                                                    nodesByFrame = nodesByFrame2;
                                                    $i$f$any = 0;
                                                    break;
                                                }
                                                Pair pair = (Pair) it10.next();
                                                Extra k = (Extra) pair.component1();
                                                Rect r2 = (Rect) pair.component2();
                                                boolean dup2 = dup;
                                                Iterable $this$any$iv4 = $this$any$iv3;
                                                boolean sameName = StringsKt.equals(k.getItem().getElement().getName(), name, true);
                                                if (sameName || StringsKt.isBlank(name)) {
                                                    ElementFusion elementFusion2 = INSTANCE;
                                                    $i$f$any2 = $i$f$any3;
                                                    Map<String, AxNode> mapEmptyMap = (Map) nodesByFrame2.get(c.getNode().getFrameId());
                                                    if (mapEmptyMap == null) {
                                                        mapEmptyMap = MapsKt.emptyMap();
                                                    }
                                                    nodesByFrame = nodesByFrame2;
                                                    it = it10;
                                                    if (elementFusion2.isAncestor(mapEmptyMap, k.getNode(), c.getNode())) {
                                                        z2 = true;
                                                    }
                                                    if (z2) {
                                                        $i$f$any = 1;
                                                        break;
                                                    }
                                                    $this$any$iv3 = $this$any$iv4;
                                                    it10 = it;
                                                    $i$f$any3 = $i$f$any2;
                                                    dup = dup2;
                                                    nodesByFrame2 = nodesByFrame;
                                                } else {
                                                    $i$f$any2 = $i$f$any3;
                                                    nodesByFrame = nodesByFrame2;
                                                    it = it10;
                                                }
                                                if (sameName && Intrinsics.areEqual(k.getItem().getElement().getRole(), roleOut) && r2.iou(vis) > 0.8d) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                if (z2) {
                                                    $i$f$any = 1;
                                                    break;
                                                }
                                                $this$any$iv3 = $this$any$iv4;
                                                it10 = it;
                                                $i$f$any3 = $i$f$any2;
                                                dup = dup2;
                                                nodesByFrame2 = nodesByFrame;
                                            }
                                        }
                                        if ($i$f$any == 0) {
                                            boolean disabled = c.getNode().getStates().contains(UiStates.DISABLED);
                                            int l = MathKt.roundToInt(vis.getL());
                                            int t = MathKt.roundToInt(vis.getT());
                                            int r3 = MathKt.roundToInt(vis.getR());
                                            int b = MathKt.roundToInt(vis.getB());
                                            List pageRects2 = pageRects;
                                            int iCoerceIn = RangesKt.coerceIn((l + r3) / 2, 0, Math.max(0, w - 1));
                                            int iCoerceIn2 = RangesKt.coerceIn((t + b) / 2, 0, Math.max(0, h - 1));
                                            List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(ScreenPortKt.normalize(l, w)), Integer.valueOf(ScreenPortKt.normalize(t, h)), Integer.valueOf(ScreenPortKt.normalize(r3, w)), Integer.valueOf(ScreenPortKt.normalize(b, h))});
                                            boolean z3 = !disabled && CLICK_ROLES.contains(roleOut);
                                            boolean z4 = (disabled || c.getNode().getStates().contains("readonly") || !EDIT_ROLES.contains(roleOut)) ? false : true;
                                            boolean zContains = c.getNode().getStates().contains("focused");
                                            Iterable $this$filter$iv = c.getNode().getStates();
                                            int w2 = w;
                                            Collection destination$iv$iv4 = new ArrayList();
                                            for (Object element$iv$iv3 : $this$filter$iv) {
                                                int h2 = h;
                                                int l2 = l;
                                                String it11 = (String) element$iv$iv3;
                                                int t2 = t;
                                                if (UiStates.INSTANCE.getALL().contains(it11)) {
                                                    destination$iv$iv4.add(element$iv$iv3);
                                                }
                                                h = h2;
                                                l = l2;
                                                t = t2;
                                            }
                                            int h3 = h;
                                            UiElement el = new UiElement("", roleOut, name, iCoerceIn, iCoerceIn2, listListOf, null, z3, z4, false, false, zContains, null, (disabled || c.getNode().getStates().contains("readonly") || !EDIT_ROLES.contains(roleOut)) ? false : true, null, false, CollectionsKt.toSet((List) destination$iv$iv4), 54272, null);
                                            Extra x = new Extra(c.getNode(), c.getPlaceholder(), new Item(el, Integer.valueOf(id), null, Origin.AX, c.getOwnerId()));
                                            out.add(x);
                                            ((Collection) keptRects).add(TuplesKt.to(x, vis));
                                            elementFusion = this;
                                            view = view2;
                                            it5 = it7;
                                            out = out;
                                            nodesByFrame2 = nodesByFrame;
                                            pageRects = pageRects2;
                                            w = w2;
                                            h = h3;
                                        } else {
                                            elementFusion = this;
                                            view = view2;
                                            it5 = it7;
                                            out = out;
                                            nodesByFrame2 = nodesByFrame;
                                            pageRects = pageRects;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                elementFusion = this;
            }
        }
        return out;
    }

    private final boolean isAncestor(Map<String, AxNode> nodes, AxNode outer, AxNode inner) {
        if (!Intrinsics.areEqual(outer.getFrameId(), inner.getFrameId())) {
            return false;
        }
        String p0 = inner.getParent();
        AxNode p = p0 != null ? nodes.get(p0) : null;
        int hops = 0;
        while (p != null) {
            int hops2 = hops + 1;
            if (hops >= 256) {
                break;
            }
            if (Intrinsics.areEqual(p.getId(), outer.getId())) {
                return true;
            }
            String p1 = p.getParent();
            p = p1 != null ? nodes.get(p1) : null;
            hops = hops2;
        }
        return false;
    }

    private final List<Item> budget(List<Item> all, int budget) {
        if (all.size() <= budget) {
            return all;
        }
        HashSet drop = new HashSet();
        int need = all.size() - RangesKt.coerceAtLeast(budget, 0);
        for (int t = 0; t < 3; t++) {
            int size = all.size() - 1;
            if (size >= 0) {
                do {
                    int i = size;
                    size--;
                    if (need == 0) {
                        break;
                    }
                    if (budget$tier(all.get(i).getElement()) == t) {
                        drop.add(Integer.valueOf(i));
                        need--;
                    }
                } while (size >= 0);
            }
        }
        List<Item> $this$filterIndexed$iv = all;
        Collection destination$iv$iv = new ArrayList();
        int index$iv$iv$iv = 0;
        for (Object item$iv$iv$iv : $this$filterIndexed$iv) {
            int index$iv$iv$iv2 = index$iv$iv$iv + 1;
            if (index$iv$iv$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (!drop.contains(Integer.valueOf(index$iv$iv$iv))) {
                destination$iv$iv.add(item$iv$iv$iv);
            }
            index$iv$iv$iv = index$iv$iv$iv2;
        }
        return (List) destination$iv$iv;
    }

    private static final int budget$tier(UiElement e) {
        if (e.getMeaningful()) {
            return (e.getClickable() || e.getEditable() || e.getScrollable()) ? 2 : 1;
        }
        return 0;
    }

    private final String cut(String s) {
        String c = StringsKt.trim((CharSequence) new Regex("\\s+").replace(s, StringUtils.SPACE)).toString();
        if (c.length() <= 80) {
            return c;
        }
        String strSubstring = c.substring(0, 80);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: compiled from: ElementFusion.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0013\u001a\u00020\u0000J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0003J\b\u0010\u0018\u001a\u00020\u0003H\u0002J\u000e\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0000J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J1\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00152\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u000e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\nR\u0011\u0010\u0010\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\n¨\u0006%"}, d2 = {"Lcom/mibot/core/cap/web/ElementFusion$Rect;", "", "l", "", "t", "r", "b", "<init>", "(DDDD)V", "getL", "()D", "getT", "getR", "getB", "cx", "getCx", "cy", "getCy", "intersect", "o", "contains", "", "x", "y", "area", "iou", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class Rect {
        private final double b;
        private final double l;
        private final double r;
        private final double t;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final double getL() {
            return this.l;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final double getT() {
            return this.t;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final double getR() {
            return this.r;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final double getB() {
            return this.b;
        }

        public final Rect copy(double l, double t, double r, double b) {
            return new Rect(l, t, r, b);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rect)) {
                return false;
            }
            Rect rect = (Rect) other;
            return Double.compare(this.l, rect.l) == 0 && Double.compare(this.t, rect.t) == 0 && Double.compare(this.r, rect.r) == 0 && Double.compare(this.b, rect.b) == 0;
        }

        public int hashCode() {
            return (((((Double.hashCode(this.l) * 31) + Double.hashCode(this.t)) * 31) + Double.hashCode(this.r)) * 31) + Double.hashCode(this.b);
        }

        public String toString() {
            return "Rect(l=" + this.l + ", t=" + this.t + ", r=" + this.r + ", b=" + this.b + ")";
        }

        public Rect(double l, double t, double r, double b) {
            this.l = l;
            this.t = t;
            this.r = r;
            this.b = b;
        }

        public final double getB() {
            return this.b;
        }

        public final double getL() {
            return this.l;
        }

        public final double getR() {
            return this.r;
        }

        public final double getT() {
            return this.t;
        }

        public final double getCx() {
            return (this.l + this.r) / ((double) 2);
        }

        public final double getCy() {
            return (this.t + this.b) / ((double) 2);
        }

        public final Rect intersect(Rect o) {
            Intrinsics.checkNotNullParameter(o, "o");
            double nl = Math.max(this.l, o.l);
            double nt = Math.max(this.t, o.t);
            double nr = Math.min(this.r, o.r);
            double nb = Math.min(this.b, o.b);
            if (nr <= nl || nb <= nt) {
                return null;
            }
            return new Rect(nl, nt, nr, nb);
        }

        public final boolean contains(double x, double y) {
            return x >= this.l && x <= this.r && y >= this.t && y <= this.b;
        }

        private final double area() {
            return Math.max(0.0d, this.r - this.l) * Math.max(0.0d, this.b - this.t);
        }

        public final double iou(Rect o) {
            Intrinsics.checkNotNullParameter(o, "o");
            Rect rectIntersect = intersect(o);
            if (rectIntersect == null) {
                return 0.0d;
            }
            double i = rectIntersect.area();
            double u = (area() + o.area()) - i;
            if (u <= 0.0d) {
                return 0.0d;
            }
            return i / u;
        }
    }

    private static final double rectOf$dx(int $w, int v) {
        return ((double) (RangesKt.coerceAtLeast($w - 1, 1) * v)) / 999.0d;
    }

    private static final double rectOf$dy(int $h, int v) {
        return ((double) (RangesKt.coerceAtLeast($h - 1, 1) * v)) / 999.0d;
    }

    private final Rect rectOf(UiElement e, int w, int h) {
        return new Rect(rectOf$dx(w, e.getBounds().get(0).intValue()), rectOf$dy(h, e.getBounds().get(1).intValue()), rectOf$dx(w, e.getBounds().get(2).intValue()), rectOf$dy(h, e.getBounds().get(3).intValue()));
    }
}
