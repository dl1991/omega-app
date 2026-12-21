package com.mibot.core.cap.web;

import com.mibot.core.model.Part;
import com.mibot.core.tool.SubActions;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.ToolIndex;
import com.mibot.core.tool.Verb;
import io.opentelemetry.proto.trace.v1.SpanFlags;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: BrowserScript.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes7.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0003H\u0016J\u001e\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\fH\u0096@¢\u0006\u0002\u0010!J\u0018\u0010\"\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\fH\u0002J\u000e\u0010#\u001a\u00020\f2\u0006\u0010$\u001a\u00020%J\u0010\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u0003H\u0002J\u0018\u0010(\u001a\u00020)2\u0006\u0010'\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u0003H\u0002J!\u0010+\u001a\u00020\f2\u0017\u0010,\u001a\u0013\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u001c0-¢\u0006\u0002\b/H\u0002J\u0018\u00100\u001a\u00020\f2\u0006\u0010'\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u0003H\u0002J\u0010\u00101\u001a\u00020\f2\u0006\u0010*\u001a\u00020\u0003H\u0002J\u001a\u00102\u001a\u0004\u0018\u00010\u00032\u0006\u00103\u001a\u00020\f2\u0006\u00104\u001a\u00020\u0003H\u0002J/\u00105\u001a\u0004\u0018\u00010\u000f2\u0006\u00103\u001a\u00020\f2\u0006\u00104\u001a\u00020\u00032\u0006\u00106\u001a\u00020\u000f2\u0006\u00107\u001a\u00020\u000fH\u0002¢\u0006\u0002\u00108J\u0014\u00109\u001a\b\u0012\u0004\u0012\u00020;0:*\u0004\u0018\u00010<H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/mibot/core/cap/web/ScriptCalls;", "Lcom/mibot/core/cap/web/ScriptBridge;", "callId", "", "sub", "Lcom/mibot/core/tool/SubActions;", "tools", "Lcom/mibot/core/tool/ToolIndex;", "<init>", "(Ljava/lang/String;Lcom/mibot/core/tool/SubActions;Lcom/mibot/core/tool/ToolIndex;)V", "steps", "", "Lkotlinx/serialization/json/JsonObject;", "logs", "droppedLogs", "", "n", "actions", "reads", "navigations", "snapshotId", "abort", "Lcom/mibot/core/cap/web/ScriptAbort;", "abortExtra", "tool", "verb", "Lcom/mibot/core/tool/Verb;", "log", "", "text", "call", "op", "args", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pageRead", "content", "run", "Lcom/mibot/core/cap/web/ScriptRun;", "hintFor", "error", "stop", "", "message", "value", "b", "Lkotlin/Function1;", "Lkotlinx/serialization/json/JsonObjectBuilder;", "Lkotlin/ExtensionFunctionType;", "fail", "bad", "str", "o", "k", "int", "min", "max", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;II)Ljava/lang/Integer;", "orEmpty", "", "Lkotlinx/serialization/json/JsonElement;", "Lkotlinx/serialization/json/JsonArray;", "core"}, k = 1, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
public final class ScriptCalls implements ScriptBridge {
    private ScriptAbort abort;
    private JsonObject abortExtra;
    private int actions;
    private final String callId;
    private int droppedLogs;
    private final List<String> logs;
    private int n;
    private int navigations;
    private int reads;
    private String snapshotId;
    private final List<JsonObject> steps;
    private final SubActions sub;
    private final ToolIndex tools;

