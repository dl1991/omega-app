package com.openminis.app.agent.jobs;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ModelTierResolver.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/openminis/app/agent/jobs/SubAgentModelChoice;", "", "wire", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getWire", "()Ljava/lang/String;", "SAME_AS_PARENT", "DEFAULT_MODEL", "SUB_MODEL", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum SubAgentModelChoice {
    SAME_AS_PARENT("same_as_me"),
    DEFAULT_MODEL("default_model"),
    SUB_MODEL("sub_model");

    private final String wire;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    SubAgentModelChoice(String wire) {
        this.wire = wire;
    }

    public final String getWire() {
        return this.wire;
    }

    /* JADX INFO: compiled from: ModelTierResolver.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/agent/jobs/SubAgentModelChoice$Companion;", "", "<init>", "()V", "parse", "Lcom/openminis/app/agent/jobs/SubAgentModelChoice;", "raw", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SubAgentModelChoice parse(String raw) {
            String v;
            String string;
            Object obj = null;
            if (raw == null || (string = StringsKt.trim((CharSequence) raw).toString()) == null) {
                v = null;
            } else {
                v = string.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(v, "toLowerCase(...)");
            }
            if (v == null) {
                v = "";
            }
            Iterable $this$firstOrNull$iv = SubAgentModelChoice.getEntries();
            for (Object element$iv : $this$firstOrNull$iv) {
                SubAgentModelChoice it = (SubAgentModelChoice) element$iv;
                if (Intrinsics.areEqual(it.getWire(), v)) {
                    obj = element$iv;
                    break;
                }
            }
            SubAgentModelChoice subAgentModelChoice = (SubAgentModelChoice) obj;
            return subAgentModelChoice == null ? SubAgentModelChoice.SAME_AS_PARENT : subAgentModelChoice;
        }
    }

    public static EnumEntries<SubAgentModelChoice> getEntries() {
        return $ENTRIES;
    }
}
