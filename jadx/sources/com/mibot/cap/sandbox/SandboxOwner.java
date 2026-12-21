package com.mibot.cap.sandbox;

import android.content.Context;
import com.mibot.core.workspace.SandboxTree;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SandboxOwner.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \n2\u00020\u0001:\u0001\nR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/mibot/cap/sandbox/SandboxOwner;", "", "sandboxState", "Lcom/mibot/cap/sandbox/SandboxState;", "getSandboxState", "()Lcom/mibot/cap/sandbox/SandboxState;", "sandboxTree", "Lcom/mibot/core/workspace/SandboxTree;", "getSandboxTree", "()Lcom/mibot/core/workspace/SandboxTree;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SandboxOwner {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    SandboxState getSandboxState();

    SandboxTree getSandboxTree();

    /* JADX INFO: compiled from: SandboxOwner.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/cap/sandbox/SandboxOwner$Companion;", "", "<init>", "()V", "of", "Lcom/mibot/cap/sandbox/SandboxOwner;", "context", "Landroid/content/Context;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final SandboxOwner of(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Object applicationContext = context.getApplicationContext();
            SandboxOwner sandboxOwner = applicationContext instanceof SandboxOwner ? (SandboxOwner) applicationContext : null;
            if (sandboxOwner == null) {
                throw new IllegalStateException(("the Application (" + context.getApplicationContext().getClass().getName() + ") must implement SandboxOwner to give the sandbox's shared state").toString());
            }
            return sandboxOwner;
        }
    }
}
