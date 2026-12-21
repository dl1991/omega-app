package com.openminis.app.agent.userask;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: UserAskRecovery.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a&\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0000¨\u0006\u0006"}, d2 = {"replaceToolResultOutput", "", "Lcom/openminis/app/agent/userask/UserAskRecovery;", "partsJson", "toolUseId", "output", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UserAskRecoveryKt {
    public static final String replaceToolResultOutput(UserAskRecovery $this$replaceToolResultOutput, String partsJson, String toolUseId, String output) throws JSONException {
        Object objM13175constructorimpl;
        JSONObject v;
        Intrinsics.checkNotNullParameter($this$replaceToolResultOutput, "<this>");
        Intrinsics.checkNotNullParameter(partsJson, "partsJson");
        Intrinsics.checkNotNullParameter(toolUseId, "toolUseId");
        Intrinsics.checkNotNullParameter(output, "output");
        if (!StringsKt.contains$default((CharSequence) partsJson, (CharSequence) toolUseId, false, 2, (Object) null)) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(new JSONArray(partsJson));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        JSONArray arr = (JSONArray) objM13175constructorimpl;
        if (arr == null) {
            return null;
        }
        boolean found = false;
        int length = arr.length();
        for (int i = 0; i < length; i++) {
            JSONObject o = arr.optJSONObject(i);
            if (o != null && Intrinsics.areEqual(o.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY), "toolResult") && (v = o.optJSONObject("value")) != null && Intrinsics.areEqual(v.optString("toolUseId"), toolUseId)) {
                v.put("output", output);
                JSONObject it = v.optJSONObject("snapshot");
                if (it != null) {
                    if (!Intrinsics.areEqual(it.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY), "text")) {
                        it = null;
                    }
                    if (it != null) {
                        it.put("text", CollectionsKt.joinToString$default(CollectionsKt.takeLast(StringsKt.lines(output), 30), StringUtils.LF, null, null, 0, null, null, 62, null));
                    }
                }
                found = true;
            }
        }
        if (found) {
            return arr.toString();
        }
        return null;
    }
}
