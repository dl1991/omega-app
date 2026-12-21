package com.mibot.cap.phone.setup;

import com.mibot.cap.phone.shell.HelperHub;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: UsbStartScript.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class UsbStartScript$write$text$1$2 extends FunctionReferenceImpl implements Function0<String> {
    UsbStartScript$write$text$1$2(Object obj) {
        super(0, obj, HelperHub.class, "usbNonce", "usbNonce()Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return ((HelperHub) this.receiver).usbNonce();
    }
}
