package com.mibot.core.knowledge;

import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: BundledScripts.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u000e\u0010\u0004\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0005J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000b"}, d2 = {"Lcom/mibot/core/knowledge/BundledScripts;", "", "offered", "", "ready", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scripts", "", "Lcom/mibot/core/knowledge/ScriptState;", "skillDir", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface BundledScripts {
    boolean offered();

    Object ready(Continuation<? super Boolean> continuation);

    List<ScriptState> scripts(String skillDir);
}
