package com.openminis.app.mibot.plugins;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DshHost.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/openminis/app/mibot/plugins/DshPatch;", "", "<init>", "()V", "SKILL_FS", "", "analyze", "Lcom/openminis/app/mibot/plugins/DshPatch$Info;", "text", "unq", "s", "Info", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DshPatch {
    public static final int $stable = 0;
    public static final DshPatch INSTANCE = new DshPatch();
    public static final String SKILL_FS = "@deepseek-ai/dsh-skill-filesystem";

    private DshPatch() {
    }

    /* JADX INFO: compiled from: DshHost.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/mibot/plugins/DshPatch$Info;", "", "inserted", "", "", "foreignOverrides", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getInserted", "()Ljava/util/List;", "getForeignOverrides", "skillOnly", "", "getSkillOnly", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Info {
        public static final int $stable = 8;
        private final List<String> foreignOverrides;
        private final List<String> inserted;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Info copy$default(Info info, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = info.inserted;
            }
            if ((i & 2) != 0) {
                list2 = info.foreignOverrides;
            }
            return info.copy(list, list2);
        }

        public final List<String> component1() {
            return this.inserted;
        }

        public final List<String> component2() {
            return this.foreignOverrides;
        }

        public final Info copy(List<String> inserted, List<String> foreignOverrides) {
            Intrinsics.checkNotNullParameter(inserted, "inserted");
            Intrinsics.checkNotNullParameter(foreignOverrides, "foreignOverrides");
            return new Info(inserted, foreignOverrides);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Info)) {
                return false;
            }
            Info info = (Info) other;
            return Intrinsics.areEqual(this.inserted, info.inserted) && Intrinsics.areEqual(this.foreignOverrides, info.foreignOverrides);
        }

        public int hashCode() {
            return (this.inserted.hashCode() * 31) + this.foreignOverrides.hashCode();
        }

        public String toString() {
            return "Info(inserted=" + this.inserted + ", foreignOverrides=" + this.foreignOverrides + ")";
        }

        public Info(List<String> inserted, List<String> foreignOverrides) {
            Intrinsics.checkNotNullParameter(inserted, "inserted");
            Intrinsics.checkNotNullParameter(foreignOverrides, "foreignOverrides");
            this.inserted = inserted;
            this.foreignOverrides = foreignOverrides;
        }

        public final List<String> getInserted() {
            return this.inserted;
        }

        public final List<String> getForeignOverrides() {
            return this.foreignOverrides;
        }

        public final boolean getSkillOnly() {
            boolean z;
            if (this.inserted.isEmpty()) {
                return false;
            }
            Iterable $this$all$iv = this.inserted;
            if (($this$all$iv instanceof Collection) && ((Collection) $this$all$iv).isEmpty()) {
                z = true;
            } else {
                for (Object element$iv : $this$all$iv) {
                    String it = (String) element$iv;
                    if (!Intrinsics.areEqual(it, DshPatch.SKILL_FS)) {
                        z = false;
                    }
                }
                z = true;
            }
            return z;
        }
    }

    public final Info analyze(String text) {
        Iterator<String> it;
        Intrinsics.checkNotNullParameter(text, "text");
        List inserted = new ArrayList();
        Set insertedIds = new LinkedHashSet();
        Iterable topIds = (List) new ArrayList();
        boolean inInsert = false;
        int insertIndent = -1;
        Iterator<String> it2 = StringsKt.lines(text).iterator();
        while (it2.hasNext()) {
            String raw = it2.next();
            String line = StringsKt.trimEnd((CharSequence) StringsKt.substringBefore$default(raw, " #", (String) null, 2, (Object) null)).toString();
            if (StringsKt.isBlank(line)) {
                it = it2;
            } else if (StringsKt.startsWith$default(StringsKt.trimStart((CharSequence) line).toString(), "#", false, 2, (Object) null)) {
                it = it2;
            } else {
                int indent = line.length() - StringsKt.trimStart((CharSequence) line).toString().length();
                String t = StringsKt.trim((CharSequence) line).toString();
                if (indent == 0) {
                    it = it2;
                    if (StringsKt.startsWith$default(t, "-", false, 2, (Object) null)) {
                        String body = StringsKt.trim((CharSequence) StringsKt.removePrefix(t, (CharSequence) "-")).toString();
                        inInsert = StringsKt.startsWith$default(body, "insert:", false, 2, (Object) null);
                        insertIndent = -1;
                        if (StringsKt.startsWith$default(body, "id:", false, 2, (Object) null)) {
                            ((Collection) topIds).add(unq(StringsKt.removePrefix(body, (CharSequence) "id:")));
                        }
                        it2 = it;
                    }
                } else {
                    it = it2;
                }
                if (indent > 0 && !inInsert && StringsKt.startsWith$default(t, "insert:", false, 2, (Object) null) && indent <= 2) {
                    inInsert = true;
                    insertIndent = -1;
                    it2 = it;
                } else if (inInsert) {
                    String b = StringsKt.trim((CharSequence) StringsKt.removePrefix(t, (CharSequence) "-")).toString();
                    if (StringsKt.startsWith$default(t, "-", false, 2, (Object) null) && (insertIndent < 0 || indent <= insertIndent)) {
                        insertIndent = indent;
                    }
                    if (insertIndent >= 0 && indent <= insertIndent + 2) {
                        if (StringsKt.startsWith$default(b, "name:", false, 2, (Object) null)) {
                            inserted.add(unq(StringsKt.removePrefix(b, (CharSequence) "name:")));
                        }
                        if (StringsKt.startsWith$default(b, "id:", false, 2, (Object) null)) {
                            insertedIds.add(unq(StringsKt.removePrefix(b, (CharSequence) "id:")));
                        }
                    }
                }
            }
            it2 = it;
        }
        Iterable $this$filter$iv = topIds;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it3 = (String) element$iv$iv;
            if (!insertedIds.contains(it3)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return new Info(inserted, (List) destination$iv$iv);
    }

    private final String unq(String s) {
        return StringsKt.trim(StringsKt.trim((CharSequence) s).toString(), '\'', '\"');
    }
}
