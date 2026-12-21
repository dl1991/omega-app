package com.openminis.app.quota;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuotaAdapters.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/quota/QuotaVendorDetector;", "", "<init>", "()V", "vendor", "Lcom/openminis/app/quota/QuotaVendor;", "d", "Lcom/openminis/app/quota/QuotaInstanceDescriptor;", "vendorForHost", "host", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QuotaVendorDetector {
    public static final int $stable = 0;
    public static final QuotaVendorDetector INSTANCE = new QuotaVendorDetector();

    /* JADX INFO: compiled from: QuotaAdapters.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[QuotaInstanceDescriptor.ProviderKind.values().length];
            try {
                iArr[QuotaInstanceDescriptor.ProviderKind.openAI.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[QuotaInstanceDescriptor.ProviderKind.openAIResponses.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[QuotaInstanceDescriptor.ProviderKind.anthropic.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[QuotaInstanceDescriptor.ProviderKind.gemini.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[QuotaInstanceDescriptor.ProviderKind.antigravity.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[QuotaInstanceDescriptor.ProviderKind.openRouter.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[QuotaInstanceDescriptor.ProviderKind.xAI.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr[QuotaInstanceDescriptor.ProviderKind.kimiCode.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr[QuotaInstanceDescriptor.ProviderKind.githubCopilot.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr[QuotaInstanceDescriptor.ProviderKind.unsupported.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private QuotaVendorDetector() {
    }

    public final QuotaVendor vendor(QuotaInstanceDescriptor d) {
        Intrinsics.checkNotNullParameter(d, "d");
        if (d.getProviderKind() == QuotaInstanceDescriptor.ProviderKind.unsupported) {
            return QuotaVendor.unknown;
        }
        if (d.isOpenCodeChannel()) {
            return QuotaVendor.openCode;
        }
        String host = d.getCustomHost();
        if (host != null) {
            QuotaVendor it = vendorForHost(host);
            if (it != null) {
                return it;
            }
            if (Intrinsics.areEqual(host, "api.openai.com")) {
                return d.isOAuth() ? QuotaVendor.codexSubscription : QuotaVendor.openAIPlatform;
            }
            if (Intrinsics.areEqual(host, "api.anthropic.com")) {
                return d.isOAuth() ? QuotaVendor.claudeSubscription : QuotaVendor.anthropicPlatform;
            }
            return Intrinsics.areEqual(host, "generativelanguage.googleapis.com") ? QuotaVendor.geminiAPIKey : QuotaVendor.customRelay;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[d.getProviderKind().ordinal()]) {
            case 1:
            case 2:
                return d.isOAuth() ? QuotaVendor.codexSubscription : QuotaVendor.openAIPlatform;
            case 3:
                return d.isOAuth() ? QuotaVendor.claudeSubscription : QuotaVendor.anthropicPlatform;
            case 4:
                return d.isOAuth() ? QuotaVendor.geminiCodeAssist : QuotaVendor.geminiAPIKey;
            case 5:
                return QuotaVendor.antigravity;
            case 6:
                return QuotaVendor.openRouter;
            case 7:
                return QuotaVendor.xAI;
            case 8:
                return QuotaVendor.kimiCode;
            case 9:
                return QuotaVendor.githubCopilot;
            case 10:
                return QuotaVendor.unknown;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0037, code lost:
    
        if (r2.equals("api.siliconflow.com") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0043, code lost:
    
        if (r2.equals("api.moonshot.cn") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004c, code lost:
    
        if (r2.equals("api.moonshot.ai") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0058, code lost:
    
        if (r2.equals("api.kimi.com") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0061, code lost:
    
        if (r2.equals("api.minimax.io") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006a, code lost:
    
        if (r2.equals("api.kimi.ai") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008e, code lost:
    
        if (r2.equals("api.minimaxi.com") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:?, code lost:
    
        return com.openminis.app.quota.QuotaVendor.siliconFlow;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:?, code lost:
    
        return com.openminis.app.quota.QuotaVendor.moonshot;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:?, code lost:
    
        return com.openminis.app.quota.QuotaVendor.kimiCode;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:?, code lost:
    
        return com.openminis.app.quota.QuotaVendor.miniMax;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0014, code lost:
    
        if (r2.equals("api.siliconflow.cn") == false) goto L49;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final QuotaVendor vendorForHost(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        switch (host.hashCode()) {
            case -2137558973:
                break;
            case -2120222389:
                if (host.equals("api.deepseek.com")) {
                    return QuotaVendor.deepSeek;
                }
                return null;
            case -2007220765:
                if (host.equals("openrouter.ai")) {
                    return QuotaVendor.openRouter;
                }
                return null;
            case -1696013496:
                break;
            case -1083842213:
                break;
            case -1036808607:
                break;
            case -877613145:
                break;
            case -877613078:
                break;
            case 42395708:
                break;
            case 501100512:
                if (host.equals("api.xiaomimimo.com")) {
                    return QuotaVendor.xiaomiMiMo;
                }
                return null;
            case 922240178:
                if (host.equals("api.x.ai")) {
                    return QuotaVendor.xAI;
                }
                return null;
            case 1109746256:
                break;
            default:
                return null;
        }
    }
}
