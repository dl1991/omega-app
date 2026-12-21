package com.openminis.app.ui.chat.share;

import android.content.Context;
import android.util.Base64;
import android.view.View;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.speech.correction.VoiceCorrectionDb;
import com.openminis.app.ui.chat.ChatFlatItemsKt;
import com.openminis.app.ui.chat.ChatMessage;
import com.openminis.app.ui.chat.ChatViewModel;
import com.openminis.app.ui.chat.StreamingMarkdownTextKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: ChatShareDebug.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes31.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00010\u0007H\u0001¢\u0006\u0002\u0010\b\u001a.\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0082@¢\u0006\u0002\u0010\u0010¨\u0006\u0011²\u0006\u0018\u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00010\u0007X\u008a\u0084\u0002"}, d2 = {"ChatShareDebugHost", "", "sessionId", "", "viewModel", "Lcom/openminis/app/ui/chat/ChatViewModel;", "openPicker", "Lkotlin/Function1;", "(Ljava/lang/String;Lcom/openminis/app/ui/chat/ChatViewModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "debugRender", "Lorg/json/JSONObject;", "params", "renderer", "Lcom/openminis/app/ui/chat/share/ChatExportRenderer;", "context", "Landroid/content/Context;", "(Lcom/openminis/app/ui/chat/ChatViewModel;Lorg/json/JSONObject;Lcom/openminis/app/ui/chat/share/ChatExportRenderer;Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug", "open"}, k = 2, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
public final class ChatShareDebugKt {

