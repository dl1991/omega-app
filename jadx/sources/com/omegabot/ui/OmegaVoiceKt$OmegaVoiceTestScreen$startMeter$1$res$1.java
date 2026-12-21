package com.omegabot.ui;

import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OmegaVoice.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0007\n\u0002\u0018\u0002\u0010\u0000\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001*\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "Lkotlin/Triple;", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.omegabot.ui.OmegaVoiceKt$OmegaVoiceTestScreen$startMeter$1$res$1", f = "OmegaVoice.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {355}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u241", "rec", "buf", "voiced", "frames", "peak", "zeroReads", "end"}, s = {"L$2", "L$3", "L$4", "I$0", "I$1", "F$0", "I$2", "J$0"})
final class OmegaVoiceKt$OmegaVoiceTestScreen$startMeter$1$res$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Triple<? extends Integer, ? extends Integer, ? extends Float>>>, Object> {
    final /* synthetic */ SnapshotStateList<Float> $levels;
    final /* synthetic */ MutableFloatState $peakDb$delegate;
    float F$0;
    int I$0;
    int I$1;
    int I$2;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OmegaVoiceKt$OmegaVoiceTestScreen$startMeter$1$res$1(SnapshotStateList<Float> snapshotStateList, MutableFloatState mutableFloatState, Continuation<? super OmegaVoiceKt$OmegaVoiceTestScreen$startMeter$1$res$1> continuation) {
        super(2, continuation);
        this.$levels = snapshotStateList;
        this.$peakDb$delegate = mutableFloatState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OmegaVoiceKt$OmegaVoiceTestScreen$startMeter$1$res$1 omegaVoiceKt$OmegaVoiceTestScreen$startMeter$1$res$1 = new OmegaVoiceKt$OmegaVoiceTestScreen$startMeter$1$res$1(this.$levels, this.$peakDb$delegate, continuation);
        omegaVoiceKt$OmegaVoiceTestScreen$startMeter$1$res$1.L$0 = obj;
        return omegaVoiceKt$OmegaVoiceTestScreen$startMeter$1$res$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Triple<? extends Integer, ? extends Integer, ? extends Float>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<Triple<Integer, Integer, Float>>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Triple<Integer, Integer, Float>>> continuation) {
        return ((OmegaVoiceKt$OmegaVoiceTestScreen$startMeter$1$res$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x0180 -> B:57:0x0186). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:23:0x00ae
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r29) {
        /*
            Method dump skipped, instruction units count: 572
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.omegabot.ui.OmegaVoiceKt$OmegaVoiceTestScreen$startMeter$1$res$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
