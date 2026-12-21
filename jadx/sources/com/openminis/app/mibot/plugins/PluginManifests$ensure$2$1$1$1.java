package com.openminis.app.mibot.plugins;

import android.content.Context;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Semaphore;

/* JADX INFO: compiled from: PluginManifests.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.plugins.PluginManifests$ensure$2$1$1$1", f = "PluginManifests.kt", i = {0, 0, 1}, l = {168, 102}, m = "invokeSuspend", n = {"$this$async", "$this$withPermit$iv", "$this$withPermit$iv"}, s = {"L$0", "L$1", "L$0"})
final class PluginManifests$ensure$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ MarketPlugin $p;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PluginManifests$ensure$2$1$1$1(MarketPlugin marketPlugin, Context context, Continuation<? super PluginManifests$ensure$2$1$1$1> continuation) {
        super(2, continuation);
        this.$p = marketPlugin;
        this.$ctx = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PluginManifests$ensure$2$1$1$1 pluginManifests$ensure$2$1$1$1 = new PluginManifests$ensure$2$1$1$1(this.$p, this.$ctx, continuation);
        pluginManifests$ensure$2$1$1$1.L$0 = obj;
        return pluginManifests$ensure$2$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PluginManifests$ensure$2$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0082 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0083  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:35:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b0 A[Catch: all -> 0x00e6, TryCatch #4 {all -> 0x00e6, blocks: (B:32:0x00a3, B:36:0x00ab, B:38:0x00b0, B:39:0x00cd), top: B:60:0x00a3 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) throws Throwable {
        Semaphore $this$withPermit$iv;
        Object $this$withPermit$iv2;
        MarketPlugin marketPlugin;
        Context context;
        int i;
        Object $result2;
        int $i$f$withPermit;
        Object obj;
        Throwable th;
        Object $result3;
        ManifestFacts m;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object obj2 = null;
        try {
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        CoroutineScope $this$async = (CoroutineScope) this.L$0;
                        Semaphore $this$withPermit$iv3 = PluginManifests.gate;
                        MarketPlugin marketPlugin2 = this.$p;
                        Context context2 = this.$ctx;
                        this.L$0 = $this$async;
                        this.L$1 = $this$withPermit$iv3;
                        this.L$2 = marketPlugin2;
                        this.L$3 = context2;
                        this.label = 1;
                        if ($this$withPermit$iv3.acquire(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $this$withPermit$iv = $this$withPermit$iv3;
                        $this$withPermit$iv2 = null;
                        marketPlugin = marketPlugin2;
                        context = context2;
                        i = 0;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            PluginManifests pluginManifests = PluginManifests.INSTANCE;
                            this.L$0 = $this$withPermit$iv;
                            this.L$1 = marketPlugin;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.label = 2;
                            obj = pluginManifests.read(context, marketPlugin, this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $result = obj;
                            try {
                                $result3 = Result.m13175constructorimpl((ManifestFacts) $result);
                                break;
                            } catch (Throwable th2) {
                                th = th2;
                                $result = $result;
                                $result2 = $this$withPermit$iv2;
                                $i$f$withPermit = i;
                                try {
                                    Result.Companion companion2 = Result.INSTANCE;
                                    $result3 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                } catch (Throwable th3) {
                                    th = th3;
                                    $this$withPermit$iv.release();
                                    throw th;
                                }
                            }
                            try {
                                if (!Result.m13181isFailureimpl($result3)) {
                                    obj2 = $result3;
                                }
                                m = (ManifestFacts) obj2;
                                if (m != null) {
                                    PluginManifests.state.setValue(MapsKt.plus((Map) PluginManifests.state.getValue(), TuplesKt.to(marketPlugin.getFullName(), m)));
                                }
                                Unit unit = Unit.INSTANCE;
                                $this$withPermit$iv.release();
                                PluginManifests.inFlight.remove(this.$p.getFullName());
                                return Unit.INSTANCE;
                            } catch (Throwable th4) {
                                th = th4;
                                $this$withPermit$iv.release();
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            $result2 = $this$withPermit$iv2;
                            $i$f$withPermit = 0;
                            Result.Companion companion3 = Result.INSTANCE;
                            $result3 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            if (!Result.m13181isFailureimpl($result3)) {
                                obj2 = $result3;
                            }
                            m = (ManifestFacts) obj2;
                            if (m != null) {
                                PluginManifests.state.setValue(MapsKt.plus((Map) PluginManifests.state.getValue(), TuplesKt.to(marketPlugin.getFullName(), m)));
                            }
                            Unit unit2 = Unit.INSTANCE;
                            $this$withPermit$iv.release();
                            PluginManifests.inFlight.remove(this.$p.getFullName());
                            return Unit.INSTANCE;
                        }
                    case 1:
                        $this$withPermit$iv2 = null;
                        context = (Context) this.L$3;
                        marketPlugin = (MarketPlugin) this.L$2;
                        $this$withPermit$iv = (Semaphore) this.L$1;
                        ResultKt.throwOnFailure($result);
                        i = 0;
                        Result.Companion companion4 = Result.INSTANCE;
                        PluginManifests pluginManifests2 = PluginManifests.INSTANCE;
                        this.L$0 = $this$withPermit$iv;
                        this.L$1 = marketPlugin;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 2;
                        obj = pluginManifests2.read(context, marketPlugin, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = obj;
                        $result3 = Result.m13175constructorimpl((ManifestFacts) $result);
                        if (!Result.m13181isFailureimpl($result3)) {
                            obj2 = $result3;
                        }
                        m = (ManifestFacts) obj2;
                        if (m != null) {
                            PluginManifests.state.setValue(MapsKt.plus((Map) PluginManifests.state.getValue(), TuplesKt.to(marketPlugin.getFullName(), m)));
                        }
                        Unit unit3 = Unit.INSTANCE;
                        $this$withPermit$iv.release();
                        PluginManifests.inFlight.remove(this.$p.getFullName());
                        return Unit.INSTANCE;
                    case 2:
                        $result2 = null;
                        $i$f$withPermit = 0;
                        marketPlugin = (MarketPlugin) this.L$1;
                        $this$withPermit$iv = (Semaphore) this.L$0;
                        try {
                            ResultKt.throwOnFailure($result);
                            i = 0;
                            $this$withPermit$iv2 = null;
                            $result3 = Result.m13175constructorimpl((ManifestFacts) $result);
                            break;
                        } catch (Throwable th6) {
                            th = th6;
                            Result.Companion companion5 = Result.INSTANCE;
                            $result3 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            if (!Result.m13181isFailureimpl($result3)) {
                                obj2 = $result3;
                            }
                            m = (ManifestFacts) obj2;
                            if (m != null) {
                                PluginManifests.state.setValue(MapsKt.plus((Map) PluginManifests.state.getValue(), TuplesKt.to(marketPlugin.getFullName(), m)));
                            }
                            Unit unit4 = Unit.INSTANCE;
                            $this$withPermit$iv.release();
                            PluginManifests.inFlight.remove(this.$p.getFullName());
                            return Unit.INSTANCE;
                        }
                        if (!Result.m13181isFailureimpl($result3)) {
                            obj2 = $result3;
                        }
                        m = (ManifestFacts) obj2;
                        if (m != null) {
                            PluginManifests.state.setValue(MapsKt.plus((Map) PluginManifests.state.getValue(), TuplesKt.to(marketPlugin.getFullName(), m)));
                        }
                        Unit unit5 = Unit.INSTANCE;
                        $this$withPermit$iv.release();
                        PluginManifests.inFlight.remove(this.$p.getFullName());
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th7) {
                th = th7;
                PluginManifests.inFlight.remove(this.$p.getFullName());
                throw th;
            }
        } catch (Throwable th8) {
            th = th8;
            PluginManifests.inFlight.remove(this.$p.getFullName());
            throw th;
        }
    }
}
