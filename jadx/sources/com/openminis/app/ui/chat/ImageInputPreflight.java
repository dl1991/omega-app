package com.openminis.app.ui.chat;

import com.openminis.app.data.model.LLMError;
import com.openminis.app.scheduled.ScriptedToolTurn;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ImageInputPreflight.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/openminis/app/ui/chat/ImageInputPreflight;", "", "<init>", "()V", "isLikelyImageRejection", "", "error", "", "sentImageCount", "", "NOT_IMAGE_RELATED", "", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ImageInputPreflight {
    public static final ImageInputPreflight INSTANCE = new ImageInputPreflight();
    private static final List<String> NOT_IMAGE_RELATED = CollectionsKt.listOf((Object[]) new String[]{"tool output", "tool call", "tool_call", "function_call", "tool_result", ScriptedToolTurn.STOP_REASON, "context length", "context_length", "maximum context", "prompt is too long", "too many tokens"});
    public static final int $stable = 8;

    private ImageInputPreflight() {
    }

    public final boolean isLikelyImageRejection(Throwable error, int sentImageCount) {
        Integer httpStatus;
        Intrinsics.checkNotNullParameter(error, "error");
        if (sentImageCount <= 0) {
            return false;
        }
        LLMError.ProviderError providerError = error instanceof LLMError.ProviderError ? (LLMError.ProviderError) error : null;
        if (providerError == null || (httpStatus = providerError.getHttpStatus()) == null || httpStatus.intValue() != 400) {
            return false;
        }
        String detail = providerError.getDetail().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(detail, "toLowerCase(...)");
        Iterable $this$none$iv = NOT_IMAGE_RELATED;
        if (($this$none$iv instanceof Collection) && ((Collection) $this$none$iv).isEmpty()) {
            return true;
        }
        for (Object element$iv : $this$none$iv) {
            String it = (String) element$iv;
            if (StringsKt.contains$default((CharSequence) detail, (CharSequence) it, false, 2, (Object) null)) {
                return false;
            }
        }
        return true;
    }
}
