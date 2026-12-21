package com.omegabot.core;

import android.content.Context;
import com.google.mlkit.common.MlKitException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* JADX INFO: compiled from: OmegaSelfCheck.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/omegabot/core/OmegaSelfCheck$Item;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.omegabot.core.OmegaSelfCheck$run$2$items$1", f = "OmegaSelfCheck.kt", i = {}, l = {MlKitException.NOT_ENOUGH_SPACE}, m = "invokeSuspend", n = {}, s = {})
final class OmegaSelfCheck$run$2$items$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends OmegaSelfCheck.Item>>, Object> {
    final /* synthetic */ Context $app;
    final /* synthetic */ boolean $deep;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OmegaSelfCheck$run$2$items$1(Context context, boolean z, Continuation<? super OmegaSelfCheck$run$2$items$1> continuation) {
        super(2, continuation);
        this.$app = context;
        this.$deep = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OmegaSelfCheck$run$2$items$1 omegaSelfCheck$run$2$items$1 = new OmegaSelfCheck$run$2$items$1(this.$app, this.$deep, continuation);
        omegaSelfCheck$run$2$items$1.L$0 = obj;
        return omegaSelfCheck$run$2$items$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends OmegaSelfCheck.Item>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<OmegaSelfCheck.Item>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<OmegaSelfCheck.Item>> continuation) {
        return ((OmegaSelfCheck$run$2$items$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CoroutineScope $this$coroutineScope = (CoroutineScope) this.L$0;
                Deferred[] deferredArr = {BuildersKt__Builders_commonKt.async$default($this$coroutineScope, null, null, new AnonymousClass1(this.$app, this.$deep, null), 3, null), BuildersKt__Builders_commonKt.async$default($this$coroutineScope, null, null, new AnonymousClass2(this.$app, null), 3, null), BuildersKt__Builders_commonKt.async$default($this$coroutineScope, null, null, new AnonymousClass3(this.$app, null), 3, null), BuildersKt__Builders_commonKt.async$default($this$coroutineScope, null, null, new AnonymousClass4(this.$app, this.$deep, null), 3, null), BuildersKt__Builders_commonKt.async$default($this$coroutineScope, null, null, new AnonymousClass5(this.$app, this.$deep, null), 3, null), BuildersKt__Builders_commonKt.async$default($this$coroutineScope, null, null, new AnonymousClass6(this.$app, this.$deep, null), 3, null), BuildersKt__Builders_commonKt.async$default($this$coroutineScope, null, null, new AnonymousClass7(this.$app, this.$deep, null), 3, null), BuildersKt__Builders_commonKt.async$default($this$coroutineScope, null, null, new AnonymousClass8(this.$app, null), 3, null), BuildersKt__Builders_commonKt.async$default($this$coroutineScope, null, null, new AnonymousClass9(this.$app, null), 3, null), BuildersKt__Builders_commonKt.async$default($this$coroutineScope, null, null, new AnonymousClass10(this.$app, null), 3, null), BuildersKt__Builders_commonKt.async$default($this$coroutineScope, null, null, new AnonymousClass11(this.$app, null), 3, null)};
                this.label = 1;
                Object objAwaitAll = AwaitKt.awaitAll(CollectionsKt.listOf((Object[]) deferredArr), this);
                if (objAwaitAll == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objAwaitAll;
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return CollectionsKt.flatten((Iterable) $result);
    }

    /* JADX INFO: renamed from: com.omegabot.core.OmegaSelfCheck$run$2$items$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaSelfCheck.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/omegabot/core/OmegaSelfCheck$Item;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.OmegaSelfCheck$run$2$items$1$1", f = "OmegaSelfCheck.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends OmegaSelfCheck.Item>>, Object> {
        final /* synthetic */ Context $app;
        final /* synthetic */ boolean $deep;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$app = context;
            this.$deep = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$app, this.$deep, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends OmegaSelfCheck.Item>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<OmegaSelfCheck.Item>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<OmegaSelfCheck.Item>> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM13175constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    OmegaSelfCheck omegaSelfCheck = OmegaSelfCheck.INSTANCE;
                    Context context = this.$app;
                    boolean z = this.$deep;
                    long t0$iv = System.currentTimeMillis();
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        OmegaSelfCheck omegaSelfCheck2 = OmegaSelfCheck.INSTANCE;
                        Intrinsics.checkNotNull(context);
                        objM13175constructorimpl = Result.m13175constructorimpl(omegaSelfCheck2.models(context, z));
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable it$iv = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                    if (it$iv != null) {
                        objM13175constructorimpl = CollectionsKt.listOf(new OmegaSelfCheck.Item("error", "内部", "自检出错", OmegaSelfCheck.Status.FAIL, it$iv.getClass().getSimpleName() + ": " + it$iv.getMessage(), null, 0L, 96, null));
                    }
                    Iterable r$iv = (List) objM13175constructorimpl;
                    long dt$iv = System.currentTimeMillis() - t0$iv;
                    Iterable $this$map$iv$iv = r$iv;
                    Collection destination$iv$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv$iv, 10));
                    for (Object item$iv$iv$iv : $this$map$iv$iv) {
                        OmegaSelfCheck.Item it$iv2 = (OmegaSelfCheck.Item) item$iv$iv$iv;
                        destination$iv$iv$iv.add(it$iv2.getMs() == 0 ? OmegaSelfCheck.Item.copy$default(it$iv2, null, null, null, null, null, null, dt$iv, 63, null) : it$iv2);
                    }
                    return (List) destination$iv$iv$iv;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.omegabot.core.OmegaSelfCheck$run$2$items$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaSelfCheck.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/omegabot/core/OmegaSelfCheck$Item;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.OmegaSelfCheck$run$2$items$1$2", f = "OmegaSelfCheck.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends OmegaSelfCheck.Item>>, Object> {
        final /* synthetic */ Context $app;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$app = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$app, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends OmegaSelfCheck.Item>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<OmegaSelfCheck.Item>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<OmegaSelfCheck.Item>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM13175constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    OmegaSelfCheck omegaSelfCheck = OmegaSelfCheck.INSTANCE;
                    Context context = this.$app;
                    long t0$iv = System.currentTimeMillis();
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        OmegaSelfCheck omegaSelfCheck2 = OmegaSelfCheck.INSTANCE;
                        Intrinsics.checkNotNull(context);
                        objM13175constructorimpl = Result.m13175constructorimpl(CollectionsKt.listOf(omegaSelfCheck2.imageModel(context)));
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable it$iv = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                    if (it$iv != null) {
                        objM13175constructorimpl = CollectionsKt.listOf(new OmegaSelfCheck.Item("error", "内部", "自检出错", OmegaSelfCheck.Status.FAIL, it$iv.getClass().getSimpleName() + ": " + it$iv.getMessage(), null, 0L, 96, null));
                    }
                    Iterable r$iv = (List) objM13175constructorimpl;
                    long dt$iv = System.currentTimeMillis() - t0$iv;
                    Iterable $this$map$iv$iv = r$iv;
                    Collection destination$iv$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv$iv, 10));
                    for (Object item$iv$iv$iv : $this$map$iv$iv) {
                        OmegaSelfCheck.Item it$iv2 = (OmegaSelfCheck.Item) item$iv$iv$iv;
                        destination$iv$iv$iv.add(it$iv2.getMs() == 0 ? OmegaSelfCheck.Item.copy$default(it$iv2, null, null, null, null, null, null, dt$iv, 63, null) : it$iv2);
                    }
                    return (List) destination$iv$iv$iv;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.omegabot.core.OmegaSelfCheck$run$2$items$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaSelfCheck.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/omegabot/core/OmegaSelfCheck$Item;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.OmegaSelfCheck$run$2$items$1$3", f = "OmegaSelfCheck.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends OmegaSelfCheck.Item>>, Object> {
        final /* synthetic */ Context $app;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(Context context, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$app = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$app, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends OmegaSelfCheck.Item>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<OmegaSelfCheck.Item>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<OmegaSelfCheck.Item>> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM13175constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    OmegaSelfCheck omegaSelfCheck = OmegaSelfCheck.INSTANCE;
                    Context context = this.$app;
                    long t0$iv = System.currentTimeMillis();
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        OmegaSelfCheck omegaSelfCheck2 = OmegaSelfCheck.INSTANCE;
                        Intrinsics.checkNotNull(context);
                        objM13175constructorimpl = Result.m13175constructorimpl(omegaSelfCheck2.permissions(context));
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable it$iv = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                    if (it$iv != null) {
                        objM13175constructorimpl = CollectionsKt.listOf(new OmegaSelfCheck.Item("error", "内部", "自检出错", OmegaSelfCheck.Status.FAIL, it$iv.getClass().getSimpleName() + ": " + it$iv.getMessage(), null, 0L, 96, null));
                    }
                    Iterable r$iv = (List) objM13175constructorimpl;
                    long dt$iv = System.currentTimeMillis() - t0$iv;
                    Iterable $this$map$iv$iv = r$iv;
                    Collection destination$iv$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv$iv, 10));
                    for (Object item$iv$iv$iv : $this$map$iv$iv) {
                        OmegaSelfCheck.Item it$iv2 = (OmegaSelfCheck.Item) item$iv$iv$iv;
                        destination$iv$iv$iv.add(it$iv2.getMs() == 0 ? OmegaSelfCheck.Item.copy$default(it$iv2, null, null, null, null, null, null, dt$iv, 63, null) : it$iv2);
                    }
                    return (List) destination$iv$iv$iv;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.omegabot.core.OmegaSelfCheck$run$2$items$1$4, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaSelfCheck.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/omegabot/core/OmegaSelfCheck$Item;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.OmegaSelfCheck$run$2$items$1$4", f = "OmegaSelfCheck.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends OmegaSelfCheck.Item>>, Object> {
        final /* synthetic */ Context $app;
        final /* synthetic */ boolean $deep;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(Context context, boolean z, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$app = context;
            this.$deep = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$app, this.$deep, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends OmegaSelfCheck.Item>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<OmegaSelfCheck.Item>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<OmegaSelfCheck.Item>> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM13175constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    OmegaSelfCheck omegaSelfCheck = OmegaSelfCheck.INSTANCE;
                    Context context = this.$app;
                    boolean z = this.$deep;
                    long t0$iv = System.currentTimeMillis();
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        OmegaSelfCheck omegaSelfCheck2 = OmegaSelfCheck.INSTANCE;
                        Intrinsics.checkNotNull(context);
                        objM13175constructorimpl = Result.m13175constructorimpl(CollectionsKt.listOf(omegaSelfCheck2.virtualDisplay(context, z)));
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable it$iv = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                    if (it$iv != null) {
                        objM13175constructorimpl = CollectionsKt.listOf(new OmegaSelfCheck.Item("error", "内部", "自检出错", OmegaSelfCheck.Status.FAIL, it$iv.getClass().getSimpleName() + ": " + it$iv.getMessage(), null, 0L, 96, null));
                    }
                    Iterable r$iv = (List) objM13175constructorimpl;
                    long dt$iv = System.currentTimeMillis() - t0$iv;
                    Iterable $this$map$iv$iv = r$iv;
                    Collection destination$iv$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv$iv, 10));
                    for (Object item$iv$iv$iv : $this$map$iv$iv) {
                        OmegaSelfCheck.Item it$iv2 = (OmegaSelfCheck.Item) item$iv$iv$iv;
                        destination$iv$iv$iv.add(it$iv2.getMs() == 0 ? OmegaSelfCheck.Item.copy$default(it$iv2, null, null, null, null, null, null, dt$iv, 63, null) : it$iv2);
                    }
                    return (List) destination$iv$iv$iv;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.omegabot.core.OmegaSelfCheck$run$2$items$1$5, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaSelfCheck.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/omegabot/core/OmegaSelfCheck$Item;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.OmegaSelfCheck$run$2$items$1$5", f = "OmegaSelfCheck.kt", i = {0}, l = {94}, m = "invokeSuspend", n = {"t0$iv"}, s = {"J$0"})
    static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends OmegaSelfCheck.Item>>, Object> {
        final /* synthetic */ Context $app;
        final /* synthetic */ boolean $deep;
        long J$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass5(Context context, boolean z, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$app = context;
            this.$deep = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass5(this.$app, this.$deep, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends OmegaSelfCheck.Item>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<OmegaSelfCheck.Item>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<OmegaSelfCheck.Item>> continuation) {
            return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x0074  */
        /* JADX WARN: Code duplicated, block: B:34:0x00d4  */
        /* JADX WARN: Code duplicated, block: B:36:0x00e7  */
        /* JADX WARN: Code duplicated, block: B:37:0x00fb  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object $result;
            int $i$f$timed;
            long t0$iv;
            int $i$f$timed2;
            long t0$iv2;
            Object $result2;
            Object objM13175constructorimpl;
            Throwable it$iv;
            long dt$iv;
            Collection destination$iv$iv$iv;
            OmegaSelfCheck.Item it$iv2;
            OmegaSelfCheck.Item itemCopy$default;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    $result = obj;
                    OmegaSelfCheck omegaSelfCheck = OmegaSelfCheck.INSTANCE;
                    Context context = this.$app;
                    boolean z = this.$deep;
                    $i$f$timed = 0;
                    t0$iv = System.currentTimeMillis();
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        OmegaSelfCheck omegaSelfCheck2 = OmegaSelfCheck.INSTANCE;
                        Intrinsics.checkNotNull(context);
                        boolean z2 = z;
                        this.J$0 = t0$iv;
                        this.label = 1;
                        Object objSandbox = omegaSelfCheck2.sandbox(context, z2, this);
                        if (objSandbox == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result2 = $result;
                        $result = objSandbox;
                        try {
                            objM13175constructorimpl = Result.m13175constructorimpl((List) $result);
                            break;
                        } catch (Throwable th) {
                            th = th;
                            $result = $result2;
                            $i$f$timed2 = $i$f$timed;
                            t0$iv2 = t0$iv;
                            Result.Companion companion2 = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            t0$iv = t0$iv2;
                        }
                        it$iv = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                        if (it$iv != null) {
                            objM13175constructorimpl = CollectionsKt.listOf(new OmegaSelfCheck.Item("error", "内部", "自检出错", OmegaSelfCheck.Status.FAIL, it$iv.getClass().getSimpleName() + ": " + it$iv.getMessage(), null, 0L, 96, null));
                        }
                        Iterable r$iv = (List) objM13175constructorimpl;
                        dt$iv = System.currentTimeMillis() - t0$iv;
                        Iterable $this$map$iv$iv = r$iv;
                        destination$iv$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv$iv, 10));
                        for (Object item$iv$iv$iv : $this$map$iv$iv) {
                            it$iv2 = (OmegaSelfCheck.Item) item$iv$iv$iv;
                            if (it$iv2.getMs() == 0) {
                                itemCopy$default = OmegaSelfCheck.Item.copy$default(it$iv2, null, null, null, null, null, null, dt$iv, 63, null);
                            } else {
                                itemCopy$default = it$iv2;
                            }
                            destination$iv$iv$iv.add(itemCopy$default);
                        }
                        return (List) destination$iv$iv$iv;
                    } catch (Throwable th2) {
                        th = th2;
                        $i$f$timed2 = 0;
                        t0$iv2 = t0$iv;
                        Result.Companion companion3 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        t0$iv = t0$iv2;
                        it$iv = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                        if (it$iv != null) {
                            objM13175constructorimpl = CollectionsKt.listOf(new OmegaSelfCheck.Item("error", "内部", "自检出错", OmegaSelfCheck.Status.FAIL, it$iv.getClass().getSimpleName() + ": " + it$iv.getMessage(), null, 0L, 96, null));
                        }
                        Iterable r$iv2 = (List) objM13175constructorimpl;
                        dt$iv = System.currentTimeMillis() - t0$iv;
                        Iterable $this$map$iv$iv2 = r$iv2;
                        destination$iv$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv$iv2, 10));
                        while (r7.hasNext()) {
                            it$iv2 = (OmegaSelfCheck.Item) item$iv$iv$iv;
                            if (it$iv2.getMs() == 0) {
                                itemCopy$default = OmegaSelfCheck.Item.copy$default(it$iv2, null, null, null, null, null, null, dt$iv, 63, null);
                            } else {
                                itemCopy$default = it$iv2;
                            }
                            destination$iv$iv$iv.add(itemCopy$default);
                        }
                        return (List) destination$iv$iv$iv;
                    }
                case 1:
                    $result = obj;
                    $i$f$timed2 = 0;
                    t0$iv2 = this.J$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        t0$iv = t0$iv2;
                        $i$f$timed = 0;
                        $result2 = $result;
                        objM13175constructorimpl = Result.m13175constructorimpl((List) $result);
                        break;
                    } catch (Throwable th3) {
                        th = th3;
                        Result.Companion companion4 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        t0$iv = t0$iv2;
                        it$iv = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                        if (it$iv != null) {
                            objM13175constructorimpl = CollectionsKt.listOf(new OmegaSelfCheck.Item("error", "内部", "自检出错", OmegaSelfCheck.Status.FAIL, it$iv.getClass().getSimpleName() + ": " + it$iv.getMessage(), null, 0L, 96, null));
                        }
                        Iterable r$iv3 = (List) objM13175constructorimpl;
                        dt$iv = System.currentTimeMillis() - t0$iv;
                        Iterable $this$map$iv$iv3 = r$iv3;
                        destination$iv$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv$iv3, 10));
                        while (r7.hasNext()) {
                            it$iv2 = (OmegaSelfCheck.Item) item$iv$iv$iv;
                            if (it$iv2.getMs() == 0) {
                                itemCopy$default = OmegaSelfCheck.Item.copy$default(it$iv2, null, null, null, null, null, null, dt$iv, 63, null);
                            } else {
                                itemCopy$default = it$iv2;
                            }
                            destination$iv$iv$iv.add(itemCopy$default);
                        }
                        return (List) destination$iv$iv$iv;
                    }
                    it$iv = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                    if (it$iv != null) {
                        objM13175constructorimpl = CollectionsKt.listOf(new OmegaSelfCheck.Item("error", "内部", "自检出错", OmegaSelfCheck.Status.FAIL, it$iv.getClass().getSimpleName() + ": " + it$iv.getMessage(), null, 0L, 96, null));
                    }
                    Iterable r$iv4 = (List) objM13175constructorimpl;
                    dt$iv = System.currentTimeMillis() - t0$iv;
                    Iterable $this$map$iv$iv4 = r$iv4;
                    destination$iv$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv$iv4, 10));
                    while (r7.hasNext()) {
                        it$iv2 = (OmegaSelfCheck.Item) item$iv$iv$iv;
                        if (it$iv2.getMs() == 0) {
                            itemCopy$default = OmegaSelfCheck.Item.copy$default(it$iv2, null, null, null, null, null, null, dt$iv, 63, null);
                        } else {
                            itemCopy$default = it$iv2;
                        }
                        destination$iv$iv$iv.add(itemCopy$default);
                    }
                    return (List) destination$iv$iv$iv;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.omegabot.core.OmegaSelfCheck$run$2$items$1$6, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaSelfCheck.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/omegabot/core/OmegaSelfCheck$Item;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.OmegaSelfCheck$run$2$items$1$6", f = "OmegaSelfCheck.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends OmegaSelfCheck.Item>>, Object> {
        final /* synthetic */ Context $app;
        final /* synthetic */ boolean $deep;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass6(Context context, boolean z, Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
            this.$app = context;
            this.$deep = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass6(this.$app, this.$deep, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends OmegaSelfCheck.Item>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<OmegaSelfCheck.Item>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<OmegaSelfCheck.Item>> continuation) {
            return ((AnonymousClass6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM13175constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    OmegaSelfCheck omegaSelfCheck = OmegaSelfCheck.INSTANCE;
                    Context context = this.$app;
                    boolean z = this.$deep;
                    long t0$iv = System.currentTimeMillis();
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        OmegaSelfCheck omegaSelfCheck2 = OmegaSelfCheck.INSTANCE;
                        Intrinsics.checkNotNull(context);
                        objM13175constructorimpl = Result.m13175constructorimpl(CollectionsKt.listOf(omegaSelfCheck2.mcp(context, z)));
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable it$iv = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                    if (it$iv != null) {
                        objM13175constructorimpl = CollectionsKt.listOf(new OmegaSelfCheck.Item("error", "内部", "自检出错", OmegaSelfCheck.Status.FAIL, it$iv.getClass().getSimpleName() + ": " + it$iv.getMessage(), null, 0L, 96, null));
                    }
                    Iterable r$iv = (List) objM13175constructorimpl;
                    long dt$iv = System.currentTimeMillis() - t0$iv;
                    Iterable $this$map$iv$iv = r$iv;
                    Collection destination$iv$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv$iv, 10));
                    for (Object item$iv$iv$iv : $this$map$iv$iv) {
                        OmegaSelfCheck.Item it$iv2 = (OmegaSelfCheck.Item) item$iv$iv$iv;
                        destination$iv$iv$iv.add(it$iv2.getMs() == 0 ? OmegaSelfCheck.Item.copy$default(it$iv2, null, null, null, null, null, null, dt$iv, 63, null) : it$iv2);
                    }
                    return (List) destination$iv$iv$iv;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.omegabot.core.OmegaSelfCheck$run$2$items$1$7, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaSelfCheck.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/omegabot/core/OmegaSelfCheck$Item;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.OmegaSelfCheck$run$2$items$1$7", f = "OmegaSelfCheck.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends OmegaSelfCheck.Item>>, Object> {
        final /* synthetic */ Context $app;
        final /* synthetic */ boolean $deep;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass7(Context context, boolean z, Continuation<? super AnonymousClass7> continuation) {
            super(2, continuation);
            this.$app = context;
            this.$deep = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass7(this.$app, this.$deep, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends OmegaSelfCheck.Item>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<OmegaSelfCheck.Item>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<OmegaSelfCheck.Item>> continuation) {
            return ((AnonymousClass7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM13175constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    OmegaSelfCheck omegaSelfCheck = OmegaSelfCheck.INSTANCE;
                    Context context = this.$app;
                    boolean z = this.$deep;
                    long t0$iv = System.currentTimeMillis();
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        OmegaSelfCheck omegaSelfCheck2 = OmegaSelfCheck.INSTANCE;
                        Intrinsics.checkNotNull(context);
                        objM13175constructorimpl = Result.m13175constructorimpl(omegaSelfCheck2.plugins(context, z));
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable it$iv = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                    if (it$iv != null) {
                        objM13175constructorimpl = CollectionsKt.listOf(new OmegaSelfCheck.Item("error", "内部", "自检出错", OmegaSelfCheck.Status.FAIL, it$iv.getClass().getSimpleName() + ": " + it$iv.getMessage(), null, 0L, 96, null));
                    }
                    Iterable r$iv = (List) objM13175constructorimpl;
                    long dt$iv = System.currentTimeMillis() - t0$iv;
                    Iterable $this$map$iv$iv = r$iv;
                    Collection destination$iv$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv$iv, 10));
                    for (Object item$iv$iv$iv : $this$map$iv$iv) {
                        OmegaSelfCheck.Item it$iv2 = (OmegaSelfCheck.Item) item$iv$iv$iv;
                        destination$iv$iv$iv.add(it$iv2.getMs() == 0 ? OmegaSelfCheck.Item.copy$default(it$iv2, null, null, null, null, null, null, dt$iv, 63, null) : it$iv2);
                    }
                    return (List) destination$iv$iv$iv;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.omegabot.core.OmegaSelfCheck$run$2$items$1$8, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaSelfCheck.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/omegabot/core/OmegaSelfCheck$Item;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.OmegaSelfCheck$run$2$items$1$8", f = "OmegaSelfCheck.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends OmegaSelfCheck.Item>>, Object> {
        final /* synthetic */ Context $app;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass8(Context context, Continuation<? super AnonymousClass8> continuation) {
            super(2, continuation);
            this.$app = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass8(this.$app, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends OmegaSelfCheck.Item>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<OmegaSelfCheck.Item>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<OmegaSelfCheck.Item>> continuation) {
            return ((AnonymousClass8) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM13175constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    OmegaSelfCheck omegaSelfCheck = OmegaSelfCheck.INSTANCE;
                    Context context = this.$app;
                    long t0$iv = System.currentTimeMillis();
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        OmegaSelfCheck omegaSelfCheck2 = OmegaSelfCheck.INSTANCE;
                        Intrinsics.checkNotNull(context);
                        objM13175constructorimpl = Result.m13175constructorimpl(CollectionsKt.listOf(omegaSelfCheck2.vault(context)));
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable it$iv = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                    if (it$iv != null) {
                        objM13175constructorimpl = CollectionsKt.listOf(new OmegaSelfCheck.Item("error", "内部", "自检出错", OmegaSelfCheck.Status.FAIL, it$iv.getClass().getSimpleName() + ": " + it$iv.getMessage(), null, 0L, 96, null));
                    }
                    Iterable r$iv = (List) objM13175constructorimpl;
                    long dt$iv = System.currentTimeMillis() - t0$iv;
                    Iterable $this$map$iv$iv = r$iv;
                    Collection destination$iv$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv$iv, 10));
                    for (Object item$iv$iv$iv : $this$map$iv$iv) {
                        OmegaSelfCheck.Item it$iv2 = (OmegaSelfCheck.Item) item$iv$iv$iv;
                        destination$iv$iv$iv.add(it$iv2.getMs() == 0 ? OmegaSelfCheck.Item.copy$default(it$iv2, null, null, null, null, null, null, dt$iv, 63, null) : it$iv2);
                    }
                    return (List) destination$iv$iv$iv;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.omegabot.core.OmegaSelfCheck$run$2$items$1$9, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaSelfCheck.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/omegabot/core/OmegaSelfCheck$Item;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.OmegaSelfCheck$run$2$items$1$9", f = "OmegaSelfCheck.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass9 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends OmegaSelfCheck.Item>>, Object> {
        final /* synthetic */ Context $app;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass9(Context context, Continuation<? super AnonymousClass9> continuation) {
            super(2, continuation);
            this.$app = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass9(this.$app, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends OmegaSelfCheck.Item>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<OmegaSelfCheck.Item>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<OmegaSelfCheck.Item>> continuation) {
            return ((AnonymousClass9) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM13175constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    OmegaSelfCheck omegaSelfCheck = OmegaSelfCheck.INSTANCE;
                    Context context = this.$app;
                    long t0$iv = System.currentTimeMillis();
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        OmegaSelfCheck omegaSelfCheck2 = OmegaSelfCheck.INSTANCE;
                        Intrinsics.checkNotNull(context);
                        objM13175constructorimpl = Result.m13175constructorimpl(omegaSelfCheck2.scheduling(context));
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable it$iv = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                    if (it$iv != null) {
                        objM13175constructorimpl = CollectionsKt.listOf(new OmegaSelfCheck.Item("error", "内部", "自检出错", OmegaSelfCheck.Status.FAIL, it$iv.getClass().getSimpleName() + ": " + it$iv.getMessage(), null, 0L, 96, null));
                    }
                    Iterable r$iv = (List) objM13175constructorimpl;
                    long dt$iv = System.currentTimeMillis() - t0$iv;
                    Iterable $this$map$iv$iv = r$iv;
                    Collection destination$iv$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv$iv, 10));
                    for (Object item$iv$iv$iv : $this$map$iv$iv) {
                        OmegaSelfCheck.Item it$iv2 = (OmegaSelfCheck.Item) item$iv$iv$iv;
                        destination$iv$iv$iv.add(it$iv2.getMs() == 0 ? OmegaSelfCheck.Item.copy$default(it$iv2, null, null, null, null, null, null, dt$iv, 63, null) : it$iv2);
                    }
                    return (List) destination$iv$iv$iv;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.omegabot.core.OmegaSelfCheck$run$2$items$1$10, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaSelfCheck.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/omegabot/core/OmegaSelfCheck$Item;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.OmegaSelfCheck$run$2$items$1$10", f = "OmegaSelfCheck.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass10 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends OmegaSelfCheck.Item>>, Object> {
        final /* synthetic */ Context $app;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass10(Context context, Continuation<? super AnonymousClass10> continuation) {
            super(2, continuation);
            this.$app = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass10(this.$app, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends OmegaSelfCheck.Item>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<OmegaSelfCheck.Item>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<OmegaSelfCheck.Item>> continuation) {
            return ((AnonymousClass10) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM13175constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    OmegaSelfCheck omegaSelfCheck = OmegaSelfCheck.INSTANCE;
                    Context context = this.$app;
                    long t0$iv = System.currentTimeMillis();
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        OmegaSelfCheck omegaSelfCheck2 = OmegaSelfCheck.INSTANCE;
                        Intrinsics.checkNotNull(context);
                        objM13175constructorimpl = Result.m13175constructorimpl(CollectionsKt.listOf(omegaSelfCheck2.pcLink(context)));
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable it$iv = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                    if (it$iv != null) {
                        objM13175constructorimpl = CollectionsKt.listOf(new OmegaSelfCheck.Item("error", "内部", "自检出错", OmegaSelfCheck.Status.FAIL, it$iv.getClass().getSimpleName() + ": " + it$iv.getMessage(), null, 0L, 96, null));
                    }
                    Iterable r$iv = (List) objM13175constructorimpl;
                    long dt$iv = System.currentTimeMillis() - t0$iv;
                    Iterable $this$map$iv$iv = r$iv;
                    Collection destination$iv$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv$iv, 10));
                    for (Object item$iv$iv$iv : $this$map$iv$iv) {
                        OmegaSelfCheck.Item it$iv2 = (OmegaSelfCheck.Item) item$iv$iv$iv;
                        destination$iv$iv$iv.add(it$iv2.getMs() == 0 ? OmegaSelfCheck.Item.copy$default(it$iv2, null, null, null, null, null, null, dt$iv, 63, null) : it$iv2);
                    }
                    return (List) destination$iv$iv$iv;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.omegabot.core.OmegaSelfCheck$run$2$items$1$11, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaSelfCheck.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/omegabot/core/OmegaSelfCheck$Item;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.OmegaSelfCheck$run$2$items$1$11", f = "OmegaSelfCheck.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass11 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends OmegaSelfCheck.Item>>, Object> {
        final /* synthetic */ Context $app;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass11(Context context, Continuation<? super AnonymousClass11> continuation) {
            super(2, continuation);
            this.$app = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass11(this.$app, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends OmegaSelfCheck.Item>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<OmegaSelfCheck.Item>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<OmegaSelfCheck.Item>> continuation) {
            return ((AnonymousClass11) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM13175constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    OmegaSelfCheck omegaSelfCheck = OmegaSelfCheck.INSTANCE;
                    Context context = this.$app;
                    long t0$iv = System.currentTimeMillis();
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        OmegaSelfCheck omegaSelfCheck2 = OmegaSelfCheck.INSTANCE;
                        Intrinsics.checkNotNull(context);
                        objM13175constructorimpl = Result.m13175constructorimpl(CollectionsKt.listOf(omegaSelfCheck2.storage(context)));
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable it$iv = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                    if (it$iv != null) {
                        objM13175constructorimpl = CollectionsKt.listOf(new OmegaSelfCheck.Item("error", "内部", "自检出错", OmegaSelfCheck.Status.FAIL, it$iv.getClass().getSimpleName() + ": " + it$iv.getMessage(), null, 0L, 96, null));
                    }
                    Iterable r$iv = (List) objM13175constructorimpl;
                    long dt$iv = System.currentTimeMillis() - t0$iv;
                    Iterable $this$map$iv$iv = r$iv;
                    Collection destination$iv$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv$iv, 10));
                    for (Object item$iv$iv$iv : $this$map$iv$iv) {
                        OmegaSelfCheck.Item it$iv2 = (OmegaSelfCheck.Item) item$iv$iv$iv;
                        destination$iv$iv$iv.add(it$iv2.getMs() == 0 ? OmegaSelfCheck.Item.copy$default(it$iv2, null, null, null, null, null, null, dt$iv, 63, null) : it$iv2);
                    }
                    return (List) destination$iv$iv$iv;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
