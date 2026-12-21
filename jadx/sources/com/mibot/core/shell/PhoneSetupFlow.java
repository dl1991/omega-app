package com.mibot.core.shell;

import androidx.core.app.NotificationCompat;
import com.mibot.core.observation.ObservationKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PhoneSetupFlow.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J&\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001d\u001a\u00020\u0011J\u0018\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0018\u0010 \u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010!\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0018\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u001d\u0010$\u001a\u0004\u0018\u00010\u00152\u0006\u0010#\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0002\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0018\u0010(\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u001a\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010#\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J:\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020.0-2\u0006\u0010/\u001a\u0002002\u0006\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u00101\u001a\u0004\u0018\u00010\b2\b\b\u0002\u00102\u001a\u00020.H\u0002J\u0016\u00103\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u00104\u001a\u00020\u0015R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u000e\u0010\r\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/mibot/core/shell/PhoneSetupFlow;", "", "<init>", "()V", "SWITCH_RELATED", "", "Lcom/mibot/core/shell/BuiltinShellFailure;", "REVISITABLE", "Lcom/mibot/core/shell/SetupStep;", "getREVISITABLE", "()Ljava/util/Set;", "CONFIRMABLE", "getCONFIRMABLE", "STALL_MS", "", "USB_FAILURES", "view", "Lcom/mibot/core/shell/SetupView;", "i", "Lcom/mibot/core/shell/SetupInputs;", "unavailable", "", "developerSettingsMissing", "wirelessMissing", NotificationCompat.CATEGORY_STATUS, "Lcom/mibot/core/shell/BuiltinShellStatus;", "restart", "Lcom/mibot/core/shell/HelperRestart;", "stallPoint", "v", "usbFallback", "steps", "natural", "working", "blocks", "step", "detected", "(Lcom/mibot/core/shell/SetupStep;Lcom/mibot/core/shell/SetupInputs;)Ljava/lang/Boolean;", "suspect", "Lcom/mibot/core/shell/SetupSuspect;", "guide", "notifyIssue", "Lcom/mibot/core/shell/PairingNotifyIssue;", "WIRELESS_STEPS", "marks", "", "Lcom/mibot/core/shell/StepMark;", "done", "", "current", "mark", "effectiveStatus", "repair", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoneSetupFlow {
    public static final long STALL_MS = 45000;
    public static final PhoneSetupFlow INSTANCE = new PhoneSetupFlow();
    private static final Set<BuiltinShellFailure> SWITCH_RELATED = SetsKt.setOf((Object[]) new BuiltinShellFailure[]{BuiltinShellFailure.PairingWindowClosed, BuiltinShellFailure.ConnectFailed, BuiltinShellFailure.Unknown});
    private static final Set<SetupStep> REVISITABLE = SetsKt.minus((Set<? extends SetupStep>) CollectionsKt.toSet(SetupStep.getEntries()), SetupStep.Connect);
    private static final Set<SetupStep> CONFIRMABLE = SetsKt.setOf((Object[]) new SetupStep[]{SetupStep.DeveloperOptions, SetupStep.UsbDebugging, SetupStep.WirelessDebugging});
    private static final Set<BuiltinShellFailure> USB_FAILURES = SetsKt.setOf((Object[]) new BuiltinShellFailure[]{BuiltinShellFailure.PairingWindowClosed, BuiltinShellFailure.ConnectFailed, BuiltinShellFailure.UsbHelperStopped});
    private static final Set<SetupStep> WIRELESS_STEPS = SetsKt.setOf((Object[]) new SetupStep[]{SetupStep.WirelessDebugging, SetupStep.PairingCode});

    /* JADX INFO: compiled from: PhoneSetupFlow.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SetupStep.values().length];
            try {
                iArr[SetupStep.DeveloperOptions.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[SetupStep.UsbDebugging.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[SetupStep.Accessibility.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[SetupStep.WirelessDebugging.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[SetupStep.PairingCode.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[SetupStep.Connect.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private PhoneSetupFlow() {
    }

    public final Set<SetupStep> getREVISITABLE() {
        return REVISITABLE;
    }

    public final Set<SetupStep> getCONFIRMABLE() {
        return CONFIRMABLE;
    }

    public final SetupView view(SetupInputs i) {
        Intrinsics.checkNotNullParameter(i, "i");
        if (!unavailable(i)) {
            SetupView it = steps(i);
            return it.copy((3581 & 1) != 0 ? it.phase : null, (3581 & 2) != 0 ? it.marks : null, (3581 & 4) != 0 ? it.current : null, (3581 & 8) != 0 ? it.failure : null, (3581 & 16) != 0 ? it.portFound : false, (3581 & 32) != 0 ? it.notifyIssue : null, (3581 & 64) != 0 ? it.autoRead : false, (3581 & 128) != 0 ? it.showAppInfo : false, (3581 & 256) != 0 ? it.suspect : null, (3581 & 512) != 0 ? it.revisiting : false, (3581 & 1024) != 0 ? it.usbFallback : INSTANCE.usbFallback(it, i), (3581 & 2048) != 0 ? it.restart : i.getRestart());
        }
        SetupPhase setupPhase = SetupPhase.Unavailable;
        Iterable $this$associateWith$iv = SetupStep.getEntries();
        LinkedHashMap result$iv = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateWith$iv, 10)), 16));
        Iterator<SetupStep> it2 = $this$associateWith$iv.iterator();
        while (it2.hasNext()) {
            result$iv.put(it2.next(), StepMark.Todo);
        }
        return new SetupView(setupPhase, result$iv, null, null, false, null, false, false, null, false, false, i.getRestart(), 2040, null);
    }

    public final boolean unavailable(boolean developerSettingsMissing, boolean wirelessMissing, BuiltinShellStatus status, HelperRestart restart) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(restart, "restart");
        return developerSettingsMissing && wirelessMissing && restart == HelperRestart.None && !Intrinsics.areEqual(status, BuiltinShellStatus.Running.INSTANCE) && !Intrinsics.areEqual(status, BuiltinShellStatus.Connecting.INSTANCE);
    }

    public final boolean unavailable(SetupInputs i) {
        Intrinsics.checkNotNullParameter(i, "i");
        return unavailable(i.getDeveloperSettingsMissing(), i.getWirelessMissing(), i.getStatus(), i.getRestart());
    }

    public final SetupStep stallPoint(SetupView v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (v.getPhase() == SetupPhase.Working) {
            return SetupStep.Connect;
        }
        if (v.getPhase() != SetupPhase.Guide) {
            return null;
        }
        if (v.getCurrent() == SetupStep.WirelessDebugging) {
            return SetupStep.WirelessDebugging;
        }
        if (v.getCurrent() != SetupStep.PairingCode || v.getPortFound()) {
            return null;
        }
        return SetupStep.PairingCode;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0066  */
    private final boolean usbFallback(SetupView v, SetupInputs i) {
        if (v.getPhase() == SetupPhase.Success) {
            return false;
        }
        boolean reachedWireless = v.getPhase() == SetupPhase.Working || (v.getCurrent() != null && v.getCurrent().compareTo(SetupStep.WirelessDebugging) >= 0);
        if (!reachedWireless || (!i.getWirelessMissing() && !i.getUsbAsked())) {
            Set<BuiltinShellFailure> set = USB_FAILURES;
            BuiltinShellStatus.Failed failure = v.getFailure();
            if (!CollectionsKt.contains(set, failure != null ? failure.getReason() : null)) {
                if (v.getPhase() == SetupPhase.Failed) {
                    SetupSuspect suspect = v.getSuspect();
                    if ((suspect != null ? suspect.getStep() : null) != SetupStep.WirelessDebugging) {
                        return stallPoint(v) != null ? false : false;
                    }
                } else if (stallPoint(v) != null || i.getStalledMs() < 45000) {
                }
            }
        }
        return true;
    }

    private final SetupView steps(SetupInputs i) {
        BuiltinShellStatus status = effectiveStatus(i.getStatus(), i.getRepair());
        if (Intrinsics.areEqual(status, BuiltinShellStatus.Running.INSTANCE)) {
            return new SetupView(SetupPhase.Success, marks$default(this, SetupStep.getEntries().size(), i, null, null, 12, null), null, null, false, null, false, false, null, false, false, null, 4088, null);
        }
        SetupView natural = natural(i, status);
        SetupStep back = i.getRevisit();
        if (back != null) {
            if (!(REVISITABLE.contains(back) && !Intrinsics.areEqual(status, BuiltinShellStatus.Connecting.INSTANCE))) {
                back = null;
            }
            if (back != null) {
                boolean earlier = natural.getPhase() == SetupPhase.Guide && natural.getCurrent() != null && natural.getCurrent().compareTo(back) < 0;
                if (earlier) {
                    return natural;
                }
                Map<SetupStep, StepMark> marks = natural.getMarks();
                Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity(marks.size()));
                Iterable $this$associateByTo$iv$iv$iv = marks.entrySet();
                for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
                    Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
                    Object key = it$iv$iv.getKey();
                    boolean earlier2 = earlier;
                    StepMark m = (StepMark) ((Map.Entry) element$iv$iv$iv).getValue();
                    Map<SetupStep, StepMark> map = marks;
                    if (m == StepMark.Current) {
                        m = StepMark.Todo;
                    }
                    destination$iv$iv.put(key, m);
                    marks = map;
                    earlier = earlier2;
                }
                Map marks2 = MapsKt.plus(destination$iv$iv, TuplesKt.to(back, StepMark.Current));
                SetupView setupViewGuide = guide(back, i);
                return setupViewGuide.copy((3581 & 1) != 0 ? setupViewGuide.phase : null, (3581 & 2) != 0 ? setupViewGuide.marks : marks2, (3581 & 4) != 0 ? setupViewGuide.current : null, (3581 & 8) != 0 ? setupViewGuide.failure : null, (3581 & 16) != 0 ? setupViewGuide.portFound : false, (3581 & 32) != 0 ? setupViewGuide.notifyIssue : null, (3581 & 64) != 0 ? setupViewGuide.autoRead : false, (3581 & 128) != 0 ? setupViewGuide.showAppInfo : false, (3581 & 256) != 0 ? setupViewGuide.suspect : null, (3581 & 512) != 0 ? setupViewGuide.revisiting : true, (3581 & 1024) != 0 ? setupViewGuide.usbFallback : false, (3581 & 2048) != 0 ? setupViewGuide.restart : null);
            }
        }
        return natural;
    }

    private final SetupView natural(SetupInputs i, BuiltinShellStatus status) {
        if (blocks(SetupStep.DeveloperOptions, i)) {
            return guide(SetupStep.DeveloperOptions, i);
        }
        if (blocks(SetupStep.UsbDebugging, i)) {
            return guide(SetupStep.UsbDebugging, i);
        }
        if (blocks(SetupStep.Accessibility, i)) {
            return guide(SetupStep.Accessibility, i);
        }
        if (Intrinsics.areEqual(status, BuiltinShellStatus.Connecting.INSTANCE)) {
            return working(i);
        }
        if ((status instanceof BuiltinShellStatus.Failed) && ((BuiltinShellStatus.Failed) status).getReason() == BuiltinShellFailure.UsbHelperStopped) {
            return new SetupView(SetupPhase.Failed, marks(SetupStep.Connect.ordinal(), i, SetupStep.Connect, StepMark.Failed), SetupStep.Connect, (BuiltinShellStatus.Failed) status, false, null, false, false, null, false, false, null, 4080, null);
        }
        boolean wirelessConfirmed = i.getConfirmed().contains(SetupStep.WirelessDebugging);
        boolean wirelessOff = !wirelessConfirmed && (Intrinsics.areEqual((Object) i.getWirelessDebugging(), (Object) false) || (i.getWirelessDebugging() == null && Intrinsics.areEqual(status, BuiltinShellStatus.WirelessDebuggingOff.INSTANCE)));
        if (wirelessOff) {
            return guide(SetupStep.WirelessDebugging, i);
        }
        if (Intrinsics.areEqual(status, BuiltinShellStatus.WirelessDebuggingOff.INSTANCE) && wirelessConfirmed && !Intrinsics.areEqual((Object) i.getWirelessDebugging(), (Object) true)) {
            return new SetupView(SetupPhase.Failed, marks(SetupStep.Connect.ordinal(), i, SetupStep.Connect, StepMark.Failed), SetupStep.Connect, null, false, null, false, false, new SetupSuspect(SetupStep.WirelessDebugging, i.getWirelessDebugging() == null), false, false, null, 3832, null);
        }
        if (Intrinsics.areEqual(status, BuiltinShellStatus.Running.INSTANCE)) {
            throw new IllegalStateException("handled above".toString());
        }
        if (Intrinsics.areEqual(status, BuiltinShellStatus.Connecting.INSTANCE)) {
            throw new IllegalStateException("handled above".toString());
        }
        if (Intrinsics.areEqual(status, BuiltinShellStatus.WirelessDebuggingOff.INSTANCE)) {
            return working(i);
        }
        if (Intrinsics.areEqual(status, BuiltinShellStatus.NotPaired.INSTANCE)) {
            return guide(SetupStep.PairingCode, i);
        }
        if (!(status instanceof BuiltinShellStatus.Failed)) {
            throw new NoWhenBranchMatchedException();
        }
        SetupStep step = (((BuiltinShellStatus.Failed) status).getReason().getDuringPairing() || ((BuiltinShellStatus.Failed) status).getFix() == BuiltinShellFix.RePair) ? SetupStep.PairingCode : SetupStep.Connect;
        return new SetupView(SetupPhase.Failed, marks(step.ordinal(), i, step, StepMark.Failed), step, (BuiltinShellStatus.Failed) status, step == SetupStep.PairingCode && (i.getDiscovery() instanceof PairingDiscovery.Found), notifyIssue(step, i), step == SetupStep.PairingCode && i.getAccessibility(), false, SWITCH_RELATED.contains(((BuiltinShellStatus.Failed) status).getReason()) ? suspect(i) : null, false, false, null, 3712, null);
    }

    private final SetupView working(SetupInputs i) {
        return new SetupView(SetupPhase.Working, marks$default(this, SetupStep.Connect.ordinal(), i, SetupStep.Connect, null, 8, null), null, null, false, null, false, false, null, false, false, null, 4088, null);
    }

    private final boolean blocks(SetupStep step, SetupInputs i) {
        if (!Intrinsics.areEqual((Object) detected(step, i), (Object) false) || i.getConfirmed().contains(step)) {
            return false;
        }
        return (step == SetupStep.Accessibility && i.getAccessibilitySkipped()) ? false : true;
    }

    public final Boolean detected(SetupStep step, SetupInputs i) {
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(i, "i");
        switch (WhenMappings.$EnumSwitchMapping$0[step.ordinal()]) {
            case 1:
                return Boolean.valueOf(i.getDeveloperOptions());
            case 2:
                return Boolean.valueOf(i.getUsbDebugging());
            case 3:
                return Boolean.valueOf(i.getAccessibility());
            case 4:
                return i.getWirelessDebugging();
            case 5:
            case 6:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final SetupSuspect suspect(SetupInputs i) {
        if (!i.getDeveloperOptions()) {
            return new SetupSuspect(SetupStep.DeveloperOptions, false);
        }
        if (Intrinsics.areEqual((Object) i.getWirelessDebugging(), (Object) true)) {
            return null;
        }
        return new SetupSuspect(SetupStep.WirelessDebugging, i.getWirelessDebugging() == null);
    }

    private final SetupView guide(SetupStep step, SetupInputs i) {
        return new SetupView(SetupPhase.Guide, marks$default(this, step.ordinal(), i, step, null, 8, null), step, null, step == SetupStep.PairingCode && (i.getDiscovery() instanceof PairingDiscovery.Found), notifyIssue(step, i), step == SetupStep.PairingCode && i.getAccessibility(), step == SetupStep.Accessibility && i.getRestrictedSettings(), null, false, false, null, 3848, null);
    }

    private final PairingNotifyIssue notifyIssue(SetupStep step, SetupInputs i) {
        if (step != SetupStep.PairingCode) {
            return null;
        }
        if (!i.getNotificationsAllowed()) {
            return PairingNotifyIssue.NotificationsOff;
        }
        if (i.getPairingChannel() == PairingChannelHealth.Off) {
            return PairingNotifyIssue.ChannelOff;
        }
        if (i.getPairingChannel() == PairingChannelHealth.Lowered) {
            return PairingNotifyIssue.NotHeadsUp;
        }
        return null;
    }

    static /* synthetic */ Map marks$default(PhoneSetupFlow phoneSetupFlow, int i, SetupInputs setupInputs, SetupStep setupStep, StepMark stepMark, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            setupStep = null;
        }
        if ((i2 & 8) != 0) {
            stepMark = StepMark.Current;
        }
        return phoneSetupFlow.marks(i, setupInputs, setupStep, stepMark);
    }

    private final Map<SetupStep, StepMark> marks(int done, SetupInputs i, SetupStep current, StepMark mark) {
        StepMark stepMark;
        Iterable $this$associateWith$iv = SetupStep.getEntries();
        LinkedHashMap result$iv = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateWith$iv, 10)), 16));
        for (SetupStep setupStep : $this$associateWith$iv) {
            LinkedHashMap linkedHashMap = result$iv;
            SetupStep s = setupStep;
            if (s.ordinal() < done && s == SetupStep.Accessibility && !i.getAccessibility() && !i.getConfirmed().contains(s)) {
                stepMark = StepMark.Skipped;
            } else if (s.ordinal() < done && WIRELESS_STEPS.contains(s) && i.getRestart() == HelperRestart.UsbCommand) {
                stepMark = StepMark.Skipped;
            } else if (s.ordinal() < done) {
                stepMark = StepMark.Done;
            } else {
                stepMark = s == current ? mark : StepMark.Todo;
            }
            linkedHashMap.put(setupStep, stepMark);
        }
        return result$iv;
    }

    public final BuiltinShellStatus effectiveStatus(BuiltinShellStatus status, boolean repair) {
        Intrinsics.checkNotNullParameter(status, "status");
        return (!repair || (status instanceof BuiltinShellStatus.Connecting)) ? status : BuiltinShellStatus.NotPaired.INSTANCE;
    }
}
