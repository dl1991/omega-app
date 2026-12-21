package com.openminis.app.quota;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: QuotaAdapters.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0011\u0010\r\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\nj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/quota/RelayKind;", "", "<init>", "(Ljava/lang/String;I)V", "sub2api", "newAPI", "openAIBilling", "displayName", "", "getDisplayName", "()Ljava/lang/String;", "path", "getPath", "adapterId", "getAdapterId", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum RelayKind {
    sub2api,
    newAPI,
    openAIBilling;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: QuotaAdapters.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RelayKind.values().length];
            try {
                iArr[RelayKind.sub2api.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[RelayKind.newAPI.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[RelayKind.openAIBilling.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final String getDisplayName() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return "Sub2API";
            case 2:
                return "New API";
            case 3:
                return "OpenAI-compatible billing";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final String getPath() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return "/v1/usage";
            case 2:
                return "/api/usage/token";
            case 3:
                return "/v1/dashboard/billing/subscription";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final String getAdapterId() {
        return "relay." + name();
    }

    /* JADX INFO: compiled from: QuotaAdapters.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/quota/RelayKind$Companion;", "", "<init>", "()V", "fromAdapterId", "Lcom/openminis/app/quota/RelayKind;", "adapterId", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RelayKind fromAdapterId(String adapterId) {
            Intrinsics.checkNotNullParameter(adapterId, "adapterId");
            Object obj = null;
            if (!StringsKt.startsWith$default(adapterId, "relay.", false, 2, (Object) null)) {
                return null;
            }
            String raw = StringsKt.removePrefix(adapterId, (CharSequence) "relay.");
            Iterable $this$firstOrNull$iv = RelayKind.getEntries();
            for (Object element$iv : $this$firstOrNull$iv) {
                RelayKind it = (RelayKind) element$iv;
                if (Intrinsics.areEqual(it.name(), raw)) {
                    obj = element$iv;
                    break;
                }
            }
            return (RelayKind) obj;
        }
    }

    public static EnumEntries<RelayKind> getEntries() {
        return $ENTRIES;
    }
}
