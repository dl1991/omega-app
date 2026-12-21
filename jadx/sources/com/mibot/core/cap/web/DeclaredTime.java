package com.mibot.core.cap.web;

import androidx.exifinterface.media.ExifInterface;
import com.mibot.cap.phone.a11y.AndroidScreen;
import com.mibot.core.observation.ObservationKt;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: PageDigest.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\tH\u0002¨\u0006\u000b"}, d2 = {"Lcom/mibot/core/cap/web/DeclaredTime;", "", "<init>", "()V", "read", "", "raw", "zone", "sc", "Lcom/mibot/core/cap/web/DeclaredTime$Scan;", "Scan", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeclaredTime {
    public static final DeclaredTime INSTANCE = new DeclaredTime();

    /* JADX INFO: compiled from: PageDigest.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u0003J\r\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0014"}, d2 = {"Lcom/mibot/core/cap/web/DeclaredTime$Scan;", "", "s", "", "<init>", "(Ljava/lang/String;)V", "getS", "()Ljava/lang/String;", "i", "", "getI", "()I", "setI", "(I)V", "skipNonDigits", "", "digits", "peek", "", "()Ljava/lang/Character;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Scan {
        private int i;
        private final String s;

        public Scan(String s) {
            Intrinsics.checkNotNullParameter(s, "s");
            this.s = s;
        }

        public final String getS() {
            return this.s;
        }

        public final int getI() {
            return this.i;
        }

        public final void setI(int i) {
            this.i = i;
        }

        public final void skipNonDigits() {
            while (this.i < this.s.length() && !Character.isDigit(this.s.charAt(this.i))) {
                this.i++;
            }
        }

        public final String digits() {
            int start = this.i;
            while (this.i < this.s.length() && Character.isDigit(this.s.charAt(this.i))) {
                this.i++;
            }
            String strSubstring = this.s.substring(start, this.i);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }

        public final Character peek() {
            return StringsKt.getOrNull(this.s, this.i);
        }
    }

    private DeclaredTime() {
    }

    public final String read(String raw) {
        Object objM13175constructorimpl;
        Character chPeek;
        Character chPeek2;
        Character chPeek3;
        int second;
        Character chPeek4;
        Object objM13175constructorimpl2;
        Intrinsics.checkNotNullParameter(raw, "raw");
        String text = StringsKt.trim((CharSequence) raw).toString();
        if ((text.length() == 0) || text.length() > 60) {
            return null;
        }
        Scan sc = new Scan(text);
        sc.skipNonDigits();
        String it = sc.digits();
        if (!(it.length() == 4)) {
            it = null;
        }
        if (it == null) {
            return null;
        }
        int year = Integer.parseInt(it);
        ArrayList nums = new ArrayList();
        for (int i = 0; i < 2; i++) {
            Character chPeek5 = sc.peek();
            if (chPeek5 == null) {
                return null;
            }
            char sep = chPeek5.charValue();
            if (Character.isDigit(sep) || (CharsKt.isWhitespace(sep) && nums.isEmpty())) {
                return null;
            }
            sc.setI(sc.getI() + 1);
            String it2 = sc.digits();
            int length = it2.length();
            if (!(1 <= length && length < 3)) {
                it2 = null;
            }
            if (it2 == null) {
                return null;
            }
            String n = it2;
            nums.add(Integer.valueOf(Integer.parseInt(n)));
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            DeclaredTime declaredTime = this;
            try {
                Object obj = nums.get(0);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                int iIntValue = ((Number) obj).intValue();
                Object obj2 = nums.get(1);
                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                objM13175constructorimpl = Result.m13175constructorimpl(LocalDate.of(year, iIntValue, ((Number) obj2).intValue()));
            } catch (Throwable th) {
                th = th;
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        LocalDate date = (LocalDate) objM13175constructorimpl;
        if (date == null) {
            return null;
        }
        Character chPeek6 = sc.peek();
        if (chPeek6 != null && chPeek6.charValue() == 26085) {
            sc.setI(sc.getI() + 1);
        }
        int tStart = sc.getI();
        Character chPeek7 = sc.peek();
        if ((chPeek7 == null || chPeek7.charValue() != 'T') && (((chPeek = sc.peek()) == null || chPeek.charValue() != 't') && ((chPeek2 = sc.peek()) == null || chPeek2.charValue() != ' '))) {
            return date.toString();
        }
        sc.setI(sc.getI() + 1);
        String it3 = sc.digits();
        int length2 = it3.length();
        if (!(1 <= length2 && length2 < 3)) {
            it3 = null;
        }
        Integer hour = it3 != null ? Integer.valueOf(Integer.parseInt(it3)) : null;
        if (hour == null || (chPeek3 = sc.peek()) == null || chPeek3.charValue() != ':') {
            sc.setI(tStart);
            return date.toString();
        }
        sc.setI(sc.getI() + 1);
        String it4 = sc.digits();
        if (!(it4.length() == 2)) {
            it4 = null;
        }
        if (it4 == null) {
            return date.toString();
        }
        int minute = Integer.parseInt(it4);
        Character chPeek8 = sc.peek();
        if (chPeek8 != null && chPeek8.charValue() == ':') {
            sc.setI(sc.getI() + 1);
            String it5 = sc.digits();
            if (!(it5.length() == 2)) {
                it5 = null;
            }
            if (it5 == null) {
                return null;
            }
            second = Integer.parseInt(it5);
        } else {
            second = 0;
        }
        Character chPeek9 = sc.peek();
        if ((chPeek9 != null && chPeek9.charValue() == '.') || ((chPeek4 = sc.peek()) != null && chPeek4.charValue() == ',')) {
            sc.setI(sc.getI() + 1);
            sc.digits();
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            DeclaredTime declaredTime2 = this;
            objM13175constructorimpl2 = Result.m13175constructorimpl(LocalTime.of(hour.intValue(), minute, second));
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th3));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
            objM13175constructorimpl2 = null;
        }
        LocalTime time = (LocalTime) objM13175constructorimpl2;
        if (time == null) {
            return null;
        }
        String str = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(time.getHour()), Integer.valueOf(time.getMinute()), Integer.valueOf(time.getSecond())}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String local = date + ExifInterface.GPS_DIRECTION_TRUE + str;
        String strZone = zone(sc);
        if (strZone == null) {
            strZone = "";
        }
        return local + strZone;
    }

    private final String zone(Scan sc) {
        Pair pair;
        Character chPeek;
        while (true) {
            Character chPeek2 = sc.peek();
            if (chPeek2 == null || chPeek2.charValue() != ' ') {
                break;
            }
            sc.setI(sc.getI() + 1);
        }
        Character chPeek3 = sc.peek();
        if (chPeek3 == null) {
            return null;
        }
        char c = chPeek3.charValue();
        switch (c) {
            case AndroidScreen.SYSTEM_ACTION_REQUEST /* 90 */:
            case 'z':
                return "Z";
            default:
                if (c != '+' && c != '-') {
                    return null;
                }
                sc.setI(sc.getI() + 1);
                String a = sc.digits();
                if (a.length() == 4) {
                    String strSubstring = a.substring(0, 2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    String strSubstring2 = a.substring(2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    pair = TuplesKt.to(strSubstring, strSubstring2);
                } else {
                    int length = a.length();
                    if ((1 <= length && length < 3) && (chPeek = sc.peek()) != null && chPeek.charValue() == ':') {
                        sc.setI(sc.getI() + 1);
                        pair = TuplesKt.to(a, sc.digits());
                    } else {
                        int length2 = a.length();
                        if (!(1 <= length2 && length2 < 3)) {
                            return null;
                        }
                        pair = TuplesKt.to(a, TarConstants.VERSION_POSIX);
                    }
                }
                String hh = (String) pair.component1();
                String mm = (String) pair.component2();
                Integer intOrNull = StringsKt.toIntOrNull(hh);
                if (intOrNull == null) {
                    return null;
                }
                int h = intOrNull.intValue();
                Integer intOrNull2 = StringsKt.toIntOrNull(mm);
                if (intOrNull2 == null) {
                    return null;
                }
                int m = intOrNull2.intValue();
                if (h > 14 || m > 59) {
                    return null;
                }
                if (h == 0 && m == 0) {
                    return "Z";
                }
                String str = String.format("%c%02d:%02d", Arrays.copyOf(new Object[]{Character.valueOf(c), Integer.valueOf(h), Integer.valueOf(m)}, 3));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
        }
    }
}
