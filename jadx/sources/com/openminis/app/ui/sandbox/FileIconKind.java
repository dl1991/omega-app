package com.openminis.app.ui.sandbox;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.location.LocationRequestCompat;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FileBrowserScreen.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0080\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/ui/sandbox/FileIconKind;", "", "<init>", "(Ljava/lang/String;I)V", "FOLDER", "CODE", "SHELL", "IMAGE", "AUDIO", "VIDEO", "TEXT", "PDF", "ARCHIVE", "OTHER", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum FileIconKind {
    FOLDER,
    CODE,
    SHELL,
    IMAGE,
    AUDIO,
    VIDEO,
    TEXT,
    PDF,
    ARCHIVE,
    OTHER;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: FileBrowserScreen.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/ui/sandbox/FileIconKind$Companion;", "", "<init>", "()V", "of", "Lcom/openminis/app/ui/sandbox/FileIconKind;", "extension", "", "isDirectory", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:100:0x0142, code lost:
        
            if (r0.equals("png") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:103:0x014c, code lost:
        
            if (r0.equals("php") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:10:0x0024, code lost:
        
            if (r0.equals("markdown") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:110:0x0164, code lost:
        
            if (r0.equals("ogg") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:113:0x016e, code lost:
        
            if (r0.equals("mov") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:116:0x0178, code lost:
        
            if (r0.equals("mp4") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:119:0x0182, code lost:
        
            if (r0.equals("mp3") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:122:0x018c, code lost:
        
            if (r0.equals("mkv") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:125:0x0196, code lost:
        
            if (r0.equals("mjs") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:128:0x01a0, code lost:
        
            if (r0.equals("lua") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:131:0x01aa, code lost:
        
            if (r0.equals("log") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:134:0x01b4, code lost:
        
            if (r0.equals("m4v") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:137:0x01be, code lost:
        
            if (r0.equals("m4a") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
        
            if (r0.equals("swift") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:140:0x01c8, code lost:
        
            if (r0.equals("jsx") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:143:0x01d2, code lost:
        
            if (r0.equals("jpg") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:146:0x01dc, code lost:
        
            if (r0.equals("ico") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:149:0x01e6, code lost:
        
            if (r0.equals("htm") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:152:0x01f0, code lost:
        
            if (r0.equals("hpp") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:155:0x01fa, code lost:
        
            if (r0.equals("gif") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:158:0x0204, code lost:
        
            if (r0.equals("doc") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:161:0x020e, code lost:
        
            if (r0.equals("csv") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:164:0x0218, code lost:
        
            if (r0.equals("css") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:167:0x0222, code lost:
        
            if (r0.equals("cpp") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
        
            if (r0.equals("yaml") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:170:0x022c, code lost:
        
            if (r0.equals("bz2") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:173:0x0236, code lost:
        
            if (r0.equals("bmp") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:177:0x0244, code lost:
        
            if (r0.equals("avi") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:181:0x0252, code lost:
        
            if (r0.equals("aac") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:185:0x0260, code lost:
        
            if (r0.equals(org.apache.commons.compress.compressors.CompressorStreamFactory.XZ) == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:188:0x026a, code lost:
        
            if (r0.equals("ts") != false) goto L238;
         */
        /* JADX WARN: Code restructure failed: missing block: B:191:0x0274, code lost:
        
            if (r0.equals("sh") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:195:0x0282, code lost:
        
            if (r0.equals("rs") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:198:0x028c, code lost:
        
            if (r0.equals("rb") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
        
            if (r0.equals("webp") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:201:0x0296, code lost:
        
            if (r0.equals("py") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:204:0x02a0, code lost:
        
            if (r0.equals("mm") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:207:0x02aa, code lost:
        
            if (r0.equals("md") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:211:0x02b7, code lost:
        
            if (r0.equals("kt") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:214:0x02c1, code lost:
        
            if (r0.equals("js") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:217:0x02cb, code lost:
        
            if (r0.equals(org.apache.commons.compress.compressors.CompressorStreamFactory.GZIP) == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:220:0x02d5, code lost:
        
            if (r0.equals("go") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:223:0x02df, code lost:
        
            if (r0.equals("cc") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:226:0x02e9, code lost:
        
            if (r0.equals(org.apache.commons.compress.archivers.ArchiveStreamFactory.SEVEN_Z) == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
        
            if (r0.equals("webm") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:230:0x02f6, code lost:
        
            if (r0.equals("m") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:233:0x0300, code lost:
        
            if (r0.equals("h") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:236:0x030a, code lost:
        
            if (r0.equals("c") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:242:?, code lost:
        
            return com.openminis.app.ui.sandbox.FileIconKind.IMAGE;
         */
        /* JADX WARN: Code restructure failed: missing block: B:243:?, code lost:
        
            return com.openminis.app.ui.sandbox.FileIconKind.VIDEO;
         */
        /* JADX WARN: Code restructure failed: missing block: B:244:?, code lost:
        
            return com.openminis.app.ui.sandbox.FileIconKind.AUDIO;
         */
        /* JADX WARN: Code restructure failed: missing block: B:245:?, code lost:
        
            return com.openminis.app.ui.sandbox.FileIconKind.SHELL;
         */
        /* JADX WARN: Code restructure failed: missing block: B:246:?, code lost:
        
            return com.openminis.app.ui.sandbox.FileIconKind.TEXT;
         */
        /* JADX WARN: Code restructure failed: missing block: B:247:?, code lost:
        
            return com.openminis.app.ui.sandbox.FileIconKind.ARCHIVE;
         */
        /* JADX WARN: Code restructure failed: missing block: B:248:?, code lost:
        
            return com.openminis.app.ui.sandbox.FileIconKind.CODE;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0051, code lost:
        
            if (r0.equals("toml") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x005a, code lost:
        
            if (r0.equals("tiff") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0063, code lost:
        
            if (r0.equals("opus") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x006c, code lost:
        
            if (r0.equals("json") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0075, code lost:
        
            if (r0.equals("jpeg") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x007e, code lost:
        
            if (r0.equals("java") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x0087, code lost:
        
            if (r0.equals("html") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x0090, code lost:
        
            if (r0.equals("heic") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x0099, code lost:
        
            if (r0.equals("flac") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x00a2, code lost:
        
            if (r0.equals("fish") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x00ac, code lost:
        
            if (r0.equals("docx") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x00b6, code lost:
        
            if (r0.equals("bash") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x00c0, code lost:
        
            if (r0.equals("zst") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x00ca, code lost:
        
            if (r0.equals("zsh") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:67:0x00d4, code lost:
        
            if (r0.equals(org.apache.commons.compress.archivers.ArchiveStreamFactory.ZIP) == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:70:0x00de, code lost:
        
            if (r0.equals("yml") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:73:0x00e8, code lost:
        
            if (r0.equals("xml") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:76:0x00f2, code lost:
        
            if (r0.equals("wav") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:79:0x00fc, code lost:
        
            if (r0.equals("txt") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:82:0x0106, code lost:
        
            if (r0.equals("tsx") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:85:0x0110, code lost:
        
            if (r0.equals("tgz") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:88:0x011a, code lost:
        
            if (r0.equals(org.apache.commons.compress.archivers.ArchiveStreamFactory.TAR) == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:91:0x0124, code lost:
        
            if (r0.equals("svg") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:94:0x012e, code lost:
        
            if (r0.equals("rtf") == false) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:97:0x0138, code lost:
        
            if (r0.equals("rar") == false) goto L239;
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final FileIconKind of(String extension, boolean isDirectory) {
            Intrinsics.checkNotNullParameter(extension, "extension");
            if (isDirectory) {
                return FileIconKind.FOLDER;
            }
            String lowerCase = extension.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            switch (lowerCase.hashCode()) {
                case 99:
                    break;
                case LocationRequestCompat.QUALITY_LOW_POWER /* 104 */:
                    break;
                case AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY /* 109 */:
                    break;
                case 1827:
                    break;
                case 3168:
                    break;
                case 3304:
                    break;
                case 3315:
                    break;
                case 3401:
                    break;
                case 3433:
                    break;
                case 3479:
                    break;
                case 3488:
                    break;
                case 3593:
                    break;
                case 3632:
                    break;
                case 3649:
                    break;
                case 3669:
                    break;
                case 3711:
                    break;
                case 3842:
                    break;
                case 96323:
                    break;
                case 96980:
                    break;
                case 97669:
                    break;
                case 98010:
                    break;
                case 98723:
                    break;
                case 98819:
                    break;
                case 98822:
                    break;
                case 99640:
                    break;
                case 102340:
                    break;
                case 103528:
                    break;
                case 103649:
                    break;
                case 104085:
                    break;
                case 105441:
                    break;
                case 105551:
                    break;
                case 106458:
                    break;
                case 106479:
                    break;
                case 107332:
                    break;
                case 107512:
                    break;
                case 108150:
                    break;
                case 108184:
                    break;
                case 108272:
                    break;
                case 108273:
                    break;
                case 108308:
                    break;
                case 109967:
                    break;
                case 110834:
                    if (lowerCase.equals("pdf")) {
                        return FileIconKind.PDF;
                    }
                    return FileIconKind.OTHER;
                case 110968:
                    break;
                case 111145:
                    break;
                case 112675:
                    break;
                case 113252:
                    break;
                case 114276:
                    break;
                case 114597:
                    break;
                case 114791:
                    break;
                case 115161:
                    break;
                case 115312:
                    break;
                case 117484:
                    break;
                case 118807:
                    break;
                case 119768:
                    break;
                case 120609:
                    break;
                case 120911:
                    break;
                case 120923:
                    break;
                case 3016404:
                    break;
                case 3088960:
                    break;
                case 3143256:
                    break;
                case 3145576:
                    break;
                case 3198679:
                    break;
                case 3213227:
                    break;
                case 3254818:
                    break;
                case 3268712:
                    break;
                case 3271912:
                    break;
                case 3418175:
                    break;
                case 3559925:
                    break;
                case 3565914:
                    break;
                case 3645337:
                    break;
                case 3645340:
                    break;
                case 3701415:
                    break;
                case 109854227:
                    break;
                case 246938863:
                    break;
                default:
                    return FileIconKind.OTHER;
            }
        }
    }

    public static EnumEntries<FileIconKind> getEntries() {
        return $ENTRIES;
    }
}
