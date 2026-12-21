package com.openminis.app.auth;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import androidx.browser.trusted.sharing.ShareTarget;
import com.openminis.app.MainActivity;
import com.openminis.app.diagnostics.ThreadNames;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OAuthRedirectActivity.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0002J\b\u0010\u000b\u001a\u00020\u0005H\u0002¨\u0006\r"}, d2 = {"Lcom/openminis/app/auth/OAuthRedirectActivity;", "Landroid/app/Activity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "forwardIfNeeded", "uri", "Landroid/net/Uri;", "bringAppForward", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OAuthRedirectActivity extends Activity {
    public static final int $stable = 0;
    private static final String TAG = "OAuthRedirect";

    /* JADX INFO: compiled from: OAuthRedirectActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OAuthCallbackServer.Forward.values().length];
            try {
                iArr[OAuthCallbackServer.Forward.ALREADY_SERVED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[OAuthCallbackServer.Forward.NOT_LISTENING.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[OAuthCallbackServer.Forward.FORWARD.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        Uri uri = intent != null ? intent.getData() : null;
        Log.i(TAG, "OAuth redirect received: " + OAuthLogRedaction.INSTANCE.url(uri != null ? uri.toString() : null));
        if (uri != null) {
            forwardIfNeeded(uri);
        }
        bringAppForward();
        finish();
    }

    private final void forwardIfNeeded(final Uri uri) {
        boolean hasCode = uri.getQueryParameter("code") != null;
        boolean hasError = uri.getQueryParameter("error") != null;
        if (!hasCode && !hasError) {
            Log.w(TAG, "No 'code' or 'error' parameter in redirect URI");
            return;
        }
        Integer numValueOf = Integer.valueOf(uri.getPort());
        int it = numValueOf.intValue();
        if (!(it > 0)) {
            numValueOf = null;
        }
        final int port = numValueOf != null ? numValueOf.intValue() : 54545;
        switch (WhenMappings.$EnumSwitchMapping$0[OAuthCallbackServer.INSTANCE.forwardDecision(port, uri.getQueryParameter("state")).ordinal()]) {
            case 1:
                Log.i(TAG, "Server on :" + port + " already answered this callback - not forwarding");
                return;
            case 2:
                Log.i(TAG, "No server waiting on :" + port + " - nothing to forward");
                return;
            case 3:
                Thread $this$forwardIfNeeded_u24lambda_u242 = new Thread(new Runnable() { // from class: com.openminis.app.auth.OAuthRedirectActivity$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        OAuthRedirectActivity.forwardIfNeeded$lambda$1(port, uri);
                    }
                });
                $this$forwardIfNeeded_u24lambda_u242.setName(ThreadNames.INSTANCE.of("oauth-fwd"));
                $this$forwardIfNeeded_u24lambda_u242.start();
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void forwardIfNeeded$lambda$1(int $port, Uri $uri) {
        try {
            String localUrl = "http://127.0.0.1:" + $port + $uri.getPath() + "?" + $uri.getQuery();
            Log.d(TAG, "Forwarding to local server: " + OAuthLogRedaction.INSTANCE.url(localUrl));
            URLConnection uRLConnectionOpenConnection = new URL(localUrl).openConnection();
            Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection conn = (HttpURLConnection) uRLConnectionOpenConnection;
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(5000);
            conn.setRequestMethod(ShareTarget.METHOD_GET);
            int responseCode = conn.getResponseCode();
            Log.i(TAG, "Local server response: " + responseCode);
            conn.disconnect();
        } catch (ConnectException e) {
            Log.i(TAG, "Local server no longer listening on :" + $port);
        } catch (Exception e2) {
            Log.e(TAG, "Failed to forward to local server: " + e2.getClass().getSimpleName() + ": " + e2.getMessage());
        }
    }

    private final void bringAppForward() {
        try {
            startActivity(new Intent(this, (Class<?>) MainActivity.class).addFlags(603979776));
            Log.i(TAG, "Redirect handed to the app - bringing MainActivity forward");
        } catch (Exception e) {
            Log.w(TAG, "Could not bring MainActivity forward: " + e.getClass().getSimpleName());
        }
    }
}
