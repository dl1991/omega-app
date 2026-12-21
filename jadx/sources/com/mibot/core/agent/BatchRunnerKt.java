package com.mibot.core.agent;

import com.mibot.core.access.AppAccessDenied;
import com.mibot.core.observation.ObservationKt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: BatchRunner.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0001H\u0002\u001a\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0013\u001a\u00020\u0014H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"DO_STEPS_TOOL", "", "MIN_STEPS", "", "MAX_STEPS", "EXPECT_MAX", "SETTLE_MS", "", "EXPECT", "EXPECT_GONE", "EXPECT_APP", "WAIT_STABLE", "TIMEOUT_S", "STEP_FIELDS", "", "appAccessDenied", "", "code", "effectKind", "c", "Lkotlinx/serialization/json/JsonObject;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BatchRunnerKt {
    public static final String DO_STEPS_TOOL = "do_steps";
    private static final int EXPECT_MAX = 200;
    private static final int MAX_STEPS = 20;
    private static final int MIN_STEPS = 1;
    private static final long SETTLE_MS = 1500;
    private static final String EXPECT = "expect";
    private static final String EXPECT_GONE = "expect_gone";
    private static final String EXPECT_APP = "expect_app";
    private static final String WAIT_STABLE = "wait_stable";
    private static final String TIMEOUT_S = "timeout_s";
    private static final Set<String> STEP_FIELDS = SetsKt.setOf((Object[]) new String[]{"tool", "args", EXPECT, EXPECT_GONE, EXPECT_APP, WAIT_STABLE, TIMEOUT_S});

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean appAccessDenied(String code) {
        return AppAccessDenied.INSTANCE.isAppAccessCode(code);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String effectKind(JsonObject c) {
        Object obj = c.get("effect");
        JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
        JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) "kind") : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }
}
