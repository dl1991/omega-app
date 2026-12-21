package com.openminis.app.mibot.mail;

import android.content.Context;
import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.mibot.plugins.DshToolPolicy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MailCore.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u0000 Y2\u00020\u0001:\u0001YBÛ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\n\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0019\u0012\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0013¢\u0006\u0004\b\u001c\u0010\u001dJ\u0006\u0010;\u001a\u00020<J\u000e\u0010=\u001a\u00020<2\u0006\u0010>\u001a\u00020?J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010F\u001a\u00020\nHÆ\u0003J\t\u0010G\u001a\u00020\nHÆ\u0003J\t\u0010H\u001a\u00020\nHÆ\u0003J\t\u0010I\u001a\u00020\nHÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\t\u0010K\u001a\u00020\u0011HÆ\u0003J\u000f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\u000f\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010P\u001a\u00020\nHÆ\u0003J\t\u0010Q\u001a\u00020\u0019HÆ\u0003J\u000f\u0010R\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0013HÆ\u0003Jã\u0001\u0010S\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00032\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0017\u001a\u00020\n2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0013HÆ\u0001J\u0013\u0010T\u001a\u00020U2\b\u0010V\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010W\u001a\u00020\u0011HÖ\u0001J\t\u0010X\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b(\u0010&R\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b)\u0010&R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001fR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013¢\u0006\b\n\u0000\u001a\u0004\b1\u0010/R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001fR\u0011\u0010\u0017\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b3\u0010&R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0013¢\u0006\b\n\u0000\u001a\u0004\b6\u0010/R\u0011\u00107\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b8\u0010\u001fR\u0011\u00109\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b:\u0010\u001f¨\u0006Z"}, d2 = {"Lcom/openminis/app/mibot/mail/Mailbox;", "", "id", "", "provider", "address", "passEnc", "tokenEnc", "varsEnc", "tokenExpiry", "", "lifetimeEnd", "createdAt", "lastLogin", "probe", "Lcom/openminis/app/mibot/mail/ProbeResult;", "messageCount", "", "linked", "", "notes", "tags", "lastCode", "lastCodeAt", "autonomy", "Lcom/openminis/app/mibot/mail/MailAutonomy;", "outbox", "Lcom/openminis/app/mibot/mail/SendRecord;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJJLcom/openminis/app/mibot/mail/ProbeResult;ILjava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;JLcom/openminis/app/mibot/mail/MailAutonomy;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getProvider", "getAddress", "getPassEnc", "getTokenEnc", "getVarsEnc", "getTokenExpiry", "()J", "getLifetimeEnd", "getCreatedAt", "getLastLogin", "getProbe", "()Lcom/openminis/app/mibot/mail/ProbeResult;", "getMessageCount", "()I", "getLinked", "()Ljava/util/List;", "getNotes", "getTags", "getLastCode", "getLastCodeAt", "getAutonomy", "()Lcom/openminis/app/mibot/mail/MailAutonomy;", "getOutbox", ImagesContract.LOCAL, "getLocal", "domain", "getDomain", "toJson", "Lorg/json/JSONObject;", "toPublicJson", "ctx", "Landroid/content/Context;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Mailbox {
    private final String address;
    private final MailAutonomy autonomy;
    private final long createdAt;
    private final String id;
    private final String lastCode;
    private final long lastCodeAt;
    private final long lastLogin;
    private final long lifetimeEnd;
    private final List<String> linked;
    private final int messageCount;
    private final String notes;
    private final List<SendRecord> outbox;
    private final String passEnc;
    private final ProbeResult probe;
    private final String provider;
    private final List<String> tags;
    private final String tokenEnc;
    private final long tokenExpiry;
    private final String varsEnc;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getLastLogin() {
        return this.lastLogin;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final ProbeResult getProbe() {
        return this.probe;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getMessageCount() {
        return this.messageCount;
    }

    public final List<String> component13() {
        return this.linked;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getNotes() {
        return this.notes;
    }

    public final List<String> component15() {
        return this.tags;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getLastCode() {
        return this.lastCode;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final long getLastCodeAt() {
        return this.lastCodeAt;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final MailAutonomy getAutonomy() {
        return this.autonomy;
    }

    public final List<SendRecord> component19() {
        return this.outbox;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProvider() {
        return this.provider;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPassEnc() {
        return this.passEnc;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTokenEnc() {
        return this.tokenEnc;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getVarsEnc() {
        return this.varsEnc;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getTokenExpiry() {
        return this.tokenExpiry;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getLifetimeEnd() {
        return this.lifetimeEnd;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final Mailbox copy(String id, String provider, String address, String passEnc, String tokenEnc, String varsEnc, long tokenExpiry, long lifetimeEnd, long createdAt, long lastLogin, ProbeResult probe, int messageCount, List<String> linked, String notes, List<String> tags, String lastCode, long lastCodeAt, MailAutonomy autonomy, List<SendRecord> outbox) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(linked, "linked");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(autonomy, "autonomy");
        Intrinsics.checkNotNullParameter(outbox, "outbox");
        return new Mailbox(id, provider, address, passEnc, tokenEnc, varsEnc, tokenExpiry, lifetimeEnd, createdAt, lastLogin, probe, messageCount, linked, notes, tags, lastCode, lastCodeAt, autonomy, outbox);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Mailbox)) {
            return false;
        }
        Mailbox mailbox = (Mailbox) other;
        return Intrinsics.areEqual(this.id, mailbox.id) && Intrinsics.areEqual(this.provider, mailbox.provider) && Intrinsics.areEqual(this.address, mailbox.address) && Intrinsics.areEqual(this.passEnc, mailbox.passEnc) && Intrinsics.areEqual(this.tokenEnc, mailbox.tokenEnc) && Intrinsics.areEqual(this.varsEnc, mailbox.varsEnc) && this.tokenExpiry == mailbox.tokenExpiry && this.lifetimeEnd == mailbox.lifetimeEnd && this.createdAt == mailbox.createdAt && this.lastLogin == mailbox.lastLogin && Intrinsics.areEqual(this.probe, mailbox.probe) && this.messageCount == mailbox.messageCount && Intrinsics.areEqual(this.linked, mailbox.linked) && Intrinsics.areEqual(this.notes, mailbox.notes) && Intrinsics.areEqual(this.tags, mailbox.tags) && Intrinsics.areEqual(this.lastCode, mailbox.lastCode) && this.lastCodeAt == mailbox.lastCodeAt && this.autonomy == mailbox.autonomy && Intrinsics.areEqual(this.outbox, mailbox.outbox);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((this.id.hashCode() * 31) + this.provider.hashCode()) * 31) + this.address.hashCode()) * 31) + (this.passEnc == null ? 0 : this.passEnc.hashCode())) * 31) + (this.tokenEnc == null ? 0 : this.tokenEnc.hashCode())) * 31) + (this.varsEnc == null ? 0 : this.varsEnc.hashCode())) * 31) + Long.hashCode(this.tokenExpiry)) * 31) + Long.hashCode(this.lifetimeEnd)) * 31) + Long.hashCode(this.createdAt)) * 31) + Long.hashCode(this.lastLogin)) * 31) + (this.probe == null ? 0 : this.probe.hashCode())) * 31) + Integer.hashCode(this.messageCount)) * 31) + this.linked.hashCode()) * 31) + this.notes.hashCode()) * 31) + this.tags.hashCode()) * 31) + (this.lastCode != null ? this.lastCode.hashCode() : 0)) * 31) + Long.hashCode(this.lastCodeAt)) * 31) + this.autonomy.hashCode()) * 31) + this.outbox.hashCode();
    }

    public String toString() {
        return "Mailbox(id=" + this.id + ", provider=" + this.provider + ", address=" + this.address + ", passEnc=" + this.passEnc + ", tokenEnc=" + this.tokenEnc + ", varsEnc=" + this.varsEnc + ", tokenExpiry=" + this.tokenExpiry + ", lifetimeEnd=" + this.lifetimeEnd + ", createdAt=" + this.createdAt + ", lastLogin=" + this.lastLogin + ", probe=" + this.probe + ", messageCount=" + this.messageCount + ", linked=" + this.linked + ", notes=" + this.notes + ", tags=" + this.tags + ", lastCode=" + this.lastCode + ", lastCodeAt=" + this.lastCodeAt + ", autonomy=" + this.autonomy + ", outbox=" + this.outbox + ")";
    }

    public Mailbox(String id, String provider, String address, String passEnc, String tokenEnc, String varsEnc, long tokenExpiry, long lifetimeEnd, long createdAt, long lastLogin, ProbeResult probe, int messageCount, List<String> linked, String notes, List<String> tags, String lastCode, long lastCodeAt, MailAutonomy autonomy, List<SendRecord> outbox) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(linked, "linked");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(autonomy, "autonomy");
        Intrinsics.checkNotNullParameter(outbox, "outbox");
        this.id = id;
        this.provider = provider;
        this.address = address;
        this.passEnc = passEnc;
        this.tokenEnc = tokenEnc;
        this.varsEnc = varsEnc;
        this.tokenExpiry = tokenExpiry;
        this.lifetimeEnd = lifetimeEnd;
        this.createdAt = createdAt;
        this.lastLogin = lastLogin;
        this.probe = probe;
        this.messageCount = messageCount;
        this.linked = linked;
        this.notes = notes;
        this.tags = tags;
        this.lastCode = lastCode;
        this.lastCodeAt = lastCodeAt;
        this.autonomy = autonomy;
        this.outbox = outbox;
    }

    public /* synthetic */ Mailbox(String str, String str2, String str3, String str4, String str5, String str6, long j, long j2, long j3, long j4, ProbeResult probeResult, int i, List list, String str7, List list2, String str8, long j5, MailAutonomy mailAutonomy, List list3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : str6, (i2 & 64) != 0 ? 0L : j, (i2 & 128) != 0 ? 0L : j2, (i2 & 256) != 0 ? System.currentTimeMillis() : j3, (i2 & 512) != 0 ? 0L : j4, (i2 & 1024) != 0 ? null : probeResult, (i2 & 2048) != 0 ? 0 : i, (i2 & 4096) != 0 ? CollectionsKt.emptyList() : list, (i2 & 8192) != 0 ? "" : str7, (i2 & 16384) != 0 ? CollectionsKt.emptyList() : list2, (32768 & i2) != 0 ? null : str8, (65536 & i2) != 0 ? 0L : j5, (131072 & i2) != 0 ? MailAutonomy.SERVICE : mailAutonomy, (i2 & 262144) != 0 ? CollectionsKt.emptyList() : list3);
    }

    public final String getId() {
        return this.id;
    }

    public final String getProvider() {
        return this.provider;
    }

    public final String getAddress() {
        return this.address;
    }

    public final String getPassEnc() {
        return this.passEnc;
    }

    public final String getTokenEnc() {
        return this.tokenEnc;
    }

    public final String getVarsEnc() {
        return this.varsEnc;
    }

    public final long getTokenExpiry() {
        return this.tokenExpiry;
    }

    public final long getLifetimeEnd() {
        return this.lifetimeEnd;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final long getLastLogin() {
        return this.lastLogin;
    }

    public final ProbeResult getProbe() {
        return this.probe;
    }

    public final int getMessageCount() {
        return this.messageCount;
    }

    public final List<String> getLinked() {
        return this.linked;
    }

    public final String getNotes() {
        return this.notes;
    }

    public final List<String> getTags() {
        return this.tags;
    }

    public final String getLastCode() {
        return this.lastCode;
    }

    public final long getLastCodeAt() {
        return this.lastCodeAt;
    }

    public final MailAutonomy getAutonomy() {
        return this.autonomy;
    }

    public final List<SendRecord> getOutbox() {
        return this.outbox;
    }

    public final String getLocal() {
        return StringsKt.substringBefore$default(this.address, '@', (String) null, 2, (Object) null);
    }

    public final String getDomain() {
        return StringsKt.substringAfter(this.address, '@', "");
    }

    public final JSONObject toJson() throws JSONException {
        JSONObject $this$toJson_u24lambda_u247 = new JSONObject();
        $this$toJson_u24lambda_u247.put("id", this.id);
        $this$toJson_u24lambda_u247.put("provider", this.provider);
        $this$toJson_u24lambda_u247.put("address", this.address);
        String it = this.passEnc;
        if (it != null) {
            $this$toJson_u24lambda_u247.put("passEnc", it);
        }
        String it2 = this.tokenEnc;
        if (it2 != null) {
            $this$toJson_u24lambda_u247.put("tokenEnc", it2);
        }
        String it3 = this.varsEnc;
        if (it3 != null) {
            $this$toJson_u24lambda_u247.put("varsEnc", it3);
        }
        $this$toJson_u24lambda_u247.put("tokenExpiry", this.tokenExpiry);
        $this$toJson_u24lambda_u247.put("lifetimeEnd", this.lifetimeEnd);
        $this$toJson_u24lambda_u247.put("createdAt", this.createdAt);
        $this$toJson_u24lambda_u247.put("lastLogin", this.lastLogin);
        ProbeResult it4 = this.probe;
        if (it4 != null) {
            $this$toJson_u24lambda_u247.put("probe", it4.toJson());
        }
        $this$toJson_u24lambda_u247.put("messageCount", this.messageCount);
        $this$toJson_u24lambda_u247.put("linked", new JSONArray((Collection) this.linked));
        $this$toJson_u24lambda_u247.put("notes", this.notes);
        $this$toJson_u24lambda_u247.put("tags", new JSONArray((Collection) this.tags));
        String it5 = this.lastCode;
        if (it5 != null) {
            $this$toJson_u24lambda_u247.put("lastCode", it5);
        }
        $this$toJson_u24lambda_u247.put("lastCodeAt", this.lastCodeAt);
        $this$toJson_u24lambda_u247.put("autonomy", this.autonomy.name());
        JSONArray a = new JSONArray();
        Iterable $this$forEach$iv = CollectionsKt.takeLast(this.outbox, 200);
        for (Object element$iv : $this$forEach$iv) {
            a.put(((SendRecord) element$iv).toJson());
        }
        Unit unit = Unit.INSTANCE;
        $this$toJson_u24lambda_u247.put("outbox", a);
        return $this$toJson_u24lambda_u247;
    }

    public final JSONObject toPublicJson(Context ctx) throws JSONException {
        String name;
        Object obj;
        String strTakeLast;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        MailProvider p = MailProviders.INSTANCE.get(ctx, this.provider);
        JSONObject $this$toPublicJson_u24lambda_u2410 = new JSONObject();
        $this$toPublicJson_u24lambda_u2410.put("id", this.id);
        $this$toPublicJson_u24lambda_u2410.put("address", this.address);
        $this$toPublicJson_u24lambda_u2410.put("platform", this.provider);
        if (p == null || (name = p.getName()) == null) {
            name = this.provider;
        }
        $this$toPublicJson_u24lambda_u2410.put("platform_name", name);
        boolean z = false;
        $this$toPublicJson_u24lambda_u2410.put("can_send", p != null && p.getCanSend());
        $this$toPublicJson_u24lambda_u2410.put("receive_only", !(p != null && p.getCanSend()));
        $this$toPublicJson_u24lambda_u2410.put(HintConstants.AUTOFILL_HINT_PASSWORD, this.passEnc != null ? DshToolPolicy.MASK : JSONObject.NULL);
        if (this.tokenEnc != null) {
            String strReveal = MailCore.INSTANCE.reveal(this.tokenEnc);
            if (strReveal == null || (strTakeLast = StringsKt.takeLast(strReveal, 4)) == null) {
                strTakeLast = "";
            }
            obj = "••••" + strTakeLast;
        } else {
            obj = JSONObject.NULL;
        }
        $this$toPublicJson_u24lambda_u2410.put(HelperHandoff.KEY_TOKEN, obj);
        if (this.tokenExpiry > 0) {
            $this$toPublicJson_u24lambda_u2410.put("token_expiry", this.tokenExpiry);
        }
        if (this.lifetimeEnd > 0) {
            $this$toPublicJson_u24lambda_u2410.put("expires", this.lifetimeEnd);
        }
        $this$toPublicJson_u24lambda_u2410.put("created", this.createdAt);
        if (this.lastLogin > 0) {
            $this$toPublicJson_u24lambda_u2410.put("last_login", this.lastLogin);
        }
        ProbeResult it = this.probe;
        if (it != null) {
            $this$toPublicJson_u24lambda_u2410.put("probe", new JSONObject().put(NotificationCompat.CATEGORY_STATUS, it.getStatus().getZh()).put("ms", it.getMs()).put(MainScreenWatch.KEY_AT, it.getAt()).put("detail", it.getDetail()));
        }
        $this$toPublicJson_u24lambda_u2410.put("messages", this.messageCount);
        $this$toPublicJson_u24lambda_u2410.put("linked", new JSONArray((Collection) this.linked));
        $this$toPublicJson_u24lambda_u2410.put("notes", this.notes);
        $this$toPublicJson_u24lambda_u2410.put("tags", new JSONArray((Collection) this.tags));
        String it2 = this.lastCode;
        if (it2 != null) {
            $this$toPublicJson_u24lambda_u2410.put("last_code", it2);
        }
        String lowerCase = this.autonomy.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        $this$toPublicJson_u24lambda_u2410.put("autonomy", lowerCase);
        if (p != null && p.getPublicInbox()) {
            z = true;
        }
        if (z) {
            $this$toPublicJson_u24lambda_u2410.put("warning", "公开收件箱：任何知道地址的人都能读");
        }
        return $this$toPublicJson_u24lambda_u2410;
    }

    /* JADX INFO: compiled from: MailCore.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/mibot/mail/Mailbox$Companion;", "", "<init>", "()V", MainScreenWatch.KEY_FROM, "Lcom/openminis/app/mibot/mail/Mailbox;", "o", "Lorg/json/JSONObject;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private static final List<String> from$strs(JSONObject $o, String k) {
            JSONArray a = $o.optJSONArray(k);
            if (a == null) {
                return CollectionsKt.emptyList();
            }
            Iterable $this$map$iv = RangesKt.until(0, a.length());
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            Iterator<Integer> it = $this$map$iv.iterator();
            while (it.hasNext()) {
                int item$iv$iv = ((IntIterator) it).nextInt();
                destination$iv$iv.add(a.optString(item$iv$iv));
            }
            return (List) destination$iv$iv;
        }

        public final Mailbox from(JSONObject o) throws JSONException {
            Object objM13175constructorimpl;
            List listEmptyList;
            Collection destination$iv$iv;
            Intrinsics.checkNotNullParameter(o, "o");
            String string = o.getString("id");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String strOptString = o.optString("provider");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String strOptString2 = o.optString("address");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            String strOptString3 = o.optString("passEnc");
            if (StringsKt.isBlank(strOptString3)) {
                strOptString3 = null;
            }
            String str = strOptString3;
            String strOptString4 = o.optString("tokenEnc");
            if (StringsKt.isBlank(strOptString4)) {
                strOptString4 = null;
            }
            String str2 = strOptString4;
            String strOptString5 = o.optString("varsEnc");
            if (StringsKt.isBlank(strOptString5)) {
                strOptString5 = null;
            }
            String str3 = strOptString5;
            long jOptLong = o.optLong("tokenExpiry");
            long jOptLong2 = o.optLong("lifetimeEnd");
            long jOptLong3 = o.optLong("createdAt");
            long jOptLong4 = o.optLong("lastLogin");
            ProbeResult probeResultFrom = ProbeResult.INSTANCE.from(o.optJSONObject("probe"));
            int iOptInt = o.optInt("messageCount");
            List<String> listFrom$strs = from$strs(o, "linked");
            String strOptString6 = o.optString("notes");
            Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
            List<String> listFrom$strs2 = from$strs(o, "tags");
            String strOptString7 = o.optString("lastCode");
            if (StringsKt.isBlank(strOptString7)) {
                strOptString7 = null;
            }
            String str4 = strOptString7;
            long jOptLong5 = o.optLong("lastCodeAt");
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                String strOptString8 = o.optString("autonomy");
                Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
                objM13175constructorimpl = Result.m13175constructorimpl(MailAutonomy.valueOf(strOptString8));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            MailAutonomy mailAutonomy = MailAutonomy.SERVICE;
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = mailAutonomy;
            }
            MailAutonomy mailAutonomy2 = (MailAutonomy) objM13175constructorimpl;
            JSONArray a = o.optJSONArray("outbox");
            if (a != null) {
                Iterable $this$mapNotNull$iv = RangesKt.until(0, a.length());
                Collection destination$iv$iv2 = new ArrayList();
                Collection destination$iv$iv3 = destination$iv$iv2;
                Iterator<Integer> it = $this$mapNotNull$iv.iterator();
                while (it.hasNext()) {
                    int element$iv$iv$iv = ((IntIterator) it).nextInt();
                    Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
                    JSONObject p0 = a.optJSONObject(element$iv$iv$iv);
                    SendRecord sendRecordFrom = p0 != null ? SendRecord.INSTANCE.from(p0) : null;
                    if (sendRecordFrom != null) {
                        destination$iv$iv = destination$iv$iv3;
                        destination$iv$iv.add(sendRecordFrom);
                    } else {
                        destination$iv$iv = destination$iv$iv3;
                    }
                    destination$iv$iv3 = destination$iv$iv;
                    $this$mapNotNull$iv = $this$mapNotNull$iv2;
                    a = a;
                }
                listEmptyList = (List) destination$iv$iv3;
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            return new Mailbox(string, strOptString, strOptString2, str, str2, str3, jOptLong, jOptLong2, jOptLong3, jOptLong4, probeResultFrom, iOptInt, listFrom$strs, strOptString6, listFrom$strs2, str4, jOptLong5, mailAutonomy2, listEmptyList);
        }
    }
}
