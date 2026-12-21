package com.openminis.app.mibot.mail;

import androidx.autofill.HintConstants;
import com.mibot.core.knowledge.KnowledgeIndex;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: MailProviders.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010&\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0004\u001a\u00020\u0003J\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00100\f2\u0006\u0010\u0004\u001a\u00020\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J\t\u0010-\u001a\u00020\bHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00030\fHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00101\u001a\u00020\bHÆ\u0003J\t\u00102\u001a\u00020\u0010HÆ\u0003J\t\u00103\u001a\u00020\bHÆ\u0003J\u008b\u0001\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\bHÆ\u0001J\u0013\u00105\u001a\u00020\b2\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u000208HÖ\u0001J\t\u00109\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0011\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001aR\u0011\u0010$\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b%\u0010\u001a¨\u0006:"}, d2 = {"Lcom/openminis/app/mibot/mail/MailProvider;", "", "id", "", HintConstants.AUTOFILL_HINT_NAME, KnowledgeIndex.SITE, "kind", "canSend", "", "enabledByDefault", "disabledReason", "needs", "", "verified", "publicInbox", "json", "Lorg/json/JSONObject;", "builtIn", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/util/List;Ljava/lang/String;ZLorg/json/JSONObject;Z)V", "getId", "()Ljava/lang/String;", "getName", "getSite", "getKind", "getCanSend", "()Z", "getEnabledByDefault", "getDisabledReason", "getNeeds", "()Ljava/util/List;", "getVerified", "getPublicInbox", "getJson", "()Lorg/json/JSONObject;", "getBuiltIn", "receiveOnly", "getReceiveOnly", "step", "steps", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MailProvider {
    public static final int $stable = 8;
    private final boolean builtIn;
    private final boolean canSend;
    private final String disabledReason;
    private final boolean enabledByDefault;
    private final String id;
    private final JSONObject json;
    private final String kind;
    private final String name;
    private final List<String> needs;
    private final boolean publicInbox;
    private final String site;
    private final String verified;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getPublicInbox() {
        return this.publicInbox;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final JSONObject getJson() {
        return this.json;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getBuiltIn() {
        return this.builtIn;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSite() {
        return this.site;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getCanSend() {
        return this.canSend;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getEnabledByDefault() {
        return this.enabledByDefault;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDisabledReason() {
        return this.disabledReason;
    }

    public final List<String> component8() {
        return this.needs;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getVerified() {
        return this.verified;
    }

    public final MailProvider copy(String id, String name, String site, String kind, boolean canSend, boolean enabledByDefault, String disabledReason, List<String> needs, String verified, boolean publicInbox, JSONObject json, boolean builtIn) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(site, "site");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(needs, "needs");
        Intrinsics.checkNotNullParameter(json, "json");
        return new MailProvider(id, name, site, kind, canSend, enabledByDefault, disabledReason, needs, verified, publicInbox, json, builtIn);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MailProvider)) {
            return false;
        }
        MailProvider mailProvider = (MailProvider) other;
        return Intrinsics.areEqual(this.id, mailProvider.id) && Intrinsics.areEqual(this.name, mailProvider.name) && Intrinsics.areEqual(this.site, mailProvider.site) && Intrinsics.areEqual(this.kind, mailProvider.kind) && this.canSend == mailProvider.canSend && this.enabledByDefault == mailProvider.enabledByDefault && Intrinsics.areEqual(this.disabledReason, mailProvider.disabledReason) && Intrinsics.areEqual(this.needs, mailProvider.needs) && Intrinsics.areEqual(this.verified, mailProvider.verified) && this.publicInbox == mailProvider.publicInbox && Intrinsics.areEqual(this.json, mailProvider.json) && this.builtIn == mailProvider.builtIn;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.site.hashCode()) * 31) + this.kind.hashCode()) * 31) + Boolean.hashCode(this.canSend)) * 31) + Boolean.hashCode(this.enabledByDefault)) * 31) + (this.disabledReason == null ? 0 : this.disabledReason.hashCode())) * 31) + this.needs.hashCode()) * 31) + (this.verified != null ? this.verified.hashCode() : 0)) * 31) + Boolean.hashCode(this.publicInbox)) * 31) + this.json.hashCode()) * 31) + Boolean.hashCode(this.builtIn);
    }

    public String toString() {
        return "MailProvider(id=" + this.id + ", name=" + this.name + ", site=" + this.site + ", kind=" + this.kind + ", canSend=" + this.canSend + ", enabledByDefault=" + this.enabledByDefault + ", disabledReason=" + this.disabledReason + ", needs=" + this.needs + ", verified=" + this.verified + ", publicInbox=" + this.publicInbox + ", json=" + this.json + ", builtIn=" + this.builtIn + ")";
    }

    public MailProvider(String id, String name, String site, String kind, boolean canSend, boolean enabledByDefault, String disabledReason, List<String> needs, String verified, boolean publicInbox, JSONObject json, boolean builtIn) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(site, "site");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(needs, "needs");
        Intrinsics.checkNotNullParameter(json, "json");
        this.id = id;
        this.name = name;
        this.site = site;
        this.kind = kind;
        this.canSend = canSend;
        this.enabledByDefault = enabledByDefault;
        this.disabledReason = disabledReason;
        this.needs = needs;
        this.verified = verified;
        this.publicInbox = publicInbox;
        this.json = json;
        this.builtIn = builtIn;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSite() {
        return this.site;
    }

    public final String getKind() {
        return this.kind;
    }

    public final boolean getCanSend() {
        return this.canSend;
    }

    public final boolean getEnabledByDefault() {
        return this.enabledByDefault;
    }

    public final String getDisabledReason() {
        return this.disabledReason;
    }

    public final List<String> getNeeds() {
        return this.needs;
    }

    public final String getVerified() {
        return this.verified;
    }

    public final boolean getPublicInbox() {
        return this.publicInbox;
    }

    public final JSONObject getJson() {
        return this.json;
    }

    public final boolean getBuiltIn() {
        return this.builtIn;
    }

    public final boolean getReceiveOnly() {
        return !this.canSend;
    }

    public final JSONObject step(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.json.optJSONObject(name);
    }

    public final List<JSONObject> steps(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        JSONArray a = this.json.optJSONArray(name);
        if (a == null) {
            return CollectionsKt.emptyList();
        }
        Iterable $this$mapNotNull$iv = RangesKt.until(0, a.length());
        Collection destination$iv$iv = new ArrayList();
        Iterator<Integer> it = $this$mapNotNull$iv.iterator();
        while (it.hasNext()) {
            int element$iv$iv$iv = ((IntIterator) it).nextInt();
            JSONObject jSONObjectOptJSONObject = a.optJSONObject(element$iv$iv$iv);
            if (jSONObjectOptJSONObject != null) {
                destination$iv$iv.add(jSONObjectOptJSONObject);
            }
        }
        return (List) destination$iv$iv;
    }
}
