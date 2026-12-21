package com.omegabot.ui;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import androidx.compose.ui.text.font.AndroidFontKt;
import androidx.compose.ui.text.font.Font;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontFamilyKt;
import androidx.compose.ui.text.font.FontVariation;
import androidx.compose.ui.text.font.FontWeight;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.core.uistate.UiStates;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import com.openminis.app.ui.chat.PastedTextBufferKt;
import com.openminis.app.ui.components.ModelSearch;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.zip.Inflater;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: OmegaFonts.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001DB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0002J\u000e\u0010#\u001a\u00020$2\u0006\u0010!\u001a\u00020\"J\u0016\u0010%\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\"2\u0006\u0010&\u001a\u00020\u0010J\u0018\u0010'\u001a\u0004\u0018\u00010(2\u0006\u0010!\u001a\u00020\"2\u0006\u0010&\u001a\u00020\u0010J\u0016\u0010)\u001a\u00020$2\u0006\u0010!\u001a\u00020\"2\u0006\u0010&\u001a\u00020\u0010J\u0016\u0010*\u001a\u00020$2\u0006\u0010!\u001a\u00020\"2\u0006\u0010+\u001a\u00020\u0005J\u0016\u0010,\u001a\u00020$2\u0006\u0010!\u001a\u00020\"2\u0006\u0010&\u001a\u00020\u0010J\u0018\u0010-\u001a\u00020$2\u0006\u0010&\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u0017H\u0002J \u0010/\u001a\u0004\u0018\u00010\t2\u0006\u0010!\u001a\u00020\"2\u0006\u0010&\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u00100J\u001c\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\t2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\tH\u0002J,\u00105\u001a\u00020$2\u0006\u00103\u001a\u00020\t2\u0006\u00106\u001a\u00020 2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020$08H\u0002J\u0018\u00109\u001a\u00020:2\u0006\u00103\u001a\u00020\t2\u0006\u00104\u001a\u00020\tH\u0002J\u0018\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020:2\u0006\u0010>\u001a\u00020<H\u0002J\u0018\u0010?\u001a\u00020@2\u0006\u0010=\u001a\u00020:2\u0006\u0010>\u001a\u00020<H\u0002J4\u0010A\u001a\u00020$2\u0006\u00103\u001a\u00020\t2\u0006\u0010B\u001a\u00020\t2\u0006\u00106\u001a\u00020 2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020$08H\u0002J\u0010\u0010C\u001a\u00020$2\u0006\u0010&\u001a\u00020 H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R#\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR \u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R \u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00170\u00160\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00170\u00160\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/omegabot/ui/OmegaFonts;", "", "<init>", "()V", "STANDARD", "", "sizeStops", "", "Lkotlin/Pair;", "", "getSizeStops", "()Ljava/util/List;", "legacyStops", "PREFS", "_selected", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/omegabot/ui/OmegaUiFont;", UiStates.SELECTED, "Lkotlinx/coroutines/flow/StateFlow;", "getSelected", "()Lkotlinx/coroutines/flow/StateFlow;", "_status", "", "Lcom/omegabot/ui/OmegaFonts$Status;", NotificationCompat.CATEGORY_STATUS, "getStatus", "_scale", "scale", "getScale", "loaded", "", "dir", "Ljava/io/File;", "ctx", "Landroid/content/Context;", "init", "", "isReady", "f", "familyFor", "Landroidx/compose/ui/text/font/FontFamily;", "apply", "setScale", "v", "delete", "setStatus", "s", "download", "(Landroid/content/Context;Lcom/omegabot/ui/OmegaUiFont;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", AbstractCircuitBreaker.PROPERTY_NAME, "Ljava/net/HttpURLConnection;", ImagesContract.URL, "range", "fetchPlain", "out", "onProgress", "Lkotlin/Function1;", "rangeBytes", "", "u16", "", "b", "o", "u32", "", "fetchZipEntry", "entrySuffix", "verifyFont", "Status", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaFonts {
    public static final int $stable;
    public static final OmegaFonts INSTANCE = new OmegaFonts();
    private static final String PREFS = "omega_fonts";
    public static final float STANDARD = 0.906f;
    private static final MutableStateFlow<Float> _scale;
    private static final MutableStateFlow<OmegaUiFont> _selected;
    private static final MutableStateFlow<Map<OmegaUiFont, Status>> _status;
    private static final List<Pair<Float, Float>> legacyStops;
    private static volatile boolean loaded;
    private static final StateFlow<Float> scale;
    private static final StateFlow<OmegaUiFont> selected;
    private static final List<Pair<Float, String>> sizeStops;
    private static final StateFlow<Map<OmegaUiFont, Status>> status;

    /* JADX INFO: compiled from: OmegaFonts.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/omegabot/ui/OmegaFonts$Status;", "", "<init>", "()V", "Missing", "Downloading", "Ready", "Failed", "Lcom/omegabot/ui/OmegaFonts$Status$Downloading;", "Lcom/omegabot/ui/OmegaFonts$Status$Failed;", "Lcom/omegabot/ui/OmegaFonts$Status$Missing;", "Lcom/omegabot/ui/OmegaFonts$Status$Ready;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Status {
        public static final int $stable = 0;

        public /* synthetic */ Status(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: OmegaFonts.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/omegabot/ui/OmegaFonts$Status$Missing;", "Lcom/omegabot/ui/OmegaFonts$Status;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Missing extends Status {
            public static final int $stable = 0;
            public static final Missing INSTANCE = new Missing();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Missing)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1867688470;
            }

            public String toString() {
                return "Missing";
            }

            private Missing() {
                super(null);
            }
        }

        private Status() {
        }

        /* JADX INFO: compiled from: OmegaFonts.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/omegabot/ui/OmegaFonts$Status$Downloading;", "Lcom/omegabot/ui/OmegaFonts$Status;", NotificationCompat.CATEGORY_PROGRESS, "", AppsAfterTask.KEY_NOTE, "", "<init>", "(FLjava/lang/String;)V", "getProgress", "()F", "getNote", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Downloading extends Status {
            public static final int $stable = 0;
            private final String note;
            private final float progress;

            public static /* synthetic */ Downloading copy$default(Downloading downloading, float f, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    f = downloading.progress;
                }
                if ((i & 2) != 0) {
                    str = downloading.note;
                }
                return downloading.copy(f, str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final float getProgress() {
                return this.progress;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getNote() {
                return this.note;
            }

            public final Downloading copy(float progress, String note) {
                Intrinsics.checkNotNullParameter(note, "note");
                return new Downloading(progress, note);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Downloading)) {
                    return false;
                }
                Downloading downloading = (Downloading) other;
                return Float.compare(this.progress, downloading.progress) == 0 && Intrinsics.areEqual(this.note, downloading.note);
            }

            public int hashCode() {
                return (Float.hashCode(this.progress) * 31) + this.note.hashCode();
            }

            public String toString() {
                return "Downloading(progress=" + this.progress + ", note=" + this.note + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Downloading(float progress, String note) {
                super(null);
                Intrinsics.checkNotNullParameter(note, "note");
                this.progress = progress;
                this.note = note;
            }

            public final String getNote() {
                return this.note;
            }

            public final float getProgress() {
                return this.progress;
            }
        }

        /* JADX INFO: compiled from: OmegaFonts.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/omegabot/ui/OmegaFonts$Status$Ready;", "Lcom/omegabot/ui/OmegaFonts$Status;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Ready extends Status {
            public static final int $stable = 0;
            public static final Ready INSTANCE = new Ready();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Ready)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1432120915;
            }

            public String toString() {
                return "Ready";
            }

            private Ready() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: OmegaFonts.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/omegabot/ui/OmegaFonts$Status$Failed;", "Lcom/omegabot/ui/OmegaFonts$Status;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Failed extends Status {
            public static final int $stable = 0;
            private final String message;

            public static /* synthetic */ Failed copy$default(Failed failed, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = failed.message;
                }
                return failed.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            public final Failed copy(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new Failed(message);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failed) && Intrinsics.areEqual(this.message, ((Failed) other).message);
            }

            public int hashCode() {
                return this.message.hashCode();
            }

            public String toString() {
                return "Failed(message=" + this.message + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failed(String message) {
                super(null);
                Intrinsics.checkNotNullParameter(message, "message");
                this.message = message;
            }

            public final String getMessage() {
                return this.message;
            }
        }
    }

    private OmegaFonts() {
    }

    static {
        Float fValueOf = Float.valueOf(0.82f);
        Float fValueOf2 = Float.valueOf(0.906f);
        Float fValueOf3 = Float.valueOf(1.0f);
        Float fValueOf4 = Float.valueOf(1.12f);
        sizeStops = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(fValueOf, "小"), TuplesKt.to(fValueOf2, "标准"), TuplesKt.to(fValueOf3, "大"), TuplesKt.to(fValueOf4, "特大")});
        legacyStops = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(Float.valueOf(0.9f), fValueOf), TuplesKt.to(fValueOf3, fValueOf2), TuplesKt.to(Float.valueOf(1.1f), fValueOf3), TuplesKt.to(Float.valueOf(1.22f), fValueOf4)});
        _selected = StateFlowKt.MutableStateFlow(OmegaUiFont.SYSTEM);
        selected = FlowKt.asStateFlow(_selected);
        _status = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
        status = FlowKt.asStateFlow(_status);
        _scale = StateFlowKt.MutableStateFlow(fValueOf2);
        scale = FlowKt.asStateFlow(_scale);
        $stable = 8;
    }

    public final List<Pair<Float, String>> getSizeStops() {
        return sizeStops;
    }

    public final StateFlow<OmegaUiFont> getSelected() {
        return selected;
    }

    public final StateFlow<Map<OmegaUiFont, Status>> getStatus() {
        return status;
    }

    public final StateFlow<Float> getScale() {
        return scale;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File dir(Context ctx) {
        File $this$dir_u24lambda_u240 = new File(ctx.getFilesDir(), "fonts");
        $this$dir_u24lambda_u240.mkdirs();
        return $this$dir_u24lambda_u240;
    }

    public final void init(Context ctx) {
        float old;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (loaded) {
            return;
        }
        loaded = true;
        SharedPreferences p = ctx.getApplicationContext().getSharedPreferences(PREFS, 0);
        if (p.getInt("scale_v", 1) < 2) {
            if (p.contains("scale")) {
                float old2 = p.getFloat("scale", 1.0f);
                Iterable $this$minBy$iv = legacyStops;
                Iterator iterator$iv = $this$minBy$iv.iterator();
                if (!iterator$iv.hasNext()) {
                    throw new NoSuchElementException();
                }
                Object minElem$iv = iterator$iv.next();
                if (iterator$iv.hasNext()) {
                    Pair it = (Pair) minElem$iv;
                    float minValue$iv = Math.abs(((Number) it.getFirst()).floatValue() - old2);
                    do {
                        Object e$iv = iterator$iv.next();
                        Pair it2 = (Pair) e$iv;
                        float v$iv = Math.abs(((Number) it2.getFirst()).floatValue() - old2);
                        if (Float.compare(minValue$iv, v$iv) > 0) {
                            minElem$iv = e$iv;
                            minValue$iv = v$iv;
                        }
                    } while (iterator$iv.hasNext());
                }
                old = ((Number) ((Pair) minElem$iv).getSecond()).floatValue();
            } else {
                old = 0.906f;
            }
            p.edit().putFloat("scale", old).putInt("scale_v", 2).apply();
        }
        _scale.setValue(Float.valueOf(RangesKt.coerceIn(p.getFloat("scale", 0.906f), 0.8f, 1.3f)));
        OmegaFontState.INSTANCE.setScale$app_githubDebug(_scale.getValue().floatValue());
        MutableStateFlow<Map<OmegaUiFont, Status>> mutableStateFlow = _status;
        Iterable $this$associateWith$iv = OmegaUiFont.getEntries();
        LinkedHashMap result$iv = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateWith$iv, 10)), 16));
        for (OmegaUiFont omegaUiFont : $this$associateWith$iv) {
            OmegaUiFont it3 = omegaUiFont;
            result$iv.put(omegaUiFont, INSTANCE.isReady(ctx, it3) ? Status.Ready.INSTANCE : Status.Missing.INSTANCE);
        }
        mutableStateFlow.setValue(result$iv);
        OmegaUiFont sel = OmegaUiFont.INSTANCE.byId(p.getString("ui", "system"));
        if (sel == OmegaUiFont.SYSTEM || isReady(ctx, sel)) {
            apply(ctx, sel);
        } else {
            apply(ctx, OmegaUiFont.SYSTEM);
        }
    }

    public final boolean isReady(Context ctx, OmegaUiFont f) {
        boolean z;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(f, "f");
        if (f == OmegaUiFont.SYSTEM) {
            return true;
        }
        Iterable iterableEmptyList = (List) OmegaFontsKt.fontSpecs.get(f);
        if (iterableEmptyList == null) {
            iterableEmptyList = CollectionsKt.emptyList();
        }
        Iterable $this$all$iv = iterableEmptyList;
        if (($this$all$iv instanceof Collection) && ((Collection) $this$all$iv).isEmpty()) {
            z = true;
        } else {
            for (Object element$iv : $this$all$iv) {
                FontFileSpec it = (FontFileSpec) element$iv;
                File x = new File(INSTANCE.dir(ctx), it.getFile());
                if (!(x.isFile() && x.length() > 100000)) {
                    z = false;
                }
            }
            z = true;
        }
        return z;
    }

    public final FontFamily familyFor(Context ctx, OmegaUiFont f) {
        Object objM13175constructorimpl;
        Context ctx2 = ctx;
        Intrinsics.checkNotNullParameter(ctx2, "ctx");
        Intrinsics.checkNotNullParameter(f, "f");
        if (f == OmegaUiFont.SYSTEM || !isReady(ctx, f)) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            OmegaFonts $this$familyFor_u24lambda_u247 = this;
            int i = 0;
            List specs = (List) OmegaFontsKt.fontSpecs.get(f);
            if (specs == null) {
                specs = CollectionsKt.emptyList();
            }
            List $this$flatMap$iv = specs;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$flatMap$iv) {
                FontFileSpec sp = (FontFileSpec) element$iv$iv;
                OmegaFonts $this$familyFor_u24lambda_u248 = $this$familyFor_u24lambda_u247;
                File file = new File($this$familyFor_u24lambda_u247.dir(ctx2), sp.getFile());
                Iterable list$iv$iv = sp.getVariable() ? CollectionsKt.listOf((Object[]) new Font[]{AndroidFontKt.m7441FontEj4NQ78$default(file, FontWeight.INSTANCE.getNormal(), 0, new FontVariation.Settings(FontVariation.INSTANCE.weight(400)), 4, (Object) null), AndroidFontKt.m7441FontEj4NQ78$default(file, FontWeight.INSTANCE.getMedium(), 0, new FontVariation.Settings(FontVariation.INSTANCE.weight(500)), 4, (Object) null), AndroidFontKt.m7441FontEj4NQ78$default(file, FontWeight.INSTANCE.getSemiBold(), 0, new FontVariation.Settings(FontVariation.INSTANCE.weight(600)), 4, (Object) null), AndroidFontKt.m7441FontEj4NQ78$default(file, FontWeight.INSTANCE.getBold(), 0, new FontVariation.Settings(FontVariation.INSTANCE.weight(ModelSearch.SUBSTRING)), 4, (Object) null), AndroidFontKt.m7441FontEj4NQ78$default(file, FontWeight.INSTANCE.getBlack(), 0, new FontVariation.Settings(FontVariation.INSTANCE.weight(900)), 4, (Object) null)}) : CollectionsKt.listOf(AndroidFontKt.m7441FontEj4NQ78$default(file, sp.getWeight(), 0, (FontVariation.Settings) null, 12, (Object) null));
                CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
                ctx2 = ctx;
                $this$familyFor_u24lambda_u247 = $this$familyFor_u24lambda_u248;
                i = i;
            }
            List fonts = (List) destination$iv$iv;
            objM13175constructorimpl = Result.m13175constructorimpl(FontFamilyKt.FontFamily((List<? extends Font>) fonts));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (FontFamily) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    public final void apply(Context ctx, OmegaUiFont f) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(f, "f");
        _selected.setValue(f);
        OmegaFontState.INSTANCE.setFamily$app_githubDebug(familyFor(ctx, f));
        ctx.getApplicationContext().getSharedPreferences(PREFS, 0).edit().putString("ui", f.getId()).apply();
    }

    public final void setScale(Context ctx, float v) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        float c = RangesKt.coerceIn(v, 0.8f, 1.3f);
        _scale.setValue(Float.valueOf(c));
        OmegaFontState.INSTANCE.setScale$app_githubDebug(c);
        ctx.getApplicationContext().getSharedPreferences(PREFS, 0).edit().putFloat("scale", c).putInt("scale_v", 2).apply();
    }

    public final void delete(Context ctx, OmegaUiFont f) {
        Map<OmegaUiFont, Status> value;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(f, "f");
        if (_selected.getValue() == f) {
            apply(ctx, OmegaUiFont.SYSTEM);
        }
        Iterable iterableEmptyList = (List) OmegaFontsKt.fontSpecs.get(f);
        if (iterableEmptyList == null) {
            iterableEmptyList = CollectionsKt.emptyList();
        }
        Iterable $this$forEach$iv = iterableEmptyList;
        for (Object element$iv : $this$forEach$iv) {
            FontFileSpec it = (FontFileSpec) element$iv;
            new File(INSTANCE.dir(ctx), it.getFile()).delete();
        }
        MutableStateFlow<Map<OmegaUiFont, Status>> mutableStateFlow = _status;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, MapsKt.plus(value, TuplesKt.to(f, Status.Missing.INSTANCE))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setStatus(OmegaUiFont f, Status s) {
        Map<OmegaUiFont, Status> value;
        MutableStateFlow<Map<OmegaUiFont, Status>> mutableStateFlow = _status;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, MapsKt.plus(value, TuplesKt.to(f, s))));
    }

    /* JADX INFO: renamed from: com.omegabot.ui.OmegaFonts$download$2, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaFonts.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.ui.OmegaFonts$download$2", f = "OmegaFonts.kt", i = {}, l = {241}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ Context $ctx;
        final /* synthetic */ OmegaUiFont $f;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(OmegaUiFont omegaUiFont, Context context, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$f = omegaUiFont;
            this.$ctx = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$f, this.$ctx, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:57:0x0178  */
        /* JADX WARN: Code duplicated, block: B:61:0x0187  */
        /* JADX WARN: Code duplicated, block: B:63:0x018d  */
        /* JADX WARN: Code duplicated, block: B:66:0x0198  */
        /* JADX WARN: Code duplicated, block: B:87:0x01be A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:89:0x01e6 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:91:0x0176 A[SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object $result2;
            CoroutineScope $this$withContext;
            String lastErr;
            Object objM13175constructorimpl;
            String host;
            Object r;
            Throwable thM13178exceptionOrNullimpl;
            Object r2;
            String simpleName;
            Class<?> cls;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Object $result3 = $result;
                    CoroutineScope $this$withContext2 = (CoroutineScope) this.L$0;
                    List<FontFileSpec> specs = (List) OmegaFontsKt.fontSpecs.get(this.$f);
                    if (specs == null || (((Map) OmegaFonts._status.getValue()).get(this.$f) instanceof Status.Downloading)) {
                        return null;
                    }
                    OmegaFonts.INSTANCE.setStatus(this.$f, new Status.Downloading(0.0f, "准备下载"));
                    final int total = specs.size();
                    int i = 0;
                    for (FontFileSpec sp : specs) {
                        final int i2 = i;
                        int i3 = 1 + i;
                        File out = new File(OmegaFonts.INSTANCE.dir(this.$ctx), sp.getFile());
                        if (!out.isFile() || out.length() <= 100000) {
                            boolean ok = false;
                            Iterator<String> it = sp.getSource().getUrls().iterator();
                            String lastErr2 = "没有可用的下载地址";
                            while (true) {
                                if (!it.hasNext()) {
                                    $result2 = $result3;
                                    $this$withContext = $this$withContext2;
                                    lastErr = lastErr2;
                                } else {
                                    String url = it.next();
                                    try {
                                        Result.Companion companion = Result.INSTANCE;
                                        objM13175constructorimpl = Result.m13175constructorimpl(new URL(url).getHost());
                                    } catch (Throwable th) {
                                        Result.Companion companion2 = Result.INSTANCE;
                                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                    }
                                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                        objM13175constructorimpl = url;
                                    }
                                    final String host2 = (String) objM13175constructorimpl;
                                    $result2 = $result3;
                                    $this$withContext = $this$withContext2;
                                    File part = new File(out.getParentFile(), out.getName() + ".part");
                                    final OmegaUiFont omegaUiFont = this.$f;
                                    try {
                                        Result.Companion companion3 = Result.INSTANCE;
                                        Function1 onProg = new Function1() { // from class: com.omegabot.ui.OmegaFonts$download$2$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return OmegaFonts.AnonymousClass2.invokeSuspend$lambda$2$lambda$1(omegaUiFont, i2, total, host2, ((Float) obj).floatValue());
                                            }
                                        };
                                        if (sp.getSource().getZipEntry() != null) {
                                            try {
                                                OmegaFonts.INSTANCE.fetchZipEntry(url, sp.getSource().getZipEntry(), part, onProg);
                                                break;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                host = host2;
                                                lastErr = lastErr2;
                                                Result.Companion companion4 = Result.INSTANCE;
                                                r = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                                if (Result.m13182isSuccessimpl(r)) {
                                                    part.delete();
                                                    thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(r);
                                                    if (thM13178exceptionOrNullimpl != null) {
                                                        r2 = Result.m13178exceptionOrNullimpl(r);
                                                        if (r2 != null) {
                                                            simpleName = null;
                                                        } else {
                                                            simpleName = null;
                                                        }
                                                    } else {
                                                        r2 = Result.m13178exceptionOrNullimpl(r);
                                                        if (r2 != null) {
                                                            simpleName = null;
                                                        } else {
                                                            simpleName = null;
                                                        }
                                                    }
                                                    lastErr2 = host + "：" + simpleName;
                                                    $result3 = $result2;
                                                    $this$withContext2 = $this$withContext;
                                                } else {
                                                    ok = true;
                                                    if (ok) {
                                                        $result3 = $result2;
                                                        i = i3;
                                                        $this$withContext2 = $this$withContext;
                                                    } else {
                                                        String msg = "下载失败（" + lastErr + "）";
                                                        OmegaFonts.INSTANCE.setStatus(this.$f, new Status.Failed(msg));
                                                        return msg;
                                                    }
                                                }
                                            }
                                        } else {
                                            OmegaFonts.INSTANCE.fetchPlain(url, part, onProg);
                                        }
                                        OmegaFonts.INSTANCE.verifyFont(part);
                                        if (part.renameTo(out)) {
                                            host = host2;
                                            lastErr = lastErr2;
                                        } else {
                                            host = host2;
                                            lastErr = lastErr2;
                                            try {
                                                FilesKt.copyTo$default(part, out, true, 0, 4, null);
                                                part.delete();
                                            } catch (Throwable th3) {
                                                th = th3;
                                                Result.Companion companion5 = Result.INSTANCE;
                                                r = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                            }
                                        }
                                        r = Result.m13175constructorimpl(Unit.INSTANCE);
                                    } catch (Throwable th4) {
                                        th = th4;
                                        host = host2;
                                        lastErr = lastErr2;
                                    }
                                    if (Result.m13182isSuccessimpl(r)) {
                                        part.delete();
                                        thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(r);
                                        if (thM13178exceptionOrNullimpl != null || (simpleName = thM13178exceptionOrNullimpl.getMessage()) == null) {
                                            r2 = Result.m13178exceptionOrNullimpl(r);
                                            if (r2 != null || (cls = r2.getClass()) == null) {
                                                simpleName = null;
                                            } else {
                                                simpleName = cls.getSimpleName();
                                            }
                                        }
                                        lastErr2 = host + "：" + simpleName;
                                        $result3 = $result2;
                                        $this$withContext2 = $this$withContext;
                                    } else {
                                        ok = true;
                                    }
                                }
                                break;
                            }
                            if (ok) {
                                String msg2 = "下载失败（" + lastErr + "）";
                                OmegaFonts.INSTANCE.setStatus(this.$f, new Status.Failed(msg2));
                                return msg2;
                            }
                        } else {
                            $result2 = $result3;
                            $this$withContext = $this$withContext2;
                        }
                        $result3 = $result2;
                        i = i3;
                        $this$withContext2 = $this$withContext;
                    }
                    OmegaFonts.INSTANCE.setStatus(this.$f, Status.Ready.INSTANCE);
                    this.label = 1;
                    if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass1(this.$ctx, this.$f, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return null;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return null;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2$lambda$1(OmegaUiFont $f, int $i, int $total, String $host, float p) {
            OmegaFonts.INSTANCE.setStatus($f, new Status.Downloading(($i + p) / $total, ($i + 1) + "/" + $total + ScheduledTaskDetailModel.CARD_SEPARATOR + $host));
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.omegabot.ui.OmegaFonts$download$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: OmegaFonts.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.omegabot.ui.OmegaFonts$download$2$1", f = "OmegaFonts.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Context $ctx;
            final /* synthetic */ OmegaUiFont $f;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(Context context, OmegaUiFont omegaUiFont, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$ctx = context;
                this.$f = omegaUiFont;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$ctx, this.$f, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        OmegaFonts.INSTANCE.apply(this.$ctx, this.$f);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    public final Object download(Context ctx, OmegaUiFont f, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(f, ctx, null), continuation);
    }

    static /* synthetic */ HttpURLConnection open$default(OmegaFonts omegaFonts, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return omegaFonts.open(str, str2);
    }

    private final HttpURLConnection open(String url, String range) throws IOException {
        URLConnection uRLConnectionOpenConnection = new URL(url).openConnection();
        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection c = (HttpURLConnection) uRLConnectionOpenConnection;
        c.setConnectTimeout(PastedTextBufferKt.PASTE_AS_FILE_THRESHOLD);
        c.setReadTimeout(30000);
        c.setInstanceFollowRedirects(true);
        c.setRequestProperty(HttpHeaders.USER_AGENT, "Mozilla/5.0 (Linux; Android) OmegaBot");
        if (range != null) {
            c.setRequestProperty(HttpHeaders.RANGE, "bytes=" + range);
        }
        return c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchPlain(String url, File out, Function1<? super Float, Unit> onProgress) throws Throwable {
        Throwable th;
        HttpURLConnection c = open$default(this, url, null, 2, null);
        try {
            int responseCode = c.getResponseCode();
            try {
                if (!(200 <= responseCode && responseCode < 300)) {
                    throw new IllegalStateException(("HTTP " + c.getResponseCode()).toString());
                }
                long len = c.getContentLengthLong();
                long done = 0;
                InputStream inputStream = c.getInputStream();
                try {
                    InputStream inp = inputStream;
                    try {
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(out);
                            try {
                                FileOutputStream o = fileOutputStream;
                                byte[] buf = new byte[65536];
                                while (true) {
                                    int n = inp.read(buf);
                                    if (n < 0) {
                                        break;
                                    }
                                    o.write(buf, 0, n);
                                    done += (long) n;
                                    if (len > 0) {
                                        try {
                                            onProgress.invoke(Float.valueOf(RangesKt.coerceIn(done / len, 0.0f, 1.0f)));
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    }
                                    o = o;
                                    th = th2;
                                    Throwable th3 = th;
                                    try {
                                        throw th3;
                                    } catch (Throwable th4) {
                                        CloseableKt.closeFinally(fileOutputStream, th3);
                                        throw th4;
                                    }
                                }
                                Unit unit = Unit.INSTANCE;
                                CloseableKt.closeFinally(fileOutputStream, null);
                                Unit unit2 = Unit.INSTANCE;
                                CloseableKt.closeFinally(inputStream, null);
                                if (len > 0 && done != len) {
                                    throw new IllegalStateException(("连接中断（" + done + "/" + len + "）").toString());
                                }
                                c.disconnect();
                            } catch (Throwable th5) {
                                th = th5;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            th = th;
                            try {
                                throw th;
                            } catch (Throwable th7) {
                                CloseableKt.closeFinally(inputStream, th);
                                throw th7;
                            }
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th9) {
                    th = th9;
                }
            } catch (Throwable th10) {
                th = th10;
                c.disconnect();
                throw th;
            }
        } catch (Throwable th11) {
            th = th11;
        }
    }

    private final byte[] rangeBytes(String url, String range) throws IOException {
        HttpURLConnection c = open(url, range);
        try {
            if (c.getResponseCode() != 206) {
                throw new IllegalStateException(("服务器不支持分段下载（HTTP " + c.getResponseCode() + "）").toString());
            }
            InputStream inputStream = c.getInputStream();
            try {
                InputStream it = inputStream;
                Intrinsics.checkNotNull(it);
                byte[] bytes = ByteStreamsKt.readBytes(it);
                CloseableKt.closeFinally(inputStream, null);
                c.disconnect();
                return bytes;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(inputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            c.disconnect();
            throw th3;
        }
    }

    private final int u16(byte[] b, int o) {
        return (b[o] & 255) | ((b[o + 1] & 255) << 8);
    }

    private final long u32(byte[] b, int o) {
        return ((long) u16(b, o)) | (((long) u16(b, o + 2)) << 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchZipEntry(String url, String entrySuffix, File out, Function1<? super Float, Unit> onProgress) throws Throwable {
        Throwable th;
        Throwable th2;
        Throwable th3;
        int method;
        byte[] tail = rangeBytes(url, "-65536");
        int i = tail.length - 22;
        while (true) {
            if (-1 >= i) {
                i = -1;
                break;
            } else if (tail[i] == 80 && tail[i + 1] == 75 && tail[i + 2] == 5 && tail[i + 3] == 6) {
                break;
            } else {
                i--;
            }
        }
        if (i < 0) {
            throw new IllegalStateException("压缩包目录未找到".toString());
        }
        long cdSize = u32(tail, i + 12);
        long cdOff = u32(tail, i + 16);
        byte[] cd = rangeBytes(url, cdOff + "-" + ((cdOff + cdSize) - 1));
        Triple found = null;
        int p = 0;
        while (true) {
            if (p + 46 <= cd.length && u32(cd, p) == 33639248) {
                int method2 = u16(cd, p + 10);
                long comp = u32(cd, p + 20);
                int nl = u16(cd, p + 28);
                int el = u16(cd, p + 30);
                byte[] tail2 = tail;
                int cl = u16(cd, p + 32);
                int e = i;
                int e2 = p + 42;
                long lo = u32(cd, e2);
                long cdSize2 = cdSize;
                String name = new String(cd, p + 46, nl, Charsets.UTF_8);
                long cdOff2 = cdOff;
                if (!StringsKt.startsWith$default(name, "__MACOSX", false, 2, (Object) null) && StringsKt.endsWith$default(name, entrySuffix, false, 2, (Object) null)) {
                    found = new Triple(Long.valueOf(lo), Long.valueOf(comp), Integer.valueOf(method2));
                    break;
                }
                p += nl + 46 + el + cl;
                tail = tail2;
                i = e;
                cdSize = cdSize2;
                cdOff = cdOff2;
            } else {
                break;
            }
        }
        if (found == null) {
            throw new IllegalStateException(("压缩包里没有 " + entrySuffix).toString());
        }
        long lo2 = ((Number) found.component1()).longValue();
        long comp2 = ((Number) found.component2()).longValue();
        int method3 = ((Number) found.component3()).intValue();
        byte[] head = rangeBytes(url, lo2 + "-" + (((long) 29) + lo2));
        long dataStart = ((long) 30) + lo2 + ((long) u16(head, 26)) + ((long) u16(head, 28));
        HttpURLConnection c = open(url, dataStart + "-" + ((dataStart + comp2) - 1));
        try {
            String str = "）";
            try {
                if (c.getResponseCode() != 206) {
                    throw new IllegalStateException(("服务器不支持分段下载（HTTP " + c.getResponseCode() + "）").toString());
                }
                Inflater inf = new Inflater(true);
                InputStream inputStream = c.getInputStream();
                try {
                    InputStream inp = inputStream;
                    try {
                        RandomAccessFile randomAccessFile = new RandomAccessFile(out, "rw");
                        try {
                            RandomAccessFile raf = randomAccessFile;
                            try {
                                raf.setLength(0L);
                                byte[] buf = new byte[65536];
                                byte[] ob = new byte[131072];
                                long read = 0;
                                while (true) {
                                    InputStream inp2 = inp;
                                    try {
                                        int n = inp2.read(buf);
                                        inp = inp2;
                                        try {
                                            if (n >= 0) {
                                                String str2 = str;
                                                int p2 = p;
                                                read += (long) n;
                                                if (method3 == 0) {
                                                    try {
                                                        raf.write(buf, 0, n);
                                                        method = method3;
                                                        try {
                                                            try {
                                                                onProgress.invoke(Float.valueOf(RangesKt.coerceIn(read / comp2, 0.0f, 1.0f)));
                                                                p = p2;
                                                                str = str2;
                                                                method3 = method;
                                                            } catch (Throwable th4) {
                                                                th3 = th4;
                                                            }
                                                        } catch (Throwable th5) {
                                                            th3 = th5;
                                                        }
                                                    } catch (Throwable th6) {
                                                        th2 = th6;
                                                    }
                                                } else {
                                                    try {
                                                        inf.setInput(buf, 0, n);
                                                        while (!inf.needsInput()) {
                                                            try {
                                                                if (inf.finished()) {
                                                                    break;
                                                                }
                                                                int k = inf.inflate(ob);
                                                                if (k == 0 && inf.needsDictionary()) {
                                                                    throw new IllegalStateException("压缩格式不支持".toString());
                                                                }
                                                                raf.write(ob, 0, k);
                                                                method3 = method3;
                                                            } catch (Throwable th7) {
                                                                th = th7;
                                                                th2 = th;
                                                                throw th2;
                                                            }
                                                            th3 = th5;
                                                            th2 = th3;
                                                            throw th2;
                                                        }
                                                        method = method3;
                                                        onProgress.invoke(Float.valueOf(RangesKt.coerceIn(read / comp2, 0.0f, 1.0f)));
                                                        p = p2;
                                                        str = str2;
                                                        method3 = method;
                                                    } catch (Throwable th8) {
                                                        th = th8;
                                                    }
                                                }
                                                try {
                                                    throw th;
                                                } catch (Throwable th9) {
                                                    CloseableKt.closeFinally(inputStream, th);
                                                    throw th9;
                                                }
                                            }
                                            String str3 = str;
                                            Unit unit = Unit.INSTANCE;
                                            try {
                                                CloseableKt.closeFinally(randomAccessFile, null);
                                                Unit unit2 = Unit.INSTANCE;
                                                CloseableKt.closeFinally(inputStream, null);
                                                inf.end();
                                                if (read != comp2) {
                                                    throw new IllegalStateException(("连接中断（" + read + "/" + comp2 + str3).toString());
                                                }
                                                c.disconnect();
                                                return;
                                            } catch (Throwable th10) {
                                                th = th10;
                                            }
                                            throw th2;
                                        } catch (Throwable th11) {
                                            try {
                                                CloseableKt.closeFinally(randomAccessFile, th2);
                                                throw th11;
                                            } catch (Throwable th12) {
                                                th = th12;
                                            }
                                        }
                                        th3 = th4;
                                        th2 = th3;
                                    } catch (Throwable th13) {
                                        th2 = th13;
                                    }
                                }
                            } catch (Throwable th14) {
                                th2 = th14;
                            }
                        } catch (Throwable th15) {
                            th2 = th15;
                        }
                    } catch (Throwable th16) {
                        th = th16;
                    }
                } catch (Throwable th17) {
                    th = th17;
                }
            } catch (Throwable th18) {
                th = th18;
                c.disconnect();
                throw th;
            }
        } catch (Throwable th19) {
            th = th19;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void verifyFont(File f) {
        Object objM13175constructorimpl;
        if (f.length() < 100000) {
            throw new IllegalStateException(("文件太小（" + f.length() + " B）").toString());
        }
        FileInputStream fileInputStream = new FileInputStream(f);
        try {
            FileInputStream it = fileInputStream;
            byte[] b = new byte[4];
            it.read(b);
            CloseableKt.closeFinally(fileInputStream, null);
            boolean ok = (b[0] == 0 && b[1] == 1 && b[2] == 0 && b[3] == 0) || SetsKt.setOf((Object[]) new String[]{"OTTO", "true", "ttcf"}).contains(new String(b, Charsets.US_ASCII));
            if (!ok) {
                throw new IllegalStateException("不是有效的字体文件".toString());
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                OmegaFonts omegaFonts = this;
                objM13175constructorimpl = Result.m13175constructorimpl(Typeface.createFromFile(f));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
                throw new IllegalStateException("系统无法加载这个字体".toString());
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                CloseableKt.closeFinally(fileInputStream, th2);
                throw th3;
            }
        }
    }
}
