package com.mibot.cap.web;

import com.google.android.gms.common.internal.ImagesContract;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoginProbe.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J9\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\tHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001d"}, d2 = {"Lcom/mibot/cap/web/LoginSignals;", "", ImagesContract.URL, "", "passwordVisible", "", "account", "", "avatars", "", "<init>", "(Ljava/lang/String;ZLjava/util/List;I)V", "getUrl", "()Ljava/lang/String;", "getPasswordVisible", "()Z", "getAccount", "()Ljava/util/List;", "getAvatars", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LoginSignals {
    public static final int $stable = 8;
    private final List<String> account;
    private final int avatars;
    private final boolean passwordVisible;
    private final String url;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LoginSignals copy$default(LoginSignals loginSignals, String str, boolean z, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = loginSignals.url;
        }
        if ((i2 & 2) != 0) {
            z = loginSignals.passwordVisible;
        }
        if ((i2 & 4) != 0) {
            list = loginSignals.account;
        }
        if ((i2 & 8) != 0) {
            i = loginSignals.avatars;
        }
        return loginSignals.copy(str, z, list, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getPasswordVisible() {
        return this.passwordVisible;
    }

    public final List<String> component3() {
        return this.account;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getAvatars() {
        return this.avatars;
    }

    public final LoginSignals copy(String url, boolean passwordVisible, List<String> account, int avatars) {
        Intrinsics.checkNotNullParameter(account, "account");
        return new LoginSignals(url, passwordVisible, account, avatars);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoginSignals)) {
            return false;
        }
        LoginSignals loginSignals = (LoginSignals) other;
        return Intrinsics.areEqual(this.url, loginSignals.url) && this.passwordVisible == loginSignals.passwordVisible && Intrinsics.areEqual(this.account, loginSignals.account) && this.avatars == loginSignals.avatars;
    }

    public int hashCode() {
        return ((((((this.url == null ? 0 : this.url.hashCode()) * 31) + Boolean.hashCode(this.passwordVisible)) * 31) + this.account.hashCode()) * 31) + Integer.hashCode(this.avatars);
    }

    public String toString() {
        return "LoginSignals(url=" + this.url + ", passwordVisible=" + this.passwordVisible + ", account=" + this.account + ", avatars=" + this.avatars + ")";
    }

    public LoginSignals(String url, boolean passwordVisible, List<String> account, int avatars) {
        Intrinsics.checkNotNullParameter(account, "account");
        this.url = url;
        this.passwordVisible = passwordVisible;
        this.account = account;
        this.avatars = avatars;
    }

    public final String getUrl() {
        return this.url;
    }

    public final boolean getPasswordVisible() {
        return this.passwordVisible;
    }

    public final List<String> getAccount() {
        return this.account;
    }

    public final int getAvatars() {
        return this.avatars;
    }
}
