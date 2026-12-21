package com.openminis.app.mibot.mail;

import android.content.Context;
import com.openminis.app.sandbox.NativeOffloadHandler;
import com.openminis.app.sandbox.NativeOffloadRequest;
import com.openminis.app.sandbox.NativeOffloadResult;
import com.openminis.app.sandbox.RootfsManager;
import java.io.File;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: MailCli.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/mibot/mail/MailOffloadHandler;", "Lcom/openminis/app/sandbox/NativeOffloadHandler;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "handle", "Lcom/openminis/app/sandbox/NativeOffloadResult;", "request", "Lcom/openminis/app/sandbox/NativeOffloadRequest;", "guestFile", "Ljava/io/File;", "path", "", "cwd", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MailOffloadHandler implements NativeOffloadHandler {
    public static final int $stable = 8;
    private final Context context;

    public MailOffloadHandler(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File handle$lambda$0(MailOffloadHandler this$0, NativeOffloadRequest $request, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return this$0.guestFile(path, $request.getCwd());
    }

    @Override // com.openminis.app.sandbox.NativeOffloadHandler
    public NativeOffloadResult handle(final NativeOffloadRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Pair<Integer, String> pairRun = MailCli.INSTANCE.run(this.context, CollectionsKt.drop(request.getArgv(), 1), new Function1() { // from class: com.openminis.app.mibot.mail.MailOffloadHandler$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MailOffloadHandler.handle$lambda$0(this.f$0, request, (String) obj);
            }
        });
        return new NativeOffloadResult(pairRun.getFirst().intValue(), ((Object) pairRun.getSecond()) + StringUtils.LF);
    }

    private final File guestFile(String path, String cwd) {
        String abs = StringsKt.startsWith$default(path, "/", false, 2, (Object) null) ? path : StringsKt.trimEnd(cwd, IOUtils.DIR_SEPARATOR_UNIX) + "/" + path;
        return new File(RootfsManager.INSTANCE.getInstance(this.context).getRootfsDir(), StringsKt.trimStart(abs, IOUtils.DIR_SEPARATOR_UNIX));
    }
}
