package com.openminis.app.ui.chat;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContextUsageHintUi.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\b\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/ui/chat/ContextUsageColors;", "", "<init>", "()V", "textHighlight", "Landroidx/compose/ui/graphics/Color;", "tier", "Lcom/openminis/app/ui/chat/ContextUsage$Tier;", "textHighlight-XeAY9LY", "(Lcom/openminis/app/ui/chat/ContextUsage$Tier;Landroidx/compose/runtime/Composer;I)J", "glow", "glow-ijrfgN4", "glowAlpha", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContextUsageColors {
    public static final int $stable = 0;
    public static final ContextUsageColors INSTANCE = new ContextUsageColors();

    /* JADX INFO: compiled from: ContextUsageHintUi.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ContextUsage.Tier.values().length];
            try {
                iArr[ContextUsage.Tier.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ContextUsage.Tier.WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ContextUsage.Tier.CRITICAL.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ContextUsageColors() {
    }

    /* JADX INFO: renamed from: textHighlight-XeAY9LY, reason: not valid java name */
    public final long m10651textHighlightXeAY9LY(ContextUsage.Tier tier, Composer $composer, int $changed) {
        long jM5239getUnspecified0d7_KjU;
        Intrinsics.checkNotNullParameter(tier, "tier");
        $composer.startReplaceGroup(365033729);
        ComposerKt.sourceInformation($composer, "C(textHighlight):ContextUsageHintUi.kt#6dln9g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(365033729, $changed, -1, "com.openminis.app.ui.chat.ContextUsageColors.textHighlight (ContextUsageHintUi.kt:51)");
        }
        switch (WhenMappings.$EnumSwitchMapping$0[tier.ordinal()]) {
            case 1:
                jM5239getUnspecified0d7_KjU = Color.INSTANCE.m5239getUnspecified0d7_KjU();
                break;
            case 2:
                long jColor = ColorKt.Color(4287261242L);
                jM5239getUnspecified0d7_KjU = Color.m5201copywmQWz5c(jColor, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jColor) : 0.55f, (14 & 2) != 0 ? Color.m5209getRedimpl(jColor) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jColor) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jColor) : 0.0f);
                break;
            case 3:
                long jColor2 = ColorKt.Color(4287515460L);
                jM5239getUnspecified0d7_KjU = Color.m5201copywmQWz5c(jColor2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jColor2) : 0.55f, (14 & 2) != 0 ? Color.m5209getRedimpl(jColor2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jColor2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jColor2) : 0.0f);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return jM5239getUnspecified0d7_KjU;
    }

    /* JADX INFO: renamed from: glow-ijrfgN4, reason: not valid java name */
    public final Color m10650glowijrfgN4(ContextUsage.Tier tier) {
        Intrinsics.checkNotNullParameter(tier, "tier");
        switch (WhenMappings.$EnumSwitchMapping$0[tier.ordinal()]) {
            case 1:
                return null;
            case 2:
                return Color.m5193boximpl(ColorKt.Color(4294947584L));
            case 3:
                return Color.m5193boximpl(ColorKt.Color(4293212469L));
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final float glowAlpha(ContextUsage.Tier tier) {
        Intrinsics.checkNotNullParameter(tier, "tier");
        switch (WhenMappings.$EnumSwitchMapping$0[tier.ordinal()]) {
            case 1:
                return 0.0f;
            case 2:
                return 0.11f;
            case 3:
                return 0.1f;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
