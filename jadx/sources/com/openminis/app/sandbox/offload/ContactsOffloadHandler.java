package com.openminis.app.sandbox.offload;

import android.content.Context;
import android.database.Cursor;
import android.provider.ContactsContract;
import androidx.autofill.HintConstants;
import androidx.core.content.ContextCompat;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.offload.OffloadPermissionManager;
import com.openminis.app.sandbox.NativeOffloadHandler;
import com.openminis.app.sandbox.NativeOffloadRequest;
import com.openminis.app.sandbox.NativeOffloadResult;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ContactsOffloadHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001#B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0012\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0002J\u001c\u0010\r\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001e\u0010\u0010\u001a\u00020\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u000fH\u0002J\u001e\u0010\u0014\u001a\u00020\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u000fH\u0002J\u001e\u0010\u0015\u001a\u00020\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u000fH\u0002J\u001e\u0010\u0016\u001a\u00020\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u000fH\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u001e\u0010 \u001a\u00020!2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\"\u001a\u00020!H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/openminis/app/sandbox/offload/ContactsOffloadHandler;", "Lcom/openminis/app/sandbox/NativeOffloadHandler;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "handle", "Lcom/openminis/app/sandbox/NativeOffloadResult;", "request", "Lcom/openminis/app/sandbox/NativeOffloadRequest;", "hasPermission", "", "needsWrite", "ensurePermission", "args", "Lcom/openminis/app/sandbox/offload/OffloadArgs;", "doList", "", "", "parsedArgs", "doSearch", "doGet", "doDelete", "readContactRow", "Lorg/json/JSONObject;", "c", "Landroid/database/Cursor;", "readPhones", "Lorg/json/JSONArray;", "contactId", "", "readEmails", "parseMax", "", "default", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContactsOffloadHandler implements NativeOffloadHandler {
    private static final String HELP_TEXT = "android-contacts — read + delete device contacts (requires READ_CONTACTS, plus WRITE_CONTACTS for delete)\n\nUsage:\n  android-contacts list [--max N]         List contacts (default 50)\n  android-contacts search <query> [--max N]  Search by name (default 20)\n  android-contacts get <id>               Get a single contact by id\n  android-contacts delete <id>            Delete a contact by id (PERMANENT — cascades all raw rows)\n  android-contacts --help                 Show this help\n\nOutput is JSON. Each contact has: id, name, phones[], emails[].\n";
    private static final String TAG = "ContactsOffload";
    private final Context context;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ContactsOffloadHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OffloadPermissionManager.AndroidPermissionResult.values().length];
            try {
                iArr[OffloadPermissionManager.AndroidPermissionResult.GRANTED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[OffloadPermissionManager.AndroidPermissionResult.DENIED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[OffloadPermissionManager.AndroidPermissionResult.TIMEOUT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ContactsOffloadHandler(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v14, types: [com.openminis.app.sandbox.NativeOffloadResult] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    @Override // com.openminis.app.sandbox.NativeOffloadHandler
    public NativeOffloadResult handle(NativeOffloadRequest request) throws JSONException {
        String nativeOffloadResult = StringUtils.LF;
        Intrinsics.checkNotNullParameter(request, "request");
        List listDrop = CollectionsKt.drop(request.getArgv(), 1);
        if (listDrop.isEmpty() || Intrinsics.areEqual(listDrop.get(0), "-h") || Intrinsics.areEqual(listDrop.get(0), "--help")) {
            return new NativeOffloadResult(0, HELP_TEXT);
        }
        OffloadArgs offloadArgs = new OffloadArgs(listDrop, null, 2, null);
        NativeOffloadResult nativeOffloadResultEnforce = OffloadGate.INSTANCE.enforce("contacts", "android-contacts", offloadArgs, request);
        if (nativeOffloadResultEnforce != null) {
            return nativeOffloadResultEnforce;
        }
        NativeOffloadResult nativeOffloadResultEnsurePermission = ensurePermission(Intrinsics.areEqual(listDrop.get(0), "delete"), offloadArgs);
        if (nativeOffloadResultEnsurePermission != null) {
            return nativeOffloadResultEnsurePermission;
        }
        try {
            String str = (String) listDrop.get(0);
            switch (str.hashCode()) {
                case -1335458389:
                    nativeOffloadResult = !str.equals("delete") ? new NativeOffloadResult(2, "android-contacts: unknown subcommand '" + str + "'\nandroid-contacts — read + delete device contacts (requires READ_CONTACTS, plus WRITE_CONTACTS for delete)\n\nUsage:\n  android-contacts list [--max N]         List contacts (default 50)\n  android-contacts search <query> [--max N]  Search by name (default 20)\n  android-contacts get <id>               Get a single contact by id\n  android-contacts delete <id>            Delete a contact by id (PERMANENT — cascades all raw rows)\n  android-contacts --help                 Show this help\n\nOutput is JSON. Each contact has: id, name, phones[], emails[].\n") : doDelete(CollectionsKt.drop(listDrop, 1), offloadArgs);
                    break;
                case -906336856:
                    if (str.equals("search")) {
                        nativeOffloadResult = doSearch(CollectionsKt.drop(listDrop, 1), offloadArgs);
                    }
                    break;
                case 102230:
                    if (str.equals("get")) {
                        nativeOffloadResult = doGet(CollectionsKt.drop(listDrop, 1), offloadArgs);
                    }
                    break;
                case 3322014:
                    if (str.equals("list")) {
                        nativeOffloadResult = doList(CollectionsKt.drop(listDrop, 1), offloadArgs);
                    }
                    break;
                default:
                    break;
            }
            return nativeOffloadResult;
        } catch (SecurityException e) {
            AppLogger.INSTANCE.warning(TAG, "SecurityException from ContactsProvider2: " + e.getMessage());
            String string = new JSONObject().put("error", "contacts_blocked_by_oem").put("message", "READ_CONTACTS is granted but the contacts provider refused the query. On MIUI/HyperOS this usually means the user needs to enable Contacts access in the per-app 'Other Permissions' / 'Privacy' panel; on ColorOS/OxygenOS check Phone Manager → Privacy Permissions. Underlying: " + e.getMessage()).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new NativeOffloadResult(77, OffloadOutput.INSTANCE.formatBody(string, offloadArgs) + nativeOffloadResult);
        } catch (Throwable th) {
            AppLogger.INSTANCE.warning(TAG, "uncaught: " + th.getMessage());
            JSONObject jSONObjectPut = new JSONObject().put("error", "contacts_provider_error");
            String message = th.getMessage();
            if (message == null) {
                message = "unknown contacts provider error";
            }
            String string2 = jSONObjectPut.put("message", message).toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody(string2, offloadArgs) + nativeOffloadResult);
        }
    }

    static /* synthetic */ boolean hasPermission$default(ContactsOffloadHandler contactsOffloadHandler, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return contactsOffloadHandler.hasPermission(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean hasPermission(boolean needsWrite) {
        boolean read = ContextCompat.checkSelfPermission(this.context, "android.permission.READ_CONTACTS") == 0;
        if (!needsWrite) {
            return read;
        }
        boolean write = ContextCompat.checkSelfPermission(this.context, "android.permission.WRITE_CONTACTS") == 0;
        return read && write;
    }

    static /* synthetic */ NativeOffloadResult ensurePermission$default(ContactsOffloadHandler contactsOffloadHandler, boolean z, OffloadArgs offloadArgs, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return contactsOffloadHandler.ensurePermission(z, offloadArgs);
    }

    private final NativeOffloadResult ensurePermission(boolean needsWrite, OffloadArgs args) {
        List perms;
        if (hasPermission(needsWrite)) {
            return null;
        }
        if (needsWrite) {
            perms = CollectionsKt.listOf((Object[]) new String[]{"android.permission.READ_CONTACTS", "android.permission.WRITE_CONTACTS"});
        } else {
            perms = CollectionsKt.listOf("android.permission.READ_CONTACTS");
        }
        AppLogger.INSTANCE.warning(TAG, CollectionsKt.joinToString$default(perms, "+", null, null, 0, null, null, 62, null) + " not granted — routing through permission flow");
        OffloadPermissionManager.AndroidPermissionResult result = (OffloadPermissionManager.AndroidPermissionResult) BuildersKt__BuildersKt.runBlocking$default(null, new ContactsOffloadHandler$ensurePermission$result$1(perms, needsWrite, this, null), 1, null);
        switch (WhenMappings.$EnumSwitchMapping$0[result.ordinal()]) {
            case 1:
                return null;
            case 2:
                OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
                String string = new JSONObject().put("error", "permission_denied").put("message", "The user declined the contacts permission.").toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return new NativeOffloadResult(77, offloadOutput.formatBody(string, args) + StringUtils.LF);
            case 3:
                OffloadOutput offloadOutput2 = OffloadOutput.INSTANCE;
                String string2 = new JSONObject().put("error", "timeout").put("message", "Timed out waiting for the user to grant the contacts permission.").toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                return new NativeOffloadResult(77, offloadOutput2.formatBody(string2, args) + StringUtils.LF);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final NativeOffloadResult doList(List<String> args, OffloadArgs parsedArgs) throws JSONException {
        int max = parseMax(args, 50);
        String[] projection = {"_id", "display_name", "has_phone_number"};
        Cursor cursor = this.context.getContentResolver().query(ContactsContract.Contacts.CONTENT_URI, projection, null, null, "display_name ASC");
        if (cursor == null) {
            return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody("android-contacts: failed to query contacts", parsedArgs) + StringUtils.LF);
        }
        JSONArray arr = new JSONArray();
        Cursor cursor2 = cursor;
        try {
            Cursor it = cursor2;
            for (int n = 0; it.moveToNext() && n < max; n++) {
                arr.put(readContactRow(it));
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(cursor2, null);
            OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
            String string = arr.toString(2);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new NativeOffloadResult(0, offloadOutput.formatBody(string, parsedArgs) + StringUtils.LF);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(cursor2, th);
                throw th2;
            }
        }
    }

    private final NativeOffloadResult doSearch(List<String> args, OffloadArgs parsedArgs) throws JSONException {
        Object element$iv;
        List<String> $this$firstOrNull$iv = args;
        Iterator it = $this$firstOrNull$iv.iterator();
        do {
            if (!it.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it.next();
        } while (StringsKt.startsWith$default((String) element$iv, "-", false, 2, (Object) null));
        String query = (String) element$iv;
        if (query == null) {
            return new NativeOffloadResult(2, "android-contacts search: missing <query>\n");
        }
        int max = parseMax(args, 20);
        String[] projection = {"_id", "display_name", "has_phone_number"};
        String[] selectionArgs = {"%" + query + "%"};
        Cursor cursor = this.context.getContentResolver().query(ContactsContract.Contacts.CONTENT_URI, projection, "display_name LIKE ?", selectionArgs, "display_name ASC");
        if (cursor == null) {
            return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody("android-contacts: failed to query contacts", parsedArgs) + StringUtils.LF);
        }
        JSONArray arr = new JSONArray();
        Cursor cursor2 = cursor;
        try {
            Cursor it2 = cursor2;
            for (int n = 0; it2.moveToNext() && n < max; n++) {
                arr.put(readContactRow(it2));
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(cursor2, null);
            if (arr.length() == 0) {
                return new NativeOffloadResult(0, OffloadOutput.INSTANCE.formatBody("No contacts found matching '" + query + "'.", parsedArgs) + StringUtils.LF);
            }
            OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
            String string = arr.toString(2);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new NativeOffloadResult(0, offloadOutput.formatBody(string, parsedArgs) + StringUtils.LF);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(cursor2, th);
                throw th2;
            }
        }
    }

    private final NativeOffloadResult doGet(List<String> args, OffloadArgs parsedArgs) {
        Long longOrNull;
        String str = (String) CollectionsKt.firstOrNull((List) args);
        if (str == null || (longOrNull = StringsKt.toLongOrNull(str)) == null) {
            return new NativeOffloadResult(2, "android-contacts get: missing or invalid <id>\n");
        }
        long id = longOrNull.longValue();
        String[] projection = {"_id", "display_name", "has_phone_number"};
        Cursor cursor = this.context.getContentResolver().query(ContactsContract.Contacts.CONTENT_URI, projection, "_id = ?", new String[]{String.valueOf(id)}, null);
        if (cursor == null) {
            return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody("android-contacts: failed to query contact", parsedArgs) + StringUtils.LF);
        }
        Cursor cursor2 = cursor;
        try {
            Cursor it = cursor2;
            if (!it.moveToFirst()) {
                NativeOffloadResult nativeOffloadResult = new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody("android-contacts: no contact with id=" + id, parsedArgs) + StringUtils.LF);
                CloseableKt.closeFinally(cursor2, null);
                return nativeOffloadResult;
            }
            JSONObject obj = readContactRow(it);
            OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
            String string = obj.toString(2);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            NativeOffloadResult nativeOffloadResult2 = new NativeOffloadResult(0, offloadOutput.formatBody(string, parsedArgs) + StringUtils.LF);
            CloseableKt.closeFinally(cursor2, null);
            return nativeOffloadResult2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(cursor2, th);
                throw th2;
            }
        }
    }

    private final NativeOffloadResult doDelete(List<String> args, OffloadArgs parsedArgs) throws JSONException {
        Long longOrNull;
        String str = (String) CollectionsKt.firstOrNull((List) args);
        if (str == null || (longOrNull = StringsKt.toLongOrNull(str)) == null) {
            return new NativeOffloadResult(2, "android-contacts delete: missing or invalid <id>\n");
        }
        long id = longOrNull.longValue();
        int deleted = this.context.getContentResolver().delete(ContactsContract.Contacts.CONTENT_URI, "_id = ?", new String[]{String.valueOf(id)});
        if (deleted <= 0) {
            deleted = this.context.getContentResolver().delete(ContactsContract.RawContacts.CONTENT_URI, "contact_id = ?", new String[]{String.valueOf(id)});
        }
        if (deleted <= 0) {
            String body = new JSONObject().put("error", "not_found").put("id", id).put("message", "No contact with id=" + id + " (already deleted, or the OS hides it).").toString();
            Intrinsics.checkNotNullExpressionValue(body, "toString(...)");
            return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody(body, parsedArgs) + StringUtils.LF);
        }
        String body2 = new JSONObject().put("id", id).put("deleted", deleted).toString(2);
        OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
        Intrinsics.checkNotNull(body2);
        return new NativeOffloadResult(0, offloadOutput.formatBody(body2, parsedArgs) + StringUtils.LF);
    }

    private final JSONObject readContactRow(Cursor c) throws JSONException {
        boolean hasPhone = false;
        long id = c.getLong(0);
        String name = c.getString(1);
        if (name == null) {
            name = "";
        }
        if (c.getInt(2) > 0) {
            hasPhone = true;
        }
        JSONObject obj = new JSONObject();
        obj.put("id", id);
        obj.put(HintConstants.AUTOFILL_HINT_NAME, name);
        if (hasPhone) {
            JSONArray phones = readPhones(id);
            if (phones.length() > 0) {
                obj.put("phones", phones);
            }
        }
        JSONArray emails = readEmails(id);
        if (emails.length() > 0) {
            obj.put("emails", emails);
        }
        return obj;
    }

    private final JSONArray readPhones(long contactId) {
        JSONArray arr = new JSONArray();
        Cursor cursorQuery = this.context.getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, new String[]{"data1"}, "contact_id = ?", new String[]{String.valueOf(contactId)}, null);
        if (cursorQuery != null) {
            Cursor cursor = cursorQuery;
            try {
                Cursor it = cursor;
                while (it.moveToNext()) {
                    String string = it.getString(0);
                    if (string == null) {
                        string = "";
                    }
                    arr.put(string);
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursor, th);
                    throw th2;
                }
            }
        }
        return arr;
    }

    private final JSONArray readEmails(long contactId) {
        JSONArray arr = new JSONArray();
        Cursor cursorQuery = this.context.getContentResolver().query(ContactsContract.CommonDataKinds.Email.CONTENT_URI, new String[]{"data1"}, "contact_id = ?", new String[]{String.valueOf(contactId)}, null);
        if (cursorQuery != null) {
            Cursor cursor = cursorQuery;
            try {
                Cursor it = cursor;
                while (it.moveToNext()) {
                    String string = it.getString(0);
                    if (string == null) {
                        string = "";
                    }
                    arr.put(string);
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursor, th);
                    throw th2;
                }
            }
        }
        return arr;
    }

    private final int parseMax(List<String> args, int i) {
        int index$iv = 0;
        Iterator<String> it = args.iterator();
        while (true) {
            if (it.hasNext()) {
                Object item$iv = it.next();
                String it2 = (String) item$iv;
                if (Intrinsics.areEqual(it2, "--max") || Intrinsics.areEqual(it2, "-n")) {
                    break;
                }
                index$iv++;
            } else {
                index$iv = -1;
                break;
            }
        }
        int i2 = index$iv;
        if (i2 < 0 || i2 + 1 >= args.size()) {
            return i;
        }
        Integer intOrNull = StringsKt.toIntOrNull(args.get(i2 + 1));
        return intOrNull != null ? intOrNull.intValue() : i;
    }
}
