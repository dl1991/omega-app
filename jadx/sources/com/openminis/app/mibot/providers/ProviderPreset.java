package com.openminis.app.mibot.providers;

import androidx.autofill.HintConstants;
import com.openminis.app.data.model.ProviderType;
import com.openminis.app.data.model.VoiceProviderTemplate;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ProviderPresets.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\n\u0012\u0006\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016J\b\u00100\u001a\u0004\u0018\u000101J\u0006\u00102\u001a\u000203J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\nHÆ\u0003J\u000f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00030\fHÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0012HÆ\u0003J\t\u0010A\u001a\u00020\nHÆ\u0003J\t\u0010B\u001a\u00020\nHÆ\u0003J\u00ad\u0001\u0010C\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\nHÆ\u0001J\u0013\u0010D\u001a\u00020\n2\b\u0010E\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010F\u001a\u00020GHÖ\u0001J\t\u0010H\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0018R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0013\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001fR\u0011\u0010\u0014\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001fR\u0011\u0010*\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b+\u0010\u001fR\u0013\u0010,\u001a\u0004\u0018\u00010-8F¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u0006I"}, d2 = {"Lcom/openminis/app/mibot/providers/ProviderPreset;", "", "id", "", HintConstants.AUTOFILL_HINT_NAME, "group", "protocol", "auth", "baseUrl", "appendV1", "", "models", "", "keyUrl", "docUrl", "noteZh", "noteEn", "color", "", "risk", "builtIn", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZZ)V", "getId", "()Ljava/lang/String;", "getName", "getGroup", "getProtocol", "getAuth", "getBaseUrl", "getAppendV1", "()Z", "getModels", "()Ljava/util/List;", "getKeyUrl", "getDocUrl", "getNoteZh", "getNoteEn", "getColor", "()J", "getRisk", "getBuiltIn", "supported", "getSupported", "providerType", "Lcom/openminis/app/data/model/ProviderType;", "getProviderType", "()Lcom/openminis/app/data/model/ProviderType;", "asTemplate", "Lcom/openminis/app/data/model/VoiceProviderTemplate;", "toJson", "Lorg/json/JSONObject;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ProviderPreset {
    public static final int $stable = 8;
    private final boolean appendV1;
    private final String auth;
    private final String baseUrl;
    private final boolean builtIn;
    private final long color;
    private final String docUrl;
    private final String group;
    private final String id;
    private final String keyUrl;
    private final List<String> models;
    private final String name;
    private final String noteEn;
    private final String noteZh;
    private final String protocol;
    private final boolean risk;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDocUrl() {
        return this.docUrl;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getNoteZh() {
        return this.noteZh;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getNoteEn() {
        return this.noteEn;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final long getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getRisk() {
        return this.risk;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getBuiltIn() {
        return this.builtIn;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGroup() {
        return this.group;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getProtocol() {
        return this.protocol;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAuth() {
        return this.auth;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBaseUrl() {
        return this.baseUrl;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getAppendV1() {
        return this.appendV1;
    }

    public final List<String> component8() {
        return this.models;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getKeyUrl() {
        return this.keyUrl;
    }

    public final ProviderPreset copy(String id, String name, String group, String protocol, String auth, String baseUrl, boolean appendV1, List<String> models, String keyUrl, String docUrl, String noteZh, String noteEn, long color, boolean risk, boolean builtIn) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(auth, "auth");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(models, "models");
        return new ProviderPreset(id, name, group, protocol, auth, baseUrl, appendV1, models, keyUrl, docUrl, noteZh, noteEn, color, risk, builtIn);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProviderPreset)) {
            return false;
        }
        ProviderPreset providerPreset = (ProviderPreset) other;
        return Intrinsics.areEqual(this.id, providerPreset.id) && Intrinsics.areEqual(this.name, providerPreset.name) && Intrinsics.areEqual(this.group, providerPreset.group) && Intrinsics.areEqual(this.protocol, providerPreset.protocol) && Intrinsics.areEqual(this.auth, providerPreset.auth) && Intrinsics.areEqual(this.baseUrl, providerPreset.baseUrl) && this.appendV1 == providerPreset.appendV1 && Intrinsics.areEqual(this.models, providerPreset.models) && Intrinsics.areEqual(this.keyUrl, providerPreset.keyUrl) && Intrinsics.areEqual(this.docUrl, providerPreset.docUrl) && Intrinsics.areEqual(this.noteZh, providerPreset.noteZh) && Intrinsics.areEqual(this.noteEn, providerPreset.noteEn) && this.color == providerPreset.color && this.risk == providerPreset.risk && this.builtIn == providerPreset.builtIn;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.group.hashCode()) * 31) + this.protocol.hashCode()) * 31) + this.auth.hashCode()) * 31) + this.baseUrl.hashCode()) * 31) + Boolean.hashCode(this.appendV1)) * 31) + this.models.hashCode()) * 31) + (this.keyUrl == null ? 0 : this.keyUrl.hashCode())) * 31) + (this.docUrl == null ? 0 : this.docUrl.hashCode())) * 31) + (this.noteZh == null ? 0 : this.noteZh.hashCode())) * 31) + (this.noteEn != null ? this.noteEn.hashCode() : 0)) * 31) + Long.hashCode(this.color)) * 31) + Boolean.hashCode(this.risk)) * 31) + Boolean.hashCode(this.builtIn);
    }

    public String toString() {
        return "ProviderPreset(id=" + this.id + ", name=" + this.name + ", group=" + this.group + ", protocol=" + this.protocol + ", auth=" + this.auth + ", baseUrl=" + this.baseUrl + ", appendV1=" + this.appendV1 + ", models=" + this.models + ", keyUrl=" + this.keyUrl + ", docUrl=" + this.docUrl + ", noteZh=" + this.noteZh + ", noteEn=" + this.noteEn + ", color=" + this.color + ", risk=" + this.risk + ", builtIn=" + this.builtIn + ")";
    }

    public ProviderPreset(String id, String name, String group, String protocol, String auth, String baseUrl, boolean appendV1, List<String> models, String keyUrl, String docUrl, String noteZh, String noteEn, long color, boolean risk, boolean builtIn) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(auth, "auth");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(models, "models");
        this.id = id;
        this.name = name;
        this.group = group;
        this.protocol = protocol;
        this.auth = auth;
        this.baseUrl = baseUrl;
        this.appendV1 = appendV1;
        this.models = models;
        this.keyUrl = keyUrl;
        this.docUrl = docUrl;
        this.noteZh = noteZh;
        this.noteEn = noteEn;
        this.color = color;
        this.risk = risk;
        this.builtIn = builtIn;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getGroup() {
        return this.group;
    }

    public final String getProtocol() {
        return this.protocol;
    }

    public final String getAuth() {
        return this.auth;
    }

    public final String getBaseUrl() {
        return this.baseUrl;
    }

    public final boolean getAppendV1() {
        return this.appendV1;
    }

    public final List<String> getModels() {
        return this.models;
    }

    public final String getKeyUrl() {
        return this.keyUrl;
    }

    public final String getDocUrl() {
        return this.docUrl;
    }

    public final String getNoteZh() {
        return this.noteZh;
    }

    public final String getNoteEn() {
        return this.noteEn;
    }

    public final long getColor() {
        return this.color;
    }

    public final boolean getRisk() {
        return this.risk;
    }

    public final boolean getBuiltIn() {
        return this.builtIn;
    }

    public final boolean getSupported() {
        return SetsKt.setOf((Object[]) new String[]{"openai", "anthropic", "gemini", "openrouter"}).contains(this.protocol) && !Intrinsics.areEqual(this.auth, "web_login_capture");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final ProviderType getProviderType() {
        String str = this.protocol;
        switch (str.hashCode()) {
            case -2131439764:
                if (str.equals("anthropic")) {
                    return ProviderType.anthropic;
                }
                return null;
            case -1249537483:
                if (str.equals("gemini")) {
                    return ProviderType.gemini;
                }
                return null;
            case -1010579470:
                if (str.equals("openai")) {
                    return ProviderType.openAI;
                }
                return null;
            case 1231576595:
                if (str.equals("openrouter")) {
                    return ProviderType.openRouter;
                }
                return null;
            default:
                return null;
        }
    }

    public final VoiceProviderTemplate asTemplate() {
        ProviderType type = getProviderType();
        if (type == null) {
            return null;
        }
        return new VoiceProviderTemplate("mibot." + this.id, this.name, type, this.baseUrl, this.appendV1, VoiceProviderTemplate.Capability.BOTH, CollectionsKt.emptyList(), CollectionsKt.emptyList(), null);
    }

    public final JSONObject toJson() throws JSONException {
        JSONObject $this$toJson_u24lambda_u244 = new JSONObject();
        $this$toJson_u24lambda_u244.put("id", this.id);
        $this$toJson_u24lambda_u244.put(HintConstants.AUTOFILL_HINT_NAME, this.name);
        $this$toJson_u24lambda_u244.put("group", this.group);
        $this$toJson_u24lambda_u244.put("protocol", this.protocol);
        $this$toJson_u24lambda_u244.put("auth", this.auth);
        $this$toJson_u24lambda_u244.put("baseUrl", this.baseUrl);
        $this$toJson_u24lambda_u244.put("appendV1", this.appendV1);
        $this$toJson_u24lambda_u244.put("models", new JSONArray((Collection) this.models));
        String it = this.keyUrl;
        if (it != null) {
            $this$toJson_u24lambda_u244.put("keyUrl", it);
        }
        String it2 = this.docUrl;
        if (it2 != null) {
            $this$toJson_u24lambda_u244.put("docUrl", it2);
        }
        String it3 = this.noteZh;
        if (it3 != null) {
            $this$toJson_u24lambda_u244.put("note_zh", it3);
        }
        String it4 = this.noteEn;
        if (it4 != null) {
            $this$toJson_u24lambda_u244.put("note_en", it4);
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("#%06X", Arrays.copyOf(new Object[]{Long.valueOf(this.color & 16777215)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        $this$toJson_u24lambda_u244.put("color", str);
        $this$toJson_u24lambda_u244.put("risk", this.risk);
        return $this$toJson_u24lambda_u244;
    }
}
