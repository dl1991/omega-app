package com.openminis.app.ui;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import coil.ImageLoader;
import coil.decode.DataSource;
import coil.decode.ImageSources;
import coil.fetch.FetchResult;
import coil.fetch.Fetcher;
import coil.fetch.SourceResult;
import coil.key.Keyer;
import coil.request.Options;
import com.omegabot.core.OmegaControl;
import com.openminis.app.sandbox.PRootKernel;
import com.openminis.app.sandbox.SessionMounts;
import java.io.File;
import java.io.FileNotFoundException;
import java.net.URLDecoder;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import okio.Okio;

/* JADX INFO: compiled from: MinisImageFetcher.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0005\u000e\u000f\u0010\u0011\u0012B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/ui/MinisImageFetcher;", "Lcoil/fetch/Fetcher;", "uri", "", "options", "Lcoil/request/Options;", "<init>", "(Ljava/lang/String;Lcoil/request/Options;)V", "fetch", "Lcoil/fetch/FetchResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "guessMimeType", "file", "Ljava/io/File;", "Factory", "UriFactory", "MtimeKeyer", "StringMtimeKeyer", "Companion", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
public final class MinisImageFetcher implements Fetcher {
    public static final String SESSION_PARAM = "minis.sessionId";
    private static final String TAG = "MinisImageFetcher";
    private final Options options;
    private final String uri;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public MinisImageFetcher(String uri, Options options) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(options, "options");
        this.uri = uri;
        this.options = options;
    }

    public Object fetch(Continuation<? super FetchResult> continuation) throws FileNotFoundException {
        String sessionId = INSTANCE.sessionOf$app_githubDebug(this.uri, (String) this.options.getParameters().value(SESSION_PARAM));
        File hostFile = INSTANCE.resolve$app_githubDebug(this.options.getContext(), this.uri, sessionId);
        if (hostFile == null || !hostFile.isFile()) {
            throw new FileNotFoundException("File not found: " + this.uri + " (session=" + (sessionId == null ? "-" : sessionId) + ")");
        }
        return new SourceResult(ImageSources.create(Okio.buffer(Okio.source(hostFile)), this.options.getContext()), guessMimeType(hostFile), DataSource.DISK);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x004d A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x0068 A[ORIG_RETURN, RETURN] */
    private final String guessMimeType(File file) {
        String lowerCase = FilesKt.getExtension(file).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase) {
            case "bmp":
                return "image/bmp";
            case "gif":
                return "image/gif";
            case "jpg":
                return "image/jpeg";
            case "png":
                return "image/png";
            case "svg":
                return "image/svg+xml";
            case "jpeg":
                return "image/jpeg";
            case "webp":
                return "image/webp";
            default:
                return null;
        }
    }

    /* JADX INFO: compiled from: MinisImageFetcher.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\"\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/openminis/app/ui/MinisImageFetcher$Factory;", "Lcoil/fetch/Fetcher$Factory;", "", "<init>", "()V", "create", "Lcoil/fetch/Fetcher;", "data", "options", "Lcoil/request/Options;", "imageLoader", "Lcoil/ImageLoader;", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    public static final class Factory implements Fetcher.Factory<String> {
        public static final int $stable = 0;

        public Fetcher create(String data, Options options, ImageLoader imageLoader) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
            if (StringsKt.startsWith$default(data, "minis://", false, 2, (Object) null)) {
                return new MinisImageFetcher(data, options);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: MinisImageFetcher.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\"\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/openminis/app/ui/MinisImageFetcher$UriFactory;", "Lcoil/fetch/Fetcher$Factory;", "Landroid/net/Uri;", "<init>", "()V", "create", "Lcoil/fetch/Fetcher;", "data", "options", "Lcoil/request/Options;", "imageLoader", "Lcoil/ImageLoader;", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    public static final class UriFactory implements Fetcher.Factory<Uri> {
        public static final int $stable = 0;

        public Fetcher create(Uri data, Options options, ImageLoader imageLoader) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
            if (!Intrinsics.areEqual(data.getScheme(), "minis")) {
                return null;
            }
            String string = data.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new MinisImageFetcher(string, options);
        }
    }

    /* JADX INFO: compiled from: MinisImageFetcher.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/openminis/app/ui/MinisImageFetcher$MtimeKeyer;", "Lcoil/key/Keyer;", "Landroid/net/Uri;", "<init>", "()V", "key", "", "data", "options", "Lcoil/request/Options;", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    public static final class MtimeKeyer implements Keyer<Uri> {
        public static final int $stable = 0;

        public String key(Uri data, Options options) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(options, "options");
            if (!Intrinsics.areEqual(data.getScheme(), "minis")) {
                return null;
            }
            Companion companion = MinisImageFetcher.INSTANCE;
            Context context = options.getContext();
            String string = data.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return companion.composeMtimeKey(context, string, (String) options.getParameters().value(MinisImageFetcher.SESSION_PARAM));
        }
    }

    /* JADX INFO: compiled from: MinisImageFetcher.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/openminis/app/ui/MinisImageFetcher$StringMtimeKeyer;", "Lcoil/key/Keyer;", "", "<init>", "()V", "key", "data", "options", "Lcoil/request/Options;", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    public static final class StringMtimeKeyer implements Keyer<String> {
        public static final int $stable = 0;

        public String key(String data, Options options) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(options, "options");
            if (StringsKt.startsWith$default(data, "minis://", false, 2, (Object) null)) {
                return MinisImageFetcher.INSTANCE.composeMtimeKey(options.getContext(), data, (String) options.getParameters().value(MinisImageFetcher.SESSION_PARAM));
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: MinisImageFetcher.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0002J!\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0002\b\rJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005H\u0002J)\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0002\b\u0014J)\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0002\b\u0014J,\u0010\u0016\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/ui/MinisImageFetcher$Companion;", "", "<init>", "()V", "TAG", "", "SESSION_PARAM", "composeMtimeKey", "context", "Landroid/content/Context;", "uri", "paramSession", "sessionOf", "sessionOf$app_githubDebug", "isSafeSessionId", "", "id", "resolve", "Ljava/io/File;", "sessionId", "resolve$app_githubDebug", "filesDir", "searchSessions", "sub", "rest", "exclude", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String composeMtimeKey(Context context, String uri, String paramSession) {
            String sessionId = sessionOf$app_githubDebug(uri, paramSession);
            long mtime = 0;
            try {
                File fileResolve$app_githubDebug = resolve$app_githubDebug(context, uri, sessionId);
                if (fileResolve$app_githubDebug != null) {
                    mtime = fileResolve$app_githubDebug.lastModified();
                }
            } catch (Throwable th) {
            }
            return (sessionId == null || paramSession == null || sessionOf$app_githubDebug(uri, null) != null) ? uri + "?mt=" + mtime : uri + "?mt=" + mtime + "&s=" + sessionId;
        }

        public final String sessionOf$app_githubDebug(String uri, String paramSession) {
            Object obj;
            Intrinsics.checkNotNullParameter(uri, "uri");
            String query = StringsKt.substringAfter(uri, '?', "");
            if (query.length() > 0) {
                for (String pair : StringsKt.split$default(query, new char[]{'&'}, false, 0, 6, (Object) null)) {
                    String k = StringsKt.substringBefore$default(pair, '=', (String) null, 2, (Object) null);
                    if (Intrinsics.areEqual(k, "session") || Intrinsics.areEqual(k, "sessionId")) {
                        try {
                            Result.Companion companion = Result.Companion;
                            Companion companion2 = this;
                            obj = Result.constructor-impl(URLDecoder.decode(StringsKt.substringAfter(pair, '=', ""), "UTF-8"));
                        } catch (Throwable th) {
                            Result.Companion companion3 = Result.Companion;
                            obj = Result.constructor-impl(ResultKt.createFailure(th));
                        }
                        if (Result.isFailure-impl(obj)) {
                            obj = null;
                        }
                        String v = (String) obj;
                        String str = v;
                        if (!(str == null || StringsKt.isBlank(str)) && isSafeSessionId(v)) {
                            return v;
                        }
                    }
                }
            }
            if (paramSession == null) {
                return null;
            }
            if (!StringsKt.isBlank(paramSession) && MinisImageFetcher.INSTANCE.isSafeSessionId(paramSession)) {
                return paramSession;
            }
            return null;
        }

        private final boolean isSafeSessionId(String id) {
            return (Intrinsics.areEqual(id, ".") || Intrinsics.areEqual(id, "..") || StringsKt.contains$default(id, '/', false, 2, (Object) null) || StringsKt.contains$default(id, '\\', false, 2, (Object) null)) ? false : true;
        }

        public final File resolve$app_githubDebug(Context context, String uri, String sessionId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            File filesDir = context.getFilesDir();
            Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
            return resolve$app_githubDebug(filesDir, uri, sessionId);
        }

        public final File resolve$app_githubDebug(File filesDir, String uri, String sessionId) {
            String decoded;
            boolean z;
            Intrinsics.checkNotNullParameter(filesDir, "filesDir");
            Intrinsics.checkNotNullParameter(uri, "uri");
            String stripped = StringsKt.substringBefore$default(StringsKt.removePrefix(uri, "minis://"), '?', (String) null, 2, (Object) null);
            try {
                decoded = URLDecoder.decode(stripped, "UTF-8");
            } catch (Throwable th) {
                decoded = stripped;
            }
            Intrinsics.checkNotNull(decoded);
            Iterable $this$any$iv = StringsKt.split$default(decoded, new char[]{'/'}, false, 0, 6, (Object) null);
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        if (Intrinsics.areEqual((String) element$iv, "..")) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
            } else {
                z = false;
            }
            if (z) {
                return null;
            }
            String linuxPath = "/var/minis/" + decoded;
            String sub = StringsKt.substringBefore$default(decoded, '/', (String) null, 2, (Object) null);
            String rest = StringsKt.substringAfter(decoded, '/', "");
            if (PRootKernel.INSTANCE.isPerSessionPath(linuxPath)) {
                if (sessionId != null) {
                    File it2 = SessionMounts.INSTANCE.sessionDir(filesDir, sessionId, sub);
                    if (!(rest.length() == 0)) {
                        it2 = new File(it2, rest);
                    }
                    if (it2.isFile()) {
                        return it2;
                    }
                }
                File it3 = PRootKernel.INSTANCE.resolveHostPath(linuxPath);
                if (it3 != null) {
                    File it4 = it3.isFile() ? it3 : null;
                    if (it4 != null) {
                        return it4;
                    }
                }
                return searchSessions(filesDir, sub, rest, sessionId);
            }
            if (SessionMounts.INSTANCE.getGLOBAL_SUBDIRS().contains(sub)) {
                File f = new File(filesDir, "minis-global/" + decoded);
                if (f.isFile()) {
                    return f;
                }
            }
            return PRootKernel.INSTANCE.resolveHostPath(linuxPath);
        }

        private final File searchSessions(File filesDir, final String sub, final String rest, final String exclude) {
            Object maxElem$iv;
            File parentFile;
            String name = null;
            if (rest.length() == 0) {
                return null;
            }
            Object[] $this$orEmpty$iv = new File(filesDir, "minis-sessions").listFiles();
            if ($this$orEmpty$iv == null) {
                $this$orEmpty$iv = new File[0];
            }
            Sequence $this$maxByOrNull$iv = SequencesKt.filter(SequencesKt.map(SequencesKt.filter(ArraysKt.asSequence($this$orEmpty$iv), new Function1() { // from class: com.openminis.app.ui.MinisImageFetcher$Companion$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(MinisImageFetcher.Companion.searchSessions$lambda$6(exclude, (File) obj));
                }
            }), new Function1() { // from class: com.openminis.app.ui.MinisImageFetcher$Companion$$ExternalSyntheticLambda1
                public final Object invoke(Object obj) {
                    return MinisImageFetcher.Companion.searchSessions$lambda$7(sub, rest, (File) obj);
                }
            }), new Function1() { // from class: com.openminis.app.ui.MinisImageFetcher$Companion$$ExternalSyntheticLambda2
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(MinisImageFetcher.Companion.searchSessions$lambda$8((File) obj));
                }
            });
            Iterator iterator$iv = $this$maxByOrNull$iv.iterator();
            if (iterator$iv.hasNext()) {
                maxElem$iv = iterator$iv.next();
                if (iterator$iv.hasNext()) {
                    File it = (File) maxElem$iv;
                    long maxValue$iv = it.lastModified();
                    do {
                        Object e$iv = iterator$iv.next();
                        File it2 = (File) e$iv;
                        long v$iv = it2.lastModified();
                        if (maxValue$iv < v$iv) {
                            maxElem$iv = e$iv;
                            maxValue$iv = v$iv;
                        }
                    } while (iterator$iv.hasNext());
                }
            } else {
                maxElem$iv = null;
            }
            File hit = (File) maxElem$iv;
            if (hit != null) {
                File parentFile2 = hit.getParentFile();
                if (parentFile2 != null && (parentFile = parentFile2.getParentFile()) != null) {
                    name = parentFile.getName();
                }
                Log.i(MinisImageFetcher.TAG, "orphan link " + sub + "/" + rest + " found by search in " + name);
            }
            return hit;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean searchSessions$lambda$6(String $exclude, File it) {
            return !Intrinsics.areEqual(it.getName(), $exclude);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final File searchSessions$lambda$7(String $sub, String $rest, File it) {
            return new File(it, $sub + "/" + $rest);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean searchSessions$lambda$8(File it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.isFile();
        }
    }
}
