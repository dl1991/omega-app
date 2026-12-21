package com.openminis.app.speech;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.openminis.app.data.model.VoiceRole;
import com.openminis.app.logging.AppLogger;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: VoicePipelineLog.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052.\u0010\t\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b0\n\"\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b¢\u0006\u0002\u0010\fJ\u0010\u0010\r\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/speech/VoicePipelineLog;", "", "<init>", "()V", "TAG", "", NotificationCompat.CATEGORY_EVENT, "", HintConstants.AUTOFILL_HINT_NAME, "meta", "", "Lkotlin/Pair;", "(Ljava/lang/String;[Lkotlin/Pair;)V", "errorKind", "e", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoicePipelineLog {
    public static final int $stable = 0;
    public static final VoicePipelineLog INSTANCE = new VoicePipelineLog();
    private static final String TAG = "VoicePipeline";

    private VoicePipelineLog() {
    }

    public final void event(String name, Pair<String, ? extends Object>... meta) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(meta, "meta");
        String suffix = meta.length == 0 ? "" : ArraysKt.joinToString$default(meta, StringUtils.SPACE, StringUtils.SPACE, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.speech.VoicePipelineLog$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoicePipelineLog.event$lambda$0((Pair) obj);
            }
        }, 28, (Object) null);
        AppLogger.INSTANCE.info(TAG, name + suffix);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence event$lambda$0(Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        String k = (String) pair.component1();
        Object v = pair.component2();
        return k + "=" + (v == null ? "-" : v);
    }

    public final String errorKind(Throwable e) {
        Class<?> cls;
        String simpleName;
        return (e == null || (cls = e.getClass()) == null || (simpleName = cls.getSimpleName()) == null) ? VoiceRole.NONE : simpleName;
    }
}
