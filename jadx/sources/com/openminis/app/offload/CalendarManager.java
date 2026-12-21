package com.openminis.app.offload;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.CalendarContract;
import androidx.core.content.ContextCompat;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CalendarManager.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J(\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000fJH\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0014\u001a\u00020\u0005J\u0017\u0010\u0015\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¢\u0006\u0002\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/offload/CalendarManager;", "", "<init>", "()V", "hasPermission", "", "context", "Landroid/content/Context;", "hasWritePermission", "listEvents", "", "startMs", "", "endMs", "maxResults", "", "createEvent", ChatSearchUnits.TITLE, "description", "location", "allDay", "getPrimaryCalendarId", "(Landroid/content/Context;)Ljava/lang/Long;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CalendarManager {
    public static final int $stable = 0;
    public static final CalendarManager INSTANCE = new CalendarManager();

    private CalendarManager() {
    }

    public final boolean hasPermission(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ContextCompat.checkSelfPermission(context, "android.permission.READ_CALENDAR") == 0;
    }

    public final boolean hasWritePermission(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ContextCompat.checkSelfPermission(context, "android.permission.WRITE_CALENDAR") == 0;
    }

    public static /* synthetic */ String listEvents$default(CalendarManager calendarManager, Context context, long j, long j2, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 50;
        }
        return calendarManager.listEvents(context, j, j2, i);
    }

    public final String listEvents(Context context, long startMs, long endMs, int maxResults) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!hasPermission(context)) {
            return "Error: READ_CALENDAR permission not granted";
        }
        int i = 0;
        int i2 = 1;
        String str = ChatSearchUnits.TITLE;
        String[] projection = {"_id", ChatSearchUnits.TITLE, "dtstart", "dtend", "eventLocation", "description", "allDay"};
        String[] selectionArgs = {String.valueOf(startMs), String.valueOf(endMs)};
        Cursor cursor = context.getContentResolver().query(CalendarContract.Events.CONTENT_URI, projection, "dtstart >= ? AND dtstart <= ?", selectionArgs, "dtstart ASC");
        if (cursor == null) {
            return "Error: failed to query calendar";
        }
        JSONArray events = new JSONArray();
        Cursor cursor2 = cursor;
        try {
            Cursor it = cursor2;
            int count = 0;
            while (it.moveToNext() && count < maxResults) {
                try {
                    JSONObject event = new JSONObject();
                    event.put("id", it.getLong(i));
                    String string = it.getString(i2);
                    String str2 = "";
                    if (string == null) {
                        string = "";
                    }
                    event.put(str, string);
                    event.put("start_ms", it.getLong(2));
                    String str3 = str;
                    event.put("end_ms", it.getLong(3));
                    String string2 = it.getString(4);
                    if (string2 == null) {
                        string2 = "";
                    }
                    event.put("location", string2);
                    String string3 = it.getString(5);
                    if (string3 != null) {
                        str2 = string3;
                    }
                    event.put("description", str2);
                    event.put("all_day", it.getInt(6) == 1);
                    events.put(event);
                    count++;
                    i2 = 1;
                    i = 0;
                    str = str3;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(cursor2, th2);
                        throw th3;
                    }
                }
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(cursor2, null);
            if (events.length() == 0) {
                return "No events found in the given time range.";
            }
            String string4 = events.toString(2);
            Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
            return string4;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public final String createEvent(Context context, String title, long startMs, long endMs, String description, String location, boolean allDay) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        if (!hasWritePermission(context)) {
            return "Error: WRITE_CALENDAR permission not granted";
        }
        Long primaryCalendarId = getPrimaryCalendarId(context);
        if (primaryCalendarId == null) {
            return "Error: no calendar found on device";
        }
        long calendarId = primaryCalendarId.longValue();
        ContentValues values = new ContentValues();
        values.put("calendar_id", Long.valueOf(calendarId));
        values.put(ChatSearchUnits.TITLE, title);
        values.put("dtstart", Long.valueOf(startMs));
        values.put("dtend", Long.valueOf(endMs));
        values.put("eventTimezone", TimeZone.getDefault().getID());
        if (description != null) {
            values.put("description", description);
        }
        if (location != null) {
            values.put("eventLocation", location);
        }
        if (allDay) {
            values.put("allDay", (Integer) 1);
        }
        try {
            Uri uri = context.getContentResolver().insert(CalendarContract.Events.CONTENT_URI, values);
            if (uri == null) {
                return "Error: failed to create event";
            }
            return "Created event '" + title + "' (id: " + uri.getLastPathSegment() + ")";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    private final Long getPrimaryCalendarId(Context context) {
        String[] projection = {"_id"};
        Cursor cursor = context.getContentResolver().query(CalendarContract.Calendars.CONTENT_URI, projection, "isPrimary = 1", null, null);
        if (cursor != null) {
            Cursor cursor2 = cursor;
            try {
                Cursor it = cursor2;
                if (it.moveToFirst()) {
                    Long lValueOf = Long.valueOf(it.getLong(0));
                    CloseableKt.closeFinally(cursor2, null);
                    return lValueOf;
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor2, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursor2, th);
                    throw th2;
                }
            }
        }
        Cursor fallbackCursor = context.getContentResolver().query(CalendarContract.Calendars.CONTENT_URI, projection, null, null, null);
        if (fallbackCursor != null) {
            Cursor cursor3 = fallbackCursor;
            try {
                Cursor it2 = cursor3;
                if (it2.moveToFirst()) {
                    Long lValueOf2 = Long.valueOf(it2.getLong(0));
                    CloseableKt.closeFinally(cursor3, null);
                    return lValueOf2;
                }
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor3, null);
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    CloseableKt.closeFinally(cursor3, th3);
                    throw th4;
                }
            }
        }
        return null;
    }
}
