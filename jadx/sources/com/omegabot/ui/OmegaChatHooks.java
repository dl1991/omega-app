package com.omegabot.ui;

import androidx.autofill.HintConstants;
import androidx.compose.runtime.Composer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaChatHome.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u00122\u0010\u0007\u001a.\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u0012\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\u00050\r¢\u0006\u0002\b\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R?\u0010\u0007\u001a.\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0016\u0010\u0014R\u001e\u0010\f\u001a\r\u0012\u0004\u0012\u00020\u00050\r¢\u0006\u0002\b\u0006¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u000e\u001a\u00020\u000f¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/omegabot/ui/OmegaChatHooks;", "", "topBar", "Lkotlin/Function1;", "Lcom/omegabot/ui/OmegaChatModelInfo;", "", "Landroidx/compose/runtime/Composable;", "emptyState", "", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "fill", "aboveComposer", "Lkotlin/Function0;", "bottomInset", "Landroidx/compose/ui/unit/Dp;", "onCurrentSession", "<init>", "(Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;FLkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getTopBar", "()Lkotlin/jvm/functions/Function3;", "Lkotlin/jvm/functions/Function3;", "getEmptyState", "getAboveComposer", "()Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function2;", "getBottomInset-D9Ej5fM", "()F", "F", "getOnCurrentSession", "()Lkotlin/jvm/functions/Function1;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaChatHooks {
    public static final int $stable = 0;
    private final Function2<Composer, Integer, Unit> aboveComposer;
    private final float bottomInset;
    private final Function3<Function1<? super String, Unit>, Composer, Integer, Unit> emptyState;
    private final Function1<String, Unit> onCurrentSession;
    private final Function3<OmegaChatModelInfo, Composer, Integer, Unit> topBar;

    public /* synthetic */ OmegaChatHooks(Function3 function3, Function3 function4, Function2 function2, float f, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(function3, function4, function2, f, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private OmegaChatHooks(Function3<? super OmegaChatModelInfo, ? super Composer, ? super Integer, Unit> topBar, Function3<? super Function1<? super String, Unit>, ? super Composer, ? super Integer, Unit> emptyState, Function2<? super Composer, ? super Integer, Unit> aboveComposer, float bottomInset, Function1<? super String, Unit> onCurrentSession) {
        Intrinsics.checkNotNullParameter(topBar, "topBar");
        Intrinsics.checkNotNullParameter(emptyState, "emptyState");
        Intrinsics.checkNotNullParameter(aboveComposer, "aboveComposer");
        Intrinsics.checkNotNullParameter(onCurrentSession, "onCurrentSession");
        this.topBar = topBar;
        this.emptyState = emptyState;
        this.aboveComposer = aboveComposer;
        this.bottomInset = bottomInset;
        this.onCurrentSession = onCurrentSession;
    }

    public final Function3<OmegaChatModelInfo, Composer, Integer, Unit> getTopBar() {
        return this.topBar;
    }

    public final Function3<Function1<? super String, Unit>, Composer, Integer, Unit> getEmptyState() {
        return this.emptyState;
    }

    public final Function2<Composer, Integer, Unit> getAboveComposer() {
        return this.aboveComposer;
    }

    /* JADX INFO: renamed from: getBottomInset-D9Ej5fM, reason: not valid java name and from getter */
    public final float getBottomInset() {
        return this.bottomInset;
    }

    public final Function1<String, Unit> getOnCurrentSession() {
        return this.onCurrentSession;
    }
}
