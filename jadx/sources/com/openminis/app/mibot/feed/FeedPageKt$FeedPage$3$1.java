package com.openminis.app.mibot.feed;

import androidx.compose.runtime.MutableLongState;
import com.mibot.cap.web.cdp.DesktopProfile;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FeedPage.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.feed.FeedPageKt$FeedPage$3$1", f = "FeedPage.kt", i = {}, l = {DesktopProfile.WINDOW_CHROME_PX}, m = "invokeSuspend", n = {}, s = {})
final class FeedPageKt$FeedPage$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableLongState $now$delegate;
    final /* synthetic */ FeedStore $store;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FeedPageKt$FeedPage$3$1(FeedStore feedStore, MutableLongState mutableLongState, Continuation<? super FeedPageKt$FeedPage$3$1> continuation) {
        super(2, continuation);
        this.$store = feedStore;
        this.$now$delegate = mutableLongState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedPageKt$FeedPage$3$1(this.$store, this.$now$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FeedPageKt$FeedPage$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002e A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x002c -> B:11:0x002f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x002e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            switch(r1) {
                case 0: goto L16;
                case 1: goto L11;
                default: goto L9;
            }
        L9:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L11:
            kotlin.ResultKt.throwOnFailure(r6)
            r1 = r5
            goto L2f
        L16:
            kotlin.ResultKt.throwOnFailure(r6)
            com.openminis.app.mibot.feed.FeedStore r1 = r5.$store
            r1.refresh()
            r1 = r5
        L1f:
            r2 = r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r3 = 1
            r1.label = r3
            r3 = 60000(0xea60, double:2.9644E-319)
            java.lang.Object r2 = kotlinx.coroutines.DelayKt.delay(r3, r2)
            if (r2 != r0) goto L2f
            return r0
        L2f:
            androidx.compose.runtime.MutableLongState r2 = r1.$now$delegate
            long r3 = java.lang.System.currentTimeMillis()
            com.openminis.app.mibot.feed.FeedPageKt.access$FeedPage$lambda$11(r2, r3)
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.mibot.feed.FeedPageKt$FeedPage$3$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
