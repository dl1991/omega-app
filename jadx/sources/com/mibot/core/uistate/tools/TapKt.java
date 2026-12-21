package com.mibot.core.uistate.tools;

import com.mibot.core.tool.EvidenceLogKt;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.uistate.ScreenContextKt;
import com.mibot.core.uistate.ScreenPort;
import com.mibot.core.uistate.ScreenSession;
import com.mibot.core.uistate.ScreenSessionKt;
import com.mibot.core.uistate.ScreenSnapshot;
import com.mibot.core.uistate.UiElement;
import com.mibot.core.vision.ImageOpsKt;
import com.mibot.core.vision.Point;
import com.mibot.core.vision.VisionService;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Tap.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a4\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0080@¢\u0006\u0002\u0010\b\u001a$\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0000\"\u000e\u0010\u0010\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"locatedPixel", "Lkotlin/Pair;", "", "ctx", "Lcom/mibot/core/tool/ToolContext;", "ref", "", "snapshotId", "(Lcom/mibot/core/tool/ToolContext;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refTarget", "o", "Lkotlinx/serialization/json/JsonObject;", "r", "Lcom/mibot/core/tool/ToolExecution;", "last", "Lcom/mibot/core/uistate/ScreenSnapshot;", "DESCRIBE_TAP", "DESCRIBE_ROLE", "core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TapKt {
    public static final String DESCRIBE_ROLE = "Optional with element: the element's role as shown in the element list (e.g. button, link, textbox), to tell same-named elements apart.";
    public static final String DESCRIBE_TAP = "Instead of ref+snapshotId: the element's visible text or accessible name, as shown on the screen. It must match exactly one element on the screen right now.";

    /* JADX INFO: renamed from: com.mibot.core.uistate.tools.TapKt$locatedPixel$1, reason: invalid class name */
    /* JADX INFO: compiled from: Tap.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.tools.TapKt", f = "Tap.kt", i = {0, 0, 0, 0, 1, 1, 1, 2, 2, 3}, l = {115, 115, 117, 117}, m = "locatedPixel", n = {"ctx", "p", "screen", "hash", "ctx", "p", "hash", "ctx", "p", "p"}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "J$0", "L$0", "L$1", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TapKt.locatedPixel(null, null, null, (Continuation) this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00af  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:43:0x010a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object locatedPixel(ToolContext ctx, String ref, String snapshotId, Continuation<? super Pair<Integer, Integer>> continuation) {
        AnonymousClass1 anonymousClass1;
        ToolContext ctx2;
        Object obj;
        Point p;
        ScreenPort screen;
        long hash;
        Object objScreenshotPng;
        byte[] png;
        VisionService vision;
        Object objPeek;
        ToolContext ctx3;
        ScreenSnapshot s;
        Object objLastOrSnapshot;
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
                Pair pair = ScreenContextKt.getLocated(ctx).get(ref, snapshotId);
                if (pair == null) {
                    return null;
                }
                Point p2 = (Point) pair.component1();
                long hash2 = ((Number) pair.component2()).longValue();
                ScreenPort screen2 = ScreenContextKt.getScreen(ctx);
                anonymousClass1.L$0 = ctx;
                anonymousClass1.L$1 = p2;
                anonymousClass1.L$2 = screen2;
                anonymousClass1.J$0 = hash2;
                anonymousClass1.label = 1;
                Object objIsProtected = screen2.isProtected(anonymousClass1);
                if (objIsProtected == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ctx2 = ctx;
                obj = objIsProtected;
                p = p2;
                screen = screen2;
                hash = hash2;
                if (((Boolean) obj).booleanValue()) {
                    png = null;
                } else {
                    anonymousClass1.L$0 = ctx2;
                    anonymousClass1.L$1 = p;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.J$0 = hash;
                    anonymousClass1.label = 2;
                    objScreenshotPng = screen.screenshotPng(anonymousClass1);
                    if (objScreenshotPng == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    png = (byte[]) objScreenshotPng;
                }
                if (png != null) {
                    vision = ctx2.getConfig().getVision();
                    Intrinsics.checkNotNull(vision);
                    if (ImageOpsKt.hamming(vision.getOps().aHash(png), hash) <= 8) {
                        ScreenSession session = ScreenContextKt.getSession(ctx2);
                        anonymousClass1.L$0 = ctx2;
                        anonymousClass1.L$1 = p;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.label = 3;
                        objPeek = session.peek(anonymousClass1);
                        if (objPeek == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        ctx3 = ctx2;
                        s = (ScreenSnapshot) objPeek;
                        if (s == null) {
                            anonymousClass1.L$0 = p;
                            anonymousClass1.L$1 = null;
                            anonymousClass1.label = 4;
                            objLastOrSnapshot = ScreenContextKt.lastOrSnapshot(ctx3, anonymousClass1);
                            if (objLastOrSnapshot == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            s = (ScreenSnapshot) objLastOrSnapshot;
                        }
                        return TuplesKt.to(Boxing.boxInt(ScreenSessionKt.toPx(p.getX(), s.getWidth())), Boxing.boxInt(ScreenSessionKt.toPx(p.getY(), s.getHeight())));
                    }
                }
                return null;
            case 1:
                hash = anonymousClass1.J$0;
                screen = (ScreenPort) anonymousClass1.L$2;
                p = (Point) anonymousClass1.L$1;
                ToolContext ctx4 = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                ctx2 = ctx4;
                obj = $result;
                if (((Boolean) obj).booleanValue()) {
                    png = null;
                } else {
                    anonymousClass1.L$0 = ctx2;
                    anonymousClass1.L$1 = p;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.J$0 = hash;
                    anonymousClass1.label = 2;
                    objScreenshotPng = screen.screenshotPng(anonymousClass1);
                    if (objScreenshotPng == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    png = (byte[]) objScreenshotPng;
                }
                if (png != null) {
                    vision = ctx2.getConfig().getVision();
                    Intrinsics.checkNotNull(vision);
                    if (ImageOpsKt.hamming(vision.getOps().aHash(png), hash) <= 8) {
                        ScreenSession session2 = ScreenContextKt.getSession(ctx2);
                        anonymousClass1.L$0 = ctx2;
                        anonymousClass1.L$1 = p;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.label = 3;
                        objPeek = session2.peek(anonymousClass1);
                        if (objPeek == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        ctx3 = ctx2;
                        s = (ScreenSnapshot) objPeek;
                        if (s == null) {
                            anonymousClass1.L$0 = p;
                            anonymousClass1.L$1 = null;
                            anonymousClass1.label = 4;
                            objLastOrSnapshot = ScreenContextKt.lastOrSnapshot(ctx3, anonymousClass1);
                            if (objLastOrSnapshot == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            s = (ScreenSnapshot) objLastOrSnapshot;
                        }
                        return TuplesKt.to(Boxing.boxInt(ScreenSessionKt.toPx(p.getX(), s.getWidth())), Boxing.boxInt(ScreenSessionKt.toPx(p.getY(), s.getHeight())));
                    }
                }
                return null;
            case 2:
                hash = anonymousClass1.J$0;
                Point p3 = (Point) anonymousClass1.L$1;
                ToolContext ctx5 = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                ctx2 = ctx5;
                p = p3;
                objScreenshotPng = $result;
                png = (byte[]) objScreenshotPng;
                if (png != null) {
                    vision = ctx2.getConfig().getVision();
                    Intrinsics.checkNotNull(vision);
                    if (ImageOpsKt.hamming(vision.getOps().aHash(png), hash) <= 8) {
                        ScreenSession session3 = ScreenContextKt.getSession(ctx2);
                        anonymousClass1.L$0 = ctx2;
                        anonymousClass1.L$1 = p;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.label = 3;
                        objPeek = session3.peek(anonymousClass1);
                        if (objPeek == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        ctx3 = ctx2;
                        s = (ScreenSnapshot) objPeek;
                        if (s == null) {
                            anonymousClass1.L$0 = p;
                            anonymousClass1.L$1 = null;
                            anonymousClass1.label = 4;
                            objLastOrSnapshot = ScreenContextKt.lastOrSnapshot(ctx3, anonymousClass1);
                            if (objLastOrSnapshot == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            s = (ScreenSnapshot) objLastOrSnapshot;
                        }
                        return TuplesKt.to(Boxing.boxInt(ScreenSessionKt.toPx(p.getX(), s.getWidth())), Boxing.boxInt(ScreenSessionKt.toPx(p.getY(), s.getHeight())));
                    }
                }
                return null;
            case 3:
                Point p4 = (Point) anonymousClass1.L$1;
                ctx3 = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                p = p4;
                objPeek = $result;
                s = (ScreenSnapshot) objPeek;
                if (s == null) {
                    anonymousClass1.L$0 = p;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 4;
                    objLastOrSnapshot = ScreenContextKt.lastOrSnapshot(ctx3, anonymousClass1);
                    if (objLastOrSnapshot == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    s = (ScreenSnapshot) objLastOrSnapshot;
                }
                return TuplesKt.to(Boxing.boxInt(ScreenSessionKt.toPx(p.getX(), s.getWidth())), Boxing.boxInt(ScreenSessionKt.toPx(p.getY(), s.getHeight())));
            case 4:
                Point p5 = (Point) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                p = p5;
                objLastOrSnapshot = $result;
                s = (ScreenSnapshot) objLastOrSnapshot;
                return TuplesKt.to(Boxing.boxInt(ScreenSessionKt.toPx(p.getX(), s.getWidth())), Boxing.boxInt(ScreenSessionKt.toPx(p.getY(), s.getHeight())));
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static final String refTarget(JsonObject o, ToolExecution r, ScreenSnapshot last) {
        Iterable elements;
        Object element$iv;
        String p0;
        UiElement it;
        String content;
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        String ref = EvidenceLogKt.argStr(o, "ref");
        String str = null;
        if (ref == null) {
            return null;
        }
        Object obj = r.getContent().get("located");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null && (content = jsonPrimitive.getContent()) != null) {
            return content;
        }
        if (last != null && (elements = last.getElements()) != null) {
            Iterable $this$firstOrNull$iv = elements;
            Iterator it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it2.next();
                it = (UiElement) element$iv;
            } while (!Intrinsics.areEqual(it.getRef(), ref));
            UiElement uiElement = (UiElement) element$iv;
            if (uiElement != null && (p0 = uiElement.getName()) != null && !StringsKt.isBlank(p0)) {
                str = p0;
            }
        }
        return str == null ? ref : str;
    }
}
