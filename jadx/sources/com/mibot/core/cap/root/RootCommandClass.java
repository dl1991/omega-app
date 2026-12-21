package com.mibot.core.cap.root;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.data.repository.WebAppShortcutRepository;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import com.openminis.app.ui.navigation.Routes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: RootCommandClass.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001%B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u0016\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0014H\u0002J\u0016\u0010\u001e\u001a\u00020\u00122\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0014H\u0002J\u0016\u0010 \u001a\u00020\u00122\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0014H\u0002J\u0010\u0010!\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u0005H\u0002J\u001e\u0010$\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0014\u0018\u00010\u00142\u0006\u0010\b\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/mibot/core/cap/root/RootCommandClass;", "", "<init>", "()V", "SYSTEM_COMMAND_PATH", "", "classify", "Lcom/mibot/core/cap/root/RootCommandClass$Kind;", DshToolRegistry.COMMAND_TOOL, "READERS", "", "DUMPSYS_WRITES", "PM_READ", "PRAGMA_READ", "SQLITE_DOT_READ", "SQLITE_FLAGS", "SQLITE_OPTS_WITH_VALUE", "readOnly", "", "words", "", "ASSIGNMENT", "Lkotlin/text/Regex;", "LOCALE_ASSIGNMENTS", "FIND_WRITES", "LOGCAT_READ_FLAGS", "LOGCAT_READ_LONG_VALUES", "LOGCAT_READ_VALUES", "LOGCAT_FILTER", "DMESG_WRITES", "logcatReadOnly", "args", "sqliteReadOnly", "sqlReadOnly", "s", "WRITE_SQL", "split", "Kind", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RootCommandClass {
    public static final String SYSTEM_COMMAND_PATH = "/system/bin";
    public static final RootCommandClass INSTANCE = new RootCommandClass();
    private static final Set<String> READERS = SetsKt.setOf((Object[]) new String[]{"ls", "cat", "head", "tail", "wc", "stat", "du", "df", "grep", "egrep", "fgrep", "id", "whoami", "uname", "getprop", "ps", "pwd", "echo", "printf", "file", "md5sum", "sha1sum", "sha256sum", "sha512sum", "readlink", "realpath", "basename", "dirname", "test", "[", "true", "false", "which", "uptime", "free", "cut", "tr", "strings", "od", "hexdump", "cmp", "diff", "base64", "getenforce", "lsof", "netstat", "nproc", "printenv", "cd", "sleep", "lsattr", "nl", "column", "comm", "expr", "seq", "rev", "fold", "tac"});
    private static final Set<String> DUMPSYS_WRITES = SetsKt.setOf((Object[]) new String[]{"set", "reset", "unplug", "force-idle", "unforce", "enable", "disable", "step", "whitelist", "tempwhitelist", "put", "delete", "clear"});
    private static final Set<String> PM_READ = SetsKt.setOf((Object[]) new String[]{"list", "path", ArchiveStreamFactory.DUMP, "resolve-activity", "query-activities", "query-services", "query-receivers", "get-install-location", "get-max-users", "get-max-running-users", "has-feature", "get-app-links", "get-privapp-permissions"});
    private static final Set<String> PRAGMA_READ = SetsKt.setOf((Object[]) new String[]{"table_info", "table_xinfo", "table_list", "index_list", "index_info", "index_xinfo", "foreign_key_list", "database_list", "user_version", "schema_version", "application_id", "page_count", "page_size", "integrity_check", "quick_check", "compile_options", "encoding", "journal_mode", "function_list", "collation_list", "freelist_count"});
    private static final Set<String> SQLITE_DOT_READ = SetsKt.setOf((Object[]) new String[]{".tables", ".schema", ".indexes", ".indices", ".headers", ".mode", ".dump", ".databases", ".fullschema", ".show", ".width", ".nullvalue", ".separator"});
    private static final Set<String> SQLITE_FLAGS = SetsKt.setOf((Object[]) new String[]{"-header", "-noheader", "-csv", "-json", "-line", "-list", "-column", "-html", "-box", "-table", "-markdown", "-readonly", "-batch", "-bail", "-echo", "-quote", "-tabs", "-ascii"});
    private static final Set<String> SQLITE_OPTS_WITH_VALUE = SetsKt.setOf((Object[]) new String[]{"-separator", "-newline", "-nullvalue"});
    private static final Regex ASSIGNMENT = new Regex("[A-Za-z_][A-Za-z0-9_]*=.*");
    private static final Set<String> LOCALE_ASSIGNMENTS = SetsKt.setOf((Object[]) new String[]{"LANG", "LC_ALL"});
    private static final Set<String> FIND_WRITES = SetsKt.setOf((Object[]) new String[]{"-delete", "-exec", "-execdir", "-ok", "-okdir", "-fprint", "-fprint0", "-fprintf", "-fls"});
    private static final Set<String> LOGCAT_READ_FLAGS = SetsKt.setOf((Object[]) new String[]{"-d", "-D", "-h", "-L", "-g", "-S", "-p", "-s", "-B", "--help", "--last", "--statistics"});
    private static final Set<String> LOGCAT_READ_LONG_VALUES = SetsKt.setOf((Object[]) new String[]{"--buffer", "--format", "--max-count", "--pid", "--regex", "--tail", "--uid"});
    private static final Set<String> LOGCAT_READ_VALUES = SetsKt.plus((Set) LOGCAT_READ_LONG_VALUES, (Iterable) SetsKt.setOf((Object[]) new String[]{"-b", "-e", "-m", "-t", "-T", "-v"}));
    private static final Regex LOGCAT_FILTER = new Regex("[A-Za-z0-9_.][A-Za-z0-9_.:-]*");
    private static final Set<String> DMESG_WRITES = SetsKt.setOf((Object[]) new String[]{"-c", "-C", "-n", "--clear", "--console-level", "--read-clear"});
    private static final List<String> WRITE_SQL = CollectionsKt.listOf((Object[]) new String[]{"insert", "update", "delete", "replace", "drop", "create", "alter", HelperHandoff.METHOD_ATTACH, "detach", "vacuum", "reindex", "load_extension", "writefile", "edit"});

    /* JADX INFO: compiled from: RootCommandClass.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/mibot/core/cap/root/RootCommandClass$Kind;", "", "<init>", "(Ljava/lang/String;I)V", "ReadOnly", "Changes", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Kind {
        ReadOnly,
        Changes;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }
    }

    private RootCommandClass() {
    }

    public final Kind classify(String command) {
        Intrinsics.checkNotNullParameter(command, "command");
        List<List<String>> listSplit = split(command);
        if (listSplit != null && !listSplit.isEmpty()) {
            List<List<String>> $this$all$iv = listSplit;
            boolean z = true;
            if (!($this$all$iv instanceof Collection) || !$this$all$iv.isEmpty()) {
                for (Object element$iv : $this$all$iv) {
                    if (!readOnly((List) element$iv)) {
                        z = false;
                        break;
                    }
                }
            }
            return z ? Kind.ReadOnly : Kind.Changes;
        }
        return Kind.Changes;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01ce A[LOOP:3: B:84:0x0193->B:100:0x01ce, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:191:0x0357  */
    /* JADX WARN: Code duplicated, block: B:217:0x01cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x01c6 A[PHI: r18
      0x01c6: PHI (r18v5 'assignments' java.util.List) = (r18v3 'assignments' java.util.List), (r18v6 'assignments' java.util.List) binds: [B:95:0x01c4, B:91:0x01b9] A[DONT_GENERATE, DONT_INLINE]] */
    private final boolean readOnly(List<String> words) {
        boolean z;
        boolean z2;
        boolean z3;
        int count$iv;
        List assignments;
        boolean z4;
        List<String> $this$takeWhile$iv = words;
        Regex regex = ASSIGNMENT;
        ArrayList list$iv = new ArrayList();
        for (Object item$iv : $this$takeWhile$iv) {
            CharSequence p0 = (CharSequence) item$iv;
            if (!regex.matches(p0)) {
                break;
            }
            list$iv.add(item$iv);
        }
        ArrayList assignments2 = list$iv;
        ArrayList $this$any$iv = assignments2;
        int i = 2;
        Object obj = null;
        if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                Object element$iv = it.next();
                if (!LOCALE_ASSIGNMENTS.contains(StringsKt.substringBefore$default((String) element$iv, '=', (String) null, 2, (Object) null))) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            return false;
        }
        List rest = CollectionsKt.drop(words, assignments2.size());
        if (rest.isEmpty()) {
            return true;
        }
        String name = (String) rest.get(0);
        List<String> listDrop = CollectionsKt.drop(rest, 1);
        if (StringsKt.contains$default((CharSequence) name, '$', false, 2, (Object) null)) {
            return false;
        }
        String name2 = StringsKt.removePrefix(name, (CharSequence) "/system/bin/");
        if (StringsKt.contains$default((CharSequence) name2, IOUtils.DIR_SEPARATOR_UNIX, false, 2, (Object) null)) {
            return false;
        }
        if ((Intrinsics.areEqual(name2, "toybox") || Intrinsics.areEqual(name2, "busybox")) && !listDrop.isEmpty()) {
            name2 = listDrop.get(0);
            listDrop = CollectionsKt.drop(listDrop, 1);
        }
        if (READERS.contains(name2)) {
            return true;
        }
        if (Intrinsics.areEqual(name2, "dumpsys")) {
            Iterable $this$none$iv = listDrop;
            if (($this$none$iv instanceof Collection) && ((Collection) $this$none$iv).isEmpty()) {
                return true;
            }
            for (Object element$iv2 : $this$none$iv) {
                if (DUMPSYS_WRITES.contains((String) element$iv2)) {
                    return false;
                }
            }
            return true;
        }
        if (Intrinsics.areEqual(name2, "date")) {
            Iterable $this$none$iv2 = listDrop;
            if (($this$none$iv2 instanceof Collection) && ((Collection) $this$none$iv2).isEmpty()) {
                return true;
            }
            for (Object element$iv3 : $this$none$iv2) {
                String it2 = (String) element$iv3;
                if (StringsKt.startsWith$default(it2, "-s", false, 2, (Object) null) || StringsKt.startsWith$default(it2, "--set", false, 2, (Object) null)) {
                    return false;
                }
            }
            return true;
        }
        if (Intrinsics.areEqual(name2, "sort")) {
            Iterable $this$none$iv3 = listDrop;
            if (($this$none$iv3 instanceof Collection) && ((Collection) $this$none$iv3).isEmpty()) {
                return true;
            }
            for (Object element$iv4 : $this$none$iv3) {
                String it3 = (String) element$iv4;
                if (!StringsKt.startsWith$default(it3, "-", false, 2, (Object) null) || StringsKt.startsWith$default(it3, "--", false, 2, (Object) null)) {
                    assignments = assignments2;
                } else {
                    assignments = assignments2;
                    if (StringsKt.contains$default((CharSequence) it3, 'o', false, 2, (Object) null)) {
                        z4 = true;
                    }
                    if (z4) {
                        return false;
                    }
                    assignments2 = assignments;
                }
                if (StringsKt.startsWith$default(it3, "--output", false, 2, (Object) null)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    return false;
                }
                assignments2 = assignments;
            }
            return true;
        }
        if (Intrinsics.areEqual(name2, "uniq")) {
            Iterable $this$count$iv = listDrop;
            if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                count$iv = 0;
            } else {
                count$iv = 0;
                for (Object element$iv5 : $this$count$iv) {
                    if (!StringsKt.startsWith$default((String) element$iv5, "-", false, 2, (Object) null) && (count$iv = count$iv + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            return count$iv <= 1;
        }
        if (Intrinsics.areEqual(name2, "find")) {
            Iterable $this$none$iv4 = listDrop;
            if (($this$none$iv4 instanceof Collection) && ((Collection) $this$none$iv4).isEmpty()) {
                return true;
            }
            for (Object element$iv6 : $this$none$iv4) {
                if (FIND_WRITES.contains((String) element$iv6)) {
                    return false;
                }
            }
            return true;
        }
        if (Intrinsics.areEqual(name2, "logcat")) {
            return logcatReadOnly(listDrop);
        }
        if (Intrinsics.areEqual(name2, "dmesg")) {
            Iterable $this$none$iv5 = listDrop;
            if (($this$none$iv5 instanceof Collection) && ((Collection) $this$none$iv5).isEmpty()) {
                return true;
            }
            for (Object element$iv7 : $this$none$iv5) {
                if (DMESG_WRITES.contains((String) element$iv7)) {
                    return false;
                }
            }
            return true;
        }
        if (!Intrinsics.areEqual(name2, WebAppShortcutRepository.SCOPE_MOUNT) && !Intrinsics.areEqual(name2, "env")) {
            if (Intrinsics.areEqual(name2, "pm")) {
                return CollectionsKt.contains(PM_READ, CollectionsKt.firstOrNull((List) listDrop));
            }
            if (Intrinsics.areEqual(name2, "cmd")) {
                return Intrinsics.areEqual(CollectionsKt.firstOrNull((List) listDrop), MainScreenWatch.KEY_PACKAGE) && CollectionsKt.contains(PM_READ, CollectionsKt.getOrNull(listDrop, 1));
            }
            if (!Intrinsics.areEqual(name2, Routes.SETTINGS)) {
                if (Intrinsics.areEqual(name2, "sqlite3")) {
                    return sqliteReadOnly(listDrop);
                }
                return false;
            }
            Iterable $this$dropWhile$iv = listDrop;
            boolean yielding$iv = false;
            ArrayList list$iv2 = new ArrayList();
            for (Object item$iv2 : $this$dropWhile$iv) {
                if (yielding$iv) {
                    list$iv2.add(item$iv2);
                } else {
                    String it4 = (String) item$iv2;
                    if (StringsKt.startsWith$default(it4, "--", false, i, obj)) {
                        z2 = true;
                    } else {
                        String $this$all$iv = it4;
                        int i2 = 0;
                        while (true) {
                            if (i2 >= $this$all$iv.length()) {
                                z3 = true;
                                break;
                            }
                            char element$iv8 = $this$all$iv.charAt(i2);
                            if (!Character.isDigit(element$iv8)) {
                                z3 = false;
                                break;
                            }
                            i2++;
                        }
                        if (z3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    if (!z2) {
                        list$iv2.add(item$iv2);
                        yielding$iv = true;
                        i = 2;
                        obj = null;
                    }
                }
                i = 2;
                obj = null;
            }
            String it5 = (String) CollectionsKt.firstOrNull((List) list$iv2);
            return Intrinsics.areEqual(it5, "get") || Intrinsics.areEqual(it5, "list");
        }
        return listDrop.isEmpty();
    }

    private final boolean logcatReadOnly(List<String> args) {
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= args.size()) {
                return true;
            }
            int i2 = i + 1;
            String arg = args.get(i);
            if (Intrinsics.areEqual(arg, "--")) {
                return true;
            }
            if (!LOGCAT_READ_FLAGS.contains(arg) && !LOGCAT_FILTER.matches(arg)) {
                if (LOGCAT_READ_VALUES.contains(arg)) {
                    int i3 = i2 + 1;
                    CharSequence value = (String) CollectionsKt.getOrNull(args, i2);
                    if (value == null) {
                        return false;
                    }
                    if (!(value.length() == 0)) {
                        CharSequence $this$any$iv = value;
                        int i4 = 0;
                        while (true) {
                            if (i4 < $this$any$iv.length()) {
                                char element$iv = $this$any$iv.charAt(i4);
                                if (StringsKt.contains$default((CharSequence) "*?[{", element$iv, false, 2, (Object) null)) {
                                    break;
                                }
                                i4++;
                            } else {
                                z = false;
                                break;
                            }
                        }
                        if (!z) {
                            i = i3;
                        }
                    }
                    return false;
                }
                if (!StringsKt.contains$default((CharSequence) arg, '=', false, 2, (Object) null) || !LOGCAT_READ_LONG_VALUES.contains(StringsKt.substringBefore$default(arg, '=', (String) null, 2, (Object) null))) {
                    return false;
                }
                CharSequence $this$any$iv2 = StringsKt.substringAfter$default(arg, '=', (String) null, 2, (Object) null);
                int i5 = 0;
                while (true) {
                    if (i5 < $this$any$iv2.length()) {
                        char element$iv2 = $this$any$iv2.charAt(i5);
                        if (StringsKt.contains$default((CharSequence) "*?[{", element$iv2, false, 2, (Object) null)) {
                            break;
                        }
                        i5++;
                    } else {
                        z = false;
                        break;
                    }
                }
                if (z) {
                    return false;
                }
            }
            i = i2;
        }
    }

    private final boolean sqliteReadOnly(List<String> args) {
        boolean z;
        List sql = new ArrayList();
        String db = null;
        int i = 0;
        while (i < args.size()) {
            String a = args.get(i);
            if (db != null || !SQLITE_FLAGS.contains(a)) {
                if (db == null && SQLITE_OPTS_WITH_VALUE.contains(a)) {
                    i++;
                } else if (db == null && Intrinsics.areEqual(a, "-cmd")) {
                    List list = sql;
                    String str = (String) CollectionsKt.getOrNull(args, i + 1);
                    if (str == null) {
                        return false;
                    }
                    list.add(str);
                    i++;
                } else {
                    if (db == null && StringsKt.startsWith$default(a, "-", false, 2, (Object) null)) {
                        return false;
                    }
                    if (db == null) {
                        db = a;
                    } else {
                        sql.add(a);
                    }
                }
            }
            i++;
        }
        if (db == null || sql.isEmpty()) {
            return false;
        }
        List<String> $this$flatMap$iv = sql;
        Collection destination$iv$iv = new ArrayList();
        for (String it : $this$flatMap$iv) {
            Iterable list$iv$iv = StringsKt.split$default((CharSequence) it, new char[]{';'}, false, 0, 6, (Object) null);
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it2 = (String) item$iv$iv;
            destination$iv$iv2.add(StringsKt.trim((CharSequence) it2).toString());
        }
        Iterable $this$filter$iv = (List) destination$iv$iv2;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it3 = (String) element$iv$iv;
            if (it3.length() > 0) {
                destination$iv$iv3.add(element$iv$iv);
            }
        }
        Iterable statements = (List) destination$iv$iv3;
        if (((Collection) statements).isEmpty()) {
            return false;
        }
        Iterable $this$all$iv = statements;
        if (($this$all$iv instanceof Collection) && ((Collection) $this$all$iv).isEmpty()) {
            z = true;
        } else {
            for (Object element$iv : $this$all$iv) {
                String p0 = (String) element$iv;
                if (!sqlReadOnly(p0)) {
                    z = false;
                }
            }
            z = true;
        }
        return z;
    }

    private final boolean sqlReadOnly(String s) {
        String lower = s.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lower, "toLowerCase(...)");
        if (StringsKt.startsWith$default(lower, ".", false, 2, (Object) null)) {
            return SQLITE_DOT_READ.contains(CollectionsKt.first((List) new Regex("\\s+").split(lower, 0)));
        }
        String first = (String) CollectionsKt.first((List) new Regex("[\\s(]+").split(lower, 0));
        switch (first.hashCode()) {
            case -1309162249:
                if (!first.equals("explain")) {
                    return false;
                }
                break;
            case -980228804:
                return first.equals("pragma") && !StringsKt.contains$default((CharSequence) lower, '=', false, 2, (Object) null) && PRAGMA_READ.contains(StringsKt.substringAfter$default(StringsKt.trim((CharSequence) StringsKt.substringBefore$default(StringsKt.trim((CharSequence) StringsKt.removePrefix(lower, (CharSequence) "pragma")).toString(), '(', (String) null, 2, (Object) null)).toString(), '.', (String) null, 2, (Object) null));
            case -906021636:
                if (!first.equals("select")) {
                    return false;
                }
                break;
            default:
                return false;
        }
        Iterable $this$none$iv = WRITE_SQL;
        if (($this$none$iv instanceof Collection) && ((Collection) $this$none$iv).isEmpty()) {
            return true;
        }
        for (Object element$iv : $this$none$iv) {
            String it = (String) element$iv;
            if (new Regex("\\b" + it + "\\b").containsMatchIn(lower)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0232  */
    /* JADX WARN: Code duplicated, block: B:184:0x031a A[LOOP:3: B:174:0x02e9->B:184:0x031a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:256:0x0310 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x017e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:85:0x0188 A[LOOP:7: B:75:0x014d->B:85:0x0188, LOOP_END] */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.util.List] */
    private final List<List<String>> split(String command) {
        boolean single;
        boolean z;
        int i;
        Character orNull;
        int $i$f$takeWhile;
        char c;
        boolean z2;
        boolean z3;
        Character orNull2;
        boolean single2;
        boolean z4;
        int $i$f$takeWhile2;
        Character next;
        boolean single3;
        boolean z5;
        String target = command;
        List commands = new ArrayList();
        Ref.ObjectRef words = new Ref.ObjectRef();
        words.element = new ArrayList();
        StringBuilder word = new StringBuilder();
        Ref.BooleanRef inWord = new Ref.BooleanRef();
        boolean single4 = false;
        boolean z6 = false;
        int i2 = 0;
        while (i2 < command.length()) {
            char c2 = target.charAt(i2);
            Character next2 = StringsKt.getOrNull(target, i2 + 1);
            if (single4) {
                if (c2 == '\'') {
                    single = false;
                    i = 1;
                } else {
                    word.append(c2);
                    single = single4;
                    z = z6;
                    i = 1;
                    z6 = z;
                }
                i2 += i;
                single4 = single;
            } else {
                if (c2 == '\\' && next2 != null) {
                    word.append(next2.charValue());
                    inWord.element = true;
                    i2++;
                    single = single4;
                    i = 1;
                } else {
                    if (c2 == '`' || c2 == '$') {
                        return null;
                    }
                    if (z6) {
                        if (c2 == '\"') {
                            z6 = false;
                            single = single4;
                            i = 1;
                        } else {
                            word.append(c2);
                            single = single4;
                            z = z6;
                            i = 1;
                            z6 = z;
                        }
                    } else if (c2 == '\'') {
                        inWord.element = true;
                        single = true;
                        i = 1;
                    } else if (c2 == '\"') {
                        z6 = true;
                        inWord.element = true;
                        single = single4;
                        i = 1;
                    } else if (c2 == '>' || (c2 == '&' && next2 != null && next2.charValue() == '>')) {
                        boolean single5 = inWord.element;
                        if (single5) {
                            StringBuilder $this$all$iv = word;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= $this$all$iv.length()) {
                                    z3 = true;
                                    break;
                                }
                                char element$iv = $this$all$iv.charAt(i3);
                                if (!Character.isDigit(element$iv)) {
                                    z3 = false;
                                    break;
                                }
                                i3++;
                            }
                            if (z3) {
                                StringsKt.clear(word);
                                inWord.element = false;
                            } else {
                                split$endWord(inWord, words, word);
                            }
                        } else {
                            split$endWord(inWord, words, word);
                        }
                        int i4 = i2 + (c2 == '&' ? 2 : 1);
                        Character orNull3 = StringsKt.getOrNull(target, i4);
                        if ((orNull3 != null && orNull3.charValue() == '>') || ((orNull = StringsKt.getOrNull(target, i4)) != null && orNull.charValue() == '|')) {
                            i4++;
                        }
                        Character orNull4 = StringsKt.getOrNull(target, i4);
                        if (orNull4 != null && orNull4.charValue() == '&') {
                            int i5 = i4 + 1;
                            String $this$takeWhile$iv = StringsKt.drop(target, i5);
                            int length = $this$takeWhile$iv.length();
                            for (int index$iv = 0; index$iv < length; index$iv++) {
                                char it = $this$takeWhile$iv.charAt(index$iv);
                                if (((Character.isDigit(it) || it == '-') ? (char) 1 : (char) 0) == 0) {
                                    String strSubstring = $this$takeWhile$iv.substring(0, index$iv);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                    $this$takeWhile$iv = strSubstring;
                                    break;
                                }
                            }
                            if ($this$takeWhile$iv.length() == 0) {
                                return null;
                            }
                            i2 = i5 + $this$takeWhile$iv.length();
                            z6 = z6;
                            single4 = single4;
                        } else {
                            while (true) {
                                String fd = target;
                                Character orNull5 = StringsKt.getOrNull(fd, i4);
                                if (!(orNull5 != null && CharsKt.isWhitespace(orNull5.charValue()))) {
                                    break;
                                }
                                i4++;
                            }
                            String $this$takeWhile$iv2 = StringsKt.drop(target, i4);
                            int $i$f$takeWhile3 = 0;
                            int index$iv2 = 0;
                            int length2 = $this$takeWhile$iv2.length();
                            while (index$iv2 < length2) {
                                char it2 = $this$takeWhile$iv2.charAt(index$iv2);
                                if (CharsKt.isWhitespace(it2)) {
                                    $i$f$takeWhile = $i$f$takeWhile3;
                                    c = c2;
                                } else {
                                    $i$f$takeWhile = $i$f$takeWhile3;
                                    c = c2;
                                    z2 = StringsKt.contains$default((CharSequence) ";&|()<>", it2, false, 2, (Object) null) ? false : true;
                                    if (!z2) {
                                        String strSubstring2 = $this$takeWhile$iv2.substring(0, index$iv2);
                                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                                        $this$takeWhile$iv2 = strSubstring2;
                                        break;
                                    }
                                    index$iv2++;
                                    $i$f$takeWhile3 = $i$f$takeWhile;
                                    c2 = c;
                                }
                                if (!z2) {
                                    String strSubstring3 = $this$takeWhile$iv2.substring(0, index$iv2);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                                    $this$takeWhile$iv2 = strSubstring3;
                                    break;
                                }
                                index$iv2++;
                                $i$f$takeWhile3 = $i$f$takeWhile;
                                c2 = c;
                            }
                            String target2 = $this$takeWhile$iv2;
                            if (!Intrinsics.areEqual(target2, "/dev/null")) {
                                return null;
                            }
                            i2 = i4 + target2.length();
                            target = command;
                            z6 = z6;
                            single4 = single4;
                        }
                    } else if (c2 == '<') {
                        if (inWord.element) {
                            StringBuilder $this$all$iv2 = word;
                            int i6 = 0;
                            while (true) {
                                if (i6 >= $this$all$iv2.length()) {
                                    z5 = true;
                                    break;
                                }
                                char element$iv2 = $this$all$iv2.charAt(i6);
                                if (!Character.isDigit(element$iv2)) {
                                    z5 = false;
                                    break;
                                }
                                i6++;
                            }
                            if (z5) {
                                StringsKt.clear(word);
                                inWord.element = false;
                            } else {
                                split$endWord(inWord, words, word);
                            }
                        } else {
                            split$endWord(inWord, words, word);
                        }
                        if ((next2 != null && next2.charValue() == '<') || (next2 != null && next2.charValue() == '>')) {
                            return null;
                        }
                        if (next2 != null && next2.charValue() == '(') {
                            return null;
                        }
                        do {
                            i2++;
                            orNull2 = StringsKt.getOrNull(target, i2);
                        } while (orNull2 != null && CharsKt.isWhitespace(orNull2.charValue()));
                        String $this$takeWhile$iv3 = StringsKt.drop(target, i2);
                        int $i$f$takeWhile4 = 0;
                        int index$iv3 = 0;
                        int length3 = $this$takeWhile$iv3.length();
                        while (true) {
                            if (index$iv3 >= length3) {
                                single2 = single4;
                                z4 = z6;
                                break;
                            }
                            int i7 = length3;
                            char it3 = $this$takeWhile$iv3.charAt(index$iv3);
                            if (CharsKt.isWhitespace(it3)) {
                                single2 = single4;
                                z4 = z6;
                                $i$f$takeWhile2 = $i$f$takeWhile4;
                                next = next2;
                            } else {
                                $i$f$takeWhile2 = $i$f$takeWhile4;
                                single2 = single4;
                                z4 = z6;
                                next = next2;
                                single3 = StringsKt.contains$default((CharSequence) ";&|()<>", it3, false, 2, (Object) null) ? false : true;
                                if (!single3) {
                                    String strSubstring4 = $this$takeWhile$iv3.substring(0, index$iv3);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                                    $this$takeWhile$iv3 = strSubstring4;
                                    break;
                                }
                                index$iv3++;
                                length3 = i7;
                                $i$f$takeWhile4 = $i$f$takeWhile2;
                                next2 = next;
                                z6 = z4;
                                single4 = single2;
                            }
                            if (!single3) {
                                String strSubstring5 = $this$takeWhile$iv3.substring(0, index$iv3);
                                Intrinsics.checkNotNullExpressionValue(strSubstring5, "substring(...)");
                                $this$takeWhile$iv3 = strSubstring5;
                                break;
                            }
                            index$iv3++;
                            length3 = i7;
                            $i$f$takeWhile4 = $i$f$takeWhile2;
                            next2 = next;
                            z6 = z4;
                            single4 = single2;
                        }
                        String target3 = $this$takeWhile$iv3;
                        if ((target3.length() == 0) || StringsKt.contains$default((CharSequence) target3, '$', false, 2, (Object) null)) {
                            return null;
                        }
                        i2 += target3.length();
                        z6 = z4;
                        single4 = single2;
                    } else {
                        single = single4;
                        z = z6;
                        if (StringsKt.contains$default((CharSequence) ";&|\n()", c2, false, 2, (Object) null)) {
                            split$endCommand(words, commands, inWord, word);
                            i = 1;
                        } else if (CharsKt.isWhitespace(c2)) {
                            split$endWord(inWord, words, word);
                            i = 1;
                        } else {
                            word.append(c2);
                            i = 1;
                            inWord.element = true;
                        }
                        z6 = z;
                    }
                }
                i2 += i;
                single4 = single;
            }
        }
        boolean z7 = z6;
        if (!single4 && !z7) {
            split$endCommand(words, commands, inWord, word);
            List $this$map$iv = commands;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                Iterable w = (List) item$iv$iv;
                Iterable $this$filter$iv = w;
                Collection destination$iv$iv2 = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    Iterable $this$map$iv2 = $this$map$iv;
                    List commands2 = commands;
                    String it4 = (String) element$iv$iv;
                    Ref.ObjectRef words2 = words;
                    if ((Intrinsics.areEqual(it4, "{") || Intrinsics.areEqual(it4, "}")) ? false : true) {
                        destination$iv$iv2.add(element$iv$iv);
                    }
                    $this$map$iv = $this$map$iv2;
                    commands = commands2;
                    words = words2;
                }
                destination$iv$iv.add((List) destination$iv$iv2);
                $this$map$iv = $this$map$iv;
            }
            Iterable $this$filter$iv2 = (List) destination$iv$iv;
            Collection destination$iv$iv3 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv2) {
                if (!((List) element$iv$iv2).isEmpty()) {
                    destination$iv$iv3.add(element$iv$iv2);
                }
            }
            return (List) destination$iv$iv3;
        }
        return null;
    }

    private static final void split$endWord(Ref.BooleanRef inWord, Ref.ObjectRef<List<String>> objectRef, StringBuilder word) {
        if (inWord.element) {
            objectRef.element.add(word.toString());
        }
        StringsKt.clear(word);
        inWord.element = false;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.util.List] */
    private static final void split$endCommand(Ref.ObjectRef<List<String>> objectRef, List<List<String>> list, Ref.BooleanRef inWord, StringBuilder word) {
        split$endWord(inWord, objectRef, word);
        if (!objectRef.element.isEmpty()) {
            list.add(objectRef.element);
        }
        objectRef.element = new ArrayList();
    }
}
