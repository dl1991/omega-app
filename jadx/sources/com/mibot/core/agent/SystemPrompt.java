package com.mibot.core.agent;

import androidx.autofill.HintConstants;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.prompt.Prompts;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SystemPrompt.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u001c\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bJ\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\fR\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/mibot/core/agent/SystemPrompt;", "", "<init>", "()V", "identity", "", "assemble", "sections", "", "GENERAL", "read", HintConstants.AUTOFILL_HINT_NAME, "read$core", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SystemPrompt {
    private static final String GENERAL = "general";
    public static final SystemPrompt INSTANCE = new SystemPrompt();

    private SystemPrompt() {
    }

    public final String identity() {
        return CollectionsKt.joinToString$default(CollectionsKt.listOf((Object[]) new String[]{Prompts.INSTANCE.system("identity"), Prompts.INSTANCE.system("principles"), read$core("general")}), "\n\n", null, null, 0, null, null, 62, null);
    }

    public final String assemble(String identity, List<String> sections) {
        Intrinsics.checkNotNullParameter(identity, "identity");
        Intrinsics.checkNotNullParameter(sections, "sections");
        return CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) CollectionsKt.listOf(identity), (Iterable) sections), "\n\n", null, null, 0, null, null, 62, null);
    }

    public final String read$core(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return Prompts.INSTANCE.capability(name);
    }
}
