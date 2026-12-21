package com.openminis.app.ui.glass;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.ChatBubbleKt;
import androidx.compose.material.icons.outlined.ChatBubbleOutlineKt;
import androidx.compose.material.icons.outlined.DynamicFeedKt;
import androidx.compose.material.icons.outlined.GroupsKt;
import androidx.compose.material.icons.outlined.LightbulbKt;
import androidx.compose.material.icons.outlined.SettingsKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import com.openminis.app.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: GlassTabBar.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/ui/glass/GlassTab;", "", "labelRes", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "selectedIcon", "<init>", "(Ljava/lang/String;IILandroidx/compose/ui/graphics/vector/ImageVector;Landroidx/compose/ui/graphics/vector/ImageVector;)V", "getLabelRes", "()I", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getSelectedIcon", "CHATS", "FEED", "IDEAS", "GROUPS", "SETTINGS", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum GlassTab {
    CHATS(R.string.glass_tab_chats, ChatBubbleOutlineKt.getChatBubbleOutline(Icons.Outlined.INSTANCE), ChatBubbleKt.getChatBubble(Icons.Filled.INSTANCE)),
    FEED(R.string.glass_tab_feed, DynamicFeedKt.getDynamicFeed(Icons.Outlined.INSTANCE), androidx.compose.material.icons.filled.DynamicFeedKt.getDynamicFeed(Icons.Filled.INSTANCE)),
    IDEAS(R.string.glass_tab_ideas, LightbulbKt.getLightbulb(Icons.Outlined.INSTANCE), androidx.compose.material.icons.filled.LightbulbKt.getLightbulb(Icons.Filled.INSTANCE)),
    GROUPS(R.string.glass_tab_groups, GroupsKt.getGroups(Icons.Outlined.INSTANCE), androidx.compose.material.icons.filled.GroupsKt.getGroups(Icons.Filled.INSTANCE)),
    SETTINGS(R.string.glass_tab_settings, SettingsKt.getSettings(Icons.Outlined.INSTANCE), androidx.compose.material.icons.filled.SettingsKt.getSettings(Icons.Filled.INSTANCE));

    private final ImageVector icon;
    private final int labelRes;
    private final ImageVector selectedIcon;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    GlassTab(int labelRes, ImageVector icon, ImageVector selectedIcon) {
        this.labelRes = labelRes;
        this.icon = icon;
        this.selectedIcon = selectedIcon;
    }

    public final ImageVector getIcon() {
        return this.icon;
    }

    public final int getLabelRes() {
        return this.labelRes;
    }

    public final ImageVector getSelectedIcon() {
        return this.selectedIcon;
    }

    public static EnumEntries<GlassTab> getEntries() {
        return $ENTRIES;
    }
}
