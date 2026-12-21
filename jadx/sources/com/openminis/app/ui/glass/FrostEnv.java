package com.openminis.app.ui.glass;

import android.view.View;
import dev.chrisbanes.haze.HazeState;
import kotlin.Metadata;

/* JADX INFO: compiled from: Frost.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/ui/glass/FrostEnv;", "", "haze", "Ldev/chrisbanes/haze/HazeState;", "hostView", "Landroid/view/View;", "photo", "", "<init>", "(Ldev/chrisbanes/haze/HazeState;Landroid/view/View;Z)V", "getHaze", "()Ldev/chrisbanes/haze/HazeState;", "getHostView", "()Landroid/view/View;", "getPhoto", "()Z", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FrostEnv {
    public static final int $stable = 0;
    private final HazeState haze;
    private final View hostView;
    private final boolean photo;

    public FrostEnv(HazeState haze, View hostView, boolean photo) {
        this.haze = haze;
        this.hostView = hostView;
        this.photo = photo;
    }

    public final HazeState getHaze() {
        return this.haze;
    }

    public final View getHostView() {
        return this.hostView;
    }

    public final boolean getPhoto() {
        return this.photo;
    }
}
