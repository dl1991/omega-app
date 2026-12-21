package com.openminis.app.ui.sandbox;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import java.io.File;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: MirrorSettingsScreen.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0002J\u000e\u0010,\u001a\u00020-2\u0006\u0010*\u001a\u00020+J\u0018\u0010.\u001a\u00020-2\u0006\u0010*\u001a\u00020+2\u0006\u0010/\u001a\u00020\u000fH\u0002J\u000e\u00100\u001a\u00020-2\u0006\u0010*\u001a\u00020+J\u0016\u00101\u001a\u00020-2\u0006\u0010*\u001a\u00020+2\u0006\u0010/\u001a\u00020\u000fJ\u0010\u00104\u001a\u00020\u00112\u0006\u00105\u001a\u000206H\u0002J\u0016\u00107\u001a\u00020-2\u0006\u0010*\u001a\u00020+2\u0006\u00105\u001a\u000206J\u001e\u00108\u001a\u00020-2\u0006\u0010*\u001a\u00020+2\u0006\u0010/\u001a\u00020\u000f2\u0006\u00109\u001a\u00020\u0017J\u000e\u0010:\u001a\u00020-2\u0006\u0010*\u001a\u00020+J\u000e\u0010;\u001a\u00020-2\u0006\u0010*\u001a\u00020+J\u0010\u0010<\u001a\u0004\u0018\u0001062\u0006\u0010/\u001a\u00020\u000fJ\u0010\u0010=\u001a\u0004\u0018\u00010\u00112\u0006\u0010/\u001a\u00020\u000fJ\u000e\u0010>\u001a\u00020\u00172\u0006\u0010/\u001a\u00020\u000fJ\u0010\u0010?\u001a\u00020@2\u0006\u0010*\u001a\u00020+H\u0002J\u0018\u0010A\u001a\u00020-2\u0006\u0010*\u001a\u00020+2\u0006\u0010/\u001a\u00020\u000fH\u0002J\u0018\u0010B\u001a\u00020-2\u0006\u0010*\u001a\u00020+2\u0006\u0010/\u001a\u00020\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u001d\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00170\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R+\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00178F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR+\u0010!\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020 8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010\u001f\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u000e\u0010'\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00102\u001a\b\u0012\u0004\u0012\u00020\u001103X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006C"}, d2 = {"Lcom/openminis/app/ui/sandbox/MirrorSpeedTestViewModel;", "", "<init>", "()V", "TAG", "", "PREFS", "httpClient", "Lokhttp3/OkHttpClient;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "currentJob", "Lkotlinx/coroutines/Job;", "results", "Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "Lcom/openminis/app/ui/sandbox/MirrorCategory;", "", "Lcom/openminis/app/ui/sandbox/MirrorTestResult;", "getResults", "()Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "selectedMirrorId", "getSelectedMirrorId", "useCustomMirror", "", "getUseCustomMirror", "<set-?>", "isTesting", "()Z", "setTesting", "(Z)V", "isTesting$delegate", "Landroidx/compose/runtime/MutableState;", "", "testProgress", "getTestProgress", "()F", "setTestProgress", "(F)V", "testProgress$delegate", "loaded", "prefs", "Landroid/content/SharedPreferences;", "context", "Landroid/content/Context;", "ensureLoaded", "", "persist", "category", "runAllTests", "runTest", "latencyComparator", "Ljava/util/Comparator;", "testMirror", "mirror", "Lcom/openminis/app/ui/sandbox/MirrorEntry;", "selectMirror", "setUseCustom", "enabled", "applyAllActiveMirrors", "autoDetectOnceIfNeeded", "selectedMirror", "fastestResult", "isActive", "rootfsDataDir", "Ljava/io/File;", "applyMirror", "restoreOfficial", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MirrorSpeedTestViewModel {
    private static final String PREFS = "mirror_settings";
    private static final String TAG = "MirrorSpeedTest";
    private static volatile Job currentJob;
    private static volatile boolean loaded;
    public static final MirrorSpeedTestViewModel INSTANCE = new MirrorSpeedTestViewModel();
    private static final OkHttpClient httpClient = new OkHttpClient.Builder().connectTimeout(5, TimeUnit.SECONDS).readTimeout(5, TimeUnit.SECONDS).callTimeout(8, TimeUnit.SECONDS).build();
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
    private static final SnapshotStateMap<MirrorCategory, List<MirrorTestResult>> results = SnapshotStateKt.mutableStateMapOf();
    private static final SnapshotStateMap<MirrorCategory, String> selectedMirrorId = SnapshotStateKt.mutableStateMapOf();
    private static final SnapshotStateMap<MirrorCategory, Boolean> useCustomMirror = SnapshotStateKt.mutableStateMapOf();

    /* JADX INFO: renamed from: isTesting$delegate, reason: from kotlin metadata */
    private static final MutableState isTesting = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: testProgress$delegate, reason: from kotlin metadata */
    private static final MutableState testProgress = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(0.0f), null, 2, null);
    private static final Comparator<MirrorTestResult> latencyComparator = new Comparator() { // from class: com.openminis.app.ui.sandbox.MirrorSpeedTestViewModel$$ExternalSyntheticLambda0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return MirrorSpeedTestViewModel.latencyComparator$lambda$2((MirrorTestResult) obj, (MirrorTestResult) obj2);
        }
    };
    public static final int $stable = 8;

    /* JADX INFO: compiled from: MirrorSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MirrorCategory.values().length];
            try {
                iArr[MirrorCategory.ALPINE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[MirrorCategory.PIP.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[MirrorCategory.NPM.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private MirrorSpeedTestViewModel() {
    }

    public final SnapshotStateMap<MirrorCategory, List<MirrorTestResult>> getResults() {
        return results;
    }

    public final SnapshotStateMap<MirrorCategory, String> getSelectedMirrorId() {
        return selectedMirrorId;
    }

    public final SnapshotStateMap<MirrorCategory, Boolean> getUseCustomMirror() {
        return useCustomMirror;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTesting(boolean z) {
        MutableState $this$setValue$iv = isTesting;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final boolean isTesting() {
        State $this$getValue$iv = isTesting;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTestProgress(float f) {
        MutableState $this$setValue$iv = testProgress;
        $this$setValue$iv.setValue(Float.valueOf(f));
    }

    public final float getTestProgress() {
        State $this$getValue$iv = testProgress;
        return ((Number) $this$getValue$iv.getValue()).floatValue();
    }

    private final SharedPreferences prefs(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(PREFS, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    public final void ensureLoaded(Context context) {
        MirrorEntry entry;
        Intrinsics.checkNotNullParameter(context, "context");
        if (loaded) {
            return;
        }
        synchronized (this) {
            if (loaded) {
                return;
            }
            SharedPreferences p = INSTANCE.prefs(context);
            for (MirrorCategory cat : MirrorCategory.getEntries()) {
                String savedUrl = p.getString("mirror.selected." + cat.getKey(), null);
                if (savedUrl != null && (entry = MirrorCatalog.INSTANCE.findByBaseURL(savedUrl)) != null) {
                    selectedMirrorId.put(cat, entry.getId());
                }
                useCustomMirror.put(cat, Boolean.valueOf(p.getBoolean("mirror.useCustom." + cat.getKey(), false)));
            }
            loaded = true;
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void persist(Context context, MirrorCategory category) {
        SharedPreferences p = prefs(context);
        SharedPreferences.Editor editor = p.edit();
        String mirrorId = selectedMirrorId.get(category);
        MirrorEntry entry = mirrorId != null ? MirrorCatalog.INSTANCE.findById(mirrorId) : null;
        if (entry != null) {
            editor.putString("mirror.selected." + category.getKey(), entry.getBaseURL());
        }
        editor.putBoolean("mirror.useCustom." + category.getKey(), Intrinsics.areEqual((Object) useCustomMirror.get(category), (Object) true));
        editor.apply();
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.sandbox.MirrorSpeedTestViewModel$runAllTests$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MirrorSettingsScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.sandbox.MirrorSpeedTestViewModel$runAllTests$1", f = "MirrorSettingsScreen.kt", i = {0, 1, 1, 1, 2, 2, 2, 3}, l = {249, 264, 268, 272}, m = "invokeSuspend", n = {"$this$launch", "perCategory", "total", "completed", "perCategory", "total", "completed", "sorted"}, s = {"L$0", "L$0", "I$0", "I$1", "L$0", "I$0", "I$1", "L$0"})
    static final class C19031 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19031(Context context, Continuation<? super C19031> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C19031 c19031 = new C19031(this.$context, continuation);
            c19031.L$0 = obj;
            return c19031;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19031) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.sandbox.MirrorSpeedTestViewModel$runAllTests$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: MirrorSettingsScreen.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.ui.sandbox.MirrorSpeedTestViewModel$runAllTests$1$1", f = "MirrorSettingsScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C02661 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;

            C02661(Continuation<? super C02661> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02661(continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C02661) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        MirrorSpeedTestViewModel.INSTANCE.setTesting(true);
                        MirrorSpeedTestViewModel.INSTANCE.setTestProgress(0.0f);
                        MirrorSpeedTestViewModel.INSTANCE.getResults().clear();
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:21:0x00ea  */
        /* JADX WARN: Code duplicated, block: B:23:0x0104 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:24:0x0105  */
        /* JADX WARN: Code duplicated, block: B:27:0x011f  */
        /* JADX WARN: Code duplicated, block: B:31:0x0159 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:32:0x015a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x015a -> B:19:0x00e4). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r24) {
            /*
                Method dump skipped, instruction units count: 580
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.sandbox.MirrorSpeedTestViewModel.C19031.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.sandbox.MirrorSpeedTestViewModel$runAllTests$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: MirrorSettingsScreen.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.ui.sandbox.MirrorSpeedTestViewModel$runAllTests$1$3", f = "MirrorSettingsScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ float $progress;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(float f, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.$progress = f;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.$progress, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        MirrorSpeedTestViewModel.INSTANCE.setTestProgress(this.$progress);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.sandbox.MirrorSpeedTestViewModel$runAllTests$1$4, reason: invalid class name */
        /* JADX INFO: compiled from: MirrorSettingsScreen.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.ui.sandbox.MirrorSpeedTestViewModel$runAllTests$1$4", f = "MirrorSettingsScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Context $context;
            final /* synthetic */ Map<MirrorCategory, List<MirrorTestResult>> $sorted;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass4(Map<MirrorCategory, ? extends List<MirrorTestResult>> map, Context context, Continuation<? super AnonymousClass4> continuation) {
                super(2, continuation);
                this.$sorted = map;
                this.$context = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass4(this.$sorted, this.$context, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        MirrorSpeedTestViewModel.INSTANCE.getResults().clear();
                        MirrorSpeedTestViewModel.INSTANCE.getResults().putAll(this.$sorted);
                        for (MirrorCategory cat : MirrorCategory.getEntries()) {
                            if (MirrorSpeedTestViewModel.INSTANCE.getSelectedMirrorId().get(cat) == null) {
                                Iterable iterable = (List) this.$sorted.get(cat);
                                Object obj2 = null;
                                if (iterable != null) {
                                    Iterable $this$firstOrNull$iv = iterable;
                                    for (Object element$iv : $this$firstOrNull$iv) {
                                        MirrorTestResult it = (MirrorTestResult) element$iv;
                                        if (it.isSuccess()) {
                                            obj2 = element$iv;
                                            obj2 = (MirrorTestResult) obj2;
                                        }
                                    }
                                    obj2 = (MirrorTestResult) obj2;
                                }
                                MirrorTestResult mirrorTestResult = obj2;
                                if (mirrorTestResult != 0) {
                                    MirrorSpeedTestViewModel.INSTANCE.getSelectedMirrorId().put(cat, mirrorTestResult.getMirror().getId());
                                    MirrorSpeedTestViewModel.INSTANCE.persist(this.$context, cat);
                                }
                            }
                        }
                        MirrorSpeedTestViewModel.INSTANCE.setTesting(false);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    public final void runAllTests(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Job job = currentJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        currentJob = BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C19031(context, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.sandbox.MirrorSpeedTestViewModel$runTest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MirrorSettingsScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.sandbox.MirrorSpeedTestViewModel$runTest$1", f = "MirrorSettingsScreen.kt", i = {0, 1, 1, 1, 2, 2, 2}, l = {296, 306, 311, 315}, m = "invokeSuspend", n = {"$this$launch", "list", "total", "completed", "list", "total", "completed"}, s = {"L$0", "L$0", "I$0", "I$1", "L$0", "I$0", "I$1"})
    static final class C19041 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MirrorCategory $category;
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19041(MirrorCategory mirrorCategory, Continuation<? super C19041> continuation) {
            super(2, continuation);
            this.$category = mirrorCategory;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C19041 c19041 = new C19041(this.$category, continuation);
            c19041.L$0 = obj;
            return c19041;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19041) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.sandbox.MirrorSpeedTestViewModel$runTest$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: MirrorSettingsScreen.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.ui.sandbox.MirrorSpeedTestViewModel$runTest$1$1", f = "MirrorSettingsScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C02671 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;

            C02671(Continuation<? super C02671> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02671(continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C02671) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        MirrorSpeedTestViewModel.INSTANCE.setTesting(true);
                        MirrorSpeedTestViewModel.INSTANCE.setTestProgress(0.0f);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:17:0x00a6 A[LOOP:1: B:15:0x00a0->B:17:0x00a6, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:20:0x00e5 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:21:0x00e6  */
        /* JADX WARN: Code duplicated, block: B:25:0x00ff  */
        /* JADX WARN: Code duplicated, block: B:28:0x012f A[LOOP:0: B:23:0x00f9->B:28:0x012f, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:32:0x015b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:33:0x015c  */
        /* JADX WARN: Code duplicated, block: B:37:0x012e A[SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object $result2;
            CoroutineScope $this$launch;
            int total;
            int completed;
            List list;
            Collection destination$iv$iv;
            Object objAwaitAll;
            int total2;
            List list2;
            Object $result3;
            Object $result4;
            List list3;
            Iterator it;
            List sorted;
            int completed2;
            float p;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    $result2 = $result;
                    CoroutineScope $this$launch2 = (CoroutineScope) this.L$0;
                    this.L$0 = $this$launch2;
                    this.label = 1;
                    if (BuildersKt.withContext(Dispatchers.getMain(), new C02671(null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $this$launch = $this$launch2;
                    List<MirrorEntry> listMirrors = MirrorCatalog.INSTANCE.mirrors(this.$category);
                    total = listMirrors.size();
                    completed = 0;
                    list = new ArrayList();
                    List<MirrorEntry> $this$map$iv = listMirrors;
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        MirrorEntry mirror = (MirrorEntry) item$iv$iv;
                        destination$iv$iv.add(BuildersKt__Builders_commonKt.async$default($this$launch, null, null, new MirrorSpeedTestViewModel$runTest$1$deferred$1$1(mirror, null), 3, null));
                    }
                    List deferred = (List) destination$iv$iv;
                    this.L$0 = list;
                    this.I$0 = total;
                    this.I$1 = 0;
                    this.label = 2;
                    objAwaitAll = AwaitKt.awaitAll(deferred, this);
                    if (objAwaitAll == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    total2 = total;
                    list2 = list;
                    $result3 = $result2;
                    $result4 = objAwaitAll;
                    List results = (List) $result4;
                    list3 = list2;
                    it = results.iterator();
                    while (it.hasNext()) {
                        MirrorTestResult r = (MirrorTestResult) it.next();
                        completed2 = completed + 1;
                        list3.add(r);
                        p = completed2 / total2;
                        this.L$0 = list3;
                        this.L$1 = it;
                        this.I$0 = total2;
                        this.I$1 = completed2;
                        this.label = 3;
                        if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(p, null), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        completed = completed2;
                    }
                    sorted = CollectionsKt.sortedWith(list3, MirrorSpeedTestViewModel.latencyComparator);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 4;
                    if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass3(this.$category, sorted, null), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    $result2 = $result;
                    CoroutineScope $this$launch3 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure($result2);
                    $this$launch = $this$launch3;
                    List<MirrorEntry> listMirrors2 = MirrorCatalog.INSTANCE.mirrors(this.$category);
                    total = listMirrors2.size();
                    completed = 0;
                    list = new ArrayList();
                    List<MirrorEntry> $this$map$iv2 = listMirrors2;
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                    while (r17.hasNext()) {
                        MirrorEntry mirror2 = (MirrorEntry) item$iv$iv;
                        destination$iv$iv.add(BuildersKt__Builders_commonKt.async$default($this$launch, null, null, new MirrorSpeedTestViewModel$runTest$1$deferred$1$1(mirror2, null), 3, null));
                    }
                    List deferred2 = (List) destination$iv$iv;
                    this.L$0 = list;
                    this.I$0 = total;
                    this.I$1 = 0;
                    this.label = 2;
                    objAwaitAll = AwaitKt.awaitAll(deferred2, this);
                    if (objAwaitAll == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    total2 = total;
                    list2 = list;
                    $result3 = $result2;
                    $result4 = objAwaitAll;
                    List results2 = (List) $result4;
                    list3 = list2;
                    it = results2.iterator();
                    while (it.hasNext()) {
                        MirrorTestResult r2 = (MirrorTestResult) it.next();
                        completed2 = completed + 1;
                        list3.add(r2);
                        p = completed2 / total2;
                        this.L$0 = list3;
                        this.L$1 = it;
                        this.I$0 = total2;
                        this.I$1 = completed2;
                        this.label = 3;
                        if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(p, null), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        completed = completed2;
                    }
                    sorted = CollectionsKt.sortedWith(list3, MirrorSpeedTestViewModel.latencyComparator);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 4;
                    if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass3(this.$category, sorted, null), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    $result4 = $result;
                    int completed3 = this.I$1;
                    total2 = this.I$0;
                    list2 = (List) this.L$0;
                    ResultKt.throwOnFailure($result4);
                    completed = completed3;
                    $result3 = $result4;
                    List results3 = (List) $result4;
                    list3 = list2;
                    it = results3.iterator();
                    while (it.hasNext()) {
                        MirrorTestResult r3 = (MirrorTestResult) it.next();
                        completed2 = completed + 1;
                        list3.add(r3);
                        p = completed2 / total2;
                        this.L$0 = list3;
                        this.L$1 = it;
                        this.I$0 = total2;
                        this.I$1 = completed2;
                        this.label = 3;
                        if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(p, null), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        completed = completed2;
                    }
                    sorted = CollectionsKt.sortedWith(list3, MirrorSpeedTestViewModel.latencyComparator);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 4;
                    if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass3(this.$category, sorted, null), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 3:
                    int completed4 = this.I$1;
                    total2 = this.I$0;
                    it = (Iterator) this.L$1;
                    list3 = (List) this.L$0;
                    ResultKt.throwOnFailure($result);
                    completed = completed4;
                    $result3 = $result;
                    while (it.hasNext()) {
                        MirrorTestResult r4 = (MirrorTestResult) it.next();
                        completed2 = completed + 1;
                        list3.add(r4);
                        p = completed2 / total2;
                        this.L$0 = list3;
                        this.L$1 = it;
                        this.I$0 = total2;
                        this.I$1 = completed2;
                        this.label = 3;
                        if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(p, null), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        completed = completed2;
                    }
                    sorted = CollectionsKt.sortedWith(list3, MirrorSpeedTestViewModel.latencyComparator);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 4;
                    if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass3(this.$category, sorted, null), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 4:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.sandbox.MirrorSpeedTestViewModel$runTest$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: MirrorSettingsScreen.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.ui.sandbox.MirrorSpeedTestViewModel$runTest$1$2", f = "MirrorSettingsScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ float $p;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(float f, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$p = f;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$p, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        MirrorSpeedTestViewModel.INSTANCE.setTestProgress(this.$p);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.sandbox.MirrorSpeedTestViewModel$runTest$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: MirrorSettingsScreen.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.ui.sandbox.MirrorSpeedTestViewModel$runTest$1$3", f = "MirrorSettingsScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ MirrorCategory $category;
            final /* synthetic */ List<MirrorTestResult> $sorted;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(MirrorCategory mirrorCategory, List<MirrorTestResult> list, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.$category = mirrorCategory;
                this.$sorted = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.$category, this.$sorted, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        MirrorSpeedTestViewModel.INSTANCE.getResults().put(this.$category, this.$sorted);
                        MirrorSpeedTestViewModel.INSTANCE.setTesting(false);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    public final void runTest(Context context, MirrorCategory category) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(category, "category");
        Job job = currentJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        currentJob = BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C19041(category, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int latencyComparator$lambda$2(MirrorTestResult a, MirrorTestResult b) {
        if (a.getLatencyMs() != null && b.getLatencyMs() != null) {
            return Intrinsics.compare(a.getLatencyMs().intValue(), b.getLatencyMs().intValue());
        }
        if (a.getLatencyMs() == null || b.getLatencyMs() != null) {
            return (a.getLatencyMs() != null || b.getLatencyMs() == null) ? 0 : 1;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MirrorTestResult testMirror(MirrorEntry mirror) {
        MirrorTestResult mirrorTestResult;
        try {
            Request req = new Request.Builder().url(mirror.getTestURL()).head().build();
            long start = System.nanoTime();
            Response responseExecute = httpClient.newCall(req).execute();
            try {
                Response resp = responseExecute;
                int elapsedMs = (int) ((System.nanoTime() - start) / 1000000);
                if (resp.code() >= 400) {
                    mirrorTestResult = new MirrorTestResult(mirror, null, "HTTP " + resp.code());
                } else {
                    mirrorTestResult = new MirrorTestResult(mirror, Integer.valueOf(elapsedMs), null);
                }
                CloseableKt.closeFinally(responseExecute, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(responseExecute, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            mirrorTestResult = new MirrorTestResult(mirror, null, message);
        }
        return mirrorTestResult;
    }

    public final void selectMirror(Context context, MirrorEntry mirror) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mirror, "mirror");
        selectedMirrorId.put(mirror.getCategory(), mirror.getId());
        persist(context, mirror.getCategory());
        if (Intrinsics.areEqual((Object) useCustomMirror.get(mirror.getCategory()), (Object) true)) {
            applyMirror(context, mirror.getCategory());
        }
    }

    public final void setUseCustom(Context context, MirrorCategory category, boolean enabled) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(category, "category");
        useCustomMirror.put(category, Boolean.valueOf(enabled));
        persist(context, category);
        if (enabled) {
            applyMirror(context, category);
        } else {
            restoreOfficial(context, category);
        }
    }

    public final void applyAllActiveMirrors(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ensureLoaded(context);
        for (MirrorCategory category : MirrorCategory.getEntries()) {
            if (Intrinsics.areEqual((Object) useCustomMirror.get(category), (Object) true) && selectedMirrorId.get(category) != null) {
                applyMirror(context, category);
            }
        }
    }

    public final void autoDetectOnceIfNeeded(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ensureLoaded(context);
        SharedPreferences p = prefs(context);
        if (p.getBoolean("rootfs.freshInstall", false)) {
            p.edit().remove("rootfs.freshInstall").apply();
            Log.i(TAG, "Fresh rootfs detected — running auto mirror detection");
            BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass1(context, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.sandbox.MirrorSpeedTestViewModel$autoDetectOnceIfNeeded$1, reason: invalid class name */
    /* JADX INFO: compiled from: MirrorSettingsScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.sandbox.MirrorSpeedTestViewModel$autoDetectOnceIfNeeded$1", f = "MirrorSettingsScreen.kt", i = {}, l = {401, 402}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0053 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    MirrorSpeedTestViewModel.INSTANCE.runAllTests(this.$context);
                    Job job = MirrorSpeedTestViewModel.currentJob;
                    if (job != null) {
                        this.label = 1;
                        if (job.join(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    this.label = 2;
                    if (BuildersKt.withContext(Dispatchers.getMain(), new C02651(this.$context, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    this.label = 2;
                    if (BuildersKt.withContext(Dispatchers.getMain(), new C02651(this.$context, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.sandbox.MirrorSpeedTestViewModel$autoDetectOnceIfNeeded$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: MirrorSettingsScreen.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.ui.sandbox.MirrorSpeedTestViewModel$autoDetectOnceIfNeeded$1$1", f = "MirrorSettingsScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C02651 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Context $context;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C02651(Context context, Continuation<? super C02651> continuation) {
                super(2, continuation);
                this.$context = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02651(this.$context, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C02651) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object element$iv;
                MirrorTestResult fastest;
                MirrorTestResult it;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        for (MirrorCategory cat : MirrorCategory.getEntries()) {
                            Iterable iterable = (List) MirrorSpeedTestViewModel.INSTANCE.getResults().get(cat);
                            if (iterable != null) {
                                Iterable $this$firstOrNull$iv = iterable;
                                Iterator it2 = $this$firstOrNull$iv.iterator();
                                do {
                                    if (it2.hasNext()) {
                                        element$iv = it2.next();
                                        it = (MirrorTestResult) element$iv;
                                    } else {
                                        element$iv = null;
                                    }
                                    fastest = (MirrorTestResult) element$iv;
                                    if (fastest != null && !fastest.getMirror().isOfficial()) {
                                        MirrorSpeedTestViewModel.INSTANCE.getSelectedMirrorId().put(cat, fastest.getMirror().getId());
                                        MirrorSpeedTestViewModel.INSTANCE.getUseCustomMirror().put(cat, Boxing.boxBoolean(true));
                                        MirrorSpeedTestViewModel.INSTANCE.persist(this.$context, cat);
                                        MirrorSpeedTestViewModel.INSTANCE.applyMirror(this.$context, cat);
                                    }
                                } while (!it.isSuccess());
                                fastest = (MirrorTestResult) element$iv;
                                if (fastest != null) {
                                    MirrorSpeedTestViewModel.INSTANCE.getSelectedMirrorId().put(cat, fastest.getMirror().getId());
                                    MirrorSpeedTestViewModel.INSTANCE.getUseCustomMirror().put(cat, Boxing.boxBoolean(true));
                                    MirrorSpeedTestViewModel.INSTANCE.persist(this.$context, cat);
                                    MirrorSpeedTestViewModel.INSTANCE.applyMirror(this.$context, cat);
                                }
                            }
                        }
                        Log.i(MirrorSpeedTestViewModel.TAG, "Auto mirror detection applied");
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    public final MirrorEntry selectedMirror(MirrorCategory category) {
        Intrinsics.checkNotNullParameter(category, "category");
        String id = selectedMirrorId.get(category);
        if (id == null) {
            return null;
        }
        return MirrorCatalog.INSTANCE.findById(id);
    }

    public final MirrorTestResult fastestResult(MirrorCategory category) {
        Intrinsics.checkNotNullParameter(category, "category");
        Iterable iterable = (List) results.get(category);
        Object obj = null;
        if (iterable == null) {
            return null;
        }
        Iterable $this$firstOrNull$iv = iterable;
        for (Object element$iv : $this$firstOrNull$iv) {
            MirrorTestResult it = (MirrorTestResult) element$iv;
            if (it.isSuccess()) {
                obj = element$iv;
                break;
            }
        }
        return (MirrorTestResult) obj;
    }

    public final boolean isActive(MirrorCategory category) {
        Intrinsics.checkNotNullParameter(category, "category");
        return Intrinsics.areEqual((Object) useCustomMirror.get(category), (Object) true) && selectedMirrorId.get(category) != null;
    }

    private final File rootfsDataDir(Context context) {
        return new File(context.getApplicationContext().getFilesDir(), "alpine-rootfs");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyMirror(Context context, MirrorCategory category) {
        String content;
        String host = "";
        MirrorEntry mirror = selectedMirror(category);
        if (mirror == null) {
            return;
        }
        File dataDir = rootfsDataDir(context);
        File configFile = new File(dataDir, category.getConfigPath());
        File bakFile = new File(dataDir, category.getConfigPath() + ".bak");
        try {
            if (!bakFile.exists() && configFile.exists()) {
                FilesKt.copyTo$default(configFile, bakFile, false, 0, 4, null);
                Log.i(TAG, "Backed up " + category.getConfigPath() + " -> .bak");
            }
        } catch (Exception e) {
            Log.w(TAG, "Failed to backup " + category.getConfigPath() + ": " + e.getMessage());
        }
        switch (WhenMappings.$EnumSwitchMapping$0[category.ordinal()]) {
            case 1:
                content = mirror.getBaseURL() + "v3.21/main\n" + mirror.getBaseURL() + "v3.21/community\n";
                break;
            case 2:
                try {
                    String host2 = new URI(mirror.getBaseURL()).getHost();
                    if (host2 != null) {
                        host = host2;
                    }
                } catch (Exception e2) {
                }
                content = StringsKt.trimIndent("\n                [global]\n                break-system-packages = true\n                index-url = " + mirror.getBaseURL() + "\n                trusted-host = " + host + "\n\n                ");
                break;
            case 3:
                content = "registry=" + mirror.getBaseURL() + StringUtils.LF;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        try {
            File parentFile = configFile.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FilesKt.writeText$default(configFile, content, null, 2, null);
            Log.i(TAG, "Applied mirror " + mirror.getName() + " to " + category.getConfigPath());
        } catch (Exception e3) {
            Log.e(TAG, "Failed to write " + category.getConfigPath() + ": " + e3.getMessage());
        }
    }

    private final void restoreOfficial(Context context, MirrorCategory category) {
        File dataDir = rootfsDataDir(context);
        File configFile = new File(dataDir, category.getConfigPath());
        File bakFile = new File(dataDir, category.getConfigPath() + ".bak");
        if (!bakFile.exists()) {
            Log.i(TAG, "No .bak for " + category.getConfigPath() + ", skipping restore");
            return;
        }
        try {
            if (configFile.exists()) {
                configFile.delete();
            }
            FilesKt.copyTo$default(bakFile, configFile, true, 0, 4, null);
            Log.i(TAG, "Restored " + category.getConfigPath() + " from .bak");
        } catch (Exception e) {
            Log.e(TAG, "Failed to restore " + category.getConfigPath() + ": " + e.getMessage());
        }
    }
}
