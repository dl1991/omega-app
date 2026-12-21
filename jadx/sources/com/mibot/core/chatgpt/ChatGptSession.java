package com.mibot.core.chatgpt;

import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: ChatGptSession.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 <2\u00020\u0001:\u0002<=BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\u0004\b\r\u0010\u000eBo\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\r\u0010\u0013J\u0006\u0010%\u001a\u00020\u0000J\u0006\u0010&\u001a\u00020\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\nHÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00030\fHÆ\u0003J_\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fHÆ\u0001J\u0013\u00100\u001a\u00020 2\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\u0010HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001J%\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u00002\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:H\u0001¢\u0006\u0002\b;R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00020 8F¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0011\u0010#\u001a\u00020 8F¢\u0006\u0006\u001a\u0004\b$\u0010\"¨\u0006>"}, d2 = {"Lcom/mibot/core/chatgpt/ChatGptSession;", "", "clientId", "", "sub", "email", "accessToken", "refreshToken", "idToken", "expiresAtMs", "", "scopes", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getClientId", "()Ljava/lang/String;", "getSub", "getEmail", "getAccessToken", "getRefreshToken", "getIdToken", "getExpiresAtMs", "()J", "getScopes", "()Ljava/util/List;", "signedIn", "", "getSignedIn", "()Z", "planUsage", "getPlanUsage", "signedOut", "toJson", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "Companion", "$serializer", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class ChatGptSession {
    private final String accessToken;
    private final String clientId;
    private final String email;
    private final long expiresAtMs;
    private final String idToken;
    private final String refreshToken;
    private final List<String> scopes;
    private final String sub;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final KSerializer<Object>[] $childSerializers = {null, null, null, null, null, null, null, new ArrayListSerializer(StringSerializer.INSTANCE)};
    private static final Json JSON = JsonKt.Json$default(null, new Function1() { // from class: com.mibot.core.chatgpt.ChatGptSession$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ChatGptSession.JSON$lambda$0((JsonBuilder) obj);
        }
    }, 1, null);

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChatGptSession copy$default(ChatGptSession chatGptSession, String str, String str2, String str3, String str4, String str5, String str6, long j, List list, int i, Object obj) {
        return chatGptSession.copy((i & 1) != 0 ? chatGptSession.clientId : str, (i & 2) != 0 ? chatGptSession.sub : str2, (i & 4) != 0 ? chatGptSession.email : str3, (i & 8) != 0 ? chatGptSession.accessToken : str4, (i & 16) != 0 ? chatGptSession.refreshToken : str5, (i & 32) != 0 ? chatGptSession.idToken : str6, (i & 64) != 0 ? chatGptSession.expiresAtMs : j, (i & 128) != 0 ? chatGptSession.scopes : list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSub() {
        return this.sub;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIdToken() {
        return this.idToken;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getExpiresAtMs() {
        return this.expiresAtMs;
    }

    public final List<String> component8() {
        return this.scopes;
    }

    public final ChatGptSession copy(String clientId, String sub, String email, String accessToken, String refreshToken, String idToken, long expiresAtMs, List<String> scopes) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(sub, "sub");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(refreshToken, "refreshToken");
        Intrinsics.checkNotNullParameter(idToken, "idToken");
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        return new ChatGptSession(clientId, sub, email, accessToken, refreshToken, idToken, expiresAtMs, scopes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatGptSession)) {
            return false;
        }
        ChatGptSession chatGptSession = (ChatGptSession) other;
        return Intrinsics.areEqual(this.clientId, chatGptSession.clientId) && Intrinsics.areEqual(this.sub, chatGptSession.sub) && Intrinsics.areEqual(this.email, chatGptSession.email) && Intrinsics.areEqual(this.accessToken, chatGptSession.accessToken) && Intrinsics.areEqual(this.refreshToken, chatGptSession.refreshToken) && Intrinsics.areEqual(this.idToken, chatGptSession.idToken) && this.expiresAtMs == chatGptSession.expiresAtMs && Intrinsics.areEqual(this.scopes, chatGptSession.scopes);
    }

    public int hashCode() {
        return (((((((((((((this.clientId.hashCode() * 31) + this.sub.hashCode()) * 31) + this.email.hashCode()) * 31) + this.accessToken.hashCode()) * 31) + this.refreshToken.hashCode()) * 31) + this.idToken.hashCode()) * 31) + Long.hashCode(this.expiresAtMs)) * 31) + this.scopes.hashCode();
    }

    public String toString() {
        return "ChatGptSession(clientId=" + this.clientId + ", sub=" + this.sub + ", email=" + this.email + ", accessToken=" + this.accessToken + ", refreshToken=" + this.refreshToken + ", idToken=" + this.idToken + ", expiresAtMs=" + this.expiresAtMs + ", scopes=" + this.scopes + ")";
    }

    public /* synthetic */ ChatGptSession(int seen0, String clientId, String sub, String email, String accessToken, String refreshToken, String idToken, long expiresAtMs, List scopes, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (seen0 & 3)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 3, ChatGptSession$$serializer.INSTANCE.getDescriptor());
        }
        this.clientId = clientId;
        this.sub = sub;
        if ((seen0 & 4) == 0) {
            this.email = "";
        } else {
            this.email = email;
        }
        if ((seen0 & 8) == 0) {
            this.accessToken = "";
        } else {
            this.accessToken = accessToken;
        }
        if ((seen0 & 16) == 0) {
            this.refreshToken = "";
        } else {
            this.refreshToken = refreshToken;
        }
        if ((seen0 & 32) == 0) {
            this.idToken = "";
        } else {
            this.idToken = idToken;
        }
        if ((seen0 & 64) == 0) {
            this.expiresAtMs = 0L;
        } else {
            this.expiresAtMs = expiresAtMs;
        }
        if ((seen0 & 128) == 0) {
            this.scopes = CollectionsKt.emptyList();
        } else {
            this.scopes = scopes;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(ChatGptSession self, CompositeEncoder output, SerialDescriptor serialDesc) {
        KSerializer<Object>[] kSerializerArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.clientId);
        output.encodeStringElement(serialDesc, 1, self.sub);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.email, "")) {
            output.encodeStringElement(serialDesc, 2, self.email);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.accessToken, "")) {
            output.encodeStringElement(serialDesc, 3, self.accessToken);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.refreshToken, "")) {
            output.encodeStringElement(serialDesc, 4, self.refreshToken);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.idToken, "")) {
            output.encodeStringElement(serialDesc, 5, self.idToken);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.expiresAtMs != 0) {
            output.encodeLongElement(serialDesc, 6, self.expiresAtMs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || !Intrinsics.areEqual(self.scopes, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 7, kSerializerArr[7], self.scopes);
        }
    }

    public ChatGptSession(String clientId, String sub, String email, String accessToken, String refreshToken, String idToken, long expiresAtMs, List<String> scopes) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(sub, "sub");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(refreshToken, "refreshToken");
        Intrinsics.checkNotNullParameter(idToken, "idToken");
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        this.clientId = clientId;
        this.sub = sub;
        this.email = email;
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.idToken = idToken;
        this.expiresAtMs = expiresAtMs;
        this.scopes = scopes;
    }

    public /* synthetic */ ChatGptSession(String str, String str2, String str3, String str4, String str5, String str6, long j, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? 0L : j, (i & 128) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getSub() {
        return this.sub;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final String getIdToken() {
        return this.idToken;
    }

    public final long getExpiresAtMs() {
        return this.expiresAtMs;
    }

    public final List<String> getScopes() {
        return this.scopes;
    }

    public final boolean getSignedIn() {
        if (this.accessToken.length() > 0) {
            return true;
        }
        return this.refreshToken.length() > 0;
    }

    public final boolean getPlanUsage() {
        return this.scopes.contains(ChatGptAuth.PLAN_SCOPE);
    }

    public final ChatGptSession signedOut() {
        return copy$default(this, null, null, null, "", "", "", 0L, null, 135, null);
    }

    public final String toJson() {
        return JSON.encodeToString(INSTANCE.serializer(), this);
    }

    /* JADX INFO: compiled from: ChatGptSession.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mibot/core/chatgpt/ChatGptSession$Companion;", "", "<init>", "()V", "JSON", "Lkotlinx/serialization/json/Json;", "fromJson", "Lcom/mibot/core/chatgpt/ChatGptSession;", "text", "", "serializer", "Lkotlinx/serialization/KSerializer;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ChatGptSession> serializer() {
            return ChatGptSession$$serializer.INSTANCE;
        }

        public final ChatGptSession fromJson(String text) {
            Object objM13175constructorimpl;
            if (text == null) {
                return null;
            }
            String it = !StringsKt.isBlank(text) ? text : null;
            if (it == null) {
                return null;
            }
            Companion $this$fromJson_u24lambda_u242_u24lambda_u241 = ChatGptSession.INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl((ChatGptSession) ChatGptSession.JSON.decodeFromString($this$fromJson_u24lambda_u242_u24lambda_u241.serializer(), it));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            return (ChatGptSession) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit JSON$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }
}
