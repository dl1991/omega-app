package com.openminis.app.ui.chat;

import com.openminis.app.agent.jobs.AgentCallback;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.diagnostics.PerfLongCtx;
import com.openminis.app.scheduled.ScheduledTaskMarker;
import com.openminis.app.scheduled.ScriptedToolTurn;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: ChatFlatItems.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\u001a\u001c\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\u0001H\u0000\u001a\u0016\u0010\u0005\u001a\u00020\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\u0001H\u0000\u001a\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0002\u001a\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0002H\u0002\u001a0\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\u00012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0000\u001a0\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\u00012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0000\u001a\f\u0010\u0011\u001a\u00020\u0006*\u00020\u0004H\u0000\u001aR\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\u00012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00182\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0018H\u0000\u001a\"\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00160\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\u0001H\u0000¨\u0006\u001c"}, d2 = {"floatingToolBarBlocks", "", "Lcom/openminis/app/ui/chat/AssistantBlock;", "messages", "Lcom/openminis/app/ui/chat/ChatMessage;", "hasFloatingToolBarBlocks", "", "feedsFloatingToolBar", "m", "isFloatingToolBarBlock", "b", "mergeStreamingOverlay", "streaming", "", "", "Lcom/openminis/app/ui/chat/StreamingDelta;", "streamingOverlaySubset", "rendersAsUserBubble", "buildFlatChatItems", "Lcom/openminis/app/ui/chat/FlatChatItem;", "sessionId", "fromIndex", "", "seedKeys", "", "liveMessageIds", "omegaReplySegments", "items", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChatFlatItemsKt {
    public static final List<AssistantBlock> floatingToolBarBlocks(List<ChatMessage> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        List<ChatMessage> $this$filter$iv = messages;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ChatMessage p0 = (ChatMessage) element$iv$iv;
            if (feedsFloatingToolBar(p0)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable<ChatMessage> $this$flatMap$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (ChatMessage it : $this$flatMap$iv) {
            Iterable list$iv$iv = it.getToolBlocks();
            CollectionsKt.addAll(destination$iv$iv2, list$iv$iv);
        }
        Iterable $this$filter$iv2 = (List) destination$iv$iv2;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            AssistantBlock p1 = (AssistantBlock) element$iv$iv2;
            if (isFloatingToolBarBlock(p1)) {
                destination$iv$iv3.add(element$iv$iv2);
            }
        }
        return (List) destination$iv$iv3;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0066  */
    public static final boolean hasFloatingToolBarBlocks(List<ChatMessage> messages) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(messages, "messages");
        List<ChatMessage> $this$any$iv = messages;
        if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            ChatMessage it = (ChatMessage) element$iv;
            if (feedsFloatingToolBar(it)) {
                Iterable $this$any$iv2 = it.getToolBlocks();
                if (!($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
                    Iterator it2 = $this$any$iv2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z2 = false;
                            break;
                        }
                        Object element$iv2 = it2.next();
                        AssistantBlock p0 = (AssistantBlock) element$iv2;
                        if (isFloatingToolBarBlock(p0)) {
                            z2 = true;
                            break;
                        }
                    }
                } else {
                    z2 = false;
                }
                if (z2) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    private static final boolean feedsFloatingToolBar(ChatMessage m) {
        return Intrinsics.areEqual(m.getRole(), "assistant") && !m.isCompactedHistory();
    }

    private static final boolean isFloatingToolBarBlock(AssistantBlock b) {
        return (b.getToolStatus() == null || Intrinsics.areEqual(b.getKind(), "thinking") || Intrinsics.areEqual(b.getKind(), "info")) ? false : true;
    }

    public static final List<ChatMessage> mergeStreamingOverlay(List<ChatMessage> messages, Map<String, StreamingDelta> streaming) {
        ChatMessage chatMessageCopy;
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(streaming, "streaming");
        if (streaming.isEmpty()) {
            return messages;
        }
        List<ChatMessage> $this$map$iv = messages;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ChatMessage m = (ChatMessage) item$iv$iv;
            StreamingDelta delta = streaming.get(m.getId());
            if (delta == null) {
                chatMessageCopy = m;
            } else {
                chatMessageCopy = m.copy((122879 & 1) != 0 ? m.id : null, (122879 & 2) != 0 ? m.role : null, (122879 & 4) != 0 ? m.content : delta.getContent(), (122879 & 8) != 0 ? m.isStreaming : true, (122879 & 16) != 0 ? m.isAwaitingModelResponse : delta.isAwaitingModelResponse(), (122879 & 32) != 0 ? m.imageUris : null, (122879 & 64) != 0 ? m.attachmentNames : null, (122879 & 128) != 0 ? m.attachmentUris : null, (122879 & 256) != 0 ? m.toolBlocks : delta.getToolBlocks(), (122879 & 512) != 0 ? m.thinkingLevel : null, (122879 & 1024) != 0 ? m.error : null, (122879 & 2048) != 0 ? m.isQueued : false, (122879 & 4096) != 0 ? m.queuedPromptId : null, (122879 & 8192) != 0 ? m.isCompactedHistory : false, (122879 & 16384) != 0 ? m.sourceDbIds : null, (122879 & 32768) != 0 ? m.tokenUsage : null, (122879 & 65536) != 0 ? m.completedAt : null);
            }
            destination$iv$iv.add(chatMessageCopy);
        }
        return (List) destination$iv$iv;
    }

    public static final List<ChatMessage> streamingOverlaySubset(List<ChatMessage> messages, Map<String, StreamingDelta> streaming) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(streaming, "streaming");
        if (streaming.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        ArrayList out = new ArrayList(streaming.size());
        for (ChatMessage m : messages) {
            StreamingDelta delta = streaming.get(m.getId());
            if (delta != null) {
                out.add(m.copy((122879 & 1) != 0 ? m.id : null, (122879 & 2) != 0 ? m.role : null, (122879 & 4) != 0 ? m.content : delta.getContent(), (122879 & 8) != 0 ? m.isStreaming : true, (122879 & 16) != 0 ? m.isAwaitingModelResponse : delta.isAwaitingModelResponse(), (122879 & 32) != 0 ? m.imageUris : null, (122879 & 64) != 0 ? m.attachmentNames : null, (122879 & 128) != 0 ? m.attachmentUris : null, (122879 & 256) != 0 ? m.toolBlocks : delta.getToolBlocks(), (122879 & 512) != 0 ? m.thinkingLevel : null, (122879 & 1024) != 0 ? m.error : null, (122879 & 2048) != 0 ? m.isQueued : false, (122879 & 4096) != 0 ? m.queuedPromptId : null, (122879 & 8192) != 0 ? m.isCompactedHistory : false, (122879 & 16384) != 0 ? m.sourceDbIds : null, (122879 & 32768) != 0 ? m.tokenUsage : null, (122879 & 65536) != 0 ? m.completedAt : null));
            }
        }
        return out;
    }

    public static final boolean rendersAsUserBubble(ChatMessage $this$rendersAsUserBubble) {
        Intrinsics.checkNotNullParameter($this$rendersAsUserBubble, "<this>");
        return Intrinsics.areEqual($this$rendersAsUserBubble.getRole(), "user") && ScheduledTaskMarker.INSTANCE.parse($this$rendersAsUserBubble.getContent()) == null && !AgentCallback.INSTANCE.isCallbackText($this$rendersAsUserBubble.getContent());
    }

    public static /* synthetic */ List buildFlatChatItems$default(List list, String str, int i, Set set, Set set2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        if ((i2 & 8) != 0) {
            set = SetsKt.emptySet();
        }
        if ((i2 & 16) != 0) {
            set2 = SetsKt.emptySet();
        }
        return buildFlatChatItems(list, str, i, set, set2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:104:0x02ce A[LOOP:5: B:99:0x02ad->B:104:0x02ce, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:108:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:109:0x02da  */
    /* JADX WARN: Code duplicated, block: B:112:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:113:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:124:0x0314  */
    /* JADX WARN: Code duplicated, block: B:128:0x031f  */
    /* JADX WARN: Code duplicated, block: B:129:0x0324  */
    /* JADX WARN: Code duplicated, block: B:133:0x0337  */
    /* JADX WARN: Code duplicated, block: B:135:0x034d  */
    /* JADX WARN: Code duplicated, block: B:137:0x0357  */
    /* JADX WARN: Code duplicated, block: B:138:0x0359  */
    /* JADX WARN: Code duplicated, block: B:142:0x035f A[LOOP:6: B:131:0x0331->B:142:0x035f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:146:0x036e  */
    /* JADX WARN: Code duplicated, block: B:147:0x0373  */
    /* JADX WARN: Code duplicated, block: B:151:0x0390  */
    /* JADX WARN: Code duplicated, block: B:153:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:173:0x042a  */
    /* JADX WARN: Code duplicated, block: B:175:0x0432  */
    /* JADX WARN: Code duplicated, block: B:178:0x0449  */
    /* JADX WARN: Code duplicated, block: B:179:0x0459  */
    /* JADX WARN: Code duplicated, block: B:182:0x0460  */
    /* JADX WARN: Code duplicated, block: B:183:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:185:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:186:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:188:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:189:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:191:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:193:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:194:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:197:0x04d6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:199:0x04db  */
    /* JADX WARN: Code duplicated, block: B:202:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:204:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:206:0x0507  */
    /* JADX WARN: Code duplicated, block: B:207:0x050a  */
    /* JADX WARN: Code duplicated, block: B:209:0x052b  */
    /* JADX WARN: Code duplicated, block: B:210:0x052e  */
    /* JADX WARN: Code duplicated, block: B:213:0x0542  */
    /* JADX WARN: Code duplicated, block: B:216:0x0553  */
    /* JADX WARN: Code duplicated, block: B:217:0x0555  */
    /* JADX WARN: Code duplicated, block: B:220:0x055e  */
    /* JADX WARN: Code duplicated, block: B:221:0x0566  */
    /* JADX WARN: Code duplicated, block: B:224:0x0578  */
    /* JADX WARN: Code duplicated, block: B:226:0x0589  */
    /* JADX WARN: Code duplicated, block: B:229:0x0592  */
    /* JADX WARN: Code duplicated, block: B:232:0x059a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:234:0x059f  */
    /* JADX WARN: Code duplicated, block: B:237:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:238:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:240:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:243:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:245:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:248:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:249:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:252:0x0600 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:254:0x0605  */
    /* JADX WARN: Code duplicated, block: B:257:0x060d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:259:0x0612  */
    /* JADX WARN: Code duplicated, block: B:262:0x0617  */
    /* JADX WARN: Code duplicated, block: B:263:0x061a  */
    /* JADX WARN: Code duplicated, block: B:267:0x0640  */
    /* JADX WARN: Code duplicated, block: B:269:0x0653  */
    /* JADX WARN: Code duplicated, block: B:272:0x0668  */
    /* JADX WARN: Code duplicated, block: B:273:0x0683 A[PHI: r1 r2 r27 r45 r48
      0x0683: PHI (r1v45 'lastTextIdx' int) = (r1v28 'lastTextIdx' int), (r1v43 'lastTextIdx' int), (r1v54 'lastTextIdx' int) binds: [B:270:0x0665, B:185:0x04a8, B:178:0x0449] A[DONT_GENERATE, DONT_INLINE]
      0x0683: PHI (r2v20 'finalTextIdx' int) = (r2v8 'finalTextIdx' int), (r2v16 'finalTextIdx' int), (r2v21 'finalTextIdx' int) binds: [B:270:0x0665, B:185:0x04a8, B:178:0x0449] A[DONT_GENERATE, DONT_INLINE]
      0x0683: PHI (r27v16 java.util.Iterator) = (r27v3 java.util.Iterator), (r27v12 java.util.Iterator), (r27v17 java.util.Iterator) binds: [B:270:0x0665, B:185:0x04a8, B:178:0x0449] A[DONT_GENERATE, DONT_INLINE]
      0x0683: PHI (r45v13 'lastThinkingId' java.lang.String) = 
      (r45v3 'lastThinkingId' java.lang.String)
      (r45v9 'lastThinkingId' java.lang.String)
      (r45v14 'lastThinkingId' java.lang.String)
     binds: [B:270:0x0665, B:185:0x04a8, B:178:0x0449] A[DONT_GENERATE, DONT_INLINE]
      0x0683: PHI (r48v10 'lastBlockId' java.lang.String) = (r48v1 'lastBlockId' java.lang.String), (r48v7 'lastBlockId' java.lang.String), (r48v11 'lastBlockId' java.lang.String) binds: [B:270:0x0665, B:185:0x04a8, B:178:0x0449] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:275:0x0687  */
    /* JADX WARN: Code duplicated, block: B:277:0x06a2  */
    /* JADX WARN: Code duplicated, block: B:279:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:280:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:282:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:283:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:286:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:292:0x0701  */
    /* JADX WARN: Code duplicated, block: B:293:0x0703  */
    /* JADX WARN: Code duplicated, block: B:295:0x0706  */
    /* JADX WARN: Code duplicated, block: B:297:0x070e  */
    /* JADX WARN: Code duplicated, block: B:300:0x0719  */
    /* JADX WARN: Code duplicated, block: B:303:0x0723  */
    /* JADX WARN: Code duplicated, block: B:306:0x0739  */
    /* JADX WARN: Code duplicated, block: B:309:0x0740  */
    /* JADX WARN: Code duplicated, block: B:313:0x074d  */
    /* JADX WARN: Code duplicated, block: B:316:0x0754  */
    /* JADX WARN: Code duplicated, block: B:320:0x0764  */
    /* JADX WARN: Code duplicated, block: B:322:0x076a  */
    /* JADX WARN: Code duplicated, block: B:323:0x076c A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:327:0x0772 A[LOOP:12: B:301:0x071d->B:327:0x0772, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:331:0x0778  */
    /* JADX WARN: Code duplicated, block: B:332:0x077a  */
    /* JADX WARN: Code duplicated, block: B:335:0x0781 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:340:0x079d  */
    /* JADX WARN: Code duplicated, block: B:342:0x07a9  */
    /* JADX WARN: Code duplicated, block: B:343:0x07ab  */
    /* JADX WARN: Code duplicated, block: B:345:0x07ae  */
    /* JADX WARN: Code duplicated, block: B:348:0x07d6  */
    /* JADX WARN: Code duplicated, block: B:351:0x07f4  */
    /* JADX WARN: Code duplicated, block: B:353:0x07fb  */
    /* JADX WARN: Code duplicated, block: B:362:0x0816 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:371:0x0255 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:373:0x024e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:374:0x0288 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:375:0x028b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:376:0x02d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:377:0x02c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:378:0x0364 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:379:0x036a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:380:0x0412 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:381:0x0406 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:400:0x0770 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:401:0x0774 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x015c  */
    /* JADX WARN: Code duplicated, block: B:69:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:70:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:78:0x0235  */
    /* JADX WARN: Code duplicated, block: B:80:0x024b  */
    /* JADX WARN: Code duplicated, block: B:85:0x026f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0285 A[LOOP:4: B:83:0x0267->B:88:0x0285, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:92:0x028f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0294  */
    /* JADX WARN: Code duplicated, block: B:96:0x029d  */
    /* JADX WARN: Code duplicated, block: B:97:0x02a2  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final List<FlatChatItem> buildFlatChatItems(List<ChatMessage> list, String sessionId, int fromIndex, Set<String> seedKeys, Set<String> liveMessageIds) {
        Object element$iv;
        ChatMessage prevNonSystem;
        String role;
        boolean isResumeContinuation;
        List<AssistantBlock> $this$filter$iv;
        Collection destination$iv$iv;
        Iterator it;
        ChatMessage prevNonSystem2;
        List toolPillBlocks;
        List<AssistantBlock> list2;
        ListIterator<AssistantBlock> listIterator;
        Object element$iv2;
        AssistantBlock assistantBlock;
        String lastThinkingId;
        AssistantBlock assistantBlock2;
        String lastBlockId;
        ListIterator<AssistantBlock> listIterator2;
        int i;
        int lastTextIdx;
        boolean hasAnyTextBlock;
        AssistantBlock it2;
        UsageTapBand usageTapBand;
        String kind;
        int idx;
        boolean z;
        int finalTextIdx;
        List<AssistantBlock> list3;
        int $i$f$lastOrNull;
        ListIterator<AssistantBlock> listIterator3;
        Object element$iv3;
        AssistantBlock assistantBlock3;
        String lastCancelledToolId;
        int[] toolRunCount;
        String[] toolRunFirst;
        boolean hasAnyTextBlock2;
        int i2;
        int finalTextIdx2;
        int lastTextIdx2;
        List<AssistantBlock> $this$forEachIndexed$iv;
        int $i$f$forEachIndexed;
        int index$iv;
        Iterator it3;
        boolean z2;
        boolean hasVisibleContent;
        String it4;
        ChatTokenUsage u;
        boolean z3;
        List<AssistantBlock> $this$any$iv;
        Iterator it5;
        boolean z4;
        AssistantBlock it6;
        String kind2;
        boolean zIsEnabled;
        ThinkingLevel thinkingLevel;
        AssistantBlock block;
        String kind3;
        String lastBlockId2;
        Iterator it7;
        String lastThinkingId2;
        int lastTextIdx3;
        int lastTextIdx4;
        String lastCancelledToolId2;
        boolean z5;
        int lastTextIdx5;
        boolean isLastText;
        boolean z6;
        boolean blockIsStreaming;
        List<String> listSplitMarkdownIntoBlockTexts;
        int lastTextIdx6;
        boolean z7;
        List<String> $this$forEachIndexed$iv2;
        int index$iv2;
        int fragIdx;
        boolean isLastFragOfText;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        String str;
        int lastTextIdx7;
        boolean z15;
        AssistantBlock b;
        int finalTextIdx3;
        int lastTextIdx8;
        AssistantBlock it8;
        List<AssistantBlock> list4;
        int $i$f$lastOrNull2;
        boolean z16;
        String content;
        List<AssistantBlock> list5;
        Object element$iv$iv;
        ChatMessage it9;
        boolean z17;
        final List<ChatMessage> messages = list;
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(seedKeys, "seedKeys");
        Intrinsics.checkNotNullParameter(liveMessageIds, "liveMessageIds");
        List out = new ArrayList();
        LinkedHashSet usedKeys = seedKeys.isEmpty() ? new LinkedHashSet() : CollectionsKt.toMutableSet(seedKeys);
        int idx2 = fromIndex;
        int size = list.size();
        while (idx2 < size) {
            ChatMessage message = messages.get(idx2);
            if (sessionId != 0 && idx2 > 0 && idx2 % 100 == 0) {
                PerfLongCtx.INSTANCE.step(sessionId, "buildFlatChatItems.progress", "msgIdx=" + idx2 + " of=" + list.size() + " rowsSoFar=" + out.size());
            }
            if (Intrinsics.areEqual(message.getRole(), "user")) {
                ScheduledTaskMarker sched = ScheduledTaskMarker.INSTANCE.parse(message.getContent());
                if (sched != null) {
                    out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.ScheduledTaskCardItem(message, sched)));
                    idx = idx2;
                    i = size;
                } else {
                    AgentCallback callback = AgentCallback.INSTANCE.isCallbackText(message.getContent()) ? AgentCallback.INSTANCE.parse(message.getContent()) : null;
                    if (callback != null) {
                        out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AgentCallbackCard(message, callback)));
                        idx = idx2;
                        i = size;
                    } else {
                        boolean prevIsUser = idx2 > 0 && Intrinsics.areEqual(messages.get(idx2 + (-1)).getRole(), "user");
                        out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.UserBubble(message, prevIsUser)));
                        idx = idx2;
                        i = size;
                    }
                }
            } else {
                boolean isSystem = Intrinsics.areEqual(message.getRole(), "system");
                Iterable $this$filter$iv2 = message.getToolBlocks();
                Collection destination$iv$iv2 = new ArrayList();
                for (Object element$iv$iv2 : $this$filter$iv2) {
                    AssistantBlock it10 = (AssistantBlock) element$iv$iv2;
                    if (!Intrinsics.areEqual(it10.getKind(), "text")) {
                        z17 = false;
                    } else if (it10.getContent().length() > 0) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    if (z17) {
                        destination$iv$iv2.add(element$iv$iv2);
                    }
                }
                String parts = CollectionsKt.joinToString$default((List) destination$iv$iv2, "\n\n", null, null, 0, null, new Function1() { // from class: com.openminis.app.ui.chat.ChatFlatItemsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatFlatItemsKt.buildFlatChatItems$lambda$7$lambda$6((AssistantBlock) obj);
                    }
                }, 30, null);
                String joinedMarkdown = parts.length() > 0 ? parts : message.getContent();
                Sequence $this$firstOrNull$iv = SequencesKt.map(CollectionsKt.asSequence(RangesKt.downTo(idx2 - 1, 0)), new Function1() { // from class: com.openminis.app.ui.chat.ChatFlatItemsKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatFlatItemsKt.buildFlatChatItems$lambda$8(messages, ((Integer) obj).intValue());
                    }
                });
                Iterator it11 = $this$firstOrNull$iv.iterator();
                do {
                    if (it11.hasNext()) {
                        element$iv = it11.next();
                        it9 = (ChatMessage) element$iv;
                    } else {
                        element$iv = null;
                    }
                    prevNonSystem = (ChatMessage) element$iv;
                    if (prevNonSystem != null) {
                        role = prevNonSystem.getRole();
                    } else {
                        role = null;
                    }
                    isResumeContinuation = Intrinsics.areEqual(role, "assistant");
                    if (!isSystem && !isResumeContinuation) {
                        out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantHeader(message.getId())));
                    }
                    $this$filter$iv = message.getToolBlocks();
                    destination$iv$iv = new ArrayList();
                    it = $this$filter$iv.iterator();
                    while (true) {
                        prevNonSystem2 = prevNonSystem;
                        if (it.hasNext()) {
                            toolPillBlocks = (List) destination$iv$iv;
                            list2 = $this$filter$iv;
                            listIterator = list2.listIterator(list2.size());
                            while (true) {
                                if (listIterator.hasPrevious()) {
                                    element$iv2 = listIterator.previous();
                                    list5 = list2;
                                    if (Intrinsics.areEqual(((AssistantBlock) element$iv2).getKind(), "thinking")) {
                                        list2 = list5;
                                    }
                                } else {
                                    element$iv2 = null;
                                }
                            }
                            assistantBlock = (AssistantBlock) element$iv2;
                            if (assistantBlock != null) {
                                lastThinkingId = assistantBlock.getId();
                            } else {
                                lastThinkingId = null;
                            }
                            assistantBlock2 = (AssistantBlock) CollectionsKt.lastOrNull((List) $this$filter$iv);
                            if (assistantBlock2 != null) {
                                lastBlockId = assistantBlock2.getId();
                            } else {
                                lastBlockId = null;
                            }
                            listIterator2 = $this$filter$iv.listIterator($this$filter$iv.size());
                            while (true) {
                                if (listIterator2.hasPrevious()) {
                                    i = size;
                                    if (Intrinsics.areEqual(listIterator2.previous().getKind(), "text")) {
                                        size = i;
                                    } else {
                                        lastTextIdx = listIterator2.nextIndex();
                                    }
                                } else {
                                    i = size;
                                    lastTextIdx = -1;
                                }
                            }
                            if (lastTextIdx >= 0) {
                                hasAnyTextBlock = true;
                            } else {
                                hasAnyTextBlock = false;
                            }
                            it2 = (AssistantBlock) CollectionsKt.lastOrNull((List) $this$filter$iv);
                            usageTapBand = UsageTapBand.INSTANCE;
                            if (it2 != null) {
                                kind = it2.getKind();
                            } else {
                                kind = null;
                            }
                            if (it2 != null || (content = it2.getContent()) == null) {
                                idx = idx2;
                            } else {
                                idx = idx2;
                                z = content.length() > 0;
                                if (usageTapBand.endsWithText(kind, z)) {
                                    finalTextIdx = CollectionsKt.getLastIndex($this$filter$iv);
                                } else {
                                    finalTextIdx = -1;
                                }
                                list3 = $this$filter$iv;
                                $i$f$lastOrNull = 0;
                                listIterator3 = list3.listIterator(list3.size());
                                while (true) {
                                    if (listIterator3.hasPrevious()) {
                                        element$iv3 = listIterator3.previous();
                                        it8 = (AssistantBlock) element$iv3;
                                        list4 = list3;
                                        if (Intrinsics.areEqual(it8.getKind(), ScriptedToolTurn.STOP_REASON)) {
                                            $i$f$lastOrNull2 = $i$f$lastOrNull;
                                            z16 = it8.getToolStatus() == ToolBlockStatus.CANCELLED;
                                            if (z16) {
                                                list3 = list4;
                                                $i$f$lastOrNull = $i$f$lastOrNull2;
                                            }
                                        } else {
                                            $i$f$lastOrNull2 = $i$f$lastOrNull;
                                        }
                                        if (z16) {
                                            list3 = list4;
                                            $i$f$lastOrNull = $i$f$lastOrNull2;
                                        }
                                    } else {
                                        element$iv3 = null;
                                    }
                                }
                                assistantBlock3 = (AssistantBlock) element$iv3;
                                if (assistantBlock3 != null) {
                                    lastCancelledToolId = assistantBlock3.getId();
                                } else {
                                    lastCancelledToolId = null;
                                }
                                toolRunCount = new int[$this$filter$iv.size()];
                                toolRunFirst = new String[$this$filter$iv.size()];
                                hasAnyTextBlock2 = hasAnyTextBlock;
                                i2 = 0;
                                while (true) {
                                    lastCancelledToolId = lastCancelledToolId;
                                    if (i2 < $this$filter$iv.size()) {
                                        b = $this$filter$iv.get(i2);
                                        if (Intrinsics.areEqual(b.getKind(), ScriptedToolTurn.STOP_REASON) || !ToolRepeatFold.INSTANCE.foldable(b)) {
                                            i2++;
                                            finalTextIdx = finalTextIdx;
                                            lastTextIdx = lastTextIdx;
                                        } else {
                                            int j = i2;
                                            while (true) {
                                                finalTextIdx3 = finalTextIdx;
                                                int finalTextIdx4 = j + 1;
                                                lastTextIdx8 = lastTextIdx;
                                                int lastTextIdx9 = $this$filter$iv.size();
                                                if (finalTextIdx4 < lastTextIdx9 && Intrinsics.areEqual($this$filter$iv.get(j + 1).getKind(), ScriptedToolTurn.STOP_REASON) && ToolRepeatFold.INSTANCE.same(b, $this$filter$iv.get(j + 1))) {
                                                    j++;
                                                    finalTextIdx = finalTextIdx3;
                                                    lastTextIdx = lastTextIdx8;
                                                }
                                            }
                                            toolRunCount[j] = (j - i2) + 1;
                                            toolRunFirst[j] = b.getId();
                                            for (int k = i2; k < j; k++) {
                                                toolRunCount[k] = -1;
                                            }
                                            i2 = j + 1;
                                            finalTextIdx = finalTextIdx3;
                                            lastTextIdx = lastTextIdx8;
                                        }
                                    } else {
                                        finalTextIdx2 = finalTextIdx;
                                        lastTextIdx2 = lastTextIdx;
                                        Unit unit = Unit.INSTANCE;
                                        $this$forEachIndexed$iv = $this$filter$iv;
                                        $i$f$forEachIndexed = 0;
                                        index$iv = 0;
                                        it3 = $this$forEachIndexed$iv.iterator();
                                        while (it3.hasNext()) {
                                            Object item$iv = it3.next();
                                            int index$iv3 = index$iv + 1;
                                            if (index$iv < 0) {
                                                CollectionsKt.throwIndexOverflow();
                                            }
                                            Iterable $this$forEachIndexed$iv3 = $this$forEachIndexed$iv;
                                            block = (AssistantBlock) item$iv;
                                            int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                                            kind3 = block.getKind();
                                            switch (kind3.hashCode()) {
                                                case 3237038:
                                                    lastBlockId2 = lastBlockId;
                                                    it7 = it3;
                                                    finalTextIdx2 = finalTextIdx2;
                                                    int i3 = lastTextIdx2;
                                                    lastThinkingId2 = lastThinkingId;
                                                    lastTextIdx3 = i3;
                                                    if (kind3.equals("info")) {
                                                        out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantInfo(message.getId(), block)));
                                                        Unit unit2 = Unit.INSTANCE;
                                                        lastTextIdx4 = lastTextIdx3;
                                                        lastCancelledToolId2 = lastCancelledToolId;
                                                    } else {
                                                        if (toolRunCount[index$iv] >= 0) {
                                                            String id = message.getId();
                                                            lastCancelledToolId2 = lastCancelledToolId;
                                                            boolean zAreEqual = Intrinsics.areEqual(block.getId(), lastCancelledToolId2);
                                                            int iCoerceAtLeast = RangesKt.coerceAtLeast(toolRunCount[index$iv], 1);
                                                            str = toolRunFirst[index$iv];
                                                            if (str != null) {
                                                                lastTextIdx4 = lastTextIdx3;
                                                                lastTextIdx7 = toolRunCount[index$iv];
                                                                if (lastTextIdx7 > 1) {
                                                                    z15 = true;
                                                                } else {
                                                                    z15 = false;
                                                                }
                                                                String str2 = z15 ? str : null;
                                                                out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantToolUse(id, block, toolPillBlocks, zAreEqual, iCoerceAtLeast, str2)));
                                                            } else {
                                                                lastTextIdx4 = lastTextIdx3;
                                                            }
                                                            out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantToolUse(id, block, toolPillBlocks, zAreEqual, iCoerceAtLeast, str2)));
                                                        } else {
                                                            lastTextIdx4 = lastTextIdx3;
                                                            lastCancelledToolId2 = lastCancelledToolId;
                                                        }
                                                        Unit unit3 = Unit.INSTANCE;
                                                    }
                                                    break;
                                                case 3556653:
                                                    if (kind3.equals("text")) {
                                                        if (block.getContent().length() > 0) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = false;
                                                        }
                                                        if (!z5) {
                                                            lastBlockId2 = lastBlockId;
                                                            it7 = it3;
                                                            finalTextIdx2 = finalTextIdx2;
                                                            lastTextIdx4 = lastTextIdx2;
                                                            lastThinkingId2 = lastThinkingId;
                                                        } else {
                                                            lastTextIdx5 = lastTextIdx2;
                                                            if (index$iv == lastTextIdx5) {
                                                                isLastText = true;
                                                            } else {
                                                                isLastText = false;
                                                            }
                                                            if (message.isStreaming() || !isLastText) {
                                                                z6 = false;
                                                            } else {
                                                                z6 = true;
                                                            }
                                                            blockIsStreaming = z6;
                                                            if (blockIsStreaming) {
                                                                lastThinkingId2 = lastThinkingId;
                                                                lastBlockId2 = lastBlockId;
                                                            } else {
                                                                lastThinkingId2 = lastThinkingId;
                                                                lastBlockId2 = lastBlockId;
                                                                if (block.getContent().length() > 32000) {
                                                                    String id2 = message.getId();
                                                                    String id3 = block.getId();
                                                                    String content2 = block.getContent();
                                                                    finalTextIdx2 = finalTextIdx2;
                                                                    if (index$iv == finalTextIdx2) {
                                                                        z14 = true;
                                                                    } else {
                                                                        z14 = false;
                                                                    }
                                                                    out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantMarkdownBlock(id2, id3, content2, 0, isLastText, false, joinedMarkdown, z14)));
                                                                    lastTextIdx4 = lastTextIdx5;
                                                                    it7 = it3;
                                                                    lastCancelledToolId2 = lastCancelledToolId;
                                                                    break;
                                                                }
                                                            }
                                                            String lastThinkingId3 = block.getContent();
                                                            listSplitMarkdownIntoBlockTexts = StreamingMarkdownTextKt.splitMarkdownIntoBlockTexts(lastThinkingId3);
                                                            if (message.isStreaming()) {
                                                                lastTextIdx4 = lastTextIdx5;
                                                                it7 = it3;
                                                            } else {
                                                                lastTextIdx4 = lastTextIdx5;
                                                                it7 = it3;
                                                                if (!liveMessageIds.contains(message.getId())) {
                                                                    lastTextIdx6 = 0;
                                                                }
                                                                if (lastTextIdx6 != 0) {
                                                                    z7 = false;
                                                                    $this$forEachIndexed$iv2 = listSplitMarkdownIntoBlockTexts;
                                                                } else {
                                                                    z7 = false;
                                                                    $this$forEachIndexed$iv2 = StreamingMarkdownTextKt.coalesceMarkdownFragments$default(listSplitMarkdownIntoBlockTexts, 0, 2, null);
                                                                }
                                                                if ($this$forEachIndexed$iv2.isEmpty()) {
                                                                    String id4 = message.getId();
                                                                    String id5 = block.getId();
                                                                    String content3 = block.getContent();
                                                                    if (isLastText || !message.isStreaming()) {
                                                                        z11 = z7;
                                                                    } else {
                                                                        z11 = true;
                                                                    }
                                                                    if (message.isStreaming() || !isLastText) {
                                                                        z12 = z7;
                                                                    } else {
                                                                        z12 = true;
                                                                    }
                                                                    if (index$iv == finalTextIdx2) {
                                                                        z13 = true;
                                                                    } else {
                                                                        z13 = z7;
                                                                    }
                                                                    Boolean.valueOf(out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantMarkdownBlock(id4, id5, content3, 0, z11, z12, joinedMarkdown, z13))));
                                                                } else {
                                                                    index$iv2 = 0;
                                                                    for (Object item$iv2 : $this$forEachIndexed$iv2) {
                                                                        int index$iv4 = index$iv2 + 1;
                                                                        if (index$iv2 < 0) {
                                                                            CollectionsKt.throwIndexOverflow();
                                                                        }
                                                                        String raw = (String) item$iv2;
                                                                        List<String> list6 = listSplitMarkdownIntoBlockTexts;
                                                                        fragIdx = index$iv2;
                                                                        if (fragIdx == CollectionsKt.getLastIndex($this$forEachIndexed$iv2)) {
                                                                            isLastFragOfText = true;
                                                                        } else {
                                                                            isLastFragOfText = false;
                                                                        }
                                                                        String id6 = message.getId();
                                                                        String id7 = block.getId();
                                                                        if (isLastText || !isLastFragOfText) {
                                                                            z8 = false;
                                                                        } else {
                                                                            z8 = true;
                                                                        }
                                                                        if (message.isStreaming() || !isLastText) {
                                                                            z9 = false;
                                                                        } else {
                                                                            z9 = true;
                                                                        }
                                                                        if (index$iv == finalTextIdx2) {
                                                                            z10 = true;
                                                                        } else {
                                                                            z10 = false;
                                                                        }
                                                                        out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantMarkdownBlock(id6, id7, raw, fragIdx, z8, z9, joinedMarkdown, z10)));
                                                                        index$iv2 = index$iv4;
                                                                        listSplitMarkdownIntoBlockTexts = list6;
                                                                    }
                                                                    Unit unit4 = Unit.INSTANCE;
                                                                }
                                                            }
                                                            lastTextIdx6 = 1;
                                                            if (lastTextIdx6 != 0) {
                                                                z7 = false;
                                                                $this$forEachIndexed$iv2 = listSplitMarkdownIntoBlockTexts;
                                                            } else {
                                                                z7 = false;
                                                                $this$forEachIndexed$iv2 = StreamingMarkdownTextKt.coalesceMarkdownFragments$default(listSplitMarkdownIntoBlockTexts, 0, 2, null);
                                                            }
                                                            if ($this$forEachIndexed$iv2.isEmpty()) {
                                                                String id8 = message.getId();
                                                                String id9 = block.getId();
                                                                String content4 = block.getContent();
                                                                if (isLastText) {
                                                                    z11 = z7;
                                                                } else {
                                                                    z11 = z7;
                                                                }
                                                                if (message.isStreaming()) {
                                                                    z12 = z7;
                                                                } else {
                                                                    z12 = z7;
                                                                }
                                                                if (index$iv == finalTextIdx2) {
                                                                    z13 = true;
                                                                } else {
                                                                    z13 = z7;
                                                                }
                                                                Boolean.valueOf(out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantMarkdownBlock(id8, id9, content4, 0, z11, z12, joinedMarkdown, z13))));
                                                            } else {
                                                                index$iv2 = 0;
                                                                while (r31.hasNext()) {
                                                                    int index$iv5 = index$iv2 + 1;
                                                                    if (index$iv2 < 0) {
                                                                        CollectionsKt.throwIndexOverflow();
                                                                    }
                                                                    String raw2 = (String) item$iv2;
                                                                    List<String> list7 = listSplitMarkdownIntoBlockTexts;
                                                                    fragIdx = index$iv2;
                                                                    if (fragIdx == CollectionsKt.getLastIndex($this$forEachIndexed$iv2)) {
                                                                        isLastFragOfText = true;
                                                                    } else {
                                                                        isLastFragOfText = false;
                                                                    }
                                                                    String id10 = message.getId();
                                                                    String id11 = block.getId();
                                                                    if (isLastText) {
                                                                        z8 = false;
                                                                    } else {
                                                                        z8 = false;
                                                                    }
                                                                    if (message.isStreaming()) {
                                                                        z9 = false;
                                                                    } else {
                                                                        z9 = false;
                                                                    }
                                                                    if (index$iv == finalTextIdx2) {
                                                                        z10 = true;
                                                                    } else {
                                                                        z10 = false;
                                                                    }
                                                                    out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantMarkdownBlock(id10, id11, raw2, fragIdx, z8, z9, joinedMarkdown, z10)));
                                                                    index$iv2 = index$iv5;
                                                                    listSplitMarkdownIntoBlockTexts = list7;
                                                                }
                                                                Unit unit5 = Unit.INSTANCE;
                                                            }
                                                        }
                                                        Unit unit6 = Unit.INSTANCE;
                                                        lastCancelledToolId2 = lastCancelledToolId;
                                                    } else {
                                                        lastBlockId2 = lastBlockId;
                                                        it7 = it3;
                                                        finalTextIdx2 = finalTextIdx2;
                                                        int i4 = lastTextIdx2;
                                                        lastThinkingId2 = lastThinkingId;
                                                        lastTextIdx3 = i4;
                                                        if (toolRunCount[index$iv] >= 0) {
                                                            String id12 = message.getId();
                                                            lastCancelledToolId2 = lastCancelledToolId;
                                                            boolean zAreEqual2 = Intrinsics.areEqual(block.getId(), lastCancelledToolId2);
                                                            int iCoerceAtLeast2 = RangesKt.coerceAtLeast(toolRunCount[index$iv], 1);
                                                            str = toolRunFirst[index$iv];
                                                            if (str != null) {
                                                                lastTextIdx4 = lastTextIdx3;
                                                                lastTextIdx7 = toolRunCount[index$iv];
                                                                if (lastTextIdx7 > 1) {
                                                                    z15 = true;
                                                                } else {
                                                                    z15 = false;
                                                                }
                                                                if (z15) {
                                                                }
                                                                out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantToolUse(id12, block, toolPillBlocks, zAreEqual2, iCoerceAtLeast2, str2)));
                                                            } else {
                                                                lastTextIdx4 = lastTextIdx3;
                                                            }
                                                            out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantToolUse(id12, block, toolPillBlocks, zAreEqual2, iCoerceAtLeast2, str2)));
                                                        } else {
                                                            lastTextIdx4 = lastTextIdx3;
                                                            lastCancelledToolId2 = lastCancelledToolId;
                                                        }
                                                        Unit unit7 = Unit.INSTANCE;
                                                    }
                                                    break;
                                                case 1224578480:
                                                    if (kind3.equals("thinking")) {
                                                        out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantThinking(message.getId(), block, Intrinsics.areEqual(block.getId(), lastThinkingId), message.isStreaming(), message.getThinkingLevel(), Intrinsics.areEqual(block.getId(), lastBlockId))));
                                                        Unit unit8 = Unit.INSTANCE;
                                                        lastBlockId2 = lastBlockId;
                                                        it7 = it3;
                                                        lastCancelledToolId2 = lastCancelledToolId;
                                                        finalTextIdx2 = finalTextIdx2;
                                                        lastTextIdx4 = lastTextIdx2;
                                                        lastThinkingId2 = lastThinkingId;
                                                    } else {
                                                        lastBlockId2 = lastBlockId;
                                                        it7 = it3;
                                                        finalTextIdx2 = finalTextIdx2;
                                                        int i5 = lastTextIdx2;
                                                        lastThinkingId2 = lastThinkingId;
                                                        lastTextIdx3 = i5;
                                                        if (toolRunCount[index$iv] >= 0) {
                                                            String id13 = message.getId();
                                                            lastCancelledToolId2 = lastCancelledToolId;
                                                            boolean zAreEqual3 = Intrinsics.areEqual(block.getId(), lastCancelledToolId2);
                                                            int iCoerceAtLeast3 = RangesKt.coerceAtLeast(toolRunCount[index$iv], 1);
                                                            str = toolRunFirst[index$iv];
                                                            if (str != null) {
                                                                lastTextIdx4 = lastTextIdx3;
                                                                lastTextIdx7 = toolRunCount[index$iv];
                                                                if (lastTextIdx7 > 1) {
                                                                    z15 = true;
                                                                } else {
                                                                    z15 = false;
                                                                }
                                                                if (z15) {
                                                                }
                                                                out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantToolUse(id13, block, toolPillBlocks, zAreEqual3, iCoerceAtLeast3, str2)));
                                                            } else {
                                                                lastTextIdx4 = lastTextIdx3;
                                                            }
                                                            out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantToolUse(id13, block, toolPillBlocks, zAreEqual3, iCoerceAtLeast3, str2)));
                                                        } else {
                                                            lastTextIdx4 = lastTextIdx3;
                                                            lastCancelledToolId2 = lastCancelledToolId;
                                                        }
                                                        Unit unit9 = Unit.INSTANCE;
                                                    }
                                                    break;
                                                default:
                                                    lastBlockId2 = lastBlockId;
                                                    it7 = it3;
                                                    finalTextIdx2 = finalTextIdx2;
                                                    int i6 = lastTextIdx2;
                                                    lastThinkingId2 = lastThinkingId;
                                                    lastTextIdx3 = i6;
                                                    if (toolRunCount[index$iv] >= 0) {
                                                        String id14 = message.getId();
                                                        lastCancelledToolId2 = lastCancelledToolId;
                                                        boolean zAreEqual4 = Intrinsics.areEqual(block.getId(), lastCancelledToolId2);
                                                        int iCoerceAtLeast4 = RangesKt.coerceAtLeast(toolRunCount[index$iv], 1);
                                                        str = toolRunFirst[index$iv];
                                                        if (str != null) {
                                                            lastTextIdx4 = lastTextIdx3;
                                                            lastTextIdx7 = toolRunCount[index$iv];
                                                            if (lastTextIdx7 > 1) {
                                                                z15 = true;
                                                            } else {
                                                                z15 = false;
                                                            }
                                                            if (z15) {
                                                            }
                                                            out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantToolUse(id14, block, toolPillBlocks, zAreEqual4, iCoerceAtLeast4, str2)));
                                                        } else {
                                                            lastTextIdx4 = lastTextIdx3;
                                                        }
                                                        out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantToolUse(id14, block, toolPillBlocks, zAreEqual4, iCoerceAtLeast4, str2)));
                                                    } else {
                                                        lastTextIdx4 = lastTextIdx3;
                                                        lastCancelledToolId2 = lastCancelledToolId;
                                                    }
                                                    Unit unit10 = Unit.INSTANCE;
                                                    break;
                                            }
                                            finalTextIdx2 = finalTextIdx2;
                                            lastCancelledToolId = lastCancelledToolId2;
                                            index$iv = index$iv3;
                                            $this$forEachIndexed$iv = $this$forEachIndexed$iv3;
                                            it3 = it7;
                                            lastThinkingId = lastThinkingId2;
                                            $i$f$forEachIndexed = $i$f$forEachIndexed2;
                                            lastBlockId = lastBlockId2;
                                            lastTextIdx2 = lastTextIdx4;
                                        }
                                        if (message.getContent().length() > 0) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        if (z2) {
                                            hasVisibleContent = true;
                                        } else {
                                            $this$any$iv = $this$filter$iv;
                                            if (($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                                                it5 = $this$any$iv.iterator();
                                                while (true) {
                                                    if (it5.hasNext()) {
                                                        Object element$iv4 = it5.next();
                                                        it6 = (AssistantBlock) element$iv4;
                                                        kind2 = it6.getKind();
                                                        switch (kind2.hashCode()) {
                                                            case 3237038:
                                                                if (kind2.equals("info")) {
                                                                    zIsEnabled = false;
                                                                }
                                                                break;
                                                            case 3556653:
                                                                zIsEnabled = kind2.equals("text") || it6.getContent().length() > 0;
                                                                break;
                                                            case 1224578480:
                                                                zIsEnabled = (!kind2.equals("thinking") && (thinkingLevel = message.getThinkingLevel()) != null) ? thinkingLevel.isEnabled() : true;
                                                                break;
                                                            default:
                                                                zIsEnabled = true;
                                                                break;
                                                        }
                                                        if (zIsEnabled) {
                                                            z4 = true;
                                                        }
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                            } else {
                                                z4 = false;
                                            }
                                            if (z4) {
                                                hasVisibleContent = true;
                                            } else {
                                                hasVisibleContent = false;
                                            }
                                        }
                                        if (message.isStreaming() && (!hasVisibleContent || message.isAwaitingModelResponse())) {
                                            out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantTyping(message.getId())));
                                        }
                                        if (!hasAnyTextBlock2) {
                                            if (message.getContent().length() > 0) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            if (z3) {
                                                out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantLegacyContent(message.getId(), message.getContent(), message.isStreaming(), null, 8, null)));
                                            }
                                        }
                                        it4 = message.getError();
                                        if (it4 != null) {
                                            Boolean.valueOf(out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantError(message.getId(), it4))));
                                        }
                                        u = message.getTokenUsage();
                                        if (u != null) {
                                            if (!message.isStreaming()) {
                                                out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantUsage(message.getId(), u, message.getCompletedAt())));
                                            }
                                            Unit unit11 = Unit.INSTANCE;
                                            Unit unit12 = Unit.INSTANCE;
                                        }
                                    }
                                }
                            }
                            if (usageTapBand.endsWithText(kind, z)) {
                                finalTextIdx = CollectionsKt.getLastIndex($this$filter$iv);
                            } else {
                                finalTextIdx = -1;
                            }
                            list3 = $this$filter$iv;
                            $i$f$lastOrNull = 0;
                            listIterator3 = list3.listIterator(list3.size());
                            while (true) {
                                if (listIterator3.hasPrevious()) {
                                    element$iv3 = listIterator3.previous();
                                    it8 = (AssistantBlock) element$iv3;
                                    list4 = list3;
                                    if (Intrinsics.areEqual(it8.getKind(), ScriptedToolTurn.STOP_REASON)) {
                                        $i$f$lastOrNull2 = $i$f$lastOrNull;
                                        if (it8.getToolStatus() == ToolBlockStatus.CANCELLED) {
                                        }
                                        if (z16) {
                                            list3 = list4;
                                            $i$f$lastOrNull = $i$f$lastOrNull2;
                                        }
                                    } else {
                                        $i$f$lastOrNull2 = $i$f$lastOrNull;
                                    }
                                    if (z16) {
                                        list3 = list4;
                                        $i$f$lastOrNull = $i$f$lastOrNull2;
                                    }
                                } else {
                                    element$iv3 = null;
                                }
                            }
                            assistantBlock3 = (AssistantBlock) element$iv3;
                            if (assistantBlock3 != null) {
                                lastCancelledToolId = assistantBlock3.getId();
                            } else {
                                lastCancelledToolId = null;
                            }
                            toolRunCount = new int[$this$filter$iv.size()];
                            toolRunFirst = new String[$this$filter$iv.size()];
                            hasAnyTextBlock2 = hasAnyTextBlock;
                            i2 = 0;
                            while (true) {
                                lastCancelledToolId = lastCancelledToolId;
                                if (i2 < $this$filter$iv.size()) {
                                    b = $this$filter$iv.get(i2);
                                    if (Intrinsics.areEqual(b.getKind(), ScriptedToolTurn.STOP_REASON)) {
                                    }
                                    i2++;
                                    finalTextIdx = finalTextIdx;
                                    lastTextIdx = lastTextIdx;
                                } else {
                                    finalTextIdx2 = finalTextIdx;
                                    lastTextIdx2 = lastTextIdx;
                                    Unit unit13 = Unit.INSTANCE;
                                    $this$forEachIndexed$iv = $this$filter$iv;
                                    $i$f$forEachIndexed = 0;
                                    index$iv = 0;
                                    it3 = $this$forEachIndexed$iv.iterator();
                                    while (it3.hasNext()) {
                                        Object item$iv3 = it3.next();
                                        int index$iv6 = index$iv + 1;
                                        if (index$iv < 0) {
                                            CollectionsKt.throwIndexOverflow();
                                        }
                                        Iterable $this$forEachIndexed$iv4 = $this$forEachIndexed$iv;
                                        block = (AssistantBlock) item$iv3;
                                        int $i$f$forEachIndexed3 = $i$f$forEachIndexed;
                                        kind3 = block.getKind();
                                        switch (kind3.hashCode()) {
                                            case 3237038:
                                                lastBlockId2 = lastBlockId;
                                                it7 = it3;
                                                finalTextIdx2 = finalTextIdx2;
                                                int i7 = lastTextIdx2;
                                                lastThinkingId2 = lastThinkingId;
                                                lastTextIdx3 = i7;
                                                if (kind3.equals("info")) {
                                                    out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantInfo(message.getId(), block)));
                                                    Unit unit14 = Unit.INSTANCE;
                                                    lastTextIdx4 = lastTextIdx3;
                                                    lastCancelledToolId2 = lastCancelledToolId;
                                                } else {
                                                    if (toolRunCount[index$iv] >= 0) {
                                                        String id15 = message.getId();
                                                        lastCancelledToolId2 = lastCancelledToolId;
                                                        boolean zAreEqual5 = Intrinsics.areEqual(block.getId(), lastCancelledToolId2);
                                                        int iCoerceAtLeast5 = RangesKt.coerceAtLeast(toolRunCount[index$iv], 1);
                                                        str = toolRunFirst[index$iv];
                                                        if (str != null) {
                                                            lastTextIdx4 = lastTextIdx3;
                                                            lastTextIdx7 = toolRunCount[index$iv];
                                                            if (lastTextIdx7 > 1) {
                                                                z15 = true;
                                                            } else {
                                                                z15 = false;
                                                            }
                                                            if (z15) {
                                                            }
                                                            out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantToolUse(id15, block, toolPillBlocks, zAreEqual5, iCoerceAtLeast5, str2)));
                                                        } else {
                                                            lastTextIdx4 = lastTextIdx3;
                                                        }
                                                        out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantToolUse(id15, block, toolPillBlocks, zAreEqual5, iCoerceAtLeast5, str2)));
                                                    } else {
                                                        lastTextIdx4 = lastTextIdx3;
                                                        lastCancelledToolId2 = lastCancelledToolId;
                                                    }
                                                    Unit unit15 = Unit.INSTANCE;
                                                }
                                                break;
                                            case 3556653:
                                                if (kind3.equals("text")) {
                                                    if (block.getContent().length() > 0) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = false;
                                                    }
                                                    if (!z5) {
                                                        lastBlockId2 = lastBlockId;
                                                        it7 = it3;
                                                        finalTextIdx2 = finalTextIdx2;
                                                        lastTextIdx4 = lastTextIdx2;
                                                        lastThinkingId2 = lastThinkingId;
                                                    } else {
                                                        lastTextIdx5 = lastTextIdx2;
                                                        if (index$iv == lastTextIdx5) {
                                                            isLastText = true;
                                                        } else {
                                                            isLastText = false;
                                                        }
                                                        if (message.isStreaming()) {
                                                            z6 = false;
                                                        } else {
                                                            z6 = false;
                                                        }
                                                        blockIsStreaming = z6;
                                                        if (blockIsStreaming) {
                                                            lastThinkingId2 = lastThinkingId;
                                                            lastBlockId2 = lastBlockId;
                                                        } else {
                                                            lastThinkingId2 = lastThinkingId;
                                                            lastBlockId2 = lastBlockId;
                                                            if (block.getContent().length() > 32000) {
                                                                String id16 = message.getId();
                                                                String id17 = block.getId();
                                                                String content5 = block.getContent();
                                                                finalTextIdx2 = finalTextIdx2;
                                                                if (index$iv == finalTextIdx2) {
                                                                    z14 = true;
                                                                } else {
                                                                    z14 = false;
                                                                }
                                                                out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantMarkdownBlock(id16, id17, content5, 0, isLastText, false, joinedMarkdown, z14)));
                                                                lastTextIdx4 = lastTextIdx5;
                                                                it7 = it3;
                                                                lastCancelledToolId2 = lastCancelledToolId;
                                                                break;
                                                            }
                                                        }
                                                        String lastThinkingId4 = block.getContent();
                                                        listSplitMarkdownIntoBlockTexts = StreamingMarkdownTextKt.splitMarkdownIntoBlockTexts(lastThinkingId4);
                                                        if (message.isStreaming()) {
                                                            lastTextIdx4 = lastTextIdx5;
                                                            it7 = it3;
                                                            if (!liveMessageIds.contains(message.getId())) {
                                                                lastTextIdx6 = 0;
                                                            }
                                                            if (lastTextIdx6 != 0) {
                                                                z7 = false;
                                                                $this$forEachIndexed$iv2 = listSplitMarkdownIntoBlockTexts;
                                                            } else {
                                                                z7 = false;
                                                                $this$forEachIndexed$iv2 = StreamingMarkdownTextKt.coalesceMarkdownFragments$default(listSplitMarkdownIntoBlockTexts, 0, 2, null);
                                                            }
                                                            if ($this$forEachIndexed$iv2.isEmpty()) {
                                                                String id18 = message.getId();
                                                                String id19 = block.getId();
                                                                String content6 = block.getContent();
                                                                if (isLastText) {
                                                                    z11 = z7;
                                                                } else {
                                                                    z11 = z7;
                                                                }
                                                                if (message.isStreaming()) {
                                                                    z12 = z7;
                                                                } else {
                                                                    z12 = z7;
                                                                }
                                                                if (index$iv == finalTextIdx2) {
                                                                    z13 = true;
                                                                } else {
                                                                    z13 = z7;
                                                                }
                                                                Boolean.valueOf(out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantMarkdownBlock(id18, id19, content6, 0, z11, z12, joinedMarkdown, z13))));
                                                            } else {
                                                                index$iv2 = 0;
                                                                while (r31.hasNext()) {
                                                                    int index$iv7 = index$iv2 + 1;
                                                                    if (index$iv2 < 0) {
                                                                        CollectionsKt.throwIndexOverflow();
                                                                    }
                                                                    String raw3 = (String) item$iv2;
                                                                    List<String> list8 = listSplitMarkdownIntoBlockTexts;
                                                                    fragIdx = index$iv2;
                                                                    if (fragIdx == CollectionsKt.getLastIndex($this$forEachIndexed$iv2)) {
                                                                        isLastFragOfText = true;
                                                                    } else {
                                                                        isLastFragOfText = false;
                                                                    }
                                                                    String id110 = message.getId();
                                                                    String id111 = block.getId();
                                                                    if (isLastText) {
                                                                        z8 = false;
                                                                    } else {
                                                                        z8 = false;
                                                                    }
                                                                    if (message.isStreaming()) {
                                                                        z9 = false;
                                                                    } else {
                                                                        z9 = false;
                                                                    }
                                                                    if (index$iv == finalTextIdx2) {
                                                                        z10 = true;
                                                                    } else {
                                                                        z10 = false;
                                                                    }
                                                                    out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantMarkdownBlock(id110, id111, raw3, fragIdx, z8, z9, joinedMarkdown, z10)));
                                                                    index$iv2 = index$iv7;
                                                                    listSplitMarkdownIntoBlockTexts = list8;
                                                                }
                                                                Unit unit16 = Unit.INSTANCE;
                                                            }
                                                        } else {
                                                            lastTextIdx4 = lastTextIdx5;
                                                            it7 = it3;
                                                        }
                                                        lastTextIdx6 = 1;
                                                        if (lastTextIdx6 != 0) {
                                                            z7 = false;
                                                            $this$forEachIndexed$iv2 = listSplitMarkdownIntoBlockTexts;
                                                        } else {
                                                            z7 = false;
                                                            $this$forEachIndexed$iv2 = StreamingMarkdownTextKt.coalesceMarkdownFragments$default(listSplitMarkdownIntoBlockTexts, 0, 2, null);
                                                        }
                                                        if ($this$forEachIndexed$iv2.isEmpty()) {
                                                            String id112 = message.getId();
                                                            String id113 = block.getId();
                                                            String content7 = block.getContent();
                                                            if (isLastText) {
                                                                z11 = z7;
                                                            } else {
                                                                z11 = z7;
                                                            }
                                                            if (message.isStreaming()) {
                                                                z12 = z7;
                                                            } else {
                                                                z12 = z7;
                                                            }
                                                            if (index$iv == finalTextIdx2) {
                                                                z13 = true;
                                                            } else {
                                                                z13 = z7;
                                                            }
                                                            Boolean.valueOf(out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantMarkdownBlock(id112, id113, content7, 0, z11, z12, joinedMarkdown, z13))));
                                                        } else {
                                                            index$iv2 = 0;
                                                            while (r31.hasNext()) {
                                                                int index$iv8 = index$iv2 + 1;
                                                                if (index$iv2 < 0) {
                                                                    CollectionsKt.throwIndexOverflow();
                                                                }
                                                                String raw4 = (String) item$iv2;
                                                                List<String> list9 = listSplitMarkdownIntoBlockTexts;
                                                                fragIdx = index$iv2;
                                                                if (fragIdx == CollectionsKt.getLastIndex($this$forEachIndexed$iv2)) {
                                                                    isLastFragOfText = true;
                                                                } else {
                                                                    isLastFragOfText = false;
                                                                }
                                                                String id114 = message.getId();
                                                                String id115 = block.getId();
                                                                if (isLastText) {
                                                                    z8 = false;
                                                                } else {
                                                                    z8 = false;
                                                                }
                                                                if (message.isStreaming()) {
                                                                    z9 = false;
                                                                } else {
                                                                    z9 = false;
                                                                }
                                                                if (index$iv == finalTextIdx2) {
                                                                    z10 = true;
                                                                } else {
                                                                    z10 = false;
                                                                }
                                                                out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantMarkdownBlock(id114, id115, raw4, fragIdx, z8, z9, joinedMarkdown, z10)));
                                                                index$iv2 = index$iv8;
                                                                listSplitMarkdownIntoBlockTexts = list9;
                                                            }
                                                            Unit unit17 = Unit.INSTANCE;
                                                        }
                                                    }
                                                    Unit unit18 = Unit.INSTANCE;
                                                    lastCancelledToolId2 = lastCancelledToolId;
                                                } else {
                                                    lastBlockId2 = lastBlockId;
                                                    it7 = it3;
                                                    finalTextIdx2 = finalTextIdx2;
                                                    int i8 = lastTextIdx2;
                                                    lastThinkingId2 = lastThinkingId;
                                                    lastTextIdx3 = i8;
                                                    if (toolRunCount[index$iv] >= 0) {
                                                        String id116 = message.getId();
                                                        lastCancelledToolId2 = lastCancelledToolId;
                                                        boolean zAreEqual6 = Intrinsics.areEqual(block.getId(), lastCancelledToolId2);
                                                        int iCoerceAtLeast6 = RangesKt.coerceAtLeast(toolRunCount[index$iv], 1);
                                                        str = toolRunFirst[index$iv];
                                                        if (str != null) {
                                                            lastTextIdx4 = lastTextIdx3;
                                                            lastTextIdx7 = toolRunCount[index$iv];
                                                            if (lastTextIdx7 > 1) {
                                                                z15 = true;
                                                            } else {
                                                                z15 = false;
                                                            }
                                                            if (z15) {
                                                            }
                                                            out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantToolUse(id116, block, toolPillBlocks, zAreEqual6, iCoerceAtLeast6, str2)));
                                                        } else {
                                                            lastTextIdx4 = lastTextIdx3;
                                                        }
                                                        out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantToolUse(id116, block, toolPillBlocks, zAreEqual6, iCoerceAtLeast6, str2)));
                                                    } else {
                                                        lastTextIdx4 = lastTextIdx3;
                                                        lastCancelledToolId2 = lastCancelledToolId;
                                                    }
                                                    Unit unit19 = Unit.INSTANCE;
                                                }
                                                break;
                                            case 1224578480:
                                                if (kind3.equals("thinking")) {
                                                    out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantThinking(message.getId(), block, Intrinsics.areEqual(block.getId(), lastThinkingId), message.isStreaming(), message.getThinkingLevel(), Intrinsics.areEqual(block.getId(), lastBlockId))));
                                                    Unit unit20 = Unit.INSTANCE;
                                                    lastBlockId2 = lastBlockId;
                                                    it7 = it3;
                                                    lastCancelledToolId2 = lastCancelledToolId;
                                                    finalTextIdx2 = finalTextIdx2;
                                                    lastTextIdx4 = lastTextIdx2;
                                                    lastThinkingId2 = lastThinkingId;
                                                } else {
                                                    lastBlockId2 = lastBlockId;
                                                    it7 = it3;
                                                    finalTextIdx2 = finalTextIdx2;
                                                    int i9 = lastTextIdx2;
                                                    lastThinkingId2 = lastThinkingId;
                                                    lastTextIdx3 = i9;
                                                    if (toolRunCount[index$iv] >= 0) {
                                                        String id117 = message.getId();
                                                        lastCancelledToolId2 = lastCancelledToolId;
                                                        boolean zAreEqual7 = Intrinsics.areEqual(block.getId(), lastCancelledToolId2);
                                                        int iCoerceAtLeast7 = RangesKt.coerceAtLeast(toolRunCount[index$iv], 1);
                                                        str = toolRunFirst[index$iv];
                                                        if (str != null) {
                                                            lastTextIdx4 = lastTextIdx3;
                                                            lastTextIdx7 = toolRunCount[index$iv];
                                                            if (lastTextIdx7 > 1) {
                                                                z15 = true;
                                                            } else {
                                                                z15 = false;
                                                            }
                                                            if (z15) {
                                                            }
                                                            out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantToolUse(id117, block, toolPillBlocks, zAreEqual7, iCoerceAtLeast7, str2)));
                                                        } else {
                                                            lastTextIdx4 = lastTextIdx3;
                                                        }
                                                        out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantToolUse(id117, block, toolPillBlocks, zAreEqual7, iCoerceAtLeast7, str2)));
                                                    } else {
                                                        lastTextIdx4 = lastTextIdx3;
                                                        lastCancelledToolId2 = lastCancelledToolId;
                                                    }
                                                    Unit unit110 = Unit.INSTANCE;
                                                }
                                                break;
                                            default:
                                                lastBlockId2 = lastBlockId;
                                                it7 = it3;
                                                finalTextIdx2 = finalTextIdx2;
                                                int i10 = lastTextIdx2;
                                                lastThinkingId2 = lastThinkingId;
                                                lastTextIdx3 = i10;
                                                if (toolRunCount[index$iv] >= 0) {
                                                    String id118 = message.getId();
                                                    lastCancelledToolId2 = lastCancelledToolId;
                                                    boolean zAreEqual8 = Intrinsics.areEqual(block.getId(), lastCancelledToolId2);
                                                    int iCoerceAtLeast8 = RangesKt.coerceAtLeast(toolRunCount[index$iv], 1);
                                                    str = toolRunFirst[index$iv];
                                                    if (str != null) {
                                                        lastTextIdx4 = lastTextIdx3;
                                                        lastTextIdx7 = toolRunCount[index$iv];
                                                        if (lastTextIdx7 > 1) {
                                                            z15 = true;
                                                        } else {
                                                            z15 = false;
                                                        }
                                                        if (z15) {
                                                        }
                                                        out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantToolUse(id118, block, toolPillBlocks, zAreEqual8, iCoerceAtLeast8, str2)));
                                                    } else {
                                                        lastTextIdx4 = lastTextIdx3;
                                                    }
                                                    out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantToolUse(id118, block, toolPillBlocks, zAreEqual8, iCoerceAtLeast8, str2)));
                                                } else {
                                                    lastTextIdx4 = lastTextIdx3;
                                                    lastCancelledToolId2 = lastCancelledToolId;
                                                }
                                                Unit unit111 = Unit.INSTANCE;
                                                break;
                                        }
                                        finalTextIdx2 = finalTextIdx2;
                                        lastCancelledToolId = lastCancelledToolId2;
                                        index$iv = index$iv6;
                                        $this$forEachIndexed$iv = $this$forEachIndexed$iv4;
                                        it3 = it7;
                                        lastThinkingId = lastThinkingId2;
                                        $i$f$forEachIndexed = $i$f$forEachIndexed3;
                                        lastBlockId = lastBlockId2;
                                        lastTextIdx2 = lastTextIdx4;
                                    }
                                    if (message.getContent().length() > 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z2) {
                                        $this$any$iv = $this$filter$iv;
                                        if ($this$any$iv instanceof Collection) {
                                            it5 = $this$any$iv.iterator();
                                            while (true) {
                                                if (it5.hasNext()) {
                                                    Object element$iv5 = it5.next();
                                                    it6 = (AssistantBlock) element$iv5;
                                                    kind2 = it6.getKind();
                                                    switch (kind2.hashCode()) {
                                                        case 3237038:
                                                            if (kind2.equals("info")) {
                                                                zIsEnabled = false;
                                                            }
                                                            break;
                                                        case 3556653:
                                                            if (kind2.equals("text")) {
                                                            }
                                                            break;
                                                        case 1224578480:
                                                            if (!kind2.equals("thinking")) {
                                                            }
                                                            break;
                                                        default:
                                                            zIsEnabled = true;
                                                            break;
                                                    }
                                                    if (zIsEnabled) {
                                                        z4 = true;
                                                    }
                                                } else {
                                                    z4 = false;
                                                }
                                            }
                                        } else {
                                            it5 = $this$any$iv.iterator();
                                            while (true) {
                                                if (it5.hasNext()) {
                                                    Object element$iv6 = it5.next();
                                                    it6 = (AssistantBlock) element$iv6;
                                                    kind2 = it6.getKind();
                                                    switch (kind2.hashCode()) {
                                                        case 3237038:
                                                            if (kind2.equals("info")) {
                                                                zIsEnabled = false;
                                                            }
                                                            break;
                                                        case 3556653:
                                                            if (kind2.equals("text")) {
                                                            }
                                                            break;
                                                        case 1224578480:
                                                            if (!kind2.equals("thinking")) {
                                                            }
                                                            break;
                                                        default:
                                                            zIsEnabled = true;
                                                            break;
                                                    }
                                                    if (zIsEnabled) {
                                                        z4 = true;
                                                    }
                                                } else {
                                                    z4 = false;
                                                }
                                            }
                                        }
                                        if (z4) {
                                            hasVisibleContent = true;
                                        } else {
                                            hasVisibleContent = false;
                                        }
                                    } else {
                                        hasVisibleContent = true;
                                    }
                                    if (message.isStreaming()) {
                                        out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantTyping(message.getId())));
                                    }
                                    if (!hasAnyTextBlock2) {
                                        if (message.getContent().length() > 0) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantLegacyContent(message.getId(), message.getContent(), message.isStreaming(), null, 8, null)));
                                        }
                                    }
                                    it4 = message.getError();
                                    if (it4 != null) {
                                        Boolean.valueOf(out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantError(message.getId(), it4))));
                                    }
                                    u = message.getTokenUsage();
                                    if (u != null) {
                                        if (!message.isStreaming()) {
                                            out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantUsage(message.getId(), u, message.getCompletedAt())));
                                        }
                                        Unit unit112 = Unit.INSTANCE;
                                        Unit unit113 = Unit.INSTANCE;
                                    }
                                }
                            }
                        } else {
                            boolean isResumeContinuation2 = isResumeContinuation;
                            element$iv$iv = it.next();
                            if (Intrinsics.areEqual(((AssistantBlock) element$iv$iv).getKind(), ScriptedToolTurn.STOP_REASON)) {
                                destination$iv$iv.add(element$iv$iv);
                            }
                            isResumeContinuation = isResumeContinuation2;
                            prevNonSystem = prevNonSystem2;
                        }
                    }
                } while (!((Intrinsics.areEqual(it9.getRole(), "system") || AssistantHeaderRule.INSTANCE.isSystemWrittenTurn(it9)) ? false : true));
                prevNonSystem = (ChatMessage) element$iv;
                if (prevNonSystem != null) {
                    role = prevNonSystem.getRole();
                } else {
                    role = null;
                }
                isResumeContinuation = Intrinsics.areEqual(role, "assistant");
                if (!isSystem) {
                    out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantHeader(message.getId())));
                }
                $this$filter$iv = message.getToolBlocks();
                destination$iv$iv = new ArrayList();
                it = $this$filter$iv.iterator();
                while (true) {
                    prevNonSystem2 = prevNonSystem;
                    if (it.hasNext()) {
                        toolPillBlocks = (List) destination$iv$iv;
                        list2 = $this$filter$iv;
                        listIterator = list2.listIterator(list2.size());
                        while (true) {
                            if (listIterator.hasPrevious()) {
                                element$iv2 = listIterator.previous();
                                list5 = list2;
                                if (Intrinsics.areEqual(((AssistantBlock) element$iv2).getKind(), "thinking")) {
                                    list2 = list5;
                                }
                            } else {
                                element$iv2 = null;
                            }
                        }
                        assistantBlock = (AssistantBlock) element$iv2;
                        if (assistantBlock != null) {
                            lastThinkingId = assistantBlock.getId();
                        } else {
                            lastThinkingId = null;
                        }
                        assistantBlock2 = (AssistantBlock) CollectionsKt.lastOrNull((List) $this$filter$iv);
                        if (assistantBlock2 != null) {
                            lastBlockId = assistantBlock2.getId();
                        } else {
                            lastBlockId = null;
                        }
                        listIterator2 = $this$filter$iv.listIterator($this$filter$iv.size());
                        while (true) {
                            if (listIterator2.hasPrevious()) {
                                i = size;
                                if (Intrinsics.areEqual(listIterator2.previous().getKind(), "text")) {
                                    size = i;
                                } else {
                                    lastTextIdx = listIterator2.nextIndex();
                                }
                            } else {
                                i = size;
                                lastTextIdx = -1;
                            }
                        }
                        if (lastTextIdx >= 0) {
                            hasAnyTextBlock = true;
                        } else {
                            hasAnyTextBlock = false;
                        }
                        it2 = (AssistantBlock) CollectionsKt.lastOrNull((List) $this$filter$iv);
                        usageTapBand = UsageTapBand.INSTANCE;
                        if (it2 != null) {
                            kind = it2.getKind();
                        } else {
                            kind = null;
                        }
                        if (it2 != null) {
                            idx = idx2;
                        } else {
                            idx = idx2;
                        }
                        if (usageTapBand.endsWithText(kind, z)) {
                            finalTextIdx = CollectionsKt.getLastIndex($this$filter$iv);
                        } else {
                            finalTextIdx = -1;
                        }
                        list3 = $this$filter$iv;
                        $i$f$lastOrNull = 0;
                        listIterator3 = list3.listIterator(list3.size());
                        while (true) {
                            if (listIterator3.hasPrevious()) {
                                element$iv3 = listIterator3.previous();
                                it8 = (AssistantBlock) element$iv3;
                                list4 = list3;
                                if (Intrinsics.areEqual(it8.getKind(), ScriptedToolTurn.STOP_REASON)) {
                                    $i$f$lastOrNull2 = $i$f$lastOrNull;
                                    if (it8.getToolStatus() == ToolBlockStatus.CANCELLED) {
                                    }
                                    if (z16) {
                                        list3 = list4;
                                        $i$f$lastOrNull = $i$f$lastOrNull2;
                                    }
                                } else {
                                    $i$f$lastOrNull2 = $i$f$lastOrNull;
                                }
                                if (z16) {
                                    list3 = list4;
                                    $i$f$lastOrNull = $i$f$lastOrNull2;
                                }
                            } else {
                                element$iv3 = null;
                            }
                        }
                        assistantBlock3 = (AssistantBlock) element$iv3;
                        if (assistantBlock3 != null) {
                            lastCancelledToolId = assistantBlock3.getId();
                        } else {
                            lastCancelledToolId = null;
                        }
                        toolRunCount = new int[$this$filter$iv.size()];
                        toolRunFirst = new String[$this$filter$iv.size()];
                        hasAnyTextBlock2 = hasAnyTextBlock;
                        i2 = 0;
                        while (true) {
                            lastCancelledToolId = lastCancelledToolId;
                            if (i2 < $this$filter$iv.size()) {
                                b = $this$filter$iv.get(i2);
                                if (Intrinsics.areEqual(b.getKind(), ScriptedToolTurn.STOP_REASON)) {
                                }
                                i2++;
                                finalTextIdx = finalTextIdx;
                                lastTextIdx = lastTextIdx;
                            } else {
                                finalTextIdx2 = finalTextIdx;
                                lastTextIdx2 = lastTextIdx;
                                Unit unit114 = Unit.INSTANCE;
                                $this$forEachIndexed$iv = $this$filter$iv;
                                $i$f$forEachIndexed = 0;
                                index$iv = 0;
                                it3 = $this$forEachIndexed$iv.iterator();
                                while (it3.hasNext()) {
                                    Object item$iv4 = it3.next();
                                    int index$iv9 = index$iv + 1;
                                    if (index$iv < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    Iterable $this$forEachIndexed$iv5 = $this$forEachIndexed$iv;
                                    block = (AssistantBlock) item$iv4;
                                    int $i$f$forEachIndexed4 = $i$f$forEachIndexed;
                                    kind3 = block.getKind();
                                    switch (kind3.hashCode()) {
                                        case 3237038:
                                            lastBlockId2 = lastBlockId;
                                            it7 = it3;
                                            finalTextIdx2 = finalTextIdx2;
                                            int i11 = lastTextIdx2;
                                            lastThinkingId2 = lastThinkingId;
                                            lastTextIdx3 = i11;
                                            if (kind3.equals("info")) {
                                                out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantInfo(message.getId(), block)));
                                                Unit unit115 = Unit.INSTANCE;
                                                lastTextIdx4 = lastTextIdx3;
                                                lastCancelledToolId2 = lastCancelledToolId;
                                            } else {
                                                if (toolRunCount[index$iv] >= 0) {
                                                    String id119 = message.getId();
                                                    lastCancelledToolId2 = lastCancelledToolId;
                                                    boolean zAreEqual9 = Intrinsics.areEqual(block.getId(), lastCancelledToolId2);
                                                    int iCoerceAtLeast9 = RangesKt.coerceAtLeast(toolRunCount[index$iv], 1);
                                                    str = toolRunFirst[index$iv];
                                                    if (str != null) {
                                                        lastTextIdx4 = lastTextIdx3;
                                                        lastTextIdx7 = toolRunCount[index$iv];
                                                        if (lastTextIdx7 > 1) {
                                                            z15 = true;
                                                        } else {
                                                            z15 = false;
                                                        }
                                                        if (z15) {
                                                        }
                                                        out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantToolUse(id119, block, toolPillBlocks, zAreEqual9, iCoerceAtLeast9, str2)));
                                                    } else {
                                                        lastTextIdx4 = lastTextIdx3;
                                                    }
                                                    out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantToolUse(id119, block, toolPillBlocks, zAreEqual9, iCoerceAtLeast9, str2)));
                                                } else {
                                                    lastTextIdx4 = lastTextIdx3;
                                                    lastCancelledToolId2 = lastCancelledToolId;
                                                }
                                                Unit unit116 = Unit.INSTANCE;
                                            }
                                            break;
                                        case 3556653:
                                            if (kind3.equals("text")) {
                                                if (block.getContent().length() > 0) {
                                                    z5 = true;
                                                } else {
                                                    z5 = false;
                                                }
                                                if (!z5) {
                                                    lastBlockId2 = lastBlockId;
                                                    it7 = it3;
                                                    finalTextIdx2 = finalTextIdx2;
                                                    lastTextIdx4 = lastTextIdx2;
                                                    lastThinkingId2 = lastThinkingId;
                                                } else {
                                                    lastTextIdx5 = lastTextIdx2;
                                                    if (index$iv == lastTextIdx5) {
                                                        isLastText = true;
                                                    } else {
                                                        isLastText = false;
                                                    }
                                                    if (message.isStreaming()) {
                                                        z6 = false;
                                                    } else {
                                                        z6 = false;
                                                    }
                                                    blockIsStreaming = z6;
                                                    if (blockIsStreaming) {
                                                        lastThinkingId2 = lastThinkingId;
                                                        lastBlockId2 = lastBlockId;
                                                    } else {
                                                        lastThinkingId2 = lastThinkingId;
                                                        lastBlockId2 = lastBlockId;
                                                        if (block.getContent().length() > 32000) {
                                                            String id120 = message.getId();
                                                            String id121 = block.getId();
                                                            String content8 = block.getContent();
                                                            finalTextIdx2 = finalTextIdx2;
                                                            if (index$iv == finalTextIdx2) {
                                                                z14 = true;
                                                            } else {
                                                                z14 = false;
                                                            }
                                                            out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantMarkdownBlock(id120, id121, content8, 0, isLastText, false, joinedMarkdown, z14)));
                                                            lastTextIdx4 = lastTextIdx5;
                                                            it7 = it3;
                                                            lastCancelledToolId2 = lastCancelledToolId;
                                                            break;
                                                        }
                                                    }
                                                    String lastThinkingId5 = block.getContent();
                                                    listSplitMarkdownIntoBlockTexts = StreamingMarkdownTextKt.splitMarkdownIntoBlockTexts(lastThinkingId5);
                                                    if (message.isStreaming()) {
                                                        lastTextIdx4 = lastTextIdx5;
                                                        it7 = it3;
                                                        if (!liveMessageIds.contains(message.getId())) {
                                                            lastTextIdx6 = 0;
                                                        }
                                                        if (lastTextIdx6 != 0) {
                                                            z7 = false;
                                                            $this$forEachIndexed$iv2 = listSplitMarkdownIntoBlockTexts;
                                                        } else {
                                                            z7 = false;
                                                            $this$forEachIndexed$iv2 = StreamingMarkdownTextKt.coalesceMarkdownFragments$default(listSplitMarkdownIntoBlockTexts, 0, 2, null);
                                                        }
                                                        if ($this$forEachIndexed$iv2.isEmpty()) {
                                                            String id1110 = message.getId();
                                                            String id1111 = block.getId();
                                                            String content9 = block.getContent();
                                                            if (isLastText) {
                                                                z11 = z7;
                                                            } else {
                                                                z11 = z7;
                                                            }
                                                            if (message.isStreaming()) {
                                                                z12 = z7;
                                                            } else {
                                                                z12 = z7;
                                                            }
                                                            if (index$iv == finalTextIdx2) {
                                                                z13 = true;
                                                            } else {
                                                                z13 = z7;
                                                            }
                                                            Boolean.valueOf(out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantMarkdownBlock(id1110, id1111, content9, 0, z11, z12, joinedMarkdown, z13))));
                                                        } else {
                                                            index$iv2 = 0;
                                                            while (r31.hasNext()) {
                                                                int index$iv10 = index$iv2 + 1;
                                                                if (index$iv2 < 0) {
                                                                    CollectionsKt.throwIndexOverflow();
                                                                }
                                                                String raw5 = (String) item$iv2;
                                                                List<String> list10 = listSplitMarkdownIntoBlockTexts;
                                                                fragIdx = index$iv2;
                                                                if (fragIdx == CollectionsKt.getLastIndex($this$forEachIndexed$iv2)) {
                                                                    isLastFragOfText = true;
                                                                } else {
                                                                    isLastFragOfText = false;
                                                                }
                                                                String id1112 = message.getId();
                                                                String id1113 = block.getId();
                                                                if (isLastText) {
                                                                    z8 = false;
                                                                } else {
                                                                    z8 = false;
                                                                }
                                                                if (message.isStreaming()) {
                                                                    z9 = false;
                                                                } else {
                                                                    z9 = false;
                                                                }
                                                                if (index$iv == finalTextIdx2) {
                                                                    z10 = true;
                                                                } else {
                                                                    z10 = false;
                                                                }
                                                                out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantMarkdownBlock(id1112, id1113, raw5, fragIdx, z8, z9, joinedMarkdown, z10)));
                                                                index$iv2 = index$iv10;
                                                                listSplitMarkdownIntoBlockTexts = list10;
                                                            }
                                                            Unit unit117 = Unit.INSTANCE;
                                                        }
                                                    } else {
                                                        lastTextIdx4 = lastTextIdx5;
                                                        it7 = it3;
                                                    }
                                                    lastTextIdx6 = 1;
                                                    if (lastTextIdx6 != 0) {
                                                        z7 = false;
                                                        $this$forEachIndexed$iv2 = listSplitMarkdownIntoBlockTexts;
                                                    } else {
                                                        z7 = false;
                                                        $this$forEachIndexed$iv2 = StreamingMarkdownTextKt.coalesceMarkdownFragments$default(listSplitMarkdownIntoBlockTexts, 0, 2, null);
                                                    }
                                                    if ($this$forEachIndexed$iv2.isEmpty()) {
                                                        String id1114 = message.getId();
                                                        String id1115 = block.getId();
                                                        String content10 = block.getContent();
                                                        if (isLastText) {
                                                            z11 = z7;
                                                        } else {
                                                            z11 = z7;
                                                        }
                                                        if (message.isStreaming()) {
                                                            z12 = z7;
                                                        } else {
                                                            z12 = z7;
                                                        }
                                                        if (index$iv == finalTextIdx2) {
                                                            z13 = true;
                                                        } else {
                                                            z13 = z7;
                                                        }
                                                        Boolean.valueOf(out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantMarkdownBlock(id1114, id1115, content10, 0, z11, z12, joinedMarkdown, z13))));
                                                    } else {
                                                        index$iv2 = 0;
                                                        while (r31.hasNext()) {
                                                            int index$iv11 = index$iv2 + 1;
                                                            if (index$iv2 < 0) {
                                                                CollectionsKt.throwIndexOverflow();
                                                            }
                                                            String raw6 = (String) item$iv2;
                                                            List<String> list11 = listSplitMarkdownIntoBlockTexts;
                                                            fragIdx = index$iv2;
                                                            if (fragIdx == CollectionsKt.getLastIndex($this$forEachIndexed$iv2)) {
                                                                isLastFragOfText = true;
                                                            } else {
                                                                isLastFragOfText = false;
                                                            }
                                                            String id1116 = message.getId();
                                                            String id1117 = block.getId();
                                                            if (isLastText) {
                                                                z8 = false;
                                                            } else {
                                                                z8 = false;
                                                            }
                                                            if (message.isStreaming()) {
                                                                z9 = false;
                                                            } else {
                                                                z9 = false;
                                                            }
                                                            if (index$iv == finalTextIdx2) {
                                                                z10 = true;
                                                            } else {
                                                                z10 = false;
                                                            }
                                                            out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantMarkdownBlock(id1116, id1117, raw6, fragIdx, z8, z9, joinedMarkdown, z10)));
                                                            index$iv2 = index$iv11;
                                                            listSplitMarkdownIntoBlockTexts = list11;
                                                        }
                                                        Unit unit118 = Unit.INSTANCE;
                                                    }
                                                }
                                                Unit unit119 = Unit.INSTANCE;
                                                lastCancelledToolId2 = lastCancelledToolId;
                                            } else {
                                                lastBlockId2 = lastBlockId;
                                                it7 = it3;
                                                finalTextIdx2 = finalTextIdx2;
                                                int i12 = lastTextIdx2;
                                                lastThinkingId2 = lastThinkingId;
                                                lastTextIdx3 = i12;
                                                if (toolRunCount[index$iv] >= 0) {
                                                    String id1118 = message.getId();
                                                    lastCancelledToolId2 = lastCancelledToolId;
                                                    boolean zAreEqual10 = Intrinsics.areEqual(block.getId(), lastCancelledToolId2);
                                                    int iCoerceAtLeast10 = RangesKt.coerceAtLeast(toolRunCount[index$iv], 1);
                                                    str = toolRunFirst[index$iv];
                                                    if (str != null) {
                                                        lastTextIdx4 = lastTextIdx3;
                                                        lastTextIdx7 = toolRunCount[index$iv];
                                                        if (lastTextIdx7 > 1) {
                                                            z15 = true;
                                                        } else {
                                                            z15 = false;
                                                        }
                                                        if (z15) {
                                                        }
                                                        out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantToolUse(id1118, block, toolPillBlocks, zAreEqual10, iCoerceAtLeast10, str2)));
                                                    } else {
                                                        lastTextIdx4 = lastTextIdx3;
                                                    }
                                                    out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantToolUse(id1118, block, toolPillBlocks, zAreEqual10, iCoerceAtLeast10, str2)));
                                                } else {
                                                    lastTextIdx4 = lastTextIdx3;
                                                    lastCancelledToolId2 = lastCancelledToolId;
                                                }
                                                Unit unit1110 = Unit.INSTANCE;
                                            }
                                            break;
                                        case 1224578480:
                                            if (kind3.equals("thinking")) {
                                                out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantThinking(message.getId(), block, Intrinsics.areEqual(block.getId(), lastThinkingId), message.isStreaming(), message.getThinkingLevel(), Intrinsics.areEqual(block.getId(), lastBlockId))));
                                                Unit unit21 = Unit.INSTANCE;
                                                lastBlockId2 = lastBlockId;
                                                it7 = it3;
                                                lastCancelledToolId2 = lastCancelledToolId;
                                                finalTextIdx2 = finalTextIdx2;
                                                lastTextIdx4 = lastTextIdx2;
                                                lastThinkingId2 = lastThinkingId;
                                            } else {
                                                lastBlockId2 = lastBlockId;
                                                it7 = it3;
                                                finalTextIdx2 = finalTextIdx2;
                                                int i13 = lastTextIdx2;
                                                lastThinkingId2 = lastThinkingId;
                                                lastTextIdx3 = i13;
                                                if (toolRunCount[index$iv] >= 0) {
                                                    String id1119 = message.getId();
                                                    lastCancelledToolId2 = lastCancelledToolId;
                                                    boolean zAreEqual11 = Intrinsics.areEqual(block.getId(), lastCancelledToolId2);
                                                    int iCoerceAtLeast11 = RangesKt.coerceAtLeast(toolRunCount[index$iv], 1);
                                                    str = toolRunFirst[index$iv];
                                                    if (str != null) {
                                                        lastTextIdx4 = lastTextIdx3;
                                                        lastTextIdx7 = toolRunCount[index$iv];
                                                        if (lastTextIdx7 > 1) {
                                                            z15 = true;
                                                        } else {
                                                            z15 = false;
                                                        }
                                                        if (z15) {
                                                        }
                                                        out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantToolUse(id1119, block, toolPillBlocks, zAreEqual11, iCoerceAtLeast11, str2)));
                                                    } else {
                                                        lastTextIdx4 = lastTextIdx3;
                                                    }
                                                    out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantToolUse(id1119, block, toolPillBlocks, zAreEqual11, iCoerceAtLeast11, str2)));
                                                } else {
                                                    lastTextIdx4 = lastTextIdx3;
                                                    lastCancelledToolId2 = lastCancelledToolId;
                                                }
                                                Unit unit1111 = Unit.INSTANCE;
                                            }
                                            break;
                                        default:
                                            lastBlockId2 = lastBlockId;
                                            it7 = it3;
                                            finalTextIdx2 = finalTextIdx2;
                                            int i14 = lastTextIdx2;
                                            lastThinkingId2 = lastThinkingId;
                                            lastTextIdx3 = i14;
                                            if (toolRunCount[index$iv] >= 0) {
                                                String id11110 = message.getId();
                                                lastCancelledToolId2 = lastCancelledToolId;
                                                boolean zAreEqual12 = Intrinsics.areEqual(block.getId(), lastCancelledToolId2);
                                                int iCoerceAtLeast12 = RangesKt.coerceAtLeast(toolRunCount[index$iv], 1);
                                                str = toolRunFirst[index$iv];
                                                if (str != null) {
                                                    lastTextIdx4 = lastTextIdx3;
                                                    lastTextIdx7 = toolRunCount[index$iv];
                                                    if (lastTextIdx7 > 1) {
                                                        z15 = true;
                                                    } else {
                                                        z15 = false;
                                                    }
                                                    if (z15) {
                                                    }
                                                    out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantToolUse(id11110, block, toolPillBlocks, zAreEqual12, iCoerceAtLeast12, str2)));
                                                } else {
                                                    lastTextIdx4 = lastTextIdx3;
                                                }
                                                out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantToolUse(id11110, block, toolPillBlocks, zAreEqual12, iCoerceAtLeast12, str2)));
                                            } else {
                                                lastTextIdx4 = lastTextIdx3;
                                                lastCancelledToolId2 = lastCancelledToolId;
                                            }
                                            Unit unit1112 = Unit.INSTANCE;
                                            break;
                                    }
                                    finalTextIdx2 = finalTextIdx2;
                                    lastCancelledToolId = lastCancelledToolId2;
                                    index$iv = index$iv9;
                                    $this$forEachIndexed$iv = $this$forEachIndexed$iv5;
                                    it3 = it7;
                                    lastThinkingId = lastThinkingId2;
                                    $i$f$forEachIndexed = $i$f$forEachIndexed4;
                                    lastBlockId = lastBlockId2;
                                    lastTextIdx2 = lastTextIdx4;
                                }
                                if (message.getContent().length() > 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    $this$any$iv = $this$filter$iv;
                                    if ($this$any$iv instanceof Collection) {
                                        it5 = $this$any$iv.iterator();
                                        while (true) {
                                            if (it5.hasNext()) {
                                                Object element$iv7 = it5.next();
                                                it6 = (AssistantBlock) element$iv7;
                                                kind2 = it6.getKind();
                                                switch (kind2.hashCode()) {
                                                    case 3237038:
                                                        if (kind2.equals("info")) {
                                                            zIsEnabled = false;
                                                        }
                                                        break;
                                                    case 3556653:
                                                        if (kind2.equals("text")) {
                                                        }
                                                        break;
                                                    case 1224578480:
                                                        if (!kind2.equals("thinking")) {
                                                        }
                                                        break;
                                                    default:
                                                        zIsEnabled = true;
                                                        break;
                                                }
                                                if (zIsEnabled) {
                                                    z4 = true;
                                                }
                                            } else {
                                                z4 = false;
                                            }
                                        }
                                    } else {
                                        it5 = $this$any$iv.iterator();
                                        while (true) {
                                            if (it5.hasNext()) {
                                                Object element$iv8 = it5.next();
                                                it6 = (AssistantBlock) element$iv8;
                                                kind2 = it6.getKind();
                                                switch (kind2.hashCode()) {
                                                    case 3237038:
                                                        if (kind2.equals("info")) {
                                                            zIsEnabled = false;
                                                        }
                                                        break;
                                                    case 3556653:
                                                        if (kind2.equals("text")) {
                                                        }
                                                        break;
                                                    case 1224578480:
                                                        if (!kind2.equals("thinking")) {
                                                        }
                                                        break;
                                                    default:
                                                        zIsEnabled = true;
                                                        break;
                                                }
                                                if (zIsEnabled) {
                                                    z4 = true;
                                                }
                                            } else {
                                                z4 = false;
                                            }
                                        }
                                    }
                                    if (z4) {
                                        hasVisibleContent = true;
                                    } else {
                                        hasVisibleContent = false;
                                    }
                                } else {
                                    hasVisibleContent = true;
                                }
                                if (message.isStreaming()) {
                                    out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantTyping(message.getId())));
                                }
                                if (!hasAnyTextBlock2) {
                                    if (message.getContent().length() > 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantLegacyContent(message.getId(), message.getContent(), message.isStreaming(), null, 8, null)));
                                    }
                                }
                                it4 = message.getError();
                                if (it4 != null) {
                                    Boolean.valueOf(out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantError(message.getId(), it4))));
                                }
                                u = message.getTokenUsage();
                                if (u != null) {
                                    if (!message.isStreaming()) {
                                        out.add(buildFlatChatItems$dedupe(usedKeys, new FlatChatItem.AssistantUsage(message.getId(), u, message.getCompletedAt())));
                                    }
                                    Unit unit1113 = Unit.INSTANCE;
                                    Unit unit1114 = Unit.INSTANCE;
                                }
                            }
                        }
                    } else {
                        boolean isResumeContinuation3 = isResumeContinuation;
                        element$iv$iv = it.next();
                        if (Intrinsics.areEqual(((AssistantBlock) element$iv$iv).getKind(), ScriptedToolTurn.STOP_REASON)) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                        isResumeContinuation = isResumeContinuation3;
                        prevNonSystem = prevNonSystem2;
                    }
                }
            }
            idx2 = idx + 1;
            messages = list;
            size = i;
        }
        return out;
    }

    private static final FlatChatItem buildFlatChatItems$dedupe(Set<String> set, FlatChatItem item) {
        if (set.add(item.getKey())) {
            return item;
        }
        int n = 2;
        while (!set.add(item.getKey() + "#" + n)) {
            n++;
        }
        if (item instanceof FlatChatItem.UserBubble) {
            ChatMessage message = ((FlatChatItem.UserBubble) item).getMessage();
            return new FlatChatItem.UserBubble(message.copy((122879 & 1) != 0 ? message.id : ((FlatChatItem.UserBubble) item).getMessage().getId() + "#" + n, (122879 & 2) != 0 ? message.role : null, (122879 & 4) != 0 ? message.content : null, (122879 & 8) != 0 ? message.isStreaming : false, (122879 & 16) != 0 ? message.isAwaitingModelResponse : false, (122879 & 32) != 0 ? message.imageUris : null, (122879 & 64) != 0 ? message.attachmentNames : null, (122879 & 128) != 0 ? message.attachmentUris : null, (122879 & 256) != 0 ? message.toolBlocks : null, (122879 & 512) != 0 ? message.thinkingLevel : null, (122879 & 1024) != 0 ? message.error : null, (122879 & 2048) != 0 ? message.isQueued : false, (122879 & 4096) != 0 ? message.queuedPromptId : null, (122879 & 8192) != 0 ? message.isCompactedHistory : false, (122879 & 16384) != 0 ? message.sourceDbIds : null, (122879 & 32768) != 0 ? message.tokenUsage : null, (122879 & 65536) != 0 ? message.completedAt : null), ((FlatChatItem.UserBubble) item).getPrecededByUser());
        }
        if (item instanceof FlatChatItem.AgentCallbackCard) {
            ChatMessage message2 = ((FlatChatItem.AgentCallbackCard) item).getMessage();
            return new FlatChatItem.AgentCallbackCard(message2.copy((122879 & 1) != 0 ? message2.id : ((FlatChatItem.AgentCallbackCard) item).getMessage().getId() + "#" + n, (122879 & 2) != 0 ? message2.role : null, (122879 & 4) != 0 ? message2.content : null, (122879 & 8) != 0 ? message2.isStreaming : false, (122879 & 16) != 0 ? message2.isAwaitingModelResponse : false, (122879 & 32) != 0 ? message2.imageUris : null, (122879 & 64) != 0 ? message2.attachmentNames : null, (122879 & 128) != 0 ? message2.attachmentUris : null, (122879 & 256) != 0 ? message2.toolBlocks : null, (122879 & 512) != 0 ? message2.thinkingLevel : null, (122879 & 1024) != 0 ? message2.error : null, (122879 & 2048) != 0 ? message2.isQueued : false, (122879 & 4096) != 0 ? message2.queuedPromptId : null, (122879 & 8192) != 0 ? message2.isCompactedHistory : false, (122879 & 16384) != 0 ? message2.sourceDbIds : null, (122879 & 32768) != 0 ? message2.tokenUsage : null, (122879 & 65536) != 0 ? message2.completedAt : null), ((FlatChatItem.AgentCallbackCard) item).getCallback());
        }
        if (item instanceof FlatChatItem.ScheduledTaskCardItem) {
            ChatMessage message3 = ((FlatChatItem.ScheduledTaskCardItem) item).getMessage();
            return new FlatChatItem.ScheduledTaskCardItem(message3.copy((122879 & 1) != 0 ? message3.id : ((FlatChatItem.ScheduledTaskCardItem) item).getMessage().getId() + "#" + n, (122879 & 2) != 0 ? message3.role : null, (122879 & 4) != 0 ? message3.content : null, (122879 & 8) != 0 ? message3.isStreaming : false, (122879 & 16) != 0 ? message3.isAwaitingModelResponse : false, (122879 & 32) != 0 ? message3.imageUris : null, (122879 & 64) != 0 ? message3.attachmentNames : null, (122879 & 128) != 0 ? message3.attachmentUris : null, (122879 & 256) != 0 ? message3.toolBlocks : null, (122879 & 512) != 0 ? message3.thinkingLevel : null, (122879 & 1024) != 0 ? message3.error : null, (122879 & 2048) != 0 ? message3.isQueued : false, (122879 & 4096) != 0 ? message3.queuedPromptId : null, (122879 & 8192) != 0 ? message3.isCompactedHistory : false, (122879 & 16384) != 0 ? message3.sourceDbIds : null, (122879 & 32768) != 0 ? message3.tokenUsage : null, (122879 & 65536) != 0 ? message3.completedAt : null), ((FlatChatItem.ScheduledTaskCardItem) item).getMarker());
        }
        if (item instanceof FlatChatItem.AssistantHeader) {
            return ((FlatChatItem.AssistantHeader) item).copy(((FlatChatItem.AssistantHeader) item).getMessageId() + "#" + n);
        }
        if (item instanceof FlatChatItem.AssistantText) {
            return new FlatChatItem.AssistantText(((FlatChatItem.AssistantText) item).getMessageId() + "#" + n, ((FlatChatItem.AssistantText) item).getBlock(), ((FlatChatItem.AssistantText) item).getIsStreaming(), ((FlatChatItem.AssistantText) item).getMessageMarkdown());
        }
        if (item instanceof FlatChatItem.AssistantMarkdownBlock) {
            return new FlatChatItem.AssistantMarkdownBlock(((FlatChatItem.AssistantMarkdownBlock) item).getMessageId() + "#" + n, ((FlatChatItem.AssistantMarkdownBlock) item).getParentBlockId(), ((FlatChatItem.AssistantMarkdownBlock) item).getRawText(), ((FlatChatItem.AssistantMarkdownBlock) item).getBlockIndex(), ((FlatChatItem.AssistantMarkdownBlock) item).getIsLastBlockOfMessage(), ((FlatChatItem.AssistantMarkdownBlock) item).getMessageIsStreaming(), ((FlatChatItem.AssistantMarkdownBlock) item).getMessageMarkdown(), ((FlatChatItem.AssistantMarkdownBlock) item).getInFinalTextBlock());
        }
        if (item instanceof FlatChatItem.AssistantThinking) {
            return FlatChatItem.AssistantThinking.copy$default((FlatChatItem.AssistantThinking) item, ((FlatChatItem.AssistantThinking) item).getMessageId() + "#" + n, null, false, false, null, false, 62, null);
        }
        if (item instanceof FlatChatItem.AssistantToolUse) {
            return FlatChatItem.AssistantToolUse.copy$default((FlatChatItem.AssistantToolUse) item, ((FlatChatItem.AssistantToolUse) item).getMessageId() + "#" + n, null, null, false, 0, null, 62, null);
        }
        if (item instanceof FlatChatItem.AssistantToolGroup) {
            return FlatChatItem.AssistantToolGroup.copy$default((FlatChatItem.AssistantToolGroup) item, ((FlatChatItem.AssistantToolGroup) item).getMessageId() + "#" + n, null, 0, 0, 0, null, false, 126, null);
        }
        if (item instanceof FlatChatItem.AssistantInfo) {
            return FlatChatItem.AssistantInfo.copy$default((FlatChatItem.AssistantInfo) item, ((FlatChatItem.AssistantInfo) item).getMessageId() + "#" + n, null, 2, null);
        }
        if (item instanceof FlatChatItem.AssistantTyping) {
            return ((FlatChatItem.AssistantTyping) item).copy(((FlatChatItem.AssistantTyping) item).getMessageId() + "#" + n);
        }
        if (item instanceof FlatChatItem.AssistantError) {
            return FlatChatItem.AssistantError.copy$default((FlatChatItem.AssistantError) item, ((FlatChatItem.AssistantError) item).getMessageId() + "#" + n, null, 2, null);
        }
        if (item instanceof FlatChatItem.AssistantUsage) {
            return FlatChatItem.AssistantUsage.copy$default((FlatChatItem.AssistantUsage) item, ((FlatChatItem.AssistantUsage) item).getMessageId() + "#" + n, null, null, 6, null);
        }
        if (!(item instanceof FlatChatItem.AssistantLegacyContent)) {
            throw new NoWhenBranchMatchedException();
        }
        return new FlatChatItem.AssistantLegacyContent(((FlatChatItem.AssistantLegacyContent) item).getMessageId() + "#" + n, ((FlatChatItem.AssistantLegacyContent) item).getContent(), ((FlatChatItem.AssistantLegacyContent) item).getIsStreaming(), ((FlatChatItem.AssistantLegacyContent) item).getMessageMarkdown());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence buildFlatChatItems$lambda$7$lambda$6(AssistantBlock it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getContent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ChatMessage buildFlatChatItems$lambda$8(List $messages, int it) {
        return (ChatMessage) $messages.get(it);
    }

    public static final Map<String, Integer> omegaReplySegments(List<? extends FlatChatItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        HashMap out = new HashMap(items.size());
        int size = items.size();
        for (int i = 0; i < size; i++) {
            String me = omegaReplySegments$parentOf(items, i);
            if (me != null) {
                boolean first = !Intrinsics.areEqual(omegaReplySegments$parentOf(items, i - 1), me);
                boolean last = !Intrinsics.areEqual(omegaReplySegments$parentOf(items, i + 1), me);
                HashMap map = out;
                String key = items.get(i).getKey();
                int i2 = 0;
                int i3 = (first ? 1 : 0) | (last ? 2 : 0);
                if (first && last) {
                    i2 = 4;
                }
                map.put(key, Integer.valueOf(i3 | i2));
            }
        }
        return out;
    }

    private static final String omegaReplySegments$parentOf(List<? extends FlatChatItem> list, int i) {
        FlatChatItem it = (FlatChatItem) CollectionsKt.getOrNull(list, i);
        if (it instanceof FlatChatItem.AssistantMarkdownBlock) {
            return ((FlatChatItem.AssistantMarkdownBlock) it).getMessageId() + "/" + ((FlatChatItem.AssistantMarkdownBlock) it).getParentBlockId();
        }
        if (!(it instanceof FlatChatItem.AssistantText)) {
            return null;
        }
        return ((FlatChatItem.AssistantText) it).getMessageId() + "/" + ((FlatChatItem.AssistantText) it).getBlock().getId();
    }
}
