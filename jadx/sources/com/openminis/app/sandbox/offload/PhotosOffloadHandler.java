package com.openminis.app.sandbox.offload;

import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import androidx.autofill.HintConstants;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import coil.util.Utils;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.core.uistate.PageDialog;
import com.mibot.core.uistate.SystemActionResult;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.data.session.SessionStorage;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.offload.OffloadPermissionManager;
import com.openminis.app.sandbox.NativeOffloadHandler;
import com.openminis.app.sandbox.NativeOffloadRequest;
import com.openminis.app.sandbox.NativeOffloadResult;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import org.apache.commons.compress.java.util.jar.Pack200;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PhotosOffloadHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\t\b\u0007\u0018\u0000 D2\u00020\u0001:\u0001DB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0002JA\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002¢\u0006\u0002\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010 \u001a\u00020\u0014H\u0002J\u0012\u0010!\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\"\u001a\u00020\u001fH\u0002J\u0012\u0010#\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010$\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010%\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u001a\u0010&\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010'\u001a\u0004\u0018\u00010\u0014H\u0002J\u0018\u0010(\u001a\u00020\u00162\u0006\u0010)\u001a\u00020\u00122\u0006\u0010*\u001a\u00020+H\u0002J \u0010,\u001a\u00020\u00162\u0006\u0010)\u001a\u00020\u00122\u0006\u0010*\u001a\u00020+2\u0006\u0010-\u001a\u00020\u0019H\u0002J\u0010\u0010.\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010/\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u00100\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u00101\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0002J \u00102\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0016032\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0017\u00104\u001a\u0004\u0018\u00010\u00162\u0006\u00105\u001a\u00020\u0014H\u0002¢\u0006\u0002\u00106J\u0010\u00107\u001a\u00020\u00142\u0006\u00108\u001a\u00020\u0016H\u0002J\b\u00109\u001a\u00020\u0014H\u0002J(\u0010:\u001a\u00020\u00142\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020<2\u0006\u0010>\u001a\u00020<2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J(\u0010?\u001a\u00020<2\u0006\u0010@\u001a\u00020<2\u0006\u0010A\u001a\u00020<2\u0006\u0010B\u001a\u00020<2\u0006\u0010C\u001a\u00020<H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/openminis/app/sandbox/offload/PhotosOffloadHandler;", "Lcom/openminis/app/sandbox/NativeOffloadHandler;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "dateFormat", "Ljava/text/SimpleDateFormat;", "handle", "Lcom/openminis/app/sandbox/NativeOffloadResult;", "request", "Lcom/openminis/app/sandbox/NativeOffloadRequest;", "handleList", "args", "Lcom/openminis/app/sandbox/offload/OffloadArgs;", "queryMedia", "", "uri", "Landroid/net/Uri;", "kind", "", "startMs", "", "endMs", "max", "", "sink", "Lorg/json/JSONArray;", "(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;ILorg/json/JSONArray;)V", "handleNear", "hasMediaPermission", "", "permissionHint", "ensureMediaPermission", "hasMediaLocationPermission", "ensureMediaLocationPermission", "handleAlbums", "handleAlbum", "handleExport", "sessionId", "copyStream", "src", "dst", "Ljava/io/File;", "copyResized", "maxEdge", "handleImport", "handleCreateAlbum", "handleFavorite", "handleDelete", "resolveDateRange", "Lkotlin/Pair;", "parseDate", "s", "(Ljava/lang/String;)Ljava/lang/Long;", "formatIso", "ms", "photoStats", "nearPhotos", "lat", "", "lon", "radiusKm", "haversine", "lat1", "lon1", "lat2", "lon2", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhotosOffloadHandler implements NativeOffloadHandler {
    private static final String HELP = "android-photos — query and manage device photos & videos\n                              (mirrors apple-photos)\n\nUsage:\n  android-photos list [--type photo|video|all]\n                      [--start ISO --end ISO | --days N] [--limit N]\n  android-photos stats\n  android-photos near --lat L --lon N [--radius KM] [--limit N]\n                      (legacy: near <lat> <lon>)\n  android-photos albums [--type user|smart|all]\n  android-photos album --id <bucket_id> | --name <bucket_name> [--limit N]\n  android-photos export --id <asset_id> [--size thumb|medium|original]\n  android-photos import <file> [--album-name <name>]          (alias: save)\n                       (--path <file> also accepted)\n  android-photos create-album --name <name>\n  android-photos favorite --id <asset_id>                     (Android 11+)\n  android-photos delete --ids <id1,id2,...> --confirm\n\nAliases for backwards compatibility:\n  --max ↔ --limit\n  --lng ↔ --lon\n  positional `near <lat> <lon>` (flag form preferred)\n\nAndroid edge cases vs apple-photos:\n  - No native smart-album concept. `albums --type smart` returns empty\n    with a structured note. `--type user` and `--type all` are equivalent.\n  - No \"create empty album\" API. `create-album` returns an instructional\n    note pointing at `import --album-name <name>`.\n  - On Android 11+ modifying or deleting another app's media triggers\n    RecoverableSecurityException. Surfaced as `error: write_denied`\n    since the CLI sandbox can't show the system consent dialog.\n  - Export writes into the calling chat's offloads dir and returns\n    `linux_path` (/var/minis/offloads/...) and `minis_url`\n    (minis://offloads/...) alongside `host_path`, matching iOS. Outside a\n    chat (interactive terminal) there is no session dir, so only\n    `host_path` is returned and the note says it is not reachable from\n    the Linux sandbox.\n\nErrors return JSON: {\"error\":\"...\",\"message\":\"...\"}.\n";
    private static final String TAG = "PhotosOffload";
    private final Context context;
    private final SimpleDateFormat dateFormat;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: PhotosOffloadHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OffloadPermissionManager.AndroidPermissionResult.values().length];
            try {
                iArr[OffloadPermissionManager.AndroidPermissionResult.GRANTED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[OffloadPermissionManager.AndroidPermissionResult.DENIED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[OffloadPermissionManager.AndroidPermissionResult.TIMEOUT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PhotosOffloadHandler(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.openminis.app.sandbox.NativeOffloadHandler
    public NativeOffloadResult handle(NativeOffloadRequest request) throws JSONException {
        String strTake;
        Intrinsics.checkNotNullParameter(request, "request");
        OffloadArgs args = new OffloadArgs(CollectionsKt.drop(request.getArgv(), 1), SetsKt.setOf(PageDialog.CONFIRM));
        if (args.hasFlag("h", "help") || args.getPositional().isEmpty()) {
            return new NativeOffloadResult(args.getPositional().isEmpty() ? 2 : 0, HELP);
        }
        NativeOffloadResult it = OffloadGate.INSTANCE.enforce("photos", "android-photos", args, request);
        if (it != null) {
            return it;
        }
        NativeOffloadResult it2 = ensureMediaPermission(args);
        if (it2 != null) {
            return it2;
        }
        try {
            String sub = args.getPositional().get(0);
            switch (sub.hashCode()) {
                case -1415163932:
                    return !sub.equals("albums") ? new NativeOffloadResult(2, "android-photos: unknown subcommand '" + sub + "'\nandroid-photos — query and manage device photos & videos\n                              (mirrors apple-photos)\n\nUsage:\n  android-photos list [--type photo|video|all]\n                      [--start ISO --end ISO | --days N] [--limit N]\n  android-photos stats\n  android-photos near --lat L --lon N [--radius KM] [--limit N]\n                      (legacy: near <lat> <lon>)\n  android-photos albums [--type user|smart|all]\n  android-photos album --id <bucket_id> | --name <bucket_name> [--limit N]\n  android-photos export --id <asset_id> [--size thumb|medium|original]\n  android-photos import <file> [--album-name <name>]          (alias: save)\n                       (--path <file> also accepted)\n  android-photos create-album --name <name>\n  android-photos favorite --id <asset_id>                     (Android 11+)\n  android-photos delete --ids <id1,id2,...> --confirm\n\nAliases for backwards compatibility:\n  --max ↔ --limit\n  --lng ↔ --lon\n  positional `near <lat> <lon>` (flag form preferred)\n\nAndroid edge cases vs apple-photos:\n  - No native smart-album concept. `albums --type smart` returns empty\n    with a structured note. `--type user` and `--type all` are equivalent.\n  - No \"create empty album\" API. `create-album` returns an instructional\n    note pointing at `import --album-name <name>`.\n  - On Android 11+ modifying or deleting another app's media triggers\n    RecoverableSecurityException. Surfaced as `error: write_denied`\n    since the CLI sandbox can't show the system consent dialog.\n  - Export writes into the calling chat's offloads dir and returns\n    `linux_path` (/var/minis/offloads/...) and `minis_url`\n    (minis://offloads/...) alongside `host_path`, matching iOS. Outside a\n    chat (interactive terminal) there is no session dir, so only\n    `host_path` is returned and the note says it is not reachable from\n    the Linux sandbox.\n\nErrors return JSON: {\"error\":\"...\",\"message\":\"...\"}.\n") : handleAlbums(args);
                case -1335458389:
                    if (sub.equals("delete")) {
                        return handleDelete(args);
                    }
                case -1289153612:
                    if (sub.equals("export")) {
                        OffloadCallerSession.Caller caller = OffloadCallerSession.resolve$default(OffloadCallerSession.INSTANCE, request.getSessionId(), null, 2, null);
                        AppLogger appLogger = AppLogger.INSTANCE;
                        String sid = caller.getSid();
                        if (sid == null || (strTake = StringsKt.take(sid, 8)) == null) {
                            strTake = "nil";
                        }
                        appLogger.info(TAG, "export caller=" + strTake + " via=" + caller.getSource());
                        return handleExport(args, caller.getSid());
                    }
                case -1184795739:
                    if (!sub.equals("import")) {
                    }
                    return handleImport(args);
                case 3322014:
                    if (sub.equals("list")) {
                        return handleList(args);
                    }
                case 3377192:
                    if (sub.equals("near")) {
                        return handleNear(args);
                    }
                case 3522941:
                    if (!sub.equals("save")) {
                    }
                    return handleImport(args);
                case 92896879:
                    if (sub.equals("album")) {
                        return handleAlbum(args);
                    }
                case 109757599:
                    if (sub.equals("stats")) {
                        return new NativeOffloadResult(0, OffloadOutput.INSTANCE.formatBody(photoStats(), args) + StringUtils.LF);
                    }
                case 430147166:
                    if (sub.equals("create-album")) {
                        return handleCreateAlbum(args);
                    }
                case 1050790300:
                    if (sub.equals("favorite")) {
                        return handleFavorite(args);
                    }
                default:
            }
        } catch (SecurityException e) {
            AppLogger.INSTANCE.warning(TAG, "SecurityException: " + e.getMessage());
            String body = new JSONObject().put("error", "mediastore_blocked").put("message", "Media access refused by the system. " + permissionHint() + ". Underlying: " + e.getMessage()).toString();
            Intrinsics.checkNotNullExpressionValue(body, "toString(...)");
            return new NativeOffloadResult(77, OffloadOutput.INSTANCE.formatBody(body, args) + StringUtils.LF);
        } catch (Throwable e2) {
            AppLogger.INSTANCE.warning(TAG, "uncaught: " + e2.getMessage());
            JSONObject jSONObjectPut = new JSONObject().put("error", "mediastore_error");
            String message = e2.getMessage();
            if (message == null) {
                message = "MediaStore query failed";
            }
            String body2 = jSONObjectPut.put("message", message).toString();
            Intrinsics.checkNotNullExpressionValue(body2, "toString(...)");
            return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody(body2, args) + StringUtils.LF);
        }
    }

    private final NativeOffloadResult handleList(OffloadArgs args) throws JSONException {
        String iso;
        Integer num = args.getInt("limit");
        int limit = RangesKt.coerceIn((num == null && (num = args.getInt("max")) == null) ? 20 : num.intValue(), 1, 100);
        String str = args.get(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
        if (str == null) {
            str = "all";
        }
        String type = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(type, "toLowerCase(...)");
        if (!SetsKt.setOf((Object[]) new String[]{"photo", "video", "all"}).contains(type)) {
            return new NativeOffloadResult(2, "android-photos list: --type must be photo|video|all\n");
        }
        Pair<Long, Long> pairResolveDateRange = resolveDateRange(args);
        Long startMs = pairResolveDateRange.component1();
        Long endMs = pairResolveDateRange.component2();
        AppLogger appLogger = AppLogger.INSTANCE;
        String iso2 = null;
        if (startMs != null) {
            long it = startMs.longValue();
            iso = formatIso(it);
        } else {
            iso = null;
        }
        if (endMs != null) {
            long it2 = endMs.longValue();
            iso2 = formatIso(it2);
        }
        appLogger.info(TAG, "list: type=" + type + " limit=" + limit + " range=" + iso + ".." + iso2);
        JSONArray arr = new JSONArray();
        if (Intrinsics.areEqual(type, "photo") || Intrinsics.areEqual(type, "all")) {
            Uri EXTERNAL_CONTENT_URI = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            Intrinsics.checkNotNullExpressionValue(EXTERNAL_CONTENT_URI, "EXTERNAL_CONTENT_URI");
            queryMedia(EXTERNAL_CONTENT_URI, "photo", startMs, endMs, limit - arr.length(), arr);
        }
        if (Intrinsics.areEqual(type, "video") || Intrinsics.areEqual(type, "all")) {
            Uri EXTERNAL_CONTENT_URI2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
            Intrinsics.checkNotNullExpressionValue(EXTERNAL_CONTENT_URI2, "EXTERNAL_CONTENT_URI");
            queryMedia(EXTERNAL_CONTENT_URI2, "video", startMs, endMs, limit - r6.length(), r6);
        }
        JSONObject data = new JSONObject().put(SessionStorage.MEDIA_DIR, arr).put("count", arr.length()).put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, type);
        if (startMs != null) {
            data.put("range_start", formatIso(startMs.longValue()));
        }
        if (endMs != null) {
            data.put("range_end", formatIso(endMs.longValue()));
        }
        OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
        String string = data.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new NativeOffloadResult(0, offloadOutput.formatBody(string, args) + StringUtils.LF);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 6 */
    private final void queryMedia(Uri uri, String kind, Long startMs, Long endMs, int max, JSONArray sink) {
        String[] strArr;
        Throwable th;
        Throwable th2;
        int i = max;
        if (i <= 0) {
            return;
        }
        int i2 = 0;
        String[] projection = {"_id", "_display_name", "datetaken", "width", "height", "_size", "mime_type", "bucket_id", "bucket_display_name"};
        List selectionParts = new ArrayList();
        List selectionArgs = new ArrayList();
        if (startMs != null) {
            selectionParts.add("datetaken >= ?");
            selectionArgs.add(startMs.toString());
        }
        if (endMs != null) {
            selectionParts.add("datetaken <= ?");
            selectionArgs.add(endMs.toString());
        }
        String selection = selectionParts.isEmpty() ? null : CollectionsKt.joinToString$default(selectionParts, " AND ", null, null, 0, null, null, 62, null);
        if (selectionArgs.isEmpty()) {
            strArr = null;
        } else {
            List $this$toTypedArray$iv = selectionArgs;
            strArr = (String[]) $this$toTypedArray$iv.toArray(new String[0]);
        }
        String[] selArgs = strArr;
        String str = "mime_type";
        String str2 = "bucket_id";
        Cursor cursorQuery = this.context.getContentResolver().query(uri, projection, selection, selArgs, "datetaken DESC");
        if (cursorQuery == null) {
            return;
        }
        Cursor cursor = cursorQuery;
        try {
            Cursor c = cursor;
            int i3 = 0;
            int n = 0;
            while (c.moveToNext() && n < i) {
                JSONObject jSONObjectPut = new JSONObject().put("id", c.getLong(i2));
                String string = c.getString(1);
                if (string == null) {
                    string = "";
                }
                try {
                    JSONObject p = jSONObjectPut.put(HintConstants.AUTOFILL_HINT_NAME, string).put("media_type", kind);
                    long dt = c.getLong(2);
                    if (dt > 0) {
                        try {
                            try {
                                p.put("date", this.dateFormat.format(new Date(dt))).put("date_iso", formatIso(dt));
                            } catch (Throwable th3) {
                                th = th3;
                                try {
                                    throw th;
                                } catch (Throwable th4) {
                                    CloseableKt.closeFinally(cursor, th);
                                    throw th4;
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    }
                    try {
                        String[] selArgs2 = selArgs;
                        int i4 = i3;
                        try {
                            JSONObject jSONObjectPut2 = p.put("width", c.getInt(3)).put("height", c.getInt(4)).put("size_bytes", c.getLong(5));
                            String string2 = c.getString(6);
                            if (string2 == null) {
                                string2 = "";
                            }
                            String str3 = str;
                            String str4 = str2;
                            JSONObject jSONObjectPut3 = jSONObjectPut2.put(str3, string2).put(str4, c.getLong(7));
                            String string3 = c.getString(8);
                            jSONObjectPut3.put("bucket_name", string3 == null ? "" : string3);
                            try {
                                sink.put(p);
                                n++;
                                i = max;
                                str2 = str4;
                                str = str3;
                                selArgs = selArgs2;
                                projection = projection;
                                selection = selection;
                                i3 = i4;
                                i2 = 0;
                            } catch (Throwable th6) {
                                th2 = th6;
                                th = th2;
                                throw th;
                            }
                        } catch (Throwable th7) {
                            th2 = th7;
                            th = th2;
                            throw th;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        throw th;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    th = th;
                    throw th;
                }
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(cursor, null);
        } catch (Throwable th10) {
            th = th10;
        }
    }

    private final NativeOffloadResult handleNear(OffloadArgs args) {
        Double lat = args.getDouble("lat");
        Double lon = null;
        if (lat == null) {
            String str = (String) CollectionsKt.getOrNull(args.getPositional(), 1);
            lat = str != null ? StringsKt.toDoubleOrNull(str) : null;
        }
        Double d = args.getDouble("lon", "lng");
        if (d == null) {
            String str2 = (String) CollectionsKt.getOrNull(args.getPositional(), 2);
            if (str2 != null) {
                lon = StringsKt.toDoubleOrNull(str2);
            }
        } else {
            lon = d;
        }
        if (lat == null || lon == null) {
            return new NativeOffloadResult(2, "android-photos near: --lat <lat> --lon <lon> required (positional <lat> <lon> also accepted)\n");
        }
        NativeOffloadResult it = ensureMediaLocationPermission(args);
        if (it != null) {
            return it;
        }
        Double d2 = args.getDouble("radius");
        double radius = d2 != null ? d2.doubleValue() : 1.0d;
        Integer num = args.getInt("limit");
        int max = RangesKt.coerceIn((num == null && (num = args.getInt("max")) == null) ? 20 : num.intValue(), 1, 100);
        AppLogger.INSTANCE.info(TAG, "near: lat=" + lat + " lon=" + lon + " radius=" + radius + "km max=" + max);
        return new NativeOffloadResult(0, OffloadOutput.INSTANCE.formatBody(nearPhotos(lat.doubleValue(), lon.doubleValue(), radius, max), args) + StringUtils.LF);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean hasMediaPermission() {
        String perm;
        if (Build.VERSION.SDK_INT >= 33) {
            perm = "android.permission.READ_MEDIA_IMAGES";
        } else {
            perm = "android.permission.READ_EXTERNAL_STORAGE";
        }
        if (ContextCompat.checkSelfPermission(this.context, perm) == 0) {
            return true;
        }
        return Build.VERSION.SDK_INT >= 34 && ContextCompat.checkSelfPermission(this.context, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") == 0;
    }

    private final String permissionHint() {
        if (Build.VERSION.SDK_INT >= 33) {
            return "READ_MEDIA_IMAGES (or partial READ_MEDIA_VISUAL_USER_SELECTED on A14+) not granted. Ask the user to grant Photos/Media permission in Android settings.";
        }
        return "READ_EXTERNAL_STORAGE not granted. Ask the user to grant Storage permission in Android settings.";
    }

    private final NativeOffloadResult ensureMediaPermission(OffloadArgs args) {
        List requestList;
        if (hasMediaPermission()) {
            return null;
        }
        AppLogger.INSTANCE.warning(TAG, "media permission not granted — routing through permission flow");
        if (Build.VERSION.SDK_INT >= 33) {
            List $this$ensureMediaPermission_u24lambda_u246 = CollectionsKt.createListBuilder();
            $this$ensureMediaPermission_u24lambda_u246.add("android.permission.READ_MEDIA_IMAGES");
            if (Build.VERSION.SDK_INT >= 34) {
                $this$ensureMediaPermission_u24lambda_u246.add("android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
            }
            requestList = CollectionsKt.build($this$ensureMediaPermission_u24lambda_u246);
        } else {
            requestList = CollectionsKt.listOf("android.permission.READ_EXTERNAL_STORAGE");
        }
        OffloadPermissionManager.AndroidPermissionResult result = (OffloadPermissionManager.AndroidPermissionResult) BuildersKt__BuildersKt.runBlocking$default(null, new PhotosOffloadHandler$ensureMediaPermission$result$1(requestList, this, null), 1, null);
        switch (WhenMappings.$EnumSwitchMapping$0[result.ordinal()]) {
            case 1:
                return null;
            case 2:
                OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
                String string = new JSONObject().put("error", "permission_denied").put("message", "The user declined the photos/media permission.").toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return new NativeOffloadResult(77, offloadOutput.formatBody(string, args) + StringUtils.LF);
            case 3:
                OffloadOutput offloadOutput2 = OffloadOutput.INSTANCE;
                String string2 = new JSONObject().put("error", "timeout").put("message", "Timed out waiting for the user to grant the photos/media permission.").toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                return new NativeOffloadResult(77, offloadOutput2.formatBody(string2, args) + StringUtils.LF);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean hasMediaLocationPermission() {
        return Build.VERSION.SDK_INT < 29 || ContextCompat.checkSelfPermission(this.context, "android.permission.ACCESS_MEDIA_LOCATION") == 0;
    }

    private final NativeOffloadResult ensureMediaLocationPermission(OffloadArgs args) {
        if (hasMediaLocationPermission()) {
            return null;
        }
        AppLogger.INSTANCE.warning(TAG, "ACCESS_MEDIA_LOCATION not granted — routing through permission flow");
        OffloadPermissionManager.AndroidPermissionResult result = (OffloadPermissionManager.AndroidPermissionResult) BuildersKt__BuildersKt.runBlocking$default(null, new PhotosOffloadHandler$ensureMediaLocationPermission$result$1(this, null), 1, null);
        switch (WhenMappings.$EnumSwitchMapping$0[result.ordinal()]) {
            case 1:
                return null;
            case 2:
                OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
                String string = new JSONObject().put("error", "permission_denied").put("message", "The user declined the photo-location permission. Without it, GPS EXIF is redacted and `near` cannot match any photos.").toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return new NativeOffloadResult(77, offloadOutput.formatBody(string, args) + StringUtils.LF);
            case 3:
                OffloadOutput offloadOutput2 = OffloadOutput.INSTANCE;
                String string2 = new JSONObject().put("error", "timeout").put("message", "Timed out waiting for the user to grant the photo-location permission.").toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                return new NativeOffloadResult(77, offloadOutput2.formatBody(string2, args) + StringUtils.LF);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    private final NativeOffloadResult handleAlbums(OffloadArgs args) throws JSONException {
        Set seen;
        Iterable $this$forEach$iv;
        int $i$f$forEach;
        Throwable th;
        char c = 0;
        String str = args.get(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
        if (str == null) {
            str = "all";
        }
        String type = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(type, "toLowerCase(...)");
        int i = 2;
        if (!SetsKt.setOf((Object[]) new String[]{"user", "smart", "all"}).contains(type)) {
            return new NativeOffloadResult(2, "android-photos albums: --type must be user|smart|all\n");
        }
        if (Intrinsics.areEqual(type, "smart")) {
            JSONObject data = new JSONObject().put("albums", new JSONArray()).put("count", 0).put(AppsAfterTask.KEY_NOTE, "MediaStore has no smart-album concept on Android. Use --type user or --type all to list buckets.");
            OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
            String string = data.toString(2);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new NativeOffloadResult(0, offloadOutput.formatBody(string, args) + StringUtils.LF);
        }
        JSONArray items = new JSONArray();
        Set seen2 = new LinkedHashSet();
        Iterable $this$forEach$iv2 = CollectionsKt.listOf((Object[]) new Uri[]{MediaStore.Images.Media.EXTERNAL_CONTENT_URI, MediaStore.Video.Media.EXTERNAL_CONTENT_URI});
        int $i$f$forEach2 = 0;
        for (Object element$iv : $this$forEach$iv2) {
            Uri uri = (Uri) element$iv;
            String[] proj = new String[i];
            proj[c] = "bucket_id";
            proj[1] = "bucket_display_name";
            Cursor cursorQuery = this.context.getContentResolver().query(uri, proj, null, null, null);
            if (cursorQuery != null) {
                Cursor cursor = cursorQuery;
                try {
                    Cursor c2 = cursor;
                    while (c2.moveToNext()) {
                        long bid = c2.getLong(0);
                        Iterable $this$forEach$iv3 = $this$forEach$iv2;
                        $i$f$forEach2 = $i$f$forEach2;
                        if (bid != 0) {
                            try {
                                if (seen2.contains(Long.valueOf(bid))) {
                                    $this$forEach$iv2 = $this$forEach$iv3;
                                } else {
                                    seen2.add(Long.valueOf(bid));
                                    String string2 = c2.getString(1);
                                    if (string2 == null) {
                                        string2 = "";
                                    }
                                    String name = string2;
                                    Cursor c3 = c2;
                                    Set seen3 = seen2;
                                    try {
                                        items.put(new JSONObject().put("id", bid).put(HintConstants.AUTOFILL_HINT_NAME, name).put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "user"));
                                        $this$forEach$iv2 = $this$forEach$iv3;
                                        c2 = c3;
                                        seen2 = seen3;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        try {
                                            throw th;
                                        } catch (Throwable th3) {
                                            CloseableKt.closeFinally(cursor, th);
                                            throw th3;
                                        }
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } else {
                            $this$forEach$iv2 = $this$forEach$iv3;
                        }
                    }
                    seen = seen2;
                    $this$forEach$iv = $this$forEach$iv2;
                    $i$f$forEach = $i$f$forEach2;
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor, null);
                } catch (Throwable th5) {
                    th = th5;
                }
            } else {
                seen = seen2;
                $this$forEach$iv = $this$forEach$iv2;
                $i$f$forEach = $i$f$forEach2;
            }
            $this$forEach$iv2 = $this$forEach$iv;
            $i$f$forEach2 = $i$f$forEach;
            seen2 = seen;
            c = 0;
            i = 2;
        }
        AppLogger.INSTANCE.info(TAG, "albums: type=" + type + " count=" + items.length());
        JSONObject data2 = new JSONObject().put("albums", items).put("count", items.length());
        OffloadOutput offloadOutput2 = OffloadOutput.INSTANCE;
        String string3 = data2.toString(2);
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        return new NativeOffloadResult(0, offloadOutput2.formatBody(string3, args) + StringUtils.LF);
    }

    private final NativeOffloadResult handleAlbum(OffloadArgs args) throws JSONException {
        String selection;
        String[] selArgs;
        int limit;
        String selection2;
        String[] selArgs2;
        JSONArray arr;
        Throwable th;
        char c = 1;
        char c2 = 0;
        Long bucketId = args.getLong("id");
        String bucketName = args.get(HintConstants.AUTOFILL_HINT_NAME);
        char c3 = 2;
        if (bucketId == null && bucketName == null) {
            return new NativeOffloadResult(2, "android-photos album: --id <bucket_id> or --name <bucket_name> is required\n");
        }
        Integer num = args.getInt("limit");
        int limit2 = RangesKt.coerceIn((num == null && (num = args.getInt("max")) == null) ? 50 : num.intValue(), 1, 200);
        JSONArray arr2 = new JSONArray();
        if (bucketId != null) {
            selection = "bucket_id = ?";
            selArgs = new String[]{bucketId.toString()};
        } else {
            selection = "bucket_display_name LIKE ?";
            Intrinsics.checkNotNull(bucketName);
            selArgs = new String[]{"%" + bucketName + "%"};
        }
        Iterable $this$forEach$iv = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "photo"), TuplesKt.to(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, "video")});
        for (Object element$iv : $this$forEach$iv) {
            Pair pair = (Pair) element$iv;
            Uri uri = (Uri) pair.component1();
            String kind = (String) pair.component2();
            if (arr2.length() < limit2) {
                String[] proj = new String[7];
                proj[c2] = "_id";
                proj[c] = "_display_name";
                proj[c3] = "datetaken";
                proj[3] = "_size";
                proj[4] = "mime_type";
                proj[5] = "bucket_id";
                proj[6] = "bucket_display_name";
                String kind2 = kind;
                Cursor cursorQuery = this.context.getContentResolver().query(uri, proj, selection, selArgs, "datetaken DESC");
                if (cursorQuery != null) {
                    Cursor cursor = cursorQuery;
                    try {
                        Cursor c4 = cursor;
                        while (c4.moveToNext()) {
                            try {
                                if (arr2.length() >= limit2) {
                                    break;
                                }
                                int limit3 = limit2;
                                String selection3 = selection;
                                String[] selArgs3 = selArgs;
                                try {
                                    JSONObject jSONObjectPut = new JSONObject().put("id", c4.getLong(0));
                                    String string = c4.getString(1);
                                    if (string == null) {
                                        string = "";
                                    }
                                    JSONObject p = jSONObjectPut.put(HintConstants.AUTOFILL_HINT_NAME, string).put("media_type", kind2);
                                    long dt = c4.getLong(2);
                                    JSONArray arr3 = arr2;
                                    if (dt > 0) {
                                        try {
                                            try {
                                                p.put("date", this.dateFormat.format(new Date(dt))).put("date_iso", formatIso(dt));
                                            } catch (Throwable th2) {
                                                th = th2;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                        }
                                    }
                                    try {
                                        JSONObject jSONObjectPut2 = p.put("size_bytes", c4.getLong(3));
                                        String string2 = c4.getString(4);
                                        if (string2 == null) {
                                            string2 = "";
                                        }
                                        Cursor cursor2 = cursor;
                                        try {
                                            JSONObject jSONObjectPut3 = jSONObjectPut2.put("mime_type", string2).put("bucket_id", c4.getLong(5));
                                            String string3 = c4.getString(6);
                                            jSONObjectPut3.put("bucket_name", string3 == null ? r12 : string3);
                                            arr3.put(p);
                                            arr2 = arr3;
                                            cursor = cursor2;
                                            limit2 = limit3;
                                            selection = selection3;
                                            selArgs = selArgs3;
                                            kind2 = kind2;
                                            proj = proj;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            cursor = cursor2;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        th = th;
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                th = th;
                            }
                            th = th;
                            try {
                                throw th;
                            } catch (Throwable th8) {
                                CloseableKt.closeFinally(cursor, th);
                                throw th8;
                            }
                        }
                        limit = limit2;
                        selection2 = selection;
                        selArgs2 = selArgs;
                        arr = arr2;
                        Cursor cursor3 = cursor;
                        try {
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(cursor3, null);
                        } catch (Throwable th9) {
                            th = th9;
                            cursor = cursor3;
                        }
                    } catch (Throwable th10) {
                        th = th10;
                    }
                } else {
                    limit = limit2;
                    selection2 = selection;
                    selArgs2 = selArgs;
                    arr = arr2;
                }
            } else {
                limit = limit2;
                selection2 = selection;
                selArgs2 = selArgs;
                arr = arr2;
            }
            arr2 = arr;
            limit2 = limit;
            selection = selection2;
            selArgs = selArgs2;
            c = 1;
            c2 = 0;
            c3 = 2;
        }
        JSONArray arr4 = arr2;
        AppLogger.INSTANCE.info(TAG, "album: id=" + bucketId + " name='" + bucketName + "' count=" + arr4.length());
        JSONObject jSONObjectPut4 = new JSONObject().put(SessionStorage.MEDIA_DIR, arr4).put("count", arr4.length());
        JSONObject $this$handleAlbum_u24lambda_u2411 = new JSONObject();
        if (bucketId != null) {
            $this$handleAlbum_u24lambda_u2411.put("id", bucketId.longValue());
        }
        if (bucketName != null) {
            $this$handleAlbum_u24lambda_u2411.put(HintConstants.AUTOFILL_HINT_NAME, bucketName);
        }
        Unit unit2 = Unit.INSTANCE;
        JSONObject data = jSONObjectPut4.put("album", $this$handleAlbum_u24lambda_u2411);
        OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
        String string4 = data.toString(2);
        Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
        return new NativeOffloadResult(0, offloadOutput.formatBody(string4, args) + StringUtils.LF);
    }

    /* JADX WARN: Code duplicated, block: B:110:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:111:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:127:0x046a  */
    /* JADX WARN: Code duplicated, block: B:130:0x0476  */
    /* JADX WARN: Code duplicated, block: B:135:0x048b  */
    /* JADX WARN: Code duplicated, block: B:138:0x0491  */
    /* JADX WARN: Code duplicated, block: B:173:0x0552  */
    /* JADX WARN: Code duplicated, block: B:178:0x04a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x03fe A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private final NativeOffloadResult handleExport(OffloadArgs args, String sessionId) throws JSONException {
        Uri uriWithAppendedId;
        String sizeSuffix;
        String str;
        int width;
        int height;
        Object mediaType;
        File it;
        String str2;
        String str3;
        OffloadArgs offloadArgs;
        String message;
        long jCopyResized;
        String str4;
        JSONObject data;
        int width2;
        int height2;
        Object mimeType;
        Throwable th;
        Long l = args.getLong("id");
        if (l == null) {
            return new NativeOffloadResult(2, "android-photos export: --id <asset_id> is required\n");
        }
        long id = l.longValue();
        String str5 = args.get("size");
        if (str5 == null) {
            str5 = "original";
        }
        String size = str5.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(size, "toLowerCase(...)");
        if (!SetsKt.setOf((Object[]) new String[]{"thumb", "medium", "original"}).contains(size)) {
            return new NativeOffloadResult(2, "android-photos export: --size must be thumb|medium|original\n");
        }
        Uri uri = null;
        Object mediaType2 = "photo";
        Object mimeType2 = "";
        String str6 = "export";
        int width3 = 0;
        int height3 = 0;
        Iterator it2 = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "photo"), TuplesKt.to(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, "video")}).iterator();
        while (true) {
            uriWithAppendedId = uri;
            Object mediaType3 = mediaType2;
            sizeSuffix = "";
            if (!it2.hasNext()) {
                str = str6;
                width = width3;
                height = height3;
                mediaType = mediaType3;
                break;
            }
            Pair pair = (Pair) it2.next();
            Object mimeType3 = mimeType2;
            Uri uri2 = (Uri) pair.component1();
            Object kind = (String) pair.component2();
            Iterator it3 = it2;
            String[] proj = {"_display_name", "mime_type", "width", "height"};
            Cursor cursorQuery = this.context.getContentResolver().query(uri2, proj, "_id = ?", new String[]{String.valueOf(id)}, null);
            if (cursorQuery != null) {
                Cursor cursor = cursorQuery;
                try {
                    Cursor c = cursor;
                    if (c.moveToFirst()) {
                        uriWithAppendedId = ContentUris.withAppendedId(uri2, id);
                        mediaType3 = kind;
                        try {
                            String string = c.getString(0);
                            if (string == null) {
                                string = "export";
                            }
                            str6 = string;
                            mimeType = c.getString(1);
                            if (mimeType == null) {
                                mimeType = "";
                            }
                            try {
                                width3 = c.getInt(2);
                                height3 = c.getInt(3);
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    throw th;
                                } catch (Throwable th3) {
                                    CloseableKt.closeFinally(cursor, th);
                                    throw th3;
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } else {
                        mimeType = mimeType3;
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor, null);
                } catch (Throwable th5) {
                    th = th5;
                }
            } else {
                mimeType = mimeType3;
            }
            if (uriWithAppendedId != null) {
                str = str6;
                width = width3;
                height = height3;
                mediaType = mediaType3;
                break;
            }
            uri = uriWithAppendedId;
            mediaType2 = mediaType3;
            it2 = it3;
            mimeType2 = mimeType;
        }
        int width4 = width;
        String ext = StringUtils.LF;
        if (uriWithAppendedId == null) {
            OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
            String string2 = new JSONObject().put("error", "not_found").put("id", id).put("message", "No asset with id=" + id + " (already deleted, or not visible to this app).").toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            return new NativeOffloadResult(1, offloadOutput.formatBody(string2, args) + StringUtils.LF);
        }
        Uri src = uriWithAppendedId;
        boolean sandboxVisible = sessionId != null;
        if (sandboxVisible) {
            it = new File(this.context.getFilesDir(), "minis-sessions/" + sessionId + "/offloads");
            it.mkdirs();
        } else {
            it = new File(this.context.getFilesDir(), "photos-export");
            it.mkdirs();
        }
        File it4 = it;
        String safeName = StringsKt.take(new Regex("[^A-Za-z0-9._-]").replace(str, "_"), 64);
        String strSubstringAfterLast = StringsKt.substringAfterLast(str, '.', "");
        if (strSubstringAfterLast.length() == 0) {
            strSubstringAfterLast = Intrinsics.areEqual(mediaType, "video") ? "mp4" : "jpg";
        }
        String ext2 = strSubstringAfterLast;
        if (!Intrinsics.areEqual(size, "original")) {
            sizeSuffix = "_" + size;
        }
        sizeSuffix = Intrinsics.areEqual(size, "original") ? "" : ".jpg";
        File it5 = new File(it4, id + sizeSuffix + "_" + safeName + sizeSuffix);
        String name = it5.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        File outFile = (StringsKt.endsWith(name, new StringBuilder().append(".").append(ext2).toString(), true) || !Intrinsics.areEqual(size, "original")) ? it5 : new File(it4, id + sizeSuffix + "_" + safeName + "." + ext2);
        try {
            try {
                try {
                    try {
                        if (!Intrinsics.areEqual(size, "original")) {
                            try {
                                if (!Intrinsics.areEqual(mediaType, "video")) {
                                    int maxEdge = Intrinsics.areEqual(size, "thumb") ? 256 : 1024;
                                    try {
                                        jCopyResized = copyResized(src, outFile, maxEdge);
                                        long bytesWritten = jCopyResized;
                                        AppLogger.INSTANCE.info(TAG, "export: id=" + id + " size=" + size + " bytes=" + bytesWritten + " path=" + outFile.getAbsolutePath());
                                        str2 = "id";
                                        JSONObject jSONObjectPut = new JSONObject().put(str2, id).put("host_path", outFile.getAbsolutePath()).put("size_bytes", bytesWritten).put("media_type", mediaType);
                                        if (Intrinsics.areEqual(size, "original")) {
                                            str4 = "original";
                                        } else {
                                            str4 = "jpeg";
                                        }
                                        data = jSONObjectPut.put("format", str4).put("export_size", size);
                                        if (sandboxVisible) {
                                            try {
                                                try {
                                                    try {
                                                        data.put("linux_path", "/var/minis/offloads/" + outFile.getName()).put("minis_url", "minis://offloads/" + outFile.getName()).put(AppsAfterTask.KEY_NOTE, "Exported into this chat's offloads dir. Use `linux_path` from shell tools, or `minis_url` with omega-open to preview it in chat.");
                                                        if (width4 > 0) {
                                                            width2 = width4;
                                                            try {
                                                                data.put("width", width2);
                                                            } catch (Throwable th6) {
                                                                e = th6;
                                                                ext = ext;
                                                                str3 = "toString(...)";
                                                                offloadArgs = args;
                                                            }
                                                        } else {
                                                            width2 = width4;
                                                        }
                                                        height2 = height;
                                                        if (height2 > 0) {
                                                            OffloadOutput offloadOutput2 = OffloadOutput.INSTANCE;
                                                            String string3 = data.toString(2);
                                                            str3 = "toString(...)";
                                                            Intrinsics.checkNotNullExpressionValue(string3, str3);
                                                            offloadArgs = args;
                                                            String body = offloadOutput2.formatBody(string3, offloadArgs);
                                                            ext = ext;
                                                            return new NativeOffloadResult(0, body + ext);
                                                        }
                                                        try {
                                                            data.put("height", height2);
                                                            try {
                                                                OffloadOutput offloadOutput3 = OffloadOutput.INSTANCE;
                                                                String string4 = data.toString(2);
                                                                str3 = "toString(...)";
                                                                try {
                                                                    Intrinsics.checkNotNullExpressionValue(string4, str3);
                                                                    offloadArgs = args;
                                                                    try {
                                                                        String body2 = offloadOutput3.formatBody(string4, offloadArgs);
                                                                        ext = ext;
                                                                        try {
                                                                            return new NativeOffloadResult(0, body2 + ext);
                                                                        } catch (Throwable th7) {
                                                                            e = th7;
                                                                        }
                                                                    } catch (Throwable th8) {
                                                                        e = th8;
                                                                        ext = ext;
                                                                    }
                                                                } catch (Throwable th9) {
                                                                    e = th9;
                                                                    offloadArgs = args;
                                                                }
                                                            } catch (Throwable th10) {
                                                                e = th10;
                                                                str3 = "toString(...)";
                                                            }
                                                        } catch (Throwable th11) {
                                                            e = th11;
                                                            ext = ext;
                                                            str3 = "toString(...)";
                                                            offloadArgs = args;
                                                        }
                                                    } catch (Throwable th12) {
                                                        e = th12;
                                                        offloadArgs = args;
                                                        ext = ext;
                                                        str3 = "toString(...)";
                                                    }
                                                } catch (Throwable th13) {
                                                    e = th13;
                                                    offloadArgs = args;
                                                    ext = ext;
                                                    str3 = "toString(...)";
                                                }
                                            } catch (Throwable th14) {
                                                e = th14;
                                                offloadArgs = args;
                                                ext = ext;
                                                str3 = "toString(...)";
                                            }
                                        } else {
                                            try {
                                                data.put(AppsAfterTask.KEY_NOTE, "No chat session for this offload (interactive terminal), so the export went to app-private storage: `host_path` is NOT reachable from the Linux sandbox and omega-open cannot open it. Run the export from a chat to get a /var/minis/offloads path.");
                                                if (width4 > 0) {
                                                    width2 = width4;
                                                    data.put("width", width2);
                                                } else {
                                                    width2 = width4;
                                                }
                                                height2 = height;
                                                if (height2 > 0) {
                                                    OffloadOutput offloadOutput4 = OffloadOutput.INSTANCE;
                                                    String string5 = data.toString(2);
                                                    str3 = "toString(...)";
                                                    Intrinsics.checkNotNullExpressionValue(string5, str3);
                                                    offloadArgs = args;
                                                    String body3 = offloadOutput4.formatBody(string5, offloadArgs);
                                                    ext = ext;
                                                    return new NativeOffloadResult(0, body3 + ext);
                                                }
                                                data.put("height", height2);
                                                OffloadOutput offloadOutput5 = OffloadOutput.INSTANCE;
                                                String string6 = data.toString(2);
                                                str3 = "toString(...)";
                                                Intrinsics.checkNotNullExpressionValue(string6, str3);
                                                offloadArgs = args;
                                                String body4 = offloadOutput5.formatBody(string6, offloadArgs);
                                                ext = ext;
                                                return new NativeOffloadResult(0, body4 + ext);
                                            } catch (Throwable th15) {
                                                e = th15;
                                                offloadArgs = args;
                                                ext = ext;
                                                str3 = "toString(...)";
                                            }
                                        }
                                    } catch (Throwable th16) {
                                        e = th16;
                                        str2 = "id";
                                        ext = ext;
                                        str3 = "toString(...)";
                                        offloadArgs = args;
                                    }
                                }
                            } catch (Throwable th17) {
                                e = th17;
                                str2 = "id";
                                ext = ext;
                                str3 = "toString(...)";
                                offloadArgs = args;
                            }
                            JSONObject jSONObjectPut2 = new JSONObject().put("error", "export_failed").put(str2, id);
                            message = e.getMessage();
                            if (message == null) {
                                message = "Failed to copy asset bytes";
                            }
                            String body5 = jSONObjectPut2.put("message", message).toString();
                            Intrinsics.checkNotNullExpressionValue(body5, str3);
                            return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody(body5, offloadArgs) + ext);
                        }
                        JSONObject jSONObjectPut3 = new JSONObject().put(str2, id).put("host_path", outFile.getAbsolutePath()).put("size_bytes", bytesWritten).put("media_type", mediaType);
                        if (Intrinsics.areEqual(size, "original")) {
                            str4 = "original";
                        } else {
                            str4 = "jpeg";
                        }
                        data = jSONObjectPut3.put("format", str4).put("export_size", size);
                        if (sandboxVisible) {
                            data.put("linux_path", "/var/minis/offloads/" + outFile.getName()).put("minis_url", "minis://offloads/" + outFile.getName()).put(AppsAfterTask.KEY_NOTE, "Exported into this chat's offloads dir. Use `linux_path` from shell tools, or `minis_url` with omega-open to preview it in chat.");
                            if (width4 > 0) {
                                width2 = width4;
                                data.put("width", width2);
                            } else {
                                width2 = width4;
                            }
                            height2 = height;
                            if (height2 > 0) {
                                OffloadOutput offloadOutput6 = OffloadOutput.INSTANCE;
                                String string7 = data.toString(2);
                                str3 = "toString(...)";
                                Intrinsics.checkNotNullExpressionValue(string7, str3);
                                offloadArgs = args;
                                String body6 = offloadOutput6.formatBody(string7, offloadArgs);
                                ext = ext;
                                return new NativeOffloadResult(0, body6 + ext);
                            }
                            data.put("height", height2);
                            OffloadOutput offloadOutput7 = OffloadOutput.INSTANCE;
                            String string8 = data.toString(2);
                            str3 = "toString(...)";
                            Intrinsics.checkNotNullExpressionValue(string8, str3);
                            offloadArgs = args;
                            String body7 = offloadOutput7.formatBody(string8, offloadArgs);
                            ext = ext;
                            return new NativeOffloadResult(0, body7 + ext);
                        }
                        data.put(AppsAfterTask.KEY_NOTE, "No chat session for this offload (interactive terminal), so the export went to app-private storage: `host_path` is NOT reachable from the Linux sandbox and omega-open cannot open it. Run the export from a chat to get a /var/minis/offloads path.");
                        if (width4 > 0) {
                            width2 = width4;
                            data.put("width", width2);
                        } else {
                            width2 = width4;
                        }
                        height2 = height;
                        if (height2 > 0) {
                            OffloadOutput offloadOutput8 = OffloadOutput.INSTANCE;
                            String string9 = data.toString(2);
                            str3 = "toString(...)";
                            Intrinsics.checkNotNullExpressionValue(string9, str3);
                            offloadArgs = args;
                            String body8 = offloadOutput8.formatBody(string9, offloadArgs);
                            ext = ext;
                            return new NativeOffloadResult(0, body8 + ext);
                        }
                        data.put("height", height2);
                        OffloadOutput offloadOutput9 = OffloadOutput.INSTANCE;
                        String string10 = data.toString(2);
                        str3 = "toString(...)";
                        Intrinsics.checkNotNullExpressionValue(string10, str3);
                        offloadArgs = args;
                        String body9 = offloadOutput9.formatBody(string10, offloadArgs);
                        ext = ext;
                        return new NativeOffloadResult(0, body9 + ext);
                    } catch (Throwable th18) {
                        e = th18;
                        ext = ext;
                        str3 = "toString(...)";
                        offloadArgs = args;
                    }
                    AppLogger.INSTANCE.info(TAG, "export: id=" + id + " size=" + size + " bytes=" + bytesWritten + " path=" + outFile.getAbsolutePath());
                    str2 = "id";
                } catch (Throwable th19) {
                    e = th19;
                    str2 = "id";
                    ext = ext;
                    str3 = "toString(...)";
                    offloadArgs = args;
                }
            } catch (Throwable th20) {
                e = th20;
                str2 = "id";
                ext = ext;
                str3 = "toString(...)";
                offloadArgs = args;
            }
            jCopyResized = copyStream(src, outFile);
            long bytesWritten2 = jCopyResized;
        } catch (Throwable th21) {
            e = th21;
            str2 = "id";
            ext = ext;
            str3 = "toString(...)";
            offloadArgs = args;
        }
        JSONObject jSONObjectPut4 = new JSONObject().put("error", "export_failed").put(str2, id);
        message = e.getMessage();
        if (message == null) {
            message = "Failed to copy asset bytes";
        }
        String body10 = jSONObjectPut4.put("message", message).toString();
        Intrinsics.checkNotNullExpressionValue(body10, str3);
        return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody(body10, offloadArgs) + ext);
    }

    private final long copyStream(Uri src, File dst) throws IOException {
        long written = 0;
        InputStream inputStreamOpenInputStream = this.context.getContentResolver().openInputStream(src);
        if (inputStreamOpenInputStream != null) {
            InputStream inputStream = inputStreamOpenInputStream;
            try {
                InputStream input = inputStream;
                FileOutputStream fileOutputStream = new FileOutputStream(dst);
                try {
                    FileOutputStream out = fileOutputStream;
                    byte[] buf = new byte[65536];
                    while (true) {
                        int n = input.read(buf);
                        if (n <= 0) {
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(fileOutputStream, null);
                            Unit unit2 = Unit.INSTANCE;
                            CloseableKt.closeFinally(inputStream, null);
                            return written;
                        }
                        out.write(buf, 0, n);
                        written += (long) n;
                        try {
                            throw th;
                        } catch (Throwable th) {
                            CloseableKt.closeFinally(inputStream, th);
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(fileOutputStream, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        throw new IOException("Could not open source asset stream");
    }

    private final long copyResized(Uri src, File dst, int maxEdge) throws IOException {
        Bitmap out;
        InputStream inputStreamOpenInputStream = this.context.getContentResolver().openInputStream(src);
        if (inputStreamOpenInputStream != null) {
            InputStream inputStream = inputStreamOpenInputStream;
            try {
                InputStream it = inputStream;
                byte[] bytes = ByteStreamsKt.readBytes(it);
                CloseableKt.closeFinally(inputStream, null);
                if (bytes != null) {
                    BitmapFactory.Options opts = new BitmapFactory.Options();
                    opts.inJustDecodeBounds = true;
                    BitmapFactory.decodeByteArray(bytes, 0, bytes.length, opts);
                    int w = opts.outWidth;
                    int h = opts.outHeight;
                    int sample = 1;
                    while (true) {
                        if (w / sample <= maxEdge * 2 && h / sample <= maxEdge * 2) {
                            break;
                        }
                        sample *= 2;
                    }
                    BitmapFactory.Options decodeOpts = new BitmapFactory.Options();
                    decodeOpts.inSampleSize = sample;
                    Bitmap bmp = BitmapFactory.decodeByteArray(bytes, 0, bytes.length, decodeOpts);
                    if (bmp == null) {
                        throw new IOException("Failed to decode source image");
                    }
                    float scale = Math.min(maxEdge / bmp.getWidth(), Math.min(maxEdge / bmp.getHeight(), 1.0f));
                    if (scale < 1.0f) {
                        out = Bitmap.createScaledBitmap(bmp, (int) (bmp.getWidth() * scale), (int) (bmp.getHeight() * scale), true);
                    } else {
                        out = bmp;
                    }
                    Intrinsics.checkNotNull(out);
                    FileOutputStream fileOutputStream = new FileOutputStream(dst);
                    try {
                        FileOutputStream os = fileOutputStream;
                        out.compress(Bitmap.CompressFormat.JPEG, 85, os);
                        CloseableKt.closeFinally(fileOutputStream, null);
                        return dst.length();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(fileOutputStream, th);
                            throw th2;
                        }
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    CloseableKt.closeFinally(inputStream, th3);
                    throw th4;
                }
            }
        }
        throw new IOException("Could not read source bytes");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:54:0x0100  */
    /* JADX WARN: Code duplicated, block: B:63:0x0119 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x011b  */
    /* JADX WARN: Code duplicated, block: B:65:0x011e  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final NativeOffloadResult handleImport(OffloadArgs args) throws JSONException {
        Throwable th;
        Throwable th2;
        String str = args.get("path");
        if (str == null && (str = (String) CollectionsKt.getOrNull(args.getPositional(), 1)) == null) {
            return new NativeOffloadResult(2, "android-photos import: a file path is required (positional or --path <file>)\n");
        }
        String path = str;
        File src = new File(path);
        if (!src.exists() || !src.isFile()) {
            OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
            String string = new JSONObject().put("error", "no_file").put("path", path).put("message", "Source file does not exist or is not a regular file.").toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new NativeOffloadResult(1, offloadOutput.formatBody(string, args) + StringUtils.LF);
        }
        String albumName = args.get("album-name");
        String ext = FilesKt.getExtension(src).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(ext, "toLowerCase(...)");
        boolean isVideo = SetsKt.setOf((Object[]) new String[]{"mp4", "mov", "m4v", "3gp", "mkv", "webm"}).contains(ext);
        String str2 = "video/mp4";
        switch (ext.hashCode()) {
            case 52316:
                if (ext.equals("3gp")) {
                    str2 = "video/3gpp";
                } else if (!isVideo) {
                    str2 = "image/*";
                } else {
                    str2 = "video/*";
                }
                break;
            case 102340:
                if (ext.equals("gif")) {
                    str2 = "image/gif";
                } else if (!isVideo) {
                    str2 = "image/*";
                } else {
                    str2 = "video/*";
                }
                break;
            case 105441:
                if (ext.equals("jpg")) {
                    str2 = Utils.MIME_TYPE_JPEG;
                } else if (!isVideo) {
                    str2 = "image/*";
                } else {
                    str2 = "video/*";
                }
                break;
            case 106479:
                if (!ext.equals("m4v")) {
                    if (!isVideo) {
                        str2 = "image/*";
                    } else {
                        str2 = "video/*";
                    }
                }
                break;
            case 108184:
                if (ext.equals("mkv")) {
                    str2 = "video/x-matroska";
                } else if (!isVideo) {
                    str2 = "image/*";
                } else {
                    str2 = "video/*";
                }
                break;
            case 108273:
                if (!ext.equals("mp4")) {
                    if (!isVideo) {
                        str2 = "image/*";
                    } else {
                        str2 = "video/*";
                    }
                }
                break;
            case 108308:
                if (ext.equals("mov")) {
                    str2 = "video/quicktime";
                } else if (!isVideo) {
                    str2 = "image/*";
                } else {
                    str2 = "video/*";
                }
                break;
            case 111145:
                if (ext.equals("png")) {
                    str2 = "image/png";
                } else if (!isVideo) {
                    str2 = "image/*";
                } else {
                    str2 = "video/*";
                }
                break;
            case 3198679:
                if (ext.equals("heic")) {
                    str2 = Utils.MIME_TYPE_HEIC;
                } else if (!isVideo) {
                    str2 = "image/*";
                } else {
                    str2 = "video/*";
                }
                break;
            case 3268712:
                if (ext.equals("jpeg")) {
                    str2 = Utils.MIME_TYPE_JPEG;
                } else if (!isVideo) {
                    str2 = "image/*";
                } else {
                    str2 = "video/*";
                }
                break;
            case 3645337:
                if (ext.equals("webm")) {
                    str2 = "video/webm";
                } else if (!isVideo) {
                    str2 = "image/*";
                } else {
                    str2 = "video/*";
                }
                break;
            case 3645340:
                if (ext.equals("webp")) {
                    str2 = Utils.MIME_TYPE_WEBP;
                } else if (!isVideo) {
                    str2 = "image/*";
                } else {
                    str2 = "video/*";
                }
                break;
            default:
                if (!isVideo) {
                    str2 = "image/*";
                } else {
                    str2 = "video/*";
                }
                break;
        }
        String mime = str2;
        Uri collection = isVideo ? MediaStore.Video.Media.EXTERNAL_CONTENT_URI : MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        ContentValues $this$handleImport_u24lambda_u2422 = new ContentValues();
        $this$handleImport_u24lambda_u2422.put("_display_name", src.getName());
        String str3 = "mime_type";
        $this$handleImport_u24lambda_u2422.put("mime_type", mime);
        String mime2 = "is_pending";
        if (Build.VERSION.SDK_INT >= 29) {
            String rel = isVideo ? Environment.DIRECTORY_MOVIES : Environment.DIRECTORY_PICTURES;
            if (albumName != null) {
                rel = rel + "/" + StringsKt.replace$default(albumName, IOUtils.DIR_SEPARATOR_UNIX, '_', false, 4, (Object) null);
            }
            $this$handleImport_u24lambda_u2422.put("relative_path", rel);
            $this$handleImport_u24lambda_u2422.put(mime2, (Integer) 1);
        } else {
            mime = mime;
            str3 = "mime_type";
            mime2 = mime2;
        }
        try {
            Uri uri = this.context.getContentResolver().insert(collection, $this$handleImport_u24lambda_u2422);
            if (uri == null) {
                try {
                    OffloadOutput offloadOutput2 = OffloadOutput.INSTANCE;
                    String string2 = new JSONObject().put("error", "insert_failed").put("message", "ContentResolver.insert returned null").toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    return new NativeOffloadResult(1, offloadOutput2.formatBody(string2, args) + StringUtils.LF);
                } catch (Throwable th3) {
                    e = th3;
                }
            } else {
                OutputStream outputStreamOpenOutputStream = this.context.getContentResolver().openOutputStream(uri);
                try {
                    if (outputStreamOpenOutputStream == null) {
                        throw new IOException("openOutputStream returned null");
                    }
                    OutputStream outputStream = outputStreamOpenOutputStream;
                    try {
                        OutputStream os = outputStream;
                        int i = 0;
                        try {
                            FileInputStream fileInputStream = new FileInputStream(src);
                            try {
                                FileInputStream input = fileInputStream;
                                long n = 0;
                                try {
                                    byte[] buf = new byte[65536];
                                    while (true) {
                                        int r = input.read(buf);
                                        FileInputStream input2 = input;
                                        if (r > 0) {
                                            int i2 = i;
                                            try {
                                                os.write(buf, 0, r);
                                                n += (long) r;
                                                input = input2;
                                                i = i2;
                                                os = os;
                                            } catch (Throwable th4) {
                                                th2 = th4;
                                                try {
                                                    throw th2;
                                                } catch (Throwable th5) {
                                                    try {
                                                        CloseableKt.closeFinally(fileInputStream, th2);
                                                        throw th5;
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        try {
                                                            throw th;
                                                        } catch (Throwable th7) {
                                                            CloseableKt.closeFinally(outputStream, th);
                                                            throw th7;
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            try {
                                                CloseableKt.closeFinally(fileInputStream, null);
                                                try {
                                                    CloseableKt.closeFinally(outputStream, null);
                                                    long written = n;
                                                    if (Build.VERSION.SDK_INT >= 29) {
                                                        try {
                                                            ContentValues $this$handleImport_u24lambda_u2425 = new ContentValues();
                                                            $this$handleImport_u24lambda_u2425.put(mime2, (Integer) 0);
                                                            this.context.getContentResolver().update(uri, $this$handleImport_u24lambda_u2425, null, null);
                                                        } catch (Throwable th8) {
                                                            e = th8;
                                                        }
                                                    }
                                                    long newId = ContentUris.parseId(uri);
                                                    AppLogger.INSTANCE.info(TAG, "import: path='" + src.getName() + "' id=" + newId + " bytes=" + written + " album='" + albumName + "'");
                                                    JSONObject data = new JSONObject().put("id", newId).put(HintConstants.AUTOFILL_HINT_NAME, src.getName()).put("media_type", isVideo ? "video" : "photo").put("size_bytes", written).put(str3, mime);
                                                    if (albumName != null) {
                                                        data.put("album", albumName);
                                                    }
                                                    OffloadOutput offloadOutput3 = OffloadOutput.INSTANCE;
                                                    String string3 = data.toString(2);
                                                    Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                                                    return new NativeOffloadResult(0, offloadOutput3.formatBody(string3, args) + StringUtils.LF);
                                                } catch (Throwable th9) {
                                                    e = th9;
                                                }
                                            } catch (Throwable th10) {
                                                th = th10;
                                                throw th;
                                            }
                                        }
                                    }
                                } catch (Throwable th11) {
                                    th2 = th11;
                                }
                            } catch (Throwable th12) {
                                th2 = th12;
                            }
                        } catch (Throwable th13) {
                            th = th13;
                        }
                    } catch (Throwable th14) {
                        th = th14;
                    }
                } catch (Throwable th15) {
                    e = th15;
                }
            }
        } catch (Throwable th16) {
            e = th16;
        }
        JSONObject jSONObjectPut = new JSONObject().put("error", "import_failed").put("path", path);
        String message = e.getMessage();
        if (message == null) {
            message = "Failed to insert media";
        }
        String body = jSONObjectPut.put("message", message).toString();
        Intrinsics.checkNotNullExpressionValue(body, "toString(...)");
        return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody(body, args) + StringUtils.LF);
    }

    private final NativeOffloadResult handleCreateAlbum(OffloadArgs args) throws JSONException {
        String name = args.get(HintConstants.AUTOFILL_HINT_NAME);
        if (name == null) {
            return new NativeOffloadResult(2, "android-photos create-album: --name <name> is required\n");
        }
        AppLogger.INSTANCE.info(TAG, "create-album: name='" + name + "' (Android implicit-create)");
        JSONObject data = new JSONObject().put(HintConstants.AUTOFILL_HINT_NAME, name).put("created", false).put("warning", "android_implicit_album").put("message", "Android MediaStore creates album buckets implicitly on first file insert. Use `android-photos import --path <file> --album-name '" + name + "'` to create '" + name + "' as a side-effect of saving a file. The bucket id is assigned by the system at that point.");
        OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
        String string = data.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new NativeOffloadResult(0, offloadOutput.formatBody(string, args) + StringUtils.LF);
    }

    private final NativeOffloadResult handleFavorite(OffloadArgs args) throws JSONException {
        Throwable th;
        Uri uriWithAppendedId;
        Long l = args.getLong("id");
        if (l == null) {
            return new NativeOffloadResult(2, "android-photos favorite: --id <asset_id> is required\n");
        }
        long id = l.longValue();
        if (Build.VERSION.SDK_INT < 30) {
            String body = new JSONObject().put("error", SystemActionResult.NOT_SUPPORTED).put("message", "Favorite flag requires Android 11 (API 30) or later. This device runs API " + Build.VERSION.SDK_INT + ".").toString();
            Intrinsics.checkNotNullExpressionValue(body, "toString(...)");
            return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody(body, args) + StringUtils.LF);
        }
        Uri uri = null;
        boolean currentlyFavorite = false;
        for (Uri uri2 : CollectionsKt.listOf((Object[]) new Uri[]{MediaStore.Images.Media.EXTERNAL_CONTENT_URI, MediaStore.Video.Media.EXTERNAL_CONTENT_URI})) {
            Uri uri3 = uri;
            boolean currentlyFavorite2 = currentlyFavorite;
            Cursor cursorQuery = this.context.getContentResolver().query(uri2, new String[]{"is_favorite"}, "_id = ?", new String[]{String.valueOf(id)}, null);
            if (cursorQuery != null) {
                Cursor cursor = cursorQuery;
                try {
                    Cursor c = cursor;
                    if (c.moveToFirst()) {
                        uriWithAppendedId = ContentUris.withAppendedId(uri2, id);
                        try {
                            currentlyFavorite = c.getInt(0) == 1;
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                throw th;
                            } catch (Throwable th3) {
                                CloseableKt.closeFinally(cursor, th);
                                throw th3;
                            }
                        }
                    } else {
                        uriWithAppendedId = uri3;
                        currentlyFavorite = currentlyFavorite2;
                    }
                    try {
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(cursor, null);
                        uri = uriWithAppendedId;
                    } catch (Throwable th4) {
                        th = th4;
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } else {
                uri = uri3;
                currentlyFavorite = currentlyFavorite2;
            }
            if (uri != null) {
                break;
            }
        }
        if (uri == null) {
            OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
            String string = new JSONObject().put("error", "not_found").put("id", id).put("message", "No asset with id=" + id + ".").toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new NativeOffloadResult(1, offloadOutput.formatBody(string, args) + StringUtils.LF);
        }
        int i = 1;
        Uri target = uri;
        boolean newState = !currentlyFavorite;
        try {
            ContentValues values = new ContentValues();
            if (!newState) {
                i = 0;
            }
            try {
                values.put("is_favorite", Integer.valueOf(i));
                int rows = this.context.getContentResolver().update(target, values, null, null);
                AppLogger.INSTANCE.info(TAG, "favorite: id=" + id + " was=" + currentlyFavorite + " now=" + newState + " rows=" + rows);
                JSONObject data = new JSONObject().put("id", id).put("favorite", newState).put("rows_updated", rows);
                OffloadOutput offloadOutput2 = OffloadOutput.INSTANCE;
                String string2 = data.toString(2);
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                return new NativeOffloadResult(0, offloadOutput2.formatBody(string2, args) + StringUtils.LF);
            } catch (SecurityException e) {
                e = e;
                String body2 = new JSONObject().put("error", "write_denied").put("id", id).put("message", "Android requires explicit user consent to modify another app's media. Open the asset in the system Photos app and toggle favorite there. Underlying: " + e.getMessage()).toString();
                Intrinsics.checkNotNullExpressionValue(body2, "toString(...)");
                return new NativeOffloadResult(77, OffloadOutput.INSTANCE.formatBody(body2, args) + StringUtils.LF);
            }
        } catch (SecurityException e2) {
            e = e2;
        }
    }

    private final NativeOffloadResult handleDelete(OffloadArgs args) throws JSONException {
        char c = 0;
        String str = args.get("ids");
        int i = 2;
        if (str == null) {
            return new NativeOffloadResult(2, "android-photos delete: --ids <id1,id2,...> is required\n");
        }
        String idsStr = str;
        if (!args.hasFlag(PageDialog.CONFIRM)) {
            return new NativeOffloadResult(2, "android-photos delete: --confirm flag is required to delete assets\n");
        }
        Iterable $this$mapNotNull$iv = StringsKt.split$default((CharSequence) idsStr, new String[]{","}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            String it = (String) element$iv$iv$iv;
            Long longOrNull = StringsKt.toLongOrNull(StringsKt.trim((CharSequence) it).toString());
            if (longOrNull != null) {
                destination$iv$iv.add(longOrNull);
            }
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            long it2 = ((Number) element$iv$iv).longValue();
            if (it2 > 0) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        List ids = (List) destination$iv$iv2;
        if (ids.isEmpty()) {
            return new NativeOffloadResult(2, "android-photos delete: --ids must contain at least one numeric id\n");
        }
        JSONArray deletedIds = new JSONArray();
        JSONArray failed = new JSONArray();
        Iterator it3 = ids.iterator();
        while (it3.hasNext()) {
            long id = ((Number) it3.next()).longValue();
            Uri[] uriArr = new Uri[i];
            uriArr[c] = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            uriArr[1] = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
            Iterator it4 = CollectionsKt.listOf((Object[]) uriArr).iterator();
            int rows = 0;
            while (true) {
                if (!it4.hasNext()) {
                    idsStr = idsStr;
                    it3 = it3;
                    break;
                }
                Uri uri = (Uri) it4.next();
                try {
                    idsStr = idsStr;
                    it3 = it3;
                    try {
                        rows = this.context.getContentResolver().delete(uri, "_id = ?", new String[]{String.valueOf(id)});
                        if (rows > 0) {
                            break;
                        }
                        idsStr = idsStr;
                        it3 = it3;
                    } catch (SecurityException e) {
                        e = e;
                        JSONObject jSONObjectPut = new JSONObject().put("id", id).put("error", "write_denied");
                        String message = e.getMessage();
                        if (message == null) {
                            message = "RecoverableSecurityException";
                        }
                        failed.put(jSONObjectPut.put("message", message));
                    } catch (Throwable th) {
                        e = th;
                        JSONObject jSONObjectPut2 = new JSONObject().put("id", id).put("error", "delete_failed");
                        String message2 = e.getMessage();
                        if (message2 == null) {
                            message2 = "unknown";
                        }
                        failed.put(jSONObjectPut2.put("message", message2));
                    }
                } catch (SecurityException e2) {
                    e = e2;
                    idsStr = idsStr;
                    it3 = it3;
                } catch (Throwable th2) {
                    e = th2;
                    idsStr = idsStr;
                    it3 = it3;
                }
            }
            if (rows > 0) {
                deletedIds.put(id);
                i = 2;
                c = 0;
            } else if (failed.length() == 0 || failed.getJSONObject(failed.length() - 1).optLong("id") != id) {
                failed.put(new JSONObject().put("id", id).put("error", "not_found").put("message", "No asset with this id"));
                i = 2;
                c = 0;
            } else {
                i = 2;
                c = 0;
            }
        }
        AppLogger.INSTANCE.info(TAG, "delete: requested=" + ids.size() + " deleted=" + deletedIds.length() + " failed=" + failed.length());
        JSONObject data = new JSONObject().put("deleted_ids", deletedIds).put("deleted_count", deletedIds.length()).put("requested_count", ids.size());
        if (failed.length() > 0) {
            data.put("failed", failed);
        }
        OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
        String string = data.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new NativeOffloadResult(0, offloadOutput.formatBody(string, args) + StringUtils.LF);
    }

    private final Pair<Long, Long> resolveDateRange(OffloadArgs args) {
        Integer num = args.getInt("days");
        if (num != null) {
            int days = num.intValue();
            int n = days <= 0 ? 7 : days;
            Calendar $this$resolveDateRange_u24lambda_u2431_u24lambda_u2430 = Calendar.getInstance();
            long j = 60;
            $this$resolveDateRange_u24lambda_u2431_u24lambda_u2430.setTimeInMillis(System.currentTimeMillis() - ((((((long) n) * 24) * j) * j) * ((long) 1000)));
            $this$resolveDateRange_u24lambda_u2431_u24lambda_u2430.set(11, 0);
            $this$resolveDateRange_u24lambda_u2431_u24lambda_u2430.set(12, 0);
            $this$resolveDateRange_u24lambda_u2431_u24lambda_u2430.set(13, 0);
            $this$resolveDateRange_u24lambda_u2431_u24lambda_u2430.set(14, 0);
            return TuplesKt.to(Long.valueOf($this$resolveDateRange_u24lambda_u2431_u24lambda_u2430.getTimeInMillis()), Long.valueOf(System.currentTimeMillis()));
        }
        String it = args.get(RootControl.KEY_START);
        Long startMs = it != null ? parseDate(it) : null;
        String it2 = args.get("end");
        Long endMs = it2 != null ? parseDate(it2) : null;
        return TuplesKt.to(startMs, endMs);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0066 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Long parseDate(String s) {
        List patterns = CollectionsKt.listOf((Object[]) new String[]{"yyyy-MM-dd'T'HH:mm:ssXXX", "yyyy-MM-dd'T'HH:mm:ss'Z'", "yyyy-MM-dd'T'HH:mm:ss", "yyyy-MM-dd'T'HH:mm", "yyyy-MM-dd"});
        Iterator it = patterns.iterator();
        while (true) {
            Long lValueOf = null;
            if (!it.hasNext()) {
                return null;
            }
            String p = (String) it.next();
            SimpleDateFormat sdf = new SimpleDateFormat(p, Locale.US);
            sdf.setTimeZone(StringsKt.endsWith$default(p, "'Z'", false, 2, (Object) null) ? TimeZone.getTimeZone("UTC") : TimeZone.getDefault());
            Date date = sdf.parse(s);
            if (date != null) {
                lValueOf = Long.valueOf(date.getTime());
            }
            return lValueOf;
        }
    }

    private final String formatIso(long ms) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX", Locale.US);
        String str = sdf.format(new Date(ms));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final String photoStats() throws JSONException {
        long count = 0;
        long earliest = Long.MAX_VALUE;
        long latest = 0;
        long totalSize = 0;
        Cursor cursorQuery = this.context.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new String[]{"datetaken", "_size"}, null, null, null);
        if (cursorQuery != null) {
            Cursor cursor = cursorQuery;
            try {
                Cursor c = cursor;
                while (c.moveToNext()) {
                    count++;
                    long d = c.getLong(0);
                    if (d > 0) {
                        if (d < earliest) {
                            earliest = d;
                        }
                        if (d > latest) {
                            latest = d;
                        }
                    }
                    totalSize += c.getLong(1);
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursor, th);
                    throw th2;
                }
            }
        }
        JSONObject jSONObjectPut = new JSONObject().put("total_photos", count);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(totalSize / 1000000.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        JSONObject json = jSONObjectPut.put("total_size_mb", str);
        if (earliest < Long.MAX_VALUE) {
            json.put("earliest", this.dateFormat.format(new Date(earliest)));
        }
        if (latest > 0) {
            json.put(Pack200.Packer.LATEST, this.dateFormat.format(new Date(latest)));
        }
        String string = json.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0114  */
    /* JADX WARN: Code duplicated, block: B:64:0x0121  */
    /* JADX WARN: Code duplicated, block: B:69:0x014d A[Catch: all -> 0x01f2, TryCatch #10 {all -> 0x01f2, blocks: (B:67:0x0145, B:69:0x014d, B:72:0x0162, B:84:0x019e), top: B:144:0x0145 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0160  */
    /* JADX WARN: Code duplicated, block: B:75:0x0172  */
    /* JADX WARN: Code duplicated, block: B:83:0x019c  */
    /* JADX WARN: Code duplicated, block: B:90:0x01dc  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 6 */
    private final String nearPhotos(double lat, double lon, double radiusKm, int max) throws JSONException {
        JSONArray photos;
        int scanLimit;
        boolean hasMediaLoc;
        Cursor cursor;
        Throwable th;
        Uri uri;
        Uri uriToRead;
        long id;
        double[] dArr;
        double[] coords;
        long id2;
        int scanLimit2;
        boolean hasMediaLoc2;
        Cursor c;
        JSONArray photos2;
        Cursor cursor2;
        int i;
        boolean z;
        double dist;
        JSONArray photos3;
        String string;
        JSONObject p;
        long dt;
        Throwable th2;
        double[] dArr2;
        Object objM13175constructorimpl;
        PhotosOffloadHandler photosOffloadHandler = this;
        JSONArray photos4 = new JSONArray();
        int scanLimit3 = 500;
        boolean hasMediaLoc3 = hasMediaLocationPermission();
        int i2 = 0;
        int i3 = 2;
        String[] projection = {"_id", "_display_name", "datetaken"};
        int scanned = 0;
        Cursor cursorQuery = photosOffloadHandler.context.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, projection, null, null, "datetaken DESC");
        String str = "";
        int i4 = 29;
        if (cursorQuery != null) {
            Cursor cursor3 = cursorQuery;
            try {
                Cursor c2 = cursor3;
                while (c2.moveToNext()) {
                    try {
                        if (photos4.length() >= max || scanned >= scanLimit3) {
                            break;
                        }
                        int scanned2 = scanned + 1;
                        try {
                            long id3 = c2.getLong(i2);
                            Uri contentUri = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, id3);
                            Intrinsics.checkNotNullExpressionValue(contentUri, "withAppendedId(...)");
                            if (Build.VERSION.SDK_INT < i4 || !hasMediaLoc3) {
                                uri = contentUri;
                            } else {
                                try {
                                    Result.Companion companion = Result.INSTANCE;
                                    objM13175constructorimpl = Result.m13175constructorimpl(MediaStore.setRequireOriginal(contentUri));
                                } catch (Throwable th3) {
                                    Result.Companion companion2 = Result.INSTANCE;
                                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
                                }
                                try {
                                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                        objM13175constructorimpl = contentUri;
                                    }
                                    uri = (Uri) objM13175constructorimpl;
                                } catch (Throwable th4) {
                                    th = th4;
                                    cursor = cursor3;
                                }
                            }
                            Intrinsics.checkNotNull(uri);
                            Uri uriToRead2 = uri;
                            try {
                                InputStream inputStreamOpenInputStream = photosOffloadHandler.context.getContentResolver().openInputStream(uriToRead2);
                                if (inputStreamOpenInputStream != null) {
                                    InputStream inputStream = inputStreamOpenInputStream;
                                    try {
                                        InputStream input = inputStream;
                                        ExifInterface exif = new ExifInterface(input);
                                        float[] ll = new float[i3];
                                        if (exif.getLatLong(ll)) {
                                            dArr2 = new double[i3];
                                            id = id3;
                                            try {
                                                dArr2[0] = ll[0];
                                                uriToRead = uriToRead2;
                                                try {
                                                    dArr2[1] = ll[1];
                                                } catch (Throwable th5) {
                                                    th2 = th5;
                                                    try {
                                                        throw th2;
                                                    } catch (Throwable th6) {
                                                        CloseableKt.closeFinally(inputStream, th2);
                                                        throw th6;
                                                    }
                                                }
                                            } catch (Throwable th7) {
                                                uriToRead = uriToRead2;
                                                th2 = th7;
                                            }
                                        } else {
                                            uriToRead = uriToRead2;
                                            id = id3;
                                            dArr2 = null;
                                        }
                                        try {
                                            CloseableKt.closeFinally(inputStream, null);
                                            dArr = dArr2;
                                        } catch (Throwable th8) {
                                            dArr = null;
                                            if (dArr == null) {
                                                cursor2 = cursor3;
                                                photos3 = photos4;
                                                scanLimit2 = scanLimit3;
                                                hasMediaLoc2 = hasMediaLoc3;
                                                z = true;
                                                i = 0;
                                                c = c2;
                                            } else {
                                                coords = dArr;
                                                id2 = id;
                                                scanLimit2 = scanLimit3;
                                                hasMediaLoc2 = hasMediaLoc3;
                                                c = c2;
                                                photos2 = photos4;
                                                cursor2 = cursor3;
                                                i = 0;
                                                z = true;
                                                try {
                                                    dist = haversine(lat, lon, coords[0], coords[1]);
                                                    if (dist <= radiusKm) {
                                                        JSONObject jSONObjectPut = new JSONObject().put("id", id2);
                                                        string = c.getString(1);
                                                        if (string == null) {
                                                            string = "";
                                                        }
                                                        p = jSONObjectPut.put(HintConstants.AUTOFILL_HINT_NAME, string);
                                                        dt = c.getLong(2);
                                                        if (dt > 0) {
                                                            try {
                                                                p.put("date", this.dateFormat.format(new Date(dt)));
                                                            } catch (Throwable th9) {
                                                                th = th9;
                                                                cursor = cursor2;
                                                            }
                                                        }
                                                        JSONObject jSONObjectPut2 = p.put("latitude", coords[0]).put("longitude", coords[1]);
                                                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                                                        String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(dist)}, 1));
                                                        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                                                        jSONObjectPut2.put("distance_km", str2);
                                                        photos3 = photos2;
                                                        try {
                                                            photos3.put(p);
                                                        } catch (Throwable th10) {
                                                            th = th10;
                                                            cursor = cursor2;
                                                        }
                                                    } else {
                                                        photos3 = photos2;
                                                    }
                                                } catch (Throwable th11) {
                                                    th = th11;
                                                    cursor = cursor2;
                                                }
                                            }
                                            photos4 = photos3;
                                            c2 = c;
                                            scanned = scanned2;
                                            i2 = i;
                                            scanLimit3 = scanLimit2;
                                            hasMediaLoc3 = hasMediaLoc2;
                                            cursor3 = cursor2;
                                            i3 = 2;
                                            i4 = 29;
                                            photosOffloadHandler = this;
                                        }
                                    } catch (Throwable th12) {
                                        uriToRead = uriToRead2;
                                        id = id3;
                                        th2 = th12;
                                    }
                                } else {
                                    uriToRead = uriToRead2;
                                    id = id3;
                                    dArr = null;
                                }
                            } catch (Throwable th13) {
                                uriToRead = uriToRead2;
                                id = id3;
                            }
                            if (dArr == null) {
                                cursor2 = cursor3;
                                photos3 = photos4;
                                scanLimit2 = scanLimit3;
                                hasMediaLoc2 = hasMediaLoc3;
                                z = true;
                                i = 0;
                                c = c2;
                            } else {
                                coords = dArr;
                                id2 = id;
                                scanLimit2 = scanLimit3;
                                hasMediaLoc2 = hasMediaLoc3;
                                c = c2;
                                photos2 = photos4;
                                cursor2 = cursor3;
                                i = 0;
                                z = true;
                                dist = haversine(lat, lon, coords[0], coords[1]);
                                if (dist <= radiusKm) {
                                    JSONObject jSONObjectPut3 = new JSONObject().put("id", id2);
                                    string = c.getString(1);
                                    if (string == null) {
                                        string = "";
                                    }
                                    p = jSONObjectPut3.put(HintConstants.AUTOFILL_HINT_NAME, string);
                                    dt = c.getLong(2);
                                    if (dt > 0) {
                                        p.put("date", this.dateFormat.format(new Date(dt)));
                                    }
                                    JSONObject jSONObjectPut4 = p.put("latitude", coords[0]).put("longitude", coords[1]);
                                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                                    String str3 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(dist)}, 1));
                                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                                    jSONObjectPut4.put("distance_km", str3);
                                    photos3 = photos2;
                                    photos3.put(p);
                                } else {
                                    photos3 = photos2;
                                }
                            }
                            photos4 = photos3;
                            c2 = c;
                            scanned = scanned2;
                            i2 = i;
                            scanLimit3 = scanLimit2;
                            hasMediaLoc3 = hasMediaLoc2;
                            cursor3 = cursor2;
                            i3 = 2;
                            i4 = 29;
                            photosOffloadHandler = this;
                        } catch (Throwable th14) {
                            th = th14;
                            cursor = cursor3;
                        }
                    } catch (Throwable th15) {
                        th = th15;
                        cursor = cursor3;
                    }
                    try {
                        throw th;
                    } catch (Throwable th16) {
                        CloseableKt.closeFinally(cursor, th);
                        throw th16;
                    }
                }
                Cursor cursor4 = cursor3;
                photos = photos4;
                scanLimit = scanLimit3;
                hasMediaLoc = hasMediaLoc3;
                try {
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor4, null);
                } catch (Throwable th17) {
                    cursor = cursor4;
                    th = th17;
                }
            } catch (Throwable th18) {
                cursor = cursor3;
                th = th18;
            }
        } else {
            photos = photos4;
            scanLimit = 500;
            hasMediaLoc = hasMediaLoc3;
        }
        if (photos.length() != 0) {
            String string2 = photos.toString(2);
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            return string2;
        }
        if (hasMediaLoc || Build.VERSION.SDK_INT < 29) {
            int scanLimit4 = scanLimit;
            if (scanned == scanLimit4) {
                str = "  (scanned the newest " + scanLimit4 + " photos; no matches in that window)";
            }
        } else {
            str = "  (GPS EXIF is redacted without the ACCESS_MEDIA_LOCATION permission; add it to AndroidManifest and request it from the user.)";
        }
        String hint = str;
        return "No photos found within " + radiusKm + "km of (" + lat + ReadableCore.listSeparatorKey + lon + ")." + hint;
    }

    private final double haversine(double lat1, double lon1, double lat2, double lon2) {
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double d = 2;
        double a = (Math.sin(dLat / d) * Math.sin(dLat / d)) + (Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) * Math.sin(dLon / d) * Math.sin(dLon / d));
        return d * 6371.0d * Math.atan2(Math.sqrt(a), Math.sqrt(((double) 1) - a));
    }
}