    /* JADX INFO: renamed from: com.mibot.core.cap.web.ScriptCalls$call$1, reason: invalid class name */
    /* JADX INFO: compiled from: BrowserScript.kt */
    @Metadata(k = 3, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
    @DebugMetadata(c = "com.mibot.core.cap.web.ScriptCalls", f = "BrowserScript.kt", i = {SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, l = {115}, m = "call", n = {"this", "op", "toolArgs", "write"}, s = {"L$0", "L$1", "L$2", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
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
            return ScriptCalls.this.call(null, null, (Continuation) this);
        }
    }

    public ScriptCalls(String callId, SubActions sub, ToolIndex tools) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(tools, "tools");
        this.callId = callId;
        this.sub = sub;
        this.tools = tools;
        this.steps = new ArrayList();
        this.logs = new ArrayList();
        this.abortExtra = new JsonObject(MapsKt.emptyMap());
    }

    private final String tool(Verb verb) {
        String strNameOf = this.tools.nameOf(verb, WebToolKt.WEB);
        Intrinsics.checkNotNull(strNameOf);
        return strNameOf;
    }

    @Override // com.mibot.core.cap.web.ScriptBridge
    public void log(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (this.logs.size() < 50) {
            this.logs.add(StringsKt.take(text, 500));
        } else {
            this.droppedLogs++;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Code duplicated, block: B:123:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:131:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:135:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:142:0x03df  */
    /* JADX WARN: Code duplicated, block: B:148:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:155:0x0408 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:156:0x040a  */
    /* JADX WARN: Code duplicated, block: B:157:0x0411  */
    /* JADX WARN: Code duplicated, block: B:160:0x041d  */
    /* JADX WARN: Code duplicated, block: B:163:0x046a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:164:0x046b  */
    /* JADX WARN: Code duplicated, block: B:259:0x068d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x02f7, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r37.get("enter"), kotlinx.serialization.json.JsonElementKt.JsonPrimitive(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(true))) == false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x02f9, code lost:
    
        kotlinx.serialization.json.JsonElementBuildersKt.put(r13, "pressEnter", kotlin.coroutines.jvm.internal.Boxing.boxBoolean(true));
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0302, code lost:
    
        r3 = kotlin.TuplesKt.to(r9, r13.build());
        r0 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01b9, code lost:
    
        if (r15.equals("type") == false) goto L265;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x025f, code lost:
    
        if (r15.equals("tap") == false) goto L265;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0263, code lost:
    
        r0 = r14.str(r37, "ref");
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0267, code lost:
    
        if (r0 != null) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0284, code lost:
    
        return r14.bad(r11 + r15 + " needs an element ref from mika.snapshot(), e.g. \"@e3\"");
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0285, code lost:
    
        r3 = r14.snapshotId;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0287, code lost:
    
        if (r3 != null) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0291, code lost:
    
        return r14.fail("no_snapshot", "call mika.snapshot() first; tap and type use refs from the latest snapshot in this script");
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0296, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r15, "tap") == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0298, code lost:
    
        r4 = r14.tool(com.mibot.core.tool.Verb.Tap);
        r7 = new kotlinx.serialization.json.JsonObjectBuilder();
        kotlinx.serialization.json.JsonElementBuildersKt.put(r7, "ref", r0);
        kotlinx.serialization.json.JsonElementBuildersKt.put(r7, r9, r3);
        r3 = kotlin.TuplesKt.to(r4, r7.build());
        r0 = "scroll";
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x02ba, code lost:
    
        r7 = r14.str(r37, "text");
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x02be, code lost:
    
        if (r7 != null) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x02c6, code lost:
    
        return r14.bad("mika.type needs the text to type");
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x02c7, code lost:
    
        r9 = r14.tool(com.mibot.core.tool.Verb.TypeText);
        r13 = new kotlinx.serialization.json.JsonObjectBuilder();
        kotlinx.serialization.json.JsonElementBuildersKt.put(r13, "ref", r0);
        kotlinx.serialization.json.JsonElementBuildersKt.put(r13, r9, r3);
        kotlinx.serialization.json.JsonElementBuildersKt.put(r13, "text", r7);
     */
    @Override // com.mibot.core.cap.web.ScriptBridge
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object call(String str, JsonObject args, Continuation<? super JsonObject> continuation) throws ScriptAbort, KotlinNothingValueException {
        AnonymousClass1 anonymousClass1;
        final ScriptCalls scriptCalls;
        String op;
        String str2;
        String url;
        Pair pair;
        String tool;
        JsonObject toolArgs;
        String str3;
        int i;
        SubActions runner;
        int i2;
        AnonymousClass1 anonymousClass2;
        Object objRun;
        int i3;
        JsonPrimitive jsonPrimitive;
        String message;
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
        String str4 = "snapshot";
        String str5 = "waitText";
        String str6 = "snapshotId";
        String str7 = "url";
        String str8 = "navigate";
        switch (anonymousClass1.label) {
            case SPAN_FLAGS_DO_NOT_USE_VALUE:
                ResultKt.throwOnFailure($result);
                scriptCalls = this;
                op = str;
                ScriptAbort it = scriptCalls.abort;
                if (it != null) {
                    throw it;
                }
                if (BrowserScriptKt.PAGE_READS.contains(op)) {
                    return scriptCalls.pageRead(op, args);
                }
                AnonymousClass1 anonymousClass3 = anonymousClass1;
                switch (op.hashCode()) {
                    case -907680051:
                        str4 = "snapshot";
                        str5 = "waitText";
                        str6 = "snapshotId";
                        str7 = "url";
                        str8 = "navigate";
                        str2 = "mika.";
                        url = "scroll";
                        if (op.equals(url)) {
                            String dir = scriptCalls.str(args, "direction");
                            if (dir != null) {
                                if (!SetsKt.setOf(new String[]{"up", "down", "left", "right"}).contains(dir)) {
                                    dir = null;
                                }
                                if (dir != null) {
                                    Integer numM13int = scriptCalls.m13int(args, "amount", 1, 20);
                                    if (numM13int == null) {
                                        return scriptCalls.bad("amount must be 1-20");
                                    }
                                    int amount = numM13int.intValue();
                                    String olVar = scriptCalls.tool(Verb.Scroll);
                                    JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                                    JsonElementBuildersKt.put(builder$iv, "direction", dir);
                                    if (amount > 0) {
                                        JsonElementBuildersKt.put(builder$iv, "amount", Boxing.boxInt(amount));
                                    }
                                    pair = TuplesKt.to(olVar, builder$iv.build());
                                    tool = (String) pair.component1();
                                    toolArgs = (JsonObject) pair.component2();
                                    if (!Intrinsics.areEqual(op, "tap") || Intrinsics.areEqual(op, "type")) {
                                        str3 = str8;
                                    } else {
                                        str3 = str8;
                                        if (!Intrinsics.areEqual(op, str3) && !Intrinsics.areEqual(op, url)) {
                                            i = 0;
                                        }
                                        if (i == 0 && scriptCalls.actions >= 20) {
                                            scriptCalls.stop("limit_exceeded", "the script reached its limit of 20 actions");
                                            throw new KotlinNothingValueException();
                                        }
                                        if (!Intrinsics.areEqual(op, str3) && scriptCalls.navigations >= 3) {
                                            scriptCalls.stop("limit_exceeded", "the script reached its limit of 3 navigations");
                                            throw new KotlinNothingValueException();
                                        }
                                        if (i != 0 && scriptCalls.reads >= 40) {
                                            scriptCalls.stop("limit_exceeded", "the script reached its limit of 40 reads");
                                            throw new KotlinNothingValueException();
                                        }
                                        runner = scriptCalls.sub;
                                        if (runner != null) {
                                            scriptCalls.stop("actions_unavailable", "page actions cannot be run from a script here");
                                            throw new KotlinNothingValueException();
                                        }
                                        if (i != 0) {
                                            i2 = 1;
                                            scriptCalls.actions++;
                                        } else {
                                            i2 = 1;
                                            scriptCalls.reads++;
                                        }
                                        if (Intrinsics.areEqual(op, str3)) {
                                            scriptCalls.navigations += i2;
                                        }
                                        String str9 = scriptCalls.callId;
                                        scriptCalls.n += i2;
                                        Part.ToolCall toolCall = new Part.ToolCall(str9 + "." + scriptCalls.n, tool, toolArgs.toString(), (String) null, 8, (DefaultConstructorMarker) null);
                                        anonymousClass2 = anonymousClass3;
                                        anonymousClass2.L$0 = scriptCalls;
                                        anonymousClass2.L$1 = op;
                                        anonymousClass2.L$2 = toolArgs;
                                        anonymousClass2.I$0 = i;
                                        anonymousClass2.label = 1;
                                        objRun = runner.run(toolCall, anonymousClass2);
                                        if (objRun == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        i3 = i;
                                    }
                                    i = 1;
                                    if (i == 0) {
                                    }
                                    if (!Intrinsics.areEqual(op, str3)) {
                                    }
                                    if (i != 0) {
                                    }
                                    runner = scriptCalls.sub;
                                    if (runner != null) {
                                        scriptCalls.stop("actions_unavailable", "page actions cannot be run from a script here");
                                        throw new KotlinNothingValueException();
                                    }
                                    if (i != 0) {
                                        i2 = 1;
                                        scriptCalls.actions++;
                                    } else {
                                        i2 = 1;
                                        scriptCalls.reads++;
                                    }
                                    if (Intrinsics.areEqual(op, str3)) {
                                        scriptCalls.navigations += i2;
                                    }
                                    String str10 = scriptCalls.callId;
                                    scriptCalls.n += i2;
                                    Part.ToolCall toolCall2 = new Part.ToolCall(str10 + "." + scriptCalls.n, tool, toolArgs.toString(), (String) null, 8, (DefaultConstructorMarker) null);
                                    anonymousClass2 = anonymousClass3;
                                    anonymousClass2.L$0 = scriptCalls;
                                    anonymousClass2.L$1 = op;
                                    anonymousClass2.L$2 = toolArgs;
                                    anonymousClass2.I$0 = i;
                                    anonymousClass2.label = 1;
                                    objRun = runner.run(toolCall2, anonymousClass2);
                                    if (objRun == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    i3 = i;
                                }
                                break;
                            }
                            return scriptCalls.bad("mika.scroll takes 'up', 'down', 'left' or 'right'");
                        }
                        return scriptCalls.fail("unknown_call", str2 + op + " does not exist");
                    case 114595:
                        str2 = "mika.";
                        break;
                    case 3496342:
                        str4 = "snapshot";
                        str5 = "waitText";
                        str6 = "snapshotId";
                        str7 = "url";
                        str8 = "navigate";
                        str2 = "mika.";
                        if (op.equals("read")) {
                            Integer numM13int2 = scriptCalls.m13int(args, "maxChars", 1, 30000);
                            if (numM13int2 == null) {
                                return scriptCalls.bad("maxChars must be an integer 1-30000");
                            }
                            int max = numM13int2.intValue();
                            Integer numM13int3 = scriptCalls.m13int(args, "offset", 0, Integer.MAX_VALUE);
                            if (numM13int3 == null) {
                                return scriptCalls.bad("offset must be a non-negative integer");
                            }
                            int offset = numM13int3.intValue();
                            String olVar2 = scriptCalls.tool(Verb.ReadPage);
                            JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
                            Integer numBoxInt = Boxing.boxInt(max);
                            int max2 = numBoxInt.intValue();
                            if ((max2 > 0 ? 1 : 0) == 0) {
                                numBoxInt = null;
                            }
                            JsonElementBuildersKt.put(builder$iv2, "maxChars", Boxing.boxInt(numBoxInt != null ? numBoxInt.intValue() : 4000));
                            JsonElementBuildersKt.put(builder$iv2, "offset", Boxing.boxInt(offset));
                            pair = TuplesKt.to(olVar2, builder$iv2.build());
                            url = "scroll";
                            tool = (String) pair.component1();
                            toolArgs = (JsonObject) pair.component2();
                            if (Intrinsics.areEqual(op, "tap")) {
                                str3 = str8;
                                i = 1;
                            } else {
                                str3 = str8;
                                i = 1;
                            }
                            if (i == 0) {
                            }
                            if (!Intrinsics.areEqual(op, str3)) {
                            }
                            if (i != 0) {
                            }
                            runner = scriptCalls.sub;
                            if (runner != null) {
                                scriptCalls.stop("actions_unavailable", "page actions cannot be run from a script here");
                                throw new KotlinNothingValueException();
                            }
                            if (i != 0) {
                                i2 = 1;
                                scriptCalls.actions++;
                            } else {
                                i2 = 1;
                                scriptCalls.reads++;
                            }
                            if (Intrinsics.areEqual(op, str3)) {
                                scriptCalls.navigations += i2;
                            }
                            String str11 = scriptCalls.callId;
                            scriptCalls.n += i2;
                            Part.ToolCall toolCall3 = new Part.ToolCall(str11 + "." + scriptCalls.n, tool, toolArgs.toString(), (String) null, 8, (DefaultConstructorMarker) null);
                            anonymousClass2 = anonymousClass3;
                            anonymousClass2.L$0 = scriptCalls;
                            anonymousClass2.L$1 = op;
                            anonymousClass2.L$2 = toolArgs;
                            anonymousClass2.I$0 = i;
                            anonymousClass2.label = 1;
                            objRun = runner.run(toolCall3, anonymousClass2);
                            if (objRun == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            i3 = i;
                            break;
                            break;
                        }
                        return scriptCalls.fail("unknown_call", str2 + op + " does not exist");
                    case 3575610:
                        str2 = "mika.";
                        break;
                    case 245336130:
                        if (op.equals("waitText")) {
                            String text = scriptCalls.str(args, "text");
                            if (text == null) {
                                return scriptCalls.bad("mika.wait needs {text}");
                            }
                            str5 = "waitText";
                            str4 = "snapshot";
                            Integer numM13int4 = scriptCalls.m13int(args, "timeoutMs", 0, 10000);
                            if (numM13int4 == null) {
                                return scriptCalls.bad("timeoutMs must be 0-10000");
                            }
                            int ms = numM13int4.intValue();
                            String olVar3 = scriptCalls.tool(Verb.WaitFor);
                            JsonObjectBuilder builder$iv3 = new JsonObjectBuilder();
                            str7 = "url";
                            str8 = "navigate";
                            JsonElementBuildersKt.put(builder$iv3, "condition", "text_present");
                            JsonElementBuildersKt.put(builder$iv3, "value", text);
                            Integer numBoxInt2 = Boxing.boxInt(ms);
                            int ms2 = numBoxInt2.intValue();
                            if ((ms2 > 0 ? 1 : 0) == 0) {
                                numBoxInt2 = null;
                            }
                            str6 = "snapshotId";
                            str2 = "mika.";
                            JsonElementBuildersKt.put(builder$iv3, "seconds", Boxing.boxDouble(RangesKt.coerceAtLeast(((double) (numBoxInt2 != null ? numBoxInt2.intValue() : ReadScriptKt.READ_SLEEP_MAX_MS)) / 1000.0d, 0.5d)));
                            pair = TuplesKt.to(olVar3, builder$iv3.build());
                            url = "scroll";
                            tool = (String) pair.component1();
                            toolArgs = (JsonObject) pair.component2();
                            if (Intrinsics.areEqual(op, "tap")) {
                                str3 = str8;
                                i = 1;
                            } else {
                                str3 = str8;
                                i = 1;
                            }
                            if (i == 0) {
                            }
                            if (!Intrinsics.areEqual(op, str3)) {
                            }
                            if (i != 0) {
                            }
                            runner = scriptCalls.sub;
                            if (runner != null) {
                                scriptCalls.stop("actions_unavailable", "page actions cannot be run from a script here");
                                throw new KotlinNothingValueException();
                            }
                            if (i != 0) {
                                i2 = 1;
                                scriptCalls.actions++;
                            } else {
                                i2 = 1;
                                scriptCalls.reads++;
                            }
                            if (Intrinsics.areEqual(op, str3)) {
                                scriptCalls.navigations += i2;
                            }
                            String str12 = scriptCalls.callId;
                            scriptCalls.n += i2;
                            Part.ToolCall toolCall4 = new Part.ToolCall(str12 + "." + scriptCalls.n, tool, toolArgs.toString(), (String) null, 8, (DefaultConstructorMarker) null);
                            anonymousClass2 = anonymousClass3;
                            anonymousClass2.L$0 = scriptCalls;
                            anonymousClass2.L$1 = op;
                            anonymousClass2.L$2 = toolArgs;
                            anonymousClass2.I$0 = i;
                            anonymousClass2.label = 1;
                            objRun = runner.run(toolCall4, anonymousClass2);
                            if (objRun == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            i3 = i;
                            break;
                            break;
                        }
                        str2 = "mika.";
                        return scriptCalls.fail("unknown_call", str2 + op + " does not exist");
                    case 284874180:
                        if (!op.equals("snapshot")) {
                            str2 = "mika.";
                            return scriptCalls.fail("unknown_call", str2 + op + " does not exist");
                        }
                        str4 = "snapshot";
                        str5 = "waitText";
                        str6 = "snapshotId";
                        str7 = "url";
                        str8 = "navigate";
                        str2 = "mika.";
                        pair = TuplesKt.to(scriptCalls.tool(Verb.ListElements), new JsonObject(MapsKt.emptyMap()));
                        url = "scroll";
                        tool = (String) pair.component1();
                        toolArgs = (JsonObject) pair.component2();
                        if (Intrinsics.areEqual(op, "tap")) {
                            str3 = str8;
                            i = 1;
                        } else {
                            str3 = str8;
                            i = 1;
                        }
                        if (i == 0) {
                        }
                        if (!Intrinsics.areEqual(op, str3)) {
                        }
                        if (i != 0) {
                        }
                        runner = scriptCalls.sub;
                        if (runner != null) {
                            scriptCalls.stop("actions_unavailable", "page actions cannot be run from a script here");
                            throw new KotlinNothingValueException();
                        }
                        if (i != 0) {
                            i2 = 1;
                            scriptCalls.actions++;
                        } else {
                            i2 = 1;
                            scriptCalls.reads++;
                        }
                        if (Intrinsics.areEqual(op, str3)) {
                            scriptCalls.navigations += i2;
                        }
                        String str13 = scriptCalls.callId;
                        scriptCalls.n += i2;
                        Part.ToolCall toolCall5 = new Part.ToolCall(str13 + "." + scriptCalls.n, tool, toolArgs.toString(), (String) null, 8, (DefaultConstructorMarker) null);
                        anonymousClass2 = anonymousClass3;
                        anonymousClass2.L$0 = scriptCalls;
                        anonymousClass2.L$1 = op;
                        anonymousClass2.L$2 = toolArgs;
                        anonymousClass2.I$0 = i;
                        anonymousClass2.label = 1;
                        objRun = runner.run(toolCall5, anonymousClass2);
                        if (objRun == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        i3 = i;
                        break;
                        break;
                        break;
                    case 2102494577:
                        if (op.equals("navigate")) {
                            String url2 = scriptCalls.str(args, "url");
                            if (url2 == null) {
                                return scriptCalls.bad("mika.navigate needs a full http(s) url");
                            }
                            String olVar4 = scriptCalls.tool(Verb.Navigate);
                            JsonObjectBuilder builder$iv4 = new JsonObjectBuilder();
                            JsonElementBuildersKt.put(builder$iv4, "url", url2);
                            Pair pair2 = TuplesKt.to(olVar4, builder$iv4.build());
                            str4 = "snapshot";
                            str5 = "waitText";
                            str6 = "snapshotId";
                            str7 = "url";
                            str8 = "navigate";
                            str2 = "mika.";
                            pair = pair2;
                            url = "scroll";
                            tool = (String) pair.component1();
                            toolArgs = (JsonObject) pair.component2();
                            if (Intrinsics.areEqual(op, "tap")) {
                                str3 = str8;
                                i = 1;
                            } else {
                                str3 = str8;
                                i = 1;
                            }
                            if (i == 0) {
                            }
                            if (!Intrinsics.areEqual(op, str3)) {
                            }
                            if (i != 0) {
                            }
                            runner = scriptCalls.sub;
                            if (runner != null) {
                                scriptCalls.stop("actions_unavailable", "page actions cannot be run from a script here");
                                throw new KotlinNothingValueException();
                            }
                            if (i != 0) {
                                i2 = 1;
                                scriptCalls.actions++;
                            } else {
                                i2 = 1;
                                scriptCalls.reads++;
                            }
                            if (Intrinsics.areEqual(op, str3)) {
                                scriptCalls.navigations += i2;
                            }
                            String str14 = scriptCalls.callId;
                            scriptCalls.n += i2;
                            Part.ToolCall toolCall6 = new Part.ToolCall(str14 + "." + scriptCalls.n, tool, toolArgs.toString(), (String) null, 8, (DefaultConstructorMarker) null);
                            anonymousClass2 = anonymousClass3;
                            anonymousClass2.L$0 = scriptCalls;
                            anonymousClass2.L$1 = op;
                            anonymousClass2.L$2 = toolArgs;
                            anonymousClass2.I$0 = i;
                            anonymousClass2.label = 1;
                            objRun = runner.run(toolCall6, anonymousClass2);
                            if (objRun == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            i3 = i;
                            break;
                            break;
                        }
                        str2 = "mika.";
                        return scriptCalls.fail("unknown_call", str2 + op + " does not exist");
                    default:
                        str2 = "mika.";
                        return scriptCalls.fail("unknown_call", str2 + op + " does not exist");
                }
                break;
            case 1:
                i3 = anonymousClass1.I$0;
                toolArgs = (JsonObject) anonymousClass1.L$2;
                op = (String) anonymousClass1.L$1;
                scriptCalls = (ScriptCalls) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objRun = $result;
                str4 = "snapshot";
                str5 = "waitText";
                str6 = "snapshotId";
                str7 = "url";
                anonymousClass2 = anonymousClass1;
                str2 = "mika.";
                str3 = "navigate";
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        final ToolExecution exec = (ToolExecution) objRun;
        final JsonObject c = exec.getContent();
        boolean ok = Intrinsics.areEqual(c.get("ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)));
        Object obj = c.get("error");
        JsonPrimitive jsonPrimitive2 = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        String error = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
        List<JsonObject> list = scriptCalls.steps;
        JsonObjectBuilder builder$iv5 = new JsonObjectBuilder();
        String str15 = str6;
        String str16 = str3;
        JsonElementBuildersKt.put(builder$iv5, "n", Boxing.boxInt(scriptCalls.n));
        JsonElementBuildersKt.put(builder$iv5, "op", op);
        Object obj2 = toolArgs.get("ref");
        JsonPrimitive it2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        if (it2 != null) {
            builder$iv5.put("ref", (JsonElement) it2);
        }
        String str17 = str7;
        Object obj3 = toolArgs.get(str17);
        JsonPrimitive it3 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
        if (it3 != null) {
            builder$iv5.put(str17, (JsonElement) it3);
        }
        JsonElementBuildersKt.put(builder$iv5, "ok", Boxing.boxBoolean(ok));
        Boolean changed = exec.getChanged();
        if (changed != null) {
            JsonElementBuildersKt.put(builder$iv5, "changed", Boxing.boxBoolean(changed.booleanValue()));
        }
        if (!ok) {
            JsonElementBuildersKt.put(builder$iv5, "error", error == null ? "failed" : error);
        }
        if (Intrinsics.areEqual(c.get("executed"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(false)))) {
            JsonElementBuildersKt.put(builder$iv5, "executed", Boxing.boxBoolean(false));
        }
        list.add(builder$iv5.build());
        if (!ok) {
            Object obj4 = c.get("message");
            JsonPrimitive jsonPrimitive3 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
            if (jsonPrimitive3 == null || (message = JsonElementKt.getContentOrNull(jsonPrimitive3)) == null) {
                message = error == null ? "failed" : error;
            }
            if (!CollectionsKt.contains(BrowserScriptKt.FATAL, error)) {
                if (error == null) {
                    error = "failed";
                }
                return scriptCalls.fail(error, message);
            }
            JsonObjectBuilder builder$iv6 = new JsonObjectBuilder();
            JsonElement it4 = (JsonElement) c.get("action");
            if (it4 != null) {
                builder$iv6.put("action", it4);
            }
            JsonElement it5 = (JsonElement) c.get("matched");
            if (it5 != null) {
                builder$iv6.put("matched", it5);
            }
            scriptCalls.abortExtra = builder$iv6.build();
            Intrinsics.checkNotNull(error);
            scriptCalls.stop(error, str2 + op + " (action " + scriptCalls.steps.size() + ") stopped the script: " + message);
            throw new KotlinNothingValueException();
        }
        if (i3 != 0) {
            jsonPrimitive = null;
            scriptCalls.snapshotId = null;
        } else {
            jsonPrimitive = null;
        }
        switch (op.hashCode()) {
            case 3496342:
                if (op.equals("read")) {
                    return scriptCalls.value(new Function1() { // from class: com.mibot.core.cap.web.ScriptCalls$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj5) {
                            return ScriptCalls.call$lambda$23(c, (JsonObjectBuilder) obj5);
                        }
                    });
                }
                break;
            case 245336130:
                if (op.equals(str5)) {
                    JsonObjectBuilder builder$iv7 = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv7, "ok", Boxing.boxBoolean(true));
                    JsonElement jsonElement = (JsonElement) c.get("met");
                    if (jsonElement == null) {
                        jsonElement = (JsonElement) JsonElementKt.JsonPrimitive(Boxing.boxBoolean(false));
                    }
                    builder$iv7.put("value", jsonElement);
                    return builder$iv7.build();
                }
                break;
            case 284874180:
                if (op.equals(str4)) {
                    Object obj5 = c.get(str15);
                    JsonPrimitive jsonPrimitive4 = obj5 instanceof JsonPrimitive ? (JsonPrimitive) obj5 : jsonPrimitive;
                    scriptCalls.snapshotId = jsonPrimitive4 != null ? JsonElementKt.getContentOrNull(jsonPrimitive4) : jsonPrimitive;
                    return scriptCalls.value(new Function1() { // from class: com.mibot.core.cap.web.ScriptCalls$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj6) {
                            return ScriptCalls.call$lambda$21(c, scriptCalls, (JsonObjectBuilder) obj6);
                        }
                    });
                }
                break;
            case 2102494577:
                if (op.equals(str16)) {
                    return scriptCalls.value(new Function1() { // from class: com.mibot.core.cap.web.ScriptCalls$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj6) {
                            return ScriptCalls.call$lambda$25(c, (JsonObjectBuilder) obj6);
                        }
                    });
                }
                break;
        }
        return scriptCalls.value(new Function1() { // from class: com.mibot.core.cap.web.ScriptCalls$$ExternalSyntheticLambda3
            public final Object invoke(Object obj6) {
                return ScriptCalls.call$lambda$28(exec, c, (JsonObjectBuilder) obj6);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit call$lambda$21(JsonObject $c, ScriptCalls this$0, JsonObjectBuilder $this$value) {
        JsonObject jsonObjectBuild;
        Intrinsics.checkNotNullParameter($this$value, "$this$value");
        JsonElement jsonElement = (JsonElement) $c.get("snapshotId");
        if (jsonElement == null) {
            jsonElement = (JsonElement) JsonNull.INSTANCE;
        }
        $this$value.put("snapshotId", jsonElement);
        JsonElement it = (JsonElement) $c.get("url");
        if (it != null) {
            $this$value.put("url", it);
        }
        JsonElement it2 = (JsonElement) $c.get("title");
        if (it2 != null) {
            $this$value.put("title", it2);
        }
        Object obj = $c.get("elements");
        Iterable $this$mapNotNull$iv = this$0.orEmpty(obj instanceof JsonArray ? (JsonArray) obj : null);
        int $i$f$mapNotNull = 0;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            JsonObject jsonObject = (JsonElement) element$iv$iv$iv;
            Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
            JsonObject o = jsonObject instanceof JsonObject ? jsonObject : null;
            if (o == null) {
                jsonObjectBuild = null;
            } else {
                JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                JsonElement jsonElement2 = (JsonElement) o.get("ref");
                if (jsonElement2 == null) {
                    jsonElement2 = (JsonElement) JsonNull.INSTANCE;
                }
                JsonElement e = jsonElement2;
                builder$iv.put("ref", e);
                JsonElement jsonElement3 = (JsonElement) o.get("role");
                if (jsonElement3 == null) {
                    jsonElement3 = (JsonElement) JsonNull.INSTANCE;
                }
                builder$iv.put("role", jsonElement3);
                JsonElement jsonElement4 = (JsonElement) o.get("name");
                if (jsonElement4 == null) {
                    jsonElement4 = (JsonElement) JsonNull.INSTANCE;
                }
                builder$iv.put("name", jsonElement4);
                JsonElement jsonElement5 = (JsonElement) o.get("center");
                if (jsonElement5 == null) {
                    jsonElement5 = (JsonElement) JsonNull.INSTANCE;
                }
                builder$iv.put("center", jsonElement5);
                jsonObjectBuild = builder$iv.build();
            }
            if (jsonObjectBuild != null) {
                destination$iv$iv.add(jsonObjectBuild);
            }
            $this$mapNotNull$iv = $this$mapNotNull$iv2;
            $i$f$mapNotNull = $i$f$mapNotNull;
        }
        $this$value.put("elements", new JsonArray((List) destination$iv$iv));
        JsonElement jsonElement6 = (JsonElement) $c.get("truncated");
        if (jsonElement6 == null) {
            jsonElement6 = (JsonElement) JsonElementKt.JsonPrimitive(false);
        }
        $this$value.put("truncated", jsonElement6);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit call$lambda$23(JsonObject $c, JsonObjectBuilder $this$value) {
        Intrinsics.checkNotNullParameter($this$value, "$this$value");
        for (String k : CollectionsKt.listOf(new String[]{"url", "title", "text", "links", "truncated", "nextOffset"})) {
            JsonElement it = (JsonElement) $c.get(k);
            if (it != null) {
                $this$value.put(k, it);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit call$lambda$25(JsonObject $c, JsonObjectBuilder $this$value) {
        Intrinsics.checkNotNullParameter($this$value, "$this$value");
        for (String k : CollectionsKt.listOf(new String[]{"url", "title", "loaded", "httpStatus"})) {
            JsonElement it = (JsonElement) $c.get(k);
            if (it != null) {
                $this$value.put(k, it);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit call$lambda$28(ToolExecution $exec, JsonObject $c, JsonObjectBuilder $this$value) {
        JsonPrimitive JsonPrimitive;
        Intrinsics.checkNotNullParameter($this$value, "$this$value");
        Boolean p0 = $exec.getChanged();
        if (p0 == null || (JsonPrimitive = JsonElementKt.JsonPrimitive(p0)) == null) {
            JsonPrimitive = JsonNull.INSTANCE;
        }
        $this$value.put("changed", (JsonElement) JsonPrimitive);
        JsonElement it = (JsonElement) $c.get("verification");
        if (it != null) {
            $this$value.put("verification", it);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Code duplicated, block: B:49:0x00b8  */
    private final JsonObject pageRead(String op, JsonObject args) throws ScriptAbort, KotlinNothingValueException {
        List listListOf;
        boolean z;
        String mode;
        String content;
        String selector = str(args, "selector");
        if (selector != null) {
            if (!(selector.length() <= 500)) {
                selector = null;
            }
            if (selector != null) {
                if (SelectorPolicy.INSTANCE.selectsByValue(selector)) {
                    return fail("invalid_selector", "selecting by the value attribute is not allowed; read values with fields: ['value']");
                }
                JsonPrimitive jsonPrimitive = (JsonElement) args.get("fields");
                if (jsonPrimitive == null || (jsonPrimitive instanceof JsonNull)) {
                    listListOf = CollectionsKt.listOf("text");
                } else if (jsonPrimitive instanceof JsonPrimitive) {
                    JsonPrimitive it = jsonPrimitive;
                    JsonPrimitive jsonPrimitive2 = it.isString() ? jsonPrimitive : null;
                    listListOf = CollectionsKt.listOfNotNull(jsonPrimitive2 != null ? jsonPrimitive2.getContent() : null);
                } else {
                    if (!(jsonPrimitive instanceof JsonArray)) {
                        return bad("fields must be a list of 'text', 'attrs', 'value', 'box' or 'count'");
                    }
                    Iterable $this$mapNotNull$iv = (Iterable) jsonPrimitive;
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                        JsonPrimitive jsonPrimitive3 = (JsonElement) element$iv$iv$iv;
                        JsonPrimitive jsonPrimitive4 = jsonPrimitive3 instanceof JsonPrimitive ? jsonPrimitive3 : null;
                        if (jsonPrimitive4 != null) {
                            JsonPrimitive p = jsonPrimitive4;
                            if (!p.isString()) {
                                jsonPrimitive4 = null;
                            }
                            if (jsonPrimitive4 != null) {
                                content = jsonPrimitive4.getContent();
                            } else {
                                content = null;
                            }
                        } else {
                            content = null;
                        }
                        if (content != null) {
                            destination$iv$iv.add(content);
                        }
                    }
                    listListOf = (List) destination$iv$iv;
                }
                List fields = listListOf;
                if (!fields.isEmpty()) {
                    List $this$any$iv = fields;
                    if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                        Iterator it2 = $this$any$iv.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z = false;
                                break;
                            }
                            Object element$iv = it2.next();
                            String it3 = (String) element$iv;
                            if (!BrowserScriptKt.QUERY_FIELDS.contains(it3)) {
                                z = true;
                                break;
                            }
                        }
                    } else {
                        z = false;
                    }
                    if (!z) {
                        Integer numM13int = m13int(args, "limit", 1, 200);
                        if (numM13int == null) {
                            return bad("limit must be 1-200");
                        }
                        int limit = numM13int.intValue();
                        int textMax = Intrinsics.areEqual(op, "text") ? 30000 : 4000;
                        Integer numM13int2 = m13int(args, "maxChars", 1, textMax);
                        if (numM13int2 == null) {
                            return bad("maxChars must be 1-" + textMax);
                        }
                        int maxChars = numM13int2.intValue();
                        if (this.reads >= 40) {
                            stop("limit_exceeded", "the script reached its limit of 40 reads");
                            throw new KotlinNothingValueException();
                        }
                        this.reads++;
                        List<JsonObject> list = this.steps;
                        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                        this.n++;
                        JsonElementBuildersKt.put(builder$iv, "n", Integer.valueOf(this.n));
                        JsonElementBuildersKt.put(builder$iv, "op", op);
                        JsonElementBuildersKt.put(builder$iv, "selector", StringsKt.take(selector, 100));
                        JsonElementBuildersKt.put(builder$iv, "ok", true);
                        list.add(builder$iv.build());
                        if (Intrinsics.areEqual(op, "text")) {
                            mode = "text";
                        } else {
                            mode = "count";
                            if (!Intrinsics.areEqual(fields, CollectionsKt.listOf("count"))) {
                                mode = Intrinsics.areEqual(op, "query") ? "one" : "all";
                            }
                        }
                        JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(builder$iv2, "ok", true);
                        JsonObjectBuilder builder$iv3 = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(builder$iv3, "mode", mode);
                        JsonElementBuildersKt.put(builder$iv3, "selector", selector);
                        List $this$map$iv = fields;
                        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                        for (Object item$iv$iv : $this$map$iv) {
                            String p0 = (String) item$iv$iv;
                            destination$iv$iv2.add(JsonElementKt.JsonPrimitive(p0));
                            $this$map$iv = $this$map$iv;
                        }
                        builder$iv3.put("fields", new JsonArray((List) destination$iv$iv2));
                        Integer numValueOf = Integer.valueOf(limit);
                        int it4 = numValueOf.intValue();
                        int it5 = it4 > 0 ? 1 : 0;
                        if (it5 == 0) {
                            numValueOf = null;
                        }
                        JsonElementBuildersKt.put(builder$iv3, "limit", Integer.valueOf(numValueOf != null ? numValueOf.intValue() : 50));
                        Integer numValueOf2 = Integer.valueOf(maxChars);
                        int it6 = numValueOf2.intValue();
                        if (!(it6 > 0)) {
                            numValueOf2 = null;
                        }
                        JsonElementBuildersKt.put(builder$iv3, "maxChars", Integer.valueOf(numValueOf2 != null ? numValueOf2.intValue() : Intrinsics.areEqual(op, "text") ? 4000 : 500));
                        Unit unit = Unit.INSTANCE;
                        builder$iv2.put("read", builder$iv3.build());
                        return builder$iv2.build();
                    }
                }
                return bad("fields must be a list of 'text', 'attrs', 'value', 'box' or 'count'");
            }
        }
        return bad("mika." + op + " needs a CSS selector (at most 500 characters)");
    }

    public final JsonObject content(ScriptRun run) {
        String strTake;
        Intrinsics.checkNotNullParameter(run, "run");
        ScriptAbort stopped = this.abort;
        int $i$f$buildJsonObject = 0;
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        if (stopped != null) {
            JsonElementBuildersKt.put(builder$iv, "ok", false);
            JsonElementBuildersKt.put(builder$iv, "error", stopped.getError());
            JsonElementBuildersKt.put(builder$iv, "message", stopped.getMessage() + hintFor(stopped.getError()));
            Map $this$forEach$iv = this.abortExtra;
            for (Map.Entry element$iv : $this$forEach$iv.entrySet()) {
                String k = (String) element$iv.getKey();
                builder$iv.put(k, (JsonElement) element$iv.getValue());
                $i$f$buildJsonObject = $i$f$buildJsonObject;
            }
            if (Intrinsics.areEqual(stopped.getError(), "confirmation_required")) {
                JsonElementBuildersKt.put(builder$iv, "counts_as_failure", false);
            }
            JsonElementBuildersKt.put(builder$iv, "recoverable", true);
        } else if (run instanceof ScriptRun.Done) {
            JsonElementBuildersKt.put(builder$iv, "ok", true);
            JsonElementBuildersKt.put(builder$iv, "endedBy", "return");
            String v = ((ScriptRun.Done) run).getValueJson();
            if (v == null || (strTake = StringsKt.take(v, 20000)) == null) {
                strTake = "null";
            }
            JsonElementBuildersKt.put(builder$iv, "result", strTake);
            JsonElementBuildersKt.put(builder$iv, "truncated", Boolean.valueOf((v != null ? v.length() : 0) > 20000));
        } else if (run instanceof ScriptRun.Navigated) {
            JsonElementBuildersKt.put(builder$iv, "ok", true);
            JsonElementBuildersKt.put(builder$iv, "endedBy", "navigation");
            JsonElementBuildersKt.put(builder$iv, "message", "The page navigated to a new document, which ends the script (its state is gone). Observe the new page, then continue or run another script.");
        } else if (run instanceof ScriptRun.Failed) {
            JsonElementBuildersKt.put(builder$iv, "ok", false);
            JsonElementBuildersKt.put(builder$iv, "error", ((ScriptRun.Failed) run).getError());
            JsonElementBuildersKt.put(builder$iv, "message", ((ScriptRun.Failed) run).getMessage() + hintFor(((ScriptRun.Failed) run).getError()));
            Integer line = ((ScriptRun.Failed) run).getLine();
            if (line != null) {
                int it = line.intValue();
                JsonElementBuildersKt.put(builder$iv, "line", Integer.valueOf(it));
            }
            JsonElementBuildersKt.put(builder$iv, "recoverable", true);
        }
        builder$iv.put("actions", new JsonArray(this.steps));
        if (!this.logs.isEmpty()) {
            Iterable $this$map$iv = this.logs;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                String p0 = (String) item$iv$iv;
                destination$iv$iv.add(JsonElementKt.JsonPrimitive(p0));
            }
            builder$iv.put("logs", new JsonArray((List) destination$iv$iv));
        }
        if (this.droppedLogs > 0) {
            JsonElementBuildersKt.put(builder$iv, "logsDropped", Integer.valueOf(this.droppedLogs));
        }
        return builder$iv.build();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:31:0x0056 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x0059 A[ORIG_RETURN, RETURN] */
    private final String hintFor(String error) {
        switch (error) {
            case "blocked_network":
                return ". The script stopped: only mika actions may change the page. Observe before going on.";
            case "limit_exceeded":
                return ". Split the work: return what you have and continue with another script.";
            case "devtools_unavailable":
                return ". Do the steps with web_observe, web_tap and web_type_text instead.";
            case "timeout":
                return ". Do less per script, or raise timeoutMs (at most 60000).";
            case "script_error":
                return ". Fix the script and run it again. The script has no DOM (document, window and the like are undefined): read with mika.query / mika.queryAll / mika.text, act with mika.tap / mika.type / mika.scroll / mika.navigate.";
            case "blocked_navigation":
                return ". The script stopped: only mika actions may change the page. Observe before going on.";
            case "confirmation_required":
                return ". That action was not run, and the script stopped. Irreversible actions never run from a script: call request_confirmation, then do that step as a normal tool call.";
            default:
                return "";
        }
    }

    private final Void stop(String error, String message) throws ScriptAbort {
        ScriptAbort it = new ScriptAbort(error, message);
        this.abort = it;
        throw it;
    }

    private final JsonObject value(Function1<? super JsonObjectBuilder, Unit> b) {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "ok", true);
        JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
        b.invoke(builder$iv2);
        builder$iv.put("value", builder$iv2.build());
        return builder$iv.build();
    }

    private final JsonObject fail(String error, String message) {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "ok", false);
        JsonElementBuildersKt.put(builder$iv, "error", error);
        JsonElementBuildersKt.put(builder$iv, "message", message);
        return builder$iv.build();
    }

    private final JsonObject bad(String message) {
        return fail("invalid_arguments", message);
    }

    private final String str(JsonObject o, String k) {
        String it;
        Object obj = o.get(k);
        JsonPrimitive it2 = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (it2 == null) {
            return null;
        }
        if (!it2.isString()) {
            it2 = null;
        }
        if (it2 == null || (it = it2.getContent()) == null || StringsKt.isBlank(it)) {
            return null;
        }
        return it;
    }

    /* JADX INFO: renamed from: int, reason: not valid java name */
    private final Integer m13int(JsonObject o, String k, int min, int max) {
        Integer intOrNull;
        JsonPrimitive jsonPrimitive = (JsonElement) o.get(k);
        boolean z = false;
        if (jsonPrimitive == null || (jsonPrimitive instanceof JsonNull)) {
            return 0;
        }
        JsonPrimitive it = jsonPrimitive instanceof JsonPrimitive ? jsonPrimitive : null;
        if (it != null) {
            if (it.isString()) {
                it = null;
            }
            if (it != null && (intOrNull = JsonElementKt.getIntOrNull(it)) != null) {
                int i = intOrNull.intValue();
                Integer numValueOf = Integer.valueOf(i);
                int it2 = numValueOf.intValue();
                if (min <= it2 && it2 <= max) {
                    z = true;
                }
                if (z) {
                    return numValueOf;
                }
                return null;
            }
        }
        return null;
    }

    private final List<JsonElement> orEmpty(JsonArray $this$orEmpty) {
        return $this$orEmpty != null ? (List) $this$orEmpty : CollectionsKt.emptyList();
    }
}
