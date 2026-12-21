package com.openminis.app.ui.chat;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.google.common.net.HttpHeaders;
import com.mibot.core.knowledge.AppKnowledgeDrafter;
import com.mibot.core.verify.Verifier;
import com.openminis.app.data.ContextOffload;
import com.openminis.app.data.db.MessageEntity;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: BubbleRowLocator.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002\u0018\u0019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007J\u001c\u0010\r\u001a\u00020\u000e2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0002¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/ui/chat/BubbleRowLocator;", "", "<init>", "()V", "locateUserRow", "Lcom/openminis/app/ui/chat/BubbleRowLocator$Located;", "messages", "", "Lcom/openminis/app/ui/chat/ChatMessage;", "index", "", "rows", "Lcom/openminis/app/data/db/MessageEntity;", "groupSpan", "Lkotlin/ranges/IntRange;", "cutoffFor", "located", "keepBubble", "", "isVisibleUserRow", "partsJson", "", "stripAttachedFiles", "text", HttpHeaders.VIA, "Located", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BubbleRowLocator {
    public static final int $stable = 0;
    public static final BubbleRowLocator INSTANCE = new BubbleRowLocator();

    private BubbleRowLocator() {
    }

    /* JADX INFO: compiled from: BubbleRowLocator.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/ui/chat/BubbleRowLocator$Via;", "", "<init>", "(Ljava/lang/String;I)V", "LINKED", "ORDINAL", AppKnowledgeDrafter.NOTHING, "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Via {
        LINKED,
        ORDINAL,
        NONE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Via> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: BubbleRowLocator.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/openminis/app/ui/chat/BubbleRowLocator$Located;", "", "row", "Lcom/openminis/app/data/db/MessageEntity;", "via", "Lcom/openminis/app/ui/chat/BubbleRowLocator$Via;", "<init>", "(Lcom/openminis/app/data/db/MessageEntity;Lcom/openminis/app/ui/chat/BubbleRowLocator$Via;)V", "getRow", "()Lcom/openminis/app/data/db/MessageEntity;", "getVia", "()Lcom/openminis/app/ui/chat/BubbleRowLocator$Via;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Located {
        public static final int $stable = 0;
        private final MessageEntity row;
        private final Via via;

        public Located(MessageEntity row, Via via) {
            Intrinsics.checkNotNullParameter(via, "via");
            this.row = row;
            this.via = via;
        }

        public final MessageEntity getRow() {
            return this.row;
        }

        public final Via getVia() {
            return this.via;
        }
    }

    public final Located locateUserRow(List<ChatMessage> messages, int index, List<MessageEntity> rows) {
        int count$iv;
        Object element$iv;
        MessageEntity it;
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(rows, "rows");
        ChatMessage bubble = messages.get(index);
        HashSet ids = new HashSet(bubble.getSourceDbIds().size() + 1);
        ids.add(bubble.getId());
        ids.addAll(bubble.getSourceDbIds());
        List<MessageEntity> $this$firstOrNull$iv = rows;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            count$iv = 0;
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (MessageEntity) element$iv;
        } while (!(Intrinsics.areEqual(it.getRole(), "user") && ids.contains(it.getId())));
        MessageEntity it3 = (MessageEntity) element$iv;
        if (it3 != null) {
            return new Located(it3, Via.LINKED);
        }
        Iterable $this$count$iv = messages.subList(0, index);
        if (!($this$count$iv instanceof Collection) || !((Collection) $this$count$iv).isEmpty()) {
            count$iv = 0;
            for (Object element$iv2 : $this$count$iv) {
                if (Intrinsics.areEqual(((ChatMessage) element$iv2).getRole(), "user") && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int ordinal = count$iv;
        int n = 0;
        for (MessageEntity row : rows) {
            if (Intrinsics.areEqual(row.getRole(), "user") && isVisibleUserRow(row.getPartsJson())) {
                if (n == ordinal) {
                    return new Located(row, Via.ORDINAL);
                }
                n++;
            }
        }
        return new Located(null, Via.NONE);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00aa A[SYNTHETIC] */
    public final IntRange groupSpan(List<ChatMessage> messages, int index) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        ChatMessage target = messages.get(index);
        if (!Intrinsics.areEqual(target.getRole(), "user") || target.getSourceDbIds().isEmpty()) {
            return new IntRange(index, index);
        }
        Set rows = CollectionsKt.toSet(target.getSourceDbIds());
        int first = index;
        int last = index;
        List<ChatMessage> $this$forEachIndexed$iv = messages;
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv2 = index$iv + 1;
            if (index$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ChatMessage m = (ChatMessage) item$iv;
            if (Intrinsics.areEqual(m.getRole(), "user")) {
                if (rows.contains(m.getId())) {
                    if (index$iv < first) {
                        first = index$iv;
                    }
                    if (index$iv > last) {
                        last = index$iv;
                    }
                } else {
                    Iterable $this$any$iv = m.getSourceDbIds();
                    boolean z = false;
                    if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                        Iterator it = $this$any$iv.iterator();
                        while (it.hasNext()) {
                            Object element$iv = it.next();
                            Iterator it2 = it;
                            String it3 = (String) element$iv;
                            if (rows.contains(it3)) {
                                z = true;
                                break;
                            }
                            it = it2;
                        }
                    }
                    if (z) {
                        if (index$iv < first) {
                            first = index$iv;
                        }
                        if (index$iv > last) {
                            last = index$iv;
                        }
                    }
                }
            }
            index$iv = index$iv2;
        }
        return new IntRange(first, last);
    }

    public final int cutoffFor(Located located, boolean keepBubble) {
        Intrinsics.checkNotNullParameter(located, "located");
        MessageEntity row = located.getRow();
        if (row == null) {
            return -1;
        }
        int sortOrder = row.getSortOrder();
        return keepBubble ? sortOrder + 1 : sortOrder;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009d  */
    /* JADX WARN: Code duplicated, block: B:31:0x009f  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean isVisibleUserRow(String partsJson) {
        boolean z;
        Intrinsics.checkNotNullParameter(partsJson, "partsJson");
        try {
            JSONArray arr = new JSONArray(partsJson);
            Iterable $this$any$iv = RangesKt.until(0, arr.length());
            if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                return false;
            }
            Iterator it = $this$any$iv.iterator();
            while (it.hasNext()) {
                int element$iv = ((IntIterator) it).nextInt();
                JSONObject o = arr.getJSONObject(element$iv);
                String strOptString = o.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
                if (strOptString != null) {
                    switch (strOptString.hashCode()) {
                        case -900786673:
                            if (strOptString.equals("mediaRef")) {
                                z = true;
                            } else {
                                z = false;
                            }
                            break;
                        case 3556653:
                            if (strOptString.equals("text")) {
                                String v = o.optString("value", "");
                                Intrinsics.checkNotNull(v);
                                z = !StringsKt.startsWith$default(StringsKt.trimStart((CharSequence) v).toString(), ContextOffload.SYSTEM_REMINDER_OPEN, false, 2, (Object) null) && !StringsKt.isBlank(INSTANCE.stripAttachedFiles(v));
                            } else {
                                z = false;
                            }
                            break;
                        case 100313435:
                            if (strOptString.equals(Verifier.IMAGE)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            break;
                        default:
                            z = false;
                            break;
                    }
                } else {
                    z = false;
                }
                if (z) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            return true;
        }
    }

    private final String stripAttachedFiles(String text) {
        int start = StringsKt.indexOf$default((CharSequence) text, "<user-attached-files>", 0, false, 6, (Object) null);
        if (start < 0) {
            return text;
        }
        int end = StringsKt.indexOf$default((CharSequence) text, "</user-attached-files>", start, false, 4, (Object) null);
        String strSubstring = text.substring(0, start);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        if (end < 0) {
            return strSubstring;
        }
        String strSubstring2 = text.substring("</user-attached-files>".length() + end);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring + strSubstring2;
    }
}
