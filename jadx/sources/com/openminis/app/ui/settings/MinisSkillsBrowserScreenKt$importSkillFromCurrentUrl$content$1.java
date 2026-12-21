package com.openminis.app.ui.settings;

import androidx.browser.trusted.sharing.ShareTarget;
import com.openminis.app.network.NetworkUrlRequest;
import com.openminis.app.ui.chat.PastedTextBufferKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MinisSkillsBrowserScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.MinisSkillsBrowserScreenKt$importSkillFromCurrentUrl$content$1", f = "MinisSkillsBrowserScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MinisSkillsBrowserScreenKt$importSkillFromCurrentUrl$content$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ String $rawUrl;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MinisSkillsBrowserScreenKt$importSkillFromCurrentUrl$content$1(String str, Continuation<? super MinisSkillsBrowserScreenKt$importSkillFromCurrentUrl$content$1> continuation) {
        super(2, continuation);
        this.$rawUrl = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MinisSkillsBrowserScreenKt$importSkillFromCurrentUrl$content$1(this.$rawUrl, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((MinisSkillsBrowserScreenKt$importSkillFromCurrentUrl$content$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        String strText;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                NetworkUrlRequest.Response responseOpen = NetworkUrlRequest.INSTANCE.open("default", this.$rawUrl, (24 & 4) != 0 ? ShareTarget.METHOD_GET : null, (24 & 8) != 0 ? MapsKt.emptyMap() : null, (24 & 16) != 0 ? null : null, (24 & 32) != 0 ? null : Boxing.boxInt(PastedTextBufferKt.PASTE_AS_FILE_THRESHOLD), (24 & 64) != 0 ? null : Boxing.boxInt(PastedTextBufferKt.PASTE_AS_FILE_THRESHOLD));
                try {
                    NetworkUrlRequest.Response r = responseOpen;
                    if (r.getCode() == 200) {
                        strText = r.text();
                        break;
                    } else {
                        strText = null;
                    }
                    CloseableKt.closeFinally(responseOpen, null);
                    return strText;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(responseOpen, th);
                        throw th2;
                    }
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
