package com.openminis.app.speech.correction;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;

/* JADX INFO: compiled from: VoiceCorrectionDb.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010$\n\u0002\b\t\b\u0007\u0018\u0000 82\u00020\u0001:\u00018B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005JB\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u000bJ\u001e\u0010\u0012\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bJ2\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00142\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJG\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u000b¢\u0006\u0002\u0010!J>\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00142\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010$\u001a\u00020\u001a2\b\b\u0002\u0010%\u001a\u00020\u001aJ\u0010\u0010&\u001a\u0004\u0018\u00010\u000b2\u0006\u0010'\u001a\u00020\u000bJ\u0016\u0010(\u001a\u00020\t2\u0006\u0010'\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u000bJ(\u0010*\u001a\u00020\t2\u0006\u0010+\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u000b2\b\u0010.\u001a\u0004\u0018\u00010\u000bJ\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001a00J\u0006\u00101\u001a\u00020\tJ\u0012\u00102\u001a\u0004\u0018\u00010\u00072\u0006\u00103\u001a\u00020\u0003H\u0002J\u0012\u00104\u001a\u0004\u0018\u00010\u00072\u0006\u00103\u001a\u00020\u0003H\u0002J\u0010\u00105\u001a\u00020\t2\u0006\u00106\u001a\u00020\u0007H\u0002J\u0010\u00107\u001a\u00020\u001a2\u0006\u00106\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/openminis/app/speech/correction/VoiceCorrectionDb;", "", "dbFile", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "db", "Landroid/database/sqlite/SQLiteDatabase;", "upsertConfusion", "", "phoneticKey", "", "originalVariant", "correctedTerm", "locale", "contextSample", "asrProvider", "source", "recordNegativeFeedback", "lookupConfusion", "", "Lcom/openminis/app/speech/correction/ConfusionRow;", "phoneticKeys", "minConfidence", "", "limit", "", "upsertVocabulary", "term", "posTag", "backgroundRank", "occurrences", "day", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ILjava/lang/String;)V", "lookupVocabulary", "Lcom/openminis/app/speech/correction/VocabularyRow;", "minFrequency", "minDistinctDays", "metaValue", "key", "setMetaValue", "value", "recordCorrectionEvent", "original", "corrected", "outcome", "sourceSummary", "counts", "", "clearAll", "openOrRebuild", "file", "openAndPrepare", "runMigrations", "d", "ensureIdempotentColumns", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceCorrectionDb {
    public static final int SCHEMA_VERSION = 1;
    public static final String SOURCE_TEXT = "text_input";
    public static final String SOURCE_VOICE = "voice";
    private static final String TAG = "VoiceCorrectionDB";
    private static volatile VoiceCorrectionDb instance;
    private SQLiteDatabase db;
    private final File dbFile;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ VoiceCorrectionDb(File file, DefaultConstructorMarker defaultConstructorMarker) {
        this(file);
    }

    private VoiceCorrectionDb(File dbFile) {
        this.dbFile = dbFile;
        this.db = openOrRebuild(this.dbFile);
    }

    public static /* synthetic */ void upsertConfusion$default(VoiceCorrectionDb voiceCorrectionDb, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        String str8;
        if ((i & 64) == 0) {
            str8 = str7;
        } else {
            str8 = SOURCE_VOICE;
        }
        voiceCorrectionDb.upsertConfusion(str, str2, str3, str4, str5, str6, str8);
    }

    /* JADX WARN: Code duplicated, block: B:79:0x0241  */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    public final void upsertConfusion(String phoneticKey, String originalVariant, String correctedTerm, String locale, String contextSample, String asrProvider, String source) {
        Object objM13175constructorimpl;
        Throwable it;
        Throwable th;
        int negative;
        String str;
        String str2;
        String str3;
        String originalVariant2 = originalVariant;
        originalVariant2 = TAG;
        Intrinsics.checkNotNullParameter(phoneticKey, "phoneticKey");
        Intrinsics.checkNotNullParameter(originalVariant2, "originalVariant");
        Intrinsics.checkNotNullParameter(correctedTerm, "correctedTerm");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(asrProvider, "asrProvider");
        Intrinsics.checkNotNullParameter(source, "source");
        SQLiteDatabase d = this.db;
        if (d == null) {
            return;
        }
        double now = System.currentTimeMillis() / 1000.0d;
        try {
            try {
                Result.Companion companion = Result.INSTANCE;
                VoiceCorrectionDb voiceCorrectionDb = this;
                Object existingId = null;
                int frequency = 0;
                Cursor cursorRawQuery = d.rawQuery("SELECT id, frequency, negative_feedback_count, original_variants\nFROM confusion_dictionary\nWHERE original_phonetic_key = ? AND corrected_term = ? AND locale = ?\nLIMIT 1", new String[]{phoneticKey, correctedTerm, locale});
                try {
                    Cursor c = cursorRawQuery;
                    if (!c.moveToFirst()) {
                        negative = 0;
                        str = "[]";
                    } else {
                        existingId = c.getString(0);
                        frequency = c.getInt(1);
                        int negative2 = c.getInt(2);
                        String string = c.getString(3);
                        if (string == null) {
                            string = "[]";
                        }
                        String str4 = string;
                        negative = negative2;
                        str = str4;
                    }
                    try {
                        Unit unit = Unit.INSTANCE;
                        try {
                            CloseableKt.closeFinally(cursorRawQuery, null);
                            List<String> mutableList = CollectionsKt.toMutableList((Collection) INSTANCE.decodeVariants$app_githubDebug(str));
                            if (!mutableList.contains(originalVariant2)) {
                                mutableList.add(originalVariant2);
                            }
                            String encoded = INSTANCE.encodeVariants$app_githubDebug(mutableList);
                            try {
                                if (existingId != null) {
                                    int newFreq = frequency + 1;
                                    ContentValues $this$upsertConfusion_u24lambda_u243_u24lambda_u241 = new ContentValues();
                                    $this$upsertConfusion_u24lambda_u243_u24lambda_u241.put("original_variants", encoded);
                                    $this$upsertConfusion_u24lambda_u243_u24lambda_u241.put("frequency", Integer.valueOf(newFreq));
                                    $this$upsertConfusion_u24lambda_u243_u24lambda_u241.put("confidence", Double.valueOf(INSTANCE.confidence(newFreq, negative)));
                                    $this$upsertConfusion_u24lambda_u243_u24lambda_u241.put("last_seen", Double.valueOf(now));
                                    if (contextSample != null) {
                                        $this$upsertConfusion_u24lambda_u243_u24lambda_u241.put("context_before_sample", contextSample);
                                    } else {
                                        $this$upsertConfusion_u24lambda_u243_u24lambda_u241.putNull("context_before_sample");
                                    }
                                    $this$upsertConfusion_u24lambda_u243_u24lambda_u241.putNull("archived_at");
                                    d.update("confusion_dictionary", $this$upsertConfusion_u24lambda_u243_u24lambda_u241, "id = ?", new String[]{existingId});
                                    str3 = source;
                                    str2 = locale;
                                } else {
                                    ContentValues $this$upsertConfusion_u24lambda_u243_u24lambda_u242 = new ContentValues();
                                    $this$upsertConfusion_u24lambda_u243_u24lambda_u242.put("id", UUID.randomUUID().toString());
                                    $this$upsertConfusion_u24lambda_u243_u24lambda_u242.put("original_phonetic_key", phoneticKey);
                                    $this$upsertConfusion_u24lambda_u243_u24lambda_u242.put("original_variants", encoded);
                                    try {
                                        $this$upsertConfusion_u24lambda_u243_u24lambda_u242.put("corrected_term", correctedTerm);
                                        str2 = locale;
                                        try {
                                            $this$upsertConfusion_u24lambda_u243_u24lambda_u242.put("locale", str2);
                                            $this$upsertConfusion_u24lambda_u243_u24lambda_u242.put("frequency", (Integer) 1);
                                            $this$upsertConfusion_u24lambda_u243_u24lambda_u242.put("negative_feedback_count", (Integer) 0);
                                            $this$upsertConfusion_u24lambda_u243_u24lambda_u242.put("confidence", Double.valueOf(INSTANCE.confidence(1, 0)));
                                            if (contextSample != null) {
                                                $this$upsertConfusion_u24lambda_u243_u24lambda_u242.put("context_before_sample", contextSample);
                                            } else {
                                                $this$upsertConfusion_u24lambda_u243_u24lambda_u242.putNull("context_before_sample");
                                            }
                                            try {
                                                $this$upsertConfusion_u24lambda_u243_u24lambda_u242.put("asr_provider", asrProvider);
                                                str3 = source;
                                                try {
                                                    $this$upsertConfusion_u24lambda_u243_u24lambda_u242.put("source", str3);
                                                    $this$upsertConfusion_u24lambda_u243_u24lambda_u242.put("last_seen", Double.valueOf(now));
                                                    $this$upsertConfusion_u24lambda_u243_u24lambda_u242.putNull("archived_at");
                                                    d.insert("confusion_dictionary", null, $this$upsertConfusion_u24lambda_u243_u24lambda_u242);
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    originalVariant2 = originalVariant2;
                                                    Result.Companion companion2 = Result.INSTANCE;
                                                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                originalVariant2 = originalVariant2;
                                                Result.Companion companion3 = Result.INSTANCE;
                                                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            originalVariant2 = originalVariant2;
                                            Result.Companion companion4 = Result.INSTANCE;
                                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                            it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                            if (it != null) {
                                                Log.e(originalVariant2, "upsertConfusion failed", it);
                                            }
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        originalVariant2 = originalVariant2;
                                        Result.Companion companion5 = Result.INSTANCE;
                                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                        it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                        if (it != null) {
                                            Log.e(originalVariant2, "upsertConfusion failed", it);
                                        }
                                    }
                                }
                                originalVariant2 = originalVariant2;
                                objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf(Log.i(originalVariant2, "[Record] upsert originalLen=" + originalVariant.length() + " correctedLen=" + correctedTerm.length() + " locale=" + str2 + " source=" + str3)));
                            } catch (Throwable th6) {
                                th = th6;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            Result.Companion companion6 = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                            if (it != null) {
                                Log.e(originalVariant2, "upsertConfusion failed", it);
                            }
                        }
                        it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                        if (it != null) {
                            Log.e(originalVariant2, "upsertConfusion failed", it);
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        try {
                            throw th;
                        } catch (Throwable th9) {
                            CloseableKt.closeFinally(cursorRawQuery, th);
                            throw th9;
                        }
                    }
                } catch (Throwable th10) {
                    th = th10;
                }
            } catch (Throwable th11) {
                th = th11;
                Result.Companion companion7 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                if (it != null) {
                    Log.e(originalVariant2, "upsertConfusion failed", it);
                }
            }
        } catch (Throwable th12) {
            th = th12;
        }
    }

    public final void recordNegativeFeedback(String phoneticKey, String correctedTerm, String locale) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(phoneticKey, "phoneticKey");
        Intrinsics.checkNotNullParameter(correctedTerm, "correctedTerm");
        Intrinsics.checkNotNullParameter(locale, "locale");
        SQLiteDatabase d = this.db;
        if (d == null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            VoiceCorrectionDb voiceCorrectionDb = this;
            d.execSQL("UPDATE confusion_dictionary\nSET negative_feedback_count = negative_feedback_count + 1,\n    confidence = CAST(frequency AS REAL) /\n                 (frequency + (negative_feedback_count + 1) * 2.0)\nWHERE original_phonetic_key = ? AND corrected_term = ? AND locale = ?", new String[]{phoneticKey, correctedTerm, locale});
            objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            Log.e(TAG, "recordNegativeFeedback failed", it);
        }
    }

    public final List<ConfusionRow> lookupConfusion(List<String> phoneticKeys, String locale, double minConfidence, int limit) {
        Object objM13175constructorimpl;
        String str = "getString(...)";
        Intrinsics.checkNotNullParameter(phoneticKeys, "phoneticKeys");
        Intrinsics.checkNotNullParameter(locale, "locale");
        SQLiteDatabase d = this.db;
        if (d != null && !phoneticKeys.isEmpty()) {
            int i = 0;
            String placeholders = CollectionsKt.joinToString$default(phoneticKeys, ",", null, null, 0, null, new Function1() { // from class: com.openminis.app.speech.correction.VoiceCorrectionDb$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VoiceCorrectionDb.lookupConfusion$lambda$7((String) obj);
                }
            }, 30, null);
            int i2 = 1;
            Collection $this$toTypedArray$iv = CollectionsKt.plus((Collection) phoneticKeys, (Iterable) CollectionsKt.listOf((Object[]) new String[]{locale, String.valueOf(minConfidence), String.valueOf(limit)}));
            String[] args = (String[]) $this$toTypedArray$iv.toArray(new String[0]);
            try {
                Result.Companion companion = Result.INSTANCE;
                VoiceCorrectionDb voiceCorrectionDb = this;
                List out = new ArrayList();
                Cursor cursorRawQuery = d.rawQuery(StringsKt.trimIndent("\n                SELECT id, original_phonetic_key, original_variants, corrected_term,\n                       locale, frequency, negative_feedback_count, confidence, last_seen\n                FROM confusion_dictionary\n                WHERE original_phonetic_key IN (" + placeholders + ")\n                  AND locale = ?\n                  AND confidence >= ?\n                  AND archived_at IS NULL\n                ORDER BY confidence DESC, frequency DESC\n                LIMIT ?\n                "), args);
                try {
                    Cursor c = cursorRawQuery;
                    while (c.moveToNext()) {
                        String string = c.getString(i);
                        Intrinsics.checkNotNullExpressionValue(string, str);
                        String string2 = c.getString(i2);
                        Intrinsics.checkNotNullExpressionValue(string2, str);
                        Companion companion2 = INSTANCE;
                        String string3 = c.getString(2);
                        if (string3 == null) {
                            string3 = "[]";
                        }
                        List<String> listDecodeVariants$app_githubDebug = companion2.decodeVariants$app_githubDebug(string3);
                        String string4 = c.getString(3);
                        Intrinsics.checkNotNullExpressionValue(string4, str);
                        String string5 = c.getString(4);
                        Intrinsics.checkNotNullExpressionValue(string5, str);
                        out.add(new ConfusionRow(string, string2, listDecodeVariants$app_githubDebug, string4, string5, c.getInt(5), c.getInt(6), c.getDouble(7), c.getDouble(8)));
                        i = 0;
                        i2 = 1;
                        str = str;
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursorRawQuery, null);
                    objM13175constructorimpl = Result.m13175constructorimpl(out);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(cursorRawQuery, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                Result.Companion companion3 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
            }
            Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
            if (it != null) {
                Log.e(TAG, "lookupConfusion failed", it);
                objM13175constructorimpl = CollectionsKt.emptyList();
            }
            return (List) objM13175constructorimpl;
        }
        return CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence lookupConfusion$lambda$7(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "?";
    }

    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x01e2  */
    public final void upsertVocabulary(String term, String phoneticKey, String locale, String posTag, Integer backgroundRank, int occurrences, String day) {
        Object objM13175constructorimpl;
        Throwable it;
        Throwable th;
        Object lastDay;
        Object objValueOf;
        Intrinsics.checkNotNullParameter(term, "term");
        Intrinsics.checkNotNullParameter(phoneticKey, "phoneticKey");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(day, "day");
        SQLiteDatabase d = this.db;
        if (d == null) {
            return;
        }
        double now = System.currentTimeMillis() / 1000.0d;
        try {
            try {
                Result.Companion companion = Result.INSTANCE;
                VoiceCorrectionDb voiceCorrectionDb = this;
                Object id = null;
                int freq = 0;
                int days = 0;
                Cursor cursorRawQuery = d.rawQuery("SELECT id, frequency, distinct_days, last_day FROM typed_vocabulary WHERE term = ? AND locale = ? LIMIT 1", new String[]{term, locale});
                try {
                    Cursor c = cursorRawQuery;
                    if (c.moveToFirst()) {
                        try {
                            id = c.getString(0);
                            freq = c.getInt(1);
                            days = c.getInt(2);
                            lastDay = c.getString(3);
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                throw th;
                            } catch (Throwable th3) {
                                CloseableKt.closeFinally(cursorRawQuery, th);
                                throw th3;
                            }
                        }
                    } else {
                        lastDay = null;
                    }
                    try {
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(cursorRawQuery, null);
                        if (id != null) {
                            try {
                                ContentValues $this$upsertVocabulary_u24lambda_u2414_u24lambda_u2412 = new ContentValues();
                                try {
                                    $this$upsertVocabulary_u24lambda_u2414_u24lambda_u2412.put("frequency", Integer.valueOf(freq + occurrences));
                                    $this$upsertVocabulary_u24lambda_u2414_u24lambda_u2412.put("distinct_days", Integer.valueOf(!Intrinsics.areEqual(lastDay, day) ? days + 1 : days));
                                    $this$upsertVocabulary_u24lambda_u2414_u24lambda_u2412.put("last_day", day);
                                    $this$upsertVocabulary_u24lambda_u2414_u24lambda_u2412.put("last_seen", Double.valueOf(now));
                                    if (posTag != null) {
                                        try {
                                            $this$upsertVocabulary_u24lambda_u2414_u24lambda_u2412.put("pos_tag", posTag);
                                        } catch (Throwable th4) {
                                            th = th4;
                                            Result.Companion companion2 = Result.INSTANCE;
                                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                        }
                                    }
                                    if (backgroundRank != null) {
                                        $this$upsertVocabulary_u24lambda_u2414_u24lambda_u2412.put("background_rank", backgroundRank);
                                    }
                                    $this$upsertVocabulary_u24lambda_u2414_u24lambda_u2412.putNull("archived_at");
                                    d = d;
                                    objValueOf = Integer.valueOf(d.update("typed_vocabulary", $this$upsertVocabulary_u24lambda_u2414_u24lambda_u2412, "id = ?", new String[]{id}));
                                    objM13175constructorimpl = Result.m13175constructorimpl(objValueOf);
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                            }
                        } else {
                            try {
                                ContentValues $this$upsertVocabulary_u24lambda_u2414_u24lambda_u2413 = new ContentValues();
                                $this$upsertVocabulary_u24lambda_u2414_u24lambda_u2413.put("id", UUID.randomUUID().toString());
                                $this$upsertVocabulary_u24lambda_u2414_u24lambda_u2413.put("term", term);
                                $this$upsertVocabulary_u24lambda_u2414_u24lambda_u2413.put("phonetic_key", phoneticKey);
                                try {
                                    $this$upsertVocabulary_u24lambda_u2414_u24lambda_u2413.put("locale", locale);
                                    if (posTag != null) {
                                        try {
                                            $this$upsertVocabulary_u24lambda_u2414_u24lambda_u2413.put("pos_tag", posTag);
                                        } catch (Throwable th7) {
                                            th = th7;
                                            Result.Companion companion3 = Result.INSTANCE;
                                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                        }
                                    } else {
                                        $this$upsertVocabulary_u24lambda_u2414_u24lambda_u2413.putNull("pos_tag");
                                    }
                                    $this$upsertVocabulary_u24lambda_u2414_u24lambda_u2413.put("frequency", Integer.valueOf(occurrences));
                                    $this$upsertVocabulary_u24lambda_u2414_u24lambda_u2413.put("distinct_days", (Integer) 1);
                                    $this$upsertVocabulary_u24lambda_u2414_u24lambda_u2413.put("last_day", day);
                                    if (backgroundRank != null) {
                                        $this$upsertVocabulary_u24lambda_u2414_u24lambda_u2413.put("background_rank", backgroundRank);
                                    } else {
                                        $this$upsertVocabulary_u24lambda_u2414_u24lambda_u2413.putNull("background_rank");
                                    }
                                    $this$upsertVocabulary_u24lambda_u2414_u24lambda_u2413.put("last_seen", Double.valueOf(now));
                                    $this$upsertVocabulary_u24lambda_u2414_u24lambda_u2413.put("source", "typed");
                                    $this$upsertVocabulary_u24lambda_u2414_u24lambda_u2413.putNull("archived_at");
                                    objValueOf = Long.valueOf(d.insert("typed_vocabulary", null, $this$upsertVocabulary_u24lambda_u2414_u24lambda_u2413));
                                    objM13175constructorimpl = Result.m13175constructorimpl(objValueOf);
                                } catch (Throwable th8) {
                                    th = th8;
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                Result.Companion companion4 = Result.INSTANCE;
                                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                if (it != null) {
                                    Log.e(TAG, "upsertVocabulary failed", it);
                                }
                            }
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        throw th;
                    }
                } catch (Throwable th11) {
                    th = th11;
                }
            } catch (Throwable th12) {
                th = th12;
                Result.Companion companion5 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                if (it != null) {
                    Log.e(TAG, "upsertVocabulary failed", it);
                }
            }
        } catch (Throwable th13) {
            th = th13;
        }
        it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            Log.e(TAG, "upsertVocabulary failed", it);
        }
    }

    public static /* synthetic */ List lookupVocabulary$default(VoiceCorrectionDb voiceCorrectionDb, List list, String str, int i, int i2, int i3, int i4, Object obj) {
        int i5;
        int i6;
        if ((i4 & 8) == 0) {
            i5 = i2;
        } else {
            i5 = 3;
        }
        if ((i4 & 16) == 0) {
            i6 = i3;
        } else {
            i6 = 2;
        }
        return voiceCorrectionDb.lookupVocabulary(list, str, i, i5, i6);
    }

    public final List<VocabularyRow> lookupVocabulary(List<String> phoneticKeys, String locale, int limit, int minFrequency, int minDistinctDays) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(phoneticKeys, "phoneticKeys");
        Intrinsics.checkNotNullParameter(locale, "locale");
        SQLiteDatabase d = this.db;
        if (d != null && !phoneticKeys.isEmpty()) {
            int i = 0;
            String placeholders = CollectionsKt.joinToString$default(phoneticKeys, ",", null, null, 0, null, new Function1() { // from class: com.openminis.app.speech.correction.VoiceCorrectionDb$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VoiceCorrectionDb.lookupVocabulary$lambda$16((String) obj);
                }
            }, 30, null);
            int i2 = 1;
            Collection $this$toTypedArray$iv = CollectionsKt.plus((Collection) phoneticKeys, (Iterable) CollectionsKt.listOf((Object[]) new String[]{locale, String.valueOf(minFrequency), String.valueOf(minDistinctDays), String.valueOf(limit)}));
            String[] args = (String[]) $this$toTypedArray$iv.toArray(new String[0]);
            try {
                Result.Companion companion = Result.INSTANCE;
                VoiceCorrectionDb voiceCorrectionDb = this;
                List out = new ArrayList();
                Cursor cursorRawQuery = d.rawQuery(StringsKt.trimIndent("\n                SELECT id, term, phonetic_key, locale, pos_tag, frequency, distinct_days\n                FROM typed_vocabulary\n                WHERE phonetic_key IN (" + placeholders + ")\n                  AND locale = ?\n                  AND frequency >= ?\n                  AND distinct_days >= ?\n                  AND archived_at IS NULL\n                ORDER BY frequency DESC\n                LIMIT ?\n                "), args);
                try {
                    Cursor c = cursorRawQuery;
                    while (c.moveToNext()) {
                        String string = c.getString(i);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String string2 = c.getString(i2);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        String string3 = c.getString(2);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        String string4 = c.getString(3);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        out.add(new VocabularyRow(string, string2, string3, string4, c.getString(4), c.getInt(5), c.getInt(6)));
                        i = 0;
                        i2 = 1;
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursorRawQuery, null);
                    objM13175constructorimpl = Result.m13175constructorimpl(out);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(cursorRawQuery, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
            }
            Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
            if (it != null) {
                Log.e(TAG, "lookupVocabulary failed", it);
                objM13175constructorimpl = CollectionsKt.emptyList();
            }
            return (List) objM13175constructorimpl;
        }
        return CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence lookupVocabulary$lambda$16(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "?";
    }

    public final String metaValue(String key) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(key, "key");
        SQLiteDatabase d = this.db;
        if (d == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            VoiceCorrectionDb voiceCorrectionDb = this;
            Cursor cursorRawQuery = d.rawQuery("SELECT value FROM correction_meta WHERE key = ? LIMIT 1", new String[]{key});
            try {
                Cursor it = cursorRawQuery;
                String string = it.moveToFirst() ? it.getString(0) : null;
                CloseableKt.closeFinally(cursorRawQuery, null);
                objM13175constructorimpl = Result.m13175constructorimpl(string);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursorRawQuery, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
        }
        return (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    public final void setMetaValue(String key, String value) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        SQLiteDatabase d = this.db;
        if (d == null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            VoiceCorrectionDb voiceCorrectionDb = this;
            d.execSQL("INSERT INTO correction_meta(key, value) VALUES(?, ?) ON CONFLICT(key) DO UPDATE SET value = excluded.value", new String[]{key, value});
            objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            Log.e(TAG, "setMetaValue failed", it);
        }
    }

    public final void recordCorrectionEvent(String original, String corrected, String outcome, String sourceSummary) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(corrected, "corrected");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        SQLiteDatabase d = this.db;
        if (d == null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            VoiceCorrectionDb voiceCorrectionDb = this;
            ContentValues $this$recordCorrectionEvent_u24lambda_u2425_u24lambda_u2424 = new ContentValues();
            $this$recordCorrectionEvent_u24lambda_u2425_u24lambda_u2424.put("id", UUID.randomUUID().toString());
            $this$recordCorrectionEvent_u24lambda_u2425_u24lambda_u2424.put("created_at", Double.valueOf(System.currentTimeMillis() / 1000.0d));
            $this$recordCorrectionEvent_u24lambda_u2425_u24lambda_u2424.put("original", original);
            $this$recordCorrectionEvent_u24lambda_u2425_u24lambda_u2424.put("corrected", corrected);
            $this$recordCorrectionEvent_u24lambda_u2425_u24lambda_u2424.put("outcome", outcome);
            if (sourceSummary != null) {
                $this$recordCorrectionEvent_u24lambda_u2425_u24lambda_u2424.put("source_summary", sourceSummary);
            } else {
                $this$recordCorrectionEvent_u24lambda_u2425_u24lambda_u2424.putNull("source_summary");
            }
            objM13175constructorimpl = Result.m13175constructorimpl(Long.valueOf(d.insert("correction_events", null, $this$recordCorrectionEvent_u24lambda_u2425_u24lambda_u2424)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            Log.e(TAG, "recordCorrectionEvent failed", it);
        }
    }

    public final Map<String, Integer> counts() {
        Object objM13175constructorimpl;
        boolean z;
        int i;
        SQLiteDatabase d = this.db;
        if (d == null) {
            return MapsKt.emptyMap();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            VoiceCorrectionDb voiceCorrectionDb = this;
            Iterable $this$associateWith$iv = CollectionsKt.listOf((Object[]) new String[]{"confusion_dictionary", "typed_vocabulary", "correction_events"});
            LinkedHashMap result$iv = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateWith$iv, 10)), 16));
            for (Iterator it = $this$associateWith$iv.iterator(); it.hasNext(); it = it) {
                Object element$iv$iv = it.next();
                LinkedHashMap linkedHashMap = result$iv;
                String t = (String) element$iv$iv;
                Cursor cursorRawQuery = d.rawQuery("SELECT COUNT(*) FROM " + t, null);
                try {
                    Cursor it2 = cursorRawQuery;
                    if (it2.moveToFirst()) {
                        z = false;
                        i = it2.getInt(0);
                    } else {
                        z = false;
                        i = 0;
                    }
                    CloseableKt.closeFinally(cursorRawQuery, null);
                    linkedHashMap.put(element$iv$iv, Integer.valueOf(i));
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(cursorRawQuery, th);
                        throw th2;
                    }
                }
            }
            objM13175constructorimpl = Result.m13175constructorimpl(result$iv);
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
        }
        if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
            objM13175constructorimpl = MapsKt.emptyMap();
        }
        return (Map) objM13175constructorimpl;
    }

    public final void clearAll() {
        Object objM13175constructorimpl;
        SQLiteDatabase d = this.db;
        if (d == null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            VoiceCorrectionDb voiceCorrectionDb = this;
            d.beginTransaction();
            try {
                d.execSQL("DELETE FROM confusion_dictionary");
                d.execSQL("DELETE FROM typed_vocabulary");
                d.execSQL("DELETE FROM correction_events");
                d.execSQL("DELETE FROM correction_meta");
                d.setTransactionSuccessful();
                d.endTransaction();
                Cursor it = d.rawQuery("PRAGMA incremental_vacuum(1000)", null);
                try {
                    it.moveToFirst();
                    CloseableKt.closeFinally(it, null);
                    objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf(Log.i(TAG, "[Privacy] all correction learning data cleared")));
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(it, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                d.endTransaction();
                throw th3;
            }
        } catch (Throwable th4) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th4));
        }
        Throwable it2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it2 != null) {
            Log.e(TAG, "clearAll failed", it2);
        }
    }

    private final SQLiteDatabase openOrRebuild(File file) {
        SQLiteDatabase it = openAndPrepare(file);
        if (it != null) {
            return it;
        }
        Log.e(TAG, "[DBHealth] open failed — rebuilding empty (size=" + file.length() + ")");
        try {
            Result.Companion companion = Result.INSTANCE;
            VoiceCorrectionDb voiceCorrectionDb = this;
            file.delete();
            new File(file.getPath() + "-wal").delete();
            Result.m13175constructorimpl(Boolean.valueOf(new File(file.getPath() + "-shm").delete()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        SQLiteDatabase it2 = openAndPrepare(file);
        if (it2 == null) {
            Log.e(TAG, "[DBHealth] rebuild failed — correction disabled");
        }
        return it2;
    }

    private final SQLiteDatabase openAndPrepare(File file) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            SQLiteDatabase d = SQLiteDatabase.openOrCreateDatabase(file, (SQLiteDatabase.CursorFactory) null);
            Cursor it = d.rawQuery("PRAGMA auto_vacuum = INCREMENTAL", null);
            try {
                it.moveToFirst();
                CloseableKt.closeFinally(it, null);
                Cursor it2 = d.rawQuery("PRAGMA journal_mode = WAL", null);
                try {
                    it2.moveToFirst();
                    CloseableKt.closeFinally(it2, null);
                    d.execSQL("PRAGMA synchronous = NORMAL");
                    Intrinsics.checkNotNull(d);
                    runMigrations(d);
                    objM13175constructorimpl = Result.m13175constructorimpl(d);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(it2, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    CloseableKt.closeFinally(it, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th5));
        }
        Throwable it3 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it3 != null) {
            Log.e(TAG, "[DBHealth] openAndPrepare failed", it3);
        }
        return (SQLiteDatabase) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    private final void runMigrations(SQLiteDatabase d) {
        Cursor cursorRawQuery = d.rawQuery("PRAGMA user_version", null);
        try {
            Cursor it = cursorRawQuery;
            int i = it.moveToFirst() ? it.getInt(0) : 0;
            CloseableKt.closeFinally(cursorRawQuery, null);
            int current = i;
            int patched = ensureIdempotentColumns(d);
            if (current >= 1) {
                if (patched > 0) {
                    Log.i(TAG, "[Migration] at v" + current + ", columns patched=" + patched);
                    return;
                }
                return;
            }
            d.beginTransaction();
            if (current < 1) {
                try {
                    d.execSQL("CREATE TABLE IF NOT EXISTS confusion_dictionary (\n    id                      TEXT PRIMARY KEY,\n    original_phonetic_key   TEXT NOT NULL,\n    original_variants       TEXT NOT NULL,\n    corrected_term          TEXT NOT NULL,\n    locale                  TEXT NOT NULL,\n    frequency               INTEGER NOT NULL DEFAULT 1,\n    negative_feedback_count INTEGER NOT NULL DEFAULT 0,\n    confidence              REAL NOT NULL DEFAULT 0.5,\n    context_before_sample   TEXT,\n    asr_provider            TEXT NOT NULL DEFAULT '',\n    source                  TEXT NOT NULL DEFAULT 'voice',\n    last_seen               REAL NOT NULL,\n    archived_at             REAL DEFAULT NULL,\n    device_id               TEXT,\n    last_synced_at          REAL\n)");
                    d.execSQL("CREATE INDEX IF NOT EXISTS idx_confusion_phonetic ON confusion_dictionary(original_phonetic_key)");
                    d.execSQL("CREATE INDEX IF NOT EXISTS idx_confusion_locale ON confusion_dictionary(locale)");
                    d.execSQL("CREATE INDEX IF NOT EXISTS idx_confusion_confidence ON confusion_dictionary(confidence DESC)");
                    d.execSQL("CREATE TABLE IF NOT EXISTS typed_vocabulary (\n    id              TEXT PRIMARY KEY,\n    term            TEXT NOT NULL,\n    phonetic_key    TEXT NOT NULL,\n    locale          TEXT NOT NULL,\n    pos_tag         TEXT,\n    frequency       INTEGER NOT NULL DEFAULT 1,\n    distinct_days   INTEGER NOT NULL DEFAULT 1,\n    last_day        TEXT,\n    background_rank INTEGER,\n    last_seen       REAL NOT NULL,\n    source          TEXT NOT NULL DEFAULT 'typed',\n    archived_at     REAL DEFAULT NULL\n)");
                    d.execSQL("CREATE INDEX IF NOT EXISTS idx_vocab_phonetic ON typed_vocabulary(phonetic_key)");
                    d.execSQL("CREATE TABLE IF NOT EXISTS correction_meta (key TEXT PRIMARY KEY, value TEXT NOT NULL)");
                    d.execSQL("CREATE TABLE IF NOT EXISTS correction_events (\n    id             TEXT PRIMARY KEY,\n    created_at     REAL NOT NULL,\n    original       TEXT NOT NULL,\n    corrected      TEXT NOT NULL,\n    outcome        TEXT NOT NULL,\n    source_summary TEXT\n)");
                    d.execSQL("CREATE INDEX IF NOT EXISTS idx_events_created ON correction_events(created_at DESC)");
                } catch (Throwable th) {
                    d.endTransaction();
                    throw th;
                }
            }
            d.execSQL("PRAGMA user_version = 1");
            d.setTransactionSuccessful();
            d.endTransaction();
            Log.i(TAG, "[Migration] schema " + current + " → 1");
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                CloseableKt.closeFinally(cursorRawQuery, th2);
                throw th3;
            }
        }
    }

    private final int ensureIdempotentColumns(SQLiteDatabase d) {
        Ref.IntRef added = new Ref.IntRef();
        ensureIdempotentColumns$ensure(this, d, added, "confusion_dictionary", "archived_at", "archived_at REAL DEFAULT NULL");
        ensureIdempotentColumns$ensure(this, d, added, "confusion_dictionary", "source", "source TEXT NOT NULL DEFAULT 'voice'");
        ensureIdempotentColumns$ensure(this, d, added, "typed_vocabulary", "archived_at", "archived_at REAL DEFAULT NULL");
        ensureIdempotentColumns$ensure(this, d, added, "typed_vocabulary", "last_day", "last_day TEXT");
        return added.element;
    }

    private static final Set<String> ensureIdempotentColumns$columns(VoiceCorrectionDb this$0, SQLiteDatabase $d, String table) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Cursor cursorRawQuery = $d.rawQuery("PRAGMA table_info(" + table + ")", null);
            try {
                Cursor c = cursorRawQuery;
                Set s = new LinkedHashSet();
                while (c.moveToNext()) {
                    String string = c.getString(1);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    s.add(string);
                }
                CloseableKt.closeFinally(cursorRawQuery, null);
                objM13175constructorimpl = Result.m13175constructorimpl(s);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursorRawQuery, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
        }
        if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
            objM13175constructorimpl = SetsKt.emptySet();
        }
        return (Set) objM13175constructorimpl;
    }

    private static final void ensureIdempotentColumns$ensure(VoiceCorrectionDb this$0, SQLiteDatabase $d, Ref.IntRef added, String table, String column, String ddl) {
        Object objM13175constructorimpl;
        Set<String> setEnsureIdempotentColumns$columns = ensureIdempotentColumns$columns(this$0, $d, table);
        if (setEnsureIdempotentColumns$columns.isEmpty() || setEnsureIdempotentColumns$columns.contains(column)) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            $d.execSQL("ALTER TABLE " + table + " ADD COLUMN " + ddl);
            added.element++;
            objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf(Log.i(TAG, "[Migration] schema repair: added " + table + "." + column)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            Log.e(TAG, "column repair failed for " + table + "." + column, it);
        }
    }

    /* JADX INFO: compiled from: VoiceCorrectionDb.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007J\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0010J\u001b\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u00162\u0006\u0010\u0017\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0018J\u001b\u0010\u0019\u001a\u00020\u00052\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u0016H\u0000¢\u0006\u0002\b\u001bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/speech/correction/VoiceCorrectionDb$Companion;", "", "<init>", "()V", "TAG", "", "SCHEMA_VERSION", "", "SOURCE_VOICE", "SOURCE_TEXT", "instance", "Lcom/openminis/app/speech/correction/VoiceCorrectionDb;", "getInstance", "context", "Landroid/content/Context;", "confidence", "", "frequency", "negative", "dayKey", "epochSeconds", "decodeVariants", "", "json", "decodeVariants$app_githubDebug", "encodeVariants", "variants", "encodeVariants$app_githubDebug", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final VoiceCorrectionDb getInstance(Context context) {
            VoiceCorrectionDb it;
            Object objM13175constructorimpl;
            Intrinsics.checkNotNullParameter(context, "context");
            VoiceCorrectionDb it2 = VoiceCorrectionDb.instance;
            if (it2 != null) {
                return it2;
            }
            synchronized (this) {
                it = VoiceCorrectionDb.instance;
                if (it == null) {
                    Companion companion = VoiceCorrectionDb.INSTANCE;
                    DefaultConstructorMarker defaultConstructorMarker = null;
                    try {
                        Result.Companion companion2 = Result.INSTANCE;
                        File file = new File(context.getApplicationContext().getFilesDir(), "voice-correction.db");
                        VoiceCorrectionDb it3 = new VoiceCorrectionDb(file, defaultConstructorMarker);
                        if (!(it3.db != null)) {
                            it3 = null;
                        }
                        objM13175constructorimpl = Result.m13175constructorimpl(it3);
                    } catch (Throwable th) {
                        Result.Companion companion3 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = null;
                    }
                    it = (VoiceCorrectionDb) objM13175constructorimpl;
                    if (it != null) {
                        Companion companion4 = VoiceCorrectionDb.INSTANCE;
                        VoiceCorrectionDb.instance = it;
                    } else {
                        it = null;
                    }
                }
            }
            return it;
        }

        public final double confidence(int frequency, int negative) {
            double f = Math.max(frequency, 0);
            double n = Math.max(negative, 0);
            double denominator = (2.0d * n) + f;
            if (denominator <= 0.0d) {
                return 0.5d;
            }
            return f / denominator;
        }

        public final String dayKey(double epochSeconds) {
            Calendar cal = Calendar.getInstance();
            cal.setTimeInMillis((long) (((double) 1000) * epochSeconds));
            String str = String.format("%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(cal.get(1)), Integer.valueOf(cal.get(2) + 1), Integer.valueOf(cal.get(5))}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        public final List<String> decodeVariants$app_githubDebug(String json) {
            Object objM13175constructorimpl;
            Intrinsics.checkNotNullParameter(json, "json");
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                JSONArray arr = new JSONArray(json);
                Iterable $this$map$iv = RangesKt.until(0, arr.length());
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                Iterator<Integer> it = $this$map$iv.iterator();
                while (it.hasNext()) {
                    int item$iv$iv = ((IntIterator) it).nextInt();
                    destination$iv$iv.add(arr.getString(item$iv$iv));
                }
                objM13175constructorimpl = Result.m13175constructorimpl((List) destination$iv$iv);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
                objM13175constructorimpl = CollectionsKt.emptyList();
            }
            return (List) objM13175constructorimpl;
        }

        public final String encodeVariants$app_githubDebug(List<String> variants) {
            Intrinsics.checkNotNullParameter(variants, "variants");
            JSONArray $this$encodeVariants_u24lambda_u249 = new JSONArray();
            List<String> $this$forEach$iv = variants;
            for (Object element$iv : $this$forEach$iv) {
                String it = (String) element$iv;
                $this$encodeVariants_u24lambda_u249.put(it);
            }
            String string = $this$encodeVariants_u24lambda_u249.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
    }
}
