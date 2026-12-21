package com.openminis.app.ui.settings;

import androidx.compose.foundation.lazy.LazyListItemInfo;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import java.util.ArrayList;
import java.util.Collection;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ModelGroupsScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "from", "Landroidx/compose/foundation/lazy/LazyListItemInfo;", "to"}, k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.ModelGroupsScreenKt$ModelGroupsScreen$reorderState$1$1", f = "ModelGroupsScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ModelGroupsScreenKt$ModelGroupsScreen$reorderState$1$1 extends SuspendLambda implements Function4<CoroutineScope, LazyListItemInfo, LazyListItemInfo, Continuation<? super Unit>, Object> {
    final /* synthetic */ ProviderRepository $providerRepository;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ModelGroupsScreenKt$ModelGroupsScreen$reorderState$1$1(ProviderRepository providerRepository, Continuation<? super ModelGroupsScreenKt$ModelGroupsScreen$reorderState$1$1> continuation) {
        super(4, continuation);
        this.$providerRepository = providerRepository;
    }

    public final Object invoke(CoroutineScope coroutineScope, LazyListItemInfo lazyListItemInfo, LazyListItemInfo lazyListItemInfo2, Continuation<? super Unit> continuation) {
        ModelGroupsScreenKt$ModelGroupsScreen$reorderState$1$1 modelGroupsScreenKt$ModelGroupsScreen$reorderState$1$1 = new ModelGroupsScreenKt$ModelGroupsScreen$reorderState$1$1(this.$providerRepository, continuation);
        modelGroupsScreenKt$ModelGroupsScreen$reorderState$1$1.L$0 = lazyListItemInfo;
        modelGroupsScreenKt$ModelGroupsScreen$reorderState$1$1.L$1 = lazyListItemInfo2;
        return modelGroupsScreenKt$ModelGroupsScreen$reorderState$1$1.invokeSuspend(Unit.INSTANCE);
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
                if (StringsKt.startsWith$default(fromKey, "agent_entry:", false, 2, (Object) null) && StringsKt.startsWith$default(toKey, "agent_entry:", false, 2, (Object) null)) {
                    String fromKey2 = StringsKt.removePrefix(fromKey, "agent_entry:");
                    String toKey2 = StringsKt.removePrefix(toKey, "agent_entry:");
                    List cur = CollectionsKt.toList(((ProviderConfig) this.$providerRepository.getConfig().getValue()).getAgentLoopModelEntryIds());
                    int fromIdx = cur.indexOf(fromKey2);
                    int toIdx = cur.indexOf(toKey2);
                    if (fromIdx < 0 || toIdx < 0) {
                        return Unit.INSTANCE;
                    }
                    List newOrder = CollectionsKt.toMutableList(cur);
                    newOrder.add(toIdx, newOrder.remove(fromIdx));
                    this.$providerRepository.reorderAgentLoopEntries(newOrder);
                } else if (StringsKt.startsWith$default(fromKey, "agent_group:", false, 2, (Object) null) && StringsKt.startsWith$default(toKey, "agent_group:", false, 2, (Object) null)) {
                    String fromKey3 = StringsKt.removePrefix(fromKey, "agent_group:");
                    String toKey3 = StringsKt.removePrefix(toKey, "agent_group:");
                    List cur2 = CollectionsKt.toList(((ProviderConfig) this.$providerRepository.getConfig().getValue()).getAgentLoopGroupIds());
                    int fromIdx2 = cur2.indexOf(fromKey3);
                    int toIdx2 = cur2.indexOf(toKey3);
                    if (fromIdx2 < 0 || toIdx2 < 0) {
                        return Unit.INSTANCE;
                    }
                    List newOrder2 = CollectionsKt.toMutableList(cur2);
                    newOrder2.add(toIdx2, newOrder2.remove(fromIdx2));
                    this.$providerRepository.reorderAgentLoopGroups(newOrder2);
                } else if (StringsKt.startsWith$default(fromKey, "group:", false, 2, (Object) null) && StringsKt.startsWith$default(toKey, "group:", false, 2, (Object) null)) {
                    Object fromKey4 = StringsKt.removePrefix(fromKey, "group:");
                    Object toKey4 = StringsKt.removePrefix(toKey, "group:");
                    Iterable $this$map$iv = ((ProviderConfig) this.$providerRepository.getConfig().getValue()).getModelGroups();
                    Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        ModelGroup it = (ModelGroup) item$iv$iv;
                        destination$iv$iv.add(it.getId());
                    }
                    List cur3 = (List) destination$iv$iv;
                    int fromIdx3 = cur3.indexOf(fromKey4);
                    int toIdx3 = cur3.indexOf(toKey4);
                    if (fromIdx3 < 0 || toIdx3 < 0) {
                        return Unit.INSTANCE;
                    }
                    List newOrder3 = CollectionsKt.toMutableList(cur3);
                    newOrder3.add(toIdx3, newOrder3.remove(fromIdx3));
                    this.$providerRepository.reorderModelGroups(newOrder3);
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
