package com.openminis.app.ui.settings;

import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.runtime.MutableState;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ModelGroupDetailScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "from", "Landroidx/compose/foundation/lazy/LazyListItemInfo;", "to"}, k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$reorderState$1$1", f = "ModelGroupDetailScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ModelGroupDetailScreenKt$ModelGroupDetailScreen$reorderState$1$1 extends SuspendLambda implements Function4<CoroutineScope, LazyListItemInfo, LazyListItemInfo, Continuation<? super Unit>, Object> {
    final /* synthetic */ ModelGroup $group;
    final /* synthetic */ MutableState<List<String>> $memberIds$delegate;
    final /* synthetic */ ProviderRepository $providerRepository;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ModelGroupDetailScreenKt$ModelGroupDetailScreen$reorderState$1$1(ProviderRepository providerRepository, ModelGroup modelGroup, MutableState<List<String>> mutableState, Continuation<? super ModelGroupDetailScreenKt$ModelGroupDetailScreen$reorderState$1$1> continuation) {
        super(4, continuation);
        this.$providerRepository = providerRepository;
        this.$group = modelGroup;
        this.$memberIds$delegate = mutableState;
    }

    public final Object invoke(CoroutineScope coroutineScope, LazyListItemInfo lazyListItemInfo, LazyListItemInfo lazyListItemInfo2, Continuation<? super Unit> continuation) {
        ModelGroupDetailScreenKt$ModelGroupDetailScreen$reorderState$1$1 modelGroupDetailScreenKt$ModelGroupDetailScreen$reorderState$1$1 = new ModelGroupDetailScreenKt$ModelGroupDetailScreen$reorderState$1$1(this.$providerRepository, this.$group, this.$memberIds$delegate, continuation);
        modelGroupDetailScreenKt$ModelGroupDetailScreen$reorderState$1$1.L$0 = lazyListItemInfo;
        modelGroupDetailScreenKt$ModelGroupDetailScreen$reorderState$1$1.L$1 = lazyListItemInfo2;
        return modelGroupDetailScreenKt$ModelGroupDetailScreen$reorderState$1$1.invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                LazyListItemInfo from = (LazyListItemInfo) this.L$0;
                LazyListItemInfo to = (LazyListItemInfo) this.L$1;
                Object key = from.getKey();
                String str = key instanceof String ? (String) key : null;
                if (str == null) {
                    return Unit.INSTANCE;
                }
                String fromKey = str;
                Object key2 = to.getKey();
                String str2 = key2 instanceof String ? (String) key2 : null;
                if (str2 == null) {
                    return Unit.INSTANCE;
                }
                String toKey = str2;
                int fromIdx = ModelGroupDetailScreenKt.ModelGroupDetailScreen$lambda$23(this.$memberIds$delegate).indexOf(fromKey);
                int toIdx = ModelGroupDetailScreenKt.ModelGroupDetailScreen$lambda$23(this.$memberIds$delegate).indexOf(toKey);
                if (fromIdx < 0 || toIdx < 0) {
                    return Unit.INSTANCE;
                }
                MutableState<List<String>> mutableState = this.$memberIds$delegate;
                List $this$invokeSuspend_u24lambda_u240 = CollectionsKt.toMutableList(ModelGroupDetailScreenKt.ModelGroupDetailScreen$lambda$23(this.$memberIds$delegate));
                $this$invokeSuspend_u24lambda_u240.add(toIdx, $this$invokeSuspend_u24lambda_u240.remove(fromIdx));
                ModelGroupDetailScreenKt.ModelGroupDetailScreen$lambda$24(mutableState, $this$invokeSuspend_u24lambda_u240);
                ProviderRepository providerRepository = this.$providerRepository;
                ModelGroup modelGroup = this.$group;
                providerRepository.updateGroup(modelGroup.copy((251 & 1) != 0 ? modelGroup.id : null, (251 & 2) != 0 ? modelGroup.name : null, (251 & 4) != 0 ? modelGroup.memberEntryIds : CollectionsKt.toMutableList(ModelGroupDetailScreenKt.ModelGroupDetailScreen$lambda$23(this.$memberIds$delegate)), (251 & 8) != 0 ? modelGroup.strategy : null, (251 & 16) != 0 ? modelGroup.fallbackStrategy : null, (251 & 32) != 0 ? modelGroup.defaultThinkingLevel : null, (251 & 64) != 0 ? modelGroup.contextLimitTokens : null, (251 & 128) != 0 ? modelGroup.lastContextLimitTokens : null));
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
