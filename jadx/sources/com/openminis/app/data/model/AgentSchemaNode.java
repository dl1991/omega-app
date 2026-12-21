package com.openminis.app.data.model;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.openminis.app.config.readable.ReadableCore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AgentToolDefinition.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0012\u0013\u0014\u0015\u0016B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u00012\b\u0010\r\u001a\u0004\u0018\u00010\u0001J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000f\u001a\u00020\u0005H\u0002R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0007\u0082\u0001\u0005\u0017\u0018\u0019\u001a\u001b¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/data/model/AgentSchemaNode;", "", "<init>", "()V", "description", "", "getDescription", "()Ljava/lang/String;", "toJsonSchema", "Lorg/json/JSONObject;", "gemini", "", "coerce", "value", "parseJsonOrNull", "s", "estimationText", "getEstimationText", "Str", "Integer", "Bool", "Arr", "Obj", "Lcom/openminis/app/data/model/AgentSchemaNode$Arr;", "Lcom/openminis/app/data/model/AgentSchemaNode$Bool;", "Lcom/openminis/app/data/model/AgentSchemaNode$Integer;", "Lcom/openminis/app/data/model/AgentSchemaNode$Obj;", "Lcom/openminis/app/data/model/AgentSchemaNode$Str;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AgentSchemaNode {
    public static final int $stable = 0;

    public /* synthetic */ AgentSchemaNode(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getDescription();

    private AgentSchemaNode() {
    }

    /* JADX INFO: compiled from: AgentToolDefinition.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/data/model/AgentSchemaNode$Str;", "Lcom/openminis/app/data/model/AgentSchemaNode;", "description", "", "enumValues", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getDescription", "()Ljava/lang/String;", "getEnumValues", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Str extends AgentSchemaNode {
        public static final int $stable = 8;
        private final String description;
        private final List<String> enumValues;

        /* JADX WARN: Multi-variable type inference failed */
        public Str() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Str copy$default(Str str, String str2, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str2 = str.description;
            }
            if ((i & 2) != 0) {
                list = str.enumValues;
            }
            return str.copy(str2, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        public final List<String> component2() {
            return this.enumValues;
        }

        public final Str copy(String description, List<String> enumValues) {
            return new Str(description, enumValues);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Str)) {
                return false;
            }
            Str str = (Str) other;
            return Intrinsics.areEqual(this.description, str.description) && Intrinsics.areEqual(this.enumValues, str.enumValues);
        }

        public int hashCode() {
            return ((this.description == null ? 0 : this.description.hashCode()) * 31) + (this.enumValues != null ? this.enumValues.hashCode() : 0);
        }

        public String toString() {
            return "Str(description=" + this.description + ", enumValues=" + this.enumValues + ")";
        }

        public Str(String description, List<String> list) {
            super(null);
            this.description = description;
            this.enumValues = list;
        }

        public /* synthetic */ Str(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : list);
        }

        @Override // com.openminis.app.data.model.AgentSchemaNode
        public String getDescription() {
            return this.description;
        }

        public final List<String> getEnumValues() {
            return this.enumValues;
        }
    }

    /* JADX INFO: compiled from: AgentToolDefinition.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/data/model/AgentSchemaNode$Integer;", "Lcom/openminis/app/data/model/AgentSchemaNode;", "description", "", "<init>", "(Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Integer extends AgentSchemaNode {
        public static final int $stable = 0;
        private final String description;

        /* JADX WARN: Multi-variable type inference failed */
        public Integer() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ Integer copy$default(Integer integer, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = integer.description;
            }
            return integer.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        public final Integer copy(String description) {
            return new Integer(description);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Integer) && Intrinsics.areEqual(this.description, ((Integer) other).description);
        }

        public int hashCode() {
            if (this.description == null) {
                return 0;
            }
            return this.description.hashCode();
        }

        public String toString() {
            return "Integer(description=" + this.description + ")";
        }

        public Integer(String description) {
            super(null);
            this.description = description;
        }

        public /* synthetic */ Integer(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        @Override // com.openminis.app.data.model.AgentSchemaNode
        public String getDescription() {
            return this.description;
        }
    }

    /* JADX INFO: compiled from: AgentToolDefinition.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/data/model/AgentSchemaNode$Bool;", "Lcom/openminis/app/data/model/AgentSchemaNode;", "description", "", "<init>", "(Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Bool extends AgentSchemaNode {
        public static final int $stable = 0;
        private final String description;

        /* JADX WARN: Multi-variable type inference failed */
        public Bool() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ Bool copy$default(Bool bool, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bool.description;
            }
            return bool.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        public final Bool copy(String description) {
            return new Bool(description);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Bool) && Intrinsics.areEqual(this.description, ((Bool) other).description);
        }

        public int hashCode() {
            if (this.description == null) {
                return 0;
            }
            return this.description.hashCode();
        }

        public String toString() {
            return "Bool(description=" + this.description + ")";
        }

        public Bool(String description) {
            super(null);
            this.description = description;
        }

        public /* synthetic */ Bool(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        @Override // com.openminis.app.data.model.AgentSchemaNode
        public String getDescription() {
            return this.description;
        }
    }

    /* JADX INFO: compiled from: AgentToolDefinition.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0001HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ<\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/data/model/AgentSchemaNode$Arr;", "Lcom/openminis/app/data/model/AgentSchemaNode;", "description", "", "items", "minItems", "", "maxItems", "<init>", "(Ljava/lang/String;Lcom/openminis/app/data/model/AgentSchemaNode;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getDescription", "()Ljava/lang/String;", "getItems", "()Lcom/openminis/app/data/model/AgentSchemaNode;", "getMinItems", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMaxItems", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Lcom/openminis/app/data/model/AgentSchemaNode;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/openminis/app/data/model/AgentSchemaNode$Arr;", "equals", "", "other", "", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Arr extends AgentSchemaNode {
        public static final int $stable = 0;
        private final String description;
        private final AgentSchemaNode items;
        private final java.lang.Integer maxItems;
        private final java.lang.Integer minItems;

        public static /* synthetic */ Arr copy$default(Arr arr, String str, AgentSchemaNode agentSchemaNode, java.lang.Integer num, java.lang.Integer num2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = arr.description;
            }
            if ((i & 2) != 0) {
                agentSchemaNode = arr.items;
            }
            if ((i & 4) != 0) {
                num = arr.minItems;
            }
            if ((i & 8) != 0) {
                num2 = arr.maxItems;
            }
            return arr.copy(str, agentSchemaNode, num, num2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final AgentSchemaNode getItems() {
            return this.items;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final java.lang.Integer getMinItems() {
            return this.minItems;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final java.lang.Integer getMaxItems() {
            return this.maxItems;
        }

        public final Arr copy(String description, AgentSchemaNode items, java.lang.Integer minItems, java.lang.Integer maxItems) {
            Intrinsics.checkNotNullParameter(items, "items");
            return new Arr(description, items, minItems, maxItems);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Arr)) {
                return false;
            }
            Arr arr = (Arr) other;
            return Intrinsics.areEqual(this.description, arr.description) && Intrinsics.areEqual(this.items, arr.items) && Intrinsics.areEqual(this.minItems, arr.minItems) && Intrinsics.areEqual(this.maxItems, arr.maxItems);
        }

        public int hashCode() {
            return ((((((this.description == null ? 0 : this.description.hashCode()) * 31) + this.items.hashCode()) * 31) + (this.minItems == null ? 0 : this.minItems.hashCode())) * 31) + (this.maxItems != null ? this.maxItems.hashCode() : 0);
        }

        public String toString() {
            return "Arr(description=" + this.description + ", items=" + this.items + ", minItems=" + this.minItems + ", maxItems=" + this.maxItems + ")";
        }

        public /* synthetic */ Arr(String str, AgentSchemaNode agentSchemaNode, java.lang.Integer num, java.lang.Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, agentSchemaNode, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : num2);
        }

        @Override // com.openminis.app.data.model.AgentSchemaNode
        public String getDescription() {
            return this.description;
        }

        public final AgentSchemaNode getItems() {
            return this.items;
        }

        public final java.lang.Integer getMinItems() {
            return this.minItems;
        }

        public final java.lang.Integer getMaxItems() {
            return this.maxItems;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Arr(String description, AgentSchemaNode items, java.lang.Integer minItems, java.lang.Integer maxItems) {
            super(null);
            Intrinsics.checkNotNullParameter(items, "items");
            this.description = description;
            this.items = items;
            this.minItems = minItems;
            this.maxItems = maxItems;
        }
    }

    /* JADX INFO: compiled from: AgentToolDefinition.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00060\u0005HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003JA\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u001a\b\u0002\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR#\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/data/model/AgentSchemaNode$Obj;", "Lcom/openminis/app/data/model/AgentSchemaNode;", "description", "", "properties", "", "Lkotlin/Pair;", "required", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getDescription", "()Ljava/lang/String;", "getProperties", "()Ljava/util/List;", "getRequired", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Obj extends AgentSchemaNode {
        public static final int $stable = 8;
        private final String description;
        private final List<Pair<String, AgentSchemaNode>> properties;
        private final List<String> required;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Obj copy$default(Obj obj, String str, List list, List list2, int i, Object obj2) {
            if ((i & 1) != 0) {
                str = obj.description;
            }
            if ((i & 2) != 0) {
                list = obj.properties;
            }
            if ((i & 4) != 0) {
                list2 = obj.required;
            }
            return obj.copy(str, list, list2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        public final List<Pair<String, AgentSchemaNode>> component2() {
            return this.properties;
        }

        public final List<String> component3() {
            return this.required;
        }

        public final Obj copy(String description, List<? extends Pair<String, ? extends AgentSchemaNode>> properties, List<String> required) {
            Intrinsics.checkNotNullParameter(properties, "properties");
            Intrinsics.checkNotNullParameter(required, "required");
            return new Obj(description, properties, required);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Obj)) {
                return false;
            }
            Obj obj = (Obj) other;
            return Intrinsics.areEqual(this.description, obj.description) && Intrinsics.areEqual(this.properties, obj.properties) && Intrinsics.areEqual(this.required, obj.required);
        }

        public int hashCode() {
            return ((((this.description == null ? 0 : this.description.hashCode()) * 31) + this.properties.hashCode()) * 31) + this.required.hashCode();
        }

        public String toString() {
            return "Obj(description=" + this.description + ", properties=" + this.properties + ", required=" + this.required + ")";
        }

        public /* synthetic */ Obj(String str, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, list, (i & 4) != 0 ? CollectionsKt.emptyList() : list2);
        }

        @Override // com.openminis.app.data.model.AgentSchemaNode
        public String getDescription() {
            return this.description;
        }

        public final List<Pair<String, AgentSchemaNode>> getProperties() {
            return this.properties;
        }

        public final List<String> getRequired() {
            return this.required;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Obj(String description, List<? extends Pair<String, ? extends AgentSchemaNode>> properties, List<String> required) {
            super(null);
            Intrinsics.checkNotNullParameter(properties, "properties");
            Intrinsics.checkNotNullParameter(required, "required");
            this.description = description;
            this.properties = properties;
            this.required = required;
        }
    }

    private static final String toJsonSchema$t(boolean $gemini, String s) {
        if (!$gemini) {
            return s;
        }
        String upperCase = s.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0079  */
    /* JADX WARN: Code duplicated, block: B:20:0x0083  */
    /* JADX WARN: Code duplicated, block: B:23:0x0090  */
    public final JSONObject toJsonSchema(boolean gemini) throws JSONException {
        String it;
        List<String> enumValues;
        JSONObject o = new JSONObject();
        if (this instanceof Str) {
            o.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, toJsonSchema$t(gemini, "string"));
            if (gemini) {
                List<String> enumValues2 = ((Str) this).getEnumValues();
                if (enumValues2 == null || enumValues2.isEmpty()) {
                    it = ((Str) this).getDescription();
                    if (it != null) {
                        o.put("description", it);
                    }
                    enumValues = ((Str) this).getEnumValues();
                    if (enumValues != null) {
                        o.put("enum", new JSONArray((Collection) enumValues));
                    }
                } else {
                    String description = ((Str) this).getDescription();
                    if (description == null) {
                        description = "";
                    }
                    o.put("description", description + " (values: " + CollectionsKt.joinToString$default(((Str) this).getEnumValues(), ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null) + ")");
                }
            } else {
                it = ((Str) this).getDescription();
                if (it != null) {
                    o.put("description", it);
                }
                enumValues = ((Str) this).getEnumValues();
                if (enumValues != null) {
                    o.put("enum", new JSONArray((Collection) enumValues));
                }
            }
        } else if (this instanceof Integer) {
            o.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, toJsonSchema$t(gemini, "integer"));
            String it2 = ((Integer) this).getDescription();
            if (it2 != null) {
                o.put("description", it2);
            }
        } else if (this instanceof Bool) {
            o.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, toJsonSchema$t(gemini, "boolean"));
            String it3 = ((Bool) this).getDescription();
            if (it3 != null) {
                o.put("description", it3);
            }
        } else if (this instanceof Arr) {
            o.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, toJsonSchema$t(gemini, "array"));
            String it4 = ((Arr) this).getDescription();
            if (it4 != null) {
                o.put("description", it4);
            }
            o.put("items", ((Arr) this).getItems().toJsonSchema(gemini));
            if (!gemini) {
                java.lang.Integer minItems = ((Arr) this).getMinItems();
                if (minItems != null) {
                    o.put("minItems", minItems.intValue());
                }
                java.lang.Integer maxItems = ((Arr) this).getMaxItems();
                if (maxItems != null) {
                    o.put("maxItems", maxItems.intValue());
                }
            }
        } else {
            if (!(this instanceof Obj)) {
                throw new NoWhenBranchMatchedException();
            }
            o.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, toJsonSchema$t(gemini, "object"));
            String it5 = ((Obj) this).getDescription();
            if (it5 != null) {
                o.put("description", it5);
            }
            JSONObject props = new JSONObject();
            for (Pair<String, AgentSchemaNode> pair : ((Obj) this).getProperties()) {
                String name = pair.component1();
                AgentSchemaNode node = pair.component2();
                props.put(name, node.toJsonSchema(gemini));
            }
            o.put("properties", props);
            if (!((Obj) this).getRequired().isEmpty()) {
                o.put("required", new JSONArray((Collection) ((Obj) this).getRequired()));
            }
        }
        return o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v18, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r5v4 */
    public final Object coerce(Object value) throws JSONException {
        JSONObject obj;
        Object v;
        Object c;
        Object obj2 = null;
        if (this instanceof Arr) {
            if (value instanceof JSONArray) {
                obj2 = (JSONArray) value;
            } else if (value instanceof String) {
                Object jsonOrNull = parseJsonOrNull((String) value);
                if (jsonOrNull instanceof JSONArray) {
                    obj2 = (JSONArray) jsonOrNull;
                }
            }
            ?? r2 = obj2;
            if (r2 != 0) {
                boolean changed = r2 != value;
                Iterable $this$map$iv = RangesKt.until(0, r2.length());
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                Iterator<java.lang.Integer> it = $this$map$iv.iterator();
                while (it.hasNext()) {
                    int item$iv$iv = ((IntIterator) it).nextInt();
                    Object item = r2.opt(item$iv$iv);
                    Object it2 = ((Arr) this).getItems().coerce(item);
                    if (it2 != item) {
                        changed = true;
                    }
                    destination$iv$iv.add(it2);
                }
                List mapped = (List) destination$iv$iv;
                if (changed) {
                    return new JSONArray((Collection) mapped);
                }
            }
        } else if (this instanceof Obj) {
            if (value instanceof JSONObject) {
                obj = (JSONObject) value;
            } else if (value instanceof String) {
                Object jsonOrNull2 = parseJsonOrNull((String) value);
                obj = jsonOrNull2 instanceof JSONObject ? (JSONObject) jsonOrNull2 : null;
            } else {
                obj = null;
            }
            if (obj != null) {
                obj2 = obj != value ? obj : null;
                ?? jSONObject = obj2;
                for (Pair<String, AgentSchemaNode> pair : ((Obj) this).getProperties()) {
                    String name = pair.component1();
                    AgentSchemaNode node = pair.component2();
                    if (obj.has(name) && (c = node.coerce((v = obj.opt(name)))) != v) {
                        if (jSONObject == 0) {
                            jSONObject = new JSONObject(obj.toString());
                        }
                        jSONObject.put(name, c);
                    }
                }
                if (jSONObject != 0) {
                    return jSONObject;
                }
            }
        }
        return value;
    }

    private final Object parseJsonOrNull(String s) {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        String t = StringsKt.trim((CharSequence) s).toString();
        if (StringsKt.startsWith$default(t, "[", false, 2, (Object) null)) {
            try {
                Result.Companion companion = Result.INSTANCE;
                AgentSchemaNode agentSchemaNode = this;
                objM13175constructorimpl = Result.m13175constructorimpl(new JSONArray(t));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                return null;
            }
            return objM13175constructorimpl;
        }
        if (!StringsKt.startsWith$default(t, "{", false, 2, (Object) null)) {
            return null;
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            AgentSchemaNode agentSchemaNode2 = this;
            objM13175constructorimpl2 = Result.m13175constructorimpl(new JSONObject(t));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
            return null;
        }
        return objM13175constructorimpl2;
    }

    public final String getEstimationText() {
        if (this instanceof Str) {
            String[] strArr = new String[2];
            strArr[0] = ((Str) this).getDescription();
            List<String> enumValues = ((Str) this).getEnumValues();
            strArr[1] = enumValues != null ? CollectionsKt.joinToString$default(enumValues, StringUtils.SPACE, null, null, 0, null, null, 62, null) : null;
            return CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), StringUtils.SPACE, null, null, 0, null, null, 62, null);
        }
        if (this instanceof Integer) {
            String description = ((Integer) this).getDescription();
            return description == null ? "" : description;
        }
        if (this instanceof Bool) {
            String description2 = ((Bool) this).getDescription();
            return description2 == null ? "" : description2;
        }
        if (this instanceof Arr) {
            String description3 = ((Arr) this).getDescription();
            return (description3 != null ? description3 : "") + StringUtils.SPACE + ((Arr) this).getItems().getEstimationText();
        }
        if (!(this instanceof Obj)) {
            throw new NoWhenBranchMatchedException();
        }
        String description4 = ((Obj) this).getDescription();
        return (description4 != null ? description4 : "") + StringUtils.SPACE + CollectionsKt.joinToString$default(((Obj) this).getProperties(), StringUtils.SPACE, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.model.AgentSchemaNode$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AgentSchemaNode._get_estimationText_$lambda$12((Pair) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence _get_estimationText_$lambda$12(Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        String name = (String) pair.component1();
        AgentSchemaNode node = (AgentSchemaNode) pair.component2();
        return name + StringUtils.SPACE + node.getEstimationText();
    }
}
