package com.openminis.app.sandbox.offload;

import androidx.core.app.NotificationCompat;
import com.openminis.app.offload.MediaPlayerManager;
import com.openminis.app.sandbox.NativeOffloadHandler;
import com.openminis.app.sandbox.NativeOffloadRequest;
import com.openminis.app.sandbox.NativeOffloadResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PlayerOffloadHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\t"}, d2 = {"Lcom/openminis/app/sandbox/offload/PlayerOffloadHandler;", "Lcom/openminis/app/sandbox/NativeOffloadHandler;", "<init>", "()V", "handle", "Lcom/openminis/app/sandbox/NativeOffloadResult;", "request", "Lcom/openminis/app/sandbox/NativeOffloadRequest;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlayerOffloadHandler implements NativeOffloadHandler {
    public static final int $stable = 0;
    private static final String HELP = "android-player — control audio playback sessions\n\nUsage:\n  android-player                    Same as `list` (default subcommand)\n  android-player play <session> <path>\n  android-player pause <session>\n  android-player resume <session>\n  android-player seek <session> <position_ms>\n  android-player stop <session>\n  android-player status <session>\n  android-player list\n";

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.openminis.app.sandbox.NativeOffloadHandler
    public NativeOffloadResult handle(NativeOffloadRequest request) throws JSONException {
        String strResume;
        Intrinsics.checkNotNullParameter(request, "request");
        OffloadArgs offloadArgs = new OffloadArgs(CollectionsKt.drop(request.getArgv(), 1), null, 2, null);
        if (offloadArgs.hasFlag("h", "help")) {
            return new NativeOffloadResult(0, HELP);
        }
        String str = (String) CollectionsKt.firstOrNull((List) offloadArgs.getPositional());
        if (str == null) {
            str = "list";
        }
        String str2 = (String) CollectionsKt.getOrNull(offloadArgs.getPositional(), 1);
        try {
            switch (str.hashCode()) {
                case -934426579:
                    if (!str.equals("resume")) {
                        return new NativeOffloadResult(2, "android-player: unknown subcommand '" + str + "'\nandroid-player — control audio playback sessions\n\nUsage:\n  android-player                    Same as `list` (default subcommand)\n  android-player play <session> <path>\n  android-player pause <session>\n  android-player resume <session>\n  android-player seek <session> <position_ms>\n  android-player stop <session>\n  android-player status <session>\n  android-player list\n");
                    }
                    if (str2 == null) {
                        return new NativeOffloadResult(2, "android-player resume: need <session>\n");
                    }
                    strResume = MediaPlayerManager.INSTANCE.resume(str2);
                    return new NativeOffloadResult(StringsKt.startsWith$default(strResume, "Error", false, 2, (Object) null) ? 1 : 0, OffloadOutput.INSTANCE.formatBody(StringsKt.trimEnd(strResume, '\n'), offloadArgs) + StringUtils.LF);
                case -892481550:
                    if (!str.equals(NotificationCompat.CATEGORY_STATUS)) {
                        return new NativeOffloadResult(2, "android-player: unknown subcommand '" + str + "'\nandroid-player — control audio playback sessions\n\nUsage:\n  android-player                    Same as `list` (default subcommand)\n  android-player play <session> <path>\n  android-player pause <session>\n  android-player resume <session>\n  android-player seek <session> <position_ms>\n  android-player stop <session>\n  android-player status <session>\n  android-player list\n");
                    }
                    if (str2 == null) {
                        return new NativeOffloadResult(2, "android-player status: need <session>\n");
                    }
                    strResume = MediaPlayerManager.INSTANCE.status(str2);
                    return new NativeOffloadResult(StringsKt.startsWith$default(strResume, "Error", false, 2, (Object) null) ? 1 : 0, OffloadOutput.INSTANCE.formatBody(StringsKt.trimEnd(strResume, '\n'), offloadArgs) + StringUtils.LF);
                case 3322014:
                    if (!str.equals("list")) {
                        return new NativeOffloadResult(2, "android-player: unknown subcommand '" + str + "'\nandroid-player — control audio playback sessions\n\nUsage:\n  android-player                    Same as `list` (default subcommand)\n  android-player play <session> <path>\n  android-player pause <session>\n  android-player resume <session>\n  android-player seek <session> <position_ms>\n  android-player stop <session>\n  android-player status <session>\n  android-player list\n");
                    }
                    strResume = MediaPlayerManager.INSTANCE.listSessions();
                    return new NativeOffloadResult(StringsKt.startsWith$default(strResume, "Error", false, 2, (Object) null) ? 1 : 0, OffloadOutput.INSTANCE.formatBody(StringsKt.trimEnd(strResume, '\n'), offloadArgs) + StringUtils.LF);
                case 3443508:
                    if (!str.equals("play")) {
                        return new NativeOffloadResult(2, "android-player: unknown subcommand '" + str + "'\nandroid-player — control audio playback sessions\n\nUsage:\n  android-player                    Same as `list` (default subcommand)\n  android-player play <session> <path>\n  android-player pause <session>\n  android-player resume <session>\n  android-player seek <session> <position_ms>\n  android-player stop <session>\n  android-player status <session>\n  android-player list\n");
                    }
                    String str3 = (String) CollectionsKt.getOrNull(offloadArgs.getPositional(), 2);
                    if (str2 != null && str3 != null) {
                        strResume = MediaPlayerManager.INSTANCE.play(str2, str3);
                        return new NativeOffloadResult(StringsKt.startsWith$default(strResume, "Error", false, 2, (Object) null) ? 1 : 0, OffloadOutput.INSTANCE.formatBody(StringsKt.trimEnd(strResume, '\n'), offloadArgs) + StringUtils.LF);
                    }
                    return new NativeOffloadResult(2, "android-player play: need <session> <path>\n");
                case 3526264:
                    if (!str.equals("seek")) {
                        return new NativeOffloadResult(2, "android-player: unknown subcommand '" + str + "'\nandroid-player — control audio playback sessions\n\nUsage:\n  android-player                    Same as `list` (default subcommand)\n  android-player play <session> <path>\n  android-player pause <session>\n  android-player resume <session>\n  android-player seek <session> <position_ms>\n  android-player stop <session>\n  android-player status <session>\n  android-player list\n");
                    }
                    String str4 = (String) CollectionsKt.getOrNull(offloadArgs.getPositional(), 2);
                    Integer intOrNull = str4 != null ? StringsKt.toIntOrNull(str4) : null;
                    if (str2 != null && intOrNull != null) {
                        strResume = MediaPlayerManager.INSTANCE.seek(str2, intOrNull.intValue());
                        return new NativeOffloadResult(StringsKt.startsWith$default(strResume, "Error", false, 2, (Object) null) ? 1 : 0, OffloadOutput.INSTANCE.formatBody(StringsKt.trimEnd(strResume, '\n'), offloadArgs) + StringUtils.LF);
                    }
                    return new NativeOffloadResult(2, "android-player seek: need <session> <position_ms>\n");
                case 3540994:
                    if (!str.equals("stop")) {
                        return new NativeOffloadResult(2, "android-player: unknown subcommand '" + str + "'\nandroid-player — control audio playback sessions\n\nUsage:\n  android-player                    Same as `list` (default subcommand)\n  android-player play <session> <path>\n  android-player pause <session>\n  android-player resume <session>\n  android-player seek <session> <position_ms>\n  android-player stop <session>\n  android-player status <session>\n  android-player list\n");
                    }
                    if (str2 == null) {
                        return new NativeOffloadResult(2, "android-player stop: need <session>\n");
                    }
                    strResume = MediaPlayerManager.INSTANCE.stop(str2);
                    return new NativeOffloadResult(StringsKt.startsWith$default(strResume, "Error", false, 2, (Object) null) ? 1 : 0, OffloadOutput.INSTANCE.formatBody(StringsKt.trimEnd(strResume, '\n'), offloadArgs) + StringUtils.LF);
                case 106440182:
                    if (!str.equals("pause")) {
                        return new NativeOffloadResult(2, "android-player: unknown subcommand '" + str + "'\nandroid-player — control audio playback sessions\n\nUsage:\n  android-player                    Same as `list` (default subcommand)\n  android-player play <session> <path>\n  android-player pause <session>\n  android-player resume <session>\n  android-player seek <session> <position_ms>\n  android-player stop <session>\n  android-player status <session>\n  android-player list\n");
                    }
                    if (str2 == null) {
                        return new NativeOffloadResult(2, "android-player pause: need <session>\n");
                    }
                    strResume = MediaPlayerManager.INSTANCE.pause(str2);
                    return new NativeOffloadResult(StringsKt.startsWith$default(strResume, "Error", false, 2, (Object) null) ? 1 : 0, OffloadOutput.INSTANCE.formatBody(StringsKt.trimEnd(strResume, '\n'), offloadArgs) + StringUtils.LF);
                default:
                    return new NativeOffloadResult(2, "android-player: unknown subcommand '" + str + "'\nandroid-player — control audio playback sessions\n\nUsage:\n  android-player                    Same as `list` (default subcommand)\n  android-player play <session> <path>\n  android-player pause <session>\n  android-player resume <session>\n  android-player seek <session> <position_ms>\n  android-player stop <session>\n  android-player status <session>\n  android-player list\n");
            }
        } catch (Throwable th) {
            JSONObject jSONObjectPut = new JSONObject().put("error", "player_failed");
            String message = th.getMessage();
            if (message == null) {
                message = "unknown";
            }
            String string = jSONObjectPut.put("message", message).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody(string, offloadArgs) + StringUtils.LF);
        }
    }
}
