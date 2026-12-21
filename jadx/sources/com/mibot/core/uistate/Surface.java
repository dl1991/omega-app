package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Surface.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\b\u0012\"\b\u0002\u0010\n\u001a\u001c\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R-\u0010\n\u001a\u001c\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0018\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/mibot/core/uistate/Surface;", "", "family", "Lcom/mibot/core/uistate/ScreenFamily;", "screen", "Lcom/mibot/core/uistate/ScreenPort;", "declaredTarget", "Lkotlin/Function1;", "", "targetNote", "mode", "Lkotlin/coroutines/Continuation;", "<init>", "(Lcom/mibot/core/uistate/ScreenFamily;Lcom/mibot/core/uistate/ScreenPort;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getFamily", "()Lcom/mibot/core/uistate/ScreenFamily;", "getScreen", "()Lcom/mibot/core/uistate/ScreenPort;", "getDeclaredTarget", "()Lkotlin/jvm/functions/Function1;", "getTargetNote", "()Ljava/lang/String;", "getMode", "Lkotlin/jvm/functions/Function1;", "id", "getId", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Surface {
    private final Function1<String, String> declaredTarget;
    private final ScreenFamily family;
    private final Function1<Continuation<? super String>, Object> mode;
    private final ScreenPort screen;
    private final String targetNote;

    /* JADX WARN: Multi-variable type inference failed */
    public Surface(ScreenFamily family, ScreenPort screen, Function1<? super String, String> declaredTarget, String targetNote, Function1<? super Continuation<? super String>, ? extends Object> function1) {
        Intrinsics.checkNotNullParameter(family, "family");
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(declaredTarget, "declaredTarget");
        Intrinsics.checkNotNullParameter(targetNote, "targetNote");
        this.family = family;
        this.screen = screen;
        this.declaredTarget = declaredTarget;
        this.targetNote = targetNote;
        this.mode = function1;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Surface(ScreenFamily screenFamily, ScreenPort screenPort, Function1 function1, String str, Function1 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Function1 function3;
        if ((i & 16) == 0) {
            function3 = function2;
        } else {
            function3 = null;
        }
        this(screenFamily, screenPort, function1, str, function3);
    }

    public final ScreenFamily getFamily() {
        return this.family;
    }

    public final ScreenPort getScreen() {
        return this.screen;
    }

    public final Function1<String, String> getDeclaredTarget() {
        return this.declaredTarget;
    }

    public final String getTargetNote() {
        return this.targetNote;
    }

    public final Function1<Continuation<? super String>, Object> getMode() {
        return this.mode;
    }

    public final String getId() {
        return this.family.getId();
    }
}
