package com.openminis.app.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKey;
import com.mibot.settings.AesGcmKeyCipher;
import java.io.File;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.KeyStore;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: EncryptedPrefsFactory.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002 !B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005J#\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u0012H\u0000¢\u0006\u0002\b\u0013J\r\u0010\u0014\u001a\u00020\u0015H\u0000¢\u0006\u0002\b\u0016J\u001d\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u001aJ\u001d\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\nH\u0000¢\u0006\u0002\b\u001fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\tj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/openminis/app/util/EncryptedPrefsFactory;", "", "<init>", "()V", "TAG", "", "FALLBACK_SUFFIX", "lock", "cache", "Ljava/util/HashMap;", "Landroid/content/SharedPreferences;", "Lkotlin/collections/HashMap;", "safeCreate", "context", "Landroid/content/Context;", "fileName", "cached", "create", "Lkotlin/Function0;", "cached$app_githubDebug", "resetCacheForTest", "", "resetCacheForTest$app_githubDebug", AbstractCircuitBreaker.PROPERTY_NAME, "ops", "Lcom/openminis/app/util/EncryptedPrefsFactory$Ops;", "open$app_githubDebug", "moveEntries", "", "plain", "into", "moveEntries$app_githubDebug", "Ops", "AndroidOps", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EncryptedPrefsFactory {
    public static final String FALLBACK_SUFFIX = "_plain_fallback";
    private static final String TAG = "EncryptedPrefsFactory";
    public static final EncryptedPrefsFactory INSTANCE = new EncryptedPrefsFactory();
    private static final Object lock = new Object();
    private static final HashMap<String, SharedPreferences> cache = new HashMap<>();
    public static final int $stable = 8;

    private EncryptedPrefsFactory() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedPreferences safeCreate$lambda$0(Context $context, String $fileName) {
        EncryptedPrefsFactory encryptedPrefsFactory = INSTANCE;
        Context applicationContext = $context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return encryptedPrefsFactory.open$app_githubDebug(new AndroidOps(applicationContext), $fileName);
    }

    public final SharedPreferences safeCreate(final Context context, final String fileName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return cached$app_githubDebug(fileName, new Function0() { // from class: com.openminis.app.util.EncryptedPrefsFactory$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EncryptedPrefsFactory.safeCreate$lambda$0(context, fileName);
            }
        });
    }

    public final SharedPreferences cached$app_githubDebug(String fileName, Function0<? extends SharedPreferences> create) {
        SharedPreferences sharedPreferencesInvoke;
        SharedPreferences sharedPreferences;
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(create, "create");
        synchronized (lock) {
            Map $this$getOrPut$iv = cache;
            SharedPreferences sharedPreferences2 = $this$getOrPut$iv.get(fileName);
            if (sharedPreferences2 == null) {
                sharedPreferencesInvoke = create.invoke();
                $this$getOrPut$iv.put(fileName, sharedPreferencesInvoke);
            } else {
                sharedPreferencesInvoke = sharedPreferences2;
            }
            sharedPreferences = sharedPreferencesInvoke;
        }
        return sharedPreferences;
    }

    public final void resetCacheForTest$app_githubDebug() {
        synchronized (lock) {
            cache.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: EncryptedPrefsFactory.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\n\u001a\u00020\tH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\f\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0003H&J$\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013H&¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/util/EncryptedPrefsFactory$Ops;", "", "build", "Landroid/content/SharedPreferences;", "fileName", "", "masterKeyWorks", "", "discardStore", "", "deleteMasterKey", "plainFallback", "adoptFallback", "into", "log", "priority", "", NotificationCompat.CATEGORY_MESSAGE, "t", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Ops {
        void adoptFallback(String fileName, SharedPreferences into);

        SharedPreferences build(String fileName);

        void deleteMasterKey();

        void discardStore(String fileName);

        void log(int priority, String msg, Throwable t);

        boolean masterKeyWorks();

        SharedPreferences plainFallback(String fileName);

        /* JADX INFO: compiled from: EncryptedPrefsFactory.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class DefaultImpls {
            public static /* synthetic */ void log$default(Ops ops, int i, String str, Throwable th, int i2, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
                }
                if ((i2 & 4) != 0) {
                    th = null;
                }
                ops.log(i, str, th);
            }
        }
    }

    private static final SharedPreferences open$attempt(Ops $ops, String $fileName, String label, int priority) {
        try {
            return $ops.build($fileName);
        } catch (Throwable t) {
            $ops.log(priority, label + "(" + $fileName + ") failed: " + t.getClass().getSimpleName() + ": " + t.getMessage(), t);
            return null;
        }
    }

    static /* synthetic */ SharedPreferences open$attempt$default(Ops ops, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 5;
        }
        return open$attempt(ops, str, str2, i);
    }

    private static final SharedPreferences open$ready(Ops $ops, String $fileName, SharedPreferences p) {
        $ops.adoptFallback($fileName, p);
        return p;
    }

    public final SharedPreferences open$app_githubDebug(Ops ops, String fileName) {
        Intrinsics.checkNotNullParameter(ops, "ops");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        SharedPreferences it = open$attempt$default(ops, fileName, "first create", 0, 8, null);
        if (it != null) {
            return open$ready(ops, fileName, it);
        }
        SharedPreferences it2 = open$attempt$default(ops, fileName, "retry create", 0, 8, null);
        if (it2 != null) {
            return open$ready(ops, fileName, it2);
        }
        if (ops.masterKeyWorks()) {
            Ops.DefaultImpls.log$default(ops, 5, "master key OK - discarding only " + fileName + " (its keyset was wrapped by another key)", null, 4, null);
            ops.discardStore(fileName);
        } else {
            Ops.DefaultImpls.log$default(ops, 6, "master key unusable - recreating it; discarding " + fileName, null, 4, null);
            ops.deleteMasterKey();
            ops.discardStore(fileName);
        }
        SharedPreferences it3 = open$attempt(ops, fileName, "rebuild", 6);
        if (it3 != null) {
            return open$ready(ops, fileName, it3);
        }
        Ops.DefaultImpls.log$default(ops, 5, "falling back to plain SharedPreferences for " + fileName + " - credentials lost", null, 4, null);
        return ops.plainFallback(fileName);
    }

    public final int moveEntries$app_githubDebug(SharedPreferences plain, SharedPreferences into) {
        Intrinsics.checkNotNullParameter(plain, "plain");
        Intrinsics.checkNotNullParameter(into, "into");
        Map<String, ?> all = plain.getAll();
        if (all.isEmpty()) {
            return 0;
        }
        SharedPreferences.Editor ed = into.edit();
        Intrinsics.checkNotNull(all);
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String k = entry.getKey();
            Object v = entry.getValue();
            if (v instanceof String) {
                ed.putString(k, (String) v);
            } else if (v instanceof Boolean) {
                ed.putBoolean(k, ((Boolean) v).booleanValue());
            } else if (v instanceof Integer) {
                ed.putInt(k, ((Number) v).intValue());
            } else if (v instanceof Long) {
                ed.putLong(k, ((Number) v).longValue());
            } else if (v instanceof Float) {
                ed.putFloat(k, ((Number) v).floatValue());
            } else if (v instanceof Set) {
                Intrinsics.checkNotNull(v, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                ed.putStringSet(k, (Set) v);
            }
        }
        if (!ed.commit()) {
            return 0;
        }
        plain.edit().clear().commit();
        return all.size();
    }

    /* JADX INFO: compiled from: EncryptedPrefsFactory.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0007H\u0016J\"\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/util/EncryptedPrefsFactory$AndroidOps;", "Lcom/openminis/app/util/EncryptedPrefsFactory$Ops;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "build", "Landroid/content/SharedPreferences;", "fileName", "", "masterKeyWorks", "", "roundTrip", "discardStore", "", "deleteMasterKey", "plainFallback", "adoptFallback", "into", "log", "priority", "", NotificationCompat.CATEGORY_MESSAGE, "t", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class AndroidOps implements Ops {
        private final Context context;

        public AndroidOps(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.context = context;
        }

        @Override // com.openminis.app.util.EncryptedPrefsFactory.Ops
        public SharedPreferences build(String fileName) throws GeneralSecurityException, IOException {
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            MasterKey masterKey = new MasterKey.Builder(this.context, MasterKey.DEFAULT_MASTER_KEY_ALIAS).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build();
            Intrinsics.checkNotNullExpressionValue(masterKey, "build(...)");
            SharedPreferences sharedPreferencesCreate = EncryptedSharedPreferences.create(this.context, fileName, masterKey, EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
            Intrinsics.checkNotNullExpressionValue(sharedPreferencesCreate, "create(...)");
            return sharedPreferencesCreate;
        }

        @Override // com.openminis.app.util.EncryptedPrefsFactory.Ops
        public boolean masterKeyWorks() {
            Iterable $this$any$iv = new IntRange(1, 2);
            if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                return false;
            }
            Iterator it = $this$any$iv.iterator();
            while (it.hasNext()) {
                ((IntIterator) it).nextInt();
                if (roundTrip()) {
                    return true;
                }
            }
            return false;
        }

        private final boolean roundTrip() {
            Object objM13175constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                AndroidOps androidOps = this;
                KeyStore ks = KeyStore.getInstance("AndroidKeyStore");
                ks.load(null);
                Key key = ks.getKey(MasterKey.DEFAULT_MASTER_KEY_ALIAS, null);
                SecretKey secretKey = key instanceof SecretKey ? (SecretKey) key : null;
                boolean zEquals = true;
                if (secretKey != null) {
                    SecretKey key2 = secretKey;
                    byte[] probe = "minis-keystore-probe".getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(probe, "getBytes(...)");
                    Cipher $this$roundTrip_u24lambda_u244_u24lambda_u242 = Cipher.getInstance(AesGcmKeyCipher.TRANSFORMATION);
                    $this$roundTrip_u24lambda_u244_u24lambda_u242.init(1, key2);
                    byte[] sealed = $this$roundTrip_u24lambda_u244_u24lambda_u242.doFinal(probe);
                    Cipher dec = Cipher.getInstance(AesGcmKeyCipher.TRANSFORMATION);
                    dec.init(2, key2, new GCMParameterSpec(128, $this$roundTrip_u24lambda_u244_u24lambda_u242.getIV()));
                    zEquals = Arrays.equals(dec.doFinal(sealed), probe);
                }
                objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(zEquals));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
            if (it != null) {
                Ops.DefaultImpls.log$default(this, 5, "master key probe failed: " + it.getClass().getSimpleName() + ": " + it.getMessage(), null, 4, null);
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = false;
            }
            return ((Boolean) objM13175constructorimpl).booleanValue();
        }

        @Override // com.openminis.app.util.EncryptedPrefsFactory.Ops
        public void discardStore(String fileName) {
            Object objM13175constructorimpl;
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            try {
                Result.Companion companion = Result.INSTANCE;
                AndroidOps $this$discardStore_u24lambda_u246 = this;
                objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf($this$discardStore_u24lambda_u246.context.deleteSharedPreferences(fileName)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
            if (it != null) {
                Ops.DefaultImpls.log$default(this, 5, "discard " + fileName + " failed: " + it.getMessage(), null, 4, null);
            }
        }

        @Override // com.openminis.app.util.EncryptedPrefsFactory.Ops
        public void deleteMasterKey() {
            Object objM13175constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                AndroidOps androidOps = this;
                KeyStore ks = KeyStore.getInstance("AndroidKeyStore");
                ks.load(null);
                if (ks.containsAlias(MasterKey.DEFAULT_MASTER_KEY_ALIAS)) {
                    ks.deleteEntry(MasterKey.DEFAULT_MASTER_KEY_ALIAS);
                }
                objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
            if (it != null) {
                Ops.DefaultImpls.log$default(this, 5, "delete master key failed: " + it.getMessage(), null, 4, null);
            }
        }

        @Override // com.openminis.app.util.EncryptedPrefsFactory.Ops
        public SharedPreferences plainFallback(String fileName) {
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            SharedPreferences sharedPreferences = this.context.getSharedPreferences(fileName + EncryptedPrefsFactory.FALLBACK_SUFFIX, 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            return sharedPreferences;
        }

        @Override // com.openminis.app.util.EncryptedPrefsFactory.Ops
        public void adoptFallback(String fileName, SharedPreferences into) {
            Object objM13175constructorimpl;
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            Intrinsics.checkNotNullParameter(into, "into");
            try {
                Result.Companion companion = Result.INSTANCE;
                AndroidOps $this$adoptFallback_u24lambda_u2411 = this;
                String name = fileName + EncryptedPrefsFactory.FALLBACK_SUFFIX;
                File dir = new File($this$adoptFallback_u24lambda_u2411.context.getApplicationInfo().dataDir, "shared_prefs");
                if (!new File(dir, name + ".xml").exists()) {
                    return;
                }
                SharedPreferences plain = $this$adoptFallback_u24lambda_u2411.context.getSharedPreferences(name, 0);
                EncryptedPrefsFactory encryptedPrefsFactory = EncryptedPrefsFactory.INSTANCE;
                Intrinsics.checkNotNull(plain);
                int moved = encryptedPrefsFactory.moveEntries$app_githubDebug(plain, into);
                if (plain.getAll().isEmpty()) {
                    $this$adoptFallback_u24lambda_u2411.context.deleteSharedPreferences(name);
                }
                Ops.DefaultImpls.log$default($this$adoptFallback_u24lambda_u2411, 4, "moved " + moved + " entr(ies) from " + name + " back into encrypted " + fileName, null, 4, null);
                objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
            if (it != null) {
                Ops.DefaultImpls.log$default(this, 5, "adopt fallback for " + fileName + " failed: " + it.getMessage(), null, 4, null);
            }
        }

        @Override // com.openminis.app.util.EncryptedPrefsFactory.Ops
        public void log(int priority, String msg, Throwable t) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (t != null && priority >= 6) {
                Log.println(priority, EncryptedPrefsFactory.TAG, msg + StringUtils.LF + Log.getStackTraceString(t));
            } else {
                Log.println(priority, EncryptedPrefsFactory.TAG, msg);
            }
        }
    }
}
