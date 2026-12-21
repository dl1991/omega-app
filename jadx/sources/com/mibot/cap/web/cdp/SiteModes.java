package com.mibot.cap.web.cdp;

import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: SiteModes.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\tJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\fJ\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u0011J\b\u0010\u0012\u001a\u00020\u000fH\u0002R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/mibot/cap/web/cdp/SiteModes;", "", "dir", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "file", "mobile", "Ljava/util/LinkedHashSet;", "", "Lkotlin/collections/LinkedHashSet;", "isMobile", "", "host", "set", "", "mobileSites", "", "save", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SiteModes {

    @Deprecated
    public static final String FILE = "site_modes.json";
    private final File file;
    private final LinkedHashSet<String> mobile;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public SiteModes(File dir) {
        String p0;
        String it;
        Intrinsics.checkNotNullParameter(dir, "dir");
        this.file = new File(dir, FILE);
        this.mobile = new LinkedHashSet<>();
        try {
            Result.Companion companion = Result.INSTANCE;
            SiteModes $this$_init__u24lambda_u242 = this;
            if ($this$_init__u24lambda_u242.file.isFile()) {
                JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(FilesKt.readText$default($this$_init__u24lambda_u242.file, null, 1, null));
                Iterable iterable = toJsonElement instanceof JsonArray ? (JsonArray) toJsonElement : null;
                if (iterable != null) {
                    Iterable $this$forEach$iv = iterable;
                    for (Object element$iv : $this$forEach$iv) {
                        JsonElement e = (JsonElement) element$iv;
                        JsonPrimitive jsonPrimitive = e instanceof JsonPrimitive ? (JsonPrimitive) e : null;
                        if (jsonPrimitive != null && (p0 = JsonElementKt.getContentOrNull(jsonPrimitive)) != null && (it = Companion.key(p0)) != null) {
                            $this$_init__u24lambda_u242.mobile.add(it);
                        }
                    }
                }
            }
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final synchronized boolean isMobile(String host) {
        if (host != null) {
            String h = Companion.key(host);
            if (h != null) {
                while (!this.mobile.contains(h)) {
                    int dot = StringsKt.indexOf$default((CharSequence) h, '.', 0, false, 6, (Object) null);
                    if (dot < 0) {
                        return false;
                    }
                    String strSubstring = h.substring(dot + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    h = strSubstring;
                }
                return true;
            }
        }
        return false;
    }

    public final synchronized void set(String host, boolean mobile) {
        Intrinsics.checkNotNullParameter(host, "host");
        final String k = Companion.key(host);
        if (k == null) {
            return;
        }
        if (mobile) {
            this.mobile.add(k);
        } else {
            CollectionsKt.removeAll(this.mobile, new Function1() { // from class: com.mibot.cap.web.cdp.SiteModes$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(SiteModes.set$lambda$4(k, (String) obj));
                }
            });
        }
        save();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean set$lambda$4(String $k, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual($k, it) || StringsKt.endsWith$default($k, new StringBuilder().append(".").append(it).toString(), false, 2, (Object) null);
    }

    public final synchronized List<String> mobileSites() {
        return CollectionsKt.toList(this.mobile);
    }

    private final void save() {
        try {
            Result.Companion companion = Result.INSTANCE;
            SiteModes $this$save_u24lambda_u246 = this;
            File parentFile = $this$save_u24lambda_u246.file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            File tmp = new File($this$save_u24lambda_u246.file.getPath() + ".tmp");
            Iterable $this$map$iv = $this$save_u24lambda_u246.mobile;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                String p0 = (String) item$iv$iv;
                destination$iv$iv.add(JsonElementKt.JsonPrimitive(p0));
            }
            FilesKt.writeText$default(tmp, new JsonArray((List) destination$iv$iv).toString(), null, 2, null);
            if (!tmp.renameTo($this$save_u24lambda_u246.file)) {
                FilesKt.writeText$default($this$save_u24lambda_u246.file, FilesKt.readText$default(tmp, null, 1, null), null, 2, null);
                tmp.delete();
            }
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: compiled from: SiteModes.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/mibot/cap/web/cdp/SiteModes$Companion;", "", "<init>", "()V", "FILE", "", "key", "host", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String key(String host) {
            Intrinsics.checkNotNullParameter(host, "host");
            String lowerCase = StringsKt.trimEnd(StringsKt.trim((CharSequence) host).toString(), '.').toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String it = StringsKt.removePrefix(lowerCase, (CharSequence) "www.");
            if ((!(it.length() > 0) || StringsKt.contains$default((CharSequence) it, ' ', false, 2, (Object) null) || StringsKt.contains$default((CharSequence) it, IOUtils.DIR_SEPARATOR_UNIX, false, 2, (Object) null)) ? false : true) {
                return it;
            }
            return null;
        }
    }
}
