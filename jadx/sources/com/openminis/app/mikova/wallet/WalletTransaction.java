package com.openminis.app.mikova.wallet;

import androidx.autofill.HintConstants;
import com.mibot.cap.phone.shell.AppsAfterTask;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WalletStore.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/mikova/wallet/WalletTransaction;", "", "id", "", HintConstants.AUTOFILL_HINT_NAME, "time", "", "amountCents", AppsAfterTask.KEY_NOTE, "<init>", "(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getTime", "()J", "getAmountCents", "getNote", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class WalletTransaction {
    public static final int $stable = 0;
    private final long amountCents;
    private final String id;
    private final String name;
    private final String note;
    private final long time;

    public static /* synthetic */ WalletTransaction copy$default(WalletTransaction walletTransaction, String str, String str2, long j, long j2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = walletTransaction.id;
        }
        if ((i & 2) != 0) {
            str2 = walletTransaction.name;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            j = walletTransaction.time;
        }
        long j3 = j;
        if ((i & 8) != 0) {
            j2 = walletTransaction.amountCents;
        }
        long j4 = j2;
        if ((i & 16) != 0) {
            str3 = walletTransaction.note;
        }
        return walletTransaction.copy(str, str4, j3, j4, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getTime() {
        return this.time;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getAmountCents() {
        return this.amountCents;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    public final WalletTransaction copy(String id, String name, long time, long amountCents, String note) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(note, "note");
        return new WalletTransaction(id, name, time, amountCents, note);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WalletTransaction)) {
            return false;
        }
        WalletTransaction walletTransaction = (WalletTransaction) other;
        return Intrinsics.areEqual(this.id, walletTransaction.id) && Intrinsics.areEqual(this.name, walletTransaction.name) && this.time == walletTransaction.time && this.amountCents == walletTransaction.amountCents && Intrinsics.areEqual(this.note, walletTransaction.note);
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + Long.hashCode(this.time)) * 31) + Long.hashCode(this.amountCents)) * 31) + this.note.hashCode();
    }

    public String toString() {
        return "WalletTransaction(id=" + this.id + ", name=" + this.name + ", time=" + this.time + ", amountCents=" + this.amountCents + ", note=" + this.note + ")";
    }

    public WalletTransaction(String id, String name, long time, long amountCents, String note) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(note, "note");
        this.id = id;
        this.name = name;
        this.time = time;
        this.amountCents = amountCents;
        this.note = note;
    }

    public /* synthetic */ WalletTransaction(String str, String str2, long j, long j2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? UUID.randomUUID().toString() : str, str2, (i & 4) != 0 ? System.currentTimeMillis() : j, j2, (i & 16) != 0 ? "" : str3);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final long getTime() {
        return this.time;
    }

    public final long getAmountCents() {
        return this.amountCents;
    }

    public final String getNote() {
        return this.note;
    }
}
