package com.openminis.app.ui.chat.share;

import java.io.File;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: ChatExportRenderer.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lcom/openminis/app/ui/chat/share/ChatExportRenderer$Result;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.share.ChatExportRenderer$drawImage$2", f = "ChatExportRenderer.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8}, l = {515, 518, 542, 544, 553, 555, 556, 563, 568}, m = "invokeSuspend", n = {"$this$coroutineScope", "file", "writer", "strip", "encoder", "encoding", "rows", "heightDp", "overBudget", "bitmap", "drawCanvas", "density", "viewWidthPx", "outWidth", "k", "page", "maxRows", "trailingRows", "$this$coroutineScope", "file", "writer", "strip", "encoder", "encoding", "rows", "heightDp", "overBudget", "bitmap", "drawCanvas", "density", "viewWidthPx", "outWidth", "k", "page", "maxRows", "trailingRows", "index$iv", "index", "$this$coroutineScope", "file", "writer", "strip", "encoder", "encoding", "rows", "heightDp", "overBudget", "bitmap", "drawCanvas", "laid", "density", "viewWidthPx", "outWidth", "k", "page", "maxRows", "trailingRows", "index$iv", "index", "outHeight", "y", "n", "$this$coroutineScope", "file", "writer", "strip", "encoder", "encoding", "rows", "heightDp", "overBudget", "bitmap", "drawCanvas", "laid", "density", "viewWidthPx", "outWidth", "k", "page", "maxRows", "trailingRows", "index$iv", "index", "outHeight", "y", "$this$coroutineScope", "file", "writer", "strip", "encoder", "encoding", "rows", "heightDp", "overBudget", "bitmap", "drawCanvas", "density", "viewWidthPx", "outWidth", "k", "page", "maxRows", "trailingRows", "index$iv", "file", "writer", "strip", "encoding", "heightDp", "overBudget", "outWidth", "file", "writer", "strip", "encoding", "heightDp", "overBudget", "outWidth", "file", "writer", "strip", "encoding", "heightDp", "w", "outWidth", "file", "writer", "strip", "t"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "F$0", "I$0", "I$1", "F$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "F$0", "I$0", "I$1", "F$1", "I$2", "I$3", "I$4", "I$5", "I$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$15", "F$0", "I$0", "I$1", "F$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$7", "I$8", "I$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$15", "F$0", "I$0", "I$1", "F$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$7", "I$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "F$0", "I$0", "I$1", "F$1", "I$2", "I$3", "I$4", "I$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3"})
final class ChatExportRenderer$drawImage$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Float, ? extends ChatExportRenderer.Result>>, Object> {
    final /* synthetic */ float $canvasDp;
    final /* synthetic */ long $pageColor;
    final /* synthetic */ List<ChatExportRenderer.Part> $parts;
    final /* synthetic */ Function2<Integer, Integer, Unit> $progress;
    final /* synthetic */ float $scale;
    final /* synthetic */ String $title;
    float F$0;
    float F$1;
    float F$2;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    int I$6;
    int I$7;
    int I$8;
    int I$9;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$14;
    Object L$15;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ ChatExportRenderer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChatExportRenderer$drawImage$2(ChatExportRenderer chatExportRenderer, float f, float f2, long j, String str, List<ChatExportRenderer.Part> list, Function2<? super Integer, ? super Integer, Unit> function2, Continuation<? super ChatExportRenderer$drawImage$2> continuation) {
        super(2, continuation);
        this.this$0 = chatExportRenderer;
        this.$canvasDp = f;
        this.$scale = f2;
        this.$pageColor = j;
        this.$title = str;
        this.$parts = list;
        this.$progress = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ChatExportRenderer$drawImage$2 chatExportRenderer$drawImage$2 = new ChatExportRenderer$drawImage$2(this.this$0, this.$canvasDp, this.$scale, this.$pageColor, this.$title, this.$parts, this.$progress, continuation);
        chatExportRenderer$drawImage$2.L$0 = obj;
        return chatExportRenderer$drawImage$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Float, ? extends ChatExportRenderer.Result>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<Float, ChatExportRenderer.Result>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<Float, ChatExportRenderer.Result>> continuation) {
        return ((ChatExportRenderer$drawImage$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:135:0x09dc  */
    /* JADX WARN: Code duplicated, block: B:165:0x0b97  */
    /* JADX WARN: Code duplicated, block: B:258:0x0a19 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:295:0x0591 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0587 A[Catch: all -> 0x0d8c, TRY_LEAVE, TryCatch #24 {all -> 0x0d8c, blocks: (B:58:0x0581, B:60:0x0587, B:67:0x05a0), top: B:287:0x0581 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x061d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x061e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0651 A[Catch: all -> 0x0c28, TRY_LEAVE, TryCatch #4 {all -> 0x0c28, blocks: (B:74:0x063f, B:76:0x0651), top: B:250:0x063f }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0666 A[Catch: all -> 0x0c16, TryCatch #32 {all -> 0x0c16, blocks: (B:78:0x065c, B:80:0x0666, B:82:0x0670, B:84:0x0674), top: B:301:0x065c }] */
    /* JADX WARN: Code duplicated, block: B:81:0x066a  */
    /* JADX WARN: Code duplicated, block: B:84:0x0674 A[Catch: all -> 0x0c16, TRY_LEAVE, TryCatch #32 {all -> 0x0c16, blocks: (B:78:0x065c, B:80:0x0666, B:82:0x0670, B:84:0x0674), top: B:301:0x065c }] */
    /* JADX WARN: Failed to apply debug info
    jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 36621. Try increasing type updates limit count.
    	at jadx.core.dex.visitors.typeinference.TypeUpdateInfo.requestUpdate(TypeUpdateInfo.java:61)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:298)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyDebugInfo(TypeUpdate.java:77)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.applyDebugInfo(DebugInfoApplyVisitor.java:137)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.applyDebugInfo(DebugInfoApplyVisitor.java:133)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.searchAndApplyVarDebugInfo(DebugInfoApplyVisitor.java:75)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.lambda$applyDebugInfo$0(DebugInfoApplyVisitor.java:68)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.applyDebugInfo(DebugInfoApplyVisitor.java:68)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.visit(DebugInfoApplyVisitor.java:55)
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0098: MOVE (r4 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY] A[D('writer' kotlin.jvm.internal.Ref$ObjectRef)]), block:B:21:0x0098 */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0099: MOVE (r5 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY] A[D('file' java.io.File)]), block:B:21:0x0098 */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x009c: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY] A[D('$result' java.lang.Object)]), block:B:21:0x0098 */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x009d: MOVE (r3 I:??[OBJECT, ARRAY] A[D('$result' java.lang.Object)]) = (r9 I:??[OBJECT, ARRAY] A[D('strip' kotlin.jvm.internal.Ref$ObjectRef)]), block:B:21:0x0098 */
    /* JADX WARN: Path cross not found for [B:258:0x0a19, B:143:0x0a39], limit reached: 305 */
    /* JADX WARN: Type inference failed for: r10v23, names: [bitmap], types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r10v41 */
    /* JADX WARN: Type inference failed for: r10v52, names: [this], types: [com.openminis.app.ui.chat.share.ChatExportRenderer$drawImage$2] */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v29, names: [bitmap], types: [android.graphics.Bitmap, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v35 */
    /* JADX WARN: Type inference failed for: r11v37, names: [trailingRows], types: [int] */
    /* JADX WARN: Type inference failed for: r11v49 */
    /* JADX WARN: Type inference failed for: r11v50 */
    /* JADX WARN: Type inference failed for: r11v51 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r15v10, names: [outWidth], types: [int] */
    /* JADX WARN: Type inference failed for: r15v12, names: [viewWidthPx], types: [int] */
    /* JADX WARN: Type inference failed for: r15v15, names: [bitmap], types: [android.graphics.Bitmap, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v16, names: [bitmap], types: [android.graphics.Bitmap, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v20, names: [encoding], types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r15v27 */
    /* JADX WARN: Type inference failed for: r19v27, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r22v17 */
    /* JADX WARN: Type inference failed for: r22v32, names: [bitmap], types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r22v34 */
    /* JADX WARN: Type inference failed for: r24v11, names: [bitmap, density], types: [android.graphics.Bitmap, float, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12, names: [bitmap, it], types: [T, android.graphics.Bitmap, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r32v3 */
    /* JADX WARN: Type inference failed for: r32v30, names: [bitmap], types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r32v35, names: [page], types: [int] */
    /* JADX WARN: Type inference failed for: r32v36 */
    /* JADX WARN: Type inference failed for: r3v12, types: [T, com.openminis.app.ui.chat.share.ChatSharePngWriter] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:157:0x0af1 -> B:158:0x0b21). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:165:0x0b97 -> B:166:0x0bf7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r57) {
        /*
            Method dump skipped, instruction units count: 3662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.share.ChatExportRenderer$drawImage$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Type inference failed for: r11v5, types: [T, kotlinx.coroutines.Job] */
    public static final Object invokeSuspend$emit(Ref.ObjectRef<Job> objectRef, Ref.ObjectRef<ChatSharePngWriter> objectRef2, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, Ref.IntRef intRef, int[] iArr, int i, Continuation<? super Unit> continuation) {
        ChatExportRenderer$drawImage$2$emit$1 chatExportRenderer$drawImage$2$emit$1;
        Ref.ObjectRef<Job> objectRef3;
        CoroutineScope $this$coroutineScope;
        int count;
        Ref.IntRef rows;
        Ref.ObjectRef<ChatSharePngWriter> objectRef4;
        CoroutineDispatcher encoder;
        int[] pixels;
        int count2;
        int[] pixels2;
        if (continuation instanceof ChatExportRenderer$drawImage$2$emit$1) {
            chatExportRenderer$drawImage$2$emit$1 = (ChatExportRenderer$drawImage$2$emit$1) continuation;
            if ((chatExportRenderer$drawImage$2$emit$1.label & Integer.MIN_VALUE) != 0) {
                chatExportRenderer$drawImage$2$emit$1.label -= Integer.MIN_VALUE;
            } else {
                chatExportRenderer$drawImage$2$emit$1 = new ChatExportRenderer$drawImage$2$emit$1(continuation);
            }
        } else {
            chatExportRenderer$drawImage$2$emit$1 = new ChatExportRenderer$drawImage$2$emit$1(continuation);
        }
        Object $result = chatExportRenderer$drawImage$2$emit$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (chatExportRenderer$drawImage$2$emit$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                objectRef3 = objectRef;
                $this$coroutineScope = coroutineScope;
                count = i;
                rows = intRef;
                objectRef4 = objectRef2;
                encoder = coroutineDispatcher;
                pixels = iArr;
                Job previous = objectRef3.element;
                if (previous != null) {
                    chatExportRenderer$drawImage$2$emit$1.L$0 = objectRef3;
                    chatExportRenderer$drawImage$2$emit$1.L$1 = objectRef4;
                    chatExportRenderer$drawImage$2$emit$1.L$2 = $this$coroutineScope;
                    chatExportRenderer$drawImage$2$emit$1.L$3 = encoder;
                    chatExportRenderer$drawImage$2$emit$1.L$4 = rows;
                    chatExportRenderer$drawImage$2$emit$1.L$5 = pixels;
                    chatExportRenderer$drawImage$2$emit$1.I$0 = count;
                    chatExportRenderer$drawImage$2$emit$1.label = 1;
                    if (previous.join(chatExportRenderer$drawImage$2$emit$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    count2 = count;
                    pixels2 = pixels;
                    pixels = pixels2;
                    count = count2;
                }
                ChatSharePngWriter chatSharePngWriter = objectRef4.element;
                Intrinsics.checkNotNull(chatSharePngWriter);
                ChatSharePngWriter w = chatSharePngWriter;
                objectRef3.element = BuildersKt__Builders_commonKt.launch$default($this$coroutineScope, encoder, null, new ChatExportRenderer$drawImage$2$emit$2(w, pixels, count, null), 2, null);
                rows.element += count;
                return Unit.INSTANCE;
            case 1:
                count2 = chatExportRenderer$drawImage$2$emit$1.I$0;
                pixels2 = (int[]) chatExportRenderer$drawImage$2$emit$1.L$5;
                rows = (Ref.IntRef) chatExportRenderer$drawImage$2$emit$1.L$4;
                encoder = (CoroutineDispatcher) chatExportRenderer$drawImage$2$emit$1.L$3;
                $this$coroutineScope = (CoroutineScope) chatExportRenderer$drawImage$2$emit$1.L$2;
                objectRef4 = (Ref.ObjectRef) chatExportRenderer$drawImage$2$emit$1.L$1;
                objectRef3 = (Ref.ObjectRef) chatExportRenderer$drawImage$2$emit$1.L$0;
                ResultKt.throwOnFailure($result);
                pixels = pixels2;
                count = count2;
                ChatSharePngWriter chatSharePngWriter2 = objectRef4.element;
                Intrinsics.checkNotNull(chatSharePngWriter2);
                ChatSharePngWriter w2 = chatSharePngWriter2;
                objectRef3.element = BuildersKt__Builders_commonKt.launch$default($this$coroutineScope, encoder, null, new ChatExportRenderer$drawImage$2$emit$2(w2, pixels, count, null), 2, null);
                rows.element += count;
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x0087  */
    /* JADX WARN: Code duplicated, block: B:21:0x0094 A[LOOP:0: B:20:0x0092->B:21:0x0094, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x00c4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00c2 -> B:25:0x00c5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object invokeSuspend$blank(kotlin.jvm.internal.Ref.FloatRef r17, kotlin.jvm.internal.Ref.BooleanRef r18, float r19, int r20, int r21, kotlin.jvm.internal.Ref.ObjectRef<kotlinx.coroutines.Job> r22, kotlin.jvm.internal.Ref.ObjectRef<com.openminis.app.ui.chat.share.ChatSharePngWriter> r23, kotlinx.coroutines.CoroutineScope r24, kotlinx.coroutines.CoroutineDispatcher r25, kotlin.jvm.internal.Ref.IntRef r26, float r27, kotlin.coroutines.Continuation<? super kotlin.Unit> r28) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.share.ChatExportRenderer$drawImage$2.invokeSuspend$blank(kotlin.jvm.internal.Ref$FloatRef, kotlin.jvm.internal.Ref$BooleanRef, float, int, int, kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.internal.Ref$ObjectRef, kotlinx.coroutines.CoroutineScope, kotlinx.coroutines.CoroutineDispatcher, kotlin.jvm.internal.Ref$IntRef, float, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.share.ChatExportRenderer$drawImage$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: ChatExportRenderer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.share.ChatExportRenderer$drawImage$2$2", f = "ChatExportRenderer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ File $file;
        final /* synthetic */ ChatSharePngWriter $w;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ChatSharePngWriter chatSharePngWriter, File file, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$w = chatSharePngWriter;
            this.$file = file;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$w, this.$file, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.$w.finish(this.$file);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.share.ChatExportRenderer$drawImage$2$3, reason: invalid class name */
    /* JADX INFO: compiled from: ChatExportRenderer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.share.ChatExportRenderer$drawImage$2$3", f = "ChatExportRenderer.kt", i = {}, l = {568}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<Job> $encoding;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(Ref.ObjectRef<Job> objectRef, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$encoding = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$encoding, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Job job = this.$encoding.element;
                    if (job == null) {
                        return null;
                    }
                    this.label = 1;
                    if (JobKt.cancelAndJoin(job, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }
}
