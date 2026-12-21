package com.openminis.app.ui.quota;

import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.graphics.Color;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.quota.QuotaLevel;
import com.openminis.app.ui.navigation.Routes;
import com.openminis.app.ui.theme.ChatColorsKt;
import com.openminis.app.ui.theme.ChatPalette;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuotaPickerHints.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/ui/quota/QuotaTagStyle;", "", "<init>", "()V", Routes.BACKGROUND, "Landroidx/compose/ui/graphics/Color;", "level", "Lcom/openminis/app/quota/QuotaLevel;", "background-XeAY9LY", "(Lcom/openminis/app/quota/QuotaLevel;Landroidx/compose/runtime/Composer;I)J", "foreground", "normal", "foreground-F_KgnUc", "(Lcom/openminis/app/quota/QuotaLevel;JLandroidx/compose/runtime/Composer;I)J", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QuotaTagStyle {
    public static final int $stable = 0;
    public static final QuotaTagStyle INSTANCE = new QuotaTagStyle();

    /* JADX INFO: compiled from: QuotaPickerHints.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[QuotaLevel.values().length];
            try {
                iArr[QuotaLevel.normal.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[QuotaLevel.low.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[QuotaLevel.depleted.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private QuotaTagStyle() {
    }

    /* JADX INFO: renamed from: background-XeAY9LY, reason: not valid java name */
    public final long m11501backgroundXeAY9LY(QuotaLevel level, Composer $composer, int $changed) {
        long jM9411getBad0d7_KjU;
        Intrinsics.checkNotNullParameter(level, "level");
        $composer.startReplaceGroup(44529064);
        ComposerKt.sourceInformation($composer, "C(background)62@2843L7,64@2935L11:QuotaPickerHints.kt#flmudw");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(44529064, $changed, -1, "com.openminis.app.ui.quota.QuotaTagStyle.background (QuotaPickerHints.kt:61)");
        }
        ProvidableCompositionLocal<ChatPalette> localChatPalette = ChatColorsKt.getLocalChatPalette();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localChatPalette);
        ComposerKt.sourceInformationMarkerEnd($composer);
        boolean dark = ((ChatPalette) objConsume).isDark();
        if (level != QuotaLevel.normal) {
            if (level == QuotaLevel.low) {
                jM9411getBad0d7_KjU = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
            } else {
                if (level != QuotaLevel.depleted) {
                    throw new NoWhenBranchMatchedException();
                }
                jM9411getBad0d7_KjU = OmegaTokens.INSTANCE.m9411getBad0d7_KjU();
            }
        } else {
            long onSurface = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface();
            jM9411getBad0d7_KjU = Color.m5201copywmQWz5c(onSurface, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurface) : dark ? 0.12f : 0.08f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurface) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurface) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurface) : 0.0f);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return jM9411getBad0d7_KjU;
    }

    /* JADX INFO: renamed from: foreground-F_KgnUc, reason: not valid java name */
    public final long m11502foregroundF_KgnUc(QuotaLevel level, long normal, Composer $composer, int $changed) {
        long jM5229getBlack0d7_KjU;
        Intrinsics.checkNotNullParameter(level, "level");
        $composer.startReplaceGroup(543742538);
        ComposerKt.sourceInformation($composer, "C(foreground)P(!,1:c#ui.graphics.Color):QuotaPickerHints.kt#flmudw");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(543742538, $changed, -1, "com.openminis.app.ui.quota.QuotaTagStyle.foreground (QuotaPickerHints.kt:71)");
        }
        switch (WhenMappings.$EnumSwitchMapping$0[level.ordinal()]) {
            case 1:
                jM5229getBlack0d7_KjU = normal;
                break;
            case 2:
                jM5229getBlack0d7_KjU = Color.INSTANCE.m5229getBlack0d7_KjU();
                break;
            case 3:
                jM5229getBlack0d7_KjU = Color.INSTANCE.m5240getWhite0d7_KjU();
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return jM5229getBlack0d7_KjU;
    }
}
