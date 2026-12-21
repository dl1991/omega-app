package com.openminis.app.ui.settings.backup;

import com.openminis.app.backup.remote.RcloneBackendCatalog;
import com.openminis.app.backup.remote.RcloneBridge;
import com.openminis.app.backup.remote.RcloneBrowser;
import com.openminis.app.backup.remote.RcloneRemoteStore;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: RcloneDestinationsViewModel.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/ui/settings/backup/RcloneDestinationsViewModel$BrowseState;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.backup.RcloneDestinationsViewModel$connectAndBrowse$1$candidate$1", f = "RcloneDestinationsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class RcloneDestinationsViewModel$connectAndBrowse$1$candidate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RcloneDestinationsViewModel.BrowseState>, Object> {
    final /* synthetic */ boolean $allowInsecureTLS;
    final /* synthetic */ String $backend;
    final /* synthetic */ String $displayName;
    final /* synthetic */ String $startPath;
    final /* synthetic */ Map<String, String> $values;
    int label;
    final /* synthetic */ RcloneDestinationsViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RcloneDestinationsViewModel$connectAndBrowse$1$candidate$1(Map<String, String> map, String str, boolean z, RcloneDestinationsViewModel rcloneDestinationsViewModel, String str2, String str3, Continuation<? super RcloneDestinationsViewModel$connectAndBrowse$1$candidate$1> continuation) {
        super(2, continuation);
        this.$values = map;
        this.$backend = str;
        this.$allowInsecureTLS = z;
        this.this$0 = rcloneDestinationsViewModel;
        this.$displayName = str2;
        this.$startPath = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RcloneDestinationsViewModel$connectAndBrowse$1$candidate$1(this.$values, this.$backend, this.$allowInsecureTLS, this.this$0, this.$displayName, this.$startPath, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RcloneDestinationsViewModel.BrowseState> continuation) {
        return ((RcloneDestinationsViewModel$connectAndBrowse$1$candidate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007a  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Iterable fields;
        Object element$iv;
        RcloneBackendCatalog.Field it;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                Map<String, String> map = this.$values;
                String str = this.$backend;
                LinkedHashMap result$iv = new LinkedHashMap();
                Iterator<Map.Entry<String, String>> it2 = map.entrySet().iterator();
                while (true) {
                    boolean z2 = true;
                    if (!it2.hasNext()) {
                        LinkedHashMap nonSecret = result$iv;
                        String secretKeyName = Intrinsics.areEqual(this.$backend, "s3") ? "secret_access_key" : "pass";
                        String secret = this.$values.get(secretKeyName);
                        RcloneBridge rcloneBridge = RcloneBridge.INSTANCE;
                        if (!this.$allowInsecureTLS) {
                            Iterable $this$any$iv = this.this$0.store.getRemotes();
                            if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                                z = false;
                            } else {
                                Iterator it3 = $this$any$iv.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        Object element$iv2 = it3.next();
                                        RcloneRemoteStore.Remote it4 = (RcloneRemoteStore.Remote) element$iv2;
                                        if (it4.getAllowInsecureTLS()) {
                                            z = true;
                                        }
                                    } else {
                                        z = false;
                                    }
                                }
                            }
                            if (!z) {
                                z2 = false;
                            }
                        }
                        rcloneBridge.setInsecureTLS(z2);
                        this.this$0.registerEphemeral(this.$displayName, this.$backend, nonSecret, secret, this.$allowInsecureTLS);
                        RcloneRemoteStore.Remote remote = new RcloneRemoteStore.Remote(this.$displayName, this.$backend, (Map) nonSecret, this.$startPath, 0L, false, this.$allowInsecureTLS, 48, (DefaultConstructorMarker) null);
                        return new RcloneDestinationsViewModel.BrowseState(remote, this.$startPath, RcloneBrowser.INSTANCE.listDirectories(remote, this.$startPath), false, 8, null);
                    }
                    Map.Entry<String, String> next = it2.next();
                    String key = next.getKey();
                    RcloneBackendCatalog.Backend backend = RcloneBackendCatalog.INSTANCE.backend(str);
                    if (backend != null && (fields = backend.getFields()) != null) {
                        Iterable $this$firstOrNull$iv = fields;
                        Iterator it5 = $this$firstOrNull$iv.iterator();
                        do {
                            if (it5.hasNext()) {
                                element$iv = it5.next();
                                it = (RcloneBackendCatalog.Field) element$iv;
                            } else {
                                element$iv = null;
                            }
                            RcloneBackendCatalog.Field field = (RcloneBackendCatalog.Field) element$iv;
                            z2 = field == null && field.isSecret();
                        } while (!Intrinsics.areEqual(it.getKey(), key));
                        RcloneBackendCatalog.Field field2 = (RcloneBackendCatalog.Field) element$iv;
                        if (field2 == null) {
                        }
                    }
                    if (!z2) {
                        result$iv.put(next.getKey(), next.getValue());
                    }
                }
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
