package com.openminis.app.ui.chat;

import android.content.Context;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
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
import androidx.compose.foundation.text.selection.SelectionContainerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.DescriptionKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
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
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.profileinstaller.ProfileVerifier;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.openminis.app.R;
import com.openminis.app.data.repository.SkillRepository;
import com.openminis.app.ui.components.DialogTextFieldKt;
import com.openminis.app.ui.components.MinisButtonKt;
import com.openminis.app.ui.navigation.Routes;
import com.openminis.app.ui.sandbox.FileItem;
import com.openminis.app.ui.sandbox.FilePreviewScreenKt;
import com.openminis.app.ui.settings.SettingsComponentsKt;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: SessionSkillsSheet.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\u001a+\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\b\u001a\r\u0010\t\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\n\u001a\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\fH\u0000\u001a1\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0012H\u0003¢\u0006\u0002\u0010\u0013\u001a%\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\u0017\u001a \u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003H\u0002¨\u0006\u001a²\u0006\u0010\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00100\fX\u008a\u0084\u0002²\u0006\n\u0010\u001c\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\u0010\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\fX\u008a\u0084\u0002²\u0006\n\u0010\u001e\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020!X\u008a\u008e\u0002"}, d2 = {"SessionSkillsSheet", "", "sessionId", "", "skillRepository", "Lcom/openminis/app/data/repository/SkillRepository;", "onDismiss", "Lkotlin/Function0;", "(Ljava/lang/String;Lcom/openminis/app/data/repository/SkillRepository;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "EmptySkillsCard", "(Landroidx/compose/runtime/Composer;I)V", "sessionSkillOtherFiles", "", "all", "SessionSkillDetail", KnowledgeIndex.SKILL, "Lcom/openminis/app/data/repository/SkillRepository$Skill;", "onFileClick", "Lkotlin/Function1;", "(Lcom/openminis/app/data/repository/SkillRepository$Skill;Lcom/openminis/app/data/repository/SkillRepository;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "SessionSkillFilePreview", "skillId", "relativePath", "(Lcom/openminis/app/data/repository/SkillRepository;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "skillFileItem", "Lcom/openminis/app/ui/sandbox/FileItem;", "app_githubDebug", Routes.SKILLS, "searchQuery", "filteredSkills", "page", "Lcom/openminis/app/ui/chat/SessionSkillsPage;", "menuExpanded", ""}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SessionSkillsSheetKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmptySkillsCard$lambda$21(int i, Composer composer, int i2) {
        EmptySkillsCard(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SessionSkillDetail$lambda$27(SkillRepository.Skill skill, SkillRepository skillRepository, Function1 function1, int i, Composer composer, int i2) {
        SessionSkillDetail(skill, skillRepository, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SessionSkillFilePreview$lambda$29(SkillRepository skillRepository, String str, String str2, int i, Composer composer, int i2) {
        SessionSkillFilePreview(skillRepository, str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SessionSkillsSheet$lambda$18(String str, SkillRepository skillRepository, Function0 function0, int i, Composer composer, int i2) {
        SessionSkillsSheet(str, skillRepository, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void SessionSkillsSheet(final String sessionId, final SkillRepository skillRepository, final Function0<Unit> onDismiss, Composer $composer, final int $changed) {
        SkillRepository.Skill skill;
        ComposableLambda composableLambda;
        String strSubstringAfterLast$default;
        Composer $composer2;
        Object next;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(skillRepository, "skillRepository");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer $composer3 = $composer.startRestartGroup(402116628);
        ComposerKt.sourceInformation($composer3, "C(SessionSkillsSheet)P(1,2)81@3834L16,94@4670L225,102@4920L31,103@4983L7,104@5028L7,105@5062L283,117@5487L21,118@5525L70,123@5843L64,123@5813L94,136@6369L142,152@6917L7394,128@5940L8371:SessionSkillsSheet.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(sessionId) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(skillRepository) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(onDismiss) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(402116628, $dirty2, -1, "com.openminis.app.ui.chat.SessionSkillsSheet (SessionSkillsSheet.kt:80)");
            }
            final State skills$delegate = SnapshotStateKt.collectAsState(skillRepository.getSkills(), null, $composer3, 0, 1);
            List<SkillRepository.Skill> listSessionSkillsSheet$lambda$0 = SessionSkillsSheet$lambda$0(skills$delegate);
            $composer3.startReplaceGroup(1709545850);
            ComposerKt.sourceInformation($composer3, "CC(remember):SessionSkillsSheet.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(listSessionSkillsSheet$lambda$0);
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                SnapshotStateMap $this$SessionSkillsSheet_u24lambda_u242_u24lambda_u241 = SnapshotStateKt.mutableStateMapOf();
                for (SkillRepository.Skill skill2 : SessionSkillsSheet$lambda$0(skills$delegate)) {
                    $this$SessionSkillsSheet_u24lambda_u242_u24lambda_u241.put(skill2.getId(), Boolean.valueOf(skillRepository.isEnabledForSession(skill2.getId(), sessionId)));
                }
                $composer3.updateRememberedValue($this$SessionSkillsSheet_u24lambda_u242_u24lambda_u241);
                it$iv = $this$SessionSkillsSheet_u24lambda_u242_u24lambda_u241;
            }
            SnapshotStateMap overrides = (SnapshotStateMap) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1709553656);
            ComposerKt.sourceInformation($composer3, "CC(remember):SessionSkillsSheet.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv2 = mutableStateMutableStateOf$default;
            }
            final MutableState searchQuery$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context context = (Context) objConsume;
            ProvidableCompositionLocal<HapticFeedback> localHapticFeedback = CompositionLocalsKt.getLocalHapticFeedback();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(localHapticFeedback);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            HapticFeedback haptic = (HapticFeedback) objConsume2;
            List<SkillRepository.Skill> listSessionSkillsSheet$lambda$1 = SessionSkillsSheet$lambda$0(skills$delegate);
            $composer3.startReplaceGroup(1709558452);
            ComposerKt.sourceInformation($composer3, "CC(remember):SessionSkillsSheet.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changed(listSessionSkillsSheet$lambda$1);
            Object it$iv3 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.openminis.app.ui.chat.SessionSkillsSheetKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SessionSkillsSheetKt.SessionSkillsSheet$lambda$8$lambda$7(searchQuery$delegate, skills$delegate);
                    }
                });
                $composer3.updateRememberedValue(value$iv);
                it$iv3 = value$iv;
            }
            State filteredSkills$delegate = (State) it$iv3;
            $composer3.endReplaceGroup();
            ScrollState listScroll = ScrollKt.rememberScrollState(0, $composer3, 0, 1);
            $composer3.startReplaceGroup(1709573055);
            ComposerKt.sourceInformation($composer3, "CC(remember):SessionSkillsSheet.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SessionSkillsPage.List.INSTANCE, null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv4 = value$iv2;
            }
            final MutableState page$delegate = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            String id = SessionSkillsSheet$lambda$11(page$delegate).getSkillId();
            if (id != null) {
                int i = 0;
                Iterator<T> it = SessionSkillsSheet$lambda$0(skills$delegate).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    SkillRepository.Skill it2 = (SkillRepository.Skill) next;
                    int i2 = i;
                    if (Intrinsics.areEqual(it2.getId(), id)) {
                        break;
                    } else {
                        i = i2;
                    }
                }
                skill = (SkillRepository.Skill) next;
            } else {
                skill = null;
            }
            SkillRepository.Skill pageSkill = skill;
            boolean pageSkillGone = SessionSkillsSheet$lambda$11(page$delegate).getSkillId() != null && pageSkill == null;
            Boolean boolValueOf = Boolean.valueOf(pageSkillGone);
            $composer3.startReplaceGroup(1709583225);
            ComposerKt.sourceInformation($composer3, "CC(remember):SessionSkillsSheet.kt#9igjgp");
            boolean invalid$iv3 = $composer3.changed(pageSkillGone);
            Object it$iv5 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = (Function2) new SessionSkillsSheetKt$SessionSkillsSheet$1$1(pageSkillGone, page$delegate, null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv5 = value$iv3;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv5, $composer3, 0);
            SessionSkillsPage currentPage = SessionSkillsSheet$lambda$11(page$delegate);
            $composer3.startReplaceGroup(1709587658);
            ComposerKt.sourceInformation($composer3, "130@6034L45");
            if (Intrinsics.areEqual(currentPage, SessionSkillsPage.List.INSTANCE)) {
                strSubstringAfterLast$default = StringResources_androidKt.stringResource(R.string.session_skills_title, $composer3, 0);
                composableLambda = null;
            } else if (currentPage instanceof SessionSkillsPage.Detail) {
                String name = pageSkill != null ? pageSkill.getName() : null;
                strSubstringAfterLast$default = name == null ? "" : name;
                composableLambda = null;
            } else {
                if (!(currentPage instanceof SessionSkillsPage.File)) {
                    throw new NoWhenBranchMatchedException();
                }
                composableLambda = null;
                strSubstringAfterLast$default = StringsKt.substringAfterLast$default(((SessionSkillsPage.File) currentPage).getRelativePath(), IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
            }
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1709605741);
            ComposerKt.sourceInformation($composer3, "143@6604L295");
            ComposableLambda composableLambdaRememberComposableLambda = Intrinsics.areEqual(currentPage, SessionSkillsPage.List.INSTANCE) ? composableLambda : ComposableLambdaKt.rememberComposableLambda(-540771772, true, new AnonymousClass2(currentPage, page$delegate), $composer3, 54);
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1709600135);
            ComposerKt.sourceInformation($composer3, "CC(remember):SessionSkillsSheet.kt#9igjgp");
            Object it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.SessionSkillsSheetKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(SessionSkillsSheetKt.SessionSkillsSheet$lambda$17$lambda$16(page$delegate));
                    }
                };
                $composer3.updateRememberedValue(value$iv4);
                it$iv6 = value$iv4;
            }
            $composer3.endReplaceGroup();
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(currentPage, pageSkill, skillRepository, listScroll, page$delegate, skills$delegate, searchQuery$delegate, filteredSkills$delegate, overrides, sessionId, haptic, context);
            $composer2 = $composer3;
            StandardChatSheetKt.StandardChatSheet(strSubstringAfterLast$default, onDismiss, composableLambdaRememberComposableLambda, 0.0f, (Function0) it$iv6, ComposableLambdaKt.rememberComposableLambda(1875962222, true, anonymousClass4, $composer2, 54), $composer2, (($dirty2 >> 3) & 112) | 221184, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.SessionSkillsSheetKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SessionSkillsSheetKt.SessionSkillsSheet$lambda$18(sessionId, skillRepository, onDismiss, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<SkillRepository.Skill> SessionSkillsSheet$lambda$0(State<? extends List<SkillRepository.Skill>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SessionSkillsSheet$lambda$4(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SessionSkillsSheet$lambda$5(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<SkillRepository.Skill> SessionSkillsSheet$lambda$9(State<? extends List<SkillRepository.Skill>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0084  */
    public static final List SessionSkillsSheet$lambda$8$lambda$7(MutableState $searchQuery$delegate, State $skills$delegate) {
        boolean z;
        String q = StringsKt.trim((CharSequence) SessionSkillsSheet$lambda$4($searchQuery$delegate)).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(q, "toLowerCase(...)");
        if (q.length() == 0) {
            return SessionSkillsSheet$lambda$0($skills$delegate);
        }
        Iterable $this$filter$iv = SessionSkillsSheet$lambda$0($skills$delegate);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            SkillRepository.Skill it = (SkillRepository.Skill) element$iv$iv;
            String lowerCase = it.getName().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) q, false, 2, (Object) null)) {
                z = true;
            } else {
                String lowerCase2 = it.getDescription().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) q, false, 2, (Object) null)) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    private static final SessionSkillsPage SessionSkillsSheet$lambda$11(MutableState<SessionSkillsPage> mutableState) {
        MutableState<SessionSkillsPage> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SessionSkillsSheet$lambda$12(MutableState<SessionSkillsPage> mutableState, SessionSkillsPage sessionSkillsPage) {
        mutableState.setValue(sessionSkillsPage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SessionSkillsSheet$lambda$17$lambda$16(MutableState $page$delegate) {
        if (Intrinsics.areEqual(SessionSkillsSheet$lambda$11($page$delegate), SessionSkillsPage.List.INSTANCE)) {
            return false;
        }
        $page$delegate.setValue(SessionSkillsSheet$lambda$11($page$delegate).back());
        return true;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.SessionSkillsSheetKt$SessionSkillsSheet$2, reason: invalid class name */
    /* JADX INFO: compiled from: SessionSkillsSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ SessionSkillsPage $currentPage;
        final /* synthetic */ MutableState<SessionSkillsPage> $page$delegate;

        AnonymousClass2(SessionSkillsPage sessionSkillsPage, MutableState<SessionSkillsPage> mutableState) {
            this.$currentPage = sessionSkillsPage;
            this.$page$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(SessionSkillsPage $currentPage, MutableState $page$delegate) {
            SessionSkillsSheetKt.SessionSkillsSheet$lambda$12($page$delegate, $currentPage.back());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C144@6643L29,144@6622L263:SessionSkillsSheet.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-540771772, $changed, -1, "com.openminis.app.ui.chat.SessionSkillsSheet.<anonymous> (SessionSkillsSheet.kt:144)");
            }
            $composer.startReplaceGroup(778589141);
            ComposerKt.sourceInformation($composer, "CC(remember):SessionSkillsSheet.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$currentPage);
            final SessionSkillsPage sessionSkillsPage = this.$currentPage;
            final MutableState<SessionSkillsPage> mutableState = this.$page$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.SessionSkillsSheetKt$SessionSkillsSheet$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SessionSkillsSheetKt.AnonymousClass2.invoke$lambda$1$lambda$0(sessionSkillsPage, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            IconButtonKt.IconButton((Function0) it$iv, null, false, null, null, ComposableSingletons$SessionSkillsSheetKt.INSTANCE.m10626getLambda1$app_githubDebug(), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.SessionSkillsSheetKt$SessionSkillsSheet$4, reason: invalid class name */
    /* JADX INFO: compiled from: SessionSkillsSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ SessionSkillsPage $currentPage;
        final /* synthetic */ State<List<SkillRepository.Skill>> $filteredSkills$delegate;
        final /* synthetic */ HapticFeedback $haptic;
        final /* synthetic */ ScrollState $listScroll;
        final /* synthetic */ SnapshotStateMap<String, Boolean> $overrides;
        final /* synthetic */ MutableState<SessionSkillsPage> $page$delegate;
        final /* synthetic */ SkillRepository.Skill $pageSkill;
        final /* synthetic */ MutableState<String> $searchQuery$delegate;
        final /* synthetic */ String $sessionId;
        final /* synthetic */ SkillRepository $skillRepository;
        final /* synthetic */ State<List<SkillRepository.Skill>> $skills$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass4(SessionSkillsPage sessionSkillsPage, SkillRepository.Skill skill, SkillRepository skillRepository, ScrollState scrollState, MutableState<SessionSkillsPage> mutableState, State<? extends List<SkillRepository.Skill>> state, MutableState<String> mutableState2, State<? extends List<SkillRepository.Skill>> state2, SnapshotStateMap<String, Boolean> snapshotStateMap, String str, HapticFeedback hapticFeedback, Context context) {
            this.$currentPage = sessionSkillsPage;
            this.$pageSkill = skill;
            this.$skillRepository = skillRepository;
            this.$listScroll = scrollState;
            this.$page$delegate = mutableState;
            this.$skills$delegate = state;
            this.$searchQuery$delegate = mutableState2;
            this.$filteredSkills$delegate = state2;
            this.$overrides = snapshotStateMap;
            this.$sessionId = str;
            this.$haptic = hapticFeedback;
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            ComposerKt.sourceInformation($composer, "C170@7630L6675:SessionSkillsSheet.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1875962222, $changed, -1, "com.openminis.app.ui.chat.SessionSkillsSheet.<anonymous> (SessionSkillsSheet.kt:153)");
            }
            SessionSkillsPage sessionSkillsPage = this.$currentPage;
            if (sessionSkillsPage instanceof SessionSkillsPage.Detail) {
                $composer.startReplaceGroup(-1633184306);
                ComposerKt.sourceInformation($composer, "159@7214L61,156@7054L244");
                if (this.$pageSkill != null) {
                    SkillRepository.Skill skill = this.$pageSkill;
                    SkillRepository skillRepository = this.$skillRepository;
                    $composer.startReplaceGroup(778607445);
                    ComposerKt.sourceInformation($composer, "CC(remember):SessionSkillsSheet.kt#9igjgp");
                    boolean invalid$iv = $composer.changed(this.$pageSkill);
                    final SkillRepository.Skill skill2 = this.$pageSkill;
                    final MutableState<SessionSkillsPage> mutableState = this.$page$delegate;
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv = new Function1() { // from class: com.openminis.app.ui.chat.SessionSkillsSheetKt$SessionSkillsSheet$4$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SessionSkillsSheetKt.AnonymousClass4.invoke$lambda$1$lambda$0(skill2, mutableState, (String) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    SessionSkillsSheetKt.SessionSkillDetail(skill, skillRepository, (Function1) it$iv, $composer, 0);
                }
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            if (sessionSkillsPage instanceof SessionSkillsPage.File) {
                $composer.startReplaceGroup(-1632772657);
                ComposerKt.sourceInformation($composer, "165@7431L82");
                SessionSkillsSheetKt.SessionSkillFilePreview(this.$skillRepository, ((SessionSkillsPage.File) this.$currentPage).getId(), ((SessionSkillsPage.File) this.$currentPage).getRelativePath(), $composer, 0);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual(sessionSkillsPage, SessionSkillsPage.List.INSTANCE)) {
                $composer.startReplaceGroup(778598894);
                $composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
            }
            $composer.startReplaceGroup(778619964);
            $composer.endReplaceGroup();
            Modifier modifier$iv = ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), this.$listScroll, false, null, false, 14, null);
            State<List<SkillRepository.Skill>> state = this.$skills$delegate;
            final MutableState<String> mutableState2 = this.$searchQuery$delegate;
            final State<List<SkillRepository.Skill>> state2 = this.$filteredSkills$delegate;
            final SnapshotStateMap<String, Boolean> snapshotStateMap = this.$overrides;
            final SkillRepository skillRepository2 = this.$skillRepository;
            final String str = this.$sessionId;
            MutableState<SessionSkillsPage> mutableState3 = this.$page$delegate;
            HapticFeedback hapticFeedback = this.$haptic;
            Context context = this.$context;
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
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
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1262094959, "C:SessionSkillsSheet.kt#6dln9g");
            if (SessionSkillsSheetKt.SessionSkillsSheet$lambda$0(state).isEmpty()) {
                $composer.startReplaceGroup(1261916026);
                ComposerKt.sourceInformation($composer, "176@7810L17");
                SessionSkillsSheetKt.EmptySkillsCard($composer, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1262168955);
                ComposerKt.sourceInformation($composer, "182@8086L50,181@8030L20,179@7936L438,193@8659L2231,295@14230L51");
                String strSessionSkillsSheet$lambda$4 = SessionSkillsSheetKt.SessionSkillsSheet$lambda$4(mutableState2);
                String strStringResource = StringResources_androidKt.stringResource(R.string.skills_search_placeholder, $composer, 0);
                Modifier modifierM839paddingqDBjuR0$default = PaddingKt.m839paddingqDBjuR0$default(PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), 0.0f, 2, null), 0.0f, Dp.m7946constructorimpl(12), 0.0f, 0.0f, 13, null);
                $composer.startReplaceGroup(-513474773);
                ComposerKt.sourceInformation($composer, "CC(remember):SessionSkillsSheet.kt#9igjgp");
                Object it$iv2 = $composer.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.chat.SessionSkillsSheetKt$SessionSkillsSheet$4$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SessionSkillsSheetKt.AnonymousClass4.invoke$lambda$9$lambda$3$lambda$2(mutableState2, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer.endReplaceGroup();
                DialogTextFieldKt.DialogTextField(strSessionSkillsSheet$lambda$4, (Function1) it$iv2, modifierM839paddingqDBjuR0$default, strStringResource, false, true, false, false, 0, null, null, null, null, null, null, $composer, 197040, 0, 32720);
                Modifier modifier$iv2 = PaddingKt.m839paddingqDBjuR0$default(PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(16), 0.0f, 0.0f, 13, null), Dp.m7946constructorimpl(32), 0.0f, Dp.m7946constructorimpl(8), 0.0f, 10, null);
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv2 = (390 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function1 = constructor2;
                    $composer.createNode(function1);
                } else {
                    function1 = constructor2;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i4 = ((390 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u249_u24lambda_u248 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -1268984908, "C201@8996L56,202@9100L10,203@9169L11,200@8959L365,207@9345L38,211@9601L270,210@9550L649,224@10271L272,223@10220L652:SessionSkillsSheet.kt#6dln9g");
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.session_skills_header_installed, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, TextUnitKt.getSp(0.5d), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 12779520, 0, 65370);
                SpacerKt.Spacer(RowScope.weight$default($this$invoke_u24lambda_u249_u24lambda_u248, Modifier.INSTANCE, 1.0f, false, 2, null), $composer, 0);
                $composer.startReplaceGroup(97631236);
                ComposerKt.sourceInformation($composer, "CC(remember):SessionSkillsSheet.kt#9igjgp");
                boolean invalid$iv2 = $composer.changed(state2) | $composer.changed(snapshotStateMap) | $composer.changedInstance(skillRepository2) | $composer.changed(str);
                Object it$iv3 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.SessionSkillsSheetKt$SessionSkillsSheet$4$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SessionSkillsSheetKt.AnonymousClass4.invoke$lambda$9$lambda$8$lambda$5$lambda$4(snapshotStateMap, skillRepository2, str, state2);
                        }
                    };
                    $composer.updateRememberedValue(value$iv3);
                    it$iv3 = value$iv3;
                }
                $composer.endReplaceGroup();
                MinisButtonKt.MinisTextButton((Function0) it$iv3, null, false, null, null, null, null, PaddingKt.m829PaddingValuesYgX7TsA(Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(0)), null, ComposableSingletons$SessionSkillsSheetKt.INSTANCE.m10627getLambda2$app_githubDebug(), $composer, 817889280, 382);
                $composer.startReplaceGroup(97652678);
                ComposerKt.sourceInformation($composer, "CC(remember):SessionSkillsSheet.kt#9igjgp");
                boolean invalid$iv3 = $composer.changed(state2) | $composer.changed(snapshotStateMap) | $composer.changedInstance(skillRepository2) | $composer.changed(str);
                Object it$iv4 = $composer.rememberedValue();
                if (invalid$iv3 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.SessionSkillsSheetKt$SessionSkillsSheet$4$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SessionSkillsSheetKt.AnonymousClass4.invoke$lambda$9$lambda$8$lambda$7$lambda$6(snapshotStateMap, skillRepository2, str, state2);
                        }
                    };
                    $composer.updateRememberedValue(value$iv4);
                    it$iv4 = value$iv4;
                }
                $composer.endReplaceGroup();
                MinisButtonKt.MinisTextButton((Function0) it$iv4, null, false, null, null, null, null, PaddingKt.m829PaddingValuesYgX7TsA(Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(0)), null, ComposableSingletons$SessionSkillsSheetKt.INSTANCE.m10628getLambda3$app_githubDebug(), $composer, 817889280, 382);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (SessionSkillsSheetKt.SessionSkillsSheet$lambda$9(state2).isEmpty()) {
                    $composer.startReplaceGroup(1265049847);
                    ComposerKt.sourceInformation($composer, "240@10997L60,241@11105L10,242@11173L11,239@10960L428");
                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.skills_search_no_match, new Object[]{SessionSkillsSheetKt.SessionSkillsSheet$lambda$4(mutableState2)}, $composer, 0), PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(32), Dp.m7946constructorimpl(24)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 48, 0, 65528);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(1265592347);
                    ComposerKt.sourceInformation($composer, "249@11484L46,250@11554L2640,248@11434L2760");
                    SettingsComponentsKt.SettingsSection(null, StringResources_androidKt.stringResource(R.string.session_skills_footer, $composer, 0), null, ComposableLambdaKt.rememberComposableLambda(-1710825204, true, new SessionSkillsSheetKt$SessionSkillsSheet$4$2$3(state2, snapshotStateMap, skillRepository2, str, mutableState3, hapticFeedback, context), $composer, 54), $composer, 3072, 5);
                    $composer.endReplaceGroup();
                }
                SpacerKt.Spacer(PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(24), 7, null), $composer, 6);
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
        public static final Unit invoke$lambda$1$lambda$0(SkillRepository.Skill $pageSkill, MutableState $page$delegate, String path) {
            Intrinsics.checkNotNullParameter(path, "path");
            SessionSkillsSheetKt.SessionSkillsSheet$lambda$12($page$delegate, new SessionSkillsPage.File($pageSkill.getId(), path));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$3$lambda$2(MutableState $searchQuery$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            SessionSkillsSheetKt.SessionSkillsSheet$lambda$5($searchQuery$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$8$lambda$5$lambda$4(SnapshotStateMap $overrides, SkillRepository $skillRepository, String $sessionId, State $filteredSkills$delegate) {
            for (SkillRepository.Skill skill : SessionSkillsSheetKt.SessionSkillsSheet$lambda$9($filteredSkills$delegate)) {
                $overrides.put(skill.getId(), true);
                $skillRepository.setSessionOverride($sessionId, skill.getId(), true);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$8$lambda$7$lambda$6(SnapshotStateMap $overrides, SkillRepository $skillRepository, String $sessionId, State $filteredSkills$delegate) {
            for (SkillRepository.Skill skill : SessionSkillsSheetKt.SessionSkillsSheet$lambda$9($filteredSkills$delegate)) {
                $overrides.put(skill.getId(), false);
                $skillRepository.setSessionOverride($sessionId, skill.getId(), false);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EmptySkillsCard(Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        Composer $composer2 = $composer.startRestartGroup(-1949523476);
        ComposerKt.sourceInformation($composer2, "C(EmptySkillsCard)303@14363L1157:SessionSkillsSheet.kt#6dln9g");
        if ($changed != 0 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1949523476, $changed, -1, "com.openminis.app.ui.chat.EmptySkillsCard (SessionSkillsSheet.kt:302)");
            }
            Modifier modifier$iv = PaddingKt.m837paddingVpY3zN4$default(PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(20), 0.0f, 0.0f, 13, null), Dp.m7946constructorimpl(16), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function0 = constructor;
                $composer2.createNode(function0);
            } else {
                function0 = constructor;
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
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i2 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1115222289, "C309@14516L998:SessionSkillsSheet.kt#6dln9g");
            Modifier modifier$iv$iv = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(32), 1, null);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, centerHorizontally, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            int $changed$iv$iv2 = (438 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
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
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i4 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 45049414, "C320@14961L11,316@14782L241,323@15058L51,324@15149L10,325@15210L11,322@15036L217,328@15288L54,329@15382L10,330@15442L11,327@15266L238:SessionSkillsSheet.kt#6dln9g");
            ImageVector description = DescriptionKt.getDescription(Icons.Outlined.INSTANCE);
            Modifier modifierM887size3ABfNKs = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(36));
            long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant();
            IconKt.m2682Iconww6aTOc(description, (String) null, modifierM887size3ABfNKs, Color.m5201copywmQWz5c(onSurfaceVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant) : 0.3f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant) : 0.0f), $composer2, 432, 0);
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.session_skills_empty_title, $composer2, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, 0, 0, 65530);
            String strStringResource = StringResources_androidKt.stringResource(R.string.session_skills_empty_subtitle, $composer2, 0);
            TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall();
            long onSurfaceVariant2 = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant();
            TextKt.m3225Text4IGK_g(strStringResource, (Modifier) null, Color.m5201copywmQWz5c(onSurfaceVariant2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant2) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant2) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall, $composer2, 0, 0, 65530);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.SessionSkillsSheetKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SessionSkillsSheetKt.EmptySkillsCard$lambda$21($changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final List<String> sessionSkillOtherFiles(List<String> all) {
        Intrinsics.checkNotNullParameter(all, "all");
        List<String> $this$filterNot$iv = all;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterNot$iv) {
            String it = (String) element$iv$iv;
            if (!StringsKt.equals(it, "SKILL.md", true)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SessionSkillDetail(final SkillRepository.Skill skill, final SkillRepository skillRepository, final Function1<? super String, Unit> function1, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        Composer $composer2 = $composer.startRestartGroup(-2069633068);
        ComposerKt.sourceInformation($composer2, "C(SessionSkillDetail)P(1,2)373@16853L117,376@16992L200,383@17288L21,380@17197L1614:SessionSkillsSheet.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(skill) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(skillRepository) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if (($dirty & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2069633068, $dirty, -1, "com.openminis.app.ui.chat.SessionSkillDetail (SessionSkillsSheet.kt:370)");
            }
            String id = skill.getId();
            long updatedAt = skill.getUpdatedAt();
            $composer2.startReplaceGroup(537392755);
            ComposerKt.sourceInformation($composer2, "CC(remember):SessionSkillsSheet.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(id) | $composer2.changed(updatedAt);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object skillFile = skillRepository.readSkillFile(skill.getId(), "SKILL.md");
                if (skillFile == null) {
                    skillFile = skill.getBody();
                }
                Object value$iv = skillFile;
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final String skillMd = (String) it$iv;
            $composer2.endReplaceGroup();
            String id2 = skill.getId();
            long updatedAt2 = skill.getUpdatedAt();
            $composer2.startReplaceGroup(537397286);
            ComposerKt.sourceInformation($composer2, "CC(remember):SessionSkillsSheet.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changed(id2) | $composer2.changed(updatedAt2);
            int $i$f$cache = 0;
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Iterable $this$map$iv = sessionSkillOtherFiles(skillRepository.listSkillFiles(skill.getId()));
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    boolean invalid$iv3 = invalid$iv2;
                    String it = (String) item$iv$iv;
                    destination$iv$iv.add(TuplesKt.to(it, Boolean.valueOf(skillFileItem(skillRepository, skill.getId(), it).isImageFile())));
                    invalid$iv2 = invalid$iv3;
                    $i$f$cache = $i$f$cache;
                }
                Object value$iv2 = (List) destination$iv$iv;
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            List otherFiles = (List) it$iv2;
            $composer2.endReplaceGroup();
            Modifier modifier$iv$iv = ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, null, false, 14, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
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
                function0 = constructor;
                $composer2.createNode(function0);
            } else {
                function0 = constructor;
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
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1616783393, "C385@17365L557,385@17328L594,419@18754L51:SessionSkillsSheet.kt#6dln9g");
            SettingsComponentsKt.SettingsSection("SKILL.md", null, null, ComposableLambdaKt.rememberComposableLambda(-677854022, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.SessionSkillsSheetKt$SessionSkillDetail$1$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope SettingsSection, Composer $composer3, int $changed2) {
                    Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                    ComposerKt.sourceInformation($composer3, "C386@17398L514,386@17379L533:SessionSkillsSheet.kt#6dln9g");
                    if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-677854022, $changed2, -1, "com.openminis.app.ui.chat.SessionSkillDetail.<anonymous>.<anonymous> (SessionSkillsSheet.kt:386)");
                        }
                        final String str = skillMd;
                        SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(-1232508835, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.SessionSkillsSheetKt$SessionSkillDetail$1$1.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed3) {
                                ComposerKt.sourceInformation($composer4, "C389@17500L10,394@17737L11,387@17416L482:SessionSkillsSheet.kt#6dln9g");
                                if (($changed3 & 3) == 2 && $composer4.getSkipping()) {
                                    $composer4.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1232508835, $changed3, -1, "com.openminis.app.ui.chat.SessionSkillDetail.<anonymous>.<anonymous>.<anonymous> (SessionSkillsSheet.kt:387)");
                                }
                                TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodySmall();
                                TextStyle textStyleM7406copyp1EtxEg = bodySmall.m7406copyp1EtxEg((16777183 & 1) != 0 ? bodySmall.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? bodySmall.spanStyle.getFontSize() : TextUnitKt.getSp(12), (16777183 & 4) != 0 ? bodySmall.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? bodySmall.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? bodySmall.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? bodySmall.spanStyle.getFontFamily() : FontFamily.INSTANCE.getMonospace(), (16777183 & 64) != 0 ? bodySmall.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? bodySmall.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? bodySmall.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? bodySmall.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? bodySmall.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? bodySmall.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? bodySmall.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? bodySmall.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? bodySmall.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? bodySmall.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? bodySmall.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? bodySmall.paragraphStyle.getLineHeight() : TextUnitKt.getSp(18), (16777183 & 262144) != 0 ? bodySmall.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? bodySmall.platformStyle : null, (16777183 & 1048576) != 0 ? bodySmall.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? bodySmall.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? bodySmall.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? bodySmall.paragraphStyle.getTextMotion() : null);
                                TextKt.m3225Text4IGK_g(str, PaddingKt.m835padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14)), MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurface(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM7406copyp1EtxEg, $composer4, 48, 0, 65528);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer3, 54), $composer3, 48, 1);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, 3078, 6);
            $composer2.startReplaceGroup(-917658389);
            ComposerKt.sourceInformation($composer2, "402@17999L50,402@18051L684,402@17974L761");
            if (!otherFiles.isEmpty()) {
                SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.session_skill_other_files, $composer2, 0), null, null, ComposableLambdaKt.rememberComposableLambda(-321744513, true, new SessionSkillsSheetKt$SessionSkillDetail$1$2(otherFiles, function1), $composer2, 54), $composer2, 3072, 6);
            }
            $composer2.endReplaceGroup();
            SpacerKt.Spacer(PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(24), 7, null), $composer2, 6);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.SessionSkillsSheetKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SessionSkillsSheetKt.SessionSkillDetail$lambda$27(skill, skillRepository, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SessionSkillFilePreview(final SkillRepository skillRepository, final String skillId, final String relativePath, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(270105227);
        ComposerKt.sourceInformation($composer2, "C(SessionSkillFilePreview)P(2,1)430@19049L89:SessionSkillsSheet.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(skillRepository) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(skillId) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(relativePath) ? 256 : 128;
        }
        if (($dirty & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(270105227, $dirty, -1, "com.openminis.app.ui.chat.SessionSkillFilePreview (SessionSkillsSheet.kt:429)");
            }
            $composer2.startReplaceGroup(-1969518088);
            ComposerKt.sourceInformation($composer2, "CC(remember):SessionSkillsSheet.kt#9igjgp");
            boolean invalid$iv = (($dirty & 112) == 32) | (($dirty & 896) == 256);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = skillFileItem(skillRepository, skillId, relativePath);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            FileItem item = (FileItem) it$iv;
            $composer2.endReplaceGroup();
            if (item.isImageFile()) {
                $composer2.startReplaceGroup(-1969514447);
                ComposerKt.sourceInformation($composer2, "431@19165L18");
                FilePreviewScreenKt.ImagePreview(item, $composer2, 0);
            } else {
                $composer2.startReplaceGroup(-1969513680);
                ComposerKt.sourceInformation($composer2, "431@19189L17");
                FilePreviewScreenKt.TextPreview(item, $composer2, 0);
            }
            $composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.SessionSkillsSheetKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SessionSkillsSheetKt.SessionSkillFilePreview$lambda$29(skillRepository, skillId, relativePath, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final FileItem skillFileItem(SkillRepository skillRepository, String skillId, String relativePath) {
        File file = new File(skillRepository.skillFileHostPath(skillId, relativePath));
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return new FileItem(file, name, false, false, file.length(), file.lastModified());
    }
}
