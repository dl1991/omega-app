package com.openminis.app.config.readable;

import androidx.autofill.HintConstants;
import androidx.webkit.Profile;
import com.openminis.app.config.ConfigValue;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConfigReadable.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u000e\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u000e\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f¨\u0006 "}, d2 = {"Lcom/openminis/app/config/readable/ConfigValueFormatter;", "", "<init>", "()V", "Generic", "Bool", "EnumLabels", "Number", "Text", "LongText", "Url", "Image", "Secret", "Ref", "RefList", "StringList", "Custom", "Sentence", "Lcom/openminis/app/config/readable/ConfigValueFormatter$Bool;", "Lcom/openminis/app/config/readable/ConfigValueFormatter$Custom;", "Lcom/openminis/app/config/readable/ConfigValueFormatter$EnumLabels;", "Lcom/openminis/app/config/readable/ConfigValueFormatter$Generic;", "Lcom/openminis/app/config/readable/ConfigValueFormatter$Image;", "Lcom/openminis/app/config/readable/ConfigValueFormatter$LongText;", "Lcom/openminis/app/config/readable/ConfigValueFormatter$Number;", "Lcom/openminis/app/config/readable/ConfigValueFormatter$Ref;", "Lcom/openminis/app/config/readable/ConfigValueFormatter$RefList;", "Lcom/openminis/app/config/readable/ConfigValueFormatter$Secret;", "Lcom/openminis/app/config/readable/ConfigValueFormatter$Sentence;", "Lcom/openminis/app/config/readable/ConfigValueFormatter$StringList;", "Lcom/openminis/app/config/readable/ConfigValueFormatter$Text;", "Lcom/openminis/app/config/readable/ConfigValueFormatter$Url;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class ConfigValueFormatter {
    public static final int $stable = 0;

    public /* synthetic */ ConfigValueFormatter(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ConfigValueFormatter() {
    }

    /* JADX INFO: compiled from: ConfigReadable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/config/readable/ConfigValueFormatter$Generic;", "Lcom/openminis/app/config/readable/ConfigValueFormatter;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Generic extends ConfigValueFormatter {
        public static final int $stable = 0;
        public static final Generic INSTANCE = new Generic();

        private Generic() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ConfigReadable.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/config/readable/ConfigValueFormatter$Bool;", "Lcom/openminis/app/config/readable/ConfigValueFormatter;", "on", "", "off", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getOn", "()Ljava/lang/String;", "getOff", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Bool extends ConfigValueFormatter {
        public static final int $stable = 0;
        private final String off;
        private final String on;

        /* JADX WARN: Multi-variable type inference failed */
        public Bool() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ Bool copy$default(Bool bool, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bool.on;
            }
            if ((i & 2) != 0) {
                str2 = bool.off;
            }
            return bool.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOn() {
            return this.on;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getOff() {
            return this.off;
        }

        public final Bool copy(String on, String off) {
            Intrinsics.checkNotNullParameter(on, "on");
            Intrinsics.checkNotNullParameter(off, "off");
            return new Bool(on, off);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Bool)) {
                return false;
            }
            Bool bool = (Bool) other;
            return Intrinsics.areEqual(this.on, bool.on) && Intrinsics.areEqual(this.off, bool.off);
        }

        public int hashCode() {
            return (this.on.hashCode() * 31) + this.off.hashCode();
        }

        public String toString() {
            return "Bool(on=" + this.on + ", off=" + this.off + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bool(String on, String off) {
            super(null);
            Intrinsics.checkNotNullParameter(on, "on");
            Intrinsics.checkNotNullParameter(off, "off");
            this.on = on;
            this.off = off;
        }

        public /* synthetic */ Bool(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "On" : str, (i & 2) != 0 ? "Off" : str2);
        }

        public final String getOff() {
            return this.off;
        }

        public final String getOn() {
            return this.on;
        }
    }

    /* JADX INFO: compiled from: ConfigReadable.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u001f\u0010\n\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/config/readable/ConfigValueFormatter$EnumLabels;", "Lcom/openminis/app/config/readable/ConfigValueFormatter;", "labels", "", "", "<init>", "(Ljava/util/Map;)V", "getLabels", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class EnumLabels extends ConfigValueFormatter {
        public static final int $stable = 8;
        private final Map<String, String> labels;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ EnumLabels copy$default(EnumLabels enumLabels, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                map = enumLabels.labels;
            }
            return enumLabels.copy(map);
        }

        public final Map<String, String> component1() {
            return this.labels;
        }

        public final EnumLabels copy(Map<String, String> labels) {
            Intrinsics.checkNotNullParameter(labels, "labels");
            return new EnumLabels(labels);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EnumLabels) && Intrinsics.areEqual(this.labels, ((EnumLabels) other).labels);
        }

        public int hashCode() {
            return this.labels.hashCode();
        }

        public String toString() {
            return "EnumLabels(labels=" + this.labels + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EnumLabels(Map<String, String> labels) {
            super(null);
            Intrinsics.checkNotNullParameter(labels, "labels");
            this.labels = labels;
        }

        public final Map<String, String> getLabels() {
            return this.labels;
        }
    }

    /* JADX INFO: compiled from: ConfigReadable.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/config/readable/ConfigValueFormatter$Number;", "Lcom/openminis/app/config/readable/ConfigValueFormatter;", "unit", "Lcom/openminis/app/config/readable/NumberUnit;", "zero", "", "<init>", "(Lcom/openminis/app/config/readable/NumberUnit;Ljava/lang/String;)V", "getUnit", "()Lcom/openminis/app/config/readable/NumberUnit;", "getZero", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Number extends ConfigValueFormatter {
        public static final int $stable = 0;
        private final NumberUnit unit;
        private final String zero;

        /* JADX WARN: Multi-variable type inference failed */
        public Number() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ Number copy$default(Number number, NumberUnit numberUnit, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                numberUnit = number.unit;
            }
            if ((i & 2) != 0) {
                str = number.zero;
            }
            return number.copy(numberUnit, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final NumberUnit getUnit() {
            return this.unit;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getZero() {
            return this.zero;
        }

        public final Number copy(NumberUnit unit, String zero) {
            Intrinsics.checkNotNullParameter(unit, "unit");
            return new Number(unit, zero);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Number)) {
                return false;
            }
            Number number = (Number) other;
            return this.unit == number.unit && Intrinsics.areEqual(this.zero, number.zero);
        }

        public int hashCode() {
            return (this.unit.hashCode() * 31) + (this.zero == null ? 0 : this.zero.hashCode());
        }

        public String toString() {
            return "Number(unit=" + this.unit + ", zero=" + this.zero + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Number(NumberUnit unit, String zero) {
            super(null);
            Intrinsics.checkNotNullParameter(unit, "unit");
            this.unit = unit;
            this.zero = zero;
        }

        public /* synthetic */ Number(NumberUnit numberUnit, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? NumberUnit.PLAIN : numberUnit, (i & 2) != 0 ? null : str);
        }

        public final NumberUnit getUnit() {
            return this.unit;
        }

        public final String getZero() {
            return this.zero;
        }
    }

    /* JADX INFO: compiled from: ConfigReadable.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/config/readable/ConfigValueFormatter$Text;", "Lcom/openminis/app/config/readable/ConfigValueFormatter;", "preview", "", "empty", "", "<init>", "(ILjava/lang/String;)V", "getPreview", "()I", "getEmpty", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Text extends ConfigValueFormatter {
        public static final int $stable = 0;
        private final String empty;
        private final int preview;

        /* JADX WARN: Multi-variable type inference failed */
        public Text() {
            this(0, null, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ Text copy$default(Text text, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = text.preview;
            }
            if ((i2 & 2) != 0) {
                str = text.empty;
            }
            return text.copy(i, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getPreview() {
            return this.preview;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getEmpty() {
            return this.empty;
        }

        public final Text copy(int preview, String empty) {
            Intrinsics.checkNotNullParameter(empty, "empty");
            return new Text(preview, empty);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Text)) {
                return false;
            }
            Text text = (Text) other;
            return this.preview == text.preview && Intrinsics.areEqual(this.empty, text.empty);
        }

        public int hashCode() {
            return (Integer.hashCode(this.preview) * 31) + this.empty.hashCode();
        }

        public String toString() {
            return "Text(preview=" + this.preview + ", empty=" + this.empty + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Text(int preview, String empty) {
            super(null);
            Intrinsics.checkNotNullParameter(empty, "empty");
            this.preview = preview;
            this.empty = empty;
        }

        public /* synthetic */ Text(int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 40 : i, (i2 & 2) != 0 ? "(empty)" : str);
        }

        public final String getEmpty() {
            return this.empty;
        }

        public final int getPreview() {
            return this.preview;
        }
    }

    /* JADX INFO: compiled from: ConfigReadable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/config/readable/ConfigValueFormatter$LongText;", "Lcom/openminis/app/config/readable/ConfigValueFormatter;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class LongText extends ConfigValueFormatter {
        public static final int $stable = 0;
        public static final LongText INSTANCE = new LongText();

        private LongText() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ConfigReadable.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/config/readable/ConfigValueFormatter$Url;", "Lcom/openminis/app/config/readable/ConfigValueFormatter;", "empty", "", "<init>", "(Ljava/lang/String;)V", "getEmpty", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Url extends ConfigValueFormatter {
        public static final int $stable = 0;
        private final String empty;

        /* JADX WARN: Multi-variable type inference failed */
        public Url() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ Url copy$default(Url url, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = url.empty;
            }
            return url.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getEmpty() {
            return this.empty;
        }

        public final Url copy(String empty) {
            Intrinsics.checkNotNullParameter(empty, "empty");
            return new Url(empty);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Url) && Intrinsics.areEqual(this.empty, ((Url) other).empty);
        }

        public int hashCode() {
            return this.empty.hashCode();
        }

        public String toString() {
            return "Url(empty=" + this.empty + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Url(String empty) {
            super(null);
            Intrinsics.checkNotNullParameter(empty, "empty");
            this.empty = empty;
        }

        public /* synthetic */ Url(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? Profile.DEFAULT_PROFILE_NAME : str);
        }

        public final String getEmpty() {
            return this.empty;
        }
    }

    /* JADX INFO: compiled from: ConfigReadable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/config/readable/ConfigValueFormatter$Image;", "Lcom/openminis/app/config/readable/ConfigValueFormatter;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Image extends ConfigValueFormatter {
        public static final int $stable = 0;
        public static final Image INSTANCE = new Image();

        private Image() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ConfigReadable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/config/readable/ConfigValueFormatter$Secret;", "Lcom/openminis/app/config/readable/ConfigValueFormatter;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Secret extends ConfigValueFormatter {
        public static final int $stable = 0;
        public static final Secret INSTANCE = new Secret();

        private Secret() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ConfigReadable.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/config/readable/ConfigValueFormatter$Ref;", "Lcom/openminis/app/config/readable/ConfigValueFormatter;", "kind", "Lcom/openminis/app/config/readable/ConfigRefKind;", "empty", "", "<init>", "(Lcom/openminis/app/config/readable/ConfigRefKind;Ljava/lang/String;)V", "getKind", "()Lcom/openminis/app/config/readable/ConfigRefKind;", "getEmpty", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Ref extends ConfigValueFormatter {
        public static final int $stable = 0;
        private final String empty;
        private final ConfigRefKind kind;

        public static /* synthetic */ Ref copy$default(Ref ref, ConfigRefKind configRefKind, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                configRefKind = ref.kind;
            }
            if ((i & 2) != 0) {
                str = ref.empty;
            }
            return ref.copy(configRefKind, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ConfigRefKind getKind() {
            return this.kind;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getEmpty() {
            return this.empty;
        }

        public final Ref copy(ConfigRefKind kind, String empty) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(empty, "empty");
            return new Ref(kind, empty);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Ref)) {
                return false;
            }
            Ref ref = (Ref) other;
            return Intrinsics.areEqual(this.kind, ref.kind) && Intrinsics.areEqual(this.empty, ref.empty);
        }

        public int hashCode() {
            return (this.kind.hashCode() * 31) + this.empty.hashCode();
        }

        public String toString() {
            return "Ref(kind=" + this.kind + ", empty=" + this.empty + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Ref(ConfigRefKind kind, String empty) {
            super(null);
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(empty, "empty");
            this.kind = kind;
            this.empty = empty;
        }

        public /* synthetic */ Ref(ConfigRefKind configRefKind, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(configRefKind, (i & 2) != 0 ? "Not set" : str);
        }

        public final String getEmpty() {
            return this.empty;
        }

        public final ConfigRefKind getKind() {
            return this.kind;
        }
    }

    /* JADX INFO: compiled from: ConfigReadable.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/config/readable/ConfigValueFormatter$RefList;", "Lcom/openminis/app/config/readable/ConfigValueFormatter;", "kind", "Lcom/openminis/app/config/readable/ConfigRefKind;", "ordered", "", "<init>", "(Lcom/openminis/app/config/readable/ConfigRefKind;Z)V", "getKind", "()Lcom/openminis/app/config/readable/ConfigRefKind;", "getOrdered", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RefList extends ConfigValueFormatter {
        public static final int $stable = 0;
        private final ConfigRefKind kind;
        private final boolean ordered;

        public static /* synthetic */ RefList copy$default(RefList refList, ConfigRefKind configRefKind, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                configRefKind = refList.kind;
            }
            if ((i & 2) != 0) {
                z = refList.ordered;
            }
            return refList.copy(configRefKind, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ConfigRefKind getKind() {
            return this.kind;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getOrdered() {
            return this.ordered;
        }

        public final RefList copy(ConfigRefKind kind, boolean ordered) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            return new RefList(kind, ordered);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RefList)) {
                return false;
            }
            RefList refList = (RefList) other;
            return Intrinsics.areEqual(this.kind, refList.kind) && this.ordered == refList.ordered;
        }

        public int hashCode() {
            return (this.kind.hashCode() * 31) + Boolean.hashCode(this.ordered);
        }

        public String toString() {
            return "RefList(kind=" + this.kind + ", ordered=" + this.ordered + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RefList(ConfigRefKind kind, boolean ordered) {
            super(null);
            Intrinsics.checkNotNullParameter(kind, "kind");
            this.kind = kind;
            this.ordered = ordered;
        }

        public final ConfigRefKind getKind() {
            return this.kind;
        }

        public final boolean getOrdered() {
            return this.ordered;
        }
    }

    /* JADX INFO: compiled from: ConfigReadable.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\t\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u001d\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\t\u0018\u00010\bHÆ\u0003JG\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\t\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR%\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/config/readable/ConfigValueFormatter$StringList;", "Lcom/openminis/app/config/readable/ConfigValueFormatter;", "ordered", "", "labels", "", "", "splitText", "Lkotlin/Function1;", "", "<init>", "(ZLjava/util/Map;Lkotlin/jvm/functions/Function1;)V", "getOrdered", "()Z", "getLabels", "()Ljava/util/Map;", "getSplitText", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class StringList extends ConfigValueFormatter {
        public static final int $stable = 8;
        private final Map<String, String> labels;
        private final boolean ordered;
        private final Function1<String, List<String>> splitText;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ StringList copy$default(StringList stringList, boolean z, Map map, Function1 function1, int i, Object obj) {
            if ((i & 1) != 0) {
                z = stringList.ordered;
            }
            if ((i & 2) != 0) {
                map = stringList.labels;
            }
            if ((i & 4) != 0) {
                function1 = stringList.splitText;
            }
            return stringList.copy(z, map, function1);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getOrdered() {
            return this.ordered;
        }

        public final Map<String, String> component2() {
            return this.labels;
        }

        public final Function1<String, List<String>> component3() {
            return this.splitText;
        }

        public final StringList copy(boolean ordered, Map<String, String> labels, Function1<? super String, ? extends List<String>> splitText) {
            Intrinsics.checkNotNullParameter(labels, "labels");
            return new StringList(ordered, labels, splitText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StringList)) {
                return false;
            }
            StringList stringList = (StringList) other;
            return this.ordered == stringList.ordered && Intrinsics.areEqual(this.labels, stringList.labels) && Intrinsics.areEqual(this.splitText, stringList.splitText);
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.ordered) * 31) + this.labels.hashCode()) * 31) + (this.splitText == null ? 0 : this.splitText.hashCode());
        }

        public String toString() {
            return "StringList(ordered=" + this.ordered + ", labels=" + this.labels + ", splitText=" + this.splitText + ")";
        }

        public /* synthetic */ StringList(boolean z, Map map, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, (i & 2) != 0 ? MapsKt.emptyMap() : map, (i & 4) != 0 ? null : function1);
        }

        public final boolean getOrdered() {
            return this.ordered;
        }

        public final Map<String, String> getLabels() {
            return this.labels;
        }

        public final Function1<String, List<String>> getSplitText() {
            return this.splitText;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public StringList(boolean ordered, Map<String, String> labels, Function1<? super String, ? extends List<String>> function1) {
            super(null);
            Intrinsics.checkNotNullParameter(labels, "labels");
            this.ordered = ordered;
            this.labels = labels;
            this.splitText = function1;
        }
    }

    /* JADX INFO: compiled from: ConfigReadable.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/config/readable/ConfigValueFormatter$Custom;", "Lcom/openminis/app/config/readable/ConfigValueFormatter;", "make", "Lkotlin/Function1;", "Lcom/openminis/app/config/ConfigValue;", "Lcom/openminis/app/config/readable/ReadableArg;", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "getMake", "()Lkotlin/jvm/functions/Function1;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Custom extends ConfigValueFormatter {
        public static final int $stable = 0;
        private final Function1<ConfigValue, ReadableArg> make;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Custom(Function1<? super ConfigValue, ? extends ReadableArg> make) {
            super(null);
            Intrinsics.checkNotNullParameter(make, "make");
            this.make = make;
        }

        public final Function1<ConfigValue, ReadableArg> getMake() {
            return this.make;
        }
    }

    /* JADX INFO: compiled from: ConfigReadable.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001BG\u0012>\u0010\u0002\u001a:\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t0\u0003¢\u0006\u0004\b\u000b\u0010\fRI\u0010\u0002\u001a:\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/config/readable/ConfigValueFormatter$Sentence;", "Lcom/openminis/app/config/readable/ConfigValueFormatter;", "make", "Lkotlin/Function2;", "Lcom/openminis/app/config/ConfigValue;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "old", "new", "", "Lcom/openminis/app/config/readable/ReadableLine;", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "getMake", "()Lkotlin/jvm/functions/Function2;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Sentence extends ConfigValueFormatter {
        public static final int $stable = 0;
        private final Function2<ConfigValue, ConfigValue, List<ReadableLine>> make;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Sentence(Function2<? super ConfigValue, ? super ConfigValue, ? extends List<ReadableLine>> make) {
            super(null);
            Intrinsics.checkNotNullParameter(make, "make");
            this.make = make;
        }

        public final Function2<ConfigValue, ConfigValue, List<ReadableLine>> getMake() {
            return this.make;
        }
    }
}
