package com.mibot.core.agent;

import com.mibot.core.guard.FingerprintsKt;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.observation.Place;
import com.mibot.core.observation.PlaceKind;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.tool.Verb;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NoticePolicy.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u000bJ(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u000bR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/agent/NoticePolicy;", "", "<init>", "()V", "SITE_RESULT_VERBS", "", "Lcom/mibot/core/tool/Verb;", "imageNote", "", "verb", "offScreen", "", "knowledgeAfter", "", "Lcom/mibot/core/agent/KnowledgeLookup;", "place", "Lcom/mibot/core/observation/Place;", "ok", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NoticePolicy {
    public static final NoticePolicy INSTANCE = new NoticePolicy();
    private static final Set<Verb> SITE_RESULT_VERBS = SetsKt.setOf((Object[]) new Verb[]{Verb.Observe, Verb.ListElements, Verb.Navigate, Verb.ReadPage});

    private NoticePolicy() {
    }

    public final String imageNote(Verb verb, boolean offScreen) {
        if (verb == Verb.ViewPastScreens) {
            return Feedback.INSTANCE.get("recalled_note");
        }
        if (offScreen) {
            return Feedback.INSTANCE.get("file_image_note");
        }
        return CollectionsKt.contains(FingerprintsKt.getDIAGNOSTIC_VERBS(), verb) ? Feedback.INSTANCE.get("screenshot_note") : Feedback.INSTANCE.get("action_frame_note");
    }

    public final List<KnowledgeLookup> knowledgeAfter(Verb verb, Place place, boolean ok) {
        if (place == null) {
            return CollectionsKt.emptyList();
        }
        if (place.getKind() == PlaceKind.App && (verb == Verb.Observe || verb == Verb.ListElements)) {
            return CollectionsKt.listOf(new KnowledgeLookup.App(place.getName()));
        }
        if (place.getKind() != PlaceKind.Site || !CollectionsKt.contains(SITE_RESULT_VERBS, verb) || !ok) {
            return CollectionsKt.emptyList();
        }
        String lowerCase = place.getName().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return CollectionsKt.listOf(new KnowledgeLookup.Site(StringsKt.removePrefix(lowerCase, (CharSequence) "www.")));
    }
}
