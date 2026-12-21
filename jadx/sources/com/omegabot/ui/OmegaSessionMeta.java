package com.omegabot.ui;

import android.content.Context;
import android.content.SharedPreferences;
import com.mibot.core.cap.phone.PhoneGroupKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.json.JSONArray;

/* JADX INFO: compiled from: OmegaDrawer.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u000f\u001a\n \u0011*\u0004\u0018\u00010\u00100\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0002¢\u0006\u0002\u0010\u0014J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0005J$\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u001b2\u0006\u0010\t\u001a\u00020\u000eJ\u001c\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u001bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/omegabot/ui/OmegaSessionMeta;", "", "<init>", "()V", "FILE", "", "_archived", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "archived", "Lkotlinx/coroutines/flow/StateFlow;", "getArchived", "()Lkotlinx/coroutines/flow/StateFlow;", "loaded", "", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "ctx", "Landroid/content/Context;", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "init", "", "isArchived", "id", "setArchived", "ids", "", "forget", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaSessionMeta {
    private static final String FILE = "omega_session_meta";
    private static volatile boolean loaded;
    public static final OmegaSessionMeta INSTANCE = new OmegaSessionMeta();
    private static final MutableStateFlow<Set<String>> _archived = StateFlowKt.MutableStateFlow(SetsKt.emptySet());
    private static final StateFlow<Set<String>> archived = FlowKt.asStateFlow(_archived);
    public static final int $stable = 8;

    private OmegaSessionMeta() {
    }

    public final StateFlow<Set<String>> getArchived() {
        return archived;
    }

    private final SharedPreferences p(Context ctx) {
        return ctx.getApplicationContext().getSharedPreferences(FILE, 0);
    }

    public final void init(Context ctx) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (loaded) {
            return;
        }
        loaded = true;
        MutableStateFlow<Set<String>> mutableStateFlow = _archived;
        try {
            Result.Companion companion = Result.INSTANCE;
            JSONArray jSONArray = new JSONArray(p(ctx).getString("archived", "[]"));
            IntRange intRangeUntil = RangesKt.until(0, jSONArray.length());
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator<Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                arrayList.add(jSONArray.getString(((IntIterator) it).nextInt()));
            }
            objM13175constructorimpl = Result.m13175constructorimpl(CollectionsKt.toSet(arrayList));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Set setEmptySet = SetsKt.emptySet();
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = setEmptySet;
        }
        mutableStateFlow.setValue((Set<String>) objM13175constructorimpl);
    }

    public final boolean isArchived(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return _archived.getValue().contains(id);
    }

    public final void setArchived(Context ctx, Collection<String> ids, boolean archived2) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(ids, "ids");
        init(ctx);
        Set<String> value = _archived.getValue();
        Collection<String> collection = ids;
        Set<String> setPlus = archived2 ? SetsKt.plus((Set) value, (Iterable) collection) : SetsKt.minus((Set) value, (Iterable) CollectionsKt.toSet(collection));
        _archived.setValue(setPlus);
        p(ctx).edit().putString("archived", new JSONArray((Collection) CollectionsKt.toList(setPlus)).toString()).apply();
    }

    public final void forget(Context ctx, Collection<String> ids) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(ids, "ids");
        setArchived(ctx, ids, false);
    }
}
