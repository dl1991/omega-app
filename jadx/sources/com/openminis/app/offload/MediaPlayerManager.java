package com.openminis.app.offload;

import android.media.MediaPlayer;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.openminis.app.sandbox.PRootKernel;
import com.openminis.app.ui.navigation.Routes;
import java.io.File;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.acra.ACRAConstants;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: MediaPlayerManager.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u001c\u001dB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005J\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005J\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005J\u0016\u0010\u0011\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005J\u000e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005J\u0006\u0010\u0016\u001a\u00020\u0005J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\bH\u0002J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0013H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/offload/MediaPlayerManager;", "", "<init>", "()V", "TAG", "", Routes.SESSION_LIST, "", "Lcom/openminis/app/offload/MediaPlayerManager$Session;", "audioExtensions", "", "videoExtensions", "play", "sessionId", "filePath", "pause", "resume", "seek", "positionMs", "", "stop", NotificationCompat.CATEGORY_STATUS, "listSessions", "releaseSession", "", "session", "formatDuration", "ms", "Session", "PlayerState", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaPlayerManager {
    private static final String TAG = "MediaPlayerManager";
    public static final MediaPlayerManager INSTANCE = new MediaPlayerManager();
    private static final Map<String, Session> sessions = new LinkedHashMap();
    private static final Set<String> audioExtensions = SetsKt.setOf((Object[]) new String[]{"mp3", "wav", "ogg", "flac", "aac", "m4a", "wma", "opus", "amr", "mid", "midi"});
    private static final Set<String> videoExtensions = SetsKt.setOf((Object[]) new String[]{"mp4", "mkv", "avi", "mov", "webm", "3gp", "flv", "wmv", "ts", "m4v"});
    public static final int $stable = 8;

    private MediaPlayerManager() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: MediaPlayerManager.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/offload/MediaPlayerManager$Session;", "", "player", "Landroid/media/MediaPlayer;", "filePath", "", "mediaType", "state", "Lcom/openminis/app/offload/MediaPlayerManager$PlayerState;", "<init>", "(Landroid/media/MediaPlayer;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/offload/MediaPlayerManager$PlayerState;)V", "getPlayer", "()Landroid/media/MediaPlayer;", "getFilePath", "()Ljava/lang/String;", "getMediaType", "getState", "()Lcom/openminis/app/offload/MediaPlayerManager$PlayerState;", "setState", "(Lcom/openminis/app/offload/MediaPlayerManager$PlayerState;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final /* data */ class Session {
        private final String filePath;
        private final String mediaType;
        private final MediaPlayer player;
        private PlayerState state;

        public static /* synthetic */ Session copy$default(Session session, MediaPlayer mediaPlayer, String str, String str2, PlayerState playerState, int i, Object obj) {
            if ((i & 1) != 0) {
                mediaPlayer = session.player;
            }
            if ((i & 2) != 0) {
                str = session.filePath;
            }
            if ((i & 4) != 0) {
                str2 = session.mediaType;
            }
            if ((i & 8) != 0) {
                playerState = session.state;
            }
            return session.copy(mediaPlayer, str, str2, playerState);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MediaPlayer getPlayer() {
            return this.player;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFilePath() {
            return this.filePath;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getMediaType() {
            return this.mediaType;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final PlayerState getState() {
            return this.state;
        }

        public final Session copy(MediaPlayer player, String filePath, String mediaType, PlayerState state) {
            Intrinsics.checkNotNullParameter(player, "player");
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            Intrinsics.checkNotNullParameter(mediaType, "mediaType");
            Intrinsics.checkNotNullParameter(state, "state");
            return new Session(player, filePath, mediaType, state);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Session)) {
                return false;
            }
            Session session = (Session) other;
            return Intrinsics.areEqual(this.player, session.player) && Intrinsics.areEqual(this.filePath, session.filePath) && Intrinsics.areEqual(this.mediaType, session.mediaType) && this.state == session.state;
        }

        public int hashCode() {
            return (((((this.player.hashCode() * 31) + this.filePath.hashCode()) * 31) + this.mediaType.hashCode()) * 31) + this.state.hashCode();
        }

        public String toString() {
            return "Session(player=" + this.player + ", filePath=" + this.filePath + ", mediaType=" + this.mediaType + ", state=" + this.state + ")";
        }

        public Session(MediaPlayer player, String filePath, String mediaType, PlayerState state) {
            Intrinsics.checkNotNullParameter(player, "player");
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            Intrinsics.checkNotNullParameter(mediaType, "mediaType");
            Intrinsics.checkNotNullParameter(state, "state");
            this.player = player;
            this.filePath = filePath;
            this.mediaType = mediaType;
            this.state = state;
        }

        public /* synthetic */ Session(MediaPlayer mediaPlayer, String str, String str2, PlayerState playerState, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(mediaPlayer, str, str2, (i & 8) != 0 ? PlayerState.IDLE : playerState);
        }

        public final MediaPlayer getPlayer() {
            return this.player;
        }

        public final String getFilePath() {
            return this.filePath;
        }

        public final String getMediaType() {
            return this.mediaType;
        }

        public final PlayerState getState() {
            return this.state;
        }

        public final void setState(PlayerState playerState) {
            Intrinsics.checkNotNullParameter(playerState, "<set-?>");
            this.state = playerState;
        }
    }

    /* JADX INFO: compiled from: MediaPlayerManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/offload/MediaPlayerManager$PlayerState;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "PLAYING", "PAUSED", "STOPPED", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum PlayerState {
        IDLE,
        PLAYING,
        PAUSED,
        STOPPED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<PlayerState> getEntries() {
            return $ENTRIES;
        }
    }

    public final String play(final String sessionId, String filePath) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Session existing = sessions.get(sessionId);
        if (existing != null) {
            INSTANCE.releaseSession(existing);
        }
        File hostFile = PRootKernel.INSTANCE.resolveHostPath(filePath);
        if (hostFile == null) {
            return "Error: cannot resolve path '" + filePath + "'";
        }
        if (!hostFile.exists()) {
            return "Error: file not found at '" + filePath + "' (resolved: " + hostFile.getAbsolutePath() + ")";
        }
        String ext = FilesKt.getExtension(hostFile).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(ext, "toLowerCase(...)");
        String str = "audio";
        if (!audioExtensions.contains(ext) && videoExtensions.contains(ext)) {
            str = "video";
        }
        String mediaType = str;
        if (Intrinsics.areEqual(mediaType, "video")) {
            return "Error: video playback requires a SurfaceView and is not supported in headless mode. Only audio files can be played.";
        }
        try {
            MediaPlayer player = new MediaPlayer();
            player.setDataSource(hostFile.getAbsolutePath());
            player.prepare();
            player.start();
            final Session session = new Session(player, filePath, mediaType, PlayerState.PLAYING);
            player.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.openminis.app.offload.MediaPlayerManager$$ExternalSyntheticLambda0
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer) {
                    MediaPlayerManager.play$lambda$2(sessionId, session, mediaPlayer);
                }
            });
            player.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.openminis.app.offload.MediaPlayerManager$$ExternalSyntheticLambda1
                @Override // android.media.MediaPlayer.OnErrorListener
                public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                    return MediaPlayerManager.play$lambda$3(sessionId, session, mediaPlayer, i, i2);
                }
            });
            sessions.put(sessionId, session);
            int durationMs = player.getDuration();
            String durationStr = formatDuration(durationMs);
            return "Playing '" + filePath + "' (session=" + sessionId + ", type=" + mediaType + ", duration=" + durationStr + ")";
        } catch (Exception e) {
            Log.e(TAG, "Failed to play " + filePath, e);
            return "Error: failed to play '" + filePath + "': " + e.getMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void play$lambda$2(String $sessionId, Session $session, MediaPlayer it) {
        Log.d(TAG, "Playback completed: session=" + $sessionId);
        $session.setState(PlayerState.STOPPED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean play$lambda$3(String $sessionId, Session $session, MediaPlayer mediaPlayer, int what, int extra) {
        Log.e(TAG, "MediaPlayer error: session=" + $sessionId + " what=" + what + " extra=" + extra);
        $session.setState(PlayerState.STOPPED);
        return true;
    }

    public final String pause(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Session session = sessions.get(sessionId);
        if (session == null) {
            return "Error: no session '" + sessionId + "'";
        }
        if (session.getState() != PlayerState.PLAYING) {
            return "Error: session '" + sessionId + "' is not playing (state=" + session.getState() + ")";
        }
        try {
            session.getPlayer().pause();
            session.setState(PlayerState.PAUSED);
            String pos = formatDuration(session.getPlayer().getCurrentPosition());
            return "Paused session '" + sessionId + "' at " + pos;
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    public final String resume(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Session session = sessions.get(sessionId);
        if (session == null) {
            return "Error: no session '" + sessionId + "'";
        }
        if (session.getState() != PlayerState.PAUSED) {
            return "Error: session '" + sessionId + "' is not paused (state=" + session.getState() + ")";
        }
        try {
            session.getPlayer().start();
            session.setState(PlayerState.PLAYING);
            String pos = formatDuration(session.getPlayer().getCurrentPosition());
            return "Resumed session '" + sessionId + "' from " + pos;
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    public final String seek(String sessionId, int positionMs) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Session session = sessions.get(sessionId);
        if (session == null) {
            return "Error: no session '" + sessionId + "'";
        }
        if (session.getState() == PlayerState.STOPPED || session.getState() == PlayerState.IDLE) {
            return "Error: session '" + sessionId + "' is " + session.getState() + " – cannot seek";
        }
        try {
            session.getPlayer().seekTo(positionMs);
            String pos = formatDuration(positionMs);
            return "Seeked session '" + sessionId + "' to " + pos;
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    public final String stop(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Session session = sessions.get(sessionId);
        if (session == null) {
            return "Error: no session '" + sessionId + "'";
        }
        releaseSession(session);
        sessions.remove(sessionId);
        return "Stopped and released session '" + sessionId + "'";
    }

    public final String status(String sessionId) {
        String pos;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Session session = sessions.get(sessionId);
        if (session == null) {
            return "Error: no session '" + sessionId + "'";
        }
        try {
            PlayerState state = session.getState();
            PlayerState playerState = PlayerState.STOPPED;
            String duration = ACRAConstants.NOT_AVAILABLE;
            if (state == playerState || session.getState() == PlayerState.IDLE) {
                pos = ACRAConstants.NOT_AVAILABLE;
            } else {
                pos = formatDuration(session.getPlayer().getCurrentPosition());
            }
            if (session.getState() != PlayerState.STOPPED && session.getState() != PlayerState.IDLE) {
                duration = formatDuration(session.getPlayer().getDuration());
            }
            String dur = duration;
            return "Session '" + sessionId + "': state=" + session.getState() + ", file=" + session.getFilePath() + ", type=" + session.getMediaType() + ", position=" + pos + ", duration=" + dur;
        } catch (Exception e) {
            return "Session '" + sessionId + "': state=" + session.getState() + ", file=" + session.getFilePath() + " (player error: " + e.getMessage() + ")";
        }
    }

    public final String listSessions() {
        if (sessions.isEmpty()) {
            return "No active media sessions.";
        }
        StringBuilder sb = new StringBuilder("Active media sessions (" + sessions.size() + "):\n");
        for (Map.Entry<String, Session> entry : sessions.entrySet()) {
            String id = entry.getKey();
            Session session = entry.getValue();
            sb.append("  - " + id + ": state=" + session.getState() + ", file=" + session.getFilePath() + ", type=" + session.getMediaType() + StringUtils.LF);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.trimEnd((CharSequence) string).toString();
    }

    private final void releaseSession(Session session) {
        try {
            if (session.getState() == PlayerState.PLAYING || session.getState() == PlayerState.PAUSED) {
                session.getPlayer().stop();
            }
            session.getPlayer().release();
            session.setState(PlayerState.STOPPED);
        } catch (Exception e) {
            Log.w(TAG, "Error releasing player: " + e.getMessage());
        }
    }

    private final String formatDuration(int ms) {
        int totalSec = ms / 1000;
        int min = totalSec / 60;
        int sec = totalSec % 60;
        String str = String.format("%d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(min), Integer.valueOf(sec)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
