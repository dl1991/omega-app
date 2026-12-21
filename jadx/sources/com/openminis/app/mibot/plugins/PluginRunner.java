package com.openminis.app.mibot.plugins;

import android.content.Context;
import com.mibot.cap.phone.setup.RootControl;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluginMarket.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/openminis/app/mibot/plugins/PluginRunner;", "", "<init>", "()V", "IDLE_NOTE", "", RootControl.KEY_START, "", "ctx", "Landroid/content/Context;", "fullName", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stop", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PluginRunner {
    public static final int $stable = 0;
    public static final String IDLE_NOTE = "未启动。DSH 插件点「启动」由 Omega 的 DSH 宿主（沙箱里的 Node 22）加载。";
    public static final PluginRunner INSTANCE = new PluginRunner();

    /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.PluginRunner$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: PluginMarket.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.plugins.PluginRunner", f = "PluginMarket.kt", i = {0, 0}, l = {546}, m = RootControl.KEY_START, n = {"ctx", "fullName"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PluginRunner.this.start(null, null, this);
        }
    }

    private PluginRunner() {
    }

    /* JADX WARN: Code duplicated, block: B:37:0x009d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object start(Context ctx, String fullName, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Context ctx2;
        Throwable th;
        Object objEnable;
        Object objM13175constructorimpl;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                InstalledPlugin p = PluginStore.INSTANCE.get(ctx, fullName);
                if (p == null) {
                    return Unit.INSTANCE;
                }
                if (!PluginAdapters.INSTANCE.hasAdapter(fullName)) {
                    PluginStore.INSTANCE.update(ctx, fullName, new Function1() { // from class: com.openminis.app.mibot.plugins.PluginRunner$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PluginRunner.start$lambda$0((InstalledPlugin) obj);
                        }
                    });
                    return Unit.INSTANCE;
                }
                PluginStore.INSTANCE.update(ctx, fullName, new Function1() { // from class: com.openminis.app.mibot.plugins.PluginRunner$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PluginRunner.start$lambda$1((InstalledPlugin) obj);
                    }
                });
                try {
                    Result.Companion companion = Result.INSTANCE;
                    PluginRunner pluginRunner = this;
                    PluginAdapters pluginAdapters = PluginAdapters.INSTANCE;
                    anonymousClass1.L$0 = ctx;
                    anonymousClass1.L$1 = fullName;
                    anonymousClass1.label = 1;
                    objEnable = pluginAdapters.enable(ctx, p, anonymousClass1);
                    if (objEnable == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ctx2 = ctx;
                    objM13175constructorimpl = Result.m13175constructorimpl((PluginAdapters.EnableResult) objEnable);
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = null;
                    }
                    final PluginAdapters.EnableResult r = (PluginAdapters.EnableResult) objM13175constructorimpl;
                    PluginStore.INSTANCE.update(ctx2, fullName, new Function1() { // from class: com.openminis.app.mibot.plugins.PluginRunner$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PluginRunner.start$lambda$3(r, (InstalledPlugin) obj);
                        }
                    });
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    ctx2 = ctx;
                    th = th2;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                break;
            case 1:
                fullName = (String) anonymousClass1.L$1;
                ctx2 = (Context) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    objEnable = $result;
                    objM13175constructorimpl = Result.m13175constructorimpl((PluginAdapters.EnableResult) objEnable);
                    break;
                } catch (Throwable th3) {
                    th = th3;
                    Result.Companion companion3 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                    objM13175constructorimpl = null;
                }
                final PluginAdapters.EnableResult r2 = (PluginAdapters.EnableResult) objM13175constructorimpl;
                PluginStore.INSTANCE.update(ctx2, fullName, new Function1() { // from class: com.openminis.app.mibot.plugins.PluginRunner$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PluginRunner.start$lambda$3(r2, (InstalledPlugin) obj);
                    }
                });
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InstalledPlugin start$lambda$0(InstalledPlugin it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((7039 & 1) != 0 ? it.fullName : null, (7039 & 2) != 0 ? it.id : null, (7039 & 4) != 0 ? it.installedAt : 0L, (7039 & 8) != 0 ? it.pushedAt : 0L, (7039 & 16) != 0 ? it.ref : null, (7039 & 32) != 0 ? it.dir : null, (7039 & 64) != 0 ? it.sizeBytes : 0L, (7039 & 128) != 0 ? it.status : PluginStatus.IDLE, (7039 & 256) != 0 ? it.perms : null, (7039 & 512) != 0 ? it.conversion : null, (7039 & 1024) != 0 ? it.note : IDLE_NOTE, (7039 & 2048) != 0 ? it.host : null, (7039 & 4096) != 0 ? it.toolPolicy : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InstalledPlugin start$lambda$1(InstalledPlugin it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((7039 & 1) != 0 ? it.fullName : null, (7039 & 2) != 0 ? it.id : null, (7039 & 4) != 0 ? it.installedAt : 0L, (7039 & 8) != 0 ? it.pushedAt : 0L, (7039 & 16) != 0 ? it.ref : null, (7039 & 32) != 0 ? it.dir : null, (7039 & 64) != 0 ? it.sizeBytes : 0L, (7039 & 128) != 0 ? it.status : PluginStatus.PREPARING, (7039 & 256) != 0 ? it.perms : null, (7039 & 512) != 0 ? it.conversion : null, (7039 & 1024) != 0 ? it.note : "审核源码并注册模型…", (7039 & 2048) != 0 ? it.host : null, (7039 & 4096) != 0 ? it.toolPolicy : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InstalledPlugin start$lambda$3(PluginAdapters.EnableResult $r, InstalledPlugin it) {
        String str;
        Intrinsics.checkNotNullParameter(it, "it");
        if ($r == null) {
            return it.copy((7039 & 1) != 0 ? it.fullName : null, (7039 & 2) != 0 ? it.id : null, (7039 & 4) != 0 ? it.installedAt : 0L, (7039 & 8) != 0 ? it.pushedAt : 0L, (7039 & 16) != 0 ? it.ref : null, (7039 & 32) != 0 ? it.dir : null, (7039 & 64) != 0 ? it.sizeBytes : 0L, (7039 & 128) != 0 ? it.status : PluginStatus.IDLE, (7039 & 256) != 0 ? it.perms : null, (7039 & 512) != 0 ? it.conversion : null, (7039 & 1024) != 0 ? it.note : "适配失败", (7039 & 2048) != 0 ? it.host : null, (7039 & 4096) != 0 ? it.toolPolicy : null);
        }
        if ($r.getOk()) {
            return it.copy((7039 & 1) != 0 ? it.fullName : null, (7039 & 2) != 0 ? it.id : null, (7039 & 4) != 0 ? it.installedAt : 0L, (7039 & 8) != 0 ? it.pushedAt : 0L, (7039 & 16) != 0 ? it.ref : null, (7039 & 32) != 0 ? it.dir : null, (7039 & 64) != 0 ? it.sizeBytes : 0L, (7039 & 128) != 0 ? it.status : PluginStatus.RUNNING, (7039 & 256) != 0 ? it.perms : null, (7039 & 512) != 0 ? it.conversion : null, (7039 & 1024) != 0 ? it.note : "运行中 · " + $r.getModels() + " 个模型（Kilo 免费池，来自插件）· " + $r.getProbe(), (7039 & 2048) != 0 ? it.host : null, (7039 & 4096) != 0 ? it.toolPolicy : null);
        }
        PluginStatus pluginStatus = PluginStatus.IDLE;
        String probe = $r.getProbe();
        if ($r.getModels() > 0) {
            str = "（已注册 " + $r.getModels() + " 个模型）";
        } else {
            str = "";
        }
        return it.copy((7039 & 1) != 0 ? it.fullName : null, (7039 & 2) != 0 ? it.id : null, (7039 & 4) != 0 ? it.installedAt : 0L, (7039 & 8) != 0 ? it.pushedAt : 0L, (7039 & 16) != 0 ? it.ref : null, (7039 & 32) != 0 ? it.dir : null, (7039 & 64) != 0 ? it.sizeBytes : 0L, (7039 & 128) != 0 ? it.status : pluginStatus, (7039 & 256) != 0 ? it.perms : null, (7039 & 512) != 0 ? it.conversion : null, (7039 & 1024) != 0 ? it.note : "未运行：" + probe + str, (7039 & 2048) != 0 ? it.host : null, (7039 & 4096) != 0 ? it.toolPolicy : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InstalledPlugin stop$lambda$4(String $fullName, InstalledPlugin it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((7039 & 1) != 0 ? it.fullName : null, (7039 & 2) != 0 ? it.id : null, (7039 & 4) != 0 ? it.installedAt : 0L, (7039 & 8) != 0 ? it.pushedAt : 0L, (7039 & 16) != 0 ? it.ref : null, (7039 & 32) != 0 ? it.dir : null, (7039 & 64) != 0 ? it.sizeBytes : 0L, (7039 & 128) != 0 ? it.status : PluginStatus.IDLE, (7039 & 256) != 0 ? it.perms : null, (7039 & 512) != 0 ? it.conversion : null, (7039 & 1024) != 0 ? it.note : PluginAdapters.INSTANCE.hasAdapter($fullName) ? "已停用适配（模型仍在服务商列表，可在那里删除）" : IDLE_NOTE, (7039 & 2048) != 0 ? it.host : null, (7039 & 4096) != 0 ? it.toolPolicy : null);
    }

    public final void stop(Context ctx, final String fullName) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        PluginStore.INSTANCE.update(ctx, fullName, new Function1() { // from class: com.openminis.app.mibot.plugins.PluginRunner$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PluginRunner.stop$lambda$4(fullName, (InstalledPlugin) obj);
            }
        });
    }
}
