package com.openminis.app.mibot.settings;

import android.content.Context;
import android.net.Uri;
import android.widget.Toast;
import androidx.compose.runtime.MutableState;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.ui.glass.BackdropMode;
import com.openminis.app.ui.glass.GlassPrefs;
import com.openminis.app.ui.glass.GlassSettings;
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

/* JADX INFO: compiled from: BackgroundThemeScreen.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.settings.BackgroundThemeScreenKt$BackgroundThemeScreen$importUri$1", f = "BackgroundThemeScreen.kt", i = {}, l = {86}, m = "invokeSuspend", n = {}, s = {})
final class BackgroundThemeScreenKt$BackgroundThemeScreen$importUri$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ MutableState<Boolean> $importing$delegate;
    final /* synthetic */ MutableState<String> $photoError$delegate;
    final /* synthetic */ Uri $uri;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BackgroundThemeScreenKt$BackgroundThemeScreen$importUri$1(Context context, Uri uri, MutableState<Boolean> mutableState, MutableState<String> mutableState2, Continuation<? super BackgroundThemeScreenKt$BackgroundThemeScreen$importUri$1> continuation) {
        super(2, continuation);
        this.$ctx = context;
        this.$uri = uri;
        this.$importing$delegate = mutableState;
        this.$photoError$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BackgroundThemeScreenKt$BackgroundThemeScreen$importUri$1(this.$ctx, this.$uri, this.$importing$delegate, this.$photoError$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BackgroundThemeScreenKt$BackgroundThemeScreen$importUri$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new BackgroundThemeScreenKt$BackgroundThemeScreen$importUri$1$r$1(this.$ctx, this.$uri, null), this);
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
        final MibotPhotoImport.Result r = (MibotPhotoImport.Result) $result;
        BackgroundThemeScreenKt.BackgroundThemeScreen$lambda$11(this.$importing$delegate, false);
        if (r.getPath() != null) {
            this.$photoError$delegate.setValue(null);
            GlassPrefs.INSTANCE.update(this.$ctx, new Function1() { // from class: com.openminis.app.mibot.settings.BackgroundThemeScreenKt$BackgroundThemeScreen$importUri$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BackgroundThemeScreenKt$BackgroundThemeScreen$importUri$1.invokeSuspend$lambda$0(r, (GlassSettings) obj);
                }
            });
        } else {
            this.$photoError$delegate.setValue(r.getError());
            Toast.makeText(this.$ctx, LangKt.tc(this.$ctx, "无法加载图片：", "Couldn't load the image: ") + r.getError(), 1).show();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GlassSettings invokeSuspend$lambda$0(MibotPhotoImport.Result $r, GlassSettings it) {
        return it.copy((254 & 1) != 0 ? it.enabled : false, (254 & 2) != 0 ? it.mode : BackdropMode.PHOTO, (254 & 4) != 0 ? it.photoPath : $r.getPath(), (254 & 8) != 0 ? it.dim : 0.0f, (254 & 16) != 0 ? it.style : null, (254 & 32) != 0 ? it.solidColor : 0, (254 & 64) != 0 ? it.fogOverPhoto : false, (254 & 128) != 0 ? it.motion : null);
    }
}
