package com.openminis.app.debug;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.text.AnnotatedString;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DebugInspectorMethods.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes27.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001FB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u0004\u0018\u0001H\t\"\u0004\b\u0000\u0010\t*\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\t0\fH\u0002¢\u0006\u0002\u0010\rJ\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010\u0014J&\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006H\u0086@¢\u0006\u0002\u0010\u0018J \u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0006H\u0086@¢\u0006\u0002\u0010\u001cJ.\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020!H\u0086@¢\u0006\u0002\u0010\"J \u0010#\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\"\u0010'\u001a\u0004\u0018\u00010\u001a2\u0006\u0010(\u001a\u00020)2\u0006\u0010&\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J(\u0010*\u001a\u00020+2\u0006\u0010$\u001a\u00020%2\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u000fH\u0002J(\u0010-\u001a\u00020+2\u0006\u0010(\u001a\u00020)2\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u000fH\u0002J \u0010.\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020%2\u0006\u0010/\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006H\u0002J \u00100\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020)2\u0006\u0010/\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006H\u0002J\u0018\u00101\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020%2\u0006\u00102\u001a\u00020\u001eH\u0002J\u0018\u00103\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020)2\u0006\u00102\u001a\u00020\u001eH\u0002J\u0010\u00104\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020%H\u0002J\u0012\u00105\u001a\u0004\u0018\u00010)2\u0006\u00106\u001a\u00020%H\u0002J\u0012\u00107\u001a\u0004\u0018\u00010\u00012\u0006\u0010$\u001a\u00020%H\u0002J\u0010\u00108\u001a\u00020\u00062\u0006\u0010$\u001a\u00020%H\u0002J\u0010\u00108\u001a\u00020\u00062\u0006\u0010(\u001a\u00020)H\u0002J\u0010\u00109\u001a\u00020:2\u0006\u0010$\u001a\u00020%H\u0002J\u0010\u0010;\u001a\u00020\u001a2\u0006\u0010<\u001a\u00020:H\u0002J(\u0010=\u001a\u00020+2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010<\u001a\u00020:2\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010>\u001a\u00020?H\u0002J\u0010\u0010@\u001a\u00020\u00132\u0006\u0010A\u001a\u00020\u0006H\u0002J\"\u0010B\u001a\u0002H\t\"\u0004\b\u0000\u0010\t2\f\u0010C\u001a\b\u0012\u0004\u0012\u0002H\t0DH\u0082@¢\u0006\u0002\u0010ER\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lcom/openminis/app/debug/DebugInspectorMethods;", "", "<init>", "()V", "snapshot", "", "", "Lcom/openminis/app/debug/DebugInspectorMethods$NodeRef;", "readOrNull", "T", "Landroidx/compose/ui/semantics/SemanticsConfiguration;", "key", "Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "(Landroidx/compose/ui/semantics/SemanticsConfiguration;Landroidx/compose/ui/semantics/SemanticsPropertyKey;)Ljava/lang/Object;", "viewTree", "Lorg/json/JSONArray;", "activity", "Landroid/app/Activity;", "maxDepth", "", "(Landroid/app/Activity;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "search", "keyword", "scope", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "inspect", "Lorg/json/JSONObject;", "address", "(Landroid/app/Activity;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "highlight", "", "color", "durationSec", "", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildViewNode", "view", "Landroid/view/View;", "depth", "buildSemanticsNode", "node", "Landroidx/compose/ui/semantics/SemanticsNode;", "walkAndMatch", "", "out", "walkSemantics", "matches", "kw", "matchesSemantics", "describeView", "deep", "describeSemantics", "isComposeHost", "semanticsRootOf", "host", "findAndroidComposeViewSemanticsOwner", "stamp", "viewBounds", "", "boundsJson", "rect", "showOverlay", "durationMs", "", "parseColor", "name", "runOnMain", "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "NodeRef", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DebugInspectorMethods {
    public static final DebugInspectorMethods INSTANCE = new DebugInspectorMethods();
    private static final Map<String, NodeRef> snapshot = new LinkedHashMap();
    public static final int $stable = 8;

    private DebugInspectorMethods() {
    }

    /* JADX INFO: compiled from: DebugInspectorMethods.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/debug/DebugInspectorMethods$NodeRef;", "", "<init>", "()V", "V", "S", "Lcom/openminis/app/debug/DebugInspectorMethods$NodeRef$S;", "Lcom/openminis/app/debug/DebugInspectorMethods$NodeRef$V;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static abstract class NodeRef {
        public /* synthetic */ NodeRef(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: DebugInspectorMethods.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/openminis/app/debug/DebugInspectorMethods$NodeRef$V;", "Lcom/openminis/app/debug/DebugInspectorMethods$NodeRef;", "view", "Ljava/lang/ref/WeakReference;", "Landroid/view/View;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "getView", "()Ljava/lang/ref/WeakReference;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class V extends NodeRef {
            public static final int $stable = 8;
            private final WeakReference<View> view;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public V(WeakReference<View> weakReference) {
                super(null);
                Intrinsics.checkNotNullParameter(weakReference, "view");
                this.view = weakReference;
            }

            public final WeakReference<View> getView() {
                return this.view;
            }
        }

        private NodeRef() {
        }

        /* JADX INFO: compiled from: DebugInspectorMethods.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/debug/DebugInspectorMethods$NodeRef$S;", "Lcom/openminis/app/debug/DebugInspectorMethods$NodeRef;", "node", "Landroidx/compose/ui/semantics/SemanticsNode;", "<init>", "(Landroidx/compose/ui/semantics/SemanticsNode;)V", "getNode", "()Landroidx/compose/ui/semantics/SemanticsNode;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class S extends NodeRef {
            public static final int $stable = SemanticsNode.$stable;
            private final SemanticsNode node;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public S(SemanticsNode node) {
                super(null);
                Intrinsics.checkNotNullParameter(node, "node");
                this.node = node;
            }

            public final SemanticsNode getNode() {
                return this.node;
            }
        }
    }

    private final <T> T readOrNull(SemanticsConfiguration semanticsConfiguration, SemanticsPropertyKey<T> semanticsPropertyKey) {
        if (semanticsConfiguration.contains(semanticsPropertyKey)) {
            return (T) semanticsConfiguration.get(semanticsPropertyKey);
        }
        return null;
    }

    public final Object viewTree(final Activity activity, final int maxDepth, Continuation<? super JSONArray> continuation) {
        return runOnMain(new Function0() { // from class: com.openminis.app.debug.DebugInspectorMethods$$ExternalSyntheticLambda3
            public final Object invoke() {
                return DebugInspectorMethods.viewTree$lambda$0(activity, maxDepth);
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JSONArray viewTree$lambda$0(Activity $activity, int $maxDepth) {
        View root;
        snapshot.clear();
        JSONArray result = new JSONArray();
        Window window = $activity.getWindow();
        if (window == null || (root = window.getDecorView()) == null) {
            return result;
        }
        result.put(INSTANCE.buildViewNode(root, 0, $maxDepth));
        return result;
    }

    public final Object search(final Activity activity, final String keyword, final String scope, Continuation<? super JSONArray> continuation) {
        return runOnMain(new Function0() { // from class: com.openminis.app.debug.DebugInspectorMethods$$ExternalSyntheticLambda7
            public final Object invoke() {
                return DebugInspectorMethods.search$lambda$1(activity, keyword, scope);
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JSONArray search$lambda$1(Activity $activity, String $keyword, String $scope) {
        View root;
        snapshot.clear();
        JSONArray matches = new JSONArray();
        Window window = $activity.getWindow();
        if (window == null || (root = window.getDecorView()) == null) {
            return matches;
        }
        DebugInspectorMethods debugInspectorMethods = INSTANCE;
        String lowerCase = $keyword.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        debugInspectorMethods.walkAndMatch(root, lowerCase, $scope, matches);
        return matches;
    }

    public final Object inspect(Activity activity, final String address, Continuation<? super JSONObject> continuation) {
        return runOnMain(new Function0() { // from class: com.openminis.app.debug.DebugInspectorMethods$$ExternalSyntheticLambda4
            public final Object invoke() {
                return DebugInspectorMethods.inspect$lambda$3(address);
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final JSONObject inspect$lambda$3(String $address) throws NoWhenBranchMatchedException {
        NodeRef ref = snapshot.get($address);
        if (ref instanceof NodeRef.V) {
            View it = ((NodeRef.V) ref).getView().get();
            if (it != null) {
                return INSTANCE.describeView(it, true);
            }
            return null;
        }
        if (ref instanceof NodeRef.S) {
            return INSTANCE.describeSemantics(((NodeRef.S) ref).getNode(), true);
        }
        if (ref == null) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final Object highlight(final Activity activity, final String address, final String color, final double durationSec, Continuation<? super Boolean> continuation) {
        return runOnMain(new Function0() { // from class: com.openminis.app.debug.DebugInspectorMethods$$ExternalSyntheticLambda6
            public final Object invoke() {
                return Boolean.valueOf(DebugInspectorMethods.highlight$lambda$5(address, activity, color, durationSec));
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final boolean highlight$lambda$5(String $address, Activity $activity, String $color, double $durationSec) throws NoWhenBranchMatchedException {
        int[] rect;
        NodeRef ref = snapshot.get($address);
        if (ref instanceof NodeRef.V) {
            View it = ((NodeRef.V) ref).getView().get();
            rect = it != null ? INSTANCE.viewBounds(it) : null;
        } else if (ref instanceof NodeRef.S) {
            Rect r = ((NodeRef.S) ref).getNode().getBoundsInWindow();
            rect = new int[]{(int) r.getLeft(), (int) r.getTop(), (int) r.getRight(), (int) r.getBottom()};
        } else {
            if (ref != null) {
                throw new NoWhenBranchMatchedException();
            }
            rect = null;
        }
        if (rect == null) {
            return false;
        }
        INSTANCE.showOverlay($activity, rect, INSTANCE.parseColor($color), RangesKt.coerceIn((long) (((double) 1000) * $durationSec), 100L, 10000L));
        return true;
    }

    private final JSONObject buildViewNode(View view, int depth, int maxDepth) throws JSONException {
        SemanticsNode root;
        JSONObject sem;
        String it;
        CharSequence text;
        String it2;
        JSONObject node = new JSONObject();
        String address = stamp(view);
        node.put("address", address);
        node.put("type", view.getClass().getSimpleName());
        node.put("bounds", boundsJson(viewBounds(view)));
        if ((view instanceof TextView) && (text = ((TextView) view).getText()) != null && (it2 = text.toString()) != null) {
            if (!(it2.length() > 0)) {
                it2 = null;
            }
            if (it2 != null) {
                node.put("text", it2);
            }
        }
        CharSequence contentDescription = view.getContentDescription();
        if (contentDescription != null && (it = contentDescription.toString()) != null) {
            String it3 = it.length() > 0 ? it : null;
            if (it3 != null) {
                node.put("description", it3);
            }
        }
        if (isComposeHost(view) && (root = semanticsRootOf(view)) != null && (sem = INSTANCE.buildSemanticsNode(root, depth + 1, maxDepth)) != null) {
            JSONArray list = new JSONArray();
            list.put(sem);
            node.put("compose", list);
        }
        if ((view instanceof ViewGroup) && depth < maxDepth) {
            JSONArray children = new JSONArray();
            int childCount = ((ViewGroup) view).getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = ((ViewGroup) view).getChildAt(i);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                children.put(buildViewNode(childAt, depth + 1, maxDepth));
            }
            int i2 = children.length();
            if (i2 > 0) {
                node.put("children", children);
            }
        }
        return node;
    }

    private final JSONObject buildSemanticsNode(SemanticsNode node, int depth, int maxDepth) throws JSONException {
        String it;
        String it2;
        Object address = stamp(node);
        JSONObject obj = new JSONObject();
        obj.put("address", address);
        obj.put("type", "SemanticsNode");
        List list = (List) readOrNull(node.getConfig(), SemanticsProperties.INSTANCE.getText());
        String text = list != null ? CollectionsKt.joinToString$default(list, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.debug.DebugInspectorMethods$$ExternalSyntheticLambda1
            public final Object invoke(Object obj2) {
                return DebugInspectorMethods.buildSemanticsNode$lambda$12((AnnotatedString) obj2);
            }
        }, 30, (Object) null) : null;
        String str = text;
        if (!(str == null || str.length() == 0)) {
            obj.put("text", text);
        }
        List list2 = (List) readOrNull(node.getConfig(), SemanticsProperties.INSTANCE.getContentDescription());
        if (list2 != null && (it2 = CollectionsKt.joinToString$default(list2, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)) != null) {
            String it3 = it2.length() > 0 ? it2 : null;
            if (it3 != null) {
                obj.put("description", it3);
            }
        }
        Role role = (Role) readOrNull(node.getConfig(), SemanticsProperties.INSTANCE.getRole());
        if (role != null && (it = Role.toString-impl(role.unbox-impl())) != null) {
            obj.put("role", it);
        }
        String it4 = (String) readOrNull(node.getConfig(), SemanticsProperties.INSTANCE.getTestTag());
        if (it4 != null) {
            obj.put("testTag", it4);
        }
        Rect r = node.getBoundsInWindow();
        obj.put("bounds", boundsJson(new int[]{(int) r.getLeft(), (int) r.getTop(), (int) r.getRight(), (int) r.getBottom()}));
        if (depth < maxDepth) {
            JSONArray kids = new JSONArray();
            for (SemanticsNode child : node.getChildren()) {
                Object p0 = buildSemanticsNode(child, depth + 1, maxDepth);
                if (p0 != null) {
                    kids.put(p0);
                }
            }
            if (kids.length() > 0) {
                obj.put("children", kids);
            }
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence buildSemanticsNode$lambda$12(AnnotatedString it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    private final void walkAndMatch(View view, String keyword, String scope, JSONArray out) {
        SemanticsNode it;
        if (matches(view, keyword, scope)) {
            out.put(describeView(view, false));
        }
        if (isComposeHost(view) && (it = semanticsRootOf(view)) != null) {
            INSTANCE.walkSemantics(it, keyword, scope, out);
        }
        if (view instanceof ViewGroup) {
            int childCount = ((ViewGroup) view).getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = ((ViewGroup) view).getChildAt(i);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                walkAndMatch(childAt, keyword, scope, out);
            }
        }
    }

    private final void walkSemantics(SemanticsNode node, String keyword, String scope, JSONArray out) {
        if (matchesSemantics(node, keyword, scope)) {
            out.put(describeSemantics(node, false));
        }
        for (SemanticsNode child : node.getChildren()) {
            walkSemantics(child, keyword, scope, out);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    /* JADX WARN: Code duplicated, block: B:31:0x008a  */
    /* JADX WARN: Code duplicated, block: B:49:0x00da  */
    /* JADX WARN: Code duplicated, block: B:61:0x0102  */
    private final boolean matches(View view, String kw, String scope) {
        boolean z;
        String string;
        boolean z2;
        String string2;
        boolean z3;
        String string3;
        boolean z4;
        String string4;
        if (Intrinsics.areEqual(scope, "type")) {
            String simpleName = view.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            String lowerCase = simpleName.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return StringsKt.contains$default(lowerCase, kw, false, 2, (Object) null);
        }
        if (Intrinsics.areEqual(scope, "text")) {
            if (view instanceof TextView) {
                CharSequence text = ((TextView) view).getText();
                if (text == null || (string4 = text.toString()) == null) {
                    z4 = false;
                } else {
                    String lowerCase2 = string4.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (lowerCase2 == null || !StringsKt.contains$default(lowerCase2, kw, false, 2, (Object) null)) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                }
                if (z4) {
                    return true;
                }
            }
            CharSequence contentDescription = view.getContentDescription();
            if (contentDescription == null || (string3 = contentDescription.toString()) == null) {
                z3 = false;
            } else {
                String lowerCase3 = string3.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                if (lowerCase3 == null || !StringsKt.contains$default(lowerCase3, kw, false, 2, (Object) null)) {
                    z3 = false;
                } else {
                    z3 = true;
                }
            }
            return z3;
        }
        String simpleName2 = view.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
        String lowerCase4 = simpleName2.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
        if (StringsKt.contains$default(lowerCase4, kw, false, 2, (Object) null)) {
            return true;
        }
        if (view instanceof TextView) {
            CharSequence text2 = ((TextView) view).getText();
            if (text2 == null || (string2 = text2.toString()) == null) {
                z2 = false;
            } else {
                String lowerCase5 = string2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
                if (lowerCase5 == null || !StringsKt.contains$default(lowerCase5, kw, false, 2, (Object) null)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            }
            if (z2) {
                return true;
            }
        }
        CharSequence contentDescription2 = view.getContentDescription();
        if (contentDescription2 == null || (string = contentDescription2.toString()) == null) {
            z = false;
        } else {
            String lowerCase6 = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase6, "toLowerCase(...)");
            if (lowerCase6 == null || !StringsKt.contains$default(lowerCase6, kw, false, 2, (Object) null)) {
                z = false;
            } else {
                z = true;
            }
        }
        return z;
    }

    private final boolean matchesSemantics(SemanticsNode node, String kw, String scope) {
        String text;
        String desc;
        String tag;
        String lowerCase;
        String str;
        String strJoinToString$default;
        String strJoinToString$default2;
        List list = (List) readOrNull(node.getConfig(), SemanticsProperties.INSTANCE.getText());
        if (list == null || (strJoinToString$default2 = CollectionsKt.joinToString$default(list, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.debug.DebugInspectorMethods$$ExternalSyntheticLambda5
            public final Object invoke(Object obj) {
                return DebugInspectorMethods.matchesSemantics$lambda$18((AnnotatedString) obj);
            }
        }, 30, (Object) null)) == null) {
            text = null;
        } else {
            text = strJoinToString$default2.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(text, "toLowerCase(...)");
        }
        List list2 = (List) readOrNull(node.getConfig(), SemanticsProperties.INSTANCE.getContentDescription());
        if (list2 == null || (strJoinToString$default = CollectionsKt.joinToString$default(list2, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)) == null) {
            desc = null;
        } else {
            desc = strJoinToString$default.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(desc, "toLowerCase(...)");
        }
        String str2 = (String) readOrNull(node.getConfig(), SemanticsProperties.INSTANCE.getTestTag());
        if (str2 != null) {
            tag = str2.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(tag, "toLowerCase(...)");
        } else {
            tag = null;
        }
        Role role = (Role) readOrNull(node.getConfig(), SemanticsProperties.INSTANCE.getRole());
        if (role == null || (str = Role.toString-impl(role.unbox-impl())) == null) {
            lowerCase = null;
        } else {
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        String role2 = lowerCase;
        if (Intrinsics.areEqual(scope, "type")) {
            if (role2 != null && StringsKt.contains$default(role2, kw, false, 2, (Object) null)) {
                return true;
            }
            return tag != null && StringsKt.contains$default(tag, kw, false, 2, (Object) null);
        }
        if (Intrinsics.areEqual(scope, "text")) {
            if (text != null && StringsKt.contains$default(text, kw, false, 2, (Object) null)) {
                return true;
            }
            return desc != null && StringsKt.contains$default(desc, kw, false, 2, (Object) null);
        }
        if (text != null && StringsKt.contains$default(text, kw, false, 2, (Object) null)) {
            return true;
        }
        if (desc != null && StringsKt.contains$default(desc, kw, false, 2, (Object) null)) {
            return true;
        }
        if (tag != null && StringsKt.contains$default(tag, kw, false, 2, (Object) null)) {
            return true;
        }
        return role2 != null && StringsKt.contains$default(role2, kw, false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence matchesSemantics$lambda$18(AnnotatedString it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    private final JSONObject describeView(View view, boolean deep) throws JSONException {
        Object obj;
        String it;
        CharSequence text;
        String it2;
        JSONObject obj2 = new JSONObject();
        obj2.put("address", stamp(view));
        obj2.put("type", view.getClass().getSimpleName());
        obj2.put("bounds", boundsJson(viewBounds(view)));
        if ((view instanceof TextView) && (text = ((TextView) view).getText()) != null && (it2 = text.toString()) != null) {
            if (!(it2.length() > 0)) {
                it2 = null;
            }
            if (it2 != null) {
                obj2.put("text", it2);
            }
        }
        CharSequence contentDescription = view.getContentDescription();
        if (contentDescription != null && (it = contentDescription.toString()) != null) {
            if (!(it.length() > 0)) {
                it = null;
            }
            if (it != null) {
                obj2.put("description", it);
            }
        }
        obj2.put("visible", view.getVisibility() == 0);
        obj2.put("enabled", view.isEnabled());
        if (deep) {
            obj2.put("alpha", view.getAlpha());
            obj2.put("class", view.getClass().getName());
            Integer numValueOf = Integer.valueOf(view.getId());
            Integer num = numValueOf.intValue() != -1 ? numValueOf : null;
            if (num != null) {
                int it3 = num.intValue();
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("0x%08x", Arrays.copyOf(new Object[]{Integer.valueOf(it3)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                obj2.put("idHex", str);
                DebugInspectorMethods debugInspectorMethods = INSTANCE;
                try {
                    Result.Companion companion = Result.Companion;
                    obj = Result.constructor-impl(obj2.put("idName", view.getResources().getResourceEntryName(it3)));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                Result.box-impl(obj);
            }
        }
        return obj2;
    }

    private final JSONObject describeSemantics(SemanticsNode node, boolean deep) throws JSONException {
        String it;
        String it2;
        String it3;
        JSONObject obj = new JSONObject();
        obj.put("address", stamp(node));
        obj.put("type", "SemanticsNode");
        List list = (List) readOrNull(node.getConfig(), SemanticsProperties.INSTANCE.getText());
        String text = list != null ? CollectionsKt.joinToString$default(list, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.debug.DebugInspectorMethods$$ExternalSyntheticLambda0
            public final Object invoke(Object obj2) {
                return DebugInspectorMethods.describeSemantics$lambda$26((AnnotatedString) obj2);
            }
        }, 30, (Object) null) : null;
        String str = text;
        if (!(str == null || str.length() == 0)) {
            obj.put("text", text);
        }
        List list2 = (List) readOrNull(node.getConfig(), SemanticsProperties.INSTANCE.getContentDescription());
        if (list2 != null && (it3 = CollectionsKt.joinToString$default(list2, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)) != null) {
            if (!(it3.length() > 0)) {
                it3 = null;
            }
            if (it3 != null) {
                obj.put("description", it3);
            }
        }
        Role role = (Role) readOrNull(node.getConfig(), SemanticsProperties.INSTANCE.getRole());
        if (role != null && (it2 = Role.toString-impl(role.unbox-impl())) != null) {
            obj.put("role", it2);
        }
        String it4 = (String) readOrNull(node.getConfig(), SemanticsProperties.INSTANCE.getTestTag());
        if (it4 != null) {
            obj.put("testTag", it4);
        }
        Rect r = node.getBoundsInWindow();
        obj.put("bounds", boundsJson(new int[]{(int) r.getLeft(), (int) r.getTop(), (int) r.getRight(), (int) r.getBottom()}));
        if (deep) {
            JSONArray actions = new JSONArray();
            if (node.getConfig().contains(SemanticsActions.INSTANCE.getOnClick())) {
                actions.put("onClick");
            }
            if (node.getConfig().contains(SemanticsActions.INSTANCE.getOnLongClick())) {
                actions.put("onLongClick");
            }
            if (node.getConfig().contains(SemanticsActions.INSTANCE.getSetText())) {
                actions.put("setText");
            }
            if (node.getConfig().contains(SemanticsActions.INSTANCE.getScrollBy())) {
                actions.put("scrollBy");
            }
            if (actions.length() > 0) {
                obj.put("actions", actions);
            }
            AnnotatedString annotatedString = (AnnotatedString) readOrNull(node.getConfig(), SemanticsProperties.INSTANCE.getEditableText());
            if (annotatedString != null && (it = annotatedString.getText()) != null) {
                String it5 = it.length() > 0 ? it : null;
                if (it5 != null) {
                    obj.put("editableText", it5);
                }
            }
            String it6 = (String) readOrNull(node.getConfig(), SemanticsProperties.INSTANCE.getStateDescription());
            if (it6 != null) {
                obj.put("state", it6);
            }
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence describeSemantics$lambda$26(AnnotatedString it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    private final boolean isComposeHost(View view) {
        for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            String name = superclass.getName();
            if (Intrinsics.areEqual(name, "androidx.compose.ui.platform.AbstractComposeView") || Intrinsics.areEqual(name, "androidx.compose.ui.platform.AndroidComposeView")) {
                return true;
            }
        }
        return false;
    }

    private final SemanticsNode semanticsRootOf(View host) {
        Object obj;
        Object owner = findAndroidComposeViewSemanticsOwner(host);
        if (owner == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            DebugInspectorMethods debugInspectorMethods = this;
            Method m = owner.getClass().getMethod("getUnmergedRootSemanticsNode", new Class[0]);
            Object objInvoke = m.invoke(owner, new Object[0]);
            obj = Result.constructor-impl(objInvoke instanceof SemanticsNode ? (SemanticsNode) objInvoke : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (SemanticsNode) (Result.isFailure-impl(obj) ? null : obj);
    }

    private final Object findAndroidComposeViewSemanticsOwner(View view) {
        Object obj;
        if (Intrinsics.areEqual(view.getClass().getName(), "androidx.compose.ui.platform.AndroidComposeView")) {
            try {
                Result.Companion companion = Result.Companion;
                DebugInspectorMethods debugInspectorMethods = this;
                Method m = view.getClass().getMethod("getSemanticsOwner", new Class[0]);
                obj = Result.constructor-impl(m.invoke(view, new Object[0]));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                return null;
            }
            return obj;
        }
        if (view instanceof ViewGroup) {
            int childCount = ((ViewGroup) view).getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = ((ViewGroup) view).getChildAt(i);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                Object it = findAndroidComposeViewSemanticsOwner(childAt);
                if (it != null) {
                    return it;
                }
            }
        }
        return null;
    }

    private final String stamp(View view) {
        String a = "0x" + Integer.toHexString(System.identityHashCode(view));
        snapshot.put(a, new NodeRef.V(new WeakReference(view)));
        return a;
    }

    private final String stamp(SemanticsNode node) {
        String a = "0x" + Integer.toHexString(System.identityHashCode(node));
        snapshot.put(a, new NodeRef.S(node));
        return a;
    }

    private final int[] viewBounds(View view) {
        int[] pos = new int[2];
        view.getLocationOnScreen(pos);
        return new int[]{pos[0], pos[1], pos[0] + view.getWidth(), pos[1] + view.getHeight()};
    }

    private final JSONObject boundsJson(int[] rect) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("left", rect[0]).put("top", rect[1]).put("right", rect[2]).put("bottom", rect[3]).put("width", rect[2] - rect[0]).put("height", rect[3] - rect[1]);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    private final void showOverlay(Activity activity, int[] rect, int color, long durationMs) {
        View decorView = activity.getWindow().getDecorView();
        ViewGroup root = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (root == null) {
            return;
        }
        int[] decorPos = new int[2];
        root.getLocationOnScreen(decorPos);
        int left = RangesKt.coerceAtLeast(rect[0] - decorPos[0], 0);
        int top = RangesKt.coerceAtLeast(rect[1] - decorPos[1], 0);
        int width = RangesKt.coerceAtLeast(rect[2] - rect[0], 1);
        int height = RangesKt.coerceAtLeast(rect[3] - rect[1], 1);
        final View overlay = new View(activity);
        GradientDrawable $this$showOverlay_u24lambda_u2438_u24lambda_u2437 = new GradientDrawable();
        $this$showOverlay_u24lambda_u2438_u24lambda_u2437.setStroke(6, color);
        $this$showOverlay_u24lambda_u2438_u24lambda_u2437.setColor((16777215 & color) | 855638016);
        overlay.setBackground($this$showOverlay_u24lambda_u2438_u24lambda_u2437);
        FrameLayout.LayoutParams $this$showOverlay_u24lambda_u2439 = new FrameLayout.LayoutParams(width, height);
        $this$showOverlay_u24lambda_u2439.leftMargin = left;
        $this$showOverlay_u24lambda_u2439.topMargin = top;
        $this$showOverlay_u24lambda_u2439.gravity = 8388659;
        root.addView(overlay, $this$showOverlay_u24lambda_u2439);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.openminis.app.debug.DebugInspectorMethods$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                DebugInspectorMethods.showOverlay$lambda$40(overlay);
            }
        }, durationMs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showOverlay$lambda$40(View $overlay) {
        ViewParent parent = $overlay.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView($overlay);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final int parseColor(String name) {
        Object obj;
        String lowerCase = name.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case -1008851410:
                if (lowerCase.equals("orange")) {
                    return Color.parseColor("#FF9800");
                }
                break;
            case -976943172:
                if (lowerCase.equals("purple")) {
                    return Color.parseColor("#8E24AA");
                }
                break;
            case -734239628:
                if (lowerCase.equals("yellow")) {
                    return -256;
                }
                break;
            case 112785:
                if (lowerCase.equals("red")) {
                    return -65536;
                }
                break;
            case 3027034:
                if (lowerCase.equals("blue")) {
                    return -16776961;
                }
                break;
            case 98619139:
                if (lowerCase.equals("green")) {
                    return -16711936;
                }
                break;
        }
        try {
            Result.Companion companion = Result.Companion;
            DebugInspectorMethods debugInspectorMethods = this;
            obj = Result.constructor-impl(Integer.valueOf(Color.parseColor(name)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = -65536;
        }
        return ((Number) obj).intValue();
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.openminis.app.debug.DebugInspectorMethods$runOnMain$2, reason: invalid class name */
    /* JADX INFO: compiled from: DebugInspectorMethods.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "T", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.DebugInspectorMethods$runOnMain$2", f = "DebugInspectorMethods.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
        final /* synthetic */ Function0<T> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Function0<? extends T> function0, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$block = function0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2<>(this.$block, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return this.$block.invoke();
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> Object runOnMain(Function0<? extends T> function0, Continuation<? super T> continuation) {
        return Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper()) ? function0.invoke() : BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(function0, null), continuation);
    }
}
