package com.openminis.app.usage;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: ModelKey.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ\u0016\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/usage/ModelKey;", "", "<init>", "()V", "CHANNEL_PREFIX", "Lkotlin/text/Regex;", "DATE_SUFFIX", "LATEST_SUFFIX", "DOT_BETWEEN_DIGITS", "merged", "", "id", "exact", "of", "exactModelId", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModelKey {
    public static final ModelKey INSTANCE = new ModelKey();
    private static final Regex CHANNEL_PREFIX = new Regex("^[a-z]{2,3}:(?=[a-z][a-z0-9.]*-)");
    private static final Regex DATE_SUFFIX = new Regex("(-20\\d{6}|-20\\d\\d-\\d\\d-\\d\\d|@20\\d{6}|-(0[1-9]|1[0-2])(0[1-9]|[12]\\d|3[01]))$");
    private static final Regex LATEST_SUFFIX = new Regex("-latest$");
    private static final Regex DOT_BETWEEN_DIGITS = new Regex("(?<=\\d)\\.(?=\\d)");
    public static final int $stable = 8;

    private ModelKey() {
    }

    public final String merged(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        String string = StringsKt.trim((CharSequence) id).toString();
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = string.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String s = StringsKt.substringAfterLast$default(lowerCase, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
        return DOT_BETWEEN_DIGITS.replace(LATEST_SUFFIX.replaceFirst(DATE_SUFFIX.replaceFirst(CHANNEL_PREFIX.replaceFirst(s, ""), ""), ""), "-");
    }

    public final String exact(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return StringsKt.trim((CharSequence) id).toString();
    }

    public final String of(String id, boolean exactModelId) {
        Intrinsics.checkNotNullParameter(id, "id");
        return exactModelId ? exact(id) : merged(id);
    }
}
