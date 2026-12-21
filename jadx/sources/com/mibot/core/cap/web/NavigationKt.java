package com.mibot.core.cap.web;

import androidx.autofill.HintConstants;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.core.observation.ObsKind;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.tool.ToolExecution;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Navigation.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001a\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a\u0010\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0003H\u0000¨\u0006\b"}, d2 = {"pageFact", "Lcom/mibot/core/observation/Observation;", HintConstants.AUTOFILL_HINT_NAME, "", "r", "Lcom/mibot/core/tool/ToolExecution;", "webFact", "text", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class NavigationKt {
    public static final Observation pageFact(String name, ToolExecution r) {
        String it;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(r, "r");
        if (!Intrinsics.areEqual(r.getContent().get("ok"), JsonElementKt.JsonPrimitive((Boolean) true))) {
            return null;
        }
        String strPageFact$res = pageFact$res(r, ImagesContract.URL);
        String strPageFact$res2 = pageFact$res(r, ChatSearchUnits.TITLE);
        String str = "";
        if (strPageFact$res2 == null) {
            strPageFact$res2 = "";
        }
        String it2 = pageFact$res(r, "httpStatus");
        if (it2 != null && (it = ",HTTP 状态 " + it2) != null) {
            str = it;
        }
        return webFact(name + ":网址 " + strPageFact$res + ",网页标题「" + strPageFact$res2 + "」" + str);
    }

    private static final String pageFact$res(ToolExecution $r, String k) {
        Object obj = $r.getContent().get((Object) k);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }

    public static final Observation webFact(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new Observation(ObsKind.Fact, text, WebToolKt.WEB, null, null, null, null, null, null, 0, 0L, 0, 4088, null);
    }
}
