package com.openminis.app.diagnostics;

import com.openminis.app.data.model.VoiceRole;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: JankDiagStats.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000\u001a%\u0010\u0003\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0000¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"jankScreenLabel", "", "route", "jankStackLine", "stack", "", "Ljava/lang/StackTraceElement;", "depth", "", "([Ljava/lang/StackTraceElement;I)Ljava/lang/String;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class JankDiagStatsKt {
    public static final String jankScreenLabel(String route) {
        String str = route;
        return str == null || StringsKt.isBlank(str) ? VoiceRole.NONE : StringsKt.take(StringsKt.substringBefore$default(StringsKt.substringBefore$default(route, "/{", (String) null, 2, (Object) null), "?", (String) null, 2, (Object) null), 40);
    }

    public static /* synthetic */ String jankStackLine$default(StackTraceElement[] stackTraceElementArr, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 18;
        }
        return jankStackLine(stackTraceElementArr, i);
    }

    public static final String jankStackLine(StackTraceElement[] stack, int depth) {
        Intrinsics.checkNotNullParameter(stack, "stack");
        return CollectionsKt.joinToString$default(ArraysKt.take(stack, depth), " <- ", null, null, 0, null, new Function1() { // from class: com.openminis.app.diagnostics.JankDiagStatsKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return JankDiagStatsKt.jankStackLine$lambda$0((StackTraceElement) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence jankStackLine$lambda$0(StackTraceElement it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String className = it.getClassName();
        Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
        return StringsKt.substringAfterLast$default(className, '.', (String) null, 2, (Object) null) + "." + it.getMethodName() + ":" + it.getLineNumber();
    }
}
