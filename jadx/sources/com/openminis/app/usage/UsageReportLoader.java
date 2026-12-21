package com.openminis.app.usage;

import androidx.core.view.MotionEventCompat;
import com.google.android.gms.actions.SearchIntents;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.data.db.ChatDao;
import com.openminis.app.data.db.UsageRowRecord;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: UsageReportLoader.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\rH\u0000¢\u0006\u0002\b\u0013J\u0011\u0010\u0014\u001a\u00020\u0015*\u00020\u0016H\u0000¢\u0006\u0002\b\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/usage/UsageReportLoader;", "", "<init>", "()V", "ROWS_TTL_MS", "", "cached", "Lcom/openminis/app/usage/UsageReportLoader$Rows;", "load", "Lcom/openminis/app/usage/UsageReport;", "dao", "Lcom/openminis/app/data/db/ChatDao;", SearchIntents.EXTRA_QUERY, "Lcom/openminis/app/usage/UsageQuery;", "fresh", "", "(Lcom/openminis/app/data/db/ChatDao;Lcom/openminis/app/usage/UsageQuery;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sinceMs", "q", "sinceMs$app_githubDebug", "toUsageRow", "Lcom/openminis/app/usage/UsageRow;", "Lcom/openminis/app/data/db/UsageRowRecord;", "toUsageRow$app_githubDebug", "Rows", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UsageReportLoader {
    public static final long ROWS_TTL_MS = 30000;
    private static volatile Rows cached;
    public static final UsageReportLoader INSTANCE = new UsageReportLoader();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: UsageReportLoader.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UsageRange.values().length];
            try {
                iArr[UsageRange.TODAY.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[UsageRange.LAST_7_DAYS.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[UsageRange.LAST_30_DAYS.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[UsageRange.ALL.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.usage.UsageReportLoader$load$1, reason: invalid class name */
    /* JADX INFO: compiled from: UsageReportLoader.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.usage.UsageReportLoader", f = "UsageReportLoader.kt", i = {0, 0, 0, 1, 1, 1}, l = {MotionEventCompat.AXIS_GENERIC_11, MotionEventCompat.AXIS_GENERIC_12, MotionEventCompat.AXIS_GENERIC_15}, m = "load", n = {SearchIntents.EXTRA_QUERY, "since", MainScreenWatch.KEY_NOW, SearchIntents.EXTRA_QUERY, "since", MainScreenWatch.KEY_NOW}, s = {"L$0", "J$0", "J$1", "L$0", "J$0", "J$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UsageReportLoader.this.load(null, null, false, this);
        }
    }

    private UsageReportLoader() {
    }

    /* JADX INFO: compiled from: UsageReportLoader.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/usage/UsageReportLoader$Rows;", "", "sinceMs", "", "readAtMs", "rows", "", "Lcom/openminis/app/usage/UsageRow;", "<init>", "(JJLjava/util/List;)V", "getSinceMs", "()J", "getReadAtMs", "getRows", "()Ljava/util/List;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Rows {
        private final long readAtMs;
        private final List<UsageRow> rows;
        private final long sinceMs;

        public Rows(long sinceMs, long readAtMs, List<UsageRow> rows) {
            Intrinsics.checkNotNullParameter(rows, "rows");
            this.sinceMs = sinceMs;
            this.readAtMs = readAtMs;
            this.rows = rows;
        }

        public final long getReadAtMs() {
            return this.readAtMs;
        }

        public final List<UsageRow> getRows() {
            return this.rows;
        }

        public final long getSinceMs() {
            return this.sinceMs;
        }
    }

    public static /* synthetic */ Object load$default(UsageReportLoader usageReportLoader, ChatDao chatDao, UsageQuery usageQuery, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        return usageReportLoader.load(chatDao, usageQuery, z, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009b  */
    /* JADX WARN: Code duplicated, block: B:54:0x011d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x011e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0151 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object load(ChatDao dao, UsageQuery usageQuery, boolean fresh, Continuation<? super UsageReport> continuation) {
        AnonymousClass1 anonymousClass1;
        UsageQuery query;
        long now;
        Object objUsageRowsSince;
        long since;
        List<UsageRow> rows;
        boolean z;
        Object objWithContext;
        long since2;
        long now2;
        Object objWithContext2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                query = usageQuery;
                long since3 = sinceMs$app_githubDebug(query);
                now = System.currentTimeMillis();
                Rows hit = cached;
                if (hit != null) {
                    if (fresh || hit.getSinceMs() > since3) {
                        z = false;
                    } else {
                        long readAtMs = now - hit.getReadAtMs();
                        boolean fresh2 = 0 <= readAtMs && readAtMs < 30000;
                        if (fresh2) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    if (!z) {
                        hit = null;
                    }
                } else {
                    hit = null;
                }
                if (hit == null) {
                    anonymousClass1.L$0 = query;
                    anonymousClass1.J$0 = since3;
                    anonymousClass1.J$1 = now;
                    anonymousClass1.label = 1;
                    objUsageRowsSince = dao.usageRowsSince(since3, anonymousClass1);
                    if (objUsageRowsSince == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    since = since3;
                    List records = (List) objUsageRowsSince;
                    CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
                    UsageReportLoader$load$rows$2 usageReportLoader$load$rows$2 = new UsageReportLoader$load$rows$2(records, null);
                    anonymousClass1.L$0 = query;
                    anonymousClass1.J$0 = since;
                    anonymousClass1.J$1 = now;
                    anonymousClass1.label = 2;
                    objWithContext = BuildersKt.withContext(coroutineDispatcher, usageReportLoader$load$rows$2, anonymousClass1);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    since2 = since;
                    now2 = now;
                    List it = (List) objWithContext;
                    cached = new Rows(since2, now2, it);
                    rows = (List) objWithContext;
                } else if (hit.getSinceMs() == since3) {
                    rows = hit.getRows();
                } else {
                    Iterable $this$filterTo$iv$iv = hit.getRows();
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filterTo$iv$iv) {
                        UsageRow it2 = (UsageRow) element$iv$iv;
                        if (it2.getAtMs() >= since3) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    rows = (List) destination$iv$iv;
                }
                List<UsageRow> list = rows;
                CoroutineDispatcher coroutineDispatcher2 = Dispatchers.getDefault();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(list, query, null);
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 3;
                objWithContext2 = BuildersKt.withContext(coroutineDispatcher2, anonymousClass2, anonymousClass1);
                if (objWithContext2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objWithContext2;
            case 1:
                long now3 = anonymousClass1.J$1;
                since = anonymousClass1.J$0;
                UsageQuery query2 = (UsageQuery) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                now = now3;
                query = query2;
                objUsageRowsSince = $result;
                List records2 = (List) objUsageRowsSince;
                CoroutineDispatcher coroutineDispatcher3 = Dispatchers.getDefault();
                UsageReportLoader$load$rows$2 usageReportLoader$load$rows$3 = new UsageReportLoader$load$rows$2(records2, null);
                anonymousClass1.L$0 = query;
                anonymousClass1.J$0 = since;
                anonymousClass1.J$1 = now;
                anonymousClass1.label = 2;
                objWithContext = BuildersKt.withContext(coroutineDispatcher3, usageReportLoader$load$rows$3, anonymousClass1);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                since2 = since;
                now2 = now;
                List it3 = (List) objWithContext;
                cached = new Rows(since2, now2, it3);
                rows = (List) objWithContext;
                List<UsageRow> list2 = rows;
                CoroutineDispatcher coroutineDispatcher4 = Dispatchers.getDefault();
                AnonymousClass2 anonymousClass3 = new AnonymousClass2(list2, query, null);
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 3;
                objWithContext2 = BuildersKt.withContext(coroutineDispatcher4, anonymousClass3, anonymousClass1);
                if (objWithContext2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objWithContext2;
            case 2:
                long now4 = anonymousClass1.J$1;
                long since4 = anonymousClass1.J$0;
                UsageQuery query3 = (UsageQuery) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                now2 = now4;
                since2 = since4;
                query = query3;
                objWithContext = $result;
                List it4 = (List) objWithContext;
                cached = new Rows(since2, now2, it4);
                rows = (List) objWithContext;
                List<UsageRow> list3 = rows;
                CoroutineDispatcher coroutineDispatcher5 = Dispatchers.getDefault();
                AnonymousClass2 anonymousClass4 = new AnonymousClass2(list3, query, null);
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 3;
                objWithContext2 = BuildersKt.withContext(coroutineDispatcher5, anonymousClass4, anonymousClass1);
                if (objWithContext2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objWithContext2;
            case 3:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.usage.UsageReportLoader$load$2, reason: invalid class name */
    /* JADX INFO: compiled from: UsageReportLoader.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/usage/UsageReport;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.usage.UsageReportLoader$load$2", f = "UsageReportLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super UsageReport>, Object> {
        final /* synthetic */ UsageQuery $query;
        final /* synthetic */ List<UsageRow> $rows;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<UsageRow> list, UsageQuery usageQuery, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$rows = list;
            this.$query = usageQuery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$rows, this.$query, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super UsageReport> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return UsageReportBuilder.INSTANCE.build(this.$rows, this.$query);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final long sinceMs$app_githubDebug(UsageQuery q) {
        LocalDate first;
        Intrinsics.checkNotNullParameter(q, "q");
        LocalDate today = Instant.ofEpochMilli(q.getNowMs()).atZone(q.getZone()).toLocalDate();
        switch (WhenMappings.$EnumSwitchMapping$0[q.getRange().ordinal()]) {
            case 1:
                first = today;
                break;
            case 2:
                first = today.minusDays(6L);
                break;
            case 3:
                first = today.minusDays(29L);
                break;
            case 4:
                return 0L;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return first.atStartOfDay(q.getZone()).toInstant().toEpochMilli();
    }

    public final UsageRow toUsageRow$app_githubDebug(UsageRowRecord $this$toUsageRow) {
        Intrinsics.checkNotNullParameter($this$toUsageRow, "<this>");
        return new UsageRow($this$toUsageRow.getCreatedAt(), $this$toUsageRow.getSessionId(), $this$toUsageRow.getModelId(), $this$toUsageRow.getSessionModelId(), $this$toUsageRow.getModelDisplayName(), $this$toUsageRow.getProviderType(), $this$toUsageRow.getProviderInstanceId(), $this$toUsageRow.getTokenUsage());
    }
}
