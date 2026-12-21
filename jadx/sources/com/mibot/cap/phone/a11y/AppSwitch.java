package com.mibot.cap.phone.a11y;

import com.mibot.cap.phone.shell.MainScreenWatch;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppSwitch.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\\\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b0\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¨\u0006\u0012"}, d2 = {"Lcom/mibot/cap/phone/a11y/AppSwitch;", "", "<init>", "()V", "switchedTo", "Lcom/mibot/cap/phone/a11y/AppSwitch$Switch;", "target", "", "current", MainScreenWatch.KEY_SAME_TASK, "Lkotlin/Function0;", "", "partOfTask", "", "settingsPage", "Lkotlin/Function1;", "otherCopy", "Switch", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppSwitch {
    public static final int $stable = 0;
    public static final AppSwitch INSTANCE = new AppSwitch();

    private AppSwitch() {
    }

    /* JADX INFO: compiled from: AppSwitch.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/mibot/cap/phone/a11y/AppSwitch$Switch;", "", "packageName", "", "byTarget", "", "<init>", "(Ljava/lang/String;Z)V", "getPackageName", "()Ljava/lang/String;", "getByTarget", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Switch {
        public static final int $stable = 0;
        private final boolean byTarget;
        private final String packageName;

        public static /* synthetic */ Switch copy$default(Switch r0, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = r0.packageName;
            }
            if ((i & 2) != 0) {
                z = r0.byTarget;
            }
            return r0.copy(str, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getByTarget() {
            return this.byTarget;
        }

        public final Switch copy(String packageName, boolean byTarget) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            return new Switch(packageName, byTarget);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Switch)) {
                return false;
            }
            Switch r1 = (Switch) other;
            return Intrinsics.areEqual(this.packageName, r1.packageName) && this.byTarget == r1.byTarget;
        }

        public int hashCode() {
            return (this.packageName.hashCode() * 31) + Boolean.hashCode(this.byTarget);
        }

        public String toString() {
            return "Switch(packageName=" + this.packageName + ", byTarget=" + this.byTarget + ")";
        }

        public Switch(String packageName, boolean byTarget) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            this.packageName = packageName;
            this.byTarget = byTarget;
        }

        public final boolean getByTarget() {
            return this.byTarget;
        }

        public final String getPackageName() {
            return this.packageName;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Switch switchedTo$default(AppSwitch appSwitch, String str, String str2, Function0 function0, Set set, Function1 function1, Function0 function2, int i, Object obj) {
        Function0 function3;
        if ((i & 32) == 0) {
            function3 = function2;
        } else {
            function3 = new Function0() { // from class: com.mibot.cap.phone.a11y.AppSwitch$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(AppSwitch.switchedTo$lambda$0());
                }
            };
        }
        return appSwitch.switchedTo(str, str2, function0, set, function1, function3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean switchedTo$lambda$0() {
        return false;
    }

    public final Switch switchedTo(String target, String current, Function0<Boolean> sameTask, Set<String> partOfTask, Function1<? super String, Boolean> settingsPage, Function0<Boolean> otherCopy) {
        Intrinsics.checkNotNullParameter(sameTask, "sameTask");
        Intrinsics.checkNotNullParameter(partOfTask, "partOfTask");
        Intrinsics.checkNotNullParameter(settingsPage, "settingsPage");
        Intrinsics.checkNotNullParameter(otherCopy, "otherCopy");
        if (target != null && Intrinsics.areEqual(current, target)) {
            if (otherCopy.invoke().booleanValue()) {
                return new Switch(current, false);
            }
            return null;
        }
        if (target == null || current == null || partOfTask.contains(current)) {
            return null;
        }
        if (!sameTask.invoke().booleanValue()) {
            return new Switch(current, false);
        }
        if (settingsPage.invoke(current).booleanValue()) {
            return null;
        }
        return new Switch(current, true);
    }
}
