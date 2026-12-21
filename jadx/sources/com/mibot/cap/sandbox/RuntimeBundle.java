package com.mibot.cap.sandbox;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: RootfsInstaller.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/mibot/cap/sandbox/RuntimeBundle;", "", "version", "", "sha256", "maxBytes", "", "maxEntries", "", AbstractCircuitBreaker.PROPERTY_NAME, "Lkotlin/Function0;", "Ljava/io/InputStream;", "<init>", "(Ljava/lang/String;Ljava/lang/String;JILkotlin/jvm/functions/Function0;)V", "getVersion", "()Ljava/lang/String;", "getSha256", "getMaxBytes", "()J", "getMaxEntries", "()I", "getOpen", "()Lkotlin/jvm/functions/Function0;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RuntimeBundle {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long maxBytes;
    private final int maxEntries;
    private final Function0<InputStream> open;
    private final String sha256;
    private final String version;

    /* JADX WARN: Multi-variable type inference failed */
    public RuntimeBundle(String version, String sha256, long maxBytes, int maxEntries, Function0<? extends InputStream> open) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(sha256, "sha256");
        Intrinsics.checkNotNullParameter(open, "open");
        this.version = version;
        this.sha256 = sha256;
        this.maxBytes = maxBytes;
        this.maxEntries = maxEntries;
        this.open = open;
    }

    public final String getVersion() {
        return this.version;
    }

    public final String getSha256() {
        return this.sha256;
    }

    public final long getMaxBytes() {
        return this.maxBytes;
    }

    public final int getMaxEntries() {
        return this.maxEntries;
    }

    public final Function0<InputStream> getOpen() {
        return this.open;
    }

    /* JADX INFO: compiled from: RootfsInstaller.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/cap/sandbox/RuntimeBundle$Companion;", "", "<init>", "()V", "bundled", "Lcom/mibot/cap/sandbox/RuntimeBundle;", "context", "Landroid/content/Context;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RuntimeBundle bundled(final Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new RuntimeBundle(BundledRuntime.VERSION, BundledRuntime.SHA256, 227409341L, 4238, new Function0() { // from class: com.mibot.cap.sandbox.RuntimeBundle$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RuntimeBundle.Companion.bundled$lambda$0(context);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final InputStream bundled$lambda$0(Context $context) throws IOException {
            InputStream inputStreamOpen = $context.getAssets().open(BundledRuntime.ASSET);
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            return inputStreamOpen;
        }
    }
}
