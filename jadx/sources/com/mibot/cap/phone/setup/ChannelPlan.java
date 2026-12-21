package com.mibot.cap.phone.setup;

import com.mibot.core.shell.PairingChannelHealth;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PairingNotifier.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\n\u000bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0001\u0002\f\r¨\u0006\u000e"}, d2 = {"Lcom/mibot/cap/phone/setup/ChannelPlan;", "", "id", "", "getId", "()Ljava/lang/String;", "health", "Lcom/mibot/core/shell/PairingChannelHealth;", "getHealth", "()Lcom/mibot/core/shell/PairingChannelHealth;", "Create", "Use", "Lcom/mibot/cap/phone/setup/ChannelPlan$Create;", "Lcom/mibot/cap/phone/setup/ChannelPlan$Use;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ChannelPlan {
    PairingChannelHealth getHealth();

    String getId();

    /* JADX INFO: compiled from: PairingNotifier.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/mibot/cap/phone/setup/ChannelPlan$Create;", "Lcom/mibot/cap/phone/setup/ChannelPlan;", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "health", "Lcom/mibot/core/shell/PairingChannelHealth;", "getHealth", "()Lcom/mibot/core/shell/PairingChannelHealth;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Create implements ChannelPlan {
        public static final int $stable = 0;
        private final String id;

        public static /* synthetic */ Create copy$default(Create create, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = create.id;
            }
            return create.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final Create copy(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new Create(id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Create) && Intrinsics.areEqual(this.id, ((Create) other).id);
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        public String toString() {
            return "Create(id=" + this.id + ")";
        }

        public Create(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
        }

        @Override // com.mibot.cap.phone.setup.ChannelPlan
        public String getId() {
            return this.id;
        }

        @Override // com.mibot.cap.phone.setup.ChannelPlan
        public PairingChannelHealth getHealth() {
            return PairingChannelHealth.Ready;
        }
    }

    /* JADX INFO: compiled from: PairingNotifier.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/mibot/cap/phone/setup/ChannelPlan$Use;", "Lcom/mibot/cap/phone/setup/ChannelPlan;", "id", "", "health", "Lcom/mibot/core/shell/PairingChannelHealth;", "<init>", "(Ljava/lang/String;Lcom/mibot/core/shell/PairingChannelHealth;)V", "getId", "()Ljava/lang/String;", "getHealth", "()Lcom/mibot/core/shell/PairingChannelHealth;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Use implements ChannelPlan {
        public static final int $stable = 0;
        private final PairingChannelHealth health;
        private final String id;

        public static /* synthetic */ Use copy$default(Use use, String str, PairingChannelHealth pairingChannelHealth, int i, Object obj) {
            if ((i & 1) != 0) {
                str = use.id;
            }
            if ((i & 2) != 0) {
                pairingChannelHealth = use.health;
            }
            return use.copy(str, pairingChannelHealth);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final PairingChannelHealth getHealth() {
            return this.health;
        }

        public final Use copy(String id, PairingChannelHealth health) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(health, "health");
            return new Use(id, health);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Use)) {
                return false;
            }
            Use use = (Use) other;
            return Intrinsics.areEqual(this.id, use.id) && this.health == use.health;
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.health.hashCode();
        }

        public String toString() {
            return "Use(id=" + this.id + ", health=" + this.health + ")";
        }

        public Use(String id, PairingChannelHealth health) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(health, "health");
            this.id = id;
            this.health = health;
        }

        @Override // com.mibot.cap.phone.setup.ChannelPlan
        public PairingChannelHealth getHealth() {
            return this.health;
        }

        @Override // com.mibot.cap.phone.setup.ChannelPlan
        public String getId() {
            return this.id;
        }
    }
}
