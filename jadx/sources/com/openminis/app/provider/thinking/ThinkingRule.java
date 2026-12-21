package com.openminis.app.provider.thinking;

import androidx.webkit.ProxyConfig;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: compiled from: ThinkingRule.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0002+,B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003J\t\u0010$\u001a\u00020\u000bHÆ\u0003JI\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001J\u0013\u0010&\u001a\u00020\u001b2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u000bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u001a\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0018¨\u0006-"}, d2 = {"Lcom/openminis/app/provider/thinking/ThinkingRule;", "", "kind", "Lcom/openminis/app/provider/thinking/ThinkingRule$Kind;", "scope", "Lcom/openminis/app/provider/thinking/ThinkingRule$Scope;", "wireFormat", "Lcom/openminis/app/provider/thinking/ThinkingWireFormat;", "reasoningEcho", "Lcom/openminis/app/provider/thinking/ReasoningEchoPolicy;", "label", "", "id", "<init>", "(Lcom/openminis/app/provider/thinking/ThinkingRule$Kind;Lcom/openminis/app/provider/thinking/ThinkingRule$Scope;Lcom/openminis/app/provider/thinking/ThinkingWireFormat;Lcom/openminis/app/provider/thinking/ReasoningEchoPolicy;Ljava/lang/String;Ljava/lang/String;)V", "getKind", "()Lcom/openminis/app/provider/thinking/ThinkingRule$Kind;", "getScope", "()Lcom/openminis/app/provider/thinking/ThinkingRule$Scope;", "getWireFormat", "()Lcom/openminis/app/provider/thinking/ThinkingWireFormat;", "getReasoningEcho", "()Lcom/openminis/app/provider/thinking/ReasoningEchoPolicy;", "getLabel", "()Ljava/lang/String;", "getId", "isEditable", "", "()Z", "stableId", "getStableId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "Kind", "Scope", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ThinkingRule {
    public static final int $stable = 0;
    private final String id;
    private final Kind kind;
    private final String label;
    private final ReasoningEchoPolicy reasoningEcho;
    private final Scope scope;
    private final ThinkingWireFormat wireFormat;

    public static /* synthetic */ ThinkingRule copy$default(ThinkingRule thinkingRule, Kind kind, Scope scope, ThinkingWireFormat thinkingWireFormat, ReasoningEchoPolicy reasoningEchoPolicy, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            kind = thinkingRule.kind;
        }
        if ((i & 2) != 0) {
            scope = thinkingRule.scope;
        }
        Scope scope2 = scope;
        if ((i & 4) != 0) {
            thinkingWireFormat = thinkingRule.wireFormat;
        }
        ThinkingWireFormat thinkingWireFormat2 = thinkingWireFormat;
        if ((i & 8) != 0) {
            reasoningEchoPolicy = thinkingRule.reasoningEcho;
        }
        ReasoningEchoPolicy reasoningEchoPolicy2 = reasoningEchoPolicy;
        if ((i & 16) != 0) {
            str = thinkingRule.label;
        }
        String str3 = str;
        if ((i & 32) != 0) {
            str2 = thinkingRule.id;
        }
        return thinkingRule.copy(kind, scope2, thinkingWireFormat2, reasoningEchoPolicy2, str3, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Kind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Scope getScope() {
        return this.scope;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ThinkingWireFormat getWireFormat() {
        return this.wireFormat;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ReasoningEchoPolicy getReasoningEcho() {
        return this.reasoningEcho;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final ThinkingRule copy(Kind kind, Scope scope, ThinkingWireFormat wireFormat, ReasoningEchoPolicy reasoningEcho, String label, String id) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(id, "id");
        return new ThinkingRule(kind, scope, wireFormat, reasoningEcho, label, id);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThinkingRule)) {
            return false;
        }
        ThinkingRule thinkingRule = (ThinkingRule) other;
        return this.kind == thinkingRule.kind && Intrinsics.areEqual(this.scope, thinkingRule.scope) && Intrinsics.areEqual(this.wireFormat, thinkingRule.wireFormat) && Intrinsics.areEqual(this.reasoningEcho, thinkingRule.reasoningEcho) && Intrinsics.areEqual(this.label, thinkingRule.label) && Intrinsics.areEqual(this.id, thinkingRule.id);
    }

    public int hashCode() {
        return (((((((((this.kind.hashCode() * 31) + this.scope.hashCode()) * 31) + (this.wireFormat == null ? 0 : this.wireFormat.hashCode())) * 31) + (this.reasoningEcho != null ? this.reasoningEcho.hashCode() : 0)) * 31) + this.label.hashCode()) * 31) + this.id.hashCode();
    }

    public String toString() {
        return "ThinkingRule(kind=" + this.kind + ", scope=" + this.scope + ", wireFormat=" + this.wireFormat + ", reasoningEcho=" + this.reasoningEcho + ", label=" + this.label + ", id=" + this.id + ")";
    }

    public ThinkingRule(Kind kind, Scope scope, ThinkingWireFormat wireFormat, ReasoningEchoPolicy reasoningEcho, String label, String id) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(id, "id");
        this.kind = kind;
        this.scope = scope;
        this.wireFormat = wireFormat;
        this.reasoningEcho = reasoningEcho;
        this.label = label;
        this.id = id;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ThinkingRule(Kind kind, Scope scope, ThinkingWireFormat thinkingWireFormat, ReasoningEchoPolicy reasoningEchoPolicy, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        ReasoningEchoPolicy reasoningEchoPolicy2;
        String str3;
        if ((i & 8) == 0) {
            reasoningEchoPolicy2 = reasoningEchoPolicy;
        } else {
            reasoningEchoPolicy2 = null;
        }
        if ((i & 32) == 0) {
            str3 = str2;
        } else {
            str3 = "";
        }
        this(kind, scope, thinkingWireFormat, reasoningEchoPolicy2, str, str3);
    }

    public final Kind getKind() {
        return this.kind;
    }

    public final Scope getScope() {
        return this.scope;
    }

    public final ThinkingWireFormat getWireFormat() {
        return this.wireFormat;
    }

    public final ReasoningEchoPolicy getReasoningEcho() {
        return this.reasoningEcho;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getId() {
        return this.id;
    }

    public final boolean isEditable() {
        return this.kind == Kind.CUSTOM;
    }

    public final String getStableId() {
        String sp;
        if (this.id.length() > 0) {
            return this.id;
        }
        String sk = this.scope instanceof Scope.ModelPattern ? "modelPattern" : "allModels";
        Scope scope = this.scope;
        Scope.ModelPattern modelPattern = scope instanceof Scope.ModelPattern ? (Scope.ModelPattern) scope : null;
        if (modelPattern == null || (sp = modelPattern.getPattern()) == null) {
            sp = ProxyConfig.MATCH_ALL_SCHEMES;
        }
        return "builtin:" + this.label + ":" + sk + ":" + sp;
    }

    /* JADX INFO: compiled from: ThinkingRule.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/provider/thinking/ThinkingRule$Kind;", "", "<init>", "(Ljava/lang/String;I)V", "CUSTOM", "OFFICIAL_VENDOR", "PROVIDER_TYPE_DEFAULT", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Kind {
        CUSTOM,
        OFFICIAL_VENDOR,
        PROVIDER_TYPE_DEFAULT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ThinkingRule.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \b2\u00020\u0001:\u0003\u0006\u0007\bJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016\u0082\u0001\u0002\t\n¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/provider/thinking/ThinkingRule$Scope;", "", "matches", "", "modelId", "", "AllModels", "ModelPattern", "Companion", "Lcom/openminis/app/provider/thinking/ThinkingRule$Scope$AllModels;", "Lcom/openminis/app/provider/thinking/ThinkingRule$Scope$ModelPattern;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Scope {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.$$INSTANCE;

        boolean matches(String modelId);

        /* JADX INFO: compiled from: ThinkingRule.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/provider/thinking/ThinkingRule$Scope$AllModels;", "Lcom/openminis/app/provider/thinking/ThinkingRule$Scope;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class AllModels implements Scope {
            public static final int $stable = 0;
            public static final AllModels INSTANCE = new AllModels();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AllModels)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1301015942;
            }

            public String toString() {
                return "AllModels";
            }

            private AllModels() {
            }

            @Override // com.openminis.app.provider.thinking.ThinkingRule.Scope
            public boolean matches(String modelId) {
                return DefaultImpls.matches(this, modelId);
            }
        }

        /* JADX INFO: compiled from: ThinkingRule.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/provider/thinking/ThinkingRule$Scope$ModelPattern;", "Lcom/openminis/app/provider/thinking/ThinkingRule$Scope;", "pattern", "", "<init>", "(Ljava/lang/String;)V", "getPattern", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class ModelPattern implements Scope {
            public static final int $stable = 0;
            private final String pattern;

            public static /* synthetic */ ModelPattern copy$default(ModelPattern modelPattern, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = modelPattern.pattern;
                }
                return modelPattern.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getPattern() {
                return this.pattern;
            }

            public final ModelPattern copy(String pattern) {
                Intrinsics.checkNotNullParameter(pattern, "pattern");
                return new ModelPattern(pattern);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ModelPattern) && Intrinsics.areEqual(this.pattern, ((ModelPattern) other).pattern);
            }

            public int hashCode() {
                return this.pattern.hashCode();
            }

            public String toString() {
                return "ModelPattern(pattern=" + this.pattern + ")";
            }

            public ModelPattern(String pattern) {
                Intrinsics.checkNotNullParameter(pattern, "pattern");
                this.pattern = pattern;
            }

            public final String getPattern() {
                return this.pattern;
            }

            @Override // com.openminis.app.provider.thinking.ThinkingRule.Scope
            public boolean matches(String modelId) {
                return DefaultImpls.matches(this, modelId);
            }
        }

        /* JADX INFO: compiled from: ThinkingRule.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class DefaultImpls {
            public static boolean matches(Scope $this, String modelId) {
                Intrinsics.checkNotNullParameter(modelId, "modelId");
                if ($this instanceof AllModels) {
                    return true;
                }
                if (!($this instanceof ModelPattern)) {
                    throw new NoWhenBranchMatchedException();
                }
                Companion companion = Scope.INSTANCE;
                String lowerCase = ((ModelPattern) $this).getPattern().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String strReplace$default = StringsKt.replace$default(lowerCase, '.', Soundex.SILENT_MARKER, false, 4, (Object) null);
                String lowerCase2 = modelId.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                return companion.glob(strReplace$default, StringsKt.replace$default(lowerCase2, '.', Soundex.SILENT_MARKER, false, 4, (Object) null));
            }
        }

        /* JADX INFO: compiled from: ThinkingRule.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Lcom/openminis/app/provider/thinking/ThinkingRule$Scope$Companion;", "", "<init>", "()V", "glob", "", "pattern", "", "input", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final boolean glob(String pattern, String input) {
                Intrinsics.checkNotNullParameter(pattern, "pattern");
                Intrinsics.checkNotNullParameter(input, "input");
                List<String> parts = StringsKt.split$default((CharSequence) pattern, new String[]{ProxyConfig.MATCH_ALL_SCHEMES}, false, 0, 6, (Object) null);
                if (parts.size() == 1) {
                    return Intrinsics.areEqual(input, pattern);
                }
                int cursor = 0;
                int i = 0;
                for (String part : parts) {
                    int i2 = i;
                    i++;
                    if (!(part.length() == 0)) {
                        if (i2 == 0) {
                            if (!StringsKt.startsWith$default(input, part, false, 2, (Object) null)) {
                                return false;
                            }
                            cursor = part.length();
                        } else if (i2 == parts.size() - 1 && !StringsKt.endsWith$default(pattern, ProxyConfig.MATCH_ALL_SCHEMES, false, 2, (Object) null)) {
                            if (!StringsKt.endsWith$default(input, part, false, 2, (Object) null) || input.length() - cursor < part.length()) {
                                return false;
                            }
                        } else {
                            int found = StringsKt.indexOf$default((CharSequence) input, part, cursor, false, 4, (Object) null);
                            if (found < 0) {
                                return false;
                            }
                            cursor = found + part.length();
                        }
                    }
                }
                return true;
            }
        }
    }
}
