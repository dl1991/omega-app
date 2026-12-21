package com.openminis.app.config.readable;

import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;

/* JADX INFO: compiled from: ConfigReadableRenderer.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/config/readable/ReadableThinkingLabels;", "", "<init>", "()V", "levels", "", "", "getLevels", "()Ljava/util/Map;", "withNotSet", "getWithNotSet", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReadableThinkingLabels {
    public static final ReadableThinkingLabels INSTANCE = new ReadableThinkingLabels();
    private static final Map<String, String> levels = MapsKt.mapOf(TuplesKt.to("off", "Off"), TuplesKt.to("low", "Low"), TuplesKt.to("medium", "Med"), TuplesKt.to("high", "High"), TuplesKt.to("xhigh", "XHigh"), TuplesKt.to("max", "Max"), TuplesKt.to("ultra", "Ultra"));
    private static final Map<String, String> withNotSet = MapsKt.plus(levels, TuplesKt.to("", "Not set"));
    public static final int $stable = 8;

    private ReadableThinkingLabels() {
    }

    public final Map<String, String> getLevels() {
        return levels;
    }

    public final Map<String, String> getWithNotSet() {
        return withNotSet;
    }
}
