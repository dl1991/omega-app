package com.openminis.app.network;

import androidx.autofill.HintConstants;
import com.google.android.gms.common.internal.ImagesContract;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.acra.ACRAConstants;

/* JADX INFO: compiled from: NetworkRuntime.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\b\u0010\u001a\u001a\u00020\u0005H\u0016J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J8\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0012\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\rR\u0011\u0010\u0014\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\rR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\r¨\u0006%"}, d2 = {"Lcom/openminis/app/network/SocksEndpoint;", "", "port", "", "tag", "", HintConstants.AUTOFILL_HINT_PASSWORD, "httpPort", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getPort", "()I", "getTag", "()Ljava/lang/String;", "getPassword", "getHttpPort", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "host", "getHost", ImagesContract.URL, "getUrl", "httpUrl", "getHttpUrl", "enc", "s", "toString", "component1", "component2", "component3", "component4", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/openminis/app/network/SocksEndpoint;", "equals", "", "other", "hashCode", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SocksEndpoint {
    public static final int $stable = 0;
    private final Integer httpPort;
    private final String password;
    private final int port;
    private final String tag;

    public static /* synthetic */ SocksEndpoint copy$default(SocksEndpoint socksEndpoint, int i, String str, String str2, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = socksEndpoint.port;
        }
        if ((i2 & 2) != 0) {
            str = socksEndpoint.tag;
        }
        if ((i2 & 4) != 0) {
            str2 = socksEndpoint.password;
        }
        if ((i2 & 8) != 0) {
            num = socksEndpoint.httpPort;
        }
        return socksEndpoint.copy(i, str, str2, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPort() {
        return this.port;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPassword() {
        return this.password;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getHttpPort() {
        return this.httpPort;
    }

    public final SocksEndpoint copy(int port, String tag, String password, Integer httpPort) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(password, "password");
        return new SocksEndpoint(port, tag, password, httpPort);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocksEndpoint)) {
            return false;
        }
        SocksEndpoint socksEndpoint = (SocksEndpoint) other;
        return this.port == socksEndpoint.port && Intrinsics.areEqual(this.tag, socksEndpoint.tag) && Intrinsics.areEqual(this.password, socksEndpoint.password) && Intrinsics.areEqual(this.httpPort, socksEndpoint.httpPort);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.port) * 31) + this.tag.hashCode()) * 31) + this.password.hashCode()) * 31) + (this.httpPort == null ? 0 : this.httpPort.hashCode());
    }

    public SocksEndpoint(int port, String tag, String password, Integer httpPort) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(password, "password");
        this.port = port;
        this.tag = tag;
        this.password = password;
        this.httpPort = httpPort;
    }

    public /* synthetic */ SocksEndpoint(int i, String str, String str2, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, str2, (i2 & 8) != 0 ? null : num);
    }

    public final int getPort() {
        return this.port;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getPassword() {
        return this.password;
    }

    public final Integer getHttpPort() {
        return this.httpPort;
    }

    public final String getHost() {
        return "127.0.0.1";
    }

    public final String getUrl() throws UnsupportedEncodingException {
        return "socks5h://" + enc(this.tag) + ":" + enc(this.password) + "@" + getHost() + ":" + this.port;
    }

    public final String getHttpUrl() throws UnsupportedEncodingException {
        Integer num = this.httpPort;
        if (num == null) {
            return null;
        }
        int it = num.intValue();
        return "http://" + enc(this.tag) + ":" + enc(this.password) + "@" + getHost() + ":" + it;
    }

    private final String enc(String s) throws UnsupportedEncodingException {
        String strEncode = URLEncoder.encode(s, ACRAConstants.UTF8);
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
        return StringsKt.replace$default(strEncode, "+", "%20", false, 4, (Object) null);
    }

    public String toString() {
        return "SocksEndpoint(127.0.0.1:" + this.port + ", tag=" + this.tag + ")";
    }
}
