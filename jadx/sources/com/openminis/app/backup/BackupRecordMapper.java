package com.openminis.app.backup;

import androidx.autofill.HintConstants;
import androidx.exifinterface.media.ExifInterface;
import com.google.common.net.HttpHeaders;
import com.mibot.cap.phone.shell.ShellService;
import com.mibot.core.uistate.InterfacesKt;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.db.CompactMarkerEntity;
import com.openminis.app.data.db.FolderEntity;
import com.openminis.app.data.db.MessageEntity;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: BackupRecordMapper.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001&B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\fJ\u001e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000b2\u0006\u0010\u0012\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0011J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u000eJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u000eJ\u0012\u0010\u0019\u001a\u00020\u000e*\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u001bJ\u0014\u0010\u001c\u001a\u0004\u0018\u00010\u001b*\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u001bJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001e*\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u001b¢\u0006\u0002\u0010\u001fJ\u0019\u0010 \u001a\u0004\u0018\u00010\u0005*\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u001b¢\u0006\u0002\u0010!J\u0019\u0010\"\u001a\u0004\u0018\u00010\u0007*\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u001b¢\u0006\u0002\u0010#R\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001b0%X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/openminis/app/backup/BackupRecordMapper;", "", "<init>", "()V", "incomingWins", "", "existingUpdatedAt", "", "incomingUpdatedAt", "(Ljava/lang/Long;J)Z", "session", "Lcom/openminis/app/backup/BackupRecordMapper$Decoded;", "Lcom/openminis/app/data/db/ChatSessionEntity;", "payload", "Lkotlinx/serialization/json/JsonObject;", "existing", "folder", "Lcom/openminis/app/data/db/FolderEntity;", "f", "message", "Lcom/openminis/app/data/db/MessageEntity;", "m", "compactMarker", "Lcom/openminis/app/data/db/CompactMarkerEntity;", "c", "unwrapNested", "key", "", "str", "int", "", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Integer;", "bool", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Boolean;", "millis", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Long;", "ISO_PATTERNS", "", "Decoded", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BackupRecordMapper {
    public static final BackupRecordMapper INSTANCE = new BackupRecordMapper();
    private static final List<String> ISO_PATTERNS = CollectionsKt.listOf((Object[]) new String[]{"yyyy-MM-dd'T'HH:mm:ss'Z'", "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", "yyyy-MM-dd'T'HH:mm:ssXXX", "yyyy-MM-dd'T'HH:mm:ss.SSSXXX"});
    public static final int $stable = 8;

    private BackupRecordMapper() {
    }

    public final boolean incomingWins(Long existingUpdatedAt, long incomingUpdatedAt) {
        return existingUpdatedAt == null || incomingUpdatedAt > existingUpdatedAt.longValue();
    }

    /* JADX INFO: compiled from: BackupRecordMapper.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0003\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0003\b\t\n¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/backup/BackupRecordMapper$Decoded;", ExifInterface.GPS_DIRECTION_TRUE, "", "<init>", "()V", "Unreadable", "Stale", "Apply", "Lcom/openminis/app/backup/BackupRecordMapper$Decoded$Apply;", "Lcom/openminis/app/backup/BackupRecordMapper$Decoded$Stale;", "Lcom/openminis/app/backup/BackupRecordMapper$Decoded$Unreadable;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Decoded<T> {
        public static final int $stable = 0;

        public /* synthetic */ Decoded(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Decoded() {
        }

        /* JADX INFO: compiled from: BackupRecordMapper.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/openminis/app/backup/BackupRecordMapper$Decoded$Unreadable;", "Lcom/openminis/app/backup/BackupRecordMapper$Decoded;", "", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Unreadable extends Decoded {
            public static final int $stable = 0;
            public static final Unreadable INSTANCE = new Unreadable();

            private Unreadable() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: BackupRecordMapper.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\t\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/backup/BackupRecordMapper$Decoded$Stale;", "Lcom/openminis/app/backup/BackupRecordMapper$Decoded;", "", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Stale extends Decoded {
            public static final int $stable = 0;
            private final String id;

            public static /* synthetic */ Stale copy$default(Stale stale, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = stale.id;
                }
                return stale.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
            }

            public final Stale copy(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                return new Stale(id);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Stale) && Intrinsics.areEqual(this.id, ((Stale) other).id);
            }

            public int hashCode() {
                return this.id.hashCode();
            }

            public String toString() {
                return "Stale(id=" + this.id + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Stale(String id) {
                super(null);
                Intrinsics.checkNotNullParameter(id, "id");
                this.id = id;
            }

            public final String getId() {
                return this.id;
            }
        }

        /* JADX INFO: compiled from: BackupRecordMapper.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0004HÆ\u0003J\u000e\u0010\u0011\u001a\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J2\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00028\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0005\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/backup/BackupRecordMapper$Decoded$Apply;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/openminis/app/backup/BackupRecordMapper$Decoded;", "id", "", "entity", "isNew", "", "<init>", "(Ljava/lang/String;Ljava/lang/Object;Z)V", "getId", "()Ljava/lang/String;", "getEntity", "()Ljava/lang/Object;", "Ljava/lang/Object;", "()Z", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Object;Z)Lcom/openminis/app/backup/BackupRecordMapper$Decoded$Apply;", "equals", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Apply<T> extends Decoded<T> {
            public static final int $stable = 0;
            private final T entity;
            private final String id;
            private final boolean isNew;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Apply copy$default(Apply apply, String str, Object obj, boolean z, int i, Object obj2) {
                if ((i & 1) != 0) {
                    str = apply.id;
                }
                if ((i & 2) != 0) {
                    obj = apply.entity;
                }
                if ((i & 4) != 0) {
                    z = apply.isNew;
                }
                return apply.copy(str, obj, z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
            }

            public final T component2() {
                return this.entity;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final boolean getIsNew() {
                return this.isNew;
            }

            public final Apply<T> copy(String id, T entity, boolean isNew) {
                Intrinsics.checkNotNullParameter(id, "id");
                return new Apply<>(id, entity, isNew);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Apply)) {
                    return false;
                }
                Apply apply = (Apply) other;
                return Intrinsics.areEqual(this.id, apply.id) && Intrinsics.areEqual(this.entity, apply.entity) && this.isNew == apply.isNew;
            }

            public int hashCode() {
                return (((this.id.hashCode() * 31) + (this.entity == null ? 0 : this.entity.hashCode())) * 31) + Boolean.hashCode(this.isNew);
            }

            public String toString() {
                return "Apply(id=" + this.id + ", entity=" + this.entity + ", isNew=" + this.isNew + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Apply(String id, T t, boolean isNew) {
                super(null);
                Intrinsics.checkNotNullParameter(id, "id");
                this.id = id;
                this.entity = t;
                this.isNew = isNew;
            }

            public final T getEntity() {
                return this.entity;
            }

            public final String getId() {
                return this.id;
            }

            public final boolean isNew() {
                return this.isNew;
            }
        }
    }

    public final Decoded<ChatSessionEntity> session(JsonObject payload, ChatSessionEntity existing) {
        String str;
        Intrinsics.checkNotNullParameter(payload, "payload");
        JsonObject jsonObjectUnwrapNested = unwrapNested(payload, "session");
        String str2 = str(jsonObjectUnwrapNested, "id");
        if (str2 == null) {
            return Decoded.Unreadable.INSTANCE;
        }
        Long lMillis = millis(jsonObjectUnwrapNested, "updatedAt");
        long jLongValue = lMillis != null ? lMillis.longValue() : 0L;
        if (!incomingWins(existing != null ? Long.valueOf(existing.getUpdatedAt()) : null, jLongValue)) {
            return new Decoded.Stale(str2);
        }
        String str3 = str(jsonObjectUnwrapNested, ChatSearchUnits.TITLE);
        String str4 = str(jsonObjectUnwrapNested, "modelId");
        if (str4 == null) {
            String modelId = existing != null ? existing.getModelId() : null;
            if (modelId == null) {
                modelId = "";
            }
            str = modelId;
        } else {
            str = str4;
        }
        Long lMillis2 = millis(jsonObjectUnwrapNested, "createdAt");
        long jLongValue2 = lMillis2 != null ? lMillis2.longValue() : jLongValue;
        String str5 = str(jsonObjectUnwrapNested, "category");
        String str6 = str(jsonObjectUnwrapNested, "lastMessage");
        String str7 = str(jsonObjectUnwrapNested, "modelBinding");
        String str8 = str(jsonObjectUnwrapNested, "source");
        int i = !Intrinsics.areEqual((Object) bool(jsonObjectUnwrapNested, "memoryEnabled"), (Object) false) ? 1 : 0;
        Long lMillis3 = millis(jsonObjectUnwrapNested, "pinnedAt");
        Integer numM9489int = m9489int(jsonObjectUnwrapNested, "editCount");
        return new Decoded.Apply(str2, new ChatSessionEntity(str2, str3, str, jLongValue2, jLongValue, str5, str6, str7, str8, i, lMillis3, numM9489int != null ? numM9489int.intValue() : 0, str(jsonObjectUnwrapNested, "thinkingOverride"), str(jsonObjectUnwrapNested, "folderId"), str(jsonObjectUnwrapNested, "parentSessionId"), str(jsonObjectUnwrapNested, "parentToolUseId")), existing == null);
    }

    public final Decoded<FolderEntity> folder(JsonObject f, FolderEntity existing) {
        Intrinsics.checkNotNullParameter(f, "f");
        String id = str(f, "id");
        if (id == null) {
            return Decoded.Unreadable.INSTANCE;
        }
        Long lMillis = millis(f, "updatedAt");
        long incomingUpdated = lMillis != null ? lMillis.longValue() : 0L;
        if (!incomingWins(existing != null ? Long.valueOf(existing.getUpdatedAt()) : null, incomingUpdated)) {
            return new Decoded.Stale(id);
        }
        String str = str(f, HintConstants.AUTOFILL_HINT_NAME);
        if (str == null) {
            str = "";
        }
        String str2 = str;
        String str3 = str(f, "icon");
        String str4 = str(f, "color");
        String str5 = str(f, HttpHeaders.ReferrerPolicyValues.ORIGIN);
        if (str5 == null) {
            str5 = FolderEntity.ORIGIN_MANUAL;
        }
        String str6 = str5;
        Integer numM9489int = m9489int(f, "sortIndex");
        int iIntValue = numM9489int != null ? numM9489int.intValue() : 0;
        Long lMillis2 = millis(f, "pinnedAt");
        String str7 = str(f, "description");
        if (str7 == null) {
            str7 = str(f, "desc");
        }
        String str8 = str7;
        Long lMillis3 = millis(f, "createdAt");
        return new Decoded.Apply(id, new FolderEntity(id, str2, str3, str4, str6, iIntValue, lMillis2, str8, lMillis3 != null ? lMillis3.longValue() : incomingUpdated, incomingUpdated), existing == null);
    }

    public final MessageEntity message(JsonObject m) {
        String sessionId;
        String string;
        Intrinsics.checkNotNullParameter(m, "m");
        String id = str(m, "id");
        String string2 = null;
        if (id == null || (sessionId = str(m, "sessionId")) == null) {
            return null;
        }
        Long lMillis = millis(m, "createdAt");
        long createdAt = lMillis != null ? lMillis.longValue() : 0L;
        String str = str(m, InterfacesKt.DESCRIBED_ROLE);
        if (str == null) {
            str = "user";
        }
        String str2 = str;
        JsonElement jsonElement = (JsonElement) m.get("parts");
        if (jsonElement == null || (string = jsonElement.toString()) == null) {
            string = "[]";
        }
        String str3 = string;
        JsonElement it = (JsonElement) m.get("tokenUsage");
        if (it != null) {
            if (Intrinsics.areEqual(it.toString(), AbstractJsonLexerKt.NULL)) {
                it = null;
            }
            if (it != null) {
                string2 = it.toString();
            }
        }
        String str4 = string2;
        Integer numM9489int = m9489int(m, "sortOrder");
        int iIntValue = numM9489int != null ? numM9489int.intValue() : 0;
        String str5 = str(m, "reasoningContent");
        Integer numM9489int2 = m9489int(m, "streamInterruptCount");
        return new MessageEntity(id, sessionId, str2, str3, createdAt, str4, iIntValue, str5, numM9489int2 != null ? numM9489int2.intValue() : 0, Long.valueOf(createdAt), null, str(m, "modelId"), str(m, "modelDisplayName"), str(m, "providerType"), str(m, "providerInstanceId"));
    }

    public final CompactMarkerEntity compactMarker(JsonObject c) {
        String sessionId;
        Intrinsics.checkNotNullParameter(c, "c");
        String id = str(c, "id");
        if (id == null || (sessionId = str(c, "sessionId")) == null) {
            return null;
        }
        String str = str(c, ShellService.KEY_COPY_SUMMARY);
        if (str == null) {
            str = "";
        }
        String str2 = str;
        Integer numM9489int = m9489int(c, "firstKeptSortOrder");
        int iIntValue = numM9489int != null ? numM9489int.intValue() : 0;
        Integer numM9489int2 = m9489int(c, "compactedCount");
        int iIntValue2 = numM9489int2 != null ? numM9489int2.intValue() : 0;
        Long lMillis = millis(c, "createdAt");
        long jLongValue = lMillis != null ? lMillis.longValue() : 0L;
        Integer numM9489int3 = m9489int(c, "uiBoundarySortOrder");
        String str3 = str(c, "boundaryMessageId");
        String str4 = str(c, "firstKeptMessageId");
        String str5 = str(c, "lastCompactedMessageId");
        Integer numM9489int4 = m9489int(c, "version");
        return new CompactMarkerEntity(id, sessionId, str2, iIntValue, iIntValue2, jLongValue, numM9489int3, str3, str4, str5, numM9489int4 != null ? numM9489int4.intValue() : 1);
    }

    public final JsonObject unwrapNested(JsonObject $this$unwrapNested, String key) {
        Intrinsics.checkNotNullParameter($this$unwrapNested, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = $this$unwrapNested.get((Object) key);
        JsonObject inner = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (inner == null) {
            return $this$unwrapNested;
        }
        JsonObject $this$filterKeys$iv = $this$unwrapNested;
        LinkedHashMap result$iv = new LinkedHashMap();
        for (Map.Entry<String, JsonElement> entry : $this$filterKeys$iv.entrySet()) {
            String it = entry.getKey();
            if (!Intrinsics.areEqual(it, key)) {
                result$iv.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap $this$filterKeys$iv2 = result$iv;
        return new JsonObject(MapsKt.plus($this$filterKeys$iv2, inner));
    }

    public final String str(JsonObject $this$str, String key) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter($this$str, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        JsonElement $this$str_u24lambda_u243 = (JsonElement) $this$str.get((Object) key);
        if ($this$str_u24lambda_u243 == null) {
            return null;
        }
        if (Intrinsics.areEqual($this$str_u24lambda_u243.toString(), AbstractJsonLexerKt.NULL)) {
            $this$str_u24lambda_u243 = null;
        }
        if ($this$str_u24lambda_u243 == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(JsonElementKt.getJsonPrimitive($this$str_u24lambda_u243).getContent());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    /* JADX INFO: renamed from: int, reason: not valid java name */
    public final Integer m9489int(JsonObject $this$int, String key) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter($this$int, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        JsonElement $this$int_u24lambda_u244 = (JsonElement) $this$int.get((Object) key);
        if ($this$int_u24lambda_u244 == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf(Integer.parseInt(JsonElementKt.getJsonPrimitive($this$int_u24lambda_u244).getContent())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (Integer) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    public final Boolean bool(JsonObject $this$bool, String key) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter($this$bool, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        JsonElement $this$bool_u24lambda_u245 = (JsonElement) $this$bool.get((Object) key);
        if ($this$bool_u24lambda_u245 == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(StringsKt.toBooleanStrict(JsonElementKt.getJsonPrimitive($this$bool_u24lambda_u245).getContent())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (Boolean) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    public final Long millis(JsonObject $this$millis, String key) {
        Intrinsics.checkNotNullParameter($this$millis, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        String raw = str($this$millis, key);
        Long lValueOf = null;
        if (raw == null) {
            return null;
        }
        Long longOrNull = StringsKt.toLongOrNull(raw);
        if (longOrNull != null) {
            long it = longOrNull.longValue();
            return Long.valueOf(it);
        }
        for (String pattern : ISO_PATTERNS) {
            try {
                Result.Companion companion = Result.INSTANCE;
                SimpleDateFormat f = new SimpleDateFormat(pattern, Locale.US);
                f.setTimeZone(TimeZone.getTimeZone("UTC"));
                Date date = f.parse(raw);
                if (date != null) {
                    lValueOf = Long.valueOf(date.getTime());
                }
                return lValueOf;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        }
        return lValueOf;
    }
}
