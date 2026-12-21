package com.openminis.app.ui.chat;

import android.content.Context;
import android.util.Log;
import com.openminis.app.agent.userask.UserAskNotificationPlan;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.RoutingStrategy;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.provider.LLMProvider;
import com.openminis.app.provider.ProviderFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.JobKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: TitleCandidates.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001:\u00016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ6\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u0006\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012J¤\u0001\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u000f2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u001b2\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u001b2\u0018\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\r0\u001b2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\u001bJ0\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0012J0\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010#\u001a\u00020$2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010%J\u001a\u0010&\u001a\u00020\t2\n\u0010'\u001a\u00060(j\u0002`)H\u0086@¢\u0006\u0002\u0010*J\u008a\u0001\u0010+\u001a\u0004\u0018\u0001H,\"\b\b\u0000\u0010,*\u00020\u00012\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u0006\u0010.\u001a\u00020\u00122\b\b\u0002\u0010/\u001a\u00020\u00052\b\b\u0002\u00100\u001a\u00020\u00072\u001e\b\u0002\u00101\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t02\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001b2$\u00103\u001a \b\u0001\u0012\u0004\u0012\u00020\u000b\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001H,02\u0012\u0006\u0012\u0004\u0018\u00010\u000104H\u0086@¢\u0006\u0002\u00105R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/openminis/app/ui/chat/TitleCandidates;", "", "<init>", "()V", "MAX_TRIES", "", "AUTO_PAUSE_MS", "", "isTitleEligible", "", "entry", "Lcom/openminis/app/data/model/ModelEntry;", "expandGroup", "", "group", "Lcom/openminis/app/data/model/ModelGroup;", "available", "sessionId", "", "preferredEntryId", "order", "subGroup", "primary", "Lcom/openminis/app/ui/chat/TitleCandidates$PrimarySource;", "sessionModelId", "defaultPrimaryGroup", "pool", "Lkotlin/Function1;", "availableMembers", "isAvailable", "forSession", "repo", "Lcom/openminis/app/data/repository/ProviderRepository;", "providerFor", "Lcom/openminis/app/provider/LLMProvider;", "context", "Landroid/content/Context;", "(Lcom/openminis/app/data/repository/ProviderRepository;Landroid/content/Context;Lcom/openminis/app/data/model/ModelEntry;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isRealCancellation", "e", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "(Ljava/util/concurrent/CancellationException;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "walk", "T", "candidates", "origin", "maxTries", "pauseMs", "shouldStop", "Lkotlin/coroutines/Continuation;", "tryOne", "Lkotlin/Function2;", "(Ljava/util/List;Ljava/lang/String;IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "PrimarySource", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class TitleCandidates {
    public static final int $stable = 0;
    public static final long AUTO_PAUSE_MS = 1500;
    public static final TitleCandidates INSTANCE = new TitleCandidates();
    public static final int MAX_TRIES = 6;

    /* JADX INFO: compiled from: TitleCandidates.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RoutingStrategy.values().length];
            try {
                iArr[RoutingStrategy.loadBalance.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[RoutingStrategy.fallback.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.TitleCandidates$providerFor$1, reason: invalid class name */
    /* JADX INFO: compiled from: TitleCandidates.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.TitleCandidates", f = "TitleCandidates.kt", i = {0, 0, 0, 0}, l = {208}, m = "providerFor", n = {"context", "entry", "sessionId", "instance"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TitleCandidates.this.providerFor(null, null, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.TitleCandidates$walk$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TitleCandidates.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.TitleCandidates", f = "TitleCandidates.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, SendReturnMode.PREF_SEND, SendReturnMode.PREF_SEND, SendReturnMode.PREF_SEND, SendReturnMode.PREF_SEND, SendReturnMode.PREF_SEND, SendReturnMode.PREF_SEND, SendReturnMode.PREF_SEND, SendReturnMode.PREF_SEND, SendReturnMode.PREF_SEND, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3}, l = {252, 258, 260, 272}, m = "walk", n = {"this", "candidates", "origin", "shouldStop", "tryOne", "tries", "entry", "pauseMs", "idx", "this", "candidates", "origin", "shouldStop", "tryOne", "tries", "entry", "pauseMs", "idx", "this", "candidates", "origin", "shouldStop", "tryOne", "tries", "entry", "e", "pauseMs", "idx", "this", "candidates", "origin", "shouldStop", "tryOne", "tries", "pauseMs"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "J$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "J$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$8", "J$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0"})
    static final class C01571<T> extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        C01571(Continuation<? super C01571> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TitleCandidates.this.walk(null, null, 0, 0L, null, null, (Continuation) this);
        }
    }

    private TitleCandidates() {
    }

    /* JADX INFO: compiled from: TitleCandidates.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00062\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lcom/openminis/app/ui/chat/TitleCandidates$PrimarySource;", "", "<init>", "()V", "Group", "Entry", "Companion", "Lcom/openminis/app/ui/chat/TitleCandidates$PrimarySource$Entry;", "Lcom/openminis/app/ui/chat/TitleCandidates$PrimarySource$Group;", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public static abstract class PrimarySource {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        public /* synthetic */ PrimarySource(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: TitleCandidates.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/ui/chat/TitleCandidates$PrimarySource$Group;", "Lcom/openminis/app/ui/chat/TitleCandidates$PrimarySource;", "groupId", "", "preferredEntryId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getGroupId", "()Ljava/lang/String;", "getPreferredEntryId", "component1", "component2", "copy", "equals", "", UserAskNotificationPlan.ACTION_OTHER, "", "hashCode", "", "toString", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
        public static final /* data */ class Group extends PrimarySource {
            public static final int $stable = 0;
            private final String groupId;
            private final String preferredEntryId;

            public static /* synthetic */ Group copy$default(Group group, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = group.groupId;
                }
                if ((i & 2) != 0) {
                    str2 = group.preferredEntryId;
                }
                return group.copy(str, str2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getGroupId() {
                return this.groupId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getPreferredEntryId() {
                return this.preferredEntryId;
            }

            public final Group copy(String groupId, String preferredEntryId) {
                Intrinsics.checkNotNullParameter(groupId, "groupId");
                return new Group(groupId, preferredEntryId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Group)) {
                    return false;
                }
                Group group = (Group) other;
                return Intrinsics.areEqual(this.groupId, group.groupId) && Intrinsics.areEqual(this.preferredEntryId, group.preferredEntryId);
            }

            public int hashCode() {
                return (this.groupId.hashCode() * 31) + (this.preferredEntryId == null ? 0 : this.preferredEntryId.hashCode());
            }

            public String toString() {
                return "Group(groupId=" + this.groupId + ", preferredEntryId=" + this.preferredEntryId + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Group(String groupId, String preferredEntryId) {
                super(null);
                Intrinsics.checkNotNullParameter(groupId, "groupId");
                this.groupId = groupId;
                this.preferredEntryId = preferredEntryId;
            }

            public final String getGroupId() {
                return this.groupId;
            }

            public final String getPreferredEntryId() {
                return this.preferredEntryId;
            }
        }

        private PrimarySource() {
        }

        /* JADX INFO: compiled from: TitleCandidates.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/ui/chat/TitleCandidates$PrimarySource$Entry;", "Lcom/openminis/app/ui/chat/TitleCandidates$PrimarySource;", "entryId", "", "<init>", "(Ljava/lang/String;)V", "getEntryId", "()Ljava/lang/String;", "component1", "copy", "equals", "", UserAskNotificationPlan.ACTION_OTHER, "", "hashCode", "", "toString", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
        public static final /* data */ class Entry extends PrimarySource {
            public static final int $stable = 0;
            private final String entryId;

            public static /* synthetic */ Entry copy$default(Entry entry, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = entry.entryId;
                }
                return entry.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getEntryId() {
                return this.entryId;
            }

            public final Entry copy(String entryId) {
                Intrinsics.checkNotNullParameter(entryId, "entryId");
                return new Entry(entryId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Entry) && Intrinsics.areEqual(this.entryId, ((Entry) other).entryId);
            }

            public int hashCode() {
                return this.entryId.hashCode();
            }

            public String toString() {
                return "Entry(entryId=" + this.entryId + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Entry(String entryId) {
                super(null);
                Intrinsics.checkNotNullParameter(entryId, "entryId");
                this.entryId = entryId;
            }

            public final String getEntryId() {
                return this.entryId;
            }
        }

        /* JADX INFO: compiled from: TitleCandidates.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/ui/chat/TitleCandidates$PrimarySource$Companion;", "", "<init>", "()V", "parse", "Lcom/openminis/app/ui/chat/TitleCandidates$PrimarySource;", "bindingJson", "", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final PrimarySource parse(String bindingJson) {
                Group group;
                String str = bindingJson;
                if (str == null || StringsKt.isBlank(str)) {
                    return null;
                }
                try {
                    JSONObject obj = new JSONObject(bindingJson);
                    String strOptString = obj.optString("type");
                    if (!Intrinsics.areEqual(strOptString, "group")) {
                        if (!Intrinsics.areEqual(strOptString, "entry")) {
                            return null;
                        }
                        String it = obj.optString("entryId");
                        Intrinsics.checkNotNull(it);
                        if (!(it.length() > 0)) {
                            it = null;
                        }
                        return it != null ? new Entry(it) : null;
                    }
                    String it2 = obj.optString("groupId");
                    Intrinsics.checkNotNull(it2);
                    if (!(it2.length() > 0)) {
                        it2 = null;
                    }
                    if (it2 != null) {
                        String e = obj.optString("lastEntryId");
                        Intrinsics.checkNotNull(e);
                        if (!(e.length() > 0)) {
                            e = null;
                        }
                        group = new Group(it2, e);
                    } else {
                        group = null;
                    }
                    return group;
                } catch (Exception e2) {
                    return null;
                }
            }
        }
    }

    public final boolean isTitleEligible(ModelEntry entry) {
        boolean nonChatId;
        Intrinsics.checkNotNullParameter(entry, "entry");
        List outs = entry.getModel().getOutputModalities();
        boolean outputsText = outs == null || outs.isEmpty() || outs.contains("text");
        String idLower = entry.getModel().getId().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(idLower, "toLowerCase(...)");
        Iterable $this$any$iv = CollectionsKt.listOf(new String[]{"tts", "voiceclone", "voicedesign", "embedding", "embed-", "whisper", "image", "video"});
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    String it2 = (String) element$iv;
                    if (StringsKt.contains$default(idLower, it2, false, 2, (Object) null)) {
                        nonChatId = true;
                        break;
                    }
                } else {
                    nonChatId = false;
                    break;
                }
            }
        } else {
            nonChatId = false;
        }
        return outputsText && !nonChatId;
    }

    public static /* synthetic */ List expandGroup$default(TitleCandidates titleCandidates, ModelGroup modelGroup, List list, String str, String str2, int i, Object obj) {
        if ((i & 8) != 0) {
            str2 = null;
        }
        return titleCandidates.expandGroup(modelGroup, list, str, str2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final List<ModelEntry> expandGroup(ModelGroup group, List<ModelEntry> available, String sessionId, String preferredEntryId) throws NoWhenBranchMatchedException {
        int start;
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(available, "available");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (available.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        int index$iv = 0;
        Iterator<ModelEntry> it = available.iterator();
        while (true) {
            if (!it.hasNext()) {
                index$iv = -1;
                break;
            }
            Object item$iv = it.next();
            ModelEntry it2 = (ModelEntry) item$iv;
            if (Intrinsics.areEqual(it2.getId(), preferredEntryId)) {
                break;
            }
            index$iv++;
        }
        Integer numValueOf = Integer.valueOf(index$iv);
        int it3 = numValueOf.intValue();
        if (!(it3 >= 0)) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            start = numValueOf.intValue();
        } else {
            switch (WhenMappings.$EnumSwitchMapping$0[group.getStrategy().ordinal()]) {
                case SendReturnMode.PREF_SEND /* 1 */:
                    start = Math.floorMod(sessionId.hashCode(), available.size());
                    break;
                case 2:
                    start = 0;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        int size = available.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            int it4 = i;
            arrayList.add(available.get((start + it4) % available.size()));
        }
        return arrayList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final List<ModelEntry> order(String sessionId, ModelGroup subGroup, PrimarySource primary, String sessionModelId, ModelGroup defaultPrimaryGroup, List<ModelEntry> pool, Function1<? super String, ModelGroup> group, Function1<? super String, ModelEntry> entry, Function1<? super ModelGroup, ? extends List<ModelEntry>> availableMembers, Function1<? super ModelEntry, Boolean> isAvailable) throws NoWhenBranchMatchedException {
        List ordered;
        HashSet seen;
        Object element$iv;
        ModelEntry it;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(pool, "pool");
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(availableMembers, "availableMembers");
        Intrinsics.checkNotNullParameter(isAvailable, "isAvailable");
        List ordered2 = new ArrayList();
        HashSet seen2 = new HashSet();
        order$pushGroup$default(availableMembers, sessionId, seen2, isAvailable, ordered2, subGroup, null, 64, null);
        if (primary instanceof PrimarySource.Group) {
            order$pushGroup(availableMembers, sessionId, seen2, isAvailable, ordered2, (ModelGroup) group.invoke(((PrimarySource.Group) primary).getGroupId()), ((PrimarySource.Group) primary).getPreferredEntryId());
            ordered = ordered2;
            seen = seen2;
        } else if (primary instanceof PrimarySource.Entry) {
            ordered = ordered2;
            seen = seen2;
            order$push(seen, isAvailable, ordered, (ModelEntry) entry.invoke(((PrimarySource.Entry) primary).getEntryId()));
        } else {
            ordered = ordered2;
            seen = seen2;
            if (primary != null) {
                throw new NoWhenBranchMatchedException();
            }
        }
        if (ordered.isEmpty()) {
            String str = sessionModelId;
            if (!(str == null || str.length() == 0)) {
                List<ModelEntry> $this$firstOrNull$iv = pool;
                Iterator it2 = $this$firstOrNull$iv.iterator();
                do {
                    if (!it2.hasNext()) {
                        element$iv = null;
                        break;
                    }
                    element$iv = it2.next();
                    it = (ModelEntry) element$iv;
                } while (!(Intrinsics.areEqual(it.getModel().getId(), sessionModelId) && ((Boolean) isAvailable.invoke(it)).booleanValue()));
                order$push(seen, isAvailable, ordered, (ModelEntry) element$iv);
            }
        }
        HashSet seen3 = seen;
        List ordered3 = ordered;
        order$pushGroup$default(availableMembers, sessionId, seen, isAvailable, ordered, defaultPrimaryGroup, null, 64, null);
        List<ModelEntry> $this$forEach$iv = pool;
        for (Object element$iv2 : $this$forEach$iv) {
            ModelEntry p0 = (ModelEntry) element$iv2;
            order$push(seen3, isAvailable, ordered3, p0);
        }
        return ordered3;
    }

    private static final void order$push(HashSet<String> hashSet, Function1<? super ModelEntry, Boolean> function1, List<ModelEntry> list, ModelEntry e) {
        if (e == null || !hashSet.add(e.getId()) || !((Boolean) function1.invoke(e)).booleanValue() || !INSTANCE.isTitleEligible(e)) {
            return;
        }
        list.add(e);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    static /* synthetic */ void order$pushGroup$default(Function1 function1, String str, HashSet hashSet, Function1 function2, List list, ModelGroup modelGroup, String str2, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 64) != 0) {
            str2 = null;
        }
        order$pushGroup(function1, str, hashSet, function2, list, modelGroup, str2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void order$pushGroup(Function1<? super ModelGroup, ? extends List<ModelEntry>> function1, String $sessionId, HashSet<String> hashSet, Function1<? super ModelEntry, Boolean> function2, List<ModelEntry> list, ModelGroup g, String preferred) throws NoWhenBranchMatchedException {
        if (g == null) {
            return;
        }
        Iterable $this$forEach$iv = INSTANCE.expandGroup(g, (List) function1.invoke(g), $sessionId, preferred);
        for (Object element$iv : $this$forEach$iv) {
            ModelEntry p0 = (ModelEntry) element$iv;
            order$push(hashSet, function2, list, p0);
        }
    }

    public final List<ModelEntry> forSession(final ProviderRepository repo, String sessionId, PrimarySource primary, String sessionModelId) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        final ProviderConfig config = (ProviderConfig) repo.getConfig().getValue();
        final HashMap instanceUsable = new HashMap();
        Iterable $this$associateBy$iv = config.getModelEntries();
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
        final Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv : $this$associateBy$iv) {
            destination$iv$iv.put(((ModelEntry) element$iv$iv).getId(), element$iv$iv);
        }
        String it = repo.getDefaultSubGroupId();
        ModelGroup modelGroupGroup = it != null ? repo.group(it) : null;
        String it2 = repo.getDefaultPrimaryGroupId();
        return order(sessionId, modelGroupGroup, primary, sessionModelId, it2 != null ? repo.group(it2) : null, repo.allVisibleEntries(), new Function1() { // from class: com.openminis.app.ui.chat.TitleCandidates$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return TitleCandidates.forSession$lambda$11(repo, (String) obj);
            }
        }, new Function1() { // from class: com.openminis.app.ui.chat.TitleCandidates$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return TitleCandidates.forSession$lambda$12(destination$iv$iv, (String) obj);
            }
        }, new Function1() { // from class: com.openminis.app.ui.chat.TitleCandidates$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return TitleCandidates.forSession$lambda$15(destination$iv$iv, instanceUsable, config, repo, (ModelGroup) obj);
            }
        }, new AnonymousClass6(instanceUsable, config, repo));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean forSession$isAvailable(HashMap<String, Boolean> map, ProviderConfig config, ProviderRepository $repo, ModelEntry e) {
        Boolean boolValueOf;
        Object next;
        ProviderInstance it;
        boolean z = false;
        if (e.isHidden()) {
            return false;
        }
        HashMap<String, Boolean> $this$getOrPut$iv = map;
        String providerInstanceId = e.getProviderInstanceId();
        Boolean bool = $this$getOrPut$iv.get(providerInstanceId);
        if (bool == null) {
            Iterator it2 = config.getInstances().iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                it = (ProviderInstance) next;
            } while (!Intrinsics.areEqual(it.getId(), e.getProviderInstanceId()));
            ProviderInstance inst = (ProviderInstance) next;
            if (inst != null && inst.isEnabled() && $repo.hasAnyCredential(inst)) {
                z = true;
            }
            boolValueOf = Boolean.valueOf(z);
            $this$getOrPut$iv.put(providerInstanceId, boolValueOf);
        } else {
            boolValueOf = bool;
        }
        return boolValueOf.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ModelGroup forSession$lambda$11(ProviderRepository $repo, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return $repo.group(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ModelEntry forSession$lambda$12(Map $entriesById, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return (ModelEntry) $entriesById.get(id);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.TitleCandidates$forSession$6, reason: invalid class name */
    /* JADX INFO: compiled from: TitleCandidates.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    /* synthetic */ class AnonymousClass6 extends FunctionReferenceImpl implements Function1<ModelEntry, Boolean> {
        final /* synthetic */ ProviderConfig $config;
        final /* synthetic */ HashMap<String, Boolean> $instanceUsable;
        final /* synthetic */ ProviderRepository $repo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass6(HashMap<String, Boolean> map, ProviderConfig providerConfig, ProviderRepository providerRepository) {
            super(1, Intrinsics.Kotlin.class, "isAvailable", "forSession$isAvailable(Ljava/util/HashMap;Lcom/openminis/app/data/model/ProviderConfig;Lcom/openminis/app/data/repository/ProviderRepository;Lcom/openminis/app/data/model/ModelEntry;)Z", 0);
            this.$instanceUsable = map;
            this.$config = providerConfig;
            this.$repo = providerRepository;
        }

        public final Boolean invoke(ModelEntry p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return Boolean.valueOf(TitleCandidates.forSession$isAvailable(this.$instanceUsable, this.$config, this.$repo, p0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List forSession$lambda$15(Map $entriesById, HashMap $instanceUsable, ProviderConfig $config, ProviderRepository $repo, ModelGroup g) {
        Intrinsics.checkNotNullParameter(g, "g");
        Iterable $this$mapNotNull$iv = g.getMemberEntryIds();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            String it = (String) element$iv$iv$iv;
            ModelEntry modelEntry = (ModelEntry) $entriesById.get(it);
            if (modelEntry != null) {
                destination$iv$iv.add(modelEntry);
            }
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ModelEntry p0 = (ModelEntry) element$iv$iv;
            if (forSession$isAvailable($instanceUsable, $config, $repo, p0)) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object providerFor(ProviderRepository repo, Context context, ModelEntry modelEntry, String str, Continuation<? super LLMProvider> continuation) {
        AnonymousClass1 anonymousClass1;
        Context context2;
        String sessionId;
        ModelEntry entry;
        Object objRequestCredential;
        ProviderInstance instance;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object $result = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass2.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                context2 = context;
                sessionId = str;
                entry = modelEntry;
                ProviderInstance instance2 = repo.instance(entry.getProviderInstanceId());
                if (instance2 == null) {
                    return null;
                }
                anonymousClass2.L$0 = context2;
                anonymousClass2.L$1 = entry;
                anonymousClass2.L$2 = sessionId;
                anonymousClass2.L$3 = instance2;
                anonymousClass2.label = 1;
                objRequestCredential = repo.requestCredential(instance2, anonymousClass2);
                if (objRequestCredential == coroutine_suspended) {
                    return coroutine_suspended;
                }
                instance = instance2;
                break;
            case SendReturnMode.PREF_SEND /* 1 */:
                instance = (ProviderInstance) anonymousClass2.L$3;
                sessionId = (String) anonymousClass2.L$2;
                ModelEntry entry2 = (ModelEntry) anonymousClass2.L$1;
                context2 = (Context) anonymousClass2.L$0;
                ResultKt.throwOnFailure($result);
                entry = entry2;
                objRequestCredential = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String apiKey = (String) objRequestCredential;
        if (apiKey == null) {
            return null;
        }
        try {
            return ProviderFactory.INSTANCE.create(instance, apiKey, entry.getModel(), context2, sessionId, entry.getOverrides());
        } catch (Exception e) {
            Log.w("TitleGen", "provider creation failed for " + entry.getModel().getId() + ": " + e.getMessage());
            return null;
        }
    }

    public final Object isRealCancellation(CancellationException e, Continuation<? super Boolean> continuation) {
        return Boxing.boxBoolean(e.getCause() == null || !JobKt.isActive(continuation.getContext()));
    }

    /* JADX WARN: Code duplicated, block: B:23:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:25:0x0212 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0213  */
    /* JADX WARN: Code duplicated, block: B:29:0x0235  */
    /* JADX WARN: Code duplicated, block: B:31:0x0265  */
    /* JADX WARN: Code duplicated, block: B:43:0x02d9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x02da  */
    /* JADX WARN: Code duplicated, block: B:75:0x04a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:78:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:82:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:84:0x0513 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:85:0x0514  */
    /* JADX WARN: Code duplicated, block: B:87:0x0539  */
    /* JADX WARN: Code duplicated, block: B:88:0x053d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x0514 -> B:86:0x0523). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final <T> java.lang.Object walk(java.util.List<com.openminis.app.data.model.ModelEntry> r28, java.lang.String r29, int r30, long r31, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super java.lang.Boolean>, ? extends java.lang.Object> r33, kotlin.jvm.functions.Function2<? super com.openminis.app.data.model.ModelEntry, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r34, kotlin.coroutines.Continuation<? super T> r35) {
        /*
            Method dump skipped, instruction units count: 1452
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.TitleCandidates.walk(java.util.List, java.lang.String, int, long, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.TitleCandidates$walk$2, reason: invalid class name */
    /* JADX INFO: compiled from: TitleCandidates.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.TitleCandidates$walk$2", f = "TitleCandidates.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        public final Object invoke(Continuation<? super Boolean> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxBoolean(false);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
