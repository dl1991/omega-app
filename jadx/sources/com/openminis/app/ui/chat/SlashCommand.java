package com.openminis.app.ui.chat;

import androidx.compose.ui.graphics.vector.ImageVector;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatModels.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0013R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0013¨\u0006 "}, d2 = {"Lcom/openminis/app/ui/chat/SlashCommand;", "", "id", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", ChatSearchUnits.TITLE, "subtitle", "isSkill", "", "isMcp", "<init>", "(Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Ljava/lang/String;ZZ)V", "getId", "()Ljava/lang/String;", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getTitle", "getSubtitle", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SlashCommand {
    public static final int $stable = 0;
    private final ImageVector icon;
    private final String id;
    private final boolean isMcp;
    private final boolean isSkill;
    private final String subtitle;
    private final String title;

    public static /* synthetic */ SlashCommand copy$default(SlashCommand slashCommand, String str, ImageVector imageVector, String str2, String str3, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = slashCommand.id;
        }
        if ((i & 2) != 0) {
            imageVector = slashCommand.icon;
        }
        ImageVector imageVector2 = imageVector;
        if ((i & 4) != 0) {
            str2 = slashCommand.title;
        }
        String str4 = str2;
        if ((i & 8) != 0) {
            str3 = slashCommand.subtitle;
        }
        String str5 = str3;
        if ((i & 16) != 0) {
            z = slashCommand.isSkill;
        }
        boolean z3 = z;
        if ((i & 32) != 0) {
            z2 = slashCommand.isMcp;
        }
        return slashCommand.copy(str, imageVector2, str4, str5, z3, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ImageVector getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsSkill() {
        return this.isSkill;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsMcp() {
        return this.isMcp;
    }

    public final SlashCommand copy(String id, ImageVector icon, String title, String subtitle, boolean isSkill, boolean isMcp) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        return new SlashCommand(id, icon, title, subtitle, isSkill, isMcp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SlashCommand)) {
            return false;
        }
        SlashCommand slashCommand = (SlashCommand) other;
        return Intrinsics.areEqual(this.id, slashCommand.id) && Intrinsics.areEqual(this.icon, slashCommand.icon) && Intrinsics.areEqual(this.title, slashCommand.title) && Intrinsics.areEqual(this.subtitle, slashCommand.subtitle) && this.isSkill == slashCommand.isSkill && this.isMcp == slashCommand.isMcp;
    }

    public int hashCode() {
        return (((((((((this.id.hashCode() * 31) + this.icon.hashCode()) * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + Boolean.hashCode(this.isSkill)) * 31) + Boolean.hashCode(this.isMcp);
    }

    public String toString() {
        return "SlashCommand(id=" + this.id + ", icon=" + this.icon + ", title=" + this.title + ", subtitle=" + this.subtitle + ", isSkill=" + this.isSkill + ", isMcp=" + this.isMcp + ")";
    }

    public SlashCommand(String id, ImageVector icon, String title, String subtitle, boolean isSkill, boolean isMcp) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        this.id = id;
        this.icon = icon;
        this.title = title;
        this.subtitle = subtitle;
        this.isSkill = isSkill;
        this.isMcp = isMcp;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SlashCommand(String str, ImageVector imageVector, String str2, String str3, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z3;
        boolean z4;
        if ((i & 16) == 0) {
            z3 = z;
        } else {
            z3 = false;
        }
        if ((i & 32) == 0) {
            z4 = z2;
        } else {
            z4 = false;
        }
        this(str, imageVector, str2, str3, z3, z4);
    }

    public final String getId() {
        return this.id;
    }

    public final ImageVector getIcon() {
        return this.icon;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final boolean isSkill() {
        return this.isSkill;
    }

    public final boolean isMcp() {
        return this.isMcp;
    }
}
