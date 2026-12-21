package com.openminis.app.ui.chat;

import android.util.Log;
import androidx.autofill.HintConstants;
import coil.util.Utils;
import com.openminis.app.browser.BrowserActionResult;
import com.openminis.app.provider.ImageBudget;
import com.openminis.app.tools.ToolExecutionResult;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.acra.ACRAConstants;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jr\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e28\u0010\u0010\u001a4\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0011J.\u0010\u0010\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0016\u001a\u00020\t2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u000e2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\fJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001a\u001a\u00020\t¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/ui/chat/BrowserArtifacts;", "", "<init>", "()V", "toolResult", "Lcom/openminis/app/tools/ToolExecutionResult;", "result", "Lcom/openminis/app/browser/BrowserActionResult;", "toolTitle", "", "decodeBase64", "Lkotlin/Function1;", "", "clockMs", "Lkotlin/Function0;", "", "persist", "Lkotlin/Function2;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "filename", "data", "sessionId", "filesDir", "Ljava/io/File;", "linuxPathToMinisURL", "path", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BrowserArtifacts {
    public static final int $stable = 0;
    public static final BrowserArtifacts INSTANCE = new BrowserArtifacts();

    private BrowserArtifacts() {
    }

    /* JADX WARN: Code duplicated, block: B:30:0x010c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0118  */
    /* JADX WARN: Code duplicated, block: B:34:0x011c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [byte[], java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.openminis.app.provider.ImageBudget] */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [byte[]] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final ToolExecutionResult toolResult(BrowserActionResult result, String toolTitle, Function1<? super String, byte[]> decodeBase64, Function0<Long> clockMs, Function2<? super String, ? super byte[], String> persist) throws UnsupportedEncodingException {
        ?? Invoke;
        ?? r11;
        String str;
        ?? r18;
        Object fetchedFileData;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(toolTitle, "toolTitle");
        Intrinsics.checkNotNullParameter(decodeBase64, "decodeBase64");
        Intrinsics.checkNotNullParameter(clockMs, "clockMs");
        Intrinsics.checkNotNullParameter(persist, "persist");
        String text = result.getText();
        String imageFilePath = result.getImageFilePath();
        String base64Image = result.getBase64Image();
        if (base64Image != null) {
            try {
                Invoke = decodeBase64.invoke(base64Image);
            } catch (Exception e) {
                Invoke = 0;
            }
            if (Invoke != 0) {
                byte[] bArrResizeJpegToMaxEdge = ImageBudget.INSTANCE.resizeJpegToMaxEdge(Invoke, 2000);
                if (bArrResizeJpegToMaxEdge == null) {
                    r11 = bArrResizeJpegToMaxEdge;
                    r11 = Invoke;
                }
                r11 = bArrResizeJpegToMaxEdge;
                imageFilePath = imageFilePath;
                ?? r19 = r11;
                String str4 = "screenshot_" + (clockMs.invoke().longValue() / ((long) 1000)) + ".jpg";
                String strInvoke = persist.invoke(str4, Invoke);
                if (strInvoke == null) {
                    str = null;
                    r18 = r19;
                } else {
                    String str5 = "/var/minis/browser/" + str4;
                    String strLinuxPathToMinisURL = linuxPathToMinisURL(str5);
                    if (strLinuxPathToMinisURL != null) {
                        text = ((Object) text) + "\nminis_url: " + strLinuxPathToMinisURL;
                    }
                    imageFilePath = strInvoke;
                    str = str5;
                    r18 = r19;
                }
            }
            fetchedFileData = result.getFetchedFileData();
            String fetchedFileName = result.getFetchedFileName();
            if (fetchedFileData == null && fetchedFileName != null) {
                persist.invoke(fetchedFileName, fetchedFileData);
                String strLinuxPathToMinisURL2 = linuxPathToMinisURL("/var/minis/browser/" + fetchedFileName);
                if (strLinuxPathToMinisURL2 != null) {
                    str2 = ((Object) text) + "\nminis_url: " + strLinuxPathToMinisURL2;
                } else {
                    str2 = text;
                }
            } else {
                str2 = text;
            }
            boolean success = result.getSuccess();
            if (r18 != 0) {
                str3 = Utils.MIME_TYPE_JPEG;
            } else {
                str3 = null;
            }
            return new ToolExecutionResult(str2, success, r18, str3, toolTitle, result.getPageURL(), imageFilePath, str, false, 256, null);
        }
        r18 = 0;
        str = null;
        fetchedFileData = result.getFetchedFileData();
        String fetchedFileName2 = result.getFetchedFileName();
        if (fetchedFileData == null) {
            str2 = text;
        } else {
            str2 = text;
        }
        boolean success2 = result.getSuccess();
        if (r18 != 0) {
            str3 = Utils.MIME_TYPE_JPEG;
        } else {
            str3 = null;
        }
        return new ToolExecutionResult(str2, success2, r18, str3, toolTitle, result.getPageURL(), imageFilePath, str, false, 256, null);
    }

    public final String persist(String sessionId, Function0<? extends File> filesDir, String filename, byte[] data) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(filesDir, "filesDir");
        Intrinsics.checkNotNullParameter(filename, "filename");
        Intrinsics.checkNotNullParameter(data, "data");
        String sid = sessionId.length() > 0 ? sessionId : null;
        if (sid == null) {
            return null;
        }
        try {
            File $this$persist_u24lambda_u243 = new File(filesDir.invoke(), "minis-sessions/" + sid + "/browser");
            $this$persist_u24lambda_u243.mkdirs();
            File file = new File($this$persist_u24lambda_u243, filename);
            FilesKt.writeBytes(file, data);
            return file.getAbsolutePath();
        } catch (Exception e) {
            Log.w(ChatViewModel.TAG, "persistBrowserArtifact failed: " + e.getMessage());
            return null;
        }
    }

    public final String linuxPathToMinisURL(String path) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(path, "path");
        if (!StringsKt.startsWith$default(path, "/var/minis/", false, 2, (Object) null)) {
            return null;
        }
        String rest = StringsKt.removePrefix(path, (CharSequence) "/var/minis/");
        int slash = StringsKt.indexOf$default((CharSequence) rest, IOUtils.DIR_SEPARATOR_UNIX, 0, false, 6, (Object) null);
        if (slash < 0) {
            return null;
        }
        String namespace = rest.substring(0, slash);
        Intrinsics.checkNotNullExpressionValue(namespace, "substring(...)");
        String filename = rest.substring(slash + 1);
        Intrinsics.checkNotNullExpressionValue(filename, "substring(...)");
        String strEncode = URLEncoder.encode(filename, ACRAConstants.UTF8);
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
        String encoded = StringsKt.replace$default(strEncode, "+", "%20", false, 4, (Object) null);
        return "minis://" + namespace + "/" + encoded;
    }
}
