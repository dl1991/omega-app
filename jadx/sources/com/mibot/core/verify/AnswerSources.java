package com.mibot.core.verify;

import com.mibot.core.observation.Observation;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.data.session.SessionStorage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnswerSources.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/mibot/core/verify/AnswerSources;", "", "<init>", "()V", "MAX", "", "of", "", "Lcom/mibot/core/verify/AnswerSource;", "ledger", "Lcom/mibot/core/verify/EvidenceLedger;", "goal", "", "answer", SessionStorage.MEDIA_DIR, "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnswerSources {
    public static final AnswerSources INSTANCE = new AnswerSources();
    public static final int MAX = 6;

    private AnswerSources() {
    }

    public final List<AnswerSource> of(EvidenceLedger ledger, String goal, String answer, Map<Integer, ? extends List<Integer>> media) {
        Map<Integer, ? extends List<Integer>> media2 = media;
        Intrinsics.checkNotNullParameter(ledger, "ledger");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(media2, "media");
        List<Observation> listSupporting = ledger.supporting(goal, answer);
        if (listSupporting.isEmpty()) {
            listSupporting = CollectionsKt.listOfNotNull(CollectionsKt.lastOrNull((List) ledger.getAll()));
        }
        List<Observation> $this$map$iv = listSupporting;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Observation it = (Observation) item$iv$iv;
            int id = it.getId();
            String wire = it.getKind().getWire();
            String where = it.getWhere();
            String title = it.getTitle();
            int step = it.getStep();
            List<Integer> listEmptyList = media2.get(Integer.valueOf(it.getStep()));
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            destination$iv$iv.add(new AnswerSource(id, wire, where, title, step, listEmptyList, it.getSource()));
            media2 = media;
        }
        return CollectionsKt.takeLast((List) destination$iv$iv, 6);
    }
}
