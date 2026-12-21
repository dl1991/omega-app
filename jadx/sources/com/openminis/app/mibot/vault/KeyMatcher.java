package com.openminis.app.mibot.vault;

import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;

/* JADX INFO: compiled from: AutoKeyCore.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0003R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/mibot/vault/KeyMatcher;", "", "keyRegex", "", "<init>", "(Ljava/lang/String;)V", "rx", "Lkotlin/text/Regex;", "findAll", "", "text", "matches", "", "s", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KeyMatcher {
    public static final int MIN_LEN = 16;
    private final Regex rx;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public KeyMatcher(String keyRegex) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(keyRegex, "keyRegex");
        try {
            Result.Companion companion = Result.INSTANCE;
            KeyMatcher keyMatcher = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new Regex("(?<![A-Za-z0-9_\\-*•…●·]|\\.\\.\\.)(?:" + keyRegex + ")(?![A-Za-z0-9_\\-*•…●·]|\\.\\.\\.)"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        this.rx = (Regex) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    public final List<String> findAll(String text) {
        Regex r = this.rx;
        if (r == null) {
            return CollectionsKt.emptyList();
        }
        String str = text;
        if ((str == null || str.length() == 0) || text.length() > 3000000) {
            return CollectionsKt.emptyList();
        }
        return SequencesKt.toList(SequencesKt.distinct(SequencesKt.filter(SequencesKt.map(Regex.findAll$default(r, text, 0, 2, null), new Function1() { // from class: com.openminis.app.mibot.vault.KeyMatcher$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return KeyMatcher.findAll$lambda$1((MatchResult) obj);
            }
        }), new Function1() { // from class: com.openminis.app.mibot.vault.KeyMatcher$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(KeyMatcher.findAll$lambda$2((String) obj));
            }
        })));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String findAll$lambda$1(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean findAll$lambda$2(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !INSTANCE.masked(it) && it.length() >= 16;
    }

    public final boolean matches(String s) {
        String t;
        if (s == null || (t = StringsKt.trim((CharSequence) s).toString()) == null) {
            return false;
        }
        return Intrinsics.areEqual(CollectionsKt.singleOrNull((List) findAll(t)), t);
    }

    /* JADX INFO: compiled from: AutoKeyCore.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/mibot/vault/KeyMatcher$Companion;", "", "<init>", "()V", "MIN_LEN", "", "masked", "", "s", "", "looksLikeToken", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean masked(String s) {
            Intrinsics.checkNotNullParameter(s, "s");
            return StringsKt.contains$default((CharSequence) s, '*', false, 2, (Object) null) || StringsKt.contains$default((CharSequence) s, Typography.bullet, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) s, Typography.ellipsis, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) s, (CharSequence) "...", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) s, (char) 9679, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) s, Typography.middleDot, false, 2, (Object) null);
        }

        /* JADX WARN: Code duplicated, block: B:43:0x0087  */
        /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
        public final boolean looksLikeToken(String s) {
            String t;
            boolean z;
            boolean z2;
            boolean z3;
            if (s == null || (t = StringsKt.trim((CharSequence) s).toString()) == null) {
                return false;
            }
            int length = t.length();
            if (!(16 <= length && length < 401)) {
                return false;
            }
            String $this$none$iv = t;
            int i = 0;
            while (true) {
                if (i >= $this$none$iv.length()) {
                    z = true;
                    break;
                }
                char element$iv = $this$none$iv.charAt(i);
                if (CharsKt.isWhitespace(element$iv)) {
                    z = false;
                    break;
                }
                i++;
            }
            if (!z || masked(t)) {
                return false;
            }
            String $this$any$iv = t;
            int i2 = 0;
            while (true) {
                if (i2 >= $this$any$iv.length()) {
                    z2 = false;
                    break;
                }
                char element$iv2 = $this$any$iv.charAt(i2);
                if (Character.isDigit(element$iv2)) {
                    z2 = true;
                    break;
                }
                i2++;
            }
            if (!z2) {
                return false;
            }
            String $this$any$iv2 = t;
            for (int i3 = 0; i3 < $this$any$iv2.length(); i3++) {
                char element$iv3 = $this$any$iv2.charAt(i3);
                if (Character.isLetter(element$iv3)) {
                    z3 = true;
                    if (z3) {
                        return true;
                    }
                    return false;
                }
            }
            z3 = false;
            if (z3) {
                return true;
            }
            return false;
        }
    }
}
