package com.mibot.cap.web.cdp;

import android.net.LocalSocket;
import android.net.LocalSocketAddress;
import com.mibot.core.cap.web.cdp.CdpStream;
import com.mibot.core.cap.web.cdp.CdpTransport;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: DevtoolsTransport.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/mibot/cap/web/cdp/DirectTransport;", "Lcom/mibot/core/cap/web/cdp/CdpTransport;", "<init>", "()V", AbstractCircuitBreaker.PROPERTY_NAME, "Lcom/mibot/core/cap/web/cdp/CdpStream;", "endpoint", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DirectTransport implements CdpTransport {
    public static final int $stable = 0;

    @Override // com.mibot.core.cap.web.cdp.CdpTransport
    public CdpStream open(String endpoint) throws IOException {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        LocalSocket s = new LocalSocket();
        try {
            s.connect(new LocalSocketAddress(endpoint, LocalSocketAddress.Namespace.ABSTRACT));
            return new CdpStream(s) { // from class: com.mibot.cap.web.cdp.DirectTransport.open.2
                final /* synthetic */ LocalSocket $s;
                private final InputStream input;
                private final OutputStream output;

                {
                    this.$s = s;
                    InputStream inputStream = s.getInputStream();
                    Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                    this.input = inputStream;
                    OutputStream outputStream = s.getOutputStream();
                    Intrinsics.checkNotNullExpressionValue(outputStream, "getOutputStream(...)");
                    this.output = outputStream;
                }

                @Override // com.mibot.core.cap.web.cdp.CdpStream
                public InputStream getInput() {
                    return this.input;
                }

                @Override // com.mibot.core.cap.web.cdp.CdpStream
                public OutputStream getOutput() {
                    return this.output;
                }

                @Override // java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    LocalSocket localSocket = this.$s;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        AnonymousClass2 anonymousClass2 = this;
                        localSocket.shutdownInput();
                        Result.m13175constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    LocalSocket localSocket2 = this.$s;
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        AnonymousClass2 anonymousClass3 = this;
                        localSocket2.shutdownOutput();
                        Result.m13175constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th2));
                    }
                    this.$s.close();
                }
            };
        } catch (IOException e) {
            try {
                Result.Companion companion = Result.INSTANCE;
                s.close();
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            throw e;
        }
    }
}
