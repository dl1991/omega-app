package com.openminis.app.browser;

import android.util.Base64;
import android.util.Log;
import android.webkit.JavascriptInterface;
import java.net.URLDecoder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.acra.ACRAConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: BrowserUseManager.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0007J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0007J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0007¨\u0006\f"}, d2 = {"com/openminis/app/browser/BrowserUseManager$jsBridge$1", "", "resolve", "", "result", "", "reject", "error", "saveBlobDownload", "dataUrl", "filename", "blobDownloadError", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BrowserUseManager$jsBridge$1 {
    final /* synthetic */ BrowserUseManager this$0;

    BrowserUseManager$jsBridge$1(BrowserUseManager $receiver) {
        this.this$0 = $receiver;
    }

    @JavascriptInterface
    public final void resolve(String result) {
        Intrinsics.checkNotNullParameter(result, "result");
        CompletableDeferred completableDeferred = this.this$0.asyncJsDeferred;
        if (completableDeferred != null) {
            completableDeferred.complete(result);
        }
    }

    @JavascriptInterface
    public final void reject(String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        CompletableDeferred completableDeferred = this.this$0.asyncJsDeferred;
        if (completableDeferred != null) {
            completableDeferred.complete("{\"error\":" + JSONObject.quote(error) + "}");
        }
    }

    @JavascriptInterface
    public final void saveBlobDownload(String dataUrl, String filename) {
        byte[] bytes;
        Intrinsics.checkNotNullParameter(dataUrl, "dataUrl");
        Intrinsics.checkNotNullParameter(filename, "filename");
        int comma = StringsKt.indexOf$default((CharSequence) dataUrl, AbstractJsonLexerKt.COMMA, 0, false, 6, (Object) null);
        if (comma < 0 || !StringsKt.startsWith$default(dataUrl, "data:", false, 2, (Object) null)) {
            Log.w("BrowserUseManager", "blob download: malformed data URL (len=" + dataUrl.length() + ")");
            return;
        }
        String header = dataUrl.substring(5, comma);
        Intrinsics.checkNotNullExpressionValue(header, "substring(...)");
        String strSubstringBefore$default = StringsKt.substringBefore$default(header, ';', (String) null, 2, (Object) null);
        if (strSubstringBefore$default.length() == 0) {
            strSubstringBefore$default = null;
        }
        String mime = strSubstringBefore$default;
        try {
            if (StringsKt.endsWith$default(header, ";base64", false, 2, (Object) null)) {
                String strSubstring = dataUrl.substring(comma + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                bytes = Base64.decode(strSubstring, 0);
            } else {
                String strSubstring2 = dataUrl.substring(comma + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                String strDecode = URLDecoder.decode(strSubstring2, ACRAConstants.UTF8);
                Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
                bytes = strDecode.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            }
            Log.i("BrowserUseManager", "blob download decoded: " + filename + " (" + bytes.length + " bytes, mime=" + mime + ")");
            Function3<byte[], String, String, Unit> onBlobDownloadData = this.this$0.getOnBlobDownloadData();
            if (onBlobDownloadData != null) {
                Intrinsics.checkNotNull(bytes);
                onBlobDownloadData.invoke(bytes, filename, mime);
            }
        } catch (Throwable t) {
            Log.w("BrowserUseManager", "blob download: payload decode failed: " + t.getMessage());
        }
    }

    @JavascriptInterface
    public final void blobDownloadError(String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        Log.w("BrowserUseManager", "blob download failed in page JS: " + error);
    }
}
