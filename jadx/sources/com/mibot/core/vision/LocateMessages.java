package com.mibot.core.vision;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.uistate.ScreenFamily;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;

/* JADX INFO: compiled from: Locator.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u0007X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000bR\u0011\u0010\u0012\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000bR\u0014\u0010\u0014\u001a\u00020\u0007X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000bR\u0011\u0010\u0016\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000bR\u0011\u0010\u0018\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/mibot/core/vision/LocateMessages;", "", "f", "Lcom/mibot/core/uistate/ScreenFamily;", "<init>", "(Lcom/mibot/core/uistate/ScreenFamily;)V", "describe", "", ArchiveStreamFactory.DUMP, "notFoundNext", "getNotFoundNext", "()Ljava/lang/String;", "protectedScreen", "getProtectedScreen", "noApp", "getNoApp", "noShot", "getNoShot", "unchecked", "getUnchecked", "checkSeen", "getCheckSeen", "uncorroborated", "getUncorroborated", "visionOnly", "getVisionOnly", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
final class LocateMessages {
    private final String checkSeen;
    private final String describe;
    private final String dump;
    private final String noApp;
    private final String noShot;
    private final String notFoundNext;
    private final String protectedScreen;
    private final String unchecked;
    private final String uncorroborated;
    private final String visionOnly;

    public LocateMessages(ScreenFamily f) {
        Intrinsics.checkNotNullParameter(f, "f");
        this.describe = f.tool("describe");
        this.dump = f.tool("list_elements");
        this.notFoundNext = "Try another description or pass the exact on-screen label as text, look with " + this.describe + ", or call hand_to_user.";
        this.protectedScreen = "This screen is protected and cannot be captured, so nothing on it can be located by sight. Use " + this.dump + " and tap by ref, or call hand_to_user.";
        this.noApp = "Nothing is open on this screen yet, so there is nothing to look at. Open an app or a page first.";
        this.noShot = "The screen could not be captured right now. Wait a moment and try again, or use " + this.dump + ".";
        this.unchecked = "The screen could not be read, so its picture was not sent to the vision model. Wait a moment and try again, or use " + this.dump + ".";
        this.checkSeen = "Check that seen is what you want before tapping; if it is not, do not tap it.";
        this.uncorroborated = "Something was marked by sight, but this vision model's boxes are not verified and nothing backed this one up (no on-screen label under it matching the text, and a second look did not mark the same element), so it was not used. Use " + this.describe + " to look at the screen, then tap by coordinates with a target; or pass the exact on-screen label as text.";
        this.visionOnly = "Marked by sight alone: this screen's element list cannot back the mark up, so it was not cross-checked. Check that seen is what you want, tap it, then read the result's effect: if it is no_effect, the mark missed; do not tap it again, find it again with a different description or tap a visibleText center instead.";
    }

    public final String getNotFoundNext() {
        return this.notFoundNext;
    }

    public final String getProtectedScreen() {
        return this.protectedScreen;
    }

    public final String getNoApp() {
        return this.noApp;
    }

    public final String getNoShot() {
        return this.noShot;
    }

    public final String getUnchecked() {
        return this.unchecked;
    }

    public final String getCheckSeen() {
        return this.checkSeen;
    }

    public final String getUncorroborated() {
        return this.uncorroborated;
    }

    public final String getVisionOnly() {
        return this.visionOnly;
    }
}
