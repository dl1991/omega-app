package com.mibot.core.workspace;

import androidx.core.view.MotionEventCompat;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.observation.ObservationKt;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.function.IntPredicate;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: SandboxPaths.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fJ\u001a\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u0005J\u000e\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0005J\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0005J\u0018\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H\u0002J\u0018\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0013H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/mibot/core/workspace/SandboxPaths;", "", "<init>", "()V", "WORKSPACE", "", "SKILLS", "plainName", "", "n", "hiddenChar", "cp", "", "normalize", "path", "cwd", "isWritable", "normalized", "resolveHost", "Ljava/io/File;", "root", "sandboxRel", "under", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "inside", "f", "base", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SandboxPaths {
    public static final SandboxPaths INSTANCE = new SandboxPaths();
    public static final String SKILLS = "/opt/mika/skills";
    public static final String WORKSPACE = "/workspace";

    private SandboxPaths() {
    }

    public final boolean plainName(String n) {
        Intrinsics.checkNotNullParameter(n, "n");
        return (!(n.length() > 0) || StringsKt.contains$default((CharSequence) n, IOUtils.DIR_SEPARATOR_UNIX, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) n, '\\', false, 2, (Object) null) || Intrinsics.areEqual(n, ".") || Intrinsics.areEqual(n, "..") || !n.codePoints().noneMatch(new IntPredicate() { // from class: com.mibot.core.workspace.SandboxPaths$$ExternalSyntheticLambda0
            @Override // java.util.function.IntPredicate
            public final boolean test(int i) {
                return this.f$0.hiddenChar(i);
            }
        })) ? false : true;
    }

    public final boolean hiddenChar(int cp) {
        return Character.isISOControl(cp) || Character.getType(cp) == 16 || cp == 8232 || cp == 8233;
    }

    public static /* synthetic */ String normalize$default(SandboxPaths sandboxPaths, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = WORKSPACE;
        }
        return sandboxPaths.normalize(str, str2);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String normalize(String path, String cwd) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(cwd, "cwd");
        boolean z = true;
        if ((path.length() == 0) || StringsKt.contains$default((CharSequence) path, (char) 0, false, 2, (Object) null)) {
            return null;
        }
        ArrayDeque parts = new ArrayDeque();
        for (String seg : StringsKt.split$default((CharSequence) (StringsKt.startsWith$default(path, "/", false, 2, (Object) null) ? path : cwd + "/" + path), new char[]{IOUtils.DIR_SEPARATOR_UNIX}, false, 0, 6, (Object) null)) {
            switch (seg.hashCode()) {
                case 0:
                    if (seg.equals("")) {
                        Unit unit = Unit.INSTANCE;
                    } else {
                        parts.addLast(seg);
                        Unit unit2 = Unit.INSTANCE;
                    }
                    break;
                case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                    if (seg.equals(".")) {
                        Unit unit3 = Unit.INSTANCE;
                    } else {
                        parts.addLast(seg);
                        Unit unit4 = Unit.INSTANCE;
                    }
                    break;
                case 1472:
                    if (seg.equals("..")) {
                        if (((String) parts.removeLastOrNull()) == null) {
                            return null;
                        }
                    } else {
                        parts.addLast(seg);
                        Unit unit5 = Unit.INSTANCE;
                    }
                    break;
                default:
                    parts.addLast(seg);
                    Unit unit6 = Unit.INSTANCE;
                    break;
            }
        }
        String n = "/" + CollectionsKt.joinToString$default(parts, "/", null, null, 0, null, null, 62, null);
        if (!INSTANCE.under(n, WORKSPACE) && !INSTANCE.under(n, SKILLS)) {
            z = false;
        }
        if (z) {
            return n;
        }
        return null;
    }

    public final boolean isWritable(String normalized) {
        Intrinsics.checkNotNullParameter(normalized, "normalized");
        return under(normalized, WORKSPACE);
    }

    public final File resolveHost(File root, String sandboxRel) throws IOException {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(sandboxRel, "sandboxRel");
        File base = root.getCanonicalFile();
        File cur = base;
        for (String seg : StringsKt.split$default((CharSequence) sandboxRel, new char[]{IOUtils.DIR_SEPARATOR_UNIX}, false, 0, 6, (Object) null)) {
            if (!(seg.length() == 0) && !Intrinsics.areEqual(seg, ".")) {
                if (Intrinsics.areEqual(seg, "..")) {
                    return null;
                }
                cur = new File(cur, seg);
                Path p = cur.toPath();
                if (!Files.isSymbolicLink(p)) {
                    continue;
                } else {
                    if (!Files.exists(p, new LinkOption[0])) {
                        return null;
                    }
                    cur = cur.getCanonicalFile();
                    Intrinsics.checkNotNull(cur);
                    Intrinsics.checkNotNull(base);
                    if (!inside(cur, base)) {
                        return null;
                    }
                }
            }
        }
        File it = cur.getCanonicalFile();
        SandboxPaths sandboxPaths = INSTANCE;
        Intrinsics.checkNotNull(it);
        Intrinsics.checkNotNull(base);
        if (sandboxPaths.inside(it, base)) {
            return it;
        }
        return null;
    }

    private final boolean under(String p, String root) {
        return Intrinsics.areEqual(p, root) || StringsKt.startsWith$default(p, new StringBuilder().append(root).append("/").toString(), false, 2, (Object) null);
    }

    private final boolean inside(File f, File base) {
        if (!Intrinsics.areEqual(f, base)) {
            String path = f.getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            if (!StringsKt.startsWith$default(path, base.getPath() + File.separator, false, 2, (Object) null)) {
                return false;
            }
        }
        return true;
    }
}
