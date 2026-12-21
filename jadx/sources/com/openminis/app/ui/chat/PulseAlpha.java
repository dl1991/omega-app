package com.openminis.app.ui.chat;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: FallbackPulseGate.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\tR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/ui/chat/PulseAlpha;", "", "value", "", "getValue", "()F", "animateTo", "", "target", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "snapTo", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PulseAlpha {
    Object animateTo(float f, Continuation<? super Unit> continuation);

    float getValue();

    Object snapTo(float f, Continuation<? super Unit> continuation);
}
