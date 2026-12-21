package com.mibot.core.cap.web;

import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.core.observation.ObsKind;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.observation.Place;
import com.mibot.core.observation.Trust;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PageReads.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a&\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0000¨\u0006\u0006"}, d2 = {"webRead", "Lcom/mibot/core/observation/Observation;", "text", "", ImagesContract.URL, ChatSearchUnits.TITLE, ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PageReadsKt {
    public static /* synthetic */ Observation webRead$default(String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        return webRead(str, str2, str3);
    }

    public static final Observation webRead(String text, String url, String title) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new Observation(ObsKind.Read, text, WebToolKt.WEB, url != null ? Place.INSTANCE.page(url) : null, title, null, Trust.Untrusted, null, null, 0, 0L, 0, 4000, null);
    }
}
