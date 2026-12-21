package com.mibot.cap.phone.setup;

import android.content.Context;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import com.mibot.core.shell.HelperHandoff;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UsbStartScript.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0004"}, d2 = {"ownCertPin", "", "context", "Landroid/content/Context;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UsbStartScriptKt {
    public static final String ownCertPin(Context context) {
        List list;
        Signature[] apkContentsSigners;
        Intrinsics.checkNotNullParameter(context, "context");
        SigningInfo signingInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 134217728).signingInfo;
        if (signingInfo == null || (apkContentsSigners = signingInfo.getApkContentsSigners()) == null) {
            list = null;
        } else {
            Collection destination$iv$iv = new ArrayList(apkContentsSigners.length);
            for (Signature signature : apkContentsSigners) {
                destination$iv$iv.add(signature.toByteArray());
            }
            list = (List) destination$iv$iv;
        }
        List signers = list;
        String strCertPin = HelperHandoff.INSTANCE.certPin(signers);
        if (strCertPin != null) {
            return strCertPin;
        }
        throw new IllegalStateException("cannot read own signing certificate".toString());
    }
}
