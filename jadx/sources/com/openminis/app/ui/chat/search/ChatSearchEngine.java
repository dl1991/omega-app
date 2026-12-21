package com.openminis.app.ui.chat.search;

import com.google.android.gms.actions.SearchIntents;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatSearchEngine.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JB\u0010\u0007\u001a\u0004\u0018\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/ui/chat/search/ChatSearchEngine;", "", "<init>", "()V", "PER_UNIT_LIMIT", "", "TOTAL_LIMIT", "search", "Lcom/openminis/app/ui/chat/search/ChatSearchResult;", "units", "", "Lcom/openminis/app/ui/chat/search/ChatSearchUnit;", SearchIntents.EXTRA_QUERY, "", "perUnitLimit", "totalLimit", "isCancelled", "Lkotlin/Function0;", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatSearchEngine {
    public static final int $stable = 0;
    public static final ChatSearchEngine INSTANCE = new ChatSearchEngine();
    public static final int PER_UNIT_LIMIT = 200;
    public static final int TOTAL_LIMIT = 2000;

    private ChatSearchEngine() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean search$lambda$0() {
        return false;
    }

    public final ChatSearchResult search(List<ChatSearchUnit> units, String query, int perUnitLimit, int totalLimit, Function0<Boolean> isCancelled) {
        Intrinsics.checkNotNullParameter(units, "units");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(isCancelled, "isCancelled");
        String q = ChatSearchMatcher.INSTANCE.normalizedQuery(query);
        int i = 0;
        int n = 1;
        if (!(q.length() == 0)) {
            if (!(ChatSearchMatcher.INSTANCE.foldQuery(q).length() == 0)) {
                ArrayList matches = new ArrayList();
                HashMap countByUnit = new HashMap();
                boolean truncated = false;
                for (ChatSearchUnit unit : units) {
                    int i2 = i;
                    i += n;
                    if (i2 % 64 == 0 && isCancelled.invoke().booleanValue()) {
                        return null;
                    }
                    int remaining = totalLimit - matches.size();
                    if (remaining <= 0) {
                        if (ChatSearchMatcher.INSTANCE.count(q, unit.getText(), n) > 0) {
                            truncated = true;
                            break;
                        }
                    } else {
                        int n2 = ChatSearchMatcher.INSTANCE.count(q, unit.getText(), Math.min(perUnitLimit, remaining + 1));
                        if (n2 > 0) {
                            int kept = Math.min(n2, Math.min(remaining, perUnitLimit));
                            if (n2 > remaining) {
                                truncated = true;
                            }
                            countByUnit.put(unit.getKey(), Integer.valueOf(kept));
                            for (int ordinal = 0; ordinal < kept; ordinal++) {
                                matches.add(new ChatSearchMatch(unit.getKey(), ordinal));
                            }
                            n = 1;
                        }
                    }
                    n = 1;
                }
                return new ChatSearchResult(matches, countByUnit, truncated);
            }
        }
        return ChatSearchResult.INSTANCE.getEMPTY();
    }
}
