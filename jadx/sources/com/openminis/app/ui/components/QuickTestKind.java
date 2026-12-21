package com.openminis.app.ui.components;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.GraphicEqKt;
import androidx.compose.material.icons.outlined.ImageKt;
import androidx.compose.material.icons.outlined.MicKt;
import androidx.compose.material.icons.outlined.TextFieldsKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import com.openminis.app.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: QuickTestSheet.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/ui/components/QuickTestKind;", "", "<init>", "(Ljava/lang/String;I)V", "IMAGE_GEN", "SPEECH_OUT", "TRANSCRIPTION", "TEXT", "titleRes", "", "getTitleRes", "()I", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum QuickTestKind {
    IMAGE_GEN,
    SPEECH_OUT,
    TRANSCRIPTION,
    TEXT;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: compiled from: QuickTestSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[QuickTestKind.values().length];
            try {
                iArr[QuickTestKind.TEXT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[QuickTestKind.IMAGE_GEN.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[QuickTestKind.SPEECH_OUT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[QuickTestKind.TRANSCRIPTION.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final int getTitleRes() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return R.string.quicktest_kind_text;
            case 2:
                return R.string.quicktest_kind_image;
            case 3:
                return R.string.quicktest_kind_speech;
            case 4:
                return R.string.quicktest_kind_transcription;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final ImageVector getIcon() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return TextFieldsKt.getTextFields(Icons.Outlined.INSTANCE);
            case 2:
                return ImageKt.getImage(Icons.Outlined.INSTANCE);
            case 3:
                return GraphicEqKt.getGraphicEq(Icons.Outlined.INSTANCE);
            case 4:
                return MicKt.getMic(Icons.Outlined.INSTANCE);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static EnumEntries<QuickTestKind> getEntries() {
        return $ENTRIES;
    }
}
