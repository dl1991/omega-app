package com.openminis.app.mibot.sandbox;

import android.content.Context;
import android.os.Process;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.system.StructStat;
import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.network.ShellTransparentNet;
import com.openminis.app.sandbox.offload.ConfigOffloadHandler;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import com.openminis.app.ui.chat.PastedTextBufferKt;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.acra.ACRAConstants;
import org.apache.commons.codec.language.bm.Rule;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.lang3.CharUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: LinuxDistro.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002YZB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000bJ\u0016\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000bJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\u000bJ\u000e\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000bJ\u000e\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u000bJ\u0016\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000bJ,\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000b2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001a0\u001dH\u0002J,\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000b2\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001a0\u001dJ,\u0010 \u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000b2\u0014\b\u0002\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001a0\u001dJ\u0010\u0010\"\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u000bH\u0002J,\u0010#\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000b2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001a0\u001dH\u0002J\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00052\u0006\u0010\u0013\u001a\u00020\u000bJ\u001a\u0010%\u001a\u0004\u0018\u00010\u000b2\u0006\u0010&\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u000bH\u0002J\u0010\u0010(\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u000bH\u0002J4\u0010*\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000b2\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001a0\u001dJ,\u0010*\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u000f2\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001a0\u001dJ\u0018\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020-2\u0006\u0010)\u001a\u00020\u000bH\u0002JL\u0010/\u001a\u00020\u001a2\u0006\u00100\u001a\u00020-2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000b2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001a0\u001d2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u000bH\u0002J\u0016\u0010/\u001a\u00020\u001a2\u0006\u00100\u001a\u00020-2\u0006\u0010\u0012\u001a\u00020\u000fJ*\u00106\u001a\u00020\u001a2\u0006\u00107\u001a\u0002082\u0018\u00109\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001a0:H\u0002J\u0010\u0010;\u001a\u0002042\u0006\u0010<\u001a\u000204H\u0002J\u0010\u0010=\u001a\u0002042\u0006\u0010<\u001a\u000204H\u0002J\u0012\u0010>\u001a\u0004\u0018\u00010\u000b2\u0006\u0010?\u001a\u00020\u000bH\u0002J \u0010@\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000fH\u0002J0\u0010A\u001a\u00020B2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020D2\b\u0010F\u001a\u0004\u0018\u00010\u000bJ&\u0010G\u001a\u00020H2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020DJ \u0010I\u001a\u0002042\u0006\u0010J\u001a\u0002082\u0006\u0010K\u001a\u00020D2\u0006\u0010L\u001a\u00020DH\u0002J \u0010M\u001a\u00020\u000b2\u0006\u0010J\u001a\u0002082\u0006\u0010K\u001a\u00020D2\u0006\u0010L\u001a\u00020DH\u0002J \u0010N\u001a\u00020\u001a2\u0006\u00100\u001a\u00020-2\u0006\u0010J\u001a\u0002082\u0006\u0010L\u001a\u00020DH\u0002J\u0018\u0010O\u001a\u00020\u001a2\u0006\u00100\u001a\u00020-2\u0006\u0010P\u001a\u000204H\u0002J\u0018\u0010Q\u001a\u0002082\u0006\u00100\u001a\u00020-2\u0006\u0010<\u001a\u000204H\u0002J\u0010\u0010R\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u000fH\u0002J\u0010\u0010S\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u000fH\u0002J\u0018\u0010T\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u000bH\u0002J\u0012\u0010U\u001a\u0004\u0018\u00010\u000b2\u0006\u0010+\u001a\u00020\u000fH\u0002J \u0010V\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u000f2\u0006\u0010W\u001a\u00020\u000b2\u0006\u0010X\u001a\u00020\u000bH\u0002R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006["}, d2 = {"Lcom/openminis/app/mibot/sandbox/LinuxDistros;", "", "<init>", "()V", Rule.ALL, "", "Lcom/openminis/app/mibot/sandbox/LinuxDistros$Distro;", "getALL", "()Ljava/util/List;", NotificationCompat.CATEGORY_PROGRESS, "Ljava/util/HashMap;", "", "busy", "", "base", "Ljava/io/File;", "ctx", "Landroid/content/Context;", "dir", "id", "rootfs", "find", "state", "isBusy", "installed", "set", "", NotificationCompat.CATEGORY_MESSAGE, "cb", "Lkotlin/Function1;", "install", "", "installWithMessage", "onMessage", "messageToProgress", "installInternal", "urls", "last", "text", "regex", "get", ImagesContract.URL, "download", "file", "openDecompressor", "Ljava/io/InputStream;", "raw", "untar", "input", "counting", "Lcom/openminis/app/mibot/sandbox/LinuxDistros$Counting;", "total", "", "host", "parsePax", "data", "", "on", "Lkotlin/Function2;", "roundUp", "size", "pad", "safe", HintConstants.AUTOFILL_HINT_NAME, "setup", "builder", "Ljava/lang/ProcessBuilder;", "rows", "", "cols", "cmd", RootControl.KEY_START, "Ljava/lang/Process;", "octal", "b", "off", "len", "str", "readFully", "skip", "n", "readData", "rm", "deleteTree", "write", "read", "replaceIn", MainScreenWatch.KEY_FROM, "to", "Distro", "Counting", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LinuxDistros {
    public static final LinuxDistros INSTANCE = new LinuxDistros();
    private static final List<Distro> ALL = CollectionsKt.listOf((Object[]) new Distro[]{new Distro("debian", "Debian 13", "最稳，软件最全", "约 90 MB", "/bin/bash"), new Distro("ubuntu", "Ubuntu 24.04", "教程最多，最常用", "约 30 MB", "/bin/bash"), new Distro("alpine", "Alpine", "极小极快，apk 装软件", "约 4 MB", "/bin/sh")});
    private static final HashMap<String, String> progress = new HashMap<>();
    private static final HashMap<String, Boolean> busy = new HashMap<>();
    public static final int $stable = 8;

    private LinuxDistros() {
    }

    /* JADX INFO: compiled from: LinuxDistro.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/mibot/sandbox/LinuxDistros$Distro;", "", "id", "", HintConstants.AUTOFILL_HINT_NAME, "desc", "size", ShellTransparentNet.SHELL_TAG, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getDesc", "getSize", "getShell", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Distro {
        public static final int $stable = 0;
        private final String desc;
        private final String id;
        private final String name;
        private final String shell;
        private final String size;

        public static /* synthetic */ Distro copy$default(Distro distro, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = distro.id;
            }
            if ((i & 2) != 0) {
                str2 = distro.name;
            }
            String str6 = str2;
            if ((i & 4) != 0) {
                str3 = distro.desc;
            }
            String str7 = str3;
            if ((i & 8) != 0) {
                str4 = distro.size;
            }
            String str8 = str4;
            if ((i & 16) != 0) {
                str5 = distro.shell;
            }
            return distro.copy(str, str6, str7, str8, str5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDesc() {
            return this.desc;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getSize() {
            return this.size;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getShell() {
            return this.shell;
        }

        public final Distro copy(String id, String name, String desc, String size, String shell) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(desc, "desc");
            Intrinsics.checkNotNullParameter(size, "size");
            Intrinsics.checkNotNullParameter(shell, "shell");
            return new Distro(id, name, desc, size, shell);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Distro)) {
                return false;
            }
            Distro distro = (Distro) other;
            return Intrinsics.areEqual(this.id, distro.id) && Intrinsics.areEqual(this.name, distro.name) && Intrinsics.areEqual(this.desc, distro.desc) && Intrinsics.areEqual(this.size, distro.size) && Intrinsics.areEqual(this.shell, distro.shell);
        }

        public int hashCode() {
            return (((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.desc.hashCode()) * 31) + this.size.hashCode()) * 31) + this.shell.hashCode();
        }

        public String toString() {
            return "Distro(id=" + this.id + ", name=" + this.name + ", desc=" + this.desc + ", size=" + this.size + ", shell=" + this.shell + ")";
        }

        public Distro(String id, String name, String desc, String size, String shell) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(desc, "desc");
            Intrinsics.checkNotNullParameter(size, "size");
            Intrinsics.checkNotNullParameter(shell, "shell");
            this.id = id;
            this.name = name;
            this.desc = desc;
            this.size = size;
            this.shell = shell;
        }

        public final String getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public final String getDesc() {
            return this.desc;
        }

        public final String getSize() {
            return this.size;
        }

        public final String getShell() {
            return this.shell;
        }
    }

    public final List<Distro> getALL() {
        return ALL;
    }

    public final File base(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return new File(ctx.getFilesDir(), "linux");
    }

    public final File dir(Context ctx, String id) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(id, "id");
        return new File(base(ctx), id);
    }

    public final File rootfs(Context ctx, String id) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(id, "id");
        return new File(dir(ctx, id), "rootfs");
    }

    public final Distro find(String id) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterable $this$firstOrNull$iv = ALL;
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            Distro it2 = (Distro) element$iv;
            if (Intrinsics.areEqual(it2.getId(), id)) {
                return (Distro) element$iv;
            }
        }
        element$iv = null;
        return (Distro) element$iv;
    }

    public final String state(String id) {
        String str;
        Intrinsics.checkNotNullParameter(id, "id");
        synchronized (progress) {
            str = progress.get(id);
            if (str == null) {
                str = "";
            }
        }
        return str;
    }

    public final boolean isBusy(String id) {
        boolean zAreEqual;
        Intrinsics.checkNotNullParameter(id, "id");
        synchronized (busy) {
            zAreEqual = Intrinsics.areEqual((Object) busy.get(id), (Object) true);
        }
        return zAreEqual;
    }

    public final boolean installed(Context ctx, String id) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(id, "id");
        return new File(dir(ctx, id), ".ok").exists();
    }

    private final void set(String id, String msg, Function1<? super String, Unit> cb) {
        synchronized (progress) {
            progress.put(id, msg);
            Unit unit = Unit.INSTANCE;
        }
        cb.invoke(msg);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void install$default(LinuxDistros linuxDistros, Context context, String str, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = new Function1() { // from class: com.openminis.app.mibot.sandbox.LinuxDistros$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return LinuxDistros.install$lambda$4(((Float) obj2).floatValue());
                }
            };
        }
        linuxDistros.install(context, str, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit install$lambda$4(float it) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit install$lambda$5(Function1 $progress, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        $progress.invoke(Float.valueOf(INSTANCE.messageToProgress(msg)));
        return Unit.INSTANCE;
    }

    public final void install(Context ctx, String id, final Function1<? super Float, Unit> progress2) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(progress2, "progress");
        installInternal(ctx, id, new Function1() { // from class: com.openminis.app.mibot.sandbox.LinuxDistros$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LinuxDistros.install$lambda$5(progress2, (String) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void installWithMessage$default(LinuxDistros linuxDistros, Context context, String str, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = new Function1() { // from class: com.openminis.app.mibot.sandbox.LinuxDistros$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return LinuxDistros.installWithMessage$lambda$6((String) obj2);
                }
            };
        }
        linuxDistros.installWithMessage(context, str, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit installWithMessage$lambda$6(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final void installWithMessage(Context ctx, String id, Function1<? super String, Unit> onMessage) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(onMessage, "onMessage");
        installInternal(ctx, id, onMessage);
    }

    private final float messageToProgress(String msg) {
        if (StringsKt.contains$default((CharSequence) msg, '%', false, 2, (Object) null)) {
            Float floatOrNull = StringsKt.toFloatOrNull(StringsKt.substringAfterLast$default(StringsKt.trim((CharSequence) StringsKt.substringBefore$default(msg, '%', (String) null, 2, (Object) null)).toString(), ' ', (String) null, 2, (Object) null));
            return (floatOrNull != null ? floatOrNull.floatValue() : 0.0f) / 100.0f;
        }
        if (StringsKt.contains$default((CharSequence) msg, (CharSequence) " MB", false, 2, (Object) null)) {
            return 0.5f;
        }
        if (StringsKt.startsWith$default(msg, "安装失败", false, 2, (Object) null)) {
            return 0.0f;
        }
        if (StringsKt.contains$default((CharSequence) msg, (CharSequence) "最后设置", false, 2, (Object) null)) {
            return 0.99f;
        }
        return msg.length() == 0 ? 1.0f : 0.0f;
    }

    private final void installInternal(final Context ctx, final String id, final Function1<? super String, Unit> onMessage) {
        synchronized (busy) {
            if (Intrinsics.areEqual((Object) busy.get(id), (Object) true)) {
                return;
            }
            busy.put(id, true);
            Unit unit = Unit.INSTANCE;
            new Thread(new Runnable() { // from class: com.openminis.app.mibot.sandbox.LinuxDistros$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    LinuxDistros.installInternal$lambda$10(ctx, id, onMessage);
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void installInternal$lambda$10(Context $ctx, String $id, Function1 $onMessage) {
        HashMap<String, Boolean> map;
        try {
            try {
                Context app = $ctx.getApplicationContext();
                LinuxDistros linuxDistros = INSTANCE;
                Intrinsics.checkNotNull(app);
                File d = linuxDistros.dir(app, $id);
                INSTANCE.set($id, "正在找下载地址…", $onMessage);
                List<String> listUrls = INSTANCE.urls($id);
                if (listUrls.isEmpty()) {
                    throw new IOException("所有镜像都连不上，检查一下网络");
                }
                if (d.exists()) {
                    INSTANCE.deleteTree(d);
                }
                File root = INSTANCE.rootfs(app, $id);
                root.mkdirs();
                boolean ok = false;
                for (String url : listUrls) {
                    try {
                        INSTANCE.download(url, root, $id, $onMessage);
                        INSTANCE.set($id, "正在做最后设置…", $onMessage);
                        INSTANCE.setup(app, $id, root);
                        FileOutputStream fileOutputStream = new FileOutputStream(new File(d, ".ok"));
                        try {
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(fileOutputStream, null);
                            INSTANCE.set($id, "", $onMessage);
                            ok = true;
                            break;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(fileOutputStream, th);
                                throw th2;
                            }
                        }
                    } catch (Exception e) {
                        INSTANCE.deleteTree(root);
                        root.mkdirs();
                    }
                }
                if (!ok) {
                    throw new IOException("所有镜像都连不上，检查一下网络");
                }
                map = busy;
                synchronized (map) {
                    busy.put($id, false);
                    Unit unit2 = Unit.INSTANCE;
                }
            } catch (Throwable th3) {
                synchronized (busy) {
                    busy.put($id, false);
                    Unit unit3 = Unit.INSTANCE;
                    throw th3;
                }
            }
        } catch (Exception e2) {
            LinuxDistros linuxDistros2 = INSTANCE;
            String message = e2.getMessage();
            if (message == null) {
                message = "";
            }
            linuxDistros2.set($id, "安装失败：" + message, $onMessage);
            map = busy;
            synchronized (map) {
                busy.put($id, false);
                Unit unit4 = Unit.INSTANCE;
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final List<String> urls(String id) throws IOException {
        Intrinsics.checkNotNullParameter(id, "id");
        ArrayList result = new ArrayList();
        int i = 0;
        switch (id.hashCode()) {
            case -1414758373:
                if (id.equals("alpine")) {
                    String[] prefixes = {"https://mirrors.tuna.tsinghua.edu.cn/alpine", "https://dl-cdn.alpinelinux.org/alpine", "https://mirrors.aliyun.com/alpine"};
                    int length = prefixes.length;
                    while (i < length) {
                        String prefix = prefixes[i];
                        String content = get(prefix + "/latest-stable/releases/aarch64/latest-releases.yaml");
                        String file = last(content, "alpine-minirootfs-[0-9.]+-aarch64\\.tar\\.gz");
                        if (file != null) {
                            result.add(prefix + "/latest-stable/releases/aarch64/" + file);
                        }
                        i++;
                    }
                }
                break;
            case -1335753035:
                if (id.equals("debian")) {
                    String[] prefixes2 = {"https://mirrors.tuna.tsinghua.edu.cn/lxc-images", "https://images.linuxcontainers.org", "https://mirrors.cernet.edu.cn/lxc-images"};
                    int length2 = prefixes2.length;
                    while (i < length2) {
                        String prefix2 = prefixes2[i];
                        String content2 = get(prefix2 + "/images/debian/trixie/arm64/default/");
                        String stamp = last(content2, "20[0-9]{6}_[0-9]{2}:[0-9]{2}");
                        if (stamp != null) {
                            result.add(prefix2 + "/images/debian/trixie/arm64/default/" + stamp + "/rootfs.tar.xz");
                        }
                        i++;
                    }
                }
                break;
            case -851256601:
                if (id.equals("ubuntu")) {
                    String[] prefixes3 = {"https://mirrors.tuna.tsinghua.edu.cn/ubuntu-cdimage", "https://cdimage.ubuntu.com", "https://mirrors.aliyun.com/ubuntu-cdimage"};
                    int length3 = prefixes3.length;
                    while (i < length3) {
                        String prefix3 = prefixes3[i];
                        String content3 = get(prefix3 + "/ubuntu-base/releases/24.04/release/");
                        String file2 = last(content3, "ubuntu-base-24\\.04(\\.[0-9]+)?-base-arm64\\.tar\\.gz");
                        if (file2 != null) {
                            result.add(prefix3 + "/ubuntu-base/releases/24.04/release/" + file2);
                        }
                        i++;
                    }
                }
                break;
        }
        return result;
    }

    private final String last(String text, String regex) {
        Matcher m = Pattern.compile(regex).matcher(text);
        String best = null;
        while (m.find()) {
            String g = m.group();
            if (best == null || g.compareTo(best) > 0) {
                best = g;
            }
        }
        return best;
    }

    private final String get(String url) throws IOException {
        URLConnection uRLConnectionOpenConnection = new URL(url).openConnection();
        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection conn = (HttpURLConnection) uRLConnectionOpenConnection;
        conn.setRequestProperty(HttpHeaders.USER_AGENT, "Mozilla/5.0 (Linux; Android) HarkMulti");
        conn.setConnectTimeout(10000);
        conn.setReadTimeout(PastedTextBufferKt.PASTE_AS_FILE_THRESHOLD);
        conn.setInstanceFollowRedirects(true);
        if (conn.getResponseCode() != 200) {
            throw new IOException("HTTP " + conn.getResponseCode());
        }
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        InputStream inputStream = conn.getInputStream();
        try {
            InputStream ins = inputStream;
            byte[] buf = new byte[8192];
            while (true) {
                int r = ins.read(buf);
                if (r <= 0) {
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(inputStream, null);
                    String string = baos.toString(ACRAConstants.UTF8);
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return string;
                }
                baos.write(buf, 0, r);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(inputStream, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void download$default(LinuxDistros linuxDistros, String str, File file, String str2, Function1 function1, int i, Object obj) throws IOException, ErrnoException {
        if ((i & 8) != 0) {
            function1 = new Function1() { // from class: com.openminis.app.mibot.sandbox.LinuxDistros$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return LinuxDistros.download$lambda$12((String) obj2);
                }
            };
        }
        linuxDistros.download(str, file, str2, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit download$lambda$12(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final void download(String url, File file, String id, Function1<? super String, Unit> cb) throws IOException, ErrnoException {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(cb, "cb");
        URLConnection uRLConnectionOpenConnection = new URL(url).openConnection();
        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection conn = (HttpURLConnection) uRLConnectionOpenConnection;
        conn.setRequestProperty(HttpHeaders.USER_AGENT, "Mozilla/5.0 (Linux; Android) HarkMulti");
        conn.setConnectTimeout(PastedTextBufferKt.PASTE_AS_FILE_THRESHOLD);
        conn.setReadTimeout(30000);
        if (conn.getResponseCode() != 200) {
            throw new IOException("HTTP " + conn.getResponseCode());
        }
        long total = conn.getContentLength();
        Counting counting = new Counting(new BufferedInputStream(conn.getInputStream(), 65536));
        InputStream stream = openDecompressor(counting, url);
        String host = new URL(url).getHost();
        BufferedInputStream bufferedInputStream = new BufferedInputStream(stream, 65536);
        Intrinsics.checkNotNull(host);
        untar(bufferedInputStream, file, id, cb, counting, total, host);
        stream.close();
        conn.disconnect();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void download$default(LinuxDistros linuxDistros, String str, File file, Function1 function1, int i, Object obj) throws IOException, ErrnoException {
        if ((i & 4) != 0) {
            function1 = new Function1() { // from class: com.openminis.app.mibot.sandbox.LinuxDistros$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return LinuxDistros.download$lambda$13(((Float) obj2).floatValue());
                }
            };
        }
        linuxDistros.download(str, file, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit download$lambda$13(float it) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit download$lambda$14(Function1 $progress, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        $progress.invoke(Float.valueOf(INSTANCE.messageToProgress(msg)));
        return Unit.INSTANCE;
    }

    public final void download(String url, File file, final Function1<? super Float, Unit> progress2) throws IOException, ErrnoException {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(progress2, "progress");
        download(url, file, "", new Function1() { // from class: com.openminis.app.mibot.sandbox.LinuxDistros$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LinuxDistros.download$lambda$14(progress2, (String) obj);
            }
        });
    }

    private final InputStream openDecompressor(InputStream raw, String url) throws IOException {
        if (!StringsKt.endsWith$default(url, ".xz", false, 2, (Object) null)) {
            return new GZIPInputStream(raw, 65536);
        }
        try {
            Object objNewInstance = Class.forName("org.tukaani.xz.XZInputStream").getConstructor(InputStream.class).newInstance(raw);
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type java.io.InputStream");
            return (InputStream) objNewInstance;
        } catch (Exception e) {
            throw new IOException("需要 XZ 解压库 org.tukaani.xz（Debian rootfs 为 .tar.xz）。请在 Omega build.gradle 添加 org.tukaani:xz 依赖。原因：" + e.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void untar(InputStream input, File dir, String id, Function1<? super String, Unit> cb, Counting counting, long total, String host) throws IOException, ErrnoException {
        Throwable th;
        Throwable th2;
        String longname;
        ArrayList links;
        String longlink;
        Ref.ObjectRef paxPath;
        Ref.ObjectRef paxLink;
        ArrayList dirs;
        ArrayList dirs2;
        StringBuilder sbAppend;
        String str;
        File parentFile;
        LinuxDistros linuxDistros = this;
        File file = dir;
        int mode = 512;
        byte[] header = new byte[512];
        ArrayList links2 = new ArrayList();
        ArrayList dirs3 = new ArrayList();
        int count = 0;
        long lastUpdate = 0;
        String linkname = "";
        String longname2 = "";
        String longlink2 = "";
        final Ref.ObjectRef paxPath2 = new Ref.ObjectRef();
        final Ref.ObjectRef paxLink2 = new Ref.ObjectRef();
        while (true) {
            linuxDistros.readFully(input, header, mode);
            if (header[0] != 0) {
                String hName = linuxDistros.str(header, 0, 100);
                long lastUpdate2 = lastUpdate;
                long lastUpdate3 = linuxDistros.octal(header, 100, 8);
                int mode2 = (int) lastUpdate3;
                ArrayList links3 = links2;
                ArrayList dirs4 = dirs3;
                long size = linuxDistros.octal(header, ConfigOffloadHandler.EXIT_TIMEOUT, 12);
                char typeflag = (char) header[156];
                String linkname2 = linuxDistros.str(header, 157, 100);
                linkname = linkname2;
                if (Intrinsics.areEqual(linuxDistros.str(header, 257, 5), "ustar")) {
                    String prefix = linuxDistros.str(header, TarConstants.XSTAR_PREFIX_OFFSET, TarConstants.PREFIXLEN);
                    if (prefix.length() > 0) {
                        hName = prefix + "/" + hName;
                    }
                }
                switch (typeflag) {
                    case 'K':
                        longlink2 = linuxDistros.str(linuxDistros.readData(input, size), 0, (int) size);
                        count = count;
                        lastUpdate = lastUpdate2;
                        links2 = links3;
                        dirs3 = dirs4;
                        header = header;
                        mode = 512;
                        continue;
                    case 'L':
                        longname2 = linuxDistros.str(linuxDistros.readData(input, size), 0, (int) size);
                        count = count;
                        lastUpdate = lastUpdate2;
                        links2 = links3;
                        dirs3 = dirs4;
                        header = header;
                        mode = 512;
                        continue;
                    case 'g':
                        linuxDistros.skip(input, linuxDistros.roundUp(size));
                        break;
                    case 'x':
                        linuxDistros.parsePax(linuxDistros.readData(input, size), new Function2() { // from class: com.openminis.app.mibot.sandbox.LinuxDistros$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return LinuxDistros.untar$lambda$15(paxPath2, paxLink2, (String) obj, (String) obj2);
                            }
                        });
                        break;
                    default:
                        byte[] header2 = header;
                        int count2 = count;
                        String entryName = (String) paxPath2.element;
                        if (entryName == null) {
                            entryName = longname2.length() > 0 ? longname2 : hName;
                        }
                        String entryLink = (String) paxLink2.element;
                        if (entryLink == null) {
                            entryLink = longlink2.length() > 0 ? longlink2 : linkname;
                        }
                        paxPath2.element = null;
                        paxLink2.element = null;
                        String safePath = linuxDistros.safe(entryName);
                        File f = safePath == null ? null : new File(file, safePath);
                        if (f != null && (parentFile = f.getParentFile()) != null) {
                            parentFile.mkdirs();
                        }
                        switch (typeflag) {
                            case 0:
                            case '0':
                            case '7':
                                longname = "";
                                links = links3;
                                ArrayList dirs5 = dirs4;
                                longlink = "";
                                if (f == null) {
                                    linuxDistros.skip(input, linuxDistros.roundUp(size));
                                    paxPath = paxPath2;
                                    paxLink = paxLink2;
                                    dirs = dirs5;
                                } else {
                                    linuxDistros.rm(f);
                                    FileOutputStream out = new FileOutputStream(f);
                                    byte[] buf = new byte[65536];
                                    long remaining = size;
                                    while (remaining > 0) {
                                        Ref.ObjectRef paxPath3 = paxPath2;
                                        Ref.ObjectRef paxLink3 = paxLink2;
                                        int n = input.read(buf, 0, (int) Math.min(65536L, remaining));
                                        if (n < 0) {
                                            throw new IOException("文件不完整");
                                        }
                                        out.write(buf, 0, n);
                                        remaining -= (long) n;
                                        dirs5 = dirs5;
                                        buf = buf;
                                        paxPath2 = paxPath3;
                                        paxLink2 = paxLink3;
                                    }
                                    paxPath = paxPath2;
                                    paxLink = paxLink2;
                                    dirs = dirs5;
                                    out.close();
                                    Os.chmod(f.getPath(), (mode2 & 511) | 384);
                                    linuxDistros.skip(input, linuxDistros.pad(size));
                                }
                                break;
                            case '1':
                                longlink = "";
                                String target = linuxDistros.safe(entryLink);
                                if (safePath == null || target == null) {
                                    links = links3;
                                } else {
                                    links = links3;
                                    links.add(new String[]{target, safePath});
                                }
                                longname = "";
                                linuxDistros.skip(input, linuxDistros.roundUp(size));
                                paxPath = paxPath2;
                                paxLink = paxLink2;
                                dirs = dirs4;
                                break;
                            case '2':
                                longlink = "";
                                if (f != null) {
                                    linuxDistros.rm(f);
                                    Os.symlink(entryLink, f.getPath());
                                }
                                linuxDistros.skip(input, linuxDistros.roundUp(size));
                                longname = "";
                                paxLink = paxLink2;
                                links = links3;
                                dirs = dirs4;
                                paxPath = paxPath2;
                                break;
                            case '5':
                                if (f != null) {
                                    f.mkdirs();
                                    dirs2 = dirs4;
                                    dirs2.add(new Object[]{f, Integer.valueOf(mode2)});
                                } else {
                                    dirs2 = dirs4;
                                }
                                longlink = "";
                                linuxDistros.skip(input, linuxDistros.roundUp(size));
                                longname = "";
                                paxLink = paxLink2;
                                links = links3;
                                dirs = dirs2;
                                paxPath = paxPath2;
                                break;
                            default:
                                longname = "";
                                paxLink = paxLink2;
                                links = links3;
                                dirs = dirs4;
                                longlink = "";
                                paxPath = paxPath2;
                                linuxDistros.skip(input, linuxDistros.roundUp(size));
                                break;
                        }
                        int count3 = count2 + 1;
                        long now = System.currentTimeMillis();
                        if (now - lastUpdate2 >= 400) {
                            if (total > 0) {
                                sbAppend = new StringBuilder().append((counting.getN() * ((long) 100)) / total);
                                str = "%";
                            } else {
                                sbAppend = new StringBuilder().append(counting.getN() >> 20);
                                str = " MB";
                            }
                            String prog = sbAppend.append(str).toString();
                            linuxDistros.set(id, "下载并解压中 " + prog + ScheduledTaskDetailModel.CARD_SEPARATOR + count3 + " 个文件 · " + host, cb);
                            dirs3 = dirs;
                            longname2 = longname;
                            paxPath2 = paxPath;
                            longlink2 = longlink;
                            paxLink2 = paxLink;
                            mode = 512;
                            links2 = links;
                            count = count3;
                            header = header2;
                            lastUpdate = now;
                        } else {
                            links2 = links;
                            count = count3;
                            dirs3 = dirs;
                            longname2 = longname;
                            lastUpdate = lastUpdate2;
                            paxPath2 = paxPath;
                            longlink2 = longlink;
                            header = header2;
                            paxLink2 = paxLink;
                            mode = 512;
                            continue;
                        }
                        break;
                }
                count = count;
                lastUpdate = lastUpdate2;
                links2 = links3;
                dirs3 = dirs4;
                mode = 512;
            } else {
                int count4 = count;
                ArrayList dirs6 = dirs3;
                Iterator it = links2.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    Object next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    String[] link = (String[]) next;
                    File src = new File(file, link[0]);
                    File dst = new File(file, link[1]);
                    try {
                        linuxDistros.rm(dst);
                        Os.link(src.getPath(), dst.getPath());
                    } catch (Exception e) {
                        linuxDistros.rm(dst);
                        FileInputStream fileInputStream = new FileInputStream(src);
                        try {
                            FileInputStream ins = fileInputStream;
                            FileOutputStream fileOutputStream = new FileOutputStream(dst);
                            try {
                                FileOutputStream outs = fileOutputStream;
                                Iterator it2 = it;
                                byte[] buf2 = new byte[65536];
                                while (true) {
                                    FileInputStream ins2 = ins;
                                    try {
                                        int n2 = ins2.read(buf2);
                                        ins = ins2;
                                        if (n2 <= 0) {
                                            Unit unit = Unit.INSTANCE;
                                            try {
                                                CloseableKt.closeFinally(fileOutputStream, null);
                                                Unit unit2 = Unit.INSTANCE;
                                                CloseableKt.closeFinally(fileInputStream, null);
                                                Os.chmod(dst.getPath(), Os.stat(src.getPath()).st_mode & 511);
                                                linuxDistros = this;
                                                file = dir;
                                                it = it2;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                try {
                                                    throw th;
                                                } catch (Throwable th4) {
                                                    CloseableKt.closeFinally(fileInputStream, th);
                                                    throw th4;
                                                }
                                            }
                                        } else {
                                            String[] link2 = link;
                                            try {
                                                outs.write(buf2, 0, n2);
                                                link = link2;
                                            } catch (Throwable th5) {
                                                th2 = th5;
                                                try {
                                                    throw th2;
                                                } catch (Throwable th6) {
                                                    CloseableKt.closeFinally(fileOutputStream, th2);
                                                    throw th6;
                                                }
                                            }
                                        }
                                    } catch (Throwable th7) {
                                        th2 = th7;
                                    }
                                }
                            } catch (Throwable th8) {
                                th2 = th8;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                        }
                    }
                }
                Iterator it3 = dirs6.iterator();
                Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                while (it3.hasNext()) {
                    Object next2 = it3.next();
                    Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                    Object[] d = (Object[]) next2;
                    Object obj = d[0];
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.io.File");
                    Object obj2 = d[1];
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                    int m = ((Integer) obj2).intValue();
                    Os.chmod(((File) obj).getPath(), (m & 511) | 448);
                }
                if (count4 < 50) {
                    throw new IOException("下载的文件不对（只有 " + count4 + " 个）");
                }
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit untar$lambda$15(Ref.ObjectRef $paxPath, Ref.ObjectRef $paxLink, String k, String v) {
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        if (Intrinsics.areEqual(k, "path")) {
            $paxPath.element = v;
        }
        if (Intrinsics.areEqual(k, "linkpath")) {
            $paxLink.element = v;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit untar$lambda$18(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final void untar(InputStream input, File dir) throws IOException, ErrnoException {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(dir, "dir");
        untar(input, dir, "", new Function1() { // from class: com.openminis.app.mibot.sandbox.LinuxDistros$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LinuxDistros.untar$lambda$18((String) obj);
            }
        }, new Counting(input), -1L, "");
    }

    private final void parsePax(byte[] data, Function2<? super String, ? super String, Unit> on) {
        String s = new String(data, Charsets.UTF_8);
        int i = 0;
        while (i < s.length()) {
            int j = i;
            while (j < s.length() && s.charAt(j) != ' ') {
                j++;
            }
            if (j < s.length()) {
                String strSubstring = s.substring(i, j);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                Integer intOrNull = StringsKt.toIntOrNull(strSubstring);
                if (intOrNull != null) {
                    int len = intOrNull.intValue();
                    int end = Math.min(i + len, s.length());
                    String strSubstring2 = s.substring(j + 1, end);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    String record = StringsKt.trimEnd(strSubstring2, '\n', CharUtils.CR);
                    int eq = StringsKt.indexOf$default((CharSequence) record, '=', 0, false, 6, (Object) null);
                    if (eq > 0) {
                        String strSubstring3 = record.substring(0, eq);
                        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                        String strSubstring4 = record.substring(eq + 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                        on.invoke(strSubstring3, strSubstring4);
                    }
                    if (end > i) {
                        i = end;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    private final long roundUp(long size) {
        long j = 512;
        return ((((long) 511) + size) / j) * j;
    }

    private final long pad(long size) {
        long j = 512;
        return (j - (size % j)) % j;
    }

    private final String safe(String name) {
        boolean z;
        String s = name;
        if (StringsKt.startsWith$default(s, "./", false, 2, (Object) null)) {
            String strSubstring = s.substring(2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            s = strSubstring;
        }
        if (StringsKt.startsWith$default(s, "/", false, 2, (Object) null)) {
            String strSubstring2 = s.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            s = strSubstring2;
        }
        if (Intrinsics.areEqual(s, ".")) {
            return null;
        }
        if (s.length() == 0) {
            return null;
        }
        Iterable $this$any$iv = StringsKt.split$default((CharSequence) s, new String[]{"/"}, false, 0, 6, (Object) null);
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    String it2 = (String) element$iv;
                    if (Intrinsics.areEqual(it2, "..")) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        if (!StringsKt.endsWith$default(s, "/", false, 2, (Object) null)) {
            return s;
        }
        String s2 = s.substring(0, s.length() - 1);
        Intrinsics.checkNotNullExpressionValue(s2, "substring(...)");
        return s2;
    }

    private final void setup(Context ctx, String id, File dir) throws ErrnoException {
        String distroName;
        write(new File(dir, "etc/resolv.conf"), "nameserver 223.5.5.5\nnameserver 8.8.8.8\n");
        write(new File(dir, "etc/hosts"), "127.0.0.1 localhost\n::1 localhost ip6-localhost\n");
        File tmp = new File(dir, "tmp");
        tmp.mkdirs();
        Os.chmod(tmp.getPath(), 511);
        new File(dir, "root").mkdirs();
        String status = read(new File("/proc/self/status"));
        File groupFile = new File(dir, "etc/group");
        String group = read(groupFile);
        boolean z = false;
        if (status != null && group != null) {
            Matcher m = Pattern.compile("Groups:\\s*([0-9 ]*)").matcher(status);
            if (m.find()) {
                StringBuilder sb = new StringBuilder();
                String strGroup = m.group(1);
                Intrinsics.checkNotNullExpressionValue(strGroup, "group(...)");
                for (String gid : new Regex("\\s+").split(StringsKt.trim((CharSequence) strGroup).toString(), 0)) {
                    if (gid.length() == 0 ? true : z) {
                        z = false;
                    } else {
                        File tmp2 = tmp;
                        if (StringsKt.contains$default((CharSequence) group, (CharSequence) (":" + gid + ":"), false, 2, (Object) null)) {
                            tmp = tmp2;
                            z = false;
                        } else {
                            sb.append("aid_").append(gid).append(":x:").append(gid).append(":root\n");
                            tmp = tmp2;
                            z = false;
                        }
                    }
                }
                String uid = String.valueOf(Process.myUid());
                if (!StringsKt.contains$default((CharSequence) group, (CharSequence) (":" + uid + ":"), false, 2, (Object) null)) {
                    sb.append("aid_app:x:").append(uid).append(":root\n");
                }
                if (sb.length() > 0) {
                    String sep = StringUtils.LF;
                    if (StringsKt.endsWith$default(group, StringUtils.LF, false, 2, (Object) null)) {
                        sep = "";
                    }
                    write(groupFile, group + sep + ((Object) sb));
                }
            }
        }
        if (Intrinsics.areEqual(id, "alpine")) {
            replaceIn(new File(dir, "etc/apk/repositories"), "dl-cdn.alpinelinux.org", "mirrors.aliyun.com");
        } else {
            write(new File(dir, "etc/apt/apt.conf.d/01-proot"), "APT::Sandbox::User \"root\";\n");
            String[] strArr = {"etc/apt/sources.list.d/debian.sources", "etc/apt/sources.list.d/ubuntu.sources", "etc/apt/sources.list"};
            for (int i = 0; i < 3; i++) {
                String f = strArr[i];
                File file = new File(dir, f);
                replaceIn(file, "deb.debian.org", "mirrors.aliyun.com");
                replaceIn(file, "security.debian.org", "mirrors.aliyun.com");
                replaceIn(file, "ports.ubuntu.com", "mirrors.aliyun.com");
            }
        }
        Distro distroFind = find(id);
        if (distroFind == null || (distroName = distroFind.getName()) == null) {
            distroName = id;
        }
        StringBuilder $this$setup_u24lambda_u2420 = new StringBuilder();
        $this$setup_u24lambda_u2420.append("export TERM=dumb\n");
        $this$setup_u24lambda_u2420.append("export LANG=C.UTF-8\n");
        $this$setup_u24lambda_u2420.append("export PS1='\\u@").append(id).append(":\\w\\$ '\n");
        $this$setup_u24lambda_u2420.append("[ -f /root/.hark_welcome ] || { echo '欢迎！这是装在 HarkMulti 里的 ");
        $this$setup_u24lambda_u2420.append(distroName).append("（PRoot）。'; echo '手机存储在 /sdcard。退出输入 exit。'; touch /root/.hark_welcome; }\n");
        String hark = $this$setup_u24lambda_u2420.toString();
        write(new File(dir, "etc/profile.d/hark.sh"), hark);
    }

    public final ProcessBuilder builder(Context ctx, String id, int rows, int cols, String cmd) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(id, "id");
        Distro distro = find(id);
        if (distro == null) {
            throw new IllegalArgumentException("未知发行版：" + id);
        }
        String nativeLibDir = ctx.getApplicationInfo().nativeLibraryDir;
        File tmp = new File(base(ctx), "tmp");
        tmp.mkdirs();
        File root = rootfs(ctx, id);
        ArrayList cmdList = new ArrayList();
        if (cmd == null) {
            cmdList.add(nativeLibDir + "/libpty.so");
            cmdList.add(String.valueOf(rows));
            cmdList.add(String.valueOf(cols));
            cmdList.add(nativeLibDir + "/libproot.so");
        }
        cmdList.add("--kill-on-exit");
        cmdList.add("--link2symlink");
        cmdList.add("-0");
        cmdList.add("-r");
        cmdList.add(root.getPath());
        cmdList.add("-b");
        cmdList.add("/dev");
        cmdList.add("-b");
        cmdList.add("/proc");
        cmdList.add("-b");
        cmdList.add("/sys");
        cmdList.add("-b");
        cmdList.add("/dev/urandom:/dev/random");
        cmdList.add("-b");
        cmdList.add("/proc/self/fd:/dev/fd");
        cmdList.add("-b");
        cmdList.add(tmp.getPath() + ":/dev/shm");
        if (new File("/storage/emulated/0").exists()) {
            cmdList.add("-b");
            cmdList.add("/storage/emulated/0:/sdcard");
        }
        cmdList.add("-w");
        cmdList.add("/root");
        cmdList.add("/usr/bin/env");
        cmdList.add("-i");
        cmdList.add("HOME=/root");
        cmdList.add("USER=root");
        cmdList.add("TERM=dumb");
        cmdList.add("LANG=C.UTF-8");
        cmdList.add("TMPDIR=/tmp");
        cmdList.add("PATH=/usr/local/sbin:/usr/local/bin:/usr/sbin:/usr/bin:/sbin:/bin");
        if (cmd == null) {
            cmdList.add(distro.getShell());
            cmdList.add("-l");
        } else {
            cmdList.add("/bin/sh");
            cmdList.add("-lc");
            cmdList.add(cmd);
        }
        ProcessBuilder pb = new ProcessBuilder(cmdList);
        pb.redirectErrorStream(true);
        Map<String, String> mapEnvironment = pb.environment();
        Intrinsics.checkNotNull(mapEnvironment);
        mapEnvironment.put("PROOT_LOADER", nativeLibDir + "/libproot-loader.so");
        mapEnvironment.put("PROOT_LOADER_32", nativeLibDir + "/libproot-loader32.so");
        mapEnvironment.put("PROOT_TMP_DIR", tmp.getPath());
        mapEnvironment.put("LD_LIBRARY_PATH", nativeLibDir);
        pb.directory(dir(ctx, id));
        return pb;
    }

    public final Process start(Context ctx, String id, int rows, int cols) throws IOException {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(id, "id");
        Process processStart = builder(ctx, id, rows, cols, null).start();
        Intrinsics.checkNotNullExpressionValue(processStart, "start(...)");
        return processStart;
    }

    private final long octal(byte[] b, int off, int len) {
        if (off < 0 || off >= b.length || len <= 0) {
            return 0L;
        }
        if ((b[off] & 128) != 0) {
            long r = 0;
            for (int i = 1; i < len && off + i < b.length; i++) {
                r = (r << 8) | (((long) b[off + i]) & 255);
            }
            return r;
        }
        int i2 = off + len;
        int end = Math.min(i2, b.length);
        int i3 = off;
        while (i3 < end && ((b[i3] & 255) == 32 || (b[i3] & 255) == 0)) {
            i3++;
        }
        long r2 = 0;
        while (i3 < end) {
            int c = b[i3] & 255;
            if (c < 48 || c > 55) {
                break;
            }
            r2 = (((long) 8) * r2) + ((long) (c - 48));
            i3++;
        }
        return r2;
    }

    private final String str(byte[] b, int off, int len) {
        if (off < 0 || off >= b.length) {
            return "";
        }
        int end = Math.min(off + len, b.length);
        int i = off;
        while (i < end && b[i] != 0) {
            i++;
        }
        return new String(b, off, i - off, Charsets.UTF_8);
    }

    private final void readFully(InputStream input, byte[] b, int len) throws IOException {
        int off = 0;
        while (off < len) {
            int r = input.read(b, off, len - off);
            if (r < 0) {
                throw new IOException("文件不完整");
            }
            off += r;
        }
    }

    private final void skip(InputStream input, long n) throws IOException {
        long left = n;
        byte[] buf = new byte[8192];
        while (left > 0) {
            int r = input.read(buf, 0, (int) Math.min(8192L, left));
            if (r < 0) {
                throw new IOException("文件不完整");
            }
            left -= (long) r;
        }
    }

    private final byte[] readData(InputStream input, long size) throws IOException {
        byte[] b = new byte[(int) size];
        readFully(input, b, b.length);
        skip(input, pad(size));
        return b;
    }

    /* JADX INFO: compiled from: LinuxDistro.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000b\u001a\u00020\fH\u0016J \u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fH\u0016R\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/mibot/sandbox/LinuxDistros$Counting;", "Ljava/io/FilterInputStream;", "input", "Ljava/io/InputStream;", "<init>", "(Ljava/io/InputStream;)V", "value", "", "n", "getN", "()J", "read", "", "b", "", "off", "len", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Counting extends FilterInputStream {
        private long n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Counting(InputStream input) {
            super(input);
            Intrinsics.checkNotNullParameter(input, "input");
        }

        public final long getN() {
            return this.n;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            int r = super.read();
            if (r > 0) {
                this.n++;
            }
            return r;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] b, int off, int len) throws IOException {
            Intrinsics.checkNotNullParameter(b, "b");
            int r = super.read(b, off, len);
            if (r > 0) {
                this.n += (long) r;
            }
            return r;
        }
    }

    private final void rm(File file) {
        try {
            StructStat st = Os.lstat(file.getPath());
            if (OsConstants.S_ISDIR(st.st_mode)) {
                deleteTree(file);
            } else {
                Os.remove(file.getPath());
            }
        } catch (Exception e) {
            file.delete();
        }
    }

    private final void deleteTree(File file) {
        try {
            StructStat st = Os.lstat(file.getPath());
            if (OsConstants.S_ISDIR(st.st_mode)) {
                Os.chmod(file.getPath(), 448);
                String[] list = file.list();
                if (list != null) {
                    for (String str : list) {
                        INSTANCE.deleteTree(new File(file, str));
                    }
                }
                Os.remove(file.getPath());
                return;
            }
            file.delete();
        } catch (Exception e) {
            file.delete();
        }
    }

    private final void write(File file, String text) {
        rm(file);
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            FileOutputStream it = fileOutputStream;
            byte[] bytes = text.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            it.write(bytes);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(fileOutputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileOutputStream, th);
                throw th2;
            }
        }
    }

    private final String read(File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                FileInputStream ins = fileInputStream;
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                byte[] buf = new byte[8192];
                while (true) {
                    int r = ins.read(buf);
                    if (r > 0) {
                        baos.write(buf, 0, r);
                    } else {
                        String string = baos.toString(ACRAConstants.UTF8);
                        CloseableKt.closeFinally(fileInputStream, null);
                        return string;
                    }
                    return null;
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileInputStream, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            return null;
        }
    }

    private final void replaceIn(File file, String from, String to) {
        String s = read(file);
        if (s != null && StringsKt.contains$default((CharSequence) s, (CharSequence) from, false, 2, (Object) null)) {
            write(file, StringsKt.replace$default(s, from, to, false, 4, (Object) null));
        }
    }
}
