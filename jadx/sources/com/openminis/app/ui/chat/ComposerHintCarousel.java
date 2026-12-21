package com.openminis.app.ui.chat;

import kotlin.Metadata;

/* JADX INFO: compiled from: ComposerHintCarousel.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\b\u0001\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0005J&\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\rJ\u000e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u001e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u001e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/ui/chat/ComposerHintCarousel;", "", "<init>", "()V", "value", "", "generation", "getGeneration", "()I", "page", "getPage", "turns", "getTurns", "", "finished", "getFinished", "()Z", "adopt", "", "canTurn", "pageCount", "lineShowing", "composerEmpty", "screenReaderOn", "turn", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ComposerHintCarousel {
    public static final long INTERVAL_MS = 5000;
    public static final int ROUNDS = 3;
    private boolean finished;
    private int generation = -1;
    private int page;
    private int turns;
    public static final int $stable = 8;

    public final int getGeneration() {
        return this.generation;
    }

    public final int getPage() {
        return this.page;
    }

    public final int getTurns() {
        return this.turns;
    }

    public final boolean getFinished() {
        return this.finished;
    }

    public final void adopt(int generation) {
        if (generation == this.generation) {
            return;
        }
        this.generation = generation;
        this.page = 0;
        this.turns = 0;
        this.finished = false;
    }

    public final boolean canTurn(int pageCount, boolean lineShowing, boolean composerEmpty, boolean screenReaderOn) {
        return pageCount > 1 && !this.finished && lineShowing && composerEmpty && !screenReaderOn;
    }

    public final int turn(int pageCount) {
        if (pageCount <= 1 || this.finished) {
            return this.page;
        }
        this.page = (this.page + 1) % pageCount;
        this.turns++;
        if (this.turns >= pageCount * 3) {
            this.finished = true;
            this.page = 0;
        }
        return this.page;
    }
}
