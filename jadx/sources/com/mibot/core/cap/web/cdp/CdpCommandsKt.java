package com.mibot.core.cap.web.cdp;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.cap.phone.a11y.AndroidScreen;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.data.model.VoiceRole;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: CdpCommands.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\n\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u001aD\u0010\u0006\u001a\u00020\u0003*\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u000b\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000e\u001a<\u0010\u000f\u001a\u00020\u0003*\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u0013\u001a:\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0015*\u00020\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u0016\u001aH\u0010\u0017\u001a\u00020\u0018*\u00020\u00072\b\b\u0002\u0010\u0019\u001a\u00020\u00052\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u001b\u001a\u00020\u00012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u001c\u001a^\u0010\u001d\u001a\u00020\u001e*\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\b\b\u0002\u0010#\u001a\u00020\u00052\b\b\u0002\u0010$\u001a\u00020\u00112\b\b\u0002\u0010%\u001a\u00020\u00112\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010&\u001a.\u0010'\u001a\u00020\u001e*\u00020\u00072\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0086@¢\u0006\u0002\u0010(\u001a(\u0010)\u001a\u00020\u001e*\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010*¨\u0006+"}, d2 = {"mainFrameNavigated", "", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lkotlinx/serialization/json/JsonObject;", "frameId", "", "evaluate", "Lcom/mibot/core/cap/web/cdp/CdpSession;", "expression", "sessionId", "awaitPromise", "returnByValue", "timeoutMs", "", "(Lcom/mibot/core/cap/web/cdp/CdpSession;Ljava/lang/String;Ljava/lang/String;ZZJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDocument", "depth", "", "pierce", "(Lcom/mibot/core/cap/web/cdp/CdpSession;IZLjava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFullAXTree", "", "(Lcom/mibot/core/cap/web/cdp/CdpSession;Ljava/lang/Integer;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "captureScreenshot", "", "format", "quality", "captureBeyondViewport", "(Lcom/mibot/core/cap/web/cdp/CdpSession;Ljava/lang/String;Ljava/lang/Integer;ZLjava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dispatchMouseEvent", "", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "x", "", "y", "button", "clickCount", "modifiers", "(Lcom/mibot/core/cap/web/cdp/CdpSession;Ljava/lang/String;DDLjava/lang/String;IILjava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "click", "(Lcom/mibot/core/cap/web/cdp/CdpSession;DDLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enableNetwork", "(Lcom/mibot/core/cap/web/cdp/CdpSession;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CdpCommandsKt {

    /* JADX INFO: renamed from: com.mibot.core.cap.web.cdp.CdpCommandsKt$captureScreenshot$1, reason: invalid class name */
    /* JADX INFO: compiled from: CdpCommands.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.cdp.CdpCommandsKt", f = "CdpCommands.kt", i = {}, l = {AndroidScreen.SYSTEM_ACTION_REQUEST}, m = "captureScreenshot", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CdpCommandsKt.captureScreenshot(null, null, null, false, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.cdp.CdpCommandsKt$click$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CdpCommands.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.cdp.CdpCommandsKt", f = "CdpCommands.kt", i = {0, 0, 0, 0}, l = {TarConstants.PREFIXLEN_XSTAR, 132}, m = "click", n = {"$this$click", "sessionId", "x", "y"}, s = {"L$0", "L$1", "D$0", "D$1"})
    static final class C11941 extends ContinuationImpl {
        double D$0;
        double D$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C11941(Continuation<? super C11941> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CdpCommandsKt.click(null, 0.0d, 0.0d, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.cdp.CdpCommandsKt$evaluate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CdpCommands.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.cdp.CdpCommandsKt", f = "CdpCommands.kt", i = {}, l = {40}, m = "evaluate", n = {}, s = {})
    static final class C11951 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C11951(Continuation<? super C11951> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CdpCommandsKt.evaluate(null, null, null, false, false, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.cdp.CdpCommandsKt$getDocument$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CdpCommands.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.cdp.CdpCommandsKt", f = "CdpCommands.kt", i = {}, l = {60}, m = "getDocument", n = {}, s = {})
    static final class C11961 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C11961(Continuation<? super C11961> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CdpCommandsKt.getDocument(null, 0, false, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.cdp.CdpCommandsKt$getFullAXTree$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CdpCommands.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.cdp.CdpCommandsKt", f = "CdpCommands.kt", i = {}, l = {75}, m = "getFullAXTree", n = {}, s = {})
    static final class C11971 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C11971(Continuation<? super C11971> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CdpCommandsKt.getFullAXTree(null, null, null, 0L, this);
        }
    }

    public static final boolean mainFrameNavigated(JsonObject p, String frameId) {
        JsonPrimitive jsonPrimitive;
        Intrinsics.checkNotNullParameter(p, "p");
        Object obj = p.get("frame");
        String contentOrNull = null;
        JsonObject frame = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (frame == null || frame.get((Object) "parentId") != null || frameId == null) {
            return false;
        }
        JsonElement jsonElement = (JsonElement) frame.get((Object) "id");
        if (jsonElement != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) != null) {
            contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return Intrinsics.areEqual(contentOrNull, frameId);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object evaluate(CdpSession cdpSession, String expression, String str, boolean awaitPromise, boolean returnByValue, long j, Continuation<? super JsonObject> continuation) throws Throwable {
        C11951 c11951;
        Object objSend;
        JsonObject jsonObject;
        if (continuation instanceof C11951) {
            c11951 = (C11951) continuation;
            if ((c11951.label & Integer.MIN_VALUE) != 0) {
                c11951.label -= Integer.MIN_VALUE;
            } else {
                c11951 = new C11951(continuation);
            }
        } else {
            c11951 = new C11951(continuation);
        }
        Object $result = c11951.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c11951.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                JsonElementBuildersKt.put(builder$iv, "expression", expression);
                boolean awaitPromise2 = awaitPromise;
                JsonElementBuildersKt.put(builder$iv, "awaitPromise", Boxing.boxBoolean(awaitPromise2));
                JsonElementBuildersKt.put(builder$iv, "returnByValue", Boxing.boxBoolean(returnByValue));
                Unit unit = Unit.INSTANCE;
                JsonObject jsonObjectBuild = builder$iv.build();
                c11951.label = 1;
                objSend = cdpSession.send("Runtime.evaluate", jsonObjectBuild, str, j, c11951);
                if (objSend == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objSend = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        JsonObject r = (JsonObject) objSend;
        Object obj = r.get((Object) "exceptionDetails");
        JsonObject jsonObject2 = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (jsonObject2 != null) {
            JsonObject it = jsonObject2;
            throw new CdpEvaluationException(it);
        }
        JsonElement jsonElement = (JsonElement) r.get((Object) "result");
        return (jsonElement == null || (jsonObject = JsonElementKt.getJsonObject(jsonElement)) == null) ? new JsonObject(MapsKt.emptyMap()) : jsonObject;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object getDocument(CdpSession cdpSession, int depth, boolean pierce, String str, long j, Continuation<? super JsonObject> continuation) throws Throwable {
        C11961 c11961;
        Object objSend;
        if (continuation instanceof C11961) {
            c11961 = (C11961) continuation;
            if ((c11961.label & Integer.MIN_VALUE) != 0) {
                c11961.label -= Integer.MIN_VALUE;
            } else {
                c11961 = new C11961(continuation);
            }
        } else {
            c11961 = new C11961(continuation);
        }
        Object $result = c11961.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c11961.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                JsonElementBuildersKt.put(builder$iv, "depth", Boxing.boxInt(depth));
                boolean pierce2 = pierce;
                JsonElementBuildersKt.put(builder$iv, "pierce", Boxing.boxBoolean(pierce2));
                Unit unit = Unit.INSTANCE;
                JsonObject jsonObjectBuild = builder$iv.build();
                c11961.label = 1;
                objSend = cdpSession.send("DOM.getDocument", jsonObjectBuild, str, j, c11961);
                if (objSend == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objSend = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return JsonElementKt.getJsonObject((JsonElement) MapsKt.getValue((Map) objSend, "root"));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object getFullAXTree(CdpSession cdpSession, Integer depth, String str, long j, Continuation<? super List<JsonObject>> continuation) throws Throwable {
        C11971 c11971;
        Object objSend;
        ArrayList arrayList;
        Iterable jsonArray;
        if (continuation instanceof C11971) {
            c11971 = (C11971) continuation;
            if ((c11971.label & Integer.MIN_VALUE) != 0) {
                c11971.label -= Integer.MIN_VALUE;
            } else {
                c11971 = new C11971(continuation);
            }
        } else {
            c11971 = new C11971(continuation);
        }
        Object $result = c11971.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c11971.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                if (depth != null) {
                    JsonElementBuildersKt.put(builder$iv, "depth", depth);
                }
                Unit unit = Unit.INSTANCE;
                JsonObject jsonObjectBuild = builder$iv.build();
                c11971.label = 1;
                objSend = cdpSession.send("Accessibility.getFullAXTree", jsonObjectBuild, str, j, c11971);
                if (objSend == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objSend = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        JsonElement jsonElement = (JsonElement) ((JsonObject) objSend).get((Object) "nodes");
        if (jsonElement == null || (jsonArray = JsonElementKt.getJsonArray(jsonElement)) == null) {
            arrayList = null;
        } else {
            Iterable $this$map$iv = jsonArray;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                JsonElement it = (JsonElement) item$iv$iv;
                destination$iv$iv.add(JsonElementKt.getJsonObject(it));
            }
            arrayList = (List) destination$iv$iv;
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object captureScreenshot(CdpSession cdpSession, String format, Integer quality, boolean captureBeyondViewport, String str, long j, Continuation<? super byte[]> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Object objSend;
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
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                JsonElementBuildersKt.put(builder$iv, "format", format);
                if (quality != null) {
                    JsonElementBuildersKt.put(builder$iv, "quality", quality);
                }
                JsonElementBuildersKt.put(builder$iv, "captureBeyondViewport", Boxing.boxBoolean(captureBeyondViewport));
                Unit unit = Unit.INSTANCE;
                JsonObject jsonObjectBuild = builder$iv.build();
                anonymousClass1.label = 1;
                objSend = cdpSession.send("Page.captureScreenshot", jsonObjectBuild, str, j, anonymousClass1);
                if (objSend == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objSend = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        JsonObject r = (JsonObject) objSend;
        byte[] bArrDecode = Base64.getDecoder().decode(JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(r, "data")).getContent());
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
        return bArrDecode;
    }

    public static /* synthetic */ Object dispatchMouseEvent$default(CdpSession cdpSession, String str, double d, double d2, String str2, int i, int i2, String str3, long j, Continuation continuation, int i3, Object obj) {
        return dispatchMouseEvent(cdpSession, str, d, d2, (i3 & 8) != 0 ? VoiceRole.NONE : str2, (i3 & 16) != 0 ? 0 : i, (i3 & 32) != 0 ? 0 : i2, (i3 & 64) != 0 ? null : str3, (i3 & 128) != 0 ? 30000L : j, continuation);
    }

    public static final Object dispatchMouseEvent(CdpSession $this$dispatchMouseEvent, String type, double x, double y, String button, int clickCount, int modifiers, String sessionId, long timeoutMs, Continuation<? super Unit> continuation) throws Throwable {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, type);
        JsonElementBuildersKt.put(builder$iv, "x", Boxing.boxDouble($this$dispatchMouseEvent.getInputScale() * x));
        JsonElementBuildersKt.put(builder$iv, "y", Boxing.boxDouble($this$dispatchMouseEvent.getInputScale() * y));
        JsonElementBuildersKt.put(builder$iv, "button", button);
        JsonElementBuildersKt.put(builder$iv, "clickCount", Boxing.boxInt(clickCount));
        if (modifiers != 0) {
            JsonElementBuildersKt.put(builder$iv, "modifiers", Boxing.boxInt(modifiers));
        }
        Unit unit = Unit.INSTANCE;
        Object objSend = $this$dispatchMouseEvent.send("Input.dispatchMouseEvent", builder$iv.build(), sessionId, timeoutMs, continuation);
        return objSend == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSend : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00c5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object click(CdpSession $this$click, double x, double y, String sessionId, Continuation<? super Unit> continuation) {
        C11941 c11941;
        double y2;
        double x2;
        CdpSession $this$click2;
        String sessionId2;
        Object $result;
        Object obj;
        if (continuation instanceof C11941) {
            c11941 = (C11941) continuation;
            if ((c11941.label & Integer.MIN_VALUE) != 0) {
                c11941.label -= Integer.MIN_VALUE;
            } else {
                c11941 = new C11941(continuation);
            }
        } else {
            c11941 = new C11941(continuation);
        }
        Object $result2 = c11941.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c11941.label) {
            case 0:
                ResultKt.throwOnFailure($result2);
                c11941.L$0 = $this$click;
                c11941.L$1 = sessionId;
                c11941.D$0 = x;
                c11941.D$1 = y;
                c11941.label = 1;
                y2 = y;
                x2 = x;
                $this$click2 = $this$click;
                sessionId2 = sessionId;
                $result = coroutine_suspended;
                if (dispatchMouseEvent$default($this$click, "mousePressed", x, y, "left", 1, 0, sessionId, 0L, c11941, 160, null) == $result) {
                    return $result;
                }
                c11941.L$0 = null;
                c11941.L$1 = null;
                c11941.label = 2;
                obj = $result;
                if (dispatchMouseEvent$default($this$click2, "mouseReleased", x2, y2, "left", 1, 0, sessionId2, 0L, c11941, 160, null) == obj) {
                    return obj;
                }
                return Unit.INSTANCE;
            case 1:
                double y3 = c11941.D$1;
                double x3 = c11941.D$0;
                String sessionId3 = (String) c11941.L$1;
                CdpSession $this$click3 = (CdpSession) c11941.L$0;
                ResultKt.throwOnFailure($result2);
                y2 = y3;
                x2 = x3;
                sessionId2 = sessionId3;
                $this$click2 = $this$click3;
                $result = coroutine_suspended;
                c11941.L$0 = null;
                c11941.L$1 = null;
                c11941.label = 2;
                obj = $result;
                if (dispatchMouseEvent$default($this$click2, "mouseReleased", x2, y2, "left", 1, 0, sessionId2, 0L, c11941, 160, null) == obj) {
                    return obj;
                }
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure($result2);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static /* synthetic */ Object click$default(CdpSession cdpSession, double d, double d2, String str, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        return click(cdpSession, d, d2, str, continuation);
    }

    public static /* synthetic */ Object enableNetwork$default(CdpSession cdpSession, String str, long j, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            j = 30000;
        }
        return enableNetwork(cdpSession, str, j, continuation);
    }

    public static final Object enableNetwork(CdpSession $this$enableNetwork, String sessionId, long timeoutMs, Continuation<? super Unit> continuation) throws Throwable {
        Object objSend = $this$enableNetwork.send("Network.enable", new JsonObject(MapsKt.emptyMap()), sessionId, timeoutMs, continuation);
        return objSend == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSend : Unit.INSTANCE;
    }
}
