package com.mibot.core.adb;

import androidx.autofill.HintConstants;
import androidx.exifinterface.media.ExifInterface;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.data.db.FolderEntity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: AdbConnectPort.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u008f\u0001\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000e0\f\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0018JL\u0010\u0019\u001a\u0002H\u001a\"\u0004\b\u0000\u0010\u001a26\u0010\u001b\u001a2\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b( \u0012\u0004\u0012\u0002H\u001a0\u001cH\u0086@¢\u0006\u0002\u0010!R\u0016\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000e0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/mibot/core/adb/AdbConnectPort;", "", "property", "Lkotlin/Function0;", "", "finder", "Lcom/mibot/core/adb/AdbServiceFinder;", "cache", "Lcom/mibot/core/adb/PortCache;", "mdnsTimeoutMs", "", "report", "Lkotlin/Function1;", "Lcom/mibot/core/adb/ConnectCandidates;", "", "scan", "Lcom/mibot/core/adb/LocalPortScan;", FolderEntity.ORIGIN_MANUAL, "scanning", "", "localHost", "", "tlsRetryDelayMs", "<init>", "(Lkotlin/jvm/functions/Function0;Lcom/mibot/core/adb/AdbServiceFinder;Lcom/mibot/core/adb/PortCache;JLkotlin/jvm/functions/Function1;Lcom/mibot/core/adb/LocalPortScan;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/lang/String;J)V", "connect", ExifInterface.GPS_DIRECTION_TRUE, AbstractCircuitBreaker.PROPERTY_NAME, "Lkotlin/Function2;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "host", "port", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdbConnectPort {
    public static final String LOCALHOST = "127.0.0.1";
    private final PortCache cache;
    private final AdbServiceFinder finder;
    private final String localHost;
    private final Function0<Integer> manual;
    private final long mdnsTimeoutMs;
    private final Function0<Integer> property;
    private final Function1<ConnectCandidates, Unit> report;
    private final LocalPortScan scan;
    private final Function1<Boolean, Unit> scanning;
    private final long tlsRetryDelayMs;

    /* JADX INFO: renamed from: com.mibot.core.adb.AdbConnectPort$connect$1, reason: invalid class name */
    /* JADX INFO: compiled from: AdbConnectPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.adb.AdbConnectPort", f = "AdbConnectPort.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {84, 105}, m = "connect", n = {"this", AbstractCircuitBreaker.PROPERTY_NAME, "tried", "triedPorts", "last", "rejected", "manualPort", "scanResult", "counts", "connected", "i", "this", AbstractCircuitBreaker.PROPERTY_NAME, "tried", "triedPorts", "rejected", "manualPort", "scanResult", "counts", "connected", "ep", "retried"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$11", "I$1"})
    static final class AnonymousClass1<T> extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdbConnectPort.this.connect(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AdbConnectPort(Function0<Integer> property, AdbServiceFinder finder, PortCache cache, long mdnsTimeoutMs, Function1<? super ConnectCandidates, Unit> report, LocalPortScan scan, Function0<Integer> manual, Function1<? super Boolean, Unit> scanning, String localHost, long tlsRetryDelayMs) {
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(finder, "finder");
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(report, "report");
        Intrinsics.checkNotNullParameter(manual, "manual");
        Intrinsics.checkNotNullParameter(scanning, "scanning");
        Intrinsics.checkNotNullParameter(localHost, "localHost");
        this.property = property;
        this.finder = finder;
        this.cache = cache;
        this.mdnsTimeoutMs = mdnsTimeoutMs;
        this.report = report;
        this.scan = scan;
        this.manual = manual;
        this.scanning = scanning;
        this.localHost = localHost;
        this.tlsRetryDelayMs = tlsRetryDelayMs;
    }

    public /* synthetic */ AdbConnectPort(Function0 function0, AdbServiceFinder adbServiceFinder, PortCache portCache, long j, Function1 function1, LocalPortScan localPortScan, Function0 function2, Function1 function3, String str, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, adbServiceFinder, portCache, (i & 8) != 0 ? 3000L : j, (i & 16) != 0 ? new Function1() { // from class: com.mibot.core.adb.AdbConnectPort$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AdbConnectPort._init_$lambda$0((ConnectCandidates) obj);
            }
        } : function1, (i & 32) != 0 ? null : localPortScan, (i & 64) != 0 ? new Function0() { // from class: com.mibot.core.adb.AdbConnectPort.2
            @Override // kotlin.jvm.functions.Function0
            public final Void invoke() {
                return null;
            }
        } : function2, (i & 128) != 0 ? new Function1() { // from class: com.mibot.core.adb.AdbConnectPort$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AdbConnectPort._init_$lambda$1(((Boolean) obj).booleanValue());
            }
        } : function3, (i & 256) != 0 ? "127.0.0.1" : str, (i & 512) != 0 ? 300L : j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(ConnectCandidates it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(boolean it) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:102:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:104:0x0300  */
    /* JADX WARN: Code duplicated, block: B:105:0x0307  */
    /* JADX WARN: Code duplicated, block: B:107:0x030b  */
    /* JADX WARN: Code duplicated, block: B:108:0x0312  */
    /* JADX WARN: Code duplicated, block: B:110:0x0316  */
    /* JADX WARN: Code duplicated, block: B:111:0x0319  */
    /* JADX WARN: Code duplicated, block: B:148:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:226:0x03d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x029b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x012d  */
    /* JADX WARN: Code duplicated, block: B:42:0x019a A[Catch: all -> 0x0435, TRY_LEAVE, TryCatch #17 {all -> 0x0435, blocks: (B:40:0x0194, B:42:0x019a, B:43:0x01a7), top: B:214:0x0194 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x01d3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:78:0x0273 A[Catch: all -> 0x03e2, TRY_LEAVE, TryCatch #1 {all -> 0x03e2, blocks: (B:76:0x026d, B:78:0x0273), top: B:194:0x026d }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x0286  */
    /* JADX WARN: Code duplicated, block: B:84:0x028c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:87:0x0291  */
    /* JADX WARN: Code duplicated, block: B:90:0x0299  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:138:0x038d -> B:139:0x0397). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x0263 -> B:194:0x026d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x02a9 -> B:204:0x02c1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final <T> java.lang.Object connect(kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.Integer, ? extends T> r30, kotlin.coroutines.Continuation<? super T> r31) {
        /*
            Method dump skipped, instruction units count: 1170
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.adb.AdbConnectPort.connect(kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<AdbEndpoint> connect$local(AdbConnectPort this$0, Integer... ports) {
        Iterable $this$map$iv = ArraysKt.filterNotNull(ports);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            int it = ((Number) item$iv$iv).intValue();
            destination$iv$iv.add(new AdbEndpoint(this$0.localHost, it));
        }
        return (List) destination$iv$iv;
    }
}
