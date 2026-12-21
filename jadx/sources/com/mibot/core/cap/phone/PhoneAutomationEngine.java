package com.mibot.core.cap.phone;

import androidx.autofill.HintConstants;
import com.google.android.gms.actions.SearchIntents;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.uistate.InterfacesKt;
import com.mibot.core.uistate.ScreenFamily;
import com.mibot.core.uistate.ScreenSnapshot;
import com.mibot.core.uistate.UiElement;
import com.mibot.core.uistate.UiTreeNode;
import com.mibot.core.uistate.UiWindowTree;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: PhoneAutomationEngine.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¨\u0006\u0013"}, d2 = {"Lcom/mibot/core/cap/phone/PhoneAutomationEngine;", "", "<init>", "()V", "find", "Lkotlinx/serialization/json/JsonObject;", "screen", "Lcom/mibot/core/uistate/ScreenSnapshot;", SearchIntents.EXTRA_QUERY, "Lcom/mibot/core/cap/phone/PhoneAutomationEngine$Query;", "limit", "", "appendPage", "", "", "accumulated", "page", "prependPage", "Query", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoneAutomationEngine {
    public static final PhoneAutomationEngine INSTANCE = new PhoneAutomationEngine();

    /* JADX INFO: compiled from: PhoneAutomationEngine.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/cap/phone/PhoneAutomationEngine$Query;", "", "text", "", "resourceId", InterfacesKt.DESCRIBED_ROLE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getResourceId", "getRole", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Query {
        private final String resourceId;
        private final String role;
        private final String text;

        public Query() {
            this(null, null, null, 7, null);
        }

        public static /* synthetic */ Query copy$default(Query query, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = query.text;
            }
            if ((i & 2) != 0) {
                str2 = query.resourceId;
            }
            if ((i & 4) != 0) {
                str3 = query.role;
            }
            return query.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getResourceId() {
            return this.resourceId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getRole() {
            return this.role;
        }

        public final Query copy(String text, String resourceId, String role) {
            return new Query(text, resourceId, role);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Query)) {
                return false;
            }
            Query query = (Query) other;
            return Intrinsics.areEqual(this.text, query.text) && Intrinsics.areEqual(this.resourceId, query.resourceId) && Intrinsics.areEqual(this.role, query.role);
        }

        public int hashCode() {
            return ((((this.text == null ? 0 : this.text.hashCode()) * 31) + (this.resourceId == null ? 0 : this.resourceId.hashCode())) * 31) + (this.role != null ? this.role.hashCode() : 0);
        }

        public String toString() {
            return "Query(text=" + this.text + ", resourceId=" + this.resourceId + ", role=" + this.role + ")";
        }

        public Query(String text, String resourceId, String role) {
            this.text = text;
            this.resourceId = resourceId;
            this.role = role;
        }

        public /* synthetic */ Query(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
        }

        public final String getResourceId() {
            return this.resourceId;
        }

        public final String getRole() {
            return this.role;
        }

        public final String getText() {
            return this.text;
        }
    }

    private PhoneAutomationEngine() {
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:40:0x0113  */
    /* JADX WARN: Code duplicated, block: B:42:0x0120  */
    /* JADX WARN: Code duplicated, block: B:44:0x0144  */
    /* JADX WARN: Code duplicated, block: B:47:0x0153  */
    /* JADX WARN: Code duplicated, block: B:50:0x0162  */
    /* JADX WARN: Code duplicated, block: B:53:0x0171  */
    /* JADX WARN: Code duplicated, block: B:54:0x017a  */
    /* JADX WARN: Code duplicated, block: B:58:0x01a0 A[LOOP:3: B:56:0x019a->B:58:0x01a0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x01de  */
    /* JADX WARN: Code duplicated, block: B:62:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:65:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:67:0x0203  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r8v4, types: [int] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    public final JsonObject find(ScreenSnapshot screen, Query query, int limit) {
        ?? r2;
        ?? r3;
        JsonObjectBuilder builder$iv;
        String it;
        Iterable $this$map$iv;
        Collection destination$iv$iv;
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(query, "query");
        List matches = new ArrayList();
        Ref.IntRef total = new Ref.IntRef();
        Iterator it2 = screen.getWindows().iterator();
        while (true) {
            char c = 0;
            char c2 = 1;
            if (!it2.hasNext()) {
                break;
            }
            Object element$iv = it2.next();
            UiWindowTree window = (UiWindowTree) element$iv;
            for (Object element$iv2 : window.getNodes()) {
                String[] strArr = new String[2];
                strArr[c] = window.getTitle();
                strArr[c2] = window.getPackageName();
                find$visit(query, total, matches, limit, (UiTreeNode) element$iv2, CollectionsKt.listOfNotNull((Object[]) strArr), null, null);
                c2 = c2;
                c = 0;
            }
        }
        ?? r15 = 1;
        if (screen.getWindows().isEmpty()) {
            Iterable $this$forEach$iv = screen.getElements();
            for (Object element$iv3 : $this$forEach$iv) {
                UiElement e = (UiElement) element$iv3;
                if (query.getText() != null && (e.getSecret() || !StringsKt.contains(e.getName(), query.getText(), (boolean) r15))) {
                    $this$forEach$iv = $this$forEach$iv;
                    r3 = r15;
                } else if (query.getResourceId() != null) {
                    String resourceId = e.getResourceId();
                    if (((resourceId == null || StringsKt.contains(resourceId, query.getResourceId(), (boolean) r15) != r15) ? 0 : r15) == 0) {
                        $this$forEach$iv = $this$forEach$iv;
                        r3 = r15;
                    } else if (query.getRole() != null) {
                        total.element += r15;
                        if (matches.size() < limit) {
                            List list = matches;
                            builder$iv = new JsonObjectBuilder();
                            JsonElementBuildersKt.put(builder$iv, "ref", e.getRef());
                            JsonElementBuildersKt.put(builder$iv, InterfacesKt.DESCRIBED_ROLE, e.getRole());
                            if (e.getClickable()) {
                                JsonElementBuildersKt.put(builder$iv, "actionRef", e.getRef());
                            }
                            if (e.getEditable()) {
                                JsonElementBuildersKt.put(builder$iv, "editRef", e.getRef());
                            }
                            if (!e.getSecret()) {
                                JsonElementBuildersKt.put(builder$iv, HintConstants.AUTOFILL_HINT_NAME, e.getName());
                            }
                            it = e.getResourceId();
                            if (it != null) {
                                JsonElementBuildersKt.put(builder$iv, "resourceId", it);
                            }
                            $this$map$iv = e.getBounds();
                            destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                            for (Object item$iv$iv : $this$map$iv) {
                                Number p0 = (Number) item$iv$iv;
                                destination$iv$iv.add(JsonElementKt.JsonPrimitive(p0));
                                $this$map$iv = $this$map$iv;
                            }
                            builder$iv.put("bounds", new JsonArray((List) destination$iv$iv));
                            builder$iv.put("parents", new JsonArray(CollectionsKt.emptyList()));
                            if (e.getClickable()) {
                                r3 = 1;
                                JsonElementBuildersKt.put(builder$iv, "clickable", (Boolean) true);
                            } else {
                                r3 = 1;
                            }
                            if (e.getEditable()) {
                                JsonElementBuildersKt.put(builder$iv, "editable", Boolean.valueOf((boolean) r3));
                            }
                            list.add(builder$iv.build());
                        } else {
                            $this$forEach$iv = $this$forEach$iv;
                            r3 = r15;
                        }
                    } else {
                        total.element += r15;
                        if (matches.size() < limit) {
                            List list2 = matches;
                            builder$iv = new JsonObjectBuilder();
                            JsonElementBuildersKt.put(builder$iv, "ref", e.getRef());
                            JsonElementBuildersKt.put(builder$iv, InterfacesKt.DESCRIBED_ROLE, e.getRole());
                            if (e.getClickable()) {
                                JsonElementBuildersKt.put(builder$iv, "actionRef", e.getRef());
                            }
                            if (e.getEditable()) {
                                JsonElementBuildersKt.put(builder$iv, "editRef", e.getRef());
                            }
                            if (!e.getSecret()) {
                                JsonElementBuildersKt.put(builder$iv, HintConstants.AUTOFILL_HINT_NAME, e.getName());
                            }
                            it = e.getResourceId();
                            if (it != null) {
                                JsonElementBuildersKt.put(builder$iv, "resourceId", it);
                            }
                            $this$map$iv = e.getBounds();
                            destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                            while (r21.hasNext()) {
                                Number p1 = (Number) item$iv$iv;
                                destination$iv$iv.add(JsonElementKt.JsonPrimitive(p1));
                                $this$map$iv = $this$map$iv;
                            }
                            builder$iv.put("bounds", new JsonArray((List) destination$iv$iv));
                            builder$iv.put("parents", new JsonArray(CollectionsKt.emptyList()));
                            if (e.getClickable()) {
                                r3 = 1;
                                JsonElementBuildersKt.put(builder$iv, "clickable", (Boolean) true);
                            } else {
                                r3 = 1;
                            }
                            if (e.getEditable()) {
                                JsonElementBuildersKt.put(builder$iv, "editable", Boolean.valueOf((boolean) r3));
                            }
                            list2.add(builder$iv.build());
                        } else {
                            $this$forEach$iv = $this$forEach$iv;
                            r3 = r15;
                        }
                    }
                } else if (query.getRole() != null || StringsKt.contains(e.getRole(), query.getRole(), (boolean) r15)) {
                    total.element += r15;
                    if (matches.size() < limit) {
                        List list3 = matches;
                        builder$iv = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(builder$iv, "ref", e.getRef());
                        JsonElementBuildersKt.put(builder$iv, InterfacesKt.DESCRIBED_ROLE, e.getRole());
                        if (e.getClickable()) {
                            JsonElementBuildersKt.put(builder$iv, "actionRef", e.getRef());
                        }
                        if (e.getEditable()) {
                            JsonElementBuildersKt.put(builder$iv, "editRef", e.getRef());
                        }
                        if (!e.getSecret()) {
                            JsonElementBuildersKt.put(builder$iv, HintConstants.AUTOFILL_HINT_NAME, e.getName());
                        }
                        it = e.getResourceId();
                        if (it != null) {
                            JsonElementBuildersKt.put(builder$iv, "resourceId", it);
                        }
                        $this$map$iv = e.getBounds();
                        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                        while (r21.hasNext()) {
                            Number p2 = (Number) item$iv$iv;
                            destination$iv$iv.add(JsonElementKt.JsonPrimitive(p2));
                            $this$map$iv = $this$map$iv;
                        }
                        builder$iv.put("bounds", new JsonArray((List) destination$iv$iv));
                        builder$iv.put("parents", new JsonArray(CollectionsKt.emptyList()));
                        if (e.getClickable()) {
                            r3 = 1;
                            JsonElementBuildersKt.put(builder$iv, "clickable", (Boolean) true);
                        } else {
                            r3 = 1;
                        }
                        if (e.getEditable()) {
                            JsonElementBuildersKt.put(builder$iv, "editable", Boolean.valueOf((boolean) r3));
                        }
                        list3.add(builder$iv.build());
                    } else {
                        $this$forEach$iv = $this$forEach$iv;
                        r3 = r15;
                    }
                } else {
                    $this$forEach$iv = $this$forEach$iv;
                    r3 = r15;
                }
                r15 = r3;
                $this$forEach$iv = $this$forEach$iv;
            }
            r2 = r15;
        } else {
            r2 = 1;
        }
        JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv2, "snapshotId", screen.getSnapshotId());
        String packageName = screen.getPackageName();
        if (packageName == null) {
            packageName = screen.getUnreadableApp();
        }
        JsonElementBuildersKt.put(builder$iv2, ScreenFamily.APP_PLACE, packageName);
        JsonElementBuildersKt.put(builder$iv2, "total", Integer.valueOf(total.element));
        JsonElementBuildersKt.put(builder$iv2, "truncated", Boolean.valueOf((boolean) (total.element > matches.size() ? r2 : 0)));
        builder$iv2.put("matches", new JsonArray(matches));
        return builder$iv2.build();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:40:0x00db  */
    private static final void find$visit(Query $query, Ref.IntRef total, List<JsonObject> list, int $limit, UiTreeNode node, List<String> list2, String clickableParent, String editableParent) {
        String ref;
        String ref2;
        boolean z;
        Object element$iv;
        String it;
        boolean z2;
        if (!node.getClickable() || (ref = node.getRef()) == null) {
            ref = clickableParent;
        }
        String clickRef = ref;
        if (!node.getEditable() || (ref2 = node.getRef()) == null) {
            ref2 = editableParent;
        }
        String editRef = ref2;
        String[] strArr = new String[3];
        String text = node.getText();
        if (node.getSecret()) {
            text = null;
        }
        strArr[0] = text;
        strArr[1] = node.getDescription();
        strArr[2] = node.getHintText();
        Iterable $this$filter$iv = CollectionsKt.listOfNotNull((Object[]) strArr);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String p0 = (String) element$iv$iv;
            if (!StringsKt.isBlank(p0)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        String label = CollectionsKt.joinToString$default((List) destination$iv$iv, StringUtils.SPACE, null, null, 0, null, null, 62, null);
        if ($query.getText() != null && !StringsKt.contains((CharSequence) label, (CharSequence) $query.getText(), true)) {
            z = false;
        } else if ($query.getResourceId() != null) {
            String resourceId = node.getResourceId();
            if (resourceId != null && StringsKt.contains((CharSequence) resourceId, (CharSequence) $query.getResourceId(), true)) {
                if ($query.getRole() != null) {
                }
                z = true;
            } else {
                z = false;
            }
        } else if ($query.getRole() != null || StringsKt.contains((CharSequence) node.getRole(), (CharSequence) $query.getRole(), true)) {
            z = true;
        } else {
            z = false;
        }
        boolean hit = z;
        if (hit) {
            total.element++;
            if (list.size() < $limit) {
                List<JsonObject> list3 = list;
                JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                String it2 = node.getRef();
                if (it2 != null) {
                    JsonElementBuildersKt.put(builder$iv, "ref", it2);
                }
                if (clickRef != null) {
                    JsonElementBuildersKt.put(builder$iv, "actionRef", clickRef);
                }
                if (editRef != null) {
                    JsonElementBuildersKt.put(builder$iv, "editRef", editRef);
                }
                JsonElementBuildersKt.put(builder$iv, InterfacesKt.DESCRIBED_ROLE, node.getRole());
                if (!StringsKt.isBlank(label) && !node.getSecret()) {
                    JsonElementBuildersKt.put(builder$iv, HintConstants.AUTOFILL_HINT_NAME, label);
                }
                String it3 = node.getResourceId();
                if (it3 != null) {
                    JsonElementBuildersKt.put(builder$iv, "resourceId", it3);
                }
                Iterable $this$map$iv = node.getBounds();
                Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    Number p1 = (Number) item$iv$iv;
                    destination$iv$iv2.add(JsonElementKt.JsonPrimitive(p1));
                }
                builder$iv.put("bounds", new JsonArray((List) destination$iv$iv2));
                List<String> $this$map$iv2 = list2;
                Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                for (Object item$iv$iv2 : $this$map$iv2) {
                    String p2 = (String) item$iv$iv2;
                    destination$iv$iv3.add(JsonElementKt.JsonPrimitive(p2));
                    $this$map$iv2 = $this$map$iv2;
                }
                builder$iv.put("parents", new JsonArray((List) destination$iv$iv3));
                if (node.getClickable()) {
                    z2 = true;
                    JsonElementBuildersKt.put(builder$iv, "clickable", (Boolean) true);
                } else {
                    z2 = true;
                }
                if (node.getEditable()) {
                    JsonElementBuildersKt.put(builder$iv, "editable", Boolean.valueOf(z2));
                }
                if (node.getScrollable()) {
                    JsonElementBuildersKt.put(builder$iv, "scrollable", Boolean.valueOf(z2));
                }
                if (!node.getEnabled()) {
                    JsonElementBuildersKt.put(builder$iv, "enabled", (Boolean) false);
                }
                list3.add(builder$iv.build());
            }
        }
        List<String> list4 = list2;
        String[] strArr2 = new String[3];
        String text2 = node.getText();
        if (node.getSecret()) {
            text2 = null;
        }
        strArr2[0] = text2;
        strArr2[1] = node.getDescription();
        strArr2[2] = node.getResourceId();
        Iterable $this$firstOrNull$iv = CollectionsKt.listOfNotNull((Object[]) strArr2);
        Iterator it4 = $this$firstOrNull$iv.iterator();
        do {
            if (!it4.hasNext()) {
                element$iv = null;
                break;
            } else {
                element$iv = it4.next();
                it = (String) element$iv;
            }
        } while (StringsKt.isBlank(it));
        String str = (String) element$iv;
        String strTake = str != null ? StringsKt.take(str, 100) : null;
        if (strTake == null) {
            strTake = "";
        }
        Iterable $this$filter$iv2 = CollectionsKt.plus((Collection<? extends String>) list4, strTake);
        Collection destination$iv$iv4 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            String p3 = (String) element$iv$iv2;
            if (!StringsKt.isBlank(p3)) {
                destination$iv$iv4.add(element$iv$iv2);
            }
        }
        List next = CollectionsKt.takeLast((List) destination$iv$iv4, 8);
        Iterable $this$forEach$iv = node.getChildren();
        for (Object element$iv2 : $this$forEach$iv) {
            UiTreeNode it5 = (UiTreeNode) element$iv2;
            find$visit($query, total, list, $limit, it5, next, clickRef, editRef);
        }
    }

    public final List<String> appendPage(List<String> accumulated, List<String> page) {
        Object element$iv;
        int n;
        Intrinsics.checkNotNullParameter(accumulated, "accumulated");
        Intrinsics.checkNotNullParameter(page, "page");
        if (page.isEmpty()) {
            return accumulated;
        }
        Iterable $this$firstOrNull$iv = RangesKt.downTo(Math.min(accumulated.size(), page.size()), 1);
        Iterator<Integer> it = $this$firstOrNull$iv.iterator();
        do {
            if (!it.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it.next();
            n = ((Number) element$iv).intValue();
        } while (!Intrinsics.areEqual(CollectionsKt.takeLast(accumulated, n), CollectionsKt.take(page, n)));
        Integer num = (Integer) element$iv;
        int overlap = num != null ? num.intValue() : 0;
        return CollectionsKt.plus((Collection) accumulated, (Iterable) CollectionsKt.drop(page, overlap));
    }

    public final List<String> prependPage(List<String> accumulated, List<String> page) {
        Object element$iv;
        int n;
        Intrinsics.checkNotNullParameter(accumulated, "accumulated");
        Intrinsics.checkNotNullParameter(page, "page");
        if (page.isEmpty()) {
            return accumulated;
        }
        Iterable $this$firstOrNull$iv = RangesKt.downTo(Math.min(accumulated.size(), page.size()), 1);
        Iterator<Integer> it = $this$firstOrNull$iv.iterator();
        do {
            if (!it.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it.next();
            n = ((Number) element$iv).intValue();
        } while (!Intrinsics.areEqual(CollectionsKt.takeLast(page, n), CollectionsKt.take(accumulated, n)));
        Integer num = (Integer) element$iv;
        int overlap = num != null ? num.intValue() : 0;
        return CollectionsKt.plus((Collection) CollectionsKt.dropLast(page, overlap), (Iterable) accumulated);
    }
}
