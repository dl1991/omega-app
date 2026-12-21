package com.mibot.core.cap.web.cdp;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.google.android.gms.actions.SearchIntents;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.uistate.CdpKey;
import com.openminis.app.data.model.VoiceRole;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DelayKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: CdpInput.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001a\u0018\u0000 D2\u00020\u0001:\u0001DB#\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ \u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001cH\u0080@¢\u0006\u0004\b \u0010!J\"\u0010\"\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u001cH\u0080@¢\u0006\u0004\b#\u0010!J@\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u00152\u0006\u0010(\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020+H\u0080@¢\u0006\u0004\b-\u0010.J(\u0010/\u001a\u00020%2\u0006\u0010'\u001a\u00020\u00152\u0006\u0010(\u001a\u00020\u00152\u0006\u00100\u001a\u00020\u0015H\u0080@¢\u0006\u0004\b1\u00102J\u0018\u00103\u001a\u00020%2\u0006\u00104\u001a\u00020\u0005H\u0080@¢\u0006\u0004\b5\u00106J0\u00107\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u00152\u0006\u0010(\u001a\u00020\u00152\u0006\u00108\u001a\u00020\u001cH\u0080@¢\u0006\u0004\b9\u0010:J2\u0010;\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001e2\u0006\u0010<\u001a\u00020\u00192\u0006\u0010=\u001a\u00020+2\b\u0010>\u001a\u0004\u0018\u00010\u001eH\u0080@¢\u0006\u0004\b?\u0010@J\u0010\u0010A\u001a\u00020%H\u0080@¢\u0006\u0004\bB\u0010CR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00190\u0018j\b\u0012\u0004\u0012\u00020\u0019`\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/mibot/core/cap/web/cdp/InputTrack;", "", "session", "Lcom/mibot/core/cap/web/cdp/CdpSession;", "timeoutMs", "", "pacing", "Lcom/mibot/core/cap/web/cdp/InputPacing;", "<init>", "(Lcom/mibot/core/cap/web/cdp/CdpSession;JLcom/mibot/core/cap/web/cdp/InputPacing;)V", "getSession", "()Lcom/mibot/core/cap/web/cdp/CdpSession;", "getPacing", "()Lcom/mibot/core/cap/web/cdp/InputPacing;", "value", "", "mayHaveDelivered", "getMayHaveDelivered", "()Z", "pressedAt", "Lkotlin/Pair;", "", "dragging", "heldKeys", "Ljava/util/ArrayList;", "Lcom/mibot/core/uistate/CdpKey;", "Lkotlin/collections/ArrayList;", "effect", "Lkotlinx/serialization/json/JsonObject;", "method", "", "params", "effect$core", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", SearchIntents.EXTRA_QUERY, "query$core", "mouse", "", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "x", "y", "button", "buttons", "", "clickCount", "mouse$core", "(Ljava/lang/String;DDLjava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "wheel", "deltaY", "wheel$core", "(DDDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pause", "ms", "pause$core", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "drag", "data", "drag$core", "(Ljava/lang/String;DDLkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "key", "k", "modifiers", "text", "key$core", "(Ljava/lang/String;Lcom/mibot/core/uistate/CdpKey;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "release", "release$core", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InputTrack {
    public static final long RELEASE_TIMEOUT_MS = 1000;
    private boolean dragging;
    private final ArrayList<CdpKey> heldKeys;
    private boolean mayHaveDelivered;
    private final InputPacing pacing;
    private Pair<Double, Double> pressedAt;
    private final CdpSession session;
    private final long timeoutMs;

    public InputTrack(CdpSession session, long timeoutMs, InputPacing pacing) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(pacing, "pacing");
        this.session = session;
        this.timeoutMs = timeoutMs;
        this.pacing = pacing;
        this.heldKeys = new ArrayList<>();
    }

    public /* synthetic */ InputTrack(CdpSession cdpSession, long j, InputPacing inputPacing, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(cdpSession, j, (i & 4) != 0 ? InputPacing.INSTANCE.getInstant() : inputPacing);
    }

    public final CdpSession getSession() {
        return this.session;
    }

    public final InputPacing getPacing() {
        return this.pacing;
    }

    public final boolean getMayHaveDelivered() {
        return this.mayHaveDelivered;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object effect$core(String method, JsonObject params, Continuation<? super JsonObject> continuation) throws Throwable {
        InputTrack$effect$1 inputTrack$effect$1;
        InputTrack inputTrack;
        boolean before;
        if (continuation instanceof InputTrack$effect$1) {
            inputTrack$effect$1 = (InputTrack$effect$1) continuation;
            if ((inputTrack$effect$1.label & Integer.MIN_VALUE) != 0) {
                inputTrack$effect$1.label -= Integer.MIN_VALUE;
            } else {
                inputTrack$effect$1 = new InputTrack$effect$1(this, continuation);
            }
        } else {
            inputTrack$effect$1 = new InputTrack$effect$1(this, continuation);
        }
        InputTrack$effect$1 inputTrack$effect$2 = inputTrack$effect$1;
        Object $result = inputTrack$effect$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (inputTrack$effect$2.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (this.session.getClosed().getValue().booleanValue()) {
                    throw new CdpConnectionClosedException("CDP session closed before " + method, null, 2, null);
                }
                boolean before2 = this.mayHaveDelivered;
                this.mayHaveDelivered = true;
                try {
                    CdpSession cdpSession = this.session;
                    long j = this.timeoutMs;
                    inputTrack$effect$2.L$0 = this;
                    inputTrack$effect$2.Z$0 = before2;
                    inputTrack$effect$2.label = 1;
                    try {
                        Object objSend = cdpSession.send(method, (4 & 2) != 0 ? CdpSession.EMPTY : params, (4 & 4) != 0 ? null : null, (4 & 8) != 0 ? 30000L : j, inputTrack$effect$2);
                        if (objSend == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objSend;
                    } catch (CdpException e) {
                        e = e;
                        inputTrack = this;
                        before = before2;
                    }
                } catch (CdpException e2) {
                    e = e2;
                    inputTrack = this;
                    before = before2;
                }
                break;
                break;
            case 1:
                before = inputTrack$effect$2.Z$0;
                inputTrack = (InputTrack) inputTrack$effect$2.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    return $result;
                } catch (CdpException e3) {
                    e = e3;
                }
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        inputTrack.mayHaveDelivered = before;
        throw e;
    }

    public static /* synthetic */ Object query$core$default(InputTrack inputTrack, String str, JsonObject jsonObject, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            jsonObject = new JsonObject(MapsKt.emptyMap());
        }
        return inputTrack.query$core(str, jsonObject, continuation);
    }

    public final Object query$core(String method, JsonObject params, Continuation<? super JsonObject> continuation) {
        return this.session.send(method, (4 & 2) != 0 ? CdpSession.EMPTY : params, (4 & 4) != 0 ? null : null, (4 & 8) != 0 ? 30000L : this.timeoutMs, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object mouse$core(String type, double d, double y, String button, int buttons, int clickCount, Continuation<? super Unit> continuation) {
        InputTrack$mouse$1 inputTrack$mouse$1;
        InputTrack inputTrack;
        double x;
        double y2;
        String type2;
        if (continuation instanceof InputTrack$mouse$1) {
            inputTrack$mouse$1 = (InputTrack$mouse$1) continuation;
            if ((inputTrack$mouse$1.label & Integer.MIN_VALUE) != 0) {
                inputTrack$mouse$1.label -= Integer.MIN_VALUE;
            } else {
                inputTrack$mouse$1 = new InputTrack$mouse$1(this, continuation);
            }
        } else {
            inputTrack$mouse$1 = new InputTrack$mouse$1(this, continuation);
        }
        Object $result = inputTrack$mouse$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (inputTrack$mouse$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                inputTrack = this;
                x = d;
                double s = inputTrack.session.getInputScale();
                if (Intrinsics.areEqual(type, "mousePressed")) {
                    inputTrack.pressedAt = TuplesKt.to(Boxing.boxDouble(x), Boxing.boxDouble(y));
                }
                JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                JsonElementBuildersKt.put(builder$iv, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, type);
                JsonElementBuildersKt.put(builder$iv, "x", Boxing.boxDouble(x * s));
                JsonElementBuildersKt.put(builder$iv, "y", Boxing.boxDouble(y * s));
                JsonElementBuildersKt.put(builder$iv, "button", button);
                JsonElementBuildersKt.put(builder$iv, "buttons", Boxing.boxInt(buttons));
                JsonElementBuildersKt.put(builder$iv, "clickCount", Boxing.boxInt(clickCount));
                JsonElementBuildersKt.put(builder$iv, "pointerType", "mouse");
                Unit unit = Unit.INSTANCE;
                JsonObject jsonObjectBuild = builder$iv.build();
                inputTrack$mouse$1.L$0 = inputTrack;
                inputTrack$mouse$1.L$1 = type;
                inputTrack$mouse$1.D$0 = x;
                inputTrack$mouse$1.D$1 = y;
                inputTrack$mouse$1.label = 1;
                if (inputTrack.effect$core("Input.dispatchMouseEvent", jsonObjectBuild, inputTrack$mouse$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                y2 = y;
                type2 = type;
                break;
            case 1:
                y2 = inputTrack$mouse$1.D$1;
                x = inputTrack$mouse$1.D$0;
                type2 = (String) inputTrack$mouse$1.L$1;
                inputTrack = (InputTrack) inputTrack$mouse$1.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        inputTrack.session.setPointer(TuplesKt.to(Boxing.boxDouble(x), Boxing.boxDouble(y2)));
        if (Intrinsics.areEqual(type2, "mouseReleased")) {
            inputTrack.pressedAt = null;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object wheel$core(double d, double y, double deltaY, Continuation<? super Unit> continuation) {
        InputTrack$wheel$1 inputTrack$wheel$1;
        InputTrack inputTrack;
        double x;
        double y2;
        if (continuation instanceof InputTrack$wheel$1) {
            inputTrack$wheel$1 = (InputTrack$wheel$1) continuation;
            if ((inputTrack$wheel$1.label & Integer.MIN_VALUE) != 0) {
                inputTrack$wheel$1.label -= Integer.MIN_VALUE;
            } else {
                inputTrack$wheel$1 = new InputTrack$wheel$1(this, continuation);
            }
        } else {
            inputTrack$wheel$1 = new InputTrack$wheel$1(this, continuation);
        }
        Object $result = inputTrack$wheel$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (inputTrack$wheel$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                inputTrack = this;
                x = d;
                double s = inputTrack.session.getInputScale();
                JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                JsonElementBuildersKt.put(builder$iv, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "mouseWheel");
                JsonElementBuildersKt.put(builder$iv, "x", Boxing.boxDouble(x * s));
                JsonElementBuildersKt.put(builder$iv, "y", Boxing.boxDouble(y * s));
                JsonElementBuildersKt.put(builder$iv, "button", VoiceRole.NONE);
                JsonElementBuildersKt.put(builder$iv, "buttons", Boxing.boxInt(0));
                JsonElementBuildersKt.put(builder$iv, "deltaX", Boxing.boxInt(0));
                JsonElementBuildersKt.put(builder$iv, "deltaY", Boxing.boxDouble(deltaY));
                JsonElementBuildersKt.put(builder$iv, "pointerType", "mouse");
                Unit unit = Unit.INSTANCE;
                JsonObject jsonObjectBuild = builder$iv.build();
                inputTrack$wheel$1.L$0 = inputTrack;
                inputTrack$wheel$1.D$0 = x;
                inputTrack$wheel$1.D$1 = y;
                inputTrack$wheel$1.label = 1;
                if (inputTrack.effect$core("Input.dispatchMouseEvent", jsonObjectBuild, inputTrack$wheel$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                y2 = y;
                break;
                break;
            case 1:
                y2 = inputTrack$wheel$1.D$1;
                x = inputTrack$wheel$1.D$0;
                inputTrack = (InputTrack) inputTrack$wheel$1.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        inputTrack.session.setPointer(TuplesKt.to(Boxing.boxDouble(x), Boxing.boxDouble(y2)));
        return Unit.INSTANCE;
    }

    public final Object pause$core(long ms, Continuation<? super Unit> continuation) {
        Object objDelay;
        return (ms <= 0 || (objDelay = DelayKt.delay(ms, continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objDelay;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object drag$core(String type, double x, double y, JsonObject data, Continuation<? super Unit> continuation) {
        InputTrack$drag$1 inputTrack$drag$1;
        InputTrack inputTrack;
        String type2;
        if (continuation instanceof InputTrack$drag$1) {
            inputTrack$drag$1 = (InputTrack$drag$1) continuation;
            if ((inputTrack$drag$1.label & Integer.MIN_VALUE) != 0) {
                inputTrack$drag$1.label -= Integer.MIN_VALUE;
            } else {
                inputTrack$drag$1 = new InputTrack$drag$1(this, continuation);
            }
        } else {
            inputTrack$drag$1 = new InputTrack$drag$1(this, continuation);
        }
        Object $result = inputTrack$drag$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (inputTrack$drag$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                inputTrack = this;
                inputTrack.dragging = true;
                double s = inputTrack.session.getInputScale();
                JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                JsonElementBuildersKt.put(builder$iv, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, type);
                JsonElementBuildersKt.put(builder$iv, "x", Boxing.boxDouble(x * s));
                JsonElementBuildersKt.put(builder$iv, "y", Boxing.boxDouble(y * s));
                builder$iv.put("data", data);
                Unit unit = Unit.INSTANCE;
                JsonObject jsonObjectBuild = builder$iv.build();
                inputTrack$drag$1.L$0 = inputTrack;
                inputTrack$drag$1.L$1 = type;
                inputTrack$drag$1.label = 1;
                if (inputTrack.effect$core("Input.dispatchDragEvent", jsonObjectBuild, inputTrack$drag$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                type2 = type;
                break;
            case 1:
                type2 = (String) inputTrack$drag$1.L$1;
                inputTrack = (InputTrack) inputTrack$drag$1.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (Intrinsics.areEqual(type2, "drop")) {
            inputTrack.dragging = false;
            inputTrack.pressedAt = null;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object key$core(String type, CdpKey k, int modifiers, String text, Continuation<? super Unit> continuation) {
        InputTrack$key$1 inputTrack$key$1;
        InputTrack inputTrack;
        CdpKey k2;
        String type2;
        if (continuation instanceof InputTrack$key$1) {
            inputTrack$key$1 = (InputTrack$key$1) continuation;
            if ((inputTrack$key$1.label & Integer.MIN_VALUE) != 0) {
                inputTrack$key$1.label -= Integer.MIN_VALUE;
            } else {
                inputTrack$key$1 = new InputTrack$key$1(this, continuation);
            }
        } else {
            inputTrack$key$1 = new InputTrack$key$1(this, continuation);
        }
        Object $result = inputTrack$key$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (inputTrack$key$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                inputTrack = this;
                if (!Intrinsics.areEqual(type, "keyUp")) {
                    inputTrack.heldKeys.add(k);
                }
                JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                JsonElementBuildersKt.put(builder$iv, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, type);
                if (modifiers != 0) {
                    JsonElementBuildersKt.put(builder$iv, "modifiers", Boxing.boxInt(modifiers));
                }
                JsonElementBuildersKt.put(builder$iv, "key", k.getKey());
                JsonElementBuildersKt.put(builder$iv, "code", k.getCode());
                JsonElementBuildersKt.put(builder$iv, "windowsVirtualKeyCode", Boxing.boxInt(k.getKeyCode()));
                JsonElementBuildersKt.put(builder$iv, "nativeVirtualKeyCode", Boxing.boxInt(k.getKeyCode()));
                if (text != null) {
                    JsonElementBuildersKt.put(builder$iv, "text", text);
                    JsonElementBuildersKt.put(builder$iv, "unmodifiedText", text);
                }
                Unit unit = Unit.INSTANCE;
                JsonObject jsonObjectBuild = builder$iv.build();
                inputTrack$key$1.L$0 = inputTrack;
                inputTrack$key$1.L$1 = type;
                inputTrack$key$1.L$2 = k;
                inputTrack$key$1.label = 1;
                if (inputTrack.effect$core("Input.dispatchKeyEvent", jsonObjectBuild, inputTrack$key$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                k2 = k;
                type2 = type;
                break;
                break;
            case 1:
                k2 = (CdpKey) inputTrack$key$1.L$2;
                type2 = (String) inputTrack$key$1.L$1;
                inputTrack = (InputTrack) inputTrack$key$1.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (Intrinsics.areEqual(type2, "keyUp")) {
            inputTrack.heldKeys.remove(k2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0078  */
    /* JADX WARN: Code duplicated, block: B:25:0x00ff A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0100  */
    /* JADX WARN: Code duplicated, block: B:31:0x011a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0174 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:? A[LOOP:0: B:29:0x0114->B:40:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object release$core(Continuation<? super Unit> continuation) {
        InputTrack$release$1 inputTrack$release$1;
        InputTrack inputTrack;
        Pair<Double, Double> pair;
        JsonObject jsonObjectBuild;
        InputTrack inputTrack2;
        InputTrack inputTrack3;
        Iterator it;
        JsonObject jsonObjectBuild2;
        if (continuation instanceof InputTrack$release$1) {
            inputTrack$release$1 = (InputTrack$release$1) continuation;
            if ((inputTrack$release$1.label & Integer.MIN_VALUE) != 0) {
                inputTrack$release$1.label -= Integer.MIN_VALUE;
            } else {
                inputTrack$release$1 = new InputTrack$release$1(this, continuation);
            }
        } else {
            inputTrack$release$1 = new InputTrack$release$1(this, continuation);
        }
        Object $result = inputTrack$release$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (inputTrack$release$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                inputTrack = this;
                if (inputTrack.dragging) {
                    JsonObject jsonObject = new JsonObject(MapsKt.emptyMap());
                    inputTrack$release$1.L$0 = inputTrack;
                    inputTrack$release$1.label = 1;
                    if (release$quiet(inputTrack, "Input.cancelDragging", jsonObject, inputTrack$release$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                pair = inputTrack.pressedAt;
                if (pair != null) {
                    double x = pair.component1().doubleValue();
                    double y = pair.component2().doubleValue();
                    JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "mouseReleased");
                    JsonElementBuildersKt.put(builder$iv, "x", Boxing.boxDouble(inputTrack.session.getInputScale() * x));
                    JsonElementBuildersKt.put(builder$iv, "y", Boxing.boxDouble(inputTrack.session.getInputScale() * y));
                    JsonElementBuildersKt.put(builder$iv, "button", "left");
                    JsonElementBuildersKt.put(builder$iv, "buttons", Boxing.boxInt(0));
                    JsonElementBuildersKt.put(builder$iv, "clickCount", Boxing.boxInt(1));
                    JsonElementBuildersKt.put(builder$iv, "pointerType", "mouse");
                    Unit unit = Unit.INSTANCE;
                    jsonObjectBuild = builder$iv.build();
                    inputTrack$release$1.L$0 = inputTrack;
                    inputTrack$release$1.label = 2;
                    if (release$quiet(inputTrack, "Input.dispatchMouseEvent", jsonObjectBuild, inputTrack$release$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    inputTrack2 = inputTrack;
                    inputTrack = inputTrack2;
                }
                inputTrack3 = inputTrack;
                it = CollectionsKt.asReversedMutable(inputTrack.heldKeys).iterator();
                while (it.hasNext()) {
                    CdpKey k = (CdpKey) it.next();
                    JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv2, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "keyUp");
                    JsonElementBuildersKt.put(builder$iv2, "key", k.getKey());
                    JsonElementBuildersKt.put(builder$iv2, "code", k.getCode());
                    JsonElementBuildersKt.put(builder$iv2, "windowsVirtualKeyCode", Boxing.boxInt(k.getKeyCode()));
                    JsonElementBuildersKt.put(builder$iv2, "nativeVirtualKeyCode", Boxing.boxInt(k.getKeyCode()));
                    Unit unit2 = Unit.INSTANCE;
                    jsonObjectBuild2 = builder$iv2.build();
                    inputTrack$release$1.L$0 = inputTrack3;
                    inputTrack$release$1.L$1 = it;
                    inputTrack$release$1.label = 3;
                    if (release$quiet(inputTrack3, "Input.dispatchKeyEvent", jsonObjectBuild2, inputTrack$release$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                inputTrack3.pressedAt = null;
                inputTrack3.dragging = false;
                inputTrack3.heldKeys.clear();
                return Unit.INSTANCE;
            case 1:
                inputTrack = (InputTrack) inputTrack$release$1.L$0;
                ResultKt.throwOnFailure($result);
                pair = inputTrack.pressedAt;
                if (pair != null) {
                    double x2 = pair.component1().doubleValue();
                    double y2 = pair.component2().doubleValue();
                    JsonObjectBuilder builder$iv3 = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv3, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "mouseReleased");
                    JsonElementBuildersKt.put(builder$iv3, "x", Boxing.boxDouble(inputTrack.session.getInputScale() * x2));
                    JsonElementBuildersKt.put(builder$iv3, "y", Boxing.boxDouble(inputTrack.session.getInputScale() * y2));
                    JsonElementBuildersKt.put(builder$iv3, "button", "left");
                    JsonElementBuildersKt.put(builder$iv3, "buttons", Boxing.boxInt(0));
                    JsonElementBuildersKt.put(builder$iv3, "clickCount", Boxing.boxInt(1));
                    JsonElementBuildersKt.put(builder$iv3, "pointerType", "mouse");
                    Unit unit3 = Unit.INSTANCE;
                    jsonObjectBuild = builder$iv3.build();
                    inputTrack$release$1.L$0 = inputTrack;
                    inputTrack$release$1.label = 2;
                    if (release$quiet(inputTrack, "Input.dispatchMouseEvent", jsonObjectBuild, inputTrack$release$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    inputTrack2 = inputTrack;
                    inputTrack = inputTrack2;
                }
                inputTrack3 = inputTrack;
                it = CollectionsKt.asReversedMutable(inputTrack.heldKeys).iterator();
                while (it.hasNext()) {
                    CdpKey k2 = (CdpKey) it.next();
                    JsonObjectBuilder builder$iv4 = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv4, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "keyUp");
                    JsonElementBuildersKt.put(builder$iv4, "key", k2.getKey());
                    JsonElementBuildersKt.put(builder$iv4, "code", k2.getCode());
                    JsonElementBuildersKt.put(builder$iv4, "windowsVirtualKeyCode", Boxing.boxInt(k2.getKeyCode()));
                    JsonElementBuildersKt.put(builder$iv4, "nativeVirtualKeyCode", Boxing.boxInt(k2.getKeyCode()));
                    Unit unit4 = Unit.INSTANCE;
                    jsonObjectBuild2 = builder$iv4.build();
                    inputTrack$release$1.L$0 = inputTrack3;
                    inputTrack$release$1.L$1 = it;
                    inputTrack$release$1.label = 3;
                    if (release$quiet(inputTrack3, "Input.dispatchKeyEvent", jsonObjectBuild2, inputTrack$release$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                inputTrack3.pressedAt = null;
                inputTrack3.dragging = false;
                inputTrack3.heldKeys.clear();
                return Unit.INSTANCE;
            case 2:
                inputTrack2 = (InputTrack) inputTrack$release$1.L$0;
                ResultKt.throwOnFailure($result);
                inputTrack = inputTrack2;
                inputTrack3 = inputTrack;
                it = CollectionsKt.asReversedMutable(inputTrack.heldKeys).iterator();
                while (it.hasNext()) {
                    CdpKey k3 = (CdpKey) it.next();
                    JsonObjectBuilder builder$iv5 = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv5, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "keyUp");
                    JsonElementBuildersKt.put(builder$iv5, "key", k3.getKey());
                    JsonElementBuildersKt.put(builder$iv5, "code", k3.getCode());
                    JsonElementBuildersKt.put(builder$iv5, "windowsVirtualKeyCode", Boxing.boxInt(k3.getKeyCode()));
                    JsonElementBuildersKt.put(builder$iv5, "nativeVirtualKeyCode", Boxing.boxInt(k3.getKeyCode()));
                    Unit unit5 = Unit.INSTANCE;
                    jsonObjectBuild2 = builder$iv5.build();
                    inputTrack$release$1.L$0 = inputTrack3;
                    inputTrack$release$1.L$1 = it;
                    inputTrack$release$1.label = 3;
                    if (release$quiet(inputTrack3, "Input.dispatchKeyEvent", jsonObjectBuild2, inputTrack$release$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                inputTrack3.pressedAt = null;
                inputTrack3.dragging = false;
                inputTrack3.heldKeys.clear();
                return Unit.INSTANCE;
            case 3:
                it = (Iterator) inputTrack$release$1.L$1;
                inputTrack3 = (InputTrack) inputTrack$release$1.L$0;
                ResultKt.throwOnFailure($result);
                while (it.hasNext()) {
                    CdpKey k4 = (CdpKey) it.next();
                    JsonObjectBuilder builder$iv6 = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv6, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "keyUp");
                    JsonElementBuildersKt.put(builder$iv6, "key", k4.getKey());
                    JsonElementBuildersKt.put(builder$iv6, "code", k4.getCode());
                    JsonElementBuildersKt.put(builder$iv6, "windowsVirtualKeyCode", Boxing.boxInt(k4.getKeyCode()));
                    JsonElementBuildersKt.put(builder$iv6, "nativeVirtualKeyCode", Boxing.boxInt(k4.getKeyCode()));
                    Unit unit6 = Unit.INSTANCE;
                    jsonObjectBuild2 = builder$iv6.build();
                    inputTrack$release$1.L$0 = inputTrack3;
                    inputTrack$release$1.L$1 = it;
                    inputTrack$release$1.label = 3;
                    if (release$quiet(inputTrack3, "Input.dispatchKeyEvent", jsonObjectBuild2, inputTrack$release$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                inputTrack3.pressedAt = null;
                inputTrack3.dragging = false;
                inputTrack3.heldKeys.clear();
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object release$quiet(InputTrack $this$release_u24quiet_u24lambda_u244, String method, JsonObject params, Continuation<? super Unit> continuation) {
        InputTrack$release$quiet$1 inputTrack$release$quiet$1;
        Object objSend;
        if (continuation instanceof InputTrack$release$quiet$1) {
            inputTrack$release$quiet$1 = (InputTrack$release$quiet$1) continuation;
            if ((inputTrack$release$quiet$1.label & Integer.MIN_VALUE) != 0) {
                inputTrack$release$quiet$1.label -= Integer.MIN_VALUE;
            } else {
                inputTrack$release$quiet$1 = new InputTrack$release$quiet$1(continuation);
            }
        } else {
            inputTrack$release$quiet$1 = new InputTrack$release$quiet$1(continuation);
        }
        Object $result = inputTrack$release$quiet$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (inputTrack$release$quiet$1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Result.Companion companion = Result.INSTANCE;
                    CdpSession cdpSession = $this$release_u24quiet_u24lambda_u244.session;
                    inputTrack$release$quiet$1.label = 1;
                    objSend = cdpSession.send(method, (4 & 2) != 0 ? CdpSession.EMPTY : params, (4 & 4) != 0 ? null : null, (4 & 8) != 0 ? 30000L : 1000L, inputTrack$release$quiet$1);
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
            Result.m13175constructorimpl((JsonObject) objSend);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }
}
