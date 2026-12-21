package com.mibot.cap.phone.shell;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ActivityQuery.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JN\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020\u0006J \u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000e0\u00052\u0006\u0010\u000f\u001a\u00020\u0006R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mibot/cap/phone/shell/ActivityQuery;", "", "<init>", "()V", "args", "", "", "action", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "uri", "category", "packageName", "user", "parse", "Lkotlin/Pair;", "output", "COMPONENT", "Lkotlin/text/Regex;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ActivityQuery {
    public static final ActivityQuery INSTANCE = new ActivityQuery();
    private static final Regex COMPONENT = new Regex("([A-Za-z][\\w.]*)/([\\w.$]+)");
    public static final int $stable = 8;

    private ActivityQuery() {
    }

    public final List<String> args(String action, String type, String uri, String category, String packageName, String user) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(user, "user");
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"cmd", MainScreenWatch.KEY_PACKAGE, "query-activities", "--brief", "--user", user, "-a", action});
        String[] strArr = new String[2];
        String it = type != null ? "-t" : null;
        strArr[0] = it;
        strArr[1] = type;
        List listPlus = CollectionsKt.plus((Collection) listListOf, (Iterable) CollectionsKt.listOfNotNull((Object[]) strArr));
        String[] strArr2 = new String[2];
        String it2 = uri != null ? "-d" : null;
        strArr2[0] = it2;
        strArr2[1] = uri;
        List listPlus2 = CollectionsKt.plus((Collection) listPlus, (Iterable) CollectionsKt.listOfNotNull((Object[]) strArr2));
        String[] strArr3 = new String[2];
        String it3 = category != null ? "-c" : null;
        strArr3[0] = it3;
        strArr3[1] = category;
        List listPlus3 = CollectionsKt.plus((Collection) listPlus2, (Iterable) CollectionsKt.listOfNotNull((Object[]) strArr3));
        String[] strArr4 = new String[2];
        strArr4[0] = packageName != null ? "-p" : null;
        strArr4[1] = packageName;
        return CollectionsKt.plus((Collection) listPlus3, (Iterable) CollectionsKt.listOfNotNull((Object[]) strArr4));
    }

    public final List<Pair<String, String>> parse(String output) {
        Intrinsics.checkNotNullParameter(output, "output");
        return SequencesKt.toList(SequencesKt.distinct(SequencesKt.mapNotNull(StringsKt.lineSequence(output), new Function1() { // from class: com.mibot.cap.phone.shell.ActivityQuery$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ActivityQuery.parse$lambda$4((String) obj);
            }
        })));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair parse$lambda$4(String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        MatchResult m = COMPONENT.matchEntire(StringsKt.trim((CharSequence) line).toString());
        if (m == null) {
            return null;
        }
        MatchResult.Destructured destructured = m.getDestructured();
        String pkg = destructured.getMatch().getGroupValues().get(1);
        String cls = destructured.getMatch().getGroupValues().get(2);
        return TuplesKt.to(pkg, StringsKt.startsWith$default(cls, ".", false, 2, (Object) null) ? pkg + cls : cls);
    }
}
