package com.openminis.app.ui.sandbox;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.Inventory2Kt;
import androidx.compose.material.icons.filled.TerrainKt;
import androidx.compose.material.icons.outlined.JavascriptKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import com.omegabot.ui.OmegaTokens;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: MirrorSettingsScreen.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016j\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/ui/sandbox/MirrorCategory;", "", "key", "", "displayName", "configPath", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "getDisplayName", "getConfigPath", "ALPINE", "PIP", "NPM", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "iconColor", "Landroidx/compose/ui/graphics/Color;", "getIconColor-0d7_KjU", "()J", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum MirrorCategory {
    ALPINE("alpine", "Alpine APK", "etc/apk/repositories"),
    PIP("pip", "Python pip", "etc/pip/pip.conf"),
    NPM("npm", "Node.js npm", "root/.npmrc");

    private final String configPath;
    private final String displayName;
    private final String key;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: compiled from: MirrorSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MirrorCategory.values().length];
            try {
                iArr[MirrorCategory.ALPINE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[MirrorCategory.PIP.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[MirrorCategory.NPM.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    MirrorCategory(String key, String displayName, String configPath) {
        this.key = key;
        this.displayName = displayName;
        this.configPath = configPath;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getConfigPath() {
        return this.configPath;
    }

    public final ImageVector getIcon() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return TerrainKt.getTerrain(Icons.Filled.INSTANCE);
            case 2:
                return Inventory2Kt.getInventory2(Icons.Filled.INSTANCE);
            case 3:
                return JavascriptKt.getJavascript(Icons.Outlined.INSTANCE);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: getIconColor-0d7_KjU, reason: not valid java name */
    public final long m11591getIconColor0d7_KjU() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return OmegaTokens.INSTANCE.m9409getAccent0d7_KjU();
            case 2:
                return OmegaTokens.INSTANCE.m9415getOk0d7_KjU();
            case 3:
                return OmegaTokens.INSTANCE.m9411getBad0d7_KjU();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static EnumEntries<MirrorCategory> getEntries() {
        return $ENTRIES;
    }
}
