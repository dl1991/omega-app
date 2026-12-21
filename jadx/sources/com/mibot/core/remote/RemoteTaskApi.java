package com.mibot.core.remote;

import androidx.autofill.HintConstants;
import androidx.browser.trusted.sharing.ShareTarget;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.actions.SearchIntents;
import com.google.common.net.HttpHeaders;
import com.mibot.core.device.DeviceAccess;
import com.mibot.core.device.DeviceAccessJsonKt;
import com.mibot.core.device.DeviceAccessResult;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.workspace.WorkspaceFileGate;
import com.openminis.app.scheduled.ScheduledTaskManager;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.io.IOException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.acra.ACRAConstants;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: RemoteTaskApi.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\b\u0018\u0000 22\u00020\u0001:\u000212B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J,\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00052\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0002J \u0010\u0017\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u0002J!\u0010\u0019\u001a\u0002H\u001a\"\u0004\b\u0000\u0010\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\u001a0\u001cH\u0002¢\u0006\u0002\u0010\u001dJ$\u0010\b\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0014H\u0002J\u001e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050!H\u0002J\u001a\u0010\"\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u0005H\u0002J\u001f\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010&J\u001c\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00142\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0018\u0010'\u001a\u00020(2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\u0005H\u0002J\u0010\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u0005H\u0002J\u0010\u0010-\u001a\u00020+2\u0006\u0010.\u001a\u00020\u0005H\u0002J\u001a\u0010/\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u00100\u001a\u00020%H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/mibot/core/remote/RemoteTaskApi;", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/mibot/core/remote/RemoteTaskService;", "serverVersion", "", "device", "Lcom/mibot/core/device/DeviceAccess;", "history", "Lcom/mibot/core/remote/RemoteHistory;", "<init>", "(Lcom/mibot/core/remote/RemoteTaskService;Ljava/lang/String;Lcom/mibot/core/device/DeviceAccess;Lcom/mibot/core/remote/RemoteHistory;)V", "handle", "Lcom/mibot/core/remote/HttpResponse;", "req", "Lcom/mibot/core/remote/HttpRequest;", "route", "export", "id", SearchIntents.EXTRA_QUERY, "", "fileAccess", "Lcom/mibot/core/remote/RemoteTaskFiles;", "upload", "action", "fileIO", ExifInterface.GPS_DIRECTION_TRUE, "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", ChatSearchUnits.BODY, "Lkotlinx/serialization/json/JsonObject;", "allowed", "", "string", "key", "integer", "", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Integer;", "method", "", "expected", "wrongMethod", "", "allow", "invalid", "message", "ok", NotificationCompat.CATEGORY_STATUS, "ApiError", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RemoteTaskApi {
    public static final String ROOT = "/api/v1";
    private final DeviceAccess device;
    private final RemoteHistory history;
    private final String serverVersion;
    private final RemoteTaskService service;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Regex ID = new Regex("[A-Za-z0-9_-]+");
    private static final Regex EXPORT_PATH = new Regex("/api/v1/tasks/" + ID + "/export");
    private static final Regex UPLOAD = new Regex("/api/v1/uploads(?:/([A-Za-z0-9_-]+)(/discard)?)?");
    private static final Regex RESULT = new Regex("/api/v1/tasks/(" + ID + ")/files/(" + ID + ")");
    private static final Regex HISTORY_ID = new Regex("[A-Za-z0-9_-]{1,80}");
    private static final Regex SPAN_ID = new Regex("[a-f0-9]{16}");

    /* JADX INFO: compiled from: RemoteTaskApi.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RemoteTaskError.Code.values().length];
            try {
                iArr[RemoteTaskError.Code.INVALID_ARGUMENT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[RemoteTaskError.Code.NOT_FOUND.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[RemoteTaskError.Code.GONE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[RemoteTaskError.Code.CONFLICT.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[RemoteTaskError.Code.UNAVAILABLE.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public RemoteTaskApi(RemoteTaskService service, String serverVersion, DeviceAccess device, RemoteHistory history) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(serverVersion, "serverVersion");
        this.service = service;
        this.serverVersion = serverVersion;
        this.device = device;
        this.history = history;
    }

    public /* synthetic */ RemoteTaskApi(RemoteTaskService remoteTaskService, String str, DeviceAccess deviceAccess, RemoteHistory remoteHistory, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(remoteTaskService, str, (i & 4) != 0 ? null : deviceAccess, (i & 8) != 0 ? null : remoteHistory);
    }

    public final HttpResponse handle(HttpRequest req) {
        int status;
        Intrinsics.checkNotNullParameter(req, "req");
        try {
            String strHeader = req.header("accept");
            if (strHeader != null) {
                String it = strHeader.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(it, "toLowerCase(...)");
                if (it != null) {
                    boolean z = false;
                    boolean json = StringsKt.contains$default((CharSequence) it, (CharSequence) "application/json", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) it, (CharSequence) "*/*", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) it, (CharSequence) "application/*", false, 2, (Object) null);
                    if (EXPORT_PATH.matches(req.getPath()) && StringsKt.contains$default((CharSequence) it, (CharSequence) "application/x-ndjson", false, 2, (Object) null)) {
                        z = true;
                    }
                    boolean ndjson = z;
                    if (!json && !ndjson) {
                        throw new ApiError(406, "not_acceptable", "Accept must include application/json", null, 8, null);
                    }
                }
            }
            return route(req);
        } catch (ApiError e) {
            Companion companion = INSTANCE;
            int status2 = e.getStatus();
            String code = e.getCode();
            String message = e.getMessage();
            return companion.error(status2, code, message != null ? message : "", e.getHeaders());
        } catch (RemoteTaskError e2) {
            switch (WhenMappings.$EnumSwitchMapping$0[e2.getCode().ordinal()]) {
                case 1:
                    status = 400;
                    break;
                case 2:
                    status = 404;
                    break;
                case 3:
                    status = 410;
                    break;
                case 4:
                    status = 409;
                    break;
                case 5:
                    status = 503;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            Companion companion2 = INSTANCE;
            String lowerCase = e2.getCode().name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String message2 = e2.getMessage();
            return Companion.error$default(companion2, status, lowerCase, message2 == null ? "" : message2, null, 8, null);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final HttpResponse route(HttpRequest req) throws ApiError {
        final List ids;
        String strString;
        String content;
        boolean z;
        Long longOrNull;
        Object next;
        Map<String, String> mapQuery = query(req);
        MatchResult match = UPLOAD.matchEntire(req.getPath());
        if (match != null) {
            if (mapQuery.isEmpty()) {
                return upload(req, match.getGroupValues().get(1), match.getGroupValues().get(2));
            }
            invalid("Uploads do not accept query parameters");
            throw new KotlinNothingValueException();
        }
        MatchResult match2 = RESULT.matchEntire(req.getPath());
        if (match2 != null) {
            method(req, ShareTarget.METHOD_GET);
            if (!Intrinsics.areEqual(mapQuery.keySet(), SetsKt.setOf("offset"))) {
                invalid("An offset is required");
                throw new KotlinNothingValueException();
            }
            String str = mapQuery.get("offset");
            if (str == null || (longOrNull = StringsKt.toLongOrNull(str)) == null) {
                invalid("Invalid file offset");
                throw new KotlinNothingValueException();
            }
            final long offset = longOrNull.longValue();
            MatchResult.Destructured destructured = match2.getDestructured();
            final String taskId = destructured.getMatch().getGroupValues().get(1);
            String fileId = destructured.getMatch().getGroupValues().get(2);
            final RemoteTaskFiles access = fileAccess();
            Iterator<T> it = this.service.get(taskId).getFiles().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((TaskFile) next).getId(), fileId));
            final TaskFile file = (TaskFile) next;
            if (file == null) {
                throw new ApiError(404, WorkspaceFileGate.FILE_NOT_FOUND, "No such file in this task", null, 8, null);
            }
            if (!(0 <= offset && offset <= file.getSize())) {
                invalid("Invalid file offset");
                throw new KotlinNothingValueException();
            }
            byte[] bytes = (byte[]) fileIO(new Function0() { // from class: com.mibot.core.remote.RemoteTaskApi$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return access.read(taskId, file, offset);
                }
            });
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv, "offset", Long.valueOf(offset));
            JsonElementBuildersKt.put(builder$iv, "data", Base64.getEncoder().encodeToString(bytes));
            return ok$default(this, builder$iv.build(), 0, 2, null);
        }
        if (StringsKt.startsWith$default(req.getPath(), "/api/v1/history/", false, 2, (Object) null)) {
            return history(req, mapQuery);
        }
        if (!Intrinsics.areEqual(req.getPath(), "/api/v1/tasks") && !EXPORT_PATH.matches(req.getPath()) && !mapQuery.isEmpty()) {
            invalid("This endpoint accepts no query parameters");
            throw new KotlinNothingValueException();
        }
        if (Intrinsics.areEqual(req.getPath(), ROOT)) {
            method(req, ShareTarget.METHOD_GET);
            JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv2, "api_version", (Number) 1);
            JsonElementBuildersKt.put(builder$iv2, "server_version", this.serverVersion);
            JsonElementBuildersKt.putJsonArray(builder$iv2, "capabilities", new Function1() { // from class: com.mibot.core.remote.RemoteTaskApi$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RemoteTaskApi.route$lambda$8$lambda$6(this.f$0, (JsonArrayBuilder) obj);
                }
            });
            if (this.history != null) {
                JsonElementBuildersKt.put(builder$iv2, "history_enabled", Boolean.valueOf(this.history.getEnabled()));
            }
            JsonElementBuildersKt.putJsonObject(builder$iv2, "limits", new Function1() { // from class: com.mibot.core.remote.RemoteTaskApi$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RemoteTaskApi.route$lambda$8$lambda$7((JsonObjectBuilder) obj);
                }
            });
            return ok$default(this, builder$iv2.build(), 0, 2, null);
        }
        if (Intrinsics.areEqual(req.getPath(), "/api/v1/device")) {
            method(req, ShareTarget.METHOD_GET);
            DeviceAccess access2 = this.device;
            if (access2 != null) {
                return ok$default(this, (JsonObject) BuildersKt__BuildersKt.runBlocking$default(null, new AnonymousClass4(access2, null), 1, null), 0, 2, null);
            }
            throw new ApiError(503, "device_unavailable", "Device state is unavailable", null, 8, null);
        }
        if (!Intrinsics.areEqual(req.getPath(), "/api/v1/tasks")) {
            List parts = StringsKt.split$default((CharSequence) StringsKt.removePrefix(req.getPath(), (CharSequence) "/api/v1/tasks/"), new char[]{IOUtils.DIR_SEPARATOR_UNIX}, false, 0, 6, (Object) null);
            if (StringsKt.startsWith$default(req.getPath(), "/api/v1/tasks/", false, 2, (Object) null)) {
                int size = parts.size();
                if ((1 <= size && size < 3) && ID.matches((CharSequence) parts.get(0))) {
                    String id = (String) parts.get(0);
                    if (parts.size() == 1) {
                        method(req, ShareTarget.METHOD_GET);
                        return ok$default(this, RemoteStatus.INSTANCE.describe(this.service.get(id)), 0, 2, null);
                    }
                    String str2 = (String) parts.get(1);
                    switch (str2.hashCode()) {
                        case -1412808770:
                            if (str2.equals("answer")) {
                                method(req, ShareTarget.METHOD_POST);
                                JsonObject b = body(req, SetsKt.setOf("text"));
                                JsonObjectBuilder builder$iv3 = new JsonObjectBuilder();
                                RemoteTaskService remoteTaskService = this.service;
                                String strString2 = string(b, "text");
                                JsonElementBuildersKt.put(builder$iv3, ScheduledTaskManager.EXTRA_TASK_ID, remoteTaskService.answer(id, strString2 != null ? strString2 : ""));
                                JsonElementBuildersKt.put(builder$iv3, HelperHandoff.KEY_ACCEPTED, (Boolean) true);
                                return ok$default(this, builder$iv3.build(), 0, 2, null);
                            }
                            throw new ApiError(404, "not_found", "No such endpoint", null, 8, null);
                        case -1367724422:
                            if (str2.equals("cancel")) {
                                method(req, ShareTarget.METHOD_POST);
                                body(req, SetsKt.emptySet());
                                RemoteCancellation r = this.service.cancel(id);
                                JsonObjectBuilder builder$iv4 = new JsonObjectBuilder();
                                JsonElementBuildersKt.put(builder$iv4, ScheduledTaskManager.EXTRA_TASK_ID, r.getTaskId());
                                JsonElementBuildersKt.put(builder$iv4, HelperHandoff.KEY_ACCEPTED, Boolean.valueOf(r.getAccepted()));
                                String it2 = r.getStatus();
                                if (it2 != null) {
                                    JsonElementBuildersKt.put(builder$iv4, NotificationCompat.CATEGORY_STATUS, it2);
                                }
                                return ok(builder$iv4.build(), r.getAccepted() ? 202 : 200);
                            }
                            throw new ApiError(404, "not_found", "No such endpoint", null, 8, null);
                        case -1289153612:
                            if (str2.equals("export")) {
                                return export(req, id, mapQuery);
                            }
                            throw new ApiError(404, "not_found", "No such endpoint", null, 8, null);
                        case 3641717:
                            if (str2.equals("wait")) {
                                method(req, ShareTarget.METHOD_POST);
                                JsonObject b2 = body(req, SetsKt.setOf("timeout_s"));
                                RemoteWait r2 = (RemoteWait) BuildersKt__BuildersKt.runBlocking$default(null, new RemoteTaskApi$route$r$1(this, id, b2, null), 1, null);
                                JsonObjectBuilder builder$iv5 = new JsonObjectBuilder();
                                Map $this$forEach$iv = RemoteStatus.INSTANCE.describe(r2.getTask());
                                for (Map.Entry<String, JsonElement> entry : $this$forEach$iv.entrySet()) {
                                    String k = entry.getKey();
                                    List parts2 = parts;
                                    JsonElement v = entry.getValue();
                                    builder$iv5.put(k, v);
                                    parts = parts2;
                                }
                                JsonElementBuildersKt.put(builder$iv5, "changed", Boolean.valueOf(r2.getChanged()));
                                return ok$default(this, builder$iv5.build(), 0, 2, null);
                            }
                            throw new ApiError(404, "not_found", "No such endpoint", null, 8, null);
                        case 109760977:
                            if (!str2.equals("steer")) {
                                throw new ApiError(404, "not_found", "No such endpoint", null, 8, null);
                            }
                            method(req, ShareTarget.METHOD_POST);
                            JsonObject b3 = body(req, SetsKt.setOf("text"));
                            RemoteTaskService remoteTaskService2 = this.service;
                            String strString3 = string(b3, "text");
                            RemoteSteerReceipt r3 = remoteTaskService2.steer(id, strString3 != null ? strString3 : "");
                            JsonObjectBuilder builder$iv6 = new JsonObjectBuilder();
                            JsonElementBuildersKt.put(builder$iv6, ScheduledTaskManager.EXTRA_TASK_ID, r3.getTaskId());
                            JsonElementBuildersKt.put(builder$iv6, "message_id", r3.getMessageId());
                            JsonElementBuildersKt.put(builder$iv6, HelperHandoff.KEY_ACCEPTED, (Boolean) true);
                            return ok(builder$iv6.build(), 202);
                        default:
                            throw new ApiError(404, "not_found", "No such endpoint", null, 8, null);
                    }
                }
            }
            throw new ApiError(404, "not_found", "No such endpoint", null, 8, null);
        }
        String method = req.getMethod();
        int iIntValue = 10;
        if (Intrinsics.areEqual(method, ShareTarget.METHOD_GET)) {
            Iterable $this$any$iv = mapQuery.keySet();
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it3 = $this$any$iv.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z = false;
                        break;
                    }
                    Object element$iv = it3.next();
                    if (!SetsKt.setOf((Object[]) new String[]{"limit", "before"}).contains((String) element$iv)) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
            }
            if (z) {
                invalid("Only limit and before are supported");
                throw new KotlinNothingValueException();
            }
            String it4 = mapQuery.get("limit");
            if (it4 != null) {
                Integer intOrNull = StringsKt.toIntOrNull(it4);
                if (intOrNull == null) {
                    invalid("limit must be an integer");
                    throw new KotlinNothingValueException();
                }
                iIntValue = intOrNull.intValue();
            }
            int limit = iIntValue;
            final RemoteTaskPage result = this.service.page(limit, mapQuery.get("before"));
            JsonObjectBuilder builder$iv7 = new JsonObjectBuilder();
            JsonElementBuildersKt.putJsonArray(builder$iv7, "tasks", new Function1() { // from class: com.mibot.core.remote.RemoteTaskApi$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RemoteTaskApi.route$lambda$14$lambda$12(result, (JsonArrayBuilder) obj);
                }
            });
            String it5 = result.getNextBefore();
            if (it5 != null) {
                JsonElementBuildersKt.put(builder$iv7, "next_before", it5);
            }
            return ok$default(this, builder$iv7.build(), 0, 2, null);
        }
        if (!Intrinsics.areEqual(method, ShareTarget.METHOD_POST)) {
            wrongMethod("GET, POST");
            throw new KotlinNothingValueException();
        }
        if (!mapQuery.isEmpty()) {
            invalid("Task submission accepts no query parameters");
            throw new KotlinNothingValueException();
        }
        final JsonObject b4 = body(req, SetsKt.setOf((Object[]) new String[]{"goal", "conversation", "attachments", "request_id"}));
        JsonElement value = (JsonElement) b4.get("attachments");
        if (value != null) {
            Iterable iterable = value instanceof JsonArray ? (JsonArray) value : null;
            if (iterable == null) {
                invalid("attachments must be an array");
                throw new KotlinNothingValueException();
            }
            Iterable $this$map$iv = iterable;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                JsonElement it6 = (JsonElement) item$iv$iv;
                JsonElement value2 = value;
                JsonPrimitive jsonPrimitive = it6 instanceof JsonPrimitive ? (JsonPrimitive) it6 : null;
                if (jsonPrimitive != null) {
                    JsonPrimitive p = jsonPrimitive;
                    if (!p.getIsString()) {
                        jsonPrimitive = null;
                    }
                    if (jsonPrimitive != null && (content = jsonPrimitive.getContent()) != null) {
                        destination$iv$iv.add(content);
                        value = value2;
                    }
                }
                invalid("Expected upload IDs");
                throw new KotlinNothingValueException();
            }
            ids = (List) destination$iv$iv;
        } else {
            ids = null;
        }
        if (ids == null) {
            ids = CollectionsKt.emptyList();
        }
        if (b4.containsKey((Object) "request_id")) {
            strString = string(b4, "request_id");
            if (strString == null) {
                strString = "";
            }
        } else {
            strString = null;
        }
        final String requestId = strString;
        RemoteTask task = (RemoteTask) fileIO(new Function0() { // from class: com.mibot.core.remote.RemoteTaskApi$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RemoteTaskApi.route$lambda$18(this.f$0, b4, requestId, ids);
            }
        });
        return ok(RemoteStatus.INSTANCE.describe(task), 201);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit route$lambda$8$lambda$6(RemoteTaskApi this$0, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        JsonElementBuildersKt.add(putJsonArray, "tasks");
        JsonElementBuildersKt.add(putJsonArray, "task_steer");
        JsonElementBuildersKt.add(putJsonArray, "task_recovery");
        if (this$0.device != null) {
            JsonElementBuildersKt.add(putJsonArray, "device_state");
        }
        if (this$0.service.getFileAccess() != null) {
            JsonElementBuildersKt.add(putJsonArray, "task_files");
        }
        if (this$0.service.getExportEnabled()) {
            JsonElementBuildersKt.add(putJsonArray, "run_export");
        }
        if (this$0.history != null) {
            JsonElementBuildersKt.add(putJsonArray, "history");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit route$lambda$8$lambda$7(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "max_wait_s", (Number) 50);
        JsonElementBuildersKt.put(putJsonObject, "max_goal", (Number) 4000);
        JsonElementBuildersKt.put(putJsonObject, "max_answer", (Number) 2000);
        JsonElementBuildersKt.put(putJsonObject, "max_steer", (Number) 4000);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.mibot.core.remote.RemoteTaskApi$route$4, reason: invalid class name */
    /* JADX INFO: compiled from: RemoteTaskApi.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lkotlinx/serialization/json/JsonObject;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.remote.RemoteTaskApi$route$4", f = "RemoteTaskApi.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JsonObject>, Object> {
        final /* synthetic */ DeviceAccess $access;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(DeviceAccess deviceAccess, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$access = deviceAccess;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$access, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JsonObject> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objState = this.$access.state(this);
                    if (objState == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objState;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return DeviceAccessJsonKt.toJson((DeviceAccessResult) $result);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit route$lambda$14$lambda$12(RemoteTaskPage $result, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterable $this$forEach$iv = $result.getTasks();
        for (Object element$iv : $this$forEach$iv) {
            RemoteTask it = (RemoteTask) element$iv;
            putJsonArray.add(RemoteStatus.INSTANCE.describe(it));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RemoteTask route$lambda$18(RemoteTaskApi this$0, JsonObject $b, String $requestId, List $ids) throws ApiError {
        RemoteTaskService remoteTaskService = this$0.service;
        String strString = this$0.string($b, "goal");
        if (strString == null) {
            strString = "";
        }
        return remoteTaskService.start(strString, this$0.string($b, "conversation"), $requestId, $ids);
    }

    private final HttpResponse export(HttpRequest req, String id, Map<String, String> query) throws ApiError {
        boolean z;
        if (!this.service.getExportEnabled()) {
            throw new ApiError(404, "not_found", "No such endpoint", null, 8, null);
        }
        method(req, ShareTarget.METHOD_GET);
        Iterable $this$any$iv = query.keySet();
        boolean z2 = true;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                Object element$iv = it.next();
                String it2 = (String) element$iv;
                if (!Intrinsics.areEqual(it2, "events")) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            invalid("Only events is supported");
            throw new KotlinNothingValueException();
        }
        String str = query.get("events");
        if (str == null) {
            z2 = false;
        } else if (!Intrinsics.areEqual(str, "jsonl")) {
            invalid("events must be jsonl");
            throw new KotlinNothingValueException();
        }
        boolean jsonl = z2;
        RunRecordExport.Payload payload = this.service.export(id);
        return !jsonl ? ok$default(this, payload.getJson(), 0, 2, null) : HttpResponse.INSTANCE.json(200, payload.getJsonl(), MapsKt.mapOf(TuplesKt.to(HttpHeaders.CONTENT_TYPE, "application/x-ndjson; charset=utf-8")));
    }

    private final RemoteTaskFiles fileAccess() throws ApiError {
        RemoteTaskFiles fileAccess = this.service.getFileAccess();
        if (fileAccess != null) {
            return fileAccess;
        }
        throw new ApiError(404, "unsupported", "Task files are unavailable", null, 8, null);
    }

    private final HttpResponse upload(HttpRequest req, final String id, String action) throws ApiError {
        method(req, ShareTarget.METHOD_POST);
        final RemoteUploads uploads = fileAccess().getUploads();
        if (id.length() == 0) {
            JsonObject b = body(req, SetsKt.setOf((Object[]) new String[]{HintConstants.AUTOFILL_HINT_NAME, "size"}));
            final String name = string(b, HintConstants.AUTOFILL_HINT_NAME);
            if (name == null) {
                invalid("A file name is required");
                throw new KotlinNothingValueException();
            }
            Integer numInteger = integer(b, "size");
            if (numInteger == null) {
                invalid("A file size is required");
                throw new KotlinNothingValueException();
            }
            final int size = numInteger.intValue();
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv, "upload_id", (String) fileIO(new Function0() { // from class: com.mibot.core.remote.RemoteTaskApi$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RemoteTaskApi.upload$lambda$27$lambda$26(uploads, name, size);
                }
            }));
            return ok(builder$iv.build(), 201);
        }
        if (action.length() > 0) {
            body(req, SetsKt.emptySet());
            uploads.discard(id);
            JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv2, "discarded", (Boolean) true);
            return ok$default(this, builder$iv2.build(), 0, 2, null);
        }
        JsonObject b2 = body(req, SetsKt.setOf((Object[]) new String[]{"offset", "data"}));
        Integer numInteger2 = integer(b2, "offset");
        if (numInteger2 == null) {
            invalid("An offset is required");
            throw new KotlinNothingValueException();
        }
        final int offset = numInteger2.intValue();
        String encoded = string(b2, "data");
        if (encoded == null) {
            invalid("A file chunk is required");
            throw new KotlinNothingValueException();
        }
        try {
            final byte[] bytes = Base64.getDecoder().decode(encoded);
            long next = ((Number) fileIO(new Function0() { // from class: com.mibot.core.remote.RemoteTaskApi$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Long.valueOf(RemoteTaskApi.upload$lambda$29(uploads, id, offset, bytes));
                }
            })).longValue();
            JsonObjectBuilder builder$iv3 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv3, "next_offset", Long.valueOf(next));
            return ok$default(this, builder$iv3.build(), 0, 2, null);
        } catch (IllegalArgumentException e) {
            invalid("Invalid file chunk");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String upload$lambda$27$lambda$26(RemoteUploads $uploads, String $name, int $size) {
        return $uploads.create($name, $size);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long upload$lambda$29(RemoteUploads $uploads, String $id, int $offset, byte[] $bytes) {
        Intrinsics.checkNotNull($bytes);
        return $uploads.append($id, $offset, $bytes);
    }

    private final <T> T fileIO(Function0<? extends T> block) throws ApiError {
        try {
            return block.invoke();
        } catch (IOException e) {
            throw new ApiError(409, "file_unavailable", "The file could not be read or stored on the phone", null, 8, null);
        }
    }

    private final HttpResponse history(HttpRequest req, Map<String, String> query) throws ApiError {
        boolean z;
        int iIntValue;
        int iIntValue2;
        JsonObject result;
        method(req, ShareTarget.METHOD_GET);
        RemoteHistory source = this.history;
        if (source == null) {
            throw new ApiError(404, "not_found", "History is not supported by this phone", null, 8, null);
        }
        if (!source.getEnabled()) {
            throw new ApiError(403, "history_disabled", "Allow history viewing in Connect a computer on the phone", null, 8, null);
        }
        Iterable $this$any$iv = query.keySet();
        boolean z2 = false;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                Object element$iv = it.next();
                String it2 = (String) element$iv;
                if (!SetsKt.setOf((Object[]) new String[]{"offset", "limit"}).contains(it2)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            invalid("Only offset and limit are supported");
            throw new KotlinNothingValueException();
        }
        List parts = StringsKt.split$default((CharSequence) StringsKt.removePrefix(req.getPath(), (CharSequence) "/api/v1/history/"), new char[]{IOUtils.DIR_SEPARATOR_UNIX}, false, 0, 6, (Object) null);
        if (Intrinsics.areEqual(CollectionsKt.firstOrNull(parts), "conversations")) {
            Iterable $this$any$iv2 = CollectionsKt.drop(parts, 1);
            if (!($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
                Iterator it3 = $this$any$iv2.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z2 = false;
                        break;
                    }
                    Object element$iv2 = it3.next();
                    String it4 = (String) element$iv2;
                    if (!HISTORY_ID.matches(it4)) {
                        z2 = true;
                        break;
                    }
                }
            }
            if (!z2) {
                boolean bodyPage = parts.size() == 6 && Intrinsics.areEqual(parts.get(2), "runs") && Intrinsics.areEqual(parts.get(4), "bodies");
                int max = bodyPage ? 3000 : 50;
                String it5 = query.get("offset");
                if (it5 != null) {
                    Integer intOrNull = StringsKt.toIntOrNull(it5);
                    if (intOrNull == null) {
                        invalid("offset must be an integer");
                        throw new KotlinNothingValueException();
                    }
                    iIntValue = intOrNull.intValue();
                } else {
                    iIntValue = 0;
                }
                int offset = iIntValue;
                String it6 = query.get("limit");
                if (it6 != null) {
                    Integer intOrNull2 = StringsKt.toIntOrNull(it6);
                    if (intOrNull2 == null) {
                        invalid("limit must be an integer");
                        throw new KotlinNothingValueException();
                    }
                    iIntValue2 = intOrNull2.intValue();
                } else {
                    iIntValue2 = bodyPage ? max : 20;
                }
                int limit = iIntValue2;
                if (offset >= 0 && offset <= Integer.MAX_VALUE - max) {
                    if (1 <= limit && limit <= max) {
                        try {
                            try {
                                if (parts.size() == 1) {
                                    result = source.conversations(offset, limit);
                                } else if (parts.size() == 2) {
                                    result = source.turns((String) parts.get(1), offset, limit);
                                } else {
                                    if (parts.size() != 4 || !Intrinsics.areEqual(parts.get(2), "runs")) {
                                        try {
                                            if (!bodyPage || !SPAN_ID.matches((CharSequence) parts.get(5))) {
                                                throw new ApiError(404, "not_found", "No such history endpoint", null, 8, null);
                                            }
                                            result = source.body((String) parts.get(1), (String) parts.get(3), (String) parts.get(5), offset, limit);
                                        } catch (IOException e) {
                                        }
                                        throw new ApiError(503, "history_unavailable", "This record could not be read; try again", null, 8, null);
                                    }
                                    result = source.run((String) parts.get(1), (String) parts.get(3), offset, limit);
                                }
                                if (result == null) {
                                    throw new ApiError(404, "not_found", "The conversation, run or request is no longer available", null, 8, null);
                                }
                                if (source.getEnabled()) {
                                    return ok$default(this, result, 0, 2, null);
                                }
                                throw new ApiError(403, "history_disabled", "History viewing was turned off on the phone", null, 8, null);
                            } catch (IOException e2) {
                            }
                        } catch (IOException e3) {
                        }
                    }
                }
                invalid("Invalid page bounds");
                throw new KotlinNothingValueException();
            }
        }
        throw new ApiError(404, "not_found", "No such history endpoint", null, 8, null);
    }

    private final JsonObject body(HttpRequest req, Set<String> allowed) throws ApiError {
        String lowerCase;
        Object objM13175constructorimpl;
        String strSubstringBefore$default;
        String string;
        String strHeader = req.header("content-type");
        if (strHeader == null || (strSubstringBefore$default = StringsKt.substringBefore$default(strHeader, ';', (String) null, 2, (Object) null)) == null || (string = StringsKt.trim((CharSequence) strSubstringBefore$default).toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        if (!Intrinsics.areEqual(lowerCase, "application/json")) {
            throw new ApiError(415, "unsupported_media_type", "Content-Type must be application/json", null, 8, null);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            RemoteTaskApi remoteTaskApi = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Json.INSTANCE.parseToJsonElement(new String(req.getBody(), Charsets.UTF_8)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        JsonObject jsonObject = objM13175constructorimpl instanceof JsonObject ? (JsonObject) objM13175constructorimpl : null;
        if (jsonObject == null) {
            invalid("Body must be a JSON object");
            throw new KotlinNothingValueException();
        }
        JsonObject b = jsonObject;
        Iterable $this$any$iv = b.keySet();
        boolean z = false;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                String it = (String) element$iv;
                if (!allowed.contains(it)) {
                    z = true;
                    break;
                }
            }
        }
        if (!z) {
            return b;
        }
        invalid("Unsupported request fields");
        throw new KotlinNothingValueException();
    }

    private final String string(JsonObject body, String key) throws ApiError {
        JsonElement v = (JsonElement) body.get((Object) key);
        if (v == null || Intrinsics.areEqual(v, JsonNull.INSTANCE)) {
            return null;
        }
        if (!(v instanceof JsonPrimitive)) {
            invalid(key + " must be a string");
            throw new KotlinNothingValueException();
        }
        if (((JsonPrimitive) v).getIsString()) {
            return ((JsonPrimitive) v).getContent();
        }
        invalid(key + " must be a string");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Integer integer(JsonObject body, String key) throws ApiError {
        JsonElement v = (JsonElement) body.get((Object) key);
        if (v == null || Intrinsics.areEqual(v, JsonNull.INSTANCE)) {
            return null;
        }
        if (!(v instanceof JsonPrimitive)) {
            invalid(key + " must be an integer");
            throw new KotlinNothingValueException();
        }
        if (((JsonPrimitive) v).getIsString()) {
            invalid(key + " must be an integer");
            throw new KotlinNothingValueException();
        }
        Integer intOrNull = JsonElementKt.getIntOrNull((JsonPrimitive) v);
        if (intOrNull != null) {
            return Integer.valueOf(intOrNull.intValue());
        }
        invalid(key + " must be an integer");
        throw new KotlinNothingValueException();
    }

    private final Map<String, String> query(HttpRequest req) throws ApiError {
        int i = 1;
        int i2 = 0;
        if (req.getQuery().length() == 0) {
            return MapsKt.emptyMap();
        }
        Iterable $this$map$iv = StringsKt.split$default((CharSequence) req.getQuery(), new char[]{Typography.amp}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            char[] cArr = new char[i];
            cArr[i2] = '=';
            List pair = StringsKt.split$default((CharSequence) it, cArr, false, 2, 2, (Object) null);
            if (pair.size() != 2) {
                invalid("Malformed query");
                throw new KotlinNothingValueException();
            }
            try {
                destination$iv$iv.add(TuplesKt.to(URLDecoder.decode((String) pair.get(i2), ACRAConstants.UTF8), URLDecoder.decode((String) pair.get(1), ACRAConstants.UTF8)));
                i = 1;
                i2 = 0;
            } catch (IllegalArgumentException e) {
                invalid("Malformed query");
                throw new KotlinNothingValueException();
            }
        }
        List fields = (List) destination$iv$iv;
        List $this$map$iv2 = fields;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            Pair it2 = (Pair) item$iv$iv2;
            destination$iv$iv2.add((String) it2.getFirst());
        }
        if (CollectionsKt.distinct((List) destination$iv$iv2).size() == fields.size()) {
            return MapsKt.toMap(fields);
        }
        invalid("Duplicate query parameter");
        throw new KotlinNothingValueException();
    }

    private final void method(HttpRequest req, String expected) throws ApiError {
        if (Intrinsics.areEqual(req.getMethod(), expected)) {
            return;
        }
        wrongMethod(expected);
        throw new KotlinNothingValueException();
    }

    private final Void wrongMethod(String allow) throws ApiError {
        throw new ApiError(405, "method_not_allowed", "Method not allowed", MapsKt.mapOf(TuplesKt.to(HttpHeaders.ALLOW, allow)));
    }

    private final Void invalid(String message) throws ApiError {
        throw new ApiError(400, "invalid_argument", message, null, 8, null);
    }

    /* JADX INFO: compiled from: RemoteTaskApi.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\t\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B5\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/remote/RemoteTaskApi$ApiError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", NotificationCompat.CATEGORY_STATUS, "", "code", "", "message", "headers", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getStatus", "()I", "getCode", "()Ljava/lang/String;", "getHeaders", "()Ljava/util/Map;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class ApiError extends Exception {
        private final String code;
        private final Map<String, String> headers;
        private final int status;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ApiError(int status, String code, String message, Map<String, String> headers) {
            super(message);
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.status = status;
            this.code = code;
            this.headers = headers;
        }

        public /* synthetic */ ApiError(int i, String str, String str2, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, str, str2, (i2 & 8) != 0 ? MapsKt.emptyMap() : map);
        }

        public final String getCode() {
            return this.code;
        }

        public final Map<String, String> getHeaders() {
            return this.headers;
        }

        public final int getStatus() {
            return this.status;
        }
    }

    private final HttpResponse ok(JsonObject body, int status) {
        return HttpResponse.Companion.json$default(HttpResponse.INSTANCE, status, body.toString(), null, 4, null);
    }

    static /* synthetic */ HttpResponse ok$default(RemoteTaskApi remoteTaskApi, JsonObject jsonObject, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 200;
        }
        return remoteTaskApi.ok(jsonObject, i);
    }

    /* JADX INFO: compiled from: RemoteTaskApi.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/remote/RemoteTaskApi$Companion;", "", "<init>", "()V", "ROOT", "", "ID", "Lkotlin/text/Regex;", "EXPORT_PATH", "UPLOAD", "RESULT", "HISTORY_ID", "SPAN_ID", "error", "Lcom/mibot/core/remote/HttpResponse;", NotificationCompat.CATEGORY_STATUS, "", "code", "message", "headers", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HttpResponse error$default(Companion companion, int i, String str, String str2, Map map, int i2, Object obj) {
            if ((i2 & 8) != 0) {
                map = MapsKt.emptyMap();
            }
            return companion.error(i, str, str2, map);
        }

        public final HttpResponse error(int status, final String code, final String message, Map<String, String> headers) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(headers, "headers");
            HttpResponse.Companion companion = HttpResponse.INSTANCE;
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            JsonElementBuildersKt.putJsonObject(builder$iv, "error", new Function1() { // from class: com.mibot.core.remote.RemoteTaskApi$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RemoteTaskApi.Companion.error$lambda$1$lambda$0(code, message, (JsonObjectBuilder) obj);
                }
            });
            Unit unit = Unit.INSTANCE;
            return companion.json(status, builder$iv.build().toString(), headers);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit error$lambda$1$lambda$0(String $code, String $message, JsonObjectBuilder putJsonObject) {
            Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
            JsonElementBuildersKt.put(putJsonObject, "code", $code);
            JsonElementBuildersKt.put(putJsonObject, "message", $message);
            return Unit.INSTANCE;
        }
    }
}
