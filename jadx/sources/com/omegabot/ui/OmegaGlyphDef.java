package com.omegabot.ui;

import androidx.autofill.HintConstants;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathNode;
import androidx.compose.ui.graphics.vector.PathParser;
import androidx.compose.ui.unit.Dp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaIcons.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u00132\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR!\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00058@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0016\u001a\u00020\u00178FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0011\u001a\u0004\b\u0018\u0010\u0019¨\u0006#"}, d2 = {"Lcom/omegabot/ui/OmegaGlyphDef;", "", HintConstants.AUTOFILL_HINT_NAME, "", "parts", "", "Lcom/omegabot/ui/GlyphPart;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getName", "()Ljava/lang/String;", "getParts", "()Ljava/util/List;", "paths", "Landroidx/compose/ui/graphics/Path;", "getPaths$app_githubDebug", "paths$delegate", "Lkotlin/Lazy;", "hasFilled", "", "getHasFilled", "()Z", "vector", "Landroidx/compose/ui/graphics/vector/ImageVector;", "getVector", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "vector$delegate", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OmegaGlyphDef {
    public static final int $stable = 0;
    private final String name;
    private final List<GlyphPart> parts;

    /* JADX INFO: renamed from: paths$delegate, reason: from kotlin metadata */
    private final Lazy paths;

    /* JADX INFO: renamed from: vector$delegate, reason: from kotlin metadata */
    private final Lazy vector;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OmegaGlyphDef copy$default(OmegaGlyphDef omegaGlyphDef, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = omegaGlyphDef.name;
        }
        if ((i & 2) != 0) {
            list = omegaGlyphDef.parts;
        }
        return omegaGlyphDef.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final List<GlyphPart> component2() {
        return this.parts;
    }

    public final OmegaGlyphDef copy(String name, List<GlyphPart> parts) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(parts, "parts");
        return new OmegaGlyphDef(name, parts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OmegaGlyphDef)) {
            return false;
        }
        OmegaGlyphDef omegaGlyphDef = (OmegaGlyphDef) other;
        return Intrinsics.areEqual(this.name, omegaGlyphDef.name) && Intrinsics.areEqual(this.parts, omegaGlyphDef.parts);
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + this.parts.hashCode();
    }

    public String toString() {
        return "OmegaGlyphDef(name=" + this.name + ", parts=" + this.parts + ")";
    }

    public OmegaGlyphDef(String name, List<GlyphPart> parts) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(parts, "parts");
        this.name = name;
        this.parts = parts;
        this.paths = LazyKt.lazy(new Function0() { // from class: com.omegabot.ui.OmegaGlyphDef$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OmegaGlyphDef.paths_delegate$lambda$1(this.f$0);
            }
        });
        this.vector = LazyKt.lazy(new Function0() { // from class: com.omegabot.ui.OmegaGlyphDef$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OmegaGlyphDef.vector_delegate$lambda$4(this.f$0);
            }
        });
    }

    public final String getName() {
        return this.name;
    }

    public final List<GlyphPart> getParts() {
        return this.parts;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List paths_delegate$lambda$1(OmegaGlyphDef this$0) {
        Iterable $this$map$iv = this$0.parts;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            GlyphPart it = (GlyphPart) item$iv$iv;
            destination$iv$iv.add(PathParser.toPath$default(new PathParser().parsePathString(it.getD()), null, 1, null));
        }
        return (List) destination$iv$iv;
    }

    public final List<Path> getPaths$app_githubDebug() {
        return (List) this.paths.getValue();
    }

    public final boolean getHasFilled() {
        Iterable $this$any$iv = this.parts;
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            GlyphPart it = (GlyphPart) element$iv;
            if (it.getKind() == PartKind.S) {
                return true;
            }
        }
        return false;
    }

    public final ImageVector getVector() {
        return (ImageVector) this.vector.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageVector vector_delegate$lambda$4(OmegaGlyphDef this$0) {
        ImageVector.Builder b = new ImageVector.Builder("omega_" + this$0.name, Dp.m7946constructorimpl(24), Dp.m7946constructorimpl(24), 24.0f, 24.0f, 0L, 0, false, 224, null);
        Iterable $this$forEach$iv = this$0.parts;
        for (Object element$iv : $this$forEach$iv) {
            GlyphPart p = (GlyphPart) element$iv;
            List<PathNode> nodes = new PathParser().parsePathString(p.getD()).toNodes();
            SolidColor solidColor = new SolidColor(Color.INSTANCE.m5229getBlack0d7_KjU(), null);
            Float strokeWidth = p.getStrokeWidth();
            ImageVector.Builder.m5939addPathoIyEayM$default(b, nodes, 0, null, null, 0.0f, solidColor, 0.0f, strokeWidth != null ? strokeWidth.floatValue() : 1.75f, StrokeCap.INSTANCE.m5574getRoundKaPHkGw(), StrokeJoin.INSTANCE.m5585getRoundLxFBmk8(), 0.0f, 0.0f, 0.0f, 0.0f, 15446, null);
        }
        return b.build();
    }
}
