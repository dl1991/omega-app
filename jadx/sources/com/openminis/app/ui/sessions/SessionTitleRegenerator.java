package com.openminis.app.ui.sessions;

import android.content.Context;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.db.MessageEntity;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.sandbox.ContainerDns;
import com.openminis.app.ui.chat.TitleCandidates;
import com.openminis.app.ui.chat.TitlePromptLocaleKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: SessionTitleRegenerator.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes20.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000fJ(\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010\u0012J\u0014\u0010\u0013\u001a\u0004\u0018\u00010\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\rH\u0002J\u0010\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\rH\u0002J\u001e\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00182\u0006\u0010\u0019\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/ui/sessions/SessionTitleRegenerator;", "", "chatRepository", "Lcom/openminis/app/data/repository/ChatRepository;", "providerRepository", "Lcom/openminis/app/data/repository/ProviderRepository;", "context", "Landroid/content/Context;", "<init>", "(Lcom/openminis/app/data/repository/ChatRepository;Lcom/openminis/app/data/repository/ProviderRepository;Landroid/content/Context;)V", "regenerate", "", "id", "", "origin", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applyFallbackTitle", "firstUserRaw", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fallbackTitleFrom", "raw", "extractText", "partsJson", "parseTitleResponse", "Lkotlin/Pair;", "text", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SessionTitleRegenerator {

    @Deprecated
    public static final String NEW_CHAT_TITLE = "New Chat";

    @Deprecated
    public static final String TAG = "SessionListVM";
    private final ChatRepository chatRepository;
    private final Context context;
    private final ProviderRepository providerRepository;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.ui.sessions.SessionTitleRegenerator$applyFallbackTitle$1, reason: invalid class name */
    /* JADX INFO: compiled from: SessionTitleRegenerator.kt */
    @Metadata(k = ContainerDns.RESOLVER_MAX_SERVERS, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.sessions.SessionTitleRegenerator", f = "SessionTitleRegenerator.kt", i = {0, 0, 0, 0, 1, 1, 1}, l = {180, 197}, m = "applyFallbackTitle", n = {"this", "id", "firstUserRaw", "origin", "id", "origin", "cleaned"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SessionTitleRegenerator.this.applyFallbackTitle(null, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.sessions.SessionTitleRegenerator$regenerate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SessionTitleRegenerator.kt */
    @Metadata(k = ContainerDns.RESOLVER_MAX_SERVERS, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.sessions.SessionTitleRegenerator", f = "SessionTitleRegenerator.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {53, 54, 100, 168}, m = "regenerate", n = {"this", "id", "origin", "startedAt", "this", "id", "origin", "session", "startedAt", "this", "id", "origin", "firstUserRaw", "startedAt"}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0"})
    static final class C00581 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C00581(Continuation<? super C00581> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SessionTitleRegenerator.this.regenerate(null, null, (Continuation) this);
        }
    }

    public SessionTitleRegenerator(ChatRepository chatRepository, ProviderRepository providerRepository, Context context) {
        Intrinsics.checkNotNullParameter(chatRepository, "chatRepository");
        Intrinsics.checkNotNullParameter(providerRepository, "providerRepository");
        Intrinsics.checkNotNullParameter(context, "context");
        this.chatRepository = chatRepository;
        this.providerRepository = providerRepository;
        this.context = context;
    }

    /* JADX INFO: compiled from: SessionTitleRegenerator.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/ui/sessions/SessionTitleRegenerator$Companion;", "", "<init>", "()V", "TAG", "", "NEW_CHAT_TITLE", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x02ed A[Catch: Exception -> 0x0262, TRY_ENTER, TryCatch #9 {Exception -> 0x0262, blocks: (B:84:0x024b, B:86:0x0253, B:98:0x02ba, B:104:0x02ed, B:109:0x0308, B:116:0x0321), top: B:257:0x024b }] */
    /* JADX WARN: Code duplicated, block: B:106:0x0301  */
    /* JADX WARN: Code duplicated, block: B:107:0x0304  */
    /* JADX WARN: Code duplicated, block: B:115:0x031d  */
    /* JADX WARN: Code duplicated, block: B:119:0x0328  */
    /* JADX WARN: Code duplicated, block: B:124:0x0335  */
    /* JADX WARN: Code duplicated, block: B:125:0x0337  */
    /* JADX WARN: Code duplicated, block: B:129:0x0342 A[Catch: Exception -> 0x0359, TryCatch #5 {Exception -> 0x0359, blocks: (B:127:0x033a, B:129:0x0342, B:131:0x0350), top: B:249:0x033a }] */
    /* JADX WARN: Code duplicated, block: B:136:0x0370  */
    /* JADX WARN: Code duplicated, block: B:141:0x037d  */
    /* JADX WARN: Code duplicated, block: B:147:0x0388  */
    /* JADX WARN: Code duplicated, block: B:153:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:159:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:160:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:169:0x042c  */
    /* JADX WARN: Code duplicated, block: B:170:0x042e  */
    /* JADX WARN: Code duplicated, block: B:172:0x0431 A[Catch: Exception -> 0x040e, TRY_ENTER, TRY_LEAVE, TryCatch #11 {Exception -> 0x040e, blocks: (B:163:0x03f5, B:172:0x0431, B:178:0x0457), top: B:261:0x03f5 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x0452  */
    /* JADX WARN: Code duplicated, block: B:176:0x0454  */
    /* JADX WARN: Code duplicated, block: B:178:0x0457 A[Catch: Exception -> 0x040e, TRY_ENTER, TRY_LEAVE, TryCatch #11 {Exception -> 0x040e, blocks: (B:163:0x03f5, B:172:0x0431, B:178:0x0457), top: B:261:0x03f5 }] */
    /* JADX WARN: Code duplicated, block: B:186:0x04e6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:187:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:194:0x0508 A[Catch: Exception -> 0x054b, TRY_ENTER, TRY_LEAVE, TryCatch #13 {Exception -> 0x054b, blocks: (B:188:0x04ed, B:194:0x0508), top: B:265:0x04ed }] */
    /* JADX WARN: Code duplicated, block: B:215:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:232:0x067f  */
    /* JADX WARN: Code duplicated, block: B:233:0x0684  */
    /* JADX WARN: Code duplicated, block: B:237:0x06dd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:238:0x06de A[PHI: r15
      0x06de: PHI (r15v31 '$result' java.lang.Object) = (r15v27 '$result' java.lang.Object), (r15v0 '$result' java.lang.Object) binds: [B:236:0x06db, B:12:0x003b] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:249:0x033a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x03f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:263:0x0375 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:279:0x04fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:281:0x0239 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:285:0x0189 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:301:0x0308 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:303:0x02e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0116  */
    /* JADX WARN: Code duplicated, block: B:40:0x012e A[Catch: Exception -> 0x0644, TRY_ENTER, TRY_LEAVE, TryCatch #24 {Exception -> 0x0644, blocks: (B:33:0x0112, B:40:0x012e), top: B:287:0x0112 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0143 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x0144  */
    /* JADX WARN: Code duplicated, block: B:46:0x0154  */
    /* JADX WARN: Code duplicated, block: B:51:0x016f A[Catch: Exception -> 0x0627, TRY_ENTER, TryCatch #6 {Exception -> 0x0627, blocks: (B:44:0x014c, B:51:0x016f, B:52:0x0183), top: B:251:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:58:0x01a1 A[Catch: Exception -> 0x01b0, TRY_LEAVE, TryCatch #0 {Exception -> 0x01b0, blocks: (B:56:0x0199, B:58:0x01a1, B:70:0x01f1), top: B:239:0x0199 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:69:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:72:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:75:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:78:0x0206  */
    /* JADX WARN: Code duplicated, block: B:79:0x021e A[Catch: Exception -> 0x05d2, TryCatch #18 {Exception -> 0x05d2, blocks: (B:76:0x0200, B:79:0x021e, B:80:0x0233), top: B:275:0x0200 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0253 A[Catch: Exception -> 0x0262, TRY_LEAVE, TryCatch #9 {Exception -> 0x0262, blocks: (B:84:0x024b, B:86:0x0253, B:98:0x02ba, B:104:0x02ed, B:109:0x0308, B:116:0x0321), top: B:257:0x024b }] */
    /* JADX WARN: Code duplicated, block: B:88:0x025b  */
    /* JADX WARN: Code duplicated, block: B:98:0x02ba A[Catch: Exception -> 0x0262, LOOP:2: B:96:0x02b4->B:98:0x02ba, LOOP_END, TRY_ENTER, TRY_LEAVE, TryCatch #9 {Exception -> 0x0262, blocks: (B:84:0x024b, B:86:0x0253, B:98:0x02ba, B:104:0x02ed, B:109:0x0308, B:116:0x0321), top: B:257:0x024b }] */
    public final Object regenerate(String id, String str, Continuation<? super Boolean> continuation) {
        C00581 c00581;
        String id2;
        String origin;
        String firstUserRaw;
        String firstUserRaw2;
        int i;
        int i2;
        String origin2;
        SessionTitleRegenerator sessionTitleRegenerator;
        String firstUserRaw3;
        String id3;
        long startedAt;
        Object session;
        SessionTitleRegenerator sessionTitleRegenerator2;
        ChatSessionEntity session2;
        Object objLoadMessages;
        String id4;
        String origin3;
        long startedAt2;
        ChatSessionEntity session3;
        List messages;
        Collection destination$iv$iv;
        List userMessages;
        MessageEntity it;
        String strExtractText;
        String userText;
        int $i$f$filter;
        Collection destination$iv$iv2;
        Object obj;
        Collection destination$iv$iv3;
        Collection destination$iv$iv4;
        List assistantTexts;
        String str2;
        String str3;
        String firstAssistantText;
        boolean hasMultipleUserTurns;
        MessageEntity it2;
        String strExtractText2;
        String lastUserText;
        int i3;
        String str4;
        String strTake;
        String lastAssistantText;
        StringBuilder $this$regenerate_u24lambda_u246;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        String id5;
        long startedAt3;
        String origin4;
        String id6;
        boolean z5;
        String message;
        String strTake2;
        SessionTitleRegenerator sessionTitleRegenerator3;
        String firstUserRaw4;
        Boolean written;
        if (continuation instanceof C00581) {
            c00581 = (C00581) continuation;
            if ((c00581.label & Integer.MIN_VALUE) != 0) {
                c00581.label -= Integer.MIN_VALUE;
            } else {
                c00581 = new C00581(continuation);
            }
        } else {
            c00581 = new C00581(continuation);
        }
        Object $result = c00581.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String str5 = "TitleGen";
        switch (c00581.label) {
            case 0:
                id2 = " session=";
                ResultKt.throwOnFailure($result);
                origin = str;
                long startedAt4 = System.currentTimeMillis();
                firstUserRaw = null;
                try {
                    ChatRepository chatRepository = this.chatRepository;
                    c00581.L$0 = this;
                    c00581.L$1 = id;
                    c00581.L$2 = origin;
                    c00581.J$0 = startedAt4;
                    c00581.label = 1;
                    session = chatRepository.getSession(id, c00581);
                    if (session == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    sessionTitleRegenerator2 = this;
                    id3 = id;
                    startedAt = startedAt4;
                    try {
                        session2 = (ChatSessionEntity) session;
                        if (session2 == null) {
                            try {
                                return Boxing.boxBoolean(false);
                            } catch (Exception e) {
                                e = e;
                                sessionTitleRegenerator = sessionTitleRegenerator2;
                                firstUserRaw2 = "TitleGen";
                                firstUserRaw3 = firstUserRaw;
                                coroutine_suspended = coroutine_suspended;
                                id2 = id2;
                                i = 200;
                                i2 = 8;
                                origin2 = null;
                            }
                        } else {
                            ChatRepository chatRepository2 = sessionTitleRegenerator2.chatRepository;
                            c00581.L$0 = sessionTitleRegenerator2;
                            c00581.L$1 = id3;
                            c00581.L$2 = origin;
                            c00581.L$3 = session2;
                            c00581.J$0 = startedAt;
                            c00581.label = 2;
                            objLoadMessages = chatRepository2.loadMessages(id3, c00581);
                            if (objLoadMessages == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            id4 = id3;
                            origin3 = origin;
                            sessionTitleRegenerator = sessionTitleRegenerator2;
                            startedAt2 = startedAt;
                            session3 = session2;
                            try {
                                messages = (List) objLoadMessages;
                                if (!messages.isEmpty()) {
                                    List $this$filterTo$iv$iv = messages;
                                    Collection destination$iv$iv5 = new ArrayList();
                                    destination$iv$iv = destination$iv$iv5;
                                    for (Object element$iv$iv : $this$filterTo$iv$iv) {
                                        try {
                                            firstUserRaw2 = str5;
                                            try {
                                                if (Intrinsics.areEqual(((MessageEntity) element$iv$iv).getRole(), "user")) {
                                                    Collection destination$iv$iv6 = destination$iv$iv;
                                                    destination$iv$iv6.add(element$iv$iv);
                                                    destination$iv$iv = destination$iv$iv6;
                                                }
                                                str5 = firstUserRaw2;
                                            } catch (Exception e2) {
                                                e = e2;
                                                sessionTitleRegenerator = sessionTitleRegenerator;
                                                startedAt = startedAt2;
                                                firstUserRaw3 = firstUserRaw;
                                                origin = origin3;
                                                coroutine_suspended = coroutine_suspended;
                                                id2 = id2;
                                                firstUserRaw2 = firstUserRaw2;
                                                i2 = 8;
                                                origin2 = null;
                                                id3 = id4;
                                                i = 200;
                                            }
                                        } catch (Exception e3) {
                                            e = e3;
                                            sessionTitleRegenerator = sessionTitleRegenerator;
                                            startedAt = startedAt2;
                                            firstUserRaw3 = firstUserRaw;
                                            origin = origin3;
                                            coroutine_suspended = coroutine_suspended;
                                            id2 = id2;
                                            firstUserRaw2 = str5;
                                            i2 = 8;
                                            origin2 = null;
                                            id3 = id4;
                                            i = 200;
                                        }
                                        break;
                                    }
                                    firstUserRaw2 = str5;
                                    try {
                                        userMessages = (List) destination$iv$iv;
                                        it = (MessageEntity) CollectionsKt.firstOrNull(userMessages);
                                        if (it != null) {
                                            strExtractText = sessionTitleRegenerator.extractText(it.getPartsJson());
                                        } else {
                                            strExtractText = null;
                                        }
                                        firstUserRaw3 = strExtractText;
                                        if (firstUserRaw3 != null) {
                                            try {
                                                userText = StringsKt.take(firstUserRaw3, 200);
                                                if (userText != null) {
                                                    List $this$filterTo$iv$iv2 = messages;
                                                    $i$f$filter = 0;
                                                    destination$iv$iv2 = new ArrayList();
                                                    for (Object element$iv$iv2 : $this$filterTo$iv$iv2) {
                                                        try {
                                                            int $i$f$filter2 = $i$f$filter;
                                                            obj = coroutine_suspended;
                                                            try {
                                                                if (Intrinsics.areEqual(((MessageEntity) element$iv$iv2).getRole(), "assistant")) {
                                                                    Collection destination$iv$iv7 = destination$iv$iv2;
                                                                    destination$iv$iv7.add(element$iv$iv2);
                                                                    destination$iv$iv2 = destination$iv$iv7;
                                                                }
                                                                coroutine_suspended = obj;
                                                                $i$f$filter = $i$f$filter2;
                                                            } catch (Exception e4) {
                                                                e = e4;
                                                                sessionTitleRegenerator = sessionTitleRegenerator;
                                                                startedAt = startedAt2;
                                                                firstUserRaw3 = firstUserRaw3;
                                                                origin = origin3;
                                                                id2 = id2;
                                                                firstUserRaw2 = firstUserRaw2;
                                                                coroutine_suspended = obj;
                                                                i2 = 8;
                                                                origin2 = null;
                                                                id3 = id4;
                                                                i = 200;
                                                            }
                                                        } catch (Exception e5) {
                                                            e = e5;
                                                            sessionTitleRegenerator = sessionTitleRegenerator;
                                                            startedAt = startedAt2;
                                                            firstUserRaw3 = firstUserRaw3;
                                                            origin = origin3;
                                                            id2 = id2;
                                                            firstUserRaw2 = firstUserRaw2;
                                                            coroutine_suspended = coroutine_suspended;
                                                            i2 = 8;
                                                            origin2 = null;
                                                            id3 = id4;
                                                            i = 200;
                                                        }
                                                        break;
                                                    }
                                                    obj = coroutine_suspended;
                                                    try {
                                                        Iterable $this$map$iv = (List) destination$iv$iv2;
                                                        destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                                                        for (Object item$iv$iv : $this$map$iv) {
                                                            destination$iv$iv3.add(sessionTitleRegenerator.extractText(((MessageEntity) item$iv$iv).getPartsJson()));
                                                        }
                                                        Iterable $this$filterTo$iv$iv3 = (List) destination$iv$iv3;
                                                        destination$iv$iv4 = new ArrayList();
                                                        for (Object element$iv$iv3 : $this$filterTo$iv$iv3) {
                                                            if (StringsKt.isBlank((String) element$iv$iv3)) {
                                                                z5 = false;
                                                            } else {
                                                                z5 = true;
                                                            }
                                                            if (z5) {
                                                                destination$iv$iv4.add(element$iv$iv3);
                                                            }
                                                        }
                                                        assistantTexts = (List) destination$iv$iv4;
                                                        str2 = (String) CollectionsKt.firstOrNull(assistantTexts);
                                                        if (str2 != null) {
                                                            str3 = "";
                                                            firstAssistantText = StringsKt.take(str2, 200);
                                                            if (firstAssistantText == null) {
                                                            }
                                                            if (userMessages.size() > 1) {
                                                                hasMultipleUserTurns = true;
                                                            } else {
                                                                hasMultipleUserTurns = false;
                                                            }
                                                            if (!hasMultipleUserTurns) {
                                                                String strTake3 = str3;
                                                                lastUserText = strTake3;
                                                                if (hasMultipleUserTurns) {
                                                                    str4 = (String) CollectionsKt.lastOrNull(assistantTexts);
                                                                    if (str4 != null) {
                                                                        i3 = 200;
                                                                        strTake = StringsKt.take(str4, 200);
                                                                        if (strTake == null) {
                                                                        }
                                                                    } else {
                                                                        i3 = 200;
                                                                    }
                                                                    strTake = str3;
                                                                } else {
                                                                    strTake = str3;
                                                                }
                                                                lastAssistantText = strTake;
                                                                $this$regenerate_u24lambda_u246 = new StringBuilder();
                                                                firstUserRaw3 = firstUserRaw3;
                                                                $this$regenerate_u24lambda_u246.append("Based on the following conversation, generate a short title (max 6 words) that captures the topic. ");
                                                                $this$regenerate_u24lambda_u246.append("Also pick a task category from: code, writing, research, analysis, creative, chat, math, translation, health, finance, travel, education, design, productivity, support, other.\n\n");
                                                                $this$regenerate_u24lambda_u246.append("You MUST respond with valid JSON only. Example:\n");
                                                                $this$regenerate_u24lambda_u246.append("{\"title\": \"Debug Login Page Issue\", \"category\": \"code\"}\n\n");
                                                                $this$regenerate_u24lambda_u246.append("User: " + userText + "\n");
                                                                if (firstAssistantText.length() > 0) {
                                                                    z = true;
                                                                } else {
                                                                    z = false;
                                                                }
                                                                if (z) {
                                                                    $this$regenerate_u24lambda_u246.append("Assistant: " + firstAssistantText + "\n");
                                                                }
                                                                if (lastUserText.length() > 0) {
                                                                    z2 = true;
                                                                } else {
                                                                    z2 = false;
                                                                }
                                                                if (z2) {
                                                                    $this$regenerate_u24lambda_u246.append("User: " + lastUserText + "\n");
                                                                }
                                                                if (lastAssistantText.length() > 0) {
                                                                    z3 = true;
                                                                } else {
                                                                    z3 = false;
                                                                }
                                                                if (z3) {
                                                                    $this$regenerate_u24lambda_u246.append("Assistant: " + lastAssistantText + "\n");
                                                                }
                                                                z4 = true;
                                                                $this$regenerate_u24lambda_u246.append(TitlePromptLocaleKt.titleLanguageDirective$default((Locale) null, 1, (Object) null));
                                                                String prompt = $this$regenerate_u24lambda_u246.toString();
                                                                List candidates = TitleCandidates.INSTANCE.forSession(sessionTitleRegenerator.providerRepository, id4, TitleCandidates.PrimarySource.Companion.parse(session3.getModelBinding()), session3.getModelId());
                                                                TitleCandidates titleCandidates = TitleCandidates.INSTANCE;
                                                                SessionTitleRegenerator$regenerate$written$1 sessionTitleRegenerator$regenerate$written$1 = new SessionTitleRegenerator$regenerate$written$1(sessionTitleRegenerator, id4, origin3, prompt, startedAt2, null);
                                                                c00581.L$0 = sessionTitleRegenerator;
                                                                c00581.L$1 = id4;
                                                                c00581.L$2 = origin3;
                                                                c00581.L$3 = firstUserRaw3;
                                                                c00581.J$0 = startedAt2;
                                                                c00581.label = 3;
                                                                sessionTitleRegenerator = sessionTitleRegenerator;
                                                                id5 = id4;
                                                                startedAt3 = startedAt2;
                                                                id2 = id2;
                                                                origin4 = origin3;
                                                                coroutine_suspended = obj;
                                                                firstUserRaw3 = firstUserRaw3;
                                                                firstUserRaw2 = firstUserRaw2;
                                                                $result = TitleCandidates.walk$default(titleCandidates, candidates, origin3, 0, 0L, (Function1) null, sessionTitleRegenerator$regenerate$written$1, c00581, 28, (Object) null);
                                                                if ($result == coroutine_suspended) {
                                                                    return coroutine_suspended;
                                                                }
                                                                origin = origin4;
                                                                id6 = id5;
                                                                startedAt = startedAt3;
                                                                written = (Boolean) $result;
                                                                if (Intrinsics.areEqual(written, Boxing.boxBoolean(z4))) {
                                                                    return Boxing.boxBoolean(z4);
                                                                }
                                                                i2 = 8;
                                                                AppLogger.INSTANCE.warning(firstUserRaw2, "outcome=no-title origin=" + origin + id2 + StringsKt.take(id6, 8) + " reason=all-candidates-exhausted elapsedMs=" + (System.currentTimeMillis() - startedAt));
                                                                sessionTitleRegenerator3 = sessionTitleRegenerator;
                                                                firstUserRaw4 = firstUserRaw3;
                                                                c00581.L$0 = null;
                                                                c00581.L$1 = null;
                                                                c00581.L$2 = null;
                                                                c00581.L$3 = null;
                                                                c00581.label = 4;
                                                                $result = sessionTitleRegenerator3.applyFallbackTitle(id6, firstUserRaw4, origin, c00581);
                                                                if ($result == coroutine_suspended) {
                                                                    return coroutine_suspended;
                                                                }
                                                                break;
                                                            } else {
                                                                try {
                                                                    it2 = (MessageEntity) CollectionsKt.lastOrNull(userMessages);
                                                                    if (it2 != null || (strExtractText2 = sessionTitleRegenerator.extractText(it2.getPartsJson())) == null || (strTake3 = StringsKt.take(strExtractText2, 200)) == null) {
                                                                        String strTake4 = str3;
                                                                    }
                                                                    lastUserText = strTake4;
                                                                    if (hasMultipleUserTurns) {
                                                                        try {
                                                                            str4 = (String) CollectionsKt.lastOrNull(assistantTexts);
                                                                            if (str4 != null) {
                                                                                i3 = 200;
                                                                                try {
                                                                                    strTake = StringsKt.take(str4, 200);
                                                                                    if (strTake == null) {
                                                                                    }
                                                                                } catch (Exception e6) {
                                                                                    e = e6;
                                                                                    sessionTitleRegenerator = sessionTitleRegenerator;
                                                                                    startedAt = startedAt2;
                                                                                    firstUserRaw3 = firstUserRaw3;
                                                                                    origin = origin3;
                                                                                    firstUserRaw2 = firstUserRaw2;
                                                                                    coroutine_suspended = obj;
                                                                                    i2 = 8;
                                                                                    origin2 = null;
                                                                                    id3 = id4;
                                                                                    i = i3;
                                                                                    id2 = id2;
                                                                                }
                                                                            } else {
                                                                                i3 = 200;
                                                                            }
                                                                            strTake = str3;
                                                                        } catch (Exception e7) {
                                                                            e = e7;
                                                                            i3 = 200;
                                                                        }
                                                                    } else {
                                                                        strTake = str3;
                                                                    }
                                                                    lastAssistantText = strTake;
                                                                    try {
                                                                        $this$regenerate_u24lambda_u246 = new StringBuilder();
                                                                        firstUserRaw3 = firstUserRaw3;
                                                                        try {
                                                                            $this$regenerate_u24lambda_u246.append("Based on the following conversation, generate a short title (max 6 words) that captures the topic. ");
                                                                            $this$regenerate_u24lambda_u246.append("Also pick a task category from: code, writing, research, analysis, creative, chat, math, translation, health, finance, travel, education, design, productivity, support, other.\n\n");
                                                                            $this$regenerate_u24lambda_u246.append("You MUST respond with valid JSON only. Example:\n");
                                                                            $this$regenerate_u24lambda_u246.append("{\"title\": \"Debug Login Page Issue\", \"category\": \"code\"}\n\n");
                                                                            $this$regenerate_u24lambda_u246.append("User: " + userText + "\n");
                                                                            if (firstAssistantText.length() > 0) {
                                                                                z = true;
                                                                            } else {
                                                                                z = false;
                                                                            }
                                                                            if (z) {
                                                                                try {
                                                                                    $this$regenerate_u24lambda_u246.append("Assistant: " + firstAssistantText + "\n");
                                                                                } catch (Exception e8) {
                                                                                    e = e8;
                                                                                    sessionTitleRegenerator = sessionTitleRegenerator;
                                                                                    startedAt = startedAt2;
                                                                                    origin = origin3;
                                                                                    id2 = id2;
                                                                                    firstUserRaw2 = firstUserRaw2;
                                                                                    coroutine_suspended = obj;
                                                                                    i2 = 8;
                                                                                    origin2 = null;
                                                                                    id3 = id4;
                                                                                    i = 200;
                                                                                }
                                                                            }
                                                                            if (lastUserText.length() > 0) {
                                                                                z2 = true;
                                                                            } else {
                                                                                z2 = false;
                                                                            }
                                                                            if (z2) {
                                                                                $this$regenerate_u24lambda_u246.append("User: " + lastUserText + "\n");
                                                                            }
                                                                            if (lastAssistantText.length() > 0) {
                                                                                z3 = true;
                                                                            } else {
                                                                                z3 = false;
                                                                            }
                                                                            if (z3) {
                                                                                $this$regenerate_u24lambda_u246.append("Assistant: " + lastAssistantText + "\n");
                                                                            }
                                                                            z4 = true;
                                                                            $this$regenerate_u24lambda_u246.append(TitlePromptLocaleKt.titleLanguageDirective$default((Locale) null, 1, (Object) null));
                                                                            String prompt2 = $this$regenerate_u24lambda_u246.toString();
                                                                            List candidates2 = TitleCandidates.INSTANCE.forSession(sessionTitleRegenerator.providerRepository, id4, TitleCandidates.PrimarySource.Companion.parse(session3.getModelBinding()), session3.getModelId());
                                                                            TitleCandidates titleCandidates2 = TitleCandidates.INSTANCE;
                                                                            SessionTitleRegenerator$regenerate$written$1 sessionTitleRegenerator$regenerate$written$2 = new SessionTitleRegenerator$regenerate$written$1(sessionTitleRegenerator, id4, origin3, prompt2, startedAt2, null);
                                                                            c00581.L$0 = sessionTitleRegenerator;
                                                                            c00581.L$1 = id4;
                                                                            c00581.L$2 = origin3;
                                                                            try {
                                                                                c00581.L$3 = firstUserRaw3;
                                                                                c00581.J$0 = startedAt2;
                                                                                c00581.label = 3;
                                                                                sessionTitleRegenerator = sessionTitleRegenerator;
                                                                                id5 = id4;
                                                                                startedAt3 = startedAt2;
                                                                                id2 = id2;
                                                                                origin4 = origin3;
                                                                                coroutine_suspended = obj;
                                                                                firstUserRaw3 = firstUserRaw3;
                                                                                firstUserRaw2 = firstUserRaw2;
                                                                                try {
                                                                                    $result = TitleCandidates.walk$default(titleCandidates2, candidates2, origin3, 0, 0L, (Function1) null, sessionTitleRegenerator$regenerate$written$2, c00581, 28, (Object) null);
                                                                                    if ($result == coroutine_suspended) {
                                                                                        return coroutine_suspended;
                                                                                    }
                                                                                    origin = origin4;
                                                                                    id6 = id5;
                                                                                    startedAt = startedAt3;
                                                                                    try {
                                                                                        written = (Boolean) $result;
                                                                                        if (Intrinsics.areEqual(written, Boxing.boxBoolean(z4))) {
                                                                                            try {
                                                                                                return Boxing.boxBoolean(z4);
                                                                                            } catch (Exception e9) {
                                                                                                e = e9;
                                                                                                id3 = id6;
                                                                                                i = 200;
                                                                                                i2 = 8;
                                                                                                origin2 = null;
                                                                                            }
                                                                                        } else {
                                                                                            i2 = 8;
                                                                                            try {
                                                                                                AppLogger.INSTANCE.warning(firstUserRaw2, "outcome=no-title origin=" + origin + id2 + StringsKt.take(id6, 8) + " reason=all-candidates-exhausted elapsedMs=" + (System.currentTimeMillis() - startedAt));
                                                                                                sessionTitleRegenerator3 = sessionTitleRegenerator;
                                                                                                firstUserRaw4 = firstUserRaw3;
                                                                                            } catch (Exception e10) {
                                                                                                e = e10;
                                                                                                id3 = id6;
                                                                                                i = 200;
                                                                                                origin2 = null;
                                                                                                AppLogger appLogger = AppLogger.INSTANCE;
                                                                                                String strTake5 = StringsKt.take(id3, i2);
                                                                                                String simpleName = e.getClass().getSimpleName();
                                                                                                message = e.getMessage();
                                                                                                if (message != null) {
                                                                                                    strTake2 = StringsKt.take(message, i);
                                                                                                } else {
                                                                                                    strTake2 = origin2;
                                                                                                }
                                                                                                appLogger.warning(firstUserRaw2, "outcome=exception origin=" + origin + id2 + strTake5 + " " + simpleName + ": " + strTake2 + " elapsedMs=" + (System.currentTimeMillis() - startedAt));
                                                                                                id6 = id3;
                                                                                                sessionTitleRegenerator3 = sessionTitleRegenerator;
                                                                                                firstUserRaw4 = firstUserRaw3;
                                                                                            }
                                                                                            c00581.L$0 = null;
                                                                                            c00581.L$1 = null;
                                                                                            c00581.L$2 = null;
                                                                                            c00581.L$3 = null;
                                                                                            c00581.label = 4;
                                                                                            $result = sessionTitleRegenerator3.applyFallbackTitle(id6, firstUserRaw4, origin, c00581);
                                                                                            if ($result == coroutine_suspended) {
                                                                                                return coroutine_suspended;
                                                                                            }
                                                                                        }
                                                                                    } catch (Exception e11) {
                                                                                        e = e11;
                                                                                        i2 = 8;
                                                                                        id3 = id6;
                                                                                        i = 200;
                                                                                        origin2 = null;
                                                                                    }
                                                                                } catch (Exception e12) {
                                                                                    e = e12;
                                                                                    i2 = 8;
                                                                                    origin = origin4;
                                                                                    id3 = id5;
                                                                                    startedAt = startedAt3;
                                                                                    i = 200;
                                                                                    origin2 = null;
                                                                                }
                                                                            } catch (Exception e13) {
                                                                                e = e13;
                                                                                firstUserRaw3 = firstUserRaw3;
                                                                                sessionTitleRegenerator = sessionTitleRegenerator;
                                                                                id2 = id2;
                                                                                firstUserRaw2 = firstUserRaw2;
                                                                                coroutine_suspended = obj;
                                                                                i2 = 8;
                                                                                origin = origin3;
                                                                                id3 = id4;
                                                                                startedAt = startedAt2;
                                                                                i = 200;
                                                                                origin2 = null;
                                                                            }
                                                                        } catch (Exception e14) {
                                                                            e = e14;
                                                                            sessionTitleRegenerator = sessionTitleRegenerator;
                                                                            id2 = id2;
                                                                            firstUserRaw2 = firstUserRaw2;
                                                                            coroutine_suspended = obj;
                                                                            i2 = 8;
                                                                            origin = origin3;
                                                                            id3 = id4;
                                                                            startedAt = startedAt2;
                                                                            i = 200;
                                                                            origin2 = null;
                                                                        }
                                                                    } catch (Exception e15) {
                                                                        e = e15;
                                                                        sessionTitleRegenerator = sessionTitleRegenerator;
                                                                        firstUserRaw3 = firstUserRaw3;
                                                                        id2 = id2;
                                                                        firstUserRaw2 = firstUserRaw2;
                                                                        coroutine_suspended = obj;
                                                                        i2 = 8;
                                                                        origin = origin3;
                                                                        id3 = id4;
                                                                        startedAt = startedAt2;
                                                                        i = 200;
                                                                        origin2 = null;
                                                                    }
                                                                } catch (Exception e16) {
                                                                    e = e16;
                                                                    sessionTitleRegenerator = sessionTitleRegenerator;
                                                                    startedAt = startedAt2;
                                                                    firstUserRaw3 = firstUserRaw3;
                                                                    origin = origin3;
                                                                    id2 = id2;
                                                                    firstUserRaw2 = firstUserRaw2;
                                                                    coroutine_suspended = obj;
                                                                    i2 = 8;
                                                                    origin2 = null;
                                                                    id3 = id4;
                                                                    i = 200;
                                                                }
                                                                break;
                                                            }
                                                            return $result;
                                                        }
                                                        str3 = "";
                                                        firstAssistantText = str3;
                                                        if (userMessages.size() > 1) {
                                                            hasMultipleUserTurns = true;
                                                        } else {
                                                            hasMultipleUserTurns = false;
                                                        }
                                                        if (!hasMultipleUserTurns) {
                                                            it2 = (MessageEntity) CollectionsKt.lastOrNull(userMessages);
                                                            if (it2 != null) {
                                                                String strTake6 = str3;
                                                            } else {
                                                                String strTake7 = str3;
                                                            }
                                                            lastUserText = strTake7;
                                                            if (hasMultipleUserTurns) {
                                                                str4 = (String) CollectionsKt.lastOrNull(assistantTexts);
                                                                if (str4 != null) {
                                                                    i3 = 200;
                                                                    strTake = StringsKt.take(str4, 200);
                                                                    if (strTake == null) {
                                                                    }
                                                                } else {
                                                                    i3 = 200;
                                                                }
                                                                strTake = str3;
                                                            } else {
                                                                strTake = str3;
                                                            }
                                                            lastAssistantText = strTake;
                                                            $this$regenerate_u24lambda_u246 = new StringBuilder();
                                                            firstUserRaw3 = firstUserRaw3;
                                                            $this$regenerate_u24lambda_u246.append("Based on the following conversation, generate a short title (max 6 words) that captures the topic. ");
                                                            $this$regenerate_u24lambda_u246.append("Also pick a task category from: code, writing, research, analysis, creative, chat, math, translation, health, finance, travel, education, design, productivity, support, other.\n\n");
                                                            $this$regenerate_u24lambda_u246.append("You MUST respond with valid JSON only. Example:\n");
                                                            $this$regenerate_u24lambda_u246.append("{\"title\": \"Debug Login Page Issue\", \"category\": \"code\"}\n\n");
                                                            $this$regenerate_u24lambda_u246.append("User: " + userText + "\n");
                                                            if (firstAssistantText.length() > 0) {
                                                                z = true;
                                                            } else {
                                                                z = false;
                                                            }
                                                            if (z) {
                                                                $this$regenerate_u24lambda_u246.append("Assistant: " + firstAssistantText + "\n");
                                                            }
                                                            if (lastUserText.length() > 0) {
                                                                z2 = true;
                                                            } else {
                                                                z2 = false;
                                                            }
                                                            if (z2) {
                                                                $this$regenerate_u24lambda_u246.append("User: " + lastUserText + "\n");
                                                            }
                                                            if (lastAssistantText.length() > 0) {
                                                                z3 = true;
                                                            } else {
                                                                z3 = false;
                                                            }
                                                            if (z3) {
                                                                $this$regenerate_u24lambda_u246.append("Assistant: " + lastAssistantText + "\n");
                                                            }
                                                            z4 = true;
                                                            $this$regenerate_u24lambda_u246.append(TitlePromptLocaleKt.titleLanguageDirective$default((Locale) null, 1, (Object) null));
                                                            String prompt3 = $this$regenerate_u24lambda_u246.toString();
                                                            List candidates3 = TitleCandidates.INSTANCE.forSession(sessionTitleRegenerator.providerRepository, id4, TitleCandidates.PrimarySource.Companion.parse(session3.getModelBinding()), session3.getModelId());
                                                            TitleCandidates titleCandidates3 = TitleCandidates.INSTANCE;
                                                            SessionTitleRegenerator$regenerate$written$1 sessionTitleRegenerator$regenerate$written$3 = new SessionTitleRegenerator$regenerate$written$1(sessionTitleRegenerator, id4, origin3, prompt3, startedAt2, null);
                                                            c00581.L$0 = sessionTitleRegenerator;
                                                            c00581.L$1 = id4;
                                                            c00581.L$2 = origin3;
                                                            c00581.L$3 = firstUserRaw3;
                                                            c00581.J$0 = startedAt2;
                                                            c00581.label = 3;
                                                            sessionTitleRegenerator = sessionTitleRegenerator;
                                                            id5 = id4;
                                                            startedAt3 = startedAt2;
                                                            id2 = id2;
                                                            origin4 = origin3;
                                                            coroutine_suspended = obj;
                                                            firstUserRaw3 = firstUserRaw3;
                                                            firstUserRaw2 = firstUserRaw2;
                                                            $result = TitleCandidates.walk$default(titleCandidates3, candidates3, origin3, 0, 0L, (Function1) null, sessionTitleRegenerator$regenerate$written$3, c00581, 28, (Object) null);
                                                            if ($result == coroutine_suspended) {
                                                                return coroutine_suspended;
                                                            }
                                                            origin = origin4;
                                                            id6 = id5;
                                                            startedAt = startedAt3;
                                                            written = (Boolean) $result;
                                                            if (Intrinsics.areEqual(written, Boxing.boxBoolean(z4))) {
                                                                return Boxing.boxBoolean(z4);
                                                            }
                                                            i2 = 8;
                                                            AppLogger.INSTANCE.warning(firstUserRaw2, "outcome=no-title origin=" + origin + id2 + StringsKt.take(id6, 8) + " reason=all-candidates-exhausted elapsedMs=" + (System.currentTimeMillis() - startedAt));
                                                            sessionTitleRegenerator3 = sessionTitleRegenerator;
                                                            firstUserRaw4 = firstUserRaw3;
                                                            c00581.L$0 = null;
                                                            c00581.L$1 = null;
                                                            c00581.L$2 = null;
                                                            c00581.L$3 = null;
                                                            c00581.label = 4;
                                                            $result = sessionTitleRegenerator3.applyFallbackTitle(id6, firstUserRaw4, origin, c00581);
                                                            if ($result == coroutine_suspended) {
                                                                return coroutine_suspended;
                                                            }
                                                        } else {
                                                            String strTake8 = str3;
                                                            lastUserText = strTake8;
                                                            if (hasMultipleUserTurns) {
                                                                str4 = (String) CollectionsKt.lastOrNull(assistantTexts);
                                                                if (str4 != null) {
                                                                    i3 = 200;
                                                                    strTake = StringsKt.take(str4, 200);
                                                                    if (strTake == null) {
                                                                    }
                                                                } else {
                                                                    i3 = 200;
                                                                }
                                                                strTake = str3;
                                                            } else {
                                                                strTake = str3;
                                                            }
                                                            lastAssistantText = strTake;
                                                            $this$regenerate_u24lambda_u246 = new StringBuilder();
                                                            firstUserRaw3 = firstUserRaw3;
                                                            $this$regenerate_u24lambda_u246.append("Based on the following conversation, generate a short title (max 6 words) that captures the topic. ");
                                                            $this$regenerate_u24lambda_u246.append("Also pick a task category from: code, writing, research, analysis, creative, chat, math, translation, health, finance, travel, education, design, productivity, support, other.\n\n");
                                                            $this$regenerate_u24lambda_u246.append("You MUST respond with valid JSON only. Example:\n");
                                                            $this$regenerate_u24lambda_u246.append("{\"title\": \"Debug Login Page Issue\", \"category\": \"code\"}\n\n");
                                                            $this$regenerate_u24lambda_u246.append("User: " + userText + "\n");
                                                            if (firstAssistantText.length() > 0) {
                                                                z = true;
                                                            } else {
                                                                z = false;
                                                            }
                                                            if (z) {
                                                                $this$regenerate_u24lambda_u246.append("Assistant: " + firstAssistantText + "\n");
                                                            }
                                                            if (lastUserText.length() > 0) {
                                                                z2 = true;
                                                            } else {
                                                                z2 = false;
                                                            }
                                                            if (z2) {
                                                                $this$regenerate_u24lambda_u246.append("User: " + lastUserText + "\n");
                                                            }
                                                            if (lastAssistantText.length() > 0) {
                                                                z3 = true;
                                                            } else {
                                                                z3 = false;
                                                            }
                                                            if (z3) {
                                                                $this$regenerate_u24lambda_u246.append("Assistant: " + lastAssistantText + "\n");
                                                            }
                                                            z4 = true;
                                                            $this$regenerate_u24lambda_u246.append(TitlePromptLocaleKt.titleLanguageDirective$default((Locale) null, 1, (Object) null));
                                                            String prompt4 = $this$regenerate_u24lambda_u246.toString();
                                                            List candidates4 = TitleCandidates.INSTANCE.forSession(sessionTitleRegenerator.providerRepository, id4, TitleCandidates.PrimarySource.Companion.parse(session3.getModelBinding()), session3.getModelId());
                                                            TitleCandidates titleCandidates4 = TitleCandidates.INSTANCE;
                                                            SessionTitleRegenerator$regenerate$written$1 sessionTitleRegenerator$regenerate$written$4 = new SessionTitleRegenerator$regenerate$written$1(sessionTitleRegenerator, id4, origin3, prompt4, startedAt2, null);
                                                            c00581.L$0 = sessionTitleRegenerator;
                                                            c00581.L$1 = id4;
                                                            c00581.L$2 = origin3;
                                                            c00581.L$3 = firstUserRaw3;
                                                            c00581.J$0 = startedAt2;
                                                            c00581.label = 3;
                                                            sessionTitleRegenerator = sessionTitleRegenerator;
                                                            id5 = id4;
                                                            startedAt3 = startedAt2;
                                                            id2 = id2;
                                                            origin4 = origin3;
                                                            coroutine_suspended = obj;
                                                            firstUserRaw3 = firstUserRaw3;
                                                            firstUserRaw2 = firstUserRaw2;
                                                            $result = TitleCandidates.walk$default(titleCandidates4, candidates4, origin3, 0, 0L, (Function1) null, sessionTitleRegenerator$regenerate$written$4, c00581, 28, (Object) null);
                                                            if ($result == coroutine_suspended) {
                                                                return coroutine_suspended;
                                                            }
                                                            origin = origin4;
                                                            id6 = id5;
                                                            startedAt = startedAt3;
                                                            written = (Boolean) $result;
                                                            if (Intrinsics.areEqual(written, Boxing.boxBoolean(z4))) {
                                                                return Boxing.boxBoolean(z4);
                                                            }
                                                            i2 = 8;
                                                            AppLogger.INSTANCE.warning(firstUserRaw2, "outcome=no-title origin=" + origin + id2 + StringsKt.take(id6, 8) + " reason=all-candidates-exhausted elapsedMs=" + (System.currentTimeMillis() - startedAt));
                                                            sessionTitleRegenerator3 = sessionTitleRegenerator;
                                                            firstUserRaw4 = firstUserRaw3;
                                                            c00581.L$0 = null;
                                                            c00581.L$1 = null;
                                                            c00581.L$2 = null;
                                                            c00581.L$3 = null;
                                                            c00581.label = 4;
                                                            $result = sessionTitleRegenerator3.applyFallbackTitle(id6, firstUserRaw4, origin, c00581);
                                                            if ($result == coroutine_suspended) {
                                                                return coroutine_suspended;
                                                            }
                                                        }
                                                    } catch (Exception e17) {
                                                        e = e17;
                                                        coroutine_suspended = obj;
                                                        i2 = 8;
                                                        origin = origin3;
                                                        id3 = id4;
                                                        startedAt = startedAt2;
                                                        i = 200;
                                                        origin2 = null;
                                                    }
                                                    return $result;
                                                }
                                                i = 200;
                                                i2 = 8;
                                                origin2 = null;
                                            } catch (Exception e18) {
                                                e = e18;
                                                coroutine_suspended = coroutine_suspended;
                                            }
                                        } else {
                                            i = 200;
                                            i2 = 8;
                                            origin2 = null;
                                        }
                                        try {
                                            return Boxing.boxBoolean(false);
                                        } catch (Exception e19) {
                                            e = e19;
                                            origin = origin3;
                                            id3 = id4;
                                            startedAt = startedAt2;
                                        }
                                    } catch (Exception e20) {
                                        e = e20;
                                        firstUserRaw2 = firstUserRaw2;
                                        i = 200;
                                        i2 = 8;
                                        String str6 = origin3;
                                        origin2 = null;
                                        firstUserRaw3 = firstUserRaw;
                                        origin = str6;
                                        id3 = id4;
                                        startedAt = startedAt2;
                                    }
                                    break;
                                } else {
                                    try {
                                        return Boxing.boxBoolean(false);
                                    } catch (Exception e21) {
                                        e = e21;
                                        sessionTitleRegenerator = sessionTitleRegenerator;
                                        startedAt = startedAt2;
                                        firstUserRaw2 = "TitleGen";
                                        firstUserRaw3 = firstUserRaw;
                                        origin = origin3;
                                        coroutine_suspended = coroutine_suspended;
                                        id2 = id2;
                                        i2 = 8;
                                        origin2 = null;
                                        id3 = id4;
                                        i = 200;
                                    }
                                }
                            } catch (Exception e22) {
                                e = e22;
                                firstUserRaw2 = str5;
                            }
                        }
                    } catch (Exception e23) {
                        e = e23;
                        firstUserRaw2 = "TitleGen";
                        coroutine_suspended = coroutine_suspended;
                        id2 = id2;
                        i = 200;
                        i2 = 8;
                        origin2 = null;
                        sessionTitleRegenerator = sessionTitleRegenerator2;
                        firstUserRaw3 = firstUserRaw;
                    }
                    AppLogger appLogger2 = AppLogger.INSTANCE;
                    String strTake9 = StringsKt.take(id3, i2);
                    String simpleName2 = e.getClass().getSimpleName();
                    message = e.getMessage();
                    if (message != null) {
                        strTake2 = StringsKt.take(message, i);
                    } else {
                        strTake2 = origin2;
                    }
                    appLogger2.warning(firstUserRaw2, "outcome=exception origin=" + origin + id2 + strTake9 + " " + simpleName2 + ": " + strTake2 + " elapsedMs=" + (System.currentTimeMillis() - startedAt));
                    id6 = id3;
                    sessionTitleRegenerator3 = sessionTitleRegenerator;
                    firstUserRaw4 = firstUserRaw3;
                    c00581.L$0 = null;
                    c00581.L$1 = null;
                    c00581.L$2 = null;
                    c00581.L$3 = null;
                    c00581.label = 4;
                    $result = sessionTitleRegenerator3.applyFallbackTitle(id6, firstUserRaw4, origin, c00581);
                    if ($result == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return $result;
                } catch (Exception e24) {
                    e = e24;
                    firstUserRaw2 = "TitleGen";
                    coroutine_suspended = coroutine_suspended;
                    id2 = id2;
                    i = 200;
                    i2 = 8;
                    origin2 = null;
                    sessionTitleRegenerator = this;
                    firstUserRaw3 = null;
                    id3 = id;
                    startedAt = startedAt4;
                }
                break;
            case 1:
                id2 = " session=";
                startedAt = c00581.J$0;
                String origin5 = (String) c00581.L$2;
                id3 = (String) c00581.L$1;
                SessionTitleRegenerator sessionTitleRegenerator4 = (SessionTitleRegenerator) c00581.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    session = $result;
                    firstUserRaw = null;
                    origin = origin5;
                    sessionTitleRegenerator2 = sessionTitleRegenerator4;
                    session2 = (ChatSessionEntity) session;
                    if (session2 == null) {
                        return Boxing.boxBoolean(false);
                    }
                    ChatRepository chatRepository3 = sessionTitleRegenerator2.chatRepository;
                    c00581.L$0 = sessionTitleRegenerator2;
                    c00581.L$1 = id3;
                    c00581.L$2 = origin;
                    c00581.L$3 = session2;
                    c00581.J$0 = startedAt;
                    c00581.label = 2;
                    objLoadMessages = chatRepository3.loadMessages(id3, c00581);
                    if (objLoadMessages == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    id4 = id3;
                    origin3 = origin;
                    sessionTitleRegenerator = sessionTitleRegenerator2;
                    startedAt2 = startedAt;
                    session3 = session2;
                    messages = (List) objLoadMessages;
                    if (!messages.isEmpty()) {
                        return Boxing.boxBoolean(false);
                    }
                    List $this$filterTo$iv$iv4 = messages;
                    Collection destination$iv$iv8 = new ArrayList();
                    destination$iv$iv = destination$iv$iv8;
                    while (r23.hasNext()) {
                        firstUserRaw2 = str5;
                        if (Intrinsics.areEqual(((MessageEntity) element$iv$iv).getRole(), "user")) {
                            Collection destination$iv$iv9 = destination$iv$iv;
                            destination$iv$iv9.add(element$iv$iv);
                            destination$iv$iv = destination$iv$iv9;
                        }
                        str5 = firstUserRaw2;
                        break;
                    }
                    firstUserRaw2 = str5;
                    userMessages = (List) destination$iv$iv;
                    it = (MessageEntity) CollectionsKt.firstOrNull(userMessages);
                    if (it != null) {
                        strExtractText = sessionTitleRegenerator.extractText(it.getPartsJson());
                        break;
                    } else {
                        strExtractText = null;
                    }
                    firstUserRaw3 = strExtractText;
                    if (firstUserRaw3 != null) {
                        userText = StringsKt.take(firstUserRaw3, 200);
                        if (userText != null) {
                            List $this$filterTo$iv$iv5 = messages;
                            $i$f$filter = 0;
                            destination$iv$iv2 = new ArrayList();
                            while (r22.hasNext()) {
                                int $i$f$filter3 = $i$f$filter;
                                obj = coroutine_suspended;
                                if (Intrinsics.areEqual(((MessageEntity) element$iv$iv2).getRole(), "assistant")) {
                                    Collection destination$iv$iv10 = destination$iv$iv2;
                                    destination$iv$iv10.add(element$iv$iv2);
                                    destination$iv$iv2 = destination$iv$iv10;
                                }
                                coroutine_suspended = obj;
                                $i$f$filter = $i$f$filter3;
                                break;
                            }
                            obj = coroutine_suspended;
                            Iterable $this$map$iv2 = (List) destination$iv$iv2;
                            destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                            while (r21.hasNext()) {
                                destination$iv$iv3.add(sessionTitleRegenerator.extractText(((MessageEntity) item$iv$iv).getPartsJson()));
                            }
                            Iterable $this$filterTo$iv$iv6 = (List) destination$iv$iv3;
                            destination$iv$iv4 = new ArrayList();
                            while (r22.hasNext()) {
                                if (StringsKt.isBlank((String) element$iv$iv3)) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (z5) {
                                    destination$iv$iv4.add(element$iv$iv3);
                                }
                            }
                            assistantTexts = (List) destination$iv$iv4;
                            str2 = (String) CollectionsKt.firstOrNull(assistantTexts);
                            if (str2 != null) {
                                str3 = "";
                                firstAssistantText = StringsKt.take(str2, 200);
                                if (firstAssistantText == null) {
                                }
                                if (userMessages.size() > 1) {
                                    hasMultipleUserTurns = true;
                                } else {
                                    hasMultipleUserTurns = false;
                                }
                                if (!hasMultipleUserTurns) {
                                    String strTake10 = str3;
                                    lastUserText = strTake10;
                                    if (hasMultipleUserTurns) {
                                        str4 = (String) CollectionsKt.lastOrNull(assistantTexts);
                                        if (str4 != null) {
                                            i3 = 200;
                                            strTake = StringsKt.take(str4, 200);
                                            if (strTake == null) {
                                            }
                                        } else {
                                            i3 = 200;
                                        }
                                        strTake = str3;
                                    } else {
                                        strTake = str3;
                                    }
                                    lastAssistantText = strTake;
                                    $this$regenerate_u24lambda_u246 = new StringBuilder();
                                    firstUserRaw3 = firstUserRaw3;
                                    $this$regenerate_u24lambda_u246.append("Based on the following conversation, generate a short title (max 6 words) that captures the topic. ");
                                    $this$regenerate_u24lambda_u246.append("Also pick a task category from: code, writing, research, analysis, creative, chat, math, translation, health, finance, travel, education, design, productivity, support, other.\n\n");
                                    $this$regenerate_u24lambda_u246.append("You MUST respond with valid JSON only. Example:\n");
                                    $this$regenerate_u24lambda_u246.append("{\"title\": \"Debug Login Page Issue\", \"category\": \"code\"}\n\n");
                                    $this$regenerate_u24lambda_u246.append("User: " + userText + "\n");
                                    if (firstAssistantText.length() > 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        $this$regenerate_u24lambda_u246.append("Assistant: " + firstAssistantText + "\n");
                                    }
                                    if (lastUserText.length() > 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z2) {
                                        $this$regenerate_u24lambda_u246.append("User: " + lastUserText + "\n");
                                    }
                                    if (lastAssistantText.length() > 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        $this$regenerate_u24lambda_u246.append("Assistant: " + lastAssistantText + "\n");
                                    }
                                    z4 = true;
                                    $this$regenerate_u24lambda_u246.append(TitlePromptLocaleKt.titleLanguageDirective$default((Locale) null, 1, (Object) null));
                                    String prompt5 = $this$regenerate_u24lambda_u246.toString();
                                    List candidates5 = TitleCandidates.INSTANCE.forSession(sessionTitleRegenerator.providerRepository, id4, TitleCandidates.PrimarySource.Companion.parse(session3.getModelBinding()), session3.getModelId());
                                    TitleCandidates titleCandidates5 = TitleCandidates.INSTANCE;
                                    SessionTitleRegenerator$regenerate$written$1 sessionTitleRegenerator$regenerate$written$5 = new SessionTitleRegenerator$regenerate$written$1(sessionTitleRegenerator, id4, origin3, prompt5, startedAt2, null);
                                    c00581.L$0 = sessionTitleRegenerator;
                                    c00581.L$1 = id4;
                                    c00581.L$2 = origin3;
                                    c00581.L$3 = firstUserRaw3;
                                    c00581.J$0 = startedAt2;
                                    c00581.label = 3;
                                    sessionTitleRegenerator = sessionTitleRegenerator;
                                    id5 = id4;
                                    startedAt3 = startedAt2;
                                    id2 = id2;
                                    origin4 = origin3;
                                    coroutine_suspended = obj;
                                    firstUserRaw3 = firstUserRaw3;
                                    firstUserRaw2 = firstUserRaw2;
                                    $result = TitleCandidates.walk$default(titleCandidates5, candidates5, origin3, 0, 0L, (Function1) null, sessionTitleRegenerator$regenerate$written$5, c00581, 28, (Object) null);
                                    if ($result == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    origin = origin4;
                                    id6 = id5;
                                    startedAt = startedAt3;
                                    written = (Boolean) $result;
                                    if (Intrinsics.areEqual(written, Boxing.boxBoolean(z4))) {
                                        return Boxing.boxBoolean(z4);
                                    }
                                    i2 = 8;
                                    AppLogger.INSTANCE.warning(firstUserRaw2, "outcome=no-title origin=" + origin + id2 + StringsKt.take(id6, 8) + " reason=all-candidates-exhausted elapsedMs=" + (System.currentTimeMillis() - startedAt));
                                    sessionTitleRegenerator3 = sessionTitleRegenerator;
                                    firstUserRaw4 = firstUserRaw3;
                                    c00581.L$0 = null;
                                    c00581.L$1 = null;
                                    c00581.L$2 = null;
                                    c00581.L$3 = null;
                                    c00581.label = 4;
                                    $result = sessionTitleRegenerator3.applyFallbackTitle(id6, firstUserRaw4, origin, c00581);
                                    if ($result == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    break;
                                } else {
                                    it2 = (MessageEntity) CollectionsKt.lastOrNull(userMessages);
                                    if (it2 != null) {
                                        String strTake11 = str3;
                                    } else {
                                        String strTake12 = str3;
                                    }
                                    lastUserText = strTake12;
                                    if (hasMultipleUserTurns) {
                                        str4 = (String) CollectionsKt.lastOrNull(assistantTexts);
                                        if (str4 != null) {
                                            i3 = 200;
                                            strTake = StringsKt.take(str4, 200);
                                            if (strTake == null) {
                                            }
                                        } else {
                                            i3 = 200;
                                        }
                                        strTake = str3;
                                    } else {
                                        strTake = str3;
                                    }
                                    lastAssistantText = strTake;
                                    $this$regenerate_u24lambda_u246 = new StringBuilder();
                                    firstUserRaw3 = firstUserRaw3;
                                    $this$regenerate_u24lambda_u246.append("Based on the following conversation, generate a short title (max 6 words) that captures the topic. ");
                                    $this$regenerate_u24lambda_u246.append("Also pick a task category from: code, writing, research, analysis, creative, chat, math, translation, health, finance, travel, education, design, productivity, support, other.\n\n");
                                    $this$regenerate_u24lambda_u246.append("You MUST respond with valid JSON only. Example:\n");
                                    $this$regenerate_u24lambda_u246.append("{\"title\": \"Debug Login Page Issue\", \"category\": \"code\"}\n\n");
                                    $this$regenerate_u24lambda_u246.append("User: " + userText + "\n");
                                    if (firstAssistantText.length() > 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        $this$regenerate_u24lambda_u246.append("Assistant: " + firstAssistantText + "\n");
                                    }
                                    if (lastUserText.length() > 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z2) {
                                        $this$regenerate_u24lambda_u246.append("User: " + lastUserText + "\n");
                                    }
                                    if (lastAssistantText.length() > 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        $this$regenerate_u24lambda_u246.append("Assistant: " + lastAssistantText + "\n");
                                    }
                                    z4 = true;
                                    $this$regenerate_u24lambda_u246.append(TitlePromptLocaleKt.titleLanguageDirective$default((Locale) null, 1, (Object) null));
                                    String prompt6 = $this$regenerate_u24lambda_u246.toString();
                                    List candidates6 = TitleCandidates.INSTANCE.forSession(sessionTitleRegenerator.providerRepository, id4, TitleCandidates.PrimarySource.Companion.parse(session3.getModelBinding()), session3.getModelId());
                                    TitleCandidates titleCandidates6 = TitleCandidates.INSTANCE;
                                    SessionTitleRegenerator$regenerate$written$1 sessionTitleRegenerator$regenerate$written$6 = new SessionTitleRegenerator$regenerate$written$1(sessionTitleRegenerator, id4, origin3, prompt6, startedAt2, null);
                                    c00581.L$0 = sessionTitleRegenerator;
                                    c00581.L$1 = id4;
                                    c00581.L$2 = origin3;
                                    c00581.L$3 = firstUserRaw3;
                                    c00581.J$0 = startedAt2;
                                    c00581.label = 3;
                                    sessionTitleRegenerator = sessionTitleRegenerator;
                                    id5 = id4;
                                    startedAt3 = startedAt2;
                                    id2 = id2;
                                    origin4 = origin3;
                                    coroutine_suspended = obj;
                                    firstUserRaw3 = firstUserRaw3;
                                    firstUserRaw2 = firstUserRaw2;
                                    $result = TitleCandidates.walk$default(titleCandidates6, candidates6, origin3, 0, 0L, (Function1) null, sessionTitleRegenerator$regenerate$written$6, c00581, 28, (Object) null);
                                    if ($result == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    origin = origin4;
                                    id6 = id5;
                                    startedAt = startedAt3;
                                    written = (Boolean) $result;
                                    if (Intrinsics.areEqual(written, Boxing.boxBoolean(z4))) {
                                        return Boxing.boxBoolean(z4);
                                    }
                                    i2 = 8;
                                    AppLogger.INSTANCE.warning(firstUserRaw2, "outcome=no-title origin=" + origin + id2 + StringsKt.take(id6, 8) + " reason=all-candidates-exhausted elapsedMs=" + (System.currentTimeMillis() - startedAt));
                                    sessionTitleRegenerator3 = sessionTitleRegenerator;
                                    firstUserRaw4 = firstUserRaw3;
                                    c00581.L$0 = null;
                                    c00581.L$1 = null;
                                    c00581.L$2 = null;
                                    c00581.L$3 = null;
                                    c00581.label = 4;
                                    $result = sessionTitleRegenerator3.applyFallbackTitle(id6, firstUserRaw4, origin, c00581);
                                    if ($result == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    break;
                                }
                                return $result;
                            }
                            str3 = "";
                            firstAssistantText = str3;
                            if (userMessages.size() > 1) {
                                hasMultipleUserTurns = true;
                            } else {
                                hasMultipleUserTurns = false;
                            }
                            if (!hasMultipleUserTurns) {
                                String strTake13 = str3;
                                lastUserText = strTake13;
                                if (hasMultipleUserTurns) {
                                    str4 = (String) CollectionsKt.lastOrNull(assistantTexts);
                                    if (str4 != null) {
                                        i3 = 200;
                                        strTake = StringsKt.take(str4, 200);
                                        if (strTake == null) {
                                        }
                                    } else {
                                        i3 = 200;
                                    }
                                    strTake = str3;
                                } else {
                                    strTake = str3;
                                }
                                lastAssistantText = strTake;
                                $this$regenerate_u24lambda_u246 = new StringBuilder();
                                firstUserRaw3 = firstUserRaw3;
                                $this$regenerate_u24lambda_u246.append("Based on the following conversation, generate a short title (max 6 words) that captures the topic. ");
                                $this$regenerate_u24lambda_u246.append("Also pick a task category from: code, writing, research, analysis, creative, chat, math, translation, health, finance, travel, education, design, productivity, support, other.\n\n");
                                $this$regenerate_u24lambda_u246.append("You MUST respond with valid JSON only. Example:\n");
                                $this$regenerate_u24lambda_u246.append("{\"title\": \"Debug Login Page Issue\", \"category\": \"code\"}\n\n");
                                $this$regenerate_u24lambda_u246.append("User: " + userText + "\n");
                                if (firstAssistantText.length() > 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    $this$regenerate_u24lambda_u246.append("Assistant: " + firstAssistantText + "\n");
                                }
                                if (lastUserText.length() > 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    $this$regenerate_u24lambda_u246.append("User: " + lastUserText + "\n");
                                }
                                if (lastAssistantText.length() > 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z3) {
                                    $this$regenerate_u24lambda_u246.append("Assistant: " + lastAssistantText + "\n");
                                }
                                z4 = true;
                                $this$regenerate_u24lambda_u246.append(TitlePromptLocaleKt.titleLanguageDirective$default((Locale) null, 1, (Object) null));
                                String prompt7 = $this$regenerate_u24lambda_u246.toString();
                                List candidates7 = TitleCandidates.INSTANCE.forSession(sessionTitleRegenerator.providerRepository, id4, TitleCandidates.PrimarySource.Companion.parse(session3.getModelBinding()), session3.getModelId());
                                TitleCandidates titleCandidates7 = TitleCandidates.INSTANCE;
                                SessionTitleRegenerator$regenerate$written$1 sessionTitleRegenerator$regenerate$written$7 = new SessionTitleRegenerator$regenerate$written$1(sessionTitleRegenerator, id4, origin3, prompt7, startedAt2, null);
                                c00581.L$0 = sessionTitleRegenerator;
                                c00581.L$1 = id4;
                                c00581.L$2 = origin3;
                                c00581.L$3 = firstUserRaw3;
                                c00581.J$0 = startedAt2;
                                c00581.label = 3;
                                sessionTitleRegenerator = sessionTitleRegenerator;
                                id5 = id4;
                                startedAt3 = startedAt2;
                                id2 = id2;
                                origin4 = origin3;
                                coroutine_suspended = obj;
                                firstUserRaw3 = firstUserRaw3;
                                firstUserRaw2 = firstUserRaw2;
                                $result = TitleCandidates.walk$default(titleCandidates7, candidates7, origin3, 0, 0L, (Function1) null, sessionTitleRegenerator$regenerate$written$7, c00581, 28, (Object) null);
                                if ($result == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                origin = origin4;
                                id6 = id5;
                                startedAt = startedAt3;
                                written = (Boolean) $result;
                                if (Intrinsics.areEqual(written, Boxing.boxBoolean(z4))) {
                                    return Boxing.boxBoolean(z4);
                                }
                                i2 = 8;
                                AppLogger.INSTANCE.warning(firstUserRaw2, "outcome=no-title origin=" + origin + id2 + StringsKt.take(id6, 8) + " reason=all-candidates-exhausted elapsedMs=" + (System.currentTimeMillis() - startedAt));
                                sessionTitleRegenerator3 = sessionTitleRegenerator;
                                firstUserRaw4 = firstUserRaw3;
                                c00581.L$0 = null;
                                c00581.L$1 = null;
                                c00581.L$2 = null;
                                c00581.L$3 = null;
                                c00581.label = 4;
                                $result = sessionTitleRegenerator3.applyFallbackTitle(id6, firstUserRaw4, origin, c00581);
                                if ($result == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                break;
                            } else {
                                it2 = (MessageEntity) CollectionsKt.lastOrNull(userMessages);
                                if (it2 != null) {
                                    String strTake14 = str3;
                                } else {
                                    String strTake15 = str3;
                                }
                                lastUserText = strTake15;
                                if (hasMultipleUserTurns) {
                                    str4 = (String) CollectionsKt.lastOrNull(assistantTexts);
                                    if (str4 != null) {
                                        i3 = 200;
                                        strTake = StringsKt.take(str4, 200);
                                        if (strTake == null) {
                                        }
                                    } else {
                                        i3 = 200;
                                    }
                                    strTake = str3;
                                } else {
                                    strTake = str3;
                                }
                                lastAssistantText = strTake;
                                $this$regenerate_u24lambda_u246 = new StringBuilder();
                                firstUserRaw3 = firstUserRaw3;
                                $this$regenerate_u24lambda_u246.append("Based on the following conversation, generate a short title (max 6 words) that captures the topic. ");
                                $this$regenerate_u24lambda_u246.append("Also pick a task category from: code, writing, research, analysis, creative, chat, math, translation, health, finance, travel, education, design, productivity, support, other.\n\n");
                                $this$regenerate_u24lambda_u246.append("You MUST respond with valid JSON only. Example:\n");
                                $this$regenerate_u24lambda_u246.append("{\"title\": \"Debug Login Page Issue\", \"category\": \"code\"}\n\n");
                                $this$regenerate_u24lambda_u246.append("User: " + userText + "\n");
                                if (firstAssistantText.length() > 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    $this$regenerate_u24lambda_u246.append("Assistant: " + firstAssistantText + "\n");
                                }
                                if (lastUserText.length() > 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    $this$regenerate_u24lambda_u246.append("User: " + lastUserText + "\n");
                                }
                                if (lastAssistantText.length() > 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z3) {
                                    $this$regenerate_u24lambda_u246.append("Assistant: " + lastAssistantText + "\n");
                                }
                                z4 = true;
                                $this$regenerate_u24lambda_u246.append(TitlePromptLocaleKt.titleLanguageDirective$default((Locale) null, 1, (Object) null));
                                String prompt8 = $this$regenerate_u24lambda_u246.toString();
                                List candidates8 = TitleCandidates.INSTANCE.forSession(sessionTitleRegenerator.providerRepository, id4, TitleCandidates.PrimarySource.Companion.parse(session3.getModelBinding()), session3.getModelId());
                                TitleCandidates titleCandidates8 = TitleCandidates.INSTANCE;
                                SessionTitleRegenerator$regenerate$written$1 sessionTitleRegenerator$regenerate$written$8 = new SessionTitleRegenerator$regenerate$written$1(sessionTitleRegenerator, id4, origin3, prompt8, startedAt2, null);
                                c00581.L$0 = sessionTitleRegenerator;
                                c00581.L$1 = id4;
                                c00581.L$2 = origin3;
                                c00581.L$3 = firstUserRaw3;
                                c00581.J$0 = startedAt2;
                                c00581.label = 3;
                                sessionTitleRegenerator = sessionTitleRegenerator;
                                id5 = id4;
                                startedAt3 = startedAt2;
                                id2 = id2;
                                origin4 = origin3;
                                coroutine_suspended = obj;
                                firstUserRaw3 = firstUserRaw3;
                                firstUserRaw2 = firstUserRaw2;
                                $result = TitleCandidates.walk$default(titleCandidates8, candidates8, origin3, 0, 0L, (Function1) null, sessionTitleRegenerator$regenerate$written$8, c00581, 28, (Object) null);
                                if ($result == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                origin = origin4;
                                id6 = id5;
                                startedAt = startedAt3;
                                written = (Boolean) $result;
                                if (Intrinsics.areEqual(written, Boxing.boxBoolean(z4))) {
                                    return Boxing.boxBoolean(z4);
                                }
                                i2 = 8;
                                AppLogger.INSTANCE.warning(firstUserRaw2, "outcome=no-title origin=" + origin + id2 + StringsKt.take(id6, 8) + " reason=all-candidates-exhausted elapsedMs=" + (System.currentTimeMillis() - startedAt));
                                sessionTitleRegenerator3 = sessionTitleRegenerator;
                                firstUserRaw4 = firstUserRaw3;
                                c00581.L$0 = null;
                                c00581.L$1 = null;
                                c00581.L$2 = null;
                                c00581.L$3 = null;
                                c00581.label = 4;
                                $result = sessionTitleRegenerator3.applyFallbackTitle(id6, firstUserRaw4, origin, c00581);
                                if ($result == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                break;
                            }
                            return $result;
                        }
                        i = 200;
                        i2 = 8;
                        origin2 = null;
                    } else {
                        i = 200;
                        i2 = 8;
                        origin2 = null;
                    }
                    return Boxing.boxBoolean(false);
                } catch (Exception e25) {
                    e = e25;
                    firstUserRaw3 = null;
                    origin = origin5;
                    firstUserRaw2 = "TitleGen";
                    sessionTitleRegenerator = sessionTitleRegenerator4;
                    coroutine_suspended = coroutine_suspended;
                    id2 = id2;
                    i = 200;
                    i2 = 8;
                    origin2 = null;
                }
                AppLogger appLogger3 = AppLogger.INSTANCE;
                String strTake16 = StringsKt.take(id3, i2);
                String simpleName3 = e.getClass().getSimpleName();
                message = e.getMessage();
                if (message != null) {
                    strTake2 = StringsKt.take(message, i);
                } else {
                    strTake2 = origin2;
                }
                appLogger3.warning(firstUserRaw2, "outcome=exception origin=" + origin + id2 + strTake16 + " " + simpleName3 + ": " + strTake2 + " elapsedMs=" + (System.currentTimeMillis() - startedAt));
                id6 = id3;
                sessionTitleRegenerator3 = sessionTitleRegenerator;
                firstUserRaw4 = firstUserRaw3;
                c00581.L$0 = null;
                c00581.L$1 = null;
                c00581.L$2 = null;
                c00581.L$3 = null;
                c00581.label = 4;
                $result = sessionTitleRegenerator3.applyFallbackTitle(id6, firstUserRaw4, origin, c00581);
                if ($result == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return $result;
            case 2:
                id2 = " session=";
                long startedAt5 = c00581.J$0;
                session3 = (ChatSessionEntity) c00581.L$3;
                String origin6 = (String) c00581.L$2;
                String id7 = (String) c00581.L$1;
                SessionTitleRegenerator sessionTitleRegenerator5 = (SessionTitleRegenerator) c00581.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    id4 = id7;
                    objLoadMessages = $result;
                    sessionTitleRegenerator = sessionTitleRegenerator5;
                    firstUserRaw = null;
                    origin3 = origin6;
                    startedAt2 = startedAt5;
                    messages = (List) objLoadMessages;
                    if (!messages.isEmpty()) {
                        return Boxing.boxBoolean(false);
                    }
                    List $this$filterTo$iv$iv7 = messages;
                    Collection destination$iv$iv11 = new ArrayList();
                    destination$iv$iv = destination$iv$iv11;
                    while (r23.hasNext()) {
                        firstUserRaw2 = str5;
                        if (Intrinsics.areEqual(((MessageEntity) element$iv$iv).getRole(), "user")) {
                            Collection destination$iv$iv12 = destination$iv$iv;
                            destination$iv$iv12.add(element$iv$iv);
                            destination$iv$iv = destination$iv$iv12;
                        }
                        str5 = firstUserRaw2;
                        break;
                    }
                    firstUserRaw2 = str5;
                    userMessages = (List) destination$iv$iv;
                    it = (MessageEntity) CollectionsKt.firstOrNull(userMessages);
                    if (it != null) {
                        strExtractText = sessionTitleRegenerator.extractText(it.getPartsJson());
                        break;
                    } else {
                        strExtractText = null;
                    }
                    firstUserRaw3 = strExtractText;
                    if (firstUserRaw3 != null) {
                        userText = StringsKt.take(firstUserRaw3, 200);
                        if (userText != null) {
                            List $this$filterTo$iv$iv8 = messages;
                            $i$f$filter = 0;
                            destination$iv$iv2 = new ArrayList();
                            while (r22.hasNext()) {
                                int $i$f$filter4 = $i$f$filter;
                                obj = coroutine_suspended;
                                if (Intrinsics.areEqual(((MessageEntity) element$iv$iv2).getRole(), "assistant")) {
                                    Collection destination$iv$iv13 = destination$iv$iv2;
                                    destination$iv$iv13.add(element$iv$iv2);
                                    destination$iv$iv2 = destination$iv$iv13;
                                }
                                coroutine_suspended = obj;
                                $i$f$filter = $i$f$filter4;
                                break;
                            }
                            obj = coroutine_suspended;
                            Iterable $this$map$iv3 = (List) destination$iv$iv2;
                            destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
                            while (r21.hasNext()) {
                                destination$iv$iv3.add(sessionTitleRegenerator.extractText(((MessageEntity) item$iv$iv).getPartsJson()));
                            }
                            Iterable $this$filterTo$iv$iv9 = (List) destination$iv$iv3;
                            destination$iv$iv4 = new ArrayList();
                            while (r22.hasNext()) {
                                if (StringsKt.isBlank((String) element$iv$iv3)) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (z5) {
                                    destination$iv$iv4.add(element$iv$iv3);
                                }
                            }
                            assistantTexts = (List) destination$iv$iv4;
                            str2 = (String) CollectionsKt.firstOrNull(assistantTexts);
                            if (str2 != null) {
                                str3 = "";
                                firstAssistantText = StringsKt.take(str2, 200);
                                if (firstAssistantText == null) {
                                }
                                if (userMessages.size() > 1) {
                                    hasMultipleUserTurns = true;
                                } else {
                                    hasMultipleUserTurns = false;
                                }
                                if (!hasMultipleUserTurns) {
                                    String strTake17 = str3;
                                    lastUserText = strTake17;
                                    if (hasMultipleUserTurns) {
                                        str4 = (String) CollectionsKt.lastOrNull(assistantTexts);
                                        if (str4 != null) {
                                            i3 = 200;
                                            strTake = StringsKt.take(str4, 200);
                                            if (strTake == null) {
                                            }
                                        } else {
                                            i3 = 200;
                                        }
                                        strTake = str3;
                                    } else {
                                        strTake = str3;
                                    }
                                    lastAssistantText = strTake;
                                    $this$regenerate_u24lambda_u246 = new StringBuilder();
                                    firstUserRaw3 = firstUserRaw3;
                                    $this$regenerate_u24lambda_u246.append("Based on the following conversation, generate a short title (max 6 words) that captures the topic. ");
                                    $this$regenerate_u24lambda_u246.append("Also pick a task category from: code, writing, research, analysis, creative, chat, math, translation, health, finance, travel, education, design, productivity, support, other.\n\n");
                                    $this$regenerate_u24lambda_u246.append("You MUST respond with valid JSON only. Example:\n");
                                    $this$regenerate_u24lambda_u246.append("{\"title\": \"Debug Login Page Issue\", \"category\": \"code\"}\n\n");
                                    $this$regenerate_u24lambda_u246.append("User: " + userText + "\n");
                                    if (firstAssistantText.length() > 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        $this$regenerate_u24lambda_u246.append("Assistant: " + firstAssistantText + "\n");
                                    }
                                    if (lastUserText.length() > 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z2) {
                                        $this$regenerate_u24lambda_u246.append("User: " + lastUserText + "\n");
                                    }
                                    if (lastAssistantText.length() > 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        $this$regenerate_u24lambda_u246.append("Assistant: " + lastAssistantText + "\n");
                                    }
                                    z4 = true;
                                    $this$regenerate_u24lambda_u246.append(TitlePromptLocaleKt.titleLanguageDirective$default((Locale) null, 1, (Object) null));
                                    String prompt9 = $this$regenerate_u24lambda_u246.toString();
                                    List candidates9 = TitleCandidates.INSTANCE.forSession(sessionTitleRegenerator.providerRepository, id4, TitleCandidates.PrimarySource.Companion.parse(session3.getModelBinding()), session3.getModelId());
                                    TitleCandidates titleCandidates9 = TitleCandidates.INSTANCE;
                                    SessionTitleRegenerator$regenerate$written$1 sessionTitleRegenerator$regenerate$written$9 = new SessionTitleRegenerator$regenerate$written$1(sessionTitleRegenerator, id4, origin3, prompt9, startedAt2, null);
                                    c00581.L$0 = sessionTitleRegenerator;
                                    c00581.L$1 = id4;
                                    c00581.L$2 = origin3;
                                    c00581.L$3 = firstUserRaw3;
                                    c00581.J$0 = startedAt2;
                                    c00581.label = 3;
                                    sessionTitleRegenerator = sessionTitleRegenerator;
                                    id5 = id4;
                                    startedAt3 = startedAt2;
                                    id2 = id2;
                                    origin4 = origin3;
                                    coroutine_suspended = obj;
                                    firstUserRaw3 = firstUserRaw3;
                                    firstUserRaw2 = firstUserRaw2;
                                    $result = TitleCandidates.walk$default(titleCandidates9, candidates9, origin3, 0, 0L, (Function1) null, sessionTitleRegenerator$regenerate$written$9, c00581, 28, (Object) null);
                                    if ($result == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    origin = origin4;
                                    id6 = id5;
                                    startedAt = startedAt3;
                                    written = (Boolean) $result;
                                    if (Intrinsics.areEqual(written, Boxing.boxBoolean(z4))) {
                                        return Boxing.boxBoolean(z4);
                                    }
                                    i2 = 8;
                                    AppLogger.INSTANCE.warning(firstUserRaw2, "outcome=no-title origin=" + origin + id2 + StringsKt.take(id6, 8) + " reason=all-candidates-exhausted elapsedMs=" + (System.currentTimeMillis() - startedAt));
                                    sessionTitleRegenerator3 = sessionTitleRegenerator;
                                    firstUserRaw4 = firstUserRaw3;
                                    c00581.L$0 = null;
                                    c00581.L$1 = null;
                                    c00581.L$2 = null;
                                    c00581.L$3 = null;
                                    c00581.label = 4;
                                    $result = sessionTitleRegenerator3.applyFallbackTitle(id6, firstUserRaw4, origin, c00581);
                                    if ($result == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    break;
                                } else {
                                    it2 = (MessageEntity) CollectionsKt.lastOrNull(userMessages);
                                    if (it2 != null) {
                                        String strTake18 = str3;
                                    } else {
                                        String strTake19 = str3;
                                    }
                                    lastUserText = strTake19;
                                    if (hasMultipleUserTurns) {
                                        str4 = (String) CollectionsKt.lastOrNull(assistantTexts);
                                        if (str4 != null) {
                                            i3 = 200;
                                            strTake = StringsKt.take(str4, 200);
                                            if (strTake == null) {
                                            }
                                        } else {
                                            i3 = 200;
                                        }
                                        strTake = str3;
                                    } else {
                                        strTake = str3;
                                    }
                                    lastAssistantText = strTake;
                                    $this$regenerate_u24lambda_u246 = new StringBuilder();
                                    firstUserRaw3 = firstUserRaw3;
                                    $this$regenerate_u24lambda_u246.append("Based on the following conversation, generate a short title (max 6 words) that captures the topic. ");
                                    $this$regenerate_u24lambda_u246.append("Also pick a task category from: code, writing, research, analysis, creative, chat, math, translation, health, finance, travel, education, design, productivity, support, other.\n\n");
                                    $this$regenerate_u24lambda_u246.append("You MUST respond with valid JSON only. Example:\n");
                                    $this$regenerate_u24lambda_u246.append("{\"title\": \"Debug Login Page Issue\", \"category\": \"code\"}\n\n");
                                    $this$regenerate_u24lambda_u246.append("User: " + userText + "\n");
                                    if (firstAssistantText.length() > 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        $this$regenerate_u24lambda_u246.append("Assistant: " + firstAssistantText + "\n");
                                    }
                                    if (lastUserText.length() > 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z2) {
                                        $this$regenerate_u24lambda_u246.append("User: " + lastUserText + "\n");
                                    }
                                    if (lastAssistantText.length() > 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        $this$regenerate_u24lambda_u246.append("Assistant: " + lastAssistantText + "\n");
                                    }
                                    z4 = true;
                                    $this$regenerate_u24lambda_u246.append(TitlePromptLocaleKt.titleLanguageDirective$default((Locale) null, 1, (Object) null));
                                    String prompt10 = $this$regenerate_u24lambda_u246.toString();
                                    List candidates10 = TitleCandidates.INSTANCE.forSession(sessionTitleRegenerator.providerRepository, id4, TitleCandidates.PrimarySource.Companion.parse(session3.getModelBinding()), session3.getModelId());
                                    TitleCandidates titleCandidates10 = TitleCandidates.INSTANCE;
                                    SessionTitleRegenerator$regenerate$written$1 sessionTitleRegenerator$regenerate$written$10 = new SessionTitleRegenerator$regenerate$written$1(sessionTitleRegenerator, id4, origin3, prompt10, startedAt2, null);
                                    c00581.L$0 = sessionTitleRegenerator;
                                    c00581.L$1 = id4;
                                    c00581.L$2 = origin3;
                                    c00581.L$3 = firstUserRaw3;
                                    c00581.J$0 = startedAt2;
                                    c00581.label = 3;
                                    sessionTitleRegenerator = sessionTitleRegenerator;
                                    id5 = id4;
                                    startedAt3 = startedAt2;
                                    id2 = id2;
                                    origin4 = origin3;
                                    coroutine_suspended = obj;
                                    firstUserRaw3 = firstUserRaw3;
                                    firstUserRaw2 = firstUserRaw2;
                                    $result = TitleCandidates.walk$default(titleCandidates10, candidates10, origin3, 0, 0L, (Function1) null, sessionTitleRegenerator$regenerate$written$10, c00581, 28, (Object) null);
                                    if ($result == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    origin = origin4;
                                    id6 = id5;
                                    startedAt = startedAt3;
                                    written = (Boolean) $result;
                                    if (Intrinsics.areEqual(written, Boxing.boxBoolean(z4))) {
                                        return Boxing.boxBoolean(z4);
                                    }
                                    i2 = 8;
                                    AppLogger.INSTANCE.warning(firstUserRaw2, "outcome=no-title origin=" + origin + id2 + StringsKt.take(id6, 8) + " reason=all-candidates-exhausted elapsedMs=" + (System.currentTimeMillis() - startedAt));
                                    sessionTitleRegenerator3 = sessionTitleRegenerator;
                                    firstUserRaw4 = firstUserRaw3;
                                    c00581.L$0 = null;
                                    c00581.L$1 = null;
                                    c00581.L$2 = null;
                                    c00581.L$3 = null;
                                    c00581.label = 4;
                                    $result = sessionTitleRegenerator3.applyFallbackTitle(id6, firstUserRaw4, origin, c00581);
                                    if ($result == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    break;
                                }
                                return $result;
                            }
                            str3 = "";
                            firstAssistantText = str3;
                            if (userMessages.size() > 1) {
                                hasMultipleUserTurns = true;
                            } else {
                                hasMultipleUserTurns = false;
                            }
                            if (!hasMultipleUserTurns) {
                                String strTake110 = str3;
                                lastUserText = strTake110;
                                if (hasMultipleUserTurns) {
                                    str4 = (String) CollectionsKt.lastOrNull(assistantTexts);
                                    if (str4 != null) {
                                        i3 = 200;
                                        strTake = StringsKt.take(str4, 200);
                                        if (strTake == null) {
                                        }
                                    } else {
                                        i3 = 200;
                                    }
                                    strTake = str3;
                                } else {
                                    strTake = str3;
                                }
                                lastAssistantText = strTake;
                                $this$regenerate_u24lambda_u246 = new StringBuilder();
                                firstUserRaw3 = firstUserRaw3;
                                $this$regenerate_u24lambda_u246.append("Based on the following conversation, generate a short title (max 6 words) that captures the topic. ");
                                $this$regenerate_u24lambda_u246.append("Also pick a task category from: code, writing, research, analysis, creative, chat, math, translation, health, finance, travel, education, design, productivity, support, other.\n\n");
                                $this$regenerate_u24lambda_u246.append("You MUST respond with valid JSON only. Example:\n");
                                $this$regenerate_u24lambda_u246.append("{\"title\": \"Debug Login Page Issue\", \"category\": \"code\"}\n\n");
                                $this$regenerate_u24lambda_u246.append("User: " + userText + "\n");
                                if (firstAssistantText.length() > 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    $this$regenerate_u24lambda_u246.append("Assistant: " + firstAssistantText + "\n");
                                }
                                if (lastUserText.length() > 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    $this$regenerate_u24lambda_u246.append("User: " + lastUserText + "\n");
                                }
                                if (lastAssistantText.length() > 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z3) {
                                    $this$regenerate_u24lambda_u246.append("Assistant: " + lastAssistantText + "\n");
                                }
                                z4 = true;
                                $this$regenerate_u24lambda_u246.append(TitlePromptLocaleKt.titleLanguageDirective$default((Locale) null, 1, (Object) null));
                                String prompt11 = $this$regenerate_u24lambda_u246.toString();
                                List candidates11 = TitleCandidates.INSTANCE.forSession(sessionTitleRegenerator.providerRepository, id4, TitleCandidates.PrimarySource.Companion.parse(session3.getModelBinding()), session3.getModelId());
                                TitleCandidates titleCandidates11 = TitleCandidates.INSTANCE;
                                SessionTitleRegenerator$regenerate$written$1 sessionTitleRegenerator$regenerate$written$11 = new SessionTitleRegenerator$regenerate$written$1(sessionTitleRegenerator, id4, origin3, prompt11, startedAt2, null);
                                c00581.L$0 = sessionTitleRegenerator;
                                c00581.L$1 = id4;
                                c00581.L$2 = origin3;
                                c00581.L$3 = firstUserRaw3;
                                c00581.J$0 = startedAt2;
                                c00581.label = 3;
                                sessionTitleRegenerator = sessionTitleRegenerator;
                                id5 = id4;
                                startedAt3 = startedAt2;
                                id2 = id2;
                                origin4 = origin3;
                                coroutine_suspended = obj;
                                firstUserRaw3 = firstUserRaw3;
                                firstUserRaw2 = firstUserRaw2;
                                $result = TitleCandidates.walk$default(titleCandidates11, candidates11, origin3, 0, 0L, (Function1) null, sessionTitleRegenerator$regenerate$written$11, c00581, 28, (Object) null);
                                if ($result == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                origin = origin4;
                                id6 = id5;
                                startedAt = startedAt3;
                                written = (Boolean) $result;
                                if (Intrinsics.areEqual(written, Boxing.boxBoolean(z4))) {
                                    return Boxing.boxBoolean(z4);
                                }
                                i2 = 8;
                                AppLogger.INSTANCE.warning(firstUserRaw2, "outcome=no-title origin=" + origin + id2 + StringsKt.take(id6, 8) + " reason=all-candidates-exhausted elapsedMs=" + (System.currentTimeMillis() - startedAt));
                                sessionTitleRegenerator3 = sessionTitleRegenerator;
                                firstUserRaw4 = firstUserRaw3;
                                c00581.L$0 = null;
                                c00581.L$1 = null;
                                c00581.L$2 = null;
                                c00581.L$3 = null;
                                c00581.label = 4;
                                $result = sessionTitleRegenerator3.applyFallbackTitle(id6, firstUserRaw4, origin, c00581);
                                if ($result == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                break;
                            } else {
                                it2 = (MessageEntity) CollectionsKt.lastOrNull(userMessages);
                                if (it2 != null) {
                                    String strTake111 = str3;
                                } else {
                                    String strTake112 = str3;
                                }
                                lastUserText = strTake112;
                                if (hasMultipleUserTurns) {
                                    str4 = (String) CollectionsKt.lastOrNull(assistantTexts);
                                    if (str4 != null) {
                                        i3 = 200;
                                        strTake = StringsKt.take(str4, 200);
                                        if (strTake == null) {
                                        }
                                    } else {
                                        i3 = 200;
                                    }
                                    strTake = str3;
                                } else {
                                    strTake = str3;
                                }
                                lastAssistantText = strTake;
                                $this$regenerate_u24lambda_u246 = new StringBuilder();
                                firstUserRaw3 = firstUserRaw3;
                                $this$regenerate_u24lambda_u246.append("Based on the following conversation, generate a short title (max 6 words) that captures the topic. ");
                                $this$regenerate_u24lambda_u246.append("Also pick a task category from: code, writing, research, analysis, creative, chat, math, translation, health, finance, travel, education, design, productivity, support, other.\n\n");
                                $this$regenerate_u24lambda_u246.append("You MUST respond with valid JSON only. Example:\n");
                                $this$regenerate_u24lambda_u246.append("{\"title\": \"Debug Login Page Issue\", \"category\": \"code\"}\n\n");
                                $this$regenerate_u24lambda_u246.append("User: " + userText + "\n");
                                if (firstAssistantText.length() > 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    $this$regenerate_u24lambda_u246.append("Assistant: " + firstAssistantText + "\n");
                                }
                                if (lastUserText.length() > 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    $this$regenerate_u24lambda_u246.append("User: " + lastUserText + "\n");
                                }
                                if (lastAssistantText.length() > 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z3) {
                                    $this$regenerate_u24lambda_u246.append("Assistant: " + lastAssistantText + "\n");
                                }
                                z4 = true;
                                $this$regenerate_u24lambda_u246.append(TitlePromptLocaleKt.titleLanguageDirective$default((Locale) null, 1, (Object) null));
                                String prompt12 = $this$regenerate_u24lambda_u246.toString();
                                List candidates12 = TitleCandidates.INSTANCE.forSession(sessionTitleRegenerator.providerRepository, id4, TitleCandidates.PrimarySource.Companion.parse(session3.getModelBinding()), session3.getModelId());
                                TitleCandidates titleCandidates12 = TitleCandidates.INSTANCE;
                                SessionTitleRegenerator$regenerate$written$1 sessionTitleRegenerator$regenerate$written$12 = new SessionTitleRegenerator$regenerate$written$1(sessionTitleRegenerator, id4, origin3, prompt12, startedAt2, null);
                                c00581.L$0 = sessionTitleRegenerator;
                                c00581.L$1 = id4;
                                c00581.L$2 = origin3;
                                c00581.L$3 = firstUserRaw3;
                                c00581.J$0 = startedAt2;
                                c00581.label = 3;
                                sessionTitleRegenerator = sessionTitleRegenerator;
                                id5 = id4;
                                startedAt3 = startedAt2;
                                id2 = id2;
                                origin4 = origin3;
                                coroutine_suspended = obj;
                                firstUserRaw3 = firstUserRaw3;
                                firstUserRaw2 = firstUserRaw2;
                                $result = TitleCandidates.walk$default(titleCandidates12, candidates12, origin3, 0, 0L, (Function1) null, sessionTitleRegenerator$regenerate$written$12, c00581, 28, (Object) null);
                                if ($result == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                origin = origin4;
                                id6 = id5;
                                startedAt = startedAt3;
                                written = (Boolean) $result;
                                if (Intrinsics.areEqual(written, Boxing.boxBoolean(z4))) {
                                    return Boxing.boxBoolean(z4);
                                }
                                i2 = 8;
                                AppLogger.INSTANCE.warning(firstUserRaw2, "outcome=no-title origin=" + origin + id2 + StringsKt.take(id6, 8) + " reason=all-candidates-exhausted elapsedMs=" + (System.currentTimeMillis() - startedAt));
                                sessionTitleRegenerator3 = sessionTitleRegenerator;
                                firstUserRaw4 = firstUserRaw3;
                                c00581.L$0 = null;
                                c00581.L$1 = null;
                                c00581.L$2 = null;
                                c00581.L$3 = null;
                                c00581.label = 4;
                                $result = sessionTitleRegenerator3.applyFallbackTitle(id6, firstUserRaw4, origin, c00581);
                                if ($result == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                break;
                            }
                            return $result;
                        }
                        i = 200;
                        i2 = 8;
                        origin2 = null;
                    } else {
                        i = 200;
                        i2 = 8;
                        origin2 = null;
                    }
                    return Boxing.boxBoolean(false);
                } catch (Exception e26) {
                    e = e26;
                    sessionTitleRegenerator = sessionTitleRegenerator5;
                    firstUserRaw3 = null;
                    origin = origin6;
                    firstUserRaw2 = "TitleGen";
                    startedAt = startedAt5;
                    coroutine_suspended = coroutine_suspended;
                    id2 = id2;
                    i = 200;
                    i2 = 8;
                    origin2 = null;
                    id3 = id7;
                }
                AppLogger appLogger4 = AppLogger.INSTANCE;
                String strTake113 = StringsKt.take(id3, i2);
                String simpleName4 = e.getClass().getSimpleName();
                message = e.getMessage();
                if (message != null) {
                    strTake2 = StringsKt.take(message, i);
                } else {
                    strTake2 = origin2;
                }
                appLogger4.warning(firstUserRaw2, "outcome=exception origin=" + origin + id2 + strTake113 + " " + simpleName4 + ": " + strTake2 + " elapsedMs=" + (System.currentTimeMillis() - startedAt));
                id6 = id3;
                sessionTitleRegenerator3 = sessionTitleRegenerator;
                firstUserRaw4 = firstUserRaw3;
                c00581.L$0 = null;
                c00581.L$1 = null;
                c00581.L$2 = null;
                c00581.L$3 = null;
                c00581.label = 4;
                $result = sessionTitleRegenerator3.applyFallbackTitle(id6, firstUserRaw4, origin, c00581);
                if ($result == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return $result;
            case ContainerDns.RESOLVER_MAX_SERVERS /* 3 */:
                startedAt = c00581.J$0;
                String firstUserRaw5 = (String) c00581.L$3;
                origin = (String) c00581.L$2;
                String id8 = (String) c00581.L$1;
                SessionTitleRegenerator sessionTitleRegenerator6 = (SessionTitleRegenerator) c00581.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    firstUserRaw3 = firstUserRaw5;
                    z4 = true;
                    firstUserRaw2 = "TitleGen";
                    id2 = " session=";
                    coroutine_suspended = coroutine_suspended;
                    id6 = id8;
                    sessionTitleRegenerator = sessionTitleRegenerator6;
                    written = (Boolean) $result;
                    if (Intrinsics.areEqual(written, Boxing.boxBoolean(z4))) {
                        return Boxing.boxBoolean(z4);
                    }
                    i2 = 8;
                    AppLogger.INSTANCE.warning(firstUserRaw2, "outcome=no-title origin=" + origin + id2 + StringsKt.take(id6, 8) + " reason=all-candidates-exhausted elapsedMs=" + (System.currentTimeMillis() - startedAt));
                    sessionTitleRegenerator3 = sessionTitleRegenerator;
                    firstUserRaw4 = firstUserRaw3;
                    c00581.L$0 = null;
                    c00581.L$1 = null;
                    c00581.L$2 = null;
                    c00581.L$3 = null;
                    c00581.label = 4;
                    $result = sessionTitleRegenerator3.applyFallbackTitle(id6, firstUserRaw4, origin, c00581);
                    if ($result == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return $result;
                } catch (Exception e27) {
                    e = e27;
                    firstUserRaw3 = firstUserRaw5;
                    firstUserRaw2 = "TitleGen";
                    id2 = " session=";
                    coroutine_suspended = coroutine_suspended;
                    id3 = id8;
                    sessionTitleRegenerator = sessionTitleRegenerator6;
                    i = 200;
                    i2 = 8;
                    origin2 = null;
                }
                AppLogger appLogger5 = AppLogger.INSTANCE;
                String strTake114 = StringsKt.take(id3, i2);
                String simpleName5 = e.getClass().getSimpleName();
                message = e.getMessage();
                if (message != null) {
                    strTake2 = StringsKt.take(message, i);
                } else {
                    strTake2 = origin2;
                }
                appLogger5.warning(firstUserRaw2, "outcome=exception origin=" + origin + id2 + strTake114 + " " + simpleName5 + ": " + strTake2 + " elapsedMs=" + (System.currentTimeMillis() - startedAt));
                id6 = id3;
                sessionTitleRegenerator3 = sessionTitleRegenerator;
                firstUserRaw4 = firstUserRaw3;
                c00581.L$0 = null;
                c00581.L$1 = null;
                c00581.L$2 = null;
                c00581.L$3 = null;
                c00581.label = 4;
                $result = sessionTitleRegenerator3.applyFallbackTitle(id6, firstUserRaw4, origin, c00581);
                if ($result == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return $result;
            case 4:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x009e  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:40:0x0121  */
    /* JADX WARN: Code duplicated, block: B:42:0x0134 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x0135  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object applyFallbackTitle(String id, String firstUserRaw, String origin, Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        SessionTitleRegenerator sessionTitleRegenerator;
        Object session;
        String id2;
        String origin2;
        String id3;
        ChatSessionEntity chatSessionEntity;
        String current;
        String str;
        boolean z;
        String firstUserRaw2;
        ChatRepository chatRepository;
        String cleaned;
        String title;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                sessionTitleRegenerator = this;
                ChatRepository chatRepository2 = sessionTitleRegenerator.chatRepository;
                anonymousClass1.L$0 = sessionTitleRegenerator;
                anonymousClass1.L$1 = id;
                anonymousClass1.L$2 = firstUserRaw;
                anonymousClass1.L$3 = origin;
                anonymousClass1.label = 1;
                session = chatRepository2.getSession(id, anonymousClass1);
                if (session == coroutine_suspended) {
                    return coroutine_suspended;
                }
                id2 = id;
                origin2 = origin;
                id3 = firstUserRaw;
                chatSessionEntity = (ChatSessionEntity) session;
                if (chatSessionEntity != null || (title = chatSessionEntity.getTitle()) == null) {
                    current = null;
                } else {
                    current = StringsKt.trim(title).toString();
                }
                str = current;
                if (str != null || str.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && !Intrinsics.areEqual(current, NEW_CHAT_TITLE)) {
                    AppLogger.INSTANCE.info("TitleGen", "outcome=fallback-skipped origin=" + origin2 + " session=" + StringsKt.take(id2, 8) + " reason=already-titled");
                    return Boxing.boxBoolean(false);
                }
                firstUserRaw2 = sessionTitleRegenerator.fallbackTitleFrom(id3);
                if (firstUserRaw2 == null) {
                    AppLogger.INSTANCE.warning("TitleGen", "outcome=fallback-unavailable origin=" + origin2 + " session=" + StringsKt.take(id2, 8) + " reason=first-user-message-empty-after-cleanup");
                    return Boxing.boxBoolean(false);
                }
                chatRepository = sessionTitleRegenerator.chatRepository;
                anonymousClass1.L$0 = id2;
                anonymousClass1.L$1 = origin2;
                anonymousClass1.L$2 = firstUserRaw2;
                anonymousClass1.L$3 = null;
                anonymousClass1.label = 2;
                if (chatRepository.updateSessionTitle(id2, firstUserRaw2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                cleaned = firstUserRaw2;
                AppLogger.INSTANCE.info("TitleGen", "outcome=fallback origin=" + origin2 + " session=" + StringsKt.take(id2, 8) + " titleLen=" + cleaned.length());
                return Boxing.boxBoolean(true);
            case 1:
                origin2 = (String) anonymousClass1.L$3;
                String firstUserRaw3 = (String) anonymousClass1.L$2;
                String id4 = (String) anonymousClass1.L$1;
                sessionTitleRegenerator = (SessionTitleRegenerator) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                session = $result;
                id3 = firstUserRaw3;
                id2 = id4;
                chatSessionEntity = (ChatSessionEntity) session;
                if (chatSessionEntity != null) {
                    current = null;
                } else {
                    current = null;
                }
                str = current;
                if (str != null) {
                    z = true;
                } else {
                    z = true;
                }
                if (z) {
                    break;
                }
                firstUserRaw2 = sessionTitleRegenerator.fallbackTitleFrom(id3);
                if (firstUserRaw2 == null) {
                    AppLogger.INSTANCE.warning("TitleGen", "outcome=fallback-unavailable origin=" + origin2 + " session=" + StringsKt.take(id2, 8) + " reason=first-user-message-empty-after-cleanup");
                    return Boxing.boxBoolean(false);
                }
                chatRepository = sessionTitleRegenerator.chatRepository;
                anonymousClass1.L$0 = id2;
                anonymousClass1.L$1 = origin2;
                anonymousClass1.L$2 = firstUserRaw2;
                anonymousClass1.L$3 = null;
                anonymousClass1.label = 2;
                if (chatRepository.updateSessionTitle(id2, firstUserRaw2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                cleaned = firstUserRaw2;
                AppLogger.INSTANCE.info("TitleGen", "outcome=fallback origin=" + origin2 + " session=" + StringsKt.take(id2, 8) + " titleLen=" + cleaned.length());
                return Boxing.boxBoolean(true);
            case 2:
                cleaned = (String) anonymousClass1.L$2;
                origin2 = (String) anonymousClass1.L$1;
                id2 = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                AppLogger.INSTANCE.info("TitleGen", "outcome=fallback origin=" + origin2 + " session=" + StringsKt.take(id2, 8) + " titleLen=" + cleaned.length());
                return Boxing.boxBoolean(true);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final String fallbackTitleFrom(String raw) {
        String str;
        if (raw == null) {
            return null;
        }
        String text = raw;
        int startIdx = StringsKt.indexOf$default(text, "<user-attached-files>", 0, false, 6, (Object) null);
        if (startIdx >= 0) {
            int endIdx = StringsKt.indexOf$default(text, "</user-attached-files>", startIdx, false, 4, (Object) null);
            if (endIdx >= 0) {
                String strSubstring = text.substring(0, startIdx);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String strSubstring2 = text.substring("</user-attached-files>".length() + endIdx);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                str = strSubstring + strSubstring2;
            } else {
                String strSubstring3 = text.substring(0, startIdx);
                Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                str = strSubstring3;
            }
            text = str;
        }
        String endTag = text;
        String cleaned = StringsKt.trim(new Regex("\\s+").replace(endTag, " ")).toString();
        if (cleaned.length() == 0) {
            return null;
        }
        if (cleaned.length() > 30) {
            return StringsKt.trimEnd(StringsKt.take(cleaned, 30)).toString() + "…";
        }
        return cleaned;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    private final String extractText(String partsJson) {
        Iterable $this$mapNotNull$iv;
        int $i$f$mapNotNull;
        Iterable $this$mapNotNullTo$iv$iv;
        Iterable $this$mapNotNullTo$iv$iv2;
        String cleaned;
        String str;
        try {
            JSONArray arr = new JSONArray(partsJson);
            Iterable $this$mapNotNull$iv2 = RangesKt.until(0, arr.length());
            int $i$f$mapNotNull2 = 0;
            Collection destination$iv$iv = new ArrayList();
            Iterable $this$mapNotNullTo$iv$iv3 = $this$mapNotNull$iv2;
            IntIterator it = $this$mapNotNullTo$iv$iv3.iterator();
            while (it.hasNext()) {
                int element$iv$iv$iv = it.nextInt();
                JSONObject obj = arr.getJSONObject(element$iv$iv$iv);
                JSONArray arr2 = arr;
                if (Intrinsics.areEqual(obj.optString("type"), "text")) {
                    String value = obj.optString("value");
                    Intrinsics.checkNotNull(value);
                    $this$mapNotNull$iv = $this$mapNotNull$iv2;
                    $i$f$mapNotNull = $i$f$mapNotNull2;
                    $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv3;
                    if (StringsKt.contains$default(value, "<user-attached-files>", false, 2, (Object) null)) {
                        int start = StringsKt.indexOf$default(value, "<user-attached-files>", 0, false, 6, (Object) null);
                        int end = StringsKt.indexOf$default(value, "</user-attached-files>", start, false, 4, (Object) null);
                        if (end >= 0) {
                            String strSubstring = value.substring(0, start);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            String strSubstring2 = value.substring("</user-attached-files>".length() + end);
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                            str = strSubstring + strSubstring2;
                            $this$mapNotNullTo$iv$iv2 = null;
                        } else {
                            $this$mapNotNullTo$iv$iv2 = null;
                            String strSubstring3 = value.substring(0, start);
                            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                            str = strSubstring3;
                        }
                        String cleaned2 = StringsKt.trim(str).toString();
                        String str2 = cleaned2;
                        String cleaned3 = (str2.length() == 0 ? 1 : $this$mapNotNullTo$iv$iv2) != 0 ? null : str2;
                        cleaned = cleaned3;
                    } else {
                        $this$mapNotNullTo$iv$iv2 = null;
                        cleaned = value;
                    }
                } else {
                    $this$mapNotNull$iv = $this$mapNotNull$iv2;
                    $i$f$mapNotNull = $i$f$mapNotNull2;
                    $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv3;
                    cleaned = null;
                    $this$mapNotNullTo$iv$iv2 = null;
                }
                if (cleaned != null) {
                    destination$iv$iv.add(cleaned);
                }
                $this$mapNotNullTo$iv$iv3 = $this$mapNotNullTo$iv$iv;
                arr = arr2;
                $this$mapNotNull$iv2 = $this$mapNotNull$iv;
                $i$f$mapNotNull2 = $i$f$mapNotNull;
            }
            return CollectionsKt.joinToString$default((List) destination$iv$iv, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        } catch (Exception e) {
            return partsJson;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<String, String> parseTitleResponse(String text) {
        String string;
        List groupValues;
        String str;
        String firstLine = "";
        String cleaned = StringsKt.trim(StringsKt.removeSuffix(StringsKt.removePrefix(StringsKt.removePrefix(StringsKt.trim(text).toString(), "```json"), "```"), "```")).toString();
        String string2 = null;
        try {
            JSONObject json = new JSONObject(cleaned);
            String strOptString = json.optString("title", "");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String title = StringsKt.trim(strOptString).toString();
            String strOptString2 = json.optString("category", "");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            String string3 = StringsKt.trim(strOptString2).toString();
            if (string3.length() == 0) {
                string3 = null;
            }
            String category = string3;
            if (title.length() > 0) {
                return TuplesKt.to(title, category);
            }
        } catch (Exception e) {
        }
        MatchResult titleMatch = Regex.find$default(new Regex("\"title\"\\s*:\\s*\"([^\"]+)\""), cleaned, 0, 2, (Object) null);
        MatchResult catMatch = Regex.find$default(new Regex("\"category\"\\s*:\\s*\"([^\"]+)\""), cleaned, 0, 2, (Object) null);
        if (titleMatch != null) {
            String string4 = StringsKt.trim((String) titleMatch.getGroupValues().get(1)).toString();
            if (catMatch != null && (groupValues = catMatch.getGroupValues()) != null && (str = (String) CollectionsKt.getOrNull(groupValues, 1)) != null) {
                string2 = StringsKt.trim(str).toString();
            }
            return TuplesKt.to(string4, string2);
        }
        String str2 = (String) CollectionsKt.firstOrNull(StringsKt.lines(cleaned));
        if (str2 != null && (string = StringsKt.trim(str2).toString()) != null) {
            firstLine = string;
        }
        return TuplesKt.to(StringsKt.take(firstLine, 50), (Object) null);
    }
}
