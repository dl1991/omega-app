package com.openminis.app.auth;

import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: OAuthLogRedaction.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000b\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u000e\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0010\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/auth/OAuthLogRedaction;", "", "<init>", "()V", "SECRET_PARAMS", "", "", "PARAM_REGEX", "Lkotlin/text/Regex;", "MIN_LEN_FOR_PREFIX", "", "secret", "value", "SECRET_JSON", "jsonBody", ChatSearchUnits.BODY, ImagesContract.URL, "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OAuthLogRedaction {
    private static final int MIN_LEN_FOR_PREFIX = 8;
    public static final OAuthLogRedaction INSTANCE = new OAuthLogRedaction();
    private static final List<String> SECRET_PARAMS = CollectionsKt.listOf((Object[]) new String[]{"code", "state", "code_verifier", "code_challenge", "access_token", "refresh_token", "id_token", HelperHandoff.KEY_TOKEN, "key", "api_key", "client_secret", "user_code", "device_code"});
    private static final Regex PARAM_REGEX = new Regex("(?<=[?&#])(" + CollectionsKt.joinToString$default(SECRET_PARAMS, "|", null, null, 0, null, new Function1() { // from class: com.openminis.app.auth.OAuthLogRedaction$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return OAuthLogRedaction.PARAM_REGEX$lambda$0((String) obj);
        }
    }, 30, null) + ")=([^&#\\s]*)");
    private static final Regex SECRET_JSON = new Regex("(\"(?:access_token|refresh_token|id_token|token|code|code_verifier|state|client_secret|api_key|key)\"\\s*:\\s*)\"((?:[^\"\\\\]|\\\\.)*)\"");
    public static final int $stable = 8;

    private OAuthLogRedaction() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence PARAM_REGEX$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Regex.INSTANCE.escape(it);
    }

    public final String secret(String value) {
        if (value == null) {
            return "<null>";
        }
        if (value.length() < 8) {
            return "<len=" + value.length() + ">";
        }
        return "<len=" + value.length() + " prefix=" + StringsKt.take(value, 4) + "…>";
    }

    public final String jsonBody(String body) {
        return body == null ? "<null>" : SECRET_JSON.replace(body, new Function1() { // from class: com.openminis.app.auth.OAuthLogRedaction$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OAuthLogRedaction.jsonBody$lambda$1((MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence jsonBody$lambda$1(MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        return ((Object) m.getGroupValues().get(1)) + "\"<len=" + m.getGroupValues().get(2).length() + ">\"";
    }

    public final String url(String url) {
        return url == null ? "<null>" : PARAM_REGEX.replace(url, new Function1() { // from class: com.openminis.app.auth.OAuthLogRedaction$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OAuthLogRedaction.url$lambda$2((MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence url$lambda$2(MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        return ((Object) m.getGroupValues().get(1)) + "=" + INSTANCE.secret(m.getGroupValues().get(2));
    }
}
