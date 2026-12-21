package com.openminis.app.share;

import androidx.autofill.HintConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShareHandoffPolicy.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\\\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u000728\b\u0002\u0010\n\u001a2\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\b0\u000bJ2\u0010\u0012\u001a\u00020\b2\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\b0\u000b2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0010H\u0002¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/share/ShareHandoffPolicy;", "", "<init>", "()V", "handOff", "Lcom/openminis/app/share/ShareHandoffPolicy$Outcome;", "primary", "Lkotlin/Function0;", "", "fallback", "onError", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "stage", "", "error", "report", "t", "Outcome", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShareHandoffPolicy {
    public static final int $stable = 0;
    public static final ShareHandoffPolicy INSTANCE = new ShareHandoffPolicy();

    private ShareHandoffPolicy() {
    }

    /* JADX INFO: compiled from: ShareHandoffPolicy.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/share/ShareHandoffPolicy$Outcome;", "", "<init>", "(Ljava/lang/String;I)V", "LAUNCHED", "LAUNCHED_VIA_FALLBACK", "FAILED", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Outcome {
        LAUNCHED,
        LAUNCHED_VIA_FALLBACK,
        FAILED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Outcome> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Outcome handOff$default(ShareHandoffPolicy shareHandoffPolicy, Function0 function0, Function0 function1, Function2 function2, int i, Object obj) {
        if ((i & 4) != 0) {
            function2 = new Function2() { // from class: com.openminis.app.share.ShareHandoffPolicy$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ShareHandoffPolicy.handOff$lambda$0((String) obj2, (Throwable) obj3);
                }
            };
        }
        return shareHandoffPolicy.handOff(function0, function1, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handOff$lambda$0(String str, Throwable th) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(th, "<unused var>");
        return Unit.INSTANCE;
    }

    public final Outcome handOff(Function0<Unit> primary, Function0<Unit> fallback, Function2<? super String, ? super Throwable, Unit> onError) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        Intrinsics.checkNotNullParameter(onError, "onError");
        try {
            primary.invoke();
            return Outcome.LAUNCHED;
        } catch (Throwable t) {
            report(onError, "primary", t);
            try {
                fallback.invoke();
                return Outcome.LAUNCHED_VIA_FALLBACK;
            } catch (Throwable t2) {
                report(onError, "fallback", t2);
                return Outcome.FAILED;
            }
        }
    }

    private final void report(Function2<? super String, ? super Throwable, Unit> onError, String stage, Throwable t) {
        try {
            onError.invoke(stage, t);
        } catch (Throwable th) {
        }
    }
}
