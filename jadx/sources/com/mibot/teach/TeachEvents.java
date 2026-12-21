package com.mibot.teach;

import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.app.NotificationCompat;
import com.mibot.core.teach.TeachEventKind;
import com.mibot.core.teach.TeachObservation;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: TeachEvents.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/mibot/teach/TeachEvents;", "", "<init>", "()V", "capture", "Lcom/mibot/core/teach/TeachObservation;", NotificationCompat.CATEGORY_EVENT, "Landroid/view/accessibility/AccessibilityEvent;", "displayId", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TeachEvents {
    public static final int $stable = 0;
    public static final TeachEvents INSTANCE = new TeachEvents();

    private TeachEvents() {
    }

    public final TeachObservation capture(AccessibilityEvent event, int displayId) {
        TeachEventKind teachEventKind;
        AccessibilityNodeInfo source;
        String str;
        String str2;
        CharSequence contentDescription;
        CharSequence className;
        String strJoinToString$default;
        String it;
        Intrinsics.checkNotNullParameter(event, "event");
        String viewIdResourceName = null;
        switch (event.getEventType()) {
            case 1:
                teachEventKind = TeachEventKind.Click;
                break;
            case 2:
                teachEventKind = TeachEventKind.LongClick;
                break;
            case 16:
                teachEventKind = TeachEventKind.Text;
                break;
            case 32:
                teachEventKind = TeachEventKind.Window;
                break;
            case 4096:
                teachEventKind = TeachEventKind.Scroll;
                break;
            default:
                return null;
        }
        TeachEventKind kind = teachEventKind;
        try {
            source = event.getSource();
        } catch (Exception e) {
            source = null;
        }
        AccessibilityNodeInfo source2 = source;
        boolean password = false;
        if (source2 != null) {
            try {
                if (source2.isPassword()) {
                    password = true;
                }
            } finally {
                if (source2 != null) {
                    try {
                        source2.recycle();
                    } catch (Exception e2) {
                    }
                }
            }
        }
        List<CharSequence> text = event.getText();
        String raw = (text == null || (strJoinToString$default = CollectionsKt.joinToString$default(text, StringUtils.SPACE, null, null, 0, null, null, 62, null)) == null || (it = StringsKt.take(strJoinToString$default, 200)) == null || StringsKt.isBlank(it)) ? null : it;
        long eventTime = event.getEventTime();
        CharSequence packageName = event.getPackageName();
        String string = packageName != null ? packageName.toString() : null;
        if (source2 == null || (className = source2.getClassName()) == null || (string = className.toString()) == null) {
            CharSequence className2 = event.getClassName();
            if (className2 != null) {
                String string2 = className2.toString();
                str = string2;
            } else {
                str = null;
            }
        } else {
            str = string2;
        }
        String str3 = kind == TeachEventKind.Window ? raw : null;
        if (source2 == null || (contentDescription = source2.getContentDescription()) == null || (string = contentDescription.toString()) == null) {
            CharSequence contentDescription2 = event.getContentDescription();
            if (contentDescription2 != null) {
                String string3 = contentDescription2.toString();
                str2 = string3;
            } else {
                str2 = null;
            }
        } else {
            str2 = string3;
        }
        if (!password && source2 != null) {
            viewIdResourceName = source2.getViewIdResourceName();
        }
        return new TeachObservation(eventTime, kind, string, str, str3, raw, str2, viewIdResourceName, password, displayId);
    }
}
