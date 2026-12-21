package com.openminis.app.auth;

import android.content.Context;
import com.openminis.app.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OAuthCallbackServer.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/auth/OAuthCallbackError;", "", "error", "", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "getDescription", "userMessage", "context", "Landroid/content/Context;", "toException", "Lcom/openminis/app/auth/OAuthCallbackException;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OAuthCallbackError {
    public static final int $stable = 0;
    private final String description;
    private final String error;

    public static /* synthetic */ OAuthCallbackError copy$default(OAuthCallbackError oAuthCallbackError, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = oAuthCallbackError.error;
        }
        if ((i & 2) != 0) {
            str2 = oAuthCallbackError.description;
        }
        return oAuthCallbackError.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final OAuthCallbackError copy(String error, String description) {
        Intrinsics.checkNotNullParameter(error, "error");
        return new OAuthCallbackError(error, description);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OAuthCallbackError)) {
            return false;
        }
        OAuthCallbackError oAuthCallbackError = (OAuthCallbackError) other;
        return Intrinsics.areEqual(this.error, oAuthCallbackError.error) && Intrinsics.areEqual(this.description, oAuthCallbackError.description);
    }

    public int hashCode() {
        return (this.error.hashCode() * 31) + (this.description == null ? 0 : this.description.hashCode());
    }

    public String toString() {
        return "OAuthCallbackError(error=" + this.error + ", description=" + this.description + ")";
    }

    public OAuthCallbackError(String error, String description) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.error = error;
        this.description = description;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getError() {
        return this.error;
    }

    public final String userMessage(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.description == null) {
            if (!Intrinsics.areEqual(this.error, "access_denied")) {
                String string = context.getString(R.string.oauth_callback_error, this.error);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
            String string2 = context.getString(R.string.oauth_callback_access_denied);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        String string3 = context.getString(R.string.oauth_callback_error, this.description);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return string3;
    }

    public final OAuthCallbackException toException(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new OAuthCallbackException(this, userMessage(context));
    }
}
