package com.openminis.app.data.repository;

import java.io.File;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SkillDiskSignature.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/data/repository/SkillDiskSignature;", "", "<init>", "()V", "BREAKER_MIN_COUNT", "", "BREAKER_RATIO", "", "skillIdsOnDisk", "", "", "skillsDir", "Ljava/io/File;", "compute", "", "breakerTripped", "", "totalCustom", "missingCustom", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SkillDiskSignature {
    public static final int $stable = 0;
    private static final int BREAKER_MIN_COUNT = 3;
    private static final double BREAKER_RATIO = 0.4d;
    public static final SkillDiskSignature INSTANCE = new SkillDiskSignature();

    private SkillDiskSignature() {
    }

    public final Set<String> skillIdsOnDisk(File skillsDir) {
        Intrinsics.checkNotNullParameter(skillsDir, "skillsDir");
        File[] dirs = skillsDir.listFiles();
        if (dirs == null) {
            return SetsKt.emptySet();
        }
        HashSet ids = new HashSet(dirs.length);
        for (File dir : dirs) {
            if (dir.isDirectory() && new File(dir, "SKILL.md").isFile()) {
                ids.add(dir.getName());
            }
        }
        return ids;
    }

    public final long compute(File skillsDir) {
        Intrinsics.checkNotNullParameter(skillsDir, "skillsDir");
        File[] dirs = skillsDir.listFiles();
        if (dirs == null) {
            return 0L;
        }
        if (dirs.length > 1) {
            ArraysKt.sortWith(dirs, new Comparator() { // from class: com.openminis.app.data.repository.SkillDiskSignature$compute$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    File it = (File) t;
                    File it2 = (File) t2;
                    return ComparisonsKt.compareValues(it.getName(), it2.getName());
                }
            });
        }
        long h = 1125899906842597L;
        for (File dir : dirs) {
            if (dir.isDirectory()) {
                File md = new File(dir, "SKILL.md");
                long j = 31;
                h = (j * ((j * ((j * h) + ((long) dir.getName().hashCode()))) + md.lastModified())) + md.length();
            }
        }
        return h;
    }

    public final boolean breakerTripped(int totalCustom, int missingCustom) {
        return totalCustom >= 3 && missingCustom >= 3 && ((double) missingCustom) / ((double) totalCustom) >= 0.4d;
    }
}
