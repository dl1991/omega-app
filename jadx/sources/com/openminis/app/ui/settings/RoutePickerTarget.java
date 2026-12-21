package com.openminis.app.ui.settings;

import androidx.webkit.Profile;
import com.openminis.app.network.NetworkScope;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkSettingsScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/ui/settings/RoutePickerTarget;", "", "<init>", "()V", Profile.DEFAULT_PROFILE_NAME, "Scope", "Provider", "Lcom/openminis/app/ui/settings/RoutePickerTarget$Default;", "Lcom/openminis/app/ui/settings/RoutePickerTarget$Provider;", "Lcom/openminis/app/ui/settings/RoutePickerTarget$Scope;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
abstract class RoutePickerTarget {
    public /* synthetic */ RoutePickerTarget(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: NetworkSettingsScreen.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/ui/settings/RoutePickerTarget$Default;", "Lcom/openminis/app/ui/settings/RoutePickerTarget;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Default extends RoutePickerTarget {
        public static final int $stable = 0;
        public static final Default INSTANCE = new Default();

        private Default() {
            super(null);
        }
    }

    private RoutePickerTarget() {
    }

    /* JADX INFO: compiled from: NetworkSettingsScreen.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/ui/settings/RoutePickerTarget$Scope;", "Lcom/openminis/app/ui/settings/RoutePickerTarget;", "scope", "Lcom/openminis/app/network/NetworkScope;", "<init>", "(Lcom/openminis/app/network/NetworkScope;)V", "getScope", "()Lcom/openminis/app/network/NetworkScope;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Scope extends RoutePickerTarget {
        public static final int $stable = 0;
        private final NetworkScope scope;

        public static /* synthetic */ Scope copy$default(Scope scope, NetworkScope networkScope, int i, Object obj) {
            if ((i & 1) != 0) {
                networkScope = scope.scope;
            }
            return scope.copy(networkScope);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final NetworkScope getScope() {
            return this.scope;
        }

        public final Scope copy(NetworkScope scope) {
            Intrinsics.checkNotNullParameter(scope, "scope");
            return new Scope(scope);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Scope) && this.scope == ((Scope) other).scope;
        }

        public int hashCode() {
            return this.scope.hashCode();
        }

        public String toString() {
            return "Scope(scope=" + this.scope + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Scope(NetworkScope scope) {
            super(null);
            Intrinsics.checkNotNullParameter(scope, "scope");
            this.scope = scope;
        }

        public final NetworkScope getScope() {
            return this.scope;
        }
    }

    /* JADX INFO: compiled from: NetworkSettingsScreen.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/ui/settings/RoutePickerTarget$Provider;", "Lcom/openminis/app/ui/settings/RoutePickerTarget;", "id", "", "label", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getLabel", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Provider extends RoutePickerTarget {
        public static final int $stable = 0;
        private final String id;
        private final String label;

        public static /* synthetic */ Provider copy$default(Provider provider, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = provider.id;
            }
            if ((i & 2) != 0) {
                str2 = provider.label;
            }
            return provider.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        public final Provider copy(String id, String label) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(label, "label");
            return new Provider(id, label);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Provider)) {
                return false;
            }
            Provider provider = (Provider) other;
            return Intrinsics.areEqual(this.id, provider.id) && Intrinsics.areEqual(this.label, provider.label);
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.label.hashCode();
        }

        public String toString() {
            return "Provider(id=" + this.id + ", label=" + this.label + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Provider(String id, String label) {
            super(null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(label, "label");
            this.id = id;
            this.label = label;
        }

        public final String getId() {
            return this.id;
        }

        public final String getLabel() {
            return this.label;
        }
    }
}
