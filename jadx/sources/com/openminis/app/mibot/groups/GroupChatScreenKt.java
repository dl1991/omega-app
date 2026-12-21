package com.openminis.app.mibot.groups;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.SendKt;
import androidx.compose.material.icons.outlined.StopCircleKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.DialogProperties;
import com.mibot.cap.web.WebDownloads;
import com.omegabot.ui.OmegaRadius;
import com.openminis.app.data.model.SubAgentDefinition;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.design.MibotTokens;
import com.openminis.app.mibot.design.MibotType;
import com.openminis.app.mibot.design.MibotUiKt;
import com.openminis.app.ui.glass.FrostKt;
import com.openminis.app.ui.glass.FrostLevel;
import dev.chrisbanes.haze.HazeState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: GroupChatScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes18.dex */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a#\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0003¢\u0006\u0002\u0010\r¨\u0006\u000e²\u0006\u0010\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bX\u008a\u0084\u0002²\u0006\u0010\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012X\u008a\u0084\u0002²\u0006\u0016\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0014X\u008a\u0084\u0002²\u0006\n\u0010\u0015\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0017X\u008a\u008e\u0002"}, d2 = {"GroupChatScreen", "", "groupId", "", "onBack", "Lkotlin/Function0;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "MessageBubble", "m", "Lcom/openminis/app/mibot/groups/GroupMessage;", "members", "", "Lcom/openminis/app/mibot/groups/GroupBot;", "(Lcom/openminis/app/mibot/groups/GroupMessage;Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "groups", "Lcom/openminis/app/mibot/groups/GroupChat;", WebDownloads.RUNNING, "", "notes", "", "input", "confirmDelete", ""}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class GroupChatScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GroupChatScreen$lambda$38(String str, Function0 function0, int i, Composer composer, int i2) {
        GroupChatScreen(str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MessageBubble$lambda$43(GroupMessage groupMessage, List list, int i, Composer composer, int i2) {
        MessageBubble(groupMessage, list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:143:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:146:0x050e  */
    /* JADX WARN: Code duplicated, block: B:147:0x0519  */
    /* JADX WARN: Code duplicated, block: B:150:0x057b  */
    /* JADX WARN: Code duplicated, block: B:152:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:155:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:156:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:166:0x0700  */
    /* JADX WARN: Code duplicated, block: B:168:0x07b7  */
    /* JADX WARN: Code duplicated, block: B:171:0x07c3  */
    /* JADX WARN: Code duplicated, block: B:172:0x07c9  */
    /* JADX WARN: Code duplicated, block: B:184:0x087b  */
    /* JADX WARN: Code duplicated, block: B:194:0x099e  */
    /* JADX WARN: Code duplicated, block: B:197:0x09aa  */
    /* JADX WARN: Code duplicated, block: B:198:0x09b0  */
    /* JADX WARN: Code duplicated, block: B:210:0x0b71  */
    /* JADX WARN: Code duplicated, block: B:211:0x0b73  */
    /* JADX WARN: Code duplicated, block: B:218:0x0b98  */
    /* JADX WARN: Code duplicated, block: B:221:0x0c64  */
    /* JADX WARN: Code duplicated, block: B:224:0x0c70  */
    /* JADX WARN: Code duplicated, block: B:225:0x0c76  */
    /* JADX WARN: Code duplicated, block: B:236:0x0dd6  */
    /* JADX WARN: Code duplicated, block: B:239:0x0de2  */
    /* JADX WARN: Code duplicated, block: B:240:0x0de8  */
    /* JADX WARN: Code duplicated, block: B:251:0x0e98  */
    /* JADX WARN: Code duplicated, block: B:252:0x0e9a  */
    /* JADX WARN: Code duplicated, block: B:254:0x0e9d  */
    /* JADX WARN: Code duplicated, block: B:255:0x0ee4  */
    /* JADX WARN: Code duplicated, block: B:258:0x0f77  */
    /* JADX WARN: Code duplicated, block: B:259:0x0f89  */
    /* JADX WARN: Code duplicated, block: B:267:0x0ff3  */
    /* JADX WARN: Code duplicated, block: B:273:0x1038  */
    /* JADX WARN: Code duplicated, block: B:279:0x1076  */
    /* JADX WARN: Code duplicated, block: B:282:0x108a  */
    /* JADX WARN: Code duplicated, block: B:283:0x108c  */
    /* JADX WARN: Code duplicated, block: B:294:0x1138  */
    /* JADX WARN: Code duplicated, block: B:297:0x1144  */
    /* JADX WARN: Code duplicated, block: B:298:0x114a  */
    /* JADX WARN: Code duplicated, block: B:309:0x11e3  */
    /* JADX WARN: Code duplicated, block: B:310:0x121d  */
    /* JADX WARN: Code duplicated, block: B:312:0x123c  */
    /* JADX WARN: Code duplicated, block: B:313:0x1254  */
    /* JADX WARN: Code duplicated, block: B:318:0x12d9  */
    /* JADX WARN: Code duplicated, block: B:320:0x12f2  */
    /* JADX WARN: Code duplicated, block: B:321:0x1300  */
    /* JADX WARN: Code duplicated, block: B:323:0x1366  */
    /* JADX WARN: Code duplicated, block: B:326:0x137d  */
    public static final void GroupChatScreen(final String groupId, Function0<Unit> function0, Composer $composer, final int $changed) {
        Object element$iv;
        Collection destination$iv$iv;
        GroupChat group;
        GroupChatScreenKt$GroupChatScreen$1$1 value$iv;
        Function0 factory$iv$iv$iv;
        Arrangement.Vertical verticalArrangement$iv;
        LazyListState list;
        ColumnScope $this$GroupChatScreen_u24lambda_u2435;
        String strT;
        LazyListState list2;
        final MutableState input$delegate;
        int compositeKeyHash$iv$iv;
        Modifier materialized$iv$iv;
        Function0 factory$iv$iv$iv2;
        int $changed$iv$iv$iv;
        Function0 factory$iv$iv$iv3;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        int $dirty;
        int i;
        int $changed2;
        List $this$forEach$iv;
        int $i$f$forEach;
        MutableState input$delegate2;
        boolean z;
        final boolean busy;
        boolean invalid$iv;
        Object value$iv2;
        int compositeKeyHash$iv$iv2;
        Function0 factory$iv$iv$iv4;
        Function0 factory$iv$iv$iv5;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        int compositeKeyHash$iv$iv3;
        Function0 factory$iv$iv$iv6;
        Function0 factory$iv$iv$iv7;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        boolean z2;
        Object value$iv3;
        final MutableState input$delegate3;
        boolean z3;
        boolean canSend;
        Modifier modifier;
        boolean z4;
        boolean z5;
        final Context ctx;
        boolean invalid$iv2;
        Object it$iv;
        int compositeKeyHash$iv$iv4;
        Function0 factory$iv$iv$iv8;
        Function0 factory$iv$iv$iv9;
        Composer $this$Layout_u24lambda_u240$iv$iv4;
        long j;
        boolean invalid$iv3;
        Object value$iv4;
        int compositeKeyHash$iv$iv5;
        Function0 factory$iv$iv$iv10;
        Function0 factory$iv$iv$iv11;
        Composer $this$Layout_u24lambda_u240$iv$iv5;
        final Function0<Unit> function1;
        Composer $composer2;
        Object it$iv2;
        final MutableState confirmDelete$delegate;
        int compositeKeyHash$iv$iv6;
        Function0 factory$iv$iv$iv12;
        Function0 factory$iv$iv$iv13;
        Composer $this$Layout_u24lambda_u240$iv$iv6;
        GroupChat group2;
        GroupChat group3;
        GroupChat it;
        final String str = groupId;
        Intrinsics.checkNotNullParameter(str, "groupId");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer3 = $composer.startRestartGroup(-1124458314);
        ComposerKt.sourceInformation($composer3, "C(GroupChatScreen)71@3152L7,72@3176L34,73@3242L16,76@3428L48,77@3515L16,78@3566L16,80@3634L44,81@3697L206,85@3921L31,86@3978L34,87@4028L23,89@4136L70,89@4100L106,91@4212L5086,183@9377L25,186@9616L227,191@9873L79,182@9333L630:GroupChatScreen.kt#2girbn");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer3.changed(str) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty2 |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        int $dirty3 = $dirty2;
        if (($dirty3 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            function1 = function0;
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1124458314, $dirty3, -1, "com.openminis.app.mibot.groups.GroupChatScreen (GroupChatScreen.kt:70)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context ctx2 = (Context) objConsume;
            $composer3.startReplaceGroup(-748117116);
            ComposerKt.sourceInformation($composer3, "CC(remember):GroupChatScreen.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv5 = GroupChats.INSTANCE.store(ctx2);
                $composer3.updateRememberedValue(value$iv5);
                it$iv3 = value$iv5;
            }
            GroupChatStore store = (GroupChatStore) it$iv3;
            $composer3.endReplaceGroup();
            State groups$delegate = SnapshotStateKt.collectAsState(store.getGroups(), (CoroutineContext) null, $composer3, 0, 1);
            Iterable $this$firstOrNull$iv = GroupChatScreen$lambda$1(groups$delegate);
            Iterator it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                } else {
                    element$iv = it2.next();
                    it = (GroupChat) element$iv;
                }
            } while (!Intrinsics.areEqual(it.getId(), str));
            GroupChat groupChat = (GroupChat) element$iv;
            Long stamp = groupChat != null ? Long.valueOf(groupChat.getUpdatedAt()) : null;
            $composer3.startReplaceGroup(-748109038);
            ComposerKt.sourceInformation($composer3, "CC(remember):GroupChatScreen.kt#9igjgp");
            boolean invalid$iv4 = (($dirty3 & 14) == 4) | $composer3.changed(stamp);
            Object it$iv4 = $composer3.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv6 = store.load(str);
                $composer3.updateRememberedValue(value$iv6);
                it$iv4 = value$iv6;
            }
            GroupChatFile file = (GroupChatFile) it$iv4;
            $composer3.endReplaceGroup();
            State running$delegate = SnapshotStateKt.collectAsState(GroupChats.INSTANCE.getRunning(), (CoroutineContext) null, $composer3, 0, 1);
            final State notes$delegate = SnapshotStateKt.collectAsState(GroupChats.INSTANCE.getNotes(), (CoroutineContext) null, $composer3, 0, 1);
            boolean busy2 = GroupChatScreen$lambda$4(running$delegate).contains(str);
            $composer3.startReplaceGroup(-748102450);
            ComposerKt.sourceInformation($composer3, "CC(remember):GroupChatScreen.kt#9igjgp");
            boolean invalid$iv5 = ($dirty3 & 14) == 4;
            Object it$iv5 = $composer3.rememberedValue();
            if (invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv7 = GroupChats.INSTANCE.roster(ctx2);
                $composer3.updateRememberedValue(value$iv7);
                it$iv5 = value$iv7;
            }
            Iterable roster = (List) it$iv5;
            $composer3.endReplaceGroup();
            List<String> memberBotIds = (file == null || (group3 = file.getGroup()) == null) ? null : group3.getMemberBotIds();
            $composer3.startReplaceGroup(-748100272);
            ComposerKt.sourceInformation($composer3, "CC(remember):GroupChatScreen.kt#9igjgp");
            boolean invalid$iv6 = $composer3.changed(memberBotIds) | $composer3.changed(roster);
            Object it$iv6 = $composer3.rememberedValue();
            if (invalid$iv6 || it$iv6 == Composer.Companion.getEmpty()) {
                Iterable $this$associateBy$iv = roster;
                int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
                Map destination$iv$iv2 = new LinkedHashMap(capacity$iv);
                for (Object element$iv$iv : $this$associateBy$iv) {
                    Iterable $this$associateBy$iv2 = $this$associateBy$iv;
                    SubAgentDefinition it3 = (SubAgentDefinition) element$iv$iv;
                    destination$iv$iv2.put(it3.getId(), element$iv$iv);
                    $this$associateBy$iv = $this$associateBy$iv2;
                    capacity$iv = capacity$iv;
                }
                Map byId = destination$iv$iv2;
                Iterable memberBotIds2 = (file == null || (group = file.getGroup()) == null) ? null : group.getMemberBotIds();
                if (memberBotIds2 == null) {
                    memberBotIds2 = CollectionsKt.emptyList();
                }
                Iterable $this$mapNotNull$iv = memberBotIds2;
                Collection destination$iv$iv3 = new ArrayList();
                for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                    Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
                    String it4 = (String) element$iv$iv$iv;
                    SubAgentDefinition subAgentDefinition = (SubAgentDefinition) byId.get(it4);
                    if (subAgentDefinition != null) {
                        destination$iv$iv = destination$iv$iv3;
                        destination$iv$iv.add(subAgentDefinition);
                    } else {
                        destination$iv$iv = destination$iv$iv3;
                    }
                    destination$iv$iv3 = destination$iv$iv;
                    $this$mapNotNull$iv = $this$mapNotNull$iv2;
                    byId = byId;
                }
                Iterable $this$map$iv = (List) destination$iv$iv3;
                Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                Iterable $this$mapTo$iv$iv = $this$map$iv;
                for (Object item$iv$iv : $this$mapTo$iv$iv) {
                    Iterable $this$map$iv2 = $this$map$iv;
                    SubAgentDefinition it5 = (SubAgentDefinition) item$iv$iv;
                    destination$iv$iv4.add(GroupChats.INSTANCE.asGroupBot(ctx2, it5));
                    $this$map$iv = $this$map$iv2;
                    $this$mapTo$iv$iv = $this$mapTo$iv$iv;
                }
                Object value$iv8 = (List) destination$iv$iv4;
                $composer3.updateRememberedValue(value$iv8);
                it$iv6 = value$iv8;
            }
            final List members = (List) it$iv6;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-748093279);
            ComposerKt.sourceInformation($composer3, "CC(remember):GroupChatScreen.kt#9igjgp");
            Object it$iv7 = $composer3.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv9 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv9);
                it$iv7 = value$iv9;
            }
            MutableState mutableState = (MutableState) it$iv7;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-748091452);
            ComposerKt.sourceInformation($composer3, "CC(remember):GroupChatScreen.kt#9igjgp");
            Object value$iv10 = $composer3.rememberedValue();
            if (value$iv10 == Composer.Companion.getEmpty()) {
                value$iv10 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv10);
            }
            MutableState confirmDelete$delegate2 = (MutableState) value$iv10;
            $composer3.endReplaceGroup();
            LazyListState list3 = LazyListStateKt.rememberLazyListState(0, 0, $composer3, 0, 3);
            List<GroupMessage> messages = file != null ? file.getMessages() : null;
            if (messages == null) {
                messages = CollectionsKt.emptyList();
            }
            final List<GroupMessage> list4 = messages;
            Integer numValueOf = Integer.valueOf(list4.size());
            Boolean boolValueOf = Boolean.valueOf(busy2);
            $composer3.startReplaceGroup(-748086360);
            ComposerKt.sourceInformation($composer3, "CC(remember):GroupChatScreen.kt#9igjgp");
            boolean invalid$iv7 = $composer3.changedInstance(list4) | $composer3.changed(list3);
            Object it$iv8 = $composer3.rememberedValue();
            if (invalid$iv7 || it$iv8 == Composer.Companion.getEmpty()) {
                value$iv = new GroupChatScreenKt$GroupChatScreen$1$1(list4, list3, null);
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv8;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(numValueOf, boolValueOf, (Function2) value$iv, $composer3, 0);
            Modifier modifier$iv = WindowInsetsPadding_androidKt.imePadding(WindowInsetsPadding_androidKt.navigationBarsPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null)));
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            String str2 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv14 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv << 6) & 896) | 6;
            String str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv14;
                $composer3.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv14;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv7.getInserting()) {
                verticalArrangement$iv = verticalArrangement$iv2;
                list = list3;
            } else {
                verticalArrangement$iv = verticalArrangement$iv2;
                list = list3;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv7.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv7))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i2 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                int i3 = ((0 >> 6) & 112) | 6;
                $this$GroupChatScreen_u24lambda_u2435 = ColumnScopeInstance.INSTANCE;
                $composer3.startReplaceGroup(162931768);
                ComposerKt.sourceInformation($composer3, "C92@4364L413,92@4290L487,108@5188L21,107@5130L879,129@6258L1009,124@6018L1249,148@7298L1994:GroupChatScreen.kt#2girbn");
                if (file != null || (group2 = file.getGroup()) == null) {
                    strT = null;
                } else {
                    strT = group2.getTitle();
                }
                $composer3.startReplaceGroup(-410390708);
                ComposerKt.sourceInformation($composer3, "92@4324L21");
                if (strT == null) {
                    strT = LangKt.t("群聊", "Group chat", $composer3, 54);
                }
                $composer3.endReplaceGroup();
                list2 = list;
                input$delegate = mutableState;
                MibotUiKt.MibotTopBar(strT, function0, ComposableLambdaKt.rememberComposableLambda(1351557772, true, new GroupChatScreenKt$GroupChatScreen$2$1(file, confirmDelete$delegate2), $composer3, 54), $composer3, ($dirty3 & 112) | 384, 0);
                $composer3.startReplaceGroup(-410374975);
                ComposerKt.sourceInformation($composer3, "101@4818L220");
                if (file == null) {
                    Modifier modifier$iv$iv = SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$GroupChatScreen_u24lambda_u2435, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null);
                    Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                    int $changed$iv$iv2 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
                    factory$iv$iv$iv12 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv2 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv13 = factory$iv$iv$iv12;
                        $composer3.createNode(factory$iv$iv$iv13);
                    } else {
                        factory$iv$iv$iv13 = factory$iv$iv$iv12;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                        $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                        $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), block$iv$iv$iv2);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                    int i4 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope = BoxScopeInstance.INSTANCE;
                    int i5 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1093474676, "C102@4918L53,102@4995L11,102@4913L111:GroupChatScreen.kt#2girbn");
                    TextKt.Text--4IGK_g(LangKt.t("这个群聊不存在或已被删除", "This group chat no longer exists", $composer3, 54), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 0, 0, 131066);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endReplaceGroup();
                    $composer3.endReplaceGroup();
                    input$delegate3 = input$delegate;
                    $dirty = $dirty3;
                    busy = busy2;
                    ctx = ctx2;
                    str = groupId;
                } else {
                    $composer3.endReplaceGroup();
                    Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), ScrollKt.rememberScrollState(0, $composer3, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(4));
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                    int $i$f$Row = ((48 >> 3) & 14) | ((48 >> 3) & 112);
                    MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, $i$f$Row);
                    int $changed$iv$iv3 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                    materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                    factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                    $changed$iv$iv$iv = (($changed$iv$iv3 << 6) & 896) | 6;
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
                    $dirty = $dirty3;
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv3);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                    int i6 = ($changed$iv$iv$iv >> 6) & 14;
                    i = 0;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScope rowScope = RowScopeInstance.INSTANCE;
                    $changed2 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1093920053, "C:GroupChatScreen.kt#2girbn");
                    $composer3.startReplaceGroup(-1627279994);
                    ComposerKt.sourceInformation($composer3, "*113@5418L31,114@5485L63,112@5384L601");
                    $this$forEach$iv = members;
                    $i$f$forEach = 0;
                    for (Object element$iv2 : $this$forEach$iv) {
                        Iterable $this$forEach$iv2 = $this$forEach$iv;
                        final GroupBot m = (GroupBot) element$iv2;
                        Modifier modifier2 = FrostKt.frosted-vM50KUM(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape(50), (FrostLevel) null, false, 0.0f, (HazeState) null, 0L, $composer3, 6, 62);
                        int $i$f$forEach2 = $i$f$forEach;
                        $composer3.startReplaceGroup(-664457794);
                        ComposerKt.sourceInformation($composer3, "CC(remember):GroupChatScreen.kt#9igjgp");
                        invalid$iv3 = $composer3.changedInstance(m);
                        int $changed$iv$iv$iv4 = $changed$iv$iv$iv;
                        Object it$iv9 = $composer3.rememberedValue();
                        if (!invalid$iv3 || it$iv9 == Composer.Companion.getEmpty()) {
                            value$iv4 = new Function0() { // from class: com.openminis.app.mibot.groups.GroupChatScreenKt$$ExternalSyntheticLambda2
                                public final Object invoke() {
                                    return GroupChatScreenKt.GroupChatScreen$lambda$35$lambda$23$lambda$22$lambda$20$lambda$19(m, input$delegate);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv4);
                        } else {
                            value$iv4 = it$iv9;
                        }
                        $composer3.endReplaceGroup();
                        Modifier materialized$iv$iv4 = materialized$iv$iv;
                        int i7 = i;
                        int $changed3 = $changed2;
                        MutableState input$delegate4 = input$delegate;
                        Modifier modifier$iv$iv2 = PaddingKt.padding-qDBjuR0(ClickableKt.clickable-oSLSa3U$default(modifier2, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) value$iv4, 15, (Object) null), Dp.constructor-impl(4), Dp.constructor-impl(4), Dp.constructor-impl(10), Dp.constructor-impl(4));
                        Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                        Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontal, centerVertically, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        int $changed$iv$iv4 = (432 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, str2);
                        compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                        String str4 = str2;
                        Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv2);
                        factory$iv$iv$iv10 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv5 = (($changed$iv$iv4 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str3);
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            factory$iv$iv$iv11 = factory$iv$iv$iv10;
                            $composer3.createNode(factory$iv$iv$iv11);
                        } else {
                            factory$iv$iv$iv11 = factory$iv$iv$iv10;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer3);
                        String str5 = str3;
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                            $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                            $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv4);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                        int i8 = ($changed$iv$iv$iv5 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScope rowScope2 = RowScopeInstance.INSTANCE;
                        int i9 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1974312815, "C119@5817L34,120@5945L11,120@5872L95:GroupChatScreen.kt#2girbn");
                        GroupChatsPageKt.m38InitialAvatar6a0pyJM(m.getName(), m.getId(), Dp.constructor-impl(20), $composer3, 384, 0);
                        TextKt.Text--4IGK_g("@" + m.getName(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), MibotType.INSTANCE.getSecondary-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $i$f$forEach = $i$f$forEach2;
                        materialized$iv$iv = materialized$iv$iv4;
                        $changed$iv$iv$iv = $changed$iv$iv$iv4;
                        i = i7;
                        $changed2 = $changed3;
                        input$delegate = input$delegate4;
                        str2 = str4;
                        $this$forEach$iv = $this$forEach$iv2;
                        str3 = str5;
                    }
                    input$delegate2 = input$delegate;
                    String str6 = str3;
                    String str7 = str2;
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$GroupChatScreen_u24lambda_u2435, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null);
                    PaddingValues paddingValues = PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(12), Dp.constructor-impl(8));
                    Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                    $composer3.startReplaceGroup(-410327150);
                    ComposerKt.sourceInformation($composer3, "CC(remember):GroupChatScreen.kt#9igjgp");
                    boolean zChangedInstance = $composer3.changedInstance(list4) | $composer3.changedInstance(members) | $composer3.changed(notes$delegate);
                    if (($dirty & 14) == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    busy = busy2;
                    invalid$iv = zChangedInstance | z | $composer3.changed(busy);
                    value$iv2 = $composer3.rememberedValue();
                    if (invalid$iv || value$iv2 == Composer.Companion.getEmpty()) {
                        value$iv2 = new Function1() { // from class: com.openminis.app.mibot.groups.GroupChatScreenKt$$ExternalSyntheticLambda3
                            public final Object invoke(Object obj) {
                                return GroupChatScreenKt.GroupChatScreen$lambda$35$lambda$27$lambda$26(list4, members, groupId, busy, notes$delegate, (LazyListScope) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv2);
                    }
                    r5.endReplaceGroup();
                    LazyDslKt.LazyColumn(modifierFillMaxWidth$default, list2, paddingValues, false, vertical, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) value$iv2, (Composer) r5, 24960, 488);
                    Modifier modifier$iv$iv3 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) 0), Dp.constructor-impl(12), Dp.constructor-impl(8));
                    Alignment.Vertical bottom = Alignment.Companion.getBottom();
                    Arrangement.Horizontal horizontal2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontal2, bottom, $composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                    int $changed$iv$iv5 = (438 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, str7);
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv3);
                    factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv6 = (($changed$iv$iv5 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str6);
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
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv5);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                    int i10 = ($changed$iv$iv$iv6 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i11 = ((438 >> 6) & 112) | 6;
                    RowScope $this$GroupChatScreen_u24lambda_u2435_u24lambda_u2434 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1096114884, "C154@7586L79,153@7523L814,170@8684L140,167@8428L854:GroupChatScreen.kt#2girbn");
                    Modifier modifier$iv3 = PaddingKt.padding-VpY3zN4(FrostKt.frosted-vM50KUM(SizeKt.heightIn-VpY3zN4$default(RowScope.weight$default($this$GroupChatScreen_u24lambda_u2435_u24lambda_u2434, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(44), 0.0f, 2, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getCard-D9Ej5fM()), (FrostLevel) null, false, Dp.constructor-impl(2), (HazeState) null, 0L, $composer3, 24576, 54), Dp.constructor-impl(16), Dp.constructor-impl(12));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Alignment contentAlignment$iv2 = Alignment.Companion.getTopStart();
                    MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                    int $changed$iv$iv6 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, str7);
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                    factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv7 = (($changed$iv$iv6 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str6);
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv7 = factory$iv$iv$iv6;
                        $composer3.createNode(factory$iv$iv$iv7);
                    } else {
                        factory$iv$iv$iv7 = factory$iv$iv$iv6;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv6);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                    int i12 = ($changed$iv$iv$iv7 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                    int i13 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 878902754, "C160@8084L11,161@8194L11,159@8004L14,157@7917L406:GroupChatScreen.kt#2girbn");
                    $composer3.startReplaceGroup(-664385382);
                    ComposerKt.sourceInformation($composer3, "156@7771L49,156@7871L11,156@7766L134");
                    if (GroupChatScreen$lambda$12(input$delegate2).length() == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        TextKt.Text--4IGK_g(LangKt.t("发消息，@ 点名 Bot", "Message — @ to address a bot", $composer3, 54), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getBody-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                    }
                    $composer3.endReplaceGroup();
                    String strGroupChatScreen$lambda$12 = GroupChatScreen$lambda$12(input$delegate2);
                    TextStyle textStyle = new TextStyle(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), MibotType.INSTANCE.getBody-XSAIIZE(), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null);
                    MaterialTheme materialTheme = MaterialTheme.INSTANCE;
                    int $changed$iv$iv$iv8 = MaterialTheme.$stable;
                    Brush solidColor = new SolidColor(materialTheme.getColorScheme($composer3, $changed$iv$iv$iv8).getPrimary-0d7_KjU(), (DefaultConstructorMarker) null);
                    Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    $composer3.startReplaceGroup(-664377235);
                    ComposerKt.sourceInformation($composer3, "CC(remember):GroupChatScreen.kt#9igjgp");
                    value$iv3 = $composer3.rememberedValue();
                    if (value$iv3 == Composer.Companion.getEmpty()) {
                        input$delegate3 = input$delegate2;
                        value$iv3 = new Function1() { // from class: com.openminis.app.mibot.groups.GroupChatScreenKt$$ExternalSyntheticLambda4
                            public final Object invoke(Object obj) {
                                return GroupChatScreenKt.GroupChatScreen$lambda$35$lambda$34$lambda$30$lambda$29$lambda$28(input$delegate3, (String) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv3);
                    } else {
                        input$delegate3 = input$delegate2;
                    }
                    $composer3.endReplaceGroup();
                    BasicTextFieldKt.BasicTextField(strGroupChatScreen$lambda$12, (Function1) value$iv3, modifierFillMaxWidth$default2, false, false, textStyle, (KeyboardOptions) null, (KeyboardActions) null, false, 6, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, solidColor, (Function3) null, $composer3, 805306800, 0, 48600);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    if (!busy || StringsKt.isBlank(GroupChatScreen$lambda$12(input$delegate3)) || members.isEmpty()) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    canSend = z3;
                    Modifier modifier3 = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(44));
                    if (!busy || canSend) {
                        $composer3.startReplaceGroup(-1627178483);
                        ComposerKt.sourceInformation($composer3, "169@8569L11");
                        modifier = BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.getCircleShape()), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary-0d7_KjU(), (Shape) null, 2, (Object) null);
                    } else {
                        $composer3.startReplaceGroup(-1627176588);
                        ComposerKt.sourceInformation($composer3, "169@8604L20");
                        modifier = FrostKt.frosted-vM50KUM(Modifier.Companion, RoundedCornerShapeKt.getCircleShape(), (FrostLevel) null, false, 0.0f, (HazeState) null, 0L, $composer3, 6, 62);
                    }
                    $composer3.endReplaceGroup();
                    Modifier modifierThen = modifier3.then(modifier);
                    if (!busy || canSend) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    $composer3.startReplaceGroup(-1627173908);
                    ComposerKt.sourceInformation($composer3, "CC(remember):GroupChatScreen.kt#9igjgp");
                    boolean zChanged = $composer3.changed(busy);
                    if (($dirty & 14) == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z6 = zChanged | z5;
                    ctx = ctx2;
                    invalid$iv2 = z6 | $composer3.changedInstance(ctx);
                    it$iv = $composer3.rememberedValue();
                    if (!invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                        str = groupId;
                        Object value$iv11 = new Function0() { // from class: com.openminis.app.mibot.groups.GroupChatScreenKt$$ExternalSyntheticLambda5
                            public final Object invoke() {
                                return GroupChatScreenKt.GroupChatScreen$lambda$35$lambda$34$lambda$32$lambda$31(busy, str, ctx, input$delegate3);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv11);
                        it$iv = value$iv11;
                    } else {
                        str = groupId;
                    }
                    $composer3.endReplaceGroup();
                    Modifier modifier$iv4 = ClickableKt.clickable-oSLSa3U$default(modifierThen, z4, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv, 14, (Object) null);
                    Alignment contentAlignment$iv3 = Alignment.Companion.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                    int $changed$iv$iv7 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, str7);
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
                    factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv9 = (($changed$iv$iv7 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str6);
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv9 = factory$iv$iv$iv8;
                        $composer3.createNode(factory$iv$iv$iv9);
                    } else {
                        factory$iv$iv$iv9 = factory$iv$iv$iv8;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv7);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                    int i14 = ($changed$iv$iv$iv9 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                    int i15 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 880052575, "C:GroupChatScreen.kt#2girbn");
                    if (busy) {
                        $composer3.startReplaceGroup(-664347792);
                        ComposerKt.sourceInformation($composer3, "175@8974L15,175@9012L11,175@8921L113");
                        IconKt.Icon-ww6aTOc(StopCircleKt.getStopCircle(Icons.Outlined.INSTANCE), LangKt.t("停止", "Stop", $composer3, 54), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnPrimary-0d7_KjU(), $composer3, 0, 4);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(880191919);
                        ComposerKt.sourceInformation($composer3, "176@9114L15,176@9056L212");
                        ImageVector send = SendKt.getSend(Icons.AutoMirrored.Filled.INSTANCE);
                        String strT2 = LangKt.t("发送", "Send", $composer3, 54);
                        if (canSend) {
                            $composer3.startReplaceGroup(-664339704);
                            ComposerKt.sourceInformation($composer3, "176@9165L11");
                            j = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnPrimary-0d7_KjU();
                        } else {
                            $composer3.startReplaceGroup(-664338385);
                            ComposerKt.sourceInformation($composer3, "176@9206L11");
                            j = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
                        }
                        $composer3.endReplaceGroup();
                        IconKt.Icon-ww6aTOc(send, strT2, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), j, $composer3, 384, 0);
                        $composer3.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (GroupChatScreen$lambda$15(confirmDelete$delegate2)) {
                    $composer3.startReplaceGroup(-747918693);
                    ComposerKt.sourceInformation($composer3, "CC(remember):GroupChatScreen.kt#9igjgp");
                    it$iv2 = $composer3.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        confirmDelete$delegate = confirmDelete$delegate2;
                        Object value$iv12 = new Function0() { // from class: com.openminis.app.mibot.groups.GroupChatScreenKt$$ExternalSyntheticLambda6
                            public final Object invoke() {
                                return GroupChatScreenKt.GroupChatScreen$lambda$37$lambda$36(confirmDelete$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv12);
                        it$iv2 = value$iv12;
                    } else {
                        confirmDelete$delegate = confirmDelete$delegate2;
                    }
                    Function0 function2 = (Function0) it$iv2;
                    $composer3.endReplaceGroup();
                    function1 = function0;
                    $composer2 = $composer3;
                    AndroidAlertDialog_androidKt.AlertDialog-Oix01E0(function2, ComposableLambdaKt.rememberComposableLambda(847667523, true, new AnonymousClass4(ctx, str, function1, confirmDelete$delegate), $composer3, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-100384443, true, new AnonymousClass5(confirmDelete$delegate), $composer3, 54), (Function2) null, ComposableSingletons$GroupChatScreenKt.INSTANCE.m24getLambda4$app_githubDebug(), ComposableSingletons$GroupChatScreenKt.INSTANCE.m25getLambda5$app_githubDebug(), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1772598, 0, 16276);
                } else {
                    function1 = function0;
                    $composer2 = $composer3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
            $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i16 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int i17 = ((0 >> 6) & 112) | 6;
            $this$GroupChatScreen_u24lambda_u2435 = ColumnScopeInstance.INSTANCE;
            $composer3.startReplaceGroup(162931768);
            ComposerKt.sourceInformation($composer3, "C92@4364L413,92@4290L487,108@5188L21,107@5130L879,129@6258L1009,124@6018L1249,148@7298L1994:GroupChatScreen.kt#2girbn");
            if (file != null) {
                strT = null;
            } else {
                strT = null;
            }
            $composer3.startReplaceGroup(-410390708);
            ComposerKt.sourceInformation($composer3, "92@4324L21");
            if (strT == null) {
                strT = LangKt.t("群聊", "Group chat", $composer3, 54);
            }
            $composer3.endReplaceGroup();
            list2 = list;
            input$delegate = mutableState;
            MibotUiKt.MibotTopBar(strT, function0, ComposableLambdaKt.rememberComposableLambda(1351557772, true, new GroupChatScreenKt$GroupChatScreen$2$1(file, confirmDelete$delegate2), $composer3, 54), $composer3, ($dirty3 & 112) | 384, 0);
            $composer3.startReplaceGroup(-410374975);
            ComposerKt.sourceInformation($composer3, "101@4818L220");
            if (file == null) {
                Modifier modifier$iv$iv4 = SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$GroupChatScreen_u24lambda_u2435, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null);
                Alignment contentAlignment$iv4 = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv8 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
                int $changed$iv$iv8 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv8 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv4);
                factory$iv$iv$iv12 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv10 = (($changed$iv$iv8 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv13 = factory$iv$iv$iv12;
                    $composer3.createNode(factory$iv$iv$iv13);
                } else {
                    factory$iv$iv$iv13 = factory$iv$iv$iv12;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv8 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv6.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), block$iv$iv$iv8);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                int i18 = ($changed$iv$iv$iv10 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
                int i19 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1093474676, "C102@4918L53,102@4995L11,102@4913L111:GroupChatScreen.kt#2girbn");
                TextKt.Text--4IGK_g(LangKt.t("这个群聊不存在或已被删除", "This group chat no longer exists", $composer3, 54), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 0, 0, 131066);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endReplaceGroup();
                $composer3.endReplaceGroup();
                input$delegate3 = input$delegate;
                $dirty = $dirty3;
                busy = busy2;
                ctx = ctx2;
                str = groupId;
            } else {
                $composer3.endReplaceGroup();
                Modifier modifier$iv5 = PaddingKt.padding-VpY3zN4(ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), ScrollKt.rememberScrollState(0, $composer3, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(4));
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
                int $i$f$Row2 = ((48 >> 3) & 14) | ((48 >> 3) & 112);
                MeasurePolicy measurePolicy$iv9 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, $i$f$Row2);
                int $changed$iv$iv9 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv9 = $composer3.getCurrentCompositionLocalMap();
                materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                $changed$iv$iv$iv = (($changed$iv$iv9 << 6) & 896) | 6;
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
                $dirty = $dirty3;
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv9 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv9);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i20 = ($changed$iv$iv$iv >> 6) & 14;
                i = 0;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope3 = RowScopeInstance.INSTANCE;
                $changed2 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1093920053, "C:GroupChatScreen.kt#2girbn");
                $composer3.startReplaceGroup(-1627279994);
                ComposerKt.sourceInformation($composer3, "*113@5418L31,114@5485L63,112@5384L601");
                $this$forEach$iv = members;
                $i$f$forEach = 0;
                while (r45.hasNext()) {
                    Iterable $this$forEach$iv3 = $this$forEach$iv;
                    final GroupBot m2 = (GroupBot) element$iv2;
                    Modifier modifier4 = FrostKt.frosted-vM50KUM(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape(50), (FrostLevel) null, false, 0.0f, (HazeState) null, 0L, $composer3, 6, 62);
                    int $i$f$forEach3 = $i$f$forEach;
                    $composer3.startReplaceGroup(-664457794);
                    ComposerKt.sourceInformation($composer3, "CC(remember):GroupChatScreen.kt#9igjgp");
                    invalid$iv3 = $composer3.changedInstance(m2);
                    int $changed$iv$iv$iv11 = $changed$iv$iv$iv;
                    Object it$iv10 = $composer3.rememberedValue();
                    if (invalid$iv3) {
                    }
                    value$iv4 = new Function0() { // from class: com.openminis.app.mibot.groups.GroupChatScreenKt$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return GroupChatScreenKt.GroupChatScreen$lambda$35$lambda$23$lambda$22$lambda$20$lambda$19(m2, input$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv4);
                    $composer3.endReplaceGroup();
                    Modifier materialized$iv$iv10 = materialized$iv$iv;
                    int i21 = i;
                    int $changed4 = $changed2;
                    MutableState input$delegate5 = input$delegate;
                    Modifier modifier$iv$iv5 = PaddingKt.padding-qDBjuR0(ClickableKt.clickable-oSLSa3U$default(modifier4, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) value$iv4, 15, (Object) null), Dp.constructor-impl(4), Dp.constructor-impl(4), Dp.constructor-impl(10), Dp.constructor-impl(4));
                    Alignment.Vertical centerVertically2 = Alignment.Companion.getCenterVertically();
                    Arrangement.Horizontal horizontal3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv10 = RowKt.rowMeasurePolicy(horizontal3, centerVertically2, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv10 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, str2);
                    compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv10 = $composer3.getCurrentCompositionLocalMap();
                    String str8 = str2;
                    Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv5);
                    factory$iv$iv$iv10 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv12 = (($changed$iv$iv10 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str3);
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv11 = factory$iv$iv$iv10;
                        $composer3.createNode(factory$iv$iv$iv11);
                    } else {
                        factory$iv$iv$iv11 = factory$iv$iv$iv10;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer3);
                    String str9 = str3;
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv10 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                    $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv10);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
                    int i22 = ($changed$iv$iv$iv12 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScope rowScope4 = RowScopeInstance.INSTANCE;
                    int i23 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1974312815, "C119@5817L34,120@5945L11,120@5872L95:GroupChatScreen.kt#2girbn");
                    GroupChatsPageKt.m38InitialAvatar6a0pyJM(m2.getName(), m2.getId(), Dp.constructor-impl(20), $composer3, 384, 0);
                    TextKt.Text--4IGK_g("@" + m2.getName(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), MibotType.INSTANCE.getSecondary-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $i$f$forEach = $i$f$forEach3;
                    materialized$iv$iv = materialized$iv$iv10;
                    $changed$iv$iv$iv = $changed$iv$iv$iv11;
                    i = i21;
                    $changed2 = $changed4;
                    input$delegate = input$delegate5;
                    str2 = str8;
                    $this$forEach$iv = $this$forEach$iv3;
                    str3 = str9;
                }
                input$delegate2 = input$delegate;
                String str10 = str3;
                String str11 = str2;
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$GroupChatScreen_u24lambda_u2435, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null);
                PaddingValues paddingValues2 = PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(12), Dp.constructor-impl(8));
                Arrangement.Vertical vertical2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                $composer3.startReplaceGroup(-410327150);
                ComposerKt.sourceInformation($composer3, "CC(remember):GroupChatScreen.kt#9igjgp");
                boolean zChangedInstance2 = $composer3.changedInstance(list4) | $composer3.changedInstance(members) | $composer3.changed(notes$delegate);
                if (($dirty & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                busy = busy2;
                invalid$iv = zChangedInstance2 | z | $composer3.changed(busy);
                value$iv2 = $composer3.rememberedValue();
                if (invalid$iv) {
                    value$iv2 = new Function1() { // from class: com.openminis.app.mibot.groups.GroupChatScreenKt$$ExternalSyntheticLambda3
                        public final Object invoke(Object obj) {
                            return GroupChatScreenKt.GroupChatScreen$lambda$35$lambda$27$lambda$26(list4, members, groupId, busy, notes$delegate, (LazyListScope) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv2);
                } else {
                    value$iv2 = new Function1() { // from class: com.openminis.app.mibot.groups.GroupChatScreenKt$$ExternalSyntheticLambda3
                        public final Object invoke(Object obj) {
                            return GroupChatScreenKt.GroupChatScreen$lambda$35$lambda$27$lambda$26(list4, members, groupId, busy, notes$delegate, (LazyListScope) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv2);
                }
                r5.endReplaceGroup();
                LazyDslKt.LazyColumn(modifierFillMaxWidth$default3, list2, paddingValues2, false, vertical2, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) value$iv2, (Composer) r5, 24960, 488);
                Modifier modifier$iv$iv6 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) 0), Dp.constructor-impl(12), Dp.constructor-impl(8));
                Alignment.Vertical bottom2 = Alignment.Companion.getBottom();
                Arrangement.Horizontal horizontal4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv11 = RowKt.rowMeasurePolicy(horizontal4, bottom2, $composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                int $changed$iv$iv11 = (438 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, str11);
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv11 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv6);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv13 = (($changed$iv$iv11 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str10);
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
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv11 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv11);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv12, ComposeUiNode.Companion.getSetModifier());
                int i110 = ($changed$iv$iv$iv13 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i111 = ((438 >> 6) & 112) | 6;
                RowScope $this$GroupChatScreen_u24lambda_u2435_u24lambda_u2435 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1096114884, "C154@7586L79,153@7523L814,170@8684L140,167@8428L854:GroupChatScreen.kt#2girbn");
                Modifier modifier$iv6 = PaddingKt.padding-VpY3zN4(FrostKt.frosted-vM50KUM(SizeKt.heightIn-VpY3zN4$default(RowScope.weight$default($this$GroupChatScreen_u24lambda_u2435_u24lambda_u2435, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(44), 0.0f, 2, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getCard-D9Ej5fM()), (FrostLevel) null, false, Dp.constructor-impl(2), (HazeState) null, 0L, $composer3, 24576, 54), Dp.constructor-impl(16), Dp.constructor-impl(12));
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv5 = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy$iv12 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, false);
                int $changed$iv$iv12 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, str11);
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv12 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer3, modifier$iv6);
                factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv14 = (($changed$iv$iv12 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str10);
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv7 = factory$iv$iv$iv6;
                    $composer3.createNode(factory$iv$iv$iv7);
                } else {
                    factory$iv$iv$iv7 = factory$iv$iv$iv6;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv12, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv12 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv12);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv13, ComposeUiNode.Companion.getSetModifier());
                int i112 = ($changed$iv$iv$iv14 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope5 = BoxScopeInstance.INSTANCE;
                int i113 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 878902754, "C160@8084L11,161@8194L11,159@8004L14,157@7917L406:GroupChatScreen.kt#2girbn");
                $composer3.startReplaceGroup(-664385382);
                ComposerKt.sourceInformation($composer3, "156@7771L49,156@7871L11,156@7766L134");
                if (GroupChatScreen$lambda$12(input$delegate2).length() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    TextKt.Text--4IGK_g(LangKt.t("发消息，@ 点名 Bot", "Message — @ to address a bot", $composer3, 54), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getBody-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                }
                $composer3.endReplaceGroup();
                String strGroupChatScreen$lambda$13 = GroupChatScreen$lambda$12(input$delegate2);
                TextStyle textStyle2 = new TextStyle(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), MibotType.INSTANCE.getBody-XSAIIZE(), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null);
                MaterialTheme materialTheme2 = MaterialTheme.INSTANCE;
                int $changed$iv$iv$iv15 = MaterialTheme.$stable;
                Brush solidColor2 = new SolidColor(materialTheme2.getColorScheme($composer3, $changed$iv$iv$iv15).getPrimary-0d7_KjU(), (DefaultConstructorMarker) null);
                Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                $composer3.startReplaceGroup(-664377235);
                ComposerKt.sourceInformation($composer3, "CC(remember):GroupChatScreen.kt#9igjgp");
                value$iv3 = $composer3.rememberedValue();
                if (value$iv3 == Composer.Companion.getEmpty()) {
                    input$delegate3 = input$delegate2;
                    value$iv3 = new Function1() { // from class: com.openminis.app.mibot.groups.GroupChatScreenKt$$ExternalSyntheticLambda4
                        public final Object invoke(Object obj) {
                            return GroupChatScreenKt.GroupChatScreen$lambda$35$lambda$34$lambda$30$lambda$29$lambda$28(input$delegate3, (String) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv3);
                } else {
                    input$delegate3 = input$delegate2;
                }
                $composer3.endReplaceGroup();
                BasicTextFieldKt.BasicTextField(strGroupChatScreen$lambda$13, (Function1) value$iv3, modifierFillMaxWidth$default4, false, false, textStyle2, (KeyboardOptions) null, (KeyboardActions) null, false, 6, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, solidColor2, (Function3) null, $composer3, 805306800, 0, 48600);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (busy) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                canSend = z3;
                Modifier modifier5 = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(44));
                if (busy) {
                    $composer3.startReplaceGroup(-1627178483);
                    ComposerKt.sourceInformation($composer3, "169@8569L11");
                    modifier = BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.getCircleShape()), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary-0d7_KjU(), (Shape) null, 2, (Object) null);
                } else {
                    $composer3.startReplaceGroup(-1627178483);
                    ComposerKt.sourceInformation($composer3, "169@8569L11");
                    modifier = BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.getCircleShape()), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary-0d7_KjU(), (Shape) null, 2, (Object) null);
                }
                $composer3.endReplaceGroup();
                Modifier modifierThen2 = modifier5.then(modifier);
                if (busy) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                $composer3.startReplaceGroup(-1627173908);
                ComposerKt.sourceInformation($composer3, "CC(remember):GroupChatScreen.kt#9igjgp");
                boolean zChanged2 = $composer3.changed(busy);
                if (($dirty & 14) == 4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z7 = zChanged2 | z5;
                ctx = ctx2;
                invalid$iv2 = z7 | $composer3.changedInstance(ctx);
                it$iv = $composer3.rememberedValue();
                if (invalid$iv2) {
                }
                str = groupId;
                Object value$iv13 = new Function0() { // from class: com.openminis.app.mibot.groups.GroupChatScreenKt$$ExternalSyntheticLambda5
                    public final Object invoke() {
                        return GroupChatScreenKt.GroupChatScreen$lambda$35$lambda$34$lambda$32$lambda$31(busy, str, ctx, input$delegate3);
                    }
                };
                $composer3.updateRememberedValue(value$iv13);
                it$iv = value$iv13;
                $composer3.endReplaceGroup();
                Modifier modifier$iv7 = ClickableKt.clickable-oSLSa3U$default(modifierThen2, z4, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv, 14, (Object) null);
                Alignment contentAlignment$iv6 = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv13 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv6, false);
                int $changed$iv$iv13 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, str11);
                compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv13 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer3, modifier$iv7);
                factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv16 = (($changed$iv$iv13 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str10);
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv9 = factory$iv$iv$iv8;
                    $composer3.createNode(factory$iv$iv$iv9);
                } else {
                    factory$iv$iv$iv9 = factory$iv$iv$iv8;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv13, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv13, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv13 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv13);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv14, ComposeUiNode.Companion.getSetModifier());
                int i114 = ($changed$iv$iv$iv16 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope6 = BoxScopeInstance.INSTANCE;
                int i115 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 880052575, "C:GroupChatScreen.kt#2girbn");
                if (busy) {
                    $composer3.startReplaceGroup(-664347792);
                    ComposerKt.sourceInformation($composer3, "175@8974L15,175@9012L11,175@8921L113");
                    IconKt.Icon-ww6aTOc(StopCircleKt.getStopCircle(Icons.Outlined.INSTANCE), LangKt.t("停止", "Stop", $composer3, 54), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnPrimary-0d7_KjU(), $composer3, 0, 4);
                    $composer3.endReplaceGroup();
                } else {
                    $composer3.startReplaceGroup(880191919);
                    ComposerKt.sourceInformation($composer3, "176@9114L15,176@9056L212");
                    ImageVector send2 = SendKt.getSend(Icons.AutoMirrored.Filled.INSTANCE);
                    String strT3 = LangKt.t("发送", "Send", $composer3, 54);
                    if (canSend) {
                        $composer3.startReplaceGroup(-664339704);
                        ComposerKt.sourceInformation($composer3, "176@9165L11");
                        j = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnPrimary-0d7_KjU();
                    } else {
                        $composer3.startReplaceGroup(-664338385);
                        ComposerKt.sourceInformation($composer3, "176@9206L11");
                        j = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
                    }
                    $composer3.endReplaceGroup();
                    IconKt.Icon-ww6aTOc(send2, strT3, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), j, $composer3, 384, 0);
                    $composer3.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (GroupChatScreen$lambda$15(confirmDelete$delegate2)) {
                $composer3.startReplaceGroup(-747918693);
                ComposerKt.sourceInformation($composer3, "CC(remember):GroupChatScreen.kt#9igjgp");
                it$iv2 = $composer3.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    confirmDelete$delegate = confirmDelete$delegate2;
                    Object value$iv14 = new Function0() { // from class: com.openminis.app.mibot.groups.GroupChatScreenKt$$ExternalSyntheticLambda6
                        public final Object invoke() {
                            return GroupChatScreenKt.GroupChatScreen$lambda$37$lambda$36(confirmDelete$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv14);
                    it$iv2 = value$iv14;
                } else {
                    confirmDelete$delegate = confirmDelete$delegate2;
                }
                Function0 function3 = (Function0) it$iv2;
                $composer3.endReplaceGroup();
                function1 = function0;
                $composer2 = $composer3;
                AndroidAlertDialog_androidKt.AlertDialog-Oix01E0(function3, ComposableLambdaKt.rememberComposableLambda(847667523, true, new AnonymousClass4(ctx, str, function1, confirmDelete$delegate), $composer3, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-100384443, true, new AnonymousClass5(confirmDelete$delegate), $composer3, 54), (Function2) null, ComposableSingletons$GroupChatScreenKt.INSTANCE.m24getLambda4$app_githubDebug(), ComposableSingletons$GroupChatScreenKt.INSTANCE.m25getLambda5$app_githubDebug(), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1772598, 0, 16276);
            } else {
                function1 = function0;
                $composer2 = $composer3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.groups.GroupChatScreenKt$$ExternalSyntheticLambda7
                public final Object invoke(Object obj, Object obj2) {
                    return GroupChatScreenKt.GroupChatScreen$lambda$38(str, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final List<GroupChat> GroupChatScreen$lambda$1(State<? extends List<GroupChat>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    private static final Set<String> GroupChatScreen$lambda$4(State<? extends Set<String>> state) {
        Object thisObj$iv = state.getValue();
        return (Set) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, String> GroupChatScreen$lambda$5(State<? extends Map<String, String>> state) {
        Object thisObj$iv = state.getValue();
        return (Map) thisObj$iv;
    }

    private static final String GroupChatScreen$lambda$12(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    private static final boolean GroupChatScreen$lambda$15(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void GroupChatScreen$lambda$16(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GroupChatScreen$lambda$35$lambda$23$lambda$22$lambda$20$lambda$19(GroupBot $m, MutableState $input$delegate) {
        $input$delegate.setValue(StringsKt.trimStart(StringsKt.trimEnd(GroupChatScreen$lambda$12($input$delegate)).toString() + " @" + $m.getName() + " ").toString());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GroupChatScreen$lambda$35$lambda$27$lambda$26(final List $messages, final List $members, final String $groupId, final boolean $busy, final State $notes$delegate, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        if ($messages.isEmpty()) {
            LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableSingletons$GroupChatScreenKt.INSTANCE.m21getLambda1$app_githubDebug(), 3, (Object) null);
        }
        final Function1 key$iv = new Function1() { // from class: com.openminis.app.mibot.groups.GroupChatScreenKt$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return GroupChatScreenKt.GroupChatScreen$lambda$35$lambda$27$lambda$26$lambda$24((GroupMessage) obj);
            }
        };
        final Function1 contentType$iv = new Function1() { // from class: com.openminis.app.mibot.groups.GroupChatScreenKt$GroupChatScreen$lambda$35$lambda$27$lambda$26$$inlined$items$default$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return m34invoke((GroupMessage) p1);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final Void m34invoke(GroupMessage groupMessage) {
                return null;
            }
        };
        $this$LazyColumn.items($messages.size(), new Function1<Integer, Object>() { // from class: com.openminis.app.mibot.groups.GroupChatScreenKt$GroupChatScreen$lambda$35$lambda$27$lambda$26$$inlined$items$default$2
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return key$iv.invoke($messages.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.openminis.app.mibot.groups.GroupChatScreenKt$GroupChatScreen$lambda$35$lambda$27$lambda$26$$inlined$items$default$3
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return contentType$iv.invoke($messages.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.groups.GroupChatScreenKt$GroupChatScreen$lambda$35$lambda$27$lambda$26$$inlined$items$default$4
            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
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
                GroupMessage m = (GroupMessage) $messages.get(it);
                $composer.startReplaceGroup(1975242412);
                ComposerKt.sourceInformation($composer, "C*138@6758L25:GroupChatScreen.kt#2girbn");
                GroupChatScreenKt.MessageBubble(m, $members, $composer, (($dirty & 14) >> 3) & 14);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(-1935201397, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.groups.GroupChatScreenKt$GroupChatScreen$2$4$1$3
            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                Intrinsics.checkNotNullParameter($this$item, "$this$item");
                ComposerKt.sourceInformation($composer, "C:GroupChatScreen.kt#2girbn");
                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1935201397, $changed, -1, "com.openminis.app.mibot.groups.GroupChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (GroupChatScreen.kt:140)");
                    }
                    String note = (String) GroupChatScreenKt.GroupChatScreen$lambda$5($notes$delegate).get($groupId);
                    if ($busy) {
                        $composer.startReplaceGroup(1975385507);
                        ComposerKt.sourceInformation($composer, "142@6903L36,142@6995L11,142@6898L161");
                        TextKt.Text--4IGK_g(LangKt.t("Bot 正在回复…", "Bots are replying…", $composer, 54), PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getSecondary-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3120, 0, 131056);
                        $composer.endReplaceGroup();
                    } else if (note != null) {
                        $composer.startReplaceGroup(1975580931);
                        ComposerKt.sourceInformation($composer, "143@7161L11,143@7096L129");
                        TextKt.Text--4IGK_g(note, PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getSecondary-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3120, 0, 131056);
                        $composer.endReplaceGroup();
                    } else {
                        $composer.startReplaceGroup(1975722756);
                        $composer.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }
        }), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object GroupChatScreen$lambda$35$lambda$27$lambda$26$lambda$24(GroupMessage it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GroupChatScreen$lambda$35$lambda$34$lambda$30$lambda$29$lambda$28(MutableState $input$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $input$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GroupChatScreen$lambda$35$lambda$34$lambda$32$lambda$31(boolean $busy, String $groupId, Context $ctx, MutableState $input$delegate) {
        GroupChats groupChats = GroupChats.INSTANCE;
        if ($busy) {
            groupChats.stop($groupId);
        } else {
            groupChats.send($ctx, $groupId, GroupChatScreen$lambda$12($input$delegate));
            $input$delegate.setValue("");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GroupChatScreen$lambda$37$lambda$36(MutableState $confirmDelete$delegate) {
        GroupChatScreen$lambda$16($confirmDelete$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.groups.GroupChatScreenKt$GroupChatScreen$4, reason: invalid class name */
    /* JADX INFO: compiled from: GroupChatScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmDelete$delegate;
        final /* synthetic */ Context $ctx;
        final /* synthetic */ String $groupId;
        final /* synthetic */ Function0<Unit> $onBack;

        AnonymousClass4(Context context, String str, Function0<Unit> function0, MutableState<Boolean> mutableState) {
            this.$ctx = context;
            this.$groupId = str;
            this.$onBack = function0;
            this.$confirmDelete$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Context $ctx, String $groupId, Function0 $onBack, MutableState $confirmDelete$delegate) {
            GroupChatScreenKt.GroupChatScreen$lambda$16($confirmDelete$delegate, false);
            GroupChats.INSTANCE.delete($ctx, $groupId);
            $onBack.invoke();
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C187@9655L68,187@9634L195:GroupChatScreen.kt#2girbn");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(847667523, $changed, -1, "com.openminis.app.mibot.groups.GroupChatScreen.<anonymous> (GroupChatScreen.kt:187)");
            }
            $composer.startReplaceGroup(-410219387);
            ComposerKt.sourceInformation($composer, "CC(remember):GroupChatScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$ctx) | $composer.changed(this.$groupId) | $composer.changed(this.$onBack);
            final Context context = this.$ctx;
            final String str = this.$groupId;
            final Function0<Unit> function0 = this.$onBack;
            final MutableState<Boolean> mutableState = this.$confirmDelete$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.mibot.groups.GroupChatScreenKt$GroupChatScreen$4$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return GroupChatScreenKt.AnonymousClass4.invoke$lambda$1$lambda$0(context, str, function0, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$GroupChatScreenKt.INSTANCE.m22getLambda2$app_githubDebug(), $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.groups.GroupChatScreenKt$GroupChatScreen$5, reason: invalid class name */
    /* JADX INFO: compiled from: GroupChatScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmDelete$delegate;

        AnonymousClass5(MutableState<Boolean> mutableState) {
            this.$confirmDelete$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $confirmDelete$delegate) {
            GroupChatScreenKt.GroupChatScreen$lambda$16($confirmDelete$delegate, false);
            return Unit.INSTANCE;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C191@9896L25,191@9875L75:GroupChatScreen.kt#2girbn");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-100384443, $changed, -1, "com.openminis.app.mibot.groups.GroupChatScreen.<anonymous> (GroupChatScreen.kt:191)");
            }
            $composer.startReplaceGroup(-410211718);
            ComposerKt.sourceInformation($composer, "CC(remember):GroupChatScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$confirmDelete$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.mibot.groups.GroupChatScreenKt$GroupChatScreen$5$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return GroupChatScreenKt.AnonymousClass5.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$GroupChatScreenKt.INSTANCE.m23getLambda3$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x0415  */
    /* JADX WARN: Code duplicated, block: B:102:0x0432  */
    /* JADX WARN: Code duplicated, block: B:104:0x0438  */
    /* JADX WARN: Code duplicated, block: B:105:0x0455  */
    /* JADX WARN: Code duplicated, block: B:111:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:114:0x0565  */
    /* JADX WARN: Code duplicated, block: B:117:0x0571  */
    /* JADX WARN: Code duplicated, block: B:118:0x0577  */
    /* JADX WARN: Code duplicated, block: B:129:0x0621  */
    /* JADX WARN: Code duplicated, block: B:130:0x0643  */
    /* JADX WARN: Code duplicated, block: B:133:0x06cf  */
    /* JADX WARN: Code duplicated, block: B:64:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:66:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:67:0x01da  */
    /* JADX WARN: Code duplicated, block: B:69:0x0215  */
    /* JADX WARN: Code duplicated, block: B:72:0x022c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0231  */
    /* JADX WARN: Code duplicated, block: B:76:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:79:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:80:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:91:0x0358  */
    /* JADX WARN: Code duplicated, block: B:94:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:95:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:97:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:98:0x03fa  */
    public static final void MessageBubble(final GroupMessage m, final List<GroupBot> list, Composer $composer, final int $changed) {
        Object element$iv;
        String botName;
        GroupBot it;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Composer $composer2;
        Alignment.Companion companion;
        Alignment.Horizontal horizontalAlignment$iv;
        int compositeKeyHash$iv$iv;
        Function0 factory$iv$iv$iv3;
        Function0 factory$iv$iv$iv4;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        Composer $composer$iv;
        long bg;
        long fg;
        Modifier modifier;
        int compositeKeyHash$iv$iv2;
        Function0 factory$iv$iv$iv5;
        Function0 factory$iv$iv$iv6;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        String text;
        String botId;
        String str;
        Composer $composer3 = $composer.startRestartGroup(-1524625883);
        ComposerKt.sourceInformation($composer3, "C(MessageBubble)200@10209L1714:GroupChatScreen.kt#2girbn");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(m) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(list) ? 32 : 16;
        }
        if (($dirty & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1524625883, $dirty, -1, "com.openminis.app.mibot.groups.MessageBubble (GroupChatScreen.kt:197)");
            }
            boolean mine = Intrinsics.areEqual(m.getRole(), GroupMessage.ROLE_USER);
            if (mine) {
                botName = "";
            } else {
                List<GroupBot> $this$firstOrNull$iv = list;
                Iterator it2 = $this$firstOrNull$iv.iterator();
                do {
                    if (!it2.hasNext()) {
                        element$iv = null;
                        break;
                    } else {
                        element$iv = it2.next();
                        it = (GroupBot) element$iv;
                    }
                } while (!Intrinsics.areEqual(it.getId(), m.getBotId()));
                GroupBot groupBot = (GroupBot) element$iv;
                if ((groupBot == null || (botName = groupBot.getName()) == null) && (botName = m.getBotName()) == null) {
                    botName = "Bot";
                }
            }
            String name = botName;
            Modifier modifier$iv = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Horizontal end = mine ? arrangement.getEnd() : arrangement.getStart();
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            Arrangement.Horizontal horizontalArrangement$iv = end;
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv7;
                $composer3.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv7;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv;
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope = RowScopeInstance.INSTANCE;
                int i2 = ((390 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 2065211897, "C209@10515L1402:GroupChatScreen.kt#2girbn");
                $composer3.startReplaceGroup(-487571001);
                ComposerKt.sourceInformation($composer3, "206@10413L43,207@10469L27");
                if (mine) {
                    $composer2 = $composer3;
                } else {
                    botId = m.getBotId();
                    if (botId == null) {
                        str = name;
                    } else {
                        str = botId;
                    }
                    $composer2 = $composer3;
                    GroupChatsPageKt.m38InitialAvatar6a0pyJM(name, str, Dp.constructor-impl(30), $composer3, 384, 0);
                    SpacerKt.Spacer(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer2, 6);
                }
                $composer2.endReplaceGroup();
                companion = Alignment.Companion;
                if (mine) {
                    horizontalAlignment$iv = companion.getEnd();
                } else {
                    horizontalAlignment$iv = companion.getStart();
                }
                ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier modifier$iv$iv = Modifier.Companion;
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv2 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, (String) r12);
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    factory$iv$iv$iv4 = factory$iv$iv$iv3;
                    $composer2.createNode(factory$iv$iv$iv4);
                } else {
                    factory$iv$iv$iv4 = factory$iv$iv$iv3;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                $composer$iv = $composer2;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i4 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 186731260, "C221@11221L686:GroupChatScreen.kt#2girbn");
                $composer$iv.startReplaceGroup(-2072187535);
                ComposerKt.sourceInformation($composer$iv, "210@10678L11,210@10615L150");
                if (!mine) {
                    TextKt.Text--4IGK_g(name, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(4), 0.0f, 0.0f, Dp.constructor-impl(2), 6, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getCaption-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer$iv, 3120, 0, 131056);
                }
                $composer$iv.endReplaceGroup();
                if (mine) {
                    $composer$iv.startReplaceGroup(-2072180009);
                    ComposerKt.sourceInformation($composer$iv, "212@10832L11");
                    long j = MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getPrimary-0d7_KjU();
                    $composer$iv.endReplaceGroup();
                    bg = j;
                } else if (m.getError()) {
                    $composer$iv.startReplaceGroup(-2072178050);
                    ComposerKt.sourceInformation($composer$iv, "213@10893L11");
                    long j2 = MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getErrorContainer-0d7_KjU();
                    $composer$iv.endReplaceGroup();
                    bg = j2;
                } else {
                    $composer$iv.startReplaceGroup(-2072176426);
                    ComposerKt.sourceInformation($composer$iv, "214@10956L6");
                    long j3 = MibotTokens.INSTANCE.card-WaAFU9c($composer$iv, 6);
                    $composer$iv.endReplaceGroup();
                    bg = j3;
                }
                if (mine) {
                    $composer$iv.startReplaceGroup(-2072173255);
                    ComposerKt.sourceInformation($composer$iv, "217@11043L11");
                    long j4 = MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getOnPrimary-0d7_KjU();
                    $composer$iv.endReplaceGroup();
                    fg = j4;
                } else if (m.getError()) {
                    $composer$iv.startReplaceGroup(-2072171232);
                    ComposerKt.sourceInformation($composer$iv, "218@11106L11");
                    long j5 = MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getOnErrorContainer-0d7_KjU();
                    $composer$iv.endReplaceGroup();
                    fg = j5;
                } else {
                    $composer$iv.startReplaceGroup(-2072169095);
                    ComposerKt.sourceInformation($composer$iv, "219@11173L11");
                    long j6 = MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getOnSurface-0d7_KjU();
                    $composer$iv.endReplaceGroup();
                    fg = j6;
                }
                Modifier modifier2 = SizeKt.widthIn-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(GroupTurnRunner.RANK_RESERVE), 1, (Object) null);
                $composer$iv.startReplaceGroup(-2072164449);
                ComposerKt.sourceInformation($composer$iv, "224@11356L62");
                if (!mine || m.getError()) {
                    modifier = BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM())), bg, (Shape) null, 2, (Object) null);
                } else {
                    modifier = FrostKt.frosted-vM50KUM(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM()), (FrostLevel) null, false, 0.0f, (HazeState) null, 0L, $composer$iv, 6, 62);
                }
                $composer$iv.endReplaceGroup();
                Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(modifier2.then(modifier), Dp.constructor-impl(12), Dp.constructor-impl(9));
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv3 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer$iv.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv2);
                factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv.startReusableNode();
                if ($composer$iv.getInserting()) {
                    factory$iv$iv$iv6 = factory$iv$iv$iv5;
                    $composer$iv.createNode(factory$iv$iv$iv6);
                } else {
                    factory$iv$iv$iv6 = factory$iv$iv$iv5;
                    $composer$iv.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer$iv);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv3);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i6 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 462759109, "C229@11654L239:GroupChatScreen.kt#2girbn");
                $composer$iv.startReplaceGroup(984759693);
                ComposerKt.sourceInformation($composer$iv, "230@11693L28");
                if (m.getError()) {
                    text = LangKt.t("回复失败：", "Reply failed: ", $composer$iv, 54) + m.getText();
                } else {
                    text = m.getText();
                }
                $composer$iv.endReplaceGroup();
                TextKt.Text--4IGK_g(text, (Modifier) null, fg, MibotType.INSTANCE.getBody-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.getBodyLine-XSAIIZE(), 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer$iv, 3072, 6, 130034);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer$iv.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i7 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            int i8 = ((390 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 2065211897, "C209@10515L1402:GroupChatScreen.kt#2girbn");
            $composer3.startReplaceGroup(-487571001);
            ComposerKt.sourceInformation($composer3, "206@10413L43,207@10469L27");
            if (mine) {
                botId = m.getBotId();
                if (botId == null) {
                    str = name;
                } else {
                    str = botId;
                }
                $composer2 = $composer3;
                GroupChatsPageKt.m38InitialAvatar6a0pyJM(name, str, Dp.constructor-impl(30), $composer3, 384, 0);
                SpacerKt.Spacer(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer2, 6);
            } else {
                $composer2 = $composer3;
            }
            $composer2.endReplaceGroup();
            companion = Alignment.Companion;
            if (mine) {
                horizontalAlignment$iv = companion.getEnd();
            } else {
                horizontalAlignment$iv = companion.getStart();
            }
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv$iv2 = Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv4 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv2);
            factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, (String) r12);
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv4 = factory$iv$iv$iv3;
                $composer2.createNode(factory$iv$iv$iv4);
            } else {
                factory$iv$iv$iv4 = factory$iv$iv$iv3;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv4);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
            int i9 = ($changed$iv$iv$iv4 >> 6) & 14;
            $composer$iv = $composer2;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            int i10 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 186731260, "C221@11221L686:GroupChatScreen.kt#2girbn");
            $composer$iv.startReplaceGroup(-2072187535);
            ComposerKt.sourceInformation($composer$iv, "210@10678L11,210@10615L150");
            if (!mine) {
                TextKt.Text--4IGK_g(name, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(4), 0.0f, 0.0f, Dp.constructor-impl(2), 6, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getCaption-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer$iv, 3120, 0, 131056);
            }
            $composer$iv.endReplaceGroup();
            if (mine) {
                $composer$iv.startReplaceGroup(-2072180009);
                ComposerKt.sourceInformation($composer$iv, "212@10832L11");
                long j7 = MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getPrimary-0d7_KjU();
                $composer$iv.endReplaceGroup();
                bg = j7;
            } else if (m.getError()) {
                $composer$iv.startReplaceGroup(-2072178050);
                ComposerKt.sourceInformation($composer$iv, "213@10893L11");
                long j8 = MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getErrorContainer-0d7_KjU();
                $composer$iv.endReplaceGroup();
                bg = j8;
            } else {
                $composer$iv.startReplaceGroup(-2072176426);
                ComposerKt.sourceInformation($composer$iv, "214@10956L6");
                long j9 = MibotTokens.INSTANCE.card-WaAFU9c($composer$iv, 6);
                $composer$iv.endReplaceGroup();
                bg = j9;
            }
            if (mine) {
                $composer$iv.startReplaceGroup(-2072173255);
                ComposerKt.sourceInformation($composer$iv, "217@11043L11");
                long j10 = MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getOnPrimary-0d7_KjU();
                $composer$iv.endReplaceGroup();
                fg = j10;
            } else if (m.getError()) {
                $composer$iv.startReplaceGroup(-2072171232);
                ComposerKt.sourceInformation($composer$iv, "218@11106L11");
                long j11 = MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getOnErrorContainer-0d7_KjU();
                $composer$iv.endReplaceGroup();
                fg = j11;
            } else {
                $composer$iv.startReplaceGroup(-2072169095);
                ComposerKt.sourceInformation($composer$iv, "219@11173L11");
                long j12 = MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getOnSurface-0d7_KjU();
                $composer$iv.endReplaceGroup();
                fg = j12;
            }
            Modifier modifier3 = SizeKt.widthIn-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(GroupTurnRunner.RANK_RESERVE), 1, (Object) null);
            $composer$iv.startReplaceGroup(-2072164449);
            ComposerKt.sourceInformation($composer$iv, "224@11356L62");
            if (mine) {
                modifier = BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM())), bg, (Shape) null, 2, (Object) null);
            } else {
                modifier = BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM())), bg, (Shape) null, 2, (Object) null);
            }
            $composer$iv.endReplaceGroup();
            Modifier modifier$iv3 = PaddingKt.padding-VpY3zN4(modifier3.then(modifier), Dp.constructor-impl(12), Dp.constructor-impl(9));
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv2 = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv5 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv3);
            factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv.startReusableNode();
            if ($composer$iv.getInserting()) {
                factory$iv$iv$iv6 = factory$iv$iv$iv5;
                $composer$iv.createNode(factory$iv$iv$iv6);
            } else {
                factory$iv$iv$iv6 = factory$iv$iv$iv5;
                $composer$iv.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv5);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
            int i11 = ($changed$iv$iv$iv5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            int i12 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 462759109, "C229@11654L239:GroupChatScreen.kt#2girbn");
            $composer$iv.startReplaceGroup(984759693);
            ComposerKt.sourceInformation($composer$iv, "230@11693L28");
            if (m.getError()) {
                text = LangKt.t("回复失败：", "Reply failed: ", $composer$iv, 54) + m.getText();
            } else {
                text = m.getText();
            }
            $composer$iv.endReplaceGroup();
            TextKt.Text--4IGK_g(text, (Modifier) null, fg, MibotType.INSTANCE.getBody-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.getBodyLine-XSAIIZE(), 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer$iv, 3072, 6, 130034);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer$iv.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.groups.GroupChatScreenKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return GroupChatScreenKt.MessageBubble$lambda$43(m, list, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
