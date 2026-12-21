package com.openminis.app.ui.chat;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.AddKt;
import androidx.compose.material.icons.outlined.BarChartKt;
import androidx.compose.material.icons.outlined.BookKt;
import androidx.compose.material.icons.outlined.BrushKt;
import androidx.compose.material.icons.outlined.CalculateKt;
import androidx.compose.material.icons.outlined.CalendarMonthKt;
import androidx.compose.material.icons.outlined.CodeKt;
import androidx.compose.material.icons.outlined.DescriptionKt;
import androidx.compose.material.icons.outlined.FavoriteKt;
import androidx.compose.material.icons.outlined.ForumKt;
import androidx.compose.material.icons.outlined.GridViewKt;
import androidx.compose.material.icons.outlined.LanguageKt;
import androidx.compose.material.icons.outlined.MapKt;
import androidx.compose.material.icons.outlined.PaletteKt;
import androidx.compose.material.icons.outlined.PaymentsKt;
import androidx.compose.material.icons.outlined.SettingsKt;
import androidx.compose.material.icons.outlined.TranslateKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.omegabot.ui.OmegaRadius;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.ui.settings.SubAgentsScreenKt;
import java.text.DateFormatSymbols;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: MoveToSessionSheet.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u001aO\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00030\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0007¢\u0006\u0002\u0010\u000f\u001a\u001b\u0010\u0010\u001a\u00020\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\tH\u0003¢\u0006\u0002\u0010\u0012\u001a#\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\tH\u0003¢\u0006\u0002\u0010\u0015\u001a\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u0002\u001a\u0018\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001e²\u0006\u0010\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u008a\u0084\u0002²\u0006\u0012\u0010 \u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u008a\u008e\u0002"}, d2 = {"MOVE_TO_SESSION_LIMIT", "", "MoveToSessionSheet", "", "currentSessionId", "", "chatRepository", "Lcom/openminis/app/data/repository/ChatRepository;", "onDismiss", "Lkotlin/Function0;", "onSelect", "Lkotlin/Function1;", "initialSessions", "", "Lcom/openminis/app/data/db/ChatSessionEntity;", "(Ljava/lang/String;Lcom/openminis/app/data/repository/ChatRepository;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/util/List;Landroidx/compose/runtime/Composer;II)V", "NewChatRow", "onClick", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "MoveToPickerRow", "session", "(Lcom/openminis/app/data/db/ChatSessionEntity;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "categoryStyle", "Lcom/openminis/app/ui/chat/CategoryStyle;", "category", "relativeDate", "context", "Landroid/content/Context;", "timestamp", "", "app_githubDebug", "seeded", "refreshed"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MoveToSessionSheetKt {
    private static final int MOVE_TO_SESSION_LIMIT = 50;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MoveToPickerRow$lambda$16(ChatSessionEntity chatSessionEntity, Function0 function0, int i, Composer composer, int i2) {
        MoveToPickerRow(chatSessionEntity, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MoveToSessionSheet$lambda$7(String str, ChatRepository chatRepository, Function0 function0, Function1 function1, List list, int i, int i2, Composer composer, int i3) {
        MoveToSessionSheet(str, chatRepository, function0, function1, list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NewChatRow$lambda$10(Function0 function0, int i, Composer composer, int i2) {
        NewChatRow(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MoveToSessionSheet(final String currentSessionId, final ChatRepository chatRepository, final Function0<Unit> onDismiss, final Function1<? super String, Unit> onSelect, List<ChatSessionEntity> list, Composer $composer, final int $changed, final int i) {
        List<ChatSessionEntity> list2;
        Intrinsics.checkNotNullParameter(currentSessionId, "currentSessionId");
        Intrinsics.checkNotNullParameter(chatRepository, "chatRepository");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onSelect, "onSelect");
        Composer $composer2 = $composer.startRestartGroup(-2106814240);
        ComposerKt.sourceInformation($composer2, "C(MoveToSessionSheet)P(1!1,3,4)109@5111L59,131@6336L304,139@6641L41,141@6705L59,144@6842L590,144@6809L623,158@7510L2804,158@7438L2876:MoveToSessionSheet.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(currentSessionId) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(chatRepository) : $composer2.changedInstance(chatRepository) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(onDismiss) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(onSelect) ? 2048 : 1024;
        }
        int i2 = i & 16;
        if (i2 != 0) {
            $dirty |= CpioConstants.C_ISBLK;
            list2 = list;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            list2 = list;
            $dirty |= $composer2.changedInstance(list2) ? 16384 : 8192;
        } else {
            list2 = list;
        }
        if (($dirty & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            List<ChatSessionEntity> listEmptyList = i2 != 0 ? CollectionsKt.emptyList() : list2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2106814240, $dirty, -1, "com.openminis.app.ui.chat.MoveToSessionSheet (MoveToSessionSheet.kt:108)");
            }
            SheetState sheetState = ModalBottomSheetKt.rememberModalBottomSheetState(true, null, $composer2, 6, 2);
            $composer2.startReplaceGroup(1041298807);
            ComposerKt.sourceInformation($composer2, "CC(remember):MoveToSessionSheet.kt#9igjgp");
            boolean invalid$iv = ($dirty & 14) == 4;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                final Flow<List<ChatSessionEntity>> flowObserveSessions = chatRepository.getDao().observeSessions();
                Object value$iv = (Flow) new Flow<List<? extends ChatSessionEntity>>() { // from class: com.openminis.app.ui.chat.MoveToSessionSheetKt$MoveToSessionSheet$lambda$1$$inlined$map$1

                    /* JADX INFO: renamed from: com.openminis.app.ui.chat.MoveToSessionSheetKt$MoveToSessionSheet$lambda$1$$inlined$map$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        final /* synthetic */ String $currentSessionId$inlined;
                        final /* synthetic */ FlowCollector $this_unsafeFlow;

                        /* JADX INFO: renamed from: com.openminis.app.ui.chat.MoveToSessionSheetKt$MoveToSessionSheet$lambda$1$$inlined$map$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        @DebugMetadata(c = "com.openminis.app.ui.chat.MoveToSessionSheetKt$MoveToSessionSheet$lambda$1$$inlined$map$1$2", f = "MoveToSessionSheet.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector, String str) {
                            this.$this_unsafeFlow = flowCollector;
                            this.$currentSessionId$inlined = str;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object value, Continuation $completion) {
                            AnonymousClass1 anonymousClass1;
                            if ($completion instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) $completion;
                                if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.label -= Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1($completion);
                                }
                            } else {
                                anonymousClass1 = new AnonymousClass1($completion);
                            }
                            Object $result = anonymousClass1.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (anonymousClass1.label) {
                                case 0:
                                    ResultKt.throwOnFailure($result);
                                    FlowCollector flowCollector = this.$this_unsafeFlow;
                                    List all = (List) value;
                                    Sequence sequenceAsSequence = CollectionsKt.asSequence(all);
                                    final String str = this.$currentSessionId$inlined;
                                    List all2 = SequencesKt.toList(SequencesKt.take(SequencesKt.filter(sequenceAsSequence, 
                                    /*  JADX ERROR: Method code generation error
                                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0058: INVOKE (r11v2 'all2' java.util.List A[D('all' java.util.List)]) = 
                                          (wrap kotlin.sequences.Sequence:0x0054: INVOKE 
                                          (wrap kotlin.sequences.Sequence:0x004e: INVOKE 
                                          (r7v2 'sequenceAsSequence' kotlin.sequences.Sequence)
                                          (wrap kotlin.jvm.functions.Function1<com.openminis.app.data.db.ChatSessionEntity, java.lang.Boolean>:0x0049: CONSTRUCTOR (r9v0 'str' java.lang.String A[DONT_INLINE]) A[MD:(java.lang.String):void (m), WRAPPED] (LINE:52) call: com.openminis.app.ui.chat.MoveToSessionSheetKt$MoveToSessionSheet$seeded$2$1$1.<init>(java.lang.String):void type: CONSTRUCTOR)
                                         STATIC call: kotlin.sequences.SequencesKt.filter(kotlin.sequences.Sequence, kotlin.jvm.functions.Function1):kotlin.sequences.Sequence A[MD:<T>:(kotlin.sequences.Sequence<? extends T>, kotlin.jvm.functions.Function1<? super T, java.lang.Boolean>):kotlin.sequences.Sequence<T> (m), WRAPPED] (LINE:52))
                                          (50 int)
                                         STATIC call: kotlin.sequences.SequencesKt.take(kotlin.sequences.Sequence, int):kotlin.sequences.Sequence A[MD:<T>:(kotlin.sequences.Sequence<? extends T>, int):kotlin.sequences.Sequence<T> (m), WRAPPED] (LINE:53))
                                         STATIC call: kotlin.sequences.SequencesKt.toList(kotlin.sequences.Sequence):java.util.List A[DECLARE_VAR, MD:<T>:(kotlin.sequences.Sequence<? extends T>):java.util.List<T> (m)] (LINE:54) in method: com.openminis.app.ui.chat.MoveToSessionSheetKt$MoveToSessionSheet$lambda$1$$inlined$map$1.2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object, file: classes22.dex
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:267)
                                        	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.openminis.app.ui.chat.MoveToSessionSheetKt$MoveToSessionSheet$seeded$2$1$1, state: NOT_LOADED
                                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                        	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                        	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                        	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                        	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                        	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                        	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                        	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                        	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                        	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                        	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                        	... 21 more
                                        */
                                    /*
                                        this = this;
                                        boolean r0 = r12 instanceof com.openminis.app.ui.chat.MoveToSessionSheetKt$MoveToSessionSheet$lambda$1$$inlined$map$1.AnonymousClass2.AnonymousClass1
                                        if (r0 == 0) goto L14
                                        r0 = r12
                                        com.openminis.app.ui.chat.MoveToSessionSheetKt$MoveToSessionSheet$lambda$1$$inlined$map$1$2$1 r0 = (com.openminis.app.ui.chat.MoveToSessionSheetKt$MoveToSessionSheet$lambda$1$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                                        int r1 = r0.label
                                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                        r1 = r1 & r2
                                        if (r1 == 0) goto L14
                                        int r1 = r0.label
                                        int r1 = r1 - r2
                                        r0.label = r1
                                        goto L19
                                    L14:
                                        com.openminis.app.ui.chat.MoveToSessionSheetKt$MoveToSessionSheet$lambda$1$$inlined$map$1$2$1 r0 = new com.openminis.app.ui.chat.MoveToSessionSheetKt$MoveToSessionSheet$lambda$1$$inlined$map$1$2$1
                                        r0.<init>(r12)
                                    L19:
                                        java.lang.Object r1 = r0.result
                                        java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                        int r3 = r0.label
                                        switch(r3) {
                                            case 0: goto L31;
                                            case 1: goto L2c;
                                            default: goto L24;
                                        }
                                    L24:
                                        java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                        r11.<init>(r0)
                                        throw r11
                                    L2c:
                                        r11 = 0
                                        kotlin.ResultKt.throwOnFailure(r1)
                                        goto L67
                                    L31:
                                        kotlin.ResultKt.throwOnFailure(r1)
                                        r3 = r10
                                        kotlinx.coroutines.flow.FlowCollector r4 = r3.$this_unsafeFlow
                                        r5 = 0
                                        r6 = r0
                                        kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                                        java.util.List r11 = (java.util.List) r11
                                        r6 = 0
                                        r7 = r11
                                        java.lang.Iterable r7 = (java.lang.Iterable) r7
                                        kotlin.sequences.Sequence r7 = kotlin.collections.CollectionsKt.asSequence(r7)
                                        com.openminis.app.ui.chat.MoveToSessionSheetKt$MoveToSessionSheet$seeded$2$1$1 r8 = new com.openminis.app.ui.chat.MoveToSessionSheetKt$MoveToSessionSheet$seeded$2$1$1
                                        java.lang.String r9 = r3.$currentSessionId$inlined
                                        r8.<init>(r9)
                                        kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
                                        kotlin.sequences.Sequence r3 = kotlin.sequences.SequencesKt.filter(r7, r8)
                                        r7 = 50
                                        kotlin.sequences.Sequence r3 = kotlin.sequences.SequencesKt.take(r3, r7)
                                        java.util.List r11 = kotlin.sequences.SequencesKt.toList(r3)
                                        r3 = 1
                                        r0.label = r3
                                        java.lang.Object r11 = r4.emit(r11, r0)
                                        if (r11 != r2) goto L66
                                        return r2
                                    L66:
                                        r11 = r5
                                    L67:
                                        kotlin.Unit r11 = kotlin.Unit.INSTANCE
                                        return r11
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.MoveToSessionSheetKt$MoveToSessionSheet$lambda$1$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                                }
                            }

                            @Override // kotlinx.coroutines.flow.Flow
                            public Object collect(FlowCollector<? super List<? extends ChatSessionEntity>> flowCollector, Continuation $completion) {
                                Object objCollect = flowObserveSessions.collect(new AnonymousClass2(flowCollector, currentSessionId), $completion);
                                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                            }
                        };
                        $composer2.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer2.endReplaceGroup();
                    List<ChatSessionEntity> list3 = listEmptyList;
                    State seeded$delegate = SnapshotStateKt.collectAsState((Flow) it$iv, listEmptyList, null, $composer2, ($dirty >> 9) & 112, 2);
                    $composer2.startReplaceGroup(1041310370);
                    ComposerKt.sourceInformation($composer2, "CC(remember):MoveToSessionSheet.kt#9igjgp");
                    Object it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        $composer2.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    MutableState refreshed$delegate = (MutableState) it$iv2;
                    $composer2.endReplaceGroup();
                    List<ChatSessionEntity> listMoveToSessionSheet$lambda$4 = MoveToSessionSheet$lambda$4(refreshed$delegate);
                    if (listMoveToSessionSheet$lambda$4 == null) {
                        listMoveToSessionSheet$lambda$4 = MoveToSessionSheet$lambda$2(seeded$delegate);
                    }
                    List<ChatSessionEntity> list4 = listMoveToSessionSheet$lambda$4;
                    $composer2.startReplaceGroup(1041315285);
                    ComposerKt.sourceInformation($composer2, "CC(remember):MoveToSessionSheet.kt#9igjgp");
                    boolean invalid$iv2 = (($dirty & 112) == 32 || (($dirty & 64) != 0 && $composer2.changedInstance(chatRepository))) | (($dirty & 14) == 4);
                    Object it$iv3 = $composer2.rememberedValue();
                    if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv3 = (Function2) new MoveToSessionSheetKt$MoveToSessionSheet$1$1(chatRepository, currentSessionId, refreshed$delegate, null);
                        $composer2.updateRememberedValue(value$iv3);
                        it$iv3 = value$iv3;
                    }
                    $composer2.endReplaceGroup();
                    EffectsKt.LaunchedEffect(currentSessionId, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv3, $composer2, $dirty & 14);
                    ModalBottomSheetKt.m2774ModalBottomSheetdYc4hso(onDismiss, null, sheetState, 0.0f, null, 0L, 0L, 0.0f, 0L, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1048193795, true, new AnonymousClass2(onSelect, list4), $composer2, 54), $composer2, ($dirty >> 6) & 14, 384, 4090);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    list2 = list3;
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final List<ChatSessionEntity> list5 = list2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.MoveToSessionSheetKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MoveToSessionSheetKt.MoveToSessionSheet$lambda$7(currentSessionId, chatRepository, onDismiss, onSelect, list5, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }

            private static final List<ChatSessionEntity> MoveToSessionSheet$lambda$2(State<? extends List<ChatSessionEntity>> state) {
                Object thisObj$iv = state.getValue();
                return (List) thisObj$iv;
            }

            private static final List<ChatSessionEntity> MoveToSessionSheet$lambda$4(MutableState<List<ChatSessionEntity>> mutableState) {
                MutableState<List<ChatSessionEntity>> $this$getValue$iv = mutableState;
                return $this$getValue$iv.getValue();
            }

            /* JADX INFO: renamed from: com.openminis.app.ui.chat.MoveToSessionSheetKt$MoveToSessionSheet$2, reason: invalid class name */
            /* JADX INFO: compiled from: MoveToSessionSheet.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                final /* synthetic */ Function1<String, Unit> $onSelect;
                final /* synthetic */ List<ChatSessionEntity> $sessions;

                /* JADX WARN: Multi-variable type inference failed */
                AnonymousClass2(Function1<? super String, Unit> function1, List<ChatSessionEntity> list) {
                    this.$onSelect = function1;
                    this.$sessions = list;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope ModalBottomSheet, Composer $composer, int $changed) {
                    Function0<ComposeUiNode> function0;
                    Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
                    ComposerKt.sourceInformation($composer, "C159@7520L2788:MoveToSessionSheet.kt#6dln9g");
                    if (($changed & 17) == 16 && $composer.getSkipping()) {
                        $composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1048193795, $changed, -1, "com.openminis.app.ui.chat.MoveToSessionSheet.<anonymous> (MoveToSessionSheet.kt:159)");
                    }
                    Modifier modifier$iv = PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(16), 7, null);
                    final Function1<String, Unit> function1 = this.$onSelect;
                    final List<ChatSessionEntity> list = this.$sessions;
                    ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                    int $changed$iv$iv = (6 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function0 = constructor;
                        $composer.createNode(function0);
                    } else {
                        function0 = constructor;
                        $composer.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                    int i = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i2 = ((6 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -506513323, "C161@7623L44,162@7707L10,160@7601L225,170@8151L53,169@8113L106:MoveToSessionSheet.kt#6dln9g");
                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.move_to_sheet_title, $composer, 0), PaddingKt.m836paddingVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(8)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), $composer, 48, 0, 65532);
                    $composer.startReplaceGroup(1646243802);
                    ComposerKt.sourceInformation($composer, "CC(remember):MoveToSessionSheet.kt#9igjgp");
                    boolean invalid$iv = $composer.changed(function1);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.MoveToSessionSheetKt$MoveToSessionSheet$2$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MoveToSessionSheetKt.AnonymousClass2.invoke$lambda$7$lambda$1$lambda$0(function1);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    MoveToSessionSheetKt.NewChatRow((Function0) it$iv, $composer, 0);
                    if (list.isEmpty()) {
                        $composer.startReplaceGroup(-505937437);
                        ComposerKt.sourceInformation($composer, "174@8300L44,175@8388L10,176@8453L11,173@8274L282");
                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.move_to_sheet_empty, $composer, 0), PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 48, 0, 65528);
                        $composer.endReplaceGroup();
                    } else {
                        $composer.startReplaceGroup(-505576349);
                        ComposerKt.sourceInformation($composer, "200@9959L11,201@9999L285,180@8594L1690");
                        Modifier modifierM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(16), 0.0f, 2, null), 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM())), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurface(), null, 2, null);
                        $composer.startReplaceGroup(1646303170);
                        ComposerKt.sourceInformation($composer, "CC(remember):MoveToSessionSheet.kt#9igjgp");
                        boolean invalid$iv2 = $composer.changedInstance(list) | $composer.changed(function1);
                        Object it$iv2 = $composer.rememberedValue();
                        if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.chat.MoveToSessionSheetKt$MoveToSessionSheet$2$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return MoveToSessionSheetKt.AnonymousClass2.invoke$lambda$7$lambda$6$lambda$5(list, function1, (LazyListScope) obj);
                                }
                            };
                            $composer.updateRememberedValue(value$iv2);
                            it$iv2 = value$iv2;
                        }
                        $composer.endReplaceGroup();
                        LazyDslKt.LazyColumn(modifierM260backgroundbw27NRU$default, null, null, false, null, null, null, false, null, (Function1) it$iv2, $composer, 0, 510);
                        $composer.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$7$lambda$1$lambda$0(Function1 $onSelect) {
                    $onSelect.invoke(SubAgentsScreenKt.DRAFT_AGENT_ID + UUID.randomUUID());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$7$lambda$6$lambda$5(final List $sessions, final Function1 $onSelect, LazyListScope LazyColumn) {
                    Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
                    final Function1 key$iv = new Function1() { // from class: com.openminis.app.ui.chat.MoveToSessionSheetKt$MoveToSessionSheet$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MoveToSessionSheetKt.AnonymousClass2.invoke$lambda$7$lambda$6$lambda$5$lambda$2((ChatSessionEntity) obj);
                        }
                    };
                    final Function1 contentType$iv = new Function1() { // from class: com.openminis.app.ui.chat.MoveToSessionSheetKt$MoveToSessionSheet$2$invoke$lambda$7$lambda$6$lambda$5$$inlined$items$default$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                            return invoke((ChatSessionEntity) p1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Void invoke(ChatSessionEntity chatSessionEntity) {
                            return null;
                        }
                    };
                    LazyColumn.items($sessions.size(), new Function1<Integer, Object>() { // from class: com.openminis.app.ui.chat.MoveToSessionSheetKt$MoveToSessionSheet$2$invoke$lambda$7$lambda$6$lambda$5$$inlined$items$default$2
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                            return invoke(num.intValue());
                        }

                        public final Object invoke(int index) {
                            return key$iv.invoke($sessions.get(index));
                        }
                    }, new Function1<Integer, Object>() { // from class: com.openminis.app.ui.chat.MoveToSessionSheetKt$MoveToSessionSheet$2$invoke$lambda$7$lambda$6$lambda$5$$inlined$items$default$3
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                            return invoke(num.intValue());
                        }

                        public final Object invoke(int index) {
                            return contentType$iv.invoke($sessions.get(index));
                        }
                    }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.MoveToSessionSheetKt$MoveToSessionSheet$2$invoke$lambda$7$lambda$6$lambda$5$$inlined$items$default$4
                        @Override // kotlin.jvm.functions.Function4
                        public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                            invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                            ComposerKt.sourceInformation($composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                            int $dirty = $changed;
                            if (($changed & 6) == 0) {
                                $dirty |= $composer.changed($this$items) ? 4 : 2;
                            }
                            if (($changed & 48) == 0) {
                                $dirty |= $composer.changed(it) ? 32 : 16;
                            }
                            if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                                $composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(802480018, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                            }
                            int $changed2 = $dirty & 14;
                            final ChatSessionEntity session = (ChatSessionEntity) $sessions.get(it);
                            $composer.startReplaceGroup(636420264);
                            ComposerKt.sourceInformation($composer, "C*205@10193L24,203@10091L153:MoveToSessionSheet.kt#6dln9g");
                            $composer.startReplaceGroup(1267458810);
                            ComposerKt.sourceInformation($composer, "CC(remember):MoveToSessionSheet.kt#9igjgp");
                            boolean invalid$iv = $composer.changed($onSelect) | (((($changed2 & 112) ^ 48) > 32 && $composer.changed(session)) || ($changed2 & 48) == 32);
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                final Function1 function1 = $onSelect;
                                Object value$iv = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.MoveToSessionSheetKt$MoveToSessionSheet$2$1$2$1$2$1$1
                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                        invoke2();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2() {
                                        function1.invoke(session.getId());
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            MoveToSessionSheetKt.MoveToPickerRow(session, (Function0) it$iv, $composer, ($changed2 >> 3) & 14);
                            $composer.endReplaceGroup();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }));
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Object invoke$lambda$7$lambda$6$lambda$5$lambda$2(ChatSessionEntity it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return it.getId();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void NewChatRow(final Function0<Unit> function0, Composer $composer, final int $changed) {
                Function0<ComposeUiNode> function1;
                Composer $composer2 = $composer.startRestartGroup(1665621575);
                ComposerKt.sourceInformation($composer2, "C(NewChatRow)229@11057L11,238@11527L11,230@11081L1418,266@12539L27:MoveToSessionSheet.kt#6dln9g");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
                }
                int $dirty2 = $dirty;
                if (($dirty2 & 3) != 2 || !$composer2.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1665621575, $dirty2, -1, "com.openminis.app.ui.chat.NewChatRow (MoveToSessionSheet.kt:228)");
                    }
                    long accent = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary();
                    Modifier modifier$iv$iv = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(16), 0.0f, 2, null), 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM())), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurface(), null, 2, null), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(12));
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(12));
                    ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, centerVertically, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(constructor);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                    int i = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    int i2 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 583560074, "C244@11783L427,258@12244L33,261@12389L11,257@12219L274:MoveToSessionSheet.kt#6dln9g");
                    Modifier modifier$iv = BackgroundKt.m259backgroundbw27NRU(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(40)), Color.m5201copywmQWz5c(accent, (14 & 1) != 0 ? Color.m5205getAlphaimpl(accent) : 0.18f, (14 & 2) != 0 ? Color.m5209getRedimpl(accent) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(accent) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(accent) : 0.0f), RoundedCornerShapeKt.getCircleShape());
                    Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                    int $changed$iv$iv2 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function1 = constructor2;
                        $composer2.createNode(function1);
                    } else {
                        function1 = constructor2;
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    int i4 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1022535919, "C250@12008L192:MoveToSessionSheet.kt#6dln9g");
                    IconKt.m2682Iconww6aTOc(AddKt.getAdd(Icons.Outlined.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), accent, $composer2, 432, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.new_chat, $composer2, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface(), TextUnitKt.getSp(15), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 3120, 120786);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    SpacerKt.Spacer(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer2, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.MoveToSessionSheetKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MoveToSessionSheetKt.NewChatRow$lambda$10(function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void MoveToPickerRow(final ChatSessionEntity session, final Function0<Unit> function0, Composer $composer, final int $changed) {
                Function0<ComposeUiNode> function1;
                Function0<ComposeUiNode> function2;
                Function0<ComposeUiNode> function3;
                Composer $composer2 = $composer.startRestartGroup(-989410562);
                ComposerKt.sourceInformation($composer2, "C(MoveToPickerRow)P(1)281@13006L7,282@13030L62,283@13112L81,284@13213L47,285@13265L1370:MoveToSessionSheet.kt#6dln9g");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer2.changed(session) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
                }
                int $dirty2 = $dirty;
                if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-989410562, $dirty2, -1, "com.openminis.app.ui.chat.MoveToPickerRow (MoveToSessionSheet.kt:280)");
                    }
                    ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume = $composer2.consume(localContext);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    Context context = (Context) objConsume;
                    String category = session.getCategory();
                    $composer2.startReplaceGroup(1758946060);
                    ComposerKt.sourceInformation($composer2, "CC(remember):MoveToSessionSheet.kt#9igjgp");
                    boolean invalid$iv = $composer2.changed(category);
                    Object it$iv = $composer2.rememberedValue();
                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv = categoryStyle(session.getCategory());
                        $composer2.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    CategoryStyle style = (CategoryStyle) it$iv;
                    $composer2.endReplaceGroup();
                    long updatedAt = session.getUpdatedAt();
                    $composer2.startReplaceGroup(1758948703);
                    ComposerKt.sourceInformation($composer2, "CC(remember):MoveToSessionSheet.kt#9igjgp");
                    boolean invalid$iv2 = $composer2.changed(updatedAt) | $composer2.changed(context);
                    Object it$iv2 = $composer2.rememberedValue();
                    if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv2 = relativeDate(context, session.getUpdatedAt());
                        $composer2.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    String timeText = (String) it$iv2;
                    $composer2.endReplaceGroup();
                    String untitled = StringResources_androidKt.stringResource(R.string.move_to_sheet_untitled, $composer2, 0);
                    Modifier modifier$iv$iv = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(12));
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(12));
                    ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, centerVertically, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function1 = constructor;
                        $composer2.createNode(function1);
                    } else {
                        function1 = constructor;
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                    int i = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i2 = ((432 >> 6) & 112) | 6;
                    RowScope $this$MoveToPickerRow_u24lambda_u2415 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer2, 397837514, "C293@13561L429,306@13999L630:MoveToSessionSheet.kt#6dln9g");
                    Modifier modifierM887size3ABfNKs = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(40));
                    long jM10311getColor0d7_KjU = style.m10311getColor0d7_KjU();
                    Modifier modifier$iv = BackgroundKt.m259backgroundbw27NRU(modifierM887size3ABfNKs, Color.m5201copywmQWz5c(jM10311getColor0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM10311getColor0d7_KjU) : 0.18f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM10311getColor0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM10311getColor0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM10311getColor0d7_KjU) : 0.0f), RoundedCornerShapeKt.getCircleShape());
                    Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                    int $changed$iv$iv2 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function2 = constructor2;
                        $composer2.createNode(function2);
                    } else {
                        function2 = constructor2;
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    int i4 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -2029498630, "C299@13791L189:MoveToSessionSheet.kt#6dln9g");
                    IconKt.m2682Iconww6aTOc(style.getIcon(), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), style.m10311getColor0d7_KjU(), $composer2, 432, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    Modifier modifier$iv2 = RowScope.weight$default($this$MoveToPickerRow_u24lambda_u2415, Modifier.INSTANCE, 1.0f, false, 2, null);
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(2));
                    ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    int $changed$iv$iv3 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $i$f$Column = $changed$iv$iv3 << 6;
                    int $changed$iv$iv$iv3 = ($i$f$Column & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function3 = constructor3;
                        $composer2.createNode(function3);
                    } else {
                        function3 = constructor3;
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer2);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i6 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -2029146315, "C314@14315L11,310@14137L294,321@14555L11,318@14444L175:MoveToSessionSheet.kt#6dln9g");
                    String title = session.getTitle();
                    TextKt.m3225Text4IGK_g(title == null ? untitled : title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface(), TextUnitKt.getSp(15), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 3120, 120786);
                    TextKt.m3225Text4IGK_g(timeText, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutline(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 3072, 122866);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.MoveToSessionSheetKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MoveToSessionSheetKt.MoveToPickerRow$lambda$16(session, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            private static final CategoryStyle categoryStyle(String category) {
                String lowerCase;
                if (category != null) {
                    lowerCase = category.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                } else {
                    lowerCase = null;
                }
                if (lowerCase != null) {
                    switch (lowerCase.hashCode()) {
                        case -1854767153:
                            if (lowerCase.equals("support")) {
                                return new CategoryStyle(SettingsKt.getSettings(Icons.Outlined.INSTANCE), ColorKt.Color(4287326484L), null);
                            }
                            break;
                        case -1840647503:
                            if (lowerCase.equals("translation")) {
                                return new CategoryStyle(TranslateKt.getTranslate(Icons.Outlined.INSTANCE), ColorKt.Color(4278238420L), null);
                            }
                            break;
                        case -1335246402:
                            if (lowerCase.equals("design")) {
                                return new CategoryStyle(PaletteKt.getPalette(Icons.Outlined.INSTANCE), ColorKt.Color(4294913365L), null);
                            }
                            break;
                        case -1221262756:
                            if (lowerCase.equals("health")) {
                                return new CategoryStyle(FavoriteKt.getFavorite(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.m9411getBad0d7_KjU(), null);
                            }
                            break;
                        case -1024445732:
                            if (lowerCase.equals("analysis")) {
                                return new CategoryStyle(BarChartKt.getBarChart(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.m9410getAccent20d7_KjU(), null);
                            }
                            break;
                        case -865698022:
                            if (lowerCase.equals("travel")) {
                                return new CategoryStyle(MapKt.getMap(Icons.Outlined.INSTANCE), ColorKt.Color(4293958199L), null);
                            }
                            break;
                        case -853258278:
                            if (lowerCase.equals("finance")) {
                                return new CategoryStyle(PaymentsKt.getPayments(Icons.Outlined.INSTANCE), ColorKt.Color(4278241214L), null);
                            }
                            break;
                        case -350895717:
                            if (lowerCase.equals("research")) {
                                return new CategoryStyle(LanguageKt.getLanguage(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.m9410getAccent20d7_KjU(), null);
                            }
                            break;
                        case -290756696:
                            if (lowerCase.equals("education")) {
                                return new CategoryStyle(BookKt.getBook(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.m9409getAccent0d7_KjU(), null);
                            }
                            break;
                        case 3052376:
                            if (lowerCase.equals("chat")) {
                                return new CategoryStyle(ForumKt.getForum(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.m9415getOk0d7_KjU(), null);
                            }
                            break;
                        case 3059181:
                            if (lowerCase.equals("code")) {
                                return new CategoryStyle(CodeKt.getCode(Icons.Outlined.INSTANCE), ColorKt.Color(4293958199L), null);
                            }
                            break;
                        case 3344136:
                            if (lowerCase.equals("math")) {
                                return new CategoryStyle(CalculateKt.getCalculate(Icons.Outlined.INSTANCE), ColorKt.Color(4288371126L), null);
                            }
                            break;
                        case 106069776:
                            if (lowerCase.equals("other")) {
                                return new CategoryStyle(GridViewKt.getGridView(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.m9414getInk20d7_KjU(), null);
                            }
                            break;
                        case 1023856850:
                            if (lowerCase.equals("productivity")) {
                                return new CategoryStyle(CalendarMonthKt.getCalendarMonth(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.m9419getWarn0d7_KjU(), null);
                            }
                            break;
                        case 1603008732:
                            if (lowerCase.equals("writing")) {
                                return new CategoryStyle(DescriptionKt.getDescription(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.m9409getAccent0d7_KjU(), null);
                            }
                            break;
                        case 1820422063:
                            if (lowerCase.equals("creative")) {
                                return new CategoryStyle(BrushKt.getBrush(Icons.Outlined.INSTANCE), ColorKt.Color(4294913365L), null);
                            }
                            break;
                    }
                }
                return new CategoryStyle(ForumKt.getForum(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.m9414getInk20d7_KjU(), null);
            }

            private static final String relativeDate(Context context, long timestamp) {
                long now = System.currentTimeMillis();
                long diff = now - timestamp;
                long seconds = TimeUnit.MILLISECONDS.toSeconds(diff);
                long minutes = TimeUnit.MILLISECONDS.toMinutes(diff);
                long hours = TimeUnit.MILLISECONDS.toHours(diff);
                if (seconds < 60) {
                    String string = context.getString(R.string.time_just_now);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    return string;
                }
                if (minutes < 60) {
                    String string2 = context.getString(R.string.time_minutes_ago, Integer.valueOf((int) minutes));
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    return string2;
                }
                if (hours < 24) {
                    String string3 = context.getString(R.string.time_hours_ago, Integer.valueOf((int) hours));
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    return string3;
                }
                Calendar $this$relativeDate_u24lambda_u2417 = Calendar.getInstance();
                $this$relativeDate_u24lambda_u2417.setTime(new Date(timestamp));
                Calendar $this$relativeDate_u24lambda_u2418 = Calendar.getInstance();
                $this$relativeDate_u24lambda_u2418.add(6, -1);
                if ($this$relativeDate_u24lambda_u2417.get(1) == $this$relativeDate_u24lambda_u2418.get(1) && $this$relativeDate_u24lambda_u2417.get(6) == $this$relativeDate_u24lambda_u2418.get(6)) {
                    String string4 = context.getString(R.string.time_yesterday);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    return string4;
                }
                long days = TimeUnit.MILLISECONDS.toDays(diff);
                if (days >= 7) {
                    int month = $this$relativeDate_u24lambda_u2417.get(2) + 1;
                    int day = $this$relativeDate_u24lambda_u2417.get(5);
                    return month + "/" + day;
                }
                String[] dayNames = new DateFormatSymbols(Locale.getDefault()).getWeekdays();
                String str = dayNames[$this$relativeDate_u24lambda_u2417.get(7) - 1];
                Intrinsics.checkNotNullExpressionValue(str, "get(...)");
                return str;
            }
        }
