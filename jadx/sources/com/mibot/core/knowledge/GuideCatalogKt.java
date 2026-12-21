package com.mibot.core.knowledge;

import com.mibot.core.observation.ObservationKt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;

/* JADX INFO: compiled from: GuideCatalog.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0005\u001a\u000e\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, d2 = {"SKILL_FILE", "", "UNAVAILABLE_TOOLS_NOTE", "SANDBOX_TOOLS_NOTE", "toolsNote", "sandboxAvailable", "", "VIEW_LIMIT", "", "FIND_LIMIT", "RECOMMEND_MIN_SCORE", "PERSONAL_KIND", "KNOWLEDGE_KINDS", "", "getKNOWLEDGE_KINDS", "()Ljava/util/Set;", "SKILL_KINDS", "getSKILL_KINDS", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class GuideCatalogKt {
    public static final int FIND_LIMIT = 10;
    public static final int RECOMMEND_MIN_SCORE = 60;
    public static final String SANDBOX_TOOLS_NOTE = "(Note: scripts marked runnable can be run with run_bundled_script; other scripts and tools this phone does not have are not available.)";
    private static final String SKILL_FILE = "SKILL.md";
    public static final String UNAVAILABLE_TOOLS_NOTE = "(Note: scripts mentioned in the text and tools this phone does not have are not available; use only the tools in your tool list.)";
    public static final int VIEW_LIMIT = 12000;
    private static final Set<String> KNOWLEDGE_KINDS = SetsKt.setOf((Object[]) new String[]{KnowledgeIndex.APP, KnowledgeIndex.SITE});
    public static final String PERSONAL_KIND = "personal";
    private static final Set<String> SKILL_KINDS = SetsKt.setOf((Object[]) new String[]{KnowledgeIndex.SKILL, PERSONAL_KIND});

    public static final String toolsNote(boolean sandboxAvailable) {
        return sandboxAvailable ? SANDBOX_TOOLS_NOTE : UNAVAILABLE_TOOLS_NOTE;
    }

    public static final Set<String> getKNOWLEDGE_KINDS() {
        return KNOWLEDGE_KINDS;
    }

    public static final Set<String> getSKILL_KINDS() {
        return SKILL_KINDS;
    }
}
