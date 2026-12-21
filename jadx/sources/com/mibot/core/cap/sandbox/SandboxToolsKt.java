package com.mibot.core.cap.sandbox;

import coil.util.Utils;
import com.mibot.core.observation.ObservationKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;
import org.apache.commons.compress.compressors.CompressorStreamFactory;

/* JADX INFO: compiled from: SandboxTools.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\n\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0015\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0016\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0017\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0018\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0019\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001a\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001b\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001c\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"MB", "", "GB", "DEFAULT_TIMEOUT_SEC", "", "MAX_READ_BYTES", "PREPARE_WAIT_MS", "MIN_FREE", "WORKSPACE_WARN", "WORKSPACE_MAX", "DEFAULT_READ", "MAX_WRITE", "MAX_IMAGE", "MAX_SCRIPT_ARGS", "MAX_MATCHES", "MATCH_TEXT", "SEARCH_FILE_MAX", "IMAGE_TYPES", "", "", "KNOWN_TYPES", "NOTE_NETWORK_ON", "NOTE_NETWORK_OFF", "OUTSIDE", "HINT_TRUNCATED", "HINT_DROPPED", "HINT_TIMED_OUT", "HINT_KILLED", "HINT_WORKSPACE_BIG", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SandboxToolsKt {
    private static final int DEFAULT_READ = 65536;
    public static final int DEFAULT_TIMEOUT_SEC = 60;
    private static final long GB = 1073741824;
    private static final String HINT_DROPPED = "Only the first 1 MB of output was kept. Write large output to a file instead of printing it.";
    private static final String HINT_KILLED = "Killed by the system (out of memory): the system killed the command, most likely for lack of memory. Use a lighter approach (smaller inputs, process in parts).";
    private static final String HINT_TIMED_OUT = "The command hit its time limit and was stopped. Use a larger timeoutSec (up to 600) or do less per command.";
    private static final String HINT_TRUNCATED = "The output was clipped to its head and tail. The full output is in fullOutputPath; read it with read_file (offset/limit).";
    private static final String HINT_WORKSPACE_BIG = "The workspace uses more than 2 GB; delete files you no longer need (over 4 GB, writing is refused).";
    private static final Map<String, String> IMAGE_TYPES = MapsKt.mapOf(TuplesKt.to("png", "image/png"), TuplesKt.to("jpg", Utils.MIME_TYPE_JPEG), TuplesKt.to("jpeg", Utils.MIME_TYPE_JPEG), TuplesKt.to("webp", Utils.MIME_TYPE_WEBP));
    private static final Map<String, String> KNOWN_TYPES = MapsKt.plus(IMAGE_TYPES, MapsKt.mapOf(TuplesKt.to("gif", "image/gif"), TuplesKt.to("pdf", "application/pdf"), TuplesKt.to(ArchiveStreamFactory.ZIP, "application/zip"), TuplesKt.to(CompressorStreamFactory.GZIP, "application/gzip"), TuplesKt.to("mp3", "audio/mpeg"), TuplesKt.to("mp4", "video/mp4"), TuplesKt.to("xlsx", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"), TuplesKt.to("docx", "application/vnd.openxmlformats-officedocument.wordprocessingml.document")));
    private static final int MATCH_TEXT = 300;
    private static final long MAX_IMAGE = 5242880;
    private static final int MAX_MATCHES = 100;
    public static final int MAX_READ_BYTES = 262144;
    private static final int MAX_SCRIPT_ARGS = 50;
    private static final long MAX_WRITE = 1048576;
    private static final long MB = 1048576;
    private static final long MIN_FREE = 524288000;
    private static final String NOTE_NETWORK_OFF = "Network access for the sandbox was turned off since your last sandbox call; commands can no longer reach the internet.";
    private static final String NOTE_NETWORK_ON = "Network access for the sandbox was turned on since your last sandbox call.";
    private static final String OUTSIDE = "Paths must stay inside /workspace (or /opt/mika/skills for reading); links that lead outside are refused.";
    public static final long PREPARE_WAIT_MS = 120000;
    private static final long SEARCH_FILE_MAX = 8388608;
    private static final long WORKSPACE_MAX = 4294967296L;
    private static final long WORKSPACE_WARN = 2147483648L;
}
