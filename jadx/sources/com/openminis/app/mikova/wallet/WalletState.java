package com.openminis.app.mikova.wallet;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WalletStore.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/mikova/wallet/WalletState;", "", "balanceCents", "", "transactions", "", "Lcom/openminis/app/mikova/wallet/WalletTransaction;", "<init>", "(JLjava/util/List;)V", "getBalanceCents", "()J", "getTransactions", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class WalletState {
    public static final int $stable = 8;
    private final long balanceCents;
    private final List<WalletTransaction> transactions;

    public WalletState() {
        this(0L, null, 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WalletState copy$default(WalletState walletState, long j, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            j = walletState.balanceCents;
        }
        if ((i & 2) != 0) {
            list = walletState.transactions;
        }
        return walletState.copy(j, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getBalanceCents() {
        return this.balanceCents;
    }

    public final List<WalletTransaction> component2() {
        return this.transactions;
    }

    public final WalletState copy(long balanceCents, List<WalletTransaction> transactions) {
        Intrinsics.checkNotNullParameter(transactions, "transactions");
        return new WalletState(balanceCents, transactions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WalletState)) {
            return false;
        }
        WalletState walletState = (WalletState) other;
        return this.balanceCents == walletState.balanceCents && Intrinsics.areEqual(this.transactions, walletState.transactions);
    }

    public int hashCode() {
        return (Long.hashCode(this.balanceCents) * 31) + this.transactions.hashCode();
    }

    public String toString() {
        return "WalletState(balanceCents=" + this.balanceCents + ", transactions=" + this.transactions + ")";
    }

    public WalletState(long balanceCents, List<WalletTransaction> transactions) {
        Intrinsics.checkNotNullParameter(transactions, "transactions");
        this.balanceCents = balanceCents;
        this.transactions = transactions;
    }

    public /* synthetic */ WalletState(long j, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final long getBalanceCents() {
        return this.balanceCents;
    }

    public final List<WalletTransaction> getTransactions() {
        return this.transactions;
    }
}
