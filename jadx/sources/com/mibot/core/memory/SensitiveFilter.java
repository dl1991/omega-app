package com.mibot.core.memory;

import androidx.autofill.HintConstants;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.record.Redactor;
import java.io.IOException;
import java.text.Normalizer;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SensitiveFilter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u0005J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J\u0010\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/mibot/core/memory/SensitiveFilter;", "", "<init>", "()V", "KEYWORDS", "", "DIGIT_KEYWORDS", "GAP", "OWNER", "KEYWORD_RULES", "", "Lkotlin/text/Regex;", "ID_NUMBER", "CARD_LIKE", "SPACES", "ID_WEIGHTS", "", "ID_CHECK", "hit", "text", "validId", "", "id", "luhn", "digits", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SensitiveFilter {
    private static final String DIGIT_KEYWORDS = "(?<![A-Za-z])(?:pin|otp)(?![A-Za-z])";
    private static final String GAP = "[\\s:：=,，是为叫]{0,4}(?:(?:is|was|are)\\s+)?";
    private static final String ID_CHECK = "10X98765432";
    private static final String KEYWORDS = "支付密码|密码|口令|验证码|校验码|动态码|安全码|安全问题|(?<![A-Za-z])(?:password|passcode|passwd|cvv|cvc|verification code|security code|security question|one-time code)(?![A-Za-z])";
    private static final String OWNER = "\\s*(?:就是|是|为)(?:我的|我|用户的)?\\s*";
    public static final SensitiveFilter INSTANCE = new SensitiveFilter();
    private static final List<Regex> KEYWORD_RULES = CollectionsKt.listOf((Object[]) new Regex[]{new Regex("(?:支付密码|密码|口令|验证码|校验码|动态码|安全码|安全问题|(?<![A-Za-z])(?:password|passcode|passwd|cvv|cvc|verification code|security code|security question|one-time code)(?![A-Za-z]))[\\s:：=,，是为叫]{0,4}(?:(?:is|was|are)\\s+)?[A-Za-z0-9]{4,}", RegexOption.IGNORE_CASE), new Regex("(?<![A-Za-z0-9])[A-Za-z0-9]{4,}\\s*(?:就是|是|为)(?:我的|我|用户的)?\\s*(?:支付密码|密码|口令|验证码|校验码|动态码|安全码|安全问题|(?<![A-Za-z])(?:password|passcode|passwd|cvv|cvc|verification code|security code|security question|one-time code)(?![A-Za-z]))", RegexOption.IGNORE_CASE), new Regex("(?<![A-Za-z])(?:pin|otp)(?![A-Za-z])[\\s:：=,，是为叫]{0,4}(?:(?:is|was|are)\\s+)?[0-9]{4,}", RegexOption.IGNORE_CASE), new Regex("(?<![A-Za-z0-9])[0-9]{4,}\\s*(?:就是|是|为)(?:我的|我|用户的)?\\s*(?<![A-Za-z])(?:pin|otp)(?![A-Za-z])", RegexOption.IGNORE_CASE)});
    private static final Regex ID_NUMBER = new Regex("(?<![0-9])[1-9][0-9]{16}[0-9Xx](?![0-9A-Za-z])");
    private static final Regex CARD_LIKE = new Regex("(?<![0-9])[0-9](?:[ -]?[0-9]){12,18}(?![0-9])");
    private static final Regex SPACES = new Regex("\\s+");
    private static final int[] ID_WEIGHTS = {7, 9, 10, 5, 8, 4, 2, 1, 6, 3, 7, 9, 10, 5, 8, 4, 2};

    private SensitiveFilter() {
    }

    public final String hit(String text) throws IOException {
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(text, "text");
        String t = Normalizer.normalize(text, Normalizer.Form.NFKC);
        Regex regex = SPACES;
        Intrinsics.checkNotNull(t);
        String compact = regex.replace(t, "");
        if (!Intrinsics.areEqual(Redactor.INSTANCE.text(t), t)) {
            return "api_key";
        }
        Sequence $this$any$iv = Regex.findAll$default(ID_NUMBER, t, 0, 2, null);
        Iterator it = $this$any$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            Object element$iv = it.next();
            if (INSTANCE.validId(((MatchResult) element$iv).getValue())) {
                z = true;
                break;
            }
        }
        if (z) {
            return "id_number";
        }
        Sequence $this$any$iv2 = Regex.findAll$default(CARD_LIKE, t, 0, 2, null);
        Iterator it2 = $this$any$iv2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                z2 = false;
                break;
            }
            Object element$iv2 = it2.next();
            SensitiveFilter sensitiveFilter = INSTANCE;
            CharSequence $this$filter$iv = ((MatchResult) element$iv2).getValue();
            CharSequence $this$filterTo$iv$iv = $this$filter$iv;
            Appendable destination$iv$iv = new StringBuilder();
            int length = $this$filterTo$iv$iv.length();
            for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
                char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
                if (Character.isDigit(element$iv$iv)) {
                    destination$iv$iv.append(element$iv$iv);
                }
            }
            if (sensitiveFilter.luhn(((StringBuilder) destination$iv$iv).toString())) {
                z2 = true;
                break;
            }
        }
        if (z2) {
            return "card_number";
        }
        Iterable $this$any$iv3 = KEYWORD_RULES;
        if (($this$any$iv3 instanceof Collection) && ((Collection) $this$any$iv3).isEmpty()) {
            z3 = false;
        } else {
            for (Object element$iv3 : $this$any$iv3) {
                Regex it3 = (Regex) element$iv3;
                if (it3.containsMatchIn(t) || it3.containsMatchIn(compact)) {
                    z3 = true;
                }
            }
            z3 = false;
        }
        if (z3) {
            return HintConstants.AUTOFILL_HINT_PASSWORD;
        }
        return null;
    }

    private final boolean validId(String id) {
        try {
            String strSubstring = id.substring(6, 10);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            int i = Integer.parseInt(strSubstring);
            String strSubstring2 = id.substring(10, 12);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            int i2 = Integer.parseInt(strSubstring2);
            String strSubstring3 = id.substring(12, 14);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            LocalDate birth = LocalDate.of(i, i2, Integer.parseInt(strSubstring3));
            if (birth.getYear() < 1900) {
                return false;
            }
            Iterator<Integer> it = RangesKt.until(0, 17).iterator();
            int iCharAt = 0;
            while (it.hasNext()) {
                int it2 = ((IntIterator) it).nextInt();
                iCharAt += (id.charAt(it2) - '0') * ID_WEIGHTS[it2];
            }
            int sum = iCharAt;
            return ID_CHECK.charAt(sum % 11) == Character.toUpperCase(id.charAt(17));
        } catch (DateTimeException e) {
            return false;
        }
    }

    private final boolean luhn(String digits) {
        int length = digits.length();
        if (!(13 <= length && length < 20)) {
            return false;
        }
        int sum = 0;
        CharSequence $this$forEachIndexed$iv = StringsKt.reversed((CharSequence) digits).toString();
        int index$iv = 0;
        int i = 0;
        while (i < $this$forEachIndexed$iv.length()) {
            char item$iv = $this$forEachIndexed$iv.charAt(i);
            int index$iv2 = index$iv + 1;
            int d = item$iv - '0';
            if (index$iv % 2 == 1 && (d = d * 2) > 9) {
                d -= 9;
            }
            sum += d;
            i++;
            index$iv = index$iv2;
        }
        return sum % 10 == 0;
    }
}
