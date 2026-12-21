package com.openminis.app.mibot.vault;

import android.content.Context;
import com.mibot.core.uistate.UiStates;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.plugins.DshToolPolicy;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: VaultBroker.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001 B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bJ8\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u0014J6\u0010\u0015\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u0018J\u001c\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\r\u001a\u00020\u000eJ\"\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/openminis/app/mibot/vault/VaultBroker;", "", "<init>", "()V", "PLACEHOLDER", "Lkotlin/text/Regex;", "HIGH_RISK", "", "", "isHighRisk", "", "text", "authorize", "ctx", "Landroid/content/Context;", "e", "Lcom/openminis/app/mibot/vault/VaultEntry;", "actor", "purpose", "highRisk", "(Landroid/content/Context;Lcom/openminis/app/mibot/vault/VaultEntry;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "substitute", "Lcom/openminis/app/mibot/vault/VaultBroker$Substitution;", "jsonEscape", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scrub", "output", "secrets", "knownSecrets", "envFor", "", "secret", "Substitution", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VaultBroker {
    public static final VaultBroker INSTANCE = new VaultBroker();
    private static final Regex PLACEHOLDER = new Regex("\\{\\{vault:([A-Za-z0-9_-]+)(?:\\.(secret|password|username))?\\}\\}");
    private static final List<String> HIGH_RISK = CollectionsKt.listOf((Object[]) new String[]{"pay", "payment", "purchase", "buy", "checkout", "transfer", "withdraw", "delete", "remove account", "send as", "post as", "支付", "付款", "购买", "转账", "提现", "删除", "注销", "以我的名义", "发送"});
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.mibot.vault.VaultBroker$authorize$1, reason: invalid class name */
    /* JADX INFO: compiled from: VaultBroker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.vault.VaultBroker", f = "VaultBroker.kt", i = {0, 0, 0, 0}, l = {127}, m = "authorize", n = {"ctx", "e", "actor", "purpose"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VaultBroker.this.authorize(null, null, null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.vault.VaultBroker$substitute$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VaultBroker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.vault.VaultBroker", f = "VaultBroker.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {TarConstants.LF_OFFSET}, m = "substitute", n = {"this", "ctx", "text", "actor", "purpose", "authorized", "secrets", "out", "m", "id", "field", "e", "jsonEscape", "highRisk"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "L$11", "L$12", "Z$0", "Z$1"})
    static final class C16401 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        C16401(Continuation<? super C16401> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VaultBroker.this.substitute(null, null, null, null, false, this);
        }
    }

    private VaultBroker() {
    }

    public final boolean isHighRisk(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String t = text.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(t, "toLowerCase(...)");
        Iterable $this$any$iv = HIGH_RISK;
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            String it = (String) element$iv;
            if (StringsKt.contains$default((CharSequence) t, (CharSequence) it, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x013a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0163  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object authorize(Context ctx, VaultEntry e, String str, String purpose, boolean highRisk, Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        String actor;
        String purpose2;
        VaultEntry e2;
        Context ctx2;
        String str2;
        String str3;
        Object objAsk;
        String purpose3;
        boolean ok;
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
                actor = str;
                if (e.getPermission() == VaultPermission.DISABLED) {
                    VaultStore.INSTANCE.log(ctx, e, actor, purpose, UiStates.DISABLED);
                    return "Account " + e.getId() + " is disabled for AI use (禁用). Ask the user to enable it in 账号台账.";
                }
                boolean needAsk = e.getPermission() == VaultPermission.ASK || highRisk;
                if (!needAsk) {
                    purpose2 = purpose;
                    e2 = e;
                    ctx2 = ctx;
                } else {
                    if (highRisk) {
                        str2 = "高风险操作需确认";
                        str3 = "Confirm a high-risk action";
                    } else {
                        str2 = "允许使用账号？";
                        str3 = "Allow account use?";
                    }
                    String strTc = LangKt.tc(ctx, str2, str3);
                    String strTc2 = LangKt.tc(ctx, "AI 请求使用「" + e.getSite() + ScheduledTaskDetailModel.CARD_SEPARATOR + e.getUsername() + "」\n用途：" + purpose + "\n\n密码不会显示给 AI。", "The AI wants to use \"" + e.getSite() + ScheduledTaskDetailModel.CARD_SEPARATOR + e.getUsername() + "\"\nPurpose: " + purpose + "\n\nThe secret is never shown to the AI.");
                    VaultConfirmBus vaultConfirmBus = VaultConfirmBus.INSTANCE;
                    boolean z = highRisk;
                    anonymousClass1.L$0 = ctx;
                    anonymousClass1.L$1 = e;
                    anonymousClass1.L$2 = actor;
                    anonymousClass1.L$3 = purpose;
                    anonymousClass1.label = 1;
                    objAsk = vaultConfirmBus.ask(strTc, strTc2, z, anonymousClass1);
                    if (objAsk == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    purpose3 = purpose;
                    e2 = e;
                    ctx2 = ctx;
                    ok = ((Boolean) objAsk).booleanValue();
                    if (!ok) {
                        purpose2 = purpose3;
                    } else {
                        VaultStore.INSTANCE.log(ctx2, e2, actor, purpose3, "denied");
                        return "The user denied use of account " + e2.getId() + ". Do not retry without asking.";
                    }
                }
                VaultStore.INSTANCE.log(ctx2, e2, actor, purpose2, "allowed");
                return null;
            case 1:
                String purpose4 = (String) anonymousClass1.L$3;
                String actor2 = (String) anonymousClass1.L$2;
                VaultEntry e3 = (VaultEntry) anonymousClass1.L$1;
                Context ctx3 = (Context) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objAsk = $result;
                purpose3 = purpose4;
                actor = actor2;
                e2 = e3;
                ctx2 = ctx3;
                ok = ((Boolean) objAsk).booleanValue();
                if (!ok) {
                    purpose2 = purpose3;
                    VaultStore.INSTANCE.log(ctx2, e2, actor, purpose2, "allowed");
                    return null;
                }
                VaultStore.INSTANCE.log(ctx2, e2, actor, purpose3, "denied");
                return "The user denied use of account " + e2.getId() + ". Do not retry without asking.";
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: compiled from: VaultBroker.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/mibot/vault/VaultBroker$Substitution;", "", "text", "", "secrets", "", "error", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getSecrets", "()Ljava/util/List;", "getError", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Substitution {
        public static final int $stable = 8;
        private final String error;
        private final List<String> secrets;
        private final String text;

        public Substitution(String text, List<String> secrets, String error) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(secrets, "secrets");
            this.text = text;
            this.secrets = secrets;
            this.error = error;
        }

        public final String getError() {
            return this.error;
        }

        public final List<String> getSecrets() {
            return this.secrets;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0144  */
    /* JADX WARN: Code duplicated, block: B:29:0x016e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0171  */
    /* JADX WARN: Code duplicated, block: B:32:0x0175  */
    /* JADX WARN: Code duplicated, block: B:37:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:39:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:41:0x01ee A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:45:0x0204  */
    /* JADX WARN: Code duplicated, block: B:47:0x0210  */
    /* JADX WARN: Code duplicated, block: B:48:0x0231  */
    /* JADX WARN: Code duplicated, block: B:51:0x025c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0269  */
    /* JADX WARN: Code duplicated, block: B:54:0x0277  */
    /* JADX WARN: Code duplicated, block: B:58:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:60:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:61:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x01ef -> B:43:0x0200). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x0231 -> B:49:0x0252). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object substitute(android.content.Context r27, java.lang.String r28, java.lang.String r29, java.lang.String r30, boolean r31, kotlin.coroutines.Continuation<? super com.openminis.app.mibot.vault.VaultBroker.Substitution> r32) {
        /*
            Method dump skipped, instruction units count: 766
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.mibot.vault.VaultBroker.substitute(android.content.Context, java.lang.String, java.lang.String, java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String scrub(String output, List<String> secrets) {
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(secrets, "secrets");
        List<String> $this$filter$iv = secrets;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (it.length() >= 4) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$fold$iv = (List) destination$iv$iv;
        String strReplace$default = output;
        for (Object element$iv : $this$fold$iv) {
            String s = (String) element$iv;
            String acc = strReplace$default;
            strReplace$default = StringsKt.replace$default(acc, s, DshToolPolicy.MASK, false, 4, (Object) null);
        }
        return strReplace$default;
    }

    public final List<String> knownSecrets(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        VaultStore.INSTANCE.ensureLoaded(ctx);
        Iterable $this$mapNotNull$iv = VaultStore.INSTANCE.entries(ctx).getValue();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            VaultEntry e = (VaultEntry) element$iv$iv$iv;
            String strRevealSecret$app_githubDebug = e.getHasSecret() ? VaultStore.INSTANCE.revealSecret$app_githubDebug(ctx, e) : null;
            if (strRevealSecret$app_githubDebug != null) {
                destination$iv$iv.add(strRevealSecret$app_githubDebug);
            }
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (it.length() >= 4) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        return CollectionsKt.distinct((List) destination$iv$iv2);
    }

    public final Map<String, String> envFor(VaultEntry e, String secret) {
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(secret, "secret");
        return MapsKt.mapOf(TuplesKt.to("VAULT_ID", e.getId()), TuplesKt.to("VAULT_SITE", e.getSite()), TuplesKt.to("VAULT_USERNAME", e.getUsername()), TuplesKt.to("VAULT_SECRET", secret), TuplesKt.to("VAULT_PASSWORD", secret));
    }
}
