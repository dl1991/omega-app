package com.mibot.core.prompt;

import androidx.autofill.HintConstants;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.uistate.InterfacesKt;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Prompts.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006J\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006J\u000e\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006J\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006JC\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062.\u0010\u0010\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00120\u0011\"\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012¢\u0006\u0002\u0010\u0013J$\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/mibot/core/prompt/Prompts;", "", "<init>", "()V", "cache", "Ljava/util/concurrent/ConcurrentHashMap;", "", "read", "path", "system", HintConstants.AUTOFILL_HINT_NAME, "capability", InterfacesKt.DESCRIBED_ROLE, "entry", "tool", "file", "vars", "", "Lkotlin/Pair;", "(Ljava/lang/String;[Lkotlin/Pair;)Ljava/lang/String;", "fill", "template", "", "PLACEHOLDER", "Lkotlin/text/Regex;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Prompts {
    public static final Prompts INSTANCE = new Prompts();
    private static final ConcurrentHashMap<String, String> cache = new ConcurrentHashMap<>();
    private static final Regex PLACEHOLDER = new Regex("\\{\\{([a-z0-9_]+)\\}\\}");

    private Prompts() {
    }

    public final String read(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        ConcurrentMap $this$getOrPut$iv = cache;
        String string = $this$getOrPut$iv.get(path);
        if (string == null) {
            InputStream resourceAsStream = Prompts.class.getResourceAsStream("/prompts/" + path);
            if (resourceAsStream == null) {
                throw new IllegalStateException(("missing prompts/" + path).toString());
            }
            Reader inputStreamReader = new InputStreamReader(resourceAsStream, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                BufferedReader it = bufferedReader;
                String text = TextStreamsKt.readText(it);
                CloseableKt.closeFinally(bufferedReader, null);
                string = StringsKt.trim((CharSequence) text).toString();
                String strPutIfAbsent = $this$getOrPut$iv.putIfAbsent(path, string);
                if (strPutIfAbsent != null) {
                    string = strPutIfAbsent;
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        }
        Intrinsics.checkNotNullExpressionValue(string, "getOrPut(...)");
        return string;
    }

    public final String system(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return read("system/" + name + ".md");
    }

    public final String capability(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return read("capabilities/" + name + ".md");
    }

    public final String role(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return read("roles/" + name + ".md");
    }

    public final String entry(String tool) {
        Intrinsics.checkNotNullParameter(tool, "tool");
        return read("entries/" + tool + ".md");
    }

    public final String tool(String file, Pair<String, ? extends Object>... vars) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(vars, "vars");
        return fill(read("tools/" + file + ".md"), MapsKt.toMap(vars));
    }

    public final String fill(final String template, final Map<String, ? extends Object> vars) {
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(vars, "vars");
        return PLACEHOLDER.replace(template, new Function1() { // from class: com.mibot.core.prompt.Prompts$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Prompts.fill$lambda$4(vars, template, (MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence fill$lambda$4(Map $vars, String $template, MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        String k = m.getGroupValues().get(1);
        if (!$vars.containsKey(k)) {
            throw new IllegalStateException(("unfilled placeholder {{" + k + "}} in: " + StringsKt.take($template, 80)).toString());
        }
        return String.valueOf($vars.get(k));
    }
}
