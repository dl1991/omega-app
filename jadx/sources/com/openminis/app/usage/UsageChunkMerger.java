package com.openminis.app.usage;

import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.data.model.LLMUsage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderUsage.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u0005J\u0018\u0010\u0004\u001a\u00020\b2\b\u0010\u0006\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\bJ#\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/usage/UsageChunkMerger;", "", "<init>", "()V", "merge", "Lcom/openminis/app/usage/UsageChunk;", "state", "c", "Lcom/openminis/app/data/model/LLMUsage;", HelperHandoff.KEY_NEXT, "maxField", "", "a", "b", "(Ljava/lang/Long;Ljava/lang/Long;)Ljava/lang/Long;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UsageChunkMerger {
    public static final int $stable = 0;
    public static final UsageChunkMerger INSTANCE = new UsageChunkMerger();

    private UsageChunkMerger() {
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0030  */
    public final UsageChunk merge(UsageChunk state, UsageChunk c) {
        boolean newly;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(c, "c");
        if (state == null) {
            return c;
        }
        if (c.getCacheRead() != null) {
            long jLongValue = c.getCacheRead().longValue();
            Long cacheRead = state.getCacheRead();
            if (jLongValue > (cacheRead != null ? cacheRead.longValue() : 0L)) {
                newly = true;
            } else {
                newly = false;
            }
        } else {
            newly = false;
        }
        if (c.getInput() == null) {
            lValueOf = state.getInput();
        } else if (newly) {
            lValueOf = c.getInput();
        } else {
            Long input = state.getInput();
            lValueOf = Long.valueOf(Math.max(input != null ? input.longValue() : 0L, c.getInput().longValue()));
        }
        return new UsageChunk(lValueOf, maxField(state.getCacheRead(), c.getCacheRead()), maxField(state.getCacheWrite(), c.getCacheWrite()), maxField(state.getOutput(), c.getOutput()), maxField(state.getReasoning(), c.getReasoning()), state.getCacheKeyPresent() || c.getCacheKeyPresent(), c.getContextTokens());
    }

    public final LLMUsage merge(LLMUsage state, LLMUsage next) {
        UsageChunk stateChunk;
        Intrinsics.checkNotNullParameter(next, "next");
        UsageChunk nextChunk = next.getChunk();
        if (nextChunk == null || state == null || (stateChunk = state.getChunk()) == null) {
            return next;
        }
        return merge(stateChunk, nextChunk).toLLMUsage();
    }

    private final Long maxField(Long a, Long b) {
        if (b == null) {
            return a;
        }
        return Long.valueOf(Math.max(a != null ? a.longValue() : 0L, b.longValue()));
    }
}
