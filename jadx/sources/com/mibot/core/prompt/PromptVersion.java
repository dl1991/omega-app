package com.mibot.core.prompt;

import com.mibot.core.model.ToolSpec;
import com.mibot.core.observation.ObservationKt;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: PromptVersion.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¨\u0006\n"}, d2 = {"Lcom/mibot/core/prompt/PromptVersion;", "", "<init>", "()V", "of", "", "system", "tools", "", "Lcom/mibot/core/model/ToolSpec;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PromptVersion {
    public static final PromptVersion INSTANCE = new PromptVersion();

    private PromptVersion() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence of$lambda$0(ToolSpec it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "\n\n" + it.getName() + StringUtils.LF + it.getDescription() + StringUtils.LF + it.getParametersJsonSchema();
    }

    public final String of(String system, List<ToolSpec> tools) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(system, "system");
        Intrinsics.checkNotNullParameter(tools, "tools");
        String text = system + CollectionsKt.joinToString$default(tools, "", null, null, 0, null, new Function1() { // from class: com.mibot.core.prompt.PromptVersion$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PromptVersion.of$lambda$0((ToolSpec) obj);
            }
        }, 30, null);
        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        byte[] bytes = text.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return CollectionsKt.joinToString$default(ArraysKt.take(bArrDigest, 6), "", null, null, 0, null, new Function1() { // from class: com.mibot.core.prompt.PromptVersion$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PromptVersion.of$lambda$1(((Byte) obj).byteValue());
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence of$lambda$1(byte it) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
