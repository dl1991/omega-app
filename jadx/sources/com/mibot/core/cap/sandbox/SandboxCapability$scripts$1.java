package com.mibot.core.cap.sandbox;

import com.mibot.core.knowledge.BundledScripts;
import com.mibot.core.knowledge.ScriptEntry;
import com.mibot.core.knowledge.ScriptManifest;
import com.mibot.core.knowledge.ScriptState;
import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SandboxCapability.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u000e\u0010\u0004\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010\u0005J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"com/mibot/core/cap/sandbox/SandboxCapability$scripts$1", "Lcom/mibot/core/knowledge/BundledScripts;", "offered", "", "ready", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scripts", "", "Lcom/mibot/core/knowledge/ScriptState;", "skillDir", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SandboxCapability$scripts$1 implements BundledScripts {
    final /* synthetic */ SandboxCapability this$0;

    SandboxCapability$scripts$1(SandboxCapability $receiver) {
        this.this$0 = $receiver;
    }

    @Override // com.mibot.core.knowledge.BundledScripts
    public boolean offered() {
        return this.this$0.available();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.knowledge.BundledScripts
    public Object ready(Continuation<? super Boolean> continuation) {
        SandboxCapability$scripts$1$ready$1 sandboxCapability$scripts$1$ready$1;
        if (continuation instanceof SandboxCapability$scripts$1$ready$1) {
            sandboxCapability$scripts$1$ready$1 = (SandboxCapability$scripts$1$ready$1) continuation;
            if ((sandboxCapability$scripts$1$ready$1.label & Integer.MIN_VALUE) != 0) {
                sandboxCapability$scripts$1$ready$1.label -= Integer.MIN_VALUE;
            } else {
                sandboxCapability$scripts$1$ready$1 = new SandboxCapability$scripts$1$ready$1(this, continuation);
            }
        } else {
            sandboxCapability$scripts$1$ready$1 = new SandboxCapability$scripts$1$ready$1(this, continuation);
        }
        Object $result = sandboxCapability$scripts$1$ready$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (sandboxCapability$scripts$1$ready$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                SandboxPort p = this.this$0.port;
                if (p != null && (p.status() instanceof SandboxStatus.Ready)) {
                    sandboxCapability$scripts$1$ready$1.label = 1;
                    if (p.prepare(sandboxCapability$scripts$1$ready$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Boxing.boxBoolean(false);
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Boxing.boxBoolean(true);
    }

    @Override // com.mibot.core.knowledge.BundledScripts
    public List<ScriptState> scripts(String skillDir) {
        Intrinsics.checkNotNullParameter(skillDir, "skillDir");
        SandboxPort sandboxPort = this.this$0.port;
        SandboxStatus sandboxStatusStatus = sandboxPort != null ? sandboxPort.status() : null;
        SandboxStatus.Ready ready = sandboxStatusStatus instanceof SandboxStatus.Ready ? (SandboxStatus.Ready) sandboxStatusStatus : null;
        boolean z = false;
        if (ready != null && ready.getNetwork()) {
            z = true;
        }
        boolean network = z;
        SandboxPort sandboxPort2 = this.this$0.port;
        Iterable iterableScriptManifest = sandboxPort2 != null ? sandboxPort2.scriptManifest(skillDir) : null;
        if (iterableScriptManifest == null) {
            iterableScriptManifest = CollectionsKt.emptyList();
        }
        Iterable $this$map$iv = iterableScriptManifest;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ScriptEntry e = (ScriptEntry) item$iv$iv;
            Pair<Boolean, String> pairEffectiveRunnable = ScriptManifest.INSTANCE.effectiveRunnable(e, network);
            boolean run = pairEffectiveRunnable.component1().booleanValue();
            String reason = pairEffectiveRunnable.component2();
            destination$iv$iv.add(new ScriptState(e.getFile(), run, reason));
        }
        return (List) destination$iv$iv;
    }
}
