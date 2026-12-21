package com.openminis.app.backup.remote;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.autofill.HintConstants;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.cap.web.WebScreen;
import com.mibot.core.uistate.UiStates;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.util.EncryptedPrefsFactory;
import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: RcloneRemoteStore.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 G2\u00020\u0001:\u0004DEFGB%\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\tJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001c\u001a\u00020\u001dJ\u001e\u0010 \u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u001dJF\u0010$\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020\u001d2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d0'2\b\u0010(\u001a\u0004\u0018\u00010\u001d2\u0006\u0010)\u001a\u00020\u001d2\b\b\u0002\u0010*\u001a\u00020+J\u000e\u0010,\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0016\u0010-\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020+J\u0097\u0001\u0010/\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u001d2\u0016\b\u0002\u00102\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0018\u00010'2\b\b\u0002\u0010(\u001a\u0002032\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+2<\b\u0002\u00104\u001a6\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b6\u0012\b\b\u001c\u0012\u0004\b\b(7\u0012\u0015\u0012\u0013\u0018\u00010\u001d¢\u0006\f\b6\u0012\b\b\u001c\u0012\u0004\b\b((\u0012\u0004\u0012\u00020!\u0018\u000105¢\u0006\u0002\u00108J\u0018\u00109\u001a\u00020!2\u0006\u00100\u001a\u00020\u001d2\u0006\u0010:\u001a\u00020+H\u0002J\u000e\u0010;\u001a\u00020+2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0018\u0010<\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\u001dH\u0002J\u0012\u0010=\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010>\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020\u001dH\u0002J\u0006\u0010?\u001a\u00020!J\u0018\u0010@\u001a\u00020!2\u0006\u00107\u001a\u00020\u00152\b\u0010(\u001a\u0004\u0018\u00010\u001dJ\u000e\u0010A\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0012\u0010B\u001a\u0004\u0018\u00010\u001d2\u0006\u0010C\u001a\u00020\u001dH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\n\u001a\n \u000b*\u0004\u0018\u00010\u00050\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\rR0\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0018¨\u0006H"}, d2 = {"Lcom/openminis/app/backup/remote/RcloneRemoteStore;", "", "context", "Landroid/content/Context;", "prefsOverride", "Landroid/content/SharedPreferences;", "secretsOverride", "<init>", "(Landroid/content/Context;Landroid/content/SharedPreferences;Landroid/content/SharedPreferences;)V", "(Landroid/content/Context;)V", "prefs", "kotlin.jvm.PlatformType", "getPrefs", "()Landroid/content/SharedPreferences;", "prefs$delegate", "Lkotlin/Lazy;", "secrets", "getSecrets", "secrets$delegate", "value", "", "Lcom/openminis/app/backup/remote/RcloneRemoteStore$Remote;", RcloneRemoteStore.KEY_REMOTES, "getRemotes", "()Ljava/util/List;", "setRemotes", "(Ljava/util/List;)V", "remote", HintConstants.AUTOFILL_HINT_NAME, "", "enabledRemotes", "getEnabledRemotes", "addLocalFolder", "", RcloneRemoteStore.PARAM_TREE_URI, "displayPath", "add", "backend", "params", "", "secret", "path", "allowInsecureTLS", "", "remove", "setEnabled", "on", "update", "newName", "newPath", "newParams", "Lcom/openminis/app/backup/remote/RcloneRemoteStore$SecretEdit;", "verify", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "candidate", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/openminis/app/backup/remote/RcloneRemoteStore$SecretEdit;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function2;)Lcom/openminis/app/backup/remote/RcloneRemoteStore$Remote;", "validateRename", ImagesContract.LOCAL, "hasSecret", "storeSecret", "loadSecret", "secretKey", "syncToRclone", "probeConnection", "dropRcloneSection", "obscureViaRclone", "clear", "Remote", "StoreException", "SecretEdit", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RcloneRemoteStore {
    public static final String BACKEND_LOCAL = "local-folder";
    private static final String KEY_REMOTES = "remotes";
    public static final String PARAM_TREE_URI = "treeUri";
    private static final String PREFS_NAME = "backup_rclone_remotes";
    public static final String PROBE_SUFFIX = ".edit-probe";
    private static final String SECRETS_PREFS_NAME = "backup_rclone_secrets";
    private static final String TAG = "Rclone";
    private final Context context;

    /* JADX INFO: renamed from: prefs$delegate, reason: from kotlin metadata */
    private final Lazy prefs;

    /* JADX INFO: renamed from: secrets$delegate, reason: from kotlin metadata */
    private final Lazy secrets;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Object syncLock = new Object();
    private static final HashMap<String, String> syncedFingerprints = new HashMap<>();
    private static final Json JSON = JsonKt.Json$default(null, new Function1() { // from class: com.openminis.app.backup.remote.RcloneRemoteStore$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return RcloneRemoteStore.JSON$lambda$30((JsonBuilder) obj);
        }
    }, 1, null);
    private static final KSerializer<List<Remote>> REMOTE_LIST = BuiltinSerializersKt.ListSerializer(Remote.INSTANCE.serializer());

    public RcloneRemoteStore(Context context, final SharedPreferences prefsOverride, final SharedPreferences secretsOverride) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.prefs = LazyKt.lazy(new Function0() { // from class: com.openminis.app.backup.remote.RcloneRemoteStore$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RcloneRemoteStore.prefs_delegate$lambda$0(prefsOverride, this);
            }
        });
        this.secrets = LazyKt.lazy(new Function0() { // from class: com.openminis.app.backup.remote.RcloneRemoteStore$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RcloneRemoteStore.secrets_delegate$lambda$1(secretsOverride, this);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RcloneRemoteStore(Context context) {
        this(context, null, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: compiled from: RcloneRemoteStore.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 :2\u00020\u0001:\u00029:BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eBg\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\r\u0010\u0013J\u000e\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u0015\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\t\u0010*\u001a\u00020\u000bHÆ\u0003J\t\u0010+\u001a\u00020\u000bHÆ\u0003J[\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001J\u0013\u0010-\u001a\u00020\u000b2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\u0010HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001J%\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u00002\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u000207H\u0001¢\u0006\u0002\b8R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\u001f\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b \u0010\u0015R\u0011\u0010#\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b$\u0010\u0015¨\u0006;"}, d2 = {"Lcom/openminis/app/backup/remote/RcloneRemoteStore$Remote;", "", HintConstants.AUTOFILL_HINT_NAME, "", "backend", "params", "", "path", "createdAt", "", "enabled", "", "allowInsecureTLS", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;JZZ)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;JZZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getName", "()Ljava/lang/String;", "getBackend", "getParams", "()Ljava/util/Map;", "getPath", "getCreatedAt", "()J", "getEnabled", "()Z", "getAllowInsecureTLS", "fsSpec", "getFsSpec", "join", "child", "listRoot", "getListRoot", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    public static final /* data */ class Remote {
        private final boolean allowInsecureTLS;
        private final String backend;
        private final long createdAt;
        private final boolean enabled;
        private final String name;
        private final Map<String, String> params;
        private final String path;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static final KSerializer<Object>[] $childSerializers = {null, null, new LinkedHashMapSerializer(StringSerializer.INSTANCE, StringSerializer.INSTANCE), null, null, null, null};

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Remote copy$default(Remote remote, String str, String str2, Map map, String str3, long j, boolean z, boolean z2, int i, Object obj) {
            return remote.copy((i & 1) != 0 ? remote.name : str, (i & 2) != 0 ? remote.backend : str2, (i & 4) != 0 ? remote.params : map, (i & 8) != 0 ? remote.path : str3, (i & 16) != 0 ? remote.createdAt : j, (i & 32) != 0 ? remote.enabled : z, (i & 64) != 0 ? remote.allowInsecureTLS : z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBackend() {
            return this.backend;
        }

        public final Map<String, String> component3() {
            return this.params;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getPath() {
            return this.path;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getCreatedAt() {
            return this.createdAt;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getAllowInsecureTLS() {
            return this.allowInsecureTLS;
        }

        public final Remote copy(String name, String backend, Map<String, String> params, String path, long createdAt, boolean enabled, boolean allowInsecureTLS) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(backend, "backend");
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(path, "path");
            return new Remote(name, backend, params, path, createdAt, enabled, allowInsecureTLS);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Remote)) {
                return false;
            }
            Remote remote = (Remote) other;
            return Intrinsics.areEqual(this.name, remote.name) && Intrinsics.areEqual(this.backend, remote.backend) && Intrinsics.areEqual(this.params, remote.params) && Intrinsics.areEqual(this.path, remote.path) && this.createdAt == remote.createdAt && this.enabled == remote.enabled && this.allowInsecureTLS == remote.allowInsecureTLS;
        }

        public int hashCode() {
            return (((((((((((this.name.hashCode() * 31) + this.backend.hashCode()) * 31) + this.params.hashCode()) * 31) + this.path.hashCode()) * 31) + Long.hashCode(this.createdAt)) * 31) + Boolean.hashCode(this.enabled)) * 31) + Boolean.hashCode(this.allowInsecureTLS);
        }

        public String toString() {
            return "Remote(name=" + this.name + ", backend=" + this.backend + ", params=" + this.params + ", path=" + this.path + ", createdAt=" + this.createdAt + ", enabled=" + this.enabled + ", allowInsecureTLS=" + this.allowInsecureTLS + ")";
        }

        /* JADX INFO: compiled from: RcloneRemoteStore.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/backup/remote/RcloneRemoteStore$Remote$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/backup/remote/RcloneRemoteStore$Remote;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Remote> serializer() {
                return RcloneRemoteStore$Remote$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Remote(int seen0, String name, String backend, Map params, String path, long createdAt, boolean enabled, boolean allowInsecureTLS, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (seen0 & 3)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 3, RcloneRemoteStore$Remote$$serializer.INSTANCE.getDescriptor());
            }
            this.name = name;
            this.backend = backend;
            if ((seen0 & 4) == 0) {
                this.params = MapsKt.emptyMap();
            } else {
                this.params = params;
            }
            if ((seen0 & 8) == 0) {
                this.path = "";
            } else {
                this.path = path;
            }
            if ((seen0 & 16) == 0) {
                this.createdAt = 0L;
            } else {
                this.createdAt = createdAt;
            }
            if ((seen0 & 32) == 0) {
                this.enabled = true;
            } else {
                this.enabled = enabled;
            }
            if ((seen0 & 64) == 0) {
                this.allowInsecureTLS = false;
            } else {
                this.allowInsecureTLS = allowInsecureTLS;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$app_githubDebug(Remote self, CompositeEncoder output, SerialDescriptor serialDesc) {
            KSerializer<Object>[] kSerializerArr = $childSerializers;
            output.encodeStringElement(serialDesc, 0, self.name);
            output.encodeStringElement(serialDesc, 1, self.backend);
            if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.params, MapsKt.emptyMap())) {
                output.encodeSerializableElement(serialDesc, 2, kSerializerArr[2], self.params);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.path, "")) {
                output.encodeStringElement(serialDesc, 3, self.path);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 4) || self.createdAt != 0) {
                output.encodeLongElement(serialDesc, 4, self.createdAt);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 5) || !self.enabled) {
                output.encodeBooleanElement(serialDesc, 5, self.enabled);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 6) || self.allowInsecureTLS) {
                output.encodeBooleanElement(serialDesc, 6, self.allowInsecureTLS);
            }
        }

        public Remote(String name, String backend, Map<String, String> params, String path, long createdAt, boolean enabled, boolean allowInsecureTLS) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(backend, "backend");
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(path, "path");
            this.name = name;
            this.backend = backend;
            this.params = params;
            this.path = path;
            this.createdAt = createdAt;
            this.enabled = enabled;
            this.allowInsecureTLS = allowInsecureTLS;
        }

        public /* synthetic */ Remote(String str, String str2, Map map, String str3, long j, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? MapsKt.emptyMap() : map, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? 0L : j, (i & 32) != 0 ? true : z, (i & 64) != 0 ? false : z2);
        }

        public final String getName() {
            return this.name;
        }

        public final String getBackend() {
            return this.backend;
        }

        public final Map<String, String> getParams() {
            return this.params;
        }

        public final String getPath() {
            return this.path;
        }

        public final long getCreatedAt() {
            return this.createdAt;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final boolean getAllowInsecureTLS() {
            return this.allowInsecureTLS;
        }

        public final String getFsSpec() {
            return this.name + ":";
        }

        public final String join(String child) {
            Intrinsics.checkNotNullParameter(child, "child");
            if (RcloneBackendCatalog.INSTANCE.usesAbsolutePaths(this.backend)) {
                if (Intrinsics.areEqual(this.path, "/")) {
                    return "/" + child;
                }
                String base = StringsKt.removeSuffix(this.path, (CharSequence) "/");
                return base.length() == 0 ? child : base + "/" + child;
            }
            String base2 = StringsKt.trim(this.path, IOUtils.DIR_SEPARATOR_UNIX);
            return base2.length() == 0 ? child : base2 + "/" + child;
        }

        public final String getListRoot() {
            if (RcloneBackendCatalog.INSTANCE.usesAbsolutePaths(this.backend)) {
                return Intrinsics.areEqual(this.path, "/") ? "/" : StringsKt.removeSuffix(this.path, (CharSequence) "/");
            }
            return StringsKt.trim(this.path, IOUtils.DIR_SEPARATOR_UNIX);
        }
    }

    /* JADX INFO: compiled from: RcloneRemoteStore.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/backup/remote/RcloneRemoteStore$StoreException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class StoreException extends Exception {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StoreException(String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    private final SharedPreferences getPrefs() {
        return (SharedPreferences) this.prefs.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedPreferences prefs_delegate$lambda$0(SharedPreferences $prefsOverride, RcloneRemoteStore this$0) {
        return $prefsOverride == null ? this$0.context.getSharedPreferences(PREFS_NAME, 0) : $prefsOverride;
    }

    private final SharedPreferences getSecrets() {
        return (SharedPreferences) this.secrets.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedPreferences secrets_delegate$lambda$1(SharedPreferences $secretsOverride, RcloneRemoteStore this$0) {
        return $secretsOverride == null ? EncryptedPrefsFactory.INSTANCE.safeCreate(this$0.context, SECRETS_PREFS_NAME) : $secretsOverride;
    }

    public final List<Remote> getRemotes() {
        Object objM13175constructorimpl;
        List list;
        try {
            Result.Companion companion = Result.INSTANCE;
            RcloneRemoteStore $this$_get_remotes__u24lambda_u243 = this;
            String it = $this$_get_remotes__u24lambda_u243.getPrefs().getString(KEY_REMOTES, null);
            if (it == null) {
                list = null;
            } else {
                list = (List) JSON.decodeFromString(REMOTE_LIST, it);
            }
            objM13175constructorimpl = Result.m13175constructorimpl(list);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        List<Remote> list2 = (List) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
        return list2 == null ? CollectionsKt.emptyList() : list2;
    }

    private final void setRemotes(List<Remote> list) {
        getPrefs().edit().putString(KEY_REMOTES, JSON.encodeToString(REMOTE_LIST, list)).apply();
    }

    public final Remote remote(String name) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(name, "name");
        Iterable $this$firstOrNull$iv = getRemotes();
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            Remote it2 = (Remote) element$iv;
            if (Intrinsics.areEqual(it2.getName(), name)) {
                return (Remote) element$iv;
            }
        }
        element$iv = null;
        return (Remote) element$iv;
    }

    public final List<Remote> getEnabledRemotes() {
        Iterable $this$filter$iv = getRemotes();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Remote it = (Remote) element$iv$iv;
            if (it.getEnabled()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    public final void addLocalFolder(String name, String treeUri, String displayPath) {
        Remote it;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(treeUri, "treeUri");
        Intrinsics.checkNotNullParameter(displayPath, "displayPath");
        String trimmed = StringsKt.trim((CharSequence) name).toString();
        boolean z = true;
        if (trimmed.length() == 0) {
            throw new StoreException("Choose a name for this folder.");
        }
        if (remote(trimmed) != null) {
            throw new StoreException("A destination named \"" + trimmed + "\" already exists.");
        }
        Iterable $this$any$iv = getRemotes();
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it2 = $this$any$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    z = false;
                    break;
                } else {
                    Object element$iv = it2.next();
                    it = (Remote) element$iv;
                }
            } while (!(Intrinsics.areEqual(it.getBackend(), BACKEND_LOCAL) && Intrinsics.areEqual(it.getParams().get(PARAM_TREE_URI), treeUri)));
        } else {
            z = false;
        }
        if (z) {
            throw new StoreException("That folder is already a backup destination.");
        }
        setRemotes(CollectionsKt.plus((Collection<? extends Remote>) getRemotes(), new Remote(trimmed, BACKEND_LOCAL, MapsKt.mapOf(TuplesKt.to(PARAM_TREE_URI, treeUri)), displayPath, System.currentTimeMillis(), false, false, 96, (DefaultConstructorMarker) null)));
        AppLogger.INSTANCE.info(TAG, "[Rclone] local folder destination added: " + trimmed + " -> " + displayPath);
    }

    public static /* synthetic */ void add$default(RcloneRemoteStore rcloneRemoteStore, String str, String str2, Map map, String str3, String str4, boolean z, int i, Object obj) {
        boolean z2;
        if ((i & 32) == 0) {
            z2 = z;
        } else {
            z2 = false;
        }
        rcloneRemoteStore.add(str, str2, map, str3, str4, z2);
    }

    public final void add(String name, String backend, Map<String, String> params, String secret, String path, boolean allowInsecureTLS) {
        boolean z;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(backend, "backend");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(path, "path");
        String trimmed = StringsKt.trim((CharSequence) name).toString();
        boolean z2 = true;
        if (!(trimmed.length() == 0)) {
            String $this$all$iv = trimmed;
            int i = 0;
            while (true) {
                if (i >= $this$all$iv.length()) {
                    z = true;
                    break;
                }
                char element$iv = $this$all$iv.charAt(i);
                char it = (Character.isLetterOrDigit(element$iv) || element$iv == '-' || element$iv == '_') ? (char) 1 : (char) 0;
                if (it == 0) {
                    z = false;
                    break;
                }
                i++;
            }
            if (z) {
                if (remote(trimmed) != null) {
                    throw new StoreException("A destination named \"" + trimmed + "\" already exists.");
                }
                String str = secret;
                if (str != null && str.length() != 0) {
                    z2 = false;
                }
                if (!z2) {
                    storeSecret(trimmed, secret);
                }
                setRemotes(CollectionsKt.plus((Collection<? extends Remote>) getRemotes(), new Remote(trimmed, backend, (Map) params, path, System.currentTimeMillis(), false, allowInsecureTLS, 32, (DefaultConstructorMarker) null)));
                AppLogger.INSTANCE.info(TAG, "[Rclone] remote added: " + trimmed + " (" + backend + ")");
                return;
            }
        }
        throw new StoreException("Choose a name using letters, numbers, - or _.");
    }

    public final void remove(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Iterable $this$filterNot$iv = getRemotes();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterNot$iv) {
            Remote it = (Remote) element$iv$iv;
            if (!Intrinsics.areEqual(it.getName(), name)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        setRemotes((List) destination$iv$iv);
        getSecrets().edit().remove(name).apply();
        AppLogger.INSTANCE.info(TAG, "[Rclone] remote removed: " + name);
    }

    public final void setEnabled(String name, boolean on) {
        Intrinsics.checkNotNullParameter(name, "name");
        Iterable remotes = getRemotes();
        Iterable $this$none$iv = remotes;
        boolean z = true;
        if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
            for (Object element$iv : $this$none$iv) {
                if (Intrinsics.areEqual(((Remote) element$iv).getName(), name)) {
                    z = false;
                    break;
                }
            }
        }
        if (z) {
            return;
        }
        Iterable $this$map$iv = remotes;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Remote it = (Remote) item$iv$iv;
            destination$iv$iv.add(Intrinsics.areEqual(it.getName(), name) ? Remote.copy$default(it, null, null, null, null, 0L, on, false, 95, null) : it);
        }
        setRemotes((List) destination$iv$iv);
        AppLogger.INSTANCE.info(TAG, "[Rclone] remote '" + name + "' " + (on ? "enabled" : UiStates.DISABLED));
    }

    /* JADX INFO: compiled from: RcloneRemoteStore.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/backup/remote/RcloneRemoteStore$SecretEdit;", "", "Keep", "Clear", "Replace", "Lcom/openminis/app/backup/remote/RcloneRemoteStore$SecretEdit$Clear;", "Lcom/openminis/app/backup/remote/RcloneRemoteStore$SecretEdit$Keep;", "Lcom/openminis/app/backup/remote/RcloneRemoteStore$SecretEdit$Replace;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface SecretEdit {

        /* JADX INFO: compiled from: RcloneRemoteStore.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/backup/remote/RcloneRemoteStore$SecretEdit$Keep;", "Lcom/openminis/app/backup/remote/RcloneRemoteStore$SecretEdit;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Keep implements SecretEdit {
            public static final int $stable = 0;
            public static final Keep INSTANCE = new Keep();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Keep)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1189960279;
            }

            public String toString() {
                return "Keep";
            }

            private Keep() {
            }
        }

        /* JADX INFO: compiled from: RcloneRemoteStore.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/backup/remote/RcloneRemoteStore$SecretEdit$Clear;", "Lcom/openminis/app/backup/remote/RcloneRemoteStore$SecretEdit;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Clear implements SecretEdit {
            public static final int $stable = 0;
            public static final Clear INSTANCE = new Clear();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Clear)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1758757033;
            }

            public String toString() {
                return "Clear";
            }

            private Clear() {
            }
        }

        /* JADX INFO: compiled from: RcloneRemoteStore.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/backup/remote/RcloneRemoteStore$SecretEdit$Replace;", "Lcom/openminis/app/backup/remote/RcloneRemoteStore$SecretEdit;", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Replace implements SecretEdit {
            public static final int $stable = 0;
            private final String value;

            public static /* synthetic */ Replace copy$default(Replace replace, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = replace.value;
                }
                return replace.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getValue() {
                return this.value;
            }

            public final Replace copy(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                return new Replace(value);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Replace) && Intrinsics.areEqual(this.value, ((Replace) other).value);
            }

            public int hashCode() {
                return this.value.hashCode();
            }

            public String toString() {
                return "Replace(value=" + this.value + ")";
            }

            public Replace(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this.value = value;
            }

            public final String getValue() {
                return this.value;
            }
        }
    }

    public final Remote update(String name, String newName, String newPath, Map<String, String> newParams, SecretEdit secret, Boolean allowInsecureTLS, Function2<? super Remote, ? super String, Unit> verify) throws StoreException {
        boolean z;
        String it;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(secret, "secret");
        List<Remote> remotes = getRemotes();
        int index$iv = 0;
        Iterator<Remote> it2 = remotes.iterator();
        while (true) {
            if (it2.hasNext()) {
                Object item$iv = it2.next();
                if (Intrinsics.areEqual(((Remote) item$iv).getName(), name)) {
                    break;
                }
                index$iv++;
            } else {
                index$iv = -1;
                break;
            }
        }
        int $i$f$indexOfFirst = index$iv;
        if ($i$f$indexOfFirst < 0) {
            throw new StoreException("That destination no longer exists.");
        }
        Remote before = remotes.get($i$f$indexOfFirst);
        String str = null;
        if (newName != null && (it = StringsKt.trim((CharSequence) newName).toString()) != null && !Intrinsics.areEqual(it, name)) {
            str = it;
        }
        String targetName = str;
        if (targetName != null) {
            validateRename(targetName, INSTANCE.isLocalFolder(before.getBackend()));
            List<Remote> $this$any$iv = remotes;
            if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                Iterator it3 = $this$any$iv.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        Object element$iv = it3.next();
                        if (Intrinsics.areEqual(((Remote) element$iv).getName(), targetName)) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
            } else {
                z = false;
            }
            if (z) {
                throw new StoreException("A destination named \"" + targetName + "\" already exists.");
            }
        }
        Remote remoteCopy$default = targetName != null ? Remote.copy$default(before, targetName, null, null, null, 0L, false, false, 126, null) : before;
        if (newPath != null) {
            remoteCopy$default = Remote.copy$default(remoteCopy$default, null, null, null, INSTANCE.normalizedPath(before.getBackend(), newPath), 0L, false, false, 119, null);
        }
        if (newParams != null) {
            remoteCopy$default = Remote.copy$default(remoteCopy$default, null, null, INSTANCE.mergedParams(before.getParams(), newParams), null, 0L, false, false, 123, null);
        }
        if (allowInsecureTLS != null) {
            remoteCopy$default = Remote.copy$default(remoteCopy$default, null, null, null, null, 0L, false, allowInsecureTLS.booleanValue(), 63, null);
        }
        Remote remote = remoteCopy$default;
        String currentSecret = loadSecret(name);
        String nextSecret = INSTANCE.resolveSecret(currentSecret, secret);
        if (verify != null) {
            verify.invoke(remote, nextSecret);
        }
        SharedPreferences.Editor edit = getSecrets().edit();
        if (targetName != 0) {
            edit.remove(name);
        }
        String str2 = nextSecret;
        if (str2 == null || str2.length() == 0) {
            edit.remove(remote.getName());
        } else {
            edit.putString(remote.getName(), nextSecret);
        }
        edit.apply();
        List<Remote> mutableList = CollectionsKt.toMutableList((Collection) remotes);
        mutableList.set($i$f$indexOfFirst, remote);
        setRemotes(mutableList);
        if (targetName != null) {
            synchronized (syncLock) {
                syncedFingerprints.remove(name);
            }
        }
        AppLogger.INSTANCE.info(TAG, "[Rclone] remote updated: " + name + " -> " + remote.getName() + ":/" + remote.getPath());
        return remote;
    }

    private final void validateRename(String newName, boolean local) throws StoreException {
        boolean z = true;
        if (newName.length() == 0) {
            throw new StoreException("Choose a name for this destination.");
        }
        if (local) {
            return;
        }
        String $this$all$iv = newName;
        for (int i = 0; i < $this$all$iv.length(); i++) {
            char element$iv = $this$all$iv.charAt(i);
            char it = (Character.isLetterOrDigit(element$iv) || element$iv == '-' || element$iv == '_') ? (char) 1 : (char) 0;
            if (it == 0) {
                z = false;
                break;
            }
        }
        if (!z) {
            throw new StoreException("Choose a name using letters, numbers, - or _.");
        }
    }

    public final boolean hasSecret(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        String strLoadSecret = loadSecret(name);
        return !(strLoadSecret == null || strLoadSecret.length() == 0);
    }

    private final void storeSecret(String name, String secret) {
        getSecrets().edit().putString(name, secret).apply();
    }

    private final String loadSecret(String name) {
        return getSecrets().getString(name, null);
    }

    private final String secretKey(String backend) {
        return INSTANCE.secretKeyFor(backend);
    }

    public final void syncToRclone() {
        boolean z;
        Object objM13175constructorimpl;
        synchronized (syncLock) {
            String configPath = new File(this.context.getCacheDir(), "rclone-ephemeral.conf").getAbsolutePath();
            try {
                Result.Companion companion = Result.INSTANCE;
                RcloneRemoteStore rcloneRemoteStore = this;
                Result.m13175constructorimpl(RcloneBridge.INSTANCE.rpc("config/setpath", MapsKt.mapOf(TuplesKt.to("path", configPath))));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            RcloneBridge rcloneBridge = RcloneBridge.INSTANCE;
            Iterable $this$any$iv = getRemotes();
            int i = 0;
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    Object element$iv = it.next();
                    if (((Remote) element$iv).getAllowInsecureTLS()) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
            }
            rcloneBridge.setInsecureTLS(z);
            Iterable $this$filterNot$iv = getRemotes();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterNot$iv) {
                if (!Intrinsics.areEqual(((Remote) element$iv$iv).getBackend(), BACKEND_LOCAL)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            for (Remote r : (List) destination$iv$iv) {
                Map params = MapsKt.toMutableMap(INSTANCE.buildConfigParams(r.getBackend(), r.getParams(), loadSecret(r.getName()), new RcloneRemoteStore$syncToRclone$1$params$1(this), r.getAllowInsecureTLS()));
                String fp = INSTANCE.configFingerprint$app_githubDebug(r.getBackend(), r.getParams(), loadSecret(r.getName()), r.getAllowInsecureTLS());
                if (Intrinsics.areEqual(syncedFingerprints.get(r.getName()), fp)) {
                    i = 0;
                } else {
                    syncedFingerprints.remove(r.getName());
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        RcloneRemoteStore rcloneRemoteStore2 = this;
                        RcloneBridge rcloneBridge2 = RcloneBridge.INSTANCE;
                        Pair[] pairArr = new Pair[4];
                        pairArr[i] = TuplesKt.to(HintConstants.AUTOFILL_HINT_NAME, r.getName());
                        try {
                            pairArr[1] = TuplesKt.to(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, r.getBackend());
                            pairArr[2] = TuplesKt.to("parameters", params);
                            try {
                                pairArr[3] = TuplesKt.to("opt", MapsKt.mapOf(TuplesKt.to("nonInteractive", true)));
                                objM13175constructorimpl = Result.m13175constructorimpl(rcloneBridge2.rpc("config/create", MapsKt.mapOf(pairArr)));
                            } catch (Throwable th2) {
                                th = th2;
                                Result.Companion companion4 = Result.INSTANCE;
                                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                    if (Result.m13182isSuccessimpl(objM13175constructorimpl)) {
                        syncedFingerprints.put(r.getName(), fp);
                    }
                    Throwable it2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                    if (it2 != null) {
                        AppLogger.INSTANCE.error(TAG, "[Rclone] config/create failed for '" + r.getName() + "': " + it2.getMessage());
                    }
                    i = 0;
                }
            }
            AppLogger.INSTANCE.info(TAG, "[Rclone] synced " + getRemotes().size() + " remote(s) into rclone config");
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void probeConnection(Remote candidate, String secret) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(candidate, "candidate");
        Remote probe = Remote.copy$default(candidate, candidate.getName() + PROBE_SUFFIX, null, null, null, 0L, false, false, 126, null);
        boolean z3 = true;
        try {
            RcloneBridge rcloneBridge = RcloneBridge.INSTANCE;
            if (!candidate.getAllowInsecureTLS()) {
                Iterable $this$any$iv = getRemotes();
                if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                    Iterator it = $this$any$iv.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z2 = false;
                            break;
                        }
                        Object element$iv = it.next();
                        Remote it2 = (Remote) element$iv;
                        if (it2.getAllowInsecureTLS()) {
                            z2 = true;
                            break;
                        }
                    }
                } else {
                    z2 = false;
                }
                z = z2;
            }
            rcloneBridge.setInsecureTLS(z);
            RcloneBridge.INSTANCE.rpc("config/create", MapsKt.mapOf(TuplesKt.to(HintConstants.AUTOFILL_HINT_NAME, probe.getName()), TuplesKt.to(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, probe.getBackend()), TuplesKt.to("parameters", INSTANCE.buildConfigParams(probe.getBackend(), probe.getParams(), secret, new AnonymousClass2(this), probe.getAllowInsecureTLS())), TuplesKt.to("opt", MapsKt.mapOf(TuplesKt.to("nonInteractive", true)))));
            RcloneBrowser.INSTANCE.listDirectories(probe, probe.getListRoot());
            dropRcloneSection(probe.getName());
            RcloneBridge rcloneBridge2 = RcloneBridge.INSTANCE;
            Iterable $this$any$iv2 = getRemotes();
            if (($this$any$iv2 instanceof Collection) && ((Collection) $this$any$iv2).isEmpty()) {
                z3 = false;
            } else {
                for (Object element$iv2 : $this$any$iv2) {
                    Remote it3 = (Remote) element$iv2;
                    if (it3.getAllowInsecureTLS()) {
                    }
                }
                z3 = false;
            }
            rcloneBridge2.setInsecureTLS(z3);
        } catch (Throwable th) {
            dropRcloneSection(probe.getName());
            RcloneBridge rcloneBridge3 = RcloneBridge.INSTANCE;
            Iterable $this$any$iv3 = getRemotes();
            if (($this$any$iv3 instanceof Collection) && ((Collection) $this$any$iv3).isEmpty()) {
                z3 = false;
            } else {
                for (Object element$iv3 : $this$any$iv3) {
                    Remote it4 = (Remote) element$iv3;
                    if (!it4.getAllowInsecureTLS()) {
                    }
                }
                z3 = false;
            }
            rcloneBridge3.setInsecureTLS(z3);
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.backup.remote.RcloneRemoteStore$probeConnection$2, reason: invalid class name */
    /* JADX INFO: compiled from: RcloneRemoteStore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<String, String> {
        AnonymousClass2(Object obj) {
            super(1, obj, RcloneRemoteStore.class, "obscureViaRclone", "obscureViaRclone(Ljava/lang/String;)Ljava/lang/String;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final String invoke(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((RcloneRemoteStore) this.receiver).obscureViaRclone(p0);
        }
    }

    public final void dropRcloneSection(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        try {
            Result.Companion companion = Result.INSTANCE;
            RcloneRemoteStore rcloneRemoteStore = this;
            Result.m13175constructorimpl(RcloneBridge.INSTANCE.rpc("config/delete", MapsKt.mapOf(TuplesKt.to(HintConstants.AUTOFILL_HINT_NAME, name))));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        synchronized (syncLock) {
            syncedFingerprints.remove(name);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String obscureViaRclone(String clear) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            RcloneRemoteStore rcloneRemoteStore = this;
            String it = RcloneBridge.INSTANCE.rpc("core/obscure", MapsKt.mapOf(TuplesKt.to("clear", clear))).optString(WebScreen.OBSCURED);
            Intrinsics.checkNotNull(it);
            if (!(it.length() > 0)) {
                it = null;
            }
            objM13175constructorimpl = Result.m13175constructorimpl(it);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    /* JADX INFO: compiled from: RcloneRemoteStore.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u0011J\u000e\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u0005J:\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\r2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\r2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\rJ\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u001bJ\u0016\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0005J\u000e\u0010\"\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005J\u000e\u0010#\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u0005JZ\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r2\u0006\u0010\u000b\u001a\u00020\u00052\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050&2\b\b\u0002\u0010\u000f\u001a\u00020\u0010J\u0010\u0010'\u001a\u00020\u00102\b\u0010(\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\bj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0-0,X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/openminis/app/backup/remote/RcloneRemoteStore$Companion;", "", "<init>", "()V", "TAG", "", "syncLock", "syncedFingerprints", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "configFingerprint", "backend", "params", "", "secret", "allowInsecureTLS", "", "configFingerprint$app_githubDebug", "BACKEND_LOCAL", "PARAM_TREE_URI", "isLocalFolder", "mergedParams", "old", "edits", "resolveSecret", "current", "edit", "Lcom/openminis/app/backup/remote/RcloneRemoteStore$SecretEdit;", "normalizedPath", "path", "PROBE_SUFFIX", "PREFS_NAME", "SECRETS_PREFS_NAME", "KEY_REMOTES", "secretKeyFor", "secretNeedsObscuring", "buildConfigParams", "obscure", "Lkotlin/Function1;", "looksLikeCertificateFailure", "message", "JSON", "Lkotlinx/serialization/json/Json;", "REMOTE_LIST", "Lkotlinx/serialization/KSerializer;", "", "Lcom/openminis/app/backup/remote/RcloneRemoteStore$Remote;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String configFingerprint$app_githubDebug(String backend, Map<String, String> params, String secret, boolean allowInsecureTLS) throws NoSuchAlgorithmException {
            Intrinsics.checkNotNullParameter(backend, "backend");
            Intrinsics.checkNotNullParameter(params, "params");
            StringBuilder $this$configFingerprint_u24lambda_u240 = new StringBuilder();
            $this$configFingerprint_u24lambda_u240.append(backend).append((char) 0);
            for (Map.Entry entry : MapsKt.toSortedMap(params).entrySet()) {
                String k = (String) entry.getKey();
                String v = (String) entry.getValue();
                $this$configFingerprint_u24lambda_u240.append(k).append('=').append(v).append((char) 0);
            }
            $this$configFingerprint_u24lambda_u240.append(secret == null ? "-" : "+" + secret).append((char) 0);
            $this$configFingerprint_u24lambda_u240.append(allowInsecureTLS);
            String canonical = $this$configFingerprint_u24lambda_u240.toString();
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
            byte[] bytes = canonical.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] digest = messageDigest.digest(bytes);
            Intrinsics.checkNotNull(digest);
            return ArraysKt.joinToString$default(digest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.backup.remote.RcloneRemoteStore$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RcloneRemoteStore.Companion.configFingerprint$lambda$1(((Byte) obj).byteValue());
                }
            }, 30, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence configFingerprint$lambda$1(byte it) {
            String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        public final boolean isLocalFolder(String backend) {
            Intrinsics.checkNotNullParameter(backend, "backend");
            return Intrinsics.areEqual(backend, RcloneRemoteStore.BACKEND_LOCAL);
        }

        public final Map<String, String> mergedParams(Map<String, String> old, Map<String, String> edits) {
            Intrinsics.checkNotNullParameter(old, "old");
            Intrinsics.checkNotNullParameter(edits, "edits");
            Map<String, String> mutableMap = MapsKt.toMutableMap(old);
            for (Map.Entry<String, String> entry : edits.entrySet()) {
                String k = entry.getKey();
                String v = entry.getValue();
                String t = StringsKt.trim((CharSequence) v).toString();
                if (t.length() == 0) {
                    mutableMap.remove(k);
                } else {
                    mutableMap.put(k, t);
                }
            }
            return mutableMap;
        }

        public final String resolveSecret(String current, SecretEdit edit) {
            Intrinsics.checkNotNullParameter(edit, "edit");
            if (Intrinsics.areEqual(edit, SecretEdit.Keep.INSTANCE)) {
                return current;
            }
            if (Intrinsics.areEqual(edit, SecretEdit.Clear.INSTANCE)) {
                return null;
            }
            if (!(edit instanceof SecretEdit.Replace)) {
                throw new NoWhenBranchMatchedException();
            }
            String value = ((SecretEdit.Replace) edit).getValue();
            if (value.length() == 0) {
                value = current;
            }
            return value;
        }

        public final String normalizedPath(String backend, String path) {
            Intrinsics.checkNotNullParameter(backend, "backend");
            Intrinsics.checkNotNullParameter(path, "path");
            if (isLocalFolder(backend)) {
                return path;
            }
            String trimmed = StringsKt.trim((CharSequence) path).toString();
            if (RcloneBackendCatalog.INSTANCE.usesAbsolutePaths(backend)) {
                return (trimmed.length() <= 1 || !StringsKt.endsWith$default(trimmed, "/", false, 2, (Object) null)) ? trimmed : StringsKt.dropLast(trimmed, 1);
            }
            return StringsKt.trim(trimmed, IOUtils.DIR_SEPARATOR_UNIX);
        }

        public final String secretKeyFor(String backend) {
            Intrinsics.checkNotNullParameter(backend, "backend");
            return Intrinsics.areEqual(backend, "s3") ? "secret_access_key" : "pass";
        }

        public final boolean secretNeedsObscuring(String backend) {
            Intrinsics.checkNotNullParameter(backend, "backend");
            return !Intrinsics.areEqual(backend, "s3");
        }

        public static /* synthetic */ Map buildConfigParams$default(Companion companion, String str, Map map, String str2, Function1 function1, boolean z, int i, Object obj) {
            boolean z2;
            if ((i & 16) == 0) {
                z2 = z;
            } else {
                z2 = false;
            }
            return companion.buildConfigParams(str, map, str2, function1, z2);
        }

        /* JADX WARN: Code duplicated, block: B:48:0x00b7  */
        public final Map<String, Object> buildConfigParams(String backend, Map<String, String> params, String secret, Function1<? super String, String> obscure, boolean allowInsecureTLS) {
            String strInvoke;
            Intrinsics.checkNotNullParameter(backend, "backend");
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(obscure, "obscure");
            Map<String, Object> mutableMap = MapsKt.toMutableMap(params);
            mutableMap.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, backend);
            if (Intrinsics.areEqual(backend, "ftp") && allowInsecureTLS) {
                mutableMap.put("no_check_certificate", "true");
            }
            if (Intrinsics.areEqual(backend, "smb")) {
                mutableMap.remove("share");
            }
            if (Intrinsics.areEqual(backend, "smb")) {
                String str = params.get("user");
                if (str == null) {
                    str = "";
                }
                if (StringsKt.isBlank(str)) {
                    mutableMap.put("user", "");
                }
            }
            String str2 = secret;
            boolean hasSecret = !(str2 == null || str2.length() == 0);
            if (!Intrinsics.areEqual(backend, "s3") && !hasSecret) {
                Object obj = mutableMap.get("pass");
                String str3 = obj instanceof String ? (String) obj : null;
                if (str3 == null || str3.length() == 0) {
                    String it = obscure.invoke("");
                    if (it != null) {
                        mutableMap.put("pass", it);
                    }
                    return mutableMap;
                }
            }
            if (!hasSecret) {
                mutableMap.remove(secretKeyFor(backend));
                return mutableMap;
            }
            String strSecretKeyFor = secretKeyFor(backend);
            if (secretNeedsObscuring(backend)) {
                Intrinsics.checkNotNull(secret);
                strInvoke = obscure.invoke(secret);
                if (strInvoke == null) {
                    strInvoke = secret;
                }
            } else {
                strInvoke = secret;
            }
            mutableMap.put(strSecretKeyFor, strInvoke);
            return mutableMap;
        }

        public final boolean looksLikeCertificateFailure(String message) {
            if (message != null) {
                String m = message.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(m, "toLowerCase(...)");
                if (m != null) {
                    return StringsKt.contains$default((CharSequence) m, (CharSequence) "x509", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) m, (CharSequence) "certificate", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) m, (CharSequence) "tls: failed to verify", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) m, (CharSequence) "unknown authority", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) m, (CharSequence) "self-signed", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) m, (CharSequence) "self signed", false, 2, (Object) null);
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit JSON$lambda$30(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        Json.setEncodeDefaults(true);
        return Unit.INSTANCE;
    }
}
