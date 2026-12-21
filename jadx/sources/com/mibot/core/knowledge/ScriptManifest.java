package com.mibot.core.knowledge;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.workspace.SandboxPaths;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: ScriptManifest.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u0005J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u0005J$\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00112\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0012J\u0010\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/mibot/core/knowledge/ScriptManifest;", "", "<init>", "()V", "NEEDS_NETWORK", "", "json", "Lkotlinx/serialization/json/Json;", "INTERPRETERS", "", "parse", "", "Lcom/mibot/core/knowledge/ScriptEntry;", "text", "interpreterFor", "file", "effectiveRunnable", "Lkotlin/Pair;", "", "e", "networkAllowed", "safe", "rel", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScriptManifest {
    public static final String NEEDS_NETWORK = "needs network access: the user can turn on \"Allow scripts to go online\" (允许脚本联网) in Omega's settings";
    public static final ScriptManifest INSTANCE = new ScriptManifest();
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.mibot.core.knowledge.ScriptManifest$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ScriptManifest.json$lambda$0((JsonBuilder) obj);
        }
    }, 1, null);
    private static final Map<String, String> INTERPRETERS = MapsKt.mapOf(TuplesKt.to("py", "/usr/bin/python3"), TuplesKt.to("mjs", "/usr/bin/node"), TuplesKt.to("js", "/usr/bin/node"), TuplesKt.to("sh", "/bin/sh"));

    private ScriptManifest() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public final List<ScriptEntry> parse(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            Json this_$iv = json;
            this_$iv.getSerializersModule();
            Iterable $this$filter$iv = (Iterable) this_$iv.decodeFromString(new ArrayListSerializer(ScriptEntry.INSTANCE.serializer()), text);
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                ScriptEntry it = (ScriptEntry) element$iv$iv;
                if (INSTANCE.safe(it.getFile())) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            return (List) destination$iv$iv;
        } catch (SerializationException e) {
            return CollectionsKt.emptyList();
        } catch (IllegalArgumentException e2) {
            return CollectionsKt.emptyList();
        }
    }

    public final String interpreterFor(String file) {
        Intrinsics.checkNotNullParameter(file, "file");
        Map<String, String> map = INTERPRETERS;
        String lowerCase = StringsKt.substringAfterLast(file, '.', "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return map.get(lowerCase);
    }

    public final Pair<Boolean, String> effectiveRunnable(ScriptEntry e, boolean networkAllowed) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (e.getRunnable()) {
            if (interpreterFor(e.getFile()) == null) {
                return TuplesKt.to(false, "unsupported script type");
            }
            return (!e.getNetwork() || networkAllowed) ? TuplesKt.to(true, null) : TuplesKt.to(false, NEEDS_NETWORK);
        }
        String reason = e.getReason();
        if (reason == null) {
            reason = "cannot be run for now";
        }
        return TuplesKt.to(false, reason);
    }

    private final boolean safe(String rel) {
        String strNormalize;
        return (StringsKt.isBlank(rel) || StringsKt.startsWith$default(rel, "/", false, 2, (Object) null) || (strNormalize = SandboxPaths.INSTANCE.normalize(rel, "/opt/mika/skills/x")) == null || !StringsKt.startsWith$default(strNormalize, new StringBuilder().append("/opt/mika/skills/x").append("/").toString(), false, 2, (Object) null)) ? false : true;
    }
}
