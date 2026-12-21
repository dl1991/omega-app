package com.openminis.app.ui.chat;

import android.content.Context;
import com.openminis.app.R;
import com.openminis.app.data.model.ThinkingLevel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ThinkingLevelLocalized.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"localizedName", "", "Lcom/openminis/app/data/model/ThinkingLevel;", "context", "Landroid/content/Context;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ThinkingLevelLocalizedKt {

    /* JADX INFO: compiled from: ThinkingLevelLocalized.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ThinkingLevel.values().length];
            try {
                iArr[ThinkingLevel.OFF.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ThinkingLevel.LOW.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ThinkingLevel.MEDIUM.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ThinkingLevel.HIGH.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[ThinkingLevel.XHIGH.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[ThinkingLevel.MAX.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[ThinkingLevel.ULTRA.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final String localizedName(ThinkingLevel $this$localizedName, Context context) {
        int i;
        Intrinsics.checkNotNullParameter($this$localizedName, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        switch (WhenMappings.$EnumSwitchMapping$0[$this$localizedName.ordinal()]) {
            case 1:
                i = R.string.thinking_level_off;
                break;
            case 2:
                i = R.string.thinking_level_low;
                break;
            case 3:
                i = R.string.thinking_level_medium;
                break;
            case 4:
                i = R.string.thinking_level_high;
                break;
            case 5:
                i = R.string.thinking_level_xhigh;
                break;
            case 6:
                i = R.string.thinking_level_max;
                break;
            case 7:
                i = R.string.thinking_level_ultra;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        String string = context.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
