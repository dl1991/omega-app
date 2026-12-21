package com.openminis.app.mibot.gateway;

import android.content.Context;
import android.content.SharedPreferences;
import com.openminis.app.MinisApp;
import com.openminis.app.data.model.ImageEndpointMode;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderCredential;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ProviderType;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.ui.chat.SendReturnMode;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Gateway.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/mibot/gateway/GatewayDemo;", "", "<init>", "()V", "seed", "", "ctx", "Landroid/content/Context;", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class GatewayDemo {
    public static final int $stable = 0;
    public static final GatewayDemo INSTANCE = new GatewayDemo();

    private GatewayDemo() {
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005f A[Catch: all -> 0x01b4, TRY_ENTER, TryCatch #1 {all -> 0x01b4, blocks: (B:11:0x0021, B:14:0x0036, B:38:0x00a3, B:39:0x0138, B:41:0x013e, B:45:0x0149, B:21:0x005f, B:22:0x0063), top: B:58:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0069 A[Catch: all -> 0x0058, TRY_ENTER, TryCatch #2 {all -> 0x0058, blocks: (B:16:0x004e, B:36:0x0096, B:44:0x0146, B:24:0x0069, B:26:0x007d), top: B:60:0x004e }] */
    /* JADX WARN: Code duplicated, block: B:30:0x008c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0091 A[LOOP:0: B:22:0x0063->B:33:0x0091, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x008f A[SYNTHETIC] */
    public final void seed(Context ctx) {
        ProviderRepository repo;
        Iterator it;
        ProviderInstance it2;
        boolean z;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        MinisApp applicationContext = ctx.getApplicationContext();
        MinisApp app = applicationContext instanceof MinisApp ? applicationContext : null;
        if (app == null || (repo = app.getProviderRepositoryOrNull()) == null) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            GatewayDemo gatewayDemo = this;
            boolean z2 = false;
            SharedPreferences prefs = ctx.getSharedPreferences("mibot_gateway_demo", 0);
            if (prefs.getBoolean("seeded", false)) {
                return;
            }
            repo.ensureConfigLoaded$app_githubDebug();
            Iterable $this$any$iv = ((ProviderConfig) repo.getConfig().getValue()).getInstances();
            if (!($this$any$iv instanceof Collection)) {
                it = $this$any$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        z2 = false;
                        break;
                    }
                    Object element$iv = it.next();
                    it2 = (ProviderInstance) element$iv;
                    if (Intrinsics.areEqual(it2.getLabel(), "OpenRouter")) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if (z) {
                        z2 = true;
                        break;
                    }
                }
            } else {
                try {
                    if (!((Collection) $this$any$iv).isEmpty()) {
                        it = $this$any$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                z2 = false;
                                break;
                            }
                            Object element$iv2 = it.next();
                            it2 = (ProviderInstance) element$iv2;
                            if (Intrinsics.areEqual(it2.getLabel(), "OpenRouter") || Intrinsics.areEqual(it2.getLabel(), "硅基流动")) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                z2 = true;
                                break;
                            }
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                }
            }
            if (z2) {
                prefs.edit().putBoolean("seeded", true).commit();
                return;
            }
            prefs.edit().putBoolean("seeded", true).commit();
            GatewayHealth.INSTANCE.init(ctx);
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String string2 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            List demo = CollectionsKt.listOf(new Pair[]{TuplesKt.to(new ProviderInstance(string, "OpenRouter", ProviderType.openRouter, ProviderCredential.apiKey, false, 0L, (String) null, false, (String) null, false, (ImageEndpointMode) null, (ImageEndpointMode) null, false, 8176, (DefaultConstructorMarker) null), "sk-or-demo"), TuplesKt.to(new ProviderInstance(string2, "硅基流动", ProviderType.openAI, ProviderCredential.apiKey, false, 0L, "https://api.siliconflow.cn/v1", false, (String) null, false, (ImageEndpointMode) null, (ImageEndpointMode) null, false, 7984, (DefaultConstructorMarker) null), "sk-demo")});
            List $this$forEachIndexed$iv = demo;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index$iv2 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Pair pair = (Pair) item$iv;
                ProviderInstance inst = (ProviderInstance) pair.component1();
                String key = (String) pair.component2();
                repo.addInstance(inst);
                List demo2 = demo;
                repo.saveApiKey(inst.getId(), key);
                Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                MinisApp app2 = app;
                ProviderRepository repo2 = repo;
                try {
                    GatewayHealth.INSTANCE.recordProbe(inst.getId(), new GatewayNet.Outcome(GatewayNet.Kind.OK, 200, (((long) index$iv) * 140) + 280, "demo", null, 16, null), "CI 演示数据，未真实检测");
                    index$iv = index$iv2;
                    demo = demo2;
                    $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                    app = app2;
                    repo = repo2;
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            Result.constructor-impl(Unit.INSTANCE);
            return;
        } catch (Throwable th3) {
            th = th3;
        }
        Result.Companion companion2 = Result.Companion;
        Result.constructor-impl(ResultKt.createFailure(th));
    }
}
