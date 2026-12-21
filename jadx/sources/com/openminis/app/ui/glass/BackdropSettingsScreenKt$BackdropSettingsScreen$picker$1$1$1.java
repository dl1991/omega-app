package com.openminis.app.ui.glass;

import android.content.Context;
import android.net.Uri;
import android.widget.Toast;
import com.openminis.app.R;
import com.openminis.app.sandbox.HandlerStub;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: BackdropSettingsScreen.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.glass.BackdropSettingsScreenKt$BackdropSettingsScreen$picker$1$1$1", f = "BackdropSettingsScreen.kt", i = {}, l = {HandlerStub.EXIT_UNAVAILABLE}, m = "invokeSuspend", n = {}, s = {})
final class BackdropSettingsScreenKt$BackdropSettingsScreen$picker$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Uri $uri;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BackdropSettingsScreenKt$BackdropSettingsScreen$picker$1$1$1(Context context, Uri uri, Continuation<? super BackdropSettingsScreenKt$BackdropSettingsScreen$picker$1$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$uri = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BackdropSettingsScreenKt$BackdropSettingsScreen$picker$1$1$1(this.$context, this.$uri, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BackdropSettingsScreenKt$BackdropSettingsScreen$picker$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new BackdropSettingsScreenKt$BackdropSettingsScreen$picker$1$1$1$path$1(this.$context, this.$uri, null), this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objWithContext;
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        final String path = (String) $result;
        if (path == null) {
            Toast.makeText(this.$context, R.string.glass_photo_failed, 0).show();
        } else {
            GlassPrefs.INSTANCE.update(this.$context, new Function1() { // from class: com.openminis.app.ui.glass.BackdropSettingsScreenKt$BackdropSettingsScreen$picker$1$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BackdropSettingsScreenKt$BackdropSettingsScreen$picker$1$1$1.invokeSuspend$lambda$0(path, (GlassSettings) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GlassSettings invokeSuspend$lambda$0(String $path, GlassSettings it) {
        return it.copy((254 & 1) != 0 ? it.enabled : false, (254 & 2) != 0 ? it.mode : BackdropMode.PHOTO, (254 & 4) != 0 ? it.photoPath : $path, (254 & 8) != 0 ? it.dim : 0.0f, (254 & 16) != 0 ? it.style : null, (254 & 32) != 0 ? it.solidColor : 0, (254 & 64) != 0 ? it.fogOverPhoto : false, (254 & 128) != 0 ? it.motion : null);
    }
}
