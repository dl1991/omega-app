package com.openminis.app.config;

import androidx.autofill.HintConstants;
import androidx.collection.SieveCacheKt;
import com.openminis.app.ui.chat.ToolTextTail;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.codec.language.bm.Languages;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: compiled from: ConfigValue.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00122\u00020\u0001:\b\u000b\f\r\u000e\u000f\u0010\u0011\u0012B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\u0000J\u0006\u0010\t\u001a\u00020\u0005J\b\u0010\n\u001a\u00020\u0001H\u0002R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0007\u0013\u0014\u0015\u0016\u0017\u0018\u0019¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/config/ConfigValue;", "", "<init>", "()V", "displayString", "", "getDisplayString", "()Ljava/lang/String;", "redactingSecrets", "jsonString", "toJsonAny", "Bool", "Int", "Double", "Str", "Arr", "Obj", "Null", "Companion", "Lcom/openminis/app/config/ConfigValue$Arr;", "Lcom/openminis/app/config/ConfigValue$Bool;", "Lcom/openminis/app/config/ConfigValue$Double;", "Lcom/openminis/app/config/ConfigValue$Int;", "Lcom/openminis/app/config/ConfigValue$Null;", "Lcom/openminis/app/config/ConfigValue$Obj;", "Lcom/openminis/app/config/ConfigValue$Str;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class ConfigValue {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> SECRET_KEYS = SetsKt.setOf((Object[]) new String[]{"apiKey", "oauthToken", "manualOAuthToken", HintConstants.AUTOFILL_HINT_PASSWORD, "authKey"});

    public /* synthetic */ ConfigValue(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: ConfigValue.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/config/ConfigValue$Bool;", "Lcom/openminis/app/config/ConfigValue;", "value", "", "<init>", "(Z)V", "getValue", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Bool extends ConfigValue {
        public static final int $stable = 0;
        private final boolean value;

        public static /* synthetic */ Bool copy$default(Bool bool, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = bool.value;
            }
            return bool.copy(z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getValue() {
            return this.value;
        }

        public final Bool copy(boolean value) {
            return new Bool(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Bool) && this.value == ((Bool) other).value;
        }

        public int hashCode() {
            return Boolean.hashCode(this.value);
        }

        public String toString() {
            return "Bool(value=" + this.value + ")";
        }

        public Bool(boolean value) {
            super(null);
            this.value = value;
        }

        public final boolean getValue() {
            return this.value;
        }
    }

    private ConfigValue() {
    }

    /* JADX INFO: compiled from: ConfigValue.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/config/ConfigValue$Int;", "Lcom/openminis/app/config/ConfigValue;", "value", "", "<init>", "(I)V", "getValue", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Int extends ConfigValue {
        public static final int $stable = 0;
        private final int value;

        public static /* synthetic */ Int copy$default(Int r0, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = r0.value;
            }
            return r0.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getValue() {
            return this.value;
        }

        public final Int copy(int value) {
            return new Int(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Int) && this.value == ((Int) other).value;
        }

        public int hashCode() {
            return Integer.hashCode(this.value);
        }

        public String toString() {
            return "Int(value=" + this.value + ")";
        }

        public Int(int value) {
            super(null);
            this.value = value;
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: ConfigValue.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/config/ConfigValue$Double;", "Lcom/openminis/app/config/ConfigValue;", "value", "", "<init>", "(D)V", "getValue", "()D", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Double extends ConfigValue {
        public static final int $stable = 0;
        private final double value;

        public static /* synthetic */ Double copy$default(Double r0, double d, int i, Object obj) {
            if ((i & 1) != 0) {
                d = r0.value;
            }
            return r0.copy(d);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final double getValue() {
            return this.value;
        }

        public final Double copy(double value) {
            return new Double(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Double) && java.lang.Double.compare(this.value, ((Double) other).value) == 0;
        }

        public int hashCode() {
            return java.lang.Double.hashCode(this.value);
        }

        public String toString() {
            return "Double(value=" + this.value + ")";
        }

        public Double(double value) {
            super(null);
            this.value = value;
        }

        public final double getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: ConfigValue.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/config/ConfigValue$Str;", "Lcom/openminis/app/config/ConfigValue;", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Str extends ConfigValue {
        public static final int $stable = 0;
        private final String value;

        public static /* synthetic */ Str copy$default(Str str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str2 = str.value;
            }
            return str.copy(str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public final Str copy(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new Str(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Str) && Intrinsics.areEqual(this.value, ((Str) other).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return "Str(value=" + this.value + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Str(String value) {
            super(null);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: ConfigValue.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/config/ConfigValue$Arr;", "Lcom/openminis/app/config/ConfigValue;", "value", "", "<init>", "(Ljava/util/List;)V", "getValue", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Arr extends ConfigValue {
        public static final int $stable = 8;
        private final List<ConfigValue> value;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Arr copy$default(Arr arr, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = arr.value;
            }
            return arr.copy(list);
        }

        public final List<ConfigValue> component1() {
            return this.value;
        }

        public final Arr copy(List<? extends ConfigValue> value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new Arr(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Arr) && Intrinsics.areEqual(this.value, ((Arr) other).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return "Arr(value=" + this.value + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Arr(List<? extends ConfigValue> value) {
            super(null);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public final List<ConfigValue> getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: ConfigValue.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0003J\u001f\u0010\n\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/config/ConfigValue$Obj;", "Lcom/openminis/app/config/ConfigValue;", "value", "", "", "<init>", "(Ljava/util/Map;)V", "getValue", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Obj extends ConfigValue {
        public static final int $stable = 8;
        private final Map<String, ConfigValue> value;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Obj copy$default(Obj obj, Map map, int i, Object obj2) {
            if ((i & 1) != 0) {
                map = obj.value;
            }
            return obj.copy(map);
        }

        public final Map<String, ConfigValue> component1() {
            return this.value;
        }

        public final Obj copy(Map<String, ? extends ConfigValue> value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new Obj(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Obj) && Intrinsics.areEqual(this.value, ((Obj) other).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return "Obj(value=" + this.value + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Obj(Map<String, ? extends ConfigValue> value) {
            super(null);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public final Map<String, ConfigValue> getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: ConfigValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/config/ConfigValue$Null;", "Lcom/openminis/app/config/ConfigValue;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Null extends ConfigValue {
        public static final int $stable = 0;
        public static final Null INSTANCE = new Null();

        private Null() {
            super(null);
        }
    }

    public final String getDisplayString() {
        if (this instanceof Bool) {
            return ((Bool) this).getValue() ? "true" : "false";
        }
        if (this instanceof Int) {
            return String.valueOf(((Int) this).getValue());
        }
        if (this instanceof Double) {
            return String.valueOf(((Double) this).getValue());
        }
        if (this instanceof Str) {
            if (((Str) this).getValue().length() <= 80) {
                return "\"" + ((Str) this).getValue() + "\"";
            }
            return "\"" + StringsKt.take(((Str) this).getValue(), 60) + ToolTextTail.ELLIPSIS + StringsKt.takeLast(((Str) this).getValue(), 15) + "\"";
        }
        if ((this instanceof Arr) || (this instanceof Obj)) {
            return jsonString();
        }
        if (Intrinsics.areEqual(this, Null.INSTANCE)) {
            return AbstractJsonLexerKt.NULL;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final ConfigValue redactingSecrets() {
        if (this instanceof Obj) {
            LinkedHashMap out = new LinkedHashMap(((Obj) this).getValue().size());
            for (Map.Entry<String, ConfigValue> entry : ((Obj) this).getValue().entrySet()) {
                String k = entry.getKey();
                ConfigValue v = entry.getValue();
                if (SECRET_KEYS.contains(k) && (v instanceof Str)) {
                    if (!StringsKt.startsWith$default(((Str) v).getValue(), "$$", false, 2, (Object) null)) {
                        if (((Str) v).getValue().length() > 0) {
                            out.put(k, new Str("••• (hidden)"));
                        }
                    }
                }
                out.put(k, v.redactingSecrets());
            }
            return new Obj(out);
        }
        if (!(this instanceof Arr)) {
            return this;
        }
        Iterable $this$map$iv = ((Arr) this).getValue();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ConfigValue it = (ConfigValue) item$iv$iv;
            destination$iv$iv.add(it.redactingSecrets());
        }
        return new Arr((List) destination$iv$iv);
    }

    public final String jsonString() throws JSONException {
        String strQuote;
        Object any = toJsonAny();
        if (Intrinsics.areEqual(any, JSONObject.NULL)) {
            strQuote = AbstractJsonLexerKt.NULL;
        } else if (any instanceof JSONObject) {
            strQuote = ((JSONObject) any).toString();
        } else if (any instanceof JSONArray) {
            strQuote = ((JSONArray) any).toString();
        } else {
            strQuote = any instanceof String ? JSONObject.quote((String) any) : any.toString();
        }
        Intrinsics.checkNotNullExpressionValue(strQuote, "let(...)");
        return strQuote;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r0v11, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.lang.Double] */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v27, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object] */
    private final Object toJsonAny() throws JSONException {
        Object jSONObject;
        if (this instanceof Bool) {
            jSONObject = Boolean.valueOf(((Bool) this).getValue());
        } else if (this instanceof Int) {
            jSONObject = Integer.valueOf(((Int) this).getValue());
        } else if (this instanceof Double) {
            jSONObject = java.lang.Double.valueOf(((Double) this).getValue());
        } else if (this instanceof Str) {
            jSONObject = ((Str) this).getValue();
        } else if (this instanceof Arr) {
            jSONObject = new JSONArray();
            for (ConfigValue v : ((Arr) this).getValue()) {
                Object a = v.toJsonAny();
                if (a == JSONObject.NULL) {
                    jSONObject.put(JSONObject.NULL);
                } else {
                    jSONObject.put(a);
                }
            }
        } else if (this instanceof Obj) {
            jSONObject = new JSONObject();
            for (Map.Entry<String, ConfigValue> entry : ((Obj) this).getValue().entrySet()) {
                String k = entry.getKey();
                ConfigValue v2 = entry.getValue();
                Object a2 = v2.toJsonAny();
                jSONObject.put(k, a2 == JSONObject.NULL ? JSONObject.NULL : a2);
            }
        } else {
            if (!Intrinsics.areEqual(this, Null.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            jSONObject = JSONObject.NULL;
        }
        Intrinsics.checkNotNull(jSONObject);
        return jSONObject;
    }

    /* JADX INFO: compiled from: ConfigValue.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u0006J\u0012\u0010\f\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0002R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/config/ConfigValue$Companion;", "", "<init>", "()V", "SECRET_KEYS", "", "", "getSECRET_KEYS", "()Ljava/util/Set;", "decode", "Lcom/openminis/app/config/ConfigValue;", "json", "fromJsonAny", Languages.ANY, "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Set<String> getSECRET_KEYS() {
            return ConfigValue.SECRET_KEYS;
        }

        public final ConfigValue decode(String json) {
            Intrinsics.checkNotNullParameter(json, "json");
            try {
                JSONTokener tokener = new JSONTokener(json);
                Object value = tokener.nextValue();
                if (tokener.nextClean() != 0) {
                    return null;
                }
                return fromJsonAny(value);
            } catch (Throwable th) {
                return null;
            }
        }

        private final ConfigValue fromJsonAny(Object any) {
            if (any == null || Intrinsics.areEqual(any, JSONObject.NULL)) {
                return Null.INSTANCE;
            }
            if (any instanceof Boolean) {
                return new Bool(((Boolean) any).booleanValue());
            }
            if (any instanceof Integer) {
                return new Int(((Number) any).intValue());
            }
            if (any instanceof Long) {
                long jLongValue = ((Number) any).longValue();
                boolean z = false;
                if (SieveCacheKt.NodeMetaAndPreviousMask <= jLongValue && jLongValue < 2147483648L) {
                    z = true;
                }
                return z ? new Int((int) ((Number) any).longValue()) : new Double(((Number) any).longValue());
            }
            if ((any instanceof java.lang.Double) || (any instanceof Float)) {
                Intrinsics.checkNotNull(any, "null cannot be cast to non-null type kotlin.Number");
                return new Double(((Number) any).doubleValue());
            }
            if (any instanceof String) {
                return new Str((String) any);
            }
            if (any instanceof JSONArray) {
                ArrayList out = new ArrayList(((JSONArray) any).length());
                int length = ((JSONArray) any).length();
                for (int i = 0; i < length; i++) {
                    out.add(fromJsonAny(((JSONArray) any).opt(i)));
                }
                return new Arr(out);
            }
            if (any instanceof JSONObject) {
                LinkedHashMap out2 = new LinkedHashMap(((JSONObject) any).length());
                Iterator<String> itKeys = ((JSONObject) any).keys();
                while (itKeys.hasNext()) {
                    String k = itKeys.next();
                    out2.put(k, fromJsonAny(((JSONObject) any).opt(k)));
                }
                return new Obj(out2);
            }
            return Null.INSTANCE;
        }
    }
}
