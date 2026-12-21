package com.omegabot.ui;

import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.vector.PathParser;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaIconStyles.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00078@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0013\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/omegabot/ui/OGlyph;", "", "minX", "", "minY", "box", "layers", "", "Lcom/omegabot/ui/OLayer;", "<init>", "(FFFLjava/util/List;)V", "getMinX", "()F", "getMinY", "getBox", "getLayers", "()Ljava/util/List;", "paths", "Landroidx/compose/ui/graphics/Path;", "getPaths$app_githubDebug", "paths$delegate", "Lkotlin/Lazy;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OGlyph {
    public static final int $stable = 0;
    private final float box;
    private final List<OLayer> layers;
    private final float minX;
    private final float minY;

    /* JADX INFO: renamed from: paths$delegate, reason: from kotlin metadata */
    private final Lazy paths;

    public OGlyph(float minX, float minY, float box, List<OLayer> layers) {
        Intrinsics.checkNotNullParameter(layers, "layers");
        this.minX = minX;
        this.minY = minY;
        this.box = box;
        this.layers = layers;
        this.paths = LazyKt.lazy(new Function0() { // from class: com.omegabot.ui.OGlyph$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OGlyph.paths_delegate$lambda$1(this.f$0);
            }
        });
    }

    public final float getBox() {
        return this.box;
    }

    public final List<OLayer> getLayers() {
        return this.layers;
    }

    public final float getMinX() {
        return this.minX;
    }

    public final float getMinY() {
        return this.minY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List paths_delegate$lambda$1(OGlyph this$0) {
        Iterable $this$map$iv = this$0.layers;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            OLayer it = (OLayer) item$iv$iv;
            destination$iv$iv.add(PathParser.toPath$default(new PathParser().parsePathString(it.getD()), null, 1, null));
        }
        return (List) destination$iv$iv;
    }

    public final List<Path> getPaths$app_githubDebug() {
        return (List) this.paths.getValue();
    }
}
