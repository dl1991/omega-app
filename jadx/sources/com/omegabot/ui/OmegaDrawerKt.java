package com.omegabot.ui;

import android.content.Context;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.gestures.DraggableKt;
import androidx.compose.foundation.gestures.DraggableState;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.AndroidMenu_androidKt;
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
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.profileinstaller.ProfileVerifier;
import com.google.android.gms.actions.SearchIntents;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.uistate.UiStates;
import com.openminis.app.BuildConfig;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: OmegaDrawer.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000x\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010 \n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0002\u001aÁ\u0001\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u00102\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u00102\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u00102\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\u00102\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\f0\u00132\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u00132\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001aA\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00052\b\b\u0002\u0010$\u001a\u00020\u001a2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00052\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\f0\u0010H\u0003¢\u0006\u0002\u0010'\u001a+\u0010(\u001a\u00020\f2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00052\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\f0\u0010H\u0003¢\u0006\u0002\u0010)\u001a\u0015\u0010*\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010,\u001aC\u0010-\u001a\u00020\f2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u001a2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\f0\u0010H\u0003¢\u0006\u0002\u00102\u001aI\u00103\u001a\u00020\f2\u0006\u00104\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u001a2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\f0\u00102\f\u00101\u001a\b\u0012\u0004\u0012\u00020\f0\u0010H\u0003¢\u0006\u0002\u00106\u001aÏ\u0001\u00107\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00052\b\u0010.\u001a\u0004\u0018\u00010\u00052\u0006\u00108\u001a\u00020\u000e2\u0006\u00109\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u000e2\u0006\u0010:\u001a\u00020\u000e2\u0006\u0010;\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\u000e2\u0006\u0010<\u001a\u00020\u000e2\u0006\u0010=\u001a\u00020\u000e2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\f0\u00132\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\f0\u00102\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\f0\u00102\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\f0\u00102\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\f0\u00102\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\f0\u00102\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\f0\u0010H\u0003¢\u0006\u0002\u0010D\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006E²\u0006\u0010\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00030GX\u008a\u0084\u0002²\u0006\u0010\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00050IX\u008a\u0084\u0002²\u0006\u0010\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050IX\u008a\u0084\u0002²\u0006\u0010\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00050IX\u008a\u008e\u0002²\u0006\n\u0010K\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010L\u001a\u00020MX\u008a\u008e\u0002²\u0006\n\u0010N\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010:\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\u0010\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00050IX\u008a\u008e\u0002²\u0006\f\u0010P\u001a\u0004\u0018\u00010\u0005X\u008a\u008e\u0002²\u0006\u0010\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00050IX\u008a\u008e\u0002²\u0006\f\u0010R\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\u0012\u0010S\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010GX\u008a\u008e\u0002²\u0006\n\u0010T\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010U\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010V\u001a\u00020WX\u008a\u0084\u0002²\u0006\n\u0010X\u001a\u00020YX\u008a\u0084\u0002²\u0006\n\u0010+\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010Z\u001a\u00020\u000eX\u008a\u008e\u0002"}, d2 = {"sessionKind", "Lcom/omegabot/ui/SessionKind;", "se", "Lcom/openminis/app/data/db/ChatSessionEntity;", "displayTitle", "", "appScope", "Lkotlinx/coroutines/CoroutineScope;", "dayBucket", "ts", "", "OmegaDrawer", "", "visible", "", "onClose", "Lkotlin/Function0;", "currentId", "onOpen", "Lkotlin/Function1;", "onNewChat", "onSkills", "onSettings", "demoMenuFor", "onHome", "onTab", "", "onRoute", "width", "Landroidx/compose/ui/unit/Dp;", "OmegaDrawer-EputwDU", "(ZLkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/unit/Dp;Landroidx/compose/runtime/Composer;III)V", "DrawerMenuItem", "glyph", "Lcom/omegabot/ui/OmegaGlyphDef;", ChatSearchUnits.TITLE, "badge", "tag", "onClick", "(Lcom/omegabot/ui/OmegaGlyphDef;Ljava/lang/String;ILjava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "DrawerAction", "(Lcom/omegabot/ui/OmegaGlyphDef;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "GroupLabel", "text", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "FolderRow", "sub", AbstractCircuitBreaker.PROPERTY_NAME, "unread", "onToggle", "(Lcom/omegabot/ui/OmegaGlyphDef;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "TaskFolderRow", MainScreenWatch.KEY_TASK, "onOpenLatest", "(Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "SessionRow", "indent", "current", "selecting", "isSelected", "archivedView", "forceMenu", "onOpenChange", "onPin", "onRename", "onArchive", "onDelete", "onSelect", "(Lcom/openminis/app/data/db/ChatSessionEntity;Ljava/lang/String;Ljava/lang/String;ZZZZZZZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug", "all", "", "archived", "", "hidden", SearchIntents.EXTRA_QUERY, "filter", "Lcom/omegabot/ui/DrawerFilter;", "showArchived", UiStates.SELECTED, "openRow", UiStates.EXPANDED, "renaming", "confirmDelete", "searching", "sessionsPage", "soulH", "Lcom/openminis/app/agent/SoulMetadata;", "engineH", "Lcom/omegabot/core/OmegaEngine$Snapshot;", "menu"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OmegaDrawerKt {
    private static final CoroutineScope appScope = CoroutineScopeKt.MainScope();

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerAction$lambda$83(OmegaGlyphDef omegaGlyphDef, String str, Function0 function0, int i, Composer composer, int i2) {
        DrawerAction(omegaGlyphDef, str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerMenuItem$lambda$80(OmegaGlyphDef omegaGlyphDef, String str, int i, String str2, Function0 function0, int i2, int i3, Composer composer, int i4) {
        DrawerMenuItem(omegaGlyphDef, str, i, str2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FolderRow$lambda$88(OmegaGlyphDef omegaGlyphDef, String str, String str2, boolean z, int i, Function0 function0, int i2, Composer composer, int i3) {
        FolderRow(omegaGlyphDef, str, str2, z, i, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GroupLabel$lambda$84(String str, int i, Composer composer, int i2) {
        GroupLabel(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaDrawer_EputwDU$lambda$78(boolean z, Function0 function0, String str, Function1 function1, Function0 function2, Function0 function3, Function0 function4, String str2, Function0 function5, Function1 function6, Function1 function7, Dp dp, int i, int i2, int i3, Composer composer, int i4) {
        m9165OmegaDrawerEputwDU(z, function0, str, function1, function2, function3, function4, str2, function5, function6, function7, dp, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SessionRow$lambda$127(ChatSessionEntity chatSessionEntity, String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, Function1 function1, Function0 function0, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function0 function6, int i, int i2, Composer composer, int i3) {
        SessionRow(chatSessionEntity, str, str2, z, z2, z3, z4, z5, z6, z7, z8, function1, function0, function2, function3, function4, function5, function6, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TaskFolderRow$lambda$92(String str, String str2, boolean z, int i, Function0 function0, Function0 function1, int i2, Composer composer, int i3) {
        TaskFolderRow(str, str2, z, i, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final SessionKind sessionKind(ChatSessionEntity se) {
        Intrinsics.checkNotNullParameter(se, "se");
        String src = se.getSource();
        if (src == null) {
            src = "";
        }
        String title = se.getTitle();
        String title2 = title != null ? title : "";
        if (Intrinsics.areEqual(src, "omega_auto") || Intrinsics.areEqual(src, "proactive") || Intrinsics.areEqual(src, "notification") || Intrinsics.areEqual(src, BuildConfig.BUILD_TYPE)) {
            return SessionKind.AUTO;
        }
        if (Intrinsics.areEqual(src, "scheduled") && (StringsKt.startsWith$default(title2, "计划·", false, 2, (Object) null) || StringsKt.startsWith$default(title2, "主动", false, 2, (Object) null))) {
            return SessionKind.AUTO;
        }
        return Intrinsics.areEqual(src, "scheduled") ? SessionKind.SCHEDULED : SessionKind.CHAT;
    }

    public static final String displayTitle(ChatSessionEntity se) {
        Intrinsics.checkNotNullParameter(se, "se");
        String title = se.getTitle();
        String t = title != null ? StringsKt.trim((CharSequence) title).toString() : null;
        if (t == null) {
            t = "";
        }
        if ((t.length() > 0) && !Intrinsics.areEqual(t, "New Chat") && !Intrinsics.areEqual(t, "新会话")) {
            return t;
        }
        String strExtract = OmegaTitleKeywords.INSTANCE.extract(se.getLastMessage());
        return strExtract == null ? "新对话" : strExtract;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String dayBucket(long ts) {
        Calendar c = Calendar.getInstance();
        c.set(11, 0);
        c.set(12, 0);
        c.set(13, 0);
        c.set(14, 0);
        long today = c.getTimeInMillis();
        if (ts >= today) {
            return "今天";
        }
        if (ts >= today - 86400000) {
            return "昨天";
        }
        return ts >= today - 604800000 ? "近 7 天" : "更早";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaDrawer_EputwDU$lambda$3$lambda$2(int it) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaDrawer_EputwDU$lambda$5$lambda$4(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r24v0 com.omegabot.ui.OmegaSkin
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    /* JADX INFO: renamed from: OmegaDrawer-EputwDU, reason: not valid java name */
    public static final void m9165OmegaDrawerEputwDU(final boolean r92, final kotlin.jvm.functions.Function0<kotlin.Unit> r93, final java.lang.String r94, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r95, final kotlin.jvm.functions.Function0<kotlin.Unit> r96, final kotlin.jvm.functions.Function0<kotlin.Unit> r97, final kotlin.jvm.functions.Function0<kotlin.Unit> r98, java.lang.String r99, kotlin.jvm.functions.Function0<kotlin.Unit> r100, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r101, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r102, androidx.compose.ui.unit.Dp r103, androidx.compose.runtime.Composer r104, final int r105, final int r106, final int r107) {
        /*
            Method dump skipped, instruction units count: 3330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.omegabot.ui.OmegaDrawerKt.m9165OmegaDrawerEputwDU(boolean, kotlin.jvm.functions.Function0, java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.ui.unit.Dp, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<ChatSessionEntity> OmegaDrawer_EputwDU$lambda$9(State<? extends List<ChatSessionEntity>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<String> OmegaDrawer_EputwDU$lambda$10(State<? extends Set<String>> state) {
        Object thisObj$iv = state.getValue();
        return (Set) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<String> OmegaDrawer_EputwDU$lambda$11(State<? extends Set<String>> state) {
        Object thisObj$iv = state.getValue();
        return (Set) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<String> OmegaDrawer_EputwDU$lambda$13(MutableState<Set<String>> mutableState) {
        MutableState<Set<String>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState OmegaDrawer_EputwDU$lambda$16$lambda$15() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String OmegaDrawer_EputwDU$lambda$17(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState OmegaDrawer_EputwDU$lambda$20$lambda$19() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(DrawerFilter.ALL, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DrawerFilter OmegaDrawer_EputwDU$lambda$21(MutableState<DrawerFilter> mutableState) {
        MutableState<DrawerFilter> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState OmegaDrawer_EputwDU$lambda$24$lambda$23() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OmegaDrawer_EputwDU$lambda$25(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaDrawer_EputwDU$lambda$26(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OmegaDrawer_EputwDU$lambda$28(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaDrawer_EputwDU$lambda$29(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<String> OmegaDrawer_EputwDU$lambda$31(MutableState<Set<String>> mutableState) {
        MutableState<Set<String>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String OmegaDrawer_EputwDU$lambda$34(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState OmegaDrawer_EputwDU$lambda$37$lambda$36() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<String> OmegaDrawer_EputwDU$lambda$38(MutableState<Set<String>> mutableState) {
        MutableState<Set<String>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final ChatSessionEntity OmegaDrawer_EputwDU$lambda$41(MutableState<ChatSessionEntity> mutableState) {
        MutableState<ChatSessionEntity> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final List<String> OmegaDrawer_EputwDU$lambda$44(MutableState<List<String>> mutableState) {
        MutableState<List<String>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState OmegaDrawer_EputwDU$lambda$47$lambda$46() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OmegaDrawer_EputwDU$lambda$48(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaDrawer_EputwDU$lambda$49(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState OmegaDrawer_EputwDU$lambda$51$lambda$50() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OmegaDrawer_EputwDU$lambda$52(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaDrawer_EputwDU$lambda$53(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaDrawer_EputwDU$lambda$60$lambda$59(Function0 $onClose, MutableState $selecting$delegate, MutableState $selected$delegate, MutableState $showArchived$delegate, MutableState $sessionsPage$delegate, MutableState $searching$delegate, MutableState $query$delegate) {
        if (!OmegaDrawer_EputwDU$lambda$28($selecting$delegate)) {
            if (OmegaDrawer_EputwDU$lambda$25($showArchived$delegate)) {
                OmegaDrawer_EputwDU$lambda$26($showArchived$delegate, false);
            } else if (!OmegaDrawer_EputwDU$lambda$52($sessionsPage$delegate)) {
                $onClose.invoke();
            } else {
                OmegaDrawer_EputwDU$lambda$53($sessionsPage$delegate, false);
                OmegaDrawer_EputwDU$lambda$49($searching$delegate, false);
                $query$delegate.setValue("");
            }
        } else {
            OmegaDrawer_EputwDU$lambda$29($selecting$delegate, false);
            $selected$delegate.setValue(SetsKt.emptySet());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaDrawer_EputwDU$archive(final Context ctx, MutableState<Boolean> mutableState, MutableState<Set<String>> mutableState2, MutableState<String> mutableState3, final List<String> list, final boolean on) {
        StringBuilder sb;
        String str;
        String string;
        OmegaSessionMeta.INSTANCE.setArchived(ctx, list, on);
        OmegaDrawer_EputwDU$lambda$29(mutableState, false);
        mutableState2.setValue(SetsKt.emptySet());
        mutableState3.setValue(null);
        int n = list.size();
        OmegaToast omegaToast = OmegaToast.INSTANCE;
        if (on) {
            if (n == 1) {
                string = "已归档";
            } else {
                sb = new StringBuilder();
                str = "已归档 ";
                string = sb.append(str).append(n).append(" 个会话").toString();
            }
        } else if (n == 1) {
            string = "已恢复";
        } else {
            sb = new StringBuilder();
            str = "已恢复 ";
            string = sb.append(str).append(n).append(" 个会话").toString();
        }
        omegaToast.show(new OmegaToastData(string, "撤销", new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OmegaDrawerKt.OmegaDrawer_EputwDU$archive$lambda$61(ctx, list, on);
            }
        }, null, OmegaToastData.Tone.OK, 0L, 40, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaDrawer_EputwDU$archive$lambda$61(Context $ctx, List $ids, boolean $on) {
        OmegaSessionMeta.INSTANCE.setArchived($ctx, $ids, !$on);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaDrawer_EputwDU$deleteNow(final MutableState<Set<String>> mutableState, MutableState<Boolean> mutableState2, MutableState<Set<String>> mutableState3, MutableState<String> mutableState4, final ChatRepository repo, final Context ctx, final List<String> list) {
        StringBuilder sbAppend;
        String str;
        mutableState.setValue(SetsKt.plus((Set) OmegaDrawer_EputwDU$lambda$13(mutableState), (Iterable) list));
        OmegaDrawer_EputwDU$lambda$29(mutableState2, false);
        mutableState3.setValue(SetsKt.emptySet());
        mutableState4.setValue(null);
        OmegaToast omegaToast = OmegaToast.INSTANCE;
        if (list.size() == 1) {
            sbAppend = new StringBuilder().append("已删除「").append(StringsKt.take(OmegaSessionTitles.INSTANCE.titleFor(list.get(0)), 14));
            str = "」";
        } else {
            sbAppend = new StringBuilder().append("已删除 ").append(list.size());
            str = " 个会话";
        }
        omegaToast.undo(sbAppend.append(str).toString(), new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OmegaDrawerKt.OmegaDrawer_EputwDU$deleteNow$lambda$62(list, mutableState);
            }
        }, new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OmegaDrawerKt.OmegaDrawer_EputwDU$deleteNow$lambda$63(repo, list, ctx, mutableState);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaDrawer_EputwDU$deleteNow$lambda$62(List $ids, MutableState $hidden$delegate) {
        $hidden$delegate.setValue(SetsKt.minus((Set) OmegaDrawer_EputwDU$lambda$13($hidden$delegate), (Iterable) CollectionsKt.toSet($ids)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaDrawer_EputwDU$deleteNow$lambda$63(ChatRepository $repo, List $ids, Context $ctx, MutableState $hidden$delegate) {
        BuildersKt__Builders_commonKt.launch$default(appScope, null, null, new OmegaDrawerKt$OmegaDrawer$deleteNow$2$1($repo, $ids, $ctx, $hidden$delegate, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaDrawer_EputwDU$togglePin(ChatRepository repo, ChatSessionEntity se) {
        boolean pinned = se.getPinnedAt() != null;
        BuildersKt__Builders_commonKt.launch$default(appScope, Dispatchers.getIO(), null, new OmegaDrawerKt$OmegaDrawer$togglePin$1(repo, se, pinned, null), 2, null);
        OmegaToast.INSTANCE.show(pinned ? "已取消置顶" : "已置顶", OmegaToastData.Tone.OK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int OmegaDrawer_EputwDU$lambda$68$lambda$65$lambda$64(int it) {
        return -it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int OmegaDrawer_EputwDU$lambda$68$lambda$67$lambda$66(int it) {
        return -it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String OmegaDrawer_EputwDU$lambda$74$lambda$70(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaDrawer_EputwDU$lambda$74$lambda$73$lambda$72(MutableState $renaming$delegate) {
        $renaming$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaDrawer_EputwDU$lambda$77$lambda$76$lambda$75(MutableState $confirmDelete$delegate) {
        $confirmDelete$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DrawerMenuItem(final OmegaGlyphDef glyph, final String title, int badge, String tag, final Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        int i2;
        String tag2;
        Function0<ComposeUiNode> function1;
        int badge2;
        Composer $composer2 = $composer.startRestartGroup(-639521657);
        ComposerKt.sourceInformation($composer2, "C(DrawerMenuItem)P(1,4!1,3)573@35125L7,574@35137L617:OmegaDrawer.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(glyph) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(title) ? 32 : 16;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            i2 = badge;
        } else if (($changed & 384) == 0) {
            i2 = badge;
            $dirty |= $composer2.changed(i2) ? 256 : 128;
        } else {
            i2 = badge;
        }
        int i4 = i & 8;
        if (i4 != 0) {
            $dirty |= 3072;
            tag2 = tag;
        } else if (($changed & 3072) == 0) {
            tag2 = tag;
            $dirty |= $composer2.changed(tag2) ? 2048 : 1024;
        } else {
            tag2 = tag;
        }
        if ((i & 16) != 0) {
            $dirty |= CpioConstants.C_ISBLK;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        if (($dirty & 9363) != 9362 || !$composer2.getSkipping()) {
            int badge3 = i3 != 0 ? 0 : i2;
            String tag3 = i4 != 0 ? null : tag2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-639521657, $dirty, -1, "com.omegabot.ui.DrawerMenuItem (OmegaDrawer.kt:572)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin s = (OmegaSkin) objConsume;
            Modifier modifierPressable$default = OmegaMotionKt.pressable$default(ClipKt.clip(SizeKt.fillMaxWidth$default(PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(8), 0.0f, 2, null), 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(14))), false, false, function0, 3, null);
            Modifier.Companion companionTestTag = Modifier.INSTANCE;
            if (tag3 != null) {
                companionTestTag = TestTagKt.testTag(companionTestTag, tag3);
            }
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(modifierPressable$default.then(companionTestTag), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(12));
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            String tag4 = tag3;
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
            int i5 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i6 = ((384 >> 6) & 112) | 6;
            RowScope $this$DrawerMenuItem_u24lambda_u2479 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 1448566907, "C579@35453L51,580@35513L29,581@35551L156:OmegaDrawer.kt#ekthvz");
            OmegaIconsKt.m9205OmegaGlyphvibLBgY(glyph, null, null, Dp.m7946constructorimpl(22), s.m9384getInk0d7_KjU(), false, 0L, null, false, $composer2, ($dirty & 14) | 3120, 484);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), $composer2, 6);
            TextStyle row = OmegaType.INSTANCE.getRow();
            TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$DrawerMenuItem_u24lambda_u2479, Modifier.INSTANCE, 1.0f, false, 2, null), s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, row.m7406copyp1EtxEg((16777183 & 1) != 0 ? row.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? row.spanStyle.getFontSize() : TextUnitKt.getSp(17), (16777183 & 4) != 0 ? row.spanStyle.getFontWeight() : FontWeight.INSTANCE.getNormal(), (16777183 & 8) != 0 ? row.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? row.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? row.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? row.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? row.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? row.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? row.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? row.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? row.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? row.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? row.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? row.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? row.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? row.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? row.paragraphStyle.getLineHeight() : TextUnitKt.getSp(22), (16777183 & 262144) != 0 ? row.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? row.platformStyle : null, (16777183 & 1048576) != 0 ? row.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? row.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? row.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? row.paragraphStyle.getTextMotion() : null), $composer2, ($dirty >> 3) & 14, 0, 65528);
            $composer2.startReplaceGroup(-646000543);
            ComposerKt.sourceInformation($composer2, "582@35731L17");
            if (badge3 > 0) {
                OmegaNavBarsKt.OmegaBadge(badge3, null, $composer2, ($dirty >> 6) & 14, 2);
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            tag2 = tag4;
            badge2 = badge3;
        } else {
            $composer2.skipToGroupEnd();
            badge2 = i2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final int i7 = badge2;
            final String str = tag2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaDrawerKt.DrawerMenuItem$lambda$80(glyph, title, i7, str, function0, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x024a  */
    /* JADX WARN: Code duplicated, block: B:52:0x0256  */
    /* JADX WARN: Code duplicated, block: B:53:0x025c  */
    /* JADX WARN: Code duplicated, block: B:56:0x028d  */
    /* JADX WARN: Code duplicated, block: B:59:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:60:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:64:0x03ce  */
    private static final void DrawerAction(final OmegaGlyphDef glyph, String title, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function1;
        CompositionLocalMap localMap$iv$iv;
        int compositeKeyHash$iv$iv;
        CompositionLocalMap localMap$iv$iv2;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function2;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        CompositionLocalMap localMap$iv$iv3;
        Composer $composer2;
        final String str;
        Composer $composer3 = $composer.startRestartGroup(635874257);
        ComposerKt.sourceInformation($composer3, "C(DrawerAction)P(!1,2)588@35882L7,589@35894L433:OmegaDrawer.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(glyph) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(title) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
            str = title;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(635874257, $dirty2, -1, "com.omegabot.ui.DrawerAction (OmegaDrawer.kt:587)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            OmegaSkin s = (OmegaSkin) objConsume;
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(OmegaMotionKt.pressable$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, false, function0, 3, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(8));
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor2);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                function1 = constructor2;
                localMap$iv$iv = localMap$iv$iv4;
            } else {
                function1 = constructor2;
                localMap$iv$iv = localMap$iv$iv4;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i2 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1150975980, "C590@36055L170,591@36234L29,592@36272L49:OmegaDrawer.kt#ekthvz");
                Modifier modifier$iv2 = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(40)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(12))), s.m9382getGlass0d7_KjU(), null, 2, null);
                Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv2 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function2 = constructor;
                    $composer3.createNode(function2);
                } else {
                    function2 = constructor;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    localMap$iv$iv3 = localMap$iv$iv2;
                } else {
                    localMap$iv$iv3 = localMap$iv$iv2;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    int i4 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1574889676, "C590@36172L51:OmegaDrawer.kt#ekthvz");
                    int $this$dp$iv = $dirty2 & 14;
                    $composer2 = $composer3;
                    OmegaIconsKt.m9205OmegaGlyphvibLBgY(glyph, null, null, Dp.m7946constructorimpl(20), s.m9384getInk0d7_KjU(), false, 0L, null, false, $composer3, $this$dp$iv | 3120, 484);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer3, 6);
                    str = title;
                    TextKt.m3225Text4IGK_g(title, (Modifier) null, s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer3, ($dirty2 >> 3) & 14, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                int i6 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1574889676, "C590@36172L51:OmegaDrawer.kt#ekthvz");
                int $this$dp$iv2 = $dirty2 & 14;
                $composer2 = $composer3;
                OmegaIconsKt.m9205OmegaGlyphvibLBgY(glyph, null, null, Dp.m7946constructorimpl(20), s.m9384getInk0d7_KjU(), false, 0L, null, false, $composer3, $this$dp$iv2 | 3120, 484);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer3, 6);
                str = title;
                TextKt.m3225Text4IGK_g(title, (Modifier) null, s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer3, ($dirty2 >> 3) & 14, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            int i8 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1150975980, "C590@36055L170,591@36234L29,592@36272L49:OmegaDrawer.kt#ekthvz");
            Modifier modifier$iv3 = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(40)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(12))), s.m9382getGlass0d7_KjU(), null, 2, null);
            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv3 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function2 = constructor;
                $composer3.createNode(function2);
            } else {
                function2 = constructor;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                localMap$iv$iv3 = localMap$iv$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i9 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                int i10 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1574889676, "C590@36172L51:OmegaDrawer.kt#ekthvz");
                int $this$dp$iv3 = $dirty2 & 14;
                $composer2 = $composer3;
                OmegaIconsKt.m9205OmegaGlyphvibLBgY(glyph, null, null, Dp.m7946constructorimpl(20), s.m9384getInk0d7_KjU(), false, 0L, null, false, $composer3, $this$dp$iv3 | 3120, 484);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer3, 6);
                str = title;
                TextKt.m3225Text4IGK_g(title, (Modifier) null, s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer3, ($dirty2 >> 3) & 14, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                localMap$iv$iv3 = localMap$iv$iv2;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
            int i11 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
            int i12 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1574889676, "C590@36172L51:OmegaDrawer.kt#ekthvz");
            int $this$dp$iv4 = $dirty2 & 14;
            $composer2 = $composer3;
            OmegaIconsKt.m9205OmegaGlyphvibLBgY(glyph, null, null, Dp.m7946constructorimpl(20), s.m9384getInk0d7_KjU(), false, 0L, null, false, $composer3, $this$dp$iv4 | 3120, 484);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer3, 6);
            str = title;
            TextKt.m3225Text4IGK_g(title, (Modifier) null, s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer3, ($dirty2 >> 3) & 14, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaDrawerKt.DrawerAction$lambda$83(glyph, str, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void GroupLabel(final String text, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(632165085);
        ComposerKt.sourceInformation($composer3, "C(GroupLabel)598@36409L7,599@36421L125:OmegaDrawer.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(text) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(632165085, $dirty2, -1, "com.omegabot.ui.GroupLabel (OmegaDrawer.kt:597)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            OmegaSkin s = (OmegaSkin) objConsume;
            $composer2 = $composer3;
            TextKt.m3225Text4IGK_g(text, PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(20), Dp.m7946constructorimpl(14), 0.0f, Dp.m7946constructorimpl(4), 4, null), s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer2, ($dirty2 & 14) | 48, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaDrawerKt.GroupLabel$lambda$84(text, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:104:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:105:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:108:0x05da  */
    /* JADX WARN: Code duplicated, block: B:109:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:112:0x061d  */
    /* JADX WARN: Code duplicated, block: B:74:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:77:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:78:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:89:0x0472  */
    /* JADX WARN: Code duplicated, block: B:92:0x047e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0484  */
    /* JADX WARN: Code duplicated, block: B:96:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:99:0x04c8  */
    public static final void FolderRow(final OmegaGlyphDef glyph, final String title, final String sub, final boolean open, final int unread, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function1;
        Modifier modifier$iv$iv;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function2;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        Modifier modifier$iv;
        MeasurePolicy measurePolicy$iv;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function3;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        Modifier modifier$iv$iv2;
        MeasurePolicy measurePolicy$iv2;
        OmegaIcons omegaIcons;
        OmegaGlyphDef chevRight;
        String str;
        Composer $composer2 = $composer.startRestartGroup(1439970264);
        ComposerKt.sourceInformation($composer2, "C(FolderRow)P(!1,4,3,2,5)604@36713L7,605@36725L918:OmegaDrawer.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(glyph) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(title) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(sub) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(open) ? 2048 : 1024;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer2.changed(unread) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 131072 : 65536;
        }
        int $dirty2 = $dirty;
        if ((74899 & $dirty2) == 74898 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1439970264, $dirty2, -1, "com.omegabot.ui.FolderRow (OmegaDrawer.kt:603)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin s = (OmegaSkin) objConsume;
            Modifier modifier$iv2 = PaddingKt.m836paddingVpY3zN4(OmegaMotionKt.pressable$default(ClipKt.clip(SizeKt.fillMaxWidth$default(PaddingKt.m836paddingVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(2)), 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(14))), false, false, function0, 3, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(10));
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function1 = constructor3;
                $composer2.createNode(function1);
            } else {
                function1 = constructor3;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                modifier$iv$iv = modifier$iv2;
            } else {
                modifier$iv$iv = modifier$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i2 = ((384 >> 6) & 112) | 6;
                RowScope $this$FolderRow_u24lambda_u2487 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 934354573, "C609@36987L194,610@37190L29,611@37228L214,615@37451L18,616@37478L28,617@37515L122:OmegaDrawer.kt#ekthvz");
                Modifier modifierClip = ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(32)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)));
                long jM9377getAccent0d7_KjU = s.m9377getAccent0d7_KjU();
                Modifier modifier$iv3 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip, Color.m5201copywmQWz5c(jM9377getAccent0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9377getAccent0d7_KjU) : 0.14f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9377getAccent0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9377getAccent0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9377getAccent0d7_KjU) : 0.0f), null, 2, null);
                Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv2 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function2 = constructor;
                    $composer2.createNode(function2);
                } else {
                    function2 = constructor;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i4 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 549108994, "C609@37125L54:OmegaDrawer.kt#ekthvz");
                OmegaIconsKt.m9205OmegaGlyphvibLBgY(glyph, null, null, Dp.m7946constructorimpl(18), s.m9377getAccent0d7_KjU(), false, 0L, null, false, $composer2, ($dirty2 & 14) | 3120, 484);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer2, 6);
                modifier$iv = RowScope.weight$default($this$FolderRow_u24lambda_u2487, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv3 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $i$f$Column = $changed$iv$iv3 << 6;
                int $changed$iv$iv$iv3 = ($i$f$Column & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function3 = constructor2;
                    $composer2.createNode(function3);
                } else {
                    function3 = constructor2;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    modifier$iv$iv2 = modifier$iv;
                    measurePolicy$iv2 = measurePolicy$iv;
                } else {
                    modifier$iv$iv2 = modifier$iv;
                    measurePolicy$iv2 = measurePolicy$iv;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i6 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 549256182, "C612@37270L49,613@37332L100:OmegaDrawer.kt#ekthvz");
                    TextKt.m3225Text4IGK_g(title, (Modifier) null, s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer2, ($dirty2 >> 3) & 14, 0, 65530);
                    TextKt.m3225Text4IGK_g(sub, (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer2, ($dirty2 >> 6) & 14, 3120, 55290);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    OmegaNavBarsKt.OmegaBadge(unread, null, $composer2, ($dirty2 >> 12) & 14, 2);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer2, 6);
                    omegaIcons = OmegaIcons.INSTANCE;
                    if (open) {
                        chevRight = omegaIcons.getChevDown();
                    } else {
                        chevRight = omegaIcons.getChevRight();
                    }
                    OmegaGlyphDef omegaGlyphDef = chevRight;
                    if (open) {
                        str = "收起";
                    } else {
                        str = "展开";
                    }
                    OmegaIconsKt.m9205OmegaGlyphvibLBgY(omegaGlyphDef, str, null, Dp.m7946constructorimpl(18), s.m9385getInk20d7_KjU(), false, 0L, null, false, $composer2, 3072, 484);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int i8 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 549256182, "C612@37270L49,613@37332L100:OmegaDrawer.kt#ekthvz");
                TextKt.m3225Text4IGK_g(title, (Modifier) null, s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer2, ($dirty2 >> 3) & 14, 0, 65530);
                TextKt.m3225Text4IGK_g(sub, (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer2, ($dirty2 >> 6) & 14, 3120, 55290);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                OmegaNavBarsKt.OmegaBadge(unread, null, $composer2, ($dirty2 >> 12) & 14, 2);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer2, 6);
                omegaIcons = OmegaIcons.INSTANCE;
                if (open) {
                    chevRight = omegaIcons.getChevDown();
                } else {
                    chevRight = omegaIcons.getChevRight();
                }
                OmegaGlyphDef omegaGlyphDef2 = chevRight;
                if (open) {
                    str = "收起";
                } else {
                    str = "展开";
                }
                OmegaIconsKt.m9205OmegaGlyphvibLBgY(omegaGlyphDef2, str, null, Dp.m7946constructorimpl(18), s.m9385getInk20d7_KjU(), false, 0L, null, false, $composer2, 3072, 484);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i9 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i10 = ((384 >> 6) & 112) | 6;
            RowScope $this$FolderRow_u24lambda_u2488 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 934354573, "C609@36987L194,610@37190L29,611@37228L214,615@37451L18,616@37478L28,617@37515L122:OmegaDrawer.kt#ekthvz");
            Modifier modifierClip2 = ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(32)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)));
            long jM9377getAccent0d7_KjU2 = s.m9377getAccent0d7_KjU();
            Modifier modifier$iv4 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip2, Color.m5201copywmQWz5c(jM9377getAccent0d7_KjU2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9377getAccent0d7_KjU2) : 0.14f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9377getAccent0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9377getAccent0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9377getAccent0d7_KjU2) : 0.0f), null, 2, null);
            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv4 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function2 = constructor;
                $composer2.createNode(function2);
            } else {
                function2 = constructor;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash4);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
            int i11 = ($changed$iv$iv$iv4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i12 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 549108994, "C609@37125L54:OmegaDrawer.kt#ekthvz");
            OmegaIconsKt.m9205OmegaGlyphvibLBgY(glyph, null, null, Dp.m7946constructorimpl(18), s.m9377getAccent0d7_KjU(), false, 0L, null, false, $composer2, ($dirty2 & 14) | 3120, 484);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer2, 6);
            modifier$iv = RowScope.weight$default($this$FolderRow_u24lambda_u2488, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
            measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv5 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $i$f$Column2 = $changed$iv$iv5 << 6;
            int $changed$iv$iv$iv5 = ($i$f$Column2 & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function3 = constructor2;
                $composer2.createNode(function3);
            } else {
                function3 = constructor2;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                modifier$iv$iv2 = modifier$iv;
                measurePolicy$iv2 = measurePolicy$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                int i13 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                int i14 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 549256182, "C612@37270L49,613@37332L100:OmegaDrawer.kt#ekthvz");
                TextKt.m3225Text4IGK_g(title, (Modifier) null, s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer2, ($dirty2 >> 3) & 14, 0, 65530);
                TextKt.m3225Text4IGK_g(sub, (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer2, ($dirty2 >> 6) & 14, 3120, 55290);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                OmegaNavBarsKt.OmegaBadge(unread, null, $composer2, ($dirty2 >> 12) & 14, 2);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer2, 6);
                omegaIcons = OmegaIcons.INSTANCE;
                if (open) {
                    chevRight = omegaIcons.getChevDown();
                } else {
                    chevRight = omegaIcons.getChevRight();
                }
                OmegaGlyphDef omegaGlyphDef3 = chevRight;
                if (open) {
                    str = "收起";
                } else {
                    str = "展开";
                }
                OmegaIconsKt.m9205OmegaGlyphvibLBgY(omegaGlyphDef3, str, null, Dp.m7946constructorimpl(18), s.m9385getInk20d7_KjU(), false, 0L, null, false, $composer2, 3072, 484);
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
                modifier$iv$iv2 = modifier$iv;
                measurePolicy$iv2 = measurePolicy$iv;
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash5);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
            int i15 = ($changed$iv$iv$iv5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
            int i16 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 549256182, "C612@37270L49,613@37332L100:OmegaDrawer.kt#ekthvz");
            TextKt.m3225Text4IGK_g(title, (Modifier) null, s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer2, ($dirty2 >> 3) & 14, 0, 65530);
            TextKt.m3225Text4IGK_g(sub, (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer2, ($dirty2 >> 6) & 14, 3120, 55290);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaNavBarsKt.OmegaBadge(unread, null, $composer2, ($dirty2 >> 12) & 14, 2);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer2, 6);
            omegaIcons = OmegaIcons.INSTANCE;
            if (open) {
                chevRight = omegaIcons.getChevDown();
            } else {
                chevRight = omegaIcons.getChevRight();
            }
            OmegaGlyphDef omegaGlyphDef4 = chevRight;
            if (open) {
                str = "收起";
            } else {
                str = "展开";
            }
            OmegaIconsKt.m9205OmegaGlyphvibLBgY(omegaGlyphDef4, str, null, Dp.m7946constructorimpl(18), s.m9385getInk20d7_KjU(), false, 0L, null, false, $composer2, 3072, 484);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaDrawerKt.FolderRow$lambda$88(glyph, title, sub, open, unread, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:104:0x056a  */
    /* JADX WARN: Code duplicated, block: B:105:0x056f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0577  */
    /* JADX WARN: Code duplicated, block: B:109:0x057a  */
    /* JADX WARN: Code duplicated, block: B:112:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:74:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:77:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:78:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:89:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:92:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:93:0x04cf  */
    public static final void TaskFolderRow(final String task, final String sub, final boolean open, final int unread, final Function0<Unit> function0, final Function0<Unit> function1, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function2;
        Alignment.Vertical verticalAlignment$iv;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function3;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        int compositeKeyHash$iv$iv2;
        int $dirty;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function4;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        OmegaIcons omegaIcons;
        OmegaGlyphDef chevRight;
        String str;
        Composer $composer2 = $composer.startRestartGroup(-614916897);
        ComposerKt.sourceInformation($composer2, "C(TaskFolderRow)P(4,3,2,5)623@37817L7,624@37829L807:OmegaDrawer.kt#ekthvz");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer2.changed(task) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty2 |= $composer2.changed(sub) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty2 |= $composer2.changed(open) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty2 |= $composer2.changed(unread) ? 2048 : 1024;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty2 |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty2 |= $composer2.changedInstance(function1) ? 131072 : 65536;
        }
        int $dirty3 = $dirty2;
        if ((74899 & $dirty3) == 74898 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            $dirty = $dirty3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-614916897, $dirty3, -1, "com.omegabot.ui.TaskFolderRow (OmegaDrawer.kt:622)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin s = (OmegaSkin) objConsume;
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(OmegaMotionKt.pressable$default(ClipKt.clip(SizeKt.fillMaxWidth$default(PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(28), 0.0f, Dp.m7946constructorimpl(8), 0.0f, 10, null), 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(12))), false, false, function0, 3, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(8));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv2, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function2 = constructor3;
                $composer2.createNode(function2);
            } else {
                function2 = constructor3;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                verticalAlignment$iv = verticalAlignment$iv2;
            } else {
                verticalAlignment$iv = verticalAlignment$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i2 = ((384 >> 6) & 112) | 6;
                RowScope $this$TaskFolderRow_u24lambda_u2491 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 931065188, "C625@38062L267,629@38338L18,630@38365L265:OmegaDrawer.kt#ekthvz");
                Modifier modifier$iv2 = RowScope.weight$default($this$TaskFolderRow_u24lambda_u2491, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv2 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function3 = constructor;
                    $composer2.createNode(function3);
                } else {
                    function3 = constructor;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i4 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 582133190, "C626@38104L136,627@38253L66:OmegaDrawer.kt#ekthvz");
                TextStyle body = OmegaType.INSTANCE.getBody();
                TextKt.m3225Text4IGK_g(task, (Modifier) null, s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, body.m7406copyp1EtxEg((16777183 & 1) != 0 ? body.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? body.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? body.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? body.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body.platformStyle : null, (16777183 & 1048576) != 0 ? body.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body.paragraphStyle.getTextMotion() : null), $composer2, $dirty3 & 14, 3120, 55290);
                TextKt.m3225Text4IGK_g(sub, (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer2, ($dirty3 >> 3) & 14, 3072, 57338);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                OmegaNavBarsKt.OmegaBadge(unread, null, $composer2, ($dirty3 >> 9) & 14, 2);
                Modifier modifier$iv3 = OmegaMotionKt.pressable$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(36)), RoundedCornerShapeKt.getCircleShape()), false, false, function1, 3, null);
                Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv3 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                $dirty = $dirty3;
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function4 = constructor2;
                    $composer2.createNode(function4);
                } else {
                    function4 = constructor2;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i6 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 582513467, "C631@38490L130:OmegaDrawer.kt#ekthvz");
                omegaIcons = OmegaIcons.INSTANCE;
                if (open) {
                    chevRight = omegaIcons.getChevDown();
                } else {
                    chevRight = omegaIcons.getChevRight();
                }
                OmegaGlyphDef omegaGlyphDef = chevRight;
                if (open) {
                    str = "收起运行记录";
                } else {
                    str = "展开运行记录";
                }
                OmegaIconsKt.m9205OmegaGlyphvibLBgY(omegaGlyphDef, str, null, Dp.m7946constructorimpl(16), s.m9385getInk20d7_KjU(), false, 0L, null, false, $composer2, 3072, 484);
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
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i8 = ((384 >> 6) & 112) | 6;
            RowScope $this$TaskFolderRow_u24lambda_u2492 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 931065188, "C625@38062L267,629@38338L18,630@38365L265:OmegaDrawer.kt#ekthvz");
            Modifier modifier$iv4 = RowScope.weight$default($this$TaskFolderRow_u24lambda_u2492, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv4 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function3 = constructor;
                $composer2.createNode(function3);
            } else {
                function3 = constructor;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash4);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
            int i9 = ($changed$iv$iv$iv4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i10 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 582133190, "C626@38104L136,627@38253L66:OmegaDrawer.kt#ekthvz");
            TextStyle body2 = OmegaType.INSTANCE.getBody();
            TextKt.m3225Text4IGK_g(task, (Modifier) null, s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, body2.m7406copyp1EtxEg((16777183 & 1) != 0 ? body2.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? body2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? body2.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? body2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body2.platformStyle : null, (16777183 & 1048576) != 0 ? body2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body2.paragraphStyle.getTextMotion() : null), $composer2, $dirty3 & 14, 3120, 55290);
            TextKt.m3225Text4IGK_g(sub, (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer2, ($dirty3 >> 3) & 14, 3072, 57338);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaNavBarsKt.OmegaBadge(unread, null, $composer2, ($dirty3 >> 9) & 14, 2);
            Modifier modifier$iv5 = OmegaMotionKt.pressable$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(36)), RoundedCornerShapeKt.getCircleShape()), false, false, function1, 3, null);
            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv5 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
            $dirty = $dirty3;
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function4 = constructor2;
                $composer2.createNode(function4);
            } else {
                function4 = constructor2;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash5);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
            int i11 = ($changed$iv$iv$iv5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i12 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 582513467, "C631@38490L130:OmegaDrawer.kt#ekthvz");
            omegaIcons = OmegaIcons.INSTANCE;
            if (open) {
                chevRight = omegaIcons.getChevDown();
            } else {
                chevRight = omegaIcons.getChevRight();
            }
            OmegaGlyphDef omegaGlyphDef2 = chevRight;
            if (open) {
                str = "收起运行记录";
            } else {
                str = "展开运行记录";
            }
            OmegaIconsKt.m9205OmegaGlyphvibLBgY(omegaGlyphDef2, str, null, Dp.m7946constructorimpl(16), s.m9385getInk20d7_KjU(), false, 0L, null, false, $composer2, 3072, 484);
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
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaDrawerKt.TaskFolderRow$lambda$92(task, sub, open, unread, function0, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:217:0x043b  */
    /* JADX WARN: Code duplicated, block: B:240:0x057a  */
    /* JADX WARN: Code duplicated, block: B:243:0x0586  */
    /* JADX WARN: Code duplicated, block: B:244:0x058c  */
    /* JADX WARN: Code duplicated, block: B:247:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:250:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:251:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:255:0x063f  */
    /* JADX WARN: Code duplicated, block: B:256:0x0641  */
    /* JADX WARN: Code duplicated, block: B:258:0x0644 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:261:0x065d  */
    /* JADX WARN: Code duplicated, block: B:263:0x06f7  */
    /* JADX WARN: Code duplicated, block: B:266:0x0703  */
    /* JADX WARN: Code duplicated, block: B:267:0x0709  */
    /* JADX WARN: Code duplicated, block: B:270:0x073c  */
    /* JADX WARN: Code duplicated, block: B:274:0x0752 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:278:0x0804  */
    /* JADX WARN: Code duplicated, block: B:279:0x0806  */
    /* JADX WARN: Code duplicated, block: B:282:0x080e  */
    /* JADX WARN: Code duplicated, block: B:283:0x0810  */
    /* JADX WARN: Code duplicated, block: B:286:0x081b  */
    /* JADX WARN: Code duplicated, block: B:290:0x082e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:294:0x08c4  */
    /* JADX WARN: Code duplicated, block: B:297:0x08d0  */
    /* JADX WARN: Code duplicated, block: B:298:0x08d6  */
    /* JADX WARN: Code duplicated, block: B:301:0x0909  */
    /* JADX WARN: Code duplicated, block: B:305:0x091f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:309:0x096f  */
    /* JADX WARN: Code duplicated, block: B:310:0x0972  */
    /* JADX WARN: Code duplicated, block: B:313:0x0a61  */
    /* JADX WARN: Code duplicated, block: B:314:0x0a63  */
    /* JADX WARN: Code duplicated, block: B:317:0x0a6b  */
    /* JADX WARN: Code duplicated, block: B:318:0x0a6d  */
    /* JADX WARN: Code duplicated, block: B:321:0x0a78  */
    /* JADX WARN: Code duplicated, block: B:325:0x0a86  */
    /* JADX WARN: Code duplicated, block: B:328:0x0b0f  */
    /* JADX WARN: Code duplicated, block: B:331:0x0b1b  */
    /* JADX WARN: Code duplicated, block: B:332:0x0b21  */
    /* JADX WARN: Code duplicated, block: B:335:0x0b54  */
    /* JADX WARN: Code duplicated, block: B:339:0x0b6a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:344:0x0c7f  */
    /* JADX WARN: Code duplicated, block: B:348:0x0c8b  */
    /* JADX WARN: Code duplicated, block: B:351:0x0cca  */
    /* JADX WARN: Code duplicated, block: B:352:0x0ce2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:353:0x0ce4  */
    /* JADX WARN: Code duplicated, block: B:355:0x0cea  */
    /* JADX WARN: Code duplicated, block: B:356:0x0cef  */
    /* JADX WARN: Code duplicated, block: B:358:0x0d09  */
    /* JADX WARN: Code duplicated, block: B:360:0x0d18  */
    /* JADX WARN: Code duplicated, block: B:361:0x0d1a  */
    /* JADX WARN: Code duplicated, block: B:363:0x0d1d  */
    /* JADX WARN: Code duplicated, block: B:365:0x0d23  */
    /* JADX WARN: Code duplicated, block: B:366:0x0d2d  */
    /* JADX WARN: Code duplicated, block: B:368:0x0d34  */
    /* JADX WARN: Code duplicated, block: B:371:0x0d68  */
    /* JADX WARN: Code duplicated, block: B:372:0x0d6a  */
    /* JADX WARN: Code duplicated, block: B:375:0x0d77  */
    /* JADX WARN: Code duplicated, block: B:379:0x0d85 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:383:0x0dcf  */
    /* JADX WARN: Code duplicated, block: B:387:0x0df6  */
    /* JADX WARN: Code duplicated, block: B:388:0x0df8  */
    /* JADX WARN: Code duplicated, block: B:391:0x0e0a  */
    /* JADX WARN: Code duplicated, block: B:395:0x0e1a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:399:0x0e48  */
    /* JADX WARN: Code duplicated, block: B:400:0x0e4a  */
    /* JADX WARN: Code duplicated, block: B:403:0x0e52  */
    /* JADX WARN: Code duplicated, block: B:404:0x0e54  */
    /* JADX WARN: Code duplicated, block: B:407:0x0e60  */
    /* JADX WARN: Code duplicated, block: B:411:0x0e70 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:415:0x0f25  */
    /* JADX WARN: Code duplicated, block: B:418:0x0f31  */
    /* JADX WARN: Code duplicated, block: B:419:0x0f37  */
    /* JADX WARN: Code duplicated, block: B:422:0x0f6a  */
    /* JADX WARN: Code duplicated, block: B:425:0x0f7d  */
    /* JADX WARN: Code duplicated, block: B:426:0x0f80  */
    /* JADX WARN: Code duplicated, block: B:430:0x0fd7  */
    /* JADX WARN: Code duplicated, block: B:432:0x0ff8  */
    /* JADX WARN: Code duplicated, block: B:433:0x1011  */
    /* JADX WARN: Code duplicated, block: B:436:0x109d  */
    /* JADX WARN: Code duplicated, block: B:439:0x10a9  */
    /* JADX WARN: Code duplicated, block: B:440:0x10af  */
    /* JADX WARN: Code duplicated, block: B:443:0x10e0  */
    /* JADX WARN: Code duplicated, block: B:447:0x10f6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:451:0x1151  */
    /* JADX WARN: Code duplicated, block: B:453:0x11a8  */
    /* JADX WARN: Code duplicated, block: B:456:0x11c4  */
    /* JADX WARN: Code duplicated, block: B:458:0x11c8  */
    /* JADX WARN: Code duplicated, block: B:459:0x1204  */
    /* JADX WARN: Code duplicated, block: B:462:0x120b  */
    /* JADX WARN: Code duplicated, block: B:463:0x1272  */
    /* JADX WARN: Code duplicated, block: B:465:0x1294  */
    /* JADX WARN: Code duplicated, block: B:466:0x12de  */
    /* JADX WARN: Code duplicated, block: B:470:0x136f  */
    /* JADX WARN: Code duplicated, block: B:473:0x137b  */
    /* JADX WARN: Code duplicated, block: B:474:0x1381  */
    /* JADX WARN: Code duplicated, block: B:477:0x13b2  */
    /* JADX WARN: Code duplicated, block: B:481:0x13c8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:485:0x1496  */
    /* JADX WARN: Code duplicated, block: B:488:0x14a2  */
    /* JADX WARN: Code duplicated, block: B:489:0x14a8  */
    /* JADX WARN: Code duplicated, block: B:492:0x14d9  */
    /* JADX WARN: Code duplicated, block: B:496:0x14ef A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:500:0x156b  */
    /* JADX WARN: Code duplicated, block: B:501:0x1572  */
    /* JADX WARN: Code duplicated, block: B:504:0x1606 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:506:0x165b  */
    /* JADX WARN: Code duplicated, block: B:509:0x1686  */
    /* JADX WARN: Code duplicated, block: B:512:0x170c  */
    /* JADX WARN: Code duplicated, block: B:516:0x178a  */
    public static final void SessionRow(final ChatSessionEntity se, final String title, final String sub, final boolean indent, final boolean current, final boolean unread, final boolean selecting, final boolean isSelected, final boolean open, final boolean archivedView, final boolean forceMenu, final Function1<? super Boolean, Unit> function1, final Function0<Unit> function0, final Function0<Unit> function2, final Function0<Unit> function3, final Function0<Unit> function4, final Function0<Unit> function5, final Function0<Unit> function6, Composer $composer, final int $changed, final int $changed1) {
        String it;
        float fM7946constructorimpl;
        int $this$dp$iv;
        MeasurePolicy measurePolicy$iv;
        int compositeKeyHash$iv$iv;
        CompositionLocalMap localMap$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function7;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        CompositionLocalMap localMap$iv$iv2;
        MeasurePolicy measurePolicy$iv2;
        BoxScope $this$SessionRow_u24lambda_u24126;
        boolean z;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function8;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        boolean z2;
        boolean z3;
        boolean invalid$iv;
        Object value$iv;
        final Function1<? super Boolean, Unit> function9;
        int compositeKeyHash$iv$iv3;
        Function0<ComposeUiNode> constructor3;
        BoxScope $this$SessionRow_u24lambda_u24127;
        Function0<ComposeUiNode> function10;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        Composer $composer2;
        String str;
        boolean z4;
        boolean z5;
        boolean invalid$iv2;
        Object it$iv;
        int compositeKeyHash$iv$iv4;
        Function0<ComposeUiNode> constructor4;
        Function0<ComposeUiNode> function11;
        Composer $this$Layout_u24lambda_u240$iv$iv4;
        Composer $composer3;
        boolean invalid$iv3;
        Object it$iv2;
        boolean z6;
        long jM5238getTransparent0d7_KjU;
        long jM9389getSurface0d7_KjU;
        long jM5201copywmQWz5c;
        boolean z7;
        boolean invalid$iv4;
        Object it$iv3;
        Object it$iv4;
        boolean z8;
        boolean invalid$iv5;
        Object it$iv5;
        final MutableState menu$delegate;
        boolean z9;
        boolean z10;
        boolean invalid$iv6;
        Object it$iv6;
        MeasurePolicy measurePolicy$iv3;
        int compositeKeyHash$iv$iv5;
        CompositionLocalMap localMap$iv$iv3;
        Modifier modifier$iv$iv;
        Function0<ComposeUiNode> constructor5;
        Function0<ComposeUiNode> function12;
        Composer $this$Layout_u24lambda_u240$iv$iv5;
        Composer $composer4;
        MeasurePolicy measurePolicy$iv4;
        CompositionLocalMap localMap$iv$iv4;
        MeasurePolicy measurePolicy$iv5;
        Composer $composer5;
        int compositeKeyHash$iv$iv6;
        Function0<ComposeUiNode> constructor6;
        Function0<ComposeUiNode> function13;
        Composer $this$Layout_u24lambda_u240$iv$iv6;
        Composer $composer$iv;
        int compositeKeyHash$iv$iv7;
        Function0<ComposeUiNode> constructor7;
        Function0<ComposeUiNode> function14;
        Composer $this$Layout_u24lambda_u240$iv$iv7;
        FontWeight fontWeight;
        Object it$iv7;
        Modifier.Companion companion;
        Modifier modifierM272borderxT4_qwU;
        int compositeKeyHash$iv$iv8;
        Function0<ComposeUiNode> constructor8;
        Function0<ComposeUiNode> function15;
        Composer $this$Layout_u24lambda_u240$iv$iv8;
        String lastMessage;
        String strReplace$default;
        String strReplace$default2;
        String strReplace$default3;
        Composer $composer6 = $composer.startRestartGroup(-302526797);
        ComposerKt.sourceInformation($composer6, "C(SessionRow)P(13,16,15,3,1,17,14,4,12!2,8,6,9,10)659@39276L7,660@39302L22,661@39356L7,663@39432L34,664@39483L24,665@39524L34,666@39589L30,666@39563L56,667@39645L215,667@39624L236,674@39899L83,674@39876L106,678@40306L52,679@40372L51,680@40428L5550:OmegaDrawer.kt#ekthvz");
        int $dirty = $changed;
        int $dirty1 = $changed1;
        if (($changed & 6) == 0) {
            $dirty |= $composer6.changed(se) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer6.changed(title) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer6.changed(sub) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer6.changed(indent) ? 2048 : 1024;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer6.changed(current) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer6.changed(unread) ? 131072 : 65536;
        }
        if ((1572864 & $changed) == 0) {
            $dirty |= $composer6.changed(selecting) ? 1048576 : 524288;
        }
        if ((12582912 & $changed) == 0) {
            $dirty |= $composer6.changed(isSelected) ? 8388608 : 4194304;
        }
        if ((100663296 & $changed) == 0) {
            $dirty |= $composer6.changed(open) ? 67108864 : 33554432;
        }
        if ((805306368 & $changed) == 0) {
            $dirty |= $composer6.changed(archivedView) ? 536870912 : 268435456;
        }
        int $dirty2 = $dirty;
        if (($changed1 & 6) == 0) {
            $dirty1 |= $composer6.changed(forceMenu) ? 4 : 2;
        }
        if (($changed1 & 48) == 0) {
            $dirty1 |= $composer6.changedInstance(function1) ? 32 : 16;
        }
        if (($changed1 & 384) == 0) {
            $dirty1 |= $composer6.changedInstance(function0) ? 256 : 128;
        }
        if (($changed1 & 3072) == 0) {
            $dirty1 |= $composer6.changedInstance(function2) ? 2048 : 1024;
        }
        if (($changed1 & CpioConstants.C_ISBLK) == 0) {
            $dirty1 |= $composer6.changedInstance(function3) ? 16384 : 8192;
        }
        if (($changed1 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            $dirty1 |= $composer6.changedInstance(function4) ? 131072 : 65536;
        }
        if (($changed1 & 1572864) == 0) {
            $dirty1 |= $composer6.changedInstance(function5) ? 1048576 : 524288;
        }
        if (($changed1 & 12582912) == 0) {
            $dirty1 |= $composer6.changedInstance(function6) ? 8388608 : 4194304;
        }
        int $dirty3 = $dirty1;
        if (($dirty2 & 306783379) == 306783378 && (4793491 & $dirty3) == 4793490 && $composer6.getSkipping()) {
            $composer6.skipToGroupEnd();
            $composer4 = $composer6;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-302526797, $dirty2, $dirty3, "com.omegabot.ui.SessionRow (OmegaDrawer.kt:658)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer6, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer6.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer6);
            OmegaSkin s = (OmegaSkin) objConsume;
            final OmegaHaptics haptics = OmegaNavKt.rememberOmegaHaptics($composer6, 0);
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer6, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer6.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd($composer6);
            Density density = (Density) objConsume2;
            final float revealPx = density.mo422toPx0680j_4(Dp.m7946constructorimpl(TarConstants.CHKSUM_OFFSET));
            String id = se.getId();
            $composer6.startReplaceGroup(-967933083);
            ComposerKt.sourceInformation($composer6, "CC(remember):OmegaDrawer.kt#9igjgp");
            boolean invalid$iv7 = $composer6.changed(id);
            Object value$iv2 = $composer6.rememberedValue();
            if (invalid$iv7 || value$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, null);
                $composer6.updateRememberedValue(value$iv2);
            }
            final Animatable offset = (Animatable) value$iv2;
            $composer6.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart($composer6, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer6, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object value$iv$iv = $composer6.rememberedValue();
            if (value$iv$iv == Composer.INSTANCE.getEmpty()) {
                value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer6);
                $composer6.updateRememberedValue(value$iv$iv);
            }
            final CoroutineScope scope = (CoroutineScope) value$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer6);
            ComposerKt.sourceInformationMarkerEnd($composer6);
            $composer6.startReplaceGroup(-967930139);
            ComposerKt.sourceInformation($composer6, "CC(remember):OmegaDrawer.kt#9igjgp");
            Object value$iv3 = $composer6.rememberedValue();
            if (value$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer6.updateRememberedValue(value$iv3);
            }
            MutableState menu$delegate2 = (MutableState) value$iv3;
            $composer6.endReplaceGroup();
            Boolean boolValueOf = Boolean.valueOf(forceMenu);
            $composer6.startReplaceGroup(-967928063);
            ComposerKt.sourceInformation($composer6, "CC(remember):OmegaDrawer.kt#9igjgp");
            boolean invalid$iv8 = ($dirty3 & 14) == 4;
            Object it$iv8 = $composer6.rememberedValue();
            if (invalid$iv8 || it$iv8 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = (Function2) new OmegaDrawerKt$SessionRow$1$1(forceMenu, menu$delegate2, null);
                $composer6.updateRememberedValue(value$iv4);
                it$iv8 = value$iv4;
            }
            $composer6.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv8, $composer6, $dirty3 & 14);
            Boolean boolValueOf2 = Boolean.valueOf(open);
            $composer6.startReplaceGroup(-967926086);
            ComposerKt.sourceInformation($composer6, "CC(remember):OmegaDrawer.kt#9igjgp");
            boolean invalid$iv9 = ((234881024 & $dirty2) == 67108864) | $composer6.changedInstance(offset) | $composer6.changed(revealPx);
            Object it$iv9 = $composer6.rememberedValue();
            if (invalid$iv9 || it$iv9 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = (Function2) new OmegaDrawerKt$SessionRow$2$1(open, offset, revealPx, null);
                $composer6.updateRememberedValue(value$iv5);
                it$iv9 = value$iv5;
            }
            $composer6.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv9, $composer6, ($dirty2 >> 24) & 14);
            $composer6.startReplaceGroup(-967918090);
            ComposerKt.sourceInformation($composer6, "CC(remember):OmegaDrawer.kt#9igjgp");
            boolean invalid$iv10 = $composer6.changedInstance(scope) | $composer6.changedInstance(offset) | $composer6.changed(revealPx);
            Object it$iv10 = $composer6.rememberedValue();
            if (invalid$iv10 || it$iv10 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = new Function1() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaDrawerKt.SessionRow$lambda$101$lambda$100(scope, offset, revealPx, ((Float) obj).floatValue());
                    }
                };
                $composer6.updateRememberedValue(value$iv6);
                it$iv10 = value$iv6;
            }
            $composer6.endReplaceGroup();
            DraggableState drag = DraggableKt.rememberDraggableState((Function1) it$iv10, $composer6, 0);
            boolean face = (indent || selecting) ? false : true;
            if (sub != null) {
                it = sub;
            } else if (indent || (lastMessage = se.getLastMessage()) == null || (strReplace$default = StringsKt.replace$default(lastMessage, '\n', ' ', false, 4, (Object) null)) == null || (strReplace$default2 = StringsKt.replace$default(strReplace$default, "**", "", false, 4, (Object) null)) == null || (strReplace$default3 = StringsKt.replace$default(strReplace$default2, "`", "", false, 4, (Object) null)) == null || (it = StringsKt.trim((CharSequence) strReplace$default3).toString()) == null) {
                it = null;
            } else {
                if (!(it.length() > 0)) {
                    it = null;
                }
            }
            String line2 = it;
            $composer6.startReplaceGroup(-967905097);
            ComposerKt.sourceInformation($composer6, "CC(remember):OmegaDrawer.kt#9igjgp");
            Object it$iv11 = $composer6.rememberedValue();
            if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                Object value$iv7 = new SimpleDateFormat("HH:mm", Locale.CHINA);
                $composer6.updateRememberedValue(value$iv7);
                it$iv11 = value$iv7;
            }
            SimpleDateFormat hm = (SimpleDateFormat) it$iv11;
            $composer6.endReplaceGroup();
            $composer6.startReplaceGroup(-967902986);
            ComposerKt.sourceInformation($composer6, "CC(remember):OmegaDrawer.kt#9igjgp");
            Object value$iv8 = $composer6.rememberedValue();
            if (value$iv8 == Composer.INSTANCE.getEmpty()) {
                value$iv8 = new SimpleDateFormat("M月d日", Locale.CHINA);
                $composer6.updateRememberedValue(value$iv8);
            }
            SimpleDateFormat md = (SimpleDateFormat) value$iv8;
            $composer6.endReplaceGroup();
            Modifier modifierM839paddingqDBjuR0$default = PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), indent ? Dp.m7946constructorimpl(20) : Dp.m7946constructorimpl(0), 0.0f, 0.0f, 0.0f, 14, null);
            if (indent) {
                if (line2 != null) {
                    $this$dp$iv = 58;
                } else {
                    fM7946constructorimpl = Dp.m7946constructorimpl(48);
                }
                Modifier modifier$iv = SizeKt.m873height3ABfNKs(modifierM839paddingqDBjuR0$default, fM7946constructorimpl);
                ComposerKt.sourceInformationMarkerStart($composer6, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                localMap$iv$iv = $composer6.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer6, modifier$iv);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer6.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer6.startReusableNode();
                if ($composer6.getInserting()) {
                    function7 = constructor;
                    $composer6.createNode(function7);
                } else {
                    function7 = constructor;
                    $composer6.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer6);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    localMap$iv$iv2 = localMap$iv$iv;
                    measurePolicy$iv2 = measurePolicy$iv;
                } else {
                    localMap$iv$iv2 = localMap$iv$iv;
                    measurePolicy$iv2 = measurePolicy$iv;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                    int i = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer6, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    int i2 = ((0 >> 6) & 112) | 6;
                    $this$SessionRow_u24lambda_u24126 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer6, 374670421, "C696@41825L43,708@42520L240,715@42856L39,717@43044L51,716@42946L62,695@41774L3154,746@44986L16,746@45055L917,746@44937L1035:OmegaDrawer.kt#ekthvz");
                    $composer6.startReplaceGroup(-542107393);
                    ComposerKt.sourceInformation($composer6, "682@40712L1053");
                    if (((Number) offset.getValue()).floatValue() == 0.0f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z || open) {
                        Modifier modifier$iv2 = PaddingKt.m839paddingqDBjuR0$default($this$SessionRow_u24lambda_u24126.matchParentSize(Modifier.INSTANCE), 0.0f, 0.0f, Dp.m7946constructorimpl(8), 0.0f, 11, null);
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getEnd();
                        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart($composer6, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer6, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        int $changed$iv$iv2 = (432 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                        CompositionLocalMap localMap$iv$iv5 = $composer6.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer6, modifier$iv2);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer6.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer6.startReusableNode();
                        if ($composer6.getInserting()) {
                            function8 = constructor2;
                            $composer6.createNode(function8);
                        } else {
                            function8 = constructor2;
                            $composer6.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer6);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                        int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer6, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        int i4 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer6, -2014186358, "C685@41044L36,683@40867L438,688@41318L28,691@41524L35,689@41359L396:OmegaDrawer.kt#ekthvz");
                        Modifier modifierM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxHeight$default(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(70)), 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(4), 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(12))), ColorKt.Color(4285229939L), null, 2, null);
                        $composer6.startReplaceGroup(-1588989595);
                        ComposerKt.sourceInformation($composer6, "CC(remember):OmegaDrawer.kt#9igjgp");
                        if (($dirty3 & 112) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if ((458752 & $dirty3) == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        invalid$iv = z2 | z3;
                        Object it$iv12 = $composer6.rememberedValue();
                        if (!invalid$iv || it$iv12 == Composer.INSTANCE.getEmpty()) {
                            function9 = function1;
                            value$iv = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return OmegaDrawerKt.SessionRow$lambda$126$lambda$111$lambda$106$lambda$105(function9, function4);
                                }
                            };
                            $composer6.updateRememberedValue(value$iv);
                        } else {
                            value$iv = it$iv12;
                            function9 = function1;
                        }
                        $composer6.endReplaceGroup();
                        Modifier modifier$iv3 = TestTagKt.testTag(OmegaMotionKt.pressable$default(modifierM260backgroundbw27NRU$default, false, false, (Function0) value$iv, 3, null), "omega_swipe_archive");
                        Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer6, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                        int $changed$iv$iv3 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                        CompositionLocalMap localMap$iv$iv6 = $composer6.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer6, modifier$iv3);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                        $this$SessionRow_u24lambda_u24127 = $this$SessionRow_u24lambda_u24126;
                        ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer6.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer6.startReusableNode();
                        if ($composer6.getInserting()) {
                            function10 = constructor3;
                            $composer6.createNode(function10);
                        } else {
                            function10 = constructor3;
                            $composer6.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer6);
                        $composer2 = $composer6;
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                        int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer6, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        int i6 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer6, -1577892950, "C687@41182L121:OmegaDrawer.kt#ekthvz");
                        if (archivedView) {
                            str = "恢复";
                        } else {
                            str = "归档";
                        }
                        TextStyle caption = OmegaType.INSTANCE.getCaption();
                        TextKt.m3225Text4IGK_g(str, (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption.platformStyle : null, (16777183 & 1048576) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), $composer6, 384, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd($composer6);
                        ComposerKt.sourceInformationMarkerEnd($composer6);
                        $composer6.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer6);
                        ComposerKt.sourceInformationMarkerEnd($composer6);
                        ComposerKt.sourceInformationMarkerEnd($composer6);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer6, 6);
                        Modifier modifierM260backgroundbw27NRU$default2 = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxHeight$default(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(70)), 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(4), 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(12))), s.m9379getBad0d7_KjU(), null, 2, null);
                        $composer6.startReplaceGroup(-1588974236);
                        ComposerKt.sourceInformation($composer6, "CC(remember):OmegaDrawer.kt#9igjgp");
                        if (($dirty3 & 112) == 32) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if ((3670016 & $dirty3) == 1048576) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        invalid$iv2 = z4 | z5;
                        it$iv = $composer6.rememberedValue();
                        if (invalid$iv2 || it$iv == Composer.INSTANCE.getEmpty()) {
                            Object value$iv9 = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda14
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return OmegaDrawerKt.SessionRow$lambda$126$lambda$111$lambda$109$lambda$108(function9, function5);
                                }
                            };
                            $composer6.updateRememberedValue(value$iv9);
                            it$iv = value$iv9;
                        }
                        $composer6.endReplaceGroup();
                        Modifier modifier$iv4 = TestTagKt.testTag(OmegaMotionKt.pressable$default(modifierM260backgroundbw27NRU$default2, false, false, (Function0) it$iv, 3, null), "omega_swipe_delete");
                        Alignment contentAlignment$iv3 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer6, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv8 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                        int $changed$iv$iv4 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                        CompositionLocalMap localMap$iv$iv7 = $composer6.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer6, modifier$iv4);
                        constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer6.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer6.startReusableNode();
                        if ($composer6.getInserting()) {
                            function11 = constructor4;
                            $composer6.createNode(function11);
                        } else {
                            function11 = constructor4;
                            $composer6.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer6);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                        int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer6, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                        int i8 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer6, -1577419642, "C693@41660L93:OmegaDrawer.kt#ekthvz");
                        TextStyle caption2 = OmegaType.INSTANCE.getCaption();
                        TextKt.m3225Text4IGK_g("删除", (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption2.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption2.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption2.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? caption2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption2.platformStyle : null, (16777183 & 1048576) != 0 ? caption2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption2.paragraphStyle.getTextMotion() : null), $composer6, 390, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd($composer6);
                        ComposerKt.sourceInformationMarkerEnd($composer6);
                        $composer6.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer6);
                        ComposerKt.sourceInformationMarkerEnd($composer6);
                        ComposerKt.sourceInformationMarkerEnd($composer6);
                        ComposerKt.sourceInformationMarkerEnd($composer6);
                        ComposerKt.sourceInformationMarkerEnd($composer6);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                    } else {
                        $composer2 = $composer6;
                        $this$SessionRow_u24lambda_u24127 = $this$SessionRow_u24lambda_u24126;
                        function9 = function1;
                    }
                    $composer2.endReplaceGroup();
                    Modifier modifierMatchParentSize = $this$SessionRow_u24lambda_u24127.matchParentSize(Modifier.INSTANCE);
                    $composer3 = $composer2;
                    $composer3.startReplaceGroup(-542071795);
                    ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDrawer.kt#9igjgp");
                    invalid$iv3 = $composer3.changedInstance(offset);
                    it$iv2 = $composer3.rememberedValue();
                    if (invalid$iv3 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv10 = new Function1() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OmegaDrawerKt.SessionRow$lambda$126$lambda$113$lambda$112(offset, (Density) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv10);
                        it$iv2 = value$iv10;
                    }
                    $composer3.endReplaceGroup();
                    Modifier modifierClip = ClipKt.clip(PaddingKt.m836paddingVpY3zN4(OffsetKt.offset(modifierMatchParentSize, (Function1) it$iv2), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(2)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(12)));
                    if (isSelected) {
                        long jM9377getAccent0d7_KjU = s.m9377getAccent0d7_KjU();
                        jM5238getTransparent0d7_KjU = Color.m5201copywmQWz5c(jM9377getAccent0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9377getAccent0d7_KjU) : 0.18f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9377getAccent0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9377getAccent0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9377getAccent0d7_KjU) : 0.0f);
                    } else if (current) {
                        if (s.getDark()) {
                            jM5201copywmQWz5c = s.m9390getSurface20d7_KjU();
                        } else {
                            long jM5229getBlack0d7_KjU = Color.INSTANCE.m5229getBlack0d7_KjU();
                            jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU) : 0.06f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU) : 0.0f);
                        }
                        jM5238getTransparent0d7_KjU = jM5201copywmQWz5c;
                    } else {
                        if (((Number) offset.getValue()).floatValue() == 0.0f) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z6) {
                            jM5238getTransparent0d7_KjU = Color.INSTANCE.m5238getTransparent0d7_KjU();
                        } else {
                            if (s.getDark()) {
                                jM9389getSurface0d7_KjU = ColorKt.Color(4279308564L);
                            } else {
                                jM9389getSurface0d7_KjU = s.m9389getSurface0d7_KjU();
                            }
                            jM5238getTransparent0d7_KjU = jM9389getSurface0d7_KjU;
                        }
                    }
                    Modifier modifierM260backgroundbw27NRU$default3 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip, jM5238getTransparent0d7_KjU, null, 2, null);
                    Orientation orientation = Orientation.Horizontal;
                    boolean z11 = !selecting;
                    $composer3.startReplaceGroup(-542049358);
                    ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDrawer.kt#9igjgp");
                    boolean zChangedInstance = $composer6.changedInstance(offset) | $composer6.changed(revealPx);
                    if (($dirty3 & 112) == 32) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    invalid$iv4 = zChangedInstance | z7;
                    it$iv3 = $composer3.rememberedValue();
                    if (!invalid$iv4 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv11 = (Function3) new OmegaDrawerKt$SessionRow$3$3$1(offset, revealPx, function9, null);
                        $composer3.updateRememberedValue(value$iv11);
                        it$iv3 = value$iv11;
                    }
                    $composer3.endReplaceGroup();
                    Modifier modifierDraggable = DraggableKt.draggable(modifierM260backgroundbw27NRU$default3, drag, orientation, (188 & 4) != 0 ? true : z11, (188 & 8) != 0 ? null : null, (188 & 16) != 0 ? false : false, (188 & 32) != 0 ? DraggableKt.NoOpOnDragStarted : null, (188 & 64) != 0 ? DraggableKt.NoOpOnDragStopped : (Function3) it$iv3, (188 & 128) != 0 ? false : false);
                    $composer3.startReplaceGroup(-542038807);
                    ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDrawer.kt#9igjgp");
                    it$iv4 = $composer3.rememberedValue();
                    if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv12 = InteractionSourceKt.MutableInteractionSource();
                        $composer3.updateRememberedValue(value$iv12);
                        it$iv4 = value$iv12;
                    }
                    MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) it$iv4;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-542032779);
                    ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDrawer.kt#9igjgp");
                    if (($dirty2 & 3670016) == 1048576) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    invalid$iv5 = z8 | $composer6.changedInstance(haptics);
                    it$iv5 = $composer3.rememberedValue();
                    if (!invalid$iv5 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                        menu$delegate = menu$delegate2;
                        Object value$iv13 = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OmegaDrawerKt.SessionRow$lambda$126$lambda$117$lambda$116(selecting, haptics, menu$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv13);
                        it$iv5 = value$iv13;
                    } else {
                        menu$delegate = menu$delegate2;
                    }
                    Function0 function16 = (Function0) it$iv5;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-542035904);
                    ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDrawer.kt#9igjgp");
                    boolean zChangedInstance2 = $composer6.changedInstance(offset);
                    if (($dirty3 & 112) == 32) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z12 = zChangedInstance2 | z9;
                    if (($dirty3 & 896) == 256) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    invalid$iv6 = z12 | z10;
                    it$iv6 = $composer3.rememberedValue();
                    if (!invalid$iv6 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv14 = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda17
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OmegaDrawerKt.SessionRow$lambda$126$lambda$119$lambda$118(offset, function9, function0);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv14);
                        it$iv6 = value$iv14;
                    }
                    $composer3.endReplaceGroup();
                    Modifier modifier$iv5 = PaddingKt.m837paddingVpY3zN4$default(ClickableKt.m304combinedClickableauXiCPI(modifierDraggable, mutableInteractionSource, null, (444 & 4) != 0, (444 & 8) != 0 ? null : null, (444 & 16) != 0 ? null : null, (444 & 32) != 0 ? null : null, (444 & 64) != 0 ? null : function16, (444 & 128) != 0 ? null : null, (444 & 256) != 0, (Function0) it$iv6), Dp.m7946constructorimpl(12), 0.0f, 2, null);
                    Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                    measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv5 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                    modifier$iv$iv = modifier$iv5;
                    Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
                    constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function12 = constructor5;
                        $composer3.createNode(function12);
                    } else {
                        function12 = constructor5;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer3);
                    $composer4 = $composer6;
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                        measurePolicy$iv4 = measurePolicy$iv3;
                        localMap$iv$iv4 = localMap$iv$iv3;
                    } else {
                        measurePolicy$iv4 = measurePolicy$iv3;
                        localMap$iv$iv4 = localMap$iv$iv3;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                        int i9 = ($changed$iv$iv$iv5 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i10 = ((384 >> 6) & 112) | 6;
                        RowScope $this$SessionRow_u24lambda_u24126_u24lambda_u24123 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer3, -2011803047, "C732@44056L862:OmegaDrawer.kt#ekthvz");
                        $composer3.startReplaceGroup(-1588918777);
                        ComposerKt.sourceInformation($composer3, "723@43278L329,727@43624L29");
                        if (selecting) {
                            Modifier modifierClip2 = ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), RoundedCornerShapeKt.getCircleShape());
                            companion = Modifier.INSTANCE;
                            if (isSelected) {
                                modifierM272borderxT4_qwU = BackgroundKt.m260backgroundbw27NRU$default(companion, s.m9377getAccent0d7_KjU(), null, 2, null);
                            } else {
                                modifierM272borderxT4_qwU = BorderKt.m272borderxT4_qwU(companion, Dp.m7946constructorimpl((float) 1.4d), s.m9385getInk20d7_KjU(), RoundedCornerShapeKt.getCircleShape());
                            }
                            Modifier modifier$iv6 = modifierClip2.then(modifierM272borderxT4_qwU);
                            Alignment contentAlignment$iv4 = Alignment.INSTANCE.getCenter();
                            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv9 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
                            int $changed$iv$iv6 = (48 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                            CompositionLocalMap localMap$iv$iv8 = $composer3.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer3, modifier$iv6);
                            constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer3.startReusableNode();
                            if ($composer3.getInserting()) {
                                function15 = constructor8;
                                $composer3.createNode(function15);
                            } else {
                                function15 = constructor8;
                                $composer3.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv8 = Updater.m4522constructorimpl($composer3);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv8.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv8.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv8))) {
                                $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv8));
                                $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv8), setCompositeKeyHash6);
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                            int i11 = ($changed$iv$iv$iv6 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                            int i12 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, -1575572848, "C:OmegaDrawer.kt#ekthvz");
                            $composer3.startReplaceGroup(1750290387);
                            ComposerKt.sourceInformation($composer3, "726@43538L67");
                            if (isSelected) {
                                OmegaIconsKt.m9205OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getCheck(), null, null, Dp.m7946constructorimpl(14), s.m9388getOnAccent0d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
                            }
                            $composer3.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer3, 6);
                        } else {
                            modifier$iv$iv = modifier$iv$iv;
                        }
                        $composer3.endReplaceGroup();
                        $composer3.startReplaceGroup(-1588905147);
                        ComposerKt.sourceInformation($composer3, "729@43718L62,729@43782L28");
                        if (se.getPinnedAt() != null) {
                            measurePolicy$iv5 = measurePolicy$iv2;
                            if (!indent) {
                                OmegaIconsKt.m9205OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getPin(), "已置顶", null, Dp.m7946constructorimpl(15), s.m9385getInk20d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
                                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                            }
                        } else {
                            measurePolicy$iv5 = measurePolicy$iv2;
                        }
                        $composer3.endReplaceGroup();
                        if (face) {
                            $composer3.startReplaceGroup(-2011267120);
                            ComposerKt.sourceInformation($composer3, "730@43837L46,730@43885L29");
                            int $i$f$getDp = $dirty2 >> 9;
                            OmegaOpenBotKt.m9266OmegaThreadFaceuFdPcIQ(se.getId(), Dp.m7946constructorimpl(40), unread, $composer3, 48 | ($i$f$getDp & 896), 0);
                            $composer5 = $composer3;
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer5, 6);
                            $composer5.endReplaceGroup();
                        } else {
                            $composer5 = $composer3;
                            if (unread) {
                                $composer5.startReplaceGroup(-2011156512);
                                ComposerKt.sourceInformation($composer5, "731@43948L63,731@44013L28");
                                BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(7)), RoundedCornerShapeKt.getCircleShape()), s.m9377getAccent0d7_KjU(), null, 2, null), $composer5, 0);
                                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer5, 6);
                            } else {
                                $composer5.startReplaceGroup(-2011063295);
                            }
                            $composer5.endReplaceGroup();
                        }
                        Modifier modifier$iv7 = RowScope.weight$default($this$SessionRow_u24lambda_u24126_u24lambda_u24123, Modifier.INSTANCE, 1.0f, false, 2, null);
                        ComposerKt.sourceInformationMarkerStart($composer5, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv10 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer5, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv7 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
                        CompositionLocalMap localMap$iv$iv9 = $composer5.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer5, modifier$iv7);
                        constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer5.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer5.startReusableNode();
                        if ($composer5.getInserting()) {
                            function13 = constructor6;
                            $composer5.createNode(function13);
                        } else {
                            function13 = constructor6;
                            $composer5.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv6 = Updater.m4522constructorimpl($composer5);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                            $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                            $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash7);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                        int i13 = ($changed$iv$iv$iv7 >> 6) & 14;
                        $composer$iv = $composer5;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        int i14 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -1574975199, "C733@44102L664:OmegaDrawer.kt#ekthvz");
                        Alignment.Vertical verticalAlignment$iv3 = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier modifier$iv$iv2 = Modifier.INSTANCE;
                        Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv11 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer$iv, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv8 = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                        CompositionLocalMap localMap$iv$iv10 = $composer$iv.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv$iv2);
                        constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer$iv.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv.startReusableNode();
                        if ($composer$iv.getInserting()) {
                            function14 = constructor7;
                            $composer$iv.createNode(function14);
                        } else {
                            function14 = constructor7;
                            $composer$iv.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv7 = Updater.m4522constructorimpl($composer$iv);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv7.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv7.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv7))) {
                            $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
                            $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), setCompositeKeyHash8);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                        int i15 = ($changed$iv$iv$iv8 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i16 = ((384 >> 6) & 112) | 6;
                        RowScope $this$SessionRow_u24lambda_u24126_u24lambda_u24123_u24lambda_u24122_u24lambda_u24121 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 1017162216, "C734@44176L328:OmegaDrawer.kt#ekthvz");
                        TextStyle body = OmegaType.INSTANCE.getBody();
                        long arg0$iv = OmegaType.INSTANCE.getBody().m7411getFontSizeXSAIIZE();
                        TextUnitKt.m8153checkArithmeticR2X_6o(arg0$iv);
                        long jPack = TextUnitKt.pack(TextUnit.m8138getRawTypeimpl(arg0$iv), TextUnit.m8140getValueimpl(arg0$iv) * 1.04f);
                        if (indent) {
                            fontWeight = OmegaType.INSTANCE.getBody().getFontWeight();
                        } else {
                            fontWeight = FontWeight.INSTANCE.getSemiBold();
                        }
                        TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$SessionRow_u24lambda_u24126_u24lambda_u24123_u24lambda_u24122_u24lambda_u24121, Modifier.INSTANCE, 1.0f, false, 2, null), s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, body.m7406copyp1EtxEg((16777183 & 1) != 0 ? body.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? body.spanStyle.getFontSize() : jPack, (16777183 & 4) != 0 ? body.spanStyle.getFontWeight() : fontWeight, (16777183 & 8) != 0 ? body.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body.platformStyle : null, (16777183 & 1048576) != 0 ? body.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body.paragraphStyle.getTextMotion() : null), $composer$iv, ($dirty2 >> 3) & 14, 3120, 55288);
                        $composer$iv.startReplaceGroup(-1352650818);
                        ComposerKt.sourceInformation($composer$iv, "739@44579L28,740@44632L94");
                        if (indent && sub == null) {
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer$iv, 6);
                            TextKt.m3225Text4IGK_g(OmegaOpenBotKt.shortTime(se.getUpdatedAt(), hm, md), (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer$iv, 0, 3072, 57338);
                        }
                        $composer$iv.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer$iv.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer$iv.startReplaceGroup(1750330777);
                        ComposerKt.sourceInformation($composer$iv, "743@44802L102");
                        if (line2 != null) {
                            TextKt.m3225Text4IGK_g(line2, (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer$iv, 0, 3120, 55290);
                        }
                        $composer$iv.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer5.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        boolean zSessionRow$lambda$96 = SessionRow$lambda$96(menu$delegate);
                        $composer3.startReplaceGroup(-541970670);
                        ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDrawer.kt#9igjgp");
                        it$iv7 = $composer3.rememberedValue();
                        if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv15 = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda18
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return OmegaDrawerKt.SessionRow$lambda$126$lambda$125$lambda$124(menu$delegate);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv15);
                            it$iv7 = value$iv15;
                        }
                        $composer3.endReplaceGroup();
                        AndroidMenu_androidKt.m2296DropdownMenuIlH_yew(zSessionRow$lambda$96, (Function0) it$iv7, TestTagKt.testTag(Modifier.INSTANCE, "omega_session_menu"), 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1068165346, true, new OmegaDrawerKt$SessionRow$3$9(archivedView, function2, function3, function4, function6, function5, se, menu$delegate, s), $composer3, 54), $composer3, 432, 48, 2040);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer6);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                    $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                    $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash5);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                    int i17 = ($changed$iv$iv$iv5 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i18 = ((384 >> 6) & 112) | 6;
                    RowScope $this$SessionRow_u24lambda_u24126_u24lambda_u24124 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, -2011803047, "C732@44056L862:OmegaDrawer.kt#ekthvz");
                    $composer3.startReplaceGroup(-1588918777);
                    ComposerKt.sourceInformation($composer3, "723@43278L329,727@43624L29");
                    if (selecting) {
                        Modifier modifierClip3 = ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), RoundedCornerShapeKt.getCircleShape());
                        companion = Modifier.INSTANCE;
                        if (isSelected) {
                            modifierM272borderxT4_qwU = BackgroundKt.m260backgroundbw27NRU$default(companion, s.m9377getAccent0d7_KjU(), null, 2, null);
                        } else {
                            modifierM272borderxT4_qwU = BorderKt.m272borderxT4_qwU(companion, Dp.m7946constructorimpl((float) 1.4d), s.m9385getInk20d7_KjU(), RoundedCornerShapeKt.getCircleShape());
                        }
                        Modifier modifier$iv8 = modifierClip3.then(modifierM272borderxT4_qwU);
                        Alignment contentAlignment$iv5 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv12 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, false);
                        int $changed$iv$iv9 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv11 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer3, modifier$iv8);
                        constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function15 = constructor8;
                            $composer3.createNode(function15);
                        } else {
                            function15 = constructor8;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv8 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv8.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv8));
                        $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv8), setCompositeKeyHash9);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
                        int i19 = ($changed$iv$iv$iv9 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                        int i110 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1575572848, "C:OmegaDrawer.kt#ekthvz");
                        $composer3.startReplaceGroup(1750290387);
                        ComposerKt.sourceInformation($composer3, "726@43538L67");
                        if (isSelected) {
                            OmegaIconsKt.m9205OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getCheck(), null, null, Dp.m7946constructorimpl(14), s.m9388getOnAccent0d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
                        }
                        $composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer3, 6);
                    } else {
                        modifier$iv$iv = modifier$iv$iv;
                    }
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-1588905147);
                    ComposerKt.sourceInformation($composer3, "729@43718L62,729@43782L28");
                    if (se.getPinnedAt() != null) {
                        measurePolicy$iv5 = measurePolicy$iv2;
                        if (!indent) {
                            OmegaIconsKt.m9205OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getPin(), "已置顶", null, Dp.m7946constructorimpl(15), s.m9385getInk20d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                        }
                    } else {
                        measurePolicy$iv5 = measurePolicy$iv2;
                    }
                    $composer3.endReplaceGroup();
                    if (face) {
                        $composer3.startReplaceGroup(-2011267120);
                        ComposerKt.sourceInformation($composer3, "730@43837L46,730@43885L29");
                        int $i$f$getDp2 = $dirty2 >> 9;
                        OmegaOpenBotKt.m9266OmegaThreadFaceuFdPcIQ(se.getId(), Dp.m7946constructorimpl(40), unread, $composer3, 48 | ($i$f$getDp2 & 896), 0);
                        $composer5 = $composer3;
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer5, 6);
                        $composer5.endReplaceGroup();
                    } else {
                        $composer5 = $composer3;
                        if (unread) {
                            $composer5.startReplaceGroup(-2011156512);
                            ComposerKt.sourceInformation($composer5, "731@43948L63,731@44013L28");
                            BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(7)), RoundedCornerShapeKt.getCircleShape()), s.m9377getAccent0d7_KjU(), null, 2, null), $composer5, 0);
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer5, 6);
                        } else {
                            $composer5.startReplaceGroup(-2011063295);
                        }
                        $composer5.endReplaceGroup();
                    }
                    Modifier modifier$iv9 = RowScope.weight$default($this$SessionRow_u24lambda_u24126_u24lambda_u24124, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart($composer5, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv13 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer5, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv10 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
                    CompositionLocalMap localMap$iv$iv12 = $composer5.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer5, modifier$iv9);
                    constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer5.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer5.startReusableNode();
                    if ($composer5.getInserting()) {
                        function13 = constructor6;
                        $composer5.createNode(function13);
                    } else {
                        function13 = constructor6;
                        $composer5.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv6 = Updater.m4522constructorimpl($composer5);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv6.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                    $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash10);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv10, ComposeUiNode.INSTANCE.getSetModifier());
                    int i111 = ($changed$iv$iv$iv10 >> 6) & 14;
                    $composer$iv = $composer5;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    int i112 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1574975199, "C733@44102L664:OmegaDrawer.kt#ekthvz");
                    Alignment.Vertical verticalAlignment$iv4 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier$iv$iv3 = Modifier.INSTANCE;
                    Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv14 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer$iv, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv11 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                    CompositionLocalMap localMap$iv$iv13 = $composer$iv.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv$iv3);
                    constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer$iv.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv.startReusableNode();
                    if ($composer$iv.getInserting()) {
                        function14 = constructor7;
                        $composer$iv.createNode(function14);
                    } else {
                        function14 = constructor7;
                        $composer$iv.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv7 = Updater.m4522constructorimpl($composer$iv);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv7.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
                    $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), setCompositeKeyHash11);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv11, ComposeUiNode.INSTANCE.getSetModifier());
                    int i113 = ($changed$iv$iv$iv11 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i114 = ((384 >> 6) & 112) | 6;
                    RowScope $this$SessionRow_u24lambda_u24126_u24lambda_u24123_u24lambda_u24122_u24lambda_u24122 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1017162216, "C734@44176L328:OmegaDrawer.kt#ekthvz");
                    TextStyle body2 = OmegaType.INSTANCE.getBody();
                    long arg0$iv2 = OmegaType.INSTANCE.getBody().m7411getFontSizeXSAIIZE();
                    TextUnitKt.m8153checkArithmeticR2X_6o(arg0$iv2);
                    long jPack2 = TextUnitKt.pack(TextUnit.m8138getRawTypeimpl(arg0$iv2), TextUnit.m8140getValueimpl(arg0$iv2) * 1.04f);
                    if (indent) {
                        fontWeight = FontWeight.INSTANCE.getSemiBold();
                    } else {
                        fontWeight = OmegaType.INSTANCE.getBody().getFontWeight();
                    }
                    TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$SessionRow_u24lambda_u24126_u24lambda_u24123_u24lambda_u24122_u24lambda_u24122, Modifier.INSTANCE, 1.0f, false, 2, null), s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, body2.m7406copyp1EtxEg((16777183 & 1) != 0 ? body2.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? body2.spanStyle.getFontSize() : jPack2, (16777183 & 4) != 0 ? body2.spanStyle.getFontWeight() : fontWeight, (16777183 & 8) != 0 ? body2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body2.platformStyle : null, (16777183 & 1048576) != 0 ? body2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body2.paragraphStyle.getTextMotion() : null), $composer$iv, ($dirty2 >> 3) & 14, 3120, 55288);
                    $composer$iv.startReplaceGroup(-1352650818);
                    ComposerKt.sourceInformation($composer$iv, "739@44579L28,740@44632L94");
                    if (indent) {
                    }
                    $composer$iv.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer$iv.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer$iv.startReplaceGroup(1750330777);
                    ComposerKt.sourceInformation($composer$iv, "743@44802L102");
                    if (line2 != null) {
                        TextKt.m3225Text4IGK_g(line2, (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer$iv, 0, 3120, 55290);
                    }
                    $composer$iv.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer5.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    boolean zSessionRow$lambda$97 = SessionRow$lambda$96(menu$delegate);
                    $composer3.startReplaceGroup(-541970670);
                    ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDrawer.kt#9igjgp");
                    it$iv7 = $composer3.rememberedValue();
                    if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv16 = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OmegaDrawerKt.SessionRow$lambda$126$lambda$125$lambda$124(menu$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv16);
                        it$iv7 = value$iv16;
                    }
                    $composer3.endReplaceGroup();
                    AndroidMenu_androidKt.m2296DropdownMenuIlH_yew(zSessionRow$lambda$97, (Function0) it$iv7, TestTagKt.testTag(Modifier.INSTANCE, "omega_session_menu"), 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1068165346, true, new OmegaDrawerKt$SessionRow$3$9(archivedView, function2, function3, function4, function6, function5, se, menu$delegate, s), $composer3, 54), $composer3, 432, 48, 2040);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i20 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer6, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i21 = ((0 >> 6) & 112) | 6;
                $this$SessionRow_u24lambda_u24126 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer6, 374670421, "C696@41825L43,708@42520L240,715@42856L39,717@43044L51,716@42946L62,695@41774L3154,746@44986L16,746@45055L917,746@44937L1035:OmegaDrawer.kt#ekthvz");
                $composer6.startReplaceGroup(-542107393);
                ComposerKt.sourceInformation($composer6, "682@40712L1053");
                if (((Number) offset.getValue()).floatValue() == 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    Modifier modifier$iv10 = PaddingKt.m839paddingqDBjuR0$default($this$SessionRow_u24lambda_u24126.matchParentSize(Modifier.INSTANCE), 0.0f, 0.0f, Dp.m7946constructorimpl(8), 0.0f, 11, null);
                    Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.getEnd();
                    Alignment.Vertical verticalAlignment$iv5 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer6, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv15 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, verticalAlignment$iv5, $composer6, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv12 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                    CompositionLocalMap localMap$iv$iv14 = $composer6.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer6, modifier$iv10);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv12 = (($changed$iv$iv12 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer6.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer6.startReusableNode();
                    if ($composer6.getInserting()) {
                        function8 = constructor2;
                        $composer6.createNode(function8);
                    } else {
                        function8 = constructor2;
                        $composer6.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer6);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash12 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash12);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv12, ComposeUiNode.INSTANCE.getSetModifier());
                    int i22 = ($changed$iv$iv$iv12 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer6, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    int i23 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer6, -2014186358, "C685@41044L36,683@40867L438,688@41318L28,691@41524L35,689@41359L396:OmegaDrawer.kt#ekthvz");
                    Modifier modifierM260backgroundbw27NRU$default4 = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxHeight$default(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(70)), 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(4), 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(12))), ColorKt.Color(4285229939L), null, 2, null);
                    $composer6.startReplaceGroup(-1588989595);
                    ComposerKt.sourceInformation($composer6, "CC(remember):OmegaDrawer.kt#9igjgp");
                    if (($dirty3 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((458752 & $dirty3) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    invalid$iv = z2 | z3;
                    Object it$iv13 = $composer6.rememberedValue();
                    if (invalid$iv) {
                    }
                    function9 = function1;
                    value$iv = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaDrawerKt.SessionRow$lambda$126$lambda$111$lambda$106$lambda$105(function9, function4);
                        }
                    };
                    $composer6.updateRememberedValue(value$iv);
                    $composer6.endReplaceGroup();
                    Modifier modifier$iv11 = TestTagKt.testTag(OmegaMotionKt.pressable$default(modifierM260backgroundbw27NRU$default4, false, false, (Function0) value$iv, 3, null), "omega_swipe_archive");
                    Alignment contentAlignment$iv6 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer6, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv16 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv6, false);
                    int $changed$iv$iv13 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                    CompositionLocalMap localMap$iv$iv15 = $composer6.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer6, modifier$iv11);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv13 = (($changed$iv$iv13 << 6) & 896) | 6;
                    $this$SessionRow_u24lambda_u24127 = $this$SessionRow_u24lambda_u24126;
                    ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer6.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer6.startReusableNode();
                    if ($composer6.getInserting()) {
                        function10 = constructor3;
                        $composer6.createNode(function10);
                    } else {
                        function10 = constructor3;
                        $composer6.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer6);
                    $composer2 = $composer6;
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash13 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash13);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv13, ComposeUiNode.INSTANCE.getSetModifier());
                    int i24 = ($changed$iv$iv$iv13 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer6, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                    int i25 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer6, -1577892950, "C687@41182L121:OmegaDrawer.kt#ekthvz");
                    if (archivedView) {
                        str = "恢复";
                    } else {
                        str = "归档";
                    }
                    TextStyle caption3 = OmegaType.INSTANCE.getCaption();
                    TextKt.m3225Text4IGK_g(str, (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption3.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption3.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption3.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption3.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? caption3.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption3.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption3.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption3.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption3.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption3.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption3.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption3.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption3.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption3.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption3.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption3.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption3.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption3.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption3.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption3.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption3.platformStyle : null, (16777183 & 1048576) != 0 ? caption3.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption3.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption3.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption3.paragraphStyle.getTextMotion() : null), $composer6, 384, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    $composer6.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer6, 6);
                    Modifier modifierM260backgroundbw27NRU$default5 = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxHeight$default(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(70)), 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(4), 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(12))), s.m9379getBad0d7_KjU(), null, 2, null);
                    $composer6.startReplaceGroup(-1588974236);
                    ComposerKt.sourceInformation($composer6, "CC(remember):OmegaDrawer.kt#9igjgp");
                    if (($dirty3 & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if ((3670016 & $dirty3) == 1048576) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    invalid$iv2 = z4 | z5;
                    it$iv = $composer6.rememberedValue();
                    if (invalid$iv2) {
                        Object value$iv17 = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OmegaDrawerKt.SessionRow$lambda$126$lambda$111$lambda$109$lambda$108(function9, function5);
                            }
                        };
                        $composer6.updateRememberedValue(value$iv17);
                        it$iv = value$iv17;
                    } else {
                        Object value$iv18 = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OmegaDrawerKt.SessionRow$lambda$126$lambda$111$lambda$109$lambda$108(function9, function5);
                            }
                        };
                        $composer6.updateRememberedValue(value$iv18);
                        it$iv = value$iv18;
                    }
                    $composer6.endReplaceGroup();
                    Modifier modifier$iv12 = TestTagKt.testTag(OmegaMotionKt.pressable$default(modifierM260backgroundbw27NRU$default5, false, false, (Function0) it$iv, 3, null), "omega_swipe_delete");
                    Alignment contentAlignment$iv7 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer6, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv17 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv7, false);
                    int $changed$iv$iv14 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                    CompositionLocalMap localMap$iv$iv16 = $composer6.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer6, modifier$iv12);
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv14 = (($changed$iv$iv14 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer6.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer6.startReusableNode();
                    if ($composer6.getInserting()) {
                        function11 = constructor4;
                        $composer6.createNode(function11);
                    } else {
                        function11 = constructor4;
                        $composer6.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer6);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv17, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash14 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash14);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv14, ComposeUiNode.INSTANCE.getSetModifier());
                    int i26 = ($changed$iv$iv$iv14 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer6, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                    int i27 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer6, -1577419642, "C693@41660L93:OmegaDrawer.kt#ekthvz");
                    TextStyle caption4 = OmegaType.INSTANCE.getCaption();
                    TextKt.m3225Text4IGK_g("删除", (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption4.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption4.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption4.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption4.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? caption4.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption4.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption4.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption4.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption4.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption4.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption4.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption4.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption4.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption4.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption4.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption4.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption4.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption4.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption4.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption4.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption4.platformStyle : null, (16777183 & 1048576) != 0 ? caption4.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption4.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption4.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption4.paragraphStyle.getTextMotion() : null), $composer6, 390, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    $composer6.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                } else {
                    Modifier modifier$iv13 = PaddingKt.m839paddingqDBjuR0$default($this$SessionRow_u24lambda_u24126.matchParentSize(Modifier.INSTANCE), 0.0f, 0.0f, Dp.m7946constructorimpl(8), 0.0f, 11, null);
                    Arrangement.Horizontal horizontalArrangement$iv6 = Arrangement.INSTANCE.getEnd();
                    Alignment.Vertical verticalAlignment$iv6 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer6, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv18 = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, verticalAlignment$iv6, $composer6, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv15 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                    CompositionLocalMap localMap$iv$iv17 = $composer6.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer6, modifier$iv13);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv15 = (($changed$iv$iv15 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer6.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer6.startReusableNode();
                    if ($composer6.getInserting()) {
                        function8 = constructor2;
                        $composer6.createNode(function8);
                    } else {
                        function8 = constructor2;
                        $composer6.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer6);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv18, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv17, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash15 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash15);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv15, ComposeUiNode.INSTANCE.getSetModifier());
                    int i28 = ($changed$iv$iv$iv15 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer6, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                    int i29 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer6, -2014186358, "C685@41044L36,683@40867L438,688@41318L28,691@41524L35,689@41359L396:OmegaDrawer.kt#ekthvz");
                    Modifier modifierM260backgroundbw27NRU$default6 = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxHeight$default(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(70)), 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(4), 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(12))), ColorKt.Color(4285229939L), null, 2, null);
                    $composer6.startReplaceGroup(-1588989595);
                    ComposerKt.sourceInformation($composer6, "CC(remember):OmegaDrawer.kt#9igjgp");
                    if (($dirty3 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((458752 & $dirty3) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    invalid$iv = z2 | z3;
                    Object it$iv14 = $composer6.rememberedValue();
                    if (invalid$iv) {
                    }
                    function9 = function1;
                    value$iv = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaDrawerKt.SessionRow$lambda$126$lambda$111$lambda$106$lambda$105(function9, function4);
                        }
                    };
                    $composer6.updateRememberedValue(value$iv);
                    $composer6.endReplaceGroup();
                    Modifier modifier$iv14 = TestTagKt.testTag(OmegaMotionKt.pressable$default(modifierM260backgroundbw27NRU$default6, false, false, (Function0) value$iv, 3, null), "omega_swipe_archive");
                    Alignment contentAlignment$iv8 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer6, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv19 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv8, false);
                    int $changed$iv$iv16 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                    CompositionLocalMap localMap$iv$iv18 = $composer6.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv16 = ComposedModifierKt.materializeModifier($composer6, modifier$iv14);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv16 = (($changed$iv$iv16 << 6) & 896) | 6;
                    $this$SessionRow_u24lambda_u24127 = $this$SessionRow_u24lambda_u24126;
                    ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer6.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer6.startReusableNode();
                    if ($composer6.getInserting()) {
                        function10 = constructor3;
                        $composer6.createNode(function10);
                    } else {
                        function10 = constructor3;
                        $composer6.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer6);
                    $composer2 = $composer6;
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv19, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv18, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash16 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash16);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv16, ComposeUiNode.INSTANCE.getSetModifier());
                    int i210 = ($changed$iv$iv$iv16 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer6, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                    int i211 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer6, -1577892950, "C687@41182L121:OmegaDrawer.kt#ekthvz");
                    if (archivedView) {
                        str = "恢复";
                    } else {
                        str = "归档";
                    }
                    TextStyle caption5 = OmegaType.INSTANCE.getCaption();
                    TextKt.m3225Text4IGK_g(str, (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption5.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption5.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption5.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption5.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? caption5.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption5.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption5.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption5.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption5.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption5.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption5.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption5.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption5.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption5.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption5.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption5.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption5.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption5.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption5.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption5.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption5.platformStyle : null, (16777183 & 1048576) != 0 ? caption5.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption5.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption5.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption5.paragraphStyle.getTextMotion() : null), $composer6, 384, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    $composer6.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer6, 6);
                    Modifier modifierM260backgroundbw27NRU$default7 = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxHeight$default(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(70)), 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(4), 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(12))), s.m9379getBad0d7_KjU(), null, 2, null);
                    $composer6.startReplaceGroup(-1588974236);
                    ComposerKt.sourceInformation($composer6, "CC(remember):OmegaDrawer.kt#9igjgp");
                    if (($dirty3 & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if ((3670016 & $dirty3) == 1048576) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    invalid$iv2 = z4 | z5;
                    it$iv = $composer6.rememberedValue();
                    if (invalid$iv2) {
                        Object value$iv19 = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OmegaDrawerKt.SessionRow$lambda$126$lambda$111$lambda$109$lambda$108(function9, function5);
                            }
                        };
                        $composer6.updateRememberedValue(value$iv19);
                        it$iv = value$iv19;
                    } else {
                        Object value$iv110 = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OmegaDrawerKt.SessionRow$lambda$126$lambda$111$lambda$109$lambda$108(function9, function5);
                            }
                        };
                        $composer6.updateRememberedValue(value$iv110);
                        it$iv = value$iv110;
                    }
                    $composer6.endReplaceGroup();
                    Modifier modifier$iv15 = TestTagKt.testTag(OmegaMotionKt.pressable$default(modifierM260backgroundbw27NRU$default7, false, false, (Function0) it$iv, 3, null), "omega_swipe_delete");
                    Alignment contentAlignment$iv9 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer6, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv110 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv9, false);
                    int $changed$iv$iv17 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                    CompositionLocalMap localMap$iv$iv19 = $composer6.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv17 = ComposedModifierKt.materializeModifier($composer6, modifier$iv15);
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv17 = (($changed$iv$iv17 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer6.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer6.startReusableNode();
                    if ($composer6.getInserting()) {
                        function11 = constructor4;
                        $composer6.createNode(function11);
                    } else {
                        function11 = constructor4;
                        $composer6.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer6);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv19, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash17 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash17);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv17, ComposeUiNode.INSTANCE.getSetModifier());
                    int i212 = ($changed$iv$iv$iv17 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer6, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
                    int i213 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer6, -1577419642, "C693@41660L93:OmegaDrawer.kt#ekthvz");
                    TextStyle caption6 = OmegaType.INSTANCE.getCaption();
                    TextKt.m3225Text4IGK_g("删除", (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption6.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption6.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption6.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption6.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? caption6.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption6.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption6.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption6.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption6.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption6.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption6.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption6.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption6.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption6.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption6.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption6.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption6.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption6.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption6.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption6.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption6.platformStyle : null, (16777183 & 1048576) != 0 ? caption6.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption6.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption6.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption6.paragraphStyle.getTextMotion() : null), $composer6, 390, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    $composer6.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                }
                $composer2.endReplaceGroup();
                Modifier modifierMatchParentSize2 = $this$SessionRow_u24lambda_u24127.matchParentSize(Modifier.INSTANCE);
                $composer3 = $composer2;
                $composer3.startReplaceGroup(-542071795);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDrawer.kt#9igjgp");
                invalid$iv3 = $composer3.changedInstance(offset);
                it$iv2 = $composer3.rememberedValue();
                if (invalid$iv3) {
                    Object value$iv111 = new Function1() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OmegaDrawerKt.SessionRow$lambda$126$lambda$113$lambda$112(offset, (Density) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv111);
                    it$iv2 = value$iv111;
                } else {
                    Object value$iv112 = new Function1() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OmegaDrawerKt.SessionRow$lambda$126$lambda$113$lambda$112(offset, (Density) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv112);
                    it$iv2 = value$iv112;
                }
                $composer3.endReplaceGroup();
                Modifier modifierClip4 = ClipKt.clip(PaddingKt.m836paddingVpY3zN4(OffsetKt.offset(modifierMatchParentSize2, (Function1) it$iv2), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(2)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(12)));
                if (isSelected) {
                    long jM9377getAccent0d7_KjU2 = s.m9377getAccent0d7_KjU();
                    jM5238getTransparent0d7_KjU = Color.m5201copywmQWz5c(jM9377getAccent0d7_KjU2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9377getAccent0d7_KjU2) : 0.18f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9377getAccent0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9377getAccent0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9377getAccent0d7_KjU2) : 0.0f);
                } else if (current) {
                    if (s.getDark()) {
                        jM5201copywmQWz5c = s.m9390getSurface20d7_KjU();
                    } else {
                        long jM5229getBlack0d7_KjU2 = Color.INSTANCE.m5229getBlack0d7_KjU();
                        jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU2) : 0.06f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU2) : 0.0f);
                    }
                    jM5238getTransparent0d7_KjU = jM5201copywmQWz5c;
                } else {
                    if (((Number) offset.getValue()).floatValue() == 0.0f) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        if (s.getDark()) {
                            jM9389getSurface0d7_KjU = ColorKt.Color(4279308564L);
                        } else {
                            jM9389getSurface0d7_KjU = s.m9389getSurface0d7_KjU();
                        }
                        jM5238getTransparent0d7_KjU = jM9389getSurface0d7_KjU;
                    } else {
                        jM5238getTransparent0d7_KjU = Color.INSTANCE.m5238getTransparent0d7_KjU();
                    }
                }
                Modifier modifierM260backgroundbw27NRU$default8 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip4, jM5238getTransparent0d7_KjU, null, 2, null);
                Orientation orientation2 = Orientation.Horizontal;
                boolean z13 = !selecting;
                $composer3.startReplaceGroup(-542049358);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDrawer.kt#9igjgp");
                boolean zChangedInstance3 = $composer6.changedInstance(offset) | $composer6.changed(revealPx);
                if (($dirty3 & 112) == 32) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                invalid$iv4 = zChangedInstance3 | z7;
                it$iv3 = $composer3.rememberedValue();
                if (!invalid$iv4) {
                }
                Object value$iv113 = (Function3) new OmegaDrawerKt$SessionRow$3$3$1(offset, revealPx, function9, null);
                $composer3.updateRememberedValue(value$iv113);
                it$iv3 = value$iv113;
                $composer3.endReplaceGroup();
                Modifier modifierDraggable2 = DraggableKt.draggable(modifierM260backgroundbw27NRU$default8, drag, orientation2, (188 & 4) != 0 ? true : z13, (188 & 8) != 0 ? null : null, (188 & 16) != 0 ? false : false, (188 & 32) != 0 ? DraggableKt.NoOpOnDragStarted : null, (188 & 64) != 0 ? DraggableKt.NoOpOnDragStopped : (Function3) it$iv3, (188 & 128) != 0 ? false : false);
                $composer3.startReplaceGroup(-542038807);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDrawer.kt#9igjgp");
                it$iv4 = $composer3.rememberedValue();
                if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv114 = InteractionSourceKt.MutableInteractionSource();
                    $composer3.updateRememberedValue(value$iv114);
                    it$iv4 = value$iv114;
                }
                MutableInteractionSource mutableInteractionSource2 = (MutableInteractionSource) it$iv4;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-542032779);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDrawer.kt#9igjgp");
                if (($dirty2 & 3670016) == 1048576) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                invalid$iv5 = z8 | $composer6.changedInstance(haptics);
                it$iv5 = $composer3.rememberedValue();
                if (invalid$iv5) {
                }
                menu$delegate = menu$delegate2;
                Object value$iv115 = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaDrawerKt.SessionRow$lambda$126$lambda$117$lambda$116(selecting, haptics, menu$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv115);
                it$iv5 = value$iv115;
                Function0 function17 = (Function0) it$iv5;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-542035904);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDrawer.kt#9igjgp");
                boolean zChangedInstance4 = $composer6.changedInstance(offset);
                if (($dirty3 & 112) == 32) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z14 = zChangedInstance4 | z9;
                if (($dirty3 & 896) == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                invalid$iv6 = z14 | z10;
                it$iv6 = $composer3.rememberedValue();
                if (!invalid$iv6) {
                }
                Object value$iv116 = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaDrawerKt.SessionRow$lambda$126$lambda$119$lambda$118(offset, function9, function0);
                    }
                };
                $composer3.updateRememberedValue(value$iv116);
                it$iv6 = value$iv116;
                $composer3.endReplaceGroup();
                Modifier modifier$iv16 = PaddingKt.m837paddingVpY3zN4$default(ClickableKt.m304combinedClickableauXiCPI(modifierDraggable2, mutableInteractionSource2, null, (444 & 4) != 0, (444 & 8) != 0 ? null : null, (444 & 16) != 0 ? null : null, (444 & 32) != 0 ? null : null, (444 & 64) != 0 ? null : function17, (444 & 128) != 0 ? null : null, (444 & 256) != 0, (Function0) it$iv6), Dp.m7946constructorimpl(12), 0.0f, 2, null);
                Alignment.Vertical verticalAlignment$iv7 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv7 = Arrangement.INSTANCE.getStart();
                measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv7, verticalAlignment$iv7, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv18 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                modifier$iv$iv = modifier$iv16;
                Modifier materialized$iv$iv18 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
                constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv18 = (($changed$iv$iv18 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function12 = constructor5;
                    $composer3.createNode(function12);
                } else {
                    function12 = constructor5;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer3);
                $composer4 = $composer6;
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash18 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                    measurePolicy$iv4 = measurePolicy$iv3;
                    localMap$iv$iv4 = localMap$iv$iv3;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv18, ComposeUiNode.INSTANCE.getSetModifier());
                    int i115 = ($changed$iv$iv$iv18 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i116 = ((384 >> 6) & 112) | 6;
                    RowScope $this$SessionRow_u24lambda_u24126_u24lambda_u24125 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, -2011803047, "C732@44056L862:OmegaDrawer.kt#ekthvz");
                    $composer3.startReplaceGroup(-1588918777);
                    ComposerKt.sourceInformation($composer3, "723@43278L329,727@43624L29");
                    if (selecting) {
                        Modifier modifierClip5 = ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), RoundedCornerShapeKt.getCircleShape());
                        companion = Modifier.INSTANCE;
                        if (isSelected) {
                            modifierM272borderxT4_qwU = BackgroundKt.m260backgroundbw27NRU$default(companion, s.m9377getAccent0d7_KjU(), null, 2, null);
                        } else {
                            modifierM272borderxT4_qwU = BorderKt.m272borderxT4_qwU(companion, Dp.m7946constructorimpl((float) 1.4d), s.m9385getInk20d7_KjU(), RoundedCornerShapeKt.getCircleShape());
                        }
                        Modifier modifier$iv17 = modifierClip5.then(modifierM272borderxT4_qwU);
                        Alignment contentAlignment$iv10 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv111 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv10, false);
                        int $changed$iv$iv19 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv110 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv19 = ComposedModifierKt.materializeModifier($composer3, modifier$iv17);
                        constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv19 = (($changed$iv$iv19 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function15 = constructor8;
                            $composer3.createNode(function15);
                        } else {
                            function15 = constructor8;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv8 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash19 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv8.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv8));
                        $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv8), setCompositeKeyHash19);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv19, ComposeUiNode.INSTANCE.getSetModifier());
                        int i117 = ($changed$iv$iv$iv19 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.INSTANCE;
                        int i118 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1575572848, "C:OmegaDrawer.kt#ekthvz");
                        $composer3.startReplaceGroup(1750290387);
                        ComposerKt.sourceInformation($composer3, "726@43538L67");
                        if (isSelected) {
                            OmegaIconsKt.m9205OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getCheck(), null, null, Dp.m7946constructorimpl(14), s.m9388getOnAccent0d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
                        }
                        $composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer3, 6);
                    } else {
                        modifier$iv$iv = modifier$iv$iv;
                    }
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-1588905147);
                    ComposerKt.sourceInformation($composer3, "729@43718L62,729@43782L28");
                    if (se.getPinnedAt() != null) {
                        measurePolicy$iv5 = measurePolicy$iv2;
                        if (!indent) {
                            OmegaIconsKt.m9205OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getPin(), "已置顶", null, Dp.m7946constructorimpl(15), s.m9385getInk20d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                        }
                    } else {
                        measurePolicy$iv5 = measurePolicy$iv2;
                    }
                    $composer3.endReplaceGroup();
                    if (face) {
                        $composer3.startReplaceGroup(-2011267120);
                        ComposerKt.sourceInformation($composer3, "730@43837L46,730@43885L29");
                        int $i$f$getDp3 = $dirty2 >> 9;
                        OmegaOpenBotKt.m9266OmegaThreadFaceuFdPcIQ(se.getId(), Dp.m7946constructorimpl(40), unread, $composer3, 48 | ($i$f$getDp3 & 896), 0);
                        $composer5 = $composer3;
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer5, 6);
                        $composer5.endReplaceGroup();
                    } else {
                        $composer5 = $composer3;
                        if (unread) {
                            $composer5.startReplaceGroup(-2011156512);
                            ComposerKt.sourceInformation($composer5, "731@43948L63,731@44013L28");
                            BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(7)), RoundedCornerShapeKt.getCircleShape()), s.m9377getAccent0d7_KjU(), null, 2, null), $composer5, 0);
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer5, 6);
                        } else {
                            $composer5.startReplaceGroup(-2011063295);
                        }
                        $composer5.endReplaceGroup();
                    }
                    Modifier modifier$iv18 = RowScope.weight$default($this$SessionRow_u24lambda_u24126_u24lambda_u24125, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart($composer5, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv112 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer5, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv110 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
                    CompositionLocalMap localMap$iv$iv111 = $composer5.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv110 = ComposedModifierKt.materializeModifier($composer5, modifier$iv18);
                    constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv110 = (($changed$iv$iv110 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer5.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer5.startReusableNode();
                    if ($composer5.getInserting()) {
                        function13 = constructor6;
                        $composer5.createNode(function13);
                    } else {
                        function13 = constructor6;
                        $composer5.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv6 = Updater.m4522constructorimpl($composer5);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv6.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                    $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash110);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv110, ComposeUiNode.INSTANCE.getSetModifier());
                    int i119 = ($changed$iv$iv$iv110 >> 6) & 14;
                    $composer$iv = $composer5;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                    int i1110 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1574975199, "C733@44102L664:OmegaDrawer.kt#ekthvz");
                    Alignment.Vertical verticalAlignment$iv8 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier$iv$iv4 = Modifier.INSTANCE;
                    Arrangement.Horizontal horizontalArrangement$iv8 = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv113 = RowKt.rowMeasurePolicy(horizontalArrangement$iv8, verticalAlignment$iv8, $composer$iv, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv111 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                    CompositionLocalMap localMap$iv$iv112 = $composer$iv.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv111 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv$iv4);
                    constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv111 = (($changed$iv$iv111 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer$iv.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv.startReusableNode();
                    if ($composer$iv.getInserting()) {
                        function14 = constructor7;
                        $composer$iv.createNode(function14);
                    } else {
                        function14 = constructor7;
                        $composer$iv.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv7 = Updater.m4522constructorimpl($composer$iv);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv7.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
                    $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), setCompositeKeyHash111);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv111, ComposeUiNode.INSTANCE.getSetModifier());
                    int i1111 = ($changed$iv$iv$iv111 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i1112 = ((384 >> 6) & 112) | 6;
                    RowScope $this$SessionRow_u24lambda_u24126_u24lambda_u24123_u24lambda_u24122_u24lambda_u24123 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1017162216, "C734@44176L328:OmegaDrawer.kt#ekthvz");
                    TextStyle body3 = OmegaType.INSTANCE.getBody();
                    long arg0$iv3 = OmegaType.INSTANCE.getBody().m7411getFontSizeXSAIIZE();
                    TextUnitKt.m8153checkArithmeticR2X_6o(arg0$iv3);
                    long jPack3 = TextUnitKt.pack(TextUnit.m8138getRawTypeimpl(arg0$iv3), TextUnit.m8140getValueimpl(arg0$iv3) * 1.04f);
                    if (indent) {
                        fontWeight = FontWeight.INSTANCE.getSemiBold();
                    } else {
                        fontWeight = OmegaType.INSTANCE.getBody().getFontWeight();
                    }
                    TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$SessionRow_u24lambda_u24126_u24lambda_u24123_u24lambda_u24122_u24lambda_u24123, Modifier.INSTANCE, 1.0f, false, 2, null), s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, body3.m7406copyp1EtxEg((16777183 & 1) != 0 ? body3.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? body3.spanStyle.getFontSize() : jPack3, (16777183 & 4) != 0 ? body3.spanStyle.getFontWeight() : fontWeight, (16777183 & 8) != 0 ? body3.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body3.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body3.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body3.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body3.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body3.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body3.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body3.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body3.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body3.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body3.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body3.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body3.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body3.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body3.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body3.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body3.platformStyle : null, (16777183 & 1048576) != 0 ? body3.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body3.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body3.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body3.paragraphStyle.getTextMotion() : null), $composer$iv, ($dirty2 >> 3) & 14, 3120, 55288);
                    $composer$iv.startReplaceGroup(-1352650818);
                    ComposerKt.sourceInformation($composer$iv, "739@44579L28,740@44632L94");
                    if (indent) {
                    }
                    $composer$iv.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer$iv.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer$iv.startReplaceGroup(1750330777);
                    ComposerKt.sourceInformation($composer$iv, "743@44802L102");
                    if (line2 != null) {
                        TextKt.m3225Text4IGK_g(line2, (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer$iv, 0, 3120, 55290);
                    }
                    $composer$iv.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer5.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    boolean zSessionRow$lambda$98 = SessionRow$lambda$96(menu$delegate);
                    $composer3.startReplaceGroup(-541970670);
                    ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDrawer.kt#9igjgp");
                    it$iv7 = $composer3.rememberedValue();
                    if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv117 = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OmegaDrawerKt.SessionRow$lambda$126$lambda$125$lambda$124(menu$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv117);
                        it$iv7 = value$iv117;
                    }
                    $composer3.endReplaceGroup();
                    AndroidMenu_androidKt.m2296DropdownMenuIlH_yew(zSessionRow$lambda$98, (Function0) it$iv7, TestTagKt.testTag(Modifier.INSTANCE, "omega_session_menu"), 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1068165346, true, new OmegaDrawerKt$SessionRow$3$9(archivedView, function2, function3, function4, function6, function5, se, menu$delegate, s), $composer3, 54), $composer3, 432, 48, 2040);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    measurePolicy$iv4 = measurePolicy$iv3;
                    localMap$iv$iv4 = localMap$iv$iv3;
                }
                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash18);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv18, ComposeUiNode.INSTANCE.getSetModifier());
                int i1113 = ($changed$iv$iv$iv18 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i1114 = ((384 >> 6) & 112) | 6;
                RowScope $this$SessionRow_u24lambda_u24126_u24lambda_u24126 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -2011803047, "C732@44056L862:OmegaDrawer.kt#ekthvz");
                $composer3.startReplaceGroup(-1588918777);
                ComposerKt.sourceInformation($composer3, "723@43278L329,727@43624L29");
                if (selecting) {
                    Modifier modifierClip6 = ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), RoundedCornerShapeKt.getCircleShape());
                    companion = Modifier.INSTANCE;
                    if (isSelected) {
                        modifierM272borderxT4_qwU = BackgroundKt.m260backgroundbw27NRU$default(companion, s.m9377getAccent0d7_KjU(), null, 2, null);
                    } else {
                        modifierM272borderxT4_qwU = BorderKt.m272borderxT4_qwU(companion, Dp.m7946constructorimpl((float) 1.4d), s.m9385getInk20d7_KjU(), RoundedCornerShapeKt.getCircleShape());
                    }
                    Modifier modifier$iv19 = modifierClip6.then(modifierM272borderxT4_qwU);
                    Alignment contentAlignment$iv11 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv114 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv11, false);
                    int $changed$iv$iv112 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv113 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv112 = ComposedModifierKt.materializeModifier($composer3, modifier$iv19);
                    constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv112 = (($changed$iv$iv112 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function15 = constructor8;
                        $composer3.createNode(function15);
                    } else {
                        function15 = constructor8;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv8 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv8.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv8));
                    $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv8), setCompositeKeyHash112);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv112, ComposeUiNode.INSTANCE.getSetModifier());
                    int i1115 = ($changed$iv$iv$iv112 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.INSTANCE;
                    int i1116 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1575572848, "C:OmegaDrawer.kt#ekthvz");
                    $composer3.startReplaceGroup(1750290387);
                    ComposerKt.sourceInformation($composer3, "726@43538L67");
                    if (isSelected) {
                        OmegaIconsKt.m9205OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getCheck(), null, null, Dp.m7946constructorimpl(14), s.m9388getOnAccent0d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer3, 6);
                } else {
                    modifier$iv$iv = modifier$iv$iv;
                }
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1588905147);
                ComposerKt.sourceInformation($composer3, "729@43718L62,729@43782L28");
                if (se.getPinnedAt() != null) {
                    measurePolicy$iv5 = measurePolicy$iv2;
                    if (!indent) {
                        OmegaIconsKt.m9205OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getPin(), "已置顶", null, Dp.m7946constructorimpl(15), s.m9385getInk20d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                    }
                } else {
                    measurePolicy$iv5 = measurePolicy$iv2;
                }
                $composer3.endReplaceGroup();
                if (face) {
                    $composer3.startReplaceGroup(-2011267120);
                    ComposerKt.sourceInformation($composer3, "730@43837L46,730@43885L29");
                    int $i$f$getDp4 = $dirty2 >> 9;
                    OmegaOpenBotKt.m9266OmegaThreadFaceuFdPcIQ(se.getId(), Dp.m7946constructorimpl(40), unread, $composer3, 48 | ($i$f$getDp4 & 896), 0);
                    $composer5 = $composer3;
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer5, 6);
                    $composer5.endReplaceGroup();
                } else {
                    $composer5 = $composer3;
                    if (unread) {
                        $composer5.startReplaceGroup(-2011156512);
                        ComposerKt.sourceInformation($composer5, "731@43948L63,731@44013L28");
                        BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(7)), RoundedCornerShapeKt.getCircleShape()), s.m9377getAccent0d7_KjU(), null, 2, null), $composer5, 0);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer5, 6);
                    } else {
                        $composer5.startReplaceGroup(-2011063295);
                    }
                    $composer5.endReplaceGroup();
                }
                Modifier modifier$iv110 = RowScope.weight$default($this$SessionRow_u24lambda_u24126_u24lambda_u24126, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer5, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv4 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv115 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer5, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv113 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
                CompositionLocalMap localMap$iv$iv114 = $composer5.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv113 = ComposedModifierKt.materializeModifier($composer5, modifier$iv110);
                constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv113 = (($changed$iv$iv113 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer5.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer5.startReusableNode();
                if ($composer5.getInserting()) {
                    function13 = constructor6;
                    $composer5.createNode(function13);
                } else {
                    function13 = constructor6;
                    $composer5.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv6 = Updater.m4522constructorimpl($composer5);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv6.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash113);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv113, ComposeUiNode.INSTANCE.getSetModifier());
                int i1117 = ($changed$iv$iv$iv113 >> 6) & 14;
                $composer$iv = $composer5;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                int i1118 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1574975199, "C733@44102L664:OmegaDrawer.kt#ekthvz");
                Alignment.Vertical verticalAlignment$iv9 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv$iv5 = Modifier.INSTANCE;
                Arrangement.Horizontal horizontalArrangement$iv9 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv116 = RowKt.rowMeasurePolicy(horizontalArrangement$iv9, verticalAlignment$iv9, $composer$iv, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv114 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                CompositionLocalMap localMap$iv$iv115 = $composer$iv.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv114 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv$iv5);
                constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv114 = (($changed$iv$iv114 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv.startReusableNode();
                if ($composer$iv.getInserting()) {
                    function14 = constructor7;
                    $composer$iv.createNode(function14);
                } else {
                    function14 = constructor7;
                    $composer$iv.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv7 = Updater.m4522constructorimpl($composer$iv);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash114 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv7.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
                $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), setCompositeKeyHash114);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv114, ComposeUiNode.INSTANCE.getSetModifier());
                int i1119 = ($changed$iv$iv$iv114 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i11110 = ((384 >> 6) & 112) | 6;
                RowScope $this$SessionRow_u24lambda_u24126_u24lambda_u24123_u24lambda_u24122_u24lambda_u24124 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1017162216, "C734@44176L328:OmegaDrawer.kt#ekthvz");
                TextStyle body4 = OmegaType.INSTANCE.getBody();
                long arg0$iv4 = OmegaType.INSTANCE.getBody().m7411getFontSizeXSAIIZE();
                TextUnitKt.m8153checkArithmeticR2X_6o(arg0$iv4);
                long jPack4 = TextUnitKt.pack(TextUnit.m8138getRawTypeimpl(arg0$iv4), TextUnit.m8140getValueimpl(arg0$iv4) * 1.04f);
                if (indent) {
                    fontWeight = FontWeight.INSTANCE.getSemiBold();
                } else {
                    fontWeight = OmegaType.INSTANCE.getBody().getFontWeight();
                }
                TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$SessionRow_u24lambda_u24126_u24lambda_u24123_u24lambda_u24122_u24lambda_u24124, Modifier.INSTANCE, 1.0f, false, 2, null), s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, body4.m7406copyp1EtxEg((16777183 & 1) != 0 ? body4.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? body4.spanStyle.getFontSize() : jPack4, (16777183 & 4) != 0 ? body4.spanStyle.getFontWeight() : fontWeight, (16777183 & 8) != 0 ? body4.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body4.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body4.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body4.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body4.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body4.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body4.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body4.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body4.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body4.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body4.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body4.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body4.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body4.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body4.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body4.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body4.platformStyle : null, (16777183 & 1048576) != 0 ? body4.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body4.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body4.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body4.paragraphStyle.getTextMotion() : null), $composer$iv, ($dirty2 >> 3) & 14, 3120, 55288);
                $composer$iv.startReplaceGroup(-1352650818);
                ComposerKt.sourceInformation($composer$iv, "739@44579L28,740@44632L94");
                if (indent) {
                }
                $composer$iv.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer$iv.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer$iv.startReplaceGroup(1750330777);
                ComposerKt.sourceInformation($composer$iv, "743@44802L102");
                if (line2 != null) {
                    TextKt.m3225Text4IGK_g(line2, (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer$iv, 0, 3120, 55290);
                }
                $composer$iv.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer5.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                boolean zSessionRow$lambda$99 = SessionRow$lambda$96(menu$delegate);
                $composer3.startReplaceGroup(-541970670);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDrawer.kt#9igjgp");
                it$iv7 = $composer3.rememberedValue();
                if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv118 = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaDrawerKt.SessionRow$lambda$126$lambda$125$lambda$124(menu$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv118);
                    it$iv7 = value$iv118;
                }
                $composer3.endReplaceGroup();
                AndroidMenu_androidKt.m2296DropdownMenuIlH_yew(zSessionRow$lambda$99, (Function0) it$iv7, TestTagKt.testTag(Modifier.INSTANCE, "omega_session_menu"), 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1068165346, true, new OmegaDrawerKt$SessionRow$3$9(archivedView, function2, function3, function4, function6, function5, se, menu$delegate, s), $composer3, 54), $composer3, 432, 48, 2040);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer6);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                $this$dp$iv = 64;
            }
            fM7946constructorimpl = Dp.m7946constructorimpl($this$dp$iv);
            Modifier modifier$iv20 = SizeKt.m873height3ABfNKs(modifierM839paddingqDBjuR0$default, fM7946constructorimpl);
            ComposerKt.sourceInformationMarkerStart($composer6, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv12 = Alignment.INSTANCE.getTopStart();
            measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv12, false);
            int $changed$iv$iv20 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
            localMap$iv$iv = $composer6.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv20 = ComposedModifierKt.materializeModifier($composer6, modifier$iv20);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv20 = (($changed$iv$iv20 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer6.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer6.startReusableNode();
            if ($composer6.getInserting()) {
                function7 = constructor;
                $composer6.createNode(function7);
            } else {
                function7 = constructor;
                $composer6.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer6);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash20 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                localMap$iv$iv2 = localMap$iv$iv;
                measurePolicy$iv2 = measurePolicy$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv20, ComposeUiNode.INSTANCE.getSetModifier());
                int i214 = ($changed$iv$iv$iv20 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer6, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i215 = ((0 >> 6) & 112) | 6;
                $this$SessionRow_u24lambda_u24126 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer6, 374670421, "C696@41825L43,708@42520L240,715@42856L39,717@43044L51,716@42946L62,695@41774L3154,746@44986L16,746@45055L917,746@44937L1035:OmegaDrawer.kt#ekthvz");
                $composer6.startReplaceGroup(-542107393);
                ComposerKt.sourceInformation($composer6, "682@40712L1053");
                if (((Number) offset.getValue()).floatValue() == 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    Modifier modifier$iv111 = PaddingKt.m839paddingqDBjuR0$default($this$SessionRow_u24lambda_u24126.matchParentSize(Modifier.INSTANCE), 0.0f, 0.0f, Dp.m7946constructorimpl(8), 0.0f, 11, null);
                    Arrangement.Horizontal horizontalArrangement$iv10 = Arrangement.INSTANCE.getEnd();
                    Alignment.Vertical verticalAlignment$iv10 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer6, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv117 = RowKt.rowMeasurePolicy(horizontalArrangement$iv10, verticalAlignment$iv10, $composer6, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv115 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                    CompositionLocalMap localMap$iv$iv116 = $composer6.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv115 = ComposedModifierKt.materializeModifier($composer6, modifier$iv111);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv115 = (($changed$iv$iv115 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer6.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer6.startReusableNode();
                    if ($composer6.getInserting()) {
                        function8 = constructor2;
                        $composer6.createNode(function8);
                    } else {
                        function8 = constructor2;
                        $composer6.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer6);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash115 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash115);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv115, ComposeUiNode.INSTANCE.getSetModifier());
                    int i216 = ($changed$iv$iv$iv115 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer6, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                    int i217 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer6, -2014186358, "C685@41044L36,683@40867L438,688@41318L28,691@41524L35,689@41359L396:OmegaDrawer.kt#ekthvz");
                    Modifier modifierM260backgroundbw27NRU$default9 = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxHeight$default(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(70)), 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(4), 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(12))), ColorKt.Color(4285229939L), null, 2, null);
                    $composer6.startReplaceGroup(-1588989595);
                    ComposerKt.sourceInformation($composer6, "CC(remember):OmegaDrawer.kt#9igjgp");
                    if (($dirty3 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((458752 & $dirty3) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    invalid$iv = z2 | z3;
                    Object it$iv15 = $composer6.rememberedValue();
                    if (invalid$iv) {
                    }
                    function9 = function1;
                    value$iv = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaDrawerKt.SessionRow$lambda$126$lambda$111$lambda$106$lambda$105(function9, function4);
                        }
                    };
                    $composer6.updateRememberedValue(value$iv);
                    $composer6.endReplaceGroup();
                    Modifier modifier$iv112 = TestTagKt.testTag(OmegaMotionKt.pressable$default(modifierM260backgroundbw27NRU$default9, false, false, (Function0) value$iv, 3, null), "omega_swipe_archive");
                    Alignment contentAlignment$iv13 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer6, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv118 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv13, false);
                    int $changed$iv$iv116 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                    CompositionLocalMap localMap$iv$iv117 = $composer6.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv116 = ComposedModifierKt.materializeModifier($composer6, modifier$iv112);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv116 = (($changed$iv$iv116 << 6) & 896) | 6;
                    $this$SessionRow_u24lambda_u24127 = $this$SessionRow_u24lambda_u24126;
                    ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer6.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer6.startReusableNode();
                    if ($composer6.getInserting()) {
                        function10 = constructor3;
                        $composer6.createNode(function10);
                    } else {
                        function10 = constructor3;
                        $composer6.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer6);
                    $composer2 = $composer6;
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash116 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash116);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv116, ComposeUiNode.INSTANCE.getSetModifier());
                    int i218 = ($changed$iv$iv$iv116 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer6, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance11 = BoxScopeInstance.INSTANCE;
                    int i219 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer6, -1577892950, "C687@41182L121:OmegaDrawer.kt#ekthvz");
                    if (archivedView) {
                        str = "恢复";
                    } else {
                        str = "归档";
                    }
                    TextStyle caption7 = OmegaType.INSTANCE.getCaption();
                    TextKt.m3225Text4IGK_g(str, (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption7.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption7.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption7.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption7.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? caption7.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption7.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption7.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption7.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption7.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption7.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption7.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption7.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption7.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption7.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption7.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption7.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption7.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption7.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption7.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption7.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption7.platformStyle : null, (16777183 & 1048576) != 0 ? caption7.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption7.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption7.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption7.paragraphStyle.getTextMotion() : null), $composer6, 384, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    $composer6.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer6, 6);
                    Modifier modifierM260backgroundbw27NRU$default10 = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxHeight$default(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(70)), 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(4), 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(12))), s.m9379getBad0d7_KjU(), null, 2, null);
                    $composer6.startReplaceGroup(-1588974236);
                    ComposerKt.sourceInformation($composer6, "CC(remember):OmegaDrawer.kt#9igjgp");
                    if (($dirty3 & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if ((3670016 & $dirty3) == 1048576) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    invalid$iv2 = z4 | z5;
                    it$iv = $composer6.rememberedValue();
                    if (invalid$iv2) {
                        Object value$iv119 = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OmegaDrawerKt.SessionRow$lambda$126$lambda$111$lambda$109$lambda$108(function9, function5);
                            }
                        };
                        $composer6.updateRememberedValue(value$iv119);
                        it$iv = value$iv119;
                    } else {
                        Object value$iv1110 = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OmegaDrawerKt.SessionRow$lambda$126$lambda$111$lambda$109$lambda$108(function9, function5);
                            }
                        };
                        $composer6.updateRememberedValue(value$iv1110);
                        it$iv = value$iv1110;
                    }
                    $composer6.endReplaceGroup();
                    Modifier modifier$iv113 = TestTagKt.testTag(OmegaMotionKt.pressable$default(modifierM260backgroundbw27NRU$default10, false, false, (Function0) it$iv, 3, null), "omega_swipe_delete");
                    Alignment contentAlignment$iv14 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer6, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv119 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv14, false);
                    int $changed$iv$iv117 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                    CompositionLocalMap localMap$iv$iv118 = $composer6.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv117 = ComposedModifierKt.materializeModifier($composer6, modifier$iv113);
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv117 = (($changed$iv$iv117 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer6.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer6.startReusableNode();
                    if ($composer6.getInserting()) {
                        function11 = constructor4;
                        $composer6.createNode(function11);
                    } else {
                        function11 = constructor4;
                        $composer6.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer6);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash117 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash117);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv117, ComposeUiNode.INSTANCE.getSetModifier());
                    int i2110 = ($changed$iv$iv$iv117 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer6, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance12 = BoxScopeInstance.INSTANCE;
                    int i2111 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer6, -1577419642, "C693@41660L93:OmegaDrawer.kt#ekthvz");
                    TextStyle caption8 = OmegaType.INSTANCE.getCaption();
                    TextKt.m3225Text4IGK_g("删除", (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption8.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption8.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption8.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption8.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? caption8.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption8.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption8.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption8.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption8.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption8.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption8.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption8.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption8.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption8.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption8.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption8.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption8.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption8.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption8.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption8.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption8.platformStyle : null, (16777183 & 1048576) != 0 ? caption8.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption8.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption8.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption8.paragraphStyle.getTextMotion() : null), $composer6, 390, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    $composer6.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                } else {
                    Modifier modifier$iv114 = PaddingKt.m839paddingqDBjuR0$default($this$SessionRow_u24lambda_u24126.matchParentSize(Modifier.INSTANCE), 0.0f, 0.0f, Dp.m7946constructorimpl(8), 0.0f, 11, null);
                    Arrangement.Horizontal horizontalArrangement$iv11 = Arrangement.INSTANCE.getEnd();
                    Alignment.Vertical verticalAlignment$iv11 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer6, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv1110 = RowKt.rowMeasurePolicy(horizontalArrangement$iv11, verticalAlignment$iv11, $composer6, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv118 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                    CompositionLocalMap localMap$iv$iv119 = $composer6.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv118 = ComposedModifierKt.materializeModifier($composer6, modifier$iv114);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv118 = (($changed$iv$iv118 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer6.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer6.startReusableNode();
                    if ($composer6.getInserting()) {
                        function8 = constructor2;
                        $composer6.createNode(function8);
                    } else {
                        function8 = constructor2;
                        $composer6.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer6);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv1110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash118 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash118);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv118, ComposeUiNode.INSTANCE.getSetModifier());
                    int i2112 = ($changed$iv$iv$iv118 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer6, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
                    int i2113 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer6, -2014186358, "C685@41044L36,683@40867L438,688@41318L28,691@41524L35,689@41359L396:OmegaDrawer.kt#ekthvz");
                    Modifier modifierM260backgroundbw27NRU$default11 = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxHeight$default(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(70)), 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(4), 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(12))), ColorKt.Color(4285229939L), null, 2, null);
                    $composer6.startReplaceGroup(-1588989595);
                    ComposerKt.sourceInformation($composer6, "CC(remember):OmegaDrawer.kt#9igjgp");
                    if (($dirty3 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((458752 & $dirty3) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    invalid$iv = z2 | z3;
                    Object it$iv16 = $composer6.rememberedValue();
                    if (invalid$iv) {
                    }
                    function9 = function1;
                    value$iv = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaDrawerKt.SessionRow$lambda$126$lambda$111$lambda$106$lambda$105(function9, function4);
                        }
                    };
                    $composer6.updateRememberedValue(value$iv);
                    $composer6.endReplaceGroup();
                    Modifier modifier$iv115 = TestTagKt.testTag(OmegaMotionKt.pressable$default(modifierM260backgroundbw27NRU$default11, false, false, (Function0) value$iv, 3, null), "omega_swipe_archive");
                    Alignment contentAlignment$iv15 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer6, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv1111 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv15, false);
                    int $changed$iv$iv119 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                    CompositionLocalMap localMap$iv$iv1110 = $composer6.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv119 = ComposedModifierKt.materializeModifier($composer6, modifier$iv115);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv119 = (($changed$iv$iv119 << 6) & 896) | 6;
                    $this$SessionRow_u24lambda_u24127 = $this$SessionRow_u24lambda_u24126;
                    ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer6.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer6.startReusableNode();
                    if ($composer6.getInserting()) {
                        function10 = constructor3;
                        $composer6.createNode(function10);
                    } else {
                        function10 = constructor3;
                        $composer6.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer6);
                    $composer2 = $composer6;
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv1111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv1110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash119 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash119);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv119, ComposeUiNode.INSTANCE.getSetModifier());
                    int i2114 = ($changed$iv$iv$iv119 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer6, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance13 = BoxScopeInstance.INSTANCE;
                    int i2115 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer6, -1577892950, "C687@41182L121:OmegaDrawer.kt#ekthvz");
                    if (archivedView) {
                        str = "恢复";
                    } else {
                        str = "归档";
                    }
                    TextStyle caption9 = OmegaType.INSTANCE.getCaption();
                    TextKt.m3225Text4IGK_g(str, (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption9.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption9.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption9.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption9.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? caption9.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption9.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption9.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption9.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption9.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption9.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption9.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption9.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption9.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption9.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption9.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption9.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption9.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption9.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption9.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption9.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption9.platformStyle : null, (16777183 & 1048576) != 0 ? caption9.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption9.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption9.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption9.paragraphStyle.getTextMotion() : null), $composer6, 384, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    $composer6.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer6, 6);
                    Modifier modifierM260backgroundbw27NRU$default12 = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxHeight$default(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(70)), 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(4), 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(12))), s.m9379getBad0d7_KjU(), null, 2, null);
                    $composer6.startReplaceGroup(-1588974236);
                    ComposerKt.sourceInformation($composer6, "CC(remember):OmegaDrawer.kt#9igjgp");
                    if (($dirty3 & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if ((3670016 & $dirty3) == 1048576) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    invalid$iv2 = z4 | z5;
                    it$iv = $composer6.rememberedValue();
                    if (invalid$iv2) {
                        Object value$iv1111 = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OmegaDrawerKt.SessionRow$lambda$126$lambda$111$lambda$109$lambda$108(function9, function5);
                            }
                        };
                        $composer6.updateRememberedValue(value$iv1111);
                        it$iv = value$iv1111;
                    } else {
                        Object value$iv1112 = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OmegaDrawerKt.SessionRow$lambda$126$lambda$111$lambda$109$lambda$108(function9, function5);
                            }
                        };
                        $composer6.updateRememberedValue(value$iv1112);
                        it$iv = value$iv1112;
                    }
                    $composer6.endReplaceGroup();
                    Modifier modifier$iv116 = TestTagKt.testTag(OmegaMotionKt.pressable$default(modifierM260backgroundbw27NRU$default12, false, false, (Function0) it$iv, 3, null), "omega_swipe_delete");
                    Alignment contentAlignment$iv16 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer6, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv1112 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv16, false);
                    int $changed$iv$iv1110 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                    CompositionLocalMap localMap$iv$iv1111 = $composer6.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1110 = ComposedModifierKt.materializeModifier($composer6, modifier$iv116);
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv1110 = (($changed$iv$iv1110 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer6.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer6.startReusableNode();
                    if ($composer6.getInserting()) {
                        function11 = constructor4;
                        $composer6.createNode(function11);
                    } else {
                        function11 = constructor4;
                        $composer6.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer6);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv1112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv1111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash1110);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv1110, ComposeUiNode.INSTANCE.getSetModifier());
                    int i2116 = ($changed$iv$iv$iv1110 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer6, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance14 = BoxScopeInstance.INSTANCE;
                    int i2117 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer6, -1577419642, "C693@41660L93:OmegaDrawer.kt#ekthvz");
                    TextStyle caption10 = OmegaType.INSTANCE.getCaption();
                    TextKt.m3225Text4IGK_g("删除", (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption10.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption10.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption10.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption10.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? caption10.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption10.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption10.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption10.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption10.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption10.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption10.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption10.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption10.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption10.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption10.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption10.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption10.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption10.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption10.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption10.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption10.platformStyle : null, (16777183 & 1048576) != 0 ? caption10.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption10.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption10.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption10.paragraphStyle.getTextMotion() : null), $composer6, 390, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    $composer6.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                }
                $composer2.endReplaceGroup();
                Modifier modifierMatchParentSize3 = $this$SessionRow_u24lambda_u24127.matchParentSize(Modifier.INSTANCE);
                $composer3 = $composer2;
                $composer3.startReplaceGroup(-542071795);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDrawer.kt#9igjgp");
                invalid$iv3 = $composer3.changedInstance(offset);
                it$iv2 = $composer3.rememberedValue();
                if (invalid$iv3) {
                    Object value$iv1113 = new Function1() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OmegaDrawerKt.SessionRow$lambda$126$lambda$113$lambda$112(offset, (Density) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv1113);
                    it$iv2 = value$iv1113;
                } else {
                    Object value$iv1114 = new Function1() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OmegaDrawerKt.SessionRow$lambda$126$lambda$113$lambda$112(offset, (Density) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv1114);
                    it$iv2 = value$iv1114;
                }
                $composer3.endReplaceGroup();
                Modifier modifierClip7 = ClipKt.clip(PaddingKt.m836paddingVpY3zN4(OffsetKt.offset(modifierMatchParentSize3, (Function1) it$iv2), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(2)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(12)));
                if (isSelected) {
                    long jM9377getAccent0d7_KjU3 = s.m9377getAccent0d7_KjU();
                    jM5238getTransparent0d7_KjU = Color.m5201copywmQWz5c(jM9377getAccent0d7_KjU3, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9377getAccent0d7_KjU3) : 0.18f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9377getAccent0d7_KjU3) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9377getAccent0d7_KjU3) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9377getAccent0d7_KjU3) : 0.0f);
                } else if (current) {
                    if (s.getDark()) {
                        jM5201copywmQWz5c = s.m9390getSurface20d7_KjU();
                    } else {
                        long jM5229getBlack0d7_KjU3 = Color.INSTANCE.m5229getBlack0d7_KjU();
                        jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU3, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU3) : 0.06f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU3) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU3) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU3) : 0.0f);
                    }
                    jM5238getTransparent0d7_KjU = jM5201copywmQWz5c;
                } else {
                    if (((Number) offset.getValue()).floatValue() == 0.0f) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        if (s.getDark()) {
                            jM9389getSurface0d7_KjU = ColorKt.Color(4279308564L);
                        } else {
                            jM9389getSurface0d7_KjU = s.m9389getSurface0d7_KjU();
                        }
                        jM5238getTransparent0d7_KjU = jM9389getSurface0d7_KjU;
                    } else {
                        jM5238getTransparent0d7_KjU = Color.INSTANCE.m5238getTransparent0d7_KjU();
                    }
                }
                Modifier modifierM260backgroundbw27NRU$default13 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip7, jM5238getTransparent0d7_KjU, null, 2, null);
                Orientation orientation3 = Orientation.Horizontal;
                boolean z15 = !selecting;
                $composer3.startReplaceGroup(-542049358);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDrawer.kt#9igjgp");
                boolean zChangedInstance5 = $composer6.changedInstance(offset) | $composer6.changed(revealPx);
                if (($dirty3 & 112) == 32) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                invalid$iv4 = zChangedInstance5 | z7;
                it$iv3 = $composer3.rememberedValue();
                if (!invalid$iv4) {
                }
                Object value$iv1115 = (Function3) new OmegaDrawerKt$SessionRow$3$3$1(offset, revealPx, function9, null);
                $composer3.updateRememberedValue(value$iv1115);
                it$iv3 = value$iv1115;
                $composer3.endReplaceGroup();
                Modifier modifierDraggable3 = DraggableKt.draggable(modifierM260backgroundbw27NRU$default13, drag, orientation3, (188 & 4) != 0 ? true : z15, (188 & 8) != 0 ? null : null, (188 & 16) != 0 ? false : false, (188 & 32) != 0 ? DraggableKt.NoOpOnDragStarted : null, (188 & 64) != 0 ? DraggableKt.NoOpOnDragStopped : (Function3) it$iv3, (188 & 128) != 0 ? false : false);
                $composer3.startReplaceGroup(-542038807);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDrawer.kt#9igjgp");
                it$iv4 = $composer3.rememberedValue();
                if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv1116 = InteractionSourceKt.MutableInteractionSource();
                    $composer3.updateRememberedValue(value$iv1116);
                    it$iv4 = value$iv1116;
                }
                MutableInteractionSource mutableInteractionSource3 = (MutableInteractionSource) it$iv4;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-542032779);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDrawer.kt#9igjgp");
                if (($dirty2 & 3670016) == 1048576) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                invalid$iv5 = z8 | $composer6.changedInstance(haptics);
                it$iv5 = $composer3.rememberedValue();
                if (invalid$iv5) {
                }
                menu$delegate = menu$delegate2;
                Object value$iv1117 = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaDrawerKt.SessionRow$lambda$126$lambda$117$lambda$116(selecting, haptics, menu$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv1117);
                it$iv5 = value$iv1117;
                Function0 function18 = (Function0) it$iv5;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-542035904);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDrawer.kt#9igjgp");
                boolean zChangedInstance6 = $composer6.changedInstance(offset);
                if (($dirty3 & 112) == 32) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z16 = zChangedInstance6 | z9;
                if (($dirty3 & 896) == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                invalid$iv6 = z16 | z10;
                it$iv6 = $composer3.rememberedValue();
                if (!invalid$iv6) {
                }
                Object value$iv1118 = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaDrawerKt.SessionRow$lambda$126$lambda$119$lambda$118(offset, function9, function0);
                    }
                };
                $composer3.updateRememberedValue(value$iv1118);
                it$iv6 = value$iv1118;
                $composer3.endReplaceGroup();
                Modifier modifier$iv117 = PaddingKt.m837paddingVpY3zN4$default(ClickableKt.m304combinedClickableauXiCPI(modifierDraggable3, mutableInteractionSource3, null, (444 & 4) != 0, (444 & 8) != 0 ? null : null, (444 & 16) != 0 ? null : null, (444 & 32) != 0 ? null : null, (444 & 64) != 0 ? null : function18, (444 & 128) != 0 ? null : null, (444 & 256) != 0, (Function0) it$iv6), Dp.m7946constructorimpl(12), 0.0f, 2, null);
                Alignment.Vertical verticalAlignment$iv12 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv12 = Arrangement.INSTANCE.getStart();
                measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv12, verticalAlignment$iv12, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv120 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                modifier$iv$iv = modifier$iv117;
                Modifier materialized$iv$iv120 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
                constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv120 = (($changed$iv$iv120 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function12 = constructor5;
                    $composer3.createNode(function12);
                } else {
                    function12 = constructor5;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer3);
                $composer4 = $composer6;
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash120 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                    measurePolicy$iv4 = measurePolicy$iv3;
                    localMap$iv$iv4 = localMap$iv$iv3;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv120, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11111 = ($changed$iv$iv$iv120 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i11112 = ((384 >> 6) & 112) | 6;
                    RowScope $this$SessionRow_u24lambda_u24126_u24lambda_u24127 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, -2011803047, "C732@44056L862:OmegaDrawer.kt#ekthvz");
                    $composer3.startReplaceGroup(-1588918777);
                    ComposerKt.sourceInformation($composer3, "723@43278L329,727@43624L29");
                    if (selecting) {
                        Modifier modifierClip8 = ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), RoundedCornerShapeKt.getCircleShape());
                        companion = Modifier.INSTANCE;
                        if (isSelected) {
                            modifierM272borderxT4_qwU = BackgroundKt.m260backgroundbw27NRU$default(companion, s.m9377getAccent0d7_KjU(), null, 2, null);
                        } else {
                            modifierM272borderxT4_qwU = BorderKt.m272borderxT4_qwU(companion, Dp.m7946constructorimpl((float) 1.4d), s.m9385getInk20d7_KjU(), RoundedCornerShapeKt.getCircleShape());
                        }
                        Modifier modifier$iv118 = modifierClip8.then(modifierM272borderxT4_qwU);
                        Alignment contentAlignment$iv17 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv1113 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv17, false);
                        int $changed$iv$iv1111 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv1112 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv1111 = ComposedModifierKt.materializeModifier($composer3, modifier$iv118);
                        constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv1111 = (($changed$iv$iv1111 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function15 = constructor8;
                            $composer3.createNode(function15);
                        } else {
                            function15 = constructor8;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv8 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv1113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv1112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv8.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv8));
                        $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv8), setCompositeKeyHash1111);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv1111, ComposeUiNode.INSTANCE.getSetModifier());
                        int i11113 = ($changed$iv$iv$iv1111 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance15 = BoxScopeInstance.INSTANCE;
                        int i11114 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1575572848, "C:OmegaDrawer.kt#ekthvz");
                        $composer3.startReplaceGroup(1750290387);
                        ComposerKt.sourceInformation($composer3, "726@43538L67");
                        if (isSelected) {
                            OmegaIconsKt.m9205OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getCheck(), null, null, Dp.m7946constructorimpl(14), s.m9388getOnAccent0d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
                        }
                        $composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer3, 6);
                    } else {
                        modifier$iv$iv = modifier$iv$iv;
                    }
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-1588905147);
                    ComposerKt.sourceInformation($composer3, "729@43718L62,729@43782L28");
                    if (se.getPinnedAt() != null) {
                        measurePolicy$iv5 = measurePolicy$iv2;
                        if (!indent) {
                            OmegaIconsKt.m9205OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getPin(), "已置顶", null, Dp.m7946constructorimpl(15), s.m9385getInk20d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                        }
                    } else {
                        measurePolicy$iv5 = measurePolicy$iv2;
                    }
                    $composer3.endReplaceGroup();
                    if (face) {
                        $composer3.startReplaceGroup(-2011267120);
                        ComposerKt.sourceInformation($composer3, "730@43837L46,730@43885L29");
                        int $i$f$getDp5 = $dirty2 >> 9;
                        OmegaOpenBotKt.m9266OmegaThreadFaceuFdPcIQ(se.getId(), Dp.m7946constructorimpl(40), unread, $composer3, 48 | ($i$f$getDp5 & 896), 0);
                        $composer5 = $composer3;
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer5, 6);
                        $composer5.endReplaceGroup();
                    } else {
                        $composer5 = $composer3;
                        if (unread) {
                            $composer5.startReplaceGroup(-2011156512);
                            ComposerKt.sourceInformation($composer5, "731@43948L63,731@44013L28");
                            BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(7)), RoundedCornerShapeKt.getCircleShape()), s.m9377getAccent0d7_KjU(), null, 2, null), $composer5, 0);
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer5, 6);
                        } else {
                            $composer5.startReplaceGroup(-2011063295);
                        }
                        $composer5.endReplaceGroup();
                    }
                    Modifier modifier$iv119 = RowScope.weight$default($this$SessionRow_u24lambda_u24126_u24lambda_u24127, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart($composer5, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv5 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv1114 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv5, $composer5, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv1112 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
                    CompositionLocalMap localMap$iv$iv1113 = $composer5.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1112 = ComposedModifierKt.materializeModifier($composer5, modifier$iv119);
                    constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv1112 = (($changed$iv$iv1112 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer5.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer5.startReusableNode();
                    if ($composer5.getInserting()) {
                        function13 = constructor6;
                        $composer5.createNode(function13);
                    } else {
                        function13 = constructor6;
                        $composer5.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv6 = Updater.m4522constructorimpl($composer5);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv1114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv1113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv6.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                    $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash1112);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv1112, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11115 = ($changed$iv$iv$iv1112 >> 6) & 14;
                    $composer$iv = $composer5;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                    int i11116 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1574975199, "C733@44102L664:OmegaDrawer.kt#ekthvz");
                    Alignment.Vertical verticalAlignment$iv13 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier$iv$iv6 = Modifier.INSTANCE;
                    Arrangement.Horizontal horizontalArrangement$iv13 = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv1115 = RowKt.rowMeasurePolicy(horizontalArrangement$iv13, verticalAlignment$iv13, $composer$iv, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv1113 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                    CompositionLocalMap localMap$iv$iv1114 = $composer$iv.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1113 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv$iv6);
                    constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv1113 = (($changed$iv$iv1113 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer$iv.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv.startReusableNode();
                    if ($composer$iv.getInserting()) {
                        function14 = constructor7;
                        $composer$iv.createNode(function14);
                    } else {
                        function14 = constructor7;
                        $composer$iv.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv7 = Updater.m4522constructorimpl($composer$iv);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv1115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv1114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv7.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
                    $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), setCompositeKeyHash1113);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv1113, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11117 = ($changed$iv$iv$iv1113 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i11118 = ((384 >> 6) & 112) | 6;
                    RowScope $this$SessionRow_u24lambda_u24126_u24lambda_u24123_u24lambda_u24122_u24lambda_u24125 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1017162216, "C734@44176L328:OmegaDrawer.kt#ekthvz");
                    TextStyle body5 = OmegaType.INSTANCE.getBody();
                    long arg0$iv5 = OmegaType.INSTANCE.getBody().m7411getFontSizeXSAIIZE();
                    TextUnitKt.m8153checkArithmeticR2X_6o(arg0$iv5);
                    long jPack5 = TextUnitKt.pack(TextUnit.m8138getRawTypeimpl(arg0$iv5), TextUnit.m8140getValueimpl(arg0$iv5) * 1.04f);
                    if (indent) {
                        fontWeight = FontWeight.INSTANCE.getSemiBold();
                    } else {
                        fontWeight = OmegaType.INSTANCE.getBody().getFontWeight();
                    }
                    TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$SessionRow_u24lambda_u24126_u24lambda_u24123_u24lambda_u24122_u24lambda_u24125, Modifier.INSTANCE, 1.0f, false, 2, null), s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, body5.m7406copyp1EtxEg((16777183 & 1) != 0 ? body5.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? body5.spanStyle.getFontSize() : jPack5, (16777183 & 4) != 0 ? body5.spanStyle.getFontWeight() : fontWeight, (16777183 & 8) != 0 ? body5.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body5.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body5.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body5.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body5.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body5.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body5.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body5.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body5.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body5.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body5.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body5.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body5.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body5.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body5.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body5.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body5.platformStyle : null, (16777183 & 1048576) != 0 ? body5.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body5.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body5.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body5.paragraphStyle.getTextMotion() : null), $composer$iv, ($dirty2 >> 3) & 14, 3120, 55288);
                    $composer$iv.startReplaceGroup(-1352650818);
                    ComposerKt.sourceInformation($composer$iv, "739@44579L28,740@44632L94");
                    if (indent) {
                    }
                    $composer$iv.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer$iv.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer$iv.startReplaceGroup(1750330777);
                    ComposerKt.sourceInformation($composer$iv, "743@44802L102");
                    if (line2 != null) {
                        TextKt.m3225Text4IGK_g(line2, (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer$iv, 0, 3120, 55290);
                    }
                    $composer$iv.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer5.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    boolean zSessionRow$lambda$910 = SessionRow$lambda$96(menu$delegate);
                    $composer3.startReplaceGroup(-541970670);
                    ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDrawer.kt#9igjgp");
                    it$iv7 = $composer3.rememberedValue();
                    if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv1119 = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OmegaDrawerKt.SessionRow$lambda$126$lambda$125$lambda$124(menu$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv1119);
                        it$iv7 = value$iv1119;
                    }
                    $composer3.endReplaceGroup();
                    AndroidMenu_androidKt.m2296DropdownMenuIlH_yew(zSessionRow$lambda$910, (Function0) it$iv7, TestTagKt.testTag(Modifier.INSTANCE, "omega_session_menu"), 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1068165346, true, new OmegaDrawerKt$SessionRow$3$9(archivedView, function2, function3, function4, function6, function5, se, menu$delegate, s), $composer3, 54), $composer3, 432, 48, 2040);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    measurePolicy$iv4 = measurePolicy$iv3;
                    localMap$iv$iv4 = localMap$iv$iv3;
                }
                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash120);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv120, ComposeUiNode.INSTANCE.getSetModifier());
                int i11119 = ($changed$iv$iv$iv120 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i111110 = ((384 >> 6) & 112) | 6;
                RowScope $this$SessionRow_u24lambda_u24126_u24lambda_u24128 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -2011803047, "C732@44056L862:OmegaDrawer.kt#ekthvz");
                $composer3.startReplaceGroup(-1588918777);
                ComposerKt.sourceInformation($composer3, "723@43278L329,727@43624L29");
                if (selecting) {
                    Modifier modifierClip9 = ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), RoundedCornerShapeKt.getCircleShape());
                    companion = Modifier.INSTANCE;
                    if (isSelected) {
                        modifierM272borderxT4_qwU = BackgroundKt.m260backgroundbw27NRU$default(companion, s.m9377getAccent0d7_KjU(), null, 2, null);
                    } else {
                        modifierM272borderxT4_qwU = BorderKt.m272borderxT4_qwU(companion, Dp.m7946constructorimpl((float) 1.4d), s.m9385getInk20d7_KjU(), RoundedCornerShapeKt.getCircleShape());
                    }
                    Modifier modifier$iv1110 = modifierClip9.then(modifierM272borderxT4_qwU);
                    Alignment contentAlignment$iv18 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv1116 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv18, false);
                    int $changed$iv$iv1114 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv1115 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1114 = ComposedModifierKt.materializeModifier($composer3, modifier$iv1110);
                    constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv1114 = (($changed$iv$iv1114 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function15 = constructor8;
                        $composer3.createNode(function15);
                    } else {
                        function15 = constructor8;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv8 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv1116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv1115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1114 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv8.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv8));
                    $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv8), setCompositeKeyHash1114);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv1114, ComposeUiNode.INSTANCE.getSetModifier());
                    int i111111 = ($changed$iv$iv$iv1114 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance16 = BoxScopeInstance.INSTANCE;
                    int i111112 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1575572848, "C:OmegaDrawer.kt#ekthvz");
                    $composer3.startReplaceGroup(1750290387);
                    ComposerKt.sourceInformation($composer3, "726@43538L67");
                    if (isSelected) {
                        OmegaIconsKt.m9205OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getCheck(), null, null, Dp.m7946constructorimpl(14), s.m9388getOnAccent0d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer3, 6);
                } else {
                    modifier$iv$iv = modifier$iv$iv;
                }
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1588905147);
                ComposerKt.sourceInformation($composer3, "729@43718L62,729@43782L28");
                if (se.getPinnedAt() != null) {
                    measurePolicy$iv5 = measurePolicy$iv2;
                    if (!indent) {
                        OmegaIconsKt.m9205OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getPin(), "已置顶", null, Dp.m7946constructorimpl(15), s.m9385getInk20d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                    }
                } else {
                    measurePolicy$iv5 = measurePolicy$iv2;
                }
                $composer3.endReplaceGroup();
                if (face) {
                    $composer3.startReplaceGroup(-2011267120);
                    ComposerKt.sourceInformation($composer3, "730@43837L46,730@43885L29");
                    int $i$f$getDp6 = $dirty2 >> 9;
                    OmegaOpenBotKt.m9266OmegaThreadFaceuFdPcIQ(se.getId(), Dp.m7946constructorimpl(40), unread, $composer3, 48 | ($i$f$getDp6 & 896), 0);
                    $composer5 = $composer3;
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer5, 6);
                    $composer5.endReplaceGroup();
                } else {
                    $composer5 = $composer3;
                    if (unread) {
                        $composer5.startReplaceGroup(-2011156512);
                        ComposerKt.sourceInformation($composer5, "731@43948L63,731@44013L28");
                        BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(7)), RoundedCornerShapeKt.getCircleShape()), s.m9377getAccent0d7_KjU(), null, 2, null), $composer5, 0);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer5, 6);
                    } else {
                        $composer5.startReplaceGroup(-2011063295);
                    }
                    $composer5.endReplaceGroup();
                }
                Modifier modifier$iv1111 = RowScope.weight$default($this$SessionRow_u24lambda_u24126_u24lambda_u24128, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer5, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv6 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv6 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv1117 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv6, horizontalAlignment$iv6, $composer5, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv1115 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
                CompositionLocalMap localMap$iv$iv1116 = $composer5.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1115 = ComposedModifierKt.materializeModifier($composer5, modifier$iv1111);
                constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv1115 = (($changed$iv$iv1115 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer5.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer5.startReusableNode();
                if ($composer5.getInserting()) {
                    function13 = constructor6;
                    $composer5.createNode(function13);
                } else {
                    function13 = constructor6;
                    $composer5.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv6 = Updater.m4522constructorimpl($composer5);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv1117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv1116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1115 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv6.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash1115);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv1115, ComposeUiNode.INSTANCE.getSetModifier());
                int i111113 = ($changed$iv$iv$iv1115 >> 6) & 14;
                $composer$iv = $composer5;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                int i111114 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1574975199, "C733@44102L664:OmegaDrawer.kt#ekthvz");
                Alignment.Vertical verticalAlignment$iv14 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv$iv7 = Modifier.INSTANCE;
                Arrangement.Horizontal horizontalArrangement$iv14 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv1118 = RowKt.rowMeasurePolicy(horizontalArrangement$iv14, verticalAlignment$iv14, $composer$iv, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv1116 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                CompositionLocalMap localMap$iv$iv1117 = $composer$iv.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1116 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv$iv7);
                constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv1116 = (($changed$iv$iv1116 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv.startReusableNode();
                if ($composer$iv.getInserting()) {
                    function14 = constructor7;
                    $composer$iv.createNode(function14);
                } else {
                    function14 = constructor7;
                    $composer$iv.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv7 = Updater.m4522constructorimpl($composer$iv);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv1118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv1117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1116 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv7.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
                $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), setCompositeKeyHash1116);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv1116, ComposeUiNode.INSTANCE.getSetModifier());
                int i111115 = ($changed$iv$iv$iv1116 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i111116 = ((384 >> 6) & 112) | 6;
                RowScope $this$SessionRow_u24lambda_u24126_u24lambda_u24123_u24lambda_u24122_u24lambda_u24126 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1017162216, "C734@44176L328:OmegaDrawer.kt#ekthvz");
                TextStyle body6 = OmegaType.INSTANCE.getBody();
                long arg0$iv6 = OmegaType.INSTANCE.getBody().m7411getFontSizeXSAIIZE();
                TextUnitKt.m8153checkArithmeticR2X_6o(arg0$iv6);
                long jPack6 = TextUnitKt.pack(TextUnit.m8138getRawTypeimpl(arg0$iv6), TextUnit.m8140getValueimpl(arg0$iv6) * 1.04f);
                if (indent) {
                    fontWeight = FontWeight.INSTANCE.getSemiBold();
                } else {
                    fontWeight = OmegaType.INSTANCE.getBody().getFontWeight();
                }
                TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$SessionRow_u24lambda_u24126_u24lambda_u24123_u24lambda_u24122_u24lambda_u24126, Modifier.INSTANCE, 1.0f, false, 2, null), s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, body6.m7406copyp1EtxEg((16777183 & 1) != 0 ? body6.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? body6.spanStyle.getFontSize() : jPack6, (16777183 & 4) != 0 ? body6.spanStyle.getFontWeight() : fontWeight, (16777183 & 8) != 0 ? body6.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body6.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body6.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body6.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body6.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body6.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body6.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body6.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body6.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body6.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body6.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body6.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body6.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body6.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body6.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body6.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body6.platformStyle : null, (16777183 & 1048576) != 0 ? body6.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body6.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body6.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body6.paragraphStyle.getTextMotion() : null), $composer$iv, ($dirty2 >> 3) & 14, 3120, 55288);
                $composer$iv.startReplaceGroup(-1352650818);
                ComposerKt.sourceInformation($composer$iv, "739@44579L28,740@44632L94");
                if (indent) {
                }
                $composer$iv.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer$iv.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer$iv.startReplaceGroup(1750330777);
                ComposerKt.sourceInformation($composer$iv, "743@44802L102");
                if (line2 != null) {
                    TextKt.m3225Text4IGK_g(line2, (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer$iv, 0, 3120, 55290);
                }
                $composer$iv.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer5.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                boolean zSessionRow$lambda$911 = SessionRow$lambda$96(menu$delegate);
                $composer3.startReplaceGroup(-541970670);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDrawer.kt#9igjgp");
                it$iv7 = $composer3.rememberedValue();
                if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv11110 = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaDrawerKt.SessionRow$lambda$126$lambda$125$lambda$124(menu$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv11110);
                    it$iv7 = value$iv11110;
                }
                $composer3.endReplaceGroup();
                AndroidMenu_androidKt.m2296DropdownMenuIlH_yew(zSessionRow$lambda$911, (Function0) it$iv7, TestTagKt.testTag(Modifier.INSTANCE, "omega_session_menu"), 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1068165346, true, new OmegaDrawerKt$SessionRow$3$9(archivedView, function2, function3, function4, function6, function5, se, menu$delegate, s), $composer3, 54), $composer3, 432, 48, 2040);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer6);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                localMap$iv$iv2 = localMap$iv$iv;
                measurePolicy$iv2 = measurePolicy$iv;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash20);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv20, ComposeUiNode.INSTANCE.getSetModifier());
            int i2118 = ($changed$iv$iv$iv20 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer6, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i2119 = ((0 >> 6) & 112) | 6;
            $this$SessionRow_u24lambda_u24126 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer6, 374670421, "C696@41825L43,708@42520L240,715@42856L39,717@43044L51,716@42946L62,695@41774L3154,746@44986L16,746@45055L917,746@44937L1035:OmegaDrawer.kt#ekthvz");
            $composer6.startReplaceGroup(-542107393);
            ComposerKt.sourceInformation($composer6, "682@40712L1053");
            if (((Number) offset.getValue()).floatValue() == 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                Modifier modifier$iv1112 = PaddingKt.m839paddingqDBjuR0$default($this$SessionRow_u24lambda_u24126.matchParentSize(Modifier.INSTANCE), 0.0f, 0.0f, Dp.m7946constructorimpl(8), 0.0f, 11, null);
                Arrangement.Horizontal horizontalArrangement$iv15 = Arrangement.INSTANCE.getEnd();
                Alignment.Vertical verticalAlignment$iv15 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer6, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv1119 = RowKt.rowMeasurePolicy(horizontalArrangement$iv15, verticalAlignment$iv15, $composer6, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv1117 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                CompositionLocalMap localMap$iv$iv1118 = $composer6.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1117 = ComposedModifierKt.materializeModifier($composer6, modifier$iv1112);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv1117 = (($changed$iv$iv1117 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer6.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer6.startReusableNode();
                if ($composer6.getInserting()) {
                    function8 = constructor2;
                    $composer6.createNode(function8);
                } else {
                    function8 = constructor2;
                    $composer6.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer6);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv1119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv1118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1117 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash1117);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv1117, ComposeUiNode.INSTANCE.getSetModifier());
                int i21110 = ($changed$iv$iv$iv1117 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer6, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance6 = RowScopeInstance.INSTANCE;
                int i21111 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer6, -2014186358, "C685@41044L36,683@40867L438,688@41318L28,691@41524L35,689@41359L396:OmegaDrawer.kt#ekthvz");
                Modifier modifierM260backgroundbw27NRU$default14 = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxHeight$default(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(70)), 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(4), 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(12))), ColorKt.Color(4285229939L), null, 2, null);
                $composer6.startReplaceGroup(-1588989595);
                ComposerKt.sourceInformation($composer6, "CC(remember):OmegaDrawer.kt#9igjgp");
                if (($dirty3 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((458752 & $dirty3) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                invalid$iv = z2 | z3;
                Object it$iv17 = $composer6.rememberedValue();
                if (invalid$iv) {
                }
                function9 = function1;
                value$iv = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaDrawerKt.SessionRow$lambda$126$lambda$111$lambda$106$lambda$105(function9, function4);
                    }
                };
                $composer6.updateRememberedValue(value$iv);
                $composer6.endReplaceGroup();
                Modifier modifier$iv1113 = TestTagKt.testTag(OmegaMotionKt.pressable$default(modifierM260backgroundbw27NRU$default14, false, false, (Function0) value$iv, 3, null), "omega_swipe_archive");
                Alignment contentAlignment$iv19 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer6, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv11110 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv19, false);
                int $changed$iv$iv1118 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                CompositionLocalMap localMap$iv$iv1119 = $composer6.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1118 = ComposedModifierKt.materializeModifier($composer6, modifier$iv1113);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv1118 = (($changed$iv$iv1118 << 6) & 896) | 6;
                $this$SessionRow_u24lambda_u24127 = $this$SessionRow_u24lambda_u24126;
                ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer6.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer6.startReusableNode();
                if ($composer6.getInserting()) {
                    function10 = constructor3;
                    $composer6.createNode(function10);
                } else {
                    function10 = constructor3;
                    $composer6.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer6);
                $composer2 = $composer6;
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv11110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv1119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1118 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash1118);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv1118, ComposeUiNode.INSTANCE.getSetModifier());
                int i21112 = ($changed$iv$iv$iv1118 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer6, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance17 = BoxScopeInstance.INSTANCE;
                int i21113 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer6, -1577892950, "C687@41182L121:OmegaDrawer.kt#ekthvz");
                if (archivedView) {
                    str = "恢复";
                } else {
                    str = "归档";
                }
                TextStyle caption11 = OmegaType.INSTANCE.getCaption();
                TextKt.m3225Text4IGK_g(str, (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption11.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption11.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption11.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption11.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? caption11.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption11.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption11.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption11.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption11.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption11.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption11.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption11.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption11.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption11.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption11.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption11.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption11.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption11.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption11.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption11.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption11.platformStyle : null, (16777183 & 1048576) != 0 ? caption11.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption11.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption11.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption11.paragraphStyle.getTextMotion() : null), $composer6, 384, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer6);
                ComposerKt.sourceInformationMarkerEnd($composer6);
                $composer6.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer6);
                ComposerKt.sourceInformationMarkerEnd($composer6);
                ComposerKt.sourceInformationMarkerEnd($composer6);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer6, 6);
                Modifier modifierM260backgroundbw27NRU$default15 = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxHeight$default(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(70)), 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(4), 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(12))), s.m9379getBad0d7_KjU(), null, 2, null);
                $composer6.startReplaceGroup(-1588974236);
                ComposerKt.sourceInformation($composer6, "CC(remember):OmegaDrawer.kt#9igjgp");
                if (($dirty3 & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if ((3670016 & $dirty3) == 1048576) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                invalid$iv2 = z4 | z5;
                it$iv = $composer6.rememberedValue();
                if (invalid$iv2) {
                    Object value$iv11111 = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaDrawerKt.SessionRow$lambda$126$lambda$111$lambda$109$lambda$108(function9, function5);
                        }
                    };
                    $composer6.updateRememberedValue(value$iv11111);
                    it$iv = value$iv11111;
                } else {
                    Object value$iv11112 = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaDrawerKt.SessionRow$lambda$126$lambda$111$lambda$109$lambda$108(function9, function5);
                        }
                    };
                    $composer6.updateRememberedValue(value$iv11112);
                    it$iv = value$iv11112;
                }
                $composer6.endReplaceGroup();
                Modifier modifier$iv1114 = TestTagKt.testTag(OmegaMotionKt.pressable$default(modifierM260backgroundbw27NRU$default15, false, false, (Function0) it$iv, 3, null), "omega_swipe_delete");
                Alignment contentAlignment$iv110 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer6, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv11111 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv110, false);
                int $changed$iv$iv1119 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                CompositionLocalMap localMap$iv$iv11110 = $composer6.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1119 = ComposedModifierKt.materializeModifier($composer6, modifier$iv1114);
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv1119 = (($changed$iv$iv1119 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer6.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer6.startReusableNode();
                if ($composer6.getInserting()) {
                    function11 = constructor4;
                    $composer6.createNode(function11);
                } else {
                    function11 = constructor4;
                    $composer6.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer6);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv11111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv11110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1119 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash1119);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv1119, ComposeUiNode.INSTANCE.getSetModifier());
                int i21114 = ($changed$iv$iv$iv1119 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer6, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance18 = BoxScopeInstance.INSTANCE;
                int i21115 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer6, -1577419642, "C693@41660L93:OmegaDrawer.kt#ekthvz");
                TextStyle caption12 = OmegaType.INSTANCE.getCaption();
                TextKt.m3225Text4IGK_g("删除", (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption12.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption12.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption12.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption12.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? caption12.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption12.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption12.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption12.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption12.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption12.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption12.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption12.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption12.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption12.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption12.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption12.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption12.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption12.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption12.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption12.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption12.platformStyle : null, (16777183 & 1048576) != 0 ? caption12.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption12.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption12.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption12.paragraphStyle.getTextMotion() : null), $composer6, 390, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer6);
                ComposerKt.sourceInformationMarkerEnd($composer6);
                $composer6.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer6);
                ComposerKt.sourceInformationMarkerEnd($composer6);
                ComposerKt.sourceInformationMarkerEnd($composer6);
                ComposerKt.sourceInformationMarkerEnd($composer6);
                ComposerKt.sourceInformationMarkerEnd($composer6);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
            } else {
                Modifier modifier$iv1115 = PaddingKt.m839paddingqDBjuR0$default($this$SessionRow_u24lambda_u24126.matchParentSize(Modifier.INSTANCE), 0.0f, 0.0f, Dp.m7946constructorimpl(8), 0.0f, 11, null);
                Arrangement.Horizontal horizontalArrangement$iv16 = Arrangement.INSTANCE.getEnd();
                Alignment.Vertical verticalAlignment$iv16 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer6, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv11112 = RowKt.rowMeasurePolicy(horizontalArrangement$iv16, verticalAlignment$iv16, $composer6, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv11110 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                CompositionLocalMap localMap$iv$iv11111 = $composer6.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11110 = ComposedModifierKt.materializeModifier($composer6, modifier$iv1115);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv11110 = (($changed$iv$iv11110 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer6.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer6.startReusableNode();
                if ($composer6.getInserting()) {
                    function8 = constructor2;
                    $composer6.createNode(function8);
                } else {
                    function8 = constructor2;
                    $composer6.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer6);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv11112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv11111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash11110);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv11110, ComposeUiNode.INSTANCE.getSetModifier());
                int i21116 = ($changed$iv$iv$iv11110 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer6, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance7 = RowScopeInstance.INSTANCE;
                int i21117 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer6, -2014186358, "C685@41044L36,683@40867L438,688@41318L28,691@41524L35,689@41359L396:OmegaDrawer.kt#ekthvz");
                Modifier modifierM260backgroundbw27NRU$default16 = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxHeight$default(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(70)), 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(4), 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(12))), ColorKt.Color(4285229939L), null, 2, null);
                $composer6.startReplaceGroup(-1588989595);
                ComposerKt.sourceInformation($composer6, "CC(remember):OmegaDrawer.kt#9igjgp");
                if (($dirty3 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((458752 & $dirty3) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                invalid$iv = z2 | z3;
                Object it$iv18 = $composer6.rememberedValue();
                if (invalid$iv) {
                }
                function9 = function1;
                value$iv = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaDrawerKt.SessionRow$lambda$126$lambda$111$lambda$106$lambda$105(function9, function4);
                    }
                };
                $composer6.updateRememberedValue(value$iv);
                $composer6.endReplaceGroup();
                Modifier modifier$iv1116 = TestTagKt.testTag(OmegaMotionKt.pressable$default(modifierM260backgroundbw27NRU$default16, false, false, (Function0) value$iv, 3, null), "omega_swipe_archive");
                Alignment contentAlignment$iv111 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer6, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv11113 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv111, false);
                int $changed$iv$iv11111 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                CompositionLocalMap localMap$iv$iv11112 = $composer6.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11111 = ComposedModifierKt.materializeModifier($composer6, modifier$iv1116);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv11111 = (($changed$iv$iv11111 << 6) & 896) | 6;
                $this$SessionRow_u24lambda_u24127 = $this$SessionRow_u24lambda_u24126;
                ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer6.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer6.startReusableNode();
                if ($composer6.getInserting()) {
                    function10 = constructor3;
                    $composer6.createNode(function10);
                } else {
                    function10 = constructor3;
                    $composer6.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer6);
                $composer2 = $composer6;
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv11113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv11112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash11111);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11111, ComposeUiNode.INSTANCE.getSetModifier());
                int i21118 = ($changed$iv$iv$iv11111 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer6, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance19 = BoxScopeInstance.INSTANCE;
                int i21119 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer6, -1577892950, "C687@41182L121:OmegaDrawer.kt#ekthvz");
                if (archivedView) {
                    str = "恢复";
                } else {
                    str = "归档";
                }
                TextStyle caption13 = OmegaType.INSTANCE.getCaption();
                TextKt.m3225Text4IGK_g(str, (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption13.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption13.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption13.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption13.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? caption13.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption13.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption13.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption13.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption13.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption13.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption13.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption13.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption13.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption13.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption13.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption13.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption13.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption13.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption13.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption13.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption13.platformStyle : null, (16777183 & 1048576) != 0 ? caption13.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption13.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption13.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption13.paragraphStyle.getTextMotion() : null), $composer6, 384, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer6);
                ComposerKt.sourceInformationMarkerEnd($composer6);
                $composer6.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer6);
                ComposerKt.sourceInformationMarkerEnd($composer6);
                ComposerKt.sourceInformationMarkerEnd($composer6);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer6, 6);
                Modifier modifierM260backgroundbw27NRU$default17 = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxHeight$default(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(70)), 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(4), 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(12))), s.m9379getBad0d7_KjU(), null, 2, null);
                $composer6.startReplaceGroup(-1588974236);
                ComposerKt.sourceInformation($composer6, "CC(remember):OmegaDrawer.kt#9igjgp");
                if (($dirty3 & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if ((3670016 & $dirty3) == 1048576) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                invalid$iv2 = z4 | z5;
                it$iv = $composer6.rememberedValue();
                if (invalid$iv2) {
                    Object value$iv11113 = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaDrawerKt.SessionRow$lambda$126$lambda$111$lambda$109$lambda$108(function9, function5);
                        }
                    };
                    $composer6.updateRememberedValue(value$iv11113);
                    it$iv = value$iv11113;
                } else {
                    Object value$iv11114 = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaDrawerKt.SessionRow$lambda$126$lambda$111$lambda$109$lambda$108(function9, function5);
                        }
                    };
                    $composer6.updateRememberedValue(value$iv11114);
                    it$iv = value$iv11114;
                }
                $composer6.endReplaceGroup();
                Modifier modifier$iv1117 = TestTagKt.testTag(OmegaMotionKt.pressable$default(modifierM260backgroundbw27NRU$default17, false, false, (Function0) it$iv, 3, null), "omega_swipe_delete");
                Alignment contentAlignment$iv112 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer6, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv11114 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv112, false);
                int $changed$iv$iv11112 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                CompositionLocalMap localMap$iv$iv11113 = $composer6.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11112 = ComposedModifierKt.materializeModifier($composer6, modifier$iv1117);
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv11112 = (($changed$iv$iv11112 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer6.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer6.startReusableNode();
                if ($composer6.getInserting()) {
                    function11 = constructor4;
                    $composer6.createNode(function11);
                } else {
                    function11 = constructor4;
                    $composer6.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer6);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv11114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv11113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash11112);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv11112, ComposeUiNode.INSTANCE.getSetModifier());
                int i211110 = ($changed$iv$iv$iv11112 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer6, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance110 = BoxScopeInstance.INSTANCE;
                int i211111 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer6, -1577419642, "C693@41660L93:OmegaDrawer.kt#ekthvz");
                TextStyle caption14 = OmegaType.INSTANCE.getCaption();
                TextKt.m3225Text4IGK_g("删除", (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption14.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption14.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption14.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption14.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? caption14.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption14.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption14.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption14.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption14.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption14.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption14.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption14.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption14.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption14.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption14.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption14.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption14.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption14.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption14.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption14.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption14.platformStyle : null, (16777183 & 1048576) != 0 ? caption14.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption14.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption14.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption14.paragraphStyle.getTextMotion() : null), $composer6, 390, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer6);
                ComposerKt.sourceInformationMarkerEnd($composer6);
                $composer6.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer6);
                ComposerKt.sourceInformationMarkerEnd($composer6);
                ComposerKt.sourceInformationMarkerEnd($composer6);
                ComposerKt.sourceInformationMarkerEnd($composer6);
                ComposerKt.sourceInformationMarkerEnd($composer6);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
            }
            $composer2.endReplaceGroup();
            Modifier modifierMatchParentSize4 = $this$SessionRow_u24lambda_u24127.matchParentSize(Modifier.INSTANCE);
            $composer3 = $composer2;
            $composer3.startReplaceGroup(-542071795);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDrawer.kt#9igjgp");
            invalid$iv3 = $composer3.changedInstance(offset);
            it$iv2 = $composer3.rememberedValue();
            if (invalid$iv3) {
                Object value$iv11115 = new Function1() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaDrawerKt.SessionRow$lambda$126$lambda$113$lambda$112(offset, (Density) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv11115);
                it$iv2 = value$iv11115;
            } else {
                Object value$iv11116 = new Function1() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaDrawerKt.SessionRow$lambda$126$lambda$113$lambda$112(offset, (Density) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv11116);
                it$iv2 = value$iv11116;
            }
            $composer3.endReplaceGroup();
            Modifier modifierClip10 = ClipKt.clip(PaddingKt.m836paddingVpY3zN4(OffsetKt.offset(modifierMatchParentSize4, (Function1) it$iv2), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(2)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(12)));
            if (isSelected) {
                long jM9377getAccent0d7_KjU4 = s.m9377getAccent0d7_KjU();
                jM5238getTransparent0d7_KjU = Color.m5201copywmQWz5c(jM9377getAccent0d7_KjU4, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9377getAccent0d7_KjU4) : 0.18f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9377getAccent0d7_KjU4) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9377getAccent0d7_KjU4) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9377getAccent0d7_KjU4) : 0.0f);
            } else if (current) {
                if (s.getDark()) {
                    jM5201copywmQWz5c = s.m9390getSurface20d7_KjU();
                } else {
                    long jM5229getBlack0d7_KjU4 = Color.INSTANCE.m5229getBlack0d7_KjU();
                    jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU4, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU4) : 0.06f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU4) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU4) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU4) : 0.0f);
                }
                jM5238getTransparent0d7_KjU = jM5201copywmQWz5c;
            } else {
                if (((Number) offset.getValue()).floatValue() == 0.0f) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (z6) {
                    if (s.getDark()) {
                        jM9389getSurface0d7_KjU = ColorKt.Color(4279308564L);
                    } else {
                        jM9389getSurface0d7_KjU = s.m9389getSurface0d7_KjU();
                    }
                    jM5238getTransparent0d7_KjU = jM9389getSurface0d7_KjU;
                } else {
                    jM5238getTransparent0d7_KjU = Color.INSTANCE.m5238getTransparent0d7_KjU();
                }
            }
            Modifier modifierM260backgroundbw27NRU$default18 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip10, jM5238getTransparent0d7_KjU, null, 2, null);
            Orientation orientation4 = Orientation.Horizontal;
            boolean z17 = !selecting;
            $composer3.startReplaceGroup(-542049358);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDrawer.kt#9igjgp");
            boolean zChangedInstance7 = $composer6.changedInstance(offset) | $composer6.changed(revealPx);
            if (($dirty3 & 112) == 32) {
                z7 = true;
            } else {
                z7 = false;
            }
            invalid$iv4 = zChangedInstance7 | z7;
            it$iv3 = $composer3.rememberedValue();
            if (!invalid$iv4) {
            }
            Object value$iv11117 = (Function3) new OmegaDrawerKt$SessionRow$3$3$1(offset, revealPx, function9, null);
            $composer3.updateRememberedValue(value$iv11117);
            it$iv3 = value$iv11117;
            $composer3.endReplaceGroup();
            Modifier modifierDraggable4 = DraggableKt.draggable(modifierM260backgroundbw27NRU$default18, drag, orientation4, (188 & 4) != 0 ? true : z17, (188 & 8) != 0 ? null : null, (188 & 16) != 0 ? false : false, (188 & 32) != 0 ? DraggableKt.NoOpOnDragStarted : null, (188 & 64) != 0 ? DraggableKt.NoOpOnDragStopped : (Function3) it$iv3, (188 & 128) != 0 ? false : false);
            $composer3.startReplaceGroup(-542038807);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDrawer.kt#9igjgp");
            it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv11118 = InteractionSourceKt.MutableInteractionSource();
                $composer3.updateRememberedValue(value$iv11118);
                it$iv4 = value$iv11118;
            }
            MutableInteractionSource mutableInteractionSource4 = (MutableInteractionSource) it$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-542032779);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDrawer.kt#9igjgp");
            if (($dirty2 & 3670016) == 1048576) {
                z8 = true;
            } else {
                z8 = false;
            }
            invalid$iv5 = z8 | $composer6.changedInstance(haptics);
            it$iv5 = $composer3.rememberedValue();
            if (invalid$iv5) {
            }
            menu$delegate = menu$delegate2;
            Object value$iv11119 = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return OmegaDrawerKt.SessionRow$lambda$126$lambda$117$lambda$116(selecting, haptics, menu$delegate);
                }
            };
            $composer3.updateRememberedValue(value$iv11119);
            it$iv5 = value$iv11119;
            Function0 function19 = (Function0) it$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-542035904);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDrawer.kt#9igjgp");
            boolean zChangedInstance8 = $composer6.changedInstance(offset);
            if (($dirty3 & 112) == 32) {
                z9 = true;
            } else {
                z9 = false;
            }
            boolean z18 = zChangedInstance8 | z9;
            if (($dirty3 & 896) == 256) {
                z10 = true;
            } else {
                z10 = false;
            }
            invalid$iv6 = z18 | z10;
            it$iv6 = $composer3.rememberedValue();
            if (!invalid$iv6) {
            }
            Object value$iv11120 = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return OmegaDrawerKt.SessionRow$lambda$126$lambda$119$lambda$118(offset, function9, function0);
                }
            };
            $composer3.updateRememberedValue(value$iv11120);
            it$iv6 = value$iv11120;
            $composer3.endReplaceGroup();
            Modifier modifier$iv1118 = PaddingKt.m837paddingVpY3zN4$default(ClickableKt.m304combinedClickableauXiCPI(modifierDraggable4, mutableInteractionSource4, null, (444 & 4) != 0, (444 & 8) != 0 ? null : null, (444 & 16) != 0 ? null : null, (444 & 32) != 0 ? null : null, (444 & 64) != 0 ? null : function19, (444 & 128) != 0 ? null : null, (444 & 256) != 0, (Function0) it$iv6), Dp.m7946constructorimpl(12), 0.0f, 2, null);
            Alignment.Vertical verticalAlignment$iv17 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv17 = Arrangement.INSTANCE.getStart();
            measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv17, verticalAlignment$iv17, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv121 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
            modifier$iv$iv = modifier$iv1118;
            Modifier materialized$iv$iv121 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
            constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv121 = (($changed$iv$iv121 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function12 = constructor5;
                $composer3.createNode(function12);
            } else {
                function12 = constructor5;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer3);
            $composer4 = $composer6;
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash121 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                measurePolicy$iv4 = measurePolicy$iv3;
                localMap$iv$iv4 = localMap$iv$iv3;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv121, ComposeUiNode.INSTANCE.getSetModifier());
                int i111117 = ($changed$iv$iv$iv121 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i111118 = ((384 >> 6) & 112) | 6;
                RowScope $this$SessionRow_u24lambda_u24126_u24lambda_u24129 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -2011803047, "C732@44056L862:OmegaDrawer.kt#ekthvz");
                $composer3.startReplaceGroup(-1588918777);
                ComposerKt.sourceInformation($composer3, "723@43278L329,727@43624L29");
                if (selecting) {
                    Modifier modifierClip11 = ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), RoundedCornerShapeKt.getCircleShape());
                    companion = Modifier.INSTANCE;
                    if (isSelected) {
                        modifierM272borderxT4_qwU = BackgroundKt.m260backgroundbw27NRU$default(companion, s.m9377getAccent0d7_KjU(), null, 2, null);
                    } else {
                        modifierM272borderxT4_qwU = BorderKt.m272borderxT4_qwU(companion, Dp.m7946constructorimpl((float) 1.4d), s.m9385getInk20d7_KjU(), RoundedCornerShapeKt.getCircleShape());
                    }
                    Modifier modifier$iv1119 = modifierClip11.then(modifierM272borderxT4_qwU);
                    Alignment contentAlignment$iv113 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv11115 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv113, false);
                    int $changed$iv$iv11113 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv11114 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11113 = ComposedModifierKt.materializeModifier($composer3, modifier$iv1119);
                    constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv11113 = (($changed$iv$iv11113 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function15 = constructor8;
                        $composer3.createNode(function15);
                    } else {
                        function15 = constructor8;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv8 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv11115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv11114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv8.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv8));
                    $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv8), setCompositeKeyHash11113);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv11113, ComposeUiNode.INSTANCE.getSetModifier());
                    int i111119 = ($changed$iv$iv$iv11113 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance111 = BoxScopeInstance.INSTANCE;
                    int i1111110 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1575572848, "C:OmegaDrawer.kt#ekthvz");
                    $composer3.startReplaceGroup(1750290387);
                    ComposerKt.sourceInformation($composer3, "726@43538L67");
                    if (isSelected) {
                        OmegaIconsKt.m9205OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getCheck(), null, null, Dp.m7946constructorimpl(14), s.m9388getOnAccent0d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer3, 6);
                } else {
                    modifier$iv$iv = modifier$iv$iv;
                }
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1588905147);
                ComposerKt.sourceInformation($composer3, "729@43718L62,729@43782L28");
                if (se.getPinnedAt() != null) {
                    measurePolicy$iv5 = measurePolicy$iv2;
                    if (!indent) {
                        OmegaIconsKt.m9205OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getPin(), "已置顶", null, Dp.m7946constructorimpl(15), s.m9385getInk20d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                    }
                } else {
                    measurePolicy$iv5 = measurePolicy$iv2;
                }
                $composer3.endReplaceGroup();
                if (face) {
                    $composer3.startReplaceGroup(-2011267120);
                    ComposerKt.sourceInformation($composer3, "730@43837L46,730@43885L29");
                    int $i$f$getDp7 = $dirty2 >> 9;
                    OmegaOpenBotKt.m9266OmegaThreadFaceuFdPcIQ(se.getId(), Dp.m7946constructorimpl(40), unread, $composer3, 48 | ($i$f$getDp7 & 896), 0);
                    $composer5 = $composer3;
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer5, 6);
                    $composer5.endReplaceGroup();
                } else {
                    $composer5 = $composer3;
                    if (unread) {
                        $composer5.startReplaceGroup(-2011156512);
                        ComposerKt.sourceInformation($composer5, "731@43948L63,731@44013L28");
                        BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(7)), RoundedCornerShapeKt.getCircleShape()), s.m9377getAccent0d7_KjU(), null, 2, null), $composer5, 0);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer5, 6);
                    } else {
                        $composer5.startReplaceGroup(-2011063295);
                    }
                    $composer5.endReplaceGroup();
                }
                Modifier modifier$iv11110 = RowScope.weight$default($this$SessionRow_u24lambda_u24126_u24lambda_u24129, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer5, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv7 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv7 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv11116 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv7, horizontalAlignment$iv7, $composer5, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv11114 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
                CompositionLocalMap localMap$iv$iv11115 = $composer5.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11114 = ComposedModifierKt.materializeModifier($composer5, modifier$iv11110);
                constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv11114 = (($changed$iv$iv11114 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer5.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer5.startReusableNode();
                if ($composer5.getInserting()) {
                    function13 = constructor6;
                    $composer5.createNode(function13);
                } else {
                    function13 = constructor6;
                    $composer5.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv6 = Updater.m4522constructorimpl($composer5);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv11116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv11115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11114 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv6.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash11114);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv11114, ComposeUiNode.INSTANCE.getSetModifier());
                int i1111111 = ($changed$iv$iv$iv11114 >> 6) & 14;
                $composer$iv = $composer5;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
                int i1111112 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1574975199, "C733@44102L664:OmegaDrawer.kt#ekthvz");
                Alignment.Vertical verticalAlignment$iv18 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv$iv8 = Modifier.INSTANCE;
                Arrangement.Horizontal horizontalArrangement$iv18 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv11117 = RowKt.rowMeasurePolicy(horizontalArrangement$iv18, verticalAlignment$iv18, $composer$iv, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv11115 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                CompositionLocalMap localMap$iv$iv11116 = $composer$iv.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11115 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv$iv8);
                constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv11115 = (($changed$iv$iv11115 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv.startReusableNode();
                if ($composer$iv.getInserting()) {
                    function14 = constructor7;
                    $composer$iv.createNode(function14);
                } else {
                    function14 = constructor7;
                    $composer$iv.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv7 = Updater.m4522constructorimpl($composer$iv);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv11117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv11116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11115 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv7.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
                $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), setCompositeKeyHash11115);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv11115, ComposeUiNode.INSTANCE.getSetModifier());
                int i1111113 = ($changed$iv$iv$iv11115 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i1111114 = ((384 >> 6) & 112) | 6;
                RowScope $this$SessionRow_u24lambda_u24126_u24lambda_u24123_u24lambda_u24122_u24lambda_u24127 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1017162216, "C734@44176L328:OmegaDrawer.kt#ekthvz");
                TextStyle body7 = OmegaType.INSTANCE.getBody();
                long arg0$iv7 = OmegaType.INSTANCE.getBody().m7411getFontSizeXSAIIZE();
                TextUnitKt.m8153checkArithmeticR2X_6o(arg0$iv7);
                long jPack7 = TextUnitKt.pack(TextUnit.m8138getRawTypeimpl(arg0$iv7), TextUnit.m8140getValueimpl(arg0$iv7) * 1.04f);
                if (indent) {
                    fontWeight = FontWeight.INSTANCE.getSemiBold();
                } else {
                    fontWeight = OmegaType.INSTANCE.getBody().getFontWeight();
                }
                TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$SessionRow_u24lambda_u24126_u24lambda_u24123_u24lambda_u24122_u24lambda_u24127, Modifier.INSTANCE, 1.0f, false, 2, null), s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, body7.m7406copyp1EtxEg((16777183 & 1) != 0 ? body7.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? body7.spanStyle.getFontSize() : jPack7, (16777183 & 4) != 0 ? body7.spanStyle.getFontWeight() : fontWeight, (16777183 & 8) != 0 ? body7.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body7.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body7.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body7.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body7.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body7.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body7.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body7.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body7.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body7.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body7.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body7.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body7.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body7.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body7.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body7.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body7.platformStyle : null, (16777183 & 1048576) != 0 ? body7.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body7.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body7.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body7.paragraphStyle.getTextMotion() : null), $composer$iv, ($dirty2 >> 3) & 14, 3120, 55288);
                $composer$iv.startReplaceGroup(-1352650818);
                ComposerKt.sourceInformation($composer$iv, "739@44579L28,740@44632L94");
                if (indent) {
                }
                $composer$iv.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer$iv.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer$iv.startReplaceGroup(1750330777);
                ComposerKt.sourceInformation($composer$iv, "743@44802L102");
                if (line2 != null) {
                    TextKt.m3225Text4IGK_g(line2, (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer$iv, 0, 3120, 55290);
                }
                $composer$iv.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer5.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                boolean zSessionRow$lambda$912 = SessionRow$lambda$96(menu$delegate);
                $composer3.startReplaceGroup(-541970670);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDrawer.kt#9igjgp");
                it$iv7 = $composer3.rememberedValue();
                if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv111110 = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaDrawerKt.SessionRow$lambda$126$lambda$125$lambda$124(menu$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv111110);
                    it$iv7 = value$iv111110;
                }
                $composer3.endReplaceGroup();
                AndroidMenu_androidKt.m2296DropdownMenuIlH_yew(zSessionRow$lambda$912, (Function0) it$iv7, TestTagKt.testTag(Modifier.INSTANCE, "omega_session_menu"), 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1068165346, true, new OmegaDrawerKt$SessionRow$3$9(archivedView, function2, function3, function4, function6, function5, se, menu$delegate, s), $composer3, 54), $composer3, 432, 48, 2040);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer6);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                measurePolicy$iv4 = measurePolicy$iv3;
                localMap$iv$iv4 = localMap$iv$iv3;
            }
            $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
            $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash121);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv121, ComposeUiNode.INSTANCE.getSetModifier());
            int i1111115 = ($changed$iv$iv$iv121 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i1111116 = ((384 >> 6) & 112) | 6;
            RowScope $this$SessionRow_u24lambda_u24126_u24lambda_u241210 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -2011803047, "C732@44056L862:OmegaDrawer.kt#ekthvz");
            $composer3.startReplaceGroup(-1588918777);
            ComposerKt.sourceInformation($composer3, "723@43278L329,727@43624L29");
            if (selecting) {
                Modifier modifierClip12 = ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), RoundedCornerShapeKt.getCircleShape());
                companion = Modifier.INSTANCE;
                if (isSelected) {
                    modifierM272borderxT4_qwU = BackgroundKt.m260backgroundbw27NRU$default(companion, s.m9377getAccent0d7_KjU(), null, 2, null);
                } else {
                    modifierM272borderxT4_qwU = BorderKt.m272borderxT4_qwU(companion, Dp.m7946constructorimpl((float) 1.4d), s.m9385getInk20d7_KjU(), RoundedCornerShapeKt.getCircleShape());
                }
                Modifier modifier$iv11111 = modifierClip12.then(modifierM272borderxT4_qwU);
                Alignment contentAlignment$iv114 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv11118 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv114, false);
                int $changed$iv$iv11116 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv11117 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11116 = ComposedModifierKt.materializeModifier($composer3, modifier$iv11111);
                constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv11116 = (($changed$iv$iv11116 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function15 = constructor8;
                    $composer3.createNode(function15);
                } else {
                    function15 = constructor8;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv8 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv11118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv11117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11116 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv8.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv8));
                $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv8), setCompositeKeyHash11116);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv11116, ComposeUiNode.INSTANCE.getSetModifier());
                int i1111117 = ($changed$iv$iv$iv11116 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance112 = BoxScopeInstance.INSTANCE;
                int i1111118 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1575572848, "C:OmegaDrawer.kt#ekthvz");
                $composer3.startReplaceGroup(1750290387);
                ComposerKt.sourceInformation($composer3, "726@43538L67");
                if (isSelected) {
                    OmegaIconsKt.m9205OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getCheck(), null, null, Dp.m7946constructorimpl(14), s.m9388getOnAccent0d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer3, 6);
            } else {
                modifier$iv$iv = modifier$iv$iv;
            }
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1588905147);
            ComposerKt.sourceInformation($composer3, "729@43718L62,729@43782L28");
            if (se.getPinnedAt() != null) {
                measurePolicy$iv5 = measurePolicy$iv2;
                if (!indent) {
                    OmegaIconsKt.m9205OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getPin(), "已置顶", null, Dp.m7946constructorimpl(15), s.m9385getInk20d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                }
            } else {
                measurePolicy$iv5 = measurePolicy$iv2;
            }
            $composer3.endReplaceGroup();
            if (face) {
                $composer3.startReplaceGroup(-2011267120);
                ComposerKt.sourceInformation($composer3, "730@43837L46,730@43885L29");
                int $i$f$getDp8 = $dirty2 >> 9;
                OmegaOpenBotKt.m9266OmegaThreadFaceuFdPcIQ(se.getId(), Dp.m7946constructorimpl(40), unread, $composer3, 48 | ($i$f$getDp8 & 896), 0);
                $composer5 = $composer3;
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer5, 6);
                $composer5.endReplaceGroup();
            } else {
                $composer5 = $composer3;
                if (unread) {
                    $composer5.startReplaceGroup(-2011156512);
                    ComposerKt.sourceInformation($composer5, "731@43948L63,731@44013L28");
                    BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(7)), RoundedCornerShapeKt.getCircleShape()), s.m9377getAccent0d7_KjU(), null, 2, null), $composer5, 0);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer5, 6);
                } else {
                    $composer5.startReplaceGroup(-2011063295);
                }
                $composer5.endReplaceGroup();
            }
            Modifier modifier$iv11112 = RowScope.weight$default($this$SessionRow_u24lambda_u24126_u24lambda_u241210, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer5, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv8 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv8 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv11119 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv8, horizontalAlignment$iv8, $composer5, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv11117 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
            CompositionLocalMap localMap$iv$iv11118 = $composer5.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv11117 = ComposedModifierKt.materializeModifier($composer5, modifier$iv11112);
            constructor6 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv11117 = (($changed$iv$iv11117 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer5.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer5.startReusableNode();
            if ($composer5.getInserting()) {
                function13 = constructor6;
                $composer5.createNode(function13);
            } else {
                function13 = constructor6;
                $composer5.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv6 = Updater.m4522constructorimpl($composer5);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv11119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv11118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11117 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv6.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
            $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash11117);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv11117, ComposeUiNode.INSTANCE.getSetModifier());
            int i1111119 = ($changed$iv$iv$iv11117 >> 6) & 14;
            $composer$iv = $composer5;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance8 = ColumnScopeInstance.INSTANCE;
            int i11111110 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer$iv, -1574975199, "C733@44102L664:OmegaDrawer.kt#ekthvz");
            Alignment.Vertical verticalAlignment$iv19 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv$iv9 = Modifier.INSTANCE;
            Arrangement.Horizontal horizontalArrangement$iv19 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv111110 = RowKt.rowMeasurePolicy(horizontalArrangement$iv19, verticalAlignment$iv19, $composer$iv, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv11118 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
            CompositionLocalMap localMap$iv$iv11119 = $composer$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv11118 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv$iv9);
            constructor7 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv11118 = (($changed$iv$iv11118 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv.startReusableNode();
            if ($composer$iv.getInserting()) {
                function14 = constructor7;
                $composer$iv.createNode(function14);
            } else {
                function14 = constructor7;
                $composer$iv.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv7 = Updater.m4522constructorimpl($composer$iv);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv111110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv11119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11118 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv7.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
            $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), setCompositeKeyHash11118);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv11118, ComposeUiNode.INSTANCE.getSetModifier());
            int i11111111 = ($changed$iv$iv$iv11118 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i11111112 = ((384 >> 6) & 112) | 6;
            RowScope $this$SessionRow_u24lambda_u24126_u24lambda_u24123_u24lambda_u24122_u24lambda_u24128 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1017162216, "C734@44176L328:OmegaDrawer.kt#ekthvz");
            TextStyle body8 = OmegaType.INSTANCE.getBody();
            long arg0$iv8 = OmegaType.INSTANCE.getBody().m7411getFontSizeXSAIIZE();
            TextUnitKt.m8153checkArithmeticR2X_6o(arg0$iv8);
            long jPack8 = TextUnitKt.pack(TextUnit.m8138getRawTypeimpl(arg0$iv8), TextUnit.m8140getValueimpl(arg0$iv8) * 1.04f);
            if (indent) {
                fontWeight = FontWeight.INSTANCE.getSemiBold();
            } else {
                fontWeight = OmegaType.INSTANCE.getBody().getFontWeight();
            }
            TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$SessionRow_u24lambda_u24126_u24lambda_u24123_u24lambda_u24122_u24lambda_u24128, Modifier.INSTANCE, 1.0f, false, 2, null), s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, body8.m7406copyp1EtxEg((16777183 & 1) != 0 ? body8.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? body8.spanStyle.getFontSize() : jPack8, (16777183 & 4) != 0 ? body8.spanStyle.getFontWeight() : fontWeight, (16777183 & 8) != 0 ? body8.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body8.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body8.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body8.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body8.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body8.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body8.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body8.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body8.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body8.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body8.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body8.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body8.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body8.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body8.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body8.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body8.platformStyle : null, (16777183 & 1048576) != 0 ? body8.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body8.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body8.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body8.paragraphStyle.getTextMotion() : null), $composer$iv, ($dirty2 >> 3) & 14, 3120, 55288);
            $composer$iv.startReplaceGroup(-1352650818);
            ComposerKt.sourceInformation($composer$iv, "739@44579L28,740@44632L94");
            if (indent) {
            }
            $composer$iv.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer$iv.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer$iv.startReplaceGroup(1750330777);
            ComposerKt.sourceInformation($composer$iv, "743@44802L102");
            if (line2 != null) {
                TextKt.m3225Text4IGK_g(line2, (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer$iv, 0, 3120, 55290);
            }
            $composer$iv.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer5.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            boolean zSessionRow$lambda$913 = SessionRow$lambda$96(menu$delegate);
            $composer3.startReplaceGroup(-541970670);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDrawer.kt#9igjgp");
            it$iv7 = $composer3.rememberedValue();
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv111111 = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaDrawerKt.SessionRow$lambda$126$lambda$125$lambda$124(menu$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv111111);
                it$iv7 = value$iv111111;
            }
            $composer3.endReplaceGroup();
            AndroidMenu_androidKt.m2296DropdownMenuIlH_yew(zSessionRow$lambda$913, (Function0) it$iv7, TestTagKt.testTag(Modifier.INSTANCE, "omega_session_menu"), 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1068165346, true, new OmegaDrawerKt$SessionRow$3$9(archivedView, function2, function3, function4, function6, function5, se, menu$delegate, s), $composer3, 54), $composer3, 432, 48, 2040);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer6);
            $composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer4.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaDrawerKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaDrawerKt.SessionRow$lambda$127(se, title, sub, indent, current, unread, selecting, isSelected, open, archivedView, forceMenu, function1, function0, function2, function3, function4, function5, function6, $changed, $changed1, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean SessionRow$lambda$96(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SessionRow$lambda$97(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SessionRow$lambda$101$lambda$100(CoroutineScope $scope, Animatable $offset, float $revealPx, float d) {
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new OmegaDrawerKt$SessionRow$drag$1$1$1($offset, d, $revealPx, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SessionRow$lambda$126$lambda$111$lambda$106$lambda$105(Function1 $onOpenChange, Function0 $onArchive) {
        $onOpenChange.invoke(false);
        $onArchive.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SessionRow$lambda$126$lambda$111$lambda$109$lambda$108(Function1 $onOpenChange, Function0 $onDelete) {
        $onOpenChange.invoke(false);
        $onDelete.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntOffset SessionRow$lambda$126$lambda$113$lambda$112(Animatable $offset, Density offset) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        int x$iv = MathKt.roundToInt(((Number) $offset.getValue()).floatValue());
        return IntOffset.m8065boximpl(IntOffset.m8068constructorimpl((((long) x$iv) << 32) | (((long) 0) & 4294967295L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SessionRow$lambda$126$lambda$119$lambda$118(Animatable $offset, Function1 $onOpenChange, Function0 $onClick) {
        if (((Number) $offset.getValue()).floatValue() == 0.0f) {
            $onClick.invoke();
        } else {
            $onOpenChange.invoke(false);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SessionRow$lambda$126$lambda$117$lambda$116(boolean $selecting, OmegaHaptics $haptics, MutableState $menu$delegate) {
        if (!$selecting) {
            $haptics.m9197long();
            SessionRow$lambda$97($menu$delegate, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SessionRow$lambda$126$lambda$125$lambda$124(MutableState $menu$delegate) {
        SessionRow$lambda$97($menu$delegate, false);
        return Unit.INSTANCE;
    }
}
