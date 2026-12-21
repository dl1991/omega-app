package com.mibot.core.cap.sandbox;

import androidx.autofill.HintConstants;
import com.mibot.cap.web.UploadStaging;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.workspace.SandboxError;
import com.mibot.core.workspace.SandboxPaths;
import com.mibot.core.workspace.WorkspaceFileGate;
import com.openminis.app.sandbox.offload.SessionsUpdateRules;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;

/* JADX INFO: compiled from: ShareRules.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\tJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\tJ\u000e\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\tJ\"\u0010\u0017\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u0016J\u000e\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/mibot/core/cap/sandbox/ShareRules;", "", "<init>", "()V", "MAX_BYTES", "", "check", "Lkotlin/Pair;", "Ljava/io/File;", "", "sandbox", "Lcom/mibot/core/cap/sandbox/SandboxPort;", "workspace", "path", HintConstants.AUTOFILL_HINT_NAME, "plainName", "", "n", "REFUSED_TYPES", "", "refusedType", "NAME_MAX_BYTES", "", "fitName", "maxBytes", "maxChars", "hiddenChar", "cp", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShareRules {
    public static final long MAX_BYTES = 104857600;
    public static final int NAME_MAX_BYTES = 240;
    public static final ShareRules INSTANCE = new ShareRules();
    private static final Set<String> REFUSED_TYPES = SetsKt.setOf((Object[]) new String[]{"apk", ArchiveStreamFactory.APKS, ArchiveStreamFactory.XAPK, "aab"});

    private ShareRules() {
    }

    public final Pair<File, String> check(SandboxPort sandbox, String workspace, String path, String name) throws SandboxError, IOException {
        String name2;
        Intrinsics.checkNotNullParameter(sandbox, "sandbox");
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intrinsics.checkNotNullParameter(path, "path");
        String p0 = SandboxPaths.normalize$default(SandboxPaths.INSTANCE, path, null, 2, null);
        if (p0 != null) {
            String str = SandboxPaths.INSTANCE.isWritable(p0) ? p0 : null;
            if (str != null) {
                String p = str;
                File f = sandbox.hostPath(workspace, p, true);
                if (f == null) {
                    throw new SandboxError(WorkspaceFileGate.OUTSIDE, "Only files inside /workspace can be shared; links that lead outside are refused.", true);
                }
                if (name == null || (name2 = StringsKt.trim((CharSequence) name).toString()) == null) {
                    name2 = f.getName();
                }
                String given = name2;
                Intrinsics.checkNotNull(given);
                if (!plainName(given)) {
                    throw new SandboxError(SessionsUpdateRules.INVALID_ARGUMENTS, "name: must be a plain file name without control characters", true);
                }
                String saveAs = fitName$default(this, given, 0, 0, 6, null);
                if (!refusedType(saveAs)) {
                    String name3 = f.getName();
                    Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                    if (!refusedType(name3)) {
                        Path hp = f.toPath();
                        if (!Files.exists(hp, LinkOption.NOFOLLOW_LINKS)) {
                            throw new SandboxError(WorkspaceFileGate.FILE_NOT_FOUND, p + " does not exist.", true);
                        }
                        if (!Files.isRegularFile(hp, LinkOption.NOFOLLOW_LINKS)) {
                            throw new SandboxError(WorkspaceFileGate.NOT_A_FILE, p + " is not a regular file.", true);
                        }
                        long size = Files.size(hp);
                        if (size > 104857600) {
                            throw new SandboxError(UploadStaging.FILE_TOO_LARGE, p + " is " + (size >> 20) + " MB; at most 100 MB can be shared.", true);
                        }
                        return TuplesKt.to(f, saveAs);
                    }
                }
                throw new SandboxError("share_refused_type", "App installation packages (.apk, .apks, .xapk, .aab) cannot be shared.", false);
            }
        }
        throw new SandboxError(WorkspaceFileGate.OUTSIDE, "Only files inside /workspace can be shared.", true);
    }

    public final boolean plainName(String n) {
        Intrinsics.checkNotNullParameter(n, "n");
        return SandboxPaths.INSTANCE.plainName(n);
    }

    public final boolean refusedType(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Set<String> set = REFUSED_TYPES;
        String lowerCase = StringsKt.trim((CharSequence) StringsKt.substringAfterLast(name, '.', "")).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return set.contains(lowerCase);
    }

    public static /* synthetic */ String fitName$default(ShareRules shareRules, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 240;
        }
        if ((i3 & 4) != 0) {
            i2 = Integer.MAX_VALUE;
        }
        return shareRules.fitName(str, i, i2);
    }

    private static final int fitName$bytes(String t) {
        byte[] bytes = t.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes.length;
    }

    private static final int fitName$chars(String t) {
        return t.codePointCount(0, t.length());
    }

    public final String fitName(String name, int maxBytes, int maxChars) {
        String ext;
        String strSubstring;
        Intrinsics.checkNotNullParameter(name, "name");
        if (fitName$bytes(name) <= maxBytes && fitName$chars(name) <= maxChars) {
            return name;
        }
        int dot = StringsKt.lastIndexOf$default((CharSequence) name, '.', 0, false, 6, (Object) null);
        if (dot > 0) {
            ext = name.substring(dot);
            Intrinsics.checkNotNullExpressionValue(ext, "substring(...)");
        } else {
            ext = "";
        }
        boolean keepExt = (ext.length() > 0) && fitName$bytes(ext) <= 32 && fitName$chars(ext) < maxChars;
        if (keepExt) {
            strSubstring = name.substring(0, dot);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = name;
        }
        String base = strSubstring;
        int roomBytes = maxBytes - (keepExt ? fitName$bytes(ext) : 0);
        int iFitName$chars = Integer.MAX_VALUE;
        if (maxChars != Integer.MAX_VALUE) {
            iFitName$chars = maxChars - (keepExt ? fitName$chars(ext) : 0);
        }
        int roomChars = iFitName$chars;
        StringBuilder sb = new StringBuilder();
        int used = 0;
        int count = 0;
        int i = 0;
        while (i < base.length() && count < roomChars) {
            int cp = base.codePointAt(i);
            char[] chars = Character.toChars(cp);
            Intrinsics.checkNotNullExpressionValue(chars, "toChars(...)");
            int n = fitName$bytes(new String(chars));
            if (used + n > roomBytes) {
                break;
            }
            sb.appendCodePoint(cp);
            used += n;
            count++;
            i += Character.charCount(cp);
        }
        return ((Object) sb) + (keepExt ? ext : "");
    }

    public final boolean hiddenChar(int cp) {
        return SandboxPaths.INSTANCE.hiddenChar(cp);
    }
}
