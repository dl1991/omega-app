package com.openminis.app.notification;

import androidx.autofill.HintConstants;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.openminis.app.scheduled.ScheduledTaskMarker;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: ScheduledRunNotification.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007JE\u0010\t\u001a\u0004\u0018\u00010\u000723\u0010\n\u001a/\b\u0001\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bH\u0086@¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/notification/ScheduledRunNotification;", "", "<init>", "()V", "MAX_SCAN_ROWS", "", "tag", "", "taskId", "taskIdOpeningTurn", "rowAt", "Lkotlin/Function2;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "offset", "Lkotlin/coroutines/Continuation;", "Lcom/openminis/app/data/db/MessageHeadRow;", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "taskIdIn", "partsJson", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScheduledRunNotification {
    public static final int $stable = 0;
    public static final ScheduledRunNotification INSTANCE = new ScheduledRunNotification();
    public static final int MAX_SCAN_ROWS = 64;

    /* JADX INFO: renamed from: com.openminis.app.notification.ScheduledRunNotification$taskIdOpeningTurn$1, reason: invalid class name */
    /* JADX INFO: compiled from: ScheduledRunNotification.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.notification.ScheduledRunNotification", f = "ScheduledRunNotification.kt", i = {0, 0, 0}, l = {41}, m = "taskIdOpeningTurn", n = {"this", "rowAt", "offset"}, s = {"L$0", "L$1", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScheduledRunNotification.this.taskIdOpeningTurn(null, this);
        }
    }

    private ScheduledRunNotification() {
    }

    public final String tag(String taskId) {
        if (taskId == null) {
            return null;
        }
        String it = "job-" + taskId;
        return it;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004c  */
    /* JADX WARN: Code duplicated, block: B:18:0x005f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0060  */
    /* JADX WARN: Code duplicated, block: B:23:0x006b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0077  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0060 -> B:20:0x0066). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object taskIdOpeningTurn(kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super kotlin.coroutines.Continuation<? super com.openminis.app.data.db.MessageHeadRow>, ? extends java.lang.Object> r11, kotlin.coroutines.Continuation<? super java.lang.String> r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.openminis.app.notification.ScheduledRunNotification.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r12
            com.openminis.app.notification.ScheduledRunNotification$taskIdOpeningTurn$1 r0 = (com.openminis.app.notification.ScheduledRunNotification.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r1 = r0.label
            int r1 = r1 - r2
            r0.label = r1
            goto L19
        L14:
            com.openminis.app.notification.ScheduledRunNotification$taskIdOpeningTurn$1 r0 = new com.openminis.app.notification.ScheduledRunNotification$taskIdOpeningTurn$1
            r0.<init>(r12)
        L19:
            java.lang.Object r1 = r0.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r0.label
            r4 = 0
            switch(r3) {
                case 0: goto L3f;
                case 1: goto L2d;
                default: goto L25;
            }
        L25:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L2d:
            int r11 = r0.I$0
            java.lang.Object r3 = r0.L$1
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            java.lang.Object r5 = r0.L$0
            com.openminis.app.notification.ScheduledRunNotification r5 = (com.openminis.app.notification.ScheduledRunNotification) r5
            kotlin.ResultKt.throwOnFailure(r1)
            r6 = r5
            r5 = r3
            r3 = r2
            r2 = r1
            goto L66
        L3f:
            kotlin.ResultKt.throwOnFailure(r1)
            r3 = r10
            r5 = 0
            r9 = r3
            r3 = r11
            r11 = r5
            r5 = r9
        L48:
            r6 = 64
            if (r11 >= r6) goto L93
            java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r11)
            r0.L$0 = r5
            r0.L$1 = r3
            r0.I$0 = r11
            r7 = 1
            r0.label = r7
            java.lang.Object r6 = r3.invoke(r6, r0)
            if (r6 != r2) goto L60
            return r2
        L60:
            r9 = r2
            r2 = r1
            r1 = r6
            r6 = r5
            r5 = r3
            r3 = r9
        L66:
            com.openminis.app.data.db.MessageHeadRow r1 = (com.openminis.app.data.db.MessageHeadRow) r1
            if (r1 != 0) goto L6b
            return r4
        L6b:
            java.lang.String r7 = r1.getRole()
            java.lang.String r8 = "user"
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r8)
            if (r7 == 0) goto L8c
            com.openminis.app.data.repository.ChatRepository$Companion r7 = com.openminis.app.data.repository.ChatRepository.INSTANCE
            java.lang.String r8 = r1.getPartsJson()
            boolean r7 = r7.isTurnStartingUserParts$app_githubDebug(r8)
            if (r7 == 0) goto L8c
            java.lang.String r11 = r1.getPartsJson()
            java.lang.String r11 = r6.taskIdIn(r11)
            return r11
        L8c:
            int r11 = r11 + 1
            r1 = r2
            r2 = r3
            r3 = r5
            r5 = r6
            goto L48
        L93:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.notification.ScheduledRunNotification.taskIdOpeningTurn(kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String taskIdIn(String partsJson) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(partsJson, "partsJson");
        try {
            Result.Companion companion = Result.INSTANCE;
            ScheduledRunNotification scheduledRunNotification = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new JSONArray(partsJson));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        JSONArray arr = (JSONArray) objM13175constructorimpl;
        if (arr == null) {
            return null;
        }
        int length = arr.length();
        for (int i = 0; i < length; i++) {
            JSONObject o = arr.optJSONObject(i);
            if (o != null && Intrinsics.areEqual(o.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY), "text")) {
                String strOptString = o.optString("value", "");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String text = StringsKt.trim((CharSequence) strOptString).toString();
                ScheduledTaskMarker it = ScheduledTaskMarker.INSTANCE.parse(text);
                if (it != null) {
                    return it.getTaskId();
                }
            }
        }
        return null;
    }
}
