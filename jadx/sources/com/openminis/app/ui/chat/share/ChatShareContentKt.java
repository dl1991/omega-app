package com.openminis.app.ui.chat.share;

import android.content.Context;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.openminis.app.MinisApp;
import com.openminis.app.agent.jobs.AgentCallback;
import com.openminis.app.agent.jobs.HelperRunner;
import com.openminis.app.data.db.ChatDao;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.scheduled.ScheduledTaskMarker;
import com.openminis.app.speech.correction.VoiceCorrectionDb;
import com.openminis.app.ui.chat.AssistantBlock;
import com.openminis.app.ui.chat.ChatAssistantMessageUIKt;
import com.openminis.app.ui.chat.ChatFlatItemsKt;
import com.openminis.app.ui.chat.ChatMessage;
import com.openminis.app.ui.chat.ChatUserMessageUIKt;
import com.openminis.app.ui.chat.ChatViewModel;
import com.openminis.app.ui.chat.HelperUiKt;
import com.openminis.app.ui.chat.ScheduledTaskCardKt;
import com.openminis.app.ui.chat.StreamingMarkdownTextKt;
import com.openminis.app.ui.chat.TextShardId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: ChatShareContent.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes31.dex */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\u001aC\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0001¢\u0006\u0002\u0010\r\u001a,\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0000\u001a&\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u00162\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\tH\u0080@¢\u0006\u0002\u0010\u001b¨\u0006\u001c"}, d2 = {"ChatShareCellContent", "", "cell", "Lcom/openminis/app/ui/chat/share/ChatShareCell;", "message", "Lcom/openminis/app/ui/chat/ChatMessage;", "modifier", "Landroidx/compose/ui/Modifier;", "tableChunks", "", "Lcom/openminis/app/ui/chat/share/ChatShareTableChunk;", "precededByUser", "", "(Lcom/openminis/app/ui/chat/share/ChatShareCell;Lcom/openminis/app/ui/chat/ChatMessage;Landroidx/compose/ui/Modifier;Ljava/util/List;ZLandroidx/compose/runtime/Composer;II)V", "buildChatShareRequest", "Lcom/openminis/app/ui/chat/share/ChatShareRequest;", "viewModel", "Lcom/openminis/app/ui/chat/ChatViewModel;", "messageId", "", "newChatTitle", "context", "Landroid/content/Context;", "chatShareFirstMessageDate", "", "appContext", "covered", "(Landroid/content/Context;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug"}, k = 2, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
public final class ChatShareContentKt {

    /* JADX INFO: compiled from: ChatShareContent.kt */
    @Metadata(k = 3, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ChatShareCell.Kind.values().length];
            try {
                iArr[ChatShareCell.Kind.USER.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ChatShareCell.Kind.CALLBACK.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ChatShareCell.Kind.TEXT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ChatShareCell.Kind.THINKING.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[ChatShareCell.Kind.TOOL.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[ChatShareCell.Kind.NOTE.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.share.ChatShareContentKt$chatShareFirstMessageDate$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatShareContent.kt */
    @Metadata(k = 3, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.share.ChatShareContentKt", f = "ChatShareContent.kt", i = {0}, l = {260}, m = "chatShareFirstMessageDate", n = {"first"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatShareContentKt.chatShareFirstMessageDate(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatShareCellContent$lambda$12(ChatShareCell chatShareCell, ChatMessage chatMessage, Modifier modifier, List list, boolean z, int i, int i2, Composer composer, int i3) {
        ChatShareCellContent(chatShareCell, chatMessage, modifier, list, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0259  */
    /* JADX WARN: Code duplicated, block: B:103:0x0276  */
    /* JADX WARN: Code duplicated, block: B:105:0x0292  */
    /* JADX WARN: Code duplicated, block: B:112:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:115:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:116:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:118:0x0305  */
    /* JADX WARN: Code duplicated, block: B:120:0x032e  */
    /* JADX WARN: Code duplicated, block: B:123:0x035b  */
    /* JADX WARN: Code duplicated, block: B:126:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:129:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:131:0x03de  */
    /* JADX WARN: Code duplicated, block: B:133:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:134:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:136:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:138:0x0480  */
    /* JADX WARN: Code duplicated, block: B:141:0x048c  */
    /* JADX WARN: Code duplicated, block: B:142:0x0492  */
    /* JADX WARN: Code duplicated, block: B:154:0x053a A[LOOP:1: B:152:0x0534->B:154:0x053a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:156:0x058e  */
    /* JADX WARN: Code duplicated, block: B:158:0x061e  */
    /* JADX WARN: Code duplicated, block: B:161:0x062a  */
    /* JADX WARN: Code duplicated, block: B:162:0x0630  */
    /* JADX WARN: Code duplicated, block: B:174:0x06de A[LOOP:2: B:172:0x06d8->B:174:0x06de, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:178:0x072d  */
    /* JADX WARN: Code duplicated, block: B:181:0x074b  */
    /* JADX WARN: Code duplicated, block: B:183:0x0767  */
    /* JADX WARN: Code duplicated, block: B:187:0x07a1  */
    /* JADX WARN: Code duplicated, block: B:189:0x07bc  */
    /* JADX WARN: Code duplicated, block: B:190:0x07ea  */
    /* JADX WARN: Code duplicated, block: B:194:0x0856  */
    /* JADX WARN: Code duplicated, block: B:203:0x0295 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x0200  */
    /* JADX WARN: Code duplicated, block: B:92:0x0214  */
    /* JADX WARN: Code duplicated, block: B:95:0x0226  */
    /* JADX WARN: Code duplicated, block: B:97:0x0246  */
    public static final void ChatShareCellContent(final ChatShareCell cell, final ChatMessage message, Modifier modifier, List<ChatShareTableChunk> list, boolean precededByUser, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        List<ChatShareTableChunk> list2;
        boolean z;
        boolean precededByUser2;
        Modifier modifier3;
        Function0 factory$iv$iv$iv;
        ScheduledTaskMarker marker;
        Composer $composer2;
        AgentCallback callback;
        Object it$iv;
        AssistantBlock block;
        int compositeKeyHash$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        int compositeKeyHash$iv$iv2;
        Function0 factory$iv$iv$iv4;
        Function0 factory$iv$iv$iv5;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        Iterator<ChatShareTableChunk> it;
        AssistantBlock block2;
        AssistantBlock block3;
        int i2;
        Iterable $this$filter$iv;
        int $i$f$filter;
        Collection destination$iv$iv;
        List toolBlocks;
        boolean z2;
        Object it$iv2;
        AssistantBlock it2;
        Intrinsics.checkNotNullParameter(cell, "cell");
        Intrinsics.checkNotNullParameter(message, "message");
        Composer $composer3 = $composer.startRestartGroup(-715731394);
        ComposerKt.sourceInformation($composer3, "C(ChatShareCellContent)P(!3,4)163@8458L2723:ChatShareContent.kt#nvadn7");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(cell) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(message) ? 32 : 16;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        int i4 = i & 8;
        if (i4 != 0) {
            $dirty |= 3072;
            list2 = list;
        } else if (($changed & 3072) == 0) {
            list2 = list;
            $dirty |= $composer3.changedInstance(list2) ? 2048 : ChatShareImageStrips.STRIP;
        } else {
            list2 = list;
        }
        int i5 = i & 16;
        if (i5 != 0) {
            $dirty |= 24576;
            z = precededByUser;
        } else if (($changed & 24576) == 0) {
            z = precededByUser;
            $dirty |= $composer3.changed(z) ? 16384 : 8192;
        } else {
            z = precededByUser;
        }
        if (($dirty & 9363) == 9362 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier3 = modifier2;
            precededByUser2 = z;
        } else {
            Modifier modifier4 = i3 != 0 ? (Modifier) Modifier.Companion : modifier2;
            List<ChatShareTableChunk> list3 = i4 != 0 ? null : list2;
            precededByUser2 = i5 != 0 ? false : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-715731394, $dirty, -1, "com.openminis.app.ui.chat.share.ChatShareCellContent (ChatShareContent.kt:162)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, (Object) null), Dp.constructor-impl(16), 0.0f, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            Modifier modifier$iv$iv = modifier$iv;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
            Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv6);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
            modifier3 = modifier4;
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv6;
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv6;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i6 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i7 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -694513276, "C:ChatShareContent.kt#nvadn7");
                switch (WhenMappings.$EnumSwitchMapping$0[cell.getKind().ordinal()]) {
                    case VoiceCorrectionDb.SCHEMA_VERSION /* 1 */:
                        list3 = list3;
                        $composer3.startReplaceGroup(-694527351);
                        ComposerKt.sourceInformation($composer3, "");
                        marker = ScheduledTaskMarker.Companion.parse(message.getContent());
                        if (marker != null) {
                            $composer3.startReplaceGroup(-694426136);
                            ComposerKt.sourceInformation($composer3, "168@8726L34");
                            ScheduledTaskCardKt.ScheduledTaskCard(marker, (Modifier) null, (String) null, $composer3, 0, 6);
                            $composer3.endReplaceGroup();
                            $composer2 = $composer3;
                        } else {
                            $composer3.startReplaceGroup(-694345195);
                            ComposerKt.sourceInformation($composer3, "170@8806L85");
                            $composer2 = $composer3;
                            ChatUserMessageUIKt.UserMessageBubble(message, precededByUser2, (Function0) null, (Function0) null, (Function0) null, (Function0) null, (Function0) null, (Function0) null, (Function2) null, (Function0) null, (Function0) null, $composer2, (($dirty >> 3) & 14) | 3072 | (($dirty >> 9) & 112), 0, 2036);
                            $composer2.endReplaceGroup();
                        }
                        $composer2.endReplaceGroup();
                        Unit unit = Unit.INSTANCE;
                        break;
                    case 2:
                        list3 = list3;
                        $composer3.startReplaceGroup(-694126800);
                        ComposerKt.sourceInformation($composer3, "*174@9086L2,174@9039L50");
                        callback = AgentCallback.Companion.parse(message.getContent());
                        if (callback != null) {
                            $composer3.startReplaceGroup(-176742703);
                            ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareContent.kt#9igjgp");
                            it$iv = $composer3.rememberedValue();
                            if (it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareContentKt$$ExternalSyntheticLambda0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer3.endReplaceGroup();
                            HelperUiKt.AgentCallbackCard(callback, (Function0) it$iv, (Modifier) null, $composer3, 48, 4);
                            Unit unit2 = Unit.INSTANCE;
                            Unit unit3 = Unit.INSTANCE;
                        }
                        $composer3.endReplaceGroup();
                        $composer2 = $composer3;
                        break;
                    case 3:
                        $composer3.startReplaceGroup(-693923812);
                        ComposerKt.sourceInformation($composer3, "");
                        block = ChatShareContent.INSTANCE.block(cell, message);
                        if (block == null) {
                            list3 = list3;
                            modifier$iv$iv = modifier$iv$iv;
                            measurePolicy$iv = measurePolicy$iv;
                        } else {
                            if (list3 != null) {
                                $composer3.startReplaceGroup(-1183728515);
                                ComposerKt.sourceInformation($composer3, "180@9426L366");
                                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                Modifier modifier$iv2 = Modifier.Companion;
                                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                int $changed$iv$iv2 = (0 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer3.startReusableNode();
                                if ($composer3.getInserting()) {
                                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                                    $composer3.createNode(factory$iv$iv$iv5);
                                } else {
                                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                                    $composer3.useNode();
                                }
                                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
                                }
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                                int i8 = ($changed$iv$iv$iv2 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                                int i9 = ((0 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer3, 611242622, "C:ChatShareContent.kt#nvadn7");
                                $composer3.startReplaceGroup(1266643493);
                                ComposerKt.sourceInformation($composer3, "*182@9516L228");
                                it = list3.iterator();
                                while (it.hasNext()) {
                                    ChatShareTableChunk chunk = it.next();
                                    String text = chunk.getText();
                                    Iterator<ChatShareTableChunk> it3 = it;
                                    Modifier modifier5 = Modifier.Companion;
                                    float $this$dp$iv = chunk.getWidthDp();
                                    StreamingMarkdownTextKt.MarkdownBlock(text, false, SizeKt.width-3ABfNKs(modifier5, Dp.constructor-impl($this$dp$iv)), (TextShardId) null, $composer3, 48, 8);
                                    it = it3;
                                }
                                $composer3.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                $composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                $composer3.endReplaceGroup();
                            } else {
                                $composer3.startReplaceGroup(-1183322043);
                                ComposerKt.sourceInformation($composer3, "190@9838L294");
                                Arrangement arrangement = Arrangement.INSTANCE;
                                float $this$dp$iv2 = Dp.constructor-impl(2.0f);
                                Arrangement.Vertical verticalArrangement$iv2 = arrangement.spacedBy-0680j_4($this$dp$iv2);
                                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                Modifier modifier$iv3 = Modifier.Companion;
                                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                                int $changed$iv$iv3 = (48 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer3.startReusableNode();
                                if ($composer3.getInserting()) {
                                    factory$iv$iv$iv3 = factory$iv$iv$iv2;
                                    $composer3.createNode(factory$iv$iv$iv3);
                                } else {
                                    factory$iv$iv$iv3 = factory$iv$iv$iv2;
                                    $composer3.useNode();
                                }
                                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv3);
                                }
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                                int i10 = ($changed$iv$iv$iv3 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                                int i11 = ((48 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer3, 611719247, "C:ChatShareContent.kt#nvadn7");
                                $composer3.startReplaceGroup(1266658868);
                                ComposerKt.sourceInformation($composer3, "*192@10030L54");
                                for (String fragment : ChatShareContent.INSTANCE.textFragments(block)) {
                                    StreamingMarkdownTextKt.MarkdownBlock(fragment, false, (Modifier) null, (TextShardId) null, $composer3, 48, 12);
                                }
                                $composer3.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                $composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                $composer3.endReplaceGroup();
                            }
                            Unit unit4 = Unit.INSTANCE;
                            Unit unit5 = Unit.INSTANCE;
                        }
                        $composer3.endReplaceGroup();
                        $composer2 = $composer3;
                        break;
                    case 4:
                        $composer3.startReplaceGroup(-692894395);
                        ComposerKt.sourceInformation($composer3, "*198@10278L64");
                        block2 = ChatShareContent.INSTANCE.block(cell, message);
                        if (block2 != null) {
                            ChatAssistantMessageUIKt.ThinkingBlock(block2, false, true, $composer3, 432, 0);
                            Unit unit6 = Unit.INSTANCE;
                            Unit unit7 = Unit.INSTANCE;
                        }
                        $composer3.endReplaceGroup();
                        list3 = list3;
                        $composer2 = $composer3;
                        break;
                    case 5:
                        $composer3.startReplaceGroup(-692694011);
                        ComposerKt.sourceInformation($composer3, "");
                        block3 = ChatShareContent.INSTANCE.block(cell, message);
                        if (block3 != null) {
                            i2 = 0;
                            $this$filter$iv = message.getToolBlocks();
                            $i$f$filter = 0;
                            destination$iv$iv = new ArrayList();
                            for (Object element$iv$iv : $this$filter$iv) {
                                int i12 = i2;
                                it2 = (AssistantBlock) element$iv$iv;
                                Iterable $this$filter$iv2 = $this$filter$iv;
                                int $i$f$filter2 = $i$f$filter;
                                if (Intrinsics.areEqual(it2.getKind(), "tool_use")) {
                                    destination$iv$iv.add(element$iv$iv);
                                }
                                i2 = i12;
                                $this$filter$iv = $this$filter$iv2;
                                $i$f$filter = $i$f$filter2;
                            }
                            toolBlocks = (List) destination$iv$iv;
                            $composer3.startReplaceGroup(-176694875);
                            ComposerKt.sourceInformation($composer3, "203@10629L27");
                            if (HelperRunner.INSTANCE.isSubAgentToolName(block3.getToolName()) || HelperUiKt.helperControlSummary(block3, $composer3, 0) == null) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            $composer3.endReplaceGroup();
                            if (z2) {
                                $composer3.startReplaceGroup(-176691266);
                                ComposerKt.sourceInformation($composer3, "204@10692L47");
                                ChatAssistantMessageUIKt.ToolCallPill(block3, toolBlocks, (Function0) null, (Function0) null, (Function1) null, (Function1) null, (Function0) null, (Function0) null, (Function0) null, 0, $composer3, 0, 1020);
                                $composer3.endReplaceGroup();
                            } else if (HelperRunner.INSTANCE.isSubAgentToolName(block3.getToolName())) {
                                $composer3.startReplaceGroup(-176686688);
                                ComposerKt.sourceInformation($composer3, "206@10881L2,206@10835L49");
                                $composer3.startReplaceGroup(-176685263);
                                ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareContent.kt#9igjgp");
                                it$iv2 = $composer3.rememberedValue();
                                if (it$iv2 == Composer.Companion.getEmpty()) {
                                    Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareContentKt$$ExternalSyntheticLambda1
                                        public final Object invoke(Object obj) {
                                            return ChatShareContentKt.ChatShareCellContent$lambda$11$lambda$10$lambda$9$lambda$8((String) obj);
                                        }
                                    };
                                    $composer3.updateRememberedValue(value$iv2);
                                    it$iv2 = value$iv2;
                                }
                                $composer3.endReplaceGroup();
                                HelperUiKt.HelperToolBlock(block3, (Function1) it$iv2, (Function0) null, (Function0) null, (Function0) null, (Modifier) null, $composer3, 48, 60);
                                $composer3.endReplaceGroup();
                            } else {
                                $composer3.startReplaceGroup(-176684194);
                                ComposerKt.sourceInformation($composer3, "207@10913L47");
                                ChatAssistantMessageUIKt.ToolCallPill(block3, toolBlocks, (Function0) null, (Function0) null, (Function1) null, (Function1) null, (Function0) null, (Function0) null, (Function0) null, 0, $composer3, 0, 1020);
                                $composer3.endReplaceGroup();
                            }
                            Unit unit8 = Unit.INSTANCE;
                            Unit unit9 = Unit.INSTANCE;
                        }
                        $composer3.endReplaceGroup();
                        list3 = list3;
                        $composer2 = $composer3;
                        break;
                    case 6:
                        $composer3.startReplaceGroup(1224601778);
                        ComposerKt.sourceInformation($composer3, "211@11099L66");
                        String error = message.getError();
                        ChatAssistantMessageUIKt.InlineErrorBanner(error != null ? error : "", (Function0) null, $composer3, 48, 0);
                        $composer3.endReplaceGroup();
                        Unit unit10 = Unit.INSTANCE;
                        list3 = list3;
                        $composer2 = $composer3;
                        break;
                    default:
                        $composer3.startReplaceGroup(1224522335);
                        $composer3.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                list2 = list3;
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i13 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            int i14 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -694513276, "C:ChatShareContent.kt#nvadn7");
            switch (WhenMappings.$EnumSwitchMapping$0[cell.getKind().ordinal()]) {
                case VoiceCorrectionDb.SCHEMA_VERSION /* 1 */:
                    list3 = list3;
                    $composer3.startReplaceGroup(-694527351);
                    ComposerKt.sourceInformation($composer3, "");
                    marker = ScheduledTaskMarker.Companion.parse(message.getContent());
                    if (marker != null) {
                        $composer3.startReplaceGroup(-694426136);
                        ComposerKt.sourceInformation($composer3, "168@8726L34");
                        ScheduledTaskCardKt.ScheduledTaskCard(marker, (Modifier) null, (String) null, $composer3, 0, 6);
                        $composer3.endReplaceGroup();
                        $composer2 = $composer3;
                    } else {
                        $composer3.startReplaceGroup(-694345195);
                        ComposerKt.sourceInformation($composer3, "170@8806L85");
                        $composer2 = $composer3;
                        ChatUserMessageUIKt.UserMessageBubble(message, precededByUser2, (Function0) null, (Function0) null, (Function0) null, (Function0) null, (Function0) null, (Function0) null, (Function2) null, (Function0) null, (Function0) null, $composer2, (($dirty >> 3) & 14) | 3072 | (($dirty >> 9) & 112), 0, 2036);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endReplaceGroup();
                    Unit unit11 = Unit.INSTANCE;
                    break;
                case 2:
                    list3 = list3;
                    $composer3.startReplaceGroup(-694126800);
                    ComposerKt.sourceInformation($composer3, "*174@9086L2,174@9039L50");
                    callback = AgentCallback.Companion.parse(message.getContent());
                    if (callback != null) {
                        $composer3.startReplaceGroup(-176742703);
                        ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareContent.kt#9igjgp");
                        it$iv = $composer3.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareContentKt$$ExternalSyntheticLambda0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            $composer3.updateRememberedValue(value$iv3);
                            it$iv = value$iv3;
                        }
                        $composer3.endReplaceGroup();
                        HelperUiKt.AgentCallbackCard(callback, (Function0) it$iv, (Modifier) null, $composer3, 48, 4);
                        Unit unit12 = Unit.INSTANCE;
                        Unit unit13 = Unit.INSTANCE;
                    }
                    $composer3.endReplaceGroup();
                    $composer2 = $composer3;
                    break;
                case 3:
                    $composer3.startReplaceGroup(-693923812);
                    ComposerKt.sourceInformation($composer3, "");
                    block = ChatShareContent.INSTANCE.block(cell, message);
                    if (block == null) {
                        list3 = list3;
                        modifier$iv$iv = modifier$iv$iv;
                        measurePolicy$iv = measurePolicy$iv;
                    } else {
                        if (list3 != null) {
                            $composer3.startReplaceGroup(-1183728515);
                            ComposerKt.sourceInformation($composer3, "180@9426L366");
                            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Modifier modifier$iv4 = Modifier.Companion;
                            Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                            Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
                            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                            int $changed$iv$iv4 = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                            CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
                            factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer3.startReusableNode();
                            if ($composer3.getInserting()) {
                                factory$iv$iv$iv5 = factory$iv$iv$iv4;
                                $composer3.createNode(factory$iv$iv$iv5);
                            } else {
                                factory$iv$iv$iv5 = factory$iv$iv$iv4;
                                $composer3.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                                break;
                            }
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv4);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                            int i15 = ($changed$iv$iv$iv4 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                            int i16 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, 611242622, "C:ChatShareContent.kt#nvadn7");
                            $composer3.startReplaceGroup(1266643493);
                            ComposerKt.sourceInformation($composer3, "*182@9516L228");
                            it = list3.iterator();
                            while (it.hasNext()) {
                                ChatShareTableChunk chunk2 = it.next();
                                String text2 = chunk2.getText();
                                Iterator<ChatShareTableChunk> it4 = it;
                                Modifier modifier6 = Modifier.Companion;
                                float $this$dp$iv3 = chunk2.getWidthDp();
                                StreamingMarkdownTextKt.MarkdownBlock(text2, false, SizeKt.width-3ABfNKs(modifier6, Dp.constructor-impl($this$dp$iv3)), (TextShardId) null, $composer3, 48, 8);
                                it = it4;
                            }
                            $composer3.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endReplaceGroup();
                        } else {
                            $composer3.startReplaceGroup(-1183322043);
                            ComposerKt.sourceInformation($composer3, "190@9838L294");
                            Arrangement arrangement2 = Arrangement.INSTANCE;
                            float $this$dp$iv4 = Dp.constructor-impl(2.0f);
                            Arrangement.Vertical verticalArrangement$iv4 = arrangement2.spacedBy-0680j_4($this$dp$iv4);
                            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Modifier modifier$iv5 = Modifier.Companion;
                            Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getStart();
                            MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                            int $changed$iv$iv5 = (48 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                            CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
                            factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer3.startReusableNode();
                            if ($composer3.getInserting()) {
                                factory$iv$iv$iv3 = factory$iv$iv$iv2;
                                $composer3.createNode(factory$iv$iv$iv3);
                            } else {
                                factory$iv$iv$iv3 = factory$iv$iv$iv2;
                                $composer3.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                                break;
                            }
                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv5);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                            int i17 = ($changed$iv$iv$iv5 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
                            int i18 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, 611719247, "C:ChatShareContent.kt#nvadn7");
                            $composer3.startReplaceGroup(1266658868);
                            ComposerKt.sourceInformation($composer3, "*192@10030L54");
                            while (r0.hasNext()) {
                                StreamingMarkdownTextKt.MarkdownBlock(fragment, false, (Modifier) null, (TextShardId) null, $composer3, 48, 12);
                            }
                            $composer3.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endReplaceGroup();
                        }
                        Unit unit14 = Unit.INSTANCE;
                        Unit unit15 = Unit.INSTANCE;
                    }
                    $composer3.endReplaceGroup();
                    $composer2 = $composer3;
                    break;
                case 4:
                    $composer3.startReplaceGroup(-692894395);
                    ComposerKt.sourceInformation($composer3, "*198@10278L64");
                    block2 = ChatShareContent.INSTANCE.block(cell, message);
                    if (block2 != null) {
                        ChatAssistantMessageUIKt.ThinkingBlock(block2, false, true, $composer3, 432, 0);
                        Unit unit16 = Unit.INSTANCE;
                        Unit unit17 = Unit.INSTANCE;
                    }
                    $composer3.endReplaceGroup();
                    list3 = list3;
                    $composer2 = $composer3;
                    break;
                case 5:
                    $composer3.startReplaceGroup(-692694011);
                    ComposerKt.sourceInformation($composer3, "");
                    block3 = ChatShareContent.INSTANCE.block(cell, message);
                    if (block3 != null) {
                        i2 = 0;
                        $this$filter$iv = message.getToolBlocks();
                        $i$f$filter = 0;
                        destination$iv$iv = new ArrayList();
                        while (r19.hasNext()) {
                            int i19 = i2;
                            it2 = (AssistantBlock) element$iv$iv;
                            Iterable $this$filter$iv3 = $this$filter$iv;
                            int $i$f$filter3 = $i$f$filter;
                            if (Intrinsics.areEqual(it2.getKind(), "tool_use")) {
                                destination$iv$iv.add(element$iv$iv);
                            }
                            i2 = i19;
                            $this$filter$iv = $this$filter$iv3;
                            $i$f$filter = $i$f$filter3;
                        }
                        toolBlocks = (List) destination$iv$iv;
                        $composer3.startReplaceGroup(-176694875);
                        ComposerKt.sourceInformation($composer3, "203@10629L27");
                        if (HelperRunner.INSTANCE.isSubAgentToolName(block3.getToolName())) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        $composer3.endReplaceGroup();
                        if (z2) {
                            $composer3.startReplaceGroup(-176691266);
                            ComposerKt.sourceInformation($composer3, "204@10692L47");
                            ChatAssistantMessageUIKt.ToolCallPill(block3, toolBlocks, (Function0) null, (Function0) null, (Function1) null, (Function1) null, (Function0) null, (Function0) null, (Function0) null, 0, $composer3, 0, 1020);
                            $composer3.endReplaceGroup();
                        } else if (HelperRunner.INSTANCE.isSubAgentToolName(block3.getToolName())) {
                            $composer3.startReplaceGroup(-176686688);
                            ComposerKt.sourceInformation($composer3, "206@10881L2,206@10835L49");
                            $composer3.startReplaceGroup(-176685263);
                            ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareContent.kt#9igjgp");
                            it$iv2 = $composer3.rememberedValue();
                            if (it$iv2 == Composer.Companion.getEmpty()) {
                                Object value$iv4 = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareContentKt$$ExternalSyntheticLambda1
                                    public final Object invoke(Object obj) {
                                        return ChatShareContentKt.ChatShareCellContent$lambda$11$lambda$10$lambda$9$lambda$8((String) obj);
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv4);
                                it$iv2 = value$iv4;
                            }
                            $composer3.endReplaceGroup();
                            HelperUiKt.HelperToolBlock(block3, (Function1) it$iv2, (Function0) null, (Function0) null, (Function0) null, (Modifier) null, $composer3, 48, 60);
                            $composer3.endReplaceGroup();
                        } else {
                            $composer3.startReplaceGroup(-176684194);
                            ComposerKt.sourceInformation($composer3, "207@10913L47");
                            ChatAssistantMessageUIKt.ToolCallPill(block3, toolBlocks, (Function0) null, (Function0) null, (Function1) null, (Function1) null, (Function0) null, (Function0) null, (Function0) null, 0, $composer3, 0, 1020);
                            $composer3.endReplaceGroup();
                        }
                        Unit unit18 = Unit.INSTANCE;
                        Unit unit19 = Unit.INSTANCE;
                    }
                    $composer3.endReplaceGroup();
                    list3 = list3;
                    $composer2 = $composer3;
                    break;
                case 6:
                    $composer3.startReplaceGroup(1224601778);
                    ComposerKt.sourceInformation($composer3, "211@11099L66");
                    String error2 = message.getError();
                    ChatAssistantMessageUIKt.InlineErrorBanner(error2 != null ? error2 : "", (Function0) null, $composer3, 48, 0);
                    $composer3.endReplaceGroup();
                    Unit unit110 = Unit.INSTANCE;
                    list3 = list3;
                    $composer2 = $composer3;
                    break;
                default:
                    $composer3.startReplaceGroup(1224522335);
                    $composer3.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            list2 = list3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier7 = modifier3;
            final List<ChatShareTableChunk> list4 = list2;
            final boolean z3 = precededByUser2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.share.ChatShareContentKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatShareContentKt.ChatShareCellContent$lambda$12(cell, message, modifier7, list4, z3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatShareCellContent$lambda$11$lambda$10$lambda$9$lambda$8(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static final ChatShareRequest buildChatShareRequest(ChatViewModel viewModel, String messageId, String newChatTitle, Context context) {
        String it;
        ChatShareUnit chatShareUnitUnitContaining;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(newChatTitle, "newChatTitle");
        Intrinsics.checkNotNullParameter(context, "context");
        List<ChatMessage> listMergeStreamingOverlay = ChatFlatItemsKt.mergeStreamingOverlay((List) viewModel.getUiMessages().getValue(), (Map) viewModel.getStreamingById().getValue());
        List<ChatShareCell> listCells = ChatShareContent.INSTANCE.cells(listMergeStreamingOverlay, ((ThinkingLevel) viewModel.getThinkingLevel().getValue()).isEnabled());
        if (listCells.isEmpty()) {
            return null;
        }
        ChatShareUnits chatShareUnits = ChatShareUnits.INSTANCE;
        List<ChatMessage> $this$map$iv = listMergeStreamingOverlay;
        ChatShareContent chatShareContent = ChatShareContent.INSTANCE;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ChatMessage p0 = (ChatMessage) item$iv$iv;
            destination$iv$iv.add(chatShareContent.source(p0));
        }
        String id = (messageId == null || (it = StringsKt.substringBefore$default(messageId, '#', (String) null, 2, (Object) null)) == null || (chatShareUnitUnitContaining = ChatShareUnits.INSTANCE.unitContaining(it, chatShareUnits.group((List) destination$iv$iv))) == null) ? null : chatShareUnitUnitContaining.getId();
        String unit = id;
        String title = StringsKt.trim((String) viewModel.getSessionTitle().getValue()).toString();
        Set<String> setRoundSelection = ChatShareCells.INSTANCE.roundSelection(unit, listCells);
        String str = ((title.length() == 0) || Intrinsics.areEqual(title, "New Chat")) ? newChatTitle : title;
        String string = StringsKt.trim((String) viewModel.getModelName().getValue()).toString();
        return new ChatShareRequest(listCells, listMergeStreamingOverlay, setRoundSelection, str, string.length() == 0 ? null : string, new AnonymousClass2(context, null));
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.share.ChatShareContentKt$buildChatShareRequest$2, reason: invalid class name */
    /* JADX INFO: compiled from: ChatShareContent.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "covered", "", "Lcom/openminis/app/ui/chat/ChatMessage;"}, k = 3, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.share.ChatShareContentKt$buildChatShareRequest$2", f = "ChatShareContent.kt", i = {}, l = {244}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<List<? extends ChatMessage>, Continuation<? super Long>, Object> {
        final /* synthetic */ Context $context;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass2 = new AnonymousClass2(this.$context, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(List<ChatMessage> list, Continuation<? super Long> continuation) {
            return create(list, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    List covered = (List) this.L$0;
                    Context applicationContext = this.$context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    this.label = 1;
                    Object objChatShareFirstMessageDate = ChatShareContentKt.chatShareFirstMessageDate(applicationContext, covered, (Continuation) this);
                    return objChatShareFirstMessageDate == coroutine_suspended ? coroutine_suspended : objChatShareFirstMessageDate;
                case VoiceCorrectionDb.SCHEMA_VERSION /* 1 */:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object chatShareFirstMessageDate(Context appContext, List<ChatMessage> list, Continuation<? super Long> continuation) {
        AnonymousClass1 anonymousClass1;
        ChatMessage first;
        ChatRepository chatRepositoryOrNull;
        ChatDao dao;
        Object objWithContext;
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
                first = (ChatMessage) CollectionsKt.firstOrNull(list);
                if (first == null) {
                    return null;
                }
                List ids = CollectionsKt.distinct(CollectionsKt.plus(CollectionsKt.listOf(StringsKt.substringBefore$default(first.getId(), '#', (String) null, 2, (Object) null)), first.getSourceDbIds()));
                MinisApp minisApp = appContext instanceof MinisApp ? (MinisApp) appContext : null;
                if (minisApp == null || (chatRepositoryOrNull = minisApp.getChatRepositoryOrNull()) == null || (dao = chatRepositoryOrNull.getDao$app_githubDebug()) == null) {
                    return first.getCompletedAt();
                }
                CoroutineContext io = Dispatchers.getIO();
                C00592 c00592 = new C00592(dao, ids, null);
                anonymousClass1.L$0 = first;
                anonymousClass1.label = 1;
                objWithContext = BuildersKt.withContext(io, c00592, anonymousClass1);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case VoiceCorrectionDb.SCHEMA_VERSION /* 1 */:
                ChatMessage first2 = (ChatMessage) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                first = first2;
                objWithContext = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Long l = (Long) objWithContext;
        if (l != null) {
            return l;
        }
        return first.getCompletedAt();
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.share.ChatShareContentKt$chatShareFirstMessageDate$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatShareContent.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.share.ChatShareContentKt$chatShareFirstMessageDate$2", f = "ChatShareContent.kt", i = {}, l = {261}, m = "invokeSuspend", n = {}, s = {})
    static final class C00592 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {
        final /* synthetic */ ChatDao $dao;
        final /* synthetic */ List<String> $ids;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00592(ChatDao chatDao, List<String> list, Continuation<? super C00592> continuation) {
            super(2, continuation);
            this.$dao = chatDao;
            this.$ids = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> c00592 = new C00592(this.$dao, this.$ids, continuation);
            c00592.L$0 = obj;
            return c00592;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Long> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        ChatDao chatDao = this.$dao;
                        List<String> list = this.$ids;
                        Result.Companion companion = Result.Companion;
                        this.label = 1;
                        Object objEarliestCreatedAt = chatDao.earliestCreatedAt(list, this);
                        if (objEarliestCreatedAt == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = objEarliestCreatedAt;
                        break;
                    case VoiceCorrectionDb.SCHEMA_VERSION /* 1 */:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    $result = Result.constructor-impl((Long) $result);
                } catch (Throwable th) {
                    th = th;
                    $result = $result;
                    Result.Companion companion2 = Result.Companion;
                    $result = Result.constructor-impl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
            }
            if (Result.isFailure-impl($result)) {
                return null;
            }
            return $result;
        }
    }
}
