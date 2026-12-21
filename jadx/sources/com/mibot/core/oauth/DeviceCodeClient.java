package com.mibot.core.oauth;

import androidx.core.app.NotificationCompat;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.model.HttpSupport;
import com.mibot.core.model.ModelError;
import com.mibot.core.model.RawResponse;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.FormBody;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: DeviceCode.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\"\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 (2\u00020\u0001:\u0001(BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\f¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u0011\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0017J\u0018\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J\u001e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0082@¢\u0006\u0002\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J\u0018\u0010%\u001a\u00020&2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\u0005H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/mibot/core/oauth/DeviceCodeClient;", "", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "deviceUrl", "", "tokenUrl", "clientId", "scope", "allowedHosts", "", "extraDeviceForm", "", "<init>", "(Lokhttp3/OkHttpClient;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Ljava/util/Map;)V", "json", "Lkotlinx/serialization/json/Json;", RootControl.KEY_START, "Lcom/mibot/core/oauth/DeviceGrant;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "poll", "Lcom/mibot/core/oauth/DevicePoll;", "deviceCode", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "interpret", NotificationCompat.CATEGORY_STATUS, "", ChatSearchUnits.BODY, "postForm", "Lcom/mibot/core/model/RawResponse;", ImagesContract.URL, "Lokhttp3/HttpUrl;", "form", "Lokhttp3/FormBody;", "(Lokhttp3/HttpUrl;Lokhttp3/FormBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "jsonObject", "Lkotlinx/serialization/json/JsonObject;", "failureOf", "Lcom/mibot/core/oauth/AccountSignInFailure;", "code", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeviceCodeClient {
    private static final long DEFAULT_EXPIRES_SEC = 900;
    private static final long DEFAULT_INTERVAL_SEC = 5;
    public static final String DEVICE_GRANT = "urn:ietf:params:oauth:grant-type:device_code";
    private final Set<String> allowedHosts;
    private final String clientId;
    private final String deviceUrl;
    private final Map<String, String> extraDeviceForm;
    private final OkHttpClient http;
    private final Json json;
    private final String scope;
    private final String tokenUrl;

    /* JADX INFO: renamed from: com.mibot.core.oauth.DeviceCodeClient$poll$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceCode.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.oauth.DeviceCodeClient", f = "DeviceCode.kt", i = {0}, l = {96}, m = "poll", n = {"this"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeviceCodeClient.this.poll(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.oauth.DeviceCodeClient$postForm$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeviceCode.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.oauth.DeviceCodeClient", f = "DeviceCode.kt", i = {}, l = {TarConstants.PREFIXLEN_XSTAR}, m = "postForm", n = {}, s = {})
    static final class C12391 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C12391(Continuation<? super C12391> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeviceCodeClient.this.postForm(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.oauth.DeviceCodeClient$start$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeviceCode.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.oauth.DeviceCodeClient", f = "DeviceCode.kt", i = {0}, l = {65}, m = RootControl.KEY_START, n = {"this"}, s = {"L$0"})
    static final class C12401 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12401(Continuation<? super C12401> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeviceCodeClient.this.start(this);
        }
    }

    public DeviceCodeClient(OkHttpClient http, String deviceUrl, String tokenUrl, String clientId, String scope, Set<String> allowedHosts, Map<String, String> extraDeviceForm) {
        Intrinsics.checkNotNullParameter(http, "http");
        Intrinsics.checkNotNullParameter(deviceUrl, "deviceUrl");
        Intrinsics.checkNotNullParameter(tokenUrl, "tokenUrl");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(allowedHosts, "allowedHosts");
        Intrinsics.checkNotNullParameter(extraDeviceForm, "extraDeviceForm");
        this.http = http;
        this.deviceUrl = deviceUrl;
        this.tokenUrl = tokenUrl;
        this.clientId = clientId;
        this.scope = scope;
        this.allowedHosts = allowedHosts;
        this.extraDeviceForm = extraDeviceForm;
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.mibot.core.oauth.DeviceCodeClient$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceCodeClient.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DeviceCodeClient(OkHttpClient okHttpClient, String str, String str2, String str3, String str4, Set set, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Map mapEmptyMap;
        if ((i & 64) == 0) {
            mapEmptyMap = map;
        } else {
            mapEmptyMap = MapsKt.emptyMap();
        }
        this(okHttpClient, str, str2, str3, str4, set, mapEmptyMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:68:0x0164  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:86:0x0198  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object start(Continuation<? super DeviceGrant> continuation) throws AccountSignInException {
        C12401 c12401;
        int i;
        Object objPostForm;
        DeviceCodeClient deviceCodeClient;
        String str;
        long jLongValue;
        long jLongValue2;
        Long longOrNull;
        Long longOrNull2;
        if (continuation instanceof C12401) {
            c12401 = (C12401) continuation;
            if ((c12401.label & Integer.MIN_VALUE) != 0) {
                c12401.label -= Integer.MIN_VALUE;
            } else {
                c12401 = new C12401(continuation);
            }
        } else {
            c12401 = new C12401(continuation);
        }
        Object obj = c12401.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = 1;
        Charset charset = null;
        Object[] objArr = 0;
        switch (c12401.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                HttpUrl httpUrlCheck = OauthUrls.INSTANCE.check(this.deviceUrl, this.allowedHosts);
                FormBody.Builder builderAdd = new FormBody.Builder(charset, i2, objArr == true ? 1 : 0).add("client_id", this.clientId).add("scope", this.scope);
                for (Map.Entry<String, String> entry : this.extraDeviceForm.entrySet()) {
                    builderAdd.add(entry.getKey(), entry.getValue());
                }
                FormBody formBodyBuild = builderAdd.build();
                c12401.L$0 = this;
                i = 1;
                c12401.label = 1;
                objPostForm = postForm(httpUrlCheck, formBodyBuild, c12401);
                if (objPostForm == coroutine_suspended) {
                    return coroutine_suspended;
                }
                deviceCodeClient = this;
                break;
                break;
            case 1:
                deviceCodeClient = (DeviceCodeClient) c12401.L$0;
                ResultKt.throwOnFailure(obj);
                i = 1;
                objPostForm = obj;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        RawResponse rawResponse = (RawResponse) objPostForm;
        JsonObject jsonObject = deviceCodeClient.jsonObject(rawResponse.getBody());
        if (jsonObject == null) {
            throw new AccountSignInException(AccountSignInFailure.Rejected, "http_" + rawResponse.getStatus(), null, 4, null);
        }
        if (rawResponse.getStatus() != 200) {
            String str2 = DeviceCodeKt.str(jsonObject, "error");
            if (str2 == null) {
                str2 = "http_" + rawResponse.getStatus();
            }
            throw new AccountSignInException(deviceCodeClient.failureOf(rawResponse.getStatus(), str2), str2, null, 4, null);
        }
        String str3 = DeviceCodeKt.str(jsonObject, "device_code");
        if (str3 != null) {
            if ((str3.length() > 0 ? i : 0) == 0) {
                str3 = null;
            }
            if (str3 != null) {
                String str4 = DeviceCodeKt.str(jsonObject, "user_code");
                if (str4 != null) {
                    String str5 = (str4.length() > 0 ? i : 0) != 0 ? str4 : null;
                    if (str5 != null) {
                        String str6 = DeviceCodeKt.str(jsonObject, "verification_uri");
                        if (str6 != null) {
                            String str7 = (str6.length() > 0 ? i : 0) != 0 ? str6 : null;
                            if (str7 != null) {
                                String str8 = DeviceCodeKt.str(jsonObject, "verification_uri_complete");
                                if (str8 == null) {
                                    str = null;
                                } else if ((str8.length() > 0 ? i : 0) != 0) {
                                    str = str8;
                                } else {
                                    str = null;
                                }
                                Object obj2 = jsonObject.get((Object) "expires_in");
                                JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                                if (jsonPrimitive == null || (longOrNull2 = JsonElementKt.getLongOrNull(jsonPrimitive)) == null) {
                                    jLongValue = 900;
                                } else {
                                    if ((longOrNull2.longValue() > 0 ? i : 0) == 0) {
                                        longOrNull2 = null;
                                    }
                                    if (longOrNull2 != null) {
                                        jLongValue = longOrNull2.longValue();
                                    } else {
                                        jLongValue = 900;
                                    }
                                }
                                long j = jLongValue;
                                Object obj3 = jsonObject.get((Object) "interval");
                                JsonPrimitive jsonPrimitive2 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                                if (jsonPrimitive2 == null || (longOrNull = JsonElementKt.getLongOrNull(jsonPrimitive2)) == null) {
                                    jLongValue2 = 5;
                                } else {
                                    Long l = ((longOrNull.longValue() > 0L ? 1 : (longOrNull.longValue() == 0L ? 0 : -1)) > 0 ? i : 0) != 0 ? longOrNull : null;
                                    if (l != null) {
                                        jLongValue2 = l.longValue();
                                    } else {
                                        jLongValue2 = 5;
                                    }
                                }
                                return new DeviceGrant(new DeviceChallenge(str5, str7, str, j, jLongValue2), str3);
                            }
                        }
                        throw new AccountSignInException(AccountSignInFailure.Rejected, "no_verification_uri", null, 4, null);
                    }
                }
                throw new AccountSignInException(AccountSignInFailure.Rejected, "no_user_code", null, 4, null);
            }
        }
        throw new AccountSignInException(AccountSignInFailure.Rejected, "no_device_code", null, 4, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object poll(String str, Continuation<? super DevicePoll> continuation) throws AccountSignInException {
        AnonymousClass1 anonymousClass1;
        Object objPostForm;
        DeviceCodeClient deviceCodeClient;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        try {
            switch (anonymousClass1.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    HttpUrl httpUrlCheck = OauthUrls.INSTANCE.check(this.tokenUrl, this.allowedHosts);
                    FormBody formBodyBuild = new FormBody.Builder(objArr2 == true ? 1 : 0, 1, objArr == true ? 1 : 0).add("client_id", this.clientId).add("device_code", str).add("grant_type", DEVICE_GRANT).build();
                    anonymousClass1.L$0 = this;
                    anonymousClass1.label = 1;
                    objPostForm = postForm(httpUrlCheck, formBodyBuild, anonymousClass1);
                    if (objPostForm == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    deviceCodeClient = this;
                    break;
                    break;
                case 1:
                    deviceCodeClient = (DeviceCodeClient) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(obj);
                    objPostForm = obj;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            RawResponse rawResponse = (RawResponse) objPostForm;
            return deviceCodeClient.interpret(rawResponse.getStatus(), rawResponse.getBody());
        } catch (AccountSignInException e) {
            Throwable cause = e.getCause();
            ModelError.Network network = cause instanceof ModelError ? (ModelError) cause : null;
            if (network == null) {
                network = new ModelError.Network(e);
            }
            return new DevicePoll.Failed(network);
        } catch (CancellationException e2) {
            throw e2;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:41:0x008a  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f5  */
    /* JADX WARN: Code restructure failed: missing block: B:100:?, code lost:
    
        return new com.mibot.core.oauth.DevicePoll.Rejected(r7, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0064, code lost:
    
        if (r7.equals("access_denied") == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007b, code lost:
    
        if (r7.equals("authorization_denied") == false) goto L39;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final DevicePoll interpret(int status, String body) {
        long jLongValue;
        Iterable iterableSplit$default;
        Long longOrNull;
        if (500 <= status && status < 600) {
            return new DevicePoll.Failed(new ModelError.Server(status));
        }
        JsonObject root = jsonObject(body);
        ArrayList arrayList = null;
        String err = root != null ? DeviceCodeKt.str(root, "error") : null;
        if (err == null) {
            if (status == 429) {
                return DevicePoll.SlowDown.INSTANCE;
            }
            if (status != 200 || root == null) {
                return new DevicePoll.Rejected("http_" + status, false);
            }
            String access = DeviceCodeKt.str(root, "access_token");
            if (access == null) {
                return new DevicePoll.Rejected("no_access_token", true);
            }
            String str = DeviceCodeKt.str(root, "refresh_token");
            String str2 = DeviceCodeKt.str(root, "id_token");
            Object obj = root.get("expires_in");
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (jsonPrimitive == null || (longOrNull = JsonElementKt.getLongOrNull(jsonPrimitive)) == null) {
                jLongValue = 900;
            } else {
                long it = longOrNull.longValue();
                if ((it > 0 ? 1 : 0) == 0) {
                    longOrNull = null;
                }
                if (longOrNull != null) {
                    jLongValue = longOrNull.longValue();
                } else {
                    jLongValue = 900;
                }
            }
            long j = jLongValue;
            String str3 = DeviceCodeKt.str(root, "scope");
            if (str3 != null && (iterableSplit$default = StringsKt.split$default((CharSequence) str3, new char[]{' '}, false, 0, 6, (Object) null)) != null) {
                Iterable $this$filter$iv = iterableSplit$default;
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    String it2 = (String) element$iv$iv;
                    if (it2.length() > 0) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                arrayList = (List) destination$iv$iv;
            }
            return new DevicePoll.Tokens(new OauthTokens(access, str, str2, j, arrayList == null ? CollectionsKt.emptyList() : arrayList, null, 32, null));
        }
        switch (err.hashCode()) {
            case -1929392607:
                break;
            case -1916631087:
                if (err.equals("authorization_pending")) {
                    return DevicePoll.Pending.INSTANCE;
                }
                return new DevicePoll.Rejected(err, status != 429);
            case -444618026:
                break;
            case 772475936:
                if (err.equals("slow_down")) {
                    return DevicePoll.SlowDown.INSTANCE;
                }
                return new DevicePoll.Rejected(err, status != 429);
            case 1612125279:
                if (err.equals("expired_token")) {
                    return new DevicePoll.Rejected(err, true);
                }
                return new DevicePoll.Rejected(err, status != 429);
            default:
                return new DevicePoll.Rejected(err, status != 429);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object postForm(HttpUrl url, FormBody form, Continuation<? super RawResponse> continuation) throws AccountSignInException {
        C12391 c12391;
        Object objExecute;
        if (continuation instanceof C12391) {
            c12391 = (C12391) continuation;
            if ((c12391.label & Integer.MIN_VALUE) != 0) {
                c12391.label -= Integer.MIN_VALUE;
            } else {
                c12391 = new C12391(continuation);
            }
        } else {
            c12391 = new C12391(continuation);
        }
        Object $result = c12391.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c12391.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    HttpSupport httpSupport = HttpSupport.INSTANCE;
                    OkHttpClient okHttpClient = this.http;
                    Request requestBuild = new Request.Builder().url(url).header(HttpHeaders.ACCEPT, "application/json").post(form).build();
                    c12391.label = 1;
                    objExecute = httpSupport.execute(okHttpClient, requestBuild, c12391);
                    if (objExecute == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objExecute = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return (RawResponse) objExecute;
        } catch (ModelError e) {
            AccountSignInFailure accountSignInFailure = AccountSignInFailure.Network;
            String message = e.getMessage();
            throw new AccountSignInException(accountSignInFailure, message != null ? StringsKt.take(message, 40) : null, e);
        } catch (CancellationException e2) {
            throw e2;
        }
    }

    private final JsonObject jsonObject(String body) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            DeviceCodeClient $this$jsonObject_u24lambda_u2411 = this;
            JsonElement toJsonElement = $this$jsonObject_u24lambda_u2411.json.parseToJsonElement(body);
            objM13175constructorimpl = Result.m13175constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (JsonObject) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    private final AccountSignInFailure failureOf(int status, String code) {
        boolean z = false;
        if (500 <= status && status < 600) {
            z = true;
        }
        if (z || status == 429) {
            return AccountSignInFailure.Network;
        }
        return Intrinsics.areEqual(code, "access_denied") ? AccountSignInFailure.Denied : AccountSignInFailure.Rejected;
    }
}
