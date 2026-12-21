package com.openminis.app.config;

import com.openminis.app.config.readable.ReadableCore;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: ConfigSchema.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\t\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\t\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/config/ConfigSchema;", "", "<init>", "()V", "helpDescription", "", "getHelpDescription", "()Ljava/lang/String;", "validate", "", "value", "Lcom/openminis/app/config/ConfigValue;", "Bool", "Int", "Double", "Str", "StrEnum", "Path", "Optional", "Array", "Json", "Lcom/openminis/app/config/ConfigSchema$Array;", "Lcom/openminis/app/config/ConfigSchema$Bool;", "Lcom/openminis/app/config/ConfigSchema$Double;", "Lcom/openminis/app/config/ConfigSchema$Int;", "Lcom/openminis/app/config/ConfigSchema$Json;", "Lcom/openminis/app/config/ConfigSchema$Optional;", "Lcom/openminis/app/config/ConfigSchema$Path;", "Lcom/openminis/app/config/ConfigSchema$Str;", "Lcom/openminis/app/config/ConfigSchema$StrEnum;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class ConfigSchema {
    public static final int $stable = 0;

    public /* synthetic */ ConfigSchema(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: ConfigSchema.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/config/ConfigSchema$Bool;", "Lcom/openminis/app/config/ConfigSchema;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Bool extends ConfigSchema {
        public static final int $stable = 0;
        public static final Bool INSTANCE = new Bool();

        private Bool() {
            super(null);
        }
    }

    private ConfigSchema() {
    }

    /* JADX INFO: compiled from: ConfigSchema.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/config/ConfigSchema$Int;", "Lcom/openminis/app/config/ConfigSchema;", "min", "", "max", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "getMin", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMax", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/openminis/app/config/ConfigSchema$Int;", "equals", "", "other", "", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Int extends ConfigSchema {
        public static final int $stable = 0;
        private final Integer max;
        private final Integer min;

        /* JADX WARN: Multi-variable type inference failed */
        public Int() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ Int copy$default(Int r0, Integer num, Integer num2, int i, Object obj) {
            if ((i & 1) != 0) {
                num = r0.min;
            }
            if ((i & 2) != 0) {
                num2 = r0.max;
            }
            return r0.copy(num, num2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getMin() {
            return this.min;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getMax() {
            return this.max;
        }

        public final Int copy(Integer min, Integer max) {
            return new Int(min, max);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Int)) {
                return false;
            }
            Int r1 = (Int) other;
            return Intrinsics.areEqual(this.min, r1.min) && Intrinsics.areEqual(this.max, r1.max);
        }

        public int hashCode() {
            return ((this.min == null ? 0 : this.min.hashCode()) * 31) + (this.max != null ? this.max.hashCode() : 0);
        }

        public String toString() {
            return "Int(min=" + this.min + ", max=" + this.max + ")";
        }

        public Int(Integer min, Integer max) {
            super(null);
            this.min = min;
            this.max = max;
        }

        public /* synthetic */ Int(Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2);
        }

        public final Integer getMax() {
            return this.max;
        }

        public final Integer getMin() {
            return this.min;
        }
    }

    /* JADX INFO: compiled from: ConfigSchema.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/config/ConfigSchema$Double;", "Lcom/openminis/app/config/ConfigSchema;", "min", "", "max", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;)V", "getMin", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getMax", "component1", "component2", "copy", "(Ljava/lang/Double;Ljava/lang/Double;)Lcom/openminis/app/config/ConfigSchema$Double;", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Double extends ConfigSchema {
        public static final int $stable = 0;
        private final java.lang.Double max;
        private final java.lang.Double min;

        /* JADX WARN: Multi-variable type inference failed */
        public Double() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ Double copy$default(Double r0, java.lang.Double d, java.lang.Double d2, int i, Object obj) {
            if ((i & 1) != 0) {
                d = r0.min;
            }
            if ((i & 2) != 0) {
                d2 = r0.max;
            }
            return r0.copy(d, d2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.Double getMin() {
            return this.min;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.Double getMax() {
            return this.max;
        }

        public final Double copy(java.lang.Double min, java.lang.Double max) {
            return new Double(min, max);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Double)) {
                return false;
            }
            Double r1 = (Double) other;
            return Intrinsics.areEqual((Object) this.min, (Object) r1.min) && Intrinsics.areEqual((Object) this.max, (Object) r1.max);
        }

        public int hashCode() {
            return ((this.min == null ? 0 : this.min.hashCode()) * 31) + (this.max != null ? this.max.hashCode() : 0);
        }

        public String toString() {
            return "Double(min=" + this.min + ", max=" + this.max + ")";
        }

        public Double(java.lang.Double min, java.lang.Double max) {
            super(null);
            this.min = min;
            this.max = max;
        }

        public /* synthetic */ Double(java.lang.Double d, java.lang.Double d2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : d, (i & 2) != 0 ? null : d2);
        }

        public final java.lang.Double getMax() {
            return this.max;
        }

        public final java.lang.Double getMin() {
            return this.min;
        }
    }

    /* JADX INFO: compiled from: ConfigSchema.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/config/ConfigSchema$Str;", "Lcom/openminis/app/config/ConfigSchema;", "maxLength", "", "regex", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;)V", "getMaxLength", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRegex", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/String;)Lcom/openminis/app/config/ConfigSchema$Str;", "equals", "", "other", "", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Str extends ConfigSchema {
        public static final int $stable = 0;
        private final Integer maxLength;
        private final String regex;

        /* JADX WARN: Multi-variable type inference failed */
        public Str() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ Str copy$default(Str str, Integer num, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                num = str.maxLength;
            }
            if ((i & 2) != 0) {
                str2 = str.regex;
            }
            return str.copy(num, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getMaxLength() {
            return this.maxLength;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getRegex() {
            return this.regex;
        }

        public final Str copy(Integer maxLength, String regex) {
            return new Str(maxLength, regex);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Str)) {
                return false;
            }
            Str str = (Str) other;
            return Intrinsics.areEqual(this.maxLength, str.maxLength) && Intrinsics.areEqual(this.regex, str.regex);
        }

        public int hashCode() {
            return ((this.maxLength == null ? 0 : this.maxLength.hashCode()) * 31) + (this.regex != null ? this.regex.hashCode() : 0);
        }

        public String toString() {
            return "Str(maxLength=" + this.maxLength + ", regex=" + this.regex + ")";
        }

        public Str(Integer maxLength, String regex) {
            super(null);
            this.maxLength = maxLength;
            this.regex = regex;
        }

        public /* synthetic */ Str(Integer num, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str);
        }

        public final Integer getMaxLength() {
            return this.maxLength;
        }

        public final String getRegex() {
            return this.regex;
        }
    }

    /* JADX INFO: compiled from: ConfigSchema.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/config/ConfigSchema$StrEnum;", "Lcom/openminis/app/config/ConfigSchema;", "cases", "", "", "<init>", "(Ljava/util/List;)V", "getCases", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class StrEnum extends ConfigSchema {
        public static final int $stable = 8;
        private final List<String> cases;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ StrEnum copy$default(StrEnum strEnum, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = strEnum.cases;
            }
            return strEnum.copy(list);
        }

        public final List<String> component1() {
            return this.cases;
        }

        public final StrEnum copy(List<String> cases) {
            Intrinsics.checkNotNullParameter(cases, "cases");
            return new StrEnum(cases);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StrEnum) && Intrinsics.areEqual(this.cases, ((StrEnum) other).cases);
        }

        public int hashCode() {
            return this.cases.hashCode();
        }

        public String toString() {
            return "StrEnum(cases=" + this.cases + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StrEnum(List<String> cases) {
            super(null);
            Intrinsics.checkNotNullParameter(cases, "cases");
            this.cases = cases;
        }

        public final List<String> getCases() {
            return this.cases;
        }
    }

    /* JADX INFO: compiled from: ConfigSchema.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/config/ConfigSchema$Path;", "Lcom/openminis/app/config/ConfigSchema;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Path extends ConfigSchema {
        public static final int $stable = 0;
        public static final Path INSTANCE = new Path();

        private Path() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ConfigSchema.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0001HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/config/ConfigSchema$Optional;", "Lcom/openminis/app/config/ConfigSchema;", "inner", "<init>", "(Lcom/openminis/app/config/ConfigSchema;)V", "getInner", "()Lcom/openminis/app/config/ConfigSchema;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Optional extends ConfigSchema {
        public static final int $stable = 0;
        private final ConfigSchema inner;

        public static /* synthetic */ Optional copy$default(Optional optional, ConfigSchema configSchema, int i, Object obj) {
            if ((i & 1) != 0) {
                configSchema = optional.inner;
            }
            return optional.copy(configSchema);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ConfigSchema getInner() {
            return this.inner;
        }

        public final Optional copy(ConfigSchema inner) {
            Intrinsics.checkNotNullParameter(inner, "inner");
            return new Optional(inner);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Optional) && Intrinsics.areEqual(this.inner, ((Optional) other).inner);
        }

        public int hashCode() {
            return this.inner.hashCode();
        }

        public String toString() {
            return "Optional(inner=" + this.inner + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Optional(ConfigSchema inner) {
            super(null);
            Intrinsics.checkNotNullParameter(inner, "inner");
            this.inner = inner;
        }

        public final ConfigSchema getInner() {
            return this.inner;
        }
    }

    /* JADX INFO: compiled from: ConfigSchema.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0001HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/config/ConfigSchema$Array;", "Lcom/openminis/app/config/ConfigSchema;", "inner", "<init>", "(Lcom/openminis/app/config/ConfigSchema;)V", "getInner", "()Lcom/openminis/app/config/ConfigSchema;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Array extends ConfigSchema {
        public static final int $stable = 0;
        private final ConfigSchema inner;

        public static /* synthetic */ Array copy$default(Array array, ConfigSchema configSchema, int i, Object obj) {
            if ((i & 1) != 0) {
                configSchema = array.inner;
            }
            return array.copy(configSchema);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ConfigSchema getInner() {
            return this.inner;
        }

        public final Array copy(ConfigSchema inner) {
            Intrinsics.checkNotNullParameter(inner, "inner");
            return new Array(inner);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Array) && Intrinsics.areEqual(this.inner, ((Array) other).inner);
        }

        public int hashCode() {
            return this.inner.hashCode();
        }

        public String toString() {
            return "Array(inner=" + this.inner + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Array(ConfigSchema inner) {
            super(null);
            Intrinsics.checkNotNullParameter(inner, "inner");
            this.inner = inner;
        }

        public final ConfigSchema getInner() {
            return this.inner;
        }
    }

    /* JADX INFO: compiled from: ConfigSchema.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/config/ConfigSchema$Json;", "Lcom/openminis/app/config/ConfigSchema;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Json extends ConfigSchema {
        public static final int $stable = 0;
        public static final Json INSTANCE = new Json();

        private Json() {
            super(null);
        }
    }

    public final String getHelpDescription() {
        String string;
        String string2;
        String string3;
        String string4;
        if (Intrinsics.areEqual(this, Bool.INSTANCE)) {
            return "bool";
        }
        String str = "+∞";
        String str2 = "-∞";
        if (this instanceof Int) {
            Integer min = ((Int) this).getMin();
            if (min != null && (string4 = min.toString()) != null) {
                str2 = string4;
            }
            Integer max = ((Int) this).getMax();
            if (max != null && (string3 = max.toString()) != null) {
                str = string3;
            }
            return "int (" + str2 + ".." + str + ")";
        }
        if (this instanceof Double) {
            java.lang.Double min2 = ((Double) this).getMin();
            if (min2 != null && (string2 = min2.toString()) != null) {
                str2 = string2;
            }
            java.lang.Double max2 = ((Double) this).getMax();
            if (max2 != null && (string = max2.toString()) != null) {
                str = string;
            }
            return "double (" + str2 + ".." + str + ")";
        }
        if (this instanceof Str) {
            StringBuilder $this$_get_helpDescription__u24lambda_u240 = new StringBuilder();
            $this$_get_helpDescription__u24lambda_u240.append("string");
            if (((Str) this).getMaxLength() != null) {
                $this$_get_helpDescription__u24lambda_u240.append(" max " + ((Str) this).getMaxLength() + " chars");
            }
            if (((Str) this).getRegex() != null) {
                $this$_get_helpDescription__u24lambda_u240.append(" /" + ((Str) this).getRegex() + "/");
            }
            return $this$_get_helpDescription__u24lambda_u240.toString();
        }
        if (this instanceof StrEnum) {
            return "one of: " + CollectionsKt.joinToString$default(((StrEnum) this).getCases(), ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null);
        }
        if (Intrinsics.areEqual(this, Path.INSTANCE)) {
            return "path";
        }
        if (this instanceof Optional) {
            return ((Optional) this).getInner().getHelpDescription() + "?";
        }
        if (this instanceof Array) {
            return "[" + ((Array) this).getInner().getHelpDescription() + "]";
        }
        if (Intrinsics.areEqual(this, Json.INSTANCE)) {
            return "json";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Type inference failed for: r2v17, types: [java.lang.Throwable] */
    public final void validate(ConfigValue value) throws ConfigError.InvalidValue, ConfigError.RegexMismatch, ConfigError.OutOfRange, ConfigError.TypeMismatch {
        List<ConfigValue> value2;
        String value3;
        String value4;
        double value5;
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this, Bool.INSTANCE)) {
            if (!(value instanceof ConfigValue.Bool)) {
                throw new ConfigError.TypeMismatch("bool");
            }
            return;
        }
        Regex regex = null;
        if (this instanceof Int) {
            ConfigValue.Int r0 = value instanceof ConfigValue.Int ? (ConfigValue.Int) value : null;
            if (r0 == null) {
                throw new ConfigError.TypeMismatch("int");
            }
            int value6 = r0.getValue();
            if (((Int) this).getMin() != null && value6 < ((Int) this).getMin().intValue()) {
                java.lang.Double dValueOf = java.lang.Double.valueOf(((Int) this).getMin().intValue());
                Integer max = ((Int) this).getMax();
                throw new ConfigError.OutOfRange(dValueOf, max != null ? java.lang.Double.valueOf(max.intValue()) : null);
            }
            if (((Int) this).getMax() == null || value6 <= ((Int) this).getMax().intValue()) {
                return;
            }
            Integer min = ((Int) this).getMin();
            throw new ConfigError.OutOfRange(min != null ? java.lang.Double.valueOf(min.intValue()) : null, java.lang.Double.valueOf(((Int) this).getMax().intValue()));
        }
        if (this instanceof Double) {
            if (value instanceof ConfigValue.Double) {
                value5 = ((ConfigValue.Double) value).getValue();
            } else {
                if (!(value instanceof ConfigValue.Int)) {
                    throw new ConfigError.TypeMismatch("double");
                }
                value5 = ((ConfigValue.Int) value).getValue();
            }
            if (((Double) this).getMin() != null && value5 < ((Double) this).getMin().doubleValue()) {
                throw new ConfigError.OutOfRange(((Double) this).getMin(), ((Double) this).getMax());
            }
            if (((Double) this).getMax() != null && value5 > ((Double) this).getMax().doubleValue()) {
                throw new ConfigError.OutOfRange(((Double) this).getMin(), ((Double) this).getMax());
            }
            return;
        }
        if (this instanceof Str) {
            ConfigValue.Str str = value instanceof ConfigValue.Str ? (ConfigValue.Str) value : null;
            if (str == null || (value4 = str.getValue()) == null) {
                throw new ConfigError.TypeMismatch("string");
            }
            if (((Str) this).getMaxLength() != null && value4.length() > ((Str) this).getMaxLength().intValue()) {
                throw new ConfigError.InvalidValue("string longer than " + ((Str) this).getMaxLength() + " chars");
            }
            if (((Str) this).getRegex() != null) {
                try {
                    regex = new Regex(((Str) this).getRegex());
                } catch (Throwable th) {
                }
                if (regex != null && !regex.matches(value4)) {
                    throw new ConfigError.RegexMismatch(((Str) this).getRegex());
                }
                return;
            }
            return;
        }
        if (this instanceof StrEnum) {
            ConfigValue.Str str2 = value instanceof ConfigValue.Str ? (ConfigValue.Str) value : null;
            if (str2 == null || (value3 = str2.getValue()) == null) {
                throw new ConfigError.TypeMismatch("string");
            }
            if (!((StrEnum) this).getCases().contains(value3)) {
                throw new ConfigError.InvalidValue("must be one of: " + CollectionsKt.joinToString$default(((StrEnum) this).getCases(), ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null));
            }
            return;
        }
        if (Intrinsics.areEqual(this, Path.INSTANCE)) {
            if (!(value instanceof ConfigValue.Str)) {
                throw new ConfigError.TypeMismatch("path");
            }
            return;
        }
        if (this instanceof Optional) {
            if (value == ConfigValue.Null.INSTANCE) {
                return;
            }
            ((Optional) this).getInner().validate(value);
        } else {
            if (!(this instanceof Array)) {
                if (!Intrinsics.areEqual(this, Json.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                return;
            }
            ConfigValue.Arr arr = value instanceof ConfigValue.Arr ? (ConfigValue.Arr) value : null;
            if (arr == null || (value2 = arr.getValue()) == null) {
                throw new ConfigError.TypeMismatch("array");
            }
            Iterator<ConfigValue> it = value2.iterator();
            while (it.hasNext()) {
                ((Array) this).getInner().validate(it.next());
            }
        }
    }
}
