package com.openminis.app.quota;

import com.google.android.gms.common.internal.ImagesContract;
import java.net.URI;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: QuotaAdapters.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\t"}, d2 = {"Lcom/openminis/app/quota/QuotaConsoleLink;", "", "<init>", "()V", ImagesContract.URL, "", "d", "Lcom/openminis/app/quota/QuotaInstanceDescriptor;", "host", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QuotaConsoleLink {
    public static final int $stable = 0;
    public static final QuotaConsoleLink INSTANCE = new QuotaConsoleLink();

    /* JADX INFO: compiled from: QuotaAdapters.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[QuotaVendor.values().length];
            try {
                iArr[QuotaVendor.codexSubscription.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[QuotaVendor.openAIPlatform.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[QuotaVendor.claudeSubscription.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[QuotaVendor.anthropicPlatform.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[QuotaVendor.deepSeek.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[QuotaVendor.moonshot.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[QuotaVendor.kimiCode.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr[QuotaVendor.openRouter.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr[QuotaVendor.xiaomiMiMo.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr[QuotaVendor.miniMax.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            try {
                iArr[QuotaVendor.openCode.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
            }
            try {
                iArr[QuotaVendor.siliconFlow.ordinal()] = 12;
            } catch (NoSuchFieldError e12) {
            }
            try {
                iArr[QuotaVendor.geminiAPIKey.ordinal()] = 13;
            } catch (NoSuchFieldError e13) {
            }
            try {
                iArr[QuotaVendor.geminiCodeAssist.ordinal()] = 14;
            } catch (NoSuchFieldError e14) {
            }
            try {
                iArr[QuotaVendor.antigravity.ordinal()] = 15;
            } catch (NoSuchFieldError e15) {
            }
            try {
                iArr[QuotaVendor.xAI.ordinal()] = 16;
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

    private QuotaConsoleLink() {
    }

    public final String url(QuotaInstanceDescriptor d) {
        Intrinsics.checkNotNullParameter(d, "d");
        String host = d.getCustomHost();
        if (host == null) {
            host = "";
        }
        switch (WhenMappings.$EnumSwitchMapping$0[QuotaVendorDetector.INSTANCE.vendor(d).ordinal()]) {
            case 1:
                return "https://chatgpt.com/codex/cloud/settings/analytics#usage";
            case 2:
                return "https://platform.openai.com/usage";
            case 3:
                return "https://claude.ai/settings/usage";
            case 4:
                return "https://console.anthropic.com/settings/billing";
            case 5:
                return "https://platform.deepseek.com/usage";
            case 6:
                return StringsKt.endsWith$default(host, ".ai", false, 2, (Object) null) ? "https://platform.moonshot.ai/console/account" : "https://platform.moonshot.cn/console/account";
            case 7:
                return "https://www.kimi.com/code";
            case 8:
                return "https://openrouter.ai/settings/credits";
            case 9:
                return "https://platform.xiaomimimo.com/console/plan-manage";
            case 10:
                return Intrinsics.areEqual(host, "api.minimaxi.com") ? "https://platform.minimaxi.com/console/usage" : "https://platform.minimax.io/user-center/payment/token-plan";
            case 11:
                return "https://opencode.ai/auth";
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final String host(String url) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Result.Companion companion = Result.INSTANCE;
            QuotaConsoleLink quotaConsoleLink = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new URI(url).getHost());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        String str = (String) objM13175constructorimpl;
        return str == null ? url : str;
    }
}
