package com.mibot.core.agent;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.model.ChatModel;
import com.mibot.core.model.Part;
import com.mibot.core.observation.ObservationKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: IntentGate.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0002\u000f\u0010B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J&\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0086@¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/agent/IntentGate;", "", "judge", "Lcom/mibot/core/model/ChatModel;", "fallback", "<init>", "(Lcom/mibot/core/model/ChatModel;Lcom/mibot/core/model/ChatModel;)V", "assess", "Lcom/mibot/core/agent/IntentGate$Intent;", MainScreenWatch.KEY_TASK, "", "priorTurns", "", "Lcom/mibot/core/agent/Turn;", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Intent", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IntentGate {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final ChatModel fallback;
    private final ChatModel judge;

    /* JADX INFO: renamed from: com.mibot.core.agent.IntentGate$assess$1, reason: invalid class name */
    /* JADX INFO: compiled from: IntentGate.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.agent.IntentGate", f = "IntentGate.kt", i = {0}, l = {25}, m = "assess", n = {"messages"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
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
            return IntentGate.this.assess(null, null, this);
        }
    }

    /* JADX INFO: compiled from: IntentGate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/agent/IntentGate$Intent;", "", "<init>", "(Ljava/lang/String;I)V", "Discuss", "Read", "Act", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Intent {
        Discuss,
        Read,
        Act;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Intent> getEntries() {
            return $ENTRIES;
        }
    }

    public IntentGate(ChatModel judge, ChatModel fallback) {
        Intrinsics.checkNotNullParameter(judge, "judge");
        this.judge = judge;
        this.fallback = fallback;
    }

    public /* synthetic */ IntentGate(ChatModel chatModel, ChatModel chatModel2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(chatModel, (i & 2) != 0 ? null : chatModel2);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0113  */
    /* JADX WARN: Code duplicated, block: B:45:0x0132 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x0133  */
    /* JADX WARN: Code duplicated, block: B:50:0x0158 A[Catch: Exception -> 0x018d, CancellationException -> 0x0191, TryCatch #6 {CancellationException -> 0x0191, Exception -> 0x018d, blocks: (B:47:0x0139, B:48:0x0152, B:50:0x0158, B:52:0x0160, B:53:0x0164), top: B:69:0x0139 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0199 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x0160 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0152 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0133 -> B:69:0x0139). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0195 -> B:62:0x0197). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object assess(java.lang.String r28, java.util.List<com.mibot.core.agent.Turn> r29, kotlin.coroutines.Continuation<? super com.mibot.core.agent.IntentGate.Intent> r30) {
        /*
            Method dump skipped, instruction units count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.agent.IntentGate.assess(java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence assess$lambda$0(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence assess$lambda$2(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: compiled from: IntentGate.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/agent/IntentGate$Companion;", "", "<init>", "()V", "parse", "Lcom/mibot/core/agent/IntentGate$Intent;", "raw", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final Intent parse(String raw) {
            Intrinsics.checkNotNullParameter(raw, "raw");
            String upperCase = StringsKt.trim((CharSequence) StringsKt.removeSuffix(StringsKt.removePrefix(StringsKt.trim((CharSequence) raw).toString(), (CharSequence) "`"), (CharSequence) "`")).toString().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            switch (upperCase.hashCode()) {
                case -1905598528:
                    if (upperCase.equals("DISCUSS")) {
                        return Intent.Discuss;
                    }
                    return null;
                case 64626:
                    if (upperCase.equals("ACT")) {
                        return Intent.Act;
                    }
                    return null;
                case 2511254:
                    if (upperCase.equals("READ")) {
                        return Intent.Read;
                    }
                    return null;
                default:
                    return null;
            }
        }
    }
}
