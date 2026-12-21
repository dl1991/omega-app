package com.openminis.app.provider;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: StopReasons.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\n\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0005J\"\u0010\u000b\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/provider/StopReasons;", "", "<init>", "()V", "REFUSAL", "", "CONTENT_FILTER", "isRefusal", "", "stopReason", "isMaxTokens", "refusalErrorText", "categoryMessage", "genericMessage", "explanation", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StopReasons {
    public static final int $stable = 0;
    public static final String CONTENT_FILTER = "content_filter";
    public static final StopReasons INSTANCE = new StopReasons();
    public static final String REFUSAL = "refusal";

    private StopReasons() {
    }

    public final boolean isRefusal(String stopReason) {
        return Intrinsics.areEqual(stopReason, REFUSAL) || Intrinsics.areEqual(stopReason, CONTENT_FILTER);
    }

    public final boolean isMaxTokens(String stopReason) {
        return Intrinsics.areEqual(stopReason, "length") || Intrinsics.areEqual(stopReason, "max_tokens") || Intrinsics.areEqual(stopReason, "max_output_tokens");
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    public final String refusalErrorText(String categoryMessage, String genericMessage, String explanation) {
        String base;
        String it;
        Intrinsics.checkNotNullParameter(genericMessage, "genericMessage");
        if (categoryMessage == null) {
            base = genericMessage;
        } else {
            base = !StringsKt.isBlank(categoryMessage) ? categoryMessage : null;
            if (base == null) {
                base = genericMessage;
            }
        }
        if (explanation != null && (it = StringsKt.trim((CharSequence) explanation).toString()) != null) {
            String detail = it.length() > 0 ? it : null;
            if (detail != null) {
                return base + "\n\n" + detail;
            }
        }
        return base;
    }
}
