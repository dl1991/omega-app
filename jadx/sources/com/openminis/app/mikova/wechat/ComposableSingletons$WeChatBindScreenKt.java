package com.openminis.app.mikova.wechat;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.design.LineIcons;
import com.openminis.app.mibot.design.MibotTokens;
import com.openminis.app.mibot.design.MibotUiKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WeChatBindScreen.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$WeChatBindScreenKt {
    public static final ComposableSingletons$WeChatBindScreenKt INSTANCE = new ComposableSingletons$WeChatBindScreenKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function3<ColumnScope, Composer, Integer, Unit> f188lambda1 = ComposableLambdaKt.composableLambdaInstance(-1806664285, false, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mikova.wechat.ComposableSingletons$WeChatBindScreenKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope MibotCard, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
            ComposerKt.sourceInformation($composer, "C176@8086L38,177@8142L64,176@8045L162,178@8255L20,179@8293L110,178@8220L184,180@8442L24,181@8484L82,180@8417L150,182@8612L29,183@8659L87,182@8580L167:WeChatBindScreen.kt#iz6lzn");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1806664285, $changed, -1, "com.openminis.app.mikova.wechat.ComposableSingletons$WeChatBindScreenKt.lambda-1.<anonymous> (WeChatBindScreen.kt:176)");
                }
                WeChatBindScreenKt.PermLine(LineIcons.INSTANCE.getMessageSquareWarning(), LangKt.t("私聊文本任务", "Private-chat text tasks", $composer, 54), LangKt.t("「任务: <目标>」会排进任务队列执行", "\"task: <goal>\" is enqueued and run", $composer, 54), $composer, 0);
                WeChatBindScreenKt.PermLine(LineIcons.INSTANCE.getCornerDownLeft(), LangKt.t("追问", "Follow-up", $composer, 54), LangKt.t("普通消息不消费；执行中的任务遇新消息会被置 HELD 记断点", "Plain messages are not consumed; running tasks are HELD on new messages", $composer, 54), $composer, 0);
                WeChatBindScreenKt.PermLine(LineIcons.INSTANCE.getBell(), LangKt.t("通知", "Notifications", $composer, 54), LangKt.t("需要常驻通知权限才能收到微信新消息", "Notification access is needed to see new WeChat messages", $composer, 54), $composer, 0);
                WeChatBindScreenKt.PermLine(LineIcons.INSTANCE.getShieldCheck(), LangKt.t("状态/取消", "Status & cancel", $composer, 54), LangKt.t("「状态」查当前任务，「取消」停掉进行中的任务", "\"status\" reports the running task; \"cancel\" stops it", $composer, 54), $composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    private static Function3<ColumnScope, Composer, Integer, Unit> f189lambda2 = ComposableLambdaKt.composableLambdaInstance(1784440036, false, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mikova.wechat.ComposableSingletons$WeChatBindScreenKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope MibotCard, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
            ComposerKt.sourceInformation($composer, "C190@8941L59,191@9029L157,189@8907L383:WeChatBindScreen.kt#iz6lzn");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1784440036, $changed, -1, "com.openminis.app.mikova.wechat.ComposableSingletons$WeChatBindScreenKt.lambda-2.<anonymous> (WeChatBindScreen.kt:189)");
                }
                MibotUiKt.m9841MibotRow8r3B23s(LangKt.t("付款需手机接管确认", "Payments need phone-handover confirmation", $composer, 54), LangKt.t("微信内付款不会由 AI 代付：金额请求只弹确认卡，等你本人在手机上确认后才放行（只问不付）", "AI never pays for you: a request only asks, you confirm on-device before it proceeds (ask-only, no pay)", $composer, 54), LineIcons.INSTANCE.getHand().getOutline(), MibotTokens.INSTANCE.m9816getWarn0d7_KjU(), null, false, null, false, $composer, 3072, 240);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function3<ColumnScope, Composer, Integer, Unit> m10104getLambda1$app_githubDebug() {
        return f188lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function3<ColumnScope, Composer, Integer, Unit> m10105getLambda2$app_githubDebug() {
        return f189lambda2;
    }
}
