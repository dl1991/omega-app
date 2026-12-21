package com.openminis.app.ui.chat.share;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ChatSharePreviewScreen.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR+\u0010\r\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u000e\u0010\b\"\u0004\b\u000f\u0010\nR/\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R;\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00172\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00178F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001d\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 ¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u001d\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050 ¢\u0006\b\n\u0000\u001a\u0004\b&\u0010$R\u001b\u0010'\u001a\n (*\u0004\u0018\u00010\u00180\u0018¢\u0006\n\n\u0002\u0010+\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatSharePreviewState;", "", "<init>", "()V", "<set-?>", "", "wideLayout", "getWideLayout", "()Z", "setWideLayout", "(Z)V", "wideLayout$delegate", "Landroidx/compose/runtime/MutableState;", "adaptiveTables", "getAdaptiveTables", "setAdaptiveTables", "adaptiveTables$delegate", "darkChoice", "getDarkChoice", "()Ljava/lang/Boolean;", "setDarkChoice", "(Ljava/lang/Boolean;)V", "darkChoice$delegate", "", "", "subtitle", "getSubtitle", "()Ljava/util/List;", "setSubtitle", "(Ljava/util/List;)V", "subtitle$delegate", "rendered", "Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "Lcom/openminis/app/ui/chat/share/RenderKey;", "Lcom/openminis/app/ui/chat/share/Rendered;", "getRendered", "()Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "imageFailedWidths", "getImageFailedWidths", "id", "kotlin.jvm.PlatformType", "getId", "()Ljava/lang/String;", "Ljava/lang/String;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatSharePreviewState {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: wideLayout$delegate, reason: from kotlin metadata */
    private final MutableState wideLayout = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: adaptiveTables$delegate, reason: from kotlin metadata */
    private final MutableState adaptiveTables = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: darkChoice$delegate, reason: from kotlin metadata */
    private final MutableState darkChoice = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* JADX INFO: renamed from: subtitle$delegate, reason: from kotlin metadata */
    private final MutableState subtitle = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    private final SnapshotStateMap<RenderKey, Rendered> rendered = SnapshotStateKt.mutableStateMapOf();
    private final SnapshotStateMap<Boolean, Boolean> imageFailedWidths = SnapshotStateKt.mutableStateMapOf();
    private final String id = Integer.toHexString(System.identityHashCode(this));

    public final boolean getWideLayout() {
        State $this$getValue$iv = this.wideLayout;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setWideLayout(boolean z) {
        MutableState $this$setValue$iv = this.wideLayout;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final boolean getAdaptiveTables() {
        State $this$getValue$iv = this.adaptiveTables;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setAdaptiveTables(boolean z) {
        MutableState $this$setValue$iv = this.adaptiveTables;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final Boolean getDarkChoice() {
        State $this$getValue$iv = this.darkChoice;
        return (Boolean) $this$getValue$iv.getValue();
    }

    public final void setDarkChoice(Boolean bool) {
        MutableState $this$setValue$iv = this.darkChoice;
        $this$setValue$iv.setValue(bool);
    }

    public final List<String> getSubtitle() {
        State $this$getValue$iv = this.subtitle;
        return (List) $this$getValue$iv.getValue();
    }

    public final void setSubtitle(List<String> list) {
        MutableState $this$setValue$iv = this.subtitle;
        $this$setValue$iv.setValue(list);
    }

    public final SnapshotStateMap<RenderKey, Rendered> getRendered() {
        return this.rendered;
    }

    public final SnapshotStateMap<Boolean, Boolean> getImageFailedWidths() {
        return this.imageFailedWidths;
    }

    public final String getId() {
        return this.id;
    }
}
