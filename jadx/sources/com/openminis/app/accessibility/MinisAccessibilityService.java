package com.openminis.app.accessibility;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Path;
import android.hardware.HardwareBuffer;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import androidx.core.app.NotificationCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mibot.cap.phone.a11y.ScreenAccessibility;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: MinisAccessibilityService.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u0000 72\u00020\u0001:\u0003789B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000f\u001a\u00020\nH\u0016J\b\u0010\u0010\u001a\u00020\nH\u0014J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\nH\u0016J\b\u0010\u0015\u001a\u00020\nH\u0016J\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0017J\u001a\u0010\u0018\u001a\u00020\n2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\tJ\u001a\u0010\u001a\u001a\u00020\n2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\tJ\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0017J\u001a\u0010\u001d\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0006\u0012\u0004\u0018\u00010 0\u001e0\u0017J\u0016\u0010!\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\"J(\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020(2\b\b\u0002\u0010*\u001a\u00020(J&\u0010+\u001a\u00020$2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020-2\u0006\u0010)\u001a\u00020(J\u001c\u00100\u001a\u0002012\b\b\u0002\u00102\u001a\u0002032\b\b\u0002\u0010*\u001a\u00020(H\u0007J\u0016\u00104\u001a\u00020$2\u0006\u00105\u001a\u00020\u001c2\u0006\u00106\u001a\u00020\u001fR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006:"}, d2 = {"Lcom/openminis/app/accessibility/MinisAccessibilityService;", "Lcom/mibot/cap/phone/a11y/ScreenAccessibility;", "<init>", "()V", "eventRing", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Lcom/openminis/app/accessibility/MinisAccessibilityService$RecordedEvent;", "eventListeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lkotlin/Function1;", "", "nodeRegistry", "Lcom/openminis/app/accessibility/NodeRegistry;", "getNodeRegistry", "()Lcom/openminis/app/accessibility/NodeRegistry;", "onCreate", "onServiceConnected", "onAccessibilityEvent", NotificationCompat.CATEGORY_EVENT, "Landroid/view/accessibility/AccessibilityEvent;", "onInterrupt", "onDestroy", "snapshotEvents", "", "addEventListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "removeEventListener", "rootNodes", "Landroid/view/accessibility/AccessibilityNodeInfo;", "windowInfos", "", "", "", "foregroundPackage", "Lkotlin/Pair;", "dispatchSimpleGesture", "", "path", "Landroid/graphics/Path;", "startTime", "", "durationMs", "timeoutMs", "dispatchPinch", "cx", "", "cy", "scale", "captureScreenshot", "Lcom/openminis/app/accessibility/MinisAccessibilityService$ShotResult;", "displayId", "", "setNodeText", "node", "text", "Companion", "RecordedEvent", "ShotResult", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MinisAccessibilityService extends ScreenAccessibility {
    private static final int EVENT_RING_CAP = 1024;
    private static final String TAG = "MinisA11y";
    private static volatile MinisAccessibilityService _instance;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final String SERVICE_ID = "com.omegabot.app/com.openminis.app.accessibility.MinisAccessibilityService";
    private final ConcurrentLinkedQueue<RecordedEvent> eventRing = new ConcurrentLinkedQueue<>();
    private final CopyOnWriteArrayList<Function1<RecordedEvent, Unit>> eventListeners = new CopyOnWriteArrayList<>();
    private final NodeRegistry nodeRegistry = new NodeRegistry();

    /* JADX INFO: compiled from: MinisAccessibilityService.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\r\u001a\u0004\u0018\u00010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/accessibility/MinisAccessibilityService$Companion;", "", "<init>", "()V", "TAG", "", "SERVICE_ID", "getSERVICE_ID", "()Ljava/lang/String;", "EVENT_RING_CAP", "", "_instance", "Lcom/openminis/app/accessibility/MinisAccessibilityService;", "getInstance", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getSERVICE_ID() {
            return MinisAccessibilityService.SERVICE_ID;
        }

        public final MinisAccessibilityService getInstance() {
            return MinisAccessibilityService._instance;
        }
    }

    /* JADX INFO: compiled from: MinisAccessibilityService.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003JA\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/accessibility/MinisAccessibilityService$RecordedEvent;", "", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "", "packageName", "className", "text", "timestamp", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getType", "()Ljava/lang/String;", "getPackageName", "getClassName", "getText", "getTimestamp", "()J", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RecordedEvent {
        public static final int $stable = 0;
        private final String className;
        private final String packageName;
        private final String text;
        private final long timestamp;
        private final String type;

        public static /* synthetic */ RecordedEvent copy$default(RecordedEvent recordedEvent, String str, String str2, String str3, String str4, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = recordedEvent.type;
            }
            if ((i & 2) != 0) {
                str2 = recordedEvent.packageName;
            }
            String str5 = str2;
            if ((i & 4) != 0) {
                str3 = recordedEvent.className;
            }
            String str6 = str3;
            if ((i & 8) != 0) {
                str4 = recordedEvent.text;
            }
            String str7 = str4;
            if ((i & 16) != 0) {
                j = recordedEvent.timestamp;
            }
            return recordedEvent.copy(str, str5, str6, str7, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getClassName() {
            return this.className;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getTimestamp() {
            return this.timestamp;
        }

        public final RecordedEvent copy(String type, String packageName, String className, String text, long timestamp) {
            Intrinsics.checkNotNullParameter(type, "type");
            return new RecordedEvent(type, packageName, className, text, timestamp);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RecordedEvent)) {
                return false;
            }
            RecordedEvent recordedEvent = (RecordedEvent) other;
            return Intrinsics.areEqual(this.type, recordedEvent.type) && Intrinsics.areEqual(this.packageName, recordedEvent.packageName) && Intrinsics.areEqual(this.className, recordedEvent.className) && Intrinsics.areEqual(this.text, recordedEvent.text) && this.timestamp == recordedEvent.timestamp;
        }

        public int hashCode() {
            return (((((((this.type.hashCode() * 31) + (this.packageName == null ? 0 : this.packageName.hashCode())) * 31) + (this.className == null ? 0 : this.className.hashCode())) * 31) + (this.text != null ? this.text.hashCode() : 0)) * 31) + Long.hashCode(this.timestamp);
        }

        public String toString() {
            return "RecordedEvent(type=" + this.type + ", packageName=" + this.packageName + ", className=" + this.className + ", text=" + this.text + ", timestamp=" + this.timestamp + ")";
        }

        public RecordedEvent(String type, String packageName, String className, String text, long timestamp) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type;
            this.packageName = packageName;
            this.className = className;
            this.text = text;
            this.timestamp = timestamp;
        }

        public final String getType() {
            return this.type;
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final String getClassName() {
            return this.className;
        }

        public final String getText() {
            return this.text;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }
    }

    public final NodeRegistry getNodeRegistry() {
        return this.nodeRegistry;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        _instance = this;
        AppLogger.INSTANCE.info(TAG, "service created");
    }

    @Override // com.mibot.cap.phone.a11y.ScreenAccessibility, android.accessibilityservice.AccessibilityService
    protected void onServiceConnected() {
        super.onServiceConnected();
        _instance = this;
        AppLogger.INSTANCE.info(TAG, "service connected (manufacturer=" + Build.MANUFACTURER + ")");
        try {
            AccessibilityRecoveryManager.INSTANCE.markGranted(this);
            AccessibilityRecoveryManager.INSTANCE.refreshRevokedState(this);
        } catch (Throwable t) {
            AppLogger.INSTANCE.warning(TAG, "markGranted failed: " + t.getMessage());
        }
    }

    @Override // com.mibot.cap.phone.a11y.ScreenAccessibility, android.accessibilityservice.AccessibilityService
    public void onAccessibilityEvent(AccessibilityEvent event) {
        String it;
        Intrinsics.checkNotNullParameter(event, "event");
        super.onAccessibilityEvent(event);
        String strEventTypeToString = AccessibilityEvent.eventTypeToString(event.getEventType());
        Intrinsics.checkNotNullExpressionValue(strEventTypeToString, "eventTypeToString(...)");
        CharSequence packageName = event.getPackageName();
        String string = packageName != null ? packageName.toString() : null;
        CharSequence className = event.getClassName();
        String string2 = className != null ? className.toString() : null;
        List<CharSequence> text = event.getText();
        RecordedEvent rec = new RecordedEvent(strEventTypeToString, string, string2, (text == null || (it = CollectionsKt.joinToString$default(text, StringUtils.SPACE, null, null, 0, null, new Function1() { // from class: com.openminis.app.accessibility.MinisAccessibilityService$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MinisAccessibilityService.onAccessibilityEvent$lambda$0((CharSequence) obj);
            }
        }, 30, null)) == null || StringsKt.isBlank(it)) ? null : it, System.currentTimeMillis());
        this.eventRing.offer(rec);
        while (this.eventRing.size() > 1024) {
            this.eventRing.poll();
        }
        Iterator<Function1<RecordedEvent, Unit>> it2 = this.eventListeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            it2.next().invoke(rec);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence onAccessibilityEvent$lambda$0(CharSequence it) {
        String string;
        if (it == null || (string = it.toString()) == null) {
            string = "";
        }
        return string;
    }

    @Override // com.mibot.cap.phone.a11y.ScreenAccessibility, android.accessibilityservice.AccessibilityService
    public void onInterrupt() {
        super.onInterrupt();
        AppLogger.INSTANCE.info(TAG, "service interrupted");
    }

    @Override // com.mibot.cap.phone.a11y.ScreenAccessibility, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        if (_instance == this) {
            _instance = null;
        }
        this.eventRing.clear();
        this.nodeRegistry.clear();
        this.eventListeners.clear();
        AppLogger.INSTANCE.info(TAG, "service destroyed");
    }

    public final List<RecordedEvent> snapshotEvents() {
        return CollectionsKt.toList(this.eventRing);
    }

    public final void addEventListener(Function1<? super RecordedEvent, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.eventListeners.add(listener);
    }

    public final void removeEventListener(Function1<? super RecordedEvent, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.eventListeners.remove(listener);
    }

    public final List<AccessibilityNodeInfo> rootNodes() {
        ArrayList out = new ArrayList();
        try {
            List<AccessibilityWindowInfo> windows = getWindows();
            if (windows == null) {
                windows = CollectionsKt.emptyList();
            }
            for (AccessibilityWindowInfo w : windows) {
                AccessibilityNodeInfo it = w.getRoot();
                if (it != null) {
                    out.add(it);
                }
            }
        } catch (Throwable th) {
        }
        if (out.isEmpty()) {
            try {
                AccessibilityNodeInfo it2 = getRootInActiveWindow();
                if (it2 != null) {
                    out.add(it2);
                }
            } catch (Throwable th2) {
            }
        }
        return out;
    }

    public final List<Map<String, Object>> windowInfos() {
        String str;
        String string;
        ArrayList out = new ArrayList();
        try {
            List<AccessibilityWindowInfo> windows = getWindows();
            if (windows == null) {
                windows = CollectionsKt.emptyList();
            }
            for (AccessibilityWindowInfo w : windows) {
                Pair[] pairArr = new Pair[5];
                pairArr[0] = TuplesKt.to("windowId", Integer.valueOf(w.getId()));
                switch (w.getType()) {
                    case 1:
                        str = "application";
                        break;
                    case 2:
                        str = "input_method";
                        break;
                    case 3:
                        str = "system";
                        break;
                    case 4:
                        str = "overlay";
                        break;
                    default:
                        str = "other";
                        break;
                }
                pairArr[1] = TuplesKt.to(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, str);
                CharSequence title = w.getTitle();
                if (title == null || (string = title.toString()) == null) {
                    string = "";
                }
                pairArr[2] = TuplesKt.to(ChatSearchUnits.TITLE, string);
                pairArr[3] = TuplesKt.to("focused", Boolean.valueOf(w.isFocused()));
                pairArr[4] = TuplesKt.to("active", Boolean.valueOf(w.isActive()));
                out.add(MapsKt.mapOf(pairArr));
            }
        } catch (Throwable th) {
        }
        return out;
    }

    public final Pair<String, String> foregroundPackage() {
        CharSequence className;
        CharSequence packageName;
        try {
            AccessibilityNodeInfo r = getRootInActiveWindow();
            return TuplesKt.to((r == null || (packageName = r.getPackageName()) == null) ? null : packageName.toString(), (r == null || (className = r.getClassName()) == null) ? null : className.toString());
        } catch (Throwable th) {
            return TuplesKt.to(null, null);
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [com.openminis.app.accessibility.MinisAccessibilityService$dispatchSimpleGesture$callback$1] */
    public final boolean dispatchSimpleGesture(Path path, long startTime, long durationMs, long timeoutMs) {
        Intrinsics.checkNotNullParameter(path, "path");
        GestureDescription.StrokeDescription stroke = new GestureDescription.StrokeDescription(path, startTime, durationMs);
        final GestureDescription gesture = new GestureDescription.Builder().addStroke(stroke).build();
        final CountDownLatch done = new CountDownLatch(1);
        final boolean[] ok = {false};
        final ?? r6 = new AccessibilityService.GestureResultCallback() { // from class: com.openminis.app.accessibility.MinisAccessibilityService$dispatchSimpleGesture$callback$1
            @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
            public void onCompleted(GestureDescription g) {
                ok[0] = true;
                done.countDown();
            }

            @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
            public void onCancelled(GestureDescription g) {
                ok[0] = false;
                done.countDown();
            }
        };
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.openminis.app.accessibility.MinisAccessibilityService$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                MinisAccessibilityService.dispatchSimpleGesture$lambda$4(this.f$0, gesture, r6);
            }
        });
        return done.await(timeoutMs, TimeUnit.MILLISECONDS) && ok[0];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispatchSimpleGesture$lambda$4(MinisAccessibilityService this$0, GestureDescription $gesture, MinisAccessibilityService$dispatchSimpleGesture$callback$1 $callback) {
        this$0.dispatchGesture($gesture, $callback, null);
    }

    public final boolean dispatchPinch(float cx, float cy, float scale, long durationMs) {
        Pair pair;
        Pair pair2;
        float finalOffset = RangesKt.coerceAtLeast(200.0f * scale, 20.0f);
        if (scale > 1.0f) {
            pair = TuplesKt.to(TuplesKt.to(Float.valueOf(cx - finalOffset), Float.valueOf(cy)), TuplesKt.to(Float.valueOf(cx - 200.0f), Float.valueOf(cy)));
        } else {
            pair = TuplesKt.to(TuplesKt.to(Float.valueOf(cx - 200.0f), Float.valueOf(cy)), TuplesKt.to(Float.valueOf(cx - finalOffset), Float.valueOf(cy)));
        }
        Pair s0 = (Pair) pair.component1();
        Pair e0 = (Pair) pair.component2();
        if (scale > 1.0f) {
            pair2 = TuplesKt.to(TuplesKt.to(Float.valueOf(cx + finalOffset), Float.valueOf(cy)), TuplesKt.to(Float.valueOf(cx + 200.0f), Float.valueOf(cy)));
        } else {
            pair2 = TuplesKt.to(TuplesKt.to(Float.valueOf(cx + 200.0f), Float.valueOf(cy)), TuplesKt.to(Float.valueOf(cx + finalOffset), Float.valueOf(cy)));
        }
        Pair s1 = (Pair) pair2.component1();
        Pair e1 = (Pair) pair2.component2();
        Path $this$dispatchPinch_u24lambda_u245 = new Path();
        $this$dispatchPinch_u24lambda_u245.moveTo(((Number) s0.getFirst()).floatValue(), ((Number) s0.getSecond()).floatValue());
        $this$dispatchPinch_u24lambda_u245.lineTo(((Number) e0.getFirst()).floatValue(), ((Number) e0.getSecond()).floatValue());
        Path $this$dispatchPinch_u24lambda_u246 = new Path();
        $this$dispatchPinch_u24lambda_u246.moveTo(((Number) s1.getFirst()).floatValue(), ((Number) s1.getSecond()).floatValue());
        $this$dispatchPinch_u24lambda_u246.lineTo(((Number) e1.getFirst()).floatValue(), ((Number) e1.getSecond()).floatValue());
        final GestureDescription gesture = new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription($this$dispatchPinch_u24lambda_u245, 0L, durationMs)).addStroke(new GestureDescription.StrokeDescription($this$dispatchPinch_u24lambda_u246, 0L, durationMs)).build();
        final CountDownLatch done = new CountDownLatch(1);
        final boolean[] ok = {false};
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.openminis.app.accessibility.MinisAccessibilityService$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                MinisAccessibilityService.dispatchPinch$lambda$7(this.f$0, gesture, ok, done);
            }
        });
        return done.await(durationMs + ((long) 2000), TimeUnit.MILLISECONDS) && ok[0];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispatchPinch$lambda$7(MinisAccessibilityService this$0, GestureDescription $gesture, final boolean[] $ok, final CountDownLatch $done) {
        this$0.dispatchGesture($gesture, new AccessibilityService.GestureResultCallback() { // from class: com.openminis.app.accessibility.MinisAccessibilityService$dispatchPinch$1$1
            @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
            public void onCompleted(GestureDescription g) {
                $ok[0] = true;
                $done.countDown();
            }

            @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
            public void onCancelled(GestureDescription g) {
                $ok[0] = false;
                $done.countDown();
            }
        }, null);
    }

    /* JADX INFO: compiled from: MinisAccessibilityService.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/accessibility/MinisAccessibilityService$ShotResult;", "", "bitmap", "Landroid/graphics/Bitmap;", "errorCode", "", "errorMessage", "<init>", "(Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;)V", "getBitmap", "()Landroid/graphics/Bitmap;", "getErrorCode", "()Ljava/lang/String;", "getErrorMessage", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ShotResult {
        public static final int $stable = 8;
        private final Bitmap bitmap;
        private final String errorCode;
        private final String errorMessage;

        public static /* synthetic */ ShotResult copy$default(ShotResult shotResult, Bitmap bitmap, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                bitmap = shotResult.bitmap;
            }
            if ((i & 2) != 0) {
                str = shotResult.errorCode;
            }
            if ((i & 4) != 0) {
                str2 = shotResult.errorMessage;
            }
            return shotResult.copy(bitmap, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getErrorCode() {
            return this.errorCode;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public final ShotResult copy(Bitmap bitmap, String errorCode, String errorMessage) {
            return new ShotResult(bitmap, errorCode, errorMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShotResult)) {
                return false;
            }
            ShotResult shotResult = (ShotResult) other;
            return Intrinsics.areEqual(this.bitmap, shotResult.bitmap) && Intrinsics.areEqual(this.errorCode, shotResult.errorCode) && Intrinsics.areEqual(this.errorMessage, shotResult.errorMessage);
        }

        public int hashCode() {
            return ((((this.bitmap == null ? 0 : this.bitmap.hashCode()) * 31) + (this.errorCode == null ? 0 : this.errorCode.hashCode())) * 31) + (this.errorMessage != null ? this.errorMessage.hashCode() : 0);
        }

        public String toString() {
            return "ShotResult(bitmap=" + this.bitmap + ", errorCode=" + this.errorCode + ", errorMessage=" + this.errorMessage + ")";
        }

        public ShotResult(Bitmap bitmap, String errorCode, String errorMessage) {
            this.bitmap = bitmap;
            this.errorCode = errorCode;
            this.errorMessage = errorMessage;
        }

        public /* synthetic */ ShotResult(Bitmap bitmap, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(bitmap, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2);
        }

        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        public final String getErrorCode() {
            return this.errorCode;
        }

        public final String getErrorMessage() {
            return this.errorMessage;
        }
    }

    public static /* synthetic */ ShotResult captureScreenshot$default(MinisAccessibilityService minisAccessibilityService, int i, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            j = 5000;
        }
        return minisAccessibilityService.captureScreenshot(i, j);
    }

    public final ShotResult captureScreenshot(int displayId, long timeoutMs) {
        final CountDownLatch done = new CountDownLatch(1);
        final AtomicReference resultRef = new AtomicReference(new ShotResult(null, "TIMEOUT", "takeScreenshot timed out"));
        ExecutorService executor = Executors.newSingleThreadExecutor();
        try {
            takeScreenshot(displayId, executor, new AccessibilityService.TakeScreenshotCallback() { // from class: com.openminis.app.accessibility.MinisAccessibilityService.captureScreenshot.1
                @Override // android.accessibilityservice.AccessibilityService.TakeScreenshotCallback
                public void onSuccess(AccessibilityService.ScreenshotResult screenshot) {
                    Intrinsics.checkNotNullParameter(screenshot, "screenshot");
                    try {
                        HardwareBuffer hwBuffer = screenshot.getHardwareBuffer();
                        Intrinsics.checkNotNullExpressionValue(hwBuffer, "getHardwareBuffer(...)");
                        ColorSpace cs = screenshot.getColorSpace();
                        Bitmap bmp = Bitmap.wrapHardwareBuffer(hwBuffer, cs);
                        try {
                            hwBuffer.close();
                        } catch (Throwable th) {
                        }
                        if (bmp == null) {
                            resultRef.set(new ShotResult(null, "DECODE_FAILED", "wrapHardwareBuffer returned null"));
                        } else {
                            Bitmap sw = bmp.copy(Bitmap.Config.ARGB_8888, false);
                            bmp.recycle();
                            resultRef.set(new ShotResult(sw, null, null, 6, null));
                        }
                    } catch (Throwable t) {
                        try {
                            AtomicReference<ShotResult> atomicReference = resultRef;
                            String simpleName = t.getClass().getSimpleName();
                            String message = t.getMessage();
                            if (message == null) {
                                message = "";
                            }
                            atomicReference.set(new ShotResult(null, "DECODE_FAILED", simpleName + ": " + message));
                        } finally {
                            done.countDown();
                        }
                    }
                }

                @Override // android.accessibilityservice.AccessibilityService.TakeScreenshotCallback
                public void onFailure(int errorCode) {
                    resultRef.set(new ShotResult(null, "TAKE_SCREENSHOT_FAILED", "takeScreenshot error code=" + errorCode));
                    done.countDown();
                }
            });
            if (!done.await(timeoutMs, TimeUnit.MILLISECONDS)) {
                AppLogger.INSTANCE.warning(TAG, "takeScreenshot timed out after " + timeoutMs + "ms");
            }
        } catch (Throwable t) {
            try {
                String simpleName = t.getClass().getSimpleName();
                String message = t.getMessage();
                if (message == null) {
                    message = "";
                }
                resultRef.set(new ShotResult(null, "INTERNAL", simpleName + ": " + message));
            } catch (Throwable th) {
                executor.shutdown();
                throw th;
            }
        }
        executor.shutdown();
        Object obj = resultRef.get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (ShotResult) obj;
    }

    public final boolean setNodeText(AccessibilityNodeInfo node, String text) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(text, "text");
        Bundle args = new Bundle();
        args.putCharSequence(AccessibilityNodeInfoCompat.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE, text);
        return node.performAction(2097152, args);
    }
}
