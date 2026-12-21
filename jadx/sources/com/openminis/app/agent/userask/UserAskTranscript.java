package com.openminis.app.agent.userask;

import com.mibot.core.uistate.InterfacesKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: compiled from: UserAskRecoveryCoordinator.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0004H¦@¢\u0006\u0002\u0010\u0006J&\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H¦@¢\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H¦@¢\u0006\u0002\u0010\u0006J&\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0096@¢\u0006\u0002\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskTranscript;", "", "partsJsonRows", "", "", "sessionId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "append", "", InterfacesKt.DESCRIBED_ROLE, "partsJson", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sessionExists", "", "replaceToolResult", "toolUseId", "output", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface UserAskTranscript {
    Object append(String str, String str2, String str3, Continuation<? super Unit> continuation);

    Object partsJsonRows(String str, Continuation<? super List<String>> continuation);

    Object replaceToolResult(String str, String str2, String str3, Continuation<? super Boolean> continuation);

    Object sessionExists(String str, Continuation<? super Boolean> continuation);

    /* JADX INFO: compiled from: UserAskRecoveryCoordinator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static Object replaceToolResult(UserAskTranscript $this, String sessionId, String toolUseId, String output, Continuation<? super Boolean> continuation) {
            return Boxing.boxBoolean(false);
        }
    }
}
