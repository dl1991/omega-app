package com.openminis.app.speech.correction;

import android.content.Context;
import android.util.Log;
import com.mibot.cap.phone.shell.ShellService;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.shared.SentenceSplitter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VoiceCorrectionRecorder.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\t0\u0007¢\u0006\u0004\b\n\u0010\u000bJ*\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\bJ \u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\bJ0\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\bH\u0002J2\u0010\u0015\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00160\t2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\bH\u0002J\u001e\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\bJ\u001e\u0010\u001b\u001a\u00020\r2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\t2\b\b\u0002\u0010\u0010\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/speech/correction/VoiceCorrectionRecorder;", "", "context", "Landroid/content/Context;", "db", "Lcom/openminis/app/speech/correction/VoiceCorrectionDb;", "segment", "Lkotlin/Function1;", "", "", "<init>", "(Landroid/content/Context;Lcom/openminis/app/speech/correction/VoiceCorrectionDb;Lkotlin/jvm/functions/Function1;)V", "recordTranscriptEdit", "", "before", "after", "locale", "asrProvider", "recordTextInputEdit", "recordEdit", "source", "alignedCandidates", "Lkotlin/Triple;", "recordSuggestionAccepted", "original", "corrected", ShellService.KEY_COPY_SUMMARY, "recordSuggestionRejected", "pairs", "Lcom/openminis/app/speech/correction/VoiceCorrectionDiff$Pair;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceCorrectionRecorder {
    private static final String TAG = "VoiceCorrectionRec";
    private final Context context;
    private final VoiceCorrectionDb db;
    private final Function1<String, List<String>> segment;
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public VoiceCorrectionRecorder(Context context, VoiceCorrectionDb db, Function1<? super String, ? extends List<String>> segment) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(segment, "segment");
        this.context = context;
        this.db = db;
        this.segment = segment;
    }

    public static /* synthetic */ void recordTranscriptEdit$default(VoiceCorrectionRecorder voiceCorrectionRecorder, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = "zh";
        }
        if ((i & 8) != 0) {
            str4 = "";
        }
        voiceCorrectionRecorder.recordTranscriptEdit(str, str2, str3, str4);
    }

    public final void recordTranscriptEdit(String before, String after, String locale, String asrProvider) {
        Intrinsics.checkNotNullParameter(before, "before");
        Intrinsics.checkNotNullParameter(after, "after");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(asrProvider, "asrProvider");
        recordEdit(before, after, locale, asrProvider, VoiceCorrectionDb.SOURCE_VOICE);
    }

    public static /* synthetic */ void recordTextInputEdit$default(VoiceCorrectionRecorder voiceCorrectionRecorder, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = "zh";
        }
        voiceCorrectionRecorder.recordTextInputEdit(str, str2, str3);
    }

    public final void recordTextInputEdit(String before, String after, String locale) {
        Intrinsics.checkNotNullParameter(before, "before");
        Intrinsics.checkNotNullParameter(after, "after");
        Intrinsics.checkNotNullParameter(locale, "locale");
        recordEdit(before, after, locale, "", VoiceCorrectionDb.SOURCE_TEXT);
    }

    private final void recordEdit(String before, String after, String locale, String asrProvider, String source) {
        PhoneticNormalizer normalizer;
        VoiceCorrectionDb database;
        if (VoiceCorrectionConsent.INSTANCE.isEnabled(this.context)) {
            String b = StringsKt.trim((CharSequence) before).toString();
            String a = StringsKt.trim((CharSequence) after).toString();
            if (!(b.length() == 0)) {
                if (!(a.length() == 0)) {
                    if (Intrinsics.areEqual(b, a) || (normalizer = PhoneticNormalizerRegistry.INSTANCE.normalizer(locale)) == null || (database = this.db) == null) {
                        return;
                    }
                    List admitReasons = new ArrayList();
                    List rejectReasons = new ArrayList();
                    int accepted = 0;
                    int droppedRewrite = 0;
                    for (Triple<String, String, String> triple : alignedCandidates(b, a)) {
                        String fromText = triple.component1();
                        String toText = triple.component2();
                        String contextSample = triple.component3();
                        String fromKey = normalizer.normalize(fromText);
                        if (fromKey.length() == 0) {
                            normalizer = normalizer;
                        } else {
                            int sentenceLength = contextSample != null ? contextSample.length() : Math.max(b.length(), a.length());
                            CorrectionAdmission.Verdict verdict = CorrectionAdmission.INSTANCE.judge(fromText, toText, normalizer, sentenceLength);
                            if (!verdict.isAdmitted()) {
                                droppedRewrite++;
                                rejectReasons.add(verdict.getReason());
                            } else {
                                admitReasons.add(verdict.getReason());
                                database.upsertConfusion(fromKey, fromText, toText, locale, contextSample != null ? StringsKt.take(contextSample, 50) : null, asrProvider, source);
                                accepted++;
                                rejectReasons = rejectReasons;
                                droppedRewrite = droppedRewrite;
                                normalizer = normalizer;
                            }
                        }
                    }
                    Log.i(TAG, "[Record] source=" + source + " beforeLen=" + b.length() + " afterLen=" + a.length() + " accepted=" + accepted + " droppedRewrite=" + droppedRewrite + " admit=" + admitReasons + " reject=" + rejectReasons);
                }
            }
        }
    }

    private final List<Triple<String, String, String>> alignedCandidates(String before, String after) {
        List<String> listSplit = SentenceSplitter.INSTANCE.split(before);
        List<String> listSplit2 = SentenceSplitter.INSTANCE.split(after);
        List out = new ArrayList();
        if (listSplit.size() == listSplit2.size() && !listSplit.isEmpty()) {
            int size = listSplit.size();
            for (int i = 0; i < size; i++) {
                String bs = listSplit.get(i);
                String as = listSplit2.get(i);
                if (!Intrinsics.areEqual(bs, as)) {
                    for (VoiceCorrectionDiff.Pair p : VoiceCorrectionDiff.INSTANCE.tokenPairs(bs, as, this.segment)) {
                        out.add(new Triple(p.getFrom(), p.getTo(), bs));
                    }
                }
            }
        } else {
            for (VoiceCorrectionDiff.Pair p2 : VoiceCorrectionDiff.INSTANCE.tokenPairs(before, after, this.segment)) {
                out.add(new Triple(p2.getFrom(), p2.getTo(), before));
            }
        }
        return out;
    }

    public final void recordSuggestionAccepted(String original, String corrected, String summary) {
        VoiceCorrectionDb voiceCorrectionDb;
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(corrected, "corrected");
        Intrinsics.checkNotNullParameter(summary, "summary");
        if (VoiceCorrectionConsent.INSTANCE.isEnabled(this.context) && (voiceCorrectionDb = this.db) != null) {
            String str = summary;
            if (str.length() == 0) {
                str = null;
            }
            voiceCorrectionDb.recordCorrectionEvent(original, corrected, HelperHandoff.KEY_ACCEPTED, str);
        }
    }

    public static /* synthetic */ void recordSuggestionRejected$default(VoiceCorrectionRecorder voiceCorrectionRecorder, List list, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "zh";
        }
        voiceCorrectionRecorder.recordSuggestionRejected(list, str);
    }

    public final void recordSuggestionRejected(List<VoiceCorrectionDiff.Pair> pairs, String locale) {
        VoiceCorrectionDb database;
        PhoneticNormalizer normalizer;
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        Intrinsics.checkNotNullParameter(locale, "locale");
        if (!VoiceCorrectionConsent.INSTANCE.isEnabled(this.context) || (database = this.db) == null || (normalizer = PhoneticNormalizerRegistry.INSTANCE.normalizer(locale)) == null) {
            return;
        }
        for (VoiceCorrectionDiff.Pair p : pairs) {
            String key = normalizer.normalize(p.getFrom());
            if (!(key.length() == 0)) {
                database.recordNegativeFeedback(key, p.getTo(), locale);
            }
        }
        database.recordCorrectionEvent(CollectionsKt.joinToString$default(pairs, "，", null, null, 0, null, new Function1() { // from class: com.openminis.app.speech.correction.VoiceCorrectionRecorder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceCorrectionRecorder.recordSuggestionRejected$lambda$1((VoiceCorrectionDiff.Pair) obj);
            }
        }, 30, null), CollectionsKt.joinToString$default(pairs, "，", null, null, 0, null, new Function1() { // from class: com.openminis.app.speech.correction.VoiceCorrectionRecorder$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceCorrectionRecorder.recordSuggestionRejected$lambda$2((VoiceCorrectionDiff.Pair) obj);
            }
        }, 30, null), "reverted", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence recordSuggestionRejected$lambda$1(VoiceCorrectionDiff.Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getFrom();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence recordSuggestionRejected$lambda$2(VoiceCorrectionDiff.Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTo();
    }
}
