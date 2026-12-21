package com.mibot.core.observation;

import com.openminis.app.data.session.SessionStorage;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Observation.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0017J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u00107\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\t\u00108\u001a\u00020\u000eHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\t\u0010;\u001a\u00020\fHÆ\u0003J\t\u0010<\u001a\u00020\u0014HÆ\u0003J\t\u0010=\u001a\u00020\fHÆ\u0003J\u0091\u0001\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\f2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\fHÆ\u0001J\u0013\u0010?\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010B\u001a\u00020\fHÖ\u0001J\t\u0010C\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001bR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0012\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0015\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b+\u0010(R\u0013\u0010,\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b-\u0010\u001bR\u0011\u0010.\u001a\u00020/8F¢\u0006\u0006\u001a\u0004\b0\u00101¨\u0006D"}, d2 = {"Lcom/mibot/core/observation/Observation;", "", "kind", "Lcom/mibot/core/observation/ObsKind;", "text", "", "source", "place", "Lcom/mibot/core/observation/Place;", ChatSearchUnits.TITLE, SessionStorage.MEDIA_DIR, "", "", "trust", "Lcom/mibot/core/observation/Trust;", "authored", "inputs", "Lcom/mibot/core/observation/InputHints;", "step", "atMs", "", "id", "<init>", "(Lcom/mibot/core/observation/ObsKind;Ljava/lang/String;Ljava/lang/String;Lcom/mibot/core/observation/Place;Ljava/lang/String;Ljava/util/List;Lcom/mibot/core/observation/Trust;Ljava/lang/String;Lcom/mibot/core/observation/InputHints;IJI)V", "getKind", "()Lcom/mibot/core/observation/ObsKind;", "getText", "()Ljava/lang/String;", "getSource", "getPlace", "()Lcom/mibot/core/observation/Place;", "getTitle", "getMedia", "()Ljava/util/List;", "getTrust", "()Lcom/mibot/core/observation/Trust;", "getAuthored", "getInputs", "()Lcom/mibot/core/observation/InputHints;", "getStep", "()I", "getAtMs", "()J", "getId", "where", "getWhere", "form", "Lcom/mibot/core/observation/ObsForm;", "getForm", "()Lcom/mibot/core/observation/ObsForm;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Observation {
    private final long atMs;
    private final String authored;
    private final int id;
    private final InputHints inputs;
    private final ObsKind kind;
    private final List<Integer> media;
    private final Place place;
    private final String source;
    private final int step;
    private final String text;
    private final String title;
    private final Trust trust;

    /* JADX INFO: compiled from: Observation.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ObsKind.values().length];
            try {
                iArr[ObsKind.Read.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ObsKind.Output.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ObsKind.Reply.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ObsKind.UserSaid.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[ObsKind.Attachment.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[ObsKind.Fact.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ObsKind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getStep() {
        return this.step;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final long getAtMs() {
        return this.atMs;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Place getPlace() {
        return this.place;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final List<Integer> component6() {
        return this.media;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Trust getTrust() {
        return this.trust;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAuthored() {
        return this.authored;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final InputHints getInputs() {
        return this.inputs;
    }

    public final Observation copy(ObsKind kind, String text, String source, Place place, String title, List<Integer> media, Trust trust, String authored, InputHints inputs, int step, long atMs, int id) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(media, "media");
        Intrinsics.checkNotNullParameter(trust, "trust");
        return new Observation(kind, text, source, place, title, media, trust, authored, inputs, step, atMs, id);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Observation)) {
            return false;
        }
        Observation observation = (Observation) other;
        return this.kind == observation.kind && Intrinsics.areEqual(this.text, observation.text) && Intrinsics.areEqual(this.source, observation.source) && Intrinsics.areEqual(this.place, observation.place) && Intrinsics.areEqual(this.title, observation.title) && Intrinsics.areEqual(this.media, observation.media) && this.trust == observation.trust && Intrinsics.areEqual(this.authored, observation.authored) && Intrinsics.areEqual(this.inputs, observation.inputs) && this.step == observation.step && this.atMs == observation.atMs && this.id == observation.id;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.kind.hashCode() * 31) + this.text.hashCode()) * 31) + (this.source == null ? 0 : this.source.hashCode())) * 31) + (this.place == null ? 0 : this.place.hashCode())) * 31) + (this.title == null ? 0 : this.title.hashCode())) * 31) + this.media.hashCode()) * 31) + this.trust.hashCode()) * 31) + (this.authored == null ? 0 : this.authored.hashCode())) * 31) + (this.inputs != null ? this.inputs.hashCode() : 0)) * 31) + Integer.hashCode(this.step)) * 31) + Long.hashCode(this.atMs)) * 31) + Integer.hashCode(this.id);
    }

    public String toString() {
        return "Observation(kind=" + this.kind + ", text=" + this.text + ", source=" + this.source + ", place=" + this.place + ", title=" + this.title + ", media=" + this.media + ", trust=" + this.trust + ", authored=" + this.authored + ", inputs=" + this.inputs + ", step=" + this.step + ", atMs=" + this.atMs + ", id=" + this.id + ")";
    }

    public Observation(ObsKind kind, String text, String source, Place place, String title, List<Integer> media, Trust trust, String authored, InputHints inputs, int step, long atMs, int id) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(media, "media");
        Intrinsics.checkNotNullParameter(trust, "trust");
        this.kind = kind;
        this.text = text;
        this.source = source;
        this.place = place;
        this.title = title;
        this.media = media;
        this.trust = trust;
        this.authored = authored;
        this.inputs = inputs;
        this.step = step;
        this.atMs = atMs;
        this.id = id;
    }

    public /* synthetic */ Observation(ObsKind obsKind, String str, String str2, Place place, String str3, List list, Trust trust, String str4, InputHints inputHints, int i, long j, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(obsKind, str, (i3 & 4) != 0 ? null : str2, (i3 & 8) != 0 ? null : place, (i3 & 16) != 0 ? null : str3, (i3 & 32) != 0 ? CollectionsKt.emptyList() : list, (i3 & 64) != 0 ? Trust.Trusted : trust, (i3 & 128) != 0 ? null : str4, (i3 & 256) != 0 ? null : inputHints, (i3 & 512) != 0 ? 0 : i, (i3 & 1024) != 0 ? 0L : j, (i3 & 2048) != 0 ? 0 : i2);
    }

    public final ObsKind getKind() {
        return this.kind;
    }

    public final String getText() {
        return this.text;
    }

    public final String getSource() {
        return this.source;
    }

    public final Place getPlace() {
        return this.place;
    }

    public final String getTitle() {
        return this.title;
    }

    public final List<Integer> getMedia() {
        return this.media;
    }

    public final Trust getTrust() {
        return this.trust;
    }

    public final String getAuthored() {
        return this.authored;
    }

    public final InputHints getInputs() {
        return this.inputs;
    }

    public final int getStep() {
        return this.step;
    }

    public final long getAtMs() {
        return this.atMs;
    }

    public final int getId() {
        return this.id;
    }

    public final String getWhere() {
        Place place = this.place;
        if (place != null) {
            return place.getName();
        }
        return null;
    }

    public final ObsForm getForm() {
        switch (WhenMappings.$EnumSwitchMapping$0[this.kind.ordinal()]) {
            case 1:
                return this.inputs != null ? ObsForm.Interface : ObsForm.Page;
            case 2:
                Place place = this.place;
                return (place != null ? place.getKind() : null) == PlaceKind.File ? ObsForm.File : ObsForm.Command;
            case 3:
                return ObsForm.Reply;
            case 4:
                return ObsForm.UserSaid;
            case 5:
                return ObsForm.Image;
            case 6:
                return ObsForm.Fact;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
