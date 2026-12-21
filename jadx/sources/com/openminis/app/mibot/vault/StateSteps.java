package com.openminis.app.mibot.vault;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AutoKeyCore.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\f"}, d2 = {"Lcom/openminis/app/mibot/vault/StateSteps;", "", "<init>", "()V", "stepFor", "Lcom/openminis/app/mibot/vault/AkStep;", "state", "", "onKeys", "", "rendered", "noReload", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StateSteps {
    public static final int $stable = 0;
    public static final StateSteps INSTANCE = new StateSteps();

    private StateSteps() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
    
        if (r2.equals("email_code") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
    
        if (r2.equals("loading") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
    
        if (r2.equals("login") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
    
        if (r2.equals("qr") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005a, code lost:
    
        if (r2.equals("sms_code") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0063, code lost:
    
        if (r2.equals("unknown") != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006e, code lost:
    
        if (r2.equals("verify") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x007a, code lost:
    
        if (r2.equals("elsewhere") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0083, code lost:
    
        if (r2.equals("google") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:?, code lost:
    
        return com.openminis.app.mibot.vault.AkStep.OPEN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:?, code lost:
    
        return com.openminis.app.mibot.vault.AkStep.LOGIN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:?, code lost:
    
        return com.openminis.app.mibot.vault.AkStep.LOGIN;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AkStep stepFor(String state, boolean onKeys, boolean rendered) {
        Intrinsics.checkNotNullParameter(state, "state");
        switch (state.hashCode()) {
            case -1240244679:
                break;
            case -930968754:
                break;
            case -819951495:
                break;
            case -284840886:
                break;
            case -103474925:
                break;
            case 3365:
                if (state.equals("in")) {
                    if (!rendered) {
                        return AkStep.OPEN;
                    }
                    if (onKeys) {
                        return null;
                    }
                    return AkStep.NAV;
                }
                return AkStep.OPEN;
            case 3617:
                break;
            case 103149417:
                break;
            case 336650556:
                break;
            case 1318190256:
                break;
            case 1402633315:
                if (state.equals("challenge")) {
                    return AkStep.CHALLENGE;
                }
                return AkStep.OPEN;
            default:
                return AkStep.OPEN;
        }
    }

    public final boolean noReload(String state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return Intrinsics.areEqual(state, "challenge") || Intrinsics.areEqual(state, "verify") || Intrinsics.areEqual(state, "qr") || Intrinsics.areEqual(state, "loading");
    }
}
