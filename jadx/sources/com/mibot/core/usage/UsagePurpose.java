package com.mibot.core.usage;

import com.mibot.core.agent.ModelCaller;
import com.mibot.core.model.ModelRole;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.uistate.InterfacesKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MeteredModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/mibot/core/usage/UsagePurpose;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Main", "Vision", "Light", "Other", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum UsagePurpose {
    Main("main"),
    Vision("vision"),
    Light(ModelCaller.ROLE_LIGHT),
    Other("other");

    private final String key;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    UsagePurpose(String key) {
        this.key = key;
    }

    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: compiled from: MeteredModel.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/mibot/core/usage/UsagePurpose$Companion;", "", "<init>", "()V", "of", "Lcom/mibot/core/usage/UsagePurpose;", InterfacesKt.DESCRIBED_ROLE, "Lcom/mibot/core/model/ModelRole;", "key", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: MeteredModel.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ModelRole.values().length];
                try {
                    iArr[ModelRole.Main.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[ModelRole.Vision.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                try {
                    iArr[ModelRole.Light.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final UsagePurpose of(ModelRole role) {
            Intrinsics.checkNotNullParameter(role, "role");
            switch (WhenMappings.$EnumSwitchMapping$0[role.ordinal()]) {
                case 1:
                    return UsagePurpose.Main;
                case 2:
                    return UsagePurpose.Vision;
                case 3:
                    return UsagePurpose.Light;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        public final UsagePurpose of(String key) {
            Object element$iv;
            UsagePurpose it;
            Intrinsics.checkNotNullParameter(key, "key");
            Iterable $this$firstOrNull$iv = UsagePurpose.getEntries();
            Iterator<UsagePurpose> it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it2.next();
                it = (UsagePurpose) element$iv;
            } while (!Intrinsics.areEqual(it.getKey(), key));
            UsagePurpose usagePurpose = (UsagePurpose) element$iv;
            return usagePurpose == null ? UsagePurpose.Other : usagePurpose;
        }
    }

    public static EnumEntries<UsagePurpose> getEntries() {
        return $ENTRIES;
    }
}
