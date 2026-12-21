package com.openminis.app.quota;

import com.mibot.cap.phone.shell.ShellService;
import com.mibot.settings.AesGcmKeyCipher;
import com.openminis.app.mibot.mail.MailOutbox;
import com.openminis.app.mibot.vault.KeyMatcher;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuotaAdapters.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/quota/QuotaAdapterRegistry;", "", "<init>", "()V", "adapter", "Lcom/openminis/app/quota/ProviderQuotaAdapter;", "vendor", "Lcom/openminis/app/quota/QuotaVendor;", "d", "Lcom/openminis/app/quota/QuotaInstanceDescriptor;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QuotaAdapterRegistry {
    public static final int $stable = 0;
    public static final QuotaAdapterRegistry INSTANCE = new QuotaAdapterRegistry();

    /* JADX INFO: compiled from: QuotaAdapters.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[QuotaVendor.values().length];
            try {
                iArr[QuotaVendor.deepSeek.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[QuotaVendor.moonshot.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[QuotaVendor.siliconFlow.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[QuotaVendor.openRouter.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[QuotaVendor.claudeSubscription.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[QuotaVendor.codexSubscription.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[QuotaVendor.openAIPlatform.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr[QuotaVendor.anthropicPlatform.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr[QuotaVendor.geminiAPIKey.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr[QuotaVendor.antigravity.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            try {
                iArr[QuotaVendor.xAI.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
            }
            try {
                iArr[QuotaVendor.xiaomiMiMo.ordinal()] = 12;
            } catch (NoSuchFieldError e12) {
            }
            try {
                iArr[QuotaVendor.openCode.ordinal()] = 13;
            } catch (NoSuchFieldError e13) {
            }
            try {
                iArr[QuotaVendor.kimiCode.ordinal()] = 14;
            } catch (NoSuchFieldError e14) {
            }
            try {
                iArr[QuotaVendor.miniMax.ordinal()] = 15;
            } catch (NoSuchFieldError e15) {
            }
            try {
                iArr[QuotaVendor.geminiCodeAssist.ordinal()] = 16;
            } catch (NoSuchFieldError e16) {
            }
            try {
                iArr[QuotaVendor.githubCopilot.ordinal()] = 17;
            } catch (NoSuchFieldError e17) {
            }
            try {
                iArr[QuotaVendor.customRelay.ordinal()] = 18;
            } catch (NoSuchFieldError e18) {
            }
            try {
                iArr[QuotaVendor.unknown.ordinal()] = 19;
            } catch (NoSuchFieldError e19) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private QuotaAdapterRegistry() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final ProviderQuotaAdapter adapter(QuotaVendor vendor) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        switch (WhenMappings.$EnumSwitchMapping$0[vendor.ordinal()]) {
            case 1:
                return DeepSeekQuotaAdapter.INSTANCE;
            case 2:
                return MoonshotQuotaAdapter.INSTANCE;
            case 3:
                return SiliconFlowQuotaAdapter.INSTANCE;
            case ShellService.START_OK_COLD_IGNORED /* 4 */:
                return OpenRouterQuotaAdapter.INSTANCE;
            case ShellService.START_UNRESOLVED /* 5 */:
                return ClaudeSubscriptionQuotaAdapter.INSTANCE;
            case ShellService.START_INVALID_LINK /* 6 */:
                return CodexSubscriptionQuotaAdapter.INSTANCE;
            case ShellService.START_IN_USE_BY_OTHER /* 7 */:
            case ShellService.START_USER_NOT_ALLOWED /* 8 */:
            case 9:
                return new UnsupportedQuotaAdapter(vendor, QuotaSubject.UnsupportedReason.passiveNotImplemented);
            case MailOutbox.UNDO_SECONDS /* 10 */:
                return new UnsupportedQuotaAdapter(vendor, QuotaSubject.UnsupportedReason.passiveNotImplemented);
            case 11:
            case AesGcmKeyCipher.IV_BYTES /* 12 */:
            case 13:
                return new UnsupportedQuotaAdapter(vendor, QuotaSubject.UnsupportedReason.vendorHasNoQuotaAPI);
            case 14:
                return KimiCodeQuotaAdapter.INSTANCE;
            case 15:
                return new UnsupportedQuotaAdapter(vendor, QuotaSubject.UnsupportedReason.providerTypeUnsupported);
            case KeyMatcher.MIN_LEN /* 16 */:
            case 17:
                return new UnsupportedQuotaAdapter(vendor, QuotaSubject.UnsupportedReason.providerTypeUnsupported);
            case 18:
                return RelayQuotaAdapter.INSTANCE;
            case 19:
                return new UnsupportedQuotaAdapter(vendor, QuotaSubject.UnsupportedReason.unknownVendor);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final ProviderQuotaAdapter adapter(QuotaInstanceDescriptor d) {
        Intrinsics.checkNotNullParameter(d, "d");
        return adapter(QuotaVendorDetector.INSTANCE.vendor(d));
    }
}
