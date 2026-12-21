package com.openminis.app.speech.correction;

import kotlin.Metadata;

/* JADX INFO: compiled from: PhoneticNormalizer.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lcom/openminis/app/speech/correction/PhoneticNormalizer;", "", "locale", "", "getLocale", "()Ljava/lang/String;", "normalize", "text", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PhoneticNormalizer {
    String getLocale();

    String normalize(String text);
}
