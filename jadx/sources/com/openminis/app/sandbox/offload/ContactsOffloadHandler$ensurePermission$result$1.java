package com.openminis.app.sandbox.offload;

import com.google.mlkit.common.MlKitException;
import com.mibot.core.tool.LinkPolicy;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.offload.OffloadPermissionManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ContactsOffloadHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/offload/OffloadPermissionManager$AndroidPermissionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.sandbox.offload.ContactsOffloadHandler$ensurePermission$result$1", f = "ContactsOffloadHandler.kt", i = {1}, l = {99, MlKitException.NOT_ENOUGH_SPACE, 107}, m = "invokeSuspend", n = {"r"}, s = {"L$0"})
final class ContactsOffloadHandler$ensurePermission$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super OffloadPermissionManager.AndroidPermissionResult>, Object> {
    final /* synthetic */ boolean $needsWrite;
    final /* synthetic */ List<String> $perms;
    Object L$0;
    int label;
    final /* synthetic */ ContactsOffloadHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ContactsOffloadHandler$ensurePermission$result$1(List<String> list, boolean z, ContactsOffloadHandler contactsOffloadHandler, Continuation<? super ContactsOffloadHandler$ensurePermission$result$1> continuation) {
        super(2, continuation);
        this.$perms = list;
        this.$needsWrite = z;
        this.this$0 = contactsOffloadHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ContactsOffloadHandler$ensurePermission$result$1(this.$perms, this.$needsWrite, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super OffloadPermissionManager.AndroidPermissionResult> continuation) {
        return ((ContactsOffloadHandler$ensurePermission$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0043  */
    /* JADX WARN: Code duplicated, block: B:17:0x0067 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x0068  */
    /* JADX WARN: Code duplicated, block: B:21:0x0073  */
    /* JADX WARN: Code duplicated, block: B:22:0x007f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0084  */
    /* JADX WARN: Code duplicated, block: B:27:0x008c  */
    /* JADX WARN: Code duplicated, block: B:28:0x008f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0097  */
    /* JADX WARN: Code duplicated, block: B:32:0x009b  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        OffloadPermissionManager.AndroidPermissionResult r;
        Object objPollForPermissionGrant$default;
        OffloadPermissionManager.AndroidPermissionResult r2;
        String str;
        String str2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objRequestAndroidPermission = OffloadPermissionManager.INSTANCE.requestAndroidPermission(this.$perms, this);
                if (objRequestAndroidPermission == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objRequestAndroidPermission;
                r = (OffloadPermissionManager.AndroidPermissionResult) $result;
                if (r == OffloadPermissionManager.AndroidPermissionResult.DENIED) {
                    OffloadPermissionManager offloadPermissionManager = OffloadPermissionManager.INSTANCE;
                    final ContactsOffloadHandler contactsOffloadHandler = this.this$0;
                    final boolean z = this.$needsWrite;
                    this.L$0 = r;
                    this.label = 2;
                    objPollForPermissionGrant$default = OffloadPermissionManager.pollForPermissionGrant$default(offloadPermissionManager, new Function0() { // from class: com.openminis.app.sandbox.offload.ContactsOffloadHandler$ensurePermission$result$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(ContactsOffloadHandler.access$hasPermission(contactsOffloadHandler, z));
                        }
                    }, 0L, 0L, this, 6, null);
                    if (objPollForPermissionGrant$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    r2 = r;
                    $result = objPollForPermissionGrant$default;
                    if (((Boolean) $result).booleanValue()) {
                        AppLogger.INSTANCE.info("ContactsOffload", "Contacts permission granted during post-DENY poll");
                        r = OffloadPermissionManager.AndroidPermissionResult.GRANTED;
                    } else {
                        r = r2;
                    }
                }
                if (r != OffloadPermissionManager.AndroidPermissionResult.DENIED) {
                    return r;
                }
                OffloadPermissionManager offloadPermissionManager2 = OffloadPermissionManager.INSTANCE;
                if (this.$needsWrite) {
                    str = "CONTACTS_RW";
                } else {
                    str = "android.permission.READ_CONTACTS";
                }
                String str3 = str;
                if (this.$needsWrite) {
                    str2 = "Omega needs read + write contacts permission to delete entries. Open Settings to allow it.";
                } else {
                    str2 = "Omega needs contacts permission to read your address book. Open Settings to allow it.";
                }
                OffloadPermissionManager.SettingsGateRequest settingsGateRequest = new OffloadPermissionManager.SettingsGateRequest(str3, "Contacts permission needed", str2, LinkPolicy.APP_DETAILS, true, "Open Settings", null, 64, null);
                final ContactsOffloadHandler contactsOffloadHandler2 = this.this$0;
                final boolean z2 = this.$needsWrite;
                this.L$0 = null;
                this.label = 3;
                $result = offloadPermissionManager2.requestSettingsGate(settingsGateRequest, new Function0() { // from class: com.openminis.app.sandbox.offload.ContactsOffloadHandler$ensurePermission$result$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(ContactsOffloadHandler.access$hasPermission(contactsOffloadHandler2, z2));
                    }
                }, this);
                if ($result == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return (OffloadPermissionManager.AndroidPermissionResult) $result;
            case 1:
                ResultKt.throwOnFailure($result);
                r = (OffloadPermissionManager.AndroidPermissionResult) $result;
                if (r == OffloadPermissionManager.AndroidPermissionResult.DENIED) {
                    OffloadPermissionManager offloadPermissionManager3 = OffloadPermissionManager.INSTANCE;
                    final ContactsOffloadHandler contactsOffloadHandler3 = this.this$0;
                    final boolean z3 = this.$needsWrite;
                    this.L$0 = r;
                    this.label = 2;
                    objPollForPermissionGrant$default = OffloadPermissionManager.pollForPermissionGrant$default(offloadPermissionManager3, new Function0() { // from class: com.openminis.app.sandbox.offload.ContactsOffloadHandler$ensurePermission$result$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(ContactsOffloadHandler.access$hasPermission(contactsOffloadHandler3, z3));
                        }
                    }, 0L, 0L, this, 6, null);
                    if (objPollForPermissionGrant$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    r2 = r;
                    $result = objPollForPermissionGrant$default;
                    if (((Boolean) $result).booleanValue()) {
                        AppLogger.INSTANCE.info("ContactsOffload", "Contacts permission granted during post-DENY poll");
                        r = OffloadPermissionManager.AndroidPermissionResult.GRANTED;
                    } else {
                        r = r2;
                    }
                }
                if (r != OffloadPermissionManager.AndroidPermissionResult.DENIED) {
                    return r;
                }
                OffloadPermissionManager offloadPermissionManager4 = OffloadPermissionManager.INSTANCE;
                if (this.$needsWrite) {
                    str = "CONTACTS_RW";
                } else {
                    str = "android.permission.READ_CONTACTS";
                }
                String str4 = str;
                if (this.$needsWrite) {
                    str2 = "Omega needs read + write contacts permission to delete entries. Open Settings to allow it.";
                } else {
                    str2 = "Omega needs contacts permission to read your address book. Open Settings to allow it.";
                }
                OffloadPermissionManager.SettingsGateRequest settingsGateRequest2 = new OffloadPermissionManager.SettingsGateRequest(str4, "Contacts permission needed", str2, LinkPolicy.APP_DETAILS, true, "Open Settings", null, 64, null);
                final ContactsOffloadHandler contactsOffloadHandler4 = this.this$0;
                final boolean z4 = this.$needsWrite;
                this.L$0 = null;
                this.label = 3;
                $result = offloadPermissionManager4.requestSettingsGate(settingsGateRequest2, new Function0() { // from class: com.openminis.app.sandbox.offload.ContactsOffloadHandler$ensurePermission$result$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(ContactsOffloadHandler.access$hasPermission(contactsOffloadHandler4, z4));
                    }
                }, this);
                if ($result == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return (OffloadPermissionManager.AndroidPermissionResult) $result;
            case 2:
                OffloadPermissionManager.AndroidPermissionResult r3 = (OffloadPermissionManager.AndroidPermissionResult) this.L$0;
                ResultKt.throwOnFailure($result);
                r2 = r3;
                if (((Boolean) $result).booleanValue()) {
                    AppLogger.INSTANCE.info("ContactsOffload", "Contacts permission granted during post-DENY poll");
                    r = OffloadPermissionManager.AndroidPermissionResult.GRANTED;
                } else {
                    r = r2;
                }
                if (r != OffloadPermissionManager.AndroidPermissionResult.DENIED) {
                    return r;
                }
                OffloadPermissionManager offloadPermissionManager5 = OffloadPermissionManager.INSTANCE;
                if (this.$needsWrite) {
                    str = "CONTACTS_RW";
                } else {
                    str = "android.permission.READ_CONTACTS";
                }
                String str5 = str;
                if (this.$needsWrite) {
                    str2 = "Omega needs read + write contacts permission to delete entries. Open Settings to allow it.";
                } else {
                    str2 = "Omega needs contacts permission to read your address book. Open Settings to allow it.";
                }
                OffloadPermissionManager.SettingsGateRequest settingsGateRequest3 = new OffloadPermissionManager.SettingsGateRequest(str5, "Contacts permission needed", str2, LinkPolicy.APP_DETAILS, true, "Open Settings", null, 64, null);
                final ContactsOffloadHandler contactsOffloadHandler5 = this.this$0;
                final boolean z5 = this.$needsWrite;
                this.L$0 = null;
                this.label = 3;
                $result = offloadPermissionManager5.requestSettingsGate(settingsGateRequest3, new Function0() { // from class: com.openminis.app.sandbox.offload.ContactsOffloadHandler$ensurePermission$result$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(ContactsOffloadHandler.access$hasPermission(contactsOffloadHandler5, z5));
                    }
                }, this);
                if ($result == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return (OffloadPermissionManager.AndroidPermissionResult) $result;
            case 3:
                ResultKt.throwOnFailure($result);
                return (OffloadPermissionManager.AndroidPermissionResult) $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
