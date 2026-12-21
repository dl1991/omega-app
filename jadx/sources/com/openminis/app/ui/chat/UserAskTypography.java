package com.openminis.app.ui.chat;

import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnit;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: UserAskCard.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0081\b\u0018\u0000 (2\u00020\u0001:\u0001(B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0002J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u000b\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\f\u0010\u0007R\u0011\u0010\r\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0007R\u0011\u0010\u000f\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0007R\u0011\u0010\u0011\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0007R\u0011\u0010\u0013\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0007R\u0011\u0010\u0015\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0007R\u0011\u0010\u0017\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0007R\u0011\u0010\u0019\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0007R\u0011\u0010\u001b\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0007R\u0011\u0010\u001d\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0007¨\u0006)"}, d2 = {"Lcom/openminis/app/ui/chat/UserAskTypography;", "", ChatSearchUnits.BODY, "", "<init>", "(F)V", "getBody", "()F", "size", "ratio", "floor", "question", "getQuestion", "optionTitle", "getOptionTitle", "optionDetail", "getOptionDetail", "secondary", "getSecondary", ChatSearchUnits.TITLE, "getTitle", "meta", "getMeta", "chip", "getChip", "chipLineHeight", "getChipLineHeight", "button", "getButton", "icon", "getIcon", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UserAskTypography {
    public static final int $stable = 0;
    public static final float BODY_REFERENCE = 16.5f;
    private final float body;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final float MIN_TAP_HEIGHT = Dp.m7946constructorimpl(44);
    private static final float CHIP_LINE_RATIO = TextUnit.m8140getValueimpl(TaskCardMetrics.INSTANCE.m10902getChipLineHeightXSAIIZE()) / TextUnit.m8140getValueimpl(TaskCardMetrics.INSTANCE.m10903getChipSizeXSAIIZE());

    public static /* synthetic */ UserAskTypography copy$default(UserAskTypography userAskTypography, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = userAskTypography.body;
        }
        return userAskTypography.copy(f);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getBody() {
        return this.body;
    }

    public final UserAskTypography copy(float body) {
        return new UserAskTypography(body);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof UserAskTypography) && Float.compare(this.body, ((UserAskTypography) other).body) == 0;
    }

    public int hashCode() {
        return Float.hashCode(this.body);
    }

    public String toString() {
        return "UserAskTypography(body=" + this.body + ")";
    }

    public UserAskTypography(float body) {
        this.body = body;
    }

    public final float getBody() {
        return this.body;
    }

    private final float size(float ratio, float floor) {
        return Math.max(floor, Math.round((this.body * ratio) * 2) / 2.0f);
    }

    public final float getQuestion() {
        return size(1.0f, 13.0f);
    }

    public final float getOptionTitle() {
        return size(0.97f, 13.0f);
    }

    public final float getOptionDetail() {
        return size(0.82f, 12.0f);
    }

    public final float getSecondary() {
        return size(0.88f, 12.5f);
    }

    public final float getTitle() {
        return size(0.91f, 13.0f);
    }

    public final float getMeta() {
        return size(0.76f, 11.0f);
    }

    public final float getChip() {
        return size(0.66f, 10.0f);
    }

    public final float getChipLineHeight() {
        return getChip() * CHIP_LINE_RATIO;
    }

    public final float getButton() {
        return size(0.97f, 14.0f);
    }

    public final float getIcon() {
        return size(1.03f, 15.0f);
    }

    /* JADX INFO: compiled from: UserAskCard.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0013\u0010\u0006\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/ui/chat/UserAskTypography$Companion;", "", "<init>", "()V", "BODY_REFERENCE", "", "MIN_TAP_HEIGHT", "Landroidx/compose/ui/unit/Dp;", "getMIN_TAP_HEIGHT-D9Ej5fM", "()F", "F", "CHIP_LINE_RATIO", "getCHIP_LINE_RATIO", "forScale", "Lcom/openminis/app/ui/chat/UserAskTypography;", "scale", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: renamed from: getMIN_TAP_HEIGHT-D9Ej5fM, reason: not valid java name */
        public final float m10963getMIN_TAP_HEIGHTD9Ej5fM() {
            return UserAskTypography.MIN_TAP_HEIGHT;
        }

        public final float getCHIP_LINE_RATIO() {
            return UserAskTypography.CHIP_LINE_RATIO;
        }

        public final UserAskTypography forScale(float scale) {
            return new UserAskTypography(16.5f * scale);
        }
    }
}
