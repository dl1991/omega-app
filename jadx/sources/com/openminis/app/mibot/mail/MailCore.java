package com.openminis.app.mibot.mail;

import android.content.Context;
import android.util.Base64;
import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.settings.AesGcmKeyCipher;
import com.openminis.app.mibot.settings.Automation;
import com.openminis.app.mibot.vault.VaultCrypto;
import com.openminis.app.ui.navigation.Routes;
import java.io.File;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.internal.http.StatusLine;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MailCore.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u001a\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00152\u0006\u0010\u0011\u001a\u00020\u0012J\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0018\u0010\u001a\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001cJ*\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001c2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0 J\u0018\u0010!\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\bH\u0002J\u0012\u0010#\u001a\u0004\u0018\u00010\u001c2\b\u0010$\u001a\u0004\u0018\u00010\u001cJ\u0014\u0010$\u001a\u0004\u0018\u00010\u001c2\b\u0010%\u001a\u0004\u0018\u00010\u001cH\u0002J\b\u0010&\u001a\u00020\u001cH\u0002J\b\u0010'\u001a\u00020\u001cH\u0002J,\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0)2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\b2\u0006\u0010*\u001a\u00020+H\u0002J\u0010\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0002JH\u00100\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u00103\u001a\u00020\f2\u000e\b\u0002\u00104\u001a\b\u0012\u0004\u0012\u00020\u001c05H\u0086@¢\u0006\u0002\u00106J(\u00107\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010*\u001a\u00020+2\b\u00102\u001a\u0004\u0018\u00010\u001cH\u0082@¢\u0006\u0002\u00108J\u000e\u00109\u001a\u00020:2\u0006\u0010\u0011\u001a\u00020\u0012J\u001e\u0010;\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010<J.\u0010=\u001a\b\u0012\u0004\u0012\u00020>0\u00072\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010?\u001a\u00020\b2\b\b\u0002\u0010@\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010AJ&\u0010B\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\b2\u0006\u0010C\u001a\u00020>H\u0086@¢\u0006\u0002\u0010DJ\u000e\u0010E\u001a\u00020\u001c2\u0006\u0010F\u001a\u00020\u001cJ\u001e\u0010L\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001c0M2\u0006\u0010N\u001a\u00020\u001cJ\\\u0010O\u001a\u0004\u0018\u00010P2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\b2\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010R\u001a\u00020S2\u000e\b\u0002\u0010T\u001a\b\u0012\u0004\u0012\u00020\u001c052\u0014\b\u0002\u0010U\u001a\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020\u00180 H\u0086@¢\u0006\u0002\u0010VJ<\u0010W\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020>0M0\u00072\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010X\u001a\u00020\u001c2\n\b\u0002\u0010Y\u001a\u0004\u0018\u00010\bH\u0086@¢\u0006\u0002\u0010ZJ\u001e\u0010[\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010<J\u001e\u0010\\\u001a\u00020]2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010*\u001a\u00020+H\u0086@¢\u0006\u0002\u0010^J\u001e\u0010_\u001a\u00020]2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010<J\u0016\u0010`\u001a\u00020a2\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010bJ\u0016\u0010c\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010.\u001a\u00020\nJ\u0016\u0010d\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001cJ$\u0010h\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00072\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010<J\u0016\u0010i\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010j\u001a\u00020\u001cJ\u001e\u0010k\u001a\u00020S2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010l\u001a\u00020\u001c2\u0006\u0010j\u001a\u00020\u001cJ\u0018\u0010m\u001a\u00020n2\u0006\u0010o\u001a\u00020\u001c2\u0006\u0010p\u001a\u00020qH\u0002J\u001e\u0010r\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\b2\u0006\u0010s\u001a\u00020\u001cR\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020HX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020HX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020HX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020HX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010e\u001a\u0012\u0012\u0004\u0012\u00020\u001c0fj\b\u0012\u0004\u0012\u00020\u001c`gX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006u"}, d2 = {"Lcom/openminis/app/mibot/mail/MailCore;", "", "<init>", "()V", "lock", "_boxes", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/openminis/app/mibot/mail/Mailbox;", "_rules", "Lcom/openminis/app/mibot/mail/WatchRule;", "loaded", "", "rnd", "Ljava/security/SecureRandom;", "dir", "Ljava/io/File;", "ctx", "Landroid/content/Context;", "file", "boxes", "Lkotlinx/coroutines/flow/StateFlow;", "rules", "ensure", "", "persist", "get", "idOrAddr", "", "update", "id", "f", "Lkotlin/Function1;", "put", "m", "reveal", "enc", "s", "randLocal", "randPass", "varsOf", "", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/openminis/app/mibot/mail/MailProvider;", "classify", "Lcom/openminis/app/mibot/mail/ProbeStatus;", "r", "Lcom/openminis/app/mibot/mail/MailHttp$Resp;", "create", "providerId", "linkService", "needSend", "exclude", "", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createOn", "(Landroid/content/Context;Lcom/openminis/app/mibot/mail/MailProvider;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "defaultAutonomy", "Lcom/openminis/app/mibot/mail/MailAutonomy;", "login", "(Landroid/content/Context;Lcom/openminis/app/mibot/mail/Mailbox;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "inbox", "Lcom/openminis/app/mibot/mail/MailMessage;", "m0", "retryLogin", "(Landroid/content/Context;Lcom/openminis/app/mibot/mail/Mailbox;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "read", NotificationCompat.CATEGORY_MESSAGE, "(Landroid/content/Context;Lcom/openminis/app/mibot/mail/Mailbox;Lcom/openminis/app/mibot/mail/MailMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "htmlToText", "h", "codeNear", "Lkotlin/text/Regex;", "codeBefore", "sixDigits", "linkRx", "extract", "Lkotlin/Pair;", "text", "waitCode", "Lcom/openminis/app/mibot/mail/FoundCode;", "fromDomain", "timeoutSec", "", "since", "onTick", "(Landroid/content/Context;Lcom/openminis/app/mibot/mail/Mailbox;Ljava/lang/String;ILjava/util/Set;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "search", "q", "box", "(Landroid/content/Context;Ljava/lang/String;Lcom/openminis/app/mibot/mail/Mailbox;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "probeProvider", "Lcom/openminis/app/mibot/mail/ProbeResult;", "(Landroid/content/Context;Lcom/openminis/app/mibot/mail/MailProvider;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "probe", "keepAlive", "Lcom/openminis/app/mibot/mail/MailCore$KeepAliveReport;", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addRule", "removeRule", "seenForRules", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "runWatch", "export", "passphrase", "import", "json", "pbk", "Ljavax/crypto/spec/SecretKeySpec;", "pass", "salt", "", "link", NotificationCompat.CATEGORY_SERVICE, "KeepAliveReport", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MailCore {
    private static volatile boolean loaded;
    public static final MailCore INSTANCE = new MailCore();
    private static final Object lock = new Object();
    private static final MutableStateFlow<List<Mailbox>> _boxes = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
    private static final MutableStateFlow<List<WatchRule>> _rules = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
    private static final SecureRandom rnd = new SecureRandom();
    private static final Regex codeNear = new Regex("(?i)(验证码|校验码|动态码|确认码|激活码|verification code|security code|one[- ]time|otp|code|驗證碼|코드|認証コード)[^0-9A-Za-z]{0,40}([0-9]{4,8})");
    private static final Regex codeBefore = new Regex("(?i)\\b([0-9]{4,8})\\b[^0-9]{0,30}(是你的|为您的|is your|是您的).{0,12}(验证码|code)");
    private static final Regex sixDigits = new Regex("(?<![0-9#])([0-9]{6})(?![0-9])");
    private static final Regex linkRx = new Regex("https?://[^\\s\"'<>()]+", RegexOption.IGNORE_CASE);
    private static final HashSet<String> seenForRules = new HashSet<>();
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.mibot.mail.MailCore$create$1, reason: invalid class name */
    /* JADX INFO: compiled from: MailCore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.mail.MailCore", f = "MailCore.kt", i = {0, 0, 0, 0, 0, 0}, l = {237}, m = "create", n = {"this", "ctx", "providerId", "linkService", "errors", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$6"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MailCore.this.create(null, null, null, false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.mail.MailCore$createOn$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MailCore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.mail.MailCore", f = "MailCore.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {251}, m = "createOn", n = {"this", "ctx", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "linkService", "vars", "expiresAt", "st"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7"})
    static final class C16071 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        C16071(Continuation<? super C16071> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MailCore.this.createOn(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.mail.MailCore$delete$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MailCore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.mail.MailCore", f = "MailCore.kt", i = {0, 0}, l = {403}, m = "delete", n = {"ctx", "m"}, s = {"L$0", "L$1"})
    static final class C16081 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C16081(Continuation<? super C16081> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MailCore.this.delete(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.mail.MailCore$inbox$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MailCore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.mail.MailCore", f = "MailCore.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {305, StatusLine.HTTP_TEMP_REDIRECT, StatusLine.HTTP_PERM_REDIRECT, StatusLine.HTTP_PERM_REDIRECT}, m = "inbox", n = {"this", "ctx", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "m", "retryLogin", "this", "ctx", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "m", "spec", "retryLogin", "this", "ctx", "m", "spec", "r"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class C16091 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C16091(Continuation<? super C16091> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MailCore.this.inbox(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.mail.MailCore$keepAlive$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MailCore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.mail.MailCore", f = "MailCore.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {463, TarConstants.XSTAR_MULTIVOLUME_OFFSET, 467}, m = "keepAlive", n = {"this", "ctx", "failed", "expiring", "m", MainScreenWatch.KEY_NOW, "ok", "this", "ctx", "failed", "expiring", "m", MainScreenWatch.KEY_NOW, "ok", "this", "ctx", "failed", "expiring", MainScreenWatch.KEY_NOW, "ok"}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$5", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "J$0", "I$0"})
    static final class C16101 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C16101(Continuation<? super C16101> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MailCore.this.keepAlive(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.mail.MailCore$login$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MailCore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.mail.MailCore", f = "MailCore.kt", i = {0, 0, 0, 0, 0, 0}, l = {288}, m = "login", n = {"this", "ctx", "m", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "vars", "st"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$6"})
    static final class C16111 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C16111(Continuation<? super C16111> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MailCore.this.login(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.mail.MailCore$probe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MailCore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.mail.MailCore", f = "MailCore.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {436, 439}, m = "probe", n = {"this", "ctx", "m", "t0", "this", "ctx", "m", "t0"}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "J$0"})
    static final class C16121 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C16121(Continuation<? super C16121> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MailCore.this.probe(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.mail.MailCore$probeProvider$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MailCore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.mail.MailCore", f = "MailCore.kt", i = {0, 0}, l = {417}, m = "probeProvider", n = {"this", MainScreenWatch.KEY_NOW}, s = {"L$0", "J$0"})
    static final class C16131 extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C16131(Continuation<? super C16131> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MailCore.this.probeProvider(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.mail.MailCore$read$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MailCore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.mail.MailCore", f = "MailCore.kt", i = {0, 0}, l = {332}, m = "read", n = {NotificationCompat.CATEGORY_MESSAGE, "spec"}, s = {"L$0", "L$1"})
    static final class C16141 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C16141(Continuation<? super C16141> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MailCore.this.read(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.mail.MailCore$runWatch$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MailCore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.mail.MailCore", f = "MailCore.kt", i = {0, 0, 0, 0}, l = {483}, m = "runWatch", n = {"ctx", "m", "rules", "hits"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class C16151 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C16151(Continuation<? super C16151> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MailCore.this.runWatch(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.mail.MailCore$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MailCore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.mail.MailCore", f = "MailCore.kt", i = {0, 0, 0, 0}, l = {393}, m = "search", n = {"ctx", "needle", "destination$iv$iv", "b"}, s = {"L$0", "L$1", "L$2", "L$4"})
    static final class C16161 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C16161(Continuation<? super C16161> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MailCore.this.search(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.mail.MailCore$waitCode$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MailCore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.mail.MailCore", f = "MailCore.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {373, 378, 385}, m = "waitCode", n = {"this", "ctx", "m", "fromDomain", "onTick", "seen", "deadline", "round", "this", "ctx", "m", "fromDomain", "onTick", "seen", NotificationCompat.CATEGORY_MESSAGE, "deadline", "round", "this", "ctx", "m", "fromDomain", "onTick", "seen", "deadline", "round"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "I$0"})
    static final class C16171 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        C16171(Continuation<? super C16171> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MailCore.this.waitCode(null, null, null, 0, null, null, this);
        }
    }

    private MailCore() {
    }

    private final File dir(Context ctx) {
        File $this$dir_u24lambda_u240 = new File(ctx.getApplicationContext().getFilesDir(), "mibot-mail");
        $this$dir_u24lambda_u240.mkdirs();
        return $this$dir_u24lambda_u240;
    }

    private final File file(Context ctx) {
        return new File(dir(ctx), "ledger.json");
    }

    public final StateFlow<List<Mailbox>> boxes(Context ctx) throws Throwable {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ensure(ctx);
        return FlowKt.asStateFlow(_boxes);
    }

    public final List<WatchRule> rules(Context ctx) throws Throwable {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ensure(ctx);
        return _rules.getValue();
    }

    private final void ensure(Context ctx) throws Throwable {
        List<Mailbox> listEmptyList;
        List<WatchRule> listEmptyList2;
        Object objM13175constructorimpl;
        if (loaded) {
            return;
        }
        synchronized (lock) {
            int i = 0;
            try {
                if (loaded) {
                    return;
                }
                MailCore $this$ensure_u24lambda_u247_u24lambda_u246 = INSTANCE;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    try {
                        JSONObject o = new JSONObject(FilesKt.readText$default($this$ensure_u24lambda_u247_u24lambda_u246.file(ctx), null, 1, null));
                        MutableStateFlow<List<Mailbox>> mutableStateFlow = _boxes;
                        JSONArray a = o.optJSONArray("mailboxes");
                        if (a != null) {
                            try {
                                Iterable $this$mapNotNull$iv = RangesKt.until(0, a.length());
                                Collection destination$iv$iv = new ArrayList();
                                Iterator<Integer> it = $this$mapNotNull$iv.iterator();
                                while (it.hasNext()) {
                                    int element$iv$iv$iv = ((IntIterator) it).nextInt();
                                    try {
                                        Result.Companion companion2 = Result.INSTANCE;
                                        Mailbox.Companion companion3 = Mailbox.INSTANCE;
                                        try {
                                            JSONObject jSONObject = a.getJSONObject(element$iv$iv$iv);
                                            Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                                            objM13175constructorimpl = Result.m13175constructorimpl(companion3.from(jSONObject));
                                        } catch (Throwable th) {
                                            th = th;
                                            Result.Companion companion4 = Result.INSTANCE;
                                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                        objM13175constructorimpl = null;
                                    }
                                    Mailbox mailbox = (Mailbox) objM13175constructorimpl;
                                    if (mailbox != null) {
                                        destination$iv$iv.add(mailbox);
                                    }
                                }
                                listEmptyList = (List) destination$iv$iv;
                            } catch (Throwable th3) {
                                th = th3;
                                try {
                                    Result.Companion companion5 = Result.INSTANCE;
                                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                                    loaded = true;
                                    Unit unit = Unit.INSTANCE;
                                    return;
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                            }
                        } else {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        mutableStateFlow.setValue(listEmptyList);
                        MutableStateFlow<List<WatchRule>> mutableStateFlow2 = _rules;
                        JSONArray a2 = o.optJSONArray("rules");
                        try {
                            if (a2 != null) {
                                Iterable $this$mapNotNull$iv2 = RangesKt.until(0, a2.length());
                                Collection destination$iv$iv2 = new ArrayList();
                                Iterator<Integer> it2 = $this$mapNotNull$iv2.iterator();
                                while (it2.hasNext()) {
                                    int element$iv$iv$iv2 = ((IntIterator) it2).nextInt();
                                    int i2 = i;
                                    JSONObject p0 = a2.optJSONObject(element$iv$iv$iv2);
                                    WatchRule watchRuleFrom = p0 != null ? WatchRule.INSTANCE.from(p0) : null;
                                    if (watchRuleFrom != null) {
                                        destination$iv$iv2.add(watchRuleFrom);
                                    }
                                    i = i2;
                                    a2 = a2;
                                }
                                listEmptyList2 = (List) destination$iv$iv2;
                            } else {
                                listEmptyList2 = CollectionsKt.emptyList();
                            }
                            mutableStateFlow2.setValue(listEmptyList2);
                            Result.m13175constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th5) {
                            th = th5;
                            Result.Companion companion6 = Result.INSTANCE;
                            Result.m13175constructorimpl(ResultKt.createFailure(th));
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        Result.Companion companion7 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th));
                        loaded = true;
                        Unit unit2 = Unit.INSTANCE;
                        return;
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
                loaded = true;
                Unit unit3 = Unit.INSTANCE;
                return;
            } catch (Throwable th8) {
                th = th8;
            }
            throw th;
        }
    }

    private final void persist(Context ctx) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("version", 1);
        JSONArray a = new JSONArray();
        Iterable $this$forEach$iv = _boxes.getValue();
        for (Object element$iv : $this$forEach$iv) {
            Mailbox it = (Mailbox) element$iv;
            a.put(it.toJson());
        }
        Unit unit = Unit.INSTANCE;
        JSONObject jSONObjectPut2 = jSONObjectPut.put("mailboxes", a);
        JSONArray a2 = new JSONArray();
        Iterable $this$forEach$iv2 = _rules.getValue();
        for (Object element$iv2 : $this$forEach$iv2) {
            WatchRule it2 = (WatchRule) element$iv2;
            a2.put(it2.toJson());
        }
        Unit unit2 = Unit.INSTANCE;
        JSONObject o = jSONObjectPut2.put("rules", a2);
        try {
            Result.Companion companion = Result.INSTANCE;
            MailCore $this$persist_u24lambda_u2412 = this;
            File file = $this$persist_u24lambda_u2412.file(ctx);
            String string = o.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            FilesKt.writeText$default(file, string, null, 2, null);
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x005d  */
    public final Mailbox get(Context ctx, String idOrAddr) throws Throwable {
        Object next;
        boolean z;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(idOrAddr, "idOrAddr");
        ensure(ctx);
        String k = StringsKt.trim((CharSequence) idOrAddr).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(k, "toLowerCase(...)");
        Iterator<T> it = _boxes.getValue().iterator();
        while (it.hasNext()) {
            next = it.next();
            Mailbox it2 = (Mailbox) next;
            if (Intrinsics.areEqual(it2.getId(), k)) {
                z = true;
            } else {
                String lowerCase = it2.getAddress().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase, k)) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z) {
                return (Mailbox) next;
            }
        }
        next = null;
        return (Mailbox) next;
    }

    public final void update(Context ctx, String id, Function1<? super Mailbox, Mailbox> f) throws Throwable {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(f, "f");
        ensure(ctx);
        synchronized (lock) {
            MutableStateFlow<List<Mailbox>> mutableStateFlow = _boxes;
            Iterable $this$map$iv = _boxes.getValue();
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                Mailbox it = (Mailbox) item$iv$iv;
                if (Intrinsics.areEqual(it.getId(), id)) {
                    it = f.invoke(it);
                }
                destination$iv$iv.add(it);
            }
            mutableStateFlow.setValue((List) destination$iv$iv);
            INSTANCE.persist(ctx);
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void put(Context ctx, Mailbox m) throws Throwable {
        ensure(ctx);
        synchronized (lock) {
            try {
                MutableStateFlow<List<Mailbox>> mutableStateFlow = _boxes;
                Iterable $this$filterNot$iv = _boxes.getValue();
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filterNot$iv) {
                    Mailbox it = (Mailbox) element$iv$iv;
                    if (!Intrinsics.areEqual(it.getId(), m.getId())) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                try {
                    mutableStateFlow.setValue(CollectionsKt.plus((Collection<? extends Mailbox>) destination$iv$iv, m));
                    try {
                        INSTANCE.persist(ctx);
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public final String reveal(String enc) {
        Object objM13175constructorimpl;
        if (enc != null) {
            MailCore mailCore = INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(VaultCrypto.INSTANCE.decrypt(enc));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            return (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
        }
        return null;
    }

    private final String enc(String s) {
        if (s != null) {
            String str = s.length() > 0 ? s : null;
            if (str != null) {
                String it = str;
                return VaultCrypto.INSTANCE.encrypt(it);
            }
            return null;
        }
        return null;
    }

    private final String randLocal() {
        Iterable $this$map$iv = new IntRange(1, 9);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterator<Integer> it = $this$map$iv.iterator();
        while (it.hasNext()) {
            ((IntIterator) it).nextInt();
            destination$iv$iv.add(Character.valueOf("abcdefghijkmnpqrstuvwxyz23456789".charAt(rnd.nextInt("abcdefghijkmnpqrstuvwxyz23456789".length()))));
        }
        return "mb" + CollectionsKt.joinToString$default((List) destination$iv$iv, "", null, null, 0, null, null, 62, null);
    }

    private final String randPass() {
        Iterable $this$map$iv = new IntRange(1, 16);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterator<Integer> it = $this$map$iv.iterator();
        while (it.hasNext()) {
            ((IntIterator) it).nextInt();
            destination$iv$iv.add(Character.valueOf("ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnpqrstuvwxyz23456789".charAt(rnd.nextInt("ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnpqrstuvwxyz23456789".length()))));
        }
        return CollectionsKt.joinToString$default((List) destination$iv$iv, "", null, null, 0, null, null, 62, null) + "!9";
    }

    private final Map<String, String> varsOf(Context ctx, Mailbox m, MailProvider p) {
        Object objM13175constructorimpl;
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("address", m.getAddress()), TuplesKt.to(ImagesContract.LOCAL, m.getLocal()), TuplesKt.to("domain", m.getDomain()));
        String it = reveal(m.getPassEnc());
        if (it != null) {
            mapMutableMapOf.put("pass", it);
        }
        String it2 = reveal(m.getTokenEnc());
        if (it2 != null) {
            mapMutableMapOf.put(HelperHandoff.KEY_TOKEN, it2);
        }
        String s = reveal(m.getVarsEnc());
        if (s != null) {
            MailCore mailCore = INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                JSONObject o = new JSONObject(s);
                Iterator<String> itKeys = o.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    Object element$iv = itKeys.next();
                    String k = (String) element$iv;
                    mapMutableMapOf.put(k, o.optString(k));
                }
                objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Result.m13174boximpl(objM13175constructorimpl);
        }
        mapMutableMapOf.putAll(MailProviders.INSTANCE.configVars(ctx, p));
        return mapMutableMapOf;
    }

    private final ProbeStatus classify(MailHttp.Resp r) {
        if (r.getCode() == -1) {
            return ProbeStatus.PLATFORM_DOWN;
        }
        if (r.getCode() == 401 || r.getCode() == 403) {
            return ProbeStatus.TOKEN_EXPIRED;
        }
        if (r.getCode() == 404 || r.getCode() == 410) {
            return ProbeStatus.DELETED;
        }
        if (r.getCode() == 429) {
            return ProbeStatus.RATE_LIMITED;
        }
        if (r.getCode() >= 500) {
            return ProbeStatus.PLATFORM_DOWN;
        }
        return r.getOk() ? ProbeStatus.OK : ProbeStatus.ERROR;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x023a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x0176 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x009b  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:63:0x0160  */
    /* JADX WARN: Code duplicated, block: B:68:0x01bc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:73:0x01db A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:74:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:86:0x0201  */
    /* JADX WARN: Code duplicated, block: B:87:0x0203  */
    /* JADX WARN: Code duplicated, block: B:90:0x0208  */
    /* JADX WARN: Code duplicated, block: B:92:0x020b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0218  */
    /* JADX WARN: Code duplicated, block: B:95:0x021d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x01dc -> B:101:0x01e0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x01f1 -> B:84:0x01fb). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object create(android.content.Context r29, java.lang.String r30, java.lang.String r31, boolean r32, java.util.Set<java.lang.String> r33, kotlin.coroutines.Continuation<? super com.openminis.app.mibot.mail.Mailbox> r34) {
        /*
            Method dump skipped, instruction units count: 630
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.mibot.mail.MailCore.create(android.content.Context, java.lang.String, java.lang.String, boolean, java.util.Set, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:149:0x01b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:22:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:24:0x0118 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x0119  */
    /* JADX WARN: Code duplicated, block: B:28:0x0130  */
    /* JADX WARN: Code duplicated, block: B:30:0x0138  */
    /* JADX WARN: Code duplicated, block: B:32:0x013e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0141  */
    /* JADX WARN: Code duplicated, block: B:36:0x0174  */
    /* JADX WARN: Code duplicated, block: B:38:0x0182  */
    /* JADX WARN: Code duplicated, block: B:41:0x0195  */
    /* JADX WARN: Code duplicated, block: B:43:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:46:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:48:0x01de  */
    /* JADX WARN: Code duplicated, block: B:51:0x01ef A[LOOP:1: B:49:0x01e9->B:51:0x01ef, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x0239  */
    /* JADX WARN: Code duplicated, block: B:58:0x025a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0119 -> B:26:0x0128). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0222 -> B:53:0x0233). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object createOn(android.content.Context r59, com.openminis.app.mibot.mail.MailProvider r60, java.lang.String r61, kotlin.coroutines.Continuation<? super com.openminis.app.mibot.mail.Mailbox> r62) {
        /*
            Method dump skipped, instruction units count: 1248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.mibot.mail.MailCore.createOn(android.content.Context, com.openminis.app.mibot.mail.MailProvider, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final MailAutonomy defaultAutonomy(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return Automation.INSTANCE.isMax(ctx) ? MailAutonomy.AUTO : MailAutonomy.SERVICE;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ce A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:43:0x0104  */
    /* JADX WARN: Code duplicated, block: B:45:0x011e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0131  */
    /* JADX WARN: Code duplicated, block: B:64:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00cf -> B:34:0x00d8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object login(android.content.Context r20, com.openminis.app.mibot.mail.Mailbox r21, kotlin.coroutines.Continuation<? super java.lang.Boolean> r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.mibot.mail.MailCore.login(android.content.Context, com.openminis.app.mibot.mail.Mailbox, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Mailbox login$lambda$56(Map $vars, long $ttl, long $now, Mailbox it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String strEnc = INSTANCE.enc((String) $vars.get(HelperHandoff.KEY_TOKEN));
        if (strEnc == null) {
            strEnc = it.getTokenEnc();
        }
        return it.copy((522239 & 1) != 0 ? it.id : null, (522239 & 2) != 0 ? it.provider : null, (522239 & 4) != 0 ? it.address : null, (522239 & 8) != 0 ? it.passEnc : null, (522239 & 16) != 0 ? it.tokenEnc : strEnc, (522239 & 32) != 0 ? it.varsEnc : null, (522239 & 64) != 0 ? it.tokenExpiry : $ttl, (522239 & 128) != 0 ? it.lifetimeEnd : 0L, (522239 & 256) != 0 ? it.createdAt : 0L, (522239 & 512) != 0 ? it.lastLogin : $now, (522239 & 1024) != 0 ? it.probe : null, (522239 & 2048) != 0 ? it.messageCount : 0, (522239 & 4096) != 0 ? it.linked : null, (522239 & 8192) != 0 ? it.notes : null, (522239 & 16384) != 0 ? it.tags : null, (522239 & 32768) != 0 ? it.lastCode : null, (522239 & 65536) != 0 ? it.lastCodeAt : 0L, (522239 & 131072) != 0 ? it.autonomy : null, (522239 & 262144) != 0 ? it.outbox : null);
    }

    public static /* synthetic */ Object inbox$default(MailCore mailCore, Context context, Mailbox mailbox, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        return mailCore.inbox(context, mailbox, z, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x029d  */
    /* JADX WARN: Code duplicated, block: B:105:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:107:0x02be  */
    /* JADX WARN: Code duplicated, block: B:109:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:112:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:113:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:115:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:117:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:120:0x0323  */
    /* JADX WARN: Code duplicated, block: B:121:0x0326  */
    /* JADX WARN: Code duplicated, block: B:124:0x0339  */
    /* JADX WARN: Code duplicated, block: B:127:0x0349  */
    /* JADX WARN: Code duplicated, block: B:131:0x036f  */
    /* JADX WARN: Code duplicated, block: B:133:0x0390  */
    /* JADX WARN: Code duplicated, block: B:139:0x034d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x010e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0127  */
    /* JADX WARN: Code duplicated, block: B:45:0x0141 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x0142  */
    /* JADX WARN: Code duplicated, block: B:49:0x0154  */
    /* JADX WARN: Code duplicated, block: B:51:0x015c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:54:0x016a  */
    /* JADX WARN: Code duplicated, block: B:55:0x016c  */
    /* JADX WARN: Code duplicated, block: B:57:0x016f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0182 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x0183  */
    /* JADX WARN: Code duplicated, block: B:63:0x018f  */
    /* JADX WARN: Code duplicated, block: B:66:0x019a  */
    /* JADX WARN: Code duplicated, block: B:69:0x01af A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:74:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:76:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:82:0x0211  */
    /* JADX WARN: Code duplicated, block: B:84:0x0221  */
    /* JADX WARN: Code duplicated, block: B:87:0x022e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0253  */
    /* JADX WARN: Code duplicated, block: B:93:0x0267  */
    /* JADX WARN: Code duplicated, block: B:94:0x026a  */
    /* JADX WARN: Code duplicated, block: B:96:0x026d  */
    /* JADX WARN: Code duplicated, block: B:97:0x027a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0289  */
    public final Object inbox(Context context, Mailbox mailbox, boolean z, Continuation<? super List<MailMessage>> continuation) throws Throwable {
        C16091 c16091;
        MailCore mailCore;
        Mailbox m;
        Context ctx;
        boolean retryLogin;
        MailProvider p;
        MailProvider p2;
        Context ctx2;
        Mailbox m2;
        boolean retryLogin2;
        JSONObject spec;
        Object objCall;
        Mailbox m3;
        boolean retryLogin3;
        JSONObject spec2;
        MailCore mailCore2;
        Context ctx3;
        Mailbox mailbox2;
        MailHttp.Resp r;
        boolean z2;
        Object objLogin;
        JSONObject spec3;
        Mailbox m4;
        Context ctx4;
        MailCore mailCore3;
        Object root;
        JSONArray items;
        JSONObject map;
        Collection destination$iv$iv;
        Iterator<Integer> it;
        int i;
        Object objOpt;
        JSONObject jSONObject;
        String strInbox$lambda$65$f;
        String raw;
        String strInbox$lambda$65$f2;
        String strInbox$lambda$65$f3;
        Object $result;
        JSONArray items2;
        String r2;
        String strInbox$lambda$65$f4;
        String strInbox$lambda$65$f5;
        MailMessage mailMessage;
        MatchResult matchResultFind$default;
        List<String> groupValues;
        Object objBoxInt;
        Mailbox mailbox3;
        Object objInbox;
        if (continuation instanceof C16091) {
            c16091 = (C16091) continuation;
            if ((c16091.label & Integer.MIN_VALUE) != 0) {
                c16091.label -= Integer.MIN_VALUE;
            } else {
                c16091 = new C16091(continuation);
            }
        } else {
            c16091 = new C16091(continuation);
        }
        Object $result2 = c16091.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c16091.label) {
            case 0:
                ResultKt.throwOnFailure($result2);
                mailCore = this;
                m = mailbox;
                ctx = context;
                retryLogin = z;
                if (Intrinsics.areEqual(m.getProvider(), MailDemo.ID)) {
                    final List<MailMessage> listInbox = MailDemo.INSTANCE.inbox(m);
                    INSTANCE.update(ctx, m.getId(), new Function1() { // from class: com.openminis.app.mibot.mail.MailCore$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MailCore.inbox$lambda$58$lambda$57(listInbox, (Mailbox) obj);
                        }
                    });
                    return listInbox;
                }
                p = MailProviders.INSTANCE.get(ctx, m.getProvider());
                if (p == null) {
                    throw new MailException("platform " + m.getProvider() + " missing");
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                long tokenExpiry = m.getTokenExpiry();
                if (!(1 <= tokenExpiry && tokenExpiry < jCurrentTimeMillis) || p.steps("login").isEmpty()) {
                    p2 = p;
                    ctx2 = ctx;
                } else {
                    c16091.L$0 = mailCore;
                    c16091.L$1 = ctx;
                    c16091.L$2 = p;
                    c16091.L$3 = m;
                    c16091.Z$0 = retryLogin;
                    c16091.label = 1;
                    if (mailCore.login(ctx, m, c16091) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    m2 = m;
                    retryLogin2 = retryLogin;
                    mailbox2 = mailCore.get(ctx, m2.getId());
                    if (mailbox2 != null) {
                        m2 = mailbox2;
                    }
                    Mailbox mailbox4 = m2;
                    retryLogin = retryLogin2;
                    m = mailbox4;
                    Context context2 = ctx;
                    p2 = p;
                    ctx2 = context2;
                }
                spec = p2.step("list");
                if (spec != null) {
                    throw new MailException("platform has no list");
                }
                MailHttp mailHttp = MailHttp.INSTANCE;
                Map<String, String> mapVarsOf = mailCore.varsOf(ctx2, m, p2);
                c16091.L$0 = mailCore;
                c16091.L$1 = ctx2;
                c16091.L$2 = p2;
                c16091.L$3 = m;
                c16091.L$4 = spec;
                c16091.Z$0 = retryLogin;
                c16091.label = 2;
                objCall = mailHttp.call(spec, mapVarsOf, c16091);
                if (objCall == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Context context3 = ctx2;
                m3 = m;
                retryLogin3 = retryLogin;
                spec2 = spec;
                mailCore2 = mailCore;
                ctx3 = context3;
                r = (MailHttp.Resp) objCall;
                if ((r.getCode() != 401 || r.getCode() == 403) && retryLogin3) {
                    if (p2.steps("login").isEmpty()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        c16091.L$0 = mailCore2;
                        c16091.L$1 = ctx3;
                        c16091.L$2 = m3;
                        c16091.L$3 = spec2;
                        c16091.L$4 = r;
                        c16091.label = 3;
                        objLogin = mailCore2.login(ctx3, m3, c16091);
                        if (objLogin == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        spec3 = spec2;
                        m4 = m3;
                        ctx4 = ctx3;
                        mailCore3 = mailCore2;
                        if (((Boolean) objLogin).booleanValue()) {
                            mailbox3 = mailCore3.get(ctx4, m4.getId());
                            if (mailbox3 != null) {
                                m4 = mailbox3;
                            }
                            c16091.L$0 = null;
                            c16091.L$1 = null;
                            c16091.L$2 = null;
                            c16091.L$3 = null;
                            c16091.L$4 = null;
                            c16091.label = 4;
                            objInbox = mailCore3.inbox(ctx4, m4, false, c16091);
                            if (objInbox == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return objInbox;
                        }
                        ctx3 = ctx4;
                        mailCore2 = mailCore3;
                        m3 = m4;
                        spec2 = spec3;
                    }
                }
                if (!r.getOk()) {
                    String zh = mailCore2.classify(r).getZh();
                    if (r.getCode() < 0) {
                        objBoxInt = r.getError();
                    } else {
                        objBoxInt = Boxing.boxInt(r.getCode());
                    }
                    throw new MailException(zh + "（HTTP " + objBoxInt + "）");
                }
                root = r.json();
                if (!Intrinsics.areEqual(MailHttp.INSTANCE.pick(root, spec2.optString("expiredFlag")), "true")) {
                    throw new MailException(ProbeStatus.DELETED.getZh() + "（平台已回收）");
                }
                items = MailHttp.INSTANCE.pickArray(root, spec2.optString("items", "$"));
                if (items == null) {
                    items = new JSONArray();
                }
                map = spec2.optJSONObject("map");
                if (map == null) {
                    map = new JSONObject();
                }
                Iterable $this$forEach$iv$iv$iv = RangesKt.until(0, items.length());
                destination$iv$iv = new ArrayList();
                it = $this$forEach$iv$iv$iv.iterator();
                while (it.hasNext()) {
                    i = ((IntIterator) it).nextInt();
                    objOpt = items.opt(i);
                    if (objOpt instanceof JSONObject) {
                        jSONObject = (JSONObject) objOpt;
                    } else {
                        jSONObject = null;
                    }
                    if (jSONObject == null) {
                        $result = $result2;
                        items2 = items;
                        mailMessage = null;
                        r2 = null;
                    } else {
                        JSONObject it2 = jSONObject;
                        strInbox$lambda$65$f = inbox$lambda$65$f(it2, map, "raw");
                        if (StringsKt.isBlank(strInbox$lambda$65$f)) {
                            strInbox$lambda$65$f = null;
                        }
                        raw = strInbox$lambda$65$f;
                        strInbox$lambda$65$f2 = inbox$lambda$65$f(it2, map, "id");
                        if (StringsKt.isBlank(strInbox$lambda$65$f2)) {
                            strInbox$lambda$65$f2 = String.valueOf(i);
                        }
                        String str = strInbox$lambda$65$f2;
                        String strInbox$lambda$65$f6 = inbox$lambda$65$f(it2, map, MainScreenWatch.KEY_FROM);
                        strInbox$lambda$65$f3 = inbox$lambda$65$f(it2, map, "subject");
                        if (StringsKt.isBlank(strInbox$lambda$65$f3)) {
                            if (raw != null) {
                                $result = $result2;
                                items2 = items;
                                r2 = null;
                                matchResultFind$default = Regex.find$default(new Regex("(?im)^Subject:\\s*(.*)$"), raw, 0, 2, null);
                                if (matchResultFind$default != null || (groupValues = matchResultFind$default.getGroupValues()) == null) {
                                    strInbox$lambda$65$f3 = null;
                                } else {
                                    strInbox$lambda$65$f3 = groupValues.get(1);
                                }
                            } else {
                                $result = $result2;
                                items2 = items;
                                r2 = null;
                                strInbox$lambda$65$f3 = null;
                            }
                            if (strInbox$lambda$65$f3 == null) {
                                strInbox$lambda$65$f3 = "";
                            }
                        } else {
                            $result = $result2;
                            items2 = items;
                            r2 = null;
                        }
                        String str2 = strInbox$lambda$65$f3;
                        String strInbox$lambda$65$f7 = inbox$lambda$65$f(it2, map, "date");
                        String strInbox$lambda$65$f8 = inbox$lambda$65$f(it2, map, "preview");
                        strInbox$lambda$65$f4 = inbox$lambda$65$f(it2, map, "text");
                        if (StringsKt.isBlank(strInbox$lambda$65$f4)) {
                            raw = strInbox$lambda$65$f4;
                        }
                        String str3 = raw;
                        strInbox$lambda$65$f5 = inbox$lambda$65$f(it2, map, "html");
                        if (StringsKt.isBlank(strInbox$lambda$65$f5)) {
                            strInbox$lambda$65$f5 = r2;
                        }
                        mailMessage = new MailMessage(str, strInbox$lambda$65$f6, str2, strInbox$lambda$65$f7, strInbox$lambda$65$f8, str3, strInbox$lambda$65$f5);
                    }
                    if (mailMessage != null) {
                        destination$iv$iv.add(mailMessage);
                    }
                    items = items2;
                    c16091 = c16091;
                    $result2 = $result;
                }
                final List out = (List) destination$iv$iv;
                mailCore2.update(ctx3, m3.getId(), new Function1() { // from class: com.openminis.app.mibot.mail.MailCore$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MailCore.inbox$lambda$66(out, (Mailbox) obj);
                    }
                });
                return out;
            case 1:
                retryLogin2 = c16091.Z$0;
                m2 = (Mailbox) c16091.L$3;
                p = (MailProvider) c16091.L$2;
                ctx = (Context) c16091.L$1;
                mailCore = (MailCore) c16091.L$0;
                ResultKt.throwOnFailure($result2);
                mailbox2 = mailCore.get(ctx, m2.getId());
                if (mailbox2 != null) {
                    m2 = mailbox2;
                }
                Mailbox mailbox5 = m2;
                retryLogin = retryLogin2;
                m = mailbox5;
                Context context4 = ctx;
                p2 = p;
                ctx2 = context4;
                spec = p2.step("list");
                if (spec != null) {
                    throw new MailException("platform has no list");
                }
                MailHttp mailHttp2 = MailHttp.INSTANCE;
                Map<String, String> mapVarsOf2 = mailCore.varsOf(ctx2, m, p2);
                c16091.L$0 = mailCore;
                c16091.L$1 = ctx2;
                c16091.L$2 = p2;
                c16091.L$3 = m;
                c16091.L$4 = spec;
                c16091.Z$0 = retryLogin;
                c16091.label = 2;
                objCall = mailHttp2.call(spec, mapVarsOf2, c16091);
                if (objCall == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Context context5 = ctx2;
                m3 = m;
                retryLogin3 = retryLogin;
                spec2 = spec;
                mailCore2 = mailCore;
                ctx3 = context5;
                r = (MailHttp.Resp) objCall;
                if (r.getCode() != 401) {
                    if (p2.steps("login").isEmpty()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        c16091.L$0 = mailCore2;
                        c16091.L$1 = ctx3;
                        c16091.L$2 = m3;
                        c16091.L$3 = spec2;
                        c16091.L$4 = r;
                        c16091.label = 3;
                        objLogin = mailCore2.login(ctx3, m3, c16091);
                        if (objLogin == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        spec3 = spec2;
                        m4 = m3;
                        ctx4 = ctx3;
                        mailCore3 = mailCore2;
                        if (((Boolean) objLogin).booleanValue()) {
                            mailbox3 = mailCore3.get(ctx4, m4.getId());
                            if (mailbox3 != null) {
                                m4 = mailbox3;
                            }
                            c16091.L$0 = null;
                            c16091.L$1 = null;
                            c16091.L$2 = null;
                            c16091.L$3 = null;
                            c16091.L$4 = null;
                            c16091.label = 4;
                            objInbox = mailCore3.inbox(ctx4, m4, false, c16091);
                            if (objInbox == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return objInbox;
                        }
                        ctx3 = ctx4;
                        mailCore2 = mailCore3;
                        m3 = m4;
                        spec2 = spec3;
                    }
                } else {
                    if (p2.steps("login").isEmpty()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        c16091.L$0 = mailCore2;
                        c16091.L$1 = ctx3;
                        c16091.L$2 = m3;
                        c16091.L$3 = spec2;
                        c16091.L$4 = r;
                        c16091.label = 3;
                        objLogin = mailCore2.login(ctx3, m3, c16091);
                        if (objLogin == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        spec3 = spec2;
                        m4 = m3;
                        ctx4 = ctx3;
                        mailCore3 = mailCore2;
                        if (((Boolean) objLogin).booleanValue()) {
                            mailbox3 = mailCore3.get(ctx4, m4.getId());
                            if (mailbox3 != null) {
                                m4 = mailbox3;
                            }
                            c16091.L$0 = null;
                            c16091.L$1 = null;
                            c16091.L$2 = null;
                            c16091.L$3 = null;
                            c16091.L$4 = null;
                            c16091.label = 4;
                            objInbox = mailCore3.inbox(ctx4, m4, false, c16091);
                            if (objInbox == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return objInbox;
                        }
                        ctx3 = ctx4;
                        mailCore2 = mailCore3;
                        m3 = m4;
                        spec2 = spec3;
                    }
                }
                if (!r.getOk()) {
                    String zh2 = mailCore2.classify(r).getZh();
                    if (r.getCode() < 0) {
                        objBoxInt = r.getError();
                    } else {
                        objBoxInt = Boxing.boxInt(r.getCode());
                    }
                    throw new MailException(zh2 + "（HTTP " + objBoxInt + "）");
                }
                root = r.json();
                if (!Intrinsics.areEqual(MailHttp.INSTANCE.pick(root, spec2.optString("expiredFlag")), "true")) {
                    throw new MailException(ProbeStatus.DELETED.getZh() + "（平台已回收）");
                }
                items = MailHttp.INSTANCE.pickArray(root, spec2.optString("items", "$"));
                if (items == null) {
                    items = new JSONArray();
                }
                map = spec2.optJSONObject("map");
                if (map == null) {
                    map = new JSONObject();
                }
                Iterable $this$forEach$iv$iv$iv2 = RangesKt.until(0, items.length());
                destination$iv$iv = new ArrayList();
                it = $this$forEach$iv$iv$iv2.iterator();
                while (it.hasNext()) {
                    i = ((IntIterator) it).nextInt();
                    objOpt = items.opt(i);
                    if (objOpt instanceof JSONObject) {
                        jSONObject = (JSONObject) objOpt;
                    } else {
                        jSONObject = null;
                    }
                    if (jSONObject == null) {
                        $result = $result2;
                        items2 = items;
                        mailMessage = null;
                        r2 = null;
                    } else {
                        JSONObject it3 = jSONObject;
                        strInbox$lambda$65$f = inbox$lambda$65$f(it3, map, "raw");
                        if (StringsKt.isBlank(strInbox$lambda$65$f)) {
                            strInbox$lambda$65$f = null;
                        }
                        raw = strInbox$lambda$65$f;
                        strInbox$lambda$65$f2 = inbox$lambda$65$f(it3, map, "id");
                        if (StringsKt.isBlank(strInbox$lambda$65$f2)) {
                            strInbox$lambda$65$f2 = String.valueOf(i);
                        }
                        String str4 = strInbox$lambda$65$f2;
                        String strInbox$lambda$65$f9 = inbox$lambda$65$f(it3, map, MainScreenWatch.KEY_FROM);
                        strInbox$lambda$65$f3 = inbox$lambda$65$f(it3, map, "subject");
                        if (StringsKt.isBlank(strInbox$lambda$65$f3)) {
                            if (raw != null) {
                                $result = $result2;
                                items2 = items;
                                r2 = null;
                                matchResultFind$default = Regex.find$default(new Regex("(?im)^Subject:\\s*(.*)$"), raw, 0, 2, null);
                                if (matchResultFind$default != null) {
                                    strInbox$lambda$65$f3 = null;
                                } else {
                                    strInbox$lambda$65$f3 = null;
                                }
                            } else {
                                $result = $result2;
                                items2 = items;
                                r2 = null;
                                strInbox$lambda$65$f3 = null;
                            }
                            if (strInbox$lambda$65$f3 == null) {
                                strInbox$lambda$65$f3 = "";
                            }
                        } else {
                            $result = $result2;
                            items2 = items;
                            r2 = null;
                        }
                        String str5 = strInbox$lambda$65$f3;
                        String strInbox$lambda$65$f10 = inbox$lambda$65$f(it3, map, "date");
                        String strInbox$lambda$65$f11 = inbox$lambda$65$f(it3, map, "preview");
                        strInbox$lambda$65$f4 = inbox$lambda$65$f(it3, map, "text");
                        if (StringsKt.isBlank(strInbox$lambda$65$f4)) {
                            raw = strInbox$lambda$65$f4;
                        }
                        String str6 = raw;
                        strInbox$lambda$65$f5 = inbox$lambda$65$f(it3, map, "html");
                        if (StringsKt.isBlank(strInbox$lambda$65$f5)) {
                            strInbox$lambda$65$f5 = r2;
                        }
                        mailMessage = new MailMessage(str4, strInbox$lambda$65$f9, str5, strInbox$lambda$65$f10, strInbox$lambda$65$f11, str6, strInbox$lambda$65$f5);
                    }
                    if (mailMessage != null) {
                        destination$iv$iv.add(mailMessage);
                    }
                    items = items2;
                    c16091 = c16091;
                    $result2 = $result;
                }
                final List out2 = (List) destination$iv$iv;
                mailCore2.update(ctx3, m3.getId(), new Function1() { // from class: com.openminis.app.mibot.mail.MailCore$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MailCore.inbox$lambda$66(out2, (Mailbox) obj);
                    }
                });
                return out2;
            case 2:
                retryLogin3 = c16091.Z$0;
                spec2 = (JSONObject) c16091.L$4;
                m3 = (Mailbox) c16091.L$3;
                p2 = (MailProvider) c16091.L$2;
                ctx3 = (Context) c16091.L$1;
                mailCore2 = (MailCore) c16091.L$0;
                ResultKt.throwOnFailure($result2);
                objCall = $result2;
                r = (MailHttp.Resp) objCall;
                if (r.getCode() != 401) {
                    if (p2.steps("login").isEmpty()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        c16091.L$0 = mailCore2;
                        c16091.L$1 = ctx3;
                        c16091.L$2 = m3;
                        c16091.L$3 = spec2;
                        c16091.L$4 = r;
                        c16091.label = 3;
                        objLogin = mailCore2.login(ctx3, m3, c16091);
                        if (objLogin == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        spec3 = spec2;
                        m4 = m3;
                        ctx4 = ctx3;
                        mailCore3 = mailCore2;
                        if (((Boolean) objLogin).booleanValue()) {
                            mailbox3 = mailCore3.get(ctx4, m4.getId());
                            if (mailbox3 != null) {
                                m4 = mailbox3;
                            }
                            c16091.L$0 = null;
                            c16091.L$1 = null;
                            c16091.L$2 = null;
                            c16091.L$3 = null;
                            c16091.L$4 = null;
                            c16091.label = 4;
                            objInbox = mailCore3.inbox(ctx4, m4, false, c16091);
                            if (objInbox == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return objInbox;
                        }
                        ctx3 = ctx4;
                        mailCore2 = mailCore3;
                        m3 = m4;
                        spec2 = spec3;
                    }
                } else {
                    if (p2.steps("login").isEmpty()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        c16091.L$0 = mailCore2;
                        c16091.L$1 = ctx3;
                        c16091.L$2 = m3;
                        c16091.L$3 = spec2;
                        c16091.L$4 = r;
                        c16091.label = 3;
                        objLogin = mailCore2.login(ctx3, m3, c16091);
                        if (objLogin == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        spec3 = spec2;
                        m4 = m3;
                        ctx4 = ctx3;
                        mailCore3 = mailCore2;
                        if (((Boolean) objLogin).booleanValue()) {
                            mailbox3 = mailCore3.get(ctx4, m4.getId());
                            if (mailbox3 != null) {
                                m4 = mailbox3;
                            }
                            c16091.L$0 = null;
                            c16091.L$1 = null;
                            c16091.L$2 = null;
                            c16091.L$3 = null;
                            c16091.L$4 = null;
                            c16091.label = 4;
                            objInbox = mailCore3.inbox(ctx4, m4, false, c16091);
                            if (objInbox == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return objInbox;
                        }
                        ctx3 = ctx4;
                        mailCore2 = mailCore3;
                        m3 = m4;
                        spec2 = spec3;
                    }
                }
                if (!r.getOk()) {
                    String zh3 = mailCore2.classify(r).getZh();
                    if (r.getCode() < 0) {
                        objBoxInt = r.getError();
                    } else {
                        objBoxInt = Boxing.boxInt(r.getCode());
                    }
                    throw new MailException(zh3 + "（HTTP " + objBoxInt + "）");
                }
                root = r.json();
                if (!Intrinsics.areEqual(MailHttp.INSTANCE.pick(root, spec2.optString("expiredFlag")), "true")) {
                    throw new MailException(ProbeStatus.DELETED.getZh() + "（平台已回收）");
                }
                items = MailHttp.INSTANCE.pickArray(root, spec2.optString("items", "$"));
                if (items == null) {
                    items = new JSONArray();
                }
                map = spec2.optJSONObject("map");
                if (map == null) {
                    map = new JSONObject();
                }
                Iterable $this$forEach$iv$iv$iv3 = RangesKt.until(0, items.length());
                destination$iv$iv = new ArrayList();
                it = $this$forEach$iv$iv$iv3.iterator();
                while (it.hasNext()) {
                    i = ((IntIterator) it).nextInt();
                    objOpt = items.opt(i);
                    if (objOpt instanceof JSONObject) {
                        jSONObject = (JSONObject) objOpt;
                    } else {
                        jSONObject = null;
                    }
                    if (jSONObject == null) {
                        $result = $result2;
                        items2 = items;
                        mailMessage = null;
                        r2 = null;
                    } else {
                        JSONObject it4 = jSONObject;
                        strInbox$lambda$65$f = inbox$lambda$65$f(it4, map, "raw");
                        if (StringsKt.isBlank(strInbox$lambda$65$f)) {
                            strInbox$lambda$65$f = null;
                        }
                        raw = strInbox$lambda$65$f;
                        strInbox$lambda$65$f2 = inbox$lambda$65$f(it4, map, "id");
                        if (StringsKt.isBlank(strInbox$lambda$65$f2)) {
                            strInbox$lambda$65$f2 = String.valueOf(i);
                        }
                        String str7 = strInbox$lambda$65$f2;
                        String strInbox$lambda$65$f12 = inbox$lambda$65$f(it4, map, MainScreenWatch.KEY_FROM);
                        strInbox$lambda$65$f3 = inbox$lambda$65$f(it4, map, "subject");
                        if (StringsKt.isBlank(strInbox$lambda$65$f3)) {
                            if (raw != null) {
                                $result = $result2;
                                items2 = items;
                                r2 = null;
                                matchResultFind$default = Regex.find$default(new Regex("(?im)^Subject:\\s*(.*)$"), raw, 0, 2, null);
                                if (matchResultFind$default != null) {
                                    strInbox$lambda$65$f3 = null;
                                } else {
                                    strInbox$lambda$65$f3 = null;
                                }
                            } else {
                                $result = $result2;
                                items2 = items;
                                r2 = null;
                                strInbox$lambda$65$f3 = null;
                            }
                            if (strInbox$lambda$65$f3 == null) {
                                strInbox$lambda$65$f3 = "";
                            }
                        } else {
                            $result = $result2;
                            items2 = items;
                            r2 = null;
                        }
                        String str8 = strInbox$lambda$65$f3;
                        String strInbox$lambda$65$f13 = inbox$lambda$65$f(it4, map, "date");
                        String strInbox$lambda$65$f14 = inbox$lambda$65$f(it4, map, "preview");
                        strInbox$lambda$65$f4 = inbox$lambda$65$f(it4, map, "text");
                        if (StringsKt.isBlank(strInbox$lambda$65$f4)) {
                            raw = strInbox$lambda$65$f4;
                        }
                        String str9 = raw;
                        strInbox$lambda$65$f5 = inbox$lambda$65$f(it4, map, "html");
                        if (StringsKt.isBlank(strInbox$lambda$65$f5)) {
                            strInbox$lambda$65$f5 = r2;
                        }
                        mailMessage = new MailMessage(str7, strInbox$lambda$65$f12, str8, strInbox$lambda$65$f13, strInbox$lambda$65$f14, str9, strInbox$lambda$65$f5);
                    }
                    if (mailMessage != null) {
                        destination$iv$iv.add(mailMessage);
                    }
                    items = items2;
                    c16091 = c16091;
                    $result2 = $result;
                }
                final List out3 = (List) destination$iv$iv;
                mailCore2.update(ctx3, m3.getId(), new Function1() { // from class: com.openminis.app.mibot.mail.MailCore$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MailCore.inbox$lambda$66(out3, (Mailbox) obj);
                    }
                });
                return out3;
            case 3:
                MailHttp.Resp r3 = (MailHttp.Resp) c16091.L$4;
                spec3 = (JSONObject) c16091.L$3;
                m4 = (Mailbox) c16091.L$2;
                ctx4 = (Context) c16091.L$1;
                mailCore3 = (MailCore) c16091.L$0;
                ResultKt.throwOnFailure($result2);
                r = r3;
                objLogin = $result2;
                if (((Boolean) objLogin).booleanValue()) {
                    mailbox3 = mailCore3.get(ctx4, m4.getId());
                    if (mailbox3 != null) {
                        m4 = mailbox3;
                    }
                    c16091.L$0 = null;
                    c16091.L$1 = null;
                    c16091.L$2 = null;
                    c16091.L$3 = null;
                    c16091.L$4 = null;
                    c16091.label = 4;
                    objInbox = mailCore3.inbox(ctx4, m4, false, c16091);
                    if (objInbox == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objInbox;
                }
                ctx3 = ctx4;
                mailCore2 = mailCore3;
                m3 = m4;
                spec2 = spec3;
                if (!r.getOk()) {
                    String zh4 = mailCore2.classify(r).getZh();
                    if (r.getCode() < 0) {
                        objBoxInt = r.getError();
                    } else {
                        objBoxInt = Boxing.boxInt(r.getCode());
                    }
                    throw new MailException(zh4 + "（HTTP " + objBoxInt + "）");
                }
                root = r.json();
                if (!Intrinsics.areEqual(MailHttp.INSTANCE.pick(root, spec2.optString("expiredFlag")), "true")) {
                    throw new MailException(ProbeStatus.DELETED.getZh() + "（平台已回收）");
                }
                items = MailHttp.INSTANCE.pickArray(root, spec2.optString("items", "$"));
                if (items == null) {
                    items = new JSONArray();
                }
                map = spec2.optJSONObject("map");
                if (map == null) {
                    map = new JSONObject();
                }
                Iterable $this$forEach$iv$iv$iv4 = RangesKt.until(0, items.length());
                destination$iv$iv = new ArrayList();
                it = $this$forEach$iv$iv$iv4.iterator();
                while (it.hasNext()) {
                    i = ((IntIterator) it).nextInt();
                    objOpt = items.opt(i);
                    if (objOpt instanceof JSONObject) {
                        jSONObject = (JSONObject) objOpt;
                    } else {
                        jSONObject = null;
                    }
                    if (jSONObject == null) {
                        $result = $result2;
                        items2 = items;
                        mailMessage = null;
                        r2 = null;
                    } else {
                        JSONObject it5 = jSONObject;
                        strInbox$lambda$65$f = inbox$lambda$65$f(it5, map, "raw");
                        if (StringsKt.isBlank(strInbox$lambda$65$f)) {
                            strInbox$lambda$65$f = null;
                        }
                        raw = strInbox$lambda$65$f;
                        strInbox$lambda$65$f2 = inbox$lambda$65$f(it5, map, "id");
                        if (StringsKt.isBlank(strInbox$lambda$65$f2)) {
                            strInbox$lambda$65$f2 = String.valueOf(i);
                        }
                        String str10 = strInbox$lambda$65$f2;
                        String strInbox$lambda$65$f15 = inbox$lambda$65$f(it5, map, MainScreenWatch.KEY_FROM);
                        strInbox$lambda$65$f3 = inbox$lambda$65$f(it5, map, "subject");
                        if (StringsKt.isBlank(strInbox$lambda$65$f3)) {
                            if (raw != null) {
                                $result = $result2;
                                items2 = items;
                                r2 = null;
                                matchResultFind$default = Regex.find$default(new Regex("(?im)^Subject:\\s*(.*)$"), raw, 0, 2, null);
                                if (matchResultFind$default != null) {
                                    strInbox$lambda$65$f3 = null;
                                } else {
                                    strInbox$lambda$65$f3 = null;
                                }
                            } else {
                                $result = $result2;
                                items2 = items;
                                r2 = null;
                                strInbox$lambda$65$f3 = null;
                            }
                            if (strInbox$lambda$65$f3 == null) {
                                strInbox$lambda$65$f3 = "";
                            }
                        } else {
                            $result = $result2;
                            items2 = items;
                            r2 = null;
                        }
                        String str11 = strInbox$lambda$65$f3;
                        String strInbox$lambda$65$f16 = inbox$lambda$65$f(it5, map, "date");
                        String strInbox$lambda$65$f17 = inbox$lambda$65$f(it5, map, "preview");
                        strInbox$lambda$65$f4 = inbox$lambda$65$f(it5, map, "text");
                        if (StringsKt.isBlank(strInbox$lambda$65$f4)) {
                            raw = strInbox$lambda$65$f4;
                        }
                        String str12 = raw;
                        strInbox$lambda$65$f5 = inbox$lambda$65$f(it5, map, "html");
                        if (StringsKt.isBlank(strInbox$lambda$65$f5)) {
                            strInbox$lambda$65$f5 = r2;
                        }
                        mailMessage = new MailMessage(str10, strInbox$lambda$65$f15, str11, strInbox$lambda$65$f16, strInbox$lambda$65$f17, str12, strInbox$lambda$65$f5);
                    }
                    if (mailMessage != null) {
                        destination$iv$iv.add(mailMessage);
                    }
                    items = items2;
                    c16091 = c16091;
                    $result2 = $result;
                }
                final List out4 = (List) destination$iv$iv;
                mailCore2.update(ctx3, m3.getId(), new Function1() { // from class: com.openminis.app.mibot.mail.MailCore$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MailCore.inbox$lambda$66(out4, (Mailbox) obj);
                    }
                });
                return out4;
            case 4:
                ResultKt.throwOnFailure($result2);
                return $result2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Mailbox inbox$lambda$58$lambda$57(List $l, Mailbox it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((522239 & 1) != 0 ? it.id : null, (522239 & 2) != 0 ? it.provider : null, (522239 & 4) != 0 ? it.address : null, (522239 & 8) != 0 ? it.passEnc : null, (522239 & 16) != 0 ? it.tokenEnc : null, (522239 & 32) != 0 ? it.varsEnc : null, (522239 & 64) != 0 ? it.tokenExpiry : 0L, (522239 & 128) != 0 ? it.lifetimeEnd : 0L, (522239 & 256) != 0 ? it.createdAt : 0L, (522239 & 512) != 0 ? it.lastLogin : 0L, (522239 & 1024) != 0 ? it.probe : null, (522239 & 2048) != 0 ? it.messageCount : $l.size(), (522239 & 4096) != 0 ? it.linked : null, (522239 & 8192) != 0 ? it.notes : null, (522239 & 16384) != 0 ? it.tags : null, (522239 & 32768) != 0 ? it.lastCode : null, (522239 & 65536) != 0 ? it.lastCodeAt : 0L, (522239 & 131072) != 0 ? it.autonomy : null, (522239 & 262144) != 0 ? it.outbox : null);
    }

    private static final String inbox$lambda$65$f(JSONObject it, JSONObject map, String k) {
        String strPick = MailHttp.INSTANCE.pick(it, map.optString(k));
        return strPick == null ? "" : strPick;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Mailbox inbox$lambda$66(List $out, Mailbox it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((522239 & 1) != 0 ? it.id : null, (522239 & 2) != 0 ? it.provider : null, (522239 & 4) != 0 ? it.address : null, (522239 & 8) != 0 ? it.passEnc : null, (522239 & 16) != 0 ? it.tokenEnc : null, (522239 & 32) != 0 ? it.varsEnc : null, (522239 & 64) != 0 ? it.tokenExpiry : 0L, (522239 & 128) != 0 ? it.lifetimeEnd : 0L, (522239 & 256) != 0 ? it.createdAt : 0L, (522239 & 512) != 0 ? it.lastLogin : 0L, (522239 & 1024) != 0 ? it.probe : null, (522239 & 2048) != 0 ? it.messageCount : $out.size(), (522239 & 4096) != 0 ? it.linked : null, (522239 & 8192) != 0 ? it.notes : null, (522239 & 16384) != 0 ? it.tags : null, (522239 & 32768) != 0 ? it.lastCode : null, (522239 & 65536) != 0 ? it.lastCodeAt : 0L, (522239 & 131072) != 0 ? it.autonomy : null, (522239 & 262144) != 0 ? it.outbox : null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object read(Context ctx, Mailbox m, MailMessage msg, Continuation<? super String> continuation) {
        C16141 c16141;
        MailProvider p;
        JSONObject spec;
        Object objCall;
        MailMessage msg2;
        if (continuation instanceof C16141) {
            c16141 = (C16141) continuation;
            if ((c16141.label & Integer.MIN_VALUE) != 0) {
                c16141.label -= Integer.MIN_VALUE;
            } else {
                c16141 = new C16141(continuation);
            }
        } else {
            c16141 = new C16141(continuation);
        }
        Object $result = c16141.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c16141.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String text = msg.getText();
                if (!(text == null || StringsKt.isBlank(text))) {
                    return msg.getText();
                }
                String html = msg.getHtml();
                if (!(html == null || StringsKt.isBlank(html))) {
                    return htmlToText(msg.getHtml());
                }
                if (!Intrinsics.areEqual(m.getProvider(), MailDemo.ID) && (p = MailProviders.INSTANCE.get(ctx, m.getProvider())) != null) {
                    spec = p.step("read");
                    if (spec == null) {
                        String preview = msg.getPreview();
                        return StringsKt.isBlank(preview) ? msg.getSubject() : preview;
                    }
                    Map<String, String> mapVarsOf = varsOf(ctx, m, p);
                    mapVarsOf.put("id", msg.getId());
                    MailHttp mailHttp = MailHttp.INSTANCE;
                    c16141.L$0 = msg;
                    c16141.L$1 = spec;
                    c16141.label = 1;
                    objCall = mailHttp.call(spec, mapVarsOf, c16141);
                    if (objCall == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    msg2 = msg;
                    break;
                }
                return msg.getPreview();
            case 1:
                JSONObject spec2 = (JSONObject) c16141.L$1;
                msg2 = (MailMessage) c16141.L$0;
                ResultKt.throwOnFailure($result);
                spec = spec2;
                objCall = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        MailHttp.Resp r = (MailHttp.Resp) objCall;
        if (!r.getOk()) {
            return msg2.getPreview();
        }
        if (spec.optBoolean("raw")) {
            return r.getBody();
        }
        Object root = r.json();
        String it = MailHttp.INSTANCE.pick(root, spec.optString("text"));
        if (it != null) {
            return it;
        }
        String it2 = MailHttp.INSTANCE.pick(root, spec.optString("html"));
        if (it2 != null) {
            return INSTANCE.htmlToText(it2);
        }
        return msg2.getPreview();
    }

    public final String htmlToText(String h) {
        Intrinsics.checkNotNullParameter(h, "h");
        return StringsKt.trim((CharSequence) new Regex("\\n\\s*\\n+").replace(new Regex("[ \\t]+").replace(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(new Regex("<[^>]+>").replace(new Regex("(?is)<a\\s[^>]*href=\"([^\"]+)\"[^>]*>").replace(new Regex("(?i)<br\\s*/?>|</p>|</div>|</tr>").replace(new Regex("(?is)<(script|style)[^>]*>.*?</\\1>").replace(h, StringUtils.SPACE), StringUtils.LF), " $1 "), StringUtils.SPACE), "&nbsp;", StringUtils.SPACE, false, 4, (Object) null), "&amp;", "&", false, 4, (Object) null), "&lt;", "<", false, 4, (Object) null), "&gt;", ">", false, 4, (Object) null), "&#39;", "'", false, 4, (Object) null), "&quot;", "\"", false, 4, (Object) null), StringUtils.SPACE), StringUtils.LF)).toString();
    }

    public final Pair<String, String> extract(String text) {
        MatchResult matchResultFind$default;
        String code;
        List<String> groupValues;
        List<String> groupValues2;
        Intrinsics.checkNotNullParameter(text, "text");
        String t = StringsKt.take(text, 60000);
        Object obj = null;
        MatchResult matchResultFind$default2 = Regex.find$default(codeNear, t, 0, 2, null);
        if (matchResultFind$default2 == null || (groupValues2 = matchResultFind$default2.getGroupValues()) == null || (code = groupValues2.get(2)) == null) {
            MatchResult matchResultFind$default3 = Regex.find$default(codeBefore, t, 0, 2, null);
            code = ((matchResultFind$default3 == null || (groupValues = matchResultFind$default3.getGroupValues()) == null) && ((matchResultFind$default = Regex.find$default(sixDigits, t, 0, 2, null)) == null || (groupValues = matchResultFind$default.getGroupValues()) == null)) ? null : groupValues.get(1);
        }
        Sequence $this$firstOrNull$iv = SequencesKt.map(Regex.findAll$default(linkRx, t, 0, 2, null), new Function1() { // from class: com.openminis.app.mibot.mail.MailCore$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return MailCore.extract$lambda$70((MatchResult) obj2);
            }
        });
        for (Object element$iv : $this$firstOrNull$iv) {
            String l = (String) element$iv;
            if (new Regex("(?i)verif|confirm|activat|magic|token=|/auth/|login|signin|validate|code=").containsMatchIn(l) && !new Regex("(?i)unsubscribe|privacy|\\.png|\\.jpg").containsMatchIn(l)) {
                obj = element$iv;
                break;
            }
        }
        String link = (String) obj;
        return TuplesKt.to(code, link);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String extract$lambda$70(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.trimEnd(it.getValue(), '.', AbstractJsonLexerKt.COMMA, ';');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit waitCode$lambda$72(int it) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:27:0x0104  */
    /* JADX WARN: Code duplicated, block: B:30:0x0131 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0132  */
    /* JADX WARN: Code duplicated, block: B:43:0x015f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0176  */
    /* JADX WARN: Code duplicated, block: B:49:0x0186  */
    /* JADX WARN: Code duplicated, block: B:51:0x0194  */
    /* JADX WARN: Code duplicated, block: B:53:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:56:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:61:0x01eb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:62:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:65:0x022a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:70:0x025d  */
    /* JADX WARN: Code duplicated, block: B:74:0x028b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:75:0x028c  */
    /* JADX WARN: Code duplicated, block: B:77:0x029b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:87:0x0267 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x01c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x01c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x01cc A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x022d -> B:45:0x0170). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x028c -> B:76:0x0297). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:89:0x01c4
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object waitCode(android.content.Context r25, com.openminis.app.mibot.mail.Mailbox r26, java.lang.String r27, int r28, java.util.Set<java.lang.String> r29, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r30, kotlin.coroutines.Continuation<? super com.openminis.app.mibot.mail.FoundCode> r31) {
        /*
            Method dump skipped, instruction units count: 684
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.mibot.mail.MailCore.waitCode(android.content.Context, com.openminis.app.mibot.mail.Mailbox, java.lang.String, int, java.util.Set, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Mailbox waitCode$lambda$74(String $code, String $link, Mailbox it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((522239 & 1) != 0 ? it.id : null, (522239 & 2) != 0 ? it.provider : null, (522239 & 4) != 0 ? it.address : null, (522239 & 8) != 0 ? it.passEnc : null, (522239 & 16) != 0 ? it.tokenEnc : null, (522239 & 32) != 0 ? it.varsEnc : null, (522239 & 64) != 0 ? it.tokenExpiry : 0L, (522239 & 128) != 0 ? it.lifetimeEnd : 0L, (522239 & 256) != 0 ? it.createdAt : 0L, (522239 & 512) != 0 ? it.lastLogin : 0L, (522239 & 1024) != 0 ? it.probe : null, (522239 & 2048) != 0 ? it.messageCount : 0, (522239 & 4096) != 0 ? it.linked : null, (522239 & 8192) != 0 ? it.notes : null, (522239 & 16384) != 0 ? it.tags : null, (522239 & 32768) != 0 ? it.lastCode : $code == null ? $link : $code, (522239 & 65536) != 0 ? it.lastCodeAt : System.currentTimeMillis(), (522239 & 131072) != 0 ? it.autonomy : null, (522239 & 262144) != 0 ? it.outbox : null);
    }

    public static /* synthetic */ Object search$default(MailCore mailCore, Context context, String str, Mailbox mailbox, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            mailbox = null;
        }
        return mailCore.search(context, str, mailbox, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x009e  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:43:0x0146  */
    /* JADX WARN: Code duplicated, block: B:47:0x0161  */
    /* JADX WARN: Code duplicated, block: B:49:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:54:0x01ea A[LOOP:1: B:52:0x01e4->B:54:0x01ea, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x01b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00d8 -> B:60:0x00e6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0126 -> B:41:0x013c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object search(android.content.Context r26, java.lang.String r27, com.openminis.app.mibot.mail.Mailbox r28, kotlin.coroutines.Continuation<? super java.util.List<kotlin.Pair<com.openminis.app.mibot.mail.Mailbox, com.openminis.app.mibot.mail.MailMessage>>> r29) {
        /*
            Method dump skipped, instruction units count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.mibot.mail.MailCore.search(android.content.Context, java.lang.String, com.openminis.app.mibot.mail.Mailbox, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    /* JADX WARN: Code duplicated, block: B:27:0x008a  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ca A[Catch: all -> 0x00fe, TryCatch #0 {, blocks: (B:32:0x00ad, B:33:0x00c4, B:35:0x00ca, B:37:0x00e3, B:39:0x00eb), top: B:45:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00e3 A[Catch: all -> 0x00fe, TryCatch #0 {, blocks: (B:32:0x00ad, B:33:0x00c4, B:35:0x00ca, B:37:0x00e3, B:39:0x00eb), top: B:45:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object delete(Context context, Mailbox mailbox, Continuation<? super String> continuation) {
        C16081 c16081;
        Mailbox m;
        Context ctx;
        String remote;
        Object objCall;
        Mailbox m2;
        int i;
        Collection destination$iv$iv;
        Mailbox it;
        MailHttp.Resp r;
        String str;
        if (continuation instanceof C16081) {
            c16081 = (C16081) continuation;
            if ((c16081.label & Integer.MIN_VALUE) != 0) {
                c16081.label -= Integer.MIN_VALUE;
            } else {
                c16081 = new C16081(continuation);
            }
        } else {
            c16081 = new C16081(continuation);
        }
        C16081 c16082 = c16081;
        Object $result = c16082.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c16082.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                m = mailbox;
                ctx = context;
                MailProvider p = MailProviders.INSTANCE.get(ctx, m.getProvider());
                remote = "仅从台账移除（平台不支持删除）";
                JSONObject spec = p != null ? p.step("delete") : null;
                if (spec != null && !spec.optBoolean("perMessage")) {
                    MailHttp mailHttp = MailHttp.INSTANCE;
                    Map<String, String> mapVarsOf = varsOf(ctx, m, p);
                    c16082.L$0 = ctx;
                    c16082.L$1 = m;
                    c16082.label = 1;
                    objCall = mailHttp.call(spec, mapVarsOf, c16082);
                    if (objCall == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    m2 = m;
                    r = (MailHttp.Resp) objCall;
                    if (r.getOk()) {
                        str = "平台已删除";
                    } else {
                        str = "平台删除失败（HTTP " + r.getCode() + "），已从台账移除";
                    }
                    remote = str;
                    m = m2;
                }
                synchronized (lock) {
                    i = 0;
                    MutableStateFlow<List<Mailbox>> mutableStateFlow = _boxes;
                    Iterable $this$filterNotTo$iv$iv = _boxes.getValue();
                    destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filterNotTo$iv$iv) {
                        it = (Mailbox) element$iv$iv;
                        int i2 = i;
                        if (!Intrinsics.areEqual(it.getId(), m.getId())) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                        i = i2;
                    }
                    mutableStateFlow.setValue((List) destination$iv$iv);
                    INSTANCE.persist(ctx);
                    Unit unit = Unit.INSTANCE;
                }
                return remote;
            case 1:
                m2 = (Mailbox) c16082.L$1;
                Context ctx2 = (Context) c16082.L$0;
                ResultKt.throwOnFailure($result);
                ctx = ctx2;
                objCall = $result;
                r = (MailHttp.Resp) objCall;
                if (r.getOk()) {
                    str = "平台已删除";
                } else {
                    str = "平台删除失败（HTTP " + r.getCode() + "），已从台账移除";
                }
                remote = str;
                m = m2;
                synchronized (lock) {
                    i = 0;
                    MutableStateFlow<List<Mailbox>> mutableStateFlow2 = _boxes;
                    Iterable $this$filterNotTo$iv$iv2 = _boxes.getValue();
                    destination$iv$iv = new ArrayList();
                    while (r14.hasNext()) {
                        it = (Mailbox) element$iv$iv;
                        int i3 = i;
                        if (!Intrinsics.areEqual(it.getId(), m.getId())) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                        i = i3;
                    }
                    mutableStateFlow2.setValue((List) destination$iv$iv);
                    INSTANCE.persist(ctx);
                    Unit unit2 = Unit.INSTANCE;
                    return remote;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0195  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object probeProvider(Context ctx, MailProvider p, Continuation<? super ProbeResult> continuation) {
        C16131 c16131;
        MailCore mailCore;
        Object objCall;
        long now;
        ProbeStatus probeStatusClassify;
        int code;
        StringBuilder sb;
        String str;
        String string;
        if (continuation instanceof C16131) {
            c16131 = (C16131) continuation;
            if ((c16131.label & Integer.MIN_VALUE) != 0) {
                c16131.label -= Integer.MIN_VALUE;
            } else {
                c16131 = new C16131(continuation);
            }
        } else {
            c16131 = new C16131(continuation);
        }
        Object $result = c16131.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c16131.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                mailCore = this;
                long now2 = System.currentTimeMillis();
                if (!MailProviders.INSTANCE.enabled(ctx, p) && p.getDisabledReason() != null) {
                    return new ProbeResult(now2, ProbeStatus.PLATFORM_DOWN, 0L, p.getDisabledReason());
                }
                List<String> listMissing = MailProviders.INSTANCE.missing(ctx, p);
                if (!listMissing.isEmpty()) {
                    return new ProbeResult(now2, ProbeStatus.NEEDS_CONFIG, 0L, "需配置 " + CollectionsKt.joinToString$default(listMissing, null, null, null, 0, null, null, 63, null));
                }
                if (Intrinsics.areEqual(p.getKind(), "demo")) {
                    return new ProbeResult(now2, ProbeStatus.OK, 1L, "演示 · 本机回环");
                }
                JSONObject spec = p.step("probe");
                if (spec == null && (spec = p.step("list")) == null) {
                    return new ProbeResult(now2, ProbeStatus.ERROR, 0L, "模板没有 probe");
                }
                MailHttp mailHttp = MailHttp.INSTANCE;
                Map<String, String> mapPlus = MapsKt.plus(MailProviders.INSTANCE.configVars(ctx, p), MapsKt.mapOf(TuplesKt.to(HelperHandoff.KEY_TOKEN, "probe"), TuplesKt.to("address", "probe@example.com"), TuplesKt.to(ImagesContract.LOCAL, "probe")));
                c16131.L$0 = mailCore;
                c16131.J$0 = now2;
                c16131.label = 1;
                objCall = mailHttp.call(spec, mapPlus, c16131);
                if (objCall == coroutine_suspended) {
                    return coroutine_suspended;
                }
                now = now2;
                break;
                break;
            case 1:
                long now3 = c16131.J$0;
                mailCore = (MailCore) c16131.L$0;
                ResultKt.throwOnFailure($result);
                now = now3;
                objCall = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        MailHttp.Resp r = (MailHttp.Resp) objCall;
        if (r.getOk() || r.getCode() == 400) {
            probeStatusClassify = ProbeStatus.OK;
        } else if (r.getCode() == 404 || r.getCode() == 410) {
            probeStatusClassify = ProbeStatus.PLATFORM_DOWN;
        } else {
            probeStatusClassify = mailCore.classify(r);
        }
        ProbeStatus probeStatus = probeStatusClassify;
        long ms = r.getMs();
        if (r.getCode() < 0) {
            String error = r.getError();
            if (error == null) {
                error = Routes.NETWORK;
            }
            string = error;
        } else {
            if (probeStatus != ProbeStatus.PLATFORM_DOWN) {
                code = r.getCode();
                sb = new StringBuilder();
                str = "HTTP ";
            } else {
                int code2 = r.getCode();
                if (404 <= code2 && code2 < 411) {
                    code = r.getCode();
                    sb = new StringBuilder();
                    str = "接口不存在 · HTTP ";
                } else {
                    code = r.getCode();
                    sb = new StringBuilder();
                    str = "HTTP ";
                }
            }
            string = sb.append(str).append(code).toString();
        }
        return new ProbeResult(now, probeStatus, ms, string);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00fe A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:53:0x0147  */
    /* JADX WARN: Code duplicated, block: B:55:0x017b  */
    /* JADX WARN: Code duplicated, block: B:57:0x0184  */
    /* JADX WARN: Code duplicated, block: B:61:0x0191  */
    /* JADX WARN: Code duplicated, block: B:64:0x01a3 A[LOOP:0: B:59:0x018e->B:64:0x01a3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:68:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x01a1 A[SYNTHETIC] */
    public final Object probe(Context context, Mailbox mailbox, Continuation<? super ProbeResult> continuation) throws Throwable {
        C16121 c16121;
        MailCore mailCore;
        Mailbox m;
        Context ctx;
        Object objProbeProvider;
        Mailbox m2;
        Context ctx2;
        long t0;
        MailCore mailCore2;
        final ProbeResult res;
        ProbeResult pr;
        long t1;
        Mailbox m3;
        Context ctx3;
        MailCore mailCore3;
        MailCore mailCore4;
        Context ctx4;
        Object objInbox$default;
        Object obj;
        Object r;
        long t2;
        Mailbox m4;
        Context ctx5;
        long ms;
        Throwable e;
        String message;
        String msg;
        ProbeStatus[] probeStatusArrValues;
        int length;
        int i;
        ProbeStatus probeStatus;
        ProbeStatus st;
        ProbeStatus probeStatus2;
        if (continuation instanceof C16121) {
            c16121 = (C16121) continuation;
            if ((c16121.label & Integer.MIN_VALUE) != 0) {
                c16121.label -= Integer.MIN_VALUE;
            } else {
                c16121 = new C16121(continuation);
            }
        } else {
            c16121 = new C16121(continuation);
        }
        C16121 c16122 = c16121;
        Object $result = c16122.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c16122.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                mailCore = this;
                m = mailbox;
                ctx = context;
                MailProvider p = MailProviders.INSTANCE.get(ctx, m.getProvider());
                long t3 = System.currentTimeMillis();
                if (p == null) {
                    res = new ProbeResult(t3, ProbeStatus.ERROR, 0L, "平台模板缺失");
                } else {
                    long lifetimeEnd = m.getLifetimeEnd();
                    if (1 <= lifetimeEnd && lifetimeEnd < t3) {
                        res = new ProbeResult(t3, ProbeStatus.DELETED, 0L, "已过平台保留期");
                    } else {
                        c16122.L$0 = mailCore;
                        c16122.L$1 = ctx;
                        c16122.L$2 = m;
                        c16122.J$0 = t3;
                        c16122.label = 1;
                        objProbeProvider = mailCore.probeProvider(ctx, p, c16122);
                        if (objProbeProvider == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        m2 = m;
                        ctx2 = ctx;
                        t0 = t3;
                        mailCore2 = mailCore;
                        pr = (ProbeResult) objProbeProvider;
                        if (pr.getStatus() != ProbeStatus.OK) {
                            res = pr;
                            mailCore = mailCore2;
                            ctx = ctx2;
                            m = m2;
                        } else {
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                MailCore $this$probe_u24lambda_u2482 = mailCore2;
                                c16122.L$0 = mailCore2;
                                c16122.L$1 = ctx2;
                                c16122.L$2 = m2;
                                c16122.J$0 = t0;
                                c16122.label = 2;
                                mailCore4 = mailCore2;
                                ctx4 = ctx2;
                                try {
                                    objInbox$default = inbox$default($this$probe_u24lambda_u2482, ctx2, m2, false, c16122, 4, null);
                                    if (objInbox$default == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    obj = objInbox$default;
                                    t1 = t0;
                                    ctx3 = ctx4;
                                    mailCore3 = mailCore4;
                                    try {
                                        r = Result.m13175constructorimpl((List) obj);
                                        t2 = t1;
                                        ctx5 = ctx3;
                                        m4 = m2;
                                        mailCore = mailCore3;
                                    } catch (Throwable th) {
                                        th = th;
                                        m3 = m2;
                                        Result.Companion companion2 = Result.INSTANCE;
                                        r = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                        t2 = t1;
                                        m4 = m3;
                                        ctx5 = ctx3;
                                        mailCore = mailCore3;
                                    }
                                    ms = System.currentTimeMillis() - t2;
                                    e = Result.m13178exceptionOrNullimpl(r);
                                    if (e == null) {
                                        List it = (List) r;
                                        res = new ProbeResult(t2, ProbeStatus.OK, ms, "收件箱可读 · " + it.size() + " 封");
                                    } else {
                                        message = e.getMessage();
                                        if (message == null) {
                                            message = "";
                                        }
                                        msg = message;
                                        probeStatusArrValues = ProbeStatus.values();
                                        length = probeStatusArrValues.length;
                                        i = 0;
                                        while (true) {
                                            probeStatus = null;
                                            if (i < length) {
                                                probeStatus2 = probeStatusArrValues[i];
                                                if (StringsKt.startsWith$default(msg, probeStatus2.getZh(), false, 2, (Object) null)) {
                                                    probeStatus = probeStatus2;
                                                } else {
                                                    i++;
                                                }
                                            }
                                        }
                                        if (probeStatus == null) {
                                            st = ProbeStatus.ERROR;
                                        } else {
                                            st = probeStatus;
                                        }
                                        res = new ProbeResult(t2, st, ms, msg);
                                    }
                                    m = m4;
                                    ctx = ctx5;
                                } catch (Throwable th2) {
                                    th = th2;
                                    t1 = t0;
                                    m3 = m2;
                                    ctx3 = ctx4;
                                    mailCore3 = mailCore4;
                                    Result.Companion companion3 = Result.INSTANCE;
                                    r = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                    t2 = t1;
                                    m4 = m3;
                                    ctx5 = ctx3;
                                    mailCore = mailCore3;
                                    ms = System.currentTimeMillis() - t2;
                                    e = Result.m13178exceptionOrNullimpl(r);
                                    if (e == null) {
                                        List it2 = (List) r;
                                        res = new ProbeResult(t2, ProbeStatus.OK, ms, "收件箱可读 · " + it2.size() + " 封");
                                    } else {
                                        message = e.getMessage();
                                        if (message == null) {
                                            message = "";
                                        }
                                        msg = message;
                                        probeStatusArrValues = ProbeStatus.values();
                                        length = probeStatusArrValues.length;
                                        i = 0;
                                        while (true) {
                                            probeStatus = null;
                                            if (i < length) {
                                                probeStatus2 = probeStatusArrValues[i];
                                                if (StringsKt.startsWith$default(msg, probeStatus2.getZh(), false, 2, (Object) null)) {
                                                    probeStatus = probeStatus2;
                                                } else {
                                                    i++;
                                                }
                                            }
                                        }
                                        if (probeStatus == null) {
                                            st = ProbeStatus.ERROR;
                                        } else {
                                            st = probeStatus;
                                        }
                                        res = new ProbeResult(t2, st, ms, msg);
                                    }
                                    m = m4;
                                    ctx = ctx5;
                                    mailCore.update(ctx, m.getId(), new Function1() { // from class: com.openminis.app.mibot.mail.MailCore$$ExternalSyntheticLambda5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            return MailCore.probe$lambda$86(res, (Mailbox) obj2);
                                        }
                                    });
                                    return res;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                t1 = t0;
                                m3 = m2;
                                ctx3 = ctx2;
                                mailCore3 = mailCore2;
                            }
                        }
                    }
                }
                mailCore.update(ctx, m.getId(), new Function1() { // from class: com.openminis.app.mibot.mail.MailCore$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return MailCore.probe$lambda$86(res, (Mailbox) obj2);
                    }
                });
                return res;
            case 1:
                long t4 = c16122.J$0;
                Mailbox m5 = (Mailbox) c16122.L$2;
                Context ctx6 = (Context) c16122.L$1;
                MailCore mailCore5 = (MailCore) c16122.L$0;
                ResultKt.throwOnFailure($result);
                t0 = t4;
                m2 = m5;
                ctx2 = ctx6;
                mailCore2 = mailCore5;
                objProbeProvider = $result;
                pr = (ProbeResult) objProbeProvider;
                if (pr.getStatus() != ProbeStatus.OK) {
                    res = pr;
                    mailCore = mailCore2;
                    ctx = ctx2;
                    m = m2;
                } else {
                    Result.Companion companion4 = Result.INSTANCE;
                    MailCore $this$probe_u24lambda_u2483 = mailCore2;
                    c16122.L$0 = mailCore2;
                    c16122.L$1 = ctx2;
                    c16122.L$2 = m2;
                    c16122.J$0 = t0;
                    c16122.label = 2;
                    mailCore4 = mailCore2;
                    ctx4 = ctx2;
                    objInbox$default = inbox$default($this$probe_u24lambda_u2483, ctx2, m2, false, c16122, 4, null);
                    if (objInbox$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objInbox$default;
                    t1 = t0;
                    ctx3 = ctx4;
                    mailCore3 = mailCore4;
                    r = Result.m13175constructorimpl((List) obj);
                    t2 = t1;
                    ctx5 = ctx3;
                    m4 = m2;
                    mailCore = mailCore3;
                    ms = System.currentTimeMillis() - t2;
                    e = Result.m13178exceptionOrNullimpl(r);
                    if (e == null) {
                        List it3 = (List) r;
                        res = new ProbeResult(t2, ProbeStatus.OK, ms, "收件箱可读 · " + it3.size() + " 封");
                    } else {
                        message = e.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        msg = message;
                        probeStatusArrValues = ProbeStatus.values();
                        length = probeStatusArrValues.length;
                        i = 0;
                        while (true) {
                            probeStatus = null;
                            if (i < length) {
                                probeStatus2 = probeStatusArrValues[i];
                                if (StringsKt.startsWith$default(msg, probeStatus2.getZh(), false, 2, (Object) null)) {
                                    probeStatus = probeStatus2;
                                } else {
                                    i++;
                                }
                            }
                        }
                        if (probeStatus == null) {
                            st = ProbeStatus.ERROR;
                        } else {
                            st = probeStatus;
                        }
                        res = new ProbeResult(t2, st, ms, msg);
                    }
                    m = m4;
                    ctx = ctx5;
                }
                mailCore.update(ctx, m.getId(), new Function1() { // from class: com.openminis.app.mibot.mail.MailCore$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return MailCore.probe$lambda$86(res, (Mailbox) obj2);
                    }
                });
                return res;
            case 2:
                t1 = c16122.J$0;
                m3 = (Mailbox) c16122.L$2;
                ctx3 = (Context) c16122.L$1;
                mailCore3 = (MailCore) c16122.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    m2 = m3;
                    obj = $result;
                    r = Result.m13175constructorimpl((List) obj);
                    t2 = t1;
                    ctx5 = ctx3;
                    m4 = m2;
                    mailCore = mailCore3;
                } catch (Throwable th4) {
                    th = th4;
                    Result.Companion companion5 = Result.INSTANCE;
                    r = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    t2 = t1;
                    m4 = m3;
                    ctx5 = ctx3;
                    mailCore = mailCore3;
                    ms = System.currentTimeMillis() - t2;
                    e = Result.m13178exceptionOrNullimpl(r);
                    if (e == null) {
                        List it4 = (List) r;
                        res = new ProbeResult(t2, ProbeStatus.OK, ms, "收件箱可读 · " + it4.size() + " 封");
                    } else {
                        message = e.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        msg = message;
                        probeStatusArrValues = ProbeStatus.values();
                        length = probeStatusArrValues.length;
                        i = 0;
                        while (true) {
                            probeStatus = null;
                            if (i < length) {
                                probeStatus2 = probeStatusArrValues[i];
                                if (StringsKt.startsWith$default(msg, probeStatus2.getZh(), false, 2, (Object) null)) {
                                    probeStatus = probeStatus2;
                                } else {
                                    i++;
                                }
                            }
                        }
                        if (probeStatus == null) {
                            st = ProbeStatus.ERROR;
                        } else {
                            st = probeStatus;
                        }
                        res = new ProbeResult(t2, st, ms, msg);
                    }
                    m = m4;
                    ctx = ctx5;
                    mailCore.update(ctx, m.getId(), new Function1() { // from class: com.openminis.app.mibot.mail.MailCore$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return MailCore.probe$lambda$86(res, (Mailbox) obj2);
                        }
                    });
                    return res;
                }
                ms = System.currentTimeMillis() - t2;
                e = Result.m13178exceptionOrNullimpl(r);
                if (e == null) {
                    List it5 = (List) r;
                    res = new ProbeResult(t2, ProbeStatus.OK, ms, "收件箱可读 · " + it5.size() + " 封");
                } else {
                    message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    msg = message;
                    probeStatusArrValues = ProbeStatus.values();
                    length = probeStatusArrValues.length;
                    i = 0;
                    while (true) {
                        probeStatus = null;
                        if (i < length) {
                            probeStatus2 = probeStatusArrValues[i];
                            if (StringsKt.startsWith$default(msg, probeStatus2.getZh(), false, 2, (Object) null)) {
                                probeStatus = probeStatus2;
                            } else {
                                i++;
                            }
                        }
                    }
                    if (probeStatus == null) {
                        st = ProbeStatus.ERROR;
                    } else {
                        st = probeStatus;
                    }
                    res = new ProbeResult(t2, st, ms, msg);
                }
                m = m4;
                ctx = ctx5;
                mailCore.update(ctx, m.getId(), new Function1() { // from class: com.openminis.app.mibot.mail.MailCore$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return MailCore.probe$lambda$86(res, (Mailbox) obj2);
                    }
                });
                return res;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Mailbox probe$lambda$86(ProbeResult $res, Mailbox it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((522239 & 1) != 0 ? it.id : null, (522239 & 2) != 0 ? it.provider : null, (522239 & 4) != 0 ? it.address : null, (522239 & 8) != 0 ? it.passEnc : null, (522239 & 16) != 0 ? it.tokenEnc : null, (522239 & 32) != 0 ? it.varsEnc : null, (522239 & 64) != 0 ? it.tokenExpiry : 0L, (522239 & 128) != 0 ? it.lifetimeEnd : 0L, (522239 & 256) != 0 ? it.createdAt : 0L, (522239 & 512) != 0 ? it.lastLogin : 0L, (522239 & 1024) != 0 ? it.probe : $res, (522239 & 2048) != 0 ? it.messageCount : 0, (522239 & 4096) != 0 ? it.linked : null, (522239 & 8192) != 0 ? it.notes : null, (522239 & 16384) != 0 ? it.tags : null, (522239 & 32768) != 0 ? it.lastCode : null, (522239 & 65536) != 0 ? it.lastCodeAt : 0L, (522239 & 131072) != 0 ? it.autonomy : null, (522239 & 262144) != 0 ? it.outbox : null);
    }

    /* JADX INFO: compiled from: MailCore.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/mibot/mail/MailCore$KeepAliveReport;", "", "ok", "", "failed", "", "", "expiring", "<init>", "(ILjava/util/List;Ljava/util/List;)V", "getOk", "()I", "getFailed", "()Ljava/util/List;", "getExpiring", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class KeepAliveReport {
        public static final int $stable = 8;
        private final List<String> expiring;
        private final List<String> failed;
        private final int ok;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ KeepAliveReport copy$default(KeepAliveReport keepAliveReport, int i, List list, List list2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = keepAliveReport.ok;
            }
            if ((i2 & 2) != 0) {
                list = keepAliveReport.failed;
            }
            if ((i2 & 4) != 0) {
                list2 = keepAliveReport.expiring;
            }
            return keepAliveReport.copy(i, list, list2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getOk() {
            return this.ok;
        }

        public final List<String> component2() {
            return this.failed;
        }

        public final List<String> component3() {
            return this.expiring;
        }

        public final KeepAliveReport copy(int ok, List<String> failed, List<String> expiring) {
            Intrinsics.checkNotNullParameter(failed, "failed");
            Intrinsics.checkNotNullParameter(expiring, "expiring");
            return new KeepAliveReport(ok, failed, expiring);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof KeepAliveReport)) {
                return false;
            }
            KeepAliveReport keepAliveReport = (KeepAliveReport) other;
            return this.ok == keepAliveReport.ok && Intrinsics.areEqual(this.failed, keepAliveReport.failed) && Intrinsics.areEqual(this.expiring, keepAliveReport.expiring);
        }

        public int hashCode() {
            return (((Integer.hashCode(this.ok) * 31) + this.failed.hashCode()) * 31) + this.expiring.hashCode();
        }

        public String toString() {
            return "KeepAliveReport(ok=" + this.ok + ", failed=" + this.failed + ", expiring=" + this.expiring + ")";
        }

        public KeepAliveReport(int ok, List<String> failed, List<String> expiring) {
            Intrinsics.checkNotNullParameter(failed, "failed");
            Intrinsics.checkNotNullParameter(expiring, "expiring");
            this.ok = ok;
            this.failed = failed;
            this.expiring = expiring;
        }

        public final List<String> getExpiring() {
            return this.expiring;
        }

        public final List<String> getFailed() {
            return this.failed;
        }

        public final int getOk() {
            return this.ok;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:20:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:24:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:26:0x0112 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0113  */
    /* JADX WARN: Code duplicated, block: B:29:0x0116  */
    /* JADX WARN: Code duplicated, block: B:32:0x0122  */
    /* JADX WARN: Code duplicated, block: B:35:0x013c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x013d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0157  */
    /* JADX WARN: Code duplicated, block: B:40:0x015d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0191  */
    /* JADX WARN: Code duplicated, block: B:49:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:52:0x01cd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x01ce -> B:54:0x01d9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object keepAlive(android.content.Context r22, kotlin.coroutines.Continuation<? super com.openminis.app.mibot.mail.MailCore.KeepAliveReport> r23) {
        /*
            Method dump skipped, instruction units count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.mibot.mail.MailCore.keepAlive(android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void addRule(Context ctx, WatchRule r) throws Throwable {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(r, "r");
        ensure(ctx);
        synchronized (lock) {
            _rules.setValue(CollectionsKt.plus((Collection<? extends WatchRule>) _rules.getValue(), r));
            INSTANCE.persist(ctx);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void removeRule(Context ctx, String id) throws Throwable {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(id, "id");
        ensure(ctx);
        synchronized (lock) {
            MutableStateFlow<List<WatchRule>> mutableStateFlow = _rules;
            Iterable $this$filterNot$iv = _rules.getValue();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterNot$iv) {
                WatchRule it = (WatchRule) element$iv$iv;
                if (!Intrinsics.areEqual(it.getId(), id)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            mutableStateFlow.setValue((List) destination$iv$iv);
            INSTANCE.persist(ctx);
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x010b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0118  */
    /* JADX WARN: Code duplicated, block: B:59:0x014f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0161  */
    /* JADX WARN: Code duplicated, block: B:65:0x0180  */
    /* JADX WARN: Code duplicated, block: B:71:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:82:0x0145 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0174 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0194 A[ADDED_TO_REGION, SYNTHETIC] */
    public final Object runWatch(Context ctx, Mailbox m, Continuation<? super List<String>> continuation) throws Throwable {
        C16151 c16151;
        List<WatchRule> rules;
        List rules2;
        List hits;
        Mailbox m2;
        Context ctx2;
        Object objInbox$default;
        Object objM13175constructorimpl;
        List rules3;
        String key;
        String str;
        if (continuation instanceof C16151) {
            c16151 = (C16151) continuation;
            if ((c16151.label & Integer.MIN_VALUE) != 0) {
                c16151.label -= Integer.MIN_VALUE;
            } else {
                c16151 = new C16151(continuation);
            }
        } else {
            c16151 = new C16151(continuation);
        }
        C16151 c16152 = c16151;
        Object $result = c16152.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c16152.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Iterable $this$filterTo$iv$iv = rules(ctx);
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filterTo$iv$iv) {
                    WatchRule it = (WatchRule) element$iv$iv;
                    if (Intrinsics.areEqual(it.getMailbox(), m.getId()) || Intrinsics.areEqual(it.getMailbox(), m.getAddress()) || Intrinsics.areEqual(it.getMailbox(), ProxyConfig.MATCH_ALL_SCHEMES)) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                rules = (List) destination$iv$iv;
                if (rules.isEmpty()) {
                    return CollectionsKt.emptyList();
                }
                List hits2 = new ArrayList();
                try {
                    Result.Companion companion = Result.INSTANCE;
                    MailCore $this$runWatch_u24lambda_u2491 = this;
                    c16152.L$0 = ctx;
                    c16152.L$1 = m;
                    c16152.L$2 = rules;
                    c16152.L$3 = hits2;
                    c16152.label = 1;
                    objInbox$default = inbox$default($this$runWatch_u24lambda_u2491, ctx, m, false, c16152, 4, null);
                    if (objInbox$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    hits = hits2;
                    m2 = m;
                    ctx2 = ctx;
                    try {
                        objM13175constructorimpl = Result.m13175constructorimpl((List) objInbox$default);
                        break;
                    } catch (Throwable th) {
                        th = th;
                        rules2 = rules;
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        rules = rules2;
                    }
                    rules3 = CollectionsKt.emptyList();
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = rules3;
                    }
                    for (MailMessage msg : (List) objM13175constructorimpl) {
                        key = m2.getId() + "/" + msg.getId();
                        if (seenForRules.add(key)) {
                            for (WatchRule r : rules) {
                                if (!StringsKt.isBlank(r.getFromContains()) || StringsKt.contains((CharSequence) msg.getFrom(), (CharSequence) r.getFromContains(), true)) {
                                    if (!StringsKt.isBlank(r.getSubjectContains()) || StringsKt.contains((CharSequence) msg.getSubject(), (CharSequence) r.getSubjectContains(), true)) {
                                        hits.add(r.getId() + ": " + msg.getSubject());
                                        MailNotify mailNotify = MailNotify.INSTANCE;
                                        String str2 = "邮件规则命中 · " + m2.getAddress();
                                        String from = msg.getFrom();
                                        String subject = msg.getSubject();
                                        if (StringsKt.isBlank(r.getNote())) {
                                            str = "";
                                        } else {
                                            str = StringUtils.LF + r.getNote();
                                        }
                                        MailNotify.post$default(mailNotify, ctx2, str2, from + "：" + subject + str, 0, 8, null);
                                    }
                                }
                            }
                        }
                    }
                    return hits;
                } catch (Throwable th2) {
                    th = th2;
                    rules2 = rules;
                    hits = hits2;
                    m2 = m;
                    ctx2 = ctx;
                    Result.Companion companion3 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    rules = rules2;
                    rules3 = CollectionsKt.emptyList();
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = rules3;
                    }
                    while (r0.hasNext()) {
                        key = m2.getId() + "/" + msg.getId();
                        if (seenForRules.add(key)) {
                            while (r7.hasNext()) {
                                if (!StringsKt.isBlank(r.getFromContains())) {
                                }
                                if (!StringsKt.isBlank(r.getSubjectContains())) {
                                }
                                hits.add(r.getId() + ": " + msg.getSubject());
                                MailNotify mailNotify2 = MailNotify.INSTANCE;
                                String str3 = "邮件规则命中 · " + m2.getAddress();
                                String from2 = msg.getFrom();
                                String subject2 = msg.getSubject();
                                if (StringsKt.isBlank(r.getNote())) {
                                    str = StringUtils.LF + r.getNote();
                                } else {
                                    str = "";
                                }
                                MailNotify.post$default(mailNotify2, ctx2, str3, from2 + "：" + subject2 + str, 0, 8, null);
                            }
                        }
                    }
                    return hits;
                }
            case 1:
                hits = (List) c16152.L$3;
                rules2 = (List) c16152.L$2;
                m2 = (Mailbox) c16152.L$1;
                ctx2 = (Context) c16152.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    rules = rules2;
                    objInbox$default = $result;
                    objM13175constructorimpl = Result.m13175constructorimpl((List) objInbox$default);
                    break;
                } catch (Throwable th3) {
                    th = th3;
                    Result.Companion companion4 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    rules = rules2;
                    rules3 = CollectionsKt.emptyList();
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = rules3;
                    }
                    while (r0.hasNext()) {
                        key = m2.getId() + "/" + msg.getId();
                        if (seenForRules.add(key)) {
                            while (r7.hasNext()) {
                                if (!StringsKt.isBlank(r.getFromContains())) {
                                }
                                if (!StringsKt.isBlank(r.getSubjectContains())) {
                                }
                                hits.add(r.getId() + ": " + msg.getSubject());
                                MailNotify mailNotify3 = MailNotify.INSTANCE;
                                String str4 = "邮件规则命中 · " + m2.getAddress();
                                String from3 = msg.getFrom();
                                String subject3 = msg.getSubject();
                                if (StringsKt.isBlank(r.getNote())) {
                                    str = StringUtils.LF + r.getNote();
                                } else {
                                    str = "";
                                }
                                MailNotify.post$default(mailNotify3, ctx2, str4, from3 + "：" + subject3 + str, 0, 8, null);
                            }
                        }
                    }
                    return hits;
                }
                rules3 = CollectionsKt.emptyList();
                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                    objM13175constructorimpl = rules3;
                }
                while (r0.hasNext()) {
                    key = m2.getId() + "/" + msg.getId();
                    if (seenForRules.add(key)) {
                        while (r7.hasNext()) {
                            if (!StringsKt.isBlank(r.getFromContains())) {
                            }
                            if (!StringsKt.isBlank(r.getSubjectContains())) {
                            }
                            hits.add(r.getId() + ": " + msg.getSubject());
                            MailNotify mailNotify4 = MailNotify.INSTANCE;
                            String str5 = "邮件规则命中 · " + m2.getAddress();
                            String from4 = msg.getFrom();
                            String subject4 = msg.getSubject();
                            if (StringsKt.isBlank(r.getNote())) {
                                str = StringUtils.LF + r.getNote();
                            } else {
                                str = "";
                            }
                            MailNotify.post$default(mailNotify4, ctx2, str5, from4 + "：" + subject4 + str, 0, 8, null);
                        }
                    }
                }
                return hits;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final String export(Context ctx, String passphrase) throws JSONException, BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(passphrase, "passphrase");
        JSONArray arr = new JSONArray();
        for (Mailbox m : boxes(ctx).getValue()) {
            JSONObject o = m.toJson();
            o.remove("passEnc");
            o.remove("tokenEnc");
            o.remove("varsEnc");
            String it = reveal(m.getPassEnc());
            if (it != null) {
                o.put(HintConstants.AUTOFILL_HINT_PASSWORD, it);
            }
            String it2 = reveal(m.getTokenEnc());
            if (it2 != null) {
                o.put(HelperHandoff.KEY_TOKEN, it2);
            }
            String it3 = reveal(m.getVarsEnc());
            if (it3 != null) {
                o.put("vars", it3);
            }
            arr.put(o);
        }
        String string = new JSONObject().put("mibot_mail_ledger", 1).put("mailboxes", arr).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        byte[] plain = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(plain, "getBytes(...)");
        byte[] salt = new byte[16];
        rnd.nextBytes(salt);
        byte[] iv = new byte[12];
        rnd.nextBytes(iv);
        Cipher $this$export_u24lambda_u2497 = Cipher.getInstance(AesGcmKeyCipher.TRANSFORMATION);
        $this$export_u24lambda_u2497.init(1, INSTANCE.pbk(passphrase, salt), new GCMParameterSpec(128, iv));
        byte[] ct = $this$export_u24lambda_u2497.doFinal(plain);
        JSONObject jSONObjectPut = new JSONObject().put("format", "mibot-mail-ledger/1").put("kdf", "PBKDF2WithHmacSHA256/120000").put("salt", export$b(salt)).put("iv", export$b(iv));
        Intrinsics.checkNotNull(ct);
        String string2 = jSONObjectPut.put("data", export$b(ct)).toString(2);
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    private static final String export$b(byte[] x) {
        return Base64.encodeToString(x, 2);
    }

    /* JADX INFO: renamed from: import, reason: not valid java name */
    public final int m9928import(Context ctx, String json, String passphrase) throws Throwable {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(passphrase, "passphrase");
        JSONObject o = new JSONObject(json);
        if (!Intrinsics.areEqual(o.optString("format"), "mibot-mail-ledger/1")) {
            throw new MailException("不是 Omega 邮箱台账导出文件");
        }
        Cipher $this$import_u24lambda_u2498 = Cipher.getInstance(AesGcmKeyCipher.TRANSFORMATION);
        MailCore mailCore = INSTANCE;
        byte[] bArrImport$d = import$d(o, "salt");
        Intrinsics.checkNotNullExpressionValue(bArrImport$d, "import$d(...)");
        $this$import_u24lambda_u2498.init(2, mailCore.pbk(passphrase, bArrImport$d), new GCMParameterSpec(128, import$d(o, "iv")));
        try {
            Result.Companion companion = Result.INSTANCE;
            MailCore mailCore2 = this;
            byte[] bArrDoFinal = $this$import_u24lambda_u2498.doFinal(import$d(o, "data"));
            Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
            objM13175constructorimpl = Result.m13175constructorimpl(new String(bArrDoFinal, Charsets.UTF_8));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
            throw new MailException("口令不对或文件损坏");
        }
        String plain = (String) objM13175constructorimpl;
        JSONArray arr = new JSONObject(plain).optJSONArray("mailboxes");
        if (arr == null) {
            arr = new JSONArray();
        }
        int n = 0;
        int length = arr.length();
        for (int i = 0; i < length; i++) {
            JSONObject j = arr.getJSONObject(i);
            Mailbox.Companion companion3 = Mailbox.INSTANCE;
            Intrinsics.checkNotNull(j);
            Mailbox mailboxFrom = companion3.from(j);
            String strOptString = j.optString(HintConstants.AUTOFILL_HINT_PASSWORD);
            String str = null;
            if (StringsKt.isBlank(strOptString)) {
                strOptString = null;
            }
            String strEnc = enc(strOptString);
            String strOptString2 = j.optString(HelperHandoff.KEY_TOKEN);
            if (StringsKt.isBlank(strOptString2)) {
                strOptString2 = null;
            }
            String strEnc2 = enc(strOptString2);
            String strOptString3 = j.optString("vars");
            if (!StringsKt.isBlank(strOptString3)) {
                str = strOptString3;
            }
            Mailbox m = mailboxFrom.copy((522239 & 1) != 0 ? mailboxFrom.id : null, (522239 & 2) != 0 ? mailboxFrom.provider : null, (522239 & 4) != 0 ? mailboxFrom.address : null, (522239 & 8) != 0 ? mailboxFrom.passEnc : strEnc, (522239 & 16) != 0 ? mailboxFrom.tokenEnc : strEnc2, (522239 & 32) != 0 ? mailboxFrom.varsEnc : enc(str), (522239 & 64) != 0 ? mailboxFrom.tokenExpiry : 0L, (522239 & 128) != 0 ? mailboxFrom.lifetimeEnd : 0L, (522239 & 256) != 0 ? mailboxFrom.createdAt : 0L, (522239 & 512) != 0 ? mailboxFrom.lastLogin : 0L, (522239 & 1024) != 0 ? mailboxFrom.probe : null, (522239 & 2048) != 0 ? mailboxFrom.messageCount : 0, (522239 & 4096) != 0 ? mailboxFrom.linked : null, (522239 & 8192) != 0 ? mailboxFrom.notes : null, (522239 & 16384) != 0 ? mailboxFrom.tags : null, (522239 & 32768) != 0 ? mailboxFrom.lastCode : null, (522239 & 65536) != 0 ? mailboxFrom.lastCodeAt : 0L, (522239 & 131072) != 0 ? mailboxFrom.autonomy : null, (522239 & 262144) != 0 ? mailboxFrom.outbox : null);
            if (get(ctx, m.getAddress()) == null) {
                put(ctx, m);
                n++;
            }
        }
        return n;
    }

    private static final byte[] import$d(JSONObject o, String k) {
        return Base64.decode(o.getString(k), 2);
    }

    private final SecretKeySpec pbk(String pass, byte[] salt) throws NoSuchAlgorithmException {
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        char[] charArray = pass.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        return new SecretKeySpec(secretKeyFactory.generateSecret(new PBEKeySpec(charArray, salt, 120000, 256)).getEncoded(), "AES");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Mailbox link$lambda$104(String $service, Mailbox it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getLinked().contains($service) ? it : it.copy((522239 & 1) != 0 ? it.id : null, (522239 & 2) != 0 ? it.provider : null, (522239 & 4) != 0 ? it.address : null, (522239 & 8) != 0 ? it.passEnc : null, (522239 & 16) != 0 ? it.tokenEnc : null, (522239 & 32) != 0 ? it.varsEnc : null, (522239 & 64) != 0 ? it.tokenExpiry : 0L, (522239 & 128) != 0 ? it.lifetimeEnd : 0L, (522239 & 256) != 0 ? it.createdAt : 0L, (522239 & 512) != 0 ? it.lastLogin : 0L, (522239 & 1024) != 0 ? it.probe : null, (522239 & 2048) != 0 ? it.messageCount : 0, (522239 & 4096) != 0 ? it.linked : CollectionsKt.plus((Collection<? extends String>) it.getLinked(), $service), (522239 & 8192) != 0 ? it.notes : null, (522239 & 16384) != 0 ? it.tags : null, (522239 & 32768) != 0 ? it.lastCode : null, (522239 & 65536) != 0 ? it.lastCodeAt : 0L, (522239 & 131072) != 0 ? it.autonomy : null, (522239 & 262144) != 0 ? it.outbox : null);
    }

    public final void link(Context ctx, Mailbox m, final String service) throws Throwable {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(m, "m");
        Intrinsics.checkNotNullParameter(service, "service");
        update(ctx, m.getId(), new Function1() { // from class: com.openminis.app.mibot.mail.MailCore$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MailCore.link$lambda$104(service, (Mailbox) obj);
            }
        });
    }
}
