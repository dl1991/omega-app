package com.openminis.app.mibot.mail;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MailCli.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\t\u001a\u00020\u0005H\u0002J\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bH\u0002J$\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\r\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\u00050\u00050\f2\u0006\u0010\u000f\u001a\u00020\u0001H\u0002J.\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\r\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\u00050\u00050\f2\u0006\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\rH\u0002J>\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\f2\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00190\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/mibot/mail/MailCli;", "", "<init>", "()V", "HELP", "", "opt", "a", "", "n", "pos", "ok", "Lkotlin/Pair;", "", "kotlin.jvm.PlatformType", "o", NotificationCompat.CATEGORY_ERROR, NotificationCompat.CATEGORY_MESSAGE, "code", "run", "ctx", "Landroid/content/Context;", "argv", "file", "Lkotlin/Function1;", "Ljava/io/File;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MailCli {
    public static final int $stable = 0;
    public static final String HELP = "mibot-mail — 临时邮箱 / AI 邮箱（输出 JSON）\n  providers                         平台列表 + 实时探测\n  providers add <file.json>         添加自定义平台模板\n  providers enable|disable <id>\n  providers config <id> <key> <value>   apiKey / base / adminToken / domain（加密保存）\n  new [--provider ID] [--service S] [--send]   新建邮箱（失败自动换平台；--send 只用可发信平台）\n  list                              台账\n  inbox <addr>                      收件箱\n  read <addr> <msg-id>              读一封（含自动提取的验证码/链接）\n  wait-code <addr> [--from domain] [--timeout 120]\n  search <query> [--box addr]\n  send <addr> --to X --subject S --text T     发信（按邮箱的自动化设置：可能需要你确认）\n  reply <addr> <msg-id> --text T\n  forward <addr> <msg-id> --to X [--text T]\n  outbox <addr> | confirm <addr> <out-id> | undo <addr> <out-id>\n  autonomy <addr> auto|service|confirm\n  probe [addr|--all]                探针：平台可达 / 登录 / token / 收件箱\n  keepalive                         立即保活一次\n  watch add <addr|*> [--from X] [--subject Y] [--note N] | watch list | watch rm <id> | watch run\n  link <addr> <service>             记录该邮箱注册了哪个服务\n  delete <addr>\n  export <file> --passphrase P | import <file> --passphrase P\n不解验证码，不接短信接码平台；临时邮箱平台只能收信。";
    public static final MailCli INSTANCE = new MailCli();

    private MailCli() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String opt(List<String> a, String n) {
        int i = a.indexOf(n);
        if (i < 0 || i + 1 >= a.size()) {
            return null;
        }
        return a.get(i + 1);
    }

    private final List<String> pos(List<String> a) {
        List out = new ArrayList();
        int i = 0;
        while (i < a.size()) {
            if (StringsKt.startsWith$default(a.get(i), "--", false, 2, (Object) null)) {
                i += SetsKt.setOf((Object[]) new String[]{"--all", "--send", "--confirm"}).contains(a.get(i)) ? 1 : 2;
            } else {
                out.add(a.get(i));
                i++;
            }
        }
        return out;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<Integer, String> ok(Object o) throws JSONException {
        String string;
        if (o instanceof JSONObject) {
            string = ((JSONObject) o).toString(2);
        } else {
            string = o instanceof JSONArray ? ((JSONArray) o).toString(2) : o.toString();
        }
        return TuplesKt.to(0, string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<Integer, String> err(String msg, int code) {
        return TuplesKt.to(Integer.valueOf(code), new JSONObject().put("error", msg).toString(2));
    }

    static /* synthetic */ Pair err$default(MailCli mailCli, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 1;
        }
        return mailCli.err(str, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Pair run$default(MailCli mailCli, Context context, List list, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = new Function1() { // from class: com.openminis.app.mibot.mail.MailCli$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return MailCli.run$lambda$0((String) obj2);
                }
            };
        }
        return mailCli.run(context, list, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File run$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new File(it);
    }

    public final Pair<Integer, String> run(Context ctx, List<String> argv, Function1<? super String, ? extends File> file) {
        Object obj;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(argv, "argv");
        Intrinsics.checkNotNullParameter(file, "file");
        if (argv.isEmpty() || SetsKt.setOf((Object[]) new String[]{"-h", "--help", "help"}).contains(argv.get(0))) {
            return TuplesKt.to(0, HELP);
        }
        List<String> listDrop = CollectionsKt.drop(argv, 1);
        try {
            obj = null;
            try {
                return (Pair) BuildersKt__BuildersKt.runBlocking$default(null, new AnonymousClass2(argv, pos(listDrop), ctx, file, listDrop, null), 1, null);
            } catch (Throwable th) {
                e = th;
                String message = e.getMessage();
                if (message == null) {
                    message = e.getClass().getSimpleName();
                }
                Intrinsics.checkNotNull(message);
                return err$default(this, message, 0, 2, obj);
            }
        } catch (Throwable th2) {
            e = th2;
            obj = null;
        }
    }

    private static final Mailbox run$box(List<String> list, Context $ctx, int i) {
        String it = (String) CollectionsKt.getOrNull(list, i);
        if (it != null) {
            return MailCore.INSTANCE.get($ctx, it);
        }
        return null;
    }

    static /* synthetic */ Mailbox run$box$default(List list, Context context, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return run$box(list, context, i);
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.mail.MailCli$run$2, reason: invalid class name */
    /* JADX INFO: compiled from: MailCli.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00030\u00030\u0001*\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.mail.MailCli$run$2", f = "MailCli.kt", i = {0, 0, 2, 3, 4, 5, 6, 7, 7, 8, 8, 10}, l = {77, 86, 88, 91, 92, 98, 102, 112, 127, 129, 133, 137}, m = "invokeSuspend", n = {"arr", "pr", "arr", "m", NotificationCompat.CATEGORY_MESSAGE, "m", "arr", "m", "msgId", "arr", "m", "arr"}, s = {"L$0", "L$2", "L$1", "L$0", "L$0", "L$0", "L$1", "L$0", "L$1", "L$2", "L$4", "L$2"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Integer, ? extends String>>, Object> {
        final /* synthetic */ List<String> $a;
        final /* synthetic */ List<String> $argv;
        final /* synthetic */ Context $ctx;
        final /* synthetic */ Function1<String, File> $file;
        final /* synthetic */ List<String> $p;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(List<String> list, List<String> list2, Context context, Function1<? super String, ? extends File> function1, List<String> list3, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$argv = list;
            this.$p = list2;
            this.$ctx = context;
            this.$file = function1;
            this.$a = list3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$argv, this.$p, this.$ctx, this.$file, this.$a, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Integer, ? extends String>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Pair<Integer, String>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<Integer, String>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:324:0x0960  */
        /* JADX WARN: Code duplicated, block: B:326:0x097c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:327:0x097d  */
        /* JADX WARN: Code duplicated, block: B:330:0x09f8  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:142:0x0497 -> B:143:0x0499). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:327:0x097d -> B:328:0x0985). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x02b8 -> B:78:0x02c5). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r39) {
            /*
                Method dump skipped, instruction units count: 3848
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.mibot.mail.MailCli.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Mailbox invokeSuspend$lambda$22(MailAutonomy $v, Mailbox it) {
            return it.copy((522239 & 1) != 0 ? it.id : null, (522239 & 2) != 0 ? it.provider : null, (522239 & 4) != 0 ? it.address : null, (522239 & 8) != 0 ? it.passEnc : null, (522239 & 16) != 0 ? it.tokenEnc : null, (522239 & 32) != 0 ? it.varsEnc : null, (522239 & 64) != 0 ? it.tokenExpiry : 0L, (522239 & 128) != 0 ? it.lifetimeEnd : 0L, (522239 & 256) != 0 ? it.createdAt : 0L, (522239 & 512) != 0 ? it.lastLogin : 0L, (522239 & 1024) != 0 ? it.probe : null, (522239 & 2048) != 0 ? it.messageCount : 0, (522239 & 4096) != 0 ? it.linked : null, (522239 & 8192) != 0 ? it.notes : null, (522239 & 16384) != 0 ? it.tags : null, (522239 & 32768) != 0 ? it.lastCode : null, (522239 & 65536) != 0 ? it.lastCodeAt : 0L, (522239 & 131072) != 0 ? it.autonomy : $v, (522239 & 262144) != 0 ? it.outbox : null);
        }
    }
}
