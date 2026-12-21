package com.openminis.app.quota;

import com.mibot.core.shell.HelperHandoff;
import java.lang.annotation.Annotation;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.LinkedHashSetSerializer;
import kotlinx.serialization.internal.ObjectSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: QuotaModels.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\b\u0018\u0000 B2\u00020\u0001:\u0006=>?@ABBc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012Bq\b\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0011\u0010\u0017J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010-\u001a\u00020\u000eHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0010HÆ\u0003Jg\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u00020\u0014HÖ\u0001J\t\u00104\u001a\u00020\tHÖ\u0001J%\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u00002\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;H\u0001¢\u0006\u0002\b<R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u0006C"}, d2 = {"Lcom/openminis/app/quota/QuotaSubject;", "", "id", "Lcom/openminis/app/quota/QuotaSubjectID;", "kind", "Lcom/openminis/app/quota/QuotaSubject$Kind;", "parent", "instanceIds", "", "", "accountLabel", "plan", "Lcom/openminis/app/quota/QuotaPlan;", "state", "Lcom/openminis/app/quota/QuotaSubject$State;", "lastRefresh", "Lcom/openminis/app/quota/QuotaRefreshRecord;", "<init>", "(Lcom/openminis/app/quota/QuotaSubjectID;Lcom/openminis/app/quota/QuotaSubject$Kind;Lcom/openminis/app/quota/QuotaSubjectID;Ljava/util/Set;Ljava/lang/String;Lcom/openminis/app/quota/QuotaPlan;Lcom/openminis/app/quota/QuotaSubject$State;Lcom/openminis/app/quota/QuotaRefreshRecord;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/openminis/app/quota/QuotaSubjectID;Lcom/openminis/app/quota/QuotaSubject$Kind;Lcom/openminis/app/quota/QuotaSubjectID;Ljava/util/Set;Ljava/lang/String;Lcom/openminis/app/quota/QuotaPlan;Lcom/openminis/app/quota/QuotaSubject$State;Lcom/openminis/app/quota/QuotaRefreshRecord;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Lcom/openminis/app/quota/QuotaSubjectID;", "getKind", "()Lcom/openminis/app/quota/QuotaSubject$Kind;", "getParent", "getInstanceIds", "()Ljava/util/Set;", "getAccountLabel", "()Ljava/lang/String;", "getPlan", "()Lcom/openminis/app/quota/QuotaPlan;", "getState", "()Lcom/openminis/app/quota/QuotaSubject$State;", "getLastRefresh", "()Lcom/openminis/app/quota/QuotaRefreshRecord;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "Kind", "State", "UnsupportedReason", "NotConfiguredReason", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class QuotaSubject {
    private final String accountLabel;
    private final QuotaSubjectID id;
    private final Set<String> instanceIds;
    private final Kind kind;
    private final QuotaRefreshRecord lastRefresh;
    private final QuotaSubjectID parent;
    private final QuotaPlan plan;
    private final State state;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final KSerializer<Object>[] $childSerializers = {null, Kind.INSTANCE.serializer(), null, new LinkedHashSetSerializer(StringSerializer.INSTANCE), null, null, State.INSTANCE.serializer(), null};

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final QuotaSubjectID getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Kind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final QuotaSubjectID getParent() {
        return this.parent;
    }

    public final Set<String> component4() {
        return this.instanceIds;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAccountLabel() {
        return this.accountLabel;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final QuotaPlan getPlan() {
        return this.plan;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final State getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final QuotaRefreshRecord getLastRefresh() {
        return this.lastRefresh;
    }

    public final QuotaSubject copy(QuotaSubjectID id, Kind kind, QuotaSubjectID parent, Set<String> instanceIds, String accountLabel, QuotaPlan plan, State state, QuotaRefreshRecord lastRefresh) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(instanceIds, "instanceIds");
        Intrinsics.checkNotNullParameter(state, "state");
        return new QuotaSubject(id, kind, parent, instanceIds, accountLabel, plan, state, lastRefresh);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuotaSubject)) {
            return false;
        }
        QuotaSubject quotaSubject = (QuotaSubject) other;
        return Intrinsics.areEqual(this.id, quotaSubject.id) && this.kind == quotaSubject.kind && Intrinsics.areEqual(this.parent, quotaSubject.parent) && Intrinsics.areEqual(this.instanceIds, quotaSubject.instanceIds) && Intrinsics.areEqual(this.accountLabel, quotaSubject.accountLabel) && Intrinsics.areEqual(this.plan, quotaSubject.plan) && Intrinsics.areEqual(this.state, quotaSubject.state) && Intrinsics.areEqual(this.lastRefresh, quotaSubject.lastRefresh);
    }

    public int hashCode() {
        return (((((((((((((this.id.hashCode() * 31) + this.kind.hashCode()) * 31) + (this.parent == null ? 0 : this.parent.hashCode())) * 31) + this.instanceIds.hashCode()) * 31) + (this.accountLabel == null ? 0 : this.accountLabel.hashCode())) * 31) + (this.plan == null ? 0 : this.plan.hashCode())) * 31) + this.state.hashCode()) * 31) + (this.lastRefresh != null ? this.lastRefresh.hashCode() : 0);
    }

    public String toString() {
        return "QuotaSubject(id=" + this.id + ", kind=" + this.kind + ", parent=" + this.parent + ", instanceIds=" + this.instanceIds + ", accountLabel=" + this.accountLabel + ", plan=" + this.plan + ", state=" + this.state + ", lastRefresh=" + this.lastRefresh + ")";
    }

    /* JADX INFO: compiled from: QuotaModels.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/quota/QuotaSubject$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/quota/QuotaSubject;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<QuotaSubject> serializer() {
            return QuotaSubject$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ QuotaSubject(int seen0, QuotaSubjectID id, Kind kind, QuotaSubjectID parent, Set instanceIds, String accountLabel, QuotaPlan plan, State state, QuotaRefreshRecord lastRefresh, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (seen0 & 1)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 1, QuotaSubject$$serializer.INSTANCE.getDescriptor());
        }
        this.id = id;
        if ((seen0 & 2) == 0) {
            this.kind = Kind.credential;
        } else {
            this.kind = kind;
        }
        if ((seen0 & 4) == 0) {
            this.parent = null;
        } else {
            this.parent = parent;
        }
        if ((seen0 & 8) == 0) {
            this.instanceIds = SetsKt.emptySet();
        } else {
            this.instanceIds = instanceIds;
        }
        if ((seen0 & 16) == 0) {
            this.accountLabel = null;
        } else {
            this.accountLabel = accountLabel;
        }
        if ((seen0 & 32) == 0) {
            this.plan = null;
        } else {
            this.plan = plan;
        }
        if ((seen0 & 64) == 0) {
            this.state = State.Available.INSTANCE;
        } else {
            this.state = state;
        }
        if ((seen0 & 128) == 0) {
            this.lastRefresh = null;
        } else {
            this.lastRefresh = lastRefresh;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_githubDebug(QuotaSubject self, CompositeEncoder output, SerialDescriptor serialDesc) {
        KSerializer<Object>[] kSerializerArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, QuotaSubjectID$$serializer.INSTANCE, self.id);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.kind != Kind.credential) {
            output.encodeSerializableElement(serialDesc, 1, kSerializerArr[1], self.kind);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.parent != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, QuotaSubjectID$$serializer.INSTANCE, self.parent);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.instanceIds, SetsKt.emptySet())) {
            output.encodeSerializableElement(serialDesc, 3, kSerializerArr[3], self.instanceIds);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.accountLabel != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.accountLabel);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.plan != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, QuotaPlan$$serializer.INSTANCE, self.plan);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.state, State.Available.INSTANCE)) {
            output.encodeSerializableElement(serialDesc, 6, kSerializerArr[6], self.state);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.lastRefresh != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, QuotaRefreshRecord$$serializer.INSTANCE, self.lastRefresh);
        }
    }

    public QuotaSubject(QuotaSubjectID id, Kind kind, QuotaSubjectID parent, Set<String> instanceIds, String accountLabel, QuotaPlan plan, State state, QuotaRefreshRecord lastRefresh) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(instanceIds, "instanceIds");
        Intrinsics.checkNotNullParameter(state, "state");
        this.id = id;
        this.kind = kind;
        this.parent = parent;
        this.instanceIds = instanceIds;
        this.accountLabel = accountLabel;
        this.plan = plan;
        this.state = state;
        this.lastRefresh = lastRefresh;
    }

    public /* synthetic */ QuotaSubject(QuotaSubjectID quotaSubjectID, Kind kind, QuotaSubjectID quotaSubjectID2, Set set, String str, QuotaPlan quotaPlan, State state, QuotaRefreshRecord quotaRefreshRecord, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(quotaSubjectID, (i & 2) != 0 ? Kind.credential : kind, (i & 4) != 0 ? null : quotaSubjectID2, (i & 8) != 0 ? SetsKt.emptySet() : set, (i & 16) != 0 ? null : str, (i & 32) != 0 ? null : quotaPlan, (i & 64) != 0 ? State.Available.INSTANCE : state, (i & 128) == 0 ? quotaRefreshRecord : null);
    }

    public final QuotaSubjectID getId() {
        return this.id;
    }

    public final Kind getKind() {
        return this.kind;
    }

    public final QuotaSubjectID getParent() {
        return this.parent;
    }

    public final Set<String> getInstanceIds() {
        return this.instanceIds;
    }

    public final String getAccountLabel() {
        return this.accountLabel;
    }

    public final QuotaPlan getPlan() {
        return this.plan;
    }

    public final State getState() {
        return this.state;
    }

    /* JADX INFO: compiled from: QuotaModels.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/openminis/app/quota/QuotaSubject$Kind;", "", "<init>", "(Ljava/lang/String;I)V", "account", "credential", "organization", "project", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    public enum Kind {
        account,
        credential,
        organization,
        project;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.openminis.app.quota.QuotaSubject$Kind$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QuotaSubject.Kind._init_$_anonymous_();
            }
        });

        /* JADX INFO: compiled from: QuotaModels.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/quota/QuotaSubject$Kind$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/quota/QuotaSubject$Kind;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) Kind.$cachedSerializer$delegate.getValue();
            }

            public final KSerializer<Kind> serializer() {
                return get$cachedSerializer();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return EnumsKt.createSimpleEnumSerializer("com.openminis.app.quota.QuotaSubject.Kind", values());
        }

        public static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }
    }

    public final QuotaRefreshRecord getLastRefresh() {
        return this.lastRefresh;
    }

    /* JADX INFO: compiled from: QuotaModels.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00152\u00020\u0001:\u0006\u0010\u0011\u0012\u0013\u0014\u0015B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0002\u0010\bJ \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007\u0082\u0001\u0005\u0016\u0017\u0018\u0019\u001a¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/quota/QuotaSubject$State;", "", "<init>", "()V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "Unsupported", "AwaitingFirstObservation", "NotConfigured", "Available", "Failed", "Companion", "Lcom/openminis/app/quota/QuotaSubject$State$Available;", "Lcom/openminis/app/quota/QuotaSubject$State$AwaitingFirstObservation;", "Lcom/openminis/app/quota/QuotaSubject$State$Failed;", "Lcom/openminis/app/quota/QuotaSubject$State$NotConfigured;", "Lcom/openminis/app/quota/QuotaSubject$State$Unsupported;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    public static abstract class State {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.openminis.app.quota.QuotaSubject$State$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QuotaSubject.State._init_$_anonymous_();
            }
        });

        public /* synthetic */ State(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self(State self, CompositeEncoder output, SerialDescriptor serialDesc) {
        }

        /* JADX INFO: compiled from: QuotaModels.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/quota/QuotaSubject$State$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/quota/QuotaSubject$State;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) State.$cachedSerializer$delegate.getValue();
            }

            public final KSerializer<State> serializer() {
                return get$cachedSerializer();
            }
        }

        private State() {
        }

        public /* synthetic */ State(int seen0, SerializationConstructorMarker serializationConstructorMarker) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new SealedClassSerializer("com.openminis.app.quota.QuotaSubject.State", Reflection.getOrCreateKotlinClass(State.class), new KClass[]{Reflection.getOrCreateKotlinClass(Available.class), Reflection.getOrCreateKotlinClass(AwaitingFirstObservation.class), Reflection.getOrCreateKotlinClass(Failed.class), Reflection.getOrCreateKotlinClass(NotConfigured.class), Reflection.getOrCreateKotlinClass(Unsupported.class)}, new KSerializer[]{new ObjectSerializer("available", Available.INSTANCE, new Annotation[0]), new ObjectSerializer("awaitingFirstObservation", AwaitingFirstObservation.INSTANCE, new Annotation[0]), new ObjectSerializer("failed", Failed.INSTANCE, new Annotation[0]), QuotaSubject$State$NotConfigured$$serializer.INSTANCE, QuotaSubject$State$Unsupported$$serializer.INSTANCE}, new Annotation[0]);
        }

        /* JADX INFO: compiled from: QuotaModels.kt */
        @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001e\u001fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J%\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0001¢\u0006\u0002\b\u001dR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006 "}, d2 = {"Lcom/openminis/app/quota/QuotaSubject$State$Unsupported;", "Lcom/openminis/app/quota/QuotaSubject$State;", HelperHandoff.KEY_REASON, "Lcom/openminis/app/quota/QuotaSubject$UnsupportedReason;", "<init>", "(Lcom/openminis/app/quota/QuotaSubject$UnsupportedReason;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/openminis/app/quota/QuotaSubject$UnsupportedReason;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getReason", "()Lcom/openminis/app/quota/QuotaSubject$UnsupportedReason;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Serializable
        @SerialName("unsupported")
        public static final /* data */ class Unsupported extends State {
            public static final int $stable = 0;
            private final UnsupportedReason reason;

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private static final KSerializer<Object>[] $childSerializers = {UnsupportedReason.INSTANCE.serializer()};

            public static /* synthetic */ Unsupported copy$default(Unsupported unsupported, UnsupportedReason unsupportedReason, int i, Object obj) {
                if ((i & 1) != 0) {
                    unsupportedReason = unsupported.reason;
                }
                return unsupported.copy(unsupportedReason);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final UnsupportedReason getReason() {
                return this.reason;
            }

            public final Unsupported copy(UnsupportedReason reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new Unsupported(reason);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Unsupported) && this.reason == ((Unsupported) other).reason;
            }

            public int hashCode() {
                return this.reason.hashCode();
            }

            public String toString() {
                return "Unsupported(reason=" + this.reason + ")";
            }

            /* JADX INFO: compiled from: QuotaModels.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/quota/QuotaSubject$State$Unsupported$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/quota/QuotaSubject$State$Unsupported;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer<Unsupported> serializer() {
                    return QuotaSubject$State$Unsupported$$serializer.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public /* synthetic */ Unsupported(int seen0, UnsupportedReason reason, SerializationConstructorMarker serializationConstructorMarker) {
                super(seen0, serializationConstructorMarker);
                if (1 != (seen0 & 1)) {
                    PluginExceptionsKt.throwMissingFieldException(seen0, 1, QuotaSubject$State$Unsupported$$serializer.INSTANCE.getDescriptor());
                }
                this.reason = reason;
            }

            @JvmStatic
            public static final /* synthetic */ void write$Self$app_githubDebug(Unsupported self, CompositeEncoder output, SerialDescriptor serialDesc) {
                State.write$Self(self, output, serialDesc);
                output.encodeSerializableElement(serialDesc, 0, $childSerializers[0], self.reason);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Unsupported(UnsupportedReason reason) {
                super(null);
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.reason = reason;
            }

            public final UnsupportedReason getReason() {
                return this.reason;
            }
        }

        /* JADX INFO: compiled from: QuotaModels.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/quota/QuotaSubject$State$AwaitingFirstObservation;", "Lcom/openminis/app/quota/QuotaSubject$State;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Serializable
        @SerialName("awaitingFirstObservation")
        public static final /* data */ class AwaitingFirstObservation extends State {
            public static final int $stable = 0;
            public static final AwaitingFirstObservation INSTANCE = new AwaitingFirstObservation();
            private static final /* synthetic */ Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.openminis.app.quota.QuotaSubject$State$AwaitingFirstObservation$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return QuotaSubject.State.AwaitingFirstObservation._init_$_anonymous_();
                }
            });

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AwaitingFirstObservation)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1470720173;
            }

            public String toString() {
                return "AwaitingFirstObservation";
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _init_$_anonymous_() {
                return new ObjectSerializer("awaitingFirstObservation", INSTANCE, new Annotation[0]);
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return $cachedSerializer$delegate.getValue();
            }

            public final KSerializer<AwaitingFirstObservation> serializer() {
                return get$cachedSerializer();
            }

            private AwaitingFirstObservation() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: QuotaModels.kt */
        @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001e\u001fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J%\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0001¢\u0006\u0002\b\u001dR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006 "}, d2 = {"Lcom/openminis/app/quota/QuotaSubject$State$NotConfigured;", "Lcom/openminis/app/quota/QuotaSubject$State;", HelperHandoff.KEY_REASON, "Lcom/openminis/app/quota/QuotaSubject$NotConfiguredReason;", "<init>", "(Lcom/openminis/app/quota/QuotaSubject$NotConfiguredReason;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/openminis/app/quota/QuotaSubject$NotConfiguredReason;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getReason", "()Lcom/openminis/app/quota/QuotaSubject$NotConfiguredReason;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Serializable
        @SerialName("notConfigured")
        public static final /* data */ class NotConfigured extends State {
            public static final int $stable = 0;
            private final NotConfiguredReason reason;

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private static final KSerializer<Object>[] $childSerializers = {NotConfiguredReason.INSTANCE.serializer()};

            public static /* synthetic */ NotConfigured copy$default(NotConfigured notConfigured, NotConfiguredReason notConfiguredReason, int i, Object obj) {
                if ((i & 1) != 0) {
                    notConfiguredReason = notConfigured.reason;
                }
                return notConfigured.copy(notConfiguredReason);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final NotConfiguredReason getReason() {
                return this.reason;
            }

            public final NotConfigured copy(NotConfiguredReason reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new NotConfigured(reason);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof NotConfigured) && this.reason == ((NotConfigured) other).reason;
            }

            public int hashCode() {
                return this.reason.hashCode();
            }

            public String toString() {
                return "NotConfigured(reason=" + this.reason + ")";
            }

            /* JADX INFO: compiled from: QuotaModels.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/quota/QuotaSubject$State$NotConfigured$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/quota/QuotaSubject$State$NotConfigured;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer<NotConfigured> serializer() {
                    return QuotaSubject$State$NotConfigured$$serializer.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public /* synthetic */ NotConfigured(int seen0, NotConfiguredReason reason, SerializationConstructorMarker serializationConstructorMarker) {
                super(seen0, serializationConstructorMarker);
                if (1 != (seen0 & 1)) {
                    PluginExceptionsKt.throwMissingFieldException(seen0, 1, QuotaSubject$State$NotConfigured$$serializer.INSTANCE.getDescriptor());
                }
                this.reason = reason;
            }

            @JvmStatic
            public static final /* synthetic */ void write$Self$app_githubDebug(NotConfigured self, CompositeEncoder output, SerialDescriptor serialDesc) {
                State.write$Self(self, output, serialDesc);
                output.encodeSerializableElement(serialDesc, 0, $childSerializers[0], self.reason);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NotConfigured(NotConfiguredReason reason) {
                super(null);
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.reason = reason;
            }

            public final NotConfiguredReason getReason() {
                return this.reason;
            }
        }

        /* JADX INFO: compiled from: QuotaModels.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/quota/QuotaSubject$State$Available;", "Lcom/openminis/app/quota/QuotaSubject$State;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Serializable
        @SerialName("available")
        public static final /* data */ class Available extends State {
            public static final int $stable = 0;
            public static final Available INSTANCE = new Available();
            private static final /* synthetic */ Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.openminis.app.quota.QuotaSubject$State$Available$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return QuotaSubject.State.Available._init_$_anonymous_();
                }
            });

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Available)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -412630754;
            }

            public String toString() {
                return "Available";
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _init_$_anonymous_() {
                return new ObjectSerializer("available", INSTANCE, new Annotation[0]);
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return $cachedSerializer$delegate.getValue();
            }

            public final KSerializer<Available> serializer() {
                return get$cachedSerializer();
            }

            private Available() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: QuotaModels.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/quota/QuotaSubject$State$Failed;", "Lcom/openminis/app/quota/QuotaSubject$State;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Serializable
        @SerialName("failed")
        public static final /* data */ class Failed extends State {
            public static final int $stable = 0;
            public static final Failed INSTANCE = new Failed();
            private static final /* synthetic */ Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.openminis.app.quota.QuotaSubject$State$Failed$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return QuotaSubject.State.Failed._init_$_anonymous_();
                }
            });

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Failed)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -341113336;
            }

            public String toString() {
                return "Failed";
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _init_$_anonymous_() {
                return new ObjectSerializer("failed", INSTANCE, new Annotation[0]);
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return $cachedSerializer$delegate.getValue();
            }

            public final KSerializer<Failed> serializer() {
                return get$cachedSerializer();
            }

            private Failed() {
                super(null);
            }
        }
    }

    /* JADX INFO: compiled from: QuotaModels.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/openminis/app/quota/QuotaSubject$UnsupportedReason;", "", "<init>", "(Ljava/lang/String;I)V", "vendorHasNoQuotaAPI", "unknownVendor", "providerTypeUnsupported", "passiveNotImplemented", "capabilityProbeFailed", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    public enum UnsupportedReason {
        vendorHasNoQuotaAPI,
        unknownVendor,
        providerTypeUnsupported,
        passiveNotImplemented,
        capabilityProbeFailed;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.openminis.app.quota.QuotaSubject$UnsupportedReason$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QuotaSubject.UnsupportedReason._init_$_anonymous_();
            }
        });

        /* JADX INFO: compiled from: QuotaModels.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/quota/QuotaSubject$UnsupportedReason$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/quota/QuotaSubject$UnsupportedReason;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) UnsupportedReason.$cachedSerializer$delegate.getValue();
            }

            public final KSerializer<UnsupportedReason> serializer() {
                return get$cachedSerializer();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return EnumsKt.createSimpleEnumSerializer("com.openminis.app.quota.QuotaSubject.UnsupportedReason", values());
        }

        public static EnumEntries<UnsupportedReason> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: QuotaModels.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/openminis/app/quota/QuotaSubject$NotConfiguredReason;", "", "<init>", "(Ljava/lang/String;I)V", "missingCredential", "oauthNotSupported", "instanceDisabled", "relayProbeOff", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    public enum NotConfiguredReason {
        missingCredential,
        oauthNotSupported,
        instanceDisabled,
        relayProbeOff;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.openminis.app.quota.QuotaSubject$NotConfiguredReason$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QuotaSubject.NotConfiguredReason._init_$_anonymous_();
            }
        });

        /* JADX INFO: compiled from: QuotaModels.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/quota/QuotaSubject$NotConfiguredReason$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/quota/QuotaSubject$NotConfiguredReason;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) NotConfiguredReason.$cachedSerializer$delegate.getValue();
            }

            public final KSerializer<NotConfiguredReason> serializer() {
                return get$cachedSerializer();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return EnumsKt.createSimpleEnumSerializer("com.openminis.app.quota.QuotaSubject.NotConfiguredReason", values());
        }

        public static EnumEntries<NotConfiguredReason> getEntries() {
            return $ENTRIES;
        }
    }
}
