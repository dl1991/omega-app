package com.openminis.app.ui.settings;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.data.db.ChatDao;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.usage.LiveInstance;
import com.openminis.app.usage.LiveModel;
import com.openminis.app.usage.UsageGroupBy;
import com.openminis.app.usage.UsageQuery;
import com.openminis.app.usage.UsageRange;
import com.openminis.app.usage.UsageReport;
import com.openminis.app.usage.UsageReportLoader;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.WeekFields;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: UsageStatsScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.UsageStatsScreenKt$UsageStatsScreen$2$1", f = "UsageStatsScreen.kt", i = {0}, l = {230}, m = "invokeSuspend", n = {"zone"}, s = {"L$0"})
final class UsageStatsScreenKt$UsageStatsScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ChatDao $chatDao;
    final /* synthetic */ MutableState<Boolean> $failed$delegate;
    final /* synthetic */ MutableState<UsageGroupBy> $groupBy$delegate;
    final /* synthetic */ Pair<List<LiveInstance>, List<LiveModel>> $live;
    final /* synthetic */ MutableState<LocalDate> $loadedDay$delegate;
    final /* synthetic */ MutableState<Boolean> $loading$delegate;
    final /* synthetic */ MutableState<Boolean> $mergeModels$delegate;
    final /* synthetic */ MutableState<UsageRange> $range$delegate;
    final /* synthetic */ MutableIntState $readForReload$delegate;
    final /* synthetic */ MutableIntState $reloadKey$delegate;
    final /* synthetic */ MutableState<UsageReport> $report$delegate;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    UsageStatsScreenKt$UsageStatsScreen$2$1(Pair<? extends List<LiveInstance>, ? extends List<LiveModel>> pair, ChatDao chatDao, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<UsageRange> mutableState3, MutableState<UsageGroupBy> mutableState4, MutableState<Boolean> mutableState5, MutableIntState mutableIntState, MutableIntState mutableIntState2, MutableState<UsageReport> mutableState6, MutableState<LocalDate> mutableState7, Continuation<? super UsageStatsScreenKt$UsageStatsScreen$2$1> continuation) {
        super(2, continuation);
        this.$live = pair;
        this.$chatDao = chatDao;
        this.$loading$delegate = mutableState;
        this.$failed$delegate = mutableState2;
        this.$range$delegate = mutableState3;
        this.$groupBy$delegate = mutableState4;
        this.$mergeModels$delegate = mutableState5;
        this.$readForReload$delegate = mutableIntState;
        this.$reloadKey$delegate = mutableIntState2;
        this.$report$delegate = mutableState6;
        this.$loadedDay$delegate = mutableState7;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UsageStatsScreenKt$UsageStatsScreen$2$1(this.$live, this.$chatDao, this.$loading$delegate, this.$failed$delegate, this.$range$delegate, this.$groupBy$delegate, this.$mergeModels$delegate, this.$readForReload$delegate, this.$reloadKey$delegate, this.$report$delegate, this.$loadedDay$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.time.LocalDate] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r5v2 */
    public final Object invokeSuspend(Object $result) {
        MutableState<UsageReport> mutableState;
        Object $result2;
        Object $result3;
        ZoneId zone;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? Now = this.label;
        try {
            switch (Now) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    UsageStatsScreenKt.UsageStatsScreen$lambda$26(this.$loading$delegate, true);
                    UsageStatsScreenKt.UsageStatsScreen$lambda$29(this.$failed$delegate, false);
                    ZoneId zone2 = ZoneId.systemDefault();
                    UsageRange usageRangeUsageStatsScreen$lambda$3 = UsageStatsScreenKt.UsageStatsScreen$lambda$3(this.$range$delegate);
                    Intrinsics.checkNotNull(zone2);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    UsageGroupBy usageGroupByUsageStatsScreen$lambda$7 = UsageStatsScreenKt.UsageStatsScreen$lambda$7(this.$groupBy$delegate);
                    boolean z = !UsageStatsScreenKt.UsageStatsScreen$lambda$11(this.$mergeModels$delegate);
                    DayOfWeek firstDayOfWeek = WeekFields.of(Locale.getDefault()).getFirstDayOfWeek();
                    Intrinsics.checkNotNullExpressionValue(firstDayOfWeek, "getFirstDayOfWeek(...)");
                    UsageQuery usageQuery = new UsageQuery(usageRangeUsageStatsScreen$lambda$3, zone2, jCurrentTimeMillis, usageGroupByUsageStatsScreen$lambda$7, z, firstDayOfWeek, (List) this.$live.getFirst(), (List) this.$live.getSecond());
                    boolean fresh = UsageStatsScreenKt.UsageStatsScreen$lambda$19(this.$readForReload$delegate) != UsageStatsScreenKt.UsageStatsScreen$lambda$15(this.$reloadKey$delegate);
                    MutableState<UsageReport> mutableState2 = this.$report$delegate;
                    UsageReportLoader usageReportLoader = UsageReportLoader.INSTANCE;
                    ChatDao chatDao = this.$chatDao;
                    boolean fresh2 = fresh;
                    this.L$0 = zone2;
                    this.L$1 = mutableState2;
                    this.label = 1;
                    Object objLoad = usageReportLoader.load(chatDao, usageQuery, fresh2, (Continuation) this);
                    if (objLoad == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutableState = mutableState2;
                    $result2 = $result;
                    $result3 = objLoad;
                    zone = zone2;
                    break;
                    break;
                case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                    $result3 = $result;
                    mutableState = (MutableState) this.L$1;
                    ZoneId zone3 = (ZoneId) this.L$0;
                    ResultKt.throwOnFailure($result3);
                    zone = zone3;
                    $result2 = $result3;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                mutableState.setValue((UsageReport) $result3);
                this.$readForReload$delegate.setIntValue(UsageStatsScreenKt.UsageStatsScreen$lambda$15(this.$reloadKey$delegate));
                MutableState<LocalDate> mutableState3 = this.$loadedDay$delegate;
                Now = LocalDate.now(zone);
                mutableState3.setValue(Now);
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                e = e2;
                Now = $result2;
                AppLogger.INSTANCE.error("UsageStats", "usage report failed range=" + UsageStatsScreenKt.UsageStatsScreen$lambda$3(this.$range$delegate) + " groupBy=" + UsageStatsScreenKt.UsageStatsScreen$lambda$7(this.$groupBy$delegate) + ": " + e.getClass().getSimpleName() + ": " + e.getMessage());
                UsageStatsScreenKt.UsageStatsScreen$lambda$29(this.$failed$delegate, true);
            }
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception e4) {
            e = e4;
        }
        UsageStatsScreenKt.UsageStatsScreen$lambda$26(this.$loading$delegate, false);
        return Unit.INSTANCE;
    }
}
