package com.openminis.app.data;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.provider.DocumentsContract;
import androidx.autofill.HintConstants;
import com.openminis.app.backup.remote.RcloneRemoteStore;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.ui.navigation.Routes;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: MountedFoldersStore.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 @2\u00020\u0001:\u0002?@B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J*\u0010\u001d\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020#H\u0086@¢\u0006\u0002\u0010$J\u0010\u0010%\u001a\u00020!2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0016\u0010&\u001a\u00020#2\u0006\u0010'\u001a\u00020!H\u0086@¢\u0006\u0002\u0010(J\u001e\u0010)\u001a\u00020#2\u0006\u0010'\u001a\u00020!2\u0006\u0010*\u001a\u00020!H\u0086@¢\u0006\u0002\u0010+J\u001e\u0010,\u001a\u00020#2\u0006\u0010'\u001a\u00020!2\u0006\u0010-\u001a\u00020#H\u0086@¢\u0006\u0002\u0010.J\u000e\u0010/\u001a\u00020\u0018H\u0086@¢\u0006\u0002\u00100J \u00101\u001a\u0004\u0018\u00010!2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0086@¢\u0006\u0002\u00102J\u000e\u00103\u001a\u00020#2\u0006\u00104\u001a\u00020!J\u001a\u00105\u001a\u0004\u0018\u00010!2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u00106\u001a\u00020!H\u0002J\b\u00107\u001a\u00020\u0018H\u0002J$\u00108\u001a\b\u0012\u0004\u0012\u00020\u0018092\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0082@¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00020!2\u0006\u0010>\u001a\u00020!H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006A"}, d2 = {"Lcom/openminis/app/data/MountedFoldersStore;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "storeFile", "Ljava/io/File;", "getStoreFile", "()Ljava/io/File;", "storeFile$delegate", "Lkotlin/Lazy;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "_entries", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/openminis/app/data/MountedFoldersStore$Entry;", "entries", "Lkotlinx/coroutines/flow/StateFlow;", "getEntries", "()Lkotlinx/coroutines/flow/StateFlow;", "onChange", "Lkotlin/Function0;", "", "getOnChange", "()Lkotlin/jvm/functions/Function0;", "setOnChange", "(Lkotlin/jvm/functions/Function0;)V", "add", RcloneRemoteStore.PARAM_TREE_URI, "Landroid/net/Uri;", "customName", "", "userAllowWrite", "", "(Landroid/net/Uri;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "storageDiag", "remove", "id", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rename", "newName", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setUserAllowWrite", "allow", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshWritability", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolvePosixPath", "(Landroid/net/Uri;Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "probeWritable", "hostPath", "resolveVolumeRoot", "volume", "loadFromDisk", "saveToDisk", "Lkotlin/Result;", "list", "saveToDisk-gIAlu-s", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sanitizeName", "raw", "Entry", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MountedFoldersStore {
    private static final String EXTERNALSTORAGE_AUTHORITY = "com.android.externalstorage.documents";
    public static final int MAX_MOUNTS = 10;
    private static final String TAG = "MountedFolders";
    private final MutableStateFlow<List<Entry>> _entries;
    private final Context context;
    private final StateFlow<List<Entry>> entries;
    private final Mutex mutex;
    private Function0<Unit> onChange;

    /* JADX INFO: renamed from: storeFile$delegate, reason: from kotlin metadata */
    private final Lazy storeFile;
    public static final int $stable = 8;
    private static final Json JSON = JsonKt.Json$default(null, new Function1() { // from class: com.openminis.app.data.MountedFoldersStore$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return MountedFoldersStore.JSON$lambda$29((JsonBuilder) obj);
        }
    }, 1, null);

    /* JADX INFO: renamed from: com.openminis.app.data.MountedFoldersStore$add$1, reason: invalid class name */
    /* JADX INFO: compiled from: MountedFoldersStore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.MountedFoldersStore", f = "MountedFoldersStore.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {399, 113, 134}, m = "add", n = {"this", RcloneRemoteStore.PARAM_TREE_URI, "customName", "$this$withLock_u24default$iv", "userAllowWrite", "this", RcloneRemoteStore.PARAM_TREE_URI, "$this$withLock_u24default$iv", HintConstants.AUTOFILL_HINT_NAME, "userAllowWrite", "this", "$this$withLock_u24default$iv", "entry", "resolvedHostPath", HintConstants.AUTOFILL_HINT_NAME, "probedWritable"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MountedFoldersStore.this.add(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.MountedFoldersStore$refreshWritability$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MountedFoldersStore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.MountedFoldersStore", f = "MountedFoldersStore.kt", i = {0, 0, 1, 1}, l = {399, 237}, m = "refreshWritability", n = {"this", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class C14991 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C14991(Continuation<? super C14991> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MountedFoldersStore.this.refreshWritability(this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.MountedFoldersStore$remove$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MountedFoldersStore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.MountedFoldersStore", f = "MountedFoldersStore.kt", i = {0, 0, 0, 1, 1}, l = {399, 189}, m = "remove", n = {"this", "id", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
    static final class C15001 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C15001(Continuation<? super C15001> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MountedFoldersStore.this.remove(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.MountedFoldersStore$rename$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MountedFoldersStore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.MountedFoldersStore", f = "MountedFoldersStore.kt", i = {0, 0, 0, 0, 1, 1}, l = {399, 202}, m = "rename", n = {"this", "id", "newName", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1"})
    static final class C15011 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C15011(Continuation<? super C15011> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MountedFoldersStore.this.rename(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.MountedFoldersStore$setUserAllowWrite$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MountedFoldersStore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.MountedFoldersStore", f = "MountedFoldersStore.kt", i = {0, 0, 0, 0, 1, 1, 1}, l = {399, 216}, m = "setUserAllowWrite", n = {"this", "id", "$this$withLock_u24default$iv", "allow", "this", "$this$withLock_u24default$iv", "changed"}, s = {"L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2"})
    static final class C15021 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C15021(Continuation<? super C15021> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MountedFoldersStore.this.setUserAllowWrite(null, false, this);
        }
    }

    /* JADX INFO: compiled from: MountedFoldersStore.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 <2\u00020\u0001:\u0002;<BS\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eBe\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\r\u0010\u0013J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\bHÆ\u0003J\t\u0010+\u001a\u00020\nHÆ\u0003J\t\u0010,\u001a\u00020\nHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J[\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010/\u001a\u00020\n2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\u0010HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001J%\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u00002\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000209H\u0001¢\u0006\u0002\b:R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0015\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\u000b\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0018R\u0011\u0010$\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b%\u0010\u001d¨\u0006="}, d2 = {"Lcom/openminis/app/data/MountedFoldersStore$Entry;", "", "id", "", HintConstants.AUTOFILL_HINT_NAME, "sourceDisplayName", RcloneRemoteStore.PARAM_TREE_URI, "createdAt", "", "isWritable", "", "userAllowWrite", "resolvedHostPath", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZZLjava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZZLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "getSourceDisplayName", "getTreeUri", "getCreatedAt", "()J", "()Z", "setWritable", "(Z)V", "getUserAllowWrite", "setUserAllowWrite", "getResolvedHostPath", "setResolvedHostPath", "effectiveWritable", "getEffectiveWritable", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    public static final /* data */ class Entry {
        private final long createdAt;
        private final String id;
        private boolean isWritable;
        private String name;
        private String resolvedHostPath;
        private final String sourceDisplayName;
        private final String treeUri;
        private boolean userAllowWrite;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        public static /* synthetic */ Entry copy$default(Entry entry, String str, String str2, String str3, String str4, long j, boolean z, boolean z2, String str5, int i, Object obj) {
            return entry.copy((i & 1) != 0 ? entry.id : str, (i & 2) != 0 ? entry.name : str2, (i & 4) != 0 ? entry.sourceDisplayName : str3, (i & 8) != 0 ? entry.treeUri : str4, (i & 16) != 0 ? entry.createdAt : j, (i & 32) != 0 ? entry.isWritable : z, (i & 64) != 0 ? entry.userAllowWrite : z2, (i & 128) != 0 ? entry.resolvedHostPath : str5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSourceDisplayName() {
            return this.sourceDisplayName;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getTreeUri() {
            return this.treeUri;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getCreatedAt() {
            return this.createdAt;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getIsWritable() {
            return this.isWritable;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getUserAllowWrite() {
            return this.userAllowWrite;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getResolvedHostPath() {
            return this.resolvedHostPath;
        }

        public final Entry copy(String id, String name, String sourceDisplayName, String treeUri, long createdAt, boolean isWritable, boolean userAllowWrite, String resolvedHostPath) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(sourceDisplayName, "sourceDisplayName");
            Intrinsics.checkNotNullParameter(treeUri, "treeUri");
            return new Entry(id, name, sourceDisplayName, treeUri, createdAt, isWritable, userAllowWrite, resolvedHostPath);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            return Intrinsics.areEqual(this.id, entry.id) && Intrinsics.areEqual(this.name, entry.name) && Intrinsics.areEqual(this.sourceDisplayName, entry.sourceDisplayName) && Intrinsics.areEqual(this.treeUri, entry.treeUri) && this.createdAt == entry.createdAt && this.isWritable == entry.isWritable && this.userAllowWrite == entry.userAllowWrite && Intrinsics.areEqual(this.resolvedHostPath, entry.resolvedHostPath);
        }

        public int hashCode() {
            return (((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.sourceDisplayName.hashCode()) * 31) + this.treeUri.hashCode()) * 31) + Long.hashCode(this.createdAt)) * 31) + Boolean.hashCode(this.isWritable)) * 31) + Boolean.hashCode(this.userAllowWrite)) * 31) + (this.resolvedHostPath == null ? 0 : this.resolvedHostPath.hashCode());
        }

        public String toString() {
            return "Entry(id=" + this.id + ", name=" + this.name + ", sourceDisplayName=" + this.sourceDisplayName + ", treeUri=" + this.treeUri + ", createdAt=" + this.createdAt + ", isWritable=" + this.isWritable + ", userAllowWrite=" + this.userAllowWrite + ", resolvedHostPath=" + this.resolvedHostPath + ")";
        }

        /* JADX INFO: compiled from: MountedFoldersStore.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/data/MountedFoldersStore$Entry$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/data/MountedFoldersStore$Entry;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Entry> serializer() {
                return MountedFoldersStore$Entry$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Entry(int seen0, String id, String name, String sourceDisplayName, String treeUri, long createdAt, boolean isWritable, boolean userAllowWrite, String resolvedHostPath, SerializationConstructorMarker serializationConstructorMarker) {
            if (14 != (seen0 & 14)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 14, MountedFoldersStore$Entry$$serializer.INSTANCE.getDescriptor());
            }
            if ((seen0 & 1) == 0) {
                this.id = UUID.randomUUID().toString();
            } else {
                this.id = id;
            }
            this.name = name;
            this.sourceDisplayName = sourceDisplayName;
            this.treeUri = treeUri;
            if ((seen0 & 16) == 0) {
                this.createdAt = System.currentTimeMillis();
            } else {
                this.createdAt = createdAt;
            }
            if ((seen0 & 32) == 0) {
                this.isWritable = true;
            } else {
                this.isWritable = isWritable;
            }
            if ((seen0 & 64) == 0) {
                this.userAllowWrite = true;
            } else {
                this.userAllowWrite = userAllowWrite;
            }
            if ((seen0 & 128) == 0) {
                this.resolvedHostPath = null;
            } else {
                this.resolvedHostPath = resolvedHostPath;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$app_githubDebug(Entry self, CompositeEncoder output, SerialDescriptor serialDesc) {
            if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.id, UUID.randomUUID().toString())) {
                output.encodeStringElement(serialDesc, 0, self.id);
            }
            output.encodeStringElement(serialDesc, 1, self.name);
            output.encodeStringElement(serialDesc, 2, self.sourceDisplayName);
            output.encodeStringElement(serialDesc, 3, self.treeUri);
            if (output.shouldEncodeElementDefault(serialDesc, 4) || self.createdAt != System.currentTimeMillis()) {
                output.encodeLongElement(serialDesc, 4, self.createdAt);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 5) || !self.isWritable) {
                output.encodeBooleanElement(serialDesc, 5, self.isWritable);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 6) || !self.userAllowWrite) {
                output.encodeBooleanElement(serialDesc, 6, self.userAllowWrite);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 7) || self.resolvedHostPath != null) {
                output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.resolvedHostPath);
            }
        }

        public Entry(String id, String name, String sourceDisplayName, String treeUri, long createdAt, boolean isWritable, boolean userAllowWrite, String resolvedHostPath) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(sourceDisplayName, "sourceDisplayName");
            Intrinsics.checkNotNullParameter(treeUri, "treeUri");
            this.id = id;
            this.name = name;
            this.sourceDisplayName = sourceDisplayName;
            this.treeUri = treeUri;
            this.createdAt = createdAt;
            this.isWritable = isWritable;
            this.userAllowWrite = userAllowWrite;
            this.resolvedHostPath = resolvedHostPath;
        }

        public /* synthetic */ Entry(String str, String str2, String str3, String str4, long j, boolean z, boolean z2, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? UUID.randomUUID().toString() : str, str2, str3, str4, (i & 16) != 0 ? System.currentTimeMillis() : j, (i & 32) != 0 ? true : z, (i & 64) != 0 ? true : z2, (i & 128) != 0 ? null : str5);
        }

        public final String getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public final void setName(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.name = str;
        }

        public final String getSourceDisplayName() {
            return this.sourceDisplayName;
        }

        public final String getTreeUri() {
            return this.treeUri;
        }

        public final long getCreatedAt() {
            return this.createdAt;
        }

        public final boolean isWritable() {
            return this.isWritable;
        }

        public final void setWritable(boolean z) {
            this.isWritable = z;
        }

        public final boolean getUserAllowWrite() {
            return this.userAllowWrite;
        }

        public final void setUserAllowWrite(boolean z) {
            this.userAllowWrite = z;
        }

        public final String getResolvedHostPath() {
            return this.resolvedHostPath;
        }

        public final void setResolvedHostPath(String str) {
            this.resolvedHostPath = str;
        }

        public final boolean getEffectiveWritable() {
            return this.isWritable && this.userAllowWrite;
        }
    }

    public MountedFoldersStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.storeFile = LazyKt.lazy(new Function0() { // from class: com.openminis.app.data.MountedFoldersStore$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MountedFoldersStore.storeFile_delegate$lambda$1(this.f$0);
            }
        });
        this.mutex = MutexKt.Mutex$default(false, 1, null);
        this._entries = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.entries = FlowKt.asStateFlow(this._entries);
        loadFromDisk();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File getStoreFile() {
        return (File) this.storeFile.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File storeFile_delegate$lambda$1(MountedFoldersStore this$0) {
        File $this$storeFile_delegate_u24lambda_u241_u24lambda_u240 = new File(this$0.context.getFilesDir(), "minis-config/mounted-folders.json");
        File parentFile = $this$storeFile_delegate_u24lambda_u241_u24lambda_u240.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        return $this$storeFile_delegate_u24lambda_u241_u24lambda_u240;
    }

    public final StateFlow<List<Entry>> getEntries() {
        return this.entries;
    }

    public final Function0<Unit> getOnChange() {
        return this.onChange;
    }

    public final void setOnChange(Function0<Unit> function0) {
        this.onChange = function0;
    }

    public static /* synthetic */ Object add$default(MountedFoldersStore mountedFoldersStore, Uri uri, String str, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        return mountedFoldersStore.add(uri, str, z, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00da  */
    /* JADX WARN: Code duplicated, block: B:34:0x00de  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e1 A[Catch: all -> 0x0262, TryCatch #0 {all -> 0x0262, blocks: (B:26:0x00c2, B:35:0x00e1, B:37:0x00f1, B:50:0x012a, B:53:0x013d, B:40:0x00fd, B:41:0x0101, B:43:0x0107), top: B:95:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00fd A[Catch: all -> 0x0262, TryCatch #0 {all -> 0x0262, blocks: (B:26:0x00c2, B:35:0x00e1, B:37:0x00f1, B:50:0x012a, B:53:0x013d, B:40:0x00fd, B:41:0x0101, B:43:0x0107), top: B:95:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0107 A[Catch: all -> 0x0262, TryCatch #0 {all -> 0x0262, blocks: (B:26:0x00c2, B:35:0x00e1, B:37:0x00f1, B:50:0x012a, B:53:0x013d, B:40:0x00fd, B:41:0x0101, B:43:0x0107), top: B:95:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x011e A[LOOP:0: B:41:0x0101->B:46:0x011e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x0152 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x0153  */
    /* JADX WARN: Code duplicated, block: B:59:0x015a A[Catch: all -> 0x007a, TryCatch #1 {all -> 0x007a, blocks: (B:13:0x004f, B:80:0x020e, B:82:0x0213, B:83:0x0216, B:87:0x021e, B:16:0x0070, B:57:0x0156, B:59:0x015a, B:60:0x017a, B:63:0x018c, B:69:0x01a1, B:76:0x01c6), top: B:97:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:60:0x017a A[Catch: all -> 0x007a, TryCatch #1 {all -> 0x007a, blocks: (B:13:0x004f, B:80:0x020e, B:82:0x0213, B:83:0x0216, B:87:0x021e, B:16:0x0070, B:57:0x0156, B:59:0x015a, B:60:0x017a, B:63:0x018c, B:69:0x01a1, B:76:0x01c6), top: B:97:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:62:0x018a  */
    /* JADX WARN: Code duplicated, block: B:65:0x019a  */
    /* JADX WARN: Code duplicated, block: B:66:0x019c  */
    /* JADX WARN: Code duplicated, block: B:68:0x019f  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:72:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:78:0x0208 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x0209  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:82:0x0213 A[Catch: all -> 0x007a, TryCatch #1 {all -> 0x007a, blocks: (B:13:0x004f, B:80:0x020e, B:82:0x0213, B:83:0x0216, B:87:0x021e, B:16:0x0070, B:57:0x0156, B:59:0x015a, B:60:0x017a, B:63:0x018c, B:69:0x01a1, B:76:0x01c6), top: B:97:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:85:0x021b  */
    /* JADX WARN: Code duplicated, block: B:86:0x021d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x011c A[SYNTHETIC] */
    public final Object add(Uri treeUri, String str, boolean userAllowWrite, Continuation<? super Entry> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        MountedFoldersStore mountedFoldersStore;
        String customName;
        Mutex $this$withLock_u24default$iv;
        Uri treeUri2;
        Object owner$iv;
        boolean userAllowWrite2;
        int i;
        String it;
        boolean z;
        String name;
        Iterable $this$any$iv;
        Iterator it2;
        boolean z2;
        Object element$iv;
        Object objResolvePosixPath;
        MountedFoldersStore mountedFoldersStore2;
        Mutex $this$withLock_u24default$iv2;
        String name2;
        Entry entry;
        String resolvedHostPath;
        String lastPathSegment;
        String strSubstringAfterLast;
        boolean z3;
        boolean probedWritable;
        Entry entry2;
        boolean z4;
        boolean z5;
        List<Entry> value;
        String resolvedHostPath2;
        MountedFoldersStore mountedFoldersStore3;
        Entry entry3;
        boolean probedWritable2;
        Function0<Unit> function0;
        boolean z6;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object $result = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (anonymousClass2.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    mountedFoldersStore = this;
                    customName = str;
                    $this$withLock_u24default$iv = mountedFoldersStore.mutex;
                    anonymousClass2.L$0 = mountedFoldersStore;
                    anonymousClass2.L$1 = treeUri;
                    anonymousClass2.L$2 = customName;
                    anonymousClass2.L$3 = $this$withLock_u24default$iv;
                    anonymousClass2.Z$0 = userAllowWrite;
                    anonymousClass2.label = 1;
                    if ($this$withLock_u24default$iv.lock(null, anonymousClass2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    treeUri2 = treeUri;
                    owner$iv = null;
                    userAllowWrite2 = userAllowWrite;
                    i = 0;
                    try {
                        it = mountedFoldersStore.sanitizeName(customName);
                        if (it.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            it = null;
                        }
                        if (it == null) {
                            entry = null;
                        } else {
                            name = it;
                            $this$any$iv = mountedFoldersStore._entries.getValue();
                            if (($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                                it2 = $this$any$iv.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        element$iv = it2.next();
                                        if (StringsKt.equals(((Entry) element$iv).getName(), name, true)) {
                                            z2 = true;
                                        }
                                    } else {
                                        z2 = false;
                                    }
                                }
                            } else {
                                z2 = false;
                            }
                            if (z2 && mountedFoldersStore._entries.getValue().size() < 10) {
                                Context context = mountedFoldersStore.context;
                                anonymousClass2.L$0 = mountedFoldersStore;
                                anonymousClass2.L$1 = treeUri2;
                                anonymousClass2.L$2 = $this$withLock_u24default$iv;
                                anonymousClass2.L$3 = name;
                                anonymousClass2.Z$0 = userAllowWrite2;
                                anonymousClass2.label = 2;
                                objResolvePosixPath = mountedFoldersStore.resolvePosixPath(treeUri2, context, anonymousClass2);
                                if (objResolvePosixPath == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                mountedFoldersStore2 = mountedFoldersStore;
                                $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                                name2 = name;
                                resolvedHostPath = (String) objResolvePosixPath;
                                if (resolvedHostPath == null) {
                                    AppLogger.INSTANCE.warning(TAG, "add: rejected non-resolvable URI " + treeUri2);
                                    $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                                    entry = null;
                                } else {
                                    String treeDocumentId = DocumentsContract.getTreeDocumentId(treeUri2);
                                    Intrinsics.checkNotNullExpressionValue(treeDocumentId, "getTreeDocumentId(...)");
                                    lastPathSegment = treeUri2.getLastPathSegment();
                                    if (lastPathSegment == null) {
                                        lastPathSegment = "";
                                    }
                                    strSubstringAfterLast = StringsKt.substringAfterLast(treeDocumentId, AbstractJsonLexerKt.COLON, lastPathSegment);
                                    if (strSubstringAfterLast.length() == 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        strSubstringAfterLast = name2;
                                    }
                                    String str2 = strSubstringAfterLast;
                                    probedWritable = mountedFoldersStore2.probeWritable(resolvedHostPath);
                                    String string = treeUri2.toString();
                                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                    if (probedWritable) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (userAllowWrite2) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    entry2 = new Entry((String) null, name2, str2, string, 0L, z4, z5, resolvedHostPath, 17, (DefaultConstructorMarker) null);
                                    mountedFoldersStore2._entries.setValue(CollectionsKt.plus((Collection<? extends Entry>) mountedFoldersStore2._entries.getValue(), entry2));
                                    value = mountedFoldersStore2._entries.getValue();
                                    anonymousClass2.L$0 = mountedFoldersStore2;
                                    anonymousClass2.L$1 = $this$withLock_u24default$iv2;
                                    anonymousClass2.L$2 = entry2;
                                    anonymousClass2.L$3 = resolvedHostPath;
                                    anonymousClass2.L$4 = name2;
                                    anonymousClass2.Z$0 = probedWritable;
                                    anonymousClass2.label = 3;
                                    if (mountedFoldersStore2.m9599saveToDiskgIAlus(value, anonymousClass2) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    resolvedHostPath2 = resolvedHostPath;
                                    mountedFoldersStore3 = mountedFoldersStore2;
                                    entry3 = entry2;
                                    probedWritable2 = probedWritable;
                                    function0 = mountedFoldersStore3.onChange;
                                    if (function0 != null) {
                                        function0.invoke();
                                    }
                                    AppLogger appLogger = AppLogger.INSTANCE;
                                    if (probedWritable2) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    appLogger.info(TAG, "add: name=" + name2 + " host=" + resolvedHostPath2 + " writable=" + z6 + StringUtils.SPACE + mountedFoldersStore3.storageDiag(mountedFoldersStore3.context));
                                    entry = entry3;
                                    $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                                }
                            } else {
                                entry = null;
                            }
                        }
                        $this$withLock_u24default$iv.unlock(owner$iv);
                        return entry;
                    } catch (Throwable th) {
                        th = th;
                        Mutex $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                        $this$withLock_u24default$iv3.unlock(owner$iv);
                        throw th;
                    }
                case 1:
                    boolean userAllowWrite3 = anonymousClass2.Z$0;
                    Mutex $this$withLock_u24default$iv4 = (Mutex) anonymousClass2.L$3;
                    customName = (String) anonymousClass2.L$2;
                    Uri treeUri3 = (Uri) anonymousClass2.L$1;
                    mountedFoldersStore = (MountedFoldersStore) anonymousClass2.L$0;
                    ResultKt.throwOnFailure($result);
                    treeUri2 = treeUri3;
                    owner$iv = null;
                    $this$withLock_u24default$iv = $this$withLock_u24default$iv4;
                    userAllowWrite2 = userAllowWrite3;
                    i = 0;
                    it = mountedFoldersStore.sanitizeName(customName);
                    if (it.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        it = null;
                    }
                    if (it == null) {
                        entry = null;
                    } else {
                        name = it;
                        $this$any$iv = mountedFoldersStore._entries.getValue();
                        if ($this$any$iv instanceof Collection) {
                            it2 = $this$any$iv.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    element$iv = it2.next();
                                    if (StringsKt.equals(((Entry) element$iv).getName(), name, true)) {
                                        z2 = true;
                                    }
                                } else {
                                    z2 = false;
                                }
                            }
                        } else {
                            it2 = $this$any$iv.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    element$iv = it2.next();
                                    if (StringsKt.equals(((Entry) element$iv).getName(), name, true)) {
                                        z2 = true;
                                    }
                                } else {
                                    z2 = false;
                                }
                            }
                        }
                        if (z2) {
                            entry = null;
                        } else {
                            Context context2 = mountedFoldersStore.context;
                            anonymousClass2.L$0 = mountedFoldersStore;
                            anonymousClass2.L$1 = treeUri2;
                            anonymousClass2.L$2 = $this$withLock_u24default$iv;
                            anonymousClass2.L$3 = name;
                            anonymousClass2.Z$0 = userAllowWrite2;
                            anonymousClass2.label = 2;
                            objResolvePosixPath = mountedFoldersStore.resolvePosixPath(treeUri2, context2, anonymousClass2);
                            if (objResolvePosixPath == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            mountedFoldersStore2 = mountedFoldersStore;
                            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                            name2 = name;
                            resolvedHostPath = (String) objResolvePosixPath;
                            if (resolvedHostPath == null) {
                                AppLogger.INSTANCE.warning(TAG, "add: rejected non-resolvable URI " + treeUri2);
                                $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                                entry = null;
                            } else {
                                String treeDocumentId2 = DocumentsContract.getTreeDocumentId(treeUri2);
                                Intrinsics.checkNotNullExpressionValue(treeDocumentId2, "getTreeDocumentId(...)");
                                lastPathSegment = treeUri2.getLastPathSegment();
                                if (lastPathSegment == null) {
                                    lastPathSegment = "";
                                }
                                strSubstringAfterLast = StringsKt.substringAfterLast(treeDocumentId2, AbstractJsonLexerKt.COLON, lastPathSegment);
                                if (strSubstringAfterLast.length() == 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z3) {
                                    strSubstringAfterLast = name2;
                                }
                                String str3 = strSubstringAfterLast;
                                probedWritable = mountedFoldersStore2.probeWritable(resolvedHostPath);
                                String string2 = treeUri2.toString();
                                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                if (probedWritable) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (userAllowWrite2) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                entry2 = new Entry((String) null, name2, str3, string2, 0L, z4, z5, resolvedHostPath, 17, (DefaultConstructorMarker) null);
                                mountedFoldersStore2._entries.setValue(CollectionsKt.plus((Collection<? extends Entry>) mountedFoldersStore2._entries.getValue(), entry2));
                                value = mountedFoldersStore2._entries.getValue();
                                anonymousClass2.L$0 = mountedFoldersStore2;
                                anonymousClass2.L$1 = $this$withLock_u24default$iv2;
                                anonymousClass2.L$2 = entry2;
                                anonymousClass2.L$3 = resolvedHostPath;
                                anonymousClass2.L$4 = name2;
                                anonymousClass2.Z$0 = probedWritable;
                                anonymousClass2.label = 3;
                                if (mountedFoldersStore2.m9599saveToDiskgIAlus(value, anonymousClass2) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                resolvedHostPath2 = resolvedHostPath;
                                mountedFoldersStore3 = mountedFoldersStore2;
                                entry3 = entry2;
                                probedWritable2 = probedWritable;
                                function0 = mountedFoldersStore3.onChange;
                                if (function0 != null) {
                                    function0.invoke();
                                }
                                AppLogger appLogger2 = AppLogger.INSTANCE;
                                if (probedWritable2) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                appLogger2.info(TAG, "add: name=" + name2 + " host=" + resolvedHostPath2 + " writable=" + z6 + StringUtils.SPACE + mountedFoldersStore3.storageDiag(mountedFoldersStore3.context));
                                entry = entry3;
                                $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                            }
                        }
                    }
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    return entry;
                case 2:
                    userAllowWrite2 = anonymousClass2.Z$0;
                    String name3 = (String) anonymousClass2.L$3;
                    owner$iv = null;
                    $this$withLock_u24default$iv2 = (Mutex) anonymousClass2.L$2;
                    treeUri2 = (Uri) anonymousClass2.L$1;
                    MountedFoldersStore mountedFoldersStore4 = (MountedFoldersStore) anonymousClass2.L$0;
                    ResultKt.throwOnFailure($result);
                    objResolvePosixPath = $result;
                    mountedFoldersStore2 = mountedFoldersStore4;
                    i = 0;
                    name2 = name3;
                    resolvedHostPath = (String) objResolvePosixPath;
                    if (resolvedHostPath == null) {
                        AppLogger.INSTANCE.warning(TAG, "add: rejected non-resolvable URI " + treeUri2);
                        $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                        entry = null;
                    } else {
                        String treeDocumentId3 = DocumentsContract.getTreeDocumentId(treeUri2);
                        Intrinsics.checkNotNullExpressionValue(treeDocumentId3, "getTreeDocumentId(...)");
                        lastPathSegment = treeUri2.getLastPathSegment();
                        if (lastPathSegment == null) {
                            lastPathSegment = "";
                        }
                        strSubstringAfterLast = StringsKt.substringAfterLast(treeDocumentId3, AbstractJsonLexerKt.COLON, lastPathSegment);
                        if (strSubstringAfterLast.length() == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            strSubstringAfterLast = name2;
                        }
                        String str4 = strSubstringAfterLast;
                        probedWritable = mountedFoldersStore2.probeWritable(resolvedHostPath);
                        String string3 = treeUri2.toString();
                        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                        if (probedWritable) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (userAllowWrite2) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        entry2 = new Entry((String) null, name2, str4, string3, 0L, z4, z5, resolvedHostPath, 17, (DefaultConstructorMarker) null);
                        mountedFoldersStore2._entries.setValue(CollectionsKt.plus((Collection<? extends Entry>) mountedFoldersStore2._entries.getValue(), entry2));
                        value = mountedFoldersStore2._entries.getValue();
                        anonymousClass2.L$0 = mountedFoldersStore2;
                        anonymousClass2.L$1 = $this$withLock_u24default$iv2;
                        anonymousClass2.L$2 = entry2;
                        anonymousClass2.L$3 = resolvedHostPath;
                        anonymousClass2.L$4 = name2;
                        anonymousClass2.Z$0 = probedWritable;
                        anonymousClass2.label = 3;
                        if (mountedFoldersStore2.m9599saveToDiskgIAlus(value, anonymousClass2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        resolvedHostPath2 = resolvedHostPath;
                        mountedFoldersStore3 = mountedFoldersStore2;
                        entry3 = entry2;
                        probedWritable2 = probedWritable;
                        function0 = mountedFoldersStore3.onChange;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        AppLogger appLogger3 = AppLogger.INSTANCE;
                        if (probedWritable2) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        appLogger3.info(TAG, "add: name=" + name2 + " host=" + resolvedHostPath2 + " writable=" + z6 + StringUtils.SPACE + mountedFoldersStore3.storageDiag(mountedFoldersStore3.context));
                        entry = entry3;
                        $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                    }
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    return entry;
                case 3:
                    probedWritable2 = anonymousClass2.Z$0;
                    name2 = (String) anonymousClass2.L$4;
                    resolvedHostPath2 = (String) anonymousClass2.L$3;
                    entry3 = (Entry) anonymousClass2.L$2;
                    owner$iv = null;
                    $this$withLock_u24default$iv2 = (Mutex) anonymousClass2.L$1;
                    mountedFoldersStore3 = (MountedFoldersStore) anonymousClass2.L$0;
                    ResultKt.throwOnFailure($result);
                    ((Result) $result).getValue();
                    function0 = mountedFoldersStore3.onChange;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    AppLogger appLogger4 = AppLogger.INSTANCE;
                    if (probedWritable2) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    appLogger4.info(TAG, "add: name=" + name2 + " host=" + resolvedHostPath2 + " writable=" + z6 + StringUtils.SPACE + mountedFoldersStore3.storageDiag(mountedFoldersStore3.context));
                    entry = entry3;
                    $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    return entry;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private final String storageDiag(Context context) {
        String legacyView;
        int sdk = Build.VERSION.SDK_INT;
        if (sdk >= 30) {
            return "sdk=" + sdk + " allFilesAccess=" + Environment.isExternalStorageManager();
        }
        boolean read = context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0;
        boolean write = context.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0;
        if (sdk >= 29) {
            legacyView = String.valueOf(Environment.isExternalStorageLegacy());
        } else {
            legacyView = "n/a(pre-Q)";
        }
        return "sdk=" + sdk + " readGranted=" + read + " writeGranted=" + write + " legacyView=" + legacyView;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00ab A[Catch: all -> 0x0164, TryCatch #0 {all -> 0x0164, blocks: (B:23:0x008c, B:24:0x00a5, B:26:0x00ab, B:28:0x00bf, B:30:0x00c4, B:33:0x00d9, B:34:0x00e2, B:36:0x00e8, B:40:0x00fe, B:47:0x0132, B:46:0x0128, B:48:0x0136, B:43:0x0104), top: B:64:0x008c, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00bf A[Catch: all -> 0x0164, TryCatch #0 {all -> 0x0164, blocks: (B:23:0x008c, B:24:0x00a5, B:26:0x00ab, B:28:0x00bf, B:30:0x00c4, B:33:0x00d9, B:34:0x00e2, B:36:0x00e8, B:40:0x00fe, B:47:0x0132, B:46:0x0128, B:48:0x0136, B:43:0x0104), top: B:64:0x008c, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d9 A[Catch: all -> 0x0164, TryCatch #0 {all -> 0x0164, blocks: (B:23:0x008c, B:24:0x00a5, B:26:0x00ab, B:28:0x00bf, B:30:0x00c4, B:33:0x00d9, B:34:0x00e2, B:36:0x00e8, B:40:0x00fe, B:47:0x0132, B:46:0x0128, B:48:0x0136, B:43:0x0104), top: B:64:0x008c, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00e8 A[Catch: all -> 0x0164, TryCatch #0 {all -> 0x0164, blocks: (B:23:0x008c, B:24:0x00a5, B:26:0x00ab, B:28:0x00bf, B:30:0x00c4, B:33:0x00d9, B:34:0x00e2, B:36:0x00e8, B:40:0x00fe, B:47:0x0132, B:46:0x0128, B:48:0x0136, B:43:0x0104), top: B:64:0x008c, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0102  */
    /* JADX WARN: Code duplicated, block: B:50:0x014c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x014d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0154 A[Catch: all -> 0x004a, TryCatch #2 {all -> 0x004a, blocks: (B:13:0x003f, B:53:0x0150, B:55:0x0154, B:57:0x0158), top: B:68:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:72:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object remove(String id, Continuation<? super Boolean> continuation) throws Throwable {
        C15001 c15001;
        int $i$f$withLock;
        MountedFoldersStore mountedFoldersStore;
        String id2;
        Mutex $this$withLock_u24default$iv;
        Object owner$iv;
        List<Entry> value;
        Collection destination$iv$iv;
        List after;
        Iterator it;
        Object element$iv;
        Entry e;
        Object objM13175constructorimpl;
        Entry it2;
        boolean z;
        Entry it3;
        Function0<Unit> function0;
        if (continuation instanceof C15001) {
            c15001 = (C15001) continuation;
            if ((c15001.label & Integer.MIN_VALUE) != 0) {
                c15001.label -= Integer.MIN_VALUE;
            } else {
                c15001 = new C15001(continuation);
            }
        } else {
            c15001 = new C15001(continuation);
        }
        C15001 c15002 = c15001;
        Object $result = c15002.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c15002.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Mutex $this$withLock_u24default$iv2 = this.mutex;
                $i$f$withLock = 0;
                c15002.L$0 = this;
                c15002.L$1 = id;
                c15002.L$2 = $this$withLock_u24default$iv2;
                c15002.label = 1;
                if ($this$withLock_u24default$iv2.lock(null, c15002) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mountedFoldersStore = this;
                id2 = id;
                $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                owner$iv = null;
                try {
                    value = mountedFoldersStore._entries.getValue();
                    List<Entry> $this$filterNotTo$iv$iv = value;
                    destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filterNotTo$iv$iv) {
                        it3 = (Entry) element$iv$iv;
                        if (!Intrinsics.areEqual(it3.getId(), id2)) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    after = (List) destination$iv$iv;
                    if (after.size() == value.size()) {
                        z = false;
                    } else {
                        List<Entry> $this$firstOrNull$iv = value;
                        it = $this$firstOrNull$iv.iterator();
                        do {
                            if (it.hasNext()) {
                                element$iv = it.next();
                                it2 = (Entry) element$iv;
                            } else {
                                element$iv = null;
                            }
                            e = (Entry) element$iv;
                            if (e != null) {
                                try {
                                    Result.Companion companion = Result.INSTANCE;
                                    MountedFoldersStore $this$remove_u24lambda_u2411_u24lambda_u2410_u24lambda_u249 = mountedFoldersStore;
                                    $this$remove_u24lambda_u2411_u24lambda_u2410_u24lambda_u249.context.getContentResolver().releasePersistableUriPermission(Uri.parse(e.getTreeUri()), 3);
                                    objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                                } catch (Throwable th) {
                                    Result.Companion companion2 = Result.INSTANCE;
                                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                }
                                Result.m13174boximpl(objM13175constructorimpl);
                            }
                            mountedFoldersStore._entries.setValue(after);
                            c15002.L$0 = mountedFoldersStore;
                            c15002.L$1 = $this$withLock_u24default$iv;
                            c15002.L$2 = null;
                            c15002.label = 2;
                            if (mountedFoldersStore.m9599saveToDiskgIAlus(after, c15002) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            function0 = mountedFoldersStore.onChange;
                            if (function0 != null) {
                                function0.invoke();
                            }
                            z = true;
                            break;
                        } while (!Intrinsics.areEqual(it2.getId(), id2));
                        e = (Entry) element$iv;
                        if (e != null) {
                            Result.Companion companion3 = Result.INSTANCE;
                            MountedFoldersStore $this$remove_u24lambda_u2411_u24lambda_u2410_u24lambda_u2410 = mountedFoldersStore;
                            $this$remove_u24lambda_u2411_u24lambda_u2410_u24lambda_u2410.context.getContentResolver().releasePersistableUriPermission(Uri.parse(e.getTreeUri()), 3);
                            objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                            Result.m13174boximpl(objM13175constructorimpl);
                        }
                        mountedFoldersStore._entries.setValue(after);
                        c15002.L$0 = mountedFoldersStore;
                        c15002.L$1 = $this$withLock_u24default$iv;
                        c15002.L$2 = null;
                        c15002.label = 2;
                        if (mountedFoldersStore.m9599saveToDiskgIAlus(after, c15002) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        function0 = mountedFoldersStore.onChange;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        z = true;
                    }
                    Boolean boolBoxBoolean = Boxing.boxBoolean(z);
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    return boolBoxBoolean;
                } catch (Throwable th2) {
                    th = th2;
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    throw th;
                }
            case 1:
                owner$iv = null;
                $this$withLock_u24default$iv = (Mutex) c15002.L$2;
                String id3 = (String) c15002.L$1;
                MountedFoldersStore mountedFoldersStore2 = (MountedFoldersStore) c15002.L$0;
                ResultKt.throwOnFailure($result);
                $i$f$withLock = 0;
                id2 = id3;
                mountedFoldersStore = mountedFoldersStore2;
                value = mountedFoldersStore._entries.getValue();
                List<Entry> $this$filterNotTo$iv$iv2 = value;
                destination$iv$iv = new ArrayList();
                while (r17.hasNext()) {
                    it3 = (Entry) element$iv$iv;
                    if (!Intrinsics.areEqual(it3.getId(), id2)) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                after = (List) destination$iv$iv;
                if (after.size() == value.size()) {
                    z = false;
                } else {
                    List<Entry> $this$firstOrNull$iv2 = value;
                    it = $this$firstOrNull$iv2.iterator();
                    do {
                        if (it.hasNext()) {
                            element$iv = it.next();
                            it2 = (Entry) element$iv;
                        } else {
                            element$iv = null;
                        }
                        e = (Entry) element$iv;
                        if (e != null) {
                            Result.Companion companion4 = Result.INSTANCE;
                            MountedFoldersStore $this$remove_u24lambda_u2411_u24lambda_u2410_u24lambda_u2411 = mountedFoldersStore;
                            $this$remove_u24lambda_u2411_u24lambda_u2410_u24lambda_u2411.context.getContentResolver().releasePersistableUriPermission(Uri.parse(e.getTreeUri()), 3);
                            objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                            Result.m13174boximpl(objM13175constructorimpl);
                        }
                        mountedFoldersStore._entries.setValue(after);
                        c15002.L$0 = mountedFoldersStore;
                        c15002.L$1 = $this$withLock_u24default$iv;
                        c15002.L$2 = null;
                        c15002.label = 2;
                        if (mountedFoldersStore.m9599saveToDiskgIAlus(after, c15002) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        function0 = mountedFoldersStore.onChange;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        z = true;
                    } while (!Intrinsics.areEqual(it2.getId(), id2));
                    e = (Entry) element$iv;
                    if (e != null) {
                        Result.Companion companion5 = Result.INSTANCE;
                        MountedFoldersStore $this$remove_u24lambda_u2411_u24lambda_u2410_u24lambda_u2412 = mountedFoldersStore;
                        $this$remove_u24lambda_u2411_u24lambda_u2410_u24lambda_u2412.context.getContentResolver().releasePersistableUriPermission(Uri.parse(e.getTreeUri()), 3);
                        objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                        Result.m13174boximpl(objM13175constructorimpl);
                    }
                    mountedFoldersStore._entries.setValue(after);
                    c15002.L$0 = mountedFoldersStore;
                    c15002.L$1 = $this$withLock_u24default$iv;
                    c15002.L$2 = null;
                    c15002.label = 2;
                    if (mountedFoldersStore.m9599saveToDiskgIAlus(after, c15002) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    function0 = mountedFoldersStore.onChange;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    z = true;
                }
                Boolean boolBoxBoolean2 = Boxing.boxBoolean(z);
                $this$withLock_u24default$iv.unlock(owner$iv);
                return boolBoxBoolean2;
            case 2:
                owner$iv = null;
                $this$withLock_u24default$iv = (Mutex) c15002.L$1;
                mountedFoldersStore = (MountedFoldersStore) c15002.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    ((Result) $result).getValue();
                    function0 = mountedFoldersStore.onChange;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    z = true;
                    Boolean boolBoxBoolean3 = Boxing.boxBoolean(z);
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    return boolBoxBoolean3;
                } catch (Throwable th3) {
                    th = th3;
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b5 A[Catch: all -> 0x004a, TryCatch #0 {all -> 0x004a, blocks: (B:13:0x003f, B:65:0x018c, B:67:0x0191, B:69:0x0195, B:23:0x0096, B:32:0x00b5, B:34:0x00c3, B:53:0x0111, B:54:0x012f, B:56:0x0135, B:58:0x0148, B:60:0x0163, B:61:0x0169, B:37:0x00d0, B:38:0x00d4, B:40:0x00da, B:42:0x00f0), top: B:74:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00d0 A[Catch: all -> 0x004a, TryCatch #0 {all -> 0x004a, blocks: (B:13:0x003f, B:65:0x018c, B:67:0x0191, B:69:0x0195, B:23:0x0096, B:32:0x00b5, B:34:0x00c3, B:53:0x0111, B:54:0x012f, B:56:0x0135, B:58:0x0148, B:60:0x0163, B:61:0x0169, B:37:0x00d0, B:38:0x00d4, B:40:0x00da, B:42:0x00f0), top: B:74:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00da A[Catch: all -> 0x004a, TryCatch #0 {all -> 0x004a, blocks: (B:13:0x003f, B:65:0x018c, B:67:0x0191, B:69:0x0195, B:23:0x0096, B:32:0x00b5, B:34:0x00c3, B:53:0x0111, B:54:0x012f, B:56:0x0135, B:58:0x0148, B:60:0x0163, B:61:0x0169, B:37:0x00d0, B:38:0x00d4, B:40:0x00da, B:42:0x00f0), top: B:74:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00f0 A[Catch: all -> 0x004a, TryCatch #0 {all -> 0x004a, blocks: (B:13:0x003f, B:65:0x018c, B:67:0x0191, B:69:0x0195, B:23:0x0096, B:32:0x00b5, B:34:0x00c3, B:53:0x0111, B:54:0x012f, B:56:0x0135, B:58:0x0148, B:60:0x0163, B:61:0x0169, B:37:0x00d0, B:38:0x00d4, B:40:0x00da, B:42:0x00f0), top: B:74:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:49:0x0104 A[LOOP:1: B:38:0x00d4->B:49:0x0104, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x010d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0111 A[Catch: all -> 0x004a, TryCatch #0 {all -> 0x004a, blocks: (B:13:0x003f, B:65:0x018c, B:67:0x0191, B:69:0x0195, B:23:0x0096, B:32:0x00b5, B:34:0x00c3, B:53:0x0111, B:54:0x012f, B:56:0x0135, B:58:0x0148, B:60:0x0163, B:61:0x0169, B:37:0x00d0, B:38:0x00d4, B:40:0x00da, B:42:0x00f0), top: B:74:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0135 A[Catch: all -> 0x004a, TryCatch #0 {all -> 0x004a, blocks: (B:13:0x003f, B:65:0x018c, B:67:0x0191, B:69:0x0195, B:23:0x0096, B:32:0x00b5, B:34:0x00c3, B:53:0x0111, B:54:0x012f, B:56:0x0135, B:58:0x0148, B:60:0x0163, B:61:0x0169, B:37:0x00d0, B:38:0x00d4, B:40:0x00da, B:42:0x00f0), top: B:74:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0148 A[Catch: all -> 0x004a, TryCatch #0 {all -> 0x004a, blocks: (B:13:0x003f, B:65:0x018c, B:67:0x0191, B:69:0x0195, B:23:0x0096, B:32:0x00b5, B:34:0x00c3, B:53:0x0111, B:54:0x012f, B:56:0x0135, B:58:0x0148, B:60:0x0163, B:61:0x0169, B:37:0x00d0, B:38:0x00d4, B:40:0x00da, B:42:0x00f0), top: B:74:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0161  */
    /* JADX WARN: Code duplicated, block: B:63:0x018a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x018b  */
    /* JADX WARN: Code duplicated, block: B:67:0x0191 A[Catch: all -> 0x004a, TryCatch #0 {all -> 0x004a, blocks: (B:13:0x003f, B:65:0x018c, B:67:0x0191, B:69:0x0195, B:23:0x0096, B:32:0x00b5, B:34:0x00c3, B:53:0x0111, B:54:0x012f, B:56:0x0135, B:58:0x0148, B:60:0x0163, B:61:0x0169, B:37:0x00d0, B:38:0x00d4, B:40:0x00da, B:42:0x00f0), top: B:74:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x0102 A[SYNTHETIC] */
    public final Object rename(String id, String newName, Continuation<? super Boolean> continuation) {
        C15011 c15011;
        MountedFoldersStore mountedFoldersStore;
        String id2;
        String id3;
        Mutex $this$withLock_u24default$iv;
        Object owner$iv;
        String it;
        boolean z;
        String trimmed;
        Iterable $this$any$iv;
        Iterator it2;
        boolean z2;
        Entry it3;
        boolean z3;
        boolean z4;
        Collection destination$iv$iv;
        List<Entry> value;
        Entry e;
        Entry entryCopy$default;
        boolean z5;
        Function0<Unit> function0;
        if (continuation instanceof C15011) {
            c15011 = (C15011) continuation;
            if ((c15011.label & Integer.MIN_VALUE) != 0) {
                c15011.label -= Integer.MIN_VALUE;
            } else {
                c15011 = new C15011(continuation);
            }
        } else {
            c15011 = new C15011(continuation);
        }
        C15011 c15012 = c15011;
        Object $result = c15012.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean z6 = true;
        try {
            switch (c15012.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Mutex $this$withLock_u24default$iv2 = this.mutex;
                    c15012.L$0 = this;
                    c15012.L$1 = id;
                    c15012.L$2 = newName;
                    c15012.L$3 = $this$withLock_u24default$iv2;
                    c15012.label = 1;
                    if ($this$withLock_u24default$iv2.lock(null, c15012) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mountedFoldersStore = this;
                    id2 = id;
                    id3 = newName;
                    $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                    owner$iv = null;
                    it = mountedFoldersStore.sanitizeName(id3);
                    if (it.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        it = null;
                    }
                    if (it == null) {
                        z5 = false;
                    } else {
                        trimmed = it;
                        $this$any$iv = mountedFoldersStore._entries.getValue();
                        if (($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                            it2 = $this$any$iv.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    Object element$iv = it2.next();
                                    it3 = (Entry) element$iv;
                                    if (Intrinsics.areEqual(it3.getId(), id2)) {
                                        z3 = true;
                                    } else {
                                        z3 = true;
                                        z4 = StringsKt.equals(it3.getName(), trimmed, true);
                                        if (z4) {
                                            z2 = z3;
                                        } else {
                                            z6 = z3;
                                        }
                                    }
                                    if (z4) {
                                        z2 = z3;
                                    } else {
                                        z6 = z3;
                                    }
                                } else {
                                    z2 = false;
                                }
                            }
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            z5 = false;
                        } else {
                            MutableStateFlow<List<Entry>> mutableStateFlow = mountedFoldersStore._entries;
                            Iterable $this$map$iv = mountedFoldersStore._entries.getValue();
                            destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                            for (Object item$iv$iv : $this$map$iv) {
                                e = (Entry) item$iv$iv;
                                if (Intrinsics.areEqual(e.getId(), id2)) {
                                    entryCopy$default = Entry.copy$default(e, null, trimmed, null, null, 0L, false, false, null, 253, null);
                                } else {
                                    entryCopy$default = e;
                                }
                                destination$iv$iv.add(entryCopy$default);
                            }
                            mutableStateFlow.setValue((List) destination$iv$iv);
                            value = mountedFoldersStore._entries.getValue();
                            c15012.L$0 = mountedFoldersStore;
                            c15012.L$1 = $this$withLock_u24default$iv;
                            c15012.L$2 = null;
                            c15012.L$3 = null;
                            c15012.label = 2;
                            if (mountedFoldersStore.m9599saveToDiskgIAlus(value, c15012) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            function0 = mountedFoldersStore.onChange;
                            if (function0 != null) {
                                function0.invoke();
                            }
                            z5 = true;
                        }
                    }
                    Boolean boolBoxBoolean = Boxing.boxBoolean(z5);
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    return boolBoxBoolean;
                case 1:
                    owner$iv = null;
                    $this$withLock_u24default$iv = (Mutex) c15012.L$3;
                    String newName2 = (String) c15012.L$2;
                    String id4 = (String) c15012.L$1;
                    MountedFoldersStore mountedFoldersStore2 = (MountedFoldersStore) c15012.L$0;
                    ResultKt.throwOnFailure($result);
                    id3 = newName2;
                    mountedFoldersStore = mountedFoldersStore2;
                    id2 = id4;
                    it = mountedFoldersStore.sanitizeName(id3);
                    if (it.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        it = null;
                    }
                    if (it == null) {
                        z5 = false;
                    } else {
                        trimmed = it;
                        $this$any$iv = mountedFoldersStore._entries.getValue();
                        if ($this$any$iv instanceof Collection) {
                            it2 = $this$any$iv.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    Object element$iv2 = it2.next();
                                    it3 = (Entry) element$iv2;
                                    if (Intrinsics.areEqual(it3.getId(), id2)) {
                                        z3 = true;
                                        if (StringsKt.equals(it3.getName(), trimmed, true)) {
                                        }
                                        if (z4) {
                                            z2 = z3;
                                        } else {
                                            z6 = z3;
                                        }
                                    } else {
                                        z3 = true;
                                    }
                                    if (z4) {
                                        z2 = z3;
                                    } else {
                                        z6 = z3;
                                    }
                                } else {
                                    z2 = false;
                                }
                            }
                        } else {
                            it2 = $this$any$iv.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    Object element$iv3 = it2.next();
                                    it3 = (Entry) element$iv3;
                                    if (Intrinsics.areEqual(it3.getId(), id2)) {
                                        z3 = true;
                                        if (StringsKt.equals(it3.getName(), trimmed, true)) {
                                        }
                                        if (z4) {
                                            z2 = z3;
                                        } else {
                                            z6 = z3;
                                        }
                                    } else {
                                        z3 = true;
                                    }
                                    if (z4) {
                                        z2 = z3;
                                    } else {
                                        z6 = z3;
                                    }
                                } else {
                                    z2 = false;
                                }
                            }
                        }
                        if (z2) {
                            z5 = false;
                        } else {
                            MutableStateFlow<List<Entry>> mutableStateFlow2 = mountedFoldersStore._entries;
                            Iterable $this$map$iv2 = mountedFoldersStore._entries.getValue();
                            destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                            while (r16.hasNext()) {
                                e = (Entry) item$iv$iv;
                                if (Intrinsics.areEqual(e.getId(), id2)) {
                                    entryCopy$default = Entry.copy$default(e, null, trimmed, null, null, 0L, false, false, null, 253, null);
                                } else {
                                    entryCopy$default = e;
                                }
                                destination$iv$iv.add(entryCopy$default);
                            }
                            mutableStateFlow2.setValue((List) destination$iv$iv);
                            value = mountedFoldersStore._entries.getValue();
                            c15012.L$0 = mountedFoldersStore;
                            c15012.L$1 = $this$withLock_u24default$iv;
                            c15012.L$2 = null;
                            c15012.L$3 = null;
                            c15012.label = 2;
                            if (mountedFoldersStore.m9599saveToDiskgIAlus(value, c15012) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            function0 = mountedFoldersStore.onChange;
                            if (function0 != null) {
                                function0.invoke();
                            }
                            z5 = true;
                        }
                    }
                    Boolean boolBoxBoolean2 = Boxing.boxBoolean(z5);
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    return boolBoxBoolean2;
                case 2:
                    owner$iv = null;
                    $this$withLock_u24default$iv = (Mutex) c15012.L$1;
                    mountedFoldersStore = (MountedFoldersStore) c15012.L$0;
                    ResultKt.throwOnFailure($result);
                    ((Result) $result).getValue();
                    function0 = mountedFoldersStore.onChange;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    z5 = true;
                    Boolean boolBoxBoolean3 = Boxing.boxBoolean(z5);
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    return boolBoxBoolean3;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            $this$withLock_u24default$iv.unlock(owner$iv);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00bb A[Catch: all -> 0x0145, TryCatch #0 {all -> 0x0145, blocks: (B:23:0x0090, B:24:0x00b5, B:26:0x00bb, B:28:0x00ce, B:30:0x00d4, B:34:0x00e0, B:36:0x00fc, B:37:0x0102, B:39:0x010d), top: B:56:0x0090 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:39:0x010d A[Catch: all -> 0x0145, TRY_LEAVE, TryCatch #0 {all -> 0x0145, blocks: (B:23:0x0090, B:24:0x00b5, B:26:0x00bb, B:28:0x00ce, B:30:0x00d4, B:34:0x00e0, B:36:0x00fc, B:37:0x0102, B:39:0x010d), top: B:56:0x0090 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0124 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x0125  */
    /* JADX WARN: Code duplicated, block: B:46:0x012f A[Catch: all -> 0x004e, TryCatch #1 {all -> 0x004e, blocks: (B:13:0x0043, B:44:0x012b, B:46:0x012f, B:49:0x0137), top: B:58:0x0043 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0135  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object setUserAllowWrite(String str, boolean z, Continuation<? super Boolean> continuation) throws Throwable {
        C15021 c15021;
        boolean allow;
        String id;
        MountedFoldersStore mountedFoldersStore;
        Mutex $this$withLock_u24default$iv;
        Object $this$withLock_u24default$iv2;
        Object owner$iv;
        Mutex $this$withLock_u24default$iv3;
        Ref.BooleanRef changed;
        Collection destination$iv$iv;
        List<Entry> value;
        MountedFoldersStore mountedFoldersStore2;
        int i;
        Ref.BooleanRef changed2;
        Entry e;
        Entry entryCopy$default;
        Function0<Unit> function0;
        if (continuation instanceof C15021) {
            c15021 = (C15021) continuation;
            if ((c15021.label & Integer.MIN_VALUE) != 0) {
                c15021.label -= Integer.MIN_VALUE;
            } else {
                c15021 = new C15021(continuation);
            }
        } else {
            c15021 = new C15021(continuation);
        }
        C15021 c15022 = c15021;
        Object $result = c15022.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c15022.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                allow = z;
                id = str;
                Mutex $this$withLock_u24default$iv4 = this.mutex;
                c15022.L$0 = this;
                c15022.L$1 = id;
                c15022.L$2 = $this$withLock_u24default$iv4;
                c15022.Z$0 = allow;
                c15022.label = 1;
                if ($this$withLock_u24default$iv4.lock(null, c15022) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mountedFoldersStore = this;
                $this$withLock_u24default$iv = $this$withLock_u24default$iv4;
                $this$withLock_u24default$iv2 = null;
                try {
                    changed = new Ref.BooleanRef();
                    MutableStateFlow<List<Entry>> mutableStateFlow = mountedFoldersStore._entries;
                    Iterable $this$map$iv = mountedFoldersStore._entries.getValue();
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        e = (Entry) item$iv$iv;
                        if (Intrinsics.areEqual(e.getId(), id) || e.getUserAllowWrite() == allow) {
                            entryCopy$default = e;
                        } else {
                            changed.element = true;
                            entryCopy$default = Entry.copy$default(e, null, null, null, null, 0L, false, allow, null, 191, null);
                        }
                        destination$iv$iv.add(entryCopy$default);
                    }
                    mutableStateFlow.setValue((List) destination$iv$iv);
                    if (changed.element) {
                        value = mountedFoldersStore._entries.getValue();
                        c15022.L$0 = mountedFoldersStore;
                        c15022.L$1 = $this$withLock_u24default$iv;
                        c15022.L$2 = changed;
                        c15022.label = 2;
                        if (mountedFoldersStore.m9599saveToDiskgIAlus(value, c15022) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        owner$iv = $this$withLock_u24default$iv2;
                        $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                        mountedFoldersStore2 = mountedFoldersStore;
                        i = 0;
                        changed2 = changed;
                        function0 = mountedFoldersStore2.onChange;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        changed = changed2;
                    } else {
                        owner$iv = $this$withLock_u24default$iv2;
                        $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                    }
                    Boolean boolBoxBoolean = Boxing.boxBoolean(changed.element);
                    $this$withLock_u24default$iv3.unlock(owner$iv);
                    return boolBoxBoolean;
                } catch (Throwable th) {
                    th = th;
                    owner$iv = $this$withLock_u24default$iv2;
                    $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                    $this$withLock_u24default$iv3.unlock(owner$iv);
                    throw th;
                }
            case 1:
                allow = c15022.Z$0;
                $this$withLock_u24default$iv2 = null;
                $this$withLock_u24default$iv = (Mutex) c15022.L$2;
                id = (String) c15022.L$1;
                mountedFoldersStore = (MountedFoldersStore) c15022.L$0;
                ResultKt.throwOnFailure($result);
                changed = new Ref.BooleanRef();
                MutableStateFlow<List<Entry>> mutableStateFlow2 = mountedFoldersStore._entries;
                Iterable $this$map$iv2 = mountedFoldersStore._entries.getValue();
                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                while (r18.hasNext()) {
                    e = (Entry) item$iv$iv;
                    if (Intrinsics.areEqual(e.getId(), id)) {
                        entryCopy$default = e;
                    } else {
                        entryCopy$default = e;
                    }
                    destination$iv$iv.add(entryCopy$default);
                }
                mutableStateFlow2.setValue((List) destination$iv$iv);
                if (changed.element) {
                    value = mountedFoldersStore._entries.getValue();
                    c15022.L$0 = mountedFoldersStore;
                    c15022.L$1 = $this$withLock_u24default$iv;
                    c15022.L$2 = changed;
                    c15022.label = 2;
                    if (mountedFoldersStore.m9599saveToDiskgIAlus(value, c15022) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    owner$iv = $this$withLock_u24default$iv2;
                    $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                    mountedFoldersStore2 = mountedFoldersStore;
                    i = 0;
                    changed2 = changed;
                    function0 = mountedFoldersStore2.onChange;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    changed = changed2;
                } else {
                    owner$iv = $this$withLock_u24default$iv2;
                    $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                }
                Boolean boolBoxBoolean2 = Boxing.boxBoolean(changed.element);
                $this$withLock_u24default$iv3.unlock(owner$iv);
                return boolBoxBoolean2;
            case 2:
                i = 0;
                changed2 = (Ref.BooleanRef) c15022.L$2;
                owner$iv = null;
                $this$withLock_u24default$iv3 = (Mutex) c15022.L$1;
                mountedFoldersStore2 = (MountedFoldersStore) c15022.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    ((Result) $result).getValue();
                    function0 = mountedFoldersStore2.onChange;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    changed = changed2;
                    Boolean boolBoxBoolean3 = Boxing.boxBoolean(changed.element);
                    $this$withLock_u24default$iv3.unlock(owner$iv);
                    return boolBoxBoolean3;
                } catch (Throwable th2) {
                    th = th2;
                    $this$withLock_u24default$iv3.unlock(owner$iv);
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a2 A[Catch: all -> 0x0128, TryCatch #0 {all -> 0x0128, blocks: (B:23:0x007e, B:24:0x009c, B:26:0x00a2, B:28:0x00b3, B:30:0x00c0, B:35:0x00cf, B:37:0x00e8, B:38:0x00ef, B:40:0x00fb), top: B:57:0x007e }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00b3 A[Catch: all -> 0x0128, TryCatch #0 {all -> 0x0128, blocks: (B:23:0x007e, B:24:0x009c, B:26:0x00a2, B:28:0x00b3, B:30:0x00c0, B:35:0x00cf, B:37:0x00e8, B:38:0x00ef, B:40:0x00fb), top: B:57:0x007e }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00be  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00fb A[Catch: all -> 0x0128, TRY_LEAVE, TryCatch #0 {all -> 0x0128, blocks: (B:23:0x007e, B:24:0x009c, B:26:0x00a2, B:28:0x00b3, B:30:0x00c0, B:35:0x00cf, B:37:0x00e8, B:38:0x00ef, B:40:0x00fb), top: B:57:0x007e }] */
    /* JADX WARN: Code duplicated, block: B:42:0x010d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x010e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0117 A[Catch: all -> 0x004a, TryCatch #1 {all -> 0x004a, blocks: (B:13:0x003f, B:45:0x0113, B:47:0x0117, B:50:0x011e), top: B:59:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:49:0x011c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object refreshWritability(Continuation<? super Unit> continuation) throws Throwable {
        C14991 c14991;
        MountedFoldersStore mountedFoldersStore;
        Mutex $this$withLock_u24default$iv;
        Object $this$withLock_u24default$iv2;
        Object owner$iv;
        Mutex $this$withLock_u24default$iv3;
        Iterable iterable;
        Collection destination$iv$iv;
        List after;
        MountedFoldersStore mountedFoldersStore2;
        int i;
        Entry e;
        String it;
        boolean zProbeWritable;
        boolean probed;
        Entry entryCopy$default;
        boolean z;
        Function0<Unit> function0;
        if (continuation instanceof C14991) {
            c14991 = (C14991) continuation;
            if ((c14991.label & Integer.MIN_VALUE) != 0) {
                c14991.label -= Integer.MIN_VALUE;
            } else {
                c14991 = new C14991(continuation);
            }
        } else {
            c14991 = new C14991(continuation);
        }
        C14991 c14992 = c14991;
        Object $result = c14992.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c14992.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Mutex $this$withLock_u24default$iv4 = this.mutex;
                c14992.L$0 = this;
                c14992.L$1 = $this$withLock_u24default$iv4;
                c14992.label = 1;
                if ($this$withLock_u24default$iv4.lock(null, c14992) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mountedFoldersStore = this;
                $this$withLock_u24default$iv = $this$withLock_u24default$iv4;
                $this$withLock_u24default$iv2 = null;
                try {
                    iterable = (List) mountedFoldersStore._entries.getValue();
                    Iterable $this$map$iv = iterable;
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        e = (Entry) item$iv$iv;
                        it = e.getResolvedHostPath();
                        if (it != null) {
                            zProbeWritable = mountedFoldersStore.probeWritable(it);
                        } else {
                            zProbeWritable = false;
                        }
                        probed = zProbeWritable;
                        if (probed != e.isWritable()) {
                            if (probed) {
                                z = true;
                            } else {
                                z = false;
                            }
                            entryCopy$default = Entry.copy$default(e, null, null, null, null, 0L, z, false, null, 223, null);
                        } else {
                            entryCopy$default = e;
                        }
                        destination$iv$iv.add(entryCopy$default);
                    }
                    after = (List) destination$iv$iv;
                    if (Intrinsics.areEqual(after, iterable)) {
                        owner$iv = $this$withLock_u24default$iv2;
                        $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                    } else {
                        mountedFoldersStore._entries.setValue(after);
                        c14992.L$0 = mountedFoldersStore;
                        c14992.L$1 = $this$withLock_u24default$iv;
                        c14992.label = 2;
                        if (mountedFoldersStore.m9599saveToDiskgIAlus(after, c14992) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        owner$iv = $this$withLock_u24default$iv2;
                        $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                        mountedFoldersStore2 = mountedFoldersStore;
                        i = 0;
                        function0 = mountedFoldersStore2.onChange;
                        if (function0 != null) {
                            function0.invoke();
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    $this$withLock_u24default$iv3.unlock(owner$iv);
                    return unit;
                } catch (Throwable th) {
                    th = th;
                    owner$iv = $this$withLock_u24default$iv2;
                    $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                    $this$withLock_u24default$iv3.unlock(owner$iv);
                    throw th;
                }
            case 1:
                $this$withLock_u24default$iv2 = null;
                $this$withLock_u24default$iv = (Mutex) c14992.L$1;
                mountedFoldersStore = (MountedFoldersStore) c14992.L$0;
                ResultKt.throwOnFailure($result);
                iterable = (List) mountedFoldersStore._entries.getValue();
                Iterable $this$map$iv2 = iterable;
                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                while (r16.hasNext()) {
                    e = (Entry) item$iv$iv;
                    it = e.getResolvedHostPath();
                    if (it != null) {
                        zProbeWritable = mountedFoldersStore.probeWritable(it);
                    } else {
                        zProbeWritable = false;
                    }
                    probed = zProbeWritable;
                    if (probed != e.isWritable()) {
                        if (probed) {
                            z = true;
                        } else {
                            z = false;
                        }
                        entryCopy$default = Entry.copy$default(e, null, null, null, null, 0L, z, false, null, 223, null);
                    } else {
                        entryCopy$default = e;
                    }
                    destination$iv$iv.add(entryCopy$default);
                }
                after = (List) destination$iv$iv;
                if (Intrinsics.areEqual(after, iterable)) {
                    mountedFoldersStore._entries.setValue(after);
                    c14992.L$0 = mountedFoldersStore;
                    c14992.L$1 = $this$withLock_u24default$iv;
                    c14992.label = 2;
                    if (mountedFoldersStore.m9599saveToDiskgIAlus(after, c14992) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    owner$iv = $this$withLock_u24default$iv2;
                    $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                    mountedFoldersStore2 = mountedFoldersStore;
                    i = 0;
                    function0 = mountedFoldersStore2.onChange;
                    if (function0 != null) {
                        function0.invoke();
                    }
                } else {
                    owner$iv = $this$withLock_u24default$iv2;
                    $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                }
                Unit unit2 = Unit.INSTANCE;
                $this$withLock_u24default$iv3.unlock(owner$iv);
                return unit2;
            case 2:
                i = 0;
                owner$iv = null;
                $this$withLock_u24default$iv3 = (Mutex) c14992.L$1;
                mountedFoldersStore2 = (MountedFoldersStore) c14992.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    ((Result) $result).getValue();
                    function0 = mountedFoldersStore2.onChange;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    Unit unit3 = Unit.INSTANCE;
                    $this$withLock_u24default$iv3.unlock(owner$iv);
                    return unit3;
                } catch (Throwable th2) {
                    th = th2;
                    $this$withLock_u24default$iv3.unlock(owner$iv);
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.MountedFoldersStore$resolvePosixPath$2, reason: invalid class name */
    /* JADX INFO: compiled from: MountedFoldersStore.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.MountedFoldersStore$resolvePosixPath$2", f = "MountedFoldersStore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Uri $treeUri;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MountedFoldersStore this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Uri uri, MountedFoldersStore mountedFoldersStore, Context context, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$treeUri = uri;
            this.this$0 = mountedFoldersStore;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$treeUri, this.this$0, this.$context, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM13175constructorimpl;
            String volume;
            String str;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    String authority = this.$treeUri.getAuthority();
                    if (!Intrinsics.areEqual(authority, MountedFoldersStore.EXTERNALSTORAGE_AUTHORITY)) {
                        AppLogger.INSTANCE.warning(MountedFoldersStore.TAG, "resolvePosixPath: rejecting non-externalstorage authority=" + authority);
                        return null;
                    }
                    Uri uri = this.$treeUri;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(DocumentsContract.getTreeDocumentId(uri));
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = null;
                    }
                    String docId = (String) objM13175constructorimpl;
                    if (docId == null) {
                        return null;
                    }
                    int sep = StringsKt.indexOf$default((CharSequence) docId, AbstractJsonLexerKt.COLON, 0, false, 6, (Object) null);
                    if (sep < 0) {
                        volume = docId;
                    } else {
                        volume = docId.substring(0, sep);
                        Intrinsics.checkNotNullExpressionValue(volume, "substring(...)");
                    }
                    if (sep < 0) {
                        str = "";
                    } else {
                        String strSubstring = docId.substring(sep + 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        str = strSubstring;
                    }
                    String relPath = str;
                    String volumeRoot = this.this$0.resolveVolumeRoot(this.$context, volume);
                    if (volumeRoot == null) {
                        AppLogger.INSTANCE.warning(MountedFoldersStore.TAG, "resolvePosixPath: unknown volume=" + volume + " in docId=" + docId);
                        return null;
                    }
                    File full = relPath.length() == 0 ? new File(volumeRoot) : new File(volumeRoot, relPath);
                    if (!full.exists() || !full.isDirectory()) {
                        AppLogger.INSTANCE.warning(MountedFoldersStore.TAG, "resolvePosixPath: path missing or not dir: " + full.getAbsolutePath());
                        return null;
                    }
                    String[] children = full.list();
                    if (children != null) {
                        AppLogger.INSTANCE.info(MountedFoldersStore.TAG, "resolvePosixPath: " + full.getAbsolutePath() + " ok childCount=" + children.length);
                    } else {
                        AppLogger.INSTANCE.warning(MountedFoldersStore.TAG, "resolvePosixPath: " + full.getAbsolutePath() + " canRead=" + full.canRead() + " but list()=null (readdir blocked by scoped storage) — mount will read EMPTY on this device");
                    }
                    return full.getAbsolutePath();
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object resolvePosixPath(Uri treeUri, Context context, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(treeUri, this, context, null), continuation);
    }

    public final boolean probeWritable(String hostPath) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(hostPath, "hostPath");
        File dir = new File(hostPath);
        if (!dir.isDirectory()) {
            return false;
        }
        File probe = new File(dir, ".minis-probe-" + UUID.randomUUID());
        try {
            Result.Companion companion = Result.INSTANCE;
            MountedFoldersStore mountedFoldersStore = this;
            FileOutputStream fileOutputStream = new FileOutputStream(probe);
            try {
                FileOutputStream it = fileOutputStream;
                it.write(0);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileOutputStream, null);
                objM13175constructorimpl = Result.m13175constructorimpl(true);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
        }
        Throwable e = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (e != null) {
            AppLogger.INSTANCE.warning(TAG, "probeWritable: " + hostPath + " not writable: " + e.getMessage());
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        Boolean bool = (Boolean) objM13175constructorimpl;
        bool.booleanValue();
        try {
            Result.Companion companion3 = Result.INSTANCE;
            MountedFoldersStore mountedFoldersStore2 = this;
            Result.m13175constructorimpl(Boolean.valueOf(probe.delete()));
        } catch (Throwable th4) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th4));
        }
        boolean it2 = bool.booleanValue();
        return it2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String resolveVolumeRoot(Context context, String volume) {
        Iterable storageVolumes;
        Object element$iv;
        File directory;
        String it;
        boolean z;
        if (StringsKt.equals(volume, "primary", true)) {
            File externalStorageDirectory = Environment.getExternalStorageDirectory();
            if (externalStorageDirectory != null) {
                return externalStorageDirectory.getAbsolutePath();
            }
            return null;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            Object systemService = context.getSystemService(Routes.STORAGE);
            StorageManager sm = systemService instanceof StorageManager ? (StorageManager) systemService : null;
            if (sm != null && (storageVolumes = sm.getStorageVolumes()) != null) {
                Iterable $this$firstOrNull$iv = storageVolumes;
                Iterator it2 = $this$firstOrNull$iv.iterator();
                do {
                    if (!it2.hasNext()) {
                        element$iv = null;
                        break;
                    }
                    element$iv = it2.next();
                    String uuid = ((StorageVolume) element$iv).getUuid();
                    z = false;
                    if (uuid != null && StringsKt.equals(uuid, volume, true)) {
                        z = true;
                    }
                } while (!z);
                StorageVolume storageVolume = (StorageVolume) element$iv;
                if (storageVolume != null && (directory = storageVolume.getDirectory()) != null && (it = directory.getAbsolutePath()) != null) {
                    return it;
                }
            }
        }
        File fallback = new File("/storage/" + volume);
        if (fallback.isDirectory()) {
            return fallback.getAbsolutePath();
        }
        return null;
    }

    private final void loadFromDisk() {
        if (getStoreFile().isFile()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                MountedFoldersStore $this$loadFromDisk_u24lambda_u2428 = this;
                String text = FilesKt.readText$default($this$loadFromDisk_u24lambda_u2428.getStoreFile(), null, 1, null);
                Json this_$iv = JSON;
                this_$iv.getSerializersModule();
                $this$loadFromDisk_u24lambda_u2428._entries.setValue((List) this_$iv.decodeFromString(new ArrayListSerializer(Entry.INSTANCE.serializer()), text));
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX INFO: renamed from: saveToDisk-gIAlu-s, reason: not valid java name */
    public final Object m9599saveToDiskgIAlus(List<Entry> list, Continuation<? super Result<Unit>> continuation) {
        MountedFoldersStore$saveToDisk$1 mountedFoldersStore$saveToDisk$1;
        Object objWithContext;
        if (continuation instanceof MountedFoldersStore$saveToDisk$1) {
            mountedFoldersStore$saveToDisk$1 = (MountedFoldersStore$saveToDisk$1) continuation;
            if ((mountedFoldersStore$saveToDisk$1.label & Integer.MIN_VALUE) != 0) {
                mountedFoldersStore$saveToDisk$1.label -= Integer.MIN_VALUE;
            } else {
                mountedFoldersStore$saveToDisk$1 = new MountedFoldersStore$saveToDisk$1(this, continuation);
            }
        } else {
            mountedFoldersStore$saveToDisk$1 = new MountedFoldersStore$saveToDisk$1(this, continuation);
        }
        Object $result = mountedFoldersStore$saveToDisk$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (mountedFoldersStore$saveToDisk$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                MountedFoldersStore$saveToDisk$2 mountedFoldersStore$saveToDisk$2 = new MountedFoldersStore$saveToDisk$2(this, list, null);
                mountedFoldersStore$saveToDisk$1.label = 1;
                objWithContext = BuildersKt.withContext(io2, mountedFoldersStore$saveToDisk$2, mountedFoldersStore$saveToDisk$1);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return ((Result) objWithContext).getValue();
    }

    private final String sanitizeName(String raw) {
        String trimmed = StringsKt.trim((CharSequence) raw).toString();
        return (Intrinsics.areEqual(trimmed, ".") || Intrinsics.areEqual(trimmed, "..") || StringsKt.contains$default((CharSequence) trimmed, IOUtils.DIR_SEPARATOR_UNIX, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) trimmed, (char) 0, false, 2, (Object) null)) ? "" : StringsKt.take(trimmed, 64);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit JSON$lambda$29(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        Json.setEncodeDefaults(true);
        return Unit.INSTANCE;
    }
}
