package com.openminis.app.ui.chat;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import com.openminis.app.deeplink.DeepLinkAction;
import com.openminis.app.deeplink.DeepLinkHandler;
import com.openminis.app.sandbox.PRootKernel;
import com.openminis.app.ui.browser.BrowserExternalSchemeHandler;
import com.openminis.app.ui.sandbox.FileItem;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ChatLinkResolver.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nJ0\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002J0\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002J\u001b\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\u0006\u0010\u0012\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u0013J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0007¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/ui/chat/ChatLinkResolver;", "", "<init>", "()V", "resolve", "Lcom/openminis/app/ui/chat/ChatLinkAction;", "rawUrl", "", "sessionId", "context", "Landroid/content/Context;", "sandboxFolderLinuxPath", "raw", "scheme", "resolveSandboxFile", "Ljava/io/File;", "minisPathCandidates", "", "strippedPath", "minisPathCandidates$app_githubDebug", "dispatchDeepLink", "", "originalUrl", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class ChatLinkResolver {
    public static final int $stable = 0;
    public static final ChatLinkResolver INSTANCE = new ChatLinkResolver();

    private ChatLinkResolver() {
    }

    public static /* synthetic */ ChatLinkAction resolve$default(ChatLinkResolver chatLinkResolver, String str, String str2, Context context, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            context = null;
        }
        return chatLinkResolver.resolve(str, str2, context);
    }

    public final ChatLinkAction resolve(String rawUrl, String sessionId, Context context) {
        Object obj;
        String scheme;
        String it;
        FileItem it2;
        String scheme2;
        Intrinsics.checkNotNullParameter(rawUrl, "rawUrl");
        String trimmed = StringsKt.trim(rawUrl).toString();
        if (trimmed.length() == 0) {
            return new ChatLinkAction.Web(rawUrl);
        }
        try {
            Result.Companion companion = Result.Companion;
            ChatLinkResolver chatLinkResolver = this;
            obj = Result.constructor-impl(Uri.parse(trimmed));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        Uri uri = (Uri) obj;
        if (uri == null || (scheme2 = uri.getScheme()) == null) {
            scheme = null;
        } else {
            scheme = scheme2.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(scheme, "toLowerCase(...)");
        }
        if (Intrinsics.areEqual(scheme, "minis")) {
            DeepLinkAction action = DeepLinkHandler.INSTANCE.parse(uri);
            if (!(action instanceof DeepLinkAction.Unknown)) {
                return new ChatLinkAction.DeepLink(action);
            }
        }
        File hostFile = resolveSandboxFile(trimmed, scheme, sessionId, context);
        Log.w("ChatLinkDiag", "resolve url=" + StringsKt.take(trimmed, 200) + " sid=" + sessionId + " hostFile=" + (hostFile != null ? hostFile.getAbsolutePath() : null) + " exists=" + (hostFile != null ? Boolean.valueOf(hostFile.exists()) : null));
        if (hostFile != null && hostFile.exists() && !hostFile.isDirectory() && (it2 = FileItem.Companion.from(hostFile)) != null) {
            return new ChatLinkAction.SandboxFile(it2);
        }
        if (hostFile == null || !hostFile.isDirectory() || (it = sandboxFolderLinuxPath(trimmed, scheme, sessionId, context)) == null) {
            return BrowserExternalSchemeHandler.INSTANCE.shouldHandleExternally(trimmed) ? new ChatLinkAction.ExternalApp(trimmed) : new ChatLinkAction.Web(trimmed);
        }
        return new ChatLinkAction.SandboxFolder(it);
    }

    private static final boolean sandboxFolderLinuxPath$isDir(String $sessionId, Context $context, String linuxPath) {
        File fileResolveHostPath = ($sessionId == null || $context == null) ? PRootKernel.INSTANCE.resolveHostPath(linuxPath) : PRootKernel.INSTANCE.resolveSessionHostPath($sessionId, linuxPath, $context);
        return fileResolveHostPath != null && fileResolveHostPath.isDirectory();
    }

    private final String sandboxFolderLinuxPath(String raw, String scheme, String sessionId, Context context) {
        Iterable iterableEmptyList;
        Object element$iv;
        String it;
        String str = "/";
        int i = 2;
        boolean z = false;
        if (Intrinsics.areEqual(scheme, "minis")) {
            Iterable $this$map$iv = minisPathCandidates$app_githubDebug(StringsKt.substringBefore$default(StringsKt.removePrefix(raw, "minis://"), '?', (String) null, 2, (Object) null));
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                String it2 = (String) item$iv$iv;
                if (!StringsKt.startsWith$default(it2, "/", z, i, (Object) null)) {
                    it2 = "/var/minis/" + it2;
                }
                destination$iv$iv.add(it2);
                i = 2;
                z = false;
            }
            iterableEmptyList = (List) destination$iv$iv;
        } else if (scheme == null) {
            Iterable $this$filter$iv = CollectionsKt.listOf(raw);
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                String it3 = (String) element$iv$iv;
                if (StringsKt.startsWith$default(it3, "/", false, 2, (Object) null)) {
                    destination$iv$iv2.add(element$iv$iv);
                }
            }
            iterableEmptyList = (List) destination$iv$iv2;
        } else {
            iterableEmptyList = CollectionsKt.emptyList();
        }
        Iterable candidates = iterableEmptyList;
        Iterable $this$firstOrNull$iv = candidates;
        Iterator it4 = $this$firstOrNull$iv.iterator();
        do {
            if (!it4.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it4.next();
            it = (String) element$iv;
        } while (!sandboxFolderLinuxPath$isDir(sessionId, context, it));
        String str2 = (String) element$iv;
        if (str2 == null) {
            return null;
        }
        String strTrimEnd = StringsKt.trimEnd(str2, new char[]{'/'});
        if (strTrimEnd == null) {
            return null;
        }
        String str3 = strTrimEnd;
        if (!(str3.length() == 0)) {
            str = str3;
        }
        return str;
    }

    private static final File resolveSandboxFile$lookup(String $sessionId, Context $context, String linuxPath) {
        if ($sessionId != null && $context != null) {
            return PRootKernel.INSTANCE.resolveSessionHostPath($sessionId, linuxPath, $context);
        }
        return PRootKernel.INSTANCE.resolveHostPath(linuxPath);
    }

    private final File resolveSandboxFile(String raw, String scheme, final String sessionId, final Context context) {
        Object element$iv;
        File it;
        if (Intrinsics.areEqual(scheme, "minis")) {
            String stripped = StringsKt.substringBefore$default(StringsKt.removePrefix(raw, "minis://"), '?', (String) null, 2, (Object) null);
            Sequence $this$firstOrNull$iv = SequencesKt.map(CollectionsKt.asSequence(minisPathCandidates$app_githubDebug(stripped)), new Function1() { // from class: com.openminis.app.ui.chat.ChatLinkResolver$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return ChatLinkResolver.resolveSandboxFile$lambda$7(sessionId, context, (String) obj);
                }
            });
            Iterator it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it2.next();
                it = (File) element$iv;
            } while (!(it != null && it.exists()));
            File file = (File) element$iv;
            if (file != null) {
                return file;
            }
            String it3 = (String) CollectionsKt.first(minisPathCandidates$app_githubDebug(stripped));
            if (!StringsKt.startsWith$default(it3, "/", false, 2, (Object) null)) {
                it3 = "/var/minis/" + it3;
            }
            return resolveSandboxFile$lookup(sessionId, context, it3);
        }
        if (Intrinsics.areEqual(scheme, "file")) {
            String path = StringsKt.substringBefore$default(StringsKt.removePrefix(raw, "file://"), '?', (String) null, 2, (Object) null);
            if (path.length() == 0) {
                return null;
            }
            return new File(URLDecoder.decode(path, "UTF-8"));
        }
        if (scheme == null && StringsKt.startsWith$default(raw, "/", false, 2, (Object) null)) {
            return resolveSandboxFile$lookup(sessionId, context, raw);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File resolveSandboxFile$lambda$7(String $sessionId, Context $context, String candidate) {
        Intrinsics.checkNotNullParameter(candidate, "candidate");
        String linuxPath = StringsKt.startsWith$default(candidate, "/", false, 2, (Object) null) ? candidate : "/var/minis/" + candidate;
        return resolveSandboxFile$lookup($sessionId, $context, linuxPath);
    }

    private static final String minisPathCandidates$decodeOnce(String s) {
        if (!StringsKt.contains$default(s, '%', false, 2, (Object) null)) {
            return s;
        }
        ByteArrayOutputStream out = new ByteArrayOutputStream(s.length());
        int i = 0;
        while (i < s.length()) {
            char c = s.charAt(i);
            if (c == '%' && i + 2 < s.length()) {
                String hex = s.substring(i + 1, i + 3);
                Intrinsics.checkNotNullExpressionValue(hex, "substring(...)");
                Integer intOrNull = StringsKt.toIntOrNull(hex, 16);
                if (intOrNull != null) {
                    out.write(intOrNull.intValue());
                    i += 3;
                }
            }
            byte[] bytes = String.valueOf(c).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            out.write(bytes);
            i++;
        }
        byte[] byteArray = out.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return new String(byteArray, Charsets.UTF_8);
    }

    public final List<String> minisPathCandidates$app_githubDebug(String strippedPath) {
        Intrinsics.checkNotNullParameter(strippedPath, "strippedPath");
        String once = minisPathCandidates$decodeOnce(strippedPath);
        List<String> listMutableListOf = CollectionsKt.mutableListOf(new String[]{once});
        String twice = minisPathCandidates$decodeOnce(once);
        if (!Intrinsics.areEqual(twice, once)) {
            listMutableListOf.add(twice);
        }
        return listMutableListOf;
    }

    public final void dispatchDeepLink(Context context, String originalUrl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(originalUrl, "originalUrl");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(originalUrl));
        intent.setPackage(context.getPackageName());
        intent.addFlags(268435456);
        try {
            Result.Companion companion = Result.Companion;
            ChatLinkResolver chatLinkResolver = this;
            context.startActivity(intent);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }
}
