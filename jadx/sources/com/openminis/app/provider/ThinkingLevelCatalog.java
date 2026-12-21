package com.openminis.app.provider;

import com.openminis.app.data.model.ThinkingLevel;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: compiled from: ThinkingLevelCatalog.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\nR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/provider/ThinkingLevelCatalog;", "", "<init>", "()V", "rules", "", "Lcom/openminis/app/provider/ThinkingLevelCatalog$Rule;", "normalizedHasPrefix", "", "id", "", "prefix", "declaredMaxLevel", "Lcom/openminis/app/data/model/ThinkingLevel;", "modelId", "Rule", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ThinkingLevelCatalog {
    public static final ThinkingLevelCatalog INSTANCE = new ThinkingLevelCatalog();
    private static final List<Rule> rules = CollectionsKt.listOf((Object[]) new Rule[]{new Rule(new Function1() { // from class: com.openminis.app.provider.ThinkingLevelCatalog$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return Boolean.valueOf(ThinkingLevelCatalog.rules$lambda$0((String) obj));
        }
    }, ThinkingLevel.MAX), new Rule(new Function1() { // from class: com.openminis.app.provider.ThinkingLevelCatalog$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return Boolean.valueOf(ThinkingLevelCatalog.rules$lambda$1((String) obj));
        }
    }, ThinkingLevel.MAX), new Rule(new Function1() { // from class: com.openminis.app.provider.ThinkingLevelCatalog$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return Boolean.valueOf(ThinkingLevelCatalog.rules$lambda$2((String) obj));
        }
    }, ThinkingLevel.MAX), new Rule(new Function1() { // from class: com.openminis.app.provider.ThinkingLevelCatalog$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return Boolean.valueOf(ThinkingLevelCatalog.rules$lambda$3((String) obj));
        }
    }, ThinkingLevel.MAX), new Rule(new Function1() { // from class: com.openminis.app.provider.ThinkingLevelCatalog$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return Boolean.valueOf(ThinkingLevelCatalog.rules$lambda$4((String) obj));
        }
    }, ThinkingLevel.MAX), new Rule(new Function1() { // from class: com.openminis.app.provider.ThinkingLevelCatalog$$ExternalSyntheticLambda9
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return Boolean.valueOf(ThinkingLevelCatalog.rules$lambda$5((String) obj));
        }
    }, ThinkingLevel.XHIGH), new Rule(new Function1() { // from class: com.openminis.app.provider.ThinkingLevelCatalog$$ExternalSyntheticLambda10
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return Boolean.valueOf(ThinkingLevelCatalog.rules$lambda$6((String) obj));
        }
    }, ThinkingLevel.HIGH), new Rule(new Function1() { // from class: com.openminis.app.provider.ThinkingLevelCatalog$$ExternalSyntheticLambda11
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return Boolean.valueOf(ThinkingLevelCatalog.rules$lambda$7((String) obj));
        }
    }, ThinkingLevel.HIGH), new Rule(new Function1() { // from class: com.openminis.app.provider.ThinkingLevelCatalog$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return Boolean.valueOf(ThinkingLevelCatalog.rules$lambda$8((String) obj));
        }
    }, ThinkingLevel.MAX), new Rule(new Function1() { // from class: com.openminis.app.provider.ThinkingLevelCatalog$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return Boolean.valueOf(ThinkingLevelCatalog.rules$lambda$9((String) obj));
        }
    }, ThinkingLevel.MAX), new Rule(new Function1() { // from class: com.openminis.app.provider.ThinkingLevelCatalog$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return Boolean.valueOf(ThinkingLevelCatalog.rules$lambda$10((String) obj));
        }
    }, ThinkingLevel.MAX), new Rule(new Function1() { // from class: com.openminis.app.provider.ThinkingLevelCatalog$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return Boolean.valueOf(ThinkingLevelCatalog.rules$lambda$11((String) obj));
        }
    }, ThinkingLevel.MAX)});
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ThinkingLevelCatalog.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B#\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0007HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/provider/ThinkingLevelCatalog$Rule;", "", "match", "Lkotlin/Function1;", "", "", "max", "Lcom/openminis/app/data/model/ThinkingLevel;", "<init>", "(Lkotlin/jvm/functions/Function1;Lcom/openminis/app/data/model/ThinkingLevel;)V", "getMatch", "()Lkotlin/jvm/functions/Function1;", "getMax", "()Lcom/openminis/app/data/model/ThinkingLevel;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class Rule {
        private final Function1<String, Boolean> match;
        private final ThinkingLevel max;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Rule copy$default(Rule rule, Function1 function1, ThinkingLevel thinkingLevel, int i, Object obj) {
            if ((i & 1) != 0) {
                function1 = rule.match;
            }
            if ((i & 2) != 0) {
                thinkingLevel = rule.max;
            }
            return rule.copy(function1, thinkingLevel);
        }

        public final Function1<String, Boolean> component1() {
            return this.match;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ThinkingLevel getMax() {
            return this.max;
        }

        public final Rule copy(Function1<? super String, Boolean> match, ThinkingLevel max) {
            Intrinsics.checkNotNullParameter(match, "match");
            Intrinsics.checkNotNullParameter(max, "max");
            return new Rule(match, max);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rule)) {
                return false;
            }
            Rule rule = (Rule) other;
            return Intrinsics.areEqual(this.match, rule.match) && this.max == rule.max;
        }

        public int hashCode() {
            return (this.match.hashCode() * 31) + this.max.hashCode();
        }

        public String toString() {
            return "Rule(match=" + this.match + ", max=" + this.max + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Rule(Function1<? super String, Boolean> match, ThinkingLevel max) {
            Intrinsics.checkNotNullParameter(match, "match");
            Intrinsics.checkNotNullParameter(max, "max");
            this.match = match;
            this.max = max;
        }

        public final Function1<String, Boolean> getMatch() {
            return this.match;
        }

        public final ThinkingLevel getMax() {
            return this.max;
        }
    }

    private ThinkingLevelCatalog() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean rules$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.startsWith$default(it, "gpt-6-astra", false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean rules$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.startsWith$default(it, "gpt-6-sol", false, 2, (Object) null) || StringsKt.startsWith$default(it, "gpt-6-luna", false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean rules$lambda$2(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.startsWith$default(it, "gpt-6.1-sol", false, 2, (Object) null) || StringsKt.startsWith$default(it, "gpt-6-1-sol", false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean rules$lambda$3(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.startsWith$default(it, "gpt-5.6-sol", false, 2, (Object) null) || StringsKt.startsWith$default(it, "gpt-5.6-terra", false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean rules$lambda$4(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.startsWith$default(it, "gpt-5.6-luna", false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean rules$lambda$5(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.startsWith$default(it, "gpt-5.5", false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean rules$lambda$6(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.contains$default((CharSequence) it, (CharSequence) "mimo", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) it, (CharSequence) "agnes", false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean rules$lambda$7(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.contains$default((CharSequence) it, (CharSequence) "seed-", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) it, (CharSequence) "bytedance-seed", false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean rules$lambda$8(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.startsWith$default(it, "deepseek-flash", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) it, (CharSequence) "deepseek-v4", false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean rules$lambda$9(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.normalizedHasPrefix(it, "claude-opus-4");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean rules$lambda$10(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.normalizedHasPrefix(it, "claude-opus-5");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean rules$lambda$11(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.normalizedHasPrefix(it, "claude-sonnet-5-5");
    }

    private final boolean normalizedHasPrefix(String id, String prefix) {
        return StringsKt.startsWith$default(StringsKt.replace$default(id, '.', Soundex.SILENT_MARKER, false, 4, (Object) null), prefix, false, 2, (Object) null);
    }

    public final ThinkingLevel declaredMaxLevel(String modelId) {
        Object element$iv;
        Rule it;
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        String lid = modelId.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lid, "toLowerCase(...)");
        Iterable $this$firstOrNull$iv = rules;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (Rule) element$iv;
        } while (!it.getMatch().invoke(lid).booleanValue());
        Rule rule = (Rule) element$iv;
        if (rule != null) {
            return rule.getMax();
        }
        return null;
    }
}
