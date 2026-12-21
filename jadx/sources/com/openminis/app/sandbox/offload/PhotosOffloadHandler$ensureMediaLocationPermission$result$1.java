package com.openminis.app.sandbox.offload;

import com.mibot.core.tool.LinkPolicy;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.offload.OffloadPermissionManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: compiled from: PhotosOffloadHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/offload/OffloadPermissionManager$AndroidPermissionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.sandbox.offload.PhotosOffloadHandler$ensureMediaLocationPermission$result$1", f = "PhotosOffloadHandler.kt", i = {1}, l = {303, StatusLine.HTTP_TEMP_REDIRECT, 313}, m = "invokeSuspend", n = {"r"}, s = {"L$0"})
final class PhotosOffloadHandler$ensureMediaLocationPermission$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super OffloadPermissionManager.AndroidPermissionResult>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ PhotosOffloadHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PhotosOffloadHandler$ensureMediaLocationPermission$result$1(PhotosOffloadHandler photosOffloadHandler, Continuation<? super PhotosOffloadHandler$ensureMediaLocationPermission$result$1> continuation) {
        super(2, continuation);
        this.this$0 = photosOffloadHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PhotosOffloadHandler$ensureMediaLocationPermission$result$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super OffloadPermissionManager.AndroidPermissionResult> continuation) {
        return ((PhotosOffloadHandler$ensureMediaLocationPermission$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0047  */
    /* JADX WARN: Code duplicated, block: B:17:0x0064 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x0065  */
    /* JADX WARN: Code duplicated, block: B:21:0x0070  */
    /* JADX WARN: Code duplicated, block: B:22:0x007c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0081  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        OffloadPermissionManager.AndroidPermissionResult r;
        Object objPollForPermissionGrant$default;
        OffloadPermissionManager.AndroidPermissionResult r2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objRequestAndroidPermission = OffloadPermissionManager.INSTANCE.requestAndroidPermission(CollectionsKt.listOf("android.permission.ACCESS_MEDIA_LOCATION"), this);
                if (objRequestAndroidPermission == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objRequestAndroidPermission;
                r = (OffloadPermissionManager.AndroidPermissionResult) $result;
                if (r == OffloadPermissionManager.AndroidPermissionResult.DENIED) {
                    OffloadPermissionManager offloadPermissionManager = OffloadPermissionManager.INSTANCE;
                    final PhotosOffloadHandler photosOffloadHandler = this.this$0;
                    this.L$0 = r;
                    this.label = 2;
                    objPollForPermissionGrant$default = OffloadPermissionManager.pollForPermissionGrant$default(offloadPermissionManager, new Function0() { // from class: com.openminis.app.sandbox.offload.PhotosOffloadHandler$ensureMediaLocationPermission$result$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(PhotosOffloadHandler.access$hasMediaLocationPermission(photosOffloadHandler));
                        }
                    }, 0L, 0L, this, 6, null);
                    if (objPollForPermissionGrant$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    r2 = r;
                    $result = objPollForPermissionGrant$default;
                    if (((Boolean) $result).booleanValue()) {
                        AppLogger.INSTANCE.info("PhotosOffload", "Media location permission granted during post-DENY poll");
                        r = OffloadPermissionManager.AndroidPermissionResult.GRANTED;
                    } else {
                        r = r2;
                    }
                }
                if (r != OffloadPermissionManager.AndroidPermissionResult.DENIED) {
                    return r;
                }
                OffloadPermissionManager offloadPermissionManager2 = OffloadPermissionManager.INSTANCE;
                OffloadPermissionManager.SettingsGateRequest settingsGateRequest = new OffloadPermissionManager.SettingsGateRequest("ACCESS_MEDIA_LOCATION", "Photo location needed", "Omega needs photo-location permission to read GPS EXIF for the `near` query. Open Settings to allow it.", LinkPolicy.APP_DETAILS, true, "Open Settings", null, 64, null);
                final PhotosOffloadHandler photosOffloadHandler2 = this.this$0;
                this.L$0 = null;
                this.label = 3;
                $result = offloadPermissionManager2.requestSettingsGate(settingsGateRequest, new Function0() { // from class: com.openminis.app.sandbox.offload.PhotosOffloadHandler$ensureMediaLocationPermission$result$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(PhotosOffloadHandler.access$hasMediaLocationPermission(photosOffloadHandler2));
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
                    final PhotosOffloadHandler photosOffloadHandler3 = this.this$0;
                    this.L$0 = r;
                    this.label = 2;
                    objPollForPermissionGrant$default = OffloadPermissionManager.pollForPermissionGrant$default(offloadPermissionManager3, new Function0() { // from class: com.openminis.app.sandbox.offload.PhotosOffloadHandler$ensureMediaLocationPermission$result$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(PhotosOffloadHandler.access$hasMediaLocationPermission(photosOffloadHandler3));
                        }
                    }, 0L, 0L, this, 6, null);
                    if (objPollForPermissionGrant$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    r2 = r;
                    $result = objPollForPermissionGrant$default;
                    if (((Boolean) $result).booleanValue()) {
                        AppLogger.INSTANCE.info("PhotosOffload", "Media location permission granted during post-DENY poll");
                        r = OffloadPermissionManager.AndroidPermissionResult.GRANTED;
                    } else {
                        r = r2;
                    }
                }
                if (r != OffloadPermissionManager.AndroidPermissionResult.DENIED) {
                    return r;
                }
                OffloadPermissionManager offloadPermissionManager4 = OffloadPermissionManager.INSTANCE;
                OffloadPermissionManager.SettingsGateRequest settingsGateRequest2 = new OffloadPermissionManager.SettingsGateRequest("ACCESS_MEDIA_LOCATION", "Photo location needed", "Omega needs photo-location permission to read GPS EXIF for the `near` query. Open Settings to allow it.", LinkPolicy.APP_DETAILS, true, "Open Settings", null, 64, null);
                final PhotosOffloadHandler photosOffloadHandler4 = this.this$0;
                this.L$0 = null;
                this.label = 3;
                $result = offloadPermissionManager4.requestSettingsGate(settingsGateRequest2, new Function0() { // from class: com.openminis.app.sandbox.offload.PhotosOffloadHandler$ensureMediaLocationPermission$result$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(PhotosOffloadHandler.access$hasMediaLocationPermission(photosOffloadHandler4));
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
                    AppLogger.INSTANCE.info("PhotosOffload", "Media location permission granted during post-DENY poll");
                    r = OffloadPermissionManager.AndroidPermissionResult.GRANTED;
                } else {
                    r = r2;
                }
                if (r != OffloadPermissionManager.AndroidPermissionResult.DENIED) {
                    return r;
                }
                OffloadPermissionManager offloadPermissionManager5 = OffloadPermissionManager.INSTANCE;
                OffloadPermissionManager.SettingsGateRequest settingsGateRequest3 = new OffloadPermissionManager.SettingsGateRequest("ACCESS_MEDIA_LOCATION", "Photo location needed", "Omega needs photo-location permission to read GPS EXIF for the `near` query. Open Settings to allow it.", LinkPolicy.APP_DETAILS, true, "Open Settings", null, 64, null);
                final PhotosOffloadHandler photosOffloadHandler5 = this.this$0;
                this.L$0 = null;
                this.label = 3;
                $result = offloadPermissionManager5.requestSettingsGate(settingsGateRequest3, new Function0() { // from class: com.openminis.app.sandbox.offload.PhotosOffloadHandler$ensureMediaLocationPermission$result$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(PhotosOffloadHandler.access$hasMediaLocationPermission(photosOffloadHandler5));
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
