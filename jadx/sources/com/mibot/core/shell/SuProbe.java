package com.mibot.core.shell;

import com.mibot.core.cap.root.RootCommandClass;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: RootAccess.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\fJ\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0002\u0010\u0013J\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0011J\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006J\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/mibot/core/shell/SuProbe;", "", "<init>", "()V", "DIRS", "", "", "getDIRS", "()Ljava/util/List;", "find", "path", "exists", "Lkotlin/Function1;", "", "UID", "Lkotlin/text/Regex;", HelperHandoff.KEY_UID, "", "output", "(Ljava/lang/String;)Ljava/lang/Integer;", "answer", "Lcom/mibot/core/shell/SuAnswer;", "timedOut", "expectUid", "rootArgs", "su", DshToolRegistry.COMMAND_TOOL, "shellArgs", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SuProbe {
    public static final SuProbe INSTANCE = new SuProbe();
    private static final List<String> DIRS = CollectionsKt.listOf((Object[]) new String[]{RootCommandClass.SYSTEM_COMMAND_PATH, "/system/xbin", "/sbin", "/su/bin", "/system/sbin", "/vendor/bin", "/odm/bin", "/debug_ramdisk"});
    private static final Regex UID = new Regex("uid=(\\d+)");

    private SuProbe() {
    }

    public final List<String> getDIRS() {
        return DIRS;
    }

    public final String find(String path, Function1<? super String, Boolean> exists) {
        Object obj;
        Intrinsics.checkNotNullParameter(exists, "exists");
        Iterable $this$map$iv = StringsKt.split$default((CharSequence) (path == null ? "" : path), new char[]{AbstractJsonLexerKt.COLON}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add(StringsKt.trimEnd(StringsKt.trim((CharSequence) it).toString(), IOUtils.DIR_SEPARATOR_UNIX));
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        Iterator it2 = $this$filter$iv.iterator();
        while (true) {
            obj = null;
            if (!it2.hasNext()) {
                break;
            }
            Object element$iv$iv = it2.next();
            String it3 = (String) element$iv$iv;
            if (StringsKt.startsWith$default(it3, "/", false, 2, (Object) null)) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv2 = CollectionsKt.distinct(CollectionsKt.plus(destination$iv$iv2, (Iterable) DIRS));
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            String it4 = (String) item$iv$iv2;
            destination$iv$iv3.add(it4 + "/su");
        }
        Iterable $this$firstOrNull$iv = (List) destination$iv$iv3;
        for (Object element$iv : $this$firstOrNull$iv) {
            if (exists.invoke(element$iv).booleanValue()) {
                obj = element$iv;
                break;
            }
        }
        return (String) obj;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0080  */
    public final Integer uid(String output) {
        Object element$iv;
        boolean z;
        boolean z2;
        List<String> groupValues;
        String str;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(output, "output");
        MatchResult matchResultFind$default = Regex.find$default(UID, output, 0, 2, null);
        if (matchResultFind$default != null && (groupValues = matchResultFind$default.getGroupValues()) != null && (str = groupValues.get(1)) != null && (intOrNull = StringsKt.toIntOrNull(str)) != null) {
            return intOrNull;
        }
        Sequence $this$firstOrNull$iv = SequencesKt.map(StringsKt.lineSequence(output), new Function1() { // from class: com.mibot.core.shell.SuProbe$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SuProbe.uid$lambda$3((String) obj);
            }
        });
        Iterator it = $this$firstOrNull$iv.iterator();
        do {
            if (!it.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it.next();
            CharSequence it2 = (String) element$iv;
            if (it2.length() > 0) {
                CharSequence $this$all$iv = it2;
                int i = 0;
                while (true) {
                    if (i >= $this$all$iv.length()) {
                        z2 = true;
                        break;
                    }
                    char element$iv2 = $this$all$iv.charAt(i);
                    if (!Character.isDigit(element$iv2)) {
                        z2 = false;
                        break;
                    }
                    i++;
                }
                if (z2) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
        } while (!z);
        String str2 = (String) element$iv;
        if (str2 != null) {
            return StringsKt.toIntOrNull(str2);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String uid$lambda$3(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.trim((CharSequence) it).toString();
    }

    public final SuAnswer answer(String output, boolean timedOut, int expectUid) {
        Intrinsics.checkNotNullParameter(output, "output");
        Integer uid = uid(output);
        if (uid != null && uid.intValue() == expectUid) {
            return SuAnswer.Granted;
        }
        if (uid != null) {
            return SuAnswer.WrongUid;
        }
        return timedOut ? SuAnswer.NoAnswer : SuAnswer.Denied;
    }

    public final List<String> rootArgs(String su, String command) {
        Intrinsics.checkNotNullParameter(su, "su");
        Intrinsics.checkNotNullParameter(command, "command");
        return CollectionsKt.listOf((Object[]) new String[]{su, "-c", command});
    }

    public final List<String> shellArgs(String su, String command) {
        Intrinsics.checkNotNullParameter(su, "su");
        Intrinsics.checkNotNullParameter(command, "command");
        return CollectionsKt.listOf((Object[]) new String[]{su, "2000", "-c", command});
    }
}
