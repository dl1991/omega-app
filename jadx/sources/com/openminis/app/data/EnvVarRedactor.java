package com.openminis.app.data;

import androidx.webkit.ProxyConfig;
import com.openminis.app.data.repository.EnvVarRepository;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EnvVarRedactor.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007J(\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u00112\u0006\u0010\u0012\u001a\u00020\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0014J\u001a\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u00112\u0006\u0010\u0012\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/data/EnvVarRedactor;", "", "<init>", "()V", "MIN_MATCH_LEN", "", "SYSTEM_REMINDER", "", "envVarRepository", "Lcom/openminis/app/data/repository/EnvVarRepository;", "getEnvVarRepository", "()Lcom/openminis/app/data/repository/EnvVarRepository;", "setEnvVarRepository", "(Lcom/openminis/app/data/repository/EnvVarRepository;)V", "mask", "value", "redact", "Lkotlin/Pair;", "output", "values", "", "redactIfEnabled", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EnvVarRedactor {
    public static final int MIN_MATCH_LEN = 5;
    public static final String SYSTEM_REMINDER = "<system-reminder>Privacy mode is ON: one or more environment variable values were detected in this output and have been masked. Prefer running commands that consume secrets via environment variable references (e.g. `curl -H \"Authorization: Bearer $API_KEY\" ...`) rather than echoing them. If the user needs to inspect raw values, ask them to disable Privacy Mode at Settings → Environment Variables.</system-reminder>";
    private static volatile EnvVarRepository envVarRepository;
    public static final EnvVarRedactor INSTANCE = new EnvVarRedactor();
    public static final int $stable = 8;

    private EnvVarRedactor() {
    }

    public final EnvVarRepository getEnvVarRepository() {
        return envVarRepository;
    }

    public final void setEnvVarRepository(EnvVarRepository envVarRepository2) {
        envVarRepository = envVarRepository2;
    }

    public final String mask(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        int n = value.length();
        if (n < 8) {
            return StringsKt.repeat(ProxyConfig.MATCH_ALL_SCHEMES, n);
        }
        String strSubstring = value.substring(0, 2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strRepeat = StringsKt.repeat(ProxyConfig.MATCH_ALL_SCHEMES, n - 4);
        String strSubstring2 = value.substring(n - 2, n);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring + strRepeat + strSubstring2;
    }

    public final Pair<String, Integer> redact(String output, Collection<String> values) {
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(values, "values");
        Collection<String> $this$filter$iv = values;
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            String it2 = (String) element$iv$iv;
            if (it2.length() >= 5) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$sortedByDescending$iv = CollectionsKt.toSet((List) destination$iv$iv);
        List<String> candidates = CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.openminis.app.data.EnvVarRedactor$redact$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                String it3 = (String) t2;
                String it4 = (String) t;
                return ComparisonsKt.compareValues(Integer.valueOf(it3.length()), Integer.valueOf(it4.length()));
            }
        });
        if (candidates.isEmpty()) {
            return TuplesKt.to(output, 0);
        }
        String current = output;
        int hits = 0;
        for (String v : candidates) {
            if (StringsKt.contains$default((CharSequence) current, (CharSequence) v, false, 2, (Object) null)) {
                current = StringsKt.replace$default(current, v, mask(v), false, 4, (Object) null);
                hits++;
            }
        }
        return TuplesKt.to(current, Integer.valueOf(hits));
    }

    public final Pair<String, Integer> redactIfEnabled(String output) {
        EnvVarRepository repo;
        Intrinsics.checkNotNullParameter(output, "output");
        if (EnvVarPrivacyStore.INSTANCE.isEnabled() && (repo = envVarRepository) != null) {
            Iterable $this$filter$iv = repo.allValuesForRedaction();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                String it = (String) element$iv$iv;
                if (it.length() > 0) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            List values = (List) destination$iv$iv;
            if (values.isEmpty()) {
                return TuplesKt.to(output, 0);
            }
            Pair<String, Integer> pairRedact = redact(output, values);
            String masked = pairRedact.component1();
            int hits = pairRedact.component2().intValue();
            return hits == 0 ? TuplesKt.to(masked, 0) : TuplesKt.to(masked + "\n\n<system-reminder>Privacy mode is ON: one or more environment variable values were detected in this output and have been masked. Prefer running commands that consume secrets via environment variable references (e.g. `curl -H \"Authorization: Bearer $API_KEY\" ...`) rather than echoing them. If the user needs to inspect raw values, ask them to disable Privacy Mode at Settings → Environment Variables.</system-reminder>", Integer.valueOf(hits));
        }
        return TuplesKt.to(output, 0);
    }
}