    /* JADX INFO: compiled from: ChatShareDebug.kt */
    @Metadata(k = 3, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ChatShareCell.Kind.values().length];
            try {
                iArr[ChatShareCell.Kind.TOOL.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ChatShareCell.Kind.THINKING.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.share.ChatShareDebugKt$debugRender$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatShareDebug.kt */
    @Metadata(k = 3, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.share.ChatShareDebugKt", f = "ChatShareDebug.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, VoiceCorrectionDb.SCHEMA_VERSION, VoiceCorrectionDb.SCHEMA_VERSION, VoiceCorrectionDb.SCHEMA_VERSION, VoiceCorrectionDb.SCHEMA_VERSION}, l = {121, 123}, m = "debugRender", n = {"params", "renderer", "messages", "unitIds", "groups", "options", ChatSearchUnits.TITLE, "started", "params", "unitIds", "groups", "started"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "J$0", "L$0", "L$1", "L$2", "J$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatShareDebugKt.debugRender(null, null, null, null, (Continuation) this);
        }
    }

    private static final Unit ChatShareDebugHost$lambda$0(String str, ChatViewModel chatViewModel, Function1 function1, int i, Composer composer, int i2) {
        ChatShareDebugHost(str, chatViewModel, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatShareDebugHost$lambda$6(String str, ChatViewModel chatViewModel, Function1 function1, int i, Composer composer, int i2) {
        ChatShareDebugHost(str, chatViewModel, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ChatShareDebugHost(final String sessionId, final ChatViewModel viewModel, final Function1<? super String, Unit> function1, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(function1, "openPicker");
        Composer $composer2 = $composer.startRestartGroup(-1971318013);
        ComposerKt.sourceInformation($composer2, "C(ChatShareDebugHost)P(1,2)45@2008L7,46@2033L28,47@2080L27,48@2124L32,49@2189L123,49@2161L151,53@2354L1024,53@2317L1061:ChatShareDebug.kt#nvadn7");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(sessionId) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(viewModel) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1971318013, $dirty2, -1, "com.openminis.app.ui.chat.share.ChatShareDebugHost (ChatShareDebug.kt:43)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            View view = (View) objConsume;
            CompositionContext parent = ComposablesKt.rememberCompositionContext($composer2, 0);
            Function2 prewarm = StreamingMarkdownTextKt.rememberMarkdownPrewarmer($composer2, 0);
            State open$delegate = SnapshotStateKt.rememberUpdatedState(function1, $composer2, ($dirty2 >> 6) & 14);
            $composer2.startReplaceGroup(1378462224);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatShareDebug.kt#9igjgp");
            boolean invalid$iv = ($dirty2 & 14) == 4;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareDebugKt$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return ChatShareDebugKt.ChatShareDebugHost$lambda$4$lambda$3(sessionId, (DisposableEffectScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            EffectsKt.DisposableEffect(sessionId, (Function1) it$iv, $composer2, $dirty2 & 14);
            $composer2.startReplaceGroup(1378468405);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatShareDebug.kt#9igjgp");
            boolean invalid$iv2 = (($dirty2 & 14) == 4) | $composer2.changedInstance(viewModel) | $composer2.changed(open$delegate) | $composer2.changedInstance(view) | $composer2.changedInstance(parent) | $composer2.changedInstance(prewarm);
            Object value$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || value$iv2 == Composer.Companion.getEmpty()) {
                value$iv2 = new ChatShareDebugKt$ChatShareDebugHost$3$1(sessionId, viewModel, view, parent, prewarm, open$delegate, null);
                $composer2.updateRememberedValue(value$iv2);
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(sessionId, viewModel, (Function2) value$iv2, $composer2, ($dirty2 & 14) | ($dirty2 & 112));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.share.ChatShareDebugKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return ChatShareDebugKt.ChatShareDebugHost$lambda$6(sessionId, viewModel, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function1<String, Unit> ChatShareDebugHost$lambda$1(State<? extends Function1<? super String, Unit>> state) {
        Object thisObj$iv = state.getValue();
        return (Function1) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult ChatShareDebugHost$lambda$4$lambda$3(final String $sessionId, DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        ChatShareDebugBridge.INSTANCE.getOnScreen().add($sessionId);
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.chat.share.ChatShareDebugKt$ChatShareDebugHost$lambda$4$lambda$3$$inlined$onDispose$1
            public void dispose() {
                ChatShareDebugBridge.INSTANCE.getOnScreen().remove($sessionId);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x0385  */
    /* JADX WARN: Code duplicated, block: B:104:0x0405 A[LOOP:0: B:102:0x03ff->B:104:0x0405, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:107:0x044d  */
    /* JADX WARN: Code duplicated, block: B:53:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code duplicated, block: B:99:0x0384 A[RETURN] */
    public static final Object debugRender(ChatViewModel viewModel, JSONObject params, ChatExportRenderer renderer, Context context, Continuation<? super JSONObject> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        List<List<ChatShareCell>> listRenderGroups;
        String str;
        Object objChatShareFirstMessageDate;
        Object $result;
        String title;
        ChatExportOptions options;
        long started;
        ChatExportRenderer renderer2;
        List<ChatMessage> list;
        JSONObject params2;
        List unitIds;
        Object obj;
        int $i$f$mapNotNull;
        Object element$iv;
        boolean z;
        boolean z2;
        Collection destination$iv$iv;
        Object objRender;
        List<List<ChatShareCell>> list2;
        List unitIds2;
        JSONObject params3;
        ChatExportRenderer.Result result;
        JSONObject $this$debugRender_u24lambda_u2420;
        Collection destination$iv$iv2;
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
        Object $result2 = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result2);
                List<ChatMessage> listMergeStreamingOverlay = ChatFlatItemsKt.mergeStreamingOverlay((List) viewModel.getUiMessages().getValue(), (Map) viewModel.getStreamingById().getValue());
                List<ChatShareCell> listCells = ChatShareContent.INSTANCE.cells(listMergeStreamingOverlay, ((ThinkingLevel) viewModel.getThinkingLevel().getValue()).isEnabled());
                List<ChatShareCell> $this$fold$iv = listCells;
                List arrayList = new ArrayList();
                for (Object element$iv2 : $this$fold$iv) {
                    ChatShareCell c = (ChatShareCell) element$iv2;
                    List acc = arrayList;
                    if (!Intrinsics.areEqual(CollectionsKt.lastOrNull(acc), c.getUnitId())) {
                        acc.add(c.getUnitId());
                    }
                    arrayList = acc;
                }
                List unitIds3 = arrayList;
                Ref.ObjectRef units = new Ref.ObjectRef();
                units.element = unitIds3;
                JSONArray arr = params.optJSONArray("unitIndexes");
                if (arr != null) {
                    Iterable $this$forEach$iv$iv$iv = RangesKt.until(0, arr.length());
                    Collection destination$iv$iv3 = new ArrayList();
                    IntIterator it = $this$forEach$iv$iv$iv.iterator();
                    while (it.hasNext()) {
                        int it2 = it.nextInt();
                        String str2 = (String) CollectionsKt.getOrNull(unitIds3, arr.optInt(it2, -1));
                        if (str2 != null) {
                            destination$iv$iv = destination$iv$iv3;
                            destination$iv$iv.add(str2);
                        } else {
                            destination$iv$iv = destination$iv$iv3;
                        }
                        destination$iv$iv3 = destination$iv$iv;
                        arr = arr;
                    }
                    units.element = (List) destination$iv$iv3;
                } else {
                    Integer numBoxInt = Boxing.boxInt(params.optInt("lastUnits", 0));
                    int it3 = numBoxInt.intValue();
                    int it4 = it3 > 0 ? 1 : 0;
                    if (it4 == 0) {
                        numBoxInt = null;
                    }
                    if (numBoxInt != null) {
                        int it5 = numBoxInt.intValue();
                        units.element = CollectionsKt.takeLast(unitIds3, it5);
                    }
                }
                boolean includeTools = params.optBoolean("includeToolCalls", false);
                boolean includeThinking = params.optBoolean("includeThinking", false);
                Set wanted = CollectionsKt.toSet((Iterable) units.element);
                List<ChatShareCell> $this$filterTo$iv$iv = listCells;
                Collection destination$iv$iv4 = new ArrayList();
                for (Object element$iv$iv : $this$filterTo$iv$iv) {
                    ChatShareCell cell = (ChatShareCell) element$iv$iv;
                    boolean includeTools2 = includeTools;
                    if (wanted.contains(cell.getUnitId())) {
                        switch (WhenMappings.$EnumSwitchMapping$0[cell.getKind().ordinal()]) {
                            case VoiceCorrectionDb.SCHEMA_VERSION /* 1 */:
                                z2 = includeTools2;
                                break;
                            case 2:
                                z2 = includeThinking;
                                break;
                            default:
                                z2 = true;
                                break;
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
                        destination$iv$iv4.add(element$iv$iv);
                    }
                    includeTools = includeTools2;
                }
                Iterable $this$map$iv = (List) destination$iv$iv4;
                Collection destination$iv$iv5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    ChatShareCell it6 = (ChatShareCell) item$iv$iv;
                    destination$iv$iv5.add(it6.getId());
                }
                listRenderGroups = ChatShareCells.INSTANCE.renderGroups(listCells, CollectionsKt.toSet((List) destination$iv$iv5));
                ChatExportOptions options2 = new ChatExportOptions(Intrinsics.areEqual(params.optString("format"), "pdf") ? ChatExportOptions.Format.PDF : ChatExportOptions.Format.IMAGE, params.optBoolean("wideLayout", false), params.optBoolean("dark", false), params.optBoolean("adaptiveTables", false));
                String strOptString = params.optString(ChatSearchUnits.TITLE);
                if (strOptString.length() == 0) {
                    strOptString = "Debug Export";
                }
                String title2 = strOptString;
                long started2 = System.currentTimeMillis();
                Iterable<ChatShareCell> $this$forEach$iv$iv$iv2 = CollectionsKt.flatten(listRenderGroups);
                int $i$f$mapNotNull2 = 0;
                Collection destination$iv$iv6 = new ArrayList();
                for (ChatShareCell c2 : $this$forEach$iv$iv$iv2) {
                    List<ChatMessage> $this$firstOrNull$iv = listMergeStreamingOverlay;
                    Iterator it7 = $this$firstOrNull$iv.iterator();
                    while (true) {
                        if (it7.hasNext()) {
                            element$iv = it7.next();
                            ChatMessage it8 = (ChatMessage) element$iv;
                            $i$f$mapNotNull = $i$f$mapNotNull2;
                            obj = coroutine_suspended;
                            if (!Intrinsics.areEqual(it8.getId(), c2.getMessageId())) {
                                $i$f$mapNotNull2 = $i$f$mapNotNull;
                                coroutine_suspended = obj;
                            }
                        } else {
                            obj = coroutine_suspended;
                            $i$f$mapNotNull = $i$f$mapNotNull2;
                            element$iv = null;
                        }
                    }
                    ChatMessage chatMessage = (ChatMessage) element$iv;
                    if (chatMessage != null) {
                        destination$iv$iv6.add(chatMessage);
                    }
                    $i$f$mapNotNull2 = $i$f$mapNotNull;
                    coroutine_suspended = obj;
                }
                Object obj2 = coroutine_suspended;
                List covered = (List) destination$iv$iv6;
                String string = StringsKt.trim((String) viewModel.getModelName().getValue()).toString();
                if (string.length() == 0) {
                    string = null;
                }
                str = string;
                anonymousClass1.L$0 = params;
                anonymousClass1.L$1 = renderer;
                anonymousClass1.L$2 = listMergeStreamingOverlay;
                anonymousClass1.L$3 = unitIds3;
                anonymousClass1.L$4 = listRenderGroups;
                anonymousClass1.L$5 = options2;
                anonymousClass1.L$6 = title2;
                anonymousClass1.L$7 = str;
                anonymousClass1.J$0 = started2;
                anonymousClass1.label = 1;
                objChatShareFirstMessageDate = ChatShareContentKt.chatShareFirstMessageDate(context, covered, anonymousClass1);
                $result = obj2;
                if (objChatShareFirstMessageDate == $result) {
                    return $result;
                }
                title = title2;
                options = options2;
                started = started2;
                renderer2 = renderer;
                list = listMergeStreamingOverlay;
                params2 = params;
                unitIds = unitIds3;
                List<String> listChatExportSubtitle$default = ChatExportHeaderKt.chatExportSubtitle$default(str, (Long) objChatShareFirstMessageDate, null, 4, null);
                Intrinsics.checkNotNull(title);
                Function2<? super Integer, ? super Integer, Unit> function2 = new Function2() { // from class: com.openminis.app.ui.chat.share.ChatShareDebugKt$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj3, Object obj4) {
                        return ChatShareDebugKt.debugRender$lambda$18(((Integer) obj3).intValue(), ((Integer) obj4).intValue());
                    }
                };
                anonymousClass1.L$0 = params2;
                anonymousClass1.L$1 = unitIds;
                anonymousClass1.L$2 = listRenderGroups;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = null;
                anonymousClass1.L$5 = null;
                anonymousClass1.L$6 = null;
                anonymousClass1.L$7 = null;
                anonymousClass1.J$0 = started;
                anonymousClass1.label = 2;
                objRender = renderer2.render(listRenderGroups, list, title, listChatExportSubtitle$default, options, function2, anonymousClass1);
                if (objRender == $result) {
                    return $result;
                }
                list2 = listRenderGroups;
                unitIds2 = unitIds;
                params3 = params2;
                result = (ChatExportRenderer.Result) objRender;
                $this$debugRender_u24lambda_u2420 = new JSONObject();
                $this$debugRender_u24lambda_u2420.put("path", result.getFile().getAbsolutePath());
                $this$debugRender_u24lambda_u2420.put("bytes", result.getFile().length());
                $this$debugRender_u24lambda_u2420.put("width", result.getWidth());
                $this$debugRender_u24lambda_u2420.put("height", result.getHeight());
                $this$debugRender_u24lambda_u2420.put("scale", result.getScale());
                $this$debugRender_u24lambda_u2420.put("pages", result.getPageCount());
                $this$debugRender_u24lambda_u2420.put("units", result.getUnits());
                $this$debugRender_u24lambda_u2420.put("totalUnits", unitIds2.size());
                Iterable $this$map$iv2 = CollectionsKt.flatten(list2);
                destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                for (Object item$iv$iv2 : $this$map$iv2) {
                    ChatShareCell it9 = (ChatShareCell) item$iv$iv2;
                    AnonymousClass1 anonymousClass2 = anonymousClass1;
                    String lowerCase = it9.getKind().name().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    destination$iv$iv2.add(lowerCase);
                    anonymousClass1 = anonymousClass2;
                }
                $this$debugRender_u24lambda_u2420.put("cells", new JSONArray(destination$iv$iv2));
                $this$debugRender_u24lambda_u2420.put("ms", System.currentTimeMillis() - started);
                if (params3.optBoolean("inline", false) && result.getFile().length() <= 8388608) {
                    $this$debugRender_u24lambda_u2420.put("base64", Base64.encodeToString(FilesKt.readBytes(result.getFile()), 2));
                }
                return $this$debugRender_u24lambda_u2420;
            case VoiceCorrectionDb.SCHEMA_VERSION /* 1 */:
                long started3 = anonymousClass1.J$0;
                str = (String) anonymousClass1.L$7;
                String title3 = (String) anonymousClass1.L$6;
                ChatExportOptions options3 = (ChatExportOptions) anonymousClass1.L$5;
                List<List<ChatShareCell>> list3 = (List) anonymousClass1.L$4;
                List unitIds4 = (List) anonymousClass1.L$3;
                List<ChatMessage> list4 = (List) anonymousClass1.L$2;
                ChatExportRenderer renderer3 = (ChatExportRenderer) anonymousClass1.L$1;
                JSONObject params4 = (JSONObject) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result2);
                title = title3;
                options = options3;
                listRenderGroups = list3;
                renderer2 = renderer3;
                list = list4;
                params2 = params4;
                unitIds = unitIds4;
                $result = coroutine_suspended;
                started = started3;
                objChatShareFirstMessageDate = $result2;
                List<String> listChatExportSubtitle$default2 = ChatExportHeaderKt.chatExportSubtitle$default(str, (Long) objChatShareFirstMessageDate, null, 4, null);
                Intrinsics.checkNotNull(title);
                Function2<? super Integer, ? super Integer, Unit> function3 = new Function2() { // from class: com.openminis.app.ui.chat.share.ChatShareDebugKt$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj3, Object obj4) {
                        return ChatShareDebugKt.debugRender$lambda$18(((Integer) obj3).intValue(), ((Integer) obj4).intValue());
                    }
                };
                anonymousClass1.L$0 = params2;
                anonymousClass1.L$1 = unitIds;
                anonymousClass1.L$2 = listRenderGroups;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = null;
                anonymousClass1.L$5 = null;
                anonymousClass1.L$6 = null;
                anonymousClass1.L$7 = null;
                anonymousClass1.J$0 = started;
                anonymousClass1.label = 2;
                objRender = renderer2.render(listRenderGroups, list, title, listChatExportSubtitle$default2, options, function3, anonymousClass1);
                if (objRender == $result) {
                    return $result;
                }
                list2 = listRenderGroups;
                unitIds2 = unitIds;
                params3 = params2;
                result = (ChatExportRenderer.Result) objRender;
                $this$debugRender_u24lambda_u2420 = new JSONObject();
                $this$debugRender_u24lambda_u2420.put("path", result.getFile().getAbsolutePath());
                $this$debugRender_u24lambda_u2420.put("bytes", result.getFile().length());
                $this$debugRender_u24lambda_u2420.put("width", result.getWidth());
                $this$debugRender_u24lambda_u2420.put("height", result.getHeight());
                $this$debugRender_u24lambda_u2420.put("scale", result.getScale());
                $this$debugRender_u24lambda_u2420.put("pages", result.getPageCount());
                $this$debugRender_u24lambda_u2420.put("units", result.getUnits());
                $this$debugRender_u24lambda_u2420.put("totalUnits", unitIds2.size());
                Iterable $this$map$iv3 = CollectionsKt.flatten(list2);
                destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
                while (r10.hasNext()) {
                    ChatShareCell it10 = (ChatShareCell) item$iv$iv2;
                    AnonymousClass1 anonymousClass3 = anonymousClass1;
                    String lowerCase2 = it10.getKind().name().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    destination$iv$iv2.add(lowerCase2);
                    anonymousClass1 = anonymousClass3;
                }
                $this$debugRender_u24lambda_u2420.put("cells", new JSONArray(destination$iv$iv2));
                $this$debugRender_u24lambda_u2420.put("ms", System.currentTimeMillis() - started);
                if (params3.optBoolean("inline", false)) {
                    $this$debugRender_u24lambda_u2420.put("base64", Base64.encodeToString(FilesKt.readBytes(result.getFile()), 2));
                }
                return $this$debugRender_u24lambda_u2420;
            case 2:
                long started4 = anonymousClass1.J$0;
                list2 = (List) anonymousClass1.L$2;
                unitIds2 = (List) anonymousClass1.L$1;
                params3 = (JSONObject) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result2);
                started = started4;
                objRender = $result2;
                result = (ChatExportRenderer.Result) objRender;
                $this$debugRender_u24lambda_u2420 = new JSONObject();
                $this$debugRender_u24lambda_u2420.put("path", result.getFile().getAbsolutePath());
                $this$debugRender_u24lambda_u2420.put("bytes", result.getFile().length());
                $this$debugRender_u24lambda_u2420.put("width", result.getWidth());
                $this$debugRender_u24lambda_u2420.put("height", result.getHeight());
                $this$debugRender_u24lambda_u2420.put("scale", result.getScale());
                $this$debugRender_u24lambda_u2420.put("pages", result.getPageCount());
                $this$debugRender_u24lambda_u2420.put("units", result.getUnits());
                $this$debugRender_u24lambda_u2420.put("totalUnits", unitIds2.size());
                Iterable $this$map$iv4 = CollectionsKt.flatten(list2);
                destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10));
                while (r10.hasNext()) {
                    ChatShareCell it11 = (ChatShareCell) item$iv$iv2;
                    AnonymousClass1 anonymousClass4 = anonymousClass1;
                    String lowerCase3 = it11.getKind().name().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                    destination$iv$iv2.add(lowerCase3);
                    anonymousClass1 = anonymousClass4;
                }
                $this$debugRender_u24lambda_u2420.put("cells", new JSONArray(destination$iv$iv2));
                $this$debugRender_u24lambda_u2420.put("ms", System.currentTimeMillis() - started);
                if (params3.optBoolean("inline", false)) {
                    $this$debugRender_u24lambda_u2420.put("base64", Base64.encodeToString(FilesKt.readBytes(result.getFile()), 2));
                }
                return $this$debugRender_u24lambda_u2420;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit debugRender$lambda$18(int i, int i2) {
        return Unit.INSTANCE;
    }
}
