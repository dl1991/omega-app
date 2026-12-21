package com.openminis.app.mibot.mail;

import android.content.Context;
import com.mibot.settings.AesGcmKeyCipher;
import com.mibot.settings.FeatureFlags;
import com.openminis.app.mibot.vault.VaultService;
import com.openminis.app.mibot.vault.VaultServices;
import com.openminis.app.network.NetworkStatusMonitor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: MailSend.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes32.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001,B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0005J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\fJN\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f2\b\b\u0002\u0010\u001f\u001a\u00020\f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010!\u001a\u00020\u0017J\u001e\u0010\"\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\f2\u0006\u0010$\u001a\u00020\fJ\u001e\u0010%\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\f2\u0006\u0010$\u001a\u00020\fJ \u0010&\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\f2\u0006\u0010(\u001a\u00020)H\u0002J(\u0010*\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020)H\u0082@¢\u0006\u0002\u0010+R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/openminis/app/mibot/mail/MailOutbox;", "", "<init>", "()V", "UNDO_SECONDS", "", "MIN_INTERVAL_MS", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "pending", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lkotlinx/coroutines/Job;", "dailyCap", "ctx", "Landroid/content/Context;", "setDailyCap", "", "n", "serviceHints", "Lkotlin/text/Regex;", "isService", "", "to", "submit", "Lcom/openminis/app/mibot/mail/MailOutbox$Result;", "m", "Lcom/openminis/app/mibot/mail/Mailbox;", "subject", "text", "kind", "refId", "confirmed", "confirm", "mailboxId", "recId", "undo", "schedule", "app", "r", "Lcom/openminis/app/mibot/mail/SendRecord;", "deliver", "(Landroid/content/Context;Lcom/openminis/app/mibot/mail/Mailbox;Lcom/openminis/app/mibot/mail/SendRecord;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Result", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MailOutbox {
    private static final long MIN_INTERVAL_MS = 20000;
    public static final int UNDO_SECONDS = 10;
    public static final MailOutbox INSTANCE = new MailOutbox();
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
    private static final ConcurrentHashMap<String, Job> pending = new ConcurrentHashMap<>();
    private static final Regex serviceHints = new Regex("(?i)no-?reply|noreply|support|verify|notification|notify|service|help|account|security|bounce|mailer|system|admin|team@|hello@");
    public static final int $stable = 8;

    /* JADX INFO: compiled from: MailSend.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MailAutonomy.values().length];
            try {
                iArr[MailAutonomy.AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[MailAutonomy.SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[MailAutonomy.CONFIRM.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.mail.MailOutbox$deliver$1, reason: invalid class name */
    /* JADX INFO: compiled from: MailSend.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.mail.MailOutbox", f = "MailSend.kt", i = {}, l = {122}, m = "deliver", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MailOutbox.this.deliver(null, null, null, (Continuation) this);
        }
    }

    private MailOutbox() {
    }

    public final int dailyCap(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return ctx.getSharedPreferences(MailRoutes.LEDGER, 0).getInt("daily_cap", 30);
    }

    public final void setDailyCap(Context ctx, int n) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ctx.getSharedPreferences(MailRoutes.LEDGER, 0).edit().putInt("daily_cap", RangesKt.coerceIn(n, 1, FeatureFlags.MAX_TASK_STEP_LIMIT)).apply();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00af A[LOOP:1: B:19:0x0075->B:31:0x00af, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ad A[SYNTHETIC] */
    public final boolean isService(Context ctx, String to) {
        Object obj;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(to, "to");
        if (serviceHints.containsMatchIn(to)) {
            return true;
        }
        Object obj2 = null;
        String dom = StringsKt.substringAfter$default(to, '@', (String) null, 2, (Object) null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(dom, "toLowerCase(...)");
        Iterable $this$any$iv = VaultServices.INSTANCE.all(ctx);
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            VaultService s = (VaultService) element$iv;
            Iterable $this$any$iv2 = s.getDomains();
            if (($this$any$iv2 instanceof Collection) && ((Collection) $this$any$iv2).isEmpty()) {
                obj = obj2;
                z = false;
            } else {
                Iterator it = $this$any$iv2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = obj2;
                        z = false;
                        break;
                    }
                    Object element$iv2 = it.next();
                    String d = (String) element$iv2;
                    if (Intrinsics.areEqual(dom, d)) {
                        obj = obj2;
                    } else {
                        obj = null;
                        if (!StringsKt.endsWith$default(dom, "." + d, false, 2, (Object) null)) {
                            z2 = false;
                        }
                        if (z2) {
                            z = true;
                            break;
                        }
                        obj2 = obj;
                    }
                    z2 = true;
                    if (z2) {
                        z = true;
                        break;
                    }
                    obj2 = obj;
                }
            }
            if (z) {
                return true;
            }
            obj2 = obj;
        }
        return false;
    }

    /* JADX INFO: compiled from: MailSend.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\r¢\u0006\u0002\u0010\u000fJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/mibot/mail/MailOutbox$Result;", "", "record", "Lcom/openminis/app/mibot/mail/SendRecord;", "message", "", "<init>", "(Lcom/openminis/app/mibot/mail/SendRecord;Ljava/lang/String;)V", "getRecord", "()Lcom/openminis/app/mibot/mail/SendRecord;", "getMessage", "()Ljava/lang/String;", "toJson", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", "()Lorg/json/JSONObject;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Result {
        public static final int $stable = 0;
        private final String message;
        private final SendRecord record;

        public static /* synthetic */ Result copy$default(Result result, SendRecord sendRecord, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                sendRecord = result.record;
            }
            if ((i & 2) != 0) {
                str = result.message;
            }
            return result.copy(sendRecord, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SendRecord getRecord() {
            return this.record;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final Result copy(SendRecord record, String message) {
            Intrinsics.checkNotNullParameter(record, "record");
            Intrinsics.checkNotNullParameter(message, "message");
            return new Result(record, message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.record, result.record) && Intrinsics.areEqual(this.message, result.message);
        }

        public int hashCode() {
            return (this.record.hashCode() * 31) + this.message.hashCode();
        }

        public String toString() {
            return "Result(record=" + this.record + ", message=" + this.message + ")";
        }

        public Result(SendRecord record, String message) {
            Intrinsics.checkNotNullParameter(record, "record");
            Intrinsics.checkNotNullParameter(message, "message");
            this.record = record;
            this.message = message;
        }

        public final String getMessage() {
            return this.message;
        }

        public final SendRecord getRecord() {
            return this.record;
        }

        public final JSONObject toJson() {
            return this.record.toJson().put("message", this.message);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:77:0x020d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0255  */
    /* JADX WARN: Code duplicated, block: B:80:0x0258  */
    /* JADX WARN: Code duplicated, block: B:83:0x0278 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x027a  */
    /* JADX WARN: Code duplicated, block: B:85:0x027c  */
    public final Result submit(Context ctx, Mailbox m, String to, String subject, String text, String kind, String refId, boolean confirmed) throws NoWhenBranchMatchedException {
        String provider;
        int count$iv;
        Long l;
        Context app;
        boolean needConfirm;
        String str;
        String str2;
        boolean z;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(m, "m");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(subject, "subject");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Context app2 = ctx.getApplicationContext();
        MailProviders mailProviders = MailProviders.INSTANCE;
        Intrinsics.checkNotNull(app2);
        MailProvider p = mailProviders.get(app2, m.getProvider());
        long now = System.currentTimeMillis();
        String hexString = Long.toHexString(now);
        Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(...)");
        String id = "out" + StringsKt.takeLast(hexString, 7);
        if (p == null || !p.getCanSend()) {
            SendRecord sendRecordSubmit$record = submit$record(id, now, to, subject, text, kind, app2, m, "blocked", "仅收件平台，不能发信");
            if (p == null || (provider = p.getName()) == null) {
                provider = m.getProvider();
            }
            return new Result(sendRecordSubmit$record, provider + " 是仅收件的临时邮箱，不能发信");
        }
        Iterable $this$count$iv = m.getOutbox();
        if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
            count$iv = 0;
        } else {
            count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                SendRecord it = (SendRecord) element$iv;
                if ((Intrinsics.areEqual(it.getState(), "sent") && now - it.getAt() < 86400000) && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int today = count$iv;
        if (today >= dailyCap(app2)) {
            return new Result(submit$record(id, now, to, subject, text, kind, app2, m, "blocked", "达到每日上限 " + dailyCap(app2)), "今天已发 " + today + " 封，达到每日上限（防止被判为垃圾邮件）");
        }
        Iterable $this$filter$iv = m.getOutbox();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            SendRecord it2 = (SendRecord) element$iv$iv;
            if (Intrinsics.areEqual(it2.getState(), "sent") || Intrinsics.areEqual(it2.getState(), "queued")) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterator it3 = ((List) destination$iv$iv).iterator();
        if (it3.hasNext()) {
            Long lValueOf = Long.valueOf(((SendRecord) it3.next()).getAt());
            while (it3.hasNext()) {
                Long lValueOf2 = Long.valueOf(((SendRecord) it3.next()).getAt());
                if (lValueOf.compareTo(lValueOf2) < 0) {
                    lValueOf = lValueOf2;
                }
            }
            l = lValueOf;
        } else {
            l = null;
        }
        Long l2 = l;
        long last = l2 != null ? l2.longValue() : 0L;
        if (now - last < MIN_INTERVAL_MS) {
            return new Result(submit$record(id, now, to, subject, text, kind, app2, m, "blocked", "发送过快"), "两封之间至少间隔 20 秒");
        }
        if (!confirmed) {
            switch (WhenMappings.$EnumSwitchMapping$0[m.getAutonomy().ordinal()]) {
                case 1:
                    app = app2;
                    z = false;
                    break;
                case 2:
                    app = app2;
                    z = !isService(app, to);
                    break;
                case 3:
                    app = app2;
                    z = true;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            boolean z2 = z;
            needConfirm = z2;
            if (needConfirm) {
                MailNotify.post$default(MailNotify.INSTANCE, app, "待确认发信 · " + m.getAddress(), "给 " + to + "：" + subject + "（在邮箱台账里确认）", 0, 8, null);
                if (refId == null) {
                    str2 = "";
                } else {
                    str2 = refId;
                }
                return new Result(submit$record(id, now, to, subject, text, kind, app, m, "needs_confirm", str2), "发给真人前需要你确认：已放进待确认列表");
            }
            if (refId == null) {
                str = "";
            } else {
                str = refId;
            }
            SendRecord r = submit$record(id, now, to, subject, text, kind, app, m, "queued", str);
            schedule(app, m.getId(), r);
            return new Result(r, "10 秒后发送，可在通知里撤销");
        }
        app = app2;
        needConfirm = z2;
        if (needConfirm) {
            MailNotify.post$default(MailNotify.INSTANCE, app, "待确认发信 · " + m.getAddress(), "给 " + to + "：" + subject + "（在邮箱台账里确认）", 0, 8, null);
            if (refId == null) {
                str2 = "";
            } else {
                str2 = refId;
            }
            return new Result(submit$record(id, now, to, subject, text, kind, app, m, "needs_confirm", str2), "发给真人前需要你确认：已放进待确认列表");
        }
        if (refId == null) {
            str = "";
        } else {
            str = refId;
        }
        SendRecord r2 = submit$record(id, now, to, subject, text, kind, app, m, "queued", str);
        schedule(app, m.getId(), r2);
        return new Result(r2, "10 秒后发送，可在通知里撤销");
    }

    private static final SendRecord submit$record(String id, long now, String $to, String $subject, String $text, String $kind, Context app, Mailbox $m, String state, String detail) {
        final SendRecord r = new SendRecord(id, now, $to, $subject, $text, state, detail, $kind);
        MailCore mailCore = MailCore.INSTANCE;
        Intrinsics.checkNotNull(app);
        mailCore.update(app, $m.getId(), new Function1() { // from class: com.openminis.app.mibot.mail.MailOutbox$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return MailOutbox.submit$record$lambda$3$lambda$2(r, (Mailbox) obj);
            }
        });
        return r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Mailbox submit$record$lambda$3$lambda$2(SendRecord $r, Mailbox it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((262143 & 1) != 0 ? it.id : null, (262143 & 2) != 0 ? it.provider : null, (262143 & 4) != 0 ? it.address : null, (262143 & 8) != 0 ? it.passEnc : null, (262143 & 16) != 0 ? it.tokenEnc : null, (262143 & 32) != 0 ? it.varsEnc : null, (262143 & 64) != 0 ? it.tokenExpiry : 0L, (262143 & AesGcmKeyCipher.TAG_BITS) != 0 ? it.lifetimeEnd : 0L, (262143 & 256) != 0 ? it.createdAt : 0L, (262143 & 512) != 0 ? it.lastLogin : 0L, (262143 & 1024) != 0 ? it.probe : null, (262143 & 2048) != 0 ? it.messageCount : 0, (262143 & 4096) != 0 ? it.linked : null, (262143 & 8192) != 0 ? it.notes : null, (262143 & 16384) != 0 ? it.tags : null, (262143 & 32768) != 0 ? it.lastCode : null, (262143 & 65536) != 0 ? it.lastCodeAt : 0L, (262143 & 131072) != 0 ? it.autonomy : null, (262143 & 262144) != 0 ? it.outbox : CollectionsKt.plus(it.getOutbox(), $r));
    }

    public final void confirm(Context ctx, String mailboxId, final String recId) {
        Object next;
        SendRecord it;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(mailboxId, "mailboxId");
        Intrinsics.checkNotNullParameter(recId, "recId");
        Mailbox m = MailCore.INSTANCE.get(ctx, mailboxId);
        if (m == null) {
            return;
        }
        Iterator<T> it2 = m.getOutbox().iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            } else {
                next = it2.next();
                it = (SendRecord) next;
            }
        } while (!(Intrinsics.areEqual(it.getId(), recId) && Intrinsics.areEqual(it.getState(), "needs_confirm")));
        SendRecord r = (SendRecord) next;
        if (r == null) {
            return;
        }
        MailCore.INSTANCE.update(ctx, m.getId(), new Function1() { // from class: com.openminis.app.mibot.mail.MailOutbox$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return MailOutbox.confirm$lambda$9(recId, (Mailbox) obj);
            }
        });
        Context applicationContext = ctx.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        schedule(applicationContext, m.getId(), r.copy((159 & 1) != 0 ? r.id : null, (159 & 2) != 0 ? r.at : 0L, (159 & 4) != 0 ? r.to : null, (159 & 8) != 0 ? r.subject : null, (159 & 16) != 0 ? r.text : null, (159 & 32) != 0 ? r.state : "queued", (159 & 64) != 0 ? r.detail : null, (159 & AesGcmKeyCipher.TAG_BITS) != 0 ? r.kind : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Mailbox confirm$lambda$9(String $recId, Mailbox b) {
        Intrinsics.checkNotNullParameter(b, "b");
        Iterable $this$map$iv = b.getOutbox();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            SendRecord it = (SendRecord) item$iv$iv;
            destination$iv$iv.add(Intrinsics.areEqual(it.getId(), $recId) ? it.copy((159 & 1) != 0 ? it.id : null, (159 & 2) != 0 ? it.at : 0L, (159 & 4) != 0 ? it.to : null, (159 & 8) != 0 ? it.subject : null, (159 & 16) != 0 ? it.text : null, (159 & 32) != 0 ? it.state : "queued", (159 & 64) != 0 ? it.detail : null, (159 & AesGcmKeyCipher.TAG_BITS) != 0 ? it.kind : null) : it);
        }
        return b.copy((262143 & 1) != 0 ? b.id : null, (262143 & 2) != 0 ? b.provider : null, (262143 & 4) != 0 ? b.address : null, (262143 & 8) != 0 ? b.passEnc : null, (262143 & 16) != 0 ? b.tokenEnc : null, (262143 & 32) != 0 ? b.varsEnc : null, (262143 & 64) != 0 ? b.tokenExpiry : 0L, (262143 & AesGcmKeyCipher.TAG_BITS) != 0 ? b.lifetimeEnd : 0L, (262143 & 256) != 0 ? b.createdAt : 0L, (262143 & 512) != 0 ? b.lastLogin : 0L, (262143 & 1024) != 0 ? b.probe : null, (262143 & 2048) != 0 ? b.messageCount : 0, (262143 & 4096) != 0 ? b.linked : null, (262143 & 8192) != 0 ? b.notes : null, (262143 & 16384) != 0 ? b.tags : null, (262143 & 32768) != 0 ? b.lastCode : null, (262143 & 65536) != 0 ? b.lastCodeAt : 0L, (262143 & 131072) != 0 ? b.autonomy : null, (262143 & 262144) != 0 ? b.outbox : (List) destination$iv$iv);
    }

    public final void undo(Context ctx, String mailboxId, final String recId) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(mailboxId, "mailboxId");
        Intrinsics.checkNotNullParameter(recId, "recId");
        Job jobRemove = pending.remove(recId);
        if (jobRemove != null) {
            Job.DefaultImpls.cancel$default(jobRemove, (CancellationException) null, 1, (Object) null);
        }
        MailCore.INSTANCE.update(ctx, mailboxId, new Function1() { // from class: com.openminis.app.mibot.mail.MailOutbox$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return MailOutbox.undo$lambda$11(recId, (Mailbox) obj);
            }
        });
        MailNotify.INSTANCE.cancel(ctx, recId.hashCode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Mailbox undo$lambda$11(String $recId, Mailbox b) {
        Intrinsics.checkNotNullParameter(b, "b");
        Iterable $this$map$iv = b.getOutbox();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            SendRecord it = (SendRecord) item$iv$iv;
            destination$iv$iv.add((Intrinsics.areEqual(it.getId(), $recId) && SetsKt.setOf(new String[]{"queued", "needs_confirm"}).contains(it.getState())) ? it.copy((159 & 1) != 0 ? it.id : null, (159 & 2) != 0 ? it.at : 0L, (159 & 4) != 0 ? it.to : null, (159 & 8) != 0 ? it.subject : null, (159 & 16) != 0 ? it.text : null, (159 & 32) != 0 ? it.state : "undone", (159 & 64) != 0 ? it.detail : null, (159 & AesGcmKeyCipher.TAG_BITS) != 0 ? it.kind : null) : it);
        }
        return b.copy((262143 & 1) != 0 ? b.id : null, (262143 & 2) != 0 ? b.provider : null, (262143 & 4) != 0 ? b.address : null, (262143 & 8) != 0 ? b.passEnc : null, (262143 & 16) != 0 ? b.tokenEnc : null, (262143 & 32) != 0 ? b.varsEnc : null, (262143 & 64) != 0 ? b.tokenExpiry : 0L, (262143 & AesGcmKeyCipher.TAG_BITS) != 0 ? b.lifetimeEnd : 0L, (262143 & 256) != 0 ? b.createdAt : 0L, (262143 & 512) != 0 ? b.lastLogin : 0L, (262143 & 1024) != 0 ? b.probe : null, (262143 & 2048) != 0 ? b.messageCount : 0, (262143 & 4096) != 0 ? b.linked : null, (262143 & 8192) != 0 ? b.notes : null, (262143 & 16384) != 0 ? b.tags : null, (262143 & 32768) != 0 ? b.lastCode : null, (262143 & 65536) != 0 ? b.lastCodeAt : 0L, (262143 & 131072) != 0 ? b.autonomy : null, (262143 & 262144) != 0 ? b.outbox : (List) destination$iv$iv);
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.mail.MailOutbox$schedule$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MailSend.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.mail.MailOutbox$schedule$1", f = "MailSend.kt", i = {1}, l = {103, 106}, m = "invokeSuspend", n = {"m"}, s = {"L$0"})
    static final class C00381 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $app;
        final /* synthetic */ String $mailboxId;
        final /* synthetic */ SendRecord $r;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00381(SendRecord sendRecord, Context context, String str, Continuation<? super C00381> continuation) {
            super(2, continuation);
            this.$r = sendRecord;
            this.$app = context;
            this.$mailboxId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00381(this.$r, this.$app, this.$mailboxId, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x004a  */
        /* JADX WARN: Code duplicated, block: B:15:0x004d  */
        /* JADX WARN: Code duplicated, block: B:17:0x0061 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:18:0x0062  */
        /* JADX WARN: Code duplicated, block: B:21:0x0089  */
        public final Object invokeSuspend(Object $result) {
            Mailbox m;
            Object objDeliver;
            final String res;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (DelayKt.delay(NetworkStatusMonitor.TICK_MS, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    MailOutbox.pending.remove(this.$r.getId());
                    m = MailCore.INSTANCE.get(this.$app, this.$mailboxId);
                    if (m == null) {
                        return Unit.INSTANCE;
                    }
                    this.L$0 = m;
                    this.label = 2;
                    objDeliver = MailOutbox.INSTANCE.deliver(this.$app, m, this.$r, (Continuation) this);
                    if (objDeliver == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objDeliver;
                    res = (String) $result;
                    MailCore mailCore = MailCore.INSTANCE;
                    Context context = this.$app;
                    String str = this.$mailboxId;
                    final SendRecord sendRecord = this.$r;
                    mailCore.update(context, str, new Function1() { // from class: com.openminis.app.mibot.mail.MailOutbox$schedule$1$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return MailOutbox.C00381.invokeSuspend$lambda$1(sendRecord, res, (Mailbox) obj);
                        }
                    });
                    MailNotify.INSTANCE.cancel(this.$app, this.$r.getId().hashCode());
                    if (res != null) {
                        MailNotify.post$default(MailNotify.INSTANCE, this.$app, "发信失败 · " + m.getAddress(), res, 0, 8, null);
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    MailOutbox.pending.remove(this.$r.getId());
                    m = MailCore.INSTANCE.get(this.$app, this.$mailboxId);
                    if (m == null) {
                        return Unit.INSTANCE;
                    }
                    this.L$0 = m;
                    this.label = 2;
                    objDeliver = MailOutbox.INSTANCE.deliver(this.$app, m, this.$r, (Continuation) this);
                    if (objDeliver == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objDeliver;
                    res = (String) $result;
                    MailCore mailCore2 = MailCore.INSTANCE;
                    Context context2 = this.$app;
                    String str2 = this.$mailboxId;
                    final SendRecord sendRecord2 = this.$r;
                    mailCore2.update(context2, str2, new Function1() { // from class: com.openminis.app.mibot.mail.MailOutbox$schedule$1$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return MailOutbox.C00381.invokeSuspend$lambda$1(sendRecord2, res, (Mailbox) obj);
                        }
                    });
                    MailNotify.INSTANCE.cancel(this.$app, this.$r.getId().hashCode());
                    if (res != null) {
                        MailNotify.post$default(MailNotify.INSTANCE, this.$app, "发信失败 · " + m.getAddress(), res, 0, 8, null);
                    }
                    return Unit.INSTANCE;
                case 2:
                    Mailbox m2 = (Mailbox) this.L$0;
                    ResultKt.throwOnFailure($result);
                    m = m2;
                    res = (String) $result;
                    MailCore mailCore3 = MailCore.INSTANCE;
                    Context context3 = this.$app;
                    String str3 = this.$mailboxId;
                    final SendRecord sendRecord3 = this.$r;
                    mailCore3.update(context3, str3, new Function1() { // from class: com.openminis.app.mibot.mail.MailOutbox$schedule$1$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return MailOutbox.C00381.invokeSuspend$lambda$1(sendRecord3, res, (Mailbox) obj);
                        }
                    });
                    MailNotify.INSTANCE.cancel(this.$app, this.$r.getId().hashCode());
                    if (res != null) {
                        MailNotify.post$default(MailNotify.INSTANCE, this.$app, "发信失败 · " + m.getAddress(), res, 0, 8, null);
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Mailbox invokeSuspend$lambda$1(SendRecord $r, String $res, Mailbox b) {
            Iterable $this$map$iv = b.getOutbox();
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                SendRecord it = (SendRecord) item$iv$iv;
                destination$iv$iv.add(Intrinsics.areEqual(it.getId(), $r.getId()) ? it.copy((159 & 1) != 0 ? it.id : null, (159 & 2) != 0 ? it.at : 0L, (159 & 4) != 0 ? it.to : null, (159 & 8) != 0 ? it.subject : null, (159 & 16) != 0 ? it.text : null, (159 & 32) != 0 ? it.state : $res == null ? "sent" : "failed", (159 & 64) != 0 ? it.detail : $res == null ? "" : $res, (159 & AesGcmKeyCipher.TAG_BITS) != 0 ? it.kind : null) : it);
            }
            return b.copy((262143 & 1) != 0 ? b.id : null, (262143 & 2) != 0 ? b.provider : null, (262143 & 4) != 0 ? b.address : null, (262143 & 8) != 0 ? b.passEnc : null, (262143 & 16) != 0 ? b.tokenEnc : null, (262143 & 32) != 0 ? b.varsEnc : null, (262143 & 64) != 0 ? b.tokenExpiry : 0L, (262143 & AesGcmKeyCipher.TAG_BITS) != 0 ? b.lifetimeEnd : 0L, (262143 & 256) != 0 ? b.createdAt : 0L, (262143 & 512) != 0 ? b.lastLogin : 0L, (262143 & 1024) != 0 ? b.probe : null, (262143 & 2048) != 0 ? b.messageCount : 0, (262143 & 4096) != 0 ? b.linked : null, (262143 & 8192) != 0 ? b.notes : null, (262143 & 16384) != 0 ? b.tags : null, (262143 & 32768) != 0 ? b.lastCode : null, (262143 & 65536) != 0 ? b.lastCodeAt : 0L, (262143 & 131072) != 0 ? b.autonomy : null, (262143 & 262144) != 0 ? b.outbox : (List) destination$iv$iv);
        }
    }

    private final void schedule(Context app, String mailboxId, SendRecord r) {
        MailNotify.INSTANCE.undo(app, mailboxId, r);
        pending.put(r.getId(), BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new C00381(r, app, mailboxId, null), 3, (Object) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object deliver(Context ctx, Mailbox m, SendRecord r, Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objCall;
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
                if (Intrinsics.areEqual(m.getProvider(), MailDemo.ID)) {
                    MailDemo.INSTANCE.deliver(ctx, m, r);
                    return null;
                }
                MailProvider p = MailProviders.INSTANCE.get(ctx, m.getProvider());
                if (p == null) {
                    return "平台缺失";
                }
                JSONObject spec = p.step(r.getKind());
                if (spec == null && (spec = p.step("send")) == null) {
                    return "平台不支持 " + r.getKind();
                }
                HashMap vars = new HashMap();
                vars.put("address", m.getAddress());
                vars.put("to", r.getTo());
                vars.put("subject", r.getSubject());
                vars.put("text", r.getText());
                vars.put("id", r.getDetail());
                String it = MailCore.INSTANCE.reveal(m.getTokenEnc());
                if (it != null) {
                    vars.put("token", it);
                }
                vars.putAll(MailProviders.INSTANCE.configVars(ctx, p));
                anonymousClass1.label = 1;
                objCall = MailHttp.INSTANCE.call(spec, vars, anonymousClass1);
                if (objCall == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objCall = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        MailHttp.Resp resp = (MailHttp.Resp) objCall;
        if (resp.getOk()) {
            return null;
        }
        return "HTTP " + (resp.getCode() < 0 ? resp.getError() : Boxing.boxInt(resp.getCode())) + " " + StringsKt.take(resp.getBody(), 160);
    }
}
