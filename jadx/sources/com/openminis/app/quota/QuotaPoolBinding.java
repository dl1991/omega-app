package com.openminis.app.quota;

import androidx.autofill.HintConstants;
import androidx.exifinterface.media.ExifInterface;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlinx.serialization.internal.ObjectSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: QuotaModels.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0004'()*B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tB9\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J'\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u000bHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J%\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0001¢\u0006\u0002\b&R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006+"}, d2 = {"Lcom/openminis/app/quota/QuotaPoolBinding;", "", "poolKey", "Lcom/openminis/app/quota/QuotaPoolKey;", "target", "Lcom/openminis/app/quota/QuotaPoolBinding$Target;", "evidence", "Lcom/openminis/app/quota/QuotaPoolBinding$Evidence;", "<init>", "(Lcom/openminis/app/quota/QuotaPoolKey;Lcom/openminis/app/quota/QuotaPoolBinding$Target;Lcom/openminis/app/quota/QuotaPoolBinding$Evidence;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/openminis/app/quota/QuotaPoolKey;Lcom/openminis/app/quota/QuotaPoolBinding$Target;Lcom/openminis/app/quota/QuotaPoolBinding$Evidence;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPoolKey", "()Lcom/openminis/app/quota/QuotaPoolKey;", "getTarget", "()Lcom/openminis/app/quota/QuotaPoolBinding$Target;", "getEvidence", "()Lcom/openminis/app/quota/QuotaPoolBinding$Evidence;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "Target", "Evidence", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class QuotaPoolBinding {
    public static final int $stable = 0;
    private final Evidence evidence;
    private final QuotaPoolKey poolKey;
    private final Target target;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final KSerializer<Object>[] $childSerializers = {null, Target.INSTANCE.serializer(), Evidence.INSTANCE.serializer()};

    public static /* synthetic */ QuotaPoolBinding copy$default(QuotaPoolBinding quotaPoolBinding, QuotaPoolKey quotaPoolKey, Target target, Evidence evidence, int i, Object obj) {
        if ((i & 1) != 0) {
            quotaPoolKey = quotaPoolBinding.poolKey;
        }
        if ((i & 2) != 0) {
            target = quotaPoolBinding.target;
        }
        if ((i & 4) != 0) {
            evidence = quotaPoolBinding.evidence;
        }
        return quotaPoolBinding.copy(quotaPoolKey, target, evidence);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final QuotaPoolKey getPoolKey() {
        return this.poolKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Target getTarget() {
        return this.target;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Evidence getEvidence() {
        return this.evidence;
    }

    public final QuotaPoolBinding copy(QuotaPoolKey poolKey, Target target, Evidence evidence) {
        Intrinsics.checkNotNullParameter(poolKey, "poolKey");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(evidence, "evidence");
        return new QuotaPoolBinding(poolKey, target, evidence);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuotaPoolBinding)) {
            return false;
        }
        QuotaPoolBinding quotaPoolBinding = (QuotaPoolBinding) other;
        return Intrinsics.areEqual(this.poolKey, quotaPoolBinding.poolKey) && Intrinsics.areEqual(this.target, quotaPoolBinding.target) && this.evidence == quotaPoolBinding.evidence;
    }

    public int hashCode() {
        return (((this.poolKey.hashCode() * 31) + this.target.hashCode()) * 31) + this.evidence.hashCode();
    }

    public String toString() {
        return "QuotaPoolBinding(poolKey=" + this.poolKey + ", target=" + this.target + ", evidence=" + this.evidence + ")";
    }

    /* JADX INFO: compiled from: QuotaModels.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/quota/QuotaPoolBinding$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/quota/QuotaPoolBinding;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<QuotaPoolBinding> serializer() {
            return QuotaPoolBinding$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ QuotaPoolBinding(int seen0, QuotaPoolKey poolKey, Target target, Evidence evidence, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (seen0 & 7)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 7, QuotaPoolBinding$$serializer.INSTANCE.getDescriptor());
        }
        this.poolKey = poolKey;
        this.target = target;
        this.evidence = evidence;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_githubDebug(QuotaPoolBinding self, CompositeEncoder output, SerialDescriptor serialDesc) {
        KSerializer<Object>[] kSerializerArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, QuotaPoolKeySerializer.INSTANCE, self.poolKey);
        output.encodeSerializableElement(serialDesc, 1, kSerializerArr[1], self.target);
        output.encodeSerializableElement(serialDesc, 2, kSerializerArr[2], self.evidence);
    }

    public QuotaPoolBinding(QuotaPoolKey poolKey, Target target, Evidence evidence) {
        Intrinsics.checkNotNullParameter(poolKey, "poolKey");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(evidence, "evidence");
        this.poolKey = poolKey;
        this.target = target;
        this.evidence = evidence;
    }

    public final QuotaPoolKey getPoolKey() {
        return this.poolKey;
    }

    public final Target getTarget() {
        return this.target;
    }

    /* JADX INFO: compiled from: QuotaModels.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00142\u00020\u0001:\u0005\u0010\u0011\u0012\u0013\u0014B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0002\u0010\bJ \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007\u0082\u0001\u0004\u0015\u0016\u0017\u0018¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/quota/QuotaPoolBinding$Target;", "", "<init>", "()V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "Subject", ExifInterface.TAG_MODEL, "ModelFamily", "Product", "Companion", "Lcom/openminis/app/quota/QuotaPoolBinding$Target$Model;", "Lcom/openminis/app/quota/QuotaPoolBinding$Target$ModelFamily;", "Lcom/openminis/app/quota/QuotaPoolBinding$Target$Product;", "Lcom/openminis/app/quota/QuotaPoolBinding$Target$Subject;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    public static abstract class Target {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.openminis.app.quota.QuotaPoolBinding$Target$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QuotaPoolBinding.Target._init_$_anonymous_();
            }
        });

        public /* synthetic */ Target(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self(Target self, CompositeEncoder output, SerialDescriptor serialDesc) {
        }

        /* JADX INFO: compiled from: QuotaModels.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/quota/QuotaPoolBinding$Target$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/quota/QuotaPoolBinding$Target;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) Target.$cachedSerializer$delegate.getValue();
            }

            public final KSerializer<Target> serializer() {
                return get$cachedSerializer();
            }
        }

        private Target() {
        }

        public /* synthetic */ Target(int seen0, SerializationConstructorMarker serializationConstructorMarker) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new SealedClassSerializer("com.openminis.app.quota.QuotaPoolBinding.Target", Reflection.getOrCreateKotlinClass(Target.class), new KClass[]{Reflection.getOrCreateKotlinClass(Model.class), Reflection.getOrCreateKotlinClass(ModelFamily.class), Reflection.getOrCreateKotlinClass(Product.class), Reflection.getOrCreateKotlinClass(Subject.class)}, new KSerializer[]{QuotaPoolBinding$Target$Model$$serializer.INSTANCE, QuotaPoolBinding$Target$ModelFamily$$serializer.INSTANCE, QuotaPoolBinding$Target$Product$$serializer.INSTANCE, new ObjectSerializer("subject", Subject.INSTANCE, new Annotation[0])}, new Annotation[0]);
        }

        /* JADX INFO: compiled from: QuotaModels.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/quota/QuotaPoolBinding$Target$Subject;", "Lcom/openminis/app/quota/QuotaPoolBinding$Target;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Serializable
        @SerialName("subject")
        public static final /* data */ class Subject extends Target {
            public static final int $stable = 0;
            public static final Subject INSTANCE = new Subject();
            private static final /* synthetic */ Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.openminis.app.quota.QuotaPoolBinding$Target$Subject$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return QuotaPoolBinding.Target.Subject._init_$_anonymous_();
                }
            });

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Subject)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1057791648;
            }

            public String toString() {
                return "Subject";
            }

            private Subject() {
                super(null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _init_$_anonymous_() {
                return new ObjectSerializer("subject", INSTANCE, new Annotation[0]);
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return $cachedSerializer$delegate.getValue();
            }

            public final KSerializer<Subject> serializer() {
                return get$cachedSerializer();
            }
        }

        /* JADX INFO: compiled from: QuotaModels.kt */
        @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001d\u001eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J%\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0001¢\u0006\u0002\b\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/quota/QuotaPoolBinding$Target$Model;", "Lcom/openminis/app/quota/QuotaPoolBinding$Target;", "key", "", "<init>", "(Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getKey", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Serializable
        @SerialName("model")
        public static final /* data */ class Model extends Target {
            public static final int $stable = 0;

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String key;

            public static /* synthetic */ Model copy$default(Model model, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = model.key;
                }
                return model.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getKey() {
                return this.key;
            }

            public final Model copy(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return new Model(key);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Model) && Intrinsics.areEqual(this.key, ((Model) other).key);
            }

            public int hashCode() {
                return this.key.hashCode();
            }

            public String toString() {
                return "Model(key=" + this.key + ")";
            }

            /* JADX INFO: compiled from: QuotaModels.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/quota/QuotaPoolBinding$Target$Model$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/quota/QuotaPoolBinding$Target$Model;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer<Model> serializer() {
                    return QuotaPoolBinding$Target$Model$$serializer.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public /* synthetic */ Model(int seen0, String key, SerializationConstructorMarker serializationConstructorMarker) {
                super(seen0, serializationConstructorMarker);
                if (1 != (seen0 & 1)) {
                    PluginExceptionsKt.throwMissingFieldException(seen0, 1, QuotaPoolBinding$Target$Model$$serializer.INSTANCE.getDescriptor());
                }
                this.key = key;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Model(String key) {
                super(null);
                Intrinsics.checkNotNullParameter(key, "key");
                this.key = key;
            }

            @JvmStatic
            public static final /* synthetic */ void write$Self$app_githubDebug(Model self, CompositeEncoder output, SerialDescriptor serialDesc) {
                Target.write$Self(self, output, serialDesc);
                output.encodeStringElement(serialDesc, 0, self.key);
            }

            public final String getKey() {
                return this.key;
            }
        }

        /* JADX INFO: compiled from: QuotaModels.kt */
        @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001d\u001eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J%\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0001¢\u0006\u0002\b\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/quota/QuotaPoolBinding$Target$ModelFamily;", "Lcom/openminis/app/quota/QuotaPoolBinding$Target;", "pattern", "", "<init>", "(Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPattern", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Serializable
        @SerialName("modelFamily")
        public static final /* data */ class ModelFamily extends Target {
            public static final int $stable = 0;

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String pattern;

            public static /* synthetic */ ModelFamily copy$default(ModelFamily modelFamily, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = modelFamily.pattern;
                }
                return modelFamily.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getPattern() {
                return this.pattern;
            }

            public final ModelFamily copy(String pattern) {
                Intrinsics.checkNotNullParameter(pattern, "pattern");
                return new ModelFamily(pattern);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ModelFamily) && Intrinsics.areEqual(this.pattern, ((ModelFamily) other).pattern);
            }

            public int hashCode() {
                return this.pattern.hashCode();
            }

            public String toString() {
                return "ModelFamily(pattern=" + this.pattern + ")";
            }

            /* JADX INFO: compiled from: QuotaModels.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/quota/QuotaPoolBinding$Target$ModelFamily$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/quota/QuotaPoolBinding$Target$ModelFamily;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer<ModelFamily> serializer() {
                    return QuotaPoolBinding$Target$ModelFamily$$serializer.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public /* synthetic */ ModelFamily(int seen0, String pattern, SerializationConstructorMarker serializationConstructorMarker) {
                super(seen0, serializationConstructorMarker);
                if (1 != (seen0 & 1)) {
                    PluginExceptionsKt.throwMissingFieldException(seen0, 1, QuotaPoolBinding$Target$ModelFamily$$serializer.INSTANCE.getDescriptor());
                }
                this.pattern = pattern;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ModelFamily(String pattern) {
                super(null);
                Intrinsics.checkNotNullParameter(pattern, "pattern");
                this.pattern = pattern;
            }

            @JvmStatic
            public static final /* synthetic */ void write$Self$app_githubDebug(ModelFamily self, CompositeEncoder output, SerialDescriptor serialDesc) {
                Target.write$Self(self, output, serialDesc);
                output.encodeStringElement(serialDesc, 0, self.pattern);
            }

            public final String getPattern() {
                return this.pattern;
            }
        }

        /* JADX INFO: compiled from: QuotaModels.kt */
        @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001d\u001eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J%\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0001¢\u0006\u0002\b\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/quota/QuotaPoolBinding$Target$Product;", "Lcom/openminis/app/quota/QuotaPoolBinding$Target;", HintConstants.AUTOFILL_HINT_NAME, "", "<init>", "(Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getName", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Serializable
        @SerialName("product")
        public static final /* data */ class Product extends Target {
            public static final int $stable = 0;

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String name;

            public static /* synthetic */ Product copy$default(Product product, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = product.name;
                }
                return product.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getName() {
                return this.name;
            }

            public final Product copy(String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                return new Product(name);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Product) && Intrinsics.areEqual(this.name, ((Product) other).name);
            }

            public int hashCode() {
                return this.name.hashCode();
            }

            public String toString() {
                return "Product(name=" + this.name + ")";
            }

            /* JADX INFO: compiled from: QuotaModels.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/quota/QuotaPoolBinding$Target$Product$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/quota/QuotaPoolBinding$Target$Product;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer<Product> serializer() {
                    return QuotaPoolBinding$Target$Product$$serializer.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public /* synthetic */ Product(int seen0, String name, SerializationConstructorMarker serializationConstructorMarker) {
                super(seen0, serializationConstructorMarker);
                if (1 != (seen0 & 1)) {
                    PluginExceptionsKt.throwMissingFieldException(seen0, 1, QuotaPoolBinding$Target$Product$$serializer.INSTANCE.getDescriptor());
                }
                this.name = name;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Product(String name) {
                super(null);
                Intrinsics.checkNotNullParameter(name, "name");
                this.name = name;
            }

            @JvmStatic
            public static final /* synthetic */ void write$Self$app_githubDebug(Product self, CompositeEncoder output, SerialDescriptor serialDesc) {
                Target.write$Self(self, output, serialDesc);
                output.encodeStringElement(serialDesc, 0, self.name);
            }

            public final String getName() {
                return this.name;
            }
        }
    }

    public final Evidence getEvidence() {
        return this.evidence;
    }

    /* JADX INFO: compiled from: QuotaModels.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\r"}, d2 = {"Lcom/openminis/app/quota/QuotaPoolBinding$Evidence;", "", "<init>", "(Ljava/lang/String;I)V", "explicitUpstream", "vendorDocumented", "assumedSubjectWide", "userManualMapping", "rank", "", "getRank", "()I", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    public enum Evidence {
        explicitUpstream,
        vendorDocumented,
        assumedSubjectWide,
        userManualMapping;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.openminis.app.quota.QuotaPoolBinding$Evidence$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QuotaPoolBinding.Evidence._init_$_anonymous_();
            }
        });

        /* JADX INFO: compiled from: QuotaModels.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Evidence.values().length];
                try {
                    iArr[Evidence.explicitUpstream.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[Evidence.vendorDocumented.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                try {
                    iArr[Evidence.assumedSubjectWide.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                }
                try {
                    iArr[Evidence.userManualMapping.ordinal()] = 4;
                } catch (NoSuchFieldError e4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX INFO: compiled from: QuotaModels.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/quota/QuotaPoolBinding$Evidence$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/quota/QuotaPoolBinding$Evidence;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) Evidence.$cachedSerializer$delegate.getValue();
            }

            public final KSerializer<Evidence> serializer() {
                return get$cachedSerializer();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return EnumsKt.createSimpleEnumSerializer("com.openminis.app.quota.QuotaPoolBinding.Evidence", values());
        }

        public final int getRank() {
            switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
                case 1:
                    return 3;
                case 2:
                    return 2;
                case 3:
                    return 1;
                case 4:
                    return 0;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        public static EnumEntries<Evidence> getEntries() {
            return $ENTRIES;
        }
    }
}
