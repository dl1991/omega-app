package com.mibot.core.cap.phone;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.uistate.PlacePace;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: OperatingPace.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nJ\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\t\u001a\u00020\nj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0010"}, d2 = {"Lcom/mibot/core/cap/phone/OperatingPace;", "", "<init>", "(Ljava/lang/String;I)V", "FAST", "STANDARD", "HUMAN", "appPacing", "Lcom/mibot/core/cap/phone/AppPacing;", "random", "Lkotlin/random/Random;", "typing", "Lcom/mibot/core/cap/phone/TypingPacing;", "pace", "Lcom/mibot/core/uistate/PlacePace;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum OperatingPace {
    FAST,
    STANDARD,
    HUMAN;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final OperatingPace DEFAULT = STANDARD;

    /* JADX INFO: compiled from: OperatingPace.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OperatingPace.values().length];
            try {
                iArr[OperatingPace.FAST.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[OperatingPace.STANDARD.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[OperatingPace.HUMAN.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ AppPacing appPacing$default(OperatingPace operatingPace, Random random, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: appPacing");
        }
        if ((i & 1) != 0) {
            random = Random.INSTANCE;
        }
        return operatingPace.appPacing(random);
    }

    public final AppPacing appPacing(Random random) {
        Intrinsics.checkNotNullParameter(random, "random");
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return AppPacing.INSTANCE.getOff();
            case 2:
                return AppPacing.Companion.human$default(AppPacing.INSTANCE, random, null, null, 6, null);
            case 3:
                return AppPacing.Companion.human$default(AppPacing.INSTANCE, random, AppPacing.Limits.INSTANCE.getCAREFUL(), null, 4, null);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static /* synthetic */ TypingPacing typing$default(OperatingPace operatingPace, PlacePace placePace, Random random, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: typing");
        }
        if ((i & 2) != 0) {
            random = Random.INSTANCE;
        }
        return operatingPace.typing(placePace, random);
    }

    public final TypingPacing typing(PlacePace pace, Random random) {
        Intrinsics.checkNotNullParameter(pace, "pace");
        Intrinsics.checkNotNullParameter(random, "random");
        if (this == FAST) {
            return TypingPacing.INSTANCE.getInstant();
        }
        if (this == HUMAN || pace == PlacePace.CAREFUL) {
            return TypingPacing.INSTANCE.human(random, TypingPacing.Limits.INSTANCE.getCAREFUL());
        }
        return TypingPacing.Companion.human$default(TypingPacing.INSTANCE, random, null, 2, null);
    }

    /* JADX INFO: compiled from: OperatingPace.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/mibot/core/cap/phone/OperatingPace$Companion;", "", "<init>", "()V", "DEFAULT", "Lcom/mibot/core/cap/phone/OperatingPace;", "getDEFAULT", "()Lcom/mibot/core/cap/phone/OperatingPace;", "parse", "value", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final OperatingPace getDEFAULT() {
            return OperatingPace.DEFAULT;
        }

        public final OperatingPace parse(String value) {
            OperatingPace operatingPace;
            OperatingPace next;
            Iterator<OperatingPace> it = OperatingPace.getEntries().iterator();
            do {
                operatingPace = null;
                if (it.hasNext()) {
                    next = it.next();
                }
                return operatingPace;
            } while (!StringsKt.equals(next.name(), value != null ? StringsKt.trim((CharSequence) value).toString() : null, true));
            operatingPace = next;
            return operatingPace;
        }
    }

    public static EnumEntries<OperatingPace> getEntries() {
        return $ENTRIES;
    }
}
