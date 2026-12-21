package com.omegabot.ui;

import androidx.autofill.HintConstants;
import androidx.compose.runtime.Composer;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaOpenBot.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B8\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0019\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bHÆ\u0003¢\u0006\u0002\u0010\u0010J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003JG\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0013\b\u0002\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u001e\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\b¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/omegabot/ui/PinnedAgent;", "", HintConstants.AUTOFILL_HINT_NAME, "", "sub", OptionalModuleUtils.FACE, "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "onClick", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "getName", "()Ljava/lang/String;", "getSub", "getFace", "()Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function2;", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)Lcom/omegabot/ui/PinnedAgent;", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class PinnedAgent {
    private final Function2<Composer, Integer, Unit> face;
    private final String name;
    private final Function0<Unit> onClick;
    private final String sub;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PinnedAgent copy$default(PinnedAgent pinnedAgent, String str, String str2, Function2 function2, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pinnedAgent.name;
        }
        if ((i & 2) != 0) {
            str2 = pinnedAgent.sub;
        }
        if ((i & 4) != 0) {
            function2 = pinnedAgent.face;
        }
        if ((i & 8) != 0) {
            function0 = pinnedAgent.onClick;
        }
        return pinnedAgent.copy(str, str2, function2, function0);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSub() {
        return this.sub;
    }

    public final Function2<Composer, Integer, Unit> component3() {
        return this.face;
    }

    public final Function0<Unit> component4() {
        return this.onClick;
    }

    public final PinnedAgent copy(String name, String sub, Function2<? super Composer, ? super Integer, Unit> face, Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(sub, "sub");
        Intrinsics.checkNotNullParameter(face, "face");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        return new PinnedAgent(name, sub, face, onClick);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PinnedAgent)) {
            return false;
        }
        PinnedAgent pinnedAgent = (PinnedAgent) other;
        return Intrinsics.areEqual(this.name, pinnedAgent.name) && Intrinsics.areEqual(this.sub, pinnedAgent.sub) && Intrinsics.areEqual(this.face, pinnedAgent.face) && Intrinsics.areEqual(this.onClick, pinnedAgent.onClick);
    }

    public int hashCode() {
        return (((((this.name.hashCode() * 31) + this.sub.hashCode()) * 31) + this.face.hashCode()) * 31) + this.onClick.hashCode();
    }

    public String toString() {
        return "PinnedAgent(name=" + this.name + ", sub=" + this.sub + ", face=" + this.face + ", onClick=" + this.onClick + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PinnedAgent(String name, String sub, Function2<? super Composer, ? super Integer, Unit> face, Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(sub, "sub");
        Intrinsics.checkNotNullParameter(face, "face");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.name = name;
        this.sub = sub;
        this.face = face;
        this.onClick = onClick;
    }

    public final Function2<Composer, Integer, Unit> getFace() {
        return this.face;
    }

    public final String getName() {
        return this.name;
    }

    public final Function0<Unit> getOnClick() {
        return this.onClick;
    }

    public final String getSub() {
        return this.sub;
    }
}
