package com.openminis.app.data.model;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;

/* JADX INFO: compiled from: ProviderConfig.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\u0081\u0002\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/data/model/ThinkingLevel;", "", "<init>", "(Ljava/lang/String;I)V", "OFF", "LOW", "MEDIUM", "HIGH", "XHIGH", "MAX", "ULTRA", "isEnabled", "", "()Z", "displayName", "", "getDisplayName", "()Ljava/lang/String;", "rank", "", "getRank", "()I", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable(with = ThinkingLevelSerializer.class)
public enum ThinkingLevel {
    OFF,
    LOW,
    MEDIUM,
    HIGH,
    XHIGH,
    MAX,
    ULTRA;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: ProviderConfig.kt */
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

    public final boolean isEnabled() {
        return this != OFF;
    }

    public final String getDisplayName() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return "Off";
            case 2:
                return "Low";
            case 3:
                return "Medium";
            case 4:
                return "High";
            case 5:
                return "XHigh";
            case 6:
                return "Max";
            case 7:
                return "Ultra";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final int getRank() {
        return ordinal();
    }

    /* JADX INFO: compiled from: ProviderConfig.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/data/model/ThinkingLevel$Companion;", "", "<init>", "()V", "decoded", "Lcom/openminis/app/data/model/ThinkingLevel;", "raw", "", "parseOrNull", "serializer", "Lkotlinx/serialization/KSerializer;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ThinkingLevel> serializer() {
            return ThinkingLevelSerializer.INSTANCE;
        }

        public final ThinkingLevel decoded(String raw) {
            Intrinsics.checkNotNullParameter(raw, "raw");
            ThinkingLevel orNull = parseOrNull(raw);
            return orNull == null ? ThinkingLevel.XHIGH : orNull;
        }

        public final ThinkingLevel parseOrNull(String raw) {
            Object element$iv;
            Intrinsics.checkNotNullParameter(raw, "raw");
            Iterable $this$firstOrNull$iv = ThinkingLevel.getEntries();
            Iterator<ThinkingLevel> it = $this$firstOrNull$iv.iterator();
            while (it.hasNext()) {
                element$iv = it.next();
                ThinkingLevel it2 = (ThinkingLevel) element$iv;
                if (StringsKt.equals(it2.name(), StringsKt.trim((CharSequence) raw).toString(), true)) {
                    return (ThinkingLevel) element$iv;
                }
            }
            element$iv = null;
            return (ThinkingLevel) element$iv;
        }
    }

    public static EnumEntries<ThinkingLevel> getEntries() {
        return $ENTRIES;
    }
}
