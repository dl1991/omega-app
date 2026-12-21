package com.openminis.app.ui.settings;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ProviderDetailScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$10$3$2$1$1", f = "ProviderDetailScreen.kt", i = {0}, l = {733}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
final class ProviderDetailScreenKt$ProviderDetailScreen$9$10$3$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $detailContext;
    final /* synthetic */ ProviderInstance $instance;
    final /* synthetic */ ProviderRepository $providerRepository;
    final /* synthetic */ MutableState<Boolean> $testingAll$delegate;
    final /* synthetic */ MutableState<Set<String>> $testingIds$delegate;
    final /* synthetic */ List<ModelEntry> $visibleEntries;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProviderDetailScreenKt$ProviderDetailScreen$9$10$3$2$1$1(List<ModelEntry> list, MutableState<Set<String>> mutableState, Context context, ProviderRepository providerRepository, ProviderInstance providerInstance, MutableState<Boolean> mutableState2, Continuation<? super ProviderDetailScreenKt$ProviderDetailScreen$9$10$3$2$1$1> continuation) {
        super(2, continuation);
        this.$visibleEntries = list;
        this.$testingIds$delegate = mutableState;
        this.$detailContext = context;
        this.$providerRepository = providerRepository;
        this.$instance = providerInstance;
        this.$testingAll$delegate = mutableState2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Continuation<Unit> providerDetailScreenKt$ProviderDetailScreen$9$10$3$2$1$1 = new ProviderDetailScreenKt$ProviderDetailScreen$9$10$3$2$1$1(this.$visibleEntries, this.$testingIds$delegate, this.$detailContext, this.$providerRepository, this.$instance, this.$testingAll$delegate, continuation);
        providerDetailScreenKt$ProviderDetailScreen$9$10$3$2$1$1.L$0 = obj;
        return providerDetailScreenKt$ProviderDetailScreen$9$10$3$2$1$1;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0143 A[Catch: all -> 0x017e, TRY_LEAVE, TryCatch #2 {all -> 0x017e, blocks: (B:29:0x013d, B:31:0x0143, B:27:0x0115, B:28:0x0123), top: B:50:0x013d }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0166 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x0167  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0123 -> B:50:0x013d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0167 -> B:35:0x016b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r33) {
        /*
            Method dump skipped, instruction units count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$10$3$2$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
