package com.mibot.cap.phone.shell;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AudioMuteLedger.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u001e\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/mibot/cap/phone/shell/AppAudioKey;", "", "<init>", "()V", "KEY", "Lkotlin/text/Regex;", "of", "", "packageName", "user", "", "(Ljava/lang/String;Ljava/lang/Integer;)Ljava/lang/String;", "parse", "Lkotlin/Pair;", "key", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppAudioKey {
    public static final AppAudioKey INSTANCE = new AppAudioKey();
    private static final Regex KEY = new Regex("([A-Za-z0-9_.]+)(?:@([0-9]+))?");
    public static final int $stable = 8;

    private AppAudioKey() {
    }

    public final String of(String packageName, Integer user) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return user == null ? packageName : packageName + "@" + user;
    }

    public final Pair<String, Integer> parse(String key) {
        MatchResult.Destructured destructured;
        Intrinsics.checkNotNullParameter(key, "key");
        MatchResult matchResultMatchEntire = KEY.matchEntire(key);
        if (matchResultMatchEntire == null || (destructured = matchResultMatchEntire.getDestructured()) == null) {
            return null;
        }
        String pkg = destructured.getMatch().getGroupValues().get(1);
        String user = destructured.getMatch().getGroupValues().get(2);
        String str = Boolean.valueOf(user.length() > 0).booleanValue() ? user : null;
        return TuplesKt.to(pkg, str != null ? StringsKt.toIntOrNull(str) : null);
    }
}
