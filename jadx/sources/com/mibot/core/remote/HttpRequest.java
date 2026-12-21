package com.mibot.core.remote;

import androidx.autofill.HintConstants;
import com.google.android.gms.actions.SearchIntents;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.net.InetAddress;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HttpServer.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001d\u001a\u00020\u0003J\u000e\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u0006 "}, d2 = {"Lcom/mibot/core/remote/HttpRequest;", "", "method", "", "path", "headers", "", ChatSearchUnits.BODY, "", "remote", "Ljava/net/InetAddress;", SearchIntents.EXTRA_QUERY, "source", "accessOwner", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;[BLjava/net/InetAddress;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMethod", "()Ljava/lang/String;", "getPath", "getHeaders", "()Ljava/util/Map;", "getBody", "()[B", "getRemote", "()Ljava/net/InetAddress;", "getQuery", "getSource", "getAccessOwner", "header", HintConstants.AUTOFILL_HINT_NAME, "ownedBy", "owner", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HttpRequest {
    private final String accessOwner;
    private final byte[] body;
    private final Map<String, String> headers;
    private final String method;
    private final String path;
    private final String query;
    private final InetAddress remote;
    private final String source;

    public HttpRequest(String method, String path, Map<String, String> headers, byte[] body, InetAddress remote, String query, String source, String accessOwner) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(source, "source");
        this.method = method;
        this.path = path;
        this.headers = headers;
        this.body = body;
        this.remote = remote;
        this.query = query;
        this.source = source;
        this.accessOwner = accessOwner;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HttpRequest(String str, String str2, Map map, byte[] bArr, InetAddress inetAddress, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str6;
        String str7 = (i & 32) != 0 ? "" : str3;
        if ((i & 64) != 0) {
            String hostAddress = inetAddress.getHostAddress();
            str6 = hostAddress == null ? "?" : hostAddress;
        } else {
            str6 = str4;
        }
        this(str, str2, map, bArr, inetAddress, str7, str6, (i & 128) != 0 ? null : str5);
    }

    public final String getMethod() {
        return this.method;
    }

    public final String getPath() {
        return this.path;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final byte[] getBody() {
        return this.body;
    }

    public final InetAddress getRemote() {
        return this.remote;
    }

    public final String getQuery() {
        return this.query;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getAccessOwner() {
        return this.accessOwner;
    }

    public final String header(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Map<String, String> map = this.headers;
        String lowerCase = name.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return map.get(lowerCase);
    }

    public final HttpRequest ownedBy(String owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        return new HttpRequest(this.method, this.path, this.headers, this.body, this.remote, this.query, this.source, owner);
    }
}
