package com.openminis.app.mibot.mail;

import android.content.Context;
import com.mibot.cap.phone.shell.MainScreenWatch;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MailSend.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005J\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001a2\u0006\u0010\u001b\u001a\u00020\u0015J\u001e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020 J\u000e\u0010!\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\""}, d2 = {"Lcom/openminis/app/mibot/mail/MailDemo;", "", "<init>", "()V", "ID", "", "enabled", "", "getEnabled", "()Z", "setEnabled", "(Z)V", "store", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/openminis/app/mibot/mail/MailMessage;", "provider", "Lcom/openminis/app/mibot/mail/MailProvider;", "getProvider", "()Lcom/openminis/app/mibot/mail/MailProvider;", "create", "Lcom/openminis/app/mibot/mail/Mailbox;", "ctx", "Landroid/content/Context;", "link", "inbox", "", "m", "deliver", "", MainScreenWatch.KEY_FROM, "r", "Lcom/openminis/app/mibot/mail/SendRecord;", "seed", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MailDemo {
    public static final String ID = "demo-loopback";
    private static volatile boolean enabled;
    public static final MailDemo INSTANCE = new MailDemo();
    private static final ConcurrentHashMap<String, List<MailMessage>> store = new ConcurrentHashMap<>();
    public static final int $stable = 8;

    private MailDemo() {
    }

    public final boolean getEnabled() {
        return enabled;
    }

    public final void setEnabled(boolean z) {
        enabled = z;
    }

    public final MailProvider getProvider() throws JSONException {
        List listEmptyList = CollectionsKt.emptyList();
        JSONObject jSONObjectPut = new JSONObject().put("id", ID).put("create", new JSONArray());
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return new MailProvider(ID, "演示 · 本机回环（CI）", "", "demo", true, true, null, listEmptyList, "CI 演示，未真实收发", false, jSONObjectPut, true);
    }

    public final Mailbox create(Context ctx, String link) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        int n = store.size() + 1;
        Mailbox m = new Mailbox("mbdemo" + n, ID, "agent" + n + "@demo.mibot.invalid", null, null, null, 0L, 0L, 0L, System.currentTimeMillis(), null, 0, CollectionsKt.listOfNotNull(link), null, null, null, 0L, MailCore.INSTANCE.defaultAutonomy(ctx), null, 388600, null);
        store.putIfAbsent(m.getAddress(), new ArrayList());
        return m;
    }

    public final List<MailMessage> inbox(Mailbox m) {
        List<MailMessage> listPutIfAbsent;
        Intrinsics.checkNotNullParameter(m, "m");
        ConcurrentMap $this$getOrPut$iv = store;
        String address = m.getAddress();
        List<MailMessage> arrayList = $this$getOrPut$iv.get(address);
        if (arrayList == null && (listPutIfAbsent = $this$getOrPut$iv.putIfAbsent(address, (arrayList = new ArrayList()))) != null) {
            arrayList = listPutIfAbsent;
        }
        Intrinsics.checkNotNullExpressionValue(arrayList, "getOrPut(...)");
        return CollectionsKt.reversed(CollectionsKt.toList(arrayList));
    }

    public final void deliver(Context ctx, Mailbox from, SendRecord r) {
        List<MailMessage> listPutIfAbsent;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(r, "r");
        ConcurrentMap $this$getOrPut$iv = store;
        String lowerCase = r.getTo().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        List<MailMessage> arrayList = $this$getOrPut$iv.get(lowerCase);
        if (arrayList == null && (listPutIfAbsent = $this$getOrPut$iv.putIfAbsent(lowerCase, (arrayList = new ArrayList()))) != null) {
            arrayList = listPutIfAbsent;
        }
        List<MailMessage> list = arrayList;
        String str = "d" + list.size();
        String address = from.getAddress();
        String subject = r.getSubject();
        String str2 = new SimpleDateFormat("HH:mm:ss", Locale.US).format(new Date());
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        list.add(new MailMessage(str, address, subject, str2, StringsKt.take(r.getText(), 80), r.getText(), null));
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.mail.MailDemo$seed$2, reason: invalid class name */
    /* JADX INFO: compiled from: MailSend.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.mail.MailDemo$seed$2", f = "MailSend.kt", i = {1}, l = {237, 238}, m = "invokeSuspend", n = {"a"}, s = {"L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Context $ctx;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$ctx = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$ctx, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x005a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:15:0x005b  */
        /* JADX WARN: Code duplicated, block: B:18:0x006e  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws Throwable {
            Mailbox a;
            Mailbox a2;
            Object default$iv;
            Object objPutIfAbsent;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objCreate = MailCore.INSTANCE.create(this.$ctx, (16 & 2) != 0 ? null : MailDemo.ID, (16 & 4) != 0 ? null : "deepseek", (16 & 8) != 0 ? false : false, (16 & 16) != 0 ? SetsKt.emptySet() : null, this);
                    if (objCreate == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objCreate;
                    a = (Mailbox) $result;
                    this.L$0 = a;
                    this.label = 2;
                    if (MailCore.INSTANCE.create(this.$ctx, (16 & 2) != 0 ? null : MailDemo.ID, (16 & 4) != 0 ? null : null, (16 & 8) != 0 ? false : false, (16 & 16) != 0 ? SetsKt.emptySet() : null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    a2 = a;
                    ConcurrentMap $this$getOrPut$iv = MailDemo.store;
                    String address = a2.getAddress();
                    default$iv = $this$getOrPut$iv.get(address);
                    if (default$iv == null && (objPutIfAbsent = $this$getOrPut$iv.putIfAbsent(address, (default$iv = new ArrayList()))) != null) {
                        default$iv = objPutIfAbsent;
                    }
                    return Boxing.boxBoolean(((List) default$iv).add(new MailMessage("v1", "noreply@demo-console.mibot.invalid", "你的验证码", "12:00:00", "你的验证码是 482913，10 分钟内有效。", "你的验证码是 482913，10 分钟内有效。", null)));
                case 1:
                    ResultKt.throwOnFailure($result);
                    a = (Mailbox) $result;
                    this.L$0 = a;
                    this.label = 2;
                    if (MailCore.INSTANCE.create(this.$ctx, (16 & 2) != 0 ? null : MailDemo.ID, (16 & 4) != 0 ? null : null, (16 & 8) != 0 ? false : false, (16 & 16) != 0 ? SetsKt.emptySet() : null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    a2 = a;
                    ConcurrentMap $this$getOrPut$iv2 = MailDemo.store;
                    String address2 = a2.getAddress();
                    default$iv = $this$getOrPut$iv2.get(address2);
                    if (default$iv == null) {
                        default$iv = objPutIfAbsent;
                    }
                    return Boxing.boxBoolean(((List) default$iv).add(new MailMessage("v1", "noreply@demo-console.mibot.invalid", "你的验证码", "12:00:00", "你的验证码是 482913，10 分钟内有效。", "你的验证码是 482913，10 分钟内有效。", null)));
                case 2:
                    a2 = (Mailbox) this.L$0;
                    ResultKt.throwOnFailure($result);
                    ConcurrentMap $this$getOrPut$iv3 = MailDemo.store;
                    String address3 = a2.getAddress();
                    default$iv = $this$getOrPut$iv3.get(address3);
                    if (default$iv == null) {
                        default$iv = objPutIfAbsent;
                    }
                    return Boxing.boxBoolean(((List) default$iv).add(new MailMessage("v1", "noreply@demo-console.mibot.invalid", "你的验证码", "12:00:00", "你的验证码是 482913，10 分钟内有效。", "你的验证码是 482913，10 分钟内有效。", null)));
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void seed(Context ctx) throws InterruptedException {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Iterable $this$any$iv = MailCore.INSTANCE.boxes(ctx).getValue();
        boolean z = false;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                Mailbox it = (Mailbox) element$iv;
                if (Intrinsics.areEqual(it.getProvider(), ID)) {
                    z = true;
                    break;
                }
            }
        }
        if (z) {
            return;
        }
        BuildersKt__BuildersKt.runBlocking$default(null, new AnonymousClass2(ctx, null), 1, null);
    }
}
