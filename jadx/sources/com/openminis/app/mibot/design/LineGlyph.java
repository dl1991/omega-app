package com.openminis.app.mibot.design;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathNode;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.unit.Dp;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MibotIcons.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u001bH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\f\u001a\u00020\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0012\u001a\u00020\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0013\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0016\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/mibot/design/LineGlyph;", "", "id", "", "paths", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getPaths", "()Ljava/util/List;", "outline", "Landroidx/compose/ui/graphics/vector/ImageVector;", "getOutline", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "outline$delegate", "Lkotlin/Lazy;", "bold", "getBold", "bold$delegate", "fill", "getFill", "fill$delegate", "build", "stroke", "", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LineGlyph {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: bold$delegate, reason: from kotlin metadata */
    private final Lazy bold;

    /* JADX INFO: renamed from: fill$delegate, reason: from kotlin metadata */
    private final Lazy fill;
    private final String id;

    /* JADX INFO: renamed from: outline$delegate, reason: from kotlin metadata */
    private final Lazy outline;
    private final List<String> paths;

    public LineGlyph(String id, List<String> paths) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(paths, "paths");
        this.id = id;
        this.paths = paths;
        this.outline = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineGlyph$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LineGlyph.outline_delegate$lambda$0(this.f$0);
            }
        });
        this.bold = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineGlyph$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LineGlyph.bold_delegate$lambda$1(this.f$0);
            }
        });
        this.fill = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineGlyph$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LineGlyph.fill_delegate$lambda$2(this.f$0);
            }
        });
    }

    public final String getId() {
        return this.id;
    }

    public final List<String> getPaths() {
        return this.paths;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageVector outline_delegate$lambda$0(LineGlyph this$0) {
        return this$0.build(1.6f, false);
    }

    public final ImageVector getOutline() {
        return (ImageVector) this.outline.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageVector bold_delegate$lambda$1(LineGlyph this$0) {
        return this$0.build(1.95f, false);
    }

    public final ImageVector getBold() {
        return (ImageVector) this.bold.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageVector fill_delegate$lambda$2(LineGlyph this$0) {
        return this$0.build(0.0f, true);
    }

    public final ImageVector getFill() {
        return (ImageVector) this.fill.getValue();
    }

    private final ImageVector build(float stroke, boolean fill) {
        ImageVector.Builder b = new ImageVector.Builder("Line." + this.id + (fill ? ".fill" : ""), Dp.m7946constructorimpl(24), Dp.m7946constructorimpl(24), 24.0f, 24.0f, 0L, 0, false, 224, null);
        for (String p : this.paths) {
            List<PathNode> listAddPathNodes = VectorKt.addPathNodes(p);
            if (fill) {
                ImageVector.Builder.m5939addPathoIyEayM$default(b, listAddPathNodes, 0, null, new SolidColor(Color.INSTANCE.m5229getBlack0d7_KjU(), null), 0.0f, null, 0.0f, 0.0f, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, 16374, null);
            } else {
                ImageVector.Builder.m5939addPathoIyEayM$default(b, listAddPathNodes, 0, null, null, 0.0f, new SolidColor(Color.INSTANCE.m5229getBlack0d7_KjU(), null), 0.0f, stroke, StrokeCap.INSTANCE.m5574getRoundKaPHkGw(), StrokeJoin.INSTANCE.m5585getRoundLxFBmk8(), 0.0f, 0.0f, 0.0f, 0.0f, 15446, null);
            }
        }
        return b.build();
    }
}
