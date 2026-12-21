package com.openminis.app.config.readable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ConfigReadable.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0001$B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u001c\u0010\u0015\u001a\u00020\u00052\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0017J\u0006\u0010\u0018\u001a\u00020\u0005J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003JC\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010¨\u0006%"}, d2 = {"Lcom/openminis/app/config/readable/ReadableSummary;", "", "v", "", "locale", "", "text", "lines", "", "Lcom/openminis/app/config/readable/ReadableLine;", "subject", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getV", "()I", "getLocale", "()Ljava/lang/String;", "getText", "getLines", "()Ljava/util/List;", "getSubject", "displayText", "localize", "Lkotlin/Function1;", "jsonString", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ReadableSummary {
    private final List<ReadableLine> lines;
    private final String locale;
    private final String subject;
    private final String text;
    private final int v;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReadableSummary copy$default(ReadableSummary readableSummary, int i, String str, String str2, List list, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = readableSummary.v;
        }
        if ((i2 & 2) != 0) {
            str = readableSummary.locale;
        }
        String str4 = str;
        if ((i2 & 4) != 0) {
            str2 = readableSummary.text;
        }
        String str5 = str2;
        if ((i2 & 8) != 0) {
            list = readableSummary.lines;
        }
        List list2 = list;
        if ((i2 & 16) != 0) {
            str3 = readableSummary.subject;
        }
        return readableSummary.copy(i, str4, str5, list2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getV() {
        return this.v;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final List<ReadableLine> component4() {
        return this.lines;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSubject() {
        return this.subject;
    }

    public final ReadableSummary copy(int v, String locale, String text, List<ReadableLine> lines, String subject) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(lines, "lines");
        return new ReadableSummary(v, locale, text, lines, subject);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReadableSummary)) {
            return false;
        }
        ReadableSummary readableSummary = (ReadableSummary) other;
        return this.v == readableSummary.v && Intrinsics.areEqual(this.locale, readableSummary.locale) && Intrinsics.areEqual(this.text, readableSummary.text) && Intrinsics.areEqual(this.lines, readableSummary.lines) && Intrinsics.areEqual(this.subject, readableSummary.subject);
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.v) * 31) + this.locale.hashCode()) * 31) + this.text.hashCode()) * 31) + this.lines.hashCode()) * 31) + (this.subject == null ? 0 : this.subject.hashCode());
    }

    public String toString() {
        return "ReadableSummary(v=" + this.v + ", locale=" + this.locale + ", text=" + this.text + ", lines=" + this.lines + ", subject=" + this.subject + ")";
    }

    public ReadableSummary(int v, String locale, String text, List<ReadableLine> lines, String subject) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(lines, "lines");
        this.v = v;
        this.locale = locale;
        this.text = text;
        this.lines = lines;
        this.subject = subject;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ReadableSummary(int i, String str, String str2, List list, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        int i3;
        if ((i2 & 1) == 0) {
            i3 = i;
        } else {
            i3 = 1;
        }
        this(i3, str, str2, list, str3);
    }

    public final int getV() {
        return this.v;
    }

    public final String getLocale() {
        return this.locale;
    }

    public final String getText() {
        return this.text;
    }

    public final List<ReadableLine> getLines() {
        return this.lines;
    }

    public final String getSubject() {
        return this.subject;
    }

    public final String displayText(final Function1<? super String, String> localize) {
        Intrinsics.checkNotNullParameter(localize, "localize");
        return this.lines.isEmpty() ? this.text : CollectionsKt.joinToString$default(this.lines, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.openminis.app.config.readable.ReadableSummary$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReadableSummary.displayText$lambda$0(localize, (ReadableLine) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence displayText$lambda$0(Function1 $localize, ReadableLine it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ReadableCore.INSTANCE.render(it, (Function1<? super String, String>) $localize);
    }

    public final String jsonString() throws JSONException {
        JSONObject $this$jsonString_u24lambda_u243 = new JSONObject();
        $this$jsonString_u24lambda_u243.put("v", this.v);
        $this$jsonString_u24lambda_u243.put("locale", this.locale);
        $this$jsonString_u24lambda_u243.put("text", this.text);
        JSONArray arr = new JSONArray();
        Iterable $this$forEach$iv = this.lines;
        for (Object element$iv : $this$forEach$iv) {
            ReadableLine it = (ReadableLine) element$iv;
            arr.put(ReadableJson.INSTANCE.encode(it));
        }
        Unit unit = Unit.INSTANCE;
        $this$jsonString_u24lambda_u243.put("lines", arr);
        if (this.subject != null) {
            $this$jsonString_u24lambda_u243.put("subject", this.subject);
        }
        String string = $this$jsonString_u24lambda_u243.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: compiled from: ConfigReadable.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/config/readable/ReadableSummary$Companion;", "", "<init>", "()V", "decode", "Lcom/openminis/app/config/readable/ReadableSummary;", "json", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ReadableSummary decode(String json) {
            String str = json;
            if (str == null || str.length() == 0) {
                return null;
            }
            try {
                JSONObject o = new JSONObject(json);
                JSONArray arr = o.getJSONArray("lines");
                int iOptInt = o.optInt("v", 1);
                String strOptString = o.optString("locale", "");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String string = o.getString("text");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                Iterable $this$map$iv = RangesKt.until(0, arr.length());
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                Iterator<Integer> it = $this$map$iv.iterator();
                while (it.hasNext()) {
                    int item$iv$iv = ((IntIterator) it).nextInt();
                    ReadableJson readableJson = ReadableJson.INSTANCE;
                    JSONObject jSONObject = arr.getJSONObject(item$iv$iv);
                    Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                    destination$iv$iv.add(readableJson.decodeLine(jSONObject));
                    $this$map$iv = $this$map$iv;
                }
                return new ReadableSummary(iOptInt, strOptString, string, (List) destination$iv$iv, (!o.has("subject") || o.isNull("subject")) ? null : o.getString("subject"));
            } catch (Exception e) {
                return null;
            }
        }
    }
}
