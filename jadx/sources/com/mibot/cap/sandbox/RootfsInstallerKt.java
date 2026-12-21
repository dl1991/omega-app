package com.mibot.cap.sandbox;

import com.mibot.i18n.UiTextKt;
import com.openminis.app.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RootfsInstaller.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"label", "", "Lcom/mibot/cap/sandbox/InstallStep;", "getLabel", "(Lcom/mibot/cap/sandbox/InstallStep;)Ljava/lang/String;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RootfsInstallerKt {

    /* JADX INFO: compiled from: RootfsInstaller.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InstallStep.values().length];
            try {
                iArr[InstallStep.Check.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[InstallStep.Extract.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[InstallStep.Configure.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[InstallStep.Skills.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[InstallStep.Done.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final String getLabel(InstallStep $this$label) {
        Intrinsics.checkNotNullParameter($this$label, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[$this$label.ordinal()]) {
            case 1:
                return UiTextKt.tr(R.string.install_check, new Object[0]);
            case 2:
                return UiTextKt.tr(R.string.install_extract, new Object[0]);
            case 3:
                return UiTextKt.tr(R.string.install_configure, new Object[0]);
            case 4:
                return UiTextKt.tr(R.string.install_skills, new Object[0]);
            case 5:
                return UiTextKt.tr(R.string.result_completed, new Object[0]);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
