package com.openminis.app.mibot.feed;

import android.content.Context;
import com.mibot.settings.FeatureFlags;
import com.openminis.app.mibot.design.LangKt;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: compiled from: Feed.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes32.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tJ4\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\rJ?\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00122\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00122\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\r¢\u0006\u0004\b\u001c\u0010\u001dJ7\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00122\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\r2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\"\u0010#J5\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00122\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010%\u001a\u00020\r2\b\u0010&\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b'\u0010#JE\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00122\u0006\u0010\b\u001a\u00020\t2\u0006\u0010)\u001a\u00020\r2\u0006\u0010*\u001a\u00020\r2\u0018\u0010+\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0-0,¢\u0006\u0004\b.\u0010/R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/openminis/app/mibot/feed/Feed;", "", "<init>", "()V", "store", "Lcom/openminis/app/mibot/feed/FeedStore;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "context", "Landroid/content/Context;", "emit", "", "kind", "", "title", "body", "sourceRef", "taskFinished", "Lkotlin/Result;", "label", "preview", "ok", "", "sessionId", "taskFinished-yxL6bBk", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Ljava/lang/Object;", "keySaved", "provider", "keySaved-gIAlu-s", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Object;", "pluginEvent", "fullName", "event", "detail", "pluginEvent-BWLJW6A", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", "pluginHostState", "state", "error", "pluginHostState-BWLJW6A", "groupTurn", "groupId", "groupTitle", "replies", "", "Lkotlin/Pair;", "groupTurn-BWLJW6A", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Ljava/lang/Object;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Feed {
    private static volatile FeedStore store;
    public static final Feed INSTANCE = new Feed();
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
    public static final int $stable = 8;

    private Feed() {
    }

    public final FeedStore store(Context context) {
        FeedStore it;
        Intrinsics.checkNotNullParameter(context, "context");
        FeedStore feedStore = store;
        if (feedStore == null) {
            synchronized (this) {
                it = store;
                if (it == null) {
                    it = new FeedStore(new File(context.getApplicationContext().getFilesDir(), "feed"), 0, 2, null);
                    store = it;
                }
            }
            return it;
        }
        return feedStore;
    }

    public static /* synthetic */ void emit$default(Feed feed, Context context, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 8) != 0) {
            str3 = "";
        }
        String str5 = str3;
        if ((i & 16) != 0) {
            str4 = null;
        }
        feed.emit(context, str, str2, str5, str4);
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.feed.Feed$emit$1, reason: invalid class name */
    /* JADX INFO: compiled from: Feed.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.feed.Feed$emit$1", f = "Feed.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $app;
        final /* synthetic */ String $body;
        final /* synthetic */ String $kind;
        final /* synthetic */ String $sourceRef;
        final /* synthetic */ String $title;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, String str, String str2, String str3, String str4, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$app = context;
            this.$kind = str;
            this.$title = str2;
            this.$body = str3;
            this.$sourceRef = str4;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass1 = new AnonymousClass1(this.$app, this.$kind, this.$title, this.$body, this.$sourceRef, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Context context = this.$app;
                    String str = this.$kind;
                    String str2 = this.$title;
                    String str3 = this.$body;
                    String str4 = this.$sourceRef;
                    try {
                        Result.Companion companion = Result.Companion;
                        Result.constructor-impl(Feed.INSTANCE.store(context).add(str, str2, (16 & 4) != 0 ? "" : str3, (16 & 8) != 0 ? null : str4, (16 & 16) != 0 ? System.currentTimeMillis() : 0L));
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void emit(Context context, String kind, String title, String body, String sourceRef) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        try {
            Result.Companion companion = Result.Companion;
            Feed feed = this;
            obj = Result.constructor-impl(context.getApplicationContext());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        Context app = (Context) obj;
        if (app == null) {
            return;
        }
        BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(app, kind, title, body, sourceRef, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: taskFinished-yxL6bBk, reason: not valid java name */
    public final Object m196taskFinishedyxL6bBk(Context context, String label, String preview, boolean ok, String sessionId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(label, "label");
        try {
            Result.Companion companion = Result.Companion;
            Feed $this$taskFinished_yxL6bBk_u24lambda_u244 = this;
            String title = ok ? LangKt.tc(context, "定时任务完成：" + label, "Scheduled task done: " + label) : LangKt.tc(context, "定时任务失败：" + label, "Scheduled task failed: " + label);
            $this$taskFinished_yxL6bBk_u24lambda_u244.emit(context, FeedKind.TASK_RESULT, title, preview == null ? "" : preview, sessionId != null ? "session:" + sessionId : null);
            return Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: renamed from: keySaved-gIAlu-s, reason: not valid java name */
    public final Object m193keySavedgIAlus(Context context, String provider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(provider, "provider");
        try {
            Result.Companion companion = Result.Companion;
            Feed $this$keySaved_gIAlu_s_u24lambda_u246 = this;
            String strTake = StringsKt.take(StringsKt.trim(provider).toString(), 60);
            if (!(strTake.length() == 0)) {
                String name = strTake;
                $this$keySaved_gIAlu_s_u24lambda_u246.emit(context, FeedKind.KEY_ACQUIRED, LangKt.tc(context, "已保存 " + name + " 的密钥", "Saved a key for " + name), LangKt.tc(context, "密钥已加密存进保险库，AI 使用前会按你设置的权限处理。", "Encrypted in the vault; AI use follows the permission you set."), "vault:" + name);
            }
            return Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: renamed from: pluginEvent-BWLJW6A$default, reason: not valid java name */
    public static /* synthetic */ Object m191pluginEventBWLJW6A$default(Feed feed, Context context, String str, String str2, String str3, int i, Object obj) {
        if ((i & 8) != 0) {
            str3 = null;
        }
        return feed.m194pluginEventBWLJW6A(context, str, str2, str3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:28:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:29:0x00be  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: pluginEvent-BWLJW6A, reason: not valid java name */
    public final Object m194pluginEventBWLJW6A(Context context, String fullName, String event, String detail) {
        Pair pair;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            Result.Companion companion = Result.Companion;
            Feed $this$pluginEvent_BWLJW6A_u24lambda_u247 = this;
            switch (event.hashCode()) {
                case -1897185151:
                    if (event.equals("started")) {
                        pair = TuplesKt.to("插件已启动", "Plugin started");
                        String zh = (String) pair.component1();
                        String en = (String) pair.component2();
                        String strTc = LangKt.tc(context, zh + "：" + fullName, en + ": " + fullName);
                        if (detail == null) {
                            str = "";
                        } else {
                            str = detail;
                        }
                        $this$pluginEvent_BWLJW6A_u24lambda_u247.emit(context, FeedKind.PLUGIN_EVENT, strTc, StringsKt.take(str, FeatureFlags.MAX_TASK_STEP_LIMIT), "plugin:" + fullName);
                    }
                    break;
                case -1884319283:
                    if (event.equals("stopped")) {
                        pair = TuplesKt.to("插件已停止", "Plugin stopped");
                        String zh2 = (String) pair.component1();
                        String en2 = (String) pair.component2();
                        String strTc2 = LangKt.tc(context, zh2 + "：" + fullName, en2 + ": " + fullName);
                        if (detail == null) {
                            str = "";
                        } else {
                            str = detail;
                        }
                        $this$pluginEvent_BWLJW6A_u24lambda_u247.emit(context, FeedKind.PLUGIN_EVENT, strTc2, StringsKt.take(str, FeatureFlags.MAX_TASK_STEP_LIMIT), "plugin:" + fullName);
                    }
                    break;
                case -1281977283:
                    if (event.equals("failed")) {
                        pair = TuplesKt.to("插件启动失败", "Plugin failed to start");
                        String zh3 = (String) pair.component1();
                        String en3 = (String) pair.component2();
                        String strTc3 = LangKt.tc(context, zh3 + "：" + fullName, en3 + ": " + fullName);
                        if (detail == null) {
                            str = "";
                        } else {
                            str = detail;
                        }
                        $this$pluginEvent_BWLJW6A_u24lambda_u247.emit(context, FeedKind.PLUGIN_EVENT, strTc3, StringsKt.take(str, FeatureFlags.MAX_TASK_STEP_LIMIT), "plugin:" + fullName);
                    }
                    break;
                case -21437972:
                    if (event.equals("blocked")) {
                        pair = TuplesKt.to("插件被拦截", "Plugin blocked");
                        String zh4 = (String) pair.component1();
                        String en4 = (String) pair.component2();
                        String strTc4 = LangKt.tc(context, zh4 + "：" + fullName, en4 + ": " + fullName);
                        if (detail == null) {
                            str = "";
                        } else {
                            str = detail;
                        }
                        $this$pluginEvent_BWLJW6A_u24lambda_u247.emit(context, FeedKind.PLUGIN_EVENT, strTc4, StringsKt.take(str, FeatureFlags.MAX_TASK_STEP_LIMIT), "plugin:" + fullName);
                    }
                    break;
                case 29046650:
                    if (event.equals("installed")) {
                        pair = TuplesKt.to("已安装插件", "Plugin installed");
                        String zh5 = (String) pair.component1();
                        String en5 = (String) pair.component2();
                        String strTc5 = LangKt.tc(context, zh5 + "：" + fullName, en5 + ": " + fullName);
                        if (detail == null) {
                            str = "";
                        } else {
                            str = detail;
                        }
                        $this$pluginEvent_BWLJW6A_u24lambda_u247.emit(context, FeedKind.PLUGIN_EVENT, strTc5, StringsKt.take(str, FeatureFlags.MAX_TASK_STEP_LIMIT), "plugin:" + fullName);
                    }
                    break;
                default:
                    break;
            }
            return Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003d, code lost:
    
        if (r11.equals("SKILLS") == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0046, code lost:
    
        if (r11.equals("RUNNING") == false) goto L20;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: pluginHostState-BWLJW6A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m195pluginHostStateBWLJW6A(Context context, String fullName, String state, String error) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        Intrinsics.checkNotNullParameter(state, "state");
        switch (state.hashCode()) {
            case -2026200673:
                break;
            case -1847233470:
                break;
            case 696544716:
                if (state.equals("BLOCKED")) {
                    return m194pluginEventBWLJW6A(context, fullName, "blocked", error);
                }
                Result.Companion companion = Result.Companion;
                return Result.constructor-impl(Unit.INSTANCE);
            case 2066319421:
                if (state.equals("FAILED")) {
                    return m194pluginEventBWLJW6A(context, fullName, "failed", error);
                }
                Result.Companion companion2 = Result.Companion;
                return Result.constructor-impl(Unit.INSTANCE);
            default:
                Result.Companion companion3 = Result.Companion;
                return Result.constructor-impl(Unit.INSTANCE);
        }
        return m191pluginEventBWLJW6A$default(this, context, fullName, "started", null, 8, null);
    }

    /* JADX INFO: renamed from: groupTurn-BWLJW6A, reason: not valid java name */
    public final Object m192groupTurnBWLJW6A(Context context, String groupId, String groupTitle, List<Pair<String, String>> replies) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(groupTitle, "groupTitle");
        Intrinsics.checkNotNullParameter(replies, "replies");
        try {
            Result.Companion companion = Result.Companion;
            Feed $this$groupTurn_BWLJW6A_u24lambda_u249 = this;
            if (!replies.isEmpty()) {
                String body = CollectionsKt.joinToString$default(replies, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.mibot.feed.Feed$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return Feed.groupTurn_BWLJW6A$lambda$9$lambda$8((Pair) obj);
                    }
                }, 30, (Object) null);
                $this$groupTurn_BWLJW6A_u24lambda_u249.emit(context, FeedKind.GROUP_SUMMARY, LangKt.tc(context, "群聊「" + groupTitle + "」有 " + replies.size() + " 条新回复", replies.size() + " new replies in “" + groupTitle + "”"), body, "group:" + groupId);
            }
            return Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence groupTurn_BWLJW6A$lambda$9$lambda$8(Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        String n = (String) pair.component1();
        String t = (String) pair.component2();
        return n + "：" + StringsKt.take(StringsKt.replace$default(t, '\n', ' ', false, 4, (Object) null), 160);
    }
}
