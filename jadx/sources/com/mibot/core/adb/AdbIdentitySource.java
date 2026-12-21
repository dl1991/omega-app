package com.mibot.core.adb;

import androidx.autofill.HintConstants;
import com.mibot.cap.web.BlobChunks;
import com.mibot.core.observation.ObservationKt;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AdbIdentity.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0017\u001a\u00020\u000eJ\u0006\u0010\u0018\u001a\u00020\u000eJ\u0006\u0010\u0019\u001a\u00020\nJ\b\u0010\u001a\u001a\u00020\u000eH\u0002J\b\u0010\u001b\u001a\u00020\u000eH\u0002J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0010@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u0014\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001f"}, d2 = {"Lcom/mibot/core/adb/AdbIdentitySource;", "", "store", "Lcom/mibot/core/adb/AdbKeyStore;", HintConstants.AUTOFILL_HINT_NAME, "Lkotlin/Function0;", "", "log", "Lkotlin/Function2;", "", "", "<init>", "(Lcom/mibot/core/adb/AdbKeyStore;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V", "cached", "Lcom/mibot/core/adb/AdbIdentity;", "value", "Lcom/mibot/core/adb/AdbKeyState;", "state", "getState", "()Lcom/mibot/core/adb/AdbKeyState;", "problem", "getProblem", "()Ljava/lang/String;", "forConnect", "forPairing", "forget", "load", "create", BlobChunks.UNREADABLE, "Lcom/mibot/core/adb/AdbKeyUnreadableException;", "e", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdbIdentitySource {
    private AdbIdentity cached;
    private final Function2<String, Throwable, Unit> log;
    private final Function0<String> name;
    private volatile String problem;
    private volatile AdbKeyState state;
    private final AdbKeyStore store;

    /* JADX WARN: Multi-variable type inference failed */
    public AdbIdentitySource(AdbKeyStore store, Function0<String> name, Function2<? super String, ? super Throwable, Unit> log) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(log, "log");
        this.store = store;
        this.name = name;
        this.log = log;
        this.state = AdbKeyState.NotLoaded;
    }

    public /* synthetic */ AdbIdentitySource(AdbKeyStore adbKeyStore, Function0 function0, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(adbKeyStore, function0, (i & 4) != 0 ? new Function2() { // from class: com.mibot.core.adb.AdbIdentitySource$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AdbIdentitySource._init_$lambda$0((String) obj, (Throwable) obj2);
            }
        } : function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(String str, Throwable th) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return Unit.INSTANCE;
    }

    public final AdbKeyState getState() {
        return this.state;
    }

    public final String getProblem() {
        return this.problem;
    }

    public final synchronized AdbIdentity forConnect() {
        AdbIdentity adbIdentityLoad;
        adbIdentityLoad = this.cached;
        if (adbIdentityLoad == null) {
            adbIdentityLoad = load();
        }
        return adbIdentityLoad;
    }

    public final synchronized AdbIdentity forPairing() throws NoSuchAlgorithmException, InvalidAlgorithmParameterException {
        AdbIdentity adbIdentityCreate;
        adbIdentityCreate = this.cached;
        if (adbIdentityCreate == null) {
            try {
                adbIdentityCreate = load();
            } catch (AdbKeyUnreadableException e) {
                this.log.invoke("replacing the unreadable adb key for a new pairing", e);
                this.store.clear();
                adbIdentityCreate = create();
            }
        }
        return adbIdentityCreate;
    }

    public final synchronized void forget() {
        this.cached = null;
        this.store.clear();
        this.state = AdbKeyState.NotLoaded;
        this.problem = null;
    }

    private final AdbIdentity load() throws InvalidKeySpecException, NoSuchAlgorithmException, AdbKeyUnreadableException {
        try {
            byte[] bytes = this.store.read();
            if (bytes == null) {
                return create();
            }
            try {
                AdbIdentity id = AdbIdentity.INSTANCE.fromPkcs8(bytes, this.name.invoke());
                this.state = AdbKeyState.Loaded;
                this.problem = null;
                this.cached = id;
                return id;
            } catch (AdbKeyUnreadableException e) {
                throw unreadable(e);
            }
        } catch (AdbKeyUnreadableException e2) {
            throw unreadable(e2);
        }
    }

    private final AdbIdentity create() throws NoSuchAlgorithmException, InvalidAlgorithmParameterException {
        AdbIdentity id = AdbIdentity.INSTANCE.generate(this.name.invoke());
        AdbKeyStore adbKeyStore = this.store;
        byte[] encoded = id.getKeyPair().getPrivate().getEncoded();
        Intrinsics.checkNotNullExpressionValue(encoded, "getEncoded(...)");
        adbKeyStore.write(encoded);
        this.state = AdbKeyState.Created;
        this.problem = null;
        this.cached = id;
        return id;
    }

    private final AdbKeyUnreadableException unreadable(AdbKeyUnreadableException e) {
        this.state = AdbKeyState.Unreadable;
        this.problem = StringsKt.take(SequencesKt.joinToString$default(SequencesKt.generateSequence(e, (Function1<? super AdbKeyUnreadableException, ? extends AdbKeyUnreadableException>) new Function1() { // from class: com.mibot.core.adb.AdbIdentitySource$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AdbIdentitySource.unreadable$lambda$3((Throwable) obj);
            }
        }), " <- ", null, null, 0, null, new Function1() { // from class: com.mibot.core.adb.AdbIdentitySource$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AdbIdentitySource.unreadable$lambda$4((Throwable) obj);
            }
        }, 30, null), 200);
        this.log.invoke("stored adb key is unreadable; pair again to replace it", e);
        return e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable unreadable$lambda$3(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getCause();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence unreadable$lambda$4(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String message = it.getMessage();
        if (message == null) {
            message = it.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(message, "getSimpleName(...)");
        }
        return message;
    }
}
