package com.mibot.core.uistate;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.cap.web.WebToolKt;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.tool.Verb;
import com.mibot.core.visual.FrameChange;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.usage.UsageReportBuilder;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: ActionEffect.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 .2\u00020\u0001:\u0001.BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0006\u0010\u001e\u001a\u00020\u001fJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010%\u001a\u00020\rHÆ\u0003J\t\u0010&\u001a\u00020\rHÆ\u0003JW\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001J\u0013\u0010(\u001a\u00020\r2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020-HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001c¨\u0006/"}, d2 = {"Lcom/mibot/core/uistate/ActionEffect;", "", "kind", "Lcom/mibot/core/uistate/EffectKind;", "place", "Lcom/mibot/core/uistate/NewPlace;", "diff", "Lcom/mibot/core/uistate/InterfaceDiff;", "frame", "Lcom/mibot/core/visual/FrameChange;", "readback", "Lcom/mibot/core/uistate/Readback;", "loading", "", "treeBlind", "<init>", "(Lcom/mibot/core/uistate/EffectKind;Lcom/mibot/core/uistate/NewPlace;Lcom/mibot/core/uistate/InterfaceDiff;Lcom/mibot/core/visual/FrameChange;Lcom/mibot/core/uistate/Readback;ZZ)V", "getKind", "()Lcom/mibot/core/uistate/EffectKind;", "getPlace", "()Lcom/mibot/core/uistate/NewPlace;", "getDiff", "()Lcom/mibot/core/uistate/InterfaceDiff;", "getFrame", "()Lcom/mibot/core/visual/FrameChange;", "getReadback", "()Lcom/mibot/core/uistate/Readback;", "getLoading", "()Z", "getTreeBlind", "toJson", "Lkotlinx/serialization/json/JsonObject;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ActionEffect {
    public static final String HIDDEN = "(hidden)";
    private static final int READBACK_MAX = 200;
    private final InterfaceDiff diff;
    private final FrameChange frame;
    private final EffectKind kind;
    private final boolean loading;
    private final NewPlace place;
    private final Readback readback;
    private final boolean treeBlind;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<Verb> BLIND_VERBS = SetsKt.setOf((Object[]) new Verb[]{Verb.Tap, Verb.PhoneGesture});

    public static /* synthetic */ ActionEffect copy$default(ActionEffect actionEffect, EffectKind effectKind, NewPlace newPlace, InterfaceDiff interfaceDiff, FrameChange frameChange, Readback readback, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            effectKind = actionEffect.kind;
        }
        if ((i & 2) != 0) {
            newPlace = actionEffect.place;
        }
        NewPlace newPlace2 = newPlace;
        if ((i & 4) != 0) {
            interfaceDiff = actionEffect.diff;
        }
        InterfaceDiff interfaceDiff2 = interfaceDiff;
        if ((i & 8) != 0) {
            frameChange = actionEffect.frame;
        }
        FrameChange frameChange2 = frameChange;
        if ((i & 16) != 0) {
            readback = actionEffect.readback;
        }
        Readback readback2 = readback;
        if ((i & 32) != 0) {
            z = actionEffect.loading;
        }
        boolean z3 = z;
        if ((i & 64) != 0) {
            z2 = actionEffect.treeBlind;
        }
        return actionEffect.copy(effectKind, newPlace2, interfaceDiff2, frameChange2, readback2, z3, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final EffectKind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final NewPlace getPlace() {
        return this.place;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final InterfaceDiff getDiff() {
        return this.diff;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final FrameChange getFrame() {
        return this.frame;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Readback getReadback() {
        return this.readback;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getLoading() {
        return this.loading;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getTreeBlind() {
        return this.treeBlind;
    }

    public final ActionEffect copy(EffectKind kind, NewPlace place, InterfaceDiff diff, FrameChange frame, Readback readback, boolean loading, boolean treeBlind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        return new ActionEffect(kind, place, diff, frame, readback, loading, treeBlind);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActionEffect)) {
            return false;
        }
        ActionEffect actionEffect = (ActionEffect) other;
        return this.kind == actionEffect.kind && Intrinsics.areEqual(this.place, actionEffect.place) && Intrinsics.areEqual(this.diff, actionEffect.diff) && Intrinsics.areEqual(this.frame, actionEffect.frame) && Intrinsics.areEqual(this.readback, actionEffect.readback) && this.loading == actionEffect.loading && this.treeBlind == actionEffect.treeBlind;
    }

    public int hashCode() {
        return (((((((((((this.kind.hashCode() * 31) + (this.place == null ? 0 : this.place.hashCode())) * 31) + (this.diff == null ? 0 : this.diff.hashCode())) * 31) + (this.frame == null ? 0 : this.frame.hashCode())) * 31) + (this.readback != null ? this.readback.hashCode() : 0)) * 31) + Boolean.hashCode(this.loading)) * 31) + Boolean.hashCode(this.treeBlind);
    }

    public String toString() {
        return "ActionEffect(kind=" + this.kind + ", place=" + this.place + ", diff=" + this.diff + ", frame=" + this.frame + ", readback=" + this.readback + ", loading=" + this.loading + ", treeBlind=" + this.treeBlind + ")";
    }

    public ActionEffect(EffectKind kind, NewPlace place, InterfaceDiff diff, FrameChange frame, Readback readback, boolean loading, boolean treeBlind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.kind = kind;
        this.place = place;
        this.diff = diff;
        this.frame = frame;
        this.readback = readback;
        this.loading = loading;
        this.treeBlind = treeBlind;
    }

    public /* synthetic */ ActionEffect(EffectKind effectKind, NewPlace newPlace, InterfaceDiff interfaceDiff, FrameChange frameChange, Readback readback, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(effectKind, (i & 2) != 0 ? null : newPlace, (i & 4) != 0 ? null : interfaceDiff, (i & 8) != 0 ? null : frameChange, (i & 16) == 0 ? readback : null, (i & 32) != 0 ? false : z, (i & 64) == 0 ? z2 : false);
    }

    public final EffectKind getKind() {
        return this.kind;
    }

    public final NewPlace getPlace() {
        return this.place;
    }

    public final InterfaceDiff getDiff() {
        return this.diff;
    }

    public final FrameChange getFrame() {
        return this.frame;
    }

    public final Readback getReadback() {
        return this.readback;
    }

    public final boolean getLoading() {
        return this.loading;
    }

    public final boolean getTreeBlind() {
        return this.treeBlind;
    }

    public final JsonObject toJson() {
        String strTake;
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "kind", this.kind.getWire());
        NewPlace it = this.place;
        if (it != null) {
            JsonElementBuildersKt.put(builder$iv, "to", it.getName());
            builder$iv.put(it.getKind(), it.getDetail());
        }
        InterfaceDiff t = this.diff;
        if (t != null) {
            if (t.getAdded() > 0) {
                JsonElementBuildersKt.put(builder$iv, "added", Integer.valueOf(t.getAdded()));
            }
            if (t.getRemoved() > 0) {
                JsonElementBuildersKt.put(builder$iv, UsageReportBuilder.REMOVED_INSTANCE, Integer.valueOf(t.getRemoved()));
            }
            if (t.getMoved() > 0) {
                JsonElementBuildersKt.put(builder$iv, "moved", Integer.valueOf(t.getMoved()));
            }
            if (t.getEdited() > 0) {
                JsonElementBuildersKt.put(builder$iv, "edited", Integer.valueOf(t.getEdited()));
            }
            if (t.getToggled() > 0) {
                JsonElementBuildersKt.put(builder$iv, "toggled", Integer.valueOf(t.getToggled()));
            }
            if (t.getFocusMoved()) {
                JsonElementBuildersKt.put(builder$iv, "focusMoved", (Boolean) true);
            }
        }
        FrameChange it2 = this.frame;
        if (it2 != null) {
            JsonElementBuildersKt.put(builder$iv, "frameChanged", Double.valueOf(((double) MathKt.roundToInt(it2.getWhole() * ((double) 100))) / 100.0d));
        }
        Readback r = this.readback;
        if (r != null) {
            if (r.getSecret()) {
                strTake = HIDDEN;
            } else {
                String text = r.getText();
                strTake = text != null ? StringsKt.take(text, 200) : null;
            }
            JsonElementBuildersKt.put(builder$iv, "readback", strTake);
            JsonElementBuildersKt.put(builder$iv, "readbackMatches", Boolean.valueOf(r.getMatches()));
        }
        if (this.loading) {
            JsonElementBuildersKt.put(builder$iv, "mayStillBeLoading", (Boolean) true);
        }
        if (this.treeBlind) {
            JsonElementBuildersKt.put(builder$iv, "treeBlind", (Boolean) true);
        }
        return builder$iv.build();
    }

    /* JADX INFO: compiled from: ActionEffect.kt */
    @Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0015H\u0000¢\u0006\u0002\b\u0016Jb\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\r\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u001f\u001a\u00020\f2\b\b\u0002\u0010 \u001a\u00020\fJ\\\u0010!\u001a\u0004\u0018\u00010\u00182\u0006\u0010\r\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u001e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001f\u001a\u00020\f2\u0006\u0010 \u001a\u00020\fH\u0002J\u0010\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u0011H\u0002J\u001a\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0011H\u0002J.\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010\u0019\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010(\u001a\u0004\u0018\u00010\u00052\u0006\u0010 \u001a\u00020\fH\u0002J\u0010\u0010)\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/mibot/core/uistate/ActionEffect$Companion;", "", "<init>", "()V", "HIDDEN", "", "READBACK_MAX", "", "BLIND_VERBS", "", "Lcom/mibot/core/tool/Verb;", "treeBlind", "", "verb", "quality", "Lcom/mibot/core/uistate/TreeQuality;", "before", "Lcom/mibot/core/uistate/ScreenSnapshot;", "target", "Lcom/mibot/core/uistate/UiElement;", "region", "", "treeBlind$core", "classify", "Lcom/mibot/core/uistate/ActionEffect;", "after", "port", "Lcom/mibot/core/uistate/PortFacts;", "frame", "Lcom/mibot/core/visual/FrameChange;", "typed", "pressedEnter", "secret", "judge", "showsProgress", "s", "moved", "Lcom/mibot/core/uistate/NewPlace;", "readback", "Lcom/mibot/core/uistate/Readback;", "want", "norm", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: ActionEffect.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[TreeQuality.values().length];
                try {
                    iArr[TreeQuality.Unusable.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[TreeQuality.Partial.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:47:0x00f1  */
        public final boolean treeBlind$core(Verb verb, TreeQuality quality, ScreenSnapshot before, UiElement target, List<Integer> region) {
            boolean z;
            Intrinsics.checkNotNullParameter(verb, "verb");
            if (!ActionEffect.BLIND_VERBS.contains(verb)) {
                return false;
            }
            switch (quality == null ? -1 : WhenMappings.$EnumSwitchMapping$0[quality.ordinal()]) {
                case 1:
                    return true;
                case 2:
                    if (target == null && region != null) {
                        int i = 4;
                        if (region.size() == 4) {
                            int x = (region.get(0).intValue() + region.get(2).intValue()) / 2;
                            int y = (region.get(1).intValue() + region.get(3).intValue()) / 2;
                            Iterable elements = before != null ? before.getElements() : null;
                            if (elements == null) {
                                elements = CollectionsKt.emptyList();
                            }
                            Iterable $this$none$iv = elements;
                            if (($this$none$iv instanceof Collection) && ((Collection) $this$none$iv).isEmpty()) {
                                return true;
                            }
                            for (Object element$iv : $this$none$iv) {
                                UiElement e = (UiElement) element$iv;
                                if (!e.getMeaningful() || e.getBounds().size() != i) {
                                    z = false;
                                } else if (!(x <= e.getBounds().get(2).intValue() && e.getBounds().get(0).intValue() <= x)) {
                                    z = false;
                                } else if (y <= e.getBounds().get(3).intValue() && e.getBounds().get(1).intValue() <= y) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    return false;
                                }
                                i = 4;
                            }
                            return true;
                        }
                    }
                    return false;
                default:
                    return false;
            }
        }

        /* JADX WARN: Code duplicated, block: B:31:0x00b0  */
        public final ActionEffect classify(Verb verb, ScreenSnapshot before, ScreenSnapshot after, PortFacts port, FrameChange frame, UiElement target, String typed, boolean pressedEnter, boolean secret) {
            boolean loading;
            Intrinsics.checkNotNullParameter(verb, "verb");
            Intrinsics.checkNotNullParameter(port, "port");
            String it = port.getSwitchedTo();
            if (it != null) {
                EffectKind effectKind = EffectKind.PlaceChanged;
                JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                JsonElementBuildersKt.put(builder$iv, MainScreenWatch.KEY_PACKAGE, it);
                Unit unit = Unit.INSTANCE;
                return new ActionEffect(effectKind, new NewPlace(it, KnowledgeIndex.APP, builder$iv.build()), null, frame, null, false, false, 116, null);
            }
            String it2 = port.getOnUserScreen();
            if (it2 != null) {
                EffectKind effectKind2 = EffectKind.PlaceChanged;
                JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
                JsonElementBuildersKt.put(builder$iv2, MainScreenWatch.KEY_PACKAGE, it2);
                JsonElementBuildersKt.put(builder$iv2, "onUserScreen", (Boolean) true);
                Unit unit2 = Unit.INSTANCE;
                return new ActionEffect(effectKind2, new NewPlace(it2, KnowledgeIndex.APP, builder$iv2.build()), null, frame, null, false, false, 116, null);
            }
            ActionEffect raw = judge(verb, before, after, port, frame, target, typed, pressedEnter, secret);
            if (raw == null) {
                return null;
            }
            if (port.getLoading()) {
                loading = true;
            } else {
                if (!(after != null && after.getChangedDuringRead())) {
                    if (!(after != null && showsProgress(after))) {
                        loading = false;
                    }
                }
                loading = true;
            }
            if (raw.getKind() != EffectKind.NoEffect) {
                return ActionEffect.copy$default(raw, null, null, null, null, null, loading && raw.getKind() == EffectKind.SmallChange, false, 95, null);
            }
            if (loading) {
                return ActionEffect.copy$default(raw, EffectKind.SmallChange, null, null, null, null, true, false, 94, null);
            }
            return Intrinsics.areEqual((Object) port.getChanged(), (Object) true) ? ActionEffect.copy$default(raw, EffectKind.SmallChange, null, null, null, null, false, false, 126, null) : raw;
        }

        /* JADX WARN: Code duplicated, block: B:49:0x00a1  */
        /* JADX WARN: Code duplicated, block: B:93:0x0140  */
        /* JADX WARN: Code duplicated, block: B:98:0x014b  */
        /* JADX WARN: Code duplicated, block: B:99:0x014f  */
        private final ActionEffect judge(Verb verb, ScreenSnapshot before, ScreenSnapshot after, PortFacts port, FrameChange frame, UiElement target, String typed, boolean pressedEnter, boolean secret) {
            EffectKind kind;
            int count$iv;
            int count$iv2;
            EffectKind effectKind;
            Readback readback = null;
            boolean z = false;
            if (before == null || after == null) {
                if (!Intrinsics.areEqual((Object) port.getChanged(), (Object) true)) {
                    if (!(frame != null && frame.getVisible())) {
                        if (Intrinsics.areEqual((Object) port.getChanged(), (Object) false)) {
                            return new ActionEffect(EffectKind.NoEffect, null, null, frame, null, false, false, 118, null);
                        }
                        return null;
                    }
                }
                return new ActionEffect(EffectKind.SmallChange, null, null, frame, null, false, false, 118, null);
            }
            NewPlace it = moved(before, after);
            if (it != null) {
                return new ActionEffect(EffectKind.PlaceChanged, it, null, frame, null, false, false, 116, null);
            }
            InterfaceDiff diff = InterfaceDiff.INSTANCE.between(before, after);
            if ((verb == Verb.TypeText || verb == Verb.ClearText) && !pressedEnter) {
                readback = readback(after, target, verb == Verb.ClearText ? "" : typed, secret);
            }
            Readback readback2 = readback;
            if (readback2 != null && !readback2.getSecret() && readback2.getMatches()) {
                kind = EffectKind.Done;
            } else if (port.getVerified() && ((readback2 == null || readback2.getSecret()) && !pressedEnter)) {
                kind = EffectKind.Done;
            } else if (readback2 != null && !readback2.getSecret()) {
                if (diff.getNone()) {
                    if (frame != null && frame.getVisible()) {
                        z = true;
                    }
                    if (z) {
                        effectKind = EffectKind.SmallChange;
                    } else {
                        effectKind = EffectKind.NoEffect;
                    }
                } else {
                    effectKind = EffectKind.SmallChange;
                }
                kind = effectKind;
            } else if (diff.getMajor()) {
                kind = EffectKind.Done;
            } else if (!diff.getNone()) {
                kind = EffectKind.SmallChange;
            } else if (frame != null && frame.getLarge()) {
                Iterable $this$count$iv = before.getElements();
                if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                    count$iv = 0;
                } else {
                    count$iv = 0;
                    for (Object element$iv : $this$count$iv) {
                        if (((UiElement) element$iv).getMeaningful() && (count$iv = count$iv + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                Iterable $this$count$iv2 = after.getElements();
                if (($this$count$iv2 instanceof Collection) && ((Collection) $this$count$iv2).isEmpty()) {
                    count$iv2 = 0;
                } else {
                    count$iv2 = 0;
                    for (Object element$iv2 : $this$count$iv2) {
                        if (((UiElement) element$iv2).getMeaningful() && (count$iv2 = count$iv2 + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                if (Math.max(count$iv, count$iv2) < 3) {
                    kind = EffectKind.Done;
                } else {
                    if (frame != null && frame.getVisible()) {
                        z = true;
                    }
                    if (z) {
                        kind = EffectKind.SmallChange;
                    } else {
                        kind = EffectKind.NoEffect;
                    }
                }
            } else {
                if (frame != null) {
                    z = true;
                }
                if (z) {
                    kind = EffectKind.SmallChange;
                } else {
                    kind = EffectKind.NoEffect;
                }
            }
            return new ActionEffect(kind, null, diff, frame, readback2, false, false, 98, null);
        }

        private final boolean showsProgress(ScreenSnapshot s) {
            Iterable $this$any$iv = s.getElements();
            if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                return false;
            }
            for (Object element$iv : $this$any$iv) {
                UiElement it = (UiElement) element$iv;
                if (StringsKt.contains((CharSequence) it.getRole(), (CharSequence) NotificationCompat.CATEGORY_PROGRESS, true) && !it.getStates().contains(UiStates.DISABLED)) {
                    return true;
                }
            }
            return false;
        }

        private final NewPlace moved(ScreenSnapshot before, ScreenSnapshot after) {
            WebInfo wb = before.getWeb();
            WebInfo wa = after.getWeb();
            if (wb != null || wa != null) {
                if (wb == null || wa == null) {
                    return null;
                }
                if (Intrinsics.areEqual(wb.getTabId(), wa.getTabId()) && Intrinsics.areEqual(StringsKt.substringBefore$default(wb.getUrl(), '#', (String) null, 2, (Object) null), StringsKt.substringBefore$default(wa.getUrl(), '#', (String) null, 2, (Object) null))) {
                    return null;
                }
                String packageName = after.getPackageName();
                if (packageName == null) {
                    packageName = wa.getUrl();
                }
                JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                JsonElementBuildersKt.put(builder$iv, ImagesContract.URL, wa.getUrl());
                JsonElementBuildersKt.put(builder$iv, ChatSearchUnits.TITLE, wa.getTitle());
                JsonElementBuildersKt.put(builder$iv, "tabId", wa.getTabId());
                Unit unit = Unit.INSTANCE;
                return new NewPlace(packageName, WebToolKt.WEB, builder$iv.build());
            }
            String pa = after.getPackageName();
            if (pa == null || before.getPackageName() == null || Intrinsics.areEqual(before.getPackageName(), pa)) {
                return null;
            }
            JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv2, MainScreenWatch.KEY_PACKAGE, pa);
            Unit unit2 = Unit.INSTANCE;
            return new NewPlace(pa, KnowledgeIndex.APP, builder$iv2.build());
        }

        /* JADX WARN: Code duplicated, block: B:44:0x00d9  */
        /* JADX WARN: Code duplicated, block: B:46:0x00dc  */
        /* JADX WARN: Code duplicated, block: B:49:0x00ea  */
        /* JADX WARN: Code duplicated, block: B:55:0x00ff A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:82:0x00f9 A[SYNTHETIC] */
        private final Readback readback(ScreenSnapshot after, UiElement target, String want, boolean secret) {
            Iterator it;
            Object element$iv;
            UiElement it2;
            Object minElem$iv;
            if (want == null) {
                return null;
            }
            Iterable $this$filter$iv = after.getElements();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                if (((UiElement) element$iv$iv).getEditable()) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable fields = (List) destination$iv$iv;
            if (target != null) {
                Iterable $this$filter$iv2 = fields;
                Collection destination$iv$iv2 = new ArrayList();
                for (Object element$iv$iv2 : $this$filter$iv2) {
                    UiElement it3 = (UiElement) element$iv$iv2;
                    if (Intrinsics.areEqual(it3.getRole(), target.getRole()) && Intrinsics.areEqual(it3.getResourceId(), target.getResourceId())) {
                        destination$iv$iv2.add(element$iv$iv2);
                    }
                }
                Iterable $this$minByOrNull$iv = (List) destination$iv$iv2;
                Iterator iterator$iv = $this$minByOrNull$iv.iterator();
                if (iterator$iv.hasNext()) {
                    minElem$iv = iterator$iv.next();
                    if (iterator$iv.hasNext()) {
                        int minValue$iv = ActionEffectKt.distance((UiElement) minElem$iv, target);
                        do {
                            Object e$iv = iterator$iv.next();
                            int v$iv = ActionEffectKt.distance((UiElement) e$iv, target);
                            if (minValue$iv > v$iv) {
                                minElem$iv = e$iv;
                                minValue$iv = v$iv;
                            }
                        } while (iterator$iv.hasNext());
                    }
                } else {
                    minElem$iv = null;
                }
                it2 = (UiElement) minElem$iv;
                if (it2 == null) {
                    it2 = null;
                } else if (!(ActionEffectKt.distance(it2, target) <= 120)) {
                    it2 = null;
                }
                if (it2 == null) {
                    Iterable $this$firstOrNull$iv = fields;
                    it = $this$firstOrNull$iv.iterator();
                    do {
                        if (it.hasNext()) {
                            element$iv = null;
                            break;
                        }
                        element$iv = it.next();
                    } while (!((UiElement) element$iv).getFocused());
                    it2 = (UiElement) element$iv;
                    if (it2 == null) {
                        return null;
                    }
                }
            } else {
                Iterable $this$firstOrNull$iv2 = fields;
                it = $this$firstOrNull$iv2.iterator();
                do {
                    if (it.hasNext()) {
                        element$iv = null;
                        break;
                    }
                    element$iv = it.next();
                } while (!((UiElement) element$iv).getFocused());
                it2 = (UiElement) element$iv;
                if (it2 == null) {
                    return null;
                }
            }
            UiElement field = it2;
            if (secret || field.getSecret()) {
                boolean z = false;
                return new Readback(null, true, z);
            }
            String text = field.getHint() ? "" : field.getName();
            return new Readback(text, false, Intrinsics.areEqual(norm(text), norm(want)));
        }

        private final String norm(String s) throws IOException {
            String $this$filterNotTo$iv$iv = s;
            Appendable destination$iv$iv = new StringBuilder();
            for (int i = 0; i < $this$filterNotTo$iv$iv.length(); i++) {
                char element$iv$iv = $this$filterNotTo$iv$iv.charAt(i);
                if (!CharsKt.isWhitespace(element$iv$iv)) {
                    destination$iv$iv.append(element$iv$iv);
                }
            }
            String $this$filterNot$iv = ((StringBuilder) destination$iv$iv).toString();
            return $this$filterNot$iv;
        }
    }
}
