package com.openminis.app.ui.components;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.MenuDefaults;
import androidx.compose.material3.MenuItemColors;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;

/* JADX INFO: compiled from: MinisMenu.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\tH\u0007¢\u0006\u0002\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/ui/components/MinisMenuDefaults;", "", "<init>", "()V", "ItemPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "getItemPadding", "()Landroidx/compose/foundation/layout/PaddingValues;", "itemColors", "Landroidx/compose/material3/MenuItemColors;", "textColor", "Landroidx/compose/ui/graphics/Color;", "leadingIconColor", "trailingIconColor", "itemColors-RGew2ao", "(JJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/MenuItemColors;", "destructiveItemColors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/MenuItemColors;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MinisMenuDefaults {
    public static final int $stable = 0;
    public static final MinisMenuDefaults INSTANCE = new MinisMenuDefaults();
    private static final PaddingValues ItemPadding = PaddingKt.m829PaddingValuesYgX7TsA(Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(0));

    private MinisMenuDefaults() {
    }

    public final PaddingValues getItemPadding() {
        return ItemPadding;
    }

    /* JADX INFO: renamed from: itemColors-RGew2ao, reason: not valid java name */
    public final MenuItemColors m11116itemColorsRGew2ao(long textColor, long leadingIconColor, long trailingIconColor, Composer $composer, int $changed, int i) {
        $composer.startReplaceGroup(-1479684414);
        ComposerKt.sourceInformation($composer, "C(itemColors)P(1:c#ui.graphics.Color,0:c#ui.graphics.Color,2:c#ui.graphics.Color)290@14733L11,291@14804L11,292@14874L11,293@14941L140:MinisMenu.kt#dpus3e");
        long textColor2 = (i & 1) != 0 ? MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface() : textColor;
        long leadingIconColor2 = (i & 2) != 0 ? MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary() : leadingIconColor;
        long trailingIconColor2 = (i & 4) != 0 ? MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant() : trailingIconColor;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1479684414, $changed, -1, "com.openminis.app.ui.components.MinisMenuDefaults.itemColors (MinisMenu.kt:293)");
        }
        MenuItemColors menuItemColorsM2761itemColors5tl4gsc = MenuDefaults.INSTANCE.m2761itemColors5tl4gsc(textColor2, leadingIconColor2, trailingIconColor2, 0L, 0L, 0L, $composer, ($changed & 14) | ($changed & 112) | ($changed & 896) | (MenuDefaults.$stable << 18), 56);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return menuItemColorsM2761itemColors5tl4gsc;
    }

    public final MenuItemColors destructiveItemColors(Composer $composer, int $changed) {
        $composer.startReplaceGroup(-605587573);
        ComposerKt.sourceInformation($composer, "C(destructiveItemColors)301@15208L11,302@15268L11,303@15329L11,300@15162L191:MinisMenu.kt#dpus3e");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-605587573, $changed, -1, "com.openminis.app.ui.components.MinisMenuDefaults.destructiveItemColors (MinisMenu.kt:300)");
        }
        MenuItemColors menuItemColorsM2761itemColors5tl4gsc = MenuDefaults.INSTANCE.m2761itemColors5tl4gsc(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), 0L, 0L, 0L, $composer, MenuDefaults.$stable << 18, 56);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return menuItemColorsM2761itemColors5tl4gsc;
    }
}
