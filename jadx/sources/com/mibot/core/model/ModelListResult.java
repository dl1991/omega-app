package com.mibot.core.model;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelCatalog.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/mibot/core/model/ModelListResult;", "", "Ok", "Failed", "Lcom/mibot/core/model/ModelListResult$Failed;", "Lcom/mibot/core/model/ModelListResult$Ok;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ModelListResult {

    /* JADX INFO: compiled from: ModelCatalog.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/mibot/core/model/ModelListResult$Ok;", "Lcom/mibot/core/model/ModelListResult;", "models", "", "Lcom/mibot/core/model/ListedModel;", "<init>", "(Ljava/util/List;)V", "getModels", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Ok implements ModelListResult {
        private final List<ListedModel> models;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Ok copy$default(Ok ok, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = ok.models;
            }
            return ok.copy(list);
        }

        public final List<ListedModel> component1() {
            return this.models;
        }

        public final Ok copy(List<ListedModel> models) {
            Intrinsics.checkNotNullParameter(models, "models");
            return new Ok(models);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Ok) && Intrinsics.areEqual(this.models, ((Ok) other).models);
        }

        public int hashCode() {
            return this.models.hashCode();
        }

        public String toString() {
            return "Ok(models=" + this.models + ")";
        }

        public Ok(List<ListedModel> models) {
            Intrinsics.checkNotNullParameter(models, "models");
            this.models = models;
        }

        public final List<ListedModel> getModels() {
            return this.models;
        }
    }

    /* JADX INFO: compiled from: ModelCatalog.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/mibot/core/model/ModelListResult$Failed;", "Lcom/mibot/core/model/ModelListResult;", HelperHandoff.KEY_REASON, "Lcom/mibot/core/model/ListFailure;", "detail", "", "<init>", "(Lcom/mibot/core/model/ListFailure;Ljava/lang/String;)V", "getReason", "()Lcom/mibot/core/model/ListFailure;", "getDetail", "()Ljava/lang/String;", "message", "getMessage", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Failed implements ModelListResult {
        private final String detail;
        private final ListFailure reason;

        public static /* synthetic */ Failed copy$default(Failed failed, ListFailure listFailure, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                listFailure = failed.reason;
            }
            if ((i & 2) != 0) {
                str = failed.detail;
            }
            return failed.copy(listFailure, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ListFailure getReason() {
            return this.reason;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDetail() {
            return this.detail;
        }

        public final Failed copy(ListFailure reason, String detail) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            Intrinsics.checkNotNullParameter(detail, "detail");
            return new Failed(reason, detail);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failed)) {
                return false;
            }
            Failed failed = (Failed) other;
            return this.reason == failed.reason && Intrinsics.areEqual(this.detail, failed.detail);
        }

        public int hashCode() {
            return (this.reason.hashCode() * 31) + this.detail.hashCode();
        }

        public String toString() {
            return "Failed(reason=" + this.reason + ", detail=" + this.detail + ")";
        }

        public Failed(ListFailure reason, String detail) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            Intrinsics.checkNotNullParameter(detail, "detail");
            this.reason = reason;
            this.detail = detail;
        }

        public /* synthetic */ Failed(ListFailure listFailure, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(listFailure, (i & 2) != 0 ? "" : str);
        }

        public final String getDetail() {
            return this.detail;
        }

        public final ListFailure getReason() {
            return this.reason;
        }

        public final String getMessage() {
            if (this.detail.length() == 0) {
                return this.reason.getText();
            }
            return this.reason.getText() + "(" + this.detail + ")";
        }
    }
}
