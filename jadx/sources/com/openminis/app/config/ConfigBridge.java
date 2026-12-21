package com.openminis.app.config;

import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.config.audit.ConfigAuditActor;
import com.openminis.app.config.audit.ConfigAuditEntry;
import com.openminis.app.config.audit.ConfigAuditLog;
import com.openminis.app.config.audit.ConfigAuditStatus;
import com.openminis.app.config.confirm.ConfigConfirmationGate;
import com.openminis.app.config.confirm.ConfirmOutcome;
import com.openminis.app.config.confirm.PendingConfigChange;
import com.openminis.app.config.confirm.PendingConfigChangeItem;
import com.openminis.app.config.readable.ConfigReadableRenderer;
import com.openminis.app.config.readable.ReadableSummary;
import com.openminis.app.config.readable.RedactedConfigValue;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ConfigBridge.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002;<B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005J\u0006\u0010\u0011\u001a\u00020\u000eJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u0005J\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u0005J.\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u00072\b\b\u0002\u0010\u001a\u001a\u00020\u0007J\u0010\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0002JB\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0007H\u0002J*\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u00152\b\u0010\"\u001a\u0004\u0018\u00010\u00052\u0006\u0010#\u001a\u00020\u00052\b\u0010$\u001a\u0004\u0018\u00010\u0005J:\u0010%\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u00152\b\u0010\"\u001a\u0004\u0018\u00010\u00052\u0006\u0010#\u001a\u00020\u00052\b\u0010$\u001a\u0004\u0018\u00010\u00052\u0006\u0010&\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010'J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020)H\u0002J\u0018\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020)2\u0006\u0010-\u001a\u00020\u0005H\u0002J\u0018\u0010.\u001a\u00020)2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u0005H\u0002J\u0018\u00102\u001a\u00020\u000e2\u0006\u00103\u001a\u00020\u00072\b\u00104\u001a\u0004\u0018\u00010\u0005J\u000e\u00105\u001a\u00020\u000e2\u0006\u00106\u001a\u00020\u0005J\u0010\u00107\u001a\u00020\u000e2\u0006\u00108\u001a\u000209H\u0002J(\u0010:\u001a\u00020\u000e2\u0006\u00106\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\b\u0010$\u001a\u0004\u0018\u00010\u00052\u0006\u0010&\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/openminis/app/config/ConfigBridge;", "", "<init>", "()V", "TAG", "", "DEFAULT_PAGE_SIZE", "", "MAX_PAGE_SIZE", "isoFormatter", "Ljava/text/SimpleDateFormat;", "isEnabled", "", "unavailableErrorEnvelope", "Lorg/json/JSONObject;", "path", HelperHandoff.KEY_REASON, "disabledErrorEnvelope", "pathNoteForTopic", "topic", "allTopics", "Lorg/json/JSONArray;", "fieldsForTopic", "readField", "filter", "page", "pageSize", "readFieldRaw", "paginationHint", "totalPages", "total", "pageCount", "writeFields", "items", "caption", "actorRaw", "sessionId", "performWriteBatch", "skipConfirmation", "(Lorg/json/JSONArray;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "maskScalarSecret", "Lcom/openminis/app/config/ConfigValue;", "v", "augmentWithEntryId", "payload", "entryId", "snapshotCollectionChild", "coll", "Lcom/openminis/app/config/ConfigCollection;", "childId", "auditList", "limit", "scope", "auditGet", "id", "auditEntryDict", "e", "Lcom/openminis/app/config/audit/ConfigAuditEntry;", "auditRevert", "Resolved", "CollectionVerb", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConfigBridge {
    public static final int $stable;
    private static final int DEFAULT_PAGE_SIZE = 20;
    public static final ConfigBridge INSTANCE = new ConfigBridge();
    private static final int MAX_PAGE_SIZE = 100;
    private static final String TAG = "ConfigBridge";
    private static final SimpleDateFormat isoFormatter;

    /* JADX INFO: compiled from: ConfigBridge.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CollectionVerb.values().length];
            try {
                iArr[CollectionVerb.APPEND.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[CollectionVerb.REMOVE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.config.ConfigBridge$performWriteBatch$1, reason: invalid class name */
    /* JADX INFO: compiled from: ConfigBridge.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.config.ConfigBridge", f = "ConfigBridge.kt", i = {0, 0, 0, 0, 0}, l = {586}, m = "performWriteBatch", n = {"caption", "actorRaw", "sessionId", "resolved", "readables"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConfigBridge.this.performWriteBatch(null, null, null, null, false, this);
        }
    }

    private ConfigBridge() {
    }

    static {
        SimpleDateFormat $this$isoFormatter_u24lambda_u240 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
        $this$isoFormatter_u24lambda_u240.setTimeZone(TimeZone.getTimeZone("UTC"));
        isoFormatter = $this$isoFormatter_u24lambda_u240;
        $stable = 8;
    }

    public final boolean isEnabled() {
        return MinisConfigPermissionStore.INSTANCE.isEnabled();
    }

    public final JSONObject unavailableErrorEnvelope(String path, String reason) throws JSONException {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(reason, "reason");
        JSONObject $this$unavailableErrorEnvelope_u24lambda_u241 = new JSONObject();
        $this$unavailableErrorEnvelope_u24lambda_u241.put("ok", false);
        $this$unavailableErrorEnvelope_u24lambda_u241.put("error", "feature_unavailable");
        $this$unavailableErrorEnvelope_u24lambda_u241.put(HelperHandoff.KEY_REASON, reason);
        $this$unavailableErrorEnvelope_u24lambda_u241.put("user_message", "The setting '" + path + "' isn't available on this device: " + reason);
        return $this$unavailableErrorEnvelope_u24lambda_u241;
    }

    public final JSONObject disabledErrorEnvelope() throws JSONException {
        JSONObject $this$disabledErrorEnvelope_u24lambda_u242 = new JSONObject();
        $this$disabledErrorEnvelope_u24lambda_u242.put("ok", false);
        $this$disabledErrorEnvelope_u24lambda_u242.put("error", "permission_denied");
        $this$disabledErrorEnvelope_u24lambda_u242.put(HelperHandoff.KEY_REASON, "omega-config is disabled in Settings → Permissions.");
        $this$disabledErrorEnvelope_u24lambda_u242.put("user_message", "I tried to change a setting but omega-config is currently disabled. You can enable it at [Settings → Permissions](minis://settings/permissions), then ask me again. Or change the setting yourself directly through the relevant Settings screen.");
        return $this$disabledErrorEnvelope_u24lambda_u242;
    }

    public final String pathNoteForTopic(String topic) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        if (ConfigRegistry.INSTANCE.get().collection(topic) == null) {
            return null;
        }
        return "Child paths are " + topic + ".<entry_id>.<field>. Use entry_id exactly as `omega-config get " + topic + "` prints it — dots and slashes need no escaping.";
    }

    public final JSONArray allTopics() {
        JSONArray arr = new JSONArray();
        for (String t : ConfigRegistry.INSTANCE.get().topics()) {
            arr.put(t);
        }
        return arr;
    }

    public final JSONArray fieldsForTopic(String topic) throws JSONException {
        Intrinsics.checkNotNullParameter(topic, "topic");
        JSONArray arr = new JSONArray();
        for (ConfigField f : ConfigRegistry.INSTANCE.get().fields(topic)) {
            JSONObject $this$fieldsForTopic_u24lambda_u245_u24lambda_u244 = new JSONObject();
            $this$fieldsForTopic_u24lambda_u245_u24lambda_u244.put("path", f.getPath());
            $this$fieldsForTopic_u24lambda_u245_u24lambda_u244.put("display_name", f.getDisplayName());
            $this$fieldsForTopic_u24lambda_u245_u24lambda_u244.put("description", f.getDescription());
            $this$fieldsForTopic_u24lambda_u245_u24lambda_u244.put("schema", f.getValueSchema().getHelpDescription());
            String lowerCase = f.getAccess().name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            $this$fieldsForTopic_u24lambda_u245_u24lambda_u244.put("access", lowerCase);
            String lowerCase2 = f.getRisk().name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            $this$fieldsForTopic_u24lambda_u245_u24lambda_u244.put("risk", lowerCase2);
            $this$fieldsForTopic_u24lambda_u245_u24lambda_u244.put("revertable", f.getRevertable());
            arr.put($this$fieldsForTopic_u24lambda_u245_u24lambda_u244);
        }
        return arr;
    }

    public static /* synthetic */ JSONObject readField$default(ConfigBridge configBridge, String str, String str2, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            str2 = null;
        }
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return configBridge.readField(str, str2, i, i2);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0092  */
    public final JSONObject readField(String path, String filter, int page, int pageSize) throws JSONException {
        List listEmptyList;
        List<ConfigValue> value;
        List<ConfigValue> listEmptyList2;
        String it;
        Intrinsics.checkNotNullParameter(path, "path");
        JSONObject base = readFieldRaw(path);
        if (!base.optBoolean("ok", false)) {
            return base;
        }
        String str = null;
        if (filter != null && (it = StringsKt.trim((CharSequence) filter).toString()) != null) {
            if (it.length() > 0) {
                str = it;
            }
        }
        String filterText = str;
        if (filterText != null) {
            String lowerCase = filterText.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase != null) {
                Iterable iterableSplit = new Regex("\\s+").split(lowerCase, 0);
                if (iterableSplit != null) {
                    Iterable $this$filter$iv = iterableSplit;
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filter$iv) {
                        if (((String) element$iv$iv).length() > 0) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    listEmptyList = (List) destination$iv$iv;
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        List terms = listEmptyList;
        String valueJSON = base.optString("value", AbstractJsonLexerKt.NULL);
        ConfigValue.Companion companion = ConfigValue.INSTANCE;
        Intrinsics.checkNotNull(valueJSON);
        ConfigValue parsed = companion.decode(valueJSON);
        if (parsed == null) {
            return base;
        }
        JSONObject out = new JSONObject();
        Iterator<String> itKeys = base.keys();
        while (itKeys.hasNext()) {
            String k = itKeys.next();
            out.put(k, base.opt(k));
        }
        if (parsed instanceof ConfigValue.Arr) {
            int totalRaw = ((ConfigValue.Arr) parsed).getValue().size();
            if (terms.isEmpty()) {
                value = ((ConfigValue.Arr) parsed).getValue();
            } else {
                Iterable $this$filter$iv2 = ((ConfigValue.Arr) parsed).getValue();
                Collection destination$iv$iv2 = new ArrayList();
                for (Object element$iv$iv2 : $this$filter$iv2) {
                    JSONObject base2 = base;
                    ConfigValue p0 = (ConfigValue) element$iv$iv2;
                    if (readField$matches(terms, p0)) {
                        destination$iv$iv2.add(element$iv$iv2);
                    }
                    base = base2;
                }
                value = (List) destination$iv$iv2;
            }
            List<ConfigValue> list = value;
            int postFilterCount = list.size();
            if (!terms.isEmpty()) {
                out.put("filtered", true);
                out.put("filter", filterText == null ? "" : filterText);
                out.put("total", totalRaw);
                out.put("matched", postFilterCount);
            }
            boolean wantsPagination = page > 0 || pageSize > 0;
            if (wantsPagination) {
                int size = RangesKt.coerceIn(pageSize > 0 ? pageSize : 20, 1, 100);
                int totalPages = Math.max(1, ((postFilterCount + size) - 1) / size);
                int requestedPage = page > 0 ? page : 1;
                if (requestedPage < 1 || requestedPage > totalPages || postFilterCount == 0) {
                    listEmptyList2 = CollectionsKt.emptyList();
                } else {
                    int start = (requestedPage - 1) * size;
                    totalRaw = totalRaw;
                    int end = Math.min(start + size, postFilterCount);
                    listEmptyList2 = list.subList(start, end);
                }
                List<ConfigValue> list2 = listEmptyList2;
                out.put("value", new ConfigValue.Arr(list2).jsonString());
                boolean hasNext = requestedPage < totalPages && postFilterCount > 0;
                boolean hasPrev = requestedPage > 1;
                JSONObject $this$readField_u24lambda_u249 = new JSONObject();
                $this$readField_u24lambda_u249.put("page", requestedPage);
                $this$readField_u24lambda_u249.put("page_size", size);
                $this$readField_u24lambda_u249.put("total", postFilterCount);
                $this$readField_u24lambda_u249.put("total_pages", totalPages);
                $this$readField_u24lambda_u249.put("has_next", hasNext);
                $this$readField_u24lambda_u249.put("has_prev", hasPrev);
                Unit unit = Unit.INSTANCE;
                out.put("pagination", $this$readField_u24lambda_u249);
                out.put("agent_hint", paginationHint(path, filterText, requestedPage, size, totalPages, postFilterCount, list2.size()));
            } else if (!terms.isEmpty()) {
                out.put("value", new ConfigValue.Arr(list).jsonString());
            }
        } else if (!terms.isEmpty()) {
            ConfigValue.Null kept = readField$matches(terms, parsed) ? parsed : ConfigValue.Null.INSTANCE;
            out.put("value", kept.jsonString());
            out.put("filtered", true);
            out.put("filter", filterText == null ? "" : filterText);
            out.put("total", 1);
            out.put("matched", kept == ConfigValue.Null.INSTANCE ? 0 : 1);
        }
        return out;
    }

    private static final boolean readField$matches(List<String> list, ConfigValue candidate) {
        if (list.isEmpty()) {
            return true;
        }
        String hay = candidate.jsonString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(hay, "toLowerCase(...)");
        List<String> $this$all$iv = list;
        if (($this$all$iv instanceof Collection) && $this$all$iv.isEmpty()) {
            return true;
        }
        for (Object element$iv : $this$all$iv) {
            String it = (String) element$iv;
            if (!StringsKt.contains$default((CharSequence) hay, (CharSequence) it, false, 2, (Object) null)) {
                return false;
            }
        }
        return true;
    }

    private final JSONObject readFieldRaw(String path) throws JSONException {
        if (!MinisConfigPermissionStore.INSTANCE.isEnabled()) {
            return disabledErrorEnvelope();
        }
        ConfigField field = ConfigRegistry.INSTANCE.get().resolveField(path);
        if (field == null) {
            JSONObject $this$readFieldRaw_u24lambda_u2410 = new JSONObject();
            $this$readFieldRaw_u24lambda_u2410.put("ok", false);
            $this$readFieldRaw_u24lambda_u2410.put("error", "unknown_path");
            $this$readFieldRaw_u24lambda_u2410.put(HelperHandoff.KEY_REASON, ConfigRegistry.INSTANCE.get().explainUnknownPath(path));
            return $this$readFieldRaw_u24lambda_u2410;
        }
        if (field.getAccess() == ConfigAccess.HIDDEN) {
            JSONObject $this$readFieldRaw_u24lambda_u2411 = new JSONObject();
            $this$readFieldRaw_u24lambda_u2411.put("ok", false);
            $this$readFieldRaw_u24lambda_u2411.put("error", "permission_denied");
            $this$readFieldRaw_u24lambda_u2411.put(HelperHandoff.KEY_REASON, "'" + path + "' is intentionally not exposed to omega-config.");
            return $this$readFieldRaw_u24lambda_u2411;
        }
        String it = field.getUnavailableReason();
        if (it != null) {
            return INSTANCE.unavailableErrorEnvelope(path, it);
        }
        try {
            ConfigValue v = field.read();
            JSONObject $this$readFieldRaw_u24lambda_u2413 = new JSONObject();
            $this$readFieldRaw_u24lambda_u2413.put("ok", true);
            $this$readFieldRaw_u24lambda_u2413.put("value", v.jsonString());
            $this$readFieldRaw_u24lambda_u2413.put("schema", field.getValueSchema().getHelpDescription());
            $this$readFieldRaw_u24lambda_u2413.put("display_name", field.getDisplayName());
            return $this$readFieldRaw_u24lambda_u2413;
        } catch (ConfigError.PermissionDenied e) {
            JSONObject $this$readFieldRaw_u24lambda_u2414 = new JSONObject();
            $this$readFieldRaw_u24lambda_u2414.put("ok", false);
            $this$readFieldRaw_u24lambda_u2414.put("error", "permission_denied");
            String message = e.getMessage();
            if (message == null) {
                message = "Read access denied.";
            }
            $this$readFieldRaw_u24lambda_u2414.put(HelperHandoff.KEY_REASON, message);
            return $this$readFieldRaw_u24lambda_u2414;
        } catch (Throwable e2) {
            JSONObject $this$readFieldRaw_u24lambda_u2415 = new JSONObject();
            $this$readFieldRaw_u24lambda_u2415.put("ok", false);
            $this$readFieldRaw_u24lambda_u2415.put("error", "read_failed");
            String message2 = e2.getMessage();
            if (message2 == null) {
                message2 = e2.toString();
            }
            $this$readFieldRaw_u24lambda_u2415.put(HelperHandoff.KEY_REASON, message2);
            return $this$readFieldRaw_u24lambda_u2415;
        }
    }

    private final String paginationHint(String path, String filter, int page, int pageSize, int totalPages, int total, int pageCount) {
        String str = filter;
        String filterFragment = str == null || str.length() == 0 ? "" : " --filter \"" + filter + "\"";
        if (total == 0) {
            String str2 = filter;
            if (!(str2 == null || str2.length() == 0)) {
                return "No items match filter '" + filter + "' under '" + path + "'.";
            }
            return "No items under '" + path + "'.";
        }
        if (page > totalPages) {
            String pgWord = totalPages == 1 ? "page" : "pages";
            return "Page " + page + " is out of range (only " + totalPages + StringUtils.SPACE + pgWord + " available). Try: omega-config get " + path + filterFragment + " --page " + totalPages;
        }
        if (totalPages <= 1) {
            String itemWord = total == 1 ? "item" : "items";
            return "Showing all " + total + StringUtils.SPACE + itemWord + " (1 page).";
        }
        if (page >= totalPages) {
            return "Showing page " + page + " of " + totalPages + " (" + pageCount + " of " + total + " items). This is the last page.";
        }
        return "Showing page " + page + " of " + totalPages + " (" + pageCount + " of " + total + " items). To get more, use: omega-config get " + path + filterFragment + " --page " + (page + 1) + " --page-size " + pageSize;
    }

    public final JSONObject writeFields(JSONArray items, String caption, String actorRaw, String sessionId) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(actorRaw, "actorRaw");
        return !MinisConfigPermissionStore.INSTANCE.isEnabled() ? disabledErrorEnvelope() : (JSONObject) BuildersKt__BuildersKt.runBlocking$default(null, new C14931(items, caption, actorRaw, sessionId, null), 1, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.config.ConfigBridge$writeFields$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ConfigBridge.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lorg/json/JSONObject;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.config.ConfigBridge$writeFields$1", f = "ConfigBridge.kt", i = {}, l = {302}, m = "invokeSuspend", n = {}, s = {})
    static final class C14931 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JSONObject>, Object> {
        final /* synthetic */ String $actorRaw;
        final /* synthetic */ String $caption;
        final /* synthetic */ JSONArray $items;
        final /* synthetic */ String $sessionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14931(JSONArray jSONArray, String str, String str2, String str3, Continuation<? super C14931> continuation) {
            super(2, continuation);
            this.$items = jSONArray;
            this.$caption = str;
            this.$actorRaw = str2;
            this.$sessionId = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14931(this.$items, this.$caption, this.$actorRaw, this.$sessionId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JSONObject> continuation) {
            return ((C14931) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objPerformWriteBatch = ConfigBridge.INSTANCE.performWriteBatch(this.$items, this.$caption, this.$actorRaw, this.$sessionId, false, this);
                    if (objPerformWriteBatch == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objPerformWriteBatch;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0338  */
    /* JADX WARN: Code duplicated, block: B:110:0x0351  */
    /* JADX WARN: Code duplicated, block: B:112:0x0359  */
    /* JADX WARN: Code duplicated, block: B:113:0x035c  */
    /* JADX WARN: Code duplicated, block: B:117:0x038d  */
    /* JADX WARN: Code duplicated, block: B:121:0x039a  */
    /* JADX WARN: Code duplicated, block: B:122:0x039e  */
    /* JADX WARN: Code duplicated, block: B:124:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:126:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:134:0x03e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:139:0x041e  */
    /* JADX WARN: Code duplicated, block: B:141:0x0422  */
    /* JADX WARN: Code duplicated, block: B:142:0x0426  */
    /* JADX WARN: Code duplicated, block: B:144:0x0429  */
    /* JADX WARN: Code duplicated, block: B:146:0x042f  */
    /* JADX WARN: Code duplicated, block: B:150:0x0449  */
    /* JADX WARN: Code duplicated, block: B:152:0x045a  */
    /* JADX WARN: Code duplicated, block: B:153:0x045c  */
    /* JADX WARN: Code duplicated, block: B:155:0x045f  */
    /* JADX WARN: Code duplicated, block: B:161:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:167:0x050b  */
    /* JADX WARN: Code duplicated, block: B:168:0x0510  */
    /* JADX WARN: Code duplicated, block: B:171:0x0523  */
    /* JADX WARN: Code duplicated, block: B:172:0x0526  */
    /* JADX WARN: Code duplicated, block: B:175:0x0567  */
    /* JADX WARN: Code duplicated, block: B:176:0x056e  */
    /* JADX WARN: Code duplicated, block: B:195:0x0632  */
    /* JADX WARN: Code duplicated, block: B:198:0x0644 A[LOOP:0: B:196:0x063e->B:198:0x0644, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:200:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:202:0x06cd  */
    /* JADX WARN: Code duplicated, block: B:205:0x06df A[LOOP:1: B:203:0x06d9->B:205:0x06df, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:207:0x075b  */
    /* JADX WARN: Code duplicated, block: B:209:0x075f  */
    /* JADX WARN: Code duplicated, block: B:211:0x078c  */
    /* JADX WARN: Code duplicated, block: B:214:0x079c  */
    /* JADX WARN: Code duplicated, block: B:216:0x04cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x0131 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:0x0280 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x02a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:0x02b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x0310 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x035f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x03f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x0476 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:0x0462 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:30:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:36:0x0108  */
    /* JADX WARN: Code duplicated, block: B:38:0x0119  */
    /* JADX WARN: Code duplicated, block: B:42:0x0159  */
    /* JADX WARN: Code duplicated, block: B:44:0x015d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0193  */
    /* JADX WARN: Code duplicated, block: B:54:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:55:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:58:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:59:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:62:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:63:0x020c  */
    /* JADX WARN: Code duplicated, block: B:65:0x0213  */
    /* JADX WARN: Code duplicated, block: B:66:0x0217  */
    /* JADX WARN: Code duplicated, block: B:68:0x021a  */
    /* JADX WARN: Code duplicated, block: B:70:0x0220  */
    /* JADX WARN: Code duplicated, block: B:74:0x0236  */
    /* JADX WARN: Code duplicated, block: B:75:0x0239  */
    /* JADX WARN: Code duplicated, block: B:77:0x0241  */
    /* JADX WARN: Code duplicated, block: B:78:0x0248  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x024c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0251  */
    /* JADX WARN: Code duplicated, block: B:83:0x0271 A[PHI: r34
      0x0271: PHI (r34v2 'i' int) = (r34v1 'i' int), (r34v3 'i' int) binds: [B:37:0x0117, B:35:0x0104] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:87:0x029f  */
    /* JADX WARN: Code duplicated, block: B:91:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:95:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:96:0x02da  */
    /* JADX WARN: Code duplicated, block: B:99:0x0305  */
    public final Object performWriteBatch(JSONArray jSONArray, String str, String str2, String str3, boolean skipConfirmation, Continuation<? super JSONObject> continuation) {
        AnonymousClass1 anonymousClass1;
        ArrayList resolved;
        ArrayList readables;
        Object objRequestConfirmation;
        String actorRaw;
        String sessionId;
        ArrayList resolved2;
        String caption;
        ConfirmOutcome.Approved outcome;
        String caption2;
        String sessionId2;
        String caption3;
        int i;
        JSONArray items;
        String actorRaw2;
        String sessionId3;
        String caption4;
        Object obj;
        boolean isRemove;
        String resolvePath;
        AnonymousClass1 anonymousClass2;
        int i2;
        ConfigRegistry configRegistry;
        ConfigCollection coll;
        ConfigValue parsedValue;
        ConfigValue redactedNewValue;
        CollectionVerb collectionVerb;
        ConfigValue.Str str4;
        String displayString;
        ReadableSummary readable;
        String displayString2;
        String displayString3;
        String str5;
        ArrayList resolvedItems;
        ConfigField field;
        String it;
        ArrayList resolvedItems2;
        String reason;
        ConfigValue parsedValue2;
        ConfigValue.Null oldValue;
        ConfigValue.Arr newValue;
        String displayVerb;
        String displayPath;
        String displayNew;
        String displayOld;
        ConfigValue.Arr arr;
        List<ConfigValue> listEmptyList;
        int $i$f$filter;
        Collection destination$iv$iv;
        List filtered;
        boolean z;
        boolean isSecretField;
        ConfigValue redactedNewValue2;
        ConfigValue configValue;
        String displayNew2;
        String displayString4;
        ConfigSchema valueSchema;
        ConfigSchema.Array array;
        ConfigValue.Arr arr2;
        List<ConfigValue> listEmptyList2;
        final ConfigAuditActor actor;
        final ConfigAuditLog audit;
        JSONObject response;
        List warnings;
        long now;
        Iterator it2;
        int i3;
        long now2;
        Iterator it3;
        int i4;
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
        AnonymousClass1 anonymousClass3 = anonymousClass1;
        Object $result = anonymousClass3.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass3.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String caption5 = str;
                String sessionId4 = str3;
                JSONArray items2 = jSONArray;
                String actorRaw3 = str2;
                resolved = new ArrayList(items2.length());
                ArrayList resolvedItems3 = new ArrayList(items2.length());
                readables = new ArrayList(items2.length());
                int length = items2.length();
                int i5 = 0;
                while (i5 < length) {
                    JSONObject raw = items2.optJSONObject(i5);
                    if (raw == null) {
                        i = length;
                        anonymousClass2 = anonymousClass3;
                        i2 = i5;
                        obj = coroutine_suspended;
                        resolvedItems = resolvedItems3;
                        items = items2;
                        actorRaw2 = actorRaw3;
                        sessionId3 = sessionId4;
                        caption4 = caption5;
                    } else {
                        i = length;
                        items = items2;
                        String rawPath = raw.optString("path", "");
                        actorRaw2 = actorRaw3;
                        String valueJSON = raw.optString("value_json", AbstractJsonLexerKt.NULL);
                        Intrinsics.checkNotNull(rawPath);
                        sessionId3 = sessionId4;
                        caption4 = caption5;
                        boolean isAppend = StringsKt.endsWith$default(rawPath, ".append", false, 2, (Object) null);
                        if (isAppend) {
                            obj = coroutine_suspended;
                        } else {
                            obj = coroutine_suspended;
                            isRemove = StringsKt.endsWith$default(rawPath, ".remove", false, 2, (Object) null);
                            if (isAppend) {
                                resolvePath = StringsKt.removeSuffix(rawPath, (CharSequence) ".append");
                            } else if (isRemove) {
                                resolvePath = StringsKt.removeSuffix(rawPath, (CharSequence) ".remove");
                            } else {
                                resolvePath = rawPath;
                            }
                            anonymousClass2 = anonymousClass3;
                            if (!isAppend || isRemove) {
                                i2 = i5;
                                configRegistry = ConfigRegistry.INSTANCE.get();
                                Intrinsics.checkNotNull(resolvePath);
                                if (configRegistry.collection(resolvePath) != null) {
                                    coll = ConfigRegistry.INSTANCE.get().collection(resolvePath);
                                    Intrinsics.checkNotNull(coll);
                                    ConfigValue.Companion companion = ConfigValue.INSTANCE;
                                    Intrinsics.checkNotNull(valueJSON);
                                    parsedValue = companion.decode(valueJSON);
                                    if (parsedValue == null) {
                                        JSONObject $this$performWriteBatch_u24lambda_u2416 = new JSONObject();
                                        $this$performWriteBatch_u24lambda_u2416.put("ok", false);
                                        $this$performWriteBatch_u24lambda_u2416.put("error", "invalid_value");
                                        $this$performWriteBatch_u24lambda_u2416.put(HelperHandoff.KEY_REASON, "Value JSON is not parseable for '" + rawPath + "'.");
                                        return $this$performWriteBatch_u24lambda_u2416;
                                    }
                                    if (!isAppend && !coll.getAddable()) {
                                        JSONObject $this$performWriteBatch_u24lambda_u2417 = new JSONObject();
                                        $this$performWriteBatch_u24lambda_u2417.put("ok", false);
                                        $this$performWriteBatch_u24lambda_u2417.put("error", "permission_denied");
                                        $this$performWriteBatch_u24lambda_u2417.put(HelperHandoff.KEY_REASON, "Collection '" + coll.getBasePath() + "' does not allow .append.");
                                        return $this$performWriteBatch_u24lambda_u2417;
                                    }
                                    if (!isRemove && !coll.getRemovable()) {
                                        JSONObject $this$performWriteBatch_u24lambda_u2418 = new JSONObject();
                                        $this$performWriteBatch_u24lambda_u2418.put("ok", false);
                                        $this$performWriteBatch_u24lambda_u2418.put("error", "permission_denied");
                                        $this$performWriteBatch_u24lambda_u2418.put(HelperHandoff.KEY_REASON, "Collection '" + coll.getBasePath() + "' does not allow .remove.");
                                        return $this$performWriteBatch_u24lambda_u2418;
                                    }
                                    if (isAppend) {
                                        redactedNewValue = parsedValue.redactingSecrets();
                                    } else {
                                        redactedNewValue = parsedValue;
                                    }
                                    if (isAppend) {
                                        collectionVerb = CollectionVerb.APPEND;
                                    } else {
                                        collectionVerb = CollectionVerb.REMOVE;
                                    }
                                    resolved.add(new Resolved(null, coll, collectionVerb, rawPath, coll.getBasePath(), ConfigValue.Null.INSTANCE, parsedValue, redactedNewValue));
                                    if (isAppend) {
                                        readable = ConfigReadableRenderer.INSTANCE.forCollectionAdd(coll, RedactedConfigValue.INSTANCE.payload(parsedValue));
                                    } else {
                                        ConfigReadableRenderer configReadableRenderer = ConfigReadableRenderer.INSTANCE;
                                        if (parsedValue instanceof ConfigValue.Str) {
                                            str4 = (ConfigValue.Str) parsedValue;
                                        } else {
                                            str4 = null;
                                        }
                                        if (str4 != null || (displayString = str4.getValue()) == null) {
                                            displayString = parsedValue.getDisplayString();
                                        }
                                        readable = configReadableRenderer.forCollectionRemove(coll, displayString);
                                    }
                                    readables.add(readable);
                                    String displayName = coll.getDisplayName();
                                    if (isAppend) {
                                        displayString2 = "";
                                    } else {
                                        displayString2 = parsedValue.getDisplayString();
                                    }
                                    if (isAppend) {
                                        displayString3 = redactedNewValue.getDisplayString();
                                    } else {
                                        displayString3 = "";
                                    }
                                    if (isAppend) {
                                        str5 = "add";
                                    } else {
                                        str5 = "remove";
                                    }
                                    resolvedItems3.add(new PendingConfigChangeItem(null, displayName, rawPath, displayString2, displayString3, str5, coll.getRisk(), readable, false, 257, null));
                                    resolvedItems = resolvedItems3;
                                }
                            } else {
                                i2 = i5;
                            }
                            ConfigRegistry configRegistry2 = ConfigRegistry.INSTANCE.get();
                            Intrinsics.checkNotNull(resolvePath);
                            field = configRegistry2.resolveField(resolvePath);
                            if (field == null) {
                                JSONObject $this$performWriteBatch_u24lambda_u2419 = new JSONObject();
                                $this$performWriteBatch_u24lambda_u2419.put("ok", false);
                                $this$performWriteBatch_u24lambda_u2419.put("error", "unknown_path");
                                $this$performWriteBatch_u24lambda_u2419.put(HelperHandoff.KEY_REASON, ConfigRegistry.INSTANCE.get().explainUnknownPath(resolvePath));
                                return $this$performWriteBatch_u24lambda_u2419;
                            }
                            it = field.getUnavailableReason();
                            if (it != null) {
                                return INSTANCE.unavailableErrorEnvelope(rawPath, it);
                            }
                            resolvedItems2 = resolvedItems3;
                            if (field.getAccess() != ConfigAccess.READWRITE) {
                                if (field.getAccess() == ConfigAccess.HIDDEN) {
                                    reason = "'" + rawPath + "' is intentionally not exposed to omega-config.";
                                } else {
                                    reason = "'" + rawPath + "' is read-only.";
                                }
                                JSONObject $this$performWriteBatch_u24lambda_u2421 = new JSONObject();
                                $this$performWriteBatch_u24lambda_u2421.put("ok", false);
                                $this$performWriteBatch_u24lambda_u2421.put("error", "permission_denied");
                                $this$performWriteBatch_u24lambda_u2421.put(HelperHandoff.KEY_REASON, reason);
                                return $this$performWriteBatch_u24lambda_u2421;
                            }
                            ConfigValue.Companion companion2 = ConfigValue.INSTANCE;
                            Intrinsics.checkNotNull(valueJSON);
                            parsedValue2 = companion2.decode(valueJSON);
                            if (parsedValue2 == null) {
                                JSONObject $this$performWriteBatch_u24lambda_u2422 = new JSONObject();
                                $this$performWriteBatch_u24lambda_u2422.put("ok", false);
                                $this$performWriteBatch_u24lambda_u2422.put("error", "invalid_value");
                                $this$performWriteBatch_u24lambda_u2422.put(HelperHandoff.KEY_REASON, "Value JSON is not parseable for '" + rawPath + "'.");
                                return $this$performWriteBatch_u24lambda_u2422;
                            }
                            try {
                                oldValue = field.read();
                            } catch (Throwable th) {
                                oldValue = ConfigValue.Null.INSTANCE;
                            }
                            if (isAppend) {
                                valueSchema = field.getValueSchema();
                                if (valueSchema instanceof ConfigSchema.Array) {
                                    array = (ConfigSchema.Array) valueSchema;
                                } else {
                                    array = null;
                                }
                                if (array != null) {
                                    ConfigSchema.Array arrSchema = array;
                                    try {
                                        arrSchema.getInner().validate(parsedValue2);
                                        if (oldValue instanceof ConfigValue.Arr) {
                                            arr2 = (ConfigValue.Arr) oldValue;
                                        } else {
                                            arr2 = null;
                                        }
                                        if (arr2 != null || (listEmptyList2 = arr2.getValue()) == null) {
                                            listEmptyList2 = CollectionsKt.emptyList();
                                        }
                                        newValue = new ConfigValue.Arr(CollectionsKt.plus((Collection<? extends ConfigValue>) listEmptyList2, parsedValue2));
                                        displayVerb = "append";
                                        displayNew = parsedValue2.getDisplayString();
                                        displayPath = rawPath;
                                        displayOld = "";
                                    } catch (ConfigError e) {
                                        JSONObject $this$performWriteBatch_u24lambda_u2424 = new JSONObject();
                                        $this$performWriteBatch_u24lambda_u2424.put("ok", false);
                                        $this$performWriteBatch_u24lambda_u2424.put("error", "validation_failed");
                                        String message = e.getMessage();
                                        if (message == null) {
                                            message = e.toString();
                                        }
                                        $this$performWriteBatch_u24lambda_u2424.put(HelperHandoff.KEY_REASON, message);
                                        return $this$performWriteBatch_u24lambda_u2424;
                                    }
                                } else {
                                    JSONObject $this$performWriteBatch_u24lambda_u2423 = new JSONObject();
                                    $this$performWriteBatch_u24lambda_u2423.put("ok", false);
                                    $this$performWriteBatch_u24lambda_u2423.put("error", "invalid_value");
                                    $this$performWriteBatch_u24lambda_u2423.put(HelperHandoff.KEY_REASON, "'.append' is only valid on array-typed fields; '" + field.getPath() + "' is not an array.");
                                    return $this$performWriteBatch_u24lambda_u2423;
                                }
                            } else if (isRemove) {
                                if (!(field.getValueSchema() instanceof ConfigSchema.Array)) {
                                    JSONObject $this$performWriteBatch_u24lambda_u2425 = new JSONObject();
                                    $this$performWriteBatch_u24lambda_u2425.put("ok", false);
                                    $this$performWriteBatch_u24lambda_u2425.put("error", "invalid_value");
                                    $this$performWriteBatch_u24lambda_u2425.put(HelperHandoff.KEY_REASON, "'.remove' is only valid on array-typed fields; '" + field.getPath() + "' is not an array.");
                                    return $this$performWriteBatch_u24lambda_u2425;
                                }
                                if (oldValue instanceof ConfigValue.Arr) {
                                    arr = (ConfigValue.Arr) oldValue;
                                } else {
                                    arr = null;
                                }
                                if (arr != null || (listEmptyList = arr.getValue()) == null) {
                                    listEmptyList = CollectionsKt.emptyList();
                                }
                                Iterable $this$filterTo$iv$iv = listEmptyList;
                                $i$f$filter = 0;
                                destination$iv$iv = new ArrayList();
                                for (Object element$iv$iv : $this$filterTo$iv$iv) {
                                    int $i$f$filter2 = $i$f$filter;
                                    if (Intrinsics.areEqual((ConfigValue) element$iv$iv, parsedValue2)) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z) {
                                        destination$iv$iv.add(element$iv$iv);
                                    }
                                    $i$f$filter = $i$f$filter2;
                                }
                                filtered = (List) destination$iv$iv;
                                if (filtered.size() == listEmptyList.size()) {
                                    JSONObject $this$performWriteBatch_u24lambda_u2427 = new JSONObject();
                                    $this$performWriteBatch_u24lambda_u2427.put("ok", false);
                                    $this$performWriteBatch_u24lambda_u2427.put("error", "not_found");
                                    $this$performWriteBatch_u24lambda_u2427.put(HelperHandoff.KEY_REASON, "No occurrence of value " + parsedValue2.getDisplayString() + " in '" + field.getPath() + "'.");
                                    return $this$performWriteBatch_u24lambda_u2427;
                                }
                                ConfigValue newValue2 = new ConfigValue.Arr(filtered);
                                String displayOld2 = parsedValue2.getDisplayString();
                                displayNew = "";
                                displayPath = rawPath;
                                displayOld = displayOld2;
                                newValue = newValue2;
                                displayVerb = "remove";
                            } else {
                                try {
                                    ConfigValue normalized = field.normalize(parsedValue2);
                                    field.getValueSchema().validate(normalized);
                                    field.validate(normalized);
                                    newValue = normalized;
                                    displayVerb = "set";
                                    String displayPath2 = field.getPath();
                                    String displayOld3 = oldValue.getDisplayString();
                                    displayPath = displayPath2;
                                    displayNew = newValue.getDisplayString();
                                    displayOld = displayOld3;
                                } catch (ConfigError e2) {
                                    JSONObject $this$performWriteBatch_u24lambda_u2429 = new JSONObject();
                                    $this$performWriteBatch_u24lambda_u2429.put("ok", false);
                                    $this$performWriteBatch_u24lambda_u2429.put("error", "validation_failed");
                                    String message2 = e2.getMessage();
                                    if (message2 == null) {
                                        message2 = e2.toString();
                                    }
                                    $this$performWriteBatch_u24lambda_u2429.put(HelperHandoff.KEY_REASON, message2);
                                    return $this$performWriteBatch_u24lambda_u2429;
                                }
                            }
                            isSecretField = ConfigValue.INSTANCE.getSECRET_KEYS().contains(StringsKt.substringAfterLast$default(field.getPath(), '.', (String) null, 2, (Object) null));
                            if (isSecretField) {
                                redactedNewValue2 = maskScalarSecret(newValue);
                            } else {
                                redactedNewValue2 = newValue;
                            }
                            String path = field.getPath();
                            String scope = field.getScope();
                            if (isSecretField) {
                                configValue = redactedNewValue2;
                            } else {
                                configValue = null;
                            }
                            resolved.add(new Resolved(field, null, null, path, scope, oldValue, newValue, configValue));
                            displayNew2 = displayNew;
                            String fieldLeaf = StringsKt.substringAfterLast$default(field.getPath(), '.', (String) null, 2, (Object) null);
                            ReadableSummary readable2 = ConfigReadableRenderer.INSTANCE.forFieldWrite(field, RedactedConfigValue.INSTANCE.field(fieldLeaf, oldValue), RedactedConfigValue.INSTANCE.field(fieldLeaf, newValue));
                            readables.add(readable2);
                            String displayName2 = field.getDisplayName();
                            if (isSecretField) {
                                displayString4 = redactedNewValue2.getDisplayString();
                            } else {
                                displayString4 = displayNew2;
                            }
                            resolvedItems = resolvedItems2;
                            resolvedItems.add(new PendingConfigChangeItem(null, displayName2, displayPath, displayOld, displayString4, displayVerb, field.getRisk(), readable2, false, 257, null));
                        }
                        if (isAppend) {
                            resolvePath = StringsKt.removeSuffix(rawPath, (CharSequence) ".append");
                        } else if (isRemove) {
                            resolvePath = StringsKt.removeSuffix(rawPath, (CharSequence) ".remove");
                        } else {
                            resolvePath = rawPath;
                        }
                        anonymousClass2 = anonymousClass3;
                        if (isAppend) {
                            i2 = i5;
                            configRegistry = ConfigRegistry.INSTANCE.get();
                            Intrinsics.checkNotNull(resolvePath);
                            if (configRegistry.collection(resolvePath) != null) {
                                coll = ConfigRegistry.INSTANCE.get().collection(resolvePath);
                                Intrinsics.checkNotNull(coll);
                                ConfigValue.Companion companion3 = ConfigValue.INSTANCE;
                                Intrinsics.checkNotNull(valueJSON);
                                parsedValue = companion3.decode(valueJSON);
                                if (parsedValue == null) {
                                    JSONObject $this$performWriteBatch_u24lambda_u24110 = new JSONObject();
                                    $this$performWriteBatch_u24lambda_u24110.put("ok", false);
                                    $this$performWriteBatch_u24lambda_u24110.put("error", "invalid_value");
                                    $this$performWriteBatch_u24lambda_u24110.put(HelperHandoff.KEY_REASON, "Value JSON is not parseable for '" + rawPath + "'.");
                                    return $this$performWriteBatch_u24lambda_u24110;
                                }
                                if (!isAppend) {
                                }
                                if (!isRemove) {
                                }
                                if (isAppend) {
                                    redactedNewValue = parsedValue.redactingSecrets();
                                } else {
                                    redactedNewValue = parsedValue;
                                }
                                if (isAppend) {
                                    collectionVerb = CollectionVerb.APPEND;
                                } else {
                                    collectionVerb = CollectionVerb.REMOVE;
                                }
                                resolved.add(new Resolved(null, coll, collectionVerb, rawPath, coll.getBasePath(), ConfigValue.Null.INSTANCE, parsedValue, redactedNewValue));
                                if (isAppend) {
                                    readable = ConfigReadableRenderer.INSTANCE.forCollectionAdd(coll, RedactedConfigValue.INSTANCE.payload(parsedValue));
                                } else {
                                    ConfigReadableRenderer configReadableRenderer2 = ConfigReadableRenderer.INSTANCE;
                                    if (parsedValue instanceof ConfigValue.Str) {
                                        str4 = (ConfigValue.Str) parsedValue;
                                    } else {
                                        str4 = null;
                                    }
                                    if (str4 != null) {
                                        displayString = parsedValue.getDisplayString();
                                    } else {
                                        displayString = parsedValue.getDisplayString();
                                    }
                                    readable = configReadableRenderer2.forCollectionRemove(coll, displayString);
                                }
                                readables.add(readable);
                                String displayName3 = coll.getDisplayName();
                                if (isAppend) {
                                    displayString2 = "";
                                } else {
                                    displayString2 = parsedValue.getDisplayString();
                                }
                                if (isAppend) {
                                    displayString3 = redactedNewValue.getDisplayString();
                                } else {
                                    displayString3 = "";
                                }
                                if (isAppend) {
                                    str5 = "add";
                                } else {
                                    str5 = "remove";
                                }
                                resolvedItems3.add(new PendingConfigChangeItem(null, displayName3, rawPath, displayString2, displayString3, str5, coll.getRisk(), readable, false, 257, null));
                                resolvedItems = resolvedItems3;
                            } else {
                                ConfigRegistry configRegistry3 = ConfigRegistry.INSTANCE.get();
                                Intrinsics.checkNotNull(resolvePath);
                                field = configRegistry3.resolveField(resolvePath);
                                if (field == null) {
                                    JSONObject $this$performWriteBatch_u24lambda_u24111 = new JSONObject();
                                    $this$performWriteBatch_u24lambda_u24111.put("ok", false);
                                    $this$performWriteBatch_u24lambda_u24111.put("error", "unknown_path");
                                    $this$performWriteBatch_u24lambda_u24111.put(HelperHandoff.KEY_REASON, ConfigRegistry.INSTANCE.get().explainUnknownPath(resolvePath));
                                    return $this$performWriteBatch_u24lambda_u24111;
                                }
                                it = field.getUnavailableReason();
                                if (it != null) {
                                    return INSTANCE.unavailableErrorEnvelope(rawPath, it);
                                }
                                resolvedItems2 = resolvedItems3;
                                if (field.getAccess() != ConfigAccess.READWRITE) {
                                    if (field.getAccess() == ConfigAccess.HIDDEN) {
                                        reason = "'" + rawPath + "' is intentionally not exposed to omega-config.";
                                    } else {
                                        reason = "'" + rawPath + "' is read-only.";
                                    }
                                    JSONObject $this$performWriteBatch_u24lambda_u2426 = new JSONObject();
                                    $this$performWriteBatch_u24lambda_u2426.put("ok", false);
                                    $this$performWriteBatch_u24lambda_u2426.put("error", "permission_denied");
                                    $this$performWriteBatch_u24lambda_u2426.put(HelperHandoff.KEY_REASON, reason);
                                    return $this$performWriteBatch_u24lambda_u2426;
                                }
                                ConfigValue.Companion companion4 = ConfigValue.INSTANCE;
                                Intrinsics.checkNotNull(valueJSON);
                                parsedValue2 = companion4.decode(valueJSON);
                                if (parsedValue2 == null) {
                                    JSONObject $this$performWriteBatch_u24lambda_u2428 = new JSONObject();
                                    $this$performWriteBatch_u24lambda_u2428.put("ok", false);
                                    $this$performWriteBatch_u24lambda_u2428.put("error", "invalid_value");
                                    $this$performWriteBatch_u24lambda_u2428.put(HelperHandoff.KEY_REASON, "Value JSON is not parseable for '" + rawPath + "'.");
                                    return $this$performWriteBatch_u24lambda_u2428;
                                }
                                oldValue = field.read();
                                if (isAppend) {
                                    valueSchema = field.getValueSchema();
                                    if (valueSchema instanceof ConfigSchema.Array) {
                                        array = (ConfigSchema.Array) valueSchema;
                                    } else {
                                        array = null;
                                    }
                                    if (array != null) {
                                        ConfigSchema.Array arrSchema2 = array;
                                        arrSchema2.getInner().validate(parsedValue2);
                                        if (oldValue instanceof ConfigValue.Arr) {
                                            arr2 = (ConfigValue.Arr) oldValue;
                                        } else {
                                            arr2 = null;
                                        }
                                        if (arr2 != null) {
                                            listEmptyList2 = CollectionsKt.emptyList();
                                        } else {
                                            listEmptyList2 = CollectionsKt.emptyList();
                                        }
                                        newValue = new ConfigValue.Arr(CollectionsKt.plus((Collection<? extends ConfigValue>) listEmptyList2, parsedValue2));
                                        displayVerb = "append";
                                        displayNew = parsedValue2.getDisplayString();
                                        displayPath = rawPath;
                                        displayOld = "";
                                    } else {
                                        JSONObject $this$performWriteBatch_u24lambda_u24210 = new JSONObject();
                                        $this$performWriteBatch_u24lambda_u24210.put("ok", false);
                                        $this$performWriteBatch_u24lambda_u24210.put("error", "invalid_value");
                                        $this$performWriteBatch_u24lambda_u24210.put(HelperHandoff.KEY_REASON, "'.append' is only valid on array-typed fields; '" + field.getPath() + "' is not an array.");
                                        return $this$performWriteBatch_u24lambda_u24210;
                                    }
                                } else if (isRemove) {
                                    if (!(field.getValueSchema() instanceof ConfigSchema.Array)) {
                                        JSONObject $this$performWriteBatch_u24lambda_u24211 = new JSONObject();
                                        $this$performWriteBatch_u24lambda_u24211.put("ok", false);
                                        $this$performWriteBatch_u24lambda_u24211.put("error", "invalid_value");
                                        $this$performWriteBatch_u24lambda_u24211.put(HelperHandoff.KEY_REASON, "'.remove' is only valid on array-typed fields; '" + field.getPath() + "' is not an array.");
                                        return $this$performWriteBatch_u24lambda_u24211;
                                    }
                                    if (oldValue instanceof ConfigValue.Arr) {
                                        arr = (ConfigValue.Arr) oldValue;
                                    } else {
                                        arr = null;
                                    }
                                    if (arr != null) {
                                        listEmptyList = CollectionsKt.emptyList();
                                    } else {
                                        listEmptyList = CollectionsKt.emptyList();
                                    }
                                    Iterable $this$filterTo$iv$iv2 = listEmptyList;
                                    $i$f$filter = 0;
                                    destination$iv$iv = new ArrayList();
                                    while (r19.hasNext()) {
                                        int $i$f$filter3 = $i$f$filter;
                                        if (Intrinsics.areEqual((ConfigValue) element$iv$iv, parsedValue2)) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (z) {
                                            destination$iv$iv.add(element$iv$iv);
                                        }
                                        $i$f$filter = $i$f$filter3;
                                    }
                                    filtered = (List) destination$iv$iv;
                                    if (filtered.size() == listEmptyList.size()) {
                                        JSONObject $this$performWriteBatch_u24lambda_u24212 = new JSONObject();
                                        $this$performWriteBatch_u24lambda_u24212.put("ok", false);
                                        $this$performWriteBatch_u24lambda_u24212.put("error", "not_found");
                                        $this$performWriteBatch_u24lambda_u24212.put(HelperHandoff.KEY_REASON, "No occurrence of value " + parsedValue2.getDisplayString() + " in '" + field.getPath() + "'.");
                                        return $this$performWriteBatch_u24lambda_u24212;
                                    }
                                    ConfigValue newValue3 = new ConfigValue.Arr(filtered);
                                    String displayOld4 = parsedValue2.getDisplayString();
                                    displayNew = "";
                                    displayPath = rawPath;
                                    displayOld = displayOld4;
                                    newValue = newValue3;
                                    displayVerb = "remove";
                                } else {
                                    ConfigValue normalized2 = field.normalize(parsedValue2);
                                    field.getValueSchema().validate(normalized2);
                                    field.validate(normalized2);
                                    newValue = normalized2;
                                    displayVerb = "set";
                                    String displayPath3 = field.getPath();
                                    String displayOld5 = oldValue.getDisplayString();
                                    displayPath = displayPath3;
                                    displayNew = newValue.getDisplayString();
                                    displayOld = displayOld5;
                                }
                                isSecretField = ConfigValue.INSTANCE.getSECRET_KEYS().contains(StringsKt.substringAfterLast$default(field.getPath(), '.', (String) null, 2, (Object) null));
                                if (isSecretField) {
                                    redactedNewValue2 = maskScalarSecret(newValue);
                                } else {
                                    redactedNewValue2 = newValue;
                                }
                                String path2 = field.getPath();
                                String scope2 = field.getScope();
                                if (isSecretField) {
                                    configValue = redactedNewValue2;
                                } else {
                                    configValue = null;
                                }
                                resolved.add(new Resolved(field, null, null, path2, scope2, oldValue, newValue, configValue));
                                displayNew2 = displayNew;
                                String fieldLeaf2 = StringsKt.substringAfterLast$default(field.getPath(), '.', (String) null, 2, (Object) null);
                                ReadableSummary readable3 = ConfigReadableRenderer.INSTANCE.forFieldWrite(field, RedactedConfigValue.INSTANCE.field(fieldLeaf2, oldValue), RedactedConfigValue.INSTANCE.field(fieldLeaf2, newValue));
                                readables.add(readable3);
                                String displayName4 = field.getDisplayName();
                                if (isSecretField) {
                                    displayString4 = redactedNewValue2.getDisplayString();
                                } else {
                                    displayString4 = displayNew2;
                                }
                                resolvedItems = resolvedItems2;
                                resolvedItems.add(new PendingConfigChangeItem(null, displayName4, displayPath, displayOld, displayString4, displayVerb, field.getRisk(), readable3, false, 257, null));
                            }
                        } else {
                            i2 = i5;
                            configRegistry = ConfigRegistry.INSTANCE.get();
                            Intrinsics.checkNotNull(resolvePath);
                            if (configRegistry.collection(resolvePath) != null) {
                                coll = ConfigRegistry.INSTANCE.get().collection(resolvePath);
                                Intrinsics.checkNotNull(coll);
                                ConfigValue.Companion companion5 = ConfigValue.INSTANCE;
                                Intrinsics.checkNotNull(valueJSON);
                                parsedValue = companion5.decode(valueJSON);
                                if (parsedValue == null) {
                                    JSONObject $this$performWriteBatch_u24lambda_u24112 = new JSONObject();
                                    $this$performWriteBatch_u24lambda_u24112.put("ok", false);
                                    $this$performWriteBatch_u24lambda_u24112.put("error", "invalid_value");
                                    $this$performWriteBatch_u24lambda_u24112.put(HelperHandoff.KEY_REASON, "Value JSON is not parseable for '" + rawPath + "'.");
                                    return $this$performWriteBatch_u24lambda_u24112;
                                }
                                if (!isAppend) {
                                }
                                if (!isRemove) {
                                }
                                if (isAppend) {
                                    redactedNewValue = parsedValue.redactingSecrets();
                                } else {
                                    redactedNewValue = parsedValue;
                                }
                                if (isAppend) {
                                    collectionVerb = CollectionVerb.APPEND;
                                } else {
                                    collectionVerb = CollectionVerb.REMOVE;
                                }
                                resolved.add(new Resolved(null, coll, collectionVerb, rawPath, coll.getBasePath(), ConfigValue.Null.INSTANCE, parsedValue, redactedNewValue));
                                if (isAppend) {
                                    readable = ConfigReadableRenderer.INSTANCE.forCollectionAdd(coll, RedactedConfigValue.INSTANCE.payload(parsedValue));
                                } else {
                                    ConfigReadableRenderer configReadableRenderer3 = ConfigReadableRenderer.INSTANCE;
                                    if (parsedValue instanceof ConfigValue.Str) {
                                        str4 = (ConfigValue.Str) parsedValue;
                                    } else {
                                        str4 = null;
                                    }
                                    if (str4 != null) {
                                        displayString = parsedValue.getDisplayString();
                                    } else {
                                        displayString = parsedValue.getDisplayString();
                                    }
                                    readable = configReadableRenderer3.forCollectionRemove(coll, displayString);
                                }
                                readables.add(readable);
                                String displayName5 = coll.getDisplayName();
                                if (isAppend) {
                                    displayString2 = "";
                                } else {
                                    displayString2 = parsedValue.getDisplayString();
                                }
                                if (isAppend) {
                                    displayString3 = redactedNewValue.getDisplayString();
                                } else {
                                    displayString3 = "";
                                }
                                if (isAppend) {
                                    str5 = "add";
                                } else {
                                    str5 = "remove";
                                }
                                resolvedItems3.add(new PendingConfigChangeItem(null, displayName5, rawPath, displayString2, displayString3, str5, coll.getRisk(), readable, false, 257, null));
                                resolvedItems = resolvedItems3;
                            } else {
                                ConfigRegistry configRegistry4 = ConfigRegistry.INSTANCE.get();
                                Intrinsics.checkNotNull(resolvePath);
                                field = configRegistry4.resolveField(resolvePath);
                                if (field == null) {
                                    JSONObject $this$performWriteBatch_u24lambda_u24113 = new JSONObject();
                                    $this$performWriteBatch_u24lambda_u24113.put("ok", false);
                                    $this$performWriteBatch_u24lambda_u24113.put("error", "unknown_path");
                                    $this$performWriteBatch_u24lambda_u24113.put(HelperHandoff.KEY_REASON, ConfigRegistry.INSTANCE.get().explainUnknownPath(resolvePath));
                                    return $this$performWriteBatch_u24lambda_u24113;
                                }
                                it = field.getUnavailableReason();
                                if (it != null) {
                                    return INSTANCE.unavailableErrorEnvelope(rawPath, it);
                                }
                                resolvedItems2 = resolvedItems3;
                                if (field.getAccess() != ConfigAccess.READWRITE) {
                                    if (field.getAccess() == ConfigAccess.HIDDEN) {
                                        reason = "'" + rawPath + "' is intentionally not exposed to omega-config.";
                                    } else {
                                        reason = "'" + rawPath + "' is read-only.";
                                    }
                                    JSONObject $this$performWriteBatch_u24lambda_u24213 = new JSONObject();
                                    $this$performWriteBatch_u24lambda_u24213.put("ok", false);
                                    $this$performWriteBatch_u24lambda_u24213.put("error", "permission_denied");
                                    $this$performWriteBatch_u24lambda_u24213.put(HelperHandoff.KEY_REASON, reason);
                                    return $this$performWriteBatch_u24lambda_u24213;
                                }
                                ConfigValue.Companion companion6 = ConfigValue.INSTANCE;
                                Intrinsics.checkNotNull(valueJSON);
                                parsedValue2 = companion6.decode(valueJSON);
                                if (parsedValue2 == null) {
                                    JSONObject $this$performWriteBatch_u24lambda_u24214 = new JSONObject();
                                    $this$performWriteBatch_u24lambda_u24214.put("ok", false);
                                    $this$performWriteBatch_u24lambda_u24214.put("error", "invalid_value");
                                    $this$performWriteBatch_u24lambda_u24214.put(HelperHandoff.KEY_REASON, "Value JSON is not parseable for '" + rawPath + "'.");
                                    return $this$performWriteBatch_u24lambda_u24214;
                                }
                                oldValue = field.read();
                                if (isAppend) {
                                    valueSchema = field.getValueSchema();
                                    if (valueSchema instanceof ConfigSchema.Array) {
                                        array = (ConfigSchema.Array) valueSchema;
                                    } else {
                                        array = null;
                                    }
                                    if (array != null) {
                                        ConfigSchema.Array arrSchema3 = array;
                                        arrSchema3.getInner().validate(parsedValue2);
                                        if (oldValue instanceof ConfigValue.Arr) {
                                            arr2 = (ConfigValue.Arr) oldValue;
                                        } else {
                                            arr2 = null;
                                        }
                                        if (arr2 != null) {
                                            listEmptyList2 = CollectionsKt.emptyList();
                                        } else {
                                            listEmptyList2 = CollectionsKt.emptyList();
                                        }
                                        newValue = new ConfigValue.Arr(CollectionsKt.plus((Collection<? extends ConfigValue>) listEmptyList2, parsedValue2));
                                        displayVerb = "append";
                                        displayNew = parsedValue2.getDisplayString();
                                        displayPath = rawPath;
                                        displayOld = "";
                                    } else {
                                        JSONObject $this$performWriteBatch_u24lambda_u24215 = new JSONObject();
                                        $this$performWriteBatch_u24lambda_u24215.put("ok", false);
                                        $this$performWriteBatch_u24lambda_u24215.put("error", "invalid_value");
                                        $this$performWriteBatch_u24lambda_u24215.put(HelperHandoff.KEY_REASON, "'.append' is only valid on array-typed fields; '" + field.getPath() + "' is not an array.");
                                        return $this$performWriteBatch_u24lambda_u24215;
                                    }
                                } else if (isRemove) {
                                    if (!(field.getValueSchema() instanceof ConfigSchema.Array)) {
                                        JSONObject $this$performWriteBatch_u24lambda_u24216 = new JSONObject();
                                        $this$performWriteBatch_u24lambda_u24216.put("ok", false);
                                        $this$performWriteBatch_u24lambda_u24216.put("error", "invalid_value");
                                        $this$performWriteBatch_u24lambda_u24216.put(HelperHandoff.KEY_REASON, "'.remove' is only valid on array-typed fields; '" + field.getPath() + "' is not an array.");
                                        return $this$performWriteBatch_u24lambda_u24216;
                                    }
                                    if (oldValue instanceof ConfigValue.Arr) {
                                        arr = (ConfigValue.Arr) oldValue;
                                    } else {
                                        arr = null;
                                    }
                                    if (arr != null) {
                                        listEmptyList = CollectionsKt.emptyList();
                                    } else {
                                        listEmptyList = CollectionsKt.emptyList();
                                    }
                                    Iterable $this$filterTo$iv$iv3 = listEmptyList;
                                    $i$f$filter = 0;
                                    destination$iv$iv = new ArrayList();
                                    while (r19.hasNext()) {
                                        int $i$f$filter4 = $i$f$filter;
                                        if (Intrinsics.areEqual((ConfigValue) element$iv$iv, parsedValue2)) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (z) {
                                            destination$iv$iv.add(element$iv$iv);
                                        }
                                        $i$f$filter = $i$f$filter4;
                                    }
                                    filtered = (List) destination$iv$iv;
                                    if (filtered.size() == listEmptyList.size()) {
                                        JSONObject $this$performWriteBatch_u24lambda_u24217 = new JSONObject();
                                        $this$performWriteBatch_u24lambda_u24217.put("ok", false);
                                        $this$performWriteBatch_u24lambda_u24217.put("error", "not_found");
                                        $this$performWriteBatch_u24lambda_u24217.put(HelperHandoff.KEY_REASON, "No occurrence of value " + parsedValue2.getDisplayString() + " in '" + field.getPath() + "'.");
                                        return $this$performWriteBatch_u24lambda_u24217;
                                    }
                                    ConfigValue newValue4 = new ConfigValue.Arr(filtered);
                                    String displayOld6 = parsedValue2.getDisplayString();
                                    displayNew = "";
                                    displayPath = rawPath;
                                    displayOld = displayOld6;
                                    newValue = newValue4;
                                    displayVerb = "remove";
                                } else {
                                    ConfigValue normalized3 = field.normalize(parsedValue2);
                                    field.getValueSchema().validate(normalized3);
                                    field.validate(normalized3);
                                    newValue = normalized3;
                                    displayVerb = "set";
                                    String displayPath4 = field.getPath();
                                    String displayOld7 = oldValue.getDisplayString();
                                    displayPath = displayPath4;
                                    displayNew = newValue.getDisplayString();
                                    displayOld = displayOld7;
                                }
                                isSecretField = ConfigValue.INSTANCE.getSECRET_KEYS().contains(StringsKt.substringAfterLast$default(field.getPath(), '.', (String) null, 2, (Object) null));
                                if (isSecretField) {
                                    redactedNewValue2 = maskScalarSecret(newValue);
                                } else {
                                    redactedNewValue2 = newValue;
                                }
                                String path3 = field.getPath();
                                String scope3 = field.getScope();
                                if (isSecretField) {
                                    configValue = redactedNewValue2;
                                } else {
                                    configValue = null;
                                }
                                resolved.add(new Resolved(field, null, null, path3, scope3, oldValue, newValue, configValue));
                                displayNew2 = displayNew;
                                String fieldLeaf3 = StringsKt.substringAfterLast$default(field.getPath(), '.', (String) null, 2, (Object) null);
                                ReadableSummary readable4 = ConfigReadableRenderer.INSTANCE.forFieldWrite(field, RedactedConfigValue.INSTANCE.field(fieldLeaf3, oldValue), RedactedConfigValue.INSTANCE.field(fieldLeaf3, newValue));
                                readables.add(readable4);
                                String displayName6 = field.getDisplayName();
                                if (isSecretField) {
                                    displayString4 = redactedNewValue2.getDisplayString();
                                } else {
                                    displayString4 = displayNew2;
                                }
                                resolvedItems = resolvedItems2;
                                resolvedItems.add(new PendingConfigChangeItem(null, displayName6, displayPath, displayOld, displayString4, displayVerb, field.getRisk(), readable4, false, 257, null));
                            }
                        }
                    }
                    i5 = i2 + 1;
                    items2 = items;
                    actorRaw3 = actorRaw2;
                    resolvedItems3 = resolvedItems;
                    sessionId4 = sessionId3;
                    caption5 = caption4;
                    coroutine_suspended = obj;
                    anonymousClass3 = anonymousClass2;
                    length = i;
                    break;
                }
                AnonymousClass1 anonymousClass4 = anonymousClass3;
                Object obj2 = coroutine_suspended;
                ArrayList resolvedItems4 = resolvedItems3;
                String actorRaw4 = actorRaw3;
                String sessionId5 = sessionId4;
                String caption6 = caption5;
                if (skipConfirmation) {
                    outcome = new ConfirmOutcome.Approved(resolvedItems4);
                    caption2 = actorRaw4;
                    sessionId2 = sessionId5;
                    caption3 = caption6;
                    anonymousClass3 = anonymousClass4;
                } else {
                    PendingConfigChange pending = new PendingConfigChange(null, resolvedItems4, caption6, 1, null);
                    ConfigConfirmationGate configConfirmationGate = ConfigConfirmationGate.INSTANCE;
                    anonymousClass3 = anonymousClass4;
                    anonymousClass3.L$0 = caption6;
                    anonymousClass3.L$1 = actorRaw4;
                    anonymousClass3.L$2 = sessionId5;
                    anonymousClass3.L$3 = resolved;
                    anonymousClass3.L$4 = readables;
                    anonymousClass3.label = 1;
                    objRequestConfirmation = configConfirmationGate.requestConfirmation(pending, anonymousClass3);
                    if (objRequestConfirmation == obj2) {
                        return obj2;
                    }
                    actorRaw = actorRaw4;
                    sessionId = sessionId5;
                    resolved2 = resolved;
                    caption = caption6;
                    outcome = (ConfirmOutcome) objRequestConfirmation;
                    resolved = resolved2;
                    sessionId2 = sessionId;
                    caption3 = caption;
                    caption2 = actorRaw;
                }
                actor = ConfigAuditActor.INSTANCE.fromRaw(caption2);
                audit = ConfigAuditLog.INSTANCE.get();
                if (outcome instanceof ConfirmOutcome.TimedOut) {
                    now2 = System.currentTimeMillis();
                    it3 = resolved.iterator();
                    i4 = 0;
                    while (it3.hasNext()) {
                        int i6 = i4;
                        Resolved r = (Resolved) it3.next();
                        AnonymousClass1 anonymousClass5 = anonymousClass3;
                        String string = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        audit.append(new ConfigAuditEntry(string, now2, actor, sessionId2, r.getScope(), r.getRawPath(), r.getOldValue().jsonString(), r.getNewValue().jsonString(), null, ConfigAuditStatus.TIMEOUT, null, caption3, (ReadableSummary) CollectionsKt.getOrNull(readables, i6)));
                        it3 = it3;
                        i4++;
                        anonymousClass3 = anonymousClass5;
                    }
                    JSONObject $this$performWriteBatch_u24lambda_u2430 = new JSONObject();
                    $this$performWriteBatch_u24lambda_u2430.put("ok", false);
                    $this$performWriteBatch_u24lambda_u2430.put("error", "timeout");
                    $this$performWriteBatch_u24lambda_u2430.put(HelperHandoff.KEY_REASON, "Confirmation timed out after 120s.");
                    $this$performWriteBatch_u24lambda_u2430.put("user_message", "I waited but you didn't confirm the change. Tap me again if you want me to retry.");
                    return $this$performWriteBatch_u24lambda_u2430;
                }
                if (outcome instanceof ConfirmOutcome.Rejected) {
                    now = System.currentTimeMillis();
                    it2 = resolved.iterator();
                    i3 = 0;
                    while (it2.hasNext()) {
                        int i7 = i3;
                        Resolved r2 = (Resolved) it2.next();
                        Iterator it4 = it2;
                        String string2 = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        audit.append(new ConfigAuditEntry(string2, now, actor, sessionId2, r2.getScope(), r2.getRawPath(), r2.getOldValue().jsonString(), r2.getNewValue().jsonString(), Boxing.boxLong(now), ConfigAuditStatus.REJECTED, null, caption3, (ReadableSummary) CollectionsKt.getOrNull(readables, i7)));
                        it2 = it4;
                        i3++;
                    }
                    JSONObject $this$performWriteBatch_u24lambda_u2431 = new JSONObject();
                    $this$performWriteBatch_u24lambda_u2431.put("ok", false);
                    $this$performWriteBatch_u24lambda_u2431.put("error", "user_rejected");
                    $this$performWriteBatch_u24lambda_u2431.put(HelperHandoff.KEY_REASON, "User cancelled the change.");
                    $this$performWriteBatch_u24lambda_u2431.put("user_message", "Change cancelled.");
                    return $this$performWriteBatch_u24lambda_u2431;
                }
                if (outcome instanceof ConfirmOutcome.Approved) {
                    throw new NoWhenBranchMatchedException();
                }
                final ConfirmOutcome confirmOutcome = outcome;
                final ArrayList arrayList = resolved;
                final ArrayList arrayList2 = readables;
                final String str6 = sessionId2;
                final String str7 = caption3;
                Pair pairCollect = ConfigWriteWarnings.INSTANCE.collect(new Function0() { // from class: com.openminis.app.config.ConfigBridge$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ConfigBridge.performWriteBatch$lambda$38(confirmOutcome, arrayList, arrayList2, audit, actor, str6, str7);
                    }
                });
                response = (JSONObject) pairCollect.component1();
                warnings = (List) pairCollect.component2();
                if (!warnings.isEmpty()) {
                    response.put("warnings", new JSONArray((Collection) warnings));
                }
                return response;
            case 1:
                ArrayList readables2 = (ArrayList) anonymousClass3.L$4;
                resolved2 = (ArrayList) anonymousClass3.L$3;
                sessionId = (String) anonymousClass3.L$2;
                actorRaw = (String) anonymousClass3.L$1;
                caption = (String) anonymousClass3.L$0;
                ResultKt.throwOnFailure($result);
                readables = readables2;
                objRequestConfirmation = $result;
                outcome = (ConfirmOutcome) objRequestConfirmation;
                resolved = resolved2;
                sessionId2 = sessionId;
                caption3 = caption;
                caption2 = actorRaw;
                actor = ConfigAuditActor.INSTANCE.fromRaw(caption2);
                audit = ConfigAuditLog.INSTANCE.get();
                if (outcome instanceof ConfirmOutcome.TimedOut) {
                    now2 = System.currentTimeMillis();
                    it3 = resolved.iterator();
                    i4 = 0;
                    while (it3.hasNext()) {
                        int i8 = i4;
                        Resolved r3 = (Resolved) it3.next();
                        AnonymousClass1 anonymousClass6 = anonymousClass3;
                        String string3 = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                        audit.append(new ConfigAuditEntry(string3, now2, actor, sessionId2, r3.getScope(), r3.getRawPath(), r3.getOldValue().jsonString(), r3.getNewValue().jsonString(), null, ConfigAuditStatus.TIMEOUT, null, caption3, (ReadableSummary) CollectionsKt.getOrNull(readables, i8)));
                        it3 = it3;
                        i4++;
                        anonymousClass3 = anonymousClass6;
                    }
                    JSONObject $this$performWriteBatch_u24lambda_u2432 = new JSONObject();
                    $this$performWriteBatch_u24lambda_u2432.put("ok", false);
                    $this$performWriteBatch_u24lambda_u2432.put("error", "timeout");
                    $this$performWriteBatch_u24lambda_u2432.put(HelperHandoff.KEY_REASON, "Confirmation timed out after 120s.");
                    $this$performWriteBatch_u24lambda_u2432.put("user_message", "I waited but you didn't confirm the change. Tap me again if you want me to retry.");
                    return $this$performWriteBatch_u24lambda_u2432;
                }
                if (outcome instanceof ConfirmOutcome.Rejected) {
                    now = System.currentTimeMillis();
                    it2 = resolved.iterator();
                    i3 = 0;
                    while (it2.hasNext()) {
                        int i9 = i3;
                        Resolved r4 = (Resolved) it2.next();
                        Iterator it5 = it2;
                        String string4 = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                        audit.append(new ConfigAuditEntry(string4, now, actor, sessionId2, r4.getScope(), r4.getRawPath(), r4.getOldValue().jsonString(), r4.getNewValue().jsonString(), Boxing.boxLong(now), ConfigAuditStatus.REJECTED, null, caption3, (ReadableSummary) CollectionsKt.getOrNull(readables, i9)));
                        it2 = it5;
                        i3++;
                    }
                    JSONObject $this$performWriteBatch_u24lambda_u2433 = new JSONObject();
                    $this$performWriteBatch_u24lambda_u2433.put("ok", false);
                    $this$performWriteBatch_u24lambda_u2433.put("error", "user_rejected");
                    $this$performWriteBatch_u24lambda_u2433.put(HelperHandoff.KEY_REASON, "User cancelled the change.");
                    $this$performWriteBatch_u24lambda_u2433.put("user_message", "Change cancelled.");
                    return $this$performWriteBatch_u24lambda_u2433;
                }
                if (outcome instanceof ConfirmOutcome.Approved) {
                    throw new NoWhenBranchMatchedException();
                }
                final ConfirmOutcome confirmOutcome2 = outcome;
                final ArrayList arrayList3 = resolved;
                final ArrayList arrayList4 = readables;
                final String str8 = sessionId2;
                final String str9 = caption3;
                Pair pairCollect2 = ConfigWriteWarnings.INSTANCE.collect(new Function0() { // from class: com.openminis.app.config.ConfigBridge$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ConfigBridge.performWriteBatch$lambda$38(confirmOutcome2, arrayList3, arrayList4, audit, actor, str8, str9);
                    }
                });
                response = (JSONObject) pairCollect2.component1();
                warnings = (List) pairCollect2.component2();
                if (!warnings.isEmpty()) {
                    response.put("warnings", new JSONArray((Collection) warnings));
                }
                return response;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 12541. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static final org.json.JSONObject performWriteBatch$lambda$38(com.openminis.app.config.confirm.ConfirmOutcome r42, java.util.ArrayList r43, java.util.ArrayList r44, com.openminis.app.config.audit.ConfigAuditLog r45, com.openminis.app.config.audit.ConfigAuditActor r46, java.lang.String r47, java.lang.String r48) {
        /*
            Method dump skipped, instruction units count: 1254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.config.ConfigBridge.performWriteBatch$lambda$38(com.openminis.app.config.confirm.ConfirmOutcome, java.util.ArrayList, java.util.ArrayList, com.openminis.app.config.audit.ConfigAuditLog, com.openminis.app.config.audit.ConfigAuditActor, java.lang.String, java.lang.String):org.json.JSONObject");
    }

    /* JADX INFO: compiled from: ConfigBridge.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001BQ\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\t\u0010#\u001a\u00020\fHÆ\u0003J\t\u0010$\u001a\u00020\fHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\fHÆ\u0003Ja\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\tHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001b¨\u0006-"}, d2 = {"Lcom/openminis/app/config/ConfigBridge$Resolved;", "", "field", "Lcom/openminis/app/config/ConfigField;", "collection", "Lcom/openminis/app/config/ConfigCollection;", "collectionVerb", "Lcom/openminis/app/config/ConfigBridge$CollectionVerb;", "rawPath", "", "scope", "oldValue", "Lcom/openminis/app/config/ConfigValue;", "newValue", "auditNewValue", "<init>", "(Lcom/openminis/app/config/ConfigField;Lcom/openminis/app/config/ConfigCollection;Lcom/openminis/app/config/ConfigBridge$CollectionVerb;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/config/ConfigValue;Lcom/openminis/app/config/ConfigValue;Lcom/openminis/app/config/ConfigValue;)V", "getField", "()Lcom/openminis/app/config/ConfigField;", "getCollection", "()Lcom/openminis/app/config/ConfigCollection;", "getCollectionVerb", "()Lcom/openminis/app/config/ConfigBridge$CollectionVerb;", "getRawPath", "()Ljava/lang/String;", "getScope", "getOldValue", "()Lcom/openminis/app/config/ConfigValue;", "getNewValue", "getAuditNewValue", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class Resolved {
        private final ConfigValue auditNewValue;
        private final ConfigCollection collection;
        private final CollectionVerb collectionVerb;
        private final ConfigField field;
        private final ConfigValue newValue;
        private final ConfigValue oldValue;
        private final String rawPath;
        private final String scope;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ConfigField getField() {
            return this.field;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ConfigCollection getCollection() {
            return this.collection;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final CollectionVerb getCollectionVerb() {
            return this.collectionVerb;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getRawPath() {
            return this.rawPath;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getScope() {
            return this.scope;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final ConfigValue getOldValue() {
            return this.oldValue;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final ConfigValue getNewValue() {
            return this.newValue;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final ConfigValue getAuditNewValue() {
            return this.auditNewValue;
        }

        public final Resolved copy(ConfigField field, ConfigCollection collection, CollectionVerb collectionVerb, String rawPath, String scope, ConfigValue oldValue, ConfigValue newValue, ConfigValue auditNewValue) {
            Intrinsics.checkNotNullParameter(rawPath, "rawPath");
            Intrinsics.checkNotNullParameter(scope, "scope");
            Intrinsics.checkNotNullParameter(oldValue, "oldValue");
            Intrinsics.checkNotNullParameter(newValue, "newValue");
            return new Resolved(field, collection, collectionVerb, rawPath, scope, oldValue, newValue, auditNewValue);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Resolved)) {
                return false;
            }
            Resolved resolved = (Resolved) other;
            return Intrinsics.areEqual(this.field, resolved.field) && Intrinsics.areEqual(this.collection, resolved.collection) && this.collectionVerb == resolved.collectionVerb && Intrinsics.areEqual(this.rawPath, resolved.rawPath) && Intrinsics.areEqual(this.scope, resolved.scope) && Intrinsics.areEqual(this.oldValue, resolved.oldValue) && Intrinsics.areEqual(this.newValue, resolved.newValue) && Intrinsics.areEqual(this.auditNewValue, resolved.auditNewValue);
        }

        public int hashCode() {
            return ((((((((((((((this.field == null ? 0 : this.field.hashCode()) * 31) + (this.collection == null ? 0 : this.collection.hashCode())) * 31) + (this.collectionVerb == null ? 0 : this.collectionVerb.hashCode())) * 31) + this.rawPath.hashCode()) * 31) + this.scope.hashCode()) * 31) + this.oldValue.hashCode()) * 31) + this.newValue.hashCode()) * 31) + (this.auditNewValue != null ? this.auditNewValue.hashCode() : 0);
        }

        public String toString() {
            return "Resolved(field=" + this.field + ", collection=" + this.collection + ", collectionVerb=" + this.collectionVerb + ", rawPath=" + this.rawPath + ", scope=" + this.scope + ", oldValue=" + this.oldValue + ", newValue=" + this.newValue + ", auditNewValue=" + this.auditNewValue + ")";
        }

        public Resolved(ConfigField field, ConfigCollection collection, CollectionVerb collectionVerb, String rawPath, String scope, ConfigValue oldValue, ConfigValue newValue, ConfigValue auditNewValue) {
            Intrinsics.checkNotNullParameter(rawPath, "rawPath");
            Intrinsics.checkNotNullParameter(scope, "scope");
            Intrinsics.checkNotNullParameter(oldValue, "oldValue");
            Intrinsics.checkNotNullParameter(newValue, "newValue");
            this.field = field;
            this.collection = collection;
            this.collectionVerb = collectionVerb;
            this.rawPath = rawPath;
            this.scope = scope;
            this.oldValue = oldValue;
            this.newValue = newValue;
            this.auditNewValue = auditNewValue;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Resolved(ConfigField configField, ConfigCollection configCollection, CollectionVerb collectionVerb, String str, String str2, ConfigValue configValue, ConfigValue configValue2, ConfigValue configValue3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            ConfigValue configValue4;
            if ((i & 128) == 0) {
                configValue4 = configValue3;
            } else {
                configValue4 = null;
            }
            this(configField, configCollection, collectionVerb, str, str2, configValue, configValue2, configValue4);
        }

        public final ConfigField getField() {
            return this.field;
        }

        public final ConfigCollection getCollection() {
            return this.collection;
        }

        public final CollectionVerb getCollectionVerb() {
            return this.collectionVerb;
        }

        public final String getRawPath() {
            return this.rawPath;
        }

        public final String getScope() {
            return this.scope;
        }

        public final ConfigValue getOldValue() {
            return this.oldValue;
        }

        public final ConfigValue getNewValue() {
            return this.newValue;
        }

        public final ConfigValue getAuditNewValue() {
            return this.auditNewValue;
        }
    }

    /* JADX INFO: compiled from: ConfigBridge.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/config/ConfigBridge$CollectionVerb;", "", "<init>", "(Ljava/lang/String;I)V", "APPEND", "REMOVE", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private enum CollectionVerb {
        APPEND,
        REMOVE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<CollectionVerb> getEntries() {
            return $ENTRIES;
        }
    }

    private final ConfigValue maskScalarSecret(ConfigValue v) {
        if (!(v instanceof ConfigValue.Str)) {
            return v;
        }
        if (StringsKt.startsWith$default(((ConfigValue.Str) v).getValue(), "$$", false, 2, (Object) null)) {
            return v;
        }
        return ((ConfigValue.Str) v).getValue().length() == 0 ? v : new ConfigValue.Str("••• (hidden)");
    }

    private final ConfigValue augmentWithEntryId(ConfigValue payload, String entryId) {
        LinkedHashMap baseMap;
        Map<String, ConfigValue> value;
        ConfigValue.Obj obj = payload instanceof ConfigValue.Obj ? (ConfigValue.Obj) payload : null;
        if (obj == null || (value = obj.getValue()) == null || (baseMap = MapsKt.toMutableMap(value)) == null) {
            baseMap = new LinkedHashMap();
        }
        baseMap.put("entry_id", new ConfigValue.Str(entryId));
        return new ConfigValue.Obj(baseMap);
    }

    private final ConfigValue snapshotCollectionChild(ConfigCollection coll, String childId) {
        ConfigValue v;
        LinkedHashMap out = new LinkedHashMap();
        out.put("entry_id", new ConfigValue.Str(childId));
        for (ConfigField field : coll.fields(childId)) {
            String leaf = StringsKt.substringAfterLast(field.getPath(), '.', field.getPath());
            try {
                v = field.read();
            } catch (Throwable th) {
                v = ConfigValue.Null.INSTANCE;
            }
            out.put(leaf, v);
        }
        return new ConfigValue.Obj(out);
    }

    public final JSONObject auditList(int limit, String scope) throws JSONException {
        if (!MinisConfigPermissionStore.INSTANCE.isEnabled()) {
            return disabledErrorEnvelope();
        }
        List<ConfigAuditEntry> listRecent = ConfigAuditLog.INSTANCE.get().recent(limit, scope);
        ConfigAuditLog.Usage usage = ConfigAuditLog.INSTANCE.get().usage();
        JSONObject $this$auditList_u24lambda_u2441 = new JSONObject();
        $this$auditList_u24lambda_u2441.put("ok", true);
        $this$auditList_u24lambda_u2441.put("count", listRecent.size());
        $this$auditList_u24lambda_u2441.put("capacity", usage.getCapacity());
        $this$auditList_u24lambda_u2441.put("total_used", usage.getCount());
        JSONArray arr = new JSONArray();
        for (ConfigAuditEntry e : listRecent) {
            arr.put(INSTANCE.auditEntryDict(e));
        }
        Unit unit = Unit.INSTANCE;
        $this$auditList_u24lambda_u2441.put("entries", arr);
        return $this$auditList_u24lambda_u2441;
    }

    public final JSONObject auditGet(String id) throws JSONException {
        Intrinsics.checkNotNullParameter(id, "id");
        if (!MinisConfigPermissionStore.INSTANCE.isEnabled()) {
            return disabledErrorEnvelope();
        }
        ConfigAuditEntry e = ConfigAuditLog.INSTANCE.get().get(id);
        if (e == null) {
            JSONObject $this$auditGet_u24lambda_u2442 = new JSONObject();
            $this$auditGet_u24lambda_u2442.put("ok", false);
            $this$auditGet_u24lambda_u2442.put("error", "not_found");
            $this$auditGet_u24lambda_u2442.put(HelperHandoff.KEY_REASON, "No audit entry with id '" + id + "'.");
            return $this$auditGet_u24lambda_u2442;
        }
        JSONObject $this$auditGet_u24lambda_u2443 = new JSONObject();
        $this$auditGet_u24lambda_u2443.put("ok", true);
        $this$auditGet_u24lambda_u2443.put("entry", INSTANCE.auditEntryDict(e));
        return $this$auditGet_u24lambda_u2443;
    }

    private final JSONObject auditEntryDict(ConfigAuditEntry e) throws JSONException {
        JSONObject $this$auditEntryDict_u24lambda_u2444 = new JSONObject();
        $this$auditEntryDict_u24lambda_u2444.put("id", e.getId());
        $this$auditEntryDict_u24lambda_u2444.put(MainScreenWatch.KEY_AT, isoFormatter.format(new Date(e.getAt())));
        $this$auditEntryDict_u24lambda_u2444.put("actor", e.getActor().getRaw());
        $this$auditEntryDict_u24lambda_u2444.put("scope", e.getScope());
        $this$auditEntryDict_u24lambda_u2444.put("key", e.getKey());
        $this$auditEntryDict_u24lambda_u2444.put("old", e.getOldValueJSON());
        $this$auditEntryDict_u24lambda_u2444.put("new", e.getNewValueJSON());
        $this$auditEntryDict_u24lambda_u2444.put(NotificationCompat.CATEGORY_STATUS, e.getStatus().getRaw());
        if (e.getSessionId() != null) {
            $this$auditEntryDict_u24lambda_u2444.put("session_id", e.getSessionId());
        }
        if (e.getConfirmedAt() != null) {
            $this$auditEntryDict_u24lambda_u2444.put("confirmed_at", isoFormatter.format(new Date(e.getConfirmedAt().longValue())));
        }
        if (e.getRevertOf() != null) {
            $this$auditEntryDict_u24lambda_u2444.put("revert_of", e.getRevertOf());
        }
        String caption = e.getCaption();
        if (!(caption == null || caption.length() == 0)) {
            $this$auditEntryDict_u24lambda_u2444.put("caption", e.getCaption());
        }
        return $this$auditEntryDict_u24lambda_u2444;
    }

    public final JSONObject auditRevert(String id, String actorRaw, String sessionId, boolean skipConfirmation) throws JSONException {
        Map<String, ConfigValue> value;
        JSONArray jSONArrayPut;
        JSONArray items;
        String entryId;
        Map<String, ConfigValue> value2;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(actorRaw, "actorRaw");
        if (!MinisConfigPermissionStore.INSTANCE.isEnabled()) {
            return disabledErrorEnvelope();
        }
        ConfigAuditEntry entry = ConfigAuditLog.INSTANCE.get().get(id);
        if (entry == null) {
            JSONObject $this$auditRevert_u24lambda_u2445 = new JSONObject();
            $this$auditRevert_u24lambda_u2445.put("ok", false);
            $this$auditRevert_u24lambda_u2445.put("error", "not_found");
            $this$auditRevert_u24lambda_u2445.put(HelperHandoff.KEY_REASON, "No audit entry with id '" + id + "'.");
            return $this$auditRevert_u24lambda_u2445;
        }
        if (entry.getStatus() != ConfigAuditStatus.APPLIED) {
            JSONObject $this$auditRevert_u24lambda_u2446 = new JSONObject();
            $this$auditRevert_u24lambda_u2446.put("ok", false);
            $this$auditRevert_u24lambda_u2446.put("error", "not_revertable");
            $this$auditRevert_u24lambda_u2446.put(HelperHandoff.KEY_REASON, "Entry is " + entry.getStatus().getRaw() + "; only applied entries can be reverted.");
            return $this$auditRevert_u24lambda_u2446;
        }
        if (StringsKt.endsWith$default(entry.getKey(), ".append", false, 2, (Object) null) || StringsKt.endsWith$default(entry.getKey(), ".remove", false, 2, (Object) null)) {
            String basePath = StringsKt.substringBeforeLast$default(entry.getKey(), '.', (String) null, 2, (Object) null);
            ConfigCollection coll = ConfigRegistry.INSTANCE.get().collection(basePath);
            if (coll == null) {
                JSONObject $this$auditRevert_u24lambda_u2447 = new JSONObject();
                $this$auditRevert_u24lambda_u2447.put("ok", false);
                $this$auditRevert_u24lambda_u2447.put("error", "not_revertable");
                $this$auditRevert_u24lambda_u2447.put(HelperHandoff.KEY_REASON, "Collection '" + basePath + "' no longer registered.");
                return $this$auditRevert_u24lambda_u2447;
            }
            if (StringsKt.endsWith$default(entry.getKey(), ".append", false, 2, (Object) null)) {
                ConfigValue configValueDecode = ConfigValue.INSTANCE.decode(entry.getNewValueJSON());
                ConfigValue.Obj newVal = configValueDecode instanceof ConfigValue.Obj ? (ConfigValue.Obj) configValueDecode : null;
                ConfigValue configValue = (newVal == null || (value2 = newVal.getValue()) == null) ? null : value2.get("entry_id");
                ConfigValue.Str str = configValue instanceof ConfigValue.Str ? (ConfigValue.Str) configValue : null;
                if (str == null || (entryId = str.getValue()) == null) {
                    JSONObject $this$auditRevert_u24lambda_u2448 = new JSONObject();
                    $this$auditRevert_u24lambda_u2448.put("ok", false);
                    $this$auditRevert_u24lambda_u2448.put("error", "not_revertable");
                    $this$auditRevert_u24lambda_u2448.put(HelperHandoff.KEY_REASON, "Audit entry missing entry_id; cannot reverse the add.");
                    return $this$auditRevert_u24lambda_u2448;
                }
                JSONArray jSONArray = new JSONArray();
                JSONObject $this$auditRevert_u24lambda_u2449 = new JSONObject();
                $this$auditRevert_u24lambda_u2449.put("path", coll.getBasePath() + ".remove");
                $this$auditRevert_u24lambda_u2449.put("value_json", new ConfigValue.Str(entryId).jsonString());
                jSONArrayPut = jSONArray.put($this$auditRevert_u24lambda_u2449);
            } else {
                ConfigValue configValueDecode2 = ConfigValue.INSTANCE.decode(entry.getOldValueJSON());
                ConfigValue.Obj obj = configValueDecode2 instanceof ConfigValue.Obj ? (ConfigValue.Obj) configValueDecode2 : null;
                if (obj == null || (value = obj.getValue()) == null) {
                    JSONObject $this$auditRevert_u24lambda_u2450 = new JSONObject();
                    $this$auditRevert_u24lambda_u2450.put("ok", false);
                    $this$auditRevert_u24lambda_u2450.put("error", "not_revertable");
                    $this$auditRevert_u24lambda_u2450.put(HelperHandoff.KEY_REASON, "Audit entry missing old-value snapshot; cannot reverse the remove.");
                    return $this$auditRevert_u24lambda_u2450;
                }
                LinkedHashMap replay = new LinkedHashMap();
                ConfigValue it = value.get("providerInstanceId");
                if (it != null) {
                    replay.put("instance_id", it);
                }
                ConfigValue it2 = value.get("modelId");
                if (it2 != null) {
                    replay.put("model_id", it2);
                }
                ConfigValue it3 = value.get("displayName");
                if (it3 != null) {
                    replay.put("display_name", it3);
                }
                JSONArray jSONArray2 = new JSONArray();
                JSONObject $this$auditRevert_u24lambda_u2454 = new JSONObject();
                $this$auditRevert_u24lambda_u2454.put("path", coll.getBasePath() + ".append");
                $this$auditRevert_u24lambda_u2454.put("value_json", new ConfigValue.Obj(replay).jsonString());
                jSONArrayPut = jSONArray2.put($this$auditRevert_u24lambda_u2454);
            }
            Intrinsics.checkNotNull(jSONArrayPut);
            items = jSONArrayPut;
        } else {
            ConfigField field = ConfigRegistry.INSTANCE.get().resolveField(entry.getKey());
            if (field == null || !field.getRevertable()) {
                JSONObject $this$auditRevert_u24lambda_u2455 = new JSONObject();
                $this$auditRevert_u24lambda_u2455.put("ok", false);
                $this$auditRevert_u24lambda_u2455.put("error", "not_revertable");
                $this$auditRevert_u24lambda_u2455.put(HelperHandoff.KEY_REASON, "Field '" + entry.getKey() + "' no longer registered, or doesn't support revert.");
                return $this$auditRevert_u24lambda_u2455;
            }
            JSONArray jSONArray3 = new JSONArray();
            JSONObject $this$auditRevert_u24lambda_u2456 = new JSONObject();
            $this$auditRevert_u24lambda_u2456.put("path", entry.getKey());
            $this$auditRevert_u24lambda_u2456.put("value_json", entry.getOldValueJSON());
            JSONArray jSONArrayPut2 = jSONArray3.put($this$auditRevert_u24lambda_u2456);
            Intrinsics.checkNotNull(jSONArrayPut2);
            items = jSONArrayPut2;
        }
        JSONObject res = (JSONObject) BuildersKt__BuildersKt.runBlocking$default(null, new ConfigBridge$auditRevert$res$1(items, entry, actorRaw, sessionId, skipConfirmation, null), 1, null);
        if (res.optBoolean("ok", false)) {
            ConfigAuditLog.INSTANCE.get().markReverted(entry.getId());
        }
        return res;
    }
}
