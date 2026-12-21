package com.openminis.app.quota;

import com.openminis.app.ui.chat.ToolTextTail;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: QuotaAdapters.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\b"}, d2 = {"Lcom/openminis/app/quota/QuotaAccountKey;", "", "<init>", "()V", "derive", "", "credential", "mask", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QuotaAccountKey {
    public static final int $stable = 0;
    public static final QuotaAccountKey INSTANCE = new QuotaAccountKey();

    private QuotaAccountKey() {
    }

    public final String derive(String credential) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(credential, "credential");
        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        byte[] bytes = credential.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] digest = messageDigest.digest(bytes);
        Intrinsics.checkNotNull(digest);
        return CollectionsKt.joinToString$default(ArraysKt.take(digest, 8), "", null, null, 0, null, new Function1() { // from class: com.openminis.app.quota.QuotaAccountKey$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QuotaAccountKey.derive$lambda$0(((Byte) obj).byteValue());
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence derive$lambda$0(byte it) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String mask(String credential) {
        Intrinsics.checkNotNullParameter(credential, "credential");
        String trimmed = StringsKt.trim((CharSequence) credential).toString();
        if (trimmed.length() <= 8) {
            return ToolTextTail.ELLIPSIS;
        }
        String prefix = StringsKt.startsWith$default(trimmed, "sk-", false, 2, (Object) null) ? "sk-" : "";
        return prefix + ToolTextTail.ELLIPSIS + StringsKt.takeLast(trimmed, 4);
    }
}
