package com.openminis.app.data.model;

import androidx.autofill.HintConstants;
import com.google.android.gms.common.internal.ImagesContract;
import java.text.Normalizer;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SubAgentDefinition.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tJ \u0010\f\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u000e\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nJ:\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tR\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/data/model/SubAgentRoster;", "", "<init>", "()V", "normalize", "", "Lcom/openminis/app/data/model/SubAgentDefinition;", "input", "log", "Lkotlin/Function1;", "", "", "resolve", HintConstants.AUTOFILL_HINT_NAME, "roster", "nameKey", "s", "COMBINING_MARKS", "Lkotlin/text/Regex;", "mergeBackup", "Lcom/openminis/app/data/model/SubAgentRoster$BackupMerge;", ImagesContract.LOCAL, "incoming", "BackupMerge", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SubAgentRoster {
    public static final SubAgentRoster INSTANCE = new SubAgentRoster();
    private static final Regex COMBINING_MARKS = new Regex("\\p{Mn}+");
    public static final int $stable = 8;

    private SubAgentRoster() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List normalize$default(SubAgentRoster subAgentRoster, List list, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        return subAgentRoster.normalize(list, function1);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00e1  */
    public final List<SubAgentDefinition> normalize(List<SubAgentDefinition> input, Function1<? super String, Unit> log) {
        SubAgentDefinition builtIn;
        boolean z;
        Intrinsics.checkNotNullParameter(input, "input");
        List<SubAgentDefinition> list = CollectionsKt.toMutableList((Collection) input);
        int index$iv = 0;
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                Object item$iv = it.next();
                SubAgentDefinition it2 = (SubAgentDefinition) item$iv;
                if (Intrinsics.areEqual(it2.getId(), SubAgentDefinition.BUILT_IN_ID)) {
                    break;
                }
                index$iv++;
            } else {
                index$iv = -1;
                break;
            }
        }
        int builtInIndex = index$iv;
        if (builtInIndex < 0) {
            builtIn = SubAgentDefinition.Companion.makeBuiltIn$default(SubAgentDefinition.INSTANCE, 0, 1, null);
            if (log != null) {
                log.invoke("[SubAgents] built-in definition missing — reinserting");
            }
        } else {
            builtIn = (SubAgentDefinition) list.remove(builtInIndex);
            if (!Intrinsics.areEqual(builtIn.getName(), SubAgentDefinition.BUILT_IN_NAME) || !Intrinsics.areEqual(builtIn.getDescription(), SubAgentDefinition.BUILT_IN_DESCRIPTION)) {
                if (log != null) {
                    log.invoke("[SubAgents] restoring the built-in's canonical name/description");
                }
                builtIn = SubAgentDefinition.copy$default(builtIn, null, SubAgentDefinition.BUILT_IN_NAME, SubAgentDefinition.BUILT_IN_DESCRIPTION, null, null, null, false, 0, 0L, 505, null);
            }
        }
        CollectionsKt.sortWith(list, ComparisonsKt.compareBy(new Function1() { // from class: com.openminis.app.data.model.SubAgentRoster$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SubAgentRoster.normalize$lambda$1((SubAgentDefinition) obj);
            }
        }, new Function1() { // from class: com.openminis.app.data.model.SubAgentRoster$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SubAgentRoster.normalize$lambda$2((SubAgentDefinition) obj);
            }
        }));
        if (!builtIn.getExceedsLimits()) {
            List $this$any$iv = list;
            if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
                z = false;
            } else {
                Iterator it3 = $this$any$iv.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        Object element$iv = it3.next();
                        SubAgentDefinition it4 = (SubAgentDefinition) element$iv;
                        if (it4.getExceedsLimits()) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
            }
            if (z) {
                if (log != null) {
                    log.invoke("[SubAgents] one or more definitions exceeded field limits — truncating");
                }
            }
        } else if (log != null) {
            log.invoke("[SubAgents] one or more definitions exceeded field limits — truncating");
        }
        List<SubAgentDefinition> listMutableListOf = CollectionsKt.mutableListOf(SubAgentDefinition.copy$default(builtIn.clamped(), null, null, null, null, null, null, false, 0, 0L, 383, null));
        Set seenNames = SetsKt.mutableSetOf(nameKey(builtIn.getName()));
        int next = 1;
        for (SubAgentDefinition def : list) {
            if (!def.isBuiltIn() && !Intrinsics.areEqual(def.getId(), SubAgentDefinition.BUILT_IN_ID) && !StringsKt.isBlank(def.getName()) && !seenNames.contains(nameKey(def.getName()))) {
                seenNames.add(nameKey(def.getName()));
                listMutableListOf.add(SubAgentDefinition.copy$default(def.clamped(), null, null, null, null, null, null, false, next, 0L, 383, null));
                next++;
            }
        }
        return listMutableListOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable normalize$lambda$1(SubAgentDefinition it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getSortOrder());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable normalize$lambda$2(SubAgentDefinition it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    public final SubAgentDefinition resolve(String name, List<SubAgentDefinition> roster) {
        Intrinsics.checkNotNullParameter(roster, "roster");
        Object obj = null;
        String it = name != null ? INSTANCE.nameKey(name) : null;
        String str = it;
        if (str == null || str.length() == 0) {
            List<SubAgentDefinition> $this$firstOrNull$iv = roster;
            for (Object element$iv : $this$firstOrNull$iv) {
                if (Intrinsics.areEqual(((SubAgentDefinition) element$iv).getId(), SubAgentDefinition.BUILT_IN_ID)) {
                    obj = element$iv;
                    break;
                }
            }
            SubAgentDefinition subAgentDefinition = (SubAgentDefinition) obj;
            return subAgentDefinition == null ? (SubAgentDefinition) CollectionsKt.firstOrNull((List) roster) : subAgentDefinition;
        }
        List<SubAgentDefinition> $this$firstOrNull$iv2 = roster;
        for (Object element$iv2 : $this$firstOrNull$iv2) {
            if (Intrinsics.areEqual(INSTANCE.nameKey(((SubAgentDefinition) element$iv2).getName()), it)) {
                obj = element$iv2;
                break;
            }
        }
        return (SubAgentDefinition) obj;
    }

    public final String nameKey(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        String strNormalize = Normalizer.normalize(StringsKt.trim((CharSequence) s).toString(), Normalizer.Form.NFD);
        Intrinsics.checkNotNullExpressionValue(strNormalize, "normalize(...)");
        String lowerCase = COMBINING_MARKS.replace(strNormalize, "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    /* JADX INFO: compiled from: SubAgentDefinition.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/data/model/SubAgentRoster$BackupMerge;", "", "roster", "", "Lcom/openminis/app/data/model/SubAgentDefinition;", "written", "", "skipped", "<init>", "(Ljava/util/List;II)V", "getRoster", "()Ljava/util/List;", "getWritten", "()I", "getSkipped", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class BackupMerge {
        public static final int $stable = 8;
        private final List<SubAgentDefinition> roster;
        private final int skipped;
        private final int written;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BackupMerge copy$default(BackupMerge backupMerge, List list, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                list = backupMerge.roster;
            }
            if ((i3 & 2) != 0) {
                i = backupMerge.written;
            }
            if ((i3 & 4) != 0) {
                i2 = backupMerge.skipped;
            }
            return backupMerge.copy(list, i, i2);
        }

        public final List<SubAgentDefinition> component1() {
            return this.roster;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getWritten() {
            return this.written;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getSkipped() {
            return this.skipped;
        }

        public final BackupMerge copy(List<SubAgentDefinition> roster, int written, int skipped) {
            Intrinsics.checkNotNullParameter(roster, "roster");
            return new BackupMerge(roster, written, skipped);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BackupMerge)) {
                return false;
            }
            BackupMerge backupMerge = (BackupMerge) other;
            return Intrinsics.areEqual(this.roster, backupMerge.roster) && this.written == backupMerge.written && this.skipped == backupMerge.skipped;
        }

        public int hashCode() {
            return (((this.roster.hashCode() * 31) + Integer.hashCode(this.written)) * 31) + Integer.hashCode(this.skipped);
        }

        public String toString() {
            return "BackupMerge(roster=" + this.roster + ", written=" + this.written + ", skipped=" + this.skipped + ")";
        }

        public BackupMerge(List<SubAgentDefinition> roster, int written, int skipped) {
            Intrinsics.checkNotNullParameter(roster, "roster");
            this.roster = roster;
            this.written = written;
            this.skipped = skipped;
        }

        public final List<SubAgentDefinition> getRoster() {
            return this.roster;
        }

        public final int getSkipped() {
            return this.skipped;
        }

        public final int getWritten() {
            return this.written;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BackupMerge mergeBackup$default(SubAgentRoster subAgentRoster, List list, List list2, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = null;
        }
        return subAgentRoster.mergeBackup(list, list2, function1);
    }

    public final BackupMerge mergeBackup(List<SubAgentDefinition> local, List<SubAgentDefinition> incoming, Function1<? super String, Unit> log) {
        boolean z;
        Intrinsics.checkNotNullParameter(local, "local");
        Intrinsics.checkNotNullParameter(incoming, "incoming");
        List<SubAgentDefinition> mutableList = CollectionsKt.toMutableList((Collection) local);
        int written = 0;
        int skipped = 0;
        for (SubAgentDefinition r : incoming) {
            if (r.isBuiltIn() || Intrinsics.areEqual(r.getId(), SubAgentDefinition.BUILT_IN_ID)) {
                skipped++;
            } else {
                int index$iv = 0;
                Iterator<SubAgentDefinition> it = mutableList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object item$iv = it.next();
                        SubAgentDefinition it2 = (SubAgentDefinition) item$iv;
                        if (Intrinsics.areEqual(it2.getId(), r.getId())) {
                            break;
                        }
                        index$iv++;
                    } else {
                        index$iv = -1;
                        break;
                    }
                }
                int at = index$iv;
                if (at < 0) {
                    List<SubAgentDefinition> $this$any$iv = mutableList;
                    if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
                        z = false;
                    } else {
                        Iterator it3 = $this$any$iv.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                z = false;
                                break;
                            }
                            Object element$iv = it3.next();
                            SubAgentDefinition it4 = (SubAgentDefinition) element$iv;
                            int at2 = at;
                            if (Intrinsics.areEqual(INSTANCE.nameKey(it4.getName()), INSTANCE.nameKey(r.getName()))) {
                                z = true;
                                break;
                            }
                            at = at2;
                        }
                    }
                    if (z) {
                        if (log != null) {
                            log.invoke("backup sub agent '" + r.getName() + "' skipped: a local agent already has that name");
                        }
                        skipped++;
                    } else {
                        mutableList.add(SubAgentDefinition.copy$default(r, null, null, null, null, null, null, false, 0, 0L, 447, null));
                        written++;
                    }
                } else if (r.getUpdatedAt() > mutableList.get(at).getUpdatedAt()) {
                    mutableList.set(at, SubAgentDefinition.copy$default(r, null, null, null, null, null, null, false, 0, 0L, 447, null));
                    written++;
                } else {
                    skipped++;
                }
            }
        }
        return new BackupMerge(normalize(mutableList, log), written, skipped);
    }
}
