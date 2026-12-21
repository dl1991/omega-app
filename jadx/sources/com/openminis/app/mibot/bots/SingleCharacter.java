package com.openminis.app.mibot.bots;

import androidx.autofill.HintConstants;
import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SingleCharacters.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0013\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000fJ.\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/mibot/bots/SingleCharacter;", "", HintConstants.AUTOFILL_HINT_NAME, "", "shape", "Lcom/openminis/app/mibot/bots/SingleShape;", "color", "Landroidx/compose/ui/graphics/Color;", "<init>", "(Ljava/lang/String;Lcom/openminis/app/mibot/bots/SingleShape;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getName", "()Ljava/lang/String;", "getShape", "()Lcom/openminis/app/mibot/bots/SingleShape;", "getColor-0d7_KjU", "()J", "J", "component1", "component2", "component3", "component3-0d7_KjU", "copy", "copy-mxwnekA", "(Ljava/lang/String;Lcom/openminis/app/mibot/bots/SingleShape;J)Lcom/openminis/app/mibot/bots/SingleCharacter;", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SingleCharacter {
    public static final int $stable = 0;
    private final long color;
    private final String name;
    private final SingleShape shape;

    public /* synthetic */ SingleCharacter(String str, SingleShape singleShape, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, singleShape, j);
    }

    /* JADX INFO: renamed from: copy-mxwnekA$default, reason: not valid java name */
    public static /* synthetic */ SingleCharacter m9710copymxwnekA$default(SingleCharacter singleCharacter, String str, SingleShape singleShape, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = singleCharacter.name;
        }
        if ((i & 2) != 0) {
            singleShape = singleCharacter.shape;
        }
        if ((i & 4) != 0) {
            j = singleCharacter.color;
        }
        return singleCharacter.m9712copymxwnekA(str, singleShape, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SingleShape getShape() {
        return this.shape;
    }

    /* JADX INFO: renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
    public final long getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: copy-mxwnekA, reason: not valid java name */
    public final SingleCharacter m9712copymxwnekA(String name, SingleShape shape, long color) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(shape, "shape");
        return new SingleCharacter(name, shape, color, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SingleCharacter)) {
            return false;
        }
        SingleCharacter singleCharacter = (SingleCharacter) other;
        return Intrinsics.areEqual(this.name, singleCharacter.name) && this.shape == singleCharacter.shape && Color.m5204equalsimpl0(this.color, singleCharacter.color);
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + this.shape.hashCode()) * 31) + Color.m5210hashCodeimpl(this.color);
    }

    public String toString() {
        return "SingleCharacter(name=" + this.name + ", shape=" + this.shape + ", color=" + Color.m5211toStringimpl(this.color) + ")";
    }

    private SingleCharacter(String name, SingleShape shape, long color) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(shape, "shape");
        this.name = name;
        this.shape = shape;
        this.color = color;
    }

    /* JADX INFO: renamed from: getColor-0d7_KjU, reason: not valid java name */
    public final long m9713getColor0d7_KjU() {
        return this.color;
    }

    public final String getName() {
        return this.name;
    }

    public final SingleShape getShape() {
        return this.shape;
    }
}
