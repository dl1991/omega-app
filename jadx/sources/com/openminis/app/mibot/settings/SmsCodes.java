package com.openminis.app.mibot.settings;

import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.MainScreenWatch;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.apache.commons.compress.harmony.unpack200.AttributeLayout;
import org.apache.commons.compress.java.util.jar.Pack200;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: Capabilities.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\rR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/mibot/settings/SmsCodes;", "", "<init>", "()V", "_codes", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/openminis/app/mibot/settings/SmsCodes$Code;", "codes", "Lkotlinx/coroutines/flow/SharedFlow;", "getCodes", "()Lkotlinx/coroutines/flow/SharedFlow;", "smsApps", "", "", "codeRx", "Lkotlin/text/Regex;", "onNotification", "", "sbn", "Landroid/service/notification/StatusBarNotification;", Pack200.Packer.LATEST, "since", "", "hint", AttributeLayout.ATTRIBUTE_CODE, "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmsCodes {
    public static final SmsCodes INSTANCE = new SmsCodes();
    private static final MutableSharedFlow<Code> _codes = SharedFlowKt.MutableSharedFlow$default(4, 8, null, 4, null);
    private static final SharedFlow<Code> codes = FlowKt.asSharedFlow(_codes);
    private static final List<String> smsApps = CollectionsKt.listOf((Object[]) new String[]{"messaging", "mms", ".sms", "message", "messenger", "contacts"});
    private static final Regex codeRx = new Regex("(?:验证码|校验码|动态码|code|Code|CODE|验证代码|驗證碼)[^0-9]{0,24}([0-9]{4,8})|([0-9]{4,8})[^0-9]{0,12}(?:是你的|为您的|is your).{0,8}(?:验证码|code)");
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Capabilities.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/mibot/settings/SmsCodes$Code;", "", "code", "", MainScreenWatch.KEY_FROM, MainScreenWatch.KEY_AT, "", "text", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getFrom", "getAt", "()J", "getText", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Code {
        public static final int $stable = 0;
        private final long at;
        private final String code;
        private final String from;
        private final String text;

        public static /* synthetic */ Code copy$default(Code code, String str, String str2, long j, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = code.code;
            }
            if ((i & 2) != 0) {
                str2 = code.from;
            }
            String str4 = str2;
            if ((i & 4) != 0) {
                j = code.at;
            }
            long j2 = j;
            if ((i & 8) != 0) {
                str3 = code.text;
            }
            return code.copy(str, str4, j2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFrom() {
            return this.from;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getAt() {
            return this.at;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final Code copy(String code, String from, long at, String text) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(text, "text");
            return new Code(code, from, at, text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Code)) {
                return false;
            }
            Code code = (Code) other;
            return Intrinsics.areEqual(this.code, code.code) && Intrinsics.areEqual(this.from, code.from) && this.at == code.at && Intrinsics.areEqual(this.text, code.text);
        }

        public int hashCode() {
            return (((((this.code.hashCode() * 31) + this.from.hashCode()) * 31) + Long.hashCode(this.at)) * 31) + this.text.hashCode();
        }

        public String toString() {
            return "Code(code=" + this.code + ", from=" + this.from + ", at=" + this.at + ", text=" + this.text + ")";
        }

        public Code(String code, String from, long at, String text) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(text, "text");
            this.code = code;
            this.from = from;
            this.at = at;
            this.text = text;
        }

        public final long getAt() {
            return this.at;
        }

        public final String getCode() {
            return this.code;
        }

        public final String getFrom() {
            return this.from;
        }

        public final String getText() {
            return this.text;
        }
    }

    private SmsCodes() {
    }

    public final SharedFlow<Code> getCodes() {
        return codes;
    }

    public final void onNotification(StatusBarNotification sbn) {
        boolean z;
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        String packageName = sbn.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        String pkg = packageName.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(pkg, "toLowerCase(...)");
        Iterable $this$none$iv = smsApps;
        if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
            Iterator it = $this$none$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    String it2 = (String) element$iv;
                    if (StringsKt.contains$default((CharSequence) pkg, (CharSequence) it2, false, 2, (Object) null)) {
                        z = false;
                        break;
                    }
                } else {
                    z = true;
                    break;
                }
            }
        } else {
            z = true;
        }
        if (z) {
            return;
        }
        Bundle ex = sbn.getNotification().extras;
        String text = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new CharSequence[]{ex.getCharSequence(NotificationCompat.EXTRA_TITLE), ex.getCharSequence(NotificationCompat.EXTRA_TEXT), ex.getCharSequence(NotificationCompat.EXTRA_BIG_TEXT)}), StringUtils.SPACE, null, null, 0, null, null, 62, null);
        MatchResult m = Regex.find$default(codeRx, text, 0, 2, null);
        if (m == null) {
            return;
        }
        String str = m.getGroupValues().get(1);
        if (StringsKt.isBlank(str)) {
            str = m.getGroupValues().get(2);
        }
        String code = str;
        MutableSharedFlow<Code> mutableSharedFlow = _codes;
        CharSequence charSequence = ex.getCharSequence(NotificationCompat.EXTRA_TITLE);
        String string = charSequence != null ? charSequence.toString() : null;
        mutableSharedFlow.tryEmit(new Code(code, string == null ? "" : string, System.currentTimeMillis(), StringsKt.take(text, 200)));
    }

    public final Code latest(long since, String hint) {
        Object obj;
        Object element$iv;
        Code it;
        List<Code> replayCache = codes.getReplayCache();
        ListIterator<Code> listIterator = replayCache.listIterator(replayCache.size());
        do {
            obj = null;
            if (listIterator.hasPrevious()) {
                element$iv = listIterator.previous();
                it = (Code) element$iv;
            } else {
                element$iv = null;
                break;
            }
        } while (!(it.getAt() >= since && (hint == null || StringsKt.contains((CharSequence) it.getText(), (CharSequence) hint, true))));
        Code code = (Code) element$iv;
        if (code == null) {
            List<Code> replayCache2 = codes.getReplayCache();
            ListIterator<Code> listIterator2 = replayCache2.listIterator(replayCache2.size());
            while (listIterator2.hasPrevious()) {
                Object element$iv2 = listIterator2.previous();
                if (((Code) element$iv2).getAt() >= since) {
                    obj = element$iv2;
                    break;
                }
            }
            return (Code) obj;
        }
        return code;
    }
}
