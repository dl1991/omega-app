package com.openminis.app.browser;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: InterceptedDialogQueue.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0002\u0017\u0018B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\u000eJ\b\u0010\u0016\u001a\u0004\u0018\u00010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0013\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/browser/InterceptedDialogQueue;", "", "maxEvents", "", "<init>", "(I)V", "events", "", "Lcom/openminis/app/browser/InterceptedDialogQueue$Event;", "dropped", "lock", "record", "", "kind", "", "message", "defaultText", "pageURL", "defaultResponse", "size", "getSize", "()I", "drainReport", "Companion", "Event", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InterceptedDialogQueue {
    public static final int DEFAULT_MAX_EVENTS = 20;
    private int dropped;
    private final List<Event> events;
    private final Object lock;
    private final int maxEvents;
    public static final int $stable = 8;

    public InterceptedDialogQueue() {
        this(0, 1, null);
    }

    public InterceptedDialogQueue(int maxEvents) {
        this.maxEvents = maxEvents;
        this.events = new ArrayList();
        this.lock = new Object();
    }

    public /* synthetic */ InterceptedDialogQueue(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 20 : i);
    }

    /* JADX INFO: compiled from: InterceptedDialogQueue.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J?\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/browser/InterceptedDialogQueue$Event;", "", "kind", "", "message", "defaultText", "pageURL", "defaultResponse", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getKind", "()Ljava/lang/String;", "getMessage", "getDefaultText", "getPageURL", "getDefaultResponse", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Event {
        public static final int $stable = 0;
        private final String defaultResponse;
        private final String defaultText;
        private final String kind;
        private final String message;
        private final String pageURL;

        public static /* synthetic */ Event copy$default(Event event, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = event.kind;
            }
            if ((i & 2) != 0) {
                str2 = event.message;
            }
            String str6 = str2;
            if ((i & 4) != 0) {
                str3 = event.defaultText;
            }
            String str7 = str3;
            if ((i & 8) != 0) {
                str4 = event.pageURL;
            }
            String str8 = str4;
            if ((i & 16) != 0) {
                str5 = event.defaultResponse;
            }
            return event.copy(str, str6, str7, str8, str5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKind() {
            return this.kind;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDefaultText() {
            return this.defaultText;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getPageURL() {
            return this.pageURL;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getDefaultResponse() {
            return this.defaultResponse;
        }

        public final Event copy(String kind, String message, String defaultText, String pageURL, String defaultResponse) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(defaultResponse, "defaultResponse");
            return new Event(kind, message, defaultText, pageURL, defaultResponse);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Event)) {
                return false;
            }
            Event event = (Event) other;
            return Intrinsics.areEqual(this.kind, event.kind) && Intrinsics.areEqual(this.message, event.message) && Intrinsics.areEqual(this.defaultText, event.defaultText) && Intrinsics.areEqual(this.pageURL, event.pageURL) && Intrinsics.areEqual(this.defaultResponse, event.defaultResponse);
        }

        public int hashCode() {
            return (((((((this.kind.hashCode() * 31) + this.message.hashCode()) * 31) + (this.defaultText == null ? 0 : this.defaultText.hashCode())) * 31) + (this.pageURL != null ? this.pageURL.hashCode() : 0)) * 31) + this.defaultResponse.hashCode();
        }

        public String toString() {
            return "Event(kind=" + this.kind + ", message=" + this.message + ", defaultText=" + this.defaultText + ", pageURL=" + this.pageURL + ", defaultResponse=" + this.defaultResponse + ")";
        }

        public Event(String kind, String message, String defaultText, String pageURL, String defaultResponse) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(defaultResponse, "defaultResponse");
            this.kind = kind;
            this.message = message;
            this.defaultText = defaultText;
            this.pageURL = pageURL;
            this.defaultResponse = defaultResponse;
        }

        public final String getKind() {
            return this.kind;
        }

        public final String getMessage() {
            return this.message;
        }

        public final String getDefaultText() {
            return this.defaultText;
        }

        public final String getPageURL() {
            return this.pageURL;
        }

        public final String getDefaultResponse() {
            return this.defaultResponse;
        }
    }

    public final void record(String kind, String message, String defaultText, String pageURL, String defaultResponse) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(defaultResponse, "defaultResponse");
        synchronized (this.lock) {
            if (this.events.size() >= this.maxEvents) {
                this.events.remove(0);
                this.dropped++;
            }
            this.events.add(new Event(kind, message, defaultText, pageURL, defaultResponse));
        }
    }

    public final int getSize() {
        int size;
        synchronized (this.lock) {
            size = this.events.size();
        }
        return size;
    }

    public final String drainReport() {
        synchronized (this.lock) {
            if (this.events.isEmpty()) {
                return null;
            }
            List list = CollectionsKt.toList(this.events);
            int drainedDropped = this.dropped;
            this.events.clear();
            this.dropped = 0;
            Unit unit = Unit.INSTANCE;
            List $this$map$iv = list;
            int $i$f$map = 0;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                Event e = (Event) item$iv$iv;
                StringBuilder $this$drainReport_u24lambda_u244_u24lambda_u243 = new StringBuilder();
                Iterable $this$map$iv2 = $this$map$iv;
                int $i$f$map2 = $i$f$map;
                $this$drainReport_u24lambda_u244_u24lambda_u243.append("- " + e.getKind() + "(): \"" + e.getMessage() + "\"");
                String defaultText = e.getDefaultText();
                if (!(defaultText == null || defaultText.length() == 0)) {
                    $this$drainReport_u24lambda_u244_u24lambda_u243.append(" [default text: \"" + e.getDefaultText() + "\"]");
                }
                if (e.getPageURL() != null) {
                    $this$drainReport_u24lambda_u244_u24lambda_u243.append(" on " + e.getPageURL());
                }
                $this$drainReport_u24lambda_u244_u24lambda_u243.append(" — page received `" + e.getDefaultResponse() + "`");
                destination$iv$iv.add($this$drainReport_u24lambda_u244_u24lambda_u243.toString());
                $this$map$iv = $this$map$iv2;
                $i$f$map = $i$f$map2;
            }
            List lines = CollectionsKt.toMutableList(destination$iv$iv);
            if (drainedDropped > 0) {
                lines.add("- (" + drainedDropped + " earlier dialog" + (drainedDropped == 1 ? "" : "s") + " dropped; only the most recent " + this.maxEvents + " are kept)");
            }
            String plural = list.size() == 1 ? "a dialog" : list.size() + " dialogs";
            return "[Browser Dialog Intercepted] The page tried to show " + plural + ", which was NOT shown to the user — this is headless automation and cannot wait for human input. The page was given the default response shown below and continued running.\n" + CollectionsKt.joinToString$default(lines, StringUtils.LF, null, null, 0, null, null, 62, null) + "\nIf you need a different outcome, use execute_js to drive the page's DOM/JS state directly instead of relying on native dialogs (for example override window.confirm before triggering the action).\n\n[Original tool result below]\n\n";
        }
    }
}
