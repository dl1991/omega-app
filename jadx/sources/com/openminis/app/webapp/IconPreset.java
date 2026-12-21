package com.openminis.app.webapp;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AppShortcutKt;
import androidx.compose.material.icons.filled.AppsKt;
import androidx.compose.material.icons.filled.BookKt;
import androidx.compose.material.icons.filled.InsightsKt;
import androidx.compose.material.icons.filled.MusicNoteKt;
import androidx.compose.material.icons.filled.PublicKt;
import androidx.compose.material.icons.filled.SportsEsportsKt;
import androidx.compose.material.icons.filled.VideoLibraryKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: AddToHomeSheet.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/webapp/IconPreset;", "", "imageVector", "Landroidx/compose/ui/graphics/vector/ImageVector;", "<init>", "(Ljava/lang/String;ILandroidx/compose/ui/graphics/vector/ImageVector;)V", "getImageVector", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "Globe", "Chart", "Book", "App", "Video", "Game", "Music", "Generic", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
enum IconPreset {
    Globe(PublicKt.getPublic(Icons.INSTANCE.getDefault())),
    Chart(InsightsKt.getInsights(Icons.INSTANCE.getDefault())),
    Book(BookKt.getBook(Icons.INSTANCE.getDefault())),
    App(AppsKt.getApps(Icons.INSTANCE.getDefault())),
    Video(VideoLibraryKt.getVideoLibrary(Icons.INSTANCE.getDefault())),
    Game(SportsEsportsKt.getSportsEsports(Icons.INSTANCE.getDefault())),
    Music(MusicNoteKt.getMusicNote(Icons.INSTANCE.getDefault())),
    Generic(AppShortcutKt.getAppShortcut(Icons.INSTANCE.getDefault()));

    private final ImageVector imageVector;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    IconPreset(ImageVector imageVector) {
        this.imageVector = imageVector;
    }

    public final ImageVector getImageVector() {
        return this.imageVector;
    }

    public static EnumEntries<IconPreset> getEntries() {
        return $ENTRIES;
    }
}
